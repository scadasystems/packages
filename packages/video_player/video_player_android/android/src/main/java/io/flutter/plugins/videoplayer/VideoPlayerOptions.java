// Copyright 2013 The Flutter Authors
// Use of this source code is governed by a BSD-style license that can be
// found in the LICENSE file.

package io.flutter.plugins.videoplayer;

public class VideoPlayerOptions {
  public boolean mixWithOthers;
  // [PATCH:scadasystems] If true, the next-created VideoPlayer disables the
  // ExoPlayer audio track via TrackSelectionParameters before prepare() so the
  // audio renderer is never initialized. Workaround for malformed AAC streams
  // that crash the device decoder. Set via AndroidVideoPlayerApi.setDisableAudioTrack.
  public boolean disableAudioTrack;
}

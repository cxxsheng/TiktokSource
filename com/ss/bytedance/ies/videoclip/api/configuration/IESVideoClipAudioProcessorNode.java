package com.ss.bytedance.ies.videoclip.api.configuration;

/* loaded from: classes8.dex */
public interface IESVideoClipAudioProcessorNode {

    public interface IESVideoClipAudioProcessorEffect extends AudioTapProcessor {
    }

    IESVideoClipAudioProcessorEffect createAudioProcessor();

    String getIdentifier();
}

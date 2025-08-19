package com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip;

import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniVideoCompileInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ClipVideoCompileInfoDecoration implements IClipDecoration {
    public final InfiniVideoCompileInfo compileInfo;

    public final InfiniVideoCompileInfo getCompileInfo() {
        return this.compileInfo;
    }

    public ClipVideoCompileInfoDecoration(InfiniVideoCompileInfo compileInfo) {
        Intrinsics.checkNotNullParameter(compileInfo, "compileInfo");
        this.compileInfo = compileInfo;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration
    public void applyToClip(NLETrackSlot clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        clip.setExtra("video_codec", String.valueOf(this.compileInfo.getCodec()));
        clip.setExtra("video_fps", String.valueOf(this.compileInfo.getFps()));
        clip.setExtra("video_bitrate", String.valueOf(this.compileInfo.getBitrate()));
    }
}

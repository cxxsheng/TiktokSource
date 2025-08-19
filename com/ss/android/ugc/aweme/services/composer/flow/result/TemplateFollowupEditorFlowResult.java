package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class TemplateFollowupEditorFlowResult implements IFlowResult {
    public final int duration;
    public final String localPath;
    public final InfiniResourceMode type;

    public final int getDuration() {
        return this.duration;
    }

    public final String getLocalPath() {
        return this.localPath;
    }

    public final InfiniResourceMode getType() {
        return this.type;
    }

    public TemplateFollowupEditorFlowResult(String localPath, InfiniResourceMode type, int i) {
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        Intrinsics.checkNotNullParameter(type, "type");
        this.localPath = localPath;
        this.type = type;
        this.duration = i;
    }
}

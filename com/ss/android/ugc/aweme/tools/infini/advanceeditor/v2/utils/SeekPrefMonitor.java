package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils;

import Y.AObjectS282S0100000_9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS113S1000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SeekPrefMonitor {
    public final InfiniWindowsPreviewApi LIZ;
    public final CreationData LIZIZ;
    public String LIZJ;

    public final void LIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (((Boolean) EditorSeekPerfSetting.LIZ.getValue()).booleanValue()) {
            String str = this.LIZJ;
            if (str != null) {
                if (Intrinsics.areEqual(str, tag)) {
                    return;
                } else {
                    LIZIZ(tag);
                }
            }
            this.LIZJ = tag;
            try {
                Result.m1866constructorimpl(Integer.valueOf(this.LIZ.r5().getEditor().LJIJJ.invoke().LJ().LJJLIIIIJ(tag)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.adv.v2.ut.see2", "st", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            new ALambdaS113S1000000_18(tag, 6);
        }
    }

    public final void LIZIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!((Boolean) EditorSeekPerfSetting.LIZ.getValue()).booleanValue() || !Intrinsics.areEqual(this.LIZJ, tag)) {
            return;
        }
        this.LIZJ = null;
        try {
            Result.m1866constructorimpl(Integer.valueOf(this.LIZ.r5().getEditor().LJIJJ.invoke().LJ().LJLJI(tag)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.adv.v2.ut.see2", "sto", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        new ALambdaS113S1000000_18(tag, 7);
    }

    public SeekPrefMonitor(CreationData creationData, InfiniWindowsPreviewApi previewApi) {
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = previewApi;
        this.LIZIZ = creationData;
        if (((Boolean) EditorSeekPerfSetting.LIZ.getValue()).booleanValue()) {
            previewApi.PP0().LIZIZ(new AObjectS282S0100000_9(this, 4));
        }
    }
}

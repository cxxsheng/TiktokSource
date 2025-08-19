package com.ss.android.ugc.gamora.editor;

import X.AbstractC2314191FbS;
import X.AbstractC2314231FbW;
import X.C0TUH;
import X.C2314181FbR;
import X.C2314201FbT;
import X.C2314211FbU;
import X.C2314221FbV;
import X.C2314301Fbd;
import X.C764670TsM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public final class CompileProbe {
    public static final /* synthetic */ int LIZJ = 0;
    public CompileProbeConfig LIZ;
    public C2314181FbR LIZIZ;

    public static final class CompileException extends RuntimeException {
        public final AbstractC2314231FbW failed;

        public final AbstractC2314231FbW getFailed() {
            return this.failed;
        }

        public CompileException(AbstractC2314231FbW failed) {
            Intrinsics.checkNotNullParameter(failed, "failed");
            this.failed = failed;
        }
    }

    public final void LIZ() {
        C2314181FbR c2314181FbR = this.LIZIZ;
        if (c2314181FbR != null && Intrinsics.areEqual(c2314181FbR.LIZLLL, C2314211FbU.LIZ)) {
            C2314301Fbd c2314301Fbd = C2314301Fbd.LIZIZ;
            c2314181FbR.LIZLLL = c2314301Fbd;
            c2314181FbR.LIZIZ.invoke();
            Function1<CompileProbeResult, Unit> function1 = c2314181FbR.LIZJ;
            CompileProbeResult.State state = CompileProbeResult.State.CANCEL;
            int i = c2314301Fbd.LIZ;
            function1.invoke(new CompileProbeResult(new CompileProbeResult.ResultStatus(state, i, i, "OuterCancel"), null));
        }
        C2314181FbR c2314181FbR2 = this.LIZIZ;
        if (c2314181FbR2 != null) {
            AbstractC2314191FbS abstractC2314191FbS = c2314181FbR2.LIZLLL;
            C2314201FbT c2314201FbT = C2314201FbT.LIZ;
            if (!Intrinsics.areEqual(abstractC2314191FbS, c2314201FbT) && !Intrinsics.areEqual(abstractC2314191FbS, C2314221FbV.LIZ) && !(abstractC2314191FbS instanceof AbstractC2314231FbW)) {
                if (Intrinsics.areEqual(abstractC2314191FbS, C2314211FbU.LIZ)) {
                    C0TUH.LIZJ("clear on running");
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            c2314181FbR2.LIZLLL = c2314201FbT;
        }
    }

    public final void LIZIZ(VideoPublishEditModel videoModel) {
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        CompileProbeConfig compileProbeConfigLIZ = C764670TsM.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("solveCompileProbeConfig config: ");
        sb.append(compileProbeConfigLIZ);
        C0TUH.LIZIZ(StringBuilderCache.release(sb), true);
        this.LIZ = compileProbeConfigLIZ;
        if (compileProbeConfigLIZ != null) {
            Intrinsics.checkNotNull(compileProbeConfigLIZ);
            if (compileProbeConfigLIZ.getProbeType() > 0 && C0TUH.LIZ(videoModel)) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (this.LIZIZ == null) {
                    this.LIZIZ = new C2314181FbR(new CompileProbe$tryInitData$tryInitStateMachine$1(objectRef, videoModel, this), new CompileProbe$tryInitData$tryInitStateMachine$2(objectRef), new CompileProbe$tryInitData$tryInitStateMachine$3(videoModel));
                }
                C2314181FbR c2314181FbR = this.LIZIZ;
                if (c2314181FbR != null && Intrinsics.areEqual(c2314181FbR.LIZLLL, C2314201FbT.LIZ)) {
                    c2314181FbR.LIZLLL = C2314211FbU.LIZ;
                    c2314181FbR.LIZ.invoke();
                    return;
                }
                return;
            }
        }
        C0TUH.LIZIZ("Need not start", true);
    }
}

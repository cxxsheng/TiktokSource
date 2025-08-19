package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio;

import X.C725320SQl;
import com.bytedance.ies.nle.editor_jni.NLEPlayerState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioAddOperation extends BaseOperation {
    public final AudioParams LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public NLEPlayerState LJI;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZ(C725320SQl nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        nleSession.LJIIJ().prepare();
        if (this.LJI == NLEPlayerState.STARTED) {
            nleSession.LJIIJ().play();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZIZ(C725320SQl nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        NLEPlayerState nLEPlayerStateState = nleSession.LJIIJ().state();
        this.LJI = nLEPlayerStateState;
        if (nLEPlayerStateState == NLEPlayerState.STARTED) {
            nleSession.LJIIJ().pause();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0141  */
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.ies.nle.editor_jni.NLEModel r21) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioAddOperation.LIZJ(com.bytedance.ies.nle.editor_jni.NLEModel):void");
    }

    public AudioAddOperation(AudioParams params, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        this.LJ = z;
        this.LJFF = z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
        if (params.LIZJ != null) {
        } else {
            throw new IllegalArgumentException("MusicBgmOperation.filePath can not be null");
        }
    }
}

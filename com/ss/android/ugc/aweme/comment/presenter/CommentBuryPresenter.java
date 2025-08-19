package com.ss.android.ugc.aweme.comment.presenter;

import X.C1049960dJv;
import X.C1050350dKY;
import X.C2244551CmQ;
import X.InterfaceC1050380dKb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentBuryPresenter extends C2244551CmQ<C1049960dJv, InterfaceC1050380dKb> {
    public C1050350dKY a;

    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSuccess() {
        /*
            r14 = this;
            K extends X.08jI r2 = r14.mView
            T extends X.0G80 r1 = r14.mModel
            r0 = 4
            kotlin.jvm.internal.AFLambdaS437S0000000_24 r0 = kotlin.jvm.internal.AFLambdaS437S0000000_24.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS437S0000000_24 r0 = (kotlin.jvm.internal.AFLambdaS437S0000000_24) r0
            com.ss.android.ugc.aweme.feed.api.GlobalApiKt.ifNotNull(r2, r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentTrack.LIZ()
            if (r0 == 0) goto L5d
            X.0dRb r3 = new X.0dRb
            X.0dKY r0 = r14.a
            r6 = 0
            if (r0 == 0) goto L62
            java.lang.String r0 = r0.LJII
        L1d:
            java.lang.String r4 = r14.LJJJJLI(r0)
            java.lang.String r7 = ""
            if (r4 != 0) goto L26
            r4 = r7
        L26:
            X.0dKY r2 = r14.a
            if (r2 == 0) goto L60
            java.lang.String r5 = r2.LJIIL
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r2.LIZLLL
            if (r0 == 0) goto L34
            java.lang.String r6 = r0.LIZ
            if (r6 != 0) goto L38
        L34:
            java.lang.String r6 = r2.LJ
        L36:
            if (r2 == 0) goto L3d
        L38:
            java.lang.String r0 = r2.LIZ
            if (r0 == 0) goto L3d
            r7 = r0
        L3d:
            r8 = 0
            r1 = 0
            if (r2 == 0) goto L5e
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r2.LIZLLL
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1052020dNF.LIZIZ(r0)
            if (r0 == 0) goto L5e
            int r10 = r0.getAwemeType()
        L4f:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r1)
            java.lang.String r13 = ""
            r9 = 0
            r11 = 1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            X.C1054680dRX.LIZJ(r3)
        L5d:
            return
        L5e:
            r10 = 0
            goto L4f
        L60:
            r5 = r6
            goto L36
        L62:
            r0 = r6
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.presenter.CommentBuryPresenter.onSuccess():void");
    }

    public final void LJJJJL(C1050350dKY c1050350dKY) {
        this.a = c1050350dKY;
        DiggNotCheckLoginExperiment.LIZLLL(DiggNotCheckLoginExperiment.DiggNotCheckLoginScene.DiggInComment);
        if (!sendRequest(c1050350dKY)) {
            String str = c1050350dKY.LJII;
            if (Intrinsics.areEqual(str, "3")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bury:true");
                sb.append(c1050350dKY.LIZ);
                StringBuilderCache.release(sb);
                return;
            }
            if (!Intrinsics.areEqual(str, "4")) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bury:false");
            sb2.append(c1050350dKY.LIZ);
            StringBuilderCache.release(sb2);
        }
    }

    public final String LJJJJLI(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case 49:
                if (!str.equals(ProfileManager.VERSION)) {
                    return null;
                }
                return "like";
            case 50:
                if (!str.equals("2")) {
                    return null;
                }
                return "cancel_like";
            case 51:
                if (!str.equals("3")) {
                    return null;
                }
                return "dislike";
            case 52:
                if (!str.equals("4")) {
                    return null;
                }
                return "cancel_dislike";
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x006f A[PHI: r12
      0x006f: PHI (r12v1 java.lang.Integer) = (r12v0 java.lang.Integer), (r12v3 java.lang.Integer) binds: [B:35:0x005f, B:37:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFailed(java.lang.Exception r15) {
        /*
            r14 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            K extends X.08jI r1 = r14.mView
            X.0dKb r1 = (X.InterfaceC1050380dKb) r1
            java.lang.String r7 = ""
            if (r1 == 0) goto L1e
            T extends X.0G80 r0 = r14.mModel
            X.0dJv r0 = (X.C1049960dJv) r0
            if (r0 == 0) goto L17
            java.lang.String r0 = r0.b
            if (r0 != 0) goto L18
        L17:
            r0 = r7
        L18:
            r14.getModel()
            r1.tP0(r0, r15)
        L1e:
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r2 = X.C819590Vyk.LIZJ(r15)
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentTrack.LIZ()
            if (r0 == 0) goto L7a
            X.0dRb r3 = new X.0dRb
            X.0dKY r0 = r14.a
            r12 = 0
            if (r0 == 0) goto L80
            java.lang.String r0 = r0.LJII
        L31:
            java.lang.String r4 = r14.LJJJJLI(r0)
            if (r4 != 0) goto L38
            r4 = r7
        L38:
            X.0dKY r1 = r14.a
            if (r1 == 0) goto L7d
            java.lang.String r5 = r1.LJIIL
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r1.LIZLLL
            if (r0 == 0) goto L46
            java.lang.String r6 = r0.LIZ
            if (r6 != 0) goto L48
        L46:
            java.lang.String r6 = r1.LJ
        L48:
            java.lang.String r0 = r1.LIZ
            if (r0 == 0) goto L4d
            r7 = r0
        L4d:
            r8 = 0
            r9 = 0
            if (r1 == 0) goto L7b
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r1.LIZLLL
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1052020dNF.LIZIZ(r0)
            if (r0 == 0) goto L7b
            int r10 = r0.getAwemeType()
        L5f:
            if (r2 == 0) goto L6f
            int r0 = r2.getErrorCode()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r0)
            java.lang.String r13 = r2.getErrorMsg()
            if (r13 != 0) goto L73
        L6f:
            java.lang.String r13 = r15.getMessage()
        L73:
            r11 = r9
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            X.C1054680dRX.LIZJ(r3)
        L7a:
            return
        L7b:
            r10 = 0
            goto L5f
        L7d:
            r5 = r12
            r6 = r12
            goto L4d
        L80:
            r0 = r12
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.presenter.CommentBuryPresenter.onFailed(java.lang.Exception):void");
    }
}

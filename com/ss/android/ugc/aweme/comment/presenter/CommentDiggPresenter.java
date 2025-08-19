package com.ss.android.ugc.aweme.comment.presenter;

import X.C08EC;
import X.C1039850d3c;
import X.C1049960dJv;
import X.C1050350dKY;
import X.C1289380jY5;
import X.C2244551CmQ;
import X.InterfaceC1050370dKa;
import X.InterfaceC1052130dNQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.comment.model.CommentDiggResponse;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentDiggPresenter extends C2244551CmQ<C1049960dJv, InterfaceC1050370dKa> implements InterfaceC1052130dNQ {
    public C1050350dKY a;

    @Override // X.InterfaceC1052130dNQ
    public final void unbind() {
        unBindModel();
        unBindView();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSuccess() {
        /*
            r14 = this;
            r6 = 0
            boolean r0 = X.C1039850d3c.LIZ(r6)
            if (r0 == 0) goto Le
            java.lang.String r1 = "comment"
            java.lang.String r0 = "like"
            X.C1289380jY5.LJI(r0, r1, r6)
        Le:
            K extends X.08jI r2 = r14.mView
            T extends X.0G80 r1 = r14.mModel
            r0 = 5
            kotlin.jvm.internal.AFLambdaS437S0000000_24 r0 = kotlin.jvm.internal.AFLambdaS437S0000000_24.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS437S0000000_24 r0 = (kotlin.jvm.internal.AFLambdaS437S0000000_24) r0
            com.ss.android.ugc.aweme.feed.api.GlobalApiKt.ifNotNull(r2, r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentTrack.LIZ()
            if (r0 == 0) goto L6e
            X.0dRb r3 = new X.0dRb
            X.0dKY r0 = r14.a
            if (r0 == 0) goto L6c
            java.lang.String r0 = r0.LJII
        L2a:
            java.lang.String r4 = r14.LJJJJL(r0)
            java.lang.String r2 = ""
            if (r4 != 0) goto L33
            r4 = r2
        L33:
            X.0dKY r1 = r14.a
            if (r1 == 0) goto L6a
            java.lang.String r5 = r1.LJIIL
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r1.LIZLLL
            if (r0 == 0) goto L41
            java.lang.String r6 = r0.LIZ
            if (r6 != 0) goto L43
        L41:
            java.lang.String r6 = r1.LJ
        L43:
            java.lang.String r7 = r1.LIZ
            if (r7 != 0) goto L48
        L47:
            r7 = r2
        L48:
            r8 = 0
            r9 = 0
            if (r1 == 0) goto L68
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r1.LIZLLL
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1052020dNF.LIZIZ(r0)
            if (r0 == 0) goto L68
            int r10 = r0.getAwemeType()
        L5a:
            r11 = 1
            java.lang.Integer r12 = java.lang.Integer.valueOf(r9)
            java.lang.String r13 = ""
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            X.C1054680dRX.LIZJ(r3)
            return
        L68:
            r10 = 0
            goto L5a
        L6a:
            r5 = r6
            goto L47
        L6c:
            r0 = r6
            goto L2a
        L6e:
            X.0dKY r0 = r14.a
            if (r0 == 0) goto L99
            java.lang.String r0 = r0.LJII
        L74:
            java.lang.String r2 = r14.LJJJJL(r0)
            X.0dRU r3 = new X.0dRU
            X.0dKY r1 = r14.a
            if (r1 == 0) goto L96
            java.lang.String r4 = r1.LJIIL
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r1.LIZLLL
            if (r0 == 0) goto L88
            java.lang.String r5 = r0.LIZ
            if (r5 != 0) goto L8a
        L88:
            java.lang.String r5 = r1.LJ
        L8a:
            java.lang.String r6 = r1.LIZ
        L8c:
            r9 = 1
            r7 = 0
            r8 = r7
            r3.<init>(r4, r5, r6, r7, r8, r9)
            com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2.LIZIZ(r2, r3)
            return
        L96:
            r4 = r6
            r5 = r6
            goto L8c
        L99:
            r0 = r6
            goto L74
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.presenter.CommentDiggPresenter.onSuccess():void");
    }

    public final String LJJJJL(String str) {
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

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.InterfaceC1052130dNQ
    public final void LJIJ(C1050350dKY c1050350dKY) {
        String str;
        this.a = c1050350dKY;
        String str2 = null;
        if (C1039850d3c.LIZ(null)) {
            C1289380jY5.LJIIL("like", UGCMonitor.EVENT_COMMENT);
        }
        DiggNotCheckLoginExperiment.LIZLLL(DiggNotCheckLoginExperiment.DiggNotCheckLoginScene.DiggInComment);
        if (C08EC.LIZ()) {
            CommentDiggResponse commentDiggResponse = new CommentDiggResponse();
            if (c1050350dKY != null) {
                str2 = c1050350dKY.LIZ;
            }
            commentDiggResponse.setCid(str2);
            InterfaceC1050370dKa interfaceC1050370dKa = (InterfaceC1050370dKa) this.mView;
            if (interfaceC1050370dKa != null) {
                interfaceC1050370dKa.yz(commentDiggResponse);
                return;
            }
            return;
        }
        if (!sendRequest(c1050350dKY)) {
            if (C1039850d3c.LIZ(null)) {
                if (c1050350dKY == null || (str = c1050350dKY.LJII) == null) {
                    return;
                }
                switch (str.hashCode()) {
                    case 49:
                        if (str.equals(ProfileManager.VERSION)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("digg:true");
                            sb.append(c1050350dKY.LIZ);
                            StringBuilderCache.release(sb);
                            break;
                        }
                        break;
                    case 50:
                        if (str.equals("2")) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("digg:false");
                            sb2.append(c1050350dKY.LIZ);
                            StringBuilderCache.release(sb2);
                            break;
                        }
                        break;
                    case 51:
                        if (str.equals("3")) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("bury:true");
                            sb3.append(c1050350dKY.LIZ);
                            StringBuilderCache.release(sb3);
                            break;
                        }
                        break;
                    case 52:
                        if (str.equals("4")) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("bury:false");
                            sb4.append(c1050350dKY.LIZ);
                            StringBuilderCache.release(sb4);
                            break;
                        }
                        break;
                }
                return;
            }
            if (c1050350dKY != null) {
                str2 = c1050350dKY.LJII;
            }
            if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("digg:true");
                sb5.append(c1050350dKY.LIZ);
                StringBuilderCache.release(sb5);
                return;
            }
            if (!Intrinsics.areEqual(str2, "2")) {
                return;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("digg:false");
            sb6.append(c1050350dKY.LIZ);
            StringBuilderCache.release(sb6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e5  */
    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFailed(java.lang.Exception r18) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.presenter.CommentDiggPresenter.onFailed(java.lang.Exception):void");
    }
}

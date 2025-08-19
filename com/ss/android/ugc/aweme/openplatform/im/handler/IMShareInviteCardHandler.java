package com.ss.android.ugc.aweme.openplatform.im.handler;

import X.C0LG2;
import X.C0LG9;
import X.C0LGB;
import X.C0LHN;
import X.C0LHP;
import X.C543730LEa;
import X.C544890LIm;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.agilelogger.ALog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes5.dex */
public final class IMShareInviteCardHandler extends IMShareHandler {
    public final String LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;
    public final Lazy LJIIL;

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final String LJ() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final int LJFF() {
        return this.LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final String LIZLLL() {
        return (String) this.LJIIL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final boolean LIZIZ() {
        C544890LIm c544890LIm = this.LIZJ.LIZLLL;
        if (c544890LIm != null) {
            int i = c544890LIm.LIZ;
            if (i != 1 && i != 0) {
                ALog.e("InviteCardObject", "inviteType is invalid");
            } else if (TextUtils.isEmpty(c544890LIm.LIZJ)) {
                ALog.e("InviteCardObject", "open_id is empty");
            } else if (c544890LIm.LIZ == 1 && TextUtils.isEmpty(c544890LIm.LIZLLL)) {
                ALog.e("InviteCardObject", "The direct invitation requires the open_id of the invitee");
            } else {
                return super.LIZIZ();
            }
        }
        LJIIIIZZ(20002, "Params parsing error, media resource type difference you pass");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILJJIL(X.C0LHN r8, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.openplatform.entity.IMCardDataResponse> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.openplatform.im.handler.IMShareInviteCardHandler$requestCardMsg$1
            if (r0 == 0) goto L25
            r4 = r9
            com.ss.android.ugc.aweme.openplatform.im.handler.IMShareInviteCardHandler$requestCardMsg$1 r4 = (com.ss.android.ugc.aweme.openplatform.im.handler.IMShareInviteCardHandler$requestCardMsg$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L25
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            r5 = 0
            if (r0 == 0) goto L3a
            if (r0 != r2) goto L32
            java.lang.Object r6 = r4.L$0
            com.ss.android.ugc.aweme.openplatform.im.handler.IMShareInviteCardHandler r6 = (com.ss.android.ugc.aweme.openplatform.im.handler.IMShareInviteCardHandler) r6
            goto L2b
        L25:
            com.ss.android.ugc.aweme.openplatform.im.handler.IMShareInviteCardHandler$requestCardMsg$1 r4 = new com.ss.android.ugc.aweme.openplatform.im.handler.IMShareInviteCardHandler$requestCardMsg$1
            r4.<init>(r7, r9)
            goto L12
        L2b:
            kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L2f
            goto L31
        L2f:
            r4 = move-exception
            goto L6a
        L31:
            return r1
        L32:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3a:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0LIm r0 = r8.LIZLLL     // Catch: java.lang.Exception -> L68
            if (r0 == 0) goto L67
            java.lang.String r1 = r0.LJIL     // Catch: java.lang.Exception -> L68
            if (r1 == 0) goto L67
            java.lang.String r0 = "application/json; charset=utf-8"
            okhttp3.MediaType r0 = okhttp3.MediaType.parse(r0)     // Catch: java.lang.Exception -> L68
            okhttp3.RequestBody r1 = okhttp3.RequestBody.create(r0, r1)     // Catch: java.lang.Exception -> L68
            X.0LIN r0 = com.ss.android.ugc.aweme.openplatform.network.ContactsApi.LIZ     // Catch: java.lang.Exception -> L68
            r0.getClass()     // Catch: java.lang.Exception -> L68
            com.ss.android.ugc.aweme.openplatform.network.ContactsApi r0 = X.C0LIN.LIZ()     // Catch: java.lang.Exception -> L68
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Exception -> L68
            r4.L$0 = r7     // Catch: java.lang.Exception -> L68
            r4.label = r2     // Catch: java.lang.Exception -> L68
            java.lang.Object r1 = r0.getImCardDynamicData(r1, r4)     // Catch: java.lang.Exception -> L68
            if (r1 != r3) goto L66
            return r3
        L66:
            return r1
        L67:
            return r5
        L68:
            r4 = move-exception
            r6 = r7
        L6a:
            java.lang.String r3 = "c.s.a.u.aw.o.i.ha.ims1"
            java.lang.String r2 = "recarms"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = r6.LJIIIZ
            java.lang.String r0 = "requestCardMsg error"
            X.C535900KtF.LIZJ(r1, r0, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.im.handler.IMShareInviteCardHandler.LJIILJJIL(X.0LHN, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final Object LIZJ(Activity activity, C543730LEa c543730LEa, Continuation<? super Unit> continuation) throws JSONException {
        String str;
        String strLJFF;
        C0LGB c0lgbLJIIIIZZ;
        C0LG9 c0lg9LJ;
        C544890LIm c544890LIm = this.LIZJ.LIZLLL;
        if (c544890LIm != null && ((str = c544890LIm.LJIIIIZZ) == null || str.length() == 0)) {
            C0LG2 c0lg2LJ = c543730LEa.LJ();
            if (c0lg2LJ != null && (c0lgbLJIIIIZZ = c0lg2LJ.LJIIIIZZ()) != null && (c0lg9LJ = c0lgbLJIIIIZZ.LJ()) != null) {
                strLJFF = c0lg9LJ.LJFF();
            } else {
                strLJFF = null;
            }
            c544890LIm.LJIIIIZZ = strLJFF;
        }
        C0LHN c0lhn = this.LIZJ;
        C544890LIm c544890LIm2 = c0lhn.LIZLLL;
        if (c544890LIm2 != null && c544890LIm2.LIZ == 1) {
            Object objLJIILIIL = LJIILIIL(activity, c0lhn, continuation);
            if (objLJIILIIL == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLJIILIIL;
            }
            return Unit.INSTANCE;
        }
        Object objLJIILL = LJIILL(activity, null, c0lhn, continuation);
        if (objLJIILL == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLJIILL;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0090 A[Catch: Exception -> 0x01de, TryCatch #0 {Exception -> 0x01de, blocks: (B:31:0x0089, B:33:0x0090), top: B:67:0x0089 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILIIL(android.app.Activity r18, X.C0LHN r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.im.handler.IMShareInviteCardHandler.LJIILIIL(android.app.Activity, X.0LHN, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILL(android.app.Activity r19, java.lang.String r20, X.C0LHN r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 914
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.im.handler.IMShareInviteCardHandler.LJIILL(android.app.Activity, java.lang.String, X.0LHN, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareInviteCardHandler(long j, long j2, C0LHN request, Bundle intentBundle, Function2<? super C0LHN, ? super C0LHP, Unit> onSuccess, Function2<? super C0LHN, ? super C0LHP, Unit> onFail) {
        super(j, j2, request, intentBundle, onSuccess, onFail);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(intentBundle, "intentBundle");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        this.LJIIIZ = "IM_IMShareInviteCardHandle";
        this.LJIIJ = 8;
        this.LJIIJJI = "disposable.mlbb";
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(request, 231));
    }
}

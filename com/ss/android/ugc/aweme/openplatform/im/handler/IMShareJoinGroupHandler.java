package com.ss.android.ugc.aweme.openplatform.im.handler;

import X.C0LHN;
import X.C0LHO;
import X.C0LHP;
import X.C0LHX;
import X.C0LI6;
import X.C0LI8;
import android.os.Bundle;
import com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IMShareJoinGroupHandler extends IMShareHandler {
    public final C0LHX LJIIIZ;
    public final Function2<C0LHN, C0LHP, Unit> LJIIJ;
    public final int LJIIJJI;
    public final String LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final String LIZLLL() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final int LJFF() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final String LJ() {
        return (String) this.LJIILIIL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final boolean LIZIZ() {
        if (!this.LJIIIZ.LIZ()) {
            LJIIIIZZ(20002, "Params parsing error, media resource type difference you pass");
            return false;
        }
        return super.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final void LJIIIZ() {
        new ShareCallbackMob(this.LIZJ, this.LIZ, this.LIZIZ, C0LHO.LIZ()).LIZJ();
        LJII(0, "Success");
        new ShareCallbackMob(this.LIZJ, this.LIZ, this.LIZIZ, C0LHO.LIZ()).LIZ(ShareCallbackMob.ShareResult.PUBLISH_SUCCESS, 20000, 20000, "Success", false, 1);
        ArrayList<C0LI8> arrayList = C0LI6.LIZ;
        C0LI6.LIZ(this.LIZJ.openExtraData, 0, "Success");
        this.LJIIJ.invoke(this.LIZJ, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILIIL(kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.openplatform.im.handler.IMShareJoinGroupHandler$checkAccountMatchCurUser$1
            if (r0 == 0) goto L92
            r6 = r9
            com.ss.android.ugc.aweme.openplatform.im.handler.IMShareJoinGroupHandler$checkAccountMatchCurUser$1 r6 = (com.ss.android.ugc.aweme.openplatform.im.handler.IMShareJoinGroupHandler$checkAccountMatchCurUser$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L92
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 0
            r4 = 1
            if (r0 == 0) goto L56
            if (r0 != r4) goto L9e
            java.lang.Object r0 = r6.L$0
            com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler r0 = (com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler) r0
            kotlin.ResultKt.throwOnFailure(r1)
        L27:
            java.util.HashMap r1 = (java.util.HashMap) r1
            if (r1 == 0) goto L99
            X.0LHN r0 = r0.LIZJ
            X.0LHX r0 = r0.LJ
            java.lang.String r0 = r0.LJ()
            java.lang.Object r2 = r1.get(r0)
            X.0Kgh r2 = (X.C528120Kgh) r2
            if (r2 == 0) goto L99
            int r0 = r2.LIZ
            if (r0 != 0) goto L99
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            java.lang.String r1 = r0.getUid()
            java.lang.String r0 = r2.LIZIZ
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L56:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0LHX r0 = r8.LJIIIZ
            java.lang.String r0 = r0.LJ()
            if (r0 == 0) goto La6
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 != r4) goto La6
            kotlin.Lazy<com.ss.android.ugc.aweme.openplatform.manager.OpenIdToUidManager> r0 = com.ss.android.ugc.aweme.openplatform.manager.OpenIdToUidManager.LIZ
            com.ss.android.ugc.aweme.openplatform.manager.OpenIdToUidManager r3 = X.C528110Kgg.LIZ()
            X.0LHN r0 = r8.LIZJ
            java.lang.String r2 = r0.LIZIZ
            java.lang.String r1 = ""
            if (r2 != 0) goto L76
            r2 = r1
        L76:
            X.0LHX r0 = r0.LJ
            if (r0 == 0) goto L81
            java.lang.String r0 = r0.LJ()
            if (r0 == 0) goto L81
            r1 = r0
        L81:
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
            r6.L$0 = r8
            r6.label = r4
            java.lang.Object r1 = r3.LIZIZ(r2, r0, r6)
            if (r1 != r7) goto L90
            return r7
        L90:
            r0 = r8
            goto L27
        L92:
            com.ss.android.ugc.aweme.openplatform.im.handler.IMShareJoinGroupHandler$checkAccountMatchCurUser$1 r6 = new com.ss.android.ugc.aweme.openplatform.im.handler.IMShareJoinGroupHandler$checkAccountMatchCurUser$1
            r6.<init>(r8, r9)
            goto L12
        L99:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r0
        L9e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        La6:
            java.lang.String r1 = "IM_IMShareJoinGroupHandler"
            java.lang.String r0 = "checkGameAccountMatchCurUser: userOpenId is null"
            X.C535900KtF.LJ(r1, r0)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.im.handler.IMShareJoinGroupHandler.LJIILIIL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00dc  */
    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(android.app.Activity r16, X.C543730LEa r17, kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.im.handler.IMShareJoinGroupHandler.LIZJ(android.app.Activity, X.0LEa, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IMShareJoinGroupHandler(long j, long j2, C0LHX joinGroupObject, C0LHN request, Bundle intentBundle, Function2<? super C0LHN, ? super C0LHP, Unit> onSuccess, Function2<? super C0LHN, ? super C0LHP, Unit> onFail) {
        super(j, j2, request, intentBundle, onSuccess, onFail);
        Intrinsics.checkNotNullParameter(joinGroupObject, "joinGroupObject");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(intentBundle, "intentBundle");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        this.LJIIIZ = joinGroupObject;
        this.LJIIJ = onSuccess;
        this.LJIIJJI = 10;
        this.LJIIL = "";
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 233));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 232));
    }
}

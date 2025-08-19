package com.ss.android.ugc.aweme.account.business.authorize.authtype;

import X.C0V04;
import X.C0VA4;
import X.C0VHP;
import X.C793990UyY;
import X.C795300V1p;
import X.C795360V1v;
import X.InterfaceC795310V1q;
import X.InterfaceC795370V1w;
import Y.AActionS411S0200000_19;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.ILoginType;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.experiment.RestRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.utils.ThirdPartyUtil;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes13.dex */
public final class LoginType implements ILoginType {
    @Override // com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.ILoginType, X.C0V2B
    public int getType() {
        return 1;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.authorize.authtype.LoginType$onSuccess$2", f = "LoginType.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.account.business.authorize.authtype.LoginType$onSuccess$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ThirdPartyAuthInfo $info;
        public final /* synthetic */ InterfaceC795310V1q $result;
        public final /* synthetic */ C0VA4 $thirdAuth;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C0VA4 c0va4, ThirdPartyAuthInfo thirdPartyAuthInfo, InterfaceC795310V1q interfaceC795310V1q, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$thirdAuth = c0va4;
            this.$info = thirdPartyAuthInfo;
            this.$result = interfaceC795310V1q;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$thirdAuth, this.$info, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                r23 = this;
                r3 = r24
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                r4 = r23
                int r0 = r4.label
                r1 = 1
                if (r0 == 0) goto L23
                if (r0 != r1) goto L84
                kotlin.ResultKt.throwOnFailure(r3)
            L12:
                X.0V1t r3 = (X.C795340V1t) r3
            L14:
                X.0V1q r1 = r4.$result
                if (r1 == 0) goto L20
                X.0V1p r0 = new X.0V1p
                r0.<init>(r1)
                r0.onResponse(r3)
            L20:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L23:
                kotlin.ResultKt.throwOnFailure(r3)
                com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit r0 = com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit.LIZ
                java.lang.Class<X.0UyG> r0 = X.InterfaceC793810UyG.class
                X.0VD4 r0 = com.ss.android.ugc.aweme.account.saas.IESAccountSaasKit.LIZ(r0)
                X.0UyG r0 = (X.InterfaceC793810UyG) r0
                r3 = 0
                if (r0 == 0) goto L14
                X.0V1l r7 = new X.0V1l
                X.0VA4 r5 = r4.$thirdAuth
                java.lang.String r8 = r5.LJ()
                com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo r5 = r4.$info
                java.lang.String r9 = r5.a
                java.lang.String r10 = r5.b
                java.lang.String r11 = r5.e
                long r5 = r5.c
                java.lang.Long r12 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)
                X.0VA4 r5 = r4.$thirdAuth
                java.lang.String r13 = r5.LJFF()
                com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo r5 = r4.$info
                java.lang.String r14 = r5.d
                int r5 = r5.g
                java.lang.Integer r15 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
                com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo r5 = r4.$info
                java.lang.String r6 = r5.h
                com.ss.android.ugc.aweme.account.service.ILoginService r5 = X.C800460VLl.LJ()
                r5.LJIILIIL()
                java.lang.Boolean r17 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
                com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo r5 = r4.$info
                java.lang.String r5 = r5.j
                r19 = 0
                r18 = r5
                r20 = r19
                r21 = r3
                r22 = r3
                r16 = r6
                r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
                r4.label = r1
                java.lang.Object r3 = r0.LJIJJ(r7, r3, r4)
                if (r3 != r2) goto L12
                return r2
            L84:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.authorize.authtype.LoginType.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.ILoginType
    public void onCancel(int i, String mPlatformName, Fragment fragment, Function0<Unit> function0) {
        Context context;
        Bundle arguments;
        Intrinsics.checkNotNullParameter(mPlatformName, "mPlatformName");
        if (i != 1) {
            if (i == 2 && function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        C793990UyY.LIZ = "cancel";
        C0VHP.LJIJJLI(2, 0, mPlatformName, "", null, null, null);
        boolean z = false;
        if (fragment != null && (arguments = fragment.getArguments()) != null) {
            z = arguments.getBoolean("login_setting_dialog_hide", false);
        }
        if (Intrinsics.areEqual(mPlatformName, "weixin") && !z && fragment != null && (context = fragment.getContext()) != null) {
            ThirdPartyUtil.LIZ.getClass();
            ThirdPartyUtil.LIZLLL(context, mPlatformName, true, null, null);
        }
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    @Override // com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.ILoginType
    public void onError(int i, String mPlatformName, int i2, Fragment fragment, Function0<Unit> function0, Function1<? super Bundle, Unit> function1) {
        Context context;
        Bundle arguments;
        Intrinsics.checkNotNullParameter(mPlatformName, "mPlatformName");
        if (i != 1) {
            if (i == 2) {
                Bundle bundle = new Bundle();
                bundle.putString("platform", mPlatformName);
                bundle.putInt("error_code", i2);
                if (function1 != null) {
                    function1.invoke(bundle);
                    return;
                }
                return;
            }
            return;
        }
        boolean z = false;
        if (fragment != null && (arguments = fragment.getArguments()) != null) {
            z = arguments.getBoolean("login_setting_dialog_hide", false);
        }
        if (Intrinsics.areEqual(mPlatformName, "weixin") && !z && fragment != null && (context = fragment.getContext()) != null) {
            ThirdPartyUtil.LIZ.getClass();
            ThirdPartyUtil.LIZLLL(context, mPlatformName, true, null, null);
        }
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    @Override // com.ss.android.ugc.aweme.account.business.authorize.authtype.interfaces.ILoginType
    public void onSuccess(int i, ThirdPartyAuthInfo info, C0VA4 thirdAuth, Fragment fragment, InterfaceC795370V1w interfaceC795370V1w, Function0<Unit> function0, InterfaceC795310V1q interfaceC795310V1q) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(thirdAuth, "thirdAuth");
        String string = null;
        if (i != 1) {
            if (i == 2) {
                if (RestRelatedRequestUseSaaSOpt.LIZIZ()) {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass2(thirdAuth, info, interfaceC795310V1q, null), 3, null);
                    return;
                }
                if (interfaceC795310V1q == null) {
                    return;
                }
                if (!TextUtils.isEmpty(info.a)) {
                    if (interfaceC795370V1w == null) {
                        return;
                    }
                    String strLJFF = thirdAuth.LJFF();
                    String strLJ = thirdAuth.LJ();
                    String str = info.a;
                    long j = info.c;
                    int i2 = info.g;
                    String str2 = info.h;
                    Intrinsics.checkNotNullExpressionValue(str2, "getVerifyTicket(...)");
                    interfaceC795370V1w.LIZJ(strLJFF, strLJ, str, j, C795360V1v.LIZ(info, i2, str2, true), new C795300V1p(interfaceC795310V1q));
                    return;
                }
                if (interfaceC795370V1w == null) {
                    return;
                }
                String strLJFF2 = thirdAuth.LJFF();
                String strLJ2 = thirdAuth.LJ();
                String str3 = info.e;
                long j2 = info.c;
                int i3 = info.g;
                String str4 = info.h;
                Intrinsics.checkNotNullExpressionValue(str4, "getVerifyTicket(...)");
                interfaceC795370V1w.LJI(strLJFF2, strLJ2, str3, j2, C795360V1v.LIZ(info, i3, str4, true), new C795300V1p(interfaceC795310V1q));
                return;
            }
            return;
        }
        if (fragment == null) {
            return;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            string = arguments.getString("setting_page");
        }
        booleanRef.element = TextUtils.equals(string, "feedback_faq_list_page");
        Bundle arguments2 = fragment.getArguments();
        if (arguments2 != null) {
            arguments2.putString("platform", thirdAuth.LJ());
        }
        Bundle arguments3 = fragment.getArguments();
        if (arguments3 != null) {
            arguments3.putParcelable("third_auth_info", info);
        }
        NetworkHelper.LJJJ(new C0V04(info, thirdAuth.LJFF(), thirdAuth.LJ(), booleanRef.element, true), (BaseAccountFlowFragment) fragment).doOnError(new AConsumerS106S0100000_19((Function1) new ALambdaS888S0100000_4(function0, (Function0<Unit>) 116), 38)).doOnComplete(new AActionS411S0200000_19(booleanRef, function0, 1)).LJIIL();
    }
}

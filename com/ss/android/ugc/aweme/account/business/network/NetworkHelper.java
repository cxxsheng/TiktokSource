package com.ss.android.ugc.aweme.account.business.network;

import X.C0V00;
import X.C0V01;
import X.C0V03;
import X.C0V04;
import X.C0V05;
import X.C0V0A;
import X.C0V0F;
import X.C0V0K;
import X.C0V0N;
import X.C0V10;
import X.C0V3P;
import X.C0V4D;
import X.C0V5I;
import X.C0V6R;
import X.C0V6U;
import X.C1629570sOm;
import X.C793370UxY;
import X.C793390Uxa;
import X.C793460Uxh;
import X.C793580Uxt;
import X.C793690Uy4;
import X.C793780UyD;
import X.C793820UyH;
import X.C794180Uyr;
import X.C794290Uz2;
import X.C794340Uz7;
import X.C794350Uz8;
import X.C794430UzG;
import X.C794460UzJ;
import X.C794540UzR;
import X.C794560UzT;
import X.C794630Uza;
import X.C794770Uzo;
import X.C794800Uzr;
import X.C794840Uzv;
import X.C794850Uzw;
import X.C794870Uzy;
import X.C794880Uzz;
import X.C794920V0d;
import X.C794930V0e;
import X.C794980V0j;
import X.C796200V5b;
import X.C799240VGt;
import X.C810030VjK;
import Y.AActionS583S0100000_19;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodName;
import com.ss.android.ugc.aweme.account.business.common.MaybeBindLifeCycleTransformerKt;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.common.TPLoginMethod;
import com.ss.android.ugc.aweme.account.business.experiment.AccountAddLiteUserExperiment;
import com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment;
import com.ss.android.ugc.aweme.account.business.network.transformer.IntegratedCarrierLoginTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.IntegratedLoginTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.OneKeyForceBindTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.OverseasEmailQuickLoginTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.OverseasEmailSendCodeTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.PhoneBindTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.PhoneSmsForceBindTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.SendCodeBySecUidOrTokenTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.SendCodeTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.VoiceSendCodeTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.AuthorizeLoginOrBindTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.EmailPasswordTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.OneKeyLoginTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.OneKeyValidateTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.PhonePasswordTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.PhoneSmsLoginTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.RegisterSubAccountTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.ShareLoginTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.ThirdLoginForceBindAndLoginTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.TrustedEnvLoginTransformer;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.UpSmsLoginTransformer;
import com.ss.android.ugc.aweme.account.business.onekey.BaseOneKeyBindFragment;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyForceBindFragment;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyThirdLoginForceBindFragment;
import com.ss.android.ugc.aweme.account.business.password.AccountOverseasSetPasswordFragment;
import com.ss.android.ugc.aweme.account.business.password.VerifyPasswordFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputCodeContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.SafeMobileBindFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsForceBindFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsThirdLoginForceBindFragment;
import com.ss.android.ugc.aweme.account.business.phone.upsmslogin.UpSmsLoginFragment;
import com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment;
import com.ss.android.ugc.aweme.account.business.unusablecheck.UnusableCheckFragment;
import com.ss.android.ugc.aweme.account.business.verify.VerifyInputCodeFragment;
import com.ss.android.ugc.aweme.account.business.verify.VerifyPhonePasswordFragment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.user.network.UserApi;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Maybe;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.maybe.MaybeFlatten;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS123S0101000_19;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.ALambdaS17S1001000_19;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.ALambdaS34S0001000_19;
import kotlin.jvm.internal.ALambdaS40S2100000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS70S0201000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class NetworkHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJIIIIZZ(C794870Uzy emailLoginOneKeyForceBindParams) {
        AActionS583S0100000_19 aActionS583S0100000_19;
        Intrinsics.checkNotNullParameter(emailLoginOneKeyForceBindParams, "emailLoginOneKeyForceBindParams");
        BaseAccountFlowFragment baseAccountFlowFragment = emailLoginOneKeyForceBindParams.LIZ;
        String str = emailLoginOneKeyForceBindParams.LIZIZ;
        String str2 = emailLoginOneKeyForceBindParams.LIZJ;
        String str3 = emailLoginOneKeyForceBindParams.LIZLLL;
        String str4 = emailLoginOneKeyForceBindParams.LJ;
        String str5 = emailLoginOneKeyForceBindParams.LJFF;
        String str6 = emailLoginOneKeyForceBindParams.LJI;
        Function1<String, Unit> function1 = emailLoginOneKeyForceBindParams.LJII;
        Function0<Unit> function0 = emailLoginOneKeyForceBindParams.LJIIIIZZ;
        Maybe maybeSubscribeOn = Maybe.create(new C794770Uzo(baseAccountFlowFragment, str, MapsKt__MapsKt.mapOf(TuplesKt.to("profile_key", str2), TuplesKt.to("not_login_ticket", str3), TuplesKt.to("verify_ticket", str4)))).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
        C1629570sOm c1629570sOmLJIIJ = MaybeBindLifeCycleTransformerKt.LIZIZ(maybeSubscribeOn, baseAccountFlowFragment).LJIIJ(new C793690Uy4(new ALambdaS492S0200000_19(baseAccountFlowFragment, (BaseAccountFlowFragment) function1, (Function1<? super String, Unit>) 28)));
        AFunctionS452S0100000_19 aFunctionS452S0100000_19 = new AFunctionS452S0100000_19((Function1) new ALambdaS40S2100000_19(baseAccountFlowFragment, str5, str6, 2), 4);
        ObjectHelper.requireNonNull(aFunctionS452S0100000_19, "mapper is null");
        MaybeFlatten maybeFlatten = new MaybeFlatten(c1629570sOmLJIIJ, aFunctionS452S0100000_19);
        if (function0 != null) {
            aActionS583S0100000_19 = new AActionS583S0100000_19((Function0) function0, 16);
        } else {
            aActionS583S0100000_19 = null;
        }
        maybeFlatten.doOnComplete(aActionS583S0100000_19).LJIIL();
    }

    public static int LJJIIZI(Step step) {
        Intrinsics.checkNotNullParameter(step, "step");
        switch (C0V3P.LIZ[step.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return 24;
            case 4:
            case 5:
            case 6:
            case 13:
                return 8;
            case 7:
                return 4;
            case 8:
            case 18:
                return 22;
            case 9:
                return 26;
            case 10:
                return 28;
            case 11:
                return 20;
            case 12:
                return 13;
            case 14:
                return 41;
            case 15:
                return 39;
            case 16:
                return 40;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return 38;
            case 19:
                return 43;
            case 20:
                return 48;
            case 21:
                return 47;
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("配置中 ");
                sb.append(step.name());
                sb.append(" 不会发送验证码请求");
                throw new RuntimeException(StringBuilderCache.release(sb));
        }
    }

    public static Maybe LJIIJJI(AccountOverseasEmailInputCodeContainerFragment fragment, C793390Uxa params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new OverseasEmailQuickLoginTransformer(fragment, params)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(fragment, params, 30), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJIILJJIL(BaseAccountFlowFragment fragment, C793370UxY params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new IntegratedLoginTransformer(fragment, params)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(fragment, params, 32), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJIILL(BaseAccountFlowFragment fragment, final C0V05 request) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(request, "request");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new MaybeOnSubscribe<C810030VjK>(request) { // from class: X.0V02
            public final C0V05 LIZ;

            {
                Intrinsics.checkNotNullParameter(request, "request");
                this.LIZ = request;
            }

            @Override // io.reactivex.MaybeOnSubscribe
            public final void subscribe(final MaybeEmitter<C810030VjK> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                HashMap map = new HashMap();
                C0V06.LIZ("code", this.LIZ.LIZ, map);
                C0V06.LIZ("lark_employee_login_ticket", this.LIZ.LIZIZ, map);
                C0V06.LIZ("verify_ticket", this.LIZ.LIZJ, map);
                BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/auth/lark_login/", map, new AbsApiCall<CommonRequestResponse>() { // from class: X.0Uz1
                    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onResponse(com.bytedance.sdk.account.api.call.BaseApiResponse r10) {
                        /*
                            r9 = this;
                            r8 = r10
                            com.bytedance.sdk.account.api.response.CommonRequestResponse r8 = (com.bytedance.sdk.account.api.response.CommonRequestResponse) r8
                            if (r8 == 0) goto L2f
                            boolean r1 = r8.success
                            r0 = 1
                            if (r1 != r0) goto L2f
                        La:
                            java.lang.String r4 = ""
                            if (r0 == 0) goto L67
                            org.json.JSONObject r1 = r8.data
                            java.lang.String r0 = "is_same_uid"
                            boolean r0 = r1.optBoolean(r0)
                            if (r0 == 0) goto L31
                            io.reactivex.MaybeEmitter<X.0VjK> r1 = r1
                            com.ss.android.ugc.aweme.account.business.network.NetworkException r2 = new com.ss.android.ugc.aweme.account.business.network.NetworkException
                            r3 = -10003(0xffffffffffffd8ed, float:NaN)
                            java.lang.String r0 = r8.errorMsg
                            if (r0 == 0) goto L23
                            r4 = r0
                        L23:
                            com.ss.android.ugc.aweme.account.business.common.Scene r5 = com.ss.android.ugc.aweme.account.business.common.Scene.LOGIN
                            com.ss.android.ugc.aweme.account.business.common.Step r6 = com.ss.android.ugc.aweme.account.business.common.Step.LARK_AUTH_CODE_LOGIN
                            r7 = 0
                            r2.<init>(r3, r4, r5, r6, r7, r8)
                            r1.onError(r2)
                            return
                        L2f:
                            r0 = 0
                            goto La
                        L31:
                            X.0VjK r0 = r8.LIZ
                            if (r0 == 0) goto L48
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                            com.ss.android.ugc.aweme.account.business.lark.EnterpriseUserKeva.LJI(r0)
                            io.reactivex.MaybeEmitter<X.0VjK> r2 = r1
                            X.0VjK r1 = r8.LIZ
                            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.account.BDAccountUserEntity"
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                            r2.onSuccess(r1)
                            return
                        L48:
                            io.reactivex.MaybeEmitter<X.0VjK> r1 = r1
                            com.ss.android.ugc.aweme.account.business.network.NetworkException r2 = new com.ss.android.ugc.aweme.account.business.network.NetworkException
                            int r3 = r8.error
                            java.lang.String r0 = r8.errorMsg
                            if (r0 == 0) goto L53
                            r4 = r0
                        L53:
                            com.ss.android.ugc.aweme.account.business.common.Scene r5 = com.ss.android.ugc.aweme.account.business.common.Scene.LOGIN
                            com.ss.android.ugc.aweme.account.business.common.Step r6 = com.ss.android.ugc.aweme.account.business.common.Step.LARK_AUTH_CODE_LOGIN
                            org.json.JSONObject r7 = r8.data
                            if (r7 != 0) goto L60
                            org.json.JSONObject r7 = new org.json.JSONObject
                            r7.<init>()
                        L60:
                            r2.<init>(r3, r4, r5, r6, r7, r8)
                            r1.onError(r2)
                            return
                        L67:
                            io.reactivex.MaybeEmitter<X.0VjK> r1 = r1
                            com.ss.android.ugc.aweme.account.business.network.NetworkException r2 = new com.ss.android.ugc.aweme.account.business.network.NetworkException
                            if (r8 == 0) goto L8c
                            int r3 = r8.error
                        L6f:
                            if (r8 == 0) goto L76
                            java.lang.String r0 = r8.errorMsg
                            if (r0 == 0) goto L76
                            r4 = r0
                        L76:
                            com.ss.android.ugc.aweme.account.business.common.Scene r5 = com.ss.android.ugc.aweme.account.business.common.Scene.LOGIN
                            com.ss.android.ugc.aweme.account.business.common.Step r6 = com.ss.android.ugc.aweme.account.business.common.Step.LARK_AUTH_CODE_LOGIN
                            if (r8 == 0) goto L80
                            org.json.JSONObject r7 = r8.data
                            if (r7 != 0) goto L85
                        L80:
                            org.json.JSONObject r7 = new org.json.JSONObject
                            r7.<init>()
                        L85:
                            r2.<init>(r3, r4, r5, r6, r7, r8)
                            r1.onError(r2)
                            return
                        L8c:
                            r3 = -1
                            goto L6f
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C794280Uz1.onResponse(com.bytedance.sdk.account.api.call.BaseApiResponse):void");
                    }
                });
            }
        }).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(fragment, 139), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJIIZILJ(BaseOneKeyBindFragment fragment, OneLoginPhoneBean phoneBean) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneBean, "phoneBean");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new C794770Uzo(fragment, "", null)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19((BaseAccountFlowFragment) fragment, 140), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJIJI(BaseAccountFlowFragment fragment, OneLoginPhoneBean phoneBean) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneBean, "phoneBean");
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C793460Uxh.LIZ().LIZIZ.LIZ();
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new OneKeyLoginTransformer(fragment, phoneBean)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(fragment, 142), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static C1629570sOm LJJIII(Fragment fragment, MaybeOnSubscribe source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C0V6R.LIZ = 0;
        Maybe maybeSubscribeOn = Maybe.create(source).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
        C1629570sOm c1629570sOmLJIIJ = MaybeBindLifeCycleTransformerKt.LIZIZ(maybeSubscribeOn, fragment).LJIIJ(new C793690Uy4(new ALambdaS903S0100000_19(fragment, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)));
        Intrinsics.checkNotNullExpressionValue(c1629570sOmLJIIJ, "onErrorComplete(...)");
        return c1629570sOmLJIIJ;
    }

    public static Maybe LJJIIZ(BaseAccountFlowFragment fragment, SendCodeBySecUidOrTokenTransformer.Params params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        Maybe maybeSubscribeOn = Maybe.create(new SendCodeBySecUidOrTokenTransformer(fragment, params)).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
        return MaybeBindLifeCycleTransformerKt.LIZIZ(maybeSubscribeOn, fragment);
    }

    public static Maybe LJJIJ(BaseAccountFlowFragment fragment, C794180Uyr params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        Maybe maybeSubscribeOn = Maybe.create(new OverseasEmailSendCodeTransformer(fragment, params)).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
        return MaybeBindLifeCycleTransformerKt.LIZIZ(maybeSubscribeOn, fragment);
    }

    public static Maybe LJJIJIIJIL(BaseAccountFlowFragment fragment, String password) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(password, "password");
        Maybe maybeSubscribeOn = Maybe.create(new C794560UzT(fragment, password)).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
        return MaybeBindLifeCycleTransformerKt.LIZIZ(maybeSubscribeOn, fragment);
    }

    public static Maybe LJJJJL(VerifyPhonePasswordFragment fragment, C0V01 params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new C794340Uz7(fragment, params.LIZ, params.LIZIZ, params.LIZJ, params.LIZLLL, params.LJ)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(fragment, params, 38), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJJJJLI(VerifyInputCodeFragment fragment, C794880Uzz params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new C0V0A(fragment, params.LIZJ, params.LIZLLL, params.LIZ, params.LIZIZ, params.LJ)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(fragment, params, 39), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJIIL(AccountOverseasSetPasswordFragment fragment, C0V0N params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        Maybe maybeSubscribeOn = Maybe.create(new C0V0K(fragment, params)).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
        Maybe maybeDoOnError = MaybeBindLifeCycleTransformerKt.LIZIZ(maybeSubscribeOn, fragment).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(fragment, params, 31), 50)).doOnError(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19((BaseAccountFlowFragment) fragment, 138), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnError, "doOnError(...)");
        return maybeDoOnError;
    }

    public static Maybe LJJIJIIJI(BaseAccountFlowFragment fragment, C0V00 params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        int iLJJIIZI = LJJIIZI(params.LIZJ);
        Maybe maybeDoOnSuccess = LJJIII(fragment, new VoiceSendCodeTransformer(fragment, params.LIZ, iLJJIIZI, params.LIZLLL, params.LIZIZ, params.LIZJ, params.LJFF)).doOnError(new AConsumerS106S0100000_19((Function1) new ALambdaS34S0001000_19(iLJJIIZI, 9), 50)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS70S0201000_19(iLJJIIZI, params, fragment, 0), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static void LJJIZ(OneKeyThirdLoginForceBindFragment fragment, C794840Uzv params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        Maybe maybeSubscribeOn = Maybe.create(new C794800Uzr(fragment, params)).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
        MaybeBindLifeCycleTransformerKt.LIZIZ(maybeSubscribeOn, fragment).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(params, 152), 50)).doOnError(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(params, 153), 50)).LJIIJ(new C793690Uy4(new ALambdaS492S0200000_19(fragment, params, 36))).doOnComplete(new AActionS583S0100000_19(params, 19)).LJIIL();
    }

    public static C1629570sOm LJJJ(C0V04 params, BaseAccountFlowFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LJ) {
            Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
            C0V6U c0v6u = C793460Uxh.LIZ().LIZIZ;
            c0v6u.LIZ();
            String str = params.LIZJ;
            if (str == null) {
                str = "";
            }
            c0v6u.LJ = str;
        }
        C0V6R.LIZ = 0;
        Maybe maybeSubscribeOn = Maybe.create(new AuthorizeLoginOrBindTransformer(fragment, params.LIZ, params.LIZIZ, params.LIZJ, params.LIZLLL, params.LJ)).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
        C1629570sOm c1629570sOmLJIIJ = MaybeBindLifeCycleTransformerKt.LIZIZ(maybeSubscribeOn, fragment).LJIIJ(new C793690Uy4(new ALambdaS492S0200000_19(params, fragment, 37)));
        Intrinsics.checkNotNullExpressionValue(c1629570sOmLJIIJ, "onErrorComplete(...)");
        return c1629570sOmLJIIJ;
    }

    public static Maybe LIZIZ(C0V4D fragment, C794430UzG params, HashMap map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        C796200V5b.LIZ().LIZLLL = false;
        Maybe maybeSubscribeOn = Maybe.create(new C794350Uz8(fragment, params.LIZ, params.LIZIZ, params.LIZJ, params.LIZLLL, params.LJ, params.LJFF, params.LJI, map)).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
        return MaybeBindLifeCycleTransformerKt.LIZIZ(maybeSubscribeOn, fragment);
    }

    public static C1629570sOm LJII(ModifyMobileInputPhoneFragment fragment, String oldMobile, String notLoginTicket) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(oldMobile, "oldMobile");
        Intrinsics.checkNotNullParameter(notLoginTicket, "notLoginTicket");
        return LJJIII(fragment, new C794460UzJ(fragment.getContext(), fragment.getEnterFrom(), "change_mobile", notLoginTicket, "change_mobile", oldMobile));
    }

    public static Maybe LJIJ(OneKeyForceBindFragment fragment, String profileKey, OneLoginPhoneBean phoneBean) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(profileKey, "profileKey");
        Intrinsics.checkNotNullParameter(phoneBean, "phoneBean");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new OneKeyForceBindTransformer(fragment, profileKey)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19((BaseAccountFlowFragment) fragment, 141), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJJII(CreateSubAccountFragment fragment, Scene scene, String str) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new RegisterSubAccountTransformer(fragment, scene, str)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(fragment, scene, 34), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJJIJL(BaseAccountFlowFragment fragment, String phoneNumber, String[] simSerials) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(simSerials, "simSerials");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new C793780UyD(fragment, phoneNumber, simSerials)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(fragment, 149), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJJJJJL(BaseAccountFlowFragment fragment, PhoneNumberUtil.PhoneNumber phone, OneLoginPhoneBean maskPhoneBean) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(maskPhoneBean, "maskPhoneBean");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new OneKeyValidateTransformer(fragment, phone, maskPhoneBean)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(fragment, 155), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LIZLLL(VerifyPasswordFragment fragment, String code, String password) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(password, "password");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new C0V10(fragment, Scene.MODIFY_PASSWORD, Step.SET_PASSWORD, MapsKt__MapsKt.mapOf(TuplesKt.to("mix_mode", ProfileManager.VERSION), TuplesKt.to("password", StringUtils.encryptWithXor(password)), TuplesKt.to("mobile_type", String.valueOf(2)), TuplesKt.to("code", StringUtils.encryptWithXor(code))))).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS144S1100000_19(fragment, password, 8), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static void LJIILLIIL(String verifyTicket, final Function1 onSuccess, final Function1 onFail) {
        Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(com.bytedance.scene.Scene.SCENE_SERVICE, "aweme_employee_active"), TuplesKt.to("verify_ticket", verifyTicket), TuplesKt.to("need_bind_mobile", "0"));
        if (AccountAddLiteUserExperiment.LIZ()) {
            HashMap<String, String> mapLIZ = UserApi.LIZ();
            Intrinsics.checkNotNullExpressionValue(mapLIZ, "buildQueryLiteUserParams(...)");
            mapMutableMapOf.putAll(mapLIZ);
        }
        BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/user/login_by_verify_ticket/", mapMutableMapOf, new AbsApiCall<CommonRequestResponse>() { // from class: X.0Uxw
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                C795340V1t c795340V1t = (C795340V1t) baseApiResponse;
                if (c795340V1t != null && c795340V1t.success && c795340V1t.LIZ != null) {
                    onSuccess.invoke(c795340V1t);
                } else {
                    onFail.invoke(c795340V1t);
                }
            }
        });
    }

    public static Maybe LJIL(BaseAccountFlowFragment fragment, String phoneNumber, String password) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(password, "password");
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C793460Uxh.LIZ().LIZIZ.LIZ();
        C796200V5b.LIZ().LIZIZ = false;
        AccountLog.LIZJ("NetworkHelper login", "phone password network st");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new PhonePasswordTransformer(fragment, phoneNumber, password)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(fragment, 144), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJJIJIL(BaseAccountFlowFragment fragment, C794290Uz2 params, Step step) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(params, "params");
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C793460Uxh.LIZ().LIZIZ.LIZ();
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new ShareLoginTransformer(fragment, params.LIZ, params.LIZIZ, params.LIZJ, params.LIZLLL, params.LJ, params.LJFF, params.LJI)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS242S0300000_19(fragment, params, step, 7), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJJIL(PhoneSmsThirdLoginForceBindFragment fragment, C794850Uzw params, HashMap map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        Maybe maybeSubscribeOn = Maybe.create(new ThirdLoginForceBindAndLoginTransformer(fragment, params, map)).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
        Maybe<T> maybeDoOnComplete = MaybeBindLifeCycleTransformerKt.LIZIZ(maybeSubscribeOn, fragment).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(params, 151), 50)).LJIIJ(new C793690Uy4(new ALambdaS492S0200000_19(params, fragment, 35))).doOnComplete(new AActionS583S0100000_19(params, 17));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnComplete, "doOnComplete(...)");
        return maybeDoOnComplete;
    }

    public static Maybe LIZ(SafeMobileBindFragment fragment, C0V03 params, HashMap map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new C793580Uxt(fragment, "/passport/safe_mobile/bind/", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("mix_mode", ProfileManager.VERSION), TuplesKt.to("mobile", StringUtils.encryptWithXor(params.LIZ)), TuplesKt.to("type", StringUtils.encryptWithXor(String.valueOf(LJJIIZI(params.LJ)))), TuplesKt.to("aid", String.valueOf(AppContextManager.INSTANCE.getAppId())), TuplesKt.to("code", StringUtils.encryptWithXor(params.LIZIZ)), TuplesKt.to("verify_ticket", params.LIZJ)), params.LIZLLL, params.LJ, params.LJFF, (HashMap<String, String>) map)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(params, fragment, 27), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJ(VerifyPasswordFragment fragment, String code, String password, int i) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(password, "password");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new C0V0F(fragment, code, password, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mobile_type", String.valueOf(i))))).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19((BaseAccountFlowFragment) fragment, 135), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJIIJ(BaseAccountFlowFragment fragment, String emailNumber, String password, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(emailNumber, "emailNumber");
        Intrinsics.checkNotNullParameter(password, "password");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new EmailPasswordTransformer(fragment, emailNumber, password, z)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(fragment, 137), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJIILIIL(BaseAccountLoginFragment fragment, Step step, Scene scene, OneLoginPhoneBean phoneBean) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(phoneBean, "phoneBean");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new IntegratedCarrierLoginTransformer(fragment, step, scene, phoneBean)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS242S0300000_19(fragment, scene, step, 6), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJIJJ(BaseAccountFlowFragment fragment, OneLoginPhoneBean phoneBean, Scene scene, Step step) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneBean, "phoneBean");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C793460Uxh.LIZ().LIZIZ.LIZ();
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new C794630Uza(fragment, phoneBean, scene, step)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(fragment, step, 33), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJIJJLI(BasePhoneSmsBindFragment fragment, String phoneNumber, String smsCode, HashMap map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(smsCode, "smsCode");
        C796200V5b.LIZ().LIZJ = false;
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new PhoneBindTransformer(fragment, phoneNumber, smsCode, map)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19((BaseAccountFlowFragment) fragment, 143), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJJIIJ(BaseAccountFlowFragment fragment, String smsCode, String password, String phoneNumber) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(smsCode, "smsCode");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new C794540UzR(fragment, password, smsCode, phoneNumber)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(fragment, 148), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJJIJLIJ(BaseAccountFlowFragment fragment, String phoneNumber, String smsCodeKey, Map map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(smsCodeKey, "smsCodeKey");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new C793820UyH(fragment, phoneNumber, smsCodeKey, map)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(fragment, 150), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJJJJJ(UpSmsLoginFragment fragment, Scene scene, Step step, String verifyTicket) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new UpSmsLoginTransformer(fragment, scene, step, verifyTicket)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS242S0300000_19(fragment, scene, step, 8), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJI(BaseAccountFlowActivity activity, String target, String scene, String notLoginTicket) {
        String string;
        Bundle extras;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(notLoginTicket, "notLoginTicket");
        Intent intent = activity.getIntent();
        if (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("enter_from")) == null) {
            string = "";
        }
        Maybe maybeSubscribeOn = Maybe.create(new C794460UzJ(activity, string, target, notLoginTicket, scene, "")).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
        return MaybeBindLifeCycleTransformerKt.LIZ(maybeSubscribeOn, activity);
    }

    public static void LJJJJI(final BaseAccountFlowFragment fragment, Map params, int i, final Step step) {
        String str;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(step, "step");
        if (i == Step.ONE_KEY_LOGIN.getValue()) {
            str = "/passport/auth/origin_mobile_one_login/";
        } else if (i != Step.PHONE_SMS_LOGIN.getValue() && i != Step.PHONE_SMS_INPUT_SMS.getValue()) {
            str = "";
        } else {
            str = "/passport/mobile/origin_mobile_login/";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(params);
        HashMap<String, String> mapLIZ = UserApi.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "buildQueryLiteUserParams(...)");
        linkedHashMap.putAll(mapLIZ);
        BDAccountDelegate.getCommonRequestProxy().LIZIZ(str, linkedHashMap, new AbsApiCall<CommonRequestResponse>() { // from class: X.0Uyk
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                Context context;
                String string;
                CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse;
                if (commonRequestResponse != null) {
                    if (commonRequestResponse.success) {
                        BaseAccountFlowFragment baseAccountFlowFragment = fragment;
                        Scene scene = Scene.LOGIN;
                        Step step2 = step;
                        C810030VjK userInfo = commonRequestResponse.LIZ;
                        Intrinsics.checkNotNullExpressionValue(userInfo, "userInfo");
                        C0V6R.LJFF(baseAccountFlowFragment, scene, step2, userInfo);
                        return;
                    }
                    BaseAccountFlowFragment baseAccountFlowFragment2 = fragment;
                    if (baseAccountFlowFragment2 instanceof UnusableCheckFragment) {
                        ((UnusableCheckFragment) baseAccountFlowFragment2).aW();
                    }
                    int i2 = commonRequestResponse.error;
                    if (i2 != 1075 && i2 != 4011 && i2 != 2003 && i2 != 2004 && i2 != 2027 && i2 != 2028) {
                        switch (i2) {
                            case 1091:
                            case 1092:
                            case 1093:
                                break;
                            default:
                                if (commonRequestResponse.errorMsg == null && (context = fragment.getContext()) != null && (string = context.getString(R.string.__res_0x7f1101bd)) != null) {
                                    DmtToast.makeNegativeToast(fragment.getContext(), string).show();
                                    break;
                                }
                                break;
                        }
                        return;
                    }
                    BaseAccountFlowFragment baseAccountFlowFragment3 = fragment;
                    String errorMsg = commonRequestResponse.errorMsg;
                    Intrinsics.checkNotNullExpressionValue(errorMsg, "errorMsg");
                    C0V6R.LIZLLL(baseAccountFlowFragment3, i2, errorMsg, Scene.LOGIN, step, commonRequestResponse.data, commonRequestResponse);
                }
            }
        });
    }

    public static void LJJJJIZL(final UnusableCheckFragment fragment, Map params, int i, final Step step) {
        String str;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(step, "step");
        if (i == Step.ONE_KEY_LOGIN.getValue()) {
            str = "/passport/auth/mobile_reused_one_login/";
        } else if (i != Step.PHONE_SMS_LOGIN.getValue() && i != Step.PHONE_SMS_INPUT_SMS.getValue()) {
            str = "";
        } else {
            str = "/passport/mobile/mobile_reused_login/";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(params);
        HashMap<String, String> mapLIZ = UserApi.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "buildQueryLiteUserParams(...)");
        linkedHashMap.putAll(mapLIZ);
        BDAccountDelegate.getCommonRequestProxy().LIZIZ(str, linkedHashMap, new AbsApiCall<CommonRequestResponse>() { // from class: X.0Uyj
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse;
                if (commonRequestResponse != null) {
                    if (commonRequestResponse.success) {
                        BaseAccountFlowFragment baseAccountFlowFragment = fragment;
                        Scene scene = Scene.LOGIN;
                        Step step2 = step;
                        C810030VjK userInfo = commonRequestResponse.LIZ;
                        Intrinsics.checkNotNullExpressionValue(userInfo, "userInfo");
                        C0V6R.LJFF(baseAccountFlowFragment, scene, step2, userInfo);
                        return;
                    }
                    BaseAccountFlowFragment baseAccountFlowFragment2 = fragment;
                    if (baseAccountFlowFragment2 instanceof UnusableCheckFragment) {
                        ((UnusableCheckFragment) baseAccountFlowFragment2).aW();
                    }
                    BaseAccountFlowFragment baseAccountFlowFragment3 = fragment;
                    int i2 = commonRequestResponse.error;
                    String errorMsg = commonRequestResponse.errorMsg;
                    Intrinsics.checkNotNullExpressionValue(errorMsg, "errorMsg");
                    C0V6R.LIZLLL(baseAccountFlowFragment3, i2, errorMsg, Scene.LOGIN, step, commonRequestResponse.data, commonRequestResponse);
                }
            }
        });
    }

    public static Maybe LJJJJLL(C0V4D fragment, Step step, String code, String ticket) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new C793580Uxt(fragment, "/passport/mobile/validate_code/", MapsKt__MapsKt.mapOf(TuplesKt.to("mix_mode", ProfileManager.VERSION), TuplesKt.to("type", StringUtils.encryptWithXor(String.valueOf(LJJIIZI(step)))), TuplesKt.to("code", StringUtils.encryptWithXor(code)), TuplesKt.to("verify_ticket", ticket)), Scene.LOGIN, step, (HashMap) null, 96)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19((BaseAccountFlowFragment) fragment, 156), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJJJI(BaseAccountFlowFragment fragment, String userId, String dTicket, BaseLoginMethod lastLoginMethod) {
        String platform;
        TPLoginMethod tPLoginMethod;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(dTicket, "dTicket");
        Intrinsics.checkNotNullParameter(lastLoginMethod, "lastLoginMethod");
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C793460Uxh.LIZ().LIZIZ.LIZ();
        int iLJIIIZ = C0V5I.LJIIIZ(lastLoginMethod);
        long time = (lastLoginMethod.getExpires().getTime() - 2592000000L) / 1000;
        if (!(lastLoginMethod instanceof TPLoginMethod) || (tPLoginMethod = (TPLoginMethod) lastLoginMethod) == null || (platform = tPLoginMethod.getPlatform()) == null) {
            platform = "";
        }
        Step defaultStep = Step.NONE;
        Intrinsics.checkNotNullParameter(defaultStep, "defaultStep");
        LoginMethodName loginMethodName = lastLoginMethod.getLoginMethodName();
        if (loginMethodName != null) {
            int i = C799240VGt.LIZ[loginMethodName.ordinal()];
            if (i != 1) {
                if (i != 3) {
                    if (i == 4) {
                        defaultStep = Step.PHONE_PASSWORD_LOGIN;
                    }
                } else {
                    defaultStep = Step.THIRD_PARTY_LOGIN;
                }
            } else {
                defaultStep = Step.PHONE_SMS_LOGIN;
            }
        }
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new TrustedEnvLoginTransformer(fragment, userId, dTicket, iLJIIIZ, time, platform, defaultStep.getValue())).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(fragment, 154), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJJ(PhoneSmsForceBindFragment fragment, String profileKey, String phoneNumber, String smsCode, HashMap map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(profileKey, "profileKey");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(smsCode, "smsCode");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new PhoneSmsForceBindTransformer(fragment, profileKey, phoneNumber, smsCode, map)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19((BaseAccountFlowFragment) fragment, 145), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static void LJIIIZ(C794920V0d bindParams, String email, String password, Function1 function1, Function0 function0) {
        Intrinsics.checkNotNullParameter(bindParams, "bindParams");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        BaseAccountFlowFragment baseAccountFlowFragment = bindParams.LIZJ;
        Maybe maybeSubscribeOn = Maybe.create(new C794930V0e(bindParams)).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeSubscribeOn, "subscribeOn(...)");
        C1629570sOm c1629570sOmLJIIJ = MaybeBindLifeCycleTransformerKt.LIZIZ(maybeSubscribeOn, baseAccountFlowFragment).LJIIJ(new C793690Uy4(new ALambdaS492S0200000_19(baseAccountFlowFragment, (BaseAccountFlowFragment) function1, (Function1<? super String, Unit>) 29)));
        AFunctionS452S0100000_19 aFunctionS452S0100000_19 = new AFunctionS452S0100000_19((Function1) new ALambdaS40S2100000_19(baseAccountFlowFragment, email, password, 3), 4);
        ObjectHelper.requireNonNull(aFunctionS452S0100000_19, "mapper is null");
        new MaybeFlatten(c1629570sOmLJIIJ, aFunctionS452S0100000_19).doOnComplete(new AActionS583S0100000_19(function0, 16)).LJIIL();
    }

    public static C1629570sOm LJJJIL(BaseAccountFlowFragment fragment, Scene scene, Step step, String unbindSecUids, String smsCodeKey) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(unbindSecUids, "unbindSecUids");
        Intrinsics.checkNotNullParameter(smsCodeKey, "smsCodeKey");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        return LJJIII(fragment, new C794980V0j(fragment, scene, step, MapsKt__MapsKt.mapOf(TuplesKt.to("unbind_sec_uids", unbindSecUids), TuplesKt.to("sms_code_key", smsCodeKey), TuplesKt.to(com.bytedance.scene.Scene.SCENE_SERVICE, "unbind_mobile_for_login"))));
    }

    public static C1629570sOm LJJJJ(BaseAccountFlowFragment fragment, Scene scene, Step step, String ticket, String code) {
        Map mapMapOf;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(code, "code");
        String str = "/passport/safe_mobile/unbind/";
        if (StringUtilsKt.isNonNullOrEmpty(ticket)) {
            mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("mix_mode", ProfileManager.VERSION), TuplesKt.to("verify_ticket", ticket));
        } else {
            mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("mix_mode", ProfileManager.VERSION), TuplesKt.to("type", StringUtils.encryptWithXor(String.valueOf(LJJIIZI(step)))), TuplesKt.to("code", StringUtils.encryptWithXor(code)));
        }
        return LJJIII(fragment, new C793580Uxt(fragment, str, mapMapOf, scene, step, (HashMap) null, 96));
    }

    public static Maybe LJJI(BaseAccountFlowFragment fragment, String phoneNumber, String code, boolean z, Map map, SendCodeBySecUidOrTokenTransformer.Params params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(code, "code");
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        C793460Uxh.LIZ().LIZIZ.LIZ();
        C796200V5b.LIZ().LIZIZ = false;
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new PhoneSmsLoginTransformer(fragment, phoneNumber, code, z, map, params)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(fragment, 146), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LIZJ(C0V4D fragment, String phoneNumber, String code, String ticket, Step step, HashMap map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(step, "step");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new C793580Uxt(fragment, "/passport/staff_relation_mobile/change/", MapsKt__MapsKt.mapOf(TuplesKt.to("mix_mode", ProfileManager.VERSION), TuplesKt.to("ticket", ticket), TuplesKt.to("mobile", StringUtils.encryptWithXor(phoneNumber)), TuplesKt.to("type", StringUtils.encryptWithXor(String.valueOf(LJJIIZI(step)))), TuplesKt.to("code", StringUtils.encryptWithXor(code)), TuplesKt.to("kick_other", ProfileManager.VERSION)), Scene.MODIFY_PHONE, Step.OPERATOR_MOBILE_CHANGE, map, 32)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19((BaseAccountFlowFragment) fragment, 134), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJFF(C0V4D fragment, String phoneNumber, String code, String ticket, Step step, HashMap map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(step, "step");
        Maybe<T> maybeDoOnSuccess = LJJIII(fragment, new C793580Uxt(fragment, "/passport/safe_mobile/change/", MapsKt__MapsKt.mapOf(TuplesKt.to("mix_mode", ProfileManager.VERSION), TuplesKt.to("ticket", ticket), TuplesKt.to("mobile", StringUtils.encryptWithXor(phoneNumber)), TuplesKt.to("type", StringUtils.encryptWithXor(String.valueOf(LJJIIZI(step)))), TuplesKt.to("aid", String.valueOf(AppContextManager.INSTANCE.getAppId())), TuplesKt.to("code", StringUtils.encryptWithXor(code)), TuplesKt.to("kick_other", ProfileManager.VERSION)), Scene.MODIFY_PHONE, Step.SAFE_MOBILE_CHANGE, map, 32)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19((BaseAccountFlowFragment) fragment, 136), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }

    public static Maybe LJJIIJZLJL(BaseAccountFlowFragment fragment, String phoneNumber, Scene scene, Step step, String str, String str2, int i, boolean z, String str3, String str4, String str5, boolean z2, Integer num, Integer num2, String str6, String str7, int i2) {
        int iLJJIIZI;
        Bundle arguments;
        Integer num3 = num;
        String str8 = str6;
        boolean z3 = z2;
        String oldPhoneNumber = str4;
        String unusableMobileTicket = str3;
        boolean z4 = z;
        Integer num4 = num2;
        int i3 = i;
        String shareTicket = str2;
        String ticket = str;
        String enterFrom = "";
        if ((i2 & 16) != 0) {
            ticket = "";
        }
        if ((i2 & 32) != 0) {
            shareTicket = "";
        }
        if ((i2 & 64) != 0) {
            i3 = -1;
        }
        if ((i2 & 128) != 0) {
            z4 = false;
        }
        if ((i2 & 256) != 0) {
            unusableMobileTicket = "";
        }
        if ((i2 & 512) != 0) {
            oldPhoneNumber = "";
        }
        if ((i2 & 1024) == 0) {
            enterFrom = str5;
        }
        if ((i2 & 2048) != 0) {
            z3 = false;
        }
        String str9 = null;
        if ((i2 & 4096) != 0) {
            num3 = null;
        }
        if ((i2 & 8192) != 0) {
            num4 = null;
        }
        if ((i2 & 16384) != 0) {
            str8 = null;
        }
        if ((i2 & 32768) == 0) {
            str9 = str7;
        }
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(shareTicket, "shareTicket");
        Intrinsics.checkNotNullParameter(unusableMobileTicket, "unusableMobileTicket");
        Intrinsics.checkNotNullParameter(oldPhoneNumber, "oldPhoneNumber");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (step == Step.CHANGE_MOBILE && (arguments = fragment.getArguments()) != null && arguments.getBoolean("need_rebind_rules", false)) {
            iLJJIIZI = 52;
        } else {
            iLJJIIZI = LJJIIZI(step);
        }
        Maybe maybeDoOnSuccess = LJJIII(fragment, new SendCodeTransformer(fragment, phoneNumber, iLJJIIZI, scene, step, ticket, shareTicket, i3, z4, unusableMobileTicket, oldPhoneNumber, enterFrom, z3, num3, num4, str8, str9)).doOnError(new AConsumerS106S0100000_19((Function1) new ALambdaS123S0101000_19(iLJJIIZI, fragment, 0), 50)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS17S1001000_19(phoneNumber, iLJJIIZI, 1), 50));
        Intrinsics.checkNotNullExpressionValue(maybeDoOnSuccess, "doOnSuccess(...)");
        return maybeDoOnSuccess;
    }
}

package com.ss.android.ugc.aweme.account.business.trusted;

import X.C0V5I;
import X.C0VE2;
import X.C409001bh;
import X.C795410V2a;
import X.C800360VLb;
import X.HandlerC789710Ure;
import Y.AComparatorS72S0000000_19;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodName;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.common.TPLoginMethod;
import com.ss.android.ugc.aweme.account.business.experiment.AccountIntegratedLoginOpt;
import com.ss.android.ugc.aweme.account.business.login.BaseLoginFlowFactory;
import com.ss.android.ugc.aweme.account.business.login.LoginFlowFactory;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.CommonUserInfo;
import com.ss.android.ugc.aweme.user.trusted.TrustUserResponseModel;
import com.ss.android.ugc.aweme.user.trusted.TrustedEnvApi;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS138S0400000_19;
import kotlin.jvm.internal.ALambdaS31S0500000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class TrustedEnv2 {
    public static boolean LIZ;
    public static boolean LIZIZ;

    public static void LJ(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BaseLoginMethod baseLoginMethod = (BaseLoginMethod) it.next();
            StringBuilder sb = new StringBuilder("Last login method: ");
            sb.append(baseLoginMethod);
            sb.append(", method name: ");
            sb.append(baseLoginMethod.getLoginMethodName());
            sb.append(", uid: ");
            sb.append(baseLoginMethod.getUid());
            sb.append(", last login time: ");
            sb.append(baseLoginMethod.getLoginTime());
            if (baseLoginMethod instanceof TPLoginMethod) {
                sb.append(", tp_name: ");
                TPLoginMethod tPLoginMethod = (TPLoginMethod) baseLoginMethod;
                sb.append(tPLoginMethod.getThirdPartyUserInfo().getUserName());
                sb.append(", tp_avatar: ");
                sb.append(tPLoginMethod.getThirdPartyUserInfo().getAvatarUrl());
            }
            sb.append(", username: ");
            sb.append(baseLoginMethod.getCommonUserInfo().getUserName());
            sb.append(", avatar: ");
            sb.append(baseLoginMethod.getCommonUserInfo().getAvatarUrl());
            sb.append(", secUid: ");
            sb.append(baseLoginMethod.getCommonUserInfo().getSecUid());
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            AccountLog.LIZJ("TrustedEnv2", string);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment] */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, com.ss.android.ugc.aweme.account.business.common.Step] */
    public static BaseAccountFlowFragment LIZJ(Bundle bundle, BaseLoginMethod baseLoginMethod) {
        BaseAccountFlowFragment baseAccountFlowFragmentLIZLLL;
        if (bundle.getBoolean("SHOW_HALF_PAGE_WHEN_LOGIN", false)) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Step.CHAIN_ONE_KEY_LOGIN;
            }
            return LoginFlowFactory.LIZJ.LIZJ((Step) callScope.getCallResult().value, bundle);
        }
        LoginFlowFactory loginFlowFactory = LoginFlowFactory.LIZJ;
        String strName = baseLoginMethod.getLoginMethodName().name();
        loginFlowFactory.getClass();
        if (Intrinsics.areEqual(strName, "PHONE_SMS")) {
            bundle.putBoolean("can_back_to_last_page", false);
            baseAccountFlowFragmentLIZLLL = loginFlowFactory.LIZLLL(Step.PHONE_SMS_LOGIN, bundle);
        } else if (Intrinsics.areEqual(strName, "PHONE_NUMBER_PASS")) {
            baseAccountFlowFragmentLIZLLL = loginFlowFactory.LIZLLL(Step.PHONE_PASSWORD_LOGIN, bundle);
        } else {
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = loginFlowFactory.LIZLLL(Step.CHAIN_ONE_KEY_LOGIN, bundle);
            }
            baseAccountFlowFragmentLIZLLL = (BaseAccountFlowFragment) callScope2.getCallResult().value;
        }
        return BaseLoginFlowFactory.LIZ(baseAccountFlowFragmentLIZLLL);
    }

    public static void LIZIZ(LifecycleOwner owner, List lastLoginMethods, HandlerC789710Ure handler) {
        TPLoginMethod tPLoginMethod;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(lastLoginMethods, "lastLoginMethods");
        Intrinsics.checkNotNullParameter(handler, "handler");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fetching /passport/device/trust_users/,lastLoginMethods.size is ");
        sb.append(lastLoginMethods.size());
        AccountLog.LIZJ("TrustedEnv2", StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(lastLoginMethods, 10));
        Iterator it = lastLoginMethods.iterator();
        while (it.hasNext()) {
            BaseLoginMethod baseLoginMethod = (BaseLoginMethod) it.next();
            String secUid = baseLoginMethod.getSecUid();
            String strLIZIZ = C800360VLb.LIZIZ(baseLoginMethod.getSecUid());
            int iLJIIIZ = C0V5I.LJIIIZ(baseLoginMethod);
            long loginTime = baseLoginMethod.getLoginTime();
            String platform = null;
            if ((baseLoginMethod instanceof TPLoginMethod) && (tPLoginMethod = (TPLoginMethod) baseLoginMethod) != null) {
                platform = tPLoginMethod.getPlatform();
            }
            arrayList.add(new C795410V2a(secUid, strLIZIZ, iLJIIIZ, loginTime, platform));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (!((Boolean) AccountIntegratedLoginOpt.LIZIZ.getValue()).booleanValue()) {
            handler.LJII(1000L);
        }
        Lazy lazy = TrustedEnvApi.LIZ;
        TrustedEnvApi.LIZ(owner, arrayList, false, new ALambdaS903S0100000_19(handler, (HandlerC789710Ure<C0VE2>) 314));
    }

    public static BaseAccountFlowFragment LIZ(Bundle bundle, List list, List list2) {
        Object next;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trustEnvUserList.size  is ");
        sb.append(list.size());
        AccountLog.LIZJ("TrustedEnv2", StringBuilderCache.release(sb));
        Object obj = null;
        if (list.size() == 1) {
            TrustUserResponseModel trustUserResponseModel = (TrustUserResponseModel) list.get(0);
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                if (Intrinsics.areEqual(((BaseLoginMethod) next2).getSecUid(), ((TrustUserResponseModel) list.get(0)).LIZLLL())) {
                    obj = next2;
                    break;
                }
            }
            BaseLoginMethod baseLoginMethod = (BaseLoginMethod) obj;
            if (baseLoginMethod == null) {
                baseLoginMethod = new BaseLoginMethod("", LoginMethodName.DEFAULT, new CommonUserInfo("", "", ""), new Date(System.currentTimeMillis() + 2592000000L));
            }
            String strLIZLLL = trustUserResponseModel.LIZLLL();
            Intrinsics.checkNotNull(strLIZLLL);
            String strLJ = trustUserResponseModel.LJ();
            Intrinsics.checkNotNull(strLJ);
            String strLIZIZ = trustUserResponseModel.LIZIZ();
            Intrinsics.checkNotNull(strLIZIZ);
            bundle.putParcelable("trusted_env_page_config", new TrustedEnvFragmentConfig(strLIZLLL, strLJ, strLIZIZ, C800360VLb.LIZIZ(trustUserResponseModel.LIZLLL()), baseLoginMethod));
            bundle.putInt("trusted_env_page_configs_available_count", 1);
            return LoginFlowFactory.LIZJ.LIZJ(Step.TRUSTED_ENV_LOGIN, bundle);
        }
        List<TrustUserResponseModel> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS72S0000000_19(22));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        for (TrustUserResponseModel trustUserResponseModel2 : listSortedWith) {
            String strLIZLLL2 = trustUserResponseModel2.LIZLLL();
            Intrinsics.checkNotNull(strLIZLLL2);
            String strLJ2 = trustUserResponseModel2.LJ();
            Intrinsics.checkNotNull(strLJ2);
            String strLIZIZ2 = trustUserResponseModel2.LIZIZ();
            Intrinsics.checkNotNull(strLIZIZ2);
            String strLIZIZ3 = C800360VLb.LIZIZ(trustUserResponseModel2.LIZLLL());
            Iterator it2 = list2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(((BaseLoginMethod) next).getSecUid(), trustUserResponseModel2.LIZLLL())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            BaseLoginMethod baseLoginMethod2 = (BaseLoginMethod) next;
            if (baseLoginMethod2 == null) {
                baseLoginMethod2 = new BaseLoginMethod("", LoginMethodName.DEFAULT, new CommonUserInfo("", "", ""), new Date(System.currentTimeMillis() + 2592000000L));
            }
            arrayList.add(new TrustedEnvFragmentConfig(strLIZLLL2, strLJ2, strLIZIZ2, strLIZIZ3, baseLoginMethod2));
        }
        ArrayList<? extends Parcelable> arrayListLIZ = C409001bh.LIZ(CollectionsKt___CollectionsKt.take(arrayList, 3));
        bundle.putParcelable("trusted_env_page_config", (Parcelable) CollectionsKt___CollectionsKt.first((List) arrayListLIZ));
        bundle.putParcelableArrayList("trusted_env_page_configs", arrayListLIZ);
        bundle.putInt("trusted_env_page_configs_available_count", list.size());
        return LoginFlowFactory.LIZJ.LIZJ(Step.TRUSTED_ENV_LOGIN, bundle);
    }

    public static HandlerC789710Ure LIZLLL(LifecycleOwner lifecycleOwner, Bundle bundle, BaseAccountFlowFragment baseAccountFlowFragment, List list, List list2, Function1 function1) {
        HandlerC789710Ure handlerC789710Ure = new HandlerC789710Ure(lifecycleOwner, new ALambdaS138S0400000_19(function1, (Function1<? super BaseAccountFlowFragment, Unit>) baseAccountFlowFragment, (BaseAccountFlowFragment) list2, (List<String>) list, (List<? extends BaseLoginMethod>) 4), new ALambdaS31S0500000_19(function1, (Function1<? super BaseAccountFlowFragment, Unit>) baseAccountFlowFragment, (BaseAccountFlowFragment) list2, (List<String>) bundle, (Bundle) list, (List<? extends BaseLoginMethod>) 2));
        QmiHandler.setName2(handlerC789710Ure, "TrustedEnv2_getTimeoutHandler");
        return handlerC789710Ure;
    }
}

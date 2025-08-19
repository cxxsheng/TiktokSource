package com.ss.android.ugc.aweme.recuser.core.api;

import X.C19326710cY;
import X.C19326810cZ;
import X.C19343610fH;
import X.C971390bHC;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import com.ss.android.ugc.aweme.recuser.service.RecommendRequestApiImpl$recommendList$1;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecommendApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS325S0000000_27.get$arr$(1345));

    @JvmStatic
    public static final Observable<BaseResponse> LIZ(C19326810cZ params) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(params, "params");
        RelationApi relationApi = (RelationApi) LIZ.getValue();
        String str = params.LIZ;
        String str2 = params.LIZIZ;
        String str3 = params.LIZJ;
        Integer num = params.LIZLLL;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        Observable<BaseResponse> observableDoOnNext = relationApi.dislikeRecommend(str, str2, str3, iIntValue).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(params, 807), 133));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }

    @JvmStatic
    public static final Observable LIZIZ(C19326710cY params, int i, RecommendRequestApiImpl$recommendList$1 provider) {
        String string;
        Integer numInvoke;
        String strInvoke;
        Observable<RecommendList> observableRecommendList;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(provider, "provider");
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(provider).second;
        Function0<String> function0 = params.LJIIJ;
        if (function0 != null) {
            string = function0.invoke();
        } else {
            string = null;
        }
        String str2 = "";
        String stringValue = ABManager.getInstance().getStringValue(true, "recommend_top_userIds", 31744, "");
        if (TextUtils.isEmpty(stringValue)) {
            stringValue = "";
        } else {
            Intrinsics.checkNotNull(stringValue);
        }
        if (!TextUtils.isEmpty(stringValue)) {
            StringBuilder sb = new StringBuilder();
            String stringValue2 = ABManager.getInstance().getStringValue(true, "recommend_top_userIds", 31744, "");
            if (!TextUtils.isEmpty(stringValue2)) {
                Intrinsics.checkNotNull(stringValue2);
                str2 = stringValue2;
            }
            sb.append(str2);
            if (!TextUtils.isEmpty(string)) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(string);
            }
            string = sb.toString();
        }
        if (params.LJIILLIIL) {
            RelationApi relationApi = (RelationApi) LIZ.getValue();
            Intrinsics.checkNotNull(str);
            observableRecommendList = relationApi.recommendListV2(str, params.LJIIZILJ);
        } else {
            RelationApi relationApi2 = (RelationApi) LIZ.getValue();
            Intrinsics.checkNotNull(str);
            Integer numValueOf = Integer.valueOf(params.LIZ);
            Integer numValueOf2 = Integer.valueOf(i);
            int i2 = params.LIZIZ;
            String str3 = params.LIZJ;
            String str4 = params.LJIIIZ;
            Function0<Integer> function02 = params.LJ;
            if (function02 != null) {
                numInvoke = function02.invoke();
            } else {
                numInvoke = null;
            }
            Integer numValueOf3 = Integer.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ());
            Integer numValueOf4 = Integer.valueOf(params.LJFF);
            String str5 = params.LJI;
            String str6 = params.LJII;
            String str7 = params.LJIIIIZZ;
            String str8 = params.LIZLLL;
            Function0<String> function03 = params.LJIILIIL;
            if (function03 != null) {
                strInvoke = function03.invoke();
            } else {
                strInvoke = null;
            }
            int i3 = C971390bHC.LIZ;
            int intValue = SettingsManager.getInstance().getIntValue("douyin_mutual_all_t1", -1);
            if (intValue < 0) {
                intValue = C971390bHC.LIZ;
            }
            String str9 = params.LJIILJJIL;
            boolean z = params.LJIILL;
            Integer num = numInvoke;
            observableRecommendList = relationApi2.recommendList(str, numValueOf, numValueOf2, i2, str3, str4, num, numValueOf3, numValueOf4, str5, str6, str7, str8, 0, string, strInvoke, intValue, str9, z ? 1 : 0, ObjectExtKt.toInt(false));
        }
        Observable<R> map = observableRecommendList.map(new AFunctionS470S0100000_38(AFLambdaS396S0000000_38.get$arr$(446), 26));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}

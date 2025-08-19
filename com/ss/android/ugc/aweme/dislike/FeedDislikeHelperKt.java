package com.ss.android.ugc.aweme.dislike;

import X.C039S;
import X.C19P2;
import X.C2077707yG;
import X.C840490WrM;
import X.C942450aWW;
import Y.AConsumerS131S0100000_44;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.dislike.api.FeedDislikeApi;
import com.ss.android.ugc.aweme.downgradeimpl.GoldLikeInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.goldlike.IGoldLikeInteraction;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.ugc.aweme.StandardBarInfoStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedDislikeHelperKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS342S0000000_44.get$arr$(352));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(187));
    public static final Set<String> LIZJ = new LinkedHashSet();

    public static final boolean LIZIZ(Aweme aweme) {
        List<StandardBarInfoStruct> list;
        if (aweme != null && (list = aweme.standardBarInfoList) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((StandardBarInfoStruct) it.next()).bizScene == 6) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZJ(Aweme aweme, String str) {
        IGoldLikeInteraction iGoldLikeInteractionLIZ = GoldLikeInteractionDowngradeImpl.LIZ();
        if (ComplianceServiceProvider.businessService().isGuestMode() || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || C942450aWW.LIZ.LIZIZ() != 1 || C2077707yG.LIZ(aweme) || !CollectionsKt___CollectionsKt.contains((Set) LIZIZ.getValue(), str) || (iGoldLikeInteractionLIZ != null && iGoldLikeInteractionLIZ.shouldShowGoldLikeFeedButton(aweme))) {
            return false;
        }
        return true;
    }

    public static void LIZ(final Aweme aweme, final String eventType) {
        String str;
        final String str2 = "";
        final boolean z = false;
        final HandleVideoMethod handleVideoMethod = HandleVideoMethod.RM_AND_PLAY_NEXT;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SchoolService schoolService = SchoolService.INSTANCE;
        if (schoolService.LJIILL()) {
            if (schoolService.LJIILJJIL(aweme)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("new_school", str);
        }
        FeedDislikeApi feedDislikeApi = (FeedDislikeApi) LIZ.getValue();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        feedDislikeApi.disLikeAweme(aid, linkedHashMap).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.dislike.FeedDislikeHelperKt$dislikeCurrentAweme$res$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                if (z) {
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), C840490WrM.LIZIZ());
                }
                HandleVideoMethod handleVideoMethod2 = handleVideoMethod;
                if (handleVideoMethod2 == HandleVideoMethod.RM_AND_PLAY_NEXT) {
                    EventBusWrapper.post(new DeleteAwemeEvent(aweme, eventType, str2));
                } else if (handleVideoMethod2 == HandleVideoMethod.PLAY_NEXT) {
                    EventBusWrapper.post(new C039S(aweme, eventType));
                }
                Aweme aweme2 = aweme;
                String str3 = eventType;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                String str5 = str2;
                if (str5 != null) {
                    str4 = str5;
                }
                C19P2.LIZ(aweme2, str3, str4);
                return Unit.INSTANCE;
            }
        }, 32), new AConsumerS131S0100000_44((Function1) AFLambdaS356S0000000_4.get$arr$(238), 32));
    }
}

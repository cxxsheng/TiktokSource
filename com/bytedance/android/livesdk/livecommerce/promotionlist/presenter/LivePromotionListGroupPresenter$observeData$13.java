package com.bytedance.android.livesdk.livecommerce.promotionlist.presenter;

import X.C2214471Bf0;
import X.C2214481Bf1;
import X.C2344951Gjy;
import X.C2346411GmK;
import X.C622230OLy;
import X.InterfaceC1702306eo;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final /* synthetic */ class LivePromotionListGroupPresenter$observeData$13 extends FunctionReferenceImpl implements Function1<C2344951Gjy, Unit> {
    public LivePromotionListGroupPresenter$observeData$13(Object obj) {
        super(1, obj, LivePromotionListGroupPresenter.class, "logLiveListShowEvent", "logLiveListShowEvent(Lcom/bytedance/android/livesdk/livecommerce/promotionlist/viewmodel/LivePromotionListEvent$LogLiveListShowEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C2344951Gjy c2344951Gjy) {
        invoke2(c2344951Gjy);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C2344951Gjy p0) {
        String str;
        String strOptString;
        boolean z;
        String str2;
        String str3;
        C2346411GmK c2346411GmKLJIILLIIL;
        InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1;
        ECLivePerformanceMonitor value;
        JSONObject jSONObjectOrNull;
        Intrinsics.checkNotNullParameter(p0, "p0");
        LivePromotionListGroupPresenter livePromotionListGroupPresenter = (LivePromotionListGroupPresenter) this.receiver;
        if (!livePromotionListGroupPresenter.i) {
            livePromotionListGroupPresenter.i = true;
            if (livePromotionListGroupPresenter.LLJJL().G) {
                str = "livesdk_live_list_show";
            } else {
                str = "livesdk_live_list_show_linkmic";
            }
            String extraEntranceInfo = livePromotionListGroupPresenter.LLJJL().gl1().getExtraEntranceInfo();
            if (extraEntranceInfo != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(extraEntranceInfo)) != null) {
                strOptString = jSONObjectOrNull.optString("preview_coupon_id");
            } else {
                strOptString = null;
            }
            C622230OLy c622230OLy = new C622230OLy(str, livePromotionListGroupPresenter.LLJJL().hl1());
            if (strOptString != null && strOptString.length() > 0) {
                c622230OLy.LIZJ("preview_coupon_id", strOptString);
                c622230OLy.LIZJ("preview_extra_info", "ecom");
            } else {
                c622230OLy.LIZJ("preview_coupon_id", GeckoXAdapter.INVALID_BUCKET_ID);
            }
            String openMethod = livePromotionListGroupPresenter.LLJJL().gl1().getOpenMethod();
            if (openMethod == null) {
                openMethod = "other";
            }
            c622230OLy.LIZJ("live_list_from", openMethod);
            List<PromotionCategory> list = livePromotionListGroupPresenter.LLJJL().Yk1().LIZ;
            if (list != null && !list.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            c622230OLy.LIZJ("has_prd_tab", str2);
            c622230OLy.LJII(null);
            if (livePromotionListGroupPresenter.LLJJL().G && (c2346411GmKLJIILLIIL = livePromotionListGroupPresenter.LLJLIL().LJIILLIIL()) != null && (interfaceC1702306eoEl1 = c2346411GmKLJIILLIIL.el1()) != null && (value = interfaceC1702306eoEl1.getValue()) != null) {
                ECLivePerformanceMonitor.LJIL(value, false, "0", livePromotionListGroupPresenter.getView(), 4);
            }
            C2214481Bf1.LIZ.getClass();
            C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Live");
            Pair[] pairArr = new Pair[2];
            switch (livePromotionListGroupPresenter.LLJJL().B) {
                case 0:
                    str3 = LiveAudienceAvatarConfig.DEFAULT;
                    break;
                case 1:
                    str3 = "list_change";
                    break;
                case 2:
                    str3 = "explaining_change";
                    break;
                case 3:
                    str3 = "back_from_other_page";
                    break;
                case 4:
                    str3 = "refresh";
                    break;
                case 5:
                    str3 = "cache";
                    break;
                case 6:
                    str3 = "update_when_cache";
                    break;
                case 7:
                    str3 = "select_tab";
                    break;
                case 8:
                    str3 = "update_list";
                    break;
                default:
                    str3 = "";
                    break;
            }
            pairArr[0] = TuplesKt.to("show_type", str3);
            pairArr[1] = TuplesKt.to("is_default_tab", String.valueOf(livePromotionListGroupPresenter.LLJJL().G));
            c2214471Bf0LIZ.LJIIIZ(MapsKt__MapsKt.mapOf(pairArr), "good_list", "good_list");
        }
    }
}

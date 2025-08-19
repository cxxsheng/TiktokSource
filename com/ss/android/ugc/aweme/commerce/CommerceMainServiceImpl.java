package com.ss.android.ugc.aweme.commerce;

import X.AbstractC1023460cdB;
import X.AnonymousClass1980;
import X.C029F;
import X.C029G;
import X.C0VMG;
import X.C1027220cjF;
import X.C1027860ckH;
import X.C1272600j71;
import X.C1554280qRL;
import X.C1554510qRi;
import X.C21629519e6;
import X.C2249061Cth;
import X.C562600LvD;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.commerce.service.env.ICommerceMainService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class CommerceMainServiceImpl implements ICommerceMainService {
    public static volatile CommerceMainServiceImpl LIZ;

    public static CommerceMainServiceImpl LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (CommerceMainServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CommerceMainServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.env.ICommerceMainService
    public final ILiveOuterService LJI() {
        return LiveOuterService.LLLLLLIL();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.env.ICommerceMainService
    @Deprecated(message = "会触发直播初始化，造成ANR")
    public final ILive LIZIZ() {
        return LiveOuterService.LLLLLLIL().getLive();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.env.ICommerceMainService
    public final void LJFF(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        C562600LvD.LIZ = abstractC1023460cdB;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.env.ICommerceMainService
    public final void onFinish(Activity previewActivity) {
        Intrinsics.checkNotNullParameter(previewActivity, "previewActivity");
        C1272600j71.LIZ(previewActivity);
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.env.ICommerceMainService
    public final boolean LIZLLL(Aweme aweme) {
        if (!CommonAdDataBaseUtils.LJJJJL(aweme) && !CommonAdDataBaseUtils.LJJLI(aweme) && !CommonAdDataBaseUtils.LJJJLL(aweme) && !CommonAdDataBaseUtils.LJJLIIIIJ(aweme)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.env.ICommerceMainService
    public final void LJII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ((C0VMG) AccountProxyService.bindService()).LIZIZ((Activity) context, "", null, null);
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.env.ICommerceMainService
    public final void LIZ(Context context, Aweme aweme) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (CommonAdDataBaseUtils.LJJJJL(aweme)) {
            AnonymousClass1980.LJJJJJL(context, aweme, "draw_ad", null);
        } else {
            if (!CommonAdDataBaseUtils.LJJLI(aweme) && !CommonAdDataBaseUtils.LJJJLL(aweme)) {
                return;
            }
            AnonymousClass1980.LJJLIIIJ(context, aweme, "draw_ad", "card");
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.env.ICommerceMainService
    public final void LJ(String str, Map<String, String> options, Context context) {
        Intrinsics.checkNotNullParameter(options, "options");
        if (C1554510qRi.LIZ(null, str, context, 1)) {
            Intrinsics.checkNotNull(str);
            C029F c029fLIZ = C029G.LIZ(str);
            for (Map.Entry entry : ((HashMap) options).entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                if (!TextUtils.isEmpty(str3)) {
                    c029fLIZ.LIZ(str2, str3);
                }
            }
            String string = c029fLIZ.LIZIZ().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (C1027220cjF.LIZIZ().getCommerceBulletExperiment()) {
                string = BulletUriBuilder.LIZ(string, null);
            }
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJIIIZ(string);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.env.ICommerceMainService
    public final void logCommerceTag(Context context, Aweme aweme, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!CommonAdDataBaseUtils.LJJLI(aweme) && !CommonAdDataBaseUtils.LJJJLL(aweme)) {
            AnonymousClass1980.onRawAdEvent(context, "shopping_click", aweme, AnonymousClass1980.LJIIL(context, aweme));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("group_id", aweme.getAid());
                if (C21629519e6.LJJJJLL(aweme)) {
                    MobClickHelper.onEvent(context, "click_mine_product", str, "0", "0", jSONObject);
                    C1027860ckH c1027860ckH = new C1027860ckH();
                    c1027860ckH.LJ = str;
                    c1027860ckH.LJFF = aweme.getAid();
                    c1027860ckH.LIZ = Boolean.FALSE;
                    C1027220cjF.LIZIZ().logCommerceEvents("click_mine_product", c1027860ckH);
                } else {
                    MobClickHelper.onEvent(context, "click_cart", str, "0", "0", jSONObject);
                }
                if (CommonAdDataBaseUtils.LJJJJL(aweme)) {
                    AnonymousClass1980.LJJIFFI(context, aweme, "draw_ad");
                }
                if (CommonAdDataBaseUtils.LJJJJL(aweme)) {
                    AnonymousClass1980.LJJJJLI(context, aweme, null, null);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.com218", "postAdsEvent", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        AnonymousClass1980.LJJLIIIJ(context, aweme, "draw_ad", "cart");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.env.ICommerceMainService
    public final void LIZJ(String str, Activity activity, String str2, boolean z, boolean z2) {
        C1554510qRi.LJ(str, activity, str2, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.env.ICommerceMainService
    public final void openWebUrl(String str, Activity fromAct, String str2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(fromAct, "fromAct");
        C1554510qRi.LIZLLL(str, fromAct, str2, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.env.ICommerceMainService
    public final boolean openAdWebUrl(Context context, String str, String str2, boolean z, Map<String, String> map, boolean z2) {
        String strLIZ = str;
        if (C1027220cjF.LIZIZ().getCommerceBulletExperiment()) {
            strLIZ = BulletUriBuilder.LIZ(strLIZ, null);
        }
        return AdContainerServiceProvider.LIZ().LJIIL(new C1554280qRL(context, strLIZ, str2, z, map, z2, null, null, 4032));
    }
}

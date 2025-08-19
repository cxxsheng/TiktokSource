package com.ss.android.ugc.aweme.live;

import X.AbstractC1566370qkq;
import X.AnonymousClass1980;
import X.C146D;
import X.C1550160qKh;
import X.C1552580qOb;
import X.C1554280qRL;
import X.C1555220qSr;
import X.C1556190qUQ;
import X.C1556550qV0;
import X.C1975207hj;
import X.C197Q;
import X.C19818012Zb;
import X.C19818112Zc;
import X.C2359211HGq;
import X.C631940Ojl;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdLiveWidgetPowerDowngradeOpt;
import com.ss.android.ugc.aweme.commercialize.widget.AdFeedLiveBottomBarWidget;
import com.ss.android.ugc.aweme.commercialize.widget.AdFeedLiveWebCardWidget;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserPermissionStruct;
import com.ss.android.ugc.aweme.settings.AdDouplusOperatorSpecificIcon;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LiveAdSupportService implements IAdSupportService {
    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final String LJIIIZ() {
        return "cardClick";
    }

    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final void LJIIZILJ() {
    }

    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final Map<String, String> LJII() {
        return AdCardServiceImpl.LIZ().getCardDataMap();
    }

    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final C197Q getAdPopupPageWidget() {
        IAdLandPageService.Companion.getClass();
        return C1550160qKh.LIZ().getAdPopupPageWidget();
    }

    public static IAdSupportService LJIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdSupportService.class, false);
        if (serviceFromMap != null) {
            return (IAdSupportService) serviceFromMap;
        }
        if (MonsterSingleTon.com_ss_android_ugc_aweme_live_LiveAdSupportService == null) {
            synchronized (IAdSupportService.class) {
                if (MonsterSingleTon.com_ss_android_ugc_aweme_live_LiveAdSupportService == null) {
                    MonsterSingleTon.com_ss_android_ugc_aweme_live_LiveAdSupportService = new LiveAdSupportService();
                }
            }
        }
        return (LiveAdSupportService) MonsterSingleTon.com_ss_android_ugc_aweme_live_LiveAdSupportService;
    }

    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final boolean LJFF() {
        int i;
        Lazy lazy = FeedAdLiveWidgetPowerDowngradeOpt.LIZJ;
        if (((C631940Ojl) lazy.getValue()).LIZ() && (i = FeedAdLiveWidgetPowerDowngradeOpt.LIZIZ) > 0 && i > ((C631940Ojl) lazy.getValue()).LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final boolean LJIIJJI() {
        User curUser;
        Map<String, UserPermissionStruct> userPermission;
        UserPermissionStruct userPermissionStruct;
        String value;
        Integer intOrNull;
        Lazy lazy = AdDouplusOperatorSpecificIcon.LIZ;
        if (((Number) AdDouplusOperatorSpecificIcon.LIZ.getValue()).intValue() == 1 && (curUser = AccountProxyService.userService().getCurUser()) != null && (userPermission = curUser.getUserPermission()) != null && (userPermissionStruct = userPermission.get("douplus_user_type")) != null && (value = userPermissionStruct.getValue()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(value)) != null && intOrNull.intValue() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final void LIZJ(int i) {
        C1552580qOb.LIZJ(i);
    }

    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final boolean LIZ(Aweme aweme) {
        return C1975207hj.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final AdFeedLiveBottomBarWidget LJI(C146D dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        return new AdFeedLiveBottomBarWidget(dataProvider);
    }

    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final AdFeedLiveWebCardWidget LJIILJJIL(C146D dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        return new AdFeedLiveWebCardWidget(dataProvider);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final void LJ(Aweme aweme) {
        int iHashCode = hashCode();
        C1556190qUQ c1556190qUQ = new C1556190qUQ();
        c1556190qUQ.LIZIZ(aweme);
        C1552580qOb.LIZIZ(iHashCode, (C1556550qV0) c1556190qUQ.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final int LJIIIIZZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!C1975207hj.LIZ(aweme)) {
            return 0;
        }
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isHardAd()) {
            return 1;
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final int LJIIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isWhiteAd()) {
            return 0;
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final boolean LIZIZ(Context context, String str) {
        return AbstractC1566370qkq.LJIILLIIL(context, str, false, null);
    }

    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final boolean LJIIJ(Context context, Aweme aweme) {
        AbstractC1566370qkq.LJJIII(aweme, "homepage_hot");
        return C1555220qSr.LIZ.LIZJ(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final void LJIILL(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        new C2359211HGq(view, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final void LIZLLL(int i, JSONObject jSONObject) {
        C1556190qUQ c1556190qUQ = new C1556190qUQ();
        c1556190qUQ.LIZ(new ALambdaS915S0100000_31(jSONObject, 179));
        C1552580qOb.LIZIZ(i, (C1556550qV0) c1556190qUQ.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final boolean LJIILIIL(Context context, Aweme aweme) {
        return AdContainerServiceProvider.LIZ().LJIILIIL(new C1554280qRL(context, null, null, false, null, false, null, aweme, 2046));
    }

    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public void onAdEvent(String tag, String label, AwemeRawAd awemeRawAd, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(map, "map");
        C19818112Zc c19818112ZcLIZIZ = C19818012Zb.LIZIZ(tag, label, awemeRawAd, null, Boolean.FALSE, null);
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c19818112ZcLIZIZ.LIZLLL(entry.getValue(), (String) entry.getKey());
        }
        c19818112ZcLIZIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.live.IAdSupportService
    public final void LJIILLIIL(Context context, Aweme aweme, Long l, String str, String str2) {
        AnonymousClass1980.LJJJI(context, aweme, l, str, str2);
    }
}

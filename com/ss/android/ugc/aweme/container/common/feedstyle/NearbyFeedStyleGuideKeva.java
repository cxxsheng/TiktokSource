package com.ss.android.ugc.aweme.container.common.feedstyle;

import X.C02H3;
import X.C1002590c5W;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyFeedStyleGuideKeva {
    public final Keva LIZ;
    public final Lazy LIZIZ;

    public final String LIZLLL() {
        String curSecUserId;
        IAccountUserService iAccountUserService = (IAccountUserService) this.LIZIZ.getValue();
        if (iAccountUserService == null || (curSecUserId = iAccountUserService.getCurSecUserId()) == null) {
            return "";
        }
        return curSecUserId;
    }

    public NearbyFeedStyleGuideKeva(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = C1002590c5W.LIZJ(pageType, "nearby_feed_style_guide");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(435));
    }

    public final String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZLLL());
        sb.append("_time_record_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final C02H3 LIZIZ(String str) {
        try {
            Object objFromJson = GsonUtil.getGson().fromJson(this.LIZ.getString(LIZJ(str), ""), C02H3.class);
            Intrinsics.checkNotNull(objFromJson);
            return (C02H3) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con.com.fee41.nea127", "gtirec", "java/lang/Exception", ProfileManager.VERSION);
            return new C02H3(0);
        }
    }

    public final boolean LJ(NearbyFeedStyle feedStyle) {
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        Keva keva = this.LIZ;
        String strName = feedStyle.name();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZLLL());
        sb.append("_has_click_switch_");
        sb.append(strName);
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public final C02H3 LIZ(NearbyFeedStyle feedStyle, NearbyFeedStyleAnimEvent.AnimStyle animStyle) {
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        Intrinsics.checkNotNullParameter(animStyle, "animStyle");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(feedStyle.name());
        sb.append('_');
        sb.append(animStyle.name());
        return LIZIZ(LIZJ(StringBuilderCache.release(sb)));
    }

    public final void LJFF(NearbyFeedStyle feedStyle, NearbyFeedStyleAnimEvent.AnimStyle animStyle) {
        Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
        Intrinsics.checkNotNullParameter(animStyle, "animStyle");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(feedStyle.name());
        sb.append('_');
        sb.append(animStyle.name());
        String strLIZJ = LIZJ(StringBuilderCache.release(sb));
        C02H3 c02h3LIZIZ = LIZIZ(strLIZJ);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(c02h3LIZIZ.LIZ);
        arrayList.add(Long.valueOf(System.currentTimeMillis()));
        this.LIZ.storeString(LIZJ(strLIZJ), GsonUtil.toJson(new C02H3(arrayList)));
    }
}

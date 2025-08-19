package com.ss.android.ugc.aweme.discover.ui.live.user;

import X.C0YBP;
import X.C0YHR;
import X.C0YHY;
import X.C0YJ0;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.model.LiveForcastInfo;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.discover.model.SearchLiveUiConfig;
import com.ss.android.ugc.aweme.discover.model.SearchLiveUserStruct;
import com.ss.android.ugc.aweme.discover.ui.live.user.reserve.SearchLiveForcastHolder;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchLiveUserViewHolder extends AbsSearchViewHolder implements C0YJ0 {
    public static final /* synthetic */ int n = 0;
    public final ViewGroup h;
    public final FrameLayout i;
    public final SearchLiveUserMob j;
    public final Lazy k;
    public final SearchLiveForcastHolder l;

    /* renamed from: m, reason: collision with root package name */
    public C0YBP f9551m;

    @Override // X.C0YJ0
    public final void LLLLIILL(JSONObject jSONObject) {
    }

    @Override // X.C0YJ0
    public final void v(C0YBP c0ybp) {
        this.f9551m = c0ybp;
    }

    public static boolean s2(SearchLiveUserStruct searchLiveUserStruct) {
        Integer status;
        Integer status2;
        LiveForcastInfo liveForcastInfo = searchLiveUserStruct.getLiveForcastInfo();
        if (liveForcastInfo != null && (status2 = liveForcastInfo.getStatus()) != null && status2.intValue() == 1) {
            return true;
        }
        LiveForcastInfo liveForcastInfo2 = searchLiveUserStruct.getLiveForcastInfo();
        if (liveForcastInfo2 != null && (status = liveForcastInfo2.getStatus()) != null && status.intValue() == 2) {
            return true;
        }
        return false;
    }

    public static boolean t2(SearchLiveUserStruct searchLiveUserStruct) {
        Integer status;
        if (!s2(searchLiveUserStruct)) {
            return false;
        }
        if (searchLiveUserStruct.isReserve() == null) {
            LiveForcastInfo liveForcastInfo = searchLiveUserStruct.getLiveForcastInfo();
            if (liveForcastInfo == null || (status = liveForcastInfo.getStatus()) == null || status.intValue() != 2) {
                return false;
            }
            return true;
        }
        Boolean boolIsReserve = searchLiveUserStruct.isReserve();
        if (boolIsReserve == null) {
            return false;
        }
        return boolIsReserve.booleanValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLiveUserViewHolder(View itemView) throws Throwable {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._30j_res_0x7f0ac28c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup parent = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ei_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.i = frameLayout;
        SearchLiveUserMob searchLiveUserMob = new SearchLiveUserMob();
        this.j = searchLiveUserMob;
        this.k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS852S0100000_21(this, 738));
        int screenWidth = UIUtils.getScreenWidth(itemView.getContext()) - (itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a06) * 2);
        C0YHY c0yhy = new C0YHY();
        c0yhy.LIZ = searchLiveUserMob;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3152, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        SearchLiveForcastHolder searchLiveForcastHolder = new SearchLiveForcastHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, screenWidth, c0yhy);
        frameLayout.addView(searchLiveForcastHolder.LIZ);
        this.l = searchLiveForcastHolder;
    }

    @Override // X.C0YJ0
    public final void f1(SearchLiveStruct searchLiveStruct, String str) {
        SearchLiveUserStruct searchLiveUserStruct;
        boolean zBooleanValue;
        SearchLiveUiConfig uiControlInfo;
        Boolean showFollowIcon;
        if (searchLiveStruct != null && (searchLiveUserStruct = searchLiveStruct.getSearchLiveUserStruct()) != null) {
            getPosition();
            ItemMobParam itemMobParamLJJJIL = LJJJIL();
            itemMobParamLJJJIL.LJII = "search_result_live";
            itemMobParamLJJJIL.LJIL = new ALambdaS905S0100000_21(searchLiveUserStruct, 114);
            itemMobParamLJJJIL.LJJIIZI = "live_user";
            SearchLiveUserMob searchLiveUserMob = this.j;
            int position = getPosition();
            ItemMobParam itemMobParam = LJJJIL();
            searchLiveUserMob.getClass();
            Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
            searchLiveUserMob.LIZ = searchLiveUserStruct;
            searchLiveUserMob.LIZIZ = Integer.valueOf(position);
            searchLiveUserMob.LIZJ = itemMobParam;
            if (searchLiveStruct != null && (uiControlInfo = searchLiveStruct.getUiControlInfo()) != null && (showFollowIcon = uiControlInfo.getShowFollowIcon()) != null) {
                zBooleanValue = showFollowIcon.booleanValue();
            } else {
                zBooleanValue = false;
            }
            getAdapterPosition();
            ((C0YHR) this.k.getValue()).LIZ(searchLiveUserStruct, zBooleanValue, LJJJIL(), this.j, s2(searchLiveUserStruct), t2(searchLiveUserStruct));
            this.l.LIZ(searchLiveUserStruct, zBooleanValue, LJJJIL(), this.j, s2(searchLiveUserStruct), t2(searchLiveUserStruct));
        }
    }
}

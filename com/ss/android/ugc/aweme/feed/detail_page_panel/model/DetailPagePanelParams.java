package com.ss.android.ugc.aweme.feed.detail_page_panel.model;

import X.C098S;
import X.C1229530hzY;
import X.C857510Xdi;
import X.InterfaceC1058130dX6;
import android.R;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DetailPagePanelParams extends VideoItemParams {
    public static final /* synthetic */ int F = 0;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public boolean D;
    public final String E;
    public final Fragment a;
    public final VideoItemParams b;
    public final String c;
    public String d;
    public long e;
    public int f;
    public int g;
    public OnShowHeightChangeListener h;
    public InterfaceC1058130dX6 i;
    public final int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9845m;
    public String n;
    public String o;
    public Boolean p;
    public String q;
    public String r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final String f9846t;
    public final Map<Integer, Set<Integer>> u;
    public final Map<Integer, Map<Integer, Integer>> v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public final C1229530hzY LLIIIZ() {
        return (C1229530hzY) this.A.getValue();
    }

    public final DetailPagePanelViewModel LLIIJI() {
        return (DetailPagePanelViewModel) this.z.getValue();
    }

    public final int LLIILZL() {
        return ((Number) this.y.getValue()).intValue();
    }

    public final int LLIIIJ() {
        View viewFindViewById;
        View viewFindViewById2;
        FragmentActivity activity = this.a.getActivity();
        if (activity != null && (viewFindViewById2 = activity.findViewById(R.id.content)) != null) {
            return viewFindViewById2.getMeasuredHeight();
        }
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity != null && (viewFindViewById = validTopActivity.findViewById(R.id.content)) != null) {
            return viewFindViewById.getMeasuredHeight();
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        return ScreenUtils.getScreenHeight(appContextManager.getApplicationContext()) - ScreenUtils.getNavigationBarHeight(appContextManager.getApplicationContext());
    }

    public final boolean LLIIIL() {
        Integer numLJ = DetailPagePauseConfig.LIZJ().LJ();
        if (numLJ == null || numLJ.intValue() != 1 || !C098S.LIZ(Boolean.valueOf(this.f9845m)) || TiktokSkinHelper.isNightMode()) {
            return false;
        }
        return true;
    }

    public final Aweme LLIIL() {
        QLiveData<DetailPagePanelFlow> qLiveData;
        DetailPagePanelFlow value;
        List<Aweme> listNl1;
        Aweme aweme;
        C1229530hzY c1229530hzYLLIIIZ = LLIIIZ();
        if (c1229530hzYLLIIIZ == null || (qLiveData = c1229530hzYLLIIIZ.l) == null || (value = qLiveData.getValue()) == null || (listNl1 = value.nl1()) == null || (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listNl1, this.j)) == null) {
            Aweme aweme2 = getAweme();
            Intrinsics.checkNotNullExpressionValue(aweme2, "getAweme(...)");
            return aweme2;
        }
        return aweme;
    }

    public final void LLIIZ(C857510Xdi launchParams) {
        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
        Boolean bool = launchParams.LIZ;
        if (bool != null) {
            this.f9845m = bool.booleanValue();
        }
        this.n = launchParams.LIZIZ;
        this.o = launchParams.LIZJ;
        this.p = launchParams.LIZLLL;
        this.q = launchParams.LJ;
        this.r = launchParams.LJFF;
    }

    public final int LLIILII(String str, String str2) {
        HashMap<String, Integer> map;
        Integer num;
        QLiveData<DetailPagePanelFlow> qLiveData;
        C1229530hzY c1229530hzYLLIIIZ;
        Map<String, DetailPagePanelFlow> map2;
        DetailPagePanelFlow detailPagePanelFlow;
        HashMap<String, Integer> map3;
        Integer num2;
        int iIntValue;
        if (str == null) {
            return -1;
        }
        if (StringExtKt.isNotNullOrEmpty(str2) && (c1229530hzYLLIIIZ = LLIIIZ()) != null && (map2 = c1229530hzYLLIIIZ.f3091m) != null && (detailPagePanelFlow = map2.get(str2)) != null && (map3 = detailPagePanelFlow.T) != null && (num2 = map3.get(str)) != null && (iIntValue = num2.intValue()) > -1) {
            return iIntValue;
        }
        C1229530hzY c1229530hzYLLIIIZ2 = LLIIIZ();
        DetailPagePanelFlow value = null;
        if (c1229530hzYLLIIIZ2 != null && (qLiveData = c1229530hzYLLIIIZ2.l) != null) {
            value = qLiveData.getValue();
        }
        if (!(value instanceof DetailPagePanelFlow) || value == null || (map = value.T) == null || (num = map.get(str)) == null) {
            return -1;
        }
        return num.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DetailPagePanelParams(androidx.fragment.app.Fragment r4, com.ss.android.ugc.aweme.feed.model.VideoItemParams r5) {
        /*
            r3 = this;
            java.lang.String r0 = "panelFragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "originVideoItemParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r3.<init>()
            r3.a = r4
            r3.b = r5
            java.lang.String r0 = "title_toast"
            r3.c = r0
            java.lang.String r0 = ""
            r3.d = r0
            r0 = -1
            r3.j = r0
            r3.k = r0
            r3.l = r0
            X.0UbW r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelTitleConfig.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r5.getAweme()
            java.lang.String r0 = r5.getEventType()
            java.lang.String r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelTitleConfig.LIZ(r1, r0)
            r3.s = r0
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r5.getAweme()
            java.lang.String r1 = r5.getEventType()
            boolean r0 = X.C1700380uEz.LIZ(r2)
            if (r0 == 0) goto Ld3
            if (r2 == 0) goto Ld0
            com.ss.ugc.aweme.SeriesStructV2 r0 = r2.seriesInfo
            if (r0 == 0) goto Ld0
            com.ss.ugc.aweme.SeriesInteractive r0 = r0.seriesInteractive
            if (r0 == 0) goto Ld0
            boolean r1 = r0.enableConfig
            r0 = 1
            if (r1 != r0) goto Ld0
            com.ss.ugc.aweme.SeriesStructV2 r0 = r2.seriesInfo
            if (r0 == 0) goto L5d
            com.ss.ugc.aweme.SeriesInteractive r0 = r0.seriesInteractive
            if (r0 == 0) goto L5d
            com.ss.ugc.aweme.InteractiveConfig r0 = r0.interactiveConfig
            if (r0 == 0) goto L5d
            java.lang.String r0 = r0.recommendationModuleTitleCopy
            if (r0 != 0) goto L5f
        L5d:
            java.lang.String r0 = "相关推荐"
        L5f:
            r3.f9846t = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r3.u = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r3.v = r0
            kotlin.jvm.internal.ALambdaS857S0100000_26 r1 = new kotlin.jvm.internal.ALambdaS857S0100000_26
            r0 = 261(0x105, float:3.66E-43)
            r1.<init>(r3, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt.LIZLLL(r1)
            r3.w = r0
            kotlin.jvm.internal.ALambdaS857S0100000_26 r1 = new kotlin.jvm.internal.ALambdaS857S0100000_26
            r0 = 262(0x106, float:3.67E-43)
            r1.<init>(r3, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt.LIZLLL(r1)
            r3.x = r0
            r0 = 301(0x12d, float:4.22E-43)
            kotlin.jvm.internal.AFLambdaS297S0000000_1 r0 = kotlin.jvm.internal.AFLambdaS297S0000000_1.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS297S0000000_1 r0 = (kotlin.jvm.internal.AFLambdaS297S0000000_1) r0
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt.LIZLLL(r0)
            r3.y = r0
            kotlin.jvm.internal.ALambdaS857S0100000_26 r1 = new kotlin.jvm.internal.ALambdaS857S0100000_26
            r0 = 263(0x107, float:3.69E-43)
            r1.<init>(r3, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt.LIZLLL(r1)
            r3.z = r0
            kotlin.jvm.internal.ALambdaS857S0100000_26 r1 = new kotlin.jvm.internal.ALambdaS857S0100000_26
            r0 = 260(0x104, float:3.64E-43)
            r1.<init>(r3, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt.LIZLLL(r1)
            r3.A = r0
            kotlin.jvm.internal.ALambdaS857S0100000_26 r1 = new kotlin.jvm.internal.ALambdaS857S0100000_26
            r0 = 259(0x103, float:3.63E-43)
            r1.<init>(r3, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt.LIZLLL(r1)
            r3.B = r0
            kotlin.jvm.internal.ALambdaS857S0100000_26 r1 = new kotlin.jvm.internal.ALambdaS857S0100000_26
            r0 = 258(0x102, float:3.62E-43)
            r1.<init>(r3, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt.LIZLLL(r1)
            r3.C = r0
            java.lang.String r0 = "slide"
            r3.E = r0
            return
        Ld0:
            java.lang.String r0 = "短剧推荐"
            goto L5f
        Ld3:
            boolean r0 = X.C1080410e72.LIZ(r2)
            if (r0 != 0) goto L5d
            if (r1 == 0) goto L5d
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelTitleConfig.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0UbW r0 = (X.C779710UbW) r0
            java.util.Map r0 = r0.LIZIZ()
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L5f
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams.<init>(androidx.fragment.app.Fragment, com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }
}

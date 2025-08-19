package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse;

import X.C0XNL;
import X.C1191080gzX;
import X.C1200960hFT;
import X.C1201090hFg;
import X.C552300Leb;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelC2FeedFixedPanelAB;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.FixedNestedScrollView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS139S0110000_26;
import kotlin.jvm.internal.ALambdaS277S0300000_2;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class AIParseContentContainer extends FrameLayout {
    public static final Map<String, String> u = new LinkedHashMap();
    public VideoItemParams a;
    public DetailPagePanelParams b;
    public final int c;
    public int d;
    public int e;
    public final int f;
    public long g;
    public int h;
    public float i;
    public float j;
    public float k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f9861m;
    public View n;
    public FixedNestedScrollView o;
    public RecyclerView p;
    public final View q;
    public final View r;
    public final DuxTextView s;

    /* renamed from: t, reason: collision with root package name */
    public View f9862t;

    private final String getEnterMethod() {
        String eventType;
        DppAIPanelExp.Config config = DppAIPanelExp.LIZ;
        VideoItemParams videoItemParams = this.a;
        Aweme aweme = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams2 = this.a;
        if (videoItemParams2 != null) {
            aweme = videoItemParams2.getAweme();
        }
        if (DppAIPanelExp.LIZ(aweme, eventType)) {
            String str = DppAIPanelExp.LIZLLL;
            if (str == null) {
                return "";
            }
            return str;
        }
        return "click_btn";
    }

    public final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, new int[2]);
        getGlobalVisibleRect(new Rect());
        this.h = (int) (((r0.bottom - r2[1]) / this.d) * 100);
    }

    public final void LIZJ() {
        Fragment fragment;
        FragmentActivity activity;
        boolean z;
        String eventType;
        VideoItemParams videoItemParams = this.a;
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && (activity = fragment.getActivity()) != null) {
            if (this.i > this.j) {
                z = true;
            } else {
                z = false;
            }
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ISearchService.class));
            if (iSearchService != null) {
                VideoItemParams videoItemParams2 = this.a;
                if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
                    eventType = "";
                }
                iSearchService.LLLIIL(new C1200960hFT(activity, videoItemParams2, new C1201090hFg(eventType, "caption_abstract"), new ALambdaS857S0100000_26(this, 273), new ALambdaS139S0110000_26(z, this, 2), Integer.valueOf((int) this.j), 256));
            }
            LIZLLL();
        }
    }

    public final void LIZLLL() {
        String aid;
        String authorUid;
        Aweme aweme;
        Aweme aweme2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "recommend_page");
        VideoItemParams videoItemParams = this.a;
        String eventType = null;
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        VideoItemParams videoItemParams2 = this.a;
        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        VideoItemParams videoItemParams3 = this.a;
        if (videoItemParams3 != null) {
            eventType = videoItemParams3.getEventType();
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", eventType);
        eventMapBuilderNewBuilder.appendParam("enter_method", getEnterMethod());
        eventMapBuilderNewBuilder.appendParam("click_method", "blank");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dual_scene_ai_search_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.AIParseContentContainer", "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.AIParseContentContainer", "mobContentClick", "()V", "0");
    }

    public final void LJFF() {
        String aid;
        String authorUid;
        Aweme aweme;
        Aweme aweme2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "recommend_page");
        VideoItemParams videoItemParams = this.a;
        String eventType = null;
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        VideoItemParams videoItemParams2 = this.a;
        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        VideoItemParams videoItemParams3 = this.a;
        if (videoItemParams3 != null) {
            eventType = videoItemParams3.getEventType();
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", eventType);
        eventMapBuilderNewBuilder.appendParam("enter_method", getEnterMethod());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dual_scene_ai_search_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.AIParseContentContainer", "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.AIParseContentContainer", "mobContentShow", "()V", "0");
    }

    private final String getContentType() throws JSONException {
        Aweme aweme;
        String aid;
        boolean z;
        Aweme aweme2;
        SearchExtraStruct searchExtraStruct;
        String generalAbstract;
        String strOptString;
        boolean z2;
        VideoItemParams videoItemParams = this.a;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (aid = aweme.getAid()) != null) {
            String str = (String) ((LinkedHashMap) u).get(aid);
            boolean z3 = true;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                return str;
            }
            VideoItemParams videoItemParams2 = this.a;
            if (videoItemParams2 != null && (aweme2 = videoItemParams2.getAweme()) != null && (searchExtraStruct = aweme2.getSearchExtraStruct()) != null && (generalAbstract = searchExtraStruct.getGeneralAbstract()) != null) {
                try {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(new JSONObject(generalAbstract), "business_data");
                    int length = jSONArray.length();
                    String strRelease = "";
                    String str2 = "";
                    for (int i = 0; i < length; i++) {
                        Object obj = jSONArray.get(i);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                        JSONObject jSONObjectOptJSONObject = ((JSONObject) obj).optJSONObject("data");
                        if (jSONObjectOptJSONObject != null) {
                            strOptString = jSONObjectOptJSONObject.optString("card_type_name");
                        } else {
                            strOptString = null;
                        }
                        if (strOptString != null && strOptString.length() != 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (!z2 && !StringsKt__StringsKt.contains$default((CharSequence) strRelease, (CharSequence) strOptString, false, 2, (Object) null)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strRelease);
                            sb.append(str2);
                            sb.append(strOptString);
                            strRelease = StringBuilderCache.release(sb);
                            str2 = "&";
                        }
                    }
                    if (strRelease.length() <= 0) {
                        z3 = false;
                    }
                    if (z3) {
                        u.put(aid, strRelease);
                    }
                    return strRelease;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.q.pre.aiparse.AIParseContentContainer", "getContentType", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        }
        return "";
    }

    public final void LIZIZ() {
        DetailPagePanelViewModel detailPagePanelViewModelLLIIJI;
        QArchLiveData<Pair<Float, Float>> qArchLiveData;
        if (this.e == 0) {
            this.e = 1;
            RecyclerView recyclerView = this.p;
            if (recyclerView != null) {
                C552300Leb.LIZLLL(recyclerView, this.d);
            }
            C552300Leb.LIZLLL(this, this.d);
            this.q.setVisibility(8);
            this.s.setText(R.string.__res_0x7f1119a3);
            this.s.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.__res_0x7f081290, 0);
            LIZLLL();
            this.g = System.currentTimeMillis();
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0hsN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ();
                }
            });
            return;
        }
        this.e = 0;
        RecyclerView recyclerView2 = this.p;
        if (recyclerView2 != null) {
            C552300Leb.LIZLLL(recyclerView2, this.c);
        }
        C552300Leb.LIZLLL(this, this.c);
        this.q.setVisibility(0);
        this.s.setText(R.string.__res_0x7f1119a2);
        this.s.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.__res_0x7f08128e, 0);
        if (DetailPagePanelC2FeedFixedPanelAB.LIZ()) {
            FixedNestedScrollView fixedNestedScrollView = this.o;
            if (fixedNestedScrollView != null) {
                fixedNestedScrollView.scrollBy(0, this.c - this.d);
            }
        } else {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
            if (iArr[1] < 0) {
                View view = this.n;
                if (view != null) {
                    ViewCompat.offsetTopAndBottom(view, 0 - view.getTop());
                }
            } else {
                DetailPagePanelParams detailPagePanelParams = this.b;
                if (detailPagePanelParams != null && (detailPagePanelViewModelLLIIJI = detailPagePanelParams.LLIIJI()) != null && (qArchLiveData = detailPagePanelViewModelLLIIJI.i) != null) {
                    qArchLiveData.setValue(TuplesKt.to(Float.valueOf(this.i), Float.valueOf(this.j)));
                }
            }
        }
        LJ("click_close");
    }

    public final void LJI() {
        Fragment fragment;
        FragmentActivity activity;
        String eventType;
        VideoItemParams videoItemParams = this.a;
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && (activity = fragment.getActivity()) != null) {
            float f = 16;
            int screenWidth = (ScreenUtils.getScreenWidth(activity) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ISearchService.class));
            if (iSearchService != null) {
                VideoItemParams videoItemParams2 = this.a;
                int[] iArr = {screenWidth, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BalanceExecutionNormalLow.ID, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))};
                VideoItemParams videoItemParams3 = this.a;
                if (videoItemParams3 == null || (eventType = videoItemParams3.getEventType()) == null) {
                    eventType = "";
                }
                Fragment fragmentLLJJJJJIL = iSearchService.LLJJJJJIL(new C1191080gzX(activity, videoItemParams2, iArr, new C1201090hFg(eventType, "caption")));
                if (fragmentLLJJJJJIL != null) {
                    ThreadUtilsKt.runOnMainThread(new ALambdaS277S0300000_2(this, activity, fragmentLLJJJJJIL, 2));
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.q.pre.aiparse.AIParseContentContainer", "com_ss_android_ugc_aweme_feed_detail_page_panel_quick_presenter_aiparse_AIParseContentContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(String str) {
        long jCurrentTimeMillis;
        String aid;
        String authorUid;
        Aweme aweme;
        Aweme aweme2;
        if (this.g != -1) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.g;
            this.g = -1L;
        } else {
            jCurrentTimeMillis = 0;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "recommend_page");
        VideoItemParams videoItemParams = this.a;
        String eventType = null;
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        VideoItemParams videoItemParams2 = this.a;
        if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        VideoItemParams videoItemParams3 = this.a;
        if (videoItemParams3 != null) {
            eventType = videoItemParams3.getEventType();
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", eventType);
        eventMapBuilderNewBuilder.appendParam("enter_method", getEnterMethod());
        eventMapBuilderNewBuilder.appendParam("exit_method", str);
        eventMapBuilderNewBuilder.appendParam("read_percent", this.h);
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dual_scene_ai_search_content_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.AIParseContentContainer", "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.aiparse.AIParseContentContainer", "mobContentClose", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIParseContentContainer(Context context, AttributeSet attrs) throws Throwable {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 164, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.c = iRoundToInt;
        this.d = iRoundToInt;
        this.g = -1L;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0856, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.___res_0x7f0a0677);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DppAIPanelExp.Config config = DppAIPanelExp.LIZ;
        int i = DppAIPanelExp.LJIIIIZZ;
        this.f = i;
        if (i == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b71);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b72);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.s = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b92);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b93);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.s = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }
}

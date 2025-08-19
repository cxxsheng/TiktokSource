package com.ss.android.ugc.aweme.poi.ui.feed;

import X.C0XNL;
import X.C0XUD;
import X.C167H;
import X.C20717715vQ;
import X.C20740815z9;
import X.C207613165w;
import X.InterfaceC2223508gg;
import Y.ACListenerS24S0400000_42;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.collect.view.PoiFlippedRestaurantCollectView;
import com.ss.android.ugc.aweme.poi.collect.viewmodel.PoiFeedCollectViewModel;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiProductSimpleInfo;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes38.dex */
public final class PoiRoomBookBottomWidget extends LinearLayout implements InterfaceC2223508gg {
    public static final /* synthetic */ KProperty<Object>[] h;
    public Map<Integer, View> a;
    public final C20740815z9 b;
    public final PoiBundle c;
    public PoiStruct d;
    public Aweme e;
    public final PoiFlippedRestaurantCollectView f;
    public final PoiFeedCollectViewModel g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PoiRoomBookBottomWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final PoiStruct getFallbackPoiInfo() {
        return getPoiFeedParam().getFallbackPoiStruct();
    }

    public final String getEnterFrom() {
        String eventType = getFeedParam().getEventType();
        if (eventType == null) {
            return "";
        }
        return eventType;
    }

    public final FeedParam getFeedParam() {
        return getValue(this, h[0]);
    }

    public final PoiFeedParam getPoiFeedParam() {
        PoiFeedParam poiFeedParam = getFeedParam().getPoiFeedParam();
        Intrinsics.checkNotNullExpressionValue(poiFeedParam, "getPoiFeedParam(...)");
        return poiFeedParam;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(PoiRoomBookBottomWidget.class, "feedParam", "getFeedParam()Lcom/ss/android/ugc/aweme/feed/param/FeedParam;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        h = new KProperty[]{mutablePropertyReference1Impl};
    }

    private final String getQueryType() {
        String str = getPoiFeedParam().getTrackerData().get("query_type");
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void LIZIZ() {
        String str;
        PoiStruct poiStruct = this.d;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", getEnterFrom());
        PoiStruct poiStruct2 = this.d;
        if (poiStruct2 != null) {
            str = poiStruct2.poiId;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str);
        String queryType = getQueryType();
        if (queryType != null && queryType.length() != 0) {
            Intrinsics.checkNotNull(queryType);
            eventMapBuilderNewBuilder.appendParam("query_type", queryType);
        }
        C207613165w.LJ(poiStruct, "click_hotel_poi_booking", eventMapBuilderNewBuilder);
    }

    public final void setFeedParam(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "<set-?>");
        setValue(this, h[0], feedParam);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.f.PoiRoomBookBottomWidget", "com_ss_android_ugc_aweme_poi_ui_feed_PoiRoomBookBottomWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2223508gg
    public void setupContent(Aweme aweme) {
        PoiStruct fallbackPoiInfo;
        String string;
        String aid;
        HashMap<String, String> mobParams;
        PoiFlippedRestaurantCollectView poiFlippedRestaurantCollectView;
        setVisibility(8);
        this.e = aweme;
        if ((aweme == null || (fallbackPoiInfo = aweme.getPoiStruct()) == null) && (fallbackPoiInfo = getFallbackPoiInfo()) == null) {
            return;
        }
        this.d = fallbackPoiInfo;
        setVisibility(0);
        PoiFlippedRestaurantCollectView poiFlippedRestaurantCollectView2 = this.f;
        if (poiFlippedRestaurantCollectView2 != null) {
            poiFlippedRestaurantCollectView2.setPoiStruct(fallbackPoiInfo);
        }
        PoiFlippedRestaurantCollectView poiFlippedRestaurantCollectView3 = this.f;
        if (poiFlippedRestaurantCollectView3 != null) {
            poiFlippedRestaurantCollectView3.setSimplePoiInfoStruct(PoiServiceImpl.LLJJJJLIIL().LJJLIIIJ(fallbackPoiInfo));
        }
        PoiFlippedRestaurantCollectView poiFlippedRestaurantCollectView4 = this.f;
        if (poiFlippedRestaurantCollectView4 != null) {
            poiFlippedRestaurantCollectView4.setCurrentAweme(aweme);
        }
        PoiFeedCollectViewModel poiFeedCollectViewModel = this.g;
        if (poiFeedCollectViewModel != null && (poiFlippedRestaurantCollectView = this.f) != null) {
            String str = fallbackPoiInfo.poiId;
            if (str == null) {
                str = "";
            }
            poiFlippedRestaurantCollectView.Q1(poiFeedCollectViewModel, str, fallbackPoiInfo.isCollected(), "", "", "");
        }
        LIZ(R.id.ts9).setVisibility(0);
        TextView textView = (TextView) LIZ(R.id.t9z);
        PoiProductSimpleInfo poiProductSimpleInfo = fallbackPoiInfo.getPoiProductSimpleInfo();
        if (poiProductSimpleInfo == null || (string = poiProductSimpleInfo.getTitle()) == null) {
            string = getContext().getString(R.string.__res_0x7f111c13);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        textView.setText(string);
        PoiBundle poiBundle = this.c;
        poiBundle.poiId = fallbackPoiInfo.poiId;
        poiBundle.cityCode = fallbackPoiInfo.getCityCode();
        this.c.backendType = fallbackPoiInfo.getBackendTypeCode();
        PoiBundle poiBundle2 = this.c;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        poiBundle2.awemeid = aid;
        Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", getEnterFrom()));
        String queryType = getQueryType();
        if (queryType != null && queryType.length() != 0) {
            Intrinsics.checkNotNull(queryType);
            Pair pair = TuplesKt.to("query_type", getQueryType());
            mapMutableMapOf.put(pair.getFirst(), pair.getSecond());
        }
        PoiFlippedRestaurantCollectView poiFlippedRestaurantCollectView5 = this.f;
        if (poiFlippedRestaurantCollectView5 != null && (mobParams = poiFlippedRestaurantCollectView5.getMobParams()) != null) {
            mobParams.putAll(mapMutableMapOf);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.15z9] */
    public PoiRoomBookBottomWidget(Context context, AttributeSet attributeSet, int i) {
        String str;
        String strLIZLLL;
        FragmentActivity fragmentActivity;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = new LinkedHashMap();
        final FeedParam feedParam = new FeedParam();
        this.b = new ObservableProperty<FeedParam>(feedParam) { // from class: X.15z9
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, FeedParam feedParam2, FeedParam feedParam3) {
                Intrinsics.checkNotNullParameter(property, "property");
                FeedParam feedParam4 = feedParam3;
                PoiBundle poiBundle = this.c;
                String eventType = feedParam4.getEventType();
                String str2 = "";
                if (eventType == null) {
                    eventType = "";
                }
                poiBundle.fromExtra = eventType;
                PoiBundle poiBundle2 = this.c;
                String str3 = feedParam4.getPoiFeedParam().getTrackerData().get("query_type");
                if (str3 != null) {
                    str2 = str3;
                }
                poiBundle2.queryTypeExtra = str2;
            }
        };
        this.c = new PoiBundle();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d28f4, this);
        PoiFlippedRestaurantCollectView poiFlippedRestaurantCollectView = (PoiFlippedRestaurantCollectView) LIZ(R.id.t48);
        this.f = poiFlippedRestaurantCollectView;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            this.g = (PoiFeedCollectViewModel) ViewModelProviders.of(fragmentActivity).get(PoiFeedCollectViewModel.class);
        }
        if (poiFlippedRestaurantCollectView != null) {
            poiFlippedRestaurantCollectView.setShowCollectBubble(false);
        }
        C20717715vQ c20717715vQ = (C20717715vQ) C0XUD.LIZ(context, C20717715vQ.class);
        if (c20717715vQ != null && (((str = c20717715vQ.a) == null || str.length() == 0) && c20717715vQ != null)) {
            String sessionId = getPoiFeedParam().getSessionId();
            if (sessionId != null && sessionId.length() != 0) {
                strLIZLLL = getPoiFeedParam().getSessionId();
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
            } else {
                strLIZLLL = C167H.LIZLLL(new HashMap());
            }
            Intrinsics.checkNotNullParameter(strLIZLLL, "<set-?>");
            c20717715vQ.a = strLIZLLL;
        }
        View viewLIZ = LIZ(R.id.ts9);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS24S0400000_42(viewLIZ, c20717715vQ, this, context, 3));
    }
}

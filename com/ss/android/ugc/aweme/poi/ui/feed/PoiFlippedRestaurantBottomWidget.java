package com.ss.android.ugc.aweme.poi.ui.feed;

import X.AbstractC20743315zY;
import X.C0XNL;
import X.C20740915zA;
import X.C2237908j0;
import X.InterfaceC2223508gg;
import Y.ACListenerS40S0200000_28;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.collect.view.PoiRankFeedBottomCollectView;
import com.ss.android.ugc.aweme.poi.collect.viewmodel.PoiFeedCollectViewModel;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.ui.feed.PoiFlippedRestaurantBottomWidget;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes38.dex */
public final class PoiFlippedRestaurantBottomWidget extends LinearLayout implements InterfaceC2223508gg {
    public static final /* synthetic */ KProperty<Object>[] f;
    public Map<Integer, View> a;
    public final C20740915zA b;
    public Aweme c;
    public PoiStruct d;
    public PoiFeedCollectViewModel e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PoiFlippedRestaurantBottomWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final PoiStruct getFallbackPoiInfo() {
        return getFeedParam().getPoiFeedParam().getFallbackPoiStruct();
    }

    public final String getEnterFrom() {
        String eventType = getFeedParam().getEventType();
        if (eventType == null) {
            return "";
        }
        return eventType;
    }

    public final FeedParam getFeedParam() {
        return getValue(this, f[0]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(PoiFlippedRestaurantBottomWidget.class, "feedParam", "getFeedParam()Lcom/ss/android/ugc/aweme/feed/param/FeedParam;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        f = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final void setFeedParam(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "<set-?>");
        setValue(this, f[0], feedParam);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.f.PoiFlippedRestaurantBottomWidget", "com_ss_android_ugc_aweme_poi_ui_feed_PoiFlippedRestaurantBottomWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC2223508gg
    public void setupContent(Aweme aweme) {
        PoiStruct fallbackPoiInfo;
        AbstractC20743315zY abstractC20743315zY;
        setVisibility(8);
        if ((aweme == null || (fallbackPoiInfo = aweme.getPoiStruct()) == null) && (fallbackPoiInfo = getFallbackPoiInfo()) == null) {
            return;
        }
        this.c = aweme;
        this.d = fallbackPoiInfo;
        setVisibility(0);
        PoiRankFeedBottomCollectView poiRankFeedBottomCollectView = (PoiRankFeedBottomCollectView) LIZ(R.id.t46);
        if (poiRankFeedBottomCollectView != null) {
            poiRankFeedBottomCollectView.setCurrentAweme(this.c);
        }
        PoiRankFeedBottomCollectView poiRankFeedBottomCollectView2 = (PoiRankFeedBottomCollectView) LIZ(R.id.t46);
        if (poiRankFeedBottomCollectView2 != null) {
            poiRankFeedBottomCollectView2.setPoiStruct(fallbackPoiInfo);
        }
        PoiRankFeedBottomCollectView poiRankFeedBottomCollectView3 = (PoiRankFeedBottomCollectView) LIZ(R.id.t46);
        if (poiRankFeedBottomCollectView3 != null) {
            poiRankFeedBottomCollectView3.setSimplePoiInfoStruct(PoiServiceImpl.LLJJJJLIIL().LJJLIIIJ(fallbackPoiInfo));
        }
        Context context = getContext();
        if (context instanceof FragmentActivity) {
            if (this.e == null) {
                this.e = (PoiFeedCollectViewModel) ViewModelProviders.of((FragmentActivity) context).get(PoiFeedCollectViewModel.class);
            }
            PoiFeedCollectViewModel poiFeedCollectViewModel = this.e;
            if (poiFeedCollectViewModel != null && (abstractC20743315zY = (AbstractC20743315zY) LIZ(R.id.t46)) != null) {
                String str = fallbackPoiInfo.poiId;
                if (str == null) {
                    str = "";
                }
                abstractC20743315zY.Q1(poiFeedCollectViewModel, str, fallbackPoiInfo.isCollected(), "", "", "");
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.15zA] */
    public PoiFlippedRestaurantBottomWidget(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = new LinkedHashMap();
        final FeedParam feedParam = new FeedParam();
        this.b = new ObservableProperty<FeedParam>(feedParam) { // from class: X.15zA
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, FeedParam feedParam2, FeedParam feedParam3) {
                HashMap<String, String> mobParams;
                Intrinsics.checkNotNullParameter(property, "property");
                if (!feedParam3.getPoiFeedParam().isWarmUpStyle()) {
                    PoiFlippedRestaurantBottomWidget poiFlippedRestaurantBottomWidget = this;
                    poiFlippedRestaurantBottomWidget.LIZ(R.id.t2l).setVisibility(8);
                    poiFlippedRestaurantBottomWidget.LIZ(R.id.t46).setVisibility(0);
                    PoiRankFeedBottomCollectView poiRankFeedBottomCollectView = (PoiRankFeedBottomCollectView) poiFlippedRestaurantBottomWidget.LIZ(R.id.t46);
                    if (poiRankFeedBottomCollectView != null) {
                        poiRankFeedBottomCollectView.setShowCollectBubble(false);
                    }
                    Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", poiFlippedRestaurantBottomWidget.getEnterFrom()));
                    PoiRankFeedBottomCollectView poiRankFeedBottomCollectView2 = (PoiRankFeedBottomCollectView) poiFlippedRestaurantBottomWidget.LIZ(R.id.t46);
                    if (poiRankFeedBottomCollectView2 != null && (mobParams = poiRankFeedBottomCollectView2.getMobParams()) != null) {
                        mobParams.putAll(mapMutableMapOf);
                        return;
                    }
                    return;
                }
                PoiFlippedRestaurantBottomWidget poiFlippedRestaurantBottomWidget2 = this;
                poiFlippedRestaurantBottomWidget2.LIZ(R.id.t46).setVisibility(8);
                poiFlippedRestaurantBottomWidget2.LIZ(R.id.t2l).setVisibility(0);
                C2237908j0.LIZ(poiFlippedRestaurantBottomWidget2.LIZ(R.id.t2l));
                View viewLIZ = poiFlippedRestaurantBottomWidget2.LIZ(R.id.t2l);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS40S0200000_28(viewLIZ, poiFlippedRestaurantBottomWidget2, 16));
            }
        };
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d28ea, this);
        View viewLIZ = LIZ(R.id.dhw);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS4S0300000_2(viewLIZ, context, this, 139));
        C2237908j0.LIZ(LIZ(R.id.dhw));
    }
}

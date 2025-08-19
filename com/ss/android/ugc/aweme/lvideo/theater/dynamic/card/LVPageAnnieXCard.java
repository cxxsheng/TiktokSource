package com.ss.android.ugc.aweme.lvideo.theater.dynamic.card;

import X.C09HB;
import X.C09HI;
import X.C09L0;
import X.C09L3;
import X.C09L5;
import X.C1534260pv3;
import X.C1534270pv4;
import X.C19405010pB;
import X.C1B93;
import X.C1B9A;
import X.C2323581Fqb;
import X.C2392609Iz;
import X.C829960WaN;
import X.C939970aSW;
import X.C945360abD;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Range;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.container.util.ResUtil;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.idl.CardType;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS300S0300000_26;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class LVPageAnnieXCard extends C09L0 implements OIDisplayListener, C1B93, IAnnieXLifeCycle, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final Fragment e;
    public final LVTPlayerViewModel f;
    public final C2392609Iz g;
    public final C2392609Iz h;
    public C2323581Fqb i;
    public int j;
    public final FrameLayout k;
    public AnnieXLynxView l;

    /* renamed from: m, reason: collision with root package name */
    public C09L5 f11139m;
    public int n;
    public long o;
    public String p;

    @Override // X.C1B93
    public final boolean LJJIII() {
        return true;
    }

    @Override // X.C1B93
    public final float LJLLLL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final float LJZ() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZI() {
        return 0.0f;
    }

    @Override // X.C1B93
    public final float LJZL() {
        return 1.0f;
    }

    @Override // X.C1B93
    public final void LLLIZZ(int i) {
    }

    @Override // X.C1B93
    public final boolean LLLLLZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentB() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentL() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentR() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentT() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getInvisiblePercentThrottle() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getVisiblePercentThrottle() {
        return 0.01f;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onPageDestroyed();
        }
    }

    @Override // X.C1B93
    public final View LJIJJLI() {
        return C945360abD.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final View getDisplaySensitiveView() {
        return C829960WaN.LIZ(this);
    }

    public final LVTPlayerViewModel h2() {
        return (LVTPlayerViewModel) this.h.LIZIZ(q[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LVPageAnnieXCard.class, "trackVM", "getTrackVM()Lcom/ss/android/ugc/aweme/lvideo/theater/LVTTrackFragmentVM;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LVPageAnnieXCard.class, "pagerPlayerVM", "getPagerPlayerVM()Lcom/ss/android/ugc/aweme/lvideo/theater/player/LVTPlayerViewModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("annieX_");
        C09L5 c09l5 = this.f11139m;
        if (c09l5 != null) {
            str = c09l5.LJFF;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append('_');
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final String getDisplayItemKey() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("annieX_");
        C09L5 c09l5 = this.f11139m;
        if (c09l5 != null) {
            str = c09l5.LJFF;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append('_');
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onPageDestroyed() {
        C2323581Fqb c2323581Fqb = this.i;
        if (c2323581Fqb != null) {
            EventCenter.unregisterJsEventSubscriber("updateCardViewHeight", c2323581Fqb);
            EventCenter.unregisterJsEventSubscriber("updateMuteStatus", c2323581Fqb);
            EventCenter.unregisterJsEventSubscriber("rejectRecording", c2323581Fqb);
            EventCenter.unregisterJsEventSubscriber("awemeProgress", c2323581Fqb);
        }
        this.f11139m = null;
        AnnieXLynxView annieXLynxView = this.l;
        if (annieXLynxView != null) {
            annieXLynxView.destroy();
        }
        this.l = null;
    }

    @Override // X.C09L0
    public final void onViewRecycled() {
        C2323581Fqb c2323581Fqb = this.i;
        if (c2323581Fqb != null) {
            EventCenter.unregisterJsEventSubscriber("updateCardViewHeight", c2323581Fqb);
            EventCenter.unregisterJsEventSubscriber("updateMuteStatus", c2323581Fqb);
            EventCenter.unregisterJsEventSubscriber("rejectRecording", c2323581Fqb);
            EventCenter.unregisterJsEventSubscriber("awemeProgress", c2323581Fqb);
        }
        this.f11139m = null;
        String loadUrl = this.p;
        AnnieXLynxView annieXLynxView = this.l;
        FrameLayout frameLayout = this.k;
        Intrinsics.checkNotNullParameter(loadUrl, "loadUrl");
        if (annieXLynxView != null) {
            AnnieXApiKt.LIZIZ(AnnieX.INSTANCE, "default_bid", loadUrl, annieXLynxView);
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
        IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
        IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateBundleReady(TemplateBundle templateBundle) {
        IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingSetup(Map<String, Object> map) {
        IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final String shouldRedirectImageUrl(String str) {
        return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
    }

    public static final class Factory implements C09L3 {
        public final Fragment LIZ;

        public Factory(Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.LIZ = fragment;
        }

        @Override // X.C09L3
        public final boolean LIZ(C09L5 card) {
            Intrinsics.checkNotNullParameter(card, "card");
            if (card.LIZ == CardType.FE_ANNIEX_CARD.getVALUE()) {
                return true;
            }
            return false;
        }

        @Override // X.C09L3
        public final C09L0 createViewHolder(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Fragment fragment = this.LIZ;
            LVPageAnnieXCard lVPageAnnieXCard = new LVPageAnnieXCard(this.LIZ, (LVTPlayerViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(LVTPlayerViewModel.class), new ALambdaS857S0100000_26(new ALambdaS881S0100000_50(fragment, 228), 362), null).getValue(), parent);
            if (lVPageAnnieXCard.e.getContext() != null) {
                AnnieX annieX = AnnieX.INSTANCE;
                Context contextRequireContext = lVPageAnnieXCard.e.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                annieX.ensureLynxInitialized(contextRequireContext);
            }
            return lVPageAnnieXCard;
        }

        /* JADX WARN: Type inference failed for: r1v7, types: [X.1Fqb, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
        @Override // X.C09L3
        public final void LIZIZ(C09L0 holder, C09L5 card, int i) {
            TemplateData templateDataFromString;
            String str;
            String str2;
            C09HI c09hi;
            String str3;
            C09HI c09hi2;
            C09HI c09hi3;
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(card, "card");
            if (holder instanceof LVPageAnnieXCard) {
                final LVPageAnnieXCard lVPageAnnieXCard = (LVPageAnnieXCard) holder;
                lVPageAnnieXCard.getClass();
                if (!TextUtils.isEmpty(card.LJFF)) {
                    lVPageAnnieXCard.f11139m = card;
                    lVPageAnnieXCard.n = i;
                    if (lVPageAnnieXCard.e.getContext() != null) {
                        lVPageAnnieXCard.o = System.currentTimeMillis();
                        final Context contextRequireContext = lVPageAnnieXCard.e.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        Uri uri = Uri.parse(card.LJFF);
                        String string = uri.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        lVPageAnnieXCard.p = string;
                        Object obj = card.LJJII;
                        if (!(obj instanceof TemplateData) || (templateDataFromString = (TemplateData) obj) == null) {
                            templateDataFromString = TemplateData.fromString(card.LJ);
                            Intrinsics.checkNotNullExpressionValue(templateDataFromString, "fromString(...)");
                        }
                        int i2 = (int) card.LJII;
                        Intrinsics.checkNotNull(uri);
                        String str4 = lVPageAnnieXCard.p;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String str5 = "";
                        if (!lVPageAnnieXCard.e.isAdded() || (c09hi3 = (C09HI) lVPageAnnieXCard.g.LIZIZ(LVPageAnnieXCard.q[0])) == null || (str = c09hi3.g) == null) {
                            str = "";
                        }
                        linkedHashMap.put("enter_from", str);
                        if (!lVPageAnnieXCard.e.isAdded() || (c09hi2 = (C09HI) lVPageAnnieXCard.g.LIZIZ(LVPageAnnieXCard.q[0])) == null || (str2 = c09hi2.h) == null) {
                            str2 = "";
                        }
                        linkedHashMap.put("enter_method", str2);
                        if (lVPageAnnieXCard.e.isAdded() && (c09hi = (C09HI) lVPageAnnieXCard.g.LIZIZ(LVPageAnnieXCard.q[0])) != null && (str3 = c09hi.h) != null) {
                            str5 = str3;
                        }
                        linkedHashMap.put("previous_page", str5);
                        linkedHashMap.put("rank", Integer.valueOf(lVPageAnnieXCard.n));
                        C1534270pv4 c1534270pv4LIZ = C1534260pv3.LIZ(templateDataFromString, i2, contextRequireContext, uri, str4, linkedHashMap, lVPageAnnieXCard.k, lVPageAnnieXCard);
                        lVPageAnnieXCard.l = c1534270pv4LIZ.LIZ;
                        card.LJJII = c1534270pv4LIZ.LIZIZ;
                        ?? r1 = new JsEventSubscriber() { // from class: X.1Fqb
                            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                            /* JADX WARN: Removed duplicated region for block: B:125:0x01bc A[PHI: r6
                              0x01bc: PHI (r6v6 java.lang.String) = (r6v3 java.lang.String), (r6v7 java.lang.String) binds: [B:124:0x01ba, B:122:0x01b6] A[DONT_GENERATE, DONT_INLINE]] */
                            /* JADX WARN: Removed duplicated region for block: B:131:0x01c8 A[PHI: r6
                              0x01c8: PHI (r6v4 java.lang.String) = (r6v3 java.lang.String), (r6v6 java.lang.String), (r6v6 java.lang.String), (r6v6 java.lang.String) binds: [B:124:0x01ba, B:126:0x01be, B:128:0x01c2, B:130:0x01c6] A[DONT_GENERATE, DONT_INLINE]] */
                            /* JADX WARN: Removed duplicated region for block: B:143:0x025c  */
                            /* JADX WARN: Removed duplicated region for block: B:78:0x0115  */
                            /* JADX WARN: Removed duplicated region for block: B:80:0x0119 A[PHI: r16
                              0x0119: PHI (r16v3 java.lang.String) = (r16v0 java.lang.String), (r16v4 java.lang.String) binds: [B:79:0x0117, B:77:0x0113] A[DONT_GENERATE, DONT_INLINE]] */
                            /* JADX WARN: Removed duplicated region for block: B:86:0x0125 A[PHI: r16
                              0x0125: PHI (r16v1 java.lang.String) = (r16v0 java.lang.String), (r16v3 java.lang.String), (r16v3 java.lang.String), (r16v3 java.lang.String) binds: [B:79:0x0117, B:81:0x011b, B:83:0x011f, B:85:0x0123] A[DONT_GENERATE, DONT_INLINE]] */
                            /* JADX WARN: Removed duplicated region for block: B:89:0x012f  */
                            /* JADX WARN: Removed duplicated region for block: B:98:0x0170  */
                            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public void onReceiveJsEvent(final com.bytedance.ies.xbridge.event.Js2NativeEvent r30) {
                                /*
                                    Method dump skipped, instructions count: 674
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C2323581Fqb.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
                            }
                        };
                        lVPageAnnieXCard.i = r1;
                        EventCenter.registerJsEventSubscriber("updateCardViewHeight", r1);
                        EventCenter.registerJsEventSubscriber("updateMuteStatus", r1);
                        EventCenter.registerJsEventSubscriber("rejectRecording", r1);
                        EventCenter.registerJsEventSubscriber("awemeProgress", r1);
                        EventCenter.registerJsEventSubscriber("awemeProgress", r1);
                    }
                }
            }
        }
    }

    public final void i2(int i) {
        ViewGroup.LayoutParams layoutParams;
        AnnieXLynxView annieXLynxView = this.l;
        if (annieXLynxView != null) {
            layoutParams = annieXLynxView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                ResUtil.INSTANCE.getClass();
                layoutParams.height = ResUtil.LIZ(i);
            }
        } else {
            layoutParams = null;
        }
        AnnieXLynxView annieXLynxView2 = this.l;
        if (annieXLynxView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(annieXLynxView2, layoutParams);
        }
        FrameLayout frameLayout = this.k;
        if (frameLayout != null) {
            frameLayout.requestLayout();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1B93
    public final void LJJZZI(CardContextState contextState) {
        MutableStateFlow<Boolean> mutableStateFlow;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        JsonObject jsonObject = new JsonObject();
        int iBooleanValue = 0;
        iBooleanValue = 0;
        jsonObject.addProperty("card_focus", (Number) 0);
        LVTPlayerViewModel lVTPlayerViewModelH2 = h2();
        if (lVTPlayerViewModelH2 != null && (mutableStateFlow = lVTPlayerViewModelH2.a) != null) {
            iBooleanValue = mutableStateFlow.getValue().booleanValue();
        }
        jsonObject.addProperty("mute", Integer.valueOf(iBooleanValue));
        TemplateData templateDataFromString = TemplateData.fromString(FormatExtensionKtKt.toJSONString(jsonObject));
        Intrinsics.checkNotNullExpressionValue(templateDataFromString, "fromString(...)");
        templateDataFromString.markState("clientProcess");
        AnnieXLynxView annieXLynxView = this.l;
        if (annieXLynxView != null) {
            annieXLynxView.updateData(templateDataFromString);
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.o;
        String path = this.p;
        int value = CardType.FE_ANNIEX_CARD.getVALUE();
        Intrinsics.checkNotNullParameter(path, "path");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
        eventMapBuilderNewBuilder.appendParam("load_time", jCurrentTimeMillis);
        eventMapBuilderNewBuilder.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        eventMapBuilderNewBuilder.appendParam("render_type", value);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dynamic_front_card_load_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.dynamic.log.DynamicCardLogger", "com.ss.android.ugc.aweme.lvideo.theater.dynamic.log.DynamicCardLogger", "logDynamicFrontCardLoadTime", "(Ljava/util/Map;JLjava/lang/String;I)V", "0");
        C939970aSW.LIZIZ(this.p, ProfileManager.VERSION, new LinkedHashMap());
        if (this.e.isAdded()) {
            i2(-2);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState cardContextState, C09HB c09hb) {
        C829960WaN.LIZIZ(cardContextState, c09hb);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplayRange(CardContextState cardContextState, Range<Float> range) {
        C829960WaN.LIZJ(cardContextState, range);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateReady(String str, boolean z) {
        IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardInvisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardVisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
        C939970aSW.LIZIZ(this.p, "0", new LinkedHashMap());
        if (this.e.isAdded()) {
            i2(-2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1B93
    public final void LLZZLLIL(CardContextState contextState, C1B9A actionCallback) {
        int iBooleanValue;
        MutableStateFlow<Boolean> mutableStateFlow;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("card_focus", (Number) 1);
        LVTPlayerViewModel lVTPlayerViewModelH2 = h2();
        if (lVTPlayerViewModelH2 != null && (mutableStateFlow = lVTPlayerViewModelH2.a) != null) {
            iBooleanValue = mutableStateFlow.getValue().booleanValue();
        } else {
            iBooleanValue = 0;
        }
        jsonObject.addProperty("mute", Integer.valueOf(iBooleanValue));
        TemplateData templateDataFromString = TemplateData.fromString(FormatExtensionKtKt.toJSONString(jsonObject));
        Intrinsics.checkNotNullExpressionValue(templateDataFromString, "fromString(...)");
        templateDataFromString.markState("clientProcess");
        AnnieXLynxView annieXLynxView = this.l;
        if (annieXLynxView != null) {
            annieXLynxView.updateData(templateDataFromString);
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onModuleMethodInvoked(String str, String str2, int i) {
        IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVPageAnnieXCard(Fragment fragment, LVTPlayerViewModel playerVM, ViewGroup parent) {
        super(C19405010pB.LIZJ(R.layout.__res_0x7f0d2392, parent));
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(playerVM, "playerVM");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.e = fragment;
        this.f = playerVM;
        fragment.getLifecycle().addObserver(this);
        this.g = new C2392609Iz(new ALambdaS300S0300000_26(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 3));
        this.h = new C2392609Iz(new ALambdaS300S0300000_26(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 4));
        this.k = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ayr);
        this.n = -1;
        this.p = "";
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
        IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
    }
}

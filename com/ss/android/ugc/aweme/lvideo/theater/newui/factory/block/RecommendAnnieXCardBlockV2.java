package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block;

import X.C09H8;
import X.C09HB;
import X.C09HI;
import X.C09HQ;
import X.C09L0;
import X.C10CN;
import X.C1534260pv3;
import X.C19405010pB;
import X.C1B93;
import X.C1B9A;
import X.C2323531FqW;
import X.C2323591Fqc;
import X.C2392609Iz;
import X.C829960WaN;
import X.C945360abD;
import X.InterfaceC2383809Fp;
import X.InterfaceC2392009It;
import android.content.Context;
import android.net.Uri;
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
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LVCardSpanType;
import com.ss.android.ugc.aweme.lvideo.theater.model.LynxInfo;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class RecommendAnnieXCardBlockV2 extends C09L0 implements OIDisplayListener, C1B93, IAnnieXLifeCycle, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final Fragment e;
    public final LVTPlayerViewModel f;
    public final C2392609Iz g;
    public final C2392609Iz h;
    public C2323591Fqc i;
    public int j;
    public final FrameLayout k;
    public AnnieXLynxView l;

    /* renamed from: m, reason: collision with root package name */
    public C2323531FqW f11142m;
    public int n;
    public String o;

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

    public static final class Factory implements InterfaceC2392009It {
        public final Fragment LIZ;

        @Override // X.InterfaceC2392009It
        public final LVCardSpanType LIZ() {
            return LVCardSpanType.FULL_SPAN;
        }

        public Factory(Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.LIZ = fragment;
        }

        @Override // X.InterfaceC2392009It
        public final boolean LIZIZ(InterfaceC2383809Fp blockBean) {
            LynxInfo lynxInfo;
            Intrinsics.checkNotNullParameter(blockBean, "blockBean");
            if (!(blockBean instanceof C2323531FqW) || (lynxInfo = ((C2323531FqW) blockBean).a) == null || !StringExtKt.isNotNullOrEmpty(lynxInfo.getRawData()) || !StringExtKt.isNotNullOrEmpty(lynxInfo.getLynxSchema())) {
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC2392009It
        public final C09L0 createViewHolder(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Fragment fragment = this.LIZ;
            RecommendAnnieXCardBlockV2 recommendAnnieXCardBlockV2 = new RecommendAnnieXCardBlockV2(this.LIZ, (LVTPlayerViewModel) FragmentViewModelLazyKt.createViewModelLazy(fragment, Reflection.getOrCreateKotlinClass(LVTPlayerViewModel.class), new ALambdaS857S0100000_26(new ALambdaS881S0100000_50(fragment, 232), 372), null).getValue(), parent);
            if (recommendAnnieXCardBlockV2.e.getContext() != null) {
                AnnieX annieX = AnnieX.INSTANCE;
                Context contextRequireContext = recommendAnnieXCardBlockV2.e.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                annieX.ensureLynxInitialized(contextRequireContext);
            }
            return recommendAnnieXCardBlockV2;
        }

        @Override // X.InterfaceC2392009It
        public final C09L0 LIZJ(ViewGroup parent, C10CN c10cn, C09H8 c09h8) {
            C10CN c10cn2 = C10CN.LIZ;
            Intrinsics.checkNotNullParameter(parent, "parent");
            return null;
        }

        /* JADX WARN: Type inference failed for: r1v7, types: [X.1Fqc, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
        @Override // X.InterfaceC2392009It
        public final void LIZLLL(C09L0 holder, InterfaceC2383809Fp data, int i) {
            String lynxSchema;
            String rawData;
            int iIntValue;
            String str;
            String str2;
            C09HI c09hi;
            String str3;
            C09HI c09hi2;
            C09HI c09hi3;
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(data, "data");
            if ((holder instanceof RecommendAnnieXCardBlockV2) && (data instanceof C2323531FqW)) {
                final RecommendAnnieXCardBlockV2 recommendAnnieXCardBlockV2 = (RecommendAnnieXCardBlockV2) holder;
                C2323531FqW data2 = (C2323531FqW) data;
                recommendAnnieXCardBlockV2.getClass();
                Intrinsics.checkNotNullParameter(data2, "data");
                recommendAnnieXCardBlockV2.i2();
                recommendAnnieXCardBlockV2.f11142m = data2;
                recommendAnnieXCardBlockV2.n = i;
                LynxInfo lynxInfo = data2.a;
                if (lynxInfo != null && (lynxSchema = lynxInfo.getLynxSchema()) != null && (rawData = lynxInfo.getRawData()) != null) {
                    Uri uri = Uri.parse(lynxSchema);
                    if (recommendAnnieXCardBlockV2.e.getContext() != null) {
                        Intrinsics.checkNotNull(uri);
                        final Context contextRequireContext = recommendAnnieXCardBlockV2.e.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        String string = uri.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        recommendAnnieXCardBlockV2.o = string;
                        TemplateData templateDataFromString = TemplateData.fromString(rawData);
                        Intrinsics.checkNotNullExpressionValue(templateDataFromString, "fromString(...)");
                        templateDataFromString.markState("serverProcess");
                        Integer height = lynxInfo.getHeight();
                        if (height == null || (iIntValue = height.intValue()) <= 0) {
                            iIntValue = 282;
                        }
                        String string2 = uri.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String str4 = "";
                        if (!recommendAnnieXCardBlockV2.e.isAdded() || (c09hi3 = (C09HI) recommendAnnieXCardBlockV2.g.LIZIZ(RecommendAnnieXCardBlockV2.p[0])) == null || (str = c09hi3.g) == null) {
                            str = "";
                        }
                        linkedHashMap.put("enter_from", str);
                        if (!recommendAnnieXCardBlockV2.e.isAdded() || (c09hi2 = (C09HI) recommendAnnieXCardBlockV2.g.LIZIZ(RecommendAnnieXCardBlockV2.p[0])) == null || (str2 = c09hi2.h) == null) {
                            str2 = "";
                        }
                        linkedHashMap.put("enter_method", str2);
                        if (recommendAnnieXCardBlockV2.e.isAdded() && (c09hi = (C09HI) recommendAnnieXCardBlockV2.g.LIZIZ(RecommendAnnieXCardBlockV2.p[0])) != null && (str3 = c09hi.h) != null) {
                            str4 = str3;
                        }
                        linkedHashMap.put("previous_page", str4);
                        linkedHashMap.put("rank", Integer.valueOf(recommendAnnieXCardBlockV2.n));
                        recommendAnnieXCardBlockV2.l = C1534260pv3.LIZ(templateDataFromString, iIntValue, contextRequireContext, uri, string2, linkedHashMap, recommendAnnieXCardBlockV2.k, recommendAnnieXCardBlockV2).LIZ;
                        ?? r1 = new JsEventSubscriber() { // from class: X.1Fqc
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
                                throw new UnsupportedOperationException("Method not decompiled: X.C2323591Fqc.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
                            }
                        };
                        recommendAnnieXCardBlockV2.i = r1;
                        EventCenter.registerJsEventSubscriber("updateCardViewHeight", r1);
                        EventCenter.registerJsEventSubscriber("updateMuteStatus", r1);
                        EventCenter.registerJsEventSubscriber("rejectRecording", r1);
                        EventCenter.registerJsEventSubscriber("awemeProgress", r1);
                    }
                }
            }
        }

        @Override // X.InterfaceC2392009It
        public final void LJ(C09L0 c09l0, InterfaceC2383809Fp interfaceC2383809Fp, int i, List<Object> list) {
            C09HQ.LIZ(c09l0, interfaceC2383809Fp, list);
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
        return (LVTPlayerViewModel) this.h.LIZIZ(p[1]);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onPageDestroyed() {
        i2();
        AnnieXLynxView annieXLynxView = this.l;
        if (annieXLynxView != null) {
            annieXLynxView.destroy();
        }
        this.l = null;
    }

    public final void i2() {
        C2323591Fqc c2323591Fqc = this.i;
        if (c2323591Fqc != null) {
            EventCenter.unregisterJsEventSubscriber("updateCardViewHeight", c2323591Fqc);
            EventCenter.unregisterJsEventSubscriber("updateMuteStatus", c2323591Fqc);
            EventCenter.unregisterJsEventSubscriber("rejectRecording", c2323591Fqc);
            EventCenter.unregisterJsEventSubscriber("awemeProgress", c2323591Fqc);
        }
        this.i = null;
        this.f11142m = null;
    }

    @Override // X.C09L0
    public final void onViewRecycled() {
        i2();
        String loadUrl = this.o;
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

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecommendAnnieXCardBlockV2.class, "trackVM", "getTrackVM()Lcom/ss/android/ugc/aweme/lvideo/theater/LVTTrackFragmentVM;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecommendAnnieXCardBlockV2.class, "pagerPlayerVM", "getPagerPlayerVM()Lcom/ss/android/ugc/aweme/lvideo/theater/player/LVTPlayerViewModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.C1B93
    public final String LJJIJIIJI() {
        String lynxSchema;
        LynxInfo lynxInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("annieX_");
        C2323531FqW c2323531FqW = this.f11142m;
        if (c2323531FqW != null && (lynxInfo = c2323531FqW.a) != null) {
            lynxSchema = lynxInfo.getLynxSchema();
        } else {
            lynxSchema = null;
        }
        sb.append(lynxSchema);
        sb.append('_');
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final String getDisplayItemKey() {
        String lynxSchema;
        LynxInfo lynxInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("annieX_");
        C2323531FqW c2323531FqW = this.f11142m;
        if (c2323531FqW != null && (lynxInfo = c2323531FqW.a) != null) {
            lynxSchema = lynxInfo.getLynxSchema();
        } else {
            lynxSchema = null;
        }
        sb.append(lynxSchema);
        sb.append('_');
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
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

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
        if (this.e.isAdded()) {
            j2(-2);
        }
    }

    public final void j2(int i) {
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
        if (this.e.isAdded()) {
            j2(-2);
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
    public RecommendAnnieXCardBlockV2(Fragment fragment, LVTPlayerViewModel playerVM, ViewGroup parent) {
        super(C19405010pB.LIZJ(R.layout.__res_0x7f0d2392, parent));
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(playerVM, "playerVM");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.e = fragment;
        this.f = playerVM;
        fragment.getLifecycle().addObserver(this);
        this.g = new C2392609Iz(new ALambdaS300S0300000_26(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 6));
        this.h = new C2392609Iz(new ALambdaS300S0300000_26(fragment, new ALambdaS835S0100000_4(fragment, 570), (Function0) null, 7));
        this.k = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ayr);
        this.n = -1;
        this.o = "";
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
        IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
    }
}

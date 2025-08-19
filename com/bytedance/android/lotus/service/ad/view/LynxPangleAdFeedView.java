package com.bytedance.android.lotus.service.ad.view;

import X.C1676610tce;
import X.C1CCR;
import X.C774480UJn;
import X.C970580bFt;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.lotus.service.ad.shadownode.PangleAdFeedShadowNode;
import com.bytedance.android.lotus.service.ad.utils.PangleSdkInitStatusEnum;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.pangolin.api.IPangolinAdSdkService;
import com.ss.android.ugc.aweme.pangolin.api.PangolinAdSdkServiceInitCallback;
import com.ss.android.ugc.aweme.pangolin.service.PangolinAdSdkServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes43.dex */
public final class LynxPangleAdFeedView extends UISimpleView<ViewGroup> implements TTAdNative.NativeExpressAdListener, TTNativeExpressAd.ExpressAdInteractionListener, TTAdDislike.DislikeInteractionCallback {
    public static final C1CCR Companion = new Object() { // from class: X.1CCR
    };
    public TTNativeExpressAd ad;
    public FrameLayout adContainer;
    public Integer adHeight;
    public Integer adWidth;
    public String codeId;
    public boolean mounted;
    public Function2<? super Integer, ? super String, Unit> onPangleInitFailed;
    public Function0<Unit> onPangleInitSuccess;

    @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
    public void onCancel() {
        C1676610tce.LIZIZ("LynxFeedAdView", "lynx feed ad click cancel");
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
    public void onShow() {
        C1676610tce.LIZIZ("LynxFeedAdView", "lynx feed ad dislike dialog show");
    }

    private final boolean hasValidAdConfig() {
        String str = this.codeId;
        if (str == null || StringsKt__StringsKt.isBlank(str) || this.adWidth == null || this.adHeight == null) {
            return false;
        }
        return true;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        this.mounted = false;
        C1676610tce.LIZIZ("LynxFeedAdView", "lynx feed ad destory");
        this.onPangleInitSuccess = null;
        this.onPangleInitFailed = null;
        TTNativeExpressAd tTNativeExpressAd = this.ad;
        if (tTNativeExpressAd != null) {
            tTNativeExpressAd.setDislikeCallback(null, null);
            tTNativeExpressAd.setExpressInteractionListener((TTNativeExpressAd.AdInteractionListener) null);
            tTNativeExpressAd.destroy();
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.12Z9] */
    private final void loadFeedAd() {
        Application hostApplication;
        if (!hasValidAdConfig()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalidAdConfig origin ad config is [code-id] ");
            sb.append(this.codeId);
            sb.append(" [ad-width] ");
            sb.append(this.adWidth);
            sb.append(" [ad-height] ");
            sb.append(this.adHeight);
            sendLynxEvent("OnAdFailed", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "invalidAdConfig"), TuplesKt.to("code", -1), TuplesKt.to("msg", StringBuilderCache.release(sb))));
            return;
        }
        C1676610tce.LIZIZ("LynxFeedAdView", "lynx start load feed ad");
        this.onPangleInitSuccess = new ALambdaS878S0100000_47(this, 15);
        this.onPangleInitFailed = new ALambdaS941S0100000_4(this, 1);
        Function0<Unit> function0 = this.onPangleInitSuccess;
        Function2<? super Integer, ? super String, Unit> function2 = this.onPangleInitFailed;
        PangleSdkInitStatusEnum pangleSdkInitStatusEnum = C774480UJn.LIZ;
        Intrinsics.checkNotNullParameter(pangleSdkInitStatusEnum, "<this>");
        PangleSdkInitStatusEnum pangleSdkInitStatusEnum2 = PangleSdkInitStatusEnum.SUCCESS;
        if (pangleSdkInitStatusEnum == pangleSdkInitStatusEnum2) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        PangleSdkInitStatusEnum pangleSdkInitStatusEnum3 = C774480UJn.LIZ;
        Intrinsics.checkNotNullParameter(pangleSdkInitStatusEnum3, "<this>");
        PangleSdkInitStatusEnum pangleSdkInitStatusEnum4 = PangleSdkInitStatusEnum.INITIALIZING;
        if (pangleSdkInitStatusEnum3 == pangleSdkInitStatusEnum4) {
            if (function0 != null) {
                ((ArrayList) C970580bFt.LIZ).add(new WeakReference(function0));
            }
            if (function2 == null) {
                return;
            }
            ((ArrayList) C970580bFt.LIZIZ).add(new WeakReference(function2));
            return;
        }
        if (function0 != null) {
            ((ArrayList) C970580bFt.LIZ).add(new WeakReference(function0));
        }
        if (function2 != null) {
            ((ArrayList) C970580bFt.LIZIZ).add(new WeakReference(function2));
        }
        final ?? r3 = new PangolinAdSdkServiceInitCallback() { // from class: X.12Z9
            @Override // com.ss.android.ugc.aweme.pangolin.api.PangolinAdSdkServiceInitCallback
            public final void onSuccess() {
                C1676610tce.LIZIZ("AdManager", "initPangleSdk in current process success");
                Iterator it = ((ArrayList) C970580bFt.LIZ).iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Function0 function02 = (Function0) ((Reference) next).get();
                    if (function02 != null) {
                        function02.invoke();
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("pendingSuccessCallback index of ");
                        sb2.append(i);
                        sb2.append(" has been release");
                        C1676610tce.LIZIZ("AdManager", StringBuilderCache.release(sb2));
                    }
                    i = i2;
                }
                ((ArrayList) C970580bFt.LIZ).clear();
            }

            @Override // com.ss.android.ugc.aweme.pangolin.api.PangolinAdSdkServiceInitCallback
            public final void onFail(int i, String str) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("initPangleSdk in current process failed, code: ");
                sb2.append(i);
                sb2.append(", msg: ");
                sb2.append(str);
                C1676610tce.LIZ("AdManager", StringBuilderCache.release(sb2));
                Iterator it = ((ArrayList) C970580bFt.LIZIZ).iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Function2 function22 = (Function2) ((Reference) next).get();
                    if (function22 != null) {
                        function22.invoke(Integer.valueOf(i), str);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("pendingFailedCallback index of ");
                        sb3.append(i2);
                        sb3.append(" has been release");
                        C1676610tce.LIZIZ("AdManager", StringBuilderCache.release(sb3));
                    }
                    i2 = i3;
                }
                ((ArrayList) C970580bFt.LIZIZ).clear();
            }
        };
        C1676610tce.LIZIZ("LotusPangleSdkUtil", "execute initPangleSdk start");
        IPangolinAdSdkService iPangolinAdSdkServiceLIZIZ = PangolinAdSdkServiceImpl.LIZIZ();
        if (iPangolinAdSdkServiceLIZIZ == null) {
            C774480UJn.LIZ = PangleSdkInitStatusEnum.FAILDED;
            C1676610tce.LIZ("LotusPangleSdkUtil", "initPangleSdk failed, get IPangolinAdSdkService failed");
            r3.onFail(-1, "get IPangolinAdSdkService failed");
            return;
        }
        BdpContextService bdpContextService = (BdpContextService) BdpManager.getInst().getService(BdpContextService.class);
        if (bdpContextService != null && (hostApplication = bdpContextService.getHostApplication()) != null) {
            if (iPangolinAdSdkServiceLIZIZ.isInitialized()) {
                C774480UJn.LIZ = pangleSdkInitStatusEnum2;
                C1676610tce.LIZIZ("LotusPangleSdkUtil", "pangle sdk already init");
                r3.onSuccess();
                return;
            } else {
                C774480UJn.LIZ = pangleSdkInitStatusEnum4;
                C1676610tce.LIZIZ("LotusPangleSdkUtil", "pangle sdk need init");
                iPangolinAdSdkServiceLIZIZ.init(hostApplication, new PangolinAdSdkServiceInitCallback() { // from class: X.1CCQ
                    @Override // com.ss.android.ugc.aweme.pangolin.api.PangolinAdSdkServiceInitCallback
                    public final void onSuccess() {
                        PangleSdkInitStatusEnum pangleSdkInitStatusEnum5 = C774480UJn.LIZ;
                        C774480UJn.LIZ = PangleSdkInitStatusEnum.SUCCESS;
                        C1676610tce.LIZIZ("LotusPangleSdkUtil", "initPangleSdk success");
                        r3.onSuccess();
                    }

                    @Override // com.ss.android.ugc.aweme.pangolin.api.PangolinAdSdkServiceInitCallback
                    public final void onFail(int i, String str) {
                        PangleSdkInitStatusEnum pangleSdkInitStatusEnum5 = C774480UJn.LIZ;
                        C774480UJn.LIZ = PangleSdkInitStatusEnum.FAILDED;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("initPangleSdk failed, code: ");
                        sb2.append(i);
                        sb2.append(", msg: ");
                        sb2.append(str);
                        C1676610tce.LIZ("LotusPangleSdkUtil", StringBuilderCache.release(sb2));
                        r3.onFail(i, str);
                    }
                });
                return;
            }
        }
        C774480UJn.LIZ = PangleSdkInitStatusEnum.FAILDED;
        C1676610tce.LIZ("LotusPangleSdkUtil", "initPangleSdk failed, get hostApplication failed");
        r3.onFail(-1, "get hostApplication failed");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxPangleAdFeedView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public ViewGroup createView(Context context) {
        this.mounted = true;
        FrameLayout frameLayout = new FrameLayout(this.mContext);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        this.adContainer = frameLayout;
        return frameLayout;
    }

    @LynxProp(name = "ad-height")
    public final void setAdHeight(int i) {
        C1676610tce.LIZIZ("LynxFeedAdView", "LynxProp set feed ad height");
        this.adHeight = Integer.valueOf(i);
    }

    @LynxProp(name = "ad-width")
    public final void setAdWidth(int i) {
        C1676610tce.LIZIZ("LynxFeedAdView", "LynxProp set feed ad width");
        this.adWidth = Integer.valueOf(i);
    }

    @LynxProp(name = "code-id")
    public final void setCodeId(String codeId) {
        Intrinsics.checkNotNullParameter(codeId, "codeId");
        C1676610tce.LIZIZ("LynxFeedAdView", "LynxProp set feed ad id");
        this.codeId = codeId;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        super.afterPropsUpdated(stylesDiffMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxProp afterPropsUpdated [props] ");
        sb.append(stylesDiffMap);
        sb.append(' ');
        C1676610tce.LIZIZ("LynxFeedAdView", StringBuilderCache.release(sb));
        if (this.mounted) {
            loadFeedAd();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener
    public void onNativeExpressAdLoad(List<? extends TTNativeExpressAd> ads) {
        Activity activity;
        Intrinsics.checkNotNullParameter(ads, "ads");
        C1676610tce.LIZIZ("LynxFeedAdView", "lynx feed ad load success");
        if (this.mounted) {
            TTNativeExpressAd tTNativeExpressAd = (TTNativeExpressAd) CollectionsKt___CollectionsKt.getOrNull(ads, 0);
            this.ad = tTNativeExpressAd;
            if (tTNativeExpressAd != null) {
                tTNativeExpressAd.setExpressInteractionListener(this);
                Context context = this.mContext.getContext();
                if (context instanceof Activity) {
                    activity = (Activity) context;
                } else {
                    activity = null;
                }
                tTNativeExpressAd.setDislikeCallback(activity, this);
                tTNativeExpressAd.render();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onAdClicked(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx feed ad click ");
        sb.append(i);
        C1676610tce.LIZIZ("LynxFeedAdView", StringBuilderCache.release(sb));
        sendLynxEvent("OnAdClick", null);
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onAdShow(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx feed ad show ");
        sb.append(i);
        C1676610tce.LIZIZ("LynxFeedAdView", StringBuilderCache.release(sb));
        sendLynxEvent("OnAdShow", null);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1Boa] */
    private final void resizeLynxUI(float f, float f2) {
        final PangleAdFeedShadowNode pangleAdFeedShadowNode;
        if (this.mounted) {
            LynxContext lynxContext = getLynxContext();
            ShadowNode shadowNodeFindShadowNodeBySign = null;
            if (lynxContext != null) {
                shadowNodeFindShadowNodeBySign = lynxContext.findShadowNodeBySign(getSign());
            }
            if ((shadowNodeFindShadowNodeBySign instanceof PangleAdFeedShadowNode) && (pangleAdFeedShadowNode = (PangleAdFeedShadowNode) shadowNodeFindShadowNodeBySign) != null && f2 >= 0.0f && f >= 0.0f) {
                final int i = (int) f;
                final int i2 = (int) f2;
                synchronized (pangleAdFeedShadowNode.e) {
                    TransmitHandler transmitHandler = pangleAdFeedShadowNode.c;
                    if (transmitHandler == null) {
                        pangleAdFeedShadowNode.d = new Runnable() { // from class: X.1Boa
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                pangleAdFeedShadowNode.LIZ(i, i2);
                            }
                        };
                    } else {
                        Intrinsics.checkNotNull(transmitHandler);
                        transmitHandler.post(new Runnable() { // from class: X.1Bob
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                pangleAdFeedShadowNode.LIZ(i, i2);
                            }
                        });
                    }
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdNative.NativeExpressAdListener, com.bytedance.sdk.openadsdk.common.CommonListener
    public void onError(int i, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx feed ad load error ");
        sb.append(i);
        sb.append(' ');
        sb.append(message);
        C1676610tce.LIZIZ("LynxFeedAdView", StringBuilderCache.release(sb));
        sendLynxEvent("OnAdFailed", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "adRequestFail"), TuplesKt.to("code", Integer.valueOf(i)), TuplesKt.to("msg", message)));
    }

    public final void sendLynxEvent(String str, Map<String, ? extends Object> map) {
        LynxContext lynxContext;
        EventEmitter eventEmitter;
        if (this.mounted && (lynxContext = getLynxContext()) != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), str);
            if (map != null) {
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    lynxDetailEvent.addDetail(entry.getKey(), entry.getValue());
                }
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onRenderFail(View view, String msg, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx feed ad render failed ");
        sb.append(i);
        sb.append(' ');
        sb.append(msg);
        C1676610tce.LIZ("LynxFeedAdView", StringBuilderCache.release(sb));
        sendLynxEvent("OnAdFailed", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "adRenderFail"), TuplesKt.to("code", Integer.valueOf(i)), TuplesKt.to("msg", msg)));
    }

    @Override // com.bytedance.sdk.openadsdk.TTNativeExpressAd.ExpressAdInteractionListener
    public void onRenderSuccess(View view, float f, float f2) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1676610tce.LIZIZ("LynxFeedAdView", "lynx feed ad render success");
        if (this.mounted) {
            sendLynxEvent("OnAdSuccess", MapsKt__MapsKt.mapOf(TuplesKt.to("width", Float.valueOf(f)), TuplesKt.to("height", Float.valueOf(f2))));
            if (view.getParent() == null) {
                FrameLayout frameLayout = this.adContainer;
                FrameLayout frameLayout2 = null;
                if (frameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adContainer");
                    frameLayout = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                FrameLayout frameLayout3 = this.adContainer;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adContainer");
                } else {
                    frameLayout2 = frameLayout3;
                }
                frameLayout2.addView(view);
                resizeLynxUI(UnitUtils.dp2px(f), UnitUtils.dp2px(f2));
                return;
            }
            TTNativeExpressAd tTNativeExpressAd = this.ad;
            if (tTNativeExpressAd != null) {
                tTNativeExpressAd.destroy();
            }
            loadFeedAd();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdDislike.DislikeInteractionCallback
    public void onSelected(int i, String value, boolean z) {
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx feed ad click filterWord ");
        sb.append(i);
        sb.append(' ');
        sb.append(value);
        sb.append(' ');
        sb.append(z);
        C1676610tce.LIZIZ("LynxFeedAdView", StringBuilderCache.release(sb));
        if (this.mounted) {
            FrameLayout frameLayout = this.adContainer;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adContainer");
                frameLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            resizeLynxUI(0.0f, 0.0f);
            TTNativeExpressAd tTNativeExpressAd = this.ad;
            if (tTNativeExpressAd != null) {
                tTNativeExpressAd.destroy();
            }
            sendLynxEvent("OnDislikeSelected", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, value)));
        }
    }
}

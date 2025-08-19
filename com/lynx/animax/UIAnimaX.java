package com.lynx.animax;

import X.C1783350wOo;
import X.C1CE1;
import X.C1CE2;
import X.C2215031Bfu;
import X.C2268391Djm;
import X.C2338621GZl;
import X.C2349161Gql;
import X.C2349181Gqn;
import X.InterfaceC2338771Ga0;
import X.InterfaceC2349101Gqf;
import X.TextureViewSurfaceTextureListenerC2349141Gqj;
import Y.ARunnableS379S0100000_43;
import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.animax.ability.BaseAbility;
import com.lynx.animax.base.VisibilityState;
import com.lynx.animax.loader.AnimaXLoaderCompletionHandler;
import com.lynx.animax.loader.AnimaXLoaderRequest;
import com.lynx.animax.loader.AnimaXLoaderResponse;
import com.lynx.animax.loader.AnimaXLoaderScheme;
import com.lynx.animax.player.VideoPlayerType;
import com.lynx.animax.util.AnimaXLog;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ForegroundListener;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.utils.LynxUIHelper;
import com.lynx.tasm.core.ResManager;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.eventreport.LynxEventReporter;
import com.lynx.tasm.provider.LynxResCallback;
import com.lynx.tasm.provider.LynxResRequest;
import com.lynx.tasm.provider.LynxResResponse;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.LynxResourceResponse;
import com.lynx.tasm.resourceprovider.generic.LynxGenericResourceFetcher;
import com.lynx.tasm.service.ILynxTrailService;
import com.lynx.tasm.service.LynxServiceCenter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public class UIAnimaX extends LynxUI<View> implements ForegroundListener {
    public static final /* synthetic */ int j = 0;
    public final LynxContext a;
    public boolean b;
    public C2338621GZl c;
    public final TextureViewSurfaceTextureListenerC2349141Gqj d;
    public final C1CE1 e;
    public boolean f;
    public final C2215031Bfu g;
    public boolean h;
    public boolean i;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onNodeReload() {
        super.onNodeReload();
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj != null) {
            textureViewSurfaceTextureListenerC2349141Gqj.f4926m.LJIILL();
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        super.destroy();
        AnimaXLog.LIZIZ("UIAnimaX", "UIAnimaX destroy");
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj != null) {
            textureViewSurfaceTextureListenerC2349141Gqj.LJ();
        }
    }

    @Override // com.lynx.tasm.behavior.ForegroundListener
    public final void onLynxViewEnterBackground() {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj;
        if (!this.b && (textureViewSurfaceTextureListenerC2349141Gqj = this.d) != null) {
            AnimaXPlayer animaXPlayer = textureViewSurfaceTextureListenerC2349141Gqj.f4926m;
            animaXPlayer.getClass();
            animaXPlayer.LJII(VisibilityState.BACKGROUND);
        }
    }

    @Override // com.lynx.tasm.behavior.ForegroundListener
    public final void onLynxViewEnterForeground() {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj;
        if (!this.b && (textureViewSurfaceTextureListenerC2349141Gqj = this.d) != null) {
            AnimaXPlayer animaXPlayer = textureViewSurfaceTextureListenerC2349141Gqj.f4926m;
            animaXPlayer.getClass();
            animaXPlayer.LJIIIIZZ(VisibilityState.BACKGROUND);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onLayoutUpdated() {
        super.onLayoutUpdated();
        if (this.e != null && this.d != null) {
            this.e.setPadding(getBorderLeftWidth() + getPaddingLeft(), getBorderTopWidth() + getPaddingTop(), getBorderRightWidth() + getPaddingRight(), getBorderBottomWidth() + getPaddingBottom());
            this.d.requestLayout();
        }
    }

    @LynxProp(name = "android-enable-screenshot")
    public void setEnableScreenshot(boolean z) {
        this.i = z;
    }

    @LynxProp(defaultBoolean = false, name = "ignore-lynx-lifecycle")
    public void setIgnoreLynxLifecycle(boolean z) {
        this.b = z;
    }

    @LynxProp(defaultBoolean = false, name = "enable-dialog-workaround")
    public void setEnableDialogWorkaround(boolean z) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj != null) {
            textureViewSurfaceTextureListenerC2349141Gqj.setEnableDialogWorkaround(z);
        }
    }

    @LynxProp(defaultInt = -1, name = "end-frame")
    public void setEndFrame(int i) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj != null) {
            textureViewSurfaceTextureListenerC2349141Gqj.setEndFrame(i);
        }
    }

    @LynxProp(name = "fps-event-interval")
    public void setFpsEventInterval(int i) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj != null) {
            textureViewSurfaceTextureListenerC2349141Gqj.setFpsEventInterval(i);
        }
    }

    @LynxProp(defaultBoolean = false, name = "ignore-attach-status")
    public void setIgnoreAttachStatus(boolean z) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj != null) {
            textureViewSurfaceTextureListenerC2349141Gqj.setIgnoreAttachStatus(z);
        }
    }

    @LynxProp(defaultBoolean = true, name = "keeplastframe")
    public void setKeepLastFrame(boolean z) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj != null) {
            textureViewSurfaceTextureListenerC2349141Gqj.setKeepLastFrame(z);
        }
    }

    @LynxProp(defaultBoolean = false, name = "loop")
    public void setLoop(boolean z) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj != null) {
            textureViewSurfaceTextureListenerC2349141Gqj.setLoop(z);
        }
    }

    @LynxProp(defaultInt = 1, name = "loop-count")
    public void setLoopCount(int i) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj != null) {
            textureViewSurfaceTextureListenerC2349141Gqj.setLoopCount(i);
        }
    }

    @LynxProp(name = "max-frame-rate")
    public void setMaxFrameRate(double d) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj != null) {
            textureViewSurfaceTextureListenerC2349141Gqj.setMaxFrameRate(d);
        }
    }

    @LynxProp(name = "objectfit")
    public void setObjectFit(String str) {
        this.g.LIZ(str, "objectfit");
    }

    @LynxProp(name = "progress")
    public void setProgress(float f) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj != null) {
            textureViewSurfaceTextureListenerC2349141Gqj.setProgress(f);
        }
    }

    @LynxProp(defaultBoolean = false, name = "auto-reverse")
    public void setReverseMode(boolean z) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj != null) {
            textureViewSurfaceTextureListenerC2349141Gqj.setAutoReverse(z);
        }
    }

    @LynxProp(name = "speed")
    public void setSpeed(float f) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj != null) {
            textureViewSurfaceTextureListenerC2349141Gqj.setSpeed(f);
        }
    }

    @LynxProp(defaultInt = 0, name = "start-frame")
    public void setStartFrame(int i) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj != null) {
            textureViewSurfaceTextureListenerC2349141Gqj.setStartFrame(i);
        }
    }

    @LynxProp(name = "anti-aliasing")
    public void setAntiAliasing(String str) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj != null) {
            textureViewSurfaceTextureListenerC2349141Gqj.setAntiAliasing(!"none".equals(str));
        }
    }

    @LynxProp(name = "dynamic-resource")
    public void setDynamicResource(boolean z) {
        this.g.LIZ(Boolean.valueOf(z), "dynamic-resource");
    }

    @LynxProp(name = "json")
    public void setJson(String str) {
        this.g.LIZ(str, "json");
        reportMotionEvent("json");
    }

    @LynxProp(name = "src")
    public void setSrc(String str) {
        this.g.LIZ(str, "src");
        reportMotionEvent(str);
    }

    @LynxProp(name = "src-format")
    public void setSrcFormat(String str) {
        this.g.LIZ(str, "src-format");
        reportMotionEvent(str);
    }

    @LynxProp(name = "video-frame-timeout")
    public void setVideoFrameTimeout(int i) {
        C2338621GZl c2338621GZl = this.c;
        if (c2338621GZl != null) {
            c2338621GZl.LJ.LIZJ = i;
        }
    }

    public static void LIZIZ(Callback callback) {
        if (callback != null) {
            callback.invoke(1, "animax view is not inited.");
        }
    }

    @LynxProp(defaultBoolean = true, name = "autoplay")
    public void setAutoPlay(boolean z) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj != null) {
            textureViewSurfaceTextureListenerC2349141Gqj.setAutoPlay(z);
            if (z) {
                this.d.f4926m.LJIILIIL();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void setEvents(Map<String, EventsListener> map) {
        boolean z;
        super.setEvents(map);
        if (map != null && map.containsKey("taplayers")) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
    }

    @LynxProp(name = "video-decoder-type")
    public void setVideoDecoderType(String str) {
        if (this.c != null && str != null && str.equals("tt-video-engine")) {
            this.c.LJ.LIZIZ = VideoPlayerType.CUSTOM;
        }
    }

    public UIAnimaX(LynxContext lynxContext) {
        super(lynxContext);
        this.a = lynxContext;
        T t2 = this.mView;
        if (t2 instanceof TextureViewSurfaceTextureListenerC2349141Gqj) {
            TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = (TextureViewSurfaceTextureListenerC2349141Gqj) t2;
            this.d = textureViewSurfaceTextureListenerC2349141Gqj;
            textureViewSurfaceTextureListenerC2349141Gqj.o = false;
        } else if (t2 instanceof C1CE1) {
            C1CE1 c1ce1 = (C1CE1) t2;
            this.e = c1ce1;
            TextureViewSurfaceTextureListenerC2349141Gqj animaXView = c1ce1.getAnimaXView();
            this.d = animaXView;
            animaXView.o = false;
        } else {
            TimonTransmit.android_view_View_post(t2, new ARunnableS379S0100000_43(this, 29));
        }
        this.g = new C2215031Bfu(this.d);
    }

    public static int[] LIZ(ReadableMap readableMap) {
        ReadableArray array = readableMap.getArray("frames");
        if (array == null) {
            return null;
        }
        int[] iArr = new int[array.size()];
        for (int i = 0; i < array.size(); i++) {
            iArr[i] = array.getInt(i);
        }
        return iArr;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        if (!(context instanceof LynxContext)) {
            LLog.e("UIAnimaX", "context is not LynxContext, create AnimaXView fail");
            return new View(context);
        }
        final LynxContext lynxContext = (LynxContext) context;
        final C2338621GZl c2338621GZl = new C2338621GZl(lynxContext, this);
        this.c = c2338621GZl;
        if (!C1783350wOo.LIZIZ("ANIMAX_MODEL_BLOCK_LIST_ANDROID", c2338621GZl)) {
            C2349161Gql c2349161Gql = new C2349161Gql(new C2349181Gqn(lynxContext.getContext(), c2338621GZl));
            ((ConcurrentHashMap) c2338621GZl.LIZLLL.LIZ).put(InterfaceC2338771Ga0.class, new InterfaceC2338771Ga0(lynxContext) { // from class: X.1GZx
                public final WeakReference<LynxContext> LIZIZ;

                @Override // X.InterfaceC2338771Ga0
                public final void LJ() {
                }

                {
                    this.LIZIZ = new WeakReference<>(lynxContext);
                }

                @Override // X.InterfaceC2338771Ga0
                public final void LIZIZ(C1139470feI c1139470feI) {
                    LynxContext lynxContext2 = this.LIZIZ.get();
                    if (lynxContext2 != null && lynxContext2.enableEventReporter()) {
                        Map<String, Object> mapLJFF = LJFF(c1139470feI.LIZ);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("reportError: ");
                        sb.append(mapLJFF);
                        AnimaXLog.LIZIZ("LynxAnimaXMonitorDefault", StringBuilderCache.release(sb));
                        LynxEventReporter.onEvent("animax_error", mapLJFF, lynxContext2.getInstanceId());
                    }
                }

                public final Map<String, Object> LJFF(Map<String, Object> map) {
                    LynxContext lynxContext2 = this.LIZIZ.get();
                    if (lynxContext2 == null) {
                        return map;
                    }
                    HashMap map2 = new HashMap(map);
                    map2.put("src_url", AnonymousClass0288.LIZ(InterfaceC2338771Ga0.LIZ.LIZ));
                    map2.put("page_url", AnonymousClass0288.LIZ(lynxContext2.getTemplateUrl()));
                    return map2;
                }

                @Override // X.InterfaceC2338771Ga0
                public final void LIZJ(C1518550pVi c1518550pVi) {
                    LynxContext lynxContext2 = this.LIZIZ.get();
                    if (lynxContext2 != null) {
                        if (!lynxContext2.enableEventReporter()) {
                            return;
                        }
                        HashMap<String, Object> mapAsHashMap = c1518550pVi.LIZJ.asHashMap();
                        String str = c1518550pVi.LIZ;
                        if (str != null) {
                            mapAsHashMap.put("default", str);
                        }
                        HashMap<String, Object> mapAsHashMap2 = c1518550pVi.LIZIZ.asHashMap();
                        HashMap map = new HashMap();
                        map.putAll(mapAsHashMap);
                        map.putAll(mapAsHashMap2);
                        Map<String, Object> mapLJFF = LJFF(map);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("reportPerformanceMetrics: ");
                        sb.append(mapLJFF);
                        AnimaXLog.LIZIZ("LynxAnimaXMonitorDefault", StringBuilderCache.release(sb));
                        LynxEventReporter.onEvent("animax_performance", mapLJFF, lynxContext2.getInstanceId());
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("report failed, metrics is null:");
                    sb2.append(false);
                    sb2.append(", context is null:");
                    sb2.append(true);
                    AnimaXLog.LIZ("LynxAnimaXMonitorDefault", StringBuilderCache.release(sb2));
                }
            });
            ((ConcurrentHashMap) c2338621GZl.LIZLLL.LIZ).put(InterfaceC2349101Gqf.class, new InterfaceC2349101Gqf() { // from class: X.1Gqc
                @Override // X.InterfaceC2349101Gqf
                public final List<InterfaceC2349091Gqe> LIZLLL() {
                    return Collections.singletonList(new InterfaceC2349091Gqe(c2338621GZl, lynxContext) { // from class: X.1GqZ
                        public final WeakReference<BaseAbility> LIZ;
                        public final WeakReference<LynxContext> LIZIZ;
                        public final boolean LIZJ;

                        @Override // X.InterfaceC2349091Gqe
                        public final AnimaXLoaderScheme getScheme() {
                            return AnimaXLoaderScheme.HTTP;
                        }

                        {
                            boolean z;
                            this.LIZ = new WeakReference<>(c2338621GZl);
                            this.LIZIZ = new WeakReference<>(lynxContext);
                            boolean zLIZJ = C1783350wOo.LIZJ(C1783350wOo.LIZ("ANIMAX_USE_LEGACY_FETCHER", c2338621GZl));
                            this.LIZJ = zLIZJ;
                            if (zLIZJ || lynxContext.getGenericResourceFetcher() == null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Generic fetcher unavailable, mUseLegacyFetcher: ");
                                sb.append(zLIZJ);
                                sb.append(", genericFetcher is null:");
                                if (lynxContext.getGenericResourceFetcher() == null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                sb.append(z);
                                AnimaXLog.LIZIZ("LynxHttpAnimaXLoader", StringBuilderCache.release(sb));
                            }
                        }

                        @Override // X.InterfaceC2349091Gqe
                        public final void LIZ(InterfaceC2349121Gqh interfaceC2349121Gqh, final InterfaceC2348971GqS interfaceC2348971GqS) {
                            Object lynxExtraData;
                            AnimaXLoaderRequest animaXLoaderRequest = (AnimaXLoaderRequest) interfaceC2349121Gqh;
                            if (animaXLoaderRequest.LIZ() == null) {
                                if (!this.LIZJ) {
                                    LynxContext lynxContext2 = this.LIZIZ.get();
                                    if (lynxContext2 == null) {
                                        AnimaXLog.LIZIZ("LynxHttpAnimaXLoader", "Generic fetcher unavailable: context is null");
                                    } else {
                                        LynxGenericResourceFetcher genericResourceFetcher = lynxContext2.getGenericResourceFetcher();
                                        if (genericResourceFetcher != null) {
                                            genericResourceFetcher.fetchResource(new LynxResourceRequest(animaXLoaderRequest.LIZIZ(), LynxResourceRequest.LynxResourceType.LynxResourceTypeLottie), new LynxResourceCallback<byte[]>() { // from class: X.1Gqb
                                                @Override // com.lynx.tasm.resourceprovider.LynxResourceCallback
                                                public final void onResponse(LynxResourceResponse<byte[]> lynxResourceResponse) {
                                                    byte[] data = lynxResourceResponse.getData();
                                                    if (data != null && lynxResourceResponse.getState() == LynxResourceResponse.ResponseState.SUCCESS) {
                                                        ((AnimaXLoaderCompletionHandler) interfaceC2348971GqS).LIZ(new AnimaXLoaderResponse<>(AnimaXLoaderResponse.Type.BYTE_ARRAY, data));
                                                    } else {
                                                        ((AnimaXLoaderCompletionHandler) interfaceC2348971GqS).LIZ(AnimaXLoaderResponse.LIZ(lynxResourceResponse.getError()));
                                                    }
                                                }
                                            });
                                            return;
                                        }
                                    }
                                }
                                LynxContext lynxContext3 = this.LIZIZ.get();
                                if (lynxContext3 != null) {
                                    lynxExtraData = lynxContext3.getLynxExtraData();
                                } else {
                                    lynxExtraData = null;
                                }
                                ResManager.inst().requestResource(new LynxResRequest(animaXLoaderRequest.LIZIZ(), lynxExtraData), new LynxResCallback() { // from class: X.1GqR
                                    @Override // com.lynx.tasm.provider.LynxResCallback
                                    public final void onFailed(LynxResResponse lynxResResponse) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("LynxResRequest failed with error: ");
                                        sb.append(lynxResResponse.getReasonPhrase());
                                        sb.append("status code: ");
                                        sb.append(lynxResResponse.getStatusCode());
                                        ((AnimaXLoaderCompletionHandler) interfaceC2348971GqS).LIZ(AnimaXLoaderResponse.LIZ(new Throwable(StringBuilderCache.release(sb))));
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
                                    @Override // com.lynx.tasm.provider.LynxResCallback
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final void onSuccess(com.lynx.tasm.provider.LynxResResponse r6) throws java.io.IOException, java.lang.NumberFormatException {
                                        /*
                                            r5 = this;
                                            java.io.InputStream r4 = r6.getInputStream()
                                            java.io.InputStream r0 = r6.getInputStream()
                                            r2 = 0
                                            if (r0 == 0) goto L4a
                                            int r3 = r0.available()     // Catch: java.io.IOException -> L10
                                            goto L11
                                        L10:
                                            r3 = 0
                                        L11:
                                            java.util.Map r1 = r6.getResponseHeaders()
                                            if (r1 == 0) goto L31
                                            java.lang.String r0 = "content-length"
                                            java.lang.Object r1 = r1.get(r0)
                                            java.util.List r1 = (java.util.List) r1
                                            if (r1 == 0) goto L31
                                            boolean r0 = r1.isEmpty()
                                            if (r0 != 0) goto L31
                                            java.lang.Object r0 = r1.get(r2)
                                            java.lang.String r0 = (java.lang.String) r0
                                            int r2 = java.lang.Integer.parseInt(r0)
                                        L31:
                                            if (r3 > 0) goto L6b
                                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                            java.lang.String r0 = "no length from stream, responseContentLength = "
                                            r1.append(r0)
                                            r1.append(r2)
                                            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                            java.lang.String r0 = "LynxResourceUtil"
                                            com.lynx.animax.util.AnimaXLog.LIZIZ(r0, r1)
                                            if (r2 <= 0) goto L6b
                                        L4a:
                                            byte[] r2 = X.C1783430wOw.LIZJ(r2, r4)
                                            if (r2 == 0) goto L5f
                                            com.lynx.animax.loader.AnimaXLoaderResponse r1 = new com.lynx.animax.loader.AnimaXLoaderResponse
                                            com.lynx.animax.loader.AnimaXLoaderResponse$Type r0 = com.lynx.animax.loader.AnimaXLoaderResponse.Type.BYTE_ARRAY
                                            r1.<init>(r0, r2)
                                        L57:
                                            X.1GqS r0 = r1
                                            com.lynx.animax.loader.AnimaXLoaderCompletionHandler r0 = (com.lynx.animax.loader.AnimaXLoaderCompletionHandler) r0
                                            r0.LIZ(r1)
                                            return
                                        L5f:
                                            java.lang.Throwable r1 = new java.lang.Throwable
                                            java.lang.String r0 = "Failed to load raw data with LynxResRequest"
                                            r1.<init>(r0)
                                            com.lynx.animax.loader.AnimaXLoaderResponse r1 = com.lynx.animax.loader.AnimaXLoaderResponse.LIZ(r1)
                                            goto L57
                                        L6b:
                                            r2 = r3
                                            goto L4a
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.C2348961GqR.onSuccess(com.lynx.tasm.provider.LynxResResponse):void");
                                    }
                                });
                                return;
                            }
                            String strLIZIZ = animaXLoaderRequest.LIZIZ();
                            BaseAbility baseAbility = this.LIZ.get();
                            if (baseAbility != null) {
                                strLIZIZ = baseAbility.LJIIJJI(strLIZIZ);
                            }
                            C2349011GqW.LIZ(new AnimaXLoaderRequest(strLIZIZ, animaXLoaderRequest.LIZJ), interfaceC2348971GqS);
                        }
                    });
                }
            });
            TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = new TextureViewSurfaceTextureListenerC2349141Gqj(c2349161Gql);
            if (!C1783350wOo.LIZJ(C1783350wOo.LIZ("ANIMAX_USE_CONTAINER_VIEW", c2338621GZl))) {
                return textureViewSurfaceTextureListenerC2349141Gqj;
            }
            return new C1CE1(textureViewSurfaceTextureListenerC2349141Gqj, new C1CE2(this));
        }
        LLog.e("UIAnimaX", "Device is not support, create AnimaXView fail");
        return new View(context);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public final boolean dispatchTouch(MotionEvent motionEvent) {
        if (this.f && this.d != null && isUserInteractionEnabled() && motionEvent.getAction() == 0) {
            RectF rectFConvertRectFromUIToScreen = LynxUIHelper.convertRectFromUIToScreen(this, new RectF(0.0f, 0.0f, getWidth(), getHeight()));
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            float rawX = motionEvent.getRawX() - rectFConvertRectFromUIToScreen.left;
            float rawY = motionEvent.getRawY() - rectFConvertRectFromUIToScreen.top;
            if (this.e == null) {
                motionEventObtain.setLocation(rawX, rawY);
            } else {
                motionEventObtain.setLocation(rawX - r0.getPaddingLeft(), rawY - this.e.getPaddingTop());
            }
            TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
            textureViewSurfaceTextureListenerC2349141Gqj.getClass();
            if (motionEventObtain.getAction() == 0) {
                textureViewSurfaceTextureListenerC2349141Gqj.f4926m.LJIIJJI(motionEventObtain.getX(), motionEventObtain.getY());
            }
        }
        return super.dispatchTouch(motionEvent);
    }

    public final void reportMotionEvent(final String str) {
        LynxContext lynxContext;
        ILynxTrailService iLynxTrailService;
        if (str != null && !str.isEmpty() && (lynxContext = this.a) != null && lynxContext.enableEventReporter() && !this.h && (iLynxTrailService = (ILynxTrailService) LynxServiceCenter.inst().getService(ILynxTrailService.class)) != null && "true".equals(iLynxTrailService.stringValueForTrailKey("enable_motion_ui_report"))) {
            this.h = true;
            LynxEventReporter.onEvent("lynxsdk_motion_ui_event", this.a.getInstanceId(), new LynxEventReporter.PropsBuilder() { // from class: X.1EhZ
                @Override // com.lynx.tasm.eventreport.LynxEventReporter.PropsBuilder
                public final Map build() {
                    String str2 = str;
                    HashMap map = new HashMap();
                    map.put("component_name", "animax-view");
                    map.put("src", str2);
                    return map;
                }
            });
        }
    }

    @LynxProp(name = "src-polyfill")
    public void setSrcPolyfill(ReadableMap readableMap) {
        if (readableMap instanceof JavaOnlyMap) {
            C2215031Bfu c2215031Bfu = this.g;
            JavaOnlyMap javaOnlyMap = (JavaOnlyMap) readableMap;
            com.lynx.animax.base.bridge.JavaOnlyMap javaOnlyMap2 = new com.lynx.animax.base.bridge.JavaOnlyMap();
            javaOnlyMap.asHashMap();
            for (Map.Entry<String, Object> entry : javaOnlyMap.entrySet()) {
                if (entry.getValue() instanceof String) {
                    javaOnlyMap2.put(entry.getKey(), entry.getValue());
                }
            }
            c2215031Bfu.LIZ(javaOnlyMap2, "src-polyfill");
            return;
        }
        AnimaXLog.LIZ("UIAnimaX", "setSrcPolyfill fail");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updatePropertiesInterval(StylesDiffMap stylesDiffMap) {
        super.updatePropertiesInterval(stylesDiffMap);
        C2215031Bfu c2215031Bfu = this.g;
        Map<String, Object> map = c2215031Bfu.LIZ;
        c2215031Bfu.LIZ = new HashMap();
        if (c2215031Bfu.LIZIZ != null) {
            HashMap map2 = (HashMap) map;
            com.lynx.animax.base.bridge.JavaOnlyMap javaOnlyMap = (com.lynx.animax.base.bridge.JavaOnlyMap) map2.get("src-polyfill");
            if (javaOnlyMap != null) {
                c2215031Bfu.LIZIZ.setSrcPolyfill(javaOnlyMap);
            }
            Boolean bool = (Boolean) map2.get("dynamic-resource");
            if (bool != null) {
                c2215031Bfu.LIZIZ.setDynamicResource(bool.booleanValue());
            }
            String str = (String) map2.get("objectfit");
            if (str != null) {
                c2215031Bfu.LIZIZ.setObjectFit(C2268391Djm.LIZ(str));
            }
            String str2 = (String) map2.get("src-format");
            String str3 = (String) map2.get("src");
            if (str2 != null && str2.length() > 0) {
                c2215031Bfu.LIZIZ.setSrc(str2);
            } else if (str3 != null && str3.length() > 0) {
                str2 = str3;
                c2215031Bfu.LIZIZ.setSrc(str2);
            }
            String str4 = (String) map2.get("json");
            if (str4 != null) {
                c2215031Bfu.LIZIZ.setJson(str4);
            }
        }
    }

    public void pause(ReadableMap readableMap, Callback callback) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj == null) {
            LIZIZ(callback);
            return;
        }
        textureViewSurfaceTextureListenerC2349141Gqj.f4926m.LJIIL();
        if (callback != null) {
            callback.invoke(0);
        }
    }

    public void play(ReadableMap readableMap, Callback callback) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj == null) {
            LIZIZ(callback);
            return;
        }
        textureViewSurfaceTextureListenerC2349141Gqj.f4926m.LJIILIIL();
        if (callback != null) {
            callback.invoke(0);
        }
    }

    public void resume(ReadableMap readableMap, Callback callback) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj == null) {
            LIZIZ(callback);
            return;
        }
        textureViewSurfaceTextureListenerC2349141Gqj.f4926m.LJIILLIIL();
        if (callback != null) {
            callback.invoke(0);
        }
    }

    public void stop(ReadableMap readableMap, Callback callback) {
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = this.d;
        if (textureViewSurfaceTextureListenerC2349141Gqj == null) {
            LIZIZ(callback);
            return;
        }
        textureViewSurfaceTextureListenerC2349141Gqj.f4926m.LJJIJLIJ();
        if (callback != null) {
            callback.invoke(0);
        }
    }

    public void getCurrentFrame(ReadableMap readableMap, Callback callback) {
        if (this.d == null) {
            LIZIZ(callback);
        } else if (callback != null) {
            callback.invoke(0, Double.valueOf(this.d.getCurrentFrame()));
        }
    }

    public void getDuration(ReadableMap readableMap, Callback callback) {
        if (this.d == null) {
            LIZIZ(callback);
        } else if (callback != null) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.putDouble("data", this.d.getDurationMs());
            callback.invoke(0, javaOnlyMap);
        }
    }

    public void isAnimating(ReadableMap readableMap, Callback callback) {
        if (this.d == null) {
            LIZIZ(callback);
        } else if (callback != null) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.putBoolean("data", this.d.f4926m.LJI());
            callback.invoke(0, javaOnlyMap);
        }
    }

    public void listenAnimationUpdate(ReadableMap readableMap, Callback callback) {
        C2338621GZl c2338621GZl = this.c;
        if (c2338621GZl == null) {
            LIZIZ(callback);
            return;
        }
        if (readableMap != null) {
            c2338621GZl.LJI = readableMap.getBoolean("isListen");
        }
        if (callback != null) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            javaOnlyMap.putBoolean("data", this.c.LJI);
            callback.invoke(0, javaOnlyMap);
        }
    }

    public void seek(ReadableMap readableMap, Callback callback) {
        if (this.d == null) {
            LIZIZ(callback);
            return;
        }
        this.d.f4926m.LJIIZILJ(readableMap.getInt("frame"));
        if (callback != null) {
            callback.invoke(0);
        }
    }

    public void subscribeUpdateEvent(ReadableMap readableMap, Callback callback) {
        if (this.d == null) {
            LIZIZ(callback);
            return;
        }
        this.d.f4926m.LJJIL(readableMap.getInt("frame"));
        if (callback != null) {
            callback.invoke(0);
        }
    }

    public void subscribeUpdateEvents(ReadableMap readableMap, Callback callback) {
        if (this.d == null) {
            LIZIZ(callback);
            return;
        }
        int[] iArrLIZ = LIZ(readableMap);
        if (iArrLIZ == null) {
            LIZIZ(callback);
            return;
        }
        this.d.f4926m.LJJIZ(true, iArrLIZ);
        if (callback != null) {
            callback.invoke(0);
        }
    }

    public void unsubscribeUpdateEvent(ReadableMap readableMap, Callback callback) {
        if (this.d == null) {
            LIZIZ(callback);
            return;
        }
        this.d.f4926m.LJJJ(readableMap.getInt("frame"));
        if (callback != null) {
            callback.invoke(0);
        }
    }

    public void unsubscribeUpdateEvents(ReadableMap readableMap, Callback callback) {
        if (this.d == null) {
            LIZIZ(callback);
            return;
        }
        int[] iArrLIZ = LIZ(readableMap);
        if (iArrLIZ == null) {
            LIZIZ(callback);
            return;
        }
        this.d.f4926m.LJJIZ(false, iArrLIZ);
        if (callback != null) {
            callback.invoke(0);
        }
    }

    public void playSegment(ReadableMap readableMap, Callback callback) {
        if (this.d == null) {
            LIZIZ(callback);
            return;
        }
        int i = readableMap.getInt("startFrame");
        int i2 = readableMap.getInt("endFrame");
        if (i2 > 0 && i > i2) {
            if (callback != null) {
                callback.invoke(1, "startFrame and endFrame are not valid!");
            }
        } else {
            this.d.f4926m.LJIILJJIL(i, i2);
            if (callback != null) {
                callback.invoke(0);
            }
        }
    }
}

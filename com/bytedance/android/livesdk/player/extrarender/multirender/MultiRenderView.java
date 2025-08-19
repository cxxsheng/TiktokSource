package com.bytedance.android.livesdk.player.extrarender.multirender;

import X.C0XNL;
import X.C0ZP7;
import X.InterfaceC903780ZQv;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.extrarender.multirender.MultiRenderController;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class MultiRenderView extends FrameLayout implements InterfaceC903780ZQv {
    public MultiRenderController a;
    public final Lazy b;
    public final Map<Integer, Surface> c;
    public Map<Integer, IRenderView> d;

    @Override // X.InterfaceC903780ZQv
    public final View LIZ() {
        return this;
    }

    public final MultiRenderController getController() {
        return this.a;
    }

    private final boolean getEnableSurfaceView() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // X.InterfaceC903780ZQv
    public final boolean LIZIZ() {
        Map<Integer, IRenderView> map = this.d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, IRenderView> entry : map.entrySet()) {
            if (entry.getValue().getSelfView() instanceof SurfaceView) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return !linkedHashMap.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.bytedance.android.livesdkapi.view.IRenderView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final void LIZJ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) this.a.LJ.LIZ()).entrySet()) {
            final int iIntValue = ((Number) entry.getKey()).intValue();
            C0ZP7 c0zp7 = (C0ZP7) entry.getValue();
            ?? r3 = ((LinkedHashMap) this.d).get(Integer.valueOf(iIntValue));
            if (r3 == 0) {
                if (getEnableSurfaceView() && (this.a.LIZIZ.getRenderView() instanceof SurfaceView)) {
                    SurfaceRenderView surfaceRenderView = new SurfaceRenderView(getContext());
                    SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0ZQ2
                        public AsyncContext _async_context;

                        @Override // android.view.SurfaceHolder.Callback
                        public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
                            Intrinsics.checkNotNullParameter(holder, "holder");
                        }

                        @Override // android.view.SurfaceHolder.Callback
                        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                LIZ(surfaceHolder);
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }

                        public final void LIZ(SurfaceHolder holder) {
                            Integer numValueOf;
                            Intrinsics.checkNotNullParameter(holder, "holder");
                            Surface surface = holder.getSurface();
                            MultiRenderController controller = this.a.getController();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("set multi_surface_");
                            sb.append(iIntValue);
                            sb.append('@');
                            if (surface != null) {
                                numValueOf = Integer.valueOf(surface.hashCode());
                            } else {
                                numValueOf = null;
                            }
                            sb.append(numValueOf);
                            sb.append(" surfaceCreated");
                            controller.LJIIIZ(StringBuilderCache.release(sb), true);
                            this.a.getController().LIZIZ.setExtraSurface(surface, iIntValue);
                            this.a.c.put(Integer.valueOf(iIntValue), surface);
                        }

                        @Override // android.view.SurfaceHolder.Callback
                        public final void surfaceDestroyed(SurfaceHolder holder) {
                            Integer numValueOf;
                            Intrinsics.checkNotNullParameter(holder, "holder");
                            Surface surface = holder.getSurface();
                            MultiRenderController controller = this.a.getController();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("remove multi_surface_");
                            sb.append(iIntValue);
                            sb.append('@');
                            if (surface != null) {
                                numValueOf = Integer.valueOf(surface.hashCode());
                            } else {
                                numValueOf = null;
                            }
                            sb.append(numValueOf);
                            sb.append(" surfaceDestroyed");
                            controller.LJIIIZ(StringBuilderCache.release(sb), true);
                            this.a.getController().LIZIZ.removeExtraSurface(surface, iIntValue);
                            this.a.c.remove(Integer.valueOf(iIntValue));
                        }
                    };
                    SurfaceHolder holder = surfaceRenderView.getHolder();
                    CallbackContextCarrier.captureAndSet(callback);
                    holder.addCallback(callback);
                    surfaceRenderView.setZOrderMediaOverlay(true);
                    r3 = surfaceRenderView;
                } else {
                    TextureRenderView textureRenderView = new TextureRenderView(getContext());
                    textureRenderView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0ZQ3
                        @Override // android.view.TextureView.SurfaceTextureListener
                        public final void onSurfaceTextureSizeChanged(SurfaceTexture st, int i, int i2) {
                            Intrinsics.checkNotNullParameter(st, "st");
                        }

                        @Override // android.view.TextureView.SurfaceTextureListener
                        public final void onSurfaceTextureUpdated(SurfaceTexture st) {
                            Intrinsics.checkNotNullParameter(st, "st");
                        }

                        @Override // android.view.TextureView.SurfaceTextureListener
                        public final boolean onSurfaceTextureDestroyed(SurfaceTexture st) {
                            Integer numValueOf;
                            Intrinsics.checkNotNullParameter(st, "st");
                            Surface surface = (Surface) ((LinkedHashMap) this.a.c).get(Integer.valueOf(iIntValue));
                            MultiRenderController controller = this.a.getController();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("remove multi_surface_");
                            sb.append(iIntValue);
                            sb.append('@');
                            if (surface != null) {
                                numValueOf = Integer.valueOf(surface.hashCode());
                            } else {
                                numValueOf = null;
                            }
                            sb.append(numValueOf);
                            sb.append(" onSurfaceTextureDestroyed");
                            controller.LJIIIZ(StringBuilderCache.release(sb), true);
                            this.a.getController().LIZIZ.removeExtraSurface(surface, iIntValue);
                            this.a.c.remove(Integer.valueOf(iIntValue));
                            return true;
                        }

                        @Override // android.view.TextureView.SurfaceTextureListener
                        public final void onSurfaceTextureAvailable(SurfaceTexture st, int i, int i2) {
                            Intrinsics.checkNotNullParameter(st, "st");
                            Surface surface = new Surface(st);
                            MultiRenderController controller = this.a.getController();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("set multi_surface_");
                            sb.append(iIntValue);
                            sb.append('@');
                            sb.append(surface.hashCode());
                            sb.append(" onSurfaceTextureAvailable");
                            controller.LJIIIZ(StringBuilderCache.release(sb), true);
                            this.a.getController().LIZIZ.setExtraSurface(surface, iIntValue);
                            this.a.c.put(Integer.valueOf(iIntValue), surface);
                        }
                    });
                    r3 = textureRenderView;
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 51;
                r3.setLayoutParams(layoutParams);
                r3.setScaleType(1);
                r3.setVideoSize(c0zp7.LIZLLL, c0zp7.LJ);
                addView(r3.getSelfView());
                MultiRenderController multiRenderController = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create render_");
                sb.append(iIntValue);
                sb.append('@');
                sb.append(r3.hashCode());
                sb.append(" useSurfaceView: ");
                sb.append(r3 instanceof SurfaceView);
                multiRenderController.LJIIIZ(StringBuilderCache.release(sb), false);
            }
            linkedHashMap.put(Integer.valueOf(iIntValue), r3);
        }
        Map<Integer, IRenderView> map = this.d;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : ((LinkedHashMap) map).entrySet()) {
            if (!linkedHashMap.containsKey(Integer.valueOf(((Number) entry2.getKey()).intValue()))) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
            int iIntValue2 = ((Number) entry3.getKey()).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, ((IRenderView) entry3.getValue()).getSelfView());
            this.c.remove(Integer.valueOf(iIntValue2));
        }
        this.d = linkedHashMap;
        Map<Integer, Surface> map2 = this.c;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry4 : ((LinkedHashMap) map2).entrySet()) {
            if (entry4.getValue() != null) {
                linkedHashMap3.put(entry4.getKey(), entry4.getValue());
            }
        }
        for (Map.Entry entry5 : linkedHashMap3.entrySet()) {
            this.a.LIZIZ.setExtraSurface((Surface) entry5.getValue(), ((Number) entry5.getKey()).intValue());
        }
    }

    public final void setController(MultiRenderController multiRenderController) {
        Intrinsics.checkNotNullParameter(multiRenderController, "<set-?>");
        this.a = multiRenderController;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.ext7.multirender.MultiRenderView", "com_bytedance_android_livesdk_player_extrarender_multirender_MultiRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View, X.InterfaceC903780ZQv
    public void setVisibility(int i) {
        if (i == getVisibility()) {
            return;
        }
        super.setVisibility(i);
        Map<Integer, IRenderView> map = this.d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            if (entry.getValue() instanceof SurfaceView) {
                C0ZP7 c0zp7 = (C0ZP7) ((LinkedHashMap) this.a.LJ.LIZ()).get(Integer.valueOf(iIntValue));
                if (c0zp7 != null && !c0zp7.LJI) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            int iIntValue2 = ((Number) entry2.getKey()).intValue();
            IRenderView iRenderView = (IRenderView) entry2.getValue();
            MultiRenderController multiRenderController = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set surface_view_");
            sb.append(iIntValue2);
            sb.append('@');
            sb.append(iRenderView.hashCode());
            sb.append(" visibility: ");
            sb.append(i);
            multiRenderController.LJIIIZ(StringBuilderCache.release(sb), false);
            iRenderView.setVisibility(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiRenderView(Context context, MultiRenderController controller) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.a = controller;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 430));
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        setId(R.id._1bi_res_0x7f0ab1fe);
        SceneContextHookUtil.setViewInvokePoint(this, "com.bytedance.android.livesdk.player.extrarender.multirender.MultiRenderView.<init>()");
        LIZJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        MultiRenderController multiRenderController = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create and init MultiRenderView@");
        sb.append(hashCode());
        sb.append(" scene@");
        sb.append(this.a.LIZIZ.context().LIZJ);
        multiRenderController.LJIIIZ(StringBuilderCache.release(sb), true);
    }
}

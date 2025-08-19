package com.ss.android.ugc.tools.sticker.container;

import X.C0S4R;
import X.C0XNL;
import X.C1054903xg;
import X.C706770RhA;
import X.C732670Shq;
import X.C734750SlC;
import X.C736350Snm;
import X.C736360Snn;
import X.C736370Sno;
import X.C736430Snu;
import X.C737430SpW;
import X.InterfaceC736630SoE;
import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class StickerContainer extends C1054903xg {
    public float a;
    public float b;
    public float c;
    public float d;
    public FrameLayout e;
    public Function1<? super String, Integer> f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickerContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void LIZJ(C736360Snn stickerManager) {
        Intrinsics.checkNotNullParameter(stickerManager, "stickerManager");
    }

    public void LIZLLL() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    public final float getBottomBorderMarginDp() {
        return this.d;
    }

    public final float getLeftBorderMarginDp() {
        return this.a;
    }

    public final FrameLayout getMStickerLayer() {
        return this.e;
    }

    public final float getRightBorderMarginDp() {
        return this.c;
    }

    public final float getTopBorderMarginDp() {
        return this.b;
    }

    public final Function1<String, Integer> getVideoLength() {
        return this.f;
    }

    public final void setBottomBorderMarginDp(float f) {
        this.d = f;
    }

    public final void setLeftBorderMarginDp(float f) {
        this.a = f;
    }

    public final void setRightBorderMarginDp(float f) {
        this.c = f;
    }

    public final void setTopBorderMarginDp(float f) {
        this.b = f;
    }

    public final void setVideoLength(Function1<? super String, Integer> function1) {
        this.f = function1;
    }

    public final void setMStickerLayer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.e = frameLayout;
    }

    public void LIZIZ(C736360Snn stickerManager) {
        Intrinsics.checkNotNullParameter(stickerManager, "stickerManager");
        stickerManager.LJII(new InterfaceC736630SoE() { // from class: X.0Snr
            @Override // X.InterfaceC736630SoE
            public final void LIZ(BaseSticker sticker, String packUuid) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(packUuid, "packUuid");
            }

            @Override // X.InterfaceC736630SoE
            public final int LIZJ(BaseSticker sticker, String packUuid) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                return this.LIZ.getMStickerLayer().indexOfChild(sticker.LJJI());
            }

            @Override // X.InterfaceC736630SoE
            public final void LJ(BaseSticker sticker, String packUuid) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ.getMStickerLayer(), sticker.LJJI());
                sticker.z = null;
            }

            @Override // X.InterfaceC736630SoE
            public final void LIZIZ(int i, BaseSticker sticker, String packUuid) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                if (i >= 0 && i < this.LIZ.getMStickerLayer().getChildCount()) {
                    this.LIZ.getMStickerLayer().addView(sticker.LJJI(), i);
                } else {
                    this.LIZ.getMStickerLayer().addView(sticker.LJJI());
                }
                sticker.LJLLLLLL(this.LIZ.getVideoLength());
            }

            @Override // X.InterfaceC736630SoE
            public final void LIZLLL(int i, BaseSticker sticker, String packUuid) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(packUuid, "packUuid");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[StickerContainer:bringStickerToLayer] size: ");
                sb.append(this.LIZ.getMStickerLayer().getChildCount());
                sb.append(", targetIndex: ");
                sb.append(i);
                sb.append(", view: ");
                sb.append(sticker.LJJI());
                sb.append(", sticker: ");
                sb.append(sticker);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                if (i >= 0 && i <= this.LIZ.getMStickerLayer().getChildCount()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewInLayout(this.LIZ.getMStickerLayer(), sticker.LJJI());
                    this.LIZ.getMStickerLayer().addView(sticker.LJJI(), i);
                }
            }
        });
    }

    @Override // X.C1054903xg, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.con.StickerContainer", "com_ss_android_ugc_tools_sticker_container_StickerContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(Function0<? extends RectF> canvasRect) {
        Intrinsics.checkNotNullParameter(canvasRect, "canvasRect");
        getLayoutParams().width = (int) canvasRect.invoke().width();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 1;
        C736350Snm.LIZ.getClass();
        ConcurrentHashMap<WeakReference<ViewGroup>, C732670Shq> concurrentHashMap = C736350Snm.LIZLLL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<WeakReference<ViewGroup>, C732670Shq> entry : concurrentHashMap.entrySet()) {
            if (Intrinsics.areEqual(entry.getKey().get(), this)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            C736350Snm.LIZLLL.put(entry2.getKey(), new C732670Shq(((C732670Shq) entry2.getValue()).LIZ, canvasRect));
        }
        ConcurrentHashMap<WeakReference<ViewGroup>, C736430Snu> concurrentHashMap2 = C736350Snm.LJ;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<WeakReference<ViewGroup>, C736430Snu> entry3 : concurrentHashMap2.entrySet()) {
            if (Intrinsics.areEqual(entry3.getKey().get(), this)) {
                linkedHashMap2.put(entry3.getKey(), entry3.getValue());
            }
        }
        for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
            RectF rectFInvoke = canvasRect.invoke();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[CoordinateTransform:updateContainerCoordinate] canvasSize: ");
            sb.append(rectFInvoke.width());
            sb.append(", ");
            sb.append(rectFInvoke.height());
            sb.append(", ");
            sb.append(rectFInvoke.top);
            sb.append(", container: ");
            sb.append(this);
            C737430SpW.LIZ(StringBuilderCache.release(sb));
            C736350Snm.LJ.put(entry4.getKey(), C736430Snu.LIZ((C736430Snu) entry4.getValue(), 0, 0, 0, 0, (int) rectFInvoke.width(), (int) rectFInvoke.height(), (int) rectFInvoke.top, 15));
        }
        C736350Snm.LIZ(this, "updateContainerCoordinate");
        requestLayout();
    }

    public void LIZ(C736360Snn stickerManager, C736370Sno config) {
        Intrinsics.checkNotNullParameter(stickerManager, "stickerManager");
        Intrinsics.checkNotNullParameter(config, "config");
        boolean z = config.LJ;
        C734750SlC.LIZ = z;
        C734750SlC.LIZIZ.postValue(Boolean.valueOf(z));
        LIZIZ(stickerManager);
        FrameLayout frameLayout = config.LIZLLL;
        if (frameLayout != null) {
            this.e = frameLayout;
        }
        Function1<String, Integer> function1 = config.LJII;
        if (function1 != null) {
            this.f = function1;
        }
        if (!C0S4R.LIZ()) {
            C736350Snm c736350Snm = C736350Snm.LIZ;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c736350Snm.getClass();
            int iLJIIIZ = C706770RhA.LJIIIZ(context);
            int iLIZJ = C706770RhA.LIZJ(context);
            if (iLJIIIZ != 0) {
                C736350Snm.LIZIZ = iLJIIIZ;
            }
            if (iLIZJ != 0) {
                C736350Snm.LIZJ = iLIZJ;
            }
            FrameLayout frameLayout2 = this.e;
            C732670Shq c732670Shq = new C732670Shq(config.LIZIZ, config.LJIIIZ);
            c736350Snm.getClass();
            C736350Snm.LJIILL(frameLayout2, c732670Shq);
        }
        Float f = config.LJIIJ;
        if (f != null) {
            this.a = f.floatValue();
        }
        Float f2 = config.LJIIJJI;
        if (f2 != null) {
            this.b = f2.floatValue();
        }
        Float f3 = config.LJIIL;
        if (f3 != null) {
            this.c = f3.floatValue();
        }
        Float f4 = config.LJIILIIL;
        if (f4 != null) {
            this.d = f4.floatValue();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 8.0f;
        this.b = 86.0f;
        this.c = 56.0f;
        this.d = 201.0f;
        this.e = new FrameLayout(context);
    }

    public /* synthetic */ StickerContainer(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}

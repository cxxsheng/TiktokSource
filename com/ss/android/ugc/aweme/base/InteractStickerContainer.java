package com.ss.android.ugc.aweme.base;

import X.C0XNL;
import X.C1665620tKv;
import X.C418520GMl;
import X.InterfaceC1665500tKj;
import X.ViewTreeObserverOnGlobalLayoutListenerC1665610tKu;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class InteractStickerContainer extends FrameLayout {
    public static final /* synthetic */ int c = 0;
    public InteractStickerLayoutManager a;
    public final Lazy b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractStickerContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final InteractStickerLayoutManager getLayoutManager() {
        return this.a;
    }

    private final Paint getPaintLine() {
        return (Paint) this.b.getValue();
    }

    public final void LIZLLL() {
        boolean z;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InteractStickerContainer#removeAllStickerViews] layoutManager != null ");
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ToolsLogUtil.e(c418520GMl, StringBuilderCache.release(sb));
        InteractStickerLayoutManager interactStickerLayoutManager = this.a;
        if (interactStickerLayoutManager != null) {
            interactStickerLayoutManager.LIZIZ();
        }
    }

    public final void setLayoutManager(InteractStickerLayoutManager interactStickerLayoutManager) {
        this.a = interactStickerLayoutManager;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        ABManager.getInstance().getBooleanValue(true, "interact_sticker_debug_switch", 31744, false);
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Integer num) {
        InteractStickerLayoutManager interactStickerLayoutManager = this.a;
        if (interactStickerLayoutManager != null) {
            Iterator it = ((ArrayList) interactStickerLayoutManager.LJII).iterator();
            while (it.hasNext()) {
                InterfaceC1665500tKj interfaceC1665500tKj = (InterfaceC1665500tKj) it.next();
                if (interfaceC1665500tKj instanceof View) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(((View) interfaceC1665500tKj).getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC1665610tKu(interfaceC1665500tKj, interactStickerLayoutManager, num));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.InteractStickerContainer", "com_ss_android_ugc_aweme_base_InteractStickerContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InteractStickerContainer(Context context, AttributeSet attributeSet, int i) {
        int i2;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        if ((i & 4) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, i2);
        new RectF();
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(123));
    }

    public final void LIZJ(InteractStickerParams interactStickerParams, C1665620tKv containerPosition, Function0<Long> curPosition) {
        Intrinsics.checkNotNullParameter(containerPosition, "containerPosition");
        Intrinsics.checkNotNullParameter(curPosition, "curPosition");
        ToolsLogUtil.d(C418520GMl.LIZIZ, "[InteractStickerContainer: init]");
        if (this.a == null) {
            this.a = new InteractStickerLayoutManager(this, interactStickerParams, containerPosition, curPosition);
        }
        InteractStickerLayoutManager interactStickerLayoutManager = this.a;
        if (interactStickerLayoutManager != null) {
            interactStickerLayoutManager.LIZIZ = interactStickerParams;
        }
        setClipChildren(false);
        setClipToPadding(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindSticker(java.util.List<? extends com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct> r20, com.ss.android.ugc.aweme.sticker.InteractStickerParams r21, com.ss.android.ugc.aweme.base.InteractSceneType r22, com.ss.android.ugc.aweme.feed.model.Aweme r23, int r24) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.InteractStickerContainer.bindSticker(java.util.List, com.ss.android.ugc.aweme.sticker.InteractStickerParams, com.ss.android.ugc.aweme.base.InteractSceneType, com.ss.android.ugc.aweme.feed.model.Aweme, int):void");
    }
}

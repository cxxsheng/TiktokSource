package com.ss.android.ugc.aweme.sticker.container;

import X.C0XNL;
import X.C736360Snn;
import X.C736370Sno;
import X.C736390Snq;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerDisplayView extends StickerContainer {
    public boolean g;
    public final Lazy h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickerDisplayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.tools.sticker.container.StickerContainer
    public final void LIZLLL() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    private final C736390Snq getStickerOperateListener() {
        return (C736390Snq) this.h.getValue();
    }

    @Override // com.ss.android.ugc.tools.sticker.container.StickerContainer
    public final void LIZIZ(C736360Snn stickerManager) {
        Intrinsics.checkNotNullParameter(stickerManager, "stickerManager");
        stickerManager.LJII(getStickerOperateListener());
    }

    @Override // com.ss.android.ugc.tools.sticker.container.StickerContainer
    public final void LIZJ(C736360Snn stickerManager) {
        Intrinsics.checkNotNullParameter(stickerManager, "stickerManager");
        stickerManager.LJII(getStickerOperateListener());
    }

    @Override // com.ss.android.ugc.tools.sticker.container.StickerContainer, X.C1054903xg, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.con.StickerDisplayView", "com_ss_android_ugc_aweme_sticker_container_StickerDisplayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.tools.sticker.container.StickerContainer
    public final void LIZ(C736360Snn stickerManager, C736370Sno config) {
        Intrinsics.checkNotNullParameter(stickerManager, "stickerManager");
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.g) {
            return;
        }
        super.LIZ(stickerManager, config);
        this.g = true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StickerDisplayView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        setMStickerLayer(this);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 248));
    }
}

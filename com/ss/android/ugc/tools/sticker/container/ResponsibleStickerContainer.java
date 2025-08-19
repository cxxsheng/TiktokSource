package com.ss.android.ugc.tools.sticker.container;

import X.C0XNL;
import X.C736360Snn;
import X.C736410Sns;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ResponsibleStickerContainer extends StickerContainer {
    public final Lazy g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ResponsibleStickerContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.tools.sticker.container.StickerContainer
    public final void LIZLLL() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    private final C736410Sns getStickerOperateListener() {
        return (C736410Sns) this.g.getValue();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.con.ResponsibleStickerContainer", "com_ss_android_ugc_tools_sticker_container_ResponsibleStickerContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ResponsibleStickerContainer(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        setMStickerLayer(this);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1322));
    }
}

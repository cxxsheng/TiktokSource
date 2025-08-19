package com.ss.android.ugc.aweme.interactsticker.flashmob;

import X.C0XNL;
import X.C742870SyI;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.interact.view.StickerHelpBoxView;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class RecordFlashMobStickerView extends C742870SyI {
    public final FlashMobInteractCommonStickerView getFlashMobView() {
        View view = this.g;
        if (view instanceof FlashMobInteractCommonStickerView) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView");
            return (FlashMobInteractCommonStickerView) view;
        }
        return null;
    }

    @Override // X.C742870SyI, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int26.fla1.RecordFlashMobStickerView", "com_ss_android_ugc_aweme_interactsticker_flashmob_RecordFlashMobStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordFlashMobStickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        UIUtils.getScreenWidth(context);
        this.w = false;
        LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d20b3, this);
        this.f = (StickerHelpBoxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y4f);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i___res_0x7f0a3f5e);
        this.x = 1.25f;
        this.y = 0.4f;
    }
}

package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.ui;

import X.C0XNL;
import X.C1384540m1Z;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.ui.InteractStickerIconTextView2;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class HashTagStickerCoreView extends InteractStickerIconTextView2 {
    public final int g;
    public final int[] h;
    public final Drawable i;
    public int j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HashTagStickerCoreView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.ui.InteractStickerIconTextView2
    public Drawable getBackgroundDrawable() {
        return this.i;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.ui.InteractStickerIconTextView2
    public int getInputHint() {
        return this.j;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.ui.InteractStickerIconTextView2
    public int getTextHintResId() {
        return this.g;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.ui.InteractStickerIconTextView2
    public int[] getTextShaderColors() {
        return this.h;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.ui.InteractStickerIconTextView2
    public Drawable getIconDrawable() throws Resources.NotFoundException {
        Drawable drawable;
        C1384540m1Z style = getStyle();
        if (style == null || (drawable = style.LIZLLL) == null) {
            Drawable drawable2 = getResources().getDrawable(R.drawable.__res_0x7f082402);
            Intrinsics.checkNotNullExpressionValue(drawable2, "getDrawable(...)");
            return drawable2;
        }
        return drawable;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.ui.InteractStickerIconTextView2
    public void setInputHint(int i) {
        this.j = i;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.ui.InteractStickerIconTextView2, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.ru.st.has4.ui.HashTagStickerCoreView", "com_ss_android_ugc_gamora_editor_v2_sticker_interact2_runtime_sticker_hashtag_ui_HashTagStickerCoreView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HashTagStickerCoreView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.g = R.string.__res_0x7f1120cc;
        this.h = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060549), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06054a), 0};
        Drawable drawable = getResources().getDrawable(R.drawable.__res_0x7f080b99);
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        this.i = drawable;
        this.j = R.string.__res_0x7f1120cc;
        LIZIZ();
    }
}

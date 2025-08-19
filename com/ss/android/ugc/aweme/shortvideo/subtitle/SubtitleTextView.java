package com.ss.android.ugc.aweme.shortvideo.subtitle;

import X.C0XNL;
import X.C734050Sk4;
import android.content.Context;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SubtitleTextView extends TextStickerEditText {
    public SubtitleStyleViewModel A;

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText
    public final void LJII() {
        this.d = 0;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText
    public int getScene() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText
    public final void LJFF() {
        if (this.f9677m == TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR) {
            setLineSpacing(this.q + 15.0f, getLineSpacingMultiplier());
        } else {
            setLineSpacing(15.0f, getLineSpacingMultiplier());
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText
    public final void LJI() {
        int iSp2px = (int) ((this.b * (40.0f / UIUtils.sp2px(getContext(), 28.0f))) / 2);
        int i = this.g;
        this.f = i + iSp2px;
        this.e = i + iSp2px;
        LJFF();
    }

    public final void setViewModel(SubtitleStyleViewModel subtitleStyleViewModel) {
        this.A = subtitleStyleViewModel;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText
    public void setAligin(int i) {
        super.setAligin(i);
        SubtitleStyleViewModel subtitleStyleViewModel = this.A;
        if (subtitleStyleViewModel != null) {
            Intrinsics.checkNotNull(subtitleStyleViewModel);
            subtitleStyleViewModel.Yk1().setValue(Integer.valueOf(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText
    public void setFontType(String fontType) {
        Intrinsics.checkNotNullParameter(fontType, "fontType");
        super.setFontType(fontType);
        SubtitleStyleViewModel subtitleStyleViewModel = this.A;
        if (subtitleStyleViewModel != null) {
            Intrinsics.checkNotNull(subtitleStyleViewModel);
            subtitleStyleViewModel.bl1().setValue(fontType);
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText, X.C764090TrQ, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sub9.SubtitleTextView", "com_ss_android_ugc_aweme_shortvideo_subtitle_SubtitleTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText
    public final void LIZ(Context context) {
        int i = C734050Sk4.LIZIZ;
        this.h = i * 2;
        this.g = i * 2;
        this.o = (int) UIUtils.dip2Px(context, 2.0f);
        Paint paint = new Paint();
        this.i = paint;
        paint.setColor(this.l);
        this.i.setStyle(Paint.Style.FILL);
        this.i.setAntiAlias(true);
        this.i.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        this.i.setPathEffect(new CornerPathEffect(this.o));
        this.k = new Path();
        setLayerType(1, null);
        LJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubtitleTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setInputType(131072);
        setGravity(17);
        setSingleLine(false);
        setHorizontallyScrolling(false);
        setTextSize(0, 40.0f);
        int i = C734050Sk4.LIZ;
        setPadding(i, i, i, i);
        setBackground(null);
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText
    public final void LIZJ(int i, TextStickerEditText.FillMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        super.LIZJ(i, mode);
        SubtitleStyleViewModel subtitleStyleViewModel = this.A;
        if (subtitleStyleViewModel != null) {
            Intrinsics.checkNotNull(subtitleStyleViewModel);
            subtitleStyleViewModel.al1().setValue(Integer.valueOf(mode.getFlag()));
            SubtitleStyleViewModel subtitleStyleViewModel2 = this.A;
            Intrinsics.checkNotNull(subtitleStyleViewModel2);
            subtitleStyleViewModel2.Zk1().setValue(Integer.valueOf(i));
        }
    }
}

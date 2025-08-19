package com.ss.android.ugc.aweme.shortvideo.subtitle;

import X.C0T21;
import X.C0T36;
import X.C0XNL;
import X.C1371380lgL;
import X.C709590Rli;
import X.C744410T1w;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SubtitleEditTypeLayout extends TextStickerInputLayout {
    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public int getLayoutRes() {
        return R.layout.__res_0x7f0d35b9;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public int getScene() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public int getTopMargin() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public void setGeneralFontSize(int i) {
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public final void LJI() {
        int i = this.i;
        if (i == TextStickerEditText.FillMode.MODE_TEXT_COLOR.getFlag()) {
            this.f.setImageResource(R.drawable.__res_0x7f080665);
        } else if (i == TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR.getFlag()) {
            this.f.setImageResource(R.drawable.__res_0x7f080664);
        } else if (i == TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR.getFlag()) {
            this.f.setImageResource(R.drawable.__res_0x7f080668);
        } else if (i == TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR.getFlag()) {
            this.f.setImageResource(R.drawable.__res_0x7f080667);
        } else if (i == TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR.getFlag()) {
            this.f.setImageResource(R.drawable.__res_0x7f080666);
        }
        ImageView mChangeModeImgView = this.f;
        Intrinsics.checkNotNullExpressionValue(mChangeModeImgView, "mChangeModeImgView");
        C744410T1w.LIZ(this.i, mChangeModeImgView);
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public final void LJIIJJI() {
        int flag;
        int i = this.i;
        TextStickerEditText.FillMode fillMode = TextStickerEditText.FillMode.MODE_TEXT_COLOR;
        if (i == fillMode.getFlag()) {
            flag = TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR.getFlag();
        } else if (i == TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR.getFlag()) {
            flag = TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR.getFlag();
        } else if (i == TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR.getFlag()) {
            flag = TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR.getFlag();
        } else if (i == TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR.getFlag()) {
            flag = TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR.getFlag();
        } else {
            flag = fillMode.getFlag();
        }
        this.i = flag;
    }

    public final class SubtitleStickerInputMobListener implements C0T21 {
        @Override // X.C0T21
        public final void LIZLLL(int i, int i2) {
        }

        @Override // X.C0T21
        public final void LJII(String enterMethod) {
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        }

        @Override // X.C0T21
        public final void LJIIJJI(String alignStr) {
            Intrinsics.checkNotNullParameter(alignStr, "alignStr");
        }

        @Override // X.C0T21
        public final void LJIIL(List<TextStickerTextWrap> wraps) {
            Intrinsics.checkNotNullParameter(wraps, "wraps");
        }

        @Override // X.C0T21
        public final void LJIILIIL(String toStatus) {
            Intrinsics.checkNotNullParameter(toStatus, "toStatus");
        }

        @Override // X.C0T21
        public final void LJIILJJIL(String enterMethod) {
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        }

        public SubtitleStickerInputMobListener() {
        }

        @Override // X.C0T21
        public final void LIZ(int i) {
            CreativeMonitorExperiment.LJII("select_text_style", new ALambdaS121S0101000_17(SubtitleEditTypeLayout.this, i, 11));
        }

        @Override // X.C0T21
        public final void LJIILLIIL(int i) {
            CreativeMonitorExperiment.LJII("select_text_color", new ALambdaS121S0101000_17(SubtitleEditTypeLayout.this, i, 10));
        }

        @Override // X.C0T21
        public final void LIZIZ(C1371380lgL type) {
            Intrinsics.checkNotNullParameter(type, "type");
            CreativeMonitorExperiment.LJII("select_text_font", new ALambdaS490S0200000_17(SubtitleEditTypeLayout.this, type, 80));
        }

        @Override // X.C0T21
        public void onTextTemplateEvent(String str, Effect effect, EffectCategoryModel effectCategoryModel, Map<String, String> map, Object obj) {
            C709590Rli.onTextTemplateEvent(this, str, effect, effectCategoryModel, map, obj);
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sub9.SubtitleEditTypeLayout", "com_ss_android_ugc_aweme_shortvideo_subtitle_SubtitleEditTypeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public final void LJ(Context context, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.M = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubtitleEditTypeLayout(Context context, AttributeSet attributes) {
        super(context, attributes);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.b = (int) ((40.0f / context2.getResources().getDisplayMetrics().density) + 0.5f);
        setTextStickerInputMobListener(new SubtitleStickerInputMobListener());
    }

    public final void LJIIZILJ(int i, int i2, int i3, boolean z, String str) {
        this.j = TextStickerEditText.FillMode.MODE_TEXT_NONE.getFlag();
        LJIILIIL();
        this.e.setSelectColorView(i2);
        if (z) {
            C0T36.LJIIIIZZ().LJIJJ(getScene(), true);
            LIZ();
        } else {
            if (!TextUtils.isEmpty("")) {
                TextStickerEditText textStickerEditText = this.d;
                Intrinsics.checkNotNull("");
                textStickerEditText.LJ(0, "");
            }
            this.e.setSelectColorView(i2);
            this.i = i;
            this.k = i3;
            C0T36.LJIIIIZZ().LJIJ(getScene(), str);
        }
        this.l = i2;
        this.i = i;
        LJI();
        String strLIZLLL = C0T36.LJIIIIZZ().LIZLLL(getScene());
        if (strLIZLLL != null) {
            this.d.setFontType(strLIZLLL);
        }
        this.d.LIZJ(this.l, TextStickerEditText.FillMode.getFillMode(this.i));
        this.d.setAligin(this.k);
        this.f9682t.LJFF();
        LJIIL();
        LJIILJJIL(C0T36.LJIIIIZZ().LIZJ(getScene()));
    }
}

package com.ss.android.ugc.aweme.editSticker.text.effect;

import X.C0T0X;
import X.C0T1Y;
import X.C0T26;
import X.C0T36;
import X.C0XNL;
import X.C1054203xZ;
import X.C1365670lX8;
import X.C706770RhA;
import X.C738060SqX;
import X.C744300T1l;
import X.C744360T1r;
import X.C744410T1w;
import X.C744430T1y;
import X.C811990VmU;
import Y.ATListenerS623S0100000_17;
import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextLayoutConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.effect.EffectTextStickerInputLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class EffectTextStickerInputLayout extends TextStickerInputLayout {
    public InnerEffectTextLayoutConfig H0;
    public final Lazy P;
    public float Q;
    public float R;
    public final int S;
    public C0T0X T;
    public final FrameLayout U;
    public final C1054203xZ V;
    public final C744360T1r W;

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public int getScene() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public void setData(TextStickerData textStickerData) {
    }

    public final InnerEffectTextLayoutConfig getInnerLayoutConfig() {
        return this.H0;
    }

    public final C0T0X getScaleInfo() {
        return this.T;
    }

    private final C738060SqX getKeva() {
        return (C738060SqX) this.P.getValue();
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public final void LIZ() throws Resources.NotFoundException {
        C0T36.LJIIIIZZ().LJIJJ(getScene(), true);
        super.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public final void LIZLLL() {
        C0T36.LJIIIIZZ().LJIJJ(getScene(), true);
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public final void LJIIJ() {
        if (this.f9680J) {
            AppCompatEditText focusableEditText = this.W.getFocusableEditText();
            if (focusableEditText != null) {
                C1365670lX8.LIZJ(getContext(), focusableEditText);
                return;
            }
            return;
        }
        C1365670lX8.LIZJ(getContext(), this.d);
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public List<TextStickerTextWrap> getTextWrapList() {
        if (this.f9680J) {
            return C0T1Y.LIZ(this.W);
        }
        return CollectionsKt__CollectionsKt.arrayListOf(C744300T1l.LIZLLL(null, this.d));
    }

    private final C744430T1y getMemoryText() {
        return new C744430T1y(C0T36.LJIIIIZZ().LIZLLL(getScene()), getKeva().LIZ.getInt("last_selected_font_shade_cover", TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR.getFlag()), this.l, getKeva().LIZ.getInt("last_selected_font_align_cover", 2));
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public final void LIZJ() {
        C738060SqX keva = getKeva();
        String strLIZLLL = C0T36.LJIIIIZZ().LIZLLL(getScene());
        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "getCurTypeface(...)");
        keva.getClass();
        keva.LIZ.storeString("last_selected_font_type_cover", strLIZLLL);
        C738060SqX keva2 = getKeva();
        keva2.LIZ.storeInt("last_selected_font_color_cover", this.l);
        C738060SqX keva3 = getKeva();
        keva3.LIZ.storeInt("last_selected_font_shade_cover", this.i);
        C738060SqX keva4 = getKeva();
        keva4.LIZ.storeInt("last_selected_font_align_cover", this.k);
        if (this.f9680J) {
            AppCompatEditText focusableEditText = this.W.getFocusableEditText();
            if (focusableEditText != null) {
                C1365670lX8.LIZ(getContext(), focusableEditText);
            }
        } else {
            C1365670lX8.LIZ(getContext(), this.d);
        }
        this.W.setEditable(false);
        C811990VmU.LIZIZ(this.d, false);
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

    public final void setScaleInfo(C0T0X value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!Intrinsics.areEqual(this.T, value)) {
            this.T = value;
            if (!value.LIZ) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0T1p
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        EffectTextStickerInputLayout effectTextStickerInputLayout = this.a;
                        effectTextStickerInputLayout.W.setMaxTextWidth(effectTextStickerInputLayout.T.LIZJ);
                        EffectTextStickerInputLayout effectTextStickerInputLayout2 = this.a;
                        effectTextStickerInputLayout2.d.setMaxWidth(effectTextStickerInputLayout2.T.LIZJ);
                        float width = this.a.getWidth();
                        float f = width / r1.T.LIZJ;
                        this.a.W.setScaleX(f);
                        this.a.W.setScaleY(f);
                        this.a.V.setScale(f);
                        this.a.d.setScaleX(f);
                        this.a.d.setScaleY(f);
                    }
                });
            }
        }
    }

    public final void LJIIZILJ(TextStickerData textStickerData) {
        setInnerLayoutConfig(textStickerData.getEffectTextLayoutConfig());
        if (this.H0 != null) {
            setEffectText(textStickerData.getTextWrapList());
            return;
        }
        C744430T1y memoryText = getMemoryText();
        String str = memoryText.LIZ;
        LJII(textStickerData.getTextWrapList(), memoryText.LIZIZ, memoryText.LIZJ, memoryText.LIZLLL, str, false, textStickerData.getFontSize(), 0);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.ef.EffectTextStickerInputLayout", "com_ss_android_ugc_aweme_editSticker_text_effect_EffectTextStickerInputLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setInnerLayoutConfig(InnerEffectTextLayoutConfig innerEffectTextLayoutConfig) {
        this.H0 = innerEffectTextLayoutConfig;
        if (innerEffectTextLayoutConfig != null) {
            this.W.setInnerLayoutConfig(innerEffectTextLayoutConfig);
            this.f9680J = true;
            this.d.setVisibility(4);
            this.u.setVisibility(8);
            this.W.setVisibility(0);
            return;
        }
        this.f9680J = false;
        this.d.setVisibility(0);
        this.u.setVisibility(0);
        this.W.setVisibility(4);
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public void setEffectText(List<TextStickerTextWrap> list) {
        if ((list != null && !list.isEmpty()) || ((!true) && list != null)) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (TextStickerTextWrap textStickerTextWrap : list) {
                arrayList.add(new C0T26(textStickerTextWrap.getText(), textStickerTextWrap.getSelectionStart(), false, textStickerTextWrap.getHasFocus()));
            }
            this.W.setText(arrayList);
            return;
        }
        this.W.setText(CollectionsKt__CollectionsKt.arrayListOf(new C0T26((String) null, 0, false, 15)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectTextStickerInputLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.P = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(36));
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.input_layout);
        this.S = ViewConfiguration.get(context).getScaledPagingTouchSlop();
        this.T = new C0T0X(0, false, 0.0f, 15);
        ScrollView scrollView = new ScrollView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(scrollView, layoutParams);
        scrollView.setFillViewport(true);
        viewGroup.addView(scrollView);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(scrollView, new ATListenerS623S0100000_17(this, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        scrollView.addView(frameLayout);
        this.U = frameLayout;
        C1054203xZ c1054203xZ = new C1054203xZ(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1054203xZ, layoutParams2);
        frameLayout.addView(c1054203xZ);
        this.V = c1054203xZ;
        C744360T1r c744360T1r = new C744360T1r(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c744360T1r, layoutParams3);
        c744360T1r.setVisibility(4);
        c744360T1r.setShowHint(true);
        String string = context.getString(R.string.__res_0x7f116b7e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c744360T1r.setHintString(string);
        c744360T1r.setMaxViewWidth(C706770RhA.LJIIIZ(context));
        c1054203xZ.addView(c744360T1r);
        this.W = c744360T1r;
        this.d.addTextChangedListener(new TextWatcher() { // from class: X.0T1q
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                TextStickerEditText textStickerEditText = this.a.d;
                C0T12 c0t12 = C744690T2y.LIZ;
                if (c0t12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("effectTextConfig");
                    c0t12 = null;
                }
                C811990VmU.LIZ(textStickerEditText, 20, c0t12.LIZJ, null);
            }
        });
        this.y.setVisibility(8);
        View view = this.q;
        if (view instanceof TextView) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) view).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061be9));
        }
        this.d.bringToFront();
        this.d.setHint(" ");
        ViewGroup.LayoutParams layoutParams4 = this.d.getLayoutParams();
        layoutParams4.width = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams4);
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public final void LJIIIZ(List list, int i, int i2, int i3, String str, boolean z, int i4, int i5) throws Resources.NotFoundException {
        this.W.setEditable(true);
        C811990VmU.LIZIZ(this.d, true);
        C744430T1y memoryText = getMemoryText();
        super.LJIIIZ(list, memoryText.LIZIZ, memoryText.LIZJ, memoryText.LIZLLL, memoryText.LIZ, z, i4, i5);
    }
}

package com.ss.android.ugc.aweme.sticker.text;

import X.C0T36;
import X.C0XNL;
import X.C1473905j4;
import X.C410370FwG;
import X.C744410T1w;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS54S0100000_17;
import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.view.ConstrainedHeightStickerEditText;
import com.ss.android.ugc.aweme.editSticker.text.view.TextSizeSlider;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class NewRecordTextStickerInputLayout extends TextStickerInputLayout {
    public View H0;
    public ViewGroup L0;
    public VideoPublishEditModel P;
    public TextSizeSlider P0;
    public ImageView Q;
    public ViewGroup R;
    public ImageView S;
    public ViewGroup T;
    public ImageView U;
    public ImageView V;
    public int V0;
    public ViewGroup W;
    public int b1;
    public final List<TextExtraStruct> g1;

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public int getLayoutRes() {
        return R.layout.__res_0x7f0d02ee;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public int getScene() {
        return 3;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public List<TextExtraStruct> getTextExtraList() {
        return null;
    }

    public final void setClickHashTagBtn(boolean z) {
    }

    public final void setClickMentionBtn(boolean z) {
    }

    public final ViewGroup getBottomParent() {
        return this.W;
    }

    public final ViewGroup getColorParent() {
        return this.R;
    }

    public final int getCurMode() {
        return this.V0;
    }

    public final VideoPublishEditModel getEditModel() {
        return this.P;
    }

    public final ImageView getIvAddHashTag() {
        return this.V;
    }

    public final ImageView getIvAddMention() {
        return this.U;
    }

    public final ImageView getIvChangeColor() {
        return this.Q;
    }

    public final ImageView getIvColorClose() {
        return this.S;
    }

    public final int getLastMode() {
        return this.b1;
    }

    public final View getMentionHashTahParent() {
        return this.H0;
    }

    public final ViewGroup getOneLineLayout() {
        return this.T;
    }

    public final ViewGroup getTitleLayout() {
        return this.L0;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public final void LIZ() throws Resources.NotFoundException {
        super.LIZ();
        ((ArrayList) this.g1).clear();
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public final void LIZLLL() {
        C0T36.LJIIIIZZ().LJIJJ(getScene(), true);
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

    public final int getAtCount() {
        TextStickerEditText textStickerEditText = this.d;
        int i = 0;
        if (textStickerEditText instanceof HashTagMentionEditText) {
            Intrinsics.checkNotNull(textStickerEditText, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText");
            List<TextExtraStruct> textExtraStructListWithHashTag = ((HashTagMentionEditText) textStickerEditText).getTextExtraStructListWithHashTag();
            if (textExtraStructListWithHashTag != null && (!(textExtraStructListWithHashTag instanceof Collection) || !textExtraStructListWithHashTag.isEmpty())) {
                Iterator<T> it = textExtraStructListWithHashTag.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((TextExtraStruct) it.next()).getType() == 0 && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return i;
    }

    public final int getHashTagCount() {
        TextStickerEditText textStickerEditText = this.d;
        int i = 0;
        if (textStickerEditText instanceof HashTagMentionEditText) {
            Intrinsics.checkNotNull(textStickerEditText, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText");
            List<TextExtraStruct> textExtraStructListWithHashTag = ((HashTagMentionEditText) textStickerEditText).getTextExtraStructListWithHashTag();
            if (textExtraStructListWithHashTag != null && (!(textExtraStructListWithHashTag instanceof Collection) || !textExtraStructListWithHashTag.isEmpty())) {
                Iterator<T> it = textExtraStructListWithHashTag.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((TextExtraStruct) it.next()).getType() == 1 && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return i;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public final void LJFF() {
        ConstraintLayout constraintLayout;
        ConstrainedHeightStickerEditText constrainedHeightStickerEditText;
        this.T = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.si3);
        this.W = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.ptx);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.mjd);
        this.U = imageView;
        if (imageView != null) {
            TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0T24
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ImageView ivAddMention;
                    VideoPublishEditModel editModel = this.a.getEditModel();
                    if (editModel != null && VideoPublishEditModelExt.LJJIJIL(editModel) && (ivAddMention = this.a.getIvAddMention()) != null) {
                        ivAddMention.setVisibility(8);
                    }
                }
            });
        }
        C1473905j4.LJ(this.U, new ALambdaS847S0100000_16(this, 875));
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.mi_);
        this.V = imageView2;
        C1473905j4.LJ(imageView2, new ALambdaS847S0100000_16(this, 876));
        this.H0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.qqk);
        this.L0 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.zub);
        TextStickerEditText textStickerEditText = this.d;
        TextSizeSlider textSizeSlider = null;
        if ((textStickerEditText instanceof ConstrainedHeightStickerEditText) && (constrainedHeightStickerEditText = (ConstrainedHeightStickerEditText) textStickerEditText) != null) {
            constrainedHeightStickerEditText.setConstrainHeight(true);
        }
        TextSizeSlider textSizeSlider2 = (TextSizeSlider) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id._0du_res_0x7f0aabfe);
        if (textSizeSlider2 != null) {
            textSizeSlider2.setMobCallback(new ALambdaS954S0100000_17(this, 49));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id._0dv_res_0x7f0aabff);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
                if ((parent instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) parent) != null) {
                    ConstraintSet constraintSet = new ConstraintSet();
                    constraintSet.clone(constraintLayout);
                    constraintSet.clear(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getId(), 7);
                    constraintSet.connect(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getId(), 6, 0, 6);
                    constraintSet.applyTo(constraintLayout);
                }
            }
            textSizeSlider = textSizeSlider2;
        }
        this.P0 = textSizeSlider;
        this.S = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.d7__res_0x7f0a1f81);
        this.Q = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.mpp);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.d8a);
        this.R = viewGroup;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ImageView imageView3 = this.Q;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS53S0100000_16(this, 113));
        }
        ImageView imageView4 = this.S;
        if (imageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS53S0100000_16(this, 114));
        }
        ImageView imageView5 = this.U;
        if (imageView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, new ACListenerS53S0100000_16(this, 115));
        }
        ImageView imageView6 = this.V;
        if (imageView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView6, new ACListenerS53S0100000_16(this, 116));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, new ACListenerS54S0100000_17(this, 53));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS54S0100000_17(this, 52));
    }

    public final void setBottomParent(ViewGroup viewGroup) {
        this.W = viewGroup;
    }

    public final void setColorParent(ViewGroup viewGroup) {
        this.R = viewGroup;
    }

    public final void setCurMode(int i) {
        this.V0 = i;
    }

    public final void setEditModel(VideoPublishEditModel videoPublishEditModel) {
        this.P = videoPublishEditModel;
    }

    public final void setIvAddHashTag(ImageView imageView) {
        this.V = imageView;
    }

    public final void setIvAddMention(ImageView imageView) {
        this.U = imageView;
    }

    public final void setIvChangeColor(ImageView imageView) {
        this.Q = imageView;
    }

    public final void setIvColorClose(ImageView imageView) {
        this.S = imageView;
    }

    public final void setLastMode(int i) {
        this.b1 = i;
    }

    public final void setMentionHashTahParent(View view) {
        this.H0 = view;
    }

    public final void setOneLineLayout(ViewGroup viewGroup) {
        this.T = viewGroup;
    }

    public final void setTitleLayout(ViewGroup viewGroup) {
        this.L0 = viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public final void LIZIZ(boolean z) {
        super.LIZIZ(z);
        LJIIZILJ(0);
        TextSizeSlider textSizeSlider = this.P0;
        if (textSizeSlider != null) {
            textSizeSlider.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public final void LJIILL(int i) {
        TextSizeSlider textSizeSlider;
        super.LJIILL(i);
        if (i > 0 && (textSizeSlider = this.P0) != null) {
            TextSizeSlider.LJFF(textSizeSlider, this.d, 6);
            textSizeSlider.LIZJ(100L);
        }
    }

    public final void LJIIZILJ(int i) {
        if (i == this.V0) {
            return;
        }
        this.V0 = i;
        if (i != 0) {
            if (i == 1) {
                ViewGroup viewGroup = this.R;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                this.e.setSelectColorView(this.l);
                ViewGroup viewGroup2 = this.T;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
                this.b1 = 0;
                return;
            }
            return;
        }
        ViewGroup viewGroup3 = this.R;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(8);
        }
        ViewGroup viewGroup4 = this.T;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(0);
        }
        this.b1 = 0;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.NewRecordTextStickerInputLayout", "com_ss_android_ugc_aweme_sticker_text_NewRecordTextStickerInputLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewRecordTextStickerInputLayout(int i, Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        setTextRecordMode(true);
        this.g1 = new ArrayList();
        this.b = i;
    }

    @Override // com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout
    public final void LJII(List list, int i, int i2, int i3, String str, boolean z, int i4, int i5) throws Resources.NotFoundException {
        ((ArrayList) this.g1).clear();
        if (!C410370FwG.LIZ(null)) {
            List<TextExtraStruct> list2 = this.g1;
            Intrinsics.checkNotNull(null);
            ((ArrayList) list2).addAll(null);
        }
        super.LJII(list, i, i2, i3, str, z, i4, i5);
    }
}

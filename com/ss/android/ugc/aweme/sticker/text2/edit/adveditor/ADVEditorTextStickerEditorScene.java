package com.ss.android.ugc.aweme.sticker.text2.edit.adveditor;

import X.C0T21;
import X.C0T2J;
import X.C0T2M;
import X.C0T2O;
import X.C0T36;
import X.C1371370lgK;
import X.C1371380lgL;
import X.C1373670lk2;
import X.C427150GiE;
import X.C734390Skc;
import X.C734680Sl5;
import X.C734690Sl6;
import X.C738080SqZ;
import X.C739650St6;
import X.C740940SvB;
import X.C744300T1l;
import X.InterfaceC1370990lfi;
import X.InterfaceC1371310lgE;
import X.InterfaceC1372180lhd;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontDrawableConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontTypeLayoutConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextSelectFontStyleGridLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.HashTagMentionEditText;
import com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene;
import com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.SimplePager;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper;
import com.ss.android.ugc.tools.mob.bus.MobClickBus;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS63S0301000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes10.dex */
public final class ADVEditorTextStickerEditorScene extends UIScene<C738080SqZ, C739650St6> implements TextWatcher {
    public HashTagMentionEditText a;
    public View b;
    public TextStickerEditText c;
    public View d;
    public View e;
    public View f;
    public View g;
    public View h;
    public View i;
    public View j;
    public ColorSelectLayout k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f12833m;
    public View n;
    public TextSelectFontStyleGridLayout o;
    public View p;
    public SimplePager q;
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 276));
    public C734390Skc s = new C734390Skc(TextStickerEditText.FillMode.MODE_TEXT_NONE, -1, 2);

    /* renamed from: t, reason: collision with root package name */
    public C734690Sl6 f12834t;
    public final C0T2J u;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public final VideoTextStickerInputLayoutHelper LLJJIJIL() {
        return getUiStates().getState().LJFF;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        TextStickerEditText textStickerEditText = this.c;
        if (textStickerEditText != null) {
            textStickerEditText.removeTextChangedListener(this);
        }
    }

    public final C734680Sl5 LLJJIJIIJIL() {
        HashTagMentionEditText hashTagMentionEditText;
        List<String> listEmptyList;
        if (this.c == null || (hashTagMentionEditText = this.a) == null) {
            return null;
        }
        TextStickerTextWrap textStickerTextWrapLIZLLL = C744300T1l.LIZLLL(null, hashTagMentionEditText);
        if (!textStickerTextWrapLIZLLL.isValid() || (listEmptyList = C744300T1l.LJIILL(textStickerTextWrapLIZLLL)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return new C734680Sl5(listEmptyList, this.s, this.f12834t, false);
    }

    @Override // com.bytedance.als.ui.UIScene
    public final void onHide() {
        super.onHide();
        TextStickerEditText textStickerEditText = this.c;
        if (textStickerEditText != null) {
            ((InputMethodManager) this.r.getValue()).hideSoftInputFromWindow(textStickerEditText.getWindowToken(), 0);
        }
        C0T2J c0t2j = this.u;
        QmiHandler.removeCallbacks2(c0t2j.LIZIZ, c0t2j.LIZJ);
        c0t2j.LIZLLL.set(false);
    }

    @Override // com.bytedance.als.ui.UIScene
    public final void onShow() {
        String str;
        C0T2M c0t2m;
        super.onShow();
        SimplePager simplePager = this.q;
        if (simplePager != null && (c0t2m = simplePager.LIZJ) != null) {
            str = c0t2m.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "PAGE_TAG_KEYBOARD")) {
            TextStickerEditText textStickerEditText = this.c;
            if (textStickerEditText != null) {
                textStickerEditText.requestFocus();
            }
            ((InputMethodManager) this.r.getValue()).showSoftInput(this.c, 2);
        }
    }

    public ADVEditorTextStickerEditorScene() {
        String strLIZLLL = C0T36.LJIIIIZZ().LIZLLL(0);
        if (strLIZLLL == null) {
            TextStickerEditText textStickerEditText = this.c;
            if (textStickerEditText != null) {
                strLIZLLL = textStickerEditText.getFontType();
            } else {
                strLIZLLL = null;
            }
        }
        this.f12834t = new C734690Sl6(strLIZLLL, C740940SvB.LIZ);
        this.u = new C0T2J(new ALambdaS848S0100000_17(this, 278));
    }

    public final void LLJJJ() {
        HashTagMentionEditText hashTagMentionEditText = this.a;
        if (hashTagMentionEditText == null) {
            return;
        }
        C734390Skc c734390Skc = this.s;
        int align = hashTagMentionEditText.getAlign();
        int i = c734390Skc.LIZJ;
        if (align != i) {
            hashTagMentionEditText.setAligin(i);
        }
        if (hashTagMentionEditText.getBgColorMode() != c734390Skc.LIZ.getFlag() || hashTagMentionEditText.getBgColor() != c734390Skc.LIZIZ) {
            hashTagMentionEditText.LIZJ(c734390Skc.LIZIZ, c734390Skc.LIZ);
        }
        C734690Sl6 c734690Sl6 = this.f12834t;
        int editFontSize = hashTagMentionEditText.getEditFontSize();
        int i2 = c734690Sl6.LIZIZ;
        if (editFontSize != i2) {
            hashTagMentionEditText.setFontSize(i2);
        }
        if (!Intrinsics.areEqual(hashTagMentionEditText.getFontType(), c734690Sl6.LIZ)) {
            hashTagMentionEditText.setFontType(c734690Sl6.LIZ);
        }
    }

    public final void LLJJJIL() {
        LinearLayout linearLayout;
        C1371380lgL c1371380lgLLIZJ = C0T36.LJIIIIZZ().LIZJ(0);
        if (c1371380lgLLIZJ == null || (linearLayout = this.l) == null) {
            return;
        }
        if (!c1371380lgLLIZJ.LIZ()) {
            linearLayout.setAlpha(0.34f);
            int childCount = linearLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i).setEnabled(false);
            }
            linearLayout.setTag(Boolean.FALSE);
            return;
        }
        linearLayout.setAlpha(1.0f);
        int childCount2 = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i2).setEnabled(true);
        }
        linearLayout.setTag(Boolean.TRUE);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        HashTagMentionEditText hashTagMentionEditText = this.a;
        if (hashTagMentionEditText != null) {
            hashTagMentionEditText.setText(editable);
        }
        this.u.LIZ();
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.0T2H] */
    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.a = (HashTagMentionEditText) requireViewById(R.id.h62);
        this.b = requireViewById(R.id._37l_res_0x7f0ac3a7);
        this.c = (TextStickerEditText) requireViewById(R.id.fpt);
        this.d = requireViewById(R.id.lkc);
        this.e = requireViewById(R.id.i0z);
        this.f = requireViewById(R.id.nw3);
        this.g = requireViewById(R.id._38z_res_0x7f0ac3de);
        this.h = requireViewById(R.id.i7y);
        this.i = requireViewById(R.id._0d4_res_0x7f0aac08);
        this.j = requireViewById(R.id._3_9_res_0x7f0ac438);
        this.k = (ColorSelectLayout) requireViewById(R.id.d7__res_0x7f0a1f80);
        this.l = (LinearLayout) requireViewById(R.id.xz2);
        this.f12833m = (LinearLayout) requireViewById(R.id.ajn);
        this.n = requireViewById(R.id.izm);
        this.o = (TextSelectFontStyleGridLayout) requireViewById(R.id._0bu_res_0x7f0aabac);
        this.p = requireViewById(R.id._37s_res_0x7f0ac3ae);
        TextStickerEditText textStickerEditText = this.c;
        if (textStickerEditText != null) {
            textStickerEditText.setLineSpacing(C427150GiE.LIZ(2.0d), 1.0f);
        }
        View view = this.d;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 4066));
        }
        getUiActions().LIZLLL.invoke();
        View view2 = this.e;
        Intrinsics.checkNotNull(view2);
        View view3 = this.f;
        Intrinsics.checkNotNull(view3);
        View view4 = this.g;
        Intrinsics.checkNotNull(view4);
        View view5 = this.h;
        Intrinsics.checkNotNull(view5);
        View view6 = this.i;
        Intrinsics.checkNotNull(view6);
        View view7 = this.j;
        Intrinsics.checkNotNull(view7);
        View view8 = this.n;
        Intrinsics.checkNotNull(view8);
        TextSelectFontStyleGridLayout textSelectFontStyleGridLayout = this.o;
        Intrinsics.checkNotNull(textSelectFontStyleGridLayout);
        View view9 = this.p;
        Intrinsics.checkNotNull(view9);
        this.q = new SimplePager(CollectionsKt__CollectionsKt.listOf((Object[]) new C0T2M[]{new C0T2M("PAGE_TAG_KEYBOARD", view2, view3, view4), new C0T2M("PAGE_TAG_TEXT_STYLE", view5, view6, view7), new C0T2M("PAGE_TAG_FONT_STYLE", view8, textSelectFontStyleGridLayout, view9)}), new C0T2O() { // from class: X.0T2H
            @Override // X.C0T2O
            public final void LIZ(C0T2M page) {
                Intrinsics.checkNotNullParameter(page, "page");
                page.LIZIZ.setAlpha(0.4f);
                page.LIZJ.setVisibility(8);
                page.LIZLLL.setVisibility(8);
            }

            @Override // X.C0T2O
            public final void LIZIZ(SimplePager.SelectPageFrom from, C0T2M page) {
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(page, "page");
                page.LIZIZ.setAlpha(1.0f);
                page.LIZJ.setVisibility(0);
                page.LIZLLL.setVisibility(0);
                if (Intrinsics.areEqual(page.LIZ, "PAGE_TAG_KEYBOARD")) {
                    ADVEditorTextStickerEditorScene aDVEditorTextStickerEditorScene = this.LIZ;
                    TextStickerEditText textStickerEditText2 = aDVEditorTextStickerEditorScene.c;
                    if (textStickerEditText2 != null) {
                        textStickerEditText2.requestFocus();
                    }
                    ((InputMethodManager) aDVEditorTextStickerEditorScene.r.getValue()).showSoftInput(aDVEditorTextStickerEditorScene.c, 2);
                } else {
                    ADVEditorTextStickerEditorScene aDVEditorTextStickerEditorScene2 = this.LIZ;
                    TextStickerEditText textStickerEditText3 = aDVEditorTextStickerEditorScene2.c;
                    if (textStickerEditText3 != null) {
                        ((InputMethodManager) aDVEditorTextStickerEditorScene2.r.getValue()).hideSoftInputFromWindow(textStickerEditText3.getWindowToken(), 0);
                    }
                }
                this.LIZ.getUiActions().LIZJ.invoke(from, page);
            }
        });
        ColorSelectLayout colorSelectLayout = this.k;
        if (colorSelectLayout != null) {
            colorSelectLayout.setNewStyle(true);
        }
        ColorSelectLayout colorSelectLayout2 = this.k;
        if (colorSelectLayout2 != null) {
            colorSelectLayout2.setColorChangeListener(new InterfaceC1372180lhd() { // from class: X.0T2K
                @Override // X.InterfaceC1372180lhd
                public final void LIZ(int i) {
                    ADVEditorTextStickerEditorScene aDVEditorTextStickerEditorScene = this.LIZ;
                    aDVEditorTextStickerEditorScene.s = C734390Skc.LIZ(aDVEditorTextStickerEditorScene.s, null, i, 0, 13);
                    aDVEditorTextStickerEditorScene.LLJJJ();
                    this.LIZ.u.LIZ();
                    ((C0T21) this.LIZ.LLJJIJIL().LIZLLL.getValue()).LJIILLIIL(i);
                }
            });
        }
        TextStickerEditText.FillMode[] fillModeArr = {TextStickerEditText.FillMode.MODE_TEXT_COLOR, TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR, TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR, TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR, TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR};
        LinearLayout linearLayout = this.l;
        if (linearLayout != null) {
            int childCount = linearLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i);
                C1373670lk2.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 300, new ALambdaS63S0301000_17(fillModeArr, i, this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 2));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setTag(fillModeArr[i]);
            }
        }
        Integer[] numArr = {1, 2, 3};
        LinearLayout linearLayout2 = this.f12833m;
        if (linearLayout2 != null) {
            int childCount2 = linearLayout2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout2, i2);
                C1373670lk2.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, 300, new ALambdaS63S0301000_17(numArr, i2, this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, 3));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setTag(numArr[i2]);
            }
        }
        TextSelectFontStyleGridLayout textSelectFontStyleGridLayout2 = this.o;
        if (textSelectFontStyleGridLayout2 != null) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f0624e9);
            textSelectFontStyleGridLayout2.setFontUIConfig(new TextFontTypeLayoutConfig(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), new TextFontDrawableConfig(-1, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), iRoundToInt, -1), new TextFontDrawableConfig(0, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 0, iRoundToInt, -1), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            textSelectFontStyleGridLayout2.LIZJ(C0T36.LJIIIIZZ().LJI());
            textSelectFontStyleGridLayout2.setMobFontStateListener(new InterfaceC1370990lfi() { // from class: X.0Sm7
                @Override // X.InterfaceC1370990lfi
                public final void LIZ(C1371380lgL c1371380lgL) {
                    if (c1371380lgL != null) {
                        MobClickBus.LIZ(new C728080SaR(c1371380lgL));
                    }
                }
            });
            textSelectFontStyleGridLayout2.setClickFontStyleListener(new InterfaceC1371310lgE() { // from class: com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene$initTextFont$2
                @Override // X.InterfaceC1371310lgE
                public final void LIZ(C1371380lgL c1371380lgL) {
                    boolean z;
                    int iIntValue;
                    int editFontSize;
                    if (c1371380lgL == null) {
                        return;
                    }
                    C1371370lgK.LIZLLL(new ALambdaS848S0100000_17(c1371380lgL, 277));
                    int iLIZIZ = C0T36.LJIIIIZZ().LIZIZ(0);
                    TextStickerEditText textStickerEditText2 = this.LIZ.c;
                    if (textStickerEditText2 != null && (editFontSize = textStickerEditText2.getEditFontSize()) > 0 && editFontSize != iLIZIZ && editFontSize != C740940SvB.LIZ) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C0T36.LJIIIIZZ().LJIJ(0, c1371380lgL.LJ);
                    ADVEditorTextStickerEditorScene aDVEditorTextStickerEditorScene = this.LIZ;
                    C734690Sl6 c734690Sl6 = aDVEditorTextStickerEditorScene.f12834t;
                    String strLIZLLL = C0T36.LJIIIIZZ().LIZLLL(0);
                    if (!z) {
                        Integer numValueOf = Integer.valueOf(C0T36.LJIIIIZZ().LIZIZ(0));
                        if (numValueOf.intValue() > 0) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = C740940SvB.LIZ;
                        }
                    } else {
                        iIntValue = this.LIZ.f12834t.LIZIZ;
                    }
                    c734690Sl6.getClass();
                    aDVEditorTextStickerEditorScene.f12834t = new C734690Sl6(strLIZLLL, iIntValue);
                    aDVEditorTextStickerEditorScene.LLJJJ();
                    this.LIZ.LLJJJIL();
                    this.LIZ.u.LIZ();
                    ((C0T21) this.LIZ.LLJJIJIL().LIZLLL.getValue()).LIZIZ(c1371380lgL);
                }
            });
        }
        int i3 = getUiStates().getState().LIZ;
        View view10 = this.b;
        if (view10 != null) {
            ViewGroup.LayoutParams layoutParams = view10.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = i3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view10, marginLayoutParams);
        }
        TextStickerEditText textStickerEditText2 = this.c;
        if (textStickerEditText2 != null) {
            textStickerEditText2.addTextChangedListener(this);
        }
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene$initEvents$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C738080SqZ) obj).LJ;
            }
        }, null, new ALambdaS901S0100000_17(this, 232), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene$initEvents$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C738080SqZ) obj).LIZJ;
            }
        }, null, new ALambdaS901S0100000_17(this, 233), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorScene$initEvents$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C738080SqZ) obj).LIZLLL;
            }
        }, null, new ALambdaS901S0100000_17(this, 234), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d02c5, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

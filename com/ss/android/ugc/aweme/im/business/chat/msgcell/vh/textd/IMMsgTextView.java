package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd;

import X.C0MLN;
import X.C0XNL;
import X.C1712260uY9;
import X.C1736950vBy;
import X.C1919370zwC;
import X.C2234771CSa;
import X.C2294691El6;
import X.C514820K0v;
import X.C579310Mh4;
import X.C853520XTn;
import X.InterfaceC2294701El7;
import X.InterfaceC2297211EpA;
import Y.AObjectS151S0100000_13;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.im.abtest.ABOptLongClickSpecialString;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.DouIMTextView;
import com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.select.Selector;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.SelectableTextViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper;
import com.ss.android.ugc.aweme.im.sdk.widget.RichTextSpanInterceptNoTextView;
import com.ss.android.ugc.aweme.im.widget.TextSelectableConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class IMMsgTextView extends LinearLayout implements InterfaceC2294701El7 {
    public final FrameLayout a;
    public final DouIMTextView b;
    public final RichTextSpanInterceptNoTextView c;
    public SelectableTextViewModel d;
    public C0MLN e;
    public TextSelectHelper f;
    public C1712260uY9 g;
    public boolean h;
    public CharSequence i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f10507m;
    public BaseContent n;
    public Message o;
    public float p;
    public boolean q;
    public boolean r;
    public boolean s;

    public final boolean getForceSystemTextView() {
        return this.s;
    }

    public final RichTextSpanInterceptNoTextView getRichTextSpanInterceptNoTextView() {
        return this.c;
    }

    public final CharSequence getText() {
        return this.i;
    }

    static {
        DuxUnitExtensionKt.dp2px(6);
    }

    public final int getLineHeight() {
        return (int) this.b.getLineHeight();
    }

    public final void LIZIZ() {
        if (this.h) {
            if (!this.b.isSelectDragging()) {
                this.b.selectCancel();
            }
        } else {
            TextSelectHelper textSelectHelper = this.f;
            if (textSelectHelper == null) {
                return;
            }
            textSelectHelper.hideSelection();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.h) {
            this.b.invalidate();
        } else {
            this.c.invalidate();
        }
        super.invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        X.C559630LqQ.LJFF("contentArea is required", false, false, false, 14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r4 = this;
            boolean r0 = r4.r
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r4.r = r0
            com.ss.android.ugc.aweme.im.sdk.widget.RichTextSpanInterceptNoTextView r0 = r4.c
            android.view.ViewParent r3 = r0.getParent()
        Le:
            r2 = 0
            if (r3 == 0) goto L36
            boolean r0 = r3 instanceof android.view.View
            if (r0 == 0) goto L36
            android.view.View r3 = (android.view.View) r3
            r0 = 2131381411(0x7f0a4ca3, float:1.8383138E38)
            java.lang.Object r1 = r3.getTag(r0)
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 == 0) goto L23
            r2 = r1
        L23:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L31
            com.ss.android.ugc.aweme.im.sdk.widget.RichTextSpanInterceptNoTextView r0 = r4.c
            r0.setContentArea(r3)
            return
        L31:
            android.view.ViewParent r3 = r3.getParent()
            goto Le
        L36:
            java.lang.String r2 = "contentArea is required"
            r1 = 14
            r0 = 0
            X.C559630LqQ.LJFF(r2, r0, r0, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView.LIZ():void");
    }

    public final int getMaxWidth() {
        boolean z;
        Integer numValueOf;
        DouIMTextView douIMTextView = this.b;
        if (douIMTextView != null && douIMTextView.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            DouIMTextView douIMTextView2 = this.b;
            if (douIMTextView2 == null) {
                return 0;
            }
            numValueOf = Integer.valueOf(douIMTextView2.getMaxWidth());
        } else {
            RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.c;
            if (richTextSpanInterceptNoTextView == null) {
                return 0;
            }
            numValueOf = Integer.valueOf(richTextSpanInterceptNoTextView.getMaxWidth());
        }
        if (numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }

    @Override // X.InterfaceC2294701El7
    public C2294691El6 getPositionLimit() {
        int iDp2px = DuxUnitExtensionKt.dp2px(44);
        AhaUtil.Companion.getClass();
        return new C2294691El6(iDp2px + C853520XTn.LIZJ(), UIUtils.getScreenHeight(getContext()) - DuxUnitExtensionKt.dp2px(95));
    }

    public final void setForceSystemTextView(boolean z) {
        this.s = z;
    }

    public final void setTextBackgroundColor(int i) {
        setBackgroundColor(i);
    }

    public final void setTextBackgroundResource(int i) {
        setBackgroundResource(i);
    }

    public final void setLineSpacingMulti(float f) {
        this.c.setLineSpacing(this.p, f);
    }

    public final void setLineSpacing(float f) {
        this.p = f;
        this.b.setLineSpacing(f);
        this.c.setLineSpacing(f, 1.0f);
    }

    public final void setMinWidthPx(int i) {
        this.b.setMinWidth(i);
        this.c.setMinWidth(i);
    }

    public final void setSpannableFactory(Spannable.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.c.setSpannableFactory(factory);
    }

    public final void setTextBackgroundDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        setBackground(drawable);
    }

    public final void setTextBottomPadding(int i) {
        this.f10507m = i;
        IMViewExtKt.LJ(this.b, i);
        IMViewExtKt.LJ(this.c, i);
    }

    public final void setTextColor(int i) {
        DouIMTextView douIMTextView = this.b;
        if (douIMTextView != null) {
            douIMTextView.setTextColor(i);
        }
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.c;
        if (richTextSpanInterceptNoTextView != null) {
            richTextSpanInterceptNoTextView.setTextColor(i);
        }
    }

    public final void setTextLeftPadding(int i) {
        this.j = i;
        IMViewExtKt.LJFF(this.b, i);
        IMViewExtKt.LJFF(this.c, i);
    }

    public final void setTextRightPadding(int i) {
        this.k = i;
        IMViewExtKt.LJI(this.b, i);
        IMViewExtKt.LJI(this.c, i);
    }

    public final void setTextSizePx(float f) {
        DouIMTextView douIMTextView = this.b;
        if (douIMTextView != null) {
            douIMTextView.setTextSizePx(f);
        }
        this.c.setTextSize(0, f);
    }

    public final void setTextTopPadding(int i) {
        this.l = i;
        IMViewExtKt.LJII(this.b, i);
        IMViewExtKt.LJII(this.c, i);
    }

    public final void setMaxWidth(float f) {
        DouIMTextView douIMTextView = this.b;
        if (douIMTextView != null) {
            douIMTextView.setMaxWidth((int) (f + 0.5f));
        }
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.c;
        if (richTextSpanInterceptNoTextView != null) {
            richTextSpanInterceptNoTextView.setMaxWidth((int) (f + 0.5f));
        }
    }

    public final void setMaxWidthPx(int i) {
        int i2 = (i - this.j) - this.k;
        this.b.setMaxWidth(i2);
        this.c.setMaxWidth(i2);
    }

    public final void setMinWidth(float f) {
        DouIMTextView douIMTextView = this.b;
        if (douIMTextView != null) {
            douIMTextView.setMinWidth((int) (f + 0.5f));
        }
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.c;
        if (richTextSpanInterceptNoTextView != null) {
            richTextSpanInterceptNoTextView.setMinWidth((int) (f + 0.5f));
        }
    }

    public final void setTextSize(float f) {
        setTextSizePx(TypedValue.applyDimension(2, f, getContext().getResources().getDisplayMetrics()));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.tex7.IMMsgTextView", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_textd_IMMsgTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setForceSingleLine(boolean z) {
        this.q = z;
        LIZ();
        if (z) {
            this.c.setForceHighlightForSelection(true);
            this.c.setSingleLine(true);
            this.c.setMaxLines(1);
            this.c.setEllipsize(TextUtils.TruncateAt.END);
        } else {
            this.c.setForceHighlightForSelection(false);
            this.c.setSingleLine(false);
            this.c.setMaxLines(UserPublishActiveness.INVALID_VALUE);
            this.c.setEllipsize(null);
        }
        setText(this.i);
    }

    public final void setText(CharSequence charSequence) {
        boolean z;
        if (TextUtils.isEmpty(charSequence)) {
            this.i = "";
        }
        this.i = charSequence;
        boolean zLIZIZ = DouIMTextView.LIZIZ(String.valueOf(charSequence));
        if (!this.q && !this.s && zLIZIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.b.setVisibility(0);
            this.c.setVisibility(8);
            this.b.setText(charSequence);
            this.h = true;
            return;
        }
        this.b.setVisibility(8);
        this.c.setVisibility(0);
        this.c.setText(charSequence);
        this.c.requestLayout();
        this.h = false;
    }

    public final void LJFF(CharSequence charSequence, boolean z) {
        boolean z2;
        if (TextUtils.isEmpty(charSequence)) {
            this.i = "";
        }
        this.i = charSequence;
        if (!this.q && !this.s && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            this.b.setVisibility(0);
            this.c.setVisibility(8);
            this.b.setText(charSequence);
            this.h = true;
            return;
        }
        this.b.setVisibility(8);
        this.c.setVisibility(0);
        this.c.setText(charSequence);
        this.c.requestLayout();
        this.h = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMMsgTextView(Context context, AttributeSet attrs) {
        super(context, attrs, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        DouIMTextView douIMTextView = new DouIMTextView(context);
        this.b = douIMTextView;
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = new RichTextSpanInterceptNoTextView(context, attrs, 0);
        this.c = richTextSpanInterceptNoTextView;
        setOrientation(1);
        frameLayout.addView(douIMTextView, new ViewGroup.LayoutParams(-2, -2));
        frameLayout.addView(richTextSpanInterceptNoTextView, new ViewGroup.LayoutParams(-2, -2));
        addView(frameLayout, new ViewGroup.LayoutParams(-2, -2));
        richTextSpanInterceptNoTextView.setPadding(0, 0, 0, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, new int[]{R.attr.__res_0x7f0406bb, R.attr.__res_0x7f0406bc, R.attr.__res_0x7f0406bd, R.attr.__res_0x7f0406be, R.attr.__res_0x7f0406bf, R.attr.__res_0x7f0406c0, R.attr.__res_0x7f0406c1, R.attr.__res_0x7f0406c2, R.attr.__res_0x7f0406c4, R.attr.__res_0x7f0406c5, R.attr.__res_0x7f0406c6});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        CharSequence string = typedArrayObtainStyledAttributes.getString(0);
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 20);
        float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 6);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1);
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        int color = typedArrayObtainStyledAttributes.getColor(1, ViewCompat.MEASURED_STATE_MASK);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
        this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0);
        this.f10507m = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        setText(string);
        if (dimensionPixelSize5 != 0) {
            LJI(dimensionPixelSize5, dimensionPixelSize5, dimensionPixelSize5, dimensionPixelSize5);
        } else {
            LJI(this.j, this.l, this.k, this.f10507m);
        }
        setLineSpacing(dimensionPixelSize2);
        setTextSizePx(dimensionPixelSize);
        setTextColor(color);
        setMaxWidthPx(dimensionPixelSize3);
        setMinWidthPx(dimensionPixelSize4);
        douIMTextView.setClickable(false);
        douIMTextView.setLongClickable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(douIMTextView, new View.OnLongClickListener() { // from class: X.051I
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051I.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051I c051i, View view) {
                boolean z;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051i.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.tex7.IMMsgTextView$initDouIMTextView$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_textd_IMMsgTextView$initDouIMTextView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Object parent = c051i.a.getParent();
                while (true) {
                    if (parent != null) {
                        View view2 = (View) parent;
                        Object tag = view2.getTag(R.id.k_u_res_0x7f0a4ca3);
                        if (!(tag instanceof Boolean)) {
                            tag = null;
                        }
                        if (Intrinsics.areEqual(tag, Boolean.TRUE)) {
                            view2.performLongClick();
                            z = true;
                            break;
                        }
                        parent = view2.getParent();
                    } else {
                        z = false;
                        break;
                    }
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    public final void LJII(final boolean z, final InterfaceC2297211EpA listener) {
        TextSelectHelper textSelectHelper;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> hideSelectionLiveData;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.d == null) {
            this.d = SelectableTextViewModel.Companion.getFromView(this);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.e = (C0MLN) InjectionViewModelKt.LIZIZ(context, "long_click_data_provider");
            Activity activity = ViewUtils.getActivity(this);
            if (activity instanceof FragmentActivity) {
                C579310Mh4.LIZJ().getClass();
                LifecycleOwner lifecycleOwnerLIZLLL = C1736950vBy.LIZLLL(activity);
                SelectableTextViewModel selectableTextViewModel = this.d;
                if (selectableTextViewModel != null && (hideSelectionLiveData = selectableTextViewModel.getHideSelectionLiveData()) != null) {
                    hideSelectionLiveData.observe(lifecycleOwnerLIZLLL, new AObjectS151S0100000_13(this, 73));
                }
                SelectableTextViewModel selectableTextViewModel2 = this.d;
                if (selectableTextViewModel2 != null && (mutableLiveData = selectableTextViewModel2.b) != null) {
                    mutableLiveData.observe(lifecycleOwnerLIZLLL, new C514820K0v(new ALambdaS933S0100000_49(this, 164)));
                }
            }
        }
        SelectableTextViewModel selectableTextViewModel3 = this.d;
        boolean z2 = false;
        if (selectableTextViewModel3 != null && !selectableTextViewModel3.c) {
            selectableTextViewModel3.c = true;
            this.b.setSelectListener(new Selector.OnSelectListener() { // from class: X.1Ep8
                @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.select.Selector.OnSelectListener
                public final void LIZLLL() {
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.select.Selector.OnSelectListener
                public final void onSelectCancel() {
                    SelectableTextViewModel selectableTextViewModel4 = this.d;
                    if (selectableTextViewModel4 != null) {
                        selectableTextViewModel4.hideSelection();
                    }
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.select.Selector.OnSelectListener
                public final void LIZ(CharSequence charSequence) {
                    InterfaceC2297211EpA interfaceC2297211EpA = listener;
                    if (charSequence == null) {
                        charSequence = "";
                    }
                    interfaceC2297211EpA.LIZ(charSequence);
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.select.Selector.OnSelectListener
                public final void LIZJ(int i, int i2, CharSequence charSequence) {
                    listener.LIZIZ(i, i2, charSequence);
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.select.Selector.OnSelectListener
                public final void LIZIZ(int i, int i2, CharSequence charSequence, int i3, int i4) {
                    CharSequence charSequenceSubSequence;
                    int i5 = i2 - i;
                    if (charSequence != null) {
                        if (charSequence.length() != i5) {
                            charSequenceSubSequence = charSequence.subSequence(i, i2);
                        } else {
                            return;
                        }
                    } else {
                        charSequenceSubSequence = null;
                    }
                    String strValueOf = String.valueOf(charSequenceSubSequence);
                    listener.LIZJ(strValueOf);
                    this.LIZJ(i3, i4, strValueOf, z);
                }
            });
            if (this.h) {
                this.b.setPositionLimit(this);
                DouIMTextView douIMTextView = this.b;
                Context context2 = douIMTextView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                douIMTextView.setSelectBackGroundColor(TextSelectableConfig.getSelectedTextBgColor(context2, z));
                Context context3 = douIMTextView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                douIMTextView.setSelectorHandColor(TextSelectableConfig.getCursorHandleColor(context3));
                douIMTextView.setSelectorHandSize(TextSelectableConfig.getCursorHandleSize());
                douIMTextView.setSelectorHandPadding(UnitUtils.dp2px(20.0d));
                douIMTextView.LIZLLL();
                return;
            }
            if (this.f == null) {
                TextSelectHelper.Builder builder = new TextSelectHelper.Builder(this.c);
                builder.setCursorHandleSize(TextSelectableConfig.getCursorHandleSize());
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                builder.setCursorHandleColor(TextSelectableConfig.getCursorHandleColor(context4));
                Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                builder.setSelectedColor(TextSelectableConfig.getSelectedTextBgColor(context5, z));
                TextSelectHelper textSelectHelperApply = builder.apply();
                this.f = textSelectHelperApply;
                if (textSelectHelperApply != null) {
                    textSelectHelperApply.LJIIJJI = this;
                    textSelectHelperApply.setSelectListener(new TextSelectHelper.OnSelectListener() { // from class: X.1Ep6
                        @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper.OnSelectListener
                        public final void onSelectCancel() {
                            SelectableTextViewModel selectableTextViewModel4 = this.d;
                            if (selectableTextViewModel4 != null) {
                                selectableTextViewModel4.hideSelection();
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper.OnSelectListener
                        public final void onTextSelected(TextSelectHelper.SelectedTextInfo selectedTextInfo, int i, int i2) {
                            String str;
                            TextSelectHelper.SelectionInfo selectionInfo;
                            Intrinsics.checkNotNullParameter(selectedTextInfo, "selectedTextInfo");
                            if (selectedTextInfo.LIZ) {
                                InterfaceC2297211EpA interfaceC2297211EpA = listener;
                                CharSequence subSequence = selectedTextInfo.subSequence;
                                Intrinsics.checkNotNullExpressionValue(subSequence, "subSequence");
                                interfaceC2297211EpA.LIZJ(subSequence);
                                IMMsgTextView iMMsgTextView = this;
                                boolean z3 = z;
                                TextSelectHelper textSelectHelper2 = iMMsgTextView.f;
                                if (textSelectHelper2 != null && (selectionInfo = textSelectHelper2.getSelectionInfo()) != null) {
                                    str = selectionInfo.LIZ;
                                } else {
                                    str = null;
                                }
                                iMMsgTextView.LIZJ(i, i2, str, z3);
                                return;
                            }
                            InterfaceC2297211EpA interfaceC2297211EpA2 = listener;
                            CharSequence subSequence2 = selectedTextInfo.subSequence;
                            Intrinsics.checkNotNullExpressionValue(subSequence2, "subSequence");
                            interfaceC2297211EpA2.LIZ(subSequence2);
                        }
                    });
                }
                RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.c;
                TextSelectHelper textSelectHelper2 = this.f;
                if (richTextSpanInterceptNoTextView.d == null) {
                    richTextSpanInterceptNoTextView.d = new C2234771CSa(richTextSpanInterceptNoTextView, textSelectHelper2);
                }
            }
            Lazy lazy = ABOptLongClickSpecialString.LIZIZ;
            if (((C1919370zwC) lazy.getValue()).LIZ() && (textSelectHelper = this.f) != null) {
                CharSequence text = this.c.getText();
                if (text != null && text.length() > ((C1919370zwC) lazy.getValue()).LJ()) {
                    int i = 0;
                    for (int i2 = 0; i2 < text.length(); i2++) {
                        if (text.charAt(i2) == 8207) {
                            i++;
                        }
                    }
                    if (i > ((C1919370zwC) ABOptLongClickSpecialString.LIZIZ.getValue()).LIZLLL()) {
                        int i3 = 0;
                        for (int i4 = 0; i4 < text.length(); i4++) {
                            if (text.charAt(i4) == 8206) {
                                i3++;
                            }
                        }
                        if (i3 > ((C1919370zwC) ABOptLongClickSpecialString.LIZIZ.getValue()).LIZIZ()) {
                            z2 = true;
                        }
                    }
                }
                textSelectHelper.LJIILIIL = !z2;
            }
            CharSequence text2 = this.c.getText();
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            listener.LIZ(text2);
            TextSelectHelper textSelectHelper3 = this.f;
            if (textSelectHelper3 == null) {
                return;
            }
            textSelectHelper3.show();
        }
    }

    public final void LIZLLL(final int i, final Message msg, final String text) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(text, "text");
        this.b.setTextColor(i);
        RichTextSpanInterceptNoTextView richTextSpanInterceptNoTextView = this.c;
        CharSequence text2 = richTextSpanInterceptNoTextView.getText();
        if (text2 instanceof Spannable) {
            Spannable spannable = (Spannable) text2;
            for (final ClickableSpan clickableSpan : (ClickableSpan[]) spannable.getSpans(0, spannable.length(), ClickableSpan.class)) {
                ClickableSpan clickableSpan2 = new ClickableSpan(clickableSpan, i, msg, text) { // from class: X.16bV
                    public final ClickableSpan a;
                    public final int b;
                    public final Message c;
                    public final String d;

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View view) {
                        this.a.onClick(view);
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint textPaint) {
                        boolean z;
                        super.updateDrawState(textPaint);
                        textPaint.setColor(this.b);
                        String str = this.d;
                        boolean z2 = false;
                        if (!C20848916bU.LIZJ(str) && !C20848916bU.LIZLLL(str) && !C20848916bU.LIZIZ(str)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (C1754270vdu.LIZIZ().LLIIZ(this.c.isSelf()).LJIILLIIL && z) {
                            z2 = true;
                        }
                        textPaint.setUnderlineText(z2);
                    }

                    {
                        this.a = clickableSpan;
                        this.b = i;
                        this.c = msg;
                        this.d = text;
                    }
                };
                int spanStart = spannable.getSpanStart(clickableSpan);
                int spanEnd = spannable.getSpanEnd(clickableSpan);
                int spanFlags = spannable.getSpanFlags(clickableSpan);
                spannable.removeSpan(clickableSpan);
                spannable.setSpan(clickableSpan2, spanStart, spanEnd, spanFlags);
            }
            for (TextAppearanceSpan textAppearanceSpan : (TextAppearanceSpan[]) spannable.getSpans(0, spannable.length(), TextAppearanceSpan.class)) {
                int spanStart2 = spannable.getSpanStart(textAppearanceSpan);
                int spanEnd2 = spannable.getSpanEnd(textAppearanceSpan);
                int spanFlags2 = spannable.getSpanFlags(textAppearanceSpan);
                spannable.removeSpan(textAppearanceSpan);
                spannable.setSpan(new TextAppearanceSpan(textAppearanceSpan.getFamily(), textAppearanceSpan.getTextStyle(), textAppearanceSpan.getTextSize(), ColorStateList.valueOf(i), textAppearanceSpan.getLinkTextColor()), spanStart2, spanEnd2, spanFlags2);
            }
            richTextSpanInterceptNoTextView.setText(spannable);
            richTextSpanInterceptNoTextView.setTextColor(i);
            return;
        }
        richTextSpanInterceptNoTextView.setTextColor(i);
    }

    public final void LJ(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
    }

    @Override // android.view.View
    @Deprecated(message = "请使用setTextPadding", replaceWith = @ReplaceWith(expression = "setTextPadding(left,top,right,bottom)", imports = {}))
    public final void setPadding(int i, int i2, int i3, int i4) {
        LJI(i, i2, i3, i4);
    }

    public final void LJI(int i, int i2, int i3, int i4) {
        this.j = i;
        this.l = i2;
        this.k = i3;
        this.f10507m = i4;
        this.b.setPadding(i, i2, i3, i4);
        this.c.setPadding(i, i2, i3, i4);
    }

    public final void LIZJ(int i, int i2, String str, boolean z) {
        if (str != null) {
            if (this.g == null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                this.g = new C1712260uY9(this.e, (SessionInfo) InjectionViewModelKt.LIZIZ(context, "sessionInfo"), this.n, this.o);
            }
            C1712260uY9 c1712260uY9 = this.g;
            if (c1712260uY9 != null) {
                c1712260uY9.LIZIZ(this, str, z, i, i2);
            }
        }
    }
}

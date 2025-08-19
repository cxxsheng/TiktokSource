package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.markdown;

import X.C0MLN;
import X.C0XNL;
import X.C1712260uY9;
import X.C1CRP;
import X.C559630LqQ;
import X.InterfaceC2294701El7;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.DouIMTextView;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.SelectableTextViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class IMMarkDownMsgTextView extends LinearLayout implements InterfaceC2294701El7 {
    public final FrameLayout a;
    public final DouIMTextView b;
    public final C1CRP c;
    public SelectableTextViewModel d;
    public C0MLN e;
    public TextSelectHelper f;
    public C1712260uY9 g;
    public CharSequence h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public float f10504m;
    public boolean n;
    public boolean o;

    public final boolean getForceSystemTextView() {
        return this.o;
    }

    public final C1CRP getRichTextSpanInterceptNoTextView() {
        return this.c;
    }

    public final CharSequence getText() {
        return this.h;
    }

    static {
        DuxUnitExtensionKt.dp2px(6);
    }

    public final int getLineHeight() {
        return (int) this.b.getLineHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        this.c.invalidate();
        super.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    @Override // X.InterfaceC2294701El7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C2294691El6 getPositionLimit() {
        /*
            r5 = this;
            android.content.Context r2 = r5.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarApi> r1 = com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarApi.class
            com.ss.android.ugc.aweme.RipsScene r0 = com.ss.android.ugc.aweme.RipsScene.ChatRoom
            java.lang.Object r0 = com.ss.android.ugc.aweme.rips.RipsDslKt.getRipsService(r2, r1, r0)
            com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarApi r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarApi) r0
            if (r0 == 0) goto L2a
            androidx.lifecycle.LiveData r0 = r0.getActionBarDataStatus()
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            r4 = 0
            if (r0 == 0) goto L2a
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L30
        L2a:
            r0 = 42
            int r4 = com.im.infra.utils.DuxUnitExtensionKt.dp2px(r0)
        L30:
            X.1El6 r3 = new X.1El6
            r0 = 44
            int r2 = com.im.infra.utils.DuxUnitExtensionKt.dp2px(r0)
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            r0.getClass()
            int r0 = X.C853520XTn.LIZJ()
            int r2 = r2 + r0
            android.content.Context r0 = r5.getContext()
            int r1 = com.bytedance.common.utility.UIUtils.getScreenHeight(r0)
            r0 = 95
            int r0 = com.im.infra.utils.DuxUnitExtensionKt.dp2px(r0)
            int r1 = r1 - r0
            int r1 = r1 + r4
            r3.<init>(r2, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.markdown.IMMarkDownMsgTextView.getPositionLimit():X.1El6");
    }

    public final void setForceSystemTextView(boolean z) {
        this.o = z;
    }

    public final void setTextBackgroundColor(int i) {
        setBackgroundColor(i);
    }

    public final void setTextBackgroundResource(int i) {
        setBackgroundResource(i);
    }

    public final void setLineSpacingMulti(float f) {
        this.c.setLineSpacing(this.f10504m, f);
    }

    public final void setLineSpacing(float f) {
        this.f10504m = f;
        this.b.setLineSpacing(f);
        this.c.setLineSpacing(f, 1.0f);
    }

    public final void setMinWidthPx(int i) {
        this.b.setMinWidth(i);
        this.c.setMinWidth(i);
    }

    public final void setTextBackgroundDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        setBackground(drawable);
    }

    public final void setTextBottomPadding(int i) {
        this.l = i;
        IMViewExtKt.LJ(this.b, i);
        IMViewExtKt.LJ(this.c, i);
    }

    public final void setTextColor(int i) {
        DouIMTextView douIMTextView = this.b;
        if (douIMTextView != null) {
            douIMTextView.setTextColor(i);
        }
        C1CRP c1crp = this.c;
        if (c1crp != null) {
            c1crp.setTextColor(i);
        }
    }

    public final void setTextLeftPadding(int i) {
        this.i = i;
        IMViewExtKt.LJFF(this.b, i);
        IMViewExtKt.LJFF(this.c, i);
    }

    public final void setTextRightPadding(int i) {
        this.j = i;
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
        this.k = i;
        IMViewExtKt.LJII(this.b, i);
        IMViewExtKt.LJII(this.c, i);
    }

    public final void setMaxWidth(float f) {
        DouIMTextView douIMTextView = this.b;
        if (douIMTextView != null) {
            douIMTextView.setMaxWidth((int) (f + 0.5f));
        }
        C1CRP c1crp = this.c;
        if (c1crp != null) {
            c1crp.setMaxWidth((int) (f + 0.5f));
        }
    }

    public final void setMaxWidthPx(int i) {
        int i2 = (i - this.i) - this.j;
        this.b.setMaxWidth(i2);
        this.c.setMaxWidth(i2);
    }

    public final void setMinWidth(float f) {
        DouIMTextView douIMTextView = this.b;
        if (douIMTextView != null) {
            douIMTextView.setMinWidth((int) (f + 0.5f));
        }
        C1CRP c1crp = this.c;
        if (c1crp != null) {
            c1crp.setMinWidth((int) (f + 0.5f));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.mar4.IMMarkDownMsgTextView", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_ai_markdown_IMMarkDownMsgTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.h = "";
        }
        this.h = charSequence;
        DouIMTextView.LIZIZ(String.valueOf(charSequence));
        this.b.setVisibility(8);
        this.c.setVisibility(0);
        this.c.setText(charSequence);
        this.c.requestLayout();
    }

    public final void setForceSingleLine(boolean z) {
        if (!this.n) {
            this.n = true;
            Object parent = this.c.getParent();
            while (parent != null && (parent instanceof View)) {
                View view = (View) parent;
                Object tag = view.getTag(R.id.k_u_res_0x7f0a4ca3);
                if (!(tag instanceof Boolean)) {
                    tag = null;
                }
                if (Intrinsics.areEqual(tag, Boolean.TRUE)) {
                    this.c.setContentArea(view);
                    break;
                }
                parent = view.getParent();
            }
            C559630LqQ.LJFF("contentArea is required", false, false, false, 14);
        }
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
        setText(this.h);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMMarkDownMsgTextView(Context context, AttributeSet attrs) {
        super(context, attrs, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        DouIMTextView douIMTextView = new DouIMTextView(context);
        this.b = douIMTextView;
        C1CRP c1crp = new C1CRP(context, attrs);
        this.c = c1crp;
        setOrientation(1);
        frameLayout.addView(douIMTextView, new ViewGroup.LayoutParams(-2, -2));
        frameLayout.addView(c1crp, new ViewGroup.LayoutParams(-2, -2));
        addView(frameLayout, new ViewGroup.LayoutParams(-2, -2));
        c1crp.setPadding(0, 0, 0, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, new int[]{R.attr.__res_0x7f0406bb, R.attr.__res_0x7f0406bc, R.attr.__res_0x7f0406bd, R.attr.__res_0x7f0406be, R.attr.__res_0x7f0406bf, R.attr.__res_0x7f0406c0, R.attr.__res_0x7f0406c1, R.attr.__res_0x7f0406c2, R.attr.__res_0x7f0406c4, R.attr.__res_0x7f0406c5, R.attr.__res_0x7f0406c6});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        CharSequence string = typedArrayObtainStyledAttributes.getString(0);
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 20);
        float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 6);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1);
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        int color = typedArrayObtainStyledAttributes.getColor(1, ViewCompat.MEASURED_STATE_MASK);
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0);
        this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        setText(string);
        if (dimensionPixelSize5 != 0) {
            LIZIZ(dimensionPixelSize5, dimensionPixelSize5, dimensionPixelSize5, dimensionPixelSize5);
        } else {
            LIZIZ(this.i, this.k, this.j, this.l);
        }
        setLineSpacing(dimensionPixelSize2);
        setTextSizePx(dimensionPixelSize);
        setTextColor(color);
        setMaxWidthPx(dimensionPixelSize3);
        setMinWidthPx(dimensionPixelSize4);
        douIMTextView.setClickable(false);
        douIMTextView.setLongClickable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(douIMTextView, new View.OnLongClickListener() { // from class: X.051H
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051H.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051H c051h, View view) {
                boolean z;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051h.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.mar4.IMMarkDownMsgTextView$initDouIMTextView$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_ai_markdown_IMMarkDownMsgTextView$initDouIMTextView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Object parent = c051h.a.getParent();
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

    @Override // android.view.View
    @Deprecated(message = "请使用setTextPadding", replaceWith = @ReplaceWith(expression = "setTextPadding(left,top,right,bottom)", imports = {}))
    public final void setPadding(int i, int i2, int i3, int i4) {
        LIZIZ(i, i2, i3, i4);
    }

    public final void LIZIZ(int i, int i2, int i3, int i4) {
        this.i = i;
        this.k = i2;
        this.j = i3;
        this.l = i4;
        this.b.setPadding(i, i2, i3, i4);
        this.c.setPadding(i, i2, i3, i4);
    }

    public final void LIZ(int i, int i2, String str, boolean z) {
        if (str != null) {
            if (this.g == null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                this.g = new C1712260uY9(this.e, (SessionInfo) InjectionViewModelKt.LIZIZ(context, "sessionInfo"), null, null);
            }
            C1712260uY9 c1712260uY9 = this.g;
            if (c1712260uY9 != null) {
                c1712260uY9.LIZIZ(this, str, z, i, i2);
            }
        }
    }
}

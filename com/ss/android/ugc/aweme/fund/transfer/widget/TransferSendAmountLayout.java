package com.ss.android.ugc.aweme.fund.transfer.widget;

import X.C1402705Ug;
import X.C1AXP;
import X.C1AXR;
import X.C1AXS;
import X.C829940WaL;
import X.InterfaceC1390905Ps;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferSendParams;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferSendViewModel;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class TransferSendAmountLayout {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final View LIZ;
    public final C1AXS LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public C1AXR LJIIIIZZ;

    public final DmtEditText LIZ() {
        return (DmtEditText) this.LIZJ.getValue();
    }

    public final double LIZIZ() {
        try {
            String strValueOf = String.valueOf(LIZ().getText());
            if (strValueOf.length() != 0) {
                return Double.parseDouble(strValueOf);
            }
            return 0.0d;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.w.tra68", "gamuni10yua", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return 0.0d;
        }
    }

    public final void LIZJ(String str) {
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            ((TextView) this.LJI.getValue()).setText(str);
            ((View) this.LJI.getValue()).setVisibility(0);
            View view = (View) this.LJFF.getValue();
            Context context = this.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.setBackgroundColor(C829940WaL.LIZ(context, R.color.__res_0x7f060ebc));
            TransferSendParams params = ((TransferSendViewModel) this.LJII.getValue()).c;
            Intrinsics.checkNotNull(params);
            Intrinsics.checkNotNullParameter(params, "params");
            C1AXP.LJFF("wallet_im_transfer_accounts_input_warn", params);
            return;
        }
        ((View) this.LJI.getValue()).setVisibility(8);
        View view2 = (View) this.LJFF.getValue();
        Context context2 = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        view2.setBackgroundColor(C829940WaL.LIZ(context2, R.color.__res_0x7f060f2f));
    }

    public TransferSendAmountLayout(View rootView, C1AXS keyboardHelper) {
        StaticLayout staticLayout;
        RelativeLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(keyboardHelper, "keyboardHelper");
        this.LIZ = rootView;
        this.LIZIZ = keyboardHelper;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 742));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 743));
        this.LIZLLL = lazy;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 744));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 745));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 746));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 747));
        InterfaceC1390905Ps interfaceC1390905Ps = new InterfaceC1390905Ps() { // from class: X.05hs
            @Override // X.InterfaceC1390905Ps
            public final void onDelete() {
                DmtEditText dmtEditTextLIZ = this.LIZ.LIZ();
                if (dmtEditTextLIZ != null) {
                    int selectionStart = dmtEditTextLIZ.getSelectionStart();
                    int selectionEnd = dmtEditTextLIZ.getSelectionEnd();
                    if (selectionStart >= 0) {
                        if (selectionStart < selectionEnd) {
                            Editable text = dmtEditTextLIZ.getText();
                            if (text != null) {
                                text.delete(selectionStart, selectionEnd);
                                return;
                            }
                            return;
                        }
                        Editable text2 = dmtEditTextLIZ.getText();
                        if (text2 == null) {
                            return;
                        }
                        text2.delete(RangesKt___RangesKt.coerceAtLeast(0, selectionStart - 1), selectionStart);
                    }
                }
            }

            @Override // X.InterfaceC1390905Ps
            public final void onInput(String text) {
                Editable text2;
                Intrinsics.checkNotNullParameter(text, "text");
                DmtEditText dmtEditTextLIZ = this.LIZ.LIZ();
                if (dmtEditTextLIZ != null && dmtEditTextLIZ.getSelectionStart() <= dmtEditTextLIZ.getSelectionEnd() && (text2 = dmtEditTextLIZ.getText()) != null) {
                    text2.replace(dmtEditTextLIZ.getSelectionStart(), dmtEditTextLIZ.getSelectionEnd(), text);
                }
            }
        };
        keyboardHelper.getClass();
        TalkbackKeyboardView talkbackKeyboardView = keyboardHelper.LIZIZ;
        if (talkbackKeyboardView != null) {
            talkbackKeyboardView.setKeyBoardListener(interfaceC1390905Ps);
        }
        for (TextView textView : CollectionsKt__CollectionsKt.listOf(LIZ(), lazy.getValue())) {
            RedPacketUtils.LIZ.getClass();
            textView.setTypeface(RedPacketUtils.LIZJ, 0);
        }
        ((TextView) this.LIZLLL.getValue()).getPaint().setFakeBoldText(true);
        ((View) this.LJI.getValue()).setVisibility(8);
        final DmtEditText dmtEditTextLIZ = LIZ();
        int screenWidth = UIUtils.getScreenWidth(dmtEditTextLIZ.getRootView().getContext()) - ((int) UIUtils.dip2Px(dmtEditTextLIZ.getRootView().getContext(), 114.0f));
        if ((!StringsKt__StringsKt.isBlank("0")) && screenWidth > 0 && 1 != 0) {
            SpannableString spannableString = new SpannableString("0");
            Intrinsics.checkNotNull(dmtEditTextLIZ);
            TextPaint paint = dmtEditTextLIZ.getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            if (Build.VERSION.SDK_INT > 23) {
                StaticLayout.Builder ellipsizedWidth = StaticLayout.Builder.obtain(spannableString, 0, spannableString.length(), paint, screenWidth).setAlignment(Layout.Alignment.ALIGN_CENTER).setTextDirection(TextDirectionHeuristics.FIRSTSTRONG_LTR).setLineSpacing(0.0f, 0.0f).setIncludePad(false).setMaxLines(1).setEllipsize(TextUtils.TruncateAt.END).setEllipsizedWidth(screenWidth);
                Intrinsics.checkNotNullExpressionValue(ellipsizedWidth, "setEllipsizedWidth(...)");
                staticLayout = ellipsizedWidth.build();
                Intrinsics.checkNotNull(staticLayout);
            } else {
                staticLayout = new StaticLayout(spannableString, paint, screenWidth, Layout.Alignment.ALIGN_CENTER, 0.0f, 0.0f, false);
            }
            int height = staticLayout.getHeight();
            if (height > 0) {
                ViewGroup.LayoutParams layoutParams2 = dmtEditTextLIZ.getLayoutParams();
                if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.height = height;
                }
            }
        }
        dmtEditTextLIZ.addTextChangedListener(new SimpleTextWatcher() { // from class: X.1AXT
            @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
                ImageView imageView = (ImageView) this.a.LJ.getValue();
                int i4 = 0;
                if (s.length() == 0) {
                    i4 = 8;
                }
                imageView.setVisibility(i4);
                this.a.LIZJ("");
            }
        });
        LIZ().setFilters(new C1402705Ug[]{new InputFilter() { // from class: X.05Ug
            /* JADX WARN: Removed duplicated region for block: B:29:0x0045  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x004d  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x0074  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x00b5 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:63:0x00bb A[RETURN] */
            @Override // android.text.InputFilter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.CharSequence filter(java.lang.CharSequence r17, int r18, int r19, android.text.Spanned r20, int r21, int r22) {
                /*
                    r16 = this;
                    r4 = 1
                    r12 = 0
                    r3 = r17
                    if (r3 == 0) goto L12
                    int r0 = r3.length()
                    if (r0 == 0) goto L12
                    r0 = 0
                Ld:
                    java.lang.String r9 = ""
                    if (r0 == 0) goto L14
                    return r9
                L12:
                    r0 = 1
                    goto Ld
                L14:
                    r2 = 2
                    java.lang.String r8 = "."
                    r7 = 0
                    r5 = r21
                    r6 = r20
                    if (r5 != 0) goto L34
                    boolean r0 = kotlin.text.StringsKt.startsWith$default(r3, r8, r12, r2, r7)
                    if (r0 == 0) goto L2d
                    boolean r0 = android.text.TextUtils.isEmpty(r6)
                    if (r0 == 0) goto L2d
                    java.lang.String r0 = "0."
                    return r0
                L2d:
                    boolean r0 = kotlin.text.StringsKt.startsWith$default(r3, r8, r12, r2, r7)
                    if (r0 == 0) goto L34
                    return r9
                L34:
                    if (r6 == 0) goto L4d
                    boolean r0 = kotlin.text.StringsKt.contains$default(r6, r8, r12, r2, r7)
                    if (r0 != r4) goto L45
                    boolean r0 = kotlin.text.StringsKt.contains$default(r3, r8, r12, r2, r7)
                    if (r0 == 0) goto L43
                    return r9
                L43:
                    if (r6 == 0) goto L4d
                L45:
                    int r0 = r6.length()
                    if (r0 == 0) goto L4d
                    r0 = 0
                    goto L4e
                L4d:
                    r0 = 1
                L4e:
                    java.lang.String r1 = "0"
                    if (r0 != 0) goto L61
                    boolean r0 = kotlin.text.StringsKt.startsWith$default(r6, r8, r12, r2, r7)
                    if (r0 != 0) goto L61
                    if (r5 != 0) goto L61
                    boolean r0 = kotlin.text.StringsKt.startsWith$default(r3, r1, r12, r2, r7)
                    if (r0 == 0) goto L61
                    return r9
                L61:
                    if (r6 == 0) goto L98
                    boolean r0 = kotlin.text.StringsKt.startsWith$default(r6, r1, r12, r2, r7)
                    if (r0 != r4) goto L74
                    if (r5 != r4) goto L72
                    boolean r0 = kotlin.text.StringsKt.startsWith$default(r3, r8, r12, r2, r7)
                    if (r0 != 0) goto L72
                    return r9
                L72:
                    if (r6 == 0) goto L98
                L74:
                    int r0 = r6.length()
                    if (r0 == 0) goto L98
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.CharSequence r0 = r6.subSequence(r12, r5)
                    r1.append(r0)
                    r1.append(r3)
                    int r0 = r6.length()
                    java.lang.CharSequence r0 = r6.subSequence(r5, r0)
                    r1.append(r0)
                    java.lang.String r10 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    goto L99
                L98:
                    r10 = r3
                L99:
                    java.lang.String r11 = "."
                    r14 = 6
                    r15 = 0
                    r13 = r12
                    int r1 = kotlin.text.StringsKt.indexOf$default(r10, r11, r12, r13, r14, r15)
                    if (r1 <= 0) goto Lad
                    int r0 = r10.length()
                    int r0 = r0 - r1
                    int r0 = r0 - r4
                    if (r0 <= r2) goto Lb6
                    return r9
                Lad:
                    if (r1 >= 0) goto Lb6
                Laf:
                    int r0 = r10.length()
                    if (r0 <= r14) goto Lbb
                    return r9
                Lb6:
                    java.lang.CharSequence r10 = r10.subSequence(r12, r1)
                    goto Laf
                Lbb:
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1402705Ug.filter(java.lang.CharSequence, int, int, android.text.Spanned, int, int):java.lang.CharSequence");
            }
        }});
        dmtEditTextLIZ.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.1AXO
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
                InputMethodManager inputMethodManager;
                int i = 8;
                if (z) {
                    ImageView imageView = (ImageView) this.a.LJ.getValue();
                    Editable text = this.a.LIZ().getText();
                    if (text != null && text.length() != 0) {
                        i = 0;
                    }
                    imageView.setVisibility(i);
                    C1AXS c1axs = this.a.LIZIZ;
                    Context context = dmtEditTextLIZ.getRootView().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    DmtEditText dmtEditTextLIZ2 = this.a.LIZ();
                    Intrinsics.checkNotNullExpressionValue(dmtEditTextLIZ2, "access$getAmountEditText(...)");
                    c1axs.getClass();
                    if (c1axs.LIZ) {
                        c1axs.LIZIZ(context, dmtEditTextLIZ2);
                    } else {
                        C1AXS.LIZ(context, c1axs.LIZIZ);
                        try {
                            Object systemService = context.getSystemService("input_method");
                            if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                                inputMethodManager.showSoftInput(dmtEditTextLIZ2, 0);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.ut.tal", "ssyskey", "java/lang/Exception", ProfileManager.VERSION);
                            C559630LqQ.LJI(e, false, false, 14);
                        }
                    }
                } else {
                    TransferSendParams params = ((TransferSendViewModel) this.a.LJII.getValue()).c;
                    Intrinsics.checkNotNull(params);
                    Intrinsics.checkNotNullParameter(params, "params");
                    C1AXP.LJFF("wallet_im_transfer_accounts_input", params);
                    ((ImageView) this.a.LJ.getValue()).setVisibility(8);
                    C1AXS.LIZ(dmtEditTextLIZ.getRootView().getContext(), this.a.LIZIZ.LIZIZ);
                }
                C1AXR c1axr = this.a.LJIIIIZZ;
                if (c1axr != null) {
                    c1axr.LIZ(z);
                }
            }
        });
        TextPaint paint2 = dmtEditTextLIZ.getPaint();
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        paint2.setStrokeWidth(0.5f);
        ((ImageView) this.LJ.getValue()).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.LJ.getValue(), new ACListenerS40S0100000_2(this, 2278));
    }
}

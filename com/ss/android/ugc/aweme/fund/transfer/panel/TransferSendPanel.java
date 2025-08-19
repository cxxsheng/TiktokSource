package com.ss.android.ugc.aweme.fund.transfer.panel;

import X.C0FF8;
import X.C0X1W;
import X.C1298250jmO;
import X.C1309404xd;
import X.C1AX8;
import X.C1AXK;
import X.C1AXN;
import X.C1AXP;
import X.C1AXQ;
import X.C1AXR;
import X.C1AXS;
import X.C1AZ7;
import X.C2196908cO;
import X.C23435090c;
import X.C558860LpB;
import X.InterfaceC1391005Pt;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS57S0200000_46;
import Y.ATListenerS650S0100000_46;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.fund.transfer.TransferSendActivity;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferSendParams;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferSendResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.VerifyType;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferSendPanel;
import com.ss.android.ugc.aweme.fund.transfer.utils.TransferPaymentUtils;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferSendViewModel;
import com.ss.android.ugc.aweme.fund.transfer.widget.TalkbackKeyboardView;
import com.ss.android.ugc.aweme.fund.transfer.widget.TransferSendAmountLayout;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS90S2100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class TransferSendPanel implements C1AZ7 {
    public final TransferSendActivity LIZ;
    public final ViewGroup LIZIZ;
    public final int LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public final C1AXK LJIL;
    public final Function1<View, Unit> LJJ;

    @Override // X.C1AZ7
    public final void LJ() {
        LJIIL().cl1().setValue(Boolean.FALSE);
    }

    public final TransferSendAmountLayout LJII() {
        return (TransferSendAmountLayout) this.LJIJJLI.getValue();
    }

    public final DmtEditText LJIIIZ() {
        return (DmtEditText) this.LJIIJJI.getValue();
    }

    public final DuxImageView LJIIJ() {
        return (DuxImageView) this.LJIILIIL.getValue();
    }

    public final DuxTextView LJIIJJI() {
        return (DuxTextView) this.LJIIL.getValue();
    }

    public final TransferSendViewModel LJIIL() {
        return (TransferSendViewModel) this.LIZLLL.getValue();
    }

    @Override // X.C1AZ7
    public final void LIZJ() {
        LJIIL().cl1().setValue(Boolean.FALSE);
        TransferPaymentUtils.LIZJ();
    }

    public final String LJIIIIZZ() {
        String strValueOf = String.valueOf(LJIIIZ().getText());
        if (strValueOf.length() == 0) {
            return C23435090c.LIZJ(R.string.__res_0x7f114c11);
        }
        return strValueOf;
    }

    @Override // X.C1AZ7
    public final void LIZ() {
        LJIIL().cl1().setValue(Boolean.FALSE);
        TransferPaymentUtils.LIZJ();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TransferSendPanel_onTransferPaymentSuccess");
        transmitHandler.postDelayed(new Runnable() { // from class: X.1AVA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String transferOrderNo;
                TransferSendViewModel transferSendViewModelLJIIL = this.a.LJIIL();
                TransferSendResponse value = this.a.LJIIL().dl1().getValue();
                if (value != null) {
                    transferOrderNo = value.getTransferOrderNo();
                } else {
                    transferOrderNo = null;
                }
                transferSendViewModelLJIIL.al1(transferOrderNo);
            }
        }, 400L);
    }

    @Override // X.C1AZ7
    public final void LIZIZ() {
        String transferOrderNo;
        LJIIL().cl1().setValue(Boolean.FALSE);
        TransferPaymentUtils.LIZJ();
        TransferSendViewModel transferSendViewModelLJIIL = LJIIL();
        TransferSendResponse value = LJIIL().dl1().getValue();
        if (value != null) {
            transferOrderNo = value.getTransferOrderNo();
        } else {
            transferOrderNo = null;
        }
        transferSendViewModelLJIIL.al1(transferOrderNo);
    }

    public final <T extends View> T LJI(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    @Override // X.C1AZ7
    public final void LIZLLL(String str) {
        LJIIL().cl1().setValue(Boolean.FALSE);
        TransferPaymentUtils.LIZJ();
        if (StringExtKt.isNotNullOrEmpty(str)) {
            TransferSendActivity transferSendActivity = this.LIZ;
            Intrinsics.checkNotNull(str);
            C1298250jmO.LIZ(transferSendActivity, str);
        }
    }

    public final void LJFF(String str) {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = str;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "RedPacketDetailHeaderViewHolder-enterPersonDetail";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS170S1100000_46(this, str, 21));
    }

    public final void LJIILLIIL(boolean z) {
        String strLIZLLL;
        C1AX8 c1ax8LJJLJ;
        TransferSendParams transferSendParams = LJIIL().c;
        Intrinsics.checkNotNull(transferSendParams);
        C1AXP.LJIIL("transfer", transferSendParams);
        this.LIZIZ.requestFocus();
        double dLIZIZ = LJII().LIZIZ();
        if (dLIZIZ <= 0.0d) {
            DuxToast.showText(this.LIZ, R.string.__res_0x7f114c0c);
            return;
        }
        TransferSendResponse value = LJIIL().dl1().getValue();
        if (value != null && (c1ax8LJJLJ = value.LJJLJ()) != null) {
            strLIZLLL = c1ax8LJJLJ.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        if (Intrinsics.areEqual(strLIZLLL, VerifyType.NewRisk.getValue())) {
            if (this.LJIJI) {
                LJIIL().fl1(MathKt__MathJVMKt.roundToLong(dLIZIZ * 100), LJIIIIZZ(), z);
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
            QmiHandler.setName2(transmitHandler, "TransferSendPanel_transferSendConfirm");
            transmitHandler.postDelayed(new Runnable() { // from class: X.1AVB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIJI = true;
                }
            }, 500L);
            return;
        }
        LJIIL().fl1(MathKt__MathJVMKt.roundToLong(dLIZIZ * 100), LJIIIIZZ(), z);
    }

    public final void LJIILIIL(TransferSendParams params) {
        int i;
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        String nickname;
        RelativeLayout.LayoutParams layoutParams3;
        Intrinsics.checkNotNullParameter(params, "params");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d1b68, this.LIZIZ, true);
        TransferSendViewModel transferSendViewModelLJIIL = LJIIL();
        transferSendViewModelLJIIL.getClass();
        int i2 = 0;
        transferSendViewModelLJIIL.a = false;
        transferSendViewModelLJIIL.c = params;
        transferSendViewModelLJIIL.dl1().observe(this.LIZ, new C1309404xd(new ALambdaS930S0100000_46(this, 466)));
        ((LiveData) transferSendViewModelLJIIL.i.getValue()).observe(this.LIZ, new C1309404xd(new ALambdaS930S0100000_46(this, 467)));
        transferSendViewModelLJIIL.cl1().observe(this.LIZ, new C1309404xd(new ALambdaS930S0100000_46(this, 468)));
        transferSendViewModelLJIIL.bl1().observe(this.LIZ, new C1309404xd(new ALambdaS930S0100000_46(this, 469)));
        ViewGroup.LayoutParams layoutParams4 = ((View) this.LJII.getValue()).getLayoutParams();
        if ((layoutParams4 instanceof RelativeLayout.LayoutParams) && (layoutParams3 = (RelativeLayout.LayoutParams) layoutParams4) != null) {
            TransferSendActivity context = this.LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            layoutParams3.height = (UIUtils.getScreenWidth(context) * 182) / 375;
        }
        C2196908cO.LIZ(this.LIZ, new ALambdaS930S0100000_46(this, 463));
        ((TextView) this.LJIIIZ.getValue()).setText(params.getNickname());
        ImFrescoHelper.LIZIZ((SimpleDraweeView) this.LJI.getValue(), params.getAvatar(), "TransferSendPanel");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.LIZIZ, new ATListenerS650S0100000_46(this, 8));
        TransferSendAmountLayout transferSendAmountLayoutLJII = LJII();
        C1AXK textWatcher = this.LJIL;
        transferSendAmountLayoutLJII.getClass();
        Intrinsics.checkNotNullParameter(textWatcher, "textWatcher");
        transferSendAmountLayoutLJII.LIZ().addTextChangedListener(textWatcher);
        TransferSendAmountLayout transferSendAmountLayoutLJII2 = LJII();
        C1AXR c1axr = new C1AXR() { // from class: X.1AXM
            @Override // X.C1AXR
            public final void LIZ(boolean z) {
                if (z) {
                    ((View) this.LIZ.LJIILL.getValue()).setImportantForAccessibility(2);
                } else {
                    ((View) this.LIZ.LJIILL.getValue()).setImportantForAccessibility(1);
                }
            }
        };
        transferSendAmountLayoutLJII2.getClass();
        transferSendAmountLayoutLJII2.LJIIIIZZ = c1axr;
        ViewGroup.LayoutParams layoutParams5 = ((View) this.LJ.getValue()).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams5).setMargins(0, UIUtils.getStatusBarHeight(this.LIZ), 0, 0);
        DuxButton duxButton = (DuxButton) this.LJIILL.getValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS16S0200000_2(duxButton, this, 596));
        duxButton.setEnabled(false);
        DuxImageView duxImageView = (DuxImageView) this.LJFF.getValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS57S0200000_46(duxImageView, this, 12));
        AvatarImageView avatarImageView = (AvatarImageView) this.LJI.getValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView, new ACListenerS16S0200000_2(avatarImageView, this.LJJ, 595));
        C1AXS c1axs = (C1AXS) this.LJIJJ.getValue();
        InterfaceC1391005Pt interfaceC1391005Pt = new InterfaceC1391005Pt() { // from class: X.1AXL
            @Override // X.InterfaceC1391005Pt
            public final void onDone() {
                if (!C1373505Ja.LIZIZ((View) this.LIZ.LJIILJJIL.getValue(), 500L)) {
                    this.LIZ.LJIILLIIL(false);
                }
            }
        };
        c1axs.getClass();
        TalkbackKeyboardView talkbackKeyboardView = c1axs.LIZIZ;
        if (talkbackKeyboardView != null) {
            talkbackKeyboardView.setDoneListener(interfaceC1391005Pt);
        }
        View view = (View) this.LJIIJ.getValue();
        if (!StringsKt__StringsKt.isBlank(params.getMaskName())) {
            String strLIZLLL = C23435090c.LIZLLL(R.string.__res_0x7f114c0b, params.getMaskName());
            TextView textView = (TextView) this.LJIIIZ.getValue();
            TextView textView2 = (TextView) this.LJIIJ.getValue();
            TransferSendParams transferSendParams = LJIIL().c;
            if (transferSendParams != null && (nickname = transferSendParams.getNickname()) != null && nickname.length() != 0) {
                int screenWidth = UIUtils.getScreenWidth(this.LIZ) - ((int) UIUtils.dip2Px(this.LIZ, 2 * 32.0f));
                float fMeasureText = textView.getPaint().measureText(nickname);
                float fMeasureText2 = textView.getPaint().measureText(strLIZLLL);
                float f = screenWidth;
                if ((f - fMeasureText) - fMeasureText2 < 0.0f) {
                    textView.setWidth((int) (f - fMeasureText2));
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                }
                textView.setText(nickname);
                textView2.setText(strLIZLLL);
            }
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        View view2 = (View) this.LJIILLIIL.getValue();
        if (!StringsKt__StringsKt.isBlank(params.getRiskHint())) {
            ((TextView) this.LJIIZILJ.getValue()).setText(params.getRiskHint());
            ViewGroup.LayoutParams layoutParams6 = ((View) this.LJIIIIZZ.getValue()).getLayoutParams();
            if ((layoutParams6 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams6) != null) {
                layoutParams2.addRule(3, ((View) this.LJIILLIIL.getValue()).getId());
                layoutParams2.setMargins((int) UIUtils.dip2Px(this.LIZ, 16.0f), (int) UIUtils.dip2Px(this.LIZ, 8.0f), (int) UIUtils.dip2Px(this.LIZ, 16.0f), 0);
            }
            C1AXP.LJFF("wallet_im_transfer_risk_note_show", params);
        } else {
            ViewGroup.LayoutParams layoutParams7 = ((View) this.LJIIIIZZ.getValue()).getLayoutParams();
            if ((layoutParams7 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams7) != null) {
                layoutParams.addRule(3, ((View) this.LJ.getValue()).getId());
                layoutParams.setMargins((int) UIUtils.dip2Px(this.LIZ, 16.0f), (int) UIUtils.dip2Px(this.LIZ, 16.0f), (int) UIUtils.dip2Px(this.LIZ, 16.0f), 0);
            }
            i2 = 8;
        }
        view2.setVisibility(i2);
        TimonTransmit.android_view_View_postDelayed(this.LIZIZ, new Runnable() { // from class: X.1AXH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
                TransferSendActivity transferSendActivity = this.a.LIZ;
                if (transferSendActivity != null && !transferSendActivity.isDestroyed() && !this.a.LIZ.isFinishing()) {
                    TransferSendAmountLayout transferSendAmountLayoutLJII3 = this.a.LJII();
                    transferSendAmountLayoutLJII3.LIZ().requestFocus();
                    C1AXS c1axs2 = transferSendAmountLayoutLJII3.LIZIZ;
                    Context context2 = transferSendAmountLayoutLJII3.LIZ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    DmtEditText dmtEditTextLIZ = transferSendAmountLayoutLJII3.LIZ();
                    Intrinsics.checkNotNullExpressionValue(dmtEditTextLIZ, "<get-amountEditText>(...)");
                    c1axs2.LIZIZ(context2, dmtEditTextLIZ);
                }
            }
        }, 300L);
        DmtEditText dmtEditTextLJIIIZ = LJIIIZ();
        dmtEditTextLJIIIZ.addTextChangedListener(new C1AXQ() { // from class: X.1AXG
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                Intrinsics.checkNotNullParameter(s, "s");
                TransferSendPanel transferSendPanel = this.a;
                int length = s.length();
                boolean z = true;
                if (1 > length || length >= transferSendPanel.LIZJ) {
                    z = false;
                }
                if (z) {
                    DuxTextView duxTextViewLJIIJJI = transferSendPanel.LJIIJJI();
                    if (duxTextViewLJIIJJI != null) {
                        duxTextViewLJIIJJI.setText(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(C23435090c.LIZJ(R.string.__res_0x7f1147dd), "{1}", String.valueOf(s.length()), false, 4, (Object) null), "{2}", String.valueOf(transferSendPanel.LIZJ), false, 4, (Object) null));
                        duxTextViewLJIIJJI.setVisibility(0);
                        duxTextViewLJIIJJI.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(transferSendPanel.LIZ, R.color.__res_0x7f060f3c));
                        return;
                    }
                } else if (length == transferSendPanel.LIZJ) {
                    DuxTextView duxTextViewLJIIJJI2 = transferSendPanel.LJIIJJI();
                    if (duxTextViewLJIIJJI2 != null) {
                        duxTextViewLJIIJJI2.setText(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(C23435090c.LIZJ(R.string.__res_0x7f1147dd), "{1}", String.valueOf(transferSendPanel.LIZJ), false, 4, (Object) null), "{2}", String.valueOf(transferSendPanel.LIZJ), false, 4, (Object) null));
                        duxTextViewLJIIJJI2.setVisibility(0);
                        duxTextViewLJIIJJI2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(transferSendPanel.LIZ, R.color.__res_0x7f060ebc));
                        return;
                    }
                } else {
                    transferSendPanel.LJIIJJI().setVisibility(8);
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                this.a.LJIIJJI().setVisibility(8);
            }

            @Override // X.C1AXQ, android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i3, int i4, int i5) {
                Intrinsics.checkNotNullParameter(s, "s");
                if (s.length() > 0) {
                    this.a.LJIIJ().setVisibility(0);
                    this.a.LJIIJJI().setVisibility(0);
                } else {
                    this.a.LJIIJ().setVisibility(8);
                    this.a.LJIIJJI().setVisibility(8);
                }
            }
        });
        dmtEditTextLJIIIZ.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.1AXI
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view3, boolean z) {
                Editable text;
                if (z && (text = this.a.LJIIIZ().getText()) != null && text.length() > 0) {
                    this.a.LJIIJ().setVisibility(0);
                    this.a.LJIIJJI().setVisibility(0);
                } else {
                    this.a.LJIIJ().setVisibility(8);
                    this.a.LJIIJJI().setVisibility(8);
                }
            }
        });
        DuxImageView duxImageViewLJIIJ = LJIIJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageViewLJIIJ, new ACListenerS16S0200000_2(duxImageViewLJIIJ, this, 597));
        LJIIJJI().setVisibility(8);
        LJIIJ().setVisibility(8);
        C1AXP.LJFF("wallet_im_transfer_accounts_page_show", params);
    }

    public final void LJIILL(String str, C1AXN c1axn) throws Resources.NotFoundException {
        if (StringExtKt.isNotNullOrEmpty(str) && c1axn != null) {
            String strLIZ = c1axn.LIZ();
            if (strLIZ == null || strLIZ.length() == 0) {
                strLIZ = C23435090c.LIZJ(R.string.__res_0x7f114c26);
            }
            String strLIZIZ = c1axn.LIZIZ();
            if (strLIZIZ == null || strLIZIZ.length() == 0) {
                strLIZIZ = C23435090c.LIZJ(R.string.__res_0x7f114c28);
            }
            if (Intrinsics.areEqual(c1axn.LIZJ(), ProfileManager.VERSION)) {
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this.LIZ);
                duxAlertDialogBuilder.title(str);
                duxAlertDialogBuilder.negativeButton(strLIZ, new ALambdaS90S2100000_46(str, strLIZ, this, 0));
                duxAlertDialogBuilder.positiveButton(strLIZIZ, new ALambdaS90S2100000_46(str, strLIZIZ, this, 1));
                C0X1W.LIZJ(duxAlertDialogBuilder.build());
            } else {
                LJIILJJIL(str, strLIZ, new ALambdaS877S0100000_46(this, 739));
            }
        }
        TransferSendParams transferSendParams = LJIIL().c;
        Intrinsics.checkNotNull(transferSendParams);
        C1AXP.LJIILJJIL(str, transferSendParams);
    }

    /* JADX WARN: Type inference failed for: r0v37, types: [X.1AXK] */
    public TransferSendPanel(TransferSendActivity activity, ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = activity;
        this.LIZIZ = rootView;
        this.LIZJ = 14;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 741));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 740));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 725));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 724));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 733));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 727));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 731));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 730));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 734));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 736));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 735));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 729));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 726));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 737));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 738));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 728));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 723));
        this.LJIL = new C1AXQ() { // from class: X.1AXK
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                boolean z;
                Intrinsics.checkNotNullParameter(s, "s");
                TransferSendPanel transferSendPanel = this.a;
                double dLIZIZ = transferSendPanel.LJII().LIZIZ();
                DuxButton duxButton = (DuxButton) transferSendPanel.LJIILL.getValue();
                if (dLIZIZ > 0.0d) {
                    z = true;
                } else {
                    z = false;
                }
                duxButton.setEnabled(z);
            }
        };
        this.LJJ = new ALambdaS930S0100000_46(this, 465);
    }

    public final void LJIILJJIL(final String str, final String str2, final Function0<Unit> function0) throws Resources.NotFoundException {
        if (StringExtKt.isNotNullOrEmpty(str)) {
            if (str2 == null || str2.length() == 0) {
                str2 = C23435090c.LIZJ(R.string.__res_0x7f111201);
            }
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this.LIZ);
            duxAlertDialogBuilder.title(str);
            duxAlertDialogBuilder.positiveButton(str2, new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.fund.transfer.panel.TransferSendPanel$showSingleBtnDialog$dialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                    DialogInterface dialog = dialogInterface;
                    num.intValue();
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    String str3 = str;
                    String str4 = str2;
                    TransferSendParams transferSendParams = this.LJIIL().c;
                    Intrinsics.checkNotNull(transferSendParams);
                    C1AXP.LJIILIIL(str3, str4, transferSendParams);
                    dialog.dismiss();
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    return Unit.INSTANCE;
                }
            });
            C0X1W.LIZJ(duxAlertDialogBuilder.build());
        }
        TransferSendParams transferSendParams = LJIIL().c;
        Intrinsics.checkNotNull(transferSendParams);
        C1AXP.LJIILJJIL(str, transferSendParams);
    }
}

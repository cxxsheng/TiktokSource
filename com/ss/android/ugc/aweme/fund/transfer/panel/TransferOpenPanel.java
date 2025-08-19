package com.ss.android.ugc.aweme.fund.transfer.panel;

import X.C0X1W;
import X.C1164004aB;
import X.C1298250jmO;
import X.C1512160pLP;
import X.C1AX8;
import X.C1AXB;
import X.C1AXE;
import X.C1AXP;
import X.C1AZ6;
import X.C23435090c;
import X.C559630LqQ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS21S0300000_20;
import Y.ACListenerS33S0200000_20;
import Y.AUListenerS190S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.biz.redpacket.CJRedPacketAPI;
import com.bytedance.caijing.sdk.biz.redpacket.api.CJFaceLiveListener;
import com.bytedance.caijing.sdk.biz.redpacket.api.CJFaceLiveParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.fund.transfer.TransferReceiveActivity;
import com.ss.android.ugc.aweme.fund.transfer.def.TransferBusinessCode;
import com.ss.android.ugc.aweme.fund.transfer.def.TransferDetailStatus;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferDetailResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferOpenResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferReceiveParams;
import com.ss.android.ugc.aweme.fund.transfer.model.VerifyLiveDetectResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.VerifyType;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferOpenPanel;
import com.ss.android.ugc.aweme.fund.transfer.utils.TransferPaymentUtils;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferReceiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS193S1200000_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS957S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class TransferOpenPanel extends BaseTransferReceivePanel {
    public final TransferReceiveActivity LJJIIJ;
    public final ViewGroup LJJIIJZLJL;
    public final Lazy LJJIIZ;
    public final Lazy LJJIIZI;
    public final Lazy LJJIJ;
    public final Lazy LJJIJIIJI;
    public final Lazy LJJIJIIJIL;
    public final Lazy LJJIJIL;
    public final Lazy LJJIJL;
    public int LJJIJLIJ;
    public boolean LJJIL;
    public final LoadingDialog LJJIZ;
    public final C1AXE LJJJ;
    public final C1AXB LJJJI;

    @Override // com.ss.android.ugc.aweme.fund.transfer.panel.BaseTransferReceivePanel
    public final int LJII() {
        return R.layout.__res_0x7f0d1b67;
    }

    @Override // com.ss.android.ugc.aweme.fund.transfer.panel.BaseTransferReceivePanel
    public final void LIZIZ() {
        super.LIZIZ();
        LoadingDialog loadingDialog = this.LJJIZ;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
        CJRedPacketAPI.b.unregisterFace();
    }

    public final DuxButton LJIIZILJ() {
        return (DuxButton) this.LJJIJL.getValue();
    }

    public final DuxButton LJIJ() {
        return (DuxButton) this.LJJIJIL.getValue();
    }

    public final LinearLayout LJIJI() {
        return (LinearLayout) this.LJJIIZ.getValue();
    }

    public final DuxTextView LJIJJ() {
        return (DuxTextView) this.LJJIJIIJIL.getValue();
    }

    public final void LJJIFFI(String str) throws Resources.NotFoundException {
        if (str == null || str.length() == 0) {
            str = C23435090c.LIZJ(R.string.__res_0x7f11480f);
        }
        C1298250jmO.LIZ(this.LIZ, str);
    }

    public final void LJIL(long j) {
        LJI().setBackgroundResource(R.drawable.__res_0x7f08288c);
        LJIILJJIL(R.string.__res_0x7f114736, Long.valueOf(j));
        ((TextView) this.LJJIJIIJI.getValue()).setText(C23435090c.LIZJ(R.string.__res_0x7f114c18));
        DuxTextView duxTextView = (DuxTextView) this.LJIIJJI.getValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS33S0200000_20(this, duxTextView, 64));
        duxTextView.setVisibility(0);
        LJIIIIZZ().setVisibility(8);
        LJIIZILJ().setVisibility(0);
        LJI().setVisibility(0);
        ((ImageView) this.LJJIJ.getValue()).setVisibility(8);
        TransferDetailStatus transferDetailStatus = TransferDetailStatus.STATUS_SUCCESS;
        this.LJJII = transferDetailStatus.getValue();
        int value = transferDetailStatus.getValue();
        TransferReceiveParams transferReceiveParams = LJIIL().a;
        Intrinsics.checkNotNull(transferReceiveParams);
        C1AXP.LJIIIIZZ(value, transferReceiveParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILL(final Function0<Unit> function0) {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LJIJI(), this.LJIILJJIL.getValue(), this.LJIILLIIL.getValue(), LJIJ(), LJIJJ()});
        final List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LJIJI(), this.LJIILJJIL.getValue(), this.LJIILLIIL.getValue(), LJIIZILJ()});
        final ValueAnimator duration = ValueAnimator.ofFloat(LJIJI().getHeight(), UIUtils.dip2Px(this.LIZ, 240.0f)).setDuration(300L);
        duration.addUpdateListener(new AUListenerS190S0100000_2(this, 18));
        Intrinsics.checkNotNull(duration);
        TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0WWx
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                TransferReceiveActivity transferReceiveActivity = this.a.LJJIIJ;
                if (transferReceiveActivity != null && !transferReceiveActivity.isDestroyed() && !this.a.LJJIIJ.isFinishing()) {
                    function0.invoke();
                    Iterator it = listListOf2.iterator();
                    while (it.hasNext()) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(it.next(), "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat.setDuration(300L);
                        objectAnimatorOfFloat.start();
                    }
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(it.next(), "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(300L);
            arrayList.add(objectAnimatorOfFloat);
        }
        animatorSet.playTogether(arrayList);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0WFi
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                TransferReceiveActivity transferReceiveActivity = this.a.LJJIIJ;
                if (transferReceiveActivity != null && !transferReceiveActivity.isDestroyed() && !this.a.LJJIIJ.isFinishing()) {
                    this.a.LJIJ().setVisibility(8);
                    this.a.LJIJJ().setVisibility(8);
                    ((View) this.a.LJIIIZ.getValue()).setVisibility(8);
                    duration.start();
                }
            }
        });
        animatorSet.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILLIIL(final Function0<Unit> function0) {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LJIJI(), this.LJIILJJIL.getValue(), this.LJIILLIIL.getValue(), LJIJ(), LJIJJ()});
        final List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LJIJI(), this.LJIILJJIL.getValue(), this.LJIILLIIL.getValue(), LJIIJJI(), this.LJIJJLI.getValue(), LJIIZILJ()});
        final ValueAnimator duration = ValueAnimator.ofFloat(((View) this.LJJIIZI.getValue()).getHeight(), UIUtils.dip2Px(this.LIZ, 178.0f)).setDuration(300L);
        duration.addUpdateListener(new AUListenerS190S0100000_2(this, 19));
        Intrinsics.checkNotNull(duration);
        TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0WWy
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                TransferReceiveActivity transferReceiveActivity = this.a.LJJIIJ;
                if (transferReceiveActivity != null && !transferReceiveActivity.isDestroyed() && !this.a.LJJIIJ.isFinishing()) {
                    function0.invoke();
                    Iterator it = listListOf2.iterator();
                    while (it.hasNext()) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(it.next(), "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat.setDuration(300L);
                        objectAnimatorOfFloat.start();
                    }
                }
            }
        });
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(it.next(), "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(300L);
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0WFj
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    TransferReceiveActivity transferReceiveActivity = this.a.LJJIIJ;
                    if (transferReceiveActivity != null && !transferReceiveActivity.isDestroyed() && !this.a.LJJIIJ.isFinishing()) {
                        this.a.LJIJ().setVisibility(8);
                        this.a.LJIJJ().setVisibility(8);
                        ((View) this.a.LJIIIZ.getValue()).setVisibility(8);
                        duration.start();
                    }
                }
            });
            objectAnimatorOfFloat.start();
        }
    }

    public final void LJJ(long j) {
        String userAvatar;
        LJI().setBackgroundResource(R.drawable.__res_0x7f08288b);
        ((TextView) this.LJJIJIIJI.getValue()).setText(C23435090c.LIZJ(R.string.__res_0x7f114c1f));
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) this.LJIJI.getValue();
        TransferDetailResponse transferDetailResponse = this.LJJIFFI;
        Long lValueOf = null;
        if (transferDetailResponse != null) {
            userAvatar = transferDetailResponse.getUserAvatar();
        } else {
            userAvatar = null;
        }
        ImFrescoHelper.LIZIZ(simpleDraweeView, userAvatar, "TransferOpenPanel2");
        TextView textView = (TextView) this.LJIJJ.getValue();
        String strLJIIIZ = LJIIIZ(null);
        if (strLJIIIZ.length() == 0) {
            strLJIIIZ = C23435090c.LIZ(R.string.__res_0x7f1147d3);
        }
        textView.setText(strLJIIIZ);
        LJIILJJIL(R.string.__res_0x7f11486a, Long.valueOf(j));
        RelativeLayout relativeLayoutLJIIJJI = LJIIJJI();
        Function1<String, Function1<View, Unit>> function1 = this.LJJIII;
        TransferDetailResponse transferDetailResponse2 = this.LJJIFFI;
        if (transferDetailResponse2 != null) {
            lValueOf = Long.valueOf(transferDetailResponse2.getCreateUid());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayoutLJIIJJI, new ACListenerS16S0200000_2(relativeLayoutLJIIJJI, function1.invoke(String.valueOf(lValueOf)), 589));
        LJIIZILJ().setVisibility(0);
        ((ImageView) this.LJJIJ.getValue()).setVisibility(8);
        LJIIIIZZ().setVisibility(8);
        LJI().setVisibility(0);
        LJIIJJI().setVisibility(0);
        TransferDetailStatus transferDetailStatus = TransferDetailStatus.STATUS_REFUSED;
        this.LJJII = transferDetailStatus.getValue();
        int value = transferDetailStatus.getValue();
        TransferReceiveParams transferReceiveParams = LJIIL().a;
        Intrinsics.checkNotNull(transferReceiveParams);
        C1AXP.LJIIIIZZ(value, transferReceiveParams);
    }

    @Override // com.ss.android.ugc.aweme.fund.transfer.panel.BaseTransferReceivePanel
    public final void LJIILIIL(TransferReceiveParams params) throws Resources.NotFoundException {
        String userAvatar;
        Long lValueOf;
        int transferStatus;
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJIILIIL(params);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) this.LJJIJ.getValue();
        TransferDetailResponse transferDetailResponse = this.LJJIFFI;
        if (transferDetailResponse != null) {
            userAvatar = transferDetailResponse.getUserAvatar();
        } else {
            userAvatar = null;
        }
        ImFrescoHelper.LIZIZ(simpleDraweeView, userAvatar, "TransferOpenPanel");
        AvatarImageView avatarImageView = (AvatarImageView) this.LJJIJ.getValue();
        Function1<String, Function1<View, Unit>> function1 = this.LJJIII;
        TransferDetailResponse transferDetailResponse2 = this.LJJIFFI;
        if (transferDetailResponse2 != null) {
            lValueOf = Long.valueOf(transferDetailResponse2.getCreateUid());
        } else {
            lValueOf = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView, new ACListenerS16S0200000_2(avatarImageView, function1.invoke(String.valueOf(lValueOf)), 588));
        String strLJIIIZ = LJIIIZ(null);
        if (strLJIIIZ.length() == 0) {
            strLJIIIZ = C23435090c.LIZ(R.string.__res_0x7f1147d3);
        }
        LIZ(LJIIIIZZ(), strLJIIIZ, C23435090c.LIZJ(R.string.__res_0x7f114c35));
        String strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f114c1e);
        DuxTextView duxTextViewLJIJJ = LJIJJ();
        SpannableString spannableString = new SpannableString(strLIZJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.1AXF
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.LJJIIJ, R.color.__res_0x7f060fe9));
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (!C1373505Ja.LIZIZ(widget, 1200)) {
                    TransferOpenPanel transferOpenPanel = this.a;
                    transferOpenPanel.getClass();
                    String strLJIIIZ2 = transferOpenPanel.LJIIIZ(null);
                    if (strLJIIIZ2.length() == 0) {
                        strLJIIIZ2 = C23435090c.LIZ(R.string.__res_0x7f1147d3);
                    }
                    String strLIZLLL = C23435090c.LIZLLL(R.string.__res_0x7f114c1d, strLJIIIZ2);
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(transferOpenPanel.LJJIIJ);
                    duxAlertDialogBuilder.title(strLIZLLL);
                    duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f1147fe, new ALambdaS957S0100000_20(transferOpenPanel, 17));
                    duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f114c1c, new ALambdaS957S0100000_20(transferOpenPanel, 18));
                    C0X1W.LIZJ(duxAlertDialogBuilder.build());
                    TransferReceiveParams params2 = transferOpenPanel.LJIIL().a;
                    Intrinsics.checkNotNull(params2);
                    Intrinsics.checkNotNullParameter(params2, "params");
                    EventMapBuilder eventMapBuilderLIZJ = C1AXP.LIZJ(params2.getTeaSource(), params2.isGroupChat());
                    C1AXP.LIZIZ(params2.getConversationId(), eventMapBuilderLIZJ);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_im_transfer_accounts_detail_refund_pop_show", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "logTransferRefundPopShow", "(Lcom/ss/android/ugc/aweme/fund/transfer/model/TransferReceiveParams;)V", "0");
                    TransferOpenPanel transferOpenPanel2 = this.a;
                    int i = transferOpenPanel2.LJJII;
                    TransferReceiveParams transferReceiveParams = transferOpenPanel2.LJIIL().a;
                    Intrinsics.checkNotNull(transferReceiveParams);
                    C1AXP.LJII(i, "refund", transferReceiveParams);
                }
            }
        }, strLIZJ.length() - 2, strLIZJ.length(), 33);
        if (duxTextViewLJIJJ.getMovementMethod() == null) {
            duxTextViewLJIJJ.setMovementMethod(LinkMovementMethod.getInstance());
        }
        duxTextViewLJIJJ.setHighlightColor(0);
        duxTextViewLJIJJ.setText(spannableString);
        DuxButton duxButtonLJIJ = LJIJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButtonLJIJ, new ACListenerS21S0300000_20(duxButtonLJIJ, this, params, 22));
        DuxButton duxButtonLJIIZILJ = LJIIZILJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButtonLJIIZILJ, new ACListenerS33S0200000_20(this, duxButtonLJIIZILJ, 63));
        LJIJ().setVisibility(0);
        LJIJJ().setVisibility(0);
        TransferReceiveViewModel transferReceiveViewModelLJIIL = LJIIL();
        transferReceiveViewModelLJIIL.cl1().observe(this.LJJIIJ, new C1164004aB(new ALambdaS930S0100000_46(this, 457)));
        ((LiveData) transferReceiveViewModelLJIIL.h.getValue()).observe(this.LJJIIJ, new C1164004aB(new ALambdaS930S0100000_46(this, 458)));
        transferReceiveViewModelLJIIL.bl1().observe(this.LJJIIJ, new C1164004aB(new ALambdaS930S0100000_46(this, 459)));
        ((LiveData) transferReceiveViewModelLJIIL.j.getValue()).observe(this.LJJIIJ, new C1164004aB(new ALambdaS904S0100000_20(this, 221)));
        ((LiveData) transferReceiveViewModelLJIIL.k.getValue()).observe(this.LJJIIJ, new C1164004aB(new ALambdaS904S0100000_20(this, 222)));
        CJRedPacketAPI.b.registerFace(this.LJJJI, this.LJJJ);
        TransferDetailResponse detailResponse = params.getDetailResponse();
        if (detailResponse != null) {
            transferStatus = detailResponse.getTransferStatus();
        } else {
            transferStatus = -1;
        }
        C1AXP.LJIIIIZZ(transferStatus, params);
    }

    public final void LJJI(TransferOpenResponse transferOpenResponse) throws JSONException, Resources.NotFoundException {
        String strLIZLLL;
        String bizCode = transferOpenResponse.getBizCode();
        if (Intrinsics.areEqual(bizCode, TransferBusinessCode.INNER_PARAMS_ERROR.getValue())) {
            C1298250jmO.LIZ(this.LIZ, C23435090c.LIZJ(R.string.__res_0x7f114c07));
            return;
        }
        C1512160pLP c1512160pLPLIZIZ = null;
        if (Intrinsics.areEqual(bizCode, TransferBusinessCode.NEED_VERIFY.getValue())) {
            C1AX8 c1ax8LJJLJLI = transferOpenResponse.LJJLJLI();
            if (c1ax8LJJLJLI != null) {
                strLIZLLL = c1ax8LJJLJLI.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            if (!Intrinsics.areEqual(strLIZLLL, VerifyType.LiveDetection.getValue())) {
                return;
            }
            C1AX8 c1ax8LJJLJLI2 = transferOpenResponse.LJJLJLI();
            if (c1ax8LJJLJLI2 != null) {
                c1512160pLPLIZIZ = c1ax8LJJLJLI2.LIZIZ();
            }
            if (c1512160pLPLIZIZ == null) {
                LJJIFFI("");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(GsonUtil.LJIIJJI(c1512160pLPLIZIZ));
                jSONObject.put("clientSource", hashCode());
                jSONObject.put("serverSource", "common_verify");
                jSONObject.put("isShowDialog", true);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                TransferPaymentUtils.LJI(this.LJJIIJ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.pa.tra33", "gotfacch", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                LJJIFFI("");
                return;
            }
        }
        if (Intrinsics.areEqual(bizCode, TransferBusinessCode.TRANSFER_OVERDUE.getValue())) {
            LJIILLIIL(new ALambdaS571S0200000_46(this, transferOpenResponse, 61));
            return;
        }
        if (Intrinsics.areEqual(bizCode, TransferBusinessCode.TRANSFER_REFUND.getValue())) {
            LJIILLIIL(new ALambdaS571S0200000_46(this, transferOpenResponse, 62));
            return;
        }
        if (Intrinsics.areEqual(bizCode, TransferBusinessCode.RISK_CONTROL_FAILURE.getValue())) {
            LJJII(transferOpenResponse.getBizMsg(), new ALambdaS851S0100000_20(this, 436));
            return;
        }
        if (!Intrinsics.areEqual(bizCode, TransferBusinessCode.REPEAT_RECEIVE.getValue()) && !Intrinsics.areEqual(bizCode, TransferBusinessCode.TRANSFER_RECEIVED.getValue())) {
            if (!Intrinsics.areEqual(bizCode, TransferBusinessCode.AUTH_LIMIT.getValue()) && !Intrinsics.areEqual(bizCode, TransferBusinessCode.REAL_NAME_VERIFY.getValue())) {
                if (!Intrinsics.areEqual(bizCode, TransferBusinessCode.OVER_LIMIT.getValue()) && !Intrinsics.areEqual(bizCode, TransferBusinessCode.BUSINESS_RISK.getValue()) && !Intrinsics.areEqual(bizCode, TransferBusinessCode.USER_IDENTITY_ERROR.getValue()) && !Intrinsics.areEqual(bizCode, TransferBusinessCode.OTHER_ERROR.getValue()) && !Intrinsics.areEqual(bizCode, TransferBusinessCode.TRANSFER_GROUP_ERROR.getValue()) && !Intrinsics.areEqual(bizCode, TransferBusinessCode.TRANSFER_GROUP_SHARK_ERROR.getValue())) {
                    LJJIFFI(transferOpenResponse.getBizMsg());
                    return;
                } else {
                    LJJII(transferOpenResponse.getBizMsg(), null);
                    return;
                }
            }
            String strLJJLIIIJLLLLLLLZ = transferOpenResponse.LJJLIIIJLLLLLLLZ();
            if (strLJJLIIIJLLLLLLLZ != null && strLJJLIIIJLLLLLLLZ.length() != 0) {
                TransferReceiveActivity transferReceiveActivity = this.LIZ;
                String strLJJLIIIJLLLLLLLZ2 = transferOpenResponse.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNull(strLJJLIIIJLLLLLLLZ2);
                TransferPaymentUtils.LJII(transferReceiveActivity, strLJJLIIIJLLLLLLLZ2);
                return;
            }
            C1298250jmO.LIZ(this.LIZ, C23435090c.LIZJ(R.string.__res_0x7f11480f));
            return;
        }
        LJIILL(new ALambdaS571S0200000_46(this, transferOpenResponse, 63));
    }

    public static void LJIJJLI(int i, String str) {
        String str2;
        if (i == 1) {
            str2 = "已领取";
        } else {
            str2 = "已退还";
        }
        C1AZ6.LIZ("chat_trans_recipient_feel_good", str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", str2)), 8);
    }

    public final void LJJII(String str, Function0<Unit> function0) throws Resources.NotFoundException {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LJJIFFI("");
        } else {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this.LJJIIJ);
            duxAlertDialogBuilder.title(str);
            duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f114284, new ALambdaS193S1200000_46((Function0) function0, (Function0<Unit>) str, (String) this, (TransferOpenPanel) 0));
            C0X1W.LIZJ(duxAlertDialogBuilder.build());
        }
        if (str == null) {
            str = "";
        }
        TransferReceiveParams params = LJIIL().a;
        Intrinsics.checkNotNull(params);
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderLIZJ = C1AXP.LIZJ(params.getTeaSource(), params.isGroupChat());
        C1AXP.LIZIZ(params.getConversationId(), eventMapBuilderLIZJ);
        eventMapBuilderLIZJ.appendParam("msg", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_im_transfer_accounts_detail_pop_show", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "com.ss.android.ugc.aweme.fund.transfer.utils.TransferLogger", "logTransferReceiveRiskPopShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/fund/transfer/model/TransferReceiveParams;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.1AXE] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.1AXB] */
    public TransferOpenPanel(TransferReceiveActivity activity, ViewGroup rootView) {
        super(activity, rootView);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LJJIIJ = activity;
        this.LJJIIJZLJL = rootView;
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 719));
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 717));
        this.LJJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 715));
        this.LJJIJIIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 721));
        this.LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, OpenOptimizeTakePhotoMaxW.OPTION_W));
        this.LJJIJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 718));
        this.LJJIJL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 716));
        this.LJJIZ = new LoadingDialog(activity);
        this.LJJJ = new CJFaceLiveListener() { // from class: X.1AXE
            @Override // com.bytedance.caijing.sdk.biz.redpacket.api.CJFaceLiveListener
            public final void onFaceDateFailed() {
                DuxToast.showText(this.LIZ.LIZ, R.string.__res_0x7f114c08);
            }

            @Override // com.bytedance.caijing.sdk.biz.redpacket.api.CJFaceLiveListener
            public final void onFaceRequestStart() {
                this.LIZ.LJIIL().bl1().setValue(Boolean.TRUE);
            }

            @Override // com.bytedance.caijing.sdk.biz.redpacket.api.CJFaceLiveListener
            public final void onFaceRequestSuccess(JSONObject jSONObject) {
                String strOptString;
                String strOptString2;
                String strOptString3;
                String strOptString4;
                String strOptString5;
                String strOptString6;
                String strOptString7;
                String strOptString8;
                LiveData liveData = (LiveData) this.LIZ.LJIIL().j.getValue();
                VerifyLiveDetectResponse verifyLiveDetectResponse = new VerifyLiveDetectResponse("", "", "", "", "", "", "", "");
                String str = "";
                if (jSONObject == null || (strOptString = jSONObject.optString("status")) == null) {
                    strOptString = "";
                }
                verifyLiveDetectResponse.status = strOptString;
                if (jSONObject == null || (strOptString2 = jSONObject.optString("code")) == null) {
                    strOptString2 = "";
                }
                verifyLiveDetectResponse.code = strOptString2;
                if (jSONObject == null || (strOptString3 = jSONObject.optString("msg")) == null) {
                    strOptString3 = "";
                }
                verifyLiveDetectResponse.msg = strOptString3;
                if (jSONObject == null || (strOptString4 = jSONObject.optString("token")) == null) {
                    strOptString4 = "";
                }
                verifyLiveDetectResponse.token = strOptString4;
                if (jSONObject == null || (strOptString5 = jSONObject.optString("ret_status")) == null) {
                    strOptString5 = "";
                }
                verifyLiveDetectResponse.ret_status = strOptString5;
                if (jSONObject == null || (strOptString6 = jSONObject.optString("face_content")) == null) {
                    strOptString6 = "";
                }
                verifyLiveDetectResponse.face_content = strOptString6;
                if (jSONObject == null || (strOptString7 = jSONObject.optString("face_recognition_type")) == null) {
                    strOptString7 = "";
                }
                verifyLiveDetectResponse.face_recognition_type = strOptString7;
                if (jSONObject != null && (strOptString8 = jSONObject.optString("name_mask")) != null) {
                    str = strOptString8;
                }
                verifyLiveDetectResponse.name_mask = str;
                liveData.setValue(verifyLiveDetectResponse);
            }

            @Override // com.bytedance.caijing.sdk.biz.redpacket.api.CJFaceLiveListener
            public final void onFaceRequestFailed(String str, String str2) {
                ((LiveData) this.LIZ.LJIIL().k.getValue()).setValue(str2);
                this.LIZ.LJIIL().bl1().setValue(Boolean.FALSE);
            }
        };
        this.LJJJI = new CJFaceLiveParams() { // from class: X.1AXB
            @Override // com.bytedance.caijing.sdk.biz.redpacket.api.CJFaceLiveParams
            public final Map<String, String> getRiskStrInfo() {
                return TransferPaymentUtils.LIZ();
            }

            @Override // com.bytedance.caijing.sdk.biz.redpacket.api.CJFaceLiveParams
            public final int getSource() {
                return this.LIZ.hashCode();
            }

            @Override // com.bytedance.caijing.sdk.biz.redpacket.api.CJFaceLiveParams
            public final String getAppId() {
                if (BoeUtils.inst().isEnableBoe()) {
                    return "TNA202006191744033192820237";
                }
                return "NA202306131055387359220737";
            }

            @Override // com.bytedance.caijing.sdk.biz.redpacket.api.CJFaceLiveParams
            public final String getMerchantId() {
                if (BoeUtils.inst().isEnableBoe()) {
                    return "800010000020019";
                }
                return "8020230613826820";
            }

            @Override // com.bytedance.caijing.sdk.biz.redpacket.api.CJFaceLiveParams
            public final String getOrderNo() {
                C1AX8 c1ax8LJJLJLI;
                C1512160pLP c1512160pLPLIZIZ;
                String strLIZ;
                TransferOpenResponse value = this.LIZ.LJIIL().cl1().getValue();
                if (value == null || (c1ax8LJJLJLI = value.LJJLJLI()) == null || (c1512160pLPLIZIZ = c1ax8LJJLJLI.LIZIZ()) == null || (strLIZ = c1512160pLPLIZIZ.LIZ()) == null) {
                    return "";
                }
                return strLIZ;
            }
        };
    }
}

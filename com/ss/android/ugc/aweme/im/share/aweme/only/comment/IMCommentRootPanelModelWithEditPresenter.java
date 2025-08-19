package com.ss.android.ugc.aweme.im.share.aweme.only.comment;

import X.AbstractC1069060doj;
import X.AbstractC1844090xym;
import X.C1069070dok;
import X.C1846420y2X;
import X.C1846690y2y;
import X.InterfaceC1090110eMg;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.share.api.postscriptpanel.SharePanelType;
import com.ss.android.ugc.aweme.im.share.aweme.only.comment.IMCommentRootPanelModelWithEditPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.DialogPanel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class IMCommentRootPanelModelWithEditPresenter extends QPresenter {
    public View a;
    public FrameLayout b;
    public RelativeLayout c;
    public int d;
    public int e;
    public int f;
    public int g;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(final QModel qModel) {
        DialogFragment dialogFragment;
        if (!(qModel instanceof C1069070dok)) {
            return;
        }
        final ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.k_e_res_0x7f0a4cbb);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.s1t);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lck);
        this.b = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ggv);
        this.c = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.gis);
        C1846420y2X c1846420y2X = new C1846420y2X();
        c1846420y2X.LIZ = viewGroup;
        SharePanelType scene = SharePanelType.SHARE_COMMENT_PANEL;
        Intrinsics.checkNotNullParameter(scene, "scene");
        c1846420y2X.LJIIZILJ = scene;
        C1069070dok c1069070dok = (C1069070dok) qModel;
        AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
        SharePackage sharePackageLIZIZ = null;
        if (abstractC1069060doj != null) {
            dialogFragment = abstractC1069060doj.LIZLLL;
        } else {
            dialogFragment = null;
        }
        c1846420y2X.LIZIZ = dialogFragment;
        if (abstractC1069060doj != null) {
            sharePackageLIZIZ = abstractC1069060doj.LIZIZ();
        }
        c1846420y2X.LIZJ = sharePackageLIZIZ;
        c1846420y2X.LJI = c1069070dok.c;
        c1846420y2X.LJIILIIL = Integer.valueOf(R.color.__res_0x7f0610be);
        c1846420y2X.LJII = true;
        c1846420y2X.LJIIIZ = new AbstractC1844090xym() { // from class: X.0eMp
            @Override // X.AbstractC1844090xym
            public final void LIZLLL() {
                Dialog dialog = ((C1069070dok) qModel).e;
                if (dialog != null) {
                    dialog.dismiss();
                }
            }

            @Override // X.AbstractC1844090xym
            public final void LIZJ(List<? extends IMContact> toIMContact) {
                SharePackage sharePackageLIZIZ2;
                Intrinsics.checkNotNullParameter(toIMContact, "toIMContact");
                Dialog dialog = ((C1069070dok) qModel).e;
                if (dialog != null) {
                    dialog.dismiss();
                }
                QModel qModel2 = qModel;
                for (IMContact iMContact : toIMContact) {
                    C0MPW awemeComment = PlatformAbility.LIZIZ.getAwemeComment();
                    AbstractC1069060doj abstractC1069060doj2 = ((C1069070dok) qModel2).l;
                    if (abstractC1069060doj2 != null) {
                        sharePackageLIZIZ2 = abstractC1069060doj2.LIZIZ();
                    } else {
                        sharePackageLIZIZ2 = null;
                    }
                    awemeComment.LJIIJ(sharePackageLIZIZ2, iMContact);
                }
            }

            @Override // X.AbstractC1844090xym
            public final void LJ(boolean z) {
                if (!z) {
                    View view = this.LIZ.a;
                    if (view != null) {
                        ViewExtensionKt.LJFF(view);
                    }
                    ViewGroup viewGroup2 = viewGroup;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(8);
                    }
                    View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (view2 != null) {
                        view2.setVisibility(8);
                        return;
                    }
                    return;
                }
                ViewGroup viewGroup3 = viewGroup;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(0);
                }
                final ViewGroup viewGroup4 = viewGroup;
                if (viewGroup4 == null) {
                    return;
                }
                final IMCommentRootPanelModelWithEditPresenter iMCommentRootPanelModelWithEditPresenter = this.LIZ;
                final View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                TimonTransmit.android_view_View_post(viewGroup4, new Runnable() { // from class: X.0eMq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int height;
                        int height2;
                        ViewGroup.LayoutParams layoutParams;
                        IMCommentRootPanelModelWithEditPresenter iMCommentRootPanelModelWithEditPresenter2 = iMCommentRootPanelModelWithEditPresenter;
                        iMCommentRootPanelModelWithEditPresenter2.d = iMCommentRootPanelModelWithEditPresenter2.getView().getHeight();
                        iMCommentRootPanelModelWithEditPresenter.g = viewGroup4.getHeight();
                        IMCommentRootPanelModelWithEditPresenter iMCommentRootPanelModelWithEditPresenter3 = iMCommentRootPanelModelWithEditPresenter;
                        FrameLayout frameLayout = iMCommentRootPanelModelWithEditPresenter3.b;
                        if (frameLayout != null) {
                            height = frameLayout.getHeight();
                        } else {
                            height = 0;
                        }
                        iMCommentRootPanelModelWithEditPresenter3.e = height;
                        IMCommentRootPanelModelWithEditPresenter iMCommentRootPanelModelWithEditPresenter4 = iMCommentRootPanelModelWithEditPresenter;
                        RelativeLayout relativeLayout = iMCommentRootPanelModelWithEditPresenter4.c;
                        if (relativeLayout != null) {
                            height2 = relativeLayout.getHeight();
                        } else {
                            height2 = 0;
                        }
                        iMCommentRootPanelModelWithEditPresenter4.f = height2;
                        IMCommentRootPanelModelWithEditPresenter iMCommentRootPanelModelWithEditPresenter5 = iMCommentRootPanelModelWithEditPresenter;
                        if (iMCommentRootPanelModelWithEditPresenter5.d > 0 && iMCommentRootPanelModelWithEditPresenter5.e > 0) {
                            View view4 = iMCommentRootPanelModelWithEditPresenter5.a;
                            if (view4 != null) {
                                ViewExtensionKt.LJI(view4);
                            }
                            IMCommentRootPanelModelWithEditPresenter iMCommentRootPanelModelWithEditPresenter6 = iMCommentRootPanelModelWithEditPresenter;
                            View view5 = iMCommentRootPanelModelWithEditPresenter6.a;
                            if (view5 != null) {
                                IMExtKt.setHeight(view5, (iMCommentRootPanelModelWithEditPresenter6.d - iMCommentRootPanelModelWithEditPresenter6.e) - iMCommentRootPanelModelWithEditPresenter6.f);
                            }
                        }
                        int height3 = iMCommentRootPanelModelWithEditPresenter.getView().getHeight();
                        IMCommentRootPanelModelWithEditPresenter iMCommentRootPanelModelWithEditPresenter7 = iMCommentRootPanelModelWithEditPresenter;
                        int i = height3 - (iMCommentRootPanelModelWithEditPresenter7.e + iMCommentRootPanelModelWithEditPresenter7.f);
                        if (viewGroup4.getHeight() > i) {
                            View view6 = view3;
                            if (view6 != null) {
                                view6.setVisibility(0);
                            }
                            View view7 = view3;
                            if (view7 != null && (layoutParams = view7.getLayoutParams()) != null) {
                                layoutParams.height = viewGroup4.getHeight() - i;
                            }
                        }
                    }
                });
            }

            @Override // X.AbstractC1844090xym
            public final void LJFF(final int i, boolean z, boolean z2) {
                if (z) {
                    ViewGroup.LayoutParams layoutParams = this.LIZ.getView().getLayoutParams();
                    if (layoutParams != null) {
                        IMCommentRootPanelModelWithEditPresenter iMCommentRootPanelModelWithEditPresenter = this.LIZ;
                        layoutParams.height = iMCommentRootPanelModelWithEditPresenter.g + iMCommentRootPanelModelWithEditPresenter.e + iMCommentRootPanelModelWithEditPresenter.f + i;
                    }
                    this.LIZ.getView().requestLayout();
                    return;
                }
                if (z2) {
                    View view = this.LIZ.getView();
                    final IMCommentRootPanelModelWithEditPresenter iMCommentRootPanelModelWithEditPresenter2 = this.LIZ;
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0eMr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewGroup.LayoutParams layoutParams2 = iMCommentRootPanelModelWithEditPresenter2.getView().getLayoutParams();
                            if (layoutParams2 != null) {
                                IMCommentRootPanelModelWithEditPresenter iMCommentRootPanelModelWithEditPresenter3 = iMCommentRootPanelModelWithEditPresenter2;
                                layoutParams2.height = iMCommentRootPanelModelWithEditPresenter3.g + iMCommentRootPanelModelWithEditPresenter3.e + iMCommentRootPanelModelWithEditPresenter3.f + i;
                            }
                            iMCommentRootPanelModelWithEditPresenter2.getView().requestLayout();
                        }
                    });
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = this.LIZ.getView().getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = -1;
                }
                ViewGroup.LayoutParams layoutParams3 = this.LIZ.getView().getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.height = -2;
                }
                this.LIZ.getView().requestLayout();
            }
        };
        final InterfaceC1090110eMg interfaceC1090110eMgLJII = C1846690y2y.LIZIZ.LJII(c1846420y2X.LIZ());
        View view = this.a;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(interfaceC1090110eMgLJII, 2943));
        }
        Dialog dialog = c1069070dok.e;
        if (dialog instanceof DialogPanel) {
            Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharer.panelmodel.base.DialogPanel");
            ((DialogPanel) dialog).setOutsideListener(new ALambdaS855S0100000_24(interfaceC1090110eMgLJII, 627));
        }
        Dialog dialog2 = c1069070dok.e;
        if (dialog2 != null) {
            dialog2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.04pc
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 4) {
                        return interfaceC1090110eMgLJII.onBackPressed();
                    }
                    return false;
                }
            });
        }
    }
}

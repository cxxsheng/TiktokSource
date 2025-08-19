package com.ss.android.ugc.aweme.im.b2c.dialog;

import X.C1740710vI2;
import X.C1750140vXF;
import X.C1750190vXK;
import X.C1750680vY7;
import X.C1750710vYA;
import X.C1750730vYC;
import X.C1866710yZG;
import X.C555440Ljf;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment3;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.DisplayUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class ServiceGuideDialog3 extends BottomSheetDialogFragment {
    public DuxImageView closeBtn;
    public DuxTextView confirmBtn;
    public C1750710vYA itemAdapter;
    public RecyclerView itemRv;
    public ConstraintLayout layoutContent;
    public SimpleDraweeView logoIcon;
    public DuxTextView titleHintTv;
    public DuxTextView titleTv;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.04sv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object parent;
                    ViewGroup.LayoutParams layoutParams;
                    BottomSheetBehavior bottomSheetBehavior;
                    CoordinatorLayout.LayoutParams layoutParams2;
                    View view2;
                    View view3 = this.a.getView();
                    CoordinatorLayout.Behavior behavior = null;
                    if (view3 != null) {
                        parent = view3.getParent();
                    } else {
                        parent = null;
                    }
                    if ((parent instanceof View) && (view2 = (View) parent) != null) {
                        layoutParams = view2.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
                        behavior = layoutParams2.getBehavior();
                    }
                    if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
                        bottomSheetBehavior.setState(3);
                    }
                }
            });
        }
    }

    public final void onDialogShow() {
        Object parent;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        View view3 = getView();
        Object parent2 = null;
        if (view3 != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            parent2 = view2.getParent();
        }
        if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2351));
        }
        C1866710yZG.onEventV3("show_service_guide_dialog");
    }

    private final void changeToEnterpriseMode() {
        Object obj = null;
        IMLog2.LJIIJ(IMModuleTag.SERVICE_CONTAINER, "changeToEnterpriseMode", null);
        C1750140vXF c1750140vXF = C1750140vXF.LIZ;
        EnterpriseModeManager.LJIIJ(C1750140vXF.LJ(), true);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            obj = (FragmentCompactApi) RipsDslKt.getRipsService(activity, FragmentCompactApi.class, RipsScene.SessionList);
        }
        if ((obj instanceof MessagesFragment3) && C1750140vXF.LJ()) {
            EnterpriseModeManager.LJII((Fragment) obj);
        }
        IMKevaConfig.Companion.getClass();
        Keva uidKeva = C1750190vXK.LIZ().getUidKeva();
        if (uidKeva != null) {
            uidKeva.storeInt("service_guide_show_time_new", uidKeva.getInt("service_guide_show_time_new", 0) + 1);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1208a7);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        changeToEnterpriseMode();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0vY8
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onDialogShow();
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.05DJ
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismiss();
                    }
                    return true;
                }
                return false;
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    private final void initView(View view) {
        String strLIZJ;
        ConstraintLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ConstraintLayout.LayoutParams layoutParams3;
        this.layoutContent = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
        this.logoIcon = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0pj_res_0x7f0aadd7);
        this.titleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.titleHintTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ot_res_0x7f0aadb9);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.md1);
        this.itemRv = recyclerView;
        boolean z = true;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
        C1750710vYA c1750710vYA = new C1750710vYA();
        this.itemAdapter = c1750710vYA;
        RecyclerView recyclerView2 = this.itemRv;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c1750710vYA);
        }
        this.confirmBtn = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
        this.closeBtn = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close);
        ViewGroup.LayoutParams layoutParams4 = null;
        try {
            IMKevaConfig.Companion.getClass();
            String serviceContainerBPopWindowConfig = C1750190vXK.LIZ().getServiceContainerBPopWindowConfig();
            if (serviceContainerBPopWindowConfig != null && serviceContainerBPopWindowConfig.length() > 0) {
                GsonUtil.LIZ.getClass();
                C1750680vY7 c1750680vY7 = (C1750680vY7) GsonUtil.LIZJ().fromJson(serviceContainerBPopWindowConfig, C1750680vY7.class);
                if (c1750680vY7 != null && (strLIZJ = c1750680vY7.LIZJ()) != null && strLIZJ.length() > 0) {
                    String strLIZLLL = c1750680vY7.LIZLLL();
                    if (strLIZLLL == null || strLIZLLL.length() <= 0) {
                        z = false;
                    }
                    if (z) {
                        SimpleDraweeView simpleDraweeView = this.logoIcon;
                        if (simpleDraweeView != null) {
                            simpleDraweeView.setVisibility(0);
                        }
                        C555440Ljf c555440Ljf = new C555440Ljf(this.logoIcon);
                        c555440Ljf.LIZ("cause_ServiceGuideDialog3");
                        c555440Ljf.LIZ.LIZLLL = c1750680vY7.LIZLLL();
                        Drawable drawable = ContextCompat.getDrawable(C1740710vI2.LIZJ(), R.drawable.im_ic_service_up_logo);
                        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                        frescoLoadParams.LJJIIZ = drawable;
                        ImFrescoHelper.loadFresco(frescoLoadParams);
                        DuxTextView duxTextView = this.titleTv;
                        if (duxTextView != null) {
                            layoutParams4 = duxTextView.getLayoutParams();
                        }
                        if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
                            SimpleDraweeView simpleDraweeView2 = this.logoIcon;
                            Intrinsics.checkNotNull(simpleDraweeView2);
                            layoutParams3.leftToRight = simpleDraweeView2.getId();
                            layoutParams3.rightToRight = 0;
                            SimpleDraweeView simpleDraweeView3 = this.logoIcon;
                            Intrinsics.checkNotNull(simpleDraweeView3);
                            layoutParams3.topToTop = simpleDraweeView3.getId();
                            SimpleDraweeView simpleDraweeView4 = this.logoIcon;
                            Intrinsics.checkNotNull(simpleDraweeView4);
                            layoutParams3.bottomToBottom = simpleDraweeView4.getId();
                            ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = UExKt.LIZIZ(8);
                            ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = 0;
                            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = UExKt.LIZIZ(0);
                        }
                    } else {
                        SimpleDraweeView simpleDraweeView5 = this.logoIcon;
                        if (simpleDraweeView5 != null) {
                            simpleDraweeView5.setVisibility(8);
                        }
                        DuxTextView duxTextView2 = this.titleTv;
                        if (duxTextView2 != null) {
                            layoutParams4 = duxTextView2.getLayoutParams();
                        }
                        if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
                            layoutParams.leftToLeft = 0;
                            layoutParams.rightToRight = 0;
                            layoutParams.topToTop = 0;
                            layoutParams.bottomToBottom = -1;
                            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = 0;
                            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = 0;
                            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = UExKt.LIZIZ(44);
                        }
                    }
                    DuxTextView duxTextView3 = this.titleTv;
                    if (duxTextView3 != null) {
                        duxTextView3.setText(c1750680vY7.LIZJ());
                    }
                    if (TextUtils.isEmpty(c1750680vY7.LIZIZ())) {
                        DuxTextView duxTextView4 = this.titleHintTv;
                        if (duxTextView4 != null) {
                            duxTextView4.setVisibility(8);
                        }
                    } else {
                        DuxTextView duxTextView5 = this.titleHintTv;
                        if (duxTextView5 != null) {
                            duxTextView5.setVisibility(0);
                        }
                        DuxTextView duxTextView6 = this.titleHintTv;
                        if (duxTextView6 != null) {
                            duxTextView6.setText(c1750680vY7.LIZIZ());
                        }
                    }
                    C1740710vI2.LJIIIZ();
                    C1750710vYA c1750710vYA2 = this.itemAdapter;
                    if (c1750710vYA2 != null) {
                        List<C1750730vYC> listLIZ = c1750680vY7.LIZ();
                        c1750710vYA2.a.clear();
                        if (listLIZ != null) {
                            c1750710vYA2.a.addAll(listLIZ);
                        }
                        c1750710vYA2.notifyDataSetChanged();
                    }
                    List<C1750730vYC> listLIZ2 = c1750680vY7.LIZ();
                    if (listLIZ2 != null) {
                        int iLIZIZ = (UExKt.LIZIZ(102) * listLIZ2.size()) + UExKt.LIZIZ(270);
                        DisplayUtil.ScreenType screenType = DisplayUtil.LIZ;
                        float fLIZ = DisplayUtil.LIZ(C1740710vI2.LIZJ()) * 0.72f;
                        ConstraintLayout constraintLayout = this.layoutContent;
                        if (constraintLayout != null && (layoutParams2 = constraintLayout.getLayoutParams()) != null) {
                            layoutParams2.height = Math.min((int) fLIZ, iLIZIZ);
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.b2.di.ser28", "inv", "java/lang/Exception", ProfileManager.VERSION);
        }
        DuxTextView duxTextView7 = this.confirmBtn;
        if (duxTextView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView7, new ACListenerS40S0100000_2(this, 2349));
        }
        DuxImageView duxImageView = this.closeBtn;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS40S0100000_2(this, 2350));
        }
        if (TiktokSkinHelper.isNightMode()) {
            DuxImageView duxImageView2 = this.closeBtn;
            if (duxImageView2 != null) {
                duxImageView2.setImageResource(R.drawable.im_ic_close_dialog_fragment_privacy_night);
                return;
            }
            return;
        }
        DuxImageView duxImageView3 = this.closeBtn;
        if (duxImageView3 == null) {
            return;
        }
        duxImageView3.setImageResource(R.drawable.im_ic_close_dialog_fragment_privacy);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1b3e, viewGroup, false);
    }
}

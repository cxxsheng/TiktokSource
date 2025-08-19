package com.ss.android.ugc.aweme.mix.recommend_mix2btn;

import X.C0YEP;
import X.C1254790ieI;
import X.C1699090uCu;
import X.C1699570uDg;
import X.C1865307Ce;
import X.C20715915v8;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C556810Lls;
import X.InterfaceC20716015v9;
import android.app.Dialog;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.keva.Keva;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.mix.model.MixListDialogParam;
import com.ss.android.ugc.aweme.mix.recommend_mix2btn.MixListDialog;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@Deprecated(message = "废弃，为搜索业务暂时保留")
/* loaded from: classes38.dex */
public final class MixListDialog extends BottomSheetDialog {
    public static final C20715915v8 Companion = new Object() { // from class: X.15v8
    };
    public final FragmentActivity activity;
    public View contentsView;
    public final Fragment fragment;
    public boolean isCanScrollVertically;
    public boolean isLatestHasMore;
    public boolean isTouchPointInTitleView;
    public BottomSheetBehavior<FrameLayout> mBehavior;
    public String mDismissReason;
    public InterfaceC20716015v9 mShowHeightChangeListener;
    public final Lazy mix2BtnVM$delegate;
    public final Lazy mixListDialogHolder$delegate;
    public final MixListDialogParam param;
    public View rootView;
    public float rootViewHeight;
    public final Runnable showCollectGuideRunnable;
    public float slide;

    public final void setOnShowHeightChangeListener(InterfaceC20716015v9 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final View getContentsView() {
        return this.contentsView;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final BottomSheetBehavior<FrameLayout> getMBehavior() {
        return this.mBehavior;
    }

    public final MixListDialogParam getParam() {
        return this.param;
    }

    public final float getSlide() {
        return this.slide;
    }

    private final C1699570uDg getMix2BtnVM() {
        return (C1699570uDg) this.mix2BtnVM$delegate.getValue();
    }

    private final MixListDialogHolder getMixListDialogHolder() {
        return (MixListDialogHolder) this.mixListDialogHolder$delegate.getValue();
    }

    public final void onDestroyBtn() {
        C1699090uCu c1699090uCu = getMixListDialogHolder().LJIIIIZZ;
        if (c1699090uCu != null) {
            EventBusWrapper.unregister(c1699090uCu);
        }
    }

    public final boolean isCanDrag() {
        BaseDataFlowViewModel<T, K>.a aVar;
        if (this.isTouchPointInTitleView) {
            return true;
        }
        C556810Lls c556810Lls = getMix2BtnVM().a;
        if (c556810Lls != null && (aVar = c556810Lls.f10126t) != null && !BaseDataFlowViewModel.this.r && !this.isCanScrollVertically) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_mix_recommend_mix2btn_MixListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        PadCommonServiceImpl.LIZJ().executeOperationInPadMode(new ALambdaS873S0100000_42(this, 413));
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.comment_layout);
        Intrinsics.checkNotNull(viewFindViewById);
        this.rootView = viewFindViewById;
        this.contentsView = findViewById(R.id.hkp);
        final RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.rdw);
        View view = this.rootView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: X.15v7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                int rawX;
                int rawY;
                MixListDialog mixListDialog = this.a;
                RelativeLayout relativeLayout2 = relativeLayout;
                if (motionEvent != null) {
                    rawX = (int) motionEvent.getRawX();
                    rawY = (int) motionEvent.getRawY();
                } else {
                    rawX = 0;
                    rawY = 0;
                }
                mixListDialog.isTouchPointInTitleView = mixListDialog.isTouchPointInView(relativeLayout2, rawX, rawY);
                return false;
            }
        });
        View view3 = this.rootView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
        } else {
            view2 = view3;
        }
        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.15v6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewFindViewById2 = this.a.findViewById(R.id.ehu);
                Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.FrameLayout");
                final BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById2);
                this.a.setMBehavior(bottomSheetBehaviorFrom);
                bottomSheetBehaviorFrom.setPeekHeight(viewFindViewById2.getHeight());
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
                final MixListDialog mixListDialog = this.a;
                bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.15v5
                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onSlide(View p0, float f) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        mixListDialog.setSlide(f);
                        if (!Float.isNaN(f)) {
                            mixListDialog.getClass();
                        }
                    }

                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onStateChanged(View p0, int i) {
                        BottomSheetBehavior<FrameLayout> mBehavior;
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        if (i != 1) {
                            if (i == 2) {
                                if (mixListDialog.getSlide() > -0.2f) {
                                    bottomSheetBehaviorFrom.setState(3);
                                    return;
                                } else {
                                    mixListDialog.dismiss("click_blank");
                                    return;
                                }
                            }
                            return;
                        }
                        if (mixListDialog.isCanDrag() || (mBehavior = mixListDialog.getMBehavior()) == null) {
                            return;
                        }
                        mBehavior.setState(3);
                    }
                });
            }
        });
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        getMixListDialogHolder().getClass();
        if (this.param.LJIIIIZZ) {
            C1699570uDg mix2BtnVM = getMix2BtnVM();
            Fragment owner = this.fragment;
            mix2BtnVM.getClass();
            Intrinsics.checkNotNullParameter(owner, "owner");
            mix2BtnVM.b.removeObservers(owner);
            mix2BtnVM.c.removeObservers(owner);
            mix2BtnVM.d.removeObservers(owner);
            mix2BtnVM.e.removeObservers(owner);
            mix2BtnVM.f.removeObservers(owner);
            C556810Lls c556810Lls = mix2BtnVM.a;
            if (c556810Lls != null) {
                c556810Lls.onCleared();
            }
            mix2BtnVM.a = null;
            mix2BtnVM.b.setValue(null);
            mix2BtnVM.c.setValue(null);
            mix2BtnVM.d.setValue(null);
            mix2BtnVM.e.setValue(null);
            mix2BtnVM.f.setValue(null);
        }
        String str = this.mDismissReason;
        if (str == null) {
            str = "click_blank";
        }
        EventBusWrapper.post(new C0YEP(false, str));
    }

    public final void init() {
        int screenHeight = UIUtils.getScreenHeight(getContext()) - UIUtils.getStatusBarHeight(getContext());
        Window window = getWindow();
        if (window != null) {
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            Window window2 = getWindow();
            Intrinsics.checkNotNull(window2);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.gravity = 80;
            Window window3 = getWindow();
            Intrinsics.checkNotNull(window3);
            window3.setAttributes(attributes);
            window.setWindowAnimations(R.style.__res_0x7f120918);
            setCanceledOnTouchOutside(true);
        }
        this.rootViewHeight = getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070845);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        Integer numJl1;
        LinearLayoutManager linearLayoutManager;
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_mix_recommend_mix2btn_MixListDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        MixListDialogHolder mixListDialogHolder = getMixListDialogHolder();
        mixListDialogHolder.LJFF.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        C556810Lls c556810Lls = mixListDialogHolder.LIZ().a;
        if (c556810Lls != null) {
            if (((ArrayList) c556810Lls.nl1()).size() == 1) {
                c556810Lls.qU(null);
            }
            Aweme value = mixListDialogHolder.LIZ().c.getValue();
            if (value != null && (mixInfo = value.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null && (numJl1 = c556810Lls.Jl1(mixStatisStruct.currentEpisode)) != null) {
                int iIntValue = numJl1.intValue();
                RecyclerView.LayoutManager layoutManager = mixListDialogHolder.LJFF.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    linearLayoutManager.scrollToPositionWithOffset(Math.max(iIntValue, 0), 0);
                }
            }
        }
        mixListDialogHolder.LJFF.stopScroll();
        C1699090uCu c1699090uCu = mixListDialogHolder.LJIIIIZZ;
        if (c1699090uCu != null) {
            c1699090uCu.r = mixListDialogHolder.LIZLLL.getContentsView();
        }
        this.mDismissReason = null;
        EventBusWrapper.post(new C0YEP(true, this.param.LJI));
    }

    public final void setCanScrollVertically(boolean z) {
        this.isCanScrollVertically = z;
    }

    public final void setContentsView(View view) {
        this.contentsView = view;
    }

    public final void setIssLatestHasMore(boolean z) {
        this.isLatestHasMore = z;
    }

    public final void setMBehavior(BottomSheetBehavior<FrameLayout> bottomSheetBehavior) {
        this.mBehavior = bottomSheetBehavior;
    }

    public final void setSlide(float f) {
        this.slide = f;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_mix_recommend_mix2btn_MixListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_mix_recommend_mix2btn_MixListDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_mix_recommend_mix2btn_MixListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_mix_recommend_mix2btn_MixListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BottomSheetDialog bottomSheetDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(bottomSheetDialog);
        }
        super.onStart();
    }

    public final void dismiss(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.mDismissReason = reason;
        dismiss();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_mix_recommend_mix2btn_MixListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_mix_recommend_mix2btn_MixListDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_mix_recommend_mix2btn_MixListDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_mix_recommend_mix2btn_MixListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_mix_recommend_mix2btn_MixListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getMixListDialogHolder().LJ);
        initView();
        init();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_mix_recommend_mix2btn_MixListDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_mix_recommend_mix2btn_MixListDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof BottomSheetDialog) || (bottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_mix_recommend_mix2btn_MixListDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_mix_recommend_mix2btn_MixListDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomSheetDialog));
        }
    }

    public final boolean isTouchPointInView(View view, int i, int i2) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        int measuredWidth = view.getMeasuredWidth() + i3;
        int measuredHeight = view.getMeasuredHeight() + i4;
        if (i2 < i4 || i2 > measuredHeight || i < i3 || i > measuredWidth) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MixListDialog(FragmentActivity activity, Fragment fragment, MixListDialogParam param) {
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.LJII) {
            i = R.style.__res_0x7f12033a;
        } else {
            i = R.style.__res_0x7f12091a;
        }
        super(activity, i);
        this.activity = activity;
        this.fragment = fragment;
        this.param = param;
        this.isLatestHasMore = true;
        this.isCanScrollVertically = true;
        this.mixListDialogHolder$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 551));
        this.mix2BtnVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 550));
        this.showCollectGuideRunnable = new Runnable() { // from class: X.0uEg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.isShowing()) {
                    Keva.getRepo("collect_guide").storeBoolean("collect_guide_key", true);
                    View viewFindViewById = this.a.findViewById(R.id.rc_);
                    if (viewFindViewById != null && viewFindViewById.isAttachedToWindow() && viewFindViewById != null) {
                        MixListDialog mixListDialog = this.a;
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewById.getRootView(), iArr);
                        int i2 = iArr[1];
                        DuxPopover.Builder builder = new DuxPopover.Builder(mixListDialog.getActivity());
                        builder.setBubbleText(C555070Lj4.LIZIZ(R.string.__res_0x7f115d27));
                        builder.setBgColor(C555070Lj4.LIZ(R.color.__res_0x7f0601d2));
                        builder.LJIJ = C555070Lj4.LIZ(R.color.ConstTextInverse);
                        builder.build().show(viewFindViewById, 48, true, 0.0f, 0, (-i2) - C23573095k.LIZLLL(4));
                    }
                }
            }
        };
    }
}

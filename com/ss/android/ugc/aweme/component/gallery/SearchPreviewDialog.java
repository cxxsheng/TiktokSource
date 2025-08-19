package com.ss.android.ugc.aweme.component.gallery;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C207603165m;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC784420Uj7;
import X.InterfaceC784470UjC;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.photodraweeview.OnPageSelectedListener;
import com.bytedance.photodraweeview.PhotoViewerDialog;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SearchPreviewDialog extends PhotoViewerDialog {
    public int currentIndexForMob;
    public final InterfaceC784420Uj7 dialogLifecycleCallback;
    public final InterfaceC784470UjC pageSelectedListener;
    public RecyclerView.LayoutManager savedLayoutManager;
    public String sessionId;

    @Override // com.bytedance.photodraweeview.PhotoViewerDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityLIZ = ContextExtKt.LIZ(context);
        if (activityLIZ != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activityLIZ) == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activityLIZ, 1);
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.bytedance.photodraweeview.PhotoViewerDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        getTransitionAdapter().onDestroy();
        try {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Activity activityLIZ = ContextExtKt.LIZ(context);
            if (activityLIZ != null) {
                ImmersionBar.with(activityLIZ, this).destroy();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com3.gal.SearchPreviewDialog", "dis", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        InterfaceC784420Uj7 interfaceC784420Uj7 = this.dialogLifecycleCallback;
        if (interfaceC784420Uj7 != null) {
            interfaceC784420Uj7.onDialogDismiss();
        }
        super.dismiss();
    }

    public final void onExitFullScreen() {
        C207603165m c207603165m;
        TransitionPagerAdapter<?> transitionAdapter = getTransitionAdapter();
        if ((transitionAdapter instanceof C207603165m) && (c207603165m = (C207603165m) transitionAdapter) != null) {
            Iterator it = ((LinkedHashMap) c207603165m.p).values().iterator();
            while (it.hasNext()) {
                ((Reference) it.next()).get();
            }
        }
        getPager().setLayoutManager(this.savedLayoutManager);
    }

    public final void onEnterFullScreen() {
        C207603165m c207603165m;
        TransitionPagerAdapter<?> transitionAdapter = getTransitionAdapter();
        if ((transitionAdapter instanceof C207603165m) && (c207603165m = (C207603165m) transitionAdapter) != null) {
            Iterator it = ((LinkedHashMap) c207603165m.p).values().iterator();
            while (it.hasNext()) {
                ((Reference) it.next()).get();
            }
        }
        this.savedLayoutManager = getPager().getLayoutManager();
        RecyclerView pager = getPager();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext()) { // from class: com.ss.android.ugc.aweme.component.gallery.SearchPreviewDialog.onEnterFullScreen.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }
        };
        linearLayoutManager.setOrientation(0);
        pager.setLayoutManager(linearLayoutManager);
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_component_gallery_SearchPreviewDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        this.currentIndexForMob = getCurrentPos();
        InterfaceC784420Uj7 interfaceC784420Uj7 = this.dialogLifecycleCallback;
        if (interfaceC784420Uj7 != null) {
            interfaceC784420Uj7.onDialogShow();
        }
        try {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Activity activityLIZ = ContextExtKt.LIZ(context);
            if (activityLIZ != null) {
                ImmersionBar immersionBarWith = ImmersionBar.with(activityLIZ, this);
                immersionBarWith.statusBarColor(R.color.Transparent);
                immersionBarWith.statusBarDarkFont(false);
                immersionBarWith.init();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com3.gal.SearchPreviewDialog", "s", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_component_gallery_SearchPreviewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(PhotoViewerDialog photoViewerDialog) {
        super.show();
        DialogLancet.injectIfEnable(photoViewerDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_component_gallery_SearchPreviewDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(PhotoViewerDialog photoViewerDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_component_gallery_SearchPreviewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(photoViewerDialog);
        C1254790ieI.LIZ(photoViewerDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_component_gallery_SearchPreviewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(PhotoViewerDialog photoViewerDialog) {
        Intrinsics.checkNotNull(photoViewerDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(photoViewerDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(photoViewerDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_component_gallery_SearchPreviewDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(photoViewerDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_component_gallery_SearchPreviewDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(PhotoViewerDialog photoViewerDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_component_gallery_SearchPreviewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(photoViewerDialog);
        } else {
            ModalEventMonitor.record(3, photoViewerDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_component_gallery_SearchPreviewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(photoViewerDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_component_gallery_SearchPreviewDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(PhotoViewerDialog photoViewerDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_component_gallery_SearchPreviewDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(photoViewerDialog);
        if (photoViewerDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((photoViewerDialog instanceof BottomSheetDialog) || (photoViewerDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (photoViewerDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(photoViewerDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(photoViewerDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_component_gallery_SearchPreviewDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(PhotoViewerDialog photoViewerDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_component_gallery_SearchPreviewDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(photoViewerDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((photoViewerDialog instanceof Dialog) && photoViewerDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(photoViewerDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (photoViewerDialog instanceof Dialog) && photoViewerDialog != null) {
                c2252541CzJ.LJIIIIZZ(photoViewerDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (photoViewerDialog instanceof Dialog) && photoViewerDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(photoViewerDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (photoViewerDialog instanceof Dialog) && photoViewerDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(photoViewerDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPreviewDialog(Context context, TransitionPagerAdapter<?> transitionAdapter, boolean z, int i, InterfaceC784420Uj7 interfaceC784420Uj7, final InterfaceC784470UjC interfaceC784470UjC) {
        super(context, transitionAdapter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transitionAdapter, "transitionAdapter");
        this.dialogLifecycleCallback = interfaceC784420Uj7;
        this.pageSelectedListener = interfaceC784470UjC;
        this.currentIndexForMob = -1;
        if (interfaceC784470UjC != null) {
            setOnPageSelectedListener(new OnPageSelectedListener() { // from class: X.0VlO
                @Override // com.bytedance.photodraweeview.OnPageSelectedListener
                public final void onPageUnselected(int i2) {
                    OnPageSelectedListener.DefaultImpls.onPageUnselected(this, i2);
                }

                @Override // com.bytedance.photodraweeview.OnPageSelectedListener
                public final void onPageSelected(int i2) {
                    interfaceC784470UjC.onPageSelected(i2);
                }

                @Override // com.bytedance.photodraweeview.OnPageSelectedListener
                public final void onPageSelected(int i2, boolean z2) {
                    OnPageSelectedListener.DefaultImpls.onPageSelected(this, i2, z2);
                }
            });
        }
        if (z) {
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(i);
            imageView.setContentDescription("关闭");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1821));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.leftMargin = DimensUtilKt.LIZ(12);
            layoutParams.topMargin = DimensUtilKt.LIZ(54);
            FrameLayout rootContainer = getRootContainer();
            if (rootContainer != null) {
                rootContainer.addView(imageView, layoutParams);
            }
        }
        setDismissAnimationType(1);
    }
}

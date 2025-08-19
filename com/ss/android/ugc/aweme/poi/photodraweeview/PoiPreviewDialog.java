package com.ss.android.ugc.aweme.poi.photodraweeview;

import X.AnonymousClass1664;
import X.C1002310c54;
import X.C1254790ieI;
import X.C165W;
import X.C16GJ;
import X.C1865307Ce;
import X.C207593165c;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C790550Ut0;
import X.C811330VlQ;
import X.InterfaceC811340VlR;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS30S0100000_42;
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
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.photodraweeview.PhotoViewerDialog;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.bytedance.scene.Scene;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class PoiPreviewDialog extends PhotoViewerDialog {
    public static final C811330VlQ Companion = new Object() { // from class: X.0VlQ
    };
    public int currentIndexForMob;
    public final InterfaceC811340VlR dialogLifecycleCallback;
    public boolean enableEnterAlbumPage;
    public boolean enableLooperPageSelected;
    public boolean hasEnterPoiAlbum;
    public final C16GJ jsEventSubscriber;
    public long lastTimeEnterAlbumPage;
    public AnonymousClass1664 onPoiPageSelectedListener;
    public final C790550Ut0 perfMonitor;
    public RecyclerView.LayoutManager savedLayoutManager;
    public String sessionId;

    @Override // com.bytedance.photodraweeview.PhotoViewerDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean getEnableEnterAlbumPage() {
        return this.enableEnterAlbumPage;
    }

    public final boolean getEnableLooperPageSelected() {
        return this.enableLooperPageSelected;
    }

    public final AnonymousClass1664 getOnPoiPageSelectedListener() {
        return this.onPoiPageSelectedListener;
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

    public final void onExitFullScreen() {
        C165W c165w;
        TransitionPagerAdapter<?> transitionAdapter = getTransitionAdapter();
        if ((transitionAdapter instanceof C165W) && (c165w = (C165W) transitionAdapter) != null) {
            Iterator it = ((LinkedHashMap) c165w.w).values().iterator();
            while (it.hasNext()) {
                C207593165c c207593165c = (C207593165c) ((Reference) it.next()).get();
                if (c207593165c != null) {
                    c207593165c.i2();
                }
            }
        }
        getPager().setLayoutManager(this.savedLayoutManager);
    }

    public final void onEnterFullScreen() {
        C165W c165w;
        TransitionPagerAdapter<?> transitionAdapter = getTransitionAdapter();
        if ((transitionAdapter instanceof C165W) && (c165w = (C165W) transitionAdapter) != null) {
            Iterator it = ((LinkedHashMap) c165w.w).values().iterator();
            while (it.hasNext()) {
                C207593165c c207593165c = (C207593165c) ((Reference) it.next()).get();
                if (c207593165c != null) {
                    c207593165c.h2();
                }
            }
        }
        this.savedLayoutManager = getPager().getLayoutManager();
        RecyclerView pager = getPager();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext()) { // from class: com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog.onEnterFullScreen.1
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
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiPreviewDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        this.currentIndexForMob = getCurrentPos();
        C790550Ut0 c790550Ut0 = this.perfMonitor;
        if (c790550Ut0 != null) {
            c790550Ut0.LIZ("dialog_show");
        }
        InterfaceC811340VlR interfaceC811340VlR = this.dialogLifecycleCallback;
        if (interfaceC811340VlR != null) {
            interfaceC811340VlR.onDialogShow();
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
            EventCenter.registerJsEventSubscriber("pdp_head_image_on_tab_change", this.jsEventSubscriber);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.poi93", "s", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    @Override // com.bytedance.photodraweeview.PhotoViewerDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Long l;
        getTransitionAdapter().onDestroy();
        C790550Ut0 c790550Ut0 = this.perfMonitor;
        if (c790550Ut0 != null && !c790550Ut0.LJI) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, c790550Ut0.LIZ);
            eventMapBuilderNewBuilder.appendParam("time_duration", String.valueOf(jCurrentTimeMillis - c790550Ut0.LIZLLL));
            Iterator it = ((ArrayList) c790550Ut0.LIZJ).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!Intrinsics.areEqual(str, "monitor_start") && (l = (Long) ((LinkedHashMap) c790550Ut0.LJ).get(str)) != null) {
                    eventMapBuilderNewBuilder.appendParam(str, l.longValue() - c790550Ut0.LIZLLL);
                }
            }
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("poi_image_preview_duration", mapBuilder);
            c790550Ut0.LJI = true;
        }
        try {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Activity activityLIZ = ContextExtKt.LIZ(context);
            if (activityLIZ != null) {
                ImmersionBar.with(activityLIZ, this).destroy();
            }
            EventCenter.unregisterJsEventSubscriber("pdp_head_image_on_tab_change", this.jsEventSubscriber);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.poi93", "dis", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        InterfaceC811340VlR interfaceC811340VlR = this.dialogLifecycleCallback;
        if (interfaceC811340VlR != null) {
            interfaceC811340VlR.onDialogDismiss();
        }
        super.dismiss();
    }

    public final void setEnableEnterAlbumPage(boolean z) {
        this.enableEnterAlbumPage = z;
    }

    public final void setEnableLooperPageSelected(boolean z) {
        this.enableLooperPageSelected = z;
    }

    public final void setOnPoiPageSelectedListener(AnonymousClass1664 anonymousClass1664) {
        this.onPoiPageSelectedListener = anonymousClass1664;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiPreviewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(PhotoViewerDialog photoViewerDialog) {
        super.show();
        DialogLancet.injectIfEnable(photoViewerDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiPreviewDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(PhotoViewerDialog photoViewerDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiPreviewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(photoViewerDialog);
        C1254790ieI.LIZ(photoViewerDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiPreviewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(PhotoViewerDialog photoViewerDialog) {
        Intrinsics.checkNotNull(photoViewerDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(photoViewerDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(photoViewerDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiPreviewDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(photoViewerDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiPreviewDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(PhotoViewerDialog photoViewerDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiPreviewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(photoViewerDialog);
        } else {
            ModalEventMonitor.record(3, photoViewerDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiPreviewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(photoViewerDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiPreviewDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(PhotoViewerDialog photoViewerDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiPreviewDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(photoViewerDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiPreviewDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(PhotoViewerDialog photoViewerDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_photodraweeview_PoiPreviewDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(photoViewerDialog);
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
    /* JADX WARN: Type inference failed for: r0v5, types: [X.16GJ] */
    public PoiPreviewDialog(Context context, final TransitionPagerAdapter<?> transitionAdapter, boolean z, int i, C790550Ut0 c790550Ut0, InterfaceC811340VlR interfaceC811340VlR) {
        super(context, transitionAdapter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transitionAdapter, "transitionAdapter");
        this.perfMonitor = c790550Ut0;
        this.dialogLifecycleCallback = interfaceC811340VlR;
        this.currentIndexForMob = -1;
        getPager().addOnScrollListener(new ASListenerS30S0100000_42(this, 14));
        if (z) {
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(i);
            imageView.setContentDescription("关闭");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3387));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.leftMargin = DimensUtilKt.LIZ(16);
            layoutParams.topMargin = DimensUtilKt.LIZ(60);
            FrameLayout rootContainer = getRootContainer();
            if (rootContainer != null) {
                rootContainer.addView(imageView, layoutParams);
            }
        }
        setDismissAnimationType(1);
        this.jsEventSubscriber = new JsEventSubscriber() { // from class: X.16GJ
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                XReadableMap params;
                int iOptInt;
                RecyclerView pager;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "pdp_head_image_on_tab_change") && (params = jsEvent.getParams()) != null && (iOptInt = XCollectionsKt.optInt(params, "select_image_index", 0)) >= 0 && iOptInt < transitionAdapter.getItemCount() && (pager = this.getPager()) != null) {
                    pager.scrollToPosition(iOptInt);
                }
            }
        };
    }
}

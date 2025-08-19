package com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.popupwindow;

import X.C0XNL;
import X.C1068940doX;
import X.C16EX;
import X.C2227308hI;
import X.C2247931Crs;
import X.C681840Qi3;
import X.InterfaceC856300Xbl;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.ImageFilterAnchorDetailPageModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import defpackage.v2;
import java.io.Serializable;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class ImageFilterPanelDialogFragment extends BottomSheetDialogFragment implements InterfaceC856300Xbl, SceneInterface {
    public static final C2247931Crs Companion = new Object() { // from class: X.1Crs
    };
    public Aweme aweme;
    public boolean fragmentHasAdd;
    public BottomSheetBehavior<View> mBottomSheetBehavior;
    public FragmentManager mFragmentManager;
    public View rootView;
    public String selectedFilterId;
    public final Lazy filterName$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 594));
    public final Lazy userFilterTotal$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 596));
    public final Lazy originImage$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 595));
    public final Lazy filterImage$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 593));
    public final Lazy confirm$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 592));
    public final Lazy cancel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 591));

    @Override // X.InterfaceC856300Xbl
    public void dismissPopView() {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/tools/external/anchor/imagefilter/popupwindow/ImageFilterPanelDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ImageFilterPanelDialogFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        unRegisterEventBus();
    }

    private final ImageView getCancel() {
        Object value = this.cancel$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final Button getConfirm() {
        Object value = this.confirm$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Button) value;
    }

    private final SmartImageView getFilterImage() {
        Object value = this.filterImage$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    private final DmtTextView getFilterName() {
        Object value = this.filterName$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    private final SmartImageView getOriginImage() {
        Object value = this.originImage$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    private final DmtTextView getUserFilterTotal() {
        Object value = this.userFilterTotal$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    private final void registerEventBus() {
        EventBus eventBus = EventBus.getDefault();
        if (!eventBus.isRegistered(this)) {
            eventBus.register(this);
        }
    }

    private final void unRegisterEventBus() {
        EventBus eventBus = EventBus.getDefault();
        if (eventBus.isRegistered(this)) {
            eventBus.unregister(this);
        }
    }

    @Override // X.InterfaceC856300Xbl
    public View getRootView() {
        View view = this.rootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        PhotosService.LIZIZ.LJJLIIIJILLIZJL("focus", false);
    }

    private final void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getConfirm(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.popupwindow.ImageFilterPanelDialogFragment.initListener.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                String groupIdForMob;
                FragmentActivity activity = ImageFilterPanelDialogFragment.this.getActivity();
                String simpleName = null;
                if (activity != null) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    IExternalService.Companion companion = IExternalService.Companion;
                    companion.asyncSpi(null).execute(new ALambdaS135S1100000_9(ImageFilterPanelDialogFragment.this, string, 53));
                    if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
                        Creation creation = CreationDslKt.creation(new ALambdaS135S1100000_9(ImageFilterPanelDialogFragment.this, string, 55));
                        IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).composerService();
                        AlbumComposer album = creation.getAlbum();
                        Intrinsics.checkNotNull(album);
                        iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
                    } else {
                        C681840Qi3 c681840Qi3 = new C681840Qi3(0);
                        c681840Qi3.LIZIZ = string;
                        c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_MULTI_PHOTO);
                        c681840Qi3.LIZJ = "photo_filter_anchor";
                        c681840Qi3.LIZLLL = "homepage_hot";
                        Aweme aweme = ImageFilterPanelDialogFragment.this.aweme;
                        if (aweme != null) {
                            groupIdForMob = aweme.getGroupIdForMob();
                        } else {
                            groupIdForMob = null;
                        }
                        c681840Qi3.LJ = groupIdForMob;
                        c681840Qi3.LIZIZ = string;
                        c681840Qi3.LJIIL(ImageFilterPanelDialogFragment.this.getResources().getString(R.string.__res_0x7f112218));
                        c681840Qi3.LJIJJLI("");
                        c681840Qi3.LJIJ("");
                        c681840Qi3.LJFF(1, 35);
                        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
                        bundleLIZLLL.putString("image_filter_id_from_external", ImageFilterPanelDialogFragment.this.selectedFilterId);
                        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).albumService().startChooseMediaActivity(activity, bundleLIZLLL);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.an.imagefilter.pop12.ImageFilterPanelDialogFragment$initListener$1", "com_ss_android_ugc_aweme_tools_external_anchor_imagefilter_popupwindow_ImageFilterPanelDialogFragment$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCancel(), new ACListenerS40S0100000_2(this, 4215));
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("filter_layer_page_show", C1068940doX.LIZIZ(this.aweme), "com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.popupwindow.ImageFilterPanelDialogFragment", "com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.popupwindow.ImageFilterPanelDialogFragment", "onResume", "()V", "0");
        PhotosService.LIZIZ.LJJLIIIJILLIZJL("focus", true);
    }

    private final void initData() {
        Serializable serializable;
        Aweme aweme;
        ImageFilterAnchorDetailPageModel imageFilterAnchorDetailPageModel;
        Bundle arguments = getArguments();
        Serializable serializable2 = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("filter_detail_info");
        } else {
            serializable = null;
        }
        if ((serializable instanceof ImageFilterAnchorDetailPageModel) && (imageFilterAnchorDetailPageModel = (ImageFilterAnchorDetailPageModel) serializable) != null) {
            getFilterName().setText(imageFilterAnchorDetailPageModel.getTitle());
            getUserFilterTotal().setText(imageFilterAnchorDetailPageModel.getUsageAmount());
            C1068940doX.LIZ(getOriginImage());
            C1068940doX.LIZ(getFilterImage());
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(imageFilterAnchorDetailPageModel.getBeforeFilter()));
            ScaleType scaleType = ScaleType.CENTER_CROP;
            lightenImageRequestBuilderLoad.actualImageScaleType(scaleType);
            lightenImageRequestBuilderLoad.into(getOriginImage());
            lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f081603);
            lightenImageRequestBuilderLoad.display();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(imageFilterAnchorDetailPageModel.getAfterFilter()));
            lightenImageRequestBuilderLoad2.actualImageScaleType(scaleType);
            lightenImageRequestBuilderLoad2.into(getFilterImage());
            lightenImageRequestBuilderLoad2.placeholder(R.drawable.__res_0x7f081603);
            lightenImageRequestBuilderLoad2.display();
            this.selectedFilterId = imageFilterAnchorDetailPageModel.getFilterId();
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable2 = arguments2.getSerializable("aweme");
        }
        if ((serializable2 instanceof Aweme) && (aweme = (Aweme) serializable2) != null) {
            this.aweme = aweme;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        registerEventBus();
        setStyle(0, R.style.__res_0x7f120377);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C16EX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 2) {
            dismiss();
        }
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
        }
        setTransparentStatusBar(dialogOnCreateDialog.getWindow());
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initData();
        initListener();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d087b, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

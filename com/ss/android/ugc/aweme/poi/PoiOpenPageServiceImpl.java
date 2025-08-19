package com.ss.android.ugc.aweme.poi;

import X.C01YF;
import X.C041T;
import X.C08HP;
import X.C1025120cfr;
import X.C1489200okN;
import X.C1540170q4a;
import X.C160R;
import X.C167H;
import X.C168A;
import X.C16BC;
import X.C16MC;
import X.C1756200vh1;
import X.C1913910znO;
import X.C19XY;
import X.C207613165w;
import X.C2305621F6n;
import X.InterfaceC1914010znY;
import Y.ADListenerS722S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.service.popup.PopupFragmentConfig;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.locallife.service.LocalLifePdpService;
import com.bytedance.locallife.service.LocalLifeService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.PoiCouponInputActivity;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.poi.bullet.MultiPoiPopupFragment;
import com.ss.android.ugc.aweme.poi.common.optimization.WholeProcessOptimizationWrapper;
import com.ss.android.ugc.aweme.poi.live.ui.LivePoiDialogForAnchor;
import com.ss.android.ugc.aweme.poi.live.ui.LivePoiInfoDialogForAudience;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetailModalView;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiSchema;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.rate.ui.PoiRateUploadVideoSuccessDialog;
import com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.poi.settings.GoodsAnchorSetting;
import com.ss.android.ugc.aweme.poi.ui.coupon.GotCouponDialog;
import com.ss.android.ugc.aweme.poi.ui.feed.PoiDeleteUserRateDialog;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.trade.goods.GoodsDetailRouterInterceptor;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes38.dex */
public final class PoiOpenPageServiceImpl implements IPoiOpenPageService {
    public static volatile PoiOpenPageServiceImpl LIZ;

    public static PoiOpenPageServiceImpl LJIIL() {
        if (LIZ == null) {
            synchronized (PoiOpenPageServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PoiOpenPageServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService
    public final void LJ() {
    }

    public static IPoiOpenPageService LJIIJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiOpenPageService.class, false);
        if (serviceFromMap != null) {
            return (IPoiOpenPageService) serviceFromMap;
        }
        return LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService
    public final boolean LIZJ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return C2305621F6n.LIZIZ(uri);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService
    public final void LJIIIIZZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PoiRateUploadVideoSuccessDialog(context));
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) PoiCouponInputActivity.class);
        intent.putExtra("from_page", 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService
    public final void openUrl(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        C207613165w.LJFF(context, str, "collection_poi", "");
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService
    public final void LJIIJ(Activity activity, String awemeId, String rateId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(rateId, "rateId");
        PoiDeleteUserRateDialog.Companion.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PoiDeleteUserRateDialog(activity, awemeId, rateId, null));
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService
    public final boolean LJFF(Context context, String str, final C16BC c16bc) {
        final FragmentActivity fragmentActivity;
        Object obj;
        Bundle bundle = new Bundle();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNull(uri);
            PopupFragmentConfig popupFragmentConfig = new PopupFragmentConfig("default_bid", uri, bundle, fragmentActivity);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = c16bc.LIZ();
            try {
                C1540170q4a c1540170q4a = AbsPopupFragment.Companion;
                C168A c168a = new C168A();
                c1540170q4a.getClass();
                AbsPopupFragment absPopupFragmentLIZ = C1540170q4a.LIZ(popupFragmentConfig, c168a, MultiPoiPopupFragment.class);
                absPopupFragmentLIZ.addPopupDragCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.168D
                    @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                    public final void onSlide(View bottomSheet, float f) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    }

                    @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                    public final void onBottomSheetDismissed() {
                        InterfaceC1914730zoi interfaceC1914730zoi;
                        if (GoodsAnchorSetting.LIZ()) {
                            if (booleanRef.element && (interfaceC1914730zoi = c16bc) != null) {
                                interfaceC1914730zoi.LIZJ();
                            }
                            C1488550ojK.LIZ = false;
                        } else {
                            InterceptVideoPlayImpl.LIZJ().LIZIZ(false, "", "LocalLifeGoodsAnchor", fragmentActivity, false, false, null);
                        }
                        DialogShowingManager.Companion.getInstance(fragmentActivity).setPoiPopupFragmentShowing(false);
                        PhotosScaleService.INSTANCE.LJ(false, PhotoScaleScene.POI, fragmentActivity.hashCode());
                    }

                    @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                    public final void onStateChanged(View bottomSheet, int i) {
                        boolean zLIZ;
                        InterfaceC1914730zoi interfaceC1914730zoi;
                        InterfaceC1914730zoi interfaceC1914730zoi2;
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        if (i != 3) {
                            if (i != 4 && i != 5) {
                                return;
                            }
                            if (GoodsAnchorSetting.LIZ()) {
                                if (booleanRef.element && (interfaceC1914730zoi2 = c16bc) != null) {
                                    interfaceC1914730zoi2.LIZJ();
                                }
                                C1488550ojK.LIZ = false;
                            } else {
                                InterceptVideoPlayImpl.LIZJ().LIZIZ(false, "", "LocalLifeGoodsAnchor", fragmentActivity, false, false, null);
                            }
                            DialogShowingManager.Companion.getInstance(fragmentActivity).setPoiPopupFragmentShowing(false);
                            if (i != 5) {
                                return;
                            }
                            PhotosScaleService.INSTANCE.LJ(false, PhotoScaleScene.POI, fragmentActivity.hashCode());
                            return;
                        }
                        if (GoodsAnchorSetting.LIZ()) {
                            Ref.BooleanRef booleanRef2 = booleanRef;
                            InterfaceC1914730zoi interfaceC1914730zoi3 = c16bc;
                            if (interfaceC1914730zoi3 != null) {
                                zLIZ = interfaceC1914730zoi3.LIZ();
                            } else {
                                zLIZ = booleanRef2.element;
                            }
                            booleanRef2.element = zLIZ;
                            if (booleanRef.element && (interfaceC1914730zoi = c16bc) != null) {
                                interfaceC1914730zoi.LIZIZ();
                            }
                            C1488550ojK.LIZ = true;
                            return;
                        }
                        InterceptVideoPlayImpl.LIZJ().LIZIZ(true, "", "LocalLifeGoodsAnchor", fragmentActivity, false, false, null);
                    }
                });
                absPopupFragmentLIZ.show(fragmentActivity.getSupportFragmentManager(), "BulletPopUp");
                DialogShowingManager.Companion.getInstance(fragmentActivity).setPoiPopupFragmentShowing(true);
                PhotosScaleService.INSTANCE.LJ(true, PhotoScaleScene.POI, fragmentActivity.hashCode());
                Result.m1866constructorimpl(absPopupFragmentLIZ);
                obj = absPopupFragmentLIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.poi9", "sgoopop1upfrnores9vi", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            return Result.m1873isSuccessimpl(obj);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService
    public final void showPoiInfoDialogForAudience(Context context, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        C08HP.LIZ("showPoiInfoDialogForAudience");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LivePoiInfoDialogForAudience(context, str, str2, str3));
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService
    public final void showManagePoiDialog(Context context, boolean z, long j, DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        C08HP.LIZ("showManagePoiDialog");
        C1489200okN.LIZ.getClass();
        LivePoiDialogForAnchor livePoiDialogForAnchor = new LivePoiDialogForAnchor(context, C1489200okN.LIZJ, z, j);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(livePoiDialogForAnchor, new ADListenerS722S0100000_42(onDismissListener, 15));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(livePoiDialogForAnchor);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService
    public final void LJII(FragmentActivity context, PoiStruct poiStruct, PoiBundle arg, VideoItemParams videoItemParams) {
        PoiSchema schema;
        Aweme aweme;
        PoiStruct poiStruct2;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        C1025120cfr c1025120cfr;
        float size;
        PoiExtJsonStruct poiExtJsonStruct2;
        PoiItemExtStruct poiItemExtStruct2;
        PoiItemAnchorInfo poiItemAnchorInfo2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arg, "arg");
        String aid = null;
        if (poiStruct != null && (poiExtJsonStruct2 = poiStruct.poiJsonStruct) != null && (poiItemExtStruct2 = poiExtJsonStruct2.getPoiItemExtStruct()) != null && (poiItemAnchorInfo2 = poiItemExtStruct2.getPoiItemAnchorInfo()) != null) {
            schema = poiItemAnchorInfo2.getSchema();
        } else {
            schema = null;
        }
        int style = 0;
        if ((videoItemParams instanceof VideoItemParams) && (context instanceof FragmentActivity) && (aweme = videoItemParams.getAweme()) != null && (poiStruct2 = aweme.getPoiStruct()) != null && (poiExtJsonStruct = poiStruct2.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null && poiItemAnchorInfo.getModalView() != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.getActivity() != null && c1025120cfr.isAdded()) {
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class);
            IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
            if (iPoiServiceLLJJJJLIIL != null) {
                C1913910znO c1913910znO = new C1913910znO();
                PoiDetailModalView modalView = poiItemAnchorInfo.getModalView();
                if (modalView != null) {
                    style = modalView.getStyle();
                }
                c1913910znO.LIZ = style;
                PoiDetailModalView modalView2 = poiItemAnchorInfo.getModalView();
                if (modalView2 != null) {
                    size = modalView2.getSize();
                } else {
                    size = 0.0f;
                }
                c1913910znO.LIZJ = size;
                Aweme aweme2 = videoItemParams.getAweme();
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                }
                c1913910znO.LIZLLL = aid;
                c1913910znO.LJ = new C19XY(videoItemParams, feedItemFragmentVM);
                c1913910znO.LJFF = new C16BC(videoItemParams);
                if (iPoiServiceLLJJJJLIIL.LLII(context, arg, c1913910znO.LIZ(), "")) {
                    ALog.d("PoiOpenPageService", "canJumpQuickPoiPage success");
                    return;
                }
            }
        }
        if (schema != null && !TextUtils.isEmpty(schema.getOpenUrl()) && schema.getType() == 1) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, schema.getOpenUrl());
            smartRouteBuildRoute.withParam("poi_bundle", arg);
            smartRouteBuildRoute.open();
        } else {
            SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(context, "//poi/detail");
            smartRouteBuildRoute2.withParam("poi_bundle", arg);
            smartRouteBuildRoute2.open();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService
    public final GotCouponDialog LJIIIZ(Activity activity, String str, CouponInfo couponInfo, PoiStruct poiStruct, ADListenerS722S0100000_42 listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        Intrinsics.checkNotNullParameter(listener, "listener");
        GotCouponDialog gotCouponDialog = new GotCouponDialog(activity);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(gotCouponDialog, listener);
        gotCouponDialog.show(new C160R(str, couponInfo, poiStruct));
        return gotCouponDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService
    public final void LIZIZ(Context context, String str, C16MC listener, Object obj, InterfaceC1914010znY interfaceC1914010znY) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (C041T.LIZ(str) && context != null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = str;
            try {
                objCreateFailure = Uri.parse(str);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.poi9", "spoitra23gooancdi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Uri uri = (Uri) objCreateFailure;
            if (uri != null) {
                String strLIZJ = C167H.LIZJ();
                GoodsDetailRouterInterceptor.Companion.LIZIZ(uri, strLIZJ, new ALambdaS915S0100000_31(objectRef, (Ref.ObjectRef<LatchOptions.ScriptContentLoader.Source>) 189));
                WholeProcessOptimizationWrapper.LIZ.LJ(uri);
                if ((context instanceof FragmentActivity) && (obj instanceof VideoItemParams)) {
                    IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    boolean zLIZLLL = iPadMultiScreenDelegate.LIZLLL(DuxWindowAdaptManager.LJI(null).LIZJ, DuxWindowAdaptManager.LJI(null).LIZLLL);
                    if (C01YF.LIZ() && zLIZLLL && (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() || IPadCommonServiceDelegate.INSTANCE.isPad())) {
                        LocalLifeService.LIZIZ().LJIIL();
                        LocalLifePdpService.LIZ.LJIIIZ(context, uri, strLIZJ);
                    } else {
                        LocalLifeService.LIZIZ().LJIIL();
                        LocalLifePdpService.LIZ.LJIIIIZZ(context, uri, null, obj, strLIZJ, interfaceC1914010znY, listener);
                    }
                    PhotosScaleService.INSTANCE.LJ(true, PhotoScaleScene.POI, context.hashCode());
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService
    public final boolean LJI(Context context, String str, final C19XY heightChangeListener, final C16BC c16bc, String str2) {
        final FragmentActivity fragmentActivity;
        Object objCreateFailure;
        Object objCreateFailure2;
        double d;
        Intrinsics.checkNotNullParameter(heightChangeListener, "heightChangeListener");
        Bundle bundle = new Bundle();
        Object obj = null;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        int statusBarHeight = 0;
        if (fragmentActivity == null) {
            return false;
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNull(uri);
        final PopupFragmentConfig popupFragmentConfig = new PopupFragmentConfig("default_bid", uri, bundle, fragmentActivity);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = c16bc.LIZ();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        try {
            C1540170q4a c1540170q4a = AbsPopupFragment.Companion;
            C168A c168a = new C168A();
            c1540170q4a.getClass();
            AbsPopupFragment absPopupFragmentLIZ = C1540170q4a.LIZ(popupFragmentConfig, c168a, MultiPoiPopupFragment.class);
            String queryParameter = uri.getQueryParameter("exclude_statusbar");
            try {
                String queryParameter2 = uri.getQueryParameter("exclude_offset");
                if (queryParameter2 != null) {
                    d = Double.parseDouble(queryParameter2);
                } else {
                    d = 0.0d;
                }
                objCreateFailure2 = Integer.valueOf(UnitUtils.dp2px(d));
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.poi9", "sgoopop1upfr", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                obj = objCreateFailure2;
            }
            Integer num = (Integer) obj;
            if (num != null) {
                statusBarHeight = num.intValue();
            }
            if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION)) {
                statusBarHeight += ScreenUtils.getStatusBarHeight();
            }
            final float height = popupFragmentConfig.getHeight() - statusBarHeight;
            absPopupFragmentLIZ.addPopupDragCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.168C
                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onBottomSheetDismissed() {
                    InterfaceC1914730zoi interfaceC1914730zoi;
                    if (booleanRef2.element) {
                        return;
                    }
                    if (GoodsAnchorSetting.LIZ()) {
                        if (booleanRef.element && (interfaceC1914730zoi = c16bc) != null) {
                            interfaceC1914730zoi.LIZJ();
                        }
                        C1488550ojK.LIZ = false;
                    } else {
                        InterceptVideoPlayImpl.LIZJ().LIZIZ(false, "", "LocalLifeGoodsAnchor", fragmentActivity, false, false, null);
                    }
                    DialogShowingManager.Companion.getInstance(fragmentActivity).setPoiPopupFragmentShowing(false);
                    PhotosScaleService.INSTANCE.LJ(false, PhotoScaleScene.POI, fragmentActivity.hashCode());
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onEnterInProgressUpdate(float f) {
                    float f2 = height;
                    heightChangeListener.onShowHeightChange(f * f2, f2);
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onExitOutProgressUpdate(float f) {
                    if (booleanRef2.element) {
                        return;
                    }
                    float f2 = height;
                    heightChangeListener.onShowHeightChange((1 - f) * f2, f2);
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View bottomSheet, float f) {
                    float screenHeight;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    boolean z = true;
                    if (f > 0.0f) {
                        screenHeight = height + ((popupFragmentConfig.getScreenHeight() - height) * f);
                    } else {
                        screenHeight = height * (1 + f);
                    }
                    Ref.BooleanRef booleanRef3 = booleanRef2;
                    if (screenHeight != 0.0f) {
                        z = false;
                    }
                    booleanRef3.element = z;
                    heightChangeListener.onShowHeightChange(screenHeight, height);
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    boolean zLIZ;
                    InterfaceC1914730zoi interfaceC1914730zoi;
                    InterfaceC1914730zoi interfaceC1914730zoi2;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i != 3) {
                        if (i != 4 && i != 5) {
                            return;
                        }
                        if (GoodsAnchorSetting.LIZ()) {
                            if (booleanRef.element && (interfaceC1914730zoi2 = c16bc) != null) {
                                interfaceC1914730zoi2.LIZJ();
                            }
                            C1488550ojK.LIZ = false;
                        } else {
                            InterceptVideoPlayImpl.LIZJ().LIZIZ(false, "", "LocalLifeGoodsAnchor", fragmentActivity, false, false, null);
                        }
                        DialogShowingManager.Companion.getInstance(fragmentActivity).setPoiPopupFragmentShowing(false);
                        if (i != 5) {
                            return;
                        }
                        PhotosScaleService.INSTANCE.LJ(false, PhotoScaleScene.POI, fragmentActivity.hashCode());
                        return;
                    }
                    if (GoodsAnchorSetting.LIZ()) {
                        Ref.BooleanRef booleanRef3 = booleanRef;
                        InterfaceC1914730zoi interfaceC1914730zoi3 = c16bc;
                        if (interfaceC1914730zoi3 != null) {
                            zLIZ = interfaceC1914730zoi3.LIZ();
                        } else {
                            zLIZ = booleanRef3.element;
                        }
                        booleanRef3.element = zLIZ;
                        if (booleanRef.element && (interfaceC1914730zoi = c16bc) != null) {
                            interfaceC1914730zoi.LIZIZ();
                        }
                        C1488550ojK.LIZ = true;
                        return;
                    }
                    InterceptVideoPlayImpl.LIZJ().LIZIZ(true, "", "LocalLifeGoodsAnchor", fragmentActivity, false, false, null);
                }
            });
            absPopupFragmentLIZ.show(fragmentActivity.getSupportFragmentManager(), "BulletPopUp");
            DialogShowingManager.Companion.getInstance(fragmentActivity).setPoiPopupFragmentShowing(true);
            PhotosScaleService.INSTANCE.LJ(true, PhotoScaleScene.POI, fragmentActivity.hashCode());
            ((HashMap) C1756200vh1.LIZ).put(str2, absPopupFragmentLIZ);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.poi9", "sgoopop1upfr", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1873isSuccessimpl(objCreateFailure);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(49:46|(1:50)|51|(1:53)|54|(1:56)|(1:58)|(1:60)|(1:62)(1:71)|63|(1:65)(1:70)|66|(1:68)|69|188|72|(1:74)(1:76)|75|79|(1:81)|82|(1:84)(1:177)|85|(1:87)|88|(1:176)(1:92)|93|(1:95)(1:175)|96|(1:98)(1:174)|99|(1:101)|102|(1:104)|105|(1:107)(18:142|(1:144)(1:149)|145|(3:(2:194|150)|151|154)|(2:156|(3:(2:186|159)|160|163))(2:164|(3:(2:190|167)|168|171))|(1:173)|109|(4:115|(1:141)(1:119)|120|(1:140)(1:124))|(1:126)(1:139)|127|(1:133)|134|(1:136)(1:138)|137|196|178|181|182)|108|109|(4:111|113|115|(4:117|141|120|(2:122|140)(0))(0))|(0)(0)|127|(3:129|131|133)(2:131|133)|134|(0)(0)|137|196|178|181|182) */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x048e, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x048f, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, "c.s.a.u.aw.p.poi9", "spoipopfr", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r5 = kotlin.ResultKt.createFailure(r3);
        kotlin.Result.m1866constructorimpl(r5);
        r5 = r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04a1 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0092  */
    @Override // com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(android.content.Context r31, com.ss.android.ugc.aweme.feed.model.AnchorInfo r32, com.ss.android.ugc.aweme.feed.model.Aweme r33, final com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener r34, final X.InterfaceC1914730zoi r35, java.lang.Boolean r36, java.util.Map<java.lang.String, java.lang.String> r37, java.lang.String r38, java.lang.String r39, java.lang.Long r40, java.lang.Long r41, boolean r42, androidx.fragment.app.Fragment r43) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1187
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.PoiOpenPageServiceImpl.LIZLLL(android.content.Context, com.ss.android.ugc.aweme.feed.model.AnchorInfo, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener, X.0zoi, java.lang.Boolean, java.util.Map, java.lang.String, java.lang.String, java.lang.Long, java.lang.Long, boolean, androidx.fragment.app.Fragment):boolean");
    }
}

package com.bytedance.ies.bullet.service.popup.ui;

import X.AbstractC1540160q4Z;
import X.C1068203zp;
import X.C1535000pwF;
import X.C1540090q4S;
import X.C1540140q4X;
import X.C1540170q4a;
import X.C1540190q4c;
import X.C1540210q4e;
import X.C1540220q4f;
import X.C827750WSk;
import X.InterfaceC827760WSl;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS189S0100000_1;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.CacheItem;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.ies.bullet.service.base.IBulletPopupFragment;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import com.bytedance.ies.bullet.service.base.IRouterAbilityProvider;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.popup.PopUpService;
import com.bytedance.ies.bullet.service.popup.PopupFragmentConfig;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.bullet.service.popup.ui.AnimController;
import com.bytedance.ies.bullet.service.router.RouterService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.PopupTriggerType;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS347S0300000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public class AbsPopupFragment extends AppCompatDialogFragment implements IBulletPopupFragment, IRouterAbilityProvider, IBulletUIComponent, IBulletLifeCycle, View.OnClickListener, SceneInterface {
    public static final C1540170q4a Companion = new C1540170q4a();
    public Activity act;
    public IBulletContainer bulletContainer;
    public BulletSettings bulletSettings;
    public PopupFragmentConfig config;
    public BDXContainerModel containerModel;
    public volatile boolean isDestroy;
    public boolean isLoaded;
    public boolean isResuming;
    public boolean isRuntimeReady;
    public IBulletUILifecycleListener lifecycleListener;
    public LoggerContext logContext;
    public ILynxClientDelegate lynxClient;
    public View popupContainerView;
    public View popupContentView;
    public AbstractC1540160q4Z popupMode;
    public IBulletViewProvider.IBulletTitleBarProvider titleBarProvider;
    public View titleBarView;
    public View.OnLayoutChangeListener windowLayoutChangeListener;
    public CloseReason closeReason = CloseReason.UNKNOWN;
    public final AnimController animController = new AnimController();
    public final Lazy poolService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 197));

    public enum CloseReason {
        UNKNOWN,
        TAP_MASK,
        GESTURE,
        JSB,
        TITLE_BAR
    }

    public String getBid() {
        return "default_bid";
    }

    public String getSceneFullName() {
        return "com/bytedance/ies/bullet/service/popup/ui/AbsPopupFragment";
    }

    public String getSceneSimpleName() {
        return "AbsPopupFragment";
    }

    public void init() {
    }

    public void onBulletViewCreate() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onBulletViewRelease() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.service.base.IBulletPopupFragment
    public CharSequence provideTitleBarText() {
        return "";
    }

    public ObjectAnimator providerEnterAnim() {
        return null;
    }

    public ObjectAnimator providerExitAnim() {
        return null;
    }

    public final AnimController getAnimController$anniex_release() {
        return this.animController;
    }

    public final LoggerContext getLogContext() {
        return this.logContext;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public ILynxClientDelegate getLynxClient() {
        return this.lynxClient;
    }

    public final AbstractC1540160q4Z getPopupMode() {
        return this.popupMode;
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public String getContainerId() {
        return containerID();
    }

    public final boolean isConfigInitialized() {
        if (this.config != null) {
            return true;
        }
        return false;
    }

    public final boolean isContainerViewInitialized() {
        if (this.popupContainerView != null) {
            return true;
        }
        return false;
    }

    public void onClose() {
        IBulletUILifecycleListener iBulletUILifecycleListener = this.lifecycleListener;
        if (iBulletUILifecycleListener != null) {
            iBulletUILifecycleListener.onClose(this);
        }
    }

    private final IPreRenderService getPoolService() {
        return (IPreRenderService) this.poolService$delegate.getValue();
    }

    public String containerID() {
        String sessionId;
        IBulletContainer iBulletContainer = this.bulletContainer;
        if (iBulletContainer == null || (sessionId = iBulletContainer.getSessionId()) == null) {
            return "";
        }
        return sessionId;
    }

    public final Activity getAct() {
        Activity activity = this.act;
        if (activity != null) {
            return activity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("act");
        return null;
    }

    public final BulletContext getBulletContext() {
        if (this.config == null) {
            return null;
        }
        return getConfig().getBulletContext();
    }

    public final PopupFragmentConfig getConfig() {
        PopupFragmentConfig popupFragmentConfig = this.config;
        if (popupFragmentConfig != null) {
            return popupFragmentConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("config");
        return null;
    }

    public final View getPopupContainerView() {
        View view = this.popupContainerView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("popupContainerView");
        return null;
    }

    public final View getPopupContentView() {
        View view = this.popupContentView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("popupContentView");
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public Uri getSchema() {
        return getConfig().getSchema();
    }

    public void reload() {
        BulletCardView bulletCardView;
        View popupContentView = getPopupContentView();
        if ((popupContentView instanceof BulletContainerView) && (bulletCardView = (BulletCardView) popupContentView) != null) {
            bulletCardView.reLoadUri();
        }
    }

    private final List<BottomSheetBehavior.BottomSheetCallback> getPopupDragCallback() {
        C1540140q4X c1540140q4X;
        ArrayList<BottomSheetBehavior.BottomSheetCallback> arrayList;
        AbstractC1540160q4Z abstractC1540160q4Z = this.popupMode;
        if (!(abstractC1540160q4Z instanceof C1540140q4X) || (c1540140q4X = (C1540140q4X) abstractC1540160q4Z) == null) {
            return null;
        }
        BottomSheetBehavior<View> bottomSheetBehavior = c1540140q4X.LIZIZ;
        if (bottomSheetBehavior == null || (arrayList = bottomSheetBehavior.f7565J) == null) {
            return new ArrayList();
        }
        return arrayList;
    }

    private final void observerWindowSizeChange() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: X.0q4i
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    FragmentActivity activity = this.a.getActivity();
                    if (activity != null) {
                        this.a.getConfig().updateWithContext(activity);
                    }
                    AbstractC1540160q4Z popupMode = this.a.getPopupMode();
                    if (popupMode != null) {
                        popupMode.LIZ();
                    }
                }
            }
        };
        this.windowLayoutChangeListener = onLayoutChangeListener;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.addOnLayoutChangeListener(onLayoutChangeListener);
        }
    }

    private final void releaseResources() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "AbsPopupFragment_releaseResources");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0pwH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BulletCardView bulletCardView;
                View popupContentView = this.a.getPopupContentView();
                if ((popupContentView instanceof BulletContainerView) && (bulletCardView = (BulletCardView) popupContentView) != null) {
                    bulletCardView.onPopupDestroy$anniex_release();
                    bulletCardView.release();
                }
                C1535000pwF c1535000pwF = PopUpService.Companion;
                AbsPopupFragment popup = this.a;
                c1535000pwF.getClass();
                Intrinsics.checkNotNullParameter(popup, "popup");
                PopUpService.pendingDestroyPopupsStack.remove(popup);
            }
        }, 100L);
    }

    public final boolean callbackIfMaskCancel() {
        if (getConfig().getCloseByMask() && getConfig().getMaskCloseUntilLoaded()) {
            return this.isLoaded;
        }
        return getConfig().getCloseByMask();
    }

    public final void dispatchDismissedCallback() {
        List<BottomSheetBehavior.BottomSheetCallback> popupDragCallback = getPopupDragCallback();
        if (popupDragCallback != null) {
            Iterator<T> it = popupDragCallback.iterator();
            while (it.hasNext()) {
                ((BottomSheetBehavior.BottomSheetCallback) it.next()).onBottomSheetDismissed();
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        BulletLogger.INSTANCE.printCoreLog(getConfig().getSessionId(), "popup status:onStop", "XPopup", LogLevel.I);
    }

    public View providerAnimMask() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        return null;
    }

    private final void sendNotificationOnDestroy() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("containerID", getContainerId());
        jSONObject.put("data", jSONObject2);
        jSONObject.put("eventName", "onClosePanel");
        sendEventToFE("notification", jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("status", "destroy");
        sendEventToFE("popupStatusChange", jSONObject3);
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public void close() throws InterruptedException {
        HybridLogger.INSTANCE.i("XPopup", "AbsPopupFragment close", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("close popup url", String.valueOf(getSchema()))), this.logContext);
        dismissAllowingStateLossWithReason$default(this, null, 1, null);
    }

    public View constructContentView() {
        BulletContainerView bulletContainerView = new BulletContainerView(getAct(), null, 0);
        bulletContainerView.bind(getBid());
        setStatusView(bulletContainerView);
        bulletContainerView.setMCurrentScene(Scenes.PopupFragment);
        setPopupContentView(bulletContainerView);
        return getPopupContentView();
    }

    public final void dismissSafely() {
        if (getFragmentManager() == null) {
            BulletLogger.INSTANCE.printLog("dismissSafely found fragmentManager=null", LogLevel.E, "");
        } else if (this.act != null && getAct().isFinishing()) {
            BulletLogger.INSTANCE.printLog("dismissSafely found act finishing", LogLevel.E, "");
        } else {
            super.dismissAllowingStateLoss();
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public String getBulletTag() {
        if (this.config == null) {
            BulletLogger.INSTANCE.printLog("popup config is not initialized", LogLevel.I, "XPopup");
            return null;
        }
        return new StringParam(getConfig().getBulletContext().getSchemaModelUnion().LIZ, "bdx_tag", null).getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        AbsPopupDialog absPopupDialog;
        Dialog dialog = getDialog();
        if ((dialog instanceof AbsPopupDialog) && (absPopupDialog = (AbsPopupDialog) dialog) != null) {
            absPopupDialog.superDismiss();
        }
        this.isDestroy = true;
        View.OnLayoutChangeListener onLayoutChangeListener = this.windowLayoutChangeListener;
        if (onLayoutChangeListener != null) {
            FragmentActivity activity = getActivity();
            if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.removeOnLayoutChangeListener(onLayoutChangeListener);
            }
            this.windowLayoutChangeListener = null;
        }
        super.onDestroyView();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onOpen() {
        IBulletUILifecycleListener iBulletUILifecycleListener = this.lifecycleListener;
        if (iBulletUILifecycleListener != null) {
            iBulletUILifecycleListener.onOpen(this);
        }
        RouterService routerService = (RouterService) StandardServiceManager.INSTANCE.get(getBid(), RouterService.class);
        if (routerService != null) {
            routerService.tryCloseAffinity(getConfig().getBulletContext(), getChannel(), getBundle(), this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        IBulletContainer iBulletContainer;
        super.onPause();
        this.isResuming = false;
        if (this.isRuntimeReady && (iBulletContainer = this.bulletContainer) != null) {
            iBulletContainer.onEnterBackground();
        }
        BulletLogger.INSTANCE.printCoreLog(getConfig().getSessionId(), "popup status:onPause", "XPopup", LogLevel.I);
    }

    private final void handleTriggerPopupOnDestroy() {
        AbstractC1540160q4Z abstractC1540160q4Z;
        BulletSettings bulletSettingsProvideBulletSettings;
        if (this.bulletSettings == null) {
            ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
            if (iSettingService != null) {
                bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings();
            } else {
                bulletSettingsProvideBulletSettings = null;
            }
            this.bulletSettings = bulletSettingsProvideBulletSettings;
        }
        if (this.bulletSettings != null && getConfig().getTriggerOrigin() == PopupTriggerType.RESUME) {
            C1535000pwF c1535000pwF = PopUpService.Companion;
            String originContainerId = getConfig().getOriginContainerId();
            c1535000pwF.getClass();
            AbsPopupFragment absPopupFragmentLIZIZ = C1535000pwF.LIZIZ(originContainerId);
            if (absPopupFragmentLIZIZ != null && (abstractC1540160q4Z = absPopupFragmentLIZIZ.popupMode) != null) {
                abstractC1540160q4Z.LJIIJ();
            }
        }
    }

    public final void callbackDialogDismiss() {
        AbsPopupDialog absPopupDialog;
        ObjectAnimator objectAnimatorLIZLLL = null;
        if (!isContainerViewInitialized()) {
            Dialog dialog = getDialog();
            if ((dialog instanceof AbsPopupDialog) && (absPopupDialog = (AbsPopupDialog) dialog) != null) {
                absPopupDialog.superDismiss();
            }
            dispatchDismissedCallback();
            return;
        }
        AnimController animController = this.animController;
        View viewProviderAnimMask = providerAnimMask();
        ObjectAnimator objectAnimatorProviderExitAnim = providerExitAnim();
        if (objectAnimatorProviderExitAnim == null) {
            AbstractC1540160q4Z abstractC1540160q4Z = this.popupMode;
            if (abstractC1540160q4Z != null) {
                objectAnimatorLIZLLL = abstractC1540160q4Z.LIZLLL();
            }
        } else {
            objectAnimatorLIZLLL = objectAnimatorProviderExitAnim;
        }
        animController.LIZ(viewProviderAnimMask, objectAnimatorLIZLLL, getConfig().getResizeDuration(), new ALambdaS862S0100000_31(this, BuildConfig.VERSION_CODE), new ALambdaS915S0100000_31(this, 89));
    }

    public void callbackDialogOnBackPressed() {
        BooleanParam booleanParamLIZLLL;
        BulletCardView bulletCardView;
        if (getConfig().getAllowClosed()) {
            BDXContainerModel bDXContainerModel = this.containerModel;
            if (bDXContainerModel != null && (booleanParamLIZLLL = bDXContainerModel.LIZLLL()) != null && Intrinsics.areEqual(booleanParamLIZLLL.getValue(), Boolean.TRUE) && this.popupContentView != null) {
                View popupContentView = getPopupContentView();
                if ((popupContentView instanceof BulletContainerView) && (bulletCardView = (BulletCardView) popupContentView) != null && bulletCardView.isLoadSuccess()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("containerID", getContainerId());
                    sendEventToFE("bulletOnBackPressAction", jSONObject);
                    return;
                }
            }
            if (!setCloseReason(CloseReason.GESTURE)) {
                return;
            }
            dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            hideSoftInput(window);
        }
        if (!isContainerViewInitialized()) {
            dismissSafely();
            return;
        }
        if (this.isDestroy) {
            return;
        }
        Dialog dialog2 = getDialog();
        ObjectAnimator objectAnimatorLIZLLL = null;
        if ((dialog2 instanceof AbsPopupDialog) && dialog2 != null) {
            AnimController animController = this.animController;
            View viewProviderAnimMask = providerAnimMask();
            ObjectAnimator objectAnimatorProviderExitAnim = providerExitAnim();
            if (objectAnimatorProviderExitAnim == null) {
                AbstractC1540160q4Z abstractC1540160q4Z = this.popupMode;
                if (abstractC1540160q4Z != null) {
                    objectAnimatorLIZLLL = abstractC1540160q4Z.LIZLLL();
                }
            } else {
                objectAnimatorLIZLLL = objectAnimatorProviderExitAnim;
            }
            animController.LIZ(viewProviderAnimMask, objectAnimatorLIZLLL, getConfig().getResizeDuration(), new ALambdaS862S0100000_31(this, 194), new ALambdaS915S0100000_31(this, 90));
            return;
        }
        dismissSafely();
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public String getBundle() {
        if (this.config == null) {
            BulletLogger.INSTANCE.printLog("popup config is not initialized", LogLevel.I, "XPopup");
            return "";
        }
        String value = new StringParam(getConfig().getBulletContext().getSchemaModelUnion().LIZ, "bundle", null).getValue();
        if (value == null && (value = getConfig().getBundle().getString("__x_param_bundle")) == null) {
            return "";
        }
        return value;
    }

    @Override // com.bytedance.ies.bullet.service.base.IRouterAbilityProvider
    public String getChannel() {
        if (this.config == null) {
            BulletLogger.INSTANCE.printLog("popup config is not initialized", LogLevel.I, "XPopup");
            return "";
        }
        String value = new StringParam(getConfig().getBulletContext().getSchemaModelUnion().LIZ, "channel", null).getValue();
        if (value == null && (value = getConfig().getBundle().getString("__x_param_channel")) == null) {
            return "";
        }
        return value;
    }

    public IBulletViewProvider.IBulletTitleBarProvider offerTitleBarProvider() {
        IBulletViewProvider.IBulletTitleBarProvider iBulletTitleBarProvider;
        IBulletViewProvider.IBulletTitleBarProvider titleBarProvider;
        BulletContainerContext containerContext;
        IViewService iViewService;
        BulletContainerContext containerContext2;
        BulletContext context = BulletContextManager.Companion.getInstance().getContext(getConfig().getSessionId());
        IBulletViewProvider.IBulletTitleBarProvider titleBarProvider2 = null;
        if (context != null && (containerContext2 = context.getContainerContext()) != null) {
            iBulletTitleBarProvider = containerContext2.LJIIJJI;
        } else {
            iBulletTitleBarProvider = null;
        }
        if (context != null && (containerContext = context.getContainerContext()) != null && (iViewService = containerContext.LJIIL) != null) {
            titleBarProvider = iViewService.getTitleBarProvider("popup");
        } else {
            titleBarProvider = null;
        }
        IViewService iViewService2 = (IViewService) ServiceCenter.Companion.instance().get(getBid(), IViewService.class);
        if (iViewService2 != null) {
            titleBarProvider2 = iViewService2.getTitleBarProvider("popup");
        }
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsPopupFragment.offerTitleBarProvider, titleBarProviderInBulletContext=");
        sb.append(iBulletTitleBarProvider);
        sb.append(", titleBarProviderInContextViewProvider=");
        sb.append(titleBarProvider);
        sb.append(", titleBarProviderInBidViewProvider=");
        sb.append(titleBarProvider2);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPopup");
        if (iBulletTitleBarProvider == null) {
            if (titleBarProvider == null) {
                return titleBarProvider2;
            }
            return titleBarProvider;
        }
        return iBulletTitleBarProvider;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Uri originUrl;
        SchemaModelUnion schemaModelUnion;
        ISchemaData iSchemaData;
        super.onResume();
        this.isResuming = true;
        if (this.isRuntimeReady) {
            HybridLogger.INSTANCE.i("XPopup", "AbsPopupFragment onResume call onEnterForeground", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("popup url", String.valueOf(getSchema()))), this.logContext);
            IBulletContainer iBulletContainer = this.bulletContainer;
            if (iBulletContainer != null) {
                iBulletContainer.onEnterForeground();
            }
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null && (schemaModelUnion = bulletContext.getSchemaModelUnion()) != null && (iSchemaData = schemaModelUnion.LIZ) != null) {
            originUrl = iSchemaData.getOriginUrl();
        } else {
            originUrl = null;
        }
        hybridLogger.i("XPopup", "popup status onResume", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("popup schema", String.valueOf(originUrl))), this.logContext);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0q4d] */
    private final void configKeyboard() {
        final Window window;
        Window window2;
        Window window3;
        Window window4;
        if ((getConfig().getListenKeyboard() || getConfig().getKeyboardAdjust()) && isConfigInitialized()) {
            Dialog dialog = getDialog();
            if (dialog != null && (window2 = dialog.getWindow()) != null) {
                window2.setSoftInputMode(16);
            }
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (window = dialog2.getWindow()) != null) {
                final Context context = window.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                final ?? r4 = new InterfaceC827760WSl() { // from class: X.0q4d
                    @Override // X.InterfaceC827760WSl
                    public final void LIZ(int i) throws JSONException {
                        AbstractC1540160q4Z popupMode;
                        boolean z;
                        boolean z2 = true;
                        if (!this.LIZ.getConfig().getIgnoreKeyboardPadding() && (popupMode = this.LIZ.getPopupMode()) != null) {
                            if (i > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            Window window5 = window;
                            Intrinsics.checkNotNullExpressionValue(window5, "this@apply");
                            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window5);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
                            Rect rect = new Rect();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
                            popupMode.LJIIIZ(i, z, Integer.valueOf(rect.bottom));
                        }
                        AbsPopupFragment absPopupFragment = this.LIZ;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("containerID", this.LIZ.getContainerId());
                        if (i <= 0) {
                            z2 = false;
                        }
                        jSONObject.put("keyboardShow", z2);
                        absPopupFragment.sendEventToFE("bulletOnSoftInputChangedAction", jSONObject);
                    }
                };
                if ((window.getAttributes().flags & 512) != 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 512);
                }
                View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.content);
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = C827750WSk.LIZ(context, window);
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0WSm
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() throws Resources.NotFoundException {
                        int iLIZ = C827750WSk.LIZ(context, window);
                        if (intRef.element != iLIZ) {
                            r4.LIZ(iLIZ);
                            intRef.element = iLIZ;
                        }
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getViewTreeObserver(), onGlobalLayoutListener);
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setTag(-8, onGlobalLayoutListener);
                return;
            }
            return;
        }
        if (getConfig().isAdjustPan()) {
            Dialog dialog3 = getDialog();
            if (dialog3 == null || (window4 = dialog3.getWindow()) == null) {
                return;
            }
            window4.setSoftInputMode(32);
            return;
        }
        Dialog dialog4 = getDialog();
        if (dialog4 == null || (window3 = dialog4.getWindow()) == null) {
            return;
        }
        window3.setSoftInputMode(48);
    }

    private final void handleTriggerPopupOnCreate() {
        AbstractC1540160q4Z abstractC1540160q4Z;
        AbstractC1540160q4Z abstractC1540160q4Z2;
        BulletSettings bulletSettingsProvideBulletSettings;
        if (this.bulletSettings == null) {
            ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
            if (iSettingService != null) {
                bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings();
            } else {
                bulletSettingsProvideBulletSettings = null;
            }
            this.bulletSettings = bulletSettingsProvideBulletSettings;
        }
        if (this.bulletSettings != null) {
            int i = C1540090q4S.LIZIZ[getConfig().getTriggerOrigin().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    C1535000pwF c1535000pwF = PopUpService.Companion;
                    String originContainerId = getConfig().getOriginContainerId();
                    c1535000pwF.getClass();
                    AbsPopupFragment absPopupFragmentLIZIZ = C1535000pwF.LIZIZ(originContainerId);
                    if (absPopupFragmentLIZIZ != null && (abstractC1540160q4Z2 = absPopupFragmentLIZIZ.popupMode) != null) {
                        abstractC1540160q4Z2.LJI();
                    }
                }
            } else {
                C1535000pwF c1535000pwF2 = PopUpService.Companion;
                String originContainerId2 = getConfig().getOriginContainerId();
                c1535000pwF2.getClass();
                AbsPopupFragment absPopupFragmentLIZIZ2 = C1535000pwF.LIZIZ(originContainerId2);
                if (absPopupFragmentLIZIZ2 != null && (abstractC1540160q4Z = absPopupFragmentLIZIZ2.popupMode) != null) {
                    abstractC1540160q4Z.LIZIZ();
                }
            }
            HybridLogger.INSTANCE.i("XPopup", "handleTriggerPopupOnCreate", MapsKt__MapsKt.mapOf(TuplesKt.to("popup url", String.valueOf(getSchema())), TuplesKt.to("handleTriggerPopupOnCreate", getConfig().getTriggerOrigin().name())), this.logContext);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Uri originUrl;
        SchemaModelUnion schemaModelUnion;
        ISchemaData iSchemaData;
        AbstractC1540160q4Z popupMode;
        ISchemaData schemaData;
        super.onDestroy();
        if (this.act != null && this.config != null) {
            sendNotificationOnDestroy();
            onClose();
            releaseResources();
            C1535000pwF c1535000pwF = PopUpService.Companion;
            String sessionId = getConfig().getSessionId();
            c1535000pwF.getClass();
            List<AbsPopupFragment> list = PopUpService.popupsStack;
            list.remove(this);
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            Pair[] pairArr = new Pair[2];
            BulletContext bulletContext = getBulletContext();
            Uri originUrl2 = null;
            if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null) {
                originUrl = schemaData.getOriginUrl();
            } else {
                originUrl = null;
            }
            pairArr[0] = TuplesKt.to("popup url", String.valueOf(originUrl));
            pairArr[1] = TuplesKt.to("bid", getBid());
            Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            LoggerContext loggerContext = new LoggerContext();
            if (sessionId == null) {
                sessionId = "";
            }
            loggerContext.pushStage("session_id", sessionId);
            hybridLogger.i("XPopup", "createBulletPopup", mapMapOf, loggerContext);
            AbsPopupFragment absPopupFragment = (AbsPopupFragment) CollectionsKt___CollectionsKt.lastOrNull((List) list);
            if (absPopupFragment != null && absPopupFragment.getConfig().getTriggerOrigin() == PopupTriggerType.HIDE && (popupMode = absPopupFragment.getPopupMode()) != null) {
                popupMode.LJIIJ();
            }
            PopUpService.pendingDestroyPopupsStack.add(this);
            handleTriggerPopupOnDestroy();
            Pair[] pairArr2 = new Pair[2];
            pairArr2[0] = TuplesKt.to("closeReason", this.closeReason);
            BulletContext bulletContext2 = getBulletContext();
            if (bulletContext2 != null && (schemaModelUnion = bulletContext2.getSchemaModelUnion()) != null && (iSchemaData = schemaModelUnion.LIZ) != null) {
                originUrl2 = iSchemaData.getOriginUrl();
            }
            pairArr2[1] = TuplesKt.to("popup schema", String.valueOf(originUrl2));
            hybridLogger.i("XPopup", "popup status onDestroy", MapsKt__MapsKt.mapOf(pairArr2), this.logContext);
        }
    }

    private final void constructUIBody() {
        AbsPopupDialog absPopupDialog;
        if (!getConfig().getHideNavBar()) {
            IBulletViewProvider.IBulletTitleBarProvider iBulletTitleBarProviderOfferTitleBarProvider = offerTitleBarProvider();
            this.titleBarProvider = iBulletTitleBarProviderOfferTitleBarProvider;
            if (iBulletTitleBarProviderOfferTitleBarProvider == null) {
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "this.requireContext()");
                C1068203zp c1068203zp = new C1068203zp(contextRequireContext);
                Integer navBarColor = getConfig().getNavBarColor();
                if (navBarColor != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1068203zp.getTitleBarRootView(), com.ss.android.ugc.aweme.R.id._0rg_res_0x7f0aae24).setBackgroundColor(navBarColor.intValue());
                }
                AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1068203zp.getTitleBarRootView(), com.ss.android.ugc.aweme.R.id.iv_back);
                AbstractC1540160q4Z abstractC1540160q4Z = this.popupMode;
                if (abstractC1540160q4Z != null) {
                    appCompatImageView.setImageResource(abstractC1540160q4Z.LJFF());
                }
                Integer titleColor = getConfig().getTitleColor();
                if (titleColor != null) {
                    appCompatImageView.setColorFilter(titleColor.intValue(), PorterDuff.Mode.SRC_ATOP);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS40S0100000_2(this, 1078));
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1068203zp.getTitleBarRootView(), com.ss.android.ugc.aweme.R.id.tv_title);
                textView.setText(getConfig().getTitle());
                Integer titleColor2 = getConfig().getTitleColor();
                if (titleColor2 != null) {
                    textView.setTextColor(titleColor2.intValue());
                }
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1068203zp.getTitleBarRootView(), com.ss.android.ugc.aweme.R.id.mq__res_0x7f0a55e3)).setVisibility(8);
                this.titleBarView = c1068203zp;
            } else {
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "this@AbsPopupFragment.requireActivity()");
                this.titleBarView = iBulletTitleBarProviderOfferTitleBarProvider.initWithParams(fragmentActivityRequireActivity, getConfig().getSchema(), null);
                iBulletTitleBarProviderOfferTitleBarProvider.setDefaultTitle(provideTitleBarText());
                iBulletTitleBarProviderOfferTitleBarProvider.setBackListener(this);
                iBulletTitleBarProviderOfferTitleBarProvider.setCloseAllListener(this);
            }
            View view = this.titleBarView;
            if (view != null) {
                ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getPopupContainerView(), com.ss.android.ugc.aweme.R.id.csq)).addView(view, -1, -2);
            }
        }
        setPopupContentView(constructContentView());
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getPopupContainerView(), com.ss.android.ugc.aweme.R.id.csq)).addView(getPopupContentView(), new ViewGroup.LayoutParams(-1, -1));
        onBulletViewCreate();
        load(getConfig().getSchema());
        Dialog dialog = getDialog();
        if ((dialog instanceof AbsPopupDialog) && (absPopupDialog = (AbsPopupDialog) dialog) != null) {
            absPopupDialog.setContentView(getPopupContainerView());
            absPopupDialog.setClickThroughMask(getConfig().getClickThroughMask());
            absPopupDialog.setCallbackIfMaskCancel(new ALambdaS862S0100000_31(this, 191));
            absPopupDialog.setCallbackOnBackPressed(new ALambdaS862S0100000_31(this, 192));
            absPopupDialog.setCallbackDismiss(new ALambdaS862S0100000_31(this, 193));
        }
        AbstractC1540160q4Z abstractC1540160q4Z2 = this.popupMode;
        if (abstractC1540160q4Z2 != null) {
            abstractC1540160q4Z2.LIZ();
        }
    }

    public final void setLogContext(LoggerContext loggerContext) {
        this.logContext = loggerContext;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.lynxClient = iLynxClientDelegate;
    }

    public final void setPopupMode(AbstractC1540160q4Z abstractC1540160q4Z) {
        this.popupMode = abstractC1540160q4Z;
    }

    public final void setAct(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<set-?>");
        this.act = activity;
    }

    public final void setConfig(PopupFragmentConfig popupFragmentConfig) {
        Intrinsics.checkNotNullParameter(popupFragmentConfig, "<set-?>");
        this.config = popupFragmentConfig;
    }

    public final void setPopupContainerView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.popupContainerView = view;
    }

    public final void setPopupContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.popupContentView = view;
    }

    private final void onFeJsRuntimeReady(View view) {
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0q4g
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AbsPopupFragment absPopupFragment = this.a;
                    if (absPopupFragment.isResuming) {
                        IBulletContainer iBulletContainer = absPopupFragment.bulletContainer;
                        if (iBulletContainer != null) {
                            iBulletContainer.onEnterForeground();
                        }
                        HybridLogger.INSTANCE.i("XPopup", "AbsPopupFragment.onFeJsRuntimeReady: call onEnterForeground", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("popup url", String.valueOf(this.a.getSchema()))), this.a.getLogContext());
                    }
                    this.a.isRuntimeReady = true;
                }
            });
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (setCloseReason(CloseReason.TITLE_BAR)) {
            dismiss();
        }
    }

    public final boolean setCloseReason(CloseReason closeReason) {
        if (this.closeReason == CloseReason.UNKNOWN) {
            this.closeReason = closeReason;
            return true;
        }
        return false;
    }

    public final void setStatusView(BulletContainerView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        setStatusView(view, null);
    }

    public final void addPopupDragCallback(BottomSheetBehavior.BottomSheetCallback callback) {
        C1540140q4X c1540140q4X;
        Intrinsics.checkNotNullParameter(callback, "callback");
        AbstractC1540160q4Z abstractC1540160q4Z = this.popupMode;
        if ((abstractC1540160q4Z instanceof C1540140q4X) && (c1540140q4X = (C1540140q4X) abstractC1540160q4Z) != null) {
            BottomSheetBehavior<View> bottomSheetBehavior = c1540140q4X.LIZIZ;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.LJFF(callback);
            } else {
                ((ArrayList) c1540140q4X.LIZJ).add(callback);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (this.animController.LIZIZ != AnimController.AnimProcessType.NONE) {
            super.dismissAllowingStateLoss();
            this.isDestroy = true;
            super.onSaveInstanceState(outState);
            return;
        }
        super.onSaveInstanceState(outState);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.config != null) {
            getConfig().getBulletContext().getMonitorCallback().LJIIIZ(null);
            if (getConfig().getUniformStyleAdapter()) {
                observerWindowSizeChange();
            }
        }
    }

    private final void hideSoftInput(Window window) {
        Object systemService;
        View currentFocus = window.getCurrentFocus();
        if (currentFocus == null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
            currentFocus = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findViewWithTag("keyboardTagView");
            if (currentFocus == null) {
                currentFocus = new EditText(window.getContext());
                currentFocus.setTag("keyboardTagView");
                ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).addView(currentFocus, 0, 0);
            }
            currentFocus.requestFocus();
        }
        Context context = getContext();
        if (context != null) {
            systemService = context.getSystemService("input_method");
        } else {
            systemService = null;
        }
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    public final void dismissAllowingStateLossWithReason(CloseReason closeReason) throws InterruptedException {
        Intrinsics.checkNotNullParameter(closeReason, "closeReason");
        if (setCloseReason(CloseReason.JSB) && isContainerViewInitialized() && !this.isDestroy) {
            Dialog dialog = getDialog();
            ObjectAnimator objectAnimatorLIZLLL = null;
            if ((dialog instanceof AbsPopupDialog) && dialog != null) {
                AnimController animController = this.animController;
                View viewProviderAnimMask = providerAnimMask();
                ObjectAnimator objectAnimatorProviderExitAnim = providerExitAnim();
                if (objectAnimatorProviderExitAnim == null) {
                    AbstractC1540160q4Z abstractC1540160q4Z = this.popupMode;
                    if (abstractC1540160q4Z != null) {
                        objectAnimatorLIZLLL = abstractC1540160q4Z.LIZLLL();
                    }
                } else {
                    objectAnimatorLIZLLL = objectAnimatorProviderExitAnim;
                }
                animController.LIZ(viewProviderAnimMask, objectAnimatorLIZLLL, getConfig().getResizeDuration(), new ALambdaS862S0100000_31(this, 195), new ALambdaS915S0100000_31(this, 91));
                return;
            }
            dismissSafely();
        }
    }

    public void load(Uri uri) {
        BulletContainerView bulletContainerView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Bundle bundle = getConfig().getBundle();
        if (getConfig().isFullScreen()) {
            bundle.putInt("lynx_preset_width", getConfig().getScreenWidth());
            bundle.putInt("lynx_preset_height", getConfig().getScreenHeight());
        }
        try {
            Bundle extraBundle = getConfig().getExtraBundle();
            if (extraBundle != null) {
                bundle.putAll(extraBundle);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.po.ui.abs42", "lo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        getConfig().getBulletContext().getMonitorCallback().LJIILLIIL(System.currentTimeMillis(), false);
        View popupContentView = getPopupContentView();
        if ((popupContentView instanceof BulletContainerView) && (bulletContainerView = (BulletContainerView) popupContentView) != null) {
            useCacheIfNeeds(bulletContainerView, new ALambdaS347S0300000_31(this, uri, bundle, 7));
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AbsPopupDialog absPopupDialogLJIIIIZZ;
        AbstractC1540160q4Z c1540190q4c;
        if (this.popupMode == null && this.config != null) {
            int i = C1540090q4S.LIZ[getConfig().getType().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            c1540190q4c = new C1540140q4X(this);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        c1540190q4c = new C1540210q4e(this);
                    }
                } else {
                    c1540190q4c = new C1540220q4f(this);
                }
            } else {
                c1540190q4c = new C1540190q4c(this);
            }
            this.popupMode = c1540190q4c;
        }
        AbstractC1540160q4Z abstractC1540160q4Z = this.popupMode;
        if (abstractC1540160q4Z != null && (absPopupDialogLJIIIIZZ = abstractC1540160q4Z.LJIIIIZZ()) != null) {
            return absPopupDialogLJIIIIZZ;
        }
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        AppCompatDialog appCompatDialog;
        Uri originUrl;
        SchemaModelUnion schemaModelUnion;
        ISchemaData iSchemaData;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        AbsPopupDialog absPopupDialog;
        super.onActivityCreated(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            setAct(activity);
        }
        ObjectAnimator objectAnimatorLIZJ = null;
        if (this.act != null && this.config != null) {
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.setOwnerActivity(getAct());
            }
            if (getConfig().getDisableImmersive()) {
                Dialog dialog2 = getDialog();
                if ((dialog2 instanceof AbsPopupDialog) && (absPopupDialog = (AbsPopupDialog) dialog2) != null) {
                    absPopupDialog.enableImmersive(false);
                }
            }
            Dialog dialog3 = getDialog();
            if (dialog3 != null && (window = dialog3.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackgroundColor(getConfig().getMaskColor());
            }
            this.isDestroy = false;
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            BulletContext bulletContext = getBulletContext();
            if (bulletContext != null && (schemaModelUnion = bulletContext.getSchemaModelUnion()) != null && (iSchemaData = schemaModelUnion.LIZ) != null) {
                originUrl = iSchemaData.getOriginUrl();
            } else {
                originUrl = null;
            }
            hybridLogger.i("XPopup", "popup status onActivityCreated", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("popup schema", String.valueOf(originUrl))), this.logContext);
            View viewInflate = LayoutInflater.from(getAct()).inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d05cd, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(act).inflate(R.layo…et_popup_container, null)");
            setPopupContainerView(viewInflate);
            final AnimController animController = this.animController;
            View viewProviderAnimMask = providerAnimMask();
            ObjectAnimator objectAnimatorProviderEnterAnim = providerEnterAnim();
            if (objectAnimatorProviderEnterAnim == null) {
                AbstractC1540160q4Z abstractC1540160q4Z = this.popupMode;
                if (abstractC1540160q4Z != null) {
                    objectAnimatorLIZJ = abstractC1540160q4Z.LIZJ();
                }
            } else {
                objectAnimatorLIZJ = objectAnimatorProviderEnterAnim;
            }
            int resizeDuration = getConfig().getResizeDuration();
            final ALambdaS862S0100000_31 aLambdaS862S0100000_31 = new ALambdaS862S0100000_31(this, 196);
            ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(this, 92);
            animController.getClass();
            if (animController.LIZ == AnimController.AnimProcessType.NONE) {
                if (objectAnimatorLIZJ == null) {
                    aLambdaS862S0100000_31.invoke();
                } else if (viewProviderAnimMask != null) {
                    ObjectAnimator duration = ObjectAnimator.ofFloat(viewProviderAnimMask, "alpha", 0.0f, 1.0f).setDuration(300L);
                    Intrinsics.checkNotNullExpressionValue(duration, "ofFloat(maskView, \"alpha…0f, 1f).setDuration(300L)");
                    objectAnimatorLIZJ.setDuration(resizeDuration);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorLIZJ, new Animator.AnimatorListener() { // from class: X.0lLf
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            AnimController animController2 = animController;
                            AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DONE;
                            animController2.getClass();
                            Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                            animController2.LIZ = animProcessType;
                            aLambdaS862S0100000_31.invoke();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            AnimController animController2 = animController;
                            AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DONE;
                            animController2.getClass();
                            Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                            animController2.LIZ = animProcessType;
                            aLambdaS862S0100000_31.invoke();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            AnimController animController2 = animController;
                            AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DOING;
                            animController2.getClass();
                            Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                            animController2.LIZ = animProcessType;
                        }
                    });
                    objectAnimatorLIZJ.addUpdateListener(new AUListenerS189S0100000_1(aLambdaS915S0100000_31, 70));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(duration, objectAnimatorLIZJ);
                    animatorSet.start();
                } else {
                    objectAnimatorLIZJ.setDuration(resizeDuration);
                    TimonTransmit.android_animation_Animator_addListener(objectAnimatorLIZJ, new Animator.AnimatorListener() { // from class: X.0lLf
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            AnimController animController2 = animController;
                            AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DONE;
                            animController2.getClass();
                            Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                            animController2.LIZ = animProcessType;
                            aLambdaS862S0100000_31.invoke();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            AnimController animController2 = animController;
                            AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DONE;
                            animController2.getClass();
                            Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                            animController2.LIZ = animProcessType;
                            aLambdaS862S0100000_31.invoke();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            AnimController animController2 = animController;
                            AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DOING;
                            animController2.getClass();
                            Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                            animController2.LIZ = animProcessType;
                        }
                    });
                    objectAnimatorLIZJ.addUpdateListener(new AUListenerS189S0100000_1(aLambdaS915S0100000_31, 70));
                    objectAnimatorLIZJ.start();
                }
            }
            constructUIBody();
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("created ");
            sb.append(getBid());
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPopup");
            configKeyboard();
            handleTriggerPopupOnCreate();
            onOpen();
            return;
        }
        BulletLogger.INSTANCE.printLog("act and config is not init, dismiss dialog fragment", LogLevel.I, "XPopup");
        Dialog dialog4 = getDialog();
        if ((dialog4 instanceof AbsPopupDialog) && (appCompatDialog = (AppCompatDialog) dialog4) != null) {
            appCompatDialog.supportRequestWindowFeature(1);
        }
        super.dismissAllowingStateLoss();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.bulletContainer = iBulletContainer;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        onFeJsRuntimeReady(getPopupContainerView());
    }

    public void sendEventToFE(final String name, final JSONObject params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        IBulletContainer iBulletContainer = this.bulletContainer;
        if (iBulletContainer != null) {
            iBulletContainer.onEvent(new IEvent(name, params) { // from class: X.0q4j
                public final String LIZ;
                public final Object LIZIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return this.LIZ;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZIZ;
                }

                {
                    this.LIZ = name;
                    this.LIZIZ = params;
                }
            });
        }
    }

    private final void useCacheIfNeeds(BulletContainerView bulletContainerView, Function2<? super BulletContainerView, ? super CacheType, Unit> function2) {
        CacheItem cacheItemFetch;
        boolean zAreEqual = Intrinsics.areEqual(getConfig().getBundle().getString("prerender"), ProfileManager.VERSION);
        IPreRenderService poolService = getPoolService();
        if (poolService != null && (cacheItemFetch = poolService.fetch(getConfig().getSchema(), zAreEqual, false, bulletContainerView)) != null) {
            View view = cacheItemFetch.getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.bullet.ui.common.BulletContainerView");
            function2.invoke(view, cacheItemFetch.getCacheType());
            return;
        }
        function2.invoke(bulletContainerView, CacheType.NONE);
    }

    public final void dispatchAnimProgress(float f, boolean z) {
        List<BottomSheetBehavior.BottomSheetCallback> popupDragCallback = getPopupDragCallback();
        if (popupDragCallback != null) {
            for (BottomSheetBehavior.BottomSheetCallback bottomSheetCallback : popupDragCallback) {
                if (z) {
                    bottomSheetCallback.onExitOutProgressUpdate(f);
                } else {
                    bottomSheetCallback.onEnterInProgressUpdate(f);
                }
            }
        }
    }

    public final void init(PopupFragmentConfig popupFragmentConfig, IBulletUILifecycleListener iBulletUILifecycleListener) {
        String queryParameter;
        setConfig(popupFragmentConfig);
        this.lifecycleListener = iBulletUILifecycleListener;
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("session_id", popupFragmentConfig.getSessionId());
        Uri schema = getSchema();
        if (schema == null || (queryParameter = schema.getQueryParameter("__bullet_trident_call_id")) == null) {
            queryParameter = "";
        }
        loggerContext.pushStage("callId", queryParameter);
        this.logContext = loggerContext;
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init ");
        sb.append(getClass());
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPopup");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadUriFailed ");
        sb.append(e);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPopup");
        this.isLoaded = true;
        IBulletUILifecycleListener iBulletUILifecycleListener = this.lifecycleListener;
        if (iBulletUILifecycleListener != null) {
            iBulletUILifecycleListener.onLoadFailed(this, e);
        }
        BDXContainerModel bDXContainerModel = this.containerModel;
        if (bDXContainerModel != null) {
            BooleanParam booleanParam = bDXContainerModel.LJIILJJIL;
            if (booleanParam != null) {
                if (Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE)) {
                    return;
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("showError");
            }
        }
        dismiss();
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        Uri originUrl;
        ISchemaData schemaData;
        Intrinsics.checkNotNullParameter(uri, "uri");
        BulletLogger.INSTANCE.printLog("onLoadUriSuccess", LogLevel.I, "XPopup");
        this.isLoaded = true;
        C1535000pwF c1535000pwF = PopUpService.Companion;
        String sessionId = getConfig().getSessionId();
        c1535000pwF.getClass();
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Pair[] pairArr = new Pair[2];
        BulletContext bulletContext = getBulletContext();
        if (bulletContext != null && (schemaData = bulletContext.getSchemaData()) != null) {
            originUrl = schemaData.getOriginUrl();
        } else {
            originUrl = null;
        }
        pairArr[0] = TuplesKt.to("popup url", String.valueOf(originUrl));
        pairArr[1] = TuplesKt.to("bid", getBid());
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        LoggerContext loggerContext = new LoggerContext();
        if (sessionId == null) {
            sessionId = "";
        }
        loggerContext.pushStage("session_id", sessionId);
        hybridLogger.i("XPopup", "createBulletPopup", mapMapOf, loggerContext);
        PopUpService.popupsStack.add(this);
        IBulletUILifecycleListener iBulletUILifecycleListener = this.lifecycleListener;
        if (iBulletUILifecycleListener != null) {
            iBulletUILifecycleListener.onLoadSuccess(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setStatusView(com.bytedance.ies.bullet.ui.common.BulletContainerView r10, android.net.Uri r11) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment.setStatusView(com.bytedance.ies.bullet.ui.common.BulletContainerView, android.net.Uri):void");
    }

    public final boolean adjustHeight(int i, boolean z, boolean z2) {
        C1540140q4X c1540140q4X;
        AbstractC1540160q4Z abstractC1540160q4Z = this.popupMode;
        if ((abstractC1540160q4Z instanceof C1540140q4X) && (c1540140q4X = (C1540140q4X) abstractC1540160q4Z) != null) {
            return c1540140q4X.LJIIJJI(i, z2, null);
        }
        return false;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        BDXContainerModel bDXContainerModel;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        ISchemaModel iSchemaModel = schemaModelUnion.LIZIZ;
        if ((iSchemaModel instanceof BDXContainerModel) && (bDXContainerModel = (BDXContainerModel) iSchemaModel) != null) {
            this.containerModel = bDXContainerModel;
        }
    }

    public static /* synthetic */ void dismissAllowingStateLossWithReason$default(AbsPopupFragment absPopupFragment, CloseReason closeReason, int i, Object obj) throws InterruptedException {
        if (obj == null) {
            if ((i & 1) != 0) {
                closeReason = CloseReason.UNKNOWN;
            }
            absPopupFragment.dismissAllowingStateLossWithReason(closeReason);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismissAllowingStateLossWithReason");
    }

    public final boolean adjustHeight(int i, boolean z, boolean z2, Function1<? super Boolean, Unit> function1) {
        C1540140q4X c1540140q4X;
        AbstractC1540160q4Z abstractC1540160q4Z = this.popupMode;
        if ((abstractC1540160q4Z instanceof C1540140q4X) && (c1540140q4X = (C1540140q4X) abstractC1540160q4Z) != null && Boolean.valueOf(c1540140q4X.LJIIJJI(i, z2, function1)) != null) {
            return true;
        }
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
            return false;
        }
        return false;
    }

    public static /* synthetic */ void dispatchAnimProgress$default(AbsPopupFragment absPopupFragment, float f, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = true;
            }
            absPopupFragment.dispatchAnimProgress(f, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchAnimProgress");
    }
}

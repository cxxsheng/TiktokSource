package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog;

import X.C00CX;
import X.C09I5;
import X.C1341360ktv;
import X.C383220EtZ;
import X.C547560LSt;
import X.C781300Ue5;
import X.C781310Ue6;
import X.C972830bJW;
import X.C973600bKl;
import X.C973960bLL;
import X.C973970bLM;
import X.C975660bO5;
import X.C976230bP0;
import X.C976300bP7;
import X.C976430bPK;
import X.C977960bRn;
import X.C978520bSh;
import X.C978570bSm;
import X.C979490bUG;
import X.C980000bV5;
import X.C982130bYW;
import X.C982150bYY;
import X.C987920bhr;
import X.C989900bl3;
import X.C990220blZ;
import X.C994700bsn;
import X.C994710bso;
import X.C994720bsp;
import X.C994760bst;
import X.C994790bsw;
import X.C994810bsy;
import X.C994820bsz;
import X.C994830bt0;
import X.C994880bt5;
import X.C994950btC;
import X.C995010btI;
import X.C995020btJ;
import X.C995050btM;
import X.C995490bu4;
import X.InterfaceC281510Atu;
import X.InterfaceC973680bKt;
import X.InterfaceC979990bV4;
import X.InterfaceC981070bWo;
import X.InterfaceC981650bXk;
import X.InterfaceC995170btY;
import Y.ACallableS118S0200000_23;
import android.view.LayoutInflater;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.growth.OrderEventHelper;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.locallife.aweme.groupon.experiment.GrouponNewTtiImageCheckConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2CommonDialogAtomicTaskHideFixSetting;
import com.ss.android.ugc.aweme.bizmodule.c2feed.viewmodel.NearbyC2PartlyRefreshViewModel;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.SendLaunchResponse;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.CommonDialogContentView;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.FeedCommonDialog;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.NearbyCommonDialogContainer;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.libra.CouponFrameworkOptConfig;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.libra.NearbyDrawCouponConfig;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.utils.CommonDialogPerfManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class FeedCommonDialog implements InterfaceC979990bV4, InterfaceC995170btY, InterfaceC281510Atu {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public final ICommonResourceAbility LIZ;
    public final InterfaceC973680bKt LIZIZ;
    public final String LIZJ;
    public CommonDialogContentView LIZLLL;
    public PopupDataStruct LJ;
    public volatile boolean LJFF;
    public final Lazy LJI;
    public volatile boolean LJII;
    public volatile String LJIIIIZZ;
    public Long LJIIIZ;
    public String LJIIJ;
    public int LJIIJJI;
    public final C994950btC LJIIL;
    public final ConcurrentHashMap<String, Object> LJIILIIL;
    public CompletableDeferred<Boolean> LJIILJJIL;
    public String LJIILL;
    public final Lazy LJIILLIIL;

    @Override // X.InterfaceC979990bV4
    public final void LJIIIZ() {
    }

    @Override // X.InterfaceC995170btY
    public final PopupDataStruct LJIIJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC995170btY
    public final CommonDialogContentView LJIILJJIL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC995170btY
    public final void LJ() {
        CompletableDeferred<Boolean> completableDeferred = this.LJIILJJIL;
        if (completableDeferred != null) {
            completableDeferred.complete(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC979990bV4
    public final List<Integer> LJIIJJI() {
        return CollectionsKt__CollectionsJVMKt.listOf(1);
    }

    public final C995050btM LJIIZILJ() {
        return (C995050btM) this.LJI.getValue();
    }

    @Override // X.InterfaceC281510Atu
    public final boolean needIntercept() {
        if (this.LJIIIIZZ != null && this.LJFF) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC995170btY
    public final void LIZJ() {
        if (Intrinsics.areEqual(this.LJIIIIZZ, "dialog")) {
            LJJI("dialog", false);
            this.LJIIIIZZ = "banner";
            LJJ(true, "banner", true, null);
        }
    }

    @Override // X.InterfaceC979990bV4
    public final void LIZLLL() {
        if (this.LJIIJJI != 1) {
            C995050btM c995050btMLJIIZILJ = LJIIZILJ();
            CommonDialogContentView commonDialogContentView = this.LIZLLL;
            c995050btMLJIIZILJ.getClass();
            C995050btM.LIZIZ(commonDialogContentView, "page_pause");
        }
        this.LJIIJJI = 1;
    }

    @Override // X.InterfaceC979990bV4
    public final void handlePageResume() {
        if (this.LJIIJJI != 2) {
            C995050btM c995050btMLJIIZILJ = LJIIZILJ();
            CommonDialogContentView commonDialogContentView = this.LIZLLL;
            c995050btMLJIIZILJ.getClass();
            C995050btM.LIZIZ(commonDialogContentView, "page_resume");
        }
        this.LJIIJJI = 2;
    }

    @Override // X.InterfaceC281510Atu
    public final void onIntercept() {
        C995050btM c995050btMLJIIZILJ = LJIIZILJ();
        CommonDialogContentView commonDialogContentView = this.LIZLLL;
        c995050btMLJIIZILJ.getClass();
        if (commonDialogContentView != null) {
            commonDialogContentView.onEvent(new C994880bt5(new JSONObject()));
        }
    }

    @Override // X.InterfaceC995170btY
    public final void LJFF() {
        List<Integer> exclusiveCard;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChurnDialogClose exclusiveCard = ");
        PopupDataStruct popupDataStruct = this.LJ;
        if (popupDataStruct != null) {
            exclusiveCard = popupDataStruct.getExclusiveCard();
        } else {
            exclusiveCard = null;
        }
        sb.append(exclusiveCard);
        Logger.d("CommonDialogHandler", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(this.LJIIIIZZ, "dialog")) {
            LJJI("dialog", false);
            this.LJIIIIZZ = "banner";
            LJJ(true, "banner", false, null);
        }
    }

    @Override // X.InterfaceC995170btY
    public final void close() {
        String str = this.LJIIIIZZ;
        if (str != null) {
            LJJ(false, str, false, null);
        }
        String str2 = this.LJIIIIZZ;
        if (str2 == null) {
            str2 = this.LIZJ;
        }
        LJJI(str2, false);
        this.LJII = false;
        this.LJIIIIZZ = null;
        CommonDialogContentView commonDialogContentView = this.LIZLLL;
        if (commonDialogContentView != null) {
            commonDialogContentView.release();
        }
        CommonDialogContentView commonDialogContentView2 = this.LIZLLL;
        if (commonDialogContentView2 != null) {
            ViewExtensionsKt.LJIIIZ(commonDialogContentView2);
        }
        this.LIZLLL = null;
        this.LJIIJ = null;
    }

    @Override // X.InterfaceC979990bV4
    public final void LIZ() {
        String scene;
        CommonDataStruct commonData;
        if (!Intrinsics.areEqual(this.LJIIIIZZ, "dialog") && this.LJII) {
            close();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("style: ");
            sb.append(this.LIZJ);
            sb.append(" scene: ");
            PopupDataStruct popupDataStruct = this.LJ;
            if (popupDataStruct != null && (commonData = popupDataStruct.getCommonData()) != null) {
                scene = commonData.getScene();
            } else {
                scene = null;
            }
            if (scene == null) {
                scene = "";
            }
            sb.append(scene);
            sb.append(" pageType: ");
            sb.append(this.LIZIZ.getPageType());
            sb.append(" errorMsg: noneData");
            CrashlyticsWrapper.log(4, "CommonDialogHandler", StringBuilderCache.release(sb));
        }
    }

    public final void LJIJ() throws Throwable {
        CommonDialogContentView commonDialogContentView;
        NearbyCommonDialogContainer nearbyCommonDialogContainerLIZIZ = this.LIZIZ.LIZIZ();
        if (nearbyCommonDialogContainerLIZIZ == null) {
            return;
        }
        nearbyCommonDialogContainerLIZIZ.setVisibility(0);
        this.LJII = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(nearbyCommonDialogContainerLIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(nearbyCommonDialogContainerLIZIZ.getContext()), R.layout.__res_0x7f0d26a6, nearbyCommonDialogContainerLIZIZ, true);
        this.LIZLLL = (CommonDialogContentView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(nearbyCommonDialogContainerLIZIZ, R.id.cvu);
        Boolean boolLIZ = ((C987920bhr) GrouponNewTtiImageCheckConfig.LIZIZ.getValue()).LIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZ, bool) && (commonDialogContentView = this.LIZLLL) != null) {
            Lazy lazy = FmpCalculator.LJJJJZ;
            commonDialogContentView.setTag(R.id.jar, bool);
        }
    }

    @Override // X.InterfaceC979990bV4
    public final void onDestroy() {
        C995050btM c995050btMLJIIZILJ = LJIIZILJ();
        C995490bu4.LJFF("nearbyCommonDialogShowSuccess", (JsEventSubscriber) c995050btMLJIIZILJ.LIZJ.getValue());
        C995490bu4.LJFF("nearbyCommonDialogUpdateConfig", (JsEventSubscriber) c995050btMLJIIZILJ.LIZLLL.getValue());
        C995490bu4.LJFF("nearbyCommonDialogClose", (JsEventSubscriber) c995050btMLJIIZILJ.LJ.getValue());
        C995490bu4.LJFF("nearbyCommonDialogRefresh", (JsEventSubscriber) c995050btMLJIIZILJ.LJFF.getValue());
        C995490bu4.LJFF("PLATFORM_COUPON_MODAL_ANIMATION_END", (JsEventSubscriber) c995050btMLJIIZILJ.LJI.getValue());
        C995490bu4.LJFF("nearbyCommonDialogImpression", (JsEventSubscriber) c995050btMLJIIZILJ.LJII.getValue());
        C995490bu4.LJFF("NearbyCommonDialogDidMount", (JsEventSubscriber) c995050btMLJIIZILJ.LJIIJ.getValue());
        Lazy lazy = OrderEventHelper.LIZIZ;
        WsServiceManager.INSTANCE.getWsChannelBridgeService().unregisterDataReceiveListener((PsmIdentifier) OrderEventHelper.LIZIZ.getValue(), (WsDataReceiveListener) OrderEventHelper.LIZLLL.getValue());
        OrderEventHelper.LIZJ.clear();
        C982150bYY c982150bYY = C982150bYY.LIZ;
        Object value = c995050btMLJIIZILJ.LJIIIZ.getValue();
        c982150bYY.getClass();
        C982150bYY.LIZIZ.remove(value);
        ICommonResourceAbility iCommonResourceAbility = this.LIZ;
        if (iCommonResourceAbility != null) {
            iCommonResourceAbility.LIZ((C994830bt0) this.LJIILLIIL.getValue());
        }
    }

    @Subscribe
    public final void tryClose(C995020btJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        close();
    }

    @Override // X.InterfaceC995170btY
    public final void LJI(C994790bsw model) {
        CommonDialogContentView commonDialogContentView;
        Intrinsics.checkNotNullParameter(model, "model");
        NearbyCommonDialogContainer nearbyCommonDialogContainerLIZIZ = this.LIZIZ.LIZIZ();
        if (nearbyCommonDialogContainerLIZIZ == null) {
            return;
        }
        DialogUiConfig dialogUiConfigLIZIZ = model.LIZIZ();
        if (dialogUiConfigLIZIZ != null && (commonDialogContentView = this.LIZLLL) != null) {
            commonDialogContentView.LJJ(dialogUiConfigLIZIZ, C547560LSt.LIZIZ(0, Integer.valueOf(nearbyCommonDialogContainerLIZIZ.getWidth())), C547560LSt.LIZIZ(0, Integer.valueOf(nearbyCommonDialogContainerLIZIZ.getHeight())));
        }
        this.LJFF = model.LIZ();
    }

    @Override // X.InterfaceC995170btY
    public final void LJIIIIZZ(List<Integer> list) {
        C973600bKl c973600bKl = new C973600bKl(RefreshScene.NOW, RefreshType.TRIGGER_RESOURCE, new C976430bPK(null, list, 5), null, null, null, false, null, 0, BuildConfig.VERSION_CODE);
        C972830bJW<CommonDialogRefreshHelper> c972830bJW = CommonDialogRefreshHelper.LIZLLL;
        CommonDialogRefreshHelper commonDialogRefreshHelperLIZ = C982130bYW.LIZ(this.LIZIZ.getPageType());
        if (commonDialogRefreshHelperLIZ != null) {
            if (commonDialogRefreshHelperLIZ.LIZJ) {
                C979490bUG.LIZ(c973600bKl, commonDialogRefreshHelperLIZ.LIZ);
            } else {
                commonDialogRefreshHelperLIZ.LIZIZ = c973600bKl;
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNearbyUnderTake(C995010btI event) {
        String scene;
        CommonDataStruct commonData;
        Intrinsics.checkNotNullParameter(event, "event");
        close();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("style: ");
        sb.append(this.LIZJ);
        sb.append(" scene: ");
        PopupDataStruct popupDataStruct = this.LJ;
        if (popupDataStruct != null && (commonData = popupDataStruct.getCommonData()) != null) {
            scene = commonData.getScene();
        } else {
            scene = null;
        }
        if (scene == null) {
            scene = "";
        }
        sb.append(scene);
        sb.append(" pageType: ");
        sb.append(this.LIZIZ.getPageType());
        sb.append(" errorMsg: onNearbyUnderTake");
        CrashlyticsWrapper.log(4, "CommonDialogHandler", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0bsm] */
    @Override // X.InterfaceC979990bV4
    public final void LJIIL(final InterfaceC973680bKt context) throws Throwable {
        MutableLiveData<C978520bSh> mutableLiveData;
        Intrinsics.checkNotNullParameter(context, "context");
        NearbyCommonDialogContainer nearbyCommonDialogContainerLIZIZ = this.LIZIZ.LIZIZ();
        if (nearbyCommonDialogContainerLIZIZ != null) {
            nearbyCommonDialogContainerLIZIZ.setInterceptAction(this);
        }
        LJIJ();
        C995050btM c995050btMLJIIZILJ = LJIIZILJ();
        C995490bu4.LIZIZ("nearbyCommonDialogShowSuccess", (JsEventSubscriber) c995050btMLJIIZILJ.LIZJ.getValue());
        C995490bu4.LIZIZ("nearbyCommonDialogUpdateConfig", (JsEventSubscriber) c995050btMLJIIZILJ.LIZLLL.getValue());
        C995490bu4.LIZIZ("nearbyCommonDialogClose", (JsEventSubscriber) c995050btMLJIIZILJ.LJ.getValue());
        C995490bu4.LIZIZ("nearbyCommonDialogRefresh", (JsEventSubscriber) c995050btMLJIIZILJ.LJFF.getValue());
        C995490bu4.LIZIZ("PLATFORM_COUPON_MODAL_ANIMATION_END", (JsEventSubscriber) c995050btMLJIIZILJ.LJI.getValue());
        C995490bu4.LIZIZ("nearbyCommonDialogImpression", (JsEventSubscriber) c995050btMLJIIZILJ.LJII.getValue());
        C995490bu4.LIZIZ("NearbyCommonDialogDidMount", (JsEventSubscriber) c995050btMLJIIZILJ.LJIIJ.getValue());
        Lazy lazy = OrderEventHelper.LIZIZ;
        if (C00CX.LIZ) {
            WsServiceManager.INSTANCE.getWsChannelBridgeService().registerDataReceiveListenerForTargetData((PsmIdentifier) OrderEventHelper.LIZIZ.getValue(), (WsDataReceiveListener) OrderEventHelper.LIZLLL.getValue());
        }
        C977960bRn c977960bRnLIZ = C976230bP0.LIZ(context.getFragment());
        if (c977960bRnLIZ != null && (mutableLiveData = c977960bRnLIZ.e) != null) {
            mutableLiveData.observe(context.getFragment(), new C383220EtZ(new ALambdaS907S0100000_23(this, 254)));
        }
        ICommonResourceAbility iCommonResourceAbility = this.LIZ;
        if (iCommonResourceAbility != null) {
            iCommonResourceAbility.LIZJ((C994830bt0) this.LJIILLIIL.getValue());
        }
        ICommonResourceAbility iCommonResourceAbility2 = this.LIZ;
        if (iCommonResourceAbility2 != 0) {
            iCommonResourceAbility2.LIZLLL(new InterfaceC981070bWo() { // from class: X.0bsm
                @Override // X.InterfaceC981070bWo
                public final void LIZ(final String reason) {
                    NearbyC2BaseFragment nearbyC2BaseFragment;
                    InterfaceC981300bXB interfaceC981300bXB;
                    CommonDataStruct commonData;
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    C994710bso c994710bso = C994710bso.LIZ;
                    PopupDataStruct popupDataStruct = this.LIZ.LJ;
                    final String scene = null;
                    if (popupDataStruct != null && (commonData = popupDataStruct.getCommonData()) != null) {
                        scene = commonData.getScene();
                    }
                    if (scene == null) {
                        scene = "";
                    }
                    final NearbyPageType pageType = context.getPageType();
                    c994710bso.getClass();
                    Intrinsics.checkNotNullParameter(pageType, "pageType");
                    Schedulers.io().scheduleDirect(new Runnable() { // from class: X.08ha
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ String a = "dialog";

                        @Override // java.lang.Runnable
                        public final void run() {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("style", this.a);
                            eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, reason);
                            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
                            eventMapBuilderNewBuilder.appendParam("page_type", C979750bUg.LJI(pageType));
                            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                            C1002310c54.LIZJ("nearby_common_dialog_close_monitor", mapBuilder);
                        }
                    });
                    if (Intrinsics.areEqual("dialog", this.LIZ.LJIIIIZZ)) {
                        this.LIZ.close();
                        C1B2O fragment = context.getFragment();
                        if ((fragment instanceof NearbyC2BaseFragment) && (nearbyC2BaseFragment = (NearbyC2BaseFragment) fragment) != null && (interfaceC981300bXB = (InterfaceC981300bXB) nearbyC2BaseFragment.nM(InterfaceC981300bXB.class)) != null) {
                            interfaceC981300bXB.ND0(false);
                        }
                    }
                }

                @Override // X.InterfaceC981070bWo
                public final void LIZIZ(int i, boolean z, boolean z2, C779802uP c779802uP) {
                    final boolean z3;
                    Unit unit;
                    FeedCommonDialog feedCommonDialog = this.LIZ;
                    NearbyCommonDialogContainer nearbyCommonDialogContainerLIZIZ2 = feedCommonDialog.LIZIZ.LIZIZ();
                    if (nearbyCommonDialogContainerLIZIZ2 != null && nearbyCommonDialogContainerLIZIZ2.getVisibility() != i) {
                        if (z) {
                            C995050btM c995050btMLJIIZILJ2 = feedCommonDialog.LJIIZILJ();
                            CommonDialogContentView commonDialogContentView = feedCommonDialog.LIZLLL;
                            if (i == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            c995050btMLJIIZILJ2.getClass();
                            if (commonDialogContentView == null) {
                                unit = null;
                            } else {
                                try {
                                    commonDialogContentView.onEvent(new IEvent(z3) { // from class: X.0bt3
                                        public final JSONObject LIZ;

                                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                        public final String getName() {
                                            return "nearbyCouponBarRefresh";
                                        }

                                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                        public final Object getParams() {
                                            return this.LIZ;
                                        }

                                        {
                                            JSONObject jSONObject = new JSONObject();
                                            jSONObject.put("show", z3);
                                            this.LIZ = jSONObject;
                                        }
                                    });
                                    unit = Unit.INSTANCE;
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.com16.po.fee17.ev.com167", "senbanbarrefe", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                            Result.m1866constructorimpl(unit);
                        }
                        if (z2) {
                            C994770bsu c994770bsu = C994770bsu.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("exclusiveCard:");
                            sb.append(c779802uP.LIZ);
                            String strRelease = StringBuilderCache.release(sb);
                            c994770bsu.getClass();
                            C994770bsu.LIZ("bottom_common_banner", "backup_exclusive", strRelease);
                        }
                        nearbyCommonDialogContainerLIZIZ2.setVisibility(i);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC979990bV4
    public final void LJIILIIL(PopupDataStruct data) {
        boolean z;
        boolean z2;
        Integer num;
        final C994720bsp c994720bsp;
        String strLJI;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(data, "data");
        final C994760bst c994760bstLIZ = C994700bsn.LIZ(data);
        Task.callInBackground(new ACallableS118S0200000_23(this, data, 1));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("预处理，是否是直塞券：");
        Integer num2 = c994760bstLIZ.LJ;
        boolean z3 = false;
        if (num2 != null && num2.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append("，是否是直塞底bar：");
        Integer num3 = c994760bstLIZ.LJFF;
        if (num3 != null && num3.intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append("，是否命中外部领券实验：");
        sb.append(NearbyDrawCouponConfig.LIZ());
        sb.append(",ignoreSendCoupon: ");
        sb.append(c994760bstLIZ.LIZJ);
        Logger.d("UserGrowthDevelopUtils", StringBuilderCache.release(sb));
        Integer num4 = c994760bstLIZ.LJ;
        if (((num4 != null && num4.intValue() == 1) || ((num = c994760bstLIZ.LJFF) != null && num.intValue() == 1)) && NearbyDrawCouponConfig.LIZ() && (c994720bsp = c994760bstLIZ.LIZLLL) != null && (strLJI = c994720bsp.LJI()) != null) {
            Boolean bool = c994760bstLIZ.LIZJ;
            Boolean bool2 = Boolean.TRUE;
            boolean zAreEqual = Intrinsics.areEqual(bool, bool2);
            if (strLJI.length() > 0) {
                z3 = true;
            }
            if (z3 && !zAreEqual) {
                this.LJIILIIL.put("outer_draw_coupon", bool2);
                this.LJIILIIL.put("trans_coupon_data", strLJI);
            }
            ConcurrentHashMap<String, Object> concurrentHashMap = this.LJIILIIL;
            Boolean bool3 = Boolean.FALSE;
            concurrentHashMap.put("outer_draw_coupon_success", bool3);
            this.LJIILIIL.put("outer_draw_coupon_is_finish", bool3);
            final JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("trans_coupon_data", strLJI);
            C973970bLM c973970bLM = C973960bLL.LIZ;
            jsonObject.addProperty("location_permission", Boolean.valueOf(C990220blZ.LIZ()));
            ConcurrentHashMap<String, Object> concurrentHashMap2 = this.LJIILIIL;
            try {
                objCreateFailure = GsonUtil.getGson().toJson(new C994820bsz(jsonObject.toString(), null));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.com16.po.fee17.fee85", "tryDrawCoupon", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = "";
            }
            concurrentHashMap2.put("outer_draw_coupon_info", objCreateFailure);
            Task.callInBackground(new Callable() { // from class: X.0bsl
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String str;
                    Long lLJJLIIIJLJLI;
                    Long lLJJLIIIJLJLI2;
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C972830bJW<CommonDialogPerfManager> c972830bJW = CommonDialogPerfManager.LJFF;
                        CommonDialogPerfManager commonDialogPerfManagerLIZ = C973570bKi.LIZ(this.a.LIZIZ.getPageType());
                        if (commonDialogPerfManagerLIZ != null && commonDialogPerfManagerLIZ.LJ <= 0) {
                            commonDialogPerfManagerLIZ.LJ = System.currentTimeMillis();
                        }
                        String string = jsonObject.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        C09I5<SendLaunchResponse> c09i5LIZ = C18RJ.LIZ(string);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        SendLaunchResponse sendLaunchResponse = (SendLaunchResponse) com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZJ(c09i5LIZ);
                        if (sendLaunchResponse != null && (lLJJLIIIJLJLI = sendLaunchResponse.LJJLIIIJLJLI()) != null && lLJJLIIIJLJLI.longValue() > 0) {
                            C994720bsp c994720bsp2 = c994720bsp;
                            if (sendLaunchResponse != null) {
                                lLJJLIIIJLJLI2 = sendLaunchResponse.LJJLIIIJLJLI();
                            } else {
                                lLJJLIIIJLJLI2 = null;
                            }
                            c994720bsp2.LJII(lLJJLIIIJLJLI2);
                        }
                        if (c09i5LIZ instanceof C09I9) {
                            str = "success";
                        } else {
                            str = "fail";
                        }
                        if (Intrinsics.areEqual(str, "success")) {
                            FeedCommonDialog feedCommonDialog = this.a;
                            String string2 = jsonObject.toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            feedCommonDialog.LJIJJLI(string2, c09i5LIZ, c994760bstLIZ);
                        } else {
                            FeedCommonDialog feedCommonDialog2 = this.a;
                            String string3 = jsonObject.toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                            feedCommonDialog2.LJIJJ(string3, c09i5LIZ, c994760bstLIZ);
                        }
                        C994710bso c994710bso = C994710bso.LIZ;
                        C994760bst c994760bst = c994760bstLIZ;
                        NearbyPageType pageType = this.a.LIZIZ.getPageType();
                        c994710bso.getClass();
                        C994710bso.LIZ(str, jCurrentTimeMillis2 - jCurrentTimeMillis, c994760bst, pageType);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.com16.po.fee17.FeedCommonDialog$tryDrawCoupon$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
                        FeedCommonDialog feedCommonDialog3 = this.a;
                        String string4 = jsonObject.toString();
                        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                        feedCommonDialog3.getClass();
                        try {
                            feedCommonDialog3.LJIILIIL.put("outer_draw_coupon_is_finish", Boolean.TRUE);
                            Gson gson = GsonUtil.getGson();
                            SendLaunchResponse sendLaunchResponse2 = new SendLaunchResponse();
                            sendLaunchResponse2.error_code = -1;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("未知错误，");
                            sb2.append(e.getMessage());
                            sendLaunchResponse2.message = StringBuilderCache.release(sb2);
                            feedCommonDialog3.LJIJI(gson.toJson(new C994820bsz(string4, sendLaunchResponse2)), null, false);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bi.com.com16.po.fee17.fee85", "onDrawCouponException", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        LJIL(data, c994760bstLIZ);
    }

    public FeedCommonDialog(ICommonResourceAbility iCommonResourceAbility, InterfaceC973680bKt context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = iCommonResourceAbility;
        this.LIZIZ = context;
        this.LIZJ = "dialog";
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 246));
        this.LJIIJJI = 2;
        this.LJIIL = new C994950btC();
        this.LJIILIIL = new ConcurrentHashMap<>();
        this.LJIILL = LiveAudienceAvatarConfig.DEFAULT;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 245));
    }

    public final C781300Ue5 LJIILL(ICommonResourceAbility.DialogVoidType dialogVoidType, String str) {
        C781300Ue5 c781300Ue5LIZIZ;
        C781300Ue5 c781300Ue5LIZIZ2;
        if (Intrinsics.areEqual(str, "banner")) {
            ICommonResourceAbility iCommonResourceAbility = this.LIZ;
            if (iCommonResourceAbility == null || (c781300Ue5LIZIZ2 = iCommonResourceAbility.LIZIZ(dialogVoidType, "bottom_bar", "default")) == null) {
                return new C781300Ue5(false, null, null, null, null, null, 62);
            }
            return c781300Ue5LIZIZ2;
        }
        ICommonResourceAbility iCommonResourceAbility2 = this.LIZ;
        if (iCommonResourceAbility2 != null && (c781300Ue5LIZIZ = iCommonResourceAbility2.LIZIZ(dialogVoidType, "dialog", "common_dialog")) != null) {
            return c781300Ue5LIZIZ;
        }
        return new C781300Ue5(false, null, null, null, null, null, 62);
    }

    public final void LJJI(String str, boolean z) {
        String str2;
        String str3;
        if (Intrinsics.areEqual(str, "dialog")) {
            str2 = "dialog";
        } else {
            str2 = "bottom_bar";
        }
        if (Intrinsics.areEqual(str, "dialog")) {
            str3 = "common_dialog";
        } else {
            str3 = "default";
        }
        C979490bUG.LIZ(new C978570bSm(str2, str3, z), this.LIZIZ.getPageType());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility.DialogVoidType LJIILLIIL(java.lang.Integer r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "banner"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            java.lang.String r1 = "dialog"
            if (r0 == 0) goto L35
            java.lang.String r0 = r2.LJIIIIZZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L2e
            com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility$DialogVoidType r0 = com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility.DialogVoidType.NONE
            int r1 = r0.getCode()
            if (r3 == 0) goto L2e
            int r0 = r3.intValue()
            if (r0 != r1) goto L2e
            int r1 = r3.intValue()
        L24:
            X.0bYt r0 = com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility.DialogVoidType.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility$DialogVoidType r0 = X.C982360bYt.LIZ(r1)
            return r0
        L2e:
            com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility$DialogVoidType r0 = com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility.DialogVoidType.NORMAL
            int r1 = r0.getCode()
            goto L24
        L35:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r0 == 0) goto L4f
            X.0bYt r1 = com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility.DialogVoidType.Companion
            com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility$DialogVoidType r0 = com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility.DialogVoidType.COLD_START
            int r0 = r0.getCode()
            int r0 = X.C547560LSt.LIZIZ(r0, r3)
            r1.getClass()
            com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility$DialogVoidType r0 = X.C982360bYt.LIZ(r0)
            return r0
        L4f:
            com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility$DialogVoidType r0 = com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility.DialogVoidType.NORMAL
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.FeedCommonDialog.LJIILLIIL(java.lang.Integer, java.lang.String):com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility$DialogVoidType");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(final com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct r25, X.C994760bst r26) {
        /*
            Method dump skipped, instructions count: 987
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.FeedCommonDialog.LJIL(com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct, X.0bst):void");
    }

    public final void LJIJI(String str, Long l, boolean z) {
        CompletableDeferred<Boolean> completableDeferred = this.LJIILJJIL;
        if (completableDeferred != null && completableDeferred.isCompleted()) {
            MapModeKtxKt.runOnUiThread(this, 0L, new FeedCommonDialog$notifyLynxDrawCouponResult$notifyOnMainThread$1(this, z, l, str));
        } else {
            if (this.LJIILJJIL == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FeedCommonDialog$notifyLynxDrawCouponResult$1(this, z, l, str, null), 2, null);
        }
    }

    @Override // X.InterfaceC995170btY
    public final void LIZIZ(int i, String str, boolean z) {
        RefreshType refreshTypeLIZIZ;
        NearbyC2PartlyRefreshViewModel nearbyC2PartlyRefreshViewModelLIZ;
        if (!C989900bl3.LJIILIIL(this.LIZIZ.getPageType()) && (refreshTypeLIZIZ = C975660bO5.LIZIZ(i)) != null) {
            if (refreshTypeLIZIZ.isJsbRefreshFeed() && z && (nearbyC2PartlyRefreshViewModelLIZ = C976300bP7.LIZ(this.LIZIZ.getFragment())) != null && nearbyC2PartlyRefreshViewModelLIZ.Yk1(this.LIZIZ.getFragment())) {
                RefreshType refreshTypeLIZ = C975660bO5.LIZ(refreshTypeLIZIZ);
                if (refreshTypeLIZ != null) {
                    this.LIZIZ.LIZLLL(new C973600bKl(RefreshScene.NOW, refreshTypeLIZ, new C976430bPK(str, null, 6), null, null, null, false, null, 0, BuildConfig.VERSION_CODE));
                    return;
                }
                return;
            }
            this.LIZIZ.LIZLLL(new C973600bKl(RefreshScene.NOW, refreshTypeLIZIZ, new C976430bPK(str, null, 6), null, null, null, false, null, 0, BuildConfig.VERSION_CODE));
        }
    }

    public final void LJIJJ(String str, C09I5<SendLaunchResponse> c09i5, C994760bst c994760bst) {
        String strLIZIZ;
        int iIntValue;
        Integer numLIZ;
        this.LJIILIIL.put("outer_draw_coupon_success", Boolean.FALSE);
        Exception excLIZLLL = com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZLLL(c09i5);
        if (excLIZLLL == null || (strLIZIZ = C1341360ktv.LIZIZ(excLIZLLL)) == null) {
            strLIZIZ = "";
        }
        Exception excLIZLLL2 = com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZLLL(c09i5);
        int i = -1;
        if (excLIZLLL2 != null && (numLIZ = C1341360ktv.LIZ(excLIZLLL2)) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = -1;
        }
        SendLaunchResponse sendLaunchResponse = new SendLaunchResponse();
        sendLaunchResponse.error_code = iIntValue;
        sendLaunchResponse.message = strLIZIZ;
        BaseResponse baseResponse = (BaseResponse) com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZJ(c09i5);
        if (baseResponse != null) {
            i = baseResponse.status_code;
        }
        sendLaunchResponse.status_code = i;
        String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), new C994820bsz(str, sendLaunchResponse));
        this.LJIILIIL.put("outer_draw_coupon_info", json);
        this.LJIILIIL.put("outer_draw_coupon_is_finish", Boolean.TRUE);
        LJIJI(json, null, false);
        C994710bso c994710bso = C994710bso.LIZ;
        NearbyPageType pageType = this.LIZIZ.getPageType();
        c994710bso.getClass();
        C994710bso.LIZJ("fail", c994760bst, pageType, strLIZIZ);
    }

    public final void LJIJJLI(String str, C09I5<SendLaunchResponse> c09i5, C994760bst c994760bst) {
        long jLongValue;
        Long lLJJLIIIJLJLI;
        Long lLJJLIIIJLJLI2;
        String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), new C994820bsz(str, (SendLaunchResponse) com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZJ(c09i5)));
        ConcurrentHashMap<String, Object> concurrentHashMap = this.LJIILIIL;
        Boolean bool = Boolean.TRUE;
        concurrentHashMap.put("outer_draw_coupon_success", bool);
        ConcurrentHashMap<String, Object> concurrentHashMap2 = this.LJIILIIL;
        SendLaunchResponse sendLaunchResponse = (SendLaunchResponse) com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZJ(c09i5);
        if (sendLaunchResponse != null && (lLJJLIIIJLJLI2 = sendLaunchResponse.LJJLIIIJLJLI()) != null) {
            jLongValue = lLJJLIIIJLJLI2.longValue();
        } else {
            jLongValue = 0;
        }
        concurrentHashMap2.put("outer_draw_coupon_ticket_id", Long.valueOf(jLongValue));
        this.LJIILIIL.put("outer_draw_coupon_info", json);
        this.LJIILIIL.put("outer_draw_coupon_is_finish", bool);
        SendLaunchResponse sendLaunchResponse2 = (SendLaunchResponse) com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZJ(c09i5);
        if (sendLaunchResponse2 != null) {
            lLJJLIIIJLJLI = sendLaunchResponse2.LJJLIIIJLJLI();
        } else {
            lLJJLIIIJLJLI = null;
        }
        LJIJI(json, lLJJLIIIJLJLI, true);
        C994710bso c994710bso = C994710bso.LIZ;
        NearbyPageType pageType = this.LIZIZ.getPageType();
        c994710bso.getClass();
        C994710bso.LIZJ("success", c994760bst, pageType, "");
    }

    public final void LJJ(boolean z, String str, boolean z2, C781310Ue6 c781310Ue6) {
        List<Integer> exclusiveCard;
        Integer popAvoidType;
        CommonDataStruct commonData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateShowStatus show = ");
        sb.append(z);
        sb.append(" , style = ");
        sb.append(str);
        sb.append(" , exclusiveCard = ");
        PopupDataStruct popupDataStruct = this.LJ;
        List<Integer> exclusiveCard2 = null;
        if (popupDataStruct != null) {
            exclusiveCard = popupDataStruct.getExclusiveCard();
        } else {
            exclusiveCard = null;
        }
        sb.append(exclusiveCard);
        sb.append(" , isFromModalDismiss = ");
        sb.append(z2);
        Logger.d("CommonDialogHandler", StringBuilderCache.release(sb));
        PopupDataStruct popupDataStruct2 = this.LJ;
        if (popupDataStruct2 != null && (commonData = popupDataStruct2.getCommonData()) != null) {
            popAvoidType = commonData.getPopAvoidType();
        } else {
            popAvoidType = null;
        }
        ICommonResourceAbility.DialogVoidType dialogVoidTypeLJIILLIIL = LJIILLIIL(popAvoidType, str);
        InterfaceC973680bKt interfaceC973680bKt = this.LIZIZ;
        PopupDataStruct popupDataStruct3 = this.LJ;
        if (popupDataStruct3 != null) {
            exclusiveCard2 = popupDataStruct3.getExclusiveCard();
        }
        interfaceC973680bKt.LIZLLL(new C980000bV5(z, dialogVoidTypeLJIILLIIL, str, exclusiveCard2, c781310Ue6));
    }

    @Override // X.InterfaceC995170btY
    public final void LJII(boolean z, String style, boolean z2, C781310Ue6 c781310Ue6) {
        String scene;
        Long lValueOf;
        Boolean boolValueOf;
        CommonDataStruct commonData;
        Intrinsics.checkNotNullParameter(style, "style");
        this.LJFF = z;
        C994710bso c994710bso = C994710bso.LIZ;
        PopupDataStruct popupDataStruct = this.LJ;
        if (popupDataStruct != null && (commonData = popupDataStruct.getCommonData()) != null) {
            scene = commonData.getScene();
        } else {
            scene = null;
        }
        String str = "";
        if (scene != null) {
            str = scene;
        }
        NearbyPageType pageType = this.LIZIZ.getPageType();
        if (this.LJIIIZ != null) {
            lValueOf = Long.valueOf(System.currentTimeMillis() - C547560LSt.LIZJ(0L, this.LJIIIZ));
        } else {
            lValueOf = null;
        }
        String str2 = this.LJIILL;
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.LIZIZ.LIZ();
        if (interfaceC981650bXkLIZ != null) {
            boolValueOf = Boolean.valueOf(interfaceC981650bXkLIZ.LIZJ());
        } else {
            boolValueOf = null;
        }
        C994710bso.LIZIZ(c994710bso, true, style, str, pageType, null, lValueOf, str2, boolValueOf, z2, 16);
        this.LJIIIZ = null;
        if (!Intrinsics.areEqual(this.LJIIIIZZ, style)) {
            LJJ(true, style, z2, c781310Ue6);
        }
        if (Intrinsics.areEqual(String.valueOf(((C994810bsy) CouponFrameworkOptConfig.LIZIZ.getValue()).LIZ()), ProfileManager.VERSION) && ((Boolean) NearbyC2CommonDialogAtomicTaskHideFixSetting.LIZ.getValue()).booleanValue() && z2 && !Intrinsics.areEqual(style, "dialog") && Intrinsics.areEqual(this.LJIIIIZZ, "dialog")) {
            LJJI("dialog", false);
        }
        this.LJIIIIZZ = style;
        LJJI(style, true);
    }
}

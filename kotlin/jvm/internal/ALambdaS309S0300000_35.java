package kotlin.jvm.internal;

import X.AbstractC495700JPh;
import X.C0J50;
import X.C0JTV;
import X.C1771650w5w;
import X.C1771900w6L;
import X.C1774210wA4;
import X.C1774220wA5;
import X.C1790350wa6;
import X.C1790680wad;
import X.C1790730wai;
import X.C1791600wc7;
import X.C1793620wfN;
import X.C1793630wfO;
import X.C1793740wfZ;
import X.C1793770wfc;
import X.C1793840wfj;
import X.C1793850wfk;
import X.C1793870wfm;
import X.C1795780wir;
import X.C1801820wsb;
import X.C1802920wuN;
import X.C1802930wuO;
import X.C2254751D6w;
import X.C492770JEa;
import X.C496360JRv;
import X.C968630bCk;
import X.C968650bCm;
import X.C968660bCn;
import X.InterfaceC1790950wb4;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.alligator.tools.now.camera.NowCameraFragment;
import com.bytedance.alligator.tools.now.camera.shoot.album.NowCameraAlbumComponent;
import com.bytedance.alligator.tools.now.camera.shoot.permission.SystemPermissionComponent;
import com.bytedance.alligator.tools.now.camera.utils.SystemPermissionUtils;
import com.bytedance.bdp.app.miniapp.anniex.component.map.BdpLynxMap;
import com.bytedance.bdp.app.miniapp.anniex.component.map.LynxMap;
import com.bytedance.bdp.app.miniapp.se.business.calendar.CalendarServiceImpl;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback;
import com.bytedance.bdp.app.miniapp.se.subscribe.data.SubscribeResultModel;
import com.bytedance.bdp.app.miniapp.se.subscribe.entity.SubscribeMsgError;
import com.bytedance.bdp.app.miniapp.se.subscribe.service.SubscribeMessageService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpplatform.service.permission.BdpPermissionServiceImpl;
import com.bytedance.bdp.service.plug.map.model.BdpLocatePointStyle;
import com.bytedance.bdp.service.plug.map.model.BdpMap;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpScanCodeCallback;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniapp.handler.AbsInsertVideoPlayerApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.miniapp.handler.AbsUpdateVideoPlayerApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.open.aweme.InnerJoinUnionGroupApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.minigame.merge.miniapp.ad.manager.VideoInspireManager;
import com.minigame.merge.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy;
import com.minigame.merge.miniapp.component.nativeview.NativeComponentService;
import com.minigame.merge.miniapp.component.nativeview.video.InsertVideoPlayerApiHandler;
import com.minigame.merge.miniapp.component.nativeview.video.UpdateVideoPlayerApiHandler;
import com.minigame.merge.miniapp.livecast.message.LiveMessageDrawable;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.camera.VECameraController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.miniapp.utils.DataConvertUtils;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.pizza_impl.component.PzComponent;
import com.ss.android.ugc.aweme.pizza_impl.domain.PzDomain;
import com.ss.android.ugc.aweme.pizza_impl.engine.PzEngine;
import com.ss.android.ugc.closefriends.camera.shoot.album.IMAlbumWidget;
import com.ss.android.ugc.closefriends.camera.shoot.album.MomentAlbumWidget;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VESize;
import com.tt.miniapp.business.device.DeviceServiceImpl;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.liveplayer.apihandler.InsertLivePlayerApiHandler;
import com.tt.miniapp.component.nativeview.liveplayer.apihandler.OperateLivePlayerContextApiHandler;
import com.tt.miniapp.component.nativeview.liveplayer.apihandler.UpdateLivePlayerApiHandler;
import com.tt.miniapp.component.nativeview.map.MapUtil;
import com.tt.miniapp.component.nativeview.rtc.apihandler.InsertRtcRoomApiHandler;
import com.tt.miniapp.component.nativeview.rtc.apihandler.UpdateRtcRoomApiHandler;
import com.tt.miniapp.component.nativeview.rtc.model.RtcRoomModel;
import com.tt.miniapp.manager.SnapshotManager;
import com.tt.miniapp.video.prerender.TTVideoPrerender;
import com.tt.miniapp.webbridge.ComponentIDCreator;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ALambdaS309S0300000_35 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(C0J50 c0j50, C492770JEa c492770JEa, InnerJoinUnionGroupApiHandler innerJoinUnionGroupApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0j50;
        this.l1 = c492770JEa;
        this.l2 = innerJoinUnionGroupApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(C1793620wfN c1793620wfN, InsertRtcRoomApiHandler insertRtcRoomApiHandler, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1793620wfN;
        this.l2 = insertRtcRoomApiHandler;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(C1793630wfO c1793630wfO, UpdateRtcRoomApiHandler updateRtcRoomApiHandler, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1793630wfO;
        this.l2 = updateRtcRoomApiHandler;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(C1793840wfj c1793840wfj, InsertLivePlayerApiHandler insertLivePlayerApiHandler, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1793840wfj;
        this.l2 = insertLivePlayerApiHandler;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(C1793870wfm c1793870wfm, View view, OperateLivePlayerContextApiHandler operateLivePlayerContextApiHandler, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1793870wfm;
        this.l0 = view;
        this.l2 = operateLivePlayerContextApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(Activity activity, Bitmap bitmap, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = bitmap;
        this.l2 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(Activity activity, BdpShareBaseInfo bdpShareBaseInfo, BdpShareCallback bdpShareCallback, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l2 = bdpShareBaseInfo;
        this.l1 = bdpShareCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(BdpRouterService bdpRouterService, Activity activity, DeviceService.ScanCodeResultListener scanCodeResultListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpRouterService;
        this.l1 = activity;
        this.l2 = scanCodeResultListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS309S0300000_35(NowCameraFragment nowCameraFragment, NowCameraFragment nowCameraFragment2, SystemPermissionComponent systemPermissionComponent, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = nowCameraFragment;
        this.l0 = nowCameraFragment2;
        this.l1 = systemPermissionComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(BdpPermissionServiceImpl bdpPermissionServiceImpl, Activity activity, Ref.IntRef intRef, int i) {
        super(0);
        this.$t = i;
        this.l2 = bdpPermissionServiceImpl;
        this.l0 = activity;
        this.l1 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService bdpRouterService, DeviceServiceImpl deviceServiceImpl, DeviceService.ScanCodeResultListener scanCodeResultListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpRouterService;
        this.l2 = deviceServiceImpl;
        this.l1 = scanCodeResultListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(ReadableMap readableMap, BdpLynxMap bdpLynxMap, Callback callback, int i) {
        super(0);
        this.$t = i;
        this.l1 = readableMap;
        this.l2 = bdpLynxMap;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(VideoInspireManager videoInspireManager, BdpAppContext bdpAppContext, ShareInfoModel shareInfoModel, int i) {
        super(0);
        this.$t = i;
        this.l2 = videoInspireManager;
        this.l0 = bdpAppContext;
        this.l1 = shareInfoModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS309S0300000_35(LaunchAppStrategy launchAppStrategy, LaunchAppStrategy launchAppStrategy2, Function0<Unit> function0, Function0<Unit> function02) {
        super(0);
        this.$t = function02;
        this.l2 = launchAppStrategy;
        this.l0 = launchAppStrategy2;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(LiveMessageDrawable liveMessageDrawable, File file, TextView textView, int i) {
        super(0);
        this.$t = i;
        this.l2 = liveMessageDrawable;
        this.l0 = file;
        this.l1 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(PzEngine pzEngine, C1790730wai c1790730wai, InterfaceC1790950wb4 interfaceC1790950wb4, int i) {
        super(0);
        this.$t = i;
        this.l2 = pzEngine;
        this.l0 = c1790730wai;
        this.l1 = interfaceC1790950wb4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS309S0300000_35(PzEngine pzEngine, PzEngine pzEngine2, List<? extends InterfaceC1790950wb4> list, List<InterfaceC1790950wb4> list2) {
        super(0);
        this.$t = list2;
        this.l2 = pzEngine;
        this.l0 = pzEngine2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(MomentAlbumWidget momentAlbumWidget, FragmentActivity fragmentActivity, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l2 = momentAlbumWidget;
        this.l1 = fragmentActivity;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(VESize vESize, VESize vESize2, ICameraController iCameraController, int i) {
        super(0);
        this.$t = i;
        this.l1 = vESize;
        this.l2 = vESize2;
        this.l0 = iCameraController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(VESize vESize, VESize vESize2, VECameraController vECameraController, int i) {
        super(0);
        this.$t = i;
        this.l1 = vESize;
        this.l2 = vESize2;
        this.l0 = vECameraController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(UpdateLivePlayerApiHandler updateLivePlayerApiHandler, C1793740wfZ c1793740wfZ, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l2 = updateLivePlayerApiHandler;
        this.l0 = c1793740wfZ;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS309S0300000_35(JSONArray jSONArray, JSONArray jSONArray2, SubscribeMessageService subscribeMessageService, ExtendDataFetchListener<Map<String, SubscribeResultModel>, SubscribeMsgError> extendDataFetchListener) {
        super(0);
        this.$t = extendDataFetchListener;
        this.l1 = jSONArray;
        this.l2 = jSONArray2;
        this.l0 = subscribeMessageService;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        ((NowCameraAlbumComponent) aLambdaS309S0300000_35.l2).LIZJ((FragmentActivity) aLambdaS309S0300000_35.l1, (Fragment) aLambdaS309S0300000_35.l0, true);
        ((NowCameraAlbumComponent) aLambdaS309S0300000_35.l2).LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        ((VideoInspireManager) aLambdaS309S0300000_35.l2).LIZIZ((BdpAppContext) aLambdaS309S0300000_35.l0, (ShareInfoModel) aLambdaS309S0300000_35.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        BdpRouterService bdpRouterService = (BdpRouterService) aLambdaS309S0300000_35.l0;
        Activity activity = (Activity) aLambdaS309S0300000_35.l1;
        final DeviceService.ScanCodeResultListener scanCodeResultListener = (DeviceService.ScanCodeResultListener) aLambdaS309S0300000_35.l2;
        bdpRouterService.openScanCode(activity, new BdpScanCodeCallback() { // from class: X.0wwM
            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpScanCodeCallback
            public final void isSupport(boolean z) {
                if (!z) {
                    scanCodeResultListener.onNotSupport();
                }
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpScanCodeCallback
            public final void onFail(String str) {
                scanCodeResultListener.onScanCancel();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpScanCodeCallback
            public final void onSuccess(String str, String str2) {
                if (TextUtils.isEmpty(str)) {
                    scanCodeResultListener.onScanCancel();
                } else {
                    scanCodeResultListener.onScanSuccess(str, str2);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        ((IMAlbumWidget) aLambdaS309S0300000_35.l2).LIZIZ((FragmentActivity) aLambdaS309S0300000_35.l1, (Fragment) aLambdaS309S0300000_35.l0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS309S0300000_35 aLambdaS309S0300000_35) throws Resources.NotFoundException {
        ((MomentAlbumWidget) aLambdaS309S0300000_35.l2).LIZIZ((FragmentActivity) aLambdaS309S0300000_35.l1, (Fragment) aLambdaS309S0300000_35.l0, true);
        ((MomentAlbumWidget) aLambdaS309S0300000_35.l2).LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        ((CalendarServiceImpl) aLambdaS309S0300000_35.l2).startCheckCalendar((C1802920wuN) aLambdaS309S0300000_35.l1, (CalendarResultCallback) aLambdaS309S0300000_35.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        final ArrayList<String> arrayListJsonArray2List = JsonUtils.Companion.jsonArray2List((JSONArray) aLambdaS309S0300000_35.l1, true);
        final SubscribeMessageService subscribeMessageService = (SubscribeMessageService) aLambdaS309S0300000_35.l2;
        final ExtendDataFetchListener extendDataFetchListener = (ExtendDataFetchListener) aLambdaS309S0300000_35.l0;
        subscribeMessageService.requestSpecificTemplateInfo(arrayListJsonArray2List, new C1801820wsb(arrayListJsonArray2List) { // from class: X.0wsT
            @Override // X.C1801820wsb
            public final void LIZ(SubscribeMsgError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                if (error == SubscribeMsgError.NETWORK_UNAVAILABLE) {
                    extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_NETWORK_DISABLED, null));
                } else {
                    extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) error, (SubscribeMsgError) null));
                }
            }

            @Override // X.C1801820wsb
            public final void LIZIZ(boolean z, List<C1801750wsU> list, C1801790wsY c1801790wsY) {
                if (list == null) {
                    extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("subscribe template info is null", null));
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                List<C1801750wsU> listFilterTemplates = subscribeMessageService.filterTemplates(z, list, linkedHashMap, extendDataFetchListener);
                if (listFilterTemplates != null && !listFilterTemplates.isEmpty()) {
                    if (c1801790wsY == null) {
                        extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createInternalError("subscribe dialog info is null", null));
                        return;
                    } else {
                        subscribeMessageService.requestSubscribeAuth(listFilterTemplates, c1801790wsY, list, linkedHashMap, extendDataFetchListener);
                        return;
                    }
                }
                BdpLogger.i("SubscribeMessageService", "filtered templates return empty");
                Collection collectionValues = linkedHashMap.values();
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        if (((SubscribeResultModel) it.next()).LIZIZ) {
                            subscribeMessageService.uploadSubscribe(false, null, list, linkedHashMap, extendDataFetchListener);
                            return;
                        }
                    }
                }
                extendDataFetchListener.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) SubscribeMsgError.TEMPLATES_SWITCHES_ALL_OFF, (SubscribeMsgError) null));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        ((BdpPermissionServiceImpl) aLambdaS309S0300000_35.l2).LIZLLL((Activity) aLambdaS309S0300000_35.l0, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, new int[]{0});
        ((Ref.IntRef) aLambdaS309S0300000_35.l1).element = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((C0J50) aLambdaS309S0300000_35.l0, (C492770JEa) aLambdaS309S0300000_35.l1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(((InnerJoinUnionGroupApiHandler) aLambdaS309S0300000_35.l2).getContext().getCurrentActivity(), 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        ((VideoInspireManager) aLambdaS309S0300000_35.l2).LIZIZ((BdpAppContext) aLambdaS309S0300000_35.l0, (ShareInfoModel) aLambdaS309S0300000_35.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        if (!((VESize) aLambdaS309S0300000_35.l1).equals((VESize) aLambdaS309S0300000_35.l2)) {
            VECameraCapture vECameraCapture = ((VECameraController) aLambdaS309S0300000_35.l0).A;
            VESize vESize = (VESize) aLambdaS309S0300000_35.l2;
            vECameraCapture.LLILL(new VESize(vESize.height, vESize.width));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        IRouterDepend routerDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend();
        if (routerDepend != null) {
            Activity activity = (Activity) aLambdaS309S0300000_35.l0;
            GlobalMicroAppParams.MicroShareInfo microShareInfoConvertToMicroShareInfo = DataConvertUtils.convertToMicroShareInfo((BdpShareBaseInfo) aLambdaS309S0300000_35.l2);
            final BdpShareCallback bdpShareCallback = (BdpShareCallback) aLambdaS309S0300000_35.l1;
            routerDepend.openFancyQrCodeDialog(activity, microShareInfoConvertToMicroShareInfo, new OnMicroShareEventListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.BdpShareServiceImpl$openFancyQrCodeDialog$1$1
                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onDialogClick(String str, String str2) {
                    OnMicroShareEventListener.CC.$default$onDialogClick(this, str, str2);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onDialogHide(String str) {
                    OnMicroShareEventListener.CC.$default$onDialogHide(this, str);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onDialogShow(String str) {
                    OnMicroShareEventListener.CC.$default$onDialogShow(this, str);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onFail(String str, List list) {
                    onFail(str);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onItemClick(String shareType, boolean z) {
                    Intrinsics.checkNotNullParameter(shareType, "shareType");
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final /* synthetic */ void onSuccess(String str, List list) {
                    onSuccess(str);
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onCancel(String resultJsonStr) {
                    Intrinsics.checkNotNullParameter(resultJsonStr, "resultJsonStr");
                    BdpShareCallback bdpShareCallback2 = bdpShareCallback;
                    if (bdpShareCallback2 != null) {
                        bdpShareCallback2.onCancel(resultJsonStr);
                    }
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onFail(String resultJsonStr) {
                    Intrinsics.checkNotNullParameter(resultJsonStr, "resultJsonStr");
                    BdpShareCallback bdpShareCallback2 = bdpShareCallback;
                    if (bdpShareCallback2 != null) {
                        bdpShareCallback2.onFail(resultJsonStr, null);
                    }
                }

                @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener
                public final void onSuccess(String resultJsonStr) {
                    Intrinsics.checkNotNullParameter(resultJsonStr, "resultJsonStr");
                    BdpShareCallback bdpShareCallback2 = bdpShareCallback;
                    if (bdpShareCallback2 != null) {
                        bdpShareCallback2.onSuccess(resultJsonStr, null);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        File fileSaveSnapshotFile = SnapshotManager.saveSnapshotFile((Activity) aLambdaS309S0300000_35.l0, SnapshotManager.compressSnapshot((Bitmap) aLambdaS309S0300000_35.l1));
        if (fileSaveSnapshotFile != null) {
            ((Intent) aLambdaS309S0300000_35.l2).putExtra("snapshot_file_path", fileSaveSnapshotFile.getAbsolutePath());
        }
        BdpPool.runOnMain(new ALambdaS560S0200000_35((Activity) aLambdaS309S0300000_35.l0, (Intent) aLambdaS309S0300000_35.l2, 50));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        File fileSaveSnapshotFile = SnapshotManager.saveSnapshotFile((Activity) aLambdaS309S0300000_35.l0, SnapshotManager.compressSnapshot((Bitmap) aLambdaS309S0300000_35.l1));
        if (fileSaveSnapshotFile != null) {
            ((Intent) aLambdaS309S0300000_35.l2).putExtra("snapshot_file_path", fileSaveSnapshotFile.getAbsolutePath());
        }
        BdpPool.runOnMain(new ALambdaS560S0200000_35((Activity) aLambdaS309S0300000_35.l0, (Intent) aLambdaS309S0300000_35.l2, 52));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        File fileSaveSnapshotFile = SnapshotManager.saveSnapshotFile((Activity) aLambdaS309S0300000_35.l0, SnapshotManager.compressSnapshot((Bitmap) aLambdaS309S0300000_35.l1));
        if (fileSaveSnapshotFile != null) {
            ((Intent) aLambdaS309S0300000_35.l2).putExtra("snapshot_file_path", fileSaveSnapshotFile.getAbsolutePath());
        }
        BdpPool.runOnMain(new ALambdaS560S0200000_35((Activity) aLambdaS309S0300000_35.l0, (Intent) aLambdaS309S0300000_35.l2, 54));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        boolean z;
        C2254751D6w c2254751D6w = C2254751D6w.LIZIZ;
        String str = ((PzEngine) aLambdaS309S0300000_35.l2).LIZIZ;
        if (((C1790730wai) aLambdaS309S0300000_35.l0).LIZ == 0) {
            z = true;
        } else {
            z = false;
        }
        c2254751D6w.LIZLLL(str, new C968650bCm(z, ((PzComponent) ((InterfaceC1790950wb4) aLambdaS309S0300000_35.l1)).id(), "consume", ((C1790730wai) aLambdaS309S0300000_35.l0).LIZIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        boolean z;
        C2254751D6w c2254751D6w = C2254751D6w.LIZIZ;
        String str = ((PzEngine) aLambdaS309S0300000_35.l2).LIZIZ;
        if (((C1790730wai) aLambdaS309S0300000_35.l0).LIZ == 0) {
            z = true;
        } else {
            z = false;
        }
        c2254751D6w.LIZLLL(str, new C968650bCm(z, ((PzComponent) ((InterfaceC1790950wb4) aLambdaS309S0300000_35.l1)).id(), "hide", ((C1790730wai) aLambdaS309S0300000_35.l0).LIZIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        boolean z;
        C2254751D6w c2254751D6w = C2254751D6w.LIZIZ;
        String str = ((PzEngine) aLambdaS309S0300000_35.l2).LIZIZ;
        if (((C1790730wai) aLambdaS309S0300000_35.l0).LIZ == 0) {
            z = true;
        } else {
            z = false;
        }
        c2254751D6w.LIZLLL(str, new C968650bCm(z, ((PzComponent) ((InterfaceC1790950wb4) aLambdaS309S0300000_35.l1)).id(), "show", ((C1790730wai) aLambdaS309S0300000_35.l0).LIZIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService bdpRouterService = (com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService) aLambdaS309S0300000_35.l0;
        Activity currentActivity = ((DeviceServiceImpl) aLambdaS309S0300000_35.l2).getAppContext().getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        final DeviceService.ScanCodeResultListener scanCodeResultListener = (DeviceService.ScanCodeResultListener) aLambdaS309S0300000_35.l1;
        bdpRouterService.openScanCode(currentActivity, new BdpScanCodeCallback() { // from class: com.tt.miniapp.business.device.DeviceServiceImpl$scanCode$1$1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpScanCodeCallback
            public void isSupport(boolean z) {
                if (!z) {
                    scanCodeResultListener.onNotSupport();
                }
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpScanCodeCallback
            public void onFail(String str) {
                scanCodeResultListener.onScanCancel();
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpScanCodeCallback
            public void onSuccess(String str, String str2) {
                if (TextUtils.isEmpty(str)) {
                    scanCodeResultListener.onScanCancel();
                } else {
                    scanCodeResultListener.onScanSuccess(str, str2);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        if (!((VESize) aLambdaS309S0300000_35.l1).equals((VESize) aLambdaS309S0300000_35.l2)) {
            VECameraCapture vECameraCaptureLLJJI = ((ICameraController) aLambdaS309S0300000_35.l0).LLJJI();
            VESize vESize = (VESize) aLambdaS309S0300000_35.l2;
            vECameraCaptureLLJJI.LLILL(new VESize(vESize.height, vESize.width));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        try {
            NativeComponentService nativeComponentService = (NativeComponentService) ((UpdateVideoPlayerApiHandler) aLambdaS309S0300000_35.l2).getContext().getService(NativeComponentService.class);
            Integer num = ((AbsUpdateVideoPlayerApiHandler.ParamParser) aLambdaS309S0300000_35.l1).videoPlayerId;
            Intrinsics.checkNotNullExpressionValue(num, "paramParser.videoPlayerId");
            nativeComponentService.updateComponent(num.intValue(), ParamsProvider.Companion.from(((ApiInvokeInfo) aLambdaS309S0300000_35.l0).getJsonParams().toJson()), null);
            ((UpdateVideoPlayerApiHandler) aLambdaS309S0300000_35.l2).callbackOk();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.vi.UpdateVideoPlayerApiHandler$handleApi$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C0JTV.LIZJ(((UpdateVideoPlayerApiHandler) aLambdaS309S0300000_35.l2).LIZ, e.getMessage());
            UpdateVideoPlayerApiHandler updateVideoPlayerApiHandler = (UpdateVideoPlayerApiHandler) aLambdaS309S0300000_35.l2;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            updateVideoPlayerApiHandler.callbackUnknownError(message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        LynxMap lynxMap = null;
        Bitmap miniAppImagePath = MapUtil.parseMiniAppImagePath(((BdpLynxMap) aLambdaS309S0300000_35.l2).bdpAppContext, ((ReadableMap) aLambdaS309S0300000_35.l1).getString("iconPath"), null, 0, 0);
        if (miniAppImagePath == null) {
            ((Callback) aLambdaS309S0300000_35.l0).invoke(1, "iconPath is invalid");
        } else {
            LynxMap lynxMap2 = ((BdpLynxMap) aLambdaS309S0300000_35.l2).lynxMap;
            if (lynxMap2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lynxMap");
            } else {
                lynxMap = lynxMap2;
            }
            BdpMap mapContext = lynxMap.getMapContext();
            BdpLocatePointStyle bdpLocatePointStyle = new BdpLocatePointStyle();
            bdpLocatePointStyle.locationIcon(miniAppImagePath);
            mapContext.setMyLocatePointStyle(bdpLocatePointStyle);
            ((Callback) aLambdaS309S0300000_35.l0).invoke(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        C2254751D6w c2254751D6w = C2254751D6w.LIZIZ;
        String str = ((PzEngine) aLambdaS309S0300000_35.l2).LIZIZ;
        List list = (List) aLambdaS309S0300000_35.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1790950wb4) it.next()).id());
        }
        List list2 = (List) aLambdaS309S0300000_35.l1;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((InterfaceC1790950wb4) it2.next()).id());
        }
        c2254751D6w.LIZLLL(str, new C968660bCn(str, arrayList, arrayList2, CollectionsKt__CollectionsKt.emptyList()));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$25(kotlin.jvm.internal.ALambdaS309S0300000_35 r9) {
        /*
            X.1D6w r2 = X.C2254751D6w.LIZIZ
            java.lang.Object r0 = r9.l2
            com.ss.android.ugc.aweme.pizza_impl.domain.PzDomain r0 = (com.ss.android.ugc.aweme.pizza_impl.domain.PzDomain) r0
            java.lang.String r1 = r0.LIZ
            X.0bCk r3 = new X.0bCk
            java.lang.Object r0 = r9.l1
            X.0wc7 r0 = (X.C1791600wc7) r0
            boolean r4 = r0.LJ()
            java.lang.Object r0 = r9.l0
            X.0wb4 r0 = (X.InterfaceC1790950wb4) r0
            com.ss.android.ugc.aweme.pizza_impl.component.PzComponent r0 = (com.ss.android.ugc.aweme.pizza_impl.component.PzComponent) r0
            java.lang.String r5 = r0.id()
            java.lang.Object r0 = r9.l0
            X.0wb4 r0 = (X.InterfaceC1790950wb4) r0
            com.ss.android.ugc.aweme.pizza_impl.component.PzComponent r0 = (com.ss.android.ugc.aweme.pizza_impl.component.PzComponent) r0
            java.util.List r6 = r0.LJII()
            java.lang.Object r0 = r9.l0
            X.0wb4 r0 = (X.InterfaceC1790950wb4) r0
            com.ss.android.ugc.aweme.pizza_impl.component.PzComponent r0 = (com.ss.android.ugc.aweme.pizza_impl.component.PzComponent) r0
            X.0wad r0 = r0.LIZIZ
            if (r0 == 0) goto L54
            boolean r0 = r0.LJ
            r7 = 1
            if (r0 != r7) goto L54
        L35:
            java.lang.Object r0 = r9.l1
            X.0wc7 r0 = (X.C1791600wc7) r0
            java.lang.String r8 = r0.LIZIZ
            java.lang.Object r0 = r9.l2
            com.ss.android.ugc.aweme.pizza_impl.domain.PzDomain r0 = (com.ss.android.ugc.aweme.pizza_impl.domain.PzDomain) r0
            X.0wa6 r0 = r0.LIZIZ
            if (r0 == 0) goto L52
            int r0 = r0.LJIIIZ
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
        L49:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r2.LIZLLL(r1, r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L52:
            r9 = 0
            goto L49
        L54:
            r7 = 0
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS309S0300000_35.invoke$25(kotlin.jvm.internal.ALambdaS309S0300000_35):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        Integer numValueOf;
        C2254751D6w c2254751D6w = C2254751D6w.LIZIZ;
        String str = ((PzDomain) aLambdaS309S0300000_35.l2).LIZ;
        boolean zLJ = ((C1791600wc7) aLambdaS309S0300000_35.l1).LJ();
        String strId = ((PzComponent) ((InterfaceC1790950wb4) aLambdaS309S0300000_35.l0)).id();
        List<String> listLJII = ((PzComponent) ((InterfaceC1790950wb4) aLambdaS309S0300000_35.l0)).LJII();
        C1790680wad c1790680wad = ((PzComponent) ((InterfaceC1790950wb4) aLambdaS309S0300000_35.l0)).LIZIZ;
        boolean z = false;
        if (c1790680wad != null && c1790680wad.LJ) {
            z = true;
        }
        C1791600wc7 c1791600wc7 = (C1791600wc7) aLambdaS309S0300000_35.l1;
        String str2 = c1791600wc7.LIZIZ;
        boolean zLIZ = c1791600wc7.LIZ();
        C1790350wa6 c1790350wa6 = ((PzDomain) aLambdaS309S0300000_35.l2).LIZIZ;
        if (c1790350wa6 != null) {
            numValueOf = Integer.valueOf(c1790350wa6.LJIIIZ);
        } else {
            numValueOf = null;
        }
        c2254751D6w.LIZLLL(str, new C968630bCk(zLJ, strId, listLJII, z, str2, zLIZ, numValueOf));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        try {
            RtcRoomModel rtcRoomModel = ((C1793620wfN) aLambdaS309S0300000_35.l1).LIZ;
            Intrinsics.checkNotNullExpressionValue(rtcRoomModel, "paramParser.params");
            ((InsertRtcRoomApiHandler) aLambdaS309S0300000_35.l2).doInsertRtcRoom(rtcRoomModel, ((ApiInvokeInfo) aLambdaS309S0300000_35.l0).getJsonParams().toJson());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.rt.apihandler.InsertRtcRoomApiHandler$handleApi$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppRtc_InsertRtcRoom", e);
            ((InsertRtcRoomApiHandler) aLambdaS309S0300000_35.l2).callbackInternalError("internal error");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        Integer num;
        C1771650w5w c1771650w5w = (C1771650w5w) ((NowCameraFragment) aLambdaS309S0300000_35.l2).f5232m.getValue();
        if (c1771650w5w != null && (num = c1771650w5w.f) != null) {
            SystemPermissionComponent systemPermissionComponent = (SystemPermissionComponent) aLambdaS309S0300000_35.l0;
            int iIntValue = num.intValue();
            View view = systemPermissionComponent.LJII;
            if (view != null) {
                view.setAccessibilityTraversalAfter(iIntValue);
            }
        }
        View view2 = ((SystemPermissionComponent) aLambdaS309S0300000_35.l0).LJII;
        if (view2 != null) {
            view2.setAccessibilityTraversalBefore(R.id.x78);
        }
        ((Function0) aLambdaS309S0300000_35.l1).invoke();
        Context contextRequireContext = ((NowCameraFragment) aLambdaS309S0300000_35.l2).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Context contextRequireContext2 = ((NowCameraFragment) aLambdaS309S0300000_35.l2).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        Context contextRequireContext3 = ((NowCameraFragment) aLambdaS309S0300000_35.l2).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        C1771900w6L.LIZ("layer_permission_page", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "close_friends_moment"), TuplesKt.to("camera", String.valueOf(SystemPermissionUtils.LIZIZ(contextRequireContext) ? 1 : 0)), TuplesKt.to("mic", String.valueOf(C1795780wir.LIZ().LJII().LJIIJ(contextRequireContext2) ? 1 : 0)), TuplesKt.to("storage", String.valueOf(SystemPermissionUtils.LJ(contextRequireContext3) ? 1 : 0))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        BdpGameHostBaseUIService bdpGameHostBaseUIService = (BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class);
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        builder.setParams(null);
        builder.setTitle("");
        String strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f1159e3);
        Intrinsics.checkNotNullExpressionValue(strLJIIJJI, "getString(R.string.microapp_m_launch_to_app)");
        String str = String.format(strLJIIJJI, Arrays.copyOf(new Object[]{((LaunchAppStrategy) aLambdaS309S0300000_35.l2).LIZLLL.appName}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        builder.setContent(str);
        builder.showCancel(true);
        builder.setCancelText(C496360JRv.LJIIJJI(R.string.__res_0x7f115a1c));
        builder.setCancelColor("");
        builder.setConfirmText(C496360JRv.LJIIJJI(R.string.__res_0x7f115958));
        builder.setConfirmColor(null);
        BdpModalConfig bdpModalConfigBuild = builder.build();
        Activity currentActivity = ((LaunchAppStrategy) aLambdaS309S0300000_35.l2).LIZJ.getCurrentActivity();
        if (currentActivity == null) {
            ((Function0) aLambdaS309S0300000_35.l0).invoke();
        } else {
            final Function0 function0 = (Function0) aLambdaS309S0300000_35.l1;
            final Function0 function02 = (Function0) aLambdaS309S0300000_35.l0;
            bdpGameHostBaseUIService.showModal(currentActivity, bdpModalConfigBuild, new BdpShowModalCallback() { // from class: X.0wwL
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onConfirmClickWithContent(String str2) {
                    BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str2);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onShow() {
                    BdpShowModalCallback.CC.$default$onShow(this);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final void onCancelClick() {
                    function02.invoke();
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final void onConfirmClick() {
                    function0.invoke();
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        try {
            ExtendDataFetchResult<AbstractC495700JPh, NativeComponentService.ComponentServiceError> extendDataFetchResultCreateComponent = ((NativeComponentService) ((InsertVideoPlayerApiHandler) aLambdaS309S0300000_35.l2).getContext().getService(NativeComponentService.class)).createComponent(((AbsInsertVideoPlayerApiHandler.ParamParser) aLambdaS309S0300000_35.l1).params.webViewId, UGCMonitor.TYPE_VIDEO, View.generateViewId(), ParamsProvider.Companion.from(((ApiInvokeInfo) aLambdaS309S0300000_35.l0).getJsonParams().toJson()), null);
            InsertVideoPlayerApiHandler insertVideoPlayerApiHandler = (InsertVideoPlayerApiHandler) aLambdaS309S0300000_35.l2;
            AbsInsertVideoPlayerApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsInsertVideoPlayerApiHandler.CallbackParamBuilder.create();
            AbstractC495700JPh data = extendDataFetchResultCreateComponent.getData();
            Intrinsics.checkNotNull(data);
            callbackParamBuilderCreate.videoPlayerId(Integer.valueOf(data.getComponentId()));
            insertVideoPlayerApiHandler.callbackOk(callbackParamBuilderCreate.build());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.vi.InsertVideoPlayerApiHandler$handleApi$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C0JTV.LIZJ(((InsertVideoPlayerApiHandler) aLambdaS309S0300000_35.l2).LIZ, e.getMessage());
            InsertVideoPlayerApiHandler insertVideoPlayerApiHandler2 = (InsertVideoPlayerApiHandler) aLambdaS309S0300000_35.l2;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            insertVideoPlayerApiHandler2.callbackUnknownError(message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        try {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(((LiveMessageDrawable) aLambdaS309S0300000_35.l2).LIZ.getResources(), new FileInputStream((File) aLambdaS309S0300000_35.l0));
            C1774210wA4 c1774210wA4 = C1774220wA5.LIZ;
            String absolutePath = ((File) aLambdaS309S0300000_35.l0).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
            C1774220wA5.LIZIZ.put(absolutePath, new SoftReference<>(bitmapDrawable));
            BdpLogger.d(((LiveMessageDrawable) aLambdaS309S0300000_35.l2).LIZIZ, "FileImage loaded：" + ((LiveMessageDrawable) aLambdaS309S0300000_35.l2).LJI);
            ((LiveMessageDrawable) aLambdaS309S0300000_35.l2).LIZIZ(bitmapDrawable, (TextView) aLambdaS309S0300000_35.l1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.liv7.mes.LiveMessageDrawable$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e(((LiveMessageDrawable) aLambdaS309S0300000_35.l2).LIZIZ, "FileImage load error", th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        try {
            String livePlayerId = ((C1793840wfj) aLambdaS309S0300000_35.l0).LIZ.livePlayerId;
            com.tt.miniapp.component.nativeview.NativeComponentService nativeComponentService = (com.tt.miniapp.component.nativeview.NativeComponentService) ((InsertLivePlayerApiHandler) aLambdaS309S0300000_35.l2).getContext().getService(com.tt.miniapp.component.nativeview.NativeComponentService.class);
            NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.LIVE_PLAYER;
            nativeComponentService.setComponentExperiment(nativeComponent, (JSONObject) aLambdaS309S0300000_35.l1);
            if (nativeComponentService.isComponentExperiment(nativeComponent)) {
                Intrinsics.checkNotNullExpressionValue(livePlayerId, "livePlayerId");
                ExtendDataFetchResult<BaseAppComponent, NativeComponentService.ComponentServiceError> extendDataFetchResultCreateComponentV1 = nativeComponentService.createComponentV1(livePlayerId, ((C1793840wfj) aLambdaS309S0300000_35.l0).LIZ.webViewId, nativeComponent, ParamsProvider.Companion.from((JSONObject) aLambdaS309S0300000_35.l1));
                InsertLivePlayerApiHandler insertLivePlayerApiHandler = (InsertLivePlayerApiHandler) aLambdaS309S0300000_35.l2;
                if (extendDataFetchResultCreateComponentV1.getData() == null) {
                    String errMsg = extendDataFetchResultCreateComponentV1.getErrMsg();
                    if (errMsg == null) {
                        errMsg = "";
                    }
                    insertLivePlayerApiHandler.callbackInternalError(errMsg);
                } else {
                    insertLivePlayerApiHandler.callbackOk(new C1793850wfk().LIZ);
                }
            } else {
                int iCreate = ComponentIDCreator.create();
                BaseAppComponent data = nativeComponentService.createComponent(((C1793840wfj) aLambdaS309S0300000_35.l0).LIZ.webViewId, "livePlayer", iCreate, ParamsProvider.Companion.from((JSONObject) aLambdaS309S0300000_35.l1), null).getData();
                if (data == null) {
                    ((InsertLivePlayerApiHandler) aLambdaS309S0300000_35.l2).callbackCreateFail();
                } else {
                    Intrinsics.checkNotNullExpressionValue(livePlayerId, "livePlayerId");
                    if (livePlayerId.length() > 0) {
                        nativeComponentService.addEmbedIdToViewIdMap(livePlayerId, data.getComponentId());
                    } else {
                        nativeComponentService.addEmbedIdToViewIdMap(String.valueOf(data.getComponentId()), data.getComponentId());
                    }
                    InsertLivePlayerApiHandler insertLivePlayerApiHandler2 = (InsertLivePlayerApiHandler) aLambdaS309S0300000_35.l2;
                    C1793850wfk c1793850wfk = new C1793850wfk();
                    c1793850wfk.LIZ.put("livePlayerId", String.valueOf(iCreate));
                    insertLivePlayerApiHandler2.callbackOk(c1793850wfk.LIZ);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.liv16.apihandler.InsertLivePlayerApiHandler$handleApi$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ((InsertLivePlayerApiHandler) aLambdaS309S0300000_35.l2).callbackCreateFail();
            DebugUtil.logOrThrow(((InsertLivePlayerApiHandler) aLambdaS309S0300000_35.l2).getTag(), e.getMessage());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$31(kotlin.jvm.internal.ALambdaS309S0300000_35 r5) {
        /*
            java.lang.Object r0 = r5.l1
            X.0wfm r0 = (X.C1793870wfm) r0
            java.lang.String r4 = r0.LIZJ
            int r0 = r4.hashCode()
            r3 = 1
            r2 = 0
            r1 = 0
            switch(r0) {
                case -934426579: goto L26;
                case -840405966: goto L2f;
                case -802181223: goto L42;
                case 3363353: goto L54;
                case 3443508: goto L66;
                case 3540994: goto L79;
                case 106440182: goto L82;
                case 458133450: goto L95;
                default: goto L10;
            }
        L10:
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = "unsupported operateType"
            r1[r2] = r0
            java.lang.String r0 = "OperateLivePlayerContextApiHandler"
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r1)
        L1c:
            java.lang.Object r0 = r5.l2
            com.tt.miniapp.component.nativeview.liveplayer.apihandler.OperateLivePlayerContextApiHandler r0 = (com.tt.miniapp.component.nativeview.liveplayer.apihandler.OperateLivePlayerContextApiHandler) r0
            r0.callbackOk()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L26:
            java.lang.String r0 = "resume"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L6f
            goto L10
        L2f:
            java.lang.String r0 = "unmute"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L10
            java.lang.Object r0 = r5.l0
            android.view.View r0 = (android.view.View) r0
            com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer r0 = (com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer) r0
            r0.setMute(r2, r1)
            goto L1c
        L42:
            java.lang.String r0 = "exitFullScreen"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L10
            java.lang.Object r0 = r5.l0
            android.view.View r0 = (android.view.View) r0
            com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer r0 = (com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer) r0
            r0.exitFullScreen(r1)
            goto L1c
        L54:
            java.lang.String r0 = "mute"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L10
            java.lang.Object r0 = r5.l0
            android.view.View r0 = (android.view.View) r0
            com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer r0 = (com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer) r0
            r0.setMute(r3, r1)
            goto L1c
        L66:
            java.lang.String r0 = "play"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L6f
            goto L10
        L6f:
            java.lang.Object r0 = r5.l0
            android.view.View r0 = (android.view.View) r0
            com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer r0 = (com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer) r0
            r0.play(r1)
            goto L1c
        L79:
            java.lang.String r0 = "stop"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L8b
            goto L10
        L82:
            java.lang.String r0 = "pause"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L8b
            goto L10
        L8b:
            java.lang.Object r0 = r5.l0
            android.view.View r0 = (android.view.View) r0
            com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer r0 = (com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer) r0
            r0.stop(r1)
            goto L1c
        L95:
            java.lang.String r0 = "requestFullScreen"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L10
            java.lang.Object r0 = r5.l1
            X.0wfm r0 = (X.C1793870wfm) r0
            java.lang.Integer r0 = r0.LIZLLL
            if (r0 != 0) goto La9
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
        La9:
            int r4 = r0.intValue()
            java.lang.Object r0 = r5.l1
            X.0wfm r0 = (X.C1793870wfm) r0
            java.lang.Object r3 = r0.LJ
            boolean r0 = r3 instanceof org.json.JSONObject
            if (r0 == 0) goto Ld9
            org.json.JSONObject r3 = (org.json.JSONObject) r3
        Lb9:
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == 0) goto Lc5
            java.lang.String r0 = "zIndex"
            int r2 = r3.optInt(r0, r2)
        Lc5:
            java.lang.Object r0 = r5.l0
            android.view.View r0 = (android.view.View) r0
            com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer r0 = (com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer) r0
            r0.setZIndex(r2)
            java.lang.Object r0 = r5.l0
            android.view.View r0 = (android.view.View) r0
            com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer r0 = (com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer) r0
            r0.enterFullScreen(r4, r1)
            goto L1c
        Ld9:
            r3 = r1
            goto Lb9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS309S0300000_35.invoke$31(kotlin.jvm.internal.ALambdaS309S0300000_35):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        ExtendOperateResult<NativeComponentService.ComponentServiceError> extendOperateResultUpdateComponent;
        com.tt.miniapp.component.nativeview.NativeComponentService nativeComponentService = (com.tt.miniapp.component.nativeview.NativeComponentService) ((UpdateLivePlayerApiHandler) aLambdaS309S0300000_35.l2).getContext().getService(com.tt.miniapp.component.nativeview.NativeComponentService.class);
        if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.LIVE_PLAYER)) {
            String str = ((C1793740wfZ) aLambdaS309S0300000_35.l0).LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str, "paramParser.livePlayerId");
            extendOperateResultUpdateComponent = nativeComponentService.updateComponentV1(str, ParamsProvider.Companion.from((JSONObject) aLambdaS309S0300000_35.l1));
        } else {
            String str2 = ((C1793740wfZ) aLambdaS309S0300000_35.l0).LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.livePlayerId");
            Integer numMapToViewId = nativeComponentService.mapToViewId(str2);
            if (numMapToViewId != null) {
                extendOperateResultUpdateComponent = nativeComponentService.updateComponent(numMapToViewId.intValue(), ParamsProvider.Companion.from((JSONObject) aLambdaS309S0300000_35.l1), null);
            } else {
                UpdateLivePlayerApiHandler updateLivePlayerApiHandler = (UpdateLivePlayerApiHandler) aLambdaS309S0300000_35.l2;
                C1793740wfZ c1793740wfZ = (C1793740wfZ) aLambdaS309S0300000_35.l0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("live player id ");
                sb.append(c1793740wfZ.LIZIZ);
                sb.append(" not found.");
                updateLivePlayerApiHandler.callbackInternalError(StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }
        if (!extendOperateResultUpdateComponent.isSuccess()) {
            UpdateLivePlayerApiHandler updateLivePlayerApiHandler2 = (UpdateLivePlayerApiHandler) aLambdaS309S0300000_35.l2;
            String errMsg = extendOperateResultUpdateComponent.getErrMsg();
            if (errMsg == null) {
                errMsg = "";
            }
            updateLivePlayerApiHandler2.callbackInternalError(errMsg);
        } else {
            ((UpdateLivePlayerApiHandler) aLambdaS309S0300000_35.l2).callbackOk();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        RtcRoomModel rtcRoomModel;
        com.tt.miniapp.component.nativeview.NativeComponentService nativeComponentService;
        try {
            rtcRoomModel = ((C1793630wfO) aLambdaS309S0300000_35.l1).LIZ;
            Intrinsics.checkNotNullExpressionValue(rtcRoomModel, "paramParser.params");
            nativeComponentService = (com.tt.miniapp.component.nativeview.NativeComponentService) ((UpdateRtcRoomApiHandler) aLambdaS309S0300000_35.l2).getContext().getService(com.tt.miniapp.component.nativeview.NativeComponentService.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.rt.apihandler.UpdateRtcRoomApiHandler$handleApi$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppRtc", e);
            ((UpdateRtcRoomApiHandler) aLambdaS309S0300000_35.l2).callbackInternalError("internal error");
        }
        if (!nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.RTC_ROOM)) {
            String str = rtcRoomModel.rtcId;
            Intrinsics.checkNotNullExpressionValue(str, "rtcRoomModel.rtcId");
            Integer numMapToViewId = nativeComponentService.mapToViewId(str);
            if (numMapToViewId == null) {
                ((UpdateRtcRoomApiHandler) aLambdaS309S0300000_35.l2).callbackRtcIdinvalid();
                return Unit.INSTANCE;
            }
            nativeComponentService.updateComponent(numMapToViewId.intValue(), ParamsProvider.Companion.from(((ApiInvokeInfo) aLambdaS309S0300000_35.l0).getJsonParams().toJson()), null);
        } else {
            String str2 = rtcRoomModel.rtcId;
            Intrinsics.checkNotNullExpressionValue(str2, "rtcRoomModel.rtcId");
            nativeComponentService.updateComponentV1(str2, ParamsProvider.Companion.from(((ApiInvokeInfo) aLambdaS309S0300000_35.l0).getJsonParams().toJson()));
        }
        ((UpdateRtcRoomApiHandler) aLambdaS309S0300000_35.l2).callbackOk();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        com.tt.miniapp.component.nativeview.NativeComponentService nativeComponentService;
        try {
            nativeComponentService = (com.tt.miniapp.component.nativeview.NativeComponentService) ((com.tt.miniapp.component.nativeview.video.UpdateVideoPlayerApiHandler) aLambdaS309S0300000_35.l2).getContext().getService(com.tt.miniapp.component.nativeview.NativeComponentService.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.vi.UpdateVideoPlayerApiHandler$handleApi$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UpdateVideoPlayerApiHandler, ");
            String message = e.getMessage();
            String str = "";
            if (message == null) {
                message = "";
            }
            sb.append(message);
            objArr[0] = StringBuilderCache.release(sb);
            DebugUtil.logOrThrow("UpdateVideoPlayerApiHandler", objArr);
            com.tt.miniapp.component.nativeview.video.UpdateVideoPlayerApiHandler updateVideoPlayerApiHandler = (com.tt.miniapp.component.nativeview.video.UpdateVideoPlayerApiHandler) aLambdaS309S0300000_35.l2;
            String message2 = e.getMessage();
            if (message2 != null) {
                str = message2;
            }
            updateVideoPlayerApiHandler.callbackUnknownError(str);
        }
        if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.VIDEO)) {
            ((com.tt.miniapp.component.nativeview.NativeComponentService) ((com.tt.miniapp.component.nativeview.video.UpdateVideoPlayerApiHandler) aLambdaS309S0300000_35.l2).getContext().getService(com.tt.miniapp.component.nativeview.NativeComponentService.class)).updateComponentV1(TTVideoPrerender.INSTANCE.getNewVideoId(((C1793770wfc) aLambdaS309S0300000_35.l1).LIZIZ), ParamsProvider.Companion.from(((ApiInvokeInfo) aLambdaS309S0300000_35.l0).getJsonParams().toJson()));
        } else {
            String str2 = ((C1793770wfc) aLambdaS309S0300000_35.l1).LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "paramParser.videoId");
            Integer numMapToViewId = nativeComponentService.mapToViewId(str2);
            if (numMapToViewId != null) {
                ((com.tt.miniapp.component.nativeview.NativeComponentService) ((com.tt.miniapp.component.nativeview.video.UpdateVideoPlayerApiHandler) aLambdaS309S0300000_35.l2).getContext().getService(com.tt.miniapp.component.nativeview.NativeComponentService.class)).updateComponent(numMapToViewId.intValue(), ParamsProvider.Companion.from(((ApiInvokeInfo) aLambdaS309S0300000_35.l0).getJsonParams().toJson()), null);
            }
            return Unit.INSTANCE;
        }
        ((com.tt.miniapp.component.nativeview.video.UpdateVideoPlayerApiHandler) aLambdaS309S0300000_35.l2).callbackOk();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS309S0300000_35 aLambdaS309S0300000_35) {
        CalendarServiceImpl calendarServiceImpl = (CalendarServiceImpl) aLambdaS309S0300000_35.l2;
        String str = ((C1802930wuO) aLambdaS309S0300000_35.l1).LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.title");
        Long l = ((C1802930wuO) aLambdaS309S0300000_35.l1).LIZJ;
        Intrinsics.checkNotNullExpressionValue(l, "paramParser.startTime");
        long jLongValue = l.longValue();
        Long l2 = ((C1802930wuO) aLambdaS309S0300000_35.l1).LIZLLL;
        Intrinsics.checkNotNullExpressionValue(l2, "paramParser.endTime");
        String targetEventIdV2 = calendarServiceImpl.getTargetEventIdV2(str, jLongValue, l2.longValue());
        if (targetEventIdV2 != null) {
            CalendarServiceImpl calendarServiceImpl2 = (CalendarServiceImpl) aLambdaS309S0300000_35.l2;
            C1802930wuO c1802930wuO = (C1802930wuO) aLambdaS309S0300000_35.l1;
            CalendarResultCallback calendarResultCallback = (CalendarResultCallback) aLambdaS309S0300000_35.l0;
            Activity currentActivity = calendarServiceImpl2.getAppContext().getCurrentActivity();
            if (currentActivity != null) {
                String string = ResUtils.getString(R.string.__res_0x7f110c8b);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.bdpapp_m_calendar_title_delete)");
                String str2 = c1802930wuO.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(str2, "paramParser.title");
                Long l3 = c1802930wuO.LIZJ;
                Intrinsics.checkNotNullExpressionValue(l3, "paramParser.startTime");
                long jLongValue2 = l3.longValue();
                Long l4 = c1802930wuO.LIZLLL;
                Intrinsics.checkNotNullExpressionValue(l4, "paramParser.endTime");
                calendarServiceImpl2.popupWindowAndAction(currentActivity, string, calendarServiceImpl2.generateContent(currentActivity, str2, jLongValue2, l4.longValue()), new ALambdaS162S1200000_35(calendarServiceImpl2, targetEventIdV2, calendarResultCallback, 0), new ALambdaS866S0100000_35(calendarResultCallback, 99), calendarResultCallback);
            } else {
                calendarServiceImpl2.realDeleteCalendarEventV2(targetEventIdV2, calendarResultCallback);
            }
        } else {
            CalendarResultCallback calendarResultCallback2 = (CalendarResultCallback) aLambdaS309S0300000_35.l0;
            if (calendarResultCallback2 != null) {
                calendarResultCallback2.LIZJ(CalendarResultCallback.CalendarError.NOTHING_CAN_DELETE);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(UpdateVideoPlayerApiHandler updateVideoPlayerApiHandler, AbsUpdateVideoPlayerApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = updateVideoPlayerApiHandler;
        this.l1 = paramParser;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(CalendarServiceImpl calendarServiceImpl, C1802920wuN c1802920wuN, CalendarResultCallback calendarResultCallback, int i) {
        super(0);
        this.$t = i;
        this.l2 = calendarServiceImpl;
        this.l1 = c1802920wuN;
        this.l0 = calendarResultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(IMAlbumWidget iMAlbumWidget, FragmentActivity fragmentActivity, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l2 = iMAlbumWidget;
        this.l1 = fragmentActivity;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(NowCameraAlbumComponent nowCameraAlbumComponent, FragmentActivity fragmentActivity, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l2 = nowCameraAlbumComponent;
        this.l1 = fragmentActivity;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(com.tt.miniapp.component.nativeview.video.UpdateVideoPlayerApiHandler updateVideoPlayerApiHandler, C1793770wfc c1793770wfc, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = updateVideoPlayerApiHandler;
        this.l1 = c1793770wfc;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(InsertVideoPlayerApiHandler insertVideoPlayerApiHandler, AbsInsertVideoPlayerApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = insertVideoPlayerApiHandler;
        this.l1 = paramParser;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(CalendarServiceImpl calendarServiceImpl, C1802930wuO c1802930wuO, CalendarResultCallback calendarResultCallback, int i) {
        super(0);
        this.$t = i;
        this.l2 = calendarServiceImpl;
        this.l1 = c1802930wuO;
        this.l0 = calendarResultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS309S0300000_35(PzDomain pzDomain, C1791600wc7 c1791600wc7, InterfaceC1790950wb4 interfaceC1790950wb4, int i) {
        super(0);
        this.$t = i;
        this.l2 = pzDomain;
        this.l1 = c1791600wc7;
        this.l0 = interfaceC1790950wb4;
    }
}

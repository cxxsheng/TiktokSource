package kotlin.jvm.internal;

import X.AbstractC2230951CDi;
import X.AbstractC2346201Glz;
import X.C1C4Z;
import X.C1C5L;
import X.C1C63;
import X.C1C7U;
import X.C1C7W;
import X.C1CES;
import X.C204923150k;
import X.C2219141BmX;
import X.C2219181Bmb;
import X.C2222271Bra;
import X.C2222321Brf;
import X.C2222521Brz;
import X.C2226341By9;
import X.C2226491ByO;
import X.C2226501ByP;
import X.C2228531C4a;
import X.C2228541C4b;
import X.C2228551C4c;
import X.C2228841C5f;
import X.C2228851C5g;
import X.C2230931CDg;
import X.C2230941CDh;
import X.C482310Ip0;
import X.C622230OLy;
import X.InterfaceC487460IxJ;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.monitor.LivePromotionListRepositoryMonitor;
import com.bytedance.android.monitorV2.dataprocessor.TypedDataDispatcher;
import com.bytedance.bdp.app.miniapp.business.net.contextservice.CpRequestServiceImpl;
import com.bytedance.bdp.app.miniapp.business.net.cookie.MiniAppCookieJar;
import com.bytedance.bdp.app.miniapp.lynx.OneBullet;
import com.bytedance.bdp.app.miniapp.reader.domain.ReaderClient;
import com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$Action;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CloudDownloadFileApiHandler;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud.CloudUploadFileApiHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.network.BdpNetworkEventHelper;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.service.protocol.media.VideoService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.ui.toast.BdpToast;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.cpapi.impl.handler.media.video.CreatePreloadVideoTaskApiHandler;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpViewConfigStore;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpWindowSizeUpdate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCloudDownloadFileApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.interactgame.handler.AbsCloudUploadFileApiHandler;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreatePreloadVideoTaskApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.entity.GamePanelModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.minigame.merge.interactgame.cloud.AwemeCloudConstant$RefreshFromSource;
import com.minigame.merge.interactgame.cloud.AwemeCloudConstant$ResultType;
import com.minigame.merge.interactgame.cloud.AwemeCloudRequester;
import com.minigame.merge.miniapp.business.route.AbsRecommendMiniGameService;
import com.minigame.merge.miniapp.game.follow.AwemeFollowServiceImpl;
import com.minigame.merge.miniapp.game.follow.FollowConfirmationDialog;
import com.minigame.merge.miniapp.net.cookie.MiniAppCookieStore;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cert.manager.CertManager;
import com.ss.android.cert.manager.callback.CertCallback;
import com.ss.android.cert.manager.constants.ErrorConstant;
import com.ss.android.cert.manager.utils.net.CertResponse;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aliyun_verify_api.AliYunVerifyProxy;
import com.ss.android.ugc.aweme.aliyun_verify_api.IAliYunFacade;
import com.ss.android.ugc.aweme.cert_api.AwemeCertProxy;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.cert_api.model.AwemeCertResult;
import com.ss.android.ugc.aweme.cert_api.model.BaseResult;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.cast.ByteCastSourceManager;
import com.tt.miniapp.cast.IOnCastDevicesDialogStateChangedListener;
import com.tt.miniapp.cast.IOnCastError;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.window.controller.BdpWindowSizeController;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS184S0400000_47;
import kotlin.jvm.internal.ALambdaS50S1400000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS320S0300000_47 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS320S0300000_47(C2230931CDg c2230931CDg, C2230931CDg c2230931CDg2, GameAdModel gameAdModel, AdCallback<?> adCallback) {
        super(0);
        this.$t = adCallback;
        this.l2 = c2230931CDg;
        this.l1 = c2230931CDg2;
        this.l0 = gameAdModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS320S0300000_47(C2230941CDh c2230941CDh, C2230941CDh c2230941CDh2, GameAdModel gameAdModel, AdCallback<?> adCallback) {
        super(0);
        this.$t = adCallback;
        this.l2 = c2230941CDh;
        this.l1 = c2230941CDh2;
        this.l0 = gameAdModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS320S0300000_47(Context context, IAwemeCert.FaceLivenessParams faceLivenessParams, IAwemeCert.FaceLiveProxyCallback faceLiveProxyCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l2 = faceLivenessParams;
        this.l0 = faceLiveProxyCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS320S0300000_47(Context context, Context context2, HashMap<String, String> map, IAwemeCert.ICertResultCallbackProxy<AwemeCertResult> iCertResultCallbackProxy) {
        super(0);
        this.$t = iCertResultCallbackProxy;
        this.l1 = context;
        this.l2 = context2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS320S0300000_47(MutableLiveData mutableLiveData, MutableLiveData<BdpWindowSizeUpdate> mutableLiveData2, BdpWindowSizeController bdpWindowSizeController, View view) {
        super(0);
        this.$t = view;
        this.l0 = mutableLiveData;
        this.l2 = mutableLiveData2;
        this.l1 = bdpWindowSizeController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS320S0300000_47(ReaderClient readerClient, ReaderClient readerClient2, Ref.ObjectRef<C2222521Brz> objectRef, Ref.IntRef intRef) {
        super(0);
        this.$t = intRef;
        this.l2 = readerClient;
        this.l1 = readerClient2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS320S0300000_47(CloudDownloadFileApiHandler cloudDownloadFileApiHandler, C2228841C5f c2228841C5f, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = cloudDownloadFileApiHandler;
        this.l1 = c2228841C5f;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS320S0300000_47(CloudUploadFileApiHandler cloudUploadFileApiHandler, C2228851C5g c2228851C5g, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = cloudUploadFileApiHandler;
        this.l1 = c2228851C5g;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS320S0300000_47(BdpAppContext bdpAppContext, C2226501ByP c2226501ByP, IBulletLifecycleListener iBulletLifecycleListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = c2226501ByP;
        this.l2 = iBulletLifecycleListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS320S0300000_47(CreatePreloadVideoTaskApiHandler createPreloadVideoTaskApiHandler, C1C7U c1c7u, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = createPreloadVideoTaskApiHandler;
        this.l1 = c1c7u;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS320S0300000_47(BdpResponse bdpResponse, BdpRequest bdpRequest, BdpNetworkMetric bdpNetworkMetric, int i) {
        super(0);
        this.$t = i;
        this.l2 = bdpResponse;
        this.l1 = bdpRequest;
        this.l0 = bdpNetworkMetric;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS320S0300000_47(com.bytedance.minigame.merge.cpapi.impl.handler.media.video.CreatePreloadVideoTaskApiHandler createPreloadVideoTaskApiHandler, AbsCreatePreloadVideoTaskApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = createPreloadVideoTaskApiHandler;
        this.l1 = paramParser;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS320S0300000_47(com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudDownloadFileApiHandler cloudDownloadFileApiHandler, AbsCloudDownloadFileApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = cloudDownloadFileApiHandler;
        this.l1 = paramParser;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS320S0300000_47(com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudUploadFileApiHandler cloudUploadFileApiHandler, AbsCloudUploadFileApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = cloudUploadFileApiHandler;
        this.l1 = paramParser;
        this.l0 = apiInvokeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS320S0300000_47(List list, List<C2228551C4c> list2, MiniAppCookieStore miniAppCookieStore, ArrayList<C2228551C4c> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l1 = list;
        this.l2 = list2;
        this.l0 = miniAppCookieStore;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS320S0300000_47(List list, List<C2228541C4b> list2, ArrayList<C2228541C4b> arrayList, com.bytedance.bdp.app.miniapp.business.net.cookie.MiniAppCookieStore miniAppCookieStore) {
        super(0);
        this.$t = miniAppCookieStore;
        this.l1 = list;
        this.l0 = list2;
        this.l2 = arrayList;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        ((TypedDataDispatcher) aLambdaS320S0300000_47.l2).LIZIZ((TypedDataDispatcher.DataType) aLambdaS320S0300000_47.l0, aLambdaS320S0300000_47.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        C2219181Bmb.LJ((Context) aLambdaS320S0300000_47.l1, (IAwemeCert.FaceLivenessParams) aLambdaS320S0300000_47.l2, (IAwemeCert.FaceLiveProxyCallback) aLambdaS320S0300000_47.l0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        ((MutableLiveData) aLambdaS320S0300000_47.l0).removeObserver((BdpWindowSizeController) aLambdaS320S0300000_47.l2);
        BdpViewConfigStore.INSTANCE.saveViewWindowSizeLiveData((View) aLambdaS320S0300000_47.l1, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        boolean z = OneBullet.LIZ;
        OneBullet.LIZLLL((BdpAppContext) aLambdaS320S0300000_47.l0, (C2226501ByP) aLambdaS320S0300000_47.l1, (IBulletLifecycleListener) aLambdaS320S0300000_47.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        BdpAppContext context = ((com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudDownloadFileApiHandler) aLambdaS320S0300000_47.l2).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        AwemeCloudRequester awemeCloudRequester = new AwemeCloudRequester(context);
        AwemeCloudConstant$RefreshFromSource awemeCloudConstant$RefreshFromSource = AwemeCloudConstant$RefreshFromSource.DownloadFile;
        final com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudDownloadFileApiHandler cloudDownloadFileApiHandler = (com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudDownloadFileApiHandler) aLambdaS320S0300000_47.l2;
        final AbsCloudDownloadFileApiHandler.ParamParser paramParser = (AbsCloudDownloadFileApiHandler.ParamParser) aLambdaS320S0300000_47.l1;
        final ApiInvokeInfo apiInvokeInfo = (ApiInvokeInfo) aLambdaS320S0300000_47.l0;
        awemeCloudRequester.LIZLLL(awemeCloudConstant$RefreshFromSource, new InterfaceC487460IxJ() { // from class: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudDownloadFileApiHandler$handleApi$2$1

            /* loaded from: classes32.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[AwemeCloudConstant$ResultType.values().length];
                    try {
                        iArr[AwemeCloudConstant$ResultType.Success.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.int4.ha.clo3.CloudDownloadFileApiHandler$handleApi$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AwemeCloudConstant$ResultType.NotLogin.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.int4.ha.clo3.CloudDownloadFileApiHandler$handleApi$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AwemeCloudConstant$ResultType.RequestTimeout.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.int4.ha.clo3.CloudDownloadFileApiHandler$handleApi$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AwemeCloudConstant$ResultType.NetworkError.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.int4.ha.clo3.CloudDownloadFileApiHandler$handleApi$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AwemeCloudConstant$ResultType.LoginFail.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.int4.ha.clo3.CloudDownloadFileApiHandler$handleApi$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AwemeCloudConstant$ResultType.RefreshSidFail.ordinal()] = 6;
                    } catch (NoSuchFieldError e6) {
                        CatcherTrace.reportThrowable(e6, "c.b.mi.me.cp.im.int4.ha.clo3.CloudDownloadFileApiHandler$handleApi$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // X.InterfaceC487460IxJ
            public void onComplete(AwemeCloudConstant$ResultType resultType, String str, Integer num, JSONObject extra) throws IOException {
                Intrinsics.checkNotNullParameter(resultType, "resultType");
                Intrinsics.checkNotNullParameter(extra, "extra");
                switch (WhenMappings.$EnumSwitchMapping$0[resultType.ordinal()]) {
                    case 1:
                    case 2:
                        CloudDownloadFileApiHandler cloudDownloadFileApiHandler2 = cloudDownloadFileApiHandler;
                        AbsCloudDownloadFileApiHandler.ParamParser paramParser2 = paramParser;
                        ApiInvokeInfo apiInvokeInfo2 = apiInvokeInfo;
                        String strOptString = extra.optString("sid");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "extra.optString(AwemeCloudConstant.Extra.SID)");
                        cloudDownloadFileApiHandler2.realCall(paramParser2, apiInvokeInfo2, strOptString);
                        break;
                    case 3:
                        cloudDownloadFileApiHandler.callbackRequestTimeout();
                        break;
                    case 4:
                        cloudDownloadFileApiHandler.callbackNetworkError(str, String.valueOf(num));
                        break;
                    case 5:
                        cloudDownloadFileApiHandler.callbackRequestFail(str, GeckoXAdapter.INVALID_BUCKET_ID);
                        break;
                    case 6:
                        cloudDownloadFileApiHandler.callbackRequestFail(str, "-2");
                        break;
                    default:
                        if (str != null) {
                            cloudDownloadFileApiHandler.callbackInternalError(str);
                            if (Unit.INSTANCE != null) {
                            }
                        }
                        CloudDownloadFileApiHandler cloudDownloadFileApiHandler3 = cloudDownloadFileApiHandler;
                        cloudDownloadFileApiHandler3.callbackUnknownError(cloudDownloadFileApiHandler3.getApiName());
                        break;
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        BdpAppContext context = ((com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudUploadFileApiHandler) aLambdaS320S0300000_47.l2).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        AwemeCloudRequester awemeCloudRequester = new AwemeCloudRequester(context);
        AwemeCloudConstant$RefreshFromSource awemeCloudConstant$RefreshFromSource = AwemeCloudConstant$RefreshFromSource.UploadFile;
        final com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudUploadFileApiHandler cloudUploadFileApiHandler = (com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudUploadFileApiHandler) aLambdaS320S0300000_47.l2;
        final AbsCloudUploadFileApiHandler.ParamParser paramParser = (AbsCloudUploadFileApiHandler.ParamParser) aLambdaS320S0300000_47.l1;
        final ApiInvokeInfo apiInvokeInfo = (ApiInvokeInfo) aLambdaS320S0300000_47.l0;
        awemeCloudRequester.LIZLLL(awemeCloudConstant$RefreshFromSource, new InterfaceC487460IxJ() { // from class: com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.cloud.CloudUploadFileApiHandler$handleApi$2$1

            /* loaded from: classes32.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[AwemeCloudConstant$ResultType.values().length];
                    try {
                        iArr[AwemeCloudConstant$ResultType.Success.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.int4.ha.clo3.CloudUploadFileApiHandler$handleApi$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AwemeCloudConstant$ResultType.NotLogin.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.int4.ha.clo3.CloudUploadFileApiHandler$handleApi$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AwemeCloudConstant$ResultType.RequestTimeout.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.int4.ha.clo3.CloudUploadFileApiHandler$handleApi$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AwemeCloudConstant$ResultType.NetworkError.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.int4.ha.clo3.CloudUploadFileApiHandler$handleApi$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AwemeCloudConstant$ResultType.LoginFail.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.int4.ha.clo3.CloudUploadFileApiHandler$handleApi$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[AwemeCloudConstant$ResultType.RefreshSidFail.ordinal()] = 6;
                    } catch (NoSuchFieldError e6) {
                        CatcherTrace.reportThrowable(e6, "c.b.mi.me.cp.im.int4.ha.clo3.CloudUploadFileApiHandler$handleApi$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // X.InterfaceC487460IxJ
            public void onComplete(AwemeCloudConstant$ResultType resultType, String str, Integer num, JSONObject extra) throws IOException {
                Intrinsics.checkNotNullParameter(resultType, "resultType");
                Intrinsics.checkNotNullParameter(extra, "extra");
                switch (WhenMappings.$EnumSwitchMapping$0[resultType.ordinal()]) {
                    case 1:
                    case 2:
                        CloudUploadFileApiHandler cloudUploadFileApiHandler2 = cloudUploadFileApiHandler;
                        AbsCloudUploadFileApiHandler.ParamParser paramParser2 = paramParser;
                        ApiInvokeInfo apiInvokeInfo2 = apiInvokeInfo;
                        String strOptString = extra.optString("sid");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "extra.optString(AwemeCloudConstant.Extra.SID)");
                        cloudUploadFileApiHandler2.realCall(paramParser2, apiInvokeInfo2, strOptString);
                        break;
                    case 3:
                        cloudUploadFileApiHandler.callbackRequestTimeout();
                        break;
                    case 4:
                        cloudUploadFileApiHandler.callbackNetworkError(str, String.valueOf(num));
                        break;
                    case 5:
                        cloudUploadFileApiHandler.callbackRequestFail(str, GeckoXAdapter.INVALID_BUCKET_ID);
                        break;
                    case 6:
                        cloudUploadFileApiHandler.callbackRequestFail(str, "-2");
                        break;
                    default:
                        if (str != null) {
                            cloudUploadFileApiHandler.callbackInternalError(str);
                            if (Unit.INSTANCE != null) {
                            }
                        }
                        CloudUploadFileApiHandler cloudUploadFileApiHandler3 = cloudUploadFileApiHandler;
                        cloudUploadFileApiHandler3.callbackUnknownError(cloudUploadFileApiHandler3.getApiName());
                        break;
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        MiniAppCookieJar miniAppCookieJarWith = MiniAppCookieJar.Companion.with(((CpRequestServiceImpl) aLambdaS320S0300000_47.l2).getAppContext());
        if (miniAppCookieJarWith != null) {
            miniAppCookieJarWith.LIZLLL(((BdpNetRequest) aLambdaS320S0300000_47.l0).getUri(), ((BdpNetRequest) aLambdaS320S0300000_47.l0).getUrl(), ((BdpNetResponse) aLambdaS320S0300000_47.l1).getHeaders().getSetCookies());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        if (((ByteCastSourceManager.C2434491) aLambdaS320S0300000_47.l2).isDismissEventDelayed()) {
            IOnCastDevicesDialogStateChangedListener iOnCastDevicesDialogStateChangedListener = (IOnCastDevicesDialogStateChangedListener) aLambdaS320S0300000_47.l0;
            if (iOnCastDevicesDialogStateChangedListener != null) {
                iOnCastDevicesDialogStateChangedListener.onDialogDismiss(((ByteCastSourceManager.C2434491) aLambdaS320S0300000_47.l2).isDeviceSelected());
            }
            if (!((ByteCastSourceManager.C2434491) aLambdaS320S0300000_47.l2).isDeviceSelected()) {
                ByteCastSourceManager.INSTANCE.removeOnErrorListener((IOnCastError) aLambdaS320S0300000_47.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        C2226341By9.LIZ.LJI(((C2226501ByP) aLambdaS320S0300000_47.l0).LIZ);
        boolean z = OneBullet.LIZ;
        OneBullet.LJI((JsEventSubscriber) aLambdaS320S0300000_47.l2);
        IBulletLifecycleListener iBulletLifecycleListener = (IBulletLifecycleListener) aLambdaS320S0300000_47.l1;
        if (iBulletLifecycleListener != null) {
            iBulletLifecycleListener.onClose(((C2226501ByP) aLambdaS320S0300000_47.l0).LIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        C2222271Bra c2222271Bra = ((ReaderClient) aLambdaS320S0300000_47.l2).LIZ;
        if (c2222271Bra != null) {
            c2222271Bra.LIZ(((C2222521Brz) ((Ref.ObjectRef) aLambdaS320S0300000_47.l1).element).LIZIZ, new C2222321Brf(((Ref.IntRef) aLambdaS320S0300000_47.l0).element));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        BdpAppContext context = ((CloudDownloadFileApiHandler) aLambdaS320S0300000_47.l2).LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester awemeCloudRequester = new com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester(context);
        com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$RefreshFromSource awemeCloudConstant$RefreshFromSource = com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$RefreshFromSource.DownloadFile;
        final CloudDownloadFileApiHandler cloudDownloadFileApiHandler = (CloudDownloadFileApiHandler) aLambdaS320S0300000_47.l2;
        final C2228841C5f c2228841C5f = (C2228841C5f) aLambdaS320S0300000_47.l1;
        final ApiInvokeInfo apiInvokeInfo = (ApiInvokeInfo) aLambdaS320S0300000_47.l0;
        awemeCloudRequester.LJI(awemeCloudConstant$RefreshFromSource, new C1C5L() { // from class: X.1C5a
            @Override // X.C1C5L
            public final void LIZ(com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$ResultType resultType, String str, Integer num, JSONObject extra) throws IOException {
                boolean z;
                String str2;
                Intrinsics.checkNotNullParameter(resultType, "resultType");
                Intrinsics.checkNotNullParameter(extra, "extra");
                C1898930zPE.LIZ(resultType, extra);
                File canonicalFile = null;
                switch (C1899730zQW.LIZ[resultType.ordinal()]) {
                    case 1:
                    case 2:
                        CloudDownloadFileApiHandler cloudDownloadFileApiHandler2 = cloudDownloadFileApiHandler;
                        C2228841C5f c2228841C5f2 = c2228841C5f;
                        ApiInvokeInfo apiInvokeInfo2 = apiInvokeInfo;
                        String strOptString = extra.optString("sid");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "extra.optString(AwemeCloudConstant.Extra.SID)");
                        cloudDownloadFileApiHandler2.getClass();
                        String str3 = c2228841C5f2.LIZLLL;
                        if (PathUtil.isLocalTTFileSchemePath(str3)) {
                            if (str3 == null) {
                                str2 = "";
                            } else {
                                str2 = str3;
                            }
                            if (!PathUtil.isLegalTTFilePath(str2)) {
                                cloudDownloadFileApiHandler2.callbackFilePathPermissionDenied(str3);
                                break;
                            }
                        }
                        if (str3 != null && str3.length() > 0) {
                            canonicalFile = new File(((PathService) cloudDownloadFileApiHandler2.LJ.getValue()).toRealPath(str3)).getCanonicalFile();
                        }
                        if (canonicalFile != null) {
                            if (!((PathService) cloudDownloadFileApiHandler2.LJ.getValue()).isWritable(canonicalFile)) {
                                cloudDownloadFileApiHandler2.callbackFilePathPermissionDenied(str3);
                                break;
                            } else {
                                File parentFile = canonicalFile.getParentFile();
                                if (parentFile != null && parentFile.exists()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    cloudDownloadFileApiHandler2.callbackData(ApiCallbackData.Builder.createFail(cloudDownloadFileApiHandler2.getApiName(), String.format("no parent directory exist, filePath == \"%s\"", str3), 21106, 7, "D").build());
                                    break;
                                } else if (canonicalFile.isDirectory()) {
                                    cloudDownloadFileApiHandler2.callbackData(ApiCallbackData.Builder.createFail(cloudDownloadFileApiHandler2.getApiName(), String.format("operation not permitted, filePath == \"%s\"", str3), 21107, 8, "D").build());
                                    break;
                                }
                            }
                        }
                        BdpAppContext context2 = cloudDownloadFileApiHandler2.LIZ;
                        Intrinsics.checkNotNullExpressionValue(context2, "context");
                        com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester awemeCloudRequester2 = new com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester(context2);
                        String str4 = c2228841C5f2.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(str4, "paramParser.envID");
                        String str5 = c2228841C5f2.LIZJ;
                        Intrinsics.checkNotNullExpressionValue(str5, "paramParser.cloudPath");
                        awemeCloudRequester2.LJFF(str4, str5, AwemeCloudConstant$Action.GET, strOptString).map(new ALambdaS50S1400000_47(cloudDownloadFileApiHandler2, c2228841C5f2, canonicalFile, apiInvokeInfo2, str3, 1)).start();
                        break;
                    case 3:
                        cloudDownloadFileApiHandler.callbackRequestTimeout();
                        break;
                    case 4:
                        cloudDownloadFileApiHandler.callbackNetworkError(str, String.valueOf(num));
                        break;
                    case 5:
                        cloudDownloadFileApiHandler.callbackRequestFail(str, GeckoXAdapter.INVALID_BUCKET_ID);
                        break;
                    case 6:
                        cloudDownloadFileApiHandler.callbackRequestFail(str, "-2");
                        break;
                    default:
                        if (str != null) {
                            cloudDownloadFileApiHandler.callbackInternalError(str);
                            if (Unit.INSTANCE != null) {
                            }
                        }
                        CloudDownloadFileApiHandler cloudDownloadFileApiHandler3 = cloudDownloadFileApiHandler;
                        cloudDownloadFileApiHandler3.callbackUnknownError(cloudDownloadFileApiHandler3.getApiName());
                        break;
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        BdpAppContext context = ((CloudUploadFileApiHandler) aLambdaS320S0300000_47.l2).LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester awemeCloudRequester = new com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester(context);
        com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$RefreshFromSource awemeCloudConstant$RefreshFromSource = com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$RefreshFromSource.UploadFile;
        final CloudUploadFileApiHandler cloudUploadFileApiHandler = (CloudUploadFileApiHandler) aLambdaS320S0300000_47.l2;
        final C2228851C5g c2228851C5g = (C2228851C5g) aLambdaS320S0300000_47.l1;
        final ApiInvokeInfo apiInvokeInfo = (ApiInvokeInfo) aLambdaS320S0300000_47.l0;
        awemeCloudRequester.LJI(awemeCloudConstant$RefreshFromSource, new C1C5L() { // from class: X.1C5b
            @Override // X.C1C5L
            public final void LIZ(com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$ResultType resultType, String str, Integer num, JSONObject extra) throws IOException {
                Intrinsics.checkNotNullParameter(resultType, "resultType");
                Intrinsics.checkNotNullParameter(extra, "extra");
                C1898930zPE.LIZ(resultType, extra);
                switch (C1899740zQX.LIZ[resultType.ordinal()]) {
                    case 1:
                    case 2:
                        CloudUploadFileApiHandler cloudUploadFileApiHandler2 = cloudUploadFileApiHandler;
                        C2228851C5g c2228851C5g2 = c2228851C5g;
                        ApiInvokeInfo apiInvokeInfo2 = apiInvokeInfo;
                        String strOptString = extra.optString("sid");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "extra.optString(AwemeCloudConstant.Extra.SID)");
                        cloudUploadFileApiHandler2.getClass();
                        String str2 = c2228851C5g2.LIZLLL;
                        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.filePath");
                        if (PathUtil.isLocalTTFileSchemePath(str2) && !PathUtil.isLegalTTFilePath(str2)) {
                            cloudUploadFileApiHandler2.callbackFilePathPermissionDenied(str2);
                            break;
                        } else {
                            PathService pathService = (PathService) cloudUploadFileApiHandler2.LIZ.getService(PathService.class);
                            File file = new File(pathService.toRealPath(str2)).getCanonicalFile();
                            Intrinsics.checkNotNullExpressionValue(file, "file");
                            if (!pathService.isReadable(file)) {
                                cloudUploadFileApiHandler2.callbackFilePathPermissionDenied(str2);
                                break;
                            } else {
                                if (pathService.isDirCodeRootPath(str2)) {
                                    pathService.syncExtractFile(str2);
                                }
                                if (!file.exists()) {
                                    cloudUploadFileApiHandler2.callbackData(ApiCallbackData.Builder.createFail(cloudUploadFileApiHandler2.getApiName(), String.format("no file exist, filePath == \"%s\"", str2), 21105, 6, "D").build());
                                    break;
                                } else if (!file.isFile()) {
                                    cloudUploadFileApiHandler2.callbackData(ApiCallbackData.Builder.createFail(cloudUploadFileApiHandler2.getApiName(), String.format("operation not permitted, filePath == \"%s\"", str2), 21106, 7, "D").build());
                                    break;
                                } else {
                                    BdpAppContext context2 = cloudUploadFileApiHandler2.LIZ;
                                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                                    com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester awemeCloudRequester2 = new com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester(context2);
                                    String str3 = c2228851C5g2.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(str3, "paramParser.envID");
                                    String str4 = c2228851C5g2.LIZJ;
                                    Intrinsics.checkNotNullExpressionValue(str4, "paramParser.cloudPath");
                                    awemeCloudRequester2.LJFF(str3, str4, AwemeCloudConstant$Action.PUT, strOptString).map(new ALambdaS184S0400000_47(cloudUploadFileApiHandler2, c2228851C5g2, file, apiInvokeInfo2, 1)).start();
                                    break;
                                }
                            }
                        }
                        break;
                    case 3:
                        cloudUploadFileApiHandler.callbackRequestTimeout();
                        break;
                    case 4:
                        cloudUploadFileApiHandler.callbackNetworkError(str, String.valueOf(num));
                        break;
                    case 5:
                        cloudUploadFileApiHandler.callbackRequestFail(str, GeckoXAdapter.INVALID_BUCKET_ID);
                        break;
                    case 6:
                        cloudUploadFileApiHandler.callbackRequestFail(str, "-2");
                        break;
                    default:
                        if (str != null) {
                            cloudUploadFileApiHandler.callbackInternalError(str);
                            if (Unit.INSTANCE != null) {
                            }
                        }
                        CloudUploadFileApiHandler cloudUploadFileApiHandler3 = cloudUploadFileApiHandler;
                        cloudUploadFileApiHandler3.callbackUnknownError(cloudUploadFileApiHandler3.getApiName());
                        break;
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        C622230OLy c622230OLy = new C622230OLy("livesdk_live_list_stream_monitor", BaseParamsKt.orEmpty((AbsBaseParams) ((LivePromotionListRepositoryMonitor) aLambdaS320S0300000_47.l2).LIZ.getValue()));
        if (((AbstractC2346201Glz) aLambdaS320S0300000_47.l0).LIZJ >= 300) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("StreamOpt");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report ");
            sb.append(((AbstractC2346201Glz) aLambdaS320S0300000_47.l0).LIZ);
            sb.append(", condition is ");
            sb.append(((AbstractC2346201Glz) aLambdaS320S0300000_47.l0).LIZIZ);
            ILogger.DefaultImpls.w$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
        }
        c622230OLy.LIZJ(Scene.SCENE_SERVICE, ((AbstractC2346201Glz) aLambdaS320S0300000_47.l0).LIZ);
        c622230OLy.LIZJ("condition", ((AbstractC2346201Glz) aLambdaS320S0300000_47.l0).LIZIZ);
        c622230OLy.LIZ(((AbstractC2346201Glz) aLambdaS320S0300000_47.l0).LIZJ, "level");
        c622230OLy.LIZLLL((Map) aLambdaS320S0300000_47.l1);
        c622230OLy.LJII(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        ((ToastManager) aLambdaS320S0300000_47.l2).removeAllToast();
        Activity activity = (Activity) ((WeakReference) aLambdaS320S0300000_47.l0).get();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            ((BdpToast) aLambdaS320S0300000_47.l1).setHasMask(false);
            ((BdpToast) aLambdaS320S0300000_47.l1).setGravity(17);
            ((BdpToast) aLambdaS320S0300000_47.l1).setDuration(0L);
            BdpToast bdpToast = (BdpToast) aLambdaS320S0300000_47.l1;
            final ToastManager toastManager = (ToastManager) aLambdaS320S0300000_47.l2;
            bdpToast.setLifecycleCallback(new C1CES() { // from class: X.1CER
                @Override // X.C1CES
                public final void LIZ(BdpToast toast) {
                    Intrinsics.checkNotNullParameter(toast, "toast");
                    toastManager.removeToast(toast);
                }

                @Override // X.C1CES
                public final void LIZIZ(BdpToast toast) {
                    Intrinsics.checkNotNullParameter(toast, "toast");
                    toastManager.addToast(toast);
                }
            });
            ((BdpToast) aLambdaS320S0300000_47.l1).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        FollowConfirmationDialog followConfirmationDialog = (FollowConfirmationDialog) aLambdaS320S0300000_47.l2;
        if (followConfirmationDialog.clickFollowing && followConfirmationDialog.isShowing()) {
            C482310Ip0.LJIIJ(((AwemeFollowServiceImpl) aLambdaS320S0300000_47.l0).getAppContext(), Boolean.FALSE);
            ((FollowConfirmationDialog) aLambdaS320S0300000_47.l2).getFollowService().showToastDialog(((FollowConfirmationDialog) aLambdaS320S0300000_47.l2).getOwnerActivity(), ((TextView) aLambdaS320S0300000_47.l1).getContext().getString(R.string.__res_0x7f1157f6), FollowConfirmationDialog.SHOW_TIME);
            ProgressBar progressBar = ((FollowConfirmationDialog) aLambdaS320S0300000_47.l2).processBar;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            ((FollowConfirmationDialog) aLambdaS320S0300000_47.l2).changeFollowStatus();
            ((FollowConfirmationDialog) aLambdaS320S0300000_47.l2).clickFollowing = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        if (!((List) aLambdaS320S0300000_47.l1).isEmpty()) {
            C2228531C4a c2228531C4a = ((MiniAppCookieStore) aLambdaS320S0300000_47.l2).LIZ;
            List cookies = (List) aLambdaS320S0300000_47.l1;
            c2228531C4a.getClass();
            Intrinsics.checkNotNullParameter(cookies, "cookies");
            c2228531C4a.transaction(new ALambdaS931S0100000_47(cookies, (List<C2228541C4b>) 56));
        }
        if (!((ArrayList) aLambdaS320S0300000_47.l0).isEmpty()) {
            ((MiniAppCookieStore) aLambdaS320S0300000_47.l2).LIZ.LIZ((ArrayList) aLambdaS320S0300000_47.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update: ");
        sb.append((List) aLambdaS320S0300000_47.l1);
        sb.append(", drop: ");
        sb.append((ArrayList) aLambdaS320S0300000_47.l0);
        BdpLogger.i("MiniAppCookieStore", StringBuilderCache.release(sb));
        if (!((List) aLambdaS320S0300000_47.l1).isEmpty()) {
            C1C4Z c1c4z = ((com.bytedance.bdp.app.miniapp.business.net.cookie.MiniAppCookieStore) aLambdaS320S0300000_47.l2).LIZ;
            List cookies = (List) aLambdaS320S0300000_47.l1;
            c1c4z.getClass();
            Intrinsics.checkNotNullParameter(cookies, "cookies");
            c1c4z.transaction(new ALambdaS931S0100000_47(cookies, (List<C2228541C4b>) 35));
        }
        if (true ^ ((ArrayList) aLambdaS320S0300000_47.l0).isEmpty()) {
            ((com.bytedance.bdp.app.miniapp.business.net.cookie.MiniAppCookieStore) aLambdaS320S0300000_47.l2).LIZ.LIZ((ArrayList) aLambdaS320S0300000_47.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        String value;
        String libName = ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).getLibName();
        String header = ((BdpResponse) aLambdaS320S0300000_47.l2).getHeader("x-tt-logid");
        String header2 = ((BdpResponse) aLambdaS320S0300000_47.l2).getHeader("Content-Encoding");
        BdpNetworkEventHelper bdpNetworkEventHelper = BdpNetworkEventHelper.INSTANCE;
        SchemaInfo schemaInfo = ((BdpRequest) aLambdaS320S0300000_47.l1).getSchemaInfo();
        BdpNetworkMetric bdpNetworkMetric = (BdpNetworkMetric) aLambdaS320S0300000_47.l0;
        int i = bdpNetworkMetric.exeDuration;
        int i2 = bdpNetworkMetric.dnsDuration;
        int i3 = bdpNetworkMetric.sslDuration;
        int i4 = bdpNetworkMetric.connectDuration;
        int i5 = bdpNetworkMetric.sendDuration;
        int i6 = bdpNetworkMetric.waitDuration;
        int i7 = bdpNetworkMetric.receiveDuration;
        int i8 = bdpNetworkMetric.metricDuration;
        int i9 = bdpNetworkMetric.httpClientType;
        String url = ((BdpRequest) aLambdaS320S0300000_47.l1).getUrl();
        String method = ((BdpRequest) aLambdaS320S0300000_47.l1).getMethod();
        BdpRequest.FromSource fromSource = ((BdpRequest) aLambdaS320S0300000_47.l1).getFromSource();
        if (fromSource != null) {
            value = fromSource.getValue();
        } else {
            value = null;
        }
        int code = ((BdpResponse) aLambdaS320S0300000_47.l2).getCode();
        String message = ((BdpResponse) aLambdaS320S0300000_47.l2).getMessage();
        Throwable throwable = ((BdpResponse) aLambdaS320S0300000_47.l2).getThrowable();
        Boolean boolValueOf = Boolean.valueOf(((BdpNetworkMetric) aLambdaS320S0300000_47.l0).socketReused);
        Boolean isCancel = ((BdpRequest) aLambdaS320S0300000_47.l1).getIsCancel();
        BdpNetworkMetric bdpNetworkMetric2 = (BdpNetworkMetric) aLambdaS320S0300000_47.l0;
        bdpNetworkEventHelper.mpNetMonitor(schemaInfo, i, i2, i3, i4, i5, i6, i7, i8, i9, url, method, value, libName, code, message, throwable, header, boolValueOf, isCancel, bdpNetworkMetric2.protocol, header2, Integer.valueOf(bdpNetworkMetric2.throughputKbps), ((BdpNetworkMetric) aLambdaS320S0300000_47.l0).redirectUrl, "");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        VideoService videoService = (VideoService) ((CreatePreloadVideoTaskApiHandler) aLambdaS320S0300000_47.l2).LIZ.getService(VideoService.class);
        long jIntValue = ((C1C7U) aLambdaS320S0300000_47.l1).LIZ.intValue();
        C1C7U c1c7u = (C1C7U) aLambdaS320S0300000_47.l1;
        String str = c1c7u.LIZIZ;
        JSONObject jSONObject = c1c7u.LIZJ;
        JSONObject jSONObject2 = c1c7u.LIZLLL;
        String strOptString6 = null;
        if (jSONObject2 != null) {
            strOptString = jSONObject2.optString("vid");
        } else {
            strOptString = null;
        }
        JSONObject jSONObject3 = ((C1C7U) aLambdaS320S0300000_47.l1).LIZLLL;
        if (jSONObject3 != null) {
            strOptString2 = jSONObject3.optString("apiVersion");
        } else {
            strOptString2 = null;
        }
        JSONObject jSONObject4 = ((C1C7U) aLambdaS320S0300000_47.l1).LIZLLL;
        if (jSONObject4 != null) {
            strOptString3 = jSONObject4.optString("authToken");
        } else {
            strOptString3 = null;
        }
        JSONObject jSONObject5 = ((C1C7U) aLambdaS320S0300000_47.l1).LIZLLL;
        if (jSONObject5 != null) {
            strOptString4 = jSONObject5.optString("fetcher");
        } else {
            strOptString4 = null;
        }
        JSONObject jSONObject6 = ((C1C7U) aLambdaS320S0300000_47.l1).LIZLLL;
        if (jSONObject6 != null) {
            strOptString5 = jSONObject6.optString("videoModel");
        } else {
            strOptString5 = null;
        }
        JSONObject jSONObject7 = ((C1C7U) aLambdaS320S0300000_47.l1).LIZLLL;
        if (jSONObject7 != null) {
            strOptString6 = jSONObject7.optString("resolution");
        }
        DataFetchResult<Integer> dataFetchResultCreatePreloadVideoTask = videoService.createPreloadVideoTask(jIntValue, str, jSONObject, strOptString, strOptString2, strOptString3, strOptString4, strOptString5, strOptString6, new ALambdaS508S0200000_35((ApiInvokeInfo) aLambdaS320S0300000_47.l0, (CreatePreloadVideoTaskApiHandler) aLambdaS320S0300000_47.l2, 15), new ALambdaS611S0200000_35((ApiInvokeInfo) aLambdaS320S0300000_47.l0, (CreatePreloadVideoTaskApiHandler) aLambdaS320S0300000_47.l2, 25));
        if (dataFetchResultCreatePreloadVideoTask.isSuccess()) {
            CreatePreloadVideoTaskApiHandler createPreloadVideoTaskApiHandler = (CreatePreloadVideoTaskApiHandler) aLambdaS320S0300000_47.l2;
            C1C7W c1c7w = new C1C7W();
            c1c7w.LIZ.put("preloadId", dataFetchResultCreatePreloadVideoTask.getData());
            createPreloadVideoTaskApiHandler.callbackOk(c1c7w.LIZ);
        } else {
            CreatePreloadVideoTaskApiHandler createPreloadVideoTaskApiHandler2 = (CreatePreloadVideoTaskApiHandler) aLambdaS320S0300000_47.l2;
            createPreloadVideoTaskApiHandler2.callbackData(createPreloadVideoTaskApiHandler2.buildCommonError(dataFetchResultCreatePreloadVideoTask));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService videoService = (com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService) ((com.bytedance.minigame.merge.cpapi.impl.handler.media.video.CreatePreloadVideoTaskApiHandler) aLambdaS320S0300000_47.l2).getContext().getService(com.bytedance.minigame.merge.appbase.service.protocol.media.VideoService.class);
        long jIntValue = ((AbsCreatePreloadVideoTaskApiHandler.ParamParser) aLambdaS320S0300000_47.l1).size.intValue();
        AbsCreatePreloadVideoTaskApiHandler.ParamParser paramParser = (AbsCreatePreloadVideoTaskApiHandler.ParamParser) aLambdaS320S0300000_47.l1;
        String str = paramParser.src;
        JSONObject jSONObject = paramParser.xToutiao;
        String strOptString6 = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("vid");
        } else {
            strOptString = null;
        }
        JSONObject jSONObject2 = ((AbsCreatePreloadVideoTaskApiHandler.ParamParser) aLambdaS320S0300000_47.l1).xToutiao;
        if (jSONObject2 != null) {
            strOptString2 = jSONObject2.optString("apiVersion");
        } else {
            strOptString2 = null;
        }
        JSONObject jSONObject3 = ((AbsCreatePreloadVideoTaskApiHandler.ParamParser) aLambdaS320S0300000_47.l1).xToutiao;
        if (jSONObject3 != null) {
            strOptString3 = jSONObject3.optString("authToken");
        } else {
            strOptString3 = null;
        }
        JSONObject jSONObject4 = ((AbsCreatePreloadVideoTaskApiHandler.ParamParser) aLambdaS320S0300000_47.l1).xToutiao;
        if (jSONObject4 != null) {
            strOptString4 = jSONObject4.optString("fetcher");
        } else {
            strOptString4 = null;
        }
        JSONObject jSONObject5 = ((AbsCreatePreloadVideoTaskApiHandler.ParamParser) aLambdaS320S0300000_47.l1).xToutiao;
        if (jSONObject5 != null) {
            strOptString5 = jSONObject5.optString("videoModel");
        } else {
            strOptString5 = null;
        }
        JSONObject jSONObject6 = ((AbsCreatePreloadVideoTaskApiHandler.ParamParser) aLambdaS320S0300000_47.l1).xToutiao;
        if (jSONObject6 != null) {
            strOptString6 = jSONObject6.optString("resolution");
        }
        DataFetchResult<Integer> dataFetchResultCreatePreloadVideoTask = videoService.createPreloadVideoTask(jIntValue, str, strOptString, strOptString2, strOptString3, strOptString4, strOptString5, strOptString6, new ALambdaS519S0200000_47((ApiInvokeInfo) aLambdaS320S0300000_47.l0, (com.bytedance.minigame.merge.cpapi.impl.handler.media.video.CreatePreloadVideoTaskApiHandler) aLambdaS320S0300000_47.l2, 16), new ALambdaS622S0200000_47((ApiInvokeInfo) aLambdaS320S0300000_47.l0, (com.bytedance.minigame.merge.cpapi.impl.handler.media.video.CreatePreloadVideoTaskApiHandler) aLambdaS320S0300000_47.l2, 2));
        if (dataFetchResultCreatePreloadVideoTask.isSuccess()) {
            com.bytedance.minigame.merge.cpapi.impl.handler.media.video.CreatePreloadVideoTaskApiHandler createPreloadVideoTaskApiHandler = (com.bytedance.minigame.merge.cpapi.impl.handler.media.video.CreatePreloadVideoTaskApiHandler) aLambdaS320S0300000_47.l2;
            AbsCreatePreloadVideoTaskApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCreatePreloadVideoTaskApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate.preloadId(dataFetchResultCreatePreloadVideoTask.getData());
            createPreloadVideoTaskApiHandler.callbackOk(callbackParamBuilderCreate.build());
        } else {
            com.bytedance.minigame.merge.cpapi.impl.handler.media.video.CreatePreloadVideoTaskApiHandler createPreloadVideoTaskApiHandler2 = (com.bytedance.minigame.merge.cpapi.impl.handler.media.video.CreatePreloadVideoTaskApiHandler) aLambdaS320S0300000_47.l2;
            createPreloadVideoTaskApiHandler2.callbackData(createPreloadVideoTaskApiHandler2.buildCommonError(dataFetchResultCreatePreloadVideoTask));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        C2230931CDg c2230931CDg = (C2230931CDg) aLambdaS320S0300000_47.l2;
        GameAdModel gameAdModel = (GameAdModel) aLambdaS320S0300000_47.l1;
        c2230931CDg.getClass();
        if (AbstractC2230951CDi.LIZLLL(gameAdModel)) {
            AbsRecommendMiniGameService absRecommendMiniGameService = (AbsRecommendMiniGameService) ((C2230931CDg) aLambdaS320S0300000_47.l2).LIZ.getService(AbsRecommendMiniGameService.class);
            ((C2230931CDg) aLambdaS320S0300000_47.l2).getClass();
            GamePanelModel gamePanelModel = new GamePanelModel("four");
            final C2230931CDg c2230931CDg2 = (C2230931CDg) aLambdaS320S0300000_47.l2;
            final GameAdModel gameAdModel2 = (GameAdModel) aLambdaS320S0300000_47.l1;
            final AdCallback adCallback = (AdCallback) aLambdaS320S0300000_47.l0;
            absRecommendMiniGameService.showRecommendGame("four_style_type", gamePanelModel, new C1C63() { // from class: X.1CDj
                @Override // X.C1C63
                public void onclick(String str) {
                }

                @Override // X.C1C63
                public final String getAdId() {
                    GameAdModel gameAdModel3 = c2230931CDg2.LIZIZ;
                    if (gameAdModel3 == null) {
                        return null;
                    }
                    return gameAdModel3.adUnitId;
                }

                @Override // X.C1C63
                public final void onClose() {
                    gameAdModel2.onAdStateChanged("initiative_close", new JSONObject());
                }

                @Override // X.C1C65
                public final void onSucceed() {
                    C2230931CDg c2230931CDg3 = c2230931CDg2;
                    GameAdModel gameAdModel3 = gameAdModel2;
                    AdCallback<?> adCallback2 = adCallback;
                    c2230931CDg3.getClass();
                    AbstractC2230951CDi.LJ(gameAdModel3, adCallback2);
                }

                @Override // X.C1C65
                public final void onFailed(int i, int i2, String errorType, String str) throws JSONException {
                    Intrinsics.checkNotNullParameter(errorType, "errorType");
                    C2230931CDg c2230931CDg3 = c2230931CDg2;
                    GameAdModel gameAdModel3 = gameAdModel2;
                    AdCallback<?> adCallback2 = adCallback;
                    c2230931CDg3.getClass();
                    AbstractC2230951CDi.LIZ(gameAdModel3, adCallback2, i, i2, errorType, str);
                }
            });
        } else {
            C2230931CDg c2230931CDg3 = (C2230931CDg) aLambdaS320S0300000_47.l2;
            GameAdModel gameAdModel3 = (GameAdModel) aLambdaS320S0300000_47.l1;
            c2230931CDg3.getClass();
            if (AbstractC2230951CDi.LIZJ(gameAdModel3)) {
                AbsRecommendMiniGameService absRecommendMiniGameService2 = (AbsRecommendMiniGameService) ((C2230931CDg) aLambdaS320S0300000_47.l2).LIZ.getService(AbsRecommendMiniGameService.class);
                ((C2230931CDg) aLambdaS320S0300000_47.l2).getClass();
                absRecommendMiniGameService2.hideRecommendGame("four_style_type");
                C2230931CDg c2230931CDg4 = (C2230931CDg) aLambdaS320S0300000_47.l2;
                GameAdModel gameAdModel4 = (GameAdModel) aLambdaS320S0300000_47.l1;
                AdCallback adCallback2 = (AdCallback) aLambdaS320S0300000_47.l0;
                c2230931CDg4.getClass();
                AbstractC2230951CDi.LIZIZ(gameAdModel4, adCallback2);
            } else {
                ((AdCallback) aLambdaS320S0300000_47.l0).onFailure(0, 8, "F", "The banner advertisement has triggered fallback, but fallback ad can't change style");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        C2230941CDh c2230941CDh = (C2230941CDh) aLambdaS320S0300000_47.l2;
        GameAdModel gameAdModel = (GameAdModel) aLambdaS320S0300000_47.l1;
        c2230941CDh.getClass();
        if (AbstractC2230951CDi.LIZLLL(gameAdModel)) {
            AbsRecommendMiniGameService absRecommendMiniGameService = (AbsRecommendMiniGameService) ((C2230941CDh) aLambdaS320S0300000_47.l2).LIZ.getService(AbsRecommendMiniGameService.class);
            ((C2230941CDh) aLambdaS320S0300000_47.l2).getClass();
            GamePanelModel gamePanelModel = new GamePanelModel("nine");
            final C2230941CDh c2230941CDh2 = (C2230941CDh) aLambdaS320S0300000_47.l2;
            final GameAdModel gameAdModel2 = (GameAdModel) aLambdaS320S0300000_47.l1;
            final AdCallback adCallback = (AdCallback) aLambdaS320S0300000_47.l0;
            absRecommendMiniGameService.showRecommendGame("nine_style_type", gamePanelModel, new C1C63() { // from class: X.1CDk
                @Override // X.C1C63
                public void onclick(String str) {
                }

                @Override // X.C1C63
                public final String getAdId() {
                    GameAdModel gameAdModel3 = c2230941CDh2.LIZIZ;
                    if (gameAdModel3 == null) {
                        return null;
                    }
                    return gameAdModel3.adUnitId;
                }

                @Override // X.C1C65
                public final void onSucceed() {
                    C2230941CDh c2230941CDh3 = c2230941CDh2;
                    GameAdModel gameAdModel3 = gameAdModel2;
                    AdCallback<?> adCallback2 = adCallback;
                    c2230941CDh3.getClass();
                    AbstractC2230951CDi.LJ(gameAdModel3, adCallback2);
                }

                @Override // X.C1C63
                public final void onClose() {
                    gameAdModel2.onAdStateChanged("initiative_close", new JSONObject());
                    c2230941CDh2.getClass();
                }

                @Override // X.C1C65
                public final void onFailed(int i, int i2, String errorType, String str) throws JSONException {
                    Intrinsics.checkNotNullParameter(errorType, "errorType");
                    C2230941CDh c2230941CDh3 = c2230941CDh2;
                    GameAdModel gameAdModel3 = gameAdModel2;
                    AdCallback<?> adCallback2 = adCallback;
                    c2230941CDh3.getClass();
                    AbstractC2230951CDi.LIZ(gameAdModel3, adCallback2, i, i2, errorType, str);
                }
            });
        } else {
            C2230941CDh c2230941CDh3 = (C2230941CDh) aLambdaS320S0300000_47.l2;
            GameAdModel gameAdModel3 = (GameAdModel) aLambdaS320S0300000_47.l1;
            c2230941CDh3.getClass();
            if (AbstractC2230951CDi.LIZJ(gameAdModel3)) {
                AbsRecommendMiniGameService absRecommendMiniGameService2 = (AbsRecommendMiniGameService) ((C2230941CDh) aLambdaS320S0300000_47.l2).LIZ.getService(AbsRecommendMiniGameService.class);
                ((C2230941CDh) aLambdaS320S0300000_47.l2).getClass();
                absRecommendMiniGameService2.hideRecommendGame("nine_style_type");
                C2230941CDh c2230941CDh4 = (C2230941CDh) aLambdaS320S0300000_47.l2;
                GameAdModel gameAdModel4 = (GameAdModel) aLambdaS320S0300000_47.l1;
                AdCallback adCallback2 = (AdCallback) aLambdaS320S0300000_47.l0;
                c2230941CDh4.getClass();
                AbstractC2230951CDi.LIZIZ(gameAdModel4, adCallback2);
            } else {
                ((AdCallback) aLambdaS320S0300000_47.l0).onFailure(0, 91, "F", "this operate fail");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS320S0300000_47 aLambdaS320S0300000_47) {
        String str;
        final Context context = (Context) aLambdaS320S0300000_47.l1;
        final HashMap<String, String> map = (HashMap) aLambdaS320S0300000_47.l2;
        final IAwemeCert.ICertResultCallbackProxy iCertResultCallbackProxy = (IAwemeCert.ICertResultCallbackProxy) aLambdaS320S0300000_47.l0;
        C2219141BmX.LIZIZ("startBytedCertFlow");
        AwemeCertProxy awemeCertProxy = AwemeCertProxy.INSTANCE;
        awemeCertProxy.tryLoadCertPlugin();
        AliYunVerifyProxy aliYunVerifyProxy = AliYunVerifyProxy.INSTANCE;
        aliYunVerifyProxy.tryLoadAliYunVerifyPlugin();
        final IAwemeCert cert = awemeCertProxy.getCert();
        if (cert != null) {
            IAliYunFacade facade = aliYunVerifyProxy.getFacade();
            if (facade != null) {
                facade.install(context);
            }
            cert.setTheme(C2219181Bmb.LIZIZ(context, true));
            IAwemeCert cert2 = awemeCertProxy.getCert();
            if (cert2 != null) {
                cert2.setWebEventCallback(new C204923150k(null));
            }
            if (Intrinsics.areEqual(map.get("grey_strategy"), "true") && (str = map.get("enter_from")) != null && str.length() > 0) {
                CertManager.getInstance().greyStrategy(map.get("enter_from"), new CertCallback() { // from class: X.1BmU
                    @Override // com.ss.android.cert.manager.callback.CertCallback
                    public final void callback(CertResponse certResponse) {
                        String strOptString = null;
                        if (certResponse.success) {
                            JSONObject jSONObject = certResponse.jsonData;
                            if (jSONObject != null) {
                                strOptString = jSONObject.optString(Scene.SCENE_SERVICE);
                            }
                            IAwemeCert iAwemeCert = cert;
                            Context context2 = context;
                            HashMap<String, String> map2 = map;
                            if (strOptString != null) {
                                map2.put(Scene.SCENE_SERVICE, strOptString);
                            }
                            final IAwemeCert.ICertResultCallbackProxy<AwemeCertResult> iCertResultCallbackProxy2 = iCertResultCallbackProxy;
                            iAwemeCert.startCertFlow(context2, map2, new IAwemeCert.ICertResultCallbackProxy<AwemeCertResult>() { // from class: X.1BmV
                                @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertResultCallbackProxy
                                public final void onCertResult(int i, String str2, BaseResult baseResult) {
                                    iCertResultCallbackProxy2.onCertResult(i, str2, baseResult);
                                    C2219141BmX.LIZ(i, "startBytedCertFlow");
                                }
                            });
                            return;
                        }
                        iCertResultCallbackProxy.onCertResult(certResponse.errorCode, certResponse.errorMsg, null);
                    }
                });
            } else if (Intrinsics.areEqual(map.get("auth_decision"), "true")) {
                CertManager.getInstance().authDecision(map, new CertCallback() { // from class: X.1BmT
                    @Override // com.ss.android.cert.manager.callback.CertCallback
                    public final void callback(CertResponse certResponse) {
                        String strOptString;
                        if (certResponse.success) {
                            JSONObject jSONObject = certResponse.jsonData;
                            if (jSONObject != null && (strOptString = jSONObject.optString("schema_url")) != null && strOptString.length() > 0) {
                                SmartRouter.buildRoute(C2219181Bmb.LIZ(context), strOptString).open();
                                return;
                            }
                            IAwemeCert.ICertResultCallbackProxy<AwemeCertResult> iCertResultCallbackProxy2 = iCertResultCallbackProxy;
                            Object first = ErrorConstant.Client.ERROR_GREY_STRATEGY_BLOCK.first;
                            Intrinsics.checkNotNullExpressionValue(first, "first");
                            iCertResultCallbackProxy2.onCertResult(((Number) first).intValue(), (String) ErrorConstant.Client.ERROR_GREY_STRATEGY_BLOCK.second, null);
                            return;
                        }
                        iCertResultCallbackProxy.onCertResult(certResponse.errorCode, certResponse.errorMsg, null);
                    }
                });
            } else {
                cert.startCertFlow(context, map, new IAwemeCert.ICertResultCallbackProxy<AwemeCertResult>() { // from class: X.1BmW
                    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertResultCallbackProxy
                    public final void onCertResult(int i, String str2, BaseResult baseResult) {
                        iCertResultCallbackProxy.onCertResult(i, str2, baseResult);
                        C2219141BmX.LIZ(i, "startBytedCertFlow");
                    }
                });
            }
        } else {
            ALog.e("AwemeCertManager", "doFaceLive without plugin installed");
            C2219141BmX.LIZ(-10000, "startBytedCertFlow");
            iCertResultCallbackProxy.onCertResult(-10000, "plugin not installed", null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS320S0300000_47 r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS320S0300000_47.invoke$4(kotlin.jvm.internal.ALambdaS320S0300000_47):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS320S0300000_47(FollowConfirmationDialog followConfirmationDialog, AwemeFollowServiceImpl awemeFollowServiceImpl, TextView textView, int i) {
        super(0);
        this.$t = i;
        this.l2 = followConfirmationDialog;
        this.l0 = awemeFollowServiceImpl;
        this.l1 = textView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS320S0300000_47(ByteCastSourceManager.C2434491 c2434491, IOnCastDevicesDialogStateChangedListener iOnCastDevicesDialogStateChangedListener, IOnCastError iOnCastError, int i) {
        super(0);
        this.$t = i;
        this.l2 = c2434491;
        this.l0 = iOnCastDevicesDialogStateChangedListener;
        this.l1 = iOnCastError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS320S0300000_47(TypedDataDispatcher typedDataDispatcher, TypedDataDispatcher.DataType dataType, Object obj, int i) {
        super(0);
        this.$t = i;
        this.l2 = typedDataDispatcher;
        this.l0 = dataType;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS320S0300000_47(LivePromotionListRepositoryMonitor livePromotionListRepositoryMonitor, LivePromotionListRepositoryMonitor livePromotionListRepositoryMonitor2, AbstractC2346201Glz abstractC2346201Glz, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l2 = livePromotionListRepositoryMonitor;
        this.l0 = livePromotionListRepositoryMonitor2;
        this.l1 = abstractC2346201Glz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS320S0300000_47(ToastManager toastManager, ToastManager toastManager2, WeakReference<Activity> weakReference, BdpToast bdpToast) {
        super(0);
        this.$t = bdpToast;
        this.l2 = toastManager;
        this.l0 = toastManager2;
        this.l1 = weakReference;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS320S0300000_47(CpRequestServiceImpl cpRequestServiceImpl, BdpNetRequest bdpNetRequest, BdpNetResponse bdpNetResponse, int i) {
        super(0);
        this.$t = i;
        this.l2 = cpRequestServiceImpl;
        this.l0 = bdpNetRequest;
        this.l1 = bdpNetResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS320S0300000_47(BdpAppContext bdpAppContext, C2226501ByP c2226501ByP, C2226491ByO c2226491ByO, int i) {
        super(0);
        this.$t = i;
        this.l2 = bdpAppContext;
        this.l0 = c2226501ByP;
        this.l1 = c2226491ByO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS320S0300000_47(C2226501ByP c2226501ByP, JsEventSubscriber jsEventSubscriber, IBulletLifecycleListener iBulletLifecycleListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2226501ByP;
        this.l2 = jsEventSubscriber;
        this.l1 = iBulletLifecycleListener;
    }
}

package kotlin.jvm.internal;

import X.AbstractC1673680tXv;
import X.C0U1Y;
import X.C146D;
import X.C1517800pUV;
import X.C1529320pn5;
import X.C1534490pvQ;
import X.C1534510pvS;
import X.C1554520qRj;
import X.C1567810qnA;
import X.C1569040qp9;
import X.C19818112Zc;
import X.C618202Mn;
import X.InterfaceC1673490tXc;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.base.monitor.MonitorCenter;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.android.latch.internal.LatchStateHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.ies.android.loki_component.LokiComponent;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethodKt;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeRegistry;
import com.bytedance.ies.bullet.core.kit.bridge.IBridgeScope;
import com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate;
import com.bytedance.ies.bullet.kit.web.jsbridge.WebJsBridge;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.container.IBulletEventInterceptor;
import com.bytedance.ies.bullet.ui.common.container.IFullScreenController;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.ISupportJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.ies.web.jsbridge2.JsBridge2IESSupport;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;
import com.bytedance.ies.xbridge.BridgeDataConverterHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor.ability.landingpage.sif.MannorSifSdkService;
import com.ss.android.mannor_data.route.AdRouterParams;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.ad.feed.ad3dvideo.IAdFeed3dVideoService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.feed.loki.bridges.LokiRegisterPlayerProgress;
import com.ss.android.ugc.aweme.commercialize.feed.loki.bridges.LokiSlidesPlayProgressMethod;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.refactor.open.EcomSubHandler;
import com.ss.android.ugc.aweme.crossplatform.platform.webview.SingleWebView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LynxResourcePreload;
import com.ss.android.ugc.aweme.im.sdk.resource.SpecialInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS968S0100000_31 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS968S0100000_31(C1569040qp9 c1569040qp9, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1569040qp9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS968S0100000_31(View view, int i) {
        super(2);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS968S0100000_31(LokiComponent lokiComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = lokiComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS968S0100000_31(AbsBulletContainerActivity absBulletContainerActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = absBulletContainerActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS968S0100000_31(MannorSifSdkService mannorSifSdkService, int i) {
        super(2);
        this.$t = i;
        this.l0 = mannorSifSdkService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS968S0100000_31(EcomSubHandler ecomSubHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = ecomSubHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS968S0100000_31(List list, List<Pair<LatchStateHolder.JsonPath, JSONObject>> list2) {
        super(2);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS968S0100000_31(Function2 function2, Function2<? super String, ? super IGenericBridgeMethod, Unit> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS968S0100000_31(DefaultWebKitDelegate defaultWebKitDelegate, int i) {
        super(2);
        this.$t = i;
        this.l0 = defaultWebKitDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS968S0100000_31(AnnieXWebKit annieXWebKit, int i) {
        super(2);
        this.$t = i;
        this.l0 = annieXWebKit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS968S0100000_31(SpecialInfo specialInfo, int i) {
        super(2);
        this.$t = i;
        this.l0 = specialInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS968S0100000_31(Function1 function1, Function1<? super String, Unit> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS968S0100000_31(C0U1Y c0u1y, C0U1Y<Boolean> c0u1y2) {
        super(2);
        this.$t = c0u1y2;
        this.l0 = c0u1y;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS968S0100000_31(SingleWebView singleWebView, int i) {
        super(2);
        this.$t = i;
        this.l0 = singleWebView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS968S0100000_31(LokiSlidesPlayProgressMethod lokiSlidesPlayProgressMethod, int i) {
        super(2);
        this.$t = i;
        this.l0 = lokiSlidesPlayProgressMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS968S0100000_31(LokiRegisterPlayerProgress lokiRegisterPlayerProgress, int i) {
        super(2);
        this.$t = i;
        this.l0 = lokiRegisterPlayerProgress;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        String methodName = (String) obj;
        DMTJsBridge.BridgeAccess bridgeAccess = (DMTJsBridge.BridgeAccess) obj2;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(bridgeAccess, "bridgeAccess");
        ((SingleWebView) aLambdaS968S0100000_31.l0).reportOnJsbInvoke(methodName, bridgeAccess);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((C0U1Y) aLambdaS968S0100000_31.l0).LIZIZ(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        dialogInterface.dismiss();
        ((C0U1Y) aLambdaS968S0100000_31.l0).LIZIZ(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        String content = (String) obj;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter((LatchOptions.ScriptContentLoader.Source) obj2, "<anonymous parameter 1>");
        ((Function1) aLambdaS968S0100000_31.l0).invoke(content);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        String eventName = (String) obj;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        try {
            ((AnnieXWebKit) aLambdaS968S0100000_31.l0).sendEvent(eventName, obj2);
        } catch (Exception e) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error converting params: ");
            sb.append(e.getMessage());
            sb.append(" params: ");
            sb.append(obj2);
            hybridLogger.e("WebcastContainerInitializer", StringBuilderCache.release(sb), null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        ILokiBus iLokiBusLJFF;
        long jLongValue = ((Number) obj2).longValue();
        C1567810qnA c1567810qnA = ((LokiRegisterPlayerProgress) aLambdaS968S0100000_31.l0).LIZ;
        if (c1567810qnA != null && (iLokiBusLJFF = c1567810qnA.LJFF()) != null) {
            iLokiBusLJFF.LJ("feed_video_playback_time_add_observer_callback", new JSONObject().put("time", jLongValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        ILokiBus iLokiBusLJFF;
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        C1567810qnA c1567810qnA = ((LokiSlidesPlayProgressMethod) aLambdaS968S0100000_31.l0).LIZ;
        if (c1567810qnA != null && (iLokiBusLJFF = c1567810qnA.LJFF()) != null) {
            iLokiBusLJFF.LJ("slides_video_playback_time_add_observer_callback", new JSONObject().put("index", iIntValue).put("time", jLongValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        final C146D provider = (C146D) obj;
        final InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(provider.getAweme());
        if (awemeRawAdLIZIZ == null || awemeRawAdLIZIZ.getLynxResourcePreload() == null) {
            return null;
        }
        final Function1 function1 = (Function1) aLambdaS968S0100000_31.l0;
        return new AbstractC1673680tXv(provider, lokiProvider, function1) { // from class: X.0qvt
            @Override // X.AbstractC1673680tXv
            public final boolean LJIIIIZZ(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                return true;
            }

            @Override // X.AbstractC1673680tXv
            public final void LJI(InterfaceC21510018zv lokiComponent) throws JSONException {
                AwemeRawAd awemeRawAdLIZIZ2;
                LynxResourcePreload lynxResourcePreload;
                String absolutePath;
                Context context;
                Aweme aweme;
                String strLIZLLL;
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Aweme aweme2 = this.a.getAweme();
                if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (lynxResourcePreload = awemeRawAdLIZIZ2.getLynxResourcePreload()) != null) {
                    JSONArray jSONArray = new JSONArray();
                    List<UrlModel> alphaVideoUrls = lynxResourcePreload.getAlphaVideoUrls();
                    if (alphaVideoUrls != null) {
                        for (UrlModel urlModel : alphaVideoUrls) {
                            IAdFeed3dVideoService.LIZ.getClass();
                            IAdFeed3dVideoService iAdFeed3dVideoServiceLIZ = IAdFeed3dVideoService.Companion.LIZ();
                            if (iAdFeed3dVideoServiceLIZ != null && (strLIZLLL = iAdFeed3dVideoServiceLIZ.LIZLLL(urlModel.getUrlList())) != null && new File(strLIZLLL).exists()) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("uri", urlModel.getUri());
                                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strLIZLLL);
                                jSONArray.put(jSONObject);
                            }
                        }
                    }
                    List<UrlModel> resourceUrls = lynxResourcePreload.getResourceUrls();
                    if (resourceUrls != null) {
                        for (UrlModel urlModel2 : resourceUrls) {
                            StringBuilder sb = StringBuilderCache.get();
                            C146D c146d = this.a;
                            if (c146d != null && (context = c146d.getContext()) != null) {
                                C146D c146d2 = this.a;
                                if (c146d2 != null) {
                                    aweme = c146d2.getAweme();
                                } else {
                                    aweme = null;
                                }
                                if (CommonAdDataBaseUtils.LJJJ(aweme)) {
                                    absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath();
                                    Intrinsics.checkNotNull(absolutePath);
                                } else {
                                    absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath();
                                    Intrinsics.checkNotNull(absolutePath);
                                }
                            } else {
                                absolutePath = "";
                            }
                            sb.append(absolutePath);
                            sb.append("/transition/image/");
                            String uri = urlModel2.getUri();
                            if (uri == null) {
                                uri = aweme2.getAid();
                            }
                            sb.append(uri);
                            String strRelease = StringBuilderCache.release(sb);
                            if (new File(strRelease).exists() && strRelease != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("uri", urlModel2.getUri());
                                jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strRelease);
                                jSONArray.put(jSONObject2);
                            }
                        }
                    }
                    if (jSONArray.length() != 0) {
                        lokiComponent.setGlobalProps(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("preload_resource", jSONArray)));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider, lokiProvider, function1);
                Intrinsics.checkNotNullParameter(provider, "provider");
                Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
                Intrinsics.checkNotNullParameter(function1, "isEnterClearedProvider");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        ILokiBus iLokiBusLJFF;
        long jLongValue = ((Number) obj2).longValue();
        C1569040qp9 c1569040qp9 = (C1569040qp9) aLambdaS968S0100000_31.l0;
        if (c1569040qp9 != null && (iLokiBusLJFF = c1569040qp9.LJFF()) != null) {
            iLokiBusLJFF.LJ("feed_video_playback_time_add_observer_callback", new JSONObject().put("time", jLongValue).put("send_time", System.currentTimeMillis()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        ILokiBus iLokiBusLJFF;
        long jLongValue = ((Number) obj2).longValue();
        C1569040qp9 c1569040qp9 = (C1569040qp9) aLambdaS968S0100000_31.l0;
        if (c1569040qp9 != null && (iLokiBusLJFF = c1569040qp9.LJFF()) != null) {
            iLokiBusLJFF.LJ("feed_video_playback_time_add_observer_callback", new JSONObject().put("time", jLongValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        ILokiBus iLokiBusLJFF;
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        C1569040qp9 c1569040qp9 = (C1569040qp9) aLambdaS968S0100000_31.l0;
        if (c1569040qp9 != null && (iLokiBusLJFF = c1569040qp9.LJFF()) != null) {
            iLokiBusLJFF.LJ("slides_video_playback_time_add_observer_callback", new JSONObject().put("index", iIntValue).put("time", jLongValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str2 = (String) obj2;
        if (zBooleanValue) {
            str = "get_coupon_success";
        } else {
            str = "get_coupon_fail";
        }
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        C1554520qRj c1554520qRj = ((EcomSubHandler) aLambdaS968S0100000_31.l0).LIZIZ;
        C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ(c1554520qRj.LJ.LIZ, str, String.valueOf(c1554520qRj.LIZ.LIZIZ), ((EcomSubHandler) aLambdaS968S0100000_31.l0).LIZIZ.LIZ.LIZJ, null, null);
        if (!zBooleanValue) {
            c19818112ZcLIZ.LIZJ(str2, MiPushCommandMessage.KEY_REASON);
        }
        c19818112ZcLIZ.LJIIIZ();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        IMModuleTag iMModuleTag = IMModuleTag.DISK_OPT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" tryDownloadMagicTextResourceEnterChat,isSuccess=");
        sb.append(zBooleanValue);
        sb.append(",desc=");
        sb.append((String) obj2);
        sb.append(" it = ");
        sb.append(((SpecialInfo) aLambdaS968S0100000_31.l0).getName());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        LatchStateHolder.JsonPath jsonPath = (LatchStateHolder.JsonPath) obj;
        JSONObject jsonObject = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(jsonPath, "jsonPath");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (!C618202Mn.LIZLLL(jsonObject)) {
            return Boolean.FALSE;
        }
        ((List) aLambdaS968S0100000_31.l0).add(TuplesKt.to(jsonPath, jsonObject));
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        boolean zTryHandleWeb;
        AdRouterParams adRouterParams = (AdRouterParams) obj;
        Context context = (Context) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (((MannorSifSdkService) aLambdaS968S0100000_31.l0).tryHandleLynx(adRouterParams, context)) {
            zTryHandleWeb = true;
        } else {
            zTryHandleWeb = ((MannorSifSdkService) aLambdaS968S0100000_31.l0).tryHandleWeb(adRouterParams, context);
        }
        return Boolean.valueOf(zTryHandleWeb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        ILokiBus iLokiBusLJFF;
        long jLongValue = ((Number) obj2).longValue();
        C1567810qnA c1567810qnA = ((LokiRegisterPlayerProgress) aLambdaS968S0100000_31.l0).LIZ;
        if (c1567810qnA != null && (iLokiBusLJFF = c1567810qnA.LJFF()) != null) {
            iLokiBusLJFF.LJ("feed_video_playback_time_add_observer_callback", new JSONObject().put("time", jLongValue).put("send_time", System.currentTimeMillis()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        AnnieXLynxView annieXLynxView;
        String eventName = (String) obj;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        try {
            View view = (View) aLambdaS968S0100000_31.l0;
            if ((view instanceof AnnieXLynxView) && (annieXLynxView = (AnnieXLynxView) view) != null) {
                annieXLynxView.sendEvent(eventName, obj2, true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.ut.WebcastContainerInitializerInAnnieX$initializeWithAnnieXLynxModelInLynx$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error converting params: ");
            sb.append(e.getMessage());
            sb.append(" params: ");
            sb.append(obj2);
            hybridLogger.e("WebcastContainerInitializer", StringBuilderCache.release(sb), null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        if (zBooleanValue && ((LokiComponent) aLambdaS968S0100000_31.l0).LJIIIIZZ() && !((LokiComponent) aLambdaS968S0100000_31.l0).LJII()) {
            C1517800pUV.LIZIZ(new ALambdaS862S0100000_31(aLambdaS968S0100000_31, 142));
        }
        Lazy lazy = LokiLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pre-create component view with result: ");
        sb.append(zBooleanValue);
        sb.append(", reason: ");
        sb.append(str);
        LokiLogger.LIZ("LokiHandler", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        Object objInvoke;
        List list = (List) obj;
        IGenericBridgeMethod bridge = (IGenericBridgeMethod) obj2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Function2 function2 = (Function2) aLambdaS968S0100000_31.l0;
        if (list.isEmpty()) {
            objInvoke = bridge.getName();
        } else {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((IBridgeScope) it.next()).getName());
            }
            List<? extends String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            mutableList.add(bridge.getName());
            BridgeRegistry.j.getClass();
            objInvoke = BridgeRegistry.l.invoke(mutableList);
        }
        function2.invoke(objInvoke, bridge);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        String name = (String) obj;
        final IGenericBridgeMethod iBridge = (IGenericBridgeMethod) obj2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(iBridge, "iBridge");
        final DefaultWebKitDelegate defaultWebKitDelegate = (DefaultWebKitDelegate) aLambdaS968S0100000_31.l0;
        WebJsBridge webJsBridge = defaultWebKitDelegate.k;
        if (webJsBridge != null) {
            ISupportJavaMethod iSupportJavaMethod = new ISupportJavaMethod() { // from class: com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate$setJsBridge$6$1
                public final Map<String, Object> a = new LinkedHashMap();

                @Override // com.bytedance.ies.web.jsbridge.ISupportJavaMethod
                public final Map<String, Object> getMetaInfo() {
                    return this.a;
                }

                @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
                public final void call(final JsMsg msg, JSONObject res) throws JSONException {
                    IBridgeMethod iBridgeMethod;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Intrinsics.checkNotNullParameter(res, "res");
                    JSONObject jSONObject = msg.params;
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("type", msg.type);
                        jSONObject2.put("func", msg.func);
                        jSONObject2.put("callback_id", msg.callback_id);
                        jSONObject2.put("version", msg.version);
                        jSONObject2.put("needCallback", msg.needCallback);
                        jSONObject2.put("permissionGroup", msg.permissionGroup);
                        jSONObject.put("jsMsg", jSONObject2);
                        jSONObject.put("res", res);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.im.DefaultWebKitDelegate$setJsBridge$6$1", "cal", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (iBridge instanceof IBridgeMethod) {
                        this.a.put("bridge_type", "BULLET_BRIDGE");
                        IGenericBridgeMethod iGenericBridgeMethod = iBridge;
                        if ((iGenericBridgeMethod instanceof IBridgeMethod) && (iBridgeMethod = (IBridgeMethod) iGenericBridgeMethod) != null) {
                            final IGenericBridgeMethod iGenericBridgeMethod2 = iBridge;
                            final DefaultWebKitDelegate defaultWebKitDelegate2 = defaultWebKitDelegate;
                            iBridgeMethod.handle(jSONObject, new IBridgeMethod.ICallback() { // from class: X.0pBu
                                @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod.ICallback
                                public final void onComplete(JSONObject data) throws JSONException {
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    IGenericBridgeMethod iGenericBridgeMethod3 = iGenericBridgeMethod2;
                                    DefaultWebKitDelegate defaultWebKitDelegate3 = defaultWebKitDelegate2;
                                    JsMsg jsMsg = msg;
                                    WebJsBridge webJsBridge2 = defaultWebKitDelegate3.k;
                                    if (webJsBridge2 != null) {
                                        webJsBridge2.invokeJsCallback(iGenericBridgeMethod3, jsMsg.callback_id, data);
                                    }
                                }

                                @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod.ICallback
                                public final void onError(int i, String message) throws JSONException {
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    try {
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("code", i);
                                        jSONObject3.put("msg", message);
                                        WebJsBridge webJsBridge2 = defaultWebKitDelegate2.k;
                                        if (webJsBridge2 != null) {
                                            webJsBridge2.invokeJsCallback(iGenericBridgeMethod2, msg.callback_id, jSONObject3);
                                        }
                                    } catch (JSONException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ki.web.im.DefaultWebKitDelegate$setJsBridge$6$1$call$2", "oer", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    }
                                }

                                @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod.ICallback
                                public final void onError(int i, String message, JSONObject data) throws JSONException {
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    try {
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("code", i);
                                        jSONObject3.put("msg", message);
                                        jSONObject3.put("data", data);
                                        IGenericBridgeMethod iGenericBridgeMethod3 = iGenericBridgeMethod2;
                                        DefaultWebKitDelegate defaultWebKitDelegate3 = defaultWebKitDelegate2;
                                        JsMsg jsMsg = msg;
                                        WebJsBridge webJsBridge2 = defaultWebKitDelegate3.k;
                                        if (webJsBridge2 != null) {
                                            webJsBridge2.invokeJsCallback(iGenericBridgeMethod3, jsMsg.callback_id, jSONObject3);
                                        }
                                    } catch (JSONException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ki.web.im.DefaultWebKitDelegate$setJsBridge$6$1$call$2", "oer", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    }
                                }
                            });
                        }
                    } else {
                        this.a.put("bridge_type", "IDL_XBRIDGE");
                        IGenericBridgeMethod iGenericBridgeMethod3 = iBridge;
                        Intrinsics.checkNotNull(iGenericBridgeMethod3, "null cannot be cast to non-null type com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod<org.json.JSONObject, org.json.JSONObject>");
                        final IIDLGenericBridgeMethod iIDLGenericBridgeMethod = (IIDLGenericBridgeMethod) iGenericBridgeMethod3;
                        Function2<Object, Class<?>, Object> function2ProvideTypeConverter = BridgeDataConverterHolder.provideTypeConverter(JSONObject.class, Map.class);
                        Function2<Object, Class<?>, Object> function2ProvideTypeConverter2 = BridgeDataConverterHolder.provideTypeConverter(Map.class, JSONObject.class);
                        iIDLGenericBridgeMethod.setLocalInputConverter(new ALambdaS504S0200000_31((Function2) function2ProvideTypeConverter, (Function2<Object, ? super Class<?>, ? extends Object>) iIDLGenericBridgeMethod, (IIDLGenericBridgeMethod<JSONObject, JSONObject>) 33));
                        iIDLGenericBridgeMethod.setLocalOutputConverter(new ALambdaS504S0200000_31((Function2) function2ProvideTypeConverter2, (Function2<Object, ? super Class<?>, ? extends Object>) iIDLGenericBridgeMethod, (IIDLGenericBridgeMethod<JSONObject, JSONObject>) 34));
                        try {
                            final DefaultWebKitDelegate defaultWebKitDelegate3 = defaultWebKitDelegate;
                            BridgeMethodKt.actualHandle(iIDLGenericBridgeMethod, jSONObject, new IIDLGenericBridgeMethod.ICallback<JSONObject>() { // from class: X.0pBt
                                @Override // com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod.ICallback
                                public final void onComplete(JSONObject jSONObject3) throws JSONException {
                                    JSONObject data = jSONObject3;
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    IIDLGenericBridgeMethod<JSONObject, JSONObject> iIDLGenericBridgeMethod2 = iIDLGenericBridgeMethod;
                                    DefaultWebKitDelegate defaultWebKitDelegate4 = defaultWebKitDelegate3;
                                    JsMsg jsMsg = msg;
                                    WebJsBridge webJsBridge2 = defaultWebKitDelegate4.k;
                                    if (webJsBridge2 != null) {
                                        webJsBridge2.invokeJsCallback(iIDLGenericBridgeMethod2, jsMsg.callback_id, data);
                                    }
                                }

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod.ICallback
                                public final void onError(int i, String message) throws JSONException {
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    try {
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("code", i);
                                        jSONObject3.put("msg", message);
                                        IIDLGenericBridgeMethod<JSONObject, JSONObject> iIDLGenericBridgeMethod2 = iIDLGenericBridgeMethod;
                                        DefaultWebKitDelegate defaultWebKitDelegate4 = defaultWebKitDelegate3;
                                        JsMsg jsMsg = msg;
                                        WebJsBridge webJsBridge2 = defaultWebKitDelegate4.k;
                                        if (webJsBridge2 != null) {
                                            webJsBridge2.invokeJsCallback(iIDLGenericBridgeMethod2, jsMsg.callback_id, jSONObject3);
                                        }
                                    } catch (JSONException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ki.web.im.DefaultWebKitDelegate$setJsBridge$6$1$call$5", "oer", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    }
                                }

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod.ICallback
                                public final void onError(int i, String message, JSONObject data) throws JSONException {
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    try {
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("code", i);
                                        jSONObject3.put("msg", message);
                                        jSONObject3.put("data", data);
                                        IIDLGenericBridgeMethod<JSONObject, JSONObject> iIDLGenericBridgeMethod2 = iIDLGenericBridgeMethod;
                                        DefaultWebKitDelegate defaultWebKitDelegate4 = defaultWebKitDelegate3;
                                        JsMsg jsMsg = msg;
                                        WebJsBridge webJsBridge2 = defaultWebKitDelegate4.k;
                                        if (webJsBridge2 != null) {
                                            webJsBridge2.invokeJsCallback(iIDLGenericBridgeMethod2, jsMsg.callback_id, jSONObject3);
                                        }
                                    } catch (JSONException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ki.web.im.DefaultWebKitDelegate$setJsBridge$6$1$call$5", "oer", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    }
                                }
                            });
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.web.im.DefaultWebKitDelegate$setJsBridge$6$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("code", 0);
                                jSONObject3.put("msg", th.toString());
                                WebJsBridge webJsBridge2 = defaultWebKitDelegate.k;
                                if (webJsBridge2 != null) {
                                    webJsBridge2.invokeJsCallback(iIDLGenericBridgeMethod, msg.callback_id, jSONObject3);
                                }
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ki.web.im.DefaultWebKitDelegate$setJsBridge$6$1", "cal", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                        }
                    }
                    msg.needCallback = iBridge.getNeedCallback();
                }
            };
            IBridgeMethod.Access access = iBridge.getAccess();
            Intrinsics.checkNotNullParameter(access, "access");
            JsBridge2IESSupport jsBridge2IESSupport = webJsBridge.LJIILIIL;
            if (jsBridge2IESSupport != null) {
                if (access == IBridgeMethod.Access.SECURE) {
                    Intrinsics.checkNotNull(jsBridge2IESSupport);
                    jsBridge2IESSupport.registerJavaMethod(name, iSupportJavaMethod, PermissionGroup.SECURE);
                } else {
                    Intrinsics.checkNotNull(jsBridge2IESSupport);
                    jsBridge2IESSupport.registerJavaMethod(name, iSupportJavaMethod);
                }
            } else {
                IESJsBridge iESJsBridge = webJsBridge.LJIIL;
                if (iESJsBridge != null) {
                    iESJsBridge.registerJavaMethod(name, iSupportJavaMethod);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS968S0100000_31 aLambdaS968S0100000_31, Object obj, Object obj2) {
        final C1534510pvS c1534510pvSLJJLIIIJLLLLLLLZ;
        BulletContainerView view = (BulletContainerView) obj;
        CacheType type = (CacheType) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(type, "type");
        ((AbsBulletContainerActivity) aLambdaS968S0100000_31.l0).setBulletContainerView(view);
        BulletContainerView bulletContainerView = ((AbsBulletContainerActivity) aLambdaS968S0100000_31.l0).getBulletContainerView();
        if (bulletContainerView != null) {
            AbsBulletContainerActivity absBulletContainerActivity = (AbsBulletContainerActivity) aLambdaS968S0100000_31.l0;
            if (IConditionCallKt.enableThirdPartyWebLogic(absBulletContainerActivity.getBulletContext())) {
                C1529320pn5 c1529320pn5 = absBulletContainerActivity.annieXContainer;
                BulletContext bulletContext = absBulletContainerActivity.getBulletContext();
                BulletContainerView bulletContainerView2 = absBulletContainerActivity.getBulletContainerView();
                c1529320pn5.a = absBulletContainerActivity;
                c1529320pn5.b = bulletContext;
                c1529320pn5.c = bulletContainerView2;
                C1534490pvQ c1534490pvQ = (C1534490pvQ) ServiceCenter.Companion.instance().get(C1534490pvQ.class);
                if (c1534490pvQ != null && (c1534510pvSLJJLIIIJLLLLLLLZ = c1534490pvQ.LJJLIIIJLLLLLLLZ()) != null) {
                    final MonitorCenter monitorCenter = MonitorCenter.LIZJ;
                    final C1529320pn5 container = absBulletContainerActivity.annieXContainer;
                    monitorCenter.getClass();
                    Intrinsics.checkNotNullParameter(container, "container");
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    Task.callInBackground(new Callable() { // from class: X.0pvV
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            String containerId = container.getContainerId();
                            IContainer iContainer = container;
                            C1534510pvS c1534510pvS = c1534510pvSLJJLIIIJLLLLLLLZ;
                            MonitorCenter monitorCenter2 = monitorCenter;
                            long j = jCurrentTimeMillis;
                            monitorCenter2.getClass();
                            C1534550pvW c1534550pvW = new C1534550pvW(iContainer, c1534510pvS, MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_background_count", 0L), TuplesKt.to("last_foreground_duration", 0L), TuplesKt.to("total_duration", 0L), TuplesKt.to("container_show_time", Long.valueOf(j))), new HashMap());
                            monitorCenter.LIZIZ.put(containerId, c1534550pvW);
                            MonitorCenter monitorCenter3 = monitorCenter;
                            Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "event_type_container"), TuplesKt.to("container_event", "container_event_create"));
                            monitorCenter3.getClass();
                            c1534550pvW.LIZIZ.onEvent(c1534550pvW.LIZ, mapMapOf, null);
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
            ContextProviderFactory contextProviderFactory = absBulletContainerActivity.getContextProviderFactory();
            if (contextProviderFactory != null) {
                bulletContainerView.getProviderFactory().merge(contextProviderFactory);
            }
            absBulletContainerActivity.setContextProviderFactory(bulletContainerView.getProviderFactory());
            absBulletContainerActivity.onActivityLoadUri();
            bulletContainerView.getProviderFactory().registerWeakHolder(IFullScreenController.class, absBulletContainerActivity);
            bulletContainerView.getProviderFactory().registerWeakHolder(IBulletEventInterceptor.class, absBulletContainerActivity);
            bulletContainerView.getProviderFactory().registerWeakHolder(CacheType.class, type);
            bulletContainerView.getProviderFactory().registerWeakHolder(Activity.class, absBulletContainerActivity);
            bulletContainerView.bind(absBulletContainerActivity.getBid());
            bulletContainerView.setActivityWrapper(absBulletContainerActivity.getActivityWrapper());
            Uri uri = absBulletContainerActivity.uri;
            String sessionId = null;
            Uri uri2 = null;
            if (uri == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uri");
                uri = null;
            }
            absBulletContainerActivity.setStatusView(bulletContainerView, uri);
            if (type == CacheType.NONE) {
                Uri uri3 = absBulletContainerActivity.uri;
                if (uri3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("uri");
                } else {
                    uri2 = uri3;
                }
                absBulletContainerActivity.loadUri(uri2, absBulletContainerActivity.getContextProviderFactory(), absBulletContainerActivity.bundle);
            } else if (type == CacheType.PRE_RENDER) {
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Hit preRender, old ");
                BulletContext bulletContext2 = absBulletContainerActivity.getBulletContext();
                if (bulletContext2 != null) {
                    sessionId = bulletContext2.getSessionId();
                }
                sb.append(sessionId);
                sb.append(", new bullet");
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPage");
                BulletContext bulletContext3 = bulletContainerView.getBulletContext();
                if (bulletContext3 != null) {
                    bulletContext3.setContext(absBulletContainerActivity);
                    bulletContext3.getWebContext().LIZJ = absBulletContainerActivity;
                }
                bulletContainerView.addLifeCycleListener(absBulletContainerActivity);
                bulletContainerView.onFetchFromPreRenderPool();
            }
        }
        return Unit.INSTANCE;
    }
}

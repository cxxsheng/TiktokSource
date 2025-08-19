package kotlin.jvm.internal;

import X.C12M5;
import X.C1408240mdn;
import X.C1408250mdo;
import X.C1423200n1v;
import X.C1428350nAE;
import X.C1431000nEV;
import X.C1431010nEW;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1462500o3J;
import X.C1465310o7q;
import X.C1465500o89;
import X.C1465540o8D;
import X.C1465560o8F;
import X.C1466600o9v;
import X.C1474180oM9;
import X.C1475220oNp;
import X.C1477010oQi;
import X.C268930AZc;
import X.C289910BHu;
import X.C941030aUE;
import X.InterfaceC1162704Zy;
import X.InterfaceC1463240o4V;
import X.InterfaceC1463510o4w;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UploadResult;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.api.model.SearchEntranceResponse;
import com.bytedance.android.live.broadcastgame.opengame.control.report.UploadAssister;
import com.bytedance.android.live.broadcastgame.opengame.runtime.OpenApiSupportPluginRuntime;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.business.OpenFeatureListHandler;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.business.OpenFeatureSearchHandler;
import com.bytedance.android.live.browser.jsbridge.newmethods.LiveStartDiscoveryServiceResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.effect.composer.LiveComposerManagerB;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.GetMicroAppOpenInfoResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.launch.LiveAnchorLaunchContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.launch.PreviewAnchorLaunchContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.launch.PreviewAnchorLaunchContextServiceV2;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.LiveAnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappcommon.launch.CommonLaunchContextService;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.ErrorUtilsKt;
import com.bytedance.android.livesdk.utils.MdnsServiceManager;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedFile;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS112S1200000_30 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS112S1200000_30(C1474180oM9 c1474180oM9, C1474180oM9 c1474180oM92, String str, Function1<? super C1475220oNp, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = c1474180oM9;
        this.s0 = c1474180oM92;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS112S1200000_30(LiveAnchorLaunchContextService liveAnchorLaunchContextService, LiveAnchorLaunchContextService liveAnchorLaunchContextService2, String str, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = liveAnchorLaunchContextService;
        this.s0 = liveAnchorLaunchContextService2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S1200000_30(CallContext callContext, String str, C1423200n1v c1423200n1v, int i) {
        super(1);
        this.$t = i;
        this.l1 = callContext;
        this.s0 = str;
        this.l2 = c1423200n1v;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S1200000_30(String str, OpenApiSupportPluginRuntime openApiSupportPluginRuntime, Integer num, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = openApiSupportPluginRuntime;
        this.l1 = num;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS112S1200000_30 aLambdaS112S1200000_30, Object obj) {
        C1475220oNp it = (C1475220oNp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CommonLaunchContextService) aLambdaS112S1200000_30.l2).doOpenMicroApp(aLambdaS112S1200000_30.s0, (Function0) aLambdaS112S1200000_30.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS112S1200000_30 aLambdaS112S1200000_30, Object obj) {
        ((AnchorShelfContextService) ((PreviewAnchorLaunchContextServiceV2) aLambdaS112S1200000_30.l2).getOpenPlatformContext().LIZIZ(AnchorShelfContextService.class)).setShelfInfoTemp(((GetMicroAppOpenInfoResponse) ((C12M5) obj).LIZJ).LIZ());
        ((PreviewAnchorLaunchContextServiceV2) aLambdaS112S1200000_30.l2).requestMicroAppOpenInfoMap.put(aLambdaS112S1200000_30.s0, Boolean.TRUE);
        Function0 function0 = (Function0) aLambdaS112S1200000_30.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS112S1200000_30 aLambdaS112S1200000_30, Object obj) {
        ALogger.i("DiscoverServicesMethod", "timeout start stopDiscovery");
        MdnsServiceManager mdnsServiceManager = MdnsServiceManager.LIZ;
        Context context = ((CallContext) aLambdaS112S1200000_30.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        mdnsServiceManager.LIZLLL(context, aLambdaS112S1200000_30.s0);
        C1423200n1v c1423200n1v = (C1423200n1v) aLambdaS112S1200000_30.l2;
        LiveStartDiscoveryServiceResultModel liveStartDiscoveryServiceResultModel = new LiveStartDiscoveryServiceResultModel();
        liveStartDiscoveryServiceResultModel.LIZIZ(LiveStartDiscoveryServiceResultModel.Code.Timeout);
        liveStartDiscoveryServiceResultModel.LIZ(0);
        c1423200n1v.finishWithResult(liveStartDiscoveryServiceResultModel);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS112S1200000_30 aLambdaS112S1200000_30, Object obj) {
        Pair pair = (Pair) obj;
        ((LiveComposerManagerB) aLambdaS112S1200000_30.l2).addCurrentSticker(aLambdaS112S1200000_30.s0, (Sticker) pair.getSecond(), "LiveComposerManagerBloadStickerByEffectId");
        IFetchEffectListener iFetchEffectListener = (IFetchEffectListener) aLambdaS112S1200000_30.l1;
        if (iFetchEffectListener != null) {
            iFetchEffectListener.onSuccess(pair.getFirst());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS112S1200000_30 aLambdaS112S1200000_30, Object obj) {
        C268930AZc.LIZJ("BootConfigContextService", "requestBootConfig success, do not hit cache");
        DATA data = ((C12M5) obj).LIZJ;
        ((C1474180oM9) aLambdaS112S1200000_30.l2).a.put(aLambdaS112S1200000_30.s0, data);
        C1474180oM9 c1474180oM9 = (C1474180oM9) aLambdaS112S1200000_30.l2;
        String str = aLambdaS112S1200000_30.s0;
        c1474180oM9.getClass();
        PluginProperty<HashMap<String, String>> pluginProperty = LivePluginProperties.LIVE_OPEN_PLATFORM_LOCAL_BOOT_CONFIG_MAP;
        HashMap<String, String> mapLIZ = pluginProperty.LIZ();
        Intrinsics.checkNotNull(mapLIZ);
        mapLIZ.put(str, JsonUtil.toJSONString(data));
        C289910BHu.LJ(pluginProperty, mapLIZ);
        ((Function1) aLambdaS112S1200000_30.l1).invoke(data);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS112S1200000_30 aLambdaS112S1200000_30, Object obj) {
        ((AnchorShelfContextService) ((LiveAnchorLaunchContextService) aLambdaS112S1200000_30.l2).getOpenPlatformContext().LIZIZ(AnchorShelfContextService.class)).setShelfInfoTemp(((GetMicroAppOpenInfoResponse) ((C12M5) obj).LIZJ).LIZ());
        ((LiveAnchorLaunchContextService) aLambdaS112S1200000_30.l2).requestMicroAppOpenInfoMap.put(aLambdaS112S1200000_30.s0, Boolean.TRUE);
        Function0 function0 = (Function0) aLambdaS112S1200000_30.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS112S1200000_30 aLambdaS112S1200000_30, Object obj) {
        ((AnchorShelfContextService) ((PreviewAnchorLaunchContextService) aLambdaS112S1200000_30.l2).getOpenPlatformContext().LIZIZ(AnchorShelfContextService.class)).setShelfInfoTemp(((GetMicroAppOpenInfoResponse) ((C12M5) obj).LIZJ).LIZ());
        ((PreviewAnchorLaunchContextService) aLambdaS112S1200000_30.l2).requestMicroAppOpenInfoMap.put(aLambdaS112S1200000_30.s0, Boolean.TRUE);
        Function0 function0 = (Function0) aLambdaS112S1200000_30.l1;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS112S1200000_30 aLambdaS112S1200000_30, Object obj) {
        String str;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
        ShelfInfo value2;
        ShelfMicroAppInfo shelfMicroAppInfo;
        C268930AZc.LIZJ("LiveAnchorShelfContextService", "request shelf/remove success");
        AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) ((LiveAnchorShelfContextService) aLambdaS112S1200000_30.l2).getOpenPlatformContext().LIZIZ(AnchorMiniAppAppLogContextService.class);
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        String strLIZJ = "";
        if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk12 = c1462200o2pLIZ.Zk1()) == null || (value2 = interfaceC1162704ZyZk12.getValue()) == null || (shelfMicroAppInfo = value2.a) == null || (str = shelfMicroAppInfo.a) == null) {
            str = "";
        }
        C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
        if (c1462200o2pLIZ2 != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ2.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
            strLIZJ = value.LIZJ();
        }
        anchorMiniAppAppLogContextService.reportAnchorExitBindSuccess(str, strLIZJ, aLambdaS112S1200000_30.s0, "app");
        ((LiveAnchorShelfContextService) aLambdaS112S1200000_30.l2).onOffShelfSuccess((Function0) aLambdaS112S1200000_30.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS112S1200000_30 aLambdaS112S1200000_30, Object obj) {
        C941030aUE c941030aUELIZ;
        String url = (String) obj;
        Intrinsics.checkNotNullParameter(url, "url");
        UploadAssister uploadAssister = (UploadAssister) aLambdaS112S1200000_30.l2;
        File file = new File(aLambdaS112S1200000_30.s0);
        JSONObject jSONObject = (JSONObject) aLambdaS112S1200000_30.l1;
        if (uploadAssister.LIZ > 0 && file.length() / 1024 > uploadAssister.LIZ) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file.getAbsolutePath());
            int i = 80;
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
            while (byteArrayOutputStream.size() / 1024 > uploadAssister.LIZ) {
                byteArrayOutputStream.reset();
                i -= 10;
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
                if (i <= 10) {
                    break;
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
            multipartTypedOutput.addPart("data", new TypedByteArray("multipart/form-data", byteArray, new String[0]));
            c941030aUELIZ = UploadAssister.LIZ(url, multipartTypedOutput, jSONObject);
        } else {
            MultipartTypedOutput multipartTypedOutput2 = new MultipartTypedOutput();
            multipartTypedOutput2.addPart("data", new TypedFile("multipart/form-data", file));
            c941030aUELIZ = UploadAssister.LIZ(url, multipartTypedOutput2, jSONObject);
        }
        UploadResult uploadResult = (UploadResult) c941030aUELIZ.data;
        if (uploadResult != null) {
            uploadResult.LIZIZ = file.getAbsolutePath();
        }
        return c941030aUELIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS112S1200000_30 aLambdaS112S1200000_30, Object obj) {
        Integer num;
        C1465560o8F c1465560o8F = (C1465560o8F) obj;
        C1465310o7q.LJFF("OpenApiSupportPluginRuntime", "fetch bootinfo success, transfer state", ", appId: ", aLambdaS112S1200000_30.s0);
        C1431000nEV c1431000nEV = ((OpenApiSupportPluginRuntime) aLambdaS112S1200000_30.l2).f5723t;
        if (c1431000nEV != null && (num = (Integer) aLambdaS112S1200000_30.l1) != null) {
            int iIntValue = num.intValue();
            synchronized (c1431000nEV) {
                c1431000nEV.LIZJ.remove(Integer.valueOf(iIntValue));
            }
        }
        C1408250mdo c1408250mdoLIZ = C1431010nEW.LIZ(((OpenApiSupportPluginRuntime) aLambdaS112S1200000_30.l2).LJIIZILJ(), "bootconfig");
        c1408250mdoLIZ.LIZ(ProfileManager.VERSION);
        new C1408240mdn(c1408250mdoLIZ).LIZ();
        ((OpenPlatformMonitorService) ((OpenApiSupportPluginRuntime) aLambdaS112S1200000_30.l2).LJIIZILJ().getService(OpenPlatformMonitorService.class)).LIZLLL(0, null, null, false);
        C1477010oQi c1477010oQi = ((OpenApiSupportPluginRuntime) aLambdaS112S1200000_30.l2).o;
        if (c1477010oQi != null) {
            Intrinsics.checkNotNull(c1465560o8F);
            c1477010oQi.LIZ(new C1465500o89(c1465560o8F));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS112S1200000_30 aLambdaS112S1200000_30, Object obj) {
        List<InteractEntranceCell> list = ((SearchEntranceResponse) ((C12M5) obj).LIZJ).a;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((InteractEntranceCell) it.next()).f5711t = true;
        }
        List<DATA> listLIZ = ((OpenFeatureSearchHandler) aLambdaS112S1200000_30.l2).LIZIZ.dl1().LIZ(list);
        ArrayList arrayList = new ArrayList(listLIZ.size());
        List<ExtendedToolbarButton.NetworkIcon> list2 = (List) aLambdaS112S1200000_30.l1;
        if (list2 != null) {
            String str = aLambdaS112S1200000_30.s0;
            for (ExtendedToolbarButton.NetworkIcon networkIcon : list2) {
                String str2 = networkIcon.j;
                if (!TextUtils.isEmpty(str2) && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) str, false, 2, (Object) null)) {
                    arrayList.add(networkIcon);
                }
            }
        }
        ((OpenFeatureSearchHandler) aLambdaS112S1200000_30.l2).LIZIZ.al1().LIZJ();
        for (DATA data : listLIZ) {
            InterfaceC1463240o4V interfaceC1463240o4VYk1 = ((OpenFeatureSearchHandler) aLambdaS112S1200000_30.l2).LIZIZ.Yk1();
            OpenFeatureSearchHandler openFeatureSearchHandler = (OpenFeatureSearchHandler) aLambdaS112S1200000_30.l2;
            openFeatureSearchHandler.getClass();
            arrayList.add(interfaceC1463240o4VYk1.LIZIZ(data, openFeatureSearchHandler.getViewModel().isInLive(), 2, false));
        }
        ((OpenFeatureSearchHandler) aLambdaS112S1200000_30.l2).LIZIZ.hl1(arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS112S1200000_30 aLambdaS112S1200000_30, Object obj) {
        C1466600o9v c1466600o9v;
        Integer num;
        Throwable th = (Throwable) obj;
        C1465310o7q.LJFF("OpenApiSupportPluginRuntime", "fetch remote bootinfo failed, appId: ", aLambdaS112S1200000_30.s0, "error: ", th);
        C1431000nEV c1431000nEV = ((OpenApiSupportPluginRuntime) aLambdaS112S1200000_30.l2).f5723t;
        if (c1431000nEV != null && (num = (Integer) aLambdaS112S1200000_30.l1) != null) {
            int iIntValue = num.intValue();
            synchronized (c1431000nEV) {
                c1431000nEV.LIZJ.remove(Integer.valueOf(iIntValue));
            }
        }
        OpenApiSupportPluginRuntime openApiSupportPluginRuntime = (OpenApiSupportPluginRuntime) aLambdaS112S1200000_30.l2;
        String appId = aLambdaS112S1200000_30.s0;
        openApiSupportPluginRuntime.getClass();
        Intrinsics.checkNotNullParameter(appId, "appId");
        HashMap<String, String> mapLIZ = LivePluginProperties.LIVE_OPEN_GAME_LOCAL_SCOPE_MAP.LIZ();
        Intrinsics.checkNotNull(mapLIZ);
        if (mapLIZ.containsKey(appId)) {
            c1466600o9v = (C1466600o9v) JsonUtil.parse(mapLIZ.get(appId), new TypeToken<C1466600o9v>() { // from class: X.0o8E
            }.getType());
        } else {
            c1466600o9v = null;
        }
        if (c1466600o9v != null) {
            OpenApiSupportPluginRuntime openApiSupportPluginRuntime2 = (OpenApiSupportPluginRuntime) aLambdaS112S1200000_30.l2;
            C1465310o7q.LJFF("OpenApiSupportPluginRuntime", "fetch local bootinfo success, transfer state");
            C1477010oQi c1477010oQi = openApiSupportPluginRuntime2.o;
            if (c1477010oQi != null) {
                c1477010oQi.LIZ(new C1465500o89(new C1465560o8F("", c1466600o9v)));
            }
            C1408250mdo c1408250mdoLIZ = C1431010nEW.LIZ(openApiSupportPluginRuntime2.LJIIZILJ(), "bootconfig");
            c1408250mdoLIZ.LIZ(ProfileManager.VERSION);
            c1408250mdoLIZ.LIZ.put("param4", "local");
            new C1408240mdn(c1408250mdoLIZ).LIZ();
            ((OpenPlatformMonitorService) openApiSupportPluginRuntime2.LJIIZILJ().getService(OpenPlatformMonitorService.class)).LIZLLL(0, null, null, true);
        } else {
            C1408250mdo c1408250mdoLIZ2 = C1431010nEW.LIZ(((OpenApiSupportPluginRuntime) aLambdaS112S1200000_30.l2).LJIIZILJ(), "bootconfig");
            c1408250mdoLIZ2.LIZ(GeckoXAdapter.INVALID_BUCKET_ID);
            new C1408240mdn(c1408250mdoLIZ2).LIZ();
            OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) ((OpenApiSupportPluginRuntime) aLambdaS112S1200000_30.l2).LJIIZILJ().getService(OpenPlatformMonitorService.class);
            Intrinsics.checkNotNull(th);
            openPlatformMonitorService.LIZLLL(1, Integer.valueOf(C1428350nAE.LIZ(th)), ErrorUtilsKt.errorMsg(th), false);
            C1477010oQi c1477010oQi2 = ((OpenApiSupportPluginRuntime) aLambdaS112S1200000_30.l2).o;
            if (c1477010oQi2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bootconfig fail, appId: ");
                sb.append(aLambdaS112S1200000_30.s0);
                c1477010oQi2.LIZ(new C1465540o8D(StringBuilderCache.release(sb)));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS112S1200000_30 r23, java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS112S1200000_30.invoke$3(kotlin.jvm.internal.ALambdaS112S1200000_30, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS112S1200000_30(OpenFeatureSearchHandler openFeatureSearchHandler, OpenFeatureSearchHandler openFeatureSearchHandler2, List<C1462500o3J> list, String str) {
        super(1);
        this.$t = str;
        this.l2 = openFeatureSearchHandler;
        this.l1 = openFeatureSearchHandler2;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S1200000_30(InterfaceC1463510o4w interfaceC1463510o4w, OpenFeatureListHandler openFeatureListHandler, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC1463510o4w;
        this.l2 = openFeatureListHandler;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S1200000_30(UploadAssister uploadAssister, String str, JSONObject jSONObject, int i) {
        super(1);
        this.$t = i;
        this.l2 = uploadAssister;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS112S1200000_30(LiveComposerManagerB liveComposerManagerB, String str, IFetchEffectListener iFetchEffectListener, int i) {
        super(1);
        this.$t = i;
        this.l2 = liveComposerManagerB;
        this.s0 = str;
        this.l1 = iFetchEffectListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS112S1200000_30(LiveAnchorShelfContextService liveAnchorShelfContextService, LiveAnchorShelfContextService liveAnchorShelfContextService2, String str, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = liveAnchorShelfContextService;
        this.s0 = liveAnchorShelfContextService2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS112S1200000_30(CommonLaunchContextService commonLaunchContextService, CommonLaunchContextService commonLaunchContextService2, String str, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = commonLaunchContextService;
        this.s0 = commonLaunchContextService2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS112S1200000_30(PreviewAnchorLaunchContextService previewAnchorLaunchContextService, PreviewAnchorLaunchContextService previewAnchorLaunchContextService2, String str, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = previewAnchorLaunchContextService;
        this.s0 = previewAnchorLaunchContextService2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS112S1200000_30(PreviewAnchorLaunchContextServiceV2 previewAnchorLaunchContextServiceV2, PreviewAnchorLaunchContextServiceV2 previewAnchorLaunchContextServiceV22, String str, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = previewAnchorLaunchContextServiceV2;
        this.s0 = previewAnchorLaunchContextServiceV22;
        this.l1 = str;
    }
}

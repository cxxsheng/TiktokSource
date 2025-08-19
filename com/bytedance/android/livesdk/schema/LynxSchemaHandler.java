package com.bytedance.android.livesdk.schema;

import X.AbstractC1481890oYa;
import X.C07JE;
import X.C1295704vQ;
import X.C1407360mcN;
import X.C1449390niA;
import X.C1481610oY8;
import X.C1481740oYL;
import X.C1481750oYM;
import X.C1481840oYV;
import X.C1481870oYY;
import X.C1482010oYm;
import X.C1482040oYp;
import X.C1487130oh2;
import X.C1617300s4z;
import X.C1723906iI;
import X.C5790027l;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.business.AnnieBusinessUtil;
import com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService;
import com.bytedance.android.annie.service.latch.ILatchService;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.schema.convert.HybridType;
import com.bytedance.android.live.schema.convert.HybridUiType;
import com.bytedance.android.live.schema.convert.PopupGraType;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.schema.vo.LynxHybridParamVo;
import com.bytedance.android.live.schema.vo.PopupHybridParamVo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.ProxyDialogDismissListener;
import com.bytedance.android.livesdk.config.LIVE_LATCH_PRE_START_INIT_ANNIE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;
import com.bytedance.android.livesdk.schema.interfaces.IMiddlewareHandlerWithCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.bullet.assembler.settings.BulletMixSwitch;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.functions.Function;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes25.dex */
public class LynxSchemaHandler extends AbstractC1481890oYa implements IMiddlewareHandlerWithCallback<BaseSchemaModel> {
    public static String FLOW = "flow";
    public DialogInterface.OnDismissListener mDismissListener;

    private boolean handleInRoomScreenPopup(Uri uri) {
        RxBus.LIZJ().LIZ(new C07JE(uri, true));
        return true;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        if (uri == null) {
            return false;
        }
        return TextUtils.equals("webcast_lynxview", uri.getHost());
    }

    private void reportUnsafeUrl(String urlStr) {
        Intrinsics.checkNotNullParameter(urlStr, "urlStr");
        MiddlewareLiveLogger.inst().sendLog("livesdk_lynx_host_block", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", urlStr), TuplesKt.to(MiPushCommandMessage.KEY_REASON, "unsafe_domain")), new Object[0]);
    }

    @Override // X.InterfaceC1449530niO
    public String getUrl(Uri uri) {
        if (uri == null) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("url");
        if (StringUtils.isEmpty(queryParameter)) {
            return null;
        }
        Uri uriBuild = Uri.parse(queryParameter);
        String queryParameter2 = uri.getQueryParameter("status_bar_height");
        if (!StringUtils.isEmpty(queryParameter2)) {
            uriBuild = uriBuild.buildUpon().appendQueryParameter("status_bar_height", queryParameter2).build();
        }
        return uriBuild.toString();
    }

    @Override // X.AbstractC1481890oYa
    public String getUrlByMap(Map<String, String> map) {
        Uri uriBuild;
        if (map == null || map.get("url") == null || (uriBuild = Uri.parse(map.get("url"))) == null) {
            return null;
        }
        String str = map.get("status_bar_height");
        if (!StringUtils.isEmpty(str)) {
            uriBuild = uriBuild.buildUpon().appendQueryParameter("status_bar_height", str).build();
        }
        return uriBuild.toString();
    }

    @Override // X.AbstractC1481890oYa
    public BaseWebDialogFragment createPopupFragment(Uri uri) {
        Map<String, String> mapLIZ = C5790027l.LIZ(uri);
        String urlByMap = getUrlByMap(mapLIZ);
        String str = (String) ((HashMap) mapLIZ).get("type");
        if (StringUtils.isEmpty(urlByMap)) {
            return null;
        }
        if (str == null) {
            str = "";
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 106852524) {
            if (iHashCode == 110066619) {
                str.equals("fullscreen");
            }
        } else if (str.equals("popup")) {
            if (TextUtils.equals("bottom", uri.getQueryParameter("gravity"))) {
                return createBottomPanel(urlByMap, uri);
            }
            return createPopup(urlByMap, uri);
        }
        return null;
    }

    private boolean inSafeDomain(String urlStr) {
        boolean z;
        String host;
        String scheme;
        if (new SSettingKey<Boolean>() { // from class: X.0mf6
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return true;
        }
        Intrinsics.checkNotNullParameter(urlStr, "urlStr");
        if (LiveInfraPluginProperties.LJIILIIL.LIZ().booleanValue()) {
            return true;
        }
        Uri uri = Uri.parse(urlStr);
        if (uri != null && (scheme = uri.getScheme()) != null && scheme.equals("https")) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_lynx_host_block", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", urlStr), TuplesKt.to(MiPushCommandMessage.KEY_REASON, "http")), new Object[0]);
        }
        if (uri != null && (host = uri.getHost()) != null) {
            String[] value = new SSettingKey<String[]>() { // from class: X.04WZ
                {
                    String[] strArr = new String[0];
                    String[] strArr2 = new String[0];
                }
            }.getValue();
            String[] strArr = {"snssdk.com", "jinritemai.com", "bytegecko.com", "bytescm.com", "pstatp.com", "byted.org", "bytegecko.com", "sjb.byteactivity.com", "webcast-open.douyin.com", "bytedance.net"};
            if (!TextUtils.isEmpty(host)) {
                Intrinsics.checkNotNull(value);
                for (String str : (String[]) ArraysKt___ArraysJvmKt.plus((Object[]) strArr, (Object[]) value)) {
                    if (Intrinsics.areEqual(host, str)) {
                        return true;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('.');
                    sb.append(str);
                    if (StringsKt__StringsJVMKt.endsWith$default(host, StringBuilderCache.release(sb), false, 2, null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // X.AbstractC1481890oYa
    public boolean showPopup(Context context, LiveDialogFragment liveDialogFragment) {
        return show(context, liveDialogFragment);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, BaseSchemaModel baseSchemaModel) {
        return handleAction(context, baseSchemaModel.getUri(), null);
    }

    public static String optString(Uri uri, String str) {
        try {
            String queryParameter = uri.getQueryParameter(str);
            Objects.requireNonNull(queryParameter);
            return String.valueOf(queryParameter);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.lyn45", "optstr", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static boolean show(Context context, LiveDialogFragment liveDialogFragment) {
        FragmentActivity fragmentActivityLIZIZ;
        if (context != null && liveDialogFragment != null && (fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context)) != null) {
            LiveDialogFragment.show(fragmentActivityLIZIZ, liveDialogFragment);
            return true;
        }
        return false;
    }

    private BaseWebDialogFragment createPopup(String str, Uri uri) {
        IWebDialogBuilder iWebDialogBuilderBuildLynxDialog = ((IBrowserService) ServiceManager.getService(IBrowserService.class)).buildLynxDialog(str, optString(uri, "fallback_url"), null);
        boolean z = false;
        if (AbstractC1481890oYa.optInt(uri, "abandon_coordinate", 0) == 1) {
            z = true;
        }
        return iWebDialogBuilderBuildLynxDialog.setAbandonCoordinate(z).build(C1481740oYL.LIZLLL(str, uri, null));
    }

    public BaseWebDialogFragment createBottomPanel(String str, Uri uri) {
        PopupHybridParamVo popupHybridParamVo;
        boolean z = false;
        Parcelable parcelableLIZ = C1482010oYm.LIZ(new C1482040oYp(str, uri, null, null), new C1481750oYM(HybridType.Lynx, HybridUiType.POPUP, PopupGraType.BOTTOM), false);
        if (parcelableLIZ instanceof PopupHybridParamVo) {
            popupHybridParamVo = (PopupHybridParamVo) parcelableLIZ;
        } else {
            popupHybridParamVo = null;
        }
        String queryParameter = uri.getQueryParameter("vs_landscape_width");
        if (popupHybridParamVo != null && queryParameter != null) {
            if (TextUtils.equals("600", queryParameter)) {
                popupHybridParamVo.setDrawableBackgroundWidth(600);
            } else if (TextUtils.equals("480", queryParameter)) {
                popupHybridParamVo.setDrawableBackgroundWidth(480);
            }
        }
        IWebDialogBuilder iWebDialogBuilderBuildLynxDialog = ((IBrowserService) ServiceManager.getService(IBrowserService.class)).buildLynxDialog(str, optString(uri, "fallback_url"), null);
        if (AbstractC1481890oYa.optInt(uri, "abandon_coordinate", 0) == 1) {
            z = true;
        }
        BaseWebDialogFragment baseWebDialogFragmentBuild = iWebDialogBuilderBuildLynxDialog.setAbandonCoordinate(z).build(popupHybridParamVo);
        baseWebDialogFragmentBuild.setOnDismissListener(new ProxyDialogDismissListener(str, this.mDismissListener));
        return baseWebDialogFragmentBuild;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IMiddlewareHandlerWithCallback
    public Fragment getLiveLynxFragment(Context context, String str) {
        String string;
        Uri uriCreateH5SchemeByUrl;
        BaseHybridParamVo baseHybridParamVo;
        Uri uri = Uri.parse(str);
        LynxHybridParamVo lynxHybridParamVoLIZJ = C1481740oYL.LIZJ(getUrlByMap(C5790027l.LIZ(uri)), uri, false);
        if (lynxHybridParamVoLIZJ != null && (baseHybridParamVo = lynxHybridParamVoLIZJ.g) != null) {
            baseHybridParamVo.f6174t = true;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("hybrid_lynx_vo", lynxHybridParamVoLIZJ);
        if (lynxHybridParamVoLIZJ != null) {
            bundle.putParcelable("hybrid_pop_vo", lynxHybridParamVoLIZJ.g);
            bundle.putString("bundle_fallback_url", lynxHybridParamVoLIZJ.LIZIZ());
            bundle.putBoolean("abandon_coordinate", lynxHybridParamVoLIZJ.LIZ());
        }
        if (uri == null) {
            string = "";
        } else {
            string = uri.toString();
        }
        bundle.putString("original_scheme", string);
        bundle.putBoolean("use_annie", useAnnie(uri));
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService == null || !bundle.getBoolean("use_annie", C1407360mcN.LIZ.getValue().booleanValue())) {
            return null;
        }
        BaseHybridParamVo baseHybridParamVo2 = (BaseHybridParamVo) bundle.getParcelable("hybrid_pop_vo");
        if (baseHybridParamVo2 != null && !TextUtils.isEmpty(baseHybridParamVo2.H)) {
            uriCreateH5SchemeByUrl = Uri.parse(baseHybridParamVo2.H);
        } else {
            String string2 = bundle.getString("origin_scheme");
            if (string2 != null && !string2.isEmpty()) {
                uriCreateH5SchemeByUrl = Uri.parse(string2);
            } else {
                String string3 = bundle.getString("url");
                if (string3 != null) {
                    uriCreateH5SchemeByUrl = AnnieHelper.createH5SchemeByUrl(string3);
                }
                return null;
            }
        }
        if (uriCreateH5SchemeByUrl != null) {
            return iBaseBrowserService.getHybridFragment(context, uriCreateH5SchemeByUrl, null, bundle);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.ISchemaHandler
    public boolean handle(Context context, Uri uri, BaseSchemaModel baseSchemaModel) {
        return handleAction(context, uri, null);
    }

    private Uri handleLynxPopupPrefetch(Context context, Uri uri, String str) {
        if (C1723906iI.LIZ.getValue().booleanValue()) {
            return ((IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)).handleLiveLynxPopupPrefetch(context, uri, str);
        }
        return uri;
    }

    public LiveDialogFragment createVsBottomPanel(Uri uri, int i, Function<String, String> function) {
        String urlByMap = getUrlByMap(C5790027l.LIZ(uri));
        if (StringUtils.isEmpty(urlByMap)) {
            return null;
        }
        try {
            urlByMap = function.apply(urlByMap);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.lyn45", "cvsbotpan", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (StringUtils.isEmpty(uri.getQueryParameter("height"))) {
            uri = uri.buildUpon().appendQueryParameter("height", Integer.toString(i)).build();
        }
        return createBottomPanel(urlByMap, uri);
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IHandlerWithCallback
    public boolean handleAction(Context context, Uri uri, DialogInterface.OnDismissListener onDismissListener) throws NumberFormatException {
        C1449390niA c1449390niA;
        long jCurrentTimeMillis;
        Context contextLIZJ;
        boolean zHandlePopupSchemaWithOrientationChange;
        Uri uriBuild = uri;
        if (C1481610oY8.LIZ().booleanValue()) {
            c1449390niA = new C1449390niA();
        } else {
            c1449390niA = null;
        }
        if (c1449390niA != null) {
            c1449390niA.LJIIIIZZ("webcast_lynxview");
        }
        Map<String, String> mapLIZ = C5790027l.LIZ(uriBuild);
        String urlByMap = getUrlByMap(mapLIZ);
        HashMap map = (HashMap) mapLIZ;
        String str = (String) map.get("type");
        String str2 = (String) map.get("open_time");
        if (StringUtils.isEmpty(urlByMap)) {
            return false;
        }
        Bundle bundle = new Bundle();
        if (str2 != null) {
            jCurrentTimeMillis = Long.parseLong(str2);
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        try {
            bundle.putLong("open_time", jCurrentTimeMillis);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.lyn45", "hact", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (str == null) {
            str = "";
        }
        boolean z = false;
        if (AbstractC1481890oYa.optInt(uriBuild, "enableLatchXBridge", 0) == 1) {
            if (AbstractC1481890oYa.optInt(uriBuild, "is_will_finish", 0) == 1) {
                z = true;
            }
            contextLIZJ = ActivityUtil.LIZJ(context, z);
        } else {
            contextLIZJ = context;
        }
        C1481870oYY c1481870oYY = new C1481870oYY((String) map.get("page_type_opt"));
        if (C1481840oYV.LIZIZ(c1481870oYY, uriBuild) || C1481840oYV.LIZ(c1481870oYY, uriBuild)) {
            bundle.putInt("intent_type", 4);
            if (C1481840oYV.LJ(c1481870oYY.LIZ, context, uriBuild, bundle, "LynxSchemaHandler")) {
                return true;
            }
        }
        if (new SSettingKey<Boolean>() { // from class: X.04Xi
            {
                Boolean bool = Boolean.FALSE;
                Boolean bool2 = Boolean.TRUE;
            }
        }.getValue().booleanValue() && contextLIZJ != null) {
            if (LIVE_LATCH_PRE_START_INIT_ANNIE.INSTANCE.getValue().booleanValue()) {
                ((IBrowserService) ServiceManager.getService(IBrowserService.class)).initAnnie();
            }
            String str3 = "fullscreen";
            if (AnnieBusinessUtil.isNewAnnie(context, uriBuild, BulletMixSwitch.getContainerTypeFromWebcastSchema(uriBuild))) {
                Pair<IAnnieBusinessLatchService.PrefetchStrategy, String> pairLJFF = ((IAnnieBusinessLatchService) Annie.LJIIIIZZ(IAnnieBusinessLatchService.class)).LJFF(uriBuild, urlByMap);
                if (pairLJFF.getFirst() == IAnnieBusinessLatchService.PrefetchStrategy.Latch) {
                    if (!TextUtils.isEmpty(str)) {
                        str3 = str;
                    }
                    uriBuild = uriBuild.buildUpon().appendQueryParameter("latch_id", String.valueOf(((IAnnieBusinessLatchService) Annie.LJIIIIZZ(IAnnieBusinessLatchService.class)).LLIIIJ(contextLIZJ, urlByMap, uriBuild, ((IAnnieBusinessLatchService) Annie.LJIIIIZZ(IAnnieBusinessLatchService.class)).LIZLLL(jCurrentTimeMillis, str3, pairLJFF.getSecond(), urlByMap)))).build();
                }
            } else {
                Pair<ILatchService.PrefetchStrategy, String> pairLJFF2 = ((ILatchService) Annie.LJIIIIZZ(ILatchService.class)).LJFF(uriBuild, urlByMap);
                if (pairLJFF2.getFirst() == ILatchService.PrefetchStrategy.Latch) {
                    if (!TextUtils.isEmpty(str)) {
                        str3 = str;
                    }
                    uriBuild = uriBuild.buildUpon().appendQueryParameter("latch_id", String.valueOf(((ILatchService) Annie.LJIIIIZZ(ILatchService.class)).LJJL(contextLIZJ, urlByMap, uriBuild, ((ILatchService) Annie.LJIIIIZZ(ILatchService.class)).LIZLLL(jCurrentTimeMillis, str3, pairLJFF2.getSecond(), urlByMap)))).build();
                }
            }
        }
        if (!str.equals("popup")) {
            if (!str.equals("in_room_screen")) {
                zHandlePopupSchemaWithOrientationChange = handleFullScreen(urlByMap, context, uriBuild, bundle);
            } else {
                zHandlePopupSchemaWithOrientationChange = handleInRoomScreenPopup(uriBuild);
            }
        } else {
            this.mDismissListener = onDismissListener;
            zHandlePopupSchemaWithOrientationChange = handlePopupSchemaWithOrientationChange(context, handleLynxPopupPrefetch(context, uriBuild, urlByMap), onDismissListener, bundle);
        }
        if (zHandlePopupSchemaWithOrientationChange && c1449390niA != null) {
            c1449390niA.LJII();
            c1449390niA.LJI();
        }
        return zHandlePopupSchemaWithOrientationChange;
    }

    public LiveDialogFragment createVsBottomPanelWithDismissListener(Uri uri, int i, Function<String, String> function, DialogInterface.OnDismissListener onDismissListener) {
        this.mDismissListener = onDismissListener;
        return createVsBottomPanel(uri, i, function);
    }

    private boolean handleFullScreen(String str, Context context, Uri uri, Bundle bundle) {
        Bundle bundle2;
        String string;
        BaseHybridParamVo baseHybridParamVo;
        C1617300s4z.LIZIZ();
        C1617300s4z.LIZ();
        C1487130oh2.LIZ("full_screen", null);
        boolean zUseAnnie = useAnnie(uri);
        LynxHybridParamVo lynxHybridParamVoLIZJ = C1481740oYL.LIZJ(str, uri, zUseAnnie);
        if (lynxHybridParamVoLIZJ != null && (baseHybridParamVo = lynxHybridParamVoLIZJ.g) != null) {
            baseHybridParamVo.f6174t = true;
        }
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = new Bundle(bundle);
        }
        if (zUseAnnie) {
            bundle2.putString("origin_scheme", uri.toString());
        }
        bundle2.putParcelable("hybrid_lynx_vo", lynxHybridParamVoLIZJ);
        if (lynxHybridParamVoLIZJ != null) {
            bundle2.putParcelable("hybrid_pop_vo", lynxHybridParamVoLIZJ.g);
            bundle2.putString("bundle_fallback_url", lynxHybridParamVoLIZJ.LIZIZ());
            bundle2.putBoolean("abandon_coordinate", lynxHybridParamVoLIZJ.LIZ());
            bundle2.putBoolean("is_slide_center", lynxHybridParamVoLIZJ.LIZJ());
        }
        if (uri == null) {
            string = "";
        } else {
            string = uri.toString();
        }
        bundle2.putString("original_scheme", string);
        bundle2.putBoolean("use_annie", zUseAnnie);
        bundle2.putBoolean("create_by_router", true);
        bundle2.putLong("container_init_start_time", System.currentTimeMillis());
        ((IMiddlewareRoomService) ServiceManager.getService(IMiddlewareRoomService.class)).setIsOnNeedMuteAudioFullPage(true);
        ((IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)).openLiveLynx(str, bundle2, context);
        return true;
    }
}

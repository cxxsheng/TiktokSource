package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.AbstractC481060Imz;
import X.C0JFO;
import X.C0JKY;
import X.C0JKZ;
import X.C2228691C4q;
import X.C472290IXg;
import X.C472370IXo;
import X.C472780IZd;
import X.C473750IbC;
import X.C481000Imt;
import X.C481050Imy;
import X.C483820IrR;
import X.C488920Izf;
import X.C494380JKf;
import X.C494570JKy;
import X.InterfaceC1799260woT;
import X.InterfaceC494520JKt;
import X.InterfaceC494530JKu;
import X.InterfaceC494580JKz;
import Y.ARunnableS42S1100000_11;
import android.content.Context;
import android.graphics.Rect;
import android.os.Vibrator;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutRequest;
import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetMenuButtonBoundingClientRectApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridge;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MiscModule implements IBridgeModule {
    public static eContainerType LJFF = eContainerType.None;
    public final Context LIZ;
    public final BdpAppContext LIZIZ;
    public final CloseModule LIZJ;
    public final GameRecorderModule LIZLLL;
    public InterfaceC494530JKu LJ;

    public enum eContainerType {
        None,
        Unity,
        Unreal
    }

    @UNBridgeMethod
    public void openCPage() {
        BdpLogger.d("MiscModule", "openCPage");
        C488920Izf.LIZ(this.LIZIZ, new HostRelatedService.OpenCustomerServiceCallback() { // from class: X.0JKn
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public final void hostNotSupport() {
                BdpLogger.d("MiscModule", "onFail");
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public final void onLoginFail() {
                BdpLogger.d("MiscModule", "onFail");
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public final void onLoginUnSupport() {
                BdpLogger.d("MiscModule", "onFail");
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public final void onLoginWhenBackground() {
                BdpLogger.d("MiscModule", "onFail");
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public final void onSuccess() {
                BdpLogger.d("MiscModule", "onSuccess");
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public final void onFailure(String str) {
                BdpLogger.d("MiscModule", "onFail");
            }
        });
    }

    @UNBridgeMethod
    public void CreateShortcut() {
        ShortcutService shortcutService = (ShortcutService) this.LIZIZ.getService(ShortcutService.class);
        if (!shortcutService.isSupported()) {
            HashMap map = new HashMap();
            map.put("errCode", -1);
            map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "feature is not supported in app");
            UNBridge.call("UCCreateShortcutEvent", map);
            return;
        }
        shortcutService.installShortcut(new ShortcutRequest(1, shortcutService.getShortcutEntityFromContext()), new ShortcutResultCallback() { // from class: X.0JKW
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
            public final void onCancel() {
                HashMap map2 = new HashMap();
                map2.put("errCode", 1);
                map2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "cancel");
                UNBridge.call("UCCreateShortcutEvent", map2);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
            public final void onFail(ShortcutResultCallback.ShortcutError shortcutError) {
                HashMap map2 = new HashMap();
                map2.put("errCode", -1);
                map2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, shortcutError.name());
                UNBridge.call("UCCreateShortcutEvent", map2);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
            public final void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) {
                HashMap map2 = new HashMap();
                map2.put("errCode", 0);
                UNBridge.call("UCCreateShortcutEvent", map2);
            }
        });
    }

    @UNBridgeMethod(sync = true)
    public String getUserdataDir() {
        Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
        return C481050Imy.LJIILJJIL(C472290IXg.LIZIZ.LIZJ, this.LIZIZ.getAppInfo().getAppId(), this.LIZIZ.getAppInfo().getVersion(), this.LIZIZ.getAppInfo().getVersionType().name());
    }

    @UNBridgeMethod(sync = true)
    public String getMenuButtonLayout() throws JSONException {
        Rect menuButtonBoundingClientRect = ((TitleBarService) this.LIZIZ.getService(TitleBarService.class)).getMenuButtonBoundingClientRect();
        AbsGetMenuButtonBoundingClientRectApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetMenuButtonBoundingClientRectApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.left(Integer.valueOf(menuButtonBoundingClientRect.left));
        callbackParamBuilderCreate.top(Integer.valueOf(menuButtonBoundingClientRect.top));
        callbackParamBuilderCreate.right(Integer.valueOf(menuButtonBoundingClientRect.right));
        callbackParamBuilderCreate.bottom(Integer.valueOf(menuButtonBoundingClientRect.bottom));
        callbackParamBuilderCreate.width(Integer.valueOf(menuButtonBoundingClientRect.right - menuButtonBoundingClientRect.left));
        callbackParamBuilderCreate.height(Integer.valueOf(menuButtonBoundingClientRect.bottom - menuButtonBoundingClientRect.top));
        SandboxJsonObject sandboxJsonObjectBuild = callbackParamBuilderCreate.build();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("data", sandboxJsonObjectBuild.toJson());
            jSONObject.put("result", "success");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.mis2", "gmen1butlay", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    @UNBridgeMethod
    public void FollowAwemeUserProfile() {
        String appId = HostAppInfoUtil.getHostInfo().getAppId();
        if (C481000Imt.LIZ(appId) || C481000Imt.LIZIZ(appId) || (appId != null && appId.equals("1180"))) {
            String str = (String) C472370IXo.LIZ("douyin_UserUid", "");
            String str2 = (String) C472370IXo.LIZ("douyin_UsersecUid", "");
            BdpLogger.i("MiscModule", String.format("FollowAwemeUserProfile. uid : %s. suid : %s", str, str2));
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                C494380JKf.LIZIZ(this.LIZIZ, str, str2, new FollowAwemeCallback() { // from class: X.0JKb
                    @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
                    public final void onFollowAwemeResult(Boolean bool) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("UCFollowAwemeCallback ： onFollowAwemeResult : ");
                        sb.append(bool);
                        BdpLogger.i("MiscModule", StringBuilderCache.release(sb));
                        HashMap map = new HashMap();
                        map.put("errCode", 0);
                        if (bool == null) {
                            bool = Boolean.FALSE;
                        }
                        map.put("hasFollowed", bool);
                        UNBridge.call("UCFollowAwemeEvent", map);
                    }

                    @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
                    public final void onFailure(int i, String str3) {
                        BdpLogger.i("MiscModule", String.format("UCFollowAwemeCallback ： onFailure. errCode : %d. errMsg : %s", Integer.valueOf(i), str3));
                        HashMap map = new HashMap();
                        map.put("errCode", Integer.valueOf(i));
                        map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str3);
                        UNBridge.call("UCFollowAwemeEvent", map);
                    }
                });
                return;
            } else {
                C494380JKf.LIZ(this.LIZIZ, new FollowAwemeCallback() { // from class: X.0JKb
                    @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
                    public final void onFollowAwemeResult(Boolean bool) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("UCFollowAwemeCallback ： onFollowAwemeResult : ");
                        sb.append(bool);
                        BdpLogger.i("MiscModule", StringBuilderCache.release(sb));
                        HashMap map = new HashMap();
                        map.put("errCode", 0);
                        if (bool == null) {
                            bool = Boolean.FALSE;
                        }
                        map.put("hasFollowed", bool);
                        UNBridge.call("UCFollowAwemeEvent", map);
                    }

                    @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
                    public final void onFailure(int i, String str3) {
                        BdpLogger.i("MiscModule", String.format("UCFollowAwemeCallback ： onFailure. errCode : %d. errMsg : %s", Integer.valueOf(i), str3));
                        HashMap map = new HashMap();
                        map.put("errCode", Integer.valueOf(i));
                        map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str3);
                        UNBridge.call("UCFollowAwemeEvent", map);
                    }
                });
                return;
            }
        }
        HashMap map = new HashMap();
        map.put("errCode", -2);
        map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "only can invoke in aweme");
        UNBridge.call("UCFollowAwemeEvent", map);
    }

    public void setNativeGameFirstFrameCallBack(InterfaceC494530JKu interfaceC494530JKu) {
        this.LJ = interfaceC494530JKu;
    }

    @UNBridgeMethod
    public void openCustomerPage(@UNBridgeParam final UNBridgeContext uNBridgeContext) {
        C488920Izf.LIZ(this.LIZIZ, new HostRelatedService.OpenCustomerServiceCallback() { // from class: X.0JKk
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public final void hostNotSupport() {
                uNBridgeContext.callBackFailed(-2, "hostNotSupport");
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public final void onLoginFail() {
                uNBridgeContext.callBackFailed(-2, "onLoginFail");
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public final void onLoginUnSupport() {
                uNBridgeContext.callBackFailed(-2, "onLoginUnSupport");
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public final void onLoginWhenBackground() {
                uNBridgeContext.callBackFailed(-2, "fail");
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public final void onSuccess() throws JSONException {
                uNBridgeContext.callBackResult(new HashMap());
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.OpenCustomerServiceCallback
            public final void onFailure(String str) {
                uNBridgeContext.callBackFailed(-2, "fail");
            }
        });
    }

    @UNBridgeMethod
    public void CreateShortcutWithCallback(@UNBridgeParam final UNBridgeContext uNBridgeContext) {
        BdpLogger.d("MiscModule", "CreateShortcut");
        if (uNBridgeContext == null) {
            BdpLogger.e("MiscModule", "context is null");
            return;
        }
        if (!((Boolean) C472370IXo.LIZ("enable_shortcut", Boolean.TRUE)).booleanValue()) {
            uNBridgeContext.callBackFailed(-1, "Shortcut disabled");
            return;
        }
        ShortcutService shortcutService = (ShortcutService) this.LIZIZ.getService(ShortcutService.class);
        if (!shortcutService.isSupported()) {
            HashMap map = new HashMap();
            map.put("errCode", -1);
            map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "feature is not supported in app");
            UNBridge.call("UCCreateShortcutEvent", map);
            return;
        }
        shortcutService.installShortcut(new ShortcutRequest(1, shortcutService.getShortcutEntityFromContext()), new ShortcutResultCallback() { // from class: X.0JKV
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
            public final void onCancel() throws JSONException {
                BdpLogger.d("MiscModule", "CreateShortcut cancel");
                HashMap map2 = new HashMap();
                map2.put("state", "cancel");
                uNBridgeContext.callBackResult(map2);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
            public final void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) throws JSONException {
                BdpLogger.d("MiscModule", "CreateShortcut success");
                HashMap map2 = new HashMap();
                map2.put("state", "ok");
                uNBridgeContext.callBackResult(map2);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
            public final void onFail(ShortcutResultCallback.ShortcutError shortcutError) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CreateShortcut failed, code: -1, msg: ");
                sb.append(shortcutError.name());
                BdpLogger.e("MiscModule", StringBuilderCache.release(sb));
                uNBridgeContext.callBackFailed(-1, shortcutError.name());
            }
        });
    }

    public void FollowAwemeUserProfileByCloud(FollowAwemeCallback followAwemeCallback) {
        String appId = HostAppInfoUtil.getHostInfo().getAppId();
        if (C481000Imt.LIZ(appId) || C481000Imt.LIZIZ(appId) || (appId != null && appId.equals("1180"))) {
            String str = (String) C472370IXo.LIZ("douyin_UserUid", "");
            String str2 = (String) C472370IXo.LIZ("douyin_UsersecUid", "");
            BdpLogger.i("MiscModule", String.format("FollowAwemeUserProfile. uid : %s. suid : %s", str, str2));
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                C494380JKf.LIZIZ(this.LIZIZ, str, str2, followAwemeCallback);
                return;
            } else {
                C494380JKf.LIZ(this.LIZIZ, followAwemeCallback);
                return;
            }
        }
        followAwemeCallback.onFailure(-2, "only can invoke in aweme");
    }

    @UNBridgeMethod
    public void hasBoundDouyin(@UNBridgeParam final UNBridgeContext uNBridgeContext) {
        AwemeService awemeService;
        String appId = HostAppInfoUtil.getHostInfo().getAppId();
        if (C481000Imt.LIZ(appId) || C481000Imt.LIZIZ(appId) || (appId != null && appId.equals("1180"))) {
            BdpAppContext bdpAppContext = this.LIZIZ;
            AwemeCallback awemeCallback = new AwemeCallback() { // from class: X.0JKa
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback
                public final void onFailure(String str) {
                    uNBridgeContext.callBackFailed(-2, "fail");
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback
                public final void onSuccess(FollowAwemeModel followAwemeModel) throws JSONException {
                    String uid = followAwemeModel.getUid();
                    String secUid = followAwemeModel.getSecUid();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("UCBindAwemeCallback ： onBindAwemeResult : ");
                    sb.append(uid);
                    sb.append(" ");
                    sb.append(secUid);
                    BdpLogger.i("MiscModule", StringBuilderCache.release(sb));
                    HashMap map = new HashMap();
                    if (TextUtils.isEmpty(uid) || (TextUtils.equals("0", uid) && TextUtils.isEmpty(secUid))) {
                        map.put("result", Boolean.FALSE);
                    } else {
                        map.put("result", Boolean.TRUE);
                    }
                    uNBridgeContext.callBackResult(map);
                }
            };
            if (bdpAppContext != null && (awemeService = (AwemeService) bdpAppContext.getService(AwemeService.class)) != null && awemeService.hasAwemeDepend()) {
                awemeService.getFollowAwemeModel(awemeCallback);
                return;
            } else {
                awemeCallback.onFailure("feature is not supported in app");
                return;
            }
        }
        uNBridgeContext.callBackFailed(-2, "only can invoke in aweme");
    }

    @UNBridgeMethod(sync = true)
    public boolean isGameFavorite(@UNBridgeParam UNBridgeContext uNBridgeContext) {
        String appId;
        boolean z;
        BdpAppContext bdpAppContext = this.LIZIZ;
        if (bdpAppContext != null) {
            appId = bdpAppContext.getAppInfo().getAppId();
        } else {
            appId = "null";
        }
        Intrinsics.checkNotNullParameter(appId, "appId");
        Iterator<String> it = C483820IrR.LIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                String next = it.next();
                Intrinsics.checkNotNull(next);
                if (appId.contentEquals(next)) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isGameFavorite - isCollected: ");
        sb.append(z);
        sb.append("， appId： ");
        sb.append(appId);
        BdpLogger.d("MiscModule", StringBuilderCache.release(sb));
        return z;
    }

    @UNBridgeMethod(sync = true)
    public boolean Vibrate(@UNBridgeParam("pattern") List<Integer> list, @UNBridgeParam("repeat") int i) {
        Vibrator vibrator = (Vibrator) this.LIZ.getSystemService("vibrator");
        if (list != null && list.size() != 0) {
            long[] jArr = new long[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                jArr[i2] = list.get(i2).intValue();
            }
            vibrator.vibrate(jArr, i);
            return true;
        }
        vibrator.cancel();
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0JKi] */
    @UNBridgeMethod
    public void gameFavour(@UNBridgeParam final UNBridgeContext uNBridgeContext, @UNBridgeParam("isCollected") boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gameFavour - gameCollect: ");
        sb.append(z);
        BdpLogger.d("MiscModule", StringBuilderCache.release(sb));
        C0JKZ.LIZ(this.LIZIZ, z, new InterfaceC494520JKt() { // from class: X.0JKi
            @Override // X.InterfaceC494520JKt
            public final void onSuccess() throws JSONException {
                BdpLogger.d("MiscModule", "game collect success");
                uNBridgeContext.callBackResult(new HashMap());
            }

            @Override // X.InterfaceC494520JKt
            public final void onFail(String str) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("game collect failed, errMsg: ");
                sb2.append(str);
                BdpLogger.e("MiscModule", StringBuilderCache.release(sb2));
                uNBridgeContext.callBackFailed(-1, str);
            }
        });
    }

    @UNBridgeMethod
    public void showToast(@UNBridgeParam("message") String str, @UNBridgeParam("duration") int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showToast : ");
        sb.append(str);
        BdpLogger.d("MiscModule", StringBuilderCache.release(sb));
        Context context = this.LIZ;
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str, i));
        }
    }

    @UNBridgeMethod
    public void IsShortCutExists(@UNBridgeParam final UNBridgeContext uNBridgeContext, final Boolean bool) {
        BdpLogger.d("MiscModule", "IsShortCutExists");
        if (uNBridgeContext == null) {
            BdpLogger.e("MiscModule", "context is null");
        } else if (!((Boolean) C472370IXo.LIZ("enable_shortcut", Boolean.TRUE)).booleanValue()) {
            uNBridgeContext.callBackFailed(-1, "Shortcut disabled");
        } else {
            ShortcutService shortcutService = (ShortcutService) this.LIZIZ.getService(ShortcutService.class);
            shortcutService.checkShortcut(new ShortcutRequest(1, shortcutService.getShortcutEntityFromContext()), new ShortcutResultCallback() { // from class: X.0JKU
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                public final void onCancel() {
                    uNBridgeContext.callBackFailed(-3, "user cancel");
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                public final void onFail(ShortcutResultCallback.ShortcutError shortcutError) {
                    if (ShortcutResultCallback.ShortcutError.FEATURE_UNSUPPORTED == shortcutError) {
                        uNBridgeContext.callBackFailed(-1, "feature not support");
                    } else {
                        uNBridgeContext.callBackFailed(-2, "get shortcut status failed");
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkStatus failed - errCode: ");
                    sb.append(shortcutError.name());
                    BdpLogger.d("MiscModule", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity.ShortcutResultCallback
                public final void onSuccess(ShortcutResultCallback.ShortcutInfo shortcutInfo) throws JSONException {
                    boolean z;
                    boolean z2;
                    if (shortcutInfo != null) {
                        z2 = shortcutInfo.isInstalled;
                        z = shortcutInfo.isNeedUpdate;
                    } else {
                        z = false;
                        z2 = false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkStatus success - exist: ");
                    sb.append(z2);
                    sb.append(", needUpdate: ");
                    sb.append(z);
                    BdpLogger.d("MiscModule", StringBuilderCache.release(sb));
                    HashMap map = new HashMap();
                    if (!bool.booleanValue()) {
                        BdpLogger.d("MiscModule", "suit unity code");
                        if (!z2) {
                            map.put("state", "not_exist");
                        } else {
                            map.put("state", "exist");
                        }
                    } else {
                        try {
                            BdpLogger.d("MiscModule", "suit tmg code");
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("exist", z2);
                            jSONObject.put("needUpdate", z);
                            map.put("status", jSONObject);
                            map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "checkShortcut:ok");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.MiscModule$3", "osu", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("MiscModule", "data res deal fail");
                        }
                    }
                    uNBridgeContext.callBackResult(map);
                }
            });
        }
    }

    @UNBridgeMethod(sync = true)
    public Object getUCConfigCenterValueByKey(@UNBridgeParam("key") String str, @UNBridgeParam("defaultValue") JSONObject jSONObject) {
        try {
            if (jSONObject.has("defaultValue")) {
                Object objLIZ = C472370IXo.LIZ(str, jSONObject.get("defaultValue"));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key:");
                sb.append(str);
                sb.append(",defaultValue:");
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                sb.append(",value:");
                sb.append(objLIZ.toString());
                BdpLogger.d("MiscModule", StringBuilderCache.release(sb));
                return objLIZ;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.mis2", "gucconcevabk", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("MiscModule", e.getMessage());
        }
        return C472370IXo.LIZ(str, null);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0JKw] */
    @UNBridgeMethod
    public void navigateToVideoView(@UNBridgeParam UNBridgeContext uNBridgeContext, @UNBridgeParam("videoId") String videoId) throws JSONException {
        String strOptString;
        final BdpAppContext appContext = this.LIZIZ;
        final C494570JKy c494570JKy = new C494570JKy(uNBridgeContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        final ?? r2 = new InterfaceC494580JKz() { // from class: X.0JKw
            @Override // X.InterfaceC494580JKz
            public final void LIZ(String gid) {
                Intrinsics.checkNotNullParameter(gid, "gid");
                if (TextUtils.isEmpty(gid)) {
                    ((C494570JKy) c494570JKy).LIZ(20000, "gid is empty!");
                    return;
                }
                HostRelatedService hostRelatedService = (HostRelatedService) appContext.getService(HostRelatedService.class);
                final C0JL1 c0jl1 = c494570JKy;
                hostRelatedService.navigateToVideoView(gid, new HostRelatedService.AwemeVideoViewCallback() { // from class: X.0JKx
                    @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.AwemeVideoViewCallback
                    public final void hostNotSupport() {
                        ((C494570JKy) c0jl1).LIZ(10301, "feature is not supported in app");
                    }

                    @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.AwemeVideoViewCallback
                    public final void onSuccess() throws JSONException {
                        C494570JKy c494570JKy2 = (C494570JKy) c0jl1;
                        c494570JKy2.getClass();
                        BdpLogger.d("NavigateToVideo", "navigateToVideoView success");
                        c494570JKy2.LIZ.callBackResult(new HashMap());
                    }

                    @Override // com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.HostRelatedService.AwemeVideoViewCallback
                    public final void onFailure(String msg, int i) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        try {
                            new JSONObject().put("errCode", i);
                            switch (i) {
                                case 1006:
                                    ((C494570JKy) c0jl1).LIZ(21101, "network is unavailable");
                                    break;
                                case 1007:
                                    ((C494570JKy) c0jl1).LIZ(21100, "currentActivity == null");
                                    break;
                                case 1008:
                                    ((C494570JKy) c0jl1).LIZ(20000, "gid is empty!");
                                    break;
                                default:
                                    C0JL1 c0jl12 = c0jl1;
                                    String str = String.format("openAwemeUserProfile:%s", Arrays.copyOf(new Object[]{msg}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                    ((C494570JKy) c0jl12).LIZ(21102, str);
                                    break;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.mi.me.min1.ubasicbase.uc.se.SCVideoViewJumper$navigateToVideoView$1$result$1", "ofai1", "java/lang/Throwable", ProfileManager.VERSION);
                            ((C494570JKy) c0jl1).LIZ(10402, C2228681C4p.LIZ(th));
                        }
                    }
                });
            }
        };
        JSONObject jSONObjectLIZJ = C472780IZd.LIZJ("bdp_tmg_jssdk_configs");
        if (jSONObjectLIZJ != null) {
            strOptString = jSONObjectLIZJ.optString("gid_domain");
            Intrinsics.checkNotNullExpressionValue(strOptString, "configs.optString(\"gid_domain\")");
        } else {
            strOptString = "";
        }
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = "gate.snssdk.com";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(strOptString);
        sb.append("/developer/api/get_gid_str?video_id=");
        sb.append(videoId);
        String strRelease = StringBuilderCache.release(sb);
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("video_id", videoId);
        C2228691C4q.LIZIZ(appContext, strRelease, "GET", null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), new InterfaceC1799260woT() { // from class: X.0JKv
            @Override // X.InterfaceC1799260woT
            public final void LIZ(String state, String str, String str2) {
                String strOptString2;
                Intrinsics.checkNotNullParameter(state, "state");
                String str3 = "";
                if (TextUtils.equals(state, "success") && str2 != null) {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(str2).optJSONObject("data");
                    if (jSONObjectOptJSONObject != null && (strOptString2 = jSONObjectOptJSONObject.optString("gid")) != null) {
                        str3 = strOptString2;
                    }
                    InterfaceC494580JKz interfaceC494580JKz = r2;
                    if (interfaceC494580JKz != null) {
                        interfaceC494580JKz.LIZ(str3);
                        return;
                    }
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("get gig: state ");
                sb2.append(state);
                sb2.append(", errMsg ");
                sb2.append(str);
                sb2.append(", data ");
                sb2.append(str2);
                sb2.append(' ');
                BdpLogger.i("GetShareVideoId", StringBuilderCache.release(sb2));
                InterfaceC494580JKz interfaceC494580JKz2 = r2;
                if (interfaceC494580JKz2 != null) {
                    interfaceC494580JKz2.LIZ("");
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0JKe] */
    @UNBridgeMethod
    public void isFollowDouyin(@UNBridgeParam final UNBridgeContext uNBridgeContext, final Boolean bool) {
        final AwemeService awemeService;
        AwemeService awemeService2;
        String appId = HostAppInfoUtil.getHostInfo().getAppId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFollowDouyin. hostAppId: ");
        sb.append(appId);
        BdpLogger.d("MiscModule", StringBuilderCache.release(sb));
        if (C481000Imt.LIZ(appId) || C481000Imt.LIZIZ(appId) || (appId != null && appId.equals("1180"))) {
            String uid = (String) C472370IXo.LIZ("douyin_UserUid", "");
            String secUid = (String) C472370IXo.LIZ("douyin_UsersecUid", "");
            if (!TextUtils.isEmpty(uid) && !TextUtils.isEmpty(secUid)) {
                BdpAppContext bdpAppContext = this.LIZIZ;
                FollowAwemeCallback followAwemeCallback = new FollowAwemeCallback() { // from class: X.0JKd
                    @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
                    public final void onFollowAwemeResult(Boolean bool2) throws JSONException {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("checkFollowAweState - onFollowAwemeResult - result: ");
                        sb2.append(bool2);
                        BdpLogger.d("MiscModule", StringBuilderCache.release(sb2));
                        HashMap map = new HashMap();
                        if (bool2 == null) {
                            bool2 = Boolean.FALSE;
                        }
                        if (!bool.booleanValue()) {
                            map.put("result", bool2);
                        } else {
                            map.put("hasFollowed", bool2);
                            map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "checkFollowAweme State:ok");
                        }
                        uNBridgeContext.callBackResult(map);
                    }

                    @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
                    public final void onFailure(int i, String str) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("checkFollowAweState - onFailure, errCode: ");
                        sb2.append(i);
                        sb2.append(", errMsg: ");
                        sb2.append(str);
                        BdpLogger.d("MiscModule", StringBuilderCache.release(sb2));
                        if (str == null) {
                            str = "null error msg";
                        }
                        uNBridgeContext.callBackFailed(i, str);
                    }
                };
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(secUid, "secUid");
                if (TextUtils.isEmpty(uid) && TextUtils.isEmpty(secUid)) {
                    followAwemeCallback.onFailure(-5, "id is empty");
                    return;
                }
                if (bdpAppContext != null && (awemeService2 = (AwemeService) bdpAppContext.getService(AwemeService.class)) != null && awemeService2.hasAwemeDepend()) {
                    if (!awemeService2.hasLogin()) {
                        followAwemeCallback.onFailure(-3, "no login");
                        return;
                    } else {
                        awemeService2.checkFollowAwemeState(uid, secUid, followAwemeCallback);
                        return;
                    }
                }
                followAwemeCallback.onFailure(-2, "feature is not supported in app");
                return;
            }
            BdpAppContext bdpAppContext2 = this.LIZIZ;
            final ?? r2 = new FollowAwemeCallback() { // from class: X.0JKe
                @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
                public final void onFollowAwemeResult(Boolean bool2) throws JSONException {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("checkFollowAweState2 - onFollowAwemeResult - result: ");
                    sb2.append(bool2);
                    BdpLogger.d("MiscModule", StringBuilderCache.release(sb2));
                    HashMap map = new HashMap();
                    if (bool2 == null) {
                        bool2 = Boolean.FALSE;
                    }
                    map.put("result", bool2);
                    uNBridgeContext.callBackResult(map);
                }

                @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
                public final void onFailure(int i, String str) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("checkFollowAweState2 - onFailure, errCode: ");
                    sb2.append(i);
                    sb2.append(", errMsg: ");
                    sb2.append(str);
                    BdpLogger.d("MiscModule", StringBuilderCache.release(sb2));
                    if (str == null) {
                        str = "null error msg";
                    }
                    uNBridgeContext.callBackFailed(i, str);
                }
            };
            if (bdpAppContext2 != null && (awemeService = (AwemeService) bdpAppContext2.getService(AwemeService.class)) != null && awemeService.hasAwemeDepend()) {
                awemeService.getFollowAwemeModel(new AwemeCallback() { // from class: X.0JKh
                    @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback
                    public final void onFailure(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        r2.onFailure(-5, msg);
                    }

                    @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback
                    public final void onSuccess(FollowAwemeModel awemeModel) {
                        Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
                        if (!awemeModel.getHasFollowedCallback()) {
                            r2.onFailure(-2, "feature is not supported in app");
                        }
                        if ((TextUtils.isEmpty(awemeModel.getUid()) || Intrinsics.areEqual("0", awemeModel.getUid())) && TextUtils.isEmpty(awemeModel.getSecUid())) {
                            r2.onFailure(-5, "id is empty");
                        } else if (!awemeService.hasLogin()) {
                            r2.onFailure(-3, "no login");
                        } else {
                            awemeService.checkFollowAwemeState(awemeModel.getUid(), awemeModel.getSecUid(), r2);
                        }
                    }
                });
                return;
            } else {
                r2.onFailure(-2, "feature is not supported in app");
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isFollowDouyin not support in current host, hostAppId: ");
        sb2.append(appId);
        BdpLogger.e("MiscModule", StringBuilderCache.release(sb2));
        uNBridgeContext.callBackFailed(-1, "isFollowDouyin not support");
    }

    @UNBridgeMethod
    public void openCustomerServiceConversation(@UNBridgeParam UNBridgeContext uNBridgeContext, @UNBridgeParam("type") int i, @UNBridgeParam("sessionFrom") String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openCustomerServiceConversation type:");
        sb.append(i);
        sb.append(", sessionFrom:");
        sb.append(str);
        BdpLogger.d("MiscModule", StringBuilderCache.release(sb));
        if (i == 2) {
            BdpAppContext appContext = this.LIZIZ;
            final C0JKY c0jky = new C0JKY(this, uNBridgeContext);
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            String appId = appContext.getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            String appId2 = HostAppInfoUtil.getHostInfo().getAppId();
            if (!Intrinsics.areEqual("1128", appId2)) {
                c0jky.LIZ(-1, "hostNotSupport");
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aid", appId2);
            jSONObject.put(Constants.APP_ID, appId);
            jSONObject.put("is_ios", false);
            C2228691C4q.LIZIZ(appContext, "https://minigame.zijieapi.com/mgplatform/api/apps/im/schema", "POST", null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), new InterfaceC1799260woT() { // from class: X.0JKX
                @Override // X.InterfaceC1799260woT
                public final void LIZ(String state, String str2, String str3) throws JSONException {
                    String strOptString;
                    Intrinsics.checkNotNullParameter(state, "state");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("get schema resp ->state:");
                    sb2.append(state);
                    sb2.append(", errMsg:");
                    sb2.append(str2);
                    sb2.append(", data:");
                    sb2.append(str3);
                    BdpLogger.d("SCCustomer", StringBuilderCache.release(sb2));
                    if (Intrinsics.areEqual("success", state) && str3 != null) {
                        JSONObject jSONObject2 = new JSONObject(str3);
                        int iOptInt = jSONObject2.optInt("err_no");
                        String errTips = jSONObject2.optString("err_tips");
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("data");
                        if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("schema")) != null) {
                            C0JKY c0jky2 = (C0JKY) c0jky;
                            c0jky2.getClass();
                            BdpLogger.d("MiscModule", "openIMCustomer onSuccess");
                            JSONObject jSONObject3 = new JSONObject();
                            try {
                                jSONObject3.put("schema", strOptString);
                                jSONObject3.put("isInner", true);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.MiscModule$11", "osu", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            C0JFO.LJI(c0jky2.LIZIZ.LIZIZ).openSchema(c0jky2.LIZ, jSONObject3);
                            return;
                        }
                        InterfaceC488930Izg interfaceC488930Izg = c0jky;
                        Intrinsics.checkNotNullExpressionValue(errTips, "errTips");
                        ((C0JKY) interfaceC488930Izg).LIZ(iOptInt, errTips);
                        return;
                    }
                    ((C0JKY) c0jky).LIZ(-1, "request im page url error");
                }
            });
            return;
        }
        openCustomerPage(uNBridgeContext);
    }

    @UNBridgeMethod(sync = true)
    public int StarkUnitySdkInit(@UNBridgeParam("unitySDKVersion") String unitySDKVersion, @UNBridgeParam("unityEngineVersion") String engineVersion, @UNBridgeParam("containerConfig") String str) throws JSONException, NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StarkUnitySdkInit : ");
        sb.append(unitySDKVersion);
        sb.append(" ");
        sb.append(engineVersion);
        BdpLogger.i("MiscModule", StringBuilderCache.release(sb));
        LJFF = eContainerType.Unity;
        BdpAppContext appContext = this.LIZIZ;
        int engineCode = C472290IXg.LIZIZ.LIZJ.getEngineCode();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(unitySDKVersion, "unitySDKVersion");
        Intrinsics.checkNotNullParameter(engineVersion, "engineVersion");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("unity_sdk_version", unitySDKVersion);
        jSONObject.put("engine_version", engineVersion);
        C473750IbC.LIZ(appContext, "mp_engine_start", engineCode, jSONObject);
        if (unitySDKVersion.isEmpty()) {
            return 1;
        }
        if (engineVersion.contains("2017")) {
            return 2;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                C472370IXo.LIZJ(C472370IXo.LIZJ, jSONObject2.get(next), next);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.mis2", "sta28uni1sdin", "java/lang/Exception", ProfileManager.VERSION);
            Context context = this.LIZ;
            if (context != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "ContainerConfig parse error!", 0));
            }
            BdpLogger.e("MiscModule", "OnStarkUnitySDKInitFinishEvent", e);
        }
        C0JFO.LJI.setUnityVersions(unitySDKVersion, engineVersion);
        BdpPool.runOnMain(new ARunnableS42S1100000_11(this, str, 0));
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.0JKj] */
    @UNBridgeMethod
    public void showFavouriteGuide(@UNBridgeParam final UNBridgeContext uNBridgeContext, @UNBridgeParam("type") String str, @UNBridgeParam(MiPushMessage.KEY_CONTENT) String str2, @UNBridgeParam("position") String str3) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showFavouriteGuide - type: ");
        sb.append(str);
        sb.append("， content： ");
        sb.append(str2);
        sb.append(", position: ");
        sb.append(str3);
        BdpLogger.d("MiscModule", StringBuilderCache.release(sb));
        if (!((Boolean) C472370IXo.LIZ("enable_favorite", Boolean.TRUE)).booleanValue()) {
            uNBridgeContext.callBackFailed(-1, "favorite disabled");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", str);
            jSONObject.put(MiPushMessage.KEY_CONTENT, str2);
            jSONObject.put("position", str3);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showFavouriteGuide - param: ");
            sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            BdpLogger.d("MiscModule", StringBuilderCache.release(sb2));
            C0JKZ.LIZIZ(this.LIZIZ, jSONObject, new InterfaceC494520JKt() { // from class: X.0JKj
                @Override // X.InterfaceC494520JKt
                public final void onSuccess() throws JSONException {
                    BdpLogger.d("MiscModule", "showFavouriteGuide success");
                    uNBridgeContext.callBackResult(new HashMap());
                }

                @Override // X.InterfaceC494520JKt
                public final void onFail(String str4) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("showFavouriteGuide failed, errMsg: ");
                    sb3.append(str4);
                    BdpLogger.e("MiscModule", StringBuilderCache.release(sb3));
                    uNBridgeContext.callBackFailed(-1, str4);
                }
            });
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.mis2", "sfav1gu", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("showFavouriteGuide exception: ");
            sb3.append(e.getMessage());
            BdpLogger.e("MiscModule", StringBuilderCache.release(sb3));
            uNBridgeContext.callBackFailed(-1, e.getMessage());
        }
    }

    public MiscModule(Context context, BdpAppContext bdpAppContext, CloseModule closeModule, GameRecorderModule gameRecorderModule, InterfaceC494530JKu interfaceC494530JKu) {
        this.LIZ = context;
        this.LIZIZ = bdpAppContext;
        this.LIZJ = closeModule;
        this.LIZLLL = gameRecorderModule;
        this.LJ = interfaceC494530JKu;
    }
}

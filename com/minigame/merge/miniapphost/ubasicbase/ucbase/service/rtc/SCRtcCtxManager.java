package com.minigame.merge.miniapphost.ubasicbase.ucbase.service.rtc;

import com.byted.mgl.merge.service.api.rtc.IMglRtcEngine;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.rtc.SCRtcCtxManager;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class SCRtcCtxManager {
    public static volatile IMglRtcEngine LIZ;
    public static Function2<? super String, ? super JSONObject, Unit> LIZIZ;
    public static volatile String LIZJ;

    public static void LIZ(final String str, final JSONObject jSONObject) {
        if (LIZIZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCallBack");
        }
        BdpPool.execute(new Runnable() { // from class: X.0wwH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function2<? super String, ? super JSONObject, Unit> function2 = SCRtcCtxManager.LIZIZ;
                if (function2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCallBack");
                    function2 = null;
                }
                function2.invoke(str, jSONObject);
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static int LIZIZ(BdpAppContext appContext, String type, JSONObject data, Function2 callback) {
        IMglRtcEngine iMglRtcEngine;
        IMglRtcEngine iMglRtcEngine2;
        IMglRtcEngine iMglRtcEngine3;
        IMglRtcEngine iMglRtcEngine4;
        IMglRtcEngine iMglRtcEngine5;
        IMglRtcEngine iMglRtcEngine6;
        IMglRtcEngine iMglRtcEngine7;
        IMglRtcEngine iMglRtcEngine8;
        IMglRtcEngine iMglRtcEngine9;
        IMglRtcEngine iMglRtcEngine10;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("operateRtcEngine，type is ");
        sb.append(type);
        sb.append(" and data is ");
        sb.append(data);
        BdpLogger.d("SCRtcCtxManager", StringBuilderCache.release(sb));
        LIZIZ = callback;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 21100;
        int iMuteRemoteAudioStream = 21104;
        switch (type.hashCode()) {
            case -1981289072:
                if (type.equals("setEnableLocalAudio") && (iMglRtcEngine = LIZ) != null) {
                    intRef.element = iMglRtcEngine.setEnableLocalAudio(data.optBoolean("enable"));
                    break;
                }
                break;
            case -1884369884:
                if (type.equals("adjustRecordingSignalVolume") && (iMglRtcEngine2 = LIZ) != null) {
                    intRef.element = iMglRtcEngine2.adjustRecordingSignalVolume(data.optInt("volume", 100));
                    break;
                }
                break;
            case -1717417545:
                if (type.equals("muteRemoteAudioStream") && (iMglRtcEngine3 = LIZ) != null) {
                    String strOptString = data.optString("uid", "");
                    boolean zOptBoolean = data.optBoolean("enable");
                    if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                        iMuteRemoteAudioStream = iMglRtcEngine3.muteRemoteAudioStream(strOptString, zOptBoolean);
                    }
                    intRef.element = iMuteRemoteAudioStream;
                    break;
                }
                break;
            case -1401803483:
                if (type.equals("joinRoom")) {
                    final String strOptString2 = data.optString("roomId", "");
                    final String strOptString3 = data.optString("uid", "");
                    final String strOptString4 = data.optString("token", "");
                    if (strOptString2 != null && !StringsKt__StringsKt.isBlank(strOptString2) && strOptString3 != null && !StringsKt__StringsKt.isBlank(strOptString3) && strOptString4 != null && !StringsKt__StringsKt.isBlank(strOptString4)) {
                        if (LIZ != null) {
                            final ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(intRef, 114);
                            AuthorizeManager authorizeManager = ((AuthorizationService) appContext.getService(AuthorizationService.class)).getAuthorizeManager();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(MiniGamePermissions.RECORD_AUDIO);
                            AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
                            builder.setApiName("joinRoom");
                            builder.setAutoSystemAuth(true);
                            authorizeManager.requestBdpAppPermission(new AppPermissionRequest(arrayList, builder.build()), new AppAuthorizeCallback() { // from class: X.0ww1
                                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                                public final void onDenied(AppPermissionResult result) {
                                    Intrinsics.checkNotNullParameter(result, "result");
                                    aLambdaS888S0100000_4.invoke(21103);
                                }

                                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                                public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                                    Intrinsics.checkNotNullParameter(result, "result");
                                    aLambdaS888S0100000_4.invoke(21103);
                                }

                                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                                public final void onGranted(AppPermissionResult result) {
                                    Intrinsics.checkNotNullParameter(result, "result");
                                    IMglRtcEngine iMglRtcEngine11 = SCRtcCtxManager.LIZ;
                                    if (iMglRtcEngine11 != null) {
                                        aLambdaS888S0100000_4.invoke(Integer.valueOf(iMglRtcEngine11.joinChannel(strOptString4, strOptString2, strOptString3)));
                                    }
                                }
                            });
                            break;
                        }
                    } else {
                        intRef.element = 21104;
                        break;
                    }
                }
                break;
            case -1216784823:
                if (type.equals("enableAudioVolumeIndication") && (iMglRtcEngine4 = LIZ) != null) {
                    intRef.element = iMglRtcEngine4.enableAudioVolumeIndication(data.optInt("volume", CameraPositionSearchWaitTime.DEFAULT));
                    break;
                }
                break;
            case -1035105332:
                if (type.equals("adjustPlaybackSignalVolume") && (iMglRtcEngine5 = LIZ) != null) {
                    intRef.element = iMglRtcEngine5.adjustPlaybackSignalVolume(data.optInt("volume", 100));
                    break;
                }
                break;
            case -428217660:
                if (type.equals("muteLocalAudioStream") && (iMglRtcEngine6 = LIZ) != null) {
                    intRef.element = iMglRtcEngine6.muteLocalAudioStream(data.optBoolean("enable"));
                    break;
                }
                break;
            case 426457681:
                if (type.equals("setEnableAudio") && (iMglRtcEngine7 = LIZ) != null) {
                    intRef.element = iMglRtcEngine7.setEnableAudio(data.optBoolean("enable", false));
                    break;
                }
                break;
            case 723908714:
                if (type.equals("extraEvent") && (iMglRtcEngine8 = LIZ) != null) {
                    intRef.element = iMglRtcEngine8.extraEvent(data);
                    break;
                }
                break;
            case 1150460648:
                if (type.equals("muteAllRemoteAudioStream") && (iMglRtcEngine9 = LIZ) != null) {
                    intRef.element = iMglRtcEngine9.muteAllRemoteAudioStream(data.optBoolean("enable"));
                    break;
                }
                break;
            case 1557372922:
                if (type.equals("destroy")) {
                    IMglRtcEngine iMglRtcEngine11 = LIZ;
                    if (iMglRtcEngine11 != null) {
                        intRef.element = iMglRtcEngine11.destroy();
                    }
                    LIZ = null;
                    break;
                }
                break;
            case 1661210674:
                if (type.equals("leaveRoom") && (iMglRtcEngine10 = LIZ) != null) {
                    intRef.element = iMglRtcEngine10.leaveChannel();
                    break;
                }
                break;
        }
        return intRef.element;
    }
}

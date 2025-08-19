package com.ss.android.ugc.aweme.rewarded_ad.live;

import X.C21484318vm;
import X.C21484418vn;
import X.C21484618vp;
import X.C21484718vq;
import android.app.Activity;
import android.content.Context;
import android.os.Process;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.live.ILiveMessageManager;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import com.ss.android.excitingvideo.live.ExitLiveRoomReason;
import com.ss.android.excitingvideo.live.ILiveService;
import com.ss.android.excitingvideo.live.ILiveStatusListener;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.LiveAd;
import com.ss.android.excitingvideo.model.RawLive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.rewarded_ad.ab.EnableMiniAppLiveMessage;
import com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppHostIpcProvider;
import com.ss.android.ugc.aweme.rewarded_ad.listener.MiniAppIpcListener;
import com.ss.android.ugc.aweme.rewarded_ad.live.AbsMiniAppLiveServiceImpl;
import com.ss.android.ugc.aweme.rewarded_ad.model.MiniAppInfo;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public abstract class AbsMiniAppLiveServiceImpl implements ILiveService {
    public static final C21484418vn Companion = new C21484418vn();
    public List<? extends IJsBridgeMethod> cachedJsBridgeMethodList;
    public ILiveStatusListener cachedLiveStatusListener;

    public abstract ILiveMessageManager createCustomSceneMessageManagerInMiniAppProcess(Context context, long j, String str, Map<String, String> map, int i);

    @Override // com.ss.android.excitingvideo.live.ILiveService
    public View createLivePlayerView(Context context, JSONObject jSONObject) {
        return null;
    }

    public abstract boolean doOpenLiveInMiniAppProcess(String str, String str2, MiniAppInfo miniAppInfo);

    public abstract MiniAppInfo getMiniAppInfo(Activity activity, String str);

    @Override // com.ss.android.excitingvideo.live.ILiveService
    public boolean isLiveAvailable() {
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.isLiveAvailable()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void log(String msg) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.excitingvideo.live.ILiveService
    public void preloadPreviewStream(C21484718vq c21484718vq, RawLive rawLive) {
        ILiveService.DefaultImpls.preloadPreviewStream(this, c21484718vq, rawLive);
    }

    @Override // com.ss.android.excitingvideo.live.ILiveService
    public void sendEvent2Live(String str, JSONObject jSONObject) {
        ILiveService.DefaultImpls.sendEvent2Live(this, str, jSONObject);
    }

    public final void notifyLiveEventInMiniAppProcess(String eventName, JSONObject jSONObject) {
        ExitLiveRoomReason exitLiveRoomReasonValueOf;
        String strOptString;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C21484418vn c21484418vn = Companion;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyLiveEventInMiniAppProcess: eventName=");
        sb.append(eventName);
        sb.append(", params=");
        sb.append(jSONObject);
        String strRelease = StringBuilderCache.release(sb);
        c21484418vn.getClass();
        C21484418vn.LIZ(strRelease);
        if (Intrinsics.areEqual(eventName, "onEnterLiveRoom")) {
            ILiveStatusListener iLiveStatusListener = this.cachedLiveStatusListener;
            if (iLiveStatusListener != null) {
                iLiveStatusListener.onEnterLiveRoom(jSONObject);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(eventName, "onExitLiveRoom")) {
            return;
        }
        if (jSONObject == null || (strOptString = jSONObject.optString(MiPushCommandMessage.KEY_REASON)) == null || (exitLiveRoomReasonValueOf = ExitLiveRoomReason.valueOf(strOptString)) == null) {
            exitLiveRoomReasonValueOf = ExitLiveRoomReason.NORMAL_EXIT;
        }
        ILiveStatusListener iLiveStatusListener2 = this.cachedLiveStatusListener;
        if (iLiveStatusListener2 == null) {
            return;
        }
        iLiveStatusListener2.onExitLiveRoom(exitLiveRoomReasonValueOf, jSONObject);
    }

    public final void handleLiveJsBridgeInMiniAppProcess(String methodName, JSONObject jSONObject, final MiniAppIpcListener<JSONObject> callback) {
        Object next;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C21484418vn c21484418vn = Companion;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleLiveJsBridgeInMiniAppProcess: methodName=");
        sb.append(methodName);
        sb.append(", params=");
        sb.append(jSONObject);
        sb.append(", callback=");
        sb.append(callback);
        String strRelease = StringBuilderCache.release(sb);
        c21484418vn.getClass();
        C21484418vn.LIZ(strRelease);
        List<? extends IJsBridgeMethod> list = this.cachedJsBridgeMethodList;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((IJsBridgeMethod) next).getName(), methodName)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IJsBridgeMethod iJsBridgeMethod = (IJsBridgeMethod) next;
            if (iJsBridgeMethod != null) {
                iJsBridgeMethod.handle(jSONObject, new IJsBridge() { // from class: X.0wiy
                    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridge
                    public final Context getContext() {
                        return null;
                    }

                    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridge
                    public final void sendJsEvent(String str, JSONObject jSONObject2) {
                    }

                    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridge
                    public final void invokeJsCallback(JSONObject jSONObject2) {
                        callback.onResponse(jSONObject2);
                    }
                });
            }
        }
    }

    @Override // com.ss.android.excitingvideo.live.ILiveService
    public ILiveMessageManager createCustomSceneMessageManager(Context context, long j, String str, Map<String, String> map) {
        if (!((Boolean) EnableMiniAppLiveMessage.LIZ.getValue()).booleanValue()) {
            Companion.getClass();
            return null;
        }
        C21484418vn c21484418vn = Companion;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createCustomSceneMessageManager: roomId=");
        sb.append(j);
        sb.append(", scene=");
        sb.append(str);
        sb.append(", extraParams=");
        sb.append(map);
        String strRelease = StringBuilderCache.release(sb);
        c21484418vn.getClass();
        C21484418vn.LIZ(strRelease);
        return createCustomSceneMessageManagerInMiniAppProcess(context, j, str, map, Process.myPid());
    }

    public final void openLiveInMainProcess(Activity activity, LiveAd liveAd, JSONObject jSONObject, final MiniAppHostIpcProvider miniAppHostIpcProvider) {
        C21484418vn c21484418vn = Companion;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openLiveInMainProcess: activity=");
        sb.append(activity);
        sb.append(", liveAd=");
        sb.append(liveAd);
        sb.append(", params=");
        sb.append(jSONObject);
        sb.append(", ipcProvider=");
        sb.append(miniAppHostIpcProvider);
        String strRelease = StringBuilderCache.release(sb);
        c21484418vn.getClass();
        C21484418vn.LIZ(strRelease);
        if (activity == null || liveAd == null || jSONObject == null || miniAppHostIpcProvider == null) {
            return;
        }
        final String strOptString = jSONObject.optString("mini_app_id");
        Intrinsics.checkNotNull(strOptString);
        ILiveStatusListener iLiveStatusListener = new ILiveStatusListener(strOptString, miniAppHostIpcProvider) { // from class: X.18vk
            public final String LIZ;
            public final MiniAppHostIpcProvider LIZIZ;

            @Override // com.ss.android.excitingvideo.live.ILiveStatusListener
            public final void onEnterLiveRoom(JSONObject jSONObject2) {
                C21484418vn c21484418vn2 = AbsMiniAppLiveServiceImpl.Companion;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onEnterLiveRoom: params=");
                sb2.append(jSONObject2);
                String strRelease2 = StringBuilderCache.release(sb2);
                c21484418vn2.getClass();
                C21484418vn.LIZ(strRelease2);
                this.LIZIZ.notifyLiveEvent(this.LIZ, "onEnterLiveRoom", jSONObject2);
            }

            {
                Intrinsics.checkNotNullParameter(strOptString, "appId");
                Intrinsics.checkNotNullParameter(miniAppHostIpcProvider, "ipcProvider");
                this.LIZ = strOptString;
                this.LIZIZ = miniAppHostIpcProvider;
            }

            @Override // com.ss.android.excitingvideo.live.ILiveStatusListener
            public final void onExitLiveRoom(ExitLiveRoomReason reason, JSONObject jSONObject2) throws JSONException {
                Intrinsics.checkNotNullParameter(reason, "reason");
                C21484418vn c21484418vn2 = AbsMiniAppLiveServiceImpl.Companion;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onExitLiveRoom: reason=");
                sb2.append(reason);
                sb2.append(", params=");
                sb2.append(jSONObject2);
                String strRelease2 = StringBuilderCache.release(sb2);
                c21484418vn2.getClass();
                C21484418vn.LIZ(strRelease2);
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                jSONObject2.put(MiPushCommandMessage.KEY_REASON, reason.toString());
                this.LIZIZ.notifyLiveEvent(this.LIZ, "onExitLiveRoom", jSONObject2);
            }
        };
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C21484318vm[]{new C21484318vm(strOptString, "getLiveRewardedAdInfo", miniAppHostIpcProvider), new C21484318vm(strOptString, "notifyLiveRewardedAdStatus", miniAppHostIpcProvider)});
        ILiveService c21484618vp = (ILiveService) BDAServiceManager.getService(ILiveService.class, null);
        if (c21484618vp == null) {
            c21484618vp = new C21484618vp();
            BDAServiceManager.registerService(ILiveService.class, c21484618vp);
        }
        ILiveService.DefaultImpls.openLive$default(c21484618vp, activity, liveAd, jSONObject, iLiveStatusListener, listListOf, null, 32, null);
    }

    @Override // com.ss.android.excitingvideo.live.ILiveService
    public boolean openLive(Activity activity, LiveAd liveAd, JSONObject jSONObject, final ILiveStatusListener iLiveStatusListener, List<? extends IJsBridgeMethod> list, View view) throws JSONException {
        String string;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Map<String, Object> mpParamsDataMap;
        Object obj;
        C21484418vn c21484418vn = Companion;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openLiveInMiniAppProcess: activity=");
        sb.append(activity);
        sb.append(", liveAd=");
        sb.append(liveAd);
        sb.append(", params=");
        sb.append(jSONObject);
        sb.append(", listener=");
        sb.append(iLiveStatusListener);
        sb.append(", methodList=");
        sb.append(list);
        String strRelease = StringBuilderCache.release(sb);
        c21484418vn.getClass();
        C21484418vn.LIZ(strRelease);
        if (activity == null || liveAd == null) {
            return false;
        }
        ExcitingAdParamsModel adParamsModel = liveAd.getAdParamsModel();
        if (adParamsModel != null && (mpParamsDataMap = adParamsModel.getMpParamsDataMap()) != null && (obj = mpParamsDataMap.get(Constants.APP_ID)) != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        MiniAppInfo miniAppInfo = getMiniAppInfo(activity, string);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("openLiveInMiniAppProcess: appId=");
        sb2.append(string);
        sb2.append(", appInfo=");
        sb2.append(miniAppInfo);
        C21484418vn.LIZ(StringBuilderCache.release(sb2));
        if (miniAppInfo == null) {
            return false;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("mini_app_id", miniAppInfo.getAppId());
        this.cachedLiveStatusListener = new ILiveStatusListener() { // from class: X.18RS
            @Override // com.ss.android.excitingvideo.live.ILiveStatusListener
            public final void onEnterLiveRoom(JSONObject jSONObject2) {
                ILiveStatusListener iLiveStatusListener2 = iLiveStatusListener;
                if (iLiveStatusListener2 != null) {
                    iLiveStatusListener2.onEnterLiveRoom(jSONObject2);
                }
            }

            @Override // com.ss.android.excitingvideo.live.ILiveStatusListener
            public final void onExitLiveRoom(ExitLiveRoomReason reason, JSONObject jSONObject2) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                ILiveStatusListener iLiveStatusListener2 = iLiveStatusListener;
                if (iLiveStatusListener2 != null) {
                    iLiveStatusListener2.onExitLiveRoom(reason, jSONObject2);
                }
                AbsMiniAppLiveServiceImpl absMiniAppLiveServiceImpl = this;
                absMiniAppLiveServiceImpl.cachedLiveStatusListener = null;
                absMiniAppLiveServiceImpl.cachedJsBridgeMethodList = null;
            }
        };
        this.cachedJsBridgeMethodList = list;
        JSONObject adJsonObject = liveAd.getAdJsonObject();
        if (adJsonObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(adJsonObject)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        return doOpenLiveInMiniAppProcess(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, miniAppInfo);
    }
}

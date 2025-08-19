package com.bytedance.bdp.live.livecontainer.miniapp;

import X.C1095390eVC;
import X.C1470270oFq;
import X.C19901212n1;
import X.InterfaceC19901112n0;
import X.InterfaceC19901312n2;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppbrandHostConstants;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class MiniAppPluginEventManager {
    public static final MiniAppPluginEventManager INSTANCE = new MiniAppPluginEventManager();
    public static final ConcurrentHashMap<String, WeakReference<InterfaceC19901312n2>> listenerMap = new ConcurrentHashMap<>();

    public final boolean startFromLiveOpenPlatform(String str) {
        return listenerMap.containsKey(str);
    }

    public final void removeCustomEventListener(String str) {
        C1095390eVC.LIZ();
        listenerMap.remove(str);
    }

    public final void clickMoreButton(String str) throws JSONException {
        InterfaceC19901312n2 interfaceC19901312n2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("点击更多按钮, appId: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        if (weakReference != null && (interfaceC19901312n2 = weakReference.get()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", "clickMore");
            interfaceC19901312n2.onEvent(jSONObject);
        }
    }

    public final void clickUnMountButton(String str) throws JSONException {
        InterfaceC19901312n2 interfaceC19901312n2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("点击退出挂载按钮, appId: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        if (weakReference != null && (interfaceC19901312n2 = weakReference.get()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", "clickUnMount");
            interfaceC19901312n2.onEvent(jSONObject);
        }
    }

    public final boolean isLiveCasting(String str) {
        InterfaceC19901312n2 interfaceC19901312n2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("小程序是否正在投屏中, appId: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        InterfaceC19901312n2 interfaceC19901312n22 = null;
        if (weakReference != null) {
            interfaceC19901312n2 = weakReference.get();
        } else {
            interfaceC19901312n2 = null;
        }
        if (interfaceC19901312n2 instanceof InterfaceC19901112n0) {
            interfaceC19901312n22 = interfaceC19901312n2;
        }
        InterfaceC19901112n0 interfaceC19901112n0 = (InterfaceC19901112n0) interfaceC19901312n22;
        if (interfaceC19901112n0 != null) {
            return interfaceC19901112n0.LIZ();
        }
        return false;
    }

    public final boolean isMountedInLive(String str) {
        InterfaceC19901312n2 interfaceC19901312n2;
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        InterfaceC19901312n2 interfaceC19901312n22 = null;
        if (weakReference != null) {
            interfaceC19901312n2 = weakReference.get();
        } else {
            interfaceC19901312n2 = null;
        }
        if (interfaceC19901312n2 instanceof InterfaceC19901112n0) {
            interfaceC19901312n22 = interfaceC19901312n2;
        }
        InterfaceC19901112n0 interfaceC19901112n0 = (InterfaceC19901112n0) interfaceC19901312n22;
        if (interfaceC19901112n0 != null) {
            return interfaceC19901112n0.LIZIZ();
        }
        return false;
    }

    public final void notifyMiniAppShow(String str) throws JSONException {
        InterfaceC19901312n2 interfaceC19901312n2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("收到小程序页面展示消息, appId: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        if (weakReference != null && (interfaceC19901312n2 = weakReference.get()) != null) {
            JSONObject jSONObject = new JSONObject();
            C1095390eVC.LIZ();
            jSONObject.put("event", "miniAppShow");
            interfaceC19901312n2.onEvent(jSONObject);
        }
    }

    public final void openSettingPage(String str) throws JSONException {
        InterfaceC19901312n2 interfaceC19901312n2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("收到打开讲解卡设置页面消息, appId: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        if (weakReference != null && (interfaceC19901312n2 = weakReference.get()) != null) {
            JSONObject jSONObject = new JSONObject();
            C1095390eVC.LIZ();
            jSONObject.put("event", "openSettingPage");
            interfaceC19901312n2.onEvent(jSONObject);
        }
    }

    public final void unMount(String str) throws JSONException {
        InterfaceC19901312n2 interfaceC19901312n2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("收到取消挂载消息, appId: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        if (weakReference != null && (interfaceC19901312n2 = weakReference.get()) != null) {
            JSONObject jSONObject = new JSONObject();
            C1095390eVC.LIZ();
            jSONObject.put("event", "unMount");
            interfaceC19901312n2.onEvent(jSONObject);
        }
    }

    public final void addCustomEventListener(String str, InterfaceC19901312n2 interfaceC19901312n2) {
        C1095390eVC.LIZ();
        listenerMap.put(str, new WeakReference<>(interfaceC19901312n2));
    }

    public final PageConfig getCurPageConfig(String str, String str2) {
        InterfaceC19901312n2 interfaceC19901312n2;
        PageConfig pageConfig;
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        InterfaceC19901312n2 interfaceC19901312n22 = null;
        if (weakReference != null) {
            interfaceC19901312n2 = weakReference.get();
        } else {
            interfaceC19901312n2 = null;
        }
        if (interfaceC19901312n2 instanceof InterfaceC19901112n0) {
            interfaceC19901312n22 = interfaceC19901312n2;
        }
        InterfaceC19901112n0 interfaceC19901112n0 = (InterfaceC19901112n0) interfaceC19901312n22;
        if (interfaceC19901112n0 == null || (pageConfig = interfaceC19901112n0.LIZLLL()) == null) {
            pageConfig = new PageConfig(PageStatus.ADD, true);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("小程序获取页面配置, appId: ");
        sb.append(str);
        sb.append(' ');
        sb.append(str2);
        sb.append(' ');
        sb.append(pageConfig);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        return pageConfig;
    }

    public final void logLiveCastMenuItemClick(String str, boolean z) throws JSONException {
        InterfaceC19901312n2 interfaceC19901312n2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("通知投屏按钮点击, appId: ");
        sb.append(str);
        sb.append(" , cancel: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        if (weakReference != null && (interfaceC19901312n2 = weakReference.get()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", "logLiveCastBtnClick");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cancel", z);
            jSONObject2.put("appId", str);
            jSONObject.put("param", jSONObject2);
            interfaceC19901312n2.onEvent(jSONObject);
        }
    }

    public final void logLiveCastMenuItemShow(String str, boolean z) throws JSONException {
        InterfaceC19901312n2 interfaceC19901312n2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("通知投屏按钮展示, appId: ");
        sb.append(str);
        sb.append(" , cancel: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        if (weakReference != null && (interfaceC19901312n2 = weakReference.get()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", "logLiveCastBtnShow");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cancel", z);
            jSONObject2.put("appId", str);
            jSONObject.put("param", jSONObject2);
            interfaceC19901312n2.onEvent(jSONObject);
        }
    }

    public final void notifyLiveCastError(String str, String str2) throws JSONException {
        InterfaceC19901312n2 interfaceC19901312n2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("通知直播结束投屏, appId: ");
        sb.append(str);
        sb.append(" , errMsg: ");
        sb.append(str2);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        if (weakReference != null && (interfaceC19901312n2 = weakReference.get()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", "liveCastError");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
            jSONObject.put("param", jSONObject2);
            interfaceC19901312n2.onEvent(jSONObject);
        }
    }

    public final void notifyLiveCastStop(String str, JSONObject jSONObject) throws JSONException {
        InterfaceC19901312n2 interfaceC19901312n2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("通知直播结束投屏, appId: ");
        sb.append(str);
        sb.append(" , extraParam: ");
        sb.append(jSONObject);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        if (weakReference != null && (interfaceC19901312n2 = weakReference.get()) != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("event", "liveCastStop");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("extraParam", jSONObject);
            jSONObject2.put("param", jSONObject3);
            interfaceC19901312n2.onEvent(jSONObject2);
        }
    }

    public final void notifyMiniAppHide(String str, Bundle bundle) throws JSONException {
        InterfaceC19901312n2 interfaceC19901312n2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("收到小程序页面隐藏消息, appId: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        if (weakReference != null && (interfaceC19901312n2 = weakReference.get()) != null) {
            JSONObject jSONObject = new JSONObject();
            C1095390eVC.LIZ();
            jSONObject.put("event", "miniAppHide");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("exit_reason", bundle.getString("exit_reason"));
            jSONObject.put("param", jSONObject2);
            interfaceC19901312n2.onEvent(jSONObject);
        }
    }

    public final void onMiniAppExit(String str, String str2) throws JSONException {
        InterfaceC19901312n2 interfaceC19901312n2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("通知直播开始投屏, appId: ");
        sb.append(str);
        sb.append(" , exitReason: ");
        sb.append(str2);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        if (weakReference != null && (interfaceC19901312n2 = weakReference.get()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", "miniAppExit");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("exitReason", str2);
            jSONObject.put("param", jSONObject2);
            interfaceC19901312n2.onEvent(jSONObject);
        }
    }

    public final void updateScreenPage(String str, String str2) throws JSONException {
        InterfaceC19901312n2 interfaceC19901312n2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("更新主播投屏页面信息, appId: ");
        sb.append(str);
        sb.append(" , page: ");
        sb.append(str2);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        if (weakReference != null && (interfaceC19901312n2 = weakReference.get()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", "updateScreenPage");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("page", str2);
            jSONObject.put("param", jSONObject2);
            interfaceC19901312n2.onEvent(jSONObject);
        }
    }

    public final void openReportPage(String str, String str2, String str3) throws JSONException {
        InterfaceC19901312n2 interfaceC19901312n2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("收到打开举报页面消息, appId: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        if (weakReference != null && (interfaceC19901312n2 = weakReference.get()) != null) {
            JSONObject jSONObject = new JSONObject();
            C1095390eVC.LIZ();
            jSONObject.put("event", "openReportPage");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str2);
            jSONObject2.put("query", str3);
            jSONObject.put("param", jSONObject2);
            interfaceC19901312n2.onEvent(jSONObject);
        }
    }

    public final void mountToLive(String str, String str2, C1470270oFq c1470270oFq, Function2<? super Boolean, ? super PageStatus, Unit> function2) {
        InterfaceC19901312n2 interfaceC19901312n2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("收到小程序挂载消息, appId: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        InterfaceC19901312n2 interfaceC19901312n22 = null;
        if (weakReference != null) {
            interfaceC19901312n2 = weakReference.get();
        } else {
            interfaceC19901312n2 = null;
        }
        if (interfaceC19901312n2 instanceof InterfaceC19901112n0) {
            interfaceC19901312n22 = interfaceC19901312n2;
        }
        InterfaceC19901112n0 interfaceC19901112n0 = (InterfaceC19901112n0) interfaceC19901312n22;
        if (interfaceC19901112n0 != null) {
            interfaceC19901112n0.LIZJ();
        }
    }

    public final void notifyLiveCastStart(String str, int i, int i2, JSONObject jSONObject) throws JSONException {
        InterfaceC19901312n2 interfaceC19901312n2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("通知直播开始投屏, appId: ");
        sb.append(str);
        sb.append(" , castWidth: ");
        sb.append(i);
        sb.append(" ,caseHeight:");
        sb.append(i2);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        if (weakReference != null && (interfaceC19901312n2 = weakReference.get()) != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("event", "liveCastStart");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("castWidth", i);
            jSONObject3.put("caseHeight", i2);
            jSONObject3.put("extraParam", jSONObject);
            jSONObject2.put("param", jSONObject3);
            interfaceC19901312n2.onEvent(jSONObject2);
        }
    }

    public final void showOrHideCard(String str, String str2, Boolean bool, Function2<? super Boolean, ? super PageStatus, Unit> function2) {
        InterfaceC19901312n2 interfaceC19901312n2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("收到小程序切换展示消息, appId: ");
        sb.append(str);
        sb.append(' ');
        sb.append(str2);
        sb.append(' ');
        sb.append(bool);
        StringBuilderCache.release(sb);
        C1095390eVC.LIZ();
        if (bool != null) {
            bool.booleanValue();
        } else {
            int i = C19901212n1.LIZ[getCurPageConfig(str, str2).getPageStatus().ordinal()];
            if (i != 1 && i != 2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("收到小程序切换展示消息, 还没调用mountToLive去挂载 appId: ");
                sb2.append(str);
                sb2.append(" page: ");
                sb2.append(str2);
                sb2.append(" show: ");
                sb2.append(bool);
                StringBuilderCache.release(sb2);
                C1095390eVC.LIZ();
                return;
            }
        }
        WeakReference<InterfaceC19901312n2> weakReference = listenerMap.get(str);
        InterfaceC19901312n2 interfaceC19901312n22 = null;
        if (weakReference != null) {
            interfaceC19901312n2 = weakReference.get();
        } else {
            interfaceC19901312n2 = null;
        }
        if (interfaceC19901312n2 instanceof InterfaceC19901112n0) {
            interfaceC19901312n22 = interfaceC19901312n2;
        }
        InterfaceC19901112n0 interfaceC19901112n0 = (InterfaceC19901112n0) interfaceC19901312n22;
        if (interfaceC19901112n0 != null) {
            interfaceC19901112n0.LJ();
        }
    }
}

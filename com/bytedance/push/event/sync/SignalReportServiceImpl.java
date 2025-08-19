package com.bytedance.push.event.sync;

import X.AbstractC450020He1;
import X.C0HW1;
import X.C0HZA;
import X.C0HZB;
import X.C440770HAa;
import X.C441060HBd;
import X.C448350HbK;
import X.C449950Hdu;
import X.C450010He0;
import X.C450060He5;
import X.C450090He8;
import X.C450120HeB;
import X.C450160HeF;
import X.C450180HeH;
import X.C450190HeI;
import X.InterfaceC449980Hdx;
import X.InterfaceC449990Hdy;
import X.InterfaceC450070He6;
import X.InterfaceC450110HeA;
import X.InterfaceC450140HeD;
import android.content.ContentResolver;
import android.content.Intent;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.push.settings.ISettingsUpdateListener;
import com.bytedance.common.model.ClientDisplayFeature;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.support.impl.PushNetworkClient;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SignalReportServiceImpl implements InterfaceC450070He6, ISettingsUpdateListener {
    public ConcurrentHashMap<String, WeakReference<InterfaceC449990Hdy>> mBusinessExtraInfoProviderMap;
    public WeakReference<InterfaceC450140HeD> mIUserExitsValidityCheckerWeakReference;
    public volatile InterfaceC449980Hdx mSignalReporter;
    public final String TAG = "SignalReportServiceImpl";
    public final AtomicBoolean mStarted = new AtomicBoolean(false);
    public final Set<String> runningReporter = new HashSet();
    public Map<String, AbstractC450020He1> mStringISignalReporterMap = new HashMap();
    public Set<InterfaceC450110HeA> mINotificationDeleteListenerSet = new HashSet();

    @Override // X.InterfaceC450070He6
    public ConcurrentHashMap<String, WeakReference<InterfaceC449990Hdy>> getBusinessExtraInfoProviderMap() {
        return this.mBusinessExtraInfoProviderMap;
    }

    @Override // X.InterfaceC450070He6
    public InterfaceC450140HeD getIUserExitsValidityChecker() {
        WeakReference<InterfaceC450140HeD> weakReference = this.mIUserExitsValidityCheckerWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.bytedance.android.service.manager.push.settings.ISettingsUpdateListener
    public void onSettingsUpdate() {
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0He4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this.a.runningReporter) {
                    if (this.a.runningReporter.isEmpty()) {
                        return;
                    }
                    C0HZB.LIZIZ().getClass();
                    C448350HbK c448350HbKLJJJJLL = C0HZB.LIZLLL().LJJJJLL();
                    HashSet hashSet = new HashSet(this.a.runningReporter);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[onSettingsChange]signalSyncSettingsModel:");
                    sb.append(C0HW1.LIZIZ(c448350HbKLJJJJLL));
                    sb.append(" needUnregisterReporter:");
                    sb.append(hashSet.size());
                    C0HZA.LIZIZ("SignalReportServiceImpl", StringBuilderCache.release(sb));
                    if (c448350HbKLJJJJLL != null) {
                        List<C450090He8> listLIZ = c448350HbKLJJJJLL.LIZ();
                        if (listLIZ != null) {
                            Object[] array = listLIZ.toArray();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[onSettingsChange]signalConfig size:");
                            sb2.append(array.length);
                            C0HZA.LIZIZ("SignalReportServiceImpl", StringBuilderCache.release(sb2));
                            for (Object obj : array) {
                                C450090He8 c450090He8 = (C450090He8) obj;
                                if (this.a.mStringISignalReporterMap.get(c450090He8.LIZ) != null) {
                                    hashSet.remove(c450090He8.LIZ);
                                } else {
                                    C0HZA.LJIIIZ("SignalReportServiceImpl", "[onSettingsChange]report signal failed because not available ISignalReporter");
                                }
                            }
                        } else {
                            C0HZA.LJIIIZ("SignalReportServiceImpl", "[onSettingsChange]signalReportSettings is null");
                        }
                    }
                    if (!hashSet.isEmpty()) {
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[onSettingsChange]unregister ");
                            sb3.append(str);
                            C0HZA.LIZIZ("SignalReportServiceImpl", StringBuilderCache.release(sb3));
                            AbstractC450020He1 abstractC450020He1 = this.a.mStringISignalReporterMap.get(str);
                            if (abstractC450020He1 != null) {
                                abstractC450020He1.LJJIII();
                                this.a.runningReporter.remove(str);
                            }
                        }
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC450070He6
    public InterfaceC449980Hdx getISignalReporter() {
        if (this.mSignalReporter == null) {
            synchronized (this) {
                if (this.mSignalReporter == null) {
                    this.mSignalReporter = new C449950Hdu();
                }
            }
        }
        return this.mSignalReporter;
    }

    @Override // X.InterfaceC450070He6
    public void onHwScreenConfigDisable() {
        synchronized (this.runningReporter) {
            AbstractC450020He1 abstractC450020He1 = this.mStringISignalReporterMap.get("hw_screen_status");
            if (abstractC450020He1 != null) {
                abstractC450020He1.LJJIII();
                if (this.runningReporter.contains(abstractC450020He1)) {
                    this.runningReporter.remove(abstractC450020He1);
                }
            }
        }
    }

    public SignalReportServiceImpl() {
        this.mStringISignalReporterMap.put("user_exits", new C450120HeB());
        this.mStringISignalReporterMap.put("ringtones_info", new AbstractC450020He1() { // from class: X.0He2
            @Override // X.AbstractC450020He1
            public final String LJJ() {
                return "ringtones_info";
            }

            @Override // X.AbstractC450020He1
            public final void LJJII(String str, C450090He8 c450090He8) {
                super.LJJII(str, c450090He8);
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "RingTonesInfoReporter_startSignalReport_handler");
                transmitHandler.post(new RunnableC448090Hau(this));
            }
        });
        this.mStringISignalReporterMap.put("pull_down_notification_bar", new C450010He0());
        this.mStringISignalReporterMap.put("clear_notification", new C450060He5());
        this.mStringISignalReporterMap.put("app_position", new C450160HeF());
        this.mStringISignalReporterMap.put("hw_screen_status", new C450180HeH());
        this.mStringISignalReporterMap.put("headset_status", new C450190HeI());
        this.mStringISignalReporterMap.put("user_display_info", new AbstractC450020He1() { // from class: X.0He3
            @Override // X.AbstractC450020He1
            public final String LJJ() {
                return "user_display_info";
            }

            @Override // X.AbstractC450020He1
            public final void LJJII(String str, C450090He8 c450090He8) throws JSONException, Settings.SettingNotFoundException {
                int i;
                boolean z;
                float f;
                super.LJJII(str, c450090He8);
                ContentResolver contentResolver = C0HAY.LIZ.getContentResolver();
                ClientDisplayFeature clientDisplayFeature = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mClientDisplayFeature;
                if (clientDisplayFeature != null) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        i = Settings.System.getInt(contentResolver, "screen_brightness");
                    } catch (Settings.SettingNotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pus.ev.sy.ada.ClientDisplayFeatureReporter", "gscrbri", "android/provider/Settings$SettingNotFoundException", ProfileManager.VERSION);
                        C0HZA.LJ("UserDisplayInfoReporter", "getScreenBrightness: " + e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        i = -1;
                    }
                    add(jSONObject2, "brightness", i);
                    try {
                        z = true;
                    } catch (Settings.SettingNotFoundException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.pus.ev.sy.ada.ClientDisplayFeatureReporter", "isAutoBrightnessEnabled", "android/provider/Settings$SettingNotFoundException", ProfileManager.VERSION);
                        C0HZA.LJ("UserDisplayInfoReporter", "isAutoBrightnessEnabled: " + e2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    if (Settings.System.getInt(contentResolver, "screen_brightness_mode") != 1) {
                        z = false;
                    }
                    add(jSONObject2, "auto_brightness_enabled", z);
                    try {
                        f = Settings.System.getFloat(contentResolver, "font_scale");
                    } catch (Settings.SettingNotFoundException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.pus.ev.sy.ada.ClientDisplayFeatureReporter", "getFontScale", "android/provider/Settings$SettingNotFoundException", ProfileManager.VERSION);
                        C0HZA.LJ("UserDisplayInfoReporter", "getFontScale: " + e3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        f = -1.0f;
                    }
                    add(jSONObject2, "font_scale", f);
                    add(jSONObject2, "dark_mode_enabled", C446330HVk.LIZLLL());
                    add(jSONObject3, "font_scale", clientDisplayFeature.getFontScale());
                    add(jSONObject3, "font_follow_system_enabled", clientDisplayFeature.isFontFollowSystem().booleanValue());
                    add(jSONObject3, "font_large_mode_enabled", clientDisplayFeature.isLargeMode().booleanValue());
                    add(jSONObject3, "dark_mode_enabled", clientDisplayFeature.isDarkMode().booleanValue());
                    add(jSONObject, "system_display_setting", jSONObject2);
                    add(jSONObject, "app_display_setting", jSONObject3);
                    add(jSONObject, "extra_string", clientDisplayFeature.getExtraParams());
                    C0HZA.LIZIZ("UserDisplayInfoReporter", String.valueOf(jSONObject));
                    ((C449950Hdu) C0HZ3.LJIJJLI.LJIILL().getISignalReporter()).LJJ(this.a, "user_display_info", this.b, jSONObject);
                }
            }
        });
        this.mBusinessExtraInfoProviderMap = new ConcurrentHashMap<>();
    }

    @Override // X.InterfaceC450070He6
    public void registerNotificationDeleteListener(InterfaceC450110HeA interfaceC450110HeA) {
        this.mINotificationDeleteListenerSet.add(interfaceC450110HeA);
    }

    @Override // X.InterfaceC452170HhU
    public void setUserExitsSignalInfoProvider(InterfaceC450140HeD interfaceC450140HeD) {
        C0HZA.LIZIZ("SignalReportServiceImpl", "[setUserExitsSignalValidityChecker]");
        this.mIUserExitsValidityCheckerWeakReference = new WeakReference<>(interfaceC450140HeD);
    }

    @Override // X.InterfaceC450070He6
    public void onNotificationDelete(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onNotificationDelete]:");
        sb.append(j);
        C0HZA.LIZIZ("SignalReportServiceImpl", StringBuilderCache.release(sb));
        for (Object obj : this.mINotificationDeleteListenerSet.toArray()) {
            ((InterfaceC450110HeA) obj).onNotificationDelete(j);
        }
    }

    @Override // X.InterfaceC450070He6
    public void triggerSignalReport(final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[triggerSignalReport]triggerScene:");
        sb.append(str);
        C0HZA.LIZIZ("SignalReportServiceImpl", StringBuilderCache.release(sb));
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0He7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (TextUtils.equals(str, "app_launch")) {
                    if (ToolUtils.LJJIFFI(C0HAY.LIZ)) {
                        this.b.startSignalReportInternal(str);
                        return;
                    } else {
                        C0HZA.LJIIIZ("SignalReportServiceImpl", "[triggerSignalReport]invalid process for SIGNAL_SCENE_APP_LAUNCH,do nothing");
                        return;
                    }
                }
                if (TextUtils.equals(str, "depths")) {
                    if (ToolUtils.LJJIIZ(C0HAY.LIZ)) {
                        this.b.startSignalReportInternal(str);
                        return;
                    } else {
                        C0HZA.LJIIIZ("SignalReportServiceImpl", "[triggerSignalReport]invalid process for SIGNAL_SCENE_DEPTHS,do nothing");
                        return;
                    }
                }
                C0HZA.LJIIIZ("SignalReportServiceImpl", "[triggerSignalReport]invalid triggerScene,do nothing");
            }
        });
    }

    @Override // X.InterfaceC450070He6
    public void onReceiveSignal(Intent intent) {
        if (intent == null) {
            return;
        }
        if (!TextUtils.equals(intent.getAction(), "android.intent.action.HEADSET_PLUG") && !TextUtils.equals(intent.getAction(), "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
            String stringExtra = intent.getStringExtra("signal_name");
            if (TextUtils.isEmpty(stringExtra)) {
                C0HZA.LIZIZ("SignalReceiver", "do nothing because cur signalName is empty");
                return;
            }
            AbstractC450020He1 abstractC450020He1 = this.mStringISignalReporterMap.get(stringExtra);
            if (abstractC450020He1 == null) {
                return;
            }
            abstractC450020He1.LJJI(intent);
            return;
        }
        AbstractC450020He1 abstractC450020He12 = this.mStringISignalReporterMap.get("headset_status");
        if (abstractC450020He12 != null) {
            abstractC450020He12.LJJI(intent);
        }
    }

    public void startSignalReportInternal(String str) {
        if (!this.mStarted.compareAndSet(false, true)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[startSignalReportInternal]triggerScene:");
        sb.append(str);
        C0HZA.LIZIZ("SignalReportServiceImpl", StringBuilderCache.release(sb));
        HashSet hashSet = new HashSet(this.mStringISignalReporterMap.keySet());
        C0HZB.LIZIZ().getClass();
        C448350HbK c448350HbKLJJJJLL = C0HZB.LIZLLL().LJJJJLL();
        if (c448350HbKLJJJJLL != null) {
            List<C450090He8> listLIZ = c448350HbKLJJJJLL.LIZ();
            if (listLIZ != null) {
                Object[] array = listLIZ.toArray();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[startSignalReportInternal]signalConfig size:");
                sb2.append(array.length);
                C0HZA.LIZIZ("SignalReportServiceImpl", StringBuilderCache.release(sb2));
                synchronized (this.runningReporter) {
                    for (Object obj : array) {
                        C450090He8 c450090He8 = (C450090He8) obj;
                        AbstractC450020He1 abstractC450020He1 = this.mStringISignalReporterMap.get(c450090He8.LIZ);
                        if (abstractC450020He1 != null) {
                            hashSet.remove(c450090He8.LIZ);
                            if (c450090He8.LIZLLL.contains(str)) {
                                abstractC450020He1.LJJII(str, c450090He8);
                                this.runningReporter.add(c450090He8.LIZ);
                            }
                        } else {
                            C0HZA.LJIIIZ("SignalReportServiceImpl", "[startSignalReportInternal]report signal failed because not available ISignalReporter");
                        }
                    }
                }
            } else {
                C0HZA.LJIIIZ("SignalReportServiceImpl", "[startSignalReportInternal]signalReportSettings is null");
            }
        } else {
            C0HZA.LJIIIZ("SignalReportServiceImpl", "[startSignalReportInternal]signalSyncSettingsModel is null");
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            AbstractC450020He1 abstractC450020He12 = this.mStringISignalReporterMap.get(it.next());
            if (abstractC450020He12 != null) {
                abstractC450020He12.LJJIII();
            }
        }
        if (!this.runningReporter.isEmpty()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[startSignalReportInternal]register settings change listener because runningReporter is not empty,cur signalSyncSettingsModel:");
            sb3.append(C0HW1.LIZIZ(c448350HbKLJJJJLL));
            C0HZA.LIZIZ("SignalReportServiceImpl", StringBuilderCache.release(sb3));
            C0HZB.LIZIZ().LJFF(this);
        }
    }

    @Override // X.InterfaceC450070He6
    public boolean syncEventToPushServer(List<String> list, Map<String, String> map) {
        return syncEventToPushServerInternal(list, map);
    }

    @Override // X.InterfaceC452170HhU
    public void setBusinessExtraInfoProvider(String str, InterfaceC449990Hdy interfaceC449990Hdy) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setBusinessExtraInfoProvider]businessName:");
        sb.append(str);
        C0HZA.LIZIZ("SignalReportServiceImpl", StringBuilderCache.release(sb));
        this.mBusinessExtraInfoProviderMap.put(str, new WeakReference<>(interfaceC449990Hdy));
    }

    private boolean syncEventToPushServerInternal(List<String> list, Map<String, String> map) {
        int responseCode;
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            C0HZA.LJ("SignalReportServiceImpl", "[syncEventToPushServerInternal]don't invoke cur method in main thread! ");
            return false;
        }
        if (list != null && !list.isEmpty()) {
            Map<String, String> httpCommonParams = PushCommonSupport.getInstance().getPushCommonParamService().getHttpCommonParams();
            String strLIZ = C441060HBd.LIZ("/cloudpush/event_sync/");
            NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
            reqContext.addCommonParams = false;
            String strLIZJ = ToolUtils.LIZJ(strLIZ, httpCommonParams);
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Pair("event", jSONArray.toString()));
                if (map != null && !map.isEmpty()) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        arrayList.add(new Pair(entry.getKey(), entry.getValue()));
                    }
                }
                String strPost = PushNetworkClient.getDefault().post(strLIZJ, arrayList, ToolUtils.LIZ(null), reqContext);
                if (TextUtils.isEmpty(strPost)) {
                    C0HZA.LJ("SignalReportServiceImpl", "[syncEventToPushServerInternal]request failed because server return empty");
                    return false;
                }
                if (!TextUtils.equals("success", new JSONObject(strPost).optString("message"))) {
                    C0HZA.LJ("SignalReportServiceImpl", "[syncEventToPushServerInternal]request failed because server response is not success");
                    return false;
                }
                C0HZA.LIZIZ("SignalReportServiceImpl", "[syncEventToPushServerInternal]request success");
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.ev.sy.SignalReportServiceImpl", "syncEventToPushServerInternal", "java/lang/Throwable", ProfileManager.VERSION);
                if (th instanceof CommonHttpException) {
                    responseCode = th.getResponseCode();
                } else {
                    responseCode = -100;
                }
                C0HZA.LJ("SignalReportServiceImpl", String.format("[syncEventToPushServerInternal]request failed,errorCode: %s errorMsg: %s", Integer.valueOf(responseCode), th.getMessage()));
                return false;
            }
        }
        C0HZA.LJ("SignalReportServiceImpl", "[syncEventToPushServerInternal]events is empty,not request! ");
        return false;
    }
}

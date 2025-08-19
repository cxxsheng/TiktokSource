package com.ss.android.ugc.aweme.setting;

import X.C0IJF;
import X.C1008460cEz;
import X.C1285280jRT;
import X.C1285320jRX;
import X.C2201991Azy;
import X.C2248531Csq;
import X.C446150HUs;
import X.C453690Hjw;
import X.C461700Hwr;
import X.C681402eX;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.abmock.ConfigSyncRequestManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lego.utils.LazyInitUtils;
import com.ss.android.ugc.aweme.legoImp.configservice.ApplicationSettingsListenerProviderImpl;
import com.ss.android.ugc.aweme.profile.model.UrlModelWrap;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.api.SettingApi;
import com.ss.android.ugc.aweme.setting.model.AwemeSettings;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes49.dex */
public abstract class SettingManager implements WeakHandler.IHandler, ISettingManager {
    public static SettingManager sInstance = SettingBridgeService.getSettingManager();
    public AwemeSettings.GlobalTips globalTips;
    public WeakHandler mHandler;
    public List<SetSettingCallback> setSettingCallbackList;
    public SettingApi settingApi;
    public String settingsString = "{}";
    public final Object lock = new Object();
    public WeakReference<String> settingsRef = null;
    public C681402eX<JsonObject> delegator = null;
    public final AtomicInteger setSettingCallbackListLock = new AtomicInteger(0);

    /* loaded from: classes13.dex */
    public interface SetSettingCallback {
        void setServerSetting(AwemeSettings awemeSettings);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
    }

    public static SettingManager inst() {
        return sInstance;
    }

    public AwemeSettings.GlobalTips getGlobalTips() {
        return this.globalTips;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x08ba  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x099c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x09be A[Catch: all -> 0x09c3, TRY_LEAVE, TryCatch #4 {all -> 0x09c3, blocks: (B:160:0x09ae, B:162:0x09be), top: B:198:0x09ae }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x09c9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x09dd  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0a3c A[Catch: all -> 0x0a41, TRY_LEAVE, TryCatch #1 {all -> 0x0a41, blocks: (B:182:0x0a2e, B:184:0x0a3c), top: B:192:0x0a2e }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0a47  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0892 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0179 A[Catch: all -> 0x0191, TRY_LEAVE, TryCatch #10 {all -> 0x0191, blocks: (B:38:0x016b, B:40:0x0179), top: B:210:0x016b }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x053c  */
    @Override // com.ss.android.ugc.aweme.setting.ISettingManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setServerSetting(final com.ss.android.ugc.aweme.setting.model.AwemeSettings r16) {
        /*
            Method dump skipped, instructions count: 2662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.SettingManager.setServerSetting(com.ss.android.ugc.aweme.setting.model.AwemeSettings):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getSetSettingCallbackList$0() {
        if (ApplicationSettingsListenerProviderImpl.LIZLLL() != null && ApplicationSettingsListenerProviderImpl.LIZLLL().LIZIZ() != null) {
            this.setSettingCallbackList.add(ApplicationSettingsListenerProviderImpl.LIZLLL().LIZIZ());
        }
    }

    public List<SetSettingCallback> getSetSettingCallbackList() {
        if (this.setSettingCallbackListLock.get() < 2) {
            LazyInitUtils.initValueSafe(this.setSettingCallbackListLock, new Runnable() { // from class: X.1IMU
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$getSetSettingCallbackList$0();
                }
            });
        }
        return this.setSettingCallbackList;
    }

    public SettingManager() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "SettingManager_<init>_mHandler");
        this.mHandler = weakHandler;
        this.settingApi = (SettingApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(SettingApi.class);
        this.setSettingCallbackList = new ArrayList();
    }

    public String getSettingsString() {
        boolean z;
        if (TextUtils.isEmpty(this.settingsString) && this.delegator != null) {
            if ((C461700Hwr.LIZIZ & 2) > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                synchronized (this.lock) {
                    WeakReference<String> weakReference = this.settingsRef;
                    if (weakReference != null) {
                        String str = weakReference.get();
                        if (TextUtils.isEmpty(str)) {
                            return str;
                        }
                    }
                    String strLIZIZ = this.delegator.LIZIZ();
                    if (TextUtils.isEmpty(strLIZIZ)) {
                        this.settingsRef = new WeakReference<>(strLIZIZ);
                        return strLIZIZ;
                    }
                }
            }
        }
        return this.settingsString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$setServerSetting$4(AwemeSettings awemeSettings) {
        saveProfileCoverUrl(awemeSettings);
        return null;
    }

    public void addListener(SetSettingCallback setSettingCallback) {
        getSetSettingCallbackList().add(setSettingCallback);
    }

    public void setResponse(Object obj) {
        setResponse(obj, true);
    }

    public void setSettingsString(JsonObject jsonObject) {
        setSettingsString(jsonObject, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$syncSetting$1(JsonElement jsonElement) {
        if (jsonElement != null && (jsonElement instanceof JsonObject)) {
            setSettingsString((JsonObject) jsonElement);
        }
        ConfigSyncRequestManager configSyncRequestManager = ConfigSyncRequestManager.INSTANCE;
        configSyncRequestManager.markAppStart(0L);
        configSyncRequestManager.markSyncConfigFinish(0L);
        return null;
    }

    public void removeListener(SetSettingCallback setSettingCallback) {
        if (getSetSettingCallbackList().contains(setSettingCallback)) {
            getSetSettingCallbackList().remove(setSettingCallback);
        }
    }

    public void syncSetting(final Context context) {
        C1285320jRX c1285320jRX = new C1285320jRX();
        c1285320jRX.LIZ = "settings_v3_fallback_to_v1";
        ApmAgent.monitorEvent(new C1285280jRT(c1285320jRX));
        if (C2248531Csq.LIZ == null) {
            synchronized (C2248531Csq.class) {
                if (C2248531Csq.LIZ == null) {
                    C2248531Csq.LIZ = new C2248531Csq();
                }
            }
        }
        C2248531Csq.LIZ.getClass();
        C2248531Csq.LIZ();
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: X.1IMT
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$syncSetting$2(context);
            }
        }, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$syncSetting$2(Context context) throws ExecutionException, InterruptedException {
        int iLIZIZ;
        try {
            String strLJI = C0IJF.LJIIL().LJI(AppContextManager.INSTANCE.getApplicationContext(), "last_setting_version", "");
            if (context != null) {
                iLIZIZ = C453690Hjw.LIZIZ(context);
            } else {
                iLIZIZ = 0;
            }
            final JsonElement jsonElement = this.settingApi.queryRawSetting(C446150HUs.LIZ(), iLIZIZ, strLJI).get();
            Task.callInBackground(new Callable() { // from class: X.1IMQ
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.lambda$syncSetting$1(jsonElement);
                }
            });
            return jsonElement;
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.set13", "lam60set21", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    private void saveProfileCoverUrl(AwemeSettings awemeSettings) {
        List listAsList;
        UrlModel[] urlModelArr;
        awemeSettings.getClass();
        List listAsList2 = null;
        try {
            urlModelArr = (UrlModel[]) SettingsManager.getInstance().getValue("default_cover_urls", UrlModel[].class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.mo.awe2", "gdefcovurl", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (urlModelArr != null) {
            listAsList = Arrays.asList(urlModelArr);
        } else {
            listAsList = null;
        }
        int i = 0;
        if (!CollectionUtils.isEmpty(listAsList)) {
            HashSet hashSet = new HashSet();
            try {
                Iterator it = listAsList.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    hashSet.add(new UrlModelWrap(i2, (UrlModel) it.next()).toJsonString());
                    i2++;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.set13", "saprocovur", "java/lang/Exception", ProfileManager.VERSION);
            }
            C2201991Azy.LIZLLL("profile").LJ().putStringSet("default_profile_cover_url", hashSet).apply();
        }
        try {
            UrlModel[] urlModelArr2 = (UrlModel[]) SettingsManager.getInstance().getValue("white_cover_urls", UrlModel[].class);
            if (urlModelArr2 != null) {
                listAsList2 = Arrays.asList(urlModelArr2);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.mo.awe2", "gwhicovurl", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!CollectionUtils.isEmpty(listAsList2)) {
            HashSet hashSet2 = new HashSet();
            try {
                Iterator it2 = listAsList2.iterator();
                while (it2.hasNext()) {
                    hashSet2.add(new UrlModelWrap(i, (UrlModel) it2.next()).toJsonString());
                    i++;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.set13", "saprocovur", "java/lang/Exception", ProfileManager.VERSION);
            }
            C2201991Azy.LIZLLL("profile").LJ().putStringSet("default_profile_cover_url_white", hashSet2).apply();
        }
    }

    public void setResponse(final Object obj, final boolean z) {
        Task.callInBackground(new Callable() { // from class: X.1IMS
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$setResponse$3(obj, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$setResponse$3(Object obj, boolean z) {
        if (obj != null) {
            if (obj instanceof JsonObject) {
                setSettingsString((JsonObject) obj, z);
                return null;
            }
            if (!(obj instanceof C681402eX)) {
                return null;
            }
            setSettingsStringV2((C681402eX) obj, z);
            return null;
        }
        return null;
    }

    public void setSettingsString(JsonObject jsonObject, boolean z) {
        this.delegator = null;
        this.settingsString = jsonObject.toString();
        if (z) {
            SettingsManager.getInstance().saveSettingsValue(jsonObject);
        } else {
            SettingsManager.getInstance().clearCache();
            SettingsManager.getInstance().notifyCallback();
        }
    }

    public void setSettingsStringV2(C681402eX<JsonObject> c681402eX, boolean z) {
        if ((C461700Hwr.LIZIZ & 2) > 0) {
            this.settingsString = null;
            this.delegator = c681402eX;
        } else {
            this.settingsString = c681402eX.LIZIZ();
        }
        if (z) {
            SettingsManager.getInstance().saveSettingsValue(c681402eX.LIZ());
        } else {
            SettingsManager.getInstance().clearCache();
            SettingsManager.getInstance().notifyCallback();
        }
    }
}

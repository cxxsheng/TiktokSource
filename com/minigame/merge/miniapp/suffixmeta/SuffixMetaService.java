package com.minigame.merge.miniapp.suffixmeta;

import X.C0J1E;
import X.C0J1F;
import X.C0J1I;
import X.C0J1N;
import X.C0J1Q;
import X.C0J1R;
import X.C0J1S;
import X.C0JRY;
import X.C479630Ikg;
import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.IJoinCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.minigame.merge.miniapp.suffixmeta.SuffixMetaService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SuffixMetaService extends SuffixMetaServiceInterface {
    public volatile C0J1Q a;
    public final Object b;
    public volatile CopyOnWriteArrayList<C0J1S> mObservers;

    @Override // com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface
    public SuffixMetaEntity get() {
        return get(false);
    }

    public C0J1Q getStatus() {
        C0J1Q c0j1q;
        synchronized (this.b) {
            c0j1q = this.a;
        }
        return c0j1q;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        if (this.mObservers != null && !this.mObservers.isEmpty()) {
            this.mObservers.clear();
        }
    }

    @Override // com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface
    public void requestSuffixMeta() {
        final String appId = getAppContext().getAppInfo().getAppId();
        if (TextUtils.isEmpty(appId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request suffixMeta params error,appId:");
            sb.append(appId);
            BdpLogger.e("SuffixMetaService", StringBuilderCache.release(sb));
            return;
        }
        if (getAppContext().getAppInfo().isPlayableGame()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("is playable game, no request suffixMeta, appId: ");
            sb2.append(appId);
            BdpLogger.i("SuffixMetaService", StringBuilderCache.release(sb2));
            return;
        }
        Chain<Object> chainCreate = Chain.create();
        chainCreate.postOnIO();
        chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, Object>() { // from class: X.0J1L
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                C0J1R c0j1rFetchLocalCache = this.LIZIZ.fetchLocalCache(appId);
                if (c0j1rFetchLocalCache != null) {
                    this.LIZIZ.setStatus(c0j1rFetchLocalCache.LIZIZ, 1, "");
                    SuffixMetaService suffixMetaService = this.LIZIZ;
                    suffixMetaService.callbackSuccess(suffixMetaService.getStatus().LIZJ);
                    return null;
                }
                return null;
            }
        }).join((IJoinCall<N, N>) new IJoinCall() { // from class: X.0J1G
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public final Chain call(Object obj, Flow flow) {
                SuffixMetaService suffixMetaService = this.LIZ;
                suffixMetaService.getClass();
                return new C479630Ikg(suffixMetaService.getAppContext()).requestSuffixMeta().map(new C0J1F());
            }
        }).map(new ICnCall<C0J1R, Object>() { // from class: X.0J1H
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(C0J1R c0j1r, Flow flow) throws JSONException {
                C0J1R c0j1r2 = c0j1r;
                SuffixMetaEntity suffixMetaEntity = c0j1r2.LIZIZ;
                if (suffixMetaEntity != null) {
                    this.LIZIZ.setStatus(suffixMetaEntity, 1, "");
                    SuffixMetaService suffixMetaService = this.LIZIZ;
                    suffixMetaService.callbackSuccess(suffixMetaService.getStatus().LIZJ);
                    C0J1I.LIZIZ(this.LIZIZ.getAppContext(), HostAppInfoUtil.getHostApplication(), appId, c0j1r2.LIZ);
                } else {
                    if (this.LIZIZ.getStatus().LIZ != 1) {
                        this.LIZIZ.setStatus(null, 2, c0j1r2.LIZJ);
                        SuffixMetaService suffixMetaService2 = this.LIZIZ;
                        suffixMetaService2.callbackError(suffixMetaService2.getStatus().LIZIZ);
                    }
                    C0J1K.LIZIZ(this.LIZIZ.getAppContext(), c0j1r2.LIZJ);
                }
                Application hostApplication = HostAppInfoUtil.getHostApplication();
                String appId2 = this.LIZIZ.getAppContext().getAppInfo().getAppId();
                try {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("mgl_block_page");
                    sb3.append(appId2);
                    SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(hostApplication, StringBuilderCache.release(sb3));
                    if (sharedPreferencesLIZIZ != null) {
                        sharedPreferencesLIZIZ.edit().clear().apply();
                        return null;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.mi.me.m.suf.suf1", "remolvefi", "java/lang/Throwable", ProfileManager.VERSION);
                    AppBrandLogger.e("SuffixMetaStorage", th);
                }
                return null;
            }
        }).start(null);
    }

    @Override // com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface
    public void unsubscribe(C0J1S c0j1s) {
        this.mObservers.remove(c0j1s);
    }

    public void callbackError(String str) {
        BdpPool.execute(BdpTask.TaskType.IO, new C0J1N(this, null, str));
    }

    public void callbackSuccess(SuffixMetaEntity suffixMetaEntity) {
        BdpPool.execute(BdpTask.TaskType.IO, new C0J1N(this, suffixMetaEntity, ""));
    }

    @Override // com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface
    public SuffixMetaEntity get(boolean z) {
        SuffixMetaEntity orNull = getOrNull(z);
        if (orNull == null) {
            return new SuffixMetaEntity();
        }
        return orNull;
    }

    public SuffixMetaService(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mObservers = new CopyOnWriteArrayList<>();
        this.a = new C0J1Q();
        this.b = new Object();
    }

    @Override // com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface
    public SuffixMetaEntity getOrNull(boolean z) {
        C0J1R c0j1rFetchLocalCache;
        SuffixMetaEntity suffixMetaEntity = getStatus().LIZJ;
        if (suffixMetaEntity == null && z && (c0j1rFetchLocalCache = fetchLocalCache(getAppContext().getAppInfo().getAppId())) != null) {
            return c0j1rFetchLocalCache.LIZIZ;
        }
        return suffixMetaEntity;
    }

    @Override // com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface
    public void subscribe(C0J1S c0j1s) {
        synchronized (this.b) {
            C0J1Q status = getStatus();
            if (status.LIZ == 2) {
                c0j1s.onError(status.LIZIZ);
            }
            SuffixMetaEntity suffixMetaEntity = status.LIZJ;
            if (suffixMetaEntity != null) {
                c0j1s.onSuccess(suffixMetaEntity);
            }
            this.mObservers.add(c0j1s);
        }
    }

    public C0J1R fetchLocalCache(String str) {
        String string;
        SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(HostAppInfoUtil.getHostApplication(), "minigame_suffix_meta");
        if (sharedPreferencesLIZIZ == null) {
            string = "";
        } else {
            try {
                string = sharedPreferencesLIZIZ.getString(str, "");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.suf.suf1", "glocca", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("SuffixMetaStorage", e);
            }
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            SuffixMetaEntity suffixMetaEntityLIZIZ = C0J1E.LIZIZ(new JSONObject(string));
            if (suffixMetaEntityLIZIZ != null) {
                suffixMetaEntityLIZIZ.a = true;
                return new C0J1R(suffixMetaEntityLIZIZ, "");
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.suf.suf3", "pa", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("SuffixMetaParser", e2);
        }
        return null;
    }

    @Override // com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface
    public void getRemoteImmediately(final C0J1S c0j1s) {
        if (c0j1s == null) {
            return;
        }
        final String appId = getAppContext().getAppInfo().getAppId();
        if (TextUtils.isEmpty(appId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request suffixMeta params error,appId:");
            sb.append(getAppContext().getAppInfo().getAppId());
            String strRelease = StringBuilderCache.release(sb);
            BdpLogger.e("SuffixMetaService", strRelease);
            c0j1s.onError(strRelease);
            return;
        }
        new C479630Ikg(getAppContext()).requestSuffixMeta().map(new C0J1F()).map((ICnCall<N, N>) new ICnCall<C0J1R, Object>() { // from class: X.0J1J
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(C0J1R c0j1r, Flow flow) {
                C0J1R c0j1r2 = c0j1r;
                try {
                    SuffixMetaEntity suffixMetaEntity = c0j1r2.LIZIZ;
                    if (suffixMetaEntity != null) {
                        this.LIZJ.setStatus(suffixMetaEntity, 1, "");
                        c0j1s.onSuccess(c0j1r2.LIZIZ);
                        C0J1I.LIZIZ(this.LIZJ.getAppContext(), HostAppInfoUtil.getHostApplication(), appId, c0j1r2.LIZ);
                    } else {
                        c0j1s.onError(c0j1r2.LIZJ);
                        C0J1K.LIZIZ(this.LIZJ.getAppContext(), c0j1r2.LIZJ);
                    }
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.suf.SuffixMetaService$3", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("SuffixMetaService", e);
                    String stackTraceString = Log.getStackTraceString(e);
                    c0j1s.onError(stackTraceString);
                    C0J1K.LIZIZ(this.LIZJ.getAppContext(), stackTraceString);
                    return null;
                }
            }
        }).start(null);
    }

    @Override // com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface
    public void removeLocalCache(final SuffixMetaEntity.PROPERTY property, boolean z) throws JSONException {
        final Application applicationContext = getAppContext().getApplicationContext();
        final IAppInfo appInfo = getAppContext().getAppInfo();
        if (z) {
            C0J1I.LIZ(getAppContext(), applicationContext, appInfo.getAppId(), property.getName());
        } else {
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0J1M
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C0J1I.LIZ(this.d.getAppContext(), applicationContext, appInfo.getAppId(), property.name());
                }
            });
        }
    }

    public void setStatus(SuffixMetaEntity suffixMetaEntity, int i, String str) {
        synchronized (this.b) {
            this.a.LIZJ = suffixMetaEntity;
            this.a.LIZ = i;
            this.a.LIZIZ = str;
        }
    }
}

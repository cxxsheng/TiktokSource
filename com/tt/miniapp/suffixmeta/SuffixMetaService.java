package com.tt.miniapp.suffixmeta;

import X.C479600Ikd;
import X.C479620Ikf;
import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.IJoinCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.meta.impl.meta.BaseMetaRequester;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SuffixMetaService extends SuffixMetaServiceInterface {
    public volatile SuffixMetaResponse mCurrentSuffixMeta;
    public final Object mLock;
    public volatile JSONObject mMockSuffixMetaData;
    public volatile CopyOnWriteArrayList<SuffixMetaServiceInterface.SuffixMetaListener> mObservers;

    @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface
    public SuffixMetaEntity get() {
        return get(false);
    }

    public SuffixMetaResponse getCurrentSuffixMeta() {
        synchronized (this.mLock) {
            if (this.mMockSuffixMetaData != null) {
                return getMockSuffixMeta();
            }
            return this.mCurrentSuffixMeta;
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        if (this.mObservers != null && !this.mObservers.isEmpty()) {
            this.mObservers.clear();
        }
    }

    private SuffixMetaResponse getMockSuffixMeta() throws JSONException {
        SuffixMetaResponse suffixMetaResponse = new SuffixMetaResponse();
        try {
            JSONObject jSONObject = new JSONObject(this.mCurrentSuffixMeta.originData);
            Iterator<String> itKeys = this.mMockSuffixMetaData.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, this.mMockSuffixMetaData.opt(next));
            }
            suffixMetaResponse.originData = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            suffixMetaResponse.suffixMetaEntity = SuffixMetaParser.parse(jSONObject);
            suffixMetaResponse.status = 1;
            return suffixMetaResponse;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.suf.SuffixMetaService", "getMockSuffixMeta", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return suffixMetaResponse;
        }
    }

    public Chain<SuffixMetaResponse> fetchLatest() {
        C479620Ikf c479620Ikf = new C479620Ikf();
        if (getAppContext().getAppInfo().getSchemeInfo() != null && getAppContext().getAppInfo().getSchemeInfo().getSandboxMode()) {
            c479620Ikf.LIZ = "https://open-sandbox.douyin.com/api/apps/suffix_meta";
        }
        if (BaseMetaRequester.getMetaHostType(getAppContext().getApplicationContext()) == 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://ma.zijieapi.com".replace("https", "http"));
            sb.append(".boe-gateway.byted.org");
            c479620Ikf.LIZ = StringBuilderCache.release(sb);
        }
        return new SuffixMetaRequester(getAppContext()).requestSuffixMeta(c479620Ikf).map((ICnCall<NetResult<C479600Ikd>, N>) new ICnCall<NetResult<C479600Ikd>, SuffixMetaResponse>() { // from class: com.tt.miniapp.suffixmeta.SuffixMetaService.7
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public SuffixMetaResponse call(NetResult<C479600Ikd> netResult, Flow flow) {
                C479600Ikd c479600Ikd = netResult.data;
                if (c479600Ikd != null) {
                    SuffixMetaEntity suffixMetaEntity = SuffixMetaParser.parse(c479600Ikd.LIZ);
                    suffixMetaEntity.diskCache = false;
                    return new SuffixMetaResponse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(netResult.data.LIZ), suffixMetaEntity);
                }
                return new SuffixMetaResponse("", null, netResult.errInfo.msg);
            }
        });
    }

    @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface
    public void requestSuffixMeta() {
        final String appId = getAppContext().getAppInfo().getAppId();
        if (TextUtils.isEmpty(appId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request suffixMeta params error,appId:");
            sb.append(appId);
            BdpLogger.e("SuffixMetaService", StringBuilderCache.release(sb));
            return;
        }
        Chain<Object> chainCreate = Chain.create();
        chainCreate.runOnIO();
        chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, Object>() { // from class: com.tt.miniapp.suffixmeta.SuffixMetaService.3
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(Object obj, Flow flow) {
                SuffixMetaResponse suffixMetaResponseFetchLocalCache = SuffixMetaService.fetchLocalCache(appId);
                if (suffixMetaResponseFetchLocalCache != null) {
                    SuffixMetaService.this.setCurrentSuffixMeta(suffixMetaResponseFetchLocalCache.suffixMetaEntity, 1, "", suffixMetaResponseFetchLocalCache.originData);
                    SuffixMetaService suffixMetaService = SuffixMetaService.this;
                    suffixMetaService.callbackSuccess(suffixMetaService.getCurrentSuffixMeta().suffixMetaEntity);
                    return null;
                }
                return null;
            }
        }).join((IJoinCall<N, N>) new IJoinCall<Object, SuffixMetaResponse>() { // from class: com.tt.miniapp.suffixmeta.SuffixMetaService.2
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public Chain<SuffixMetaResponse> call(Object obj, Flow flow) {
                return SuffixMetaService.this.fetchLatest();
            }
        }).map(new ICnCall<SuffixMetaResponse, Object>() { // from class: com.tt.miniapp.suffixmeta.SuffixMetaService.1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(SuffixMetaResponse suffixMetaResponse, Flow flow) throws JSONException {
                SuffixMetaEntity suffixMetaEntity = suffixMetaResponse.suffixMetaEntity;
                if (suffixMetaEntity != null) {
                    SuffixMetaService.this.setCurrentSuffixMeta(suffixMetaEntity, 1, "", suffixMetaResponse.originData);
                    SuffixMetaService suffixMetaService = SuffixMetaService.this;
                    suffixMetaService.callbackSuccess(suffixMetaService.getCurrentSuffixMeta().suffixMetaEntity);
                    SuffixMetaStorage.saveSuffixMeta(SuffixMetaService.this.getAppContext(), ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), appId, suffixMetaResponse.originData);
                } else {
                    if (SuffixMetaService.this.getCurrentSuffixMeta().status != 1) {
                        SuffixMetaService.this.setCurrentSuffixMeta(null, 2, suffixMetaResponse.errorMsg, "");
                        SuffixMetaService suffixMetaService2 = SuffixMetaService.this;
                        suffixMetaService2.callbackError(suffixMetaService2.getCurrentSuffixMeta().errorMsg);
                    }
                    SuffixMetaMonitor.requestSuffixMetaFail(SuffixMetaService.this.getAppContext(), suffixMetaResponse.errorMsg);
                }
                ((RuntimeContextLogService) SuffixMetaService.this.getAppContext().getService(RuntimeContextLogService.class)).suffixMetaEnv(suffixMetaResponse.originData);
                SuffixMetaStorage.removeOldVersionFile(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), SuffixMetaService.this.getAppContext().getAppInfo().getAppId());
                return null;
            }
        }).start(null);
    }

    public void callbackError(String str) {
        iteratorInNewThread(null, str);
    }

    public void callbackSuccess(SuffixMetaEntity suffixMetaEntity) {
        iteratorInNewThread(suffixMetaEntity, "");
    }

    @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface
    public void unsubscribe(SuffixMetaServiceInterface.SuffixMetaListener suffixMetaListener) {
        this.mObservers.remove(suffixMetaListener);
    }

    public static SuffixMetaEntity getLocalCacheMetaEntity(String str) {
        SuffixMetaResponse suffixMetaResponseFetchLocalCache = fetchLocalCache(str);
        if (suffixMetaResponseFetchLocalCache != null) {
            return suffixMetaResponseFetchLocalCache.suffixMetaEntity;
        }
        return new SuffixMetaEntity();
    }

    @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface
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
        this.mCurrentSuffixMeta = new SuffixMetaResponse("", null);
        this.mLock = new Object();
    }

    @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface
    public SuffixMetaEntity getOrNull(boolean z) {
        SuffixMetaResponse suffixMetaResponseFetchLocalCache;
        SuffixMetaEntity suffixMetaEntity = getCurrentSuffixMeta().suffixMetaEntity;
        if (suffixMetaEntity == null && z && (suffixMetaResponseFetchLocalCache = fetchLocalCache(getAppContext().getAppInfo().getAppId())) != null) {
            return suffixMetaResponseFetchLocalCache.suffixMetaEntity;
        }
        return suffixMetaEntity;
    }

    @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface
    public JSONObject mockSuffixMeta(JSONObject jSONObject) {
        this.mMockSuffixMetaData = jSONObject;
        try {
            return new JSONObject(getCurrentSuffixMeta().originData);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.suf.SuffixMetaService", "mockSuffixMeta", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static SuffixMetaResponse fetchLocalCache(String str) {
        SuffixMetaEntity suffixMetaEntity;
        String localCache = SuffixMetaStorage.getLocalCache(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), str);
        if (TextUtils.isEmpty(localCache) || (suffixMetaEntity = SuffixMetaParser.parse(localCache)) == null) {
            return null;
        }
        suffixMetaEntity.diskCache = true;
        return new SuffixMetaResponse(localCache, suffixMetaEntity);
    }

    @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface
    public SuffixMetaEntity getOrWait(boolean z) throws InterruptedException {
        SuffixMetaEntity orNull = getOrNull(z);
        final SuffixMetaEntity[] suffixMetaEntityArr = {orNull};
        if (orNull == null) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            subscribe(new SuffixMetaServiceInterface.SuffixMetaListener() { // from class: com.tt.miniapp.suffixmeta.SuffixMetaService.5
                @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface.SuffixMetaListener
                public void onError(String str) {
                    countDownLatch.countDown();
                    suffixMetaEntityArr[0] = new SuffixMetaEntity();
                }

                @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface.SuffixMetaListener
                public void onSuccess(SuffixMetaEntity suffixMetaEntity) {
                    SuffixMetaEntity[] suffixMetaEntityArr2 = suffixMetaEntityArr;
                    if (suffixMetaEntity == null) {
                        suffixMetaEntity = new SuffixMetaEntity();
                    }
                    suffixMetaEntityArr2[0] = suffixMetaEntity;
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.suf.SuffixMetaService", "getOrWait", "java/lang/InterruptedException", ProfileManager.VERSION);
                suffixMetaEntityArr[0] = new SuffixMetaEntity();
            }
        }
        return suffixMetaEntityArr[0];
    }

    @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface
    public void subscribe(SuffixMetaServiceInterface.SuffixMetaListener suffixMetaListener) {
        synchronized (this.mLock) {
            SuffixMetaResponse currentSuffixMeta = getCurrentSuffixMeta();
            if (currentSuffixMeta.status == 2) {
                suffixMetaListener.onError(currentSuffixMeta.errorMsg);
            }
            SuffixMetaEntity suffixMetaEntity = currentSuffixMeta.suffixMetaEntity;
            if (suffixMetaEntity != null) {
                suffixMetaListener.onSuccess(suffixMetaEntity);
            }
            this.mObservers.add(suffixMetaListener);
        }
    }

    @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface
    public void getRemoteImmediately(final SuffixMetaServiceInterface.SuffixMetaListener suffixMetaListener) {
        if (suffixMetaListener == null) {
            return;
        }
        final String appId = getAppContext().getAppInfo().getAppId();
        if (TextUtils.isEmpty(appId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request suffixMeta params error,appId:");
            sb.append(getAppContext().getAppInfo().getAppId());
            String strRelease = StringBuilderCache.release(sb);
            BdpLogger.e("SuffixMetaService", strRelease);
            suffixMetaListener.onError(strRelease);
            return;
        }
        fetchLatest().map((ICnCall<SuffixMetaResponse, N>) new ICnCall<SuffixMetaResponse, Object>() { // from class: com.tt.miniapp.suffixmeta.SuffixMetaService.4
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(SuffixMetaResponse suffixMetaResponse, Flow flow) throws JSONException {
                try {
                    SuffixMetaEntity suffixMetaEntity = suffixMetaResponse.suffixMetaEntity;
                    if (suffixMetaEntity != null) {
                        SuffixMetaService.this.setCurrentSuffixMeta(suffixMetaEntity, 1, "", suffixMetaResponse.originData);
                        suffixMetaListener.onSuccess(SuffixMetaService.this.getCurrentSuffixMeta().suffixMetaEntity);
                        SuffixMetaStorage.saveSuffixMeta(SuffixMetaService.this.getAppContext(), ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), appId, suffixMetaResponse.originData);
                    } else {
                        suffixMetaListener.onError(suffixMetaResponse.errorMsg);
                        SuffixMetaMonitor.requestSuffixMetaFail(SuffixMetaService.this.getAppContext(), suffixMetaResponse.errorMsg);
                    }
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.suf.SuffixMetaService$4", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("SuffixMetaService", e);
                    String stackTraceString = Log.getStackTraceString(e);
                    suffixMetaListener.onError(stackTraceString);
                    SuffixMetaMonitor.requestSuffixMetaFail(SuffixMetaService.this.getAppContext(), stackTraceString);
                    return null;
                }
            }
        }).start(null);
    }

    private void iteratorInNewThread(final SuffixMetaEntity suffixMetaEntity, final String str) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.suffixmeta.SuffixMetaService.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (suffixMetaEntity != null) {
                    Iterator<SuffixMetaServiceInterface.SuffixMetaListener> it = SuffixMetaService.this.mObservers.iterator();
                    while (it.hasNext()) {
                        it.next().onSuccess(suffixMetaEntity);
                    }
                } else {
                    Iterator<SuffixMetaServiceInterface.SuffixMetaListener> it2 = SuffixMetaService.this.mObservers.iterator();
                    while (it2.hasNext()) {
                        it2.next().onError(str);
                    }
                }
            }
        });
    }

    @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface
    public void removeLocalCache(final List<String> list, boolean z) {
        final Application applicationContext = getAppContext().getApplicationContext();
        final IAppInfo appInfo = getAppContext().getAppInfo();
        if (z) {
            SuffixMetaStorage.removeProperty(getAppContext(), applicationContext, appInfo.getAppId(), list);
        } else {
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.suffixmeta.SuffixMetaService.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    SuffixMetaStorage.removeProperty(SuffixMetaService.this.getAppContext(), applicationContext, appInfo.getAppId(), list);
                }
            });
        }
    }

    public void setCurrentSuffixMeta(SuffixMetaEntity suffixMetaEntity, int i, String str, String str2) {
        synchronized (this.mLock) {
            this.mCurrentSuffixMeta.suffixMetaEntity = suffixMetaEntity;
            this.mCurrentSuffixMeta.status = i;
            this.mCurrentSuffixMeta.errorMsg = str;
            this.mCurrentSuffixMeta.originData = str2;
        }
    }
}

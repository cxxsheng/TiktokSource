package com.bytedance.minigame.merge.appbase.history.impl;

import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICertainCall;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.IJoinCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.minigame.merge.appbase.base.database.DbManager;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.bytedance.minigame.merge.appbase.history.BdpAppHistoryService;
import com.bytedance.minigame.merge.appbase.history.BdpDelAppHistoryCallback;
import com.bytedance.minigame.merge.appbase.history.BdpGetAppHistoryCallback;
import com.bytedance.minigame.merge.appbase.history.HistoryRequester;
import com.bytedance.minigame.merge.appbase.history.impl.BdpAppHistoryServiceImpl;
import com.bytedance.minigame.merge.netapi.apt.miniprogram.service.AddHistoryParams;
import com.bytedance.minigame.merge.netapi.apt.miniprogram.service.QueryHistoryModel;
import com.bytedance.minigame.merge.netapi.apt.miniprogram.service.RemoveHistoryParams;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.entity.AppLaunchInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class BdpAppHistoryServiceImpl implements BdpAppHistoryService {
    public static final Object mGetRequestLock = new Object();
    public static final Object mAddRequestLock = new Object();
    public static final Object mDelRequestLock = new Object();
    public static Flow curRequestTask = null;
    public static boolean hasInitAppList = false;
    public static final List<AppLaunchInfo> recentAppList = new ArrayList();

    @Override // com.bytedance.minigame.merge.appbase.history.BdpAppHistoryService
    public List<AppLaunchInfo> getCacheList() {
        ArrayList arrayList;
        List<AppLaunchInfo> list = recentAppList;
        synchronized (list) {
            arrayList = new ArrayList(list);
        }
        return arrayList;
    }

    public void updateDb(final List<AppLaunchInfo> list) {
        BdpPool.execute(new Runnable() { // from class: com.bytedance.minigame.merge.appbase.history.impl.BdpAppHistoryServiceImpl.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                DbManager.getInstance().getRecentAppsDao().clearRecentApp();
                if (list.size() > 0) {
                    DbManager.getInstance().getRecentAppsDao().addAllData(list);
                }
            }
        });
    }

    public void addItemForCacheList(AppLaunchInfo appLaunchInfo) {
        if (!hasInitAppList) {
            return;
        }
        List<AppLaunchInfo> list = recentAppList;
        synchronized (list) {
            list.add(0, appLaunchInfo);
        }
    }

    public void removeFromDB(final String str) {
        BdpLogger.d("BdpAppHistoryServiceImpl", "removeFromDB appId ", str);
        BdpPool.execute(new Runnable() { // from class: com.bytedance.minigame.merge.appbase.history.impl.BdpAppHistoryServiceImpl.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                DbManager.getInstance().getRecentAppsDao().removeRecentApp(str);
            }
        });
    }

    public void updateCacheList(List<AppLaunchInfo> list) {
        List<AppLaunchInfo> list2 = recentAppList;
        synchronized (list2) {
            hasInitAppList = true;
            list2.clear();
            list2.addAll(list);
        }
    }

    public void delItemFromCacheList(String str) {
        if (!hasInitAppList) {
            return;
        }
        synchronized (recentAppList) {
            int i = 0;
            while (true) {
                List<AppLaunchInfo> list = recentAppList;
                if (i >= list.size()) {
                    break;
                }
                if (list.get(i).appId.equals(str)) {
                    list.remove(i);
                    break;
                }
                i++;
            }
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.history.BdpAppHistoryService
    public void addToRecentApps(GameAppInfo gameAppInfo, BdpAppContext bdpAppContext) {
        addToRecentApps(gameAppInfo, bdpAppContext, true);
    }

    public static /* synthetic */ Chain lambda$getRecentAppList$0(Object obj, Flow flow) {
        return new HistoryRequester().requestQueryHistory();
    }

    @Override // com.bytedance.minigame.merge.appbase.history.BdpAppHistoryService
    public void deleteRecentApp(final String str, final BdpDelAppHistoryCallback bdpDelAppHistoryCallback) {
        if (TextUtils.isEmpty(str) && bdpDelAppHistoryCallback != null) {
            bdpDelAppHistoryCallback.result(false, "appid is empty");
            return;
        }
        Chain<Object> chainCreate = Chain.create();
        chainCreate.lock(mDelRequestLock);
        chainCreate.postOnIO();
        chainCreate.join((IJoinCall<Object, N>) new IJoinCall<Object, NetResult<JSONObject>>() { // from class: com.bytedance.minigame.merge.appbase.history.impl.BdpAppHistoryServiceImpl.7
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public Chain<NetResult<JSONObject>> call(Object obj, Flow flow) {
                return new HistoryRequester().requestRemoveHistory(new RemoveHistoryParams(str));
            }
        }).map((ICnCall<N, N>) new ICnCall<NetResult<JSONObject>, Object>() { // from class: com.bytedance.minigame.merge.appbase.history.impl.BdpAppHistoryServiceImpl.6
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(NetResult<JSONObject> netResult, Flow flow) {
                if (netResult.data != null) {
                    BdpAppHistoryServiceImpl.this.removeFromDB(str);
                    BdpAppHistoryServiceImpl.this.delItemFromCacheList(str);
                    BdpDelAppHistoryCallback bdpDelAppHistoryCallback2 = bdpDelAppHistoryCallback;
                    if (bdpDelAppHistoryCallback2 != null) {
                        bdpDelAppHistoryCallback2.result(true, null);
                    }
                } else {
                    BdpDelAppHistoryCallback bdpDelAppHistoryCallback3 = bdpDelAppHistoryCallback;
                    if (bdpDelAppHistoryCallback3 != null) {
                        bdpDelAppHistoryCallback3.result(false, netResult.errInfo.msg);
                        return null;
                    }
                }
                return null;
            }
        }).start();
    }

    @Override // com.bytedance.minigame.merge.appbase.history.BdpAppHistoryService
    public void getRecentAppList(LifecycleOwner lifecycleOwner, final BdpGetAppHistoryCallback bdpGetAppHistoryCallback) {
        final boolean z;
        if (curRequestTask == null) {
            z = true;
        } else {
            z = false;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        Chain<Object> chainCreate = Chain.create();
        chainCreate.lock(mGetRequestLock);
        chainCreate.postOnIO();
        chainCreate.onLifecycleOnlyDestroy(lifecycleOwner);
        curRequestTask = chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, Object>() { // from class: com.bytedance.minigame.merge.appbase.history.impl.BdpAppHistoryServiceImpl.3
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(Object obj, Flow flow) throws Event {
                if (!z && BdpAppHistoryServiceImpl.hasInitAppList) {
                    throw new Event();
                }
                return null;
            }
        }).join((IJoinCall<N, N>) new IJoinCall() { // from class: X.1C86
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public final Chain call(Object obj, Flow flow) {
                return BdpAppHistoryServiceImpl.lambda$getRecentAppList$0(obj, flow);
            }
        }).map(new ICnCall<NetResult<QueryHistoryModel>, Object>() { // from class: com.bytedance.minigame.merge.appbase.history.impl.BdpAppHistoryServiceImpl.2
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(NetResult<QueryHistoryModel> netResult, Flow flow) {
                int iIntValue;
                int iIntValue2;
                int iIntValue3;
                long jLongValue;
                atomicBoolean.set(true);
                if (netResult.data != null) {
                    ArrayList arrayList = new ArrayList();
                    QueryHistoryModel queryHistoryModel = netResult.data;
                    if (queryHistoryModel.data.apps != null) {
                        for (QueryHistoryModel.DataModel.AppsModel appsModel : queryHistoryModel.data.apps) {
                            AppLaunchInfo appLaunchInfo = new AppLaunchInfo();
                            appLaunchInfo.ttid = appsModel.ttid;
                            appLaunchInfo.appId = appsModel.appid;
                            appLaunchInfo.appName = appsModel.name;
                            appLaunchInfo.icon = appsModel.icon;
                            appLaunchInfo.schema = appsModel.schema;
                            Long l = appsModel.type;
                            if (l == null) {
                                iIntValue = 0;
                            } else {
                                iIntValue = l.intValue();
                            }
                            appLaunchInfo.type = iIntValue;
                            Long l2 = appsModel.orientation;
                            if (l2 == null) {
                                iIntValue2 = 0;
                            } else {
                                iIntValue2 = l2.intValue();
                            }
                            appLaunchInfo.orientation = iIntValue2;
                            Long l3 = appsModel.state;
                            if (l3 == null) {
                                iIntValue3 = 0;
                            } else {
                                iIntValue3 = l3.intValue();
                            }
                            appLaunchInfo.state = iIntValue3;
                            appLaunchInfo.summary = appsModel.summary;
                            appLaunchInfo.minJssdk = appsModel.minjssdk;
                            Long l4 = appsModel.timestamp;
                            if (l4 == null) {
                                jLongValue = 0;
                            } else {
                                jLongValue = l4.longValue();
                            }
                            appLaunchInfo.timestamp = jLongValue;
                            appLaunchInfo.mark = 1;
                            arrayList.add(appLaunchInfo);
                        }
                    }
                    atomicBoolean.set(false);
                    BdpAppHistoryServiceImpl.this.updateDb(arrayList);
                    BdpAppHistoryServiceImpl.this.updateCacheList(arrayList);
                    return null;
                }
                if (!BdpAppHistoryServiceImpl.hasInitAppList) {
                    BdpAppHistoryServiceImpl.this.updateCacheList(DbManager.getInstance().getRecentAppsDao().getRecentApps());
                    return null;
                }
                return null;
            }
        }).certain(new ICertainCall<Object, Object>() { // from class: com.bytedance.minigame.merge.appbase.history.impl.BdpAppHistoryServiceImpl.1
            @Override // com.bytedance.bdp.appbase.chain.ICertainCall
            public Object call(Object obj, Throwable th, Flow flow) {
                BdpGetAppHistoryCallback bdpGetAppHistoryCallback2 = bdpGetAppHistoryCallback;
                if (bdpGetAppHistoryCallback2 != null) {
                    bdpGetAppHistoryCallback2.result(BdpAppHistoryServiceImpl.this.getCacheList(), atomicBoolean.get());
                }
                BdpAppHistoryServiceImpl.curRequestTask = null;
                return null;
            }
        }).start();
    }

    @Override // com.bytedance.minigame.merge.appbase.history.BdpAppHistoryService
    public void addToRecentApps(final GameAppInfo gameAppInfo, BdpAppContext bdpAppContext, boolean z) {
        if (gameAppInfo == null) {
            return;
        }
        if ((bdpAppContext != null && ((FeedDirectPlayCardService) bdpAppContext.getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay() && z) || gameAppInfo.isNotRecordRecentUseApps()) {
            return;
        }
        final String appId = gameAppInfo.getAppId();
        Chain<Object> chainCreate = Chain.create();
        chainCreate.lock(mAddRequestLock);
        chainCreate.postOnIO();
        chainCreate.join((IJoinCall<Object, N>) new IJoinCall<Object, NetResult<JSONObject>>() { // from class: com.bytedance.minigame.merge.appbase.history.impl.BdpAppHistoryServiceImpl.5
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public Chain<NetResult<JSONObject>> call(Object obj, Flow flow) {
                HistoryRequester historyRequester = new HistoryRequester();
                String str = appId;
                if (str == null) {
                    str = "";
                }
                return historyRequester.requestAddHistory(new AddHistoryParams(str));
            }
        }).map((ICnCall<N, N>) new ICnCall<NetResult<JSONObject>, Object>() { // from class: com.bytedance.minigame.merge.appbase.history.impl.BdpAppHistoryServiceImpl.4
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(NetResult<JSONObject> netResult, Flow flow) {
                if (netResult.data != null) {
                    AppLaunchInfo appLaunchInfo = new AppLaunchInfo();
                    appLaunchInfo.appId = gameAppInfo.getAppId();
                    appLaunchInfo.state = gameAppInfo.getState();
                    appLaunchInfo.icon = gameAppInfo.getIcon();
                    appLaunchInfo.appName = gameAppInfo.getAppName();
                    appLaunchInfo.minJssdk = gameAppInfo.getMinJssdk();
                    appLaunchInfo.mark = 1;
                    appLaunchInfo.ttid = gameAppInfo.getTtId();
                    appLaunchInfo.timestamp = System.currentTimeMillis() / 1000;
                    appLaunchInfo.orientation = gameAppInfo.isLandScape() ? 1 : 0;
                    appLaunchInfo.type = gameAppInfo.getType();
                    BdpLogger.d("BdpAppHistoryServiceImpl", "addToDB ", appLaunchInfo.appId);
                    BdpAppHistoryServiceImpl.this.addItemForCacheList(appLaunchInfo);
                    DbManager.getInstance().getRecentAppsDao().addRecentApp(appLaunchInfo);
                    return null;
                }
                return null;
            }
        }).start();
    }
}

package com.bytedance.im.core.model;

import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.dependency.ISP;
import com.bytedance.im.core.exp.ImSdkMsgNotShownFixAB;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.LeakMsgRepairedRangeStore;
import com.bytedance.im.core.model.RangeList;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;

/* loaded from: classes37.dex */
public class LeakMsgRepairedRangeStore extends MultiInstanceBaseObject implements ILeakMsgRepairedRangeStore {
    public final LruCache<String, RangeList> a;

    public LeakMsgRepairedRangeStore(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.a = new LruCache<>(30);
    }

    @Override // com.bytedance.im.core.model.ILeakMsgRepairedRangeStore
    public final RangeList get(final String str) {
        String str2;
        RangeList rangeList = this.a.get(str);
        if (rangeList == null) {
            try {
                ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14fA
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        LeakMsgRepairedRangeStore leakMsgRepairedRangeStore = this.a;
                        return leakMsgRepairedRangeStore.getIMConversationKvDaoDelegate().get(str, "repaired_range_list");
                    }
                };
                if (enableKVSplit()) {
                    str2 = (String) queryKvDBSync("get_repaired_range_list", DbExePriority.NORMAL, "", iTaskRunnable);
                } else {
                    str2 = (String) executeReadBlock("get_repaired_range_list", DbType.CONV, DbExePriority.LOW, "", iTaskRunnable);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.mo.lea5", "g", "java/lang/Exception", ProfileManager.VERSION);
                loge("getByMessage rangeList failed", e);
            }
            if (!TextUtils.isEmpty(str2)) {
                rangeList = (RangeList) GsonUtil.getGson().fromJson(str2, RangeList.class);
                if (rangeList == null) {
                    rangeList = new RangeList();
                }
                this.a.put(str, rangeList);
            } else {
                rangeList = new RangeList();
                this.a.put(str, rangeList);
            }
        }
        return rangeList;
    }

    @Override // com.bytedance.im.core.model.ILeakMsgRepairedRangeStore
    public final void LLIIZ(final String str, final ITaskCallback<Boolean> iTaskCallback) {
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14eU
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                LeakMsgRepairedRangeStore leakMsgRepairedRangeStore = this.a;
                String str2 = str;
                leakMsgRepairedRangeStore.getClass();
                try {
                    leakMsgRepairedRangeStore.logi("LeakMsgRepairedRangeStore delete");
                    return Boolean.valueOf(leakMsgRepairedRangeStore.getIMConversationKvDaoDelegate().delete(str2, "repaired_range_list"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.mo.lea5", "lambda$delete$2", "java/lang/Exception", ProfileManager.VERSION);
                    leakMsgRepairedRangeStore.loge("update rangeList failed", e);
                    return Boolean.FALSE;
                }
            }
        };
        ITaskCallback<T> iTaskCallback2 = new ITaskCallback() { // from class: X.14fW
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                LeakMsgRepairedRangeStore leakMsgRepairedRangeStore = this.a;
                String str2 = str;
                ITaskCallback iTaskCallback3 = iTaskCallback;
                leakMsgRepairedRangeStore.getClass();
                if (((Boolean) obj).booleanValue()) {
                    leakMsgRepairedRangeStore.a.remove(str2);
                    iTaskCallback3.LLIIJI(Boolean.TRUE);
                }
            }
        };
        if (enableKVSplit()) {
            writeKvDB("LeakMsgRepairedRangeStore_delete", DbExePriority.LOW, iTaskRunnable, iTaskCallback2);
            return;
        }
        DbTaskParams dbTaskParams = new DbTaskParams("LeakMsgRepairedRangeStore_delete", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback2;
        dbTaskParams.LJI = getExecutorFactory().LLIIIZ();
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.model.ILeakMsgRepairedRangeStore
    public final void update(final String str, final RangeList rangeList) {
        if (rangeList == null) {
            return;
        }
        RangeList rangeListPut = this.a.put(str, rangeList);
        if (rangeListPut != null && TextUtils.equals(rangeList.toString(), rangeListPut.toString())) {
            return;
        }
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14eV
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                LeakMsgRepairedRangeStore leakMsgRepairedRangeStore = this.a;
                RangeList rangeList2 = rangeList;
                String str2 = str;
                leakMsgRepairedRangeStore.getClass();
                try {
                    return Boolean.valueOf(leakMsgRepairedRangeStore.getIMConversationKvDaoDelegate().insertOrUpdateKV(str2, "repaired_range_list", GsonUtil.getGson().toJson(rangeList2.copy())));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.mo.lea5", "lambda$update$1", "java/lang/Exception", ProfileManager.VERSION);
                    leakMsgRepairedRangeStore.loge("update rangeList failed", e);
                    return Boolean.FALSE;
                }
            }
        };
        if (enableKVSplit()) {
            writeKvDB("LeakMsgRepairedRangeStore_update", DbExePriority.LOW, iTaskRunnable);
            return;
        }
        DbTaskParams dbTaskParams = new DbTaskParams("LeakMsgRepairedRangeStore_update", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable);
        dbTaskParams.LJI = getExecutorFactory().LLIIIZ();
        dbTaskParams.LJIIIZ = false;
        executeDB(dbTaskParams);
    }

    public final void g3(final String str, RangeList rangeList) {
        if (!ImSdkMsgNotShownFixAB.LIZ(this.imSdkContext).getEnableFixContinueRangeStart()) {
            return;
        }
        ISP isp = getSPUtils().a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fix_continue_range_");
        sb.append(str);
        if (!isp.getBoolean(StringBuilderCache.release(sb), true)) {
            return;
        }
        long jLongValue = ((Long) executeReadBlock("tryFixRangeStart", DbType.MSG, DbExePriority.LOW, -1L, new ITaskRunnable() { // from class: X.14ds
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                LeakMsgRepairedRangeStore leakMsgRepairedRangeStore = this.a;
                return Long.valueOf(leakMsgRepairedRangeStore.getIMMsgDaoDelegate().getMinIndexV2(str));
            }
        })).longValue();
        Range minRange = rangeList.getMinRange();
        if (minRange != null) {
            long j = minRange.start;
            if (j >= 0 && jLongValue > 0) {
                if (j < jLongValue) {
                    long j2 = jLongValue - j;
                    long jMax = Math.max(j, jLongValue);
                    minRange.start = jMax;
                    minRange.end = Math.max(jMax, minRange.end);
                    getLeakMsgRepairedRangeStore().update(str, rangeList);
                    TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
                    teaEventMonitorBuilder.LIZ = "im_sdk_fatal_event";
                    teaEventMonitorBuilder.LIZ("fixContinueRangeStart", Scene.SCENE_SERVICE);
                    teaEventMonitorBuilder.LIZ(Long.valueOf(j2), "leak_count");
                    teaEventMonitorBuilder.LIZ(str, "conv_id");
                    teaEventMonitorBuilder.LJFF();
                }
                ISP isp2 = getSPUtils().a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fix_continue_range_");
                sb2.append(str);
                isp2.putBoolean(StringBuilderCache.release(sb2), false);
            }
        }
    }
}

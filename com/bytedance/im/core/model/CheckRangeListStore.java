package com.bytedance.im.core.model;

import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CheckRangeListStore;
import com.bytedance.im.core.model.RangeList;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes37.dex */
public class CheckRangeListStore extends MultiInstanceBaseObject implements ICheckRangeListStore {
    public final LruCache<String, RangeList> a;

    public CheckRangeListStore(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.a = new LruCache<>(30);
    }

    @Override // com.bytedance.im.core.model.ICheckRangeListStore
    public final void update(final String str, final RangeList rangeList) {
        if (rangeList == null) {
            return;
        }
        this.a.put(str, rangeList);
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14eW
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                CheckRangeListStore checkRangeListStore = this.a;
                RangeList rangeList2 = rangeList;
                String str2 = str;
                checkRangeListStore.getClass();
                try {
                    return Boolean.valueOf(checkRangeListStore.getIMConversationKvDaoDelegate().insertOrUpdateKV(str2, "check_range", GsonUtil.getGson().toJson(rangeList2)));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.mo.che18", "lam142", "java/lang/Exception", ProfileManager.VERSION);
                    checkRangeListStore.loge("update rangeList failed", e);
                    return Boolean.FALSE;
                }
            }
        };
        if (enableKVSplit()) {
            writeKvDB("CheckRangeListStore_update", DbExePriority.LOW, iTaskRunnable);
            return;
        }
        DbTaskParams dbTaskParams = new DbTaskParams("CheckRangeListStore_update", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, iTaskRunnable);
        dbTaskParams.LJI = getExecutorFactory().LLIIIZ();
        executeDB(dbTaskParams);
    }
}

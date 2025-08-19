package com.ss.android.ugc.aweme.setting;

import android.util.SparseArray;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.setting.model.RetryPolicyItem;

/* loaded from: classes21.dex */
public class SettingRetryPolicy {
    public static int HOT_START_REFRESH_INTERVAL = 10800000;
    public static SettingRetryPolicy sInstance = new SettingRetryPolicy();
    public SparseArray<RetryPolicyItem> mRetryItemSparseArray = new SparseArray<>(4);

    public interface OnSettingRetryListener {
        void reloadData();
    }

    public static SettingRetryPolicy inst() {
        return sInstance;
    }

    public void tryToRefreshHotStart() {
        for (int i = 0; i < this.mRetryItemSparseArray.size(); i++) {
            RetryPolicyItem retryPolicyItemValueAt = this.mRetryItemSparseArray.valueAt(i);
            if (retryPolicyItemValueAt != null && System.currentTimeMillis() - retryPolicyItemValueAt.LIZ() > HOT_START_REFRESH_INTERVAL) {
                retryPolicyItemValueAt.LIZJ().reloadData();
            }
        }
    }

    public void tryToRefreshRetry() {
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            return;
        }
        for (int i = 0; i < this.mRetryItemSparseArray.size(); i++) {
            failRetry(this.mRetryItemSparseArray.valueAt(i), this.mRetryItemSparseArray.keyAt(i));
        }
    }

    public void registerRetryPolicy(int i, OnSettingRetryListener onSettingRetryListener) {
        this.mRetryItemSparseArray.put(i, new RetryPolicyItem(System.currentTimeMillis(), onSettingRetryListener));
    }

    private void failRetry(RetryPolicyItem retryPolicyItem, int i) {
        if (retryPolicyItem.LIZLLL()) {
            return;
        }
        if (retryPolicyItem.LIZIZ() == 3) {
            retryPolicyItem.LJFF(true);
            retryPolicyItem.LJI(0);
            return;
        }
        if (System.currentTimeMillis() - retryPolicyItem.LIZ() > (30000 >> retryPolicyItem.LIZIZ())) {
            retryPolicyItem.LJI(retryPolicyItem.LIZIZ() + 1);
            monitor(retryPolicyItem, i);
            retryPolicyItem.LIZJ().reloadData();
        }
    }

    private void monitor(RetryPolicyItem retryPolicyItem, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis() - retryPolicyItem.LIZ();
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("group_id", String.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("fetch_url_retry_count", Integer.valueOf(retryPolicyItem.LIZIZ()));
        eventJsonBuilderNewBuilder.addValuePair("time_interval", Long.valueOf(jCurrentTimeMillis));
        TerminalMonitor.monitorCommonLog("aweme_setting_retry_policy", eventJsonBuilderNewBuilder.build());
    }

    public void notifyLoadFinish(int i, boolean z) {
        if (this.mRetryItemSparseArray.get(i) == null) {
            return;
        }
        this.mRetryItemSparseArray.get(i).LJ(System.currentTimeMillis());
        this.mRetryItemSparseArray.get(i).LJFF(z);
        if (z) {
            this.mRetryItemSparseArray.get(i).LJI(0);
        }
    }
}

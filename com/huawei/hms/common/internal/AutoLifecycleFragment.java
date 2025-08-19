package com.huawei.hms.common.internal;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.huawei.hms.api.HuaweiApiClient;

/* loaded from: classes3.dex */
public class AutoLifecycleFragment extends Fragment {
    public final SparseArray<ClientInfo> mAutoClientInfoMap = new SparseArray<>();
    public boolean mStarted;

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onCreate", "fragment");
        com_huawei_hms_common_internal_AutoLifecycleFragment_fork_by_sceneContext_onCreate(bundle);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public void onStart() {
        boolean zPush = SceneContextTracker.push(this, "onStart", "fragment");
        com_huawei_hms_common_internal_AutoLifecycleFragment_fork_by_sceneContext_onStart();
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public void onStop() {
        boolean zPush = SceneContextTracker.push(this, "onStop", "fragment");
        com_huawei_hms_common_internal_AutoLifecycleFragment_fork_by_sceneContext_onStop();
        SceneContextTracker.pop(zPush);
    }

    public static class ClientInfo {
        public final HuaweiApiClient apiClient;
        public final int clientId;

        public void stopAutoManage() {
            this.apiClient.disconnect();
        }

        public ClientInfo(int i, HuaweiApiClient huaweiApiClient) {
            this.apiClient = huaweiApiClient;
            this.clientId = i;
        }
    }

    public void com_huawei_hms_common_internal_AutoLifecycleFragment_fork_by_sceneContext_onStop() {
        super.onStop();
        this.mStarted = false;
        for (int i = 0; i < this.mAutoClientInfoMap.size(); i++) {
            this.mAutoClientInfoMap.valueAt(i).apiClient.disconnect();
        }
    }

    public void com_huawei_hms_common_internal_AutoLifecycleFragment_fork_by_sceneContext_onStart() {
        super.onStart();
        this.mStarted = true;
        for (int i = 0; i < this.mAutoClientInfoMap.size(); i++) {
            this.mAutoClientInfoMap.valueAt(i).apiClient.connect((Activity) null);
        }
    }

    public void com_huawei_hms_common_internal_AutoLifecycleFragment_fork_by_sceneContext_onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public void stopAutoManage(int i) {
        ClientInfo clientInfo = this.mAutoClientInfoMap.get(i);
        this.mAutoClientInfoMap.remove(i);
        if (clientInfo != null) {
            clientInfo.stopAutoManage();
        }
    }

    public static AutoLifecycleFragment getInstance(Activity activity) {
        Preconditions.checkMainThread("Must be called on the main thread");
        try {
            AutoLifecycleFragment autoLifecycleFragment = (AutoLifecycleFragment) activity.getFragmentManager().findFragmentByTag("HmsAutoLifecycleFrag");
            FragmentManager fragmentManager = activity.getFragmentManager();
            if (autoLifecycleFragment == null) {
                AutoLifecycleFragment autoLifecycleFragment2 = new AutoLifecycleFragment();
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(fragmentManager.beginTransaction(), autoLifecycleFragment2, "HmsAutoLifecycleFrag").commitAllowingStateLoss();
                fragmentManager.executePendingTransactions();
                return autoLifecycleFragment2;
            }
            return autoLifecycleFragment;
        } catch (ClassCastException e) {
            throw new IllegalStateException("Fragment with tag HmsAutoLifecycleFrag is not a AutoLifecycleFragment", e);
        }
    }

    public void startAutoMange(int i, HuaweiApiClient huaweiApiClient) {
        boolean z;
        Preconditions.checkNotNull(huaweiApiClient, "HuaweiApiClient instance cannot be null");
        if (this.mAutoClientInfoMap.indexOfKey(i) < 0) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Already managing a HuaweiApiClient with this clientId: ");
        sb.append(i);
        Preconditions.checkState(z, StringBuilderCache.release(sb));
        this.mAutoClientInfoMap.put(i, new ClientInfo(i, huaweiApiClient));
        if (this.mStarted) {
            huaweiApiClient.connect((Activity) null);
        }
    }
}

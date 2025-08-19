package com.bytedance.bdp.serviceapi.defaults.permission;

import android.os.Handler;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes30.dex */
public abstract class PermissionRequestAction {
    public Handler mHandler;
    public final Set<String> mPermissions = new HashSet(1);
    public boolean mAnyPermissionDenied = false;
    public final List<BdpPermissionResult> mResultList = new ArrayList();

    public abstract void onDenied(List<BdpPermissionResult> list);

    public abstract void onGranted();

    public synchronized boolean shouldInvokeImmediatelyWhenDenied() {
        return true;
    }

    public PermissionRequestAction() {
    }

    public final synchronized void registerPermissions(Set<String> set) {
        this.mPermissions.addAll(set);
    }

    public PermissionRequestAction(Handler handler) {
        this.mHandler = handler;
    }

    public synchronized boolean shouldIgnorePermissionNotFound(String str) {
        BdpLogService bdpLogService = (BdpLogService) BdpManager.getInst().getService(BdpLogService.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Permission not found: ");
        sb.append(str);
        bdpLogService.d("PermissionsResultListener", StringBuilderCache.release(sb));
        return true;
    }

    private boolean isDenied(String str, BdpPermissionResult.ResultType resultType) {
        if (resultType != BdpPermissionResult.ResultType.DENIED) {
            if (!shouldIgnorePermissionNotFound(str) && resultType == BdpPermissionResult.ResultType.NOT_FOUND) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final synchronized boolean onResult(String str, int i, boolean z) {
        if (i == 0) {
            return onResult(str, BdpPermissionResult.ResultType.GRANTED, z);
        }
        return onResult(str, BdpPermissionResult.ResultType.DENIED, z);
    }

    public final synchronized boolean onResult(String str, BdpPermissionResult.ResultType resultType, boolean z) {
        if (!this.mPermissions.remove(str)) {
            return false;
        }
        BdpPermissionResult bdpPermissionResult = new BdpPermissionResult(resultType, str, z);
        this.mResultList.add(bdpPermissionResult);
        boolean zIsDenied = isDenied(str, bdpPermissionResult.resultType);
        if (shouldInvokeImmediatelyWhenDenied()) {
            if (zIsDenied) {
                Handler handler = this.mHandler;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            PermissionRequestAction permissionRequestAction = PermissionRequestAction.this;
                            permissionRequestAction.onDenied(permissionRequestAction.mResultList);
                        }
                    });
                } else {
                    onDenied(this.mResultList);
                }
                return true;
            }
        } else if (zIsDenied) {
            this.mAnyPermissionDenied = true;
        }
        if (!this.mPermissions.isEmpty()) {
            return false;
        }
        if (this.mAnyPermissionDenied) {
            Handler handler2 = this.mHandler;
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        PermissionRequestAction permissionRequestAction = PermissionRequestAction.this;
                        permissionRequestAction.onDenied(permissionRequestAction.mResultList);
                    }
                });
            } else {
                onDenied(this.mResultList);
            }
        } else {
            Handler handler3 = this.mHandler;
            if (handler3 != null) {
                handler3.post(new Runnable() { // from class: com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction.3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        PermissionRequestAction.this.onGranted();
                    }
                });
            } else {
                onGranted();
            }
        }
        return true;
    }
}

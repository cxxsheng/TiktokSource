package com.bytedance.ttcjpaysdk.code.common.securitylock.api;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes49.dex */
public interface CJSecurityLockService extends ICJService {
    void ensureSecurityLockPassed(Context context, CJSecurityLockScene cJSecurityLockScene, ICJSecurityLockCallback iCJSecurityLockCallback);

    boolean isSLVerificationRequired();

    void onReceiveByteSyncEvent(String str, long j, long j2, long j3, String str2);

    void startSecurityLockActivity(Context context);
}

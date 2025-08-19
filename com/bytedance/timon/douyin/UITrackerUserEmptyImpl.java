package com.bytedance.timon.douyin;

import com.google.gson.JsonObject;

/* loaded from: classes26.dex */
public final class UITrackerUserEmptyImpl implements IUITrackerUserService {
    @Override // com.bytedance.timon.douyin.IUITrackerUserService
    public final long getJobID() {
        return 0L;
    }

    @Override // com.bytedance.timon.douyin.IUITrackerUserService
    public final JsonObject getOfflineScreenshotAllowList() {
        return null;
    }

    @Override // com.bytedance.timon.douyin.IUITrackerUserService
    public final void initUserInfo(String str, String str2) {
    }

    @Override // com.bytedance.timon.douyin.IUITrackerUserService
    public final boolean isFrontLogOpen() {
        return false;
    }

    @Override // com.bytedance.timon.douyin.IUITrackerUserService
    public final void setAccountTelephone(String str) {
    }

    @Override // com.bytedance.timon.douyin.IUITrackerUserService
    public final void setJobID(long j) {
    }
}

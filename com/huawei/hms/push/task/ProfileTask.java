package com.huawei.hms.push.task;

/* loaded from: classes3.dex */
public class ProfileTask extends BaseVoidTask {
    @Override // com.huawei.hms.common.internal.TaskApiCall
    public int getApiLevel() {
        return 2;
    }

    @Override // com.huawei.hms.push.task.BaseVoidTask, com.huawei.hms.common.internal.TaskApiCall
    public int getMinApkVersion() {
        return 50004300;
    }

    public ProfileTask(String str, String str2, String str3) {
        super(str, str2, str3);
    }
}

package com.huawei.hms.push.task;

/* loaded from: classes3.dex */
public class ConsentTask extends BaseVoidTask {
    @Override // com.huawei.hms.common.internal.TaskApiCall
    public int getApiLevel() {
        return 5;
    }

    @Override // com.huawei.hms.push.task.BaseVoidTask, com.huawei.hms.common.internal.TaskApiCall
    public int getMinApkVersion() {
        return 60900100;
    }

    public ConsentTask(String str, String str2, String str3) {
        super(str, str2, str3);
    }
}

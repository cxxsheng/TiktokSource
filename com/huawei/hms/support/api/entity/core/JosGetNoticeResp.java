package com.huawei.hms.support.api.entity.core;

import android.content.Intent;
import com.huawei.hms.core.aidl.annotation.Packed;

/* loaded from: classes3.dex */
public class JosGetNoticeResp extends JosBaseResp {

    @Packed
    public Intent noticeIntent;

    public static <T> T get(T t2) {
        return t2;
    }

    public Intent getNoticeIntent() {
        Intent intent = this.noticeIntent;
        get(intent);
        return intent;
    }

    public void setNoticeIntent(Intent intent) {
        this.noticeIntent = intent;
    }
}

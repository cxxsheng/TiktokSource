package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.live.base.IService;

/* loaded from: classes34.dex */
public interface IMiddleWareWindowDegradeManager extends IService {
    void checkDegradeForNative(String str);

    void checkRecoverForHybrid(String str, String str2);

    void checkRecoverForNative(String str, String str2);
}

package com.bytedance.ug.sdk.service;

import com.bytedance.ug.sdk.service.IUgService;

/* loaded from: classes19.dex */
public interface UgServiceListener<T extends IUgService> {
    void serviceChange(Class<T> cls, T t2);
}

package com.bytedance.ug.sdk.luckydog.api.depend;

import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes19.dex */
public interface ILuckyDogActionExecutorConfig {
    ConcurrentHashMap<String, Class<? extends BaseActionTaskExecutor>> getRegisteredActionExecutor();
}

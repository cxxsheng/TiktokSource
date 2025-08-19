package com.bytedance.im.core.internal.task;

import java.util.concurrent.Executor;

/* loaded from: classes37.dex */
public interface ITaskManager {
    <T> void LIZ(String str, ITaskRunnable<T> iTaskRunnable, ITaskCallback<T> iTaskCallback, Executor executor);

    <T> void execute(String str, ITaskRunnable<T> iTaskRunnable, ITaskCallback<T> iTaskCallback);
}

package com.huawei.hms.framework.common;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes3.dex */
public class AssetsUtil {
    public static final ExecutorService EXECUTOR_SERVICE = ExecutorsUtils.newSingleThreadExecutor("AssetsUtil_Operate");

    public static InputStream open(Context context, String str) throws IOException {
        InputStream inputStreamOpen = null;
        if (context == null) {
            Logger.w("AssetsUtil", "context is null");
            return null;
        }
        try {
            inputStreamOpen = context.getAssets().open(str);
            return inputStreamOpen;
        } catch (RuntimeException e) {
            Logger.e("AssetsUtil", "AssetManager has been destroyed", e);
            return inputStreamOpen;
        }
    }

    public static String[] list(final Context context, final String str) {
        if (context == null) {
            Logger.w("AssetsUtil", "context is null");
            return new String[0];
        }
        FutureTask futureTask = new FutureTask(new Callable<String[]>() { // from class: com.huawei.hms.framework.common.AssetsUtil.1
            @Override // java.util.concurrent.Callable
            public String[] call() {
                return context.getAssets().list(str);
            }
        });
        EXECUTOR_SERVICE.execute(futureTask);
        try {
            return (String[]) futureTask.get(5L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Logger.w("AssetsUtil", "get local config files from sp task interrupted", e);
            return new String[0];
        } catch (ExecutionException e2) {
            Logger.w("AssetsUtil", "get local config files from sp task failed", e2);
            return new String[0];
        } catch (TimeoutException unused) {
            Logger.w("AssetsUtil", "get local config files from sp task timed out");
            return new String[0];
        } catch (Exception unused2) {
            Logger.w("AssetsUtil", "get local config files from sp task occur unknown Exception");
            return new String[0];
        } finally {
            futureTask.cancel(true);
        }
    }
}

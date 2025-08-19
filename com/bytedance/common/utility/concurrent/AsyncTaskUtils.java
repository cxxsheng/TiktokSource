package com.bytedance.common.utility.concurrent;

import android.os.AsyncTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;

/* loaded from: classes48.dex */
public class AsyncTaskUtils {
    public static final BaseImpl IMPL = new HoneyCombImpl();

    public static class BaseImpl {
        public BaseImpl() {
        }

        public <T> void executeAsyncTask(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
            try {
                AsyncTaskHook.execute(asyncTask, tArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.uti1.concurrent.AsyncTaskUtils$BaseImpl", "executeAsyncTask", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static class HoneyCombImpl extends BaseImpl {
        public HoneyCombImpl() {
            super();
        }

        @Override // com.bytedance.common.utility.concurrent.AsyncTaskUtils.BaseImpl
        public <T> void executeAsyncTask(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
            try {
                AsyncTaskHook.executeOnExecutor(asyncTask, TTExecutors.getNormalExecutor(), tArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.uti1.concurrent.AsyncTaskUtils$HoneyCombImpl", "executeAsyncTask", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static <T> void executeAsyncTask(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
        IMPL.executeAsyncTask(asyncTask, tArr);
    }
}

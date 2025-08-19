package com.ss.android.downloadlib.utils;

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
                CatcherTrace.reportThrowable(th, "c.s.a.dow1.ut.AsyncTaskUtils$BaseImpl", "executeAsyncTask", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static class HoneyCombImpl extends BaseImpl {
        public HoneyCombImpl() {
            super();
        }

        @Override // com.ss.android.downloadlib.utils.AsyncTaskUtils.BaseImpl
        public <T> void executeAsyncTask(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
            try {
                AsyncTaskHook.executeOnExecutor(asyncTask, AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR), tArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dow1.ut.AsyncTaskUtils$HoneyCombImpl", "executeAsyncTask", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static <T> void executeAsyncTask(AsyncTask<T, ?, ?> asyncTask, T... tArr) {
        IMPL.executeAsyncTask(asyncTask, tArr);
    }
}

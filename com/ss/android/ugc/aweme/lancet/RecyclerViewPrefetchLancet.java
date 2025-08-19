package com.ss.android.ugc.aweme.lancet;

import X.C198900iu;
import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.ugc.android.cachalot.core.async.AsyncUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import me.ele.lancet.base.Origin;

/* loaded from: classes46.dex */
public class RecyclerViewPrefetchLancet {
    public static Method mIsBoundMethod;
    public static Field mRecyclerField;
    public static Field mViewCacheExtensionField;

    static {
        initField();
    }

    public static void initField() {
        try {
            Field declaredField = RecyclerView.class.getDeclaredField("mRecycler");
            mRecyclerField = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = RecyclerView.Recycler.class.getDeclaredField("mViewCacheExtension");
            mViewCacheExtensionField = declaredField2;
            declaredField2.setAccessible(true);
            Method declaredMethod = RecyclerView.ViewHolder.class.getDeclaredMethod("isBound", new Class[0]);
            mIsBoundMethod = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.rec104", "infie", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("RVPrefetchLancet", "initField error", th);
        }
    }

    public RecyclerView.ViewHolder prefetchPositionWithDeadline(RecyclerView recyclerView, int i, long j) {
        RecyclerView.ViewHolder viewHolder;
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            if (!C198900iu.LIZ || mRecyclerField == null || mIsBoundMethod == null || mViewCacheExtensionField == null || !AsyncUtils.LIZIZ(recyclerView)) {
                viewHolder = (RecyclerView.ViewHolder) Origin.call();
            } else {
                if (i == -1 || !RecyclerViewUtilsKt.isCardCompatibleWithPrefetch(recyclerView, i) || RecyclerViewUtilsKt.alreadyInPreBindCache(recyclerView, i)) {
                    return null;
                }
                viewHolder = (RecyclerView.ViewHolder) Origin.call();
            }
            return viewHolder;
        } finally {
            AsyncUtils.LIZ(recyclerView, jUptimeMillis, SystemClock.uptimeMillis() - jUptimeMillis);
        }
    }
}

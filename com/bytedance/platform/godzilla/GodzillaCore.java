package com.bytedance.platform.godzilla;

import X.C0IHQ;
import X.C0IHW;
import X.C0IHY;
import android.app.Activity;
import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.godzilla.common.Logger;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class GodzillaCore {
    public static final /* synthetic */ GodzillaCore[] $VALUES;
    public static final GodzillaCore INSTANCE;
    public static HashMap<Integer, WeakReference<Activity>> mActivityMaps;
    public C0IHQ mConsumeExceptionHandler;
    public WeakReference<Activity> mLastDestoryActivity;
    public WeakReference<Activity> mLastPauseActivity;
    public WeakReference<Activity> mLastResumedActivity;
    public WeakReference<Activity> mLastStopActivity;

    public static GodzillaCore[] values() {
        return (GodzillaCore[]) $VALUES.clone();
    }

    static {
        GodzillaCore godzillaCore = new GodzillaCore();
        INSTANCE = godzillaCore;
        $VALUES = new GodzillaCore[]{godzillaCore};
        mActivityMaps = new HashMap<>();
    }

    public void destroy() {
        C0IHQ c0ihq = this.mConsumeExceptionHandler;
        if (c0ihq != null) {
            c0ihq.getClass();
            List<C0IHW> list = C0IHQ.LIZJ;
            synchronized (list) {
                ((LinkedList) list).clear();
            }
        }
    }

    public static GodzillaCore valueOf(String str) {
        return (GodzillaCore) Enum.valueOf(GodzillaCore.class, str);
    }

    public void removeUncaughtExceptionConsumer(C0IHW c0ihw) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove consumer:");
        sb.append(c0ihw);
        StringBuilderCache.release(sb);
        Logger.LIZIZ(Logger.Level.INFO);
        this.mConsumeExceptionHandler.getClass();
        List<C0IHW> list = C0IHQ.LIZJ;
        synchronized (list) {
            ((LinkedList) list).remove(c0ihw);
        }
    }

    public void addUncaughtExceptionConsumer(C0IHW c0ihw) {
        if (this.mConsumeExceptionHandler == null) {
            C0IHQ c0ihq = new C0IHQ();
            this.mConsumeExceptionHandler = c0ihq;
            if (!c0ihq.LIZ) {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                c0ihq.LIZIZ = defaultUncaughtExceptionHandler;
                if (defaultUncaughtExceptionHandler != c0ihq) {
                    Thread.setDefaultUncaughtExceptionHandler(c0ihq);
                } else {
                    c0ihq.LIZIZ = null;
                }
                c0ihq.LIZ = true;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init mConsumeExceptionHandler:");
        sb.append(this.mConsumeExceptionHandler);
        StringBuilderCache.release(sb);
        Logger.Level level = Logger.Level.INFO;
        Logger.LIZIZ(level);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("add consumer:");
        sb2.append(c0ihw);
        StringBuilderCache.release(sb2);
        Logger.LIZIZ(level);
        this.mConsumeExceptionHandler.getClass();
        List<C0IHW> list = C0IHQ.LIZJ;
        synchronized (list) {
            ((LinkedList) list).add(c0ihw);
        }
    }

    public void init(Application application, C0IHY c0ihy, Logger.Level level) {
        if (c0ihy != null) {
            Logger.LIZJ = c0ihy;
        }
        if (level != null) {
            Logger.LIZ = level;
            if (level == Logger.Level.DEBUG) {
                Logger.LIZIZ = true;
            }
        }
    }
}

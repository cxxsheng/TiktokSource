package com.bytedance.android.replay.business.activity;

import X.C458390HrW;
import X.C662820PsT;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.replay.business.activity.ReplayActivityStack;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ReplayActivityStack {
    public static final C662820PsT<String> activityRecord;
    public static final C662820PsT<String> fragmentRecord;
    public static Application.ActivityLifecycleCallbacks lifecycleCallbacks;
    public static boolean registerFlag;
    public static final ReplayActivityStack INSTANCE = new ReplayActivityStack();
    public static LinkedList<Activity> sActivityStack = new LinkedList<>();
    public static C458390HrW<Activity> sStartedActivities = new C458390HrW<>();
    public static boolean isAppBackGround = true;

    public final C662820PsT<String> getActivityRecord() {
        return activityRecord;
    }

    public final C662820PsT<String> getFragmentRecord() {
        return fragmentRecord;
    }

    public final LinkedList<Activity> getSActivityStack() {
        return sActivityStack;
    }

    public final C458390HrW<Activity> getSStartedActivities() {
        return sStartedActivities;
    }

    public final boolean isAppBackGround() {
        return isAppBackGround;
    }

    public final long getTs() {
        return System.currentTimeMillis();
    }

    public final synchronized Activity[] getActivityStack() {
        Object[] array;
        array = sActivityStack.toArray(new Activity[sActivityStack.size()]);
        Intrinsics.checkNotNullExpressionValue(array, "sActivityStack.toArray(activities)");
        return (Activity[]) array;
    }

    static {
        Application application = ReplayContext.LIZ;
        activityRecord = new C662820PsT<>(ReplayContext.LJFF.LJ);
        fragmentRecord = new C662820PsT<>(ReplayContext.LJFF.LJFF);
        lifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: X.0XNN
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (C0XNJ.LIZJ.LIZIZ()) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    C662820PsT<String> activityRecord2 = replayActivityStack.getActivityRecord();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(replayActivityStack.getTs());
                    sb.append(',');
                    sb.append(replayActivityStack.getString(activity));
                    sb.append(",paused");
                    activityRecord2.LIZ(StringBuilderCache.release(sb));
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                synchronized (ReplayActivityStack.class) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    replayActivityStack.getSActivityStack().remove(activity);
                    if (C0XNJ.LIZJ.LIZIZ()) {
                        C662820PsT<String> activityRecord2 = replayActivityStack.getActivityRecord();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(replayActivityStack.getTs());
                        sb.append(',');
                        sb.append(replayActivityStack.getString(activity));
                        sb.append(",destroyed");
                        activityRecord2.LIZ(StringBuilderCache.release(sb));
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                synchronized (ReplayActivityStack.class) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    if (replayActivityStack.isAppBackGround()) {
                        replayActivityStack.setAppBackGround(false);
                    }
                    if (C0XNJ.LIZJ.LIZIZ()) {
                        C662820PsT<String> activityRecord2 = replayActivityStack.getActivityRecord();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(replayActivityStack.getTs());
                        sb.append(',');
                        sb.append(replayActivityStack.getString(activity));
                        sb.append(",resumed");
                        activityRecord2.LIZ(StringBuilderCache.release(sb));
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                synchronized (ReplayActivityStack.class) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    C458390HrW<Activity> sStartedActivities2 = replayActivityStack.getSStartedActivities();
                    sStartedActivities2.a.put(activity, sStartedActivities2.b);
                    if (C0XNJ.LIZJ.LIZIZ()) {
                        C662820PsT<String> activityRecord2 = replayActivityStack.getActivityRecord();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(replayActivityStack.getTs());
                        sb.append(',');
                        sb.append(replayActivityStack.getString(activity));
                        sb.append(",started");
                        activityRecord2.LIZ(StringBuilderCache.release(sb));
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                synchronized (ReplayActivityStack.class) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    replayActivityStack.getSStartedActivities().a.remove(activity);
                    if (C0XNJ.LIZJ.LIZIZ()) {
                        C662820PsT<String> activityRecord2 = replayActivityStack.getActivityRecord();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(replayActivityStack.getTs());
                        sb.append(',');
                        sb.append(replayActivityStack.getString(activity));
                        sb.append(",stopped");
                        activityRecord2.LIZ(StringBuilderCache.release(sb));
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
                if (C0XNJ.LIZJ.LIZIZ()) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    C662820PsT<String> activityRecord2 = replayActivityStack.getActivityRecord();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(replayActivityStack.getTs());
                    sb.append(',');
                    sb.append(replayActivityStack.getString(activity));
                    sb.append(",save instance");
                    activityRecord2.LIZ(StringBuilderCache.release(sb));
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                synchronized (ReplayActivityStack.class) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    replayActivityStack.getSActivityStack().remove(activity);
                    replayActivityStack.getSActivityStack().add(activity);
                    if (C0XNJ.LIZJ.LIZIZ()) {
                        C662820PsT<String> activityRecord2 = replayActivityStack.getActivityRecord();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(replayActivityStack.getTs());
                        sb.append(',');
                        sb.append(replayActivityStack.getString(activity));
                        sb.append(",created");
                        activityRecord2.LIZ(StringBuilderCache.release(sb));
                        replayActivityStack.trackActivityFragment(activity);
                    }
                }
            }
        };
    }

    public final void setAppBackGround(boolean z) {
        isAppBackGround = z;
    }

    public final void setSActivityStack(LinkedList<Activity> linkedList) {
        Intrinsics.checkNotNullParameter(linkedList, "<set-?>");
        sActivityStack = linkedList;
    }

    public final void setSStartedActivities(C458390HrW<Activity> c458390HrW) {
        Intrinsics.checkNotNullParameter(c458390HrW, "<set-?>");
        sStartedActivities = c458390HrW;
    }

    public final void registerActivityLifecycleCallbacks(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (registerFlag) {
            return;
        }
        registerFlag = true;
        application.registerActivityLifecycleCallbacks(lifecycleCallbacks);
    }

    public final void trackActivityFragment(Activity activity) {
        if (!(activity instanceof AppCompatActivity)) {
            return;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        if (fragmentActivity.isDestroyed()) {
            return;
        }
        fragmentActivity.getSupportFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0XNO
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDestroyed(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                if (C0XNJ.LIZJ.LIZIZ()) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    C662820PsT<String> fragmentRecord2 = replayActivityStack.getFragmentRecord();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(replayActivityStack.getTs());
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f));
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f.getParentFragment()));
                    sb.append(',');
                    sb.append(f.getActivity());
                    sb.append(",destroyed");
                    fragmentRecord2.LIZ(StringBuilderCache.release(sb));
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDetached(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                if (C0XNJ.LIZJ.LIZIZ()) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    C662820PsT<String> fragmentRecord2 = replayActivityStack.getFragmentRecord();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(replayActivityStack.getTs());
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f));
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f.getParentFragment()));
                    sb.append(',');
                    sb.append(f.getActivity());
                    sb.append(",detached");
                    fragmentRecord2.LIZ(StringBuilderCache.release(sb));
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentPaused(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                if (C0XNJ.LIZJ.LIZIZ()) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    C662820PsT<String> fragmentRecord2 = replayActivityStack.getFragmentRecord();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(replayActivityStack.getTs());
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f));
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f.getParentFragment()));
                    sb.append(',');
                    sb.append(f.getActivity());
                    sb.append(",paused");
                    fragmentRecord2.LIZ(StringBuilderCache.release(sb));
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentResumed(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                if (C0XNJ.LIZJ.LIZIZ()) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    C662820PsT<String> fragmentRecord2 = replayActivityStack.getFragmentRecord();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(replayActivityStack.getTs());
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f));
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f.getParentFragment()));
                    sb.append(',');
                    sb.append(f.getActivity());
                    sb.append(",resumed");
                    fragmentRecord2.LIZ(StringBuilderCache.release(sb));
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentStarted(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                if (C0XNJ.LIZJ.LIZIZ()) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    C662820PsT<String> fragmentRecord2 = replayActivityStack.getFragmentRecord();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(replayActivityStack.getTs());
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f));
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f.getParentFragment()));
                    sb.append(',');
                    sb.append(f.getActivity());
                    sb.append(",started");
                    fragmentRecord2.LIZ(StringBuilderCache.release(sb));
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentStopped(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                if (C0XNJ.LIZJ.LIZIZ()) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    C662820PsT<String> fragmentRecord2 = replayActivityStack.getFragmentRecord();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(replayActivityStack.getTs());
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f));
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f.getParentFragment()));
                    sb.append(',');
                    sb.append(f.getActivity());
                    sb.append(",stopped");
                    fragmentRecord2.LIZ(StringBuilderCache.release(sb));
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewDestroyed(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                if (C0XNJ.LIZJ.LIZIZ()) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    C662820PsT<String> fragmentRecord2 = replayActivityStack.getFragmentRecord();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(replayActivityStack.getTs());
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f));
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f.getParentFragment()));
                    sb.append(',');
                    sb.append(f.getActivity());
                    sb.append(",view destroyed");
                    fragmentRecord2.LIZ(StringBuilderCache.release(sb));
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentAttached(FragmentManager fm, Fragment f, Context context) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(context, "context");
                if (C0XNJ.LIZJ.LIZIZ()) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    C662820PsT<String> fragmentRecord2 = replayActivityStack.getFragmentRecord();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(replayActivityStack.getTs());
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f));
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f.getParentFragment()));
                    sb.append(',');
                    sb.append(f.getActivity());
                    sb.append(",attached");
                    fragmentRecord2.LIZ(StringBuilderCache.release(sb));
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentCreated(FragmentManager fm, Fragment f, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                if (C0XNJ.LIZJ.LIZIZ()) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    C662820PsT<String> fragmentRecord2 = replayActivityStack.getFragmentRecord();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(replayActivityStack.getTs());
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f));
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f.getParentFragment()));
                    sb.append(',');
                    sb.append(f.getActivity());
                    sb.append(",created");
                    fragmentRecord2.LIZ(StringBuilderCache.release(sb));
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentSaveInstanceState(FragmentManager fm, Fragment f, Bundle outState) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(outState, "outState");
                if (C0XNJ.LIZJ.LIZIZ()) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    C662820PsT<String> fragmentRecord2 = replayActivityStack.getFragmentRecord();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(replayActivityStack.getTs());
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f));
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f.getParentFragment()));
                    sb.append(',');
                    sb.append(f.getActivity());
                    sb.append(",save instance");
                    fragmentRecord2.LIZ(StringBuilderCache.release(sb));
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                if (C0XNJ.LIZJ.LIZIZ()) {
                    ReplayActivityStack replayActivityStack = ReplayActivityStack.INSTANCE;
                    C662820PsT<String> fragmentRecord2 = replayActivityStack.getFragmentRecord();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(replayActivityStack.getTs());
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f));
                    sb.append(',');
                    sb.append(replayActivityStack.getString(f.getParentFragment()));
                    sb.append(',');
                    sb.append(f.getActivity());
                    sb.append(",view created");
                    fragmentRecord2.LIZ(StringBuilderCache.release(sb));
                }
            }
        }, true);
    }

    public final String getString(Object obj) {
        if (obj != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(obj.getClass().getSimpleName());
            sb.append("@");
            sb.append(Integer.toHexString(hashCode()));
            return StringBuilderCache.release(sb);
        }
        return "";
    }
}

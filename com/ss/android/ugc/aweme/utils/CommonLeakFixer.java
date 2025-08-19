package com.ss.android.ugc.aweme.utils;

import android.app.Activity;
import android.os.Build;
import androidx.fragment.app.Fragment;
import com.bytedance.common.jato.memory.HeapReferenceCutter;
import com.ss.android.ugc.aweme.utils.CommonLeakFixer;
import com.ss.android.ugc.aweme.utils.LeakReplaceSuspendAllAb;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes.dex */
public final class CommonLeakFixer {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final HashMap<String, WeakReference<Activity>> LIZIZ = new HashMap<>();
    public static final HashMap<String, WeakReference<Fragment>> LIZJ = new HashMap<>();
    public static final ArrayList<WeakReference<Fragment>> LIZLLL = new ArrayList<>();
    public static final ArrayList<WeakReference<Activity>> LJ = new ArrayList<>();
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1408));
    public static volatile boolean LJI;

    public static IHandler LIZIZ() {
        return (IHandler) LJFF.getValue();
    }

    public static void LIZ(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            LIZIZ().postDelayed(new Runnable() { // from class: X.02bw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity activity;
                    Fragment fragment;
                    if (CommonLeakFixer.LJI) {
                        CommonLeakFixer.LIZIZ().removeCallbacksAndMessages(CommonLeakFixer.LIZLLL);
                        CommonLeakFixer.LIZ(60000L);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<WeakReference<Fragment>> arrayList3 = CommonLeakFixer.LIZLLL;
                    ArrayList arrayList4 = new ArrayList();
                    Iterator<WeakReference<Fragment>> it = arrayList3.iterator();
                    while (it.hasNext()) {
                        Fragment fragment2 = it.next().get();
                        if (fragment2 != null) {
                            arrayList4.add(fragment2);
                        }
                    }
                    Iterator it2 = arrayList4.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        String name = next.getClass().getName();
                        HashMap<String, WeakReference<Fragment>> map = CommonLeakFixer.LIZJ;
                        WeakReference<Fragment> weakReference = map.get(name);
                        if (weakReference != null && (fragment = weakReference.get()) != null) {
                            arrayList.add(fragment);
                            arrayList2.add(next);
                        } else {
                            map.put(name, new WeakReference<>(next));
                        }
                    }
                    ArrayList<WeakReference<Activity>> arrayList5 = CommonLeakFixer.LJ;
                    ArrayList arrayList6 = new ArrayList();
                    Iterator<WeakReference<Activity>> it3 = arrayList5.iterator();
                    while (it3.hasNext()) {
                        Activity activity2 = it3.next().get();
                        if (activity2 != null) {
                            arrayList6.add(activity2);
                        }
                    }
                    Iterator it4 = arrayList6.iterator();
                    while (it4.hasNext()) {
                        Object next2 = it4.next();
                        String name2 = next2.getClass().getName();
                        HashMap<String, WeakReference<Activity>> map2 = CommonLeakFixer.LIZIZ;
                        WeakReference<Activity> weakReference2 = map2.get(name2);
                        if (weakReference2 != null && (activity = weakReference2.get()) != null) {
                            arrayList.add(activity);
                            arrayList2.add(next2);
                        } else {
                            map2.put(name2, new WeakReference<>(next2));
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        System.currentTimeMillis();
                        HeapReferenceCutter.ReplaceReference(arrayList2.toArray(new Object[0]), arrayList.toArray(new Object[0]), ((Boolean) LeakReplaceSuspendAllAb.LIZ.getValue()).booleanValue());
                        CommonLeakFixer.LIZLLL.size();
                        CommonLeakFixer.LJ.size();
                        arrayList2.size();
                        System.currentTimeMillis();
                    }
                    ArrayList<WeakReference<Fragment>> arrayList7 = CommonLeakFixer.LIZLLL;
                    arrayList7.clear();
                    CommonLeakFixer.LJ.clear();
                    CommonLeakFixer.LIZIZ().removeCallbacksAndMessages(arrayList7);
                }
            }, LIZLLL, j);
        }
    }
}

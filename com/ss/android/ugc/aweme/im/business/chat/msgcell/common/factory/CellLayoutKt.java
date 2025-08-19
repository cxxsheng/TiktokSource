package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.factory;

import X.C05I4;
import X.C1710580uVR;
import X.C1710740uVh;
import X.C1710770uVk;
import X.C1710810uVo;
import X.C1711320uWd;
import X.InterfaceC1710670uVa;
import X.InterfaceC1710680uVb;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.ContextThemeWrapper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS111S0400000_34;
import kotlin.jvm.internal.ALambdaS39S0500000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes29.dex */
public final class CellLayoutKt {
    public static final List<View> LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, viewGroup.getChildCount());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, ((IntIterator) it).nextInt()));
            }
            return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        return new ArrayList();
    }

    public static final void LIZJ(Context context, LinkedBlockingQueue<Function1<Context, Unit>> linkedBlockingQueue, LinkedBlockingQueue<Function1<Context, Unit>> linkedBlockingQueue2) {
        while (!linkedBlockingQueue.isEmpty()) {
            Function1<Context, Unit> function1Poll = linkedBlockingQueue.poll();
            if (function1Poll != null) {
                function1Poll.invoke(context);
            }
        }
        while (!linkedBlockingQueue2.isEmpty()) {
            Function1<Context, Unit> function1Poll2 = linkedBlockingQueue2.poll();
            if (function1Poll2 != null) {
                function1Poll2.invoke(context);
            }
        }
    }

    public static final Context LIZIZ(int i, ViewGroup viewGroup, LinkedBlockingQueue linkedBlockingQueue) {
        Context context = (Context) linkedBlockingQueue.poll();
        if (context == null) {
            try {
                Configuration configuration = new Configuration(viewGroup.getContext().getResources().getConfiguration());
                C1711320uWd c1711320uWd = C1710810uVo.LIZ;
                Object objLIZ = c1711320uWd.LIZ(configuration);
                Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.Int");
                c1711320uWd.LIZIZ(configuration, Integer.valueOf(((Integer) objLIZ).intValue() + i));
                Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(viewGroup.getContext(), configuration);
                Object objLIZ2 = C1710810uVo.LIZIZ.LIZ(viewGroup.getContext(), new Object[0]);
                Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.Int");
                return new ContextThemeWrapper(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext, ((Integer) objLIZ2).intValue());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.fac.cel4", "ccon5", "java/lang/Exception", ProfileManager.VERSION);
                Context context2 = viewGroup.getContext();
                Intrinsics.checkNotNull(context2);
                return context2;
            }
        }
        return context;
    }

    public static final C1710770uVk LJ(List list, List containerHolders, C1710580uVR holderContext, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(containerHolders, "containerHolders");
        Intrinsics.checkNotNullParameter(holderContext, "holderContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1710770uVk c1710770uVk = new C1710770uVk(new ConcurrentHashMap(), new ConcurrentHashMap(), new ConcurrentHashMap(), new LinkedBlockingQueue(), new LinkedBlockingQueue());
        LIZ(list, containerHolders, holderContext, parent, c1710770uVk);
        Context context = parent.getContext();
        Intrinsics.checkNotNull(context);
        LIZJ(context, c1710770uVk.LIZLLL, c1710770uVk.LJ);
        return c1710770uVk;
    }

    public static final void LIZ(List<? extends InterfaceC1710670uVa<? extends C05I4>> list, List<? extends InterfaceC1710680uVb> list2, InterfaceC581950MlK interfaceC581950MlK, ViewGroup viewGroup, C1710770uVk c1710770uVk) {
        ConcurrentHashMap<Class<?>, C1710740uVh> concurrentHashMap = c1710770uVk.LIZ;
        ConcurrentHashMap<Integer, C1710740uVh> concurrentHashMap2 = c1710770uVk.LIZIZ;
        ConcurrentHashMap<Integer, List<Class<?>>> concurrentHashMap3 = c1710770uVk.LIZJ;
        LinkedBlockingQueue<Function1<Context, Unit>> linkedBlockingQueue = c1710770uVk.LIZLLL;
        LinkedBlockingQueue<Function1<Context, Unit>> linkedBlockingQueue2 = c1710770uVk.LJ;
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            linkedBlockingQueue.add(new ALambdaS111S0400000_34((InterfaceC1710680uVb) it.next(), (InterfaceC1710680uVb) viewGroup, (ViewGroup) interfaceC581950MlK, (InterfaceC581950MlK) concurrentHashMap2, (ConcurrentHashMap<Integer, C1710740uVh>) 4));
        }
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                InterfaceC1710670uVa interfaceC1710670uVa = (InterfaceC1710670uVa) it2.next();
                ALambdaS39S0500000_34 aLambdaS39S0500000_34 = new ALambdaS39S0500000_34(interfaceC1710670uVa, (InterfaceC1710670uVa<? extends C05I4>) concurrentHashMap3, (ConcurrentHashMap<Integer, List<Class<?>>>) concurrentHashMap, (ConcurrentHashMap<Class<?>, C1710740uVh>) interfaceC581950MlK, (InterfaceC581950MlK) viewGroup, (ViewGroup) 1);
                if (interfaceC1710670uVa.isContentCell()) {
                    linkedBlockingQueue.add(aLambdaS39S0500000_34);
                } else {
                    linkedBlockingQueue2.add(aLambdaS39S0500000_34);
                }
            }
        }
    }
}

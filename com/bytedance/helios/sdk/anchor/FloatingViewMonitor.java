package com.bytedance.helios.sdk.anchor;

import X.C1247360iSJ;
import X.C1247580iSf;
import X.C1247740iSv;
import X.C1247770iSy;
import X.C1247950iTG;
import X.C1247980iTJ;
import X.C471460IUb;
import X.InterfaceC1247450iSS;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.api.config.AnchorInfoModel;
import com.bytedance.helios.api.consumer.AnchorExtra;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.ActivityStack;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FloatingViewMonitor {
    public static final FloatingViewMonitor INSTANCE = new FloatingViewMonitor();
    public static final List<Integer> WINDOW_TYPES = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2002, 2006, 2003});
    public static final CopyOnWriteArrayList<C471460IUb> eventList = new CopyOnWriteArrayList<>();

    public final List<C471460IUb> getAllEvents() {
        return eventList;
    }

    public final Set<String> getAllFloatingViewPages() {
        CopyOnWriteArrayList<C471460IUb> copyOnWriteArrayList = eventList;
        ArrayList arrayList = new ArrayList();
        Iterator<C471460IUb> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, it.next().LIZJ);
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    @JvmStatic
    public static final void onWindowViewRemoved(Object[] objArr) {
        C471460IUb c471460IUb = null;
        if (objArr != null) {
            try {
                Object obj = objArr[0];
                if (obj != null) {
                    View view = (View) obj;
                    Iterator<C471460IUb> it = eventList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C471460IUb next = it.next();
                        C471460IUb c471460IUb2 = next;
                        if (c471460IUb2.LIZ == view.getId() && c471460IUb2.LIZIZ == view.hashCode()) {
                            c471460IUb = next;
                            break;
                        }
                    }
                    C471460IUb c471460IUb3 = c471460IUb;
                    if (c471460IUb3 != null) {
                        eventList.remove(c471460IUb3);
                        INSTANCE.onFloatingViewChanged("onWindowViewRemove", c471460IUb3);
                        return;
                    }
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.sd.an.FloatingViewMonitor", "onWindowViewRemoved", "java/lang/Exception", ProfileManager.VERSION);
                C1247580iSf.LIZIZ(new C1247740iSv((Thread) null, e, "label_floating_view_event", (Map) null, 25));
                return;
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.View");
    }

    private final void bindResourcePages(C471460IUb c471460IUb) {
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        List<AnchorInfoModel> listLJ = heliosEnvImpl.LJIIL.LJ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJ) {
            if (((AnchorInfoModel) obj).LJIIJJI().contains("floating_window_view")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, ((AnchorInfoModel) it.next()).LJIIJ());
        }
        C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
        Intrinsics.checkExpressionValueIsNotNull(c1247950iTG, "LifecycleMonitor.get()");
        ActivityStack activityStack = c1247950iTG.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(activityStack, "LifecycleMonitor.get().activityStack");
        ArrayList arrayList3 = new ArrayList();
        Iterator<C1247980iTJ> it2 = activityStack.iterator();
        while (it2.hasNext()) {
            C1247980iTJ next = it2.next();
            if (arrayList2.contains(next.LIZJ)) {
                arrayList3.add(next);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((C1247980iTJ) it3.next()).LIZJ);
        }
        if (!arrayList4.isEmpty()) {
            c471460IUb.LIZJ.addAll(arrayList4);
        }
    }

    @JvmStatic
    public static final void onWindowViewAdded(Object[] objArr) {
        C471460IUb c471460IUb = null;
        if (objArr != null) {
            try {
                Object obj = objArr[1];
                if (obj != null) {
                    WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) obj;
                    if (Build.VERSION.SDK_INT >= 26) {
                        if (layoutParams.type != 2038) {
                            return;
                        }
                    } else if (!WINDOW_TYPES.contains(Integer.valueOf(layoutParams.type))) {
                        return;
                    }
                    Object obj2 = objArr[0];
                    if (obj2 != null) {
                        View view = (View) obj2;
                        Iterator<C471460IUb> it = eventList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            C471460IUb next = it.next();
                            C471460IUb c471460IUb2 = next;
                            if (c471460IUb2.LIZ == view.getId() && c471460IUb2.LIZIZ == view.hashCode()) {
                                c471460IUb = next;
                                break;
                            }
                        }
                        C471460IUb c471460IUb3 = c471460IUb;
                        if (c471460IUb3 == null) {
                            c471460IUb3 = new C471460IUb(view.getId(), view.hashCode());
                        }
                        FloatingViewMonitor floatingViewMonitor = INSTANCE;
                        floatingViewMonitor.bindResourcePages(c471460IUb3);
                        eventList.add(c471460IUb3);
                        floatingViewMonitor.onFloatingViewChanged("onWindowViewAdd", c471460IUb3);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type android.view.View");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.sd.an.FloatingViewMonitor", "onWindowViewAdded", "java/lang/Exception", ProfileManager.VERSION);
                C1247580iSf.LIZIZ(new C1247740iSv((Thread) null, e, "label_floating_view_event", (Map) null, 25));
                return;
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
    }

    private final void onFloatingViewChanged(String str, C471460IUb c471460IUb) {
        Set<Object> historyFloatingViewEvents;
        Set<Object> floatingViewEvents;
        AnchorExtra anchorExtra;
        Set<Object> floatingViewEvents2;
        Set mutableSet;
        Set<Object> floatingViewEvents3;
        Iterator<Map.Entry<String, InterfaceC1247450iSS>> it = C1247360iSJ.LIZ.entrySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            for (PrivacyEventLegacy privacyEventLegacy : it.next().getValue().LIZIZ()) {
                if (Intrinsics.areEqual(str, "onWindowViewAdd")) {
                    AnchorExtra anchorExtra2 = privacyEventLegacy.x1;
                    if (anchorExtra2 != null && (floatingViewEvents = anchorExtra2.getFloatingViewEvents()) != null) {
                        floatingViewEvents.add(c471460IUb);
                    }
                    AnchorExtra anchorExtra3 = privacyEventLegacy.x1;
                    if (anchorExtra3 != null && (historyFloatingViewEvents = anchorExtra3.getHistoryFloatingViewEvents()) != null) {
                        historyFloatingViewEvents.add(c471460IUb);
                    }
                    z = true;
                } else if (Intrinsics.areEqual(str, "onWindowViewRemove") && (anchorExtra = privacyEventLegacy.x1) != null && (floatingViewEvents2 = anchorExtra.getFloatingViewEvents()) != null && (mutableSet = CollectionsKt___CollectionsKt.toMutableSet(floatingViewEvents2)) != null) {
                    for (Object obj : mutableSet) {
                        if (obj != null) {
                            C471460IUb c471460IUb2 = (C471460IUb) obj;
                            if (c471460IUb2.LIZ == c471460IUb.LIZ && c471460IUb2.LIZIZ == c471460IUb.LIZIZ) {
                                AnchorExtra anchorExtra4 = privacyEventLegacy.x1;
                                if (anchorExtra4 != null && (floatingViewEvents3 = anchorExtra4.getFloatingViewEvents()) != null) {
                                    floatingViewEvents3.remove(c471460IUb);
                                }
                                z = true;
                            }
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.sdk.anchor.FloatingViewEvent");
                        }
                    }
                }
            }
        }
        if ((!c471460IUb.LIZJ.isEmpty()) || z) {
            C1247360iSJ.LIZJ(c471460IUb, str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FloatingViewMonitor.");
            sb.append(str);
            sb.append(" event=");
            sb.append(c471460IUb);
            C1247770iSy.LJ("Helios-Log-Detection-Task", StringBuilderCache.release(sb));
        }
    }
}

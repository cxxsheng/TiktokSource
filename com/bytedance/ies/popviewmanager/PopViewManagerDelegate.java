package com.bytedance.ies.popviewmanager;

import X.AbstractC1220490hky;
import X.AbstractC19822712aM;
import X.AbstractC792370Uvw;
import X.C112J;
import X.C11DC;
import X.C11DO;
import X.C11DP;
import X.C11EJ;
import X.C19527511Li;
import X.C19820712a2;
import X.C19820912a4;
import X.C19821712aC;
import X.C19821812aD;
import X.C19822212aH;
import X.C548420LWb;
import X.C548940LYb;
import X.C792340Uvt;
import X.C792360Uvv;
import X.InterfaceC1271790j5i;
import X.InterfaceC19819212Zn;
import X.InterfaceC19821612aB;
import X.InterfaceC19823112aQ;
import X.InterfaceC792330Uvs;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.IConfigProvider;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewManagerConfig;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.ab.PopViewAddTriggerInterceptNotificationExp;
import com.bytedance.ies.popviewmanager.force.CForcePopViewManagerTask;
import com.bytedance.ies.popviewmanager.force.ForceTrigger;
import com.bytedance.ies.popviewmanager.persistence.PopViewMobRepoHelper;
import com.bytedance.ies.popviewmanager.triggerbarrier.PopViewShowingManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.launcher.config.impl.PopViewManagerConfigImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS132S1000000_39;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes35.dex */
public final class PopViewManagerDelegate {
    public static final PopViewManagerDelegate LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final CopyOnWriteArrayList<C19820912a4> LIZJ;
    public static final ConcurrentHashMap<String, Trigger> LIZLLL;
    public static final ConcurrentHashMap<Class<? super Trigger>, C11DC> LJ;
    public static final ConcurrentHashMap<Class<? super Trigger>, InterfaceC19823112aQ> LJFF;
    public static final ConcurrentHashMap<Class<? super Trigger>, Long> LJI;
    public static final ConcurrentHashMap<Trigger, C112J> LJII;
    public static final ConcurrentHashMap<Trigger, C112J> LJIIIIZZ;
    public static final CopyOnWriteArraySet<Class<?>> LJIIIZ;
    public static final CopyOnWriteArraySet<Trigger> LJIIJ;
    public static final CoroutineScope LJIIJJI;
    public static final ConcurrentHashMap<String, Function0<Object>> LJIIL;
    public static volatile Job LJIILIIL;
    public static final C19821712aC LJIILJJIL;
    public static final C19821812aD LJIILL;
    public static final AtomicBoolean LJIILLIIL;
    public static volatile boolean LJIIZILJ;
    public static final AtomicBoolean LJIJ;
    public static final LinkedBlockingQueue<InterfaceC19821612aB> LJIJI;
    public static final AtomicInteger LJIJJ;
    public static final List<Runnable> LJIJJLI;
    public static volatile boolean LJIL;
    public static final ConcurrentHashMap<String, List<DynamicPopView>> LJJ;
    public static final ConcurrentHashMap<String, DynamicPopView> LJJI;
    public static long LJJIFFI;

    public static void LIZJ() {
        while (true) {
            InterfaceC19821612aB interfaceC19821612aBPoll = LJIJI.poll();
            if (interfaceC19821612aBPoll == null) {
                return;
            } else {
                LJIILJJIL(interfaceC19821612aBPoll);
            }
        }
    }

    public static void LIZ() {
        if (LJIJ.compareAndSet(false, true)) {
            PopViewManager.addRegistry();
            AtomicInteger atomicInteger = LJIJJ;
            if (atomicInteger.compareAndSet(0, 1)) {
                LIZJ();
                if (atomicInteger.compareAndSet(1, 2)) {
                    LIZJ();
                }
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new PopViewManagerDelegate$addRegistryInner$1(null), 2, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.12aC] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.12aD] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(PopViewManagerDelegate.class, "mContext", "getMContext()Landroid/content/Context;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(PopViewManagerDelegate.class, "mConfig", "getMConfig()Lcom/bytedance/ies/popviewmanager/PopViewManagerConfig;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        LIZ = new PopViewManagerDelegate();
        LIZJ = new CopyOnWriteArrayList<>();
        LIZLLL = new ConcurrentHashMap<>();
        LJ = new ConcurrentHashMap<>();
        LJFF = new ConcurrentHashMap<>();
        LJI = new ConcurrentHashMap<>();
        LJII = new ConcurrentHashMap<>();
        LJIIIIZZ = new ConcurrentHashMap<>();
        LJIIIZ = new CopyOnWriteArraySet<>();
        LJIIJ = new CopyOnWriteArraySet<>();
        LJIIJJI = CoroutineScopeKt.CoroutineScope(JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(new C548420LWb(CoroutineExceptionHandler.Key)));
        LJIIL = new ConcurrentHashMap<>();
        LJIILJJIL = new AbstractC1220490hky<Context>() { // from class: X.12aC
            @Override // X.AbstractC1220490hky
            public final Context LIZ() {
                IConfigProvider popViewManagerConfigImpl;
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IConfigProvider.class, false);
                if (serviceFromMap != null) {
                    popViewManagerConfigImpl = (IConfigProvider) serviceFromMap;
                } else {
                    popViewManagerConfigImpl = new PopViewManagerConfigImpl();
                }
                Context context = popViewManagerConfigImpl.getContext();
                if (context != null) {
                    return context.getApplicationContext();
                }
                return null;
            }
        };
        LJIILL = new AbstractC1220490hky<PopViewManagerConfig>() { // from class: X.12aD
            @Override // X.AbstractC1220490hky
            public final PopViewManagerConfig LIZ() {
                IConfigProvider popViewManagerConfigImpl;
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IConfigProvider.class, false);
                if (serviceFromMap != null) {
                    popViewManagerConfigImpl = (IConfigProvider) serviceFromMap;
                } else {
                    popViewManagerConfigImpl = new PopViewManagerConfigImpl();
                }
                return popViewManagerConfigImpl.LIZ();
            }
        };
        LJIILLIIL = new AtomicBoolean(false);
        LJIJ = new AtomicBoolean(false);
        LJIJI = new LinkedBlockingQueue<>();
        LJIJJ = new AtomicInteger(0);
        LJIJJLI = new ArrayList();
        LJJ = new ConcurrentHashMap<>();
        LJJI = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.ALambdaS105S1000000_7] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v4, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0059 -> B:18:0x005f). Please report as a decompilation issue!!! */
    public static void LIZLLL() {
        JsonObject jsonObjectInvoke;
        JsonObject asJsonObject;
        ?? r4 = "convert dynamic PopView Settings getJsonObjectSafely";
        String key = "getJsonObjectSafely";
        long jCurrentTimeMillis = System.currentTimeMillis();
        PopViewManager.LIZ.getClass();
        Function0<JsonObject> function0 = PopViewManager.LIZIZ().LJIIIZ;
        if (function0 != null && (jsonObjectInvoke = function0.invoke()) != null) {
            JsonObject[] jsonObjectArr = new JsonObject[2];
            JsonObject asJsonObject2 = null;
            try {
                asJsonObject = jsonObjectInvoke.getAsJsonObject("android");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.popviewmanager.PopViewManagerDelegate", "getJsonObjectSafely", "java/lang/Throwable", ProfileManager.VERSION);
                IExceptionHandlerKt.LIZIZ("convert dynamic PopView Settings getJsonObjectSafely", th, false);
                asJsonObject = null;
            }
            jsonObjectArr[0] = asJsonObject;
            try {
                asJsonObject2 = jsonObjectInvoke.getAsJsonObject("common");
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.popviewmanager.PopViewManagerDelegate", key, "java/lang/Throwable", ProfileManager.VERSION);
                IExceptionHandlerKt.LIZIZ(r4, th2, false);
                asJsonObject2 = asJsonObject2;
            }
            jsonObjectArr[1] = asJsonObject2;
            Gson gson = new Gson();
            r4 = 0;
            do {
                JsonObject jsonObject = jsonObjectArr[r4];
                if (jsonObject != null) {
                    asJsonObject2 = asJsonObject2;
                    for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                        Intrinsics.checkNotNull(entry);
                        key = entry.getKey();
                        JsonElement value = entry.getValue();
                        if ((value instanceof JsonArray) && value != null) {
                            try {
                                DynamicPopView[] dynamicPopViewArr = (DynamicPopView[]) gson.fromJson(value, DynamicPopView[].class);
                                Intrinsics.checkNotNull(dynamicPopViewArr);
                                for (DynamicPopView dynamicPopView : dynamicPopViewArr) {
                                    if (dynamicPopView != null) {
                                        PopViewManagerDelegate popViewManagerDelegate = LIZ;
                                        Intrinsics.checkNotNull(key);
                                        popViewManagerDelegate.getClass();
                                        LJIILIIL(dynamicPopView, key);
                                    }
                                }
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.b.ie.popviewmanager.PopViewManagerDelegate", "convertToDynamicPopView", "java/lang/Throwable", ProfileManager.VERSION);
                                IExceptionHandlerKt.LIZIZ("convert dynamic PopView Settings", th3, false);
                            }
                        }
                        ?? aLambdaS105S1000000_7 = new ALambdaS105S1000000_7(key, 88);
                        C19527511Li.LIZ(aLambdaS105S1000000_7);
                        asJsonObject2 = aLambdaS105S1000000_7;
                    }
                }
                r4++;
            } while (r4 < 2);
            LJJIFFI = System.currentTimeMillis() - jCurrentTimeMillis;
            C19527511Li.LIZ(AFLambdaS337S0000000_39.get$arr$(268));
        }
    }

    @JvmStatic
    public static final Trigger LJIJJLI(String str) {
        if (str == null) {
            return null;
        }
        return LIZLLL.get(str);
    }

    @JvmStatic
    public static final List<String> LJII(Trigger trigger) {
        List<String> listJC;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        C11DC c11dc = LJ.get(trigger.getClass());
        if (c11dc == null || (listJC = c11dc.JC()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listJC;
    }

    public static boolean LJIIIIZZ(String interceptorId) {
        boolean z;
        Intrinsics.checkNotNullParameter(interceptorId, "interceptorId");
        PopViewManager.LIZ.getClass();
        List<String> list = PopViewManager.LIZIZ().LJIL;
        if (list != null && list.contains(interceptorId)) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    @JvmStatic
    public static final boolean LJIIJ(Trigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        C11DC c11dc = LJ.get(trigger.getClass());
        if (c11dc == null || !c11dc.isRunning()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LJIILL(InterfaceC792330Uvs scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new PopViewManagerDelegate$restartByScene$1(scene, null), 2, null);
    }

    @JvmStatic
    public static final void LJIJI(InterfaceC792330Uvs scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new PopViewManagerDelegate$stopByScene$1(scene, null), 2, null);
    }

    @JvmStatic
    public static final void LIZIZ(InterfaceC19821612aB interfaceC19821612aB) {
        Trigger trigger;
        PopViewManager.LIZ.getClass();
        if (!PopViewManager.LIZIZ().LJJ || (trigger = interfaceC19821612aB.getTrigger()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new PopViewManagerDelegate$dismissRegistry$1(trigger, interfaceC19821612aB.getId(), null), 2, null);
    }

    public static C19820912a4 LJI(String str) {
        C19820912a4 c19820912a4 = null;
        if (str == null) {
            return null;
        }
        Iterator<C19820912a4> it = LIZJ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C19820912a4 next = it.next();
            if (Intrinsics.areEqual(next.LIZIZ, str)) {
                c19820912a4 = next;
                break;
            }
        }
        return c19820912a4;
    }

    public static void LJIIL(Trigger trigger) {
        ConcurrentHashMap<Class<? super Trigger>, InterfaceC19823112aQ> concurrentHashMap = LJFF;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        try {
            InterfaceC19823112aQ interfaceC19823112aQ = concurrentHashMap.get(trigger.getClass());
            if (interfaceC19823112aQ != null) {
                interfaceC19823112aQ.onTriggerStart();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.popviewmanager.PopViewManagerDelegate", "notifyTriggerStart", "java/lang/Throwable", ProfileManager.VERSION);
            IExceptionHandlerKt.LIZIZ("notifyTriggerStart", th, true);
        }
    }

    public final List<DynamicPopView> LJFF(Trigger trigger) {
        PopViewManager.LIZ.getClass();
        if (PopViewManager.LIZIZ().LJIIJ == null) {
            return null;
        }
        if (!LJIL) {
            synchronized (this) {
                if (!LJIL) {
                    LIZ.getClass();
                    LIZLLL();
                    LJIL = true;
                }
            }
        }
        return LJJ.get(trigger.getTag());
    }

    public static boolean LJIIIZ(Trigger trigger) {
        Set setMutableSetOf = SetsKt__SetsKt.mutableSetOf(trigger);
        LJ(setMutableSetOf, trigger);
        setMutableSetOf.remove(trigger);
        ALambdaS486S0200000_13 aLambdaS486S0200000_13 = new ALambdaS486S0200000_13(setMutableSetOf, (Set<? extends Trigger>) trigger, (Trigger) 17);
        if ((setMutableSetOf instanceof Collection) && setMutableSetOf.isEmpty()) {
            return false;
        }
        Iterator it = setMutableSetOf.iterator();
        while (it.hasNext()) {
            if (((Boolean) aLambdaS486S0200000_13.invoke(it.next())).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static void LJIILJJIL(InterfaceC19821612aB interfaceC19821612aB) {
        if (interfaceC19821612aB == null) {
            return;
        }
        C19820912a4 c19820912a4 = new C19820912a4(interfaceC19821612aB);
        Iterator<C19820912a4> it = LIZJ.iterator();
        final int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(it.next().LIZIZ, interfaceC19821612aB.getId())) {
                if (i < 0 || i >= LIZJ.size()) {
                    break;
                }
                CopyOnWriteArrayList<C19820912a4> copyOnWriteArrayList = LIZJ;
                final String str = copyOnWriteArrayList.get(i).LIZIZ;
                PopViewManager popViewManager = PopViewManager.LIZ;
                popViewManager.getClass();
                if (PopViewManager.LIZIZ().LIZIZ) {
                    String name = copyOnWriteArrayList.get(i).LIZ.getClass().getName();
                    String name2 = interfaceC19821612aB.getClass().getName();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("\n                Find duplicated id in registries of PopViewManager. \n                id = ");
                    sb.append(str);
                    sb.append(", class1 = ");
                    sb.append(name);
                    sb.append(", class2 = ");
                    sb.append(name2);
                    sb.append(".\n                For detail information, you can contact PopView onCall.\n                弹窗管理器注册类中发现重复 id。\n                id = ");
                    sb.append(str);
                    sb.append(", class1 = ");
                    sb.append(name);
                    sb.append(", class2 = ");
                    sb.append(name2);
                    sb.append("。\n                ");
                    String strTrimIndent = StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
                    Intrinsics.checkNotNull(name);
                    if (name.length() > 0) {
                        Intrinsics.checkNotNull(name2);
                        if (name2.length() > 0 && !Intrinsics.areEqual(name, name2)) {
                            C19820912a4 c19820912a42 = copyOnWriteArrayList.get(i);
                            Intrinsics.checkNotNullExpressionValue(c19820912a42, "get(...)");
                            C19820912a4 c19820912a43 = c19820912a42;
                            Intrinsics.checkNotNullParameter(c19820912a43, "<this>");
                            if (!c19820912a43.LJII) {
                                IExceptionHandlerKt.LIZIZ("Find duplicated id in registries of PopViewManager", new RuntimeException(strTrimIndent), true);
                            }
                        }
                    }
                }
                C19820912a4 c19820912a44 = copyOnWriteArrayList.get(i);
                Intrinsics.checkNotNullExpressionValue(c19820912a44, "get(...)");
                C19820912a4 c19820912a45 = c19820912a44;
                Intrinsics.checkNotNullParameter(c19820912a45, "<this>");
                if (!c19820912a45.LJII) {
                    copyOnWriteArrayList.set(i, c19820912a4);
                    C19527511Li.LIZ(new Function0<String>() { // from class: com.bytedance.ies.popviewmanager.PopViewManagerDelegate$registerInner$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ String invoke() {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str);
                            sb2.append(" is already registered, remove it at ");
                            sb2.append(i);
                            sb2.append(" and re-register.");
                            return StringBuilderCache.release(sb2);
                        }
                    });
                } else {
                    String str2 = interfaceC19821612aB.getId() + " is aborted because it is the same as dynamic registry.";
                    if (C19822212aH.LIZ()) {
                        popViewManager.getClass();
                        C19527511Li.LIZIZ(PopViewManager.LIZJ(), str2);
                    }
                    C19527511Li.LIZ(new ALambdaS132S1000000_39(str2, 14));
                }
            } else {
                i++;
            }
        }
        LIZJ.add(c19820912a4);
        LIZLLL.put(interfaceC19821612aB.getTrigger().getTag(), interfaceC19821612aB.getTrigger());
    }

    public static void LJ(Set set, Trigger trigger) {
        String[] blacklistTags = trigger.getBlacklistTags();
        if (blacklistTags.length == 0) {
            return;
        }
        for (String str : blacklistTags) {
            Trigger triggerLJIJJLI = LJIJJLI(str);
            if (triggerLJIJJLI != null && set.add(triggerLJIJJLI)) {
                LIZ.getClass();
                LJ(set, triggerLJIJJLI);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJJI(C112J c112j, Trigger trigger) {
        long jLongValue;
        Long l = LJI.get(trigger.getClass());
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        C19820712a2 c19820712a2 = new C19820712a2(c112j, trigger, jLongValue, PopViewShowingManager.LJ.addAndGet(1), new ALambdaS512S0200000_39(c112j, trigger, 161));
        LJ.put(trigger.getClass(), c19820712a2);
        LJIIL(trigger);
        PopViewManager.LIZ.getClass();
        PopViewManager.LIZIZ().LJFF.execute(c19820712a2);
    }

    public static void LJIILIIL(DynamicPopView dynamicPopView, String str) {
        dynamicPopView.setFeatureId(str);
        String id = dynamicPopView.getId();
        if (id != null && id.length() != 0) {
            ConcurrentHashMap<String, DynamicPopView> concurrentHashMap = LJJI;
            DynamicPopView dynamicPopView2 = concurrentHashMap.get(id);
            if (dynamicPopView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Dynamic PopView id (");
                sb.append(id);
                sb.append(") from feature (");
                sb.append(str);
                sb.append(") is aborted because it is the same as the one from feature ");
                sb.append(dynamicPopView2.getFeatureId());
                String strRelease = StringBuilderCache.release(sb);
                C19527511Li.LIZ(new ALambdaS132S1000000_39(strRelease, 13));
                PopViewManager popViewManager = PopViewManager.LIZ;
                popViewManager.getClass();
                if (PopViewManager.LIZIZ().LIZIZ) {
                    popViewManager.getClass();
                    C19527511Li.LIZIZ(PopViewManager.LIZJ(), strRelease);
                    return;
                }
                return;
            }
            concurrentHashMap.put(id, dynamicPopView);
            String trigger = dynamicPopView.getTrigger();
            if (trigger == null || trigger.length() == 0) {
                return;
            }
            ConcurrentHashMap<String, List<DynamicPopView>> concurrentHashMap2 = LJJ;
            List<DynamicPopView> arrayList = concurrentHashMap2.get(trigger);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(dynamicPopView);
            concurrentHashMap2.put(trigger, arrayList);
            return;
        }
        C19527511Li.LIZ(new ALambdaS870S0100000_39(dynamicPopView, 422));
    }

    public static void LJIJ(C112J c112j, Trigger trigger) {
        PopViewManager.LIZ.getClass();
        if (PopViewManager.LIZIZ().LJIILLIIL) {
            if (LJIIJ(trigger)) {
                C19527511Li.LIZ(new ALambdaS858S0100000_27(trigger, 18));
                if (((Boolean) PopViewAddTriggerInterceptNotificationExp.LIZ.getValue()).booleanValue()) {
                    ConcurrentHashMap<Class<? super Trigger>, InterfaceC19823112aQ> concurrentHashMap = LJFF;
                    if (!concurrentHashMap.isEmpty()) {
                        try {
                            LJIIJJI(trigger, concurrentHashMap.get(trigger.getClass()), C11DP.LIZJ);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.popviewmanager.PopViewManagerDelegate", "canTriggerStartWithBlackList", "java/lang/Throwable", ProfileManager.VERSION);
                            IExceptionHandlerKt.LIZIZ("canTriggerStartWithBlackList", th, true);
                        }
                    }
                }
            } else {
                ConcurrentHashMap<Trigger, C112J> concurrentHashMap2 = LJIIIIZZ;
                if (concurrentHashMap2.get(trigger) != null) {
                    concurrentHashMap2.put(trigger, c112j);
                    C19527511Li.LIZ(new ALambdaS844S0100000_13(trigger, 37));
                } else if (LJIIIZ(trigger)) {
                    concurrentHashMap2.put(trigger, c112j);
                    C19527511Li.LIZ(new ALambdaS844S0100000_13(trigger, 38));
                } else {
                    C19527511Li.LIZ(new ALambdaS844S0100000_13(trigger, 39));
                    LJJI(c112j, trigger);
                }
            }
        } else if (LJIIJ(trigger)) {
            C19527511Li.LIZ(new ALambdaS858S0100000_27(trigger, 17));
            if (((Boolean) PopViewAddTriggerInterceptNotificationExp.LIZ.getValue()).booleanValue()) {
                ConcurrentHashMap<Class<? super Trigger>, InterfaceC19823112aQ> concurrentHashMap3 = LJFF;
                if (!concurrentHashMap3.isEmpty()) {
                    try {
                        LJIIJJI(trigger, concurrentHashMap3.get(trigger.getClass()), C11DP.LIZJ);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.popviewmanager.PopViewManagerDelegate", "canTriggerStart", "java/lang/Throwable", ProfileManager.VERSION);
                        IExceptionHandlerKt.LIZIZ("canTriggerStart", th2, true);
                    }
                }
            }
        } else {
            C19527511Li.LIZ(new ALambdaS844S0100000_13(trigger, 36));
            LJJI(c112j, trigger);
        }
        PopViewManager.LIZ.getClass();
        if (PopViewManager.LIZIZ().LJJI && C19822212aH.LIZ()) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PopViewManagerDelegate$startTrigger$1(c112j, null), 2, null);
        }
        PopViewMobRepoHelper.LIZ.getClass();
        PopViewMobRepoHelper.LIZJ();
    }

    public static void LJIIJJI(Trigger trigger, InterfaceC19823112aQ interfaceC19823112aQ, AbstractC19822712aM abstractC19822712aM) {
        long jLongValue;
        if (interfaceC19823112aQ != null) {
            try {
                interfaceC19823112aQ.onTriggerEnd(abstractC19822712aM);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.popviewmanager.PopViewManagerDelegate", "notifyTriggerIntercept", "java/lang/Throwable", ProfileManager.VERSION);
                IExceptionHandlerKt.LIZIZ("notifyTriggerIntercept", th, true);
                return;
            }
        }
        Long lRemove = LJI.remove(trigger.getClass());
        if (lRemove != null) {
            jLongValue = lRemove.longValue();
        } else {
            jLongValue = 0;
        }
        MobHelper.LIZ.getClass();
        MobHelper.LJIIJ(jLongValue, trigger, abstractC19822712aM, null, -1L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIZILJ(C112J c112j, ForceTrigger forceTrigger, AbstractC792370Uvw abstractC792370Uvw) {
        C19527511Li.LIZ(new ALambdaS870S0100000_39(forceTrigger, 423));
        CForcePopViewManagerTask cForcePopViewManagerTask = new CForcePopViewManagerTask(forceTrigger, c112j, forceTrigger.registry(), abstractC792370Uvw);
        ConcurrentHashMap<Class<? super Trigger>, C11DC> concurrentHashMap = LJ;
        Intrinsics.checkNotNull(forceTrigger, "null cannot be cast to non-null type com.bytedance.ies.popviewmanager.Trigger");
        concurrentHashMap.put(forceTrigger.getClass(), cForcePopViewManagerTask);
        LJIIL(forceTrigger);
        cForcePopViewManagerTask.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final boolean LJJ(C112J context, final ForceTrigger trigger, InterfaceC19823112aQ interfaceC19823112aQ) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (LJIIJ(trigger)) {
            C19527511Li.LIZ(new ALambdaS858S0100000_27(trigger, 20));
            PopViewManagerDelegate popViewManagerDelegate = LIZ;
            C11DP c11dp = C11DP.LIZJ;
            popViewManagerDelegate.getClass();
            LJIIJJI(trigger, interfaceC19823112aQ, c11dp);
            return false;
        }
        final Lifecycle lifecycle = context.LIZIZ.getLifecycle();
        if (lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            AbstractC792370Uvw abstractC792370Uvw = new AbstractC792370Uvw() { // from class: com.bytedance.ies.popviewmanager.PopViewManagerDelegate$triggerForce$observer$1
                @Override // X.AbstractC792370Uvw, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // X.AbstractC792370Uvw
                public final void LIZ() {
                    ConcurrentHashMap<Class<? super Trigger>, C11DC> concurrentHashMap = PopViewManagerDelegate.LJ;
                    ForceTrigger forceTrigger = trigger;
                    Intrinsics.checkNotNull(forceTrigger, "null cannot be cast to non-null type com.bytedance.ies.popviewmanager.Trigger");
                    C11DC c11dc = concurrentHashMap.get(forceTrigger.getClass());
                    if (c11dc != null) {
                        C19527511Li.LIZ(new ALambdaS850S0100000_19(trigger, 65));
                        PopViewManager.LIZ.getClass();
                        if (PopViewManager.LIZIZ().LJJ) {
                            c11dc.aG(C792360Uvv.LIZJ);
                        }
                        c11dc.T8(C792360Uvv.LIZJ);
                    }
                    PopViewManagerDelegate popViewManagerDelegate2 = PopViewManagerDelegate.LIZ;
                    ForceTrigger forceTrigger2 = trigger;
                    C792360Uvv c792360Uvv = C792360Uvv.LIZJ;
                    popViewManagerDelegate2.getClass();
                    PopViewManagerDelegate.LJIJJ(forceTrigger2, false, c792360Uvv);
                    lifecycle.removeObserver(this);
                }
            };
            lifecycle.addObserver(abstractC792370Uvw);
            LIZLLL.put(trigger.getTag(), trigger);
            if (interfaceC19823112aQ != null) {
                LJFF.put(trigger.getClass(), interfaceC19823112aQ);
            }
            LIZ.getClass();
            LJIIZILJ(context, trigger, abstractC792370Uvw);
            return true;
        }
        PopViewManagerDelegate popViewManagerDelegate2 = LIZ;
        C11DO c11do = C11DO.LIZJ;
        popViewManagerDelegate2.getClass();
        LJIIJJI(trigger, interfaceC19823112aQ, c11do);
        return false;
    }

    public static void LJIJJ(Trigger trigger, boolean z, AbstractC19822712aM endReason) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(endReason, "endReason");
        C11DC c11dcRemove = LJ.remove(trigger.getClass());
        if (c11dcRemove != null) {
            LIZ.getClass();
            c11dcRemove.PM();
            Long lRemove = LJI.remove(trigger.getClass());
            if (lRemove != null) {
                jLongValue = lRemove.longValue();
            } else {
                jLongValue = 0;
            }
            MobHelper mobHelper = MobHelper.LIZ;
            C548940LYb c548940LYbFJ = c11dcRemove.fJ();
            long jTm = c11dcRemove.Tm();
            mobHelper.getClass();
            MobHelper.LJIIJ(jLongValue, trigger, endReason, c548940LYbFJ, jTm);
            ConcurrentHashMap<Class<? super Trigger>, InterfaceC19823112aQ> concurrentHashMap = LJFF;
            if (!concurrentHashMap.isEmpty()) {
                try {
                    InterfaceC19823112aQ interfaceC19823112aQRemove = concurrentHashMap.remove(trigger.getClass());
                    if (interfaceC19823112aQRemove != null) {
                        interfaceC19823112aQRemove.onTriggerEnd(endReason);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.popviewmanager.PopViewManagerDelegate", "notifyTriggerStop", "java/lang/Throwable", ProfileManager.VERSION);
                    IExceptionHandlerKt.LIZIZ("notifyTriggerEnd", th, true);
                }
            }
            PopViewManager.LIZ.getClass();
            if (PopViewManager.LIZIZ().LJIILLIIL && z) {
                LIZ.getClass();
                if (!LJIILLIIL.get() && (!LJIIIIZZ.isEmpty())) {
                    Job job = LJIILIIL;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(LJIIJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PopViewManagerDelegate$triggerNext$1(null), 2, null);
                    jobLaunch$default.invokeOnCompletion(AFLambdaS397S0000000_39.get$arr$(185));
                    LJIILIIL = jobLaunch$default;
                }
            }
        }
        if (C19822212aH.LIZ()) {
            LJIIJ.remove(trigger);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LJIL(final C112J context, final Trigger trigger, final InterfaceC19823112aQ interfaceC19823112aQ) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        LIZ.getClass();
        ConcurrentHashMap<Class<? super Trigger>, Long> concurrentHashMap = LJI;
        if (!concurrentHashMap.contains(trigger)) {
            concurrentHashMap.put(trigger.getClass(), Long.valueOf(System.currentTimeMillis()));
        }
        if (!LJIIZILJ) {
            ((ArrayList) LJIJJLI).add(new Runnable() { // from class: X.11FD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PopViewManagerDelegate.LJIL(context, trigger, interfaceC19823112aQ);
                }
            });
            PopViewManager.LIZ.getClass();
            PopViewManager.LIZIZ().LJFF.execute(C11EJ.a);
            return;
        }
        PopViewManager.LIZ.getClass();
        List<InterfaceC1271790j5i> list = PopViewManager.LIZIZ().LJIJJ;
        if (list != null) {
            for (InterfaceC1271790j5i interfaceC1271790j5i : list) {
                PopViewManagerDelegate popViewManagerDelegate = LIZ;
                String id = interfaceC1271790j5i.getId();
                popViewManagerDelegate.getClass();
                if (LJIIIIZZ(id)) {
                    interfaceC1271790j5i.LIZJ(context, trigger);
                }
            }
        }
        LIZ.getClass();
        if (LJIILLIIL.get()) {
            C19527511Li.LIZ(new ALambdaS844S0100000_13(trigger, 41));
            LJIIJJI(trigger, interfaceC19823112aQ, C792340Uvt.LIZJ);
            return;
        }
        if (LJIIJ(trigger)) {
            C19527511Li.LIZ(new ALambdaS858S0100000_27(trigger, 19));
            LJIIJJI(trigger, interfaceC19823112aQ, C11DP.LIZJ);
            return;
        }
        if (interfaceC19823112aQ != null) {
            LJFF.put(trigger.getClass(), interfaceC19823112aQ);
        }
        PopViewManager.LIZ.getClass();
        if (PopViewManager.LIZIZ().LIZIZ) {
            LJII.put(trigger, context);
        }
        final Lifecycle lifecycle = context.LIZIZ.getLifecycle();
        lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Uvu
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                C11DC c11dc = PopViewManagerDelegate.LJ.get(trigger.getClass());
                if (c11dc != null) {
                    PopViewManager.LIZ.getClass();
                    if (PopViewManager.LIZIZ().LJJ) {
                        c11dc.aG(C792360Uvv.LIZJ);
                    }
                    c11dc.T8(C792360Uvv.LIZJ);
                }
                PopViewManagerDelegate.LJIIIIZZ.remove(trigger);
                PopViewManagerDelegate popViewManagerDelegate2 = PopViewManagerDelegate.LIZ;
                Trigger trigger2 = trigger;
                C792360Uvv c792360Uvv = C792360Uvv.LIZJ;
                popViewManagerDelegate2.getClass();
                PopViewManagerDelegate.LJIJJ(trigger2, true, c792360Uvv);
                PopViewManagerDelegate.LJII.remove(trigger);
                lifecycle.removeObserver(this);
            }
        });
        if (lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            LJIJ(context, trigger);
        } else {
            if (!lifecycle.getCurrentState().isAtLeast(Lifecycle.State.INITIALIZED)) {
                return;
            }
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0LXT
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    } else if (event == Lifecycle.Event.ON_START) {
                        onStart();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    lifecycle.removeObserver(this);
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_START)
                public final void onStart() {
                    PopViewManagerDelegate popViewManagerDelegate2 = PopViewManagerDelegate.LIZ;
                    C112J c112j = context;
                    Trigger trigger2 = trigger;
                    popViewManagerDelegate2.getClass();
                    PopViewManagerDelegate.LJIJ(c112j, trigger2);
                    lifecycle.removeObserver(this);
                }
            });
        }
    }

    public static void LJIILLIIL(Context context, String message, String id, boolean z) {
        String str;
        String str2;
        if (z) {
            str = "self";
        } else {
            str = "other";
        }
        if (z) {
            str2 = "弹窗遗漏消失事件警告";
        } else {
            str2 = "弹窗被阻塞警告";
        }
        boolean z2 = false;
        Set<String> stringSet = null;
        if (context != null) {
            stringSet = KevaSpAopHook.getSharedPreferences(context, "pop_view_report_repo", 0).getStringSet("custom_task_dismiss_check_key", null);
        }
        PopViewManager.LIZ.getClass();
        if (!PopViewManager.LIZIZ().LJJIIZ || (stringSet != null && stringSet.contains(id))) {
            C19527511Li.LIZ(new ALambdaS105S1000000_7(id, 89));
        } else {
            BuildersKt__Builders_commonKt.launch$default(LJIIJJI, Dispatchers.getMain(), null, new PopViewManagerDelegate$showDismissCheckDialog$isShowDialog$2(context, str2, message, id, stringSet, null), 2, null);
            z2 = true;
        }
        if (PopViewManager.LIZIZ().LJJIIJZLJL) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(message, "message");
            InterfaceC19819212Zn interfaceC19819212Zn = PopViewManager.LIZIZ().LJIIIIZZ;
            if (interfaceC19819212Zn != null) {
                interfaceC19819212Zn.uploadCustomTaskDismissCheck(id, str, message, z2);
            }
        }
    }
}

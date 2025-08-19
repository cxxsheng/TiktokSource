package com.ss.android.ugc.aweme.playlet.mob;

import X.C1697090u9g;
import X.InterfaceC1697150u9m;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.entertainment.mob.spi.IEntertainApiMobService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Stack;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use MobStackTracker/use EntertainmentMobHelper.kt")
/* loaded from: classes28.dex */
public final class MobTracker {
    public static final MobTracker INSTANCE = new MobTracker();
    public static final Stack<InterfaceC1697150u9m> LIZ = new Stack<>();

    public static InterfaceC1697150u9m LJFF() {
        if (MobExp.LIZ()) {
            return C1697090u9g.LJI();
        }
        Stack<InterfaceC1697150u9m> stack = LIZ;
        if (stack.empty()) {
            return null;
        }
        return stack.peek();
    }

    public static void LIZIZ(InterfaceC1697150u9m context) {
        IEntertainApiMobService iEntertainApiMobService;
        Intrinsics.checkNotNullParameter(context, "context");
        if (MobExp.LIZ()) {
            ServiceManager serviceManager = ServiceManager.get();
            if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
                iEntertainApiMobService.LJIJJLI(context);
                return;
            }
            return;
        }
        LIZ.push(context);
    }

    public final void removeMobContext(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (MobExp.LIZ()) {
            C1697090u9g.LJJII(eventType);
            return;
        }
        Stack<InterfaceC1697150u9m> stack = LIZ;
        ListIterator<InterfaceC1697150u9m> listIterator = stack.listIterator(stack.size());
        while (listIterator.hasPrevious()) {
            InterfaceC1697150u9m interfaceC1697150u9mPrevious = listIterator.previous();
            if (Intrinsics.areEqual(interfaceC1697150u9mPrevious.key(), eventType)) {
                if (interfaceC1697150u9mPrevious != null) {
                    LIZ.remove(interfaceC1697150u9mPrevious);
                    return;
                }
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJ(String eventType) {
        String strKey;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (MobExp.LIZ()) {
            return C1697090u9g.LJFF(eventType);
        }
        Stack<InterfaceC1697150u9m> stack = LIZ;
        if (stack.empty()) {
            return false;
        }
        InterfaceC1697150u9m interfaceC1697150u9mPeek = stack.peek();
        if (interfaceC1697150u9mPeek != null) {
            strKey = interfaceC1697150u9mPeek.key();
        } else {
            strKey = null;
        }
        if (Intrinsics.areEqual(eventType, strKey)) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : stack) {
            if (Intrinsics.areEqual(((InterfaceC1697150u9m) obj).key(), eventType)) {
                arrayList.add(obj);
            }
        }
        Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) arrayList);
        if (objLastOrNull == null) {
            return false;
        }
        Stack<InterfaceC1697150u9m> stack2 = LIZ;
        stack2.remove(objLastOrNull);
        stack2.push(objLastOrNull);
        return true;
    }

    public static InterfaceC1697150u9m LJIIIIZZ(String scene) {
        IEntertainApiMobService iEntertainApiMobService;
        Intrinsics.checkNotNullParameter(scene, "scene");
        InterfaceC1697150u9m interfaceC1697150u9m = null;
        if (MobExp.LIZ()) {
            ServiceManager serviceManager = ServiceManager.get();
            if (serviceManager == null || (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) == null) {
                return null;
            }
            return iEntertainApiMobService.LIZJ(scene);
        }
        Stack<InterfaceC1697150u9m> stack = LIZ;
        ListIterator<InterfaceC1697150u9m> listIterator = stack.listIterator(stack.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            InterfaceC1697150u9m interfaceC1697150u9mPrevious = listIterator.previous();
            if (Intrinsics.areEqual(interfaceC1697150u9mPrevious.key(), scene)) {
                interfaceC1697150u9m = interfaceC1697150u9mPrevious;
                break;
            }
        }
        return interfaceC1697150u9m;
    }

    public static void LJIIJJI(String scene, String key) {
        InterfaceC1697150u9m interfaceC1697150u9mPrevious;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(key, "key");
        if (MobExp.LIZ()) {
            C1697090u9g.LJIJJLI(scene, key);
            return;
        }
        Stack<InterfaceC1697150u9m> stack = LIZ;
        ListIterator<InterfaceC1697150u9m> listIterator = stack.listIterator(stack.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                interfaceC1697150u9mPrevious = listIterator.previous();
                if (Intrinsics.areEqual(interfaceC1697150u9mPrevious.key(), scene)) {
                    break;
                }
            } else {
                interfaceC1697150u9mPrevious = null;
                break;
            }
        }
        InterfaceC1697150u9m interfaceC1697150u9m = interfaceC1697150u9mPrevious;
        if (interfaceC1697150u9m != null) {
            interfaceC1697150u9m.LIZ(key);
        }
    }

    public static String LJI(String str, String key) {
        InterfaceC1697150u9m interfaceC1697150u9mPrevious;
        IEntertainApiMobService iEntertainApiMobService;
        Intrinsics.checkNotNullParameter(key, "key");
        if (MobExp.LIZ()) {
            ServiceManager serviceManager = ServiceManager.get();
            if (serviceManager == null || (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) == null) {
                return null;
            }
            return iEntertainApiMobService.LJI(str, key);
        }
        Stack<InterfaceC1697150u9m> stack = LIZ;
        ListIterator<InterfaceC1697150u9m> listIterator = stack.listIterator(stack.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                interfaceC1697150u9mPrevious = listIterator.previous();
                if (Intrinsics.areEqual(interfaceC1697150u9mPrevious.key(), str)) {
                    break;
                }
            } else {
                interfaceC1697150u9mPrevious = null;
                break;
            }
        }
        InterfaceC1697150u9m interfaceC1697150u9m = interfaceC1697150u9mPrevious;
        if (interfaceC1697150u9m == null) {
            return null;
        }
        return interfaceC1697150u9m.getExtraParams(key);
    }

    public static InterfaceC1697150u9m LJIIIZ(String eventType, Function1 createFirstAction) {
        IEntertainApiMobService iEntertainApiMobService;
        InterfaceC1697150u9m interfaceC1697150u9mLJFF;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(createFirstAction, "createFirstAction");
        if (MobExp.LIZ()) {
            ServiceManager serviceManager = ServiceManager.get();
            if (serviceManager == null || (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) == null || (interfaceC1697150u9mLJFF = iEntertainApiMobService.LJFF(eventType, createFirstAction)) == null) {
                return new SeriesMobParams(eventType);
            }
            return interfaceC1697150u9mLJFF;
        }
        InterfaceC1697150u9m interfaceC1697150u9mLJFF2 = LJFF();
        if (interfaceC1697150u9mLJFF2 == null) {
            return (InterfaceC1697150u9m) createFirstAction.invoke(eventType);
        }
        InterfaceC1697150u9m interfaceC1697150u9mLJI = interfaceC1697150u9mLJFF2.LJI(eventType);
        LIZIZ(interfaceC1697150u9mLJI);
        return interfaceC1697150u9mLJI;
    }

    public static void LJIIJ(String scene, String key) {
        InterfaceC1697150u9m interfaceC1697150u9mPrevious;
        IEntertainApiMobService iEntertainApiMobService;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(key, "key");
        if (MobExp.LIZ()) {
            ServiceManager serviceManager = ServiceManager.get();
            if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
                iEntertainApiMobService.LJIIJ(scene, key);
                return;
            }
            return;
        }
        Stack<InterfaceC1697150u9m> stack = LIZ;
        ListIterator<InterfaceC1697150u9m> listIterator = stack.listIterator(stack.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                interfaceC1697150u9mPrevious = listIterator.previous();
                if (Intrinsics.areEqual(interfaceC1697150u9mPrevious.key(), scene)) {
                    break;
                }
            } else {
                interfaceC1697150u9mPrevious = null;
                break;
            }
        }
        InterfaceC1697150u9m interfaceC1697150u9m = interfaceC1697150u9mPrevious;
        if (interfaceC1697150u9m != null) {
            interfaceC1697150u9m.LJIJJLI(key);
        }
    }

    public static void LIZJ(String scene, String key, String str) {
        InterfaceC1697150u9m interfaceC1697150u9mPrevious;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(key, "key");
        if (MobExp.LIZ()) {
            C1697090u9g.LIZ(scene, key, str);
            return;
        }
        Stack<InterfaceC1697150u9m> stack = LIZ;
        ListIterator<InterfaceC1697150u9m> listIterator = stack.listIterator(stack.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                interfaceC1697150u9mPrevious = listIterator.previous();
                if (Intrinsics.areEqual(interfaceC1697150u9mPrevious.key(), scene)) {
                    break;
                }
            } else {
                interfaceC1697150u9mPrevious = null;
                break;
            }
        }
        InterfaceC1697150u9m interfaceC1697150u9m = interfaceC1697150u9mPrevious;
        if (interfaceC1697150u9m != null) {
            interfaceC1697150u9m.LJIJI(key, str);
        }
    }

    public static void LIZ(String scene, String key, String str) {
        InterfaceC1697150u9m interfaceC1697150u9mPrevious;
        IEntertainApiMobService iEntertainApiMobService;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(key, "key");
        if (MobExp.LIZ()) {
            ServiceManager serviceManager = ServiceManager.get();
            if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
                iEntertainApiMobService.LJIJJ(scene, key, str);
                return;
            }
            return;
        }
        Stack<InterfaceC1697150u9m> stack = LIZ;
        ListIterator<InterfaceC1697150u9m> listIterator = stack.listIterator(stack.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                interfaceC1697150u9mPrevious = listIterator.previous();
                if (Intrinsics.areEqual(interfaceC1697150u9mPrevious.key(), scene)) {
                    break;
                }
            } else {
                interfaceC1697150u9mPrevious = null;
                break;
            }
        }
        InterfaceC1697150u9m interfaceC1697150u9m = interfaceC1697150u9mPrevious;
        if (interfaceC1697150u9m != null) {
            interfaceC1697150u9m.LJJ(key, str);
        }
    }

    @Deprecated(message = "建议使用拦截器替换")
    public static void LIZLLL(String scene, String key, String value) {
        InterfaceC1697150u9m interfaceC1697150u9mPrevious;
        IEntertainApiMobService iEntertainApiMobService;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (MobExp.LIZ()) {
            ServiceManager serviceManager = ServiceManager.get();
            if (serviceManager != null && (iEntertainApiMobService = (IEntertainApiMobService) serviceManager.getService(IEntertainApiMobService.class)) != null) {
                iEntertainApiMobService.LJIJJ(scene, key, value);
                return;
            }
            return;
        }
        Stack<InterfaceC1697150u9m> stack = LIZ;
        ListIterator<InterfaceC1697150u9m> listIterator = stack.listIterator(stack.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                interfaceC1697150u9mPrevious = listIterator.previous();
                if (Intrinsics.areEqual(interfaceC1697150u9mPrevious.key(), scene)) {
                    break;
                }
            } else {
                interfaceC1697150u9mPrevious = null;
                break;
            }
        }
        InterfaceC1697150u9m interfaceC1697150u9m = interfaceC1697150u9mPrevious;
        if (interfaceC1697150u9m != null) {
            interfaceC1697150u9m.LJIIJJI(key, value);
        }
    }

    public static Map LJII(Aweme aweme, String str, boolean z) {
        String str2;
        InterfaceC1697150u9m interfaceC1697150u9mPrevious;
        Map<String, String> mapLJIIL;
        if (MobExp.LIZ()) {
            return C1697090u9g.LJII(str, "old tracker", null, aweme, CollectionsKt__CollectionsKt.emptyList(), Boolean.valueOf(z));
        }
        Stack<InterfaceC1697150u9m> stack = LIZ;
        ListIterator<InterfaceC1697150u9m> listIterator = stack.listIterator(stack.size());
        while (true) {
            str2 = null;
            if (listIterator.hasPrevious()) {
                interfaceC1697150u9mPrevious = listIterator.previous();
                if (Intrinsics.areEqual(interfaceC1697150u9mPrevious.key(), str)) {
                    break;
                }
            } else {
                interfaceC1697150u9mPrevious = null;
                break;
            }
        }
        InterfaceC1697150u9m interfaceC1697150u9m = interfaceC1697150u9mPrevious;
        if (interfaceC1697150u9m == null || (mapLJIIL = interfaceC1697150u9m.LJIIL(z, false)) == null) {
            return null;
        }
        Map mutableMap = MapsKt__MapsKt.toMutableMap(mapLJIIL);
        if (mutableMap != null) {
            INSTANCE.getClass();
            PlayletCenterSourceHolder.INSTANCE.getClass();
            HashMap mapLIZIZ = PlayletCenterSourceHolder.LIZIZ();
            if (mapLIZIZ != null) {
                str2 = (String) mapLIZIZ.get("first_page");
            }
            if (TextUtils.isEmpty(str2)) {
                mutableMap.remove("is_barge_in_playlet");
            }
            String strLJI = LJI(str, "__temp_from_playlet_id");
            String str3 = "";
            if (strLJI == null) {
                strLJI = "";
            }
            String strLJI2 = LJI(str, "__current_playlet_id");
            if (strLJI2 != null) {
                str3 = strLJI2;
            }
            if (!TextUtils.equals(strLJI, str3)) {
                mutableMap.remove("is_barge_in_playlet");
            }
        }
        return mutableMap;
    }
}

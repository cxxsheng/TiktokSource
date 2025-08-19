package com.bytedance.nita;

import X.C12ZZ;
import X.C1300930jqi;
import X.C1672450tVw;
import X.C1F6Q;
import X.C1F6S;
import X.C1F6T;
import X.C1F6X;
import X.C2305491F6a;
import X.C2305511F6c;
import X.C2305521F6d;
import X.C2305551F6g;
import X.C2305571F6i;
import X.C934160aJ9;
import X.InterfaceC2305591F6k;
import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.INitaConfigService;
import com.bytedance.nita.api.INitaMonitor;
import com.bytedance.nita.api.INitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.exception.NitaViewNotFindException;
import com.bytedance.nita.view.NitaFullInflaterFactory;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.services.NitaConfigServiceImpl;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public final class Nita {
    public static final Nita INSTANCE;
    public static final /* synthetic */ KProperty[] LIZ;
    public static final C2305551F6g LIZIZ;
    public static final C2305511F6c LIZJ;
    public static final C2305491F6a LIZLLL;
    public static final C2305521F6d LJ;
    public static volatile boolean LJFF;

    public static INitaMonitor LJIIIZ() {
        C2305511F6c c2305511F6c = LIZJ;
        KProperty[] kPropertyArr = LIZ;
        return (INitaMonitor) c2305511F6c.LIZ();
    }

    public static void LIZLLL() {
        C1F6T.z.getClass();
        C1F6T.s.clear();
    }

    public static Context LJI() {
        C2305551F6g c2305551F6g = LIZIZ;
        KProperty[] kPropertyArr = LIZ;
        Context context = (Context) c2305551F6g.LIZ();
        if (context != null) {
            return context;
        }
        throw new IllegalArgumentException("can't use the non context, please check ");
    }

    public static boolean LJII() {
        boolean zBooleanValue;
        C2305491F6a c2305491F6a = LIZLLL;
        KProperty[] kPropertyArr = LIZ;
        Boolean bool = (Boolean) c2305491F6a.LIZ();
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue).booleanValue();
    }

    public static InterfaceC2305591F6k LJIIJ() {
        C2305521F6d c2305521F6d = LJ;
        KProperty[] kPropertyArr = LIZ;
        InterfaceC2305591F6k interfaceC2305591F6k = (InterfaceC2305591F6k) c2305521F6d.LIZ();
        if (interfaceC2305591F6k == null) {
            return new InterfaceC2305591F6k() { // from class: X.1F6l
                @Override // X.InterfaceC2305591F6k
                public final boolean enable() {
                    return false;
                }

                @Override // X.InterfaceC2305591F6k
                public final boolean intercept(String str, Context context) {
                    return true;
                }
            };
        }
        return interfaceC2305591F6k;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.1F6g] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.1F6c] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.1F6a] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.1F6d] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(Nita.class), "context", "getContext$core_release()Landroid/content/Context;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(Nita.class), "nitaInflateMonitor", "getNitaInflateMonitor$core_release()Lcom/bytedance/nita/api/INitaMonitor;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(Nita.class), "debug", "getDebug()Z");
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(Nita.class), "viewTagInterceptor", "getViewTagInterceptor$core_release()Lcom/bytedance/nita/api/INitaViewTagInterceptor;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        LIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4};
        INSTANCE = new Nita();
        LIZIZ = new C1F6Q<Object, Context>() { // from class: X.1F6g
            @Override // X.C1F6Q
            public final Context LIZIZ() {
                INitaConfigService iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin = NitaConfigServiceImpl.createINitaConfigServicebyMonsterPlugin(false);
                if (iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin != null) {
                    return iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin.getContext();
                }
                return null;
            }
        };
        LIZJ = new C1F6Q<Object, INitaMonitor>() { // from class: X.1F6c
            @Override // X.C1F6Q
            public final INitaMonitor LIZIZ() {
                INitaConfigService iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin = NitaConfigServiceImpl.createINitaConfigServicebyMonsterPlugin(false);
                if (iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin != null) {
                    return iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin.getNitaMonitor();
                }
                return null;
            }
        };
        LIZLLL = new C1F6Q<Object, Boolean>() { // from class: X.1F6a
            @Override // X.C1F6Q
            public final Boolean LIZIZ() {
                Boolean debug;
                boolean zBooleanValue = false;
                INitaConfigService iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin = NitaConfigServiceImpl.createINitaConfigServicebyMonsterPlugin(false);
                if (iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin != null && (debug = iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin.getDebug()) != null) {
                    zBooleanValue = debug.booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            }
        };
        LJ = new C1F6Q<Object, InterfaceC2305591F6k>() { // from class: X.1F6d
            @Override // X.C1F6Q
            public final InterfaceC2305591F6k LIZIZ() {
                INitaConfigService iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin = NitaConfigServiceImpl.createINitaConfigServicebyMonsterPlugin(false);
                if (iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin != null) {
                    return iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin.getViewTagInterceptor();
                }
                return null;
            }
        };
    }

    public final void LJIILJJIL(String str) {
        preCreateView(str, 1, null);
    }

    public static void LJIIZILJ(String str) {
        C1F6X c1f6x = C1F6X.LIZIZ;
        if ((C2305571F6i.LIZ() & 2) != 0) {
            C1F6X.LIZ.remove(str);
        } else {
            synchronized (c1f6x) {
                C1F6X.LIZ.remove(str);
            }
        }
    }

    public final <T extends INitaView> T getNitaView(String str) {
        T t2 = (T) C1F6X.LIZ.get(str);
        if (t2 != null) {
            return t2;
        }
        throw new NitaViewNotFindException(str);
    }

    public final Nita addNitaView(INitaView iNitaView) {
        C1F6X c1f6x = C1F6X.LIZIZ;
        if ((C2305571F6i.LIZ() & 2) != 0) {
            C1F6X.LIZ.put(iNitaView.viewTag(), iNitaView);
            return this;
        }
        synchronized (c1f6x) {
            C1F6X.LIZ.put(iNitaView.viewTag(), iNitaView);
        }
        return this;
    }

    public final boolean hasNitaView(String str) {
        boolean z;
        C1F6X c1f6x = C1F6X.LIZIZ;
        if ((C2305571F6i.LIZ() & 2) != 0) {
            return C1F6X.LIZ.containsKey(str);
        }
        synchronized (c1f6x) {
            if (C1F6X.LIZ.get(str) == null) {
                z = false;
            } else {
                z = true;
            }
        }
        return z;
    }

    public final Nita LJIILIIL(int i, String str) {
        preCreateView(str, i, null);
        return this;
    }

    public static void LJ(Context context, String str) {
        C1F6T.z.getClass();
        C1F6T.LJIIJ(context, str);
    }

    public static void LJIILLIIL(int i, String str, View view) {
        C1F6T c1f6t = C1F6T.z;
        c1f6t.getClass();
        INitaView iNitaView = C1F6X.LIZ.get(str);
        if (iNitaView != null) {
            c1f6t.LJIIIIZZ(view, iNitaView, i);
            return;
        }
        throw new NitaViewNotFindException(str);
    }

    public static int LIZIZ(String str, int i, Context context) {
        List<View> list;
        C1F6T c1f6t = C1F6T.z;
        c1f6t.getClass();
        HashMap<Integer, SparseArray<List<View>>> map = C1F6T.s.get(str);
        int size = 0;
        if (map != null) {
            synchronized (map) {
                SparseArray<List<View>> sparseArray = map.get(Integer.valueOf(c1f6t.LJIIL(context, str, false)));
                if (sparseArray != null && (list = sparseArray.get(i)) != null) {
                    size = list.size();
                }
            }
        }
        return size;
    }

    public static boolean LJIIJJI(int i, Context context, String str) {
        List<View> list;
        C1F6T c1f6t = C1F6T.z;
        c1f6t.getClass();
        HashMap<Integer, SparseArray<List<View>>> map = C1F6T.s.get(str);
        boolean z = false;
        if (map != null) {
            synchronized (map) {
                SparseArray<List<View>> sparseArray = map.get(Integer.valueOf(c1f6t.LJIIL(context, str, false)));
                if (sparseArray != null && (list = sparseArray.get(i)) != null) {
                    if (list.size() != 0) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public final Nita preCreateView(String str, int i, Context context) {
        INitaConfigService iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin = NitaConfigServiceImpl.createINitaConfigServicebyMonsterPlugin(false);
        if ((iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin == null || !iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin.disablePreCreate()) && !LJFF) {
            if (!LJIIJ().enable() || (LJIIJ().enable() && LJIIJ().intercept(str, context))) {
                INitaView iNitaView = C1F6X.LIZ.get(str);
                if (iNitaView != null) {
                    if (context == null) {
                        if (iNitaView.theme() != 0) {
                            INSTANCE.getClass();
                            context = new C12ZZ(LJI(), iNitaView.theme());
                        } else {
                            INSTANCE.getClass();
                            context = new C12ZZ(LJI());
                        }
                    }
                    C1F6S c1f6s = C934160aJ9.LIZ.get(iNitaView.schdulerType());
                    if (c1f6s == null) {
                        Intrinsics.throwNpe();
                    }
                    C1F6S c1f6s2 = c1f6s;
                    if ((C2305571F6i.LIZ() & 16) != 0) {
                        c1f6s2.LIZJ(iNitaView.viewTag());
                    }
                    c1f6s2.LIZ(i, context, iNitaView);
                    return this;
                }
                throw new NitaViewNotFindException(str);
            }
            return this;
        }
        return this;
    }

    public static View LJIIIIZZ(int i, Activity activity, String str, Function0 function0) {
        INitaView nitaView;
        if ((C2305571F6i.LIZ() & 2) != 0) {
            nitaView = C1F6X.LIZ.get(str);
        } else {
            synchronized (C1F6X.LIZIZ) {
                Nita nita = INSTANCE;
                if (!nita.hasNitaView(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fallbackInflate ");
                    sb.append(str);
                    sb.append(" nitaview is not find");
                    StringBuilderCache.release(sb);
                    nitaView = null;
                } else {
                    nitaView = nita.getNitaView(str);
                }
            }
        }
        if (nitaView != null) {
            return nitaView.getView(i, activity, true);
        }
        return (View) function0.invoke();
    }

    public static C1672450tVw LIZ(Nita nita, String str, NitaFullInflaterFactory nitaFullInflaterFactory, NitaSchdulerType nitaSchdulerType, int i) {
        NitaViewFactory nitaViewFactory = nitaFullInflaterFactory;
        if ((i & 2) != 0) {
            nitaViewFactory = C1300930jqi.LIZ;
        }
        if ((i & 4) != 0) {
            nitaSchdulerType = NitaSchdulerType.AT_ONCE;
        }
        nita.getClass();
        return new C1672450tVw(str, nitaViewFactory, nitaSchdulerType);
    }
}

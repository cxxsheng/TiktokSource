package com.ss.android.ugc.aweme.im.scheduler.fluency;

import X.C1853220yDV;
import X.C2334891GLc;
import X.InterfaceC1745960vQV;
import X.InterfaceC2334881GLb;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS138S1000000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class IMFluencyTaskPoolMgr {
    public static final Map<String, C2334891GLc> LIZ = new LinkedHashMap();
    public static String LIZIZ;

    @JvmStatic
    public static final synchronized void LIZJ() {
        final String str = "chat_room";
        synchronized (IMFluencyTaskPoolMgr.class) {
            C1853220yDV.LIZIZ("fluency", "focus", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolMgr$focus$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C2334891GLc c2334891GLc;
                    int i;
                    if (!Intrinsics.areEqual(str, IMFluencyTaskPoolMgr.LIZIZ)) {
                        String str2 = IMFluencyTaskPoolMgr.LIZIZ;
                        if (str2 != null) {
                            IMFluencyTaskPoolMgr.LIZ(str2);
                        }
                        Set<Map.Entry> setEntrySet = ((LinkedHashMap) IMFluencyTaskPoolMgr.LIZ).entrySet();
                        String str3 = str;
                        for (Map.Entry entry : setEntrySet) {
                            if (!Intrinsics.areEqual(entry.getKey(), str3) && 2 != (i = (c2334891GLc = (C2334891GLc) entry.getValue()).LIZIZ)) {
                                c2334891GLc.LIZJ = i;
                                c2334891GLc.LJ(2);
                            }
                        }
                        IMFluencyTaskPoolMgr.LIZIZ = str;
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @JvmStatic
    public static final synchronized void LJFF() {
        IMLog2.LIZ(IMModuleTag.FLUENCY, "reset", null);
        for (C2334891GLc c2334891GLc : ((LinkedHashMap) LIZ).values()) {
            c2334891GLc.LJ(2);
            c2334891GLc.LJ.clear();
        }
        ((LinkedHashMap) LIZ).clear();
        LIZIZ = null;
    }

    @JvmStatic
    public static final synchronized void LIZ(final String scenes) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        C1853220yDV.LIZIZ("fluency", "blur", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolMgr$blur$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                if (Intrinsics.areEqual(scenes, IMFluencyTaskPoolMgr.LIZIZ)) {
                    Set<Map.Entry> setEntrySet = ((LinkedHashMap) IMFluencyTaskPoolMgr.LIZ).entrySet();
                    String str = scenes;
                    for (Map.Entry entry : setEntrySet) {
                        if (!Intrinsics.areEqual(entry.getKey(), str)) {
                            C2334891GLc c2334891GLc = (C2334891GLc) entry.getValue();
                            if (2 == c2334891GLc.LIZIZ) {
                                c2334891GLc.LJ(c2334891GLc.LIZJ);
                            }
                        }
                    }
                    IMFluencyTaskPoolMgr.LIZIZ = null;
                }
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final synchronized void LIZIZ(String scenes) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        C1853220yDV.LIZIZ("fluency", "fluencyMode", new ALambdaS138S1000000_51(scenes, 0));
    }

    @JvmStatic
    public static final synchronized void LJ(String scenes) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        C1853220yDV.LIZIZ("fluency", "normalMode", new ALambdaS138S1000000_51(scenes, 1));
    }

    @JvmStatic
    public static final synchronized void LJI(final int i) {
        final String str = "chat_room";
        synchronized (IMFluencyTaskPoolMgr.class) {
            C1853220yDV.LIZIZ("fluency", "trackScroll", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.scheduler.fluency.IMFluencyTaskPoolMgr$trackScroll$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C2334891GLc c2334891GLc = (C2334891GLc) ((LinkedHashMap) IMFluencyTaskPoolMgr.LIZ).get(str);
                    if (c2334891GLc != null) {
                        c2334891GLc.LIZLLL.put("env_key_scroll_y", Integer.valueOf(i));
                        Iterator it = ((ArrayList) c2334891GLc.LJFF).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC2334881GLb) it.next()).LIZJ(c2334891GLc.LIZLLL);
                        }
                        return Unit.INSTANCE;
                    }
                    return null;
                }
            });
        }
    }

    @JvmStatic
    public static final synchronized InterfaceC1745960vQV LIZLLL(String scenes) {
        Object obj;
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        Map<String, C2334891GLc> map = LIZ;
        if (!map.containsKey(scenes)) {
            map.put(scenes, new C2334891GLc(scenes));
        }
        obj = ((LinkedHashMap) map).get(scenes);
        Intrinsics.checkNotNull(obj);
        return (InterfaceC1745960vQV) obj;
    }
}

package com.bytedance.ies.cutsame.cut_android;

import X.C1113730eym;
import X.InterfaceC1113750eyo;
import android.content.Context;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

/* loaded from: classes19.dex */
public final class TemplateSDK {
    public static Context LIZIZ;
    public static C1113730eym LIZJ;
    public static boolean LJ;
    public static final TemplateSDK LIZ = new TemplateSDK();
    public static final List<String> LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"CutSameJni", "DavinciResourceJni", "NLEResourcesDAVJni", "NLETemplateModelJni"});
    public static final Function0<? extends InterfaceC1113750eyo> LJFF = AFLambdaS323S0000000_25.get$arr$(86);

    public final synchronized void LIZ() {
        if (LJ) {
            return;
        }
        Iterator<T> it = LIZLLL.iterator();
        while (it.hasNext()) {
            LJFF.invoke().LIZ((String) it.next());
        }
        LJ = true;
    }
}

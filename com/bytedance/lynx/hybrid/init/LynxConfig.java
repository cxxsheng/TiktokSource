package com.bytedance.lynx.hybrid.init;

import X.C1563380qg1;
import X.InterfaceC1563740qgb;
import X.InterfaceC1563750qgc;
import android.app.Application;
import com.lynx.tasm.INativeLibraryLoader;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.provider.AbsTemplateProvider;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public final class LynxConfig implements InterfaceC1563750qgc {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final boolean LIZ;
    public final List<InterfaceC1563740qgb> LIZIZ;
    public final INativeLibraryLoader LIZJ;
    public final AbsTemplateProvider LIZLLL;
    public final List<Behavior> LJ;
    public final Map<String, C1563380qg1> LJFF;
    public final Function1<LynxEnv, Unit> LJI;
    public final boolean LJII;

    public LynxConfig() {
        throw null;
    }

    public static final class Builder {
        public boolean LIZ;
        public final List<InterfaceC1563740qgb> LIZIZ = new ArrayList();
        public final List<Behavior> LIZJ = new ArrayList();
        public final Map<String, C1563380qg1> LIZLLL = new LinkedHashMap();
        public final Function1<? super LynxEnv, Unit> LJ = (LynxConfig$Builder$additionInit$1) new Function1<LynxEnv, Unit>() { // from class: com.bytedance.lynx.hybrid.init.LynxConfig$Builder$additionInit$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LynxEnv lynxEnv) {
                return Unit.INSTANCE;
            }
        };

        public Builder(Application application) {
        }
    }

    public LynxConfig(List list, List list2, Map map, Function1 function1, boolean z) {
        this.LIZ = true;
        this.LIZIZ = list;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = list2;
        this.LJFF = map;
        this.LJI = function1;
        this.LJII = z;
    }
}

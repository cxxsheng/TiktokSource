package com.bytedance.ies.popviewmanager;

import X.AbstractC1258000ijT;
import X.AbstractC792390Uvy;
import X.C19822812aN;
import X.InterfaceC1271790j5i;
import X.InterfaceC19527211Lf;
import X.InterfaceC19819212Zn;
import X.InterfaceC19819412Zp;
import X.InterfaceC19820012Zv;
import X.InterfaceC19822312aI;
import X.InterfaceC19822512aK;
import X.InterfaceC320650Caq;
import X.InterfaceC856030XbK;
import android.os.Handler;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes35.dex */
public final class PopViewManagerConfig {
    public static final /* synthetic */ int LJJIJIIJIL = 0;
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final Function2<String, String, Unit> LIZLLL;
    public final Function1<String, Unit> LJ;
    public final ExecutorService LJFF;
    public final Handler LJI;
    public final InterfaceC19527211Lf LJII;
    public final InterfaceC19819212Zn LJIIIIZZ;
    public final Function0<JsonObject> LJIIIZ;
    public final InterfaceC19822312aI LJIIJ;
    public final List<InterfaceC19819412Zp> LJIIJJI;
    public final List<InterfaceC856030XbK> LJIIL;
    public final Function2<String, HashMap<String, String>, Unit> LJIILIIL;
    public final boolean LJIILJJIL;
    public final HashSet<Trigger> LJIILL;
    public final boolean LJIILLIIL;
    public final Function1<String, AbstractC792390Uvy> LJIIZILJ;
    public final boolean LJIJ;
    public final boolean LJIJI;
    public final List<InterfaceC1271790j5i> LJIJJ;
    public final List<InterfaceC19822512aK> LJIJJLI;
    public final List<String> LJIL;
    public final boolean LJJ;
    public final boolean LJJI;
    public final boolean LJJIFFI;
    public final int LJJII;
    public final boolean LJJIII;
    public final long LJJIIJ;
    public final boolean LJJIIJZLJL;
    public final boolean LJJIIZ;
    public final boolean LJJIIZI;
    public final InterfaceC320650Caq LJJIJ;
    public final List<InterfaceC19820012Zv> LJJIJIIJI;

    @Deprecated(message = "Don't use Builder directly. 不要直接拿 Builder 构建。", replaceWith = @ReplaceWith(expression = "PopViewManagerConfig.build()", imports = {"com.bytedance.ies.popviewmanager.PopViewManagerConfig"}))
    public static final class Builder {
        public static final /* synthetic */ KProperty<Object>[] LJJIJIIJIL;
        public boolean LIZ;
        public boolean LIZIZ;
        public boolean LIZJ;
        public Handler LJI;
        public InterfaceC19527211Lf LJII;
        public Function0<JsonObject> LJIIIIZZ;
        public InterfaceC19822312aI LJIIIZ;
        public List<? extends InterfaceC19819412Zp> LJIIJ;
        public List<? extends InterfaceC856030XbK> LJIIJJI;
        public InterfaceC19819212Zn LJIIL;
        public Function2<? super String, ? super HashMap<String, String>, Unit> LJIILIIL;
        public boolean LJIILJJIL;
        public HashSet<Trigger> LJIILL;
        public boolean LJIILLIIL;
        public Function1<? super String, ? extends AbstractC792390Uvy> LJIIZILJ;
        public boolean LJIJ;
        public boolean LJIJI;
        public List<? extends InterfaceC1271790j5i> LJIJJ;
        public List<? extends InterfaceC19822512aK> LJIJJLI;
        public List<String> LJIL;
        public boolean LJJ;
        public boolean LJJI;
        public boolean LJJIFFI;
        public int LJJII;
        public boolean LJJIII;
        public long LJJIIJ;
        public boolean LJJIIJZLJL;
        public boolean LJJIIZ;
        public InterfaceC320650Caq LJJIJ;
        public List<? extends InterfaceC19820012Zv> LJJIJIIJI;
        public Function2<? super String, ? super String, Unit> LIZLLL = AFLambdaS422S0000000_9.get$arr$(0);
        public Function1<? super String, Unit> LJ = AFLambdaS397S0000000_39.get$arr$(184);
        public final C19822812aN LJFF = new AbstractC1258000ijT<ExecutorService>() { // from class: X.12aN
        };
        public boolean LJJIIZI = true;

        static {
            MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Builder.class, "executors", "getExecutors()Ljava/util/concurrent/ExecutorService;", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl);
            LJJIJIIJIL = new KProperty[]{mutablePropertyReference1Impl};
        }
    }

    public PopViewManagerConfig(Builder builder) {
        this.LIZ = builder.LIZ;
        this.LIZIZ = builder.LIZIZ;
        this.LIZJ = builder.LIZJ;
        this.LIZLLL = builder.LIZLLL;
        this.LJ = builder.LJ;
        this.LJFF = builder.LJFF.getValue(builder, Builder.LJJIJIIJIL[0]);
        this.LJI = builder.LJI;
        this.LJII = builder.LJII;
        this.LJIIIIZZ = builder.LJIIL;
        this.LJIIIZ = builder.LJIIIIZZ;
        this.LJIIJ = builder.LJIIIZ;
        this.LJIIJJI = builder.LJIIJ;
        this.LJIIL = builder.LJIIJJI;
        this.LJIILIIL = builder.LJIILIIL;
        this.LJIILJJIL = builder.LJIILJJIL;
        this.LJIILL = builder.LJIILL;
        this.LJIILLIIL = builder.LJIILLIIL;
        this.LJIIZILJ = builder.LJIIZILJ;
        this.LJIJ = builder.LJIJ;
        this.LJIJI = builder.LJIJI;
        this.LJIJJ = builder.LJIJJ;
        this.LJIJJLI = builder.LJIJJLI;
        this.LJIL = builder.LJIL;
        this.LJJ = builder.LJJ;
        this.LJJI = builder.LJJI;
        this.LJJIFFI = builder.LJJIFFI;
        this.LJJII = builder.LJJII;
        this.LJJIII = builder.LJJIII;
        this.LJJIIJ = builder.LJJIIJ;
        this.LJJIIJZLJL = builder.LJJIIJZLJL;
        this.LJJIIZ = builder.LJJIIZ;
        this.LJJIIZI = builder.LJJIIZI;
        this.LJJIJ = builder.LJJIJ;
        this.LJJIJIIJI = builder.LJJIJIIJI;
    }
}

package com.bytedance.live.dynamicresource.client;

import X.C17G3;
import X.C21043417Gj;
import X.C21043517Gk;
import X.C21043617Gl;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes39.dex */
public final class ResourceClientContext<EntranceModel, LayoutConfig, RouterKey> {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final KClass<EntranceModel> LJI;
    public final KClass<LayoutConfig> LJII;
    public final List<C17G3<EntranceModel, LayoutConfig, RouterKey>> LJIIIIZZ;
    public final Function2<EntranceModel, RouterKey, String> LJIIIZ;

    public static final class Builder<EntranceModel, LayoutConfig, RouterKey> {
        public String LIZ = "";
        public String LIZIZ = "";
        public String LIZJ = "";
        public String LIZLLL = "";
        public final String LJ = "entrance.json";
        public final int LJFF = 5;
        public final List<C17G3<EntranceModel, LayoutConfig, RouterKey>> LJI = new ArrayList();
        public final C21043417Gj LJII;
        public KClass<EntranceModel> LJIIIIZZ;
        public KClass<LayoutConfig> LJIIIZ;
        public Function2<? super EntranceModel, ? super RouterKey, String> LJIIJ;

        public Builder() {
            C21043417Gj c21043417Gj = C21043617Gl.LIZ;
            this.LJII = c21043417Gj == null ? new C21043417Gj(new C21043517Gk()) : c21043417Gj;
            this.LJIIJ = AFLambdaS458S0000000_43.get$arr$(111);
        }
    }

    public final String LIZ(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('/');
        sb.append(this.LIZIZ);
        sb.append('/');
        sb.append(fileName);
        return StringBuilderCache.release(sb);
    }

    public ResourceClientContext(Builder<EntranceModel, LayoutConfig, RouterKey> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder.LIZ;
        this.LIZIZ = builder.LIZIZ;
        this.LIZJ = builder.LIZJ;
        this.LIZLLL = builder.LIZLLL;
        this.LJ = builder.LJ;
        this.LJFF = builder.LJFF;
        KClass<EntranceModel> kClass = builder.LJIIIIZZ;
        if (kClass != null) {
            this.LJI = kClass;
            KClass<LayoutConfig> kClass2 = builder.LJIIIZ;
            if (kClass2 != null) {
                this.LJII = kClass2;
                this.LJIIIIZZ = builder.LJI;
                this.LJIIIZ = builder.LJIIJ;
                return;
            }
            throw new Error("set modelClazz");
        }
        throw new Error("set entranceClazz");
    }
}

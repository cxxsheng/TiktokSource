package com.bytedance.forest.postprocessor;

import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;

/* loaded from: classes26.dex */
public final class ProcessableData {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Map<String, String> LIZLLL;
    public final ResourceFrom LJ;
    public final ResourceFrom LJFF;
    public boolean LJI;
    public final Lazy LJII;
    public final Response LJIIIIZZ;

    public final int hashCode() {
        return Objects.hash(this.LJIIIIZZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProcessableData:%s", this.LJIIIIZZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProcessableData)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((ProcessableData) obj).LJIIIIZZ}, new Object[]{this.LJIIIIZZ});
    }

    public ProcessableData(Response response) {
        this.LJIIIIZZ = response;
        response.LJIILLIIL.getScene();
        this.LIZ = response.LJIILLIIL.getUrl();
        response.LJIILLIIL.getUri$forest_release();
        this.LIZIZ = response.LJIILLIIL.getOriginUrl();
        response.LJIILLIIL.getOriginUri();
        response.LJIILLIIL.getGeckoModel();
        this.LIZJ = response.LJIILLIIL.isPreload();
        response.getVersion();
        response.getClass();
        this.LIZLLL = response.LJFF;
        this.LJ = response.getFrom();
        this.LJFF = response.getOriginFrom();
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 128));
    }
}

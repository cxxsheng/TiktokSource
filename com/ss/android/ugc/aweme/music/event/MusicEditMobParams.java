package com.ss.android.ugc.aweme.music.event;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MusicEditMobParams {
    public int LJIIJ;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public long LJIILL;
    public int LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public Function0<String> LJ = AFLambdaS315S0000000_17.get$arr$(62);
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";
    public Function0<String> LJIIIIZZ = AFLambdaS315S0000000_17.get$arr$(63);
    public String LJIIIZ = "";
    public String LJIIJJI = "";
    public String LJIIL = "";

    public static final class Builder {
        public int LJIIJ;
        public boolean LJIILIIL;
        public String LJIILJJIL;
        public String LJIILL;
        public String LIZ = "";
        public String LIZIZ = "";
        public String LIZJ = "";
        public String LIZLLL = "";
        public Function0<String> LJ = AFLambdaS315S0000000_17.get$arr$(60);
        public String LJFF = "";
        public String LJI = "";
        public String LJII = "";
        public Function0<String> LJIIIIZZ = AFLambdaS315S0000000_17.get$arr$(61);
        public String LJIIIZ = "";
        public String LJIIJJI = "";
        public String LJIIL = "";

        public final MusicEditMobParams LIZ() {
            MusicEditMobParams musicEditMobParams = new MusicEditMobParams();
            musicEditMobParams.LIZIZ = this.LIZIZ;
            musicEditMobParams.LIZLLL = this.LIZLLL;
            musicEditMobParams.LIZ = this.LIZ;
            musicEditMobParams.LJ = this.LJ;
            musicEditMobParams.LJFF = this.LJFF;
            musicEditMobParams.LJI = this.LJI;
            musicEditMobParams.LIZJ = this.LIZJ;
            musicEditMobParams.LJII = this.LJII;
            musicEditMobParams.LJIIIIZZ = this.LJIIIIZZ;
            musicEditMobParams.LJIIIZ = this.LJIIIZ;
            musicEditMobParams.LJIIJ = this.LJIIJ;
            musicEditMobParams.LJIIJJI = this.LJIIJJI;
            String str = this.LJIIL;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            musicEditMobParams.LJIIL = str;
            musicEditMobParams.LJIILIIL = this.LJIILIIL;
            musicEditMobParams.LJIIZILJ = this.LJIILJJIL;
            musicEditMobParams.LJIJ = this.LJIILL;
            return musicEditMobParams;
        }

        public final void LIZIZ(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.LIZLLL = type;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicEditMobParams(creationId='");
        sb.append(this.LIZ);
        sb.append("', contentSource='");
        sb.append(this.LIZIZ);
        sb.append("', shootWay='");
        sb.append(this.LIZJ);
        sb.append("', contentType='");
        sb.append(this.LIZLLL);
        sb.append("', enterFrom='");
        sb.append(this.LJ.invoke());
        sb.append("', mixType='");
        sb.append(this.LJFF);
        sb.append("', musicEditFrom='");
        sb.append(this.LJI);
        sb.append("', photoSource='");
        sb.append(this.LJII);
        sb.append("', getCurrentPropId='");
        sb.append(this.LJIIIIZZ.invoke());
        sb.append("')");
        return StringBuilderCache.release(sb);
    }
}

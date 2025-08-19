package com.ss.android.ugc.aweme.goldbooster_api.entrance.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.EntranceComponents;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public final class LottieData implements IData {
    public final Type LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final float LJI;
    public final float LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;
    public final float LJIIJ;

    public enum Type {
        PureJson,
        Asset,
        File
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.entrance.IData
    public final EntranceComponents LIZ() {
        return EntranceComponents.Lottie;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LottieData[type = ");
        sb.append(this.LIZ);
        sb.append(",json = ");
        sb.append((String) null);
        sb.append(",assetName = ");
        sb.append(this.LIZIZ);
        sb.append(", imageAssetsFolder = ");
        sb.append(this.LIZJ);
        sb.append(',');
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("filePath = ");
        sb2.append(this.LIZLLL);
        sb2.append(", repeatCount = ");
        sb2.append(this.LJ);
        sb2.append(", duration = ");
        sb2.append(0L);
        sb2.append(", cancelWhenClick = ");
        sb2.append(this.LJFF);
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append("pauseWhenClick =  ");
        sb3.append(false);
        sb3.append(", width = ");
        sb3.append(this.LJI);
        sb3.append(", height = ");
        sb3.append(this.LJII);
        sb3.append(", visibility = ");
        sb3.append(this.LJIIIIZZ);
        sb3.append(", needToHideIcon = ");
        sb3.append(this.LJIIIZ);
        sb3.append(']');
        return StringBuilderCache.release(sb3);
    }

    public LottieData(Function1<? super LottieDataBuilder, Unit> function1) {
        LottieDataBuilder lottieDataBuilder = new LottieDataBuilder();
        function1.invoke(lottieDataBuilder);
        this.LIZ = lottieDataBuilder.LIZ;
        this.LIZIZ = lottieDataBuilder.LIZIZ;
        this.LIZJ = lottieDataBuilder.LIZJ;
        this.LIZLLL = lottieDataBuilder.LIZLLL;
        this.LJ = lottieDataBuilder.LJ;
        this.LJFF = lottieDataBuilder.LJFF;
        this.LJI = lottieDataBuilder.LJI;
        this.LJII = lottieDataBuilder.LJII;
        this.LJIIIIZZ = lottieDataBuilder.LJIIIIZZ;
        this.LJIIIZ = lottieDataBuilder.LJIIIZ;
        this.LJIIJ = lottieDataBuilder.LJIIJ;
    }
}

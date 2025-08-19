package com.ss.android.ugc.aweme.live.feedpage;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveStateRequest {
    public final List<Long> LIZ;
    public final List<Long> LIZIZ;
    public final List<Integer> LIZJ;
    public final List<Integer> LIZLLL;
    public final List<Integer> LJ;
    public final List<Integer> LJFF;
    public final List<Integer> LJI;
    public final List<Integer> LJII;
    public final List<String> LJIIIIZZ;
    public final String LJIIIZ;
    public final List<Long> LJIIJ;
    public final Function1<Map<Integer, ? extends Map<Long, UserLiveStatus>>, Unit> LJIIJJI;

    public static final class Builder {
        public List<Long> LIZ;
        public List<Long> LIZIZ;
        public List<Integer> LIZJ;
        public List<Integer> LIZLLL;
        public List<Integer> LJ;
        public List<Integer> LJFF;
        public List<Integer> LJI;
        public List<Integer> LJII;
        public List<String> LJIIIIZZ;
        public Function1<? super Map<Integer, ? extends Map<Long, UserLiveStatus>>, Unit> LJIIIZ = AFLambdaS365S0000000_12.get$arr$(474);
        public String LJIIJ;
        public List<Long> LJIIJJI;

        public final void LIZ(List eagerAdTypes) {
            Intrinsics.checkNotNullParameter(eagerAdTypes, "eagerAdTypes");
            this.LJ = eagerAdTypes;
        }

        public final void LIZIZ(List eagerIsWhiteAds) {
            Intrinsics.checkNotNullParameter(eagerIsWhiteAds, "eagerIsWhiteAds");
            this.LJI = eagerIsWhiteAds;
        }

        public final void LIZJ(List eagerSceneIds) {
            Intrinsics.checkNotNullParameter(eagerSceneIds, "eagerSceneIds");
            this.LIZJ = eagerSceneIds;
        }

        public final void LIZLLL(List eagerUserIds) {
            Intrinsics.checkNotNullParameter(eagerUserIds, "eagerUserIds");
            this.LIZ = eagerUserIds;
        }
    }

    public LiveStateRequest(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder.LIZ;
        this.LIZIZ = builder.LIZIZ;
        this.LIZJ = builder.LIZJ;
        this.LIZLLL = builder.LIZLLL;
        this.LJ = builder.LJ;
        this.LJFF = builder.LJFF;
        this.LJI = builder.LJI;
        this.LJII = builder.LJII;
        this.LJIIIIZZ = builder.LJIIIIZZ;
        this.LJIIIZ = builder.LJIIJ;
        this.LJIIJ = builder.LJIIJJI;
        this.LJIIJJI = builder.LJIIIZ;
    }
}

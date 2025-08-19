package com.ss.android.ugc.aweme.detail.ultra.config;

import X.C551510LdK;
import X.C551560LdP;
import X.InterfaceC551340Ld3;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NavigationParams {
    public final DetailFeedScene LIZ;
    public final String LIZIZ;
    public final C551510LdK LIZJ;
    public final List<Aweme> LIZLLL;
    public final int LJ;
    public final Map<String, Object> LJFF;
    public final Bundle LJI;
    public final Function1<InterfaceC551340Ld3, Unit> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NavigationParams)) {
            return false;
        }
        NavigationParams navigationParams = (NavigationParams) obj;
        return this.LIZ == navigationParams.LIZ && Intrinsics.areEqual(this.LIZIZ, navigationParams.LIZIZ) && Intrinsics.areEqual(this.LIZJ, navigationParams.LIZJ) && Intrinsics.areEqual(this.LIZLLL, navigationParams.LIZLLL) && this.LJ == navigationParams.LJ && Intrinsics.areEqual(this.LJFF, navigationParams.LJFF) && Intrinsics.areEqual(this.LJI, navigationParams.LJI) && Intrinsics.areEqual(this.LJII, navigationParams.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C551510LdK c551510LdK = this.LIZJ;
        return ((((((((((iHashCode + (c551510LdK == null ? 0 : c551510LdK.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NavigationParams(scene=");
        sb.append(this.LIZ);
        sb.append(", from=");
        sb.append(this.LIZIZ);
        sb.append(", transitionInfo=");
        sb.append(this.LIZJ);
        sb.append(", initData=");
        sb.append(this.LIZLLL);
        sb.append(", index=");
        sb.append(this.LJ);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(", intentExtra=");
        sb.append(this.LJI);
        sb.append(", observeEvent=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Builder {
        public C551510LdK LIZ = new C551510LdK(null, null, true, null);
        public List<? extends Aweme> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
        public final int LIZJ = -1;
        public HashMap<String, Object> LIZLLL = new HashMap<>();
        public Bundle LJ = new Bundle();
        public final Function1<? super InterfaceC551340Ld3, Unit> LJFF = AFLambdaS367S0000000_13.get$arr$(57);
        public Pair<? extends Aweme, ? extends IPlayerManager> LJI;

        public final void LIZ(Function1<? super HashMap<String, Object>, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            HashMap<String, Object> map = new HashMap<>();
            block.invoke(map);
            this.LIZLLL = map;
        }

        @Deprecated(message = "兼容之前的 FeedParam参数解析，新场景不建议用")
        public final void LIZIZ(Function1<? super Bundle, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            Bundle bundle = new Bundle();
            block.invoke(bundle);
            this.LJ = bundle;
        }

        public final void LIZJ(Function1<? super C551560LdP, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            C551560LdP c551560LdP = new C551560LdP();
            block.invoke(c551560LdP);
            this.LIZ = new C551510LdK(c551560LdP.LIZ, c551560LdP.LIZIZ, c551560LdP.LIZJ, c551560LdP.LIZLLL);
        }
    }

    public /* synthetic */ NavigationParams(DetailFeedScene detailFeedScene, String str) {
        this(detailFeedScene, str, null, CollectionsKt__CollectionsKt.emptyList(), -1, MapsKt__MapsKt.emptyMap(), new Bundle(), AFLambdaS367S0000000_13.get$arr$(56));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NavigationParams(DetailFeedScene scene, String from, C551510LdK c551510LdK, List<? extends Aweme> initData, int i, Map<String, ? extends Object> extra, Bundle intentExtra, Function1<? super InterfaceC551340Ld3, Unit> observeEvent) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(initData, "initData");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(intentExtra, "intentExtra");
        Intrinsics.checkNotNullParameter(observeEvent, "observeEvent");
        this.LIZ = scene;
        this.LIZIZ = from;
        this.LIZJ = c551510LdK;
        this.LIZLLL = initData;
        this.LJ = i;
        this.LJFF = extra;
        this.LJI = intentExtra;
        this.LJII = observeEvent;
    }
}

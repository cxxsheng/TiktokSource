package com.ss.android.ugc.aweme.feed.widget.activities.poke;

import X.AbstractC924270a3C;
import X.C0BH7;
import X.C1EWD;
import X.C924220a37;
import X.InterfaceC924260a3B;
import X.InterfaceC924290a3E;
import com.bytedance.android.live.base.model.LiveActivitiesPriority;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.activities.PreviewActivitiesConfigType;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewPokeSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewActivitiesWidget;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewActivitiesPokeConfig extends AbstractC924270a3C {
    public final InterfaceC924290a3E LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    @Override // X.AbstractC924270a3C
    public final PreviewActivitiesConfigType LIZLLL() {
        return PreviewActivitiesConfigType.POKE;
    }

    @Override // X.AbstractC924270a3C
    public final int LIZJ() {
        Lazy<LiveActivitiesPriority> lazy = LivePreviewActivitiesWidget.B;
        return C924220a37.LIZ().LJI();
    }

    @Override // X.AbstractC924270a3C
    public final C0BH7 LJ() {
        return (C0BH7) this.LIZJ.getValue();
    }

    @Override // X.AbstractC924270a3C
    public final InterfaceC924260a3B LJFF() {
        return (InterfaceC924260a3B) this.LIZIZ.getValue();
    }

    public PreviewActivitiesPokeConfig(InterfaceC924290a3E livePreviewActivities) {
        Intrinsics.checkNotNullParameter(livePreviewActivities, "livePreviewActivities");
        this.LIZ = livePreviewActivities;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 717));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 716));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    @Override // X.AbstractC924270a3C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData r16) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.activities.poke.PreviewActivitiesPokeConfig.LIZIZ(com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData):boolean");
    }

    @Override // X.AbstractC924270a3C
    public final boolean LIZ(Aweme aweme, String str) {
        boolean zLIZJ = LivePreviewPokeSetting.LIZ().LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canLoad: ");
        sb.append(zLIZJ);
        C1EWD.LIZJ(3, "PreviewActivitiesPokeConfig", StringBuilderCache.release(sb));
        return zLIZJ;
    }
}

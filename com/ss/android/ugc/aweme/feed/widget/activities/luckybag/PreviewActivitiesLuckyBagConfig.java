package com.ss.android.ugc.aweme.feed.widget.activities.luckybag;

import X.AbstractC924270a3C;
import X.C0BH7;
import X.C1EWD;
import X.C924220a37;
import X.C924430a3S;
import X.InterfaceC924260a3B;
import X.InterfaceC924290a3E;
import com.bytedance.android.live.base.model.LiveActivitiesPriority;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.activities.PreviewActivitiesConfigType;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewActivitiesWidget;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewActivitiesLuckyBagConfig extends AbstractC924270a3C {
    public static final HashMap<String, String> LJ = new HashMap<>();
    public final InterfaceC924290a3E LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    @Override // X.AbstractC924270a3C
    public final PreviewActivitiesConfigType LIZLLL() {
        return PreviewActivitiesConfigType.LUCKY_BAG;
    }

    @Override // X.AbstractC924270a3C
    public final int LIZJ() {
        Lazy<LiveActivitiesPriority> lazy = LivePreviewActivitiesWidget.B;
        return C924220a37.LIZ().LIZJ();
    }

    @Override // X.AbstractC924270a3C
    public final C0BH7 LJ() {
        return (C0BH7) this.LIZJ.getValue();
    }

    @Override // X.AbstractC924270a3C
    public final InterfaceC924260a3B LJFF() {
        return (InterfaceC924260a3B) this.LIZIZ.getValue();
    }

    public PreviewActivitiesLuckyBagConfig(InterfaceC924290a3E livePreviewActivities) {
        Intrinsics.checkNotNullParameter(livePreviewActivities, "livePreviewActivities");
        this.LIZ = livePreviewActivities;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 713));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 712));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(855));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0171  */
    @Override // X.AbstractC924270a3C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData r22) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.activities.luckybag.PreviewActivitiesLuckyBagConfig.LIZIZ(com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData):boolean");
    }

    @Override // X.AbstractC924270a3C
    public final boolean LIZ(Aweme aweme, String str) {
        boolean zContains;
        boolean z;
        IRoom liveRoom;
        IRoom liveRoom2;
        IRoom liveRoom3;
        IRoom liveRoom4;
        List<String> listLJFF = C924430a3S.LIZ().LJFF();
        if (listLJFF != null) {
            zContains = CollectionsKt___CollectionsKt.contains(listLJFF, str);
        } else {
            zContains = false;
        }
        if (aweme == null || LiveFeedTypeConfigKt.LIZJ.invoke(aweme).booleanValue() || (((liveRoom = aweme.getLiveRoom()) != null && liveRoom.isPaidRoom()) || (((liveRoom2 = aweme.getLiveRoom()) != null && liveRoom2.isPaidSubscribeRoom()) || LiveFeedTypeConfigKt.LJ.invoke(aweme).booleanValue() || LiveFeedTypeConfigKt.LJFF.invoke(aweme).booleanValue() || (((liveRoom3 = aweme.getLiveRoom()) != null && liveRoom3.isVrRoom()) || ((liveRoom4 = aweme.getLiveRoom()) != null && liveRoom4.isMediaRoom()))))) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("福袋canLoad ");
        sb.append(C924430a3S.LIZ().LIZLLL());
        sb.append("  ");
        sb.append(zContains);
        sb.append("    ");
        sb.append(z);
        C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", StringBuilderCache.release(sb));
        if (!C924430a3S.LIZ().LIZLLL() || !zContains || !z) {
            return false;
        }
        return true;
    }
}

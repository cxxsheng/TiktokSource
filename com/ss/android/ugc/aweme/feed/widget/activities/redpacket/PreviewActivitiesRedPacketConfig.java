package com.ss.android.ugc.aweme.feed.widget.activities.redpacket;

import X.AbstractC924270a3C;
import X.C0BH7;
import X.C916620Zqr;
import X.C924200a35;
import X.C924220a37;
import X.InterfaceC924260a3B;
import X.InterfaceC924290a3E;
import com.bytedance.android.live.base.model.LiveActivitiesPriority;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.activities.PreviewActivitiesConfigType;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewRedPacketExp;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewActivitiesWidget;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewActivitiesRedPacketConfig extends AbstractC924270a3C {
    public final InterfaceC924290a3E LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final C924200a35 LIZLLL;

    @Override // X.AbstractC924270a3C
    public final PreviewActivitiesConfigType LIZLLL() {
        return PreviewActivitiesConfigType.RED_PACKET;
    }

    @Override // X.AbstractC924270a3C
    public final int LIZJ() {
        Lazy<LiveActivitiesPriority> lazy = LivePreviewActivitiesWidget.B;
        return C924220a37.LIZ().LIZLLL();
    }

    @Override // X.AbstractC924270a3C
    public final C0BH7 LJ() {
        return (C0BH7) this.LIZJ.getValue();
    }

    @Override // X.AbstractC924270a3C
    public final InterfaceC924260a3B LJFF() {
        return (InterfaceC924260a3B) this.LIZIZ.getValue();
    }

    public PreviewActivitiesRedPacketConfig(InterfaceC924290a3E widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LIZ = widget;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 719));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 718));
        this.LIZLLL = LivePreviewRedPacketExp.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0102  */
    @Override // X.AbstractC924270a3C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData r15) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.activities.redpacket.PreviewActivitiesRedPacketConfig.LIZIZ(com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData):boolean");
    }

    @Override // X.AbstractC924270a3C
    public final boolean LIZ(Aweme aweme, String str) {
        boolean z;
        boolean z2;
        IRoom liveRoom;
        IRoom liveRoom2;
        IRoom liveRoom3;
        IRoom liveRoom4;
        boolean zLIZIZ = this.LIZLLL.LIZIZ();
        List<String> listLJI = this.LIZLLL.LJI();
        if (listLJI != null && CollectionsKt___CollectionsKt.contains(listLJI, str)) {
            z = true;
        } else {
            z = false;
        }
        if (aweme == null || LiveFeedTypeConfigKt.LIZJ.invoke(aweme).booleanValue() || (((liveRoom = aweme.getLiveRoom()) != null && liveRoom.isPaidRoom()) || (((liveRoom2 = aweme.getLiveRoom()) != null && liveRoom2.isPaidSubscribeRoom()) || LiveFeedTypeConfigKt.LJ.invoke(aweme).booleanValue() || LiveFeedTypeConfigKt.LJFF.invoke(aweme).booleanValue() || (((liveRoom3 = aweme.getLiveRoom()) != null && liveRoom3.isVrRoom()) || ((liveRoom4 = aweme.getLiveRoom()) != null && liveRoom4.isMediaRoom()))))) {
            z2 = false;
        } else {
            z2 = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canLoad: expCheck: ");
        sb.append(zLIZIZ);
        sb.append(", efmCheck: ");
        sb.append(z);
        sb.append(", roomCheck: ");
        sb.append(z2);
        C916620Zqr.LIZ(StringBuilderCache.release(sb));
        if (zLIZIZ && z && z2) {
            return true;
        }
        return false;
    }
}

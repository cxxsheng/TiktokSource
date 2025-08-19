package com.ss.android.ugc.aweme.feed.widget.activities.fansredpacket;

import X.AbstractC924270a3C;
import X.C0BH7;
import X.C922350a06;
import X.C922370a08;
import X.C924220a37;
import X.InterfaceC924260a3B;
import X.InterfaceC924290a3E;
import com.bytedance.android.live.base.model.LiveActivitiesPriority;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ab.LivePreviewFansRedPacketExp;
import com.ss.android.ugc.aweme.feed.activities.PreviewActivitiesConfigType;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewActivitiesWidget;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewActivitiesFansRedPacketConfig extends AbstractC924270a3C {
    public final InterfaceC924290a3E LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final C922350a06 LIZLLL;

    @Override // X.AbstractC924270a3C
    public final PreviewActivitiesConfigType LIZLLL() {
        return PreviewActivitiesConfigType.FANS_RED_PACKET;
    }

    @Override // X.AbstractC924270a3C
    public final int LIZJ() {
        Lazy<LiveActivitiesPriority> lazy = LivePreviewActivitiesWidget.B;
        return C924220a37.LIZ().LIZ();
    }

    @Override // X.AbstractC924270a3C
    public final C0BH7 LJ() {
        return (C0BH7) this.LIZJ.getValue();
    }

    @Override // X.AbstractC924270a3C
    public final InterfaceC924260a3B LJFF() {
        return (InterfaceC924260a3B) this.LIZIZ.getValue();
    }

    public PreviewActivitiesFansRedPacketConfig(InterfaceC924290a3E widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LIZ = widget;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 711));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 710));
        this.LIZLLL = LivePreviewFansRedPacketExp.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    @Override // X.AbstractC924270a3C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData r11) {
        /*
            r10 = this;
            java.lang.String r0 = "previewPromotionSyncData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            X.0a06 r0 = r10.LIZLLL
            boolean r9 = r0.LIZLLL()
            X.0a06 r0 = r10.LIZLLL
            long r7 = r0.LIZIZ()
            java.lang.Integer r0 = r11.getType()
            r6 = 0
            if (r0 == 0) goto L8f
            int r1 = r0.intValue()
            r0 = 4
            if (r1 != r0) goto L8f
            com.bytedance.android.livesdkapi.depend.message.wrds.FansRedPacket r0 = r11.getFansRedPacket()
            if (r0 == 0) goto L8c
            long r4 = r0.getExpireTime()
        L29:
            long r2 = java.lang.System.currentTimeMillis()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 / r0
            long r2 = r2 - r7
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto L8f
            r3 = 1
        L37:
            X.0a3E r0 = r10.LIZ
            X.0Zzc r2 = r0.C3()
            boolean r0 = r2 instanceof X.C920700ZxR
            r1 = 0
            if (r0 == 0) goto L4c
            X.0ZxR r2 = (X.C920700ZxR) r2
            if (r2 == 0) goto L4c
            X.0a32 r0 = r2.LJIL
            if (r0 == 0) goto L4c
            com.bytedance.livesdk.preview.activities.PreviewViewShowingStatus r1 = r0.LJIIIZ
        L4c:
            com.bytedance.livesdk.preview.activities.PreviewViewShowingStatus r0 = com.bytedance.livesdk.preview.activities.PreviewViewShowingStatus.SHOWED
            if (r1 == r0) goto L8a
            r2 = 1
        L51:
            if (r9 == 0) goto L58
            if (r3 == 0) goto L58
            if (r2 == 0) goto L58
            r6 = 1
        L58:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Show check result: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = "; enable: "
            r1.append(r0)
            X.0a06 r0 = r10.LIZLLL
            boolean r0 = r0.LIZLLL()
            r1.append(r0)
            java.lang.String r0 = ", dataCheck: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", statusCheck: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C922370a08.LIZ(r0)
            return r6
        L8a:
            r2 = 0
            goto L51
        L8c:
            r4 = 0
            goto L29
        L8f:
            r3 = 0
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.activities.fansredpacket.PreviewActivitiesFansRedPacketConfig.LIZIZ(com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData):boolean");
    }

    @Override // X.AbstractC924270a3C
    public final boolean LIZ(Aweme aweme, String str) {
        boolean z;
        IRoom liveRoom;
        IRoom liveRoom2;
        IRoom liveRoom3;
        IRoom liveRoom4;
        boolean z2 = true;
        if (aweme == null || LiveFeedTypeConfigKt.LIZJ.invoke(aweme).booleanValue() || (((liveRoom = aweme.getLiveRoom()) != null && liveRoom.isPaidRoom()) || (((liveRoom2 = aweme.getLiveRoom()) != null && liveRoom2.isPaidSubscribeRoom()) || LiveFeedTypeConfigKt.LJ.invoke(aweme).booleanValue() || LiveFeedTypeConfigKt.LJFF.invoke(aweme).booleanValue() || (((liveRoom3 = aweme.getLiveRoom()) != null && liveRoom3.isVrRoom()) || ((liveRoom4 = aweme.getLiveRoom()) != null && liveRoom4.isMediaRoom()))))) {
            z = false;
        } else {
            z = true;
        }
        if (!this.LIZLLL.LIZLLL() || !z) {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Load check result: ");
        sb.append(z2);
        sb.append("; enable: ");
        sb.append(this.LIZLLL.LIZLLL());
        sb.append(", roomCheck: ");
        sb.append(z);
        C922370a08.LIZ(StringBuilderCache.release(sb));
        return z2;
    }
}

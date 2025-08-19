package com.ss.android.ugc.aweme.feed.widget.activities.pk;

import X.AbstractC924270a3C;
import X.C0BH7;
import X.C1EWD;
import X.C920700ZxR;
import X.C922050Zzc;
import X.C924170a32;
import X.C924220a37;
import X.C924440a3T;
import X.C924450a3U;
import X.InterfaceC924260a3B;
import X.InterfaceC924290a3E;
import com.bytedance.android.live.base.model.LiveActivitiesPriority;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.livesdk.preview.activities.PreviewViewShowingStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.activities.PreviewActivitiesConfigType;
import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewActivitiesWidget;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewActivitiesPkConfig extends AbstractC924270a3C {
    public final InterfaceC924290a3E LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    @Override // X.AbstractC924270a3C
    public final PreviewActivitiesConfigType LIZLLL() {
        return PreviewActivitiesConfigType.PK;
    }

    @Override // X.AbstractC924270a3C
    public final int LIZJ() {
        Lazy<LiveActivitiesPriority> lazy = LivePreviewActivitiesWidget.B;
        return C924220a37.LIZ().LJFF();
    }

    @Override // X.AbstractC924270a3C
    public final C0BH7 LJ() {
        return (C0BH7) this.LIZJ.getValue();
    }

    @Override // X.AbstractC924270a3C
    public final InterfaceC924260a3B LJFF() {
        return (InterfaceC924260a3B) this.LIZIZ.getValue();
    }

    public PreviewActivitiesPkConfig(InterfaceC924290a3E livePreviewActivities) {
        Intrinsics.checkNotNullParameter(livePreviewActivities, "livePreviewActivities");
        this.LIZ = livePreviewActivities;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 715));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 714));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(857));
    }

    @Override // X.AbstractC924270a3C
    public final boolean LIZIZ(PreviewPromotionSyncData previewPromotionSyncData) {
        Integer type;
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        Intrinsics.checkNotNullParameter(previewPromotionSyncData, "previewPromotionSyncData");
        C922050Zzc c922050ZzcC3 = this.LIZ.C3();
        if (C924450a3U.LIZ().LIZIZ() || C924440a3T.LIZ().LIZIZ()) {
            Integer type2 = previewPromotionSyncData.getType();
            if ((type2 != null && type2.intValue() == 999) || ((type = previewPromotionSyncData.getType()) != null && type.intValue() == 998)) {
                PreviewViewShowingStatus previewViewShowingStatus = null;
                if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC3) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
                    previewViewShowingStatus = c924170a32.LJIIIIZZ;
                }
                if (previewViewShowingStatus == PreviewViewShowingStatus.NOT_SHOW) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC924270a3C
    public final boolean LIZ(Aweme aweme, String str) {
        boolean zContains;
        boolean z;
        IRoom liveRoom;
        IRoom liveRoom2;
        IRoom liveRoom3;
        IRoom liveRoom4;
        List<String> listLJFF = C924450a3U.LIZ().LJFF();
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
        sb.append("PK canLoad ");
        sb.append(C924450a3U.LIZ().LIZIZ());
        sb.append("  ");
        sb.append(zContains);
        sb.append("    ");
        sb.append(z);
        C1EWD.LIZJ(4, "LivePreviewActivitiesWidget_", StringBuilderCache.release(sb));
        if (!C924450a3U.LIZ().LIZIZ() || !zContains || !z) {
            return false;
        }
        return true;
    }
}

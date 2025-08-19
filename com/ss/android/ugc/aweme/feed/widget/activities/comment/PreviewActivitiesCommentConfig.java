package com.ss.android.ugc.aweme.feed.widget.activities.comment;

import X.AbstractC915910Zpi;
import X.AbstractC924270a3C;
import X.C0BH7;
import X.C920700ZxR;
import X.C922050Zzc;
import X.C924170a32;
import X.C924220a37;
import X.C924300a3F;
import X.InterfaceC924260a3B;
import X.InterfaceC924290a3E;
import com.bytedance.android.live.base.model.LiveActivitiesPriority;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData;
import com.bytedance.livesdk.preview.activities.PreviewViewShowingStatus;
import com.ss.android.ugc.aweme.feed.activities.PreviewActivitiesConfigType;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewActivitiesWidget;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewActivitiesCommentConfig extends AbstractC924270a3C {
    public final InterfaceC924290a3E LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    @Override // X.AbstractC924270a3C
    public final PreviewActivitiesConfigType LIZLLL() {
        return PreviewActivitiesConfigType.COMMENT;
    }

    @Override // X.AbstractC924270a3C
    public final int LIZJ() {
        Lazy<LiveActivitiesPriority> lazy = LivePreviewActivitiesWidget.B;
        return C924220a37.LIZ().LIZIZ();
    }

    @Override // X.AbstractC924270a3C
    public final C0BH7 LJ() {
        return (C0BH7) this.LIZJ.getValue();
    }

    @Override // X.AbstractC924270a3C
    public final InterfaceC924260a3B LJFF() {
        return (InterfaceC924260a3B) this.LIZIZ.getValue();
    }

    public PreviewActivitiesCommentConfig(InterfaceC924290a3E livePreviewActivities) {
        Intrinsics.checkNotNullParameter(livePreviewActivities, "livePreviewActivities");
        this.LIZ = livePreviewActivities;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 709));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 708));
    }

    @Override // X.AbstractC924270a3C
    public final boolean LIZIZ(PreviewPromotionSyncData previewPromotionSyncData) {
        Integer type;
        LinkedList<AbstractC915910Zpi> hotCommentList;
        C920700ZxR c920700ZxR;
        C924170a32 c924170a32;
        Intrinsics.checkNotNullParameter(previewPromotionSyncData, "previewPromotionSyncData");
        C922050Zzc c922050ZzcC3 = this.LIZ.C3();
        if (!C924300a3F.LIZ().LIZIZ()) {
            return false;
        }
        Integer type2 = previewPromotionSyncData.getType();
        if ((type2 == null || type2.intValue() != 3) && ((type = previewPromotionSyncData.getType()) == null || type.intValue() != 6)) {
            return false;
        }
        PreviewViewShowingStatus previewViewShowingStatus = null;
        if ((c922050ZzcC3 instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050ZzcC3) != null && (c924170a32 = c920700ZxR.LJIL) != null) {
            previewViewShowingStatus = c924170a32.LJII;
        }
        if (previewViewShowingStatus == PreviewViewShowingStatus.SHOWED || (hotCommentList = previewPromotionSyncData.getHotCommentList()) == null || hotCommentList.size() < 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    @Override // X.AbstractC924270a3C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r7, java.lang.String r8) {
        /*
            r6 = this;
            X.0a3D r0 = X.C924300a3F.LIZ()
            java.util.List r0 = r0.LIZLLL()
            r5 = 0
            if (r0 == 0) goto Ld8
            boolean r2 = kotlin.collections.CollectionsKt.contains(r0, r8)
        Lf:
            r3 = 1
            if (r7 == 0) goto L4b
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r7.getLiveRoom()
            if (r0 == 0) goto Ld5
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.toRoom(r0)
        L1c:
            X.0a3D r0 = X.C924300a3F.LIZ()
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto Ld2
            if (r1 == 0) goto Ld2
            int r0 = r1.getCompoundSceneType()
            if (r0 != r3) goto Ld2
            r4 = 1
        L2f:
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Boolean> r0 = com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt.LIZJ
            java.lang.Object r0 = r0.invoke(r7)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L4b
            if (r1 == 0) goto L8a
            boolean r0 = r1.isPaidRoom()
            if (r0 == r3) goto L4b
            boolean r0 = r1.isPaidSubscribeRoom()
            if (r0 != r3) goto L8a
        L4b:
            r4 = 0
        L4c:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "热评canLoad "
            r1.append(r0)
            X.0a3D r0 = X.C924300a3F.LIZ()
            boolean r0 = r0.LIZIZ()
            r1.append(r0)
            java.lang.String r0 = "  "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "    "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 4
            java.lang.String r0 = "LivePreviewActivitiesWidget_"
            X.C1EWD.LIZJ(r1, r0, r3)
            X.0a3D r0 = X.C924300a3F.LIZ()
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L89
            if (r2 == 0) goto L89
            if (r4 == 0) goto L89
            r5 = 1
        L89:
            return r5
        L8a:
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Boolean> r0 = com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt.LJ
            java.lang.Object r0 = r0.invoke(r7)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == r3) goto L4b
            kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Boolean> r0 = com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt.LJFF
            java.lang.Object r0 = r0.invoke(r7)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L4b
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r7.getLiveRoom()
            if (r0 == 0) goto Lb3
            boolean r0 = r0.isMediaRoom()
            if (r0 != r3) goto Lb3
            goto L4b
        Lb3:
            if (r1 == 0) goto L4b
            boolean r0 = r1.isCompoundScene()
            if (r0 != r3) goto Lc0
            if (r4 == 0) goto L4b
            if (r1 != 0) goto Lc0
            goto L4b
        Lc0:
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r1 = r1.mRoomAuthStatus
            if (r1 == 0) goto Lcf
            boolean r0 = r1.enableChat
            if (r0 == 0) goto L4b
            int r1 = r1.previewChatExpose
            r0 = 2
            if (r1 != r0) goto Lcf
            goto L4b
        Lcf:
            r4 = 1
            goto L4c
        Ld2:
            r4 = 0
            goto L2f
        Ld5:
            r1 = 0
            goto L1c
        Ld8:
            r2 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.activities.comment.PreviewActivitiesCommentConfig.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):boolean");
    }
}

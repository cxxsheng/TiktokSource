package com.ss.android.ugc.aweme.feed.share.command;

import X.C0G0D;
import X.C20662215mT;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV2;
import com.ss.android.ugc.aweme.share.improve.pkg.LongVideoSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LongVideoCommandParams extends ShareCommandParams {
    public static final LongVideoCommandParams INSTANCE = new LongVideoCommandParams();

    @Override // X.C1094460eTh
    public final void LIZLLL(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // X.C1094460eTh
    public final void LJII(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final void LJIJ(int i, String enterFrom, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0094  */
    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, java.lang.String> LJIIIZ(com.ss.android.ugc.aweme.sharer.ui.SharePackage r11) {
        /*
            r10 = this;
            java.lang.String r0 = "sharePackage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.ss.android.ugc.aweme.share.improve.pkg.LongVideoSharePackage r11 = (com.ss.android.ugc.aweme.share.improve.pkg.LongVideoSharePackage) r11
            com.ss.ugc.aweme.LVideoBriefStruct r9 = r11.b
            com.ss.ugc.aweme.EpisodeInfoStructNew r6 = r11.c
            if (r6 != 0) goto Lf
            com.ss.ugc.aweme.EpisodeInfoStructNew r6 = r9.episodeInfo
        Lf:
            r8 = 4
            kotlin.Pair[] r4 = new kotlin.Pair[r8]
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r9.albumInfo
            r1 = 0
            if (r0 == 0) goto L19
            java.lang.String r1 = r0.albumId
        L19:
            java.lang.String r7 = ""
            if (r1 != 0) goto L1e
            r1 = r7
        L1e:
            java.lang.String r0 = "albumId"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 0
            r4[r0] = r1
            if (r6 == 0) goto L2d
            java.lang.String r1 = r6.awemeId
            if (r1 != 0) goto L2e
        L2d:
            r1 = r7
        L2e:
            java.lang.String r0 = "aweme_id"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2 = 1
            r4[r2] = r0
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r9.albumInfo
            if (r0 == 0) goto L3f
            java.lang.String r1 = r0.title
            if (r1 != 0) goto L40
        L3f:
            r1 = r7
        L40:
            java.lang.String r0 = "video_name"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r5 = 2
            r4[r5] = r0
            r3 = 3
            if (r6 == 0) goto L71
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r9.albumInfo
            if (r0 == 0) goto L71
            java.util.List<java.lang.Integer> r0 = r0.typeList
            if (r0 == 0) goto L71
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L71
            int r1 = r0.intValue()
            if (r1 == r2) goto L71
            r2 = 31532(0x7b2c, float:4.4186E-41)
            if (r1 == r5) goto L94
            if (r1 == r3) goto L94
            if (r1 == r8) goto L7e
            r0 = 5
            if (r1 == r0) goto L7e
            r0 = 13
            if (r1 == r0) goto L94
        L71:
            java.lang.String r0 = "episode_number"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r7)
            r4[r3] = r0
            java.util.HashMap r0 = kotlin.collections.MapsKt.hashMapOf(r4)
            return r0
        L7e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            int r0 = r6.rank
            r1.append(r0)
            r0 = 26399(0x671f, float:3.6993E-41)
            r1.append(r0)
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L71
        L94:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            int r0 = r6.rank
            r1.append(r0)
            r0 = 38598(0x96c6, float:5.4087E-41)
            r1.append(r0)
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L71
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.share.command.LongVideoCommandParams.LJIIIZ(com.ss.android.ugc.aweme.sharer.ui.SharePackage):java.util.HashMap");
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        String str;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LongVideoSharePackage longVideoSharePackage = (LongVideoSharePackage) sharePackage;
        LVideoBriefStruct lVideoBriefStruct = longVideoSharePackage.b;
        EpisodeInfoStructNew episodeInfoStructNew = longVideoSharePackage.c;
        if (episodeInfoStructNew == null) {
            episodeInfoStructNew = lVideoBriefStruct.episodeInfo;
        }
        String str2 = null;
        if (episodeInfoStructNew != null) {
            str2 = episodeInfoStructNew.awemeId;
        }
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        Pair[] pairArr = new Pair[7];
        if (episodeInfoStructNew == null || (str = episodeInfoStructNew.awemeId) == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("group_id", str);
        String string = sharePackage.getExtras().getString("group_source");
        if (string == null) {
            string = "";
        }
        pairArr[1] = TuplesKt.to("group_source", string);
        pairArr[2] = TuplesKt.to("episode_type", String.valueOf(C0G0D.LJII(Long.valueOf(sharePackage.getExtras().getLong("episode_type")))));
        String string2 = sharePackage.getExtras().getString("album_id");
        if (string2 == null) {
            string2 = "";
        }
        pairArr[3] = TuplesKt.to("album_id", string2);
        String string3 = sharePackage.getExtras().getString("episode_id");
        if (string3 == null) {
            string3 = "";
        }
        pairArr[4] = TuplesKt.to("episode_id", string3);
        String string4 = sharePackage.getExtras().getString("payment_type");
        if (string4 != null) {
            str3 = string4;
        }
        pairArr[5] = TuplesKt.to("payment_type", str3);
        pairArr[6] = TuplesKt.to("click_position", "go_lvideo");
        return new CommandMessageV2(str2, MapsKt__MapsKt.hashMapOf(pairArr), "aweme_longvideo_share");
    }
}

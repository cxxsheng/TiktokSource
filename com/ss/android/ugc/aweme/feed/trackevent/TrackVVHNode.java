package com.ss.android.ugc.aweme.feed.trackevent;

import X.AbstractC1689440txL;
import X.C1689450txM;
import X.C928210a9Y;
import X.InterfaceC1067450dm8;
import X.InterfaceC1659530tB6;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class TrackVVHNode implements InterfaceC1067450dm8 {
    public final C928210a9Y a;
    public final IFeedViewHolder b;
    public final C1689450txM c;

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 referrerTrackNode() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final ITrackContext mh() {
        return this.a;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 parentTrackNode() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        VideoItemParams videoItemParams = this.b.getVideoItemParams();
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
            return interfaceC1659530tB6.getTrackNode();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.feed.trackevent.TrackVVHNode$awemeModel$1] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0txM] */
    public TrackVVHNode(C928210a9Y vvhTrackContext) {
        Intrinsics.checkNotNullParameter(vvhTrackContext, "vvhTrackContext");
        this.a = vvhTrackContext;
        this.b = vvhTrackContext.LIZ;
        final ?? r0 = new Function0<Aweme>() { // from class: com.ss.android.ugc.aweme.feed.trackevent.TrackVVHNode$awemeModel$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Aweme invoke() {
                return this.this$0.b.getAweme();
            }
        };
        this.c = new AbstractC1689440txL<Aweme>(r0) { // from class: X.0txM
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(r0);
                Intrinsics.checkNotNullParameter(r0, "awemeProvider");
            }

            @Override // X.AbstractC1689440txL
            public final void LIZ(C03B7 params, Aweme aweme) {
                Long lValueOf;
                Aweme aweme2 = aweme;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(aweme2, "aweme");
                String aid = aweme2.getAid();
                C1992407kV ID = InterfaceC1992507kW.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(ID, "ID");
                C1068800doJ.LIZ(params, "group_id_v2", aid, ID);
                Music music = aweme2.getMusic();
                if (music != null) {
                    lValueOf = Long.valueOf(music.getId());
                } else {
                    lValueOf = null;
                }
                params.LIZJ(lValueOf, "music_id", false, "default");
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b1  */
    @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w9(X.C03B7 r12) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.trackevent.TrackVVHNode.w9(X.03B7):void");
    }
}

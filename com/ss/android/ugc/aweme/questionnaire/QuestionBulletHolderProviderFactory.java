package com.ss.android.ugc.aweme.questionnaire;

import X.C1667160tNP;
import X.C1671130tTo;
import X.C1677140tdV;
import X.C1677160tdX;
import X.C1677340tdp;
import X.InterfaceC1653600t1X;
import X.InterfaceC1659530tB6;
import X.InterfaceC1677110tdS;
import android.os.Bundle;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.groot.service.IGrootFeedService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.Map;

/* loaded from: classes28.dex */
public final class QuestionBulletHolderProviderFactory implements IBulletHolderProviderFactory {
    public static QuestionBulletHolderProviderFactory LJIILLIIL() {
        return new QuestionBulletHolderProviderFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Map LIZIZ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final int LIZJ(Aweme aweme) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LJFF() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJII() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final HunterCachePool LJIIIZ(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LJIIL(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Bundle LJIILL(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final int getAwemeType() {
        return MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final void getScene() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final C1677340tdp LIZ() {
        return C1677340tdp.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final InterfaceC1677110tdS LJIILIIL() {
        return new C1677160tdX();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final InterfaceC1653600t1X getCallback() {
        return new C1667160tNP();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final boolean LJIIIIZZ(Aweme aweme) {
        String str;
        FeedEventCardInfo feedEventCardInfo;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null) {
            str = feedEventCardInfo.schema;
        } else {
            str = null;
        }
        return StringUtilsKt.isNonNullOrEmpty(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final Boolean LJI(HunterContext hunterContext, HunterContext hunterContext2) {
        C1677140tdV.LIZ(hunterContext, hunterContext2);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    public final String LIZLLL(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        BulletHolderManager.LIZ.getClass();
        String strLJ = BulletHolderManager.LJ(aweme);
        IGrootFeedService.LIZ.getClass();
        String strLIZJ = C1671130tTo.LIZIZ.LIZJ(strLJ);
        if (strLIZJ != null) {
            return strLIZJ;
        }
        return strLJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0090 A[PHI: r5
      0x0090: PHI (r5v1 java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>) = 
      (r5v0 java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>)
      (r5v3 java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme>)
     binds: [B:38:0x008d, B:8:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.IBulletHolderProviderFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme r16, X.InterfaceC1659530tB6 r17) {
        /*
            r15 = this;
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r8 = 0
            if (r17 == 0) goto L8c
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r17.feedDataContext()
            if (r0 == 0) goto L8c
            java.util.List r5 = r0.v3()
        L12:
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r2 = r17.feedDataContext()
            if (r2 == 0) goto L90
            if (r16 == 0) goto L8a
            java.lang.String r0 = r16.getAid()
        L1e:
            int r0 = r2.getAwemePosition(r0)
        L22:
            int r6 = r0 + 1
            r3 = 0
            if (r16 == 0) goto L31
            int r2 = r16.getAwemeType()
            r0 = 147(0x93, float:2.06E-43)
            if (r2 != r0) goto L31
            int r6 = r6 + (-1)
        L31:
            int r0 = r6 + (-12)
            int r4 = java.lang.Math.max(r3, r0)
            if (r5 == 0) goto L3d
            int r3 = r5.size()
        L3d:
            int r3 = java.lang.Math.min(r3, r6)
            if (r5 == 0) goto L85
            java.util.List r6 = r5.subList(r4, r3)
            if (r6 == 0) goto L86
            java.lang.String r7 = ","
            r10 = 0
            r0 = 536(0x218, float:7.51E-43)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r12 = kotlin.jvm.internal.AFLambdaS356S0000000_4.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r12 = (kotlin.jvm.internal.AFLambdaS356S0000000_4) r12
            r13 = 30
            r9 = r8
            r11 = r8
            r14 = r8
            java.lang.String r2 = kotlin.collections.CollectionsKt.joinToString$default(r6, r7, r8, r9, r10, r11, r12, r13, r14)
        L5d:
            java.util.List r6 = r5.subList(r4, r3)
            if (r6 == 0) goto L77
            java.lang.String r7 = ","
            r10 = 0
            r0 = 535(0x217, float:7.5E-43)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r12 = kotlin.jvm.internal.AFLambdaS356S0000000_4.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r12 = (kotlin.jvm.internal.AFLambdaS356S0000000_4) r12
            r13 = 30
            r9 = r8
            r11 = r8
            r14 = r8
            java.lang.String r8 = kotlin.collections.CollectionsKt.joinToString$default(r6, r7, r8, r9, r10, r11, r12, r13, r14)
        L77:
            if (r2 == 0) goto L7e
            java.lang.String r0 = "video_list"
            r1.put(r0, r2)
        L7e:
            if (r8 == 0) goto L85
            java.lang.String r0 = "author_list"
            r1.put(r0, r8)
        L85:
            return r1
        L86:
            r2 = r8
            if (r5 == 0) goto L77
            goto L5d
        L8a:
            r0 = r8
            goto L1e
        L8c:
            r5 = r8
            if (r17 == 0) goto L90
            goto L12
        L90:
            r0 = -1
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.questionnaire.QuestionBulletHolderProviderFactory.LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme, X.0tB6):java.util.Map");
    }
}

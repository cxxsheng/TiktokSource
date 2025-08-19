package com.ss.android.ugc.aweme.ml.video.channel.repository.strategy;

import X.C1700680uFT;
import X.C19910412oV;
import X.C1B79;
import X.C1B7Q;
import X.C1B7R;
import X.C21331418Td;
import X.InterfaceC19910312oU;
import X.InterfaceC942300aWH;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheSetting;
import com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker;
import com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class BigAndStaggeredCardStrategy implements PageLayoutStrategy {
    public static volatile BigAndStaggeredCardStrategy LIZLLL;
    public final String LIZ = "origin_type";
    public boolean LIZIZ = true;
    public InterfaceC19910312oU LIZJ = C19910412oV.LIZ;

    public static BigAndStaggeredCardStrategy LJIJJ() {
        if (LIZLLL == null) {
            synchronized (BigAndStaggeredCardStrategy.class) {
                if (LIZLLL == null) {
                    LIZLLL = new BigAndStaggeredCardStrategy();
                }
            }
        }
        return LIZLLL;
    }

    @Override // X.InterfaceC2202891B3k
    public final int LJI() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final int getCacheSize() {
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final InterfaceC19910312oU LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final int getStyle() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<ElementPacker> LIZ() {
        return new ArrayList();
    }

    @Override // X.InterfaceC2202891B3k
    public final void LJIJI() {
        C1B79.LIZ(this);
        this.LIZIZ = true;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<ICardTransformer> LIZJ() {
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_ml_video_channel_repository_transformer_ICardTransformer = MonsterSingleTon.com_ss_android_ugc_aweme_ml_video_channel_repository_transformer_ICardTransformer(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_ml_video_channel_repository_transformer_ICardTransformer, "getServices(...)");
        return CollectionsKt___CollectionsKt.toList(setCom_ss_android_ugc_aweme_ml_video_channel_repository_transformer_ICardTransformer);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<C2Model> LJIIIIZZ() {
        int screenWidth = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
        ArrayList arrayList = new ArrayList();
        C1B7Q c1b7q = new C1B7Q();
        c1b7q.b = Integer.valueOf(screenWidth);
        arrayList.add(c1b7q);
        arrayList.add(new C1B7R(1.3333334f));
        arrayList.add(new C1B7R(0.75f));
        arrayList.add(new C1B7R(0.75f));
        arrayList.add(new C1B7R(1.3333334f));
        int i = 0;
        do {
            arrayList.add(new C1B7R(0.75f));
            i++;
        } while (i < 3);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy, X.InterfaceC2202891B3k
    public final List<Aweme> LIZIZ(List<? extends Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        return awemeList;
    }

    @Override // X.InterfaceC2202891B3k
    public final List<C2Model> LJIIJJI(List<? extends C2Model> list) {
        return C1B79.LJI(list);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final void LJIIZILJ(InterfaceC19910312oU interfaceC19910312oU) {
        Intrinsics.checkNotNullParameter(interfaceC19910312oU, "<set-?>");
        this.LIZJ = interfaceC19910312oU;
    }

    @Override // X.InterfaceC2202891B3k
    public final boolean LJIJ(List<? extends C2Model> cards) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        boolean zLIZ = C1700680uFT.LIZ(cards);
        boolean zLIZIZ = CacheSetting.LIZ().LIZIZ();
        if (!zLIZ && !zLIZIZ) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fd  */
    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy, X.InterfaceC2202891B3k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model> LJ(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r13) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.BigAndStaggeredCardStrategy.LJ(java.util.List):java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<InterfaceC942300aWH> LJIILLIIL(List<? extends C2Model> list, boolean z) {
        return C1B79.LIZJ(list);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.strategy.PageLayoutStrategy
    public final List<Aweme> LJIIIZ(List<? extends C2Model> cards, boolean z) {
        String str;
        String str2;
        ChanFeedVideoStruct chanFeedVideoStruct;
        ChanFeedVideoStruct chanFeedVideoStruct2;
        ChanFeedVideoStruct chanFeedVideoStruct3;
        Intrinsics.checkNotNullParameter(cards, "cards");
        List listLIZIZ = C1B79.LIZIZ(cards);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        Iterator it = ((ArrayList) listLIZIZ).iterator();
        while (true) {
            str = null;
            if (!it.hasNext()) {
                break;
            }
            Aweme aweme = (Aweme) it.next();
            String str3 = (String) aweme.getOtherParam(this.LIZ);
            if (str3 != null) {
                ChanFeedVideoStruct chanFeedVideoStruct4 = aweme.chanFeedVideo;
                if (chanFeedVideoStruct4 != null) {
                    str = chanFeedVideoStruct4.type;
                }
                if (!Intrinsics.areEqual(str3, str) && (chanFeedVideoStruct3 = aweme.chanFeedVideo) != null) {
                    chanFeedVideoStruct3.type = str3;
                }
            }
            arrayList.add(aweme);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filterCache, fromCheckRepeat = ");
        sb.append(z);
        sb.append(" first type = ");
        Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (aweme2 != null && (chanFeedVideoStruct2 = aweme2.chanFeedVideo) != null) {
            str2 = chanFeedVideoStruct2.type;
        } else {
            str2 = null;
        }
        sb.append(str2);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        if (z) {
            Aweme aweme3 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
            if (aweme3 != null && (chanFeedVideoStruct = aweme3.chanFeedVideo) != null) {
                str = chanFeedVideoStruct.type;
            }
            if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        return arrayList;
    }
}

package com.ss.android.ugc.aweme.c2page.impl.service;

import X.AbstractC2204171B8i;
import X.C0ME3;
import X.C0MEM;
import X.C1BA4;
import X.C1BA5;
import X.C1BA6;
import X.C1BA7;
import X.C1BAA;
import X.C1BAB;
import X.C1BAG;
import X.C1BAN;
import X.C1BAO;
import X.C1BAP;
import X.C1BAS;
import X.C1BAW;
import X.C1BAX;
import X.C1BCM;
import X.C1BE6;
import X.C1BEF;
import X.C20295014Mn;
import X.C2204241B8p;
import X.C2204551B9u;
import X.C2204561B9v;
import X.C2204581B9x;
import X.C2204781BAr;
import X.C2205251BCm;
import X.C2205781BEn;
import X.C2205791BEo;
import X.InterfaceC2204751BAo;
import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2feed.exp.C2FeedSearchExp;
import com.ss.android.ugc.aweme.c2feed.helper.C2GlobalVariable;
import com.ss.android.ugc.aweme.c2page.api.C2NitaViewTag;
import com.ss.android.ugc.aweme.c2page.api.IC2CardService;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2LightenResizeSetting;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2NitaPreloadContextOpt;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.interactive.user.UserInfoPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.FixSizeLinkedList;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.search.model.AfterFeedExtra;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes42.dex */
public final class C2CardServiceImpl implements IC2CardService {
    public static volatile C2CardServiceImpl LIZIZ;

    public static C2CardServiceImpl LJIILJJIL() {
        if (LIZIZ == null) {
            synchronized (C2CardServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2CardServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1BCm] */
    @Override // com.ss.android.ugc.aweme.c2page.api.IC2CardService
    public final C2205251BCm LIZ() {
        return new AbstractC2204171B8i() { // from class: X.1BCm
            @Override // X.AbstractC2204171B8i
            public final void onCardClick() {
                String aid;
                String aid2;
                super.onCardClick();
                Lazy lazy = C2GlobalVariable.LIZ;
                Aweme aweme = getAweme();
                if (aweme != null && (aid2 = aweme.getAid()) != null) {
                    C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                    String eventType = C569080MDn.LIZ(getPageContext());
                    c2VariableStore.getClass();
                    Intrinsics.checkNotNullParameter(eventType, "eventType");
                    FixSizeLinkedList<String> fixSizeLinkedList = C2VariableStore.LJIIIZ(eventType).LJIIIIZZ;
                    if (!fixSizeLinkedList.contains(aid2)) {
                        fixSizeLinkedList.add(aid2);
                    }
                    String eventType2 = C569080MDn.LIZ(getPageContext());
                    Intrinsics.checkNotNullParameter(eventType2, "eventType");
                    C2VariableStore.LJIIIZ(eventType2).LJIIIZ = true;
                }
                Aweme aweme2 = getAweme();
                if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                    C2VariableStore c2VariableStore2 = C2VariableStore.INSTANCE;
                    String strLIZ = C569080MDn.LIZ(getPageContext());
                    c2VariableStore2.getClass();
                    C2VariableStore.LJIIIIZZ(strLIZ, aid);
                    if (C2FeedSearchExp.LIZ() && (Intrinsics.areEqual(getCardContext().j, "static_video") || Intrinsics.areEqual(getCardContext().j, "playable_video") || Intrinsics.areEqual(getCardContext().j, "static_photo") || Intrinsics.areEqual(getCardContext().j, "playable_photos"))) {
                        C2GlobalVariable.LJI = new AfterFeedExtra.SugSource(aid, Long.valueOf(System.currentTimeMillis()));
                    }
                    SearchEntranceService.INSTANCE.getSearchC2VariableCollector().LJ(C569080MDn.LIZ(getPageContext()), aid, true);
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.14Mn] */
    @Override // com.ss.android.ugc.aweme.c2page.api.IC2CardService
    public final C20295014Mn LIZIZ() {
        return new AbstractC2204171B8i() { // from class: X.14Mn
            @Override // X.AbstractC2204171B8i
            public final void onCardClick() {
                String aid;
                super.onCardClick();
                Aweme aweme = getAweme();
                if (aweme != null && (aid = aweme.getAid()) != null) {
                    C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                    String value = getPageContext().getScene().getValue();
                    String strLJFF = C1671410tUG.LJFF(getAweme());
                    c2VariableStore.getClass();
                    C2VariableStore.LJ(value, aid, strLJFF);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2CardService
    public final List<C2205791BEo> LJFF() {
        List<C2205791BEo> list = C1BE6.LIZ;
        return C1BE6.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2CardService
    public final boolean LJIIIZ() {
        return C2LightenResizeSetting.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2CardService
    public final UserInfoPresenter LJIIJ() {
        return new UserInfoPresenter();
    }

    public static IC2CardService LJIILIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2CardService.class, false);
        if (serviceFromMap != null) {
            return (IC2CardService) serviceFromMap;
        }
        return LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2CardService
    public final C2Card LJIIL() {
        if (Intrinsics.areEqual("common_lynx", "common_lynx")) {
            return new C2204241B8p();
        }
        return new C1BAP();
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2CardService
    public final C2Section LIZJ() {
        C2204561B9v sectionType = C2204561B9v.LIZ;
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        if (Intrinsics.areEqual(sectionType, C2204581B9x.LIZ)) {
            return new C1BA6();
        }
        if (Intrinsics.areEqual(sectionType, sectionType)) {
            return new C1BA7();
        }
        if (Intrinsics.areEqual(sectionType, C2204551B9u.LIZ)) {
            return new C1BA4();
        }
        if (Intrinsics.areEqual(sectionType, C2204781BAr.LIZ)) {
            return new C1BAB();
        }
        if (Intrinsics.areEqual(sectionType, new C1BAG() { // from class: X.1BAs
        })) {
            return new C1BA5();
        }
        return new C1BA6();
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2CardService
    public final KClass<?> LJI(String cardType) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        if (Intrinsics.areEqual(cardType, "static_video")) {
            return Reflection.getOrCreateKotlinClass(C1BAP.class);
        }
        if (Intrinsics.areEqual(cardType, "static_photo")) {
            return Reflection.getOrCreateKotlinClass(C1BAW.class);
        }
        if (Intrinsics.areEqual(cardType, "static_live")) {
            return Reflection.getOrCreateKotlinClass(C1BAX.class);
        }
        if (Intrinsics.areEqual(cardType, "playable_video")) {
            return Reflection.getOrCreateKotlinClass(C1BAO.class);
        }
        if (Intrinsics.areEqual(cardType, "playable_photos")) {
            return Reflection.getOrCreateKotlinClass(C1BAS.class);
        }
        if (Intrinsics.areEqual(cardType, "playable_live")) {
            return Reflection.getOrCreateKotlinClass(C1BAN.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2CardService
    public final C1BAA LJII(final InterfaceC2204751BAo generator) {
        Intrinsics.checkNotNullParameter(generator, "generator");
        String strLIZ = generator.LIZ();
        if (Intrinsics.areEqual(strLIZ, "static_photo")) {
            return new C1BAW() { // from class: X.1BAl
                public final boolean p;
                public final String q;

                @Override // X.C1BAW, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final String LJJIJIIJIL() {
                    return this.q;
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final boolean LJJIL() {
                    return this.p;
                }

                @Override // X.C1BAW, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final boolean LJJIZ(Aweme aweme) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    return this.r.LIZIZ(aweme);
                }

                {
                    this.p = this.r.isFullSpan();
                    this.q = this.r.getCardType();
                }
            };
        }
        if (Intrinsics.areEqual(strLIZ, "static_live")) {
            return new C1BAX() { // from class: X.1BAk
                public final boolean p;
                public final String q;

                @Override // X.C1BAX, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final String LJJIJIIJIL() {
                    return this.q;
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final boolean LJJIL() {
                    return this.p;
                }

                @Override // X.C1BAX, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final boolean LJJIZ(Aweme aweme) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    return this.r.LIZIZ(aweme);
                }

                {
                    this.p = this.r.isFullSpan();
                    this.q = this.r.getCardType();
                }
            };
        }
        if (Intrinsics.areEqual(strLIZ, "playable_video")) {
            return new C1BAO() { // from class: X.1BAj
                public final boolean p;
                public final String q;

                @Override // X.C1BAO, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final String LJJIJIIJIL() {
                    return this.q;
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final boolean LJJIL() {
                    return this.p;
                }

                @Override // X.C1BAO, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final boolean LJJIZ(Aweme aweme) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    return this.r.LIZIZ(aweme);
                }

                {
                    this.p = this.r.isFullSpan();
                    this.q = this.r.getCardType();
                }
            };
        }
        if (Intrinsics.areEqual(strLIZ, "playable_photos")) {
            return new C1BAS() { // from class: X.1BAn
                public final boolean q;
                public final String r;

                @Override // X.C1BAS, X.C1BAW, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final String LJJIJIIJIL() {
                    return this.r;
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final boolean LJJIL() {
                    return this.q;
                }

                @Override // X.C1BAS, X.C1BAW, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final boolean LJJIZ(Aweme aweme) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    return this.s.LIZIZ(aweme);
                }

                {
                    this.q = this.s.isFullSpan();
                    this.r = this.s.getCardType();
                }
            };
        }
        if (Intrinsics.areEqual(strLIZ, "playable_live")) {
            return new C1BAN() { // from class: X.1BAi
                public final boolean p;
                public final String q;

                @Override // X.C1BAN, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final String LJJIJIIJIL() {
                    return this.q;
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final boolean LJJIL() {
                    return this.p;
                }

                @Override // X.C1BAN, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final boolean LJJIZ(Aweme aweme) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    return this.r.LIZIZ(aweme);
                }

                {
                    this.p = this.r.isFullSpan();
                    this.q = this.r.getCardType();
                }
            };
        }
        if (Intrinsics.areEqual(strLIZ, "base_card")) {
            return new C1BAA() { // from class: X.1BAh
                public final boolean o;
                public final String p;

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final String LJJIJIIJIL() {
                    return this.p;
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final boolean LJJIL() {
                    return this.o;
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
                public final boolean LJJIZ(Aweme aweme) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    return this.q.LIZIZ(aweme);
                }

                {
                    this.o = this.q.isFullSpan();
                    this.p = this.q.getCardType();
                }
            };
        }
        return new C1BAP() { // from class: X.1BAm
            public final boolean p;
            public final String q;

            @Override // X.C1BAP, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
            public final String LJJIJIIJIL() {
                return this.q;
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
            public final boolean LJJIL() {
                return this.p;
            }

            @Override // X.C1BAP, com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
            public final boolean LJJIZ(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return this.r.LIZIZ(aweme);
            }

            {
                this.p = this.r.isFullSpan();
                this.q = this.r.getCardType();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2CardService
    public final List<C2205791BEo> LJ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        List<C2205791BEo> list = C1BE6.LIZ;
        ArrayList arrayList = new ArrayList();
        if (Intrinsics.areEqual(eventType, C2Scene.HOMEPAGE_SQUARE.getValue())) {
            if (C2NitaPreloadContextOpt.LIZ()) {
                final int i = R.layout.__res_0x7f0d116c;
                C1BEF c1bef = new C1BEF(i) { // from class: X.14cI
                    public final Pair<Integer, String> a;

                    @Override // X.C1BEF
                    public final Pair<Integer, String> LIZ() {
                        return this.a;
                    }

                    {
                        this.a = new Pair<>(Integer.valueOf(i), "C2ArchContainerNitaView");
                    }
                };
                arrayList.add(new C2205791BEo(c1bef, c1bef.viewTag(), 1));
            }
            arrayList.add(new C2205791BEo(new C1BEF() { // from class: X.1BAd
                public final Pair<Integer, String> a = new Pair<>(Integer.valueOf(R.layout.__res_0x7f0d10f3), C2NitaViewTag.FRAGMENT_LAYOUT_NITA_VIEW.getTag());

                @Override // X.C1BEF
                public final Pair<Integer, String> LIZ() {
                    return this.a;
                }
            }, C2NitaViewTag.FRAGMENT_LAYOUT_NITA_VIEW.getTag(), 1));
            C1BE6.LIZ(arrayList);
            arrayList.add(new C2205791BEo(new C1BEF() { // from class: X.1BAe
                public final Pair<Integer, String> a = new Pair<>(Integer.valueOf(R.layout.__res_0x7f0d1128), C2NitaViewTag.SELECTED_MID_BTN_VIEW.getTag());

                @Override // X.C1BEF
                public final Pair<Integer, String> LIZ() {
                    return this.a;
                }
            }, C2NitaViewTag.SELECTED_MID_BTN_VIEW.getTag(), 1));
            arrayList.add(new C2205791BEo(new C1BEF() { // from class: X.1BAf
                public final Pair<Integer, String> a = new Pair<>(Integer.valueOf(R.layout.__res_0x7f0d112a), C2NitaViewTag.SELECTED_RIGHT_BTN_VIEW.getTag());

                @Override // X.C1BEF
                public final Pair<Integer, String> LIZ() {
                    return this.a;
                }
            }, C2NitaViewTag.SELECTED_RIGHT_BTN_VIEW.getTag(), 1));
            return arrayList;
        }
        if (Intrinsics.areEqual(eventType, C2Scene.HOMEPAGE_HANGOUT.getValue())) {
            final int i2 = R.layout.__res_0x7f0d1523;
            C1BEF c1bef2 = new C1BEF(i2) { // from class: X.14cI
                public final Pair<Integer, String> a;

                @Override // X.C1BEF
                public final Pair<Integer, String> LIZ() {
                    return this.a;
                }

                {
                    this.a = new Pair<>(Integer.valueOf(i2), "C2ArchContainerNitaView");
                }
            };
            arrayList.add(new C2205791BEo(c1bef2, c1bef2.viewTag(), 1));
            arrayList.add(new C2205791BEo(new C1BEF() { // from class: X.1BAd
                public final Pair<Integer, String> a = new Pair<>(Integer.valueOf(R.layout.__res_0x7f0d10f3), C2NitaViewTag.FRAGMENT_LAYOUT_NITA_VIEW.getTag());

                @Override // X.C1BEF
                public final Pair<Integer, String> LIZ() {
                    return this.a;
                }
            }, C2NitaViewTag.FRAGMENT_LAYOUT_NITA_VIEW.getTag(), 1));
            C1BE6.LIZ(arrayList);
            return arrayList;
        }
        arrayList.add(new C2205791BEo(new C1BEF() { // from class: X.1BAd
            public final Pair<Integer, String> a = new Pair<>(Integer.valueOf(R.layout.__res_0x7f0d10f3), C2NitaViewTag.FRAGMENT_LAYOUT_NITA_VIEW.getTag());

            @Override // X.C1BEF
            public final Pair<Integer, String> LIZ() {
                return this.a;
            }
        }, C2NitaViewTag.FRAGMENT_LAYOUT_NITA_VIEW.getTag(), 1));
        C1BE6.LIZ(arrayList);
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2CardService
    public final int LIZLLL(C2CardContext cardContext, C0ME3 archContext) {
        Intrinsics.checkNotNullParameter(archContext, "archContext");
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        C0MEM c0mem = archContext.getArguments().LIZ.LIZIZ.LIZ.LJ;
        if (c0mem == null || !c0mem.LIZIZ()) {
            return 0;
        }
        int iLIZ = cardContext.LIZ();
        int i = 0;
        for (int i2 = 0; i2 < iLIZ; i2++) {
            if (C1BCM.LJIILLIIL((Aweme) CollectionsKt___CollectionsKt.getOrNull(archContext.getDataContext(), i2))) {
                i--;
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005c  */
    @Override // com.ss.android.ugc.aweme.c2page.api.IC2CardService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme r14, java.lang.String r15) {
        /*
            r13 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r6 = "client_special_card_control"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r5 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService r1 = com.ss.android.ugc.aweme.awemeservice.RequestIdService.LJ()
            if (r1 == 0) goto L5c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r0 = r14.getAid()
            java.lang.String r0 = O.O.C(r0, r15)
            X.0Fyy r0 = r1.LIZLLL(r0)
            if (r0 == 0) goto L5c
            java.lang.String r1 = r0.LIZ
            if (r1 == 0) goto L5c
            int r0 = r1.length()
            if (r0 <= 0) goto L5c
        L33:
            X.0Ycn r0 = X.C1972707hK.LIZ
            java.lang.String r1 = r0.LIZIZ(r1)
            java.lang.String r0 = "log_pb"
            r5.appendParam(r0, r1)
            java.lang.String r1 = r14.getAid()
            java.lang.String r0 = "group_id"
            r5.appendParam(r0, r1)
            java.lang.String r0 = "enter_from"
            r5.appendParam(r0, r15)
            java.lang.String r1 = "not_show_reason"
            java.lang.String r0 = "concentration"
            r5.appendParam(r1, r0)
            int r1 = r14.getAwemeType()
            r0 = 145(0x91, float:2.03E-43)
            if (r1 != r0) goto L96
            goto L61
        L5c:
            java.lang.String r1 = r14.getRequestId()
            goto L33
        L61:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L83
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r14.feedEventCardInfo     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L73
            com.ss.ugc.aweme.FeedCardTemplateInfo r0 = r0.feedCardTemplate     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L73
            com.ss.ugc.aweme.FeedCardEventTrackInfo r0 = r0.eventTrack     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L73
            java.lang.String r0 = r0.businessInfo     // Catch: java.lang.Throwable -> L83
            if (r0 != 0) goto L75
        L73:
            java.lang.String r0 = "{}"
        L75:
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L83
            java.util.HashMap r0 = X.C399901aE.LIZ(r1)     // Catch: java.lang.Throwable -> L83
            r5.appendParam(r0)     // Catch: java.lang.Throwable -> L83
            kotlin.Result.m1866constructorimpl(r5)     // Catch: java.lang.Throwable -> L83
            goto L96
        L83:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.c2p.im.se.c2c1"
            java.lang.String r2 = "mlycarcon10"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L96:
            java.util.Map r7 = r5.builder()
            java.lang.String r8 = "com.ss.android.ugc.aweme.c2page.impl.service.C2CardServiceImpl"
            java.lang.String r9 = "com.ss.android.ugc.aweme.c2page.impl.service.C2CardServiceImpl"
            java.lang.String r10 = "mobLynxCardControl"
            java.lang.String r11 = "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.service.C2CardServiceImpl.LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2CardService
    public final void LJIIJJI(Context context, String eventType, Map<String, ? extends Object> extra) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C2205781BEn.LIZ(context, eventType, extra);
    }
}

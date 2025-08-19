package com.ss.android.ugc.aweme.teen.search.general.card.wiki;

import X.AbstractC1309930k5E;
import X.C1310450k64;
import X.C2203208dP;
import X.InterfaceC1067450dm8;
import X.InterfaceC1310170k5c;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.TeenMinorKnowledge;
import com.ss.android.ugc.aweme.teen.base.model.TeenWikiCard;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper;
import com.ss.android.ugc.aweme.teen.search.general.lynx.TeenBulletItemContainerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class WikiItemDelegate extends AbstractC1309930k5E<TeenWikiCard> implements InterfaceC1310170k5c {
    public TeenWikiCard c;
    public final Lazy d;
    public final Lazy e;

    @Override // X.AbstractC1309930k5E
    public final void LIZ() {
    }

    @Override // X.AbstractC1309930k5E
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1310170k5c
    public final void a0() {
    }

    @Override // X.InterfaceC1310170k5c
    public final List<View> getMobShowDetectViews() {
        return (List) this.e.getValue();
    }

    @Override // X.AbstractC1309930k5E
    public final void LIZLLL() {
        View view = this.a;
        TeenBulletItemContainerView teenBulletItemContainerView = (TeenBulletItemContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z6r);
        if (teenBulletItemContainerView != null) {
            AbsTeenBulletItemHelper<?> teenBulletItemHelper = (AbsTeenBulletItemHelper) this.d.getValue();
            Intrinsics.checkNotNullParameter(teenBulletItemHelper, "teenBulletItemHelper");
            teenBulletItemHelper.c = teenBulletItemContainerView;
            teenBulletItemHelper.b = CollectionsKt__CollectionsJVMKt.listOf(teenBulletItemContainerView);
            teenBulletItemContainerView.b = teenBulletItemHelper;
        }
        final WikiContentMobShowDetectView wikiContentMobShowDetectView = (WikiContentMobShowDetectView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4___res_0x7f0acab6);
        final C1310450k64 c1310450k64 = this.b;
        wikiContentMobShowDetectView.getClass();
        C2203208dP.LIZIZ(wikiContentMobShowDetectView, new InterfaceC1067450dm8() { // from class: X.0k6N
            @Override // X.InterfaceC1067450dm8
            public final ITrackContext mh() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 referrerTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 parentTrackNode() {
                TeenAmeBaseFragment teenAmeBaseFragment;
                C1310450k64 c1310450k642 = c1310450k64;
                if (c1310450k642 != null) {
                    teenAmeBaseFragment = c1310450k642.LIZ;
                } else {
                    teenAmeBaseFragment = null;
                }
                if (!(teenAmeBaseFragment instanceof InterfaceC1067450dm8)) {
                    return null;
                }
                return (InterfaceC1067450dm8) teenAmeBaseFragment;
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
            @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void w9(X.C03B7 r7) {
                /*
                    r6 = this;
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r4 = "show_type"
                    java.lang.String r2 = "encyclopedia"
                    r1 = 0
                    r3 = 0
                    java.lang.String r0 = "default"
                    r7.LIZJ(r2, r4, r3, r0)
                    java.lang.String r5 = "pedia_id"
                    com.ss.android.ugc.aweme.teen.search.general.card.wiki.WikiContentMobShowDetectView r0 = r2
                    com.ss.android.ugc.aweme.teen.base.model.TeenWikiCard r0 = r0.a
                    r4 = 1
                    if (r0 == 0) goto L89
                    com.ss.android.ugc.aweme.teen.TeenMinorKnowledge r0 = r0.getKnowledgeInfo()
                    if (r0 == 0) goto L89
                    boolean r0 = r0.isNewWiki()
                    if (r0 != r4) goto L89
                    com.ss.android.ugc.aweme.teen.search.general.card.wiki.WikiContentMobShowDetectView r0 = r2
                    com.ss.android.ugc.aweme.teen.base.model.TeenWikiCard r0 = r0.a
                    if (r0 == 0) goto L9a
                    com.ss.android.ugc.aweme.teen.TeenMinorKnowledge r0 = r0.getKnowledgeInfo()
                    if (r0 == 0) goto L9a
                    java.lang.Long r2 = r0.getNewWikiId()
                L35:
                    java.lang.String r0 = "default"
                    r7.LIZJ(r2, r5, r3, r0)
                    java.lang.String r5 = "knowledge_keyword_id"
                    com.ss.android.ugc.aweme.teen.search.general.card.wiki.WikiContentMobShowDetectView r0 = r2
                    com.ss.android.ugc.aweme.teen.base.model.TeenWikiCard r0 = r0.a
                    if (r0 == 0) goto L87
                    com.ss.android.ugc.aweme.teen.TeenMinorKnowledge r0 = r0.getKnowledgeInfo()
                    if (r0 == 0) goto L87
                    java.lang.Long r2 = r0.getPointId()
                L4c:
                    java.lang.String r0 = "default"
                    r7.LIZJ(r2, r5, r3, r0)
                    java.lang.String r2 = "knowledge_keyword_title"
                    com.ss.android.ugc.aweme.teen.search.general.card.wiki.WikiContentMobShowDetectView r0 = r2
                    com.ss.android.ugc.aweme.teen.base.model.TeenWikiCard r0 = r0.a
                    if (r0 == 0) goto L63
                    com.ss.android.ugc.aweme.teen.TeenMinorKnowledge r0 = r0.getKnowledgeInfo()
                    if (r0 == 0) goto L63
                    java.lang.String r1 = r0.getTitle()
                L63:
                    java.lang.String r0 = "default"
                    r7.LIZJ(r1, r2, r3, r0)
                    java.lang.String r2 = "encyclopedia_type"
                    com.ss.android.ugc.aweme.teen.search.general.card.wiki.WikiContentMobShowDetectView r0 = r2
                    com.ss.android.ugc.aweme.teen.base.model.TeenWikiCard r0 = r0.a
                    if (r0 == 0) goto L7d
                    com.ss.android.ugc.aweme.teen.TeenMinorKnowledge r0 = r0.getKnowledgeInfo()
                    if (r0 == 0) goto L7d
                    boolean r0 = r0.isNewWiki()
                    if (r0 != r4) goto L7d
                    r4 = 2
                L7d:
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
                    java.lang.String r0 = "default"
                    r7.LIZJ(r1, r2, r3, r0)
                    return
                L87:
                    r2 = r1
                    goto L4c
                L89:
                    com.ss.android.ugc.aweme.teen.search.general.card.wiki.WikiContentMobShowDetectView r0 = r2
                    com.ss.android.ugc.aweme.teen.base.model.TeenWikiCard r0 = r0.a
                    if (r0 == 0) goto L9a
                    com.ss.android.ugc.aweme.teen.TeenMinorKnowledge r0 = r0.getKnowledgeInfo()
                    if (r0 == 0) goto L9a
                    java.lang.Long r2 = r0.getWikiId()
                    goto L35
                L9a:
                    r2 = r1
                    goto L35
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1310640k6N.w9(X.03B7):void");
            }
        });
        ((WikiRecommendMobShowDetectView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4_e_res_0x7f0acabb)).a = this.b;
        C2203208dP.LIZIZ(this.a, new InterfaceC1067450dm8() { // from class: X.0k6I
            @Override // X.InterfaceC1067450dm8
            public final ITrackContext mh() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 referrerTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 parentTrackNode() {
                TeenAmeBaseFragment teenAmeBaseFragment;
                C1310450k64 c1310450k642 = this.a.b;
                if (c1310450k642 != null) {
                    teenAmeBaseFragment = c1310450k642.LIZ;
                } else {
                    teenAmeBaseFragment = null;
                }
                if (!(teenAmeBaseFragment instanceof InterfaceC1067450dm8)) {
                    return null;
                }
                return (InterfaceC1067450dm8) teenAmeBaseFragment;
            }

            @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
            public final void w9(C03B7 params) {
                String strOptString;
                JSONObject mobData;
                Intrinsics.checkNotNullParameter(params, "params");
                params.LIZJ("general_search", "enter_from", false, "default");
                TeenWikiCard teenWikiCard = this.a.c;
                if (teenWikiCard != null && (mobData = teenWikiCard.getMobData()) != null) {
                    strOptString = mobData.optString("search_attach_info");
                } else {
                    strOptString = null;
                }
                params.LIZJ(strOptString, "search_attach_info", false, "default");
            }
        });
        ((AbsTeenBulletItemHelper) this.d.getValue()).LJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WikiItemDelegate(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.d = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 949));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(itemView, 539));
    }

    @Override // X.AbstractC1309930k5E
    public final void LIZIZ(int i, Object obj) {
        final TeenWikiCard teenWikiCard = (TeenWikiCard) obj;
        if (teenWikiCard != null) {
            this.c = teenWikiCard;
            ((AbsTeenBulletItemHelper) this.d.getValue()).LIZIZ(teenWikiCard);
            View view = this.a;
            ((WikiContentMobShowDetectView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4___res_0x7f0acab6)).a = teenWikiCard;
            final WikiRecommendMobShowDetectView wikiRecommendMobShowDetectView = (WikiRecommendMobShowDetectView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4_e_res_0x7f0acabb);
            wikiRecommendMobShowDetectView.getClass();
            C2203208dP.LIZIZ(wikiRecommendMobShowDetectView, new InterfaceC1067450dm8() { // from class: X.08dG
                @Override // X.InterfaceC1067450dm8
                public final ITrackContext mh() {
                    return null;
                }

                @Override // X.InterfaceC1067450dm8
                public final InterfaceC1067450dm8 referrerTrackNode() {
                    return null;
                }

                @Override // X.InterfaceC1067450dm8
                public final InterfaceC1067450dm8 parentTrackNode() {
                    TeenAmeBaseFragment teenAmeBaseFragment;
                    C1310450k64 c1310450k64 = wikiRecommendMobShowDetectView.a;
                    if (c1310450k64 != null) {
                        teenAmeBaseFragment = c1310450k64.LIZ;
                    } else {
                        teenAmeBaseFragment = null;
                    }
                    if (!(teenAmeBaseFragment instanceof InterfaceC1067450dm8)) {
                        return null;
                    }
                    return (InterfaceC1067450dm8) teenAmeBaseFragment;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
                @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
                public final void w9(C03B7 params) {
                    int size;
                    Object objEmptyList;
                    List<TeenMinorKnowledge> relatedKnowledgeList;
                    long jLongValue;
                    List<TeenMinorKnowledge> relatedKnowledgeList2;
                    Intrinsics.checkNotNullParameter(params, "params");
                    TeenWikiCard teenWikiCard2 = teenWikiCard;
                    if (teenWikiCard2 != null && (relatedKnowledgeList2 = teenWikiCard2.getRelatedKnowledgeList()) != null) {
                        size = relatedKnowledgeList2.size();
                    } else {
                        size = 0;
                    }
                    params.LIZJ(Integer.valueOf(size), "pedia_num", false, "default");
                    TeenWikiCard teenWikiCard3 = teenWikiCard;
                    if (teenWikiCard3 != null && (relatedKnowledgeList = teenWikiCard3.getRelatedKnowledgeList()) != null) {
                        objEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(relatedKnowledgeList, 10));
                        Iterator<T> it = relatedKnowledgeList.iterator();
                        while (it.hasNext()) {
                            Long wikiId = ((TeenMinorKnowledge) it.next()).getWikiId();
                            if (wikiId != null) {
                                jLongValue = wikiId.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            objEmptyList.add(Long.valueOf(jLongValue));
                        }
                    } else {
                        objEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    params.LIZJ(objEmptyList.toString(), "pedia_id_list", false, "default");
                }
            });
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4_e_res_0x7f0acabb);
            List<TeenMinorKnowledge> relatedKnowledgeList = teenWikiCard.getRelatedKnowledgeList();
            int i2 = 0;
            if (relatedKnowledgeList == null || relatedKnowledgeList.isEmpty()) {
                i2 = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
        }
    }
}

package com.ss.android.ugc.aweme.im.sdk.relations.core;

import X.C0FQF;
import X.C1723450uqC;
import X.C1743730vMu;
import X.C1838840xqJ;
import X.C1839710xri;
import X.C1845130y0S;
import X.C1845150y0U;
import X.C1845220y0b;
import X.C1845230y0c;
import X.C1845240y0d;
import X.C1845280y0h;
import X.C1845300y0j;
import X.C1845360y0p;
import X.C1845370y0q;
import X.C1849720y7r;
import X.C1855070yGU;
import X.C194974119t;
import X.C20433414qf;
import X.C381270EqQ;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.ABIncentiveChatCommonExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareListSortExp;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader;
import com.ss.android.ugc.aweme.im.sdk.relations.core.core.IncentiveChatForceInsertLoader;
import com.ss.android.ugc.aweme.im.sdk.relations.core.core.IntimateGroupLoader;
import com.ss.android.ugc.aweme.im.sdk.relations.core.core.LoaderProvider;
import com.ss.android.ugc.aweme.im.sdk.relations.core.core.MyFansGroupLoader;
import com.ss.android.ugc.aweme.im.selectpanel.FollowLoader;
import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.im.selectpanel.MixedLoader;
import com.ss.android.ugc.aweme.im.selectpanel.RecentLoader;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.contact.model.ContactFollowCondition;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IImShareService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS163S1200000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SharePanelRelationModel extends SupportSearchRelationModel {
    public final IntimateGroupLoader A;
    public final IncentiveChatForceInsertLoader B;
    public final LoaderProvider<IMContact> C;
    public CombinedLoader<IMContact> D;

    /* renamed from: m, reason: collision with root package name */
    public final int f10803m;
    public final List<ContactFollowCondition> n;
    public final List<ContactFollowCondition> o;
    public final MyFansGroupLoader p;
    public List<String> q;
    public final List<ContactFollowCondition> r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final FollowLoader f10804t;
    public final FollowLoader u;
    public final FollowLoader v;
    public final Lazy w;
    public final List<? extends IMContact> x;
    public List<IMContact> y;
    public List<IMContact> z;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.BaseRelationModel
    public final Unit LJII() {
        IImShareService shareService;
        if (!this.b.LJJIIZI) {
            IMLog.e("use old model", new Exception());
        }
        IIMInternalService iIMInternalService = IMInternalProxy.get();
        if (iIMInternalService != null && (shareService = iIMInternalService.getShareService()) != null) {
            shareService.LJLIIIL();
        }
        return super.LJII();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.BaseRelationModel
    public final CombinedLoader LJIIIIZZ() {
        CombinedLoader<IMContact> combinedLoader = this.D;
        if (combinedLoader != null) {
            Intrinsics.checkNotNull(combinedLoader);
            return combinedLoader;
        }
        C1845150y0U c1845150y0U = new C1845150y0U();
        LoaderProvider provider = this.C;
        Intrinsics.checkNotNullParameter(provider, "provider");
        c1845150y0U.LIZ.LIZIZ = provider;
        c1845150y0U.LIZ.LIZJ = new SharePanelRelationModel$requireLoader$1(this);
        c1845150y0U.LIZ.LJ = new SharePanelRelationModel$requireLoader$2(this);
        c1845150y0U.LIZ(this);
        C0FQF c0fqf = new C0FQF("SharePanelRelationModel-data", this.a);
        CombinedLoader combinedLoader2 = c1845150y0U.LIZ;
        combinedLoader2.LJIIL = c0fqf;
        this.D = combinedLoader2;
        Intrinsics.checkNotNull(combinedLoader2);
        return combinedLoader2;
    }

    public static void LJIILJJIL(List list) {
        int i;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            IMContact iMContact = (IMContact) list.get(i2);
            if (i2 == 0) {
                i = 23;
            } else {
                i = 24;
            }
            iMContact.setType(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.BaseRelationModel, X.InterfaceC1845330y0m
    public final void onLoadError(Throwable t2) {
        IImShareService shareService;
        Intrinsics.checkNotNullParameter(t2, "t");
        super.onLoadError(t2);
        IIMInternalService iIMInternalService = IMInternalProxy.get();
        if (iIMInternalService != null && (shareService = iIMInternalService.getShareService()) != null) {
            shareService.LJIIJJI();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharePanelRelationModel(String source, RelationFilterParams parameters) {
        this(source, parameters, 25);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
    }

    public static void LJIIL(List list, List list2) {
        int size;
        if (list2 != null && !list2.isEmpty()) {
            int[] iArrLIZ = ABIncentiveChatCommonExp.LIZ();
            int i = 0;
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                IMContact iMContact = (IMContact) obj;
                if (iArrLIZ.length <= i || iMContact == null || (size = iArrLIZ[i]) < 0) {
                    return;
                }
                String strLJI = C1839710xri.LJI(iMContact, "");
                boolean z = false;
                int i3 = 0;
                for (Object obj2 : CollectionsKt___CollectionsKt.toList(list)) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    IMContact iMContact2 = (IMContact) obj2;
                    if (Intrinsics.areEqual(C1839710xri.LJI(iMContact2, ""), strLJI)) {
                        if (i3 > size) {
                            list.remove(i3);
                            list.add(size, iMContact2);
                        }
                        z = true;
                    }
                    i3 = i4;
                }
                if (!z) {
                    if (size > list.size()) {
                        size = list.size();
                    }
                    list.add(size, iMContact);
                }
                i = i2;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.BaseRelationModel, X.InterfaceC1845330y0m
    public final void CO(List<IMContact> list, boolean z) {
        List<IMContact> mutableList;
        IImShareService shareService;
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (IMContact iMContact : list) {
            if (iMContact instanceof IMUser) {
                IMUser iMUser = (IMUser) iMContact;
                if (iMUser.isBlock()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Share panel SharePanelRelationModel filterAfterLoad isBlock ");
                    sb.append(iMUser.getUid());
                    sb.append(' ');
                    sb.append(iMUser.getDisplayName());
                    IMLog.i(StringBuilderCache.release(sb));
                } else if (this.b.LJIJ && CollectionsKt___CollectionsKt.contains(C1849720y7r.LIZIZ(true), iMUser.getUid())) {
                    arrayList2.add(iMContact);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Share panel SharePanelRelationModel filterAfterLoad isReduced ");
                    sb2.append(iMUser.getUid());
                    sb2.append(' ');
                    sb2.append(iMUser.getDisplayName());
                    IMLog.i(StringBuilderCache.release(sb2));
                } else {
                    arrayList.add(iMContact);
                }
            } else {
                if (iMContact instanceof IMConversation) {
                    IMConversation iMConversation = (IMConversation) iMContact;
                    if (iMConversation.isGroupChat() && this.b.LJIJJ) {
                        IMLog.i("Share panel SharePanelRelationModel filterAfterLoad filterGroup");
                    } else if (this.b.LJIJ) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        String conversationId = iMConversation.getConversationId();
                        conversationId.toString();
                        if (linkedHashSet.contains(conversationId)) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Share panel SharePanelRelationModel filterAfterLoad groupReduce ");
                            sb3.append(iMConversation.getConversationId());
                            sb3.append(' ');
                            sb3.append(iMConversation.getConversationName());
                            IMLog.i(StringBuilderCache.release(sb3));
                        }
                    }
                }
                arrayList.add(iMContact);
            }
        }
        C1845360y0p c1845360y0p = new C1845360y0p(arrayList, arrayList2);
        List<IMContact> list2 = c1845360y0p.LIZ;
        if (this.b.LJIJI) {
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (IMContact iMContact2 : list2) {
                if (iMContact2.getType() != 24 && iMContact2.getType() != 23) {
                    arrayList3.add(iMContact2);
                } else {
                    arrayList4.add(iMContact2);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            arrayList5.addAll(C1839710xri.LJ(arrayList3));
            arrayList5.addAll(C1839710xri.LJ(arrayList4));
            mutableList = arrayList5;
        } else {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) C1839710xri.LJ(list2));
        }
        try {
            LJIILIIL(mutableList, this.y);
            LJIIL(mutableList, this.z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.co.sha79", "olosu", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
        }
        List<IMContact> mutableList2 = mutableList;
        if (this.b.LJIJJ) {
            ArrayList arrayList6 = new ArrayList();
            for (Object obj : mutableList) {
                IMContact iMContact3 = (IMContact) obj;
                if (!(iMContact3 instanceof IMConversation) || !((IMConversation) iMContact3).isGroupChat()) {
                    arrayList6.add(obj);
                }
            }
            mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList6);
        }
        C1849720y7r.LIZ.LIZ("SharePanelRelationModel loadsuccess", mutableList2);
        IMLog.i("Share panel SharePanelRelationModel loadsuccess: maxShareUserCount " + this.f10803m);
        List<IMContact> mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.take(mutableList2, this.f10803m));
        List<IMContact> list3 = c1845360y0p.LIZIZ;
        Intrinsics.checkNotNullParameter(list3, "list");
        ((List) this.e.getValue()).clear();
        ((List) this.e.getValue()).addAll(list3);
        IIMInternalService iIMInternalService = IMInternalProxy.get();
        if (iIMInternalService != null && (shareService = iIMInternalService.getShareService()) != null) {
            shareService.LJIIJJI();
        }
        super.CO(mutableList3, false);
    }

    public final void LJIILIIL(List<IMContact> list, List<IMContact> list2) {
        IMConversation iMConversation;
        String conversationId;
        Conversation conversationLJII;
        long createdAt;
        IMConversation iMConversation2;
        if (this.A != null && !list2.isEmpty()) {
            ((ArrayList) C1743730vMu.LIZ).clear();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C1839710xri.LJI((IMContact) it.next(), ""));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                IMContact iMContact = (IMContact) obj;
                if ((iMContact instanceof IMConversation) && !new LinkedHashSet().contains(((IMConversation) iMContact).getConversationId())) {
                    arrayList2.add(obj);
                }
            }
            Iterator it2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2).iterator();
            String conversationId2 = null;
            if (4 <= list.size()) {
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                IMContact iMContact2 = list.get(3);
                if ((iMContact2 instanceof IMConversation) && (iMConversation2 = (IMConversation) iMContact2) != null) {
                    conversationId2 = iMConversation2.getConversationId();
                }
                Conversation conversationLJII2 = c20433414qfLIZ.LJII(conversationId2);
                if (conversationLJII2 != null && ConversationExtKt.LL(conversationLJII2)) {
                    return;
                }
            }
            while (it2.hasNext()) {
                IMContact iMContact3 = (IMContact) it2.next();
                if ((iMContact3 instanceof IMConversation) && (iMConversation = (IMConversation) iMContact3) != null && (conversationId = iMConversation.getConversationId()) != null && (conversationLJII = C1723450uqC.LIZ().LJII(conversationId)) != null && ConversationExtKt.LL(conversationLJII) && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversationLJII)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Message lastMessage = conversationLJII.getLastMessage();
                    if (lastMessage != null) {
                        createdAt = lastMessage.getCreatedAt();
                    } else {
                        createdAt = 0;
                    }
                    if (jCurrentTimeMillis - createdAt > 1209600000) {
                        continue;
                    } else if (arrayList.contains(C1839710xri.LJI(iMContact3, ""))) {
                        int iIndexOf = arrayList.indexOf(C1839710xri.LJI(iMContact3, ""));
                        if (iIndexOf > 3) {
                            list.remove(iIndexOf);
                            list.add(3, iMContact3);
                            ((ArrayList) C1743730vMu.LIZ).add(conversationId);
                            it2.remove();
                            return;
                        }
                        it2.remove();
                    } else {
                        if (4 <= list.size()) {
                            list.add(3, iMContact3);
                        } else {
                            list.add(iMContact3);
                        }
                        ((ArrayList) C1743730vMu.LIZ).add(conversationId);
                        it2.remove();
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePanelRelationModel(String source, RelationFilterParams parameters, int i) {
        String sortWeightSql;
        List<ContactFollowCondition> listLIZIZ;
        boolean z;
        boolean z2;
        IncentiveChatForceInsertLoader incentiveChatForceInsertLoader;
        super(source, parameters);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.f10803m = i;
        String followEachOtherSql = C194974119t.LJIIIZ();
        List<ContactFollowCondition> listLIZ = C381270EqQ.LIZ();
        this.n = listLIZ;
        String followOneSql = C194974119t.LJIIJ();
        List<ContactFollowCondition> listListOf = CollectionsKt__CollectionsJVMKt.listOf(ContactFollowCondition.SingleFollow);
        this.o = listListOf;
        MyFansGroupLoader myFansGroupLoader = new C1845240y0d(source).LIZ;
        this.p = myFansGroupLoader;
        if (parameters.LIZIZ) {
            sortWeightSql = C194974119t.LJIIIZ();
        } else {
            sortWeightSql = C194974119t.LJIIJJI();
        }
        if (parameters.LIZIZ) {
            listLIZIZ = C381270EqQ.LIZ();
        } else {
            listLIZIZ = C381270EqQ.LIZIZ();
        }
        this.r = listLIZIZ;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS163S1200000_36(source, this, parameters, 16));
        this.s = lazy;
        C1845300y0j c1845300y0j = new C1845300y0j(source);
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(this, 698);
        RecentLoader recentLoader = c1845300y0j.LIZ;
        recentLoader.LJIIIZ = aLambdaS867S0100000_36;
        recentLoader.LJIIJ = -1;
        c1845300y0j.LIZIZ(new ALambdaS920S0100000_36(parameters, 358));
        c1845300y0j.LJFF(new ALambdaS920S0100000_36(parameters, 359));
        c1845300y0j.LIZ(new ALambdaS920S0100000_36(parameters, 360));
        c1845300y0j.LJ(new ALambdaS920S0100000_36(parameters, 361));
        RecentLoader recentLoader2 = c1845300y0j.LIZ;
        C1845220y0b c1845220y0b = new C1845220y0b(source, -1);
        c1845220y0b.LIZ.LJIIIZ = new ALambdaS867S0100000_36(this, 696);
        RelationFilterParams relationFilterParams = this.b;
        Aweme aweme = relationFilterParams.LJJIJ;
        String str = relationFilterParams.LJJIJIIJI;
        if (aweme != null && str != null && PlatformAbility.LIZIZ.getFlowBiz().LJ(aweme, str)) {
            z = true;
        } else {
            z = false;
        }
        c1845220y0b.LIZ.LJIILLIIL = z;
        c1845220y0b.LIZIZ(new ALambdaS920S0100000_36(parameters, 354));
        c1845220y0b.LIZ(new ALambdaS920S0100000_36(parameters, 355));
        MixedLoader mixedLoader = c1845220y0b.LIZ;
        C1845230y0c c1845230y0c = new C1845230y0c(parameters.LJJIJIIJIL, source);
        c1845230y0c.LIZ.LJIIIZ = new ALambdaS867S0100000_36(this, 697);
        RelationFilterParams relationFilterParams2 = this.b;
        Aweme aweme2 = relationFilterParams2.LJJIJ;
        String str2 = relationFilterParams2.LJJIJIIJI;
        if (aweme2 != null && str2 != null && PlatformAbility.LIZIZ.getFlowBiz().LJ(aweme2, str2)) {
            z2 = true;
        } else {
            z2 = false;
        }
        c1845230y0c.LIZ.LJIILLIIL = z2;
        c1845230y0c.LIZIZ(new ALambdaS920S0100000_36(parameters, 356));
        c1845230y0c.LIZ(new ALambdaS920S0100000_36(parameters, 357));
        C1845130y0S c1845130y0SLIZ = C1845370y0q.LIZ(source);
        Intrinsics.checkNotNullExpressionValue(followEachOtherSql, "followEachOtherSql");
        c1845130y0SLIZ.LJII(followEachOtherSql);
        c1845130y0SLIZ.LJI(listLIZ);
        c1845130y0SLIZ.LIZ.LJIIL = false;
        c1845130y0SLIZ.LIZ.LJIIIZ = new ALambdaS867S0100000_36(this, 695);
        c1845130y0SLIZ.LIZLLL(100);
        c1845130y0SLIZ.LIZ(new ALambdaS920S0100000_36(parameters, 353));
        FollowLoader followLoader = c1845130y0SLIZ.LIZ;
        this.f10804t = followLoader;
        C1845130y0S c1845130y0SLIZ2 = C1845370y0q.LIZ(source);
        Intrinsics.checkNotNullExpressionValue(followOneSql, "followOneSql");
        c1845130y0SLIZ2.LJII(followOneSql);
        c1845130y0SLIZ2.LJI(listListOf);
        c1845130y0SLIZ2.LIZ.LJIIL = false;
        c1845130y0SLIZ2.LIZ.LJIIIZ = new ALambdaS867S0100000_36(this, 694);
        c1845130y0SLIZ2.LIZLLL(100);
        c1845130y0SLIZ2.LIZ(new ALambdaS920S0100000_36(parameters, 352));
        FollowLoader followLoader2 = c1845130y0SLIZ2.LIZ;
        this.u = followLoader2;
        C1845130y0S c1845130y0SLIZ3 = C1845370y0q.LIZ(source);
        ALambdaS867S0100000_36 aLambdaS867S0100000_362 = new ALambdaS867S0100000_36(this, 699);
        FollowLoader followLoader3 = c1845130y0SLIZ3.LIZ;
        followLoader3.LJIIIZ = aLambdaS867S0100000_362;
        followLoader3.LJIIL = true;
        Intrinsics.checkNotNullExpressionValue(sortWeightSql, "sortWeightSql");
        c1845130y0SLIZ3.LJII(sortWeightSql);
        c1845130y0SLIZ3.LJI(listLIZIZ);
        c1845130y0SLIZ3.LIZLLL(i);
        c1845130y0SLIZ3.LIZ(new ALambdaS920S0100000_36(parameters, 362));
        this.v = c1845130y0SLIZ3.LIZ;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS561S0200000_36(parameters, this, 139));
        this.w = lazy2;
        this.x = CollectionsKt__CollectionsKt.emptyList();
        this.y = new ArrayList();
        IntimateGroupLoader intimateGroupLoader = new C1845280y0h().LIZ;
        this.A = intimateGroupLoader;
        if (C1855070yGU.LIZIZ.share().LIZIZ() && parameters.LJJIIZ) {
            incentiveChatForceInsertLoader = new IncentiveChatForceInsertLoader();
        } else {
            incentiveChatForceInsertLoader = null;
        }
        this.B = incentiveChatForceInsertLoader;
        LoaderProvider<IMContact> loaderProvider = new LoaderProvider<>();
        if (intimateGroupLoader != null) {
            loaderProvider.LIZ(intimateGroupLoader);
        }
        if (incentiveChatForceInsertLoader != null) {
            loaderProvider.LIZ(incentiveChatForceInsertLoader);
        }
        if (parameters.LJIIJ) {
            loaderProvider.LIZ(myFansGroupLoader);
        }
        if (!parameters.LJII && (IMShareListSortExp.LIZ() == 3 || IMShareListSortExp.LIZ() == 1)) {
            loaderProvider.LIZ((Loader) lazy.getValue());
        }
        loaderProvider.LIZ(mixedLoader);
        loaderProvider.LIZ(recentLoader2);
        loaderProvider.LIZ(followLoader);
        if (!parameters.LIZIZ) {
            loaderProvider.LIZ(followLoader2);
        }
        Map<String, String> map = parameters.LJIILJJIL;
        if (map != null && !map.isEmpty()) {
            loaderProvider.LIZ((Loader) lazy2.getValue());
        }
        this.C = loaderProvider;
    }
}

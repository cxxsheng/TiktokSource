package com.ss.android.ugc.aweme.im.sdk.relations.core;

import X.AbstractC1845120y0R;
import X.C0FQF;
import X.C1754620veT;
import X.C1839710xri;
import X.C1845130y0S;
import X.C1845150y0U;
import X.C1845220y0b;
import X.C1845290y0i;
import X.C1845300y0j;
import X.C1845370y0q;
import X.C194974119t;
import X.C381270EqQ;
import X.InterfaceC1845330y0m;
import X.InterfaceC1845380y0r;
import X.InterfaceC1845390y0s;
import X.InterfaceC375380Egv;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareListSortExp;
import com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader;
import com.ss.android.ugc.aweme.im.sdk.relations.core.core.LoaderProvider;
import com.ss.android.ugc.aweme.im.sdk.relations.core.core.MyOwnNormalGroupLoader;
import com.ss.android.ugc.aweme.im.sdk.relations.core.core.RecommendFansLoader;
import com.ss.android.ugc.aweme.im.selectpanel.FollowLoader;
import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.im.selectpanel.MixedLoader;
import com.ss.android.ugc.aweme.im.selectpanel.RecentLoader;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.contact.model.ContactFollowCondition;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS163S1200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SortWeightRelationModel extends SupportSearchRelationModel implements InterfaceC375380Egv {
    public static final /* synthetic */ int w = 0;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10805m;
    public final Lazy n;
    public final List<ContactFollowCondition> o;
    public final Lazy p;
    public final MixedLoader q;
    public final FollowLoader r;
    public final RecommendFansLoader s;

    /* renamed from: t, reason: collision with root package name */
    public final RecentLoader f10806t;
    public final LoaderProvider<IMContact> u;
    public CombinedLoader<IMContact> v;

    @Override // X.InterfaceC375380Egv
    public final void LJFF() {
        this.c = null;
    }

    @Override // X.InterfaceC375380Egv
    public final void LIZLLL() {
        LJI();
    }

    @Override // X.InterfaceC375380Egv
    public final void refreshData() {
        LJII();
    }

    @Override // X.InterfaceC375380Egv
    public final void LIZJ() {
        this.k = null;
        ((CompositeDisposable) this.l.getValue()).clear();
    }

    public final List<Integer> LJIILIIL() {
        return (List) this.f10805m.getValue();
    }

    public final List<String> LJIILJJIL() {
        return (List) this.n.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.BaseRelationModel
    public final Unit LJII() {
        LJIILJJIL().clear();
        LJIILIIL().clear();
        return super.LJII();
    }

    public final boolean LJIIZILJ() {
        if (this.b.LJII) {
            return false;
        }
        if (IMShareListSortExp.LIZ() != 3 && IMShareListSortExp.LIZ() != 1) {
            return false;
        }
        int i = this.b.LIZ;
        if (i != 1 && i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.BaseRelationModel
    public final CombinedLoader LJIIIIZZ() {
        CombinedLoader<IMContact> combinedLoader = this.v;
        if (combinedLoader != null) {
            Intrinsics.checkNotNull(combinedLoader);
            return combinedLoader;
        }
        C1845150y0U c1845150y0U = new C1845150y0U();
        LoaderProvider provider = this.u;
        Intrinsics.checkNotNullParameter(provider, "provider");
        c1845150y0U.LIZ.LIZIZ = provider;
        c1845150y0U.LIZ.LJ = new SortWeightRelationModel$requireLoader$loaderBuilder$1(this);
        c1845150y0U.LIZ(this);
        c1845150y0U.LIZ.LJIIIZ = this.h;
        String scene = this.b.LJIIJJI;
        Intrinsics.checkNotNullParameter(scene, "scene");
        c1845150y0U.LIZ.LIZLLL = scene;
        if (!Intrinsics.areEqual(this.a, "SearchShareListViewModel-global")) {
            c1845150y0U.LIZ.LJIIL = new C0FQF("SortWeightRelationModel", String.valueOf(this.b.LJIILL));
        }
        if (this.b.LJJIIJ) {
            c1845150y0U.LIZ.LJFF = new ALambdaS920S0100000_36(this, 375);
        }
        CombinedLoader combinedLoader2 = c1845150y0U.LIZ;
        this.v = combinedLoader2;
        Intrinsics.checkNotNull(combinedLoader2);
        return combinedLoader2;
    }

    public static List LJIILLIIL(List list) {
        return C1839710xri.LJ(list);
    }

    @Override // X.InterfaceC375380Egv
    public final void LJ(InterfaceC1845330y0m<IMContact> subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        this.c = subscriber;
    }

    @Override // X.InterfaceC375380Egv
    public final void LIZIZ(final InterfaceC1845380y0r subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        this.k = new InterfaceC1845390y0s() { // from class: X.0y0o
            @Override // X.InterfaceC1845390y0s
            public final void D2(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                subscriber.D2(t2);
            }

            @Override // X.InterfaceC1845390y0s
            public final void LLI(String keyword, List list) {
                Intrinsics.checkNotNullParameter(list, "list");
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                subscriber.LLI(keyword, list);
            }
        };
    }

    public static String LJIIL(Object obj) {
        if (obj instanceof IMUser) {
            return C1754620veT.LIZJ(((IMContact) obj).getUidS());
        }
        if (obj instanceof IMConversation) {
            String conversationId = ((IMConversation) obj).getConversationId();
            Intrinsics.checkNotNull(conversationId);
            return conversationId;
        }
        return "";
    }

    public final void LJIILL(List<IMContact> list) {
        int size = list.size();
        String str = null;
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            IMContact iMContact = list.get(i2);
            Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
            String initialLetter = ((IMUser) iMContact).getInitialLetter();
            if (!TextUtils.isEmpty(initialLetter)) {
                if (str != null && !TextUtils.equals(initialLetter, str)) {
                    LJIILJJIL().add(str);
                    LJIILIIL().add(Integer.valueOf(i));
                    i = 1;
                } else {
                    i++;
                }
                if (i2 == list.size() - 1) {
                    List<String> listLJIILJJIL = LJIILJJIL();
                    Intrinsics.checkNotNull(initialLetter);
                    listLJIILJJIL.add(initialLetter);
                    LJIILIIL().add(Integer.valueOf(i));
                }
                str = initialLetter;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d8  */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.BaseRelationModel, X.InterfaceC1845330y0m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CO(java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r10, boolean r11) {
        /*
            r9 = this;
            java.lang.String r0 = "list"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "SortWeightRelationModel"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)
            java.util.Iterator r2 = r10.iterator()
            r4 = 0
            r5 = 0
        L10:
            boolean r0 = r2.hasNext()
            r8 = 1
            r7 = 2
            r6 = -1
            if (r0 == 0) goto Ld0
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.im.service.model.IMContact r1 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r1
            int r0 = r1.getType()
            if (r0 == r7) goto L2e
            int r0 = r1.getType()
            if (r0 == r8) goto L2e
            int r5 = r5 + 1
            goto L10
        L2e:
            if (r5 == r6) goto Ld0
            java.lang.Object r0 = r10.get(r5)
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r0
            int r0 = r0.getType()
            if (r0 != r7) goto L79
            java.lang.Object r0 = r10.get(r5)
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r0
            boolean r0 = X.C1839710xri.LJFF(r0)
            if (r0 == 0) goto L79
            java.util.Iterator r3 = r10.iterator()
            r2 = 0
        L4d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r1 = r3.next()
            com.ss.android.ugc.aweme.im.service.model.IMContact r1 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r1
            int r0 = r1.getType()
            if (r0 != r8) goto L9f
            boolean r0 = X.C1839710xri.LJFF(r1)
            if (r0 != 0) goto L9f
            if (r2 == r6) goto L79
            java.lang.Object r0 = r10.get(r5)
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r0
            r0.setType(r8)
            java.lang.Object r0 = r10.get(r2)
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r0
            r0.setType(r7)
        L79:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r3 = r10.iterator()
        L82:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.ss.android.ugc.aweme.im.service.model.IMContact r1 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r1
            int r0 = r1.getType()
            if (r0 == r8) goto L9b
            int r0 = r1.getType()
            if (r0 != r7) goto L82
        L9b:
            r6.add(r2)
            goto L82
        L9f:
            int r2 = r2 + 1
            goto L4d
        La2:
            int r3 = r6.size()
            int r3 = r3 + r5
            java.util.List r2 = r10.subList(r5, r3)
            Y.AComparatorS87S0000000_36 r1 = new Y.AComparatorS87S0000000_36
            r0 = 4
            r1.<init>(r0)
            java.util.List r2 = kotlin.collections.CollectionsKt.sortedWith(r2, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r0 = r10.subList(r4, r5)
            r1.addAll(r0)
            r1.addAll(r2)
            int r0 = r10.size()
            java.util.List r0 = r10.subList(r3, r0)
            r1.addAll(r0)
            r10 = r1
        Ld0:
            int r1 = r10.size()
            int r0 = r9.i
            if (r1 <= r0) goto Ldc
            java.util.List r10 = r10.subList(r4, r0)
        Ldc:
            super.CO(r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.core.SortWeightRelationModel.CO(java.util.List, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SortWeightRelationModel(String source, RelationFilterParams parameters) {
        String sortWeightSql;
        List<ContactFollowCondition> listLIZIZ;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        Integer num8;
        super(source, parameters);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.f10805m = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(608));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(609));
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
        this.o = listLIZIZ;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS163S1200000_36(source, this, parameters, 17));
        this.p = lazy;
        C1845220y0b c1845220y0b = new C1845220y0b(source, -1);
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(this, 702);
        MixedLoader mixedLoader = c1845220y0b.LIZ;
        mixedLoader.LJIIIZ = aLambdaS867S0100000_36;
        mixedLoader.LJIILL = parameters.LJJIIJ;
        mixedLoader.LJIILJJIL = parameters.LJJIJLIJ;
        c1845220y0b.LIZIZ(new ALambdaS920S0100000_36(parameters, 368));
        c1845220y0b.LIZ(new ALambdaS920S0100000_36(parameters, 369));
        MixedLoader mixedLoader2 = c1845220y0b.LIZ;
        this.q = mixedLoader2;
        C1845130y0S c1845130y0SLIZ = C1845370y0q.LIZ(source);
        ALambdaS867S0100000_36 aLambdaS867S0100000_362 = new ALambdaS867S0100000_36(this, 704);
        FollowLoader followLoader = c1845130y0SLIZ.LIZ;
        followLoader.LJIIIZ = aLambdaS867S0100000_362;
        followLoader.LJIIL = true;
        Intrinsics.checkNotNullExpressionValue(sortWeightSql, "sortWeightSql");
        c1845130y0SLIZ.LJII(sortWeightSql);
        c1845130y0SLIZ.LJI(listLIZIZ);
        c1845130y0SLIZ.LIZLLL(-1);
        c1845130y0SLIZ.LIZ(new ALambdaS920S0100000_36(parameters, 376));
        FollowLoader followLoader2 = c1845130y0SLIZ.LIZ;
        this.r = followLoader2;
        C1845290y0i c1845290y0i = new C1845290y0i();
        c1845290y0i.LIZIZ(AFLambdaS360S0000000_8.get$arr$(230));
        c1845290y0i.LJ(new ALambdaS920S0100000_36(this, 374));
        RecommendFansLoader recommendFansLoader = c1845290y0i.LIZ;
        this.s = recommendFansLoader;
        new AbstractC1845120y0R<MyOwnNormalGroupLoader, Object, IMContact>() { // from class: X.0y0l
            public final MyOwnNormalGroupLoader LIZ = new MyOwnNormalGroupLoader(-1);

            @Override // X.AbstractC1845120y0R
            public final Loader LIZJ() {
                return this.LIZ;
            }
        };
        C1845300y0j c1845300y0j = new C1845300y0j(source);
        ALambdaS867S0100000_36 aLambdaS867S0100000_363 = new ALambdaS867S0100000_36(this, 703);
        RecentLoader recentLoader = c1845300y0j.LIZ;
        recentLoader.LJIIIZ = aLambdaS867S0100000_363;
        recentLoader.LJIIJJI = parameters.LJJIIJ;
        c1845300y0j.LIZIZ(new ALambdaS920S0100000_36(parameters, 370));
        c1845300y0j.LJFF(new ALambdaS920S0100000_36(parameters, 371));
        c1845300y0j.LIZ(new ALambdaS920S0100000_36(parameters, 372));
        c1845300y0j.LJ(new ALambdaS920S0100000_36(parameters, 373));
        RecentLoader recentLoader2 = c1845300y0j.LIZ;
        this.f10806t = recentLoader2;
        LoaderProvider<IMContact> loaderProvider = new LoaderProvider<>();
        if (parameters.LJIILLIIL) {
            loaderProvider.LIZ(recommendFansLoader);
        }
        if (LJIIZILJ()) {
            loaderProvider.LIZ((Loader) lazy.getValue());
        }
        Integer num9 = parameters.LJIILL;
        if ((num9 != null && num9.intValue() == 0) || (((num = parameters.LJIILL) != null && num.intValue() == 1) || (((num2 = parameters.LJIILL) != null && num2.intValue() == 20) || (((num3 = parameters.LJIILL) != null && num3.intValue() == 27) || (((num4 = parameters.LJIILL) != null && num4.intValue() == 36) || (((num5 = parameters.LJIILL) != null && num5.intValue() == 50) || (((num6 = parameters.LJIILL) != null && num6.intValue() == 47) || (((num7 = parameters.LJIILL) != null && num7.intValue() == 24) || ((num8 = parameters.LJIILL) != null && num8.intValue() == 53))))))))) {
            loaderProvider.LIZ(mixedLoader2);
        }
        loaderProvider.LIZ(recentLoader2);
        if (!parameters.LJ) {
            loaderProvider.LIZ(followLoader2);
        }
        this.u = loaderProvider;
    }
}

package com.ss.android.ugc.aweme.im.sdk.relations.core;

import X.C1845130y0S;
import X.C1845150y0U;
import X.C1845220y0b;
import X.C1845370y0q;
import X.C194974119t;
import X.C381270EqQ;
import com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader;
import com.ss.android.ugc.aweme.im.sdk.relations.core.core.LoaderProvider;
import com.ss.android.ugc.aweme.im.selectpanel.FollowLoader;
import com.ss.android.ugc.aweme.im.selectpanel.MixedLoader;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.contact.model.ContactFollowCondition;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MiniGameShareRelationModel extends SupportSearchRelationModel {

    /* renamed from: m, reason: collision with root package name */
    public final List<ContactFollowCondition> f10802m;
    public final List<ContactFollowCondition> n;
    public final MixedLoader o;
    public final FollowLoader p;
    public final LoaderProvider<IMContact> q;
    public CombinedLoader<IMContact> r;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.BaseRelationModel
    public final CombinedLoader LJIIIIZZ() {
        CombinedLoader<IMContact> combinedLoader = this.r;
        if (combinedLoader != null) {
            Intrinsics.checkNotNull(combinedLoader);
            return combinedLoader;
        }
        C1845150y0U c1845150y0U = new C1845150y0U();
        LoaderProvider provider = this.q;
        Intrinsics.checkNotNullParameter(provider, "provider");
        c1845150y0U.LIZ.LIZIZ = provider;
        c1845150y0U.LIZ.LJ = new MiniGameShareRelationModel$requireLoader$1(this);
        c1845150y0U.LIZ(this);
        int i = this.h;
        CombinedLoader combinedLoader2 = c1845150y0U.LIZ;
        combinedLoader2.LJIIIZ = i;
        this.r = combinedLoader2;
        Intrinsics.checkNotNull(combinedLoader2);
        return combinedLoader2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.BaseRelationModel, X.InterfaceC1845330y0m
    public final void CO(List<IMContact> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.size() > 100) {
            list = list.subList(0, 100);
        }
        super.CO(list, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameShareRelationModel(String source, RelationFilterParams parameters) {
        super(source, parameters);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        String followEachOtherSql = C194974119t.LJIIIZ();
        List<ContactFollowCondition> listLIZ = C381270EqQ.LIZ();
        this.f10802m = listLIZ;
        String followOneSql = C194974119t.LJIIJJI();
        List<ContactFollowCondition> listLIZIZ = C381270EqQ.LIZIZ();
        this.n = listLIZIZ;
        C1845220y0b c1845220y0b = new C1845220y0b(source, -1);
        c1845220y0b.LIZIZ(new ALambdaS920S0100000_36(parameters, 350));
        c1845220y0b.LIZ(new ALambdaS920S0100000_36(parameters, 351));
        MixedLoader mixedLoader = c1845220y0b.LIZ;
        this.o = mixedLoader;
        C1845130y0S c1845130y0SLIZ = C1845370y0q.LIZ(source);
        c1845130y0SLIZ.LIZ.LJIIL = true;
        Intrinsics.checkNotNullExpressionValue(followEachOtherSql, "followEachOtherSql");
        c1845130y0SLIZ.LJII(followEachOtherSql);
        c1845130y0SLIZ.LJI(listLIZ);
        c1845130y0SLIZ.LIZLLL(-1);
        c1845130y0SLIZ.LIZ(new ALambdaS920S0100000_36(parameters, 349));
        FollowLoader followLoader = c1845130y0SLIZ.LIZ;
        this.p = followLoader;
        C1845130y0S c1845130y0SLIZ2 = C1845370y0q.LIZ(source);
        c1845130y0SLIZ2.LIZ.LJIIL = true;
        Intrinsics.checkNotNullExpressionValue(followOneSql, "followOneSql");
        c1845130y0SLIZ2.LJII(followOneSql);
        c1845130y0SLIZ2.LJI(listLIZIZ);
        c1845130y0SLIZ2.LIZLLL(-1);
        c1845130y0SLIZ2.LIZ(new ALambdaS920S0100000_36(parameters, 348));
        FollowLoader followLoader2 = c1845130y0SLIZ2.LIZ;
        LoaderProvider<IMContact> loaderProvider = new LoaderProvider<>();
        loaderProvider.LIZ(mixedLoader);
        loaderProvider.LIZ(this.g);
        loaderProvider.LIZ(followLoader);
        loaderProvider.LIZ(followLoader2);
        this.q = loaderProvider;
    }
}

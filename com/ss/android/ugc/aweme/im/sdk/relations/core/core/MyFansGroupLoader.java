package com.ss.android.ugc.aweme.im.sdk.relations.core.core;

import X.C1754320vdz;
import X.C1836160xlz;
import X.C1845010y0G;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes31.dex */
public final class MyFansGroupLoader extends Loader<C1836160xlz, IMContact> {
    public final List<C1836160xlz> LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final Function1<C1836160xlz, IMContact> LJ() {
        return new MyFansGroupLoader$converter$1(this);
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<C1836160xlz> LJII() {
        throw new UnsupportedOperationException("fansgroup not support load more");
    }

    @Override // com.ss.android.ugc.aweme.im.selectpanel.Loader
    public final List<C1836160xlz> LJI() {
        Integer numValueOf;
        if (this.LJIIIIZZ == null) {
            return new ArrayList();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("groupList size:");
        List<C1836160xlz> list = this.LJIIIIZZ;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.i("MyFansGroupLoader", StringBuilderCache.release(sb));
        List<C1836160xlz> list2 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type kotlin.collections.MutableList<com.ss.android.ugc.aweme.im.service.model.GroupStruct>");
        return TypeIntrinsics.asMutableList(list2);
    }

    public MyFansGroupLoader(String source) {
        List<C1836160xlz> list;
        Intrinsics.checkNotNullParameter(source, "source");
        C1754320vdz c1754320vdzLIZIZ = C1845010y0G.LIZIZ();
        if (c1754320vdzLIZIZ != null) {
            list = c1754320vdzLIZIZ.LIZ;
        } else {
            list = null;
        }
        this.LJIIIIZZ = list;
    }
}

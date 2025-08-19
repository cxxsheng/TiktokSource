package com.ss.android.ugc.aweme.im.sdk.relations.core;

import X.C1839710xri;
import X.C1845300y0j;
import X.InterfaceC1845330y0m;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.core.CombinedLoader;
import com.ss.android.ugc.aweme.im.selectpanel.RecentLoader;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class BaseRelationModel implements InterfaceC1845330y0m<IMContact> {
    public final String a;
    public final RelationFilterParams b;
    public InterfaceC1845330y0m<IMContact> c;
    public final Lazy d;
    public final Lazy e;
    public volatile List<String> f;
    public final RecentLoader g;

    public abstract CombinedLoader LJIIIIZZ();

    public final boolean isLoading() {
        return LJIIIIZZ().LJII;
    }

    public final List<IMContact> LIZ() {
        return CollectionsKt___CollectionsKt.toMutableList((Collection) this.d.getValue());
    }

    public final boolean hasMore() {
        return LJIIIIZZ().LIZ();
    }

    public final void LJI() {
        CombinedLoader combinedLoaderLJIIIIZZ;
        if (!isLoading() && hasMore() && (combinedLoaderLJIIIIZZ = LJIIIIZZ()) != null) {
            combinedLoaderLJIIIIZZ.LJIIIZ();
        }
    }

    public Unit LJII() {
        CombinedLoader combinedLoaderLJIIIIZZ;
        if (!(!isLoading()) || (combinedLoaderLJIIIIZZ = LJIIIIZZ()) == null) {
            return null;
        }
        combinedLoaderLJIIIIZZ.LJII();
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC1845330y0m
    public final void d6(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        CrashlyticsWrapper.logException(t2);
        InterfaceC1845330y0m<IMContact> interfaceC1845330y0m = this.c;
        if (interfaceC1845330y0m != null) {
            interfaceC1845330y0m.d6(t2);
        }
    }

    @Override // X.InterfaceC1845330y0m
    public void onLoadError(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        CrashlyticsWrapper.logException(t2);
        InterfaceC1845330y0m<IMContact> interfaceC1845330y0m = this.c;
        if (interfaceC1845330y0m != null) {
            interfaceC1845330y0m.onLoadError(t2);
        }
    }

    public final List<String> LJIIJ(List<? extends IMContact> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String strLJI = C1839710xri.LJI((IMContact) it.next(), this.a);
            if (strLJI != null) {
                arrayList.add(strLJI);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1845330y0m
    public final void Dh(List<IMContact> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        ((List) this.d.getValue()).addAll(list);
        InterfaceC1845330y0m<IMContact> interfaceC1845330y0m = this.c;
        if (interfaceC1845330y0m != null) {
            interfaceC1845330y0m.Dh(list, z);
        }
    }

    @Override // X.InterfaceC1845330y0m
    public void CO(List<IMContact> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        ((List) this.d.getValue()).clear();
        ((List) this.d.getValue()).addAll(list);
        InterfaceC1845330y0m<IMContact> interfaceC1845330y0m = this.c;
        if (interfaceC1845330y0m != null) {
            interfaceC1845330y0m.CO(list, z);
        }
    }

    public BaseRelationModel(String source, RelationFilterParams parameters) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.a = source;
        this.b = parameters;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadClass=");
        sb.append(this);
        sb.append(" source=");
        sb.append(source);
        sb.append(" hashCode=");
        sb.append(hashCode());
        sb.append(' ');
        sb.append(parameters);
        IMLog.LIZIZ("BaseRelationModel", StringBuilderCache.release(sb));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(260));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(261));
        C1845300y0j c1845300y0j = new C1845300y0j(source);
        c1845300y0j.LIZ.LJIIIZ = new ALambdaS867S0100000_36(this, 693);
        c1845300y0j.LIZIZ(new ALambdaS920S0100000_36(this, 344));
        c1845300y0j.LJFF(new ALambdaS920S0100000_36(this, 345));
        c1845300y0j.LIZ(new ALambdaS920S0100000_36(this, 346));
        c1845300y0j.LJ(new ALambdaS920S0100000_36(this, 347));
        this.g = c1845300y0j.LIZ;
    }

    public static void LJIIIZ(SupportSearchRelationModel supportSearchRelationModel, final Function2 onLoadSuccess, final Function1 onLoadError, int i) {
        final AFLambdaS422S0000000_9 onLoadMoreSuccess;
        if ((i & 1) != 0) {
            onLoadSuccess = AFLambdaS422S0000000_9.get$arr$(9);
        }
        if ((i & 2) != 0) {
            onLoadError = AFLambdaS377S0000000_19.get$arr$(383);
        }
        final AFLambdaS377S0000000_19 onLoadMoreError = null;
        if ((i & 4) != 0) {
            onLoadMoreSuccess = AFLambdaS422S0000000_9.get$arr$(10);
        } else {
            onLoadMoreSuccess = null;
        }
        if ((i & 8) != 0) {
            onLoadMoreError = AFLambdaS377S0000000_19.get$arr$(384);
        }
        supportSearchRelationModel.getClass();
        Intrinsics.checkNotNullParameter(onLoadSuccess, "onLoadSuccess");
        Intrinsics.checkNotNullParameter(onLoadError, "onLoadError");
        Intrinsics.checkNotNullParameter(onLoadMoreSuccess, "onLoadMoreSuccess");
        Intrinsics.checkNotNullParameter(onLoadMoreError, "onLoadMoreError");
        supportSearchRelationModel.c = new InterfaceC1845330y0m<IMContact>() { // from class: X.0Eh1
            @Override // X.InterfaceC1845330y0m
            public final void d6(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                onLoadMoreError.invoke(t2);
            }

            @Override // X.InterfaceC1845330y0m
            public final void onLoadError(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                onLoadError.invoke(t2);
            }

            @Override // X.InterfaceC1845330y0m
            public final void CO(List<IMContact> list, boolean z) {
                Intrinsics.checkNotNullParameter(list, "list");
                onLoadSuccess.invoke(list, Boolean.valueOf(z));
            }

            @Override // X.InterfaceC1845330y0m
            public final void Dh(List<IMContact> list, boolean z) {
                Intrinsics.checkNotNullParameter(list, "list");
                onLoadMoreSuccess.invoke(list, Boolean.valueOf(z));
            }
        };
    }
}

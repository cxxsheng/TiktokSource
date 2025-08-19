package kotlin.jvm.internal;

import X.C1368300lbN;
import X.C1368780lc9;
import X.InterfaceC699930RQu;
import com.ss.android.ugc.aweme.filter.repository.internal.main.DefaultFilterRepository;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS8S0111000_29 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0111000_29 aLambdaS8S0111000_29, Object obj) {
        C1368300lbN c1368300lbN = (C1368300lbN) obj;
        if (aLambdaS8S0111000_29.z1) {
            CukaieManifest.LJFF().d("viki filter, DefaultFilterRepository#fetchDataWithReturn -> forceRefresh");
        }
        DefaultFilterRepository defaultFilterRepository = (DefaultFilterRepository) aLambdaS8S0111000_29.l0;
        Intrinsics.checkNotNull(c1368300lbN);
        defaultFilterRepository.getClass();
        defaultFilterRepository.LJJII(aLambdaS8S0111000_29.i2, c1368300lbN.LIZ.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0111000_29 aLambdaS8S0111000_29, Object obj) {
        C1368300lbN c1368300lbN = (C1368300lbN) obj;
        if (aLambdaS8S0111000_29.z1) {
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = new StringBuilder("viki filter, alterFetcher -> filterTable=");
            List<Pair<EffectCategoryResponse, List<C1368780lc9>>> list = c1368300lbN.LIZ.LIZIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((EffectCategoryResponse) ((Pair) it.next()).getFirst()).getName());
            }
            sb.append(arrayList);
            sb.append(", filter.size=");
            sb.append(c1368300lbN.LIZ.LIZ.size());
            interfaceC699930RQuLJFF.d(sb.toString());
        }
        ((DefaultFilterRepository) aLambdaS8S0111000_29.l0).LJJII(aLambdaS8S0111000_29.i2, c1368300lbN.LIZ.LIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S0111000_29(boolean z, DefaultFilterRepository defaultFilterRepository, int i, int i2) {
        super(1);
        this.$t = i2;
        this.z1 = z;
        this.l0 = defaultFilterRepository;
        this.i2 = i;
    }
}

package com.ss.android.ugc.aweme.mate.apply;

import X.C374370EfI;
import X.C378970Emi;
import X.C847670X7a;
import X.C859010Xg8;
import X.InterfaceC391130FFc;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.IEzPagingConfig;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes14.dex */
public final class MateApplyViewModel extends EzListViewModel<Long, InterfaceC391130FFc> {
    public final Lazy d;
    public long e;
    public final Set<String> f;
    public final MutableLiveData<Integer> g;
    public LifecycleOwner h;

    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel
    public final IEzPagingConfig<Long, InterfaceC391130FFc> providePagingConfig() {
        RelationLog.i("Social_Friends_MateApplyViewModel", "providePagingConfig");
        return new EzPagingConfig(20, 20, new MateApplyEzPagingSource(this));
    }

    public MateApplyViewModel() {
        super(new C374370EfI(CollectionsKt__CollectionsKt.emptyList(), new C847670X7a(), false, false, false, false, false));
        this.d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS318S0000000_20.get$arr$(484));
        this.f = new LinkedHashSet();
        this.g = new MutableLiveData<>();
    }

    public final void cl1() {
        RelationLog.i("Social_Friends_MateApplyViewModel", "handleDecorationDelete");
        List list = CollectionsKt___CollectionsKt.toList(getData().getData());
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC391130FFc interfaceC391130FFc = (InterfaceC391130FFc) obj;
            if (interfaceC391130FFc instanceof C859010Xg8) {
                if (i == list.size() - 1) {
                    getData().remove(interfaceC391130FFc);
                    dl1(interfaceC391130FFc);
                } else if (!(list.get(i2) instanceof C378970Emi)) {
                    getData().remove(interfaceC391130FFc);
                    dl1(interfaceC391130FFc);
                }
            }
            i = i2;
        }
    }

    public static int bl1(long j) {
        double dCeil = Math.ceil((NetworkUtils.getServerTime() - j) / 86400.0d);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("daysBetween, createTime: ");
        sb.append(j);
        sb.append(", diffInDays: ");
        sb.append(dCeil);
        RelationLog.i("Social_Friends_MateApplyViewModel", StringBuilderCache.release(sb));
        return (int) dCeil;
    }

    public final void dl1(InterfaceC391130FFc interfaceC391130FFc) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeDecoration, decoration: ");
        sb.append(interfaceC391130FFc);
        RelationLog.i("Social_Friends_MateApplyViewModel", StringBuilderCache.release(sb));
        if (interfaceC391130FFc != null && (interfaceC391130FFc instanceof C859010Xg8)) {
            this.f.remove(((C859010Xg8) interfaceC391130FFc).LIZ);
        }
    }

    public final List<InterfaceC391130FFc> el1(List<? extends InterfaceC391130FFc> list) {
        List<InterfaceC391130FFc> mutableList;
        C378970Emi c378970Emi;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transformApplications, applications size: ");
        Integer numValueOf = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        RelationLog.i("Social_Friends_MateApplyViewModel", StringBuilderCache.release(sb));
        if (list != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) != null) {
            ListIterator<InterfaceC391130FFc> listIterator = mutableList.listIterator();
            while (listIterator.hasNext()) {
                InterfaceC391130FFc next = listIterator.next();
                if ((next instanceof C378970Emi) && (c378970Emi = (C378970Emi) next) != null) {
                    if (bl1(c378970Emi.LIZLLL()) <= ((Number) MateApplicationSeparateDaysSetting.LIZ.getValue()).intValue()) {
                        fl1(this, mutableList, listIterator, "nearly_three_days");
                    } else if (bl1(c378970Emi.LIZLLL()) <= 180) {
                        fl1(this, mutableList, listIterator, "three_days_ago");
                    } else {
                        fl1(this, mutableList, listIterator, "half_year_ago");
                    }
                }
            }
            return mutableList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void fl1(MateApplyViewModel mateApplyViewModel, List<InterfaceC391130FFc> list, ListIterator<InterfaceC391130FFc> listIterator, String str) {
        Object obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addDecoration, decorationKey: ");
        sb.append(str);
        RelationLog.i("Social_Friends_MateApplyViewModel", StringBuilderCache.release(sb));
        if (!mateApplyViewModel.f.contains(str) && (obj = ((Map) mateApplyViewModel.d.getValue()).get(str)) != null && !list.contains(obj)) {
            listIterator.previous();
            listIterator.add(obj);
            mateApplyViewModel.f.add(str);
        }
    }
}

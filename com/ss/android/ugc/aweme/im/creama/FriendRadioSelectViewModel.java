package com.ss.android.ugc.aweme.im.creama;

import X.AbstractC397190Fb0;
import X.C0FQE;
import X.InterfaceC1845330y0m;
import X.InterfaceC1845390y0s;
import Y.AComparatorS62S0000000_8;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.sdk.relations.core.BaseRelationModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.SupportSearchRelationModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FriendRadioSelectViewModel extends AbstractC397190Fb0<Object> implements InterfaceC1845330y0m<IMContact>, InterfaceC1845390y0s {

    /* renamed from: t, reason: collision with root package name */
    public final List<IMContact> f10576t = new ArrayList();
    public List<IMContact> u = new ArrayList();
    public final List<IMContact> v = new ArrayList();
    public final List<IMContact> w = new ArrayList();
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 299));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MemberType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MemberType[] $VALUES;
        public static final MemberType ACTIVE;
        public static final MemberType REST;
        public static final MemberType SEARCH;
        public static final MemberType UNDEFINE;
        public final int value;

        public static EnumEntries<MemberType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static MemberType[] values() {
            return (MemberType[]) $VALUES.clone();
        }

        static {
            MemberType memberType = new MemberType("UNDEFINE", 0, 0);
            UNDEFINE = memberType;
            MemberType memberType2 = new MemberType("ACTIVE", 1, 1);
            ACTIVE = memberType2;
            MemberType memberType3 = new MemberType("REST", 2, 2);
            REST = memberType3;
            MemberType memberType4 = new MemberType("SEARCH", 3, 3);
            SEARCH = memberType4;
            MemberType[] memberTypeArr = {memberType, memberType2, memberType3, memberType4};
            $VALUES = memberTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(memberTypeArr);
        }

        public static MemberType valueOf(String str) {
            return (MemberType) Enum.valueOf(MemberType.class, str);
        }

        public MemberType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // X.AbstractC397190Fb0
    public final void refresh() {
        yl1();
    }

    @Override // X.AbstractC397190Fb0, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.f1555m.postValue(CollectionsKt__CollectionsKt.emptyList());
        ((ArrayList) this.v).clear();
    }

    public final void yl1() {
        if (this.f == 38) {
            List<IMContact> listLIZ = ((BaseRelationModel) this.x.getValue()).LIZ();
            if (!listLIZ.isEmpty()) {
                CO(listLIZ, false);
            } else {
                ((BaseRelationModel) this.x.getValue()).LJII();
            }
        }
    }

    @Override // X.InterfaceC1845330y0m
    public final void d6(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // X.InterfaceC1845330y0m
    public final void onLoadError(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // X.InterfaceC1845390y0s
    public final void D2(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        this.g.postValue(new ArrayList());
        IMLog.e(t2);
    }

    @Override // X.AbstractC397190Fb0
    public final void search(String str) {
        if (str != null) {
            this.n.postValue(str);
            ((SupportSearchRelationModel) this.x.getValue()).search(str);
        } else {
            this.n.postValue("");
            this.i.postValue(CollectionsKt__CollectionsKt.emptyList());
        }
    }

    public final int xl1(IMContact imContact) {
        Intrinsics.checkNotNullParameter(imContact, "imContact");
        if (((ArrayList) this.f10576t).contains(imContact)) {
            return MemberType.ACTIVE.getValue();
        }
        if (this.u.contains(imContact)) {
            return MemberType.REST.getValue();
        }
        if (((ArrayList) this.w).contains(imContact)) {
            return MemberType.SEARCH.getValue();
        }
        return MemberType.UNDEFINE.getValue();
    }

    @Override // X.InterfaceC1845330y0m
    public final void Dh(List<IMContact> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC1845390y0s
    public final void LLI(String keyword, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        MutableLiveData<List<IMContact>> mutableLiveData = this.i;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((IMContact) obj).getSecUid(), C0FQE.LIZIZ().getSecUid())) {
                arrayList.add(obj);
            }
        }
        mutableLiveData.postValue(arrayList);
    }

    @Override // X.InterfaceC1845330y0m
    public final void CO(List<IMContact> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.f == 38) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!Intrinsics.areEqual(((IMContact) obj).getSecUid(), C0FQE.LIZIZ().getSecUid())) {
                    arrayList.add(obj);
                }
            }
            ((ArrayList) this.f10576t).clear();
            this.u = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            ArrayList arrayList2 = new ArrayList();
            List<IMContact> list2 = this.f10576t;
            List<IMContact> list3 = this.u;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list3) {
                String secUid = ((IMContact) obj2).getSecUid();
                if (secUid == null) {
                    secUid = "";
                }
                if (UserActiveStatusManager.LJIILJJIL(secUid).getFirst().booleanValue()) {
                    arrayList3.add(obj2);
                }
            }
            ((ArrayList) list2).addAll(arrayList3);
            this.u.removeAll(this.f10576t);
            arrayList2.addAll(this.f10576t);
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(this.u, new AComparatorS62S0000000_8(11));
            arrayList2.addAll(listSortedWith);
            this.u = CollectionsKt___CollectionsKt.toMutableList((Collection) listSortedWith);
            ((ArrayList) this.v).clear();
            ((ArrayList) this.v).addAll(arrayList2);
            this.g.postValue(arrayList2);
        }
    }
}

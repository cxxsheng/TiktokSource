package com.ss.android.ugc.aweme.im.sdk.relations.newpanel;

import X.C1840480xsx;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ContactSelectListViewModelWithRecentShare extends ContactSelectListViewModel {
    public final MutableLiveData<Integer> C = new MutableLiveData<>(0);
    public final MutableLiveData<Integer> D = new MutableLiveData<>(0);
    public final MutableLiveData<Pair<String, List<IMContact>>> E;
    public final LiveData<List<IMContact>> F;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel
    public final C1840480xsx zl1(C1840480xsx originContactData, List<? extends IMContact> list) {
        Intrinsics.checkNotNullParameter(originContactData, "originContactData");
        return originContactData;
    }

    public ContactSelectListViewModelWithRecentShare() {
        MutableLiveData<Pair<String, List<IMContact>>> mutableLiveData = new MutableLiveData<>();
        this.E = mutableLiveData;
        ContactSelectListViewModelWithRecentShare$totalSimpleSelectMember$1 transform = (ContactSelectListViewModelWithRecentShare$totalSimpleSelectMember$1) new Function1<Pair<String, List<IMContact>>, List<IMContact>>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModelWithRecentShare$totalSimpleSelectMember$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ List<IMContact> invoke(Pair<String, List<IMContact>> pair) {
                return pair.getSecond();
            }
        };
        Intrinsics.checkNotNullParameter(transform, "transform");
        this.F = Transformations.map(mutableLiveData, transform);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel
    public final boolean isEmpty() {
        Integer value;
        Integer value2 = this.D.getValue();
        if (value2 != null && value2.intValue() == 2 && (value = this.C.getValue()) != null && value.intValue() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel
    public final void yl1() {
        Integer value = this.C.getValue();
        if (value == null || value.intValue() != 0) {
            Integer value2 = this.D.getValue();
            if (value2 != null && value2.intValue() == 0) {
                return;
            }
            super.yl1();
        }
    }

    public final List<IMContact> Al1() {
        List<IMContact> listEmptyList;
        Pair<String, List<IMContact>> value = this.E.getValue();
        if (value == null || (listEmptyList = value.getSecond()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
        Iterator<T> it = listEmptyList.iterator();
        while (it.hasNext()) {
            arrayList.add(((IMContact) it.next()).getSingleId());
        }
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size = listEmptyList.size();
        for (int i = 0; i < size; i++) {
            if (mutableSet.contains(listEmptyList.get(i).getSingleId())) {
                arrayList2.add(listEmptyList.get(i));
                mutableSet.remove(listEmptyList.get(i).getSingleId());
            }
        }
        return arrayList2;
    }

    @Override // X.AbstractC1840380xsn
    public final void ll1() {
        int size;
        List<IMContact> second;
        Pair<String, List<IMContact>> value = this.E.getValue();
        if (value != null && (second = value.getSecond()) != null) {
            size = second.size();
        } else {
            size = 0;
        }
        MutableLiveData<Pair<String, List<IMContact>>> mutableLiveData = this.E;
        List<IMContact> listAl1 = Al1();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (IMContact iMContact : listAl1) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (i < size - 1) {
                arrayList.add(iMContact);
            }
            i = i2;
        }
        mutableLiveData.postValue(TuplesKt.to("select_search", CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList)));
        super.ll1();
    }

    public final void Bl1(final IMContact contact, boolean z) {
        ListParams listParams;
        List<IMContact> arrayList;
        Intrinsics.checkNotNullParameter(contact, "contact");
        ContactParams contactParams = this.k;
        boolean z2 = true;
        if (contactParams != null && (listParams = contactParams.LJIIIZ) != null && listParams.LJJ) {
            List<? extends IMContact> list = this.f;
            if (list == null || list.contains(contact)) {
                z2 = false;
            }
            if (z2) {
                Pair<String, List<IMContact>> value = this.E.getValue();
                if (value == null || (arrayList = value.getSecond()) == null) {
                    arrayList = new ArrayList<>();
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                if (z) {
                    CollectionsKt__MutableCollectionsKt.removeAll(mutableList, (Function1) new Function1<IMContact, Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModelWithRecentShare$setSelectedMemberFromRecentList$newList$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(IMContact iMContact) {
                            IMContact it = iMContact;
                            Intrinsics.checkNotNullParameter(it, "it");
                            return Boolean.valueOf(Intrinsics.areEqual(it.getSingleId(), contact.getSingleId()));
                        }
                    });
                    mutableList.add(contact);
                } else {
                    CollectionsKt__MutableCollectionsKt.removeAll(mutableList, (Function1) new Function1<IMContact, Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModelWithRecentShare$setSelectedMemberFromRecentList$newList$1$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(IMContact iMContact) {
                            IMContact it = iMContact;
                            Intrinsics.checkNotNullParameter(it, "it");
                            return Boolean.valueOf(Intrinsics.areEqual(it.getSingleId(), contact.getSingleId()));
                        }
                    });
                }
                this.E.postValue(TuplesKt.to("select_recent", mutableList));
                return;
            }
            rl1(z, contact, "select_recent");
        }
    }

    @Override // X.AbstractC1840380xsn
    public final boolean rl1(boolean z, final IMContact contact, String str) {
        ListParams listParams;
        List arrayList;
        List<? extends IMContact> list;
        List<IMContact> second;
        Intrinsics.checkNotNullParameter(contact, "contact");
        ContactParams contactParams = this.k;
        if (contactParams != null && (listParams = contactParams.LJIIIZ) != null && listParams.LJJ) {
            Pair<String, List<IMContact>> value = this.E.getValue();
            if (value == null || (second = value.getSecond()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) second)) == null) {
                arrayList = new ArrayList();
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((IMContact) it.next()).getSingleId());
            }
            if (arrayList2.contains(contact.getSingleId())) {
                if (!z) {
                    CollectionsKt__MutableCollectionsKt.removeAll(arrayList, (Function1) new Function1<IMContact, Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModelWithRecentShare$setSelectedMember$newList$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(IMContact iMContact) {
                            IMContact it2 = iMContact;
                            Intrinsics.checkNotNullParameter(it2, "it");
                            return Boolean.valueOf(Intrinsics.areEqual(it2.getSingleId(), contact.getSingleId()));
                        }
                    });
                }
            } else if (z && (list = this.f) != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : list) {
                    if (Intrinsics.areEqual(((IMContact) obj).getSingleId(), contact.getSingleId())) {
                        arrayList3.add(obj);
                    }
                }
                arrayList.addAll(arrayList3);
            }
            this.E.setValue(TuplesKt.to(str, arrayList));
        }
        super.rl1(z, contact, str);
        return z;
    }
}

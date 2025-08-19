package com.ss.android.ugc.aweme.im.sdk.group.viewmodel;

import X.C1835800xlP;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class MultiTabAddManagerViewModel extends GroupMemberListViewModel {
    public static final /* synthetic */ int K = 0;
    public final MutableLiveData<List<IMContact>> G = new MutableLiveData<>();
    public final MutableLiveData<String> H = new MutableLiveData<>();
    public final MutableLiveData<Boolean> I = new MutableLiveData<>();

    /* renamed from: J, reason: collision with root package name */
    public boolean f10745J;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel, X.AbstractC397190Fb0
    public final void refresh() {
        this.H.setValue("");
        this.I.postValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel, X.AbstractC397190Fb0
    public final void search(String str) {
        this.H.setValue(str);
        this.n.postValue(str);
    }

    public final boolean Dl1(IMContact iMContact) {
        List<IMContact> value;
        if (iMContact != null && (value = this.G.getValue()) != null) {
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                if (((IMContact) it.next()).userEquals(iMContact)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.AbstractC397190Fb0
    public final void wl1(final IMContact contact) {
        List<IMContact> listSingletonList;
        Intrinsics.checkNotNullParameter(contact, "contact");
        List<IMContact> value = this.f1555m.getValue();
        if (value != null && (listSingletonList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) != null) {
            Iterator<T> it = listSingletonList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((IMContact) it.next()).userEquals(contact)) {
                        C1835800xlP.LIZJ(listSingletonList, new Function1<IMContact, Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.viewmodel.MultiTabAddManagerViewModel$setSelectedMember$newList$1$1
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Boolean invoke(IMContact iMContact) {
                                IMContact c = iMContact;
                                Intrinsics.checkNotNullParameter(c, "c");
                                return Boolean.valueOf(Intrinsics.areEqual(c.getSecUid(), contact.getSecUid()));
                            }
                        });
                        break;
                    }
                } else {
                    listSingletonList.add(contact);
                    break;
                }
            }
        } else {
            listSingletonList = Collections.singletonList(contact);
        }
        this.f1555m.postValue(listSingletonList);
    }
}

package com.ss.android.ugc.aweme.im.sdk.relations.model;

import X.AbstractC397190Fb0;
import X.C1723450uqC;
import X.C1835800xlP;
import X.C1840520xt1;
import X.C390820FDx;
import X.C396870FaU;
import X.InterfaceC1710080uUd;
import X.InterfaceC1845330y0m;
import X.InterfaceC1845390y0s;
import Y.ACallableS18S1200000_8;
import Y.AContinuationS297S0200000_8;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.picker.monitor.ContactSelectPanelMonitor;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.SortWeightRelationModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public final class RelationMemberListViewModel extends AbstractC397190Fb0<Object> implements InterfaceC1845330y0m<IMContact>, InterfaceC1845390y0s {
    public int A;
    public boolean C;
    public List<? extends IMContact> E;
    public Throwable F;
    public boolean G;
    public List<String> H0;
    public List<String> L0;
    public boolean P0;
    public boolean Q;
    public boolean R;
    public boolean S;
    public List<IMUser> U;
    public boolean V;
    public boolean V0;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public String f10817X;
    public C396870FaU b1;
    public String u;
    public SharePackage v;
    public BaseContent w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* renamed from: t, reason: collision with root package name */
    public final RelationMemberListViewModel$conversationListObserver$1 f10819t = new InterfaceC1710080uUd() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel$conversationListObserver$1
        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ int getSortSeq() {
            return 0;
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onAddMembers(List list) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onCreateConversation(Conversation conversation) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onLoadMember2(String str, List list) {
            IConversationObserver.CC.$default$onLoadMember2(this, str, list);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onPreloadMember(Map map) {
            IConversationObserver.CC.$default$onPreloadMember(this, map);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onRemoveMembers(List list) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
            IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onUpdateConversation(Conversation conversation, int i) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
            return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
        }

        @Override // com.bytedance.im.core.model.IConversationListObserver
        public final /* synthetic */ void onUpdateConversation2(UpdateConversationInfo updateConversationInfo) {
            IConversationListObserver.CC.$default$onUpdateConversation2(this, updateConversationInfo);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
            IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onUpdateMembers(List list) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
            IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
        }

        @Override // com.bytedance.im.core.model.IConversationListObserver
        public final void onQueryConversationPage(List<Conversation> list, boolean z, long j, String str, TraceLog traceLog) {
            Integer numValueOf;
            SharePackage sharePackage;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onQueryConversation conversationList=");
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
            SharePackage sharePackage2 = this.a.v;
            if ((sharePackage2 != null && CommonExtKt.LJJJIL(sharePackage2)) || ((sharePackage = this.a.v) != null && CommonExtKt.LJJIII(sharePackage))) {
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS867S0100000_36(this.a, 709));
            }
        }
    };
    public final Lazy B = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(237));
    public int D = -1;
    public int H = -1;
    public final Lazy I = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(238));

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f10815J = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(239));
    public List<? extends IMContact> K = CollectionsKt__CollectionsKt.emptyList();
    public final Lazy L = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(236));
    public final List<IMContact> M = new ArrayList();
    public final Lazy N = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(612));

    /* renamed from: O, reason: collision with root package name */
    public List<IMContact> f10816O = new ArrayList();
    public boolean P = true;
    public final Lazy T = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(ReportExperiment.MASK_REPORT));

    /* renamed from: Y, reason: collision with root package name */
    public boolean f10818Y = true;
    public int Z = -1;
    public final Lazy g1 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 710));

    public final Set<String> Al1() {
        return (Set) this.I.getValue();
    }

    public final MutableLiveData<List<IMContact>> Bl1() {
        return (MutableLiveData) this.f10815J.getValue();
    }

    public final ArrayList<IMContact> xl1() {
        return (ArrayList) this.L.getValue();
    }

    public final SortWeightRelationModel yl1() {
        return (SortWeightRelationModel) this.g1.getValue();
    }

    public final MutableLiveData<List<IMContact>> zl1() {
        return (MutableLiveData) this.B.getValue();
    }

    @Override // X.AbstractC397190Fb0
    public final void ll1() {
        List<IMContact> value;
        IMContact iMContact;
        if (this.y) {
            MutableLiveData<List<IMContact>> mutableLiveDataBl1 = Bl1();
            if (ql1() > 0 && mutableLiveDataBl1 != null && (value = mutableLiveDataBl1.getValue()) != null && (iMContact = value.get(ql1() - 1)) != null) {
                wl1(iMContact);
                return;
            }
            return;
        }
        super.ll1();
    }

    @Override // X.AbstractC397190Fb0, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        yl1().c = null;
        SortWeightRelationModel sortWeightRelationModelYl1 = yl1();
        sortWeightRelationModelYl1.k = null;
        ((CompositeDisposable) sortWeightRelationModelYl1.l.getValue()).clear();
        C1723450uqC.LIZ().LJJI(this.f10819t);
    }

    @Override // X.AbstractC397190Fb0
    public final int ql1() {
        if (this.y) {
            List<IMContact> value = Bl1().getValue();
            if (value == null) {
                return 0;
            }
            return value.size();
        }
        List<IMContact> value2 = this.f1555m.getValue();
        if (value2 == null) {
            return 0;
        }
        return value2.size();
    }

    @Override // X.AbstractC397190Fb0
    public final void refresh() {
        ContactSelectPanelMonitor.LIZLLL();
        C1840520xt1.LIZIZ = System.currentTimeMillis();
        int i = this.f;
        if (i != 0 && i != 1) {
            if (i != 4) {
                if (i != 12 && i != 20) {
                    if (i == 28 && this.Q) {
                        this.g.postValue(this.f10816O);
                        return;
                    }
                    return;
                }
            } else {
                String str = this.u;
                if (str != null) {
                    if (this.A == 1) {
                        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                        GroupMemberManager.LJFF(str, new ALambdaS892S0100000_8(this, 283));
                    } else {
                        GroupMemberManager groupMemberManager2 = GroupMemberManager.LIZ;
                        GroupMemberManager.LJIIL(str, new ALambdaS892S0100000_8(this, 284));
                    }
                }
                Cl1();
                return;
            }
        }
        Cl1();
    }

    public final void Cl1() {
        ArrayList arrayList;
        int i;
        List mutableList;
        List mutableList2;
        List<IMContact> listLIZ = yl1().LIZ();
        if ((!listLIZ.isEmpty()) && !this.R) {
            if (this.y && (!Al1().isEmpty())) {
                List<IMContact> value = zl1().getValue();
                ArrayList arrayList2 = null;
                if (value != null && (mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) != null) {
                    arrayList = new ArrayList();
                    for (Object obj : mutableList2) {
                        IMContact iMContact = (IMContact) obj;
                        if (C390820FDx.LIZ(iMContact)) {
                            Set<String> setAl1 = Al1();
                            Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                            if (!CollectionsKt___CollectionsKt.contains(setAl1, ((IMUser) iMContact).getUid())) {
                            }
                        }
                        arrayList.add(obj);
                    }
                } else {
                    arrayList = null;
                }
                zl1().setValue(arrayList);
                List<IMContact> value2 = Bl1().getValue();
                if (value2 != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) value2)) != null) {
                    arrayList2 = new ArrayList();
                    for (Object obj2 : mutableList) {
                        IMContact iMContact2 = (IMContact) obj2;
                        if (C390820FDx.LIZ(iMContact2)) {
                            Set<String> setAl12 = Al1();
                            Intrinsics.checkNotNull(iMContact2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                            if (!CollectionsKt___CollectionsKt.contains(setAl12, ((IMUser) iMContact2).getUid())) {
                            }
                        }
                        arrayList2.add(obj2);
                    }
                }
                if (!Intrinsics.areEqual(arrayList2, Bl1().getValue())) {
                    Bl1().postValue(arrayList2);
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : listLIZ) {
                    IMContact iMContact3 = (IMContact) obj3;
                    if (C390820FDx.LIZ(iMContact3)) {
                        Set<String> setAl13 = Al1();
                        Intrinsics.checkNotNull(iMContact3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                        if (!CollectionsKt___CollectionsKt.contains(setAl13, ((IMUser) iMContact3).getUid())) {
                        }
                    }
                    arrayList3.add(obj3);
                }
                listLIZ = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
                if ((listLIZ instanceof Collection) && listLIZ.isEmpty()) {
                    i = 0;
                } else {
                    Iterator<T> it = listLIZ.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (C390820FDx.LIZ((IMContact) it.next()) && (i = i + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                    if (i > 0) {
                        int i2 = 0;
                        loop4: while (true) {
                            listLIZ.get(i2).setType(20);
                            while (true) {
                                i2++;
                                if (i2 >= i) {
                                    break loop4;
                                }
                                if (i2 != 0) {
                                    if (i2 == 2147483646) {
                                        if (i > Integer.MAX_VALUE && !this.G) {
                                            listLIZ.get(i2).setType(21);
                                        } else {
                                            listLIZ.get(i2).setType(22);
                                        }
                                    } else {
                                        listLIZ.get(i2).setType(22);
                                    }
                                }
                            }
                        }
                    }
                }
                if (yl1().LJIILJJIL().size() > 1 && Intrinsics.areEqual(yl1().LJIILJJIL().get(0), "recommend_fans")) {
                    if (i == 0) {
                        yl1().LJIILJJIL().remove(0);
                        yl1().LJIILIIL().remove(0);
                    } else {
                        yl1().LJIILIIL().set(0, Integer.valueOf(i));
                    }
                }
            }
            CO(listLIZ, yl1().hasMore());
            return;
        }
        yl1().LJII();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean El1() {
        ArrayList arrayList;
        List arrayList2;
        List arrayList3;
        boolean z;
        IMUser iMUser;
        List arrayList4;
        List<IMContact> value;
        int size = 0;
        if (this.f == 28) {
            if (ol1() <= this.H) {
                this.f1555m.setValue(this.g.getValue());
                return true;
            }
            new ArrayList();
            List<IMContact> value2 = this.f1555m.getValue();
            if (value2 != null) {
                size = value2.size();
            }
            ol1();
            List<IMContact> value3 = this.f1555m.getValue();
            if (value3 == null || (arrayList4 = CollectionsKt___CollectionsKt.toMutableList((Collection) value3)) == null) {
                arrayList4 = new ArrayList();
            }
            if (size < this.H && (value = this.g.getValue()) != null) {
                for (Object obj : value) {
                    if (!arrayList4.contains(obj) && size < this.H) {
                        arrayList4.add(obj);
                        size++;
                        if (size > this.H) {
                            break;
                        }
                    }
                }
            }
            this.f1555m.setValue(arrayList4);
            return false;
        }
        List<? extends IMContact> list = this.K;
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            arrayList = null;
            uid = null;
            String uid = null;
            if (!it.hasNext()) {
                break;
            }
            IMContact iMContact = (IMContact) it.next();
            if ((iMContact instanceof IMUser) && (iMUser = (IMUser) iMContact) != null) {
                uid = iMUser.getUid();
            }
            arrayList5.add(uid);
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList5);
        List<IMContact> value4 = this.g.getValue();
        if (value4 != null) {
            arrayList = new ArrayList();
            for (Object obj2 : value4) {
                IMContact iMContact2 = (IMContact) obj2;
                if (C390820FDx.LIZ(iMContact2)) {
                    Set<String> setAl1 = Al1();
                    Intrinsics.checkNotNull(iMContact2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                    IMUser iMUser2 = (IMUser) iMContact2;
                    if (!CollectionsKt___CollectionsKt.contains(setAl1, iMUser2.getUid()) && !set.contains(iMUser2.getUid())) {
                        arrayList.add(obj2);
                    }
                }
            }
        }
        List<IMContact> value5 = zl1().getValue();
        if (value5 == null || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) value5)) == null) {
            arrayList2 = new ArrayList();
        }
        List<IMContact> value6 = Bl1().getValue();
        if (value6 == null || (arrayList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) value6)) == null) {
            arrayList3 = new ArrayList();
        }
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            z = true;
            while (it2.hasNext()) {
                Object next = it2.next();
                if (!arrayList2.contains(next)) {
                    if (arrayList2.size() >= this.H) {
                        z = false;
                    } else {
                        arrayList2.add(next);
                    }
                }
                if (!arrayList3.contains(next)) {
                    arrayList3.add(next);
                }
            }
            if (z) {
            }
            zl1().setValue(arrayList2);
            Bl1().postValue(arrayList3);
            return z;
        }
        z = true;
        this.C = true;
        zl1().setValue(arrayList2);
        Bl1().postValue(arrayList3);
        return z;
    }

    @Override // X.InterfaceC1845330y0m
    public final void d6(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // X.InterfaceC1845390y0s
    public final void D2(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        this.g.postValue(new ArrayList());
        CrashlyticsWrapper.logException(t2);
    }

    public final void Il1(SharePackage sharePackage) {
        this.v = sharePackage;
        if (sharePackage != null) {
            if (CommonExtKt.LJJJIL(sharePackage) || CommonExtKt.LJJIII(sharePackage)) {
                C1723450uqC.LIZ().LIZ(this.f10819t);
            }
        }
    }

    @Override // X.InterfaceC1845330y0m
    public final void onLoadError(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        this.F = t2;
        this.g.postValue(new ArrayList());
        CrashlyticsWrapper.logException(t2);
    }

    public final void Gl1(List<? extends IMContact> contactList) {
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) pl1());
        for (Object obj : contactList) {
            if (mutableList.contains(obj)) {
                mutableList.remove(obj);
            } else {
                mutableList.add(obj);
            }
        }
        this.f1555m.postValue(mutableList);
    }

    public final void Hl1(IMContact iMContact) {
        List<IMContact> arrayList;
        List<IMContact> value = Bl1().getValue();
        if (value == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.contains(iMContact)) {
            arrayList.remove(iMContact);
        } else {
            arrayList.add(iMContact);
        }
        Bl1().postValue(arrayList);
    }

    @Override // X.AbstractC397190Fb0
    public final void wl1(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        if (this.f == 28) {
            super.wl1(contact);
            return;
        }
        if (this.y) {
            if (C390820FDx.LIZ(contact)) {
                Dl1(contact);
                return;
            } else {
                super.wl1(contact);
                Hl1(contact);
                return;
            }
        }
        super.wl1(contact);
    }

    public final boolean Dl1(IMContact fans) {
        List<IMContact> arrayList;
        Intrinsics.checkNotNullParameter(fans, "fans");
        List<IMContact> value = zl1().getValue();
        if (value == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.contains(fans)) {
            arrayList.remove(fans);
        } else {
            arrayList.add(fans);
        }
        boolean z = false;
        if (arrayList.size() > this.H) {
            return false;
        }
        zl1().setValue(arrayList);
        if (arrayList.size() == this.D) {
            z = true;
        }
        this.C = z;
        Hl1(fans);
        return true;
    }

    public final void Fl1(List<? extends IMContact> groupList) {
        Intrinsics.checkNotNullParameter(groupList, "groupList");
        List<IMContact> listPl1 = pl1();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listPl1) {
            if (!(obj instanceof IMConversation) || groupList.contains(obj)) {
                arrayList.add(obj);
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        for (Object obj2 : groupList) {
            if (!mutableList.contains(obj2)) {
                mutableList.add(obj2);
            }
        }
        this.f1555m.postValue(mutableList);
    }

    @Override // X.AbstractC397190Fb0
    public final void search(String str) {
        int i;
        if (str != null) {
            this.n.postValue(str);
            if (!this.W && (i = this.f) != 28) {
                if (i != 0 && i != 1 && i != 4 && i != 12) {
                    return;
                }
                yl1().search(str);
                return;
            }
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = this.V;
            List<IMContact> value = this.g.getValue();
            if (value == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            for (IMContact iMContact : value) {
                Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                arrayList.add(iMContact);
            }
            ImTask.callInBackground("DataModel_search", new ACallableS18S1200000_8(arrayList, str, this, 0)).continueWith(new AContinuationS297S0200000_8(booleanRef, this, 1));
            return;
        }
        this.n.postValue("");
        this.i.postValue(CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // X.InterfaceC1845330y0m
    public final void Dh(List<IMContact> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC1845390y0s
    public final void LLI(String keyword, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (this.A == 1) {
            C1835800xlP.LIZJ(list, AFLambdaS360S0000000_8.get$arr$(232));
        }
        if (this.y && (!Al1().isEmpty())) {
            MutableLiveData<List<IMContact>> mutableLiveData = this.i;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                IMContact iMContact = (IMContact) obj;
                if (C390820FDx.LIZ(iMContact)) {
                    Set<String> setAl1 = Al1();
                    Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                    if (!CollectionsKt___CollectionsKt.contains(setAl1, ((IMUser) iMContact).getUid())) {
                    }
                }
                arrayList.add(obj);
            }
            mutableLiveData.postValue(arrayList);
            return;
        }
        this.i.postValue(list);
    }

    @Override // X.InterfaceC1845330y0m
    public final void CO(List<IMContact> list, boolean z) {
        Triple triple;
        String initialLetter;
        IMUser iMUser;
        Intrinsics.checkNotNullParameter(list, "list");
        this.F = null;
        if (this.V0) {
            C396870FaU c396870FaU = new C396870FaU();
            c396870FaU.LIZ = list;
            c396870FaU.LIZIZ = z;
            this.b1 = c396870FaU;
            return;
        }
        this.b1 = null;
        List<IMUser> list2 = this.U;
        if (list2 != null) {
            Intrinsics.checkNotNull(list2);
            if (!list2.isEmpty()) {
                if (!this.V) {
                    Collection<?> collection = this.U;
                    Intrinsics.checkNotNull(collection);
                    list.removeAll(collection);
                }
                Collection<? extends IMContact> collection2 = this.U;
                Intrinsics.checkNotNull(collection2);
                list.addAll(0, collection2);
                if (this.f10817X != null && !CollectionsKt___CollectionsKt.contains(yl1().LJIILJJIL(), this.f10817X)) {
                    List<String> listLJIILJJIL = yl1().LJIILJJIL();
                    String str = this.f10817X;
                    Intrinsics.checkNotNull(str);
                    listLJIILJJIL.add(0, str);
                    List<Integer> listLJIILIIL = yl1().LJIILIIL();
                    List<IMUser> list3 = this.U;
                    Intrinsics.checkNotNull(list3);
                    listLJIILIIL.add(0, Integer.valueOf(list3.size()));
                }
            }
        }
        if (this.y) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (C390820FDx.LIZ((IMContact) obj)) {
                    arrayList.add(obj);
                }
            }
            this.E = arrayList;
            int size = arrayList.size();
            this.D = size;
            if (size > 0) {
                if (this.H == -1 && (list.get(0).getExtra("leftInviteNum") instanceof Integer)) {
                    Object extra = list.get(0).getExtra("leftInviteNum");
                    Intrinsics.checkNotNull(extra, "null cannot be cast to non-null type kotlin.Int");
                    this.H = ((Integer) extra).intValue();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("leftInviteFanCount is ");
                sb.append(this.H);
                IMLog.i("RelationMemberViewModel", StringBuilderCache.release(sb));
                if (yl1().LJIILJJIL().size() >= 1 && Intrinsics.areEqual(yl1().LJIILJJIL().get(0), "recommend_fans") && yl1().LJIILIIL().size() >= 1 && yl1().LJIILIIL().get(0).intValue() > Integer.MAX_VALUE && list.get(2147483646).getType() == 21) {
                    yl1().LJIILIIL().set(0, Integer.valueOf(UserPublishActiveness.INVALID_VALUE));
                } else {
                    yl1().LJIILIIL().set(0, Integer.valueOf(this.D));
                }
            }
        }
        if (this.A == 1) {
            C1835800xlP.LIZJ(list, AFLambdaS360S0000000_8.get$arr$(231));
        }
        if (this.f10818Y) {
            this.f10818Y = false;
            ArrayList arrayList2 = new ArrayList();
            List<String> list4 = this.H0;
            if (list4 != null) {
                for (String str2 : list4) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            IMContact iMContact = (IMContact) next;
                            if ((iMContact instanceof IMUser) && TextUtils.equals(((IMUser) iMContact).getUid(), str2)) {
                                if (next != null) {
                                    arrayList2.add(next);
                                }
                            }
                        }
                    }
                }
            }
            int size2 = arrayList2.size();
            int i = this.Z;
            if (size2 < i) {
                int iMin = Math.min(i, list.size());
                while (size2 < iMin) {
                    arrayList2.add(list.get(size2));
                    size2++;
                }
            }
            if (!arrayList2.isEmpty()) {
                Gl1(arrayList2);
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((IMContact) it2.next()).getUidS());
                }
                this.L0 = arrayList3;
            }
            if (this.P0) {
                list.removeAll(arrayList2);
                list.addAll(0, arrayList2);
            }
        }
        List<IMContact> list5 = this.M;
        List<String> listLJIILJJIL2 = yl1().LJIILJJIL();
        List<Integer> listLJIILIIL2 = yl1().LJIILIIL();
        ArrayList arrayList4 = (ArrayList) list5;
        if (arrayList4.isEmpty()) {
            triple = new Triple(list, listLJIILJJIL2, listLJIILIIL2);
        } else {
            Iterable<IndexedValue> iterableWithIndex = CollectionsKt___CollectionsKt.withIndex(arrayList4);
            if ((iterableWithIndex instanceof Collection) && ((Collection) iterableWithIndex).isEmpty()) {
                triple = new Triple(list, listLJIILJJIL2, listLJIILIIL2);
            } else {
                for (IndexedValue indexedValue : iterableWithIndex) {
                    if (!Intrinsics.areEqual(indexedValue.getValue(), CollectionsKt___CollectionsKt.getOrNull(list, indexedValue.getIndex()))) {
                        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                        Iterator it3 = arrayList4.iterator();
                        while (it3.hasNext()) {
                            IMContact iMContact2 = (IMContact) it3.next();
                            iMContact2.setType(2);
                            arrayList5.add(iMContact2);
                        }
                        ArrayList arrayList6 = new ArrayList();
                        for (Object obj2 : list) {
                            if (!arrayList4.contains(obj2)) {
                                arrayList6.add(obj2);
                            }
                        }
                        List<IMContact> listPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList5, (Iterable) arrayList6);
                        ArrayList arrayList7 = new ArrayList();
                        for (IMContact iMContact3 : listPlus) {
                            if (iMContact3.getType() != 5 && iMContact3.getType() != 6) {
                                if (iMContact3.getType() == 29) {
                                    initialLetter = "relevant";
                                } else {
                                    initialLetter = "recent";
                                }
                            } else if ((iMContact3 instanceof IMUser) && (iMUser = (IMUser) iMContact3) != null) {
                                initialLetter = iMUser.getInitialLetter();
                            } else {
                                initialLetter = null;
                            }
                            Pair pair = (Pair) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList7);
                            if (pair != null && Intrinsics.areEqual(pair.getFirst(), initialLetter)) {
                                arrayList7.set(arrayList7.size() - 1, new Pair(pair.getFirst(), Integer.valueOf(((Number) pair.getSecond()).intValue() + 1)));
                            } else {
                                Intrinsics.checkNotNull(initialLetter);
                                arrayList7.add(new Pair(initialLetter, 1));
                            }
                        }
                        Pair pairUnzip = CollectionsKt__IterablesKt.unzip(arrayList7);
                        triple = new Triple(listPlus, pairUnzip.getFirst(), pairUnzip.getSecond());
                    }
                }
                triple = new Triple(list, listLJIILJJIL2, listLJIILIIL2);
            }
        }
        this.g.postValue(triple.getFirst());
        this.j.postValue(TuplesKt.to(triple.getSecond(), triple.getThird()));
    }
}

package com.ss.android.ugc.aweme.im.sdk.relations.newpanel;

import X.AbstractC1840380xsn;
import X.C1723450uqC;
import X.C1839730xrk;
import X.C1840420xsr;
import X.C1840480xsx;
import X.C1840520xt1;
import X.C1840570xt6;
import X.C1840670xtG;
import X.C1841940xvJ;
import X.C1847680y4Z;
import X.C961410b16;
import X.InterfaceC1710080uUd;
import X.InterfaceC1840840xtX;
import X.InterfaceC1840850xtY;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.picker.monitor.ContactSelectPanelMonitor;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.base.BaseSearchableRelationModelV2;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.FilterData;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.LoadallType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ContactSelectListViewModel extends AbstractC1840380xsn<IMContact> implements InterfaceC1840840xtX<IMContact>, InterfaceC1840850xtY<IMContact> {
    public boolean A;
    public boolean j;
    public ContactParams k;
    public SharePackage s;
    public int v;
    public String w;
    public final Map<FilterData.Key, BaseSearchableRelationModelV2> l = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public FilterData.Key f10829m = FilterData.Key.NONE;
    public final MutableLiveData<Boolean> n = new MutableLiveData<>();
    public final MutableLiveData<Boolean> o = new MutableLiveData<>();
    public final MutableLiveData<Boolean> p = new MutableLiveData<>();
    public final MutableLiveData<C961410b16> q = new MutableLiveData<>();
    public final ContactSelectListViewModel$conversationListObserver$1 r = new InterfaceC1710080uUd() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel$conversationListObserver$1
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
            SharePackage sharePackage2 = this.a.s;
            if ((sharePackage2 != null && CommonExtKt.LJJJIL(sharePackage2)) || ((sharePackage = this.a.s) != null && CommonExtKt.LJJIII(sharePackage))) {
                ToolsExtKt.runInUIThread(new ALambdaS867S0100000_36(this.a, 713));
            }
        }
    };

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10830t = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(663));
    public List<String> u = CollectionsKt__CollectionsKt.emptyList();
    public List<String> x = CollectionsKt__CollectionsKt.emptyList();
    public final Lazy y = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(283));
    public final Lazy z = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(662));
    public final Lazy B = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(613));

    @Override // X.AbstractC1840380xsn
    public final void pl1() {
        this.n.setValue(Boolean.TRUE);
    }

    public final MutableLiveData<C1840480xsx> wl1() {
        return (MutableLiveData) this.f10830t.getValue();
    }

    public boolean isEmpty() {
        List<IMContact> list;
        C1840480xsx value = wl1().getValue();
        if (value == null || (list = value.LIZLLL) == null || !list.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1840380xsn, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Iterator it = ((LinkedHashMap) this.l).entrySet().iterator();
        while (it.hasNext()) {
            BaseSearchableRelationModelV2 baseSearchableRelationModelV2 = (BaseSearchableRelationModelV2) ((Map.Entry) it.next()).getValue();
            baseSearchableRelationModelV2.a = null;
            baseSearchableRelationModelV2.b = null;
            baseSearchableRelationModelV2.LIZIZ();
        }
        C1723450uqC.LIZ().LJJI(this.r);
    }

    public final FilterData ul1() {
        C1839730xrk c1839730xrk;
        List<FilterData> list;
        ContactParams contactParams = this.k;
        Object obj = null;
        if (contactParams == null || (c1839730xrk = contactParams.LJII) == null || (list = c1839730xrk.LIZ) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((FilterData) next).LIZ == this.f10829m) {
                obj = next;
                break;
            }
        }
        return (FilterData) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.ss.android.ugc.aweme.im.sdk.relations.newpanel.NewShareDataConfigModelV2] */
    public final BaseSearchableRelationModelV2 vl1() {
        C1840420xsr c1840420xsr;
        ListParams listParams;
        String str;
        Map<FilterData.Key, BaseSearchableRelationModelV2> map = this.l;
        FilterData.Key key = this.f10829m;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object obj = linkedHashMap.get(key);
        Object obj2 = obj;
        if (obj == null) {
            ContactParams contactParams = this.k;
            if (contactParams != null && (listParams = contactParams.LJIIIZ) != null && (str = listParams.LJJIJL) != null && str.length() != 0) {
                c1840420xsr = new NewShareDataConfigModelV2(this.k, this.f10829m);
            } else {
                c1840420xsr = new C1840420xsr(this.k, this.f10829m);
            }
            c1840420xsr.a = this;
            c1840420xsr.b = this;
            linkedHashMap.put(key, c1840420xsr);
            obj2 = c1840420xsr;
        }
        return (BaseSearchableRelationModelV2) obj2;
    }

    public final boolean xl1() {
        Integer numValueOf;
        if (this.f != null && this.i.getValue() != null) {
            List<? extends IMContact> list = this.f;
            Integer numValueOf2 = null;
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            List<IMContact> value = this.i.getValue();
            if (value != null) {
                numValueOf2 = Integer.valueOf(value.size());
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void yl1() {
        String string;
        String strLIZIZ;
        C1847680y4Z c1847680y4Z = C1847680y4Z.LIZIZ;
        SharePackage sharePackage = this.s;
        String str = null;
        if (sharePackage != null) {
            string = sharePackage.getExtras().getString("enter_method");
        } else {
            string = null;
        }
        if (!c1847680y4Z.LJ(string)) {
            return;
        }
        boolean zIsEmpty = isEmpty();
        if (zIsEmpty) {
            str = "empty_contact";
        }
        SharePackage sharePackage2 = this.s;
        if (sharePackage2 == null || (strLIZIZ = C1841940xvJ.LIZIZ(sharePackage2)) == null) {
            strLIZIZ = "";
        }
        c1847680y4Z.LIZJ(4, strLIZIZ, zIsEmpty, str, null, null);
    }

    @Override // X.InterfaceC1840850xtY
    public final void D2(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        CrashlyticsWrapper.logException(t2);
    }

    @Override // X.AbstractC1840380xsn
    public final void search(String str) {
        if (str != null) {
            vl1().LJ(str);
        } else {
            this.h.postValue(CollectionsKt__CollectionsKt.emptyList());
        }
    }

    public final void sl1(List<? extends IMContact> memberList) {
        List<IMContact> arrayList;
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        List<IMContact> value = this.i.getValue();
        if (value == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
            arrayList = new ArrayList<>();
        }
        for (IMContact iMContact : memberList) {
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((IMContact) it.next()).getSingleId(), iMContact.getSingleId())) {
                        break;
                    }
                }
            }
            List<String> list = this.u;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(iMContact.getSingleId(), it2.next())) {
                        break;
                    }
                }
            }
            arrayList.add(iMContact);
        }
        this.i.postValue(arrayList);
    }

    public final void tl1(List<? extends IMContact> memberList) {
        List<IMContact> arrayList;
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        List<IMContact> value = this.i.getValue();
        if (value == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
            arrayList = new ArrayList<>();
        }
        for (IMContact iMContact : memberList) {
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator<T> it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(((IMContact) it.next()).getSingleId(), iMContact.getSingleId())) {
                        List<String> list = this.x;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it2 = list.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(iMContact.getSingleId(), it2.next())) {
                                    break;
                                }
                            }
                        }
                        arrayList.remove(iMContact);
                    }
                }
            }
        }
        this.i.postValue(arrayList);
    }

    @Override // X.InterfaceC1840850xtY
    public final void LLI(String keyword, List list) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.h.postValue(list);
    }

    @Override // X.AbstractC1840380xsn
    public final void ql1(boolean z, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        ContactSelectPanelMonitor.LIZLLL();
        C1840520xt1.LIZIZ = System.currentTimeMillis();
        List<IMContact> listLIZJ = vl1().LIZJ();
        if (!listLIZJ.isEmpty()) {
            if (!z) {
                zi1(listLIZJ, vl1().LIZ(), LoadallType.TOTAL, vl1().hasMore());
                return;
            }
        } else {
            if (z) {
            }
            vl1().refresh();
        }
        vl1().resetData();
        vl1().refresh();
    }

    public C1840480xsx zl1(C1840480xsx originContactData, List<? extends IMContact> list) {
        String singleId;
        String singleId2;
        Intrinsics.checkNotNullParameter(originContactData, "originContactData");
        if ((originContactData.LIZJ && !originContactData.LIZ) || this.f10829m != FilterData.Key.NONE) {
            return originContactData;
        }
        List<IMContact> list2 = originContactData.LIZLLL;
        ArrayList arrayList = new ArrayList();
        for (IMContact iMContact : list2) {
            if (iMContact != null && (singleId2 = iMContact.getSingleId()) != null) {
                arrayList.add(singleId2);
            }
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (IMContact iMContact2 : list) {
            if (iMContact2 != null && (singleId = iMContact2.getSingleId()) != null) {
                arrayList2.add(singleId);
            }
        }
        Set set2 = CollectionsKt___CollectionsKt.toSet(arrayList2);
        if (set2 == null) {
            set2 = SetsKt__SetsKt.emptySet();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : set2) {
            if (!set.contains(obj)) {
                for (IMContact iMContact3 : list) {
                    if (Intrinsics.areEqual(iMContact3.getSingleId(), obj)) {
                        arrayList3.add(iMContact3);
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        if (!arrayList3.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.addAll(arrayList3);
            arrayList4.addAll(originContactData.LIZLLL);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(new C1840570xt6(new C1840670xtG("", null), 0, arrayList3));
            int size = arrayList3.size();
            List<C1840570xt6> list3 = originContactData.LJ;
            if (list3 != null) {
                for (C1840570xt6 c1840570xt6 : list3) {
                    arrayList5.add(new C1840570xt6(c1840570xt6.LIZ, c1840570xt6.LIZIZ + size, c1840570xt6.LIZJ));
                }
            }
            return new C1840480xsx(originContactData.LIZ, originContactData.LIZIZ, originContactData.LIZJ, arrayList4, arrayList5, originContactData.LJFF);
        }
        return originContactData;
    }

    @Override // X.InterfaceC1840840xtX
    public final void zi1(List<IMContact> list, List<C1840570xt6> sectionList, LoadallType loadAllType, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(sectionList, "sectionList");
        Intrinsics.checkNotNullParameter(loadAllType, "loadAllType");
        wl1().setValue(zl1(new C1840480xsx(true, loadAllType, false, list, sectionList, z), ml1()));
    }
}

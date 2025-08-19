package com.ss.android.ugc.aweme.im.sdk.group.viewmodel;

import X.AbstractC397190Fb0;
import X.C0FQE;
import X.C1754270vdu;
import X.C1838770xqC;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C398590FdG;
import X.InterfaceC1845330y0m;
import X.InterfaceC1845390y0s;
import X.InterfaceC397890Fc8;
import Y.AConsumerS96S0100000_8;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2;
import com.ss.android.ugc.aweme.im.sdk.relations.core.BaseRelationModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS134S1100000_8;
import kotlin.jvm.internal.ALambdaS231S0300000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CallingInviteFriendViewModelV2 extends AbstractC397190Fb0<Object> implements InterfaceC1845390y0s, InterfaceC397890Fc8, InterfaceC1845330y0m<IMContact> {
    public static final /* synthetic */ int V = 0;

    /* renamed from: J, reason: collision with root package name */
    public int f10736J;
    public boolean K;
    public boolean L;
    public String M;
    public boolean N;
    public boolean Q;
    public String u;
    public String v;
    public boolean w;
    public boolean x;
    public List<? extends IMContact> y;

    /* renamed from: t, reason: collision with root package name */
    public final String f10738t = "CallingInviteFriendViewModel";
    public final List<IMContact> z = new ArrayList();
    public final List<IMContact> A = new ArrayList();
    public List<String> B = CollectionsKt__CollectionsKt.emptyList();
    public List<String> C = CollectionsKt__CollectionsKt.emptyList();
    public final List<IMContact> D = new ArrayList();
    public final List<IMContact> E = new ArrayList();
    public List<IMContact> F = new ArrayList();
    public final List<IMContact> G = new ArrayList();
    public final List<IMContact> H = new ArrayList();
    public final List<IMContact> I = new ArrayList();

    /* renamed from: O, reason: collision with root package name */
    public int f10737O = -1;
    public int P = 1;
    public final Lazy R = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(225));
    public final Lazy S = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(226));
    public final Lazy T = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 285));
    public final Lazy U = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 521));

    @Override // X.AbstractC397190Fb0
    public final boolean ml1() {
        return false;
    }

    @Override // X.AbstractC397190Fb0
    public final void refresh() {
        fy(false);
    }

    @Override // X.AbstractC397190Fb0, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ((ArrayList) this.z).clear();
        this.f1555m.postValue(CollectionsKt__CollectionsKt.emptyList());
        ((ArrayList) this.G).clear();
        ((ArrayList) this.I).clear();
    }

    @Override // X.AbstractC397190Fb0
    public final void tl1() {
        String str = this.u;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("event_type", "click_search");
        c1849320y7D.LJJIFFI("room_id", str);
        c1849320y7D.LJJIFFI("is_host", "");
        C1866710yZG.LJFF("chat_room_event", c1849320y7D.builder());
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
        CrashlyticsWrapper.logException(t2);
    }

    public final void xl1(IMContact user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (((ArrayList) this.H).contains(user)) {
            ((ArrayList) this.H).remove(user);
        }
        ((ArrayList) this.H).add(0, user);
    }

    public static String Bl1(IMContact iMContact) {
        if (iMContact instanceof IMMember) {
            return ((IMMember) iMContact).getSortWeight();
        }
        if (iMContact instanceof IMUser) {
            return ((IMUser) iMContact).getSortWeight();
        }
        if (iMContact instanceof IMConversation) {
            return ((IMConversation) iMContact).getInitialName();
        }
        return null;
    }

    public final int Al1(IMContact imContact) {
        Intrinsics.checkNotNullParameter(imContact, "imContact");
        if (((ArrayList) this.A).contains(imContact)) {
            return ChatVideoMemberType.IN_ROOM.getValue();
        }
        if (((ArrayList) this.D).contains(imContact)) {
            return ChatVideoMemberType.ACTIVE.getValue();
        }
        if (this.F.contains(imContact)) {
            return ChatVideoMemberType.REST.getValue();
        }
        if (((ArrayList) this.E).contains(imContact)) {
            return ChatVideoMemberType.RECENT.getValue();
        }
        if (((ArrayList) this.H).contains(imContact)) {
            return ChatVideoMemberType.SEARCH.getValue();
        }
        return ChatVideoMemberType.UNDEFINE.getValue();
    }

    @Override // X.InterfaceC397890Fc8
    public final void fy(boolean z) {
        this.K = z;
        int i = this.f;
        if (i != 27 && i != 36 && i != 40) {
            return;
        }
        List<IMContact> listLIZ = ((BaseRelationModel) this.U.getValue()).LIZ();
        StringBuilder sb = new StringBuilder("initInviteFriendList: [");
        sb.append(listLIZ.size());
        sb.append("] ");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            arrayList.add(((IMContact) it.next()).getDisplayName());
        }
        sb.append(arrayList);
        IMLog.LIZIZ("xrtc_CallingInviteFriendViewModel", sb.toString());
        if (!listLIZ.isEmpty()) {
            CO(listLIZ, false);
        } else {
            ((BaseRelationModel) this.U.getValue()).LJII();
        }
    }

    @Override // X.AbstractC397190Fb0
    public final void search(final String str) {
        if (str != null) {
            this.n.postValue(str);
            final ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = new ArrayList();
            List<? extends IMContact> list = this.y;
            if (list != null) {
                for (IMContact iMContact : list) {
                    if (iMContact instanceof IMUser) {
                        arrayList.add(iMContact);
                    } else if (iMContact instanceof IMMember) {
                        IMUser imUser = ((IMMember) iMContact).getImUser();
                        if (imUser != null) {
                            arrayList.add(imUser);
                        }
                    } else if (iMContact instanceof IMConversation) {
                        arrayList2.add(iMContact);
                    }
                }
            }
            Disposable disposableSubscribe = Observable.create(new ObservableOnSubscribe() { // from class: X.0FbG
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<List<IMContact>> source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    C397360FbH c397360FbHLJFF = C397360FbH.LJFF();
                    List<IMUser> list2 = arrayList;
                    String str2 = str;
                    c397360FbHLJFF.getClass();
                    List listLJI = C397360FbH.LJI(str2, list2, true, true, false);
                    List listLIZIZ = C397340FbF.LIZIZ(str, arrayList2);
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Intrinsics.checkNotNull(listLJI);
                    linkedHashSet.addAll(listLJI);
                    linkedHashSet.addAll(listLIZIZ);
                    source.onNext(CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet));
                }
            }).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS96S0100000_8(new ALambdaS134S1100000_8(this, str, 12), 19), new AConsumerS96S0100000_8(new ALambdaS892S0100000_8(this, 261), 19));
            ((CompositeDisposable) this.R.getValue()).clear();
            ((CompositeDisposable) this.R.getValue()).add(disposableSubscribe);
            String str2 = this.u;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("event_type", "search_friend");
            c1849320y7D.LJJIFFI("room_id", str2);
            c1849320y7D.LJJIFFI("is_host", "");
            C1866710yZG.LJFF("chat_room_event", c1849320y7D.builder());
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
        MutableLiveData<List<IMContact>> mutableLiveData = this.i;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((IMContact) obj).getSecUid(), C0FQE.LIZIZ().getSecUid())) {
                arrayList.add(obj);
            }
        }
        mutableLiveData.postValue(arrayList);
    }

    public final void yl1(final List<? extends IMContact> list, final Function2<? super List<? extends IMContact>, ? super List<? extends IMContact>, Unit> function2) {
        String str = this.f10738t;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mergeGroupMemberList, shareList.size=");
        sb.append(list.size());
        sb.append(", thread=");
        sb.append(ThreadMethodProxy.currentThread());
        sb.append(", conversationId=");
        sb.append(this.v);
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
        String str2 = this.v;
        if (str2 != null && str2.length() != 0) {
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            GroupMemberManager.LJIIJJI(str2, new Function1<List<? extends IMMember>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2$configGroupMemberDataIfNeed$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
                /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMMember> list2) {
                    ?? EmptyList;
                    List<? extends IMMember> list3 = list2;
                    if (list3 != null) {
                        EmptyList = new ArrayList();
                        for (Object obj : list3) {
                            if (!Intrinsics.areEqual(((IMContact) obj).getSecUid(), C0FQE.LIZIZ().getSecUid())) {
                                EmptyList.add(obj);
                            }
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    String str3 = this.this$0.f10738t;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mergeGroupMemberList, otherMemberList.size=");
                    sb2.append(EmptyList.size());
                    sb2.append(", thread=");
                    sb2.append(ThreadMethodProxy.currentThread());
                    CrashlyticsWrapper.log(str3, StringBuilderCache.release(sb2));
                    CallingInviteFriendViewModelV2 callingInviteFriendViewModelV2 = this.this$0;
                    for (IMContact iMContact : EmptyList) {
                        String str4 = callingInviteFriendViewModelV2.f10738t;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("mergeGroupMemberList, otherMemberList.forEach=");
                        sb3.append(iMContact.getDisplayName());
                        CrashlyticsWrapper.log(str4, StringBuilderCache.release(sb3));
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(EmptyList, 10));
                    Iterator it = EmptyList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((IMContact) it.next()).getSecUid());
                    }
                    HashSet hashSet = CollectionsKt___CollectionsKt.toHashSet(arrayList2);
                    List<IMContact> list4 = list;
                    CallingInviteFriendViewModelV2 callingInviteFriendViewModelV22 = this.this$0;
                    for (IMContact iMContact2 : list4) {
                        if ((((Boolean) callingInviteFriendViewModelV22.T.getValue()).booleanValue() && (iMContact2 instanceof IMConversation)) || hashSet.contains(iMContact2.getSecUid())) {
                            arrayList.add(iMContact2);
                        }
                    }
                    List<IMContact> list5 = list;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
                    Iterator it2 = list5.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((IMContact) it2.next()).getSecUid());
                    }
                    HashSet hashSet2 = CollectionsKt___CollectionsKt.toHashSet(arrayList3);
                    for (IMContact iMContact3 : EmptyList) {
                        if (!hashSet2.contains(iMContact3.getSecUid())) {
                            arrayList.add(iMContact3);
                        }
                    }
                    CrashlyticsWrapper.log(this.this$0.f10738t, "mergeGroupMemberList, shareMemberList.size=" + arrayList.size() + ", thread=" + ThreadMethodProxy.currentThread());
                    CallingInviteFriendViewModelV2 callingInviteFriendViewModelV23 = this.this$0;
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        IMContact iMContact4 = (IMContact) it3.next();
                        String str5 = callingInviteFriendViewModelV23.f10738t;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("mergeGroupMemberList, shareMemberList.forEach=");
                        sb4.append(iMContact4.getDisplayName());
                        CrashlyticsWrapper.log(str5, StringBuilderCache.release(sb4));
                    }
                    CrashlyticsWrapper.log(this.this$0.f10738t, "mergeGroupMemberList, sortedList.size=" + arrayList.size() + ", thread=" + ThreadMethodProxy.currentThread());
                    CallingInviteFriendViewModelV2 callingInviteFriendViewModelV24 = this.this$0;
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        IMContact iMContact5 = (IMContact) it4.next();
                        String str6 = callingInviteFriendViewModelV24.f10738t;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("mergeGroupMemberList, sortedList.forEach=");
                        sb5.append(iMContact5.getDisplayName());
                        CrashlyticsWrapper.log(str6, StringBuilderCache.release(sb5));
                    }
                    function2.invoke(arrayList, EmptyList);
                    return Unit.INSTANCE;
                }
            }, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014f A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:70:0x014b, B:72:0x014f, B:74:0x0157), top: B:79:0x014b }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0157 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:70:0x014b, B:72:0x014f, B:74:0x0157), top: B:79:0x014b }] */
    @Override // X.InterfaceC1845330y0m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CO(java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2.CO(java.util.List, boolean):void");
    }

    public final void zl1(List<? extends IMContact> list, List<? extends IMContact> list2) {
        boolean z;
        int iIntValue;
        String str;
        Integer numLJJII;
        Long lValueOf;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str2 = this.f10738t;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("configMemberData, list.size=");
        sb.append(list.size());
        sb.append(", thread=");
        sb.append(ThreadMethodProxy.currentThread());
        CrashlyticsWrapper.log(str2, StringBuilderCache.release(sb));
        IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
        ((ArrayList) this.D).clear();
        ((ArrayList) this.E).clear();
        if (this.K) {
            ((ArrayList) this.z).clear();
        }
        this.F = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        ArrayList arrayList = new ArrayList();
        List<? extends IMContact> list3 = null;
        if (xrtcProxy != null) {
            String str3 = this.u;
            Conversation conversationLIZJ = C1838770xqC.LIZJ(this.v);
            if (conversationLIZJ != null) {
                lValueOf = Long.valueOf(conversationLIZJ.getConversationShortId());
            } else {
                lValueOf = null;
            }
            xrtcProxy.LJJIJIIJIL(str3, lValueOf, new ALambdaS231S0300000_8(this, (CallingInviteFriendViewModelV2) list, list2, (List<? extends IMContact>) 30));
        }
        Iterator it = ((ArrayList) this.A).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!((ArrayList) this.z).contains(next)) {
                ((ArrayList) this.z).add(next);
            }
        }
        this.F.removeAll(this.A);
        arrayList.addAll(this.A);
        String str4 = this.f10738t;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("configMemberData, unselectedMemberList=");
        sb2.append(((ArrayList) this.z).size());
        sb2.append(", sortedList.size=");
        sb2.append(arrayList.size());
        CrashlyticsWrapper.log(str4, StringBuilderCache.release(sb2));
        String str5 = this.f10738t;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("js_tst, configData searchSelectedMemberList=");
        sb3.append(((ArrayList) this.H).size());
        sb3.append(", sortedList.size=");
        sb3.append(arrayList.size());
        CrashlyticsWrapper.log(str5, StringBuilderCache.release(sb3));
        Iterator it2 = ((ArrayList) this.H).iterator();
        while (it2.hasNext()) {
            IMContact iMContact = (IMContact) it2.next();
            String str6 = this.f10738t;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("js_tst, configData searchSelectedMember=");
            sb4.append(iMContact.getDisplayName());
            CrashlyticsWrapper.log(str6, StringBuilderCache.release(sb4));
        }
        this.F.removeAll(this.H);
        arrayList.addAll(this.H);
        String str7 = this.M;
        if (str7 != null && str7.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            String str8 = this.M;
            if (str8 == null) {
                str8 = "";
            }
            if (UserActiveStatusManager.LJIILJJIL(str8).getFirst().booleanValue()) {
                Iterator<T> it3 = this.F.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next2 = it3.next();
                    if (Intrinsics.areEqual(((IMContact) next2).getSecUid(), this.M)) {
                        if (next2 != null) {
                            ((ArrayList) this.D).add(next2);
                            this.F.remove(next2);
                        }
                    }
                }
            }
        }
        List<IMContact> list4 = this.D;
        List<IMContact> list5 = this.F;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list5) {
            String secUid = ((IMContact) obj).getSecUid();
            if (secUid == null) {
                secUid = "";
            }
            if (UserActiveStatusManager.LJIILJJIL(secUid).getFirst().booleanValue()) {
                arrayList2.add(obj);
            }
        }
        ((ArrayList) list4).addAll(arrayList2);
        this.F.removeAll(this.D);
        arrayList.addAll(this.D);
        String str9 = this.f10738t;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("configMemberData, filter active member=");
        sb5.append(((ArrayList) this.D).size());
        sb5.append(", sortedList.size=");
        sb5.append(arrayList.size());
        CrashlyticsWrapper.log(str9, StringBuilderCache.release(sb5));
        int size = this.f10737O;
        if (size <= 0) {
            size = 15;
        }
        List<IMContact> list6 = this.E;
        List<IMContact> list7 = this.F;
        if (list7.size() <= size) {
            size = this.F.size();
        }
        ((ArrayList) list6).addAll(list7.subList(0, size));
        this.F.removeAll(this.E);
        Iterator it4 = ((ArrayList) this.E).iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next3 = it4.next();
            if (Intrinsics.areEqual(((IMContact) next3).getSecUid(), this.M)) {
                if (next3 != null) {
                    ((ArrayList) this.E).remove(next3);
                    ((ArrayList) this.E).add(0, next3);
                }
            }
        }
        arrayList.addAll(this.E);
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(this.F, new Comparator() { // from class: X.02Id
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                this.a.getClass();
                String strBl1 = CallingInviteFriendViewModelV2.Bl1((IMContact) t2);
                this.a.getClass();
                return ComparisonsKt__ComparisonsKt.compareValues(strBl1, CallingInviteFriendViewModelV2.Bl1((IMContact) t3));
            }
        });
        arrayList.addAll(listSortedWith);
        this.F = CollectionsKt___CollectionsKt.toMutableList((Collection) listSortedWith);
        boolean z2 = this.K;
        CrashlyticsWrapper.log("xrtc_CallingInviteFriendViewModel", "configMemberData, needRefresh, enableChooseActiveUser=true， voipRoomMemberList=" + ((ArrayList) this.A).size());
        if (z2) {
            ((ArrayList) this.G).clear();
            IIMXRtcProxy xrtcProxy2 = C1754270vdu.LIZ().getProxy().getXrtcProxy();
            if (xrtcProxy2 != null && (numLJJII = xrtcProxy2.LJJII(this.u)) != null) {
                iIntValue = numLJJII.intValue();
            } else {
                iIntValue = 6;
            }
            int i = (iIntValue - this.f10736J) - 1;
            List<IMContact> list8 = this.G;
            if (i > 0 && (str = this.M) != null) {
                Iterator it5 = arrayList.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next4 = it5.next();
                    if (Intrinsics.areEqual(str, ((IMContact) next4).getSecUid())) {
                        if (next4 != null) {
                            ((ArrayList) list8).add(next4);
                        }
                    }
                }
            }
            if (this.L) {
                List<IMContact> list9 = this.D;
                ArrayList arrayList3 = new ArrayList();
                Iterator it6 = ((ArrayList) list9).iterator();
                while (it6.hasNext()) {
                    Object next5 = it6.next();
                    if (!((ArrayList) this.z).contains(next5)) {
                        arrayList3.add(next5);
                    }
                }
                ArrayList arrayList4 = (ArrayList) list8;
                arrayList4.addAll(CollectionsKt___CollectionsKt.take(arrayList3, i - arrayList4.size()));
            }
            this.f1555m.postValue(list8);
        }
        CrashlyticsWrapper.log("xrtc_CallingInviteFriendViewModel", "configMemberData, check is voip member list full, voipRoomMemberList=" + ((ArrayList) this.A).size());
        ((ArrayList) this.I).clear();
        ((ArrayList) this.I).addAll(arrayList);
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ((BaseRelationModel) this.U.getValue()).e.getValue());
        if (mutableList != null) {
            Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList);
            mutableSet.addAll(mutableList);
            list3 = CollectionsKt___CollectionsKt.toList(mutableSet);
        }
        this.y = list3;
        this.g.postValue(arrayList);
        MutableLiveData<Pair<List<String>, List<Integer>>> mutableLiveData = this.j;
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        arrayList5.add("inRoom");
        arrayList6.add(Integer.valueOf(((ArrayList) this.A).size()));
        String str10 = this.f10738t;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("getVideoChatSectionIndex, indexLetters.size=");
        sb6.append(arrayList6.size());
        CrashlyticsWrapper.log(str10, StringBuilderCache.release(sb6));
        arrayList5.add("active");
        arrayList6.add(Integer.valueOf(((ArrayList) this.D).size()));
        arrayList5.add("recent");
        arrayList6.add(Integer.valueOf(((ArrayList) this.D).size()));
        arrayList5.addAll((Collection) C398590FdG.LIZJ(this.F).getFirst());
        arrayList6.addAll((Collection) C398590FdG.LIZJ(this.F).getSecond());
        mutableLiveData.postValue(TuplesKt.to(arrayList5, arrayList6));
        String str11 = this.f10738t;
        StringBuilder sb7 = new StringBuilder("configMemberData ends, enableChooseActiveUser=true, cost=");
        sb7.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        sb7.append(" ms,voipRoomList=");
        List<IMContact> list10 = this.A;
        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list10, 10));
        Iterator it7 = ((ArrayList) list10).iterator();
        while (it7.hasNext()) {
            arrayList7.add(((IMContact) it7.next()).getDisplayName());
        }
        sb7.append(arrayList7);
        sb7.append(",activeMemberList=");
        List<IMContact> list11 = this.D;
        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list11, 10));
        Iterator it8 = ((ArrayList) list11).iterator();
        while (it8.hasNext()) {
            arrayList8.add(((IMContact) it8.next()).getDisplayName());
        }
        sb7.append(arrayList8);
        sb7.append(", restGroupMemberList=");
        List<IMContact> list12 = this.F;
        ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list12, 10));
        Iterator<T> it9 = list12.iterator();
        while (it9.hasNext()) {
            arrayList9.add(((IMContact) it9.next()).getDisplayName());
        }
        sb7.append(arrayList9);
        sb7.append(",defaultSelectedMemberList=");
        List<IMContact> list13 = this.G;
        ArrayList arrayList10 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list13, 10));
        Iterator it10 = ((ArrayList) list13).iterator();
        while (it10.hasNext()) {
            arrayList10.add(((IMContact) it10.next()).getDisplayName());
        }
        sb7.append(arrayList10);
        CrashlyticsWrapper.log(str11, sb7.toString());
    }
}

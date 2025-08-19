package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.model;

import X.AbstractC1859050yMu;
import X.C1723450uqC;
import X.C1730040v0p;
import X.C1730050v0q;
import X.C1731340v2v;
import X.C1747030vSE;
import X.C1748690vUu;
import X.C1754740vef;
import X.C1859640yNr;
import X.C1859720yNz;
import X.C1859730yO0;
import X.C1860310yOw;
import X.C1860330yOy;
import X.C20433714qi;
import X.C568800MCl;
import X.C964080b5P;
import X.InterfaceC1838070xp4;
import X.InterfaceC1860300yOv;
import X.InterfaceC1865550yXO;
import X.InterfaceC20414914ng;
import X.InterfaceC20415014nh;
import Y.ACallableS129S0200000_36;
import Y.ACallableS423S0100000_36;
import Y.AComparatorS66S0000000_12;
import Y.AComparatorS87S0000000_36;
import Y.AContinuationS657S0100000_1;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.client.RefreshStrangerSource;
import com.bytedance.ies.im.core.client.StrangerBoxModelImpl;
import com.bytedance.ies.im.core.client.StrangerListModelImpl;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.mi.StrangerQueryType;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.stranger.StrangerBox;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.IMAccountDataManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.model.FilteredSessionDataModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionMessageRepo;
import com.ss.android.ugc.aweme.im.sdk.single.IMUserLabelManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FilteredSessionDataModel extends ViewModel implements InterfaceC1838070xp4, InterfaceC1865550yXO {
    public static final ArrayList<String> q = new ArrayList<>();
    public static long r;
    public static final ArrayList<String> s;
    public volatile List<Conversation> f;
    public volatile List<Conversation> g;
    public volatile boolean j;
    public volatile boolean k;
    public volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public volatile C1859640yNr f10720m;
    public boolean n;
    public final int a = 1000;
    public final int b = 50;
    public final int c = 300;
    public final long d = 300;
    public final int e = 12;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(268));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(422));
    public final Lazy o = LazyKt__LazyJVMKt.lazy((FilteredSessionDataModel$filteredConversationLiveData$2) new Function0<MutableLiveData<Map<String, ? extends List<? extends Object>>>>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.model.FilteredSessionDataModel$filteredConversationLiveData$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MutableLiveData<Map<String, ? extends List<? extends Object>>> invoke() {
            return new MutableLiveData<>();
        }
    });
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(711));

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("0");
        arrayList.add(ProfileManager.VERSION);
        arrayList.add("7");
        arrayList.add("2");
        arrayList.add("6");
        arrayList.add("3");
        arrayList.add("4");
        arrayList.add("5");
        arrayList.add("key_all");
        s = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0yOt] */
    public final MutableLiveData<Map<String, List<Object>>> el1() {
        if (this.n) {
            return (MutableLiveData) this.o.getValue();
        }
        this.n = true;
        SubscriptionMessageRepo subscriptionMessageRepo = IMAccountDataManager.a;
        AFLambdaS334S0000000_36 callback = AFLambdaS334S0000000_36.get$arr$(543);
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lazy lazy = IMAccountDataManager.b;
        synchronized (lazy.getValue()) {
            ((LinkedList) lazy.getValue()).add(callback);
        }
        C1860330yOy.LIZ().getClass();
        ((CopyOnWriteArraySet) StrangerBoxModelImpl.c.getValue()).add(this);
        C1860330yOy.LIZ().LIZ(RefreshStrangerSource.PRIVATE_SESSION_MANAGER);
        C1723450uqC.LIZ().LJIIL(new int[]{IMEnum.ConversationType.SINGLE_CHAT}, Long.MAX_VALUE, this.a, true, new InterfaceC20414914ng() { // from class: X.0yOs
            @Override // X.InterfaceC20414914ng
            public final void LIZ(final List list, boolean z, long j) {
                int size;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onQueryConversation:");
                if (list != null) {
                    size = list.size();
                } else {
                    size = -1;
                }
                sb.append(size);
                IMLog.LIZ(StringBuilderCache.release(sb));
                this.LIZ.f = list;
                final FilteredSessionDataModel filteredSessionDataModel = this.LIZ;
                ImTask.callInBackground("FilteredSessionDataModel_fetchNormalConversations", new Callable() { // from class: X.0yOr
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String userLabelInfo;
                        Integer numLJ;
                        FilteredSessionDataModel filteredSessionDataModel2 = filteredSessionDataModel;
                        List<Conversation> list2 = list;
                        synchronized (filteredSessionDataModel2) {
                            Intrinsics.checkNotNull(list2);
                            for (Map.Entry entry : ((LinkedHashMap) IMUserLabelManager.LIZJ(list2)).entrySet()) {
                                IMUser iMUser = (IMUser) entry.getValue();
                                if (iMUser != null) {
                                    userLabelInfo = iMUser.getUserLabelInfo();
                                } else {
                                    userLabelInfo = null;
                                }
                                C964080b5P c964080b5P = (C964080b5P) C0K4F.LIZIZ(C964080b5P.class, userLabelInfo);
                                if (c964080b5P != null && (numLJ = c964080b5P.LJ()) != null) {
                                    numLJ.intValue();
                                    ((ConcurrentHashMap) filteredSessionDataModel2.h.getValue()).put(entry.getKey(), c964080b5P);
                                }
                            }
                            filteredSessionDataModel2.j = true;
                            filteredSessionDataModel2.fl1();
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        C1860310yOw c1860310yOw = InterfaceC1860300yOv.e4;
        int i = this.b;
        c1860310yOw.getClass();
        C1730040v0p.LIZ.getClass();
        new StrangerListModelImpl(i, StrangerQueryType.ALL).LIZIZ().Mh(new InterfaceC20415014nh() { // from class: X.0yOt
            @Override // X.InterfaceC20415014nh
            public final void LIZ(final List list) {
                int size;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onQueryStrangerConversationList:");
                if (list != null) {
                    size = list.size();
                } else {
                    size = -1;
                }
                sb.append(size);
                IMLog.LIZ(StringBuilderCache.release(sb));
                final FilteredSessionDataModel filteredSessionDataModel = this.LIZ;
                ImTask.callInBackground("FilteredSessionDataModel_fetchStrangerConversations", new Callable() { // from class: X.0yOq
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Integer numLJ;
                        FilteredSessionDataModel filteredSessionDataModel2 = filteredSessionDataModel;
                        List<Conversation> list2 = list;
                        synchronized (filteredSessionDataModel2) {
                            Intrinsics.checkNotNull(list2);
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list2) {
                                if (true ^ C1727090uw4.LIZ((Conversation) obj)) {
                                    arrayList.add(obj);
                                }
                            }
                            filteredSessionDataModel2.g = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                            for (Map.Entry entry : ((LinkedHashMap) FilteredSessionDataModel.cl1(list2)).entrySet()) {
                                C964080b5P c964080b5P = (C964080b5P) C0K4F.LIZIZ(C964080b5P.class, (String) entry.getValue());
                                if (c964080b5P != null && (numLJ = c964080b5P.LJ()) != null) {
                                    int iIntValue = numLJ.intValue();
                                    ((ConcurrentHashMap) filteredSessionDataModel2.h.getValue()).put(entry.getKey(), c964080b5P);
                                    ((ConcurrentHashSet) filteredSessionDataModel2.p.getValue()).add(String.valueOf(iIntValue));
                                }
                            }
                            filteredSessionDataModel2.k = true;
                            filteredSessionDataModel2.fl1();
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        return (MutableLiveData) this.o.getValue();
    }

    public final synchronized void fl1() {
        AComparatorS87S0000000_36 aComparatorS87S0000000_36;
        if (this.j && this.k && this.l) {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            List<AbstractC1859050yMu> listYk1 = Yk1(this.f);
            C1859640yNr c1859640yNr = this.f10720m;
            if (c1859640yNr != null) {
                ((ArrayList) listYk1).add(c1859640yNr);
                c1859640yNr.P = "PRIVATE_SESSION_MANAGE";
            }
            Iterator it = ((ArrayList) listYk1).iterator();
            while (it.hasNext()) {
                AbstractC1859050yMu abstractC1859050yMu = (AbstractC1859050yMu) it.next();
                long jLJIL = abstractC1859050yMu.LJIL();
                if (abstractC1859050yMu instanceof C1859640yNr) {
                    C1859640yNr c1859640yNr2 = (C1859640yNr) abstractC1859050yMu;
                    if (C1859720yNz.LIZ(c1859640yNr2.LLIFFJFJJ()) && (!c1859640yNr2.LLFII() || abstractC1859050yMu.LJJII() == 0)) {
                        jLJIL %= 100000000000L;
                    }
                }
                C1754740vef c1754740vef = C1754740vef.LIZ;
                int iLJIILL = abstractC1859050yMu.LJIILL();
                c1754740vef.getClass();
                abstractC1859050yMu.LJJJJJ(C1754740vef.LIZIZ(iLJIILL, jLJIL));
            }
            ((C20433714qi) C1730050v0q.LIZ()).getClass();
            if (SDKManager.o.getIIMSdkEnvService().isPagination()) {
                aComparatorS87S0000000_36 = C1859730yO0.LIZ;
            } else {
                aComparatorS87S0000000_36 = C1859730yO0.LIZIZ;
            }
            Collections.sort(listYk1, aComparatorS87S0000000_36);
            List<AbstractC1859050yMu> listYk12 = Yk1(this.g);
            map.put("key_all", listYk1);
            map.put("7", Zk1("7", listYk1));
            map.put("2", Zk1("2", listYk1));
            map.put("6", Zk1("6", listYk1));
            map.put("3", Zk1("3", listYk1));
            map.put("4", Zk1("4", listYk1));
            map.put("0", Zk1("0", listYk1));
            map.put(ProfileManager.VERSION, Zk1(ProfileManager.VERSION, listYk1));
            map.put("5", Zk1("5", listYk1));
            map2.put("7", Zk1("7", listYk12));
            map2.put("2", Zk1("2", listYk12));
            map2.put("6", Zk1("6", listYk12));
            map2.put("3", Zk1("3", listYk12));
            map2.put("4", Zk1("4", listYk12));
            map2.put("0", Zk1("0", listYk12));
            map2.put(ProfileManager.VERSION, Zk1(ProfileManager.VERSION, listYk12));
            map2.put("5", Zk1("5", listYk12));
            map.put("key_important", bl1(dl1(map, map2)));
            MutableLiveData mutableLiveData = (MutableLiveData) this.o.getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(map);
            mutableLiveData.postValue(linkedHashMap);
        }
    }

    @Override // X.InterfaceC1865550yXO
    public final void FV(StrangerBox strangerBox) {
        C568800MCl.LIZ();
        IMLog.i("onStrangerBoxUpdate");
        if (this.l) {
            return;
        }
        if (strangerBox == null) {
            this.l = true;
        } else {
            ImTask.callInBackground("FilteredSessionDataModel_onStrangerBoxUpdate", new ACallableS129S0200000_36(strangerBox, this, 6));
        }
    }

    @Override // X.InterfaceC1838070xp4
    public final Conversation getConversation(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        return (Conversation) ((ConcurrentHashMap) this.i.getValue()).get(cid);
    }

    @Override // X.InterfaceC1838070xp4
    public final C964080b5P wz(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        return (C964080b5P) ((ConcurrentHashMap) this.h.getValue()).get(cid);
    }

    public final List<AbstractC1859050yMu> Yk1(List<? extends Conversation> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Conversation conversation : list) {
                IMBaseSession iMBaseSessionLIZJ = C1747030vSE.LIZJ(conversation, "FilteredSessionDataModel", false, false);
                if (iMBaseSessionLIZJ != null) {
                    if (iMBaseSessionLIZJ.LJIIIIZZ() == null) {
                        iMBaseSessionLIZJ.LJJJIL(new HashMap<>());
                    }
                    HashMap<String, String> mapLJIIIIZZ = iMBaseSessionLIZJ.LJIIIIZZ();
                    if (mapLJIIIIZZ != null) {
                        mapLJIIIIZZ.put("enter_method", "chat_manage");
                    }
                    arrayList.add(iMBaseSessionLIZJ);
                }
                ((ConcurrentHashMap) this.i.getValue()).put(conversation.getConversationId(), conversation);
            }
        }
        return arrayList;
    }

    public final synchronized void al1(Function1<? super List<? extends AbstractC1859050yMu>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (SystemClock.uptimeMillis() - r <= this.d * 1000 && C1748690vUu.LIZIZ(q)) {
            ImTask.callInBackground("FilteredSessionDataModel_getImportantSessionCache", new ACallableS423S0100000_36(this, 13)).continueWith(new AContinuationS657S0100000_1(callback, 4), Task.UI_THREAD_EXECUTOR);
        } else {
            callback.invoke(null);
        }
    }

    public static Map cl1(List list) {
        IMLog.i("setStrangerLabel session list call");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Conversation conversation = (Conversation) it.next();
            if (C1731340v2v.LIZLLL(conversation)) {
                arrayList.add(conversation);
            } else if (!conversation.isInStrangerBox()) {
                String str = conversation.getLocalExt().get("aweme:stranger_label");
                if (C1748690vUu.LIZ(str)) {
                    String conversationId = conversation.getConversationId();
                    Intrinsics.checkNotNull(str);
                    linkedHashMap.put(conversationId, str);
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setStrangerLabel conversationList2Query size is ");
        sb.append(list.size());
        IMLog.i(StringBuilderCache.release(sb));
        Map mapLIZJ = IMUserLabelManager.LIZJ(arrayList);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Conversation conversation2 = (Conversation) it2.next();
            IMUser iMUser = (IMUser) ((LinkedHashMap) mapLIZJ).get(conversation2.getConversationId());
            if (iMUser != null) {
                String userLabelInfo = iMUser.getUserLabelInfo();
                if (C1748690vUu.LIZ(userLabelInfo)) {
                    String conversationId2 = conversation2.getConversationId();
                    Intrinsics.checkNotNull(userLabelInfo);
                    linkedHashMap.put(conversationId2, userLabelInfo);
                }
            }
        }
        return linkedHashMap;
    }

    public final List<AbstractC1859050yMu> bl1(Map<String, ? extends List<? extends AbstractC1859050yMu>> map) {
        List<AbstractC1859050yMu> listSortedWith;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = s.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            List list = (List) ((HashMap) map).get(next);
            if (list != null) {
                listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS66S0000000_12(6));
            } else {
                listSortedWith = null;
            }
            if (listSortedWith != null) {
                for (AbstractC1859050yMu abstractC1859050yMu : listSortedWith) {
                    if (arrayList.size() < this.e && !hashSet.contains(abstractC1859050yMu.LJIIZILJ()) && !(abstractC1859050yMu instanceof C1859640yNr)) {
                        arrayList.add(abstractC1859050yMu);
                        hashSet.add(abstractC1859050yMu.LJIIZILJ());
                    }
                }
            }
        }
        synchronized (this) {
            q.clear();
            if (((ConcurrentHashMap) this.i.getValue()).size() > this.c) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    q.add(((AbstractC1859050yMu) it2.next()).LJIIZILJ());
                }
                r = SystemClock.uptimeMillis();
            }
        }
        return arrayList;
    }

    public static Map dl1(Map map, Map map2) {
        HashSet hashSet = new HashSet();
        HashMap map3 = (HashMap) map;
        hashSet.addAll(map3.keySet());
        HashMap map4 = (HashMap) map2;
        hashSet.addAll(map4.keySet());
        HashMap map5 = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            ArrayList arrayList = new ArrayList();
            List list = (List) map3.get(next);
            if (list != null) {
                arrayList.addAll(list);
            }
            List list2 = (List) map4.get(next);
            if (list2 != null) {
                arrayList.addAll(list2);
            }
            if (!arrayList.isEmpty()) {
                map5.put(next, arrayList);
            }
        }
        return map5;
    }

    public final List Zk1(String str, List list) {
        boolean zContains;
        Integer numLJ;
        String string;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            AbstractC1859050yMu abstractC1859050yMu = (AbstractC1859050yMu) obj;
            if (abstractC1859050yMu instanceof C1859640yNr) {
                zContains = ((ConcurrentHashSet) this.p.getValue()).contains(str);
            } else {
                C964080b5P c964080b5P = (C964080b5P) ((ConcurrentHashMap) this.h.getValue()).get(abstractC1859050yMu.LJIIZILJ());
                if (c964080b5P != null && (numLJ = c964080b5P.LJ()) != null && (string = numLJ.toString()) != null) {
                    zContains = string.equals(str);
                }
            }
            if (zContains) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}

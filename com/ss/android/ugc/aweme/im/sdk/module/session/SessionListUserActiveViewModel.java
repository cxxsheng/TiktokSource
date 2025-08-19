package com.ss.android.ugc.aweme.im.sdk.module.session;

import X.C0FF8;
import X.C11A6;
import X.C1724880usV;
import X.C1724890usW;
import X.C1733480v6N;
import X.C1738320vEB;
import X.C1853250yDY;
import X.C1854520yFb;
import X.InterfaceC1854380yFN;
import X.InterfaceC530330KkG;
import Y.ACallableS106S0200000_8;
import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.IMTabPercentTailOptExp;
import com.ss.android.ugc.aweme.im.abtest.ImSessionListActiveHeartbeatOpt;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.IMModifyConLifeExperiment;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveFetchHeartbeatChannel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS147S0110000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class SessionListUserActiveViewModel extends ViewModel implements InterfaceC1854380yFN, InterfaceC530330KkG, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int n = 0;
    public final Lazy a;
    public volatile boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final HashSet<String> h;
    public boolean i;
    public final List<IMSessionInteract> j;
    public final Lazy k;
    public volatile ActiveFetchHeartbeatChannel l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10747m;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onSessionListFragmentResume();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onSessionListFragmentStop();
        }
    }

    public final void Yk1() {
        ((ArrayList) this.j).clear();
        EventBusWrapper.unregister(this);
    }

    public final NextLiveData<Integer> Zk1() {
        return (NextLiveData) this.a.getValue();
    }

    public final Map<String, Pair<Boolean, String>> bl1() {
        return (Map) this.f10747m.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onSessionListFragmentStop() {
        this.c = true;
        bl1().clear();
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.l;
        if (activeFetchHeartbeatChannel != null) {
            activeFetchHeartbeatChannel.LJI(false);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.l;
        if (activeFetchHeartbeatChannel != null) {
            activeFetchHeartbeatChannel.LJI(true);
        }
        this.l = null;
        EventBusWrapper.unregister(this);
        if (this.i) {
            this.i = false;
            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
            UserActiveStatusManager.LJJIIJZLJL(UserActiveFetchScene.SESSION_HEARTBEAT.getValue());
        }
    }

    public SessionListUserActiveViewModel() {
        EventBusWrapper.register(this);
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(601));
        this.g = UserActiveStatusManager.LJIL();
        this.h = new HashSet<>();
        this.j = new ArrayList();
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(274));
        this.f10747m = LazyKt__LazyJVMKt.lazy((SessionListUserActiveViewModel$lastDisplayedUserActiveStatus$2) new Function0<Map<String, Pair<? extends Boolean, ? extends String>>>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel$lastDisplayedUserActiveStatus$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, Pair<? extends Boolean, ? extends String>> invoke() {
                return new LinkedHashMap();
            }
        });
    }

    public final void dl1() {
        int iIntValue = 0;
        if (ThreadUtils.isMainThread()) {
            NextLiveData<Integer> nextLiveDataZk1 = Zk1();
            Integer value = Zk1().getValue();
            if (value != null) {
                iIntValue = value.intValue();
            }
            nextLiveDataZk1.setValue(Integer.valueOf(iIntValue + 1));
            return;
        }
        NextLiveData<Integer> nextLiveDataZk12 = Zk1();
        Integer value2 = Zk1().getValue();
        if (value2 != null) {
            iIntValue = value2.intValue();
        }
        nextLiveDataZk12.postValue(Integer.valueOf(iIntValue + 1));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onSessionListFragmentResume() {
        this.c = false;
        if (!IMModifyConLifeExperiment.LIZ() && (!this.f || this.d)) {
            return;
        }
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.l;
        if (activeFetchHeartbeatChannel != null) {
            activeFetchHeartbeatChannel.LIZLLL();
        }
        if (this.b) {
            return;
        }
        List<IMSessionInteract> list = this.j;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            arrayList.add(((IMSessionInteract) it.next()).LJIJI());
        }
        hl1(this, arrayList, false, null, "onSessionListFragmentResume", 22);
    }

    public final GroupActiveInfo al1(String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        return UserActiveStatusManager.LJIIIZ(UserActiveFetchScene.SESSION_PULL, secUid);
    }

    public final void el1(boolean z) {
        C1854520yFb.LIZIZ(new ALambdaS147S0110000_36(z, this, 16), true);
    }

    @Override // X.InterfaceC1854380yFN
    public final void ML(Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionActiveViewModel onUserActiveStatusFetchError ");
        sb.append(th.getMessage());
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        CrashlyticsWrapper.logException(th);
    }

    @Subscribe
    public final void onFullChatRoomEvent(C1738320vEB event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1854520yFb.LIZIZ(new ALambdaS561S0200000_36(this, event, 102), false);
    }

    @Override // X.InterfaceC1854380yFN
    public final void bF(C1733480v6N fetchedResult) {
        Intrinsics.checkNotNullParameter(fetchedResult, "fetchedResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserActiveStatusFetched,result.len=");
        sb.append(fetchedResult.LIZ.size());
        sb.append(",groupResult.len=");
        sb.append(fetchedResult.LIZIZ.size());
        IMLog.i("SessionActiveViewModel", StringBuilderCache.release(sb));
        int iIntValue = 0;
        if (ThreadUtils.isMainThread()) {
            NextLiveData<Integer> nextLiveDataZk1 = Zk1();
            Integer value = Zk1().getValue();
            if (value != null) {
                iIntValue = value.intValue();
            }
            nextLiveDataZk1.setValue(Integer.valueOf(iIntValue + 1));
            return;
        }
        NextLiveData<Integer> nextLiveDataZk12 = Zk1();
        Integer value2 = Zk1().getValue();
        if (value2 != null) {
            iIntValue = value2.intValue();
        }
        nextLiveDataZk12.postValue(Integer.valueOf(iIntValue + 1));
    }

    public final void gl1(List<? extends IMSessionInteract> sessionList) {
        Intrinsics.checkNotNullParameter(sessionList, "sessionList");
        ((ArrayList) this.j).clear();
        ((ArrayList) this.j).addAll(sessionList);
        List<IMSessionInteract> list = this.j;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            arrayList.add(((IMSessionInteract) it.next()).LJIJI());
        }
        hl1(this, arrayList, false, null, "updateRipsSessionList", 22);
    }

    @Subscribe
    public final void onUserFetchedEvent(C1853250yDY event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionActiveViewModel onUserFetchedEvent: ");
        sb.append(event.LIZ);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        if (this.h.contains(event.LIZ)) {
            List<IMSessionInteract> list = this.j;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                arrayList.add(((IMSessionInteract) it.next()).LJIJI());
            }
            hl1(this, arrayList, false, null, "onUserFetchedEvent", 22);
        }
    }

    public final void fl1(boolean z, UserActiveFetchScene fetchScene) {
        Intrinsics.checkNotNullParameter(fetchScene, "fetchScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserActiveStatusChange: isUpdating=");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.c);
        IMLog.i("SessionActiveViewModel", StringBuilderCache.release(sb));
        if (!this.b) {
            if (this.e) {
                if (this.c) {
                    return;
                }
            } else if (this.c || this.d) {
                return;
            }
            List<IMSessionInteract> list = this.j;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                arrayList.add(((IMSessionInteract) it.next()).LJIJI());
            }
            hl1(this, arrayList, z, fetchScene, "onUserActiveStatusChange", 16);
        }
    }

    public final Long cl1(long j, String sessionId) {
        IMUser iMUserLJIILJJIL;
        String secUid;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (IMTabPercentTailOptExp.LIZ()) {
            String str = (String) ((ConcurrentHashMap) this.k.getValue()).get(sessionId);
            if (str == null) {
                if (j <= 0) {
                    return null;
                }
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = String.valueOf(j);
                c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJI(sessionId);
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "SessionListUserActiveVM-getUserActiveBySessionId";
                iMUserLJIILJJIL = IMUserRepository.LJJIFFI(userRequestParam);
                if (iMUserLJIILJJIL == null) {
                    return null;
                }
                secUid = iMUserLJIILJJIL.getSecUid();
            } else {
                C0FF8 c0ff82 = new C0FF8();
                c0ff82.LIZ.LIZIZ = str;
                c0ff82.LIZIZ(UserRequestParam.Scene.CACHE);
                UserRequestParam userRequestParam2 = c0ff82.LIZ;
                userRequestParam2.LJ = "UserActiveStatusManager-getCacheOfUserActive";
                iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam2, null);
                if (iMUserLJIILJJIL == null) {
                    return null;
                }
                secUid = iMUserLJIILJJIL.getSecUid();
            }
            if (secUid == null) {
                return null;
            }
            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
            return UserActiveStatusManager.LJIIJJI(iMUserLJIILJJIL);
        }
        String secUid2 = (String) ((ConcurrentHashMap) this.k.getValue()).get(sessionId);
        if (secUid2 == null) {
            if (j <= 0) {
                return null;
            }
            C0FF8 c0ff83 = new C0FF8();
            c0ff83.LIZ.LIZ = String.valueOf(j);
            c0ff83.LIZ.LIZIZ = ConversationExtKt.LJIJI(sessionId);
            c0ff83.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam3 = c0ff83.LIZ;
            userRequestParam3.LJ = "SessionListUserActiveVM-getUserActiveBySessionId";
            IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam3);
            if (iMUserLJJIFFI == null || (secUid2 = iMUserLJJIFFI.getSecUid()) == null) {
                return null;
            }
        }
        UserActiveStatusManager userActiveStatusManager2 = UserActiveStatusManager.LIZ;
        return UserActiveStatusManager.LJIIJ(secUid2);
    }

    @Override // X.InterfaceC530330KkG
    public final void eH0(UserActiveFetchScene scene, Set<String> updateKeyList) {
        String strLJI;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(updateKeyList, "updateKeyList");
        if (scene == UserActiveFetchScene.LOCAL_CONFIG_CHANGE && (!((ArrayList) this.j).isEmpty())) {
            IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(UserActiveFetchScene.SESSION_HEARTBEAT.getValue());
            sb.append(" 感知到在线开关变更");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            dl1();
            return;
        }
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            Conversation conversationLJIJI = ((IMSessionInteract) it.next()).LJIJI();
            if (conversationLJIJI.isGroupChat()) {
                UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                UserActiveFetchScene fetchScene = UserActiveFetchScene.SESSION_HEARTBEAT;
                String conversationId = conversationLJIJI.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                Intrinsics.checkNotNullParameter(fetchScene, "fetchScene");
                strLJI = C1724880usV.LIZ(fetchScene, conversationId);
            } else {
                strLJI = C11A6.LJI(conversationLJIJI);
            }
            if (StringExtKt.isNotNullOrEmpty(strLJI) && CollectionsKt___CollectionsKt.contains(updateKeyList, strLJI)) {
                IMModuleTag iMModuleTag2 = IMModuleTag.ACTIVE_STATUS;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(UserActiveFetchScene.SESSION_HEARTBEAT.getValue());
                sb2.append(" 感知到底层数据变更: ");
                sb2.append(scene.getValue());
                sb2.append(", ");
                sb2.append(updateKeyList);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                dl1();
                return;
            }
        }
    }

    public static void hl1(final SessionListUserActiveViewModel sessionListUserActiveViewModel, List list, boolean z, UserActiveFetchScene userActiveFetchScene, final String from, int i) {
        final UserActiveFetchScene fetchScene = userActiveFetchScene;
        final boolean z2 = z;
        int iIntValue = 0;
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            fetchScene = UserActiveFetchScene.SESSION_PULL;
        }
        final boolean z3 = false;
        sessionListUserActiveViewModel.getClass();
        Intrinsics.checkNotNullParameter(fetchScene, "fetchScene");
        Intrinsics.checkNotNullParameter(from, "from");
        if (!UserActiveStatusManager.LJIL()) {
            CrashlyticsWrapper.log("SessionActiveViewModel updateSessionList fetch disabled");
            if (sessionListUserActiveViewModel.g) {
                NextLiveData<Integer> nextLiveDataZk1 = sessionListUserActiveViewModel.Zk1();
                Integer value = sessionListUserActiveViewModel.Zk1().getValue();
                if (value != null) {
                    iIntValue = value.intValue();
                }
                nextLiveDataZk1.setValue(Integer.valueOf(iIntValue + 1));
                return;
            }
            return;
        }
        sessionListUserActiveViewModel.g = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSessionListActive: ");
        sb.append(Integer.valueOf(((ArrayList) list).size()));
        sb.append(' ');
        sb.append(z2);
        sb.append(' ');
        sb.append(fetchScene.getValue());
        sb.append(' ');
        sb.append(from);
        sb.append(' ');
        sb.append(false);
        StringBuilderCache.release(sb);
        if (list.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SessionActiveViewModel updateSessionList sessions empty: ");
            sb2.append(Integer.valueOf(((ArrayList) list).size()));
            CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
            return;
        }
        if (sessionListUserActiveViewModel.b || (!sessionListUserActiveViewModel.e ? sessionListUserActiveViewModel.c || sessionListUserActiveViewModel.d : sessionListUserActiveViewModel.c)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("SessionActiveViewModel updateSessionList stop update: ");
            sb3.append(sessionListUserActiveViewModel.b);
            sb3.append(", ");
            sb3.append(sessionListUserActiveViewModel.c);
            sb3.append(", ");
            sb3.append(sessionListUserActiveViewModel.d);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb3));
            return;
        }
        sessionListUserActiveViewModel.b = true;
        ImTask.callInBackground("SessionListUserActiveViewModel_updateSessionListActive", new ACallableS106S0200000_8(sessionListUserActiveViewModel, list, 5)).continueWith(new Continuation() { // from class: X.0yFR
            @Override // bolts.Continuation
            public final Object then(final Task task) {
                String value2;
                UserActiveFetchScene userActiveFetchScene2;
                this.a.b = false;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("SessionActiveViewModel updateSessionList from:");
                sb4.append(from);
                sb4.append(" taskResult: ");
                sb4.append(((Set) task.getResult()).size());
                sb4.append(", ");
                ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.a.l;
                if (activeFetchHeartbeatChannel != null && (userActiveFetchScene2 = activeFetchHeartbeatChannel.LIZ) != null) {
                    value2 = userActiveFetchScene2.getValue();
                } else {
                    value2 = null;
                }
                sb4.append(value2);
                CrashlyticsWrapper.log(StringBuilderCache.release(sb4));
                Collection collection = (Collection) task.getResult();
                if (collection != null && !collection.isEmpty()) {
                    if (!z3 && fetchScene == UserActiveFetchScene.SESSION_PULL && !this.a.f) {
                        IMLog2.LJIIJ(IMModuleTag.ACTIVE_STATUS, "not start because fragment not visible", null);
                    } else {
                        IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("请求heartBeat, fetchScene=");
                        sb5.append(fetchScene.getValue());
                        sb5.append(", isVisible=");
                        sb5.append(this.a.f);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb5), null);
                        final boolean z4 = z3;
                        final UserActiveFetchScene userActiveFetchScene3 = fetchScene;
                        final SessionListUserActiveViewModel sessionListUserActiveViewModel2 = this.a;
                        final boolean z5 = z2;
                        C482901nc.LIZIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel$updateSessionListActive$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                if (z4) {
                                    UserActiveStatusManager.LJII(userActiveFetchScene3, task.getResult(), sessionListUserActiveViewModel2, false);
                                } else {
                                    UserActiveFetchScene userActiveFetchScene4 = userActiveFetchScene3;
                                    if (userActiveFetchScene4 == UserActiveFetchScene.SESSION_PULL) {
                                        if (sessionListUserActiveViewModel2.l != null && !z5) {
                                            ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel2 = sessionListUserActiveViewModel2.l;
                                            if (activeFetchHeartbeatChannel2 != null) {
                                                Set<C1724890usW> result = task.getResult();
                                                Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                                                Set<C1724890usW> list2 = result;
                                                Intrinsics.checkNotNullParameter(list2, "list");
                                                String strLIZJ = activeFetchHeartbeatChannel2.LIZJ();
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append("startWithLimit updateUserList: ");
                                                sb6.append(list2.size());
                                                sb6.append(" forceFetchNow=");
                                                sb6.append(false);
                                                IMLog.i(strLIZJ, StringBuilderCache.release(sb6));
                                                if (list2.size() == activeFetchHeartbeatChannel2.LJFF.size()) {
                                                    activeFetchHeartbeatChannel2.LJFF.clear();
                                                    activeFetchHeartbeatChannel2.LJFF.addAll(list2);
                                                    if (!((Boolean) ImSessionListActiveHeartbeatOpt.LIZ.getValue()).booleanValue()) {
                                                        activeFetchHeartbeatChannel2.LJFF("start2", false);
                                                    } else if (QmiHandler.hasMessages2(activeFetchHeartbeatChannel2.LIZIZ(), 101)) {
                                                        IMLog.i(activeFetchHeartbeatChannel2.LIZJ(), " startInner hasMessages=true");
                                                    } else {
                                                        Message messageObtain = Message.obtain(activeFetchHeartbeatChannel2.LIZIZ(), 101);
                                                        long jLIZ = activeFetchHeartbeatChannel2.LIZ();
                                                        long jCurrentTimeMillis = (activeFetchHeartbeatChannel2.LJ + jLIZ) - System.currentTimeMillis();
                                                        if (jCurrentTimeMillis < 0) {
                                                            jLIZ = 0;
                                                        } else if (jCurrentTimeMillis <= jLIZ) {
                                                            jLIZ = jCurrentTimeMillis;
                                                        }
                                                        String strLIZJ2 = activeFetchHeartbeatChannel2.LIZJ();
                                                        StringBuilder sb7 = StringBuilderCache.get();
                                                        sb7.append(" startInner sendMessageDelayed fetchDuration=");
                                                        sb7.append(jLIZ);
                                                        IMLog.LIZIZ(strLIZJ2, StringBuilderCache.release(sb7));
                                                        activeFetchHeartbeatChannel2.LIZIZ().sendMessageDelayed(messageObtain, jLIZ);
                                                    }
                                                } else {
                                                    activeFetchHeartbeatChannel2.LJFF.clear();
                                                    activeFetchHeartbeatChannel2.LJFF.addAll(list2);
                                                    activeFetchHeartbeatChannel2.LJFF("start3", true);
                                                }
                                                Map<Integer, WeakReference<ActiveFetchHeartbeatChannel>> map = ActiveFetchHeartbeatChannel.LJII;
                                                if (!map.containsKey(Integer.valueOf(activeFetchHeartbeatChannel2.hashCode()))) {
                                                    map.put(Integer.valueOf(activeFetchHeartbeatChannel2.hashCode()), new WeakReference<>(activeFetchHeartbeatChannel2));
                                                }
                                            }
                                        } else {
                                            sessionListUserActiveViewModel2.l = UserActiveStatusManager.LJFF(UserActiveFetchScene.SESSION_PULL, task.getResult(), sessionListUserActiveViewModel2, false, false);
                                        }
                                    } else {
                                        UserActiveStatusManager.LJFF(userActiveFetchScene4, task.getResult(), sessionListUserActiveViewModel2, false, false);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                } else if (task.getError() != null) {
                    CrashlyticsWrapper.logException(task.getError());
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}

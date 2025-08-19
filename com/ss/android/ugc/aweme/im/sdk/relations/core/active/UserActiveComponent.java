package com.ss.android.ugc.aweme.im.sdk.relations.core.active;

import X.C09B3;
import X.C0FF8;
import X.C1724860usT;
import X.C1724880usV;
import X.C1724890usW;
import X.C1733480v6N;
import X.C1838840xqJ;
import X.InterfaceC1854380yFN;
import X.InterfaceC530330KkG;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.friends.model.RecommendSayHelloFriend;
import com.ss.android.ugc.aweme.im.abtest.ActiveStatusV2Experiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.UserActiveStatusSceneSwitchSettings;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveComponent;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class UserActiveComponent implements InterfaceC530330KkG, IUserActiveViewModel, InterfaceC1854380yFN, ByteXGenericLifecycleObserver {
    public final UserActiveFetchScene a;
    public final String b;
    public final Lazy c;
    public int d;
    public LifecycleOwner e;
    public Integer f;
    public Integer g;
    public final ConcurrentHashSet h;
    public final ConcurrentHashSet i;
    public boolean j;
    public ActiveFetchHeartbeatChannel k;

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void onFollowSuccess(FollowStatus followStatus) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onSessionListFragmentStart();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onSessionListFragmentStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final int getColorMode() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final Integer oc0() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void onDialogDismiss() {
        Dz0();
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final Integer rJ() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final C09B3<Integer> xu() {
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void Dz0() {
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0v6M
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onDestroy();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void Fi1() {
        this.g = Integer.valueOf(R.drawable.im_bg_contact_select_user_active);
    }

    public final C09B3<Integer> LIZLLL() {
        return (C09B3) this.c.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onSessionListFragmentStart() {
        this.j = false;
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.k;
        if (activeFetchHeartbeatChannel != null) {
            activeFetchHeartbeatChannel.LIZLLL();
        }
        LJFF(null);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onSessionListFragmentStop() {
        this.j = true;
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.k;
        if (activeFetchHeartbeatChannel != null) {
            activeFetchHeartbeatChannel.LJI(false);
        }
    }

    public final boolean LJ() {
        if (UserActiveStatusManager.LJIJJ() && LIZJ(this.a)) {
            return true;
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("业务场景关闭, scene: ");
        sb.append(this.a.getValue());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.k;
        if (activeFetchHeartbeatChannel != null) {
            activeFetchHeartbeatChannel.LJI(true);
        }
        this.k = null;
        LifecycleOwner lifecycleOwner = this.e;
        if (lifecycleOwner != null) {
            LIZLLL().removeObservers(lifecycleOwner);
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
        this.e = null;
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        UserActiveStatusManager.LJJIIJZLJL(this.b);
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void QE(int i) {
        this.d = i;
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void ei1(int i) {
        this.f = Integer.valueOf(i);
    }

    public final boolean LIZJ(UserActiveFetchScene userActiveFetchScene) {
        if ((!UserActiveStatusSceneSwitchSettings.LIZ(userActiveFetchScene) || !ActiveStatusV2Experiment.LIZ(userActiveFetchScene)) && userActiveFetchScene != UserActiveFetchScene.SOCIAL_HEARTBEAT) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1854380yFN
    public final void ML(Throwable th) {
        IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserActiveStatusFetchError: ");
        sb.append(th.getMessage());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void LLILZIL(final boolean z) {
        if (!LJ()) {
            ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.k;
            int iIntValue = 0;
            if (activeFetchHeartbeatChannel != null) {
                activeFetchHeartbeatChannel.LJI(false);
            }
            if (!this.h.isEmpty()) {
                C09B3<Integer> c09b3LIZLLL = LIZLLL();
                Integer value = LIZLLL().getValue();
                if (value != null) {
                    iIntValue = value.intValue();
                }
                c09b3LIZLLL.setValue(Integer.valueOf(iIntValue + 1));
                return;
            }
            return;
        }
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0v6L
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UserActiveComponent userActiveComponent = this.a;
                if (z) {
                    userActiveComponent.onSessionListFragmentStart();
                } else {
                    userActiveComponent.onSessionListFragmentStop();
                }
            }
        });
    }

    @Override // X.InterfaceC1854380yFN
    public final void bF(C1733480v6N fetchedResult) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(fetchedResult, "fetchedResult");
        IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserActiveStatusFetched:");
        sb.append(this.a.getValue());
        sb.append(", ");
        sb.append(fetchedResult.LIZ.size());
        sb.append(" ,");
        sb.append(fetchedResult.LIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C09B3<Integer> c09b3LIZLLL = LIZLLL();
        Integer value = LIZLLL().getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        c09b3LIZLLL.setValue(Integer.valueOf(iIntValue + 1));
    }

    public final void LJFF(final Function1<? super List<Boolean>, Unit> function1) {
        if (!LJ()) {
            ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.k;
            if (activeFetchHeartbeatChannel != null) {
                activeFetchHeartbeatChannel.LJI(false);
            }
            IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateList fetch disabled, ");
            sb.append(UserActiveStatusManager.LJIJJ());
            sb.append(", ");
            sb.append(this.a.getValue());
            sb.append(", ");
            sb.append(this.h.size());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        if (this.h.isEmpty()) {
            IMModuleTag iMModuleTag2 = IMModuleTag.ACTIVE_STATUS;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateList sessions empty: ");
            sb2.append(this.h.size());
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            return;
        }
        if (this.j) {
            IMModuleTag iMModuleTag3 = IMModuleTag.ACTIVE_STATUS;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("updateList store update: ");
            sb3.append(false);
            sb3.append(", ");
            sb3.append(this.j);
            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
            return;
        }
        IMModuleTag iMModuleTag4 = IMModuleTag.ACTIVE_STATUS;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("updateList start: ");
        sb4.append(this.h.size());
        sb4.append(", scene: ");
        sb4.append(this.a.getValue());
        IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
        if (this.k == null) {
            this.k = UserActiveStatusManager.LJFF(this.a, this.h, new InterfaceC1854380yFN() { // from class: X.0v6K
                @Override // X.InterfaceC1854380yFN
                public final void ML(Throwable th) {
                    this.a.ML(th);
                    Function1<List<Boolean>, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(new ArrayList());
                    }
                }

                @Override // X.InterfaceC1854380yFN
                public final void bF(C1733480v6N fetchedResult) {
                    ArrayList arrayList;
                    Intrinsics.checkNotNullParameter(fetchedResult, "fetchedResult");
                    this.a.bF(fetchedResult);
                    Function1<List<Boolean>, Unit> function12 = function1;
                    if (function12 != null) {
                        ConcurrentHashSet concurrentHashSet = this.a.h;
                        if (concurrentHashSet.isEmpty()) {
                            arrayList = new ArrayList();
                        } else {
                            arrayList = new ArrayList();
                            Iterator it = concurrentHashSet.iterator();
                            while (it.hasNext()) {
                                C1724890usW c1724890usW = (C1724890usW) it.next();
                                boolean online = false;
                                if (c1724890usW.LIZ == IMEnum.ConversationType.GROUP_CHAT) {
                                    String str = c1724890usW.LIZIZ;
                                    if (C1838840xqJ.LIZIZ.LIZJ().LIZIZ(str)) {
                                        arrayList.add(Boolean.FALSE);
                                    } else {
                                        GroupActiveInfo groupActiveInfo = fetchedResult.LIZIZ.get(str);
                                        if (groupActiveInfo != null) {
                                            online = groupActiveInfo.getOnline();
                                        }
                                        arrayList.add(Boolean.valueOf(online));
                                    }
                                } else {
                                    Long l = fetchedResult.LIZ.get(c1724890usW.LIZIZ);
                                    if (l == null && (l = fetchedResult.LIZJ.get(c1724890usW.LIZIZ)) == null) {
                                        arrayList.add(Boolean.FALSE);
                                    } else {
                                        l.longValue();
                                        if (l.longValue() >= 0) {
                                            arrayList.add(UserActiveStatusManager.LJJIFFI(l.longValue()).getFirst());
                                        } else {
                                            arrayList.add(Boolean.FALSE);
                                        }
                                    }
                                }
                            }
                        }
                        function12.invoke(arrayList);
                    }
                }
            }, false, false);
            return;
        }
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel2 = this.k;
        if (activeFetchHeartbeatChannel2 == null) {
            return;
        }
        activeFetchHeartbeatChannel2.LJ(this.h, true);
    }

    public static void LIZ(Set set, Object obj) {
        if (obj != null) {
            set.add(obj);
        }
    }

    public UserActiveComponent(UserActiveFetchScene userActiveFetchScene, String key) {
        Intrinsics.checkNotNullParameter(userActiveFetchScene, "userActiveFetchScene");
        Intrinsics.checkNotNullParameter(key, "key");
        this.a = userActiveFetchScene;
        this.b = key;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(676));
        this.d = 2;
        this.h = new ConcurrentHashSet();
        this.i = new ConcurrentHashSet();
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final HashSet<String> RG0(List<?> list, UserActiveFetchScene userActiveFetchScene) {
        User user;
        String secUid;
        HashSet<String> hashSet = new HashSet<>();
        if (list != null) {
            for (Object obj : list) {
                if ((obj instanceof User) && (user = (User) obj) != null && (secUid = user.getSecUid()) != null && SE(secUid, 0, userActiveFetchScene).getFirst().booleanValue()) {
                    hashSet.add(secUid);
                }
            }
        }
        return hashSet;
    }

    @Override // X.InterfaceC530330KkG
    public final void eH0(UserActiveFetchScene scene, Set<String> updateKeyList) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(updateKeyList, "updateKeyList");
        int iIntValue = 0;
        if (scene == UserActiveFetchScene.LOCAL_CONFIG_CHANGE) {
            IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("config change: ");
            sb.append(this.a.getValue());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            C09B3<Integer> c09b3LIZLLL = LIZLLL();
            Integer value = LIZLLL().getValue();
            if (value != null) {
                iIntValue = value.intValue();
            }
            c09b3LIZLLL.postValue(Integer.valueOf(iIntValue + 1));
            return;
        }
        Iterator<T> it = updateKeyList.iterator();
        while (it.hasNext()) {
            if (this.i.contains(it.next())) {
                IMModuleTag iMModuleTag2 = IMModuleTag.ACTIVE_STATUS;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateUserList fetch: ");
                sb2.append(this.a.getValue());
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                C09B3<Integer> c09b3LIZLLL2 = LIZLLL();
                Integer value2 = LIZLLL().getValue();
                if (value2 != null) {
                    iIntValue = value2.intValue();
                }
                c09b3LIZLLL2.postValue(Integer.valueOf(iIntValue + 1));
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void l80(List<?> list, UserActiveFetchScene userActiveFetchScene, int i) {
        r81(list, userActiveFetchScene, i, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final Pair<Boolean, String> SE(String id, int i, UserActiveFetchScene userActiveFetchScene) {
        boolean online;
        Intrinsics.checkNotNullParameter(id, "id");
        String toastContent = null;
        if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            if (!LJ()) {
                IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getActiveStatusByIdSafely disabled: ");
                sb.append(UserActiveStatusManager.LJIJJ());
                sb.append(", ");
                sb.append(LIZJ(this.a));
                sb.append(", ");
                sb.append(this.a.getValue());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return new Pair<>(Boolean.FALSE, null);
            }
            if (i == 1) {
                UserActiveFetchScene userActiveFetchScene2 = this.a;
                if (C1838840xqJ.LIZIZ.LIZJ().LIZIZ(id)) {
                    return new Pair<>(Boolean.FALSE, null);
                }
                UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(userActiveFetchScene2, id);
                if (groupActiveInfoLJIIIZ != null) {
                    online = groupActiveInfoLJIIIZ.getOnline();
                } else {
                    online = false;
                }
                Boolean boolValueOf = Boolean.valueOf(online);
                if (groupActiveInfoLJIIIZ != null) {
                    toastContent = groupActiveInfoLJIIIZ.getToastContent();
                }
                return new Pair<>(boolValueOf, toastContent);
            }
            UserActiveStatusManager userActiveStatusManager2 = UserActiveStatusManager.LIZ;
            Long lLJIIJ = UserActiveStatusManager.LJIIJ(id);
            if (lLJIIJ == null) {
                lLJIIJ = 0L;
            }
            return UserActiveStatusManager.LJJIFFI(lLJIIJ.longValue());
        }
        IMLog2.LJIIJ(IMModuleTag.ACTIVE_STATUS, "getActiveStatusById: invoke on sub thread", null);
        return new Pair<>(Boolean.FALSE, null);
    }

    public final void LIZIZ(Set<C1724890usW> set, String str, String str2, User user) {
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "UserActiveComponent";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS507S0200000_34(user, (User) set, (Set<C1724890usW>) 120));
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void r81(List<?> list, UserActiveFetchScene userActiveFetchScene, int i, Function1<? super List<Boolean>, Unit> function1) {
        String value;
        String uid;
        String secUid;
        String secUid2;
        String value2;
        int iIntValue;
        if (!LJ()) {
            if (!this.h.isEmpty()) {
                C09B3<Integer> c09b3LIZLLL = LIZLLL();
                Integer value3 = LIZLLL().getValue();
                if (value3 != null) {
                    iIntValue = value3.intValue();
                } else {
                    iIntValue = 0;
                }
                c09b3LIZLLL.setValue(Integer.valueOf(iIntValue + 1));
            }
            IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateUserList fetch disabled: ");
            sb.append(UserActiveStatusManager.LJIJJ());
            sb.append(", ");
            sb.append(LIZJ(this.a));
            sb.append(", ");
            sb.append(this.a.getValue());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        UserActiveFetchScene userActiveFetchScene2 = this.a;
        if (list == null) {
            IMModuleTag iMModuleTag2 = IMModuleTag.ACTIVE_STATUS;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateUserList fetch list is null: ");
            if (userActiveFetchScene2 != null) {
                value2 = userActiveFetchScene2.getValue();
            } else {
                value2 = null;
            }
            sb2.append(value2);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            return;
        }
        if (i == 0) {
            this.h.clear();
            this.i.clear();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : list) {
            if (obj instanceof Aweme) {
                Aweme aweme = (Aweme) obj;
                if (aweme.getAuthor() != null) {
                    User author = aweme.getAuthor();
                    if (author != null) {
                        uid = author.getUid();
                    } else {
                        uid = null;
                    }
                    User author2 = aweme.getAuthor();
                    if (author2 != null) {
                        secUid = author2.getSecUid();
                    } else {
                        secUid = null;
                    }
                    LIZIZ(linkedHashSet, uid, secUid, null);
                    User author3 = aweme.getAuthor();
                    if (author3 != null) {
                        secUid2 = author3.getSecUid();
                    } else {
                        secUid2 = null;
                    }
                    LIZ(linkedHashSet2, secUid2);
                }
            } else if (obj instanceof String) {
                LIZIZ(linkedHashSet, null, (String) obj, null);
                LIZ(linkedHashSet2, obj);
            } else if (obj instanceof IMUser) {
                IMUser iMUser = (IMUser) obj;
                LIZIZ(linkedHashSet, iMUser.getUid(), iMUser.getSecUid(), null);
                LIZ(linkedHashSet2, iMUser.getSecUid());
            } else if (obj instanceof User) {
                if (obj instanceof RecommendSayHelloFriend) {
                    User user = (User) obj;
                    LIZIZ(linkedHashSet, user.getUid(), user.getSecUid(), null);
                } else {
                    User user2 = (User) obj;
                    LIZIZ(linkedHashSet, user2.getUid(), user2.getSecUid(), user2);
                }
                LIZ(linkedHashSet2, ((User) obj).getSecUid());
            } else {
                if (obj instanceof IMConversation) {
                    IMConversation iMConversation = (IMConversation) obj;
                    if (iMConversation.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                        String conversationId = iMConversation.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                        linkedHashSet.add(C1724860usT.LIZ(conversationId));
                        UserActiveFetchScene userActiveFetchScene3 = this.a;
                        String conversationId2 = iMConversation.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                        LIZ(linkedHashSet2, C1724880usV.LIZ(userActiveFetchScene3, conversationId2));
                    }
                }
                if (obj instanceof Conversation) {
                    Conversation conversation = (Conversation) obj;
                    if (conversation.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                        String conversationId3 = conversation.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId3, "getConversationId(...)");
                        linkedHashSet.add(C1724860usT.LIZ(conversationId3));
                        UserActiveFetchScene userActiveFetchScene4 = this.a;
                        String conversationId4 = conversation.getConversationId();
                        Intrinsics.checkNotNullExpressionValue(conversationId4, "getConversationId(...)");
                        LIZ(linkedHashSet2, C1724880usV.LIZ(userActiveFetchScene4, conversationId4));
                    }
                }
            }
        }
        this.i.addAll(linkedHashSet2);
        if (linkedHashSet.isEmpty()) {
            IMModuleTag iMModuleTag3 = IMModuleTag.ACTIVE_STATUS;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("updateUserList fetch valid list is empty: ");
            if (userActiveFetchScene2 != null) {
                value = userActiveFetchScene2.getValue();
            } else {
                value = null;
            }
            sb3.append(value);
            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
            return;
        }
        this.h.addAll(linkedHashSet);
        LJFF(function1);
    }
}

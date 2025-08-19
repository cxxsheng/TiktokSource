package com.ss.android.ugc.aweme.im.sdk.relations.core.active;

import X.C09B3;
import X.C0FF8;
import X.C1724890usW;
import X.C1733480v6N;
import X.C1838840xqJ;
import X.C1853250yDY;
import X.InterfaceC1854380yFN;
import X.RunnableC1733420v6H;
import Y.ACallableS127S0200000_34;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.framwork.core.utils.ListUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.ActiveStatusV2Experiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbMemoryCacheOpt;
import com.ss.android.ugc.aweme.im.sdk.abtest.UserActiveStatusSceneSwitchSettings;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveFetchHeartbeatChannel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.CommonListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS62S1300000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class CommonListUserActiveViewModel extends ViewModel implements InterfaceC1854380yFN, IUserActiveViewModel, ByteXGenericLifecycleObserver {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f10808m = 0;
    public final Lazy a;
    public volatile boolean b;
    public boolean c;
    public final HashSet<String> d;
    public RunnableC1733420v6H e;
    public List<?> f;
    public LifecycleOwner g;
    public ActiveFetchHeartbeatChannel h;
    public UserActiveFetchScene i;
    public int j;
    public Integer k;
    public Integer l;

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void Dz0() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onSessionListFragmentStart();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onSessionListFragmentStop();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final int getColorMode() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final Integer oc0() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final Integer rJ() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final C09B3<Integer> xu() {
        return al1();
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void Fi1() {
        this.l = Integer.valueOf(R.drawable.im_bg_contact_select_user_active);
    }

    public final C09B3<Integer> al1() {
        return (C09B3) this.a.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onSessionListFragmentStop() {
        this.c = true;
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.h;
        if (activeFetchHeartbeatChannel != null) {
            activeFetchHeartbeatChannel.LJI(false);
        }
    }

    public CommonListUserActiveViewModel() {
        EventBusWrapper.register(this);
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(675));
        this.d = new HashSet<>();
        this.j = 2;
    }

    public final boolean bl1() {
        return Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread());
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void onDialogDismiss() {
        Lifecycle lifecycle;
        if (bl1()) {
            LifecycleOwner lifecycleOwner = this.g;
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
            this.g = null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onSessionListFragmentStart() {
        this.c = false;
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.h;
        if (activeFetchHeartbeatChannel != null) {
            activeFetchHeartbeatChannel.LIZLLL();
        }
        if (this.b) {
            return;
        }
        dl1(this.f, null);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Lifecycle lifecycle;
        super.onCleared();
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.h;
        if (activeFetchHeartbeatChannel != null) {
            activeFetchHeartbeatChannel.LJI(true);
        }
        this.h = null;
        EventBusWrapper.unregister(this);
        LifecycleOwner lifecycleOwner = this.g;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.g = null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void QE(int i) {
        this.j = i;
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void ei1(int i) {
        this.k = Integer.valueOf(i);
    }

    @Override // X.InterfaceC1854380yFN
    public final void ML(Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserActiveViewModel onUserActiveStatusFetchError ");
        sb.append(th.getMessage());
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        CrashlyticsWrapper.logException(th);
    }

    public final boolean Zk1(UserActiveFetchScene userActiveFetchScene) {
        if ((!UserActiveStatusSceneSwitchSettings.LIZ(userActiveFetchScene) || !ActiveStatusV2Experiment.LIZ(userActiveFetchScene)) && this.i != UserActiveFetchScene.SOCIAL_HEARTBEAT) {
            return false;
        }
        return true;
    }

    @Subscribe
    public final void onUserFetchedEvent(C1853250yDY event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserActiveViewModel onUserFetchedEvent: ");
        sb.append(event.LIZ);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        if (this.d.contains(event.LIZ)) {
            dl1(this.f, null);
        }
        RunnableC1733420v6H runnableC1733420v6H = this.e;
        if (runnableC1733420v6H != null) {
            runnableC1733420v6H.run();
        }
        this.e = null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void LLILZIL(final boolean z) {
        if (UserActiveStatusManager.LJIJJ() && Zk1(this.i)) {
            if (bl1()) {
                if (z) {
                    onSessionListFragmentStart();
                    return;
                } else {
                    onSessionListFragmentStop();
                    return;
                }
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CommonListUserActiveViewModel_onVisibleChange");
            transmitHandler.post(new Runnable() { // from class: X.0v6I
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CommonListUserActiveViewModel commonListUserActiveViewModel = this.a;
                    if (z) {
                        commonListUserActiveViewModel.onSessionListFragmentStart();
                    } else {
                        commonListUserActiveViewModel.onSessionListFragmentStop();
                    }
                }
            });
            return;
        }
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.h;
        int iIntValue = 0;
        if (activeFetchHeartbeatChannel != null) {
            activeFetchHeartbeatChannel.LJI(false);
        }
        if (!ListUtils.isEmpty(this.f)) {
            C09B3<Integer> c09b3Al1 = al1();
            Integer value = al1().getValue();
            if (value != null) {
                iIntValue = value.intValue();
            }
            c09b3Al1.setValue(Integer.valueOf(iIntValue + 1));
        }
    }

    @Override // X.InterfaceC1854380yFN
    public final void bF(C1733480v6N fetchedResult) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(fetchedResult, "fetchedResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserActiveStatusFetched: ");
        sb.append(fetchedResult.LIZ.size());
        sb.append(" ,");
        sb.append(fetchedResult.LIZ);
        IMLog.i("UserActiveViewModel", StringBuilderCache.release(sb));
        C09B3<Integer> c09b3Al1 = al1();
        Integer value = al1().getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        c09b3Al1.setValue(Integer.valueOf(iIntValue + 1));
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void onFollowSuccess(FollowStatus followStatus) {
        if (followStatus != null && bl1()) {
            String userId = followStatus.getUserId();
            String secUserId = followStatus.getSecUserId();
            if (secUserId != null && secUserId.length() != 0) {
                cl1(secUserId, followStatus);
                return;
            }
            if (userId == null || userId.length() == 0) {
                return;
            }
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = userId;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "CommonListUserActiveViewModel-onFollowSuccess";
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS507S0200000_34(this, followStatus, 119));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final HashSet<String> RG0(List<?> list, UserActiveFetchScene userActiveFetchScene) {
        HashSet<String> hashSet = new HashSet<>();
        if (list != null) {
            for (Object obj : list) {
                if (obj instanceof User) {
                    User user = (User) obj;
                    if (user.getSecUid() != null) {
                        String secUid = user.getSecUid();
                        Intrinsics.checkNotNull(secUid);
                        if (SE(secUid, 0, userActiveFetchScene).getFirst().booleanValue()) {
                            String secUid2 = user.getSecUid();
                            Intrinsics.checkNotNull(secUid2);
                            hashSet.add(secUid2);
                        }
                    }
                }
            }
        }
        return hashSet;
    }

    public final void cl1(String str, FollowStatus followStatus) {
        if (str == null) {
            return;
        }
        int iIntValue = 0;
        if (followStatus.getFollowStatus() != 2) {
            UserActiveStatusManager.LIZJ(str);
            C09B3<Integer> c09b3Al1 = al1();
            Integer value = al1().getValue();
            if (value != null) {
                iIntValue = value.intValue();
            }
            c09b3Al1.setValue(Integer.valueOf(iIntValue + 1));
            return;
        }
        List<?> list = this.f;
        if (list == null) {
            return;
        }
        String secUid = null;
        for (Object obj : list) {
            if (obj instanceof Aweme) {
                User author = ((Aweme) obj).getAuthor();
                if (author != null) {
                    secUid = author.getSecUid();
                } else {
                    secUid = null;
                }
            } else if (obj instanceof IMUser) {
                secUid = ((IMContact) obj).getSecUid();
            } else if (obj instanceof User) {
                secUid = ((User) obj).getSecUid();
            }
            if (Intrinsics.areEqual(secUid, str)) {
                this.e = new RunnableC1733420v6H(this);
                return;
            }
        }
    }

    public final void dl1(final List<?> list, final Function1<? super List<Boolean>, Unit> function1) {
        String value;
        Integer numValueOf = null;
        if (UserActiveStatusManager.LJIJJ() && Zk1(this.i)) {
            if (list != null && !list.isEmpty()) {
                if (!this.b && !this.c) {
                    this.b = true;
                    ImTask.callInBackground("CommonListUserActiveViewModel_updateListInner", new ACallableS127S0200000_34(this, list, 32)).continueWith(new Continuation() { // from class: X.0v4f
                        @Override // bolts.Continuation
                        public final Object then(Task task) {
                            String value2;
                            UserActiveFetchScene userActiveFetchScene;
                            this.a.b = false;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("UserActiveViewModel updateList taskResult: ");
                            sb.append(((Set) task.getResult()).size());
                            sb.append(", ");
                            ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.a.h;
                            if (activeFetchHeartbeatChannel != null && (userActiveFetchScene = activeFetchHeartbeatChannel.LIZ) != null) {
                                value2 = userActiveFetchScene.getValue();
                            } else {
                                value2 = null;
                            }
                            sb.append(value2);
                            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                            Collection collection = (Collection) task.getResult();
                            if (collection != null && !collection.isEmpty()) {
                                CommonListUserActiveViewModel commonListUserActiveViewModel = this.a;
                                if (commonListUserActiveViewModel.h == null) {
                                    if (commonListUserActiveViewModel.i != null) {
                                        UserActiveFetchScene userActiveFetchScene2 = commonListUserActiveViewModel.i;
                                        Intrinsics.checkNotNull(userActiveFetchScene2);
                                        Set set = (Set) task.getResult();
                                        final CommonListUserActiveViewModel commonListUserActiveViewModel2 = this.a;
                                        final Function1<List<Boolean>, Unit> function12 = function1;
                                        final List<?> list2 = list;
                                        commonListUserActiveViewModel.h = UserActiveStatusManager.LJFF(userActiveFetchScene2, set, new InterfaceC1854380yFN() { // from class: X.0v4e
                                            @Override // X.InterfaceC1854380yFN
                                            public final void ML(Throwable th) {
                                                commonListUserActiveViewModel2.ML(th);
                                                Function1<List<Boolean>, Unit> function13 = function12;
                                                if (function13 != null) {
                                                    function13.invoke(new ArrayList());
                                                }
                                            }

                                            @Override // X.InterfaceC1854380yFN
                                            public final void bF(C1733480v6N fetchedResult) {
                                                ArrayList arrayList;
                                                boolean online;
                                                Intrinsics.checkNotNullParameter(fetchedResult, "fetchedResult");
                                                commonListUserActiveViewModel2.bF(fetchedResult);
                                                Function1<List<Boolean>, Unit> function13 = function12;
                                                if (function13 != null) {
                                                    CommonListUserActiveViewModel commonListUserActiveViewModel3 = commonListUserActiveViewModel2;
                                                    List<?> list3 = list2;
                                                    commonListUserActiveViewModel3.getClass();
                                                    if (list3 != null && !list3.isEmpty()) {
                                                        arrayList = new ArrayList();
                                                        for (Object obj : list3) {
                                                            if (obj instanceof IMUser) {
                                                                IMContact iMContact = (IMContact) obj;
                                                                Long l = fetchedResult.LIZ.get(iMContact.getSecUid());
                                                                if (l == null && (l = fetchedResult.LIZJ.get(iMContact.getSecUid())) == null) {
                                                                    arrayList.add(Boolean.FALSE);
                                                                } else {
                                                                    l.longValue();
                                                                    if (l.longValue() >= 0) {
                                                                        arrayList.add(UserActiveStatusManager.LJJIFFI(l.longValue()).getFirst());
                                                                    } else {
                                                                        arrayList.add(Boolean.FALSE);
                                                                    }
                                                                }
                                                            } else if (obj instanceof IMConversation) {
                                                                String conversationId = ((IMConversation) obj).getConversationId();
                                                                if (C1838840xqJ.LIZIZ.LIZJ().LIZIZ(conversationId)) {
                                                                    arrayList.add(Boolean.FALSE);
                                                                } else {
                                                                    GroupActiveInfo groupActiveInfo = fetchedResult.LIZIZ.get(conversationId);
                                                                    if (groupActiveInfo != null) {
                                                                        online = groupActiveInfo.getOnline();
                                                                    } else {
                                                                        online = false;
                                                                    }
                                                                    arrayList.add(Boolean.valueOf(online));
                                                                }
                                                            } else {
                                                                arrayList.add(Boolean.FALSE);
                                                            }
                                                        }
                                                    } else {
                                                        arrayList = new ArrayList();
                                                    }
                                                    function13.invoke(arrayList);
                                                }
                                            }
                                        }, false, false);
                                    }
                                } else {
                                    ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel2 = commonListUserActiveViewModel.h;
                                    Intrinsics.checkNotNull(activeFetchHeartbeatChannel2);
                                    Object result = task.getResult();
                                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                                    activeFetchHeartbeatChannel2.LJ((Set) result, true);
                                }
                            } else if (task.getError() != null) {
                                CrashlyticsWrapper.logException(task.getError());
                            }
                            return Unit.INSTANCE;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UserActiveViewModel updateList store update: ");
                sb.append(this.b);
                sb.append(", ");
                sb.append(this.c);
                CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("UserActiveViewModel updateList sessions empty: ");
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            }
            sb2.append(numValueOf);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
            return;
        }
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel = this.h;
        if (activeFetchHeartbeatChannel != null) {
            activeFetchHeartbeatChannel.LJI(false);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("UserActiveViewModel updateList fetch disabled, ");
        sb3.append(UserActiveStatusManager.LJIJJ());
        sb3.append(", ");
        UserActiveFetchScene userActiveFetchScene = this.i;
        if (userActiveFetchScene != null) {
            value = userActiveFetchScene.getValue();
        } else {
            value = null;
        }
        sb3.append(value);
        sb3.append(", ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb3.append(numValueOf);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb3));
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void l80(List<?> list, UserActiveFetchScene userActiveFetchScene, int i) {
        r81(list, userActiveFetchScene, i, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final Pair<Boolean, String> SE(String id, int i, UserActiveFetchScene userActiveFetchScene) {
        String value;
        boolean online;
        Intrinsics.checkNotNullParameter(id, "id");
        String toastContent = null;
        if (bl1()) {
            if (UserActiveStatusManager.LJIJJ() && Zk1(userActiveFetchScene)) {
                if (i == 1) {
                    if (C1838840xqJ.LIZIZ.LIZJ().LIZIZ(id)) {
                        return new Pair<>(Boolean.FALSE, null);
                    }
                    UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                    if (userActiveFetchScene == null) {
                        userActiveFetchScene = UserActiveFetchScene.SESSION_PULL;
                    }
                    GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(userActiveFetchScene, id);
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
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UserActiveViewModel getActiveStatusByIdSafely disabled: ");
            sb.append(UserActiveStatusManager.LJIJJ());
            sb.append(", ");
            sb.append(Zk1(userActiveFetchScene));
            sb.append(", ");
            UserActiveFetchScene userActiveFetchScene2 = this.i;
            if (userActiveFetchScene2 != null) {
                value = userActiveFetchScene2.getValue();
            } else {
                value = null;
            }
            sb.append(value);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            return new Pair<>(Boolean.FALSE, null);
        }
        CrashlyticsWrapper.log("UserActiveViewModel getActiveStatusById: invoke on sub thread");
        return new Pair<>(Boolean.FALSE, null);
    }

    public final void Yk1(Set<C1724890usW> set, String str, String str2, User user) {
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "CommonListUserActiveViewModel";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS62S1300000_34(user, (User) set, (Set<C1724890usW>) str, (String) this, (CommonListUserActiveViewModel) 12));
    }

    @Override // com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel
    public final void r81(List<?> list, UserActiveFetchScene userActiveFetchScene, int i, Function1<? super List<Boolean>, Unit> function1) {
        List<?> mutableList;
        List listPlus;
        int iIntValue;
        int size;
        List<?> listSubList;
        this.i = userActiveFetchScene;
        int iIntValue2 = 0;
        String value = null;
        String value2 = null;
        mutableList = null;
        List<?> mutableList2 = null;
        if (UserActiveStatusManager.LJIJJ() && Zk1(this.i)) {
            if (list == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UserActiveViewModel updateUserList fetch list is null: ");
                if (userActiveFetchScene != null) {
                    value2 = userActiveFetchScene.getValue();
                }
                sb.append(value2);
                CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                return;
            }
            if (i == 0) {
                this.f = list;
            } else {
                List<?> list2 = this.f;
                if (list2 != null && (listPlus = CollectionsKt___CollectionsKt.plus((Collection) list2, (Iterable) CollectionsKt___CollectionsKt.toList(list))) != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listPlus);
                } else {
                    mutableList = null;
                }
                this.f = mutableList;
            }
            Integer numLIZLLL = AbMemoryCacheOpt.LIZ().LIZLLL();
            if (numLIZLLL != null) {
                iIntValue = numLIZLLL.intValue();
            } else {
                iIntValue = 0;
            }
            List<?> list3 = this.f;
            if (list3 != null) {
                size = list3.size();
            } else {
                size = 0;
            }
            if (1 <= iIntValue && iIntValue < size) {
                int i2 = size - 1;
                int i3 = i2 - iIntValue;
                List<?> list4 = this.f;
                if (list4 != null && (listSubList = list4.subList(i3, i2)) != null) {
                    mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listSubList);
                }
                this.f = mutableList2;
            }
            this.i = userActiveFetchScene;
            dl1(list, function1);
            return;
        }
        if (!ListUtils.isEmpty(this.f)) {
            C09B3<Integer> c09b3Al1 = al1();
            Integer value3 = al1().getValue();
            if (value3 != null) {
                iIntValue2 = value3.intValue();
            }
            c09b3Al1.setValue(Integer.valueOf(iIntValue2 + 1));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("UserActiveViewModel updateUserList fetch disabled: ");
        sb2.append(UserActiveStatusManager.LJIJJ());
        sb2.append(", ");
        sb2.append(Zk1(this.i));
        sb2.append(", ");
        if (userActiveFetchScene != null) {
            value = userActiveFetchScene.getValue();
        }
        sb2.append(value);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
    }
}

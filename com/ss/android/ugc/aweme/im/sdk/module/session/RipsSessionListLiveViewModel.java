package com.ss.android.ugc.aweme.im.sdk.module.session;

import X.C0FF8;
import X.C1723450uqC;
import X.C1754270vdu;
import X.C490301oo;
import X.InterfaceC1710080uUd;
import X.InterfaceC2247141Cqb;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.service.model.FloatingBarItemEvent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class RipsSessionListLiveViewModel extends ViewModel implements LifecycleObserver, InterfaceC2247141Cqb {
    public static final /* synthetic */ int i = 0;
    public final ConcurrentHashMap<String, Conversation> a = new ConcurrentHashMap<>();
    public final MutableLiveData<String> b = new MutableLiveData<>();
    public final ConcurrentHashMap<String, Boolean> c = new ConcurrentHashMap<>();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(660));
    public final ConcurrentHashMap<String, List<C490301oo>> e = new ConcurrentHashMap<>();
    public final ConcurrentHashSet<Long> f = new ConcurrentHashSet<>();
    public final ConcurrentHashSet<Long> g = new ConcurrentHashSet<>();
    public final RipsSessionListLiveViewModel$observer$1 h = new InterfaceC1710080uUd() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListLiveViewModel$observer$1
        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ int getSortSeq() {
            return 0;
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onAddMembers(List list) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final void onCreateConversation(Conversation conversation) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onLoadMember2(String str, List list) {
            IConversationObserver.CC.$default$onLoadMember2(this, str, list);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onPreloadMember(Map map) {
            IConversationObserver.CC.$default$onPreloadMember(this, map);
        }

        @Override // com.bytedance.im.core.model.IConversationListObserver
        public final /* synthetic */ void onQueryConversationPage(List list, boolean z, long j, String str, TraceLog traceLog) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onRemoveMembers(List list) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
            IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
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
        public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i2) {
            IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i2);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onUpdateMembers(List list) {
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
            IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final void onDissolveConversation(Conversation conversation) {
            RipsSessionListLiveViewModel ripsSessionListLiveViewModel = this.a;
            Boolean bool = Boolean.FALSE;
            ripsSessionListLiveViewModel.Yk1(conversation, bool, bool);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final void onLeaveConversation(Conversation conversation) {
            RipsSessionListLiveViewModel ripsSessionListLiveViewModel = this.a;
            Boolean bool = Boolean.FALSE;
            ripsSessionListLiveViewModel.Yk1(conversation, bool, bool);
        }

        @Override // com.bytedance.im.core.model.IConversationObserver
        public final void onUpdateConversation(Conversation conversation, int i2) {
            String conversationId;
            if (conversation != null && (conversationId = conversation.getConversationId()) != null && conversationId.length() != 0) {
                if (i2 != 5 && i2 != 21) {
                    return;
                }
                IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBarSessionList;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUpdateConversation:cid=");
                sb.append(conversationId);
                sb.append(",reason=");
                sb.append(i2);
                IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb));
                this.a.g.add(Long.valueOf(conversation.getConversationShortId()));
                RipsSessionListLiveViewModel ripsSessionListLiveViewModel = this.a;
                ALambdaS559S0200000_34 aLambdaS559S0200000_34 = new ALambdaS559S0200000_34(ripsSessionListLiveViewModel, conversation, 82);
                ripsSessionListLiveViewModel.getClass();
                ConversationExtKt.LJJIL(conversation, new ALambdaS235S0300000_12(ripsSessionListLiveViewModel, (RipsSessionListLiveViewModel) conversation, (Conversation) aLambdaS559S0200000_34, (Function0<Unit>) 34));
            }
        }
    };

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterBackGround() {
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterForeground() {
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onMainActivityResumed() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onSessionListFragmentStop() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        EventBusWrapper.register(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onSessionListFragmentResume() {
        IMLog.i("onSessionListFragmentOnResume call");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onSessionListFragmentDestroy() {
        IMLog.i("onSessionListFragmentOnDestroy call");
        EventBusWrapper.unregister(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onSessionListFragmentCreate() {
        C1754270vdu.LIZ().getProxy().registerAppStateCallback(this);
        EventBusWrapper.register(this);
        C1723450uqC.LIZ().LIZ(this.h);
    }

    @Subscribe
    public final void onFloatingBarEvent(FloatingBarItemEvent floatingBarEvent) {
        Intrinsics.checkNotNullParameter(floatingBarEvent, "floatingBarEvent");
        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBarSessionList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("floatingBarEvent(");
        sb.append(floatingBarEvent);
        sb.append(')');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (floatingBarEvent.getOpt() == 1) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(floatingBarEvent.getCid());
            if (conversationLJII == null) {
                IMLog2.LIZJ(IMModuleTag.GROUP_ANNOUNCE_HINT, "markGroupAnnounceRead conversation is null");
            } else if (!this.g.contains(Long.valueOf(conversationLJII.getConversationShortId()))) {
                this.g.add(Long.valueOf(conversationLJII.getConversationShortId()));
                ConversationExtKt.LJJIL(conversationLJII, new ALambdaS235S0300000_12(this, (RipsSessionListLiveViewModel) conversationLJII, (Conversation) new ALambdaS559S0200000_34(this, conversationLJII, 83), (Function0<Unit>) 34));
            }
        }
    }

    public final void Zk1(List<? extends SessionInteract> list, List<? extends SessionInteract> list2) {
        boolean z;
        boolean z2;
        String str;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(list, "list");
        if (list2 != null && (!list2.isEmpty())) {
            list = list2;
        } else {
            this.a.clear();
            this.c.clear();
            this.e.clear();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof IMSessionInteract) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Conversation conversationLJIJI = ((IMSessionInteract) it.next()).LJIJI();
            boolean zLLIIII = ConversationExtKt.LLIIII(conversationLJIJI);
            String conversationId = conversationLJIJI.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            String strLJJJJZ = ConversationExtKt.LJJJJZ(C1723450uqC.LIZ().LJII(conversationId));
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = strLJJJJZ;
            c0ff8.LIZ.LJ = "blockedByGroupOwnerSync";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            IMUser iMUserLJJ = IMUserRepository.LJJ(c0ff8.LIZ);
            if (iMUserLJJ != null && iMUserLJJ.isBlocked()) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            if (iMUserLJJ != null && iMUserLJJ.isBlock()) {
                z2 = true;
            } else {
                z2 = false;
            }
            Pair pair = TuplesKt.to(boolValueOf, Boolean.valueOf(z2));
            boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) pair.getSecond()).booleanValue();
            IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBarSessionList;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateSessionInteractList：groupName=");
            ConversationCoreInfo coreInfo = conversationLJIJI.getCoreInfo();
            if (coreInfo != null && (ext = coreInfo.getExt()) != null) {
                str = ext.get("a:s_verify_group_name");
            } else {
                str = null;
            }
            sb.append(str);
            sb.append("\ngroupvalid=");
            sb.append(zLLIIII);
            sb.append(", isBlockedByOwner=");
            sb.append(zBooleanValue);
            sb.append(", isBlockOwner:");
            sb.append(zBooleanValue2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (zLLIIII && !zBooleanValue && !zBooleanValue2) {
                this.a.put(conversationLJIJI.getConversationId(), conversationLJIJI);
                if (!this.g.contains(Long.valueOf(conversationLJIJI.getConversationShortId()))) {
                    this.g.add(Long.valueOf(conversationLJIJI.getConversationShortId()));
                    ConversationExtKt.LJJIL(conversationLJIJI, new ALambdaS235S0300000_12(this, (RipsSessionListLiveViewModel) conversationLJIJI, (Conversation) new ALambdaS559S0200000_34(this, conversationLJIJI, 84), (Function0<Unit>) 34));
                }
                arrayList2.add(Unit.INSTANCE);
            } else {
                Boolean bool = Boolean.FALSE;
                Yk1(conversationLJIJI, bool, bool);
                return;
            }
        }
    }

    public final void Yk1(Conversation conversation, Boolean bool, Boolean bool2) {
        boolean z;
        String str;
        if (conversation == null) {
            return;
        }
        String str2 = "0";
        if (bool != null && !Intrinsics.areEqual(bool, Boolean.valueOf(Intrinsics.areEqual(conversation.getLocalKV("is_living_can_see"), ProfileManager.VERSION)))) {
            if (!bool.booleanValue()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            ConversationExtKt.LLLII(conversation, "is_living_can_see", str, true);
            z = true;
        } else {
            z = false;
        }
        if (bool2 != null && !Intrinsics.areEqual(bool2, Boolean.valueOf(Intrinsics.areEqual(conversation.getLocalKV("is_group_living"), ProfileManager.VERSION)))) {
            if (bool2.booleanValue()) {
                str2 = ProfileManager.VERSION;
            }
            ConversationExtKt.LLLII(conversation, "is_group_living", str2, true);
        } else if (!z) {
            return;
        }
        this.b.setValue(conversation.getConversationId());
    }
}

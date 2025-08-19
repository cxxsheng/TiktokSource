package com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel;

import X.AbstractC1714740uc9;
import X.C0IRJ;
import X.C0LKR;
import X.C1723450uqC;
import X.C1724660us9;
import X.C1745020vOz;
import X.C20456814uR;
import X.C529980Kjh;
import X.C575280MaZ;
import X.InterfaceC1730520v1b;
import X.InterfaceC534120KqN;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class BaseMediaViewModel extends ViewModel implements InterfaceC534120KqN, ByteXGenericLifecycleObserver {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f10670m = 0;
    public Context b;
    public SessionInfo e;
    public int j;
    public String a = "";
    public final List<Message> c = Collections.synchronizedList(new ArrayList());
    public final MutableLiveData<String> d = new MutableLiveData<>();
    public final MutableLiveData<Integer> f = new MutableLiveData<>();
    public final MutableLiveData<Integer> g = new MutableLiveData<>();
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();
    public int[] i = C575280MaZ.LIZJ;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(629));
    public boolean l = true;

    public AbstractC1714740uc9 Yk1() {
        return null;
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LIZ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
        C529980Kjh.LIZIZ(this, str, str2, z);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onActivityStart() {
        this.l = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onActivityStop() {
        this.l = false;
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onAddMessage(int i, Message message) {
        C529980Kjh.LIZJ(this, i, message);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public /* synthetic */ void onClearMessage(String str, boolean z) {
        C529980Kjh.LIZLLL(this, str, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onDelMessage(Message message) {
        C529980Kjh.LJ(this, message);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onGetMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        C529980Kjh.LJFF(this, list, i, receiveMsgExtra);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map, Map map2) {
        C529980Kjh.LJI(this, message, map, map2);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadFrom(String str) {
        IMessageObserver.CC.$default$onLoadFrom(this, str);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
        IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
    }

    public /* synthetic */ void onLoadNewer(List list, boolean z) {
        C529980Kjh.LJII(this, list, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onLoadOlder(List list) {
        C529980Kjh.LJIIIIZZ(this, list);
    }

    public /* synthetic */ void onLoadOlder(List list, boolean z) {
        C529980Kjh.LJIIIZ(this, list, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onLoading() {
        C529980Kjh.LJIIJ(this);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onMinIndexUpdated() {
        IMessageObserver.CC.$default$onMinIndexUpdated(this);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
        C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onQueryMessage(List list, int i, String str) {
        C529980Kjh.LJIIL(this, list, i, str);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onRecallMessage(Message message) {
        C529980Kjh.LJIILIIL(this, message);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onRegisterStickObserver(List list) {
        C529980Kjh.LJIILJJIL(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
        C529980Kjh.LJIILL(this, i, message, sendMsgMetrics);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
        C529980Kjh.LJIILLIIL(this, message, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
        C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onActivityStop();
        } else if (event == Lifecycle.Event.ON_START) {
            onActivityStart();
        }
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
        C529980Kjh.LJIJI(this, str, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LJIJJ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
        C529980Kjh.LJIJJLI(this, str, z);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        ((InterfaceC1730520v1b) this.k.getValue()).destroy();
    }

    public void init() {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        Context context = this.b;
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    public final boolean bl1(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return ((InterfaceC1730520v1b) this.k.getValue()).LIZ(msg);
    }

    public final void cl1(List<Message> tmpList, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(tmpList, "tmpList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : tmpList) {
            if (bl1((Message) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            function0.invoke();
        } else {
            ((InterfaceC1730520v1b) this.k.getValue()).LIZIZ(arrayList, function0);
        }
    }

    public void onUpdateMessage(List<Message> list, int i) {
        C529980Kjh.LJIJ(this, list, i);
        if (list != null) {
            for (Message message : list) {
                int iIndexOf = this.c.indexOf(message);
                if (iIndexOf >= 0) {
                    if (!message.isRecalled() && !CommonExtKt.LJJJLL(message)) {
                        if (bl1(message)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onUpdateMessage aweme ");
                            sb.append(iIndexOf);
                            IMLog.i(StringBuilderCache.release(sb));
                            if (C0IRJ.LIZIZ) {
                                List<Integer> list2 = C575280MaZ.LIZ;
                                if (!C575280MaZ.LJFF(message)) {
                                    this.c.remove(iIndexOf);
                                    this.f.setValue(Integer.valueOf(iIndexOf));
                                }
                            }
                            this.c.set(iIndexOf, message);
                            this.g.setValue(Integer.valueOf(iIndexOf));
                        } else {
                            this.c.set(iIndexOf, message);
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onUpdateMessage remove ");
                        sb2.append(iIndexOf);
                        IMLog.i(StringBuilderCache.release(sb2));
                        this.c.remove(iIndexOf);
                        if (this.l) {
                            this.f.setValue(Integer.valueOf(iIndexOf));
                            C1745020vOz.LJII(this.b, R.string.__res_0x7f114276, 0, 12);
                        } else {
                            IMLog.i("refreshAllMsg");
                            this.h.setValue(Boolean.TRUE);
                        }
                    }
                }
            }
        }
    }

    public final SessionInfo Zk1(Message msg, Context context) {
        ChatRoomEnterType chatRoomEnterType;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msg, "msg");
        SessionInfo sessionInfo = this.e;
        if (sessionInfo != null) {
            return sessionInfo;
        }
        if (C20456814uR.LIZIZ(msg)) {
            chatRoomEnterType = ChatRoomEnterType.TypeGroup;
        } else {
            chatRoomEnterType = ChatRoomEnterType.TypeFriend;
        }
        C0LKR c0lkr = new C0LKR(chatRoomEnterType.getIntValue());
        c0lkr.LIZLLL = msg.getConversationId();
        c0lkr.LJI = "message";
        c0lkr.LJII = "click_message";
        String uid = null;
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        businessExtra.setEnterFromEnum(3);
        c0lkr.LJIIIIZZ = businessExtra;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(msg.getConversationId());
        IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversationLJII, "BaseMediaViewModel");
        if (!C20456814uR.LIZIZ(msg)) {
            String secUid = null;
            if (iMUserLJIJJLI != null) {
                uid = iMUserLJIJJLI.getUid();
            }
            c0lkr.LIZIZ = uid;
            if (iMUserLJIJJLI != null) {
                secUid = iMUserLJIJJLI.getSecUid();
            }
            c0lkr.LIZJ = secUid;
        }
        EnterChatParamsV2 enterChatParamsV2LIZ = c0lkr.LIZ();
        SessionInfo.Companion.getClass();
        SessionInfo sessionInfoLIZJ = SessionInfo.Companion.LIZJ(context, enterChatParamsV2LIZ, iMUserLJIJJLI, conversationLJII);
        this.e = sessionInfoLIZJ;
        return sessionInfoLIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00d6 A[PHI: r5
      0x00d6: PHI (r5v3 int) = (r5v0 int), (r5v5 int) binds: [B:16:0x0096, B:12:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void al1(android.view.View r23, com.bytedance.im.core.model.Message r24, android.os.Bundle r25) {
        /*
            r22 = this;
            r2 = r25
            java.lang.String r0 = "view"
            r12 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "msg"
            r13 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r4 = r22
            android.content.Context r3 = r4.b
            if (r3 != 0) goto L17
            return
        L17:
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            boolean r0 = r0.LJJJJI(r13)
            r5 = 0
            if (r0 == 0) goto Ld8
            if (r2 != 0) goto L29
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
        L29:
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = ""
            r6.append(r0)
            long r0 = r13.getIndex()
            r6.append(r0)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r6)
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            r9 = 1
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r0.LJLIL(r13, r9)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent
            java.lang.String r8 = "photos_position"
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent) r1
            int r5 = r1.getImageIndex()
            java.lang.String r14 = r1.getItemId()
            if (r14 == 0) goto Ld6
        L58:
            com.im.platform.PlatformAbility r1 = com.im.platform.PlatformAbility.LIZIZ
            X.0uxW r0 = r1.getSearch()
            r0.LIZJ()
            r2.putInt(r8, r5)
            X.0uxW r0 = r1.getSearch()
            r0.LJFF()
            java.lang.String r0 = "images_jump"
            r2.putInt(r0, r9)
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r11 = X.C1754270vdu.LIZIZ()
            X.0uc9 r16 = r4.Yk1()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r17 = r4.Zk1(r13, r3)
            java.util.List<com.bytedance.im.core.model.Message> r3 = r4.c
            r15 = 1
            X.0v4i r1 = new X.0v4i
            r1.<init>()
            int[] r0 = r4.i
            r1.LIZ = r0
            r18 = r3
            r19 = r2
            r20 = r15
            r21 = r1
            r11.LJJJJJL(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return
        L94:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent
            if (r0 == 0) goto Ld6
            com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent) r1
            java.lang.String r10 = r1.getSchema()
            java.lang.String r14 = r1.getItemId()
            if (r14 != 0) goto La5
            r14 = r6
        La5:
            android.net.Uri r0 = android.net.Uri.parse(r10)     // Catch: java.lang.Exception -> Lb6
            if (r0 == 0) goto L58
            java.lang.String r0 = r0.getQueryParameter(r8)     // Catch: java.lang.Exception -> Lb6
            if (r0 == 0) goto L58
            int r5 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> Lb6
            goto L58
        Lb6:
            r11 = move-exception
            java.lang.String r7 = "c.s.a.u.aw.i.sd.cha4.vie1.bas201"
            java.lang.String r6 = "gotdetfe"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r11, r7, r6, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "goToDetailFeed schema pase error "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            goto L58
        Ld6:
            r14 = r6
            goto L58
        Ld8:
            r1 = 2131837557(0x7f114275, float:1.9308312E38)
            r0 = 12
            X.C1745020vOz.LJII(r3, r1, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chatprofile.viewmodel.BaseMediaViewModel.al1(android.view.View, com.bytedance.im.core.model.Message, android.os.Bundle):void");
    }
}

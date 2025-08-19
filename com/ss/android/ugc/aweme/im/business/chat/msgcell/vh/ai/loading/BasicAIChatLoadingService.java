package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading;

import X.C1708980uSr;
import X.C1709040uSx;
import X.C1748690vUu;
import X.InterfaceC1709060uSz;
import X.InterfaceC1714660uc1;
import X.InterfaceC1728110uxi;
import android.os.Handler;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.abtest.ImAILoadingRefreshSettings;
import com.ss.android.ugc.aweme.im.abtest.ImStreamMultiLoadingSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicAIChatLoadingService;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.AICommonServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAiConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public abstract class BasicAIChatLoadingService extends BasicLoadingService implements InterfaceC1714660uc1, InterfaceC1709060uSz {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f10503m;
    public final ReadOnlyProperty c;
    public final Lazy d;
    public final Lazy e;
    public boolean f;
    public boolean g;
    public final ReadOnlyProperty h;
    public final boolean i;
    public final Set<String> j;
    public final long k;
    public final Lazy l;

    public abstract Message LJIJ();

    public abstract boolean LJIJI(List<Message> list);

    public void LJIJJ(List<Message> list) {
    }

    public String LJJIFFI(List<Message> list) {
        return null;
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onLoadOlderMessage(List list) {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onLoading() {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
    }

    public final AICommonServiceLogic LJIJJLI() {
        return (AICommonServiceLogic) this.h.getValue(this, f10503m[1]);
    }

    public final ListLogicApi LJIL() {
        return (ListLogicApi) this.c.getValue(this, f10503m[0]);
    }

    public final Message LJJ() {
        return (Message) this.l.getValue();
    }

    public final SessionInfo LJJI() {
        return (SessionInfo) this.e.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        LJIL().registerMessageListener(this, false);
        LJIL().addMemoryMsgInterceptor(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public void onDestroy() {
        super.onDestroy();
        this.j.clear();
        QmiHandler.removeCallbacks2((Handler) this.d.getValue(), new Runnable() { // from class: X.0uSu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJIII();
            }
        });
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BasicAIChatLoadingService.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BasicAIChatLoadingService.class, "aiCommonServiceLogic", "getAiCommonServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/AICommonServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        f10503m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void LJJIII() {
        this.f = false;
        for (Object obj : LJIL().getMemoryMsgList()) {
            if (Intrinsics.areEqual(((Message) obj).getUuid(), LJJ().getUuid())) {
                if (obj != null) {
                    LJIL().refresh(CollectionsKt__CollectionsJVMKt.listOf(obj), 3, "ai-loading");
                    return;
                }
                return;
            }
        }
    }

    @Override // X.InterfaceC1714660uc1
    public final void onDelMessage(Message message) {
        if (message != null && message.isSelf()) {
            this.j.remove(String.valueOf(message.getMsgId()));
            LJJII(LoadingScene.Delete);
        }
    }

    @Override // X.InterfaceC1714660uc1
    public final void onSendMessage(Message message) {
        if (ImAILoadingRefreshSettings.LIZ()) {
            return;
        }
        LJIJJ(null);
        LJJII(LoadingScene.MsgSend);
    }

    public final void LJJII(LoadingScene loadingScene) {
        LJJIII();
        if (this.i) {
            String strLJJIFFI = LJJIFFI(null);
            if (strLJJIFFI != null && strLJJIFFI.length() > 0) {
                LJJIIJ(strLJJIFFI, loadingScene, true);
                return;
            }
            return;
        }
        if (!LJIJI(null)) {
            return;
        }
        LJJIIJ("", loadingScene, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicAIChatLoadingService(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(212));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 518));
        this.g = true;
        this.h = getInjectionAware().LJI(this, AICommonServiceLogic.class, null);
        this.i = ImStreamMultiLoadingSettings.LIZ();
        this.j = new LinkedHashSet();
        this.k = ImAiConfigSetting.LIZ().LIZJ() * 1000;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 517));
    }

    @Override // X.InterfaceC1709060uSz
    public final void LJIIIZ(List<Message> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.g && LJIJI(null)) {
            this.f = true;
        }
        this.g = false;
        if (this.f && !list.contains(LJJ())) {
            Message messageLJJ = LJJ();
            messageLJJ.setCreatedAt(System.currentTimeMillis());
            list.add(0, messageLJJ);
            QmiHandler.removeCallbacksAndMessages2((Handler) this.d.getValue(), null);
            ((Handler) this.d.getValue()).postDelayed(new Runnable() { // from class: X.0uSv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIII();
                }
            }, this.k);
        }
    }

    @Override // X.InterfaceC1714660uc1
    public final void onRecallMessage(Message message) {
        String str;
        if (ImAILoadingRefreshSettings.LIZ() || message == null) {
            return;
        }
        Map<String, String> ext = message.getExt();
        if (ext != null) {
            str = ext.get("s:recall_role");
        } else {
            str = null;
        }
        if (message.isSelf() && Intrinsics.areEqual(str, String.valueOf(GroupRole.SYSTEM.getValue()))) {
            this.j.remove(String.valueOf(message.getMsgId()));
            LJJII(LoadingScene.Recall);
        }
    }

    @Override // X.InterfaceC1714660uc1
    public final void onUpdateMessage(List<Message> list) {
        Object next;
        boolean z;
        String uuid;
        if (ImAILoadingRefreshSettings.LIZ()) {
            return;
        }
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    String uuid2 = ((Message) next).getUuid();
                    Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) LJIL().getMessageList());
                    if (message != null) {
                        uuid = message.getUuid();
                    } else {
                        uuid = null;
                    }
                    if (Intrinsics.areEqual(uuid2, uuid)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
        } else {
            next = null;
        }
        if (next != null) {
            z = true;
        } else {
            z = false;
        }
        if (this.i && list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Message message2 = (Message) obj;
                if (message2.isSuccessOrNormal() && C1709040uSx.LJIIJ(message2)) {
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String strLIZIZ = C1708980uSr.LIZIZ((Message) it2.next());
                if (strLIZIZ != null) {
                    this.j.remove(strLIZIZ);
                    AICommonServiceLogic aICommonServiceLogicLJIJJLI = LJIJJLI();
                    if (aICommonServiceLogicLJIJJLI != null) {
                        aICommonServiceLogicLJIJJLI.LJIJ(strLIZIZ, false);
                    }
                }
            }
        }
        if (z) {
            LJIJJ(null);
            if (this.i && this.f && LJIJI(null)) {
                return;
            }
            LJJII(LoadingScene.MsgUpdate);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicLoadingService
    public final void LJIILLIIL(List msgList, List originList) {
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        Intrinsics.checkNotNullParameter(originList, "originList");
        this.f = false;
    }

    @Override // X.InterfaceC1714660uc1
    public final void newMessageArrive(List<Message> list, int i) {
        AICommonServiceLogic aICommonServiceLogicLJIJJLI;
        if (ImAILoadingRefreshSettings.LIZ()) {
            return;
        }
        if (this.i && list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Message message = (Message) obj;
                if (message.isSuccessOrNormal() && C1709040uSx.LJIIJ(message)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String strLIZIZ = C1708980uSr.LIZIZ((Message) it.next());
                if (strLIZIZ != null && (aICommonServiceLogicLJIJJLI = LJIJJLI()) != null) {
                    aICommonServiceLogicLJIJJLI.LJIJ(strLIZIZ, false);
                }
            }
        }
        LJIJJ(null);
        LJJII(LoadingScene.MsgArrive);
    }

    @Override // X.InterfaceC1714660uc1
    public final void queryMessage(List<Message> list, String str) {
        Message message;
        if (ImAILoadingRefreshSettings.LIZ()) {
            return;
        }
        if (C1748690vUu.LIZIZ(list) && ((message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) LJIL().getMemoryMsgList())) == null || !C1709040uSx.LIZJ(message))) {
            LJIJJ(null);
            LJJIII();
        }
        if (this.g && LJIJI(null) && list != null && list.isEmpty()) {
            LJIL().refresh(CollectionsKt__CollectionsJVMKt.listOf(LJJ()), 4, "ai-loading");
        }
    }

    public void LJJIIJ(String id, LoadingScene scene, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.f = true;
        if (z) {
            LJIL().refresh(CollectionsKt__CollectionsJVMKt.listOf(LJJ()), 1, "ai-loading");
        }
        if (this.i && id.length() > 0) {
            AICommonServiceLogic aICommonServiceLogicLJIJJLI = LJIJJLI();
            if (aICommonServiceLogicLJIJJLI != null) {
                aICommonServiceLogicLJIJJLI.LJIJ(id, true);
            }
            this.j.add(id);
        }
        QmiHandler.removeCallbacksAndMessages2((Handler) this.d.getValue(), null);
        ((Handler) this.d.getValue()).postDelayed(new Runnable() { // from class: X.0uSt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BasicAIChatLoadingService basicAIChatLoadingService = this.a;
                if (basicAIChatLoadingService.i) {
                    basicAIChatLoadingService.j.clear();
                }
                this.a.LJJIII();
            }
        }, this.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b4  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicLoadingService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(int r9, java.util.List<com.bytedance.im.core.model.Message> r10, java.util.List<com.bytedance.im.core.model.Message> r11) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicAIChatLoadingService.LJIIZILJ(int, java.util.List, java.util.List):void");
    }
}

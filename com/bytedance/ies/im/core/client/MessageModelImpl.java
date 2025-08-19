package com.bytedance.ies.im.core.client;

import X.AbstractC1714740uc9;
import X.C1710980uW5;
import X.C1711000uW7;
import X.C1714820ucH;
import X.C1715260ucz;
import X.C20429614q3;
import X.C20429814q5;
import X.C20433614qh;
import X.C20437814rN;
import X.C20437914rO;
import X.InterfaceC20422814ox;
import X.InterfaceC534120KqN;
import android.os.SystemClock;
import com.bytedance.ies.im.core.opt.PreloadMessageTask;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.model.IExtendMessageModel;
import com.bytedance.im.core.model.IP2PMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.read.ReadStatusModel;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS240S1100000_41;
import kotlin.jvm.internal.ALambdaS44S1101000_41;
import kotlin.jvm.internal.ALambdaS617S0200000_41;
import kotlin.jvm.internal.ALambdaS978S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class MessageModelImpl extends AbstractC1714740uc9 implements InterfaceC20422814ox {
    public final String LIZIZ;
    public final IExtendMessageModel LIZJ;
    public InterfaceC534120KqN LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public int LJI;
    public long LJII;
    public C1714820ucH LJIIIIZZ;

    @Override // X.AbstractC1714740uc9
    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1714740uc9
    public final boolean LJIIJJI() {
        return this.LJFF;
    }

    @Override // X.AbstractC1714740uc9
    public final int LJFF() {
        return this.LIZJ.c3();
    }

    @Override // X.AbstractC1714740uc9
    public final boolean LJIIL() {
        return this.LIZJ.isInit();
    }

    @Override // X.AbstractC1714740uc9
    public final boolean LJIILIIL() {
        return this.LIZJ.D2();
    }

    @Override // X.AbstractC1714740uc9
    public final void LJIJJ() {
        this.LIZJ.x();
    }

    @Override // X.AbstractC1714740uc9
    public final void LJJ() {
        this.LIZJ.resume();
    }

    @Override // X.AbstractC1714740uc9
    public final void LJJIFFI() {
        this.LIZJ.z2();
    }

    @Override // X.AbstractC1714740uc9
    public final void LJJIIJ() {
        this.LIZJ.stop();
    }

    @Override // X.AbstractC1714740uc9
    public final List<Message> LIZJ() {
        List<Message> listLJII = this.LIZJ.LJII();
        Intrinsics.checkNotNullExpressionValue(listLJII, "getInnerList(...)");
        return listLJII;
    }

    @Override // X.AbstractC1714740uc9
    public final void LJIILJJIL() {
        if (!this.LJFF) {
            return;
        }
        this.LIZJ.loadNewerMessageList();
    }

    @Override // X.AbstractC1714740uc9
    public final void LJIILL() {
        if (!this.LJFF) {
            return;
        }
        this.LIZJ.loadOlderMessageList();
    }

    @Override // X.AbstractC1714740uc9
    public final void LJIJ() {
        SDKManager.o.getIIMUtilService().getRecentConMsgListCache().LJJLJ(this.LIZIZ);
    }

    @Override // X.AbstractC1714740uc9
    public final List<Message> LIZLLL() {
        List<Message> listLJIJJ = this.LIZJ.LJIJJ();
        Intrinsics.checkNotNullExpressionValue(listLJIJJ, "getMessageListSync(...)");
        return CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.filterNotNull(listLJIJJ));
    }

    public final void LJJIJ() {
        if (C20433614qh.LJIIJ().waitForNoWait()) {
            LJJIJIIJIL(new ALambdaS978S0100000_41(this, 0));
        } else if (LJJIJIIJI(new ALambdaS978S0100000_41(this, 1))) {
            InterfaceC534120KqN interfaceC534120KqN = this.LIZLLL;
            if (interfaceC534120KqN != null) {
                interfaceC534120KqN.onLoading();
                return;
            }
            return;
        }
        this.LJFF = true;
        this.LIZJ.initMessageList();
    }

    @Override // X.AbstractC1714740uc9
    public final void LJJIIJZLJL() {
        this.LIZLLL = null;
        C1714820ucH c1714820ucH = this.LJIIIIZZ;
        if (c1714820ucH != null) {
            Collection<C20429614q3> collectionValues = c1714820ucH.LIZJ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (C20429614q3 c20429614q3 : collectionValues) {
                c20429614q3.h.clear();
                String conversationId = c20429614q3.g;
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                SDKManager.o.getIIMSdkModelService().unregisterMessageObserver(conversationId, c20429614q3);
                C20433614qh.LJIL().LJJLIIIJILLIZJL(c20429614q3.g, c20429614q3);
                C20433614qh.LJIILJJIL().LIZ(c20429614q3);
                c20429614q3.i = false;
                c20429614q3.d = null;
            }
            c1714820ucH.LIZJ.clear();
            c1714820ucH.LIZ = null;
            c1714820ucH.LIZIZ = null;
            c1714820ucH.LIZLLL = null;
        }
        if (C20433614qh.LJIIJ().waitForNoWait()) {
            LJJIJIIJIL(new ALambdaS978S0100000_41(this, 3));
        } else if (LJJIJIIJI(new ALambdaS978S0100000_41(this, 4))) {
            return;
        }
        this.LIZJ.unregister();
    }

    @Override // X.AbstractC1714740uc9
    public final void LJIL(C1710980uW5 c1710980uW5) {
        this.LIZJ.A0(c1710980uW5);
    }

    @Override // X.AbstractC1714740uc9
    public final void LJJII(int i) {
        this.LIZJ.setPageLimit(i);
    }

    @Override // X.AbstractC1714740uc9
    public final void LJJIIZ(Message message) {
        this.LIZJ.C0(message);
    }

    @Override // X.AbstractC1714740uc9
    public final void LJIIIZ(long j) {
        this.LJFF = true;
        this.LIZJ.T0(j, null, "MessageLoadPresenter.refreshDataByIndex");
    }

    @Override // X.AbstractC1714740uc9
    public final void LJIJJLI(IP2PMessageObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZJ.registerP2PMessageObserver(observer);
    }

    @Override // X.AbstractC1714740uc9
    public final void LJIJI(InterfaceC534120KqN observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL = observer;
        if (C20433614qh.LJIIJ().waitForNoWait()) {
            LJJIJIIJIL(new ALambdaS978S0100000_41(this, 2));
        } else if (LJJIJIIJI(new ALambdaS617S0200000_41(this, observer, 0))) {
            return;
        }
        this.LIZJ.register(observer, true);
    }

    @Override // X.AbstractC1714740uc9
    public final void LJJI(boolean z) {
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.ThreadModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableThreadInfo enable: ");
        sb.append(z);
        C20429814q5.LIZ(c20437914rO, imsdkModuleTag, StringBuilderCache.release(sb));
        this.LJ = z;
        if (z) {
            if (this.LJIIIIZZ == null) {
                this.LJIIIIZZ = new C1714820ucH();
            }
            this.LIZJ.LLLFFI(this);
        }
    }

    public final boolean LJJIJIIJI(final Function2<? super List<Message>, ? super Boolean, Unit> function2) {
        if (this.LJI <= 0) {
            return false;
        }
        final long jUptimeMillis = SystemClock.uptimeMillis();
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("waitForPreload, serialId:");
        sb.append(this.LJI);
        c20437914rO.LIZJ("IESMessageModel", StringBuilderCache.release(sb));
        PreloadMessageTask preloadMessageTask = PreloadMessageTask.LIZ;
        PreloadMessageTask.LIZLLL(this.LJI, new ITaskCallback() { // from class: X.14qo
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                Integer numValueOf;
                C20435114qw c20435114qw = (C20435114qw) obj;
                if (this.a.LJI > 0) {
                    C20437814rN.LIZLLL();
                    C20437914rO c20437914rO2 = C20437914rO.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("waitForPreload finish, serialId:");
                    sb2.append(this.a.LJI);
                    sb2.append(", result:{");
                    sb2.append(c20435114qw.LIZ);
                    sb2.append(", ");
                    List<Message> list = c20435114qw.LIZIZ;
                    if (list != null) {
                        numValueOf = Integer.valueOf(list.size());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    sb2.append("} costTime:");
                    sb2.append(SystemClock.uptimeMillis() - jUptimeMillis);
                    c20437914rO2.LIZJ("IESMessageModel", StringBuilderCache.release(sb2));
                    this.a.LIZJ.LLZLLIL(c20435114qw.LIZIZ, c20435114qw.LIZLLL);
                }
                C20437814rN.LIZLLL();
                C20437914rO c20437914rO3 = C20437914rO.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("waitFroPreload callback, preloadSerialId: ");
                sb3.append(this.a.LJI);
                c20437914rO3.LIZJ("IESMessageModel", StringBuilderCache.release(sb3));
                this.a.LJI = 0;
                function2.invoke(c20435114qw.LIZIZ, Boolean.valueOf(c20435114qw.LIZJ));
            }
        }, this.LJII);
        return true;
    }

    public final void LJJIJIIJIL(final Function2 function2) {
        if (this.LJI <= 0) {
            return;
        }
        final long jUptimeMillis = SystemClock.uptimeMillis();
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("waitForPreload, serialId:");
        sb.append(this.LJI);
        c20437914rO.LIZJ("IESMessageModel", StringBuilderCache.release(sb));
        PreloadMessageTask preloadMessageTask = PreloadMessageTask.LIZ;
        PreloadMessageTask.LIZLLL(this.LJI, new ITaskCallback() { // from class: X.14qp
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                Integer numValueOf;
                C20435114qw c20435114qw = (C20435114qw) obj;
                if (this.a.LJI > 0) {
                    C20437814rN.LIZLLL();
                    C20437914rO c20437914rO2 = C20437914rO.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("waitForPreload finish, serialId:");
                    sb2.append(this.a.LJI);
                    sb2.append(", result:{");
                    sb2.append(c20435114qw.LIZ);
                    sb2.append(", ");
                    List<Message> list = c20435114qw.LIZIZ;
                    if (list != null) {
                        numValueOf = Integer.valueOf(list.size());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    sb2.append("} costTime:");
                    sb2.append(SystemClock.uptimeMillis() - jUptimeMillis);
                    c20437914rO2.LIZJ("IESMessageModel", StringBuilderCache.release(sb2));
                    if (!c20435114qw.LIZJ) {
                        this.a.LIZJ.L1(c20435114qw.LIZIZ, c20435114qw.LIZLLL);
                        this.a.LJI = 0;
                    }
                }
                C20437814rN.LIZLLL();
                C20437914rO c20437914rO3 = C20437914rO.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("waitFroPreload callback, preloadSerialId: ");
                sb3.append(this.a.LJI);
                c20437914rO3.LIZJ("IESMessageModel", StringBuilderCache.release(sb3));
                function2.invoke(c20435114qw.LIZIZ, Boolean.valueOf(c20435114qw.LIZJ));
            }
        }, this.LJII);
    }

    @Override // X.AbstractC1714740uc9
    public final void LJJIII(int i, long j) {
        this.LJI = i;
        if (j > 0) {
            this.LJII = j;
        }
    }

    @Override // X.InterfaceC20422814ox
    public final void LIZ(String from, List list) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.LJ) {
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.ThreadModel;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadDBMessageIntercept from: ");
            sb.append(from);
            C20429814q5.LIZ(c20437914rO, imsdkModuleTag, StringBuilderCache.release(sb));
            LJJIIZI(from, list);
        }
    }

    public final void LJJIIZI(String enterFrom, List list) {
        int i;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.ThreadModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchThreadInfoSync enterFrom: ");
        sb.append(enterFrom);
        C20429814q5.LIZ(c20437914rO, imsdkModuleTag, StringBuilderCache.release(sb));
        C1714820ucH c1714820ucH = this.LJIIIIZZ;
        if (c1714820ucH != null && list != null) {
            C20437814rN.LIZLLL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetchThreadInfoSync ");
            sb2.append(enterFrom);
            C20429814q5.LIZ(c20437914rO, imsdkModuleTag, StringBuilderCache.release(sb2));
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Message message = (Message) next;
                if (message.isThreadRoot() && StringExtKt.isNotNullOrEmpty(message.getThreadId())) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Message message2 = (Message) it2.next();
                String threadId = message2.getThreadId();
                if (c1714820ucH.LIZJ.get(threadId) == null) {
                    C20429614q3 c20429614q3 = new C20429614q3(message2, c1714820ucH, c1714820ucH.LIZIZ);
                    String conversationId = c20429614q3.g;
                    Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                    SDKManager.o.getIIMSdkModelService().registerMessageObserver(conversationId, c20429614q3);
                    C20433614qh.LJIL().LJJLIL(c20429614q3.g, c20429614q3);
                    C20433614qh.LJIILJJIL().LJFF(c20429614q3);
                    c1714820ucH.LIZJ.put(threadId, c20429614q3);
                    c20429614q3.LIZIZ("init");
                }
                i++;
            }
            if (c1714820ucH.LIZLLL == null) {
                c1714820ucH.LIZLLL = new Pair<>(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }
        }
    }

    @Override // X.AbstractC1714740uc9
    public final void LJ(Message msg, boolean z, C1711000uW7 c1711000uW7) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ReadStatusModel readStatusModelU0 = this.LIZJ.U0();
        if (readStatusModelU0 != null) {
            readStatusModelU0.h3(msg, z, c1711000uW7);
        }
    }

    @Override // X.AbstractC1714740uc9
    public final void LJIIJ(long j, IRequestListener listener, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJFF = true;
        this.LIZJ.T0(j, listener, from);
    }

    @Override // X.AbstractC1714740uc9
    public final void LJIILLIIL(String msgUuid, String content, C1715260ucz listener) {
        Intrinsics.checkNotNullParameter(msgUuid, "msgUuid");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ.w0(msgUuid, content, listener);
    }

    public MessageModelImpl(String conversationId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZIZ = conversationId;
        SDKManager sDKManager = SDKManager.a;
        IExtendMessageModel iExtendMessageModelCreateExtendMessageModel = SDKManager.o.getIIMSdkModelService().createExtendMessageModel(conversationId, true, z, z2);
        Intrinsics.checkNotNullExpressionValue(iExtendMessageModelCreateExtendMessageModel, "createExtendMessageModel(...)");
        this.LIZJ = iExtendMessageModelCreateExtendMessageModel;
        this.LJII = 2000L;
    }

    @Override // X.AbstractC1714740uc9
    public final void LJII(int i, String from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (C20433614qh.LJIIJ().waitForNoWait()) {
            LJJIJIIJIL(new ALambdaS240S1100000_41(this, from, 0));
        } else if (LJJIJIIJI(new ALambdaS44S1101000_41(this, from, i, 0))) {
            InterfaceC534120KqN interfaceC534120KqN = this.LIZLLL;
            if (interfaceC534120KqN != null) {
                interfaceC534120KqN.onLoading();
                return;
            }
            return;
        }
        this.LJFF = true;
        this.LIZJ.B0(from, z, null, i);
    }

    @Override // X.AbstractC1714740uc9
    public final void LJIIZILJ(String msgUuid, String content, Map ext, C1715260ucz listener) {
        Intrinsics.checkNotNullParameter(msgUuid, "msgUuid");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(ext, "ext");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ.LJJLIIIJLJLI(msgUuid, content, ext, listener);
    }

    @Override // X.AbstractC1714740uc9
    public final void LJIIIIZZ(final String from, boolean z, final IRequestListener listener, final int i) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (C20433614qh.LJIIJ().waitForNoWait()) {
            LJJIJIIJIL(new ALambdaS240S1100000_41(this, from, 1));
        } else if (LJJIJIIJI(new Function2<List<? extends Message>, Boolean, Unit>() { // from class: com.bytedance.ies.im.core.client.MessageModelImpl$initMessageList$block$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends Message> list, Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                MessageModelImpl messageModelImpl = this.this$0;
                InterfaceC534120KqN interfaceC534120KqN = messageModelImpl.LIZLLL;
                if (interfaceC534120KqN != null) {
                    interfaceC534120KqN.initMsgCallbackOnPush(messageModelImpl.LIZIZ, from, zBooleanValue);
                }
                this.this$0.LJIIIIZZ(from, false, listener, i);
                return Unit.INSTANCE;
            }
        })) {
            InterfaceC534120KqN interfaceC534120KqN = this.LIZLLL;
            if (interfaceC534120KqN != null) {
                interfaceC534120KqN.onLoading();
                return;
            }
            return;
        }
        this.LJFF = true;
        this.LIZJ.B0(from, z, listener, i);
    }
}

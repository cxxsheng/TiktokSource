package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import X.C0UOY;
import X.C0UP0;
import X.C0UP1;
import X.C0USC;
import X.C14QB;
import X.C14QC;
import X.C14QD;
import X.C1708310uRm;
import X.C1918730zvA;
import X.C1918740zvB;
import X.C1918750zvC;
import X.C1919830zww;
import X.C19899812mn;
import X.C19913012ov;
import X.C1FS1;
import X.C2064507w8;
import X.C20665315my;
import X.C212559180c;
import X.C212602181t;
import X.C212603181u;
import X.C2248631Ct0;
import X.C2301081EvP;
import X.C2324321Frn;
import X.C2324781FsX;
import X.C2325001Fst;
import X.C2325411FtY;
import X.C2325511Fti;
import X.C2325901FuL;
import X.C2325921FuN;
import X.C2325941FuP;
import X.C805502yY;
import X.C959450axw;
import X.InterfaceC2325621Ftt;
import X.InterfaceC2325711Fu2;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.monitor.AssistantStreamRequestListenerManager;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.ExtRequestInfo;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.OP;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.Tag;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class MessageNetImpl {
    public final InterfaceC2325711Fu2 LIZ;
    public final Lazy LIZIZ;
    public Call<TypedInput> LIZJ;
    public InterfaceC2325621Ftt LIZLLL;
    public final C2325511Fti LJ;
    public final TransmitHandler LJFF;

    public final void LJIIIIZZ() {
        this.LJFF.sendEmptyMessage(3);
    }

    public final Gson LJ() {
        return (Gson) this.LIZIZ.getValue();
    }

    public final void LIZIZ() {
        Call<TypedInput> call = this.LIZJ;
        QmiHandler.removeCallbacksAndMessages2(this.LJFF, null);
        this.LIZJ = null;
        this.LIZLLL = null;
        if (call != null) {
            call.cancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003d A[Catch: all -> 0x0078, TryCatch #2 {all -> 0x0078, blocks: (B:3:0x0003, B:5:0x000d, B:7:0x0014, B:9:0x001b, B:19:0x0035, B:21:0x003d, B:22:0x0042, B:25:0x004c, B:27:0x0054, B:28:0x0058, B:30:0x0068, B:32:0x0070, B:23:0x0046, B:13:0x0024), top: B:49:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046 A[Catch: all -> 0x0078, TryCatch #2 {all -> 0x0078, blocks: (B:3:0x0003, B:5:0x000d, B:7:0x0014, B:9:0x001b, B:19:0x0035, B:21:0x003d, B:22:0x0042, B:25:0x004c, B:27:0x0054, B:28:0x0058, B:30:0x0068, B:32:0x0070, B:23:0x0046, B:13:0x0024), top: B:49:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c A[Catch: all -> 0x0078, TryCatch #2 {all -> 0x0078, blocks: (B:3:0x0003, B:5:0x000d, B:7:0x0014, B:9:0x001b, B:19:0x0035, B:21:0x003d, B:22:0x0042, B:25:0x004c, B:27:0x0054, B:28:0x0058, B:30:0x0068, B:32:0x0070, B:23:0x0046, B:13:0x0024), top: B:49:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0068 A[Catch: all -> 0x0078, TryCatch #2 {all -> 0x0078, blocks: (B:3:0x0003, B:5:0x000d, B:7:0x0014, B:9:0x001b, B:19:0x0035, B:21:0x003d, B:22:0x0042, B:25:0x004c, B:27:0x0054, B:28:0x0058, B:30:0x0068, B:32:0x0070, B:23:0x0046, B:13:0x0024), top: B:49:0x0003 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            r9 = this;
            java.lang.String r3 = "unknown"
            r6 = -1
            com.ss.android.ugc.aweme.commerce.sdk.assistant.monitor.AssistantStreamRequestListenerManager r8 = com.ss.android.ugc.aweme.commerce.sdk.assistant.monitor.AssistantStreamRequestListenerManager.LIZ     // Catch: java.lang.Throwable -> L78
            r8.LJIIIIZZ()     // Catch: java.lang.Throwable -> L78
            com.bytedance.retrofit2.Call<com.bytedance.retrofit2.mime.TypedInput> r0 = r9.LIZJ     // Catch: java.lang.Throwable -> L78
            r7 = 0
            if (r0 == 0) goto L30
            com.bytedance.retrofit2.SsResponse r5 = r0.execute()     // Catch: java.lang.Throwable -> L78
            r4 = 0
            if (r5 == 0) goto L31
            boolean r1 = r5.isSuccessful()     // Catch: java.lang.Throwable -> L78
            r0 = 1
            if (r1 != r0) goto L24
            r8.LJIILLIIL()     // Catch: java.lang.Throwable -> L78
            java.lang.String r3 = "success"
            r6 = 0
            goto L35
        L22:
            r5 = move-exception
            goto L7a
        L24:
            int r6 = r5.code()     // Catch: java.lang.Throwable -> L78
            java.lang.String r0 = r5.message()     // Catch: java.lang.Throwable -> L78
            if (r0 == 0) goto L33
            r3 = r0
            goto L35
        L30:
            r5 = r7
        L31:
            r6 = 10001(0x2711, float:1.4014E-41)
        L33:
            java.lang.String r3 = ""
        L35:
            java.lang.String r2 = X.C2322421Foj.LIZ(r5)     // Catch: java.lang.Throwable -> L78
            X.1Fti r1 = r9.LJ     // Catch: java.lang.Throwable -> L78
            if (r2 == 0) goto L46
            java.lang.String r0 = "log_id"
            r1.LIZ(r2, r0)     // Catch: java.lang.Throwable -> L78
        L42:
            r8.LJIILL(r2)     // Catch: java.lang.Throwable -> L78
            goto L4a
        L46:
            r1.getClass()     // Catch: java.lang.Throwable -> L78
            goto L42
        L4a:
            if (r5 == 0) goto L58
            java.lang.Object r0 = r5.body()     // Catch: java.lang.Throwable -> L78
            com.bytedance.retrofit2.mime.TypedInput r0 = (com.bytedance.retrofit2.mime.TypedInput) r0     // Catch: java.lang.Throwable -> L78
            if (r0 == 0) goto L58
            java.io.InputStream r7 = r0.in()     // Catch: java.lang.Throwable -> L78
        L58:
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L78
            java.io.InputStreamReader r0 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L78
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L78
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L78
            java.lang.String r1 = r2.readLine()     // Catch: java.lang.Throwable -> L78
        L66:
            if (r1 == 0) goto Lb9
            java.lang.String r0 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L78
            if (r0 != 0) goto Lb9
            r9.LJII(r1)     // Catch: java.lang.Throwable -> L78
            java.lang.String r1 = r2.readLine()     // Catch: java.lang.Throwable -> L78
            goto L66
        L78:
            r5 = move-exception
            r4 = r6
        L7a:
            java.lang.String r6 = "c.s.a.u.aw.com2.sd.ass1.ne.cha.mes10"
            java.lang.String r2 = "exesen"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r6, r2, r1, r0)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r2 = "MessageNetImpl"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r0 = "error: "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r0 = r5.getMessage()     // Catch: java.lang.Throwable -> Lc2
            r1.append(r0)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lc2
            X.C2324781FsX.LIZ(r2, r0)     // Catch: java.lang.Throwable -> Lc2
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r5)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r2 = r5.getMessage()     // Catch: java.lang.Throwable -> Lc2
            android.os.Message r1 = android.os.Message.obtain()     // Catch: java.lang.Throwable -> Lc2
            r0 = 4
            r1.what = r0     // Catch: java.lang.Throwable -> Lc2
            r1.obj = r2     // Catch: java.lang.Throwable -> Lc2
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = r9.LJFF     // Catch: java.lang.Throwable -> Lc2
            r0.sendMessage(r1)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> Lc4
            r6 = 10000(0x2710, float:1.4013E-41)
        Lb9:
            r9.LJIIIIZZ()
            X.1Fti r0 = r9.LJ
            r0.LIZLLL(r6, r3)
            return
        Lc2:
            r1 = move-exception
            goto Lc7
        Lc4:
            r1 = move-exception
            r4 = 10000(0x2710, float:1.4013E-41)
        Lc7:
            r9.LJIIIIZZ()
            X.1Fti r0 = r9.LJ
            r0.LIZLLL(r4, r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.MessageNetImpl.LIZLLL():void");
    }

    public MessageNetImpl(InterfaceC2325711Fu2 netApi) {
        Intrinsics.checkNotNullParameter(netApi, "netApi");
        this.LIZ = netApi;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(145));
        this.LJ = new C2325511Fti();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.1Fts
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LIZ(message);
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }

            public final void LIZ(Message message) {
                Intrinsics.checkNotNullParameter(message, "message");
                InterfaceC2325621Ftt interfaceC2325621Ftt = this.a.LIZLLL;
                if (interfaceC2325621Ftt == null) {
                    return;
                }
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                boolean z = message.obj instanceof String;
                                interfaceC2325621Ftt.LJFF();
                                return;
                            }
                            return;
                        }
                        AssistantStreamRequestListenerManager.LIZ.LIZJ();
                        this.a.LIZIZ();
                        interfaceC2325621Ftt.LIZJ();
                        return;
                    }
                    interfaceC2325621Ftt.LJIILLIIL();
                    return;
                }
                Object obj = message.obj;
                if (obj instanceof C2248631Ct0) {
                    interfaceC2325621Ftt.LJJIFFI((C2248631Ct0) obj);
                    return;
                }
                if (obj instanceof C0UP1) {
                    C0UP1 c0up1 = (C0UP1) obj;
                    if (c0up1.LIZIZ) {
                        AssistantStreamRequestListenerManager.LIZ.LIZLLL(c0up1.LIZ.LIZ);
                        interfaceC2325621Ftt.LIZLLL(c0up1.LIZ.LIZ);
                        return;
                    } else {
                        AssistantStreamRequestListenerManager.LIZ.LJFF();
                        interfaceC2325621Ftt.LJIJJLI(c0up1.LIZ.LIZ);
                        return;
                    }
                }
                if (obj instanceof C0UOY) {
                    interfaceC2325621Ftt.LJJI(((C0UOY) obj).LIZ);
                    return;
                }
                if (obj instanceof C2325921FuN) {
                    interfaceC2325621Ftt.LJIIIIZZ((C2325921FuN) obj);
                    return;
                }
                if (obj instanceof C14QD) {
                    C14QD c14qd = (C14QD) obj;
                    C19913012ov c19913012ov = c14qd.LJ;
                    if (c19913012ov.LIZ) {
                        interfaceC2325621Ftt.LJIIL(c19913012ov);
                    }
                    String str = c14qd.LIZIZ;
                    if (Intrinsics.areEqual(str, OP.ADD.getValue())) {
                        AssistantStreamRequestListenerManager assistantStreamRequestListenerManager = AssistantStreamRequestListenerManager.LIZ;
                        assistantStreamRequestListenerManager.LIZIZ(c14qd.LIZ);
                        interfaceC2325621Ftt.LIZIZ(c14qd.LIZ);
                        C14QC c14qc = c14qd.LIZJ;
                        if (c14qc != null) {
                            assistantStreamRequestListenerManager.LJIILJJIL(c14qc);
                            interfaceC2325621Ftt.LJI(c14qd.LIZJ);
                        }
                        C1919830zww c1919830zww = c14qd.LIZLLL;
                        if (c1919830zww == null || !c1919830zww.LIZ) {
                            return;
                        }
                        assistantStreamRequestListenerManager.LJ();
                        interfaceC2325621Ftt.LJJ(c14qd.LIZLLL);
                        return;
                    }
                    if (Intrinsics.areEqual(str, OP.REPLACE.getValue())) {
                        AssistantStreamRequestListenerManager assistantStreamRequestListenerManager2 = AssistantStreamRequestListenerManager.LIZ;
                        assistantStreamRequestListenerManager2.LIZ(c14qd.LIZ);
                        interfaceC2325621Ftt.LIZ(c14qd.LIZ);
                        C14QC c14qc2 = c14qd.LIZJ;
                        if (c14qc2 != null) {
                            interfaceC2325621Ftt.LJ(c14qc2);
                        }
                        C1919830zww c1919830zww2 = c14qd.LIZLLL;
                        if (c1919830zww2 == null || !c1919830zww2.LIZ) {
                            return;
                        }
                        assistantStreamRequestListenerManager2.LJ();
                        interfaceC2325621Ftt.LJIIJ(c14qd.LIZLLL);
                        return;
                    }
                    if (!Intrinsics.areEqual(str, OP.REMOVE.getValue())) {
                        return;
                    }
                    interfaceC2325621Ftt.LJIIJJI(c14qd.LIZ);
                    return;
                }
                if (obj instanceof C2325941FuP) {
                    C2325941FuP c2325941FuP = (C2325941FuP) obj;
                    if (c2325941FuP.LIZIZ) {
                        interfaceC2325621Ftt.LJIIIZ(c2325941FuP.LIZ);
                        return;
                    } else {
                        interfaceC2325621Ftt.LJII();
                        return;
                    }
                }
                if (obj instanceof C212603181u) {
                    AssistantStreamRequestListenerManager.LIZ.LJI(obj);
                    interfaceC2325621Ftt.LJIJI((C212603181u) obj);
                    return;
                }
                if (obj instanceof C212602181t) {
                    AssistantStreamRequestListenerManager.LIZ.LJI(obj);
                    interfaceC2325621Ftt.LJIJ((C212602181t) obj);
                } else if (obj instanceof C2301081EvP) {
                    AssistantStreamRequestListenerManager.LIZ.LJIIJJI(obj);
                    interfaceC2325621Ftt.LJIJJ((C2301081EvP) obj);
                } else {
                    if (!(obj instanceof C1918750zvC)) {
                        return;
                    }
                    interfaceC2325621Ftt.LJIIZILJ((C1918750zvC) obj);
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "MessageNetImpl_<init>_handler");
        this.LJFF = transmitHandler;
    }

    public static C2324321Frn LJIIIZ(CardItem cardItem) {
        int iIntValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("data: ");
        sb.append(cardItem.getCardData());
        C2324781FsX.LIZ("card", StringBuilderCache.release(sb));
        String lynxData = cardItem.getLynxData();
        if (lynxData == null) {
            lynxData = cardItem.getCardData();
        }
        if (cardItem.getCardType() != null && lynxData != null) {
            int iIntValue2 = cardItem.getCardType().intValue();
            String searchId = cardItem.getSearchId();
            String cardId = cardItem.getCardId();
            Integer status = cardItem.getStatus();
            if (status != null) {
                iIntValue = status.intValue();
            } else {
                iIntValue = 1;
            }
            return new C2324321Frn(lynxData, iIntValue2, searchId, cardId, iIntValue);
        }
        return null;
    }

    public final void LJII(String str) {
        String msgId;
        List<Patch> patchList;
        Msg msg;
        String msgContent;
        if (str.length() == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceive: [");
        sb.append(str);
        sb.append(']');
        C2324781FsX.LIZ("MessageNetImpl", StringBuilderCache.release(sb));
        try {
            final LLMChatChunkedResponse lLMChatChunkedResponse = (LLMChatChunkedResponse) LJ().fromJson(str, LLMChatChunkedResponse.class);
            if (lLMChatChunkedResponse == null) {
                return;
            }
            this.LJFF.post(new Runnable() { // from class: X.1FBl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AssistantStreamRequestListenerManager.LIZ.LJII(lLMChatChunkedResponse.getEvent());
                }
            });
            C2325511Fti c2325511Fti = this.LJ;
            int statusCode = lLMChatChunkedResponse.getStatusCode();
            String statusMsg = lLMChatChunkedResponse.getStatusMsg();
            c2325511Fti.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            c2325511Fti.LIZIZ = RangesKt___RangesKt.coerceAtLeast(c2325511Fti.LIZIZ, jCurrentTimeMillis - c2325511Fti.LIZ);
            c2325511Fti.LIZ = jCurrentTimeMillis;
            c2325511Fti.LIZJ++;
            if (statusCode != 0) {
                c2325511Fti.LIZLLL = statusCode;
                if (statusMsg == null) {
                    statusMsg = "unknown";
                }
                c2325511Fti.LJ = statusMsg;
            }
            int event = lLMChatChunkedResponse.getEvent();
            if (event != 2) {
                if (event != 3) {
                    if (event != 4) {
                        if (event == 5 && (msg = lLMChatChunkedResponse.getMsg()) != null && (msgContent = msg.getMsgContent()) != null) {
                            C0UOY c0uoy = new C0UOY(msgContent);
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 1;
                            messageObtain.obj = c0uoy;
                            this.LJFF.sendMessage(messageObtain);
                        }
                    } else {
                        C2324781FsX.LIZ("sug", String.valueOf(lLMChatChunkedResponse));
                        List<Sug> sugList = lLMChatChunkedResponse.getSugList();
                        if (sugList != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Sug sug : sugList) {
                                if (sug.getSugId() != null && sug.getContent() != null) {
                                    arrayList.add(new C1708310uRm(sug.getContent(), sug.getSugId()));
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                Message messageObtain2 = Message.obtain();
                                messageObtain2.what = 1;
                                messageObtain2.obj = new C212603181u(arrayList);
                                this.LJFF.sendMessage(messageObtain2);
                            }
                        }
                    }
                } else {
                    MsgContentPatch msgContentPatch = lLMChatChunkedResponse.getMsgContentPatch();
                    if (msgContentPatch != null && (patchList = msgContentPatch.getPatchList()) != null) {
                        Iterator<T> it = patchList.iterator();
                        while (it.hasNext()) {
                            LJFF((Patch) it.next(), lLMChatChunkedResponse.getMsgContentPatch().getMsgId());
                        }
                    }
                }
            } else {
                Msg msg2 = lLMChatChunkedResponse.getMsg();
                if (msg2 != null && (msgId = msg2.getMsgId()) != null) {
                    Message messageObtain3 = Message.obtain();
                    messageObtain3.what = 1;
                    messageObtain3.obj = new C2248631Ct0(msgId, lLMChatChunkedResponse.getMsg().getConversationId());
                    this.LJFF.sendMessage(messageObtain3);
                }
                this.LJFF.post(new Runnable() { // from class: X.1FBk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String intent;
                        AssistantStreamRequestListenerManager assistantStreamRequestListenerManager = AssistantStreamRequestListenerManager.LIZ;
                        Tag tag = lLMChatChunkedResponse.getTag();
                        if (tag != null) {
                            intent = tag.getIntent();
                        } else {
                            intent = null;
                        }
                        assistantStreamRequestListenerManager.LJIIL(intent);
                    }
                });
            }
            this.LJFF.post(new Runnable() { // from class: X.1FBm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AssistantStreamRequestListenerManager.LIZ.LJIIJ(lLMChatChunkedResponse.getEvent());
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.ne.cha.mes10", "orec1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error: ");
            sb2.append(e);
            C2324781FsX.LIZ("MessageNetImpl", StringBuilderCache.release(sb2));
            EnsureManager.ensureNotReachHere(e);
        }
    }

    public final void LJI(String str, String str2) {
        if (Intrinsics.areEqual(str, "add")) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = new C0UP1(new C0UP0(str2), true);
            this.LJFF.sendMessage(messageObtain);
            return;
        }
        if (!Intrinsics.areEqual(str, "replace")) {
            return;
        }
        AssistantStreamRequestListenerManager.LIZ.LJFF();
        Message messageObtain2 = Message.obtain();
        messageObtain2.what = 1;
        messageObtain2.obj = new C0UP1(new C0UP0(str2), false);
        this.LJFF.sendMessage(messageObtain2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LJFF(Patch patch, String str) {
        String field;
        String value;
        C1918730zvA c1918730zvA;
        C1918740zvB c1918740zvBLIZ;
        PatchNextWordValue patchNextWordValue;
        String nextWord;
        C19899812mn c19899812mn;
        C212559180c c212559180cLIZ;
        PatchBaseChatInfo patchBaseChatInfo;
        BaseChatInfo chatInfo;
        C2064507w8 c2064507w8;
        PatchTextValue patchTextValueLIZ;
        String text;
        PatchTextValue patchTextValue;
        String text2;
        PatchCardValue patchCardValue;
        C14QC c14qc;
        C0USC showInfo;
        C959450axw feedbackTag;
        C14QB moreCard;
        ArrayList arrayList;
        List<CardItem> cardList;
        SearchInfo searchInfo;
        String goSearch;
        String searchWord;
        PatchTextStatusValue patchTextStatusValue;
        Integer textStatus;
        PatchTopFlowValue patchTopFlowValue;
        Card card;
        List<CardItem> cardList2;
        CardItem cardItem;
        C2324321Frn c2324321FrnLJIIIZ;
        String op = patch.getOp();
        if (op == null || (field = patch.getField()) == null || (value = patch.getValue()) == null) {
            return;
        }
        int iIntValue = 0;
        String str2 = "";
        switch (field.hashCode()) {
            case -966425128:
                if (field.equals("top_flow") && (patchTopFlowValue = (PatchTopFlowValue) GsonProtectorUtils.fromJson(LJ(), value, PatchTopFlowValue.class)) != null && (card = patchTopFlowValue.getCard()) != null && (cardList2 = card.getCardList()) != null && (cardItem = (CardItem) CollectionsKt___CollectionsKt.firstOrNull((List) cardList2)) != null && (c2324321FrnLJIIIZ = LJIIIZ(cardItem)) != null) {
                    if (Intrinsics.areEqual(op, "add")) {
                        C2325941FuP c2325941FuP = new C2325941FuP(c2324321FrnLJIIIZ, true);
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 1;
                        messageObtain.obj = c2325941FuP;
                        this.LJFF.sendMessage(messageObtain);
                        break;
                    } else if (Intrinsics.areEqual(op, "replace")) {
                        C2325941FuP c2325941FuP2 = new C2325941FuP(c2324321FrnLJIIIZ, false);
                        Message messageObtain2 = Message.obtain();
                        messageObtain2.what = 1;
                        messageObtain2.obj = c2325941FuP2;
                        this.LJFF.sendMessage(messageObtain2);
                        break;
                    }
                }
                break;
            case -688600252:
                if (field.equals("text_status") && (patchTextStatusValue = (PatchTextStatusValue) GsonProtectorUtils.fromJson(LJ(), value, PatchTextStatusValue.class)) != null && (textStatus = patchTextStatusValue.getTextStatus()) != null && textStatus.intValue() == 1) {
                    this.LJFF.sendEmptyMessage(2);
                    break;
                }
                break;
            case -539557659:
                if (field.equals("search_info")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("search_info: ");
                    sb.append(value);
                    C2324781FsX.LIZ("MessageNetImpl", StringBuilderCache.release(sb));
                    ChatMoreData chatMoreData = (ChatMoreData) GsonProtectorUtils.fromJson(LJ(), value, ChatMoreData.class);
                    if (chatMoreData != null && (searchInfo = chatMoreData.getSearchInfo()) != null && (goSearch = searchInfo.getGoSearch()) != null && (searchWord = chatMoreData.getSearchInfo().getSearchWord()) != null) {
                        Message messageObtain3 = Message.obtain();
                        messageObtain3.what = 1;
                        messageObtain3.obj = new C2301081EvP(searchWord, goSearch);
                        this.LJFF.sendMessage(messageObtain3);
                        break;
                    }
                }
                break;
            case 3046160:
                if (field.equals("card") && (patchCardValue = (PatchCardValue) GsonProtectorUtils.fromJson(LJ(), value, PatchCardValue.class)) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("patch: ");
                    sb2.append(patchCardValue);
                    C2324781FsX.LIZ("card", StringBuilderCache.release(sb2));
                    ArrayList arrayList2 = new ArrayList();
                    C19913012ov c19913012ov = new C19913012ov(false);
                    Card card2 = patchCardValue.getCard();
                    if (card2 != null && (cardList = card2.getCardList()) != null) {
                        Iterator<T> it = cardList.iterator();
                        while (it.hasNext()) {
                            C2324321Frn c2324321FrnLJIIIZ2 = LJIIIZ((CardItem) it.next());
                            if (c2324321FrnLJIIIZ2 != null) {
                                arrayList2.add(c2324321FrnLJIIIZ2);
                            }
                        }
                    }
                    Card card3 = patchCardValue.getCard();
                    C1919830zww c1919830zww = null;
                    if (card3 != null && (moreCard = card3.getMoreCard()) != null) {
                        String strLIZJ = moreCard.LIZJ();
                        List<CardItem> listLIZ = moreCard.LIZ();
                        if (listLIZ != null) {
                            arrayList = new ArrayList();
                            Iterator<T> it2 = listLIZ.iterator();
                            while (it2.hasNext()) {
                                C2324321Frn c2324321FrnLJIIIZ3 = LJIIIZ((CardItem) it2.next());
                                if (c2324321FrnLJIIIZ3 != null) {
                                    arrayList.add(c2324321FrnLJIIIZ3);
                                }
                            }
                        } else {
                            arrayList = null;
                        }
                        c14qc = new C14QC(strLIZJ, arrayList, moreCard.LIZIZ());
                    } else {
                        c14qc = null;
                    }
                    Card card4 = patchCardValue.getCard();
                    if (card4 != null && (feedbackTag = card4.getFeedbackTag()) != null) {
                        c1919830zww = new C1919830zww(feedbackTag.LIZIZ());
                    }
                    Card card5 = patchCardValue.getCard();
                    if (card5 != null && (showInfo = card5.getShowInfo()) != null) {
                        c19913012ov = new C19913012ov(showInfo.LIZ());
                    }
                    if (!arrayList2.isEmpty() || c14qc != null || c1919830zww != null) {
                        C14QD c14qd = new C14QD(arrayList2, op, c14qc, c1919830zww, c19913012ov);
                        Message messageObtain4 = Message.obtain();
                        messageObtain4.what = 1;
                        messageObtain4.obj = c14qd;
                        this.LJFF.sendMessage(messageObtain4);
                        break;
                    }
                }
                break;
            case 3556653:
                if (field.equals("text") && (patchTextValue = (PatchTextValue) GsonProtectorUtils.fromJson(LJ(), value, PatchTextValue.class)) != null && (text2 = patchTextValue.getText()) != null) {
                    LJI(op, text2);
                    break;
                }
                break;
            case 104069929:
                if (field.equals("model") && (c2064507w8 = (C2064507w8) GsonProtectorUtils.fromJson(LJ(), value, C2064507w8.class)) != null && (patchTextValueLIZ = c2064507w8.LIZ()) != null && (text = patchTextValueLIZ.getText()) != null) {
                    LJI(op, text);
                    break;
                }
                break;
            case 291590471:
                if (field.equals("base_chat_info") && (patchBaseChatInfo = (PatchBaseChatInfo) GsonProtectorUtils.fromJson(LJ(), value, PatchBaseChatInfo.class)) != null && (chatInfo = patchBaseChatInfo.getChatInfo()) != null) {
                    Message messageObtain5 = Message.obtain();
                    messageObtain5.what = 1;
                    String answerType = chatInfo.getAnswerType();
                    if (answerType == null) {
                        answerType = "";
                    }
                    Integer dataFrom = chatInfo.getDataFrom();
                    if (dataFrom != null) {
                        iIntValue = dataFrom.intValue();
                    }
                    if (str != null || (str = chatInfo.getAnsMsgId()) != null) {
                        str2 = str;
                    }
                    messageObtain5.obj = new C2325921FuN(answerType, iIntValue, str2, chatInfo.getStrategyType());
                    this.LJFF.sendMessage(messageObtain5);
                    break;
                }
                break;
            case 514572749:
                if (field.equals("try_asking") && (c19899812mn = (C19899812mn) GsonProtectorUtils.fromJson(LJ(), value, C19899812mn.class)) != null && (c212559180cLIZ = c19899812mn.LIZ()) != null) {
                    ArrayList arrayList3 = new ArrayList();
                    List<Sug> listLIZIZ = c212559180cLIZ.LIZIZ();
                    if (listLIZIZ != null) {
                        for (Sug sug : listLIZIZ) {
                            if (sug.getContent() != null) {
                                String content = sug.getContent();
                                String sugId = sug.getSugId();
                                if (sugId == null) {
                                    sugId = "";
                                }
                                arrayList3.add(new C1708310uRm(content, sugId));
                            }
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        Message messageObtain6 = Message.obtain();
                        messageObtain6.what = 1;
                        messageObtain6.obj = new C212602181t(c212559180cLIZ.LIZJ(), arrayList3, c212559180cLIZ.LIZ(), c212559180cLIZ.LIZLLL());
                        this.LJFF.sendMessage(messageObtain6);
                        break;
                    }
                }
                break;
            case 1217320150:
                if (field.equals("next_word") && (patchNextWordValue = (PatchNextWordValue) GsonProtectorUtils.fromJson(LJ(), value, PatchNextWordValue.class)) != null && (nextWord = patchNextWordValue.getNextWord()) != null) {
                    C0UOY c0uoy = new C0UOY(nextWord);
                    Message messageObtain7 = Message.obtain();
                    messageObtain7.what = 1;
                    messageObtain7.obj = c0uoy;
                    this.LJFF.sendMessage(messageObtain7);
                    break;
                }
                break;
            case 1993059454:
                if (field.equals("process_info") && (c1918730zvA = (C1918730zvA) GsonProtectorUtils.fromJson(LJ(), value, C1918730zvA.class)) != null && (c1918740zvBLIZ = c1918730zvA.LIZ()) != null) {
                    Message messageObtain8 = Message.obtain();
                    messageObtain8.what = 1;
                    messageObtain8.obj = new C1918750zvC(c1918740zvBLIZ.LIZIZ(), c1918740zvBLIZ.LIZ());
                    this.LJFF.sendMessage(messageObtain8);
                    break;
                }
                break;
        }
    }

    public final void LIZ(C2325001Fst c2325001Fst, String str, String str2) throws JSONException {
        String str3;
        JSONObject jSONObject = new JSONObject();
        if (c2325001Fst != null) {
            str3 = c2325001Fst.LJFF;
        } else {
            str3 = null;
        }
        jSONObject.put("page_name", str3);
        jSONObject.put("session_id", str);
        jSONObject.put("api_name", str2);
        this.LJ.LIZJ(jSONObject);
        AssistantStreamRequestListenerManager.LIZ.LJIILIIL(jSONObject);
    }

    public final void LIZJ(C2325901FuL listener, C2325001Fst c2325001Fst, String sessionId) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (this.LIZJ != null) {
            return;
        }
        AssistantStreamRequestListenerManager.LIZ.LJIIIIZZ();
        this.LJ.LJ();
        LIZ(c2325001Fst, sessionId, "stream_data");
        this.LIZLLL = listener;
        this.LIZJ = this.LIZ.getDynamicStreamData(new C805502yY(null));
        C1FS1.LIZ(new ALambdaS881S0100000_50(this, 191));
    }

    public final void LJIIJ(String msg, String sessionId, C2325001Fst c2325001Fst, JSONObject jSONObject, Map map, C2325411FtY listener) {
        Object objCreateFailure;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZJ != null) {
            return;
        }
        this.LIZLLL = listener;
        Object obj = null;
        try {
            if (c2325001Fst != null) {
                str = c2325001Fst.LIZ;
            } else {
                str = null;
            }
            if (c2325001Fst != null) {
                str2 = c2325001Fst.LIZJ;
                str3 = c2325001Fst.LIZLLL;
            } else {
                str2 = null;
                str3 = null;
            }
            String strLJJIIZ = ToolsKt.LJJIIZ(new LLMChatRequestData(OpType.DEFAULT.getValue(), UUID.randomUUID().toString(), 1, msg, sessionId, str, new ExtRequestInfo(str2, str3)));
            if (strLJJIIZ != null) {
                objCreateFailure = C20665315my.LIZIZ(strLJJIIZ);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ass1.ne.cha.mes10", "sen", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        JSONObject jSONObject2 = (JSONObject) obj;
        if (jSONObject != null && jSONObject2 != null) {
            jSONObject2.put("biz_extra", jSONObject);
        }
        if (map != null && jSONObject2 != null) {
            jSONObject2.put("pass_through_params", new JSONObject(map));
        }
        this.LJ.LJ();
        LIZ(c2325001Fst, sessionId, "stream_chat");
        this.LIZJ = this.LIZ.LIZ(jSONObject2);
        C1FS1.LIZ(new ALambdaS881S0100000_50(this, 192));
    }
}

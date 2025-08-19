package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline;

import X.C1730050v0q;
import X.C20433714qi;
import X.C2385441IJn;
import X.C2385451IJo;
import X.InterfaceC2385471IJq;
import X.InterfaceC534120KqN;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

/* loaded from: classes29.dex */
public interface IInlineManager {
    public static final Companion LIZ = Companion.LIZ;

    String LIZ(String str);

    void LIZIZ(String str, String str2, InterfaceC2385471IJq interfaceC2385471IJq);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<C2385441IJn> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(434));
        public static final Lazy<C2385451IJo> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(435));

        @JvmStatic
        public static C2385451IJo LIZ() {
            return LIZJ.getValue();
        }

        static {
            ((C20433714qi) C1730050v0q.LIZ()).LIZ(new InterfaceC534120KqN() { // from class: X.0Kjq
                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
                    C529980Kjh.LIZ(this, interfaceC534120KqN);
                }

                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
                    C529980Kjh.LIZIZ(this, str, str2, z);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
                public final /* synthetic */ void onAddMessage(int i, Message message) {
                    C529980Kjh.LIZJ(this, i, message);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onClearMessage(String str, boolean z) {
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

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onLoadNewer(List list, boolean z) {
                    C529980Kjh.LJII(this, list, z);
                }

                @Override // X.InterfaceC534120KqN
                public final /* synthetic */ void onLoadOlder(List list) {
                    C529980Kjh.LJIIIIZZ(this, list);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onLoadOlder(List list, boolean z) {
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
                public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
                    C529980Kjh.LJIILLIIL(this, message, z);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
                    C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
                }

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
                public final /* synthetic */ void onUpdateMessage(List list, int i) {
                    C529980Kjh.LJIJ(this, list, i);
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

                @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
                public final void onSendMessage(int i, final Message message, SendMsgMetrics sendMsgMetrics) {
                    C529980Kjh.LJIILL(this, i, message, sendMsgMetrics);
                    if (message != null && message.getMsgStatus() == 2) {
                        if (message.getMsgType() != 27 && message.getMsgType() != 30) {
                            return;
                        }
                        ImThreadManager.LIZ().execute(new Runnable() { // from class: X.0Kjv
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void run() {
                                /*
                                    r3 = this;
                                    com.bytedance.im.core.model.Message r0 = r1
                                    com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = X.C576640Mcl.LIZ(r0)
                                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent
                                    if (r0 == 0) goto L3d
                                    com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent) r1
                                    java.lang.String r0 = r1.getInlinePic()
                                    if (r0 == 0) goto L54
                                    java.lang.String r0 = r1.getInlinePic()
                                    boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
                                    if (r0 == 0) goto L54
                                L1c:
                                    r1 = 1
                                L1d:
                                    X.0LpS r2 = X.C1866710yZG.LIZLLL()
                                    X.0y7D r2 = (X.C1849320y7D) r2
                                    java.lang.String r0 = "is_success"
                                    r2.LJIL(r1, r0)
                                    com.bytedance.im.core.model.Message r0 = r1
                                    int r1 = r0.getMsgType()
                                    java.lang.String r0 = "msg_type"
                                    r2.LJIL(r1, r0)
                                    java.util.Map r1 = r2.builder()
                                    java.lang.String r0 = "im_inline_generation"
                                    X.C1866710yZG.LJFF(r0, r1)
                                    return
                                L3d:
                                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent
                                    if (r0 == 0) goto L54
                                    com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent) r1
                                    java.lang.String r0 = r1.getInlinePic()
                                    if (r0 == 0) goto L54
                                    java.lang.String r0 = r1.getInlinePic()
                                    boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
                                    if (r0 == 0) goto L54
                                    goto L1c
                                L54:
                                    r1 = 0
                                    goto L1d
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC530120Kjv.run():void");
                            }
                        });
                    }
                }
            });
        }
    }
}

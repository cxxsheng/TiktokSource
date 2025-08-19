package com.ss.android.ugc.aweme.im.utils.awemereplay;

import X.C1705520uNH;
import X.C1708260uRh;
import X.C1708790uSY;
import X.C1723450uqC;
import X.C1731290v2q;
import X.C1732790v5G;
import X.C1733090v5k;
import X.C1754270vdu;
import X.C20456814uR;
import X.InterfaceC1714660uc1;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.ABIMDetailMsgReplyFixSetting;
import com.ss.android.ugc.aweme.im.abtest.ABImAwemeReplyEmojiExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeReplyEmojiListViewModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class AwemeReplyEmojiListViewModel extends ViewModel {
    public static final Lazy<Integer> k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(624));
    public long b;
    public volatile long h;
    public volatile long i;
    public volatile long j;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(735));
    public final Set<Long> c = new LinkedHashSet();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(736));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(737));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(288));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(289));

    public final NextLiveData<C1708260uRh> bl1() {
        return (NextLiveData) this.a.getValue();
    }

    public final void el1() {
        bl1().setValue(null);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        if (ABIMDetailMsgReplyFixSetting.LIZ()) {
            EventBusWrapper.unregister(this);
        }
    }

    public AwemeReplyEmojiListViewModel() {
        if (ABIMDetailMsgReplyFixSetting.LIZ()) {
            EventBusWrapper.register(this);
        }
    }

    public final boolean Zk1(long j) {
        if (this.c.contains(Long.valueOf(j))) {
            return false;
        }
        this.c.add(Long.valueOf(j));
        return true;
    }

    public final boolean cl1(Message message) {
        long j;
        C1708260uRh value = bl1().getValue();
        if (value != null) {
            j = value.LIZIZ;
        } else {
            j = Long.MIN_VALUE;
        }
        if (j < message.getOrderIndex()) {
            return true;
        }
        return false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDetailEmojiReplyEvent(C1708790uSY event) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        Long l = event.LIZ;
        C1708260uRh value = bl1().getValue();
        if (value != null) {
            lValueOf = Long.valueOf(value.LIZ);
        } else {
            lValueOf = null;
        }
        if (Intrinsics.areEqual(l, lValueOf)) {
            bl1().setValue(null);
        }
    }

    public static boolean al1(Message message) {
        boolean z;
        ImBulletViewContent imBulletViewContent;
        if (message.getMsgType() != 8 && message.getMsgType() != 77 && message.getMsgType() != 168) {
            if (message.getMsgType() == 110) {
                Object contentObj = message.getContentObj();
                if (contentObj == null && (contentObj = C1754270vdu.LIZIZ().LJLIL(message, true)) == null) {
                    z = true;
                } else {
                    z = contentObj instanceof ImBulletViewContent;
                }
                if (!z) {
                    contentObj = null;
                }
                if (!(contentObj instanceof ImBulletViewContent) || (imBulletViewContent = (ImBulletViewContent) contentObj) == null || !imBulletViewContent.isBulletAwemeMedia()) {
                }
            }
            return false;
        }
        return true;
    }

    public static void gl1(boolean z, SessionInfo sessionInfo) {
        String str;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        if (conversationLJII == null) {
            return;
        }
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        ConversationExtKt.LLLII(conversationLJII, "key_send_status", str, false);
    }

    public static void Yk1(Message msg, Observer observer) {
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!al1(msg)) {
            observer.onChanged(null);
            return;
        }
        Lazy lazy = AwemeFastEmojiDataManager.LIZ;
        boolean zLIZIZ = ABImAwemeReplyEmojiExp.LIZIZ();
        if (C20456814uR.LIZIZ(msg)) {
            str = "im_group";
        } else {
            str = "im";
        }
        AwemeFastEmojiDataManager.LIZJ(new C1733090v5k(msg, zLIZIZ, str, msg.getConversationId(), false, false, CameraPositionSearchWaitTime.DEFAULT), new ALambdaS918S0100000_34(observer, (Observer<InfoOtherResponse>) 894));
    }

    public final void dl1(ListLogicApi listApi, final SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(listApi, "listApi");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (!C1705520uNH.LIZIZ(sessionInfo)) {
            return;
        }
        hl1(this, listApi.getMessageList(), false, sessionInfo);
        listApi.registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0uJM
            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoadOlderMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoading() {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onUpdateMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void onSendMessage(Message message) {
                if (message == null) {
                    return;
                }
                AwemeReplyEmojiListViewModel awemeReplyEmojiListViewModel = this.a;
                SessionInfo sessionInfo2 = sessionInfo;
                awemeReplyEmojiListViewModel.getClass();
                AwemeReplyEmojiListViewModel.gl1(true, sessionInfo2);
            }

            @Override // X.InterfaceC1714660uc1
            public final void onDelMessage(Message message) {
                C1708260uRh value;
                if (message == null) {
                    return;
                }
                this.a.getClass();
                if (AwemeReplyEmojiListViewModel.al1(message) && (value = this.a.bl1().getValue()) != null && message.getMsgId() == value.LIZ) {
                    this.a.bl1().setValue(null);
                }
            }

            @Override // X.InterfaceC1714660uc1
            public final void onRecallMessage(Message message) {
                C1708260uRh value;
                if (message == null) {
                    return;
                }
                this.a.getClass();
                if (AwemeReplyEmojiListViewModel.al1(message) && (value = this.a.bl1().getValue()) != null && message.getMsgId() == value.LIZ) {
                    this.a.bl1().setValue(null);
                }
            }

            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String from) {
                Intrinsics.checkNotNullParameter(from, "from");
                AwemeReplyEmojiListViewModel.hl1(this.a, list, false, sessionInfo);
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                AwemeReplyEmojiListViewModel.hl1(this.a, list, true, sessionInfo);
                if (list == null) {
                    return;
                }
                Iterator<Message> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next().isSelf()) {
                        AwemeReplyEmojiListViewModel awemeReplyEmojiListViewModel = this.a;
                        SessionInfo sessionInfo2 = sessionInfo;
                        awemeReplyEmojiListViewModel.getClass();
                        AwemeReplyEmojiListViewModel.gl1(true, sessionInfo2);
                        return;
                    }
                }
            }
        }, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098 A[EDGE_INSN: B:58:0x0098->B:37:0x0098 BREAK  A[LOOP:1: B:30:0x006e->B:60:0x006e], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fl1(java.util.List<com.bytedance.im.core.model.Message> r10, int r11, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r12) throws java.lang.NumberFormatException {
        /*
            r9 = this;
            java.lang.String r0 = "messages"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "sessionInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r0 = 4
            r8 = 0
            r3 = 1
            if (r11 != r0) goto Ld4
            r2 = 1
        L10:
            r1 = 0
            r0 = 8
            if (r11 != r0) goto Ld9
            r6 = 1
        L16:
            r4 = 0
            if (r2 != 0) goto L60
            if (r1 != 0) goto L60
            if (r6 != 0) goto L60
            if (r11 == 0) goto L24
            if (r11 == r3) goto L24
            r0 = 2
            if (r11 != r0) goto L5f
        L24:
            java.util.Iterator r2 = r10.iterator()
        L28:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L3c
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            boolean r0 = r0.isSelf()
            if (r0 == 0) goto L28
            r4 = r1
        L3c:
            com.bytedance.im.core.model.Message r4 = (com.bytedance.im.core.model.Message) r4
            if (r4 == 0) goto L5f
            kotlin.Lazy r0 = r9.g
            java.lang.Object r2 = r0.getValue()
            java.util.Set r2 = (java.util.Set) r2
            long r0 = r4.getMsgId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.add(r0)
            long r2 = r9.j
            long r0 = r4.getOrderIndex()
            long r0 = java.lang.Math.max(r2, r0)
            r9.j = r0
        L5f:
            return
        L60:
            long r2 = r9.i
            r0 = 0
            int r5 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r5 == 0) goto L6a
            if (r6 == 0) goto La9
        L6a:
            java.util.Iterator r7 = r10.iterator()
        L6e:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L98
            java.lang.Object r6 = r7.next()
            r3 = r6
            com.bytedance.im.core.model.Message r3 = (com.bytedance.im.core.model.Message) r3
            boolean r2 = r3.isSelf()
            if (r2 == 0) goto L6e
            kotlin.Lazy r2 = r9.g
            java.lang.Object r5 = r2.getValue()
            java.util.Set r5 = (java.util.Set) r5
            long r2 = r3.getMsgId()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            boolean r2 = r5.contains(r2)
            if (r2 != 0) goto L6e
            r4 = r6
        L98:
            com.bytedance.im.core.model.Message r4 = (com.bytedance.im.core.model.Message) r4
            if (r4 == 0) goto La9
            long r2 = r9.i
            long r4 = r4.getOrderIndex()
            long r2 = java.lang.Math.max(r2, r4)
            r9.i = r2
            r8 = 1
        La9:
            long r3 = r9.h
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 != 0) goto L5f
            if (r8 == 0) goto L5f
            X.14qf r3 = X.C1723450uqC.LIZ()
            java.lang.String r2 = r12.getConversationId()
            com.bytedance.im.core.model.Conversation r3 = r3.LJII(r2)
            if (r3 == 0) goto Lcb
            java.lang.String r2 = "key_max_self_message_index"
            java.lang.String r2 = r3.getLocalKV(r2)
            if (r2 == 0) goto Lcb
            long r0 = java.lang.Long.parseLong(r2)
        Lcb:
            long r2 = r9.i
            long r0 = java.lang.Math.max(r0, r2)
            r9.h = r0
            return
        Ld4:
            r2 = 0
            r0 = 5
            if (r11 != r0) goto L10
            r1 = 1
        Ld9:
            r6 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeReplyEmojiListViewModel.fl1(java.util.List, int, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo):void");
    }

    public static void hl1(AwemeReplyEmojiListViewModel awemeReplyEmojiListViewModel, List list, boolean z, SessionInfo sessionInfo) {
        String str;
        Conversation conversationLJII;
        awemeReplyEmojiListViewModel.getClass();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Message message = (Message) it.next();
                if (al1(message)) {
                    if (((Boolean) awemeReplyEmojiListViewModel.e.getValue()).booleanValue() && message.getOrderIndex() <= awemeReplyEmojiListViewModel.h) {
                        return;
                    }
                    if (message.getIndex() <= awemeReplyEmojiListViewModel.b && (conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId())) != null && Intrinsics.areEqual(conversationLJII.getLocalKV("key_send_status"), ProfileManager.VERSION)) {
                        return;
                    }
                    if (AwemeFastEmojiDataManager.LIZ(message) && !message.isRecalled() && !message.isDeleted() && !CommonExtKt.LJJJLL(message) && !C1731290v2q.LJIIL(message) && !message.isSelf()) {
                        if (!C1732790v5G.LJIIIIZZ(message) || !awemeReplyEmojiListViewModel.cl1(message) || Intrinsics.areEqual(message.getLocalExt().get("has_emoji_reply"), ProfileManager.VERSION)) {
                            return;
                        }
                        if (z) {
                            awemeReplyEmojiListViewModel.el1();
                        }
                        boolean zLIZIZ = ABImAwemeReplyEmojiExp.LIZIZ();
                        if (C20456814uR.LIZIZ(message)) {
                            str = "im_group";
                        } else {
                            str = "im";
                        }
                        AwemeFastEmojiDataManager.LIZJ(new C1733090v5k(message, zLIZIZ, str, message.getConversationId(), false, z, 72), new ALambdaS257S0300000_34(awemeReplyEmojiListViewModel, message, sessionInfo, 35));
                        return;
                    }
                }
            }
        }
    }
}

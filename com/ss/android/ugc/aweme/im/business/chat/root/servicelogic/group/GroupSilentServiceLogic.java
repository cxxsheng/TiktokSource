package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.C0K1B;
import X.C1710280uUx;
import X.C1711310uWc;
import X.C1723450uqC;
import X.C1754620veT;
import X.InterfaceC1710110uUg;
import X.InterfaceC1728110uxi;
import android.content.res.Resources;
import android.os.CountDownTimer;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMEnterChatServiceLogicOptExp;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public class GroupSilentServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final SessionInfo c;
    public final ReadOnlyProperty d;
    public final MutableLiveData<C1711310uWc> e;
    public ConversationModelImpl f;
    public long g;
    public final Lazy h;
    public final C1710280uUx i;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void observerDataAfterBootFinish() {
        LJIJJ();
    }

    public String LJIIZILJ() {
        return this.c.getConversationId();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final boolean needFirstFrameOpt() {
        return IMEnterChatServiceLogicOptExp.LIZ();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupSilentServiceLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        j = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        CountDownTimer countDownTimer = (CountDownTimer) this.h.getValue();
        if (countDownTimer != null) {
            CallbackContextCarrier.captureAndSet(countDownTimer);
        }
        countDownTimer.start();
        LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onCreateOpt() {
        super.onCreateOpt();
        CountDownTimer countDownTimer = (CountDownTimer) this.h.getValue();
        if (countDownTimer != null) {
            CallbackContextCarrier.captureAndSet(countDownTimer);
        }
        countDownTimer.start();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        ((CountDownTimer) this.h.getValue()).cancel();
        ConversationModelImpl conversationModelImpl = this.f;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        super.onResume();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(LJIIZILJ());
        if (conversationLJII != null) {
            LJIILLIIL(conversationLJII);
        }
    }

    public void LJIJJ() {
        ((ConversationInfoServiceLogic) this.d.getValue(this, j[0])).h.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K1B(new ALambdaS918S0100000_34(this, 685)));
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(this.c.getConversationId());
        this.f = conversationModelImplLIZ;
        conversationModelImplLIZ.LJFF(this.i);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIJ() {
        /*
            r7 = this;
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r7.LJIIZILJ()
            com.bytedance.im.core.model.Conversation r2 = r1.LJII(r0)
            java.lang.String r6 = ""
            if (r2 != 0) goto L11
            return r6
        L11:
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r2.getCoreInfo()
            if (r0 == 0) goto L5a
            int r1 = r0.getSilent()
            com.bytedance.im.core.proto.BlockStatus r0 = com.bytedance.im.core.proto.BlockStatus.BLOCK
            int r0 = r0.getValue()
            if (r1 != r0) goto L5a
            r0 = 1
        L24:
            r4 = 0
            if (r0 == 0) goto L4c
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r2.getCoreInfo()
            if (r0 == 0) goto L4c
            int r0 = r0.getSilentNormalOnly()
            if (r0 != 0) goto L4c
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r2.getCoreInfo()
            if (r0 == 0) goto L57
            long r2 = r0.getSilentUtilTime()
        L3e:
            X.0vSB r0 = X.C1745330vPU.LIZ()
            long r0 = r0.LIZ()
            long r2 = r2 - r0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L5c
            return r6
        L4c:
            com.bytedance.im.core.model.Member r0 = r2.getMember()
            if (r0 == 0) goto L57
            long r2 = r0.getSilentUtilTime()
            goto L3e
        L57:
            r2 = 0
            goto L3e
        L5a:
            r0 = 0
            goto L24
        L5c:
            java.lang.String r2 = com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils.getMonthDayHourMinuteStr(r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "你被禁言到"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSilentServiceLogic.LJIJ():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIJI() {
        /*
            r2 = this;
            X.14qf r1 = X.C1723450uqC.LIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r2.c
            java.lang.String r0 = r0.getConversationId()
            com.bytedance.im.core.model.Conversation r1 = r1.LJII(r0)
            if (r1 != 0) goto L13
            java.lang.String r0 = ""
            return r0
        L13:
            com.bytedance.im.core.model.Member r0 = r1.getMember()
            boolean r0 = X.C1711230uWU.LIZ(r0)
            if (r0 == 0) goto L22
            java.lang.String r0 = r2.LJIJ()
            return r0
        L22:
            com.bytedance.im.core.proto.SpeakPermissionMode r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJLIIL(r1)
            if (r0 == 0) goto L4b
            int[] r1 = X.C1711210uWS.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L47
            r0 = 2
            if (r1 != r0) goto L4b
            r1 = 2131839705(0x7f114ad9, float:1.931267E38)
        L39:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            java.lang.String r1 = r0.getString(r1)
            java.lang.String r0 = "let(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L47:
            r1 = 2131839704(0x7f114ad8, float:1.9312667E38)
            goto L39
        L4b:
            r1 = 2131837080(0x7f114098, float:1.9307345E38)
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSilentServiceLogic.LJIJI():java.lang.String");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0uUx] */
    public GroupSilentServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
        this.e = new MutableLiveData<>();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 686));
        this.i = new InterfaceC1710110uUg() { // from class: X.0uUx
            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ int getSortSeq() {
                return 0;
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onAddMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onCreateConversation(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onLoadMember2(String str, List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onPreloadMember(Map map) {
                IConversationObserver.CC.$default$onPreloadMember(this, map);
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

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
                IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateMembers(List list) {
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
                IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onDissolveConversation(Conversation conversation) throws Resources.NotFoundException {
                int i;
                if (conversation != null && conversation.isDissolved() && C1838840xqJ.LIZIZ.LIZJ().LJ(conversation)) {
                    MutableLiveData<C1711310uWc> mutableLiveData = this.a.e;
                    Resources resources = C1740710vI2.LIZJ().getResources();
                    if (ConversationExtKt.LLILL(conversation)) {
                        i = R.string.__res_0x7f11423e;
                    } else {
                        i = R.string.__res_0x7f11423d;
                    }
                    String string = resources.getString(i);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    mutableLiveData.postValue(new C1711310uWc(true, string));
                }
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onLeaveConversation(Conversation conversation) throws Resources.NotFoundException {
                if (conversation != null && !conversation.isMember()) {
                    MutableLiveData<C1711310uWc> mutableLiveData = this.a.e;
                    String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11424b);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    mutableLiveData.postValue(new C1711310uWc(true, string));
                }
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateConversation(Conversation conversation, int i) throws Resources.NotFoundException {
                int i2;
                if (conversation != null && conversation.isDissolved() && C1838840xqJ.LIZIZ.LIZJ().LJ(conversation)) {
                    MutableLiveData<C1711310uWc> mutableLiveData = this.a.e;
                    Resources resources = C1740710vI2.LIZJ().getResources();
                    if (ConversationExtKt.LLILL(conversation)) {
                        i2 = R.string.__res_0x7f11423e;
                    } else {
                        i2 = R.string.__res_0x7f11423d;
                    }
                    String string = resources.getString(i2);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    mutableLiveData.postValue(new C1711310uWc(true, string));
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(com.bytedance.im.core.model.Conversation r7) {
        /*
            r6 = this;
            long r2 = java.lang.System.currentTimeMillis()
            X.0vSB r0 = X.C1745330vPU.LIZ()
            long r0 = r0.LIZ()
            long r2 = r2 + r0
            if (r7 == 0) goto L79
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r7.getCoreInfo()
            if (r0 == 0) goto L6e
            int r1 = r0.getSilent()
            com.bytedance.im.core.proto.BlockStatus r0 = com.bytedance.im.core.proto.BlockStatus.BLOCK
            int r0 = r0.getValue()
            if (r1 != r0) goto L6e
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r7.getCoreInfo()
            if (r0 == 0) goto L6e
            int r0 = r0.getSilentNormalOnly()
            if (r0 != 0) goto L6e
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r7.getCoreInfo()
            if (r0 == 0) goto L79
            long r0 = r0.getSilentUtilTime()
        L37:
            long r0 = r0 - r2
            r6.g = r0
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            if (r7 == 0) goto L6c
            com.bytedance.im.core.model.Member r0 = r7.getMember()
            if (r0 == 0) goto L6c
            long r0 = r0.getSilentUtilTime()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L4e:
            r5.append(r0)
            java.lang.String r4 = ", "
            r5.append(r4)
            long r0 = r6.g
            r5.append(r0)
            r5.append(r4)
            r5.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            r6.LJIILLIIL(r7)
            return
        L6c:
            r0 = 0
            goto L4e
        L6e:
            com.bytedance.im.core.model.Member r0 = r7.getMember()
            if (r0 == 0) goto L79
            long r0 = r0.getSilentUtilTime()
            goto L37
        L79:
            r0 = 0
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSilentServiceLogic.LJIJJLI(com.bytedance.im.core.model.Conversation):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIILLIIL(com.bytedance.im.core.model.Conversation r16) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupSilentServiceLogic.LJIILLIIL(com.bytedance.im.core.model.Conversation):void");
    }
}

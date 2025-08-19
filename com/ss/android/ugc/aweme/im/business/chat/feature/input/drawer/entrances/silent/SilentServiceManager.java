package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent;

import X.C0K0J;
import X.C1710290uUy;
import X.C1710510uVK;
import X.C1711230uWU;
import X.C1711310uWc;
import X.C1723450uqC;
import X.C1754620veT;
import X.InterfaceC1710110uUg;
import android.content.res.Resources;
import android.os.CountDownTimer;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class SilentServiceManager implements DI, ByteXGenericLifecycleObserver {
    public final InjectionAware a;
    public final LifecycleOwner b;
    public final SessionInfo c;
    public final MutableLiveData<C1711310uWc> d;
    public ConversationModelImpl e;
    public long f;
    public final Lazy g;
    public final C1710290uUy h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a;
    }

    public String LIZJ() {
        return this.c.getConversationId();
    }

    public void LJFF() {
        String strLIZJ = LIZJ();
        if (strLIZJ != null) {
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(strLIZJ);
            this.e = conversationModelImplLIZ;
            conversationModelImplLIZ.LJFF(this.h);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        ((CountDownTimer) this.g.getValue()).cancel();
        ConversationModelImpl conversationModelImpl = this.e;
        if (conversationModelImpl != null) {
            conversationModelImpl.LJIIL();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(LIZJ());
        if (conversationLJII != null) {
            LIZIZ(conversationLJII);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        Member member;
        MutableLiveData<C1711310uWc> mutableLiveData = this.d;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(LIZJ());
        if (conversationLJII != null) {
            member = conversationLJII.getMember();
        } else {
            member = null;
        }
        mutableLiveData.setValue(new C1711310uWc(C1711230uWU.LIZLLL(member), LJ()));
        CountDownTimer countDownTimer = (CountDownTimer) this.g.getValue();
        if (countDownTimer != null) {
            CallbackContextCarrier.captureAndSet(countDownTimer);
        }
        countDownTimer.start();
        LJFF();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZLLL() {
        /*
            r7 = this;
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r7.LIZJ()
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.SilentServiceManager.LIZLLL():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJ() {
        /*
            r2 = this;
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r2.LIZJ()
            com.bytedance.im.core.model.Conversation r1 = r1.LJII(r0)
            if (r1 != 0) goto L11
            java.lang.String r0 = ""
            return r0
        L11:
            com.bytedance.im.core.model.Member r0 = r1.getMember()
            boolean r0 = X.C1711230uWU.LIZ(r0)
            if (r0 == 0) goto L20
            java.lang.String r0 = r2.LIZLLL()
            return r0
        L20:
            com.bytedance.im.core.proto.SpeakPermissionMode r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJLIIL(r1)
            if (r0 == 0) goto L49
            int[] r1 = X.C1711200uWR.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L45
            r0 = 2
            if (r1 != r0) goto L49
            r1 = 2131839705(0x7f114ad9, float:1.931267E38)
        L37:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            java.lang.String r1 = r0.getString(r1)
            java.lang.String r0 = "let(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L45:
            r1 = 2131839704(0x7f114ad8, float:1.9312667E38)
            goto L37
        L49:
            r1 = 2131837080(0x7f114098, float:1.9307345E38)
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.SilentServiceManager.LJ():java.lang.String");
    }

    public final void LIZ(ConversationInfoServiceLogic conversationInfoServiceLogic) {
        Intrinsics.checkNotNullParameter(conversationInfoServiceLogic, "conversationInfoServiceLogic");
        MutableLiveData<C1710510uVK> mutableLiveData = conversationInfoServiceLogic.h;
        if (mutableLiveData != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0J(new ALambdaS918S0100000_34(this, 301)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.bytedance.im.core.model.Conversation r7) {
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
            r6.f = r0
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
            long r0 = r6.f
            r5.append(r0)
            r5.append(r4)
            r5.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            r6.LIZIZ(r7)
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.SilentServiceManager.LJI(com.bytedance.im.core.model.Conversation):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZIZ(com.bytedance.im.core.model.Conversation r16) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.SilentServiceManager.LIZIZ(com.bytedance.im.core.model.Conversation):void");
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0uUy] */
    public SilentServiceManager(InjectionAware injectionAware, LifecycleOwner lifecycle) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = injectionAware;
        this.b = lifecycle;
        this.c = (SessionInfo) injectionAware.get(SessionInfo.class, null);
        this.d = new MutableLiveData<>();
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 280));
        this.h = new InterfaceC1710110uUg() { // from class: X.0uUy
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
                    MutableLiveData<C1711310uWc> mutableLiveData = this.a.d;
                    Resources resources = C1740710vI2.LIZJ().getResources();
                    if (ConversationExtKt.LLILL(conversation)) {
                        i = R.string.__res_0x7f11423e;
                    } else {
                        i = R.string.__res_0x7f11423d;
                    }
                    String string = resources.getString(i);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    mutableLiveData.setValue(new C1711310uWc(true, string));
                }
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onLeaveConversation(Conversation conversation) throws Resources.NotFoundException {
                if (conversation != null && !conversation.isMember()) {
                    MutableLiveData<C1711310uWc> mutableLiveData = this.a.d;
                    String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11424b);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    mutableLiveData.setValue(new C1711310uWc(true, string));
                }
            }

            @Override // com.bytedance.im.core.model.IConversationObserver
            public final void onUpdateConversation(Conversation conversation, int i) throws Resources.NotFoundException {
                int i2;
                if (conversation != null && conversation.isDissolved() && C1838840xqJ.LIZIZ.LIZJ().LJ(conversation)) {
                    MutableLiveData<C1711310uWc> mutableLiveData = this.a.d;
                    Resources resources = C1740710vI2.LIZJ().getResources();
                    if (ConversationExtKt.LLILL(conversation)) {
                        i2 = R.string.__res_0x7f11423e;
                    } else {
                        i2 = R.string.__res_0x7f11423d;
                    }
                    String string = resources.getString(i2);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    mutableLiveData.setValue(new C1711310uWc(true, string));
                }
            }
        };
    }
}

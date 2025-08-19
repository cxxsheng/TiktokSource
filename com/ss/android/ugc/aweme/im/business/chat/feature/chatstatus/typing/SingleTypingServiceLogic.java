package com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.typing;

import X.C1723400uq7;
import X.InterfaceC1714660uc1;
import X.InterfaceC1717710ugw;
import X.InterfaceC1728110uxi;
import X.InterfaceC1734660v8H;
import X.InterfaceC1751380vZF;
import Y.AObjectS171S0100000_34;
import android.text.Editable;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.UserChatStateManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.typing.SingleTypingServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IInputFuncCompatible;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioTextStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class SingleTypingServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final SessionInfo c;
    public final SingleSessionInfo d;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;
    public final ReadOnlyProperty g;
    public final ReadOnlyProperty h;
    public final ReadOnlyProperty i;
    public final ReadOnlyProperty j;
    public final ReadOnlyProperty k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10456m;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        int i = UserChatStateManager.a;
    }

    public final C1723400uq7 LJIILLIIL() {
        return (C1723400uq7) this.f10456m.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onStop() {
        super.onStop();
        C1723400uq7 c1723400uq7LJIILLIIL = LJIILLIIL();
        c1723400uq7LJIILLIIL.d = false;
        QmiHandler.removeMessages2(c1723400uq7LJIILLIIL.e, 1);
        int i = UserChatStateManager.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleTypingServiceLogic.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleTypingServiceLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleTypingServiceLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SingleTypingServiceLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SingleTypingServiceLogic.class, "audioLogicApi", "getAudioLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/audio/api/AudioLogicApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SingleTypingServiceLogic.class, "userInfoServiceLogic", "getUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(SingleTypingServiceLogic.class, "enterChatServiceLogic", "getEnterChatServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsEnterChatRequestServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl7);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ReadOnlyProperty readOnlyProperty = this.i;
        KProperty<?>[] kPropertyArr = n;
        ((AudioLogicApi) readOnlyProperty.getValue(this, kPropertyArr[4])).addCallback(new InterfaceC1751380vZF() { // from class: X.0uvG
            @Override // X.InterfaceC1751380vZF
            public final void LIZJ(AudioPlayStatus status, C1751290vZ6 info) {
                Intrinsics.checkNotNullParameter(status, "status");
                Intrinsics.checkNotNullParameter(info, "info");
            }

            @Override // X.InterfaceC1751380vZF
            public final boolean LIZLLL(AudioTextStatus status, String str) {
                Intrinsics.checkNotNullParameter(status, "status");
                return false;
            }

            /* JADX WARN: Code restructure failed: missing block: B:33:0x0078, code lost:
            
                if (r0 == false) goto L45;
             */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x00a0, code lost:
            
                if (r0.contains(r2) != false) goto L45;
             */
            @Override // X.InterfaceC1751380vZF
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus r8, X.C1751630vZe r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "status"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r0 = "info"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus r0 = com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus.RECORD_START
                    r4 = 3
                    if (r8 != r0) goto La9
                    com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.typing.SingleTypingServiceLogic r0 = r7.LIZ
                    com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r0.d
                    com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r0.getFromUser()
                    r6 = 1
                    if (r0 == 0) goto La5
                    java.lang.String r1 = r0.getUid()
                    if (r1 == 0) goto La5
                    java.lang.String r0 = X.C0FQE.LIZ()
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto La5
                    com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.typing.SingleTypingServiceLogic r0 = r7.LIZ
                    com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r0.d
                    com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r0.getFromUser()
                    r5 = 2
                    if (r0 == 0) goto La5
                    int r0 = r0.getFollowStatus()
                    if (r0 != r5) goto La5
                    com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.typing.SingleTypingServiceLogic r0 = r7.LIZ
                    com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r0.d
                    com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r0.getFromUser()
                    r3 = 0
                    if (r0 == 0) goto La3
                    java.lang.String r2 = r0.getSecUid()
                L4a:
                    com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.typing.SingleTypingServiceLogic r0 = r7.LIZ
                    com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r0.d
                    com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r0.getFromUser()
                    if (r0 == 0) goto L58
                    java.lang.String r3 = r0.getUid()
                L58:
                    int r0 = com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.UserChatStateManager.a
                    if (r2 == 0) goto La5
                    if (r3 == 0) goto La5
                    int r1 = com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.UserChatStateManager.a
                    if (r1 == 0) goto L7a
                    if (r1 == r6) goto L7a
                    if (r1 == r5) goto L98
                    if (r1 == r4) goto L8f
                    r0 = 4
                    if (r1 == r0) goto La5
                    r0 = 5
                    if (r1 != r0) goto L7a
                    com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
                    X.0yAl r0 = r0.getFriends()
                    boolean r0 = r0.LJIIZILJ(r3)
                L78:
                    if (r0 == 0) goto La5
                L7a:
                    com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.typing.SingleTypingServiceLogic r0 = r7.LIZ
                    com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r0.d
                    java.lang.String r1 = r0.getConversationId()
                    com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.typing.SingleTypingServiceLogic r0 = r7.LIZ
                    com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r0.d
                    X.C1748700vUv.LJIIZILJ(r0)
                    java.lang.String r0 = "newConversationId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    return
                L8f:
                    java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.UserChatStateManager.c
                    if (r0 == 0) goto La5
                    boolean r0 = r0.contains(r2)
                    goto L78
                L98:
                    java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.UserChatStateManager.b
                    if (r0 == 0) goto L7a
                    boolean r0 = r0.contains(r2)
                    if (r0 != 0) goto La5
                    goto L7a
                La3:
                    r2 = r3
                    goto L4a
                La5:
                    com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.UserChatStateManager.LIZ()
                    return
                La9:
                    com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.typing.SingleTypingServiceLogic r2 = r7.LIZ
                    kotlin.properties.ReadOnlyProperty r1 = r2.h
                    kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.typing.SingleTypingServiceLogic.n
                    r0 = r0[r4]
                    java.lang.Object r0 = r1.getValue(r2, r0)
                    com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi r0 = (com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi) r0
                    r0.getPanelType()
                    int r0 = com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.UserChatStateManager.a
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1726590uvG.LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus, X.0vZe):void");
            }
        });
        ((PanelApi) this.h.getValue(this, kPropertyArr[3])).addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0uq4
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                boolean z;
                C1723400uq7 c1723400uq7LJIILLIIL = this.a.LJIILLIIL();
                c1723400uq7LJIILLIIL.getClass();
                if (i != -1) {
                    z = true;
                } else {
                    z = false;
                }
                c1723400uq7LJIILLIIL.c = z;
                if (z) {
                    c1723400uq7LJIILLIIL.LIZ();
                }
                SingleTypingServiceLogic singleTypingServiceLogic = this.a;
                ((PanelApi) singleTypingServiceLogic.h.getValue(singleTypingServiceLogic, SingleTypingServiceLogic.n[3])).getPanelType();
                int i2 = UserChatStateManager.a;
            }
        });
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.c.getChatType()))) {
            ((IInputFuncCompatible) this.f.getValue(this, kPropertyArr[1])).addTextChangeListener(new InterfaceC1717710ugw() { // from class: X.0uq2
                @Override // X.InterfaceC1717710ugw
                public final boolean Ye() {
                    return false;
                }

                @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // X.InterfaceC1717710ugw
                /* renamed from: if */
                public final void mo21if() {
                }

                @Override // X.InterfaceC1717710ugw
                public final boolean wL() {
                    return true;
                }

                @Override // X.InterfaceC1717710ugw
                public final String wj() {
                    return "SingleTypingServiceLogic";
                }

                @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    SingleTypingServiceLogic singleTypingServiceLogic = this.a;
                    ((PanelApi) singleTypingServiceLogic.h.getValue(singleTypingServiceLogic, SingleTypingServiceLogic.n[3])).getPanelType();
                    int i = UserChatStateManager.a;
                }

                @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    C1723400uq7 c1723400uq7LJIILLIIL = this.a.LJIILLIIL();
                    SingleTypingServiceLogic singleTypingServiceLogic = this.a;
                    c1723400uq7LJIILLIIL.LIZIZ(((IInputFuncCompatible) singleTypingServiceLogic.f.getValue(singleTypingServiceLogic, SingleTypingServiceLogic.n[1])).isSendClear());
                }
            });
        } else {
            ((IInputFuncCompatible) this.e.getValue(this, kPropertyArr[0])).addTextChangeListener(new InterfaceC1717710ugw() { // from class: X.0uq3
                @Override // X.InterfaceC1717710ugw
                public final boolean Ye() {
                    return false;
                }

                @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // X.InterfaceC1717710ugw
                /* renamed from: if */
                public final void mo21if() {
                }

                @Override // X.InterfaceC1717710ugw
                public final boolean wL() {
                    return true;
                }

                @Override // X.InterfaceC1717710ugw
                public final String wj() {
                    return "SingleTypingServiceLogic";
                }

                @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    SingleTypingServiceLogic singleTypingServiceLogic = this.a;
                    ((PanelApi) singleTypingServiceLogic.h.getValue(singleTypingServiceLogic, SingleTypingServiceLogic.n[3])).getPanelType();
                    int i = UserChatStateManager.a;
                }

                @Override // X.InterfaceC1717710ugw, android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    C1723400uq7 c1723400uq7LJIILLIIL = this.a.LJIILLIIL();
                    SingleTypingServiceLogic singleTypingServiceLogic = this.a;
                    c1723400uq7LJIILLIIL.LIZIZ(((IInputFuncCompatible) singleTypingServiceLogic.e.getValue(singleTypingServiceLogic, SingleTypingServiceLogic.n[0])).isSendClear());
                }
            });
        }
        ((ListLogicApi) this.g.getValue(this, kPropertyArr[2])).registerMessageListener(new InterfaceC1714660uc1() { // from class: X.0uq0
            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onDelMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void onLoadOlderMessage(List<Message> list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onLoading() {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onRecallMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessage(Message message) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
            }

            @Override // X.InterfaceC1714660uc1
            public final /* synthetic */ void onUpdateMessage(List list) {
            }

            @Override // X.InterfaceC1714660uc1
            public final void newMessageArrive(List<Message> list, int i) {
                this.a.LJIILLIIL().LIZ();
            }

            @Override // X.InterfaceC1714660uc1
            public final void queryMessage(List<Message> list, String str) {
                this.a.LJIILLIIL().LIZ();
            }
        }, false);
        ((AbsUserInfoServiceLogic) this.j.getValue(this, kPropertyArr[5])).LJIJ().LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new Observer() { // from class: X.0uq5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                IMUser iMUser = (IMUser) obj;
                if (iMUser != null) {
                    iMUser.getUid();
                }
                int i = UserChatStateManager.a;
            }
        });
        ((AbsEnterChatRequestServiceLogic) this.k.getValue(this, kPropertyArr[6])).LJIIZILJ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 22));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleTypingServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.c = sessionInfo;
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        this.d = (SingleSessionInfo) sessionInfo;
        this.e = getInjectionAware().LJIIIZ(this, InputApi.class, null);
        this.f = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.g = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.h = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.i = getInjectionAware().LJIIIZ(this, AudioLogicApi.class, null);
        this.j = getInjectionAware().LJIIIZ(this, AbsUserInfoServiceLogic.class, null);
        this.k = getInjectionAware().LJIIIZ(this, AbsEnterChatRequestServiceLogic.class, null);
        this.f10456m = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 224));
    }
}

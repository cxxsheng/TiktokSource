package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer;

import X.C1717490uga;
import X.C1720620uld;
import X.C1723450uqC;
import android.text.Editable;
import android.text.TextWatcher;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.sendmsg.SendMsgServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS447S0000000_34;
import kotlin.jvm.internal.ALambdaS153S0400000_34;
import kotlin.jvm.internal.ALambdaS47S0001000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class InputDrawerLogic extends NestedRipsLogic<C1717490uga> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public AlbumQuickSendApi albumQuickSendApi;
    public final Lazy enableAddPanelAddExchangePath$delegate;
    public final InputPanelParams inputPanelParams;
    public final ReadOnlyProperty mSendMsgServiceLogic$delegate;
    public final SessionInfo mSessionInfo;
    public final ReadOnlyProperty panelApi$delegate;
    public final ReadOnlyProperty refMsgApi$delegate;
    public String setTextFrom;
    public final List<TextWatcher> textChangedListeners;

    public final String getSetTextFrom() {
        return this.setTextFrom;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
    }

    private final Map<String, String> getMessageBubbleExt() {
        return ChatBubbleHelper.LJIIIZ();
    }

    private final SendMsgServiceLogic getMSendMsgServiceLogic() {
        return (SendMsgServiceLogic) this.mSendMsgServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final RefMsgApi getRefMsgApi() {
        return (RefMsgApi) this.refMsgApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final boolean getEnableAddPanelAddExchangePath() {
        return ((Boolean) this.enableAddPanelAddExchangePath$delegate.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        this.textChangedListeners.clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InputDrawerLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InputDrawerLogic.class, "refMsgApi", "getRefMsgApi()Lcom/ss/android/ugc/aweme/im/business/refmsgpage/RefMsgApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InputDrawerLogic.class, "mSendMsgServiceLogic", "getMSendMsgServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/sendmsg/SendMsgServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void setSetTextFrom(String str) {
        this.setTextFrom = str;
    }

    public final void changeCurInput(int i) {
        setState(new ALambdaS47S0001000_34(i, 0));
    }

    public final void setSelectedChannel(int i) {
        getState();
        setState(new ALambdaS47S0001000_34(i, 2));
    }

    public final void addTextChangeListener(TextWatcher listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.textChangedListeners.contains(listener)) {
            return;
        }
        this.textChangedListeners.add(listener);
    }

    public final void panelChanged(int i) {
        setState(new ALambdaS47S0001000_34(i, 1)).LIZ(AFLambdaS447S0000000_34.get$arr$(1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputDrawerLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.refMsgApi$delegate = getInjectionAware().LJIIIZ(this, RefMsgApi.class, null);
        this.mSendMsgServiceLogic$delegate = getInjectionAware().LJI(this, SendMsgServiceLogic.class, null);
        this.mSessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.textChangedListeners = new ArrayList();
        this.inputPanelParams = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        this.enableAddPanelAddExchangePath$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 274));
    }

    public final void trySaveCurInputValue(int i) {
        if (CommonExtKt.LJJIFFI(this.mSessionInfo)) {
            IMModuleTag iMModuleTag = IMModuleTag.InputDrawer;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("curInput is ");
            sb.append(i);
            sb.append(", chatType is ");
            sb.append(this.mSessionInfo.getChatType());
            sb.append(", isGroupOwnerEnterprised");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.mSessionInfo.getConversationId());
        if (conversationLJII != null) {
            IMModuleTag iMModuleTag2 = IMModuleTag.InputDrawer;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("save curInput is ");
            sb2.append(i);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            C1720620uld.LIZJ(conversationLJII, "key_chat_input_status", String.valueOf(i));
        }
    }

    public final void afterTextChanged(Editable editable, Function0<Unit> function0, Function0<Unit> function02) {
        if (IMExperienceOpt.LIZ(10) && Intrinsics.areEqual(this.setTextFrom, "init_draft")) {
            if (function0 != null) {
                function0.invoke();
            }
            setState(new ALambdaS918S0100000_34(editable, 250));
            if (function02 != null) {
                function02.invoke();
                return;
            }
            return;
        }
        ThreadExtensionKt.postOnUiThread(new ALambdaS153S0400000_34((Function0) function0, (Function0<Unit>) this, (InputDrawerLogic) function02, (Function0<Unit>) editable, (Editable) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSendMessageBtnClick(final android.text.Editable r13, final java.util.List<X.C1717130ug0> r14, final X.C1717210ug8 r15, final X.C1717200ug7 r16, final X.C1717220ug9 r17, boolean r18) {
        /*
            r12 = this;
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.InputDrawer
            java.lang.String r0 = "onSendMessageBtnClick"
            r4 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r4)
            r7 = r13
            if (r7 != 0) goto Lc
            return
        Lc:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r12.mSessionInfo
            java.lang.String r0 = r0.getConversationId()
            boolean r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.onceSee.TextOnceViewHelper.LIZLLL(r0)
            r3 = 0
            if (r0 == 0) goto La5
            java.lang.String r0 = r7.toString()
            int r5 = X.C522410KUa.LIZIZ(r3, r0)
            if (r5 <= 0) goto L33
            com.bytedance.commerce.base.context.ApplicationUtil r0 = com.bytedance.commerce.base.context.ApplicationUtil.INSTANCE
            android.app.Application r2 = r0.getApplication()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r12.mSessionInfo
            java.lang.String r1 = r0.getConversationId()
            r0 = 1
            X.C1717190ug6.LIZIZ(r2, r5, r0, r1)
        L33:
            com.ss.android.ugc.aweme.im.business.chat.feature.input.sendmsg.SendMsgServiceLogic r6 = r12.getMSendMsgServiceLogic()
            if (r6 == 0) goto L9f
            java.util.Map r11 = r12.getMessageBubbleExt()
            java.lang.String r0 = "sendMsgExt"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r6.getInjectionAware()
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r5 = r1.get(r0, r4)
            android.content.Context r5 = (android.content.Context) r5
            r4 = r16
            if (r4 == 0) goto La0
            com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.ComponentInfo r0 = r4.LIZ()
            if (r0 == 0) goto La0
            com.ss.android.ugc.aweme.im.sdk.chat.model.Range r1 = r4.LIZIZ()
            if (r1 == 0) goto L8a
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            int r0 = r1.getFrom()
            java.lang.CharSequence r0 = r7.subSequence(r3, r0)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            int r1 = r1.getTo()
            int r0 = r7.length()
            java.lang.CharSequence r0 = r7.subSequence(r1, r0)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            if (r3 != 0) goto L8e
        L8a:
            java.lang.String r3 = r7.toString()
        L8e:
            X.1Gq8 r0 = new X.1Gq8
            com.ss.android.ugc.aweme.im.business.chat.feature.input.sendmsg.SendMsgServiceLogic$sendMessage$1 r2 = new com.ss.android.ugc.aweme.im.business.chat.feature.input.sendmsg.SendMsgServiceLogic$sendMessage$1
            r10 = r17
            r9 = r15
            r8 = r14
            r2.<init>()
            r0.<init>(r5, r2)
            r0.sendMsg()
        L9f:
            return
        La0:
            java.lang.String r3 = r7.toString()
            goto L8e
        La5:
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r12.mSessionInfo
            java.lang.String r0 = r0.getConversationId()
            boolean r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.onceSee.TextOnceViewHelper.LIZJ(r0)
            if (r0 == 0) goto L33
            java.lang.String r0 = r7.toString()
            int r2 = X.C522410KUa.LIZIZ(r3, r0)
            if (r2 <= 0) goto L33
            com.bytedance.commerce.base.context.ApplicationUtil r0 = com.bytedance.commerce.base.context.ApplicationUtil.INSTANCE
            android.app.Application r1 = r0.getApplication()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r12.mSessionInfo
            java.lang.String r0 = r0.getConversationId()
            X.C1717190ug6.LIZIZ(r1, r2, r3, r0)
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerLogic.onSendMessageBtnClick(android.text.Editable, java.util.List, X.0ug8, X.0ug7, X.0ug9, boolean):void");
    }
}

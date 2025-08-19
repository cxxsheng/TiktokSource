package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.birthday;

import X.C1712950uZG;
import X.C1713040uZP;
import X.C1721670unK;
import X.C1723450uqC;
import X.C1754050vdY;
import X.C1754620veT;
import X.C20433414qf;
import X.InterfaceC1702290uI4;
import X.InterfaceC1734660v8H;
import Y.ACallableS421S0100000_34;
import Y.AContinuationS679S0100000_34;
import android.view.View;
import bolts.Task;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.birthday.BirthdayLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class BirthdayLogic extends PriorityLogic<C1712950uZG> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public int curPanelType;
    public boolean hasSayHelloEmoji;
    public final Lazy messageHandle$delegate;
    public final ReadOnlyProperty panelApi$delegate;
    public final SingleSessionInfo sessionInfo;

    public final SingleSessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        requestToHide();
    }

    private final InterfaceC1702290uI4 getMessageHandle() {
        return (InterfaceC1702290uI4) this.messageHandle$delegate.getValue();
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final void observePanelChange() {
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0uZF
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                BirthdayLogic birthdayLogic = this.a;
                birthdayLogic.curPanelType = i;
                if (i == -1 && birthdayLogic.hasSayHelloEmoji) {
                    birthdayLogic.requestToShow();
                } else {
                    birthdayLogic.requestToHide();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS392S0000000_34.get$arr$(55));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        setState(AFLambdaS392S0000000_34.get$arr$(56));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BirthdayLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onBootFinished() {
        super.onBootFinished();
        if (!C1713040uZP.LIZ(this.sessionInfo)) {
            return;
        }
        Task.call(new ACallableS421S0100000_34(this, 21), ThreadPoolHelper.getIOExecutor()).continueWith(new AContinuationS679S0100000_34(this, 16), Task.UI_THREAD_EXECUTOR);
    }

    public final void closeEmoji() {
        String conversationId;
        String uid;
        IMUser fromUser;
        requestToHide();
        this.hasSayHelloEmoji = false;
        SingleSessionInfo singleSessionInfo = this.sessionInfo;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        if (singleSessionInfo != null) {
            conversationId = singleSessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII != null) {
            Map<String, String> localExt = conversationLJII.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            localExt.put("a:s_awe_birthday_emoji_closed", String.valueOf(System.currentTimeMillis()));
            conversationLJII.setLocalExt(localExt);
            String conversationId2 = conversationLJII.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            C1754620veT.LIZ(conversationId2).LJJ(localExt, null);
            IMLog2.LJIIJ(IMModuleTag.BIRTHDAY, "markClosed, clear birthday emoji cache", null);
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            if (singleSessionInfo == null || (fromUser = singleSessionInfo.getFromUser()) == null || (uid = fromUser.getUid()) == null) {
                uid = "";
            }
            c1754050vdYLJ.LJJLJ(uid, new ArrayList());
        }
    }

    public final void bindEmojisInner(List<? extends Emoji> list) {
        if (list == null) {
            return;
        }
        setState(new ALambdaS918S0100000_34(list, (List<C1721670unK>) 213));
        this.hasSayHelloEmoji = true;
        observePanelChange();
        if (this.curPanelType == -1 && this.hasSayHelloEmoji) {
            requestToShow();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BirthdayLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.curPanelType = -1;
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.messageHandle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 245));
        Object obj = getInjectionAware().get(SessionInfo.class, null);
        this.sessionInfo = obj instanceof SingleSessionInfo ? (SingleSessionInfo) obj : null;
    }
}

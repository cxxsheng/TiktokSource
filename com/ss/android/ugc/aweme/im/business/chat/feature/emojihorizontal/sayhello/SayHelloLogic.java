package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.sayhello;

import X.AbstractC1714740uc9;
import X.C0MP3;
import X.C1713000uZL;
import X.C1713030uZO;
import X.C1713040uZP;
import X.C3258018b;
import X.C575770MbM;
import X.InterfaceC1702290uI4;
import X.InterfaceC1734660v8H;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ABIMBirthdayEmoji;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.sayhello.SayHelloLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import java.util.Iterator;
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
public final class SayHelloLogic extends PriorityLogic<C1713000uZL> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1713030uZO Companion;
    public int curPanelType;
    public boolean hasSayHelloMsg;
    public final Lazy messageHandle$delegate;
    public final Lazy messageModel$delegate;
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

    private final AbstractC1714740uc9 getMessageModel() {
        return (AbstractC1714740uc9) this.messageModel$delegate.getValue();
    }

    private final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final void observePanelChange() {
        getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0uZN
            @Override // X.InterfaceC1734660v8H
            public final /* synthetic */ void resetToTextPanel() {
            }

            @Override // X.InterfaceC1734660v8H
            public final void onPanelChange(int i, View view) {
                SayHelloLogic sayHelloLogic = this.a;
                sayHelloLogic.curPanelType = i;
                if (i == -1 && sayHelloLogic.hasSayHelloMsg) {
                    sayHelloLogic.requestToShow();
                } else {
                    sayHelloLogic.requestToHide();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS392S0000000_34.get$arr$(63));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        setState(AFLambdaS392S0000000_34.get$arr$(64));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0uZO] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SayHelloLogic.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Object() { // from class: X.0uZO
        };
    }

    private final boolean hasMessageMySelfSend() {
        if (C575770MbM.LIZ()) {
            InterfaceC1702290uI4 messageHandle = getMessageHandle();
            if (messageHandle == null) {
                return false;
            }
            return messageHandle.LIZIZ();
        }
        InterfaceC1702290uI4 messageHandle2 = getMessageHandle();
        if (messageHandle2 == null) {
            return false;
        }
        return messageHandle2.LJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onBootFinished() {
        AbstractC1714740uc9 messageModel;
        Object next;
        SayHelloContent sayHelloContent;
        Integer pos;
        super.onBootFinished();
        if ((!ABIMBirthdayEmoji.LIZ() || !C1713040uZP.LIZ(this.sessionInfo)) && (messageModel = getMessageModel()) != null) {
            Iterator<T> it = messageModel.LIZLLL().iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            } while (((Message) next).getMsgType() != 15);
            Message message = (Message) next;
            if (message == null || hasMessageMySelfSend()) {
                return;
            }
            T t2 = new C0MP3(message).LIZIZ;
            if ((t2 instanceof SayHelloContent) && (sayHelloContent = (SayHelloContent) t2) != null && (pos = sayHelloContent.getPos()) != null && pos.intValue() == 1 && !C3258018b.LIZ) {
                setState(new ALambdaS918S0100000_34(message, 230));
                this.hasSayHelloMsg = true;
                observePanelChange();
                if (this.curPanelType == -1 && this.hasSayHelloMsg) {
                    requestToShow();
                }
            }
        }
    }

    public final void closeEmoji(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        requestToHide();
        this.hasSayHelloMsg = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SayHelloLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.curPanelType = -1;
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.messageHandle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 254));
        this.messageModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 255));
        Object obj = getInjectionAware().get(SessionInfo.class, null);
        this.sessionInfo = obj instanceof SingleSessionInfo ? (SingleSessionInfo) obj : null;
    }
}

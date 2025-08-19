package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sayhello;

import X.AbstractC1712810uZ2;
import X.C05I4;
import X.C0G0D;
import X.C0MQ2;
import X.C2234501CQz;
import X.C308130Bvk;
import X.C575770MbM;
import X.InterfaceC1702290uI4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.sayhello.SayHelloNewDelegate;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class SayHelloCellUI extends AbsCellUI<SayHelloState> implements Observer<ChatRoomState> {
    public AbstractC1712810uZ2 delegate;
    public final Lazy messageHandle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 359));
    public Message preMessage;
    public SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    public final AbstractC1712810uZ2 getDelegate() {
        return this.delegate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final InterfaceC1702290uI4 getMessageHandle() {
        return (InterfaceC1702290uI4) this.messageHandle$delegate.getValue();
    }

    public final boolean getShowSayHello() {
        IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getExperimentService().LJJJ();
        return true;
    }

    public final boolean hasMessageMySelfSend() {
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

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI(this);
        }
    }

    public final void setDelegate(AbstractC1712810uZ2 abstractC1712810uZ2) {
        this.delegate = abstractC1712810uZ2;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState chatRoomState) {
        InterceptTouchLinearLayout interceptTouchLinearLayout;
        boolean z;
        View mMyView = getMMyView();
        if ((mMyView instanceof InterceptTouchLinearLayout) && (interceptTouchLinearLayout = (InterceptTouchLinearLayout) mMyView) != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchLinearLayout.setIntercept(z);
        }
    }

    @Subscribe
    public final void onDeleteMessage(C0MQ2 event) {
        AbstractC1712810uZ2 abstractC1712810uZ2;
        Intrinsics.checkNotNullParameter(event, "event");
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo != null && sessionInfo.isSameConversation(event.LIZ) && (abstractC1712810uZ2 = this.delegate) != null) {
            abstractC1712810uZ2.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19a9, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    public boolean validateAndCreateDelegate(Message message, SayHelloContent sayHelloContent) {
        boolean z;
        boolean z2;
        boolean zHasMessageMySelfSend = hasMessageMySelfSend();
        if (message == null || sayHelloContent == null || !getShowSayHello() || zHasMessageMySelfSend) {
            return false;
        }
        List<Emoji> emojiList = sayHelloContent.getEmojiList(message);
        List<Emoji> jokerEmojiList = sayHelloContent.getJokerEmojiList(message);
        if (emojiList != null && !emojiList.isEmpty() && C0G0D.LIZ(emojiList).size() >= 3) {
            z = true;
        } else {
            z = false;
        }
        if (jokerEmojiList != null && !jokerEmojiList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean z3 = !z2;
        if (!z) {
            if (!z3) {
                return false;
            }
        } else {
            if (!z3 && z) {
                AbstractC1712810uZ2 abstractC1712810uZ2 = this.delegate;
                if (!(abstractC1712810uZ2 instanceof C308130Bvk)) {
                    if (abstractC1712810uZ2 != null) {
                        abstractC1712810uZ2.LIZJ(false);
                    }
                    this.delegate = new C308130Bvk(getItemView());
                }
            }
            return true;
        }
        AbstractC1712810uZ2 abstractC1712810uZ22 = this.delegate;
        if (!(abstractC1712810uZ22 instanceof SayHelloNewDelegate)) {
            if (abstractC1712810uZ22 != null) {
                abstractC1712810uZ22.LIZJ(false);
            }
            this.delegate = new SayHelloNewDelegate(getItemView());
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((SayHelloState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(SayHelloState state, int i, List<? extends Object> payloads) {
        View view;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message message = state.getMessage();
        if (message == null) {
            return;
        }
        this.sessionInfo = state.getSessionInfo();
        this.preMessage = state.getPreMessage();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(this);
        }
        SayHelloContent content = state.getContent();
        if (content != null) {
            if (!validateAndCreateDelegate(message, content)) {
                getMMyView().setVisibility(8);
                Object parent = getMMyView().getParent();
                if ((parent instanceof FrameLayout) && (view = (View) parent) != null) {
                    view.setVisibility(8);
                    ViewExtensionFunctionsKt.setMargin(view, 0, 0, 0, 0);
                    return;
                }
                return;
            }
            AbstractC1712810uZ2 abstractC1712810uZ2 = this.delegate;
            if (abstractC1712810uZ2 != null) {
                abstractC1712810uZ2.LJIIIIZZ = this.sessionInfo;
                abstractC1712810uZ2.LIZ(message, this.preMessage, content, i);
            }
        }
    }
}

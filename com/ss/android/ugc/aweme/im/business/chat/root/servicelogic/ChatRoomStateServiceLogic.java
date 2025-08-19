package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C0LCA;
import X.C1709040uSx;
import X.InterfaceC1728110uxi;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.IMPetAIMsgPublishExp;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class ChatRoomStateServiceLogic extends RipsServiceLogic {
    public final SessionInfo c;
    public final MutableLiveData<ChatRoomState> d;
    public final MutableLiveData<String> e;
    public final MutableLiveData<String> f;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        ChatRoomState chatRoomState;
        super.onCreate();
        MutableLiveData<ChatRoomState> mutableLiveData = this.d;
        if (this.c.getSelectMsgType() == 1) {
            chatRoomState = ChatRoomState.REPORT;
        } else {
            chatRoomState = ChatRoomState.NORMAL;
        }
        mutableLiveData.setValue(chatRoomState);
        EventBusWrapper.register(this);
    }

    public final void LJIJJLI(Observer<ChatRoomState> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.d.removeObserver(observer);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onHidden(boolean z) {
        super.onHidden(z);
        if (z) {
            LJIIZILJ(ChatRoomState.NORMAL, null, "long_click_panel");
        }
    }

    public final void LJIILLIIL(Observer<ChatRoomState> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.d.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), observer);
    }

    public final boolean LJIJI(ChatRoomState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.d.getValue() == state) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRoomStateServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = new MutableLiveData<>(ChatRoomState.NORMAL);
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onGroupMsgPublishEvent(C0LCA event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, this.c.getConversationId()) && this.d.getValue() == ChatRoomState.MULTI_CHOOSE) {
            LJIIZILJ(ChatRoomState.NORMAL, null, "long_click_panel");
        }
    }

    public final boolean LJIJJ(Message message) {
        if (message != null && this.d.getValue() == ChatRoomState.MULTI_CHOOSE && Intrinsics.areEqual(this.e.getValue(), "msg_publish") && this.c.isSingleChat() && !this.c.isFormatChat()) {
            if (C1709040uSx.LJIILL(message)) {
                if (!C1709040uSx.LJFF(message)) {
                    return true;
                }
            } else if (!message.isSelfStrictly()) {
                return true;
            }
            if (message.getCreatedAt() < IMPetAIMsgPublishExp.LIZLLL) {
                return true;
            }
        }
        return false;
    }

    public final void LJIIZILJ(ChatRoomState state, String str, String scene) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.f.setValue(scene);
        this.e.setValue(str);
        this.d.setValue(state);
    }
}

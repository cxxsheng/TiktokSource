package com.ss.android.ugc.aweme.im.business.chat.feature.stranger.strangerbar;

import X.C0FF8;
import X.C1710510uVK;
import X.C1719030uj4;
import X.C1720150uks;
import X.C1720180ukv;
import X.C1720200ukx;
import X.C1720210uky;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C192100ho;
import X.C198300io;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.ActionBarApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class StrangerBarLogic extends BasicRipsLogic<C1720150uks> implements StrangerBarApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty actionBarApi$delegate;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public Observer<C1710510uVK> conversationUpdateLiveData;
    public final Conversation mConversation;
    public final SessionInfo mSessionInfo;
    public final MutableLiveData<Boolean> strangerBarData;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.stranger.strangerbar.StrangerBarApi
    public MutableLiveData<Boolean> getStrangerBarData() {
        return this.strangerBarData;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final ActionBarApi getActionBarApi() {
        return (ActionBarApi) this.actionBarApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        show();
        registerFollowStatus();
        registerConversationChange();
        EventBusWrapper.register(this);
    }

    private final void registerFollowStatus() {
        PlatformAbility.LIZIZ.getAwemeUser().LJIIIZ((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 53));
    }

    public final void clickConfirm() {
        setUIShowOrHide(false);
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            ConversationExtKt.LLLIIII(conversation, "has_accepted_opposite_message", ProfileManager.VERSION, null);
        }
        logEvent("confirm");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StrangerBarLogic.class, "actionBarApi", "getActionBarApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/actionbar/ActionBarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StrangerBarLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    private final void registerConversationChange() {
        Conversation conversation;
        C1720210uky c1720210uky = C1720200ukx.LIZ;
        if (!C1720200ukx.LIZIZ) {
            return;
        }
        Conversation conversation2 = this.mConversation;
        if (conversation2 == null || conversation2.isTemp() || ((conversation = this.mConversation) != null && conversation.isWaitingInfo())) {
            MutableLiveData<C1710510uVK> mutableLiveData = getConversationInfoServiceLogic().h;
            LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null);
            AObjectS171S0100000_34 aObjectS171S0100000_34 = new AObjectS171S0100000_34(this, 52);
            this.conversationUpdateLiveData = aObjectS171S0100000_34;
            mutableLiveData.observe(lifecycleOwner, aObjectS171S0100000_34);
        }
    }

    public final void clickBlock() {
        String strLJIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://im/conversation_block?conversation_id=");
        sb.append(this.mSessionInfo.getConversationId());
        sb.append("&user_id=");
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            strLJIL = ConversationExtKt.LJIL(conversation);
        } else {
            strLJIL = null;
        }
        sb.append(strLJIL);
        sb.append("&enter_from=message_chat&enter_method=stranger_message_confirm_notify");
        C1726060uuP.LIZJ(StringBuilderCache.release(sb), "chat_room", "smart_router");
        logEvent("block");
    }

    public final void clickDelete() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://im/conversation_delete?conversation_id=");
        sb.append(this.mSessionInfo.getConversationId());
        sb.append("&enter_from=message_chat&enter_method=stranger_message_confirm_notify");
        C1726060uuP.LIZJ(StringBuilderCache.release(sb), "chat_room", "smart_router");
        logEvent("delete");
    }

    public final void clickReject() {
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            ConversationExtKt.LLLIIII(conversation, "is_garbage_conv", ProfileManager.VERSION, new IRequestListener<Conversation>() { // from class: X.0ukt
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation2) {
                    ChatRoomActivity chatRoomActivity;
                    DuxToast.showText(C1740710vI2.LIZJ(), R.string.__res_0x7f114b57);
                    Object obj = this.a.getInjectionAware().get(Context.class, null);
                    if ((obj instanceof ChatRoomActivity) && (chatRoomActivity = (ChatRoomActivity) obj) != null) {
                        chatRoomActivity.finish();
                    }
                }
            });
        }
        logEvent("reject");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "message_chat");
        c1849320y7D.LJJIFFI("enter_method", "stranger_message_confirm_notify");
        C1866710yZG.LJFF("drop_message_into_spam", c1849320y7D.builder());
    }

    public final void show() {
        if (C1719030uj4.LIZJ(this.mConversation, this.mSessionInfo)) {
            getStrangerBarData().setValue(Boolean.TRUE);
            postState(AFLambdaS392S0000000_34.get$arr$(112));
            logEvent("show");
        } else {
            if (!C192100ho.LIZ) {
                return;
            }
            if (C198300io.LIZ) {
                postState(AFLambdaS392S0000000_34.get$arr$(113));
            }
            getStrangerBarData().setValue(Boolean.FALSE);
        }
    }

    public final boolean checkFollowStatus(FollowStatus followStatus) {
        if (followStatus.getFollowStatus() == 1 || followStatus.getFollowStatus() == 4) {
            return true;
        }
        return false;
    }

    public final void setUIShowOrHide(boolean z) {
        getStrangerBarData().postValue(Boolean.valueOf(z));
        postState(new ALambdaS41S0010000_34(z, 9));
    }

    public final void logEvent(String eventType) {
        String strLJIL;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("event_type", eventType);
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            strLJIL = ConversationExtKt.LJIL(conversation);
        } else {
            strLJIL = null;
        }
        c1849320y7D.LJJIFFI("to_user_id", strLJIL);
        C1866710yZG.LJFF("stranger_message_confirm_notify", c1849320y7D.builder());
    }

    @Subscribe
    public final void onRefreshEvent(C1720180ukv event) {
        String strLJIL;
        Intrinsics.checkNotNullParameter(event, "event");
        C0FF8 c0ff8 = new C0FF8();
        Conversation conversation = this.mConversation;
        String strLJIJ = null;
        if (conversation != null) {
            strLJIL = ConversationExtKt.LJIL(conversation);
        } else {
            strLJIL = null;
        }
        c0ff8.LIZ.LIZ = strLJIL;
        Conversation conversation2 = this.mConversation;
        if (conversation2 != null) {
            strLJIJ = ConversationExtKt.LJIJ(conversation2);
        }
        c0ff8.LIZ.LIZIZ = strLJIJ;
        c0ff8.LIZ.LJ = "BlockUserRoute";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS918S0100000_34(this, 437));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrangerBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.actionBarApi$delegate = getInjectionAware().LJI(this, ActionBarApi.class, null);
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.mSessionInfo = sessionInfo;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        this.mConversation = conversationLJII;
        this.strangerBarData = new MutableLiveData<>(Boolean.valueOf(C1719030uj4.LIZJ(conversationLJII, sessionInfo)));
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
    }
}

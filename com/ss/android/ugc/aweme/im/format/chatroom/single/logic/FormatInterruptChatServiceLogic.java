package com.ss.android.ugc.aweme.im.format.chatroom.single.logic;

import X.C0K1L;
import X.C1707680uQl;
import X.C1723450uqC;
import X.C1751770vZs;
import X.C962140b2H;
import X.InterfaceC1728110uxi;
import Y.AConsumerS121S0100000_34;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.event.InterruptSource;
import com.ss.android.ugc.aweme.im.format.model.FormatChatMode;
import com.ss.android.ugc.aweme.im.format.tts.FormatDHSpeakServiceLogic;
import com.ss.android.ugc.aweme.im.format.utils.FormatRoomApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class FormatInterruptChatServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final SessionInfo f;
    public final CompositeDisposable g;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onPause() {
        super.onPause();
        LJIILLIIL(new C1707680uQl(InterruptSource.PagePause));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatInterruptChatServiceLogic.class, "formatDHSpeakServiceLogic", "getFormatDHSpeakServiceLogic()Lcom/ss/android/ugc/aweme/im/format/tts/FormatDHSpeakServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatInterruptChatServiceLogic.class, "formatSwitchChatModeLogic", "getFormatSwitchChatModeLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/single/logic/FormatSwitchChatModeLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatInterruptChatServiceLogic.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void LJIIZILJ() {
        FormatChatMode value;
        FormatDHSpeakServiceLogic formatDHSpeakServiceLogic;
        MutableLiveData<FormatChatMode> mutableLiveData;
        LJIILLIIL(new C1707680uQl(InterruptSource.InputOnScreen));
        ReadOnlyProperty readOnlyProperty = this.d;
        KProperty<?>[] kPropertyArr = h;
        FormatSwitchChatModeLogic formatSwitchChatModeLogic = (FormatSwitchChatModeLogic) readOnlyProperty.getValue(this, kPropertyArr[1]);
        if (formatSwitchChatModeLogic != null && (mutableLiveData = formatSwitchChatModeLogic.c) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (value == FormatChatMode.VOICE && (formatDHSpeakServiceLogic = (FormatDHSpeakServiceLogic) this.c.getValue(this, kPropertyArr[0])) != null) {
            formatDHSpeakServiceLogic.LJIJJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        MutableLiveData<FormatChatMode> mutableLiveData;
        super.onCreate();
        EventBusWrapper.register(this);
        ReadOnlyProperty readOnlyProperty = this.d;
        KProperty<?>[] kPropertyArr = h;
        FormatSwitchChatModeLogic formatSwitchChatModeLogic = (FormatSwitchChatModeLogic) readOnlyProperty.getValue(this, kPropertyArr[1]);
        if (formatSwitchChatModeLogic != null && (mutableLiveData = formatSwitchChatModeLogic.c) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K1L(new ALambdaS918S0100000_34(this, 719)));
        }
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) this.e.getValue(this, kPropertyArr[2]);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(new AObjectS171S0100000_34(this, 119));
        }
    }

    @Subscribe
    public final void onInterruptDHAudioStreamEvent(C1707680uQl event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIILLIIL(event);
    }

    @Subscribe
    public final void onInterruptDHAudioStreamEvent(C962140b2H event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive InterruptFormatAudioPlayEvent, source ");
        sb.append(event.LIZ);
        IMLog.i("FormatInterruptChatLogic", StringBuilderCache.release(sb));
        LJIILLIIL(new C1707680uQl(InterruptSource.Outer));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatInterruptChatServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJI(this, FormatDHSpeakServiceLogic.class, null);
        this.d = getInjectionAware().LJI(this, FormatSwitchChatModeLogic.class, null);
        this.e = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.f = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.g = new CompositeDisposable();
    }

    public final void LJIILLIIL(C1707680uQl event) {
        String streamId;
        long conversationShortId;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive InterruptDHAudioStreamEvent, source ");
        sb.append(event.LIZ);
        IMLog.i("FormatInterruptChatLogic", StringBuilderCache.release(sb));
        ReadOnlyProperty readOnlyProperty = this.c;
        KProperty<?>[] kPropertyArr = h;
        FormatDHSpeakServiceLogic formatDHSpeakServiceLogic = (FormatDHSpeakServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[0]);
        if (formatDHSpeakServiceLogic != null) {
            formatDHSpeakServiceLogic.LJIJJLI();
        }
        FormatDHSpeakServiceLogic formatDHSpeakServiceLogic2 = (FormatDHSpeakServiceLogic) this.c.getValue(this, kPropertyArr[0]);
        if (formatDHSpeakServiceLogic2 != null && (streamId = formatDHSpeakServiceLogic2.h) != null && streamId.length() != 0) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.f.getConversationId());
            if (conversationLJII != null) {
                conversationShortId = conversationLJII.getConversationShortId();
            } else {
                conversationShortId = 0;
            }
            Long.valueOf(conversationShortId).longValue();
            FormatRoomApi formatRoomApi = C1751770vZs.LIZ;
            Intrinsics.checkNotNullParameter(streamId, "streamId");
            RxUtilKt.LIZIZ(C1751770vZs.LIZ.interruptTTS(conversationShortId, streamId).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(205), 78), new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(206), 78)), this.g);
            return;
        }
        IMLog.i("FormatInterruptChatLogic", "no stream need to interrupt");
    }
}

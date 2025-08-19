package com.ss.android.ugc.aweme.im.sdk.chat.rips.title;

import X.C0UU8;
import X.C1711930uXc;
import X.C1754270vdu;
import X.C1858710yMM;
import X.C1866710yZG;
import X.C1881460yx3;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.root.ConsultRootLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public class ConsultTitleLogic extends BasicRipsLogic<C0UU8> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty consultRootLogicApi$delegate;
    public Conversation conversation;
    public final IMConsultSessionInfo currentSessionInfo;
    public IMUser user;

    private final ConsultRootLogicApi getConsultRootLogicApi() {
        return (ConsultRootLogicApi) this.consultRootLogicApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final void updateTitleIfNeed() {
        setState(new ALambdaS918S0100000_34(this, 823));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ConsultTitleLogic.class, "consultRootLogicApi", "getConsultRootLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ConsultRootLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final void addBackPoint() {
        String str;
        HashMap map = new HashMap();
        map.put("enter_from", "live_im");
        String enterMethodForMob = this.currentSessionInfo.getEnterMethodForMob();
        if (enterMethodForMob == null) {
            enterMethodForMob = "";
        }
        map.put("enter_method", enterMethodForMob);
        int i = C1858710yMM.LIZ;
        if (C1858710yMM.LIZ((int) this.currentSessionInfo.getConsultRole())) {
            str = "audience";
        } else {
            str = "manager";
        }
        map.put("user_role", str);
        map.put("page_name", "live_im_dialog");
        C1866710yZG.LJFF("livesdk_im_back_previous_page", map);
    }

    public void clickLeft() {
        Object obj = getInjectionAware().get(Fragment.class, null);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment");
        ((RipsChatRoomFragment) obj).w(true);
        ChatRoomEvent chatRoomEvent = new ChatRoomEvent();
        chatRoomEvent.LIZ = "event_closed";
        chatRoomEvent.LIZIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("refer", "button"), TuplesKt.to("mode", "full"), TuplesKt.to("type", ChatRoomEnterType.TypeFriend.getValue()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(chatRoomEvent.getEvent());
        IMLog.LIZIZ("ChatRoomEvent", StringBuilderCache.release(sb));
        EventBusWrapper.post(chatRoomEvent);
        addBackPoint();
    }

    public void clickRight() {
        Conversation conversation = this.conversation;
        if (conversation == null) {
            IMLog.LIZJ("clickRight conversation null");
            C1754270vdu.LJI().LJ(this.currentSessionInfo.getConversationId(), (int) this.currentSessionInfo.getConsultRole(), new IRequestListener<Conversation>() { // from class: X.0uln
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getConversation error=");
                    sb.append(iMError);
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation2) {
                    Conversation conversation3 = conversation2;
                    if (conversation3 != null) {
                        if (ImAbNewReportV2Experiment.LIZ()) {
                            new C1711930uXc(this.a.currentSessionInfo.getConversationId()).report();
                        }
                        C1754270vdu.LJI().LJJIFFI((Context) this.a.getInjectionAware().get(Context.class, null), conversation3, this.a.addEnterMorePoint(conversation3));
                        return;
                    }
                    IMLog.LIZJ("getConversation null");
                }
            });
        } else {
            HashMap<String, String> mapAddEnterMorePoint = addEnterMorePoint(conversation);
            if (ImAbNewReportV2Experiment.LIZ()) {
                new C1711930uXc(this.currentSessionInfo.getConversationId()).report();
            }
            C1754270vdu.LJI().LJJIFFI((Context) getInjectionAware().get(Context.class, null), conversation, mapAddEnterMorePoint);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        getConsultRootLogicApi().getChatFromUser().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881460yx3(new ALambdaS918S0100000_34(this, 821)));
        getConsultRootLogicApi().getChatConversation().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881460yx3(new ALambdaS918S0100000_34(this, 822)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultTitleLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.consultRootLogicApi$delegate = getInjectionAware().LJIIIZ(this, ConsultRootLogicApi.class, null);
        Object obj = getInjectionAware().get(SessionInfo.class, null);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo");
        this.currentSessionInfo = (IMConsultSessionInfo) obj;
    }

    public final HashMap<String, String> addEnterMorePoint(Conversation conversation) {
        String str;
        String str2;
        HashMap<String, String> map = new HashMap<>();
        map.put("enter_from", "live_im");
        String enterMethodForMob = this.currentSessionInfo.getEnterMethodForMob();
        String str3 = "";
        if (enterMethodForMob == null) {
            enterMethodForMob = "";
        }
        map.put("enter_method", enterMethodForMob);
        String entranceFrom = this.currentSessionInfo.getEntranceFrom();
        if (entranceFrom == null) {
            entranceFrom = "";
        }
        map.put("entrance_from", entranceFrom);
        int i = C1858710yMM.LIZ;
        if (C1858710yMM.LIZ((int) this.currentSessionInfo.getConsultRole())) {
            str = "audience";
        } else {
            str = "manager";
        }
        map.put("user_role", str);
        boolean zIsStickTop = conversation.isStickTop();
        String str4 = ProfileManager.VERSION;
        if (!zIsStickTop) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        map.put("is_on_top", str2);
        if (!conversation.isMute()) {
            str4 = "0";
        }
        map.put("is_not_disturb", str4);
        String spUid = this.currentSessionInfo.getSpUid();
        if (spUid != null) {
            str3 = spUid;
        }
        map.put("from_user_id", str3);
        C1866710yZG.LJFF("livesdk_im_enter_more_settings", map);
        return map;
    }
}

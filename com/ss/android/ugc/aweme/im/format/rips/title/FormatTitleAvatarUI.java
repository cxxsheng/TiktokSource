package com.ss.android.ugc.aweme.im.format.rips.title;

import X.C1707860uR3;
import X.C1708080uRP;
import X.C1708090uRQ;
import X.C1708100uRR;
import X.C1711350uWg;
import X.C1711360uWh;
import X.C1754270vdu;
import X.C1866710yZG;
import X.C872603Mj;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.NothingNestedLogical;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import com.ss.android.ugc.aweme.im.format.rips.title.follow.FormatTitleFollowApi;
import com.ss.android.ugc.aweme.im.internal.IIMInternalFormatService;
import com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class FormatTitleAvatarUI extends BaseSlotRipsUI<NothingNestedLogical, C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty formatPlayServiceLogic$delegate;
    public final ReadOnlyProperty formatTitleFollowApi$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1253;
    }

    @Override // com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final FormatTitleFollowApi getFormatTitleFollowApi() {
        return (FormatTitleFollowApi) this.formatTitleFollowApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final FormatPlayServiceLogic getFormatPlayServiceLogic() {
        return (FormatPlayServiceLogic) this.formatPlayServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatTitleAvatarUI.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatTitleAvatarUI.class, "formatTitleFollowApi", "getFormatTitleFollowApi()Lcom/ss/android/ugc/aweme/im/format/rips/title/follow/FormatTitleFollowApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1708090uRQ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        handleClick(event.LIZ);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1708100uRR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        logDetailEntranceShowOrClick("format_detail_entrance_show");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatTitleAvatarUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.formatPlayServiceLogic$delegate = getInjectionAware().LJI(this, FormatPlayServiceLogic.class, null);
        this.formatTitleFollowApi$delegate = getInjectionAware().LJI(this, FormatTitleFollowApi.class, null);
    }

    @Override // com.ss.android.ugc.aweme.im.rips.slot.BaseSlotRipsUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        MutableLiveData<C1707860uR3> mutableLiveData;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.jg2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        AvatarImageView avatarImageView = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FormatPlayServiceLogic formatPlayServiceLogic = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic != null && (mutableLiveData = formatPlayServiceLogic.f) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C872603Mj(new ALambdaS257S0300000_34(avatarImageView, this, myView, 22)));
        }
        EventBusWrapper.register(this);
    }

    public final void logDetailEntranceShowOrClick(String str) {
        FormatRoom value;
        C1711350uWg c1711350uWg;
        InterfaceC1702306eo<Long> interfaceC1702306eoJl1;
        String str2;
        String value2;
        C1711350uWg c1711350uWg2;
        InterfaceC1702306eo<String> interfaceC1702306eoAl1;
        C1711350uWg c1711350uWg3;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value3;
        FormatRoom.FormatUser formatInfo;
        Owner owner;
        C1711350uWg c1711350uWg4;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl12;
        FormatPlayServiceLogic formatPlayServiceLogic = getFormatPlayServiceLogic();
        Long value4 = null;
        if (formatPlayServiceLogic != null && (c1711350uWg4 = formatPlayServiceLogic.e) != null && (interfaceC1162704ZyKl12 = c1711350uWg4.kl1()) != null) {
            value = interfaceC1162704ZyKl12.getValue();
        } else {
            value = null;
        }
        HashMap map = new HashMap();
        map.put("enter_from", "chat");
        map.put("enter_method", "click_head");
        if (value != null && (owner = value.getOwner()) != null) {
            value4 = Long.valueOf(owner.getUserId());
        } else {
            FormatPlayServiceLogic formatPlayServiceLogic2 = getFormatPlayServiceLogic();
            if (formatPlayServiceLogic2 != null && (c1711350uWg = formatPlayServiceLogic2.e) != null && (interfaceC1702306eoJl1 = c1711350uWg.jl1()) != null) {
                value4 = interfaceC1702306eoJl1.getValue();
            }
        }
        map.put("format_owner_id", String.valueOf(value4));
        map.put("avatar_activate_status", "2");
        FormatPlayServiceLogic formatPlayServiceLogic3 = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic3 != null && (c1711350uWg3 = formatPlayServiceLogic3.e) != null && (interfaceC1162704ZyKl1 = c1711350uWg3.kl1()) != null && (value3 = interfaceC1162704ZyKl1.getValue()) != null && (formatInfo = value3.getFormatInfo()) != null && Intrinsics.areEqual(formatInfo.isShow(), Boolean.TRUE)) {
            str2 = "open";
        } else {
            str2 = "private";
        }
        map.put("avatar_status", str2);
        FormatPlayServiceLogic formatPlayServiceLogic4 = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic4 == null || (c1711350uWg2 = formatPlayServiceLogic4.e) == null || (interfaceC1702306eoAl1 = c1711350uWg2.al1()) == null || (value2 = interfaceC1702306eoAl1.getValue()) == null) {
            value2 = "0";
        }
        map.put("format_digital_human_id", value2);
        C1866710yZG.LJFF(str, map);
    }

    public final void handleClick(Context context) {
        boolean z;
        Long lValueOf;
        String value;
        String value2;
        String value3;
        String value4;
        C1711350uWg c1711350uWg;
        InterfaceC1162704Zy<Map<String, String>> interfaceC1162704ZyDl1;
        Map<String, String> value5;
        String str;
        C1711350uWg c1711350uWg2;
        InterfaceC1702306eo<String> interfaceC1702306eoGl1;
        C1711350uWg c1711350uWg3;
        InterfaceC1702306eo<String> interfaceC1702306eoFl1;
        C1711350uWg c1711350uWg4;
        InterfaceC1702306eo<String> interfaceC1702306eoGl12;
        C1711350uWg c1711350uWg5;
        InterfaceC1702306eo<String> interfaceC1702306eoFl12;
        C1711350uWg c1711350uWg6;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value6;
        Owner owner;
        FormatPlayServiceLogic formatPlayServiceLogic;
        FormatPlayServiceLogic formatPlayServiceLogic2;
        C1711350uWg c1711350uWg7;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl12;
        FormatRoom value7;
        C1711350uWg c1711350uWg8;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl13;
        FormatRoom value8;
        C1711350uWg c1711350uWg9;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        if (context == null) {
            return;
        }
        FormatPlayServiceLogic formatPlayServiceLogic3 = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic3 != null && (c1711350uWg9 = formatPlayServiceLogic3.e) != null && (interfaceC1162204ZtQl1 = c1711350uWg9.ql1()) != null && interfaceC1162204ZtQl1.getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (((formatPlayServiceLogic = getFormatPlayServiceLogic()) != null && (c1711350uWg8 = formatPlayServiceLogic.e) != null && (interfaceC1162704ZyKl13 = c1711350uWg8.kl1()) != null && (value8 = interfaceC1162704ZyKl13.getValue()) != null && value8.getTeamType() == 0) || ((formatPlayServiceLogic2 = getFormatPlayServiceLogic()) != null && (c1711350uWg7 = formatPlayServiceLogic2.e) != null && (interfaceC1162704ZyKl12 = c1711350uWg7.kl1()) != null && (value7 = interfaceC1162704ZyKl12.getValue()) != null && value7.isAssistant()))) {
            IIMInternalFormatService iIMInternalFormatServiceLJ = C1754270vdu.LJ();
            HashMap map = new HashMap();
            map.put("enter_from", "chat");
            map.put("enter_method", "click_head");
            iIMInternalFormatServiceLJ.openMyManagerPage(context, map);
            return;
        }
        Integer numValueOf = null;
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        C1711360uWh c1711360uWh = C1711360uWh.LIZ;
        FormatPlayServiceLogic formatPlayServiceLogic4 = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic4 != null && (c1711350uWg6 = formatPlayServiceLogic4.e) != null && (interfaceC1162704ZyKl1 = c1711350uWg6.kl1()) != null && (value6 = interfaceC1162704ZyKl1.getValue()) != null && (owner = value6.getOwner()) != null) {
            lValueOf = Long.valueOf(owner.getUserId());
        } else {
            lValueOf = null;
        }
        String avatarUid = String.valueOf(lValueOf);
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("conversation_id", sessionInfo.getConversationId());
        FormatPlayServiceLogic formatPlayServiceLogic5 = getFormatPlayServiceLogic();
        String str2 = "";
        if (formatPlayServiceLogic5 == null || (c1711350uWg5 = formatPlayServiceLogic5.e) == null || (interfaceC1702306eoFl12 = c1711350uWg5.fl1()) == null || (value = interfaceC1702306eoFl12.getValue()) == null) {
            value = "";
        }
        map2.put("enter_from", value);
        FormatPlayServiceLogic formatPlayServiceLogic6 = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic6 == null || (c1711350uWg4 = formatPlayServiceLogic6.e) == null || (interfaceC1702306eoGl12 = c1711350uWg4.gl1()) == null || (value2 = interfaceC1702306eoGl12.getValue()) == null) {
            value2 = "";
        }
        map2.put("enter_method", value2);
        FormatTitleFollowApi formatTitleFollowApi = getFormatTitleFollowApi();
        if (formatTitleFollowApi != null) {
            numValueOf = Integer.valueOf(formatTitleFollowApi.getFollowStatus());
        }
        map2.put("follow_status", String.valueOf(numValueOf));
        FormatPlayServiceLogic formatPlayServiceLogic7 = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic7 == null || (c1711350uWg3 = formatPlayServiceLogic7.e) == null || (interfaceC1702306eoFl1 = c1711350uWg3.fl1()) == null || (value3 = interfaceC1702306eoFl1.getValue()) == null) {
            value3 = "";
        }
        map2.put("format_enter_from", value3);
        FormatPlayServiceLogic formatPlayServiceLogic8 = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic8 == null || (c1711350uWg2 = formatPlayServiceLogic8.e) == null || (interfaceC1702306eoGl1 = c1711350uWg2.gl1()) == null || (value4 = interfaceC1702306eoGl1.getValue()) == null) {
            value4 = "";
        }
        map2.put("format_enter_method", value4);
        FormatPlayServiceLogic formatPlayServiceLogic9 = getFormatPlayServiceLogic();
        if (formatPlayServiceLogic9 != null && (c1711350uWg = formatPlayServiceLogic9.e) != null && (interfaceC1162704ZyDl1 = c1711350uWg.dl1()) != null && (value5 = interfaceC1162704ZyDl1.getValue()) != null && (str = value5.get("session_id")) != null) {
            str2 = str;
        }
        map2.put("format_chat_id", str2);
        c1711360uWh.getClass();
        Intrinsics.checkNotNullParameter(avatarUid, "avatarUid");
        C1754270vdu.LJ().launchUserProfile(avatarUid, context, true, map2);
    }
}

package com.ss.android.ugc.aweme.im.format.rips.title;

import X.C1707680uQl;
import X.C1708080uRP;
import X.C1711350uWg;
import X.C1720940um9;
import X.C1866710yZG;
import X.C399010Fdw;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1728110uxi;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.DisableInputActionApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleApi;
import com.ss.android.ugc.aweme.im.business.chat.root.HalfChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.formatengine.FormatEngineServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.event.InterruptSource;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import com.ss.android.ugc.aweme.im.format.rips.title.follow.FollowStatusState;
import com.ss.android.ugc.aweme.im.format.rips.title.follow.FormatTitleFollowApi;
import com.ss.android.ugc.aweme.im.format.utils.ConstValue$LeaveReason;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatHalfTitleUI extends NestedRipsUI<FormatHalfTitleLogical, C1708080uRP> implements TitleApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public ImageView closeView;
    public SingleSessionInfo currentSessionInfo;
    public final ReadOnlyProperty disableInputActionApi$delegate;
    public ImageView expandView;
    public final ReadOnlyProperty formatEngineServiceLogic$delegate;
    public final ReadOnlyProperty formatPlayServiceLogic$delegate;
    public final ReadOnlyProperty formatTitleFollowApi$delegate;
    public ConstraintLayout halfCenterContainer;
    public final ReadOnlyProperty halfChatRoomApi$delegate;
    public final LiveData<Boolean> halfModeChange;
    public final ReadOnlyProperty loggerServiceLogic$delegate;
    public boolean setFullScreen;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleApi
    public void closeHalfChatRoom() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleApi
    public Animator getTitleBgAnimator(boolean z) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1229;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleApi
    public void resetTitleBg() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleApi
    public LiveData<Boolean> getHalfModeChange() {
        return this.halfModeChange;
    }

    private final ChatRoomStateServiceLogic getChatRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final DisableInputActionApi getDisableInputActionApi() {
        return (DisableInputActionApi) this.disableInputActionApi$delegate.getValue(this, $$delegatedProperties[6]);
    }

    private final FormatEngineServiceLogic getFormatEngineServiceLogic() {
        return (FormatEngineServiceLogic) this.formatEngineServiceLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final HalfChatRoomApi getHalfChatRoomApi() {
        return (HalfChatRoomApi) this.halfChatRoomApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    private final FormatLoggerServiceLogic getLoggerServiceLogic() {
        return (FormatLoggerServiceLogic) this.loggerServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final FormatPlayServiceLogic getFormatPlayServiceLogic() {
        return (FormatPlayServiceLogic) this.formatPlayServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final FormatTitleFollowApi getFormatTitleFollowApi() {
        return (FormatTitleFollowApi) this.formatTitleFollowApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public FormatHalfTitleLogical provideLogic() {
        return new FormatHalfTitleLogical(getInjectionAware());
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        getFormatEngineServiceLogic().LJIJ(ConstValue$LeaveReason.CLOSE_BY_USER);
        EventBusWrapper.post(new C1707680uQl(InterruptSource.Exit));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.TitleApi
    public void onHalfChatExpandFinish() {
        SingleSessionInfo singleSessionInfo = this.currentSessionInfo;
        if (singleSessionInfo != null) {
            singleSessionInfo.setLoadingByHalfScreen(false);
        }
        this.setFullScreen = true;
        dealWithFullScreen();
        LiveData<Boolean> halfModeChange = getHalfModeChange();
        Intrinsics.checkNotNull(halfModeChange, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.Boolean>");
        halfModeChange.setValue(Boolean.TRUE);
    }

    public void dealWithFullScreen() {
        ViewGroup.LayoutParams layoutParams = getMyView().getLayoutParams();
        Context context = getMyView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layoutParams.height = ZoomUtils.LJI(context, 44);
        ImageView imageView = this.expandView;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = this.closeView;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        ConstraintLayout constraintLayout = this.halfCenterContainer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        getFormatPlayServiceLogic().k.setValue(Boolean.FALSE);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatHalfTitleUI.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatHalfTitleUI.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatHalfTitleUI.class, "loggerServiceLogic", "getLoggerServiceLogic()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatHalfTitleUI.class, "formatEngineServiceLogic", "getFormatEngineServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/formatengine/FormatEngineServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(FormatHalfTitleUI.class, "formatTitleFollowApi", "getFormatTitleFollowApi()Lcom/ss/android/ugc/aweme/im/format/rips/title/follow/FormatTitleFollowApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(FormatHalfTitleUI.class, "halfChatRoomApi", "getHalfChatRoomApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/HalfChatRoomApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(FormatHalfTitleUI.class, "disableInputActionApi", "getDisableInputActionApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/entrances/DisableInputActionApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public final void finishFragment() {
        String str;
        getLoggerServiceLogic().LIZ();
        RipsChatRoomFragment ripsChatRoomFragment = null;
        Object obj = getInjectionAware().get(Fragment.class, null);
        if (obj instanceof RipsChatRoomFragment) {
            ripsChatRoomFragment = (RipsChatRoomFragment) obj;
        }
        if (ripsChatRoomFragment != null) {
            ripsChatRoomFragment.w(true);
        }
        ChatRoomEvent chatRoomEvent = new ChatRoomEvent();
        chatRoomEvent.LIZ = "event_closed";
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("refer", "button");
        if (!this.setFullScreen) {
            str = "half";
        } else {
            str = "full";
        }
        pairArr[1] = TuplesKt.to("mode", str);
        pairArr[2] = TuplesKt.to("type", ChatRoomEnterType.TypeFormatSingle.getValue());
        chatRoomEvent.LIZIZ = MapsKt__MapsKt.hashMapOf(pairArr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(chatRoomEvent.getEvent());
        IMLog.LIZIZ("ChatRoomEvent", StringBuilderCache.release(sb));
        EventBusWrapper.post(chatRoomEvent);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        FormatHalfChooseCancelUI formatHalfChooseCancelUI = new FormatHalfChooseCancelUI(getRipsContext());
        linkToParent(formatHalfChooseCancelUI);
        getRipsContext().LJFF(new C1720940um9(this, R.id.rnq), formatHalfChooseCancelUI, FormatHalfChooseCancelUI.class, NothingLogic.class, C1708080uRP.class);
        FormatHalfTitleToFullUI formatHalfTitleToFullUI = new FormatHalfTitleToFullUI(getRipsContext());
        linkToParent(formatHalfTitleToFullUI);
        getRipsContext().LJFF(new C1720940um9(this, R.id.jny), formatHalfTitleToFullUI, FormatHalfTitleToFullUI.class, FormatTitleLogical.class, C1708080uRP.class);
    }

    private final void goToFormatProfile() {
        IMUser fromUser;
        FormatRoom value;
        boolean z;
        int status;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        if (!(sessionInfo instanceof SingleSessionInfo) || (fromUser = ((SingleSessionInfo) sessionInfo).getFromUser()) == null) {
            return;
        }
        EventBusWrapper.post(new C1707680uQl(InterruptSource.EnterProfile));
        Activity activity = (Activity) getInjectionAware().get(Activity.class, null);
        C1711350uWg c1711350uWg = getFormatPlayServiceLogic().e;
        if (c1711350uWg != null && (interfaceC1162704ZyKl1 = c1711350uWg.kl1()) != null) {
            value = interfaceC1162704ZyKl1.getValue();
        } else {
            value = null;
        }
        C1711350uWg c1711350uWg2 = getFormatPlayServiceLogic().e;
        if (c1711350uWg2 != null && (interfaceC1162204ZtQl1 = c1711350uWg2.ql1()) != null && interfaceC1162204ZtQl1.getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        Bundle bundleLJIILLIIL = getLoggerServiceLogic().LJIILLIIL();
        FormatTitleFollowApi formatTitleFollowApi = getFormatTitleFollowApi();
        if (formatTitleFollowApi != null) {
            status = formatTitleFollowApi.getFollowStatus();
        } else {
            status = FollowStatusState.UNKNOWN.getStatus();
        }
        C399010Fdw.LIZ(activity, fromUser, value, z, bundleLJIILLIIL, status);
        getLoggerServiceLogic().LJIJ("format_enter_chat_setting", null);
    }

    private final void panelAnimation(float f) {
        getHalfChatRoomApi().expandNestedLayout("click_chat_top_bar_btn", true, 1.0f);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FormatHalfTitleUI(InterfaceC1728110uxi ripsContext) {
        SingleSessionInfo singleSessionInfo;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        TaskPriority taskPriority = TaskPriority.High;
        super(ripsContext, false, false, taskPriority, taskPriority, DisplayTiming.WithFirstFrame);
        this.formatPlayServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJIIIZ(this, ChatRoomStateServiceLogic.class, null);
        this.loggerServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLoggerServiceLogic.class, null);
        this.formatEngineServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatEngineServiceLogic.class, null);
        this.formatTitleFollowApi$delegate = getInjectionAware().LJI(this, FormatTitleFollowApi.class, null);
        this.halfChatRoomApi$delegate = getInjectionAware().LJIIIZ(this, HalfChatRoomApi.class, null);
        Object obj = getInjectionAware().get(SessionInfo.class, null);
        if (obj instanceof SingleSessionInfo) {
            singleSessionInfo = (SingleSessionInfo) obj;
        } else {
            singleSessionInfo = null;
        }
        this.currentSessionInfo = singleSessionInfo;
        this.disableInputActionApi$delegate = getInjectionAware().LJI(this, DisableInputActionApi.class, null);
        this.halfModeChange = new MutableLiveData();
    }

    private final void logDetailEntranceShowOrClick(String str) {
        FormatRoom value;
        InterfaceC1702306eo<Long> interfaceC1702306eoJl1;
        String str2;
        String value2;
        InterfaceC1702306eo<String> interfaceC1702306eoAl1;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        FormatRoom value3;
        FormatRoom.FormatUser formatInfo;
        Owner owner;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl12;
        C1711350uWg c1711350uWg = getFormatPlayServiceLogic().e;
        Long value4 = null;
        if (c1711350uWg != null && (interfaceC1162704ZyKl12 = c1711350uWg.kl1()) != null) {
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
            C1711350uWg c1711350uWg2 = getFormatPlayServiceLogic().e;
            if (c1711350uWg2 != null && (interfaceC1702306eoJl1 = c1711350uWg2.jl1()) != null) {
                value4 = interfaceC1702306eoJl1.getValue();
            }
        }
        map.put("format_owner_id", String.valueOf(value4));
        map.put("avatar_activate_status", "2");
        C1711350uWg c1711350uWg3 = getFormatPlayServiceLogic().e;
        if (c1711350uWg3 != null && (interfaceC1162704ZyKl1 = c1711350uWg3.kl1()) != null && (value3 = interfaceC1162704ZyKl1.getValue()) != null && (formatInfo = value3.getFormatInfo()) != null && Intrinsics.areEqual(formatInfo.isShow(), Boolean.TRUE)) {
            str2 = "open";
        } else {
            str2 = "private";
        }
        map.put("avatar_status", str2);
        C1711350uWg c1711350uWg4 = getFormatPlayServiceLogic().e;
        if (c1711350uWg4 == null || (interfaceC1702306eoAl1 = c1711350uWg4.al1()) == null || (value2 = interfaceC1702306eoAl1.getValue()) == null) {
            value2 = "0";
        }
        map.put("format_digital_human_id", value2);
        C1866710yZG.LJFF(str, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012d  */
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r9) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.format.rips.title.FormatHalfTitleUI.onViewCreated(android.view.View):void");
    }

    private final /* synthetic */ <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bindWithId(T t2, int i) {
        linkToParent(t2);
        InterfaceC1728110uxi ripsContext = getRipsContext();
        C1720940um9 c1720940um9 = new C1720940um9(this, i);
        Intrinsics.reifiedOperationMarker(4, "T");
        Intrinsics.reifiedOperationMarker(4, "L");
        Intrinsics.reifiedOperationMarker(4, "S");
        ripsContext.LJFF(c1720940um9, t2, RipsUI.class, BasicRipsLogic.class, State.class);
    }

    public static /* synthetic */ void panelAnimation$default(FormatHalfTitleUI formatHalfTitleUI, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        formatHalfTitleUI.panelAnimation(f);
    }
}

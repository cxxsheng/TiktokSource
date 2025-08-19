package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.AbstractC1718440ui7;
import X.C0FQE;
import X.C0K0B;
import X.C1717500ugb;
import X.C1718800uih;
import X.C1718810uii;
import X.C1720520ulT;
import X.C1722330uoO;
import X.C1748690vUu;
import X.C1754050vdY;
import X.C558270LoE;
import X.C572150MPi;
import X.C777120UTr;
import X.InterfaceC1728110uxi;
import Y.ACallableS127S0200000_34;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABFeaturePanelExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.PopTipComponent;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.OnlySeeOnceServiceLogic;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImTextOnceViewShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class CameraWidgetUI extends AbsWidgetUI<CameraWidgetLogic, C777120UTr> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty albumQuickSendApi$delegate;
    public final int bgResource;
    public boolean canShowInternal;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final ReadOnlyProperty editingMsgApi$delegate;
    public final InputPanelParams inputPanelParams;
    public final ReadOnlyProperty onlySeeOnceApi$delegate;
    public final ReadOnlyProperty quickReplyApi$delegate;
    public final ReadOnlyProperty refMsgApi$delegate;
    public final SessionInfo sessionInfo;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void listenDrawerExposure() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean getCanShowInternal() {
        return this.canShowInternal;
    }

    public final InputPanelParams getInputPanelParams() {
        return this.inputPanelParams;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, X.InterfaceC1717760uh1
    public AbstractC1718440ui7 exposureChannel() {
        return getChannel();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C777120UTr initialState() {
        return new C777120UTr(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C777120UTr provideInitialState() {
        return new C777120UTr(0);
    }

    private final void adjustWallpaper() {
        InputChannelItemView channelItemView = getChannelItemView();
        if (channelItemView != null) {
            channelItemView.setBackgroundResource(0);
        }
    }

    private final AlbumQuickSendApi getAlbumQuickSendApi() {
        return (AlbumQuickSendApi) this.albumQuickSendApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    private final EditingMsgApi getEditingMsgApi() {
        return (EditingMsgApi) this.editingMsgApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final OnlySeeOnceServiceLogic getOnlySeeOnceApi() {
        return (OnlySeeOnceServiceLogic) this.onlySeeOnceApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final QuickReplyApi getQuickReplyApi() {
        return (QuickReplyApi) this.quickReplyApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final RefMsgApi getRefMsgApi() {
        return (RefMsgApi) this.refMsgApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public CameraWidgetLogic provideLogic() {
        return new CameraWidgetLogic(getInjectionAware());
    }

    public final void checkRootColor() {
        if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId())) {
            adjustWallpaper();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void listenCurSelectedChannel() {
        LiveData liveDataLIZIZ;
        LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
        if (exposureState != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.CameraWidgetUI.listenCurSelectedChannel.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1717500ugb) obj).LIZLLL;
            }
        })) != null) {
            liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0B(new ALambdaS918S0100000_34(this, 283)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        LiveData<C558270LoE> chatBgChange;
        super.onAttach();
        ChatRoomRootUIApi chatRoomRootUIApi = getChatRoomRootUIApi();
        if (chatRoomRootUIApi != null && (chatBgChange = chatRoomRootUIApi.getChatBgChange()) != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0B(new ALambdaS918S0100000_34(this, 284)));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CameraWidgetUI.class, "refMsgApi", "getRefMsgApi()Lcom/ss/android/ugc/aweme/im/business/refmsgpage/RefMsgApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CameraWidgetUI.class, "albumQuickSendApi", "getAlbumQuickSendApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickalbum/AlbumQuickSendApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CameraWidgetUI.class, "editingMsgApi", "getEditingMsgApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/EditingMsgApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CameraWidgetUI.class, "quickReplyApi", "getQuickReplyApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickreply/QuickReplyApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CameraWidgetUI.class, "onlySeeOnceApi", "getOnlySeeOnceApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/OnlySeeOnceServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(CameraWidgetUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    private final void tryShowBubble() {
        IMUser singleChatFromUser;
        OnlySeeOnceServiceLogic onlySeeOnceApi = getOnlySeeOnceApi();
        if (onlySeeOnceApi != null) {
            Lazy lazy = ImTextOnceViewShowExperiment.LIZ;
            if (ImTextOnceViewShowExperiment.LIZ(onlySeeOnceApi.f.isGroupChat())) {
                String uid = C0FQE.LIZIZ().getUid();
                SessionInfo sessionInfo = this.inputPanelParams.LIZ;
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                if (uid != null && !ConversationExtKt.LLJJJ(sessionInfo) && !C0FQE.LIZIZ().isUserEnterprise() && !CommonExtKt.LJJIFFI(sessionInfo)) {
                    if ((sessionInfo.isGroupChat() || ((singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null && singleChatFromUser.getFollowStatus() == 2)) && C1754050vdY.LJ().LIZ.getInt("key_once_view_guide_bubble_can_show", 0) < C572150MPi.LIZ().LIZJ()) {
                        TimonTransmit.android_view_View_post(getThisView(), new Runnable() { // from class: X.0ugY
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1719280ujT c1719280ujTLIZ;
                                PopTipComponent popTipComponent;
                                Context context = (Context) this.a.getInjectionAware().get(Context.class, null);
                                if (context != null && (c1719280ujTLIZ = C1711330uWe.LIZ(context)) != null && (popTipComponent = (PopTipComponent) c1719280ujTLIZ.LJIILJJIL(PopTipComponent.class)) != null) {
                                    popTipComponent.LJIJ();
                                }
                            }
                        });
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, X.InterfaceC1717760uh1
    public boolean canSelfShow() {
        List<MediaModel> value;
        String str;
        C1717500ugb value2;
        Lazy lazy = ABFeaturePanelExp.LIZ;
        if (ABFeaturePanelExp.LIZIZ(this.sessionInfo)) {
            IMLog2.LJIIJ(IMModuleTag.FeturePanel, "CameraWidgetUI canSelfShow() is false by featurePanelIcon", null);
            return false;
        }
        C1718810uii.LIZ(this.inputPanelParams.LIZ);
        LiveData<List<MediaModel>> liveDataExposeState = getAlbumQuickSendApi().exposeState();
        if (liveDataExposeState != null) {
            value = liveDataExposeState.getValue();
        } else {
            value = null;
        }
        C1748690vUu.LIZIZ(value);
        LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
        if (exposureState != null && (value2 = exposureState.getValue()) != null) {
            str = value2.LIZ;
        } else {
            str = null;
        }
        boolean zCheckChannelShow = checkChannelShow(str);
        IMModuleTag iMModuleTag = IMModuleTag.InputDrawer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append("#canSelfShow():");
        sb.append(zCheckChannelShow);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return zCheckChannelShow;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public AbstractC1718440ui7 generateChannel() {
        C1718800uih c1718800uihLJIIJJI = PlatformAbility.LIZIZ.getCamera().LJIIJJI(this.inputPanelParams, new ALambdaS918S0100000_34(this, 282));
        Intrinsics.checkNotNull(c1718800uihLJIIJJI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.BaseInputBarChannel");
        Lazy lazy = ImInputDrawerExp.LIZ;
        if (ImInputDrawerExp.LIZIZ(Integer.valueOf(this.inputPanelParams.LIZ.getChatType()))) {
            Context context = (Context) getInjectionAware().get(Context.class, null);
            String name = getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            ImTask.callInBackground(name, new ACallableS127S0200000_34(c1718800uihLJIIJJI, context, 11));
        }
        return c1718800uihLJIIJJI;
    }

    public final void setCanShowInternal(boolean z) {
        this.canShowInternal = z;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onCreateView(parent);
        checkRootColor();
        return getThisView();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        tryShowBubble();
    }

    private final boolean checkChannelShow(String str) {
        return getChannel().LJIIIIZZ(str, (Activity) getInjectionAware().get(Activity.class, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void onChannelClicked(View view, AbstractC1718440ui7 abstractC1718440ui7) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((CameraWidgetLogic) getLogic()).onChannelClick(view, abstractC1718440ui7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CameraWidgetUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        int i;
        DisplayTiming displayTiming2 = displayTiming;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.High, displayTiming2 == null ? DisplayTiming.WithFirstFrame : displayTiming2);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.inputPanelParams = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        this.refMsgApi$delegate = getInjectionAware().LJIIIZ(this, RefMsgApi.class, null);
        this.albumQuickSendApi$delegate = getInjectionAware().LJIIIZ(this, AlbumQuickSendApi.class, null);
        this.editingMsgApi$delegate = getInjectionAware().LJIIIZ(this, EditingMsgApi.class, null);
        this.quickReplyApi$delegate = getInjectionAware().LJIIIZ(this, QuickReplyApi.class, null);
        this.onlySeeOnceApi$delegate = getInjectionAware().LJI(this, OnlySeeOnceServiceLogic.class, null);
        this.canShowInternal = true;
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJI(this, ChatRoomRootUIApi.class, null);
        if (C1720520ulT.LIZIZ) {
            i = R.drawable.im_selector_bg_edittext_input_greet_emoji_younger;
        } else {
            i = R.drawable.im_selector_bg_edittext_input_greet_emoji;
        }
        this.bgResource = i;
    }
}

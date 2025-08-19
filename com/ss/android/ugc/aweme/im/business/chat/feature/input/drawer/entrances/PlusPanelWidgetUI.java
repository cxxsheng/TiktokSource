package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.AbstractC1718440ui7;
import X.C0K0G;
import X.C1717500ugb;
import X.C1718240uhn;
import X.C1718810uii;
import X.C1720520ulT;
import X.C1722330uoO;
import X.C1748690vUu;
import X.C558270LoE;
import X.C777190UTy;
import X.InterfaceC1728110uxi;
import Y.ACallableS127S0200000_34;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomRootUIApi;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import java.util.List;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public class PlusPanelWidgetUI extends AbsWidgetUI<PlusPanelWidgetLogic, C777190UTy> implements PlusPanelWidgetApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty albumQuickSendApi$delegate;
    public final int bgResource;
    public final ReadOnlyProperty chatRoomRootUIApi$delegate;
    public final ReadOnlyProperty editingMsgApi$delegate;
    public final InputPanelParams inputPanelParams;
    public final ReadOnlyProperty quickReplyApi$delegate;
    public final ReadOnlyProperty refMsgApi$delegate;
    public final SessionInfo sessionInfo;
    public View view;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void listenDrawerExposure() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final InputPanelParams getInputPanelParams() {
        return this.inputPanelParams;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, X.InterfaceC1717760uh1
    public AbstractC1718440ui7 exposureChannel() {
        return getChannel();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C777190UTy initialState() {
        return new C777190UTy(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C777190UTy provideInitialState() {
        return new C777190UTy(0);
    }

    private final void adjustWallpaper() {
        InputChannelItemView channelItemView = getChannelItemView();
        if (channelItemView != null) {
            channelItemView.setBackgroundResource(0);
        }
    }

    private final AlbumQuickSendApi getAlbumQuickSendApi() {
        return (AlbumQuickSendApi) this.albumQuickSendApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final ChatRoomRootUIApi getChatRoomRootUIApi() {
        return (ChatRoomRootUIApi) this.chatRoomRootUIApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final EditingMsgApi getEditingMsgApi() {
        return (EditingMsgApi) this.editingMsgApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final QuickReplyApi getQuickReplyApi() {
        return (QuickReplyApi) this.quickReplyApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final RefMsgApi getRefMsgApi() {
        return (RefMsgApi) this.refMsgApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public PlusPanelWidgetLogic provideLogic() {
        return new PlusPanelWidgetLogic(getInjectionAware());
    }

    public final void checkRootColor() {
        if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId())) {
            adjustWallpaper();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void listenCurSelectedChannel() {
        LiveData liveDataLIZLLL;
        LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
        if (exposureState != null && (liveDataLIZLLL = RipsLiveDataDslKt.LIZLLL(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.PlusPanelWidgetUI.listenCurSelectedChannel.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717500ugb) obj).LJFF);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.PlusPanelWidgetUI.listenCurSelectedChannel.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717500ugb) obj).LJ);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.PlusPanelWidgetUI.listenCurSelectedChannel.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1717500ugb) obj).LIZLLL;
            }
        }, (AnonymousClass4) new Function3<Integer, Integer, Integer, Triple<? extends Integer, ? extends Integer, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.PlusPanelWidgetUI.listenCurSelectedChannel.4
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Triple<? extends Integer, ? extends Integer, ? extends Integer> invoke(Integer num, Integer num2, Integer num3) {
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                return new Triple<>(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), num3);
            }
        })) != null) {
            liveDataLIZLLL.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0G(new ALambdaS918S0100000_34(this, 293)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        LiveData<C558270LoE> chatBgChange;
        super.onAttach();
        ChatRoomRootUIApi chatRoomRootUIApi = getChatRoomRootUIApi();
        if (chatRoomRootUIApi != null && (chatBgChange = chatRoomRootUIApi.getChatBgChange()) != null) {
            chatBgChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0G(new ALambdaS918S0100000_34(this, 294)));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PlusPanelWidgetUI.class, "refMsgApi", "getRefMsgApi()Lcom/ss/android/ugc/aweme/im/business/refmsgpage/RefMsgApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PlusPanelWidgetUI.class, "editingMsgApi", "getEditingMsgApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/EditingMsgApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PlusPanelWidgetUI.class, "quickReplyApi", "getQuickReplyApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickreply/QuickReplyApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PlusPanelWidgetUI.class, "albumQuickSendApi", "getAlbumQuickSendApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickalbum/AlbumQuickSendApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(PlusPanelWidgetUI.class, "chatRoomRootUIApi", "getChatRoomRootUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/ChatRoomRootUIApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public AbstractC1718440ui7 generateChannel() {
        C1718240uhn c1718240uhn = new C1718240uhn(this.inputPanelParams);
        c1718240uhn.LJFF = true;
        c1718240uhn.LJI = true;
        c1718240uhn.LJII = true;
        Lazy lazy = ImInputDrawerExp.LIZ;
        if (ImInputDrawerExp.LIZIZ(Integer.valueOf(this.inputPanelParams.LIZ.getChatType()))) {
            Context context = (Context) getInjectionAware().get(Context.class, null);
            String name = getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            ImTask.callInBackground(name, new ACallableS127S0200000_34(c1718240uhn, context, 16));
        }
        return c1718240uhn;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, X.InterfaceC1717760uh1
    public boolean canSelfShow() {
        String str;
        List<MediaModel> value;
        boolean z;
        C1717500ugb value2;
        Integer numValueOf;
        C1717500ugb value3;
        C1717500ugb value4;
        LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
        Boolean boolValueOf = null;
        if (exposureState != null && (value4 = exposureState.getValue()) != null) {
            str = value4.LIZ;
        } else {
            str = null;
        }
        boolean zLIZ = C1718810uii.LIZ(this.inputPanelParams.LIZ);
        LiveData<List<MediaModel>> liveDataExposeState = getAlbumQuickSendApi().exposeState();
        if (liveDataExposeState != null) {
            value = liveDataExposeState.getValue();
        } else {
            value = null;
        }
        if (C1748690vUu.LIZIZ(value) && !zLIZ) {
            z = true;
        } else {
            z = false;
        }
        LiveData<C1717500ugb> exposureState2 = getDrawerApi().getExposureState();
        if (exposureState2 != null && (value3 = exposureState2.getValue()) != null) {
            boolValueOf = Boolean.valueOf(value3.LIZJ);
        }
        LiveData<C1717500ugb> exposureState3 = getDrawerApi().getExposureState();
        if (exposureState3 != null && (value2 = exposureState3.getValue()) != null && (numValueOf = Integer.valueOf(value2.LJ)) != null && numValueOf.intValue() != 5 && numValueOf.intValue() == 4) {
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                return isCurrentVisible();
            }
            if ((str == null || str.length() == 0) && !getEditingMsgApi().isEditing() && !z) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        checkRootColor();
        return viewOnCreateView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.PlusPanelWidgetApi
    public void performClick(boolean z) {
        View view = this.view;
        if (view != null) {
            ((PlusPanelWidgetLogic) getLogic()).onChannelClick(view, getChannel());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void onChannelClicked(View view, AbstractC1718440ui7 abstractC1718440ui7) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        ((PlusPanelWidgetLogic) getLogic()).onChannelClick(view, abstractC1718440ui7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PlusPanelWidgetUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        int i;
        DisplayTiming displayTiming2 = displayTiming;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.High, displayTiming2 == null ? DisplayTiming.WithFirstFrame : displayTiming2);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.inputPanelParams = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        this.refMsgApi$delegate = getInjectionAware().LJIIIZ(this, RefMsgApi.class, null);
        this.editingMsgApi$delegate = getInjectionAware().LJIIIZ(this, EditingMsgApi.class, null);
        this.quickReplyApi$delegate = getInjectionAware().LJIIIZ(this, QuickReplyApi.class, null);
        this.albumQuickSendApi$delegate = getInjectionAware().LJIIIZ(this, AlbumQuickSendApi.class, null);
        this.chatRoomRootUIApi$delegate = getInjectionAware().LJI(this, ChatRoomRootUIApi.class, null);
        if (C1720520ulT.LIZIZ) {
            i = R.drawable.im_selector_bg_edittext_input_greet_emoji_younger;
        } else {
            i = R.drawable.im_selector_bg_edittext_input_greet_emoji;
        }
        this.bgResource = i;
    }
}

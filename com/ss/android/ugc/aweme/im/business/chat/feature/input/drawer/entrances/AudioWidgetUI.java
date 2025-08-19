package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.AbstractC1718440ui7;
import X.C1717500ugb;
import X.C1718320uhv;
import X.C1718410ui4;
import X.C1718600uiN;
import X.C1718810uii;
import X.C1719250ujQ;
import X.C1748690vUu;
import X.C871903Mc;
import X.InterfaceC1718630uiQ;
import X.InterfaceC1728110uxi;
import X.InterfaceC1734660v8H;
import Y.ACallableS127S0200000_34;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordIconNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.EditingMsgApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.EnterChatResponse;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public class AudioWidgetUI extends AbsWidgetUI<AudioWidgetLogic, C1718320uhv> implements InterfaceC1718630uiQ, AudioIconApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty albumQuickSendApi$delegate;
    public final ReadOnlyProperty audioApi$delegate;
    public final ReadOnlyProperty editingMsgApi$delegate;
    public final InputPanelParams inputPanelParams;
    public final ReadOnlyProperty refMsgApi$delegate;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty singleEnterChatRequestServiceLogic$delegate;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ac2;
    }

    public void onLongClick(int i) {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AudioIconApi
    public LiveData<C1718320uhv> exposeState() {
        return getUiState();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, X.InterfaceC1717760uh1
    public AbstractC1718440ui7 exposureChannel() {
        return getChannel();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1718320uhv initialState() {
        return new C1718320uhv(null);
    }

    private final AlbumQuickSendApi getAlbumQuickSendApi() {
        return (AlbumQuickSendApi) this.albumQuickSendApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final AudioUiApi getAudioApi() {
        return (AudioUiApi) this.audioApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final EditingMsgApi getEditingMsgApi() {
        return (EditingMsgApi) this.editingMsgApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final RefMsgApi getRefMsgApi() {
        return (RefMsgApi) this.refMsgApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final AbsEnterChatRequestServiceLogic getSingleEnterChatRequestServiceLogic() {
        return (AbsEnterChatRequestServiceLogic) this.singleEnterChatRequestServiceLogic$delegate.getValue(this, $$delegatedProperties[4]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public AudioWidgetLogic provideLogic() {
        return new AudioWidgetLogic(getInjectionAware());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        AudioWidgetLogic audioWidgetLogic = (AudioWidgetLogic) getLogic();
        AbstractC1718440ui7 channel = getChannel();
        Intrinsics.checkNotNull(channel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.AudioChannel");
        audioWidgetLogic.onChannelGenerated((C1719250ujQ) channel);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1718320uhv provideInitialState() {
        AbstractC1718440ui7 channel = getChannel();
        Intrinsics.checkNotNull(channel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.AudioChannel");
        return new C1718320uhv((C1719250ujQ) channel);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void bind() {
        AudioRecordIconNew audioRecordIconNew;
        super.bind();
        InputChannelItemView channelItemView = getChannelItemView();
        if ((channelItemView instanceof AudioRecordIconNew) && (audioRecordIconNew = (AudioRecordIconNew) channelItemView) != null) {
            audioRecordIconNew.setAudioStatus(getChannel().LIZIZ);
            if (getChannel().LIZIZ) {
                audioRecordIconNew.LJIILIIL();
            } else {
                audioRecordIconNew.LJIILJJIL();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public AbstractC1718440ui7 generateChannel() {
        C1719250ujQ c1719250ujQ = new C1719250ujQ(this.inputPanelParams);
        c1719250ujQ.LJFF = true;
        c1719250ujQ.LJI = true;
        c1719250ujQ.LJII = false;
        Lazy lazy = ImInputDrawerExp.LIZ;
        if (ImInputDrawerExp.LIZIZ(Integer.valueOf(this.inputPanelParams.LIZ.getChatType()))) {
            ImTask.callInBackground("", new ACallableS127S0200000_34(c1719250ujQ, (Context) getInjectionAware().get(Context.class, null), 10));
        }
        return c1719250ujQ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void listenDrawerExposure() {
        LiveData liveDataLIZIZ;
        LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
        if (exposureState != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AudioWidgetUI.listenDrawerExposure.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717500ugb) obj).LJ);
            }
        })) != null) {
            liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C871903Mc(new ALambdaS918S0100000_34(this, 281)));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AudioWidgetUI.class, "editingMsgApi", "getEditingMsgApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/EditingMsgApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AudioWidgetUI.class, "audioApi", "getAudioApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/audio/api/AudioUiApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AudioWidgetUI.class, "albumQuickSendApi", "getAlbumQuickSendApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickalbum/AlbumQuickSendApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AudioWidgetUI.class, "refMsgApi", "getRefMsgApi()Lcom/ss/android/ugc/aweme/im/business/refmsgpage/RefMsgApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AudioWidgetUI.class, "singleEnterChatRequestServiceLogic", "getSingleEnterChatRequestServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsEnterChatRequestServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl5);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, X.InterfaceC1717760uh1
    public boolean canSelfShow() {
        Integer numValueOf;
        String str;
        C1717500ugb value;
        Map<Integer, EnterChatResponse> mapLJIILLIIL;
        EnterChatResponse enterChatResponse;
        C1718600uiN c1718600uiNLJJLJ;
        AbsEnterChatRequestServiceLogic singleEnterChatRequestServiceLogic = getSingleEnterChatRequestServiceLogic();
        List<MediaModel> value2 = null;
        if (singleEnterChatRequestServiceLogic != null && (mapLJIILLIIL = singleEnterChatRequestServiceLogic.LJIILLIIL()) != null && (enterChatResponse = mapLJIILLIIL.get(1)) != null && (c1718600uiNLJJLJ = enterChatResponse.LJJLJ()) != null) {
            numValueOf = Integer.valueOf(c1718600uiNLJJLJ.LIZ());
        } else {
            numValueOf = null;
        }
        if (C1718410ui4.LIZ(numValueOf, this.inputPanelParams)) {
            return false;
        }
        LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
        if (exposureState != null && (value = exposureState.getValue()) != null) {
            str = value.LIZ;
        } else {
            str = null;
        }
        boolean zLIZ = C1718810uii.LIZ(this.inputPanelParams.LIZ);
        LiveData<List<MediaModel>> liveDataExposeState = getAlbumQuickSendApi().exposeState();
        if (liveDataExposeState != null) {
            value2 = liveDataExposeState.getValue();
        }
        if (C1748690vUu.LIZIZ(value2) && !zLIZ) {
            return false;
        }
        if ((str == null || str.length() == 0) && !getEditingMsgApi().isEditing()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void listenCurSelectedChannel() {
        LiveData liveDataLIZIZ;
        LiveData liveDataLIZIZ2;
        super.listenCurSelectedChannel();
        LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
        if (exposureState != null && (liveDataLIZIZ2 = RipsLiveDataDslKt.LIZIZ(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AudioWidgetUI.listenCurSelectedChannel.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1717500ugb) obj).LIZLLL;
            }
        })) != null) {
            liveDataLIZIZ2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C871903Mc(new ALambdaS918S0100000_34(this, 279)));
        }
        LiveData<C1717500ugb> exposureState2 = getDrawerApi().getExposureState();
        if (exposureState2 != null && (liveDataLIZIZ = RipsLiveDataDslKt.LIZIZ(exposureState2, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AudioWidgetUI.listenCurSelectedChannel.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717500ugb) obj).LJ);
            }
        })) != null) {
            liveDataLIZIZ.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C871903Mc(new ALambdaS918S0100000_34(this, 280)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1718630uiQ
    public void onClick(int i) {
        ((AudioWidgetLogic) getLogic()).onChannelClick(getMyView(), getChannel());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        final AudioRecordIconNew audioRecordIconNew;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onCreateView(parent);
        InputChannelItemView channelItemView = getChannelItemView();
        if ((channelItemView instanceof AudioRecordIconNew) && (audioRecordIconNew = (AudioRecordIconNew) channelItemView) != null) {
            getPanelApi().addOnPanelChangeListener(new InterfaceC1734660v8H() { // from class: X.0uiF
                @Override // X.InterfaceC1734660v8H
                public final /* synthetic */ void resetToTextPanel() {
                }

                @Override // X.InterfaceC1734660v8H
                public final void onPanelChange(int i, View view) {
                    audioRecordIconNew.getMPanelHeightChangeListener().LIZ(this.getPanelApi().getPanelHeight(this.getPanelApi().getPanelType()));
                }
            });
        }
        return getThisView();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        AudioRecordIconNew audioRecordIconNew;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        InputChannelItemView channelView = getChannelView(myView);
        if ((channelView instanceof AudioRecordIconNew) && (audioRecordIconNew = (AudioRecordIconNew) channelView) != null) {
            audioRecordIconNew.setStateViewNew(getAudioApi());
            AbstractC1718440ui7 channel = getChannel();
            Intrinsics.checkNotNull(channel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.AudioChannel");
            audioRecordIconNew.setAudioChannel((C1719250ujQ) channel);
            audioRecordIconNew.setRecordIconClickListener(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void onChannelClicked(View view, AbstractC1718440ui7 abstractC1718440ui7) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((AudioWidgetLogic) getLogic()).onChannelClick(view, abstractC1718440ui7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AudioWidgetUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        DisplayTiming displayTiming2 = displayTiming;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.High, displayTiming2 == null ? DisplayTiming.WithFirstFrame : displayTiming2);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.inputPanelParams = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        this.editingMsgApi$delegate = getInjectionAware().LJIIIZ(this, EditingMsgApi.class, null);
        this.audioApi$delegate = getInjectionAware().LJIIIZ(this, AudioUiApi.class, null);
        this.albumQuickSendApi$delegate = getInjectionAware().LJIIIZ(this, AlbumQuickSendApi.class, null);
        this.refMsgApi$delegate = getInjectionAware().LJIIIZ(this, RefMsgApi.class, null);
        this.singleEnterChatRequestServiceLogic$delegate = getInjectionAware().LJI(this, AbsEnterChatRequestServiceLogic.class, null);
    }
}

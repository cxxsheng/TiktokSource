package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.AbstractC1718440ui7;
import X.C0K0D;
import X.C1717500ugb;
import X.C1718410ui4;
import X.C1718460ui9;
import X.C1718600uiN;
import X.C1718810uii;
import X.C1748690vUu;
import X.C777180UTx;
import X.InterfaceC1728110uxi;
import Y.ACallableS127S0200000_34;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi;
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
import kotlin.Triple;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class EmojiWidgetUI extends AbsWidgetUI<EmojiWidgetLogic, C777180UTx> implements EmojiWidgetApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty albumQuickSendApi$delegate;
    public final InputPanelParams inputPanelParams;
    public final SessionInfo sessionInfo;
    public final ReadOnlyProperty singleEnterChatRequestServiceLogic$delegate;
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

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, X.InterfaceC1717760uh1
    public AbstractC1718440ui7 exposureChannel() {
        return getChannel();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C777180UTx initialState() {
        return new C777180UTx(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C777180UTx provideInitialState() {
        return new C777180UTx(0);
    }

    private final AlbumQuickSendApi getAlbumQuickSendApi() {
        return (AlbumQuickSendApi) this.albumQuickSendApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final AbsEnterChatRequestServiceLogic getSingleEnterChatRequestServiceLogic() {
        return (AbsEnterChatRequestServiceLogic) this.singleEnterChatRequestServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public EmojiWidgetLogic provideLogic() {
        return new EmojiWidgetLogic(getInjectionAware());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EmojiWidgetUI.class, "albumQuickSendApi", "getAlbumQuickSendApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickalbum/AlbumQuickSendApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EmojiWidgetUI.class, "singleEnterChatRequestServiceLogic", "getSingleEnterChatRequestServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsEnterChatRequestServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void listenCurSelectedChannel() {
        LiveData liveDataLIZLLL;
        LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
        if (exposureState != null && (liveDataLIZLLL = RipsLiveDataDslKt.LIZLLL(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.EmojiWidgetUI.listenCurSelectedChannel.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717500ugb) obj).LJFF);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.EmojiWidgetUI.listenCurSelectedChannel.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717500ugb) obj).LJ);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.EmojiWidgetUI.listenCurSelectedChannel.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1717500ugb) obj).LIZLLL;
            }
        }, (AnonymousClass4) new Function3<Integer, Integer, Integer, Triple<? extends Integer, ? extends Integer, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.EmojiWidgetUI.listenCurSelectedChannel.4
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Triple<? extends Integer, ? extends Integer, ? extends Integer> invoke(Integer num, Integer num2, Integer num3) {
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                return new Triple<>(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), num3);
            }
        })) != null) {
            liveDataLIZLLL.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0D(new ALambdaS918S0100000_34(this, 287)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, X.InterfaceC1717760uh1
    public boolean canSelfShow() {
        Integer numValueOf;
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
        boolean zLIZ = C1718810uii.LIZ(this.inputPanelParams.LIZ);
        LiveData<List<MediaModel>> liveDataExposeState = getAlbumQuickSendApi().exposeState();
        if (liveDataExposeState != null) {
            value2 = liveDataExposeState.getValue();
        }
        if ((!C1748690vUu.LIZIZ(value2) || zLIZ) && ((value = getDrawerApi().getExposureState().getValue()) == null || value.LJ != 5)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public AbstractC1718440ui7 generateChannel() {
        C1718460ui9 c1718460ui9 = new C1718460ui9(this.inputPanelParams);
        c1718460ui9.LJII = true;
        c1718460ui9.LJI = true;
        Lazy lazy = ImInputDrawerExp.LIZ;
        if (ImInputDrawerExp.LIZIZ(Integer.valueOf(this.inputPanelParams.LIZ.getChatType()))) {
            Context context = (Context) getInjectionAware().get(Context.class, null);
            String name = EmojiWidgetUI.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            ImTask.callInBackground(name, new ACallableS127S0200000_34(c1718460ui9, context, 12));
        }
        return c1718460ui9;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        this.view = viewOnCreateView;
        Intrinsics.checkNotNull(viewOnCreateView);
        return viewOnCreateView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.EmojiWidgetApi
    public void performClick(boolean z) {
        boolean z2;
        InputChannelItemView channelItemView;
        View view = this.view;
        if (view != null) {
            if (view.isSelected() && view.isActivated()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 != z && (channelItemView = getChannelItemView()) != null) {
                channelItemView.performClick();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void onChannelClicked(View view, AbstractC1718440ui7 abstractC1718440ui7) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((EmojiWidgetLogic) getLogic()).onChannelClick(view, abstractC1718440ui7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EmojiWidgetUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        DisplayTiming displayTiming2 = displayTiming;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.High, displayTiming2 == null ? DisplayTiming.WithFirstFrame : displayTiming2);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.inputPanelParams = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        this.albumQuickSendApi$delegate = getInjectionAware().LJIIIZ(this, AlbumQuickSendApi.class, null);
        this.singleEnterChatRequestServiceLogic$delegate = getInjectionAware().LJI(this, AbsEnterChatRequestServiceLogic.class, null);
    }
}

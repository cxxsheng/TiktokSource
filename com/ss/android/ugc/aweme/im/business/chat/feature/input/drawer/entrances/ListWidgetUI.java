package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.AbstractC1718440ui7;
import X.C1179604ch;
import X.C1712990uZK;
import X.C1713430ua2;
import X.C1717500ugb;
import X.C1718260uhp;
import X.C1748690vUu;
import X.C1798806uN;
import X.C1858710yMM;
import X.C777150UTu;
import X.InterfaceC1728110uxi;
import Y.ACallableS127S0200000_34;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendApi;
import com.ss.android.ugc.aweme.im.consult.IMConsultViewModel;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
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
public final class ListWidgetUI extends AbsWidgetUI<ListWidgetLogic, C777150UTu> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty albumQuickSendApi$delegate;
    public C1712990uZK consultConfig;
    public final InputPanelParams inputPanelParams;
    public final SessionInfo sessionInfo;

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
    public C777150UTu initialState() {
        return new C777150UTu(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C777150UTu provideInitialState() {
        return new C777150UTu(0);
    }

    public final AlbumQuickSendApi getAlbumQuickSendApi() {
        return (AlbumQuickSendApi) this.albumQuickSendApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public ListWidgetLogic provideLogic() {
        return new ListWidgetLogic(getInjectionAware());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ListWidgetUI.class, "albumQuickSendApi", "getAlbumQuickSendApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickalbum/AlbumQuickSendApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void listenCurSelectedChannel() {
        LiveData liveDataLIZLLL;
        LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
        if (exposureState != null && (liveDataLIZLLL = RipsLiveDataDslKt.LIZLLL(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.ListWidgetUI.listenCurSelectedChannel.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717500ugb) obj).LJFF);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.ListWidgetUI.listenCurSelectedChannel.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717500ugb) obj).LJ);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.ListWidgetUI.listenCurSelectedChannel.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1717500ugb) obj).LIZLLL;
            }
        }, (AnonymousClass4) new Function3<Integer, Integer, Integer, Triple<? extends Integer, ? extends Integer, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.ListWidgetUI.listenCurSelectedChannel.4
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Triple<? extends Integer, ? extends Integer, ? extends Integer> invoke(Integer num, Integer num2, Integer num3) {
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                return new Triple<>(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), num3);
            }
        })) != null) {
            liveDataLIZLLL.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1179604ch(new ALambdaS918S0100000_34(this, 291)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        NextLiveData<C1712990uZK> nextLiveDataYk1;
        super.onAttach();
        IMConsultViewModel iMConsultViewModelLIZJ = C1713430ua2.LIZJ((Fragment) getInjectionAware().get(Fragment.class, null));
        if (iMConsultViewModelLIZJ != null && (nextLiveDataYk1 = iMConsultViewModelLIZJ.Yk1()) != null) {
            nextLiveDataYk1.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1179604ch(new ALambdaS918S0100000_34(this, 292)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, X.InterfaceC1717760uh1
    public boolean canSelfShow() {
        IMConsultSessionInfo iMConsultSessionInfo;
        LiveData<C1717500ugb> exposureState;
        LiveData<List<MediaModel>> liveDataExposeState;
        List<MediaModel> value;
        C1717500ugb value2;
        SessionInfo sessionInfo = this.inputPanelParams.LIZ;
        List<C1798806uN> listLIZ = null;
        if (sessionInfo instanceof IMConsultSessionInfo) {
            iMConsultSessionInfo = (IMConsultSessionInfo) sessionInfo;
        } else {
            iMConsultSessionInfo = null;
        }
        if (iMConsultSessionInfo != null) {
            long consultRole = iMConsultSessionInfo.getConsultRole();
            int i = C1858710yMM.LIZ;
            if (C1858710yMM.LIZIZ == ((int) consultRole)) {
                C1712990uZK c1712990uZK = this.consultConfig;
                if (c1712990uZK != null) {
                    listLIZ = c1712990uZK.LIZ();
                }
                if (C1748690vUu.LIZIZ(listLIZ) && (((exposureState = getDrawerApi().getExposureState()) == null || (value2 = exposureState.getValue()) == null || value2.LJ != 5) && ((liveDataExposeState = getAlbumQuickSendApi().exposeState()) == null || (value = liveDataExposeState.getValue()) == null || value.isEmpty()))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public AbstractC1718440ui7 generateChannel() {
        C1718260uhp c1718260uhp = new C1718260uhp(this.inputPanelParams);
        c1718260uhp.LJII = true;
        c1718260uhp.LJI = true;
        Lazy lazy = ImInputDrawerExp.LIZ;
        if (ImInputDrawerExp.LIZIZ(Integer.valueOf(this.inputPanelParams.LIZ.getChatType()))) {
            Context context = (Context) getInjectionAware().get(Context.class, null);
            String name = ListWidgetUI.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            ImTask.callInBackground(name, new ACallableS127S0200000_34(c1718260uhp, context, 15));
        }
        return c1718260uhp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void onChannelClicked(View view, AbstractC1718440ui7 abstractC1718440ui7) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((ListWidgetLogic) getLogic()).onChannelClick(view, abstractC1718440ui7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ListWidgetUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        DisplayTiming displayTiming2 = displayTiming;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.High, displayTiming2 == null ? DisplayTiming.WithFirstFrame : displayTiming2);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.inputPanelParams = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
        this.albumQuickSendApi$delegate = getInjectionAware().LJIIIZ(this, AlbumQuickSendApi.class, null);
    }
}

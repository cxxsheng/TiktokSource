package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import X.AbstractC1718440ui7;
import X.C0K0E;
import X.C1717500ugb;
import X.C1718250uho;
import X.C777200UTz;
import X.InterfaceC1728110uxi;
import android.app.Activity;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABFeaturePanelExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView;
import com.ss.android.ugc.aweme.im.business.chat.feature.playpanel.FeaturePanelChannelItemView;
import com.ss.android.ugc.aweme.im.business.chat.feature.playpanel.FeaturePanelDataManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.Triple;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes29.dex */
public class FeatureWidgetUI extends AbsWidgetUI<FeatureWidgetLogic, C777200UTz> {
    public boolean hasAnimated;
    public final InputPanelParams inputPanelParams;

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1acd;
    }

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

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, X.InterfaceC1717760uh1
    public AbstractC1718440ui7 exposureChannel() {
        return getChannel();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public AbstractC1718440ui7 generateChannel() {
        return new C1718250uho(this.inputPanelParams);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C777200UTz initialState() {
        return new C777200UTz(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C777200UTz provideInitialState() {
        return new C777200UTz(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public FeatureWidgetLogic provideLogic() {
        return new FeatureWidgetLogic(getInjectionAware());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void listenCurSelectedChannel() {
        LiveData liveDataLIZLLL;
        LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
        if (exposureState != null && (liveDataLIZLLL = RipsLiveDataDslKt.LIZLLL(exposureState, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.FeatureWidgetUI.listenCurSelectedChannel.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717500ugb) obj).LJFF);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.FeatureWidgetUI.listenCurSelectedChannel.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1717500ugb) obj).LJ);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.FeatureWidgetUI.listenCurSelectedChannel.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1717500ugb) obj).LIZLLL;
            }
        }, (AnonymousClass4) new Function3<Integer, Integer, Integer, Triple<? extends Integer, ? extends Integer, ? extends Integer>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.FeatureWidgetUI.listenCurSelectedChannel.4
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Triple<? extends Integer, ? extends Integer, ? extends Integer> invoke(Integer num, Integer num2, Integer num3) {
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                return new Triple<>(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), num3);
            }
        })) != null) {
            liveDataLIZLLL.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0E(new ALambdaS918S0100000_34(this, 288)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        FeaturePanelDataManager featurePanelDataManager = FeaturePanelDataManager.LIZ;
        String conversationId = this.inputPanelParams.LIZ.getConversationId();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (FeaturePanelDataManager.LIZJ == null) {
            FeaturePanelDataManager.LIZIZ.remove(conversationId);
            FeaturePanelDataManager.LIZLLL.evictAll();
        }
        FeaturePanelDataManager.LIZJ = null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, X.InterfaceC1717760uh1
    public boolean canSelfShow() {
        String str;
        C1717500ugb value;
        if (!ABFeaturePanelExp.LIZ()) {
            return false;
        }
        if (!ABFeaturePanelExp.LIZIZ(this.inputPanelParams.LIZ)) {
            IMLog2.LJIIJ(IMModuleTag.FeturePanel, "canSelfShow() is false by sessionInfo", null);
            return false;
        }
        LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
        if (exposureState != null && (value = exposureState.getValue()) != null) {
            str = value.LIZ;
        } else {
            str = null;
        }
        boolean zCheckChannelShow = checkChannelShow(str);
        IMModuleTag iMModuleTag = IMModuleTag.FeturePanel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append("#canSelfShow():");
        sb.append(zCheckChannelShow);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return zCheckChannelShow;
    }

    private final boolean checkChannelShow(String str) {
        return getChannel().LJIIIIZZ(str, (Activity) getInjectionAware().get(Activity.class, null));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI, X.InterfaceC1717760uh1
    public void onChatInfoReady(SessionInfo sessionInfo) {
        FeaturePanelChannelItemView featurePanelChannelItemView;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (getMyView().getVisibility() == 0 && !this.hasAnimated) {
            this.hasAnimated = true;
            InputChannelItemView channelItemView = getChannelItemView();
            if ((channelItemView instanceof FeaturePanelChannelItemView) && (featurePanelChannelItemView = (FeaturePanelChannelItemView) channelItemView) != null) {
                featurePanelChannelItemView.LJIIL(sessionInfo);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.AbsWidgetUI
    public void onChannelClicked(View view, AbstractC1718440ui7 abstractC1718440ui7) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((FeatureWidgetLogic) getLogic()).onChannelClick(view, abstractC1718440ui7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FeatureWidgetUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        DisplayTiming displayTiming2 = displayTiming;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.Low, displayTiming2 == null ? DisplayTiming.Lazy : displayTiming2);
        this.inputPanelParams = (InputPanelParams) getInjectionAware().get(InputPanelParams.class, null);
    }
}

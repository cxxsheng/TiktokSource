package com.ss.android.ugc.aweme.tools.external.mpf;

import X.C01Z8;
import X.C039G;
import X.C0O4K;
import X.C2209831BUc;
import X.C788130Up6;
import X.InterfaceC1340580ksf;
import X.InterfaceC996303oE;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.global.config.settings.pojo.SuperEntranceConfig;
import com.ss.android.ugc.aweme.service.HomepageDetailService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.specialplus.ISpecialPlusService;
import com.ss.android.ugc.aweme.services.specialplus.PlusStatus;
import com.ss.android.ugc.aweme.services.superentrance.SuperEntranceEvent;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes22.dex */
public final class MPFSuperEntranceComponent extends BaseComponent<ViewModel> implements InterfaceC996303oE {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(4);
        a = arrayList;
        State state = State.BEFORE_SUPER_ON_CREATE;
        arrayList.add(new C0O4K(101, 0, state, true, "beforeSuperOnCreate"));
        arrayList.add(new C0O4K(102, 0, state, false, "beforeSuperOnCreateMain"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(104, 0, State.BOTTOM_TAB_CLICK, false, "onBottomTabClick"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFSuperEntranceComponent";
    }

    @Override // X.InterfaceC996303oE
    public final void sH() {
        C2209831BUc.LIZ.LIZJ(3, null, true);
    }

    @Override // X.InterfaceC996303oE
    public final void zq(String str) {
        C2209831BUc.LIZ.LIZJ(4, str, false);
    }

    @Subscribe
    public final void onSuperEntranceEvent(SuperEntranceEvent superEntranceEvent) {
        boolean z;
        String tryTip;
        if (superEntranceEvent == null) {
            return;
        }
        boolean z2 = true;
        if (superEntranceEvent.getShow()) {
            String strLJI = HomepageDetailService.LIZ().LJI(getActivity());
            int type = superEntranceEvent.getType();
            if (type != 1) {
                if (type != 3) {
                    if (type == 4 && C2209831BUc.LIZ.getSpecialPlusV2Status() == PlusStatus.NONE) {
                        zq(strLJI);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", strLJI);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("super_entrance_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.mpf.MPFSuperEntranceComponent", "com.ss.android.ugc.aweme.tools.external.mpf.MPFSuperEntranceComponent", "onSuperEntranceEvent", "(Lcom/ss/android/ugc/aweme/services/superentrance/SuperEntranceEvent;)V", "0");
                        return;
                    }
                    return;
                }
                if (C2209831BUc.LJIILIIL()) {
                    return;
                }
                ISpecialPlusService iSpecialPlusServiceSpecialPlusService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).specialPlusService();
                String specialPlusTips = iSpecialPlusServiceSpecialPlusService.getSpecialPlusTips();
                if (!TextUtils.isEmpty(specialPlusTips) && !iSpecialPlusServiceSpecialPlusService.isSpecialPlusTipsShowed()) {
                    C2209831BUc.LIZ.Rd(specialPlusTips, 5000L);
                    iSpecialPlusServiceSpecialPlusService.setSpecialPlusTipsShowed();
                }
                C2209831BUc.LIZ.LIZJ(3, null, true);
                iSpecialPlusServiceSpecialPlusService.setSpecialPlusShowed();
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", strLJI);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("super_entrance_icon_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.tools.external.mpf.MPFSuperEntranceComponent", "com.ss.android.ugc.aweme.tools.external.mpf.MPFSuperEntranceComponent", "onSuperEntranceEvent", "(Lcom/ss/android/ugc/aweme/services/superentrance/SuperEntranceEvent;)V", "0");
                return;
            }
            try {
                SuperEntranceConfig superEntranceConfig = C01Z8.LIZIZ.LIZ.getSuperEntranceConfig();
                Intrinsics.checkNotNullExpressionValue(superEntranceConfig, "getSuperEntranceConfig(...)");
                tryTip = superEntranceConfig.getTryTip();
            } catch (NullValueException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.mp.mpf3", "osup2ente", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                tryTip = "";
            }
            EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder3.appendParam("enter_from", strLJI);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("super_entrance_icon_show", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.tools.external.mpf.MPFSuperEntranceComponent", "com.ss.android.ugc.aweme.tools.external.mpf.MPFSuperEntranceComponent", "onSuperEntranceEvent", "(Lcom/ss/android/ugc/aweme/services/superentrance/SuperEntranceEvent;)V", "0");
            InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
            InterfaceC1340580ksf interfaceC1340580ksf2 = C2209831BUc.LIZ;
            interfaceC1340580ksf2.Sd(tryTip, 5000L);
            interfaceC1340580ksf2.LIZJ(1, null, true);
            return;
        }
        InterfaceC1340580ksf interfaceC1340580ksf3 = C2209831BUc.LIZ;
        if (interfaceC1340580ksf3.LJIIJ() && superEntranceEvent.getType() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!C2209831BUc.LJIILIIL() || superEntranceEvent.getType() != 3) {
            z2 = false;
        }
        if (z || z2) {
            return;
        }
        interfaceC1340580ksf3.LIZIZ();
        interfaceC1340580ksf3.LJIIIIZZ();
        interfaceC1340580ksf3.Ud();
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBusWrapper.register(this);
            return;
        }
        if (i == 102) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(InterfaceC996303oE.class, this, activity);
            return;
        }
        if (i == 103) {
            EventBusWrapper.unregister(this);
        } else if (i == 104) {
            C2209831BUc.LIZ.LIZIZ();
        }
    }
}

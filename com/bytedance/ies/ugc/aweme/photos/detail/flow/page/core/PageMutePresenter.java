package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.core;

import X.AbstractC1071370dsS;
import X.C1071660dsv;
import X.C1072200dtn;
import X.C144600a9;
import X.C506740JnJ;
import X.InterfaceC1068150dnG;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public final class PageMutePresenter extends AbstractC1071370dsS implements IMuteModeChangeListener {
    public static Boolean j;
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS864S0100000_33(this, 92), null);
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1072200dtn.class), new ALambdaS864S0100000_33((InterfaceC1068150dnG) this, 93), null);

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        MuteModeService.LIZIZ.removeMuteStatusChangeListener(this);
    }

    public final C1072200dtn LJJIZ() {
        return (C1072200dtn) this.i.getValue();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        MuteModeService muteModeService = MuteModeService.LIZIZ;
        boolean zBooleanValue = true;
        if (muteModeService.LIZIZ()) {
            LJJIZ().Yk1(true);
        } else {
            Boolean muteBGM = LJJIJL().getMuteBGM();
            if (muteBGM != null) {
                LJJIZ().Yk1(muteBGM.booleanValue());
            } else if (!C144600a9.LIZ) {
                C1072200dtn c1072200dtnLJJIZ = LJJIZ();
                Boolean bool = j;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                }
                c1072200dtnLJJIZ.Yk1(zBooleanValue);
            } else {
                LJJIZ().Yk1(true);
            }
        }
        ((C1071660dsv) this.h.getValue()).i.LIZLLL(getOwner(), new C506740JnJ(new ALambdaS908S0100000_24(this, 69)));
        muteModeService.addMuteStatusChangeListener(this);
        if (!C144600a9.LIZ) {
            if (LJJIJL().getMuteBGM() == null) {
                LJJIZ().a.LJFF(getOwner(), new C506740JnJ(AFLambdaS391S0000000_33.get$arr$(31)));
            }
            LJJIZ().a.LIZLLL(getOwner(), new C506740JnJ(AFLambdaS391S0000000_33.get$arr$(32)));
        }
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
    public final void onMuteModeHearVoiceStatusChanged(boolean z) {
        IMuteModeChangeListener.DefaultImpls.onMuteModeHearVoiceStatusChanged(this, z);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
    public final void onMuteModeStatusChanged(int i) {
        if (i != 0) {
            if (i == 1) {
                LJJIZ().Yk1(true);
                return;
            }
            return;
        }
        LJJIZ().Yk1(false);
    }
}

package com.ss.android.ugc.aweme.mute.api;

import X.C0L1Y;
import X.C1DV8;
import X.InterfaceC1277160jEN;
import android.view.View;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MuteModeService implements IMuteModeService {
    public static final MuteModeService LIZIZ = new MuteModeService();
    public final /* synthetic */ IMuteModeService LIZ = MuteModeServiceImpl.LJJ();

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LIZ(String msg, String[] channel) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.LIZ.LIZ(msg, channel);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LIZJ() {
        this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final boolean LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final boolean LJ(int i) {
        return this.LIZ.LJ(i);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final QUIModule LJFF(boolean z) {
        return this.LIZ.LJFF(z);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final InterfaceC1277160jEN LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final boolean LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final C1DV8 LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LJIIIZ(int i, Boolean bool, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ.LJIIIZ(i, bool, enterMethod);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final boolean LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LJIIJJI(boolean z, String str, Integer num, Boolean bool) {
        this.LIZ.LJIIJJI(z, str, num, bool);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final Class<?> LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LJIILIIL(String[] channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.LIZ.LJIILIIL(channel);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LJIILJJIL() {
        this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final QIPresenter LJIILL(boolean z, C0L1Y c0l1y) {
        return this.LIZ.LJIILL(z, c0l1y);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final Object LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LJIIZILJ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.LJIIZILJ(i, view);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LJIJ(boolean z) {
        this.LIZ.LJIJ(z);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final void LJIJI(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.LJIJI(i, view);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final boolean LJIJJ() {
        return this.LIZ.LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final boolean LJIJJLI() {
        return this.LIZ.LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final boolean LJIL() {
        return this.LIZ.LJIL();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public void addMuteStatusChangeListener(IMuteModeChangeListener iMuteModeChangeListener) {
        this.LIZ.addMuteStatusChangeListener(iMuteModeChangeListener);
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public final List<LegoTask> createAppLaunchLegoTask() {
        return this.LIZ.createAppLaunchLegoTask();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public IMuteRemindManager getMuteRemindManager() {
        return this.LIZ.getMuteRemindManager();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public boolean isMuteExperimentOpen() {
        return this.LIZ.isMuteExperimentOpen();
    }

    @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeService
    public void removeMuteStatusChangeListener(IMuteModeChangeListener iMuteModeChangeListener) {
        this.LIZ.removeMuteStatusChangeListener(iMuteModeChangeListener);
    }
}

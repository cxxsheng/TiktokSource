package com.ss.android.ugc.aweme.mute.api;

import X.C0L1Y;
import X.C1DV8;
import X.InterfaceC1277160jEN;
import android.view.View;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.LegoTask;
import java.util.List;

/* loaded from: classes44.dex */
public interface IMuteModeService {
    void LIZ(String str, String[] strArr);

    boolean LIZIZ();

    void LIZJ();

    boolean LIZLLL();

    boolean LJ(int i);

    QUIModule LJFF(boolean z);

    InterfaceC1277160jEN LJI();

    boolean LJII();

    C1DV8 LJIIIIZZ();

    void LJIIIZ(int i, Boolean bool, String str);

    boolean LJIIJ();

    void LJIIJJI(boolean z, String str, Integer num, Boolean bool);

    Class<?> LJIIL();

    void LJIILIIL(String[] strArr);

    void LJIILJJIL();

    QIPresenter LJIILL(boolean z, C0L1Y c0l1y);

    Object LJIILLIIL();

    void LJIIZILJ(int i, View view);

    void LJIJ(boolean z);

    void LJIJI(int i, View view);

    boolean LJIJJ();

    boolean LJIJJLI();

    boolean LJIL();

    void addMuteStatusChangeListener(IMuteModeChangeListener iMuteModeChangeListener);

    List<LegoTask> createAppLaunchLegoTask();

    IMuteRemindManager getMuteRemindManager();

    boolean isMuteExperimentOpen();

    void removeMuteStatusChangeListener(IMuteModeChangeListener iMuteModeChangeListener);

    /* loaded from: classes45.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void setGlobalMuteExternal$default(IMuteModeService iMuteModeService, boolean z, Integer num, Boolean bool, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    num = null;
                }
                if ((i & 4) != 0) {
                    bool = Boolean.FALSE;
                }
                if ((i & 8) != 0) {
                    str = null;
                }
                iMuteModeService.LJIIJJI(z, str, num, bool);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setGlobalMuteExternal");
        }
    }
}

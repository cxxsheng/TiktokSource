package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.service;

import X.C1668970tQK;
import X.C1669160tQd;
import X.C854450XXc;
import android.content.Context;
import androidx.lifecycle.LiveData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PIPDisableLongPressEntranceExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PadPIPExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PhonePIPExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.helper.PadPIPHelper;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.keva.PadPIPKeva;
import com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PadPIPServiceImpl implements IPadPIPService {
    public static volatile PadPIPServiceImpl LIZ;

    public static PadPIPServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (PadPIPServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PadPIPServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final boolean LIZLLL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final void LJIIZILJ() {
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final void LJIL(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final Class<?> LJIJJLI() {
        return C854450XXc.class;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final void LJJIFFI() {
        PadPIPKeva.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final boolean LJIIJJI() {
        return PhonePIPExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final boolean LIZ() {
        PadPIPHelper.LIZ.getClass();
        return PadPIPHelper.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final boolean LJIIL() {
        PadPIPHelper.LIZ.getClass();
        return PadPIPHelper.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final boolean LJIILJJIL() {
        return !PadPIPKeva.LIZIZ().getBoolean("has_click_pip_guide_dialog_button", false);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final boolean LJIJ() {
        return ((Boolean) PIPDisableLongPressEntranceExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final String LJJ() {
        PadPIPHelper.LIZ.getClass();
        return PadPIPHelper.LJIILL.getValue();
    }

    public static IPadPIPService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadPIPService.class, false);
        if (serviceFromMap != null) {
            return (IPadPIPService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final boolean LIZJ() {
        PadPIPHelper.LIZ.getClass();
        if (!PadPIPHelper.LIZJ() || !PadPIPHelper.LJ(false) || AppMonitor.INSTANCE.isAppBackground() || !PadPIPHelper.LJI) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final void LJ() {
        PadPIPHelper.LIZ.getClass();
        ((LiveData) PadPIPHelper.LIZLLL.getValue()).postValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final void LJIIIZ() {
        PadPIPHelper.LIZ.getClass();
        ((LiveData) PadPIPHelper.LIZJ.getValue()).postValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final void LJIIJ() {
        PadPIPHelper.LIZ.getClass();
        if (!C1669160tQd.LIZIZ()) {
            PadPIPKeva.LJ("pad_pip_enable_key", true);
        } else {
            PadPIPKeva.LJ("pad_pip_enable_key", !PadPIPHelper.LIZ());
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final boolean LJIJJ() {
        boolean z;
        if (((Number) PadPIPExperiment.LIZ.getValue()).intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final void LJJI() {
        PadPIPHelper.LIZ.getClass();
        if (!C1669160tQd.LIZIZ()) {
            Context mainActivity = ActivityStack.getMainActivity();
            if (!(mainActivity instanceof Context) || mainActivity == null) {
                mainActivity = AppContextManager.INSTANCE.getApplicationContext();
            }
            if (!C1669160tQd.LIZ(mainActivity)) {
                PadPIPHelper.LJFF();
            }
            PadPIPKeva.LIZIZ().storeString("msg_pip_last_jump_to_setting_from", "setting");
            PadPIPKeva.LIZIZ().storeInt("pad_pip_permissions_status", 0);
            PadPIPKeva.LJ("msg_pip_enable_key", true);
            return;
        }
        boolean z = !PadPIPHelper.LJ(false);
        PadPIPKeva.LJ("msg_pip_enable_key", z);
        PadPIPHelper.LJ(true);
        C1668970tQK.LJIILIIL(z);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final boolean LJIILL(boolean z) {
        PadPIPHelper.LIZ.getClass();
        return PadPIPHelper.LJ(z);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final boolean LJIJI(Aweme aweme) {
        if (aweme instanceof Aweme) {
            PadPIPHelper.LIZ.getClass();
            return PadPIPHelper.LIZLLL(aweme);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final void LJIILIIL(Function1<? super String, Unit> ops) {
        Intrinsics.checkNotNullParameter(ops, "ops");
        if (LJIIL()) {
            ops.invoke(C1668970tQK.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.pip.IPadPIPService
    public final void LJIILLIIL(String from, String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(from, "from");
        PadPIPHelper.LIZ.getClass();
        PadPIPHelper.LJI(from, str, map);
    }
}

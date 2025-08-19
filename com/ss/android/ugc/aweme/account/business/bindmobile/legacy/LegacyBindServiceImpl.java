package com.ss.android.ugc.aweme.account.business.bindmobile.legacy;

import X.C0VKM;
import X.C0VR5;
import X.C1G9N;
import X.C1G9P;
import X.C1G9Q;
import X.C1G9R;
import X.C1G9S;
import X.C815930Vsq;
import Y.ACListenerS552S0100000_28;
import Y.ACListenerS74S1100000_24;
import android.app.AlertDialog;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.ILegacyBindService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* loaded from: classes47.dex */
public class LegacyBindServiceImpl implements ILegacyBindService {
    public static volatile LegacyBindServiceImpl LIZ;

    public static LegacyBindServiceImpl LJIIJJI() {
        if (LIZ == null) {
            synchronized (LegacyBindServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LegacyBindServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILegacyBindService
    public final boolean LJFF() {
        return C1G9R.LIZLLL().LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILegacyBindService
    public final boolean needBindMobile() {
        return C0VKM.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILegacyBindService
    public final C1G9S LIZIZ() {
        return C1G9R.LIZLLL().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILegacyBindService
    public final C1G9S LJI() {
        return C1G9R.LIZLLL().LIZ();
    }

    public static ILegacyBindService LJIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILegacyBindService.class, false);
        if (serviceFromMap != null) {
            return (ILegacyBindService) serviceFromMap;
        }
        return LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILegacyBindService
    public final C815930Vsq LJ() {
        try {
            return (C815930Vsq) SettingsManager.getInstance().getValue("third_login_bind_settings", C815930Vsq.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.bin2.leg.bin12", "gthipla1logset1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILegacyBindService
    public final DmtTextView LJII(Context context) {
        return C0VKM.LIZ(R.string.__res_0x7f110deb, context);
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILegacyBindService
    public final void LJIIIZ(boolean z) {
        C1G9R c1g9rLIZLLL = C1G9R.LIZLLL();
        if (z) {
            C1G9Q c1g9q = c1g9rLIZLLL.LIZLLL;
            if (c1g9q != null) {
                c1g9q.LIZLLL(System.currentTimeMillis());
                return;
            }
            return;
        }
        C1G9P c1g9p = c1g9rLIZLLL.LIZJ;
        if (c1g9p == null) {
            return;
        }
        c1g9p.LIZLLL(System.currentTimeMillis());
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILegacyBindService
    public final C0VR5 LIZ(int i) {
        C815930Vsq c815930Vsq;
        C1G9R c1g9rLIZLLL = C1G9R.LIZLLL();
        c1g9rLIZLLL.getClass();
        if (C0VKM.LIZIZ() && (c815930Vsq = c1g9rLIZLLL.LIZ) != null && c815930Vsq.LIZIZ() != null) {
            for (C0VR5 c0vr5 : c1g9rLIZLLL.LIZ.LIZIZ()) {
                if (c0vr5.LIZJ() == i) {
                    return c0vr5;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILegacyBindService
    public final boolean LIZJ(boolean z) {
        C1G9R c1g9rLIZLLL = C1G9R.LIZLLL();
        c1g9rLIZLLL.getClass();
        if (C0VKM.LIZIZ()) {
            if (z) {
                C1G9Q c1g9q = c1g9rLIZLLL.LIZLLL;
                if (c1g9q != null && c1g9q.LIZ(System.currentTimeMillis())) {
                    return true;
                }
                return false;
            }
            C1G9P c1g9p = c1g9rLIZLLL.LIZJ;
            if (c1g9p != null && c1g9p.LIZ(System.currentTimeMillis())) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.1G9Q] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.1G9P] */
    @Override // com.ss.android.ugc.aweme.account.service.ILegacyBindService
    public final void LIZLLL(C815930Vsq c815930Vsq) {
        C1G9R c1g9rLIZLLL = C1G9R.LIZLLL();
        c1g9rLIZLLL.LIZ = c815930Vsq;
        if (c815930Vsq != null) {
            c1g9rLIZLLL.LIZIZ = true;
        }
        if (c1g9rLIZLLL.LIZ() != null) {
            final long jLIZJ = c1g9rLIZLLL.LIZ().LIZJ();
            final int iLJ = c1g9rLIZLLL.LIZ().LJ();
            c1g9rLIZLLL.LIZJ = new C1G9N(jLIZJ, iLJ) { // from class: X.1G9P
                @Override // X.C1G9N
                public final SharePrefCacheItem<Long> LIZIZ() {
                    return SharePrefCache.inst().getLastShowBindHintTime();
                }

                @Override // X.C1G9N
                public final SharePrefCacheItem<Integer> LIZJ() {
                    return SharePrefCache.inst().getShowBindHintCount();
                }
            };
        }
        if (c1g9rLIZLLL.LIZJ() != null) {
            final long jLIZJ2 = c1g9rLIZLLL.LIZJ().LIZJ();
            final int iLJ2 = c1g9rLIZLLL.LIZJ().LJ();
            c1g9rLIZLLL.LIZLLL = new C1G9N(jLIZJ2, iLJ2) { // from class: X.1G9Q
                @Override // X.C1G9N
                public final SharePrefCacheItem<Long> LIZIZ() {
                    return SharePrefCache.inst().getLastShowProfileBindHintTime();
                }

                @Override // X.C1G9N
                public final SharePrefCacheItem<Integer> LIZJ() {
                    return SharePrefCache.inst().getShowProfileBindHintCount();
                }
            };
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.ILegacyBindService
    public final void LJIIIIZZ(Context context, int i, Runnable runnable) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setCustomTitle(C0VKM.LIZ(i, context)).setNegativeButton(R.string.__res_0x7f110dcf, new ACListenerS552S0100000_28(runnable, 0)).setPositiveButton(R.string.__res_0x7f110dd2, new ACListenerS74S1100000_24(context, 0)).setCancelable(false);
        AlertDialog alertDialogCreate = builder.create();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", UGCMonitor.EVENT_COMMENT);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("phone_bundling_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.business.bindmobile.legacy.BindUtils", "com.ss.android.ugc.aweme.account.business.bindmobile.legacy.BindUtils", "createDialog", "(Landroid/content/Context;ILjava/lang/Runnable;Ljava/lang/String;)V", ProfileManager.VERSION);
        alertDialogCreate.getButton(-1).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0601f4));
        alertDialogCreate.getButton(-2).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextReverse3));
    }
}

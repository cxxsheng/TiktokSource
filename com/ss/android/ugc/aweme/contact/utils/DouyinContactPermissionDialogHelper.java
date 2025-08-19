package com.ss.android.ugc.aweme.contact.utils;

import X.C1146020for;
import X.C19350910gS;
import X.C19351010gT;
import X.C19351310gW;
import X.C19352310gg;
import X.C978530bSi;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS312S0300000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class DouyinContactPermissionDialogHelper {
    public final Lazy LIZ;

    public final void LIZ() {
        C19351010gT.LIZ(LIZIZ());
    }

    public final boolean LIZIZ() {
        boolean zLIZIZ = C19351010gT.LIZIZ();
        C19351010gT.LIZ(zLIZIZ);
        return zLIZIZ;
    }

    public final void LIZLLL() {
        final AbstractDialog abstractDialog;
        if (!LIZIZ() || (abstractDialog = ((C19351310gW) this.LIZ.getValue()).LIZJ) == null) {
            return;
        }
        long longValue = SettingsManager.getInstance().getLongValue("contacts_dialog_launch_delay", 0L);
        if (longValue <= 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(abstractDialog);
        } else {
            C978530bSi.LIZ.getClass();
            C978530bSi.LIZIZ.postDelayed(new Runnable() { // from class: X.0KFK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(abstractDialog);
                }
            }, longValue);
        }
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("friend_alert");
        mobClickObtain.setLabelName("show");
        MobClickHelper.onEvent(mobClickObtain);
        int i = 0;
        EventBusWrapper.post(new C19352310gg(0, (String) null, 6));
        Keva keva = C19350910gS.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva2 = C19350910gS.LIZIZ;
        keva2.storeLong("keva_upload_contacts_notice_last_show_time_did", jCurrentTimeMillis);
        if (!TextUtils.isEmpty(C19350910gS.LIZ())) {
            keva2.storeLong(C19350910gS.LIZ(), jCurrentTimeMillis);
        }
        if (!TextUtils.isEmpty(C19350910gS.LIZ())) {
            i = C19350910gS.LIZJ.getInt(C19350910gS.LIZ(), 0);
        }
        int i2 = i + 1;
        if (!TextUtils.isEmpty(C19350910gS.LIZ())) {
            C19350910gS.LIZJ.storeInt(C19350910gS.LIZ(), i2);
        }
    }

    public final void LIZJ(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C19351310gW c19351310gW = (C19351310gW) this.LIZ.getValue();
        c19351310gW.getClass();
        c19351310gW.LIZLLL = callback;
    }

    public DouyinContactPermissionDialogHelper(Context context, C1146020for mobParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS312S0300000_38(context, mobParams, this, 0));
    }
}

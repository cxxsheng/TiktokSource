package com.ss.android.ugc.aweme.shortvideo.uikit.factory;

import X.C1257840ijD;
import X.C1883200yzr;
import X.InterfaceC1883190yzq;
import X.InterfaceC679930Qey;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class CreativeStyleProgressFactory {
    public static final CreativeStyleProgressFactory LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1257840ijD LIZJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CreativeStyleProgressFactory.class, "styleProgressService", "getStyleProgressService()Lcom/ss/android/ugc/aweme/shortvideo/uikit/ICreativeStyleProgressService;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new CreativeStyleProgressFactory();
        LIZJ = new C1257840ijD(AFLambdaS335S0000000_37.get$arr$(670));
    }

    @JvmStatic
    public static final InterfaceC679930Qey LIZ(Context context, int i, CreativeStyleProgressBuilder builder) {
        C1883200yzr c1883200yzrLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.LIZ.LJIIL = i;
        CreativeStyleProgressFactory creativeStyleProgressFactory = LIZ;
        creativeStyleProgressFactory.getClass();
        InterfaceC1883190yzq interfaceC1883190yzq = (InterfaceC1883190yzq) LIZJ.getValue(creativeStyleProgressFactory, LIZIZ[0]);
        if (interfaceC1883190yzq == null || (c1883200yzrLIZ = interfaceC1883190yzq.LIZ(context, builder)) == null) {
            final ProgressDialog progressDialog = new ProgressDialog(context);
            progressDialog.setMax(100);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(progressDialog, builder.LIZ.LJ);
            GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(progressDialog, builder.LIZ.LJI);
            progressDialog.setOnShowListener(builder.LIZ.LJFF);
            progressDialog.setCancelable(builder.LIZ.LIZLLL);
            progressDialog.setMessage(builder.LIZ.LIZJ);
            return new InterfaceC679930Qey() { // from class: X.0X1L
                @Override // X.InterfaceC679930Qey
                public final Dialog LIZ() {
                    return progressDialog;
                }

                @Override // X.InterfaceC679930Qey
                public final boolean isShowing() {
                    return progressDialog.isShowing();
                }

                @Override // X.InterfaceC679930Qey
                public final void show() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(progressDialog);
                }

                @Override // X.InterfaceC679930Qey
                public final void dismiss() {
                    try {
                        progressDialog.dismiss();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uik.fac.CreativeStyleProgressFactory$defaultProgress$1", "dis", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                @Override // X.InterfaceC679930Qey
                public final void T1(int i2) {
                    progressDialog.setProgress(i2);
                }
            };
        }
        return c1883200yzrLIZ;
    }
}

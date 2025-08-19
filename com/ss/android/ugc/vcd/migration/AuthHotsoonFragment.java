package com.ss.android.ugc.vcd.migration;

import X.C01Z8;
import X.C0BE8;
import X.C0BED;
import X.C0VO9;
import X.C0XNL;
import X.C808200VgN;
import X.C808260VgT;
import X.C808270VgU;
import X.C808280VgV;
import X.C808390Vgg;
import X.InterfaceC808220VgP;
import X.InterfaceC808240VgR;
import X.InterfaceC808300VgX;
import Y.ACListenerS535S0100000_6;
import Y.ACListenerS546S0100000_19;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.vcd.migration.AuthHotsoonFragment;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AuthHotsoonFragment extends C0BED implements View.OnClickListener, InterfaceC808220VgP<C808200VgN> {
    public static final /* synthetic */ int g = 0;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 607));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(986));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 608));

    @Override // X.C0BED, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/vcd/migration/AuthHotsoonFragment";
    }

    @Override // X.C0BED, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AuthHotsoonFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final C808270VgU vV() {
        return (C808270VgU) this.e.getValue();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            uV(this, view);
        } else {
            OperateMonitor.onClick(view, AuthHotsoonFragment.class.getName());
            uV(this, view);
        }
    }

    @Override // X.InterfaceC808220VgP
    public final void MQ(InterfaceC808300VgX interfaceC808300VgX) {
        final C808200VgN c808200VgN = (C808200VgN) interfaceC808300VgX;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResp, code: ");
        sb.append(Integer.valueOf(c808200VgN.LJ));
        sb.append(", message: ");
        sb.append(c808200VgN.LJFF);
        StringBuilderCache.release(sb);
        C0VO9.LIZJ(new Runnable() { // from class: X.0VgS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C808200VgN c808200VgN2 = c808200VgN;
                boolean z = false;
                if (c808200VgN2 != null && c808200VgN2.LJ == 0) {
                    z = true;
                }
                String str = null;
                if (z) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this._$_findCachedViewById(R.id.a_h_res_0x7f0a0c51), null);
                    Handler handler = (Handler) this.f.getValue();
                    final AuthHotsoonFragment authHotsoonFragment = this;
                    handler.postDelayed(new Runnable() { // from class: X.0BE9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AuthHotsoonFragment authHotsoonFragment2 = authHotsoonFragment;
                            Bundle arguments = authHotsoonFragment2.getArguments();
                            if (arguments == null) {
                                arguments = new Bundle();
                            }
                            arguments.putBoolean("import_followers", true);
                            arguments.putInt("next_step", 2);
                            FragmentActivity activity = authHotsoonFragment2.getActivity();
                            if (activity != null) {
                                ((C0BEA) ViewModelProviders.of(activity).get(C0BEA.class)).a.postValue(arguments);
                            }
                        }
                    }, 500L);
                    return;
                }
                Context context = this.getContext();
                C808200VgN c808200VgN3 = c808200VgN;
                if (c808200VgN3 != null) {
                    str = c808200VgN3.LJFF;
                }
                DmtToast.makeNegativeToast(context, str).show();
            }
        });
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01b0 A[PHI: r1
      0x01b0: PHI (r1v2 java.lang.String) = (r1v1 java.lang.String), (r1v21 java.lang.String), (r1v21 java.lang.String) binds: [B:56:0x01af, B:52:0x019f, B:22:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r11, android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.vcd.migration.AuthHotsoonFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void uV(AuthHotsoonFragment authHotsoonFragment, View view) {
        Integer numValueOf;
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        int i;
        int iLJ;
        String string;
        String string2;
        String string3;
        authHotsoonFragment.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.a_h_res_0x7f0a0c51) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                FragmentActivity activity = authHotsoonFragment.getActivity();
                Intrinsics.checkNotNull(activity);
                eventMapBuilderNewBuilder.appendParam("enter_from", (String) C0BE8.LIZ(activity).getValue());
                TrackerAttributionWrapper.LIZJ("vcd_fans_page_confirm", "com.ss.android.ugc.vcd.migration.AuthHotsoonFragment", "com.ss.android.ugc.vcd.migration.AuthHotsoonFragment", "com_ss_android_ugc_vcd_migration_AuthHotsoonFragment__onClick$___twin___", "(Landroid/view/View;)V", "0", eventMapBuilderNewBuilder.builder());
                String strLIZ = C808260VgT.LIZ(authHotsoonFragment.getContext());
                Object value = authHotsoonFragment.d.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                if (!((InterfaceC808240VgR) value).LIZIZ("HOTSOON")) {
                    DmtDialog.Builder builder = new DmtDialog.Builder(authHotsoonFragment.getContext());
                    FragmentActivity activity2 = authHotsoonFragment.getActivity();
                    if (activity2 == null) {
                        string3 = "";
                    } else {
                        string3 = activity2.getString(R.string.__res_0x7f11b65e, C808260VgT.LIZ(activity2));
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        try {
                            String titleNotInstall = C01Z8.LIZIZ.LIZ.getVcdV1ConfigInfo().getTitleNotInstall();
                            Intrinsics.checkNotNullExpressionValue(titleNotInstall, "getTitleNotInstall(...)");
                            string3 = titleNotInstall;
                        } catch (NullValueException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.vc.vcd", "gnot1ins3tit", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                        } catch (NullPointerException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.vc.vcd", "gnot1ins3tit", "java/lang/NullPointerException", ProfileManager.VERSION);
                        }
                    }
                    builder.setTitle(string3);
                    Context context = authHotsoonFragment.getContext();
                    Intrinsics.checkNotNull(context);
                    builder.setMessage(context.getString(R.string.__res_0x7f11398f));
                    builder.setPositiveButton(R.string.__res_0x7f111e60, (DialogInterface.OnClickListener) null);
                    builder.create().showDmtDialog();
                } else {
                    FragmentActivity activity3 = authHotsoonFragment.getActivity();
                    synchronized (ThirdApkUtils.class) {
                        try {
                            packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(activity3.getPackageManager(), "com.ss.android.ugc.live", 1);
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ut.thi1", "gpaci", "java/lang/Exception", ProfileManager.VERSION);
                            packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
                        }
                    }
                    if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                        i = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
                    } else {
                        i = -1;
                    }
                    C808390Vgg c808390VggLIZ = C808280VgV.LIZ();
                    if (c808390VggLIZ != null) {
                        iLJ = c808390VggLIZ.LJ();
                    } else {
                        iLJ = 0;
                    }
                    if (i < iLJ) {
                        DmtDialog.Builder builder2 = new DmtDialog.Builder(authHotsoonFragment.getContext());
                        FragmentActivity activity4 = authHotsoonFragment.getActivity();
                        if (activity4 == null) {
                            string = "";
                        } else {
                            string = activity4.getString(R.string.__res_0x7f113993);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            try {
                                String titleLowVersion = C01Z8.LIZIZ.LIZ.getVcdV1ConfigInfo().getTitleLowVersion();
                                Intrinsics.checkNotNullExpressionValue(titleLowVersion, "getTitleLowVersion(...)");
                                string = titleLowVersion;
                            } catch (NullValueException e4) {
                                CatcherTrace.reportThrowable(e4, "c.s.a.u.vc.vcd", "glowvetit", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            } catch (NullPointerException e5) {
                                CatcherTrace.reportThrowable(e5, "c.s.a.u.vc.vcd", "glowvetit", "java/lang/NullPointerException", ProfileManager.VERSION);
                            }
                        }
                        builder2.setTitle(string);
                        FragmentActivity activity5 = authHotsoonFragment.getActivity();
                        if (activity5 == null) {
                            string2 = "";
                        } else {
                            string2 = activity5.getString(R.string.__res_0x7f113992);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            try {
                                String textLowVersion = C01Z8.LIZIZ.LIZ.getVcdV1ConfigInfo().getTextLowVersion();
                                Intrinsics.checkNotNullExpressionValue(textLowVersion, "getTextLowVersion(...)");
                                string2 = textLowVersion;
                            } catch (NullValueException e6) {
                                CatcherTrace.reportThrowable(e6, "c.s.a.u.vc.vcd", "glowvedes1", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                            } catch (NullPointerException e7) {
                                CatcherTrace.reportThrowable(e7, "c.s.a.u.vc.vcd", "glowvedes1", "java/lang/NullPointerException", ProfileManager.VERSION);
                            }
                        }
                        builder2.setMessage(string2);
                        builder2.setPositiveButton(R.string.__res_0x7f111e60, (DialogInterface.OnClickListener) null);
                        builder2.create().showDmtDialog();
                    } else {
                        DmtDialog.Builder builder3 = new DmtDialog.Builder(authHotsoonFragment.getContext());
                        builder3.setTitle(R.string.tip);
                        builder3.setMessage(authHotsoonFragment.getString(R.string.__res_0x7f1137b0, strLIZ));
                        builder3.setPositiveButton(R.string.__res_0x7f114de2, new ACListenerS546S0100000_19(authHotsoonFragment, 42));
                        builder3.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
                        builder3.create().showDmtDialog();
                    }
                }
            } else if (numValueOf.intValue() == R.id.a_l_res_0x7f0a0c55) {
                DmtDialog.Builder builder4 = new DmtDialog.Builder(authHotsoonFragment.getContext());
                builder4.setTitle(authHotsoonFragment.getString(R.string.tip));
                builder4.setMessage(authHotsoonFragment.getString(R.string.__res_0x7f118409));
                builder4.setPositiveButton(R.string.__res_0x7f11258f, new ACListenerS535S0100000_6(authHotsoonFragment, 86));
                builder4.setNegativeButton(R.string.__res_0x7f115088, (DialogInterface.OnClickListener) null);
                builder4.create().showDmtDialog();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(authHotsoonFragment.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.vc.mig.AuthHotsoonFragment", "com_ss_android_ugc_vcd_migration_AuthHotsoonFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4429, viewGroup, false);
    }
}

package com.ss.android.ugc.aweme.update;

import X.C0I88;
import X.C19841812dR;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.IRecommendFeedRestoreService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.bean.RestoreScene;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedRestoreService;
import com.ss.android.ugc.aweme.update.ab.UpdateJumpInstallMobAB;
import com.ss.android.ugc.aweme.update.ab.UpdateJumpInstallSaveVideoToastAB;
import com.ss.android.ugc.aweme.update.ab.UpdateJumpInstallSaveVideoToastGravityAB;
import com.ss.android.ugc.aweme.update.ab.UpdateJumpInstallSaveVideoToastTextAB;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class UpdateTokenCertHelper {
    public static final UpdateTokenCertHelper LIZ = new UpdateTokenCertHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS337S0000000_39.get$arr$(775));

    public static boolean LIZLLL(int i) {
        boolean z;
        IRecommendFeedRestoreService iRecommendFeedRestoreServiceLJII = RecommendFeedRestoreService.LJII();
        RestoreScene restoreScene = RestoreScene.SCENE_UPDATE_APK;
        boolean zLIZLLL = iRecommendFeedRestoreServiceLJII.LIZLLL(restoreScene);
        RestoreScene restoreSceneLIZJ = RecommendFeedRestoreService.LJII().LIZJ();
        if (zLIZLLL && restoreSceneLIZJ == restoreScene) {
            z = true;
            ((Keva) LIZIZ.getValue()).storeInt("NEW_UPDATE_VERSION_CODE", i);
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("syncSaveFeedVideo syncResult:");
        sb.append(z);
        UpdateLogKt.LIZJ(StringBuilderCache.release(sb));
        return z;
    }

    public static void LIZJ(int i) {
        if (((Boolean) UpdateJumpInstallSaveVideoToastAB.LIZ.getValue()).booleanValue()) {
            if (!LIZLLL(i)) {
                UpdateLogKt.LIZJ("save fail, can't toast");
                return;
            }
            if (((Boolean) UpdateJumpInstallSaveVideoToastGravityAB.LIZ.getValue()).booleanValue()) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                Object systemService = applicationContext.getSystemService("layout_inflater");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
                View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.__res_0x7f0d4416, (ViewGroup) null);
                if (viewInflate == null) {
                    UpdateLogKt.LIZJ("toastView null, can't show toast");
                    return;
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
                if (textView == null) {
                    UpdateLogKt.LIZJ("textView null, can't show toast");
                    return;
                }
                Toast toast = new Toast(applicationContext);
                toast.setGravity(17, 0, 0);
                toast.setView(viewInflate);
                toast.setDuration(1);
                textView.setText((String) UpdateJumpInstallSaveVideoToastTextAB.LIZ.getValue());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), (String) UpdateJumpInstallSaveVideoToastTextAB.LIZ.getValue(), 1));
        }
    }

    public static void LIZ(Context context, File file, int i, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        if (((Boolean) UpdateJumpInstallMobAB.LIZ.getValue()).booleanValue()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", C19841812dR.LIZIZ.LJFF());
            eventMapBuilderNewBuilder.appendParam("by_user", z ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("target_version", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("update_jump_install", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.update.UpdateTokenCertHelper", "com.ss.android.ugc.aweme.update.UpdateTokenCertHelper", "mobJumpToInstall", "(ZI)V", "0");
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(1);
        intent.setDataAndType(C0I88.LIZ(context, file), "application/vnd.android.package-archive");
        intent.addFlags(268435456);
        AppJumpEntry.startActivity(context, intent, TokenCert.Companion.with("bpea-in_app_update_apk_install"));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.content.Context r5, java.io.File r6, final int r7, boolean r8) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "file"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.update.ab.UpdateInstallSaveVideoAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L42
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.update.ab.UpdateInstallSaveVideoJustRecommendAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3 = 0
            if (r0 == 0) goto L6c
            android.app.Activity r2 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            if (r0 != 0) goto L46
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "try save video failed. not in main, current:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.update.UpdateLogKt.LIZIZ(r0)
        L42:
            LIZ(r5, r6, r7, r8)
            return
        L46:
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto L50
            java.lang.String r3 = r0.rQ()
        L50:
            java.lang.String r0 = "homepage_hot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L6c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "try save video failed. not in recommend, current:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.update.UpdateLogKt.LIZIZ(r0)
            goto L42
        L6c:
            long r1 = (long) r7
            com.ss.android.ugc.aweme.update.UpdateManager r0 = com.ss.android.ugc.aweme.update.UpdateManager.LIZ
            r0.getClass()
            long r3 = com.ss.android.ugc.aweme.update.UpdateManager.LJ()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L9a
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "version error: newVersionCode:"
            r2.append(r0)
            r2.append(r7)
            java.lang.String r0 = " currentVersion:"
            r2.append(r0)
            long r0 = com.ss.android.ugc.aweme.update.UpdateManager.LJ()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.update.UpdateLogKt.LIZJ(r0)
            goto L42
        L9a:
            LIZJ(r7)     // Catch: java.lang.Exception -> L9e
            goto Lb4
        L9e:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.upd.UpdateTokenCertHelper"
            java.lang.String r0 = "trySaveVideo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "QUpdateSaveVideo"
            java.lang.String r0 = "showRemindPlayVideoToast error"
            com.ss.android.agilelogger.ALog.e(r1, r0, r4)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4)
        Lb4:
            com.ss.android.ugc.aweme.api.IHomepageComplexService r0 = com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl.LIZ()
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.antiaddic.AppStateReporter r1 = r0.LJFF()
            if (r1 == 0) goto L42
            X.12dQ r0 = new X.12dQ
            r0.<init>()
            r1.LIZJ(r0)
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.update.UpdateTokenCertHelper.LIZIZ(android.content.Context, java.io.File, int, boolean):void");
    }
}

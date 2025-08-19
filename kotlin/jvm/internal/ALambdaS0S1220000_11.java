package kotlin.jvm.internal;

import android.util.Log;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.settings.BdpSettingsEventHelper;
import com.bytedance.bdp.appbase.settings.SettingsModel;
import com.bytedance.bdp.appbase.settings.expose.BdpABManager;
import com.bytedance.bdp.appbase.settings.ipc.MainSettingsProvider;
import com.bytedance.bdp.appbase.settings.update.BdpAppSettingsUpdater;
import com.bytedance.bdp.appbase.settings.update.BdpMainSettingsUpdater;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public class ALambdaS0S1220000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1220000_11 aLambdaS0S1220000_11) {
        ((MainSettingsProvider) ((BdpAppSettingsUpdater) aLambdaS0S1220000_11.l2).LJFF.getValue()).updateSettings(((BdpAppSettingsUpdater) aLambdaS0S1220000_11.l2).LIZIZ, (Map) ((Function0) aLambdaS0S1220000_11.l1).invoke(), aLambdaS0S1220000_11.z3, aLambdaS0S1220000_11.s0, aLambdaS0S1220000_11.z4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1220000_11 aLambdaS0S1220000_11) {
        SettingsModel settingsModelLJI;
        SettingsModel settingsModelLoadSettingsModel = ((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LJII.loadSettingsModel();
        BdpMainSettingsUpdater bdpMainSettingsUpdater = (BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2;
        boolean z = aLambdaS0S1220000_11.z3;
        if (!NetUtil.isNetworkAvailable(bdpMainSettingsUpdater.LIZ)) {
            BdpLogger.i(bdpMainSettingsUpdater.LIZJ, "network not available");
        } else {
            if (!z) {
                if (settingsModelLoadSettingsModel.isSettingsValid()) {
                    BdpLogger.i(bdpMainSettingsUpdater.LIZJ, "settings is valid");
                } else if (System.currentTimeMillis() < bdpMainSettingsUpdater.LJFF) {
                    BdpLogger.i(bdpMainSettingsUpdater.LIZJ, "frequency limit", Long.valueOf(System.currentTimeMillis()), Long.valueOf(bdpMainSettingsUpdater.LJFF));
                }
            }
            BdpMainSettingsUpdater bdpMainSettingsUpdater2 = (BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2;
            String str = aLambdaS0S1220000_11.s0;
            synchronized (bdpMainSettingsUpdater2) {
                if (bdpMainSettingsUpdater2.LJI) {
                    BdpLogger.i(bdpMainSettingsUpdater2.LIZJ, "is updating, ignore", str);
                } else {
                    bdpMainSettingsUpdater2.LJI = true;
                    BdpLogger.i(((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LIZJ, "start update", aLambdaS0S1220000_11.s0);
                    try {
                        try {
                            BdpMainSettingsUpdater bdpMainSettingsUpdater3 = (BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2;
                            settingsModelLJI = bdpMainSettingsUpdater3.LJI(bdpMainSettingsUpdater3.LIZ, settingsModelLoadSettingsModel, (Map) aLambdaS0S1220000_11.l1, aLambdaS0S1220000_11.s0, aLambdaS0S1220000_11.z4);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.upd.BdpMainSettingsUpdater$updateSettings$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e(((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LIZJ, "updateSettings", e);
                            ((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LJ++;
                            ((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LJFF("update_failed", null, aLambdaS0S1220000_11.s0);
                            BdpSettingsEventHelper bdpSettingsEventHelper = BdpSettingsEventHelper.INSTANCE;
                            String str2 = ((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LIZIZ;
                            String str3 = aLambdaS0S1220000_11.s0;
                            String stackTraceString = Log.getStackTraceString(e);
                            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(e)");
                            bdpSettingsEventHelper.getClass();
                            BdpSettingsEventHelper.LIZ(str2, str3, stackTraceString);
                        }
                        if (settingsModelLJI == null) {
                            ((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LJ++;
                            ((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LJFF("request_failed", null, aLambdaS0S1220000_11.s0);
                        } else {
                            ((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LJ = 0;
                            BdpABManager.INSTANCE.updateVidInfo(((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LIZIZ, settingsModelLJI.getVidInfo());
                            boolean zSaveSettingsModel = ((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LJII.saveSettingsModel(settingsModelLJI);
                            String str4 = ((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LIZJ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("saveResult: ");
                            sb.append(zSaveSettingsModel);
                            BdpLogger.i(str4, StringBuilderCache.release(sb));
                            if (!((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LJIIIIZZ.isEmpty()) {
                                ((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LJFF("success", BdpMainSettingsUpdater.LJ(settingsModelLJI, ((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LJIIIIZZ), aLambdaS0S1220000_11.s0);
                            } else {
                                ((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LJFF("success", settingsModelLJI, aLambdaS0S1220000_11.s0);
                            }
                            if (!zSaveSettingsModel) {
                                BdpSettingsEventHelper bdpSettingsEventHelper2 = BdpSettingsEventHelper.INSTANCE;
                                String str5 = ((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LIZIZ;
                                String str6 = aLambdaS0S1220000_11.s0;
                                bdpSettingsEventHelper2.getClass();
                                BdpSettingsEventHelper.LIZ(str5, str6, "save failed");
                            }
                        }
                    } finally {
                        BdpMainSettingsUpdater bdpMainSettingsUpdater4 = (BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2;
                        bdpMainSettingsUpdater4.LJFF = bdpMainSettingsUpdater4.LIZIZ(bdpMainSettingsUpdater4.LJ);
                        ((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LJI = false;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        String str7 = ((BdpMainSettingsUpdater) aLambdaS0S1220000_11.l2).LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cannot update ");
        sb2.append(settingsModelLoadSettingsModel.getLastUpdateTime());
        BdpLogger.i(str7, StringBuilderCache.release(sb2), aLambdaS0S1220000_11.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1220000_11(BdpMainSettingsUpdater bdpMainSettingsUpdater, BdpMainSettingsUpdater bdpMainSettingsUpdater2, boolean z, String str, Map<String, String> map, boolean z2) {
        super(0);
        this.$t = z2 ? 1 : 0;
        this.l2 = bdpMainSettingsUpdater;
        this.z3 = bdpMainSettingsUpdater2;
        this.s0 = z;
        this.l1 = str;
        this.z4 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1220000_11(BdpAppSettingsUpdater bdpAppSettingsUpdater, BdpAppSettingsUpdater bdpAppSettingsUpdater2, Function0<? extends Map<String, String>> function0, boolean z, String str, boolean z2) {
        super(0);
        this.$t = z2 ? 1 : 0;
        this.l2 = bdpAppSettingsUpdater;
        this.l1 = bdpAppSettingsUpdater2;
        this.z3 = function0;
        this.s0 = z;
        this.z4 = str;
    }
}

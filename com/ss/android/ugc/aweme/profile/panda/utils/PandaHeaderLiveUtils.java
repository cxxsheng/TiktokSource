package com.ss.android.ugc.aweme.profile.panda.utils;

import X.C1281390jLC;
import X.C2329561G0p;
import X.C921650Zyy;
import X.InterfaceC2270331Dmu;
import com.ss.android.ugc.aweme.feed.experiments.LivePluginInstallOpt;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxLiteLiveExp;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PandaHeaderLiveUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(970));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(969));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(971));

    public static void LIZ(User user, final C1281390jLC snapshot, Function0 goLiteLiveAction, final Function0 goLiveAction) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(goLiteLiveAction, "goLiteLiveAction");
        Intrinsics.checkNotNullParameter(goLiveAction, "goLiveAction");
        if (!LiveOuterService.LLLLLLIL().isLiveAvailable() && !LivePluginInstallOpt.LIZ()) {
            if (JxLiteLiveExp.LIZ()) {
                goLiteLiveAction.invoke();
                return;
            }
            OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.live.plugin"}, snapshot);
            final LiveLogParam liveLogParamLJI = LiveLogParamUtilKt.LJI(user);
            liveLogParamLJI.LIZ = "others_homepage";
            liveLogParamLJI.LIZIZ = "others_photo";
            LiveOuterService.LLLLLLIL().LLIIIJ();
            C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_show", liveLogParamLJI);
            LiveOuterService.LLLLLLIL().LLIILZL();
            C2329561G0p.LIZ.LJ(new InterfaceC2270331Dmu() { // from class: X.0a1j
                @Override // X.InterfaceC2270331Dmu
                public final void onSuccess() {
                    LiveOuterService.LLLLLLIL().LLIIIJ();
                    C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_success", liveLogParamLJI);
                    goLiveAction.invoke();
                }

                @Override // X.InterfaceC2270331Dmu
                public final void onFail(int i) {
                    liveLogParamLJI.LIZ(Integer.valueOf(i), "error_code");
                    LiveOuterService.LLLLLLIL().LLIIIJ();
                    C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_fail", liveLogParamLJI);
                    LiveOuterService.LLLLLLIL().LLIILZL();
                    C2329561G0p.LIZ.LIZLLL(snapshot);
                }
            }, snapshot);
            return;
        }
        goLiveAction.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0233 A[PHI: r3 r5
      0x0233: PHI (r3v38 X.0aDv) = (r3v11 X.0aDv), (r3v39 X.0aDv) binds: [B:129:0x0231, B:121:0x021d] A[DONT_GENERATE, DONT_INLINE]
      0x0233: PHI (r5v23 java.lang.String) = (r5v10 java.lang.String), (r5v24 java.lang.String) binds: [B:129:0x0231, B:121:0x021d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0237 A[PHI: r3 r5
      0x0237: PHI (r3v37 X.0aDv) = (r3v11 X.0aDv), (r3v38 X.0aDv) binds: [B:129:0x0231, B:131:0x0235] A[DONT_GENERATE, DONT_INLINE]
      0x0237: PHI (r5v22 java.lang.String) = (r5v10 java.lang.String), (r5v23 java.lang.String) binds: [B:129:0x0231, B:131:0x0235] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x024b A[PHI: r3 r5 r6
      0x024b: PHI (r3v12 X.0aDv) = (r3v37 X.0aDv), (r3v38 X.0aDv) binds: [B:139:0x0249, B:131:0x0235] A[DONT_GENERATE, DONT_INLINE]
      0x024b: PHI (r5v13 java.lang.String) = (r5v22 java.lang.String), (r5v23 java.lang.String) binds: [B:139:0x0249, B:131:0x0235] A[DONT_GENERATE, DONT_INLINE]
      0x024b: PHI (r6v7 java.lang.String) = (r6v16 java.lang.String), (r6v19 java.lang.String) binds: [B:139:0x0249, B:131:0x0235] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x024f A[PHI: r3 r5 r6
      0x024f: PHI (r3v36 X.0aDv) = (r3v12 X.0aDv), (r3v37 X.0aDv) binds: [B:141:0x024d, B:139:0x0249] A[DONT_GENERATE, DONT_INLINE]
      0x024f: PHI (r5v21 java.lang.String) = (r5v13 java.lang.String), (r5v22 java.lang.String) binds: [B:141:0x024d, B:139:0x0249] A[DONT_GENERATE, DONT_INLINE]
      0x024f: PHI (r6v12 java.lang.String) = (r6v7 java.lang.String), (r6v16 java.lang.String) binds: [B:141:0x024d, B:139:0x0249] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0261 A[PHI: r3 r4 r5 r6
      0x0261: PHI (r3v34 X.0aDv) = (r3v12 X.0aDv), (r3v36 X.0aDv) binds: [B:141:0x024d, B:149:0x025f] A[DONT_GENERATE, DONT_INLINE]
      0x0261: PHI (r4v16 java.lang.String) = (r4v10 java.lang.String), (r4v20 java.lang.String) binds: [B:141:0x024d, B:149:0x025f] A[DONT_GENERATE, DONT_INLINE]
      0x0261: PHI (r5v20 java.lang.String) = (r5v13 java.lang.String), (r5v21 java.lang.String) binds: [B:141:0x024d, B:149:0x025f] A[DONT_GENERATE, DONT_INLINE]
      0x0261: PHI (r6v11 java.lang.String) = (r6v7 java.lang.String), (r6v12 java.lang.String) binds: [B:141:0x024d, B:149:0x025f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0265 A[PHI: r4 r5 r6
      0x0265: PHI (r4v11 java.lang.String) = (r4v16 java.lang.String), (r4v20 java.lang.String) binds: [B:151:0x0263, B:149:0x025f] A[DONT_GENERATE, DONT_INLINE]
      0x0265: PHI (r5v14 java.lang.String) = (r5v20 java.lang.String), (r5v21 java.lang.String) binds: [B:151:0x0263, B:149:0x025f] A[DONT_GENERATE, DONT_INLINE]
      0x0265: PHI (r6v8 java.lang.String) = (r6v11 java.lang.String), (r6v12 java.lang.String) binds: [B:151:0x0263, B:149:0x025f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x030d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.profile.model.User r22, X.C19348710g6 r23, org.json.JSONObject r24, boolean r25, com.ss.android.ugc.aweme.base.ui.AnimationImageView r26, X.C19290610Sf r27) {
        /*
            Method dump skipped, instructions count: 866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.utils.PandaHeaderLiveUtils.LIZIZ(com.ss.android.ugc.aweme.profile.model.User, X.10g6, org.json.JSONObject, boolean, com.ss.android.ugc.aweme.base.ui.AnimationImageView, X.10Sf):void");
    }
}

package com.ss.android.ugc.aweme.player.ab.abs;

import X.AnonymousClass0223;
import X.C01GB;
import X.C01Y7;
import X.C1757460vj3;
import X.C887703Se;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

@ABKey("player_dynamic_option_config")
/* loaded from: classes30.dex */
public final class PlayerAbDynamicOptionKeysExp {
    public static final PlayerAbDynamicOptionKeysExp LIZ = new PlayerAbDynamicOptionKeysExp();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PlayerAbDynamicOptionKeysExp$lazyConfig$2) new Function0<DynamicOptionConfig>() { // from class: com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionKeysExp$lazyConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ DynamicOptionConfig invoke() {
            IABParcelWrapperService.LIZ.getClass();
            DynamicOptionConfig dynamicOptionConfig = (DynamicOptionConfig) C887703Se.LIZ().LIZIZ(false, PlayerAbDynamicOptionKeysExp.class, DynamicOptionConfig.class, null);
            if (dynamicOptionConfig == null) {
                ABManager aBManager = ABManager.getInstance();
                PlayerAbDynamicOptionKeysExp playerAbDynamicOptionKeysExp = PlayerAbDynamicOptionKeysExp.LIZ;
                return (DynamicOptionConfig) aBManager.getValueSafely(true, "player_dynamic_option_config", 31744, DynamicOptionConfig.class, null);
            }
            return dynamicOptionConfig;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((PlayerAbDynamicOptionKeysExp$staticOptionList$2) new Function0<List<C1757460vj3>>() { // from class: com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionKeysExp$staticOptionList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<C1757460vj3> invoke() {
            PlayerAbDynamicOptionKeysExp.LIZ.getClass();
            DynamicOptionConfig dynamicOptionConfig = (DynamicOptionConfig) PlayerAbDynamicOptionKeysExp.LIZIZ.getValue();
            ArrayList arrayList = null;
            if (dynamicOptionConfig != null && dynamicOptionConfig.LIZ() != null && !dynamicOptionConfig.LIZ().isEmpty()) {
                arrayList = new ArrayList();
                for (DynamicOptionModel dynamicOptionModel : dynamicOptionConfig.LIZ()) {
                    if (dynamicOptionModel != null && dynamicOptionModel.LIZLLL() == 1 && (dynamicOptionModel.LIZ() != 1 || !C01Y7.LIZ)) {
                        C1757460vj3 c1757460vj3LJFF = dynamicOptionModel.LJFF();
                        PlayerAbDynamicOptionKeysExp playerAbDynamicOptionKeysExp = PlayerAbDynamicOptionKeysExp.LIZ;
                        String strLIZJ = dynamicOptionModel.LIZJ();
                        playerAbDynamicOptionKeysExp.getClass();
                        if (c1757460vj3LJFF.LIZ(PlayerAbDynamicOptionKeysExp.LIZIZ(strLIZJ, true))) {
                            arrayList.add(c1757460vj3LJFF);
                        }
                    }
                }
            }
            return arrayList;
        }
    });
    public static final ConcurrentHashMap<String, Object> LIZLLL = new ConcurrentHashMap<>();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((PlayerAbDynamicOptionKeysExp$keva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionKeysExp$keva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            if (C01GB.LIZ.getValue().booleanValue()) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("keva_player_setting_center", 0);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_player_setting_center", 0);
        }
    });
    public static final List<C1757460vj3> LJFF = new ArrayList();
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(214));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy((PlayerAbDynamicOptionKeysExp$instanceOptionList$2) new Function0<List<C1757460vj3>>() { // from class: com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionKeysExp$instanceOptionList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<C1757460vj3> invoke() {
            DynamicOptionConfig dynamicOptionConfig;
            int iLIZIZ;
            if (PlayerSettingCenter.getDynamicABReadOpt().booleanValue()) {
                PlayerAbDynamicOptionKeysExp.LIZ.getClass();
                dynamicOptionConfig = (DynamicOptionConfig) PlayerAbDynamicOptionKeysExp.LIZIZ.getValue();
            } else {
                ABManager aBManager = ABManager.getInstance();
                PlayerAbDynamicOptionKeysExp playerAbDynamicOptionKeysExp = PlayerAbDynamicOptionKeysExp.LIZ;
                dynamicOptionConfig = (DynamicOptionConfig) aBManager.getValueSafely(true, "player_dynamic_option_config", 31744, DynamicOptionConfig.class, null);
            }
            ArrayList arrayList = null;
            if (dynamicOptionConfig != null && dynamicOptionConfig.LIZ() != null && !dynamicOptionConfig.LIZ().isEmpty()) {
                arrayList = new ArrayList();
                for (DynamicOptionModel dynamicOptionModel : dynamicOptionConfig.LIZ()) {
                    if (dynamicOptionModel != null && (dynamicOptionModel.LIZLLL() == 2 || dynamicOptionModel.LIZLLL() == 3)) {
                        if (dynamicOptionModel.LIZ() != 1 || !C01Y7.LIZ) {
                            C1757460vj3 c1757460vj3LJFF = dynamicOptionModel.LJFF();
                            PlayerAbDynamicOptionKeysExp playerAbDynamicOptionKeysExp2 = PlayerAbDynamicOptionKeysExp.LIZ;
                            String strLIZJ = dynamicOptionModel.LIZJ();
                            playerAbDynamicOptionKeysExp2.getClass();
                            if (c1757460vj3LJFF.LIZ(PlayerAbDynamicOptionKeysExp.LIZIZ(strLIZJ, true))) {
                                if (!PlayerSettingCenter.getUserConfigEnableAfterColdBoot() && PlayerSettingCenter.getCcv2EnableUserconfig() && (iLIZIZ = dynamicOptionModel.LIZIZ()) >= PlayerSettingCenter.getUserConfigRangeMin() && iLIZIZ < PlayerSettingCenter.getUserConfigRangeMax() && dynamicOptionModel.LJ() == 1) {
                                    ((ArrayList) PlayerAbDynamicOptionKeysExp.LJFF).add(c1757460vj3LJFF);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("instanceOptionListUserconfig by lazy key ");
                                    sb.append(c1757460vj3LJFF.LIZ);
                                    sb.append(" type ");
                                    sb.append(c1757460vj3LJFF.LIZJ);
                                    sb.append(" value ");
                                    sb.append(c1757460vj3LJFF.LIZIZ);
                                    StringBuilderCache.release(sb);
                                } else {
                                    arrayList.add(c1757460vj3LJFF);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("instanceOptionList by lazy key ");
                                    sb2.append(c1757460vj3LJFF.LIZ);
                                    sb2.append(" type ");
                                    sb2.append(c1757460vj3LJFF.LIZJ);
                                    sb2.append(" value ");
                                    sb2.append(c1757460vj3LJFF.LIZIZ);
                                    sb2.append(" ---still in dynamic");
                                    StringBuilderCache.release(sb2);
                                }
                            }
                        }
                    }
                }
            }
            return arrayList;
        }
    });

    public static List LIZ() {
        return (List) LJII.getValue();
    }

    public static void LIZJ() {
        AnonymousClass0223.LIZ(AFLambdaS333S0000000_35.get$arr$(215));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZIZ(java.lang.String r5, boolean r6) {
        /*
            if (r5 == 0) goto Ld
            int r0 = r5.length()
            if (r0 == 0) goto Ld
            r0 = 0
        L9:
            r3 = 0
            if (r0 == 0) goto Lf
            return r3
        Ld:
            r0 = 1
            goto L9
        Lf:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r4 = com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionKeysExp.LIZLLL
            java.lang.Object r1 = r4.get(r5)
            if (r1 != 0) goto L40
            java.util.Map<java.lang.String, X.0wG3> r0 = X.C1760630voA.LIZ
            com.ss.android.ugc.aweme.player.ab.abs.PlayerOptionReadOptExp r0 = com.ss.android.ugc.aweme.player.ab.abs.PlayerOptionReadOptExp.LIZ
            r0.getClass()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.player.ab.abs.PlayerOptionReadOptExp.LIZJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            int r0 = com.ss.android.ugc.aweme.player.ab.abs.PlayerOptionReadOptExp.LIZIZ
            if (r1 != r0) goto L57
            if (r5 == 0) goto L87
            int r0 = r5.length()
            if (r0 == 0) goto L87
            kotlin.jvm.internal.ALambdaS128S1000000_35 r1 = new kotlin.jvm.internal.ALambdaS128S1000000_35
            r0 = 3
            r1.<init>(r5, r0)
            java.lang.Object r1 = com.ss.android.ugc.aweme.video.experiment.PlayerJatoExpKt.LIZ(r3, r1)
        L40:
            boolean r0 = r4.containsKey(r5)
            java.lang.String r2 = "--KEVA_EMPTY_OBJECT--"
            if (r0 != 0) goto L4e
            if (r1 != 0) goto L55
            r0 = r2
        L4b:
            r4.put(r5, r0)
        L4e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 != 0) goto L89
            return r1
        L55:
            r0 = r1
            goto L4b
        L57:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L87
            X.02EM r0 = X.C02EM.LJ
            com.google.gson.JsonElement r1 = r0.LJ(r5)
            if (r6 == 0) goto L40
            if (r1 == 0) goto L40
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionReadStringFixExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L7e
            boolean r0 = r1 instanceof com.google.gson.JsonPrimitive
            if (r0 == 0) goto L7e
            java.lang.String r1 = r1.getAsString()
            goto L40
        L7e:
            com.google.gson.Gson r0 = X.C615702Lo.LIZ()
            java.lang.String r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r1)
            goto L40
        L87:
            r1 = r3
            goto L40
        L89:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.ab.abs.PlayerAbDynamicOptionKeysExp.LIZIZ(java.lang.String, boolean):java.lang.Object");
    }
}

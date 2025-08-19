package com.bytedance.ies.motion;

import X.C0IJ3;
import X.C1GV0;
import X.C1GV1;
import X.C1HQS;
import X.C1HQT;
import X.C1HQU;
import X.C1HQV;
import X.C2361671HQc;
import X.C2361681HQd;
import X.C2361801HQp;
import X.C2361851HQu;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.motion.config.AccelerationSensorStrategy;
import com.bytedance.ies.motion.config.AlgorithmDetail;
import com.bytedance.ies.motion.config.MotionGlobalAlgorithmSetting;
import com.bytedance.ies.motion.config.SensorDetail;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes48.dex */
public final class MotionConfig implements C1HQT {
    public static final C2361681HQd Companion = new Object() { // from class: X.1HQd
    };
    public final String certName;
    public final String identity;
    public final boolean isAllowAtBackground;
    public final boolean isDisable;
    public final String jsonConfig;
    public final LifecycleOwner lifecycleOwner;
    public final JsonObject optKv;
    public final int priority;
    public final SensorDetail sensorDetail;
    public final C2361671HQc eventCenter = new C2361671HQc();
    public final Lazy defaultSensitivityParam$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS349S0000000_51.get$arr$(62));

    private final SensitivityParam getDefaultSensitivityParam() {
        return (SensitivityParam) this.defaultSensitivityParam$delegate.getValue();
    }

    public static final class Builder implements C1HQT {
        public int LIZIZ;
        public SensorDetail LIZJ;
        public List<SensorDetail> LIZLLL;
        public SensitivityParam LJFF;
        public Integer LJII;
        public String LJIIIIZZ;
        public boolean LJIIIZ;
        public String LJIIJ;
        public LifecycleOwner LJIIJJI;
        public JsonObject LJIIL;
        public String LIZ = "";
        public boolean LJ = true;
        public MotionSensitivity LJI = MotionSensitivity.MEDIUM;

        @Override // X.C1HQT
        public final JsonObject getOptKvJson() {
            return this.LJIIL;
        }

        public final String LIZIZ(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(this.LIZ);
            sb.append("]-configBuild: ");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }

        public final MotionConfig LIZ(Context context) {
            boolean z;
            SensorDetail sensorDetail;
            UTurnParam uTurnParam;
            List<Sensor> listCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getSensorList;
            String id;
            String string;
            AccelerationSensorStrategy sensorStrategy;
            Object next;
            ArrayList arrayList;
            String lowerCase;
            List<AlgorithmDetail> backupAlgorithmDetailList;
            JsonElement jsonElement;
            SensorDetail sensorDetailLIZIZ;
            AlgorithmDetail firstAlgorithmDetail;
            Intrinsics.checkNotNullParameter(context, "context");
            String str = this.LJIIIIZZ;
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    Object objFromJson = new Gson().fromJson(this.LJIIIIZZ, MotionRemoteConfig.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "Gson().fromJson<MotionRe…RemoteConfig::class.java)");
                    MotionRemoteConfig motionRemoteConfig = (MotionRemoteConfig) objFromJson;
                    this.LJIIIZ = motionRemoteConfig.isDisable();
                    if (!motionRemoteConfig.isDisable()) {
                        if (motionRemoteConfig.getPriority() > 0) {
                            this.LIZIZ = motionRemoteConfig.getPriority();
                        }
                        String sensitivityLevel = motionRemoteConfig.getSensitivityLevel();
                        if (sensitivityLevel != null && sensitivityLevel.length() != 0) {
                            MotionSensitivity.Companion.getClass();
                            MotionSensitivity[] motionSensitivityArrValues = MotionSensitivity.values();
                            int length = motionSensitivityArrValues.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    break;
                                }
                                MotionSensitivity motionSensitivity = motionSensitivityArrValues[i];
                                if (Intrinsics.areEqual(motionSensitivity.getKey(), sensitivityLevel)) {
                                    this.LJI = motionSensitivity;
                                    break;
                                }
                                i++;
                            }
                        }
                        AlgorithmDetail algorithmDetail = motionRemoteConfig.getAlgorithmDetail();
                        if (algorithmDetail != null) {
                            SensorDetail.Companion.getClass();
                            this.LIZJ = C1HQU.LIZ(algorithmDetail);
                        }
                        List<AlgorithmDetail> backupAlgorithmDetails = motionRemoteConfig.getBackupAlgorithmDetails();
                        if (backupAlgorithmDetails != null) {
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(backupAlgorithmDetails, 10));
                            for (AlgorithmDetail algorithmDetail2 : backupAlgorithmDetails) {
                                SensorDetail.Companion.getClass();
                                arrayList2.add(C1HQU.LIZ(algorithmDetail2));
                            }
                            this.LIZLLL = arrayList2;
                        }
                        SensitivityParam sensitivityParam = motionRemoteConfig.getSensitivityParam();
                        if (sensitivityParam != null) {
                            this.LJFF = sensitivityParam;
                        }
                        JsonObject optKv = motionRemoteConfig.getOptKv();
                        if (optKv != null) {
                            this.LJIIL = optKv;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.motion.MotionConfig$Builder", "replaceRemoteConfig", "java/lang/Exception", ProfileManager.VERSION);
                    C2361801HQp c2361801HQp = C2361801HQp.LIZIZ;
                    String strLIZIZ = LIZIZ("remote config parse error, " + e.getMessage());
                    c2361801HQp.getClass();
                    C2361801HQp.LIZ(strLIZIZ, 4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    this.LJIIIZ = true;
                }
            }
            if (!this.LJIIIZ) {
                if (this.LIZJ == null) {
                    MotionGlobalAlgorithmSetting motionGlobalAlgorithmSettingLIZIZ = C1HQV.LIZIZ();
                    if (motionGlobalAlgorithmSettingLIZIZ != null && (firstAlgorithmDetail = motionGlobalAlgorithmSettingLIZIZ.getFirstAlgorithmDetail()) != null) {
                        SensorDetail.Companion.getClass();
                        sensorDetailLIZIZ = C1HQU.LIZ(firstAlgorithmDetail);
                    } else {
                        SensorDetail.Companion.getClass();
                        sensorDetailLIZIZ = C1HQU.LIZIZ(AccelerationSensorStrategy.ORIGIN_LINEAR);
                    }
                    this.LIZJ = sensorDetailLIZIZ;
                }
                if (this.LIZLLL == null) {
                    boolean asBoolean = this.LJ;
                    try {
                        JsonObject jsonObjectLIZ = C1HQS.LIZ(this, "use_accelerate_alg_backup");
                        if (jsonObjectLIZ != null && (jsonElement = jsonObjectLIZ.get("use_accelerate_alg_backup")) != null) {
                            asBoolean = jsonElement.getAsBoolean();
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ie.motion.con1.ConfigExtentionsKt", "optBooleanConfigValue", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    MotionGlobalAlgorithmSetting motionGlobalAlgorithmSettingLIZIZ2 = C1HQV.LIZIZ();
                    if (motionGlobalAlgorithmSettingLIZIZ2 != null && (backupAlgorithmDetailList = motionGlobalAlgorithmSettingLIZIZ2.getBackupAlgorithmDetailList()) != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(backupAlgorithmDetailList, 10));
                        for (AlgorithmDetail algorithmDetail3 : backupAlgorithmDetailList) {
                            SensorDetail.Companion.getClass();
                            arrayList.add(C1HQU.LIZ(algorithmDetail3));
                        }
                    } else {
                        arrayList = new ArrayList();
                        C1HQU c1hqu = SensorDetail.Companion;
                        AccelerationSensorStrategy accelerationSensorStrategy = AccelerationSensorStrategy.ACCELEROMETER_GRAVITY_LINEAR;
                        c1hqu.getClass();
                        arrayList.add(C1HQU.LIZIZ(accelerationSensorStrategy));
                        Set of = SetsKt__SetsKt.setOf((Object[]) new String[]{"oppo", "oneplus"});
                        String str2 = Build.BRAND;
                        if (str2 != null) {
                            lowerCase = str2.toLowerCase();
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                        } else {
                            lowerCase = null;
                        }
                        if (!CollectionsKt___CollectionsKt.contains(of, lowerCase)) {
                            arrayList.add(C1HQU.LIZIZ(AccelerationSensorStrategy.LOW_PASS_FILTER_LINEAR));
                        }
                        if (asBoolean) {
                            AccelerationSensorStrategy sensorStrategy2 = AccelerationSensorStrategy.ORIGIN_ACCELEROMETER;
                            Intrinsics.checkNotNullParameter(sensorStrategy2, "sensorStrategy");
                            SensorDetail sensorDetail2 = new SensorDetail();
                            sensorDetail2.setSensorStrategy(sensorStrategy2);
                            sensorDetail2.setAlgorithm(MotionAlgorithm.Acceleration);
                            sensorDetail2.setSensitivityParam(C1HQV.LIZ(MotionSensitivity.MEDIUM, false));
                            arrayList.add(sensorDetail2);
                        }
                    }
                    this.LIZLLL = arrayList;
                }
                ArrayList arrayList3 = new ArrayList();
                SensorDetail sensorDetail3 = this.LIZJ;
                if (sensorDetail3 != null) {
                    arrayList3.add(sensorDetail3);
                }
                List<SensorDetail> list = this.LIZLLL;
                if (list != null) {
                    arrayList3.addAll(list);
                }
                Object systemService = context.getSystemService("sensor");
                if (!(systemService instanceof SensorManager)) {
                    systemService = null;
                }
                SensorManager sensorManager = (SensorManager) systemService;
                String identity = this.LIZ;
                String str3 = this.LJIIJ;
                if (str3 == null) {
                    str3 = "";
                }
                Intrinsics.checkNotNullParameter(identity, "identity");
                C2361851HQu.LIZLLL.getClass();
                C1GV0 c1gv0 = C2361851HQu.LIZ;
                if (c1gv0 != null) {
                    C1GV1 c1gv1 = new C1GV1();
                    c1gv1.LIZ = sensorManager;
                    c1gv1.LIZIZ = -1;
                    c1gv1.LIZJ = str3;
                    listCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getSensorList = c1gv0.LIZ(c1gv1);
                } else if (sensorManager != null) {
                    listCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getSensorList = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getSensorList(sensorManager, -1);
                } else {
                    listCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getSensorList = null;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!C0IJ3.LIZ && Math.abs(jCurrentTimeMillis - C0IJ3.LIZIZ) > TimeUnit.MINUTES.toMillis(1L)) {
                    C0IJ3.LIZIZ = jCurrentTimeMillis;
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MotionMobHelper$mobSensorMonitor$1(context, listCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getSensorList, jCurrentTimeMillis, null), 2, null);
                }
                if (listCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getSensorList != null) {
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getSensorList, 10));
                    Iterator<T> it = listCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getSensorList.iterator();
                    while (it.hasNext()) {
                        arrayList4.add(Integer.valueOf(((Sensor) it.next()).getType()));
                    }
                    Iterator it2 = arrayList3.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (arrayList4.containsAll(((SensorDetail) next).getSensorStrategy().getRequiredSensors())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    sensorDetail = (SensorDetail) next;
                } else {
                    sensorDetail = null;
                }
                StringBuilder sb = new StringBuilder("preferSensor:[");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList3, null, null, null, 0, null, AFLambdaS411S0000000_51.get$arr$(47), 31, null));
                sb.append("]");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" -> realSensor:[");
                if (sensorDetail != null && (sensorStrategy = sensorDetail.getSensorStrategy()) != null) {
                    id = sensorStrategy.getId();
                } else {
                    id = null;
                }
                sb2.append(id);
                sb2.append(']');
                sb.append(StringBuilderCache.release(sb2));
                C2361801HQp c2361801HQp2 = C2361801HQp.LIZIZ;
                String string2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "msgBuilder.toString()");
                String strLIZIZ2 = LIZIZ(string2);
                c2361801HQp2.getClass();
                C2361801HQp.LIZ(strLIZIZ2, 2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("final sensor detail: ");
                if (sensorDetail != null) {
                    string = sensorDetail.toString();
                } else {
                    string = null;
                }
                sb3.append(string);
                C2361801HQp.LIZ(LIZIZ(StringBuilderCache.release(sb3)), 2);
                if (sensorDetail != null) {
                    if (sensorDetail.getSensitivityParam() == null) {
                        SensitivityParam sensitivityParamLIZ = this.LJFF;
                        if (sensitivityParamLIZ == null) {
                            sensitivityParamLIZ = C1HQV.LIZ(this.LJI, sensorDetail.isCheckUTurn());
                        }
                        sensorDetail.setSensitivityParam(sensitivityParamLIZ);
                    }
                    SensitivityParam sensitivityParam2 = sensorDetail.getSensitivityParam();
                    if (sensitivityParam2 != null && sensitivityParam2.getSensorRate() == 0) {
                        Integer num = this.LJII;
                        if (num != null && num.intValue() != 0) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("use out set sensor rate, ");
                            sb4.append(num);
                            C2361801HQp.LIZ(LIZIZ(StringBuilderCache.release(sb4)), 1);
                            SensitivityParam sensitivityParam3 = sensorDetail.getSensitivityParam();
                            if (sensitivityParam3 != null) {
                                sensitivityParam3.setSensorRate(num.intValue());
                            }
                        } else {
                            int iLIZIZ = C1HQS.LIZIZ(this, "sensor_rate", 1);
                            SensitivityParam sensitivityParam4 = sensorDetail.getSensitivityParam();
                            if (sensitivityParam4 != null) {
                                sensitivityParam4.setSensorRate(iLIZIZ);
                            }
                        }
                    }
                }
            } else {
                sensorDetail = null;
            }
            if (!this.LJIIIZ) {
                if (sensorDetail == null) {
                    C2361801HQp c2361801HQp3 = C2361801HQp.LIZIZ;
                    String strLIZIZ3 = LIZIZ("sensorAlgorithm null");
                    c2361801HQp3.getClass();
                    C2361801HQp.LIZ(strLIZIZ3, 4);
                } else {
                    MotionAlgorithm algorithm = sensorDetail.getAlgorithm();
                    MotionAlgorithm motionAlgorithm = MotionAlgorithm.UTurn;
                    if (algorithm == motionAlgorithm && sensorDetail.getSensorStrategy() == AccelerationSensorStrategy.ORIGIN_ACCELEROMETER) {
                        C2361801HQp c2361801HQp4 = C2361801HQp.LIZIZ;
                        String strLIZIZ4 = LIZIZ("UTurn with acceleration sensor is not support");
                        c2361801HQp4.getClass();
                        C2361801HQp.LIZ(strLIZIZ4, 4);
                    } else {
                        SensitivityParam sensitivityParam5 = sensorDetail.getSensitivityParam();
                        if (sensitivityParam5 != null && sensitivityParam5.checkValid()) {
                            if (sensorDetail.getAlgorithm() == motionAlgorithm && ((uTurnParam = sensitivityParam5.getUTurnParam()) == null || !uTurnParam.checkValid())) {
                                C2361801HQp c2361801HQp5 = C2361801HQp.LIZIZ;
                                String strLIZIZ5 = LIZIZ("uTurnParam invalid");
                                c2361801HQp5.getClass();
                                C2361801HQp.LIZ(strLIZIZ5, 4);
                            }
                        } else {
                            C2361801HQp c2361801HQp6 = C2361801HQp.LIZIZ;
                            String strLIZIZ6 = LIZIZ("sensitivityParam invalid");
                            c2361801HQp6.getClass();
                            C2361801HQp.LIZ(strLIZIZ6, 4);
                        }
                    }
                }
                this.LJIIIZ = true;
            }
            if (this.LJIIIZ) {
                C2361801HQp c2361801HQp7 = C2361801HQp.LIZIZ;
                String strLIZIZ7 = LIZIZ("disable");
                c2361801HQp7.getClass();
                C2361801HQp.LIZ(strLIZIZ7, 3);
            }
            String str4 = this.LIZ;
            int i2 = this.LIZIZ;
            if (sensorDetail == null) {
                sensorDetail = new SensorDetail();
            }
            String str5 = this.LJIIIIZZ;
            boolean z2 = this.LJIIIZ;
            String str6 = this.LJIIJ;
            if (str6 == null) {
                str6 = "";
            }
            MotionConfig motionConfig = new MotionConfig(str4, i2, sensorDetail, str5, false, z2, str6, this.LJIIJJI, this.LJIIL);
            StringBuilder sb5 = new StringBuilder("【");
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("disable, ");
            sb6.append(motionConfig.isDisable());
            sb5.append(StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(", sensor_rate:");
            sb7.append(motionConfig.getSensitivityParam().getSensorRate());
            sb5.append(StringBuilderCache.release(sb7));
            sb5.append("】");
            String string3 = sb5.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "StringBuilder(\"【\")\n     …)\n            .toString()");
            C2361801HQp c2361801HQp8 = C2361801HQp.LIZIZ;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("config_detail_");
            sb8.append(motionConfig.getIdentity());
            sb8.append(", ");
            sb8.append(string3);
            String strRelease = StringBuilderCache.release(sb8);
            c2361801HQp8.getClass();
            C2361801HQp.LIZ(strRelease, 2);
            return motionConfig;
        }
    }

    public final String getCertName() {
        return this.certName;
    }

    public final C2361671HQc getEventCenter$motionkit_release() {
        return this.eventCenter;
    }

    public final String getIdentity() {
        return this.identity;
    }

    public final String getJsonConfig() {
        return this.jsonConfig;
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public final JsonObject getOptKv() {
        return this.optKv;
    }

    @Override // X.C1HQT
    public JsonObject getOptKvJson() {
        return this.optKv;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final SensorDetail getSensorDetail() {
        return this.sensorDetail;
    }

    public final boolean isAllowAtBackground() {
        return this.isAllowAtBackground;
    }

    public final boolean isDisable() {
        return this.isDisable;
    }

    public final boolean isCheckUTurn() {
        return this.sensorDetail.isCheckUTurn();
    }

    public final SensitivityParam getSensitivityParam() {
        SensitivityParam sensitivityParam = this.sensorDetail.getSensitivityParam();
        if (sensitivityParam == null) {
            return getDefaultSensitivityParam();
        }
        return sensitivityParam;
    }

    public MotionConfig(String str, int i, SensorDetail sensorDetail, String str2, boolean z, boolean z2, String str3, LifecycleOwner lifecycleOwner, JsonObject jsonObject) {
        this.identity = str;
        this.priority = i;
        this.sensorDetail = sensorDetail;
        this.jsonConfig = str2;
        this.isAllowAtBackground = z;
        this.isDisable = z2;
        this.certName = str3;
        this.lifecycleOwner = lifecycleOwner;
        this.optKv = jsonObject;
    }
}

package com.ss.android.ugc.aweme.ml.train;

import X.C03W1;
import X.C131Z;
import X.C13A5;
import X.C13A6;
import X.C13A7;
import X.C19948512ue;
import X.C500510JdG;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.ab.AITrainConfig;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartTrainService;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public class SmartCommonPreloadTrainServiceImpl {
    public boolean LJ;
    public boolean LJFF;
    public int LIZ = 8;
    public int LIZIZ = 10;
    public int LIZJ = 3;
    public int LIZLLL = 3;
    public int LJI = 100000;
    public int LJII = 100000;
    public String LJIIIIZZ = "";
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 188));

    public final C13A7 LIZJ() {
        return (C13A7) this.LJIIIZ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(String aid) {
        C19948512ue c19948512ueLIZ;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (!this.LJ || aid.length() == 0) {
            return;
        }
        MLCommonService.Companion.getClass();
        C131Z engineRunner = C03W1.LIZ.getEngineRunner(this.LJIIIIZZ);
        Object objLIZIZ = null;
        if (engineRunner != null && (c19948512ueLIZ = engineRunner.LIZ("inputData", null)) != null) {
            objLIZIZ = c19948512ueLIZ.LIZIZ("result");
        }
        if ((objLIZIZ instanceof float[]) && objLIZIZ != null) {
            C13A7 c13a7LIZJ = LIZJ();
            c13a7LIZJ.getClass();
            c13a7LIZJ.LJIILLIIL.put(aid, objLIZIZ);
        }
    }

    public final void LIZLLL(SmartSceneConfig model, String scene) {
        boolean z;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LJIIIIZZ = scene;
        AITrainConfig training = model.getTraining();
        if (training == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("early_stop_");
        sb.append(this.LJIIIIZZ);
        String key = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZJ = C13A6.LIZJ();
        boolean z2 = false;
        if (kevaLIZJ != null) {
            z = kevaLIZJ.getBoolean(key, false);
        } else {
            z = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("early_stop_version_");
        sb2.append(this.LJIIIIZZ);
        String strRelease = StringBuilderCache.release(sb2);
        int iLIZIZ = C13A6.LIZIZ(strRelease);
        int earlyStopVersion = training.getEarlyStopVersion();
        C13A6.LJ(strRelease, earlyStopVersion);
        this.LJI = training.getUselessStopThreshold();
        this.LJII = training.getTotalStopThreshold();
        boolean earlyStopEnable = training.getEarlyStopEnable();
        this.LJFF = earlyStopEnable;
        if (!earlyStopEnable || earlyStopVersion > iLIZIZ) {
            Keva kevaLIZJ2 = C13A6.LIZJ();
            if (kevaLIZJ2 != null) {
                kevaLIZJ2.storeBoolean(key, false);
            }
            z = false;
        }
        Object value = SmartTrainService.Holder.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((SmartTrainService) value).getEnabled() && training.getEnabled() && !z) {
            z2 = true;
        }
        this.LJ = z2;
        this.LIZ = training.getBatch();
        this.LIZIZ = training.getEpoch();
        this.LIZJ = training.getPatience();
        this.LIZLLL = training.getItrs();
        if (this.LJ) {
            C13A7 c13a7LIZJ = LIZJ();
            training.getBalance();
            c13a7LIZJ.getClass();
            LIZJ().LJIILJJIL = training.getOceanSize();
            LIZJ().LJIIJJI = (int) (training.getMaxTrainBufferSize() * training.getBalance());
            LIZJ().LJIIL = training.getMaxTrainBufferSize() - LIZJ().LJIIJJI;
            C13A7 c13a7LIZJ2 = LIZJ();
            training.getMaxValBufferSize();
            training.getItrs();
            c13a7LIZJ2.getClass();
            LIZJ().LJIILIIL = training.getMaxValBufferSize();
            LIZJ().LJIILL = training.getMaxValBufferSize() / (training.getMaxValBufferSize() + training.getMaxTrainBufferSize());
        }
    }

    public final void LIZIZ(int i, String aid) {
        boolean z;
        boolean z2;
        float[] fArrLIZ;
        float[] fArrLIZ2;
        Integer numValueOf;
        String str;
        int i2;
        String str2;
        String str3;
        Object[] array;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (!this.LJ) {
            return;
        }
        C13A7 c13a7LIZJ = LIZJ();
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        float[] fArr = {i};
        c13a7LIZJ.getClass();
        float[] fArrRemove = c13a7LIZJ.LJIILLIIL.remove(aid);
        if (fArrRemove != null) {
            Random.Default r5 = Random.Default;
            float fNextFloat = r5.nextFloat();
            int iLIZ = C13A6.LIZ(c13a7LIZJ.LJIIJ);
            String[] strArr = new String[0];
            if (fNextFloat > c13a7LIZJ.LJIILL) {
                if (z) {
                    str = c13a7LIZJ.LIZJ;
                    i2 = c13a7LIZJ.LJIIL;
                    str2 = c13a7LIZJ.LIZLLL;
                    str3 = "TrainNegative";
                } else {
                    str = c13a7LIZJ.LIZIZ;
                    i2 = c13a7LIZJ.LJIIJJI;
                    str2 = c13a7LIZJ.LJ;
                    str3 = "TrainPositive";
                }
            } else {
                str = c13a7LIZJ.LJFF;
                i2 = c13a7LIZJ.LJIILIIL;
                str2 = c13a7LIZJ.LJIIIIZZ;
                str3 = "val";
            }
            int i3 = iLIZ + 1;
            C13A6.LJ(c13a7LIZJ.LJIIJ, i3);
            String strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(fArrRemove, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            String strJoinToString$default2 = ArraysKt___ArraysKt.joinToString$default(fArr, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strJoinToString$default);
            sb.append('#');
            sb.append(strJoinToString$default2);
            String strRelease = StringBuilderCache.release(sb);
            String[] strArrLIZLLL = C13A6.LIZLLL(str);
            if (strArrLIZLLL == null) {
                strArrLIZLLL = strArr;
            }
            int length = strArrLIZLLL.length;
            if (length >= i2) {
                int iNextInt = r5.nextInt(0, i3);
                if (iNextInt < i2) {
                    List mutableList = ArraysKt___ArraysKt.toMutableList(strArrLIZLLL);
                    mutableList.set(iNextInt, strRelease);
                    String[] strArr2 = (String[]) mutableList.toArray(new String[0]);
                    C13A6.LJFF(str, strArr2);
                    if (c13a7LIZJ.LIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("replace dataSet:Type=");
                        sb2.append(str3);
                        sb2.append(", dataSetSize=");
                        if (strArr2 != null) {
                            numValueOf2 = Integer.valueOf(strArr2.length);
                        } else {
                            numValueOf2 = null;
                        }
                        sb2.append(numValueOf2);
                        sb2.append(", collectCount = ");
                        sb2.append(i3);
                        sb2.append(", idx= ");
                        sb2.append(iNextInt);
                        StringBuilderCache.release(sb2);
                    }
                }
            } else {
                if (length == 0) {
                    array = new String[]{strRelease};
                } else {
                    array = CollectionsKt___CollectionsKt.plus((Collection<? extends String>) ArraysKt___ArraysKt.toMutableList(strArrLIZLLL), strRelease).toArray(new String[0]);
                }
                C13A6.LJFF(str, (String[]) array);
                C13A6.LJ(str2, array.length);
                if (Intrinsics.areEqual(str3, "val") && z) {
                    C13A6.LJ(c13a7LIZJ.LJIIIZ, C13A6.LIZ(c13a7LIZJ.LJIIIZ) + 1);
                }
                if (c13a7LIZJ.LIZ) {
                }
            }
        }
        C13A7 c13a7LIZJ2 = LIZJ();
        c13a7LIZJ2.getClass();
        int iLIZ2 = C13A6.LIZ(c13a7LIZJ2.LIZLLL);
        int iLIZ3 = C13A6.LIZ(c13a7LIZJ2.LJ);
        int iLIZ4 = C13A6.LIZ(c13a7LIZJ2.LJIIJ);
        int iLIZ5 = C13A6.LIZ(c13a7LIZJ2.LJIIIIZZ);
        if (iLIZ2 >= c13a7LIZJ2.LJIIL && iLIZ3 >= c13a7LIZJ2.LJIIJJI && iLIZ4 >= c13a7LIZJ2.LJIILJJIL && iLIZ5 >= c13a7LIZJ2.LJIILIIL) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("train_itr_");
            sb3.append(this.LJIIIIZZ);
            if (C13A6.LIZ(StringBuilderCache.release(sb3)) >= this.LIZLLL - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            C13A5 c13a5 = new C13A5(this.LIZ, this.LIZIZ, this.LIZJ, this.LJI, this.LJII, z2, this.LJFF);
            Object value = SmartTrainService.Holder.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            SmartTrainService smartTrainService = (SmartTrainService) value;
            String str4 = this.LJIIIIZZ;
            C13A7 c13a7LIZJ3 = LIZJ();
            c13a7LIZJ3.getClass();
            String[] strArrLIZLLL2 = C13A6.LIZLLL(c13a7LIZJ3.LIZJ);
            String[] strArrLIZLLL3 = C13A6.LIZLLL(c13a7LIZJ3.LIZIZ);
            String[] strArr3 = new String[0];
            if (strArrLIZLLL2 == null || strArrLIZLLL3 == null || (strArr3 = (String[]) ArraysKt___ArraysJvmKt.plus((Object[]) strArrLIZLLL2, (Object[]) strArrLIZLLL3)) != null) {
                ArraysKt___ArraysKt.shuffle(strArr3);
            }
            if (c13a7LIZJ3.LIZ) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("trainSetArr.size= ");
                if (strArr3 != null) {
                    numValueOf = Integer.valueOf(strArr3.length);
                } else {
                    numValueOf = null;
                }
                sb4.append(numValueOf);
                StringBuilderCache.release(sb4);
            }
            ArrayList arrayList = new ArrayList();
            if (strArr3 != null) {
                for (String str5 : strArr3) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str5, new String[]{"#"}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() == 2) {
                        String str6 = (String) listSplit$default.get(0);
                        String str7 = (String) listSplit$default.get(1);
                        float[] fArrLIZ3 = C13A7.LIZ(str6);
                        if (fArrLIZ3 != null && (fArrLIZ2 = C13A7.LIZ(str7)) != null) {
                            arrayList.add(new C500510JdG(fArrLIZ3, fArrLIZ2));
                        }
                    }
                }
            }
            C13A7 c13a7LIZJ4 = LIZJ();
            c13a7LIZJ4.getClass();
            String[] strArr4 = new String[0];
            String[] strArrLIZLLL4 = C13A6.LIZLLL(c13a7LIZJ4.LJFF);
            if (strArrLIZLLL4 != null) {
                strArr4 = strArrLIZLLL4;
            }
            String[] strArr5 = new String[0];
            String[] strArrLIZLLL5 = C13A6.LIZLLL(c13a7LIZJ4.LJI);
            if (strArrLIZLLL5 != null) {
                strArr5 = strArrLIZLLL5;
            }
            String[] strArr6 = (String[]) ArraysKt___ArraysJvmKt.plus((Object[]) strArr5, (Object[]) strArr4);
            ArrayList arrayList2 = new ArrayList();
            if (strArr6 != null) {
                for (String str8 : strArr6) {
                    List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str8, new String[]{"#"}, false, 0, 6, (Object) null);
                    if (listSplit$default2.size() == 2) {
                        String str9 = (String) listSplit$default2.get(0);
                        String str10 = (String) listSplit$default2.get(1);
                        float[] fArrLIZ4 = C13A7.LIZ(str9);
                        if (fArrLIZ4 != null && (fArrLIZ = C13A7.LIZ(str10)) != null) {
                            arrayList2.add(new C500510JdG(fArrLIZ4, fArrLIZ));
                        }
                    }
                }
            }
            smartTrainService.addTrainTask(str4, arrayList, arrayList2, c13a5);
            C13A7 c13a7LIZJ5 = LIZJ();
            c13a7LIZJ5.getClass();
            c13a7LIZJ5.LJIILLIIL = new LinkedHashMap();
            C13A6.LJFF(c13a7LIZJ5.LIZIZ, new String[0]);
            C13A6.LJ(c13a7LIZJ5.LJ, 0);
            C13A6.LJFF(c13a7LIZJ5.LIZJ, new String[0]);
            C13A6.LJ(c13a7LIZJ5.LIZLLL, 0);
            C13A6.LJ(c13a7LIZJ5.LJIIJ, 0);
            C13A6.LJ(c13a7LIZJ5.LJIIIIZZ, 0);
            if (z2) {
                C13A6.LJFF(c13a7LIZJ5.LJI, new String[0]);
                C13A6.LJ(c13a7LIZJ5.LJII, 0);
                C13A6.LJ(c13a7LIZJ5.LJIIIZ, 0);
                C13A6.LJFF(c13a7LIZJ5.LJFF, new String[0]);
                return;
            }
            String[] strArr7 = new String[0];
            String[] strArrLIZLLL6 = C13A6.LIZLLL(c13a7LIZJ5.LJFF);
            if (strArrLIZLLL6 != null) {
                strArr7 = strArrLIZLLL6;
            }
            C13A6.LJFF(c13a7LIZJ5.LJFF, new String[0]);
            String[] strArr8 = new String[0];
            String[] strArrLIZLLL7 = C13A6.LIZLLL(c13a7LIZJ5.LJI);
            if (strArrLIZLLL7 != null) {
                strArr8 = strArrLIZLLL7;
            }
            String[] strArr9 = (String[]) ArraysKt___ArraysJvmKt.plus((Object[]) strArr8, (Object[]) strArr7);
            C13A6.LJFF(c13a7LIZJ5.LJI, strArr9);
            C13A6.LJ(c13a7LIZJ5.LJII, strArr9.length);
        }
    }
}

package com.ss.ugc.effectplatform.repository;

import X.C2315211Fd6;
import X.C2315221Fd7;
import X.C2315601Fdj;
import X.C2316561FfH;
import X.C2316701FfV;
import X.C2318031Fhe;
import X.InterfaceC2315761Fdz;
import bytekn.foundation.io.file.FileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectKt;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.util.EffectUtilsKt;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class EffectDownloadManager {
    public static final EffectDownloadManager LIZ = new EffectDownloadManager();
    public static final C2316701FfV<String, Effect> LIZIZ = new C2316701FfV<>(true);
    public static final C2316701FfV<String, C2315211Fd6<InterfaceC2315761Fdz>> LIZJ = new C2316701FfV<>(true);

    public static boolean LJ(String str) {
        if (str == null) {
            return false;
        }
        return LIZIZ.containsKey(str);
    }

    public static void LIZIZ(Effect effect, ExceptionResult e) {
        String strExpectedMd5;
        Intrinsics.checkNotNullParameter(e, "e");
        if (effect != null && (strExpectedMd5 = EffectKt.expectedMd5(effect)) != null) {
            C2315211Fd6<InterfaceC2315761Fdz> c2315211Fd6 = LIZJ.get(strExpectedMd5);
            if (c2315211Fd6 != null) {
                Iterator<InterfaceC2315761Fdz> it = c2315211Fd6.iterator();
                while (it.hasNext()) {
                    it.next().onFail(effect, e);
                }
            }
            LIZJ.remove(strExpectedMd5);
            LIZIZ.remove(strExpectedMd5);
        }
    }

    public final void LIZ(Effect effect, C2315221Fd7 iFetchEffectListener) {
        String strExpectedMd5;
        String strExpectedMd52;
        Intrinsics.checkNotNullParameter(iFetchEffectListener, "iFetchEffectListener");
        if (effect == null) {
            strExpectedMd5 = null;
        } else {
            strExpectedMd5 = EffectKt.expectedMd5(effect);
        }
        if (!LJ(strExpectedMd5)) {
            Boolean bool = Boolean.FALSE;
            getClass();
            if (LIZJ(effect, false, null, bool)) {
                iFetchEffectListener.onSuccess(effect);
                return;
            }
            return;
        }
        if (effect != null && (strExpectedMd52 = EffectKt.expectedMd5(effect)) != null) {
            C2316701FfV<String, C2315211Fd6<InterfaceC2315761Fdz>> c2316701FfV = LIZJ;
            C2315211Fd6<InterfaceC2315761Fdz> c2315211Fd6 = c2316701FfV.get(strExpectedMd52);
            if (c2315211Fd6 == null) {
                c2315211Fd6 = new C2315211Fd6<>(true);
                c2316701FfV.put(strExpectedMd52, c2315211Fd6);
            }
            c2315211Fd6.add(iFetchEffectListener);
        }
    }

    public static boolean LIZJ(Effect effect, boolean z, EffectConfig effectConfig, Boolean bool) {
        C2316561FfH c2316561FfH;
        if (effect == null || StringsKt__StringsKt.isBlank(effect.getId())) {
            return false;
        }
        if (!Intrinsics.areEqual(bool, Boolean.TRUE) && LJ(EffectKt.expectedMd5(effect))) {
            return false;
        }
        if (z) {
            FileManager fileManager = FileManager.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(effect.getUnzipPath());
            fileManager.getClass();
            sb.append(FileManager.LJFF);
            sb.append(FileManager.LJ);
            if (FileManager.LIZLLL(StringBuilderCache.release(sb))) {
                return true;
            }
            if (!FileManager.LIZLLL(effect.getUnzipPath()) || !EffectUtilsKt.LIZ(effect, effectConfig)) {
                return false;
            }
            if (effectConfig != null && (c2316561FfH = effectConfig.LJJIIZ) != null) {
                c2316561FfH.LIZIZ("create_new_tag_file", new C2315601Fdj(new ALambdaS881S0100000_50(effect, 461)));
            }
            return true;
        }
        FileManager fileManager2 = FileManager.LIZ;
        String unzipPath = effect.getUnzipPath();
        fileManager2.getClass();
        boolean zLIZLLL = FileManager.LIZLLL(unzipPath);
        if (zLIZLLL) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zLIZ = EffectUtilsKt.LIZ(effect, effectConfig);
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[文件完整校验][EffectID: ");
            sb2.append(effect.getEffect_id());
            sb2.append("][name: ");
            sb2.append(effect.getName());
            sb2.append("][result: ");
            sb2.append(zLIZ);
            sb2.append("][耗时: ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb2.append(']');
            String strRelease = StringBuilderCache.release(sb2);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("JKL", strRelease);
            return zLIZ;
        }
        return zLIZLLL;
    }
}

package com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint;

import X.C0S6S;
import X.C1900810zSG;
import X.C1G59;
import X.InterfaceC720200S6t;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes10.dex */
public final class StickPointAlgorithmHandler {
    public InterfaceC720200S6t LIZ;
    public AVMusic LIZIZ;
    public int LIZJ = -1;

    public static VEAlgorithmPath LIZ(VEAlgorithmPath vEAlgorithmPath) {
        String veBeatsPath;
        String downBeatsPath;
        String noStrengthBeatsPath;
        String manMadePath;
        String onlineBeatsPath;
        VEAlgorithmPath vEAlgorithmPath2 = new VEAlgorithmPath();
        Integer numValueOf = null;
        if (vEAlgorithmPath != null) {
            veBeatsPath = vEAlgorithmPath.getVeBeatsPath();
        } else {
            veBeatsPath = null;
        }
        vEAlgorithmPath2.setVeBeatsPath(veBeatsPath);
        if (vEAlgorithmPath != null) {
            downBeatsPath = vEAlgorithmPath.getDownBeatsPath();
        } else {
            downBeatsPath = null;
        }
        vEAlgorithmPath2.setDownBeatsPath(downBeatsPath);
        if (vEAlgorithmPath != null) {
            noStrengthBeatsPath = vEAlgorithmPath.getNoStrengthBeatsPath();
        } else {
            noStrengthBeatsPath = null;
        }
        vEAlgorithmPath2.setNoStrengthBeatsPath(noStrengthBeatsPath);
        if (vEAlgorithmPath != null) {
            manMadePath = vEAlgorithmPath.getManMadePath();
        } else {
            manMadePath = null;
        }
        vEAlgorithmPath2.setManMadePath(manMadePath);
        if (vEAlgorithmPath != null) {
            onlineBeatsPath = vEAlgorithmPath.getOnlineBeatsPath();
        } else {
            onlineBeatsPath = null;
        }
        vEAlgorithmPath2.setOnlineBeatsPath(onlineBeatsPath);
        if (vEAlgorithmPath != null) {
            numValueOf = Integer.valueOf(vEAlgorithmPath.getMode());
        }
        Intrinsics.checkNotNull(numValueOf);
        vEAlgorithmPath2.setMode(numValueOf.intValue());
        vEAlgorithmPath2.setType(vEAlgorithmPath.getType());
        return vEAlgorithmPath2;
    }

    public static VEAlgorithmPath LIZIZ(AVMusic aVMusic) {
        int i;
        if (aVMusic == null) {
            Intrinsics.checkNotNull(null);
            return null;
        }
        String strLJ = C1900810zSG.LJ(aVMusic);
        String veBeatsPath = aVMusic.getStickPointMusicAlg().getVeBeatsPath();
        String downBeatsPath = aVMusic.getStickPointMusicAlg().getDownBeatsPath();
        String noStrengthBeatsPath = aVMusic.getStickPointMusicAlg().getNoStrengthBeatsPath();
        String manModeBeatsPath = aVMusic.getStickPointMusicAlg().getManModeBeatsPath();
        if (!FileUtils.LIZJ(veBeatsPath)) {
            veBeatsPath = null;
        }
        if (!FileUtils.LIZJ(downBeatsPath)) {
            downBeatsPath = null;
        }
        if (!FileUtils.LIZJ(noStrengthBeatsPath)) {
            noStrengthBeatsPath = null;
        }
        if (!FileUtils.LIZJ(manModeBeatsPath)) {
            manModeBeatsPath = null;
        }
        if (aVMusic.getStickPointMusicAlg().isSuccessivelyAlgType() && !aVMusic.getStickPointMusicAlg().existSuccessivelyAlgFile()) {
            aVMusic.getStickPointMusicAlg().setAlgType(VEAlgorithmPath.BEATES_FILE_DEFAULT);
        }
        VEAlgorithmPath vEAlgorithmPath = new VEAlgorithmPath();
        vEAlgorithmPath.setVeBeatsPath(veBeatsPath);
        vEAlgorithmPath.setDownBeatsPath(downBeatsPath);
        if (!aVMusic.getStickPointMusicAlg().isSuccessivelyAlgType()) {
            if (FileUtils.LIZJ(downBeatsPath)) {
                vEAlgorithmPath.setNoStrengthBeatsPath(null);
            } else {
                vEAlgorithmPath.setNoStrengthBeatsPath(noStrengthBeatsPath);
            }
        }
        vEAlgorithmPath.setManMadePath(manModeBeatsPath);
        vEAlgorithmPath.setOnlineBeatsPath(strLJ);
        vEAlgorithmPath.setType(aVMusic.getStickPointMusicAlg().getAlgType());
        if (aVMusic.getStickPointMusicAlg().isSuccessivelyAlgType()) {
            i = VEAlgorithmPath.MODE_SUCCESSIVELY;
        } else {
            i = VEAlgorithmPath.INTMODE_ONSET;
        }
        vEAlgorithmPath.setMode(i);
        return vEAlgorithmPath;
    }

    public final int LJ(String str, int i, int i2, VEAlgorithmPath vEAlgorithmPath) {
        if (TextUtils.isEmpty(str)) {
            return -10001;
        }
        if (vEAlgorithmPath == null) {
            return -10002;
        }
        if (vEAlgorithmPath.getType() == VEAlgorithmPath.BEATES_FILE_DEFAULT) {
            return -10006;
        }
        if (vEAlgorithmPath.getType() == VEAlgorithmPath.BEATES_FILE_BEATS_A0) {
            if (!FileUtils.LIZJ(vEAlgorithmPath.getVeBeatsPath())) {
                return -10003;
            }
            vEAlgorithmPath.setManMadePath(vEAlgorithmPath.getVeBeatsPath());
            vEAlgorithmPath.setDownBeatsPath(null);
            vEAlgorithmPath.setVeBeatsPath(null);
        }
        if (vEAlgorithmPath.getType() == VEAlgorithmPath.BEATES_FILE_SERVER_C) {
            if (!FileUtils.LIZJ(vEAlgorithmPath.getDownBeatsPath())) {
                return -10004;
            }
            vEAlgorithmPath.setManMadePath(vEAlgorithmPath.getDownBeatsPath());
            vEAlgorithmPath.setVeBeatsPath(null);
            vEAlgorithmPath.setDownBeatsPath(null);
        }
        if (vEAlgorithmPath.getType() == VEAlgorithmPath.BEATES_FILE_CUSTOM) {
            if (!FileUtils.LIZJ(vEAlgorithmPath.getManMadePath())) {
                return -10005;
            }
            vEAlgorithmPath.setVeBeatsPath(null);
            vEAlgorithmPath.setDownBeatsPath(null);
        }
        vEAlgorithmPath.setNoStrengthBeatsPath(null);
        vEAlgorithmPath.setOnlineBeatsPath(null);
        InterfaceC720200S6t interfaceC720200S6t = this.LIZ;
        Intrinsics.checkNotNull(interfaceC720200S6t);
        Intrinsics.checkNotNull(str);
        return interfaceC720200S6t.LIZIZ(str, i, i2, vEAlgorithmPath, null);
    }

    public final Object LIZLLL(AVMusic aVMusic, VEAlgorithmPath vEAlgorithmPath, int i, boolean z, Continuation<? super Integer> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new StickPointAlgorithmHandler$startStickPointStrategy$2$1(aVMusic, this, z, i, vEAlgorithmPath, safeContinuation, null), 3, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final int LIZJ(String str, int i, int i2, VEAlgorithmPath vEAlgorithmPath, String str2) {
        C0S6S c0s6s = C0S6S.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startDefaultStickPointMode start ");
        sb.append(str);
        sb.append(' ');
        sb.append(vEAlgorithmPath);
        C1G59.LJIILIIL(c0s6s, StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return -10001;
        }
        if (vEAlgorithmPath == null) {
            return -10002;
        }
        if (!FileUtils.LIZJ(vEAlgorithmPath.getOnlineBeatsPath())) {
            Intrinsics.checkNotNull(str);
            int musicDefaultAlgorithm = VEUtils.getMusicDefaultAlgorithm(str, vEAlgorithmPath.getOnlineBeatsPath());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getMusicDefaultAlgorithm VE ");
            sb2.append(musicDefaultAlgorithm);
            C1G59.LJIILIIL(c0s6s, StringBuilderCache.release(sb2));
            if (musicDefaultAlgorithm < 0) {
                return musicDefaultAlgorithm;
            }
        }
        vEAlgorithmPath.setManMadePath(null);
        vEAlgorithmPath.setVeBeatsPath(null);
        vEAlgorithmPath.setNoStrengthBeatsPath(null);
        vEAlgorithmPath.setDownBeatsPath(null);
        vEAlgorithmPath.setType(VEAlgorithmPath.BEATES_FILE_DEFAULT);
        vEAlgorithmPath.setMode(VEAlgorithmPath.INTMODE_ONSET);
        InterfaceC720200S6t interfaceC720200S6t = this.LIZ;
        Intrinsics.checkNotNull(interfaceC720200S6t);
        Intrinsics.checkNotNull(str);
        return interfaceC720200S6t.LIZIZ(str, i, i2, vEAlgorithmPath, str2);
    }
}

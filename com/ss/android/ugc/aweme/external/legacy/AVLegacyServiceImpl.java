package com.ss.android.ugc.aweme.external.legacy;

import X.C0G0D;
import X.C0GU1;
import X.C0JXH;
import X.C0SRH;
import X.C1346210l1k;
import X.C1390150mAc;
import X.C2251801Cy7;
import X.C2268221DjV;
import X.C545560LLb;
import X.C700480RSx;
import X.C701580RXd;
import X.C701690RXo;
import X.C702180RZl;
import X.C702190RZm;
import X.InterfaceC1765970vwm;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.nleeditor.NLE;
import com.ss.android.ttve.model.VEMusicWaveBean;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.port.in.IFestivalService;
import com.ss.android.ugc.aweme.services.external.ILegacyService;
import com.ss.android.ugc.aweme.services.external.legacy.ILegacyEffectSDKService;
import com.ss.android.ugc.aweme.services.external.legacy.ILegacyMainService;
import com.ss.android.ugc.aweme.services.external.legacy.ILegacyPublishService;
import com.ss.android.ugc.aweme.services.external.legacy.ILegacyRouterService;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.NationalTask;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEUtils;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AVLegacyServiceImpl implements ILegacyService {
    public static final AVLegacyServiceImpl LJFF = new AVLegacyServiceImpl();
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(218));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(217));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(219));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(256));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(216));

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final AVChallenge getRecordChallenge() {
        return C701580RXd.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final String getTcDowngradeErrorToast() {
        return C701690RXo.LJ().LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final IFestivalService festivalService() {
        return (IFestivalService) this.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final ILegacyEffectSDKService legacyEffectSDKService() {
        return (C702180RZl) this.LJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final ILegacyMainService legacyMainService() {
        return (C702190RZm) this.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final ILegacyPublishService legacyPublishService() {
        return (C2251801Cy7) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final ILegacyRouterService legacyRouterService() {
        return (C1346210l1k) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final void tryCopyDuetDefaultLayout() throws Throwable {
        C1390150mAc.LIZ(C700480RSx.LIZLLL);
        C1390150mAc.LIZ(C700480RSx.LJ);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final boolean isFromCommerceChallengeWithNationalTask() {
        NationalTask nationalTask;
        AVChallenge aVChallenge = C701580RXd.LIZ;
        if (aVChallenge == null || !aVChallenge.isCommerce) {
            return false;
        }
        Serializable serializable = aVChallenge.getExtras().get("extra_key_national_task");
        String taskId = null;
        if ((serializable instanceof NationalTask) && (nationalTask = (NationalTask) serializable) != null) {
            taskId = nationalTask.getTaskId();
        }
        if (TextUtils.isEmpty(taskId)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final void setDuetShouldUseVerticalLayout(boolean z) {
        C700480RSx.LIZIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final void setDuetVerticalLayout(Effect effect) {
        C700480RSx.LIZ = effect;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final void setDuetVerticalLayoutIndex(int i) {
        C700480RSx.LIZJ = i;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final void publishLogI(String str) {
        C545560LLb.LIZJ.LJIIJ(str);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final C0GU1 genEffectPlatform(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return EffectPlatformExtension.LIZIZ(context, true, null);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final String getDemonstrationDir(String str) {
        return C2268221DjV.LIZ().LJJIJL().LIZIZ(str, DraftResourceType.RECORD_DEMONSTRATION);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final String getDuetWorkspaceDir(String str) {
        return C2268221DjV.LIZ().LJJIJL().LIZIZ(str, DraftResourceType.DUET);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final boolean isForDuet(String shootWay) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        if (!TextUtils.equals(shootWay, "duet") && !TextUtils.equals(shootWay, "duet_page")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final void setLibraryLoader(C0JXH c0jxh) {
        Intrinsics.checkNotNullParameter(null, "loader");
        NLE nle = NLE.LIZ;
        C0SRH c0srh = new C0SRH() { // from class: X.0RZj
            @Override // X.C0SRH
            public final boolean LIZ(List<String> list) {
                throw null;
            }
        };
        Intrinsics.checkNotNullParameter(c0srh, "<set-?>");
        NLE.LIZLLL = c0srh;
        TENativeLibsLoader.setLibraryLoad(new InterfaceC1765970vwm() { // from class: X.0RZk
            @Override // X.InterfaceC1765970vwm
            public final boolean LIZ(List<String> list) {
                throw null;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x010a  */
    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean correctRecordDefaultTab(int r6, java.util.List<?> r7) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.external.legacy.AVLegacyServiceImpl.correctRecordDefaultTab(int, java.util.List):boolean");
    }

    @Override // com.ss.android.ugc.aweme.services.external.ILegacyService
    public final void calculateItemCount(MusicWaveBean musicWaveBean, int i, long j) {
        float[] musicWavePointArray;
        Integer numValueOf;
        if (musicWaveBean != null && (musicWavePointArray = musicWaveBean.getMusicWavePointArray()) != null && musicWavePointArray.length != 0 && i > 0) {
            float[] musicWavePointArray2 = musicWaveBean.getMusicWavePointArray();
            if (musicWavePointArray2 != null) {
                numValueOf = Integer.valueOf(musicWavePointArray2.length);
            } else {
                numValueOf = null;
            }
            if (C0G0D.LJI(numValueOf) > i) {
                float[] musicWavePointArray3 = musicWaveBean.getMusicWavePointArray();
                if (musicWavePointArray3 == null) {
                    musicWavePointArray3 = new float[0];
                }
                VEMusicWaveBean resampleMusicWaveData = VEUtils.getResampleMusicWaveData(musicWavePointArray3, 0, i);
                if (resampleMusicWaveData != null) {
                    float[] waveBean = resampleMusicWaveData.getWaveBean();
                    if (waveBean != null && waveBean.length != 0) {
                        int length = waveBean.length;
                        for (int i2 = 0; i2 < length; i2++) {
                            if (Float.isNaN(waveBean[i2])) {
                                waveBean[i2] = 0.0f;
                            }
                        }
                    }
                    float[] waveBean2 = resampleMusicWaveData.getWaveBean();
                    if (waveBean2 != null && waveBean2.length != 0) {
                        float[] waveBean3 = resampleMusicWaveData.getWaveBean();
                        Intrinsics.checkNotNullExpressionValue(waveBean3, "getWaveBean(...)");
                        float[] fArrCopyOf = Arrays.copyOf(waveBean3, waveBean3.length);
                        Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
                        musicWaveBean.setMusicWavePointArray(fArrCopyOf);
                    }
                }
            }
        }
    }
}

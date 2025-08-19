package com.ss.android.ugc.aweme.aicreation;

import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.aigc.model.AIGenerationLivePhotoInfo;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationTaskInfo {
    public String LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public int LIZLLL;
    public final String LJ;
    public final int LJFF;
    public String LJI;
    public String LJII;
    public final long LJIIIIZZ;
    public AiGenerationTaskMediaEnum LJIIIZ;
    public List<String> LJIIJ;
    public List<String> LJIIJJI;
    public Effect LJIIL;
    public long LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public final String LJIILLIIL;
    public final int LJIIZILJ;
    public String LJIJ;
    public int LJIJI;
    public List<AIGenerationLivePhotoInfo> LJIJJ;
    public boolean LJIJJLI;
    public int LJIL;
    public final boolean LJJ;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public AICreationTaskInfo() {
        int i = ViewCompat.MEASURED_SIZE_MASK;
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        Object[] objArr4 = 0 == true ? 1 : 0;
        Object[] objArr5 = 0 == true ? 1 : 0;
        Object[] objArr6 = 0 == true ? 1 : 0;
        Object[] objArr7 = 0 == true ? 1 : 0;
        Object[] objArr8 = 0 == true ? 1 : 0;
        Object[] objArr9 = 0 == true ? 1 : 0;
        Object[] objArr10 = 0 == true ? 1 : 0;
        Object[] objArr11 = 0 == true ? 1 : 0;
        this(null, objArr, objArr2, 0, objArr3, 0 == true ? 1 : 0, objArr4, objArr5, 0L, objArr6, objArr7, objArr8, objArr9, objArr10, objArr11, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AICreationTaskInfo)) {
            return false;
        }
        AICreationTaskInfo aICreationTaskInfo = (AICreationTaskInfo) obj;
        return Intrinsics.areEqual(this.LIZ, aICreationTaskInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, aICreationTaskInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, aICreationTaskInfo.LIZJ) && this.LIZLLL == aICreationTaskInfo.LIZLLL && Intrinsics.areEqual(this.LJ, aICreationTaskInfo.LJ) && this.LJFF == aICreationTaskInfo.LJFF && Intrinsics.areEqual(this.LJI, aICreationTaskInfo.LJI) && Intrinsics.areEqual(this.LJII, aICreationTaskInfo.LJII) && this.LJIIIIZZ == aICreationTaskInfo.LJIIIIZZ && this.LJIIIZ == aICreationTaskInfo.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, aICreationTaskInfo.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, aICreationTaskInfo.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, aICreationTaskInfo.LJIIL) && this.LJIILIIL == aICreationTaskInfo.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, aICreationTaskInfo.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, aICreationTaskInfo.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, aICreationTaskInfo.LJIILLIIL) && this.LJIIZILJ == aICreationTaskInfo.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, aICreationTaskInfo.LJIJ) && this.LJIJI == aICreationTaskInfo.LJIJI && Intrinsics.areEqual(this.LJIJJ, aICreationTaskInfo.LJIJJ) && this.LJIJJLI == aICreationTaskInfo.LJIJJLI && this.LJIL == aICreationTaskInfo.LJIL && this.LJJ == aICreationTaskInfo.LJJ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31;
        String str = this.LJII;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LJIIIIZZ;
        int iHashCode3 = (((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LJIIIZ.hashCode()) * 31;
        List<String> list = this.LJIIJ;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJIIJJI;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Effect effect = this.LJIIL;
        int iHashCode6 = effect == null ? 0 : effect.hashCode();
        long j2 = this.LJIILIIL;
        int i = (((iHashCode5 + iHashCode6) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.LJIILJJIL;
        int iHashCode7 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIILL;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIILLIIL;
        int iHashCode9 = (((iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJIIZILJ) * 31;
        String str5 = this.LJIJ;
        int iHashCode10 = (((iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJIJI) * 31;
        List<AIGenerationLivePhotoInfo> list3 = this.LJIJJ;
        return ((((((iHashCode10 + (list3 != null ? list3.hashCode() : 0)) * 31) + (this.LJIJJLI ? 1231 : 1237)) * 31) + this.LJIL) * 31) + (this.LJJ ? 1231 : 1237);
    }

    public final String toString() {
        return "AICreationTaskInfo(effectId=" + this.LIZ + ", effectName=" + this.LIZIZ + ", taskId=" + this.LIZJ + ", taskStatus=" + this.LIZLLL + ", draftId=" + this.LJ + ", aigcType=" + this.LJFF + ", savePath=" + this.LJI + ", coverPath=" + this.LJII + ", createTime=" + this.LJIIIIZZ + ", mediaType=" + this.LJIIIZ + ", rawMediaSize=" + this.LJIIJ + ", multiImageList=" + this.LJIIJJI + ", effect=" + this.LJIIL + ", waitingTime=" + this.LJIILIIL + ", waitingTimeTip=" + this.LJIILJJIL + ", effectExtra=" + this.LJIILL + ", from=" + this.LJIILLIIL + ", queryScene=" + this.LJIIZILJ + ", aiLoraStaticCoverPath=" + this.LJIJ + ", serverKeyNodeWithInProgress=" + this.LJIJI + ", livePhotoList=" + this.LJIJJ + ", isMultiMode=" + this.LJIJJLI + ", taskFlags=" + this.LJIL + ", isUgcFusion=" + this.LJJ + ')';
    }

    public final Effect LIZIZ() {
        return this.LJIIL;
    }

    public final int getAigcType() {
        return this.LJFF;
    }

    public final String getCoverPath() {
        return this.LJII;
    }

    public final long getCreateTime() {
        return this.LJIIIIZZ;
    }

    public final String getDraftId() {
        return this.LJ;
    }

    public final String getEffectId() {
        return this.LIZ;
    }

    public final String getEffectName() {
        return this.LIZIZ;
    }

    public final AiGenerationTaskMediaEnum getMediaType() {
        return this.LJIIIZ;
    }

    public final String getSavePath() {
        return this.LJI;
    }

    public final String getTaskId() {
        return this.LIZJ;
    }

    public final int getTaskStatus() {
        return this.LIZLLL;
    }

    public final void LIZJ(Effect effect) {
        this.LJIIL = effect;
    }

    public final void LIZLLL(String str) {
        this.LJIILL = str;
    }

    public final void LJII(List<String> list) {
        this.LJIIJJI = list;
    }

    public final void LJIIIIZZ(List<String> list) {
        this.LJIIJ = list;
    }

    public final void LJIIIZ(int i) {
        this.LJIJI = i;
    }

    public final void LJIIJ(long j) {
        this.LJIILIIL = j;
    }

    public final void LJIIJJI(String str) {
        this.LJIILJJIL = str;
    }

    public final void setAiLoraStaticCoverPath(String str) {
        this.LJIJ = str;
    }

    public final void setCoverPath(String str) {
        this.LJII = str;
    }

    public final void setTaskStatus(int i) {
        this.LIZLLL = i;
    }

    public final void LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public final void LJI(AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum) {
        Intrinsics.checkNotNullParameter(aiGenerationTaskMediaEnum, "<set-?>");
        this.LJIIIZ = aiGenerationTaskMediaEnum;
    }

    public final void LJFF(int i, boolean z) {
        if (z) {
            this.LJIL = i | this.LJIL;
        } else {
            this.LJIL = (~i) & this.LJIL;
        }
    }

    public static AICreationTaskInfo LIZ(AICreationTaskInfo aICreationTaskInfo, String str, String str2, int i, String str3, int i2, String str4, AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum, boolean z, int i3) {
        String effectName;
        String str5;
        long j;
        List<String> list;
        List<String> list2;
        Effect effect;
        String str6;
        String str7;
        String str8;
        int i4;
        String str9;
        int i5;
        List<AIGenerationLivePhotoInfo> list3;
        boolean z2;
        int i6;
        boolean z3 = z;
        AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum2 = aiGenerationTaskMediaEnum;
        String str10 = str4;
        String str11 = str3;
        int i7 = i;
        String str12 = str2;
        int i8 = i2;
        String str13 = str;
        if ((i3 & 1) != 0) {
            str13 = aICreationTaskInfo.LIZ;
        }
        if ((i3 & 2) != 0) {
            effectName = aICreationTaskInfo.LIZIZ;
        } else {
            effectName = null;
        }
        if ((i3 & 4) != 0) {
            str12 = aICreationTaskInfo.LIZJ;
        }
        if ((i3 & 8) != 0) {
            i7 = aICreationTaskInfo.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            str11 = aICreationTaskInfo.LJ;
        }
        if ((i3 & 32) != 0) {
            i8 = aICreationTaskInfo.LJFF;
        }
        if ((i3 & 64) != 0) {
            str10 = aICreationTaskInfo.LJI;
        }
        if ((i3 & 128) != 0) {
            str5 = aICreationTaskInfo.LJII;
        } else {
            str5 = null;
        }
        long j2 = 0;
        if ((i3 & 256) != 0) {
            j = aICreationTaskInfo.LJIIIIZZ;
        } else {
            j = 0;
        }
        if ((i3 & 512) != 0) {
            aiGenerationTaskMediaEnum2 = aICreationTaskInfo.LJIIIZ;
        }
        if ((i3 & 1024) != 0) {
            list = aICreationTaskInfo.LJIIJ;
        } else {
            list = null;
        }
        if ((i3 & 2048) != 0) {
            list2 = aICreationTaskInfo.LJIIJJI;
        } else {
            list2 = null;
        }
        if ((i3 & 4096) != 0) {
            effect = aICreationTaskInfo.LJIIL;
        } else {
            effect = null;
        }
        if ((i3 & 8192) != 0) {
            j2 = aICreationTaskInfo.LJIILIIL;
        }
        if ((i3 & 16384) != 0) {
            str6 = aICreationTaskInfo.LJIILJJIL;
        } else {
            str6 = null;
        }
        if ((32768 & i3) != 0) {
            str7 = aICreationTaskInfo.LJIILL;
        } else {
            str7 = null;
        }
        if ((65536 & i3) != 0) {
            str8 = aICreationTaskInfo.LJIILLIIL;
        } else {
            str8 = null;
        }
        if ((131072 & i3) != 0) {
            i4 = aICreationTaskInfo.LJIIZILJ;
        } else {
            i4 = 0;
        }
        if ((262144 & i3) != 0) {
            str9 = aICreationTaskInfo.LJIJ;
        } else {
            str9 = null;
        }
        if ((524288 & i3) != 0) {
            i5 = aICreationTaskInfo.LJIJI;
        } else {
            i5 = 0;
        }
        if ((1048576 & i3) != 0) {
            list3 = aICreationTaskInfo.LJIJJ;
        } else {
            list3 = null;
        }
        if ((2097152 & i3) != 0) {
            z2 = aICreationTaskInfo.LJIJJLI;
        } else {
            z2 = false;
        }
        if ((4194304 & i3) != 0) {
            i6 = aICreationTaskInfo.LJIL;
        } else {
            i6 = 0;
        }
        if ((i3 & 8388608) != 0) {
            z3 = aICreationTaskInfo.LJJ;
        }
        aICreationTaskInfo.getClass();
        String effectId = str13;
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectName, "effectName");
        String taskId = str12;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        String draftId = str11;
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        String savePath = str10;
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        AiGenerationTaskMediaEnum mediaType = aiGenerationTaskMediaEnum2;
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        boolean z4 = z3;
        String str14 = str11;
        int i9 = i8;
        String str15 = str10;
        return new AICreationTaskInfo(str13, effectName, str12, i7, str14, i9, str15, str5, j, aiGenerationTaskMediaEnum2, list, list2, effect, j2, str6, str7, str8, i4, str9, i5, list3, z2, i6, z4);
    }

    public /* synthetic */ AICreationTaskInfo(String str, String str2, String str3, int i, String str4, int i2, String str5, String str6, long j, AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum, List list, List list2, Effect effect, String str7, String str8, int i3, int i4, boolean z, int i5) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? "特效" : str2, (i5 & 4) != 0 ? "" : str3, (i5 & 8) != 0 ? 0 : i, (i5 & 16) != 0 ? "" : str4, (i5 & 32) != 0 ? -1 : i2, (i5 & 64) != 0 ? "" : str5, (i5 & 128) == 0 ? str6 : "", (i5 & 256) != 0 ? 0L : j, (i5 & 512) != 0 ? AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage : aiGenerationTaskMediaEnum, (i5 & 1024) != 0 ? null : list, (i5 & 2048) != 0 ? null : list2, (i5 & 4096) != 0 ? null : effect, (i5 & 8192) != 0 ? -1L : 0L, null, (32768 & i5) != 0 ? null : str7, (65536 & i5) == 0 ? str8 : null, (131072 & i5) != 0 ? 0 : i3, null, (524288 & i5) != 0 ? 0 : i4, null, false, 0, (i5 & 8388608) != 0 ? false : z);
    }

    public AICreationTaskInfo(String effectId, String effectName, String taskId, int i, String draftId, int i2, String savePath, String str, long j, AiGenerationTaskMediaEnum mediaType, List<String> list, List<String> list2, Effect effect, long j2, String str2, String str3, String str4, int i3, String str5, int i4, List<AIGenerationLivePhotoInfo> list3, boolean z, int i5, boolean z2) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectName, "effectName");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        this.LIZ = effectId;
        this.LIZIZ = effectName;
        this.LIZJ = taskId;
        this.LIZLLL = i;
        this.LJ = draftId;
        this.LJFF = i2;
        this.LJI = savePath;
        this.LJII = str;
        this.LJIIIIZZ = j;
        this.LJIIIZ = mediaType;
        this.LJIIJ = list;
        this.LJIIJJI = list2;
        this.LJIIL = effect;
        this.LJIILIIL = j2;
        this.LJIILJJIL = str2;
        this.LJIILL = str3;
        this.LJIILLIIL = str4;
        this.LJIIZILJ = i3;
        this.LJIJ = str5;
        this.LJIJI = i4;
        this.LJIJJ = list3;
        this.LJIJJLI = z;
        this.LJIL = i5;
        this.LJJ = z2;
    }
}

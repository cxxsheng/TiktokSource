package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.model.template.InsertCommonEntranceResponse;
import com.ss.android.ugc.aweme.music.model.template.MusicTemplateResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicInterestData {
    public InsertCommonEntranceResponse commonEntranceResponse;
    public InterestEffectResponse effectResponse;
    public InterestFlashMobResponse flashMobResponse;
    public MusicTemplateResponse templateResponse;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicInterestData)) {
            return false;
        }
        MusicInterestData musicInterestData = (MusicInterestData) obj;
        return Intrinsics.areEqual(this.templateResponse, musicInterestData.templateResponse) && Intrinsics.areEqual(this.flashMobResponse, musicInterestData.flashMobResponse) && Intrinsics.areEqual(this.effectResponse, musicInterestData.effectResponse) && Intrinsics.areEqual(this.commonEntranceResponse, musicInterestData.commonEntranceResponse);
    }

    public final int hashCode() {
        MusicTemplateResponse musicTemplateResponse = this.templateResponse;
        int iHashCode = (musicTemplateResponse == null ? 0 : musicTemplateResponse.hashCode()) * 31;
        InterestFlashMobResponse interestFlashMobResponse = this.flashMobResponse;
        int iHashCode2 = (iHashCode + (interestFlashMobResponse == null ? 0 : interestFlashMobResponse.hashCode())) * 31;
        InterestEffectResponse interestEffectResponse = this.effectResponse;
        int iHashCode3 = (iHashCode2 + (interestEffectResponse == null ? 0 : interestEffectResponse.hashCode())) * 31;
        InsertCommonEntranceResponse insertCommonEntranceResponse = this.commonEntranceResponse;
        return iHashCode3 + (insertCommonEntranceResponse != null ? insertCommonEntranceResponse.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicInterestData(templateResponse=");
        sb.append(this.templateResponse);
        sb.append(", flashMobResponse=");
        sb.append(this.flashMobResponse);
        sb.append(", effectResponse=");
        sb.append(this.effectResponse);
        sb.append(", commonEntranceResponse=");
        sb.append(this.commonEntranceResponse);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final InsertCommonEntranceResponse LIZ() {
        return this.commonEntranceResponse;
    }

    public final InterestEffectResponse LIZIZ() {
        return this.effectResponse;
    }

    public final InterestFlashMobResponse LIZJ() {
        return this.flashMobResponse;
    }

    public final MusicTemplateResponse LIZLLL() {
        return this.templateResponse;
    }

    public MusicInterestData() {
        this(null, null, null, null);
    }

    public final boolean LJ() {
        InterestEffectResponse interestEffectResponse = this.effectResponse;
        if (interestEffectResponse == null || interestEffectResponse.LJJLIIIJLJLI() == null) {
            InterestFlashMobResponse interestFlashMobResponse = this.flashMobResponse;
            if (interestFlashMobResponse == null || interestFlashMobResponse.LJJLIIIJLJLI() == null) {
                MusicTemplateResponse musicTemplateResponse = this.templateResponse;
                if (musicTemplateResponse == null || musicTemplateResponse.getLvTemplates() == null) {
                    MusicTemplateResponse musicTemplateResponse2 = this.templateResponse;
                    if ((musicTemplateResponse2 == null || musicTemplateResponse2.getAwemeTemplates() == null) && this.commonEntranceResponse == null) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public MusicInterestData(MusicTemplateResponse musicTemplateResponse, InterestFlashMobResponse interestFlashMobResponse, InterestEffectResponse interestEffectResponse, InsertCommonEntranceResponse insertCommonEntranceResponse) {
        this.templateResponse = musicTemplateResponse;
        this.flashMobResponse = interestFlashMobResponse;
        this.effectResponse = interestEffectResponse;
        this.commonEntranceResponse = insertCommonEntranceResponse;
    }
}

package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AiPortraitSettingsConfig {

    @SerializedName("aigc_library_legal_notice")
    public final String aiProfilePortraitArchivesLegalNotice;

    @SerializedName("aigc_library_avatar_scan_bg")
    public final String aiProfilePortraitAvatarScanBg;

    @SerializedName("aigc_library_message_text")
    public final String aiProfilePortraitEntranceTitle;

    @SerializedName("aigc_library_idle_avatar_bg")
    public final String aiProfilePortraitIdleAvatarBg;

    @SerializedName("aigc_library_cover")
    public final String recordListDefaultCover;

    private Object[] getObjects() {
        return new Object[]{this.aiProfilePortraitEntranceTitle, this.recordListDefaultCover, this.aiProfilePortraitArchivesLegalNotice, this.aiProfilePortraitIdleAvatarBg, this.aiProfilePortraitAvatarScanBg};
    }

    public final AiPortraitSettingsConfig copy(String aiProfilePortraitEntranceTitle, String recordListDefaultCover, String aiProfilePortraitArchivesLegalNotice, String aiProfilePortraitIdleAvatarBg, String aiProfilePortraitAvatarScanBg) {
        Intrinsics.checkNotNullParameter(aiProfilePortraitEntranceTitle, "aiProfilePortraitEntranceTitle");
        Intrinsics.checkNotNullParameter(recordListDefaultCover, "recordListDefaultCover");
        Intrinsics.checkNotNullParameter(aiProfilePortraitArchivesLegalNotice, "aiProfilePortraitArchivesLegalNotice");
        Intrinsics.checkNotNullParameter(aiProfilePortraitIdleAvatarBg, "aiProfilePortraitIdleAvatarBg");
        Intrinsics.checkNotNullParameter(aiProfilePortraitAvatarScanBg, "aiProfilePortraitAvatarScanBg");
        return new AiPortraitSettingsConfig(aiProfilePortraitEntranceTitle, recordListDefaultCover, aiProfilePortraitArchivesLegalNotice, aiProfilePortraitIdleAvatarBg, aiProfilePortraitAvatarScanBg);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AiPortraitSettingsConfig) {
            return CheckNpe.checkEqual(((AiPortraitSettingsConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AiPortraitSettingsConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final String getAiProfilePortraitArchivesLegalNotice() {
        return this.aiProfilePortraitArchivesLegalNotice;
    }

    public final String getAiProfilePortraitAvatarScanBg() {
        return this.aiProfilePortraitAvatarScanBg;
    }

    public final String getAiProfilePortraitEntranceTitle() {
        return this.aiProfilePortraitEntranceTitle;
    }

    public final String getAiProfilePortraitIdleAvatarBg() {
        return this.aiProfilePortraitIdleAvatarBg;
    }

    public final String getRecordListDefaultCover() {
        return this.recordListDefaultCover;
    }

    public AiPortraitSettingsConfig() {
        this("", "", "", "", "");
    }

    public AiPortraitSettingsConfig(String aiProfilePortraitEntranceTitle, String recordListDefaultCover, String aiProfilePortraitArchivesLegalNotice, String aiProfilePortraitIdleAvatarBg, String aiProfilePortraitAvatarScanBg) {
        Intrinsics.checkNotNullParameter(aiProfilePortraitEntranceTitle, "aiProfilePortraitEntranceTitle");
        Intrinsics.checkNotNullParameter(recordListDefaultCover, "recordListDefaultCover");
        Intrinsics.checkNotNullParameter(aiProfilePortraitArchivesLegalNotice, "aiProfilePortraitArchivesLegalNotice");
        Intrinsics.checkNotNullParameter(aiProfilePortraitIdleAvatarBg, "aiProfilePortraitIdleAvatarBg");
        Intrinsics.checkNotNullParameter(aiProfilePortraitAvatarScanBg, "aiProfilePortraitAvatarScanBg");
        this.aiProfilePortraitEntranceTitle = aiProfilePortraitEntranceTitle;
        this.recordListDefaultCover = recordListDefaultCover;
        this.aiProfilePortraitArchivesLegalNotice = aiProfilePortraitArchivesLegalNotice;
        this.aiProfilePortraitIdleAvatarBg = aiProfilePortraitIdleAvatarBg;
        this.aiProfilePortraitAvatarScanBg = aiProfilePortraitAvatarScanBg;
    }
}

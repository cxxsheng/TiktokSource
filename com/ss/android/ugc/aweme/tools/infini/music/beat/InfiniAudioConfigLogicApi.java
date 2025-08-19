package com.ss.android.ugc.aweme.tools.infini.music.beat;

import X.InterfaceC383470Ety;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes10.dex */
public interface InfiniAudioConfigLogicApi extends InterfaceC383470Ety {
    void Vk1(boolean z, DisableChangeVoiceReason disableChangeVoiceReason);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DisableChangeVoiceReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DisableChangeVoiceReason[] $VALUES;
        public static final DisableChangeVoiceReason ExcludeEffectMusic;

        public static EnumEntries<DisableChangeVoiceReason> getEntries() {
            return $ENTRIES;
        }

        public static DisableChangeVoiceReason[] values() {
            return (DisableChangeVoiceReason[]) $VALUES.clone();
        }

        static {
            DisableChangeVoiceReason disableChangeVoiceReason = new DisableChangeVoiceReason();
            ExcludeEffectMusic = disableChangeVoiceReason;
            DisableChangeVoiceReason[] disableChangeVoiceReasonArr = {disableChangeVoiceReason};
            $VALUES = disableChangeVoiceReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(disableChangeVoiceReasonArr);
        }

        public static DisableChangeVoiceReason valueOf(String str) {
            return (DisableChangeVoiceReason) Enum.valueOf(DisableChangeVoiceReason.class, str);
        }
    }
}

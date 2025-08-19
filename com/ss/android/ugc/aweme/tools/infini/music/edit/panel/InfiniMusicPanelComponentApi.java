package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.AbstractC722690SGi;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes10.dex */
public interface InfiniMusicPanelComponentApi extends InterfaceC383470Ety {
    boolean Bb1();

    void Mn(boolean z, boolean z2);

    void OS();

    void Pl0(boolean z, DisableChangeVoiceReason disableChangeVoiceReason);

    void Um0();

    void XQ0();

    MutableLiveData bF0();

    void c01(float f, boolean z, boolean z2);

    C694510R5y c41();

    void fV(boolean z);

    void fv0(boolean z);

    void h4(boolean z);

    C694510R5y jm();

    void show();

    void showLoading(boolean z);

    void vF(AVMusic aVMusic);

    void wf1();

    boolean wr0();

    void xV(AVMusic aVMusic, AbstractC722690SGi abstractC722690SGi, InfiniMusicPlayInfo infiniMusicPlayInfo);

    void xc1();

    C694510R5y zj0();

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

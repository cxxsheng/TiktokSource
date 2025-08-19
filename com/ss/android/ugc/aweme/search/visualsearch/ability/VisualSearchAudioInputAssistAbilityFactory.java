package com.ss.android.ugc.aweme.search.visualsearch.ability;

import X.C1190570gyi;
import X.InterfaceC1190660gyr;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityId;
import com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory;

/* loaded from: classes12.dex */
public final class VisualSearchAudioInputAssistAbilityFactory implements IAbilityFactory {
    public static volatile VisualSearchAudioInputAssistAbilityFactory LIZ;

    public static VisualSearchAudioInputAssistAbilityFactory LIZ() {
        if (LIZ == null) {
            synchronized (VisualSearchAudioInputAssistAbilityFactory.class) {
                if (LIZ == null) {
                    LIZ = new VisualSearchAudioInputAssistAbilityFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory
    public final AbilityId id() {
        return AbilityId.VISUAL_AUDIO_INPUT_ASSIST;
    }

    @Override // com.ss.android.ugc.aweme.newhubble.ability.IAbilityFactory
    public final InterfaceC1190660gyr create(Object obj) {
        return new C1190570gyi();
    }
}

package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.tts;

import X.AbstractC1206910hP4;
import X.C1206590hOY;
import X.C1206640hOd;
import X.InterfaceC1206880hP1;
import com.ss.android.ugc.aweme.search.ai.commonbiz.tts.PlayingStatusStopEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.voice.AiChatVoiceBroadcastStateValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes20.dex */
public final class SearchAiTTS$updateVoiceBroadcastState$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ PlayingStatusStopEvent.Code $code;
    public final /* synthetic */ boolean $isBroadcasting;
    public final /* synthetic */ String $searchId;
    public final /* synthetic */ C1206640hOd this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiTTS$updateVoiceBroadcastState$1(C1206640hOd c1206640hOd, boolean z, String str, PlayingStatusStopEvent.Code code) {
        super(0);
        this.this$0 = c1206640hOd;
        this.$isBroadcasting = z;
        this.$searchId = str;
        this.$code = code;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        AbstractC1206910hP4 abstractC1206910hP4;
        AiChatVoiceBroadcastStateValue aiChatVoiceBroadcastStateValue;
        Integer numValueOf;
        InterfaceC1206880hP1 interfaceC1206880hP1LJIIIIZZ = this.this$0.LJIIIIZZ();
        if (interfaceC1206880hP1LJIIIIZZ != null && (abstractC1206910hP4 = (AbstractC1206910hP4) interfaceC1206880hP1LJIIIIZZ.LIZ(StateType.VOICE_BROADCAST)) != null) {
            C1206590hOY c1206590hOY = new C1206590hOY();
            boolean z = this.$isBroadcasting;
            String str = this.$searchId;
            PlayingStatusStopEvent.Code code = this.$code;
            if (z) {
                aiChatVoiceBroadcastStateValue = AiChatVoiceBroadcastStateValue.BROADCASTING;
            } else {
                aiChatVoiceBroadcastStateValue = AiChatVoiceBroadcastStateValue.IDLE;
            }
            c1206590hOY.LIZ = aiChatVoiceBroadcastStateValue;
            c1206590hOY.LIZIZ = str;
            if (code != null) {
                numValueOf = Integer.valueOf(code.getValue());
            } else {
                numValueOf = null;
            }
            c1206590hOY.LIZJ = numValueOf;
            abstractC1206910hP4.LIZIZ(c1206590hOY);
        }
        return Unit.INSTANCE;
    }
}

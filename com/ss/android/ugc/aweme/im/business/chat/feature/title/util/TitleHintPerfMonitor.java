package com.ss.android.ugc.aweme.im.business.chat.feature.title.util;

import X.C1711950uXe;
import X.C1717280ugF;
import X.C1723450uqC;
import X.C1754620veT;
import X.C1866710yZG;
import X.C20433414qf;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS865S0100000_34;

/* loaded from: classes29.dex */
public final class TitleHintPerfMonitor {
    public final SessionInfo LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    public final void LIZ() {
        if (this.LIZIZ != 0) {
            this.LIZJ = System.currentTimeMillis();
        }
        NoticeSessionUtilsKt.LIZJ("TitleHintPerfMonitor-enterFirstFrameAsync", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.title.util.TitleHintPerfMonitor$enterFirstFrameAsync$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String conversationId;
                String conversationId2;
                String conversationId3;
                HashMap map = new HashMap();
                TitleHintPerfMonitor titleHintPerfMonitor = this.this$0;
                map.put("duration", String.valueOf(titleHintPerfMonitor.LIZJ - titleHintPerfMonitor.LIZIZ));
                TitleHintPerfMonitor titleHintPerfMonitor2 = this.this$0;
                map.put("exp_duration", String.valueOf(titleHintPerfMonitor2.LIZJ - titleHintPerfMonitor2.LIZLLL));
                SessionInfo sessionInfo = this.this$0.LIZ;
                if (sessionInfo != null) {
                    conversationId = sessionInfo.getConversationId();
                } else {
                    conversationId = null;
                }
                for (Map.Entry entry : ((LinkedHashMap) C1717280ugF.LIZIZ(String.valueOf(C1754620veT.LJ(conversationId)))).entrySet()) {
                    map.put(entry.getKey(), entry.getValue());
                }
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                SessionInfo sessionInfo2 = this.this$0.LIZ;
                if (sessionInfo2 != null) {
                    conversationId2 = sessionInfo2.getConversationId();
                } else {
                    conversationId2 = null;
                }
                Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId2);
                if (conversationLJII != null) {
                    for (Map.Entry entry2 : C1717280ugF.LJ(conversationLJII).entrySet()) {
                        map.put(entry2.getKey(), entry2.getValue());
                    }
                }
                SessionInfo sessionInfo3 = this.this$0.LIZ;
                if (sessionInfo3 != null) {
                    conversationId3 = sessionInfo3.getConversationId();
                } else {
                    conversationId3 = null;
                }
                map.putAll(C1711950uXe.LIZ(conversationId3, null));
                C1866710yZG.LJFF("im_title_hint_event", map);
                TitleHintPerfMonitor titleHintPerfMonitor3 = this.this$0;
                titleHintPerfMonitor3.LIZIZ = 0L;
                titleHintPerfMonitor3.LIZJ = 0L;
                titleHintPerfMonitor3.LIZLLL = 0L;
                return Unit.INSTANCE;
            }
        }, true);
    }

    public final void LIZIZ() {
        this.LIZIZ = System.currentTimeMillis();
        NoticeSessionUtilsKt.LIZJ("TitleHintPerfMonitor-enterOnCreateTrace", new ALambdaS865S0100000_34(this, 382), true);
    }

    public TitleHintPerfMonitor(SessionInfo sessionInfo) {
        this.LIZ = sessionInfo;
    }
}

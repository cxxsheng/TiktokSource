package com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel;

import X.AbstractC1722200uoB;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes29.dex */
public final class InputTextChannel extends AbstractC1722200uoB {
    public List<? extends Map<String, String>> LIZIZ;

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return 28;
    }

    @Override // X.AbstractC1722200uoB
    public final int LJ() {
        return 0;
    }

    @Override // X.AbstractC1722200uoB
    public final int LJFF() {
        return 0;
    }

    public final String LJIIIIZZ() {
        Map map;
        List<? extends Map<String, String>> list = this.LIZIZ;
        if (list != null && (map = (Map) CollectionsKt___CollectionsKt.randomOrNull(list, Random.Default)) != null) {
            return (String) map.get("send_text");
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputTextChannel(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00be, code lost:
    
        if (r3 == null) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi] */
    @Override // X.AbstractC1722200uoB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII(android.content.Context r14, androidx.fragment.app.Fragment r15) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.InputTextChannel.LJII(android.content.Context, androidx.fragment.app.Fragment):boolean");
    }
}

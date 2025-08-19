package com.ss.android.ugc.aweme.im.business.chat.feature.input.old;

import X.C1717130ug0;
import X.C1717200ug7;
import X.C1717210ug8;
import X.C1717220ug9;
import com.ss.android.ugc.aweme.im.service.model.RecommendQuestion;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public interface InputLogicApi extends ExposeApi {
    void onChannelClick(int i);

    void sendMessage(CharSequence charSequence, List<C1717130ug0> list, C1717210ug8 c1717210ug8, C1717200ug7 c1717200ug7, C1717220ug9 c1717220ug9, Map<String, String> map, RecommendQuestion recommendQuestion, boolean z, Function0<Unit> function0);
}

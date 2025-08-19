package com.ss.android.ugc.aweme.im.sdk.chat.rips.list.refresh.business.step.filter;

import X.AbstractC1714170ubE;
import X.C1713620uaL;
import X.C1713660uaP;
import X.C1736770vBg;
import X.C582190Mli;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.StepTaskUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes29.dex */
public final class FilterConsultChatFullyUpdateStep extends AbstractC1714170ubE<C1713660uaP> {
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 855));

    @Override // X.AbstractC1714550ubq
    public final boolean LJIIIZ() {
        return LJIILL().isConsultChat();
    }

    @Override // X.AbstractC1714550ubq
    public final C1713620uaL<C1713660uaP> LJIIJ() throws JSONException {
        List<Message> list = LJII().LIZ;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Message msg = (Message) obj;
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (!C1736770vBg.LJIIZILJ(msg, LJIILL())) {
                if (arrayList.contains(msg)) {
                    android.os.Message message = StepTaskUtil.LIZ;
                    StepTaskUtil.LJIIIZ(msg, i, list.size(), LJIILL().getChatType());
                } else {
                    arrayList.add(msg);
                }
            }
            i = i2;
        }
        C582190Mli c582190Mli = (C582190Mli) this.LJIIL.getValue();
        if (c582190Mli != null) {
            int size = list.size() - arrayList.size();
            synchronized (c582190Mli) {
                c582190Mli.f = size;
            }
        }
        list.clear();
        list.addAll(arrayList);
        return new C1713620uaL<>(null, false, 3);
    }
}

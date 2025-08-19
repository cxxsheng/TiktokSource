package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.business;

import X.AbstractC1714170ubE;
import X.C0MQ2;
import X.C1712850uZ6;
import X.C1712960uZH;
import X.C1713620uaL;
import X.C1713660uaP;
import X.C174900f2;
import com.ss.android.ugc.aweme.im.abtest.ABIMBirthdayEmoji;
import com.ss.android.ugc.aweme.im.abtest.ABTestShowGroupGreetingMessageOnBottomBar;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS865S0100000_34;

/* loaded from: classes29.dex */
public final class DeleteGreetMessageStep extends AbstractC1714170ubE<C1713660uaP> {
    @Override // X.AbstractC1714550ubq
    public final C1713620uaL<C1713660uaP> LJIIJ() {
        if (C174900f2.LIZ) {
            ThreadExtensionKt.postOnUiThread(new ALambdaS865S0100000_34(this, 199));
        } else {
            EventBusWrapper.post(new C0MQ2(LJIILL()));
            if (ABTestShowGroupGreetingMessageOnBottomBar.LIZ()) {
                EventBusWrapper.post(new C1712850uZ6(LJIILL()));
            }
            if (ABIMBirthdayEmoji.LIZ()) {
                EventBusWrapper.post(new C1712960uZH(LJIILL()));
            }
        }
        return new C1713620uaL<>(null, false, 3);
    }
}

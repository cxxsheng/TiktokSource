package com.ss.android.ugc.aweme.im.sdk.core;

import X.InterfaceC561010Lse;
import Y.ACallableS392S0100000_4;
import bolts.Task;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Member;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import java.util.List;
import kotlin.jvm.internal.ALambdaS839S0100000_8;

/* loaded from: classes6.dex */
public final class SecUidOfIMUserManager$subscribe$1 implements InterfaceC561010Lse {
    public static final SecUidOfIMUserManager$subscribe$1 LIZ = new SecUidOfIMUserManager$subscribe$1();

    @Override // X.InterfaceC561010Lse
    public final void onInsertOrUpdate(List<Member> list, int i) {
        if (i > 0 && i != IMEnum.ConversationType.GROUP_CHAT) {
            Task.call(new ACallableS392S0100000_4(new ALambdaS839S0100000_8(list, (List<Member>) 232), 35), ImThreadManager.LJFF());
        }
    }
}

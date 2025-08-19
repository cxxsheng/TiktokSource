package com.ss.android.ugc.aweme.im.service.sub.xrtc;

import X.C0MPA;
import X.C1736080vAZ;
import X.C1736510vBG;
import X.C1736600vBP;
import X.C1736620vBR;
import X.C1736630vBS;
import X.C20437114rG;
import X.C20437514rK;
import X.InterfaceC1736610vBQ;
import X.InterfaceC1736700vBZ;
import X.InterfaceC557060LmH;
import Y.ACallableS31S0400000_34;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImDiskOptimize;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS111S0400000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class XrInteractiveProviderImpl implements InterfaceC1736700vBZ {
    public static final Lazy<XrInteractiveProviderImpl> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS332S0000000_34.get$arr$(712));
    public C1736600vBP LIZ;

    public final Boolean LIZ(Emoji emoji, String str) {
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        EmojiContent emojiContentObtain = EmojiContent.obtain(emoji);
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.LIZ.conversationId = str;
        builderLIZ.msgType(5);
        builderLIZ.content(C20437514rK.LIZIZ(emojiContentObtain));
        Message message = builderLIZ.build();
        C1736600vBP c1736600vBP = this.LIZ;
        if (c1736600vBP != null) {
            Intrinsics.checkNotNull(message);
            Intrinsics.checkNotNullParameter(message, "message");
            KProperty<Object>[] kPropertyArr = C1736080vAZ.LIZ;
            C1736630vBS c1736630vBS = C1736080vAZ.LIZIZ;
            KProperty<Object>[] kPropertyArr2 = C1736080vAZ.LIZ;
            KProperty<Object> property = kPropertyArr2[0];
            c1736630vBS.getClass();
            Intrinsics.checkNotNullParameter(property, "property");
            c1736630vBS.a = true;
            boolean zIsSelf = message.isSelf();
            C1736620vBR c1736620vBR = C1736080vAZ.LIZJ;
            KProperty<Object> property2 = kPropertyArr2[1];
            c1736620vBR.getClass();
            Intrinsics.checkNotNullParameter(property2, "property");
            c1736620vBR.a = zIsSelf;
            Iterator it = ((ArrayList) c1736600vBP.d).iterator();
            while (it.hasNext()) {
                InterfaceC1736610vBQ interfaceC1736610vBQ = (InterfaceC1736610vBQ) it.next();
                if (interfaceC1736610vBQ.LJ(message)) {
                    C1736510vBG c1736510vBGLIZLLL = interfaceC1736610vBQ.LIZLLL(message);
                    if (c1736510vBGLIZLLL.LIZ && !TextUtils.isEmpty(c1736510vBGLIZLLL.LIZIZ)) {
                        String str2 = c1736510vBGLIZLLL.LIZIZ;
                        if (ABImDiskOptimize.LIZIZ && !TextUtils.isEmpty(str2) && !FileUtils.LIZ(str2)) {
                            interfaceC1736610vBQ.LIZJ(c1736510vBGLIZLLL, new ALambdaS111S0400000_34(c1736600vBP, message, interfaceC1736610vBQ, c1736510vBGLIZLLL, 10));
                        } else {
                            Task.call(new ACallableS31S0400000_34(c1736510vBGLIZLLL, message, c1736600vBP, interfaceC1736610vBQ, 4), Task.UI_THREAD_EXECUTOR);
                        }
                        return Boolean.TRUE;
                    }
                    return Boolean.FALSE;
                }
            }
            return null;
        }
        return null;
    }
}

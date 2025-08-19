package com.ss.android.ugc.aweme.im.enter;

import X.AbstractC1727630uww;
import X.C1727620uwv;
import X.C1740710vI2;
import X.C1835810xlQ;
import X.C568800MCl;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomActivity;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes29.dex */
public final class OpenChatInterceptorV2 extends AbstractC1727630uww {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenChatInterceptorV2(Context context, EnterChatParamsV2 enterChatParams) {
        super(context, enterChatParams);
        Intrinsics.checkNotNullParameter(enterChatParams, "enterChatParams");
    }

    @Override // X.AbstractC1727630uww
    public final Object LIZ(C1727620uwv c1727620uwv, Continuation<? super C1835810xlQ> continuation) {
        if (C568800MCl.LJFF()) {
            Context contextLIZJ = this.LIZ;
            Intent intentA4 = ChatRoomActivity.a4(contextLIZJ, this.LIZIZ, c1727620uwv.LJ);
            if (intentA4 == null) {
                IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_ACTION, "innerStart intent is null", null);
                return null;
            }
            if (contextLIZJ == null) {
                contextLIZJ = C1740710vI2.LIZJ();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(contextLIZJ, intentA4);
            return null;
        }
        IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_ACTION, "OpenChatInterceptorV2 not on main thread, using Dispatchers.Main.immediate", null);
        return BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new OpenChatInterceptorV2$process$2(this, c1727620uwv, null), continuation);
    }
}

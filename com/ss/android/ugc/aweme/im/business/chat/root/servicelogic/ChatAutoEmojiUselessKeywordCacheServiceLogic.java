package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.InterfaceC1728110uxi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiUselessKeywordCacheManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.HashMap;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ChatAutoEmojiUselessKeywordCacheServiceLogic extends RipsServiceLogic {
    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        AutoEmojiUselessKeywordCacheManager.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        IMModuleTag iMModuleTag = AutoEmojiUselessKeywordCacheManager.LIZ;
        IMLog2.LIZ(iMModuleTag, "onChatDestroy", null);
        int i = AutoEmojiUselessKeywordCacheManager.LJIIIZ - 1;
        AutoEmojiUselessKeywordCacheManager.LJIIIZ = i;
        if (i > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remain available, conversationCount=");
            sb.append(AutoEmojiUselessKeywordCacheManager.LJIIIZ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        ((HashMap) AutoEmojiUselessKeywordCacheManager.LJI).clear();
        ((TreeMap) AutoEmojiUselessKeywordCacheManager.LJII).clear();
        AutoEmojiUselessKeywordCacheManager.LJIIJ = 0L;
        AutoEmojiUselessKeywordCacheManager.LJIIIIZZ = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatAutoEmojiUselessKeywordCacheServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }
}

package com.ss.android.ugc.aweme.im.business.group.groupchains.data;

import X.C1723450uqC;
import X.C1750190vXK;
import Y.AConsumerS121S0100000_34;
import android.os.SystemClock;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS26S1100100_34;
import kotlin.jvm.internal.ALambdaS8S2100100_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class GroupChainsDataFetcher {
    public final String LIZ;
    public final Lazy LIZIZ;
    public int LIZJ;

    public GroupChainsDataFetcher(String convId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        this.LIZ = convId;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(424));
        this.LIZJ = -1;
    }

    public final void LIZIZ(String from) {
        int iIntValue;
        Map<String, String> ext;
        String str;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(from, "from");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ);
        if (conversationLJII == null) {
            return;
        }
        ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
        if (coreInfo != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:s_group_chains_version")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        IMKevaConfig.Companion.getClass();
        int groupChainsVersion = C1750190vXK.LIZ().getGroupChainsVersion(this.LIZ);
        if (this.LIZJ != iIntValue) {
            this.LIZJ = iIntValue;
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_CHAINS;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkRangeVersion from: ");
            sb.append(from);
            sb.append(" convId:");
            sb.append(this.LIZ);
            sb.append(" server: ");
            sb.append(iIntValue);
            sb.append(" local: ");
            sb.append(groupChainsVersion);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (iIntValue > groupChainsVersion) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("realRequestRangeGroupChains start convId:");
                sb2.append(this.LIZ);
                sb2.append(" beginVersion:");
                sb2.append(groupChainsVersion);
                sb2.append(" endVersion:");
                sb2.append(iIntValue);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((CompositeDisposable) this.LIZIZ.getValue()).add(ChatRoomApiUtil.LIZ.getRangeGroupChains(this.LIZ, groupChainsVersion, iIntValue).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS121S0100000_34(new ALambdaS26S1100100_34(this, from, jElapsedRealtime, 0), 70), new AConsumerS121S0100000_34(new ALambdaS26S1100100_34(this, from, jElapsedRealtime, 1), 70)));
            }
        }
    }

    public final void LIZ(String chainsId, String from) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(chainsId, "chainsId");
        Intrinsics.checkNotNullParameter(from, "from");
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_CHAINS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestGroupChains start from: ");
        sb.append(from);
        sb.append(" convId:");
        sb.append(this.LIZ);
        sb.append(" chainsId:");
        sb.append(chainsId);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str = this.LIZ;
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(from);
        if (intOrNull != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        ((CompositeDisposable) this.LIZIZ.getValue()).add(ChatRoomApiUtil.LIZ.getGroupChains(str, chainsId, iIntValue).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS121S0100000_34(new ALambdaS8S2100100_34(from, this, chainsId, jElapsedRealtime, 0), 70), new AConsumerS121S0100000_34(new ALambdaS8S2100100_34(from, this, chainsId, jElapsedRealtime, 1), 70)));
    }
}

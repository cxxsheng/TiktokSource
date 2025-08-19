package com.ss.android.ugc.aweme.im.business.group.groupchains;

import X.C1723450uqC;
import X.C1731270v2o;
import X.C1IVF;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMGroupChainsSettings;
import com.ss.android.ugc.aweme.im.business.group.groupchains.data.GroupChainsDataRepository;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Lazy;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes29.dex */
public final class GroupChainsEntranceManager {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.String] */
    public static void LIZ(boolean z, String str, GroupChainsContent groupChainsContent, Message message) {
        String str2;
        String chainsId;
        String str3;
        C1IVF c1ivf = IMGroupChainsSettings.LIZ;
        if (z) {
            str2 = (String) IMGroupChainsSettings.LJFF.getValue();
        } else {
            str2 = (String) IMGroupChainsSettings.LJI.getValue();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        boolean z2 = false;
        if (!z && groupChainsContent != null && (chainsId = groupChainsContent.getChainsId()) != null && chainsId.length() != 0) {
            Lazy lazy = GroupChainsDataRepository.LIZ;
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            C1731270v2o c1731270v2oLIZ = GroupChainsDataRepository.LIZ(str3, chainsId);
            if (c1731270v2oLIZ != null) {
                objectRef.element = GsonUtil.LJIIL(c1731270v2oLIZ);
            }
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (str2 == null || str2.length() == 0 || conversationLJII == null) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_CHAINS;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startInner failed convId: ");
            sb.append(str);
            sb.append(" url: ");
            sb.append(str2);
            sb.append(" conversation != null: ");
            if (conversationLJII != null) {
                z2 = true;
            }
            sb.append(z2);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new GroupChainsEntranceManager$startInner$2(str, z, groupChainsContent, objectRef, str2, conversationLJII, message, null), 2, null);
    }
}

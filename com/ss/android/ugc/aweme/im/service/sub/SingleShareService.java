package com.ss.android.ugc.aweme.im.service.sub;

import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754620veT;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC399080Fe3;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.model.SingleShareMsgConfig;
import com.ss.android.ugc.aweme.im.sdk.share.model.SingleShareMsgItemConfig;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes54.dex */
public final class SingleShareService implements InterfaceC399080Fe3 {
    public static final SingleShareService LIZ = new SingleShareService();

    @Override // X.InterfaceC399080Fe3
    public final boolean LIZ(SharePackage sharePackage, IMContact contact, Function3<? super SharePackage, ? super BaseContent, ? super Integer, Unit> shareCall) {
        SingleShareMsgConfig singleShareMsgConfig;
        List<SingleShareMsgItemConfig> list;
        String str;
        String strLIZJ;
        Bundle extras;
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(shareCall, "shareCall");
        ALambdaS945S0100000_8 aLambdaS945S0100000_8 = new ALambdaS945S0100000_8(shareCall, (Function3<? super SharePackage, ? super BaseContent, ? super Integer, Unit>) 57);
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (contact instanceof IMUser) {
            IMUser iMUser = (IMUser) contact;
            if (iMUser.isBlock() || iMUser.isBlocked() || iMUser.getFollowStatus() != 2) {
                C1745020vOz.LJII(contextLIZJ, R.string.__res_0x7f1144a3, 0, 12);
                return false;
            }
        }
        Serializable serializable = null;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            serializable = extras.getSerializable("msgIds");
        }
        if ((serializable instanceof SingleShareMsgConfig) && (singleShareMsgConfig = (SingleShareMsgConfig) serializable) != null && (list = singleShareMsgConfig.getList()) != null && !list.isEmpty()) {
            int size = singleShareMsgConfig.getList().size();
            if ((contact instanceof IMConversation) && ((IMConversation) contact).isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            String uidS = contact.getUidS();
            if (uidS == null) {
                uidS = "";
            }
            if (contact instanceof IMConversation) {
                strLIZJ = ((IMConversation) contact).getConversationId();
            } else {
                strLIZJ = C1754620veT.LIZJ(uidS);
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("chat_type", str);
            c1849320y7D.LJJIFFI("to_user_id", uidS);
            c1849320y7D.LJJIFFI("conversation_id", strLIZJ);
            c1849320y7D.LJIL(size, "message_cnt");
            C1866710yZG.LJFF("multi_message_share", c1849320y7D.builder());
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new SingleShareHelper$shareBySingle$1(singleShareMsgConfig, contact, contextLIZJ, sharePackage, aLambdaS945S0100000_8, null), 3, null);
            return true;
        }
        C1745020vOz.LJII(contextLIZJ, R.string.__res_0x7f1144a3, 0, 12);
        return false;
    }
}

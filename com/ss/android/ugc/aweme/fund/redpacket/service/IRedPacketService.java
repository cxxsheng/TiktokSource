package com.ss.android.ugc.aweme.fund.redpacket.service;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketChatViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;

/* loaded from: classes42.dex */
public interface IRedPacketService {
    boolean LIZ(FragmentActivity fragmentActivity, Message message, String str);

    boolean LIZIZ(FragmentActivity fragmentActivity, String str, String str2, boolean z, String str3);

    void LJII(FragmentActivity fragmentActivity, Message message, String str, SessionInfo sessionInfo);

    RedPacketChatViewModel LJIIIIZZ(FragmentActivity fragmentActivity);

    boolean LJIIIZ(FragmentActivity fragmentActivity, RedPacketSendParams redPacketSendParams);

    QUIModule LJIIJ();

    void LJIIJJI(Activity activity, String str, String str2, String str3, String str4, String str5);
}

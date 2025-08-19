package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel;

import X.C1027650cjw;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sharer.ext.SaveLocalChannel;

/* loaded from: classes18.dex */
public final class SaveLocalChannelNewStyle extends SaveLocalChannel {
    @Override // com.ss.android.ugc.aweme.sharer.ext.SaveLocalChannel, X.InterfaceC1094210eTI
    public final int LJIIJ() {
        if (C1027650cjw.LIZ()) {
            if (TiktokSkinHelper.isNightMode()) {
                return R.drawable.__res_0x7f0811ed;
            }
            return R.drawable.__res_0x7f0811ec;
        }
        return R.drawable.__res_0x7f083376;
    }
}

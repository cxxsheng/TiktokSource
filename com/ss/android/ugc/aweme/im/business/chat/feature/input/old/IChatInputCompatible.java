package com.ss.android.ugc.aweme.im.business.chat.feature.input.old;

import X.InterfaceC1718330uhw;
import android.view.View;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.AnchorType;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.Map;

/* loaded from: classes29.dex */
public interface IChatInputCompatible extends ExposeApi {
    int getInputType();

    InterfaceC1718330uhw getLightMsgDelegate();

    void sendBigEmoji(View view, BaseEmoji baseEmoji, int i, int i2, Map<String, ? extends Object> map, String str);

    void showPopTip(AnchorType anchorType, String str, int i);

    void switchInput(int i, boolean z, boolean z2);
}

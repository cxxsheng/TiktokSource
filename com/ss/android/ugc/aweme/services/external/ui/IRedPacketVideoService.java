package com.ss.android.ugc.aweme.services.external.ui;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes5.dex */
public interface IRedPacketVideoService {
    String getFlashMobJoinDesc();

    String getFlashMobTitle();

    boolean isFamiliarRedEnvelopShowing();

    void showNeutralDialog(Context context, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener);

    void showNormalDialog(Context context, String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2);
}

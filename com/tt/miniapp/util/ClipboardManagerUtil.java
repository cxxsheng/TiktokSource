package com.tt.miniapp.util;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import com.GlobalProxyLancet;

/* loaded from: classes52.dex */
public class ClipboardManagerUtil {
    public static void set(String str, Context context) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip((ClipboardManager) context.getSystemService("clipboard"), ClipData.newPlainText(str, str));
    }
}

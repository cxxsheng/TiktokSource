package com.bytedance.ug.sdk.luckycat.impl.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.util.ArrayList;

/* loaded from: classes21.dex */
public class ClipboardHelper {
    public static String getClipBoardText(Context context) {
        return getClipBoardText(context, "default");
    }

    public static void appendText(Context context, CharSequence charSequence) {
        appendText(context, charSequence, "default");
    }

    public static String getClipBoardText(Context context, String str) {
        CharSequence text;
        if (LuckyCatConfigManager.getInstance().isEnableClipboardOutside()) {
            return LuckyCatConfigManager.getInstance().getClipBoardText(0, str);
        }
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        if (clipboardManager == null) {
            return "";
        }
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_hasPrimaryClip(clipboardManager) && (GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClipDescription(clipboardManager).hasMimeType("text/plain") || GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClipDescription(clipboardManager).hasMimeType("text/html"))) {
                ClipData.Item itemAt = GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip(clipboardManager).getItemAt(0);
                if (itemAt.getText() == null || (text = itemAt.getText()) == null) {
                    return "";
                }
                return text.toString();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ut.ClipboardHelper", "gcli1boate", "java/lang/Throwable", ProfileManager.VERSION);
            th.toString();
        }
        return "";
    }

    public static void clearClipBoard(Context context, String str) {
        ClipboardManager clipboardManager;
        ClipData clipDataCom_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip;
        if (TextUtils.isEmpty(str) || (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) == null || (clipDataCom_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip = GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip(clipboardManager)) == null) {
            return;
        }
        try {
            if (clipDataCom_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip.getItemCount() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < clipDataCom_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip.getItemCount(); i++) {
                    ClipData.Item itemAt = clipDataCom_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip.getItemAt(i);
                    if (itemAt != null && (itemAt.getText() == null || (!str.equals(itemAt.getText().toString()) && !itemAt.getText().toString().contains(str)))) {
                        arrayList.add(itemAt);
                    }
                }
                if (arrayList.size() > 0) {
                    ClipData clipData = new ClipData(clipDataCom_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip.getDescription(), (ClipData.Item) arrayList.get(0));
                    for (int i2 = 1; i2 < arrayList.size(); i2++) {
                        clipData.addItem((ClipData.Item) arrayList.get(i2));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip(clipboardManager, clipData);
                    return;
                }
            }
            if (clipDataCom_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip.getItemCount() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip(clipboardManager, ClipData.newPlainText("", ""));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ut.ClipboardHelper", "clecli1boa", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void setText(Context context, CharSequence charSequence, CharSequence charSequence2) {
        setText(context, charSequence, charSequence2, "default");
    }

    public static void appendText(Context context, CharSequence charSequence, String str) {
        try {
            if (LuckyCatConfigManager.getInstance().isEnableClipboardOutside()) {
                LuckyCatConfigManager.getInstance().setClipBoardText("", charSequence, true, str);
                return;
            }
            ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
            ClipData clipDataCom_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip = GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip(clipboardManager);
            clipDataCom_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip.addItem(new ClipData.Item(charSequence));
            GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip(clipboardManager, clipDataCom_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.ut.ClipboardHelper", "appendText", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void setText(Context context, CharSequence charSequence, CharSequence charSequence2, String str) {
        if (LuckyCatConfigManager.getInstance().isEnableClipboardOutside()) {
            LuckyCatConfigManager.getInstance().setClipBoardText(charSequence, charSequence2, false, str);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip((ClipboardManager) context.getSystemService("clipboard"), ClipData.newPlainText(charSequence, charSequence2));
        }
    }
}

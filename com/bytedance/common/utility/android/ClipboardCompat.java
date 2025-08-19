package com.bytedance.common.utility.android;

import android.content.ClipData;
import android.content.Context;
import android.text.ClipboardManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes52.dex */
public class ClipboardCompat {
    public static final ClipboardImpl IMPL = new HoneycombClipboardImpl();

    public interface ClipboardImpl {
        void setText(Context context, CharSequence charSequence, CharSequence charSequence2);
    }

    public static class BaseClipboardImpl implements ClipboardImpl {
        public static void com_bytedance_common_utility_android_ClipboardCompat$BaseClipboardImpl_1931933646_android_text_ClipboardManager_setText(ClipboardManager clipboardManager, CharSequence charSequence) {
            if (HeliosOptimize.shouldSkip(101812, clipboardManager)) {
                clipboardManager.setText(charSequence);
                return;
            }
            Object[] objArr = {charSequence};
            if (HeliosOptimize.shouldSkip(101812, clipboardManager, objArr)) {
                clipboardManager.setText(charSequence);
                return;
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/CharSequence;)V");
            extraInfo.setHashTokenValue(1931933646);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(101812, "android/text/ClipboardManager", "setText", clipboardManager, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
            clipboardManager.setText(charSequence);
        }

        @Override // com.bytedance.common.utility.android.ClipboardCompat.ClipboardImpl
        public void setText(Context context, CharSequence charSequence, CharSequence charSequence2) {
            com_bytedance_common_utility_android_ClipboardCompat$BaseClipboardImpl_1931933646_android_text_ClipboardManager_setText((ClipboardManager) context.getSystemService("clipboard"), charSequence2);
        }
    }

    public static class HoneycombClipboardImpl implements ClipboardImpl {
        @Override // com.bytedance.common.utility.android.ClipboardCompat.ClipboardImpl
        public void setText(Context context, CharSequence charSequence, CharSequence charSequence2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip((android.content.ClipboardManager) context.getSystemService("clipboard"), ClipData.newPlainText(charSequence, charSequence2));
        }
    }

    public static void setText(Context context, CharSequence charSequence, CharSequence charSequence2) {
        if (context != null && charSequence != null && charSequence2 != null) {
            try {
                IMPL.setText(context, charSequence, charSequence2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.uti1.a.cli11", "sete", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}

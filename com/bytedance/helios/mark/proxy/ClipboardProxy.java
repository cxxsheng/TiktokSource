package com.bytedance.helios.mark.proxy;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* loaded from: classes14.dex */
public final class ClipboardProxy {
    public static final ClipboardProxy INSTANCE = new ClipboardProxy();

    /* renamed from: com_bytedance_helios_mark_proxy_ClipboardProxy_-512890046_android_content_ClipboardManager_setText, reason: not valid java name */
    public static void m399x50c2ba9d(ClipboardManager clipboardManager, CharSequence charSequence) {
        if (HeliosOptimize.shouldSkip(101808, clipboardManager)) {
            clipboardManager.setText(charSequence);
            return;
        }
        Object[] objArr = {charSequence};
        if (HeliosOptimize.shouldSkip(101808, clipboardManager, objArr)) {
            clipboardManager.setText(charSequence);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/CharSequence;)V");
        extraInfo.setHashTokenValue(-512890046);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(101808, "android/content/ClipboardManager", "setText", clipboardManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        clipboardManager.setText(charSequence);
    }

    /* renamed from: com_bytedance_helios_mark_proxy_ClipboardProxy_-734624770_android_content_ClipboardManager_getText, reason: not valid java name */
    public static CharSequence m400x711984da(ClipboardManager clipboardManager) {
        if (HeliosOptimize.shouldSkip(101804, clipboardManager)) {
            return clipboardManager.getText();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101804, clipboardManager, objArr)) {
            return clipboardManager.getText();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/CharSequence;");
        extraInfo.setHashTokenValue(-734624770);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101804, "android/content/ClipboardManager", "getText", clipboardManager, objArr, "java.lang.CharSequence", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101804, "android/content/ClipboardManager", "getText", clipboardManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (CharSequence) resultPreInvoke.getReturnValue();
        }
        CharSequence text = clipboardManager.getText();
        heliosApiHook.postInvoke(101804, "android/content/ClipboardManager", "getText", clipboardManager, objArr, text, extraInfo, true);
        return text;
    }

    public static void com_bytedance_helios_mark_proxy_ClipboardProxy_1650457639_android_content_ClipboardManager_addPrimaryClipChangedListener(ClipboardManager clipboardManager, ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener) {
        if (HeliosOptimize.shouldSkip(101801, clipboardManager)) {
            clipboardManager.addPrimaryClipChangedListener(onPrimaryClipChangedListener);
            return;
        }
        Object[] objArr = {onPrimaryClipChangedListener};
        if (HeliosOptimize.shouldSkip(101801, clipboardManager, objArr)) {
            clipboardManager.addPrimaryClipChangedListener(onPrimaryClipChangedListener);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ClipboardManager$OnPrimaryClipChangedListener;)V");
        extraInfo.setHashTokenValue(1650457639);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(101801, "android/content/ClipboardManager", "addPrimaryClipChangedListener", clipboardManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        clipboardManager.addPrimaryClipChangedListener(onPrimaryClipChangedListener);
    }

    @JvmStatic
    public static final ClipData getPrimaryClip(ClipboardManager clipboardManager, TokenCert tokenCert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            try {
                return ClipboardEntry.Companion.getPrimaryClip(clipboardManager, tokenCert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.ClipboardProxy", "gpri5cli1", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip(clipboardManager);
    }

    @JvmStatic
    public static final ClipDescription getPrimaryClipDescription(ClipboardManager clipboardManager, TokenCert tokenCert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            try {
                return ClipboardEntry.Companion.getPrimaryClipDescription(clipboardManager, tokenCert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.ClipboardProxy", "getPrimaryClipDescription", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClipDescription(clipboardManager);
    }

    @JvmStatic
    public static final CharSequence getText(ClipboardManager clipboardManager, TokenCert tokenCert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            try {
                return ClipboardEntry.Companion.getText(clipboardManager, (Cert) tokenCert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.ClipboardProxy", "gte", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }
        return m400x711984da(clipboardManager);
    }

    @JvmStatic
    public static final void addPrimaryClipChangedListener(ClipboardManager clipboardManager, ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener, TokenCert tokenCert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            try {
                ClipboardEntry.Companion.addPrimaryClipChangedListener(clipboardManager, onPrimaryClipChangedListener, tokenCert);
                return;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.ClipboardProxy", "addPrimaryClipChangedListener", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        com_bytedance_helios_mark_proxy_ClipboardProxy_1650457639_android_content_ClipboardManager_addPrimaryClipChangedListener(clipboardManager, onPrimaryClipChangedListener);
    }

    @JvmStatic
    public static final void setPrimaryClip(ClipboardManager clipboardManager, ClipData clipData, TokenCert tokenCert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            try {
                ClipboardEntry.Companion.setPrimaryClip(clipboardManager, clipData, tokenCert);
                return;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.ClipboardProxy", "sepri5cli1", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip(clipboardManager, clipData);
    }

    @JvmStatic
    public static final void setText(ClipboardManager clipboardManager, CharSequence charSequence, TokenCert tokenCert) {
        if (SensitiveMarkEnable.INSTANCE.getEnable()) {
            try {
                ClipboardEntry.Companion.setText(clipboardManager, charSequence, (Cert) tokenCert);
                return;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.mark.pro15.ClipboardProxy", "sete", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        m399x50c2ba9d(clipboardManager, charSequence);
    }
}

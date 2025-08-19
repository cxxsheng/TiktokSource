package com.bytedance.bpea.entry.api.clipboard;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.bpea.basics.EntryCategory;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS851S0100000_20;

/* loaded from: classes14.dex */
public final class ClipboardEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final void addPrimaryClipChangedListener(ClipboardManager clipboardManager, ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener, Cert cert) {
        Companion.addPrimaryClipChangedListener(clipboardManager, onPrimaryClipChangedListener, cert);
    }

    @JvmStatic
    public static final void checkGetText(ClipboardManager clipboardManager, Cert cert, Function1<? super CheckResult, Unit> function1) {
        Companion.checkGetText(clipboardManager, cert, function1);
    }

    @JvmStatic
    public static final void checkSetText(ClipboardManager clipboardManager, Cert cert, Function1<? super CheckResult, Unit> function1) {
        Companion.checkSetText(clipboardManager, cert, function1);
    }

    @JvmStatic
    public static final void clearPrimaryClip(ClipboardManager clipboardManager, Cert cert) {
        Companion.clearPrimaryClip(clipboardManager, cert);
    }

    @JvmStatic
    public static final ClipData getPrimaryClip(ClipboardManager clipboardManager, Cert cert) {
        return Companion.getPrimaryClip(clipboardManager, cert);
    }

    @JvmStatic
    public static final ClipDescription getPrimaryClipDescription(ClipboardManager clipboardManager, Cert cert) {
        return Companion.getPrimaryClipDescription(clipboardManager, cert);
    }

    @JvmStatic
    public static final CharSequence getText(ClipboardManager clipboardManager, Cert cert) {
        return Companion.getText(clipboardManager, cert);
    }

    @JvmStatic
    public static final CharSequence getText(android.text.ClipboardManager clipboardManager, Cert cert) {
        return Companion.getText(clipboardManager, cert);
    }

    @JvmStatic
    public static final boolean hasPrimaryClip(ClipboardManager clipboardManager, Cert cert) {
        return Companion.hasPrimaryClip(clipboardManager, cert);
    }

    @JvmStatic
    public static final boolean hasText(ClipboardManager clipboardManager, Cert cert) {
        return Companion.hasText(clipboardManager, cert);
    }

    @JvmStatic
    public static final boolean hasText(android.text.ClipboardManager clipboardManager, Cert cert) {
        return Companion.hasText(clipboardManager, cert);
    }

    @JvmStatic
    public static final void removePrimaryClipChangedListener(ClipboardManager clipboardManager, ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener, Cert cert) {
        Companion.removePrimaryClipChangedListener(clipboardManager, onPrimaryClipChangedListener, cert);
    }

    @JvmStatic
    public static final void setPrimaryClip(ClipboardManager clipboardManager, ClipData clipData, Cert cert) {
        Companion.setPrimaryClip(clipboardManager, clipData, cert);
    }

    @JvmStatic
    public static final void setText(ClipboardManager clipboardManager, CharSequence charSequence, Cert cert) {
        Companion.setText(clipboardManager, charSequence, cert);
    }

    @JvmStatic
    public static final void setText(android.text.ClipboardManager clipboardManager, CharSequence charSequence, Cert cert) {
        Companion.setText(clipboardManager, charSequence, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final void clearPrimaryClip(final ClipboardManager clipboardManager, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildClipboardContext(cert, "clipboard_clear", 101800), new Function0<Unit>() { // from class: com.bytedance.bpea.entry.api.clipboard.ClipboardEntry$Companion$clearPrimaryClip$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* renamed from: com_bytedance_bpea_entry_api_clipboard_ClipboardEntry$Companion$clearPrimaryClip$1_-1472481311_android_content_ClipboardManager_clearPrimaryClip, reason: not valid java name */
                public static void m378xa935bf7e(ClipboardManager clipboardManager2) {
                    if (HeliosOptimize.shouldSkip(101800, clipboardManager2)) {
                        clipboardManager2.clearPrimaryClip();
                        return;
                    }
                    Object[] objArr = new Object[0];
                    if (HeliosOptimize.shouldSkip(101800, clipboardManager2, objArr)) {
                        clipboardManager2.clearPrimaryClip();
                        return;
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                    extraInfo.setHashTokenValue(-1472481311);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(101800, "android/content/ClipboardManager", "clearPrimaryClip", clipboardManager2, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                    clipboardManager2.clearPrimaryClip();
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    m378xa935bf7e(clipboardManager);
                    return Unit.INSTANCE;
                }
            });
        }

        @JvmStatic
        public final ClipData getPrimaryClip(ClipboardManager clipboardManager, Cert cert) {
            return (ClipData) BaseAuthEntry.Companion.checkAndCall(buildClipboardContext(cert, "clipboard_getClip", 101803), new ALambdaS851S0100000_20(clipboardManager, 56));
        }

        @JvmStatic
        public final ClipDescription getPrimaryClipDescription(ClipboardManager clipboardManager, Cert cert) {
            return (ClipDescription) BaseAuthEntry.Companion.checkAndCall(buildClipboardContext(cert, "clipboard_getDescription", 101809), new ALambdaS851S0100000_20(clipboardManager, 57));
        }

        @JvmStatic
        public final CharSequence getText(ClipboardManager clipboardManager, Cert cert) {
            return (CharSequence) BaseAuthEntry.Companion.checkAndCall(buildClipboardContext(cert, "clipboard_getText", 101804), new ALambdaS837S0100000_6(clipboardManager, 241));
        }

        @JvmStatic
        public final boolean hasPrimaryClip(ClipboardManager clipboardManager, Cert cert) {
            return ((Boolean) BaseAuthEntry.Companion.checkAndCall(buildClipboardContext(cert, "clipboard_hasClip", 101805), new ALambdaS851S0100000_20(clipboardManager, 58))).booleanValue();
        }

        @JvmStatic
        public final boolean hasText(ClipboardManager clipboardManager, Cert cert) {
            return ((Boolean) BaseAuthEntry.Companion.checkAndCall(buildClipboardContext(cert, "clipboard_hasText", 101806), new ALambdaS837S0100000_6(clipboardManager, 243))).booleanValue();
        }

        @JvmStatic
        public final CharSequence getText(android.text.ClipboardManager clipboardManager, Cert cert) {
            return (CharSequence) BaseAuthEntry.Companion.checkAndCall(buildClipboardContext(cert, "clipboard_getText", 101804), new ALambdaS837S0100000_6(clipboardManager, 242));
        }

        @JvmStatic
        public final boolean hasText(android.text.ClipboardManager clipboardManager, Cert cert) {
            return ((Boolean) BaseAuthEntry.Companion.checkAndCall(buildClipboardContext(cert, "clipboard_hasText", 101806), new ALambdaS837S0100000_6(clipboardManager, 244))).booleanValue();
        }

        @JvmStatic
        public final void addPrimaryClipChangedListener(ClipboardManager clipboardManager, ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildClipboardContext(cert, "clipboard_addListener", 101801), new ALambdaS545S0200000_20(clipboardManager, onPrimaryClipChangedListener, 8));
        }

        public final CertContext buildClipboardContext(Cert cert, String str, int i) {
            return new CertContext(cert, str, i, new String[]{"clipboard"}, Integer.valueOf(EntryCategory.BPEA_ENTRY.getType()), "Collect");
        }

        @JvmStatic
        public final void checkGetText(ClipboardManager clipboardManager, Cert cert, Function1<? super CheckResult, Unit> function1) {
            CertContext certContextBuildClipboardContext = buildClipboardContext(cert, "clipboard_getText", 101804);
            BaseAuthEntry.Companion companion = BaseAuthEntry.Companion;
            CheckResult checkResultCheck = companion.check(certContextBuildClipboardContext);
            companion.call(certContextBuildClipboardContext, checkResultCheck, new ALambdaS545S0200000_20(function1, checkResultCheck, 9));
        }

        @JvmStatic
        public final void checkSetText(ClipboardManager clipboardManager, Cert cert, Function1<? super CheckResult, Unit> function1) {
            CertContext certContextBuildClipboardContext = buildClipboardContext(cert, "clipboard_setText", 101808);
            BaseAuthEntry.Companion companion = BaseAuthEntry.Companion;
            CheckResult checkResultCheck = companion.check(certContextBuildClipboardContext);
            companion.call(certContextBuildClipboardContext, checkResultCheck, new ALambdaS545S0200000_20(function1, checkResultCheck, 10));
        }

        @JvmStatic
        public final void removePrimaryClipChangedListener(ClipboardManager clipboardManager, ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildClipboardContext(cert, "clipboard_removeListener", 101802), new ALambdaS545S0200000_20(clipboardManager, onPrimaryClipChangedListener, 11));
        }

        @JvmStatic
        public final void setPrimaryClip(ClipboardManager clipboardManager, ClipData clipData, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildClipboardContext(cert, "clipboard_setClip", 101807), new ALambdaS545S0200000_20(clipboardManager, clipData, 12));
        }

        @JvmStatic
        public final void setText(android.text.ClipboardManager clipboardManager, CharSequence charSequence, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildClipboardContext(cert, "clipboard_setText", 101808), new ALambdaS531S0200000_6(clipboardManager, charSequence, 53));
        }

        @JvmStatic
        public final void setText(ClipboardManager clipboardManager, CharSequence charSequence, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(buildClipboardContext(cert, "clipboard_setText", 101808), new ALambdaS531S0200000_6(clipboardManager, charSequence, 52));
        }
    }
}

package com.tencent.open;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes14.dex */
public abstract class c extends Dialog {
    public b a;
    public final WebChromeClient b;

    public abstract void a(String str);

    public void com_tencent_open_c__hide$___twin___() {
        super.hide();
    }

    public void com_tencent_open_c__onStart$___twin___() {
        INVOKESPECIAL_com_tencent_open_c_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_tencent_open_c__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_tencent_open_c_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_tencent_open_c_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_tencent_open_c_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_tencent_open_c_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_tencent_open_c_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(c cVar) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cVar, false);
        }
        cVar.com_tencent_open_c__hide$___twin___();
    }

    public static void com_tencent_open_c_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(c cVar) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cVar, true);
        }
        cVar.com_tencent_open_c__onStart$___twin___();
    }

    public static void com_tencent_open_c_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(c cVar) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(cVar, false);
        }
        cVar.com_tencent_open_c__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a = new b();
    }

    public c(Context context, int i) {
        super(context, i);
        this.b = new WebChromeClient() { // from class: X.0WFl
            @Override // android.webkit.WebChromeClient
            public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                if (consoleMessage == null) {
                    return false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("WebChromeClient onConsoleMessage");
                sb.append(consoleMessage.message());
                sb.append(" -- From  111 line ");
                sb.append(consoleMessage.lineNumber());
                sb.append(" of ");
                sb.append(consoleMessage.sourceId());
                C0IFT.LJFF("openSDK_LOG.JsDialog", StringBuilderCache.release(sb));
                this.LIZ.a(consoleMessage.message());
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final void onConsoleMessage(String str, int i2, String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("WebChromeClient onConsoleMessage");
                sb.append(str);
                sb.append(" -- From 222 line ");
                sb.append(i2);
                sb.append(" of ");
                sb.append(str2);
                C0IFT.LJFF("openSDK_LOG.JsDialog", StringBuilderCache.release(sb));
            }
        };
    }
}

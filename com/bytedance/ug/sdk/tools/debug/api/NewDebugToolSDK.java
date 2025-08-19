package com.bytedance.ug.sdk.tools.debug.api;

import X.C471070ISo;
import X.InterfaceC2397741Imv;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import com.bytedance.ug.sdk.tools.debug.api.model.IDebugPageEntity;
import com.bytedance.ug.sdk.tools.debug.api.model.IDebugPageShowStatusListener;
import com.bytedance.ug.sdk.tools.debug.api.model.IDebugToolAlignmentListener;

/* loaded from: classes50.dex */
public class NewDebugToolSDK {
    public static void showDebugPage() {
        InterfaceC2397741Imv interfaceC2397741ImvLIZ = C471070ISo.LIZ();
        if (interfaceC2397741ImvLIZ != null) {
            interfaceC2397741ImvLIZ.LIZIZ();
        }
    }

    public static void show() {
        InterfaceC2397741Imv interfaceC2397741ImvLIZ = C471070ISo.LIZ();
        if (interfaceC2397741ImvLIZ != null) {
            interfaceC2397741ImvLIZ.LJII();
        }
    }

    public static void addConfirmCloseDebugToolListener(DialogInterface.OnClickListener onClickListener) {
        InterfaceC2397741Imv interfaceC2397741ImvLIZ = C471070ISo.LIZ();
        if (interfaceC2397741ImvLIZ != null) {
            interfaceC2397741ImvLIZ.LIZLLL();
        }
    }

    public static void addDebugToolAlignmentListener(IDebugToolAlignmentListener iDebugToolAlignmentListener) {
        InterfaceC2397741Imv interfaceC2397741ImvLIZ = C471070ISo.LIZ();
        if (interfaceC2397741ImvLIZ != null) {
            interfaceC2397741ImvLIZ.LJFF();
        }
    }

    public static void addNativeBallClickListener(View.OnClickListener onClickListener) {
        InterfaceC2397741Imv interfaceC2397741ImvLIZ = C471070ISo.LIZ();
        if (interfaceC2397741ImvLIZ != null) {
            interfaceC2397741ImvLIZ.LJI();
        }
    }

    public static void addPage(IDebugPageEntity iDebugPageEntity) {
        InterfaceC2397741Imv interfaceC2397741ImvLIZ = C471070ISo.LIZ();
        if (interfaceC2397741ImvLIZ != null) {
            interfaceC2397741ImvLIZ.LJIIIIZZ();
        }
    }

    public static boolean isDebugActivity(Activity activity) {
        InterfaceC2397741Imv interfaceC2397741ImvLIZ = C471070ISo.LIZ();
        if (interfaceC2397741ImvLIZ != null) {
            return interfaceC2397741ImvLIZ.LJ();
        }
        return false;
    }

    public static void show(View view) {
        InterfaceC2397741Imv interfaceC2397741ImvLIZ = C471070ISo.LIZ();
        if (interfaceC2397741ImvLIZ != null) {
            interfaceC2397741ImvLIZ.show();
        }
    }

    public static void showNativeBall(boolean z) {
        InterfaceC2397741Imv interfaceC2397741ImvLIZ = C471070ISo.LIZ();
        if (interfaceC2397741ImvLIZ != null) {
            interfaceC2397741ImvLIZ.LIZ();
        }
    }

    public static void addDebugPageShowStatusListener(IDebugPageShowStatusListener iDebugPageShowStatusListener, String str) {
        InterfaceC2397741Imv interfaceC2397741ImvLIZ = C471070ISo.LIZ();
        if (interfaceC2397741ImvLIZ != null) {
            interfaceC2397741ImvLIZ.LIZJ();
        }
    }
}

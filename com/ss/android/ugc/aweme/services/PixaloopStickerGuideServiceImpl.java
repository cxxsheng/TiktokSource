package com.ss.android.ugc.aweme.services;

import X.C1234810i84;
import X.C701270RVy;
import X.InterfaceC699490RPc;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.pixaloop.PixaloopStickerGuideDialog;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class PixaloopStickerGuideServiceImpl implements InterfaceC699490RPc {
    @Override // X.InterfaceC699490RPc
    public Dialog showGuideDialog(Effect effect, DialogInterface.OnDismissListener onDismissListener, Handler handler, Activity activity) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!PixaloopStickerGuideDialog.Companion.isShow(effect)) {
            return null;
        }
        C1234810i84 c1234810i84 = new C1234810i84();
        List<String> urlPrefixList = C701270RVy.LIZ;
        Intrinsics.checkNotNullParameter(urlPrefixList, "urlPrefixList");
        c1234810i84.LIZLLL = urlPrefixList;
        try {
            JSONObject jSONObject = new JSONObject(effect.getExtra());
            c1234810i84.LIZJ = jSONObject.optString("pixaloop_text");
            c1234810i84.LIZ = jSONObject.optString("pixaloop_picture_cover");
            c1234810i84.LIZIZ = jSONObject.optString("pixaloop_video_cover");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.ar.upl9.gu.upl28", "paj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        PixaloopStickerGuideDialog pixaloopStickerGuideDialog = new PixaloopStickerGuideDialog(activity, effect, c1234810i84);
        pixaloopStickerGuideDialog.setMainHandler(handler);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(pixaloopStickerGuideDialog, onDismissListener);
        return pixaloopStickerGuideDialog;
    }
}

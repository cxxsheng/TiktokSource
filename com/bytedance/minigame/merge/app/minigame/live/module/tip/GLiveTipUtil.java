package com.bytedance.minigame.merge.app.minigame.live.module.tip;

import X.C0J9U;
import X.C0JJS;
import X.C1797280wlH;
import X.InterfaceC1797330wlM;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.minigame.merge.miniapp.popup.BdpPopupService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GLiveTipUtil {
    public static final GLiveTipUtil INSTANCE = new GLiveTipUtil();
    public static int dp11;
    public static int dp13;
    public static int dp20;
    public static Drawable mToastBg;

    public final void showTipDialog(final GameLiveServiceImpl service, final String content) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(content, "content");
        C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.tip.GLiveTipUtil.showTipDialog.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Application applicationContext = service.getAppContext().getApplicationContext();
                GLiveTipDialog gLiveTipDialogNewInst = GLiveTipDialog.Companion.newInst(applicationContext, content, null, applicationContext.getString(R.string.__res_0x7f1158d1));
                BdpPopupService bdpPopupService = (BdpPopupService) service.getAppContext().getService(BdpPopupService.class);
                FragmentActivity mActivity$minigame_ext_live_stream_release = service.getMActivity$minigame_ext_live_stream_release();
                InterfaceC1797330wlM.LLLZZ.getClass();
                bdpPopupService.submit(new C1797280wlH(gLiveTipDialogNewInst, mActivity$minigame_ext_live_stream_release, C0JJS.LJII));
            }
        }, true);
    }

    public final void showTipToast(final Context ctx, final String title) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(title, "title");
        C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.tip.GLiveTipUtil.showTipToast.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DuxToast.showText(ctx, title, 17, 0, 0, 0, 0);
            }
        }, true);
    }
}

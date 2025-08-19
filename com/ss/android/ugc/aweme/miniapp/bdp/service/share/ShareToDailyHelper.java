package com.ss.android.ugc.aweme.miniapp.bdp.service.share;

import X.C763260Tq5;
import X.InterfaceC2238241CcF;
import android.app.Activity;
import android.net.Uri;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import java.io.File;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS7S2300000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes38.dex */
public final class ShareToDailyHelper {
    public static final ShareToDailyHelper LIZ = new ShareToDailyHelper();

    public static void LIZ(Activity activity, String reactId, String str, GlobalMicroAppParams.MicroShareInfo shareInfo, final OnMicroShareEventListener onMicroShareEventListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(reactId, "reactId");
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        String imageUrl = shareInfo.getImageUrl();
        if (imageUrl != null && !StringsKt__StringsJVMKt.startsWith$default(imageUrl, "http", false, 2, null)) {
            try {
                imageUrl = Uri.fromFile(new File(shareInfo.getImageUrl())).toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.sha.sha55", "dosh", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("ShareToDailyHelper", e);
            }
        }
        BdpLogger.i("ShareToDailyHelper", "showDialog");
        IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
        C763260Tq5 c763260Tq5 = new C763260Tq5();
        c763260Tq5.LJII = new ALambdaS7S2300000_12(activity, reactId, str, shareInfo, onMicroShareEventListener, 1);
        c763260Tq5.LJIIJ = imageUrl;
        c763260Tq5.LJIIJJI = true;
        c763260Tq5.LJIIL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "enterFrom"));
        c763260Tq5.LJIJI = new InterfaceC2238241CcF() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.share.ShareToDailyHelper$doShare$1$2
            @Override // X.InterfaceC2238241CcF
            public final void onCancel() {
                OnMicroShareEventListener onMicroShareEventListener2 = onMicroShareEventListener;
                if (onMicroShareEventListener2 != null) {
                    onMicroShareEventListener2.onCancel("cancel");
                }
            }
        };
        iToolsExternalBusinessServiceLJJJJZI.LJIIIIZZ(activity, c763260Tq5, null);
    }
}

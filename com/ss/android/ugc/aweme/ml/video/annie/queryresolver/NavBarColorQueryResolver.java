package com.ss.android.ugc.aweme.ml.video.annie.queryresolver;

import X.C0WXV;
import X.C405080Fnj;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.novelapi.jsb.NovelMethodProxy;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.video.annie.AnnieBottomSheetDialog;
import com.ss.android.ugc.aweme.utils.NavigationBarUtil;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class NavBarColorQueryResolver implements C0WXV {
    public C405080Fnj LIZ;

    @Override // X.C0WXV
    public final boolean LIZJ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return true;
    }

    @Override // X.C0WXV
    public final void LIZ(AnnieBottomSheetDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        NovelMethodProxy novelMethodProxy = NovelMethodProxy.LIZ;
        Context context = dialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        novelMethodProxy.getClass();
        NavigationBarUtil.recoverNavigationBarAttr(NovelMethodProxy.LIZ(context), this.LIZ);
    }

    @Override // X.C0WXV
    public final void LIZIZ(Uri uri, AnnieBottomSheetDialog dialog) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        String queryParameter = uri.getQueryParameter("nav_bar_color");
        NovelMethodProxy novelMethodProxy = NovelMethodProxy.LIZ;
        Context context = dialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        novelMethodProxy.getClass();
        this.LIZ = NavigationBarUtil.getCurrentNavigationBarAttr(NovelMethodProxy.LIZ(context));
        Context context2 = dialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(context2, 512);
        if (queryParameter != null && !StringsKt__StringsKt.isBlank(queryParameter)) {
            try {
                NavigationBarUtil.setNavigationBarColor(NovelMethodProxy.LIZ(context2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(queryParameter), (Boolean) null);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.ann.queryresolver.NavBarColorQueryResolver", "res5", "java/lang/Exception", ProfileManager.VERSION);
                aLambdaS851S0100000_20.invoke();
                return;
            }
        }
        aLambdaS851S0100000_20.invoke();
    }
}

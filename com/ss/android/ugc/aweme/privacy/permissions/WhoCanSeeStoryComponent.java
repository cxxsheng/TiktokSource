package com.ss.android.ugc.aweme.privacy.permissions;

import X.AnonymousClass1165;
import X.C1354830lFe;
import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS112S0110000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class WhoCanSeeStoryComponent {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z) {
        String str;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(topActivity, "//privacy/setting");
        smartRouteBuildRoute.withParam("highlight_id", "not_friend_see_some_story");
        if (z) {
            str = "video_post_page";
        } else {
            str = "revisit";
        }
        smartRouteBuildRoute.withParam("previous_page", str);
        smartRouteBuildRoute.open();
    }

    public static void LIZIZ(boolean z, C1354830lFe whoCanSeeStoryView, Function0 dismissCall) {
        Intrinsics.checkNotNullParameter(whoCanSeeStoryView, "whoCanSeeStoryView");
        Intrinsics.checkNotNullParameter(dismissCall, "dismissCall");
        TextView textView = whoCanSeeStoryView.LIZ;
        if (textView != null) {
            BrandService brandService = BrandService.INSTANCE;
            String strLIZ = AnonymousClass1165.LIZ("story_settings");
            if (strLIZ == null) {
                strLIZ = ResUtilKt.getString(R.string.__res_0x7f1184c6);
            }
            textView.setText(brandService.getString(strLIZ));
        }
        View view = whoCanSeeStoryView.LIZIZ;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = whoCanSeeStoryView.LIZIZ;
        if (view2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view2, new ALambdaS112S0110000_48(z, (boolean) dismissCall, (Function0<Unit>) 11));
        }
    }
}

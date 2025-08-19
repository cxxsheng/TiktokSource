package com.ss.android.ugc.aweme.profile.tab.mention.privacy;

import X.C19295510Uc;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.ALambdaS614S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MentionTabHelper {
    public static boolean LIZ;

    public static void LIZ(Fragment fragment, Aweme aweme) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (C19295510Uc.LIZIZ(fragment) && aweme != null) {
            if (aweme.getMentionItemStatus() == 0) {
                str = "在主页中隐藏该作品，该作品依然@你，但不会展示在你的主页中";
            } else {
                str = "在主页中展示该作品，该作品@了你，将展示在你的主页中";
            }
            if (aweme.getMentionItemStatus() == 0) {
                str2 = "在主页中隐藏该作品";
            } else {
                str2 = "在主页中展示该作品";
            }
            DuxActionSheet.Companion companion = DuxActionSheet.Companion;
            DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
            duxActionSheetBuilder.LIZ = null;
            duxActionSheetBuilder.LIZIZ = str;
            duxActionSheetBuilder.addAction(str2, null, new ALambdaS614S0200000_38(fragment, aweme, 6));
            duxActionSheetBuilder.build().show(fragment.getChildFragmentManager(), (String) null);
        }
    }
}

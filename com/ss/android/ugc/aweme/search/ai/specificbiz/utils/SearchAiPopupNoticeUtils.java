package com.ss.android.ugc.aweme.search.ai.specificbiz.utils;

import X.C938603ev;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS127S1100000_1;
import kotlin.jvm.internal.ALambdaS37S1300000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SearchAiPopupNoticeUtils {
    public static final SearchAiPopupNoticeUtils LIZ = new SearchAiPopupNoticeUtils();

    public static void LIZ(FragmentActivity activity, String snackBarText, String str, Function0 function0, View view, Function1 others) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(snackBarText, "snackBarText");
        Intrinsics.checkNotNullParameter(others, "others");
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.18Op
        });
        builder.setAnchorView(view);
        builder.setLeftTextAttrs(new ALambdaS127S1100000_1(snackBarText, activity, 2));
        builder.setRightTextAttrs(new ALambdaS37S1300000_2(str, (String) activity, (FragmentActivity) function0, (Function0<Unit>) builder, (DuxPopupNotice.Builder) 3));
        builder.setRightIconAttrs(new ALambdaS886S0100000_2(builder, 336));
        builder.setAutoSwitchDayNight(true);
        builder.setOutsideTouchable(true);
        builder.setCloseLastNotice(true);
        builder.setGravity(48);
        builder.setYOffset(-((int) C938603ev.LIZ(50)));
        builder.setDuration(Long.MAX_VALUE);
        others.invoke(builder);
        builder.build().show();
    }
}

package com.ss.android.ugc.aweme.story.circleview;

import android.content.Context;
import android.graphics.Paint;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class StoryColorRingAdapter {
    public static final StoryColorRingAdapter LIZ = new StoryColorRingAdapter();

    public static void LIZ(StoryColorRingAdapter storyColorRingAdapter, Context context, Paint paint, boolean z) {
        storyColorRingAdapter.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            if (paint != null) {
                paint.setShader(null);
                paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.white));
                return;
            }
            return;
        }
        if (paint == null) {
            return;
        }
        paint.setShader(null);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.white));
    }
}

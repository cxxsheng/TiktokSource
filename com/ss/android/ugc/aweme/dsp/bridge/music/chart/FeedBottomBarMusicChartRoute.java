package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.router.route.IRouteAction;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes5.dex */
public final class FeedBottomBarMusicChartRoute implements IRouteAction {
    @Override // com.bytedance.router.route.IRouteAction
    public /* bridge */ /* synthetic */ Object open(Context context, String str, Bundle bundle) {
        m823open(context, str, bundle);
        return Unit.INSTANCE;
    }

    /* renamed from: open, reason: collision with other method in class */
    public void m823open(Context context, String str, Bundle bundle) {
        String string;
        String string2;
        String string3;
        String string4;
        int iIntValue;
        Integer intOrNull;
        if (context == null || bundle == null || (string = bundle.getString("item_id")) == null || (string2 = bundle.getString("version")) == null || (string3 = bundle.getString("music_id")) == null || (string4 = bundle.getString("chart_id")) == null) {
            return;
        }
        String string5 = bundle.getString("enter_from");
        if (string5 == null) {
            string5 = "hot_music_bar";
        }
        String string6 = bundle.getString("style");
        if (string6 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string6)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 1;
        }
        String string7 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
        MusicChartManager.LIZ.LJIILIIL(string7, string3, string, string4, false, true, string2, new MusicChartDetailConfig(string5, iIntValue), null, null);
    }
}

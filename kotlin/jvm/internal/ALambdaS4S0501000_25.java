package kotlin.jvm.internal;

import X.C464620I3t;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.bytedance.android.ug.expore.widget.action.PlayletGoldCoinWidget42Action;
import com.bytedance.android.ug.expore.widget.action.PlayletRankWidget42Action;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.playlet.model.PlayletDesktopSeries;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public class ALambdaS4S0501000_25 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S0501000_25 aLambdaS4S0501000_25, Object obj) {
        int i;
        ((RemoteViews) aLambdaS4S0501000_25.l3).setImageViewBitmap(PlayletGoldCoinWidget42Action.l.get(aLambdaS4S0501000_25.i5).intValue(), (Bitmap) obj);
        RemoteViews remoteViews = (RemoteViews) aLambdaS4S0501000_25.l3;
        int iIntValue = PlayletGoldCoinWidget42Action.f7303m.get(aLambdaS4S0501000_25.i5).intValue();
        if (Intrinsics.areEqual(((SeriesStructV2) aLambdaS4S0501000_25.l1).isExclusive, Boolean.TRUE)) {
            i = 0;
        } else {
            i = 8;
        }
        remoteViews.setViewVisibility(iIntValue, i);
        RemoteViews remoteViews2 = (RemoteViews) aLambdaS4S0501000_25.l3;
        int iIntValue2 = PlayletGoldCoinWidget42Action.n.get(aLambdaS4S0501000_25.i5).intValue();
        String str = ((SeriesStructV2) aLambdaS4S0501000_25.l1).seriesName;
        if (str == null) {
            str = "";
        }
        remoteViews2.setTextViewText(iIntValue2, str);
        RemoteViews remoteViews3 = (RemoteViews) aLambdaS4S0501000_25.l3;
        int iIntValue3 = PlayletGoldCoinWidget42Action.k.get(aLambdaS4S0501000_25.i5).intValue();
        PlayletGoldCoinWidget42Action playletGoldCoinWidget42Action = PlayletGoldCoinWidget42Action.f;
        remoteViews3.setOnClickPendingIntent(iIntValue3, playletGoldCoinWidget42Action.LJIILLIIL(-1, (Context) aLambdaS4S0501000_25.l0, AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_GOLD_COIN_42, playletGoldCoinWidget42Action.LJJIJLIJ(((PlayletDesktopSeries) aLambdaS4S0501000_25.l2).getItemId(), false, null, "recommend"), "", "widget", PlayletGoldCoinWidget42Action.o.invoke(), null));
        PlayletGoldCoinWidget42Action.h = true;
        C464620I3t.LJFF((int[]) aLambdaS4S0501000_25.l4, (RemoteViews) aLambdaS4S0501000_25.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S0501000_25 aLambdaS4S0501000_25, Object obj) {
        int i;
        ((RemoteViews) aLambdaS4S0501000_25.l3).setImageViewBitmap(PlayletRankWidget42Action.f7304m.get(aLambdaS4S0501000_25.i5).intValue(), (Bitmap) obj);
        RemoteViews remoteViews = (RemoteViews) aLambdaS4S0501000_25.l3;
        int iIntValue = PlayletRankWidget42Action.n.get(aLambdaS4S0501000_25.i5).intValue();
        if (Intrinsics.areEqual(((SeriesStructV2) aLambdaS4S0501000_25.l1).isExclusive, Boolean.TRUE)) {
            i = 0;
        } else {
            i = 8;
        }
        remoteViews.setViewVisibility(iIntValue, i);
        RemoteViews remoteViews2 = (RemoteViews) aLambdaS4S0501000_25.l3;
        int iIntValue2 = PlayletRankWidget42Action.o.get(aLambdaS4S0501000_25.i5).intValue();
        String str = ((SeriesStructV2) aLambdaS4S0501000_25.l1).seriesName;
        if (str == null) {
            str = "";
        }
        remoteViews2.setTextViewText(iIntValue2, str);
        RemoteViews remoteViews3 = (RemoteViews) aLambdaS4S0501000_25.l3;
        int iIntValue3 = PlayletRankWidget42Action.l.get(aLambdaS4S0501000_25.i5).intValue();
        PlayletRankWidget42Action playletRankWidget42Action = PlayletRankWidget42Action.f;
        remoteViews3.setOnClickPendingIntent(iIntValue3, playletRankWidget42Action.LJIILLIIL(-1, (Context) aLambdaS4S0501000_25.l0, AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_RANK_42, playletRankWidget42Action.LJJIL("recommend", ((PlayletDesktopSeries) aLambdaS4S0501000_25.l2).getItemId(), false), "", "widget", PlayletRankWidget42Action.p.invoke(), null));
        PlayletRankWidget42Action.j = true;
        C464620I3t.LJFF((int[]) aLambdaS4S0501000_25.l4, (RemoteViews) aLambdaS4S0501000_25.l3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S0501000_25(RemoteViews remoteViews, int i, SeriesStructV2 seriesStructV2, Context context, PlayletDesktopSeries playletDesktopSeries, int[] iArr, int i2) {
        super(1);
        this.$t = i2;
        this.l3 = remoteViews;
        this.i5 = i;
        this.l1 = seriesStructV2;
        this.l0 = context;
        this.l2 = playletDesktopSeries;
        this.l4 = iArr;
    }
}

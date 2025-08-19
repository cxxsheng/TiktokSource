package kotlin.jvm.internal;

import X.C1103580eiP;
import X.C1103980ej3;
import X.C464620I3t;
import X.InterfaceC1103990ej4;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.bytedance.android.ug.expore.widget.action.PlayletWidget22Action;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.playlet.model.PlayletDesktopSeries;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerComponent;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskExecutor;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskHandler;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskHelper;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public class ALambdaS35S0500000_25 extends Lambda implements Function1 {
    public final int $t;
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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S0500000_25 aLambdaS35S0500000_25, Object obj) {
        VideoTaskHandler videoTaskHandler;
        HashMap<String, WeakReference<CountDownTimerComponent>> mViewMap;
        ITask it = (ITask) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTask success task:");
        sb.append(((ActionTaskModel) aLambdaS35S0500000_25.l0).getGlobalTaskId());
        ALog.i("VideoTaskExecutor", StringBuilderCache.release(sb));
        ((VideoTaskExecutor) aLambdaS35S0500000_25.l4).LIZIZ = (ActionTaskModel) aLambdaS35S0500000_25.l0;
        InterfaceC1103990ej4 interfaceC1103990ej4LIZ = C1103980ej3.LIZ("watch_video");
        if ((interfaceC1103990ej4LIZ instanceof VideoTaskHandler) && (videoTaskHandler = (VideoTaskHandler) interfaceC1103990ej4LIZ) != null && (mViewMap = videoTaskHandler.getMViewMap()) != null) {
            mViewMap.put(it.getTaskKey(), new WeakReference<>(((VideoTaskHelper) aLambdaS35S0500000_25.l2).LIZ()));
        }
        HashMap<String, Function1<ITask, Unit>> map = VideoTaskExecutor.LIZLLL;
        if (map.containsKey(((C1103580eiP) aLambdaS35S0500000_25.l3).getTaskKey())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startTask callback:");
            sb2.append(((ActionTaskModel) aLambdaS35S0500000_25.l0).getGlobalTaskId());
            ALog.i("VideoTaskExecutor", StringBuilderCache.release(sb2));
            Function1<ITask, Unit> function1 = map.get(((C1103580eiP) aLambdaS35S0500000_25.l3).getTaskKey());
            if (function1 != null) {
                function1.invoke(it);
            }
            map.remove(((C1103580eiP) aLambdaS35S0500000_25.l3).getTaskKey());
        }
        ((VideoTaskExecutor) aLambdaS35S0500000_25.l4).LIZ((ActionTaskModel) aLambdaS35S0500000_25.l0, it);
        ((Function1) aLambdaS35S0500000_25.l1).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S0500000_25 aLambdaS35S0500000_25, Object obj) {
        long j;
        String strRelease;
        String strRelease2;
        ((RemoteViews) aLambdaS35S0500000_25.l3).setImageViewBitmap(R.id.b3, (Bitmap) obj);
        RemoteViews remoteViews = (RemoteViews) aLambdaS35S0500000_25.l3;
        String str = ((SeriesStructV2) aLambdaS35S0500000_25.l1).seriesName;
        String strRelease3 = "";
        if (str == null) {
            str = "";
        }
        remoteViews.setTextViewText(R.id.tv_title, str);
        SeriesStatsStruct seriesStatsStruct = ((SeriesStructV2) aLambdaS35S0500000_25.l1).stats;
        if (seriesStatsStruct != null) {
            j = seriesStatsStruct.updatedToEpisode;
        } else {
            j = 0;
        }
        if (j <= 0) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("更新至");
            sb.append(j);
            sb.append((char) 38598);
            strRelease = StringBuilderCache.release(sb);
        }
        Long l = ((SeriesStructV2) aLambdaS35S0500000_25.l1).watchedEpisode;
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("已看");
                sb2.append(jLongValue);
                sb2.append((char) 38598);
                strRelease3 = StringBuilderCache.release(sb2);
            }
        }
        RemoteViews remoteViews2 = (RemoteViews) aLambdaS35S0500000_25.l3;
        int i = 0;
        if (strRelease.length() > 0 && strRelease3.length() > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease3);
            sb3.append(" | ");
            sb3.append(strRelease);
            strRelease2 = StringBuilderCache.release(sb3);
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease3);
            sb4.append(strRelease);
            strRelease2 = StringBuilderCache.release(sb4);
        }
        remoteViews2.setTextViewText(R.id._1_6_res_0x7f0ab796, strRelease2);
        RemoteViews remoteViews3 = (RemoteViews) aLambdaS35S0500000_25.l3;
        if (!Intrinsics.areEqual(((SeriesStructV2) aLambdaS35S0500000_25.l1).isExclusive, Boolean.TRUE)) {
            i = 8;
        }
        remoteViews3.setViewVisibility(R.id.yui, i);
        RemoteViews remoteViews4 = (RemoteViews) aLambdaS35S0500000_25.l3;
        PlayletWidget22Action playletWidget22Action = PlayletWidget22Action.f;
        remoteViews4.setOnClickPendingIntent(R.id.root_view, playletWidget22Action.LJIILLIIL(-1, (Context) aLambdaS35S0500000_25.l0, AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_22, PlayletWidget22Action.LJJIJLIJ(playletWidget22Action, ((PlayletDesktopSeries) aLambdaS35S0500000_25.l2).getItemId()), "", "widget", PlayletWidget22Action.i.invoke(), null));
        C464620I3t.LJFF((int[]) aLambdaS35S0500000_25.l4, (RemoteViews) aLambdaS35S0500000_25.l3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0500000_25(RemoteViews remoteViews, SeriesStructV2 seriesStructV2, Context context, PlayletDesktopSeries playletDesktopSeries, int[] iArr, int i) {
        super(1);
        this.$t = i;
        this.l3 = remoteViews;
        this.l1 = seriesStructV2;
        this.l0 = context;
        this.l2 = playletDesktopSeries;
        this.l4 = iArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS35S0500000_25(ActionTaskModel actionTaskModel, ActionTaskModel actionTaskModel2, VideoTaskExecutor videoTaskExecutor, VideoTaskHelper videoTaskHelper, C1103580eiP c1103580eiP, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = actionTaskModel;
        this.l4 = actionTaskModel2;
        this.l2 = videoTaskExecutor;
        this.l3 = videoTaskHelper;
        this.l1 = c1103580eiP;
    }
}

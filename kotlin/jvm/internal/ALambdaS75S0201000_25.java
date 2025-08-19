package kotlin.jvm.internal;

import X.C0AAA;
import X.C0OBS;
import X.C1113040exf;
import X.C1113050exg;
import X.C1113060exh;
import X.C1113070exi;
import X.C1113150exq;
import X.C1113160exr;
import X.C1113170exs;
import X.C1113180ext;
import X.C1113190exu;
import X.C1113220exx;
import X.C1113280ey3;
import X.C1117980f5d;
import X.C1117990f5e;
import X.C1118000f5f;
import X.C1118010f5g;
import X.C112J;
import X.C1139710feg;
import X.C1141860fi9;
import X.C1141870fiA;
import X.C441100HBh;
import X.C963110b3q;
import X.C968350bCI;
import X.C969700bET;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.graphics.Color;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster.api.IncentiveFeedPopupManager;
import com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialogTask;
import com.ss.android.ugc.aweme.marketing.impl.xiaomiwidget.action.MallXiaoMiWidgetAction;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes19.dex */
public class ALambdaS75S0201000_25 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS75S0201000_25 aLambdaS75S0201000_25, Object obj) throws JSONException {
        Integer numLJ;
        String strLIZJ;
        String strLIZJ2;
        String strLIZJ3;
        C1118010f5g c1118010f5g;
        C1118010f5g c1118010f5g2;
        C1118010f5g c1118010f5g3;
        C1118010f5g c1118010f5g4;
        C968350bCI c968350bCI;
        C1118000f5f c1118000f5f = (C1118000f5f) obj;
        if (c1118000f5f == null) {
            WidgetProcessUtil.INSTANCE.getClass();
            WidgetProcessUtil.LJIIIIZZ("FeedWidgetAction", "getRemoteViews: response is null");
            AppWidgetKey appWidgetKey = C1117980f5d.LIZ;
            C1117980f5d.LJII((RemoteViews) aLambdaS75S0201000_25.l1);
        } else {
            WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getRemoteViews: ");
            sb.append(c1118000f5f);
            String strRelease = StringBuilderCache.release(sb);
            widgetProcessUtil.getClass();
            WidgetProcessUtil.LJIIIIZZ("FeedWidgetAction", strRelease);
            AppWidgetKey appWidgetKey2 = C1117980f5d.LIZ;
            if (C1117980f5d.LJIIIZ((Context) aLambdaS75S0201000_25.l0, (RemoteViews) aLambdaS75S0201000_25.l1, c1118000f5f, aLambdaS75S0201000_25.i2) != null) {
                C441100HBh c441100HBhLIZ = WidgetProcessSPHelper.LIZJ().LIZ();
                c441100HBhLIZ.LIZIZ.put(WidgetProcessSPHelper.State.FEED_WIDGET_FIRST_UPDATE.getValue(), ProfileManager.VERSION);
                c441100HBhLIZ.LIZ();
                WidgetProcessUtil.LJIIIIZZ("FeedWidgetAction", "getRemoteViews success");
                String strLJI = c1118000f5f.LJI();
                List<C968350bCI> listLIZ = c1118000f5f.LIZ();
                String strLIZJ4 = null;
                if (listLIZ != null && (c968350bCI = listLIZ.get(0)) != null) {
                    numLJ = c968350bCI.LJ();
                } else {
                    numLJ = null;
                }
                String strLIZ = C1117990f5e.LIZ(numLJ);
                List<C1118010f5g> listLJFF = c1118000f5f.LJFF();
                if (listLJFF != null && (c1118010f5g4 = listLJFF.get(0)) != null) {
                    strLIZJ = c1118010f5g4.LIZJ();
                } else {
                    strLIZJ = null;
                }
                List<C1118010f5g> listLJFF2 = c1118000f5f.LJFF();
                if (listLJFF2 != null && (c1118010f5g3 = listLJFF2.get(1)) != null) {
                    strLIZJ2 = c1118010f5g3.LIZJ();
                } else {
                    strLIZJ2 = null;
                }
                List<C1118010f5g> listLJFF3 = c1118000f5f.LJFF();
                if (listLJFF3 != null && (c1118010f5g2 = listLJFF3.get(2)) != null) {
                    strLIZJ3 = c1118010f5g2.LIZJ();
                } else {
                    strLIZJ3 = null;
                }
                List<C1118010f5g> listLJFF4 = c1118000f5f.LJFF();
                if (listLJFF4 != null && (c1118010f5g = listLJFF4.get(3)) != null) {
                    strLIZJ4 = c1118010f5g.LIZJ();
                }
                C1117990f5e.LIZJ(strLJI, strLIZ, strLIZJ, strLIZJ2, strLIZJ3, strLIZJ4, c1118000f5f.LIZJ());
            } else {
                C1117980f5d.LJII((RemoteViews) aLambdaS75S0201000_25.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS75S0201000_25 aLambdaS75S0201000_25, Object obj) throws JSONException {
        Integer numLJ;
        String strLIZJ;
        String strLIZJ2;
        String strLIZJ3;
        C1118010f5g c1118010f5g;
        C1118010f5g c1118010f5g2;
        C1118010f5g c1118010f5g3;
        C1118010f5g c1118010f5g4;
        C968350bCI c968350bCI;
        C1118000f5f c1118000f5f = (C1118000f5f) obj;
        WidgetProcessUtil widgetProcessUtil = WidgetProcessUtil.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response : ");
        sb.append(c1118000f5f);
        String strRelease = StringBuilderCache.release(sb);
        widgetProcessUtil.getClass();
        WidgetProcessUtil.LJIIIIZZ("FeedWidgetAction", strRelease);
        if (c1118000f5f == null) {
            AppWidgetKey appWidgetKey = C1117980f5d.LIZ;
            C1117980f5d.LJII((RemoteViews) aLambdaS75S0201000_25.l1);
        } else {
            AppWidgetKey appWidgetKey2 = C1117980f5d.LIZ;
            if (C1117980f5d.LJIIIZ((Context) aLambdaS75S0201000_25.l0, (RemoteViews) aLambdaS75S0201000_25.l1, c1118000f5f, aLambdaS75S0201000_25.i2) != null) {
                C441100HBh c441100HBhLIZ = WidgetProcessSPHelper.LIZJ().LIZ();
                c441100HBhLIZ.LIZIZ.put(WidgetProcessSPHelper.State.FEED_WIDGET_FIRST_UPDATE.getValue(), ProfileManager.VERSION);
                c441100HBhLIZ.LIZ();
                String strLJI = c1118000f5f.LJI();
                List<C968350bCI> listLIZ = c1118000f5f.LIZ();
                String strLIZJ4 = null;
                if (listLIZ != null && (c968350bCI = listLIZ.get(0)) != null) {
                    numLJ = c968350bCI.LJ();
                } else {
                    numLJ = null;
                }
                String strLIZ = C1117990f5e.LIZ(numLJ);
                List<C1118010f5g> listLJFF = c1118000f5f.LJFF();
                if (listLJFF != null && (c1118010f5g4 = listLJFF.get(0)) != null) {
                    strLIZJ = c1118010f5g4.LIZJ();
                } else {
                    strLIZJ = null;
                }
                List<C1118010f5g> listLJFF2 = c1118000f5f.LJFF();
                if (listLJFF2 != null && (c1118010f5g3 = listLJFF2.get(1)) != null) {
                    strLIZJ2 = c1118010f5g3.LIZJ();
                } else {
                    strLIZJ2 = null;
                }
                List<C1118010f5g> listLJFF3 = c1118000f5f.LJFF();
                if (listLJFF3 != null && (c1118010f5g2 = listLJFF3.get(2)) != null) {
                    strLIZJ3 = c1118010f5g2.LIZJ();
                } else {
                    strLIZJ3 = null;
                }
                List<C1118010f5g> listLJFF4 = c1118000f5f.LJFF();
                if (listLJFF4 != null && (c1118010f5g = listLJFF4.get(3)) != null) {
                    strLIZJ4 = c1118010f5g.LIZJ();
                }
                C1117990f5e.LIZJ(strLJI, strLIZ, strLIZJ, strLIZJ2, strLIZJ3, strLIZJ4, c1118000f5f.LIZJ());
            } else {
                C1117980f5d.LJII((RemoteViews) aLambdaS75S0201000_25.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS75S0201000_25 aLambdaS75S0201000_25, Object obj) {
        C1141860fi9.LJII("did_ready", "feed", -99, -99, Boolean.FALSE, ((BigRedPacketDialogTask) aLambdaS75S0201000_25.l1).d, aLambdaS75S0201000_25.i2, (int) (System.currentTimeMillis() - ((BigRedPacketDialogTask) aLambdaS75S0201000_25.l1).c), 0, 0, "");
        ((BigRedPacketDialogTask) aLambdaS75S0201000_25.l1).LJFF();
        ((BigRedPacketDialogTask) aLambdaS75S0201000_25.l1).LJI();
        ((BigRedPacketDialogTask) aLambdaS75S0201000_25.l1).a = null;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        BigRedPacketDialogTask bigRedPacketDialogTask = (BigRedPacketDialogTask) aLambdaS75S0201000_25.l1;
        C963110b3q c963110b3q = IncentiveFeedPopupManager.LIZ;
        Observable observableObserveOn = IncentiveFeedPopupManager.LIZJ(null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final ALambdaS13S0101100_25 aLambdaS13S0101100_25 = new ALambdaS13S0101100_25(jCurrentTimeMillis, (BigRedPacketDialogTask) aLambdaS75S0201000_25.l1, aLambdaS75S0201000_25.i2, 1);
        Observable observableFilter = observableObserveOn.filter(new Predicate(aLambdaS13S0101100_25) { // from class: X.0fic
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS13S0101100_25, "function");
                this.a = aLambdaS13S0101100_25;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj2) {
                return ((Boolean) this.a.invoke(obj2)).booleanValue();
            }
        });
        final BigRedPacketDialogTask bigRedPacketDialogTask2 = (BigRedPacketDialogTask) aLambdaS75S0201000_25.l1;
        final int i = aLambdaS75S0201000_25.i2;
        final C112J c112j = (C112J) aLambdaS75S0201000_25.l0;
        bigRedPacketDialogTask.f = observableFilter.subscribe(new AConsumerS112S0100000_25((Function1) new Function1<C1139710feg<C1141870fiA>, Unit>() { // from class: com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialogTask$runAsyncTask$2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Code restructure failed: missing block: B:45:0x0143, code lost:
            
                if (r5 == false) goto L46;
             */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C1139710feg<X.C1141870fiA> r43) {
                /*
                    Method dump skipped, instructions count: 639
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialogTask$runAsyncTask$2$2.invoke(java.lang.Object):java.lang.Object");
            }
        }, 64), new AConsumerS112S0100000_25((Function1) new ALambdaS13S0101100_25(jCurrentTimeMillis, (BigRedPacketDialogTask) aLambdaS75S0201000_25.l1, aLambdaS75S0201000_25.i2, 2), 64));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS75S0201000_25 aLambdaS75S0201000_25, Object obj) {
        Long lLIZ;
        List<C1113050exg> listLIZJ;
        String strLJFF;
        String strLIZIZ;
        String strLIZ;
        String strLJFF2;
        String strLIZIZ2;
        String strLIZ2;
        String strLJFF3;
        String strLIZIZ3;
        String strLIZ3;
        Integer numLIZJ;
        T tLJJIJL;
        C1113150exq c1113150exqLIZLLL;
        List<C0AAA> listLIZLLL;
        int iRgb;
        String string;
        String strLIZIZ4;
        Long lLIZ2;
        Long lLIZ3;
        float f;
        String string2;
        String strLIZIZ5;
        String string3;
        String strLIZIZ6;
        Long lLIZ4;
        Long lLIZ5;
        Long lLIZ6;
        Long lLIZ7;
        String strLIZ4;
        String strLIZLLL;
        List listSplit$default;
        String str;
        String strLIZ5;
        C1113180ext c1113180extLIZ;
        String strLJ;
        C1113180ext c1113180extLIZ2;
        String strLIZIZ7;
        C1113180ext c1113180extLIZ3;
        C1113180ext c1113180extLIZ4;
        C1113180ext c1113180extLIZ5;
        String strLIZJ;
        C1113180ext c1113180extLIZ6;
        String strLJFF4;
        String strLJ2;
        String strLIZIZ8;
        String strLIZ6;
        C1113170exs c1113170exsLIZIZ;
        C0OBS c0obsLIZIZ;
        String strLIZLLL2;
        C1113170exs c1113170exsLIZIZ2;
        C0OBS c0obsLIZIZ2;
        C1113170exs c1113170exsLIZIZ3;
        C0OBS c0obsLIZIZ3;
        C0OBS c0obsLIZIZ4;
        String strLIZ7;
        int i;
        String strLJ3;
        String strLIZIZ9;
        String strLIZ8;
        C1113170exs c1113170exsLIZIZ4;
        C1113190exu c1113190exuLIZJ;
        String strLIZJ2;
        C1113170exs c1113170exsLIZIZ5;
        C1113190exu c1113190exuLIZJ2;
        C1113170exs c1113170exsLIZIZ6;
        C1113190exu c1113190exuLIZJ3;
        C1113190exu c1113190exuLIZJ4;
        String strLJI;
        C1113060exh c1113060exh;
        C1113060exh c1113060exh2;
        C1113060exh c1113060exh3;
        C1113060exh c1113060exh4;
        C1113060exh c1113060exh5;
        C1113060exh c1113060exh6;
        C1113060exh c1113060exh7;
        C1113060exh c1113060exh8;
        C1113060exh c1113060exh9;
        String strLIZ9;
        C969700bET c969700bET = (C969700bET) obj;
        if (c969700bET != null && (lLIZ = c969700bET.LIZ()) != null && lLIZ.longValue() == 0 && (listLIZJ = c969700bET.LIZJ()) != null && !listLIZJ.isEmpty()) {
            C1113220exx c1113220exxLIZ = C1113040exf.LIZ(c969700bET);
            Lazy lazy = WidgetProcessSPHelper.LIZ;
            WidgetProcessSPHelper.State state = WidgetProcessSPHelper.State.MALL_MIUI_WIDGET_LAST_SESSION;
            String str2 = c1113220exxLIZ.LIZ;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            WidgetProcessSPHelper.LJFF(state, str2);
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS75S0201000_25.l1;
            MallXiaoMiWidgetAction mallXiaoMiWidgetAction = MallXiaoMiWidgetAction.f;
            Context context = (Context) aLambdaS75S0201000_25.l0;
            int i2 = aLambdaS75S0201000_25.i2;
            RemoteViews remoteViews = (RemoteViews) objectRef.element;
            mallXiaoMiWidgetAction.getClass();
            WidgetProcessUtil.INSTANCE.getClass();
            WidgetProcessUtil.LJIIIIZZ("MALL_XIAOMI_LOG", "setViewFromServerData");
            remoteViews.setViewVisibility(R.id.jn, 8);
            MallXiaoMiWidgetAction.LJJIL(remoteViews);
            ArrayList arrayList = new ArrayList();
            C1113160exr c1113160exr = c1113220exxLIZ.LIZLLL;
            if (c1113160exr != null && (strLIZ9 = c1113160exr.LIZ()) != null) {
                arrayList.add(strLIZ9);
            }
            List<C1113060exh> list = c1113220exxLIZ.LIZIZ;
            if (list != null) {
                int i3 = 0;
                for (Object obj2 : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String strLIZ10 = ((C1113060exh) obj2).LIZ();
                    if (strLIZ10 != null) {
                        arrayList.add(strLIZ10);
                    }
                    i3 = i4;
                }
            }
            List<C1113060exh> list2 = c1113220exxLIZ.LIZIZ;
            if (list2 == null || (c1113060exh9 = (C1113060exh) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) == null || (strLJFF = c1113060exh9.LJFF()) == null) {
                strLJFF = "订单";
            }
            remoteViews.setTextViewText(R.id.ef, strLJFF);
            AppWidgetKey appWidgetKey = AppWidgetKey.MALL_MIUI_WIDGET;
            List<C1113060exh> list3 = c1113220exxLIZ.LIZIZ;
            if (list3 == null || (c1113060exh8 = (C1113060exh) CollectionsKt___CollectionsKt.getOrNull(list3, 0)) == null || (strLIZIZ = c1113060exh8.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            List<C1113060exh> list4 = c1113220exxLIZ.LIZIZ;
            if (list4 == null || (c1113060exh7 = (C1113060exh) CollectionsKt___CollectionsKt.getOrNull(list4, 0)) == null || (strLIZ = c1113060exh7.LIZ()) == null) {
                strLIZ = "";
            }
            Function0<String> function0 = MallXiaoMiWidgetAction.g;
            remoteViews.setOnClickPendingIntent(R.id.do_res_0x7f0a00bd, mallXiaoMiWidgetAction.LJIILLIIL(i2, context, appWidgetKey, strLIZIZ, strLIZ, "widget", function0.invoke(), null));
            List<C1113060exh> list5 = c1113220exxLIZ.LIZIZ;
            if (list5 == null || (c1113060exh6 = (C1113060exh) CollectionsKt___CollectionsKt.getOrNull(list5, 1)) == null || (strLJFF2 = c1113060exh6.LJFF()) == null) {
                strLJFF2 = "直播";
            }
            remoteViews.setTextViewText(R.id.cs, strLJFF2);
            List<C1113060exh> list6 = c1113220exxLIZ.LIZIZ;
            if (list6 == null || (c1113060exh5 = (C1113060exh) CollectionsKt___CollectionsKt.getOrNull(list6, 1)) == null || (strLIZIZ2 = c1113060exh5.LIZIZ()) == null) {
                strLIZIZ2 = "";
            }
            List<C1113060exh> list7 = c1113220exxLIZ.LIZIZ;
            if (list7 == null || (c1113060exh4 = (C1113060exh) CollectionsKt___CollectionsKt.getOrNull(list7, 1)) == null || (strLIZ2 = c1113060exh4.LIZ()) == null) {
                strLIZ2 = "";
            }
            remoteViews.setOnClickPendingIntent(R.id.dn, mallXiaoMiWidgetAction.LJIILLIIL(i2, context, appWidgetKey, strLIZIZ2, strLIZ2, "widget", function0.invoke(), null));
            List<C1113060exh> list8 = c1113220exxLIZ.LIZIZ;
            if (list8 == null || (c1113060exh3 = (C1113060exh) CollectionsKt___CollectionsKt.getOrNull(list8, 2)) == null || (strLJFF3 = c1113060exh3.LJFF()) == null) {
                strLJFF3 = "商城";
            }
            remoteViews.setTextViewText(R.id.ht, strLJFF3);
            List<C1113060exh> list9 = c1113220exxLIZ.LIZIZ;
            if (list9 == null || (c1113060exh2 = (C1113060exh) CollectionsKt___CollectionsKt.getOrNull(list9, 2)) == null || (strLIZIZ3 = c1113060exh2.LIZIZ()) == null) {
                strLIZIZ3 = "";
            }
            List<C1113060exh> list10 = c1113220exxLIZ.LIZIZ;
            if (list10 == null || (c1113060exh = (C1113060exh) CollectionsKt___CollectionsKt.getOrNull(list10, 2)) == null || (strLIZ3 = c1113060exh.LIZ()) == null) {
                strLIZ3 = "";
            }
            remoteViews.setOnClickPendingIntent(R.id.dp, mallXiaoMiWidgetAction.LJIILLIIL(i2, context, appWidgetKey, strLIZIZ3, strLIZ3, "widget", function0.invoke(), null));
            C1113160exr c1113160exr2 = c1113220exxLIZ.LIZLLL;
            String str4 = null;
            if (c1113160exr2 != null) {
                numLIZJ = c1113160exr2.LIZJ();
            } else {
                numLIZJ = null;
            }
            String str5 = "snssdk1128://mall/xtab";
            if (numLIZJ != null) {
                if (numLIZJ.intValue() == 1) {
                    remoteViews.setViewVisibility(R.id.ek, 0);
                    remoteViews.setViewVisibility(R.id.cw, 8);
                    remoteViews.setViewVisibility(R.id.ah, 8);
                    remoteViews.setViewVisibility(R.id.er, 8);
                    remoteViews.setViewVisibility(R.id.jn, 8);
                    remoteViews.setViewVisibility(R.id.cu, 8);
                    remoteViews.setImageViewResource(R.id.fk, R.drawable.__res_0x7f084b13);
                    C1113170exs c1113170exsLIZIZ7 = c1113220exxLIZ.LIZLLL.LIZIZ();
                    if (c1113170exsLIZIZ7 != null && (c1113190exuLIZJ4 = c1113170exsLIZIZ7.LIZJ()) != null && (strLJI = c1113190exuLIZJ4.LJI()) != null) {
                        i = R.id.content_container;
                        C1113280ey3.LIZ(i2, R.id.eh, 46, 46, 8, 0, context, remoteViews, strLJI);
                    } else {
                        i = R.id.content_container;
                    }
                    C1113160exr c1113160exr3 = c1113220exxLIZ.LIZLLL;
                    if (c1113160exr3 == null || (c1113170exsLIZIZ6 = c1113160exr3.LIZIZ()) == null || (c1113190exuLIZJ3 = c1113170exsLIZIZ6.LIZJ()) == null || (strLJ3 = c1113190exuLIZJ3.LJ()) == null) {
                        strLJ3 = "";
                    }
                    remoteViews.setTextViewText(R.id.em, strLJ3);
                    C1113160exr c1113160exr4 = c1113220exxLIZ.LIZLLL;
                    if (c1113160exr4 == null || (c1113170exsLIZIZ5 = c1113160exr4.LIZIZ()) == null || (c1113190exuLIZJ2 = c1113170exsLIZIZ5.LIZJ()) == null || (strLIZIZ9 = c1113190exuLIZJ2.LIZIZ()) == null) {
                        strLIZIZ9 = "";
                    }
                    remoteViews.setTextViewText(R.id.d7, strLIZIZ9);
                    C1113070exi.LIZ.getClass();
                    remoteViews.setTextViewText(R.id.d8, C1113070exi.LIZIZ(c1113220exxLIZ));
                    C1113160exr c1113160exr5 = c1113220exxLIZ.LIZLLL;
                    if (c1113160exr5 != null && (c1113170exsLIZIZ4 = c1113160exr5.LIZIZ()) != null && (c1113190exuLIZJ = c1113170exsLIZIZ4.LIZJ()) != null && (strLIZJ2 = c1113190exuLIZJ.LIZJ()) != null) {
                        str5 = strLIZJ2;
                    }
                    C1113160exr c1113160exr6 = c1113220exxLIZ.LIZLLL;
                    if (c1113160exr6 != null && (strLIZ8 = c1113160exr6.LIZ()) != null) {
                        str3 = strLIZ8;
                    }
                    remoteViews.setOnClickPendingIntent(i, mallXiaoMiWidgetAction.LJIILLIIL(i2, context, appWidgetKey, str5, str3, "widget", function0.invoke(), null));
                } else if (numLIZJ != null) {
                    if (numLIZJ.intValue() == 2) {
                        remoteViews.setViewVisibility(R.id.ek, 8);
                        remoteViews.setViewVisibility(R.id.cw, 0);
                        remoteViews.setViewVisibility(R.id.ah, 8);
                        remoteViews.setViewVisibility(R.id.er, 8);
                        remoteViews.setViewVisibility(R.id.jn, 8);
                        remoteViews.setViewVisibility(R.id.cu, 0);
                        remoteViews.setImageViewResource(R.id.fk, R.drawable.__res_0x7f0800de);
                        C1113170exs c1113170exsLIZIZ8 = c1113220exxLIZ.LIZLLL.LIZIZ();
                        if (c1113170exsLIZIZ8 != null && (c0obsLIZIZ4 = c1113170exsLIZIZ8.LIZIZ()) != null && (strLIZ7 = c0obsLIZIZ4.LIZ()) != null) {
                            C1113280ey3.LIZ(i2, R.id.fk, 145, 145, 12, R.drawable.__res_0x7f0800de, context, remoteViews, strLIZ7);
                        }
                        C1113160exr c1113160exr7 = c1113220exxLIZ.LIZLLL;
                        if (c1113160exr7 == null || (c1113170exsLIZIZ3 = c1113160exr7.LIZIZ()) == null || (c0obsLIZIZ3 = c1113170exsLIZIZ3.LIZIZ()) == null || (strLJ2 = c0obsLIZIZ3.LJ()) == null) {
                            strLJ2 = "";
                        }
                        remoteViews.setTextViewText(R.id.lwb, strLJ2);
                        C1113160exr c1113160exr8 = c1113220exxLIZ.LIZLLL;
                        if (c1113160exr8 == null || (c1113170exsLIZIZ2 = c1113160exr8.LIZIZ()) == null || (c0obsLIZIZ2 = c1113170exsLIZIZ2.LIZIZ()) == null || (strLIZIZ8 = c0obsLIZIZ2.LIZIZ()) == null) {
                            strLIZIZ8 = "";
                        }
                        remoteViews.setTextViewText(R.id.cv, strLIZIZ8);
                        C1113160exr c1113160exr9 = c1113220exxLIZ.LIZLLL;
                        if (c1113160exr9 != null && (c1113170exsLIZIZ = c1113160exr9.LIZIZ()) != null && (c0obsLIZIZ = c1113170exsLIZIZ.LIZIZ()) != null && (strLIZLLL2 = c0obsLIZIZ.LIZLLL()) != null) {
                            str5 = strLIZLLL2;
                        }
                        C1113160exr c1113160exr10 = c1113220exxLIZ.LIZLLL;
                        if (c1113160exr10 != null && (strLIZ6 = c1113160exr10.LIZ()) != null) {
                            str3 = strLIZ6;
                        }
                        remoteViews.setOnClickPendingIntent(R.id.content_container, mallXiaoMiWidgetAction.LJIILLIIL(i2, context, appWidgetKey, str5, str3, "widget", function0.invoke(), null));
                    } else if (numLIZJ.intValue() == 3) {
                        remoteViews.setViewVisibility(R.id.ek, 8);
                        remoteViews.setViewVisibility(R.id.cw, 8);
                        remoteViews.setViewVisibility(R.id.ah, 0);
                        remoteViews.setViewVisibility(R.id.er, 8);
                        remoteViews.setViewVisibility(R.id.jn, 8);
                        remoteViews.setViewVisibility(R.id.cu, 8);
                        remoteViews.setImageViewResource(R.id.fk, R.drawable.__res_0x7f080f9d);
                        C1113170exs c1113170exsLIZIZ9 = c1113220exxLIZ.LIZLLL.LIZIZ();
                        if (c1113170exsLIZIZ9 != null && (c1113180extLIZ6 = c1113170exsLIZIZ9.LIZ()) != null && (strLJFF4 = c1113180extLIZ6.LJFF()) != null) {
                            C1113280ey3.LIZ(i2, R.id.ab, 0, 0, 0, 0, context, remoteViews, strLJFF4);
                        }
                        C1113170exs c1113170exsLIZIZ10 = c1113220exxLIZ.LIZLLL.LIZIZ();
                        if (c1113170exsLIZIZ10 != null && (c1113180extLIZ5 = c1113170exsLIZIZ10.LIZ()) != null && (strLIZJ = c1113180extLIZ5.LIZJ()) != null) {
                            C1113280ey3.LIZ(i2, R.id.ac, 50, 50, 8, 0, context, remoteViews, strLIZJ);
                        }
                        C1113170exs c1113170exsLIZIZ11 = c1113220exxLIZ.LIZLLL.LIZIZ();
                        if (c1113170exsLIZIZ11 != null && (c1113180extLIZ4 = c1113170exsLIZIZ11.LIZ()) != null) {
                            strLIZ4 = c1113180extLIZ4.LIZ();
                        } else {
                            strLIZ4 = null;
                        }
                        remoteViews.setTextViewText(R.id.ad, strLIZ4);
                        C1113170exs c1113170exsLIZIZ12 = c1113220exxLIZ.LIZLLL.LIZIZ();
                        if (c1113170exsLIZIZ12 != null && (c1113180extLIZ3 = c1113170exsLIZIZ12.LIZ()) != null) {
                            strLIZLLL = c1113180extLIZ3.LIZLLL();
                        } else {
                            strLIZLLL = null;
                        }
                        remoteViews.setTextViewText(R.id.ae, strLIZLLL);
                        C1113170exs c1113170exsLIZIZ13 = c1113220exxLIZ.LIZLLL.LIZIZ();
                        if (c1113170exsLIZIZ13 != null && (c1113180extLIZ2 = c1113170exsLIZIZ13.LIZ()) != null && (strLIZIZ7 = c1113180extLIZ2.LIZIZ()) != null) {
                            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZIZ7, new String[]{"."}, false, 0, 6, (Object) null);
                            if (listSplit$default != null) {
                                str4 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
                            }
                        } else {
                            listSplit$default = null;
                        }
                        remoteViews.setTextViewText(R.id.ag, str4);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('.');
                        if (listSplit$default == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1)) == null) {
                            str = "00";
                        }
                        sb.append(str);
                        remoteViews.setTextViewText(R.id.af, StringBuilderCache.release(sb));
                        C1113170exs c1113170exsLIZIZ14 = c1113220exxLIZ.LIZLLL.LIZIZ();
                        if (c1113170exsLIZIZ14 != null && (c1113180extLIZ = c1113170exsLIZIZ14.LIZ()) != null && (strLJ = c1113180extLIZ.LJ()) != null) {
                            str5 = strLJ;
                        }
                        C1113160exr c1113160exr11 = c1113220exxLIZ.LIZLLL;
                        if (c1113160exr11 != null && (strLIZ5 = c1113160exr11.LIZ()) != null) {
                            str3 = strLIZ5;
                        }
                        remoteViews.setOnClickPendingIntent(R.id.content_container, mallXiaoMiWidgetAction.LJIILLIIL(i2, context, appWidgetKey, str5, str3, "widget", function0.invoke(), null));
                    } else if (numLIZJ.intValue() == 5) {
                        C1113170exs c1113170exsLIZIZ15 = c1113220exxLIZ.LIZLLL.LIZIZ();
                        if (c1113170exsLIZIZ15 != null && (c1113150exqLIZLLL = c1113170exsLIZIZ15.LIZLLL()) != null && (listLIZLLL = c1113150exqLIZLLL.LIZLLL()) != null && listLIZLLL.size() != 0) {
                            AppContextManager appContextManager = AppContextManager.INSTANCE;
                            if (appContextManager.getAppId() == 2329) {
                                remoteViews.setImageViewResource(R.id.dl, R.drawable.__res_0x7f0844d6);
                            } else {
                                remoteViews.setImageViewResource(R.id.dl, R.drawable.__res_0x7f0844d5);
                            }
                            remoteViews.setViewVisibility(R.id.ek, 8);
                            remoteViews.setViewVisibility(R.id.cw, 8);
                            remoteViews.setViewVisibility(R.id.ah, 8);
                            remoteViews.setViewVisibility(R.id.er, 0);
                            remoteViews.setViewVisibility(R.id.jn, 8);
                            remoteViews.setViewVisibility(R.id.cu, 8);
                            remoteViews.setImageViewResource(R.id.fk, R.drawable.__res_0x7f084e20);
                            String strLIZ11 = c1113220exxLIZ.LIZLLL.LIZIZ().LIZLLL().LIZ();
                            if (strLIZ11 != null) {
                                C1113280ey3.LIZ(i2, R.id.hk, 0, 0, 0, 0, context, remoteViews, strLIZ11);
                            }
                            String strLJFF5 = c1113220exxLIZ.LIZLLL.LIZIZ().LIZLLL().LJFF();
                            if (strLJFF5 != null) {
                                C1113280ey3.LIZ(i2, R.id.hu, 0, 0, 0, 0, context, remoteViews, strLJFF5);
                            }
                            if (appContextManager.getAppId() == 2329) {
                                iRgb = Color.rgb(81, 32, 12);
                            } else {
                                iRgb = Color.rgb(255, 255, 255);
                            }
                            int size = listLIZLLL.size();
                            if (size != 1) {
                                if (size == 2) {
                                    remoteViews.setViewVisibility(R.id.es, 8);
                                    remoteViews.setViewVisibility(R.id.eq, 0);
                                    String strLIZIZ10 = c1113220exxLIZ.LIZLLL.LIZIZ().LIZLLL().LIZIZ();
                                    if (strLIZIZ10 != null) {
                                        f = 14.0f;
                                        C1113280ey3.LIZ(i2, R.id.hl, 0, 0, 0, 0, context, remoteViews, strLIZIZ10);
                                        C1113280ey3.LIZ(i2, R.id.hm, 0, 0, 0, 0, context, remoteViews, strLIZIZ10);
                                    } else {
                                        f = 14.0f;
                                    }
                                    C0AAA c0aaa = c1113220exxLIZ.LIZLLL.LIZIZ().LIZLLL().LIZLLL().get(0);
                                    if (c0aaa == null || (lLIZ7 = c0aaa.LIZ()) == null || (string2 = lLIZ7.toString()) == null) {
                                        string2 = "";
                                    }
                                    remoteViews.setTextViewText(R.id.hn, string2);
                                    C0AAA c0aaa2 = c1113220exxLIZ.LIZLLL.LIZIZ().LIZLLL().LIZLLL().get(0);
                                    if (c0aaa2 != null && (lLIZ6 = c0aaa2.LIZ()) != null) {
                                        if (lLIZ6.longValue() > 999) {
                                            remoteViews.setTextViewTextSize(R.id.hn, 1, 10.0f);
                                        } else {
                                            remoteViews.setTextViewTextSize(R.id.hn, 1, f);
                                        }
                                    }
                                    C0AAA c0aaa3 = c1113220exxLIZ.LIZLLL.LIZIZ().LIZLLL().LIZLLL().get(0);
                                    if (c0aaa3 == null || (strLIZIZ5 = c0aaa3.LIZIZ()) == null) {
                                        strLIZIZ5 = "";
                                    }
                                    remoteViews.setTextViewText(R.id.hp, strLIZIZ5);
                                    remoteViews.setTextColor(R.id.hp, iRgb);
                                    C0AAA c0aaa4 = c1113220exxLIZ.LIZLLL.LIZIZ().LIZLLL().LIZLLL().get(1);
                                    if (c0aaa4 == null || (lLIZ5 = c0aaa4.LIZ()) == null || (string3 = lLIZ5.toString()) == null) {
                                        string3 = "";
                                    }
                                    remoteViews.setTextViewText(R.id.ho, string3);
                                    C0AAA c0aaa5 = c1113220exxLIZ.LIZLLL.LIZIZ().LIZLLL().LIZLLL().get(1);
                                    if (c0aaa5 != null && (lLIZ4 = c0aaa5.LIZ()) != null) {
                                        if (lLIZ4.longValue() > 999) {
                                            remoteViews.setTextViewTextSize(R.id.ho, 1, 10.0f);
                                        } else {
                                            remoteViews.setTextViewTextSize(R.id.ho, 1, f);
                                        }
                                    }
                                    C0AAA c0aaa6 = c1113220exxLIZ.LIZLLL.LIZIZ().LIZLLL().LIZLLL().get(1);
                                    if (c0aaa6 == null || (strLIZIZ6 = c0aaa6.LIZIZ()) == null) {
                                        strLIZIZ6 = "";
                                    }
                                    remoteViews.setTextViewText(R.id.hq, strLIZIZ6);
                                    remoteViews.setTextColor(R.id.hq, iRgb);
                                }
                            } else {
                                remoteViews.setViewVisibility(R.id.es, 0);
                                remoteViews.setViewVisibility(R.id.eq, 8);
                                String strLIZIZ11 = c1113220exxLIZ.LIZLLL.LIZIZ().LIZLLL().LIZIZ();
                                if (strLIZIZ11 != null) {
                                    C1113280ey3.LIZ(i2, R.id.hw, 0, 0, 0, 0, context, remoteViews, strLIZIZ11);
                                }
                                C0AAA c0aaa7 = c1113220exxLIZ.LIZLLL.LIZIZ().LIZLLL().LIZLLL().get(0);
                                if (c0aaa7 == null || (lLIZ3 = c0aaa7.LIZ()) == null || (string = lLIZ3.toString()) == null) {
                                    string = "";
                                }
                                remoteViews.setTextViewText(R.id.hx, string);
                                C0AAA c0aaa8 = c1113220exxLIZ.LIZLLL.LIZIZ().LIZLLL().LIZLLL().get(0);
                                if (c0aaa8 != null && (lLIZ2 = c0aaa8.LIZ()) != null) {
                                    if (lLIZ2.longValue() > 999) {
                                        remoteViews.setTextViewTextSize(R.id.hx, 1, 9.0f);
                                    } else {
                                        remoteViews.setTextViewTextSize(R.id.hx, 1, 14.0f);
                                    }
                                }
                                C0AAA c0aaa9 = c1113220exxLIZ.LIZLLL.LIZIZ().LIZLLL().LIZLLL().get(0);
                                if (c0aaa9 == null || (strLIZIZ4 = c0aaa9.LIZIZ()) == null) {
                                    strLIZIZ4 = "";
                                }
                                remoteViews.setTextViewText(R.id.hy, strLIZIZ4);
                                remoteViews.setTextColor(R.id.hy, iRgb);
                            }
                            String strLIZJ3 = c1113220exxLIZ.LIZLLL.LIZIZ().LIZLLL().LIZJ();
                            if (strLIZJ3 != null) {
                                str5 = strLIZJ3;
                            }
                            String strLIZ12 = c1113220exxLIZ.LIZLLL.LIZ();
                            if (strLIZ12 != null) {
                                str3 = strLIZ12;
                            }
                            remoteViews.setOnClickPendingIntent(R.id.content_container, mallXiaoMiWidgetAction.LJIILLIIL(i2, context, appWidgetKey, str5, str3, "widget", function0.invoke(), null));
                        } else {
                            tLJJIJL = mallXiaoMiWidgetAction.LJJIJL(i2, context);
                            objectRef.element = tLJJIJL;
                        }
                    }
                }
                Lazy lazy2 = WidgetProcessSPHelper.LIZ;
                WidgetProcessSPHelper.LJFF(WidgetProcessSPHelper.State.MALL_MIUI_WIDGET_LAST_CLICK_TARGET, CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                tLJJIJL = remoteViews;
                objectRef.element = tLJJIJL;
            } else {
                Lazy lazy22 = WidgetProcessSPHelper.LIZ;
                WidgetProcessSPHelper.LJFF(WidgetProcessSPHelper.State.MALL_MIUI_WIDGET_LAST_CLICK_TARGET, CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                tLJJIJL = remoteViews;
                objectRef.element = tLJJIJL;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0201000_25(RemoteViews remoteViews, int i, Context context, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = remoteViews;
        this.i2 = i;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S0201000_25(BigRedPacketDialogTask bigRedPacketDialogTask, int i, C112J c112j, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = bigRedPacketDialogTask;
        this.i2 = i;
        this.l0 = c112j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS75S0201000_25(Ref.ObjectRef objectRef, Ref.ObjectRef<RemoteViews> objectRef2, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = objectRef;
        this.l0 = objectRef2;
        this.i2 = context;
    }
}

package kotlin.jvm.internal;

import X.C12M5;
import X.C1HPL;
import X.C2277891Dz6;
import X.C2277911Dz8;
import X.C2277931DzA;
import X.C2283011EHo;
import X.InterfaceC1702306eo;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.android.format.live.model.FormatLiveMonitorData;
import com.bytedance.android.format.live.rips.interaction.edit.musicpanel.FormatLiveMusicPanelLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.room.task.EnterFormatLiveTask;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.GetSongListResultResponse;
import com.bytedance.android.format.model.SingleSong;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.novelapi.INovelService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.open_novel_impl.feed.xtab.XTabFragment;
import com.bytedance.novel.open_novel_impl.feed.xtab.data.XTabConfig;
import com.bytedance.novel.open_novel_impl.feed.xtab.data.XTabItem;
import com.bytedance.novel.open_novel_impl.feed.xtab.tab.TabItemView;
import com.bytedance.novel.open_novel_impl.report.NovelTabReport;
import com.bytedance.novel.open_novel_impl.report.NovelXTabReporter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.tt.miniapphost.AppbrandHostConstants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes46.dex */
public class ALambdaS70S0100100_49 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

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
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS70S0100100_49 aLambdaS70S0100100_49, Object obj) {
        C2283011EHo priceBuilder = (C2283011EHo) obj;
        Intrinsics.checkNotNullParameter(priceBuilder, "priceBuilder");
        priceBuilder.LIZJ = aLambdaS70S0100100_49.j1;
        if (Intrinsics.areEqual(((C1HPL) aLambdaS70S0100100_49.l0).j, "2")) {
            priceBuilder.LIZ.setTextSize(12.0f);
            priceBuilder.LIZIZ = UIUtils.sp2px(((C1HPL) aLambdaS70S0100100_49.l0).b, 12.0f);
            priceBuilder.LJII = 1.0f;
            priceBuilder.LJ = 1.0f;
        } else {
            priceBuilder.LIZ.setTextSize(15.0f);
            priceBuilder.LIZIZ = UIUtils.sp2px(((C1HPL) aLambdaS70S0100100_49.l0).b, 15.0f);
            priceBuilder.LJII = 0.666f;
            priceBuilder.LJ = 0.6666667f;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS70S0100100_49 aLambdaS70S0100100_49, Object obj) {
        List<SingleSong> mutableList;
        C12M5 c12m5 = (C12M5) obj;
        List<SingleSong> songList = ((GetSongListResultResponse) c12m5.LIZJ).getSongList();
        if (songList != null) {
            for (SingleSong singleSong : songList) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("it:");
                sb.append(singleSong.getSongId());
                sb.append(',');
                sb.append(singleSong.getTitle());
                sb.append(',');
                sb.append(singleSong.getAuthor());
                sb.append(',');
                sb.append(singleSong.getDuration());
                sb.append(',');
                sb.append(singleSong.getCoverUrl());
                sb.append(',');
                sb.append(singleSong.getSongUrl());
                ALogger.d("FormatLiveMusicChooseDialog", StringBuilderCache.release(sb));
            }
        }
        FormatLiveMusicPanelLogic formatLiveMusicPanelLogic = (FormatLiveMusicPanelLogic) aLambdaS70S0100100_49.l0;
        List<SingleSong> songList2 = ((GetSongListResultResponse) c12m5.LIZJ).getSongList();
        if (songList2 != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) songList2);
        } else {
            mutableList = null;
        }
        formatLiveMusicPanelLogic.checkAndPlaySong(mutableList, aLambdaS70S0100100_49.j1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS70S0100100_49 aLambdaS70S0100100_49, Object obj) {
        C2277911Dz8 value;
        InterfaceC1702306eo<C2277911Dz8> interfaceC1702306eoLl1;
        C12M5 c12m5 = (C12M5) obj;
        C2277891Dz6 c2277891Dz6 = (C2277891Dz6) aLambdaS70S0100100_49.l0;
        long j = aLambdaS70S0100100_49.j1;
        c2277891Dz6.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        C2277931DzA c2277931DzA = c2277891Dz6.LIZIZ.c;
        if (c2277931DzA != null && (interfaceC1702306eoLl1 = c2277931DzA.Ll1()) != null) {
            value = interfaceC1702306eoLl1.getValue();
            if (value != null) {
                if (!value.LIZIZ && jCurrentTimeMillis > 0) {
                    value.LJI = System.currentTimeMillis() - jCurrentTimeMillis;
                }
                value.LIZ();
            }
        } else {
            value = null;
        }
        FormatLiveLogServiceLogic formatLiveLogServiceLogic = c2277891Dz6.LIZLLL;
        if (formatLiveLogServiceLogic != null) {
            KProperty<Object>[] kPropertyArr = FormatLiveLogServiceLogic.f;
            formatLiveLogServiceLogic.LJIJ("format_live_tech_enter_room_success", null);
        }
        FormatLiveLogServiceLogic formatLiveLogServiceLogic2 = c2277891Dz6.LIZLLL;
        if (formatLiveLogServiceLogic2 != null) {
            formatLiveLogServiceLogic2.LJIL(FormatLiveMonitorData.ROOM_ENTER, null, 0, "");
        }
        if (value != null) {
            value.LIZIZ = true;
        }
        ((C2277891Dz6) aLambdaS70S0100100_49.l0).LIZJ.LJIJJ((FormatLivePlayInfo) c12m5.LIZJ);
        FormatUtil.LJIIZILJ("请求房间Detail信息成功");
        if (c12m5.LIZJ == 0) {
            FormatUtil.LJIIZILJ("房间Detail信息返回空");
        }
        FormatLiveLogServiceLogic formatLiveLogServiceLogic3 = ((C2277891Dz6) aLambdaS70S0100100_49.l0).LIZLLL;
        if (formatLiveLogServiceLogic3 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/webcast/format/avatar_live/get_play_detail");
            linkedHashMap.put("status", ProfileManager.VERSION);
            formatLiveLogServiceLogic3.LJIJI("format_live_tech_request_common_success", linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS70S0100100_49 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS70S0100100_49.invoke$1(kotlin.jvm.internal.ALambdaS70S0100100_49, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS70S0100100_49 aLambdaS70S0100100_49, Object obj) throws JSONException {
        int iIntValue;
        TabItemView tabItemView;
        Unit unit;
        INovelService it = (INovelService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        NovelXTabReporter novelXTabReporter = NovelXTabReporter.LIZ;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS70S0100100_49.j1;
        novelXTabReporter.getClass();
        NovelXTabReporter.LIZ(jElapsedRealtime, "novel_plugin", "xtab");
        NovelTabReport novelTabReport = NovelTabReport.LIZ;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - aLambdaS70S0100100_49.j1;
        boolean z = ((XTabFragment) aLambdaS70S0100100_49.l0).I;
        novelTabReport.getClass();
        NovelTabReport.LJI(jElapsedRealtime2, "", true, "novel_xtab", z);
        if (!it.isInit()) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Uri uri = Uri.parse("");
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            it.initInTab(applicationContext, uri, (XTabFragment) aLambdaS70S0100100_49.l0);
        }
        XTabConfig xTabConfig = ((XTabFragment) aLambdaS70S0100100_49.l0).G;
        if (xTabConfig != null) {
            ArrayList<XTabItem> arrayListLIZIZ = xTabConfig.LIZIZ();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLIZIZ, 10));
            Iterator<XTabItem> it2 = arrayListLIZIZ.iterator();
            int i = 0;
            while (it2.hasNext()) {
                XTabItem next = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String strLJ = next.LJ();
                if (strLJ != null) {
                    it.preLoadUrl(strLJ);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                arrayList.add(unit);
                i = i2;
            }
        }
        XTabFragment xTabFragment = (XTabFragment) aLambdaS70S0100100_49.l0;
        ViewPager2 viewPager2 = xTabFragment.A;
        if (viewPager2 != null) {
            viewPager2.setAdapter(xTabFragment.D);
        }
        ViewPager2 viewPager22 = ((XTabFragment) aLambdaS70S0100100_49.l0).A;
        if (viewPager22 != null) {
            viewPager22.setOffscreenPageLimit(3);
        }
        XTabFragment xTabFragment2 = (XTabFragment) aLambdaS70S0100100_49.l0;
        ViewPager2 viewPager23 = xTabFragment2.A;
        if (viewPager23 != null) {
            viewPager23.registerOnPageChangeCallback(xTabFragment2.K);
        }
        XTabFragment xTabFragment3 = (XTabFragment) aLambdaS70S0100100_49.l0;
        XTabConfig xTabConfig2 = xTabFragment3.G;
        if (xTabConfig2 != null && (tabItemView = xTabFragment3.z) != null) {
            tabItemView.setTabItemInfo(xTabConfig2);
        }
        XTabFragment xTabFragment4 = (XTabFragment) aLambdaS70S0100100_49.l0;
        TabItemView tabItemView2 = xTabFragment4.z;
        if (tabItemView2 != null) {
            tabItemView2.setClickHandler(new ALambdaS933S0100000_49(xTabFragment4, 136));
        }
        try {
            Field declaredField = ViewPager2.class.getDeclaredField("mRecyclerView");
            Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(((XTabFragment) aLambdaS70S0100100_49.l0).A);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            RecyclerView recyclerView = (RecyclerView) obj2;
            Field declaredField2 = RecyclerView.class.getDeclaredField("mTouchSlop");
            Intrinsics.checkNotNullExpressionValue(declaredField2, "getDeclaredField(...)");
            declaredField2.setAccessible(true);
            Object obj3 = declaredField2.get(recyclerView);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
            declaredField2.set(recyclerView, Integer.valueOf(((Integer) obj3).intValue() * 4));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.nov.ope17.f.xt.XTabFragment$initView$callback$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            XTabFragment.N.getClass();
            ALog.e(XTabFragment.f8088O.getValue(), th.getMessage());
        }
        XTabFragment xTabFragment5 = (XTabFragment) aLambdaS70S0100100_49.l0;
        XTabConfig xTabConfig3 = xTabFragment5.G;
        if (xTabConfig3 != null) {
            Iterator<XTabItem> it3 = xTabConfig3.LIZIZ().iterator();
            loop1: while (true) {
                iIntValue = 0;
                while (it3.hasNext()) {
                    XTabItem next2 = it3.next();
                    if (Intrinsics.areEqual(next2.LIZ(), Boolean.TRUE)) {
                        IntRange intRangeUntil = RangesKt___RangesKt.until(0, xTabConfig3.LIZIZ().size());
                        Integer numLIZJ = next2.LIZJ();
                        if (numLIZJ != null && intRangeUntil.contains(numLIZJ.intValue())) {
                            Integer numLIZJ2 = next2.LIZJ();
                            if (numLIZJ2 != null) {
                                iIntValue = numLIZJ2.intValue();
                            }
                        }
                    }
                }
            }
            ViewPager2 viewPager24 = xTabFragment5.A;
            if (viewPager24 != null) {
                viewPager24.setCurrentItem(iIntValue, false);
            }
        }
        DmtStatusView dmtStatusView = ((XTabFragment) aLambdaS70S0100100_49.l0).o;
        if (dmtStatusView != null) {
            dmtStatusView.reset(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0100100_49(EnterFormatLiveTask enterFormatLiveTask, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = enterFormatLiveTask;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0100100_49(C2277891Dz6 c2277891Dz6, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c2277891Dz6;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0100100_49(FormatLiveMusicPanelLogic formatLiveMusicPanelLogic, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = formatLiveMusicPanelLogic;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0100100_49(long j, C1HPL c1hpl, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = c1hpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S0100100_49(long j, XTabFragment xTabFragment, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = xTabFragment;
    }
}

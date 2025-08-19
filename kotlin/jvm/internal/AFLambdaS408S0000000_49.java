package kotlin.jvm.internal;

import X.AbstractC19783912Ly;
import X.C0DWO;
import X.C0UU9;
import X.C0UUC;
import X.C1866990yZi;
import X.C19816012Yh;
import X.C2237841Cbb;
import X.C2274041Dst;
import X.C2277491DyS;
import X.C2285201EPz;
import X.C2286111ETm;
import X.C357980Dtx;
import X.C716760RxH;
import X.C786720Ump;
import X.C959600ayB;
import X.C969800bEd;
import X.InterfaceC1719220ujN;
import android.content.Context;
import androidx.core.view.MotionEventCompat;
import com.alibaba.gaiax.render.utils.GXContainerUtils;
import com.alibaba.gaiax.render.view.container.GXViewHolder;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ec.model.BlenderResponse;
import com.bytedance.android.format.live.preview.logic.FormatLivePreviewEngineServiceLogic;
import com.bytedance.android.format.live.preview.logic.FormatLivePreviewServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveEngineServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveErrorLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveExplainServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveMessageServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveRtcServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.asr.ASRResult;
import com.bytedance.android.livesdk.widget.DrawScrollStrategy;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.novelapi.INovelService;
import com.bytedance.ies.xelement.text.emoji.DummyEmojiAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.open_novel_impl.feed.XTabUtil;
import com.bytedance.novel.open_novel_impl.feed.xtab.data.XTabConfig;
import com.bytedance.novel.open_novel_impl.feed.xtab.data.XTabItem;
import com.bytedance.novel.open_novel_impl.setting.NovelHomepageConfigSettings;
import com.bytedance.novel.open_novel_impl.setting.NovelXTabPreloadSetting;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.adaptation.singlecreation.config.SCLaunchMode;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedState;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartManager;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.viewmodel.PoiStreetFeedsState;
import com.ss.android.ugc.aweme.property.ToolPublishHardwareAccelerated;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import io.reactivex.subjects.AsyncSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class AFLambdaS408S0000000_49 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(60);
    public final int $t;

    public static AFLambdaS408S0000000_49 get$arr$(int i) {
        AFLambdaS408S0000000_49 aFLambdaS408S0000000_49 = (AFLambdaS408S0000000_49) arr$.get(i);
        if (aFLambdaS408S0000000_49 != null) {
            return aFLambdaS408S0000000_49;
        }
        arr$.compareAndSet(i, null, new AFLambdaS408S0000000_49(i));
        return (AFLambdaS408S0000000_49) arr$.get(i);
    }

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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS408S0000000_49(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        GXViewHolder it = (GXViewHolder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GXContainerUtils.INSTANCE.onAppear(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        GXViewHolder it = (GXViewHolder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        GXContainerUtils.INSTANCE.onDisappear(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C969800bEd postState = (C969800bEd) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C969800bEd.LIZ(postState, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C0UUC setState = (C0UUC) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C0UUC(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C0UUC setState = (C0UUC) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C0UUC(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        AbstractC19783912Ly abstractC19783912Ly = (AbstractC19783912Ly) obj;
        if (abstractC19783912Ly != null && abstractC19783912Ly.LIZJ != 0) {
            FormatUtil.LJIIZILJ("清理会话历史成功");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        FormatUtil.LJIIZILJ("清理会话历史失败");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        Logger.LIZIZ("GlobalRxError", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        ALogger.e("BannerWidget", "getActivityLinks failed", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        ASRResult.Result it = (ASRResult.Result) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DummyEmojiAdapter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new DummyEmojiAdapter();
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        BlenderResponse blenderResponse = (BlenderResponse) obj;
        Intrinsics.checkNotNullParameter(blenderResponse, "blenderResponse");
        blenderResponse.setTtNetExtraInfo(C357980Dtx.LIZIZ(blenderResponse));
        return blenderResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new C19816012Yh(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C2237841Cbb setState = (C2237841Cbb) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237841Cbb.LIZ(setState, false, false, false, 125);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C2237841Cbb setState = (C2237841Cbb) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237841Cbb.LIZ(setState, false, false, false, 125);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C2237841Cbb setState = (C2237841Cbb) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2237841Cbb.LIZ(setState, false, true, false, 125);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C786720Ump.LIZ("app_exit");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C1866990yZi setState = (C1866990yZi) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1866990yZi.LIZ(setState, 0, 0, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        BlenderResponse blenderResponse = (BlenderResponse) obj;
        Intrinsics.checkNotNullParameter(blenderResponse, "blenderResponse");
        blenderResponse.setTtNetExtraInfo(C357980Dtx.LIZIZ(blenderResponse));
        return blenderResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C1866990yZi setState = (C1866990yZi) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1866990yZi.LIZ(setState, 3, 0, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C1866990yZi setState = (C1866990yZi) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1866990yZi.LIZ(setState, 2, 0, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C1866990yZi setState = (C1866990yZi) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1866990yZi.LIZ(setState, 1, 0, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C1866990yZi setState = (C1866990yZi) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1866990yZi.LIZ(setState, 1, 0, 2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        FormatUtil.LJIIZILJ("resume失败");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C716760RxH data = (C716760RxH) obj;
        Intrinsics.checkNotNullParameter(data, "$this$data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        FormatUtil.LJIIZILJ("删除作品失败");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C0UU9 postState = (C0UU9) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C0UU9(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C2277491DyS setState = (C2277491DyS) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2277491DyS.LIZ(setState, Boolean.FALSE, null, null, null, null, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C2277491DyS setState = (C2277491DyS) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C2277491DyS.LIZ(setState, Boolean.TRUE, null, null, null, null, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        DoubleFeedState setState = (DoubleFeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(true, setState.hasMore, setState.showError, setState.showEmpty, setState.doubleFeedCardList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        DoubleFeedState setState = (DoubleFeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, true, setState.showError, setState.showEmpty, setState.doubleFeedCardList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        DoubleFeedState setState = (DoubleFeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(true, setState.hasMore, setState.showError, setState.showEmpty, setState.doubleFeedCardList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        DoubleFeedState setState = (DoubleFeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.isLoadingMore, setState.hasMore, true, setState.showEmpty, setState.doubleFeedCardList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        DoubleFeedState setState = (DoubleFeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, true, setState.showError, setState.showEmpty, setState.doubleFeedCardList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        DoubleFeedState setState = (DoubleFeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.isLoadingMore, setState.hasMore, setState.showError, true, setState.doubleFeedCardList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        DoubleFeedState setState = (DoubleFeedState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(false, true, setState.showError, setState.showEmpty, setState.doubleFeedCardList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C19816012Yh c19816012Yh = (C19816012Yh) obj;
        if (c19816012Yh == null) {
            c19816012Yh = new C19816012Yh(0);
        }
        AsyncSubject<C19816012Yh> asyncSubject = MusicChartManager.LIZLLL;
        if (asyncSubject != null) {
            asyncSubject.onNext(c19816012Yh);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        PoiStreetFeedsState setState = (PoiStreetFeedsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.hasMore, setState.awemeList, setState.pageViewCount, setState.refreshListener, new C0DWO());
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        PoiStreetFeedsState setState = (PoiStreetFeedsState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.hasMore, setState.awemeList, setState.pageViewCount, new C0DWO(), setState.loadMoreListener);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C959600ayB postState = (C959600ayB) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C959600ayB(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C959600ayB postState = (C959600ayB) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        postState.getClass();
        return new C959600ayB(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C2274041Dst scConfig = (C2274041Dst) obj;
        Intrinsics.checkNotNullParameter(scConfig, "$this$scConfig");
        SCLaunchMode sCLaunchMode = SCLaunchMode.SINGLE_TASK;
        scConfig.getClass();
        Intrinsics.checkNotNullParameter(sCLaunchMode, "<set-?>");
        scConfig.LIZ = sCLaunchMode;
        scConfig.LIZIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C2274041Dst scConfig = (C2274041Dst) obj;
        Intrinsics.checkNotNullParameter(scConfig, "$this$scConfig");
        SCLaunchMode sCLaunchMode = SCLaunchMode.SINGLE_TASK;
        scConfig.getClass();
        Intrinsics.checkNotNullParameter(sCLaunchMode, "<set-?>");
        scConfig.LIZ = sCLaunchMode;
        scConfig.LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C2285201EPz CollectSnackBar = (C2285201EPz) obj;
        Intrinsics.checkNotNullParameter(CollectSnackBar, "$this$CollectSnackBar");
        CollectSnackBar.LIZ = AFLambdaS354S0000000_2.get$arr$(175);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C2274041Dst scConfig = (C2274041Dst) obj;
        Intrinsics.checkNotNullParameter(scConfig, "$this$scConfig");
        SCLaunchMode sCLaunchMode = SCLaunchMode.SINGLE_TASK;
        scConfig.getClass();
        Intrinsics.checkNotNullParameter(sCLaunchMode, "<set-?>");
        scConfig.LIZ = sCLaunchMode;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        InterfaceC1719220ujN attach = (InterfaceC1719220ujN) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        attach.LIZ(FormatLiveServiceLogic.class);
        attach.LIZ(FormatLiveRtcServiceLogic.class);
        attach.LIZ(FormatLiveEngineServiceLogic.class);
        attach.LIZ(FormatLiveLogServiceLogic.class);
        attach.LIZJ(FormatLiveErrorLogic.class, RipsServiceLogic.ServiceType.Business);
        attach.LIZJ(FormatLiveMessageServiceLogic.class, RipsServiceLogic.ServiceType.Business);
        attach.LIZJ(FormatLiveExplainServiceLogic.class, RipsServiceLogic.ServiceType.Business);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        DrawScrollStrategy.LIZ = (Map) obj;
        DrawScrollStrategy.LJ = (int) (DrawScrollStrategy.LIZLLL() * DrawScrollStrategy.LIZLLL);
        DrawScrollStrategy.LJFF = DrawScrollStrategy.LIZIZ();
        DrawScrollStrategy.LJI = DrawScrollStrategy.LJ();
        DrawScrollStrategy.LJII = DrawScrollStrategy.LIZ();
        DrawScrollStrategy.LJIIIIZZ = (int) (DrawScrollStrategy.LIZJ() * DrawScrollStrategy.LIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C2274041Dst scConfig = (C2274041Dst) obj;
        Intrinsics.checkNotNullParameter(scConfig, "$this$scConfig");
        SCLaunchMode sCLaunchMode = SCLaunchMode.SINGLE_TASK;
        scConfig.getClass();
        Intrinsics.checkNotNullParameter(sCLaunchMode, "<set-?>");
        scConfig.LIZ = sCLaunchMode;
        scConfig.LIZLLL = 32;
        scConfig.LIZIZ = ((Boolean) ToolPublishHardwareAccelerated.LIZ.getValue()).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        InterfaceC1719220ujN attach = (InterfaceC1719220ujN) obj;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        attach.LIZ(FormatLivePreviewServiceLogic.class);
        attach.LIZ(FormatLiveRtcServiceLogic.class);
        attach.LIZ(FormatLivePreviewEngineServiceLogic.class);
        attach.LIZ(FormatLiveLogServiceLogic.class);
        attach.LIZJ(FormatLiveErrorLogic.class, RipsServiceLogic.ServiceType.Business);
        attach.LIZJ(FormatLiveMessageServiceLogic.class, RipsServiceLogic.ServiceType.Business);
        attach.LIZJ(FormatLiveExplainServiceLogic.class, RipsServiceLogic.ServiceType.Business);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C2286111ETm it = (C2286111ETm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ == null) {
            it.LIZIZ = "";
            it.LIZ();
        }
        if (it.LIZJ == null) {
            it.LIZJ = "";
            it.LIZ();
        }
        if (it.LIZLLL == null) {
            it.LIZIZ();
            it.LIZ();
        }
        if (it.LJ == null) {
            it.LJ = -1;
            it.LIZ();
        }
        if (it.LJFF == null) {
            it.LJFF = -1;
            it.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C2286111ETm it = (C2286111ETm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ == null) {
            it.LIZIZ = "";
            it.LIZ();
        }
        if (it.LIZJ == null) {
            it.LIZJ = "";
            it.LIZ();
        }
        if (it.LIZLLL == null) {
            it.LIZIZ();
            it.LIZ();
        }
        if (it.LJ == null) {
            it.LJ = -1;
            it.LIZ();
        }
        if (it.LJFF == null) {
            it.LJFF = -1;
            it.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C2286111ETm it = (C2286111ETm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ == null) {
            it.LIZIZ = "";
            it.LIZ();
        }
        if (it.LIZJ == null) {
            it.LIZJ = "";
            it.LIZ();
        }
        if (it.LIZLLL == null) {
            it.LIZIZ();
            it.LIZ();
        }
        if (it.LJ == null) {
            it.LJ = -1;
            it.LIZ();
        }
        if (it.LJFF == null) {
            it.LJFF = -1;
            it.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        C2286111ETm it = (C2286111ETm) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZIZ == null) {
            it.LIZIZ = "";
            it.LIZ();
        }
        if (it.LIZJ == null) {
            it.LIZJ = "";
            it.LIZ();
        }
        if (it.LIZLLL == null) {
            it.LIZIZ();
            it.LIZ();
        }
        if (it.LJ == null) {
            it.LJ = -1;
            it.LIZ();
        }
        if (it.LJFF == null) {
            it.LJFF = -1;
            it.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS408S0000000_49 aFLambdaS408S0000000_49, Object obj) {
        Unit unit;
        INovelService it = (INovelService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isInit()) {
            it.init(AppContextManager.INSTANCE.getApplicationContext());
        }
        XTabUtil.LIZ.getClass();
        int i = 0;
        if (XTabUtil.LIZIZ()) {
            NovelXTabPreloadSetting.LIZ.getClass();
            if (Intrinsics.areEqual(NovelXTabPreloadSetting.LIZ().LJ(), Boolean.TRUE)) {
                NovelHomepageConfigSettings.LIZ.getClass();
                XTabConfig xTabConfigLJ = NovelHomepageConfigSettings.LIZ().LJ();
                if (xTabConfigLJ != null) {
                    ArrayList<XTabItem> arrayListLIZIZ = xTabConfigLJ.LIZIZ();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLIZIZ, 10));
                    Iterator<XTabItem> it2 = arrayListLIZIZ.iterator();
                    while (it2.hasNext()) {
                        XTabItem next = it2.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        XTabItem xTabItem = next;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[preloadResource] preload for ");
                        sb.append(xTabItem.LIZLLL());
                        sb.append(' ');
                        ALog.i("NovelSDKHomepageService", StringBuilderCache.release(sb));
                        String strLJ = xTabItem.LJ();
                        if (strLJ != null) {
                            it.preLoadUrl(strLJ);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[preloadResource] preload finish  ");
                            sb2.append(xTabItem.LIZLLL());
                            ALog.i("NovelSDKHomepageService", StringBuilderCache.release(sb2));
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        arrayList.add(unit);
                        i = i2;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}

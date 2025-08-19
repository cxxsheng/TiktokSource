package kotlin.jvm.internal;

import X.C1332480kfb;
import X.C1335160kjv;
import X.C1335550kkY;
import X.C555070Lj4;
import X.InterfaceC1335220kk1;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.view.GuidePopoverView;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ICreativeUIKitService;
import com.ss.android.ugc.aweme.services.external.IInfoService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.trends.network.TrendsDetail;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailMusicCollectBubbleDismissEvent;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailMusicCollectViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public class ALambdaS1S0401100_28 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public long j5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0401100_28 aLambdaS1S0401100_28, Object obj) {
        String mid;
        String mid2;
        List<TrendsInfo> trendsInfos;
        InterfaceC1335220kk1 interfaceC1335220kk1 = (InterfaceC1335220kk1) aLambdaS1S0401100_28.l1;
        Map<String, Boolean> map = ((TrendsDetailMusicCollectViewModel) aLambdaS1S0401100_28.l3).b;
        Music music = (Music) aLambdaS1S0401100_28.l2;
        TrendsInfo trendsInfo = null;
        if (music != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        interfaceC1335220kk1.LIZJ((Boolean) ((LinkedHashMap) map).get(mid));
        TrendsDetailMusicCollectViewModel trendsDetailMusicCollectViewModel = (TrendsDetailMusicCollectViewModel) aLambdaS1S0401100_28.l3;
        Context context = (Context) aLambdaS1S0401100_28.l0;
        Music music2 = (Music) aLambdaS1S0401100_28.l2;
        if (music2 != null) {
            mid2 = music2.getMid();
        } else {
            mid2 = null;
        }
        trendsDetailMusicCollectViewModel.bl1(context, mid2);
        Lazy lazy = TrendsDetailMobUtils.LIZ;
        TrendsDetail trendsDetail = ((TrendsDetailMusicCollectViewModel) aLambdaS1S0401100_28.l3).e;
        if (trendsDetail != null && (trendsInfos = trendsDetail.getTrendsInfos()) != null) {
            trendsInfo = (TrendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) trendsInfos);
        }
        TrendsDetailMobUtils.LJIILL(trendsInfo, aLambdaS1S0401100_28.j5 - System.currentTimeMillis(), 0, aLambdaS1S0401100_28.i4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0401100_28 aLambdaS1S0401100_28, Object obj) {
        String mid;
        Boolean boolValueOf;
        String mid2;
        Boolean boolValueOf2;
        List<TrendsInfo> trendsInfos;
        MusicModel musicModelConvertToMusicModel;
        Pair pair;
        IInfoService iInfoServiceInfoService;
        ICreativeUIKitService iCreativeUIKitServiceUiKitService;
        String mid3;
        DuxPopover duxPopover;
        int iIntValue;
        int measuredWidth;
        InterfaceC1335220kk1 interfaceC1335220kk1 = (InterfaceC1335220kk1) aLambdaS1S0401100_28.l1;
        Map<String, Boolean> map = ((TrendsDetailMusicCollectViewModel) aLambdaS1S0401100_28.l3).b;
        Music music = (Music) aLambdaS1S0401100_28.l2;
        TrendsInfo trendsInfo = null;
        if (music != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        if (((Boolean) ((LinkedHashMap) map).get(mid)) != null) {
            boolValueOf = Boolean.valueOf(!r0.booleanValue());
        } else {
            boolValueOf = null;
        }
        interfaceC1335220kk1.LIZ(boolValueOf);
        final TrendsDetailMusicCollectViewModel trendsDetailMusicCollectViewModel = (TrendsDetailMusicCollectViewModel) aLambdaS1S0401100_28.l3;
        Music music2 = (Music) aLambdaS1S0401100_28.l2;
        View view = (View) aLambdaS1S0401100_28.l0;
        Map<String, Boolean> map2 = trendsDetailMusicCollectViewModel.b;
        if (music2 != null) {
            mid2 = music2.getMid();
        } else {
            mid2 = null;
        }
        if (((Boolean) ((LinkedHashMap) map2).get(mid2)) != null) {
            boolValueOf2 = Boolean.valueOf(!r0.booleanValue());
        } else {
            boolValueOf2 = null;
        }
        if (music2 != null && (musicModelConvertToMusicModel = music2.convertToMusicModel()) != null) {
            String mid4 = music2.getMid();
            if (mid4 != null) {
                trendsDetailMusicCollectViewModel.b.put(mid4, Boolean.valueOf(Intrinsics.areEqual(boolValueOf2, Boolean.TRUE)));
            }
            C1335160kjv c1335160kjv = C1332480kfb.LIZ;
            if (c1335160kjv.LIZJ() && StringExtKt.isNotNullOrEmpty(music2.getMid())) {
                String mid5 = music2.getMid();
                Music music3 = trendsDetailMusicCollectViewModel.a;
                if (music3 != null) {
                    mid3 = music3.getMid();
                } else {
                    mid3 = null;
                }
                if (Intrinsics.areEqual(mid5, mid3) && Intrinsics.areEqual(boolValueOf2, Boolean.TRUE) && (((duxPopover = trendsDetailMusicCollectViewModel.c) == null || !duxPopover.isShowing()) && trendsDetailMusicCollectViewModel.d != TrendsDetailMusicCollectBubbleDismissEvent.Scroll && view != null && view.getVisibility() == 0)) {
                    final Context context = view.getContext();
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                        builder.setUseDefaultView(false);
                        GuidePopoverView guidePopoverView = new GuidePopoverView(context, null, false, 6, null);
                        String strLIZIZ = c1335160kjv.LIZIZ();
                        if (strLIZIZ == null || StringsKt__StringsKt.isBlank(strLIZIZ)) {
                            strLIZIZ = null;
                        }
                        if (strLIZIZ == null) {
                            strLIZIZ = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().bubbleTipAfterCollecting();
                            if (strLIZIZ.length() == 0) {
                                strLIZIZ = activity.getString(R.string.__res_0x7f1130be);
                                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
                            }
                        }
                        String strLIZ = c1335160kjv.LIZ();
                        if (strLIZ == null || StringsKt__StringsKt.isBlank(strLIZ)) {
                            strLIZ = activity.getString(R.string.__res_0x7f1130bf);
                            Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
                        }
                        guidePopoverView.setStatusText(strLIZIZ);
                        guidePopoverView.setGuideText(strLIZ);
                        builder.setView(guidePopoverView);
                        builder.setBgColor(C555070Lj4.LIZ(R.color.__res_0x7f0601d2));
                        builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.0kk0
                            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                            public final void clickBubble() {
                                DuxPopover duxPopover2 = trendsDetailMusicCollectViewModel.c;
                                if (duxPopover2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
                                }
                                if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().landingProfileAfterCollecting()) {
                                    C10OL.LIZ(context, 5, "trends_page", "click_favourite_hint");
                                } else {
                                    SmartRouter.buildRoute(context, "aweme://favorite?enter_from=trends_page&enter_method=click_favourite_hint&tab_name=music").open();
                                }
                                Lazy lazy = TrendsDetailMobUtils.LIZ;
                                TrendsDetailMobUtils.LJIIIZ("favorite_notice_click", "trends_page", "music", trendsDetailMusicCollectViewModel.Yk1());
                            }
                        });
                        trendsDetailMusicCollectViewModel.c = builder.build();
                    }
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
                    int screenWidth = ScreenUtils.getScreenWidth(context);
                    Integer orNull = ArraysKt___ArraysKt.getOrNull(iArr, 0);
                    if (orNull != null) {
                        iIntValue = orNull.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    int measuredWidth2 = (screenWidth - iIntValue) - (view.getMeasuredWidth() / 2);
                    DuxPopover duxPopover2 = trendsDetailMusicCollectViewModel.c;
                    if (duxPopover2 != null) {
                        measuredWidth = duxPopover2.getMeasuredWidth() / 2;
                    } else {
                        measuredWidth = 0;
                    }
                    int i = measuredWidth2 - measuredWidth;
                    if (i >= 0) {
                        DuxPopover duxPopover3 = trendsDetailMusicCollectViewModel.c;
                        if (duxPopover3 != null) {
                            duxPopover3.show(view, 80, true);
                        }
                    } else {
                        DuxPopover duxPopover4 = trendsDetailMusicCollectViewModel.c;
                        if (duxPopover4 != null) {
                            duxPopover4.show(view, 80, true, -i, i, 0);
                        }
                    }
                    Lazy lazy = TrendsDetailMobUtils.LIZ;
                    TrendsDetailMobUtils.LJIIIZ("favorite_notice_show", "trends_page", "music", trendsDetailMusicCollectViewModel.Yk1());
                    DuxPopover duxPopover5 = trendsDetailMusicCollectViewModel.c;
                    if (duxPopover5 != null) {
                        duxPopover5.setFocusable(true);
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(boolValueOf2, bool) && view != null) {
                trendsDetailMusicCollectViewModel.Zk1(TrendsDetailMusicCollectBubbleDismissEvent.Uncollected);
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
                if (iExternalService != null && (iInfoServiceInfoService = iExternalService.infoService()) != null && (iCreativeUIKitServiceUiKitService = iInfoServiceInfoService.uiKitService()) != null) {
                    Context context2 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    iCreativeUIKitServiceUiKitService.showToast(context2, R.string.__res_0x7f110fa2);
                }
            }
            if (Intrinsics.areEqual(((LinkedHashMap) trendsDetailMusicCollectViewModel.b).get(music2.getMid()), bool)) {
                pair = TuplesKt.to(MusicModel.CollectionType.COLLECTED, 1);
            } else {
                pair = TuplesKt.to(MusicModel.CollectionType.NOT_COLLECTED, 0);
            }
            MusicModel.CollectionType collectionType = (MusicModel.CollectionType) pair.getFirst();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            musicModelConvertToMusicModel.setCollectionType(collectionType);
            music2.setCollectStatus(iIntValue2);
            C1335550kkY c1335550kkY = new C1335550kkY(iIntValue2, musicModelConvertToMusicModel);
            c1335550kkY.LIZJ = "music_detail";
            EventBusWrapper.post(c1335550kkY);
        }
        Lazy lazy2 = TrendsDetailMobUtils.LIZ;
        TrendsDetail trendsDetail = ((TrendsDetailMusicCollectViewModel) aLambdaS1S0401100_28.l3).e;
        if (trendsDetail != null && (trendsInfos = trendsDetail.getTrendsInfos()) != null) {
            trendsInfo = (TrendsInfo) CollectionsKt___CollectionsKt.firstOrNull((List) trendsInfos);
        }
        TrendsDetailMobUtils.LJIILL(trendsInfo, aLambdaS1S0401100_28.j5 - System.currentTimeMillis(), 1, aLambdaS1S0401100_28.i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0401100_28(InterfaceC1335220kk1 interfaceC1335220kk1, TrendsDetailMusicCollectViewModel trendsDetailMusicCollectViewModel, Music music, View view, long j, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = interfaceC1335220kk1;
        this.l3 = trendsDetailMusicCollectViewModel;
        this.l2 = music;
        this.l0 = view;
        this.j5 = j;
        this.i4 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S0401100_28(InterfaceC1335220kk1 interfaceC1335220kk1, TrendsDetailMusicCollectViewModel trendsDetailMusicCollectViewModel, Music music, Context context, long j, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = interfaceC1335220kk1;
        this.l3 = trendsDetailMusicCollectViewModel;
        this.l2 = music;
        this.l0 = context;
        this.j5 = j;
        this.i4 = i;
    }
}

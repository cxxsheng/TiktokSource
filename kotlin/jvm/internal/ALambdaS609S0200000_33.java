package kotlin.jvm.internal;

import X.C09EG;
import X.C0YXE;
import X.C10JL;
import X.C1341050ktQ;
import X.C1668980tQL;
import X.C1669080tQV;
import X.C1669160tQd;
import X.C1673410tXU;
import X.C1685440tqt;
import X.C1686900ttF;
import X.C1688800twJ;
import X.C1688810twK;
import X.C1695010u6K;
import X.C1697900uAz;
import X.C1700260uEn;
import X.C1700270uEo;
import X.C19818112Zc;
import X.C2203401B5j;
import X.C952460amf;
import X.InterfaceC1673630tXq;
import X.InterfaceC1701220uGL;
import X.InterfaceC21510018zv;
import X.InterfaceC2373109Bm;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.SlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.FeedVideoSubLokiController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedPhotoSubLokiController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.async.AsyncFeedVideoSubLokiController;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeBaseComponent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.component.LandscapeGeneralSearchComponent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewpager.QDataChangeType;
import com.ss.android.ugc.aweme.kiwi.viewpager.QLoadingType;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePiPPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import com.ss.android.ugc.aweme.mix.service.IMixDataService;
import com.ss.android.ugc.aweme.mix.service.MixDataService;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.control.LandscapeSwitchPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.HorizontalInnerFlowLoadMore;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.ml.video.channel.inner.horizontal.LandscapeInnerFlowDataSource;
import com.ss.android.ugc.aweme.ml.video.channel.inner.manager.CacheType;
import com.ss.android.ugc.aweme.ml.video.channel.inner.manager.InnerCacheManager;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.landscape.LandscapePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.event.RouteType;
import com.ss.android.ugc.aweme.ml.video.channel.strategy.RecommendByPlayProgressStrategy;
import com.ss.android.ugc.aweme.o.pip.OIPiPService;
import com.ss.android.ugc.aweme.o.pip.OPiPService;
import com.ss.android.ugc.aweme.platform.collect.api.ICollectService;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import com.ss.android.ugc.aweme.platform.collect.func.CollectServiceImp;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectEventManager;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.CollectTabBatchManageFragment;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.FavTabBatchManageFragment;
import com.ss.android.ugc.aweme.service.IGeneralSearchDataService;
import com.ss.android.ugc.aweme.setting.ui.SettingPlayerManagerActivity;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes28.dex */
public class ALambdaS609S0200000_33 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS609S0200000_33(C1697900uAz c1697900uAz, C1700260uEn c1700260uEn, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1697900uAz;
        this.l0 = c1700260uEn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS609S0200000_33(Activity activity, OPiPService oPiPService, int i) {
        super(2);
        this.$t = i;
        this.l0 = activity;
        this.l1 = oPiPService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS609S0200000_33(Activity activity, SettingPlayerManagerActivity settingPlayerManagerActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = activity;
        this.l1 = settingPlayerManagerActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS609S0200000_33(Aweme aweme, LandscapeSwitchPresenter landscapeSwitchPresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = landscapeSwitchPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS609S0200000_33(Aweme aweme, LandscapePresenter landscapePresenter, int i) {
        super(2);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = landscapePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS609S0200000_33(LandscapeGeneralSearchComponent landscapeGeneralSearchComponent, C1688800twJ c1688800twJ, int i) {
        super(2);
        this.$t = i;
        this.l1 = landscapeGeneralSearchComponent;
        this.l0 = c1688800twJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS609S0200000_33(Function0 function0, Function0<Unit> function02, LandscapeBaseComponent landscapeBaseComponent) {
        super(2);
        this.$t = landscapeBaseComponent;
        this.l0 = function0;
        this.l1 = function02;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS609S0200000_33(AsyncFeedVideoSubLokiController asyncFeedVideoSubLokiController, InterfaceC21510018zv interfaceC21510018zv, int i) {
        super(2);
        this.$t = i;
        this.l1 = asyncFeedVideoSubLokiController;
        this.l0 = interfaceC21510018zv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS609S0200000_33(FeedVideoSubLokiController feedVideoSubLokiController, InterfaceC21510018zv interfaceC21510018zv, int i) {
        super(2);
        this.$t = i;
        this.l1 = feedVideoSubLokiController;
        this.l0 = interfaceC21510018zv;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS609S0200000_33 aLambdaS609S0200000_33, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C10JL viewModel = ((FavTabBatchManageFragment) aLambdaS609S0200000_33.l1).getViewModel();
        if (viewModel != null) {
            viewModel.aH((List) aLambdaS609S0200000_33.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS609S0200000_33 aLambdaS609S0200000_33, Object obj, Object obj2) {
        LandscapeListData landscapeListData = (LandscapeListData) obj;
        Intrinsics.checkNotNullParameter(landscapeListData, "landscapeListData");
        ((Function0) aLambdaS609S0200000_33.l0).invoke();
        ((LandscapeBaseComponent) aLambdaS609S0200000_33.l1).LJLL(landscapeListData, (Intent) obj2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS609S0200000_33(C1673410tXU c1673410tXU, InterfaceC21510018zv interfaceC21510018zv, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1673410tXU;
        this.l0 = interfaceC21510018zv;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS609S0200000_33 aLambdaS609S0200000_33, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        if (C1669160tQd.LIZ((Activity) aLambdaS609S0200000_33.l0)) {
            ((OPiPService) aLambdaS609S0200000_33.l1).LJ = true;
        } else {
            C1669080tQV.LJ("switch_on_fail", null);
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "跳转失败");
        }
        C1669080tQV.LJFF("open");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS609S0200000_33 aLambdaS609S0200000_33, Object obj, Object obj2) {
        SeriesFlowVM seriesFlowVM;
        Aweme model;
        int iIntValue = ((Number) obj).intValue();
        String key = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        C1695010u6K c1695010u6K = ((C1697900uAz) aLambdaS609S0200000_33.l1).LIZ;
        if (c1695010u6K != null && (seriesFlowVM = c1695010u6K.a) != null && (model = seriesFlowVM.Fl1(key)) != null) {
            C1700260uEn c1700260uEn = (C1700260uEn) aLambdaS609S0200000_33.l0;
            Object obj3 = c1700260uEn.LIZJ;
            long j = c1700260uEn.LIZLLL;
            boolean z = c1700260uEn.LJ;
            Intrinsics.checkNotNullParameter(model, "model");
            InterfaceC1701220uGL interfaceC1701220uGL = C1700270uEo.LIZ;
            if (interfaceC1701220uGL != null) {
                interfaceC1701220uGL.LJIIJ(model, iIntValue, obj3, j, z);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS609S0200000_33 aLambdaS609S0200000_33, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        if (C1669160tQd.LIZ((Activity) aLambdaS609S0200000_33.l0)) {
            ((SettingPlayerManagerActivity) aLambdaS609S0200000_33.l1).u = true;
        } else {
            C1668980tQL.LIZIZ("switch_on_fail");
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "跳转失败");
        }
        C1668980tQL.LIZJ("open");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS609S0200000_33(AsyncFeedPhotoSubLokiController asyncFeedPhotoSubLokiController, InterfaceC21510018zv interfaceC21510018zv, int i) {
        super(2);
        this.$t = i;
        this.l1 = asyncFeedPhotoSubLokiController;
        this.l0 = interfaceC21510018zv;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS609S0200000_33 aLambdaS609S0200000_33, Object obj, Object obj2) {
        AwemeRawAd awemeRawAdLIZIZ;
        String str = (String) obj2;
        if (!((Boolean) obj).booleanValue()) {
            InterfaceC1673630tXq interfaceC1673630tXqLIZ = ((C1673410tXU) aLambdaS609S0200000_33.l1).x.LIZ();
            if (interfaceC1673630tXqLIZ != null) {
                interfaceC1673630tXqLIZ.LIZ((InterfaceC21510018zv) aLambdaS609S0200000_33.l0);
            }
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Aweme aweme = ((C1673410tXU) aLambdaS609S0200000_33.l1).a.getAweme();
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow_fail", null);
            c19818112ZcLJ.LIZLLL("feed", "refer");
            c19818112ZcLJ.LIZJ(Boolean.TRUE, "is_loki");
            c19818112ZcLJ.LIZJ(((InterfaceC21510018zv) aLambdaS609S0200000_33.l0).LJIIIZ().getComponentId(), "loki_component_id");
            c19818112ZcLJ.LIZJ(((InterfaceC21510018zv) aLambdaS609S0200000_33.l0).LJIIIZ().getTemplateUrl(), "url");
            c19818112ZcLJ.LIZJ(str, "fail_reason");
            c19818112ZcLJ.LJIIIZ();
            ((InterfaceC21510018zv) aLambdaS609S0200000_33.l0).destroy();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS609S0200000_33 aLambdaS609S0200000_33, Object obj, Object obj2) {
        AwemeCollectEventManager awemeCollectEventManagerLIZ;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C10JL viewModel = ((CollectTabBatchManageFragment) aLambdaS609S0200000_33.l1).getViewModel();
        if (viewModel != null) {
            viewModel.aH((List) aLambdaS609S0200000_33.l0);
        }
        ICollectService iCollectServiceLIZJ = CollectServiceImp.LIZJ();
        if (iCollectServiceLIZJ != null && (awemeCollectEventManagerLIZ = iCollectServiceLIZJ.LIZ()) != null) {
            List list = (List) aLambdaS609S0200000_33.l0;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1341050ktQ((Aweme) it.next()));
            }
            awemeCollectEventManagerLIZ.LIZLLL(arrayList, ICollectEventManager.CollectEventReason.UN_COLLECT);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS609S0200000_33 aLambdaS609S0200000_33, Object obj, Object obj2) {
        AwemeRawAd awemeRawAdLIZIZ;
        String str = (String) obj2;
        if (!((Boolean) obj).booleanValue()) {
            InterfaceC1673630tXq interfaceC1673630tXqLIZ = ((AsyncFeedPhotoSubLokiController) aLambdaS609S0200000_33.l1).b.LIZ();
            if (interfaceC1673630tXqLIZ != null) {
                interfaceC1673630tXqLIZ.LIZ((InterfaceC21510018zv) aLambdaS609S0200000_33.l0);
            }
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Aweme aweme = ((AsyncFeedPhotoSubLokiController) aLambdaS609S0200000_33.l1).a.getAweme();
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow_fail", null);
            c19818112ZcLJ.LIZLLL("feed", "refer");
            c19818112ZcLJ.LIZJ(Boolean.TRUE, "is_loki");
            c19818112ZcLJ.LIZJ(((InterfaceC21510018zv) aLambdaS609S0200000_33.l0).LJIIIZ().getComponentId(), "loki_component_id");
            c19818112ZcLJ.LIZJ(((InterfaceC21510018zv) aLambdaS609S0200000_33.l0).LJIIIZ().getTemplateUrl(), "url");
            c19818112ZcLJ.LIZJ(str, "fail_reason");
            c19818112ZcLJ.LJIIIZ();
            ((InterfaceC21510018zv) aLambdaS609S0200000_33.l0).destroy();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS609S0200000_33 aLambdaS609S0200000_33, Object obj, Object obj2) {
        String searchKeyword;
        String searchId;
        IGeneralSearchDataService loadServiceByUser = (IGeneralSearchDataService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        FeedParam paramP = ((LandscapeGeneralSearchComponent) aLambdaS609S0200000_33.l1).a.getParamP();
        String searchParams = null;
        if (paramP != null) {
            searchKeyword = paramP.getSearchKeyword();
        } else {
            searchKeyword = null;
        }
        FeedParam paramP2 = ((LandscapeGeneralSearchComponent) aLambdaS609S0200000_33.l1).a.getParamP();
        if (paramP2 != null) {
            searchId = paramP2.getSearchId();
        } else {
            searchId = null;
        }
        FeedParam paramP3 = ((LandscapeGeneralSearchComponent) aLambdaS609S0200000_33.l1).a.getParamP();
        if (paramP3 != null) {
            searchParams = paramP3.getSearchParams();
        }
        ((C1688800twJ) aLambdaS609S0200000_33.l0).LJ(loadServiceByUser.createGeneralSearchDataSource(searchKeyword, searchId, searchParams));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS609S0200000_33 aLambdaS609S0200000_33, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        OIPiPService oIPiPServiceE0 = ((LandscapePiPPresenter) aLambdaS609S0200000_33.l1).e0();
        Bundle bundle = new Bundle();
        bundle.putString("close_type", "click");
        oIPiPServiceE0.LJIJJ(bundle);
        DuxToast.showText((Context) aLambdaS609S0200000_33.l0, "可在抖音「长按面板」开启小窗", 0);
        ((LandscapePiPPresenter) aLambdaS609S0200000_33.l1).d0().LJJIFFI();
        ((LandscapePiPPresenter) aLambdaS609S0200000_33.l1).d0().LJIIJ();
        ((LandscapePiPPresenter) aLambdaS609S0200000_33.l1).e0().LJJI(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS609S0200000_33 aLambdaS609S0200000_33, Object obj, Object obj2) {
        Serializable serializableExtra;
        HashMap map;
        String aid;
        int duration;
        Video video;
        LandscapeListData data = (LandscapeListData) obj;
        Intent intent = (Intent) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        String aid2 = null;
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("landscape_video_play_progress");
        } else {
            serializableExtra = null;
        }
        if ((serializableExtra instanceof HashMap) && (map = (HashMap) serializableExtra) != null) {
            Aweme aweme = (Aweme) aLambdaS609S0200000_33.l0;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            Float f = (Float) map.get(aid);
            if (f != null) {
                Aweme aweme2 = (Aweme) aLambdaS609S0200000_33.l0;
                f.floatValue();
                float fFloatValue = f.floatValue() / 100;
                if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                    duration = video.getDuration();
                } else {
                    duration = 0;
                }
                float f2 = fFloatValue * duration;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
                C1686900ttF.LIZIZ((int) f2, aid2);
            }
        }
        C2203401B5j.LIZIZ("landscape");
        C952460amf c952460amf = C952460amf.LIZ;
        Context context = ((LandscapeSwitchPresenter) aLambdaS609S0200000_33.l1).getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c952460amf.getClass();
        C952460amf.LIZ(context, "2");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS609S0200000_33(CollectTabBatchManageFragment collectTabBatchManageFragment, CollectTabBatchManageFragment collectTabBatchManageFragment2, List<? extends Aweme> list) {
        super(2);
        this.$t = list;
        this.l1 = collectTabBatchManageFragment;
        this.l0 = collectTabBatchManageFragment2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS609S0200000_33 aLambdaS609S0200000_33, Object obj, Object obj2) {
        AwemeRawAd awemeRawAdLIZIZ;
        String str = (String) obj2;
        if (!((Boolean) obj).booleanValue()) {
            InterfaceC1673630tXq interfaceC1673630tXqLIZ = ((FeedVideoSubLokiController) aLambdaS609S0200000_33.l1).x.LIZ();
            if (interfaceC1673630tXqLIZ != null) {
                interfaceC1673630tXqLIZ.LIZ((InterfaceC21510018zv) aLambdaS609S0200000_33.l0);
            }
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Aweme aweme = ((FeedVideoSubLokiController) aLambdaS609S0200000_33.l1).a.getAweme();
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow_fail", null);
            c19818112ZcLJ.LIZLLL("feed", "refer");
            c19818112ZcLJ.LIZJ(Boolean.TRUE, "is_loki");
            c19818112ZcLJ.LIZJ(((InterfaceC21510018zv) aLambdaS609S0200000_33.l0).LJIIIZ().getComponentId(), "loki_component_id");
            c19818112ZcLJ.LIZJ(((InterfaceC21510018zv) aLambdaS609S0200000_33.l0).LJIIIZ().getTemplateUrl(), "url");
            c19818112ZcLJ.LIZJ(str, "fail_reason");
            c19818112ZcLJ.LIZJ(Boolean.valueOf(SlideBackExperiment.LIZ(((FeedVideoSubLokiController) aLambdaS609S0200000_33.l1).a, true)), "is_scroll_back");
            c19818112ZcLJ.LIZJ(Boolean.valueOf(AdComponentDirectShowExperiment.LIZ(((FeedVideoSubLokiController) aLambdaS609S0200000_33.l1).a, true)), "is_direct_show");
            c19818112ZcLJ.LJIIIZ();
            ((InterfaceC21510018zv) aLambdaS609S0200000_33.l0).destroy();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS609S0200000_33 aLambdaS609S0200000_33, Object obj, Object obj2) {
        Serializable serializableExtra;
        HashMap map;
        String aid;
        Number numberValueOf;
        Video video;
        String aid2;
        LandscapeListData data = (LandscapeListData) obj;
        Intent intent = (Intent) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (intent != null) {
            serializableExtra = intent.getSerializableExtra("landscape_video_play_progress");
        } else {
            serializableExtra = null;
        }
        if ((serializableExtra instanceof HashMap) && (map = (HashMap) serializableExtra) != null) {
            Aweme aweme = (Aweme) aLambdaS609S0200000_33.l0;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            Float f = (Float) map.get(aid);
            if (f != null) {
                Aweme aweme2 = (Aweme) aLambdaS609S0200000_33.l0;
                f.floatValue();
                int duration = 0;
                if (FeedDescExternalKt.LJFF(f.floatValue()) == 100) {
                    numberValueOf = 0;
                } else {
                    float fFloatValue = f.floatValue() / 100;
                    if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                        duration = video.getDuration();
                    }
                    numberValueOf = Float.valueOf(fFloatValue * duration);
                }
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                C1686900ttF.LIZIZ(numberValueOf.intValue(), aid2);
            }
        }
        C2203401B5j.LIZIZ("landscape");
        ((LandscapePresenter) aLambdaS609S0200000_33.l1).getPageContext().M70(new C1685440tqt(RouteType.landscape, null), IDispatcher.EventType.NONE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS609S0200000_33 aLambdaS609S0200000_33, Object obj, Object obj2) {
        AwemeRawAd awemeRawAdLIZIZ;
        String str = (String) obj2;
        if (!((Boolean) obj).booleanValue()) {
            InterfaceC1673630tXq interfaceC1673630tXqLIZ = ((AsyncFeedVideoSubLokiController) aLambdaS609S0200000_33.l1).b.LIZ();
            if (interfaceC1673630tXqLIZ != null) {
                interfaceC1673630tXqLIZ.LIZ((InterfaceC21510018zv) aLambdaS609S0200000_33.l0);
            }
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Aweme aweme = ((AsyncFeedVideoSubLokiController) aLambdaS609S0200000_33.l1).a.getAweme();
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow_fail", null);
            c19818112ZcLJ.LIZLLL("feed", "refer");
            c19818112ZcLJ.LIZJ(Boolean.TRUE, "is_loki");
            c19818112ZcLJ.LIZJ(((InterfaceC21510018zv) aLambdaS609S0200000_33.l0).LJIIIZ().getComponentId(), "loki_component_id");
            c19818112ZcLJ.LIZJ(((InterfaceC21510018zv) aLambdaS609S0200000_33.l0).LJIIIZ().getTemplateUrl(), "url");
            c19818112ZcLJ.LIZJ(str, "fail_reason");
            c19818112ZcLJ.LIZJ(Boolean.valueOf(SlideBackExperiment.LIZ(((AsyncFeedVideoSubLokiController) aLambdaS609S0200000_33.l1).a, true)), "is_scroll_back");
            c19818112ZcLJ.LIZJ(Boolean.valueOf(AdComponentDirectShowExperiment.LIZ(((AsyncFeedVideoSubLokiController) aLambdaS609S0200000_33.l1).a, true)), "is_direct_show");
            c19818112ZcLJ.LJIIIZ();
            ((InterfaceC21510018zv) aLambdaS609S0200000_33.l0).destroy();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS609S0200000_33 aLambdaS609S0200000_33, Object obj, Object obj2) {
        long j;
        C09EG landscapeParams = (C09EG) obj;
        Aweme aweme = (Aweme) obj2;
        Intrinsics.checkNotNullParameter(landscapeParams, "landscapeParams");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LandscapeSwitchPresenter landscapeSwitchPresenter = (LandscapeSwitchPresenter) aLambdaS609S0200000_33.l1;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS609S0200000_33.l0;
        landscapeSwitchPresenter.getClass();
        C1688800twJ c1688800twJ = new C1688800twJ(landscapeParams);
        c1688800twJ.LIZIZ("landscape_enter_type", "click");
        c1688800twJ.LIZIZ("landscape_source_page", "homepage_mediumvideo");
        c1688800twJ.LIZIZ("ancestor_page", "homepage_mediumvideo");
        String aid = aweme.getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        c1688800twJ.LIZIZ("entrance_aweme_id", aid);
        String mixId = aweme.getMixId();
        Intrinsics.checkNotNullExpressionValue(mixId, "getMixId(...)");
        c1688800twJ.LIZIZ("mix_id", mixId);
        c1688800twJ.LIZJ("can_scroll", true);
        c1688800twJ.LIZ(0);
        String aid2 = aweme.getAid();
        if (aid2 != null) {
            str = aid2;
        }
        c1688800twJ.LIZIZ("feed_group_id", str);
        String authorUid = aweme.getAuthorUid();
        Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
        c1688800twJ.LIZIZ("feed_author_id", authorUid);
        c1688800twJ.LIZJ("from_channel_mix", true);
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(aweme);
        MixStruct mixInfo = aweme.getMixInfo();
        if (mixInfo != null) {
            IMixDataService iMixDataServiceLIZJ = MixDataService.LIZJ();
            String mixId2 = aweme.getMixId();
            Intrinsics.checkNotNullExpressionValue(mixId2, "getMixId(...)");
            MixStatisStruct mixStatisStruct = mixInfo.statis;
            if (mixStatisStruct != null) {
                j = mixStatisStruct.currentEpisode;
            } else {
                j = 1;
            }
            c1688800twJ.LJ(iMixDataServiceLIZJ.LIZ(mixId2, mixInfo, j, listListOf, null));
            return c1688800twJ.LIZLLL(new LandscapeListData(landscapeParams.LIZIZ.LIZJ, false, 0, listListOf, 24));
        }
        landscapeParams.LJFF = new C1688810twK(fragmentActivity, aweme);
        return landscapeParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS609S0200000_33 aLambdaS609S0200000_33, Object obj, Object obj2) {
        QArchLiveData<Integer> qArchLiveData;
        Integer value;
        C09EG landscapeParams = (C09EG) obj;
        final Aweme aweme = (Aweme) obj2;
        Intrinsics.checkNotNullParameter(landscapeParams, "landscapeParams");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LandscapeInnerFlowDataSource landscapeInnerFlowDataSource = new LandscapeInnerFlowDataSource(aweme);
        List<? extends Aweme> list = InnerCacheManager.LIZ;
        landscapeInnerFlowDataSource.LIZ = new LandscapeListData(false, false, 0, InnerCacheManager.LJ(CacheType.Horizontal, aweme), 24);
        landscapeParams.getClass();
        landscapeParams.LIZLLL = landscapeInnerFlowDataSource;
        FragmentBundleDataDelegateKt.put(landscapeParams.LJII, "enter_from", "homepage_mediumvideo_landscape_mode");
        Map<String, String> mapLJFF = MLVideoCommonMobExtentionsKt.LJFF(aweme, "homepage_mediumvideo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) mapLJFF;
        linkedHashMap.put("from_data_type", linkedHashMap2.get("data_type"));
        linkedHashMap.put("from_id", linkedHashMap2.get("id"));
        landscapeParams.LJII.putString("tracker_params", FormatExtensionKtKt.toJSONString(linkedHashMap));
        landscapeParams.LJ = new InterfaceC2373109Bm() { // from class: X.0uG2
            @Override // X.InterfaceC2373109Bm
            public final void LIZ(QLoadingType type) {
                Intrinsics.checkNotNullParameter(type, "type");
            }

            @Override // X.InterfaceC2373109Bm
            public final void LIZLLL(QLoadingType type) {
                Intrinsics.checkNotNullParameter(type, "type");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2373109Bm
            public final List<C0YX2> LIZJ(QDataChangeType type, List<? extends C0YX2> newList, List<? extends C0YX2> oldList) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(newList, "newList");
                Intrinsics.checkNotNullParameter(oldList, "oldList");
                return newList;
            }

            @Override // X.InterfaceC2373109Bm
            public final void LIZIZ(LandscapeFeedItem from, LandscapeFeedItem to, Bundle extra) throws NumberFormatException {
                String aid;
                Intrinsics.checkNotNullParameter(from, "from");
                Intrinsics.checkNotNullParameter(to, "to");
                Intrinsics.checkNotNullParameter(extra, "extra");
                Aweme landscapeAweme = to.getLandscapeAweme();
                if (landscapeAweme != null) {
                    List<? extends Aweme> list2 = InnerCacheManager.LIZ;
                    InnerCacheManager.LIZJ(CacheType.Horizontal, landscapeAweme);
                }
                float f = extra.getFloat("video_progress");
                Aweme landscapeAweme2 = from.getLandscapeAweme();
                String aid2 = null;
                if (landscapeAweme2 != null) {
                    aid = landscapeAweme2.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, aweme.getAid())) {
                    CoroutineScope coroutineScope = RecommendByPlayProgressStrategy.LIZ;
                    Aweme landscapeAweme3 = from.getLandscapeAweme();
                    if (landscapeAweme3 != null) {
                        aid2 = landscapeAweme3.getAid();
                    }
                    RecommendByPlayProgressStrategy.LIZLLL(f / 100.0f, aid2);
                    return;
                }
                CoroutineScope coroutineScope2 = RecommendByPlayProgressStrategy.LIZ;
                Aweme landscapeAweme4 = from.getLandscapeAweme();
                if (landscapeAweme4 != null) {
                    aid2 = landscapeAweme4.getAid();
                }
                RecommendByPlayProgressStrategy.LIZJ(f / 100.0f, aid2);
            }
        };
        LandscapeSwitchPresenter landscapeSwitchPresenter = (LandscapeSwitchPresenter) aLambdaS609S0200000_33.l1;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS609S0200000_33.l0;
        landscapeSwitchPresenter.getClass();
        landscapeParams.LJII.putString("landscape_enter_type", "click");
        landscapeParams.LJII.putString("landscape_source_page", "homepage_mediumvideo");
        landscapeParams.LJII.putString("ancestor_page", "homepage_mediumvideo");
        Bundle bundle = landscapeParams.LJII;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        bundle.putString("entrance_aweme_id", aid);
        if (((Boolean) HorizontalInnerFlowLoadMore.LIZ.getValue()).booleanValue()) {
            landscapeParams.LJII.putBoolean("can_scroll", true);
        }
        C0YXE c0yxe = (C0YXE) landscapeSwitchPresenter.d.getValue();
        if (c0yxe != null && (qArchLiveData = c0yxe.i) != null && (value = qArchLiveData.getValue()) != null) {
            landscapeParams.LJII.putInt("show_order", value.intValue());
        }
        landscapeParams.LJII.putInt("landscape_play_mode", 0);
        landscapeParams.LJFF = new C1688810twK(fragmentActivity, aweme);
        return landscapeParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS609S0200000_33(LandscapeSwitchPresenter landscapeSwitchPresenter, FragmentActivity fragmentActivity, int i) {
        super(2);
        this.$t = i;
        this.l1 = landscapeSwitchPresenter;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS609S0200000_33(LandscapePiPPresenter landscapePiPPresenter, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = landscapePiPPresenter;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS609S0200000_33(FavTabBatchManageFragment favTabBatchManageFragment, FavTabBatchManageFragment favTabBatchManageFragment2, List<? extends Aweme> list) {
        super(2);
        this.$t = list;
        this.l1 = favTabBatchManageFragment;
        this.l0 = favTabBatchManageFragment2;
    }
}

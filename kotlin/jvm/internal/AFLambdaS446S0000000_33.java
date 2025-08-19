package kotlin.jvm.internal;

import X.AbstractC1663820tI1;
import X.AbstractC1673700tXx;
import X.AbstractC1681620tkj;
import X.C03B7;
import X.C09EG;
import X.C1170670gSc;
import X.C1218010hgy;
import X.C1224800hrv;
import X.C1230240i0h;
import X.C1300930jqi;
import X.C1444505eK;
import X.C146D;
import X.C14BU;
import X.C1668970tQK;
import X.C1668980tQL;
import X.C1669080tQV;
import X.C1672450tVw;
import X.C1673410tXU;
import X.C1673560tXj;
import X.C1675280taV;
import X.C1675300taX;
import X.C1676310tcA;
import X.C1680550tj0;
import X.C1689430txK;
import X.C1689520txT;
import X.C1689540txV;
import X.C1697250u9w;
import X.C1BGI;
import X.C21629519e6;
import X.C2203401B5j;
import X.C2227308hI;
import X.C3113012m;
import X.C786302vS;
import X.C934170aJA;
import X.InterfaceC1067450dm8;
import X.InterfaceC1659530tB6;
import X.InterfaceC1663700tHp;
import X.InterfaceC1673490tXc;
import X.ViewOnClickListenerC1217904is;
import X.ViewOnClickListenerC1218004it;
import X.ViewOnClickListenerC1218104iu;
import Y.ACListenerS18S0200000_4;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.event.SkuPanelOnCreateEvent;
import com.bytedance.android.ec.model.event.SkuPanelOnDestroyEvent;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectCardClickEvent;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectPlayCloudGameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.SubscribeStatus;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.preloader.HorizonPreloadManagerImpl;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bigcard.mate.singleuser.MateSingleUserPagerViewV2;
import com.ss.android.ugc.aweme.bigcard.pagerview.FeedRecommendSingleUserPagerView;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.AnchorSubLokiController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.FeedVideoSubLokiController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.TopViewCommonSubLokiController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.TopViewSubLokiController;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.contact.ui.FeedContactPermissionCardPagerView;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateRefreshMessage;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.natives.view.builder.AlienCardUnsubscribePanelBuilder;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardClickEventType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.hubble.feed.ab.DoubleDualEnterDetailAnimUseV2;
import com.ss.android.ugc.aweme.hubble.feed.utils.C2MiddlePageRounterKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardViewModel;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.poi.event.GoodsDialogState;
import com.ss.android.ugc.aweme.poi.event.PoiState;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.FeedCardActionButtonInfo;
import com.ss.ugc.aweme.FeedCardLynxConfig;
import com.ss.ugc.aweme.FeedCardSubscribeConfig;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public class AFLambdaS446S0000000_33 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(49);
    public final int $t;

    public static AFLambdaS446S0000000_33 get$arr$(int i) {
        AFLambdaS446S0000000_33 aFLambdaS446S0000000_33 = (AFLambdaS446S0000000_33) arr$.get(i);
        if (aFLambdaS446S0000000_33 != null) {
            return aFLambdaS446S0000000_33;
        }
        arr$.compareAndSet(i, null, new AFLambdaS446S0000000_33(i));
        return (AFLambdaS446S0000000_33) arr$.get(i);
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
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS446S0000000_33(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        C1675280taV manager = (C1675280taV) obj2;
        Intrinsics.checkNotNullParameter(manager, "manager");
        C1680550tj0.LJIIIIZZ(manager);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        LightenImageRequestBuilder lightenBuilder = (LightenImageRequestBuilder) obj;
        Intrinsics.checkNotNullParameter(lightenBuilder, "lightenBuilder");
        lightenBuilder.callerId("comment_feed_image");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((AlienCardTemplateRefreshMessage) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Aweme) obj2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        C09EG landscapeParams = (C09EG) obj;
        Aweme aweme = (Aweme) obj2;
        Intrinsics.checkNotNullParameter(landscapeParams, "landscapeParams");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return landscapeParams;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        C1675280taV manager = (C1675280taV) obj2;
        Intrinsics.checkNotNullParameter(manager, "manager");
        C1676310tcA.LJIJJ(manager);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        return new C1697250u9w((String) obj, (EnterData) obj2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        String aid;
        Aweme aweme;
        VideoItemParams videoItemParams = (VideoItemParams) obj;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        C1680550tj0.LIZ(DirectCardClickEvent.ENTER_GAME_BUTTON, aid);
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        return new C1673560tXj(provider, lokiProvider);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (!C21629519e6.LJJJIL(provider.getAweme())) {
            return new FeedVideoSubLokiController(provider, lokiProvider);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (C21629519e6.LJJJIL(provider.getAweme())) {
            return new C1673410tXU(provider, lokiProvider);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (CommonAdDataBaseUtils.LJJJ(provider.getAweme())) {
            return new TopViewCommonSubLokiController(provider, lokiProvider);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (CommonAdDataBaseUtils.LJJJZ(provider.getAweme())) {
            return new TopViewSubLokiController(provider, lokiProvider);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        final C146D provider = (C146D) obj;
        final InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        return new AbstractC1673700tXx(provider, lokiProvider) { // from class: X.0tfV
            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJIJLIJ() {
                EventBusWrapper.register(this);
            }

            @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
            public final void LJJJJL() {
                EventBusWrapper.unregister(this);
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void skuPanelOnCreate(SkuPanelOnCreateEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                C787810Uoa.LIZJ(hashCode(), ConvertPageType.SKU_PAGE);
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void skuPanelOnDestroy(SkuPanelOnDestroyEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                C787810Uoa.LJ(hashCode(), ConvertPageType.SKU_PAGE);
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onGoodsDetailHalfContainerStateChanged(C980950bWc event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.LIZIZ == GoodsDialogState.CLOSE) {
                    C787810Uoa.LJ(hashCode(), ConvertPageType.GOODS_DETAIL_PAGE);
                } else {
                    C787810Uoa.LIZJ(hashCode(), ConvertPageType.GOODS_DETAIL_PAGE);
                }
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onPoiHalfContainerStateChanged(C995430bty event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.LIZ == PoiState.CLOSE) {
                    C787810Uoa.LJ(hashCode(), ConvertPageType.POI_PAGE);
                } else {
                    C787810Uoa.LIZJ(hashCode(), ConvertPageType.POI_PAGE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(provider, lokiProvider);
                Intrinsics.checkNotNullParameter(provider, "provider");
                Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        Context context = (Context) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            str = "homepage_hot";
        }
        return new FeedContactPermissionCardPagerView(context, str);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        C1675280taV manager = (C1675280taV) obj2;
        Intrinsics.checkNotNullParameter(manager, "manager");
        C1675280taV.LIZJ(manager, -1471402, null, true, 6);
        C1675280taV.LIZJ(manager, -8567258, null, false, 6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        C1668970tQK.LJII("close");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        return Integer.valueOf(((AbstractC1681620tkj) obj2).LIZLLL() - ((AbstractC1681620tkj) obj).LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        C1689520txT providerConfig = (C1689520txT) obj;
        DClientConfig it = (DClientConfig) obj2;
        Intrinsics.checkNotNullParameter(providerConfig, "$this$providerConfig");
        Intrinsics.checkNotNullParameter(it, "it");
        providerConfig.LIZ(AFLambdaS391S0000000_33.get$arr$(136));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        C1689520txT providerConfig = (C1689520txT) obj;
        DClientConfig it = (DClientConfig) obj2;
        Intrinsics.checkNotNullParameter(providerConfig, "$this$providerConfig");
        Intrinsics.checkNotNullParameter(it, "it");
        providerConfig.LIZ(AFLambdaS391S0000000_33.get$arr$(139));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        Object holder = (HorizonPagerAdapter.Holder) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ViewPager.OnPageChangeListener) {
            ((ViewPager.OnPageChangeListener) holder).onPageScrollStateChanged(iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        LightenImageRequestBuilder builder = (LightenImageRequestBuilder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        boolean z = C3113012m.LIZ;
        if (C3113012m.LIZ) {
            builder.LJJJJJL = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        QLiveData<AlienCardClickEventType> qLiveData;
        FeedDirectPlayCardViewModel feedDirectPlayCardViewModelLJIIL = C1676310tcA.LJIIL();
        if (feedDirectPlayCardViewModelLJIIL != null && (qLiveData = feedDirectPlayCardViewModelLJIIL.b) != null) {
            qLiveData.postValue(AlienCardClickEventType.COMMON_ENTER_BUTTON);
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        Aweme aweme;
        int iIntValue = ((Number) obj2).intValue();
        if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null) {
            C1689430txK.LIZJ(iIntValue, aweme, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        User user;
        int iIntValue = ((Number) obj2).intValue();
        if ((obj instanceof User) && (user = (User) obj) != null) {
            C1689430txK.LIZ(iIntValue, String.valueOf(user.getUid()), false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        User user;
        int iIntValue = ((Number) obj2).intValue();
        if ((obj instanceof User) && (user = (User) obj) != null) {
            C1689430txK.LIZ(iIntValue, String.valueOf(user.getUid()), false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        Object holder = (HorizonPagerAdapter.Holder) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ViewPager.OnPageChangeListener) {
            ((ViewPager.OnPageChangeListener) holder).onPageSelected(iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        Object holder = (HorizonPagerAdapter.Holder) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof InterfaceC1663700tHp) {
            ((InterfaceC1663700tHp) holder).LIZLLL(zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        final HorizonStruct data = (HorizonStruct) obj;
        final HorizonParams params = (HorizonParams) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(params, "params");
        return new AbstractC1663820tI1(data, params) { // from class: X.0tHu
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(data, params);
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.AbstractC1663820tI1
            public final void LIZ(Context context, final C1664020tIL listener) {
                Object objLIZ;
                Intrinsics.checkNotNullParameter(listener, "listener");
                Function2<? super LightenImageRequestBuilder, Object, Unit> function2 = null;
                if (context == null) {
                    new IllegalStateException("Context should not be null, please set activity or fragment in HorizonParams");
                    listener.onFailed();
                    return;
                }
                InterfaceC1663940tID photoModel = this.LIZ.getPhotoModel();
                if (photoModel != null && (objLIZ = photoModel.LIZ()) != null) {
                    C1663810tI0 c1663810tI0 = new C1663810tI0();
                    C1663770tHw c1663770tHw = c1663810tI0.LIZ;
                    c1663770tHw.LIZ = context;
                    c1663770tHw.LIZIZ = objLIZ;
                    c1663810tI0.LIZ.LIZLLL = this.LIZIZ.LIZIZ().LJJIJL.LJFF;
                    c1663810tI0.LIZ.LJII = new DummyImageLoadListener() { // from class: X.0tI3
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            listener.onComplete();
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            listener.onFailed();
                        }

                        @Override // com.bytedance.lighten.core.listener.DummyImageLoadListener, com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onProgress(float f) {
                            listener.LIZ();
                        }
                    };
                    C1664010tIK c1664010tIK = this.LIZIZ.LIZIZ().LJJIJIIJI;
                    if (c1664010tIK != null) {
                        function2 = c1664010tIK.LJI;
                    }
                    c1663810tI0.LIZ(function2);
                    c1663810tI0.LIZ(new ALambdaS970S0100000_33(this, 3));
                    c1663810tI0.LIZ(this.LIZIZ.LIZIZ().LJJIJL.LJIIIIZZ);
                    C1663770tHw c1663770tHw2 = c1663810tI0.LIZ;
                    if (c1663770tHw2 == null) {
                        return;
                    }
                    C1663760tHv.LIZJ(c1663770tHw2);
                    return;
                }
                new IllegalStateException("PhotoModel is null");
                listener.onFailed();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        final HorizonStruct data = (HorizonStruct) obj;
        final HorizonParams params = (HorizonParams) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(params, "params");
        return new AbstractC1663820tI1(data, params) { // from class: X.0tHt
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(data, params);
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.AbstractC1663820tI1
            public final void LIZ(Context context, final C1664020tIL listener) {
                Object objLIZIZ;
                Intrinsics.checkNotNullParameter(listener, "listener");
                if (context == null) {
                    new IllegalStateException("Context should not be null, please set activity or fragment in HorizonParams");
                    listener.onFailed();
                    return;
                }
                InterfaceC1662160tFL videoModel = this.LIZ.getVideoModel();
                InterfaceC20076613aD interfaceC20076613aDLIZ = null;
                if (videoModel != null) {
                    objLIZIZ = videoModel.LIZIZ();
                } else {
                    objLIZIZ = null;
                }
                InterfaceC1662160tFL videoModel2 = this.LIZ.getVideoModel();
                if (videoModel2 != null) {
                    interfaceC20076613aDLIZ = videoModel2.LIZ();
                }
                if (objLIZIZ == null) {
                    if (interfaceC20076613aDLIZ == null) {
                        new IllegalStateException("CoverModel is null");
                        listener.onFailed();
                        return;
                    }
                } else {
                    C1663810tI0 c1663810tI0 = new C1663810tI0();
                    C1663770tHw c1663770tHw = c1663810tI0.LIZ;
                    c1663770tHw.LIZ = context;
                    c1663770tHw.LIZIZ = objLIZIZ;
                    c1663770tHw.LIZLLL = Bitmap.Config.ARGB_8888;
                    c1663810tI0.LIZ(this.LIZIZ.LIZIZ().LJJIJL.LJIIIIZZ);
                    DummyImageLoadListener dummyImageLoadListener = new DummyImageLoadListener() { // from class: X.0tI2
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                        }

                        @Override // com.bytedance.lighten.core.listener.DummyImageLoadListener, com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onProgress(float f) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            listener.onFailed();
                        }
                    };
                    C1663770tHw c1663770tHw2 = c1663810tI0.LIZ;
                    c1663770tHw2.LJII = dummyImageLoadListener;
                    C1663760tHv.LIZJ(c1663770tHw2);
                }
                C1664010tIK c1664010tIK = this.LIZIZ.LIZIZ().LJJIJIIJI;
                if (c1664010tIK != null) {
                    int i = c1664010tIK.LIZLLL;
                    if (interfaceC20076613aDLIZ != null && i > 0) {
                        InterfaceC20056613Sv interfaceC20056613SvLIZ = C01VX.LIZ();
                        Intrinsics.checkNotNullExpressionValue(interfaceC20056613SvLIZ, "ISimKitService.get()");
                        interfaceC20056613SvLIZ.getPreLoader().preload(CollectionsKt__CollectionsKt.mutableListOf(interfaceC20076613aDLIZ), i);
                    }
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        HorizonParams params = (HorizonParams) obj;
        List preloadProviders = (List) obj2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(preloadProviders, "preloadProviders");
        return new HorizonPreloadManagerImpl(params, preloadProviders);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        Context context = (Context) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C786302vS.LIZ()) {
            if (str == null) {
                str = "homepage_hot";
            }
            return new MateSingleUserPagerViewV2(context, str);
        }
        return new FeedRecommendSingleUserPagerView(context, "homepage_hot", false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        C146D provider = (C146D) obj;
        InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (C14BU.LIZ(provider.getAweme(), provider.getEventType()) != null) {
            return new AnchorSubLokiController(provider, lokiProvider);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        final C146D provider = (C146D) obj;
        final InterfaceC1673490tXc lokiProvider = (InterfaceC1673490tXc) obj2;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        if (C14BU.LIZIZ(provider.getAweme()) != null && (!r0.isEmpty())) {
            return new AbstractC1673700tXx(provider, lokiProvider) { // from class: X.0tXW
                @Override // X.AbstractC1673700tXx
                public final void LJJLIIIJILLIZJL(InterfaceC21510018zv lokiComponent) {
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                }

                @Override // X.AbstractC1673700tXx
                public final boolean LJJLIIIJJIZ(InterfaceC21510018zv lokiComponent) {
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    Map<String, Object> hostData = lokiComponent.LJIIIZ().getHostData();
                    if (hostData != null && Intrinsics.areEqual(hostData.get("is_universal_effect"), Boolean.TRUE)) {
                        return true;
                    }
                    return false;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(provider, lokiProvider);
                    Intrinsics.checkNotNullParameter(provider, "provider");
                    Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
                }

                @Override // X.AbstractC1673700tXx
                public final void LJJLI(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    Intrinsics.checkNotNullParameter(error, "error");
                    super.LJJLI(lokiComponent, error);
                }
            };
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        String aid;
        GameInfo gameInfo;
        Aweme aweme;
        VideoItemParams videoItemParams = (VideoItemParams) obj;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        DirectPlayCloudGameInfo directPlayCloudGameInfoLIZIZ = C1680550tj0.LIZIZ(aid);
        if (directPlayCloudGameInfoLIZIZ != null && (gameInfo = directPlayCloudGameInfoLIZIZ.getGameInfo()) != null && gameInfo.getSubscribeStatus() == SubscribeStatus.SUBSCRIBED.getValue()) {
            C1680550tj0.LIZ(DirectCardClickEvent.UNSUBSCRIBE, aid);
        } else {
            C1680550tj0.LIZ(DirectCardClickEvent.DISLIKE, aid);
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Context contextP;
        String str;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardLynxConfig feedCardLynxConfig;
        FeedCardActionButtonInfo feedCardActionButtonInfo;
        VideoItemParams videoItemParams = (VideoItemParams) obj;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (contextP = interfaceC1659530tB6.getContextP()) != null) {
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardLynxConfig = feedCardTemplateInfo.lynxConfig) != null && (feedCardActionButtonInfo = feedCardLynxConfig.actionButton) != null) {
                str = feedCardActionButtonInfo.schema;
            } else {
                str = null;
            }
            SmartRouter.buildRoute(contextP, str).open();
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        C1689520txT providerConfig = (C1689520txT) obj;
        DClientConfig it = (DClientConfig) obj2;
        Intrinsics.checkNotNullParameter(providerConfig, "$this$providerConfig");
        Intrinsics.checkNotNullParameter(it, "it");
        ALambdaS917S0100000_33 aLambdaS917S0100000_33 = new ALambdaS917S0100000_33(it, 309);
        providerConfig.getClass();
        List<C1689540txV> list = providerConfig.LIZ;
        C1689540txV c1689540txV = new C1689540txV();
        aLambdaS917S0100000_33.invoke(c1689540txV);
        ((ArrayList) list).add(c1689540txV);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        User user;
        int iIntValue = ((Number) obj2).intValue();
        if ((obj instanceof User) && (user = (User) obj) != null) {
            C1689430txK.LIZ(iIntValue, String.valueOf(user.getUid()), true);
            C2203401B5j.LJ(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        User user;
        int iIntValue = ((Number) obj2).intValue();
        if ((obj instanceof User) && (user = (User) obj) != null) {
            C1689430txK.LIZ(iIntValue, String.valueOf(user.getUid()), true);
            C2203401B5j.LJ(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        Activity activity = (Activity) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Nita.INSTANCE.getClass();
        int iLIZIZ = 1 - Nita.LIZIZ("comment_page", R.layout.__res_0x7f0d0443, null);
        C1672450tVw c1672450tVw = new C1672450tVw("comment_page", C1BGI.LIZ(C1300930jqi.LIZ), NitaSchdulerType.AT_ONCE);
        c1672450tVw.b = activity;
        c1672450tVw.c = iLIZIZ;
        c1672450tVw.LIZIZ(R.layout.__res_0x7f0d0443);
        c1672450tVw.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        Activity activity = (Activity) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Nita.INSTANCE.getClass();
        int iLIZIZ = 1 - Nita.LIZIZ("comment_list", R.layout.__res_0x7f0d0442, null);
        C1672450tVw c1672450tVw = new C1672450tVw("comment_list", C1BGI.LIZ(C934170aJA.LIZ), NitaSchdulerType.AT_ONCE);
        c1672450tVw.b = activity;
        c1672450tVw.c = iLIZIZ;
        c1672450tVw.LIZIZ(R.layout.__res_0x7f0d0442);
        c1672450tVw.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        Activity activity = (Activity) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Nita.INSTANCE.getClass();
        int iLIZIZ = 1 - Nita.LIZIZ("comment_list_input_bar", R.layout.__res_0x7f0d0414, null);
        C1672450tVw c1672450tVw = new C1672450tVw("comment_list_input_bar", C1BGI.LIZ(C934170aJA.LIZ), NitaSchdulerType.AT_ONCE);
        c1672450tVw.b = activity;
        c1672450tVw.c = iLIZIZ;
        c1672450tVw.LIZIZ(R.layout.__res_0x7f0d0414);
        c1672450tVw.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        Activity activity = (Activity) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Nita.INSTANCE.getClass();
        int iLIZIZ = iIntValue - Nita.LIZIZ("comment_item_first", R.layout.__res_0x7f0d0461, null);
        C1672450tVw c1672450tVw = new C1672450tVw("comment_item_first", C1BGI.LIZ(C1300930jqi.LIZ), NitaSchdulerType.AT_ONCE);
        c1672450tVw.b = activity;
        c1672450tVw.c = iLIZIZ;
        c1672450tVw.LIZIZ(R.layout.__res_0x7f0d0461);
        c1672450tVw.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        C1669080tQV.LJ("switch_on_fail", null);
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "后台小窗播放开启失败");
        C1669080tQV.LJFF("close");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        C1668980tQL.LIZIZ("switch_on_fail");
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), "后台小窗播放开启失败");
        C1668980tQL.LIZJ("close");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        Fragment fragmentP;
        FragmentManager childFragmentManager;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardSubscribeConfig feedCardSubscribeConfig;
        VideoItemParams videoItemParams = (VideoItemParams) obj;
        if (videoItemParams != null) {
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardSubscribeConfig = feedCardTemplateInfo.subscribeCardConfig) != null && !feedCardSubscribeConfig.isUserSubscribed) {
                return Boolean.FALSE;
            }
            InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
            if (interfaceC1659530tB6 != null && (fragmentP = interfaceC1659530tB6.getFragmentP()) != null && (childFragmentManager = fragmentP.getChildFragmentManager()) != null) {
                AlienCardUnsubscribePanelBuilder alienCardUnsubscribePanelBuilder = new AlienCardUnsubscribePanelBuilder(videoItemParams.getAweme(), videoItemParams.getEventType());
                alienCardUnsubscribePanelBuilder.LIZJ = "是否取消订阅";
                alienCardUnsubscribePanelBuilder.LIZLLL = new ALambdaS970S0100000_33(videoItemParams, 28);
                ViewOnClickListenerC1218104iu listener = new View.OnClickListener() { // from class: X.04iu
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1218104iu.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1218104iu viewOnClickListenerC1218104iu, View view) {
                        String simpleName;
                        viewOnClickListenerC1218104iu.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1218104iu.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.tes.InHouseTestSubscribeFactory$getDislikeConfig$4$1$1$2", "com_ss_android_ugc_aweme_feed_alien_card_template_test_InHouseTestSubscribeFactory$getDislikeConfig$4$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(listener, "listener");
                alienCardUnsubscribePanelBuilder.LJ = new ACListenerS18S0200000_4(alienCardUnsubscribePanelBuilder, listener, 134);
                alienCardUnsubscribePanelBuilder.LIZ().show(childFragmentManager, "IHSubscribeFactory");
            }
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        SlidesDetailParamsProxy.Builder photoRouteConfig = (SlidesDetailParamsProxy.Builder) obj;
        final C2CardContext it = (C2CardContext) obj2;
        Intrinsics.checkNotNullParameter(photoRouteConfig, "$this$photoRouteConfig");
        Intrinsics.checkNotNullParameter(it, "it");
        Bundle bundle = photoRouteConfig.LIZ;
        SlidesDetailParamsProxy.Companion.getClass();
        bundle.putString(SlidesDetailParamsProxy.intentKeys[0], "search_middle_page");
        if (!((Boolean) DoubleDualEnterDetailAnimUseV2.LIZ.getValue()).booleanValue()) {
            photoRouteConfig.LJIILJJIL(1);
        } else {
            photoRouteConfig.LJIILJJIL(2);
        }
        photoRouteConfig.LJIILIIL(new InterfaceC1067450dm8() { // from class: com.ss.android.ugc.aweme.hubble.feed.C2ConfigForMiddlePageKt$c2HubbleComposerForMiddlePage$1$2$17$1$1
            @Override // X.InterfaceC1067450dm8
            public final ITrackContext mh() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 parentTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 referrerTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
            public final void w9(C03B7 params) {
                String previousPage;
                String shareUrl;
                Object obj3;
                Intrinsics.checkNotNullParameter(params, "params");
                SearchEnterParam searchEnterParamLIZJ = C1230240i0h.LIZJ(it.c.getFragment().getActivity());
                if (searchEnterParamLIZJ == null || (previousPage = searchEnterParamLIZJ.getPreviousPage()) == null) {
                    previousPage = "deeplink";
                }
                String str = C1224800hrv.LIZLLL;
                int iLIZ = it.LIZ();
                String strLIZJ = C2MiddlePageRounterKt.LIZJ(it.j);
                Aweme aweme = it.l;
                String str2 = "";
                if (aweme == null || (shareUrl = aweme.getShareUrl()) == null) {
                    shareUrl = "";
                }
                String str3 = C1224800hrv.LJ;
                if (str3 != null) {
                    str2 = str3;
                }
                C1218010hgy c1218010hgy = new C1218010hgy("search_middle_page", "first", str, Integer.valueOf(iLIZ), strLIZJ, str2, shareUrl, previousPage, new C1170670gSc(LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(394))).toString());
                params.LIZJ(C1230240i0h.LIZIZ(it.l), "search_dual_params", false, "default");
                String json = GsonProtectorUtils.toJson(new Gson(), c1218010hgy);
                json.toString();
                params.LIZJ(json, "search_params", false, "default");
                Aweme aweme2 = it.l;
                if (aweme2 != null && StringUtilsKt.isNonNullOrEmpty(aweme2.getAid()) && Intrinsics.areEqual(aweme2.getAid(), aweme2.getAid())) {
                    obj3 = ProfileManager.VERSION;
                } else {
                    obj3 = "0";
                }
                params.LIZJ(obj3, "is_outer", false, "default");
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        Activity activity = (Activity) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Nita nita = Nita.INSTANCE;
        C1300930jqi c1300930jqi = C1300930jqi.LIZ;
        NitaSchdulerType nitaSchdulerType = NitaSchdulerType.AT_ONCE;
        nita.getClass();
        C1672450tVw c1672450tVw = new C1672450tVw("comment_item_status", c1300930jqi, nitaSchdulerType);
        c1672450tVw.b = activity;
        c1672450tVw.c = iIntValue;
        c1672450tVw.LIZIZ(R.layout.__res_0x7f0d0441);
        c1672450tVw.LIZIZ(R.layout.__res_0x7f0d0423);
        c1672450tVw.LIZIZ(R.layout.__res_0x7f0d0422);
        c1672450tVw.LIZIZ(R.layout.__res_0x7f0d040e);
        c1672450tVw.LIZIZ(R.layout.__res_0x7f0d048c);
        c1672450tVw.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS446S0000000_33 aFLambdaS446S0000000_33, Object obj, Object obj2) {
        boolean z;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Context contextP;
        float f;
        Fragment fragmentP;
        FragmentManager childFragmentManager;
        ViewGroup.LayoutParams layoutParams;
        Video video;
        Video video2;
        UrlModel originCover;
        Integer width;
        Video video3;
        UrlModel originCover2;
        Integer height;
        Context contextP2;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardLynxConfig feedCardLynxConfig;
        FeedCardActionButtonInfo feedCardActionButtonInfo;
        FeedEventCardInfo feedEventCardInfo2;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        FeedCardSubscribeConfig feedCardSubscribeConfig;
        VideoItemParams videoItemParams = (VideoItemParams) obj;
        if (videoItemParams != null) {
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null && (feedEventCardInfo2 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo2 = feedEventCardInfo2.feedCardTemplate) != null && (feedCardSubscribeConfig = feedCardTemplateInfo2.subscribeCardConfig) != null && feedCardSubscribeConfig.isUserSubscribed) {
                z = true;
            } else {
                z = false;
            }
            UrlModel originCover3 = null;
            str = null;
            str = null;
            str = null;
            str = null;
            String str = null;
            originCover3 = null;
            if (z) {
                InterfaceC1659530tB6 interfaceC1659530tB62 = videoItemParams.mFeedContext;
                if (interfaceC1659530tB62 != null && (contextP2 = interfaceC1659530tB62.getContextP()) != null) {
                    Aweme aweme2 = videoItemParams.getAweme();
                    if (aweme2 != null && (feedEventCardInfo = aweme2.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardLynxConfig = feedCardTemplateInfo.lynxConfig) != null && (feedCardActionButtonInfo = feedCardLynxConfig.actionButton) != null) {
                        str = feedCardActionButtonInfo.schema;
                    }
                    SmartRouter.buildRoute(contextP2, str).open();
                }
                return Boolean.FALSE;
            }
            if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (contextP = interfaceC1659530tB6.getContextP()) != null) {
                Aweme aweme3 = videoItemParams.getAweme();
                if (aweme3 != null && (video2 = aweme3.getVideo()) != null && (originCover = video2.getOriginCover()) != null && (width = originCover.getWidth()) != null) {
                    int iIntValue = width.intValue();
                    float f2 = iIntValue;
                    Aweme aweme4 = videoItemParams.getAweme();
                    if (aweme4 != null && (video3 = aweme4.getVideo()) != null && (originCover2 = video3.getOriginCover()) != null && (height = originCover2.getHeight()) != null) {
                        iIntValue = height.intValue();
                    }
                    f = f2 / iIntValue;
                } else {
                    f = 1.0f;
                }
                InterfaceC1659530tB6 interfaceC1659530tB63 = videoItemParams.mFeedContext;
                if (interfaceC1659530tB63 != null && (fragmentP = interfaceC1659530tB63.getFragmentP()) != null && (childFragmentManager = fragmentP.getChildFragmentManager()) != null) {
                    final C1675300taX c1675300taX = new C1675300taX(videoItemParams.getAweme(), videoItemParams.getEventType());
                    Drawable drawable = ContextCompat.getDrawable(contextP, R.drawable.__res_0x7f081861);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("  ");
                    sb.append((Object) "异形卡模版 申请");
                    c1675300taX.LIZJ = StringBuilderCache.release(sb);
                    c1675300taX.LIZLLL = drawable;
                    c1675300taX.LJ = "在推荐页持续为您推荐xxxxx";
                    Aweme aweme5 = videoItemParams.getAweme();
                    if (aweme5 != null && (video = aweme5.getVideo()) != null) {
                        originCover3 = video.getOriginCover();
                    }
                    c1675300taX.LJFF = C2227308hI.LIZ(originCover3);
                    c1675300taX.LJI = "推荐页卡片";
                    Integer numValueOf = Integer.valueOf((int) (f * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                    Integer numValueOf2 = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 192, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    c1675300taX.LJII = numValueOf;
                    c1675300taX.LJIIIIZZ = numValueOf2;
                    ViewOnClickListenerC1217904is onClickListener = new View.OnClickListener() { // from class: X.04is
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1217904is.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1217904is viewOnClickListenerC1217904is, View view) {
                            String simpleName;
                            viewOnClickListenerC1217904is.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(System.currentTimeMillis());
                                    sb2.append(",2,");
                                    sb2.append(viewOnClickListenerC1217904is.toString());
                                    sb2.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb2.append(simpleName);
                                    sb2.append(',');
                                    sb2.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb2.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.tes.InHouseTestSubscribeFactory$getActionConfig$5$2$1$1", "com_ss_android_ugc_aweme_feed_alien_card_template_test_InHouseTestSubscribeFactory$getActionConfig$5$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    };
                    Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
                    c1675300taX.LJIIJ = onClickListener;
                    ViewOnClickListenerC1218004it onClickListener2 = new View.OnClickListener() { // from class: X.04it
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1218004it.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1218004it viewOnClickListenerC1218004it, View view) {
                            String simpleName;
                            viewOnClickListenerC1218004it.getClass();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(System.currentTimeMillis());
                                    sb2.append(",2,");
                                    sb2.append(viewOnClickListenerC1218004it.toString());
                                    sb2.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb2.append(simpleName);
                                    sb2.append(',');
                                    sb2.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb2.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.tes.InHouseTestSubscribeFactory$getActionConfig$5$2$1$2", "com_ss_android_ugc_aweme_feed_alien_card_template_test_InHouseTestSubscribeFactory$getActionConfig$5$2$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    };
                    Intrinsics.checkNotNullParameter(onClickListener2, "onClickListener");
                    c1675300taX.LJIIIZ = onClickListener2;
                    C1444505eK c1444505eK = new C1444505eK(contextP);
                    c1444505eK.setAdaptLargeFont(AlienCardLargeFontAdaption.LIZ());
                    c1444505eK.LIZ();
                    c1444505eK.setDesc(c1675300taX.LJ);
                    c1444505eK.setImageDesc(c1675300taX.LJI);
                    c1444505eK.setImage(c1675300taX.LJFF);
                    Integer num = c1675300taX.LJII;
                    Integer num2 = c1675300taX.LJIIIIZZ;
                    SmartImageView smartImageView = c1444505eK.b;
                    if (smartImageView != null && (layoutParams = smartImageView.getLayoutParams()) != null) {
                        if (num != null) {
                            num.intValue();
                            layoutParams.width = num.intValue();
                        }
                        if (num2 != null) {
                            num2.intValue();
                            layoutParams.height = num2.intValue();
                        }
                    }
                    DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                    BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(contextP, null, null, false, false, 30, null);
                    if (AlienCardLargeFontAdaption.LIZ()) {
                        basicPanelDefaultHeader.LIZLLL = true;
                        basicPanelDefaultHeader.LJI();
                    }
                    CharSequence charSequence = c1675300taX.LIZJ;
                    if (charSequence == null) {
                        charSequence = "";
                    }
                    basicPanelDefaultHeader.LJII(charSequence, c1675300taX.LIZLLL, Boolean.TRUE);
                    basicPanelDefaultHeader.setTitleSize(17.0f, 2);
                    ViewExtensionsKt.LJII(basicPanelDefaultHeader.LJII);
                    builder.header(basicPanelDefaultHeader);
                    builder.content(c1444505eK);
                    builder.LIZJ = false;
                    final DuxBasicPanel duxBasicPanelBuild = builder.build();
                    c1444505eK.setCancelListener(new ACListenerS18S0200000_4(c1675300taX, duxBasicPanelBuild, 132));
                    c1444505eK.setConfirmListener(new ACListenerS18S0200000_4(c1675300taX, duxBasicPanelBuild, 133));
                    duxBasicPanelBuild.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0taP
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_START) {
                                onStart();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_START)
                        public final void onStart() {
                            C1675300taX c1675300taX2 = c1675300taX;
                            Aweme aweme6 = c1675300taX2.LIZ;
                            String str2 = c1675300taX2.LIZIZ;
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                            C1675190taM.LIZIZ(eventMapBuilderNewBuilder, aweme6);
                            C1675190taM.LJ(eventMapBuilderNewBuilder, aweme6, str2, null, null, "click_card");
                            eventMapBuilderNewBuilder.appendParam("panel_Type", "to_subscribe_panel");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("subscribe_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "trackSubscribePanelShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                            duxBasicPanelBuild.getLifecycle().removeObserver(this);
                        }
                    });
                    duxBasicPanelBuild.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.08iU
                        @Override // android.content.DialogInterface.OnCancelListener
                        public final void onCancel(DialogInterface dialogInterface) {
                            C1675300taX c1675300taX2 = c1675300taX;
                            C1675190taM.LJIIJ(c1675300taX2.LIZ, c1675300taX2.LIZIZ, "close");
                        }
                    });
                    duxBasicPanelBuild.show(childFragmentManager, "IHSubscribeFactory");
                }
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }
}

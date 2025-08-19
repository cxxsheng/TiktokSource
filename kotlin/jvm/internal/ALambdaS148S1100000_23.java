package kotlin.jvm.internal;

import X.C0ITQ;
import X.C1000140c1Z;
import X.C1002490c5M;
import X.C1011550cJy;
import X.C15NF;
import X.C1748600vUl;
import X.C3175014w;
import X.C409310FuY;
import X.C970260bFN;
import X.C979490bUG;
import X.C984000bbX;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.ActionConfig;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.EntranceStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.PanelItemStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.TopToolsEntranceStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.panel.LifeMallTopToolsPanel;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeDitoResponse;
import com.bytedance.locallife.aweme.groupon.guesslike.lynx.GuessLikeLynxCard;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.TempoComponentView;
import com.bytedance.locallife.host.poi.view.nearby.LifeFeedSaasDitoModel;
import com.bytedance.locallife.host.poi.view.nearby.LifeFeedSaasDitoModel$doPerf$1;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotHelper;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedCacheBaseManager;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.network.ICustomServerResponseExtraInfoParser;
import com.ss.android.ugc.aweme.poi.dcard.DCard;
import com.ss.android.ugc.aweme.poi.dcard.DCardFactory;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.luckybird.pendant.feature.photoflow.PhotoFlowPlayerComponent;
import com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter;
import com.ss.android.ugc.pendant_base.presenter.photo_flow.PhotoFlowPlayerComponent$onStartPlayInsFeed$3$1;
import io.reactivex.Observable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes17.dex */
public class ALambdaS148S1100000_23 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S1100000_23(String str, LynxComponentView lynxComponentView, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = lynxComponentView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S1100000_23(String str, TempoComponentView tempoComponentView, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = tempoComponentView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS148S1100000_23(String str, String str2, SsResponse<Object> ssResponse) {
        super(1);
        this.$t = ssResponse;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S1100000_23(String str, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS148S1100000_23(String str, String str2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS148S1100000_23(String str, String str2, Function1<? super C970260bFN, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS148S1100000_23 aLambdaS148S1100000_23, Object obj) {
        return ((ICustomServerResponseExtraInfoParser) obj).LIZJ((SsResponse) aLambdaS148S1100000_23.l1, aLambdaS148S1100000_23.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS148S1100000_23 aLambdaS148S1100000_23, Object obj) {
        ((PhotoFlowPlayerComponent) aLambdaS148S1100000_23.l1).LJIIL(aLambdaS148S1100000_23.s0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS148S1100000_23 aLambdaS148S1100000_23, Object obj) {
        ((com.ss.android.ugc.pendant_base.presenter.photo_flow.PhotoFlowPlayerComponent) aLambdaS148S1100000_23.l1).LJIIL(aLambdaS148S1100000_23.s0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS148S1100000_23 aLambdaS148S1100000_23, Object obj) {
        C409310FuY result = (C409310FuY) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        String str = aLambdaS148S1100000_23.s0;
        if (str != null) {
            ((TempoComponentView) aLambdaS148S1100000_23.l1).LJJJJ(str, C409310FuY.LIZ(result));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS148S1100000_23 aLambdaS148S1100000_23, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        String str = aLambdaS148S1100000_23.s0;
        C1002490c5M c1002490c5M = NLynxShotHelper.LIZ;
        NLynxShotHelper.LJIIJJI(new ALambdaS199S1100000_23(bitmap, str, 2));
        ((Function0) aLambdaS148S1100000_23.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS148S1100000_23 aLambdaS148S1100000_23, Object obj) {
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C979490bUG.LIZ(new C1000140c1Z((Aweme) aLambdaS148S1100000_23.l1), it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS148S1100000_23 aLambdaS148S1100000_23, Object obj) {
        boolean z;
        C1011550cJy it = (C1011550cJy) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZ, aLambdaS148S1100000_23.s0) && ((Boolean) ((Function2) aLambdaS148S1100000_23.l1).invoke(it.LIZIZ, DCardFactory.ReuseBy.TAKE_FROM_PRELOAD)).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS148S1100000_23 aLambdaS148S1100000_23, Object obj) {
        PhotoFlowPlayerComponent photoFlowPlayerComponent = (PhotoFlowPlayerComponent) aLambdaS148S1100000_23.l1;
        long j = photoFlowPlayerComponent.LIZ + 1;
        photoFlowPlayerComponent.LIZ = j;
        if (j >= C3175014w.LIZ()) {
            ALog.i(((PhotoFlowPlayerComponent) aLambdaS148S1100000_23.l1).LJI, "onStartPlayInsFeed total up to limit");
            C0ITQ.LIZ(new ALambdaS201S1100000_25((PhotoFlowPlayerComponent) aLambdaS148S1100000_23.l1, aLambdaS148S1100000_23.s0, 20), false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS148S1100000_23 aLambdaS148S1100000_23, Object obj) {
        C409310FuY result = (C409310FuY) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        String str = aLambdaS148S1100000_23.s0;
        GuessLikeLynxCard guessLikeLynxCard = null;
        if (str == null) {
            return null;
        }
        LynxComponentView lynxComponentView = (LynxComponentView) aLambdaS148S1100000_23.l1;
        Map<String, ? extends Object> msg = C409310FuY.LIZ(result);
        lynxComponentView.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
        GuessLikeLynxCard guessLikeLynxCard2 = lynxComponentView.C;
        if (guessLikeLynxCard2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("card");
        } else {
            guessLikeLynxCard = guessLikeLynxCard2;
        }
        guessLikeLynxCard.getClass();
        guessLikeLynxCard.f7959m.LIZIZ(str, msg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS148S1100000_23 aLambdaS148S1100000_23, Object obj) {
        Video video;
        List<BitRate> bitRate;
        Aweme aweme = ((FamiliarFeedCacheBaseManager) aLambdaS148S1100000_23.l1).b;
        if (aweme != null && (video = aweme.getVideo()) != null && (bitRate = video.getBitRate()) != null && CollectionsKt__MutableCollectionsKt.removeAll((List) bitRate, (Function1) new ALambdaS74S1000000_23(aLambdaS148S1100000_23.s0, 4))) {
            ((FamiliarFeedCacheBaseManager) aLambdaS148S1100000_23.l1).LJIIJJI();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS148S1100000_23 r3, java.lang.Object r4) {
        /*
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData r4 = (com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData) r4
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r1 = r4.getUniqueId()
            java.lang.String r0 = r3.s0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L4c
            com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard r0 = r4.getNearbyC2DynamicCard()
            r2 = 0
            if (r0 == 0) goto L4a
            int r0 = r0.getCardType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L22:
            java.lang.Object r0 = r3.l1
            java.lang.Integer r0 = (java.lang.Integer) r0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L4c
            com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondGuideTipVO r0 = r4.getDiamondGuideTipVO()
            if (r0 == 0) goto L3a
            int r0 = r0.getCardType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L3a:
            java.lang.Object r0 = r3.l1
            java.lang.Integer r0 = (java.lang.Integer) r0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L4c
            r0 = 0
        L45:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L4a:
            r1 = r2
            goto L22
        L4c:
            r0 = 1
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS148S1100000_23.invoke$0(kotlin.jvm.internal.ALambdaS148S1100000_23, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS148S1100000_23 aLambdaS148S1100000_23, Object obj) {
        List<EntranceStruct> itemList;
        Object next;
        ActionConfig action;
        LifeMallTopToolsPanel lifeMallTopToolsPanel = (LifeMallTopToolsPanel) aLambdaS148S1100000_23.l1;
        C984000bbX c984000bbX = lifeMallTopToolsPanel.topToolsViewModel;
        List<PanelItemStruct> detailList = null;
        if (c984000bbX != null) {
            String showName = aLambdaS148S1100000_23.s0;
            Intrinsics.checkNotNullParameter(showName, "showName");
            TopToolsEntranceStruct topToolsEntranceStruct = (TopToolsEntranceStruct) c984000bbX.c.getValue();
            if (topToolsEntranceStruct != null && (itemList = topToolsEntranceStruct.getItemList()) != null) {
                Iterator<T> it = itemList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(showName, ((EntranceStruct) next).getShowName())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                EntranceStruct entranceStruct = (EntranceStruct) next;
                if (entranceStruct != null && (action = entranceStruct.getAction()) != null) {
                    detailList = action.getDetailList();
                }
            }
        }
        lifeMallTopToolsPanel.bindData(detailList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS148S1100000_23 aLambdaS148S1100000_23, Object obj) {
        Conversation conversation = (Conversation) obj;
        if (conversation != null) {
            conversation.getConversationType();
            ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
            StreakDataRepository.LJ(aLambdaS148S1100000_23.s0, new ALambdaS496S0200000_23(conversation, (Conversation) aLambdaS148S1100000_23.l1, (Function1<? super C970260bFN, Unit>) 57));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid conversation: ");
            sb.append(Log.getStackTraceString(new Exception()));
            C1748600vUl.LJ(StringBuilderCache.release(sb), aLambdaS148S1100000_23.s0);
            ((Function1) aLambdaS148S1100000_23.l1).invoke(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS148S1100000_23 aLambdaS148S1100000_23, Object obj) {
        com.ss.android.ugc.pendant_base.presenter.photo_flow.PhotoFlowPlayerComponent photoFlowPlayerComponent = (com.ss.android.ugc.pendant_base.presenter.photo_flow.PhotoFlowPlayerComponent) aLambdaS148S1100000_23.l1;
        photoFlowPlayerComponent.b++;
        VideoCountPresenter videoCountPresenter = photoFlowPlayerComponent.a;
        if (!videoCountPresenter.q.c) {
            videoCountPresenter.startPendantCount();
        }
        ((com.ss.android.ugc.pendant_base.presenter.photo_flow.PhotoFlowPlayerComponent) aLambdaS148S1100000_23.l1).a.m(aLambdaS148S1100000_23.s0, "feed_double_column");
        if (((com.ss.android.ugc.pendant_base.presenter.photo_flow.PhotoFlowPlayerComponent) aLambdaS148S1100000_23.l1).b >= C3175014w.LIZ()) {
            ALog.i(((com.ss.android.ugc.pendant_base.presenter.photo_flow.PhotoFlowPlayerComponent) aLambdaS148S1100000_23.l1).h, "onStartPlayInsFeed total up to limit");
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getMain(), null, new PhotoFlowPlayerComponent$onStartPlayInsFeed$3$1((com.ss.android.ugc.pendant_base.presenter.photo_flow.PhotoFlowPlayerComponent) aLambdaS148S1100000_23.l1, aLambdaS148S1100000_23.s0, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS148S1100000_23 aLambdaS148S1100000_23, Object obj) {
        GuessLikeDitoResponse it = (GuessLikeDitoResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LifeFeedSaasDitoModel) aLambdaS148S1100000_23.l1).LJIIL = it;
        GuessLikePerfManager guessLikePerfManager = GuessLikePerfManager.LIZ;
        Lifecycle lifecycle = ((LifeFeedSaasDitoModel) aLambdaS148S1100000_23.l1).LIZ.a.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        if (guessLikePerfManager.LIZ(lifecycle, aLambdaS148S1100000_23.s0) == null) {
            ((LifeFeedSaasDitoModel) aLambdaS148S1100000_23.l1).LJIIJJI = true;
        } else {
            LifeFeedSaasDitoModel lifeFeedSaasDitoModel = (LifeFeedSaasDitoModel) aLambdaS148S1100000_23.l1;
            if (!lifeFeedSaasDitoModel.LJIILIIL()) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LifeFeedSaasDitoModel$doPerf$1(lifeFeedSaasDitoModel, null), 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS148S1100000_23 aLambdaS148S1100000_23, Object obj) {
        int size;
        int size2;
        NearbyCities it = (NearbyCities) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<NearbyCities.CityBean> old = it.getOld();
        int size3 = 0;
        if (old != null) {
            size = old.size();
        } else {
            size = 0;
        }
        List<NearbyCities.CityBean> hot = it.getHot();
        if (hot != null) {
            size2 = hot.size();
        } else {
            size2 = 0;
        }
        int i = size + size2;
        List<NearbyCities.CityBean> all = it.getAll();
        if (all != null) {
            size3 = all.size();
        }
        if (i + size3 >= 4) {
            Observable observableJust = Observable.just(it);
            Intrinsics.checkNotNull(observableJust);
            return observableJust;
        }
        return ((NearbyTabPopupMenuManager) aLambdaS148S1100000_23.l1).LJIIIZ(aLambdaS148S1100000_23.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS148S1100000_23 aLambdaS148S1100000_23, Object obj) {
        Conversation conversation = (Conversation) obj;
        if (conversation == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid conversation: ");
            sb.append(Log.getStackTraceString(new Exception()));
            C1748600vUl.LJ(StringBuilderCache.release(sb), aLambdaS148S1100000_23.s0);
            StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
            ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23((Function1) aLambdaS148S1100000_23.l1, (Function1<? super C970260bFN, Unit>) 417);
            streakDataFinder.getClass();
            StreakDataFinder.LIZIZ(aLambdaS854S0100000_23);
        } else {
            ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
            String str = aLambdaS148S1100000_23.s0;
            if (str == null) {
                str = "";
            }
            StreakDataRepository.LJFF(str, new ALambdaS496S0200000_23(conversation, (Conversation) aLambdaS148S1100000_23.l1, (Function1<? super C970260bFN, Unit>) 56));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S1100000_23(FamiliarFeedCacheBaseManager familiarFeedCacheBaseManager, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = familiarFeedCacheBaseManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S1100000_23(LifeMallTopToolsPanel lifeMallTopToolsPanel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = lifeMallTopToolsPanel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S1100000_23(PhotoFlowPlayerComponent photoFlowPlayerComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = photoFlowPlayerComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S1100000_23(LifeFeedSaasDitoModel lifeFeedSaasDitoModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = lifeFeedSaasDitoModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S1100000_23(NearbyTabPopupMenuManager nearbyTabPopupMenuManager, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = nearbyTabPopupMenuManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S1100000_23(com.ss.android.ugc.pendant_base.presenter.photo_flow.PhotoFlowPlayerComponent photoFlowPlayerComponent, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = photoFlowPlayerComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S1100000_23(String str, Integer num, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS148S1100000_23(String str, String str2, Function2<? super DCard, ? super DCardFactory.ReuseBy, Boolean> function2) {
        super(1);
        this.$t = function2;
        this.s0 = str;
        this.l1 = str2;
    }
}

package com.ss.android.ugc.aweme.feed.service;

import X.AbstractC1566370qkq;
import X.AnonymousClass1980;
import X.C08MJ;
import X.C1341940kur;
import X.C1567270qmI;
import X.C1567310qmM;
import X.C1567320qmN;
import X.C1655010t3o;
import X.C1994307ko;
import X.C1BXO;
import X.C20716415vD;
import X.C562730LvQ;
import X.C792460Uw5;
import X.InterfaceC1659530tB6;
import X.InterfaceC792450Uw4;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.horizon.viewholder.HorizonPhotosViewHolder;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aggregation.component.StoryImageItemComponent;
import com.ss.android.ugc.aweme.aggregation.ui.FeedStoryHorizontalListPlayerView;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.bigcard.pagerview.FeedRecommendSingleUserPagerView;
import com.ss.android.ugc.aweme.bigcard.viewholder.FeedCardPagerHolder;
import com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.commercialize.feed.photo.AdFeedPhotoComponent;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.familiar.sticker.vh.FeedStickerCardViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.MusicViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.formatlvideo.FormatFeedVideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.quick.uimodule.DetailPagePanelAnchorModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedPlayerCtrlAnchorModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.VideoDescMaskLayerAnchor;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.utils.GameFeedsVSEntryExperiment;
import com.ss.android.ugc.aweme.hotspot.service.HotSpotFeedService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.FamiliarFeedIMGreetViewHolder;
import com.ss.android.ugc.aweme.im.sdk.feed.greet.FeedIMGreetCardPagerViewHolder;
import com.ss.android.ugc.aweme.im.sdk.feed.greet.FeedIMGreetCardSingleUserPagerView;
import com.ss.android.ugc.aweme.im.sdk.service.PublishImShare;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.view.MentionFeedEmptyViewHolder;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.movie.view.MovieRecordServiceImpl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.net.CronetDepeendAdapter;
import com.ss.android.ugc.aweme.quick.uimodule.FeedAnchorRootModule;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesConfig;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.model.DuetRecordShortcutConfig;
import com.ss.android.ugc.aweme.slides.viewholder.CommonHorizonViewHolder;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class FeedComponentServiceImpl implements IFeedComponentService {
    public static volatile FeedComponentServiceImpl LJ;
    public C792460Uw5 LIZ;
    public C1655010t3o LIZIZ;
    public MovieRecordServiceImpl LIZJ;
    public C1341940kur LIZLLL;

    public static FeedComponentServiceImpl LJIILLIIL() {
        if (LJ == null) {
            synchronized (FeedComponentServiceImpl.class) {
                if (LJ == null) {
                    LJ = new FeedComponentServiceImpl();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedComponentService
    public final int getSpeedInKBps() {
        return CronetDepeendAdapter.LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedComponentService
    public final Observable<Integer> LJFF() {
        return CronetDepeendAdapter.LJIIL.share();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedComponentService
    public final IMovieRecordService LJIIIIZZ() {
        if (this.LIZJ == null) {
            this.LIZJ = new MovieRecordServiceImpl();
        }
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0t3o] */
    @Override // com.ss.android.ugc.aweme.feed.service.IFeedComponentService
    public final IFeedAdapterService LJIIJ() {
        if (this.LIZIZ == null) {
            this.LIZIZ = new IFeedAdapterService() { // from class: X.0t3o
                @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService
                public final FormatFeedVideoViewHolder LIZJ(VideoViewHolderProducerParams videoViewHolderProducerParams) {
                    return new FormatFeedVideoViewHolder(videoViewHolderProducerParams);
                }

                @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService
                public final FeedCardPagerHolder LJFF(VideoViewHolderProducerParams videoViewHolderProducerParams) {
                    return new FeedCardPagerHolder(videoViewHolderProducerParams);
                }

                @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService
                public final FeedCardPagerHolder LJI(VideoViewHolderProducerParams videoViewHolderProducerParams) {
                    return new FeedCardPagerHolder(videoViewHolderProducerParams);
                }

                @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService
                public final FeedCardPagerHolder LJII(VideoViewHolderProducerParams videoViewHolderProducerParams) {
                    return new FeedCardPagerHolder(videoViewHolderProducerParams);
                }

                @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService
                public final FeedStickerCardViewHolder LJIIIZ(VideoViewHolderProducerParams videoViewHolderProducerParams) {
                    return new FeedStickerCardViewHolder(videoViewHolderProducerParams);
                }

                @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService
                public final MentionFeedEmptyViewHolder LJIILIIL(View view) {
                    return new MentionFeedEmptyViewHolder(view);
                }

                @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService
                public final IFeedViewHolder getHorizonFamiliarViewHolder(VideoViewHolderProducerParams videoViewHolderProducerParams) {
                    return new CommonHorizonViewHolder(videoViewHolderProducerParams);
                }

                @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService
                public final IFeedViewHolder getHorizonPhotosViewHolder(VideoViewHolderProducerParams videoViewHolderProducerParams) {
                    return new HorizonPhotosViewHolder(videoViewHolderProducerParams);
                }

                @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService
                public final MusicViewHolder LJIIJ(VideoViewHolderProducerParams videoViewHolderProducerParams) {
                    if (IMProxy.get().getExperimentService().LJ() && IMProxy.get().getExperimentService().LJIILLIIL()) {
                        return new FeedIMGreetCardPagerViewHolder(videoViewHolderProducerParams);
                    }
                    return new FamiliarFeedIMGreetViewHolder(videoViewHolderProducerParams);
                }

                @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService
                public final FeedRecommendSingleUserPagerView LIZIZ(Context context, String str) {
                    return new FeedRecommendSingleUserPagerView(context, str, false);
                }

                @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService
                public final FeedIMGreetCardSingleUserPagerView LJ(Context context, String str) {
                    return new FeedIMGreetCardSingleUserPagerView(context, str);
                }

                @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService
                public final View LJIIIIZZ(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d10c7, viewGroup, false);
                }

                @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService
                public final View LIZ(LayoutInflater layoutInflater, ViewGroup viewGroup) {
                    if (IMProxy.get().getExperimentService().LJ()) {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d17d9, viewGroup, false);
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d17d6, viewGroup, false);
                }

                @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService
                public final InterfaceC1652670t02 LJIIL(VideoViewHolderProducerParams params, InterfaceC1652900t0P interfaceC1652900t0P) {
                    MemoriesConfig memoriesConfig;
                    Intrinsics.checkNotNullParameter(params, "params");
                    C1653180t0r c1653180t0r = params.LJIIJJI;
                    if ((c1653180t0r.LIZIZ && !c1653180t0r.LJFF) || ((memoriesConfig = params.LJIIZILJ) != null && memoriesConfig.isMemoriesPlayer())) {
                        return new C1655030t3q(params, interfaceC1652900t0P);
                    }
                    return new InterfaceC1652670t02() { // from class: X.0t2J
                        @Override // X.InterfaceC1652670t02
                        public final void LIZ() {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void LIZIZ(VideoItemParams videoItemParams) {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void LIZJ(Fragment fragment) {
                            Intrinsics.checkNotNullParameter(fragment, "fragment");
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void LIZLLL(boolean z) {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void LJ(BaseFeedPlayerView baseFeedPlayerView) {
                            Intrinsics.checkNotNullParameter(baseFeedPlayerView, "baseFeedPlayerView");
                        }

                        @Override // X.InterfaceC1652670t02
                        public final boolean LJFF() {
                            return false;
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void LJI(C1318760kJT dataCenter, WidgetManager widgetManager) {
                            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                            Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void bind(Aweme aweme) {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void bind(Aweme aweme, int i) {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void doAdaptation() {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void enterDislikeMode(boolean z) {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final IFeedViewHolder getCurrentViewHolder() {
                            return null;
                        }

                        @Override // X.InterfaceC1652670t02
                        public final IFeedPlayerView getFeedPlayerView() {
                            return null;
                        }

                        @Override // X.InterfaceC1652670t02
                        public final IFeedViewHolder getViewHolderByAwemeId(String str) {
                            return null;
                        }

                        @Override // X.InterfaceC1652670t02
                        public final int getViewHolderType() {
                            return 0;
                        }

                        @Override // X.InterfaceC1652670t02
                        public final Aweme getWrappedOriginalAweme() {
                            return null;
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void handlePageResume() {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void onDestroyView() {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void onHolderPause(int i) {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void onHolderResume(int i) {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void onInstantiateItem() {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void onPageSelected() {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void onPause() {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void onResume() {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void onViewHolderSelected(int i) {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void onViewHolderUnSelected() {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void openCleanMode(boolean z) {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void privateFeedSuccess(C1672530tW4 c1672530tW4) {
                        }

                        @Override // X.InterfaceC1652670t02
                        public final void unBind() {
                        }
                    };
                }

                @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService
                public final FeedStoryHorizontalListPlayerView LIZLLL(ViewGroup viewGroup, VideoViewHolderProducerParams videoViewHolderProducerParams, VideoViewHolder videoViewHolder) {
                    return new FeedStoryHorizontalListPlayerView(viewGroup, videoViewHolderProducerParams, videoViewHolder);
                }

                @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService
                public final InterfaceC1652680t03 LJIIJJI(VideoViewHolderProducerParams params, InterfaceC1653480t1L interfaceC1653480t1L, boolean z) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    C1653180t0r c1653180t0r = params.LJIIJJI;
                    if (c1653180t0r != null && c1653180t0r.LIZJ) {
                        if (z) {
                            return new StoryImageItemComponent(params, interfaceC1653480t1L);
                        }
                        return new C1654970t3k(params, interfaceC1653480t1L);
                    }
                    return new InterfaceC1652680t03() { // from class: X.0t2K
                        @Override // X.InterfaceC1652680t03
                        public final void LIZ() {
                        }

                        @Override // X.InterfaceC1652680t03
                        public final void LIZIZ(VideoItemParams videoItemParams) {
                        }

                        @Override // X.InterfaceC1652680t03
                        public final void LIZJ(Fragment fragment) {
                            Intrinsics.checkNotNullParameter(fragment, "fragment");
                        }

                        @Override // X.InterfaceC1652680t03
                        public final boolean LIZLLL() {
                            return false;
                        }

                        @Override // X.InterfaceC1652680t03
                        public final void LJ(C1318760kJT dataCenter) {
                            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        }

                        @Override // X.InterfaceC1652680t03
                        public final void bind(Aweme aweme) {
                        }

                        @Override // X.InterfaceC1652680t03
                        public final int getViewHolderType() {
                            return 0;
                        }

                        @Override // X.InterfaceC1652680t03
                        public final Aweme getWrappedOriginalAweme() {
                            return null;
                        }

                        @Override // X.InterfaceC1652680t03
                        public final void onDestroyView() {
                        }

                        @Override // X.InterfaceC1652680t03
                        public final void onPageSelected() {
                        }

                        @Override // X.InterfaceC1652680t03
                        public final void onPlayCompleted(String str) {
                        }

                        @Override // X.InterfaceC1652680t03
                        public final void onViewHolderSelected(int i) {
                        }

                        @Override // X.InterfaceC1652680t03
                        public final boolean stopSamplePlayProgressWhenPlayCompleted() {
                            return true;
                        }

                        @Override // X.InterfaceC1652680t03
                        public final void unBind() {
                        }
                    };
                }
            };
        }
        return this.LIZIZ;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Uw5] */
    @Override // com.ss.android.ugc.aweme.feed.service.IFeedComponentService
    public final InterfaceC792450Uw4 LJIIJJI() {
        if (this.LIZ == null) {
            this.LIZ = new InterfaceC792450Uw4() { // from class: X.0Uw5
                @Override // X.InterfaceC792450Uw4
                public final VideoDescMaskLayerAnchor LIZIZ() {
                    return new VideoDescMaskLayerAnchor();
                }

                @Override // X.InterfaceC792450Uw4
                public final FeedPlayerCtrlAnchorModule LIZLLL() {
                    return new FeedPlayerCtrlAnchorModule();
                }

                @Override // X.InterfaceC792450Uw4
                public final DetailPagePanelAnchorModule LJFF() {
                    return new DetailPagePanelAnchorModule();
                }

                @Override // X.InterfaceC792450Uw4
                public final FeedAnchorRootModule LIZJ(int i) {
                    return new FeedAnchorRootModule(i);
                }

                @Override // X.InterfaceC792450Uw4
                public final boolean LJ(Aweme aweme) {
                    boolean zLIZLLL;
                    AbstractC1830570xcy abstractC1830570xcy = C1830670xd8.LIZIZ.get("vision_search");
                    if (abstractC1830570xcy.LIZLLL()) {
                        zLIZLLL = C1830590xd0.LIZLLL.LIZLLL(abstractC1830570xcy.LIZ());
                    } else {
                        zLIZLLL = false;
                    }
                    boolean zNeedVisionSearchEntry = aweme.needVisionSearchEntry();
                    boolean zHasVisionSearchEntry = aweme.hasVisionSearchEntry();
                    boolean zBooleanValue = ((Boolean) GameFeedsVSEntryExperiment.LIZ.getValue()).booleanValue();
                    if ((!zLIZLLL && !zNeedVisionSearchEntry) || !zHasVisionSearchEntry || !zBooleanValue) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC792450Uw4
                public final C215181192y LIZ(IFeedViewHolder iFeedViewHolder, View view, String str, int i, Fragment fragment) {
                    return new C215181192y(iFeedViewHolder, view, str, i, fragment);
                }
            };
        }
        return this.LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0kur] */
    @Override // com.ss.android.ugc.aweme.feed.service.IFeedComponentService
    public final IStickerRecordService LJIILIIL() {
        if (this.LIZLLL == null) {
            this.LIZLLL = new IStickerRecordService() { // from class: X.0kur
                @Override // com.ss.android.ugc.aweme.feed.service.IStickerRecordService
                public final void startRecordSticker(Activity activity, ArrayList<NewFaceStickerBean> stickerBeans, Music music, int i) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(stickerBeans, "stickerBeans");
                    startRecordSticker(activity, stickerBeans, music, i, null);
                }

                @Override // com.ss.android.ugc.aweme.feed.service.IStickerRecordService
                public final void startRecordSticker(Activity activity, ArrayList<NewFaceStickerBean> stickerBeans, Music music, int i, Function2<? super String, ? super Effect, Void> function2) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(stickerBeans, "stickerBeans");
                    startRecordSticker(activity, stickerBeans, music, i, null, function2);
                }

                @Override // com.ss.android.ugc.aweme.feed.service.IStickerRecordService
                public final void startRecordSticker(Activity activity, ArrayList<NewFaceStickerBean> stickerBeans, Music music, int i, RecordConfig recordConfig, Function2<? super String, ? super Effect, Void> function2) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(stickerBeans, "stickerBeans");
                    startRecordSticker(activity, stickerBeans, music, i, null, function2, null);
                }

                @Override // com.ss.android.ugc.aweme.feed.service.IStickerRecordService
                public final void startRecordFromBottomBar(Activity activity, ArrayList<NewFaceStickerBean> stickerBeans, Music music, final String enterFrom, final String str, final String str2) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(stickerBeans, "stickerBeans");
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    if (stickerBeans.isEmpty()) {
                        return;
                    }
                    if (!AccountProxyService.userService().isLogin()) {
                        AccountProxyService.showLogin(activity, "prop_page", "prop_reuse_icon", null, null);
                        return;
                    }
                    InterfaceC1342010kuy interfaceC1342010kuyLIZIZ = ShareExtServiceImpl.LJJIJL().LIZIZ(activity, "profile_prop", null);
                    interfaceC1342010kuyLIZIZ.LJIIJJI("prop_auto");
                    NewFaceStickerBean newFaceStickerBean = (NewFaceStickerBean) CollectionsKt___CollectionsKt.firstOrNull((List) stickerBeans);
                    if (newFaceStickerBean != null && C424370Gdk.LIZ(newFaceStickerBean)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    interfaceC1342010kuyLIZIZ.LJII(z);
                    interfaceC1342010kuyLIZIZ.setEnterFrom(enterFrom).LJIJI = new InterfaceC1343590kxW() { // from class: X.0Ga6
                        @Override // X.InterfaceC1343590kxW
                        public final void LIZ(Effect effect, String str3) {
                            String effectId;
                            String str4 = enterFrom;
                            if (effect != null) {
                                effectId = effect.getEffectId();
                            } else {
                                effectId = null;
                            }
                            String str5 = str;
                            String str6 = str2;
                            IAVMobService iAVMobServiceProvideMobService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideMobService();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("shoot_way", "profile_prop");
                            eventMapBuilderNewBuilder.appendParam("shoot_entrance", "profile_prop");
                            eventMapBuilderNewBuilder.appendParam("enter_from", str4);
                            if (effectId == null) {
                                effectId = "";
                            }
                            eventMapBuilderNewBuilder.appendParam("prop_id", effectId);
                            eventMapBuilderNewBuilder.appendParam("creation_id", str3);
                            eventMapBuilderNewBuilder.appendParam("author_id", str5);
                            eventMapBuilderNewBuilder.appendParam("group_id", str6);
                            eventMapBuilderNewBuilder.appendParam("from_group_id", str6);
                            eventMapBuilderNewBuilder.appendParam("last_group_id", str6);
                            eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
                            iAVMobServiceProvideMobService.onEventV3("shoot", eventMapBuilderNewBuilder.builder());
                        }
                    };
                    if (music != null) {
                        interfaceC1342010kuyLIZIZ.LIZ(music);
                    }
                    NewFaceStickerBean newFaceStickerBean2 = stickerBeans.get(0);
                    Intrinsics.checkNotNullExpressionValue(newFaceStickerBean2, "get(...)");
                    if (C0GY1.LJII(newFaceStickerBean2)) {
                        interfaceC1342010kuyLIZIZ.LJIIJ(true);
                        interfaceC1342010kuyLIZIZ.LJIILLIIL(true);
                    }
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(stickerBeans, 10));
                    Iterator<NewFaceStickerBean> it = stickerBeans.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().id);
                    }
                    interfaceC1342010kuyLIZIZ.LIZJ(new ArrayList(arrayList), "profile_prop", "reuse", false, 0, null, null);
                }

                /* JADX WARN: Removed duplicated region for block: B:94:0x01cc  */
                /* JADX WARN: Type inference failed for: r1v16, types: [T, kotlin.Unit] */
                @Override // com.ss.android.ugc.aweme.feed.service.IStickerRecordService
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void startRecordSticker(android.app.Activity r21, java.util.ArrayList<com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean> r22, com.ss.android.ugc.aweme.music.model.Music r23, int r24, com.ss.android.ugc.aweme.services.external.ui.RecordConfig r25, final kotlin.jvm.functions.Function2<? super java.lang.String, ? super com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.Void> r26, android.os.Bundle r27) {
                    /*
                        Method dump skipped, instructions count: 565
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1341940kur.startRecordSticker(android.app.Activity, java.util.ArrayList, com.ss.android.ugc.aweme.music.model.Music, int, com.ss.android.ugc.aweme.services.external.ui.RecordConfig, kotlin.jvm.functions.Function2, android.os.Bundle):void");
                }
            };
        }
        return this.LIZLLL;
    }

    public static IFeedComponentService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedComponentService.class, false);
        if (serviceFromMap != null) {
            return (IFeedComponentService) serviceFromMap;
        }
        return LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedComponentService
    public final boolean LIZIZ() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof MainActivity) {
            return ((MainActivity) currentActivity).getCurFragment() instanceof C1BXO;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedComponentService
    public final void LIZJ(DuetRecordShortcutConfig duetRecordShortcutConfig) {
        IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
        if (iToolsExternalBusinessServiceLJJJJZI != null) {
            iToolsExternalBusinessServiceLJJJJZI.LJJII().LIZJ(duetRecordShortcutConfig);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedComponentService
    public final boolean LJIILJJIL(Context context) {
        C1994307ko.b.getClass();
        return C562730LvQ.LIZ(context).isHotSpot();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedComponentService
    public final AbsFeedComponent LJIIL(InterfaceC1659530tB6 interfaceC1659530tB6) {
        AdFeedPhotoComponent adFeedPhotoComponentLJFF = CommercializeFeedServiceImpl.LJJJJZI().LJIILLIIL().LJFF(interfaceC1659530tB6);
        if (adFeedPhotoComponentLJFF instanceof AbsFeedComponent) {
            return adFeedPhotoComponentLJFF;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedComponentService
    public final void LIZLLL(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        IMiniAppService service = MiniAppServiceProxy.inst().getService();
        SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
        builder.scene(MicroConstants.Scene.AD);
        builder.bdpLogLaunchFrom("ad");
        builder.bdpLogLocation("ad_40001");
        service.preloadMiniApp(builder.build().toSchema());
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedComponentService
    public final void LJ(String str) {
        if (!BdpApiUtils.isMicroGameSchema(str)) {
            return;
        }
        IMiniAppService service = MiniAppServiceProxy.inst().getService();
        SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
        builder.scene(MicroConstants.Scene.AD);
        builder.bdpLogLaunchFrom("ad");
        builder.bdpLogLocation("ad_40001");
        service.preloadMiniApp(builder.build().toSchema());
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedComponentService
    public final void LJIILL(Context context, Aweme aweme) {
        AnonymousClass1980.LJJIIZ(context, aweme, "draw_ad", null);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedComponentService
    public final void LJI(FragmentActivity fragmentActivity, HotSpotParam hotSpotParam) {
        HotSpotFeedService.LIZ().launchHotSpot(fragmentActivity, hotSpotParam, true);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedComponentService
    public void onFeedVideoEvent(int i, Aweme aweme) {
        boolean z;
        C20716415vD.LIZ.getClass();
        if (4 == i) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            PublishImShare.LIZJ = null;
        } else {
            PublishImShare publishImShare = PublishImShare.LIZ;
            PublishImShare.LIZJ(i, aweme, null, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedComponentService
    public final boolean LJII(int i, Context context, String str) {
        if (context instanceof Activity) {
            return AbstractC1566370qkq.LJJIFFI(i, (Activity) context, null, str);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeedComponentService
    public final void LJIIIZ(Context context, String webUrl, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webUrl, "webUrl");
        if (fragmentManager != null) {
            C1567320qmN c1567320qmN = new C1567320qmN();
            C1567270qmI c1567270qmI = c1567320qmN.LIZ;
            c1567270qmI.LIZ = 2;
            c1567270qmI.LJ = 3;
            C1567270qmI c1567270qmI2 = c1567320qmN.LIZ;
            c1567270qmI2.LJFF = "关闭，按钮";
            c1567270qmI2.LIZLLL = (int) (ScreenUtils.getScreenHeight(context) * 0.35d);
            c1567270qmI2.LIZIZ = false;
            c1567320qmN.LIZIZ.LIZIZ = webUrl;
            final C1567310qmM c1567310qmM = new C1567310qmM(c1567320qmN.LIZ());
            c1567310qmM.LIZ(new C08MJ() { // from class: X.0qmW
                @Override // X.C08MJ
                public final void onClick(int i) {
                    AbsBottomSheetDialogFragment absBottomSheetDialogFragment = c1567310qmM.LIZJ;
                    if (absBottomSheetDialogFragment != null) {
                        absBottomSheetDialogFragment.dismiss();
                    }
                }
            });
            AbsBottomSheetDialogFragment absBottomSheetDialogFragment = c1567310qmM.LIZJ;
            if (absBottomSheetDialogFragment != null) {
                absBottomSheetDialogFragment.show(fragmentManager, "half_page");
            }
        }
    }
}

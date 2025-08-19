package kotlin.jvm.internal;

import X.AbstractC1002860c5x;
import X.AbstractC1021500ca1;
import X.C021S;
import X.C083V;
import X.C0UVW;
import X.C0UVX;
import X.C1001600c3v;
import X.C1001610c3w;
import X.C1002580c5V;
import X.C1002590c5W;
import X.C1002900c61;
import X.C1002920c63;
import X.C1003980c7l;
import X.C1004730c8y;
import X.C1005530cAG;
import X.C1010520cIJ;
import X.C1011290cJY;
import X.C1011330cJc;
import X.C1013170cMa;
import X.C1021060cZJ;
import X.C1022250cbE;
import X.C15NB;
import X.C1748690vUu;
import X.C1906080zal;
import X.C1910470zhq;
import X.C20047613Pj;
import X.C20553215Nv;
import X.C370490EXs;
import X.C547560LSt;
import X.C781060Udh;
import X.C786130Uls;
import X.C792250Uvk;
import X.C792260Uvl;
import X.C960690azw;
import X.C962580b2z;
import X.C963490b4S;
import X.C964830b6c;
import X.C966480b9H;
import X.C967210bAS;
import X.C968010bBk;
import X.C968020bBl;
import X.C970100bF7;
import X.C970260bFN;
import X.C972830bJW;
import X.C973600bKl;
import X.C973850bLA;
import X.C975740bOD;
import X.C976390bPG;
import X.C976430bPK;
import X.C976470bPO;
import X.C976530bPU;
import X.C976680bPj;
import X.C976690bPk;
import X.C977190bQY;
import X.C977660bRJ;
import X.C979750bUg;
import X.C980180bVN;
import X.C981400bXL;
import X.C984020bbZ;
import X.C988470bik;
import X.C988930bjU;
import X.C989900bl3;
import X.C990340bll;
import X.C990610bmC;
import X.C990690bmK;
import X.C993790brK;
import X.C994360bsF;
import X.C995440btz;
import X.C995790buY;
import X.C995940bun;
import X.C997570bxQ;
import X.C998980bzh;
import X.C999310c0E;
import X.InterfaceC1020390cYE;
import X.InterfaceC1021410cZs;
import X.InterfaceC1659530tB6;
import X.InterfaceC1726040uuN;
import X.InterfaceC1909320zfz;
import X.InterfaceC973680bKt;
import X.InterfaceC993510bqs;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameViewController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.kmp.live.base.RoomBaseContext;
import com.bytedance.kmp.live.room.media.MediaTopAreaViewModel;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.MobUtil;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.ui.NearbyC2DiamondBulletCard;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.thread.ExecutorType;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.BulletLoadCallback;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.window.LiveDataNearbyGuide;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyPageConfig;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2FragmentV2;
import com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2CommonRequestParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2ResourceRequestParams;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer;
import com.bytedance.locallife.aweme.groupon.guesslike.view.base.TagsContainer;
import com.bytedance.locallife.aweme.groupon.guesslike.view.present.live.GuessLikeLiveProductInfoPresent;
import com.bytedance.locallife.aweme.groupon.guesslike.vm.GuessLikeFeedRequestVM;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.locallife.dito.common.data.DitoToolbarStyle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.tea.track_sdk.TrackManager;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.basic.utils.NearbyFeedCardReporter;
import com.ss.android.ugc.aweme.basicmodule.bytesync.NearbyByteSyncManager;
import com.ss.android.ugc.aweme.basicmodule.bytesync.cache.BytesyncNoticeCacheManager;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.parser.DslParser;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2DiamondLynxLoadAsyncExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.opt.cache.NearbyFeedColdCacheManager;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.GrouponTabMovingReminder;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.NearbyFullScreenSkyLightManager;
import com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyByteSyncGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager$tryUpdateCurrDot$1$1;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleShortChainManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.shortbubble.DoubleCheckResponse;
import com.ss.android.ugc.aweme.container.c2.NearbyC2Fragment;
import com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel;
import com.ss.android.ugc.aweme.dylite_assistant.net.DyliteAssistantNetHelper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModelUtils;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.sky.FullScreenSkyLightManager;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketFollowViewModel;
import com.ss.android.ugc.aweme.homepage.api.constant.TabConstant$ShowBadgeResult;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachSideBarEntranceManager;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachSideBarTemplateNoticeStatus;
import com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachFunnelChartMobExtKt;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.StreakDataFinder;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.poi.dcard.DCardFeedComponent;
import com.ss.android.ugc.aweme.poi.dcard.poi.mallcard.component.PoiMallCardComponent;
import com.ss.android.ugc.aweme.poi.dcard.poi.shopcard.component.FeedShopCardComponent;
import com.ss.android.ugc.aweme.shortvideo.util.VideoMicroAppAnchorPermissionApi;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.BurningManInfo;
import com.ss.ugc.aweme.ImSocialEffectModel;
import com.ss.ugc.aweme.RandomGroupMemberInfo;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public class ALambdaS496S0200000_23 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(C0UVW c0uvw, C1021060cZJ c1021060cZJ, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0uvw;
        this.l0 = c1021060cZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(C973600bKl c973600bKl, NearbyC2FragmentV2 nearbyC2FragmentV2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c973600bKl;
        this.l1 = nearbyC2FragmentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(C973600bKl c973600bKl, NearbyC2Fragment nearbyC2Fragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = c973600bKl;
        this.l1 = nearbyC2Fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(C973600bKl c973600bKl, NearbyPageType nearbyPageType, int i) {
        super(1);
        this.$t = i;
        this.l0 = c973600bKl;
        this.l1 = nearbyPageType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(C973850bLA c973850bLA, HomepageRefreshParams homepageRefreshParams, int i) {
        super(1);
        this.$t = i;
        this.l0 = c973850bLA;
        this.l1 = homepageRefreshParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(C976690bPk c976690bPk, C976690bPk c976690bPk2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c976690bPk;
        this.l1 = c976690bPk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(C999310c0E c999310c0E, NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel, int i) {
        super(1);
        this.$t = i;
        this.l0 = c999310c0E;
        this.l1 = nearbyFullScreenFragmentPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(AbstractC1021500ca1 abstractC1021500ca1, C964830b6c c964830b6c, int i) {
        super(1);
        this.$t = i;
        this.l1 = abstractC1021500ca1;
        this.l0 = c964830b6c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(InterfaceC1659530tB6 interfaceC1659530tB6, DCardFeedComponent dCardFeedComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1659530tB6;
        this.l1 = dCardFeedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS496S0200000_23(View view, View view2, AbstractC1002860c5x<View> abstractC1002860c5x) {
        super(1);
        this.$t = abstractC1002860c5x;
        this.l0 = view;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(MediaTopAreaViewModel mediaTopAreaViewModel, RoomBaseContext roomBaseContext, int i) {
        super(1);
        this.$t = i;
        this.l1 = mediaTopAreaViewModel;
        this.l0 = roomBaseContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(NearbyC2DiamondBulletCard nearbyC2DiamondBulletCard, C980180bVN c980180bVN, int i) {
        super(1);
        this.$t = i;
        this.l1 = nearbyC2DiamondBulletCard;
        this.l0 = c980180bVN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS496S0200000_23(LiveDataNearbyGuide liveDataNearbyGuide, LiveDataNearbyGuide<T> liveDataNearbyGuide2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = liveDataNearbyGuide;
        this.l0 = liveDataNearbyGuide2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(GuessLikeContainer guessLikeContainer, C976470bPO c976470bPO, int i) {
        super(1);
        this.$t = i;
        this.l1 = guessLikeContainer;
        this.l0 = c976470bPO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(NearbyBottomDialogStruct nearbyBottomDialogStruct, C994360bsF c994360bsF, int i) {
        super(1);
        this.$t = i;
        this.l1 = nearbyBottomDialogStruct;
        this.l0 = c994360bsF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(NearbyBottomDialogStruct nearbyBottomDialogStruct, C995790buY c995790buY, int i) {
        super(1);
        this.$t = i;
        this.l0 = nearbyBottomDialogStruct;
        this.l1 = c995790buY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(NearbyBottomDialogStruct nearbyBottomDialogStruct, BulletLoadCallback bulletLoadCallback, int i) {
        super(1);
        this.$t = i;
        this.l0 = nearbyBottomDialogStruct;
        this.l1 = bulletLoadCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(DitoToolbarStyle ditoToolbarStyle, View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = ditoToolbarStyle;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(TrackManager trackManager, C967210bAS c967210bAS, int i) {
        super(1);
        this.$t = i;
        this.l1 = trackManager;
        this.l0 = c967210bAS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS496S0200000_23(AbsElement absElement, AbsElement<?> absElement2, JSONObject jSONObject) {
        super(1);
        this.$t = jSONObject;
        this.l0 = absElement;
        this.l1 = absElement2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(NearbyFeedColdCacheManager nearbyFeedColdCacheManager, C1001600c3v c1001600c3v, int i) {
        super(1);
        this.$t = i;
        this.l1 = nearbyFeedColdCacheManager;
        this.l0 = c1001600c3v;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(NearbyC2FeedPreloadManager nearbyC2FeedPreloadManager, HomepageRefreshParams homepageRefreshParams, int i) {
        super(1);
        this.$t = i;
        this.l1 = nearbyC2FeedPreloadManager;
        this.l0 = homepageRefreshParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel, C999310c0E c999310c0E, int i) {
        super(1);
        this.$t = i;
        this.l1 = nearbyFullScreenFragmentPanel;
        this.l0 = c999310c0E;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS496S0200000_23(DyliteAssistantNetHelper dyliteAssistantNetHelper, DyliteAssistantNetHelper dyliteAssistantNetHelper2, Function1<? super String, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = dyliteAssistantNetHelper;
        this.l0 = dyliteAssistantNetHelper2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(Aweme aweme, NearbyFeedCardReporter nearbyFeedCardReporter, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = nearbyFeedCardReporter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(Video video, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = video;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(FullScreenSkyLightManager fullScreenSkyLightManager, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = fullScreenSkyLightManager;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(LifeNoticeStruct lifeNoticeStruct, NearbySyncData nearbySyncData, int i) {
        super(1);
        this.$t = i;
        this.l0 = lifeNoticeStruct;
        this.l1 = nearbySyncData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct2, int i) {
        super(1);
        this.$t = i;
        this.l1 = nearbyGeneralBubbleStruct;
        this.l0 = nearbyGeneralBubbleStruct2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(DCardFeedComponent dCardFeedComponent, C1011330cJc c1011330cJc, int i) {
        super(1);
        this.$t = i;
        this.l1 = dCardFeedComponent;
        this.l0 = c1011330cJc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(PoiMallCardComponent poiMallCardComponent, C1011330cJc c1011330cJc, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiMallCardComponent;
        this.l0 = c1011330cJc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(FeedShopCardComponent feedShopCardComponent, C1011330cJc c1011330cJc, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedShopCardComponent;
        this.l0 = c1011330cJc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS496S0200000_23(Map map, Map<String, Integer> map2, List<C968010bBk> list) {
        super(1);
        this.$t = list;
        this.l0 = map;
        this.l1 = map2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS496S0200000_23(kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r4, android.content.Context r5) {
        /*
            r2 = this;
            r2.$t = r5
            int r5 = 38 - r5
            if (r5 == 0) goto L10
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS496S0200000_23.<init>(kotlin.jvm.functions.Function1, android.content.Context, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS496S0200000_23(Function1 function1, Function1<? super BurningManInfo, Unit> function12, ImSocialEffectModel imSocialEffectModel) {
        super(1);
        this.$t = imSocialEffectModel;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS496S0200000_23(Function1 function1, Function1<? super C963490b4S, Unit> function12, Function1<? super String, Unit> function13) {
        super(1);
        this.$t = function13;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS496S0200000_23(Function1 function1, Function1<? super String, Unit> function12, Function3<? super VideoMicroAppAnchorPermissionApi.CheckResult, ? super String, ? super String, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS496S0200000_23(Function2 function2, Function2<? super CubeConfig, ? super Throwable, Unit> function22, CubeConfig cubeConfig) {
        super(1);
        this.$t = cubeConfig;
        this.l1 = function2;
        this.l0 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(Ref.BooleanRef booleanRef, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, int i) {
        super(1);
        this.$t = i;
        this.l1 = booleanRef;
        this.l0 = nearbyGeneralBubbleStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(Ref.BooleanRef booleanRef, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.l0 = booleanRef;
        this.l1 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS496S0200000_23(JSONObject jSONObject, JSONObject jSONObject2, AbsElement<?> absElement) {
        super(1);
        this.$t = absElement;
        this.l1 = jSONObject;
        this.l0 = jSONObject2;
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
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x027c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$32(kotlin.jvm.internal.ALambdaS496S0200000_23 r36, java.lang.Object r37) {
        /*
            Method dump skipped, instructions count: 2466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS496S0200000_23.invoke$32(kotlin.jvm.internal.ALambdaS496S0200000_23, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        Throwable th = (Throwable) obj;
        Function2 function2 = (Function2) aLambdaS496S0200000_23.l1;
        if (function2 != null) {
            function2.invoke((CubeConfig) aLambdaS496S0200000_23.l0, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        final String str = (String) obj;
        NearbyC2DialogHelper nearbyC2DialogHelper = (NearbyC2DialogHelper) aLambdaS496S0200000_23.l1;
        final InterfaceC973680bKt interfaceC973680bKt = (InterfaceC973680bKt) aLambdaS496S0200000_23.l0;
        Intrinsics.checkNotNull(str);
        ((Handler) nearbyC2DialogHelper.LJFF.getValue()).post(new Runnable() { // from class: X.0bij
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                final JSONObject jSONObject = new JSONObject();
                jSONObject.put("view_id", str);
                InterfaceC988490bim interfaceC988490bimLIZ = C988970bjY.LIZIZ.LIZ(interfaceC973680bKt);
                if (interfaceC988490bimLIZ != null) {
                    interfaceC988490bimLIZ.LJIIIZ(new InterfaceC978770bT6(jSONObject) { // from class: X.0bkK
                        public final JSONObject LIZ;

                        @Override // X.InterfaceC978770bT6
                        public final String getName() {
                            return "nearbyQueryHalfScreenParam";
                        }

                        @Override // X.InterfaceC978770bT6
                        public final Object getParams() {
                            return this.LIZ;
                        }

                        {
                            this.LIZ = jSONObject;
                        }
                    });
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        if (((LiveDataNearbyGuide) aLambdaS496S0200000_23.l1).c.LIZLLL.invoke(obj).booleanValue()) {
            ((Function0) aLambdaS496S0200000_23.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        final Throwable th = (Throwable) obj;
        final GuessLikeContainer guessLikeContainer = (GuessLikeContainer) aLambdaS496S0200000_23.l1;
        final C976470bPO c976470bPO = (C976470bPO) aLambdaS496S0200000_23.l0;
        TimonTransmit.android_view_View_post(guessLikeContainer, new Runnable() { // from class: X.0bmx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c976470bPO.LJIIIIZZ = System.currentTimeMillis();
                GuessLikeContainer guessLikeContainer2 = guessLikeContainer;
                SmartRefreshLayout smartRefreshLayout = guessLikeContainer2.h;
                if (smartRefreshLayout != null) {
                    smartRefreshLayout.finishLoadMore();
                }
                guessLikeContainer2.e = false;
                if (guessLikeContainer.l != null) {
                    GuessLikeFeedRequestVM.Yk1(c976470bPO, false, false, th);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        Throwable th = (Throwable) obj;
        Function2 function2 = (Function2) aLambdaS496S0200000_23.l1;
        if (function2 != null) {
            function2.invoke((CubeConfig) aLambdaS496S0200000_23.l0, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        final Throwable th = (Throwable) obj;
        final GuessLikeContainer guessLikeContainer = (GuessLikeContainer) aLambdaS496S0200000_23.l1;
        final C976470bPO c976470bPO = (C976470bPO) aLambdaS496S0200000_23.l0;
        TimonTransmit.android_view_View_post(guessLikeContainer, new Runnable() { // from class: X.0bn3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c976470bPO.LJIIIIZZ = System.currentTimeMillis();
                guessLikeContainer.e = false;
                if (guessLikeContainer.l != null) {
                    GuessLikeFeedRequestVM.Yk1(c976470bPO, false, false, th);
                }
                guessLikeContainer.LJIJI();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        final Bitmap bitmap = (Bitmap) obj;
        final View view = (View) aLambdaS496S0200000_23.l0;
        final AbstractC1002860c5x abstractC1002860c5x = (AbstractC1002860c5x) aLambdaS496S0200000_23.l1;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0c5z
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Drawable bitmapDrawable;
                View view2 = view;
                if (abstractC1002860c5x.LJ("background-color") != null) {
                    C1002910c62 c1002910c62 = (C1002910c62) abstractC1002860c5x.LJ("background-color");
                    Intrinsics.checkNotNull(c1002910c62);
                    bitmapDrawable = new LayerDrawable(new Drawable[]{new BitmapDrawable(view.getResources(), bitmap), new ColorDrawable(c1002910c62.LIZJ)});
                } else {
                    bitmapDrawable = new BitmapDrawable(view.getResources(), bitmap);
                }
                view2.setBackground(bitmapDrawable);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final View view = (View) aLambdaS496S0200000_23.l0;
        final AbstractC1002860c5x abstractC1002860c5x = (AbstractC1002860c5x) aLambdaS496S0200000_23.l1;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0c5y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1002910c62 c1002910c62 = (C1002910c62) abstractC1002860c5x.LJ("background-color");
                if (c1002910c62 != null) {
                    View view2 = view;
                    if (c1002910c62.LIZIZ) {
                        view2.setBackground(c1002910c62.LIZ());
                    } else {
                        view2.setBackgroundColor(c1002910c62.LIZJ);
                    }
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        C984020bbZ c984020bbZ = (C984020bbZ) obj;
        if (Intrinsics.areEqual(((C999310c0E) aLambdaS496S0200000_23.l0).n.getValue(), Boolean.FALSE)) {
            ((NearbyFullScreenFragmentPanel) aLambdaS496S0200000_23.l1).h(c984020bbZ, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LiveData) ((RedPacketFollowViewModel) aLambdaS496S0200000_23.l1).b.getValue()).setValue(it);
        ((Function1) aLambdaS496S0200000_23.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RelationLog.i("Social_Friends_MateApplyNoticeLongClickMenuHelper", "addHighlightPopoverItem onClick");
        ((Function0) aLambdaS496S0200000_23.l1).invoke();
        ((Function0) aLambdaS496S0200000_23.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        C1011290cJY result = (C1011290cJY) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ALog.i(((DCardFeedComponent) aLambdaS496S0200000_23.l1).j, "handle general intent succeed.");
        ((C1011330cJc) aLambdaS496S0200000_23.l0).LIZIZ.invoke(result);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        C370490EXs it = (C370490EXs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((C973600bKl) aLambdaS496S0200000_23.l0).LIZIZ.showLoading()) {
            FeedSwipeRefreshLayout feedSwipeRefreshLayout = ((NearbyC2FragmentV2) aLambdaS496S0200000_23.l1).A;
            if (feedSwipeRefreshLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                feedSwipeRefreshLayout = null;
            }
            feedSwipeRefreshLayout.LJIIIIZZ(false, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        ((Boolean) obj).booleanValue();
        if (((C973600bKl) aLambdaS496S0200000_23.l0).LIZIZ.showLoading()) {
            FeedSwipeRefreshLayout feedSwipeRefreshLayout = ((NearbyC2FragmentV2) aLambdaS496S0200000_23.l1).A;
            if (feedSwipeRefreshLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                feedSwipeRefreshLayout = null;
            }
            feedSwipeRefreshLayout.LJIIIIZZ(false, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        NearbyC2CommonRequestParams build = (NearbyC2CommonRequestParams) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.setCommonTransInfo(((C973850bLA) aLambdaS496S0200000_23.l0).LJ);
        build.setGuideParam(((C973850bLA) aLambdaS496S0200000_23.l0).LIZLLL);
        build.setRefresh(((HomepageRefreshParams) aLambdaS496S0200000_23.l1).toJSONStr());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        C976430bPK c976430bPK;
        List<Integer> list;
        NearbyC2ResourceRequestParams build = (NearbyC2ResourceRequestParams) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        Object obj2 = ((C973600bKl) aLambdaS496S0200000_23.l0).LIZJ;
        String str = null;
        if ((obj2 instanceof C976430bPK) && (c976430bPK = (C976430bPK) obj2) != null && (list = c976430bPK.LIZIZ) != null) {
            build.setRequestResourceType(C021S.LJI(list).toString());
        }
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL((NearbyPageType) aLambdaS496S0200000_23.l1);
        if (c993790brKLJIIL != null) {
            str = c993790brKLJIIL.LJIIIZ;
        }
        build.setResourceTranceInfo(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        C997570bxQ c997570bxQLIZIZ;
        Context it = (Context) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C977190bQY c977190bQY = ((GuessLikeLiveProductInfoPresent) aLambdaS496S0200000_23.l1).a.u;
        if (c977190bQY != null && (c997570bxQLIZIZ = c977190bQY.LIZIZ()) != null) {
            Context context = ((TagsContainer) aLambdaS496S0200000_23.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return c997570bxQLIZIZ.LJFF(context);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        TrackManager trackManager = (TrackManager) aLambdaS496S0200000_23.l1;
        C967210bAS c967210bAS = (C967210bAS) aLambdaS496S0200000_23.l0;
        int i = c967210bAS.LIZ;
        String strValueOf = String.valueOf(baseResponse.status_msg);
        String strValueOf2 = String.valueOf(baseResponse.status_code);
        trackManager.getClass();
        TrackManager.LIZIZ(c967210bAS, i, strValueOf, strValueOf2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        boolean zBooleanValue;
        ((Boolean) obj).booleanValue();
        MediaTopAreaViewModel mediaTopAreaViewModel = (MediaTopAreaViewModel) aLambdaS496S0200000_23.l1;
        Boolean boolLIZ = ((RoomBaseContext) aLambdaS496S0200000_23.l0).Zk1().LIZLLL().LIZ();
        if (boolLIZ != null) {
            zBooleanValue = boolLIZ.booleanValue();
        } else {
            zBooleanValue = true;
        }
        mediaTopAreaViewModel.r.setValue(Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        String strLIZLLL;
        NearbyPageType it = (NearbyPageType) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C1002590c5W.LIZIZ(NearbyPageType.TAB_NEARBY).isFullScreen()) {
            Aweme aweme = (Aweme) aLambdaS496S0200000_23.l1;
            if (aweme != null) {
                strLIZLLL = NearbyC2CardMobUtils.LIZLLL(aweme);
            } else {
                strLIZLLL = UGCMonitor.TYPE_VIDEO;
            }
            ((Function2) aLambdaS496S0200000_23.l0).invoke("feed_type", strLIZLLL);
        }
        ((Function2) aLambdaS496S0200000_23.l0).invoke("life_homepage_fresh_type", MobUtil.LIZLLL((Aweme) aLambdaS496S0200000_23.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS496S0200000_23.l1;
            if (!booleanRef.element) {
                booleanRef.element = true;
                boolean z = NearbyGeneralBubbleShortChainManager.LIZIZ;
                NearbyGeneralBubbleStruct bubbleStruct = (NearbyGeneralBubbleStruct) aLambdaS496S0200000_23.l0;
                Intrinsics.checkNotNullParameter(bubbleStruct, "bubbleStruct");
                NearbyByteSyncGeneralBubbleManager.LIZJ(bubbleStruct);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        int iIntValue;
        ((Number) obj).intValue();
        MediaTopAreaViewModel mediaTopAreaViewModel = (MediaTopAreaViewModel) aLambdaS496S0200000_23.l1;
        Integer numLIZ = ((RoomBaseContext) aLambdaS496S0200000_23.l0).al1().LIZLLL().LIZ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        mediaTopAreaViewModel.g.setValue(Integer.valueOf(iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        Integer style;
        NearbyHalfScreenStruct halfScreen;
        C995440btz build = (C995440btz) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        NearbyBottomDialogStruct nearbyBottomDialogStruct = (NearbyBottomDialogStruct) aLambdaS496S0200000_23.l1;
        String str = null;
        if (nearbyBottomDialogStruct != null && (halfScreen = nearbyBottomDialogStruct.getHalfScreen()) != null) {
            style = halfScreen.getStyle();
        } else {
            style = null;
        }
        build.LIZJ = C547560LSt.LIZIZ(0, style);
        C994360bsF c994360bsF = (C994360bsF) aLambdaS496S0200000_23.l0;
        if (c994360bsF != null) {
            str = c994360bsF.LIZ;
        }
        if (str == null) {
            str = "";
        }
        build.LIZLLL = str;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        ((DyliteAssistantNetHelper) aLambdaS496S0200000_23.l1).LIZ.set(false);
        Function1 function1 = (Function1) aLambdaS496S0200000_23.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorMsg = ");
        sb.append(((Throwable) obj).getMessage());
        function1.invoke(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FamiliarFeedModelUtils familiarFeedModelUtils = FamiliarFeedModelUtils.INSTANCE;
        FamiliarFeedList data = ((BaseFamiliarModel) aLambdaS496S0200000_23.l1).getData();
        Function1 function1 = (Function1) aLambdaS496S0200000_23.l0;
        familiarFeedModelUtils.getClass();
        return Boolean.valueOf(FamiliarFeedModelUtils.LJFF(data, it, function1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FamiliarFeedModelUtils familiarFeedModelUtils = FamiliarFeedModelUtils.INSTANCE;
        FamiliarFeedList data = ((BaseFamiliarModel) aLambdaS496S0200000_23.l1).getData();
        Function1 function1 = (Function1) aLambdaS496S0200000_23.l0;
        familiarFeedModelUtils.getClass();
        return Boolean.valueOf(FamiliarFeedModelUtils.LJFF(data, it, function1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        Video it = (Video) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLIZIZ = C20047613Pj.LIZIZ((Video) aLambdaS496S0200000_23.l1);
        String aid = ((Aweme) aLambdaS496S0200000_23.l0).getAid();
        if (aid == null) {
            aid = "";
        }
        return new Pair(strLIZIZ, aid);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        Uri uri = (Uri) obj;
        Intrinsics.checkNotNullParameter(uri, "uri");
        NearbyC2DiamondBulletCard nearbyC2DiamondBulletCard = (NearbyC2DiamondBulletCard) aLambdaS496S0200000_23.l1;
        C980180bVN c980180bVN = (C980180bVN) aLambdaS496S0200000_23.l0;
        nearbyC2DiamondBulletCard.getClass();
        ALambdaS297S0300000_23 aLambdaS297S0300000_23 = new ALambdaS297S0300000_23(nearbyC2DiamondBulletCard, c980180bVN, uri, 4);
        if (NearbyC2DiamondLynxLoadAsyncExp.LIZ()) {
            C995940bun.LIZ.LIZ(ExecutorType.COMPUTE_HIGH_LEVEL, aLambdaS297S0300000_23);
        } else {
            aLambdaS297S0300000_23.invoke();
            nearbyC2DiamondBulletCard.LIZLLL(c980180bVN);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        InterfaceC1021410cZs it = (InterfaceC1021410cZs) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            return it.LIZIZ((AbstractC1021500ca1) aLambdaS496S0200000_23.l1, (C964830b6c) aLambdaS496S0200000_23.l0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tou.MsgReachVerifier$clientVerifyResult$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        C970100bF7 setState = (C970100bF7) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean boolValueOf = Boolean.valueOf(ImBanInfoManager.LIZIZ());
        Boolean boolValueOf2 = Boolean.valueOf(((Ref.BooleanRef) aLambdaS496S0200000_23.l0).element);
        Boolean bool = (Boolean) aLambdaS496S0200000_23.l1;
        setState.getClass();
        return new C970100bF7(boolValueOf, boolValueOf2, bool);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        C15NB data = (C15NB) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        C970260bFN c970260bFN = new C970260bFN((Conversation) aLambdaS496S0200000_23.l1, data);
        StreakDataFinder streakDataFinder = StreakDataFinder.LIZ;
        ALambdaS548S0200000_23 aLambdaS548S0200000_23 = new ALambdaS548S0200000_23((Function1) aLambdaS496S0200000_23.l0, (Function1<? super C970260bFN, Unit>) c970260bFN, (C970260bFN) 27);
        streakDataFinder.getClass();
        StreakDataFinder.LIZIZ(aLambdaS548S0200000_23);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        C15NB data = (C15NB) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        ThreadExtensionKt.LIZ(new ALambdaS548S0200000_23((Function1) aLambdaS496S0200000_23.l0, (Function1<? super C970260bFN, Unit>) new C970260bFN((Conversation) aLambdaS496S0200000_23.l1, data), (C970260bFN) 28));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        C1011290cJY result = (C1011290cJY) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        String str = ((DCardFeedComponent) aLambdaS496S0200000_23.l1).j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle general intent failed, errMsg: ");
        sb.append(result.LIZIZ);
        ALog.w(str, StringBuilderCache.release(sb));
        ((C1011330cJc) aLambdaS496S0200000_23.l0).LIZIZ.invoke(result);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        boolean z;
        C1010520cIJ info = (C1010520cIJ) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        if (CollectionsKt__MutableCollectionsKt.removeAll((List) ((PoiMallCardComponent) aLambdaS496S0200000_23.l1).f11692m, (Function1) new ALambdaS907S0100000_23((C1011330cJc) aLambdaS496S0200000_23.l0, 447))) {
            info.getClass();
            info.LJ = "already_leave_or_arrive_new";
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        boolean z;
        C1010520cIJ info = (C1010520cIJ) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        if (CollectionsKt__MutableCollectionsKt.removeAll((List) ((FeedShopCardComponent) aLambdaS496S0200000_23.l1).l, (Function1) new ALambdaS907S0100000_23((C1011330cJc) aLambdaS496S0200000_23.l0, 448))) {
            info.getClass();
            info.LJ = "already_leave_or_arrive_new";
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        C963490b4S c963490b4S = (C963490b4S) obj;
        if (c963490b4S.LIZLLL()) {
            ((Function1) aLambdaS496S0200000_23.l1).invoke(c963490b4S);
        } else {
            Function1 function1 = (Function1) aLambdaS496S0200000_23.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("errorMsg = ");
            sb.append(c963490b4S.LIZIZ());
            sb.append(", ");
            sb.append(c963490b4S.LIZJ());
            function1.invoke(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        final C988930bjU c988930bjU = (C988930bjU) obj;
        NearbyC2DialogHelper nearbyC2DialogHelper = (NearbyC2DialogHelper) aLambdaS496S0200000_23.l1;
        final InterfaceC973680bKt interfaceC973680bKt = (InterfaceC973680bKt) aLambdaS496S0200000_23.l0;
        Intrinsics.checkNotNull(c988930bjU);
        ((Handler) nearbyC2DialogHelper.LJFF.getValue()).postDelayed(new Runnable() { // from class: X.0bjM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                final JSONObject jSONObject = new JSONObject();
                jSONObject.put("view_id", c988930bjU.LIZ);
                jSONObject.put("data", c988930bjU.LIZIZ);
                jSONObject.put("dialog_state", c988930bjU.LIZJ);
                InterfaceC988490bim interfaceC988490bimLIZ = C988970bjY.LIZIZ.LIZ(interfaceC973680bKt);
                if (interfaceC988490bimLIZ != null) {
                    interfaceC988490bimLIZ.LJIIIZ(new InterfaceC978770bT6(jSONObject) { // from class: X.0bkJ
                        public final JSONObject LIZ;

                        @Override // X.InterfaceC978770bT6
                        public final String getName() {
                            return "playDiamondAnimation";
                        }

                        @Override // X.InterfaceC978770bT6
                        public final Object getParams() {
                            return this.LIZ;
                        }

                        {
                            this.LIZ = jSONObject;
                        }
                    });
                }
            }
        }, 300L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        final C988470bik c988470bik = (C988470bik) obj;
        NearbyC2DialogHelper nearbyC2DialogHelper = (NearbyC2DialogHelper) aLambdaS496S0200000_23.l1;
        final InterfaceC973680bKt interfaceC973680bKt = (InterfaceC973680bKt) aLambdaS496S0200000_23.l0;
        Intrinsics.checkNotNull(c988470bik);
        ((Handler) nearbyC2DialogHelper.LJFF.getValue()).postDelayed(new Runnable() { // from class: X.0bid
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                final JSONObject jSONObject = new JSONObject();
                jSONObject.put("view_id", c988470bik.LIZ);
                Integer num = c988470bik.LIZIZ;
                if (num != null) {
                    jSONObject.put("state", num.intValue());
                }
                InterfaceC988490bim interfaceC988490bimLIZ = C988970bjY.LIZIZ.LIZ(interfaceC973680bKt);
                if (interfaceC988490bimLIZ != null) {
                    interfaceC988490bimLIZ.LJIIIZ(new InterfaceC978770bT6(jSONObject) { // from class: X.0bkI
                        public final JSONObject LIZ;

                        @Override // X.InterfaceC978770bT6
                        public final String getName() {
                            return "highLightDiamond";
                        }

                        @Override // X.InterfaceC978770bT6
                        public final Object getParams() {
                            return this.LIZ;
                        }

                        {
                            this.LIZ = jSONObject;
                        }
                    });
                }
            }
        }, 300L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        Integer style;
        String id;
        Integer numValueOf;
        NearbyHalfScreenStruct halfScreen;
        NearbyHalfScreenStruct halfScreen2;
        NearbyHalfScreenStruct halfScreen3;
        NearbyHalfScreenStruct halfScreen4;
        C995440btz build = (C995440btz) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        NearbyBottomDialogStruct nearbyBottomDialogStruct = (NearbyBottomDialogStruct) aLambdaS496S0200000_23.l0;
        Boolean boolValueOf = null;
        if (nearbyBottomDialogStruct != null && (halfScreen4 = nearbyBottomDialogStruct.getHalfScreen()) != null) {
            style = halfScreen4.getStyle();
        } else {
            style = null;
        }
        build.LIZJ = C547560LSt.LIZIZ(0, style);
        NearbyBottomDialogStruct nearbyBottomDialogStruct2 = ((C995790buY) aLambdaS496S0200000_23.l1).LIZ.LJFF;
        if (nearbyBottomDialogStruct2 != null && (halfScreen3 = nearbyBottomDialogStruct2.getHalfScreen()) != null) {
            id = halfScreen3.getId();
        } else {
            id = null;
        }
        if (id == null) {
            id = "";
        }
        build.LIZLLL = id;
        NearbyBottomDialogStruct nearbyBottomDialogStruct3 = (NearbyBottomDialogStruct) aLambdaS496S0200000_23.l0;
        if (nearbyBottomDialogStruct3 != null && (halfScreen2 = nearbyBottomDialogStruct3.getHalfScreen()) != null) {
            numValueOf = Integer.valueOf(halfScreen2.getDataFrom());
        } else {
            numValueOf = null;
        }
        build.LJ = numValueOf;
        NearbyBottomDialogStruct nearbyBottomDialogStruct4 = ((C995790buY) aLambdaS496S0200000_23.l1).LIZ.LJFF;
        if (nearbyBottomDialogStruct4 != null && (halfScreen = nearbyBottomDialogStruct4.getHalfScreen()) != null) {
            boolValueOf = Boolean.valueOf(halfScreen.isColdStart());
        }
        build.LJFF = Boolean.valueOf(C547560LSt.LIZLLL(boolValueOf, false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        boolean z;
        C968020bBl lynxConfig = (C968020bBl) obj;
        Intrinsics.checkNotNullParameter(lynxConfig, "lynxConfig");
        String strLIZIZ = lynxConfig.LIZIZ();
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            int iLIZ = lynxConfig.LIZ();
            while (true) {
                Object obj2 = ((Map) aLambdaS496S0200000_23.l0).get(strLIZIZ);
                if (obj2 == null) {
                    obj2 = 0;
                }
                if (iLIZ <= ((Number) obj2).intValue()) {
                    break;
                }
                List list = (List) aLambdaS496S0200000_23.l1;
                Object obj3 = ((Map) aLambdaS496S0200000_23.l0).get(strLIZIZ);
                if (obj3 == null) {
                    obj3 = 0;
                }
                int iIntValue = ((Number) obj3).intValue();
                if (lynxConfig.LIZJ() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                list.add(new C968010bBk(strLIZIZ, iIntValue, z));
                Map map = (Map) aLambdaS496S0200000_23.l0;
                Object obj4 = map.get(strLIZIZ);
                if (obj4 == null) {
                    obj4 = 0;
                }
                map.put(strLIZIZ, Integer.valueOf(((Number) obj4).intValue() + 1));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        float fLIZIZ;
        Number number;
        Integer numLJFF;
        InterfaceC1909320zfz shapeDrawable = (InterfaceC1909320zfz) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        String backgroundColor = ((DitoToolbarStyle) aLambdaS496S0200000_23.l0).getBackgroundColor();
        if (backgroundColor != null && (numLJFF = C1910470zhq.LJFF(backgroundColor)) != null) {
            shapeDrawable.setSolidColor(numLJFF.intValue());
        }
        ((View) aLambdaS496S0200000_23.l1).setPadding(C1906080zal.LIZIZ(12), 0, C1906080zal.LIZIZ(12), 0);
        List<Float> radius = ((DitoToolbarStyle) aLambdaS496S0200000_23.l0).getRadius();
        if (radius != null && (number = (Number) CollectionsKt___CollectionsKt.firstOrNull((List) radius)) != null) {
            fLIZIZ = C1906080zal.LIZIZ(number);
        } else {
            fLIZIZ = 0.0f;
        }
        shapeDrawable.setCornerRadius(fLIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        int iIntValue;
        C781060Udh c781060UdhLIZIZ;
        List<Integer> listLIZIZ;
        C1013170cMa c1013170cMaLIZ;
        C781060Udh c781060UdhLIZIZ2;
        List<Integer> listLIZIZ2;
        Integer num;
        TrackManager trackManager = (TrackManager) aLambdaS496S0200000_23.l1;
        C967210bAS c967210bAS = (C967210bAS) aLambdaS496S0200000_23.l0;
        int i = c967210bAS.LIZ;
        String strValueOf = String.valueOf(((Throwable) obj).getMessage());
        trackManager.getClass();
        TrackManager.LIZIZ(c967210bAS, i, strValueOf, "0");
        final TrackManager trackManager2 = (TrackManager) aLambdaS496S0200000_23.l1;
        TransmitHandler transmitHandler = trackManager2.LIZIZ;
        final C967210bAS c967210bAS2 = (C967210bAS) aLambdaS496S0200000_23.l0;
        Runnable runnable = new Runnable() { // from class: X.0cMZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                trackManager2.LIZJ(c967210bAS2);
            }
        };
        int i2 = c967210bAS2.LIZ;
        C1013170cMa c1013170cMaLIZ2 = trackManager2.LIZ();
        if (c1013170cMaLIZ2 != null && (c781060UdhLIZIZ = c1013170cMaLIZ2.LIZIZ()) != null && (listLIZIZ = c781060UdhLIZIZ.LIZIZ()) != null && listLIZIZ.size() > 0 && (c1013170cMaLIZ = trackManager2.LIZ()) != null && (c781060UdhLIZIZ2 = c1013170cMaLIZ.LIZIZ()) != null && (listLIZIZ2 = c781060UdhLIZIZ2.LIZIZ()) != null && (num = listLIZIZ2.get(i2)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 2;
        }
        transmitHandler.postDelayed(runnable, iIntValue * 1000);
        ((C967210bAS) aLambdaS496S0200000_23.l0).LIZ++;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            NearbyByteSyncManager nearbyByteSyncManager = NearbyByteSyncManager.LIZ;
            final LifeNoticeStruct lifeNoticeStruct = (LifeNoticeStruct) aLambdaS496S0200000_23.l0;
            final NearbySyncData nearbySyncData = (NearbySyncData) aLambdaS496S0200000_23.l1;
            try {
                nearbySyncData.setSyncInitTime(NearbyByteSyncManager.LIZIZ);
                if (lifeNoticeStruct.getNoticeType() == -1) {
                    CrashlyticsWrapper.log(4, "NearbyByteSyncManager", "handleByteSyncMessage: notice is invalid");
                    NearbyByteSyncManager.LIZLLL(4, -1, nearbySyncData, null);
                } else {
                    nearbySyncData.setLogId(lifeNoticeStruct.getLogId());
                    nearbySyncData.setServiceTimeStamp(lifeNoticeStruct.getTimeStamp());
                    MainThreadExecutor.INSTANCE.execute(new Runnable() { // from class: X.0cAJ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            Integer numValueOf;
                            NearbyByteSyncManager nearbyByteSyncManager2 = NearbyByteSyncManager.LIZ;
                            LifeNoticeStruct lifeNoticeStruct2 = lifeNoticeStruct;
                            NearbySyncData syncData = nearbySyncData;
                            int noticeType = lifeNoticeStruct2.getNoticeType();
                            CopyOnWriteArrayList<InterfaceC1005820cAj> copyOnWriteArrayList = NearbyByteSyncManager.LIZLLL.get(Integer.valueOf(noticeType));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("notifyListener: type = ");
                            sb.append(noticeType);
                            sb.append(", listener = ");
                            if (copyOnWriteArrayList != null) {
                                numValueOf = Integer.valueOf(copyOnWriteArrayList.size());
                            } else {
                                numValueOf = null;
                            }
                            sb.append(numValueOf);
                            CrashlyticsWrapper.log(4, "NearbyByteSyncManager", StringBuilderCache.release(sb));
                            if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                                Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("biz_id", String.valueOf(lifeNoticeStruct2.getBizId())));
                                String strLIZJ = C1005810cAi.LIZJ(lifeNoticeStruct2.getCacheSource());
                                Intrinsics.checkNotNullParameter(syncData, "syncData");
                                Iterator<InterfaceC1005830cAk> it = NearbyByteSyncManager.LJII.iterator();
                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                while (it.hasNext()) {
                                    InterfaceC1005830cAk next = it.next();
                                    if (next.LIZ(noticeType)) {
                                        next.LIZIZ(noticeType, syncData, strLIZJ, mapMapOf);
                                    }
                                }
                                Iterator<InterfaceC1005820cAj> it2 = copyOnWriteArrayList.iterator();
                                while (it2.hasNext()) {
                                    it2.next().LIZ(lifeNoticeStruct2.getRawData(), syncData, lifeNoticeStruct2);
                                }
                                return;
                            }
                            NearbyByteSyncManager.LIZLLL(3, noticeType, syncData, C1005810cAi.LIZJ(lifeNoticeStruct2.getCacheSource()));
                            BytesyncNoticeCacheManager bytesyncNoticeCacheManager = (BytesyncNoticeCacheManager) NearbyByteSyncManager.LJIIIIZZ.getValue();
                            if (bytesyncNoticeCacheManager != null) {
                                synchronized (bytesyncNoticeCacheManager) {
                                    try {
                                        int noticeType2 = lifeNoticeStruct2.getNoticeType();
                                        try {
                                            LifeNoticeStruct lifeNoticeStructCopy = lifeNoticeStruct2.copy(lifeNoticeStruct2.noticeType, lifeNoticeStruct2.rawData, lifeNoticeStruct2.logId, lifeNoticeStruct2.timeStamp, lifeNoticeStruct2.bizId, lifeNoticeStruct2.actionType, lifeNoticeStruct2.templateType, lifeNoticeStruct2.deleteCollectCardAid, lifeNoticeStruct2.bubbleData, lifeNoticeStruct2.linkType, lifeNoticeStruct2.leaveCardAid, lifeNoticeStruct2.nearbyData);
                                            lifeNoticeStructCopy.setCacheSource(1);
                                            try {
                                                Map<String, C1005590cAM> map = bytesyncNoticeCacheManager.LIZIZ.get(Integer.valueOf(noticeType2));
                                                if (map == null) {
                                                    map = new HashMap<>();
                                                    bytesyncNoticeCacheManager.LIZIZ.put(Integer.valueOf(noticeType2), map);
                                                }
                                                Iterator it3 = ((List) bytesyncNoticeCacheManager.LIZ.getValue()).iterator();
                                                while (it3.hasNext()) {
                                                    map.put((String) it3.next(), new C1005590cAM(lifeNoticeStructCopy, syncData));
                                                }
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("cache notice type ");
                                                sb2.append(noticeType2);
                                                CrashlyticsWrapper.log("BytesyncNoticeCache", StringBuilderCache.release(sb2));
                                            } catch (Throwable th) {
                                                th = th;
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas2.byt3.nea28", "hwitdup1", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.log(4, "NearbyByteSyncManager", "handleNearbyByteSyncMessage error.");
                NearbyByteSyncManager.LIZLLL(1, -1, nearbySyncData, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        C1001610c3w c1001610c3w = ((NearbyFeedColdCacheManager) aLambdaS496S0200000_23.l1).LJII.get((C1001600c3v) aLambdaS496S0200000_23.l0);
        NearbyFeedColdCacheManager nearbyFeedColdCacheManager = (NearbyFeedColdCacheManager) aLambdaS496S0200000_23.l1;
        C1001600c3v c1001600c3v = (C1001600c3v) aLambdaS496S0200000_23.l0;
        try {
            String json = GsonUtil.getGson().toJson(c1001610c3w);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            nearbyFeedColdCacheManager.LJI().storeString(c1001600c3v.LIZIZ(), json);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.f.op.ca.NearbyFeedColdCacheManager$saveCacheToKeva$disposable$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        String strDiamondTransParam;
        NearbyC2CommonRequestParams build = (NearbyC2CommonRequestParams) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
        build.setPageType(nearbyPageType.getServerCode());
        build.setLocationPermission(((NearbyC2FeedPreloadManager) aLambdaS496S0200000_23.l1).F);
        build.setCityCode(((NearbyC2FeedPreloadManager) aLambdaS496S0200000_23.l1).B);
        build.setRefresh(((HomepageRefreshParams) aLambdaS496S0200000_23.l0).toJSONStr());
        build.setDistrictCode(((NearbyC2FeedPreloadManager) aLambdaS496S0200000_23.l1).C);
        build.setLifeMallTrackParams("{}");
        C976390bPG c976390bPG = NearbyPageConfig.Companion;
        NearbyPageType nearbyPageType2 = ((NearbyC2FeedPreloadManager) aLambdaS496S0200000_23.l1).a;
        c976390bPG.getClass();
        NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType2);
        if (nearbyPageConfigLIZ != null) {
            strDiamondTransParam = nearbyPageConfigLIZ.diamondTransParam();
        } else {
            strDiamondTransParam = null;
        }
        if (strDiamondTransParam == null) {
            strDiamondTransParam = "";
        }
        build.setTransParam(strDiamondTransParam);
        build.setCommonTransInfo(null);
        build.setColdStart(true);
        if (C990340bll.LIZJ(nearbyPageType)) {
            build.setTransformerVersion(1);
        }
        NearbyC2CommonRequestParams.Companion.getClass();
        build.setControlParam(C975740bOD.LIZIZ(nearbyPageType));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        ((Boolean) obj).booleanValue();
        if (((C973600bKl) aLambdaS496S0200000_23.l0).LIZIZ.showLoading()) {
            FeedSwipeRefreshLayout feedSwipeRefreshLayout = ((NearbyC2Fragment) aLambdaS496S0200000_23.l1).H1;
            if (feedSwipeRefreshLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("refreshLayout");
                feedSwipeRefreshLayout = null;
            }
            feedSwipeRefreshLayout.LJIIIIZZ(false, true);
            C972830bJW<NearbyFeedColdCacheManager> c972830bJW = NearbyFeedColdCacheManager.LJIIJJI;
            NearbyFeedColdCacheManager nearbyFeedColdCacheManagerLIZ = C976530bPU.LIZ(((NearbyC2Fragment) aLambdaS496S0200000_23.l1).f7938m);
            if (nearbyFeedColdCacheManagerLIZ != null) {
                nearbyFeedColdCacheManagerLIZ.LIZIZ(NearbyFeedStyle.DUAL, new ALambdaS854S0100000_23((NearbyC2Fragment) aLambdaS496S0200000_23.l1, 318));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        NearbySettingResponse value;
        NearbyFullScreenSkyLightManager nearbyFullScreenSkyLightManager;
        boolean z = GrouponTabMovingReminder.LJII;
        if (((Boolean) C998980bzh.LJI().getFirst()).booleanValue() || Intrinsics.areEqual(((C999310c0E) aLambdaS496S0200000_23.l0).d.getValue(), Boolean.TRUE)) {
            C999310c0E c999310c0E = (C999310c0E) aLambdaS496S0200000_23.l0;
            if (c999310c0E.W && (value = c999310c0E.f.getValue()) != null && value.shouldFoldDiamond() && (nearbyFullScreenSkyLightManager = ((NearbyFullScreenFragmentPanel) aLambdaS496S0200000_23.l1).k4) != null && nearbyFullScreenSkyLightManager.LJIIZILJ > 0 && !C547560LSt.LIZLLL(Boolean.valueOf(((C999310c0E) aLambdaS496S0200000_23.l0).f2780Y), false)) {
                ((C999310c0E) aLambdaS496S0200000_23.l0).b1.setValue(2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        boolean z;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        Boolean bool = (Boolean) obj;
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            C990610bmC c990610bmCLLLZZIL = ((NearbyFullScreenFragmentPanel) aLambdaS496S0200000_23.l1).LLLZZIL();
            boolean zBooleanValue = bool.booleanValue();
            C999310c0E c999310c0E = ((NearbyFullScreenFragmentPanel) aLambdaS496S0200000_23.l1).l4;
            boolean z2 = false;
            if (c999310c0E != null && (mutableLiveData = c999310c0E.u1) != null && (value = mutableLiveData.getValue()) != null && value.intValue() != 2) {
                z = true;
            } else {
                z = false;
            }
            if (((NearbyFullScreenFragmentPanel) aLambdaS496S0200000_23.l1).LLZLI().getFullSwitchDidMountEvent().getValue() != null) {
                z2 = true;
            }
            C990690bmK c990690bmK = new C990690bmK(zBooleanValue, z, z2);
            c990610bmCLLLZZIL.getClass();
            c990610bmCLLLZZIL.b.setValue(c990690bmK);
            C984020bbZ value2 = ((C999310c0E) aLambdaS496S0200000_23.l0).f7929m.getValue();
            if (value2 != null) {
                ((NearbyFullScreenFragmentPanel) aLambdaS496S0200000_23.l1).h(value2, true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        ViewGroup viewGroup;
        View view;
        int i;
        C962580b2z c962580b2z = (C962580b2z) obj;
        if (!Intrinsics.areEqual(((FullScreenSkyLightManager) aLambdaS496S0200000_23.l1).LIZ.p.getValue(), Boolean.TRUE)) {
            float f = c962580b2z.LIZIZ;
            FullScreenSkyLightManager fullScreenSkyLightManager = (FullScreenSkyLightManager) aLambdaS496S0200000_23.l1;
            if (f != fullScreenSkyLightManager.LJIIIZ) {
                fullScreenSkyLightManager.LJIIJ = false;
                View view2 = fullScreenSkyLightManager.LJI;
                if (view2 != null) {
                    if (f > 0.0f) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    view2.setVisibility(i);
                }
                Context context = ((Fragment) aLambdaS496S0200000_23.l0).getContext();
                if (context != null) {
                    FullScreenSkyLightManager fullScreenSkyLightManager2 = (FullScreenSkyLightManager) aLambdaS496S0200000_23.l1;
                    Drawable drawableKQ = fullScreenSkyLightManager2.LIZIZ.LJIJ().KQ(context);
                    if (drawableKQ != null && (view = fullScreenSkyLightManager2.LJI) != null) {
                        view.setBackground(drawableKQ);
                    }
                }
                FullScreenSkyLightManager fullScreenSkyLightManager3 = (FullScreenSkyLightManager) aLambdaS496S0200000_23.l1;
                ViewGroup viewGroup2 = fullScreenSkyLightManager3.LIZJ;
                if (viewGroup2 != null && viewGroup2.getHeight() == 0 && (viewGroup = fullScreenSkyLightManager3.LIZJ) != null) {
                    viewGroup.setPadding(0, UnitUtils.dp2px(8.0d), 0, 0);
                }
                ((FullScreenSkyLightManager) aLambdaS496S0200000_23.l1).LJIIIZ = (int) c962580b2z.LIZIZ;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        String aid = (String) obj;
        Intrinsics.checkNotNullParameter(aid, "aid");
        IFeedDataContext iFeedDataContextFeedDataContext = ((InterfaceC1659530tB6) aLambdaS496S0200000_23.l0).feedDataContext();
        DCardFeedComponent dCardFeedComponent = (DCardFeedComponent) aLambdaS496S0200000_23.l1;
        iFeedDataContextFeedDataContext.LJIIJ(aid, "none");
        int awemePosition = iFeedDataContextFeedDataContext.getAwemePosition(aid);
        if (awemePosition >= 0) {
            String str = dCardFeedComponent.j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete aid failed! aid: ");
            sb.append(aid);
            sb.append(" at pos: ");
            sb.append(awemePosition);
            ALog.w(str, StringBuilderCache.release(sb));
            C083V c083v = new C083V();
            c083v.LIZ(-1);
            return c083v;
        }
        String str2 = dCardFeedComponent.j;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("delete aid: ");
        sb2.append(aid);
        ALog.i(str2, StringBuilderCache.release(sb2));
        C083V c083v2 = new C083V();
        c083v2.LIZ(0);
        return c083v2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        VideoMicroAppAnchorPermissionApi.CheckResult checkResult;
        VideoMicroAppAnchorPermissionApi.VideoPermissionCheckResponse videoPermissionCheckResponse = (VideoMicroAppAnchorPermissionApi.VideoPermissionCheckResponse) obj;
        C977660bRJ c977660bRJ = VideoMicroAppAnchorPermissionApi.CheckResult.Companion;
        int iLJJLIIIJLLLLLLLZ = videoPermissionCheckResponse.LJJLIIIJLLLLLLLZ();
        c977660bRJ.getClass();
        VideoMicroAppAnchorPermissionApi.CheckResult checkResult2 = VideoMicroAppAnchorPermissionApi.CheckResult.SUCCESS;
        if (iLJJLIIIJLLLLLLLZ == checkResult2.getValue()) {
            checkResult = checkResult2;
        } else {
            checkResult = VideoMicroAppAnchorPermissionApi.CheckResult.APP_NO_PERMISSION;
            if (iLJJLIIIJLLLLLLLZ != checkResult.getValue()) {
                checkResult = VideoMicroAppAnchorPermissionApi.CheckResult.USER_NO_PERMISSION;
                if (iLJJLIIIJLLLLLLLZ != checkResult.getValue()) {
                    checkResult = VideoMicroAppAnchorPermissionApi.CheckResult.SYSTEM_ERROR;
                }
            }
        }
        if (checkResult == checkResult2) {
            ((Function1) aLambdaS496S0200000_23.l1).invoke("check pass");
        } else {
            ((Function3) aLambdaS496S0200000_23.l0).invoke(checkResult, "check fail", videoPermissionCheckResponse.LJJLIIIJLJLI());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        Integer style;
        String id;
        Integer numValueOf;
        NearbyHalfScreenStruct halfScreen;
        NearbyHalfScreenStruct halfScreen2;
        NearbyHalfScreenStruct halfScreen3;
        NearbyHalfScreenStruct halfScreen4;
        C995440btz build = (C995440btz) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        NearbyBottomDialogStruct nearbyBottomDialogStruct = (NearbyBottomDialogStruct) aLambdaS496S0200000_23.l0;
        Boolean boolValueOf = null;
        if (nearbyBottomDialogStruct != null && (halfScreen4 = nearbyBottomDialogStruct.getHalfScreen()) != null) {
            style = halfScreen4.getStyle();
        } else {
            style = null;
        }
        build.LIZJ = C547560LSt.LIZIZ(0, style);
        NearbyBottomDialogStruct nearbyBottomDialogStruct2 = ((BulletLoadCallback) aLambdaS496S0200000_23.l1).a.LJFF;
        if (nearbyBottomDialogStruct2 != null && (halfScreen3 = nearbyBottomDialogStruct2.getHalfScreen()) != null) {
            id = halfScreen3.getId();
        } else {
            id = null;
        }
        if (id == null) {
            id = "";
        }
        build.LIZLLL = id;
        NearbyBottomDialogStruct nearbyBottomDialogStruct3 = (NearbyBottomDialogStruct) aLambdaS496S0200000_23.l0;
        if (nearbyBottomDialogStruct3 != null && (halfScreen2 = nearbyBottomDialogStruct3.getHalfScreen()) != null) {
            numValueOf = Integer.valueOf(halfScreen2.getDataFrom());
        } else {
            numValueOf = null;
        }
        build.LJ = numValueOf;
        NearbyBottomDialogStruct nearbyBottomDialogStruct4 = ((BulletLoadCallback) aLambdaS496S0200000_23.l1).a.LJFF;
        if (nearbyBottomDialogStruct4 != null && (halfScreen = nearbyBottomDialogStruct4.getHalfScreen()) != null) {
            boolValueOf = Boolean.valueOf(halfScreen.isColdStart());
        }
        build.LJFF = Boolean.valueOf(C547560LSt.LIZLLL(boolValueOf, false));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        Function0<Unit> function0;
        Function0<Unit> function02;
        Long l = (Long) obj;
        T01GameViewController t01GameViewController = (T01GameViewController) aLambdaS496S0200000_23.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLoop intervalRange ");
        sb.append(l);
        StringBuilderCache.release(sb);
        t01GameViewController.getClass();
        T01GameViewController t01GameViewController2 = (T01GameViewController) aLambdaS496S0200000_23.l1;
        Object obj2 = null;
        if (t01GameViewController2.LJIIJ) {
            t01GameViewController2.LJIIJ = false;
            Iterator it = ((List) aLambdaS496S0200000_23.l0).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                long j = ((C966480b9H) next).LIZJ;
                if (l != null && j == l.longValue() && l.longValue() != 0) {
                    obj2 = next;
                    break;
                }
            }
            C966480b9H c966480b9H = (C966480b9H) obj2;
            if (c966480b9H != null && (function02 = c966480b9H.LIZIZ) != null) {
                function02.invoke();
            }
        } else {
            Iterator it2 = ((List) aLambdaS496S0200000_23.l0).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                long j2 = ((C966480b9H) next2).LIZJ;
                if (l != null && j2 == l.longValue()) {
                    obj2 = next2;
                    break;
                }
            }
            C966480b9H c966480b9H2 = (C966480b9H) obj2;
            if (c966480b9H2 != null && (function0 = c966480b9H2.LIZIZ) != null) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        Integer style;
        String id;
        Integer numValueOf;
        NearbyHalfScreenStruct halfScreen;
        NearbyHalfScreenStruct halfScreen2;
        NearbyHalfScreenStruct halfScreen3;
        NearbyHalfScreenStruct halfScreen4;
        C995440btz build = (C995440btz) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZIZ = 1;
        NearbyBottomDialogStruct nearbyBottomDialogStruct = (NearbyBottomDialogStruct) aLambdaS496S0200000_23.l0;
        Boolean boolValueOf = null;
        if (nearbyBottomDialogStruct != null && (halfScreen4 = nearbyBottomDialogStruct.getHalfScreen()) != null) {
            style = halfScreen4.getStyle();
        } else {
            style = null;
        }
        build.LIZJ = C547560LSt.LIZIZ(0, style);
        NearbyBottomDialogStruct nearbyBottomDialogStruct2 = ((C995790buY) aLambdaS496S0200000_23.l1).LIZ.LJFF;
        if (nearbyBottomDialogStruct2 != null && (halfScreen3 = nearbyBottomDialogStruct2.getHalfScreen()) != null) {
            id = halfScreen3.getId();
        } else {
            id = null;
        }
        if (id == null) {
            id = "";
        }
        build.LIZLLL = id;
        NearbyBottomDialogStruct nearbyBottomDialogStruct3 = ((C995790buY) aLambdaS496S0200000_23.l1).LIZ.LJFF;
        if (nearbyBottomDialogStruct3 != null && (halfScreen2 = nearbyBottomDialogStruct3.getHalfScreen()) != null) {
            numValueOf = Integer.valueOf(halfScreen2.getDataFrom());
        } else {
            numValueOf = null;
        }
        build.LJ = numValueOf;
        NearbyBottomDialogStruct nearbyBottomDialogStruct4 = ((C995790buY) aLambdaS496S0200000_23.l1).LIZ.LJFF;
        if (nearbyBottomDialogStruct4 != null && (halfScreen = nearbyBottomDialogStruct4.getHalfScreen()) != null) {
            boolValueOf = Boolean.valueOf(halfScreen.isColdStart());
        }
        build.LJFF = Boolean.valueOf(C547560LSt.LIZLLL(boolValueOf, false));
        build.LJI = Boolean.valueOf(((C995790buY) aLambdaS496S0200000_23.l1).LIZ.LJIIIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        Integer intOrNull;
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HashMap<String, String> nearbyTrackParam = ((Aweme) aLambdaS496S0200000_23.l0).getNearbyTrackParam();
        String str = nearbyTrackParam.get("need_report");
        int i = 1;
        int iIntValue = 0;
        if (str != null && Boolean.parseBoolean(str)) {
            NearbyFeedStyle nearbyFeedStyleLJFF = C1002580c5V.LIZIZ.LIZ(((NearbyFeedCardReporter) aLambdaS496S0200000_23.l1).LIZ).LIZJ().LJFF();
            if (nearbyFeedStyleLJFF != null && nearbyFeedStyleLJFF.isDual()) {
                i = 2;
            }
            String aid = ((Aweme) aLambdaS496S0200000_23.l0).getAid();
            String strLIZJ = "";
            if (aid == null) {
                aid = "";
            }
            C972830bJW<NearbyTripGuideManager> c972830bJW = NearbyTripGuideManager.LJIIIZ;
            NearbyTripGuideManager nearbyTripGuideManagerLIZ = C981400bXL.LIZ(((NearbyFeedCardReporter) aLambdaS496S0200000_23.l1).LIZ);
            if (nearbyTripGuideManagerLIZ != null) {
                strLIZJ = nearbyTripGuideManagerLIZ.LIZJ();
            }
            String str2 = nearbyTrackParam.get("display_scene");
            if (str2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                iIntValue = intOrNull.intValue();
            }
            return ((NearbyFeedCardReporter) aLambdaS496S0200000_23.l1).LIZIZ.reportFeedCardShow(new C960690azw(Integer.valueOf(i), aid, strLIZJ, Integer.valueOf(iIntValue)));
        }
        Observable observableJust = Observable.just(new BaseResponse());
        Intrinsics.checkNotNull(observableJust);
        return observableJust;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        int pageType;
        NearbyGeneralBubbleStruct nearbyGeneralBubble;
        String bubbleId;
        String bubbleId2;
        String bubbleData;
        DoubleCheckResponse it = (DoubleCheckResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.getValid() && ((bubbleData = it.getBubbleData()) == null || bubbleData.length() == 0)) {
            NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
            NearbyGeneralBubbleManager.LJ((NearbyGeneralBubbleStruct) aLambdaS496S0200000_23.l1);
        } else if (!it.getValid() && StringUtilsKt.isNonNullOrEmpty(it.getBubbleData())) {
            NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLJ = C1004730c8y.LJ(it.getBubbleData());
            if (nearbyGeneralBubbleStructLJ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(((NearbyGeneralBubbleStruct) aLambdaS496S0200000_23.l0).getSource());
                sb.append("_double_check");
                nearbyGeneralBubbleStructLJ.setSource(StringBuilderCache.release(sb));
                nearbyGeneralBubbleStructLJ.setBlockStage(0);
                pageType = nearbyGeneralBubbleStructLJ.getPageType();
            } else {
                pageType = 0;
            }
            NearbyPageType nearbyPageTypeLJ = C979750bUg.LJ(pageType, 0);
            NearbyTabDotInfo nearbyTabDotInfoLJIIIZ = C1003980c7l.LJIIIZ(nearbyPageTypeLJ);
            if (nearbyTabDotInfoLJIIIZ != null) {
                nearbyGeneralBubble = nearbyTabDotInfoLJIIIZ.getNearbyGeneralBubble();
            } else {
                nearbyGeneralBubble = null;
            }
            if (nearbyGeneralBubbleStructLJ != null) {
                bubbleId = nearbyGeneralBubbleStructLJ.getBubbleId();
            } else {
                bubbleId = null;
            }
            if (nearbyGeneralBubble != null) {
                bubbleId2 = nearbyGeneralBubble.getBubbleId();
            } else {
                bubbleId2 = null;
            }
            if (!Intrinsics.areEqual(bubbleId, bubbleId2)) {
                CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "tryUpdateCurrDot false: invalid id");
            } else {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new NearbyGeneralBubbleManager$tryUpdateCurrDot$1$1(nearbyGeneralBubbleStructLJ, nearbyPageTypeLJ, null), 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$38(kotlin.jvm.internal.ALambdaS496S0200000_23 r10, java.lang.Object r11) {
        /*
            java.lang.Throwable r11 = (java.lang.Throwable) r11
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "cf_panel_first_vm, commit cf tag error, msg = "
            r1.append(r0)
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.SocialExtentionsKt.LIZ(r11)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1080120e6Z.LIZ(r0)
            boolean r0 = r11 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            r3 = 0
            if (r0 == 0) goto Lce
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r11 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r11
            if (r11 == 0) goto Lce
            java.lang.Object r2 = r11.getRawResponse()
        L26:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsStatusResponse
            if (r0 == 0) goto Lcb
            com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsStatusResponse r2 = (com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsStatusResponse) r2
            if (r2 == 0) goto L3b
            java.lang.Long r0 = r2.getSk2Onboard()
            if (r0 == 0) goto L3b
            long r0 = r0.longValue()
            com.ss.android.ugc.aweme.closefriends.OnboardingStatusManager.LIZIZ(r0)
        L3b:
            if (r2 == 0) goto Lc8
            java.util.List r0 = r2.getCfStatusList()
        L41:
            com.ss.android.ugc.aweme.closefriends.CloseFriendsRelationManager.LIZ(r0)
            if (r2 == 0) goto L7b
            java.util.List r0 = r2.getCfStatusList()
            if (r0 == 0) goto L7b
            int r1 = r0.size()
            r0 = 1
            if (r1 <= 0) goto L7b
            java.lang.Object r1 = r10.l1
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.invoke(r0)
            com.bytedance.dux.toast.DuxToastV2 r0 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
            java.lang.Object r1 = r10.l0
            android.content.Context r1 = (android.content.Context) r1
            if (r2 == 0) goto L68
            java.lang.String r3 = r2.status_msg
        L68:
            java.lang.String r2 = java.lang.String.valueOf(r3)
            r3 = 0
            r5 = 0
            r9 = 252(0xfc, float:3.53E-43)
            r4 = r3
            r6 = r5
            r7 = r3
            r8 = r5
            r10 = r3
            com.bytedance.dux.toast.DuxToastV2.makeShowSystemToast$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L78:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7b:
            java.lang.Object r1 = r10.l1
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.invoke(r0)
            if (r2 == 0) goto Lbc
            int r1 = r2.status_code
            r0 = 18
            if (r1 != r0) goto Lad
            java.lang.Object r1 = r10.l0
            android.content.Context r1 = (android.content.Context) r1
            r0 = 2131824736(0x7f111060, float:1.9282308E38)
            java.lang.String r3 = r1.getString(r0)
        L9a:
            com.bytedance.dux.toast.DuxToastV2 r1 = com.bytedance.dux.toast.DuxToastV2.INSTANCE
            java.lang.Object r2 = r10.l0
            android.content.Context r2 = (android.content.Context) r2
            r4 = 0
            r6 = 0
            r10 = 252(0xfc, float:3.53E-43)
            r5 = r4
            r7 = r6
            r8 = r4
            r9 = r6
            r11 = r4
            com.bytedance.dux.toast.DuxToastV2.makeShowSystemToast$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            goto L78
        Lad:
            java.lang.String r0 = r2.status_msg
            if (r0 == 0) goto Lbc
            int r0 = r0.length()
            if (r0 == 0) goto Lbc
            if (r2 == 0) goto L9a
            java.lang.String r3 = r2.status_msg
            goto L9a
        Lbc:
            java.lang.Object r1 = r10.l0
            android.content.Context r1 = (android.content.Context) r1
            r0 = 2131824749(0x7f11106d, float:1.9282335E38)
            java.lang.String r3 = r1.getString(r0)
            goto L9a
        Lc8:
            r0 = r3
            goto L41
        Lcb:
            r2 = r3
            goto L3b
        Lce:
            r2 = r3
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS496S0200000_23.invoke$38(kotlin.jvm.internal.ALambdaS496S0200000_23, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        long jLongValue;
        try {
            if (!((Boolean) obj).booleanValue()) {
                IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "getBurnningManInfo no BurnningMan", null);
                Function1 function1 = (Function1) aLambdaS496S0200000_23.l1;
                BurningManInfo burningManInfo = new BurningManInfo(false, null, null, -1, -1);
                burningManInfo.setSuc(true);
                burningManInfo.setStatus(false);
                function1.invoke(burningManInfo);
            } else if (((ImSocialEffectModel) aLambdaS496S0200000_23.l0).getConversationShortId() == null) {
                Function1 function12 = (Function1) aLambdaS496S0200000_23.l1;
                BurningManInfo burningManInfo2 = new BurningManInfo(false, null, null, -1, -1);
                burningManInfo2.setSuc(false);
                burningManInfo2.setStatus(false);
                burningManInfo2.setErrorMsg("conversationShortId is null");
                function12.invoke(burningManInfo2);
            } else {
                InterfaceC1726040uuN interfaceC1726040uuNLJIJJLI = C20553215Nv.LIZIZ.LJIJJLI();
                Long conversationShortId = ((ImSocialEffectModel) aLambdaS496S0200000_23.l0).getConversationShortId();
                if (conversationShortId != null) {
                    jLongValue = conversationShortId.longValue();
                } else {
                    jLongValue = 0;
                }
                interfaceC1726040uuNLJIJJLI.LJIILJJIL(jLongValue, new ALambdaS907S0100000_23((Function1) aLambdaS496S0200000_23.l1, (Function1<Object, ? extends Object>) 418));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ef.ImSocialEffectRepository$getBurnningManInfo$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBurnningManInfo error ");
            sb.append(e);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            Function1 function13 = (Function1) aLambdaS496S0200000_23.l1;
            BurningManInfo burningManInfo3 = new BurningManInfo(false, null, null, -1, -1);
            burningManInfo3.setSuc(false);
            burningManInfo3.setStatus(false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error ");
            sb2.append(e);
            burningManInfo3.setErrorMsg(StringBuilderCache.release(sb2));
            function13.invoke(burningManInfo3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        Integer style;
        String id;
        Integer numValueOf;
        NearbyHalfScreenStruct halfScreen;
        NearbyHalfScreenStruct halfScreen2;
        NearbyHalfScreenStruct halfScreen3;
        NearbyHalfScreenStruct halfScreen4;
        C995440btz build = (C995440btz) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZIZ = 1;
        NearbyBottomDialogStruct nearbyBottomDialogStruct = (NearbyBottomDialogStruct) aLambdaS496S0200000_23.l0;
        Boolean boolValueOf = null;
        if (nearbyBottomDialogStruct != null && (halfScreen4 = nearbyBottomDialogStruct.getHalfScreen()) != null) {
            style = halfScreen4.getStyle();
        } else {
            style = null;
        }
        build.LIZJ = C547560LSt.LIZIZ(0, style);
        NearbyBottomDialogStruct nearbyBottomDialogStruct2 = ((BulletLoadCallback) aLambdaS496S0200000_23.l1).a.LJFF;
        if (nearbyBottomDialogStruct2 != null && (halfScreen3 = nearbyBottomDialogStruct2.getHalfScreen()) != null) {
            id = halfScreen3.getId();
        } else {
            id = null;
        }
        if (id == null) {
            id = "";
        }
        build.LIZLLL = id;
        NearbyBottomDialogStruct nearbyBottomDialogStruct3 = ((BulletLoadCallback) aLambdaS496S0200000_23.l1).a.LJFF;
        if (nearbyBottomDialogStruct3 != null && (halfScreen2 = nearbyBottomDialogStruct3.getHalfScreen()) != null) {
            numValueOf = Integer.valueOf(halfScreen2.getDataFrom());
        } else {
            numValueOf = null;
        }
        build.LJ = numValueOf;
        NearbyBottomDialogStruct nearbyBottomDialogStruct4 = ((BulletLoadCallback) aLambdaS496S0200000_23.l1).a.LJFF;
        if (nearbyBottomDialogStruct4 != null && (halfScreen = nearbyBottomDialogStruct4.getHalfScreen()) != null) {
            boolValueOf = Boolean.valueOf(halfScreen.isColdStart());
        }
        build.LJFF = Boolean.valueOf(C547560LSt.LIZLLL(boolValueOf, false));
        build.LJI = Boolean.valueOf(((BulletLoadCallback) aLambdaS496S0200000_23.l1).a.LJIIIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$65(kotlin.jvm.internal.ALambdaS496S0200000_23 r5, java.lang.Object r6) {
        /*
            com.ss.android.ugc.aweme.setting.model.PopupResponse r6 = (com.ss.android.ugc.aweme.setting.model.PopupResponse) r6
            if (r6 == 0) goto Lbe
            java.util.List r0 = r6.LJJLIIIJLJLI()
            if (r0 == 0) goto Lbe
            java.util.List r0 = r6.LJJLIIIJLJLI()
            java.util.List r0 = X.C0G0D.LIZ(r0)
            int r0 = r0.size()
            if (r0 <= 0) goto Lbe
            com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthManager r0 = com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthManager.LIZ
            r0.getClass()
            java.util.List r1 = r6.LJJLIIIJLJLI()
            r0 = 0
            if (r1 == 0) goto Lbe
            java.lang.Object r4 = r1.get(r0)
            com.ss.android.ugc.aweme.setting.model.PopupSetting r4 = (com.ss.android.ugc.aweme.setting.model.PopupSetting) r4
            if (r4 == 0) goto Lbe
            com.ss.android.ugc.aweme.setting.model.PopupSetting$PopupText r0 = r4.LJJLIIJ()
            com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthManager.LJ = r0
            int r2 = r4.getCount()
            X.0Uk6 r3 = com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthManager.LIZLLL
            com.bytedance.keva.Keva r1 = r3.LIZ
            java.lang.String r0 = "amount_show_time_key"
            java.lang.String r0 = X.C785030Uk6.LIZ(r0)
            r1.storeInt(r0, r2)
            int r2 = r4.LJJLL()
            com.bytedance.keva.Keva r1 = r3.LIZ
            java.lang.String r0 = "interval_key"
            java.lang.String r0 = X.C785030Uk6.LIZ(r0)
            r1.storeInt(r0, r2)
            java.lang.String r2 = r4.LJJLJ()
            if (r2 == 0) goto L63
            com.bytedance.keva.Keva r1 = r3.LIZ
            java.lang.String r0 = "dialog_title_key"
            java.lang.String r0 = X.C785030Uk6.LIZ(r0)
            r1.storeString(r0, r2)
        L63:
            java.lang.String r2 = r4.LJJLIIIJLLLLLLLZ()
            if (r2 == 0) goto L74
            com.bytedance.keva.Keva r1 = r3.LIZ
            java.lang.String r0 = "dialog_content_key"
            java.lang.String r0 = X.C785030Uk6.LIZ(r0)
            r1.storeString(r0, r2)
        L74:
            java.lang.String r2 = r4.LJJLJLI()
            if (r2 == 0) goto L85
            com.bytedance.keva.Keva r1 = r3.LIZ
            java.lang.String r0 = "dialog_positive_key"
            java.lang.String r0 = X.C785030Uk6.LIZ(r0)
            r1.storeString(r0, r2)
        L85:
            java.lang.String r2 = r4.LJJLIIIJLJLI()
            if (r2 == 0) goto L96
            com.bytedance.keva.Keva r1 = r3.LIZ
            java.lang.String r0 = "dialog_negative_key"
            java.lang.String r0 = X.C785030Uk6.LIZ(r0)
            r1.storeString(r0, r2)
        L96:
            java.lang.Object r1 = r5.l0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            if (r1 == 0) goto La4
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.invoke(r0)
        La1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La4:
            java.lang.Object r1 = r5.l1
            android.content.Context r1 = (android.content.Context) r1
            boolean r0 = com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthManager.LIZ()
            if (r0 == 0) goto La1
            if (r1 == 0) goto La1
            X.0cbm r0 = com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthDialog.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthDialog r0 = new com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthDialog
            r0.<init>(r1)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r0)
            goto La1
        Lbe:
            java.lang.Object r1 = r5.l0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            if (r1 == 0) goto Lca
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.invoke(r0)
            goto La1
        Lca:
            com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthManager r0 = com.ss.android.ugc.aweme.ug.userAuthority.UserMaterialAuthManager.LIZ
            r0.getClass()
            goto La1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS496S0200000_23.invoke$65(kotlin.jvm.internal.ALambdaS496S0200000_23, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        C976680bPj build = (C976680bPj) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LJIIZILJ(((C976690bPk) aLambdaS496S0200000_23.l0).LIZIZ);
        build.LJIILL(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LIZ);
        build.LJII(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LIZIZ);
        build.LJIJ(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LIZJ);
        build.LJIILIIL(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LIZLLL);
        build.LJI(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LJ);
        build.LIZIZ(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LJFF);
        build.LIZLLL(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LJI);
        build.LJIL(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LJII);
        build.LJIJJLI(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LJIIIIZZ);
        build.LJIIIZ(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LJIIIZ);
        build.LJIIL(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LJIIJ);
        build.LIZ(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LJIIJJI);
        build.LJJII(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LJIIL);
        build.LJJIFFI(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LJIILIIL);
        build.LJJ(((C976690bPk) aLambdaS496S0200000_23.l0).LIZJ);
        build.LJIIJ(((C976690bPk) aLambdaS496S0200000_23.l0).LIZLLL);
        build.LJ(((C976690bPk) aLambdaS496S0200000_23.l0).LJ);
        build.LJFF(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LJIILJJIL);
        ((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.getClass();
        build.LJIIJJI();
        build.LJIILJJIL(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LJIILL);
        build.LJIJJ(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LJIIZILJ);
        build.LJJI(((C976690bPk) aLambdaS496S0200000_23.l0).LJI);
        build.LJIJI(((C976690bPk) aLambdaS496S0200000_23.l0).LJFF);
        build.LIZJ(((C976690bPk) aLambdaS496S0200000_23.l0).LJII);
        build.LJIIIIZZ(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LJIJ);
        build.LJIILLIIL(((C976690bPk) aLambdaS496S0200000_23.l1).LIZ.LJIJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        AbsElement<?> absElement;
        Object objCreateFailure;
        int iIntValue;
        Map setAttributes = (Map) obj;
        Intrinsics.checkNotNullParameter(setAttributes, "$this$setAttributes");
        DslParser dslParser = DslParser.LIZ;
        AbsElement absElement2 = (AbsElement) aLambdaS496S0200000_23.l0;
        JSONObject jSONObject = (JSONObject) aLambdaS496S0200000_23.l1;
        dslParser.getClass();
        String strLIZIZ = C021S.LIZIZ("schema", jSONObject);
        if (strLIZIZ != null) {
            setAttributes.put("schema", strLIZIZ);
        }
        String strLIZIZ2 = C021S.LIZIZ("initData", jSONObject);
        if (strLIZIZ2 != null) {
            setAttributes.put("initData", strLIZIZ2);
        }
        String strLIZIZ3 = C021S.LIZIZ("cardType", jSONObject);
        if (strLIZIZ3 == null || setAttributes.put("cardType", Integer.valueOf(Integer.parseInt(strLIZIZ3))) == null) {
            int iLJI = absElement2.LJI();
            Integer num = InterfaceC993510bqs.LIZ;
            if (num != null && iLJI == num.intValue() && (absElement = absElement2.LIZJ) != null) {
                setAttributes.put("cardType", Integer.valueOf(absElement.LJI()));
            }
        }
        JSONObject jSONObject2 = (JSONObject) aLambdaS496S0200000_23.l1;
        dslParser.getClass();
        String strLIZIZ4 = C021S.LIZIZ("text", jSONObject2);
        if (strLIZIZ4 != null) {
            setAttributes.put("text", strLIZIZ4);
        }
        String strLIZIZ5 = C021S.LIZIZ("text-align", jSONObject2);
        if (strLIZIZ5 != null) {
            dslParser.getClass();
            Integer num2 = (Integer) ((Map) DslParser.LJFF.getValue()).get(strLIZIZ5);
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 2;
            }
            setAttributes.put("text-align", Integer.valueOf(iIntValue));
        }
        JSONObject jSONObject3 = (JSONObject) aLambdaS496S0200000_23.l1;
        dslParser.getClass();
        String strLIZIZ6 = C021S.LIZIZ("src", jSONObject3);
        if (strLIZIZ6 != null && URLUtil.isValidUrl(strLIZIZ6)) {
            setAttributes.put("src", strLIZIZ6);
        }
        String strLIZIZ7 = C021S.LIZIZ("placeholder", jSONObject3);
        if (strLIZIZ7 != null) {
            if (URLUtil.isValidUrl(strLIZIZ7)) {
                setAttributes.put("placeholder", strLIZIZ7);
            } else {
                try {
                    objCreateFailure = Boolean.valueOf(C1002920c63.LIZ.matcher(strLIZIZ7).matches());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas2.sha1.im.dsl.par.dsl2", "pasel2impro7", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Boolean bool = Boolean.FALSE;
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = bool;
                }
                if (((Boolean) objCreateFailure).booleanValue()) {
                    setAttributes.put("placeholder", C1002920c63.LIZIZ(strLIZIZ7));
                } else {
                    "placeholder malformatted ".concat(strLIZIZ7);
                }
            }
        }
        String strLIZIZ8 = C021S.LIZIZ("mode", jSONObject3);
        if (strLIZIZ8 != null) {
            DslParser.LIZ.getClass();
            Object obj2 = ((Map) DslParser.LJI.getValue()).get(strLIZIZ8);
            if (obj2 == null) {
                obj2 = ScaleType.FIT_XY;
            }
            setAttributes.put("mode", obj2);
        }
        String strLIZIZ9 = C021S.LIZIZ("active", jSONObject3);
        if (strLIZIZ9 != null) {
            setAttributes.put("active", Boolean.valueOf(Boolean.parseBoolean(strLIZIZ9)));
        }
        String strLIZIZ10 = C021S.LIZIZ("active-src", jSONObject3);
        if (strLIZIZ10 != null) {
            setAttributes.put("active-src", strLIZIZ10);
        }
        String strLIZIZ11 = C021S.LIZIZ("container-type", (JSONObject) aLambdaS496S0200000_23.l1);
        if (strLIZIZ11 != null) {
            setAttributes.put("container-type", strLIZIZ11);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        int i;
        int iIntValue;
        int iIntValue2;
        Map setAttributes = (Map) obj;
        Intrinsics.checkNotNullParameter(setAttributes, "$this$setAttributes");
        DslParser dslParser = DslParser.LIZ;
        AbsElement absElement = (AbsElement) aLambdaS496S0200000_23.l0;
        JSONObject jSONObject = (JSONObject) aLambdaS496S0200000_23.l1;
        dslParser.getClass();
        String strLIZIZ = C021S.LIZIZ("border-radius", jSONObject);
        if (strLIZIZ != null) {
            setAttributes.put("border-radius", Float.valueOf(DslParser.LIZLLL(absElement, strLIZIZ)));
        }
        String strLIZIZ2 = C021S.LIZIZ("border-color", jSONObject);
        if (strLIZIZ2 != null) {
            setAttributes.put("border-color", C1002920c63.LIZIZ(strLIZIZ2));
        }
        String strLIZIZ3 = C021S.LIZIZ("border-width", jSONObject);
        if (strLIZIZ3 != null) {
            setAttributes.put("border-width", Float.valueOf(DslParser.LIZLLL(absElement, strLIZIZ3)));
        }
        AbsElement absElement2 = (AbsElement) aLambdaS496S0200000_23.l0;
        JSONObject jSONObject2 = (JSONObject) aLambdaS496S0200000_23.l1;
        String strLIZIZ4 = C021S.LIZIZ("background-image", jSONObject2);
        int iIntValue3 = 0;
        if (strLIZIZ4 != null) {
            if (StringsKt__StringsJVMKt.startsWith$default(strLIZIZ4, "http", false, 2, null)) {
                setAttributes.put("background_url", strLIZIZ4);
            } else if (strLIZIZ4.length() > 0) {
                setAttributes.put("background-color", C1002900c61.LIZ(strLIZIZ4, absElement2.LJFF(), "background-image"));
            }
        }
        String strLIZIZ5 = C021S.LIZIZ("background-color", jSONObject2);
        if (strLIZIZ5 != null) {
            setAttributes.put("background-color", C1002900c61.LIZ(strLIZIZ5, absElement2.LJFF(), "background-color"));
        }
        AbsElement absElement3 = (AbsElement) aLambdaS496S0200000_23.l0;
        JSONObject jSONObject3 = (JSONObject) aLambdaS496S0200000_23.l1;
        String strLIZIZ6 = C021S.LIZIZ("color", jSONObject3);
        if (strLIZIZ6 != null) {
            setAttributes.put("color", C1002900c61.LIZ(strLIZIZ6, absElement3.LJFF(), "color"));
        }
        String strLIZIZ7 = C021S.LIZIZ("text-decoration", jSONObject3);
        if (strLIZIZ7 != null) {
            i = 0;
            for (Object obj2 : StringsKt__StringsKt.split$default((CharSequence) strLIZIZ7, new String[]{"|"}, false, 0, 6, (Object) null)) {
                DslParser.LIZ.getClass();
                Integer num = (Integer) ((Map) DslParser.LIZJ.getValue()).get(obj2);
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = 0;
                }
                i |= iIntValue2;
            }
        } else {
            i = 0;
        }
        String strLIZIZ8 = C021S.LIZIZ("text-decoration-line", jSONObject3);
        if (strLIZIZ8 != null) {
            DslParser.LIZ.getClass();
            Integer num2 = (Integer) ((Map) DslParser.LIZJ.getValue()).get(strLIZIZ8);
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            i |= iIntValue;
        }
        if (i != 0) {
            setAttributes.put("text-decoration", Integer.valueOf(i));
        }
        String strLIZIZ9 = C021S.LIZIZ("text-decoration-color", jSONObject3);
        if (strLIZIZ9 != null) {
            setAttributes.put("text-decoration-color", C1002900c61.LIZ(strLIZIZ9, absElement3.LJFF(), "text-decoration-color"));
        }
        String strLIZIZ10 = C021S.LIZIZ("text-overflow", jSONObject3);
        if (strLIZIZ10 != null) {
            DslParser.LIZ.getClass();
            Object obj3 = ((Map) DslParser.LIZLLL.getValue()).get(strLIZIZ10);
            if (obj3 == null) {
                obj3 = "null";
            }
            setAttributes.put("text-overflow", obj3);
        }
        String strLIZIZ11 = C021S.LIZIZ("font-size", jSONObject3);
        if (strLIZIZ11 != null) {
            setAttributes.put("font-size", Float.valueOf(Float.parseFloat(strLIZIZ11)));
        }
        String strLIZIZ12 = C021S.LIZIZ("font-weight", jSONObject3);
        if (strLIZIZ12 != null) {
            DslParser.LIZ.getClass();
            Integer num3 = (Integer) ((Map) DslParser.LJ.getValue()).get(strLIZIZ12);
            if (num3 != null) {
                iIntValue3 = num3.intValue();
            }
            setAttributes.put("font-weight", Integer.valueOf(iIntValue3));
        }
        String strLIZIZ13 = C021S.LIZIZ("text-line-clamp", jSONObject3);
        if (strLIZIZ13 != null) {
            setAttributes.put("text-line-clamp", Integer.valueOf(Integer.parseInt(strLIZIZ13)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$40(kotlin.jvm.internal.ALambdaS496S0200000_23 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS496S0200000_23.invoke$40(kotlin.jvm.internal.ALambdaS496S0200000_23, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        List<C0UVX> listLIZIZ;
        long jLongValue;
        C786130Uls c786130Uls;
        int i;
        Object next;
        int iIntValue = ((Number) obj).intValue();
        C1005530cAG c1005530cAG = TabConstant$ShowBadgeResult.Companion;
        Integer numValueOf = Integer.valueOf(iIntValue);
        c1005530cAG.getClass();
        if (C1005530cAG.LIZ(numValueOf)) {
            ALog.i("MsgReachSideBarEntranceManager", "updateBadgeAndData, show badge success");
            MsgReachSideBarEntranceManager.LIZIZ.getClass();
            if (MsgReachSideBarEntranceManager.LJIJJ()) {
                MsgReachSideBarEntranceManager.LJIILIIL();
            } else {
                C0UVW c0uvw = (C0UVW) aLambdaS496S0200000_23.l1;
                if (c0uvw != null) {
                    listLIZIZ = c0uvw.LIZIZ();
                } else {
                    listLIZIZ = null;
                }
                C792250Uvk c792250UvkLIZ = C792260Uvl.LIZ();
                if (MsgReachSideBarEntranceManager.LIZLLL == null) {
                    List<C786130Uls> listLIZ = c792250UvkLIZ.LIZ();
                    if (!TypeIntrinsics.isMutableList(listLIZ)) {
                        listLIZ = null;
                    }
                    MsgReachSideBarEntranceManager.LIZLLL = listLIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("badgeJournalList = ");
                    sb.append(MsgReachSideBarEntranceManager.LIZLLL);
                    ALog.i("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb));
                }
                ArrayList arrayList = new ArrayList();
                if (listLIZIZ != null) {
                    for (C0UVX c0uvx : listLIZIZ) {
                        String strLIZJ = c0uvx.LIZJ();
                        if (strLIZJ != null) {
                            Long lLIZ = c0uvx.LIZ();
                            long j = 0;
                            if (lLIZ != null) {
                                jLongValue = lLIZ.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            List<C786130Uls> list = MsgReachSideBarEntranceManager.LIZLLL;
                            if (list != null) {
                                Iterator<T> it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (Intrinsics.areEqual(((C786130Uls) next).LIZ, strLIZJ)) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                c786130Uls = (C786130Uls) next;
                            } else {
                                c786130Uls = null;
                            }
                            if (c786130Uls != null) {
                                i = c786130Uls.LIZIZ;
                                j = c786130Uls.LIZJ;
                            } else {
                                i = 0;
                            }
                            C1022250cbE c1022250cbE = MsgReachSideBarTemplateNoticeStatus.Companion;
                            Integer numLIZLLL = c0uvx.LIZLLL();
                            c1022250cbE.getClass();
                            if (numLIZLLL != null && (numLIZLLL.intValue() == 0 || numLIZLLL.intValue() == 2)) {
                                if (c786130Uls == null) {
                                    arrayList.add(new C786130Uls(strLIZJ, 1, jLongValue));
                                } else if (jLongValue > j) {
                                    arrayList.add(new C786130Uls(strLIZJ, 1, jLongValue));
                                } else {
                                    arrayList.add(new C786130Uls(strLIZJ, i + 1, j));
                                }
                            } else if (c786130Uls != null) {
                                arrayList.add(c786130Uls);
                            }
                        }
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateBadgeJournal, newBadgeJournalList = ");
                sb2.append(arrayList);
                ALog.i("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb2));
                MsgReachSideBarEntranceManager.LIZLLL = arrayList;
                c792250UvkLIZ.LIZJ(arrayList);
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("updateBadgeAndData, show badge failed, result = ");
            sb3.append(iIntValue);
            ALog.w("MsgReachSideBarEntranceManager", StringBuilderCache.release(sb3));
            C1021060cZJ c1021060cZJ = (C1021060cZJ) aLambdaS496S0200000_23.l0;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("subCode=");
            sb4.append(iIntValue);
            MsgReachFunnelChartMobExtKt.LIZLLL(c1021060cZJ, 13, StringBuilderCache.release(sb4), Integer.valueOf(iIntValue), null, false, 24);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS496S0200000_23 aLambdaS496S0200000_23, Object obj) {
        boolean z;
        List<IMMember> list = (List) obj;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Function1 function1 = (Function1) aLambdaS496S0200000_23.l1;
            RandomGroupMemberInfo randomGroupMemberInfo = new RandomGroupMemberInfo(0, null);
            randomGroupMemberInfo.setErrorMsg("query GroupMemberList error");
            randomGroupMemberInfo.setSuc(false);
            function1.invoke(randomGroupMemberInfo);
        } else {
            ArrayList arrayList = new ArrayList();
            for (IMMember iMMember : list) {
                if (iMMember.getUid() != -1) {
                    arrayList.add(String.valueOf(iMMember.getUid()));
                }
            }
            if (((ImSocialEffectModel) aLambdaS496S0200000_23.l0).getRandomGroupMemberCount() >= list.size()) {
                RandomGroupMemberInfo randomGroupMemberInfo2 = new RandomGroupMemberInfo(0, null);
                randomGroupMemberInfo2.setRandomUidList(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
                randomGroupMemberInfo2.setGroupMemberCount(list.size());
                randomGroupMemberInfo2.setSuc(true);
                IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getRandomGroupMemberSecUidList ");
                sb.append(list.size());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                ((Function1) aLambdaS496S0200000_23.l1).invoke(randomGroupMemberInfo2);
            } else {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int i = 100;
                while (linkedHashSet.size() < ((ImSocialEffectModel) aLambdaS496S0200000_23.l0).getRandomGroupMemberCount()) {
                    int iNextInt = Random.Default.nextInt(0, arrayList.size() - 1);
                    if (iNextInt >= 0 && iNextInt < arrayList.size()) {
                        linkedHashSet.add(arrayList.get(iNextInt));
                        IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getRandomGroupMemberSecUidList Random index ");
                        sb2.append(iNextInt);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    }
                    IMModuleTag iMModuleTag3 = IMModuleTag.IM_MEDIA;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getRandomGroupMemberSecUidList Random tryCount ");
                    sb3.append(i);
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                    i--;
                    if (i <= 0) {
                        break;
                    }
                }
                RandomGroupMemberInfo randomGroupMemberInfo3 = new RandomGroupMemberInfo(0, null);
                randomGroupMemberInfo3.setRandomUidList(CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet));
                randomGroupMemberInfo3.setSuc(C1748690vUu.LIZIZ(list));
                randomGroupMemberInfo3.setGroupMemberCount(list.size());
                ((Function1) aLambdaS496S0200000_23.l1).invoke(randomGroupMemberInfo3);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS496S0200000_23(Function0 function0, Function0<Unit> function02, Function0<Unit> function03) {
        super(1);
        this.$t = function03;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS496S0200000_23(RedPacketFollowViewModel redPacketFollowViewModel, RedPacketFollowViewModel redPacketFollowViewModel2, Function1<? super Throwable, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = redPacketFollowViewModel;
        this.l0 = redPacketFollowViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS496S0200000_23(Aweme aweme, Aweme aweme2, Function2<? super String, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = aweme;
        this.l0 = aweme2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS496S0200000_23(T01GameViewController t01GameViewController, T01GameViewController t01GameViewController2, List<C966480b9H> list) {
        super(1);
        this.$t = list;
        this.l1 = t01GameViewController;
        this.l0 = t01GameViewController2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(GuessLikeLiveProductInfoPresent guessLikeLiveProductInfoPresent, TagsContainer tagsContainer, int i) {
        super(1);
        this.$t = i;
        this.l1 = guessLikeLiveProductInfoPresent;
        this.l0 = tagsContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS496S0200000_23(BaseFamiliarModel baseFamiliarModel, BaseFamiliarModel<InterfaceC1020390cYE> baseFamiliarModel2, Function1<? super FamiliarFeed, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = baseFamiliarModel;
        this.l0 = baseFamiliarModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS496S0200000_23(NearbyC2DialogHelper nearbyC2DialogHelper, InterfaceC973680bKt interfaceC973680bKt, int i) {
        super(1);
        this.$t = i;
        this.l1 = nearbyC2DialogHelper;
        this.l0 = interfaceC973680bKt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS496S0200000_23(Conversation conversation, Conversation conversation2, Function1<? super C970260bFN, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = conversation;
        this.l0 = conversation2;
    }
}

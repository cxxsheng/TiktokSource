package kotlin.jvm.internal;

import X.AbstractC2345521Gkt;
import X.AbstractC2347601GoF;
import X.C046R;
import X.C0OTH;
import X.C0OV6;
import X.C0OXC;
import X.C0R8K;
import X.C1BZV;
import X.C1BZZ;
import X.C1GLK;
import X.C1GSN;
import X.C1GT9;
import X.C1HQH;
import X.C212743187e;
import X.C21453918qs;
import X.C2335081GLv;
import X.C2335311GMs;
import X.C2337721GVz;
import X.C2337961GWx;
import X.C2345571Gky;
import X.C2345581Gkz;
import X.C2345761GlH;
import X.C2347731GoS;
import X.C2350071GsE;
import X.C2350081GsF;
import X.C2350161GsN;
import X.C2351041Gtn;
import X.C2354921H0d;
import X.C2354941H0f;
import X.C2357751HBa;
import X.C2575209wJ;
import X.C622130OLo;
import X.C692702gM;
import X.C700180RRt;
import X.C758960Tj9;
import X.InterfaceC2345501Gkr;
import X.InterfaceC2346711Gmo;
import X.InterfaceC2347081GnP;
import X.InterfaceC2347751GoU;
import X.InterfaceC2347761GoV;
import X.InterfaceC2351151Gty;
import X.InterfaceC2361541HPp;
import X.ViewOnAttachStateChangeListenerC2343071Ggw;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.Choreographer;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.AutoApplyCoupon;
import com.bytedance.android.ec.model.response.CartCustomConfig;
import com.bytedance.android.ec.model.response.ECLiveEnterRoomResponse;
import com.bytedance.android.ec.model.response.IconItem;
import com.bytedance.android.ec.model.response.IconShowStrategy;
import com.bytedance.android.ec.model.response.LocalApplyCouponState;
import com.bytedance.android.ec.model.response.LocalIconState;
import com.bytedance.android.ec.model.response.TimeLimitScope;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.yata.chain.trigger.ChainCenter;
import com.bytedance.android.livesdk.gamesticker.hok.HokGameRoleView;
import com.bytedance.android.livesdk.gamesticker.hok.anim.ShowEquipTask;
import com.bytedance.android.livesdk.gamesticker.hok.anim.ShowMoneyTask;
import com.bytedance.android.livesdk.gamesticker.hok.anim.ShowWinTask;
import com.bytedance.android.livesdk.gamesticker.hok.anim.TaskState;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameLiveView;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameRoleView;
import com.bytedance.android.livesdk.gamesticker.t01.anim.ShowInfoTask;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.iron.category.CategoryViewHolder;
import com.bytedance.android.livesdk.livecommerce.model.CategoryInfo;
import com.bytedance.android.livesdk.livecommerce.model.CategoryRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.LivePromotionListCategoryRepository;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.LivePromotionListRefreshRepository;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListCacheCenter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.android.livesdk.livecommerce.room.coupon.EnterRequestHandler;
import com.bytedance.android.livesdk.livecommerce.room.coupon.LocalEnterRoomInfoState;
import com.bytedance.android.livesdk.livecommerce.room.widgets.anim.BottomRightAnimController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.ExplainCardWidgetController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.InfoItemAnim;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.related.RelatedCardMessageController;
import com.bytedance.android.livesdkapi.minigame.CurrentRankListResponse;
import com.bytedance.android.livesdkapi.minigame.Fansclub;
import com.bytedance.android.livesdkapi.minigame.ImageModel;
import com.bytedance.android.livesdkapi.minigame.RankItem;
import com.bytedance.android.livesdkapi.minigame.User;
import com.bytedance.android.livesdkapi.minigame.UserHonor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager;
import com.bytedance.android.monitorV2.lynx_helper.MonitorLynxViewClient;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.TaskBuilder;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.banner.DuxFadingPageTransformer;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesListFragment;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesPagingFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.lynx.tasm.LynxBackgroundRuntimeOptions;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.TypingLogRecord;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.viewholder.LiveLocalLifeGoodsShelvesViewHolder;
import com.ss.android.ugc.aweme.openauthorize.AwemeAuthSilentActivity;
import com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity;
import com.ss.android.ugc.aweme.openplatform.ui.AuthHoldFragment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.floatgroup.FloatableFloatGroup;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.floatgroup.StableFloatFloatGroup;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutScene;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.view.swipe.SwipeDismissFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ugc.aweme.pixelplastic.MediaItem;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ALambdaS576S0200000_51 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(C700180RRt c700180RRt, C0R8K c0r8k, int i) {
        super(0);
        this.$t = i;
        this.l1 = c700180RRt;
        this.l0 = c0r8k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(C212743187e c212743187e, C0OV6 c0ov6, int i) {
        super(0);
        this.$t = i;
        this.l1 = c212743187e;
        this.l0 = c0ov6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(C21453918qs c21453918qs, Error error, int i) {
        super(0);
        this.$t = i;
        this.l1 = c21453918qs;
        this.l0 = error;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS576S0200000_51(C2337721GVz c2337721GVz, C2337721GVz c2337721GVz2, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = c2337721GVz;
        this.l0 = c2337721GVz2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(AbstractC2345521Gkt abstractC2345521Gkt, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractC2345521Gkt;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(C2345581Gkz c2345581Gkz, CategoryViewHolder categoryViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2345581Gkz;
        this.l0 = categoryViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(InterfaceC2346711Gmo interfaceC2346711Gmo, C2345761GlH c2345761GlH, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC2346711Gmo;
        this.l1 = c2345761GlH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(AbstractC2347601GoF abstractC2347601GoF, BottomRightAnimController bottomRightAnimController, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC2347601GoF;
        this.l1 = bottomRightAnimController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(InterfaceC2361541HPp interfaceC2361541HPp, ShowEquipTask showEquipTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC2361541HPp;
        this.l1 = showEquipTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(InterfaceC2361541HPp interfaceC2361541HPp, ShowMoneyTask showMoneyTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC2361541HPp;
        this.l1 = showMoneyTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(InterfaceC2361541HPp interfaceC2361541HPp, ShowWinTask showWinTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC2361541HPp;
        this.l1 = showWinTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(C1HQH c1hqh, ShowEquipTask showEquipTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1hqh;
        this.l1 = showEquipTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(C1HQH c1hqh, ShowMoneyTask showMoneyTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1hqh;
        this.l1 = showMoneyTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(C1HQH c1hqh, ShowWinTask showWinTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1hqh;
        this.l1 = showWinTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(Activity activity, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(Context context, C2350071GsE c2350071GsE, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c2350071GsE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(View view, DuxFadingPageTransformer duxFadingPageTransformer, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = duxFadingPageTransformer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(View view, FloatableFloatGroup floatableFloatGroup, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = floatableFloatGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(LifecycleRegistry lifecycleRegistry, C2357751HBa c2357751HBa, int i) {
        super(0);
        this.$t = i;
        this.l1 = lifecycleRegistry;
        this.l0 = c2357751HBa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(ECLiveEnterRoomResponse eCLiveEnterRoomResponse, ECRoomState eCRoomState, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCLiveEnterRoomResponse;
        this.l1 = eCRoomState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(ChainCenter chainCenter, C1GLK c1glk, int i) {
        super(0);
        this.$t = i;
        this.l1 = chainCenter;
        this.l0 = c1glk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(HokGameRoleView hokGameRoleView, ShowEquipTask showEquipTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = hokGameRoleView;
        this.l1 = showEquipTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(HokGameRoleView hokGameRoleView, ShowMoneyTask showMoneyTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = hokGameRoleView;
        this.l1 = showMoneyTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(HokGameRoleView hokGameRoleView, ShowWinTask showWinTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = hokGameRoleView;
        this.l1 = showWinTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(T01GameLiveView t01GameLiveView, ShowInfoTask showInfoTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = t01GameLiveView;
        this.l1 = showInfoTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(T01GameRoleView t01GameRoleView, ShowInfoTask showInfoTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = t01GameRoleView;
        this.l1 = showInfoTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(CategoryRefreshMessage categoryRefreshMessage, LivePromotionListCategoryRepository livePromotionListCategoryRepository, int i) {
        super(0);
        this.$t = i;
        this.l0 = categoryRefreshMessage;
        this.l1 = livePromotionListCategoryRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(LivePromotionListRefreshRepository livePromotionListRefreshRepository, C2575209wJ c2575209wJ, int i) {
        super(0);
        this.$t = i;
        this.l1 = livePromotionListRefreshRepository;
        this.l0 = c2575209wJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(BottomRightAnimController bottomRightAnimController, AbstractC2347601GoF abstractC2347601GoF, int i) {
        super(0);
        this.$t = i;
        this.l1 = bottomRightAnimController;
        this.l0 = abstractC2347601GoF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(ExplainCardWidgetController explainCardWidgetController, ECUIPromotion eCUIPromotion, int i) {
        super(0);
        this.$t = i;
        this.l1 = explainCardWidgetController;
        this.l0 = eCUIPromotion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS576S0200000_51(InfoItemAnim infoItemAnim, InfoItemAnim<T> infoItemAnim2, T t2) {
        super(0);
        this.$t = t2;
        this.l1 = infoItemAnim;
        this.l0 = infoItemAnim2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(RelatedCardMessageController relatedCardMessageController, ProductRefreshMessage productRefreshMessage, int i) {
        super(0);
        this.$t = i;
        this.l1 = relatedCardMessageController;
        this.l0 = productRefreshMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS576S0200000_51(CurrentRankListResponse currentRankListResponse, CurrentRankListResponse currentRankListResponse2, Function1<? super JSONObject, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = currentRankListResponse;
        this.l0 = currentRankListResponse2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(TaskBuilder taskBuilder, Flow flow, int i) {
        super(0);
        this.$t = i;
        this.l1 = taskBuilder;
        this.l0 = flow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(LynxBackgroundRuntimeOptions lynxBackgroundRuntimeOptions, C1GSN c1gsn, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxBackgroundRuntimeOptions;
        this.l1 = c1gsn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(TTVideoPlayerManager tTVideoPlayerManager, Surface surface, int i) {
        super(0);
        this.$t = i;
        this.l1 = tTVideoPlayerManager;
        this.l0 = surface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(TTVideoPlayerManager tTVideoPlayerManager, Error error, int i) {
        super(0);
        this.$t = i;
        this.l1 = tTVideoPlayerManager;
        this.l0 = error;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(LiveLocalLifeGoodsShelvesViewHolder liveLocalLifeGoodsShelvesViewHolder, LiveGoodsShelvesCard liveGoodsShelvesCard, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveLocalLifeGoodsShelvesViewHolder;
        this.l0 = liveGoodsShelvesCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(AuthHoldFragment authHoldFragment, SendAuth$Response sendAuth$Response, int i) {
        super(0);
        this.$t = i;
        this.l1 = authHoldFragment;
        this.l0 = sendAuth$Response;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(FloatableFloatGroup floatableFloatGroup, C2335081GLv c2335081GLv, int i) {
        super(0);
        this.$t = i;
        this.l1 = floatableFloatGroup;
        this.l0 = c2335081GLv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(StableFloatFloatGroup stableFloatFloatGroup, C2335081GLv c2335081GLv, int i) {
        super(0);
        this.$t = i;
        this.l1 = stableFloatFloatGroup;
        this.l0 = c2335081GLv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(GenericTemplateCutScene genericTemplateCutScene, MediaItem mediaItem, int i) {
        super(0);
        this.$t = i;
        this.l1 = genericTemplateCutScene;
        this.l0 = mediaItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(SwipeDismissFrameLayout swipeDismissFrameLayout, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = swipeDismissFrameLayout;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS576S0200000_51(Map map, Map<String, String> map2, C0OTH c0oth) {
        super(0);
        this.$t = c0oth;
        this.l1 = map;
        this.l0 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS576S0200000_51(Map map, Map<String, ? extends Object> map2, LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapter) {
        super(0);
        this.$t = liveLocalLifeGoodsAdapter;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS576S0200000_51(Map map, Map<String, ? extends Object> map2, GoodsShelvesListFragment goodsShelvesListFragment) {
        super(0);
        this.$t = goodsShelvesListFragment;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS576S0200000_51(Map map, Map<String, ? extends Object> map2, GoodsShelvesPagingFragment goodsShelvesPagingFragment) {
        super(0);
        this.$t = goodsShelvesPagingFragment;
        this.l0 = map;
        this.l1 = map2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((HokGameRoleView) aLambdaS576S0200000_51.l0).setRoleInfo(((ShowEquipTask) aLambdaS576S0200000_51.l1).LJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((T01GameRoleView) aLambdaS576S0200000_51.l0).setRoleInfo(((ShowInfoTask) aLambdaS576S0200000_51.l1).LJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((T01GameLiveView) aLambdaS576S0200000_51.l0).setLiveInfo(((ShowInfoTask) aLambdaS576S0200000_51.l1).LJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((LifecycleRegistry) aLambdaS576S0200000_51.l1).removeObserver((ILifecycleObserver) aLambdaS576S0200000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((LifecycleRegistry) aLambdaS576S0200000_51.l1).addObserver((C2357751HBa) aLambdaS576S0200000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((TaskBuilder) aLambdaS576S0200000_51.l1).LIZIZ((Flow) aLambdaS576S0200000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((ViewOnAttachStateChangeListenerC2343071Ggw) aLambdaS576S0200000_51.l1).m2((com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard) aLambdaS576S0200000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((HokGameRoleView) aLambdaS576S0200000_51.l0).setRoleInfo(((ShowMoneyTask) aLambdaS576S0200000_51.l1).LJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((LiveLocalLifeGoodsShelvesViewHolder) aLambdaS576S0200000_51.l1).m2((LiveGoodsShelvesCard) aLambdaS576S0200000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS576S0200000_51 aLambdaS576S0200000_51) throws JSONException {
        ((AwemeAuthSilentActivity) aLambdaS576S0200000_51.l1).sendResponse((SendAuth$Response) aLambdaS576S0200000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS576S0200000_51 aLambdaS576S0200000_51) throws JSONException {
        ((AwemeAuthSilentActivity) aLambdaS576S0200000_51.l1).sendResponse((SendAuth$Response) aLambdaS576S0200000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS576S0200000_51 aLambdaS576S0200000_51) throws JSONException {
        ((AwemeAuthorizedActivity) aLambdaS576S0200000_51.l1).sendResponse((SendAuth$Response) aLambdaS576S0200000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS576S0200000_51 aLambdaS576S0200000_51) throws JSONException {
        ((AwemeAuthorizedActivity) aLambdaS576S0200000_51.l1).sendResponse((SendAuth$Response) aLambdaS576S0200000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((HokGameRoleView) aLambdaS576S0200000_51.l0).setRoleInfo(((ShowWinTask) aLambdaS576S0200000_51.l1).LJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((HokGameRoleView) aLambdaS576S0200000_51.l0).setRoleInfo(null);
        ((ShowWinTask) aLambdaS576S0200000_51.l1).LIZJ(TaskState.END);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((InterfaceC2361541HPp) aLambdaS576S0200000_51.l0).LIZIZ().setLiveInfo(((ShowWinTask) aLambdaS576S0200000_51.l1).LJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((C1HQH) aLambdaS576S0200000_51.l0).LLILLJJLI();
        ((ShowWinTask) aLambdaS576S0200000_51.l1).LIZJ(TaskState.END);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((T01GameRoleView) aLambdaS576S0200000_51.l0).setRoleInfo(null);
        ((ShowInfoTask) aLambdaS576S0200000_51.l1).LIZIZ(com.bytedance.android.livesdk.gamesticker.t01.anim.TaskState.END);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((T01GameLiveView) aLambdaS576S0200000_51.l0).setLiveInfo(null);
        ((ShowInfoTask) aLambdaS576S0200000_51.l1).LIZIZ(com.bytedance.android.livesdk.gamesticker.t01.anim.TaskState.END);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        InterfaceC2346711Gmo interfaceC2346711Gmo = (InterfaceC2346711Gmo) aLambdaS576S0200000_51.l0;
        if (interfaceC2346711Gmo != null) {
            ((C2345761GlH) aLambdaS576S0200000_51.l1).getClass();
            interfaceC2346711Gmo.onSuccess();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        InterfaceC2346711Gmo interfaceC2346711Gmo = (InterfaceC2346711Gmo) aLambdaS576S0200000_51.l0;
        if (interfaceC2346711Gmo != null) {
            ((C2345761GlH) aLambdaS576S0200000_51.l1).getClass();
            interfaceC2346711Gmo.onSuccess();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        final C2345581Gkz c2345581Gkz = (C2345581Gkz) aLambdaS576S0200000_51.l1;
        final CategoryViewHolder categoryViewHolder = (CategoryViewHolder) aLambdaS576S0200000_51.l0;
        AsyncTaskKt.asyncEvent("category_event", new Runnable() { // from class: X.1Gly
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2345581Gkz c2345581Gkz2 = c2345581Gkz;
                c2345581Gkz2.LLLLIL(true, c2345581Gkz2.f, categoryViewHolder.getAdapterPosition(), null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((HokGameRoleView) aLambdaS576S0200000_51.l0).setRoleInfo(null);
        ((ShowEquipTask) aLambdaS576S0200000_51.l1).LIZJ(TaskState.END);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        String strLIZ;
        Map map = (Map) aLambdaS576S0200000_51.l1;
        C0OTH c0oth = (C0OTH) aLambdaS576S0200000_51.l0;
        if (c0oth == null || (strLIZ = c0oth.LIZ()) == null) {
            strLIZ = "";
        }
        map.put(MiPushMessage.KEY_CONTENT, strLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((AbstractC2347601GoF) aLambdaS576S0200000_51.l0).LJ = 2;
        BottomRightAnimController bottomRightAnimController = (BottomRightAnimController) aLambdaS576S0200000_51.l1;
        bottomRightAnimController.LIZIZ = null;
        bottomRightAnimController.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((InterfaceC2361541HPp) aLambdaS576S0200000_51.l0).LJ().setEquipState(((ShowEquipTask) aLambdaS576S0200000_51.l1).LJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((ExplainCardWidgetController) aLambdaS576S0200000_51.l1).LIZ(null, ((ECUIPromotion) aLambdaS576S0200000_51.l0).getPromotionId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((RelatedCardMessageController) aLambdaS576S0200000_51.l1).LIZ.LIZIZ(String.valueOf(((ProductRefreshMessage) aLambdaS576S0200000_51.l0).b));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        LynxViewDataManager.j.LIZIZ((LynxView) aLambdaS576S0200000_51.l1, new CustomEvent((CustomInfo) aLambdaS576S0200000_51.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((C1HQH) aLambdaS576S0200000_51.l0).LLILLJJLI();
        ((ShowEquipTask) aLambdaS576S0200000_51.l1).LIZJ(TaskState.END);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        AppMonitor.activityCreatedSubject.onNext(new C692702gM((Activity) aLambdaS576S0200000_51.l0, (Bundle) aLambdaS576S0200000_51.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        AppMonitor.activitySaveInstanceSubject.onNext(new C692702gM((Activity) aLambdaS576S0200000_51.l0, (Bundle) aLambdaS576S0200000_51.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        C2351041Gtn c2351041Gtn = ((C21453918qs) aLambdaS576S0200000_51.l1).LIZJ;
        if (c2351041Gtn != null) {
            c2351041Gtn.onCompletion((TTVideoEngine) aLambdaS576S0200000_51.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        C2351041Gtn c2351041Gtn = ((C21453918qs) aLambdaS576S0200000_51.l1).LIZJ;
        if (c2351041Gtn != null) {
            c2351041Gtn.onError((Error) aLambdaS576S0200000_51.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        C2351041Gtn c2351041Gtn = ((C21453918qs) aLambdaS576S0200000_51.l1).LIZJ;
        if (c2351041Gtn != null) {
            c2351041Gtn.onPrepare((TTVideoEngine) aLambdaS576S0200000_51.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        C2351041Gtn c2351041Gtn = ((C21453918qs) aLambdaS576S0200000_51.l1).LIZJ;
        if (c2351041Gtn != null) {
            c2351041Gtn.onPrepared((TTVideoEngine) aLambdaS576S0200000_51.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        C2351041Gtn c2351041Gtn = ((C21453918qs) aLambdaS576S0200000_51.l1).LIZJ;
        if (c2351041Gtn != null) {
            c2351041Gtn.onRenderStart((TTVideoEngine) aLambdaS576S0200000_51.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        String str;
        InterfaceC2351151Gty interfaceC2351151Gty = ((TTVideoPlayerManager) aLambdaS576S0200000_51.l1).d;
        if (interfaceC2351151Gty != null) {
            Error error = (Error) aLambdaS576S0200000_51.l0;
            if (error != null) {
                str = error.description;
            } else {
                str = null;
            }
            interfaceC2351151Gty.onError(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        C2350161GsN c2350161GsN = ((TTVideoPlayerManager) aLambdaS576S0200000_51.l1).c;
        c2350161GsN.a.setSurface((Surface) aLambdaS576S0200000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        C2350161GsN c2350161GsN = ((TTVideoPlayerManager) aLambdaS576S0200000_51.l1).c;
        c2350161GsN.a.setVideoModel((VideoModel) aLambdaS576S0200000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((HokGameRoleView) aLambdaS576S0200000_51.l0).setRoleInfo(null);
        ((ShowMoneyTask) aLambdaS576S0200000_51.l1).LIZJ(TaskState.END);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS576S0200000_51 aLambdaS576S0200000_51) throws JSONException {
        AuthHoldFragment authHoldFragment = (AuthHoldFragment) aLambdaS576S0200000_51.l1;
        authHoldFragment.uV((SendAuth$Response) aLambdaS576S0200000_51.l0, new ALambdaS935S0100000_51(authHoldFragment, 237));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS576S0200000_51 aLambdaS576S0200000_51) throws JSONException {
        AuthHoldFragment authHoldFragment = (AuthHoldFragment) aLambdaS576S0200000_51.l1;
        authHoldFragment.uV((SendAuth$Response) aLambdaS576S0200000_51.l0, new ALambdaS935S0100000_51(authHoldFragment, 238));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        View view = (View) aLambdaS576S0200000_51.l0;
        if (view != null) {
            view.requestFocus();
        }
        InterfaceC2347751GoU interfaceC2347751GoU = ((FloatableFloatGroup) aLambdaS576S0200000_51.l1).LIZLLL;
        if (interfaceC2347751GoU != null) {
            interfaceC2347751GoU.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((InterfaceC2361541HPp) aLambdaS576S0200000_51.l0).LIZLLL().setMoneyCount(((ShowMoneyTask) aLambdaS576S0200000_51.l1).LJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        Choreographer choreographer = Choreographer.getInstance();
        final C700180RRt c700180RRt = (C700180RRt) aLambdaS576S0200000_51.l1;
        final C0R8K c0r8k = (C0R8K) aLambdaS576S0200000_51.l0;
        choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: X.1GLm
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                c700180RRt.LIZ(c0r8k);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((GenericTemplateCutScene) aLambdaS576S0200000_51.l1).LLJJIJIL((MediaItem) aLambdaS576S0200000_51.l0);
        ((GenericTemplateCutScene) aLambdaS576S0200000_51.l1).LLJJJIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((C1HQH) aLambdaS576S0200000_51.l0).LLILLJJLI();
        ((ShowMoneyTask) aLambdaS576S0200000_51.l1).LIZJ(TaskState.END);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((ChainCenter) aLambdaS576S0200000_51.l1).LIZ.LJFF.LIZ((C1GLK) aLambdaS576S0200000_51.l0);
        ChainCenter chainCenter = (ChainCenter) aLambdaS576S0200000_51.l1;
        C1GLK c1glk = (C1GLK) aLambdaS576S0200000_51.l0;
        chainCenter.LIZIZ(c1glk, c1glk.LIZLLL.LIZ.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        String str;
        InterfaceC2345501Gkr interfaceC2345501GkrInvoke = ((LivePromotionListRefreshRepository) aLambdaS576S0200000_51.l1).LJII.invoke();
        if (interfaceC2345501GkrInvoke != null) {
            interfaceC2345501GkrInvoke.Jy(((C2575209wJ) aLambdaS576S0200000_51.l0).c);
        }
        LivePromotionListRefreshRepository livePromotionListRefreshRepository = (LivePromotionListRefreshRepository) aLambdaS576S0200000_51.l1;
        C2335311GMs c2335311GMs = ((C2575209wJ) aLambdaS576S0200000_51.l0).a;
        if (c2335311GMs != null) {
            str = c2335311GMs.LIZ;
        } else {
            str = null;
        }
        livePromotionListRefreshRepository.LJIIJJI(new C1BZZ("list_refresh_msg", str, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((AbstractC2347601GoF) aLambdaS576S0200000_51.l0).LIZ();
        BottomRightAnimController bottomRightAnimController = (BottomRightAnimController) aLambdaS576S0200000_51.l1;
        ALambdaS576S0200000_51 aLambdaS576S0200000_512 = new ALambdaS576S0200000_51((AbstractC2347601GoF) aLambdaS576S0200000_51.l0, bottomRightAnimController, 26);
        bottomRightAnimController.getClass();
        if (C0OXC.LJIILL) {
            aLambdaS576S0200000_512.invoke();
        } else {
            Handler handler = (Handler) bottomRightAnimController.LJFF.getValue();
            Set<Message> workMessage = bottomRightAnimController.LJII;
            Intrinsics.checkNotNullExpressionValue(workMessage, "workMessage");
            bottomRightAnimController.LIZJ(handler, workMessage, aLambdaS576S0200000_512);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((BottomRightAnimController) aLambdaS576S0200000_51.l1).getClass();
        ((AbstractC2347601GoF) aLambdaS576S0200000_51.l0).LIZIZ();
        AbstractC2347601GoF abstractC2347601GoF = (AbstractC2347601GoF) aLambdaS576S0200000_51.l0;
        abstractC2347601GoF.LIZLLL.invoke(abstractC2347601GoF.LIZIZ, new ALambdaS576S0200000_51(abstractC2347601GoF, (BottomRightAnimController) aLambdaS576S0200000_51.l1, 27));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        C212743187e c212743187e = (C212743187e) aLambdaS576S0200000_51.l1;
        C0OV6 controller = (C0OV6) aLambdaS576S0200000_51.l0;
        c212743187e.getClass();
        Intrinsics.checkNotNullParameter(controller, "controller");
        controller.LJJL();
        controller.LJJJJJL();
        controller.LJJJJI();
        ECUserService.INSTANCE.getCurrentUserId();
        C622130OLo.LJFF();
        C622130OLo.LJI();
        ECAppInfoService.INSTANCE.getServerDeviceId();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        int i = ((C2337721GVz) aLambdaS576S0200000_51.l1).LIZIZ;
        if (200 <= i) {
            if (i < 300) {
                ((Ref.ObjectRef) aLambdaS576S0200000_51.l0).element = "js_exception";
            } else if (i == 301) {
                ((Ref.ObjectRef) aLambdaS576S0200000_51.l0).element = "static";
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        if (((View) aLambdaS576S0200000_51.l0).getForeground() == null) {
            View view = (View) aLambdaS576S0200000_51.l0;
            GradientDrawable gradientDrawable = new GradientDrawable();
            View view2 = (View) aLambdaS576S0200000_51.l0;
            DuxFadingPageTransformer duxFadingPageTransformer = (DuxFadingPageTransformer) aLambdaS576S0200000_51.l1;
            gradientDrawable.setAlpha(0);
            gradientDrawable.setColor(ContextCompat.getColorStateList(view2.getContext(), duxFadingPageTransformer.LIZ));
            view.setForeground(gradientDrawable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        Object obj;
        Map map = (Map) aLambdaS576S0200000_51.l0;
        String str = null;
        if (map != null) {
            obj = map.get("shelf_id");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, C1GT9.LIZ(((GoodsShelvesListFragment) aLambdaS576S0200000_51.l1).r).toString())) {
            Object obj2 = ((Map) aLambdaS576S0200000_51.l0).get("product_id");
            GoodsShelvesListFragment goodsShelvesListFragment = (GoodsShelvesListFragment) aLambdaS576S0200000_51.l1;
            if (obj2 instanceof String) {
                str = (String) obj2;
            }
            goodsShelvesListFragment.CV(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        Object obj;
        Map map = (Map) aLambdaS576S0200000_51.l0;
        String str = null;
        if (map != null) {
            obj = map.get("shelf_id");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, C1GT9.LIZ(((GoodsShelvesPagingFragment) aLambdaS576S0200000_51.l1).n).toString())) {
            Object obj2 = ((Map) aLambdaS576S0200000_51.l0).get("product_id");
            GoodsShelvesPagingFragment goodsShelvesPagingFragment = (GoodsShelvesPagingFragment) aLambdaS576S0200000_51.l1;
            if (obj2 instanceof String) {
                str = (String) obj2;
            }
            goodsShelvesPagingFragment.CV(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        TypingLogRecord typingLogRecord = (TypingLogRecord) aLambdaS576S0200000_51.l1;
        DmtEditText dmtEditText = (DmtEditText) aLambdaS576S0200000_51.l0;
        typingLogRecord.LIZ = dmtEditText;
        dmtEditText.addTextChangedListener(typingLogRecord.LJ);
        DmtEditText dmtEditText2 = (DmtEditText) aLambdaS576S0200000_51.l0;
        dmtEditText2.c.add(((TypingLogRecord) aLambdaS576S0200000_51.l1).LJFF);
        TypingLogRecord typingLogRecord2 = (TypingLogRecord) aLambdaS576S0200000_51.l1;
        typingLogRecord2.LIZIZ = 0;
        typingLogRecord2.LIZLLL = 0L;
        typingLogRecord2.LIZJ = 0L;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        FloatableFloatGroup floatableFloatGroup = (FloatableFloatGroup) aLambdaS576S0200000_51.l1;
        View view = floatableFloatGroup.LJ;
        if (view != null) {
            C2335081GLv c2335081GLv = (C2335081GLv) aLambdaS576S0200000_51.l0;
            C2347731GoS c2347731GoS = floatableFloatGroup.LIZJ;
            floatableFloatGroup.LIZJ(view, c2335081GLv, c2347731GoS.LIZIZ, c2347731GoS.LJ, null);
            InterfaceC2347751GoU interfaceC2347751GoU = ((FloatableFloatGroup) aLambdaS576S0200000_51.l1).LIZLLL;
            if (interfaceC2347751GoU != null) {
                interfaceC2347751GoU.LIZJ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        if (!((StableFloatFloatGroup) aLambdaS576S0200000_51.l1).LIZLLL()) {
            StableFloatFloatGroup stableFloatFloatGroup = (StableFloatFloatGroup) aLambdaS576S0200000_51.l1;
            stableFloatFloatGroup.LIZ.addView(stableFloatFloatGroup.LIZIZ);
            StableFloatFloatGroup stableFloatFloatGroup2 = (StableFloatFloatGroup) aLambdaS576S0200000_51.l1;
            stableFloatFloatGroup2.LJ(stableFloatFloatGroup2.LIZIZ, (C2335081GLv) aLambdaS576S0200000_51.l0);
            InterfaceC2347761GoV interfaceC2347761GoV = ((StableFloatFloatGroup) aLambdaS576S0200000_51.l1).LIZJ;
            if (interfaceC2347761GoV != null) {
                interfaceC2347761GoV.LIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        if (((StableFloatFloatGroup) aLambdaS576S0200000_51.l1).LIZLLL()) {
            StableFloatFloatGroup stableFloatFloatGroup = (StableFloatFloatGroup) aLambdaS576S0200000_51.l1;
            stableFloatFloatGroup.LJ(stableFloatFloatGroup.LIZIZ, (C2335081GLv) aLambdaS576S0200000_51.l0);
            InterfaceC2347761GoV interfaceC2347761GoV = ((StableFloatFloatGroup) aLambdaS576S0200000_51.l1).LIZJ;
            if (interfaceC2347761GoV != null) {
                interfaceC2347761GoV.LIZJ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        if (((SwipeDismissFrameLayout) aLambdaS576S0200000_51.l1).j == 1) {
            return new C2354941H0f((SwipeDismissFrameLayout) aLambdaS576S0200000_51.l1, (Context) aLambdaS576S0200000_51.l0);
        }
        return new C2354921H0d((SwipeDismissFrameLayout) aLambdaS576S0200000_51.l1, (Context) aLambdaS576S0200000_51.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        String str = ((AbstractC2345521Gkt) aLambdaS576S0200000_51.l1).a;
        if (str != null && str.length() > 0) {
            ActivityResultCaller activityResultCaller = (Fragment) aLambdaS576S0200000_51.l0;
            Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
            return (LivePromotionListViewModel) new ViewModelProvider((Fragment) aLambdaS576S0200000_51.l0, ((QViewModelOwner) activityResultCaller).getFactory()).get(((AbstractC2345521Gkt) aLambdaS576S0200000_51.l1).a, LivePromotionListViewModel.class);
        }
        return (LivePromotionListViewModel) ((AbstractC2345521Gkt) aLambdaS576S0200000_51.l1).getQContext().vmOfFragment(LivePromotionListViewModel.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        int iLIZ;
        LivePromotionListRefreshRepository livePromotionListRefreshRepository = (LivePromotionListRefreshRepository) aLambdaS576S0200000_51.l1;
        InterfaceC2347081GnP interfaceC2347081GnPInvoke = ((LivePromotionListRefreshRepository) aLambdaS576S0200000_51.l1).LJIIIIZZ.invoke();
        if (interfaceC2347081GnPInvoke != null) {
            iLIZ = interfaceC2347081GnPInvoke.LIZ();
        } else {
            iLIZ = 0;
        }
        C2575209wJ c2575209wJ = (C2575209wJ) aLambdaS576S0200000_51.l0;
        livePromotionListRefreshRepository.LIZIZ(1, 2, "", true, iLIZ, false, false, false, c2575209wJ, new ALambdaS576S0200000_51((LivePromotionListRefreshRepository) aLambdaS576S0200000_51.l1, c2575209wJ, 23));
        if (ECLiveABUtils.INSTANCE.getENABLE_REQUEST_INTERACTION()) {
            LivePromotionListRefreshRepository livePromotionListRefreshRepository2 = (LivePromotionListRefreshRepository) aLambdaS576S0200000_51.l1;
            livePromotionListRefreshRepository2.LJI.LIZJ("update_product_list_interaction", true, 1, new ALambdaS882S0100000_51(livePromotionListRefreshRepository2, 86));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ((InfoItemAnim) aLambdaS576S0200000_51.l1).LIZ.view().animate().alpha(0.0f).setListener(null).setDuration(250L).start();
        Query query = ((InfoItemAnim) aLambdaS576S0200000_51.l1).LIZIZ;
        query.visible();
        View view = query.view();
        final InfoItemAnim infoItemAnim = (InfoItemAnim) aLambdaS576S0200000_51.l1;
        final Object obj = aLambdaS576S0200000_51.l0;
        view.setAlpha(0.0f);
        view.setTranslationY(view.getMeasuredHeight() * infoItemAnim.LIZJ);
        view.animate().translationY(0.0f).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: X.1Gpg
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InfoItemAnim<T> infoItemAnim2 = infoItemAnim;
                T t2 = obj;
                infoItemAnim2.LIZLLL = t2;
                infoItemAnim2.LIZ(t2, infoItemAnim2.LIZ);
                infoItemAnim.LIZ.alpha(1.0f);
                infoItemAnim.LIZIZ.invisible();
            }
        }).setDuration(250L).start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        String templateUrl;
        try {
            if (((MonitorLynxViewClient) aLambdaS576S0200000_51.l1).a instanceof LynxViewDataManager) {
                Method method = C2337961GWx.LIZ;
                JSONObject jSONObject = new JSONObject((Map) aLambdaS576S0200000_51.l0);
                MonitorLynxViewClient monitorLynxViewClient = (MonitorLynxViewClient) aLambdaS576S0200000_51.l1;
                LynxView lynxViewLIZJ = monitorLynxViewClient.a.LIZJ();
                if (lynxViewLIZJ != null) {
                    templateUrl = lynxViewLIZJ.getTemplateUrl();
                } else {
                    templateUrl = null;
                }
                jSONObject.put("url", templateUrl);
                jSONObject.put("view_visible", monitorLynxViewClient.a.g);
                jSONObject.put("view_attached", monitorLynxViewClient.a.f);
                C2337961GWx.LJ("bd_hybrid_monitor_lynx_setup_timing", jSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.lynx_helper.MonitorLynxViewClient$onTimingSetup$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        String templateUrl;
        try {
            if (((MonitorLynxViewClient) aLambdaS576S0200000_51.l1).a instanceof LynxViewDataManager) {
                Method method = C2337961GWx.LIZ;
                JSONObject jSONObjectOptJSONObject = new JSONObject((Map) aLambdaS576S0200000_51.l0).optJSONObject("__lynx_timing_actual_fmp");
                MonitorLynxViewClient monitorLynxViewClient = (MonitorLynxViewClient) aLambdaS576S0200000_51.l1;
                LynxView lynxViewLIZJ = monitorLynxViewClient.a.LIZJ();
                if (lynxViewLIZJ != null) {
                    templateUrl = lynxViewLIZJ.getTemplateUrl();
                } else {
                    templateUrl = null;
                }
                jSONObjectOptJSONObject.put("url", templateUrl);
                jSONObjectOptJSONObject.put("view_visible", monitorLynxViewClient.a.g);
                jSONObjectOptJSONObject.put("view_attached", monitorLynxViewClient.a.f);
                C2337961GWx.LJ("bd_hybrid_monitor_lynx_update_timing", jSONObjectOptJSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.lynx_helper.MonitorLynxViewClient$onTimingUpdate$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        TTVideoEngine tTVideoEngine = new TTVideoEngine((Context) aLambdaS576S0200000_51.l0, 0);
        C2350071GsE c2350071GsE = (C2350071GsE) aLambdaS576S0200000_51.l1;
        tTVideoEngine.setLooping(false);
        tTVideoEngine.setTag("TTAudioEngineImpl");
        tTVideoEngine.setIntOption(BalanceExecutionNormalLow.ID, 1);
        tTVideoEngine.setIntOption(402, 1);
        tTVideoEngine.setIntOption(27, 1);
        tTVideoEngine.setIntOption(416, 0);
        tTVideoEngine.setIntOption(314, 1);
        tTVideoEngine.setIntOption(28, 6);
        tTVideoEngine.setIntOption(18, 1);
        tTVideoEngine.setIntOption(415, 1);
        tTVideoEngine.setIntOption(0, c2350071GsE.LIZIZ);
        tTVideoEngine.setCacheControlEnabled(true);
        tTVideoEngine.setListener(new C2350081GsF(c2350071GsE, c2350071GsE.LIZ));
        c2350071GsE.LIZLLL = true;
        return tTVideoEngine;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        Integer num;
        int iIntValue;
        Map map = (Map) aLambdaS576S0200000_51.l0;
        Object obj = null;
        if (map != null) {
            obj = map.get("shelf_id");
        }
        if (Intrinsics.areEqual(obj, C1GT9.LIZ(((LiveLocalLifeGoodsAdapter) aLambdaS576S0200000_51.l1).f8003m).toString())) {
            Object obj2 = ((Map) aLambdaS576S0200000_51.l0).get("refresh_index");
            if ((obj2 instanceof Integer) && (num = (Integer) obj2) != null && (iIntValue = num.intValue()) >= 0) {
                ((LiveLocalLifeGoodsAdapter) aLambdaS576S0200000_51.l1).notifyItemChanged(iIntValue);
            } else {
                ((LiveLocalLifeGoodsAdapter) aLambdaS576S0200000_51.l1).LLLLLJLJLL();
                ((LiveLocalLifeGoodsAdapter) aLambdaS576S0200000_51.l1).notifyDataSetChanged();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        Map<String, ? extends Object> mapEmptyMap;
        Context currentActivity;
        Map<String, ? extends Object> mapEmptyMap2;
        Map<String, ? extends Object> map;
        String queryParameter;
        LynxBackgroundRuntimeOptions lynxBackgroundRuntimeOptions = (LynxBackgroundRuntimeOptions) aLambdaS576S0200000_51.l0;
        C1BZV c1bzv = ((C1GSN) aLambdaS576S0200000_51.l1).d;
        if (c1bzv == null || (mapEmptyMap = c1bzv.LIZIZ) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Map mutableMap = MapsKt__MapsKt.toMutableMap(mapEmptyMap);
        C1GSN c1gsn = (C1GSN) aLambdaS576S0200000_51.l1;
        c1gsn.getClass();
        Activity[] activityStack = ActivityStack.getActivityStack();
        if ((activityStack == null || (currentActivity = (Context) ArraysKt___ArraysKt.lastOrNull(activityStack)) == null) && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        } else {
            Map<String, Object> pageGlobalPropsByActivity = GlobalPropsHelper.INSTANCE.getPageGlobalPropsByActivity(currentActivity);
            if (pageGlobalPropsByActivity == null || (mapEmptyMap2 = MapsKt__MapsKt.toMutableMap(pageGlobalPropsByActivity)) == null) {
                mapEmptyMap2 = new LinkedHashMap<>();
            }
            mapEmptyMap2.put("res_from", "cdn");
            String str = c1gsn.b;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            mapEmptyMap2.put("containerID", str);
            mapEmptyMap2.put("runtimeSchema", c1gsn.c);
            Uri uri = c1gsn.g;
            if (uri != null && (queryParameter = uri.getQueryParameter("runtime_url")) != null) {
                str2 = queryParameter;
            }
            mapEmptyMap2.put("runtimeUrl", str2);
            C1BZV c1bzv2 = c1gsn.d;
            if (c1bzv2 != null && (map = c1bzv2.LIZ) != null) {
                mapEmptyMap2.putAll(map);
            }
            c1gsn.f4894m.LIZIZ.LIZIZ(mapEmptyMap2);
        }
        mutableMap.put("__globalProps", mapEmptyMap2);
        lynxBackgroundRuntimeOptions.setPresetData(TemplateData.fromMap(mutableMap));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        if (((FloatableFloatGroup) aLambdaS576S0200000_51.l1).LIZIZ.getChildCount() != 0) {
            FloatableFloatGroup floatableFloatGroup = (FloatableFloatGroup) aLambdaS576S0200000_51.l1;
            if (floatableFloatGroup.LJ == null) {
                InterfaceC2347751GoU interfaceC2347751GoU = floatableFloatGroup.LIZLLL;
                if (interfaceC2347751GoU != null) {
                    interfaceC2347751GoU.LJ();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(((FloatableFloatGroup) aLambdaS576S0200000_51.l1).LIZIZ, 0);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    View viewLIZIZ = C758960Tj9.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, ((FloatableFloatGroup) aLambdaS576S0200000_51.l1).LJFF);
                    int[] iArr = ((FloatableFloatGroup) aLambdaS576S0200000_51.l1).LJFF;
                    int i = iArr[0];
                    int i2 = iArr[1];
                    FloatableFloatGroup.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, iArr);
                    FloatableFloatGroup floatableFloatGroup2 = (FloatableFloatGroup) aLambdaS576S0200000_51.l1;
                    int[] iArr2 = floatableFloatGroup2.LJFF;
                    int i3 = iArr2[0];
                    int i4 = iArr2[1];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(floatableFloatGroup2.LIZ, iArr2);
                    FloatableFloatGroup floatableFloatGroup3 = (FloatableFloatGroup) aLambdaS576S0200000_51.l1;
                    int[] iArr3 = floatableFloatGroup3.LJFF;
                    int i5 = iArr3[0];
                    int i6 = iArr3[1];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(floatableFloatGroup3.LIZIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    C046R c046r = ((FloatableFloatGroup) aLambdaS576S0200000_51.l1).LIZ;
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i3, i4);
                    FloatableFloatGroup floatableFloatGroup4 = (FloatableFloatGroup) aLambdaS576S0200000_51.l1;
                    marginLayoutParams.leftMargin = (i - i5) - floatableFloatGroup4.LIZ.getPaddingLeft();
                    marginLayoutParams.topMargin = (i2 - i6) - floatableFloatGroup4.LIZ.getPaddingTop();
                    c046r.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 0, marginLayoutParams);
                    if (viewLIZIZ != null) {
                        viewLIZIZ.requestFocus();
                    }
                    FloatableFloatGroup floatableFloatGroup5 = (FloatableFloatGroup) aLambdaS576S0200000_51.l1;
                    C2335081GLv c2335081GLv = (C2335081GLv) aLambdaS576S0200000_51.l0;
                    C2347731GoS c2347731GoS = floatableFloatGroup5.LIZJ;
                    floatableFloatGroup5.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, c2335081GLv, c2347731GoS.LIZ, c2347731GoS.LIZLLL, new ALambdaS576S0200000_51(viewLIZIZ, floatableFloatGroup5, 67));
                    ((FloatableFloatGroup) aLambdaS576S0200000_51.l1).LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.1Gkq] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        ?? EmptyList;
        int iLIZ;
        String str;
        List<CategoryInfo> list = ((CategoryRefreshMessage) aLambdaS576S0200000_51.l0).b;
        if (list != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (CategoryInfo categoryInfo : list) {
                PromotionCategory.Companion.getClass();
                EmptyList.add(C2345571Gky.LIZ(categoryInfo));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LivePromotionListCacheCenter livePromotionListCacheCenterLJJJI = ((LivePromotionListCategoryRepository) aLambdaS576S0200000_51.l1).LJIIIIZZ().LJJJI();
        if (livePromotionListCacheCenterLJJJI != null) {
            livePromotionListCacheCenterLJJJI.LJI((CategoryRefreshMessage) aLambdaS576S0200000_51.l0);
        }
        InterfaceC2347081GnP interfaceC2347081GnPInvoke = ((LivePromotionListCategoryRepository) aLambdaS576S0200000_51.l1).LJFF.invoke();
        if (interfaceC2347081GnPInvoke != null) {
            iLIZ = interfaceC2347081GnPInvoke.LIZ();
        } else {
            iLIZ = 0;
        }
        List<PromotionCategory> listLJIILJJIL = ((LivePromotionListCategoryRepository) aLambdaS576S0200000_51.l1).LIZLLL.LJIILJJIL(EmptyList);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJIILJJIL) {
            if (((PromotionCategory) obj).getNeedReload()) {
                arrayList.add(obj);
            }
        }
        LivePromotionListCategoryRepository livePromotionListCategoryRepository = (LivePromotionListCategoryRepository) aLambdaS576S0200000_51.l1;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            PromotionCategory promotionCategory = (PromotionCategory) it.next();
            livePromotionListCategoryRepository.LIZJ.LIZ().LIZIZ(1, 2, promotionCategory.getUniqueIndex(), promotionCategory.getHasPromotions(), iLIZ, false, false, false, null, null);
        }
        InterfaceC2345501Gkr interfaceC2345501GkrInvoke = ((LivePromotionListCategoryRepository) aLambdaS576S0200000_51.l1).LJ.invoke();
        if (interfaceC2345501GkrInvoke != null) {
            interfaceC2345501GkrInvoke.GS(((CategoryRefreshMessage) aLambdaS576S0200000_51.l0).d, listLJIILJJIL);
        }
        LivePromotionListCategoryRepository livePromotionListCategoryRepository2 = (LivePromotionListCategoryRepository) aLambdaS576S0200000_51.l1;
        C2335311GMs c2335311GMs = ((CategoryRefreshMessage) aLambdaS576S0200000_51.l0).a;
        if (c2335311GMs != null) {
            str = c2335311GMs.LIZ;
        } else {
            str = null;
        }
        livePromotionListCategoryRepository2.LJIIJJI(new C1BZZ("category_msg", str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("category_count", String.valueOf(listLJIILJJIL.size())))));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        List<IconItem> icons;
        LocalIconState localIconState;
        String limitKey;
        TimeLimitScope timesLimitScope;
        String limitKey2;
        String limitKey3;
        Lazy lazy = EnterRequestHandler.LIZ;
        LocalEnterRoomInfoState localEnterRoomInfoStateLIZJ = EnterRequestHandler.LIZIZ;
        if (localEnterRoomInfoStateLIZJ == null && (localEnterRoomInfoStateLIZJ = EnterRequestHandler.LIZJ()) == null) {
            localEnterRoomInfoStateLIZJ = new LocalEnterRoomInfoState();
        }
        EnterRequestHandler.LIZIZ = localEnterRoomInfoStateLIZJ;
        AutoApplyCoupon autoApplyCoupon = ((ECLiveEnterRoomResponse) aLambdaS576S0200000_51.l0).getAutoApplyCoupon();
        if (autoApplyCoupon != null) {
            if (localEnterRoomInfoStateLIZJ.getApplyCoupon() == null) {
                LocalApplyCouponState localApplyCouponState = new LocalApplyCouponState();
                localApplyCouponState.setCouponId(autoApplyCoupon.getCouponId());
                localEnterRoomInfoStateLIZJ.setApplyCoupon(localApplyCouponState);
            }
            LocalApplyCouponState applyCoupon = localEnterRoomInfoStateLIZJ.getApplyCoupon();
            if (applyCoupon != null) {
                autoApplyCoupon.setLocalApplyCouponState(applyCoupon);
                if (!Intrinsics.areEqual(applyCoupon.getCouponId(), autoApplyCoupon.getCouponId())) {
                    applyCoupon.setCouponId(autoApplyCoupon.getCouponId());
                    applyCoupon.setHasShownToast(false);
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Map<String, LocalIconState> iconMap = localEnterRoomInfoStateLIZJ.getIconMap();
        if (iconMap != null) {
            Iterator<Map.Entry<String, LocalIconState>> it = iconMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, LocalIconState> next = it.next();
                if (jCurrentTimeMillis > next.getValue().getExpiredTimestamp() && jCurrentTimeMillis > next.getValue().getSkipTimestamp()) {
                    it.remove();
                } else {
                    next.getValue().setCurRoomTimes(0);
                    next.getValue().setCurRoomSkipTimestamp(0L);
                }
            }
        }
        CartCustomConfig cartCustomConfig = ((ECLiveEnterRoomResponse) aLambdaS576S0200000_51.l0).getCartCustomConfig();
        if (cartCustomConfig != null && (icons = cartCustomConfig.getIcons()) != null) {
            ECRoomState eCRoomState = (ECRoomState) aLambdaS576S0200000_51.l1;
            for (IconItem iconItem : icons) {
                Map<String, LocalIconState> iconMap2 = localEnterRoomInfoStateLIZJ.getIconMap();
                String limitKey4 = null;
                if (iconMap2 != null) {
                    IconShowStrategy showStrategy = iconItem.getShowStrategy();
                    if (showStrategy != null) {
                        limitKey3 = showStrategy.getLimitKey();
                    } else {
                        limitKey3 = null;
                    }
                    localIconState = iconMap2.get(limitKey3);
                } else {
                    localIconState = null;
                }
                IconShowStrategy showStrategy2 = iconItem.getShowStrategy();
                if (showStrategy2 != null) {
                    limitKey = showStrategy2.getLimitKey();
                } else {
                    limitKey = null;
                }
                if (StringUtilKt.isNotNullOrEmpty(limitKey)) {
                    if (localIconState == null) {
                        localIconState = new LocalIconState();
                        Lazy lazy2 = EnterRequestHandler.LIZ;
                        IconShowStrategy showStrategy3 = iconItem.getShowStrategy();
                        if (showStrategy3 != null) {
                            timesLimitScope = showStrategy3.getTimesLimitScope();
                        } else {
                            timesLimitScope = null;
                        }
                        localIconState.setExpiredTimestamp(EnterRequestHandler.LJ(timesLimitScope));
                        IconShowStrategy showStrategy4 = iconItem.getShowStrategy();
                        if (showStrategy4 != null) {
                            limitKey4 = showStrategy4.getLimitKey();
                        }
                        localIconState.setLimitKey(limitKey4);
                        if (localEnterRoomInfoStateLIZJ.getIconMap() == null) {
                            localEnterRoomInfoStateLIZJ.setIconMap(new LinkedHashMap());
                        }
                        Map<String, LocalIconState> iconMap3 = localEnterRoomInfoStateLIZJ.getIconMap();
                        if (iconMap3 != null) {
                            IconShowStrategy showStrategy5 = iconItem.getShowStrategy();
                            if (showStrategy5 == null || (limitKey2 = showStrategy5.getLimitKey()) == null) {
                                limitKey2 = "";
                            }
                            iconMap3.put(limitKey2, localIconState);
                        }
                    }
                    localIconState.setBusinessKey(iconItem.getBusinessKey());
                    localIconState.setIconKey(iconItem.getIconKey());
                    iconItem.setLocalIconState(localIconState);
                }
                iconItem.setReportParams(eCRoomState.getReportParams());
            }
        }
        Lazy lazy3 = EnterRequestHandler.LIZ;
        EnterRequestHandler.LIZJ = (ECLiveEnterRoomResponse) aLambdaS576S0200000_51.l0;
        Lazy lazy4 = EnterRequestHandler.LIZ;
        ECSPService eCSPService = ECSPService.INSTANCE;
        String str = (String) EnterRequestHandler.LIZ.getValue();
        String json = GsonUtil.toJson(localEnterRoomInfoStateLIZJ);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        eCSPService.putString(str, json);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$29(kotlin.jvm.internal.ALambdaS576S0200000_51 r10) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS576S0200000_51.invoke$29(kotlin.jvm.internal.ALambdaS576S0200000_51):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS576S0200000_51 aLambdaS576S0200000_51) {
        Object orNull;
        Object orNull2;
        Integer numValueOf;
        String clubName;
        Object orNull3;
        ImageModel badge;
        List<String> mUrls;
        ImageModel badgeWithLevel;
        List<String> mUrls2;
        List<String> mUrls3;
        List<RankItem> ranks = ((CurrentRankListResponse) aLambdaS576S0200000_51.l1).getRanks();
        JSONArray jSONArray = new JSONArray();
        Integer numValueOf2 = null;
        if (ranks != null) {
            int size = ranks.size();
            for (int i = 0; i < size; i++) {
                User user = ranks.get(i).getUser();
                if (user != null) {
                    SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                    sandboxJsonObject.put("rank", Integer.valueOf(ranks.get(i).getRank()));
                    ImageModel avatarThumb = user.getAvatarThumb();
                    if (avatarThumb != null && (mUrls3 = avatarThumb.getMUrls()) != null) {
                        orNull = CollectionsKt___CollectionsKt.getOrNull(mUrls3, 0);
                    } else {
                        orNull = null;
                    }
                    sandboxJsonObject.put("avatar_thumb", orNull);
                    sandboxJsonObject.put("nickname", user.getNickName());
                    sandboxJsonObject.put("score", ranks.get(i).getFanTicketCount());
                    sandboxJsonObject.put("follow_status", Long.valueOf(user.getFollowStatus()));
                    UserHonor userHonor = user.getUserHonor();
                    if (userHonor != null && (badgeWithLevel = userHonor.getBadgeWithLevel()) != null && (mUrls2 = badgeWithLevel.getMUrls()) != null) {
                        orNull2 = CollectionsKt___CollectionsKt.getOrNull(mUrls2, 0);
                    } else {
                        orNull2 = null;
                    }
                    sandboxJsonObject.put("level_img", orNull2);
                    Fansclub fansclub = user.getFansclub();
                    if (fansclub != null) {
                        numValueOf = Integer.valueOf(fansclub.getLevel());
                    } else {
                        numValueOf = null;
                    }
                    sandboxJsonObject.put("fans_level", numValueOf);
                    Fansclub fansclub2 = user.getFansclub();
                    if (fansclub2 != null) {
                        clubName = fansclub2.getClubName();
                    } else {
                        clubName = null;
                    }
                    sandboxJsonObject.put("fans_club_name", clubName);
                    Fansclub fansclub3 = user.getFansclub();
                    if (fansclub3 != null && (badge = fansclub3.getBadge()) != null && (mUrls = badge.getMUrls()) != null) {
                        orNull3 = CollectionsKt___CollectionsKt.getOrNull(mUrls, 0);
                    } else {
                        orNull3 = null;
                    }
                    sandboxJsonObject.put("fans_img", orNull3);
                    sandboxJsonObject.put("id", user.getId());
                    jSONArray.put(sandboxJsonObject.toJson());
                }
            }
        }
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchAudienceList return: list.size=");
        if (ranks != null) {
            numValueOf2 = Integer.valueOf(ranks.size());
        }
        sb.append(numValueOf2);
        objArr[0] = StringBuilderCache.release(sb);
        AppBrandLogger.i("GLive.host.audience", objArr);
        Function1 function1 = (Function1) aLambdaS576S0200000_51.l0;
        SandboxJsonObject sandboxJsonObject2 = new SandboxJsonObject();
        sandboxJsonObject2.put("ranks", jSONArray);
        function1.invoke(sandboxJsonObject2.toJson());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(AwemeAuthorizedActivity awemeAuthorizedActivity, SendAuth$Response sendAuth$Response, int i) {
        super(0);
        this.$t = i;
        this.l1 = awemeAuthorizedActivity;
        this.l0 = sendAuth$Response;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(LifecycleRegistry lifecycleRegistry, ILifecycleObserver iLifecycleObserver, int i) {
        super(0);
        this.$t = i;
        this.l1 = lifecycleRegistry;
        this.l0 = iLifecycleObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS576S0200000_51(MonitorLynxViewClient monitorLynxViewClient, MonitorLynxViewClient monitorLynxViewClient2, Map<String, Object> map) {
        super(0);
        this.$t = map;
        this.l1 = monitorLynxViewClient;
        this.l0 = monitorLynxViewClient2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(ViewOnAttachStateChangeListenerC2343071Ggw viewOnAttachStateChangeListenerC2343071Ggw, com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard liveGoodsShelvesCard, int i) {
        super(0);
        this.$t = i;
        this.l1 = viewOnAttachStateChangeListenerC2343071Ggw;
        this.l0 = liveGoodsShelvesCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(AwemeAuthSilentActivity awemeAuthSilentActivity, SendAuth$Response sendAuth$Response, int i) {
        super(0);
        this.$t = i;
        this.l1 = awemeAuthSilentActivity;
        this.l0 = sendAuth$Response;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(C21453918qs c21453918qs, TTVideoEngine tTVideoEngine, int i) {
        super(0);
        this.$t = i;
        this.l1 = c21453918qs;
        this.l0 = tTVideoEngine;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(TTVideoPlayerManager tTVideoPlayerManager, VideoModel videoModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = tTVideoPlayerManager;
        this.l0 = videoModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(LynxView lynxView, CustomInfo customInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = lynxView;
        this.l0 = customInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS576S0200000_51(TypingLogRecord typingLogRecord, DmtEditText dmtEditText, int i) {
        super(0);
        this.$t = i;
        this.l1 = typingLogRecord;
        this.l0 = dmtEditText;
    }
}

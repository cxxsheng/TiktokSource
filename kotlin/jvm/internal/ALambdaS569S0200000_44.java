package kotlin.jvm.internal;

import X.AbstractC21622219cv;
import X.AnonymousClass1939;
import X.C0LNZ;
import X.C0X7D;
import X.C1066270dkE;
import X.C1074500dxV;
import X.C1212510hY6;
import X.C146D;
import X.C14HE;
import X.C1573450qwG;
import X.C1759260vlx;
import X.C1868100ybV;
import X.C18EI;
import X.C18UA;
import X.C18UE;
import X.C192U;
import X.C193B;
import X.C196H;
import X.C196I;
import X.C196V;
import X.C197L;
import X.C197M;
import X.C19I4;
import X.C19I5;
import X.C19IA;
import X.C19IM;
import X.C19RT;
import X.C19SF;
import X.C19SG;
import X.C19SJ;
import X.C19TL;
import X.C19TM;
import X.C19TO;
import X.C19VI;
import X.C21328318Ry;
import X.C21426618mT;
import X.C21432218nN;
import X.C21433118nW;
import X.C21585319Su;
import X.C21585419Sv;
import X.C21586019Tb;
import X.C21588319Ty;
import X.C21591519Ve;
import X.C21615119bm;
import X.C21620319cc;
import X.C21625019dN;
import X.C21628019dr;
import X.C856600XcF;
import X.C951690alQ;
import X.C959550ay6;
import X.InterfaceC21422818lr;
import X.InterfaceC21628119ds;
import Y.ACListenerS81S0100000_44;
import Y.ARunnableS380S0100000_44;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.text.PrecomputedTextCompat;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.security.adlp.res.AdLpSecResourceProxy;
import com.bytedance.android.ec.sdk.helper.ECLocalError;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.photos.service.IVideoConvertPhotoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ad.lynx.api.model.AdJs2NativeParams;
import com.ss.android.ad.splash.creative.CreativeElementContainerView;
import com.ss.android.ad.splash.slide.giftmeet.SplashGiftMeetContainerView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import com.ss.android.excitingvideo.reward.RewardOneMoreManager;
import com.ss.android.excitingvideo.reward.RewardOneMoreManager$loadAndShowNextRewardVideo$1;
import com.ss.android.excitingvideo.video.VideoController;
import com.ss.android.excitingvideo.video.VideoStatusListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.ad.comment.depend.AdCommentDependImpl;
import com.ss.android.ugc.aweme.ad.feed.gesture.AdFeedGestureComponent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commercialize.AdV1CardComponent;
import com.ss.android.ugc.aweme.commercialize.ab.AdFeedGestureExp;
import com.ss.android.ugc.aweme.commercialize.button.ButtonAdBottomLabelView;
import com.ss.android.ugc.aweme.commercialize.button.NativeButtonComponent;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.loki.LokiComponent;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.lynxbtn.AbsLynxBtnMigratorController;
import com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.v1card.action.FormV1CardAction;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.MannorVideoComponent;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.componentutils.MaskUtils;
import com.ss.android.ugc.aweme.commercialize.feed.mask.AdWebMaskDelegate;
import com.ss.android.ugc.aweme.commercialize.feed.mask.FeedMaskComponent;
import com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent;
import com.ss.android.ugc.aweme.commercialize.pitaya.controller.AnchorChangeModelController;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dislike.presenter.FeedDislikePresenter;
import com.ss.android.ugc.aweme.dislike.ui.DislikeLottieAnimationView;
import com.ss.android.ugc.aweme.diversion.DiversionAppService;
import com.ss.android.ugc.aweme.dylite_homepage_setting.dialog.DyLiteHomePageLuckyBagDialogTask;
import com.ss.android.ugc.aweme.dylite_homepage_setting.dialog.FrequencyControl;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.manager.FeedBottomBtnManagerPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.model.FeedBottomBtnBizModuleContainer;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformFactory;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaAsyncPresenter;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaTransformEngine;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaFunctionType;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.mensa.utils.FeedDescLayoutEventListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomStarAtlasLivePresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.visual_speech.config.VisualSpeechConfig;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent;
import com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hotspot.ui.SpotNewBrandDogTagView;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotUtils;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.interaction.quick.FeedStoryDiggPresenter;
import com.ss.android.ugc.aweme.interaction.quick.view.FeedStoryMultiDiggView;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableMaskView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sandbox.activity.DebugSettingActivity;
import com.ss.android.ugc.aweme.search.abtest.experiment.FeedSearchComponentFontModeExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.FeedSearchComponentFontModeV3Exp;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ugc.aweme.AnchorAnimation;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.FriendInteractionDiggStruct;
import com.tt.miniapp.debug.DebugSettingHelper;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public class ALambdaS569S0200000_44 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(C856600XcF c856600XcF, DyLiteHomePageLuckyBagDialogTask dyLiteHomePageLuckyBagDialogTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = c856600XcF;
        this.l1 = dyLiteHomePageLuckyBagDialogTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(C146D c146d, AdFeedGestureComponent adFeedGestureComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = c146d;
        this.l1 = adFeedGestureComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(C146D c146d, FeedMaskComponent feedMaskComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = c146d;
        this.l1 = feedMaskComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(C146D c146d, AnchorChangeModelController anchorChangeModelController, int i) {
        super(0);
        this.$t = i;
        this.l0 = c146d;
        this.l1 = anchorChangeModelController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(C18UA c18ua, C18UE c18ue, int i) {
        super(0);
        this.$t = i;
        this.l1 = c18ua;
        this.l0 = c18ue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(C193B c193b, FormV1CardAction formV1CardAction, int i) {
        super(0);
        this.$t = i;
        this.l0 = c193b;
        this.l1 = formV1CardAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(C196H c196h, C959550ay6 c959550ay6, int i) {
        super(0);
        this.$t = i;
        this.l1 = c196h;
        this.l0 = c959550ay6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(C196H c196h, Long l, int i) {
        super(0);
        this.$t = i;
        this.l1 = c196h;
        this.l0 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS569S0200000_44(C196H c196h, C196H c196h2, Pair<Boolean, Boolean> pair) {
        super(0);
        this.$t = pair;
        this.l1 = c196h;
        this.l0 = c196h2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS569S0200000_44(C196V c196v, C196V c196v2, Pair<Boolean, Boolean> pair) {
        super(0);
        this.$t = pair;
        this.l1 = c196v;
        this.l0 = c196v2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(C21591519Ve c21591519Ve, C19VI c19vi, int i) {
        super(0);
        this.$t = i;
        this.l1 = c21591519Ve;
        this.l0 = c19vi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS569S0200000_44(AbstractC21622219cv abstractC21622219cv, AbstractC21622219cv abstractC21622219cv2, List<Aweme> list) {
        super(0);
        this.$t = list;
        this.l1 = abstractC21622219cv;
        this.l0 = abstractC21622219cv2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(Context context, SplashGiftMeetContainerView splashGiftMeetContainerView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = splashGiftMeetContainerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(Context context, DiversionAppService diversionAppService, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = diversionAppService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(RadioButton radioButton, DebugSettingActivity debugSettingActivity, int i) {
        super(0);
        this.$t = i;
        this.l0 = radioButton;
        this.l1 = debugSettingActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(CreativeElementContainerView creativeElementContainerView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = creativeElementContainerView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(RewardOneMoreManager$loadAndShowNextRewardVideo$1 rewardOneMoreManager$loadAndShowNextRewardVideo$1, VideoCacheModel videoCacheModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = rewardOneMoreManager$loadAndShowNextRewardVideo$1;
        this.l0 = videoCacheModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(VideoController videoController, TTVideoEngine tTVideoEngine, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoController;
        this.l0 = tTVideoEngine;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(VideoController videoController, Error error, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoController;
        this.l0 = error;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(AdV1CardComponent adV1CardComponent, C146D c146d, int i) {
        super(0);
        this.$t = i;
        this.l1 = adV1CardComponent;
        this.l0 = c146d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(NativeButtonComponent nativeButtonComponent, C146D c146d, int i) {
        super(0);
        this.$t = i;
        this.l1 = nativeButtonComponent;
        this.l0 = c146d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS569S0200000_44(NativeButtonComponent nativeButtonComponent, NativeButtonComponent nativeButtonComponent2, Pair<Boolean, Boolean> pair) {
        super(0);
        this.$t = pair;
        this.l1 = nativeButtonComponent;
        this.l0 = nativeButtonComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(LokiComponent lokiComponent, C146D c146d, int i) {
        super(0);
        this.$t = i;
        this.l1 = lokiComponent;
        this.l0 = c146d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(AbsLynxBtnMigratorController absLynxBtnMigratorController, C146D c146d, int i) {
        super(0);
        this.$t = i;
        this.l1 = absLynxBtnMigratorController;
        this.l0 = c146d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(AbsLynxAdButtonViewComponent absLynxAdButtonViewComponent, C146D c146d, int i) {
        super(0);
        this.$t = i;
        this.l1 = absLynxAdButtonViewComponent;
        this.l0 = c146d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(FeedDislikePresenter feedDislikePresenter, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedDislikePresenter;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(FeedBottomBtnManagerPresenter feedBottomBtnManagerPresenter, C18EI c18ei, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedBottomBtnManagerPresenter;
        this.l0 = c18ei;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(MensaAsyncPresenter mensaAsyncPresenter, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = mensaAsyncPresenter;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(MensaContext mensaContext, C19SJ c19sj, int i) {
        super(0);
        this.$t = i;
        this.l0 = mensaContext;
        this.l1 = c19sj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(MensaContext mensaContext, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = mensaContext;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(FeedDescLayoutEventListener feedDescLayoutEventListener, MotionEvent motionEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedDescLayoutEventListener;
        this.l0 = motionEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(AwemeRawAd awemeRawAd, C197L c197l, int i) {
        super(0);
        this.$t = i;
        this.l0 = awemeRawAd;
        this.l1 = c197l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(FeedRightMenu feedRightMenu, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedRightMenu;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(FeedStoryDiggPresenter feedStoryDiggPresenter, C1074500dxV c1074500dxV, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedStoryDiggPresenter;
        this.l0 = c1074500dxV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(AsyncQuery asyncQuery, Bitmap bitmap, int i) {
        super(0);
        this.$t = i;
        this.l1 = asyncQuery;
        this.l0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(AsyncQuery asyncQuery, Typeface typeface, int i) {
        super(0);
        this.$t = i;
        this.l1 = asyncQuery;
        this.l0 = typeface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(AsyncQuery asyncQuery, View.OnClickListener onClickListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = asyncQuery;
        this.l0 = onClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(AsyncQuery asyncQuery, View.OnLongClickListener onLongClickListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = asyncQuery;
        this.l0 = onLongClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(AsyncQuery asyncQuery, View.OnTouchListener onTouchListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = asyncQuery;
        this.l0 = onTouchListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(AsyncQuery asyncQuery, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = asyncQuery;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(AsyncQuery asyncQuery, ViewGroup.LayoutParams layoutParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = asyncQuery;
        this.l0 = layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(AsyncQuery asyncQuery, PrecomputedTextCompat precomputedTextCompat, int i) {
        super(0);
        this.$t = i;
        this.l1 = asyncQuery;
        this.l0 = precomputedTextCompat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(AsyncQuery asyncQuery, FeedSearchBaseBarPresenter feedSearchBaseBarPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = asyncQuery;
        this.l1 = feedSearchBaseBarPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(AsyncQuery asyncQuery, CharSequence charSequence, int i) {
        super(0);
        this.$t = i;
        this.l1 = asyncQuery;
        this.l0 = charSequence;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS569S0200000_44(AsyncQuery asyncQuery, AsyncQuery asyncQuery2, Future<PrecomputedTextCompat> future) {
        super(0);
        this.$t = future;
        this.l1 = asyncQuery;
        this.l0 = asyncQuery2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(PlayableMaskView playableMaskView, AwemeRawAd awemeRawAd, int i) {
        super(0);
        this.$t = i;
        this.l1 = playableMaskView;
        this.l0 = awemeRawAd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(User user, FeedBottomStarAtlasLivePresenter feedBottomStarAtlasLivePresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = user;
        this.l1 = feedBottomStarAtlasLivePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(AnchorTextInfo anchorTextInfo, FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = anchorTextInfo;
        this.l1 = feedAnchorFrameworkPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS569S0200000_44(Map map, Map<PromotionCardModuleName, Integer> map2, ConstraintSet constraintSet) {
        super(0);
        this.$t = constraintSet;
        this.l1 = map;
        this.l0 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS569S0200000_44(Function1 function1, Function1<? super InterfaceC21422818lr, Unit> function12, InterfaceC21422818lr interfaceC21422818lr) {
        super(0);
        this.$t = interfaceC21422818lr;
        this.l0 = function1;
        this.l1 = function12;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        ((VisualSpeechPresenterParent) aLambdaS569S0200000_44.l1).LJJIJL((C19VI) aLambdaS569S0200000_44.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        ((VideoController) aLambdaS569S0200000_44.l1).onRenderStartMainThread((TTVideoEngine) aLambdaS569S0200000_44.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        ((Function1) aLambdaS569S0200000_44.l0).invoke((InterfaceC21422818lr) aLambdaS569S0200000_44.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        C0LNZ c0lnz;
        WeakReference<C0LNZ> weakReference = ((AbstractC21622219cv) aLambdaS569S0200000_44.l1).LJFF;
        if (weakReference != null && (c0lnz = weakReference.get()) != null) {
            c0lnz.LIZ((List) aLambdaS569S0200000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        Context context = ((C146D) aLambdaS569S0200000_44.l0).getContext();
        final C146D c146d = (C146D) aLambdaS569S0200000_44.l0;
        final AdFeedGestureComponent adFeedGestureComponent = (AdFeedGestureComponent) aLambdaS569S0200000_44.l1;
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(context, new GestureDetector.OnGestureListener(c146d, adFeedGestureComponent) { // from class: X.19An
            public final double a;
            public final double b = Math.tan(AdFeedGestureExp.LIZ().LIZIZ());
            public float c;
            public float d;
            public final /* synthetic */ AdFeedGestureComponent e;

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.c = 0.0f;
                this.d = 0.0f;
                this.e.B = false;
                return true;
            }

            {
                this.e = adFeedGestureComponent;
                this.a = ScreenUtils.getScreenWidth2(c146d.getContext()) * AdFeedGestureExp.LIZ().LIZJ();
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                this.c = this.c + f;
                this.d = this.d + f2;
                if (Math.abs(r0 / r1) < this.b && this.c > this.a) {
                    AdFeedGestureComponent adFeedGestureComponent2 = this.e;
                    String str = adFeedGestureComponent2.A;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("scroll distance reached ");
                    sb.append(adFeedGestureComponent2.B);
                    AdALogHelper.LJIIIIZZ(str, StringBuilderCache.release(sb));
                    if (!adFeedGestureComponent2.B) {
                        adFeedGestureComponent2.B = true;
                        adFeedGestureComponent2.a.LIZLLL().onEnd();
                    }
                }
                return true;
            }
        });
        gestureDetectorCompat.setIsLongpressEnabled(false);
        return gestureDetectorCompat;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        ((AdV1CardComponent) aLambdaS569S0200000_44.l1).getClass();
        return C1573450qwG.LIZ(AdFeedComponentEnum.AD_V1_CARD, (C146D) aLambdaS569S0200000_44.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        ((NativeButtonComponent) aLambdaS569S0200000_44.l1).getClass();
        return C1573450qwG.LIZ(AdFeedComponentEnum.NATIVE_BUTTON, (C146D) aLambdaS569S0200000_44.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        ((LokiComponent) aLambdaS569S0200000_44.l1).getClass();
        return C1573450qwG.LIZ(CommonFeedComponentEnum.LokiComponent, (C146D) aLambdaS569S0200000_44.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        ((AbsLynxBtnMigratorController) aLambdaS569S0200000_44.l1).getClass();
        return C1573450qwG.LIZ(CommonFeedComponentEnum.LokiComponent, (C146D) aLambdaS569S0200000_44.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        C18UA c18ua = (C18UA) aLambdaS569S0200000_44.l1;
        C18UE c18ue = (C18UE) aLambdaS569S0200000_44.l0;
        c18ua.LJIJ(c18ue.LIZIZ, c18ue.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        C196I c196i = ((C196H) aLambdaS569S0200000_44.l1).C;
        if (c196i != null) {
            Long l = (Long) aLambdaS569S0200000_44.l0;
            Intrinsics.checkNotNull(l);
            c196i.LJIL(l.longValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        ((MannorVideoComponent) aLambdaS569S0200000_44.l1).getClass();
        return C1573450qwG.LIZ(AdFeedComponentEnum.MannorVideoComponent, (C146D) aLambdaS569S0200000_44.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        MaskUtils.LIZ((Aweme) aLambdaS569S0200000_44.l1);
        ((C192U) aLambdaS569S0200000_44.l0).LIZIZ(12);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        MaskUtils.LIZ((Aweme) aLambdaS569S0200000_44.l1);
        ((C192U) aLambdaS569S0200000_44.l0).LIZIZ(11);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        MaskUtils.LIZ((Aweme) aLambdaS569S0200000_44.l1);
        ((C192U) aLambdaS569S0200000_44.l0).LIZIZ(14);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        return C1573450qwG.LIZ(((AbsLynxAdButtonViewComponent) aLambdaS569S0200000_44.l1).LJJL(), (C146D) aLambdaS569S0200000_44.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        Context context = (Context) aLambdaS569S0200000_44.l0;
        DuxToast.showText(context, context.getString(R.string.__res_0x7f11255f));
        ((DiversionAppService) aLambdaS569S0200000_44.l1).LIZJ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        AnchorTextInfo anchorTextInfo = (AnchorTextInfo) aLambdaS569S0200000_44.l0;
        if (anchorTextInfo != null) {
            FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter = (FeedAnchorFrameworkPresenter) aLambdaS569S0200000_44.l1;
            anchorTextInfo.feedChange = true;
            feedAnchorFrameworkPresenter.z0(anchorTextInfo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        MensaAsyncPresenter mensaAsyncPresenter = (MensaAsyncPresenter) aLambdaS569S0200000_44.l1;
        Aweme aweme = (Aweme) aLambdaS569S0200000_44.l0;
        MensaParams mensaParams = mensaAsyncPresenter.u;
        if (mensaParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mensaParams");
            mensaParams = null;
        }
        mensaAsyncPresenter.LJJLIIIJ(aweme, mensaParams.LIZIZ, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        MensaTransformEngine mensaTransformEngine = (MensaTransformEngine) aLambdaS569S0200000_44.l1;
        MensaContext mensaContext = (MensaContext) aLambdaS569S0200000_44.l0;
        mensaTransformEngine.LJII(mensaContext, MensaTransformFactory.LIZ(mensaContext), true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        MensaTransformEngine mensaTransformEngine = (MensaTransformEngine) aLambdaS569S0200000_44.l1;
        MensaContext mensaContext = (MensaContext) aLambdaS569S0200000_44.l0;
        mensaTransformEngine.LJII(mensaContext, MensaTransformFactory.LIZ(mensaContext), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        ((User) aLambdaS569S0200000_44.l0).roomId = ((FeedBottomStarAtlasLivePresenter) aLambdaS569S0200000_44.l1).LJJLIL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        Map<FeedRightMenu, InterfaceC21628119ds> map = C21628019dr.LIZ;
        InterfaceC21628119ds interfaceC21628119ds = (InterfaceC21628119ds) ((LinkedHashMap) C21628019dr.LIZ).get((FeedRightMenu) aLambdaS569S0200000_44.l1);
        if (interfaceC21628119ds != null) {
            interfaceC21628119ds.LIZ((View) aLambdaS569S0200000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        AsyncQuery asyncQuery = (AsyncQuery) aLambdaS569S0200000_44.l1;
        View view = (View) aLambdaS569S0200000_44.l0;
        if (view != null) {
            View view2 = asyncQuery.LIZ;
            if (view2 != null) {
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view2).addView(view);
            }
        } else {
            asyncQuery.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        View view = ((AsyncQuery) aLambdaS569S0200000_44.l1).LIZ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, (View.OnClickListener) aLambdaS569S0200000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        View view = ((AsyncQuery) aLambdaS569S0200000_44.l1).LIZ;
        if (view != null) {
            view.setContentDescription((CharSequence) aLambdaS569S0200000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        View view = ((AsyncQuery) aLambdaS569S0200000_44.l1).LIZ;
        if (view instanceof ImageView) {
            ((ImageView) view).setImageDrawable((Drawable) aLambdaS569S0200000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        View view = ((AsyncQuery) aLambdaS569S0200000_44.l1).LIZ;
        if (view instanceof ImageView) {
            ((ImageView) view).setImageBitmap((Bitmap) aLambdaS569S0200000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        View view = ((AsyncQuery) aLambdaS569S0200000_44.l1).LIZ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, (ViewGroup.LayoutParams) aLambdaS569S0200000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        View view = ((AsyncQuery) aLambdaS569S0200000_44.l1).LIZ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, (View.OnLongClickListener) aLambdaS569S0200000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        VideoStatusListener videoStatusListener = ((VideoController) aLambdaS569S0200000_44.l1).mVideoStatusListener;
        if (videoStatusListener != null) {
            Error error = (Error) aLambdaS569S0200000_44.l0;
            videoStatusListener.onError(error.code, error.description);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        try {
            ((AppCompatTextView) ((AsyncQuery) aLambdaS569S0200000_44.l1).LIZ).setPrecomputedText((PrecomputedTextCompat) aLambdaS569S0200000_44.l0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kiw.uti.AsyncQuery$textFutureOnExecutor$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        ((AppCompatTextView) ((AsyncQuery) aLambdaS569S0200000_44.l1).LIZ).setTextFuture((Future) aLambdaS569S0200000_44.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        View view = ((AsyncQuery) aLambdaS569S0200000_44.l1).LIZ;
        if (view != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, (View.OnTouchListener) aLambdaS569S0200000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        View view = ((AsyncQuery) aLambdaS569S0200000_44.l1).LIZ;
        if (view instanceof TextView) {
            ((TextView) view).setTypeface((Typeface) aLambdaS569S0200000_44.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        C193B c193b = (C193B) aLambdaS569S0200000_44.l0;
        if (c193b != null) {
            c193b.LIZJ();
        }
        AnonymousClass1939 anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ();
        if (anonymousClass1939LIZ != null) {
            FormV1CardAction formV1CardAction = (FormV1CardAction) aLambdaS569S0200000_44.l1;
            C193B c193b2 = (C193B) aLambdaS569S0200000_44.l0;
            if (anonymousClass1939LIZ.LJIIJ(formV1CardAction.LJIIJ.getContext(), formV1CardAction.LJIIJ.getAweme())) {
                if (c193b2 != null) {
                    c193b2.LIZLLL = false;
                    c193b2.LIZLLL();
                }
            } else {
                anonymousClass1939LIZ.LJJIIJ(formV1CardAction.LJIIJ.getAweme());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        C196I c196i = ((C196H) aLambdaS569S0200000_44.l1).C;
        if (c196i != null) {
            C959550ay6 c959550ay6 = (C959550ay6) aLambdaS569S0200000_44.l0;
            long j = c959550ay6.LIZ;
            int i = c959550ay6.LIZIZ;
            int i2 = c959550ay6.LIZJ;
            if (c196i.LJIJJ()) {
                c196i.LJFF = j;
                c196i.LJJ(i);
                if (c196i.LJIJ() && !c196i.LJIIL() && !c196i.LJI) {
                    c196i.LIZLLL(i2);
                }
                c196i.LJFF = 0L;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        C196I c196i = ((C196H) aLambdaS569S0200000_44.l1).C;
        if (c196i != null) {
            c196i.LJFF(((Boolean) ((Pair) aLambdaS569S0200000_44.l0).getFirst()).booleanValue(), ((Boolean) ((Pair) aLambdaS569S0200000_44.l0).getSecond()).booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        View rootView = ((C146D) aLambdaS569S0200000_44.l0).getRootView();
        Context context = ((C146D) aLambdaS569S0200000_44.l0).getContext();
        C21615119bm c21615119bmLIZLLL = ((C146D) aLambdaS569S0200000_44.l0).LIZLLL();
        FeedMaskComponent feedMaskComponent = (FeedMaskComponent) aLambdaS569S0200000_44.l1;
        return new AdWebMaskDelegate(context, rootView, c21615119bmLIZLLL, feedMaskComponent.c, feedMaskComponent.d);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        float fLIZJ;
        if (((CreativeElementContainerView) aLambdaS569S0200000_44.l1).a.LJII == 1) {
            fLIZJ = C0X7D.LIZJ((Context) aLambdaS569S0200000_44.l0, 30.0f);
        } else {
            fLIZJ = C0X7D.LIZJ((Context) aLambdaS569S0200000_44.l0, 15.0f);
        }
        return Float.valueOf(fLIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        ALog.i("DyliteHomePageLuckyBagDialogTask", "showPopView is called, DyLiteHomePageSettingDialog is dismissed.");
        ((C856600XcF) aLambdaS569S0200000_44.l0).LIZIZ();
        DyLiteHomePageLuckyBagDialogTask dyLiteHomePageLuckyBagDialogTask = (DyLiteHomePageLuckyBagDialogTask) aLambdaS569S0200000_44.l1;
        Disposable disposable = dyLiteHomePageLuckyBagDialogTask.a;
        if (disposable != null) {
            disposable.dispose();
        }
        dyLiteHomePageLuckyBagDialogTask.a = null;
        dyLiteHomePageLuckyBagDialogTask.c = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        FeedBottomBtnManagerPresenter feedBottomBtnManagerPresenter = (FeedBottomBtnManagerPresenter) aLambdaS569S0200000_44.l1;
        return new FeedBottomBtnBizModuleContainer(feedBottomBtnManagerPresenter.a, feedBottomBtnManagerPresenter.n.invoke(((C18EI) aLambdaS569S0200000_44.l0).LIZIZ), ((C18EI) aLambdaS569S0200000_44.l0).LIZ.createModule());
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        FrameLayout frameLayout = new FrameLayout((Context) aLambdaS569S0200000_44.l0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C0X7D.LJ((Context) aLambdaS569S0200000_44.l0, 286));
        layoutParams.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        frameLayout.addView(((SplashGiftMeetContainerView) aLambdaS569S0200000_44.l1).getBackgroundView());
        return frameLayout;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        ((MensaContext) aLambdaS569S0200000_44.l0).getMParams().LJJLIIIIJ = -1.0f;
        ((MensaContext) aLambdaS569S0200000_44.l0).getMParams().LJJLIIIJ = -1.0f;
        ((C19SJ) aLambdaS569S0200000_44.l1).LIZ(C21585319Su.LIZIZ, (MensaContext) aLambdaS569S0200000_44.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        ((MensaContext) aLambdaS569S0200000_44.l0).getMParams().LJJLIIIIJ = -1.0f;
        ((MensaContext) aLambdaS569S0200000_44.l0).getMParams().LJJLIIIJ = -1.0f;
        ((C19SJ) aLambdaS569S0200000_44.l1).LIZ(C21585419Sv.LIZIZ, (MensaContext) aLambdaS569S0200000_44.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        MensaTransformEngine mensaTransformEngine = (MensaTransformEngine) aLambdaS569S0200000_44.l1;
        MensaContext mensaContext = (MensaContext) aLambdaS569S0200000_44.l0;
        mensaTransformEngine.getClass();
        mensaContext.recordStartRender(false);
        mensaTransformEngine.LJFF(mensaContext);
        mensaTransformEngine.LJI(mensaContext, new C19TL(new ALambdaS569S0200000_44(mensaTransformEngine, mensaContext, 43)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((SpotNewBrandDogTagView) aLambdaS569S0200000_44.l1).i2(), R.id._2_9_res_0x7f0abe61);
        String str = HotSpotUtils.LIZ;
        textView.setTypeface(HotSpotUtils.LIZIZ(((ViewGroup) aLambdaS569S0200000_44.l0).getContext()));
        return textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        ReentrantLock reentrantLock = ((AdLpSecResourceProxy) aLambdaS569S0200000_44.l1).LJIJ;
        reentrantLock.lock();
        try {
            for (C21328318Ry c21328318Ry : ((AdLpSecResourceProxy) aLambdaS569S0200000_44.l1).LJIIZILJ) {
                AdLpSecResourceProxy adLpSecResourceProxy = (AdLpSecResourceProxy) aLambdaS569S0200000_44.l1;
                Context context = ((WebView) aLambdaS569S0200000_44.l0).getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "view.context");
                String str = c21328318Ry.LIZ;
                if (str == null) {
                    str = "";
                }
                adLpSecResourceProxy.LJIJJ(context, str, c21328318Ry.LIZIZ);
            }
            ((ArrayList) ((AdLpSecResourceProxy) aLambdaS569S0200000_44.l1).LJIIZILJ).clear();
            reentrantLock.unlock();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        String authorUid;
        AwemeRawAd awemeRawAd = (AwemeRawAd) aLambdaS569S0200000_44.l0;
        Aweme aweme = ((C197L) aLambdaS569S0200000_44.l1).b;
        String openUrl = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        C197M.LIZJ("name", authorUid, ((C197L) aLambdaS569S0200000_44.l1).LIZLLL(true), awemeRawAd);
        AdCommentDependImpl adCommentDependImpl = C1066270dkE.LIZ;
        AwemeRawAd awemeRawAd2 = (AwemeRawAd) aLambdaS569S0200000_44.l0;
        if (awemeRawAd2 != null) {
            openUrl = awemeRawAd2.getOpenUrl();
        }
        adCommentDependImpl.getClass();
        if (AdCommentDependImpl.LJIILJJIL(openUrl)) {
            C197M.LJIIIIZZ((AwemeRawAd) aLambdaS569S0200000_44.l0);
        } else {
            C197M.LIZLLL((AwemeRawAd) aLambdaS569S0200000_44.l0, ((C197L) aLambdaS569S0200000_44.l1).LIZLLL(false));
        }
        ((C197L) aLambdaS569S0200000_44.l1).LJ(36);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        String authorUid;
        AwemeRawAd awemeRawAd = (AwemeRawAd) aLambdaS569S0200000_44.l0;
        Aweme aweme = ((C197L) aLambdaS569S0200000_44.l1).b;
        String openUrl = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        C197M.LIZJ(UGCMonitor.TYPE_PHOTO, authorUid, ((C197L) aLambdaS569S0200000_44.l1).LIZLLL(true), awemeRawAd);
        AdCommentDependImpl adCommentDependImpl = C1066270dkE.LIZ;
        AwemeRawAd awemeRawAd2 = (AwemeRawAd) aLambdaS569S0200000_44.l0;
        if (awemeRawAd2 != null) {
            openUrl = awemeRawAd2.getOpenUrl();
        }
        adCommentDependImpl.getClass();
        if (AdCommentDependImpl.LJIILJJIL(openUrl)) {
            C197M.LJIIIIZZ((AwemeRawAd) aLambdaS569S0200000_44.l0);
        } else {
            C197M.LIZLLL((AwemeRawAd) aLambdaS569S0200000_44.l0, ((C197L) aLambdaS569S0200000_44.l1).LIZLLL(false));
        }
        ((C197L) aLambdaS569S0200000_44.l1).LJ(71);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        ButtonAdBottomLabelView buttonAdBottomLabelView = ((NativeButtonComponent) aLambdaS569S0200000_44.l1).C;
        if (buttonAdBottomLabelView != null) {
            boolean zBooleanValue = ((Boolean) ((Pair) aLambdaS569S0200000_44.l0).getFirst()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) ((Pair) aLambdaS569S0200000_44.l0).getSecond()).booleanValue();
            ARunnableS380S0100000_44 aRunnableS380S0100000_44 = buttonAdBottomLabelView.s;
            if (aRunnableS380S0100000_44 != null) {
                TimonTransmit.android_view_View_removeCallbacks(buttonAdBottomLabelView, aRunnableS380S0100000_44);
            }
            if (buttonAdBottomLabelView.s == null) {
                buttonAdBottomLabelView.s = new ARunnableS380S0100000_44(buttonAdBottomLabelView, 38);
            }
            if (!zBooleanValue) {
                buttonAdBottomLabelView.LJI();
            } else if (zBooleanValue2) {
                buttonAdBottomLabelView.LJIJI(0.6f, buttonAdBottomLabelView.getDefaultColor(), 0);
                long colorChangeSeconds = buttonAdBottomLabelView.getColorChangeSeconds();
                if (0 >= colorChangeSeconds) {
                    buttonAdBottomLabelView.LJI();
                } else {
                    TimonTransmit.android_view_View_postDelayed(buttonAdBottomLabelView, buttonAdBottomLabelView.s, buttonAdBottomLabelView.LJIIIZ(colorChangeSeconds));
                }
            } else {
                TimonTransmit.android_view_View_post(buttonAdBottomLabelView, buttonAdBottomLabelView.s);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        C196V c196v = (C196V) aLambdaS569S0200000_44.l1;
        boolean zBooleanValue = ((Boolean) ((Pair) aLambdaS569S0200000_44.l0).getFirst()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) ((Pair) aLambdaS569S0200000_44.l0).getSecond()).booleanValue();
        if (!zBooleanValue) {
            if (c196v.LJIILIIL() && !c196v.LJIIL()) {
                C21426618mT.LIZ("NativeButton", "执行直接算色逻辑");
                Lazy lazy = ComponentTraceHelper.LIZ;
                ComponentTraceHelper.LJFF(c196v.d, AdFeedComponentEnum.NATIVE_BUTTON_V2, 5, null);
                c196v.c.LJIIIIZZ(1.0f, c196v.b.LIZJ, 0);
                c196v.g = true;
            }
        } else if (zBooleanValue2) {
            c196v.c.LJIIIIZZ(0.6f, c196v.b.LIZLLL, 0);
            c196v.LJIIJ(c196v.b.LJFF);
        } else {
            c196v.LJIIJ(0L);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        Fragment fragment;
        QArchLiveData<Boolean> qArchLiveData;
        FeedItemFragmentVM feedItemFragmentVM;
        C146D c146d = (C146D) aLambdaS569S0200000_44.l0;
        if (c146d != null && (fragment = c146d.getFragment()) != 0) {
            AnchorChangeModelController anchorChangeModelController = (AnchorChangeModelController) aLambdaS569S0200000_44.l1;
            AdFeedPlayerVM adFeedPlayerVM = null;
            if (anchorChangeModelController.LJ == null) {
                ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, ((QViewModelOwner) fragment).getFactory(), true);
                if (viewModelProviderLIZ != null) {
                    feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ.get(FeedItemFragmentVM.class);
                } else {
                    feedItemFragmentVM = null;
                }
                anchorChangeModelController.LJ = feedItemFragmentVM;
                AnchorAnimation anchorAnimation = anchorChangeModelController.LIZLLL;
                if (anchorAnimation != null) {
                    anchorAnimation.type = AnchorAnimationType.ManualControl.getValue();
                } else {
                    anchorChangeModelController.LIZLLL = new AnchorAnimation(Integer.valueOf(AnchorAnimationType.ManualControl.getValue()), 0L, 0L);
                }
            }
            if (anchorChangeModelController.LJFF == null) {
                ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
                if (viewModelProviderLIZ2 != null) {
                    adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ2.get(AdFeedPlayerVM.class);
                }
                anchorChangeModelController.LJFF = adFeedPlayerVM;
            }
            FeedItemFragmentVM feedItemFragmentVM2 = anchorChangeModelController.LJ;
            if (feedItemFragmentVM2 != null && (qArchLiveData = feedItemFragmentVM2.C3) != null) {
                qArchLiveData.observe(fragment, anchorChangeModelController.LJIILIIL);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        String nickname;
        User author;
        Aweme awemeLJJIJLIJ = ((FeedDislikePresenter) aLambdaS569S0200000_44.l1).LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            awemeLJJIJLIJ.setHasDislike(((C21625019dN) aLambdaS569S0200000_44.l0).LIZJ);
        }
        Aweme awemeLJJIJLIJ2 = ((FeedDislikePresenter) aLambdaS569S0200000_44.l1).LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            awemeLJJIJLIJ2.setDislikeType(((C21625019dN) aLambdaS569S0200000_44.l0).LIZIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check state, aweme ");
        Aweme awemeLJJIJLIJ3 = ((FeedDislikePresenter) aLambdaS569S0200000_44.l1).LJJIJLIJ();
        Boolean boolValueOf = null;
        if (awemeLJJIJLIJ3 != null && (author = awemeLJJIJLIJ3.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(" onDislikeUpdate");
        Logger.d("DislikeLottieAnimationView", StringBuilderCache.release(sb));
        DislikeLottieAnimationView dislikeLottieAnimationViewLJJL = ((FeedDislikePresenter) aLambdaS569S0200000_44.l1).LJJL();
        if (dislikeLottieAnimationViewLJJL != null) {
            Aweme awemeLJJIJLIJ4 = ((FeedDislikePresenter) aLambdaS569S0200000_44.l1).LJJIJLIJ();
            if (awemeLJJIJLIJ4 != null) {
                boolValueOf = Boolean.valueOf(awemeLJJIJLIJ4.getHasDislike());
            }
            dislikeLottieAnimationViewLJJL.LIZJ(boolValueOf, "dislike_update");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        ALog.i("DyliteHomePageLuckyBagDialogTask", "showPopView is called, DyLiteHomePageSettingDialog is shown.");
        ((C856600XcF) aLambdaS569S0200000_44.l0).LJ();
        FrequencyControl frequencyControlLJI = ((DyLiteHomePageLuckyBagDialogTask) aLambdaS569S0200000_44.l1).LJI();
        if (frequencyControlLJI.LIZ() == 0) {
            frequencyControlLJI.LIZIZ().storeLong("first_show_time", System.currentTimeMillis() / 1000);
        }
        frequencyControlLJI.LIZIZ().storeInt("current_show_count", frequencyControlLJI.LIZIZ().getInt("current_show_count", 0) + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS569S0200000_44 aLambdaS569S0200000_44) throws JSONException {
        RewardOneMoreManager$loadAndShowNextRewardVideo$1 rewardOneMoreManager$loadAndShowNextRewardVideo$1 = (RewardOneMoreManager$loadAndShowNextRewardVideo$1) aLambdaS569S0200000_44.l1;
        VideoCacheModel videoCacheModel = (VideoCacheModel) aLambdaS569S0200000_44.l0;
        rewardOneMoreManager$loadAndShowNextRewardVideo$1.getClass();
        Intrinsics.checkNotNullParameter(videoCacheModel, "videoCacheModel");
        AdJs2NativeParams adJs2NativeParams = rewardOneMoreManager$loadAndShowNextRewardVideo$1.LIZIZ;
        ExcitingAdParamsModel adParamsModel = rewardOneMoreManager$loadAndShowNextRewardVideo$1.LIZJ;
        Intrinsics.checkNotNullExpressionValue(adParamsModel, "adParamsModel");
        boolean isFallbackAd = false;
        if (RewardOneMoreManager.LJII(adJs2NativeParams, adParamsModel, videoCacheModel, 0)) {
            AdJs2NativeParams adJs2NativeParams2 = rewardOneMoreManager$loadAndShowNextRewardVideo$1.LIZIZ;
            Intrinsics.checkNotNullParameter(adJs2NativeParams2, "<this>");
            C21433118nW c21433118nWLIZJ = C21432218nN.LIZJ(adJs2NativeParams2);
            if (c21433118nWLIZJ != null) {
                synchronized (c21433118nWLIZJ) {
                    c21433118nWLIZJ.LIZLLL++;
                }
            }
        }
        ExcitingSdkMonitorUtils.monitorNextRewardOpen(videoCacheModel.getVideoAd(), System.currentTimeMillis() - rewardOneMoreManager$loadAndShowNextRewardVideo$1.LIZLLL, 0);
        VideoAd videoAd = videoCacheModel.getVideoAd();
        if (videoAd != null) {
            isFallbackAd = videoAd.getIsFallbackAd();
        }
        C1759260vlx c1759260vlx = new C1759260vlx(isFallbackAd);
        INextRewardListener.IRequestNextInspireCallback iRequestNextInspireCallbackLIZ = C21432218nN.LIZ(rewardOneMoreManager$loadAndShowNextRewardVideo$1.LIZIZ, videoCacheModel);
        if (iRequestNextInspireCallbackLIZ != null) {
            iRequestNextInspireCallbackLIZ.onSuccess(c1759260vlx);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        int length;
        CharSequence charSequence = ((C21591519Ve) aLambdaS569S0200000_44.l1).LJFF.LIZJ;
        if (charSequence != null) {
            length = charSequence.length();
        } else {
            length = 0;
        }
        VisualSpeechTracker.LJIILIIL(((C19VI) aLambdaS569S0200000_44.l0).getEventType(), ((C19VI) aLambdaS569S0200000_44.l0).getAweme(), length);
        if (((Boolean) VisualSpeechConfig.LJIIJ.getValue()).booleanValue()) {
            VisualSpeechTracker.LJIIIZ(((C19VI) aLambdaS569S0200000_44.l0).getAweme(), ((C19VI) aLambdaS569S0200000_44.l0).getEventType());
        }
        if (((Boolean) VisualSpeechConfig.LJIIJJI.getValue()).booleanValue()) {
            VisualSpeechTracker.LJII(((C19VI) aLambdaS569S0200000_44.l0).getAweme(), ((C19VI) aLambdaS569S0200000_44.l0).getEventType());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        boolean z;
        C19I5 c19i5LIZJ;
        AwemeRawAd awemeRawAd = ((PlayableMaskView) aLambdaS569S0200000_44.l1).P0;
        if (awemeRawAd != null && awemeRawAd.isFeedPlayable()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            boolean z2 = C19IA.LIZ;
            C19IA.LJIILIIL = "picture";
            C19I4.LIZ.LIZJ("click");
        } else {
            AwemeRawAd awemeRawAd2 = ((PlayableMaskView) aLambdaS569S0200000_44.l1).P0;
            if (awemeRawAd2 != null && awemeRawAd2.isInteractiveVideo() && (c19i5LIZJ = C19IM.LIZJ(((PlayableMaskView) aLambdaS569S0200000_44.l1).P0)) != null) {
                c19i5LIZJ.LJIILIIL = "picture";
                c19i5LIZJ.LJII("click");
            }
        }
        ((PlayableMaskView) aLambdaS569S0200000_44.l1).P1((AwemeRawAd) aLambdaS569S0200000_44.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        Object tag = ((RadioButton) aLambdaS569S0200000_44.l0).getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.tt.miniapp.debug.DebugSettingHelper.MultiLatestVersionData");
        DebugSettingHelper.MultiLatestVersionData multiLatestVersionData = (DebugSettingHelper.MultiLatestVersionData) tag;
        Context applicationContext = ((DebugSettingActivity) aLambdaS569S0200000_44.l1).getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        DebugSettingHelper.saveSpecificVersion(applicationContext, ((DebugSettingActivity) aLambdaS569S0200000_44.l1).X3().getAppId(), "", 0, Long.MAX_VALUE, multiLatestVersionData.getAppVersion(), multiLatestVersionData.getAppTag());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        String nickname;
        String desc;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedDislikePresenter|bind: nick_name = ");
        Aweme awemeLJJIJLIJ = ((FeedDislikePresenter) aLambdaS569S0200000_44.l1).LJJIJLIJ();
        Boolean boolValueOf = null;
        if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(", desc = ");
        Aweme awemeLJJIJLIJ2 = ((FeedDislikePresenter) aLambdaS569S0200000_44.l1).LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            desc = awemeLJJIJLIJ2.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        CrashlyticsWrapper.log(4, "DislikeLottieAnimationView", StringBuilderCache.release(sb));
        DislikeLottieAnimationView dislikeLottieAnimationViewLJJL = ((FeedDislikePresenter) aLambdaS569S0200000_44.l1).LJJL();
        if (dislikeLottieAnimationViewLJJL != null) {
            Aweme awemeLJJIJLIJ3 = ((FeedDislikePresenter) aLambdaS569S0200000_44.l1).LJJIJLIJ();
            if (awemeLJJIJLIJ3 != null) {
                boolValueOf = Boolean.valueOf(awemeLJJIJLIJ3.getHasDislike());
            }
            dislikeLottieAnimationViewLJJL.LIZJ(boolValueOf, "bind");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((FeedDislikePresenter) aLambdaS569S0200000_44.l1).getQuery().LJJIJIL(), new ACListenerS81S0100000_44((FeedDislikePresenter) aLambdaS569S0200000_44.l1, 20));
        FeedDislikePresenter feedDislikePresenter = (FeedDislikePresenter) aLambdaS569S0200000_44.l1;
        if (!feedDislikePresenter.y) {
            Map<FeedRightMenu, InterfaceC21628119ds> map = C21628019dr.LIZ;
            C21628019dr.LIZ(FeedRightMenu.DISLIKE, (View) aLambdaS569S0200000_44.l0, feedDislikePresenter.LJJIJLIJ());
            ((FeedDislikePresenter) aLambdaS569S0200000_44.l1).y = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        boolean z;
        String str;
        String str2;
        ((MensaContext) aLambdaS569S0200000_44.l1).getMParams().LJJLIIIJJI = true;
        C19SG c19sg = C19SG.b;
        MensaContext mensaContext = (MensaContext) aLambdaS569S0200000_44.l1;
        c19sg.getClass();
        MensaParams mParams = mensaContext.getMParams();
        Aweme awemeLIZIZ = C19RT.LIZIZ(mensaContext);
        if (awemeLIZIZ != null) {
            boolean z2 = mParams.LJJIII;
            String desc = awemeLIZIZ.getDesc();
            if (desc != null && desc.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            String str3 = ProfileManager.VERSION;
            if (z) {
                str = "0";
            } else if (z2) {
                str = ProfileManager.VERSION;
            } else {
                str = "2";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", C19RT.LJ(mensaContext));
            eventMapBuilderNewBuilder.appendParam("group_id", awemeLIZIZ.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", awemeLIZIZ.getAuthorUid());
            if (!z2) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_fold", str2);
            eventMapBuilderNewBuilder.appendParam("title_status", str);
            if (!awemeLIZIZ.isAd()) {
                str3 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("if_ad", str3);
            eventMapBuilderNewBuilder.appendParam("click_method", "btn");
            eventMapBuilderNewBuilder.appendParam("function_name", "content_trans");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title_function_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.mensa.behavior.transform.biz.VideoConvertPhotoTransform", "com.ss.android.ugc.aweme.feed.mensa.behavior.transform.biz.VideoConvertPhotoTransform", "mobFunctionClick", "(Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
        Aweme aweme = (Aweme) aLambdaS569S0200000_44.l0;
        MensaContext mensaContext2 = (MensaContext) aLambdaS569S0200000_44.l1;
        IVideoConvertPhotoService.JumpTargetType jumpTargetTypeLJIIIIZZ = C21588319Ty.LIZIZ.LJIIIIZZ(aweme);
        if (jumpTargetTypeLJIIIIZZ != null) {
            int i = C21586019Tb.LIZ[jumpTargetTypeLJIIIIZZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        C19SF.LJ(mensaContext2, MensaFunctionType.NOTE);
                    }
                } else {
                    C19SF.LJ(mensaContext2, MensaFunctionType.VIDEO);
                }
            } else {
                C19SF.LJ(mensaContext2, MensaFunctionType.PICTURE);
            }
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        try {
            AsyncQuery asyncQueryLJIIJ = ((AsyncQuery) aLambdaS569S0200000_44.l0).LJIIJ(R.id.title);
            Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
            Intrinsics.checkNotNullExpressionValue(typefaceDefaultFromStyle, "defaultFromStyle(...)");
            asyncQueryLJIIJ.LJJIJIIJIL(typefaceDefaultFromStyle);
            AsyncQuery asyncQueryLJIIJ2 = ((AsyncQuery) aLambdaS569S0200000_44.l0).LJIIJ(R.id.content);
            Typeface typefaceDefaultFromStyle2 = Typeface.defaultFromStyle(1);
            Intrinsics.checkNotNullExpressionValue(typefaceDefaultFromStyle2, "defaultFromStyle(...)");
            asyncQueryLJIIJ2.LJJIJIIJIL(typefaceDefaultFromStyle2);
            AsyncQuery asyncQueryLJIIJ3 = ((AsyncQuery) aLambdaS569S0200000_44.l0).LJIIJ(R.id.w49);
            Typeface typefaceDefaultFromStyle3 = Typeface.defaultFromStyle(1);
            Intrinsics.checkNotNullExpressionValue(typefaceDefaultFromStyle3, "defaultFromStyle(...)");
            asyncQueryLJIIJ3.LJJIJIIJIL(typefaceDefaultFromStyle3);
            ((FeedSearchBaseBarPresenter) aLambdaS569S0200000_44.l1).getClass();
            if (FeedSearchComponentFontModeV3Exp.LIZ() && C21620319cc.LIZIZ.LJ()) {
                ((FeedSearchBaseBarPresenter) aLambdaS569S0200000_44.l1).LJJJJLL();
            } else if (((Boolean) FeedSearchComponentFontModeExp.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LIZ()) {
                ((FeedSearchBaseBarPresenter) aLambdaS569S0200000_44.l1).LJJJJLI();
            }
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedSearchBaseBarPresenter$onAsyncBind$1$1$2", "inv1", "java/lang/NullPointerException", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        FeedStoryMultiDiggView feedStoryMultiDiggView;
        FeedStoryMultiDiggView feedStoryMultiDiggView2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        List<FriendInteractionDiggStruct> diggList;
        FeedStoryMultiDiggView feedStoryMultiDiggView3;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator duration2;
        FeedStoryMultiDiggView feedStoryMultiDiggView4 = ((FeedStoryDiggPresenter) aLambdaS569S0200000_44.l1).a;
        if (feedStoryMultiDiggView4 != null) {
            feedStoryMultiDiggView4.LJ(((C1074500dxV) aLambdaS569S0200000_44.l0).LIZIZ);
        }
        if (((C1074500dxV) aLambdaS569S0200000_44.l0).LIZIZ && ((feedStoryMultiDiggView3 = ((FeedStoryDiggPresenter) aLambdaS569S0200000_44.l1).a) == null || feedStoryMultiDiggView3.getParent() == null)) {
            FeedStoryMultiDiggView feedStoryMultiDiggView5 = ((FeedStoryDiggPresenter) aLambdaS569S0200000_44.l1).a;
            if (feedStoryMultiDiggView5 != null) {
                feedStoryMultiDiggView5.setAlpha(0.0f);
            }
            FeedStoryDiggPresenter feedStoryDiggPresenter = (FeedStoryDiggPresenter) aLambdaS569S0200000_44.l1;
            LinearLayout linearLayout = feedStoryDiggPresenter.b;
            if (linearLayout != null) {
                linearLayout.addView(feedStoryDiggPresenter.a);
            }
            FeedStoryMultiDiggView feedStoryMultiDiggView6 = ((FeedStoryDiggPresenter) aLambdaS569S0200000_44.l1).a;
            if (feedStoryMultiDiggView6 != null && (viewPropertyAnimatorAnimate2 = feedStoryMultiDiggView6.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(1.0f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(300L)) != null) {
                duration2.start();
            }
            ((FeedStoryDiggPresenter) aLambdaS569S0200000_44.l1).T();
        } else if (!((C1074500dxV) aLambdaS569S0200000_44.l0).LIZIZ && (((feedStoryMultiDiggView = ((FeedStoryDiggPresenter) aLambdaS569S0200000_44.l1).a) == null || (diggList = feedStoryMultiDiggView.getDiggList()) == null || diggList.isEmpty()) && (feedStoryMultiDiggView2 = ((FeedStoryDiggPresenter) aLambdaS569S0200000_44.l1).a) != null && (viewPropertyAnimatorAnimate = feedStoryMultiDiggView2.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null)) {
            final FeedStoryDiggPresenter feedStoryDiggPresenter2 = (FeedStoryDiggPresenter) aLambdaS569S0200000_44.l1;
            ViewPropertyAnimator viewPropertyAnimatorWithEndAction = duration.withEndAction(new Runnable() { // from class: X.19eS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LinearLayout linearLayout2 = feedStoryDiggPresenter2.b;
                    if (linearLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout2);
                    }
                }
            });
            if (viewPropertyAnimatorWithEndAction != null) {
                viewPropertyAnimatorWithEndAction.start();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        boolean z;
        boolean z2;
        RectF rectF;
        FeedDescLayoutEventListener feedDescLayoutEventListener = (FeedDescLayoutEventListener) aLambdaS569S0200000_44.l1;
        boolean z3 = false;
        feedDescLayoutEventListener.LJFF = false;
        MotionEvent event = (MotionEvent) aLambdaS569S0200000_44.l0;
        feedDescLayoutEventListener.LJI = false;
        if (!feedDescLayoutEventListener.LIZ.getMParams().LJIJJLI) {
            feedDescLayoutEventListener.LJI = false;
        }
        ViewGroup viewGroup = feedDescLayoutEventListener.LIZ.getMParams().LIZIZ.LIZLLL;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            if (feedDescLayoutEventListener.LJII == null) {
                Rect rect = new Rect();
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewGroup, iArr);
                int i = iArr[0];
                rect.left = i;
                rect.top = iArr[1];
                rect.right = i + viewGroup.getWidth();
                rect.bottom = rect.top + viewGroup.getHeight();
                feedDescLayoutEventListener.LJII = rect;
            }
            if (feedDescLayoutEventListener.LJII != null) {
                if (event.getRawX() >= r3.left && event.getRawX() <= r3.right) {
                    z = true;
                } else {
                    z = false;
                }
                if (event.getRawY() >= r3.top && event.getRawY() <= r3.bottom) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    feedDescLayoutEventListener.LJI = true;
                    float rawX = event.getRawX();
                    float rawY = event.getRawY() - C14HE.LJIIJJI();
                    C1868100ybV c1868100ybVLJ = C1212510hY6.LIZ.LJ();
                    if (c1868100ybVLJ != null && (rectF = c1868100ybVLJ.LIZIZ) != null) {
                        float f = rectF.left;
                        if (rawX <= rectF.right && f <= rawX) {
                            float f2 = rectF.top;
                            if (rawY <= rectF.bottom && f2 <= rawY) {
                                feedDescLayoutEventListener.LJI = false;
                            }
                        }
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clarifyTouchScopeOnDown: horizontalCondition: ");
                sb.append(z);
                sb.append(", verticalCondition: ");
                sb.append(z2);
                StringBuilderCache.release(sb);
            }
        } else {
            feedDescLayoutEventListener.LJI = false;
        }
        C19TO c19to = feedDescLayoutEventListener.LJIIIZ;
        MensaContext mensaContext = feedDescLayoutEventListener.LIZ;
        boolean z4 = feedDescLayoutEventListener.LJI;
        c19to.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
        Iterator it = ((ArrayList) c19to.LIZ).iterator();
        while (it.hasNext()) {
            C19TM c19tm = (C19TM) it.next();
            if (c19tm.LIZJ(event, mensaContext, z4) && c19tm.LIZIZ(mensaContext)) {
                z3 = true;
            }
        }
        feedDescLayoutEventListener.LJ = z3;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS569S0200000_44 r5) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS569S0200000_44.invoke$9(kotlin.jvm.internal.ALambdaS569S0200000_44):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS569S0200000_44 aLambdaS569S0200000_44) {
        Map map = (Map) aLambdaS569S0200000_44.l1;
        ConstraintSet constraintSet = (ConstraintSet) aLambdaS569S0200000_44.l0;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("androidx.constraintlayout.widget.ConstraintSet$Constraint");
            Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("leftToLeft");
            declaredField.setAccessible(true);
            Field declaredField2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("leftToRight");
            declaredField2.setAccessible(true);
            Field declaredField3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("rightToLeft");
            declaredField3.setAccessible(true);
            Field declaredField4 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("rightToRight");
            declaredField4.setAccessible(true);
            Field declaredField5 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("topToTop");
            declaredField5.setAccessible(true);
            Field declaredField6 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("topToBottom");
            declaredField6.setAccessible(true);
            Field declaredField7 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("bottomToTop");
            declaredField7.setAccessible(true);
            Field declaredField8 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("bottomToBottom");
            declaredField8.setAccessible(true);
            Field declaredField9 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("startToEnd");
            declaredField9.setAccessible(true);
            Field declaredField10 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("startToStart");
            declaredField10.setAccessible(true);
            Field declaredField11 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("endToStart");
            declaredField11.setAccessible(true);
            Field declaredField12 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("endToEnd");
            declaredField12.setAccessible(true);
            Field declaredField13 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("leftMargin");
            declaredField13.setAccessible(true);
            Field declaredField14 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("rightMargin");
            declaredField14.setAccessible(true);
            Field declaredField15 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("startMargin");
            declaredField15.setAccessible(true);
            Field declaredField16 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("endMargin");
            declaredField16.setAccessible(true);
            Field declaredField17 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("topMargin");
            declaredField17.setAccessible(true);
            Field declaredField18 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("bottomMargin");
            declaredField18.setAccessible(true);
            Field declaredField19 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("visibility");
            declaredField19.setAccessible(true);
            for (Map.Entry entry : map.entrySet()) {
                ConstraintSet.Constraint parameters = constraintSet.getParameters(((Number) entry.getValue()).intValue());
                Intrinsics.checkNotNull(parameters, "null cannot be cast to non-null type kotlin.Any");
                String strLIZ$0 = LIZ$0(declaredField.getInt(parameters), map);
                String strLIZ$02 = LIZ$0(declaredField2.getInt(parameters), map);
                String strLIZ$03 = LIZ$0(declaredField3.getInt(parameters), map);
                String strLIZ$04 = LIZ$0(declaredField4.getInt(parameters), map);
                String strLIZ$05 = LIZ$0(declaredField5.getInt(parameters), map);
                String strLIZ$06 = LIZ$0(declaredField6.getInt(parameters), map);
                String strLIZ$07 = LIZ$0(declaredField7.getInt(parameters), map);
                String strLIZ$08 = LIZ$0(declaredField8.getInt(parameters), map);
                String strLIZ$09 = LIZ$0(declaredField9.getInt(parameters), map);
                String strLIZ$010 = LIZ$0(declaredField10.getInt(parameters), map);
                String strLIZ$011 = LIZ$0(declaredField11.getInt(parameters), map);
                String strLIZ$012 = LIZ$0(declaredField12.getInt(parameters), map);
                int i = declaredField13.getInt(parameters);
                int i2 = declaredField14.getInt(parameters);
                int i3 = declaredField15.getInt(parameters);
                int i4 = declaredField16.getInt(parameters);
                int i5 = declaredField17.getInt(parameters);
                int i6 = declaredField18.getInt(parameters);
                int i7 = declaredField19.getInt(parameters);
                ECLocalError eCLocalError = ECLocalError.INSTANCE;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("modelName", ((PromotionCardModuleName) entry.getKey()).getModuleName());
                jSONObject.put("leftToLeft", strLIZ$0);
                jSONObject.put("leftToRight", strLIZ$02);
                jSONObject.put("rightToLeft", strLIZ$03);
                jSONObject.put("rightToRight", strLIZ$04);
                jSONObject.put("topToTop", strLIZ$05);
                jSONObject.put("topToBottom", strLIZ$06);
                jSONObject.put("bottomToTop", strLIZ$07);
                jSONObject.put("bottomToBottom", strLIZ$08);
                jSONObject.put("startToEnd", strLIZ$09);
                jSONObject.put("startToStart", strLIZ$010);
                jSONObject.put("endToStart", strLIZ$011);
                jSONObject.put("endToEnd", strLIZ$012);
                jSONObject.put("leftMargin", i);
                jSONObject.put("rightMargin", i2);
                jSONObject.put("startMargin", i3);
                jSONObject.put("endMargin", i4);
                jSONObject.put("topMargin", i5);
                jSONObject.put("bottomMargin", i6);
                jSONObject.put("visibility", i7);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                eCLocalError.d("UIConfigHelper", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, null);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.pro17.car.ut.UIConfigHelper$updateUIByLayout$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static final String LIZ$0(int i, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            if (((Number) entry.getValue()).intValue() == i) {
                return ((PromotionCardModuleName) entry.getKey()).getModuleName();
            }
        }
        return String.valueOf(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(VisualSpeechPresenterParent visualSpeechPresenterParent, C19VI c19vi, int i) {
        super(0);
        this.$t = i;
        this.l1 = visualSpeechPresenterParent;
        this.l0 = c19vi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(AsyncQuery asyncQuery, Drawable drawable, int i) {
        super(0);
        this.$t = i;
        this.l1 = asyncQuery;
        this.l0 = drawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(Aweme aweme, C192U c192u, int i) {
        super(0);
        this.$t = i;
        this.l1 = aweme;
        this.l0 = c192u;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(FeedDislikePresenter feedDislikePresenter, C21625019dN c21625019dN, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedDislikePresenter;
        this.l0 = c21625019dN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(AdLpSecResourceProxy adLpSecResourceProxy, WebView webView, int i) {
        super(0);
        this.$t = i;
        this.l1 = adLpSecResourceProxy;
        this.l0 = webView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(MannorVideoComponent mannorVideoComponent, C146D c146d, int i) {
        super(0);
        this.$t = i;
        this.l1 = mannorVideoComponent;
        this.l0 = c146d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(SpotNewBrandDogTagView spotNewBrandDogTagView, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = spotNewBrandDogTagView;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS569S0200000_44(MensaTransformEngine mensaTransformEngine, MensaContext mensaContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = mensaTransformEngine;
        this.l0 = mensaContext;
    }
}

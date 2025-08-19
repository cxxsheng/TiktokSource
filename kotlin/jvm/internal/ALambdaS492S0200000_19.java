package kotlin.jvm.internal;

import X.AbstractC797110V8o;
import X.AbstractC797650VAq;
import X.AbstractC797720VAx;
import X.AnonymousClass1164;
import X.C0G80;
import X.C0QZ2;
import X.C0UP5;
import X.C0UP7;
import X.C0UPA;
import X.C0UPE;
import X.C0V01;
import X.C0V03;
import X.C0V04;
import X.C0V0N;
import X.C0V19;
import X.C0V49;
import X.C0V4A;
import X.C0V4D;
import X.C0V52;
import X.C0V5I;
import X.C0V5O;
import X.C0V69;
import X.C0V6E;
import X.C0V6G;
import X.C0V6I;
import X.C0V6J;
import X.C0V6L;
import X.C0V6M;
import X.C0V6N;
import X.C0V6R;
import X.C0V6W;
import X.C0VB8;
import X.C0VCP;
import X.C0VE2;
import X.C0VE4;
import X.C0VE7;
import X.C0VFW;
import X.C0VGH;
import X.C0VGI;
import X.C0VGM;
import X.C0VGN;
import X.C0W2K;
import X.C0W6N;
import X.C0X1W;
import X.C1092020ePl;
import X.C1458705gc;
import X.C1461305h2;
import X.C1745020vOz;
import X.C19424210sH;
import X.C197347123a;
import X.C19SL;
import X.C19VI;
import X.C20453114tq;
import X.C20980083r;
import X.C2244551CmQ;
import X.C2397761Imx;
import X.C244500qG;
import X.C3275018s;
import X.C351601Hz;
import X.C395360FVj;
import X.C404380Fmb;
import X.C467970IGq;
import X.C774080UHz;
import X.C774860UKz;
import X.C778190UXu;
import X.C779860Ubl;
import X.C787780UoX;
import X.C788180UpB;
import X.C793370UxY;
import X.C793390Uxa;
import X.C793650Uy0;
import X.C794840Uzv;
import X.C794850Uzw;
import X.C794880Uzz;
import X.C795270V1m;
import X.C795280V1n;
import X.C795340V1t;
import X.C795380V1x;
import X.C795420V2b;
import X.C795810V3o;
import X.C796200V5b;
import X.C796530V6i;
import X.C797040V8h;
import X.C797120V8p;
import X.C797130V8q;
import X.C797140V8r;
import X.C797160V8t;
import X.C799180VGn;
import X.C800460VLl;
import X.C800990VNm;
import X.C801500VPl;
import X.C806830VeA;
import X.C806850VeC;
import X.C807390Vf4;
import X.C807480VfD;
import X.C807510VfG;
import X.C808100VgD;
import X.C808510Vgs;
import X.C808680Vh9;
import X.C809820Viz;
import X.C809830Vj0;
import X.C810030VjK;
import X.C810080VjP;
import X.C812860Vnt;
import X.C812910Vny;
import X.C814890VrA;
import X.C819030Vxq;
import X.C819990VzO;
import X.C820020VzR;
import X.C820030VzS;
import X.C820120Vzb;
import X.C820130Vzc;
import X.C820150Vze;
import X.C820160Vzf;
import X.C820330Vzw;
import X.C820340Vzx;
import X.C820460W0j;
import X.C820540W0r;
import X.C820550W0s;
import X.C856560XcB;
import X.C856600XcF;
import X.C947280aeJ;
import X.InterfaceC774620UKb;
import X.InterfaceC774630UKc;
import X.InterfaceC800920VNf;
import X.InterfaceC801120VNz;
import X.InterfaceC821540W4n;
import Y.AActionS583S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.bytedance.android.gamecp.common.utils.AnimationStatus;
import com.bytedance.android.live.ai.impl.services.scheduling.ServiceConfigurationProvider;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.sdk.bdticketguard.MainTicketGuardManager;
import com.bytedance.android.sdk.bdticketguard.init.InitTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ug.sdk.lucky.service.timertask.ITimerTask;
import com.google.gson.JsonElement;
import com.im.infra.utils.LayoutParamsExtKt;
import com.relax.relaxframework.FoldViewOffsetEvent;
import com.relax.relaxframework.TapEvent;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.AwemeTwiceVerifyManager;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.common.TPLoginMethod;
import com.ss.android.ugc.aweme.account.business.integration.IntegratedLoginViewModel;
import com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment;
import com.ss.android.ugc.aweme.account.business.modifymobile.DYUnbindMobileActivity;
import com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputPhoneFragment;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.network.transformer.login.ThirdLoginForceBindAndLoginTransformer;
import com.ss.android.ugc.aweme.account.business.phone.countrycode.ChooseCountryDialog;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.PhonePasswordLoginFragmentV2;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.DialogSmsLoginInputPhoneFragmentV2;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsLoginInputPhoneFragmentV2;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputSmsPadDialog;
import com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog;
import com.ss.android.ugc.aweme.account.business.popview.BaseOneKeyLoginGuideTask;
import com.ss.android.ugc.aweme.account.business.popview.forcelogin.ForceLoginTask;
import com.ss.android.ugc.aweme.account.business.qrsms.newqrsms.AccountQrSmsLoginContainerFragment;
import com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment;
import com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvLogicFragment;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvViewModel;
import com.ss.android.ugc.aweme.account.business.trusted.experiments.TrustedEnvStrategyExperiment;
import com.ss.android.ugc.aweme.account.business.twostep.fragments.OnTwoStepFaceLiveAuthResult;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownComponent$init$4$1;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import com.ss.android.ugc.aweme.account.business.ui.AccountEmailInputComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView;
import com.ss.android.ugc.aweme.account.business.ui.AccountOverseasInputComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsViewV2;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyProtocolComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.PrivacyDialogShowScene;
import com.ss.android.ugc.aweme.account.business.ui.TimerStatus;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.CountryCode;
import com.ss.android.ugc.aweme.account.preload.AccountPreloadManager;
import com.ss.android.ugc.aweme.account.service.VerifyFaceLiveResponse;
import com.ss.android.ugc.aweme.account.ui.button.TextClearButton;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedLoginUtils;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.widgets.phone_number.TeenChooseCountryDialog;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.desc.ui.FeedDescFrameLayout;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPJXBrandExposePresenter;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaAsyncPresenter;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.common.AbilityCache;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSyncTitlePresenter;
import com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechMiscHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.fund.redpacket.card.PetFansRedPacketViewHolder;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.LiveChatChannelShareCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.ShareAwemeAnchorCommerceInfoHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.petfansredpacket.PetFansRedPacketCellUI;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.AddCreatorFansGroupActivity;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.live.feedpage.CheckUserLiveStatusResponse;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.lvideo.theater.newui.feed.LoadType;
import com.ss.android.ugc.aweme.lvideo.theater.newui.feed.TheaterFeedViewModel;
import com.ss.android.ugc.aweme.openplatform.ui.AuthSwitchAccountDialog;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.profile.PrivacyChangeType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.identify.PandaIdentityInfo;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.ab.PrivacySettingExplainTextSettings;
import com.ss.android.ugc.aweme.setting.model.PrivacyListSettingInfoModel;
import com.ss.android.ugc.aweme.setting.privacy.closerecommend.CloseRecommendActivity;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatBlockSetting;
import com.ss.android.ugc.aweme.setting.ui.ContactAuthManagerFragment;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleImageRender;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.evade.VideoTaskEvadeRuleManagerForGroot;
import com.ss.android.ugc.aweme.teen.profile.awemelist.collection.viewholder.TeenCollectItemAwemeViewHolder;
import com.ss.android.ugc.aweme.timertask.TimerTaskServiceImpl;
import com.ss.android.ugc.aweme.user.trusted.TrustUserResponseModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.pendant_base.new_user.NewUserBlock;
import com.ss.android.ugc.vcd.DmtLoadingDialog;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.ObservableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS24S0000100_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public class ALambdaS492S0200000_19 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C794850Uzw c794850Uzw, BaseAccountFlowFragment baseAccountFlowFragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = c794850Uzw;
        this.l0 = baseAccountFlowFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C0V03 c0v03, BaseAccountFlowFragment baseAccountFlowFragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0v03;
        this.l0 = baseAccountFlowFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C0V04 c0v04, BaseAccountFlowFragment baseAccountFlowFragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0v04;
        this.l0 = baseAccountFlowFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C0V4A c0v4a, C0V49 c0v49, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0v4a;
        this.l0 = c0v49;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C0V69 c0v69, C0V52 c0v52, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0v69;
        this.l0 = c0v52;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(InterfaceC801120VNz interfaceC801120VNz, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC801120VNz;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C806830VeA c806830VeA, C20980083r c20980083r, int i) {
        super(1);
        this.$t = i;
        this.l1 = c806830VeA;
        this.l0 = c20980083r;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C806830VeA c806830VeA, User user, int i) {
        super(1);
        this.$t = i;
        this.l1 = c806830VeA;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(C807480VfD c807480VfD, C807480VfD c807480VfD2, Ref.ObjectRef<DuxBasicPanel> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = c807480VfD;
        this.l0 = c807480VfD2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C819990VzO c819990VzO, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = c819990VzO;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C820020VzR c820020VzR, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = c820020VzR;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C820030VzS c820030VzS, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = c820030VzS;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C820120Vzb c820120Vzb, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = c820120Vzb;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C820130Vzc c820130Vzc, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = c820130Vzc;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C856600XcF c856600XcF, BaseOneKeyLoginGuideTask baseOneKeyLoginGuideTask, int i) {
        super(1);
        this.$t = i;
        this.l0 = c856600XcF;
        this.l1 = baseOneKeyLoginGuideTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C856600XcF c856600XcF, ForceLoginTask forceLoginTask, int i) {
        super(1);
        this.$t = i;
        this.l0 = c856600XcF;
        this.l1 = forceLoginTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C19SL c19sl, MensaAsyncPresenter mensaAsyncPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = c19sl;
        this.l1 = mensaAsyncPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C19VI c19vi, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = c19vi;
        this.l1 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(Activity activity, InterfaceC801120VNz interfaceC801120VNz, int i) {
        super(1);
        this.$t = i;
        this.l1 = activity;
        this.l0 = interfaceC801120VNz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Activity activity, Activity activity2, Function1<? super C808680Vh9, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = activity;
        this.l1 = activity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(Context context, OnTwoStepFaceLiveAuthResult onTwoStepFaceLiveAuthResult, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = onTwoStepFaceLiveAuthResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Context context, Context context2, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = context;
        this.l1 = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(ViewGroup viewGroup, View view, int i) {
        super(1);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(ViewGroup viewGroup, FeedSyncTitlePresenter feedSyncTitlePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = feedSyncTitlePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(FragmentActivity fragmentActivity, C820330Vzw c820330Vzw, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = c820330Vzw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(FragmentActivity fragmentActivity, AccountQrSmsLoginContainerFragment accountQrSmsLoginContainerFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = accountQrSmsLoginContainerFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(LifecycleOwner lifecycleOwner, C788180UpB c788180UpB, int i) {
        super(1);
        this.$t = i;
        this.l0 = lifecycleOwner;
        this.l1 = c788180UpB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(ServiceConfigurationProvider serviceConfigurationProvider, C0UP7 c0up7, int i) {
        super(1);
        this.$t = i;
        this.l1 = serviceConfigurationProvider;
        this.l0 = c0up7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(HSImageView hSImageView, HSImageView hSImageView2, CancellableContinuation<? super Boolean> cancellableContinuation) {
        super(1);
        this.$t = cancellableContinuation;
        this.l1 = hSImageView;
        this.l0 = hSImageView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(MainTicketGuardManager mainTicketGuardManager, Function3 function3, int i) {
        super(1);
        this.$t = i;
        this.l1 = mainTicketGuardManager;
        this.l0 = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(InitTask initTask, Function2 function2, int i) {
        super(1);
        this.$t = i;
        this.l1 = initTask;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(AwemeTwiceVerifyManager.AnonymousClass1 anonymousClass1, InterfaceC801120VNz interfaceC801120VNz, int i) {
        super(1);
        this.$t = i;
        this.l1 = anonymousClass1;
        this.l0 = interfaceC801120VNz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(BaseAccountFlowFragment baseAccountFlowFragment, C793370UxY c793370UxY, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseAccountFlowFragment;
        this.l1 = c793370UxY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(BaseAccountFlowFragment baseAccountFlowFragment, C793390Uxa c793390Uxa, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseAccountFlowFragment;
        this.l1 = c793390Uxa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(BaseAccountFlowFragment baseAccountFlowFragment, C794840Uzv c794840Uzv, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseAccountFlowFragment;
        this.l1 = c794840Uzv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(BaseAccountFlowFragment baseAccountFlowFragment, C794880Uzz c794880Uzz, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseAccountFlowFragment;
        this.l1 = c794880Uzz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(BaseAccountFlowFragment baseAccountFlowFragment, C0V01 c0v01, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseAccountFlowFragment;
        this.l1 = c0v01;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(BaseAccountFlowFragment baseAccountFlowFragment, C0V0N c0v0n, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseAccountFlowFragment;
        this.l1 = c0v0n;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(BaseAccountFlowFragment baseAccountFlowFragment, Scene scene, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseAccountFlowFragment;
        this.l1 = scene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(BaseAccountFlowFragment baseAccountFlowFragment, Step step, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseAccountFlowFragment;
        this.l1 = step;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(BaseAccountFlowFragment baseAccountFlowFragment, BaseAccountFlowFragment baseAccountFlowFragment2, Function1<? super String, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = baseAccountFlowFragment;
        this.l1 = baseAccountFlowFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(IntegratedLoginViewModel integratedLoginViewModel, BaseAccountLoginFragment baseAccountLoginFragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = integratedLoginViewModel;
        this.l0 = baseAccountLoginFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = modifyMobileInputPhoneFragment;
        this.l0 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(ChooseCountryDialog chooseCountryDialog, C1461305h2 c1461305h2, int i) {
        super(1);
        this.$t = i;
        this.l1 = chooseCountryDialog;
        this.l0 = c1461305h2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(PhonePasswordLoginFragmentV2 phonePasswordLoginFragmentV2, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = phonePasswordLoginFragmentV2;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(AccountSmsInputCodeContainerFragment accountSmsInputCodeContainerFragment, C0V6E c0v6e, int i) {
        super(1);
        this.$t = i;
        this.l1 = accountSmsInputCodeContainerFragment;
        this.l0 = c0v6e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(BaseSmsLoginInputSmsLogic baseSmsLoginInputSmsLogic, C0V6E c0v6e, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseSmsLoginInputSmsLogic;
        this.l0 = c0v6e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(DialogSmsLoginInputPhoneFragmentV2 dialogSmsLoginInputPhoneFragmentV2, AccountOtherLoginSectionView accountOtherLoginSectionView, int i) {
        super(1);
        this.$t = i;
        this.l1 = dialogSmsLoginInputPhoneFragmentV2;
        this.l0 = accountOtherLoginSectionView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(PhoneSmsLoginInputPhoneFragmentV2 phoneSmsLoginInputPhoneFragmentV2, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = phoneSmsLoginInputPhoneFragmentV2;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(SmsLoginInputSmsPadDialog smsLoginInputSmsPadDialog, C0V6E c0v6e, int i) {
        super(1);
        this.$t = i;
        this.l1 = smsLoginInputSmsPadDialog;
        this.l0 = c0v6e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(CreateSubAccountFragment createSubAccountFragment, CreateSubAccountFragment createSubAccountFragment2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = createSubAccountFragment;
        this.l0 = createSubAccountFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(TrustedEnvViewModel trustedEnvViewModel, TrustedEnvFragmentConfig trustedEnvFragmentConfig, int i) {
        super(1);
        this.$t = i;
        this.l1 = trustedEnvViewModel;
        this.l0 = trustedEnvFragmentConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(AccountEmailInputComponent accountEmailInputComponent, AccountEmailInputComponent accountEmailInputComponent2, Function1<? super AbstractC797720VAx, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = accountEmailInputComponent;
        this.l0 = accountEmailInputComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(AccountOtherLoginSectionView accountOtherLoginSectionView, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = accountOtherLoginSectionView;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(AccountOtherLoginSectionView accountOtherLoginSectionView, AccountOverseasEmailInputEmailContainerFragment accountOverseasEmailInputEmailContainerFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = accountOtherLoginSectionView;
        this.l1 = accountOverseasEmailInputEmailContainerFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(AccountPasswordInputView accountPasswordInputView, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = accountPasswordInputView;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(AccountPrivacyProtocolComponent accountPrivacyProtocolComponent, AccountPrivacyProtocolComponent accountPrivacyProtocolComponent2, Function1<? super AbstractC797650VAq, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = accountPrivacyProtocolComponent;
        this.l0 = accountPrivacyProtocolComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(TeenChooseCountryDialog teenChooseCountryDialog, C1458705gc c1458705gc, int i) {
        super(1);
        this.$t = i;
        this.l1 = teenChooseCountryDialog;
        this.l0 = c1458705gc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(DetailPagePanelViewModel detailPagePanelViewModel, DPPJXBrandExposePresenter dPPJXBrandExposePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = detailPagePanelViewModel;
        this.l1 = dPPJXBrandExposePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(AbilityCache abilityCache, AbilityCache<T> abilityCache2, FragmentActivity fragmentActivity) {
        super(1);
        this.$t = fragmentActivity;
        this.l1 = abilityCache;
        this.l0 = abilityCache2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(PetFansRedPacketViewHolder petFansRedPacketViewHolder, PetFansRedPacketViewHolder petFansRedPacketViewHolder2, Function2<? super Integer, ? super Long, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = petFansRedPacketViewHolder;
        this.l0 = petFansRedPacketViewHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(LiveChatChannelShareCardHandler liveChatChannelShareCardHandler, LiveChatChannelShareCardHandler liveChatChannelShareCardHandler2, List<C20453114tq> list) {
        super(1);
        this.$t = list;
        this.l1 = liveChatChannelShareCardHandler;
        this.l0 = liveChatChannelShareCardHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(ShareAwemeAnchorCommerceInfoHandler shareAwemeAnchorCommerceInfoHandler, ShareAwemeAnchorCommerceInfoHandler shareAwemeAnchorCommerceInfoHandler2, List<C20453114tq> list) {
        super(1);
        this.$t = list;
        this.l1 = shareAwemeAnchorCommerceInfoHandler;
        this.l0 = shareAwemeAnchorCommerceInfoHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(UserLiveStatus userLiveStatus, User user, int i) {
        super(1);
        this.$t = i;
        this.l0 = userLiveStatus;
        this.l1 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(TheaterFeedViewModel theaterFeedViewModel, LoadType loadType, int i) {
        super(1);
        this.$t = i;
        this.l1 = theaterFeedViewModel;
        this.l0 = loadType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(AuthSwitchAccountDialog authSwitchAccountDialog, AuthSwitchAccountDialog authSwitchAccountDialog2, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = authSwitchAccountDialog;
        this.l0 = authSwitchAccountDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(PandaIdentityInfo pandaIdentityInfo, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = pandaIdentityInfo;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(ISettingControlItemDialog iSettingControlItemDialog, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = iSettingControlItemDialog;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(CloseRecommendActivity closeRecommendActivity, CommonItemView commonItemView, int i) {
        super(1);
        this.$t = i;
        this.l1 = closeRecommendActivity;
        this.l0 = commonItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(ContactAuthManagerFragment contactAuthManagerFragment, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = contactAuthManagerFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(PreviewNleImageRender previewNleImageRender, Layer layer, int i) {
        super(1);
        this.$t = i;
        this.l1 = previewNleImageRender;
        this.l0 = layer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(VideoTaskEvadeRuleManagerForGroot videoTaskEvadeRuleManagerForGroot, VideoTaskEvadeRuleManagerForGroot videoTaskEvadeRuleManagerForGroot2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = videoTaskEvadeRuleManagerForGroot;
        this.l0 = videoTaskEvadeRuleManagerForGroot2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(TimerTaskServiceImpl timerTaskServiceImpl, ITimerTask iTimerTask, int i) {
        super(1);
        this.$t = i;
        this.l1 = timerTaskServiceImpl;
        this.l0 = iTimerTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(NewUserBlock newUserBlock, NewUserBlock newUserBlock2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = newUserBlock;
        this.l0 = newUserBlock2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(ObservableEmitter observableEmitter, ObservableEmitter<List<C806850VeC>> observableEmitter2, C806830VeA c806830VeA) {
        super(1);
        this.$t = c806830VeA;
        this.l0 = observableEmitter;
        this.l1 = observableEmitter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(Boolean bool, AddCreatorFansGroupActivity addCreatorFansGroupActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = bool;
        this.l1 = addCreatorFansGroupActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(WeakReference weakReference, WeakReference<C947280aeJ> weakReference2, TapEvent tapEvent) {
        super(1);
        this.$t = tapEvent;
        this.l1 = weakReference;
        this.l0 = weakReference2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Collection collection, Collection<Aweme> collection2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l0 = collection;
        this.l1 = collection2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = atomicBoolean;
        this.l0 = atomicBoolean2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Function0 function0, Function0<Unit> function02, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Function1 function1, Function1<? super Integer, Unit> function12, Activity activity) {
        super(1);
        this.$t = activity;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Function1 function1, Function1<? super Bundle, Unit> function12, Bundle bundle) {
        super(1);
        this.$t = bundle;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Function1 function1, Function1<? super C0V6J, Unit> function12, AccountOverseasInputComponent accountOverseasInputComponent) {
        super(1);
        this.$t = accountOverseasInputComponent;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Function1 function1, Function1<? super T, ? extends K> function12, K k) {
        super(1);
        this.$t = k;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Function1 function1, Function1<? super List<TrustUserResponseModel>, Unit> function12, List<String> list) {
        super(1);
        this.$t = list;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Function1 function1, Function1<? super Function1<? super Boolean, Boolean>, Unit> function12, Function1<? super Function1<? super Boolean, Boolean>, Unit> function13) {
        super(1);
        this.$t = function13;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Function1 function1, Function1<? super List<C0VE7>, Unit> function12, CancellableContinuation<? super List<C0VE7>> cancellableContinuation) {
        super(1);
        this.$t = cancellableContinuation;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Ref.ObjectRef objectRef, Ref.ObjectRef<ChatBlockSetting> objectRef2, C820540W0r c820540W0r) {
        super(1);
        this.$t = c820540W0r;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Ref.ObjectRef objectRef, Ref.ObjectRef<ChatBlockSetting> objectRef2, C820550W0s c820550W0s) {
        super(1);
        this.$t = c820550W0s;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Ref.ObjectRef objectRef, Ref.ObjectRef<AccountStatusViewDialog> objectRef2, TaskCompletionSource<Boolean> taskCompletionSource) {
        super(1);
        this.$t = taskCompletionSource;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Ref.ObjectRef objectRef, Ref.ObjectRef<Function1<TapEvent, Unit>> objectRef2, TapEvent tapEvent) {
        super(1);
        this.$t = tapEvent;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Ref.ObjectRef objectRef, Ref.ObjectRef<Uri> objectRef2, FeedBottomXiGuaRelativeVideoPresenter feedBottomXiGuaRelativeVideoPresenter) {
        super(1);
        this.$t = feedBottomXiGuaRelativeVideoPresenter;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Ref.ObjectRef objectRef, Ref.ObjectRef<InterfaceC774630UKc> objectRef2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS492S0200000_19(kotlin.jvm.internal.Ref.ObjectRef r3, kotlin.jvm.internal.Ref.ObjectRef<com.bytedance.android.gamecp.common.utils.AnimationStatus> r4, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 2: goto Lf;
                case 3: goto L5;
                case 4: goto L5;
                case 5: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS492S0200000_19.<init>(kotlin.jvm.internal.Ref$ObjectRef, kotlin.jvm.functions.Function1, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(CancellableContinuation cancellableContinuation, CancellableContinuation<? super List<TrustedEnvFragmentConfig>> cancellableContinuation2, List<? extends BaseLoginMethod> list) {
        super(1);
        this.$t = list;
        this.l0 = cancellableContinuation;
        this.l1 = cancellableContinuation2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(Pair[] pairArr, Pair<TextView, C0VGN>[] pairArr2, AccountPhoneSmsViewV2 accountPhoneSmsViewV2) {
        super(1);
        this.$t = accountPhoneSmsViewV2;
        this.l0 = pairArr;
        this.l1 = pairArr2;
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
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            case 114:
                return invoke$114(this, obj);
            case 115:
                return invoke$115(this, obj);
            case 116:
                return invoke$116(this, obj);
            case 117:
                return invoke$117(this, obj);
            case 118:
                return invoke$118(this, obj);
            case 119:
                return invoke$119(this, obj);
            case 120:
                return invoke$120(this, obj);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj);
            case 122:
                return invoke$122(this, obj);
            case 123:
                return invoke$123(this, obj);
            case 124:
                return invoke$124(this, obj);
            default:
                return null;
        }
    }

    public final void invoke$0(boolean z) {
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TicketInitTaskManager doInitialize ");
            sb.append((InitTask) this.l1);
            sb.append(" success \nstackTrace: ");
            sb.append(Log.getStackTraceString(new Throwable()));
            C812910Vny.LIZIZ("TicketInitTaskManager", StringBuilderCache.release(sb));
        }
        Function2 function2 = (Function2) this.l0;
        if (function2 != null) {
            function2.invoke((InitTask) this.l1, C812860Vnt.LIZIZ);
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        ((TimerTaskServiceImpl) aLambdaS492S0200000_19.l1).updateTimerTask((ITimerTask) aLambdaS492S0200000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        ((DYUnbindMobileActivity) aLambdaS492S0200000_19.l1).v4((C795420V2b) obj, (Bundle) aLambdaS492S0200000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        aLambdaS492S0200000_19.invoke$0(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        ((LiveChatChannelShareCardHandler) aLambdaS492S0200000_19.l1).LJIILJJIL((List) aLambdaS492S0200000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        ((ShareAwemeAnchorCommerceInfoHandler) aLambdaS492S0200000_19.l1).LJIILJJIL((List) aLambdaS492S0200000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        ((HSImageView) aLambdaS492S0200000_19.l1).animate().cancel();
        CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS492S0200000_19.l0;
        Boolean bool = Boolean.FALSE;
        Result.m1866constructorimpl(bool);
        cancellableContinuation.resumeWith(bool);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        final ChatBlockSetting chatBlockSetting = (ChatBlockSetting) obj;
        final C819990VzO c819990VzO = (C819990VzO) aLambdaS492S0200000_19.l1;
        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS492S0200000_19.l0;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0VzP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int size;
                CommonItemView commonItemView = c819990VzO.c;
                if (commonItemView != null) {
                    commonItemView.setVisibility(0);
                }
                ArrayList<String> arrayListLIZ = chatBlockSetting.LIZ();
                if (arrayListLIZ != null && (size = arrayListLIZ.size()) != 0) {
                    CommonItemView commonItemView2 = c819990VzO.c;
                    if (commonItemView2 != null) {
                        String string = fragmentActivity.getString(R.string.__res_0x7f117b80);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(size)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        commonItemView2.setRightText(str);
                        return;
                    }
                    return;
                }
                CommonItemView commonItemView3 = c819990VzO.c;
                if (commonItemView3 == null) {
                    return;
                }
                commonItemView3.setRightText("");
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        final PrivacyListSettingInfoModel privacyListSettingInfoModel = (PrivacyListSettingInfoModel) obj;
        if (privacyListSettingInfoModel != null) {
            final C820120Vzb c820120Vzb = (C820120Vzb) aLambdaS492S0200000_19.l1;
            final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS492S0200000_19.l0;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0VzZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (privacyListSettingInfoModel.getTotal() > 0) {
                        CommonItemView commonItemView = c820120Vzb.c;
                        if (commonItemView != null) {
                            String string = fragmentActivity.getString(R.string.__res_0x7f117dd9);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(privacyListSettingInfoModel.getTotal())}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            commonItemView.setRightText(str);
                            return;
                        }
                        return;
                    }
                    CommonItemView commonItemView2 = c820120Vzb.c;
                    if (commonItemView2 == null) {
                        return;
                    }
                    commonItemView2.setRightText("");
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        final PrivacyListSettingInfoModel privacyListSettingInfoModel = (PrivacyListSettingInfoModel) obj;
        if (privacyListSettingInfoModel != null) {
            final C820150Vze c820150Vze = (C820150Vze) aLambdaS492S0200000_19.l1;
            final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS492S0200000_19.l0;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0VzV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (privacyListSettingInfoModel.getVisible()) {
                        CommonItemView commonItemView = c820150Vze.c;
                        if (commonItemView != null) {
                            commonItemView.setVisibility(0);
                        }
                        if (privacyListSettingInfoModel.getTotal() > 0) {
                            CommonItemView commonItemView2 = c820150Vze.c;
                            if (commonItemView2 != null) {
                                String string = fragmentActivity.getString(R.string.__res_0x7f117dd9);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(privacyListSettingInfoModel.getTotal())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                commonItemView2.setRightText(str);
                                return;
                            }
                            return;
                        }
                        CommonItemView commonItemView3 = c820150Vze.c;
                        if (commonItemView3 == null) {
                            return;
                        }
                        commonItemView3.setRightText("");
                        return;
                    }
                    CommonItemView commonItemView4 = c820150Vze.c;
                    if (commonItemView4 == null) {
                        return;
                    }
                    commonItemView4.setVisibility(8);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        final PrivacyListSettingInfoModel privacyListSettingInfoModel = (PrivacyListSettingInfoModel) obj;
        if (privacyListSettingInfoModel != null) {
            final C820150Vze c820150Vze = (C820150Vze) aLambdaS492S0200000_19.l1;
            final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS492S0200000_19.l0;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0VzW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (privacyListSettingInfoModel.getVisible()) {
                        CommonItemView commonItemView = c820150Vze.c;
                        if (commonItemView != null) {
                            commonItemView.setVisibility(0);
                        }
                        if (privacyListSettingInfoModel.getTotal() > 0) {
                            CommonItemView commonItemView2 = c820150Vze.c;
                            if (commonItemView2 != null) {
                                String string = fragmentActivity.getString(R.string.__res_0x7f117dd9);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(privacyListSettingInfoModel.getTotal())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                commonItemView2.setRightText(str);
                                return;
                            }
                            return;
                        }
                        CommonItemView commonItemView3 = c820150Vze.c;
                        if (commonItemView3 == null) {
                            return;
                        }
                        commonItemView3.setRightText("");
                        return;
                    }
                    CommonItemView commonItemView4 = c820150Vze.c;
                    if (commonItemView4 == null) {
                        return;
                    }
                    commonItemView4.setVisibility(8);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        final PrivacyListSettingInfoModel privacyListSettingInfoModel = (PrivacyListSettingInfoModel) obj;
        if (privacyListSettingInfoModel != null) {
            final C820020VzR c820020VzR = (C820020VzR) aLambdaS492S0200000_19.l1;
            final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS492S0200000_19.l0;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0VzT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (privacyListSettingInfoModel.getVisible()) {
                        CommonItemView commonItemView = c820020VzR.c;
                        if (commonItemView != null) {
                            commonItemView.setVisibility(0);
                        }
                        if (privacyListSettingInfoModel.getTotal() > 0) {
                            CommonItemView commonItemView2 = c820020VzR.c;
                            if (commonItemView2 != null) {
                                String string = fragmentActivity.getString(R.string.__res_0x7f117dd9);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(privacyListSettingInfoModel.getTotal())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                commonItemView2.setRightText(str);
                                return;
                            }
                            return;
                        }
                        CommonItemView commonItemView3 = c820020VzR.c;
                        if (commonItemView3 == null) {
                            return;
                        }
                        commonItemView3.setRightText("");
                        return;
                    }
                    CommonItemView commonItemView4 = c820020VzR.c;
                    if (commonItemView4 == null) {
                        return;
                    }
                    commonItemView4.setVisibility(8);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        final PrivacyListSettingInfoModel privacyListSettingInfoModel = (PrivacyListSettingInfoModel) obj;
        if (privacyListSettingInfoModel != null) {
            final C820160Vzf c820160Vzf = (C820160Vzf) aLambdaS492S0200000_19.l1;
            final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS492S0200000_19.l0;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0VzX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (privacyListSettingInfoModel.getVisible()) {
                        CommonItemView commonItemView = c820160Vzf.c;
                        if (commonItemView != null) {
                            commonItemView.setVisibility(0);
                        }
                        if (privacyListSettingInfoModel.getTotal() > 0) {
                            CommonItemView commonItemView2 = c820160Vzf.c;
                            if (commonItemView2 != null) {
                                String string = fragmentActivity.getString(R.string.__res_0x7f117dd9);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(privacyListSettingInfoModel.getTotal())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                commonItemView2.setRightText(str);
                                return;
                            }
                            return;
                        }
                        CommonItemView commonItemView3 = c820160Vzf.c;
                        if (commonItemView3 == null) {
                            return;
                        }
                        commonItemView3.setRightText("");
                        return;
                    }
                    CommonItemView commonItemView4 = c820160Vzf.c;
                    if (commonItemView4 == null) {
                        return;
                    }
                    commonItemView4.setVisibility(8);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        final PrivacyListSettingInfoModel privacyListSettingInfoModel = (PrivacyListSettingInfoModel) obj;
        if (privacyListSettingInfoModel != null) {
            final C820160Vzf c820160Vzf = (C820160Vzf) aLambdaS492S0200000_19.l1;
            final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS492S0200000_19.l0;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0VzY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (privacyListSettingInfoModel.getVisible()) {
                        CommonItemView commonItemView = c820160Vzf.c;
                        if (commonItemView != null) {
                            commonItemView.setVisibility(0);
                        }
                        if (privacyListSettingInfoModel.getTotal() > 0) {
                            CommonItemView commonItemView2 = c820160Vzf.c;
                            if (commonItemView2 != null) {
                                String string = fragmentActivity.getString(R.string.__res_0x7f117dd9);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(privacyListSettingInfoModel.getTotal())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                commonItemView2.setRightText(str);
                                return;
                            }
                            return;
                        }
                        CommonItemView commonItemView3 = c820160Vzf.c;
                        if (commonItemView3 == null) {
                            return;
                        }
                        commonItemView3.setRightText("");
                        return;
                    }
                    CommonItemView commonItemView4 = c820160Vzf.c;
                    if (commonItemView4 == null) {
                        return;
                    }
                    commonItemView4.setVisibility(8);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        final PrivacyListSettingInfoModel privacyListSettingInfoModel = (PrivacyListSettingInfoModel) obj;
        if (privacyListSettingInfoModel != null) {
            final C820030VzS c820030VzS = (C820030VzS) aLambdaS492S0200000_19.l1;
            final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS492S0200000_19.l0;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0VzU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (privacyListSettingInfoModel.getVisible()) {
                        CommonItemView commonItemView = c820030VzS.c;
                        if (commonItemView != null) {
                            commonItemView.setVisibility(0);
                        }
                        if (privacyListSettingInfoModel.getTotal() > 0) {
                            CommonItemView commonItemView2 = c820030VzS.c;
                            if (commonItemView2 != null) {
                                String string = fragmentActivity.getString(R.string.__res_0x7f117dd9);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(privacyListSettingInfoModel.getTotal())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                commonItemView2.setRightText(str);
                                return;
                            }
                            return;
                        }
                        CommonItemView commonItemView3 = c820030VzS.c;
                        if (commonItemView3 == null) {
                            return;
                        }
                        commonItemView3.setRightText("");
                        return;
                    }
                    CommonItemView commonItemView4 = c820030VzS.c;
                    if (commonItemView4 == null) {
                        return;
                    }
                    commonItemView4.setVisibility(8);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        final PrivacyListSettingInfoModel privacyListSettingInfoModel = (PrivacyListSettingInfoModel) obj;
        if (privacyListSettingInfoModel != null) {
            final C820130Vzc c820130Vzc = (C820130Vzc) aLambdaS492S0200000_19.l1;
            final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS492S0200000_19.l0;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Vza
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (privacyListSettingInfoModel.getTotal() > 0) {
                        CommonItemView commonItemView = c820130Vzc.c;
                        if (commonItemView != null) {
                            String string = fragmentActivity.getString(R.string.__res_0x7f117dd9);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(privacyListSettingInfoModel.getTotal())}, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            commonItemView.setRightText(str);
                            return;
                        }
                        return;
                    }
                    CommonItemView commonItemView2 = c820130Vzc.c;
                    if (commonItemView2 == null) {
                        return;
                    }
                    commonItemView2.setRightText("");
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((ISettingControlItemDialog) aLambdaS492S0200000_19.l1).setChecked((View) aLambdaS492S0200000_19.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((VideoTaskEvadeRuleManagerForGroot) aLambdaS492S0200000_19.l1).onResultChange(zBooleanValue);
        ((Function1) aLambdaS492S0200000_19.l0).invoke(Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TeenCollectItemAwemeViewHolder teenCollectItemAwemeViewHolder = (TeenCollectItemAwemeViewHolder) aLambdaS492S0200000_19.l1;
        Function2<View, Aweme, Unit> function2 = teenCollectItemAwemeViewHolder.a;
        if (function2 != null) {
            View itemView = teenCollectItemAwemeViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            function2.invoke(itemView, (Aweme) aLambdaS492S0200000_19.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        return Integer.valueOf(ComparisonsKt__ComparisonsKt.compareValues((Comparable) ((Function1) aLambdaS492S0200000_19.l1).invoke(obj), (Comparable) aLambdaS492S0200000_19.l0));
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        ?? titleFromVip = (String) obj;
        Intrinsics.checkNotNullParameter(titleFromVip, "titleFromVip");
        ((Ref.ObjectRef) aLambdaS492S0200000_19.l1).element = titleFromVip;
        ((Function1) aLambdaS492S0200000_19.l0).invoke(new ALambdaS70S1000000_19(titleFromVip, 31));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IntegratedLoginViewModel integratedLoginViewModel = (IntegratedLoginViewModel) aLambdaS492S0200000_19.l1;
        BaseAccountLoginFragment baseAccountLoginFragment = (BaseAccountLoginFragment) aLambdaS492S0200000_19.l0;
        integratedLoginViewModel.getClass();
        IntegratedLoginViewModel.bl1(baseAccountLoginFragment);
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DYUnbindMobileActivity) aLambdaS492S0200000_19.l1).v4(null, (Bundle) aLambdaS492S0200000_19.l0);
        return Boolean.TRUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Function1 function1;
        T t2 = ((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element;
        if (t2 == AnimationStatus.IDLE && (function1 = (Function1) aLambdaS492S0200000_19.l1) != null) {
            function1.invoke(((AnimationStatus) t2).name());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        int i;
        C0VFW c0vfw;
        C0V19 c0v19 = (C0V19) obj;
        if (c0v19 != null && (c0vfw = (C0VFW) c0v19.LIZ) != null) {
            i = c0vfw.LJIIJJI;
        } else {
            int i2 = AccountCountDownView.n;
            i = AccountCountDownView.n;
        }
        ((C0V4D) aLambdaS492S0200000_19.l1).pW((PhoneNumberUtil.PhoneNumber) aLambdaS492S0200000_19.l0, i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        int i;
        C0VFW c0vfw;
        C0V19 c0v19 = (C0V19) obj;
        if (c0v19 != null && (c0vfw = (C0VFW) c0v19.LIZ) != null) {
            i = c0vfw.LJIIJJI;
        } else {
            int i2 = AccountCountDownView.n;
            i = AccountCountDownView.n;
        }
        ((C0V4D) aLambdaS492S0200000_19.l1).pW((PhoneNumberUtil.PhoneNumber) aLambdaS492S0200000_19.l0, i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        CommonRequestResponse commonRequestResponse = (CommonRequestResponse) obj;
        if (((C0V03) aLambdaS492S0200000_19.l1).LIZLLL == Scene.BIND_SAFE_PHONE) {
            C0V6R.LJI((BaseAccountFlowFragment) aLambdaS492S0200000_19.l0, commonRequestResponse.data);
        } else {
            C0V6R.LJIIIIZZ((BaseAccountFlowFragment) aLambdaS492S0200000_19.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS492S0200000_19.l0;
        C0V01 c0v01 = (C0V01) aLambdaS492S0200000_19.l1;
        C0V6R.LJIIJJI(baseAccountFlowFragment, c0v01.LIZLLL, c0v01.LJ, null, (C810030VjK) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS492S0200000_19.l0;
        C794880Uzz c794880Uzz = (C794880Uzz) aLambdaS492S0200000_19.l1;
        C0V6R.LJIIJJI(baseAccountFlowFragment, c794880Uzz.LIZJ, c794880Uzz.LIZLLL, null, (C810080VjP) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Throwable th = (Throwable) obj;
        ServiceConfigurationProvider serviceConfigurationProvider = (ServiceConfigurationProvider) aLambdaS492S0200000_19.l1;
        Intrinsics.checkNotNull(th);
        C0UP7 c0up7 = (C0UP7) aLambdaS492S0200000_19.l0;
        serviceConfigurationProvider.getClass();
        ServiceConfigurationProvider.LIZIZ(th, c0up7);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C0V4A) aLambdaS492S0200000_19.l1).a.invoke((C0V49) aLambdaS492S0200000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        ((C856600XcF) aLambdaS492S0200000_19.l0).LJ();
        Disposable disposable = ((BaseOneKeyLoginGuideTask) aLambdaS492S0200000_19.l1).c;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Function1 function1;
        T t2 = ((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element;
        if (t2 == com.bytedance.android.live.core.utils.AnimationStatus.IDLE && (function1 = (Function1) aLambdaS492S0200000_19.l1) != null) {
            function1.invoke(((com.bytedance.android.live.core.utils.AnimationStatus) t2).name());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        ((C856600XcF) aLambdaS492S0200000_19.l0).LIZIZ();
        Lazy lazy = LoginShowThemeHelperV2.LIZ;
        LoginShowThemeHelperV2.LIZLLL = null;
        Disposable disposable = ((BaseOneKeyLoginGuideTask) aLambdaS492S0200000_19.l1).b;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        ((C856600XcF) aLambdaS492S0200000_19.l0).LIZIZ();
        Lazy lazy = LoginShowThemeHelperV2.LIZ;
        LoginShowThemeHelperV2.LIZLLL = null;
        Disposable disposable = ((ForceLoginTask) aLambdaS492S0200000_19.l1).d;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C0V69) aLambdaS492S0200000_19.l1).a.invoke((C0V52) aLambdaS492S0200000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C0V69) aLambdaS492S0200000_19.l1).a.invoke((C0V52) aLambdaS492S0200000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C0V69) aLambdaS492S0200000_19.l1).a.invoke((C0V52) aLambdaS492S0200000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        ((AccountEmailInputComponent) aLambdaS492S0200000_19.l1).getUiStateDiffer().LIZLLL(new ALambdaS242S0300000_19((Function1) aLambdaS492S0200000_19.l0, (Function1<? super AbstractC797720VAx, Unit>) aLambdaS492S0200000_19.l1, (AccountEmailInputComponent) obj, (Editable) 13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        PrivacyDialogShowScene privacyDialogShowScene = (PrivacyDialogShowScene) obj;
        if (privacyDialogShowScene != PrivacyDialogShowScene.NONE) {
            AccountPrivacyProtocolComponent accountPrivacyProtocolComponent = (AccountPrivacyProtocolComponent) aLambdaS492S0200000_19.l1;
            AccountPrivacyView.LJI(accountPrivacyProtocolComponent.b, null, new ALambdaS293S0300000_19((Function1) aLambdaS492S0200000_19.l0, (Function1<? super AbstractC797650VAq, Unit>) privacyDialogShowScene, (PrivacyDialogShowScene) accountPrivacyProtocolComponent, (AccountPrivacyProtocolComponent) 5), 3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        List list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        C0QZ2.LIZ((CancellableContinuation) aLambdaS492S0200000_19.l0, AccountIntegratedLoginUtils.LIZ(list, (List) aLambdaS492S0200000_19.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        ((LifecycleOwner) aLambdaS492S0200000_19.l0).getLifecycle().removeObserver((C788180UpB) aLambdaS492S0200000_19.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LifecycleOwner) aLambdaS492S0200000_19.l0).getLifecycle().removeObserver((C788180UpB) aLambdaS492S0200000_19.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        VisualSpeechMiscHelper visualSpeechMiscHelper = VisualSpeechMiscHelper.LIZ;
        Aweme aweme = ((C19VI) aLambdaS492S0200000_19.l0).getAweme();
        FragmentActivity activity = ((Fragment) aLambdaS492S0200000_19.l1).getActivity();
        visualSpeechMiscHelper.getClass();
        VisualSpeechMiscHelper.LIZIZ(activity, aweme, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        C801500VPl user = (C801500VPl) obj;
        Intrinsics.checkNotNullParameter(user, "user");
        C395360FVj.LIZ(new ALambdaS293S0300000_19((C806830VeA) aLambdaS492S0200000_19.l1, user, (User) aLambdaS492S0200000_19.l0, 12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        ObservableEmitter observableEmitter = (ObservableEmitter) aLambdaS492S0200000_19.l0;
        ALambdaS492S0200000_19 aLambdaS492S0200000_192 = new ALambdaS492S0200000_19((C806830VeA) aLambdaS492S0200000_19.l1, (C20980083r) obj, 97);
        if (observableEmitter != null && !observableEmitter.isDisposed()) {
            aLambdaS492S0200000_192.invoke(observableEmitter);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        if (((Number) obj).intValue() == 1) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "contact_privacy_setting");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pause_sync_reconfirm", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.ContactAuthManagerFragment", "com.ss.android.ugc.aweme.setting.ui.ContactAuthManagerFragment$setDialogItemData$onItemClickListener$1$1", "invoke", "(I)V", "0");
            ((ContactAuthManagerFragment) aLambdaS492S0200000_19.l1).vV(((View) aLambdaS492S0200000_19.l0).getId());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, X.0UKc] */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        ?? r5 = (InterfaceC774630UKc) obj;
        if (r5 != 0) {
            ((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element = r5;
            ((Function0) aLambdaS492S0200000_19.l1).invoke();
        } else {
            InterfaceC774620UKb interfaceC774620UKb = (InterfaceC774620UKb) ((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element;
            if (interfaceC774620UKb != null) {
                interfaceC774620UKb.LIZLLL(null, "{\"type\":\"tuple\",\"class\":\"[int32]\",\"fields\":{\"0\":{\"type\":\"primitive\",\"class\":\"int32\"}}}", "stop");
            }
            ((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        PreviewNleImageRender previewNleImageRender = (PreviewNleImageRender) aLambdaS492S0200000_19.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addLayer ");
        sb.append((Layer) aLambdaS492S0200000_19.l0);
        sb.append(" fail ");
        sb.append(iIntValue);
        previewNleImageRender.LJJ(1004, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        PreviewNleImageRender previewNleImageRender = (PreviewNleImageRender) aLambdaS492S0200000_19.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLayer ");
        sb.append((Layer) aLambdaS492S0200000_19.l0);
        sb.append(" fail ");
        sb.append(iIntValue);
        previewNleImageRender.LJJ(1004, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        String str = (String) obj;
        if (str != null && str.length() != 0) {
            Intent intent = new Intent();
            intent.setData(Uri.parse(str));
            return AppBaseUtils.LIZJ((Context) aLambdaS492S0200000_19.l0, intent);
        }
        C1092020ePl.LIZJ((Context) aLambdaS492S0200000_19.l0, (String) ((Ref.ObjectRef) aLambdaS492S0200000_19.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load new user landing icon success=");
        sb.append(zBooleanValue);
        C779860Ubl.LIZJ("NewUserBlock", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((NewUserBlock) aLambdaS492S0200000_19.l1).a, R.id.k2z)).setVisibility(0);
        } else {
            ((Function0) aLambdaS492S0200000_19.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("plugin not install for first install:");
        sb.append(th);
        CrashlyticsWrapper.log(4, "AwemeTwiceVerifyManager", StringBuilderCache.release(sb));
        if (th instanceof NoClassDefFoundError) {
            AwemeTwiceVerifyManager.AnonymousClass1 anonymousClass1 = (AwemeTwiceVerifyManager.AnonymousClass1) aLambdaS492S0200000_19.l1;
            InterfaceC801120VNz interfaceC801120VNz = (InterfaceC801120VNz) aLambdaS492S0200000_19.l0;
            anonymousClass1.getClass();
            AwemeTwiceVerifyManager.AnonymousClass1.LIZJ(interfaceC801120VNz);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        int i;
        C0VFW c0vfw;
        C0V19 c0v19 = (C0V19) obj;
        ((C0V4D) aLambdaS492S0200000_19.l1)._$_findCachedViewById(R.id.hv7).setVisibility(8);
        if (c0v19 != null && (c0vfw = (C0VFW) c0v19.LIZ) != null) {
            i = c0vfw.LJIIJJI;
        } else {
            int i2 = AccountCountDownView.n;
            i = AccountCountDownView.n;
        }
        ((C0V4D) aLambdaS492S0200000_19.l1).pW((PhoneNumberUtil.PhoneNumber) aLambdaS492S0200000_19.l0, i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        C795380V1x c795380V1x = (C795380V1x) obj;
        if (c795380V1x != null && c795380V1x.LIZ != null) {
            BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS492S0200000_19.l0;
            C0V0N c0v0n = (C0V0N) aLambdaS492S0200000_19.l1;
            Scene scene = c0v0n.LIZJ;
            Step step = c0v0n.LIZLLL;
            C810030VjK userInfo = c795380V1x.LIZ;
            Intrinsics.checkNotNullExpressionValue(userInfo, "userInfo");
            C0V6R.LJFF(baseAccountFlowFragment, scene, step, userInfo);
        } else {
            BaseAccountFlowFragment baseAccountFlowFragment2 = (BaseAccountFlowFragment) aLambdaS492S0200000_19.l0;
            C0V0N c0v0n2 = (C0V0N) aLambdaS492S0200000_19.l1;
            C0V6R.LIZLLL(baseAccountFlowFragment2, -10000, "the info is null", c0v0n2.LIZJ, c0v0n2.LIZLLL, c795380V1x.result, c795380V1x);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        CommonRequestResponse commonRequestResponse = (CommonRequestResponse) obj;
        if (commonRequestResponse != null && commonRequestResponse.LIZ != null) {
            BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS492S0200000_19.l0;
            C793370UxY c793370UxY = (C793370UxY) aLambdaS492S0200000_19.l1;
            Scene scene = c793370UxY.LIZ;
            Step step = c793370UxY.LIZIZ;
            C810030VjK userInfo = commonRequestResponse.LIZ;
            Intrinsics.checkNotNullExpressionValue(userInfo, "userInfo");
            C0V6R.LJFF(baseAccountFlowFragment, scene, step, userInfo);
        } else {
            BaseAccountFlowFragment baseAccountFlowFragment2 = (BaseAccountFlowFragment) aLambdaS492S0200000_19.l0;
            C793370UxY c793370UxY2 = (C793370UxY) aLambdaS492S0200000_19.l1;
            C0V6R.LIZLLL(baseAccountFlowFragment2, -10000, "the info is null", c793370UxY2.LIZ, c793370UxY2.LIZIZ, commonRequestResponse.data, commonRequestResponse);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        C795340V1t c795340V1t = (C795340V1t) obj;
        if (c795340V1t.LIZ != null) {
            BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS492S0200000_19.l0;
            Scene scene = Scene.LOGIN;
            Step stepEV = baseAccountFlowFragment.EV();
            C810030VjK userInfo = c795340V1t.LIZ;
            Intrinsics.checkNotNullExpressionValue(userInfo, "userInfo");
            C0V6R.LJFF(baseAccountFlowFragment, scene, stepEV, userInfo);
        } else {
            C0V6R.LIZLLL((BaseAccountFlowFragment) aLambdaS492S0200000_19.l0, -10000, "the info is null", Scene.LOGIN, (Step) aLambdaS492S0200000_19.l1, null, c795340V1t);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        BaseAccountFlowFragment it = (BaseAccountFlowFragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof BaseTrustedEnvLogicFragment) {
            ((Function1) aLambdaS492S0200000_19.l1).invoke((Bundle) aLambdaS492S0200000_19.l0);
        } else {
            ((Function1) aLambdaS492S0200000_19.l1).invoke(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        String str;
        Boolean bool = (Boolean) obj;
        C0VGH c0vgh = (C0VGH) ((AccountEmailInputComponent) aLambdaS492S0200000_19.l1).getUiStateDiffer().LIZ();
        if (c0vgh != null) {
            str = c0vgh.LIZ;
        } else {
            str = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str) && bool.booleanValue()) {
            ViewExtensionsKt.LJIIIIZZ((TextClearButton) aLambdaS492S0200000_19.l0);
        } else {
            ViewExtensionsKt.makeGone((TextClearButton) aLambdaS492S0200000_19.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((AccountOtherLoginSectionView) aLambdaS492S0200000_19.l1, R.id.divider);
        if (((Boolean) obj).booleanValue()) {
            ViewExtensionsKt.LJIIIIZZ((View) aLambdaS492S0200000_19.l0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        } else {
            ViewExtensionsKt.makeGone((View) aLambdaS492S0200000_19.l0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Editable editable = (Editable) obj;
        ((Function1) aLambdaS492S0200000_19.l0).invoke(new C0V6I(String.valueOf(editable)));
        ((AccountOverseasInputComponent) aLambdaS492S0200000_19.l1).getUiStateDiffer().LIZLLL(new ALambdaS903S0100000_19(editable, 343));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        String str;
        Boolean bool = (Boolean) obj;
        C0VGI c0vgi = (C0VGI) ((AccountPasswordInputView) aLambdaS492S0200000_19.l1).getUiStateDiffer().LIZ();
        if (c0vgi != null) {
            str = c0vgi.LIZIZ;
        } else {
            str = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str) && bool.booleanValue()) {
            View view = (View) aLambdaS492S0200000_19.l0;
            Intrinsics.checkNotNull(view);
            ViewExtensionsKt.LJIIIIZZ(view);
        } else {
            View view2 = (View) aLambdaS492S0200000_19.l0;
            Intrinsics.checkNotNull(view2);
            ViewExtensionsKt.makeGone(view2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(DeviceidManager.INSTANCE.tryGetDeviceId()) && !((AtomicBoolean) aLambdaS492S0200000_19.l1).getAndSet(true)) {
            ((Function0) aLambdaS492S0200000_19.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        if (ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(DeviceidManager.INSTANCE.tryGetDeviceId()) && !((AtomicBoolean) aLambdaS492S0200000_19.l1).getAndSet(true)) {
            ((Function0) aLambdaS492S0200000_19.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C197347123a.LIZLLL("CloudGameHybridHelper", "receive jsb register message");
            ((Function0) aLambdaS492S0200000_19.l0).invoke();
            Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS492S0200000_19.l1).element;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        C787780UoX c787780UoX = (C787780UoX) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((AbilityCache) aLambdaS492S0200000_19.l1).LIZ);
        sb.append(" changes unexpectedly, event type: ");
        sb.append(c787780UoX.LIZJ);
        CrashlyticsWrapper.log("AbilityCache", StringBuilderCache.release(sb));
        ((AbilityCache) aLambdaS492S0200000_19.l1).LIZIZ.put((FragmentActivity) aLambdaS492S0200000_19.l0, c787780UoX.LIZ.get());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Intent intent = new Intent("android.intent.action.VIEW", (Uri) ((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element);
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(((FeedBottomXiGuaRelativeVideoPresenter) aLambdaS492S0200000_19.l1).getQContext().context(), intent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        boolean z;
        ((Boolean) obj).booleanValue();
        if (Intrinsics.areEqual((Boolean) aLambdaS492S0200000_19.l0, Boolean.FALSE)) {
            z = false;
            C1745020vOz.LJII((AddCreatorFansGroupActivity) aLambdaS492S0200000_19.l1, R.string.__res_0x7f113e0e, 0, 12);
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C197347123a.LIZLLL("CGLynxContainerProvider", "receive jsb register message");
            ((Function0) aLambdaS492S0200000_19.l0).invoke();
            Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS492S0200000_19.l1).element;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        JsonElement jsonElement;
        Map map = (Map) obj;
        if (map != null && (jsonElement = (JsonElement) map.get(Long.valueOf(((UserLiveStatus) aLambdaS492S0200000_19.l0).LIZJ()))) != null) {
            ((User) aLambdaS492S0200000_19.l1).roomData = jsonElement.toString();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        TheaterFeedViewModel theaterFeedViewModel = (TheaterFeedViewModel) aLambdaS492S0200000_19.l1;
        LoadType loadType = (LoadType) aLambdaS492S0200000_19.l0;
        theaterFeedViewModel.getClass();
        int i = C774080UHz.LIZ[loadType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                theaterFeedViewModel.xl1();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            theaterFeedViewModel.bC0();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        EventJsonBuilder eventBuilder = (EventJsonBuilder) obj;
        Intrinsics.checkNotNullParameter(eventBuilder, "eventBuilder");
        eventBuilder.addValuePair("params_for_special", "uc_login");
        eventBuilder.addValuePair("uid_cnt", Integer.valueOf(((AuthSwitchAccountDialog) aLambdaS492S0200000_19.l1).userIds.size()));
        eventBuilder.addValuePair("click_type", (String) ((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        FoldViewOffsetEvent e = (FoldViewOffsetEvent) obj;
        Intrinsics.checkNotNullParameter(e, "e");
        int height = e.getDetail().getHeight();
        int offset = e.getDetail().getOffset();
        if (height == 0) {
            ((Function1) aLambdaS492S0200000_19.l0).invoke(AFLambdaS377S0000000_19.get$arr$(18));
        } else {
            int i = offset / height;
            if (offset >= 3) {
                ((Function1) aLambdaS492S0200000_19.l1).invoke(AFLambdaS377S0000000_19.get$arr$(19));
            } else {
                ((Function1) aLambdaS492S0200000_19.l1).invoke(AFLambdaS377S0000000_19.get$arr$(20));
            }
            if (i >= 1) {
                ((Function1) aLambdaS492S0200000_19.l0).invoke(AFLambdaS377S0000000_19.get$arr$(21));
            } else {
                ((Function1) aLambdaS492S0200000_19.l0).invoke(AFLambdaS377S0000000_19.get$arr$(22));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Function1 function1;
        Map res = (Map) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        Object obj2 = res.get("code");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
        if (((Integer) obj2).intValue() == 1) {
            Object obj3 = res.get("data");
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            Object obj4 = TypeIntrinsics.asMutableMap(obj3).get("status");
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
            if (Intrinsics.areEqual(obj4, "loggedIn")) {
                T t2 = ((Ref.ObjectRef) aLambdaS492S0200000_19.l1).element;
                if (t2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("handleFollow");
                    function1 = null;
                } else {
                    function1 = (Function1) t2;
                }
                function1.invoke((TapEvent) aLambdaS492S0200000_19.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        String str;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CloseRecommendActivity closeRecommendActivity = (CloseRecommendActivity) aLambdaS492S0200000_19.l1;
        if (!closeRecommendActivity.e) {
            closeRecommendActivity.e = true;
            boolean z = !((CommonItemView) aLambdaS492S0200000_19.l0).LJIIIZ();
            if (z) {
                str = "decrease_off";
            } else {
                str = "decrease";
            }
            ((CloseRecommendActivity) aLambdaS492S0200000_19.l1).X3(str);
            CloseRecommendActivity closeRecommendActivity2 = (CloseRecommendActivity) aLambdaS492S0200000_19.l1;
            boolean z2 = !z;
            if (closeRecommendActivity2.c != null) {
                PrivacySettingViewModel.nl1(z2 ? 1 : 0);
            }
            C19424210sH.LIZIZ.LIZJ(Boolean.valueOf(z2), 3, z2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS89S0110000_19(closeRecommendActivity2, z, 4), 206), new AConsumerS106S0100000_19((Function1) new ALambdaS89S0110000_19(closeRecommendActivity2, z, 5), 206));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        String string;
        C820340Vzx c820340Vzx = (C820340Vzx) obj;
        if (c820340Vzx == null) {
            string = null;
        } else if (c820340Vzx.LIZLLL()) {
            string = ((FragmentActivity) aLambdaS492S0200000_19.l0).getString(R.string.__res_0x7f117e4c);
        } else if (c820340Vzx.LJ()) {
            string = ((FragmentActivity) aLambdaS492S0200000_19.l0).getString(R.string.__res_0x7f117e4a, Integer.valueOf(c820340Vzx.LIZJ()));
        } else {
            string = ((FragmentActivity) aLambdaS492S0200000_19.l0).getString(R.string.__res_0x7f117df2);
        }
        CommonItemView commonItemView = ((C820330Vzw) aLambdaS492S0200000_19.l1).c;
        if (commonItemView != null) {
            commonItemView.setRightText(string);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        InterfaceC821540W4n spService;
        if (((Boolean) obj).booleanValue() && ((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element != 0) {
            DmtToast.makeNeutralToast(((C820540W0r) aLambdaS492S0200000_19.l1).a, R.string.__res_0x7f117efe).show();
            IIMService iIMService = IMProxy.get();
            if (iIMService != null && (spService = iIMService.getSpService()) != null) {
                spService.LIZ(GsonUtil.toJson(((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element));
            }
            PrivacySettingViewModel privacySettingViewModel = ((C820540W0r) aLambdaS492S0200000_19.l1).b;
            T t2 = ((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element;
            Intrinsics.checkNotNull(t2);
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.il1((ChatBlockSetting) t2);
        } else {
            DmtToast.makeNeutralToast(((C820540W0r) aLambdaS492S0200000_19.l1).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Map res = (Map) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        C947280aeJ c947280aeJ = (C947280aeJ) ((WeakReference) aLambdaS492S0200000_19.l1).get();
        if (c947280aeJ != null) {
            Object obj2 = res.get("code");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            if (((Integer) obj2).intValue() == 1) {
                Object obj3 = res.get("data");
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                Object obj4 = TypeIntrinsics.asMutableMap(obj3).get("status");
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                if (Intrinsics.areEqual(obj4, "loggedIn")) {
                    Function1<? super TapEvent, Unit> function1 = c947280aeJ.LJII;
                    Intrinsics.checkNotNull(function1);
                    function1.invoke((TapEvent) aLambdaS492S0200000_19.l0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        long jIntValue;
        Integer numLIZLLL;
        final C808680Vh9 c808680Vh9 = (C808680Vh9) obj;
        if (c808680Vh9 != null && c808680Vh9.LIZ) {
            C808510Vgs.LIZ.getClass();
            C808510Vgs.LIZIZ = true;
            Activity activity = (Activity) aLambdaS492S0200000_19.l0;
            final DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(activity, activity.getString(R.string.__res_0x7f11854f));
            C0X1W.LIZJ(dmtLoadingDialog);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "VcdApiImpl$tryShowVcdDialog$callbackWrapper$1_invoke");
            final Function1 function1 = (Function1) aLambdaS492S0200000_19.l1;
            Runnable runnable = new Runnable() { // from class: X.0Vgp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0X1W.LIZ(dmtLoadingDialog);
                    Function1<C808680Vh9, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(c808680Vh9);
                    }
                }
            };
            C808100VgD c808100VgDLIZ = C351601Hz.LIZ();
            if (c808100VgDLIZ != null && (numLIZLLL = c808100VgDLIZ.LIZLLL()) != null) {
                jIntValue = numLIZLLL.intValue();
            } else {
                jIntValue = PageSessionHandleDelay.DEFAULT;
            }
            transmitHandler.postDelayed(runnable, jIntValue);
        } else {
            Function1 function12 = (Function1) aLambdaS492S0200000_19.l1;
            if (function12 != null) {
                function12.invoke(c808680Vh9);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        int errorCode;
        Throwable th = (Throwable) obj;
        if (th instanceof ApiServerException) {
            errorCode = ((ApiException) th).getErrorCode();
        } else {
            errorCode = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("刷脸失败-throwable-");
        sb.append(th.getMessage());
        CrashlyticsWrapper.log(4, "AwemeTwiceVerifyManager", StringBuilderCache.release(sb));
        DmtToast.makeNeutralToast((Activity) aLambdaS492S0200000_19.l1, R.string.__res_0x7f116154).show();
        InterfaceC801120VNz interfaceC801120VNz = (InterfaceC801120VNz) aLambdaS492S0200000_19.l0;
        if (interfaceC801120VNz != null) {
            interfaceC801120VNz.onFailed(errorCode, ((Activity) aLambdaS492S0200000_19.l1).getString(R.string.__res_0x7f116154));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof NetworkException) {
            BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS492S0200000_19.l0;
            int errorCode = ((NetworkException) it).getErrorCode();
            String message = it.getMessage();
            if (message == null) {
                message = "";
            }
            NetworkException networkException = (NetworkException) it;
            C0V6R.LIZLLL(baseAccountFlowFragment, errorCode, message, Scene.BIND_PHONE, ((BaseAccountFlowFragment) aLambdaS492S0200000_19.l0).EV(), networkException.getExtra(), networkException.getBaseApiResponse());
        } else {
            Function1 function1 = (Function1) aLambdaS492S0200000_19.l1;
            if (function1 != null) {
                function1.invoke(((BaseAccountFlowFragment) aLambdaS492S0200000_19.l0).getString(R.string.__res_0x7f110850));
            }
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof NetworkException) {
            BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS492S0200000_19.l0;
            int errorCode = ((NetworkException) it).getErrorCode();
            String message = it.getMessage();
            if (message == null) {
                message = "";
            }
            NetworkException networkException = (NetworkException) it;
            C0V6R.LIZLLL(baseAccountFlowFragment, errorCode, message, Scene.BIND_PHONE, ((BaseAccountFlowFragment) aLambdaS492S0200000_19.l0).EV(), networkException.getExtra(), networkException.getBaseApiResponse());
        } else {
            Function1 function1 = (Function1) aLambdaS492S0200000_19.l1;
            if (function1 != null) {
                function1.invoke(((BaseAccountFlowFragment) aLambdaS492S0200000_19.l0).getString(R.string.__res_0x7f110850));
            }
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        C0UP5 c0up5 = (C0UP5) obj;
        if (c0up5.LIZLLL()) {
            ServiceConfigurationProvider serviceConfigurationProvider = (ServiceConfigurationProvider) aLambdaS492S0200000_19.l1;
            C0UPA c0upaLIZ = c0up5.LIZ().LIZ();
            C0UP7 c0up7 = (C0UP7) aLambdaS492S0200000_19.l0;
            serviceConfigurationProvider.getClass();
            try {
                Map<String, Boolean> mapLJ = ServiceConfigurationProvider.LJ(c0upaLIZ);
                ServiceConfigurationProvider.LIZLLL(c0upaLIZ, new C0UPE(mapLJ, ServiceConfigurationProvider.ConfigSource.REMOTE));
                c0up7.LIZ(mapLJ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.scheduling.ServiceConfigurationProvider", "handleRemoteConfigurationSuccess", "java/lang/Exception", ProfileManager.VERSION);
                ServiceConfigurationProvider.LIZIZ(e, c0up7);
            }
        } else {
            ServiceConfigurationProvider serviceConfigurationProvider2 = (ServiceConfigurationProvider) aLambdaS492S0200000_19.l1;
            Exception exc = new Exception(c0up5.LIZIZ());
            C0UP7 c0up72 = (C0UP7) aLambdaS492S0200000_19.l0;
            serviceConfigurationProvider2.getClass();
            ServiceConfigurationProvider.LIZIZ(exc, c0up72);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        CommonRequestResponse commonRequestResponse = (CommonRequestResponse) obj;
        if (commonRequestResponse != null && commonRequestResponse.LIZ != null) {
            Bundle arguments = ((BaseAccountFlowFragment) aLambdaS492S0200000_19.l0).getArguments();
            if (arguments != null) {
                arguments.putBoolean("is_from_email_login", true);
            }
            BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS492S0200000_19.l0;
            C793390Uxa c793390Uxa = (C793390Uxa) aLambdaS492S0200000_19.l1;
            Scene scene = c793390Uxa.LIZLLL;
            Step step = c793390Uxa.LIZJ;
            C810030VjK userInfo = commonRequestResponse.LIZ;
            Intrinsics.checkNotNullExpressionValue(userInfo, "userInfo");
            C0V6R.LJFF(baseAccountFlowFragment, scene, step, userInfo);
        } else {
            BaseAccountFlowFragment baseAccountFlowFragment2 = (BaseAccountFlowFragment) aLambdaS492S0200000_19.l0;
            C793390Uxa c793390Uxa2 = (C793390Uxa) aLambdaS492S0200000_19.l1;
            C0V6R.LIZLLL(baseAccountFlowFragment2, -10000, "the info is null", c793390Uxa2.LIZLLL, c793390Uxa2.LIZJ, commonRequestResponse.data, commonRequestResponse);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        JSONObject jSONObject;
        String strOptString;
        JSONObject jSONObject2;
        C795340V1t c795340V1t = (C795340V1t) obj;
        Bundle arguments = ((BaseAccountFlowFragment) aLambdaS492S0200000_19.l0).getArguments();
        String strOptString2 = null;
        if (arguments != null) {
            C810030VjK c810030VjK = c795340V1t.LIZ;
            if (c810030VjK != null && (jSONObject2 = c810030VjK.LJIILJJIL) != null) {
                strOptString = jSONObject2.optString("name");
            } else {
                strOptString = null;
            }
            arguments.putString("sub_account_default_name", strOptString);
        }
        Bundle arguments2 = ((BaseAccountFlowFragment) aLambdaS492S0200000_19.l0).getArguments();
        if (arguments2 != null) {
            C810030VjK c810030VjK2 = c795340V1t.LIZ;
            if (c810030VjK2 != null && (jSONObject = c810030VjK2.LJIILJJIL) != null) {
                strOptString2 = jSONObject.optString("avatar_url");
            }
            arguments2.putString("sub_account_default_avatar_url", strOptString2);
        }
        AccountLog.LIZJ("NetworkHelper", "register subaccount success");
        BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS492S0200000_19.l0;
        Scene scene = (Scene) aLambdaS492S0200000_19.l1;
        Step stepEV = baseAccountFlowFragment.EV();
        C810030VjK userInfo = c795340V1t.LIZ;
        Intrinsics.checkNotNullExpressionValue(userInfo, "userInfo");
        C0V6R.LJFF(baseAccountFlowFragment, scene, stepEV, userInfo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof ThirdLoginForceBindAndLoginTransformer.BindException) {
            Function1<String, Unit> function1 = ((C794850Uzw) aLambdaS492S0200000_19.l1).LJIIIZ;
            if (function1 != null) {
                function1.invoke(((ThirdLoginForceBindAndLoginTransformer.BindException) it).getErrorMsg());
            }
        } else if (it instanceof NetworkException) {
            BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS492S0200000_19.l0;
            if (!(baseAccountFlowFragment instanceof BaseAccountFlowFragment)) {
                baseAccountFlowFragment = null;
            }
            if (baseAccountFlowFragment == null) {
                return Boolean.TRUE;
            }
            try {
                int errorCode = ((NetworkException) it).getErrorCode();
                String message = it.getMessage();
                if (message == null) {
                    message = "";
                }
                C0V6R.LIZLLL(baseAccountFlowFragment, errorCode, message, ((NetworkException) it).getScene(), ((NetworkException) it).getStep(), ((NetworkException) it).getExtra(), ((NetworkException) it).getBaseApiResponse());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.n.NetworkHelper$thirdLoginForceBindAndLogin$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            }
        } else {
            Function1<Throwable, Unit> function12 = ((C794850Uzw) aLambdaS492S0200000_19.l1).LJIIIIZZ;
            if (function12 != null) {
                function12.invoke(it);
            }
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof NetworkException) {
            BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS492S0200000_19.l0;
            int errorCode = ((NetworkException) it).getErrorCode();
            String message = it.getMessage();
            if (message == null) {
                message = "";
            }
            NetworkException networkException = (NetworkException) it;
            C0V6R.LIZLLL(baseAccountFlowFragment, errorCode, message, Scene.LOGIN, ((BaseAccountFlowFragment) aLambdaS492S0200000_19.l0).EV(), networkException.getExtra(), networkException.getBaseApiResponse());
            Function0<Unit> function0 = ((C794840Uzv) aLambdaS492S0200000_19.l1).LJII;
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(CountryCode.LIZ((CountryCode) it.next()));
        }
        ((ChooseCountryDialog) aLambdaS492S0200000_19.l1).countries.addAll(arrayList);
        List<CountryCode> list = ((ChooseCountryDialog) aLambdaS492S0200000_19.l1).countries;
        CountryCode countryCode = CountryCode.LJ;
        list.addAll(C799180VGn.LIZ());
        ((C1461305h2) aLambdaS492S0200000_19.l0).notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        AbstractC797110V8o intent = (AbstractC797110V8o) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(intent, C797160V8t.LIZ)) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((DialogSmsLoginInputPhoneFragmentV2) aLambdaS492S0200000_19.l1).getContext(), C244500qG.LIZ);
            smartRouteBuildRoute.withParam("enter_from", "login_panel");
            smartRouteBuildRoute.open();
        } else if (Intrinsics.areEqual(intent, C797140V8r.LIZ)) {
            ((DialogSmsLoginInputPhoneFragmentV2) aLambdaS492S0200000_19.l1).yW((AccountOtherLoginSectionView) aLambdaS492S0200000_19.l0);
        } else if (Intrinsics.areEqual(intent, C797130V8q.LIZ)) {
            C797040V8h.LIZ(((DialogSmsLoginInputPhoneFragmentV2) aLambdaS492S0200000_19.l1).getActivity(), (DialogSmsLoginInputPhoneFragmentV2) aLambdaS492S0200000_19.l1);
        } else if (Intrinsics.areEqual(intent, C797120V8p.LIZ)) {
            C0V5I.LJI((DialogSmsLoginInputPhoneFragmentV2) aLambdaS492S0200000_19.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        PhoneNumberUtil.PhoneNumber value;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        if (((Number) obj).intValue() == 0) {
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS492S0200000_19.l0;
            C0VB8 c0vb8 = ((AccountQrSmsLoginContainerFragment) aLambdaS492S0200000_19.l1).T1;
            if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null) {
                value = mediatorLiveData.getValue();
            } else {
                value = null;
            }
            C0V6G.LIZLLL(fragmentActivity, value, null);
            ((AccountQrSmsLoginContainerFragment) aLambdaS492S0200000_19.l1).eX();
            DmtTextView dmtTextViewLW = ((AccountQrSmsLoginContainerFragment) aLambdaS492S0200000_19.l1).LW();
            if (dmtTextViewLW != null) {
                dmtTextViewLW.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF04498D"));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$56(kotlin.jvm.internal.ALambdaS492S0200000_19 r4, java.lang.Object r5) {
        /*
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment r0 = (com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment) r0
            boolean r0 = r0.f8385t
            if (r0 != 0) goto L12
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L12:
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.account.business.network.NetworkException
            r2 = 0
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.account.business.network.NetworkException r5 = (com.ss.android.ugc.aweme.account.business.network.NetworkException) r5
            if (r5 == 0) goto L6f
            com.bytedance.sdk.account.api.call.BaseApiResponse r0 = r5.getBaseApiResponse()
            if (r0 == 0) goto L55
            X.0V2F r3 = r0.mErrorCodeTask
        L23:
            int r0 = r5.getErrorCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L59
            int r0 = r5.getErrorCode()
            boolean r0 = X.C343301Eu.LIZIZ(r0)
            if (r0 == 0) goto L5b
            if (r3 == 0) goto L53
            java.lang.String r1 = r3.LIZJ
        L3b:
            java.lang.String r0 = "check_phone_state"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5b
            java.lang.Object r2 = r4.l1
            com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment r2 = (com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment) r2
            java.lang.Object r1 = r4.l0
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            java.lang.String r0 = r3.LIZLLL
            r2.ZV(r0, r1)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L53:
            r1 = r2
            goto L3b
        L55:
            r3 = r2
            if (r5 == 0) goto L6f
            goto L23
        L59:
            if (r5 == 0) goto L6f
        L5b:
            int r1 = r5.getErrorCode()
            r0 = 4029(0xfbd, float:5.646E-42)
            if (r1 != r0) goto L6f
            java.lang.Object r1 = r4.l1
            com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment r1 = (com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment) r1
            java.lang.Object r0 = r4.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r1.ZV(r2, r0)
            goto L76
        L6f:
            java.lang.Object r0 = r4.l0
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r0.invoke()
        L76:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS492S0200000_19.invoke$56(kotlin.jvm.internal.ALambdaS492S0200000_19, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("刷脸失败-throwable-");
        sb.append(((Throwable) obj).getMessage());
        AccountLog.LIZJ("TwoStepAuthListFragment", StringBuilderCache.release(sb));
        DmtToast.makeNeutralToast((Context) aLambdaS492S0200000_19.l0, R.string.__res_0x7f116154).show();
        InterfaceC800920VNf interfaceC800920VNf = ((OnTwoStepFaceLiveAuthResult) aLambdaS492S0200000_19.l1).b;
        if (interfaceC800920VNf != null) {
            Context context = (Context) aLambdaS492S0200000_19.l0;
            if (context == null || (string = context.getString(R.string.__res_0x7f116154)) == null) {
                string = "";
            }
            interfaceC800920VNf.onError(-1, string);
        }
        C0X1W.LIZ(((OnTwoStepFaceLiveAuthResult) aLambdaS492S0200000_19.l1).d);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        MainTicketGuardManager mainTicketGuardManager = (MainTicketGuardManager) aLambdaS492S0200000_19.l1;
        Function3 function3 = (Function3) aLambdaS492S0200000_19.l0;
        mainTicketGuardManager.getClass();
        C809820Viz c809820Viz = C809820Viz.LJJIJIIJI;
        c809820Viz.getClass();
        C809830Vj0 c809830Vj0 = C809820Viz.LJIIJJI;
        KProperty[] kPropertyArr = C809820Viz.LIZLLL;
        if (((Boolean) c809830Vj0.LIZ.LIZ()).booleanValue()) {
            C812910Vny.LIZIZ("MainTicketGuardManager", "switch changed to true, start key attestation");
            TimeUnit timeUnit = TimeUnit.SECONDS;
            mainTicketGuardManager.LJJJJ(false, timeUnit.toMillis(((Number) C809820Viz.LJIIL.LIZ.LIZ()).longValue()), timeUnit.toMillis(((Number) C809820Viz.LJIILIIL.LIZ.LIZ()).longValue()), ((Number) C809820Viz.LJ().LIZ()).intValue(), function3);
            Function1<? super JSONObject, Unit> function1 = mainTicketGuardManager.LJIILIIL;
            if (function1 != null) {
                c809820Viz.LIZ.remove(function1);
            }
            mainTicketGuardManager.LJIILIIL = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.ss.android.ugc.aweme.account.business.ui.AccountCountDownComponent$init$4$1] */
    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        long j;
        long j2;
        TimerStatus timerStatus = (TimerStatus) obj;
        if (timerStatus != null) {
            int i = C774860UKz.LIZ[timerStatus.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((Function1) aLambdaS492S0200000_19.l0).invoke(C0V6L.LIZ);
                    ((AccountCountDownComponent) aLambdaS492S0200000_19.l1).c = null;
                }
            } else {
                AccountCountDownComponent accountCountDownComponent = (AccountCountDownComponent) aLambdaS492S0200000_19.l1;
                C0V6N c0v6n = (C0V6N) accountCountDownComponent.b.LIZ();
                if (c0v6n != null) {
                    j = c0v6n.LIZ;
                } else {
                    j = 60;
                }
                final long j3 = j * 1000;
                C0V6N c0v6n2 = (C0V6N) ((AccountCountDownComponent) aLambdaS492S0200000_19.l1).b.LIZ();
                if (c0v6n2 != null) {
                    j2 = c0v6n2.LIZJ;
                } else {
                    j2 = 1;
                }
                final long j4 = j2 * 1000;
                final AccountCountDownComponent accountCountDownComponent2 = (AccountCountDownComponent) aLambdaS492S0200000_19.l1;
                accountCountDownComponent.c = new CountDownTimer(j3, j4) { // from class: com.ss.android.ugc.aweme.account.business.ui.AccountCountDownComponent$init$4$1
                    public AsyncContext _async_context;

                    @Override // android.os.CountDownTimer
                    public final void onFinish() {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            accountCountDownComponent2.b.LIZLLL(AFLambdaS377S0000000_19.get$arr$(231));
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    @Override // android.os.CountDownTimer
                    public final void onTick(long j5) {
                        accountCountDownComponent2.b.LIZLLL(new ALambdaS24S0000100_19(j5, 4));
                    }
                };
                AccountCountDownComponent$init$4$1 accountCountDownComponent$init$4$1 = ((AccountCountDownComponent) aLambdaS492S0200000_19.l1).c;
                if (accountCountDownComponent$init$4$1 != null) {
                    CallbackContextCarrier.captureAndSet(accountCountDownComponent$init$4$1);
                    accountCountDownComponent$init$4$1.start();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        C0VGM c0vgm;
        String str;
        C0VGN c0vgn;
        Boolean bool = (Boolean) obj;
        for (Pair pair : (Pair[]) aLambdaS492S0200000_19.l0) {
            C0VGN c0vgn2 = (C0VGN) pair.getSecond();
            c0vgn2.LIZIZ.cancel();
            ViewExtensionsKt.makeGone(c0vgn2.LIZ);
        }
        if (bool.booleanValue() && (c0vgm = (C0VGM) ((AccountPhoneSmsViewV2) aLambdaS492S0200000_19.l1).e.LIZ()) != null && (str = c0vgm.LIZ) != null) {
            Pair pair2 = (Pair) ArraysKt___ArraysKt.getOrNull((Pair[]) aLambdaS492S0200000_19.l0, str.length());
            if (pair2 != null && (c0vgn = (C0VGN) pair2.getSecond()) != null) {
                ViewExtensionsKt.LJIIIIZZ(c0vgn.LIZ);
                c0vgn.LIZIZ.start();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        boolean z;
        Boolean boolValueOf;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("account_login_fetch_did_loadingDialog=");
            if (((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element == 0) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append("_showing=");
            Dialog dialog = (Dialog) ((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element;
            if (dialog != null) {
                boolValueOf = Boolean.valueOf(dialog.isShowing());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        }
        C0X1W.LIZ((Dialog) ((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element);
        ((TaskCompletionSource) aLambdaS492S0200000_19.l1).trySetResult(Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object obj2 = it.get(2);
        if ((obj2 instanceof C0VE7) && ((C0VE7) obj2).LIZ != null) {
            Object objLIZIZ = AccountPreloadManager.LIZIZ();
            Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.account.shared.AccountShareInfoWrapper");
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(objLIZIZ);
            Function1 function1 = (Function1) aLambdaS492S0200000_19.l1;
            if (function1 != null) {
                function1.invoke(listListOf);
            }
            C0QZ2.LIZ((CancellableContinuation) aLambdaS492S0200000_19.l0, listListOf);
        } else {
            Function1 function12 = (Function1) aLambdaS492S0200000_19.l1;
            if (function12 != null) {
                function12.invoke(CollectionsKt__CollectionsKt.emptyList());
            }
            C0QZ2.LIZ((CancellableContinuation) aLambdaS492S0200000_19.l0, CollectionsKt__CollectionsKt.emptyList());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(CountryCode.LIZ((CountryCode) it.next()));
        }
        ((TeenChooseCountryDialog) aLambdaS492S0200000_19.l1).countries.addAll(arrayList);
        List<CountryCode> list = ((TeenChooseCountryDialog) aLambdaS492S0200000_19.l1).countries;
        CountryCode countryCode = CountryCode.LJ;
        list.addAll(C799180VGn.LIZ());
        ((C1458705gc) aLambdaS492S0200000_19.l0).notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Boolean second;
        boolean z;
        Pair pair = (Pair) obj;
        Pair<String, Boolean> value = ((DetailPagePanelViewModel) aLambdaS492S0200000_19.l0).a.getValue();
        if (value != null) {
            second = value.getSecond();
        } else {
            second = null;
        }
        boolean zBooleanValue = true;
        if (!((Boolean) pair.getFirst()).booleanValue() && !Intrinsics.areEqual(second, Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = (Boolean) ((LinkedHashMap) ((DPPJXBrandExposePresenter) aLambdaS492S0200000_19.l1).s).get("STATE_TITLE");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        if (z != zBooleanValue) {
            ((DPPJXBrandExposePresenter) aLambdaS492S0200000_19.l1).s.put("STATE_TITLE", Boolean.valueOf(z));
            ((DPPJXBrandExposePresenter) aLambdaS492S0200000_19.l1).LJJJLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        C814890VrA it = (C814890VrA) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FeedDescFrameLayout feedDescFrameLayout = ((C19SL) aLambdaS492S0200000_19.l0).LJFF;
        if (feedDescFrameLayout != null) {
            MensaContext mensaContext = null;
            if (it.LIZIZ.isSmall()) {
                ViewGroup.LayoutParams layoutParams = ((MensaAsyncPresenter) aLambdaS492S0200000_19.l1).getView().getLayoutParams();
                layoutParams.width = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(feedDescFrameLayout, layoutParams);
                VideoItemParams videoItemParamsLJJIZ = ((MensaAsyncPresenter) aLambdaS492S0200000_19.l1).LJJIZ();
                MensaContext mensaContext2 = ((MensaAsyncPresenter) aLambdaS492S0200000_19.l1).v;
                if (mensaContext2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                } else {
                    mensaContext = mensaContext2;
                }
                C819030Vxq.LIZ(feedDescFrameLayout, videoItemParamsLJJIZ, mensaContext, new ALambdaS850S0100000_19((MensaAsyncPresenter) aLambdaS492S0200000_19.l1, 433));
            } else {
                MensaContext mensaContext3 = ((MensaAsyncPresenter) aLambdaS492S0200000_19.l1).v;
                if (mensaContext3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                } else {
                    mensaContext = mensaContext3;
                }
                mensaContext.runOnUi(new ALambdaS544S0200000_19((C19SL) aLambdaS492S0200000_19.l0, (MensaAsyncPresenter) aLambdaS492S0200000_19.l1, 57));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        int iIntValue;
        Object objCreateFailure;
        C814890VrA it = (C814890VrA) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup viewGroup = (ViewGroup) aLambdaS492S0200000_19.l0;
        if (it.LIZIZ.isSmall()) {
            try {
                objCreateFailure = Integer.valueOf(((FeedSyncTitlePresenter) aLambdaS492S0200000_19.l1).getView().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070314));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.pre.FeedSyncTitlePresenter$onLifecycleEvent$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Integer numValueOf = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = numValueOf;
            }
            iIntValue = ((Number) objCreateFailure).intValue();
        } else {
            iIntValue = 0;
        }
        LayoutParamsExtKt.setLayoutMarginRight(viewGroup, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        int iIntValue;
        Object objCreateFailure;
        C814890VrA it = (C814890VrA) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup viewGroup = (ViewGroup) aLambdaS492S0200000_19.l0;
        if (it.LIZIZ.isSmall()) {
            try {
                objCreateFailure = Integer.valueOf(((View) aLambdaS492S0200000_19.l1).getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070314));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.uim.FeedTitleModule$onViewCreated$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Integer numValueOf = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = numValueOf;
            }
            iIntValue = ((Number) objCreateFailure).intValue();
        } else {
            iIntValue = 0;
        }
        LayoutParamsExtKt.setLayoutMarginRight(viewGroup, iIntValue);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("the live is finish, and remove from pool, aid=");
        r1.append(r3.getAid());
        r1.append(", aweme=");
        r1.append(r3);
        X.C1EWD.LIZJ(6, "LiveCacheManager", com.bytedance.memoryx.StringBuilderCache.release(r1));
        r0 = com.ss.android.ugc.aweme.live.cache.LiveCacheManager.pool;
        kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r0).remove(r3.getAid());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$90(kotlin.jvm.internal.ALambdaS492S0200000_19 r6, java.lang.Object r7) {
        /*
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L6d
            java.lang.Object r0 = r6.l0
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.Iterator r5 = r0.iterator()
        Lc:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L6d
            java.lang.Object r3 = r5.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = (com.ss.android.ugc.aweme.feed.model.Aweme) r3
            java.util.Iterator r4 = r7.iterator()
        L1c:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L3d
            java.lang.Object r2 = r4.next()
            r0 = r2
            com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus r0 = (com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus) r0
            long r0 = r0.LIZJ()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r3.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1c
            if (r2 != 0) goto Lc
        L3d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "the live is finish, and remove from pool, aid="
            r1.append(r0)
            java.lang.String r0 = r3.getAid()
            r1.append(r0)
            java.lang.String r0 = ", aweme="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 6
            java.lang.String r0 = "LiveCacheManager"
            X.C1EWD.LIZJ(r1, r0, r2)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme> r0 = com.ss.android.ugc.aweme.live.cache.LiveCacheManager.pool
            java.lang.String r1 = r3.getAid()
            java.util.Map r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r0)
            r0.remove(r1)
            goto Lc
        L6d:
            java.lang.Object r0 = r6.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS492S0200000_19.invoke$90(kotlin.jvm.internal.ALambdaS492S0200000_19, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (Intrinsics.areEqual(param, ProfileManager.VERSION)) {
            ((Function1) aLambdaS492S0200000_19.l0).invoke(AFLambdaS377S0000000_19.get$arr$(425));
            ((Function1) aLambdaS492S0200000_19.l1).invoke(AFLambdaS377S0000000_19.get$arr$(426));
        } else {
            ((Function1) aLambdaS492S0200000_19.l0).invoke(AFLambdaS377S0000000_19.get$arr$(427));
            ((Function1) aLambdaS492S0200000_19.l1).invoke(AFLambdaS377S0000000_19.get$arr$(428));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PandaIdentityInfo pandaIdentityInfo = (PandaIdentityInfo) aLambdaS492S0200000_19.l1;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS492S0200000_19.l0;
        User user = pandaIdentityInfo.f;
        if (fragmentActivity != null && user != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
            eventMapBuilderNewBuilder.appendParam("is_follow", ProfileManager.VERSION);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_homepage_private_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.identify.PandaIdentityInfo", "com.ss.android.ugc.aweme.profile.panda.identify.PandaIdentityInfo", "onClickPrivateText", "(Landroidx/fragment/app/FragmentActivity;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
            if (Intrinsics.areEqual(C3275018s.LIZIZ.isPrivacySettingNewStyle(), Boolean.TRUE)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AnonymousClass1164.LIZIZ.LJIIJJI().LIZLLL(fragmentActivity, true, null, null, null, null, new ALambdaS903S0100000_19(user, 564)));
            } else {
                DuxToast.showSuccessToast(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f116c88));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) throws Exception {
        Integer numValueOf;
        List<C806850VeC> listLIZJ;
        ObservableEmitter safeOperator = (ObservableEmitter) obj;
        Intrinsics.checkNotNullParameter(safeOperator, "$this$safeOperator");
        C806830VeA c806830VeA = (C806830VeA) aLambdaS492S0200000_19.l1;
        C20980083r c20980083r = (C20980083r) aLambdaS492S0200000_19.l0;
        c806830VeA.getClass();
        if (c20980083r != null && (listLIZJ = c20980083r.LIZJ()) != null && !listLIZJ.isEmpty()) {
            List<C806850VeC> listLIZJ2 = c20980083r.LIZJ();
            if (listLIZJ2 != null) {
                Iterator<T> it = listLIZJ2.iterator();
                while (it.hasNext()) {
                    ((C806850VeC) it.next()).LJIJ();
                }
            }
            List<C806850VeC> listLIZJ3 = c20980083r.LIZJ();
            Intrinsics.checkNotNull(listLIZJ3);
            safeOperator.onNext(listLIZJ3);
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleHttpResponse error: ");
        String strLIZIZ = null;
        if (c20980083r != null) {
            numValueOf = Integer.valueOf(c20980083r.LIZ());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(':');
        if (c20980083r != null) {
            strLIZIZ = c20980083r.LIZIZ();
        }
        sb.append(strLIZIZ);
        throw new Exception(StringBuilderCache.release(sb));
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ((Function1) aLambdaS492S0200000_19.l1).invoke(Integer.valueOf(iIntValue));
        if (iIntValue == 1) {
            C0W2K c0w2k = new C0W2K((Activity) aLambdaS492S0200000_19.l0);
            String string = ((Activity) aLambdaS492S0200000_19.l0).getString(R.string.__res_0x7f117ee7);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c0w2k.LIZIZ(string);
            PrivacySettingExplainTextSettings.LIZ.getClass();
            String secretSecondStepSettingText = PrivacySettingExplainTextSettings.LIZ().getSecretSecondStepSettingText();
            if (secretSecondStepSettingText != null) {
                c0w2k.LIZJ = secretSecondStepSettingText;
            }
            c0w2k.LJI = R.drawable.__res_0x7f085854;
            String string2 = ((Activity) aLambdaS492S0200000_19.l0).getString(R.string.__res_0x7f117bba);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c0w2k.LIZLLL = string2;
            final Function1 function1 = (Function1) aLambdaS492S0200000_19.l1;
            c0w2k.LJFF = new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.service.PrivacySettingServiceImpl$showPrivateAccountSettingConfirmDialog$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    if (num.intValue() == 1) {
                        function1.invoke(3);
                    } else {
                        function1.invoke(4);
                    }
                    return Unit.INSTANCE;
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c0w2k.LIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        String str;
        String str2;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CloseRecommendActivity closeRecommendActivity = (CloseRecommendActivity) aLambdaS492S0200000_19.l1;
        if (!closeRecommendActivity.d) {
            closeRecommendActivity.d = true;
            final boolean z = !((CommonItemView) aLambdaS492S0200000_19.l0).LJIIIZ();
            CloseRecommendActivity closeRecommendActivity2 = (CloseRecommendActivity) aLambdaS492S0200000_19.l1;
            boolean z2 = !z ? 1 : 0;
            closeRecommendActivity2.getClass();
            if (z2 != 0) {
                str = "on";
            } else {
                str = "off";
            }
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            PrivacySettingViewModel privacySettingViewModel = closeRecommendActivity2.c;
            if (privacySettingViewModel == null || (str2 = privacySettingViewModel.d) == null) {
                str2 = "";
            }
            eventMapBuilder.appendParam("enter_from", str2);
            eventMapBuilder.appendParam("from_status", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_shield_button", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.setting.privacy.closerecommend.CloseRecommendActivity", "com.ss.android.ugc.aweme.setting.privacy.closerecommend.CloseRecommendActivity", "mobCloseRecommendToOther", "(Z)V", "0");
            final CloseRecommendActivity closeRecommendActivity3 = (CloseRecommendActivity) aLambdaS492S0200000_19.l1;
            closeRecommendActivity3.getClass();
            C2244551CmQ<C0G80<BaseResponse>, C0W6N> c2244551CmQProvideShieldPresenter = C2397761Imx.LIZIZ.provideShieldPresenter();
            c2244551CmQProvideShieldPresenter.LJJ(new C0W6N() { // from class: X.0W0x
                @Override // X.C0W6N
                public final void fj1() {
                    CloseRecommendActivity closeRecommendActivity4 = closeRecommendActivity3;
                    closeRecommendActivity4.getClass();
                    DuxToast.showText(closeRecommendActivity4, R.string.__res_0x7f117d7e);
                    CloseRecommendActivity closeRecommendActivity5 = closeRecommendActivity3;
                    int i = !z ? 1 : 0;
                    if (closeRecommendActivity5.c != null) {
                        PrivacySettingViewModel.ml1(i);
                    }
                    closeRecommendActivity3.d = false;
                }

                @Override // X.C0W6N
                public final void kB0() {
                    CloseRecommendActivity closeRecommendActivity4 = closeRecommendActivity3;
                    boolean z3 = z;
                    closeRecommendActivity4.getClass();
                    User curUser = AccountProxyService.userService().getCurUser();
                    Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
                    curUser.setHideSearch(!z3);
                    AccountProxyService.userService().updateCurUser(curUser, "close_recommend_hide_search");
                    closeRecommendActivity3.d = false;
                }
            });
            if (closeRecommendActivity3.c != null) {
                PrivacySettingViewModel.ml1(z ? 1 : 0);
            }
            if (z) {
                c2244551CmQProvideShieldPresenter.sendRequest(0);
            } else {
                c2244551CmQProvideShieldPresenter.sendRequest(1);
                EventBusWrapper.post(new C820460W0j(PrivacyChangeType.Recommend));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Integer numValueOf;
        Object obj2;
        InterfaceC821540W4n spService;
        if (((Boolean) obj).booleanValue() && ((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element != 0) {
            IIMService iIMService = IMProxy.get();
            if (iIMService != null && (spService = iIMService.getSpService()) != null) {
                spService.LIZ(GsonUtil.toJson(((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element));
            }
            PrivacySettingViewModel privacySettingViewModel = ((C820550W0s) aLambdaS492S0200000_19.l1).b;
            T t2 = ((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element;
            Intrinsics.checkNotNull(t2);
            privacySettingViewModel.getClass();
            PrivacySettingViewModel.il1((ChatBlockSetting) t2);
            C820550W0s c820550W0s = (C820550W0s) aLambdaS492S0200000_19.l1;
            ChatBlockSetting chatBlockSetting = (ChatBlockSetting) ((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element;
            if (chatBlockSetting != null) {
                numValueOf = Integer.valueOf(chatBlockSetting.LIZIZ());
            } else {
                numValueOf = null;
            }
            c820550W0s.getClass();
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("enter_from", "privacy_setting");
            pairArr[1] = TuplesKt.to("previous_page", c820550W0s.d.getValue());
            String str = "off";
            if (numValueOf != null && numValueOf.intValue() == 1) {
                obj2 = "off";
            } else {
                obj2 = "on";
            }
            pairArr[2] = TuplesKt.to("from_status", obj2);
            if (numValueOf != null && numValueOf.intValue() == 1) {
                str = "on";
            }
            pairArr[3] = TuplesKt.to("to_status", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("add_message_block", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.setting.ui.action.PrivacyChatBlockItemAction", "com.ss.android.ugc.aweme.setting.ui.action.PrivacyChatBlockItemAction", "mobCustomBlockDiff", "(Ljava/lang/Integer;)V", "0");
        } else {
            DmtToast.makeNeutralToast(((C820550W0s) aLambdaS492S0200000_19.l1).a, R.string.__res_0x7f117d7e).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        boolean z;
        String strLIZJ;
        Integer numLIZIZ;
        Integer numLIZIZ2;
        String strLIZJ2;
        VerifyFaceLiveResponse verifyFaceLiveResponse = (VerifyFaceLiveResponse) obj;
        if (TextUtils.equals(verifyFaceLiveResponse.message, "success")) {
            CrashlyticsWrapper.log(4, "AwemeTwiceVerifyManager", "刷脸验证成功");
            InterfaceC801120VNz interfaceC801120VNz = (InterfaceC801120VNz) aLambdaS492S0200000_19.l0;
            if (interfaceC801120VNz != null) {
                interfaceC801120VNz.LIZ();
            }
        } else {
            C800990VNm c800990VNmLJJLIIIJLJLI = verifyFaceLiveResponse.LJJLIIIJLJLI();
            String strLIZJ3 = null;
            if (c800990VNmLJJLIIIJLJLI != null && (strLIZJ2 = c800990VNmLJJLIIIJLJLI.LIZJ()) != null && strLIZJ2.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            int iIntValue = -1;
            if (z) {
                CrashlyticsWrapper.log(4, "AwemeTwiceVerifyManager", "刷脸失败-errorMsg 空");
                DmtToast.makeNeutralToast((Activity) aLambdaS492S0200000_19.l1, R.string.__res_0x7f116154).show();
                InterfaceC801120VNz interfaceC801120VNz2 = (InterfaceC801120VNz) aLambdaS492S0200000_19.l0;
                if (interfaceC801120VNz2 != null) {
                    C800990VNm c800990VNmLJJLIIIJLJLI2 = verifyFaceLiveResponse.LJJLIIIJLJLI();
                    if (c800990VNmLJJLIIIJLJLI2 != null && (numLIZIZ2 = c800990VNmLJJLIIIJLJLI2.LIZIZ()) != null) {
                        iIntValue = numLIZIZ2.intValue();
                    }
                    interfaceC801120VNz2.onFailed(iIntValue, ((Activity) aLambdaS492S0200000_19.l1).getString(R.string.__res_0x7f116154));
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("刷脸失败(");
                C800990VNm c800990VNmLJJLIIIJLJLI3 = verifyFaceLiveResponse.LJJLIIIJLJLI();
                if (c800990VNmLJJLIIIJLJLI3 != null) {
                    strLIZJ = c800990VNmLJJLIIIJLJLI3.LIZJ();
                } else {
                    strLIZJ = null;
                }
                sb.append(strLIZJ);
                sb.append(')');
                CrashlyticsWrapper.log(4, "AwemeTwiceVerifyManager", StringBuilderCache.release(sb));
                Activity activity = (Activity) aLambdaS492S0200000_19.l1;
                C800990VNm c800990VNmLJJLIIIJLJLI4 = verifyFaceLiveResponse.LJJLIIIJLJLI();
                if (c800990VNmLJJLIIIJLJLI4 != null) {
                    strLIZJ3 = c800990VNmLJJLIIIJLJLI4.LIZJ();
                }
                DmtToast.makeNeutralToast(activity, strLIZJ3).show();
                InterfaceC801120VNz interfaceC801120VNz3 = (InterfaceC801120VNz) aLambdaS492S0200000_19.l0;
                if (interfaceC801120VNz3 != null) {
                    C800990VNm c800990VNmLJJLIIIJLJLI5 = verifyFaceLiveResponse.LJJLIIIJLJLI();
                    if (c800990VNmLJJLIIIJLJLI5 != null && (numLIZIZ = c800990VNmLJJLIIIJLJLI5.LIZIZ()) != null) {
                        iIntValue = numLIZIZ.intValue();
                    }
                    interfaceC801120VNz3.onFailed(iIntValue, ((Activity) aLambdaS492S0200000_19.l1).getString(R.string.__res_0x7f116154));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        T t2;
        Integer numCW;
        String strOptString;
        C0V19 c0v19 = (C0V19) obj;
        if (c0v19 != null && (t2 = c0v19.LIZ) != 0 && t2.LIZLLL != null) {
            Integer numCW2 = ((C0V4D) aLambdaS492S0200000_19.l1).cW();
            if ((numCW2 != null && numCW2.intValue() == 1) || ((numCW = ((C0V4D) aLambdaS492S0200000_19.l1).cW()) != null && numCW.intValue() == 2)) {
                if (((C0V4D) aLambdaS492S0200000_19.l1).getActivity() != null) {
                    FragmentActivity activity = ((C0V4D) aLambdaS492S0200000_19.l1).getActivity();
                    Intrinsics.checkNotNull(activity);
                    Intent intent = new Intent();
                    C0V4D c0v4d = (C0V4D) aLambdaS492S0200000_19.l1;
                    PhoneNumberUtil.PhoneNumber phoneNumber = (PhoneNumberUtil.PhoneNumber) aLambdaS492S0200000_19.l0;
                    c0v4d.getClass();
                    intent.putExtra("login_continue_phone_number", BaseModifyMobileFragment.YV(phoneNumber));
                    JSONObject jSONObjectOptJSONObject = c0v19.LIZ.LIZLLL.optJSONObject("data");
                    if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("sms_code_key")) == null) {
                        strOptString = "";
                    }
                    intent.putExtra("login_continue_sms_code_key", strOptString);
                    activity.setResult(1000, intent);
                } else {
                    C796200V5b.LIZ().LIZIZ(0);
                }
            } else {
                C796200V5b.LIZ().LIZIZ(2);
            }
            C0V4D c0v4d2 = (C0V4D) aLambdaS492S0200000_19.l1;
            JSONObject jsonResult = c0v19.LIZ.LIZLLL;
            Intrinsics.checkNotNullExpressionValue(jsonResult, "jsonResult");
            C0V6R.LJII(c0v4d2, jsonResult);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        PhoneNumberUtil.PhoneNumber value;
        Step step;
        Bundle arguments;
        String str;
        C795420V2b c795420V2b = (C795420V2b) obj;
        if (c795420V2b != null && c795420V2b.LIZIZ && (str = c795420V2b.LIZ) != null && str.length() != 0) {
            Bundle arguments2 = ((ModifyMobileInputPhoneFragment) aLambdaS492S0200000_19.l1).getArguments();
            if (arguments2 == null) {
                arguments2 = new Bundle();
            }
            ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment = (ModifyMobileInputPhoneFragment) aLambdaS492S0200000_19.l1;
            arguments2.putString("ticket", c795420V2b.LIZ);
            arguments2.putString("bind_channel", "change_middle");
            modifyMobileInputPhoneFragment.notifyResult(arguments2, 2);
            ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment2 = (ModifyMobileInputPhoneFragment) aLambdaS492S0200000_19.l1;
            HashMap map = new HashMap();
            map.put("status", "success");
            map.put("original_trust_type", "middle");
            modifyMobileInputPhoneFragment2.sW("next", map);
        } else {
            ((Ref.BooleanRef) aLambdaS492S0200000_19.l0).element = false;
            ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment3 = (ModifyMobileInputPhoneFragment) aLambdaS492S0200000_19.l1;
            MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData = modifyMobileInputPhoneFragment3.W;
            if (mediatorLiveData != null && (value = mediatorLiveData.getValue()) != null) {
                if (modifyMobileInputPhoneFragment3.getEnterMethod().length() == 0 && (arguments = modifyMobileInputPhoneFragment3.getArguments()) != null) {
                    arguments.putString("enter_method", "input_original_mobile");
                }
                if (modifyMobileInputPhoneFragment3.fW()) {
                    step = Step.VERIFY_OLD_SAFE_MOBILE_WHEN_CHANGE;
                } else {
                    step = Step.CHANGE_MOBILE_VERIFY;
                }
                NetworkHelper.LJJIIJZLJL(modifyMobileInputPhoneFragment3, BaseModifyMobileFragment.YV(value), modifyMobileInputPhoneFragment3.nW(), step, "", "", 0, false, null, null, modifyMobileInputPhoneFragment3.getEnterFrom(), true, null, null, null, null, 62400).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(modifyMobileInputPhoneFragment3, 116), 45)).doFinally(new AActionS583S0100000_19(modifyMobileInputPhoneFragment3, 15)).LJIILIIL(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(152), 45), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(153), 45), new Action() { // from class: X.0V3g
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        PhoneNumberUtil.PhoneNumber value;
        String str;
        C795420V2b c795420V2b = (C795420V2b) obj;
        if (c795420V2b != null && c795420V2b.LIZIZ && (str = c795420V2b.LIZ) != null && str.length() != 0) {
            Bundle arguments = ((ModifyMobileInputPhoneFragment) aLambdaS492S0200000_19.l1).getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment = (ModifyMobileInputPhoneFragment) aLambdaS492S0200000_19.l1;
            arguments.putString("ticket", c795420V2b.LIZ);
            arguments.putString("non_mainland_verify_ticket", c795420V2b.LIZ);
            arguments.putString("bind_channel", "change_middle");
            modifyMobileInputPhoneFragment.notifyResult(arguments, 2);
            ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment2 = (ModifyMobileInputPhoneFragment) aLambdaS492S0200000_19.l1;
            HashMap map = new HashMap();
            map.put("status", "success");
            map.put("original_trust_type", "middle");
            modifyMobileInputPhoneFragment2.sW("next", map);
        } else {
            ((Ref.BooleanRef) aLambdaS492S0200000_19.l0).element = false;
            ModifyMobileInputPhoneFragment modifyMobileInputPhoneFragment3 = (ModifyMobileInputPhoneFragment) aLambdaS492S0200000_19.l1;
            MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData = modifyMobileInputPhoneFragment3.W;
            if (mediatorLiveData != null) {
                value = mediatorLiveData.getValue();
            } else {
                value = null;
            }
            NetworkHelper.LJJIIJZLJL(modifyMobileInputPhoneFragment3, BaseModifyMobileFragment.YV(value), ((ModifyMobileInputPhoneFragment) aLambdaS492S0200000_19.l1).nW(), Step.CHANGE_MOBILE_VERIFY, "", "", 0, false, null, null, null, false, null, null, ((ModifyMobileInputPhoneFragment) aLambdaS492S0200000_19.l1).aW(), null, 49088).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19((ModifyMobileInputPhoneFragment) aLambdaS492S0200000_19.l1, 117), 45)).doFinally(new AActionS583S0100000_19((ModifyMobileInputPhoneFragment) aLambdaS492S0200000_19.l1, 6)).LJIILIIL(new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(154), 45), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(155), 45), new Action() { // from class: X.0V3f
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) throws JSONException {
        C0V5O c0v5oLIZ;
        MediatorLiveData<ThirdPartyAuthInfo> mediatorLiveData;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof NetworkException) {
            NetworkException networkException = (NetworkException) it;
            JSONObject extra = networkException.getExtra();
            if (extra == null) {
                extra = new JSONObject();
            }
            extra.put("web_to_third_party", ((C0V04) aLambdaS492S0200000_19.l1).LIZLLL);
            ThirdPartyAuthInfo thirdPartyAuthInfo = ((C0V04) aLambdaS492S0200000_19.l1).LIZ;
            BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS492S0200000_19.l0;
            if (Intrinsics.areEqual(thirdPartyAuthInfo.k, "8502") && (c0v5oLIZ = C0V6W.LIZ(baseAccountFlowFragment.getActivity())) != null && (mediatorLiveData = c0v5oLIZ.b) != null) {
                C467970IGq c467970IGq = new C467970IGq();
                c467970IGq.LJII = extra.optString("profile_key");
                c467970IGq.LIZIZ = thirdPartyAuthInfo.c;
                c467970IGq.LIZJ = thirdPartyAuthInfo.d;
                c467970IGq.LJ = thirdPartyAuthInfo.f;
                c467970IGq.LJFF = thirdPartyAuthInfo.i;
                c467970IGq.LJI = thirdPartyAuthInfo.k;
                c467970IGq.LIZLLL = null;
                c467970IGq.LIZ = null;
                ThirdPartyAuthInfo thirdPartyAuthInfoLIZ = c467970IGq.LIZ();
                thirdPartyAuthInfoLIZ.h = thirdPartyAuthInfo.h;
                thirdPartyAuthInfoLIZ.g = thirdPartyAuthInfo.g;
                mediatorLiveData.setValue(thirdPartyAuthInfoLIZ);
            }
            BaseAccountFlowFragment baseAccountFlowFragment2 = (BaseAccountFlowFragment) aLambdaS492S0200000_19.l0;
            int errorCode = networkException.getErrorCode();
            String message = it.getMessage();
            if (message == null) {
                message = "";
            }
            NetworkException networkException2 = (NetworkException) it;
            C795280V1n.LIZ(baseAccountFlowFragment2, new C795270V1m(errorCode, message, networkException2.getScene(), networkException2.getStep(), extra, networkException2.getBaseApiResponse()));
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$41(kotlin.jvm.internal.ALambdaS492S0200000_19 r4, java.lang.Object r5) {
        /*
            X.0V8o r5 = (X.AbstractC797110V8o) r5
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r5 instanceof X.C797160V8t
            if (r0 == 0) goto L26
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView r0 = (com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView) r0
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = X.C244500qG.LIZ
            com.bytedance.router.SmartRoute r2 = com.bytedance.router.SmartRouter.buildRoute(r1, r0)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "login_panel"
            r2.withParam(r1, r0)
            r2.open()
        L23:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L26:
            boolean r0 = r5 instanceof X.C797140V8r
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment r0 = (com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment) r0
            boolean r0 = r0.isKeyBoardOpen()
            if (r0 != 0) goto L5e
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment r0 = (com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment) r0
            com.ss.android.ugc.aweme.account.business.ui.AccountOverseasInputComponent r0 = r0.H0
            if (r0 == 0) goto L5c
            X.1EHZ r0 = r0.getUiStateDiffer()
            if (r0 == 0) goto L5c
            X.0V3H r0 = r0.LIZ()
            X.0VGK r0 = (X.C0VGK) r0
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.account.business.ui.OverseasKeyboardAction r1 = r0.LJFF
        L4c:
            com.ss.android.ugc.aweme.account.business.ui.OverseasKeyboardAction r0 = com.ss.android.ugc.aweme.account.business.ui.OverseasKeyboardAction.SHOW
            if (r1 == r0) goto L5e
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment r0 = (com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment) r0
            com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog r0 = r0.f8412X
            if (r0 == 0) goto L23
            r0.LJFF()
            goto L23
        L5c:
            r1 = 0
            goto L4c
        L5e:
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment r0 = (com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment) r0
            com.ss.android.ugc.aweme.account.business.ui.AccountOverseasInputComponent r0 = r0.H0
            if (r0 == 0) goto L77
            X.1EHZ r1 = r0.getUiStateDiffer()
            if (r1 == 0) goto L77
            r0 = 199(0xc7, float:2.79E-43)
            kotlin.jvm.internal.AFLambdaS377S0000000_19 r0 = kotlin.jvm.internal.AFLambdaS377S0000000_19.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS377S0000000_19 r0 = (kotlin.jvm.internal.AFLambdaS377S0000000_19) r0
            r1.LIZLLL(r0)
        L77:
            java.lang.Object r3 = r4.l0
            com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView r3 = (com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView) r3
            X.0V8K r2 = new X.0V8K
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment r0 = (com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment) r0
            r2.<init>()
            r0 = 500(0x1f4, double:2.47E-321)
            t.TimonTransmit.android_view_View_postDelayed(r3, r2, r0)
            goto L23
        L8a:
            X.0V8q r0 = X.C797130V8q.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment r0 = (com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment) r0
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment r0 = (com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountOverseasEmailInputEmailContainerFragment) r0
            X.C797040V8h.LIZ(r1, r0)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS492S0200000_19.invoke$41(kotlin.jvm.internal.ALambdaS492S0200000_19, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        AbstractC797110V8o it = (AbstractC797110V8o) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C797160V8t) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((PhonePasswordLoginFragmentV2) aLambdaS492S0200000_19.l1).getContext(), C244500qG.LIZ);
            smartRouteBuildRoute.withParam("enter_from", "login_panel");
            smartRouteBuildRoute.open();
        } else if (it instanceof C797140V8r) {
            if (((PhonePasswordLoginFragmentV2) aLambdaS492S0200000_19.l1).isKeyBoardOpen()) {
                AccountPhoneNumberInputView accountPhoneNumberInputView = (AccountPhoneNumberInputView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS492S0200000_19.l0, R.id.s_p_res_0x7f0a7f12);
                KeyboardUtils.dismissKeyboard(accountPhoneNumberInputView.getEditText());
                final PhonePasswordLoginFragmentV2 phonePasswordLoginFragmentV2 = (PhonePasswordLoginFragmentV2) aLambdaS492S0200000_19.l1;
                TimonTransmit.android_view_View_postDelayed(accountPhoneNumberInputView, new Runnable() { // from class: X.0V8J
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = phonePasswordLoginFragmentV2.Z;
                        if (accountThirdPartyLoginDialog != null) {
                            accountThirdPartyLoginDialog.LJFF();
                        }
                    }
                }, 500L);
            } else {
                AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = ((PhonePasswordLoginFragmentV2) aLambdaS492S0200000_19.l1).Z;
                if (accountThirdPartyLoginDialog != null) {
                    accountThirdPartyLoginDialog.LJFF();
                }
            }
        } else if (Intrinsics.areEqual(it, C797130V8q.LIZ)) {
            C797040V8h.LIZ(((PhonePasswordLoginFragmentV2) aLambdaS492S0200000_19.l1).getActivity(), (PhonePasswordLoginFragmentV2) aLambdaS492S0200000_19.l1);
        } else if (Intrinsics.areEqual(it, C797120V8p.LIZ)) {
            C0V5I.LJI((PhonePasswordLoginFragmentV2) aLambdaS492S0200000_19.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        PhoneNumberUtil.PhoneNumber value;
        PhoneNumberUtil.PhoneNumber value2;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        int countdownTime;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
        int iIntValue = ((Number) obj).intValue();
        FragmentActivity activity = ((AccountSmsInputCodeContainerFragment) aLambdaS492S0200000_19.l1).getActivity();
        C0VB8 c0vb8 = ((AccountSmsInputCodeContainerFragment) aLambdaS492S0200000_19.l1).Z;
        if (c0vb8 != null && (mediatorLiveData2 = c0vb8.a) != null) {
            value = mediatorLiveData2.getValue();
        } else {
            value = null;
        }
        if (C0V6G.LIZIZ(activity, value) == null) {
            AccountCountDownView accountCountDownViewRW = ((AccountSmsInputCodeContainerFragment) aLambdaS492S0200000_19.l1).rW();
            if (accountCountDownViewRW != null) {
                countdownTime = accountCountDownViewRW.getCountdownTime();
            } else {
                countdownTime = 0;
            }
            if (iIntValue <= countdownTime - ((Number) ((AccountSmsInputCodeContainerFragment) aLambdaS492S0200000_19.l1).L0.getValue()).longValue()) {
                C0V6E c0v6e = (C0V6E) aLambdaS492S0200000_19.l0;
                if (!c0v6e.c) {
                    c0v6e.LIZ(new ALambdaS850S0100000_19((AccountSmsInputCodeContainerFragment) aLambdaS492S0200000_19.l1, 264));
                }
            }
        }
        if (iIntValue == 0) {
            ((C0V6E) aLambdaS492S0200000_19.l0).c = false;
            FragmentActivity activity2 = ((AccountSmsInputCodeContainerFragment) aLambdaS492S0200000_19.l1).getActivity();
            C0VB8 c0vb82 = ((AccountSmsInputCodeContainerFragment) aLambdaS492S0200000_19.l1).Z;
            if (c0vb82 != null && (mediatorLiveData = c0vb82.a) != null) {
                value2 = mediatorLiveData.getValue();
            } else {
                value2 = null;
            }
            C0V6G.LIZLLL(activity2, value2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        PhoneNumberUtil.PhoneNumber value;
        PhoneNumberUtil.PhoneNumber value2;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        int countdownTime;
        AccountCountDownView countDownView;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
        int iIntValue = ((Number) obj).intValue();
        FragmentActivity activity = ((BaseSmsLoginInputSmsLogic) aLambdaS492S0200000_19.l1).getActivity();
        C0VB8 c0vb8 = ((BaseSmsLoginInputSmsLogic) aLambdaS492S0200000_19.l1).R;
        if (c0vb8 != null && (mediatorLiveData2 = c0vb8.a) != null) {
            value = mediatorLiveData2.getValue();
        } else {
            value = null;
        }
        if (C0V6G.LIZIZ(activity, value) == null) {
            AccountPhoneSmsView accountPhoneSmsView = ((BaseSmsLoginInputSmsLogic) aLambdaS492S0200000_19.l1).N;
            if (accountPhoneSmsView != null && (countDownView = accountPhoneSmsView.getCountDownView()) != null) {
                countdownTime = countDownView.getCountdownTime();
            } else {
                countdownTime = 0;
            }
            if (iIntValue <= countdownTime - ((Number) ((BaseSmsLoginInputSmsLogic) aLambdaS492S0200000_19.l1).f8430X.getValue()).longValue()) {
                C0V6E c0v6e = (C0V6E) aLambdaS492S0200000_19.l0;
                if (!c0v6e.c) {
                    c0v6e.LIZ(new ALambdaS850S0100000_19((BaseSmsLoginInputSmsLogic) aLambdaS492S0200000_19.l1, 279));
                }
            }
        }
        if (iIntValue == 0) {
            ((C0V6E) aLambdaS492S0200000_19.l0).c = false;
            FragmentActivity activity2 = ((BaseSmsLoginInputSmsLogic) aLambdaS492S0200000_19.l1).getActivity();
            C0VB8 c0vb82 = ((BaseSmsLoginInputSmsLogic) aLambdaS492S0200000_19.l1).R;
            if (c0vb82 != null && (mediatorLiveData = c0vb82.a) != null) {
                value2 = mediatorLiveData.getValue();
            } else {
                value2 = null;
            }
            C0V6G.LIZLLL(activity2, value2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        AbstractC797110V8o loginIntent = (AbstractC797110V8o) obj;
        Intrinsics.checkNotNullParameter(loginIntent, "loginIntent");
        if (loginIntent instanceof C797160V8t) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((PhoneSmsLoginInputPhoneFragmentV2) aLambdaS492S0200000_19.l1).getContext(), C244500qG.LIZ);
            smartRouteBuildRoute.withParam("enter_from", "login_panel");
            smartRouteBuildRoute.open();
        } else if (loginIntent instanceof C797140V8r) {
            if (((PhoneSmsLoginInputPhoneFragmentV2) aLambdaS492S0200000_19.l1).isKeyBoardOpen()) {
                AccountPhoneNumberInputView accountPhoneNumberInputView = (AccountPhoneNumberInputView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS492S0200000_19.l0, R.id.s_p_res_0x7f0a7f12);
                KeyboardUtils.dismissKeyboard(accountPhoneNumberInputView.getEditText());
                final PhoneSmsLoginInputPhoneFragmentV2 phoneSmsLoginInputPhoneFragmentV2 = (PhoneSmsLoginInputPhoneFragmentV2) aLambdaS492S0200000_19.l1;
                TimonTransmit.android_view_View_postDelayed(accountPhoneNumberInputView, new Runnable() { // from class: X.0V8i
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = phoneSmsLoginInputPhoneFragmentV2.W;
                        if (accountThirdPartyLoginDialog != null) {
                            accountThirdPartyLoginDialog.LJFF();
                        }
                    }
                }, 500L);
            } else {
                AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = ((PhoneSmsLoginInputPhoneFragmentV2) aLambdaS492S0200000_19.l1).W;
                if (accountThirdPartyLoginDialog != null) {
                    accountThirdPartyLoginDialog.LJFF();
                }
            }
        } else if (Intrinsics.areEqual(loginIntent, C797130V8q.LIZ)) {
            PhoneSmsLoginInputPhoneFragmentV2 phoneSmsLoginInputPhoneFragmentV22 = (PhoneSmsLoginInputPhoneFragmentV2) aLambdaS492S0200000_19.l1;
            AccountPrivacyView accountPrivacyView = phoneSmsLoginInputPhoneFragmentV22.H0;
            if (accountPrivacyView != null) {
                AccountPrivacyView.LJI(accountPrivacyView, phoneSmsLoginInputPhoneFragmentV22, new ALambdaS850S0100000_19(phoneSmsLoginInputPhoneFragmentV22, 283), 2);
            }
        } else if (Intrinsics.areEqual(loginIntent, C797120V8p.LIZ)) {
            C0V5I.LJI((PhoneSmsLoginInputPhoneFragmentV2) aLambdaS492S0200000_19.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        PhoneNumberUtil.PhoneNumber value;
        PhoneNumberUtil.PhoneNumber value2;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        int countdownTime;
        AccountCountDownView countDownView;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
        int iIntValue = ((Number) obj).intValue();
        FragmentActivity activity = ((SmsLoginInputSmsPadDialog) aLambdaS492S0200000_19.l1).getActivity();
        C0VB8 c0vb8 = ((SmsLoginInputSmsPadDialog) aLambdaS492S0200000_19.l1).phoneNumber;
        if (c0vb8 != null && (mediatorLiveData2 = c0vb8.a) != null) {
            value = mediatorLiveData2.getValue();
        } else {
            value = null;
        }
        if (C0V6G.LIZIZ(activity, value) == null) {
            AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) ((SmsLoginInputSmsPadDialog) aLambdaS492S0200000_19.l1)._$_findCachedViewById(R.id.yna);
            if (accountPhoneSmsView != null && (countDownView = accountPhoneSmsView.getCountDownView()) != null) {
                countdownTime = countDownView.getCountdownTime();
            } else {
                countdownTime = 0;
            }
            if (iIntValue <= countdownTime - ((SmsLoginInputSmsPadDialog) aLambdaS492S0200000_19.l1).getPhoneStateIntervalSeconds()) {
                C0V6E c0v6e = (C0V6E) aLambdaS492S0200000_19.l0;
                if (!c0v6e.c) {
                    c0v6e.LIZ(new ALambdaS850S0100000_19((SmsLoginInputSmsPadDialog) aLambdaS492S0200000_19.l1, 290));
                }
            }
        }
        if (iIntValue == 0) {
            ((C0V6E) aLambdaS492S0200000_19.l0).c = false;
            FragmentActivity activity2 = ((SmsLoginInputSmsPadDialog) aLambdaS492S0200000_19.l1).getActivity();
            C0VB8 c0vb82 = ((SmsLoginInputSmsPadDialog) aLambdaS492S0200000_19.l1).phoneNumber;
            if (c0vb82 != null && (mediatorLiveData = c0vb82.a) != null) {
                value2 = mediatorLiveData.getValue();
            } else {
                value2 = null;
            }
            C0V6G.LIZLLL(activity2, value2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        TPLoginMethod tPLoginMethod;
        C795340V1t c795340V1t = (C795340V1t) obj;
        TrustedEnvViewModel trustedEnvViewModel = (TrustedEnvViewModel) aLambdaS492S0200000_19.l1;
        trustedEnvViewModel.f = true;
        String platform = null;
        if (c795340V1t != null && c795340V1t.LIZ != null) {
            BaseAccountFlowFragment baseAccountFlowFragment = trustedEnvViewModel.b;
            if (baseAccountFlowFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                baseAccountFlowFragment = null;
            }
            if (baseAccountFlowFragment.f8385t) {
                Bundle bundle = ((TrustedEnvViewModel) aLambdaS492S0200000_19.l1).a;
                if (bundle != null) {
                    BaseLoginMethod baseLoginMethod = ((TrustedEnvFragmentConfig) aLambdaS492S0200000_19.l0).e;
                    if ((baseLoginMethod instanceof TPLoginMethod) && (tPLoginMethod = (TPLoginMethod) baseLoginMethod) != null) {
                        platform = tPLoginMethod.getPlatform();
                    }
                    bundle.putString("platform", platform);
                }
                Bundle bundle2 = ((TrustedEnvViewModel) aLambdaS492S0200000_19.l1).a;
                if (bundle2 != null) {
                    bundle2.putBoolean("success_from_reliable", true);
                }
                ((TrustedEnvViewModel) aLambdaS492S0200000_19.l1).d.setValue(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1101c8));
                ((TrustedEnvViewModel) aLambdaS492S0200000_19.l1).c.setValue(AccountActionState.NORMAL);
                ((TrustedEnvViewModel) aLambdaS492S0200000_19.l1).e.setValue(new Pair<>(2, ((TrustedEnvFragmentConfig) aLambdaS492S0200000_19.l0).a));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        PopViewClickType popViewClickType;
        String str;
        C807510VfG it = (C807510VfG) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C807480VfD c807480VfD = (C807480VfD) aLambdaS492S0200000_19.l1;
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aLambdaS492S0200000_19.l0).element;
        C807390Vf4 c807390Vf4 = c807480VfD.LIZJ;
        if (dialogFragment != null) {
            String strLIZIZ = it.LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enter_from=");
                sb.append(c807480VfD.LIZLLL);
                sb.append("&creds_guide_type=window&creds_guide_task_id=");
                sb.append(c807390Vf4.LJ());
                String strRelease = StringBuilderCache.release(sb);
                if (!StringsKt__StringsKt.contains$default((CharSequence) strLIZIZ, (CharSequence) "url_query", false, 2, (Object) null)) {
                    SmartRouter.buildRoute(dialogFragment.getContext(), Uri.parse(strLIZIZ).buildUpon().appendQueryParameter("url_query", strRelease).build().toString()).open();
                } else {
                    try {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strLIZIZ);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append('&');
                        sb3.append(strRelease);
                        sb2.append(Uri.encode(StringBuilderCache.release(sb3)));
                        SmartRouter.buildRoute(dialogFragment.getContext(), StringBuilderCache.release(sb2)).open();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.credential.pop2.AccountCredentialPopTask$ShowDialogAction", "onBtnClick", "java/lang/Exception", ProfileManager.VERSION);
                        SmartRouter.buildRoute(dialogFragment.getContext(), strLIZIZ).open();
                    }
                }
            }
            if (Intrinsics.areEqual(it.LIZ(), Boolean.TRUE)) {
                popViewClickType = PopViewClickType.ACCEPT;
                str = "bind";
            } else {
                popViewClickType = PopViewClickType.HOLD;
                str = "cancel";
            }
            c807480VfD.LIZ(c807390Vf4, popViewClickType, str);
            PopViewCloseType popViewCloseType = PopViewCloseType.CLOSE_AFTER_CLICK_BTN;
            dialogFragment.dismiss();
            if (!c807480VfD.LJFF) {
                c807480VfD.LJFF = true;
                C856560XcB.LIZIZ.LIZ(c807480VfD.LIZIZ, popViewCloseType);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        boolean z;
        C778190UXu c778190UXu;
        UserLiveStatus userLiveStatus;
        Long lValueOf;
        List<UserLiveStatus> listLIZIZ;
        UserLiveStatus userLiveStatus2;
        List<C778190UXu> data = ((CheckUserLiveStatusResponse) obj).getData();
        int liveStatus = 0;
        if (data.size() > 0) {
            z = true;
        } else {
            z = false;
        }
        Long lValueOf2 = null;
        if (z) {
            c778190UXu = data.get(0);
        } else {
            c778190UXu = null;
        }
        C778190UXu c778190UXu2 = c778190UXu;
        if (c778190UXu2 != null && (listLIZIZ = c778190UXu2.LIZIZ()) != null) {
            if (listLIZIZ.size() > 0) {
                userLiveStatus2 = listLIZIZ.get(0);
            } else {
                userLiveStatus2 = null;
            }
            userLiveStatus = userLiveStatus2;
        } else {
            userLiveStatus = null;
        }
        PetFansRedPacketViewHolder petFansRedPacketViewHolder = (PetFansRedPacketViewHolder) aLambdaS492S0200000_19.l1;
        if (userLiveStatus != null) {
            liveStatus = userLiveStatus.getLiveStatus();
        }
        petFansRedPacketViewHolder.T4 = liveStatus;
        StringBuilder sb = new StringBuilder("live_red_packet  status: ");
        sb.append(((PetFansRedPacketViewHolder) aLambdaS492S0200000_19.l1).T4);
        sb.append("  roomId: ");
        if (userLiveStatus != null) {
            lValueOf = Long.valueOf(userLiveStatus.LIZJ());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        IMLog.i(sb.toString());
        Function2 function2 = (Function2) aLambdaS492S0200000_19.l0;
        Integer numValueOf = Integer.valueOf(((PetFansRedPacketViewHolder) aLambdaS492S0200000_19.l1).T4);
        if (userLiveStatus != null) {
            lValueOf2 = Long.valueOf(userLiveStatus.LIZJ());
        }
        function2.invoke(numValueOf, lValueOf2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        boolean z;
        C778190UXu c778190UXu;
        UserLiveStatus userLiveStatus;
        Long lValueOf;
        List<UserLiveStatus> listLIZIZ;
        UserLiveStatus userLiveStatus2;
        List<C778190UXu> data = ((CheckUserLiveStatusResponse) obj).getData();
        int liveStatus = 0;
        if (data.size() > 0) {
            z = true;
        } else {
            z = false;
        }
        Long lValueOf2 = null;
        if (z) {
            c778190UXu = data.get(0);
        } else {
            c778190UXu = null;
        }
        C778190UXu c778190UXu2 = c778190UXu;
        if (c778190UXu2 != null && (listLIZIZ = c778190UXu2.LIZIZ()) != null) {
            if (listLIZIZ.size() > 0) {
                userLiveStatus2 = listLIZIZ.get(0);
            } else {
                userLiveStatus2 = null;
            }
            userLiveStatus = userLiveStatus2;
        } else {
            userLiveStatus = null;
        }
        PetFansRedPacketCellUI petFansRedPacketCellUI = (PetFansRedPacketCellUI) aLambdaS492S0200000_19.l1;
        if (userLiveStatus != null) {
            liveStatus = userLiveStatus.getLiveStatus();
        }
        petFansRedPacketCellUI.lastLiveStatus = liveStatus;
        StringBuilder sb = new StringBuilder("live_red_packet  status: ");
        sb.append(((PetFansRedPacketCellUI) aLambdaS492S0200000_19.l1).lastLiveStatus);
        sb.append("  roomId: ");
        if (userLiveStatus != null) {
            lValueOf = Long.valueOf(userLiveStatus.LIZJ());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        IMLog.i(sb.toString());
        Function2 function2 = (Function2) aLambdaS492S0200000_19.l0;
        Integer numValueOf = Integer.valueOf(((PetFansRedPacketCellUI) aLambdaS492S0200000_19.l1).lastLiveStatus);
        if (userLiveStatus != null) {
            lValueOf2 = Long.valueOf(userLiveStatus.LIZJ());
        }
        function2.invoke(numValueOf, lValueOf2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) throws JSONException {
        NetworkException networkException;
        boolean z;
        Object bindPhone;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String string = null;
        if ((it instanceof NetworkException) && (networkException = (NetworkException) it) != null) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("params_for_special", "uc_login");
            c793650Uy0.LJFF("uid", C800460VLl.LIZLLL());
            c793650Uy0.LJFF("enter_from", ((C0V4D) aLambdaS492S0200000_19.l1).getEnterFrom());
            c793650Uy0.LJFF("enter_method", "input_new_mobile");
            c793650Uy0.LJFF("status", "fail");
            c793650Uy0.LIZ(networkException.getErrorCode(), "error_code");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mobile_change_code_submit", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputCodeFragment", "com.ss.android.ugc.aweme.account.business.modifymobile.ModifyMobileInputCodeFragment$requestChangeMobile$3", "invoke", "(Ljava/lang/Throwable;)Ljava/lang/Boolean;", "0");
            FragmentActivity fragmentActivityRequireActivity = ((C0V4D) aLambdaS492S0200000_19.l1).requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            MediatorLiveData mediatorLiveDataLIZIZ = C795810V3o.LIZIZ(fragmentActivityRequireActivity);
            FragmentActivity fragmentActivityRequireActivity2 = ((C0V4D) aLambdaS492S0200000_19.l1).requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            MediatorLiveData mediatorLiveDataLIZ = C795810V3o.LIZ(fragmentActivityRequireActivity2);
            JSONObject extra = networkException.getExtra();
            if (extra != null) {
                PhoneNumberUtil.PhoneNumber phoneNumber = (PhoneNumberUtil.PhoneNumber) mediatorLiveDataLIZIZ.getValue();
                if (phoneNumber != null) {
                    bindPhone = Long.valueOf(phoneNumber.getNationalNumber());
                } else {
                    User curUser = AccountProxyService.userService().getCurUser();
                    if (curUser != null) {
                        bindPhone = curUser.getBindPhone();
                    } else {
                        bindPhone = null;
                    }
                }
                extra.put("modify_old_phone", bindPhone);
            }
            JSONObject extra2 = networkException.getExtra();
            if (extra2 != null) {
                PhoneNumberUtil.PhoneNumber phoneNumber2 = (PhoneNumberUtil.PhoneNumber) mediatorLiveDataLIZ.getValue();
                if (phoneNumber2 != null) {
                    string = Long.valueOf(phoneNumber2.getNationalNumber()).toString();
                }
                extra2.put("modify_new_phone", string);
            }
            JSONObject extra3 = networkException.getExtra();
            if (extra3 != null) {
                HashMap<String, String> mapLW = ((C0V4D) aLambdaS492S0200000_19.l1).lW();
                C0V4D c0v4d = (C0V4D) aLambdaS492S0200000_19.l1;
                mapLW.put("notify_reason", c0v4d.j.getValue());
                mapLW.put("enter_from", c0v4d.getEnterFrom());
                if (C796530V6i.LIZ() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                mapLW.put("auth_status", C404380Fmb.LJFF(z));
                extra3.put("tea_common_params", mapLW);
            }
            C0V6R.LJ((C0V4D) aLambdaS492S0200000_19.l1, networkException);
            MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData = ((C0V4D) aLambdaS492S0200000_19.l1).W;
            if (mediatorLiveData != null) {
                mediatorLiveData.setValue((PhoneNumberUtil.PhoneNumber) aLambdaS492S0200000_19.l0);
            }
            return Boolean.TRUE;
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS492S0200000_19 aLambdaS492S0200000_19, Object obj) {
        Integer numValueOf;
        List<TrustUserResponseModel> listLIZ;
        C0VE4 c0ve4LIZ;
        List<TrustUserResponseModel> listLIZ2;
        C0VE2 c0ve2 = (C0VE2) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fetched data size: ");
        C0VE4 c0ve4LIZ2 = null;
        if (c0ve2 != null && (c0ve4LIZ = c0ve2.LIZ()) != null && (listLIZ2 = c0ve4LIZ.LIZ()) != null) {
            numValueOf = Integer.valueOf(listLIZ2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        AccountLog.LIZJ("AccountIntegratedLoginUtils", StringBuilderCache.release(sb));
        if (c0ve2 != null) {
            c0ve4LIZ2 = c0ve2.LIZ();
        }
        if (c0ve4LIZ2 != null && (listLIZ = c0ve2.LIZ().LIZ()) != null && !listLIZ.isEmpty()) {
            List<TrustUserResponseModel> listLIZ3 = c0ve2.LIZ().LIZ();
            for (TrustUserResponseModel trustUserResponseModel : listLIZ3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("record fetched, username: ");
                sb2.append(trustUserResponseModel.LJ());
                sb2.append(", sec_uid: ");
                sb2.append(trustUserResponseModel.LIZLLL());
                AccountLog.LIZJ("AccountIntegratedLoginUtils", StringBuilderCache.release(sb2));
            }
            List list = (List) aLambdaS492S0200000_19.l1;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listLIZ3) {
                TrustUserResponseModel trustUserResponseModel2 = (TrustUserResponseModel) obj2;
                if (trustUserResponseModel2.LJII()) {
                    Lazy lazy = TrustedEnvStrategyExperiment.LIZ;
                    String strLIZLLL = trustUserResponseModel2.LIZLLL();
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    if (!TrustedEnvStrategyExperiment.LIZIZ(strLIZLLL) && !CollectionsKt___CollectionsKt.contains(list, trustUserResponseModel2.LIZLLL())) {
                        arrayList.add(obj2);
                    }
                }
            }
            AccountIntegratedMobUtils.LJIILJJIL(new C0VCP("IntegratedLoginMethod", "end", AccountIntegratedLoginUtils.LIZLLL, ((List) aLambdaS492S0200000_19.l1).size(), (Integer) null, arrayList.size(), false, 128));
            AccountIntegratedMobUtils.LJI(arrayList.size(), false, false, true);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TrustUserResponseModel trustUserResponseModel3 = (TrustUserResponseModel) it.next();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("record fetched and filter, username: ");
                sb3.append(trustUserResponseModel3.LJ());
                sb3.append(", sec_uid: ");
                sb3.append(trustUserResponseModel3.LIZLLL());
                AccountLog.LIZJ("AccountIntegratedLoginUtils", StringBuilderCache.release(sb3));
            }
            ((Function1) aLambdaS492S0200000_19.l0).invoke(arrayList);
        } else {
            ((Function1) aLambdaS492S0200000_19.l0).invoke(CollectionsKt__CollectionsKt.emptyList());
            AccountIntegratedMobUtils.LJI(0, false, false, true);
            AccountIntegratedMobUtils.LJIILJJIL(new C0VCP("IntegratedLoginMethod", "end", AccountIntegratedLoginUtils.LIZLLL, ((List) aLambdaS492S0200000_19.l1).size(), (Integer) null, 0, false, 128));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(TeenCollectItemAwemeViewHolder teenCollectItemAwemeViewHolder, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = teenCollectItemAwemeViewHolder;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C820150Vze c820150Vze, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = c820150Vze;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C820160Vzf c820160Vzf, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = c820160Vzf;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(AccountCountDownComponent accountCountDownComponent, AccountCountDownComponent accountCountDownComponent2, Function1<? super C0V6M, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = accountCountDownComponent;
        this.l0 = accountCountDownComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(DYUnbindMobileActivity dYUnbindMobileActivity, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l1 = dYUnbindMobileActivity;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS492S0200000_19(PetFansRedPacketCellUI petFansRedPacketCellUI, PetFansRedPacketCellUI petFansRedPacketCellUI2, Function2<? super Integer, ? super Long, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = petFansRedPacketCellUI;
        this.l0 = petFansRedPacketCellUI2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(AccountEmailInputComponent accountEmailInputComponent, TextClearButton textClearButton, int i) {
        super(1);
        this.$t = i;
        this.l1 = accountEmailInputComponent;
        this.l0 = textClearButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS492S0200000_19(C0V4D c0v4d, PhoneNumberUtil.PhoneNumber phoneNumber, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0v4d;
        this.l0 = phoneNumber;
    }
}

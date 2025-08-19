package kotlin.jvm.internal;

import O.O;
import X.AbstractC1069140dor;
import X.AbstractC1081740e9B;
import X.AnonymousClass0412;
import X.C0V2G;
import X.C0V2H;
import X.C0V39;
import X.C0V58;
import X.C0V9R;
import X.C0V9S;
import X.C0VCP;
import X.C0VE2;
import X.C0VED;
import X.C0VEU;
import X.C0VHK;
import X.C0VHQ;
import X.C0VI8;
import X.C0VI9;
import X.C0VKO;
import X.C0VKW;
import X.C0VM8;
import X.C0VQV;
import X.C0VQW;
import X.C0VUS;
import X.C0VUT;
import X.C0X1W;
import X.C1065070diI;
import X.C112J;
import X.C1214150hak;
import X.C19SL;
import X.C20065113Wc;
import X.C3189015k;
import X.C619602Nb;
import X.C785530Uku;
import X.C786140Ult;
import X.C786160Ulv;
import X.C786190Uly;
import X.C790040UsB;
import X.C790110UsI;
import X.C790200UsR;
import X.C791500UuX;
import X.C793650Uy0;
import X.C794870Uzy;
import X.C795040V0p;
import X.C795340V1t;
import X.C795760V3j;
import X.C800350VLa;
import X.C800360VLb;
import X.C800420VLh;
import X.C800460VLl;
import X.C801500VPl;
import X.C801720VQh;
import X.C801730VQi;
import X.C801810VQq;
import X.C801820VQr;
import X.C801830VQs;
import X.C802710VUc;
import X.C806830VeA;
import X.C806850VeC;
import X.C806870VeE;
import X.C807040VeV;
import X.C809520ViV;
import X.C811380VlV;
import X.C812840Vnr;
import X.C812910Vny;
import X.C814380VqL;
import X.C815260Vrl;
import X.C821860W5t;
import X.C821880W5v;
import X.C946620adF;
import X.C947280aeJ;
import X.C947440aeZ;
import X.ChoreographerFrameCallbackC786240Um3;
import X.InterfaceC1659530tB6;
import X.InterfaceC774630UKc;
import X.InterfaceC779920Ubr;
import X.InterfaceC792940Uwr;
import X.InterfaceC801850VQu;
import X.InterfaceC807110Vec;
import X.InterfaceC812000VmV;
import X.InterfaceC812740Vnh;
import X.InterfaceC947270aeI;
import Y.ACListenerS35S0200000_22;
import Y.ACListenerS546S0100000_19;
import Y.ACListenerS56S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.animation.Animator;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.LeadingMarginSpan;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.scene.core.SceneManager;
import com.bytedance.android.sdk.bdticketguard.MainTicketGuardManager;
import com.bytedance.android.sdk.bdticketguard.TicketGuardManager;
import com.bytedance.android.sdk.bdticketguard.init.InitTask;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.evil.tree.EvilStretchTree;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.gyf.barlibrary.ImmersionBar;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.account.share.data.write.SecShareDataWriteManager;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodName;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.common.TPLoginMethod;
import com.ss.android.ugc.aweme.account.business.integration.bean.IntegratedUser;
import com.ss.android.ugc.aweme.account.business.integration.ui.IntegratedLoginFragmentDelegate;
import com.ss.android.ugc.aweme.account.business.integration.ui.IntegratedLoginFragmentDelegate$loginClick$1$1;
import com.ss.android.ugc.aweme.account.business.login.loginpriority.IntegratedLoginMethod;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity;
import com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountsManagerActivity;
import com.ss.android.ugc.aweme.account.business.network.NetworkException;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.forcebind.EmailOneKeyForceBindFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputSmsPadDialog;
import com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog;
import com.ss.android.ugc.aweme.account.business.popview.BaseOneKeyLoginGuideTask;
import com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment;
import com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvDialog;
import com.ss.android.ugc.aweme.account.business.trusted.BaseTrustedEnvLogicFragment;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvViewModel;
import com.ss.android.ugc.aweme.account.business.ui.KeyBoardAnimation;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyClickListener;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginAnimationOptExp;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.shared.AccountExtraData;
import com.ss.android.ugc.aweme.account.shared.writer.AccountWriter;
import com.ss.android.ugc.aweme.account.shared.writer.AccountWriterHelper;
import com.ss.android.ugc.aweme.account.shared.writer.PhoneInfo;
import com.ss.android.ugc.aweme.account.ui.dialog.ForceUpdateDialog;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedLoginUtils;
import com.ss.android.ugc.aweme.account.utils.AccountIntegratedMobUtils;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.model.FeedBottomBtnBizModuleContainer;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.desc.ui.FeedDescFrameLayout;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaAsyncPresenter;
import com.ss.android.ugc.aweme.feed.mensa.external.MensaCommonHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.FeedRightAreaSizeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.experiment.FeedAvatarAreaEnlargeOpt;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.PadFeedRightAreaSizeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.v2.LargeScreenRightSizeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.FeedRightMenuEnlargeHelper;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster.timetask.TimerManager;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialFriendItemModel;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.android.ugc.aweme.openplatform.auth.AuthUIHelper;
import com.ss.android.ugc.aweme.openplatform.ui.AuthSwitchAccountDialog;
import com.ss.android.ugc.aweme.openplatform.ui.SwitchAccountDataProvider;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.pad_impl.performance.base.CpuMonitor;
import com.ss.android.ugc.aweme.pad_impl.performance.base.ExtensionsKt;
import com.ss.android.ugc.aweme.payment.repurchase.bottom.IAPRePurchaseBtnPresenter;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCallback;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment;
import com.ss.android.ugc.aweme.user.UserManager;
import com.ss.android.ugc.aweme.user.compat.UserInfoCompat;
import com.ss.android.ugc.aweme.user.trusted.TrustUserResponseModel;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceViewBlock;
import com.ss.android.ugc.pendant_base.enhance_pendant.VideoPendantCircleStyle;
import com.ss.android.ugc.pendant_base.quick.ecom.EcomPendantExtendPresenter;
import com.ss.android.ugc.pendant_base.quick.ecom.EcomPendantExtendPresenter$doWithDelay$d$2;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.CommerceLabelStruct;
import io.reactivex.MaybeEmitter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public class ALambdaS544S0200000_19 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(ChoreographerFrameCallbackC786240Um3 choreographerFrameCallbackC786240Um3, C786140Ult c786140Ult, int i) {
        super(0);
        this.$t = i;
        this.l1 = choreographerFrameCallbackC786240Um3;
        this.l0 = c786140Ult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(C790040UsB c790040UsB, SceneManager sceneManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = c790040UsB;
        this.l1 = sceneManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(C790040UsB c790040UsB, C790040UsB c790040UsB2, Ref.ObjectRef<C785530Uku> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l0 = c790040UsB;
        this.l1 = c790040UsB2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(C790110UsI c790110UsI, C790200UsR c790200UsR, int i) {
        super(0);
        this.$t = i;
        this.l1 = c790110UsI;
        this.l0 = c790200UsR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(C795340V1t c795340V1t, C795340V1t c795340V1t2, MaybeEmitter<C795340V1t> maybeEmitter) {
        super(0);
        this.$t = maybeEmitter;
        this.l1 = c795340V1t;
        this.l0 = c795340V1t2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(C801730VQi c801730VQi, C801820VQr c801820VQr, int i) {
        super(0);
        this.$t = i;
        this.l0 = c801730VQi;
        this.l1 = c801820VQr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(C806830VeA c806830VeA, C806830VeA c806830VeA2, List<C806850VeC> list) {
        super(0);
        this.$t = list;
        this.l1 = c806830VeA;
        this.l0 = c806830VeA2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(C809520ViV c809520ViV, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = c809520ViV;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(C811380VlV c811380VlV, EcomPendantExtendPresenter ecomPendantExtendPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c811380VlV;
        this.l1 = ecomPendantExtendPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(InterfaceC812000VmV interfaceC812000VmV, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC812000VmV;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(C821860W5t c821860W5t, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = c821860W5t;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(C821880W5v c821880W5v, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = c821880W5v;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(C946620adF c946620adF, CommerceLabelStruct commerceLabelStruct, int i) {
        super(0);
        this.$t = i;
        this.l1 = c946620adF;
        this.l0 = commerceLabelStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(AbstractC1081740e9B abstractC1081740e9B, AbstractC1069140dor abstractC1069140dor, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractC1081740e9B;
        this.l0 = abstractC1069140dor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(Bundle bundle, Bundle bundle2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = bundle;
        this.l1 = bundle2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(View view, LifecycleOwner lifecycleOwner, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l0 = lifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(View view, KeyBoardAnimation keyBoardAnimation, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = keyBoardAnimation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(View view, FeedRightMenu feedRightMenu, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = feedRightMenu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(FrameLayout frameLayout, C0VEU c0veu, int i) {
        super(0);
        this.$t = i;
        this.l0 = frameLayout;
        this.l1 = c0veu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(MainTicketGuardManager mainTicketGuardManager, Function2 function2, int i) {
        super(0);
        this.$t = i;
        this.l1 = mainTicketGuardManager;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(TicketGuardManager ticketGuardManager, InterfaceC812740Vnh interfaceC812740Vnh, int i) {
        super(0);
        this.$t = i;
        this.l1 = ticketGuardManager;
        this.l0 = interfaceC812740Vnh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(InitTask initTask, Function2 function2, int i) {
        super(0);
        this.$t = i;
        this.l1 = initTask;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(EvilStretchTree evilStretchTree, Ref.IntRef intRef, int i) {
        super(0);
        this.$t = i;
        this.l1 = evilStretchTree;
        this.l0 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(BaseLoginMethod baseLoginMethod, TrustedEnvViewModel trustedEnvViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseLoginMethod;
        this.l1 = trustedEnvViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(IntegratedLoginFragmentDelegate integratedLoginFragmentDelegate, IntegratedUser integratedUser, int i) {
        super(0);
        this.$t = i;
        this.l1 = integratedLoginFragmentDelegate;
        this.l0 = integratedUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(MultiAccountsManagerActivity multiAccountsManagerActivity, C806850VeC c806850VeC, int i) {
        super(0);
        this.$t = i;
        this.l1 = multiAccountsManagerActivity;
        this.l0 = c806850VeC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(EBusinessMultiAccountsManagerActivity eBusinessMultiAccountsManagerActivity, C801500VPl c801500VPl, int i) {
        super(0);
        this.$t = i;
        this.l1 = eBusinessMultiAccountsManagerActivity;
        this.l0 = c801500VPl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(EmailOneKeyForceBindFragment emailOneKeyForceBindFragment, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = emailOneKeyForceBindFragment;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(BaseSmsLoginInputPhoneLogic baseSmsLoginInputPhoneLogic, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseSmsLoginInputPhoneLogic;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(SmsLoginInputSmsPadDialog smsLoginInputSmsPadDialog, SmsLoginInputSmsPadDialog smsLoginInputSmsPadDialog2, Task<C0V9S> task) {
        super(0);
        this.$t = task;
        this.l1 = smsLoginInputSmsPadDialog;
        this.l0 = smsLoginInputSmsPadDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(AccountThirdPartyLoginDialog accountThirdPartyLoginDialog, C800350VLa c800350VLa, int i) {
        super(0);
        this.$t = i;
        this.l1 = accountThirdPartyLoginDialog;
        this.l0 = c800350VLa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(BaseOneKeyLoginGuideTask baseOneKeyLoginGuideTask, C112J c112j, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseOneKeyLoginGuideTask;
        this.l0 = c112j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(CreateSubAccountFragment createSubAccountFragment, CreateSubAccountFragment createSubAccountFragment2, Function1<? super String, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = createSubAccountFragment;
        this.l0 = createSubAccountFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(BaseTrustedEnvDialog baseTrustedEnvDialog, TrustedEnvFragmentConfig trustedEnvFragmentConfig, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseTrustedEnvDialog;
        this.l0 = trustedEnvFragmentConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(BaseTrustedEnvLogicFragment baseTrustedEnvLogicFragment, TrustedEnvFragmentConfig trustedEnvFragmentConfig, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseTrustedEnvLogicFragment;
        this.l0 = trustedEnvFragmentConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(IAccountUserService.IAccountUserChangeListener iAccountUserChangeListener, User user, int i) {
        super(0);
        this.$t = i;
        this.l0 = iAccountUserChangeListener;
        this.l1 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(ForceUpdateDialog forceUpdateDialog, BaseAccountFlowFragment baseAccountFlowFragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = forceUpdateDialog;
        this.l0 = baseAccountFlowFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(FeedBottomBtnBizModuleContainer feedBottomBtnBizModuleContainer, IFeedBottomBtnAbility iFeedBottomBtnAbility, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedBottomBtnBizModuleContainer;
        this.l0 = iFeedBottomBtnAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(MensaAsyncPresenter mensaAsyncPresenter, C19SL c19sl, int i) {
        super(0);
        this.$t = i;
        this.l1 = mensaAsyncPresenter;
        this.l0 = c19sl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(FeedRightMenu feedRightMenu, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedRightMenu;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(FeedBottomArticleAnchorPresenter feedBottomArticleAnchorPresenter, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedBottomArticleAnchorPresenter;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(TimerManager timerManager, InterfaceC779920Ubr interfaceC779920Ubr, int i) {
        super(0);
        this.$t = i;
        this.l1 = timerManager;
        this.l0 = interfaceC779920Ubr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(IAPRePurchaseBtnPresenter iAPRePurchaseBtnPresenter, C815260Vrl c815260Vrl, int i) {
        super(0);
        this.$t = i;
        this.l1 = iAPRePurchaseBtnPresenter;
        this.l0 = c815260Vrl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(PlayerCallback playerCallback, PlayerCallback<T> playerCallback2, T t2) {
        super(0);
        this.$t = t2;
        this.l1 = playerCallback;
        this.l0 = playerCallback2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(TeenAmeBaseFragment teenAmeBaseFragment, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = teenAmeBaseFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(TeenHomePageFragment teenHomePageFragment, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = teenHomePageFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(UserManager userManager, User user, int i) {
        super(0);
        this.$t = i;
        this.l1 = userManager;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(UserManager userManager, UserManager userManager2, List<? extends IAccountUserService.IAccountUserChangeListener> list) {
        super(0);
        this.$t = list;
        this.l1 = userManager;
        this.l0 = userManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(VideoPendantCircleStyle videoPendantCircleStyle, EnhanceViewBlock enhanceViewBlock, int i) {
        super(0);
        this.$t = i;
        this.l0 = videoPendantCircleStyle;
        this.l1 = enhanceViewBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(MaybeEmitter maybeEmitter, MaybeEmitter<C795040V0p> maybeEmitter2, C795040V0p c795040V0p) {
        super(0);
        this.$t = c795040V0p;
        this.l0 = maybeEmitter;
        this.l1 = maybeEmitter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(List list, List<C801500VPl> list2, SwitchAccountDataProvider switchAccountDataProvider) {
        super(0);
        this.$t = switchAccountDataProvider;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(List list, List<? extends IAccountUserService.IAccountUserChangeListener> list2, User user) {
        super(0);
        this.$t = user;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(List list, List<String> list2, Function1<? super List<TrustUserResponseModel>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(Map.Entry entry, Map.Entry<? extends LifecycleOwner, ? extends CopyOnWriteArrayList<C0VKW>> entry2, C0VKO c0vko) {
        super(0);
        this.$t = c0vko;
        this.l0 = entry;
        this.l1 = entry2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(Function1 function1, Function1<? super C0VE2, Unit> function12, Task<C0VE2> task) {
        super(0);
        this.$t = task;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(Function1 function1, Function1<? super Function1<? super Boolean, Boolean>, Unit> function12, WeakReference<C947280aeJ> weakReference) {
        super(0);
        this.$t = weakReference;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(Ref.FloatRef floatRef, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = floatRef;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(Ref.ObjectRef objectRef, Ref.ObjectRef<Object> objectRef2, Ref.ObjectRef<InterfaceC774630UKc> objectRef3) {
        super(0);
        this.$t = objectRef3;
        this.l1 = objectRef;
        this.l0 = objectRef2;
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
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            default:
                return null;
        }
    }

    public final void invoke$0() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TicketInitTaskManager doInitialize ");
        sb.append((InitTask) this.l1);
        sb.append(" fail, stackTrace: ");
        sb.append(Log.getStackTraceString(new Throwable()));
        C812910Vny.LIZJ(6, "TicketInitTaskManager", StringBuilderCache.release(sb), null);
        Function2 function2 = (Function2) this.l0;
        if (function2 != null) {
            function2.invoke((InitTask) this.l1, C812840Vnr.LIZIZ);
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        aLambdaS544S0200000_19.invoke$0();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((MaybeEmitter) aLambdaS544S0200000_19.l0).onSuccess((C795040V0p) aLambdaS544S0200000_19.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((BaseOneKeyLoginGuideTask) aLambdaS544S0200000_19.l1).LJFF((C112J) aLambdaS544S0200000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((BaseOneKeyLoginGuideTask) aLambdaS544S0200000_19.l1).LJFF((C112J) aLambdaS544S0200000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        return ((FeedBottomBtnBizModuleContainer) aLambdaS544S0200000_19.l1).LIZ.createPresenter((IFeedBottomBtnAbility) aLambdaS544S0200000_19.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((MainTicketGuardManager) aLambdaS544S0200000_19.l1).LJJIIZ("init", (Function2) aLambdaS544S0200000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((Function1) aLambdaS544S0200000_19.l0).invoke((View) aLambdaS544S0200000_19.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((InterfaceC812000VmV) aLambdaS544S0200000_19.l1).LIZ((Bundle) aLambdaS544S0200000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((InterfaceC812000VmV) aLambdaS544S0200000_19.l1).LIZ((Bundle) aLambdaS544S0200000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((IAccountUserService.IAccountUserChangeListener) aLambdaS544S0200000_19.l0).onUserLogin((User) aLambdaS544S0200000_19.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, X.1GHp] */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((Ref.ObjectRef) aLambdaS544S0200000_19.l1).element = C947440aeZ.LIZIZ(0, new ALambdaS850S0100000_19((Ref.ObjectRef) aLambdaS544S0200000_19.l0, (Ref.ObjectRef<C785530Uku>) 83));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        if (AccountLoginAnimationOptExp.LIZ()) {
            MapModeKtxKt.runOnUiThread((CoroutineScope) aLambdaS544S0200000_19.l0, 0L, new ALambdaS850S0100000_19((IntegratedLoginMethod) aLambdaS544S0200000_19.l1, 135));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        if (AccountLoginAnimationOptExp.LIZ()) {
            MapModeKtxKt.runOnUiThread((CoroutineScope) aLambdaS544S0200000_19.l0, 0L, new ALambdaS850S0100000_19((IntegratedLoginMethod) aLambdaS544S0200000_19.l1, 136));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((MaybeEmitter) aLambdaS544S0200000_19.l0).onSuccess((C0V2H) aLambdaS544S0200000_19.l1);
        ((MaybeEmitter) aLambdaS544S0200000_19.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((MaybeEmitter) aLambdaS544S0200000_19.l0).onSuccess((C0V2G) aLambdaS544S0200000_19.l1);
        ((MaybeEmitter) aLambdaS544S0200000_19.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = (AccountThirdPartyLoginDialog) aLambdaS544S0200000_19.l1;
        C800350VLa c800350VLa = (C800350VLa) aLambdaS544S0200000_19.l0;
        if (accountThirdPartyLoginDialog.LJ("aweme_v2")) {
            c800350VLa.LIZJ(R.string.__res_0x7f1125e3, "aweme_v2", R.drawable.__res_0x7f080799, accountThirdPartyLoginDialog);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        String str;
        String base64Input = ((C790040UsB) aLambdaS544S0200000_19.l0).LIZ;
        Intrinsics.checkNotNullParameter(base64Input, "base64Input");
        C790200UsR c790200UsRLIZ = SceneManager.LIZ();
        if (c790200UsRLIZ == null || (str = c790200UsRLIZ.LIZ) == null) {
            str = null;
        }
        return O.C("【场景识别】【新增】跨端场景：", base64Input, ", 上屏场景：", str);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = (AccountThirdPartyLoginDialog) aLambdaS544S0200000_19.l1;
        C800350VLa c800350VLa = (C800350VLa) aLambdaS544S0200000_19.l0;
        if (accountThirdPartyLoginDialog.LJ("qzone_sns")) {
            c800350VLa.LIZJ(R.string.__res_0x7f1172b9, "qzone_sns", R.drawable.__res_0x7f0807b2, accountThirdPartyLoginDialog);
            accountThirdPartyLoginDialog.p = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = (AccountThirdPartyLoginDialog) aLambdaS544S0200000_19.l1;
        C800350VLa c800350VLa = (C800350VLa) aLambdaS544S0200000_19.l0;
        if (accountThirdPartyLoginDialog.LJ("toutiao")) {
            c800350VLa.LIZJ(R.string.__res_0x7f118d0c, "toutiao", R.drawable.__res_0x7f0807a0, accountThirdPartyLoginDialog);
            accountThirdPartyLoginDialog.r = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = (AccountThirdPartyLoginDialog) aLambdaS544S0200000_19.l1;
        C800350VLa c800350VLa = (C800350VLa) aLambdaS544S0200000_19.l0;
        if (accountThirdPartyLoginDialog.LJ("sina_weibo")) {
            c800350VLa.LIZJ(R.string.__res_0x7f11b89b, "sina_weibo", R.drawable.__res_0x7f0807c9, accountThirdPartyLoginDialog);
            accountThirdPartyLoginDialog.s = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = (AccountThirdPartyLoginDialog) aLambdaS544S0200000_19.l1;
        C800350VLa c800350VLa = (C800350VLa) aLambdaS544S0200000_19.l0;
        if (accountThirdPartyLoginDialog.LJ("weixin")) {
            c800350VLa.LIZJ(R.string.__res_0x7f11b8a5, "weixin", R.drawable.__res_0x7f0807a3, accountThirdPartyLoginDialog);
            accountThirdPartyLoginDialog.q = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        BaseTrustedEnvLogicFragment baseTrustedEnvLogicFragment = (BaseTrustedEnvLogicFragment) aLambdaS544S0200000_19.l1;
        if (!baseTrustedEnvLogicFragment.f8385t) {
            AccountLog.LIZJ("BaseTrustedEnvLogicFragment", "trusted_env_login_button, view not valid");
        } else {
            baseTrustedEnvLogicFragment.oW().fl1((TrustedEnvFragmentConfig) aLambdaS544S0200000_19.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((View) aLambdaS544S0200000_19.l0).setVisibility(8);
        KeyBoardAnimation keyBoardAnimation = (KeyBoardAnimation) aLambdaS544S0200000_19.l1;
        if (keyBoardAnimation.LIZJ) {
            keyBoardAnimation.LIZJ = false;
            keyBoardAnimation.LIZ.start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ForceUpdateDialog.LIZIZ((BaseAccountFlowFragment) aLambdaS544S0200000_19.l0, "outer", ((ForceUpdateDialog) aLambdaS544S0200000_19.l1).LJ.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ForceUpdateDialog.LIZIZ((BaseAccountFlowFragment) aLambdaS544S0200000_19.l0, "close", ((ForceUpdateDialog) aLambdaS544S0200000_19.l1).LJ.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ForceUpdateDialog.LIZIZ((BaseAccountFlowFragment) aLambdaS544S0200000_19.l0, "cancel", ((ForceUpdateDialog) aLambdaS544S0200000_19.l1).LJ.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((MainTicketGuardManager) aLambdaS544S0200000_19.l1).LJJIIJZLJL("init", (Function2) aLambdaS544S0200000_19.l0);
        ((MainTicketGuardManager) aLambdaS544S0200000_19.l1).LJJIIJ("init", (Function2) aLambdaS544S0200000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        AnonymousClass0412 anonymousClass0412 = new AnonymousClass0412((Context) aLambdaS544S0200000_19.l0);
        FeedBottomBtnBizModuleContainer feedBottomBtnBizModuleContainer = (FeedBottomBtnBizModuleContainer) aLambdaS544S0200000_19.l1;
        anonymousClass0412.setRealBizView(feedBottomBtnBizModuleContainer.LIZ.createView((Context) aLambdaS544S0200000_19.l0, anonymousClass0412));
        return anonymousClass0412;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        FrameLayout frameLayout = (FrameLayout) aLambdaS544S0200000_19.l0;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        layoutParams.height = (int) (layoutParams.height * ((C0VEU) aLambdaS544S0200000_19.l1).q.getCurrentFontScale());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        float fLIZIZ;
        Ref.FloatRef floatRef = (Ref.FloatRef) aLambdaS544S0200000_19.l1;
        if (FeedLargeScreenAdaption.LIZJ()) {
            int i = LargeScreenRightSizeHelper.LIZ;
            fLIZIZ = LargeScreenRightSizeHelper.LIZIZ(3, (Context) aLambdaS544S0200000_19.l0);
        } else {
            fLIZIZ = 13.0f;
        }
        floatRef.element = fLIZIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        float fLIZIZ;
        Ref.FloatRef floatRef = (Ref.FloatRef) aLambdaS544S0200000_19.l1;
        if (FeedLargeScreenAdaption.LIZJ()) {
            int i = LargeScreenRightSizeHelper.LIZ;
            fLIZIZ = LargeScreenRightSizeHelper.LIZIZ(3, (Context) aLambdaS544S0200000_19.l0);
        } else {
            fLIZIZ = 13.0f;
        }
        floatRef.element = fLIZIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        float fLIZIZ;
        Ref.FloatRef floatRef = (Ref.FloatRef) aLambdaS544S0200000_19.l1;
        if (FeedLargeScreenAdaption.LIZJ()) {
            int i = LargeScreenRightSizeHelper.LIZ;
            fLIZIZ = LargeScreenRightSizeHelper.LIZIZ(3, (Context) aLambdaS544S0200000_19.l0);
        } else {
            fLIZIZ = 13.0f;
        }
        floatRef.element = fLIZIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        float fLIZIZ;
        Ref.FloatRef floatRef = (Ref.FloatRef) aLambdaS544S0200000_19.l1;
        if (FeedLargeScreenAdaption.LIZJ()) {
            int i = LargeScreenRightSizeHelper.LIZ;
            fLIZIZ = LargeScreenRightSizeHelper.LIZIZ(2, (Context) aLambdaS544S0200000_19.l0);
        } else {
            fLIZIZ = 36.0f;
        }
        floatRef.element = fLIZIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        float fLIZIZ;
        Ref.FloatRef floatRef = (Ref.FloatRef) aLambdaS544S0200000_19.l1;
        if (FeedLargeScreenAdaption.LIZJ()) {
            int i = LargeScreenRightSizeHelper.LIZ;
            fLIZIZ = LargeScreenRightSizeHelper.LIZIZ(3, (Context) aLambdaS544S0200000_19.l0);
        } else {
            fLIZIZ = 13.0f;
        }
        floatRef.element = fLIZIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        C807040VeV c807040VeV = C807040VeV.LIZ;
        FeedRightMenu feedRightMenu = (FeedRightMenu) aLambdaS544S0200000_19.l1;
        c807040VeV.getClass();
        InterfaceC792940Uwr interfaceC792940Uwr = (InterfaceC792940Uwr) ((LinkedHashMap) C807040VeV.LIZIZ).get(feedRightMenu);
        if (interfaceC792940Uwr != null) {
            interfaceC792940Uwr.LIZ((View) aLambdaS544S0200000_19.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ALambdaS956S0100000_19 aLambdaS956S0100000_19;
        TicketGuardManager ticketGuardManager = (TicketGuardManager) aLambdaS544S0200000_19.l1;
        InterfaceC812740Vnh interfaceC812740Vnh = (InterfaceC812740Vnh) aLambdaS544S0200000_19.l0;
        ticketGuardManager.getClass();
        if (interfaceC812740Vnh == null) {
            aLambdaS956S0100000_19 = null;
        } else {
            aLambdaS956S0100000_19 = new ALambdaS956S0100000_19(interfaceC812740Vnh, 2);
        }
        ticketGuardManager.LJJIIJZLJL("init", aLambdaS956S0100000_19);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        if (!((TimerManager) aLambdaS544S0200000_19.l1).LIZ.contains((InterfaceC779920Ubr) aLambdaS544S0200000_19.l0)) {
            ((TimerManager) aLambdaS544S0200000_19.l1).LIZ.add((InterfaceC779920Ubr) aLambdaS544S0200000_19.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        if (((TimerManager) aLambdaS544S0200000_19.l1).LIZ.contains((InterfaceC779920Ubr) aLambdaS544S0200000_19.l0)) {
            ((TimerManager) aLambdaS544S0200000_19.l1).LIZ.remove((InterfaceC779920Ubr) aLambdaS544S0200000_19.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((ChoreographerFrameCallbackC786240Um3) aLambdaS544S0200000_19.l1).LIZ();
        ((C786140Ult) aLambdaS544S0200000_19.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        IAPRePurchaseBtnPresenter iAPRePurchaseBtnPresenter = (IAPRePurchaseBtnPresenter) aLambdaS544S0200000_19.l1;
        iAPRePurchaseBtnPresenter.x = ((C815260Vrl) aLambdaS544S0200000_19.l0).LIZLLL;
        iAPRePurchaseBtnPresenter.LJJLIIIJJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        String strLIZ;
        PlayerCallback playerCallback = (PlayerCallback) aLambdaS544S0200000_19.l1;
        C20065113Wc c20065113Wc = (C20065113Wc) aLambdaS544S0200000_19.l0;
        if (c20065113Wc == null || (strLIZ = c20065113Wc.LIZ()) == null) {
            strLIZ = "";
        }
        playerCallback.LIZ(strLIZ, (C20065113Wc) aLambdaS544S0200000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((C806830VeA) aLambdaS544S0200000_19.l1).LJ((List) aLambdaS544S0200000_19.l0, SetsKt__SetsKt.emptySet(), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((Function1) aLambdaS544S0200000_19.l0).invoke(((Task) aLambdaS544S0200000_19.l1).getResult());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((Function1) aLambdaS544S0200000_19.l0).invoke(((Task) aLambdaS544S0200000_19.l1).getResult());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((Function1) aLambdaS544S0200000_19.l0).invoke(((Task) aLambdaS544S0200000_19.l1).getResult());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【场景信息】");
        String base64Input = ((C790040UsB) aLambdaS544S0200000_19.l0).LIZ;
        Intrinsics.checkNotNullParameter(base64Input, "base64Input");
        sb.append(base64Input);
        sb.append(" pv：");
        C785530Uku c785530Uku = (C785530Uku) aLambdaS544S0200000_19.l1;
        if (c785530Uku != null) {
            numValueOf = Integer.valueOf(c785530Uku.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        InterfaceC947270aeI interfaceC947270aeI;
        ((Function1) aLambdaS544S0200000_19.l1).invoke(AFLambdaS377S0000000_19.get$arr$(125));
        C947280aeJ c947280aeJ = (C947280aeJ) ((WeakReference) aLambdaS544S0200000_19.l0).get();
        if (c947280aeJ != null && (interfaceC947270aeI = c947280aeJ.LJ) != null) {
            interfaceC947270aeI.LIZIZ("已取消预约");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        InterfaceC947270aeI interfaceC947270aeI;
        ((Function1) aLambdaS544S0200000_19.l1).invoke(AFLambdaS377S0000000_19.get$arr$(126));
        C947280aeJ c947280aeJ = (C947280aeJ) ((WeakReference) aLambdaS544S0200000_19.l0).get();
        if (c947280aeJ != null && (interfaceC947270aeI = c947280aeJ.LJ) != null) {
            interfaceC947270aeI.LIZIZ("已预约");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        BaseAccountLoginFragment baseAccountLoginFragment = ((IntegratedLoginFragmentDelegate) aLambdaS544S0200000_19.l1).a;
        if (!baseAccountLoginFragment.f8385t) {
            AccountLog.LIZJ("IntegratedLoginFragment", "IntegratedLoginFragment, view not valid");
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(baseAccountLoginFragment), null, null, new IntegratedLoginFragmentDelegate$loginClick$1$1((IntegratedLoginFragmentDelegate) aLambdaS544S0200000_19.l1, (IntegratedUser) aLambdaS544S0200000_19.l0, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        EBusinessMultiAccountsManagerActivity eBusinessMultiAccountsManagerActivity = (EBusinessMultiAccountsManagerActivity) aLambdaS544S0200000_19.l1;
        C801500VPl c801500VPl = (C801500VPl) aLambdaS544S0200000_19.l0;
        eBusinessMultiAccountsManagerActivity.getClass();
        if (c801500VPl.LJIILJJIL) {
            AccountSwitcher accountSwitcher = AccountSwitcher.LIZ;
            ALambdaS595S0200000_19 aLambdaS595S0200000_19 = new ALambdaS595S0200000_19(eBusinessMultiAccountsManagerActivity, c801500VPl, 7);
            accountSwitcher.getClass();
            AccountSwitcher.LJIILIIL(eBusinessMultiAccountsManagerActivity, c801500VPl, aLambdaS595S0200000_19);
        } else {
            eBusinessMultiAccountsManagerActivity.Z3(c801500VPl);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        EBusinessMultiAccountsManagerActivity eBusinessMultiAccountsManagerActivity = (EBusinessMultiAccountsManagerActivity) aLambdaS544S0200000_19.l1;
        C801500VPl c801500VPl = (C801500VPl) aLambdaS544S0200000_19.l0;
        eBusinessMultiAccountsManagerActivity.getClass();
        if (c801500VPl.LJIILJJIL) {
            AccountSwitcher accountSwitcher = AccountSwitcher.LIZ;
            ALambdaS595S0200000_19 aLambdaS595S0200000_19 = new ALambdaS595S0200000_19(eBusinessMultiAccountsManagerActivity, c801500VPl, 7);
            accountSwitcher.getClass();
            AccountSwitcher.LJIILIIL(eBusinessMultiAccountsManagerActivity, c801500VPl, aLambdaS595S0200000_19);
        } else {
            eBusinessMultiAccountsManagerActivity.Z3(c801500VPl);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS544S0200000_19 aLambdaS544S0200000_19) throws JSONException {
        MaybeEmitter maybeEmitter = (MaybeEmitter) aLambdaS544S0200000_19.l0;
        Scene scene = Scene.LOGIN;
        Step step = Step.QR_CODE_LOGIN;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("check_qr_status", true);
        maybeEmitter.onError(new NetworkException(-1, "no data", scene, step, jSONObject, (C0V2H) aLambdaS544S0200000_19.l1));
        ((MaybeEmitter) aLambdaS544S0200000_19.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【场景识别】【重复】跨端场景：");
        String base64Input = ((C790040UsB) aLambdaS544S0200000_19.l0).LIZ;
        Intrinsics.checkNotNullParameter(base64Input, "base64Input");
        sb.append(base64Input);
        sb.append(", 上屏场景：");
        ((SceneManager) aLambdaS544S0200000_19.l1).getClass();
        C790200UsR c790200UsRLIZ = SceneManager.LIZ();
        if (c790200UsRLIZ != null) {
            str = c790200UsRLIZ.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS544S0200000_19 aLambdaS544S0200000_19) throws JSONException {
        C0VHQ.LIZ.LJI(1, -1, "no data");
        MaybeEmitter maybeEmitter = (MaybeEmitter) aLambdaS544S0200000_19.l0;
        Scene scene = Scene.LOGIN;
        Step step = Step.QR_CODE_LOGIN;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("get_qr_code", true);
        maybeEmitter.onError(new NetworkException(-1, "no data", scene, step, jSONObject, (C0V2G) aLambdaS544S0200000_19.l1));
        ((MaybeEmitter) aLambdaS544S0200000_19.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        C795340V1t c795340V1t = (C795340V1t) aLambdaS544S0200000_19.l1;
        if (c795340V1t != null) {
            ((MaybeEmitter) aLambdaS544S0200000_19.l0).onSuccess(c795340V1t);
        } else {
            ((MaybeEmitter) aLambdaS544S0200000_19.l0).onError(new NetworkException(-1, "no data", Scene.LOGIN, Step.ONE_KEY_VALIDATE_LOGIN, null, (C795340V1t) aLambdaS544S0200000_19.l1));
        }
        ((MaybeEmitter) aLambdaS544S0200000_19.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        C795340V1t c795340V1t = (C795340V1t) aLambdaS544S0200000_19.l1;
        if (c795340V1t != null) {
            ((MaybeEmitter) aLambdaS544S0200000_19.l0).onSuccess(c795340V1t);
        } else {
            ((MaybeEmitter) aLambdaS544S0200000_19.l0).onError(new NetworkException(-1, "no data", Scene.LOGIN, Step.ONE_KEY_SIM_SERIAL_LOGIN, null, (C795340V1t) aLambdaS544S0200000_19.l1));
        }
        ((MaybeEmitter) aLambdaS544S0200000_19.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        if (((BaseSmsLoginInputPhoneLogic) aLambdaS544S0200000_19.l1).isKeyBoardOpen()) {
            KeyboardUtils.dismissKeyboard(((BaseSmsLoginInputPhoneLogic) aLambdaS544S0200000_19.l1)._$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c));
            View view = (View) aLambdaS544S0200000_19.l0;
            final BaseSmsLoginInputPhoneLogic baseSmsLoginInputPhoneLogic = (BaseSmsLoginInputPhoneLogic) aLambdaS544S0200000_19.l1;
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0V8A
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = baseSmsLoginInputPhoneLogic.W;
                    if (accountThirdPartyLoginDialog != null) {
                        accountThirdPartyLoginDialog.LJFF();
                    }
                }
            }, 500L);
        } else {
            AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = ((BaseSmsLoginInputPhoneLogic) aLambdaS544S0200000_19.l1).W;
            if (accountThirdPartyLoginDialog != null) {
                accountThirdPartyLoginDialog.LJFF();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        String str;
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = (AccountThirdPartyLoginDialog) aLambdaS544S0200000_19.l1;
        if (accountThirdPartyLoginDialog.e) {
            C800350VLa c800350VLa = (C800350VLa) aLambdaS544S0200000_19.l0;
            if (accountThirdPartyLoginDialog.i) {
                str = "邮箱登录";
            } else {
                str = "邮箱密码登录";
            }
            c800350VLa.LIZLLL(str, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c800350VLa.LIZ, R.color.TextReverse)), Integer.valueOf(R.drawable.__res_0x7f080770), Boolean.TRUE, "email", (AccountThirdPartyLoginDialog) aLambdaS544S0200000_19.l1);
            ((AccountThirdPartyLoginDialog) aLambdaS544S0200000_19.l1).f8433t = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        if (((AccountThirdPartyLoginDialog) aLambdaS544S0200000_19.l1).LJ("google")) {
            C800350VLa c800350VLa = (C800350VLa) aLambdaS544S0200000_19.l0;
            c800350VLa.LIZLLL("Google 登录", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c800350VLa.LIZ, R.color.TextReverse)), Integer.valueOf(R.drawable.__res_0x7f080772), Boolean.TRUE, "google", (AccountThirdPartyLoginDialog) aLambdaS544S0200000_19.l1);
            ((AccountThirdPartyLoginDialog) aLambdaS544S0200000_19.l1).u = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        if (((AccountThirdPartyLoginDialog) aLambdaS544S0200000_19.l1).h) {
            C800350VLa c800350VLa = (C800350VLa) aLambdaS544S0200000_19.l0;
            c800350VLa.LIZLLL("找回账号", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c800350VLa.LIZ, R.color.TextReverse)), Integer.valueOf(R.drawable.__res_0x7f0807be), Boolean.TRUE, "retrieve_account", (AccountThirdPartyLoginDialog) aLambdaS544S0200000_19.l1);
            ((AccountThirdPartyLoginDialog) aLambdaS544S0200000_19.l1).getClass();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【场景信息】");
        String base64Input = ((C790040UsB) aLambdaS544S0200000_19.l0).LIZ;
        Intrinsics.checkNotNullParameter(base64Input, "base64Input");
        sb.append(base64Input);
        sb.append(" pv：");
        C785530Uku c785530Uku = (C785530Uku) ((Ref.ObjectRef) aLambdaS544S0200000_19.l1).element;
        if (c785530Uku != null) {
            numValueOf = Integer.valueOf(c785530Uku.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        TrustedEnvViewModel trustedEnvViewModel = ((BaseTrustedEnvDialog) aLambdaS544S0200000_19.l1).e;
        TrustedEnvViewModel trustedEnvViewModel2 = null;
        if (trustedEnvViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trustedViewModel");
            trustedEnvViewModel = null;
        }
        trustedEnvViewModel.cl1();
        TrustedEnvViewModel trustedEnvViewModel3 = ((BaseTrustedEnvDialog) aLambdaS544S0200000_19.l1).e;
        if (trustedEnvViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trustedViewModel");
        } else {
            trustedEnvViewModel2 = trustedEnvViewModel3;
        }
        trustedEnvViewModel2.fl1((TrustedEnvFragmentConfig) aLambdaS544S0200000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        AccountLog.LIZJ("AccountIntegratedLoginUtils", "Fetched timed out after 1 second");
        AccountIntegratedMobUtils.LJI(0, false, true, true);
        AccountIntegratedMobUtils.LJIILJJIL(new C0VCP("IntegratedLoginMethod", "end", AccountIntegratedLoginUtils.LIZLLL, ((List) aLambdaS544S0200000_19.l1).size(), (Integer) null, 0, false, true));
        ((Function1) aLambdaS544S0200000_19.l0).invoke(CollectionsKt__CollectionsKt.emptyList());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        FeedDescFrameLayout feedDescFrameLayout = ((C19SL) aLambdaS544S0200000_19.l0).LJFF;
        ViewGroup.LayoutParams layoutParams = null;
        if (feedDescFrameLayout != null) {
            layoutParams = feedDescFrameLayout.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            MensaAsyncPresenter mensaAsyncPresenter = (MensaAsyncPresenter) aLambdaS544S0200000_19.l1;
            marginLayoutParams.width = ScreenUtils.getScreenWidth(mensaAsyncPresenter.getQContext().context()) - DimensUtilKt.dp2Px(mensaAsyncPresenter.getQContext().context(), 12.0f);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        if (LayoutParamsExtKt.LIZ(((C19SL) aLambdaS544S0200000_19.l0).LJFF) != 0) {
            LayoutParamsExtKt.setLayoutMarginEnd(((C19SL) aLambdaS544S0200000_19.l0).LJFF, 0);
        }
        ((MensaAsyncPresenter) aLambdaS544S0200000_19.l1).LJJLI("refresh_width");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        float fLIZIZ;
        Ref.FloatRef floatRef = (Ref.FloatRef) aLambdaS544S0200000_19.l1;
        if (FeedLargeScreenAdaption.LIZJ()) {
            float f = ((Ref.FloatRef) aLambdaS544S0200000_19.l1).element;
            int i = LargeScreenRightSizeHelper.LIZ;
            fLIZIZ = f * LargeScreenRightSizeHelper.LIZIZ(7, (Context) aLambdaS544S0200000_19.l0);
        } else {
            fLIZIZ = 55.0f;
        }
        floatRef.element = fLIZIZ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        FragmentActivity fragmentActivity;
        Context context = ((View) aLambdaS544S0200000_19.l1).getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (((LifecycleOwner) aLambdaS544S0200000_19.l0) != null && fragmentActivity != null) {
            PadFeedRightAreaSizeHelper.LIZIZ(fragmentActivity, (LifecycleOwner) aLambdaS544S0200000_19.l0, (View) aLambdaS544S0200000_19.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        MutableLiveData<Boolean> mutableLiveData;
        SocialIMViewModel socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(((AbstractC1081740e9B) aLambdaS544S0200000_19.l1).a, SocialIMViewModel.class, null);
        boolean z = false;
        if ((socialIMViewModel == null || (mutableLiveData = socialIMViewModel.a) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) && (((AbstractC1069140dor) aLambdaS544S0200000_19.l0) instanceof SocialFriendItemModel)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        Iterable iterable = (Iterable) ((Map.Entry) aLambdaS544S0200000_19.l0).getValue();
        C0VKO c0vko = (C0VKO) aLambdaS544S0200000_19.l1;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ((C0VKW) it.next()).LIZ(c0vko);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        Iterable iterable = (Iterable) ((Map.Entry) aLambdaS544S0200000_19.l0).getValue();
        C0VKO c0vko = (C0VKO) aLambdaS544S0200000_19.l1;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ((C0VKW) it.next()).LIZIZ(c0vko);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        AuthUIHelper authUIHelperRl1;
        AuthUIHelper authUIHelperRl12;
        C801500VPl c801500VPl = (C801500VPl) aLambdaS544S0200000_19.l0;
        if (c801500VPl != null) {
            AuthSwitchAccountDialog authSwitchAccountDialog = (AuthSwitchAccountDialog) aLambdaS544S0200000_19.l1;
            String strLJIIIZ = c801500VPl.LJIIIZ();
            authSwitchAccountDialog.dataProvider.getClass();
            if (Intrinsics.areEqual(strLJIIIZ, (Object) null)) {
                c801500VPl.LJIILJJIL = true;
                AuthLevelViewModel authLevelViewModel = authSwitchAccountDialog.authLevelViewModel;
                if (authLevelViewModel != null && (authUIHelperRl12 = authLevelViewModel.rl1()) != null) {
                    authUIHelperRl12.LJFF(c801500VPl);
                }
            } else {
                AuthLevelViewModel authLevelViewModel2 = authSwitchAccountDialog.authLevelViewModel;
                if (authLevelViewModel2 != null && (authUIHelperRl1 = authLevelViewModel2.rl1()) != null) {
                    authUIHelperRl1.LJ(c801500VPl);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        TeenHomePageFragment teenHomePageFragment = (TeenHomePageFragment) aLambdaS544S0200000_19.l1;
        View rootView = (View) aLambdaS544S0200000_19.l0;
        teenHomePageFragment.getClass();
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.z_p_res_0x7f0aaade);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            try {
                ImmersionBar immersionBarWith = ImmersionBar.with((TeenHomePageFragment) aLambdaS544S0200000_19.l1);
                immersionBarWith.statusBarView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                immersionBarWith.statusBarDarkFont(false);
                immersionBarWith.init();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.ho.ui.fra.TeenHomePageFragment$fitsStatusBarOverlap$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ArrayList arrayList = new ArrayList(((UserManager) aLambdaS544S0200000_19.l1).a);
        if (AccountLoginConsumeSettings.LJFF()) {
            AccountLoginConsumeSettings.LIZ.LIZ("user_manager_login", new ALambdaS544S0200000_19((List) arrayList, (List<? extends IAccountUserService.IAccountUserChangeListener>) aLambdaS544S0200000_19.l0, (User) 88));
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((IAccountUserService.IAccountUserChangeListener) it.next()).onUserLogin((User) aLambdaS544S0200000_19.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("视图树缓存命中");
        sb.append(((EvilStretchTree) aLambdaS544S0200000_19.l1).getNodeMap().size() - ((Ref.IntRef) aLambdaS544S0200000_19.l0).element);
        sb.append('/');
        sb.append(((EvilStretchTree) aLambdaS544S0200000_19.l1).getNodeMap().size());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        User userLIZIZ = ((UserManager) aLambdaS544S0200000_19.l1).LIZIZ();
        Iterator it = ((List) aLambdaS544S0200000_19.l0).iterator();
        while (it.hasNext()) {
            ((IAccountUserService.IAccountUserChangeListener) it.next()).onUserLogout(userLIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【场景识别】全页场景：");
        sb.append(((C790110UsI) aLambdaS544S0200000_19.l1).LIZ);
        sb.append(", 上屏场景：");
        C790200UsR c790200UsR = (C790200UsR) aLambdaS544S0200000_19.l0;
        if (c790200UsR != null) {
            str = c790200UsR.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, X.0VPl] */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        C801500VPl c801500VPl;
        Object next;
        MultiAccountsManagerActivity multiAccountsManagerActivity = (MultiAccountsManagerActivity) aLambdaS544S0200000_19.l1;
        C806850VeC c806850VeC = (C806850VeC) aLambdaS544S0200000_19.l0;
        multiAccountsManagerActivity.getClass();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = C806870VeE.LIZ(c806850VeC);
        Set<C801500VPl> setLIZ = multiAccountsManagerActivity.k.LIZ();
        String strLJIIIZ = null;
        if (setLIZ != null) {
            Iterator<T> it = setLIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C801500VPl) next).LJIIIZ(), ((C801500VPl) objectRef.element).LJIIIZ())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c801500VPl = (C801500VPl) next;
        } else {
            c801500VPl = null;
        }
        String strLJIIIZ2 = ((C801500VPl) objectRef.element).LJIIIZ();
        if (c801500VPl != null) {
            strLJIIIZ = c801500VPl.LJIIIZ();
        }
        if (Intrinsics.areEqual(strLJIIIZ2, strLJIIIZ)) {
            C801500VPl c801500VPl2 = (C801500VPl) objectRef.element;
            c801500VPl2.LJIILJJIL = true;
            AccountSwitcher accountSwitcher = AccountSwitcher.LIZ;
            ALambdaS595S0200000_19 aLambdaS595S0200000_19 = new ALambdaS595S0200000_19(multiAccountsManagerActivity, (MultiAccountsManagerActivity) objectRef, (Ref.ObjectRef<C801500VPl>) 5);
            accountSwitcher.getClass();
            AccountSwitcher.LJIILIIL(multiAccountsManagerActivity, c801500VPl2, aLambdaS595S0200000_19);
        } else {
            multiAccountsManagerActivity.k4((C801500VPl) objectRef.element);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        String strLIZJ;
        C0V9S c0v9s;
        C0V9R c0v9rLIZ;
        DmtDialog.Builder builder = new DmtDialog.Builder(((SmsLoginInputSmsPadDialog) aLambdaS544S0200000_19.l1).getActivity());
        Task task = (Task) aLambdaS544S0200000_19.l0;
        if (task != null && (c0v9s = (C0V9S) task.getResult()) != null && (c0v9rLIZ = c0v9s.LIZ()) != null) {
            strLIZJ = c0v9rLIZ.LIZJ();
        } else {
            strLIZJ = null;
        }
        builder.setMessage(strLIZJ);
        builder.setNegativeButton(R.string.__res_0x7f1108d8, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(R.string.__res_0x7f1154b9, new ACListenerS546S0100000_19((SmsLoginInputSmsPadDialog) aLambdaS544S0200000_19.l1, 26));
        builder.create().showDmtDialog();
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", ((SmsLoginInputSmsPadDialog) aLambdaS544S0200000_19.l1).getEnterFrom());
        c793650Uy0.LJFF("enter_method", ((SmsLoginInputSmsPadDialog) aLambdaS544S0200000_19.l1).getEnterMethod());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sms_waiting_popup", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputSmsPadDialog", "com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputSmsPadDialog$checkPhoneNumberState$1$1", "invoke", "()V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS544S0200000_19 aLambdaS544S0200000_19) throws JSONException {
        FragmentActivity activity = ((CreateSubAccountFragment) aLambdaS544S0200000_19.l1).getActivity();
        Intrinsics.checkNotNull(activity);
        final Function1 function1 = (Function1) aLambdaS544S0200000_19.l0;
        final CreateSubAccountFragment createSubAccountFragment = (CreateSubAccountFragment) aLambdaS544S0200000_19.l1;
        C0VI9 c0vi9 = new C0VI9() { // from class: X.0V2c
            @Override // X.C0VI9
            public final void LIZ(Bundle bundle) {
                String string;
                if (bundle == null || (string = bundle.getString("verify_ticket")) == null) {
                    string = "";
                }
                function1.invoke(string);
                String str = createSubAccountFragment.M;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("modify ticket is ");
                sb.append(string);
                AccountLog.LIZJ(str, StringBuilderCache.release(sb));
            }

            @Override // X.C0VI9
            public final void LIZIZ(Bundle bundle, String str) {
                function1.invoke("");
            }
        };
        Bundle bundle = new Bundle();
        CreateSubAccountFragment createSubAccountFragment2 = (CreateSubAccountFragment) aLambdaS544S0200000_19.l1;
        bundle.putString("enter_from", createSubAccountFragment2.getEnterFrom());
        bundle.putString("enter_method", createSubAccountFragment2.getEnterMethod());
        bundle.putString("verify_scene", "altaccount");
        AccountProxyService.get().verificationService().LIZ(new C0VI8(activity, "current_mobile_sms", null, false, null, c0vi9, bundle));
        C795760V3j c795760V3j = ((CreateSubAccountFragment) aLambdaS544S0200000_19.l1).Q;
        if (c795760V3j.LIZLLL) {
            c795760V3j.LIZJ.put("result", "fail");
        }
        ((CreateSubAccountFragment) aLambdaS544S0200000_19.l1).Q.LIZLLL("create_sub_account_safe_verify");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024 A[PHI: r3
      0x0024: PHI (r3v4 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:12:0x0022, B:10:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c A[PHI: r3
      0x002c: PHI (r3v3 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String) binds: [B:12:0x0022, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002f A[PHI: r2 r3
      0x002f: PHI (r2v0 java.lang.String) = (r2v2 java.lang.String), (r2v3 java.lang.String) binds: [B:16:0x002d, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x002f: PHI (r3v1 java.lang.String) = (r3v3 java.lang.String), (r3v4 java.lang.String) binds: [B:16:0x002d, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$50(kotlin.jvm.internal.ALambdaS544S0200000_19 r7) {
        /*
            java.lang.Object r6 = r7.l1
            X.0W5v r6 = (X.C821880W5v) r6
            java.lang.Object r1 = r7.l0
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            boolean r0 = r6.c
            if (r0 == 0) goto L57
            r5 = 0
            if (r1 == 0) goto L5a
            java.lang.String r0 = "params"
            org.json.JSONObject r1 = r1.optJSONObject(r0)
        L15:
            java.lang.String r4 = ""
            if (r1 == 0) goto L21
            java.lang.String r0 = "title"
            java.lang.String r3 = r1.optString(r0)
            if (r3 != 0) goto L24
        L21:
            r3 = r4
            if (r1 == 0) goto L2c
        L24:
            java.lang.String r0 = "content"
            java.lang.String r2 = r1.optString(r0)
            if (r2 != 0) goto L2f
        L2c:
            r2 = r4
            if (r1 == 0) goto L38
        L2f:
            java.lang.String r0 = "confirmText"
            java.lang.String r0 = r1.optString(r0)
            if (r0 == 0) goto L38
            r4 = r0
        L38:
            android.content.Context r0 = r6.getContext()
            if (r0 == 0) goto L57
            com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder r1 = new com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder
            r1.<init>(r0)
            r1.setTitle(r3)
            r1.setMessage(r2)
            r1.setPositiveButton(r4, r5)
            r0 = 0
            r1.setCancelable(r0)
            com.bytedance.ies.dmt.ui.dialog.DmtDialog r0 = r1.create()
            r0.showDmtDialog()
        L57:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5a:
            r1 = r5
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS544S0200000_19.invoke$50(kotlin.jvm.internal.ALambdaS544S0200000_19):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024 A[PHI: r3
      0x0024: PHI (r3v4 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:12:0x0022, B:10:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c A[PHI: r3
      0x002c: PHI (r3v3 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String) binds: [B:12:0x0022, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002f A[PHI: r2 r3
      0x002f: PHI (r2v0 java.lang.String) = (r2v2 java.lang.String), (r2v3 java.lang.String) binds: [B:16:0x002d, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x002f: PHI (r3v1 java.lang.String) = (r3v3 java.lang.String), (r3v4 java.lang.String) binds: [B:16:0x002d, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$51(kotlin.jvm.internal.ALambdaS544S0200000_19 r7) {
        /*
            java.lang.Object r6 = r7.l1
            X.0W5t r6 = (X.C821860W5t) r6
            java.lang.Object r1 = r7.l0
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            boolean r0 = r6.b
            if (r0 == 0) goto L55
            r5 = 0
            if (r1 == 0) goto L58
            java.lang.String r0 = "params"
            org.json.JSONObject r1 = r1.optJSONObject(r0)
        L15:
            java.lang.String r4 = ""
            if (r1 == 0) goto L21
            java.lang.String r0 = "title"
            java.lang.String r3 = r1.optString(r0)
            if (r3 != 0) goto L24
        L21:
            r3 = r4
            if (r1 == 0) goto L2c
        L24:
            java.lang.String r0 = "content"
            java.lang.String r2 = r1.optString(r0)
            if (r2 != 0) goto L2f
        L2c:
            r2 = r4
            if (r1 == 0) goto L38
        L2f:
            java.lang.String r0 = "confirmText"
            java.lang.String r0 = r1.optString(r0)
            if (r0 == 0) goto L38
            r4 = r0
        L38:
            com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder r1 = new com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder
            android.content.Context r0 = r6.getActContext()
            r1.<init>(r0)
            r1.setTitle(r3)
            r1.setMessage(r2)
            r1.setPositiveButton(r4, r5)
            r0 = 0
            r1.setCancelable(r0)
            com.bytedance.ies.dmt.ui.dialog.DmtDialog r0 = r1.create()
            r0.showDmtDialog()
        L55:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L58:
            r1 = r5
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS544S0200000_19.invoke$51(kotlin.jvm.internal.ALambdaS544S0200000_19):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        View root = (View) aLambdaS544S0200000_19.l0;
        FeedRightMenu type = (FeedRightMenu) aLambdaS544S0200000_19.l1;
        C814380VqL c814380VqL = FeedRightAreaSizeHelper.LIZ;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC807110Vec interfaceC807110Vec = (InterfaceC807110Vec) ((Map) FeedRightAreaSizeHelper.LIZIZ.getValue()).get(type);
        if (interfaceC807110Vec != null) {
            interfaceC807110Vec.LIZ(root);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error type ");
            sb.append(type);
            sb.append(" view ");
            sb.append(root);
            String message = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(message, "message");
            CrashlyticsWrapper.log("FeedRightAreaSizeHelper", message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        C807040VeV c807040VeV = C807040VeV.LIZ;
        FeedRightMenu feedRightMenu = (FeedRightMenu) aLambdaS544S0200000_19.l1;
        c807040VeV.getClass();
        InterfaceC792940Uwr interfaceC792940Uwr = (InterfaceC792940Uwr) ((LinkedHashMap) C807040VeV.LIZIZ).get(feedRightMenu);
        if (interfaceC792940Uwr != null) {
            interfaceC792940Uwr.LIZ((View) aLambdaS544S0200000_19.l0);
        }
        View feedRoot = (View) aLambdaS544S0200000_19.l0;
        Map<FeedRightMenu, C0V39> map = FeedRightMenuEnlargeHelper.LIZ;
        Intrinsics.checkNotNullParameter(feedRoot, "feedRoot");
        if (FeedAvatarAreaEnlargeOpt.LIZ() > 0) {
            Iterator<Map.Entry<FeedRightMenu, C0V39>> it = FeedRightMenuEnlargeHelper.LIZ.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().LIZ(feedRoot);
            }
        }
        FeedRightMenuEnlargeHelper.LIZ((View) aLambdaS544S0200000_19.l0, (FeedRightMenu) aLambdaS544S0200000_19.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((FeedBottomArticleAnchorPresenter) aLambdaS544S0200000_19.l1).getQuery().LJIIJ(R.id.f_a).LJJIJLIJ(0);
        ConstraintSet constraintSet = new ConstraintSet();
        View view = (View) aLambdaS544S0200000_19.l0;
        if (view instanceof ConstraintLayout) {
            constraintSet.clone((ConstraintLayout) view);
            constraintSet.connect(R.id.z0q, 7, R.id.f_a, 6, DuxUnitExtensionKt.dp2px(16));
            constraintSet.applyTo((ConstraintLayout) ((View) aLambdaS544S0200000_19.l0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        ((ChoreographerFrameCallbackC786240Um3) aLambdaS544S0200000_19.l1).getClass();
        C786140Ult c786140Ult = (C786140Ult) aLambdaS544S0200000_19.l0;
        if (ProcessUtils.isMainProcess(c786140Ult.LIZ)) {
            CpuMonitor cpuMonitor = CpuMonitor.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PadCpuReceiver-");
            sb.append(c786140Ult.LIZIZ);
            String scene = StringBuilderCache.release(sb);
            cpuMonitor.getClass();
            Intrinsics.checkNotNullParameter(scene, "scene");
            if (CpuMonitor.LIZIZ > 0) {
                CpuMonitor.LJFF.offer(new C786190Uly(2, new C786160Ulv(0L, null, scene)));
            }
            QmiHandler.removeCallbacksAndMessages2((Handler) ExtensionsKt.LIZIZ.getValue(), ExtensionsKt.LIZ("PadCpuReceiver").LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        try {
            TeenAmeBaseFragment teenAmeBaseFragment = (TeenAmeBaseFragment) aLambdaS544S0200000_19.l1;
            View rootView = (View) aLambdaS544S0200000_19.l0;
            teenAmeBaseFragment.getClass();
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.z_p_res_0x7f0aaade);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ImmersionBar immersionBarWith = ImmersionBar.with((TeenAmeBaseFragment) aLambdaS544S0200000_19.l1);
                immersionBarWith.statusBarView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                if (!TiktokSkinHelper.isNightMode()) {
                    immersionBarWith.statusBarDarkFont(true);
                }
                immersionBarWith.init();
            } else {
                TeenAmeBaseFragment teenAmeBaseFragment2 = (TeenAmeBaseFragment) aLambdaS544S0200000_19.l1;
                View rootView2 = (View) aLambdaS544S0200000_19.l0;
                teenAmeBaseFragment2.getClass();
                Intrinsics.checkNotNullParameter(rootView2, "rootView");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.z_3_res_0x7f0aaaec);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    ImmersionBar immersionBarWith2 = ImmersionBar.with((TeenAmeBaseFragment) aLambdaS544S0200000_19.l1);
                    immersionBarWith2.titleBar(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    if (!TiktokSkinHelper.isNightMode()) {
                        immersionBarWith2.statusBarDarkFont(true);
                    }
                    immersionBarWith2.init();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.com.ba.TeenAmeBaseFragment$fitsStatusBarOverlap$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "fitsStatusBarOverlap");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        for (IAccountUserService.IAccountUserChangeListener iAccountUserChangeListener : (List) aLambdaS544S0200000_19.l0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            iAccountUserChangeListener.onUserLogin((User) aLambdaS544S0200000_19.l1);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 > 10) {
                AccountLoginConsumeSettings accountLoginConsumeSettings = AccountLoginConsumeSettings.LIZ;
                String listenerTag = iAccountUserChangeListener.getListenerTag();
                Intrinsics.checkNotNullExpressionValue(listenerTag, "getListenerTag(...)");
                accountLoginConsumeSettings.getClass();
                AccountLoginConsumeSettings.LIZLLL(jCurrentTimeMillis2, "user_manager_login_listener", listenerTag, "");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$91(kotlin.jvm.internal.ALambdaS544S0200000_19 r9) {
        /*
            java.lang.Object r0 = r9.l0
            java.util.List r0 = (java.util.List) r0
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r8 = r0.iterator()
        Ld:
            boolean r0 = r8.hasNext()
            java.lang.String r6 = "getListenerTag(...)"
            if (r0 == 0) goto L4e
            java.lang.Object r5 = r8.next()
            r4 = r5
            com.ss.android.ugc.aweme.account.service.IAccountUserService$IAccountUserChangeListener r4 = (com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener) r4
            com.ss.android.ugc.aweme.account.model.AccountListenerParam r0 = r4.getListenerParam()
            com.ss.android.ugc.aweme.account.model.AccountListenerWorkType r0 = r0.LIZ
            com.ss.android.ugc.aweme.account.model.AccountListenerWorkType r3 = com.ss.android.ugc.aweme.account.model.AccountListenerWorkType.DURING_LOGIN_MAIN_THREAD
            if (r0 != r3) goto L3b
            java.lang.String r2 = r4.getListenerTag()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r6)
            com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager$Type r1 = com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager.Type.USER
            com.ss.android.ugc.aweme.account.model.AccountListenerParam r0 = r4.getListenerParam()
            com.ss.android.ugc.aweme.account.model.AccountListenerWorkType r0 = r0.LIZ
            boolean r0 = com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager.LIZIZ(r2, r1, r0)
            if (r0 != 0) goto L4a
        L3b:
            java.lang.String r1 = r4.getListenerTag()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)
            com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager$Type r0 = com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager.Type.USER
            boolean r0 = com.ss.android.ugc.aweme.account.experiment.AccountListenerTypeManager.LIZ(r1, r0, r3)
            if (r0 == 0) goto Ld
        L4a:
            r7.add(r5)
            goto Ld
        L4e:
            java.lang.Object r5 = r9.l1
            com.ss.android.ugc.aweme.profile.model.User r5 = (com.ss.android.ugc.aweme.profile.model.User) r5
            java.util.Iterator r4 = r7.iterator()
        L56:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r1 = r4.next()
            com.ss.android.ugc.aweme.account.service.IAccountUserService$IAccountUserChangeListener r1 = (com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener) r1
            com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings r0 = com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings.LIZ
            java.lang.String r3 = r1.getListenerTag()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r6)
            kotlin.jvm.internal.ALambdaS544S0200000_19 r2 = new kotlin.jvm.internal.ALambdaS544S0200000_19
            r0 = 90
            r2.<init>(r1, r5, r0)
            java.lang.String r1 = "user_manager_login_listener"
            java.lang.String r0 = "DURING_LOGIN_MAIN_THREAD"
            com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings.LIZIZ(r1, r3, r0, r2)
            goto L56
        L7a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS544S0200000_19.invoke$91(kotlin.jvm.internal.ALambdaS544S0200000_19):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        if (((VideoPendantCircleStyle) aLambdaS544S0200000_19.l0) == VideoPendantCircleStyle.NORMAL) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS544S0200000_19.l1).c, R.id.i30);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS544S0200000_19.l1).c, R.id.i3z);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS544S0200000_19.l1).c, R.id.i30);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS544S0200000_19.l1).c, R.id.i3z);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        String string;
        EmailOneKeyForceBindFragment emailOneKeyForceBindFragment = (EmailOneKeyForceBindFragment) aLambdaS544S0200000_19.l1;
        emailOneKeyForceBindFragment.getClass();
        String enterFrom = emailOneKeyForceBindFragment.getEnterFrom();
        HashMap map = new HashMap();
        map.put("platform", emailOneKeyForceBindFragment.Q.getValue());
        map.put("enter_method", emailOneKeyForceBindFragment.getEnterMethod());
        map.put("risk_verify", ProfileManager.VERSION);
        Bundle arguments = emailOneKeyForceBindFragment.getArguments();
        if (arguments == null || (string = arguments.getString("email", "")) == null) {
            string = "";
        }
        map.put("mail_platform", C0V58.LIZ(string));
        AccountMobHelper.LJII(enterFrom, LiveAudienceAvatarConfig.DEFAULT, "oneclick_bind", LiveAudienceAvatarConfig.DEFAULT, "change_new_bind", map);
        if (((Number) ((EmailOneKeyForceBindFragment) aLambdaS544S0200000_19.l1).S.getValue()).intValue() == 2138) {
            String string2 = ((Bundle) aLambdaS544S0200000_19.l0).getString("not_login_ticket");
            if (string2 == null) {
                string2 = "";
            }
            String string3 = ((Bundle) aLambdaS544S0200000_19.l0).getString("verify_ticket");
            if (string3 == null) {
                string3 = "";
            }
            String string4 = ((Bundle) aLambdaS544S0200000_19.l0).getString("profile_key");
            if (string4 == null) {
                string4 = "";
            }
            EmailOneKeyForceBindFragment emailOneKeyForceBindFragment2 = (EmailOneKeyForceBindFragment) aLambdaS544S0200000_19.l1;
            Bundle bundle = (Bundle) aLambdaS544S0200000_19.l0;
            ((Number) emailOneKeyForceBindFragment2.S.getValue()).intValue();
            if (emailOneKeyForceBindFragment2.M != null) {
                C0X1W.LIZJ(emailOneKeyForceBindFragment2.T);
                String str = (String) emailOneKeyForceBindFragment2.Q.getValue();
                Intrinsics.checkNotNullExpressionValue(str, "<get-mobPlatform>(...)");
                String string5 = bundle.getString("email", "");
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                String string6 = bundle.getString("password", "");
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                NetworkHelper.LJIIIIZZ(new C794870Uzy(emailOneKeyForceBindFragment2, str, string4, string2, string3, string5, string6, new ALambdaS890S0100000_6(emailOneKeyForceBindFragment2, 667), new ALambdaS850S0100000_19(emailOneKeyForceBindFragment2, 236)));
            } else {
                emailOneKeyForceBindFragment2.fW(false);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$44(kotlin.jvm.internal.ALambdaS544S0200000_19 r10) {
        /*
            long r0 = X.C0VLU.LIZ()
            X.C0VMS.LIZLLL(r0)
            java.lang.Object r6 = r10.l0
            android.os.Bundle r6 = (android.os.Bundle) r6
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "run after login"
            java.lang.String r9 = "LoginSuccessUtils"
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r9, r0)
            java.lang.String r8 = "auth_transition_state"
            r7 = 0
            r6.putInt(r8, r7)
            java.lang.String r0 = "previous_uid"
            java.lang.String r2 = r6.getString(r0)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r1 = r0.getCurUserId()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r5 = r0.isNullUid(r2)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r4 = r0.isNullUid(r1)
            r3 = -1
            int r2 = r6.getInt(r8, r3)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "auth_transition_state: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r9, r0)
            r1 = 1
            if (r2 == r3) goto L79
            int r7 = r6.getInt(r8)
        L5a:
            if (r7 != 0) goto L63
            com.ss.android.ugc.aweme.login.ILoginUtilsService r0 = com.ss.android.ugc.aweme.login.LoginUtilsServiceImpl.LJ()
            r0.LIZ(r6)
        L63:
            com.ss.android.ugc.aweme.account.service.ILoginService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.loginService()
            r0.LJJIJIIJI(r1)
            java.util.List<X.0VL1> r0 = X.C0VIY.LIZ
            X.C800340VKz.LIZIZ(r6)
            java.lang.Object r0 = r10.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L79:
            if (r5 == 0) goto L7e
            if (r4 != 0) goto L82
            goto L5a
        L7e:
            if (r4 != 0) goto L82
            r7 = 1
            goto L5a
        L82:
            r7 = 2
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS544S0200000_19.invoke$44(kotlin.jvm.internal.ALambdaS544S0200000_19):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        String str;
        View viewLJJIJL = ((C946620adF) aLambdaS544S0200000_19.l1).getQuery().LJIIJ(R.id.zzj).LJJIJL();
        TextView textView = (TextView) ((C946620adF) aLambdaS544S0200000_19.l1).getQuery().LJIIJ(R.id.zzl).LJJIJL();
        TextView textView2 = (TextView) ((C946620adF) aLambdaS544S0200000_19.l1).getQuery().LJIIJ(R.id.zzm).LJJIJL();
        View viewLJJIJL2 = ((C946620adF) aLambdaS544S0200000_19.l1).getQuery().LJIIJ(R.id.zzk).LJJIJL();
        if (StringUtilsKt.isNonNullOrEmpty(((CommerceLabelStruct) aLambdaS544S0200000_19.l0).labelHeader)) {
            if (textView != null) {
                textView.setText(((CommerceLabelStruct) aLambdaS544S0200000_19.l0).labelHeader);
                textView.setVisibility(0);
            }
        } else if (textView != null) {
            textView.setVisibility(8);
        }
        if (StringUtilsKt.isNonNullOrEmpty(((CommerceLabelStruct) aLambdaS544S0200000_19.l0).labelText)) {
            if (textView2 != null) {
                textView2.setText(((CommerceLabelStruct) aLambdaS544S0200000_19.l0).labelText);
                textView2.setVisibility(0);
            }
        } else if (textView2 != null) {
            textView2.setVisibility(8);
        }
        String str2 = ((CommerceLabelStruct) aLambdaS544S0200000_19.l0).labelHeader;
        if (str2 != null && str2.length() != 0 && (str = ((CommerceLabelStruct) aLambdaS544S0200000_19.l0).labelText) != null && str.length() != 0) {
            if (viewLJJIJL2 != null) {
                viewLJJIJL2.setVisibility(0);
            }
        } else if (viewLJJIJL2 != null) {
            viewLJJIJL2.setVisibility(8);
        }
        if (viewLJJIJL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIJL, new ACListenerS35S0200000_22((CommerceLabelStruct) aLambdaS544S0200000_19.l0, (C946620adF) aLambdaS544S0200000_19.l1, 25));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        Object objCreateFailure;
        ViewGroup viewGroup;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        MensaCommonHelper mensaCommonHelper = MensaCommonHelper.LIZ;
        QContext qContext = ((MensaAsyncPresenter) aLambdaS544S0200000_19.l1).getQContext();
        mensaCommonHelper.getClass();
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        try {
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(qContext.getUiManager().rootView(), R.id._0i2_res_0x7f0aacd2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.men1.ext.men4", "isdes1tis", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        View view = (View) objCreateFailure;
        if ((view == null || !view.isShown()) && (viewGroup = ((C19SL) aLambdaS544S0200000_19.l0).LJI) != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                if (viewGroup.getTag(R.id.er0) == null) {
                    viewGroup.setTag(R.id.er0, Integer.valueOf(marginLayoutParams.bottomMargin));
                }
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$80(kotlin.jvm.internal.ALambdaS544S0200000_19 r8) {
        /*
            java.lang.Object r1 = r8.l0
            java.util.List r1 = (java.util.List) r1
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r6.<init>(r0)
            java.util.Iterator r7 = r1.iterator()
        L13:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r5 = r7.next()
            X.0VPl r5 = (X.C801500VPl) r5
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.openplatform.ui.SwitchAccountDataProvider.Cache.LIZ
            java.lang.String r3 = r5.LJII()
            if (r3 == 0) goto L6c
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.openplatform.ui.SwitchAccountDataProvider.Cache.LIZ     // Catch: java.lang.Exception -> L59
            java.lang.Object r2 = r0.getValue()     // Catch: java.lang.Exception -> L59
            com.bytedance.keva.Keva r2 = (com.bytedance.keva.Keva) r2     // Catch: java.lang.Exception -> L59
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L59
            java.lang.String r0 = "user_info_data_cache_"
            r1.append(r0)     // Catch: java.lang.Exception -> L59
            r1.append(r3)     // Catch: java.lang.Exception -> L59
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L59
            java.lang.String r0 = ""
            java.lang.String r1 = r2.getString(r1, r0)     // Catch: java.lang.Exception -> L59
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Exception -> L59
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)     // Catch: java.lang.Exception -> L59
            if (r0 != 0) goto L6c
            java.lang.Class<com.ss.android.ugc.aweme.openplatform.entity.SwitchUserInfo> r0 = com.ss.android.ugc.aweme.openplatform.entity.SwitchUserInfo.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Exception -> L59
            com.ss.android.ugc.aweme.openplatform.entity.SwitchUserInfo r0 = (com.ss.android.ugc.aweme.openplatform.entity.SwitchUserInfo) r0     // Catch: java.lang.Exception -> L59
            if (r0 != 0) goto L75
            goto L6c
        L59:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.o.ui.swi2"
            java.lang.String r0 = "gca"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "AUTH_SwitchAccountDataProvider"
            java.lang.String r0 = "fail to get cache"
            X.C535900KtF.LIZJ(r1, r0, r4)
        L6c:
            X.0Vip r0 = com.ss.android.ugc.aweme.openplatform.entity.SwitchUserInfo.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.openplatform.entity.SwitchUserInfo r0 = X.C809720Vip.LIZ(r5)
        L75:
            r6.add(r0)
            goto L13
        L79:
            java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r6)
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.openplatform.ui.SwitchAccountDataProvider r0 = (com.ss.android.ugc.aweme.openplatform.ui.SwitchAccountDataProvider) r0
            r0.LIZ(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS544S0200000_19.invoke$80(kotlin.jvm.internal.ALambdaS544S0200000_19):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        if (((C811380VlV) aLambdaS544S0200000_19.l0).LIZLLL) {
            final EcomPendantExtendPresenter ecomPendantExtendPresenter = (EcomPendantExtendPresenter) aLambdaS544S0200000_19.l1;
            ecomPendantExtendPresenter.W().setVisibility(0);
            if (ecomPendantExtendPresenter.X().getStayOnRight()) {
                ecomPendantExtendPresenter.W().setAnimation("saoguang_right.json");
            } else {
                ecomPendantExtendPresenter.W().setAnimation("saoguang.json");
            }
            ecomPendantExtendPresenter.W().addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0VlZ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ecomPendantExtendPresenter.W().setVisibility(0);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ecomPendantExtendPresenter.W().removeAnimatorListener(this);
                    ecomPendantExtendPresenter.W().setVisibility(8);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ecomPendantExtendPresenter.W().removeAnimatorListener(this);
                    ecomPendantExtendPresenter.W().setVisibility(8);
                }
            });
            ecomPendantExtendPresenter.W().playAnimation();
        }
        EcomPendantExtendPresenter ecomPendantExtendPresenter2 = (EcomPendantExtendPresenter) aLambdaS544S0200000_19.l1;
        long millis = TimeUnit.SECONDS.toMillis(((C811380VlV) aLambdaS544S0200000_19.l0).LIZJ);
        ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19((EcomPendantExtendPresenter) aLambdaS544S0200000_19.l1, 594);
        ecomPendantExtendPresenter2.getClass();
        Observable.timer(millis, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS888S0100000_4(aLambdaS850S0100000_19, (Function0<Unit>) 805), 230), new AConsumerS106S0100000_19((Function1) EcomPendantExtendPresenter$doWithDelay$d$2.INSTANCE, 230));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        Integer numValueOf;
        boolean z = true;
        if (((BaseLoginMethod) aLambdaS544S0200000_19.l0).getLastIsReliableLogin() == 1) {
            ((TrustedEnvViewModel) aLambdaS544S0200000_19.l1).Yk1(Step.PHONE_SMS_LOGIN.getValue(), true, 1);
            TrustedEnvViewModel trustedEnvViewModel = (TrustedEnvViewModel) aLambdaS544S0200000_19.l1;
            if (trustedEnvViewModel.h) {
                BaseAccountFlowFragment baseAccountFlowFragment = trustedEnvViewModel.b;
                if (baseAccountFlowFragment == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                    baseAccountFlowFragment = null;
                }
                BaseAccountFlowFragment baseAccountFlowFragment2 = ((TrustedEnvViewModel) aLambdaS544S0200000_19.l1).b;
                if (baseAccountFlowFragment2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                    baseAccountFlowFragment2 = null;
                }
                String string = baseAccountFlowFragment2.getString(R.string.__res_0x7f1101c4);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                baseAccountFlowFragment.showErrorToast(string);
            }
        } else if (((BaseLoginMethod) aLambdaS544S0200000_19.l0) instanceof TPLoginMethod) {
            ThirdPartyClickListener thirdPartyClickListener = (ThirdPartyClickListener) ((TrustedEnvViewModel) aLambdaS544S0200000_19.l1).i.getValue();
            String platform = ((TPLoginMethod) ((BaseLoginMethod) aLambdaS544S0200000_19.l0)).getPlatform();
            thirdPartyClickListener.getClass();
            Intrinsics.checkNotNullParameter(platform, "platform");
            if (!thirdPartyClickListener.LJFF(platform)) {
                ((TrustedEnvViewModel) aLambdaS544S0200000_19.l1).Yk1(Step.PHONE_SMS_LOGIN.getValue(), false, 1);
            } else {
                ThirdPartyClickListener.LJ(thirdPartyClickListener.LJ);
                thirdPartyClickListener.LIZLLL.LIZ(platform);
                String strLIZJ = C0VHK.LIZJ(((TPLoginMethod) ((BaseLoginMethod) aLambdaS544S0200000_19.l0)).getPlatform());
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                BaseAccountFlowFragment baseAccountFlowFragment3 = ((TrustedEnvViewModel) aLambdaS544S0200000_19.l1).b;
                if (baseAccountFlowFragment3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                    baseAccountFlowFragment3 = null;
                }
                baseAccountFlowFragment3.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", "trustdevice_one_click"), TuplesKt.to(strLIZJ.concat("_is_show"), ProfileManager.VERSION)));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvViewModel", "com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvViewModel$onInterceptError$originLogic$1", "invoke", "()V", "0");
                C793650Uy0 c793650Uy02 = new C793650Uy0();
                BaseAccountFlowFragment baseAccountFlowFragment4 = ((TrustedEnvViewModel) aLambdaS544S0200000_19.l1).b;
                if (baseAccountFlowFragment4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                    baseAccountFlowFragment4 = null;
                }
                baseAccountFlowFragment4.appendCommonParams(c793650Uy02, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "trustdevice_one_click"), TuplesKt.to("platform", strLIZJ), TuplesKt.to("is_intermediate_process", ProfileManager.VERSION)));
                Map<String, String> map = c793650Uy02.LIZ;
                Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                AccountMobHelper.LJIILIIL(map);
            }
        } else {
            Bundle bundle = ((TrustedEnvViewModel) aLambdaS544S0200000_19.l1).a;
            if (bundle != null) {
                numValueOf = Integer.valueOf(bundle.getInt("current_show_page", Step.ONE_KEY_LOGIN.getValue()));
            } else {
                numValueOf = null;
            }
            Intrinsics.checkNotNull(numValueOf);
            int iIntValue = numValueOf.intValue();
            BaseAccountFlowFragment baseAccountFlowFragment5 = ((TrustedEnvViewModel) aLambdaS544S0200000_19.l1).b;
            if (baseAccountFlowFragment5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                baseAccountFlowFragment5 = null;
            }
            if (iIntValue == baseAccountFlowFragment5.EV().getValue()) {
                iIntValue = Step.ONE_KEY_LOGIN.getValue();
            }
            TrustedEnvViewModel trustedEnvViewModel2 = (TrustedEnvViewModel) aLambdaS544S0200000_19.l1;
            if (((BaseLoginMethod) aLambdaS544S0200000_19.l0).getLoginMethodName() == LoginMethodName.PHONE_SMS) {
                z = false;
            }
            trustedEnvViewModel2.Yk1(iIntValue, z, 1);
            TrustedEnvViewModel trustedEnvViewModel3 = (TrustedEnvViewModel) aLambdaS544S0200000_19.l1;
            if (trustedEnvViewModel3.h) {
                BaseAccountFlowFragment baseAccountFlowFragment6 = trustedEnvViewModel3.b;
                if (baseAccountFlowFragment6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                    baseAccountFlowFragment6 = null;
                }
                BaseAccountFlowFragment baseAccountFlowFragment7 = ((TrustedEnvViewModel) aLambdaS544S0200000_19.l1).b;
                if (baseAccountFlowFragment7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mFragment");
                    baseAccountFlowFragment7 = null;
                }
                String string2 = baseAccountFlowFragment7.getString(R.string.__res_0x7f1101c4);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                baseAccountFlowFragment6.showErrorToast(string2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        VideoAbstract videoAbstract;
        List<VideoAbstractSections> sections;
        VideoAbstractSections videoAbstractSections;
        float fMeasureText;
        int iRoundToInt;
        Drawable drawable;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        Aweme awemeLJJIJLIJ = ((C809520ViV) aLambdaS544S0200000_19.l1).LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (videoAbstract = awemeLJJIJLIJ.videoAbstract) != null && (sections = videoAbstract.getSections()) != null && (videoAbstractSections = sections.get(0)) != null) {
            C809520ViV c809520ViV = (C809520ViV) aLambdaS544S0200000_19.l1;
            c809520ViV.q = c809520ViV.getQContext().context();
            ((C809520ViV) aLambdaS544S0200000_19.l1).z = C791500UuX.LIZ.LIZIZ();
            C809520ViV c809520ViV2 = (C809520ViV) aLambdaS544S0200000_19.l1;
            TextView textView = (TextView) c809520ViV2.getQuery().LJIIJ(R.id._3jj_res_0x7f0abfdb).LJJIJL();
            if (textView != null) {
                c809520ViV2.A = textView;
                C809520ViV c809520ViV3 = (C809520ViV) aLambdaS544S0200000_19.l1;
                ImageView imageView = (ImageView) c809520ViV3.getQuery().LJIIJ(R.id.ntj).LJJIJL();
                if (imageView != null) {
                    c809520ViV3.B = imageView;
                    C809520ViV c809520ViV4 = (C809520ViV) aLambdaS544S0200000_19.l1;
                    ImageView imageView2 = (ImageView) c809520ViV4.getQuery().LJIIJ(R.id.ntk).LJJIJL();
                    if (imageView2 != null) {
                        c809520ViV4.C = imageView2;
                        if (((C809520ViV) aLambdaS544S0200000_19.l1).getQuery().LJIIJ(R.id._4b0_res_0x7f0ac4f8).LJJIJL() != null) {
                            C809520ViV c809520ViV5 = (C809520ViV) aLambdaS544S0200000_19.l1;
                            c809520ViV5.getClass();
                            String strRelease = "";
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                            String title = videoAbstractSections.getTitle();
                            String contentText = videoAbstractSections.getContentText();
                            int i = 1;
                            if (title != null && title.length() != 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("");
                                sb.append(StringsKt__StringsJVMKt.replace$default(title, "\n", " ", false, 4, (Object) null));
                                strRelease = StringBuilderCache.release(sb);
                                if (contentText != null && contentText.length() != 0) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strRelease);
                                    sb2.append((char) 65292);
                                    sb2.append(StringsKt__StringsJVMKt.replace$default(contentText, "\n", " ", false, 4, (Object) null));
                                    strRelease = StringBuilderCache.release(sb2);
                                }
                            } else if (contentText != null && contentText.length() != 0) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("");
                                sb3.append(StringsKt__StringsJVMKt.replace$default(contentText, "\n", " ", false, 4, (Object) null));
                                strRelease = StringBuilderCache.release(sb3);
                            }
                            spannableStringBuilder.append((CharSequence) strRelease);
                            float f = 18;
                            spannableStringBuilder.setSpan(new LeadingMarginSpan.Standard(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0), 0, 1, 33);
                            int screenWidth = UIUtils.getScreenWidth(c809520ViV5.q) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 125, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            TextView textView2 = c809520ViV5.A;
                            if (textView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("textView");
                                textView2 = null;
                            }
                            TextView textView3 = c809520ViV5.A;
                            if (textView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("textView");
                                textView3 = null;
                            }
                            TextPaint paint = textView3.getPaint();
                            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                            StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, paint, screenWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            if (staticLayout.getLineCount() <= c809520ViV5.z) {
                                c809520ViV5.z = staticLayout.getLineCount();
                            } else {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                int i2 = c809520ViV5.z;
                                int i3 = 0;
                                while (i3 < i2) {
                                    if (i3 == c809520ViV5.z - i) {
                                        if (i3 == 0) {
                                            fMeasureText = paint.measureText("...") + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                        } else {
                                            fMeasureText = paint.measureText("...");
                                            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                        }
                                        int lineStart = staticLayout.getLineStart(i3);
                                        CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(lineStart, paint.breakText(spannableStringBuilder, lineStart, staticLayout.getLineEnd(i3), true, screenWidth - (fMeasureText + iRoundToInt), null) + lineStart);
                                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                        spannableStringBuilder3.append(charSequenceSubSequence);
                                        spannableStringBuilder3.append((CharSequence) "...");
                                        spannableStringBuilder2.append((CharSequence) spannableStringBuilder3);
                                        ImageView imageView3 = c809520ViV5.B;
                                        if (imageView3 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("videoAbstractArrow");
                                            imageView3 = null;
                                        }
                                        imageView3.setVisibility(0);
                                    } else {
                                        spannableStringBuilder2.append(spannableStringBuilder.subSequence(staticLayout.getLineStart(i3), staticLayout.getLineEnd(i3)));
                                        spannableStringBuilder2.append('\n');
                                    }
                                    i3++;
                                    i = 1;
                                }
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView2.setText(spannableStringBuilder);
                            TextView textView4 = c809520ViV5.A;
                            if (textView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("textView");
                                textView4 = null;
                            }
                            textView4.setLines(c809520ViV5.z);
                            ImageView imageView4 = ((C809520ViV) aLambdaS544S0200000_19.l1).C;
                            if (imageView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("videoAbstractState");
                                imageView4 = null;
                            }
                            Context context = ((C809520ViV) aLambdaS544S0200000_19.l1).q;
                            if (context != null) {
                                drawable = context.getDrawable(R.drawable.__res_0x7f0815d4);
                            } else {
                                drawable = null;
                            }
                            imageView4.setImageDrawable(drawable);
                            TextView textView5 = ((C809520ViV) aLambdaS544S0200000_19.l1).A;
                            if (textView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("textView");
                                textView5 = null;
                            }
                            Paint.FontMetrics fontMetrics = textView5.getPaint().getFontMetrics();
                            float f2 = (fontMetrics.bottom - fontMetrics.top) + fontMetrics.leading;
                            ImageView imageView5 = ((C809520ViV) aLambdaS544S0200000_19.l1).C;
                            if (imageView5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("videoAbstractState");
                                imageView5 = null;
                            }
                            C1214150hak.LJIIIIZZ(imageView5, (int) ((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + (f2 / 2)) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 2)));
                            C809520ViV c809520ViV6 = (C809520ViV) aLambdaS544S0200000_19.l1;
                            FeedPlayContextObserver feedPlayContextObserver = c809520ViV6.v;
                            if (feedPlayContextObserver != null && (interfaceC1659530tB6 = c809520ViV6.LJJIZ().mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                                feedPlayerContext.observerForever(feedPlayContextObserver);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) aLambdaS544S0200000_19.l0, new ACListenerS56S0100000_19((C809520ViV) aLambdaS544S0200000_19.l1, 58));
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v45, types: [X.0VQl] */
    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS544S0200000_19 aLambdaS544S0200000_19) {
        C801810VQq c801810VQq;
        String secUid;
        String nickname;
        String strLIZ;
        String installId;
        PhoneInfo phoneInfo;
        Object next;
        long loginTime;
        String platform;
        String strName;
        boolean zEquals;
        boolean z;
        int length;
        int length2;
        int length3;
        String str;
        String json;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String registerFrom;
        LoginMethodName loginMethodName;
        TPLoginMethod tPLoginMethod;
        int i = AccountWriterHelper.LIZ;
        C801730VQi c801730VQi = (C801730VQi) aLambdaS544S0200000_19.l0;
        if (c801730VQi != null) {
            c801810VQq = c801730VQi.LIZIZ;
        } else {
            c801810VQq = null;
        }
        final C0VED c0ved = new C0VED();
        User userLIZJ = C800460VLl.LIZJ();
        c0ved.LJFF = AccountProxyService.userService().isLogin() ? 1 : 0;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String sessionKey = BDAccountDelegate.instance(appContextManager.getApplicationContext()).getSessionKey();
        Intrinsics.checkNotNull(sessionKey);
        c0ved.LIZLLL = sessionKey;
        String str8 = "";
        if ((c801810VQq == null || (secUid = c801810VQq.LIZ) == null) && (secUid = userLIZJ.getSecUid()) == null) {
            secUid = "";
        }
        c0ved.LIZ = secUid;
        if (c801810VQq == null || (nickname = c801810VQq.LIZIZ) == null) {
            nickname = userLIZJ.getNickname();
        }
        c0ved.LIZIZ = nickname;
        if (c801810VQq == null || (strLIZ = c801810VQq.LIZJ) == null) {
            strLIZ = C800420VLh.LIZ(userLIZJ);
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getAvatarThumbUrl(...)");
        }
        c0ved.LIZJ = strLIZ;
        if (c801810VQq == null || (installId = c801810VQq.LIZLLL) == null) {
            installId = TeaAgent.getInstallId();
        }
        c0ved.LJI = installId;
        String secUserId = c0ved.LIZ;
        Intrinsics.checkNotNullExpressionValue(secUserId, "secUserId");
        String strLIZLLL = C0VM8.LIZ(appContextManager.getApplicationContext()).LIZLLL();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.account.shared.writer.AccountWriterHelper$getAvatarBase64$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<String> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                String strLIZ2 = C800420VLh.LIZ(C800460VLl.LIZJ());
                Intrinsics.checkNotNullExpressionValue(strLIZ2, "getAvatarThumbUrl(...)");
                final ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(emitter, (ObservableEmitter<String>) 37);
                if (strLIZ2.length() == 0) {
                    aLambdaS843S0100000_12.invoke();
                    return;
                }
                try {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZ2);
                    lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0KW3
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            aLambdaS843S0100000_12.invoke();
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            String strC;
                            ObservableEmitter<String> observableEmitter = emitter;
                            String str9 = "";
                            if (bitmap != null) {
                                int i2 = AccountWriterHelper.LIZ;
                                try {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    String str10 = LiveAudienceAvatarConfig.V2;
                                    if (Build.VERSION.SDK_INT == 28) {
                                        bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                                        str10 = "png";
                                    } else {
                                        bitmap.compress(Bitmap.CompressFormat.WEBP, 90, byteArrayOutputStream);
                                    }
                                    strC = O.C("data:image/", str10, ";base64,", Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0));
                                } catch (OutOfMemoryError e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.sha28.wri.acc7", "gbitbas2", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                                    strC = "";
                                }
                                if (strC != null) {
                                    str9 = strC;
                                }
                            }
                            observableEmitter.onNext(str9);
                            emitter.onComplete();
                        }
                    });
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.sha28.wri.AccountWriterHelper$getAvatarBase64$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                    aLambdaS843S0100000_12.invoke();
                }
            }
        }).timeout(3L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS896S0100000_12(taskCompletionSource, (TaskCompletionSource<String>) 93), 106), new AConsumerS106S0100000_19((Function1) new ALambdaS893S0100000_9(taskCompletionSource, (TaskCompletionSource<String>) 39), 106));
        Task task = taskCompletionSource.getTask();
        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
        task.waitForCompletion();
        String str9 = (String) task.getResult();
        User userLIZJ2 = C800460VLl.LIZJ();
        if (C3189015k.LIZ()) {
            String bindPhone = userLIZJ2.getBindPhone();
            Lazy lazy = UserInfoCompat.LIZ;
            String uid = userLIZJ2.getUid();
            if (uid == null) {
                uid = "";
            }
            phoneInfo = new PhoneInfo(bindPhone, UserInfoCompat.LIZIZ(uid));
        } else {
            phoneInfo = null;
        }
        LoginMethodManager.LIZ.getClass();
        Iterator it = ((ArrayList) LoginMethodManager.LIZ()).iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                Date expires = ((BaseLoginMethod) next).getExpires();
                do {
                    Object next2 = it.next();
                    Date expires2 = ((BaseLoginMethod) next2).getExpires();
                    if (expires.compareTo(expires2) < 0) {
                        next = next2;
                        expires = expires2;
                    }
                } while (it.hasNext());
            }
        }
        BaseLoginMethod baseLoginMethod = (BaseLoginMethod) next;
        if (C3189015k.LIZ() && baseLoginMethod != null) {
            loginTime = baseLoginMethod.getLoginTime();
        } else {
            loginTime = 0;
        }
        if (!C3189015k.LIZ()) {
            platform = "";
        } else if ((baseLoginMethod instanceof TPLoginMethod) && (tPLoginMethod = (TPLoginMethod) baseLoginMethod) != null) {
            platform = tPLoginMethod.getPlatform();
        } else {
            platform = null;
        }
        if (baseLoginMethod != null && (loginMethodName = baseLoginMethod.getLoginMethodName()) != null) {
            strName = loginMethodName.name();
        } else {
            strName = null;
        }
        C0VQV c0vqv = C0VQV.LIZLLL;
        c0vqv.getClass();
        c0vqv.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
        ArrayList arrayList = new ArrayList();
        for (C0VQW c0vqw : c0vqv.LIZIZ) {
            if (c0vqw.LIZIZ) {
                arrayList.add(c0vqw.LIZ);
            }
        }
        User userLIZJ3 = C800460VLl.LIZJ();
        if (userLIZJ3 != null && (registerFrom = userLIZJ3.getRegisterFrom()) != null) {
            zEquals = StringsKt__StringsJVMKt.equals(registerFrom, "hotsoon", true);
        } else {
            zEquals = false;
        }
        AccountExtraData accountExtraData = new AccountExtraData(strName, arrayList, Boolean.valueOf(zEquals), Boolean.valueOf(ComplianceServiceProvider.teenModeService().isTeenModeON()), Boolean.valueOf(C800460VLl.LJFF().LIZJ()), Boolean.valueOf(C800460VLl.LIZJ().isUserCancelled()), strLIZLLL, StringUtilsKt.isNonNullOrEmpty(strLIZLLL), C800360VLb.LIZIZ(secUserId), str9, System.currentTimeMillis(), phoneInfo, platform, loginTime);
        try {
            AhaUtil.Companion.getClass();
            String json2 = Json.INSTANCE.toJson(accountExtraData);
            if (json2 == null) {
                json2 = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("accountWriter: extra info  ");
            sb.append(json2);
            AccountLog.LIZJ("AccountWriterHelper", StringBuilderCache.release(sb));
            str8 = json2;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.sha28.wri.acc7", "cexd", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
        }
        c0ved.LJII = str8;
        String str10 = c0ved.LIZLLL;
        if (str10 != null && !StringsKt__StringsKt.isBlank(str10) && (str2 = c0ved.LIZ) != null && !StringsKt__StringsKt.isBlank(str2) && (str3 = c0ved.LIZIZ) != null && !StringsKt__StringsKt.isBlank(str3) && (str4 = c0ved.LIZ) != null && !StringsKt__StringsKt.isBlank(str4) && (str5 = c0ved.LIZJ) != null && !StringsKt__StringsKt.isBlank(str5) && (str6 = c0ved.LJI) != null && !StringsKt__StringsKt.isBlank(str6) && (str7 = c0ved.LJII) != null && !StringsKt__StringsKt.isBlank(str7)) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AccountWriter creating AccountShareInfo [isLogin: ");
        sb2.append(c0ved.LJFF);
        sb2.append(", secUserId: ");
        int i2 = AccountWriterHelper.LIZ;
        sb2.append(AccountWriterHelper.LIZJ(0, 2, c0ved.LIZ));
        sb2.append("...");
        String str11 = c0ved.LIZ;
        if (str11 != null) {
            length = str11.length() - 2;
        } else {
            length = 0;
        }
        String str12 = c0ved.LIZ;
        if (str12 != null) {
            length2 = str12.length();
        } else {
            length2 = 0;
        }
        sb2.append(AccountWriterHelper.LIZJ(length, length2, str11));
        sb2.append(", userName: ");
        sb2.append(c0ved.LIZIZ);
        sb2.append(", userAvatar: ");
        sb2.append(c0ved.LIZJ);
        sb2.append(", fromInstallId: ");
        sb2.append(AccountWriterHelper.LIZJ(0, 2, c0ved.LJI));
        sb2.append("...");
        String str13 = c0ved.LJI;
        int length4 = str13 != null ? str13.length() - 2 : 0;
        String str14 = c0ved.LJI;
        if (str14 != null) {
            length3 = str14.length();
        } else {
            length3 = 0;
        }
        sb2.append(AccountWriterHelper.LIZJ(length4, length3, str13));
        sb2.append(", extras: ");
        sb2.append(c0ved.LJII);
        sb2.append(']');
        AccountLog.LIZJ("AccountWriterHelper", StringBuilderCache.release(sb2));
        if (z) {
            C801830VQs c801830VQs = ((C801820VQr) aLambdaS544S0200000_19.l1).LIZ;
            synchronized (c801830VQs) {
                if (c801830VQs.LIZIZ == null) {
                    c801830VQs.LIZ = true;
                    c801830VQs.LIZIZ = Long.valueOf(System.currentTimeMillis());
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Long l = c801830VQs.LIZIZ;
                    Intrinsics.checkNotNull(l);
                    if (jCurrentTimeMillis - l.longValue() >= 1000) {
                        c801830VQs.LIZ = true;
                        c801830VQs.LIZIZ = Long.valueOf(System.currentTimeMillis());
                    } else if (!c801830VQs.LIZ) {
                        c801830VQs.LIZ = true;
                        c801830VQs.LIZIZ = Long.valueOf(System.currentTimeMillis());
                    } else {
                        AccountLog.LIZJ("AccountManagerWriter", "AccountWriter is still saving data");
                        AccountWriter.LIZIZ("AccountWriter is still saving data");
                    }
                }
                AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                Context applicationContext = appContextManager2.getApplicationContext();
                User userLIZJ4 = C800460VLl.LIZJ();
                if (userLIZJ4 != null && userLIZJ4.getAvatarMedium() != null && !C619602Nb.LIZ(userLIZJ4.getAvatarMedium().getUrlList())) {
                    str = userLIZJ4.getAvatarMedium().getUrlList().get(0);
                } else {
                    str = "";
                }
                if (!StringUtilsKt.isNonNullOrEmpty(str)) {
                    str = null;
                }
                SecShareDataWriteManager secShareDataWriteManager = SecShareDataWriteManager.LJFF;
                C801720VQh c801720VQh = new C801720VQh();
                c801720VQh.LIZJ(appContextManager2.getAppId());
                c801720VQh.LJII(c0ved.LIZ);
                c801720VQh.LJ(TeaAgent.getInstallId());
                c801720VQh.LJI(c0ved.LJFF);
                c801720VQh.LJFF(Boolean.valueOf(ComplianceServiceProvider.teenModeService().isTeenModeON()));
                c801720VQh.LJIIIZ(c0ved.LIZIZ);
                c801720VQh.LJIIJ(c0ved.LIZLLL);
                if (str == null) {
                    str = c0ved.LIZJ;
                }
                c801720VQh.LJIIIIZZ(str);
                c801720VQh.LIZIZ(c0ved.LJ);
                c801720VQh.LIZ(c0ved.LJII);
                c801720VQh.LIZLLL(c0ved.LJIIIIZZ);
                secShareDataWriteManager.getClass();
                try {
                    Lazy lazy2 = SecShareDataWriteManager.LJ;
                    KProperty[] kPropertyArr = SecShareDataWriteManager.LIZ;
                    json = ((Gson) lazy2.getValue()).toJson(c801720VQh);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.ac.sha.dat.write.SecShareDataWriteManager", "writeDataAccountInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    json = null;
                }
                if (!TextUtils.isEmpty(json)) {
                    if (json == null) {
                        Intrinsics.throwNpe();
                    }
                    SecShareDataWriteManager.LIZLLL(secShareDataWriteManager, applicationContext, json);
                }
                final C0VUT c0vut = C0VUT.h;
                final String str15 = c0ved.LIZIZ;
                final C801820VQr c801820VQr = (C801820VQr) aLambdaS544S0200000_19.l1;
                final C801730VQi c801730VQi2 = (C801730VQi) aLambdaS544S0200000_19.l0;
                final ?? r4 = new C0VUS() { // from class: X.0VQl
                    @Override // X.C0VUS
                    public final void onSuccess() {
                        final C801820VQr c801820VQr2 = c801820VQr;
                        final C801730VQi c801730VQi3 = c801730VQi2;
                        C0VO9.LIZJ(new Runnable() { // from class: X.0VQk
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Function2<Boolean, String, Unit> function2;
                                C801830VQs c801830VQs2 = c801820VQr2.LIZ;
                                synchronized (c801830VQs2) {
                                    c801830VQs2.LIZ = false;
                                    c801830VQs2.LIZIZ = null;
                                }
                                C801730VQi c801730VQi4 = c801730VQi3;
                                if (c801730VQi4 != null && (function2 = c801730VQi4.LIZJ) != null) {
                                    function2.invoke(Boolean.TRUE, null);
                                }
                            }
                        });
                    }

                    @Override // X.C0VUS
                    public final void onFail(final String str16) {
                        final C801820VQr c801820VQr2 = c801820VQr;
                        final C801730VQi c801730VQi3 = c801730VQi2;
                        C0VO9.LIZJ(new Runnable() { // from class: X.0VQj
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Function2<Boolean, String, Unit> function2;
                                C801830VQs c801830VQs2 = c801820VQr2.LIZ;
                                synchronized (c801830VQs2) {
                                    c801830VQs2.LIZ = false;
                                    c801830VQs2.LIZIZ = null;
                                }
                                C801730VQi c801730VQi4 = c801730VQi3;
                                if (c801730VQi4 != null && (function2 = c801730VQi4.LIZJ) != null) {
                                    function2.invoke(Boolean.FALSE, str16);
                                }
                            }
                        });
                    }
                };
                InterfaceC801850VQu interfaceC801850VQu = c0vut.d;
                Runnable runnable = new Runnable() { // from class: X.0VUR
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
                    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() throws org.json.JSONException {
                        /*
                            r7 = this;
                            r6 = 1
                            r5 = 0
                            X.0VUT r1 = r1     // Catch: java.lang.Throwable -> L31
                            java.lang.String r0 = r2     // Catch: java.lang.Throwable -> L31
                            android.accounts.Account r3 = r1.LJIIIIZZ(r0)     // Catch: java.lang.Throwable -> L31
                            if (r3 == 0) goto L2e
                            X.0VUT r1 = r1     // Catch: java.lang.Throwable -> L31
                            X.0VED r0 = r3     // Catch: java.lang.Throwable -> L31
                            r1.getClass()     // Catch: java.lang.Throwable -> L31
                            java.lang.String r2 = X.C0VUT.LJIIJJI(r0)     // Catch: java.lang.Throwable -> L31
                            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L31
                            if (r0 != 0) goto L2b
                            X.0VUT r0 = r1     // Catch: java.lang.Throwable -> L31
                            android.content.Context r0 = r0.c     // Catch: java.lang.Throwable -> L31
                            android.accounts.AccountManager r1 = android.accounts.AccountManager.get(r0)     // Catch: java.lang.Throwable -> L31
                            java.lang.String r0 = "account_sync_share_account_info"
                            r1.setUserData(r3, r0, r2)     // Catch: java.lang.Throwable -> L31
                            goto L43
                        L2b:
                            java.lang.String r3 = "generate share account info error"
                            goto L41
                        L2e:
                            java.lang.String r3 = "no specified system account"
                            goto L41
                        L31:
                            r4 = move-exception
                            java.lang.String r3 = "c.b.sd.ac.sy.AccountSync$3"
                            java.lang.String r2 = "ru"
                            java.lang.String r1 = "java/lang/Throwable"
                            java.lang.String r0 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                            java.lang.String r3 = r4.getMessage()
                        L41:
                            r1 = 0
                            goto L45
                        L43:
                            r3 = 0
                            r1 = 1
                        L45:
                            android.os.Bundle r2 = new android.os.Bundle
                            r2.<init>()
                            java.lang.String r0 = "result"
                            if (r1 == 0) goto L60
                            r2.putInt(r0, r6)
                            X.0VUS r0 = r4
                            if (r0 == 0) goto L58
                            r0.onSuccess()
                        L58:
                            X.0VUT r1 = r1
                            java.lang.String r0 = "account_sync_save_share_account_info"
                            r1.onEvent(r0, r2)
                            return
                        L60:
                            r2.putInt(r0, r5)
                            java.lang.String r0 = "error_msg"
                            r2.putString(r0, r3)
                            X.0VUS r0 = r4
                            if (r0 == 0) goto L58
                            r0.onFail(r3)
                            goto L58
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0VUR.run():void");
                    }
                };
                ((C802710VUc) interfaceC801850VQu).LIZ.getClass();
                ThreadPlus.submitRunnable(runnable);
            }
        } else {
            AccountWriter.LIZIZ("Invalid data, aborting AccountWriter");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(MaybeEmitter maybeEmitter, MaybeEmitter<C0V2H> maybeEmitter2, C0V2H c0v2h) {
        super(0);
        this.$t = c0v2h;
        this.l0 = maybeEmitter;
        this.l1 = maybeEmitter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(MaybeEmitter maybeEmitter, MaybeEmitter<C0V2G> maybeEmitter2, C0V2G c0v2g) {
        super(0);
        this.$t = c0v2g;
        this.l0 = maybeEmitter;
        this.l1 = maybeEmitter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(C19SL c19sl, MensaAsyncPresenter mensaAsyncPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19sl;
        this.l1 = mensaAsyncPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(Context context, FeedBottomBtnBizModuleContainer feedBottomBtnBizModuleContainer, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = feedBottomBtnBizModuleContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS544S0200000_19(Function1 function1, Function1<Object, Unit> function12, Object obj) {
        super(0);
        this.$t = obj;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(C790040UsB c790040UsB, C785530Uku c785530Uku, int i) {
        super(0);
        this.$t = i;
        this.l0 = c790040UsB;
        this.l1 = c785530Uku;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(CoroutineScope coroutineScope, IntegratedLoginMethod integratedLoginMethod, int i) {
        super(0);
        this.$t = i;
        this.l0 = coroutineScope;
        this.l1 = integratedLoginMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS544S0200000_19(C801500VPl c801500VPl, AuthSwitchAccountDialog authSwitchAccountDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = c801500VPl;
        this.l1 = authSwitchAccountDialog;
    }
}

package kotlin.jvm.internal;

import X.AbstractC797690VAu;
import X.AbstractC797720VAx;
import X.AbstractC814770Vqy;
import X.C0FEA;
import X.C0UP9;
import X.C0UXU;
import X.C0V6R;
import X.C0VA1;
import X.C0VA2;
import X.C0VE7;
import X.C0VED;
import X.C0VGH;
import X.C0VII;
import X.C0X1W;
import X.C1430760nE7;
import X.C1733000v5b;
import X.C197347123a;
import X.C20453114tq;
import X.C20998084j;
import X.C20999084k;
import X.C783220UhB;
import X.C785200UkN;
import X.C785210UkO;
import X.C785220UkP;
import X.C788310UpO;
import X.C794290Uz2;
import X.C795340V1t;
import X.C795420V2b;
import X.C797680VAt;
import X.C797700VAv;
import X.C800360VLb;
import X.C800990VNm;
import X.C810030VjK;
import X.C814890VrA;
import X.InterfaceC776490URg;
import X.InterfaceC786330UmC;
import X.InterfaceC788340UpR;
import X.InterfaceC800920VNf;
import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.hybrid_impl.lynx.ui.GamecpCGLynxView;
import com.bytedance.android.live.effect.sticker.api.AigcBackgroundImageGenerateTask;
import com.bytedance.android.live.effect.sticker.api.AigcBackgroundImageGenerateTaskMap;
import com.bytedance.android.live.effect.sticker.api.CheckAigcBackgroundImageGenerateTaskListByEffectIDResponse;
import com.bytedance.android.live.effect.sticker.api.LiveEffectApi;
import com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager;
import com.bytedance.android.live.profile.model.LifecycleStateType;
import com.bytedance.dux.forms.DuxFormEditText;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView;
import com.google.gson.JsonElement;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.LynxEnv;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.integration.IntegratedLoginViewModel;
import com.ss.android.ugc.aweme.account.business.network.transformer.SendCodeBySecUidOrTokenTransformer;
import com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountFragment;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvViewModel;
import com.ss.android.ugc.aweme.account.business.twostep.fragments.OnTwoStepFaceLiveAuthResult;
import com.ss.android.ugc.aweme.account.business.ui.AccountEmailInputComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.VerifyFaceLiveResponse;
import com.ss.android.ugc.aweme.account.utils.LifecycleHelpersKt;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bullet.bridge.common.RebindPhoneSucceedMethod;
import com.ss.android.ugc.aweme.challenge.pageparam.FilterType;
import com.ss.android.ugc.aweme.challenge.pageparam.HeaderParam;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.pad.framework.PadFeedBreakPoint;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.RoomChannelResp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.LiveChatChannelShareCardHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.ShareAwemeAnchorCommerceInfoHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.goods.ec.ShareAwemeCommerceInfoResponse;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.model.WatchBallMatchResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.WatchBallMatchTogetherRoute;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rewarded_ad.model.IPlugin;
import com.ss.android.ugc.aweme.rewarded_ad.model.PluginState;
import com.ss.android.ugc.aweme.rewarded_ad.plugin.RewardedAdPluginDepend;
import com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragment;
import com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragmentV2;
import com.ss.android.ugc.aweme.setting.ui.widget.PrivacyManagerChatSettingItem;
import com.ss.android.ugc.aweme.user.service.AccountUserService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS242S0300000_19 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS242S0300000_19(Context context, WatchBallMatchTogetherRoute watchBallMatchTogetherRoute, Conversation conversation, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l2 = watchBallMatchTogetherRoute;
        this.l1 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS242S0300000_19(LifecycleStateType lifecycleStateType, LifecycleStateType lifecycleStateType2, Function1<? super C0UXU, Unit> function1, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = lifecycleStateType;
        this.l0 = lifecycleStateType2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS242S0300000_19(CloudGameFloatViewHelper cloudGameFloatViewHelper, CloudGameFloatViewHelper cloudGameFloatViewHelper2, Function0<Unit> function0, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = cloudGameFloatViewHelper;
        this.l1 = cloudGameFloatViewHelper2;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS242S0300000_19(IntegratedLoginViewModel integratedLoginViewModel, BaseAccountLoginFragment baseAccountLoginFragment, SendCodeBySecUidOrTokenTransformer.Params params, int i) {
        super(1);
        this.$t = i;
        this.l2 = integratedLoginViewModel;
        this.l0 = baseAccountLoginFragment;
        this.l1 = params;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS242S0300000_19(CreateSubAccountFragment createSubAccountFragment, CreateSubAccountFragment createSubAccountFragment2, Function1<? super String, Unit> function1, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = createSubAccountFragment;
        this.l0 = createSubAccountFragment2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS242S0300000_19(TrustedEnvFragmentConfig trustedEnvFragmentConfig, TrustedEnvFragmentConfig trustedEnvFragmentConfig2, TrustedEnvViewModel trustedEnvViewModel, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = trustedEnvFragmentConfig;
        this.l2 = trustedEnvFragmentConfig2;
        this.l0 = trustedEnvViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS242S0300000_19(OnTwoStepFaceLiveAuthResult onTwoStepFaceLiveAuthResult, Context context, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l2 = onTwoStepFaceLiveAuthResult;
        this.l0 = context;
        this.l1 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS242S0300000_19(LiveChatChannelShareCardHandler liveChatChannelShareCardHandler, LiveChatChannelShareCardHandler liveChatChannelShareCardHandler2, List<Message> list, List<C20453114tq> list2) {
        super(1);
        this.$t = list2;
        this.l2 = liveChatChannelShareCardHandler;
        this.l0 = liveChatChannelShareCardHandler2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS242S0300000_19(ShareAwemeAnchorCommerceInfoHandler shareAwemeAnchorCommerceInfoHandler, ShareAwemeAnchorCommerceInfoHandler shareAwemeAnchorCommerceInfoHandler2, List<C20453114tq> list, Map<String, Message> map) {
        super(1);
        this.$t = map;
        this.l2 = shareAwemeAnchorCommerceInfoHandler;
        this.l1 = shareAwemeAnchorCommerceInfoHandler2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS242S0300000_19(RewardedAdPluginDepend rewardedAdPluginDepend, IPlugin iPlugin, InterfaceC776490URg interfaceC776490URg, int i) {
        super(1);
        this.$t = i;
        this.l2 = rewardedAdPluginDepend;
        this.l1 = iPlugin;
        this.l0 = interfaceC776490URg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS242S0300000_19(PrivacyManagerChatSettingFragment privacyManagerChatSettingFragment, View view, Object obj, int i) {
        super(1);
        this.$t = i;
        this.l2 = privacyManagerChatSettingFragment;
        this.l1 = view;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS242S0300000_19(PrivacyManagerChatSettingFragmentV2 privacyManagerChatSettingFragmentV2, View view, Object obj, int i) {
        super(1);
        this.$t = i;
        this.l2 = privacyManagerChatSettingFragmentV2;
        this.l1 = view;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS242S0300000_19(AccountUserService accountUserService, AccountUserService accountUserService2, LifecycleOwner lifecycleOwner, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = accountUserService;
        this.l1 = accountUserService2;
        this.l0 = lifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS242S0300000_19(List list, List<Long> list2, LiveEffectAigcTaskManager liveEffectAigcTaskManager, InterfaceC788340UpR interfaceC788340UpR) {
        super(1);
        this.$t = interfaceC788340UpR;
        this.l0 = list;
        this.l2 = list2;
        this.l1 = liveEffectAigcTaskManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS242S0300000_19(Function1 function1, Function1<? super AbstractC797720VAx, Unit> function12, AccountEmailInputComponent accountEmailInputComponent, Editable editable) {
        super(1);
        this.$t = editable;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = accountEmailInputComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS242S0300000_19(Function1 function1, Function1<? super AbstractC797690VAu, Unit> function12, AccountPasswordInputView accountPasswordInputView, DuxFormEditText duxFormEditText) {
        super(1);
        this.$t = duxFormEditText;
        this.l0 = function1;
        this.l2 = function12;
        this.l1 = accountPasswordInputView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS242S0300000_19(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, MediatorLiveData<Boolean> mediatorLiveData, Ref.BooleanRef booleanRef3) {
        super(1);
        this.$t = booleanRef3;
        this.l0 = booleanRef;
        this.l2 = booleanRef2;
        this.l1 = mediatorLiveData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS242S0300000_19(JSONObject jSONObject, RebindPhoneSucceedMethod rebindPhoneSucceedMethod, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = jSONObject;
        this.l2 = rebindPhoneSucceedMethod;
        this.l0 = context;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        final Function1 function1 = (Function1) aLambdaS242S0300000_19.l0;
        final Context context = (Context) aLambdaS242S0300000_19.l1;
        final LuckyDogServiceProviderImpl luckyDogServiceProviderImpl = (LuckyDogServiceProviderImpl) aLambdaS242S0300000_19.l2;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Ubp
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View] */
            @Override // java.lang.Runnable
            public final void run() {
                BulletContainerView realView;
                BulletContainerView bulletContainerView = null;
                if (zBooleanValue) {
                    Function1<BulletContainerView, Unit> function12 = function1;
                    ILuckyLynxView luckyLynxView = C1157360g79.LIZIZ().getLuckyLynxView(context);
                    if (luckyLynxView != null) {
                        realView = luckyLynxView.getRealView();
                    } else {
                        realView = null;
                    }
                    if (realView instanceof BulletContainerView) {
                        bulletContainerView = realView;
                    }
                    function12.invoke(bulletContainerView);
                    return;
                }
                ALog.i(luckyDogServiceProviderImpl.a, "init fail");
                function1.invoke(null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        LoadPluginScope then = (LoadPluginScope) obj;
        Intrinsics.checkNotNullParameter(then, "$this$then");
        Map<IPlugin, PluginState> map = ((RewardedAdPluginDepend) aLambdaS242S0300000_19.l2).LIZ;
        IPlugin iPlugin = (IPlugin) aLambdaS242S0300000_19.l1;
        PluginState pluginState = PluginState.LOAD_SUCCESS;
        map.put(iPlugin, pluginState);
        ((InterfaceC776490URg) aLambdaS242S0300000_19.l0).LIZ(pluginState);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Map<IPlugin, PluginState> map = ((RewardedAdPluginDepend) aLambdaS242S0300000_19.l2).LIZ;
        IPlugin iPlugin = (IPlugin) aLambdaS242S0300000_19.l1;
        PluginState pluginState = PluginState.LOAD_FAILED;
        map.put(iPlugin, pluginState);
        ((InterfaceC776490URg) aLambdaS242S0300000_19.l0).LIZ(pluginState);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((PrivacyManagerChatSettingFragment) aLambdaS242S0300000_19.l2).vV((CommonItemView) ((View) aLambdaS242S0300000_19.l1), (String) aLambdaS242S0300000_19.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS242S0300000_19.l0;
        Scene scene = ((C794290Uz2) aLambdaS242S0300000_19.l1).LIZ;
        Step step = (Step) aLambdaS242S0300000_19.l2;
        C810030VjK userInfo = ((C795340V1t) obj).LIZ;
        Intrinsics.checkNotNullExpressionValue(userInfo, "userInfo");
        C0V6R.LJFF(baseAccountFlowFragment, scene, step, userInfo);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        C0VE7 it = (C0VE7) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0VED c0ved = it.LIZ;
        if (c0ved != null && !TextUtils.equals(c0ved.LIZ, ((TrustedEnvFragmentConfig) aLambdaS242S0300000_19.l1).a)) {
            ((TrustedEnvViewModel) aLambdaS242S0300000_19.l2).Yk1(Step.CHAIN_ONE_KEY_LOGIN.getValue(), true, 1);
        } else {
            ((Function0) aLambdaS242S0300000_19.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        C0VGH state = (C0VGH) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        ((Function1) aLambdaS242S0300000_19.l1).invoke(new C797700VAv(String.valueOf(((AccountEmailInputComponent) aLambdaS242S0300000_19.l2).getEmailInputView().getText())));
        return C0VGH.LIZ(state, String.valueOf((Editable) aLambdaS242S0300000_19.l0), false, 0, null, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        Editable editable = (Editable) obj;
        ((Function1) aLambdaS242S0300000_19.l0).invoke(new C797680VAt(String.valueOf(editable)));
        ((AccountPasswordInputView) aLambdaS242S0300000_19.l2).getUiStateDiffer().LIZLLL(new ALambdaS903S0100000_19(editable, 353));
        ((Function1) aLambdaS242S0300000_19.l0).invoke(new C797680VAt(String.valueOf(((DuxFormEditText) aLambdaS242S0300000_19.l1).getText())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        boolean z;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS242S0300000_19.l0;
        boolean z2 = true;
        if (((HeaderParam) obj).getFilterType() == FilterType.TYPE_NORMAL) {
            z = true;
        } else {
            z = false;
        }
        booleanRef.element = z;
        MediatorLiveData mediatorLiveData = (MediatorLiveData) aLambdaS242S0300000_19.l2;
        if (!((Ref.BooleanRef) aLambdaS242S0300000_19.l0).element || !((Ref.BooleanRef) aLambdaS242S0300000_19.l1).element) {
            z2 = false;
        }
        mediatorLiveData.setValue(Boolean.valueOf(z2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        C814890VrA it = (C814890VrA) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object tag = ((View) aLambdaS242S0300000_19.l1).getTag(R.id.sye);
        if (!(tag instanceof PadFeedBreakPoint)) {
            tag = null;
        }
        PadFeedBreakPoint padFeedBreakPoint = it.LIZJ;
        if (tag != padFeedBreakPoint) {
            ((View) aLambdaS242S0300000_19.l1).setTag(R.id.sye, padFeedBreakPoint);
            AbstractC814770Vqy abstractC814770Vqy = (AbstractC814770Vqy) aLambdaS242S0300000_19.l2;
            View view = (View) aLambdaS242S0300000_19.l1;
            View view2 = (View) aLambdaS242S0300000_19.l0;
            PadFeedBreakPoint padFeedBreakPoint2 = it.LIZJ;
            abstractC814770Vqy.getClass();
            abstractC814770Vqy.LJIILIIL(view, view2, padFeedBreakPoint2.getContent().LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        C0UXU c0uxu = (C0UXU) obj;
        if (c0uxu != null && c0uxu.LIZ.ordinal() >= ((LifecycleStateType) aLambdaS242S0300000_19.l2).ordinal()) {
            ((Function1) aLambdaS242S0300000_19.l0).invoke(c0uxu);
            Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS242S0300000_19.l1).element;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        JsonElement jsonElement;
        User user;
        Map map = (Map) obj;
        if (map != null && (jsonElement = (JsonElement) map.get(Long.valueOf(((UserLiveStatus) aLambdaS242S0300000_19.l1).LIZJ()))) != null && (user = (User) aLambdaS242S0300000_19.l2) != null) {
            user.roomData = jsonElement.toString();
        }
        ((InterfaceC786330UmC) aLambdaS242S0300000_19.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        Map map = (Map) obj;
        if (map != null && map.get(Long.valueOf(((UserLiveStatus) aLambdaS242S0300000_19.l1).LIZJ())) != null) {
            ((User) aLambdaS242S0300000_19.l2).roomData = String.valueOf(map.get(Long.valueOf(((UserLiveStatus) aLambdaS242S0300000_19.l1).LIZJ())));
        }
        ((InterfaceC786330UmC) aLambdaS242S0300000_19.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        if (LynxEnv.inst().hasInited()) {
            Map<IPlugin, PluginState> map = ((RewardedAdPluginDepend) aLambdaS242S0300000_19.l2).LIZ;
            IPlugin iPlugin = (IPlugin) aLambdaS242S0300000_19.l1;
            PluginState pluginState = PluginState.LOAD_SUCCESS;
            map.put(iPlugin, pluginState);
            ((InterfaceC776490URg) aLambdaS242S0300000_19.l0).LIZ(pluginState);
            Disposable disposable = ((RewardedAdPluginDepend) aLambdaS242S0300000_19.l2).LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            ((RewardedAdPluginDepend) aLambdaS242S0300000_19.l2).LIZIZ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((PrivacyManagerChatSettingFragmentV2) aLambdaS242S0300000_19.l2).FV((PrivacyManagerChatSettingItem) ((View) aLambdaS242S0300000_19.l1), (String) aLambdaS242S0300000_19.l0);
        }
        ((PrivacyManagerChatSettingFragmentV2) aLambdaS242S0300000_19.l2).q.remove(aLambdaS242S0300000_19.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        Boolean bool = (Boolean) obj;
        String str = ((CloudGameFloatViewHelper) aLambdaS242S0300000_19.l2).d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("success to get cloud control panel load state : ");
        sb.append(bool);
        sb.append(' ');
        C197347123a.LIZLLL(str, StringBuilderCache.release(sb));
        if (bool.booleanValue()) {
            Function0 function0 = (Function0) aLambdaS242S0300000_19.l1;
            if (function0 != null) {
                function0.invoke();
            }
            Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS242S0300000_19.l0).element;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        Throwable th = (Throwable) obj;
        String str = ((CloudGameFloatViewHelper) aLambdaS242S0300000_19.l2).d;
        Intrinsics.checkNotNull(th);
        C197347123a.LIZIZ(str, "fail to get cloud control panel load state", th);
        Function0 function0 = (Function0) aLambdaS242S0300000_19.l1;
        if (function0 != null) {
            function0.invoke();
        }
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS242S0300000_19.l0).element;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        CommonRequestResponse commonRequestResponse = (CommonRequestResponse) obj;
        if (commonRequestResponse != null && commonRequestResponse.LIZ != null) {
            BaseAccountLoginFragment baseAccountLoginFragment = (BaseAccountLoginFragment) aLambdaS242S0300000_19.l0;
            Scene scene = (Scene) aLambdaS242S0300000_19.l1;
            Step step = (Step) aLambdaS242S0300000_19.l2;
            C810030VjK userInfo = commonRequestResponse.LIZ;
            Intrinsics.checkNotNullExpressionValue(userInfo, "userInfo");
            C0V6R.LJFF(baseAccountLoginFragment, scene, step, userInfo);
        } else {
            C0V6R.LIZLLL((BaseAccountLoginFragment) aLambdaS242S0300000_19.l0, -10000, "the info is null", (Scene) aLambdaS242S0300000_19.l1, (Step) aLambdaS242S0300000_19.l2, commonRequestResponse.data, commonRequestResponse);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        C810030VjK c810030VjK = (C810030VjK) obj;
        DmtToast.makeNeutralToast(((BaseAccountFlowFragment) aLambdaS242S0300000_19.l0).getContext(), R.string.__res_0x7f11070d).show();
        BaseAccountFlowFragment baseAccountFlowFragment = (BaseAccountFlowFragment) aLambdaS242S0300000_19.l0;
        Scene scene = (Scene) aLambdaS242S0300000_19.l1;
        Step step = (Step) aLambdaS242S0300000_19.l2;
        Intrinsics.checkNotNull(c810030VjK);
        C0V6R.LJFF(baseAccountFlowFragment, scene, step, c810030VjK);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        Pair pair = (Pair) obj;
        String str = (String) pair.getFirst();
        String str2 = (String) pair.getSecond();
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            javaOnlyMap.put("img_path", str);
        }
        if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
            javaOnlyMap.put("img_uri", str2);
        }
        ((Callback) aLambdaS242S0300000_19.l0).invoke(0, javaOnlyMap);
        Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS242S0300000_19.l1).element;
        if (disposable != null) {
            ((GamecpCGLynxView) aLambdaS242S0300000_19.l2).remove(disposable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C0VA1) aLambdaS242S0300000_19.l0).LJ = !r1.LJ;
        ((CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS242S0300000_19.l1, R.id.b8a)).setChecked(((C0VA1) aLambdaS242S0300000_19.l0).LJ);
        ((C0VA2) aLambdaS242S0300000_19.l2).a.invoke((C0VA1) aLambdaS242S0300000_19.l0, Boolean.valueOf(((CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS242S0300000_19.l1, R.id.b8a)).isChecked()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        if (((JSONObject) aLambdaS242S0300000_19.l1).optInt("target") == 1) {
            RebindPhoneSucceedMethod rebindPhoneSucceedMethod = (RebindPhoneSucceedMethod) aLambdaS242S0300000_19.l2;
            Context context = (Context) aLambdaS242S0300000_19.l0;
            rebindPhoneSucceedMethod.getClass();
            RebindPhoneSucceedMethod.LIZIZ(context, null);
        } else {
            RebindPhoneSucceedMethod rebindPhoneSucceedMethod2 = (RebindPhoneSucceedMethod) aLambdaS242S0300000_19.l2;
            Context context2 = (Context) aLambdaS242S0300000_19.l0;
            rebindPhoneSucceedMethod2.getClass();
            Intent mainActivityIntent = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(context2);
            mainActivityIntent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "HOME");
            mainActivityIntent.putExtra("route_cid", "RebindPhoneSucceedMethod_gotoMainActivity");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, mainActivityIntent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        final int iLIZIZ;
        C20999084k c20999084kLIZ;
        C20998084j c20998084j = (C20998084j) obj;
        if (c20998084j != null && (c20999084kLIZ = c20998084j.LIZ()) != null) {
            iLIZIZ = c20999084kLIZ.LIZIZ();
        } else {
            iLIZIZ = -1;
        }
        String curSecUserId = ((AccountUserService) aLambdaS242S0300000_19.l2).getCurSecUserId();
        if (curSecUserId != null && iLIZIZ != -1 && iLIZIZ != 0) {
            boolean z = true;
            if (iLIZIZ != 1) {
                z = false;
            }
            C800360VLb.LIZJ(curSecUserId, z);
            ((C0VII) C783220UhB.LIZ(AppContextManager.INSTANCE.getApplicationContext(), C0VII.class)).LIZJ(z);
        }
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS242S0300000_19.l1;
        if (lifecycleOwner == null) {
            Function1 function1 = (Function1) aLambdaS242S0300000_19.l0;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(iLIZIZ));
            }
        } else {
            final Function1 function12 = (Function1) aLambdaS242S0300000_19.l0;
            LifecycleHelpersKt.LIZIZ(lifecycleOwner, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.user.service.AccountUserService$fetchLoginHistoryState$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Function1<Integer, Unit> function13 = function12;
                    if (function13 != null) {
                        function13.invoke(Integer.valueOf(iLIZIZ));
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        CommonRequestResponse commonRequestResponse = (CommonRequestResponse) obj;
        IntegratedLoginViewModel integratedLoginViewModel = (IntegratedLoginViewModel) aLambdaS242S0300000_19.l2;
        BaseAccountLoginFragment baseAccountLoginFragment = (BaseAccountLoginFragment) aLambdaS242S0300000_19.l0;
        Intrinsics.checkNotNull(commonRequestResponse);
        integratedLoginViewModel.cl1(baseAccountLoginFragment, commonRequestResponse, (SendCodeBySecUidOrTokenTransformer.Params) aLambdaS242S0300000_19.l1, null, false);
        if (!commonRequestResponse.rawErrorCodeList.contains(2015)) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context contextRequireContext = ((BaseAccountLoginFragment) aLambdaS242S0300000_19.l0).requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext, "验证码发送成功", null, null, 0, false, null, false, 252, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        String str;
        C795420V2b c795420V2b = (C795420V2b) obj;
        ((CreateSubAccountFragment) aLambdaS242S0300000_19.l2).Q.LIZJ();
        String str2 = ((CreateSubAccountFragment) aLambdaS242S0300000_19.l2).M;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("safe verify ticket is ");
        if (c795420V2b != null) {
            str = c795420V2b.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        AccountLog.LIZJ(str2, StringBuilderCache.release(sb));
        if (((CreateSubAccountFragment) aLambdaS242S0300000_19.l2).f8385t) {
            if (!TextUtils.isEmpty(c795420V2b.LIZ)) {
                ((Function1) aLambdaS242S0300000_19.l0).invoke(c795420V2b.LIZ);
            } else {
                ((Function0) aLambdaS242S0300000_19.l1).invoke();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        Map<Long, AigcBackgroundImageGenerateTask> mapEmptyMap;
        List<AigcBackgroundImageGenerateTask> listEmptyList;
        Collection collectionValues;
        Map<Long, AigcBackgroundImageGenerateTask> mapEmptyMap2;
        Map<Long, AigcBackgroundImageGenerateTaskMap> taskMap = ((CheckAigcBackgroundImageGenerateTaskListByEffectIDResponse) ((C1430760nE7) obj).data).getTaskMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = ((List) aLambdaS242S0300000_19.l0).iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (taskMap.containsKey(Long.valueOf(jLongValue))) {
                Map<Long, C788310UpO> map = ((LiveEffectAigcTaskManager) aLambdaS242S0300000_19.l2).LIZIZ;
                Long lValueOf = Long.valueOf(jLongValue);
                AigcBackgroundImageGenerateTaskMap aigcBackgroundImageGenerateTaskMap = taskMap.get(Long.valueOf(jLongValue));
                if (aigcBackgroundImageGenerateTaskMap == null || (mapEmptyMap2 = aigcBackgroundImageGenerateTaskMap.getTaskMap()) == null) {
                    mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                }
                map.put(lValueOf, new C788310UpO(mapEmptyMap2));
            }
            Long lValueOf2 = Long.valueOf(jLongValue);
            C788310UpO c788310UpO = (C788310UpO) ((LinkedHashMap) ((LiveEffectAigcTaskManager) aLambdaS242S0300000_19.l2).LIZIZ).get(Long.valueOf(jLongValue));
            if (c788310UpO == null || (mapEmptyMap = c788310UpO.LIZ) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            linkedHashMap.put(lValueOf2, mapEmptyMap);
            Map map2 = (Map) linkedHashMap.get(Long.valueOf(jLongValue));
            if (map2 == null || (collectionValues = map2.values()) == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(collectionValues)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            for (AigcBackgroundImageGenerateTask aigcBackgroundImageGenerateTask : listEmptyList) {
                if (aigcBackgroundImageGenerateTask.getStatus() == LiveEffectApi.AigcTaskStatus.FINISH.getValue()) {
                    ((LiveEffectAigcTaskManager) aLambdaS242S0300000_19.l2).LJFF(aigcBackgroundImageGenerateTask);
                } else if (aigcBackgroundImageGenerateTask.getStatus() == LiveEffectApi.AigcTaskStatus.RUNNING.getValue()) {
                    ((LiveEffectAigcTaskManager) aLambdaS242S0300000_19.l2).LIZIZ(aigcBackgroundImageGenerateTask.getEffectID(), aigcBackgroundImageGenerateTask.getTaskID());
                }
            }
        }
        InterfaceC788340UpR interfaceC788340UpR = (InterfaceC788340UpR) aLambdaS242S0300000_19.l1;
        if (interfaceC788340UpR != null) {
            interfaceC788340UpR.LIZ(linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        int iIntValue;
        String string;
        Integer numLIZIZ;
        String strLIZLLL;
        Integer numLIZ;
        VerifyFaceLiveResponse verifyFaceLiveResponse = (VerifyFaceLiveResponse) obj;
        C800990VNm c800990VNmLJJLIIIJLJLI = verifyFaceLiveResponse.LJJLIIIJLJLI();
        boolean z = false;
        if (c800990VNmLJJLIIIJLJLI != null && (numLIZ = c800990VNmLJJLIIIJLJLI.LIZ()) != null && numLIZ.intValue() == 1) {
            z = true;
        }
        if (z) {
            AccountLog.LIZJ("TwoStepAuthListFragment", "刷脸验证成功");
            InterfaceC800920VNf interfaceC800920VNf = ((OnTwoStepFaceLiveAuthResult) aLambdaS242S0300000_19.l2).b;
            if (interfaceC800920VNf != null) {
                C800990VNm c800990VNmLJJLIIIJLJLI2 = verifyFaceLiveResponse.LJJLIIIJLJLI();
                if (c800990VNmLJJLIIIJLJLI2 != null) {
                    strLIZLLL = c800990VNmLJJLIIIJLJLI2.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                interfaceC800920VNf.onSuccess(strLIZLLL);
            }
        } else {
            C800990VNm c800990VNmLJJLIIIJLJLI3 = verifyFaceLiveResponse.LJJLIIIJLJLI();
            if (c800990VNmLJJLIIIJLJLI3 != null && (numLIZIZ = c800990VNmLJJLIIIJLJLI3.LIZIZ()) != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = -1;
            }
            C800990VNm c800990VNmLJJLIIIJLJLI4 = verifyFaceLiveResponse.LJJLIIIJLJLI();
            if (c800990VNmLJJLIIIJLJLI4 == null || (string = c800990VNmLJJLIIIJLJLI4.LIZJ()) == null) {
                string = ((Context) aLambdaS242S0300000_19.l0).getString(R.string.__res_0x7f110878);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("刷脸失败-");
            sb.append(string);
            AccountLog.LIZJ("TwoStepAuthListFragment", StringBuilderCache.release(sb));
            DmtToast.makeNeutralToast((Context) aLambdaS242S0300000_19.l0, string).show();
            InterfaceC800920VNf interfaceC800920VNf2 = ((OnTwoStepFaceLiveAuthResult) aLambdaS242S0300000_19.l2).b;
            if (interfaceC800920VNf2 != null) {
                interfaceC800920VNf2.onError(Integer.valueOf(iIntValue), string);
            }
        }
        C0X1W.LIZ(((OnTwoStepFaceLiveAuthResult) aLambdaS242S0300000_19.l2).d);
        ((Ref.BooleanRef) aLambdaS242S0300000_19.l1).element = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        Map<Long, C785220UkP> mapLIZ;
        C785220UkP c785220UkP;
        Map<Long, C785220UkP> mapLIZ2;
        RoomChannelResp roomChannelResp = (RoomChannelResp) obj;
        if (roomChannelResp.status_code != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((LiveChatChannelShareCardHandler) aLambdaS242S0300000_19.l2).LIZLLL);
            sb.append(" responsecode ");
            sb.append(roomChannelResp.status_code);
            sb.append(' ');
            IMLog.i(StringBuilderCache.release(sb));
        } else {
            List<Message> list = (List) aLambdaS242S0300000_19.l0;
            List list2 = (List) aLambdaS242S0300000_19.l1;
            LiveChatChannelShareCardHandler liveChatChannelShareCardHandler = (LiveChatChannelShareCardHandler) aLambdaS242S0300000_19.l2;
            for (Message message : list) {
                C785210UkO c785210UkOLJJLIIIJLJLI = roomChannelResp.LJJLIIIJLJLI();
                if (c785210UkOLJJLIIIJLJLI != null && (mapLIZ = c785210UkOLJJLIIIJLJLI.LIZ()) != null && mapLIZ.containsKey(Long.valueOf(message.getMsgId()))) {
                    C785210UkO c785210UkOLJJLIIIJLJLI2 = roomChannelResp.LJJLIIIJLJLI();
                    if (c785210UkOLJJLIIIJLJLI2 != null && (mapLIZ2 = c785210UkOLJJLIIIJLJLI2.LIZ()) != null) {
                        c785220UkP = mapLIZ2.get(Long.valueOf(message.getMsgId()));
                    } else {
                        c785220UkP = null;
                    }
                    list2.add(new C20453114tq(liveChatChannelShareCardHandler, message, c785220UkP, true, 0L, 56));
                }
            }
            ((LiveChatChannelShareCardHandler) aLambdaS242S0300000_19.l2).LJIILJJIL((List) aLambdaS242S0300000_19.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        Map<Long, C785200UkN> mapLIZ;
        Map<Long, C785200UkN> mapLIZ2;
        Set<Long> setKeySet;
        C785200UkN c785200UkN;
        C1733000v5b c1733000v5bLIZ;
        ShareAwemeCommerceInfoResponse shareAwemeCommerceInfoResponse = (ShareAwemeCommerceInfoResponse) obj;
        if (shareAwemeCommerceInfoResponse != null) {
            C0UP9 c0up9LJJLIIIJLJLI = shareAwemeCommerceInfoResponse.LJJLIIIJLJLI();
            if (c0up9LJJLIIIJLJLI != null) {
                mapLIZ = c0up9LJJLIIIJLJLI.LIZ();
            } else {
                mapLIZ = null;
                if (shareAwemeCommerceInfoResponse != null) {
                }
            }
            C0UP9 c0up9LJJLIIIJLJLI2 = shareAwemeCommerceInfoResponse.LJJLIIIJLJLI();
            if (c0up9LJJLIIIJLJLI2 != null && (mapLIZ2 = c0up9LJJLIIIJLJLI2.LIZ()) != null && (setKeySet = mapLIZ2.keySet()) != null) {
                Map map = (Map) aLambdaS242S0300000_19.l0;
                List list = (List) aLambdaS242S0300000_19.l1;
                ShareAwemeAnchorCommerceInfoHandler shareAwemeAnchorCommerceInfoHandler = (ShareAwemeAnchorCommerceInfoHandler) aLambdaS242S0300000_19.l2;
                Iterator<T> it = setKeySet.iterator();
                while (it.hasNext()) {
                    long jLongValue = ((Number) it.next()).longValue();
                    if (mapLIZ != null) {
                        c785200UkN = mapLIZ.get(Long.valueOf(jLongValue));
                    } else {
                        c785200UkN = null;
                    }
                    Message message = (Message) map.get(String.valueOf(jLongValue));
                    if (c785200UkN != null && c785200UkN.LIZ() != null && message != null) {
                        if (c785200UkN != null) {
                            c1733000v5bLIZ = c785200UkN.LIZ();
                        } else {
                            c1733000v5bLIZ = null;
                        }
                        list.add(new C20453114tq(shareAwemeAnchorCommerceInfoHandler, message, c1733000v5bLIZ, true, 0L, 56));
                    }
                }
            }
        }
        ((ShareAwemeAnchorCommerceInfoHandler) aLambdaS242S0300000_19.l2).LJIILJJIL((List) aLambdaS242S0300000_19.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS242S0300000_19 aLambdaS242S0300000_19, Object obj) {
        String schema;
        WatchBallMatchResponse watchBallMatchResponse = (WatchBallMatchResponse) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WatchBallMatch request response = ");
        sb.append(watchBallMatchResponse);
        IMLog.i(StringBuilderCache.release(sb));
        if (IMExtensionsKt.isNonNullOrEmpty(watchBallMatchResponse.LJJLIIIJLJLI())) {
            DmtToast.makeNeutralToast((Context) aLambdaS242S0300000_19.l0, watchBallMatchResponse.LJJLIIIJLJLI()).show();
        } else if (watchBallMatchResponse.error_code == 0 && (schema = watchBallMatchResponse.getSchema()) != null && schema.length() != 0) {
            if (watchBallMatchResponse.LJJLIIIJLLLLLLLZ() != null) {
                WatchBallMatchTogetherRoute watchBallMatchTogetherRoute = (WatchBallMatchTogetherRoute) aLambdaS242S0300000_19.l2;
                String conversationId = ((Conversation) aLambdaS242S0300000_19.l1).getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                Map<String, String> mapLJJLIIIJLLLLLLLZ = watchBallMatchResponse.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNull(mapLJJLIIIJLLLLLLLZ);
                watchBallMatchTogetherRoute.sendWatchBallMatchCardMessage(conversationId, mapLJJLIIIJLLLLLLLZ);
            }
            ((WatchBallMatchTogetherRoute) aLambdaS242S0300000_19.l2).schemaAction((Context) aLambdaS242S0300000_19.l0, watchBallMatchResponse.getSchema());
        } else {
            DmtToast.makeNeutralToast((Context) aLambdaS242S0300000_19.l0, C0FEA.LIZ(R.string.__res_0x7f114d03)).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS242S0300000_19(C0VA1 c0va1, View view, C0VA2 c0va2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0va1;
        this.l1 = view;
        this.l2 = c0va2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS242S0300000_19(Function1 function1, Function1<? super BulletContainerView, Unit> function12, Context context, LuckyDogServiceProviderImpl luckyDogServiceProviderImpl) {
        super(1);
        this.$t = luckyDogServiceProviderImpl;
        this.l0 = function1;
        this.l1 = function12;
        this.l2 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS242S0300000_19(BaseAccountFlowFragment baseAccountFlowFragment, C794290Uz2 c794290Uz2, Step step, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseAccountFlowFragment;
        this.l1 = c794290Uz2;
        this.l2 = step;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS242S0300000_19(BaseAccountLoginFragment baseAccountLoginFragment, Scene scene, Step step, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseAccountLoginFragment;
        this.l1 = scene;
        this.l2 = step;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS242S0300000_19(Callback callback, Callback callback2, Ref.ObjectRef<Disposable> objectRef, GamecpCGLynxView gamecpCGLynxView) {
        super(1);
        this.$t = gamecpCGLynxView;
        this.l0 = callback;
        this.l1 = callback2;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS242S0300000_19(BaseAccountFlowFragment baseAccountFlowFragment, Scene scene, Step step, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseAccountFlowFragment;
        this.l1 = scene;
        this.l2 = step;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS242S0300000_19(UserLiveStatus userLiveStatus, User user, InterfaceC786330UmC interfaceC786330UmC, int i) {
        super(1);
        this.$t = i;
        this.l1 = userLiveStatus;
        this.l2 = user;
        this.l0 = interfaceC786330UmC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS242S0300000_19(View view, AbstractC814770Vqy abstractC814770Vqy, View view2, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l2 = abstractC814770Vqy;
        this.l0 = view2;
    }
}

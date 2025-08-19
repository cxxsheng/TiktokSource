package kotlin.jvm.internal;

import X.AbstractC797650VAq;
import X.C0UKC;
import X.C0VE7;
import X.C0VO9;
import X.C0VQK;
import X.C0W40;
import X.C0W64;
import X.C0X1W;
import X.C1027220cjF;
import X.C1319304zE;
import X.C20168413p1;
import X.C21619819cX;
import X.C2180708Zm;
import X.C2180808Zn;
import X.C244200qD;
import X.C405210Fnw;
import X.C675920QWl;
import X.C775240UMl;
import X.C793040Ux1;
import X.C793050Ux2;
import X.C797610VAm;
import X.C797620VAn;
import X.C798060VCf;
import X.C798300VDd;
import X.C798320VDf;
import X.C798360VDj;
import X.C801500VPl;
import X.C806830VeA;
import X.C809310ViA;
import X.C809550ViY;
import X.C809720Vip;
import X.C812910Vny;
import X.C813270VoY;
import X.C813280VoZ;
import X.C813300Vob;
import X.C813360Voh;
import X.C815390Vry;
import X.C947440aeZ;
import X.InterfaceC784100Uib;
import X.InterfaceC809860Vj3;
import Y.ACListenerS12S0400000_19;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS20S0300000_19;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS114S0200000_19;
import Y.AContinuationS186S0300000_19;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.bytedance.android.sdk.bdticketguard.AttestationLocalException;
import com.bytedance.android.sdk.bdticketguard.MainTicketGuardManager;
import com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper;
import com.bytedance.android.sdk.bdticketguard.TicketGuardManager;
import com.bytedance.android.sdk.bdticketguard.key.TeeKeyHelper;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.IDuxInfoPanelActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.login.loginpriority.IntegratedLoginMethod;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyProtocolComponent;
import com.ss.android.ugc.aweme.account.business.ui.PrivacyDialogShowScene;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings;
import com.ss.android.ugc.aweme.account.preload.AccountPreloadManager;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.ui.dialog.ForceUpdateDialog;
import com.ss.android.ugc.aweme.account.utils.LifecycleHelpersKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cocreate.util.CoCreatorRuleInfoPanelHelper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.ordershow.event.CommentCardShowEvent;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.openplatform.entity.SwitchUserInfo;
import com.ss.android.ugc.aweme.openplatform.ui.SwitchAccountDataProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.cocreator.FeedCoCreatorInfo;
import com.ss.android.ugc.aweme.services.cocreator.ICoCreatorService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.user.UserManager;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.flow.api.IFlowBizService;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.CommerceLabelStruct;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS293S0300000_19 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS293S0300000_19(C815390Vry c815390Vry, VideoItemParams videoItemParams, View view, int i) {
        super(0);
        this.$t = i;
        this.l2 = c815390Vry;
        this.l0 = videoItemParams;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS293S0300000_19(Activity activity, C809310ViA c809310ViA, C0VQK c0vqk, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l2 = c809310ViA;
        this.l1 = c0vqk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS293S0300000_19(Context context, InterfaceC809860Vj3 interfaceC809860Vj3, ICoCreatorService iCoCreatorService, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = interfaceC809860Vj3;
        this.l2 = iCoCreatorService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS293S0300000_19(LifecycleOwner lifecycleOwner, LifecycleOwner lifecycleOwner2, Function1<? super Map<Integer, ? extends Object>, Unit> function1, Map<Integer, Object> map) {
        super(0);
        this.$t = map;
        this.l1 = lifecycleOwner;
        this.l0 = lifecycleOwner2;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS293S0300000_19(TicketGuardManager ticketGuardManager, Function0 function0, Function2 function2, int i) {
        super(0);
        this.$t = i;
        this.l2 = ticketGuardManager;
        this.l0 = function0;
        this.l1 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS293S0300000_19(ForceUpdateDialog forceUpdateDialog, Context context, BaseAccountFlowFragment baseAccountFlowFragment, int i) {
        super(0);
        this.$t = i;
        this.l2 = forceUpdateDialog;
        this.l0 = context;
        this.l1 = baseAccountFlowFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS293S0300000_19(User user, User user2, UserManager userManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = user;
        this.l1 = user2;
        this.l2 = userManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS293S0300000_19(ArrayList arrayList, ArrayList<InterfaceC784100Uib> arrayList2, ITask.State state, ITask.State state2) {
        super(0);
        this.$t = state2;
        this.l1 = arrayList;
        this.l2 = arrayList2;
        this.l0 = state;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS293S0300000_19(List list, List<? extends IAccountUserService.IAccountUserChangeListener> list2, User user, User user2) {
        super(0);
        this.$t = user2;
        this.l0 = list;
        this.l2 = list2;
        this.l1 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS293S0300000_19(Function1 function1, Function1<? super AbstractC797650VAq, Unit> function12, PrivacyDialogShowScene privacyDialogShowScene, AccountPrivacyProtocolComponent accountPrivacyProtocolComponent) {
        super(0);
        this.$t = accountPrivacyProtocolComponent;
        this.l0 = function1;
        this.l1 = function12;
        this.l2 = privacyDialogShowScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS293S0300000_19(Function1 function1, Function1<? super Function1<? super Boolean, Boolean>, Unit> function12, Ref.ObjectRef<Object> objectRef, C0UKC c0ukc) {
        super(0);
        this.$t = c0ukc;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = objectRef;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS293S0300000_19 aLambdaS293S0300000_19) {
        final LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS293S0300000_19.l1;
        final Function1 function1 = (Function1) aLambdaS293S0300000_19.l0;
        final Map map = (Map) aLambdaS293S0300000_19.l2;
        C0VO9.LIZJ(new Runnable() { // from class: X.0VDr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LifecycleHelpersKt.LIZJ(lifecycleOwner, (C0V6E) AccountPreloadManager.LIZ.getValue());
                function1.invoke(map);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, X.1GHp] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS293S0300000_19 aLambdaS293S0300000_19) {
        ((Function1) aLambdaS293S0300000_19.l1).invoke(AFLambdaS377S0000000_19.get$arr$(12));
        ((Ref.ObjectRef) aLambdaS293S0300000_19.l2).element = C947440aeZ.LIZIZ(CameraPositionSearchWaitTime.DEFAULT, new ALambdaS850S0100000_19((C0UKC) aLambdaS293S0300000_19.l0, 16));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS293S0300000_19 aLambdaS293S0300000_19) {
        ((C806830VeA) aLambdaS293S0300000_19.l2).LIZIZ = SetsKt__SetsJVMKt.setOf((C801500VPl) aLambdaS293S0300000_19.l1);
        C806830VeA.LIZLLL((C806830VeA) aLambdaS293S0300000_19.l2, CollectionsKt__CollectionsJVMKt.listOf((C801500VPl) aLambdaS293S0300000_19.l1), (User) aLambdaS293S0300000_19.l0, null, true, 4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS293S0300000_19 aLambdaS293S0300000_19) {
        Iterator it = new ArrayList(((UserManager) aLambdaS293S0300000_19.l2).a).iterator();
        while (it.hasNext()) {
            ((IAccountUserService.IAccountUserChangeListener) it.next()).onUserInfoUpdate((User) aLambdaS293S0300000_19.l1, (User) aLambdaS293S0300000_19.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS293S0300000_19 aLambdaS293S0300000_19) {
        if (Intrinsics.areEqual((User) aLambdaS293S0300000_19.l0, (User) aLambdaS293S0300000_19.l1)) {
            ((UserManager) aLambdaS293S0300000_19.l2).LJII(null, (User) aLambdaS293S0300000_19.l1);
        } else {
            ((UserManager) aLambdaS293S0300000_19.l2).LJII((User) aLambdaS293S0300000_19.l0, (User) aLambdaS293S0300000_19.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS293S0300000_19 aLambdaS293S0300000_19) {
        IFlowBizService.DefaultImpls.doFlowInit$default(IFlowBizService.Companion.get(), "FeedFlowPresenter", false, false, new ALambdaS357S0300000_48((C815390Vry) aLambdaS293S0300000_19.l2, (VideoItemParams) aLambdaS293S0300000_19.l1, (Bundle) aLambdaS293S0300000_19.l0, 4), 6, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS293S0300000_19 aLambdaS293S0300000_19) {
        String str;
        Function1 function1 = (Function1) aLambdaS293S0300000_19.l0;
        PrivacyDialogShowScene privacyDialogShowScene = (PrivacyDialogShowScene) aLambdaS293S0300000_19.l1;
        Intrinsics.checkNotNull(privacyDialogShowScene);
        C797620VAn c797620VAn = (C797620VAn) ((AccountPrivacyProtocolComponent) aLambdaS293S0300000_19.l2).getUiStateDiffer().LIZ();
        if (c797620VAn != null) {
            str = c797620VAn.LJ;
        } else {
            str = null;
        }
        function1.invoke(new C797610VAm(privacyDialogShowScene, str));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS293S0300000_19 aLambdaS293S0300000_19) {
        SwitchUserInfo switchUserInfoLIZ;
        SwitchAccountDataProvider switchAccountDataProvider = (SwitchAccountDataProvider) aLambdaS293S0300000_19.l2;
        List<C801500VPl> list = (List) aLambdaS293S0300000_19.l1;
        User user = (User) aLambdaS293S0300000_19.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C801500VPl c801500VPl : list) {
            if (Intrinsics.areEqual(c801500VPl.LJII(), user.getSecUid())) {
                switchUserInfoLIZ = new SwitchUserInfo(c801500VPl.LJIIIZ(), c801500VPl.LJII(), c801500VPl.LJFF(), user.getBindPhone(), c801500VPl.LIZJ(), Boolean.valueOf(c801500VPl.LJIIJJI()));
            } else {
                SwitchUserInfo.Companion.getClass();
                switchUserInfoLIZ = C809720Vip.LIZ(c801500VPl);
            }
            arrayList.add(switchUserInfoLIZ);
        }
        switchAccountDataProvider.LIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS293S0300000_19 aLambdaS293S0300000_19) {
        Iterator it = ((ArrayList) aLambdaS293S0300000_19.l1).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            try {
                ((InterfaceC784100Uib) it.next()).LIZ((ITask.State) aLambdaS293S0300000_19.l2, (ITask.State) aLambdaS293S0300000_19.l0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.co.im.TaskStateMachine$notifyTaskStateChange$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("TaskStateMachine", "notifyTaskStateChange error:" + e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS293S0300000_19 aLambdaS293S0300000_19) {
        for (IAccountUserService.IAccountUserChangeListener iAccountUserChangeListener : (List) aLambdaS293S0300000_19.l0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            iAccountUserChangeListener.onUserSwitched((User) aLambdaS293S0300000_19.l2, (User) aLambdaS293S0300000_19.l1);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 > 10) {
                AccountLoginConsumeSettings accountLoginConsumeSettings = AccountLoginConsumeSettings.LIZ;
                String listenerTag = iAccountUserChangeListener.getListenerTag();
                Intrinsics.checkNotNullExpressionValue(listenerTag, "getListenerTag(...)");
                accountLoginConsumeSettings.getClass();
                AccountLoginConsumeSettings.LIZLLL(jCurrentTimeMillis2, "user_manager_change_listener", listenerTag, "");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS293S0300000_19 aLambdaS293S0300000_19) {
        Keva.getRepo("aweme_verify_info").clear();
        ArrayList arrayList = new ArrayList(((UserManager) aLambdaS293S0300000_19.l2).a);
        if (AccountLoginConsumeSettings.LJFF()) {
            AccountLoginConsumeSettings.LIZ.LIZ("user_manager_change", new ALambdaS293S0300000_19((List) arrayList, (List<? extends IAccountUserService.IAccountUserChangeListener>) aLambdaS293S0300000_19.l1, (User) aLambdaS293S0300000_19.l0, (User) 14));
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((IAccountUserService.IAccountUserChangeListener) it.next()).onUserSwitched((User) aLambdaS293S0300000_19.l1, (User) aLambdaS293S0300000_19.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS293S0300000_19 aLambdaS293S0300000_19) {
        String str = C244200qD.LIZ;
        String str2 = C244200qD.LIZ;
        if (StringExtKt.isNotNullOrEmpty(str2)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str2);
            lightenImageRequestBuilderLoad.with(((C815390Vry) aLambdaS293S0300000_19.l2).getQContext().context());
            final C815390Vry c815390Vry = (C815390Vry) aLambdaS293S0300000_19.l2;
            lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0Ve8
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap != null && bitmap.getWidth() > 0 && bitmap != null && bitmap.getHeight() > 0) {
                        c815390Vry.getQuery().LJIIJ(R.id.i_1_res_0x7f0a3fcd).LJIILJJIL(bitmap);
                    }
                }
            });
        }
        View viewLJJIJL = ((C815390Vry) aLambdaS293S0300000_19.l2).getQuery().LJJIJL();
        if (viewLJJIJL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIJL, new ACListenerS20S0300000_19((View) aLambdaS293S0300000_19.l1, (C815390Vry) aLambdaS293S0300000_19.l2, (VideoItemParams) aLambdaS293S0300000_19.l0, 3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS293S0300000_19 aLambdaS293S0300000_19) throws JSONException {
        C812910Vny.LIZ("TicketGuardManager", "commonInit thread start");
        if (((TicketGuardManager) aLambdaS293S0300000_19.l2).LIZJ.compareAndSet(false, true)) {
            C812910Vny.LIZ("TicketGuardManager", "commonInit init ttnet and monitor launch");
            ((TicketGuardManager) aLambdaS293S0300000_19.l2).getClass();
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.sdk.bdticketguard.TicketGuardInjectManager").getMethod("tryInit", new Class[0]), null, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sd.bdticketguard.TicketGuardManager", "tryUseTTNet", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                C812910Vny.LIZ("TicketGuardManager", message);
            }
            KProperty[] kPropertyArr = TicketGuardEventHelper.LIZ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdk_aid", 31749);
            jSONObject.put("sdk_version", "2.1.15-rc.44");
            TicketGuardEventHelper.onEvent("sdk_session_launch", jSONObject);
        }
        ((Function0) aLambdaS293S0300000_19.l0).invoke();
        ((TicketGuardManager) aLambdaS293S0300000_19.l2).LJJI((Function2) aLambdaS293S0300000_19.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS293S0300000_19 aLambdaS293S0300000_19) {
        int i;
        C0X1W.LIZJ(((IntegratedLoginMethod) aLambdaS293S0300000_19.l2).LIZ.w4());
        C798300VDd c798300VDd = C798360VDj.LIZ;
        Job job = (Job) ((Ref.ObjectRef) aLambdaS293S0300000_19.l1).element;
        int i2 = 1;
        if (job != null && !job.isActive()) {
            i = 1;
        } else {
            i = 0;
        }
        Job job2 = (Job) ((Ref.ObjectRef) aLambdaS293S0300000_19.l0).element;
        if (job2 == null || job2.isActive()) {
            i2 = 0;
        }
        if (c798300VDd.LIZIZ) {
            C798320VDf c798320VDf = c798300VDd.LIZLLL;
            if (c798320VDf != null) {
                c798320VDf.LJ = i;
            }
            C798060VCf c798060VCf = c798300VDd.LJ;
            if (c798060VCf != null) {
                c798060VCf.LIZLLL = i2;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS293S0300000_19 aLambdaS293S0300000_19) {
        ForceUpdateDialog forceUpdateDialog = (ForceUpdateDialog) aLambdaS293S0300000_19.l2;
        Context context = (Context) aLambdaS293S0300000_19.l0;
        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.account.ui.dialog.ForceUpdateDialog$show$1$contentConfig$1$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        };
        forceUpdateDialog.getClass();
        Task.callInBackground(new ACallableS114S0200000_19(bDNetworkTagContextProviderAdapter, forceUpdateDialog, 3)).continueWith(new AContinuationS186S0300000_19(forceUpdateDialog, context, bDNetworkTagContextProviderAdapter, 3));
        C675920QWl c675920QWl = ((ForceUpdateDialog) aLambdaS293S0300000_19.l2).LIZLLL;
        if (c675920QWl != null) {
            c675920QWl.setButtonState(AccountActionState.LOADING);
        }
        ForceUpdateDialog.LIZIZ((BaseAccountFlowFragment) aLambdaS293S0300000_19.l1, "update", ((ForceUpdateDialog) aLambdaS293S0300000_19.l2).LJ.getValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS293S0300000_19 aLambdaS293S0300000_19) throws Throwable {
        Object objCreateFailure;
        String strLJIILJJIL;
        boolean z;
        MainTicketGuardManager mainTicketGuardManager = (MainTicketGuardManager) aLambdaS293S0300000_19.l2;
        C813300Vob c813300Vob = (C813300Vob) aLambdaS293S0300000_19.l1;
        C813360Voh c813360Voh = (C813360Voh) aLambdaS293S0300000_19.l0;
        mainTicketGuardManager.getClass();
        try {
            objCreateFailure = c813360Voh.LIZLLL.LIZ(c813300Vob, c813360Voh);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.MainTicketGuardManager", "prepareAttestationRequest", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C813270VoY c813270VoY = null;
        boolean z2 = true;
        if (mainTicketGuardManager.LJII != null) {
            strLJIILJJIL = mainTicketGuardManager.LJII;
            if (strLJIILJJIL == null) {
                Intrinsics.throwNpe();
            }
            th = null;
        } else {
            try {
                mainTicketGuardManager.LJJJ().getClass();
                strLJIILJJIL = TeeKeyHelper.LJIILJJIL(c813300Vob, c813360Voh);
                if (strLJIILJJIL.length() > 0) {
                    mainTicketGuardManager.LJII = strLJIILJJIL;
                }
                th = null;
            } catch (Throwable th2) {
                th = th2;
                CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.MainTicketGuardManager", "prepareAttestationRequest", "java/lang/Throwable", ProfileManager.VERSION);
                strLJIILJJIL = "";
            }
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            c813270VoY = (C813270VoY) objCreateFailure;
        } else {
            c813300Vob.LJIJI = Result.m1869exceptionOrNullimpl(objCreateFailure);
        }
        if (strLJIILJJIL.length() <= 0 && c813270VoY == null) {
            if (th == null) {
                throw new AttestationLocalException(-1104, "Cert chain is empty without alternate params", null);
            }
            throw th;
        }
        StringBuilder sb = new StringBuilder("[Attestation] prepareAttestationRequest, certChain=");
        if (strLJIILJJIL.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", alternateRequestParams=");
        if (c813270VoY == null) {
            z2 = false;
        }
        sb.append(z2);
        C812910Vny.LIZIZ("MainTicketGuardManager", sb.toString());
        if (c813270VoY != null) {
            c813300Vob.LJIILIIL = SetsKt___SetsKt.plus(c813300Vob.LJIILIIL, c813270VoY.LIZ);
        }
        if (th != null) {
            c813300Vob.LJIILIIL = SetsKt___SetsKt.plus(c813300Vob.LJIILIIL, "cert_chain");
        }
        c813300Vob.LJIIL = th;
        return new C813280VoZ(c813360Voh.LIZ, c813360Voh.LIZJ, c813360Voh.LIZIZ, strLJIILJJIL, c813270VoY);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS293S0300000_19 r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS293S0300000_19.invoke$4(kotlin.jvm.internal.ALambdaS293S0300000_19):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS293S0300000_19 aLambdaS293S0300000_19) {
        VideoItemParams videoItemParams;
        String extra;
        String aid;
        String str;
        String strOptString;
        String strOptString2;
        String strOptString3;
        Aweme aweme;
        Aweme aweme2;
        VideoItemParams videoItemParams2;
        Aweme aweme3;
        VideoItemParams videoItemParams3;
        VideoItemParams videoItemParams4;
        VideoItemParams videoItemParams5;
        Aweme aweme4;
        VideoItemParams videoItemParams6;
        Aweme aweme5;
        AnchorInfo anchorInfo;
        String str2;
        Aweme aweme6;
        View viewLJJIJL = ((C0W40) aLambdaS293S0300000_19.l2).getQuery().LJIIJ(R.id.zx__res_0x7f0aa8e9).LJJIJL();
        QModel qModel = (QModel) aLambdaS293S0300000_19.l1;
        String authorUid = null;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams != null && (aweme6 = videoItemParams.getAweme()) != null && aweme6.getEcomTopStoreLabel() != null) {
            if (viewLJJIJL != null) {
                CJPayViewExtensionsKt.setMargins(viewLJJIJL, 0, 0, CJPayKotlinExtensionsKt.dp2px(((C0W40) aLambdaS293S0300000_19.l2).getQContext().context(), 6.0f), 0);
            }
        } else if (viewLJJIJL != null) {
            CJPayViewExtensionsKt.setMargins(viewLJJIJL, 0, 0, 0, 0);
        }
        TextView textView = (TextView) ((C0W40) aLambdaS293S0300000_19.l2).getQuery().LJIIJ(R.id.jkx).LJJIJL();
        CommerceLabelStruct commerceLabelStruct = (CommerceLabelStruct) aLambdaS293S0300000_19.l0;
        if (commerceLabelStruct != null && (str2 = commerceLabelStruct.labelText) != null && StringUtilsKt.isNonNullOrEmpty(str2) && textView != null) {
            textView.setText(str2);
        }
        C0W40 c0w40 = (C0W40) aLambdaS293S0300000_19.l2;
        QModel qModel2 = (QModel) aLambdaS293S0300000_19.l1;
        if ((qModel2 instanceof VideoItemParams) && (videoItemParams6 = (VideoItemParams) qModel2) != null && (aweme5 = videoItemParams6.getAweme()) != null && (anchorInfo = aweme5.getAnchorInfo()) != null) {
            extra = anchorInfo.getExtra();
        } else {
            extra = null;
        }
        JSONObject jSONObjectLJJJJLI = c0w40.LJJJJLI(extra);
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS12S0400000_19((C0W40) aLambdaS293S0300000_19.l2, (CommerceLabelStruct) aLambdaS293S0300000_19.l0, jSONObjectLJJJJLI, (QModel) aLambdaS293S0300000_19.l1, 2));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
        QModel qModel3 = (QModel) aLambdaS293S0300000_19.l1;
        if ((qModel3 instanceof VideoItemParams) && (videoItemParams5 = (VideoItemParams) qModel3) != null && (aweme4 = videoItemParams5.getAweme()) != null) {
            aid = aweme4.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        CommerceLabelStruct commerceLabelStruct2 = (CommerceLabelStruct) aLambdaS293S0300000_19.l0;
        if (commerceLabelStruct2 != null) {
            str = commerceLabelStruct2.labelText;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("tag_name", str);
        if (jSONObjectLJJJJLI != null) {
            strOptString = jSONObjectLJJJJLI.optString("product_id");
        } else {
            strOptString = null;
        }
        eventMapBuilderNewBuilder.appendParam("product_id", strOptString);
        if (jSONObjectLJJJJLI != null) {
            strOptString2 = jSONObjectLJJJJLI.optString(MiPushMessage.KEY_TITLE);
        } else {
            strOptString2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("product_name", strOptString2);
        if (jSONObjectLJJJJLI != null) {
            strOptString3 = jSONObjectLJJJJLI.optString("elastic_title");
        } else {
            strOptString3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("cart_name", strOptString3);
        C0W64 shareEventDataService = C1027220cjF.LIZIZ().getShareEventDataService();
        QModel qModel4 = (QModel) aLambdaS293S0300000_19.l1;
        if ((qModel4 instanceof VideoItemParams) && (videoItemParams4 = (VideoItemParams) qModel4) != null) {
            aweme = videoItemParams4.getAweme();
        } else {
            aweme = null;
        }
        eventMapBuilderNewBuilder.appendParam("tag_video_type", shareEventDataService.LJIIJJI(aweme));
        C0W64 shareEventDataService2 = C1027220cjF.LIZIZ().getShareEventDataService();
        QModel qModel5 = (QModel) aLambdaS293S0300000_19.l1;
        if ((qModel5 instanceof VideoItemParams) && (videoItemParams3 = (VideoItemParams) qModel5) != null) {
            aweme2 = videoItemParams3.getAweme();
        } else {
            aweme2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("shop_id", shareEventDataService2.LJII(aweme2));
        QModel qModel6 = (QModel) aLambdaS293S0300000_19.l1;
        if ((qModel6 instanceof VideoItemParams) && (videoItemParams2 = (VideoItemParams) qModel6) != null && (aweme3 = videoItemParams2.getAweme()) != null) {
            authorUid = aweme3.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("is_warm_video", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_friends_ecom_tag", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ecom.friend.EcomTagFriendPresenter", "com.ss.android.ugc.aweme.feed.ecom.friend.EcomTagFriendPresenter$updateFriend$1", "invoke", "()V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS293S0300000_19 aLambdaS293S0300000_19) {
        boolean z;
        int iMin;
        Aweme aweme;
        SimplePromotion promotion;
        String title;
        VideoItemParams videoItemParams;
        C809550ViY c809550ViY = (C809550ViY) aLambdaS293S0300000_19.l2;
        c809550ViY.q = c809550ViY.getQuery().LJIIJ(R.id.sp6).LJJIJIL();
        C809550ViY c809550ViY2 = (C809550ViY) aLambdaS293S0300000_19.l2;
        c809550ViY2.r = (TextView) c809550ViY2.getQuery().LJIIJ(R.id.sp__res_0x7f0a7b8b).LJJIJIL();
        C809550ViY c809550ViY3 = (C809550ViY) aLambdaS293S0300000_19.l2;
        c809550ViY3.s = (TextView) c809550ViY3.getQuery().LJIIJ(R.id.sp7).LJJIJIL();
        C809550ViY c809550ViY4 = (C809550ViY) aLambdaS293S0300000_19.l2;
        c809550ViY4.f2341t = c809550ViY4.getQuery().LJIIJ(R.id.sp4).LJJIJIL();
        C809550ViY c809550ViY5 = (C809550ViY) aLambdaS293S0300000_19.l2;
        c809550ViY5.u = (RecyclerView) c809550ViY5.getQuery().LJIIJ(R.id.sp5).LJJIJIL();
        C809550ViY c809550ViY6 = (C809550ViY) aLambdaS293S0300000_19.l2;
        c809550ViY6.v = c809550ViY6.getQuery().LJIIJ(R.id.sp8).LJJIJIL();
        Context context = ((C809550ViY) aLambdaS293S0300000_19.l2).getQContext().context();
        View view = ((C809550ViY) aLambdaS293S0300000_19.l2).q;
        String productId = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardContainer");
            view = null;
        }
        view.animate().cancel();
        View view2 = ((C809550ViY) aLambdaS293S0300000_19.l2).q;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardContainer");
            view2 = null;
        }
        view2.setTranslationX(-UIUtils.getScreenWidth(context));
        int screenWidth = UIUtils.getScreenWidth(context);
        int iDip2Px = (int) UIUtils.dip2Px(context, 105.0f);
        if (screenWidth < DimensUtilKt.getDp(Float.valueOf(365.0f))) {
            z = true;
        } else {
            z = false;
        }
        View view3 = ((C809550ViY) aLambdaS293S0300000_19.l2).q;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardContainer");
            view3 = null;
        }
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (z) {
            iMin = (int) UIUtils.dip2Px(context, 225.0f);
        } else {
            iMin = Math.min(screenWidth - iDip2Px, (int) UIUtils.dip2Px(context, 270.0f));
        }
        layoutParams.width = iMin;
        RecyclerView recyclerView = ((C809550ViY) aLambdaS293S0300000_19.l2).u;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentRecyclerView");
            recyclerView = null;
        }
        recyclerView.setTranslationY(0.0f);
        View view4 = ((C809550ViY) aLambdaS293S0300000_19.l2).v;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentCardContainer");
            view4 = null;
        }
        view4.setVisibility(0);
        View view5 = ((C809550ViY) aLambdaS293S0300000_19.l2).v;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentCardContainer");
            view5 = null;
        }
        view5.setAlpha(1.0f);
        QModel qModel = (QModel) aLambdaS293S0300000_19.l1;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        C809550ViY c809550ViY7 = (C809550ViY) aLambdaS293S0300000_19.l2;
        C793040Ux1 c793040Ux1 = new C793040Ux1(context, aweme);
        List<C793050Ux2> data = ((C809550ViY) aLambdaS293S0300000_19.l2).x;
        Intrinsics.checkNotNullParameter(data, "data");
        ((LinkedHashMap) c793040Ux1.d).clear();
        ((ArrayList) c793040Ux1.c).clear();
        ((ArrayList) c793040Ux1.c).addAll(data);
        c809550ViY7.w = c793040Ux1;
        RecyclerView recyclerView2 = ((C809550ViY) aLambdaS293S0300000_19.l2).u;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentRecyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(((C809550ViY) aLambdaS293S0300000_19.l2).w);
        ((C20168413p1) ViewModelProviders.of((FragmentActivity) aLambdaS293S0300000_19.l0).get(C20168413p1.class)).a.observe((FragmentActivity) aLambdaS293S0300000_19.l0, new C1319304zE(new ALambdaS903S0100000_19((C809550ViY) aLambdaS293S0300000_19.l2, 463)));
        if (aweme != null) {
            promotion = aweme.getPromotion();
        } else {
            promotion = null;
        }
        TextView textView = ((C809550ViY) aLambdaS293S0300000_19.l2).r;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProductTitle");
            textView = null;
        }
        if (promotion != null) {
            title = promotion.getTitle();
        } else {
            title = null;
        }
        textView.setText(title);
        View view6 = ((C809550ViY) aLambdaS293S0300000_19.l2).f2341t;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCloseBtn");
            view6 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS40S0100000_2((C809550ViY) aLambdaS293S0300000_19.l2, 2121));
        CommentCardShowEvent commentCardShowEvent = new CommentCardShowEvent("shortcut_comment_card_show_v2");
        commentCardShowEvent.LJJJJZ = C405210Fnw.LIZ(aweme);
        if (promotion != null) {
            productId = promotion.getProductId();
        }
        commentCardShowEvent.LJJJJZI = productId;
        commentCardShowEvent.post();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS293S0300000_19 aLambdaS293S0300000_19) {
        boolean z;
        CoCreatorRuleInfoPanelHelper.BottomActionViewStyle bottomActionViewStyle;
        IDuxInfoPanelActionView c2180808Zn;
        View viewInflate;
        int i;
        float f;
        DisplayMetrics displayMetrics;
        int iRoundToInt;
        float f2;
        DisplayMetrics displayMetrics2;
        float f3;
        DisplayMetrics displayMetrics3;
        float f4;
        DisplayMetrics displayMetrics4;
        int i2;
        int i3;
        Context context = (Context) aLambdaS293S0300000_19.l0;
        InterfaceC809860Vj3 interfaceC809860Vj3 = (InterfaceC809860Vj3) aLambdaS293S0300000_19.l1;
        FeedCoCreatorInfo coSettingsData = ((ICoCreatorService) aLambdaS293S0300000_19.l2).getCoSettingsData();
        if (coSettingsData.getEntryStatus() == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        if (z) {
            bottomActionViewStyle = CoCreatorRuleInfoPanelHelper.BottomActionViewStyle.FEED_WITH_PERMISSION;
        } else {
            bottomActionViewStyle = CoCreatorRuleInfoPanelHelper.BottomActionViewStyle.FEED_WITHOUT_PERMISSION;
        }
        boolean zLIZ = C21619819cX.LIZ();
        if (C775240UMl.LIZIZ[bottomActionViewStyle.ordinal()] == 1) {
            c2180808Zn = new C2180708Zm(context, zLIZ);
        } else {
            c2180808Zn = new C2180808Zn(context, zLIZ);
        }
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(context, null, null, false, false, 30, null);
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(context, 0);
        ImageView topImgView = duxInfoPanelView.getTopImgView();
        topImgView.setImageResource(R.drawable.__res_0x7f0840a1);
        ViewGroup.LayoutParams layoutParams = topImgView.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 1;
            layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 180, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topImgView, layoutParams);
        String string = context.getString(R.string.__res_0x7f111565);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duxInfoPanelView.setTitle(string);
        duxInfoPanelView.setDesc(context.getString(R.string.__res_0x7f111562));
        if (!zLIZ) {
            duxInfoPanelView.setTitleTextSpec(DuxTextView.TextSpec.H3);
            duxInfoPanelView.setDescTextSpec(DuxTextView.TextSpec.P1);
        }
        if (zLIZ) {
            viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1dc4, (ViewGroup) null);
            int iLIZJ = C21619819cX.LIZJ(32, true);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.d0s);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = iLIZJ;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width = iLIZJ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.d0t);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().height = iLIZJ;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().width = iLIZJ;
            if (C21619819cX.LIZIZ() == FeedFontMode.SCALE_130) {
                int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 45, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (zIsLogin) {
                    i3 = 8;
                } else {
                    i3 = 16;
                }
                viewInflate.setPadding(iRoundToInt2, iRoundToInt3, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 59, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                int iRoundToInt5 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (zIsLogin) {
                    i2 = 8;
                } else {
                    i2 = 16;
                }
                viewInflate.setPadding(iRoundToInt4, iRoundToInt5, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            Intrinsics.checkNotNull(viewInflate);
        } else {
            viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1dc3, (ViewGroup) null);
            int iRoundToInt6 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (zIsLogin) {
                i = 8;
            } else {
                i = 16;
            }
            viewInflate.setPadding(0, iRoundToInt6, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            Intrinsics.checkNotNull(viewInflate);
        }
        DuxInfoPanelView.D1(duxInfoPanelView, viewInflate);
        if (zIsLogin) {
            duxInfoPanelView.setBottomActionView(c2180808Zn, true);
        }
        builder.content(duxInfoPanelView);
        builder.allowHeaderFloating(true);
        builder.header(basicPanelDefaultHeader);
        if (!zLIZ) {
            if (zIsLogin) {
                f4 = 443;
                displayMetrics4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f4 = 371;
                displayMetrics4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, displayMetrics4));
        } else {
            int i4 = C775240UMl.LIZ[C21619819cX.LIZIZ().ordinal()];
            if (i4 != 1) {
                if (i4 != 2) {
                    if (zIsLogin) {
                        f3 = 516;
                        displayMetrics3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                    } else {
                        f3 = 441;
                        displayMetrics3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                    }
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, displayMetrics3));
                } else {
                    if (zIsLogin) {
                        f2 = 492;
                        displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                    } else {
                        f2 = 417;
                        displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                    }
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, displayMetrics2));
                }
            } else {
                if (zIsLogin) {
                    f = 443;
                    displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                } else {
                    f = 371;
                    displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                }
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
            }
        }
        builder.maxPanelHeight(iRoundToInt, true);
        DuxBasicPanel duxBasicPanelBuild = builder.build();
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(duxBasicPanelBuild, 2062));
        if (c2180808Zn instanceof C2180708Zm) {
            C2180708Zm c2180708Zm = (C2180708Zm) c2180808Zn;
            String string2 = c2180708Zm.getContext().getString(R.string.__res_0x7f111563);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(duxBasicPanelBuild, 2063);
            c2180708Zm.a.setText(string2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2180708Zm.a, aCListenerS40S0100000_2);
            String string3 = c2180708Zm.getContext().getString(R.string.__res_0x7f111564);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(duxBasicPanelBuild, interfaceC809860Vj3, 506);
            c2180708Zm.b.setText(string3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2180708Zm.b, aCListenerS16S0200000_2);
        } else if (c2180808Zn instanceof C2180808Zn) {
            C2180808Zn c2180808Zn2 = (C2180808Zn) c2180808Zn;
            String withoutPermissionReason = coSettingsData.getWithoutPermissionReason();
            if (withoutPermissionReason == null) {
                withoutPermissionReason = c2180808Zn2.getContext().getString(R.string.__res_0x7f11155d);
                Intrinsics.checkNotNullExpressionValue(withoutPermissionReason, "getString(...)");
            }
            c2180808Zn2.a.setText(withoutPermissionReason);
        }
        if (context instanceof FragmentActivity) {
            duxBasicPanelBuild.show(((FragmentActivity) context).getSupportFragmentManager(), "CoCreateRulePanel");
            interfaceC809860Vj3.LIZIZ(z);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS293S0300000_19(MainTicketGuardManager mainTicketGuardManager, C813300Vob c813300Vob, C813360Voh c813360Voh, int i) {
        super(0);
        this.$t = i;
        this.l2 = mainTicketGuardManager;
        this.l1 = c813300Vob;
        this.l0 = c813360Voh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS293S0300000_19(C806830VeA c806830VeA, C801500VPl c801500VPl, User user, int i) {
        super(0);
        this.$t = i;
        this.l2 = c806830VeA;
        this.l1 = c801500VPl;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS293S0300000_19(C0W40 c0w40, QModel qModel, CommerceLabelStruct commerceLabelStruct, int i) {
        super(0);
        this.$t = i;
        this.l2 = c0w40;
        this.l1 = qModel;
        this.l0 = commerceLabelStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS293S0300000_19(C815390Vry c815390Vry, VideoItemParams videoItemParams, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l2 = c815390Vry;
        this.l1 = videoItemParams;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS293S0300000_19(UserManager userManager, User user, User user2, int i) {
        super(0);
        this.$t = i;
        this.l2 = userManager;
        this.l1 = user;
        this.l0 = user2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS293S0300000_19(IntegratedLoginMethod integratedLoginMethod, IntegratedLoginMethod integratedLoginMethod2, Ref.ObjectRef<Deferred<List<TrustedEnvFragmentConfig>>> objectRef, Ref.ObjectRef<Deferred<List<C0VE7>>> objectRef2) {
        super(0);
        this.$t = objectRef2;
        this.l2 = integratedLoginMethod;
        this.l1 = integratedLoginMethod2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS293S0300000_19(SwitchAccountDataProvider switchAccountDataProvider, SwitchAccountDataProvider switchAccountDataProvider2, List<C801500VPl> list, User user) {
        super(0);
        this.$t = user;
        this.l2 = switchAccountDataProvider;
        this.l1 = switchAccountDataProvider2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS293S0300000_19(C809550ViY c809550ViY, QModel qModel, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l2 = c809550ViY;
        this.l1 = qModel;
        this.l0 = fragmentActivity;
    }
}

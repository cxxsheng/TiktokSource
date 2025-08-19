package kotlin.jvm.internal;

import X.C0WJ2;
import X.C1039703vE;
import X.C1101790efW;
import X.C1102220egD;
import X.C1102860ehF;
import X.C1104260ejV;
import X.C1104420ejl;
import X.C1104430ejm;
import X.C1104600ek3;
import X.C1104980ekf;
import X.C1116390f34;
import X.C1116640f3T;
import X.C1125850fIK;
import X.C1127330fKi;
import X.C1131030fQg;
import X.C1139170fdo;
import X.C1139710feg;
import X.C1143180fkH;
import X.C1143210fkK;
import X.C1147230fqo;
import X.C1148980ftd;
import X.C1149070ftm;
import X.C1149090fto;
import X.C2385401IJj;
import X.C266440APn;
import X.C410440FwN;
import X.C410450FwO;
import X.C412380FzV;
import X.C412390FzW;
import X.C439870H6o;
import X.C779860Ubl;
import X.InterfaceC1101530ef6;
import X.InterfaceC1102240egF;
import X.InterfaceC1106530enA;
import X.InterfaceC1147080fqZ;
import X.InterfaceC1148990fte;
import X.InterfaceC2385461IJp;
import X.InterfaceC784100Uib;
import Y.ACListenerS11S0300000_10;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.ug.expore.widget.WidgetServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.RequestActionExecutor;
import com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle;
import com.ss.android.ugc.aweme.goldbooster_api.popup.ToastInfo;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import com.ss.android.ugc.aweme.live.widget.LiveAppWidgetProvider;
import com.ss.android.ugc.aweme.rewarded_ad.pendant.ShoppingPendantManager;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.task.business.IBizTaskService;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.reward.TaskSubmitter;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskHandler;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskHelper;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.task.handler.BizTaskServiceImpl;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData;
import com.ss.android.ugc.campaign.coin.task.CoinShareTaskResponse;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.incentive_publish.shortvideo.ShortVideoTaskServiceImpl;
import com.ss.android.ugc.pendant.atom.impl.task.CountDownTaskBaseServiceImpl;
import com.ss.android.ugc.pendant_base.normalize.component.NormalizedPendantAdapter;
import com.ss.android.ugc.pendant_base.playlet_incentive.FetchPendantEnter;
import com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveComponent;
import io.reactivex.disposables.Disposable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.lang.ref.WeakReference;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class ALambdaS248S0300000_25 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS248S0300000_25(C1102860ehF c1102860ehF, C1102860ehF c1102860ehF2, Function1<? super CoinReplaceTaskData, Unit> function1, Function1<? super Exception, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l2 = c1102860ehF;
        this.l1 = c1102860ehF2;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS248S0300000_25(InterfaceC1147080fqZ interfaceC1147080fqZ, InterfaceC1147080fqZ<C1147230fqo> interfaceC1147080fqZ2, ShortVideoTaskServiceImpl shortVideoTaskServiceImpl, C0WJ2 c0wj2) {
        super(1);
        this.$t = c0wj2;
        this.l1 = interfaceC1147080fqZ;
        this.l2 = interfaceC1147080fqZ2;
        this.l0 = shortVideoTaskServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS248S0300000_25(C2385401IJj c2385401IJj, Bitmap bitmap, InterfaceC2385461IJp interfaceC2385461IJp, int i) {
        super(1);
        this.$t = i;
        this.l2 = c2385401IJj;
        this.l1 = bitmap;
        this.l0 = interfaceC2385461IJp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS248S0300000_25(InterfaceC2385461IJp interfaceC2385461IJp, InterfaceC2385461IJp interfaceC2385461IJp2, InterfaceC1101530ef6<String> interfaceC1101530ef6, File file) {
        super(1);
        this.$t = file;
        this.l1 = interfaceC2385461IJp;
        this.l0 = interfaceC2385461IJp2;
        this.l2 = interfaceC1101530ef6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS248S0300000_25(Activity activity, Activity activity2, Function0<Unit> function0, ActivityPopupTask activityPopupTask) {
        super(1);
        this.$t = activityPopupTask;
        this.l1 = activity;
        this.l0 = activity2;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS248S0300000_25(Context context, C1116640f3T c1116640f3T, C1116390f34 c1116390f34, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.l2 = c1116640f3T;
        this.l0 = c1116390f34;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS248S0300000_25(Context context, Context context2, CompletionBlock<InterfaceC1148990fte> completionBlock, Boolean bool) {
        super(1);
        this.$t = bool;
        this.l1 = context;
        this.l0 = context2;
        this.l2 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS248S0300000_25(ITaskService iTaskService, C1104260ejV c1104260ejV, Context context, int i) {
        super(1);
        this.$t = i;
        this.l2 = iTaskService;
        this.l1 = c1104260ejV;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS248S0300000_25(ITaskService iTaskService, ITask iTask, TaskSubmitter taskSubmitter, int i) {
        super(1);
        this.$t = i;
        this.l0 = iTaskService;
        this.l1 = iTask;
        this.l2 = taskSubmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS248S0300000_25(NormalizedPendantAdapter normalizedPendantAdapter, NormalizedPendantAdapter normalizedPendantAdapter2, C1127330fKi c1127330fKi, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = normalizedPendantAdapter;
        this.l1 = normalizedPendantAdapter2;
        this.l0 = c1127330fKi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS248S0300000_25(Function1 function1, Function1<? super ITask, Unit> function12, InterfaceC1102240egF interfaceC1102240egF, CountDownTaskBaseServiceImpl countDownTaskBaseServiceImpl) {
        super(1);
        this.$t = countDownTaskBaseServiceImpl;
        this.l0 = function1;
        this.l1 = function12;
        this.l2 = interfaceC1102240egF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS248S0300000_25(Ref.ObjectRef objectRef, Ref.ObjectRef<DuxPopupNotice> objectRef2, IPushPermissionGuideData iPushPermissionGuideData, FragmentActivity fragmentActivity) {
        super(1);
        this.$t = fragmentActivity;
        this.l2 = objectRef;
        this.l1 = objectRef2;
        this.l0 = iPushPermissionGuideData;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ShoppingPendantManager shoppingPendantManager = (ShoppingPendantManager) aLambdaS248S0300000_25.l2;
            Activity activity = (Activity) aLambdaS248S0300000_25.l0;
            C1131030fQg c1131030fQg = (C1131030fQg) aLambdaS248S0300000_25.l1;
            shoppingPendantManager.getClass();
            ShoppingPendantManager.LIZJ(activity, c1131030fQg);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        ((NormalizedPendantAdapter) aLambdaS248S0300000_25.l2).LJIJI(((C1127330fKi) aLambdaS248S0300000_25.l1).LIZIZ);
        ((Function0) aLambdaS248S0300000_25.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        ((NormalizedPendantAdapter) aLambdaS248S0300000_25.l2).LJIJI(((C1127330fKi) aLambdaS248S0300000_25.l1).LIZIZ);
        ((Function0) aLambdaS248S0300000_25.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        C1139710feg it = (C1139710feg) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ActivityPopupTask) aLambdaS248S0300000_25.l2).LJIIJJI((C1139710feg) aLambdaS248S0300000_25.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        C1104600ek3 rsp = (C1104600ek3) obj;
        Intrinsics.checkNotNullParameter(rsp, "rsp");
        ((ITaskService) aLambdaS248S0300000_25.l0).LJII((ITask) aLambdaS248S0300000_25.l1);
        Function1<? super C1104600ek3, Unit> function1 = ((TaskSubmitter) aLambdaS248S0300000_25.l2).LIZJ;
        if (function1 != null) {
            function1.invoke(rsp);
        }
        ALog.d("TaskSubmitter", "task submit success");
        rsp.LIZ.isEmpty();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        ITask it = (ITask) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((VideoTaskHandler) aLambdaS248S0300000_25.l2).getMViewMap().put(it.getTaskKey(), new WeakReference<>(((VideoTaskHelper) aLambdaS248S0300000_25.l0).LIZ()));
        Function1 function1 = (Function1) aLambdaS248S0300000_25.l1;
        if (function1 != null) {
            function1.invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        ITask it = (ITask) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ALog.i("VideoTaskHandler", "VideoTaskSystemUseLuckyDog not open and callback success");
        ((VideoTaskHandler) aLambdaS248S0300000_25.l2).getMViewMap().put(it.getTaskKey(), new WeakReference<>(((VideoTaskHelper) aLambdaS248S0300000_25.l0).LIZ()));
        Function1 function1 = (Function1) aLambdaS248S0300000_25.l1;
        if (function1 != null) {
            function1.invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        final ITask it = (ITask) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1102220egD.LIZJ("CountDownTaskBaseService", "start TaskSuccess");
        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
        final InterfaceC1102240egF interfaceC1102240egF = (InterfaceC1102240egF) aLambdaS248S0300000_25.l1;
        final CountDownTaskBaseServiceImpl countDownTaskBaseServiceImpl = (CountDownTaskBaseServiceImpl) aLambdaS248S0300000_25.l2;
        iTaskServiceLJJII.LJIIJJI(it, new InterfaceC784100Uib() { // from class: X.0egE
            @Override // X.InterfaceC784100Uib
            public final void LIZ(ITask.State originState, ITask.State destState) {
                Intrinsics.checkNotNullParameter(originState, "originState");
                Intrinsics.checkNotNullParameter(destState, "destState");
                interfaceC1102240egF.LIZIZ(originState, destState);
                int i = C1101800efX.LIZ[destState.ordinal()];
                if (i != 1 && i != 2) {
                    return;
                }
                C1102220egD.LIZJ("CountDownTaskBaseService", "task done");
                countDownTaskBaseServiceImpl.LIZIZ.remove(it.getTaskKey());
                countDownTaskBaseServiceImpl.LIZ.remove(it.getTaskKey());
                TaskServiceImpl.LJJII().LJIJI(it, this);
            }
        });
        ((Function1) aLambdaS248S0300000_25.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS11S0300000_10((Ref.ObjectRef) aLambdaS248S0300000_25.l2, (IPushPermissionGuideData) aLambdaS248S0300000_25.l1, (FragmentActivity) aLambdaS248S0300000_25.l0, 3));
        ViewGroup.LayoutParams layoutParams = duxButton.getLayoutParams();
        layoutParams.width = DuxUnitExtensionKt.dp2px(60);
        layoutParams.height = DuxUnitExtensionKt.dp2px(28);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxButton, layoutParams);
        duxButton.setPadding(0, 0, 0, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        InterfaceC2385461IJp interfaceC2385461IJp = (InterfaceC2385461IJp) aLambdaS248S0300000_25.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoFirstFrameProducer get result from ve: ");
        sb.append(zBooleanValue);
        interfaceC2385461IJp.LIZ(StringBuilderCache.release(sb));
        if (zBooleanValue) {
            ((InterfaceC1101530ef6) aLambdaS248S0300000_25.l0).onResult(((File) aLambdaS248S0300000_25.l2).getAbsolutePath());
        } else {
            ((InterfaceC1101530ef6) aLambdaS248S0300000_25.l0).onResult(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        Disposable disposable = C1116640f3T.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        C1116640f3T.LIZJ = null;
        C439870H6o c439870H6o = C439870H6o.LIZ;
        Context context = (Context) aLambdaS248S0300000_25.l1;
        c439870H6o.getClass();
        boolean z = true;
        if (C439870H6o.LIZ(context) != 1) {
            z = false;
        }
        String str = ((C1116640f3T) aLambdaS248S0300000_25.l2).LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("User shortcut permissions: ");
        sb.append(z);
        ALog.i(str, StringBuilderCache.release(sb));
        if (z) {
            C1116640f3T.LIZLLL((C1116640f3T) aLambdaS248S0300000_25.l2, (Context) aLambdaS248S0300000_25.l1, (C1116390f34) aLambdaS248S0300000_25.l0, 700L, null, 8);
            WidgetServiceImpl.LJIILJJIL().LIZIZ("click", "on");
        } else {
            WidgetServiceImpl.LJIILJJIL().LIZIZ("click", "off");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        List<ITask> listLIZIZ;
        ITask task = (ITask) obj;
        Intrinsics.checkNotNullParameter(task, "task");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task success ");
        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
        Object orNull = null;
        if (iTaskServiceLJJII != null && (listLIZIZ = iTaskServiceLJJII.LIZIZ("welfare_sunlight_video")) != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, 0);
        }
        sb.append(Intrinsics.areEqual(task, orNull));
        campaignLogger.i("WelfareTaskManager", StringBuilderCache.release(sb));
        ITaskService iTaskService = (ITaskService) aLambdaS248S0300000_25.l2;
        final C1104260ejV c1104260ejV = (C1104260ejV) aLambdaS248S0300000_25.l1;
        final Context context = (Context) aLambdaS248S0300000_25.l0;
        iTaskService.LJIIJJI(task, new InterfaceC784100Uib() { // from class: com.ss.android.ugc.aweme.welfare.WelfareSunlightTaskManager$startTask$1$1
            @Override // X.InterfaceC784100Uib
            public final void LIZ(ITask.State originState, ITask.State destState) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
                Intrinsics.checkNotNullParameter(originState, "originState");
                Intrinsics.checkNotNullParameter(destState, "destState");
                int i = C1101790efW.LIZ[destState.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        CampaignLogger.INSTANCE.i("WelfareTaskManager", "手动结束任务，不做任何上报");
                        return;
                    }
                    return;
                }
                CampaignLogger.INSTANCE.i("WelfareTaskManager", "task finish");
                WelfareSunlightTaskManager.LJI++;
                WelfareSunlightTaskManager.LJFF += c1104260ejV.LIZLLL;
                MapModeKtxKt.runOnUiThread(this, 0L, AFLambdaS323S0000000_25.get$arr$(531));
                WelfareSunlightTaskManager welfareSunlightTaskManager = WelfareSunlightTaskManager.LIZ;
                C1104260ejV param = c1104260ejV;
                Intrinsics.checkNotNullParameter(param, "param");
                if (WelfareSunlightTaskManager.LJI >= param.LJ) {
                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS856S0100000_25(context, 388));
                    WelfareSunlightTaskManager.LJ++;
                }
                C1104260ejV c1104260ejV2 = c1104260ejV;
                if (c1104260ejV2.LJFF == 1) {
                    welfareSunlightTaskManager.LIZLLL(WelfareSunlightConst$UploadReason.PERIOD, c1104260ejV2);
                }
                WelfareSunlightTaskManager.LIZJ(context, c1104260ejV);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lottie load res=");
        sb.append(zBooleanValue);
        ALog.i("BigAwardViewUtils", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            if (((C1125850fIK) aLambdaS248S0300000_25.l0).LJI()) {
                ((LottieAnimationView) aLambdaS248S0300000_25.l2).setRepeatMode(1);
                ((LottieAnimationView) aLambdaS248S0300000_25.l2).setRepeatCount(-1);
            } else {
                ((LottieAnimationView) aLambdaS248S0300000_25.l2).setRepeatCount(0);
            }
            ((LottieAnimationView) aLambdaS248S0300000_25.l2).playAnimation();
        }
        Function1 function1 = (Function1) aLambdaS248S0300000_25.l1;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        Throwable th = (Throwable) obj;
        InterfaceC1147080fqZ interfaceC1147080fqZ = (InterfaceC1147080fqZ) aLambdaS248S0300000_25.l1;
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        interfaceC1147080fqZ.onFailed(message);
        ((ShortVideoTaskServiceImpl) aLambdaS248S0300000_25.l2).mIGoldBoosterDialog.mobRequestFailureEvent(-1, th.getMessage(), "", (C0WJ2) aLambdaS248S0300000_25.l0, false);
        String str = ((ShortVideoTaskServiceImpl) aLambdaS248S0300000_25.l2).TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryRetentionDialogData, client request failed, errMsg = ");
        sb.append(th.getMessage());
        ALog.e(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        Activity activity = (Activity) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resume ");
        sb.append(activity);
        C779860Ubl.LIZ("gold_popup", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual((Activity) aLambdaS248S0300000_25.l1, activity) || activity.isTaskRoot()) {
            C779860Ubl.LIZ("gold_popup", "invoke");
            ((Function0) aLambdaS248S0300000_25.l0).invoke();
            Disposable disposable = ((ActivityPopupTask) aLambdaS248S0300000_25.l2).k;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) throws Throwable {
        int iIntValue = ((Number) obj).intValue();
        C2385401IJj c2385401IJj = (C2385401IJj) aLambdaS248S0300000_25.l2;
        Bitmap bitmap = (Bitmap) aLambdaS248S0300000_25.l1;
        c2385401IJj.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Throwable th = null;
        try {
            bitmap.compress(Bitmap.CompressFormat.WEBP, iIntValue, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            CloseableKt.closeFinally(byteArrayOutputStream, null);
            InterfaceC2385461IJp interfaceC2385461IJp = (InterfaceC2385461IJp) aLambdaS248S0300000_25.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BitmapScaleProducer compress quality = ");
            sb.append(iIntValue);
            sb.append(", tmp = ");
            sb.append(byteArray.length);
            interfaceC2385461IJp.LIZ(StringBuilderCache.release(sb));
            Intrinsics.checkNotNull(byteArray);
            return byteArray;
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.mediaselectpage.sender.inl1.bit11", "gbyt1fbit", "java/lang/Throwable", ProfileManager.VERSION);
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                throw th2;
            } catch (Throwable th4) {
                th = th4;
                th = th2;
                CloseableKt.closeFinally(byteArrayOutputStream, th);
                throw th;
            }
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        LiveAppWidgetProvider liveAppWidgetProvider = (LiveAppWidgetProvider) aLambdaS248S0300000_25.l2;
        FeedItem feedItem = (FeedItem) aLambdaS248S0300000_25.l0;
        RemoteViews remoteViews = (RemoteViews) aLambdaS248S0300000_25.l1;
        liveAppWidgetProvider.getClass();
        LiveAppWidgetProvider.LJII(feedItem, remoteViews, R.id.i5, R.id.i1);
        ((LiveAppWidgetProvider) aLambdaS248S0300000_25.l2).LIZLLL((FeedItem) aLambdaS248S0300000_25.l0, (RemoteViews) aLambdaS248S0300000_25.l1, R.id.root_view, true, false);
        ((RemoteViews) aLambdaS248S0300000_25.l1).setTextViewText(R.id.tv_title, C266440APn.LIZLLL((FeedItem) aLambdaS248S0300000_25.l0));
        ((RemoteViews) aLambdaS248S0300000_25.l1).setTextViewText(R.id.w0m, C266440APn.LIZIZ((FeedItem) aLambdaS248S0300000_25.l0));
        ((RemoteViews) aLambdaS248S0300000_25.l1).setImageViewBitmap(R.id.b3, (Bitmap) obj);
        ((LiveAppWidgetProvider) aLambdaS248S0300000_25.l2).LIZJ.onViewCallback((RemoteViews) aLambdaS248S0300000_25.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        C1149090fto c1149090ftoLIZ;
        String strLIZ;
        C410450FwO c410450FwO = (C410450FwO) obj;
        if (c410450FwO != null) {
            c1149090ftoLIZ = c410450FwO.LIZ();
        } else {
            c1149090ftoLIZ = null;
        }
        if (c1149090ftoLIZ != null) {
            String strLIZLLL = c410450FwO.LIZ().LIZLLL();
            boolean zLIZIZ = false;
            if (strLIZLLL != null && !StringsKt__StringsKt.isBlank(strLIZLLL)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((Context) aLambdaS248S0300000_25.l1, c410450FwO.LIZ().LIZLLL(), 1));
                CompletionBlock completionBlock = (CompletionBlock) aLambdaS248S0300000_25.l0;
                if (completionBlock != null) {
                    completionBlock.onFailure(-1, "Risk Control, done more reward api fail", C1148980ftd.LIZ(6, "Risk Control done more reward api fail"));
                }
            } else {
                Context context = (Context) aLambdaS248S0300000_25.l1;
                String strLIZJ = c410450FwO.LIZ().LIZJ();
                int iLIZIZ = c410450FwO.LIZ().LIZIZ();
                C412390FzW c412390FzWLIZ = c410450FwO.LIZ().LIZ();
                if (c412390FzWLIZ != null) {
                    zLIZIZ = c412390FzWLIZ.LIZIZ();
                }
                C412390FzW c412390FzWLIZ2 = c410450FwO.LIZ().LIZ();
                if (c412390FzWLIZ2 != null) {
                    strLIZ = c412390FzWLIZ2.LIZ();
                } else {
                    strLIZ = null;
                }
                C1148980ftd.LIZLLL(context, strLIZJ, iLIZIZ, zLIZIZ, strLIZ, c410450FwO.LIZ().LJ(), (Boolean) aLambdaS248S0300000_25.l2);
                CompletionBlock completionBlock2 = (CompletionBlock) aLambdaS248S0300000_25.l0;
                if (completionBlock2 != null) {
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1148990fte.class), null, 2, null);
                }
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("done more reward api fail");
            sb.append(c410450FwO);
            ALog.e("EasyToHardAdXBridge", StringBuilderCache.release(sb));
            CompletionBlock completionBlock3 = (CompletionBlock) aLambdaS248S0300000_25.l0;
            if (completionBlock3 != null) {
                completionBlock3.onFailure(-1, "done more reward api fail", C1148980ftd.LIZ(6, "done more reward api fail"));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        String strRelease;
        int userCount;
        Bitmap bitmap = (Bitmap) obj;
        LiveAppWidgetProvider liveAppWidgetProvider = (LiveAppWidgetProvider) aLambdaS248S0300000_25.l2;
        FeedItem feedItem = (FeedItem) aLambdaS248S0300000_25.l0;
        RemoteViews remoteViews = (RemoteViews) aLambdaS248S0300000_25.l1;
        liveAppWidgetProvider.getClass();
        LiveAppWidgetProvider.LJII(feedItem, remoteViews, R.id.i5, R.id.i1);
        ((LiveAppWidgetProvider) aLambdaS248S0300000_25.l2).LIZLLL((FeedItem) aLambdaS248S0300000_25.l0, (RemoteViews) aLambdaS248S0300000_25.l1, R.id.root_view, false, false);
        ((RemoteViews) aLambdaS248S0300000_25.l1).setTextViewText(R.id.tv_title, C266440APn.LIZLLL((FeedItem) aLambdaS248S0300000_25.l0));
        ((RemoteViews) aLambdaS248S0300000_25.l1).setTextViewText(R.id.w0m, C266440APn.LIZIZ((FeedItem) aLambdaS248S0300000_25.l0));
        FeedItem data = (FeedItem) aLambdaS248S0300000_25.l0;
        Intrinsics.checkNotNullParameter(data, "data");
        Room room = data.getRoom();
        if (room != null && (userCount = room.getUserCount()) > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(userCount);
            sb.append("人观看");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        if (!TextUtils.isEmpty(strRelease)) {
            ((RemoteViews) aLambdaS248S0300000_25.l1).setViewVisibility(R.id.iz, 0);
            ((RemoteViews) aLambdaS248S0300000_25.l1).setTextViewText(R.id.iz, strRelease);
        } else {
            ((RemoteViews) aLambdaS248S0300000_25.l1).setViewVisibility(R.id.iz, 8);
        }
        ((RemoteViews) aLambdaS248S0300000_25.l1).setImageViewBitmap(R.id.b3, bitmap);
        ((LiveAppWidgetProvider) aLambdaS248S0300000_25.l2).LIZJ.onViewCallback((RemoteViews) aLambdaS248S0300000_25.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        Pair pair = (Pair) obj;
        if (((List) aLambdaS248S0300000_25.l0).size() > 0 && ((List) aLambdaS248S0300000_25.l0).get(0) != null) {
            FeedItem feedItem = (FeedItem) ((List) aLambdaS248S0300000_25.l0).get(0);
            LiveAppWidgetProvider liveAppWidgetProvider = (LiveAppWidgetProvider) aLambdaS248S0300000_25.l2;
            RemoteViews remoteViews = (RemoteViews) aLambdaS248S0300000_25.l1;
            liveAppWidgetProvider.getClass();
            LiveAppWidgetProvider.LJII(feedItem, remoteViews, R.id.i6, R.id.i2);
            ((LiveAppWidgetProvider) aLambdaS248S0300000_25.l2).LIZLLL(feedItem, (RemoteViews) aLambdaS248S0300000_25.l1, R.id.bu, false, false);
            ((RemoteViews) aLambdaS248S0300000_25.l1).setTextViewText(R.id.jd, C266440APn.LIZLLL(feedItem));
            ((RemoteViews) aLambdaS248S0300000_25.l1).setTextViewText(R.id.iw, C266440APn.LIZIZ(feedItem));
            ((RemoteViews) aLambdaS248S0300000_25.l1).setImageViewBitmap(R.id.b4, (Bitmap) pair.getFirst());
        }
        if (((List) aLambdaS248S0300000_25.l0).size() > 1 && ((List) aLambdaS248S0300000_25.l0).get(1) != null) {
            FeedItem feedItem2 = (FeedItem) ((List) aLambdaS248S0300000_25.l0).get(1);
            LiveAppWidgetProvider liveAppWidgetProvider2 = (LiveAppWidgetProvider) aLambdaS248S0300000_25.l2;
            RemoteViews remoteViews2 = (RemoteViews) aLambdaS248S0300000_25.l1;
            liveAppWidgetProvider2.getClass();
            LiveAppWidgetProvider.LJII(feedItem2, remoteViews2, R.id.i7, R.id.i3);
            ((LiveAppWidgetProvider) aLambdaS248S0300000_25.l2).LIZLLL(feedItem2, (RemoteViews) aLambdaS248S0300000_25.l1, R.id.bv, false, false);
            ((RemoteViews) aLambdaS248S0300000_25.l1).setTextViewText(R.id.je, C266440APn.LIZLLL(feedItem2));
            ((RemoteViews) aLambdaS248S0300000_25.l1).setTextViewText(R.id.ix, C266440APn.LIZIZ(feedItem2));
            ((RemoteViews) aLambdaS248S0300000_25.l1).setImageViewBitmap(R.id.b5, (Bitmap) pair.getSecond());
        }
        ((LiveAppWidgetProvider) aLambdaS248S0300000_25.l2).LIZJ.onViewCallback((RemoteViews) aLambdaS248S0300000_25.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        C1149070ftm c1149070ftmLIZ;
        String strLIZ;
        String strLIZ2;
        C410440FwN c410440FwN = (C410440FwN) obj;
        if (c410440FwN != null) {
            c1149070ftmLIZ = c410440FwN.LIZ();
        } else {
            c1149070ftmLIZ = null;
        }
        if (c1149070ftmLIZ != null) {
            String strLIZLLL = c410440FwN.LIZ().LIZLLL();
            boolean zLIZIZ = false;
            if (strLIZLLL != null && !StringsKt__StringsKt.isBlank(strLIZLLL)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((Context) aLambdaS248S0300000_25.l1, c410440FwN.LIZ().LIZLLL(), 1));
                CompletionBlock completionBlock = (CompletionBlock) aLambdaS248S0300000_25.l0;
                if (completionBlock != null) {
                    completionBlock.onFailure(-1, "Risk Control, done reward api fail", C1148980ftd.LIZ(6, "Risk Control, done reward api fail"));
                }
            } else {
                C412380FzV c412380FzVLIZ = c410440FwN.LIZ().LIZ();
                if (c412380FzVLIZ != null) {
                    strLIZ = c412380FzVLIZ.LIZ();
                } else {
                    strLIZ = null;
                }
                C1148980ftd.LIZ = strLIZ;
                Context context = (Context) aLambdaS248S0300000_25.l1;
                String strLIZJ = c410440FwN.LIZ().LIZJ();
                int iLIZIZ = c410440FwN.LIZ().LIZIZ();
                C412380FzV c412380FzVLIZ2 = c410440FwN.LIZ().LIZ();
                if (c412380FzVLIZ2 != null) {
                    zLIZIZ = c412380FzVLIZ2.LIZIZ();
                }
                C412380FzV c412380FzVLIZ3 = c410440FwN.LIZ().LIZ();
                if (c412380FzVLIZ3 != null) {
                    strLIZ2 = c412380FzVLIZ3.LIZ();
                } else {
                    strLIZ2 = null;
                }
                C1148980ftd.LIZLLL(context, strLIZJ, iLIZIZ, zLIZIZ, strLIZ2, c410440FwN.LIZ().LJ(), (Boolean) aLambdaS248S0300000_25.l2);
                CompletionBlock completionBlock2 = (CompletionBlock) aLambdaS248S0300000_25.l0;
                if (completionBlock2 != null) {
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1148990fte.class), null, 2, null);
                }
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("done reward api fail");
            sb.append(c410440FwN);
            ALog.e("EasyToHardAdXBridge", StringBuilderCache.release(sb));
            CompletionBlock completionBlock3 = (CompletionBlock) aLambdaS248S0300000_25.l0;
            if (completionBlock3 != null) {
                completionBlock3.onFailure(-1, "done reward api fail", C1148980ftd.LIZ(6, "done reward api fail"));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf A[ADDED_TO_REGION, REMOVE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS248S0300000_25 r6, java.lang.Object r7) {
        /*
            X.0feg r7 = (X.C1139710feg) r7
            X.0fdo r2 = new X.0fdo
            r2.<init>()
            int r0 = r7.LIZIZ()
            if (r0 == 0) goto L66
            java.lang.Object r1 = r6.l2
            com.ss.android.ugc.aweme.goldbooster.popup.activity.RequestActionExecutor r1 = (com.ss.android.ugc.aweme.goldbooster.popup.activity.RequestActionExecutor) r1
            java.lang.String r0 = r7.LIZJ()
            r1.getClass()
            X.0fdo r1 = new X.0fdo
            r1.<init>()
            if (r0 != 0) goto L21
            java.lang.String r0 = "网络错误，请稍后再试"
        L21:
            r1.LIZIZ = r0
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r0.getCurrentActivity()
            if (r0 == 0) goto L2e
            r1.LIZJ(r0)
        L2e:
            java.lang.Object r1 = r6.l0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r0 = r6.l2
            com.ss.android.ugc.aweme.goldbooster.popup.activity.RequestActionExecutor r0 = (com.ss.android.ugc.aweme.goldbooster.popup.activity.RequestActionExecutor) r0
            com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction r0 = r0.LIZ
            java.lang.String r0 = r0.getFailAction()
            r1.invoke(r0)
            java.lang.Object r0 = r6.l2
            com.ss.android.ugc.aweme.goldbooster.popup.activity.RequestActionExecutor r0 = (com.ss.android.ugc.aweme.goldbooster.popup.activity.RequestActionExecutor) r0
            com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog r0 = r0.LIZIZ
            X.0WJ2 r4 = r0.getCurrentDialogInfo()
            if (r4 == 0) goto L63
            java.lang.Object r0 = r6.l2
            com.ss.android.ugc.aweme.goldbooster.popup.activity.RequestActionExecutor r0 = (com.ss.android.ugc.aweme.goldbooster.popup.activity.RequestActionExecutor) r0
            com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog r3 = com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl.LIZ()
            com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction r0 = r0.LIZ
            int r0 = r0.getType()
            java.lang.String r2 = java.lang.String.valueOf(r0)
            r1 = 0
            java.lang.String r0 = "errCode != 0"
            r3.mobClickFailureEvent(r2, r1, r0, r4)
        L63:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L66:
            java.lang.Object r0 = r7.LIZ()
            com.google.gson.JsonElement r0 = (com.google.gson.JsonElement) r0
            r5 = 0
            r4 = 1
            if (r0 == 0) goto Lcf
            org.json.JSONObject r3 = com.bytedance.fastgjson.FastJSONObject.LIZIZ(r0)
            java.lang.String r1 = "toast_info"
            java.lang.String r0 = r3.optString(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L86
            java.lang.String r0 = r3.optString(r1)
            r2.LIZIZ = r0
        L86:
            java.lang.String r1 = "toast_style"
            java.lang.Object r0 = r3.opt(r1)
            if (r0 == 0) goto Lcf
            int r1 = r3.optInt(r1, r5)
            if (r1 == 0) goto Lcc
            if (r1 == r4) goto Lcf
            r0 = 2
            if (r1 == r0) goto Lc9
            com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle r1 = com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle.ToastNormal
        L9b:
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.LIZ = r1
            java.lang.CharSequence r0 = r2.LIZIZ
            if (r0 == 0) goto Lb7
            int r0 = r0.length()
            if (r0 == 0) goto Lb7
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r0.getCurrentActivity()
            if (r0 == 0) goto Lb7
            r2.LIZJ(r0)
        Lb7:
            java.lang.Object r1 = r6.l1
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r0 = r6.l2
            com.ss.android.ugc.aweme.goldbooster.popup.activity.RequestActionExecutor r0 = (com.ss.android.ugc.aweme.goldbooster.popup.activity.RequestActionExecutor) r0
            com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction r0 = r0.LIZ
            java.lang.String r0 = r0.getSuccessAction()
            r1.invoke(r0)
            goto L63
        Lc9:
            com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle r1 = com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle.ToastRedPacketIcon
            goto L9b
        Lcc:
            com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle r1 = com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle.ToastGoldIcon
            goto L9b
        Lcf:
            com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle r1 = com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle.ToastNormal
            goto L9b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS248S0300000_25.invoke$6(kotlin.jvm.internal.ALambdaS248S0300000_25, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) {
        Triple triple = (Triple) obj;
        if (((List) aLambdaS248S0300000_25.l0).size() > 0 && ((List) aLambdaS248S0300000_25.l0).get(0) != null) {
            FeedItem feedItem = (FeedItem) ((List) aLambdaS248S0300000_25.l0).get(0);
            LiveAppWidgetProvider liveAppWidgetProvider = (LiveAppWidgetProvider) aLambdaS248S0300000_25.l2;
            RemoteViews remoteViews = (RemoteViews) aLambdaS248S0300000_25.l1;
            liveAppWidgetProvider.getClass();
            LiveAppWidgetProvider.LJII(feedItem, remoteViews, R.id.i6, R.id.i2);
            ((LiveAppWidgetProvider) aLambdaS248S0300000_25.l2).LIZLLL(feedItem, (RemoteViews) aLambdaS248S0300000_25.l1, R.id.bu, false, false);
            ((RemoteViews) aLambdaS248S0300000_25.l1).setTextViewText(R.id.jd, C266440APn.LIZLLL(feedItem));
            ((RemoteViews) aLambdaS248S0300000_25.l1).setTextViewText(R.id.iw, C266440APn.LIZIZ(feedItem));
            ((RemoteViews) aLambdaS248S0300000_25.l1).setImageViewBitmap(R.id.b4, (Bitmap) triple.getFirst());
        }
        if (((List) aLambdaS248S0300000_25.l0).size() > 1 && ((List) aLambdaS248S0300000_25.l0).get(1) != null) {
            FeedItem feedItem2 = (FeedItem) ((List) aLambdaS248S0300000_25.l0).get(1);
            LiveAppWidgetProvider liveAppWidgetProvider2 = (LiveAppWidgetProvider) aLambdaS248S0300000_25.l2;
            RemoteViews remoteViews2 = (RemoteViews) aLambdaS248S0300000_25.l1;
            liveAppWidgetProvider2.getClass();
            LiveAppWidgetProvider.LJII(feedItem2, remoteViews2, R.id.i7, R.id.i3);
            ((LiveAppWidgetProvider) aLambdaS248S0300000_25.l2).LIZLLL(feedItem2, (RemoteViews) aLambdaS248S0300000_25.l1, R.id.bv, false, false);
            ((RemoteViews) aLambdaS248S0300000_25.l1).setTextViewText(R.id.je, C266440APn.LIZLLL(feedItem2));
            ((RemoteViews) aLambdaS248S0300000_25.l1).setTextViewText(R.id.ix, C266440APn.LIZIZ(feedItem2));
            ((RemoteViews) aLambdaS248S0300000_25.l1).setImageViewBitmap(R.id.b5, (Bitmap) triple.getSecond());
        }
        if (((List) aLambdaS248S0300000_25.l0).size() > 2 && ((List) aLambdaS248S0300000_25.l0).get(2) != null) {
            FeedItem feedItem3 = (FeedItem) ((List) aLambdaS248S0300000_25.l0).get(2);
            ((RemoteViews) aLambdaS248S0300000_25.l1).setViewVisibility(R.id.bw, 0);
            LiveAppWidgetProvider liveAppWidgetProvider3 = (LiveAppWidgetProvider) aLambdaS248S0300000_25.l2;
            RemoteViews remoteViews3 = (RemoteViews) aLambdaS248S0300000_25.l1;
            liveAppWidgetProvider3.getClass();
            LiveAppWidgetProvider.LJII(feedItem3, remoteViews3, R.id.i8, R.id.i4);
            ((LiveAppWidgetProvider) aLambdaS248S0300000_25.l2).LIZLLL(feedItem3, (RemoteViews) aLambdaS248S0300000_25.l1, R.id.bw, false, false);
            ((RemoteViews) aLambdaS248S0300000_25.l1).setTextViewText(R.id.jf, C266440APn.LIZLLL(feedItem3));
            ((RemoteViews) aLambdaS248S0300000_25.l1).setTextViewText(R.id.iy, C266440APn.LIZIZ(feedItem3));
            ((RemoteViews) aLambdaS248S0300000_25.l1).setImageViewBitmap(R.id.b6, (Bitmap) triple.getThird());
        }
        ((LiveAppWidgetProvider) aLambdaS248S0300000_25.l2).LIZJ.onViewCallback((RemoteViews) aLambdaS248S0300000_25.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) throws NumberFormatException {
        CoinReplaceTaskData data;
        CoinReplaceTaskData data2;
        String userId;
        String strTrim;
        String strTrim2;
        String strTrim3;
        int i;
        IBizTaskService iBizTaskServiceLIZ;
        IBizTaskService iBizTaskServiceLIZ2;
        CoinShareTaskResponse coinShareTaskResponse = (CoinShareTaskResponse) obj;
        if (coinShareTaskResponse != null && (data2 = coinShareTaskResponse.getData()) != null) {
            if (data2.LJ() == null) {
                data2.LJI(data2.LIZJ());
            }
            C1104980ekf c1104980ekfLJ = data2.LJ();
            if (c1104980ekfLJ != null) {
                c1104980ekfLJ.LJIILIIL = "{\"enter_from\":\"cold_start_ug_fcoin\"}";
                StringBuilder sb = StringBuilderCache.get();
                C1039703vE.LIZ.getClass();
                Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                if (obj2 == null) {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("inject not found: ");
                    sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                    campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
                }
                if (!(obj2 instanceof InterfaceC1106530enA)) {
                    obj2 = null;
                }
                InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj2;
                if (interfaceC1106530enA != null) {
                    userId = interfaceC1106530enA.getUserId();
                } else {
                    userId = null;
                }
                sb.append(userId);
                sb.append(SpecActUtilImpl.LIZIZ().getServerTime() * 1000);
                c1104980ekfLJ.LIZ = StringBuilderCache.release(sb);
                if (c1104980ekfLJ.LIZLLL() != null) {
                    Uri uri = Uri.parse(c1104980ekfLJ.LIZLLL());
                    GsonUtil gsonUtil = GsonUtil.LIZ;
                    String queryParameter = uri.getQueryParameter("count_down_rule");
                    gsonUtil.getClass();
                    c1104980ekfLJ.LJIIL = (C1104420ejl) GsonUtil.LIZ(queryParameter, C1104420ejl.class);
                    c1104980ekfLJ.LJIILL(uri.getQueryParameter("share_icon_text"));
                    c1104980ekfLJ.LJIILJJIL((C1104430ejm) GsonUtil.LIZ(uri.getQueryParameter("share_capsule"), C1104430ejm.class));
                    String queryParameter2 = uri.getQueryParameter("share_icon_url");
                    if (queryParameter2 != null) {
                        strTrim = StringsKt__StringsKt.trim(queryParameter2, '\"');
                    } else {
                        strTrim = null;
                    }
                    c1104980ekfLJ.LJIILLIIL(strTrim);
                    String queryParameter3 = uri.getQueryParameter("feed_icon_url");
                    if (queryParameter3 != null) {
                        strTrim2 = StringsKt__StringsKt.trim(queryParameter3, '\"');
                    } else {
                        strTrim2 = null;
                    }
                    c1104980ekfLJ.LJIILIIL(strTrim2);
                    String queryParameter4 = uri.getQueryParameter("dark_share_icon_url");
                    if (queryParameter4 != null) {
                        strTrim3 = StringsKt__StringsKt.trim(queryParameter4, '\"');
                    } else {
                        strTrim3 = null;
                    }
                    c1104980ekfLJ.LJIIL(strTrim3);
                    c1104980ekfLJ.LJIJJ(uri.getQueryParameter("task_token"));
                    c1104980ekfLJ.LJIJ(uri.getQueryParameter("task_id"));
                    String queryParameter5 = uri.getQueryParameter("task_status");
                    if (queryParameter5 != null) {
                        i = Integer.parseInt(queryParameter5);
                    } else {
                        i = 0;
                    }
                    c1104980ekfLJ.LJIJI(i);
                    c1104980ekfLJ.LJIIJJI(uri.getQueryParameter("activity_id"));
                    String queryParameter6 = uri.getQueryParameter("share_button_title");
                    c1104980ekfLJ.LJIIZILJ(queryParameter6);
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBizTaskService.class, false);
                    if (serviceFromMap != null) {
                        iBizTaskServiceLIZ = (IBizTaskService) serviceFromMap;
                    } else {
                        iBizTaskServiceLIZ = BizTaskServiceImpl.LIZ();
                    }
                    String str = "";
                    if (iBizTaskServiceLIZ != null) {
                        if (queryParameter6 == null) {
                            queryParameter6 = "";
                        }
                        iBizTaskServiceLIZ.updateShareButtonTittle(queryParameter6);
                    }
                    String queryParameter7 = uri.getQueryParameter("style");
                    c1104980ekfLJ.LJIIZILJ(queryParameter7);
                    Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IBizTaskService.class, false);
                    if (serviceFromMap2 != null) {
                        iBizTaskServiceLIZ2 = (IBizTaskService) serviceFromMap2;
                    } else {
                        iBizTaskServiceLIZ2 = BizTaskServiceImpl.LIZ();
                    }
                    if (iBizTaskServiceLIZ2 != null) {
                        if (queryParameter7 != null) {
                            str = queryParameter7;
                        }
                        iBizTaskServiceLIZ2.updateShareExperimentData(str);
                    }
                }
            }
        }
        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getShareTask: ");
        sb3.append(coinShareTaskResponse);
        campaignLogger2.d("ShareTaskConnector", StringBuilderCache.release(sb3));
        if (coinShareTaskResponse != null && (data = coinShareTaskResponse.getData()) != null) {
            ((Function1) aLambdaS248S0300000_25.l1).invoke(data);
        } else {
            ((Function1) aLambdaS248S0300000_25.l0).invoke(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS248S0300000_25 aLambdaS248S0300000_25, Object obj) throws JSONException {
        String successInfo;
        Object objLIZ;
        int i;
        C1143180fkH c1143180fkHLJ;
        String strLIZLLL;
        int iOptInt;
        ToastStyle toastStyle;
        Activity currentActivity;
        JsonElement jsonElement;
        ToastInfo toastInfoLJIIJ;
        ToastInfo toastInfoLJIIJ2;
        ActivityPopupTask activityPopupTask = (ActivityPopupTask) aLambdaS248S0300000_25.l2;
        C1139710feg c1139710feg = (C1139710feg) aLambdaS248S0300000_25.l1;
        activityPopupTask.getClass();
        C1139170fdo c1139170fdo = new C1139170fdo();
        C1143210fkK c1143210fkK = activityPopupTask.c;
        String str = null;
        if (c1143210fkK != null && (toastInfoLJIIJ2 = c1143210fkK.LJIIJ()) != null) {
            successInfo = toastInfoLJIIJ2.getSuccessInfo();
        } else {
            successInfo = null;
        }
        c1139170fdo.LIZIZ = successInfo;
        if (c1139710feg != null) {
            objLIZ = c1139710feg.LIZ();
        } else {
            objLIZ = null;
        }
        if (objLIZ instanceof JsonObject) {
            try {
                JSONObject jSONObjectLIZIZ = FastJSONObject.LIZIZ((JsonElement) c1139710feg.LIZ());
                if (!TextUtils.isEmpty(jSONObjectLIZIZ.optString("toast_info"))) {
                    c1139170fdo.LIZIZ = jSONObjectLIZIZ.optString("toast_info");
                }
                String strOptString = jSONObjectLIZIZ.optString("log_event");
                JSONObject jSONObjectOptJSONObject = jSONObjectLIZIZ.optJSONObject("log_extra");
                C1143210fkK c1143210fkK2 = activityPopupTask.c;
                if (c1143210fkK2 != null && c1143210fkK2.LJJ) {
                    if (c1143210fkK2 != null) {
                        str = c1143210fkK2.LJJI;
                    }
                    jSONObjectOptJSONObject.put("group_id", str);
                }
                if (AccountProxyService.userService().isLogin()) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObjectLIZIZ.put("is_login", i);
                if (!TextUtils.isEmpty(strOptString)) {
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3(strOptString, jSONObjectOptJSONObject, "com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask", "com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask", "onJumpRequestSuccess", "(Ljava/lang/ref/WeakReference;Lcom/ss/android/ugc/aweme/model/LuckyCatResponse;)V", "0");
                } else {
                    C1143210fkK c1143210fkK3 = activityPopupTask.c;
                    if (c1143210fkK3 != null && (c1143180fkHLJ = c1143210fkK3.LJ()) != null && (strLIZLLL = c1143180fkHLJ.LIZLLL()) != null && !TextUtils.isEmpty(strLIZLLL)) {
                        activityPopupTask.LJIIIIZZ(strLIZLLL);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.po.act.act43", "ojuresu", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C1143210fkK c1143210fkK4 = activityPopupTask.c;
        if (c1143210fkK4 != null && (toastInfoLJIIJ = c1143210fkK4.LJIIJ()) != null) {
            iOptInt = toastInfoLJIIJ.getStyle();
        } else {
            iOptInt = 1;
        }
        if (c1139710feg != null && (jsonElement = (JsonElement) c1139710feg.LIZ()) != null) {
            JSONObject jSONObjectLIZIZ2 = FastJSONObject.LIZIZ(jsonElement);
            if (!TextUtils.isEmpty(jSONObjectLIZIZ2.optString("toast_info"))) {
                c1139170fdo.LIZIZ = jSONObjectLIZIZ2.optString("toast_info");
            }
            if (jSONObjectLIZIZ2.opt("toast_style") != null) {
                iOptInt = jSONObjectLIZIZ2.optInt("toast_style", 0);
            }
        }
        if (iOptInt != 0) {
            if (iOptInt == 1 || iOptInt != 2) {
                toastStyle = ToastStyle.ToastNormal;
            } else {
                toastStyle = ToastStyle.ToastRedPacketIcon;
            }
        } else {
            toastStyle = ToastStyle.ToastGoldIcon;
        }
        Intrinsics.checkNotNullParameter(toastStyle, "<set-?>");
        c1139170fdo.LIZ = toastStyle;
        CharSequence charSequence = c1139170fdo.LIZIZ;
        if (charSequence != null && charSequence.length() != 0 && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) {
            c1139170fdo.LIZJ(currentActivity);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$24(kotlin.jvm.internal.ALambdaS248S0300000_25 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 773
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS248S0300000_25.invoke$24(kotlin.jvm.internal.ALambdaS248S0300000_25, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS248S0300000_25(List list, List<? extends FeedItem> list2, LiveAppWidgetProvider liveAppWidgetProvider, RemoteViews remoteViews) {
        super(1);
        this.$t = remoteViews;
        this.l0 = list;
        this.l2 = list2;
        this.l1 = liveAppWidgetProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS248S0300000_25(C1125850fIK c1125850fIK, C1125850fIK c1125850fIK2, LottieAnimationView lottieAnimationView, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = c1125850fIK;
        this.l2 = c1125850fIK2;
        this.l1 = lottieAnimationView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS248S0300000_25(FetchPendantEnter fetchPendantEnter, FetchPendantEnter fetchPendantEnter2, PlayletIncentiveComponent playletIncentiveComponent, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = fetchPendantEnter;
        this.l2 = fetchPendantEnter2;
        this.l1 = playletIncentiveComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS248S0300000_25(LiveAppWidgetProvider liveAppWidgetProvider, FeedItem feedItem, RemoteViews remoteViews, int i) {
        super(1);
        this.$t = i;
        this.l2 = liveAppWidgetProvider;
        this.l0 = feedItem;
        this.l1 = remoteViews;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS248S0300000_25(RequestActionExecutor requestActionExecutor, RequestActionExecutor requestActionExecutor2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l2 = requestActionExecutor;
        this.l0 = requestActionExecutor2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS248S0300000_25(ShoppingPendantManager shoppingPendantManager, Activity activity, C1131030fQg c1131030fQg, int i) {
        super(1);
        this.$t = i;
        this.l2 = shoppingPendantManager;
        this.l0 = activity;
        this.l1 = c1131030fQg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS248S0300000_25(ActivityPopupTask activityPopupTask, ActivityPopupTask activityPopupTask2, WeakReference<DialogInterface> weakReference, C1139710feg<JsonElement> c1139710feg) {
        super(1);
        this.$t = c1139710feg;
        this.l2 = activityPopupTask;
        this.l0 = activityPopupTask2;
        this.l1 = weakReference;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS248S0300000_25(VideoTaskHandler videoTaskHandler, VideoTaskHandler videoTaskHandler2, VideoTaskHelper videoTaskHelper, Function1<? super ITask, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = videoTaskHandler;
        this.l0 = videoTaskHandler2;
        this.l1 = videoTaskHelper;
    }
}

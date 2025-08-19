package kotlin.jvm.internal;

import X.C1080650e7Q;
import X.C1107600eot;
import X.C1107610eou;
import X.C1110030eso;
import X.C1110340etJ;
import X.C1124250fFk;
import X.C1137290fam;
import X.C1139170fdo;
import X.C1139710feg;
import X.C1146020for;
import X.C1148410fsi;
import X.C1153170g0O;
import X.C964100b5R;
import X.C964110b5S;
import X.InterfaceC1097720eYx;
import X.InterfaceC1107450eoe;
import X.TextureViewSurfaceTextureListenerC2349141Gqj;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.TypedValue;
import android.widget.RemoteViews;
import androidx.core.view.MotionEventCompat;
import cn.everphoto.template_panel.viewModel.CutSameMaterialViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.incentive.TaskPageAppWidgetHelper;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel;
import com.bytedance.android.ug.legacy.api.desktopguide.utils.PitayaIntelligenceAbility;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster.toast.ToastStyle;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import com.ss.android.ugc.aweme.lottie.NewAnimationDelegate;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.MiniAppAwemeIpcProviderImpl;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.MiniGameAwemeIpcProviderImpl;
import com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment;
import com.ss.android.ugc.aweme.school.campus2023.verify.VerifySchoolButton;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.reward.TaskSubmitter;
import com.ss.android.ugc.campaign.coin.manager.CoinChecker;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager;
import com.ss.android.ugc.campaign.coin.task.share.CoinShareTaskManager;
import com.ss.android.ugc.campaign.coin.task.share.exception.ShareAntiHiJackException;
import com.ss.android.ugc.campaign.coin.task.share.exception.ShareFreqException;
import com.ss.android.ugc.campaign.coin.task.share.exception.ShareNetworkException;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.cut_ui.TextItem;
import io.reactivex.ObservableEmitter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class ALambdaS601S0200000_25 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS601S0200000_25(Context context, Context context2, Function1<? super RemoteViews, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = context;
        this.l0 = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS601S0200000_25(CutSameMaterialViewModel cutSameMaterialViewModel, InterfaceC1097720eYx interfaceC1097720eYx, int i) {
        super(2);
        this.$t = i;
        this.l1 = cutSameMaterialViewModel;
        this.l0 = interfaceC1097720eYx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS601S0200000_25(PlayVideoTask playVideoTask, C1137290fam c1137290fam, int i) {
        super(2);
        this.$t = i;
        this.l1 = playVideoTask;
        this.l0 = c1137290fam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS601S0200000_25(CoinPendantManager coinPendantManager, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = coinPendantManager;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS601S0200000_25(CoinShareTaskManager coinShareTaskManager, CoinShareTaskManager coinShareTaskManager2, Function1<? super Exception, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = coinShareTaskManager;
        this.l0 = coinShareTaskManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS601S0200000_25(Function2 function2, Function2<? super Boolean, ? super SceneStrategyData, Unit> function22, DesktopRequestData desktopRequestData) {
        super(2);
        this.$t = desktopRequestData;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS601S0200000_25(Function2 function2, Function2<? super Boolean, ? super String, Unit> function22, NewAnimationDelegate newAnimationDelegate) {
        super(2);
        this.$t = newAnimationDelegate;
        this.l0 = function2;
        this.l1 = function22;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS601S0200000_25(DesktopRequestData desktopRequestData, DesktopRequestData desktopRequestData2, Function3<? super Boolean, ? super DesktopRequestData, ? super SceneStrategyData, Unit> function3) {
        super(2);
        this.$t = function3;
        this.l1 = desktopRequestData;
        this.l0 = desktopRequestData2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS601S0200000_25(TaskSubmitter taskSubmitter, TaskSubmitter taskSubmitter2, Function2<? super Integer, ? super String, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l1 = taskSubmitter;
        this.l0 = taskSubmitter2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        String str = (String) obj2;
        ALog.i("TaskSubmitter", "on submit fail");
        ((TaskSubmitter) aLambdaS601S0200000_25.l1).LJFF = false;
        Function2 function2 = (Function2) aLambdaS601S0200000_25.l0;
        if (function2 != null) {
            function2.invoke(num, str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS601S0200000_25(LottieFileManager lottieFileManager, LottieFileManager lottieFileManager2, ObservableEmitter<String> observableEmitter) {
        super(2);
        this.$t = observableEmitter;
        this.l1 = lottieFileManager;
        this.l0 = lottieFileManager2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Function2) aLambdaS601S0200000_25.l0).invoke(Boolean.valueOf(zBooleanValue), (String) obj2);
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = ((NewAnimationDelegate) aLambdaS601S0200000_25.l1).LIZLLL;
        Intrinsics.checkNotNull(textureViewSurfaceTextureListenerC2349141Gqj);
        textureViewSurfaceTextureListenerC2349141Gqj.setIgnoreAttachStatus(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Function2) aLambdaS601S0200000_25.l0).invoke(Boolean.valueOf(zBooleanValue), (String) obj2);
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = ((NewAnimationDelegate) aLambdaS601S0200000_25.l1).LIZLLL;
        Intrinsics.checkNotNull(textureViewSurfaceTextureListenerC2349141Gqj);
        textureViewSurfaceTextureListenerC2349141Gqj.setIgnoreAttachStatus(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        if (!((Boolean) obj).booleanValue()) {
            ((Function0) aLambdaS601S0200000_25.l0).invoke();
        } else {
            DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
            DesktopRequestData desktopRequestData = (DesktopRequestData) aLambdaS601S0200000_25.l1;
            desktopAppManager.getClass();
            DesktopAppManager.LJIIZILJ(true, desktopRequestData);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C1124250fFk.LIZ("douyin_contact_notify_auth", (C1146020for) aLambdaS601S0200000_25.l1);
        new LinkedHashMap().put("target", "major");
        C1148410fsi c1148410fsi = (C1148410fsi) aLambdaS601S0200000_25.l0;
        if (c1148410fsi != null) {
            c1148410fsi.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        C1124250fFk.LIZ("douyin_contact_notify_reject", (C1146020for) aLambdaS601S0200000_25.l1);
        new LinkedHashMap().put("target", "minor");
        C1148410fsi c1148410fsi = (C1148410fsi) aLambdaS601S0200000_25.l0;
        if (c1148410fsi != null) {
            c1148410fsi.LIZLLL();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS601S0200000_25(DesktopRequestData desktopRequestData, DesktopRequestData desktopRequestData2, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l1 = desktopRequestData;
        this.l0 = desktopRequestData2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        String materialId = (String) obj;
        String text = (String) obj2;
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        Intrinsics.checkNotNullParameter(text, "text");
        CutSameMaterialViewModel cutSameMaterialViewModel = (CutSameMaterialViewModel) aLambdaS601S0200000_25.l1;
        List<TextItem> list = cutSameMaterialViewModel.i;
        InterfaceC1097720eYx interfaceC1097720eYx = (InterfaceC1097720eYx) aLambdaS601S0200000_25.l0;
        synchronized (list) {
            Iterator<TextItem> it = cutSameMaterialViewModel.i.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getMaterialId(), materialId)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                List<TextItem> list2 = cutSameMaterialViewModel.i;
                TextItem textItem = list2.get(i);
                list2.set(i, textItem.copy(textItem.duration, textItem.mutable, textItem.materialId, textItem.rotation, textItem.targetStartTime, text));
            }
            interfaceC1097720eYx.LJ(cutSameMaterialViewModel.i.get(i));
            interfaceC1097720eYx.prepare();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                RemoteViews remoteViews = new RemoteViews(((Context) aLambdaS601S0200000_25.l1).getPackageName(), R.layout.__res_0x7f0d35db);
                Keva keva = TaskPageAppWidgetHelper.LIZ;
                remoteViews.setImageViewBitmap(R.id.no5, TaskPageAppWidgetHelper.LIZLLL("TaskPageApp41WidgetAction", bitmap, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                ((Function1) aLambdaS601S0200000_25.l0).invoke(remoteViews);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.inc4.TaskPageApp41WidgetAction$getPictureViews$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ((Function1) aLambdaS601S0200000_25.l0).invoke(null);
            }
        } else {
            ((Function1) aLambdaS601S0200000_25.l0).invoke(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        String strLIZIZ;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SceneStrategyData sceneStrategyData = (SceneStrategyData) obj2;
        String str = ((MiniAppAwemeIpcProviderImpl) aLambdaS601S0200000_25.l1).LIZ;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCanShowDesktopGuide: ");
        sb.append(zBooleanValue);
        sb.append(", reason: ");
        String strLIZIZ2 = null;
        if (sceneStrategyData != null) {
            strLIZIZ = sceneStrategyData.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i(str, objArr);
        IpcBaseCallback ipcBaseCallback = (IpcBaseCallback) aLambdaS601S0200000_25.l0;
        if (sceneStrategyData != null) {
            strLIZIZ2 = sceneStrategyData.LIZIZ();
        }
        ipcBaseCallback.onResponse(100, strLIZIZ2, Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        String strLIZIZ;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SceneStrategyData sceneStrategyData = (SceneStrategyData) obj2;
        String str = ((MiniGameAwemeIpcProviderImpl) aLambdaS601S0200000_25.l1).LIZ;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCanShowDesktopGuide: ");
        sb.append(zBooleanValue);
        sb.append(", reason: ");
        String strLIZIZ2 = null;
        if (sceneStrategyData != null) {
            strLIZIZ = sceneStrategyData.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i(str, objArr);
        IpcBaseCallback ipcBaseCallback = (IpcBaseCallback) aLambdaS601S0200000_25.l0;
        if (sceneStrategyData != null) {
            strLIZIZ2 = sceneStrategyData.LIZIZ();
        }
        ipcBaseCallback.onResponse(100, strLIZIZ2, Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        float fFloatValue = ((Number) obj2).floatValue();
        if (((SchoolVerifyDialogFragment) aLambdaS601S0200000_25.l1).getContext() != null) {
            SchoolVerifyDialogFragment schoolVerifyDialogFragment = (SchoolVerifyDialogFragment) aLambdaS601S0200000_25.l1;
            C1153170g0O c1153170g0O = (C1153170g0O) aLambdaS601S0200000_25.l0;
            c1153170g0O.getClass();
            schoolVerifyDialogFragment.reportLocationTracking(zBooleanValue, SystemClock.elapsedRealtime() - c1153170g0O.LIZ, fFloatValue);
            if (zBooleanValue && fFloatValue > C1080650e7Q.LIZ().getLocationAccuracyDistance()) {
                Context context = ((SchoolVerifyDialogFragment) aLambdaS601S0200000_25.l1).getContext();
                if (context != null) {
                    DuxToast.showText(context, R.string.__res_0x7f11bbfa);
                }
                VerifySchoolButton verifySchoolButton = ((SchoolVerifyDialogFragment) aLambdaS601S0200000_25.l1).submitButton;
                if (verifySchoolButton != null) {
                    verifySchoolButton.LJFF();
                }
            } else {
                ((SchoolVerifyDialogFragment) aLambdaS601S0200000_25.l1).submitSchoolInfo(false, (C1153170g0O) aLambdaS601S0200000_25.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        String strLJI;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        CoinPendantManager coinPendantManager = (CoinPendantManager) aLambdaS601S0200000_25.l1;
        InterfaceC1107450eoe interfaceC1107450eoe = coinPendantManager.q;
        if (interfaceC1107450eoe != null) {
            interfaceC1107450eoe.LIZJ(0L, new ALambdaS856S0100000_25(coinPendantManager, 420));
        }
        CoinPendantManager coinPendantManager2 = (CoinPendantManager) aLambdaS601S0200000_25.l1;
        CoinChecker coinChecker = coinPendantManager2.o;
        if (coinChecker != null) {
            coinChecker.LJII((Context) aLambdaS601S0200000_25.l0, new ALambdaS856S0100000_25(coinPendantManager2, 421));
        }
        C1107600eot c1107600eot = ((CoinPendantManager) aLambdaS601S0200000_25.l1).e;
        if (c1107600eot == null || (strLJI = c1107600eot.LJI()) == null) {
            strLJI = "";
        }
        C1107610eou.LJII(strLJI, "major");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        Exception exc = (Exception) obj;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFailed shareTaskDone ");
        sb.append(exc);
        campaignLogger.e("CoinShareTaskManager", StringBuilderCache.release(sb));
        if (exc instanceof ShareFreqException) {
            ((CoinShareTaskManager) aLambdaS601S0200000_25.l1).LJIILL("金币已经领取过，下次再来");
        } else if (exc instanceof ShareAntiHiJackException) {
            ((CoinShareTaskManager) aLambdaS601S0200000_25.l1).LJIILL("当前操作频繁，领取金币失败");
        } else if (exc instanceof ShareNetworkException) {
            ((CoinShareTaskManager) aLambdaS601S0200000_25.l1).LJIILL("网络开小差，请稍后再试");
        }
        Function1 function1 = (Function1) aLambdaS601S0200000_25.l0;
        if (function1 != null) {
            function1.invoke(exc);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        String str = (String) obj2;
        if (((Boolean) obj).booleanValue()) {
            ALog.i(((LottieFileManager) aLambdaS601S0200000_25.l1).LIZ, "lottie ob: load success");
            ((ObservableEmitter) aLambdaS601S0200000_25.l0).onNext("0");
        } else {
            Throwable th = new Throwable(str);
            String str2 = ((LottieFileManager) aLambdaS601S0200000_25.l1).LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lottie ob: load lottie failed, error=");
            sb.append(th);
            ALog.e(str2, StringBuilderCache.release(sb));
            ((ObservableEmitter) aLambdaS601S0200000_25.l0).tryOnError(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        String str = (String) obj2;
        if (((Boolean) obj).booleanValue()) {
            ALog.i(((LottieFileManager) aLambdaS601S0200000_25.l1).LIZ, "lottie ob: load success");
            ((ObservableEmitter) aLambdaS601S0200000_25.l0).onNext("0");
        } else {
            Throwable th = new Throwable(str);
            String str2 = ((LottieFileManager) aLambdaS601S0200000_25.l1).LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("1lottie ob: load lottie failed, error=");
            sb.append(th);
            ALog.e(str2, StringBuilderCache.release(sb));
            ((ObservableEmitter) aLambdaS601S0200000_25.l0).tryOnError(th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS601S0200000_25(MiniAppAwemeIpcProviderImpl miniAppAwemeIpcProviderImpl, MiniAppAwemeIpcProviderImpl miniAppAwemeIpcProviderImpl2, IpcBaseCallback<Boolean> ipcBaseCallback) {
        super(2);
        this.$t = ipcBaseCallback;
        this.l1 = miniAppAwemeIpcProviderImpl;
        this.l0 = miniAppAwemeIpcProviderImpl2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        C1110030eso c1110030esoLIZ;
        SceneStrategyData sceneStrategyData = (SceneStrategyData) obj2;
        C1110340etJ c1110340etJLIZIZ = null;
        String strLIZIZ = null;
        c1110340etJLIZIZ = null;
        if (!((Boolean) obj).booleanValue()) {
            Function2 function2 = (Function2) aLambdaS601S0200000_25.l0;
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, sceneStrategyData);
            }
            if (sceneStrategyData != null) {
                String strLIZIZ2 = sceneStrategyData.LIZIZ();
                if (strLIZIZ2 == null || StringsKt__StringsKt.isBlank(strLIZIZ2)) {
                    strLIZIZ2 = "server_data_is_illegal";
                }
                sceneStrategyData.LJFF(strLIZIZ2);
            }
            DesktopGuideMonitorModel desktopGuideMonitorModel = DesktopGuideMonitorModel.LIZ;
            DesktopRequestData desktopRequestData = (DesktopRequestData) aLambdaS601S0200000_25.l1;
            if (sceneStrategyData != null) {
                strLIZIZ = sceneStrategyData.LIZIZ();
            }
            DesktopGuideMonitorModel.LIZIZ(desktopRequestData, strLIZIZ);
        } else {
            IDesktopAppService iDesktopAppServiceLJIIZILJ = DesktopAppServiceImpl.LJIIZILJ();
            DesktopRequestData desktopRequestData2 = (DesktopRequestData) aLambdaS601S0200000_25.l1;
            if (sceneStrategyData != null && (c1110030esoLIZ = sceneStrategyData.LIZ()) != null) {
                c1110340etJLIZIZ = c1110030esoLIZ.LIZIZ();
            }
            Boolean boolLJIIJ = iDesktopAppServiceLJIIZILJ.LJIIJ(desktopRequestData2, c1110340etJLIZIZ);
            if (Intrinsics.areEqual(boolLJIIJ, Boolean.FALSE)) {
                if (sceneStrategyData != null) {
                    sceneStrategyData.LJFF("global_can_not_execute");
                }
                Function2 function22 = (Function2) aLambdaS601S0200000_25.l0;
                if (function22 != null) {
                    function22.invoke(boolLJIIJ, sceneStrategyData);
                }
                DesktopGuideMonitorModel desktopGuideMonitorModel2 = DesktopGuideMonitorModel.LIZ;
                DesktopGuideMonitorModel.LIZIZ((DesktopRequestData) aLambdaS601S0200000_25.l1, "global_can_not_execute");
            } else {
                Function2 function23 = (Function2) aLambdaS601S0200000_25.l0;
                if (function23 != null) {
                    function23.invoke(Boolean.TRUE, sceneStrategyData);
                }
                DesktopGuideMonitorModel desktopGuideMonitorModel3 = DesktopGuideMonitorModel.LIZ;
                DesktopGuideMonitorModel.LIZIZ((DesktopRequestData) aLambdaS601S0200000_25.l1, "success");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        String strOptString;
        JSONObject jSONObject;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        DesktopRequestData desktopRequestData = (DesktopRequestData) obj2;
        if (desktopRequestData != null && (jSONObject = desktopRequestData.LJI) != null) {
            strOptString = jSONObject.optString("pitaya_result", "success");
        } else {
            strOptString = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resultFromReason: ");
        sb.append(strOptString);
        sb.append(", intelligenceResult: ");
        sb.append(zBooleanValue);
        ALog.i("PitayaIntelligenceAbility", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(strOptString, "not_allowed")) {
            Object value = PitayaIntelligenceAbility.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("desktop_");
            sb2.append(((DesktopRequestData) aLambdaS601S0200000_25.l1).LIZ);
            sb2.append('_');
            sb2.append(((DesktopRequestData) aLambdaS601S0200000_25.l1).getEnterFrom());
            sb2.append("_libra_result");
            ((Keva) value).storeBoolean(StringBuilderCache.release(sb2), false);
        } else if (zBooleanValue) {
            Object value2 = PitayaIntelligenceAbility.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("desktop_");
            sb3.append(((DesktopRequestData) aLambdaS601S0200000_25.l1).LIZ);
            sb3.append('_');
            sb3.append(((DesktopRequestData) aLambdaS601S0200000_25.l1).getEnterFrom());
            sb3.append("_libra_result");
            ((Keva) value2).storeBoolean(StringBuilderCache.release(sb3), true);
        }
        Function3 function3 = (Function3) aLambdaS601S0200000_25.l0;
        if (function3 != null) {
            function3.invoke(Boolean.valueOf(zBooleanValue), desktopRequestData, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS601S0200000_25 r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            com.bytedance.ug.sdk.luckybird.atomicservice.LuckyVideoPlayState r8 = (com.bytedance.ug.sdk.luckybird.atomicservice.LuckyVideoPlayState) r8
            com.bytedance.ug.sdk.luckybird.atomicservice.LuckyVideoPlayState r9 = (com.bytedance.ug.sdk.luckybird.atomicservice.LuckyVideoPlayState) r9
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "luckyVideoPlayState1"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "播放状态变化"
            r1.append(r0)
            java.lang.String r0 = r9.name()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4 = 3
            java.lang.String r3 = "PlayVideoTask"
            X.C1137170faa.LIZ(r4, r3, r0)
            java.lang.Object r0 = r7.l1
            com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask r0 = (com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask) r0
            r0.getClass()
            X.0faf r0 = X.C1137260faj.LIZ
            java.lang.String r5 = ""
            r2 = 0
            r6 = 1
            if (r0 == 0) goto L5f
            X.0fab r0 = r0.LIZ
            if (r0 == 0) goto L5f
            java.util.List r1 = r0.LIZJ()
            if (r1 == 0) goto L5f
            X.0fad r0 = X.C1137210fae.LIZIZ
            if (r0 == 0) goto L55
            X.0fai r0 = r0.LIZ()
            if (r0 == 0) goto L55
            X.0UtG r0 = r0.getCurrentScene()
            if (r0 == 0) goto L55
            java.lang.String r0 = r0.LIZ
            if (r0 != 0) goto L56
        L55:
            r0 = r5
        L56:
            boolean r0 = r1.contains(r0)
            if (r0 != r6) goto L5f
        L5c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5f:
            java.lang.Object r0 = r7.l0
            X.0fam r0 = (X.C1137290fam) r0
            X.0fau r1 = r0.LIZIZ
            X.0fad r0 = X.C1137210fae.LIZIZ
            if (r0 == 0) goto L79
            X.0fai r0 = r0.LIZ()
            if (r0 == 0) goto L79
            X.0UtG r0 = r0.getCurrentScene()
            if (r0 == 0) goto L79
            java.lang.String r0 = r0.LIZ
            if (r0 != 0) goto L7a
        L79:
            r0 = r5
        L7a:
            boolean r0 = X.C1137240fah.LIZ(r1, r0)
            if (r0 == 0) goto La5
            java.lang.String r3 = r9.name()
            java.lang.String r0 = "PLAYING"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            r1 = 0
            if (r0 == 0) goto L95
            java.lang.Object r0 = r7.l1
            com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask r0 = (com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask) r0
            r0.LJIIJ(r1, r6)
            goto L5c
        L95:
            java.lang.String r0 = "PAUSED"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r7.l1
            com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask r0 = (com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask) r0
            r0.LJIIJ(r1, r2)
            goto L5c
        La5:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "play status changed, is not is white page list "
            r1.append(r0)
            X.0fad r0 = X.C1137210fae.LIZIZ
            if (r0 == 0) goto Lc3
            X.0fai r0 = r0.LIZ()
            if (r0 == 0) goto Lc3
            X.0UtG r0 = r0.getCurrentScene()
            if (r0 == 0) goto Lc3
            java.lang.String r0 = r0.LIZ
            if (r0 == 0) goto Lc3
            r5 = r0
        Lc3:
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1137170faa.LIZ(r4, r3, r0)
            java.lang.Object r1 = r7.l1
            com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask r1 = (com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask) r1
            java.lang.String r0 = "black_list_play"
            r1.LJIIJ(r0, r2)
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS601S0200000_25.invoke$4(kotlin.jvm.internal.ALambdaS601S0200000_25, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS601S0200000_25 aLambdaS601S0200000_25, Object obj, Object obj2) {
        boolean z;
        String strLIZJ;
        C964100b5R c964100b5R;
        Object objValueOf;
        String strLIZIZ;
        C964110b5S c964110b5SLIZ;
        C964110b5S c964110b5SLIZ2;
        C1139710feg c1139710feg = (C1139710feg) obj;
        if (c1139710feg != null && c1139710feg.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (c964100b5R = (C964100b5R) c1139710feg.LIZ()) != null && c964100b5R.LIZ() != null) {
            C1139170fdo c1139170fdo = new C1139170fdo();
            c1139170fdo.LIZIZ(ToastStyle.ToastGoldFlexibility);
            c1139170fdo.LIZLLL = 1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('+');
            C964100b5R c964100b5R2 = (C964100b5R) c1139710feg.LIZ();
            if (c964100b5R2 != null && (c964110b5SLIZ2 = c964100b5R2.LIZ()) != null) {
                objValueOf = Integer.valueOf(c964110b5SLIZ2.LIZ());
            } else {
                objValueOf = "";
            }
            sb.append(objValueOf);
            c1139170fdo.LIZIZ = StringBuilderCache.release(sb);
            C964100b5R c964100b5R3 = (C964100b5R) c1139710feg.LIZ();
            if (c964100b5R3 == null || (c964110b5SLIZ = c964100b5R3.LIZ()) == null || (strLIZIZ = c964110b5SLIZ.LIZIZ()) == null) {
                strLIZIZ = "完成点赞任务奖励";
            }
            c1139170fdo.LIZJ = strLIZIZ;
            c1139170fdo.LIZJ((Context) aLambdaS601S0200000_25.l1);
            ((Function1) aLambdaS601S0200000_25.l0).invoke(Boolean.TRUE);
        } else {
            ((Function1) aLambdaS601S0200000_25.l0).invoke(Boolean.FALSE);
            if (c1139710feg != null && (strLIZJ = c1139710feg.LIZJ()) != null && strLIZJ.length() != 0) {
                DuxToast.showText((Context) aLambdaS601S0200000_25.l1, strLIZJ);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS601S0200000_25(MiniGameAwemeIpcProviderImpl miniGameAwemeIpcProviderImpl, MiniGameAwemeIpcProviderImpl miniGameAwemeIpcProviderImpl2, IpcBaseCallback<Boolean> ipcBaseCallback) {
        super(2);
        this.$t = ipcBaseCallback;
        this.l1 = miniGameAwemeIpcProviderImpl;
        this.l0 = miniGameAwemeIpcProviderImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS601S0200000_25(SchoolVerifyDialogFragment schoolVerifyDialogFragment, C1153170g0O c1153170g0O, int i) {
        super(2);
        this.$t = i;
        this.l1 = schoolVerifyDialogFragment;
        this.l0 = c1153170g0O;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS601S0200000_25(C1146020for c1146020for, C1148410fsi c1148410fsi, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1146020for;
        this.l0 = c1148410fsi;
    }
}

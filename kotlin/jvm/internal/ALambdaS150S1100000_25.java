package kotlin.jvm.internal;

import X.C0X1P;
import X.C1132100fSP;
import X.C1139680fed;
import X.C1139690fee;
import X.C1143070fk6;
import X.C1690690tzM;
import X.C464620I3t;
import X.C549160LYx;
import X.C779860Ubl;
import Y.ACallableS120S0200000_25;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.RemoteViews;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.calendar.PermissionRequestHandler;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.campaign_impl.audio.CampaignAudioManager;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomCreatorCoinModule;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.ActivityPopupTask;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.hybrid.ShowInnerPushMethod;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.IMFriendWidgetGuideDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.marketing.impl.preload.AbstractPreloadService;
import com.ss.android.ugc.aweme.poi.virgo.IVirgoService;
import com.ss.android.ugc.aweme.poi.virgo.VirgoStrategyType;
import com.ss.android.ugc.aweme.profile.widget.MyCollectionWidgetAction;
import com.ss.android.ugc.aweme.social.tools.ComposerToolsService;
import com.ss.android.ugc.aweme.virgo.VirgoServiceImpl;
import com.ss.android.ugc.aweme.welfare.WelfareSunlightConst$UploadReason;
import com.ss.android.ugc.aweme.welfare.WelfareSunlightTaskManager;
import com.ss.android.ugc.aweme.welfare.model.ResponseToJs;
import com.ss.android.ugc.aweme.welfare.model.WelfareSunlightResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.tt.miniapp.process.bdpipc.BdpHostSupportService;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes19.dex */
public class ALambdaS150S1100000_25 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1100000_25(Activity activity, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = activity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1100000_25(String str, C0X1P c0x1p, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c0x1p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS150S1100000_25(String str, String str2, IpcBaseCallback<Boolean> ipcBaseCallback) {
        super(1);
        this.$t = ipcBaseCallback;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1100000_25(String str, IBulletContainer iBulletContainer, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = iBulletContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1100000_25(String str, ShowInnerPushMethod showInnerPushMethod, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = showInnerPushMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1100000_25(String str, IMFriendWidgetGuideDialog iMFriendWidgetGuideDialog, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = iMFriendWidgetGuideDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1100000_25(String str, VideoCountPresenter videoCountPresenter, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = videoCountPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1100000_25(String str, BdpHostSupportService.PluginCallback pluginCallback, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = pluginCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS150S1100000_25(String str, String str2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) {
        Effect effect = (Effect) obj;
        if (effect != null) {
            Map<String, Effect> map = ((ComposerToolsService) aLambdaS150S1100000_25.l1).LIZJ;
            Intrinsics.checkNotNullExpressionValue(map, "access$getEffectOfScenes$p(...)");
            map.put(aLambdaS150S1100000_25.s0, effect);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) {
        VideoCountPresenter videoCountPresenter = (VideoCountPresenter) aLambdaS150S1100000_25.l1;
        videoCountPresenter.D = null;
        if (videoCountPresenter.E) {
            videoCountPresenter.n(aLambdaS150S1100000_25.s0, "scene_feed_live");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractPreloadService abstractPreloadService = (AbstractPreloadService) aLambdaS150S1100000_25.l1;
        abstractPreloadService.LIZJ(aLambdaS150S1100000_25.s0, (ConcurrentHashMap) abstractPreloadService.LJ.getValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.io.File, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) {
        String str = (String) obj;
        if (str != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS150S1100000_25.l1;
            String str2 = aLambdaS150S1100000_25.s0;
            ?? file = new File(str);
            objectRef.element = file;
            Intrinsics.checkNotNull(file);
            if (file.exists()) {
                T t2 = objectRef.element;
                Intrinsics.checkNotNull(t2);
                CampaignAudioManager.LIZIZ((File) t2, str2);
            } else {
                CampaignAudioManager.LIZJ(" file not exist", str2, false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) {
        final PermissionRequestHandler hanlder = (PermissionRequestHandler) obj;
        Intrinsics.checkNotNullParameter(hanlder, "hanlder");
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with((Activity) aLambdaS150S1100000_25.l1, TokenCert.Companion.with(aLambdaS150S1100000_25.s0));
        ezPermissionRequestBuilderWith.permissions("android.permission.WRITE_CALENDAR");
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0fp9
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                if (z) {
                    hanlder.onPermissionGranted(new String[]{"android.permission.WRITE_CALENDAR"});
                } else {
                    hanlder.onPermissionDenied();
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) {
        final Object obj2;
        Map<String, Object> mapLIZIZ;
        IVirgoService iVirgoServiceLJIIIIZZ = VirgoServiceImpl.LJIIIIZZ();
        if (iVirgoServiceLJIIIIZZ != null && (mapLIZIZ = iVirgoServiceLJIIIIZZ.LIZIZ(aLambdaS150S1100000_25.s0, VirgoStrategyType.Smart)) != null) {
            obj2 = mapLIZIZ.get(aLambdaS150S1100000_25.s0);
        } else {
            obj2 = null;
        }
        IBulletContainer iBulletContainer = (IBulletContainer) aLambdaS150S1100000_25.l1;
        if (iBulletContainer != null) {
            final String str = aLambdaS150S1100000_25.s0;
            iBulletContainer.onEvent(new IEvent() { // from class: X.0fGd
                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return str;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    Object obj3 = obj2;
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Any");
                    return obj3;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) {
        WelfareSunlightResponse welfareSunlightResponse = (WelfareSunlightResponse) obj;
        if (((WelfareSunlightConst$UploadReason) aLambdaS150S1100000_25.l1) == WelfareSunlightConst$UploadReason.QUIT) {
            WelfareSunlightTaskManager.LIZIZ(WelfareSunlightTaskManager.LIZ, aLambdaS150S1100000_25.s0, new ResponseToJs(welfareSunlightResponse.LJJLIIIJLLLLLLLZ(), welfareSunlightResponse.LJJLIIIJLJLI(), welfareSunlightResponse.LJJLIIJ()), null, 0, WelfareSunlightTaskManager.LJII, 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema is ");
        sb.append(aLambdaS150S1100000_25.s0);
        ALog.i("BasePushNotification", StringBuilderCache.release(sb));
        SmartRouter.buildRoute(((C0X1P) aLambdaS150S1100000_25.l1).LIZ, aLambdaS150S1100000_25.s0).open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) {
        if (!((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying() && !AppMonitor.INSTANCE.isAppBackground()) {
            C1132100fSP.LJ(aLambdaS150S1100000_25.s0, "video_stop", ((VideoCountPresenter) aLambdaS150S1100000_25.l1).getEnterFrom());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema is ");
        sb.append(aLambdaS150S1100000_25.s0);
        ALog.i("BasePushNotification", StringBuilderCache.release(sb));
        SmartRouter.buildRoute(((C0X1P) aLambdaS150S1100000_25.l1).LIZ, aLambdaS150S1100000_25.s0).open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) {
        Exception exc = (Exception) obj;
        if (!Intrinsics.areEqual(((FeedBottomCreatorCoinModule) aLambdaS150S1100000_25.l1).e.get(aLambdaS150S1100000_25.s0), Boolean.TRUE)) {
            FeedBottomCreatorCoinModule feedBottomCreatorCoinModule = (FeedBottomCreatorCoinModule) aLambdaS150S1100000_25.l1;
            feedBottomCreatorCoinModule.getClass();
            Task.call(new ACallableS120S0200000_25(exc, feedBottomCreatorCoinModule, 2), Task.UI_THREAD_EXECUTOR);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) throws JSONException {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS150S1100000_25.s0.length() > 0) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            StartNodeInfo startNodeInfo = new StartNodeInfo();
            String str = aLambdaS150S1100000_25.s0;
            startNodeInfo.setType("inner_push");
            startNodeInfo.getExtraInfo().putOpt("schema", str);
            btmSDK.externalEvoke(startNodeInfo);
            ShowInnerPushMethod showInnerPushMethod = (ShowInnerPushMethod) aLambdaS150S1100000_25.l1;
            Context context = it.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            showInnerPushMethod.openSchema(context, aLambdaS150S1100000_25.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) {
        Drawable drawable = (Drawable) obj;
        if (IMExtensionsKt.isNonNullOrEmpty(aLambdaS150S1100000_25.s0)) {
            ((ImageView) ((IMFriendWidgetGuideDialog) aLambdaS150S1100000_25.l1).findViewById(R.id.dfs)).setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        ((ImageView) ((IMFriendWidgetGuideDialog) aLambdaS150S1100000_25.l1).findViewById(R.id.dfs)).setImageDrawable(drawable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            String sessionId = aLambdaS150S1100000_25.s0;
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            C1139690fee c1139690fee = C1139680fed.LIZ.get(sessionId);
            if (c1139690fee != null) {
                c1139690fee.LJFF = C1139680fed.LJIILJJIL;
            }
            C1139680fed.LIZIZ(sessionId);
        }
        Function1 function1 = (Function1) aLambdaS150S1100000_25.l1;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) {
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("install ");
        sb.append(aLambdaS150S1100000_25.s0);
        sb.append(" in main process success");
        BdpLogger.i("BdpCustomHostSupportServiceImpl", StringBuilderCache.release(sb));
        ((BdpHostSupportService.PluginCallback) aLambdaS150S1100000_25.l1).onResult(null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) {
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("install ");
        sb.append(aLambdaS150S1100000_25.s0);
        sb.append(" in main process success, calling back child");
        BdpLogger.i("MiniappPluginIpcProviderImpl", StringBuilderCache.release(sb));
        IpcBaseCallback ipcBaseCallback = (IpcBaseCallback) aLambdaS150S1100000_25.l1;
        if (ipcBaseCallback != null) {
            ipcBaseCallback.onResponse(100, null, Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityPopupResponse throwable = ");
        sb.append(th);
        C779860Ubl.LIZ("gold_popup", StringBuilderCache.release(sb));
        IGoldBoosterDialog iGoldBoosterDialog = ((ActivityPopupTask) aLambdaS150S1100000_25.l1).g;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("exception:{");
        sb2.append(th);
        sb2.append('}');
        String strRelease = StringBuilderCache.release(sb2);
        String str = aLambdaS150S1100000_25.s0;
        ActivityPopupTask activityPopupTask = (ActivityPopupTask) aLambdaS150S1100000_25.l1;
        iGoldBoosterDialog.mobRequestFailureEvent(-1, strRelease, str, activityPopupTask.h, activityPopupTask.j);
        ((ActivityPopupTask) aLambdaS150S1100000_25.l1).e = null;
        C1143070fk6.LIZ();
        C549160LYx.LIZ((ActivityPopupTask) aLambdaS150S1100000_25.l1, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, android.widget.RemoteViews] */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS150S1100000_25 aLambdaS150S1100000_25, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
        Context context = (Context) aLambdaS150S1100000_25.l1;
        MyCollectionWidgetAction.f.getClass();
        AppWidgetKey appWidgetKey = MyCollectionWidgetAction.g;
        installStatusUtilLIZIZ.getClass();
        int[] iArrLJ = InstallStatusUtil.LJ(context, appWidgetKey);
        Context context2 = (Context) aLambdaS150S1100000_25.l1;
        String str = aLambdaS150S1100000_25.s0;
        for (int i : iArrLJ) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = new RemoteViews(context2.getPackageName(), R.layout.__res_0x7f0d0057);
            }
            RemoteViews remoteViews = (RemoteViews) callScope.getCallResult().value;
            MyCollectionWidgetAction myCollectionWidgetAction = MyCollectionWidgetAction.f;
            myCollectionWidgetAction.getClass();
            PendingIntent pendingIntentLJIILLIIL = myCollectionWidgetAction.LJIILLIIL(i, context2, MyCollectionWidgetAction.g, str, String.valueOf(R.id.container), "widget", MyCollectionWidgetAction.h.invoke(), null);
            remoteViews.setImageViewBitmap(R.id.djl, bitmap);
            remoteViews.setOnClickPendingIntent(R.id.container, pendingIntentLJIILLIIL);
            C464620I3t.LJ(i, remoteViews, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1100000_25(Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1100000_25(ActivityPopupTask activityPopupTask, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = activityPopupTask;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1100000_25(VideoCountPresenter videoCountPresenter, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoCountPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1100000_25(WelfareSunlightConst$UploadReason welfareSunlightConst$UploadReason, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = welfareSunlightConst$UploadReason;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1100000_25(AbstractPreloadService abstractPreloadService, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = abstractPreloadService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1100000_25(ComposerToolsService composerToolsService, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = composerToolsService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S1100000_25(FeedBottomCreatorCoinModule feedBottomCreatorCoinModule, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedBottomCreatorCoinModule;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS150S1100000_25(Ref.ObjectRef objectRef, Ref.ObjectRef<File> objectRef2, String str) {
        super(1);
        this.$t = str;
        this.l1 = objectRef;
        this.s0 = objectRef2;
    }
}

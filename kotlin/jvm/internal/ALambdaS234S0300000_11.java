package kotlin.jvm.internal;

import X.C0JL6;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.system.ErrnoException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.android.livesdkapi.browse.LiveSubscriberJsEvent;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeServiceImpl;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBarHelper;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.cloudgame.listener.CloudGameMsgListener;
import com.bytedance.minigame.merge.app.minigame.basic.titlebar.MiniGameTitleBarKt;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveMenuItem;
import com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveStreamHelper;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.bytedance.unisus.unicorn.UniApp;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog;
import com.minigame.merge.miniapp.titlemenu.more.MoreMenuV1Dialog;
import com.minigame.merge.miniapp.titlemenu.more.MoreMenuV2Dialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp.bdp.service.ipc.BdpCustomHostSupportServiceImpl;
import com.tt.miniapp.callback.CommonCallback;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.jsbridge.EnumJsType;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.util.ChannelUtil;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS234S0300000_11 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS234S0300000_11(C0JL6 c0jl6, C0JL6 c0jl62, Function2<? super Boolean, ? super String, Unit> function2, CloudGameMsgListener cloudGameMsgListener) {
        super(1);
        this.$t = cloudGameMsgListener;
        this.l1 = c0jl6;
        this.l0 = c0jl62;
        this.l2 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS234S0300000_11(MiniAppFileDao miniAppFileDao, MiniAppFileDao miniAppFileDao2, Ref.ObjectRef<String> objectRef, Ref.LongRef longRef) {
        super(1);
        this.$t = longRef;
        this.l2 = miniAppFileDao;
        this.l0 = miniAppFileDao2;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS234S0300000_11(JsEngine.ScopeCallback scopeCallback, EnumJsType enumJsType, JsRuntime jsRuntime, int i) {
        super(1);
        this.$t = i;
        this.l1 = scopeCallback;
        this.l0 = enumJsType;
        this.l2 = jsRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS234S0300000_11(AbsMoreMenuDialog absMoreMenuDialog, RelativeLayout relativeLayout, RoundedImageView roundedImageView, int i) {
        super(1);
        this.$t = i;
        this.l2 = absMoreMenuDialog;
        this.l0 = relativeLayout;
        this.l1 = roundedImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS234S0300000_11(BdpCustomHostSupportServiceImpl bdpCustomHostSupportServiceImpl, BdpCustomHostSupportServiceImpl bdpCustomHostSupportServiceImpl2, Activity activity, CommonCallback<Object> commonCallback) {
        super(1);
        this.$t = commonCallback;
        this.l2 = bdpCustomHostSupportServiceImpl;
        this.l0 = bdpCustomHostSupportServiceImpl2;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS234S0300000_11(Function1 function1, Function1<? super View, Unit> function12, Function1<? super View, Unit> function13, Context context) {
        super(1);
        this.$t = context;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = function13;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) {
        ((MoreMenuV1Dialog) aLambdaS234S0300000_11.l2).fillFollowView((Button) aLambdaS234S0300000_11.l0, ((Boolean) obj).booleanValue(), (FollowAwemeModel) aLambdaS234S0300000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) {
        ((MoreMenuV1Dialog) aLambdaS234S0300000_11.l2).fillFollowView((Button) aLambdaS234S0300000_11.l0, ((Boolean) obj).booleanValue(), (FollowAwemeModel) aLambdaS234S0300000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) {
        ((MoreMenuV1Dialog) aLambdaS234S0300000_11.l2).fillFollowView((Button) aLambdaS234S0300000_11.l0, ((Boolean) obj).booleanValue(), (FollowAwemeModel) aLambdaS234S0300000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) {
        ((MoreMenuV2Dialog) aLambdaS234S0300000_11.l2).fillFollowView((Button) aLambdaS234S0300000_11.l0, ((Boolean) obj).booleanValue(), (FollowAwemeModel) aLambdaS234S0300000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) {
        ((MoreMenuV2Dialog) aLambdaS234S0300000_11.l2).fillFollowView((Button) aLambdaS234S0300000_11.l0, ((Boolean) obj).booleanValue(), (FollowAwemeModel) aLambdaS234S0300000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) {
        ((MoreMenuV2Dialog) aLambdaS234S0300000_11.l2).fillFollowView((Button) aLambdaS234S0300000_11.l0, ((Boolean) obj).booleanValue(), (FollowAwemeModel) aLambdaS234S0300000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) {
        ((MoreMenuV2Dialog) aLambdaS234S0300000_11.l2).fillFollowView((Button) aLambdaS234S0300000_11.l0, ((Boolean) obj).booleanValue(), (FollowAwemeModel) aLambdaS234S0300000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) {
        AbsBdpTitleBar create = (AbsBdpTitleBar) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        return MiniGameTitleBarKt.getTitleBarConfig(create, (BdpAppContext) aLambdaS234S0300000_11.l0, (ViewGroup) aLambdaS234S0300000_11.l1, (Function0) aLambdaS234S0300000_11.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) {
        ((MoreMenuV1Dialog) aLambdaS234S0300000_11.l2).fillFollowView((Button) aLambdaS234S0300000_11.l0, ((Boolean) obj).booleanValue(), (FollowAwemeModel) aLambdaS234S0300000_11.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) {
        ObjectSerializer objectSerializer = (ObjectSerializer) obj;
        Intrinsics.checkNotNullParameter(objectSerializer, "$this$null");
        objectSerializer.key("deviceInfo").value((Function1<? super ObjectSerializer, Unit>) aLambdaS234S0300000_11.l0);
        objectSerializer.key("hostInfo").value((Function1<? super ObjectSerializer, Unit>) aLambdaS234S0300000_11.l1);
        objectSerializer.key("sdkInfo").value((Function1<? super ObjectSerializer, Unit>) aLambdaS234S0300000_11.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) throws Event {
        JsScopedContext ctx = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        JsEngine.ScopeCallback scopeCallback = (JsEngine.ScopeCallback) aLambdaS234S0300000_11.l1;
        if (scopeCallback != null) {
            scopeCallback.run(ctx);
        } else if (((EnumJsType) aLambdaS234S0300000_11.l0) instanceof EnumJsType.XPluginService) {
            UniApp uniApp = ((JsRuntime) aLambdaS234S0300000_11.l2).getUniApp();
            if (uniApp != null) {
                uniApp.loadPlugin(((EnumJsType.XPluginService) ((EnumJsType) aLambdaS234S0300000_11.l0)).xPluginId);
            } else {
                throw new Event("uniApp is null");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) {
        Flow create = (Flow) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        ((LaunchScheduler) ((MiniAppViewService) aLambdaS234S0300000_11.l2).getAppContext().getService(LaunchScheduler.class)).startLaunch((SchemaInfo) aLambdaS234S0300000_11.l1, (LaunchData) aLambdaS234S0300000_11.l0, "miniAppView");
        ((MiniAppViewService) aLambdaS234S0300000_11.l2).getMMiniAppViewHelper().startLaunch((SchemaInfo) aLambdaS234S0300000_11.l1, (LaunchData) aLambdaS234S0300000_11.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) {
        ObjectSerializer objectSerializer = (ObjectSerializer) obj;
        Intrinsics.checkNotNullParameter(objectSerializer, "$this$null");
        objectSerializer.key("deviceInfo").value((Function1<? super ObjectSerializer, Unit>) aLambdaS234S0300000_11.l0);
        objectSerializer.key("hostInfo").value((Function1<? super ObjectSerializer, Unit>) aLambdaS234S0300000_11.l1);
        objectSerializer.key("sdkInfo").value((Function1<? super ObjectSerializer, Unit>) aLambdaS234S0300000_11.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) {
        BdpAwemeService.AwemeOfficialAccountInfo awemeOfficialAccountInfo = (BdpAwemeService.AwemeOfficialAccountInfo) obj;
        if (awemeOfficialAccountInfo != null) {
            BdpPool.postMain(new ALambdaS131S0400000_11(awemeOfficialAccountInfo, (AbsMoreMenuDialog) aLambdaS234S0300000_11.l2, (RelativeLayout) aLambdaS234S0300000_11.l0, (RoundedImageView) aLambdaS234S0300000_11.l1, 9));
        } else {
            BdpPool.postMain(new ALambdaS842S0100000_11((AbsMoreMenuDialog) aLambdaS234S0300000_11.l2, 465));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) throws Resources.NotFoundException {
        final BdpTitleBar create = (BdpTitleBar) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        Function1 function1 = (Function1) aLambdaS234S0300000_11.l1;
        BdpTitleBar.TitleBarConfig titleBarConfig = new BdpTitleBar.TitleBarConfig(function1, (Function1) aLambdaS234S0300000_11.l2, function1, AFLambdaS364S0000000_11.get$arr$(20), AFLambdaS364S0000000_11.get$arr$(21), AFLambdaS364S0000000_11.get$arr$(22), AFLambdaS364S0000000_11.get$arr$(23), AFLambdaS364S0000000_11.get$arr$(24), AFLambdaS364S0000000_11.get$arr$(25), new ALambdaS895S0100000_11(create, 7));
        final Context context = (Context) aLambdaS234S0300000_11.l0;
        BdpTitleBarHelper.INSTANCE.configTitleBarWithHeight(context, create.getRootView(), create.getStatusBarContainer());
        create.getRootView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: X.0J7Z
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets insets) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(insets, "insets");
                BdpTitleBarHelper.INSTANCE.configTitleBarWithHeight(context, create.getRootView(), create.getStatusBarContainer());
                return view.onApplyWindowInsets(insets);
            }
        });
        create.setLeftViewState(BdpTitleBar.LeftViewState.NONE);
        create.setFeedbackIconVisibility(false);
        create.setRightViewFeedbackVisibility(false);
        create.setLightBackground(true);
        return titleBarConfig;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) {
        Object obj2;
        Map<String, Object> params;
        LiveSubscriberJsEvent liveSubscriberJsEvent = (LiveSubscriberJsEvent) obj;
        Disposable disposable = ((BdpCustomHostSupportServiceImpl) aLambdaS234S0300000_11.l2).a;
        if (disposable != null) {
            disposable.dispose();
        }
        if (liveSubscriberJsEvent != null && (params = liveSubscriberJsEvent.getParams()) != null) {
            obj2 = params.get("pay_code");
        } else {
            obj2 = null;
        }
        if (!(obj2 instanceof Integer)) {
            obj2 = null;
        }
        if (ChannelUtil.isLocalTest()) {
            Context applicationContext = ((Activity) aLambdaS234S0300000_11.l0).getApplicationContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("payCode=");
            sb.append(obj2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(applicationContext, StringBuilderCache.release(sb), 0));
        }
        if (obj2 != null) {
            ((CommonCallback) aLambdaS234S0300000_11.l1).onSuccess(obj2);
        } else {
            ((CommonCallback) aLambdaS234S0300000_11.l1).onFail(4, null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) throws ErrnoException {
        String string;
        JsScopedContext ctx = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (((EnumJsType) aLambdaS234S0300000_11.l0) instanceof EnumJsType.IndustrySdkService) {
            StringBuilder sb = StringBuilderCache.get();
            File file = (File) aLambdaS234S0300000_11.l1;
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(((JsRuntime) aLambdaS234S0300000_11.l2).context);
            Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "context.filesDir");
            sb.append(FilesKt__UtilsKt.relativeToOrSelf(file, fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir).toURL());
            sb.append("?from=industry");
            string = StringBuilderCache.release(sb);
        } else {
            File file2 = (File) aLambdaS234S0300000_11.l1;
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(((JsRuntime) aLambdaS234S0300000_11.l2).context);
            Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir2, "context.filesDir");
            string = FilesKt__UtilsKt.relativeToOrSelf(file2, fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir2).toURL().toString();
            Intrinsics.checkNotNullExpressionValue(string, "{\n                    sr…tring()\n                }");
        }
        ctx.loadJs(((File) aLambdaS234S0300000_11.l1).getAbsolutePath(), string);
        ctx.pop();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject extra = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(extra, "extra");
        JSONObject jSONObjectOptJSONObject2 = extra.optJSONObject("pkg_preload_info");
        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(String.valueOf(((MiniAppFileDao) aLambdaS234S0300000_11.l2).metaInfo.versionCode))) != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS234S0300000_11.l0;
            ?? OptString = jSONObjectOptJSONObject.optString("preloadId");
            Intrinsics.checkNotNullExpressionValue(OptString, "info.optString(\"preloadId\")");
            objectRef.element = OptString;
            ((Ref.LongRef) aLambdaS234S0300000_11.l1).element = jSONObjectOptJSONObject.optLong("preloadTs");
            jSONObjectOptJSONObject2.remove(String.valueOf(((MiniAppFileDao) aLambdaS234S0300000_11.l2).metaInfo.versionCode));
        }
        return extra;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) {
        ((GameLiveServiceImpl) aLambdaS234S0300000_11.l2).setLiveAllowed$minigame_ext_live_stream_release(((Boolean) obj).booleanValue());
        GLiveMenuItem mMenuItem$minigame_ext_live_stream_release = ((GameLiveServiceImpl) aLambdaS234S0300000_11.l2).getMMenuItem$minigame_ext_live_stream_release();
        if (mMenuItem$minigame_ext_live_stream_release != null) {
            mMenuItem$minigame_ext_live_stream_release.updateMenuVisibility();
        }
        if (((GameLiveServiceImpl) aLambdaS234S0300000_11.l2).isLiveAllowed$minigame_ext_live_stream_release() && ((GameLiveServiceImpl) aLambdaS234S0300000_11.l2).getMStreamHelper$minigame_ext_live_stream_release() == null) {
            BdpLogger.i("GLive.client.service", "lazy load GLiveStreamHelper object.");
            GameLiveServiceImpl gameLiveServiceImpl = (GameLiveServiceImpl) aLambdaS234S0300000_11.l2;
            GameLiveServiceImpl gameLiveServiceImpl2 = (GameLiveServiceImpl) aLambdaS234S0300000_11.l2;
            gameLiveServiceImpl.setMStreamHelper$minigame_ext_live_stream_release(new GLiveStreamHelper(gameLiveServiceImpl2, (GameEngineType) aLambdaS234S0300000_11.l1, aLambdaS234S0300000_11.l0, gameLiveServiceImpl2.getAppContext()));
        }
        GameLiveServiceImpl gameLiveServiceImpl3 = (GameLiveServiceImpl) aLambdaS234S0300000_11.l2;
        synchronized (gameLiveServiceImpl3) {
            gameLiveServiceImpl3.mSuffixMetaReady = true;
            int i = gameLiveServiceImpl3.mPendingCheckLive;
            if (i != 0) {
                gameLiveServiceImpl3.onTimeToCheckLive(i);
                gameLiveServiceImpl3.mPendingCheckLive = 0;
            }
        }
        if (((GameLiveServiceImpl) aLambdaS234S0300000_11.l2).isLiveAllowed$minigame_ext_live_stream_release()) {
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11((GameLiveServiceImpl) aLambdaS234S0300000_11.l2, 317));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) {
        final AwemeUserInfoModel result = (AwemeUserInfoModel) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        InnerEventHelper.mpAwemeFollowCheckResult(((AwemeServiceImpl) aLambdaS234S0300000_11.l2).getAppContext(), result.getUid(), result.getAwemeId(), result.getNickName(), Boolean.valueOf(result.getHasFollowed()));
        if (result.getHasFollowed()) {
            BasicUiService basicUiService = (BasicUiService) ((AwemeServiceImpl) aLambdaS234S0300000_11.l2).getAppContext().getService(BasicUiService.class);
            String string = ((AwemeServiceImpl) aLambdaS234S0300000_11.l2).getAppContext().getApplicationContext().getString(R.string.__res_0x7f115ad7);
            Intrinsics.checkNotNullExpressionValue(string, "appContext.applicationCo…_m_string_follow_success)");
            basicUiService.showToast(string, 800L);
            FollowAwemeCallback followAwemeCallback = (FollowAwemeCallback) aLambdaS234S0300000_11.l1;
            if (followAwemeCallback != null) {
                followAwemeCallback.onFollowAwemeResult(Boolean.TRUE);
            }
            InnerEventHelper.mpAwemeFollowResult(((AwemeServiceImpl) aLambdaS234S0300000_11.l2).getAppContext(), result.getAwemeId(), result.getNickName(), result.getUid(), Boolean.TRUE, "0", null, "cp_function_api");
        } else {
            final int awemeFollowDialogTodayShowCount = ((AwemeServiceImpl) aLambdaS234S0300000_11.l2).getAwemeFollowDialogTodayShowCount();
            int awemeFollowDialogMaxShowNumber = ((AwemeServiceImpl) aLambdaS234S0300000_11.l2).getAwemeFollowDialogMaxShowNumber();
            Object[] objArr = new Object[2];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("app id: ");
            String appId = ((AwemeServiceImpl) aLambdaS234S0300000_11.l2).getAppContext().getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            sb.append(appId);
            sb.append(", ");
            objArr[0] = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aweme follow dialog today show count: ");
            sb2.append(awemeFollowDialogTodayShowCount);
            sb2.append(", max show number: ");
            sb2.append(awemeFollowDialogMaxShowNumber);
            objArr[1] = StringBuilderCache.release(sb2);
            BdpLogger.i("AwemServiceImpl", objArr);
            if (awemeFollowDialogTodayShowCount >= awemeFollowDialogMaxShowNumber) {
                FollowAwemeCallback followAwemeCallback2 = (FollowAwemeCallback) aLambdaS234S0300000_11.l1;
                if (followAwemeCallback2 != null) {
                    followAwemeCallback2.onFailure(-6, null);
                }
                InnerEventHelper.mpAwemeFollowResult(((AwemeServiceImpl) aLambdaS234S0300000_11.l2).getAppContext(), result.getAwemeId(), result.getNickName(), result.getUid(), Boolean.FALSE, null, "popup_show_cnt_upper_limit", "cp_function_api");
            } else {
                final AwemeServiceImpl awemeServiceImpl = (AwemeServiceImpl) aLambdaS234S0300000_11.l2;
                final Activity activity = (Activity) aLambdaS234S0300000_11.l0;
                final FollowAwemeCallback followAwemeCallback3 = (FollowAwemeCallback) aLambdaS234S0300000_11.l1;
                BdpPool.runOnMain(new Function0<Unit>() { // from class: com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeServiceImpl$followAwemeAccountDirectly$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
                    @Override // kotlin.jvm.functions.Function0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                        /*
                            r13 = this;
                            com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeServiceImpl r0 = r2
                            com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeFollowDialog r0 = r0.followDialog
                            r2 = 0
                            if (r0 == 0) goto L9b
                            java.lang.String r1 = r0.getUid()
                        Lb:
                            com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel r0 = r3
                            java.lang.String r0 = r0.getUid()
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 == 0) goto L5a
                            com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeServiceImpl r0 = r2
                            com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeFollowDialog r0 = r0.followDialog
                            if (r0 == 0) goto L58
                            java.lang.String r1 = r0.getName()
                        L21:
                            com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel r0 = r3
                            java.lang.String r0 = r0.getNickName()
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 == 0) goto L5a
                            com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeServiceImpl r0 = r2
                            com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeFollowDialog r0 = r0.followDialog
                            if (r0 == 0) goto L37
                            java.lang.String r2 = r0.getIconUrl()
                        L37:
                            com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel r0 = r3
                            java.lang.String r0 = r0.getAvatar()
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                            if (r0 == 0) goto L5a
                            com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeServiceImpl r0 = r2
                            com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeFollowDialog r0 = r0.followDialog
                            if (r0 == 0) goto L4c
                            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r0)
                        L4c:
                            com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeServiceImpl r1 = r2
                            int r0 = r6
                            int r0 = r0 + 1
                            r1.markAwemeFollowDialogShown(r0)
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        L58:
                            r1 = r2
                            goto L21
                        L5a:
                            com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeServiceImpl r2 = r2
                            com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeFollowDialog r3 = new com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeFollowDialog
                            com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeServiceImpl r0 = r2
                            com.bytedance.bdp.appbase.context.BdpAppContext r4 = r0.getAppContext()
                            android.app.Activity r5 = r4
                            com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback r6 = r5
                            com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel r0 = r3
                            java.lang.String r7 = r0.getUid()
                            com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel r0 = r3
                            java.lang.String r8 = r0.getSecUid()
                            com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel r0 = r3
                            java.lang.String r9 = r0.getAvatar()
                            com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel r0 = r3
                            java.lang.String r10 = r0.getNickName()
                            com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel r0 = r3
                            java.lang.String r11 = r0.getAwemeId()
                            com.tt.miniapp.component.awemeuser.AwemeUIUtil r1 = com.tt.miniapp.component.awemeuser.AwemeUIUtil.INSTANCE
                            com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel r0 = r3
                            com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel$VerifyType r0 = r0.getVerifyType()
                            int r12 = r1.getVerifyIconResId(r0)
                            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r3)
                            r2.followDialog = r3
                            goto L4c
                        L9b:
                            r1 = r2
                            goto Lb
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.business.aweme.AwemeServiceImpl$followAwemeAccountDirectly$1$1.invoke():java.lang.Object");
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS234S0300000_11 aLambdaS234S0300000_11, Object obj) throws JSONException {
        ArrayList paths = (ArrayList) obj;
        Intrinsics.checkNotNullParameter(paths, "paths");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download cloud to paths: ");
        sb.append(paths);
        BdpLogger.i("XGroundOpenPlatformListener", StringBuilderCache.release(sb));
        if (paths.isEmpty() && (Intrinsics.areEqual(((C0JL6) aLambdaS234S0300000_11.l1).LIZLLL, UGCMonitor.TYPE_VIDEO) || Intrinsics.areEqual(((C0JL6) aLambdaS234S0300000_11.l1).LIZLLL, "picture"))) {
            BdpLogger.e("XGroundOpenPlatformListener", "paths is null, share fail for video and picture");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("callback_id", ((C0JL6) aLambdaS234S0300000_11.l1).LJIIJ);
            jSONObject.put("code", -1001);
            jSONObject.put("failMsg", "paths is null, share fail for video and picture");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onCloudFileTransfer callback: false, ");
            sb2.append(jSONObject);
            BdpLogger.e("XGroundOpenPlatformListener", StringBuilderCache.release(sb2));
            Function2 function2 = (Function2) aLambdaS234S0300000_11.l0;
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            Context applicationContext = ((CloudGameMsgListener) aLambdaS234S0300000_11.l2).LIZ.getApplicationContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext.applicationContext.applicationContext");
            toastUtils.showToast(applicationContext, "分享失败，本地路径为空", 0);
        } else {
            String str = ((C0JL6) aLambdaS234S0300000_11.l1).LIZLLL;
            if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
                JSONObject jSONObject2 = ((C0JL6) aLambdaS234S0300000_11.l1).LIZJ;
                if (jSONObject2 != null) {
                    jSONObject2.put("videoPath", paths.get(0));
                }
            } else if (Intrinsics.areEqual(str, "picture")) {
                JSONArray jSONArray = new JSONArray();
                int size = paths.size();
                for (int i = 0; i < size; i++) {
                    jSONArray.put(paths.get(i));
                }
                JSONObject jSONObject3 = ((C0JL6) aLambdaS234S0300000_11.l1).LIZJ;
                if (jSONObject3 != null) {
                    jSONObject3.put("picturePath", jSONArray);
                }
            } else {
                ((C0JL6) aLambdaS234S0300000_11.l1).LJI = (String) paths.get(0);
            }
            ((CloudGameMsgListener) aLambdaS234S0300000_11.l2).LIZJ((C0JL6) aLambdaS234S0300000_11.l1, (Function2) aLambdaS234S0300000_11.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS234S0300000_11(MiniAppViewService miniAppViewService, SchemaInfo schemaInfo, LaunchData launchData, int i) {
        super(1);
        this.$t = i;
        this.l2 = miniAppViewService;
        this.l1 = schemaInfo;
        this.l0 = launchData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS234S0300000_11(AwemeServiceImpl awemeServiceImpl, FollowAwemeCallback followAwemeCallback, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l2 = awemeServiceImpl;
        this.l1 = followAwemeCallback;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS234S0300000_11(GameLiveServiceImpl gameLiveServiceImpl, GameEngineType gameEngineType, Object obj, int i) {
        super(1);
        this.$t = i;
        this.l2 = gameLiveServiceImpl;
        this.l1 = gameEngineType;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS234S0300000_11(EnumJsType enumJsType, File file, JsRuntime jsRuntime, int i) {
        super(1);
        this.$t = i;
        this.l0 = enumJsType;
        this.l1 = file;
        this.l2 = jsRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS234S0300000_11(BdpAppContext bdpAppContext, BdpAppContext bdpAppContext2, ViewGroup viewGroup, Function0<Boolean> function0) {
        super(1);
        this.$t = function0;
        this.l0 = bdpAppContext;
        this.l1 = bdpAppContext2;
        this.l2 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS234S0300000_11(Function1 function1, Function1<? super ObjectSerializer, Unit> function12, Function1<? super ObjectSerializer, Unit> function13, Function1<? super ObjectSerializer, Unit> function14) {
        super(1);
        this.$t = function14;
        this.l0 = function1;
        this.l1 = function12;
        this.l2 = function13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS234S0300000_11(MoreMenuV1Dialog moreMenuV1Dialog, Button button, FollowAwemeModel followAwemeModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = moreMenuV1Dialog;
        this.l0 = button;
        this.l1 = followAwemeModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS234S0300000_11(MoreMenuV2Dialog moreMenuV2Dialog, Button button, FollowAwemeModel followAwemeModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = moreMenuV2Dialog;
        this.l0 = button;
        this.l1 = followAwemeModel;
    }
}

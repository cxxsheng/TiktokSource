package kotlin.jvm.internal;

import O.O;
import X.C0IX9;
import X.C0J5S;
import X.C0JOG;
import X.C0JTD;
import X.C1797310wlK;
import X.C472780IZd;
import X.C473260IaP;
import X.C482310Ip0;
import X.C490350J4s;
import X.C490470J5e;
import X.C491450J8y;
import X.InterfaceC1797330wlM;
import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.widget.Button;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.app.miniapp.business.unisus.UnisusCloudSyncServiceImpl;
import com.bytedance.bdp.app.miniapp.core.event.MiniAppEventBridge;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppDebugPkgReader;
import com.bytedance.bdp.app.miniapp.pkg.app.XPluginPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.preload.PreloadTask;
import com.bytedance.bdp.appbase.base.bdptask.TracePoint;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.request.contextservice.CpDownloadService;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestHeaders;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.cpapi.impl.handler.net.CreateDownloadTaskApiHandler;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomDrawableConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.CustomDialogContentData;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSyncData;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareBaseInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.module.custom.GLiveGameCustomHelper;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.minigame.merge.appbase.titlebar.BdpTitleBarHelper;
import com.bytedance.minigame.merge.cpapi.impl.handler.net.CreateDownloadGameAppTaskApiHandler;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.proto.plugin.PackageInfo;
import com.bytedance.unisus.unicorn.UniApp;
import com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncData;
import com.google.gson.Gson;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.miniapp.business.ui.BdpTitleBarService;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.net.contextservice.GameAppDownloadService;
import com.minigame.merge.miniapp.popup.BdpPopupService;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.titlemenu.MenuDialogService;
import com.minigame.merge.miniapp.titlemenu.more.AbsDialog;
import com.minigame.merge.miniapp.titlemenu.more.MoreMenuV1Dialog;
import com.ss.android.ugc.aweme.discover.model.history.SearchHistoryPO;
import com.ss.android.ugc.aweme.miniapp.bdp.model.ProductInfo;
import com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.LiveShelfAnchorView;
import com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.plugin.LiveAnchorPlugin;
import com.ss.android.ugc.aweme.miniapp.utils.GsonUtil;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.business.ui.BdpTitleBarService;
import com.tt.miniapp.business.ui.BdpTitleBarState;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.page.AlertBeforeUnloadConfigServiceImpl;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.process.manager.base.StartProcessKey;
import com.tt.option.share.ShareInfoModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS484S0200000_11 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS484S0200000_11(MiniAppDebugPkgReader miniAppDebugPkgReader, File file, int i) {
        super(1);
        this.$t = i;
        this.l1 = miniAppDebugPkgReader;
        this.l0 = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS484S0200000_11(PreloadTask preloadTask, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l1 = preloadTask;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS484S0200000_11(Flow flow, Flow flow2, Ref.ObjectRef<PuppetValue<N>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = flow;
        this.l0 = flow2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS484S0200000_11(BdpTitleBarService.StateObserver stateObserver, BdpTitleBarService.StateObserver stateObserver2, Function1<? super C0J5S, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = stateObserver;
        this.l0 = stateObserver2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS484S0200000_11(GameTimeline gameTimeline, GameTimeline gameTimeline2, Ref.ObjectRef<TMGRuntime> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = gameTimeline;
        this.l0 = gameTimeline2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS484S0200000_11(MoreMenuV1Dialog moreMenuV1Dialog, Button button, int i) {
        super(1);
        this.$t = i;
        this.l1 = moreMenuV1Dialog;
        this.l0 = button;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS484S0200000_11(LiveShelfAnchorView liveShelfAnchorView, ShareInfoModel shareInfoModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = liveShelfAnchorView;
        this.l0 = shareInfoModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS484S0200000_11(BdpTitleBarService.StateObserver stateObserver, BdpTitleBarService.StateObserver stateObserver2, Function1<? super BdpTitleBarState, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = stateObserver;
        this.l0 = stateObserver2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS484S0200000_11(JsRuntime jsRuntime, XPluginPkgInfo xPluginPkgInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = jsRuntime;
        this.l0 = xPluginPkgInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS484S0200000_11(AlertBeforeUnloadConfigServiceImpl alertBeforeUnloadConfigServiceImpl, CustomDialogContentData customDialogContentData, int i) {
        super(1);
        this.$t = i;
        this.l1 = alertBeforeUnloadConfigServiceImpl;
        this.l0 = customDialogContentData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS484S0200000_11(List list, List<? extends Object> list2, Function1<? super List<SearchHistoryPO>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS484S0200000_11(Function0 function0, Function0<Boolean> function02, BdpAppContext bdpAppContext) {
        super(1);
        this.$t = bdpAppContext;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS484S0200000_11(Function2 function2, Function2<? super Integer, ? super Boolean, Unit> function22, GLiveGameCustomHelper gLiveGameCustomHelper) {
        super(1);
        this.$t = gLiveGameCustomHelper;
        this.l0 = function2;
        this.l1 = function22;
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

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        JsScopedContext it = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        UniApp uniApp = ((JsRuntime) aLambdaS484S0200000_11.l1).uniApp();
        if (uniApp != null) {
            uniApp.preloadPlugin(((XPluginPkgInfo) aLambdaS484S0200000_11.l0).LIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        ((MoreMenuV1Dialog) aLambdaS484S0200000_11.l1).fillFollowView((Button) aLambdaS484S0200000_11.l0, ((Boolean) obj).booleanValue(), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        ((MoreMenuV1Dialog) aLambdaS484S0200000_11.l1).fillFollowView((Button) aLambdaS484S0200000_11.l0, ((Boolean) obj).booleanValue(), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        BdpAwemeService.AwemeOfficialAccountInfo awemeOfficialAccountInfo = (BdpAwemeService.AwemeOfficialAccountInfo) obj;
        if (awemeOfficialAccountInfo != null) {
            ((MoreMenuV1Dialog) aLambdaS484S0200000_11.l1).fillFollowView((Button) aLambdaS484S0200000_11.l0, awemeOfficialAccountInfo.mHasFollowed, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        BdpTitleBarState it = (BdpTitleBarState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((BdpTitleBarService.StateObserver) aLambdaS484S0200000_11.l1).isActive()) {
            ((Function1) aLambdaS484S0200000_11.l0).invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        Flow create = (Flow) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        return ((Function2) aLambdaS484S0200000_11.l0).invoke(create, aLambdaS484S0200000_11.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        Flow create = (Flow) obj;
        Intrinsics.checkNotNullParameter(create, "$this$create");
        byte[] bytes = FilesKt__FileReadWriteKt.readBytes((File) aLambdaS484S0200000_11.l0);
        if (bytes.length == 10 && Intrinsics.areEqual(new String(bytes, Charsets.UTF_8), "// deleted")) {
            return null;
        }
        return bytes;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        C0J5S it = (C0J5S) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((BdpTitleBarService.StateObserver) aLambdaS484S0200000_11.l1).a.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
            ((Function1) aLambdaS484S0200000_11.l0).invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        Flow it = (Flow) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.put(AppbrandViewWindowBase.PAGE_TASK_STATUS, 1);
        it.put(AppbrandViewWindowBase.PAGE_LOAD_CALLBACK, (AppbrandViewWindowBase.PkgLoadCallback) aLambdaS484S0200000_11.l0);
        ((AppbrandViewWindowBase) aLambdaS484S0200000_11.l1).mCurrentPageTaskFlow = it;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        BdpHostSyncData it = (BdpHostSyncData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = new String(it.getData(), Charsets.UTF_8);
        ((Function1) aLambdaS484S0200000_11.l0).invoke(new UnisusCloudSyncData(it.getDid(), it.getUid(), it.getTopic(), str, it.getPublishTs(), it.getReceiveTs()));
        BdpLogger.i(((UnisusCloudSyncServiceImpl) aLambdaS484S0200000_11.l1).TAG, "receive", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        boolean zIsGame;
        BdpCustomDrawableConfig bdpCustomDrawableConfig;
        Drawable appLoadingMoreMenuDrawable;
        Drawable appLoadingCloseIconDrawable;
        Drawable appLoadingCapsuleDrawable;
        IAppInfo appInfo;
        AbsBdpTitleBar.DrawableStyle it = (AbsBdpTitleBar.DrawableStyle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS484S0200000_11.l0;
        AbsBdpTitleBar absBdpTitleBar = (AbsBdpTitleBar) aLambdaS484S0200000_11.l1;
        BdpCustomUiConfig hostCustomUiConfig = BdpTitleBarHelper.INSTANCE.getHostCustomUiConfig();
        if (bdpAppContext != null && (appInfo = bdpAppContext.getAppInfo()) != null) {
            zIsGame = appInfo.isGame();
        } else {
            zIsGame = true;
        }
        Drawable drawable = null;
        if (hostCustomUiConfig != null && (bdpCustomDrawableConfig = hostCustomUiConfig.getBdpCustomDrawableConfig()) != null) {
            if (zIsGame) {
                appLoadingMoreMenuDrawable = bdpCustomDrawableConfig.getGameLoadingMoreMenuDrawable();
            } else {
                appLoadingMoreMenuDrawable = bdpCustomDrawableConfig.getAppLoadingMoreMenuDrawable();
            }
            it.setMoreIconDrawable(appLoadingMoreMenuDrawable);
            if (zIsGame) {
                appLoadingCloseIconDrawable = bdpCustomDrawableConfig.getGameLoadingCloseIconDrawable();
            } else {
                appLoadingCloseIconDrawable = bdpCustomDrawableConfig.getAppLoadingCloseIconDrawable();
            }
            it.setCloseIconDrawable(appLoadingCloseIconDrawable);
            if (zIsGame) {
                appLoadingCapsuleDrawable = bdpCustomDrawableConfig.getGameLoadingCapsuleDrawable();
            } else {
                appLoadingCapsuleDrawable = bdpCustomDrawableConfig.getAppLoadingCapsuleDrawable();
            }
            if (appLoadingCapsuleDrawable != null) {
                absBdpTitleBar.setDividerVisibility(false);
                drawable = appLoadingCapsuleDrawable;
            } else if (!zIsGame && hostCustomUiConfig.isExcludeCapsuleBackground()) {
                absBdpTitleBar.setDividerVisibility(false);
            } else {
                absBdpTitleBar.setDividerVisibility(true);
            }
            it.setRightViewBackground(drawable);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        List listEmptyList;
        List originData = (List) obj;
        Intrinsics.checkNotNullParameter(originData, "originData");
        List list = (List) aLambdaS484S0200000_11.l0;
        if (list != null && !list.isEmpty()) {
            listEmptyList = (List) aLambdaS484S0200000_11.l0;
            if (!(listEmptyList instanceof List) || listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : originData) {
            if (!CollectionsKt___CollectionsKt.contains(listEmptyList, ((SearchHistoryPO) obj2).getType())) {
                arrayList.add(obj2);
            }
        }
        Function1 function1 = (Function1) aLambdaS484S0200000_11.l1;
        if (function1 != null) {
            function1.invoke(arrayList);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.bytedance.bdp.appbase.chain.PuppetValue, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        long time;
        String eventKeyName;
        TracePoint tracePoint = (TracePoint) obj;
        if (tracePoint != null) {
            time = tracePoint.getTime() - System.currentTimeMillis();
        } else {
            time = 0;
        }
        Flow flow = (Flow) aLambdaS484S0200000_11.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JoinAbsent:");
        if (tracePoint != null) {
            eventKeyName = tracePoint.getEventKeyName();
        } else {
            eventKeyName = null;
        }
        sb.append(eventKeyName);
        sb.append(" ofsMs:");
        sb.append(time);
        sb.append(' ');
        sb.append(((Flow) aLambdaS484S0200000_11.l1).LJIILL);
        ?? SuspendChain = flow.suspendChain(StringBuilderCache.release(sb));
        ((Ref.ObjectRef) aLambdaS484S0200000_11.l0).element = SuspendChain;
        return SuspendChain;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra(StartProcessKey.EntryType.key, PreloadEntryType.PreloadApp.INSTANCE.name);
        intent.putExtra(StartProcessKey.PreloadId.key, ((PreloadTask) aLambdaS484S0200000_11.l1).preloadId);
        intent.putExtra(StartProcessKey.StartTime.key, System.currentTimeMillis());
        intent.putExtra(StartProcessKey.ExtraParams.key, (Bundle) aLambdaS484S0200000_11.l0);
        intent.putExtra(StartProcessKey.TriggerProcessId.key, Process.myPid());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) throws JSONException {
        Event.Builder builder = (Event.Builder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            CustomDialogContentData customDialogContentData = (CustomDialogContentData) aLambdaS484S0200000_11.l0;
            jSONObject.put("item_id", customDialogContentData.getId());
            jSONObject.put("icon", customDialogContentData.getIcon());
            jSONObject.put("desc", customDialogContentData.getDesc());
            jSONArray.put(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pag.AlertBeforeUnloadConfigServiceImpl$showCustomDialog$4$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(((AlertBeforeUnloadConfigServiceImpl) aLambdaS484S0200000_11.l1).TAG, "putOpt error", e);
        }
        builder.kv("open_log", jSONArray);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.bytedance.bdp.appbase.chain.PuppetValue, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        long time;
        String eventKeyName;
        TracePoint tracePoint = (TracePoint) obj;
        if (tracePoint != null) {
            time = tracePoint.getTime() - System.currentTimeMillis();
        } else {
            time = 0;
        }
        Flow flow = (Flow) aLambdaS484S0200000_11.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WaitAbsent:");
        if (tracePoint != null) {
            eventKeyName = tracePoint.getEventKeyName();
        } else {
            eventKeyName = null;
        }
        sb.append(eventKeyName);
        sb.append(" ofsMs:");
        sb.append(time);
        sb.append(' ');
        sb.append(((Flow) aLambdaS484S0200000_11.l1).LJIILL);
        ?? SuspendChain = flow.suspendChain(StringBuilderCache.release(sb));
        ((Ref.ObjectRef) aLambdaS484S0200000_11.l0).element = SuspendChain;
        return SuspendChain;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((Function2) aLambdaS484S0200000_11.l0).invoke(21104, Boolean.valueOf(((GLiveGameCustomHelper) aLambdaS484S0200000_11.l1).getService().isLiving()));
        } else {
            ((GLiveGameCustomHelper) aLambdaS484S0200000_11.l1).getService().stopLive("game_trigger", new ALambdaS536S0200000_11((Function2) aLambdaS484S0200000_11.l0, (Function2<? super Integer, ? super Boolean, Unit>) aLambdaS484S0200000_11.l1, (GLiveGameCustomHelper) 64));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        String strLIZJ;
        String strLIZ;
        String strLIZJ2;
        String strLIZIZ;
        BaseOperateResult it = (BaseOperateResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLIZLLL = null;
        if (it.isSuccess()) {
            Function1 function1 = (Function1) aLambdaS484S0200000_11.l0;
            DataFetchResult.Companion companion = DataFetchResult.Companion;
            C490350J4s c490350J4s = ((GameAppDownloadService) aLambdaS484S0200000_11.l1).downloadUrlResponse;
            if (c490350J4s == null || (strLIZJ = c490350J4s.LIZJ()) == null) {
                strLIZJ = "";
            }
            function1.invoke(companion.createOK(strLIZJ));
            StringBuilder sb = StringBuilderCache.get();
            C490350J4s c490350J4s2 = ((GameAppDownloadService) aLambdaS484S0200000_11.l1).downloadUrlResponse;
            if (c490350J4s2 != null) {
                strLIZ = c490350J4s2.LIZ();
            } else {
                strLIZ = null;
            }
            sb.append(strLIZ);
            sb.append("?task_id=");
            C490350J4s c490350J4s3 = ((GameAppDownloadService) aLambdaS484S0200000_11.l1).downloadUrlResponse;
            if (c490350J4s3 != null) {
                strLIZJ2 = c490350J4s3.LIZJ();
            } else {
                strLIZJ2 = null;
            }
            sb.append(strLIZJ2);
            sb.append("&pre_url=");
            C490350J4s c490350J4s4 = ((GameAppDownloadService) aLambdaS484S0200000_11.l1).downloadUrlResponse;
            if (c490350J4s4 != null) {
                strLIZIZ = c490350J4s4.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            sb.append(strLIZIZ);
            sb.append("&title=");
            C490350J4s c490350J4s5 = ((GameAppDownloadService) aLambdaS484S0200000_11.l1).downloadUrlResponse;
            if (c490350J4s5 != null) {
                strLIZLLL = c490350J4s5.LIZLLL();
            }
            sb.append(strLIZLLL);
            sb.append("&disable_auto_expose=1&enable_webview_select_search=1&need_out_animation=right&font_scale=1.0");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(HostAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
            sb2.append("://webview?url=");
            sb2.append(strRelease);
            String strRelease2 = StringBuilderCache.release(sb2);
            Activity currentActivity = ((GameAppDownloadService) aLambdaS484S0200000_11.l1).getAppContext().getCurrentActivity();
            if (currentActivity != null) {
                GameAppDownloadService gameAppDownloadService = (GameAppDownloadService) aLambdaS484S0200000_11.l1;
                C490470J5e c490470J5e = new C490470J5e();
                c490470J5e.LIZLLL = 0;
                C491450J8y.LJIIIZ(gameAppDownloadService.getAppContext(), currentActivity, strRelease2, c490470J5e);
            }
        } else {
            ((Function1) aLambdaS484S0200000_11.l0).invoke(DataFetchResult.Companion.createErrorFrom(it, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) throws JSONException {
        JsScopedContext it = (JsScopedContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            ((GameTimeline) aLambdaS484S0200000_11.l1).getAppContext().getLog().i("GameTimeline", "#getLastDrawCallData start");
            String lastDrawCallData = ((TMGRuntime) ((Ref.ObjectRef) aLambdaS484S0200000_11.l0).element).LJFF.getLastDrawCallData();
            ((GameTimeline) aLambdaS484S0200000_11.l1).getAppContext().getLog().i("GameTimeline", O.C("#getLastDrawCallData end：", lastDrawCallData));
            if (lastDrawCallData != null && lastDrawCallData.length() != 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", "na_lasted_draw_infos");
                jSONObject.put("timestamp", System.currentTimeMillis());
                jSONObject.put("params", new JSONObject());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("common", jSONObject2);
                jSONObject2.put("na_lasted_draw_infos", lastDrawCallData);
                ((GameTimeline) aLambdaS484S0200000_11.l1).diagnosePointEvent(jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.rep1.gam53.GameTimeline$reportLastedDrawCall$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) throws JSONException {
        long j;
        String preloadIdKey;
        JSONObject jSONObjectOptJSONObject;
        JSONObject extraObj = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(extraObj, "extraObj");
        JSONObject jSONObjectOptJSONObject2 = extraObj.optJSONObject("_preload_record_");
        if (jSONObjectOptJSONObject2 == null) {
            return Boolean.FALSE;
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
        String xPluginFileName = PluginManager.getXPluginFileName((PackageInfo) aLambdaS484S0200000_11.l0);
        while (true) {
            j = 0;
            if (itKeys.hasNext()) {
                preloadIdKey = itKeys.next();
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(preloadIdKey);
                if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(xPluginFileName)) != null && jSONObjectOptJSONObject.optLong("used_ts") == 0) {
                    jSONObjectOptJSONObject.put("used_ts", System.currentTimeMillis());
                    Intrinsics.checkNotNullExpressionValue(preloadIdKey, "preloadIdKey");
                    break;
                }
            } else {
                preloadIdKey = "";
                break;
            }
        }
        if (preloadIdKey.length() == 0) {
            return Boolean.FALSE;
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject(preloadIdKey);
        if (jSONObjectOptJSONObject4 == null) {
            return Boolean.FALSE;
        }
        Iterator<String> itKeys2 = jSONObjectOptJSONObject4.keys();
        boolean z = true;
        while (itKeys2.hasNext()) {
            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject(itKeys2.next());
            if (jSONObjectOptJSONObject5 != null) {
                if (jSONObjectOptJSONObject5.optLong("used_ts") == j) {
                    if (new File(PluginManager.getXPluginPkgDir(), xPluginFileName).exists()) {
                        z = false;
                    } else {
                        itKeys2.remove();
                    }
                } else {
                    String strOptString = jSONObjectOptJSONObject5.optString("xplugin_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "nextXPluginItem.optString(\"xplugin_id\")");
                    long jOptLong = jSONObjectOptJSONObject5.optLong("used_ts");
                    String strOptString2 = jSONObjectOptJSONObject5.optString("version");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "nextXPluginItem.optString(\"version\")");
                    ((ArrayList) aLambdaS484S0200000_11.l1).add(new C0IX9(jOptLong, jSONObjectOptJSONObject5.optLong("preload_ts"), preloadIdKey, strOptString, strOptString2));
                }
            }
            j = 0;
        }
        if (z) {
            jSONObjectOptJSONObject2.remove(preloadIdKey);
        }
        ArrayList arrayList = (ArrayList) aLambdaS484S0200000_11.l1;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: com.tt.miniapp.PluginManager$checkAndCleanPreloadRecord$1$invoke$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C0IX9) t2).LIZJ), Long.valueOf(((C0IX9) t3).LIZJ));
                }
            });
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        CpDownloadService.DownloadState it = (CpDownloadService.DownloadState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IApiRuntimeBase apiRuntime = ((ApiInvokeInfo) aLambdaS484S0200000_11.l0).getApiRuntime();
        ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
        IApiRuntimeBase currentApiRuntime = ((CreateDownloadTaskApiHandler) aLambdaS484S0200000_11.l1).getCurrentApiRuntime();
        String apiOnDownloadTaskStateChange = ((CreateDownloadTaskApiHandler) aLambdaS484S0200000_11.l1).getApiOnDownloadTaskStateChange();
        C0JTD c0jtd = new C0JTD();
        c0jtd.LIZ.put("state", "progressUpdate");
        c0jtd.LIZ.put("downloadTaskId", Integer.valueOf(it.getTaskId()));
        c0jtd.LIZ.put("progress", Integer.valueOf((int) it.getProgress()));
        c0jtd.LIZ.put("totalBytesWritten", Long.valueOf(it.getTotalBytesWritten()));
        c0jtd.LIZ.put("totalBytesExpectedToWrite", Long.valueOf(it.getTotalBytesExpectedToWrite()));
        apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, apiOnDownloadTaskStateChange, new BdpCpApiInvokeParam(c0jtd.LIZ)).build());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Boolean) ((Function0) aLambdaS484S0200000_11.l1).invoke()).booleanValue()) {
            new C473260IaP("mp_more_btn_click", (BdpAppContext) aLambdaS484S0200000_11.l0, null, null).LIZ();
            BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS484S0200000_11.l0;
            C482310Ip0.LJJJJJL(bdpAppContext, Boolean.TRUE, bdpAppContext.getAppInfo().getAppId(), ((BdpAppContext) aLambdaS484S0200000_11.l0).getAppInfo().getTtId(), ((BdpAppContext) aLambdaS484S0200000_11.l0).getAppInfo().getAppName(), "more_select", "", "", "");
            JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL("mg_npe_fix_switch");
            if (jSONObjectLIZLLL != null && !jSONObjectLIZLLL.optBoolean("switch", true)) {
                BdpPopupService bdpPopupService = (BdpPopupService) ((BdpAppContext) aLambdaS484S0200000_11.l0).getService(BdpPopupService.class);
                AbsDialog menuDialog = ((MenuDialogService) ((BdpAppContext) aLambdaS484S0200000_11.l0).getService(MenuDialogService.class)).getMenuDialog();
                Intrinsics.checkNotNullExpressionValue(menuDialog, "appContext.getService(Me…e::class.java).menuDialog");
                InterfaceC1797330wlM.LLLZZ.getClass();
                bdpPopupService.submit(new C1797310wlK(menuDialog));
            } else {
                AbsDialog menuDialog2 = ((MenuDialogService) ((BdpAppContext) aLambdaS484S0200000_11.l0).getService(MenuDialogService.class)).getMenuDialog();
                if (menuDialog2 != null) {
                    BdpPopupService bdpPopupService2 = (BdpPopupService) ((BdpAppContext) aLambdaS484S0200000_11.l0).getService(BdpPopupService.class);
                    InterfaceC1797330wlM.LLLZZ.getClass();
                    bdpPopupService2.submit(new C1797310wlK(menuDialog2));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("API start live acted:code=");
        sb.append(iIntValue);
        BdpLogger.i("GLive.client.m.custom.api", StringBuilderCache.release(sb));
        if (iIntValue != -240 && iIntValue != -63) {
            if (iIntValue != 0) {
                ((Function2) aLambdaS484S0200000_11.l0).invoke(Integer.valueOf(iIntValue), Boolean.valueOf(((GLiveGameCustomHelper) aLambdaS484S0200000_11.l1).getService().isLiving()));
            } else {
                ((Function2) aLambdaS484S0200000_11.l0).invoke(0, Boolean.valueOf(((GLiveGameCustomHelper) aLambdaS484S0200000_11.l1).getService().isLiving()));
            }
        } else {
            ((Function2) aLambdaS484S0200000_11.l0).invoke(21104, Boolean.valueOf(((GLiveGameCustomHelper) aLambdaS484S0200000_11.l1).getService().isLiving()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        Pair pair;
        DataFetchResult result = (DataFetchResult) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.isSuccess()) {
            IApiRuntimeBase apiRuntime = ((ApiInvokeInfo) aLambdaS484S0200000_11.l0).getApiRuntime();
            ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
            IApiRuntimeBase currentApiRuntime = ((CreateDownloadGameAppTaskApiHandler) aLambdaS484S0200000_11.l1).getCurrentApiRuntime();
            C0JOG c0jog = new C0JOG();
            c0jog.LIZ.put("downloadGameTaskId", Integer.valueOf(((CreateDownloadGameAppTaskApiHandler) aLambdaS484S0200000_11.l1).taskId));
            c0jog.LIZ.put("state", "success");
            apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, "onDownloadGameTaskStateChange", new BdpCpApiInvokeParam(c0jog.LIZ)).build());
        } else {
            String errMsg = result.getErrMsg();
            if (result.isRequestFailError()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request fail ");
                sb.append(result.getNetErrorCode());
                sb.append(' ');
                sb.append(errMsg);
                errMsg = StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb)).toString();
                pair = new Pair(74, "F");
            } else if (result.isPlatformServerError()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("platform server ");
                sb2.append(result.getNetErrorCode());
                sb2.append(' ');
                sb2.append(errMsg);
                errMsg = StringsKt__StringsKt.trim((CharSequence) StringBuilderCache.release(sb2)).toString();
                pair = new Pair(75, "F");
            } else {
                pair = new Pair(Integer.valueOf(((CreateDownloadGameAppTaskApiHandler) aLambdaS484S0200000_11.l1).NO_PACKAGE_EXIT_CODE), "D");
            }
            IApiRuntimeBase apiRuntime2 = ((ApiInvokeInfo) aLambdaS484S0200000_11.l0).getApiRuntime();
            ApiInvokeInfo.Builder.Companion companion2 = ApiInvokeInfo.Builder.Companion;
            IApiRuntimeBase currentApiRuntime2 = ((CreateDownloadGameAppTaskApiHandler) aLambdaS484S0200000_11.l1).getCurrentApiRuntime();
            C0JOG c0jog2 = new C0JOG();
            c0jog2.LIZ.put("downloadGameTaskId", Integer.valueOf(((CreateDownloadGameAppTaskApiHandler) aLambdaS484S0200000_11.l1).taskId));
            c0jog2.LIZ.put("state", "fail");
            c0jog2.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
            c0jog2.LIZ.put("errNo", 10401);
            c0jog2.LIZ.put("errorCode", pair.getFirst());
            c0jog2.LIZ.put("errorType", pair.getSecond());
            apiRuntime2.handleApiInvoke(companion2.create(currentApiRuntime2, "onDownloadGameTaskStateChange", new BdpCpApiInvokeParam(c0jog2.LIZ)).build());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) throws JSONException {
        String str;
        String startPage;
        String str2;
        String string;
        String str3;
        String str4;
        String str5;
        String schema;
        String entryPath;
        Object data;
        BdpShareBaseInfo.ShareExtraInfo shareExtraInfo;
        BdpShareBaseInfo.ShareExtraInfo shareExtraInfo2;
        BdpShareBaseInfo.ShareExtraInfo shareExtraInfo3;
        Boolean bool;
        BdpShareBaseInfo.ShareAppInfo shareAppInfo;
        BdpShareBaseInfo.ShareAppInfo shareAppInfo2;
        JSONObject bdpLog;
        BdpShareBaseInfo.ShareAppInfo shareAppInfo3;
        BdpShareBaseInfo.ShareAppInfo shareAppInfo4;
        String snapshotUrl = (String) obj;
        Intrinsics.checkNotNullParameter(snapshotUrl, "snapshotUrl");
        LiveShelfAnchorView liveShelfAnchorView = (LiveShelfAnchorView) aLambdaS484S0200000_11.l1;
        ShareInfoModel shareInfoModel = (ShareInfoModel) aLambdaS484S0200000_11.l0;
        String currentPage = liveShelfAnchorView.LIZJ();
        ProductInfo productInfo = ((LiveShelfAnchorView) aLambdaS484S0200000_11.l1).LJIIIZ;
        Intrinsics.checkNotNullParameter(currentPage, "currentPage");
        LiveAnchorPlugin liveAnchorPlugin = liveShelfAnchorView.LIZJ;
        liveAnchorPlugin.getClass();
        SchemaInfo.Companion companion = SchemaInfo.Companion;
        Object data2 = null;
        if (shareInfoModel != null && (shareAppInfo4 = shareInfoModel.shareAppInfo) != null) {
            str = shareAppInfo4.schema;
        } else {
            str = null;
        }
        SchemaInfo schemaInfo = companion.parse(str);
        if (schemaInfo != null) {
            startPage = schemaInfo.getStartPage();
        } else {
            startPage = null;
        }
        if (shareInfoModel != null && (shareAppInfo3 = shareInfoModel.shareAppInfo) != null) {
            str2 = shareAppInfo3.schema;
        } else {
            str2 = null;
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder(str2);
        SchemaInfo schemeInfo = liveAnchorPlugin.LIZ.getAppInfo().getSchemeInfo();
        String str6 = "";
        if (schemeInfo == null || (bdpLog = schemeInfo.getBdpLog()) == null || (string = JSONObjectProtectorUtils.getString(bdpLog, "enter_position")) == null) {
            string = "";
        }
        builder.bdpLogField("enter_position", string);
        boolean zBooleanValue = false;
        if (startPage == null || StringsKt__StringsKt.isBlank(startPage)) {
            builder.startPage(currentPage);
        }
        SchemaInfo schemaInfoBuild = builder.build();
        JSONObject jSONObject = new JSONObject();
        if (shareInfoModel == null || (str3 = shareInfoModel.title) == null) {
            str3 = "";
        }
        jSONObject.put(MiPushMessage.KEY_TITLE, str3);
        if (shareInfoModel == null || (shareAppInfo2 = shareInfoModel.shareAppInfo) == null || (str4 = shareAppInfo2.appName) == null) {
            str4 = "";
        }
        jSONObject.put("appName", str4);
        if (shareInfoModel == null || (shareAppInfo = shareInfoModel.shareAppInfo) == null || (str5 = shareAppInfo.appIcon) == null) {
            str5 = "";
        }
        jSONObject.put("appIcon", str5);
        if (schemaInfoBuild == null || (schema = schemaInfoBuild.toSchema()) == null) {
            schema = "";
        }
        jSONObject.put("schema", schema);
        AppConfig appConfigCache = ((AbsPkgSource) liveAnchorPlugin.LIZ.getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache == null || (entryPath = appConfigCache.getEntryPath()) == null) {
            entryPath = "";
        }
        jSONObject.put("homePath", entryPath);
        jSONObject.put("snapshotPath", snapshotUrl);
        jSONObject.put("currentPage", currentPage);
        if (shareInfoModel != null && (shareExtraInfo3 = shareInfoModel.shareExtra) != null && (bool = (Boolean) shareExtraInfo3.getData("isJumpToOrderPage")) != null) {
            zBooleanValue = bool.booleanValue();
        }
        jSONObject.put("isJumpToOtherPage", zBooleanValue);
        if (shareInfoModel != null && (shareExtraInfo2 = shareInfoModel.shareExtra) != null) {
            data = shareExtraInfo2.getData("jumpToOrderPageAppId");
        } else {
            data = null;
        }
        jSONObject.put("jumpToOtherPageAppId", data);
        if (shareInfoModel != null && (shareExtraInfo = shareInfoModel.shareExtra) != null) {
            data2 = shareExtraInfo.getData("jumpToOrderPageQuery");
        }
        jSONObject.put("jumpToOtherPageQuery", data2);
        Bundle bundle = new Bundle();
        bundle.putString("mount_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        bundle.putBoolean("is_shelf", true);
        if (GsonUtil.LIZ == null) {
            GsonUtil.LIZ = new Gson();
        }
        bundle.putString("product_info", GsonProtectorUtils.toJson(GsonUtil.LIZ, productInfo));
        MiniAppEventBridge miniAppEventBridge = MiniAppEventBridge.INSTANCE;
        String appId = liveAnchorPlugin.LIZ.getAppInfo().getAppId();
        if (appId != null) {
            str6 = appId;
        }
        miniAppEventBridge.dispatchEventAsync(str6, "on_mount_page", bundle);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS484S0200000_11 aLambdaS484S0200000_11, Object obj) {
        String errMsg;
        JSONObject json;
        CpDownloadService.DownloadResult it = (CpDownloadService.DownloadResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isSuccess()) {
            IApiRuntimeBase apiRuntime = ((ApiInvokeInfo) aLambdaS484S0200000_11.l0).getApiRuntime();
            ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
            IApiRuntimeBase currentApiRuntime = ((CreateDownloadTaskApiHandler) aLambdaS484S0200000_11.l1).getCurrentApiRuntime();
            String apiOnDownloadTaskStateChange = ((CreateDownloadTaskApiHandler) aLambdaS484S0200000_11.l1).getApiOnDownloadTaskStateChange();
            C0JTD c0jtd = new C0JTD();
            c0jtd.LIZ.put("downloadTaskId", Integer.valueOf(it.getTaskId()));
            c0jtd.LIZ.put("state", "success");
            c0jtd.LIZ.put("statusCode", it.getStatusCode());
            c0jtd.LIZ.put("filePath", it.getFilePath());
            c0jtd.LIZ.put("tempFilePath", it.getTempFilePath());
            RequestHeaders header = it.getHeader();
            if (header != null) {
                json = header.toJson();
            } else {
                json = null;
            }
            c0jtd.LIZ.put("header", json);
            c0jtd.LIZ.put("profile", it.getProfile());
            c0jtd.LIZ.put("networkInfo", it.getNetworkInfo());
            apiRuntime.handleApiInvoke(companion.create(currentApiRuntime, apiOnDownloadTaskStateChange, new BdpCpApiInvokeParam(c0jtd.LIZ)).build());
        } else {
            if (it.getThrowable() != null) {
                errMsg = AbsApiHandler.Companion.nativeExceptionExtraInfo(it.getThrowable());
            } else {
                errMsg = it.getErrMsg();
            }
            IApiRuntimeBase apiRuntime2 = ((ApiInvokeInfo) aLambdaS484S0200000_11.l0).getApiRuntime();
            ApiInvokeInfo.Builder.Companion companion2 = ApiInvokeInfo.Builder.Companion;
            IApiRuntimeBase currentApiRuntime2 = ((CreateDownloadTaskApiHandler) aLambdaS484S0200000_11.l1).getCurrentApiRuntime();
            String apiOnDownloadTaskStateChange2 = ((CreateDownloadTaskApiHandler) aLambdaS484S0200000_11.l1).getApiOnDownloadTaskStateChange();
            C0JTD c0jtd2 = new C0JTD();
            c0jtd2.LIZ.put("downloadTaskId", Integer.valueOf(it.getTaskId()));
            c0jtd2.LIZ.put("state", "fail");
            c0jtd2.LIZ.put("statusCode", it.getStatusCode());
            c0jtd2.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
            c0jtd2.LIZ.put("errNo", it.getErrNo());
            c0jtd2.LIZ.put("errorCode", it.getErrCode());
            c0jtd2.LIZ.put("errorType", it.getErrType());
            c0jtd2.LIZ.put("networkInfo", it.getNetworkInfo());
            apiRuntime2.handleApiInvoke(companion2.create(currentApiRuntime2, apiOnDownloadTaskStateChange2, new BdpCpApiInvokeParam(c0jtd2.LIZ)).build());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS484S0200000_11(ApiInvokeInfo apiInvokeInfo, CreateDownloadGameAppTaskApiHandler createDownloadGameAppTaskApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = apiInvokeInfo;
        this.l1 = createDownloadGameAppTaskApiHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS484S0200000_11(PackageInfo packageInfo, PackageInfo packageInfo2, ArrayList<C0IX9> arrayList) {
        super(1);
        this.$t = arrayList;
        this.l0 = packageInfo;
        this.l1 = packageInfo2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS484S0200000_11(AppbrandViewWindowBase.PkgLoadCallback pkgLoadCallback, AppbrandViewWindowBase appbrandViewWindowBase, int i) {
        super(1);
        this.$t = i;
        this.l0 = pkgLoadCallback;
        this.l1 = appbrandViewWindowBase;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS484S0200000_11(BdpAppContext bdpAppContext, AbsBdpTitleBar absBdpTitleBar, int i) {
        super(1);
        this.$t = i;
        this.l0 = bdpAppContext;
        this.l1 = absBdpTitleBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS484S0200000_11(Function2 function2, Function2<? super Flow, ? super R, ? extends N> function22, R r) {
        super(1);
        this.$t = r;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS484S0200000_11(Function1 function1, Function1<? super DataFetchResult<String>, Unit> function12, GameAppDownloadService gameAppDownloadService) {
        super(1);
        this.$t = gameAppDownloadService;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS484S0200000_11(Function1 function1, Function1<? super UnisusCloudSyncData, Unit> function12, UnisusCloudSyncServiceImpl unisusCloudSyncServiceImpl) {
        super(1);
        this.$t = unisusCloudSyncServiceImpl;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS484S0200000_11(ApiInvokeInfo apiInvokeInfo, CreateDownloadTaskApiHandler createDownloadTaskApiHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = apiInvokeInfo;
        this.l1 = createDownloadTaskApiHandler;
    }
}

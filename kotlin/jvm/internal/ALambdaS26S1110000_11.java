package kotlin.jvm.internal;

import android.content.Context;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.app.interactgame.biz.ui.container.InnerInteractAppView;
import com.bytedance.bdp.app.interactgame.biz.ui.container.loading.InteractLoadingView;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.file.localcache.MiniAppLocalCacheManager;
import com.tt.miniapp.debug.remote.DebugEventHelper;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.debug.remote.RemoteDebugSocket;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.trust.BdpDynamicContainerSettingsHelper;
import com.tt.miniapp.trust.BdpDynamicPreloadModel;
import com.tt.miniapp.view.lift.LiftLayout;
import com.tt.miniapp.view.refresh.NewMiniappRefreshHeaderView;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public class ALambdaS26S1110000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S1110000_11 aLambdaS26S1110000_11) {
        MiniAppLocalCacheManager.INSTANCE.cleanMiniAppStorageInternal((Context) aLambdaS26S1110000_11.l1, aLambdaS26S1110000_11.s0, aLambdaS26S1110000_11.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS26S1110000_11 aLambdaS26S1110000_11) {
        LiftLayout mContentView = ((AppbrandSinglePage) aLambdaS26S1110000_11.l1).getMContentView();
        final AppbrandSinglePage appbrandSinglePage = (AppbrandSinglePage) aLambdaS26S1110000_11.l1;
        final boolean z = aLambdaS26S1110000_11.z2;
        final String str = aLambdaS26S1110000_11.s0;
        return Boolean.valueOf(TimonTransmit.android_view_View_post(mContentView, new Runnable() { // from class: com.tt.miniapp.page.AppbrandSinglePage$postOnPageResize$send$1$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float currentScreenRation;
                if (appbrandSinglePage.getMContentView().getState() == 0) {
                    currentScreenRation = 1.0f;
                } else {
                    currentScreenRation = appbrandSinglePage.getMContentView().getCurrentScreenRation();
                }
                MiniAppViewService miniAppViewService = (MiniAppViewService) appbrandSinglePage.getAppContext().getService(MiniAppViewService.class);
                String mPageUrl = appbrandSinglePage.getMPageUrl();
                int renderWidth = appbrandSinglePage.getRenderWidth();
                int renderHeight = appbrandSinglePage.getRenderHeight();
                boolean z2 = z;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(", ");
                sb.append(appbrandSinglePage.hashCode());
                miniAppViewService.checkPageSizeChange$miniapp_basic_release(mPageUrl, renderWidth, renderHeight, currentScreenRation, z2, StringBuilderCache.release(sb));
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S1110000_11 aLambdaS26S1110000_11) {
        InnerInteractAppView innerInteractAppView = (InnerInteractAppView) aLambdaS26S1110000_11.l1;
        if (!innerInteractAppView.e) {
            final InteractLoadingView interactLoadingView = innerInteractAppView.a;
            final String str = aLambdaS26S1110000_11.s0;
            final boolean z = aLambdaS26S1110000_11.z2;
            interactLoadingView.getClass();
            Intrinsics.checkNotNullParameter(str, "str");
            if (!interactLoadingView.c) {
                BdpAppContext bdpAppContext = interactLoadingView.n;
                Intrinsics.checkNotNull(bdpAppContext);
                bdpAppContext.getLog().i(interactLoadingView.a, "#showFailMessage");
                ThreadUtil.runOnUIThread(new Runnable() { // from class: X.0J7D
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ boolean c = false;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context;
                        int i;
                        SpannableString spannableString;
                        interactLoadingView.p = true;
                        TextView textView = interactLoadingView.h;
                        if (textView != null) {
                            Intrinsics.checkNotNull(textView);
                            textView.setVisibility(4);
                        }
                        NewMiniappRefreshHeaderView newMiniappRefreshHeaderView = interactLoadingView.i;
                        if (newMiniappRefreshHeaderView != null) {
                            Intrinsics.checkNotNull(newMiniappRefreshHeaderView);
                            newMiniappRefreshHeaderView.pauseAnimation();
                            NewMiniappRefreshHeaderView newMiniappRefreshHeaderView2 = interactLoadingView.i;
                            Intrinsics.checkNotNull(newMiniappRefreshHeaderView2);
                            newMiniappRefreshHeaderView2.setVisibility(4);
                        }
                        TextView textView2 = interactLoadingView.l;
                        Intrinsics.checkNotNull(textView2);
                        textView2.setVisibility(0);
                        if (z) {
                            if (this.c) {
                                context = interactLoadingView.getContext();
                                i = R.string.__res_0x7f11597e;
                            } else {
                                context = interactLoadingView.getContext();
                                i = R.string.__res_0x7f115a9f;
                            }
                            String string = context.getString(i);
                            Intrinsics.checkNotNullExpressionValue(string, "if (canRestart) context.…                        )");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str);
                            sb.append(' ');
                            sb.append(string);
                            String strRelease = StringBuilderCache.release(sb);
                            TextView textView3 = interactLoadingView.l;
                            Intrinsics.checkNotNull(textView3);
                            if (interactLoadingView.getMeasuredWidth() - UIUtils.dip2Px(interactLoadingView.getContext(), 150.0f) > textView3.getPaint().measureText(strRelease)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(str);
                                sb2.append(' ');
                                sb2.append(string);
                                spannableString = new SpannableString(StringBuilderCache.release(sb2));
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("\n                            ");
                                sb3.append(str);
                                sb3.append("\n                            ");
                                sb3.append(string);
                                sb3.append("\n                            ");
                                spannableString = new SpannableString(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb3)));
                            }
                            TextView textView4 = interactLoadingView.l;
                            Intrinsics.checkNotNull(textView4);
                            textView4.setMovementMethod(LinkMovementMethod.getInstance());
                            final InteractLoadingView interactLoadingView2 = interactLoadingView;
                            final boolean z2 = this.c;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0J7L
                                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                public final void updateDrawState(TextPaint ds) {
                                    Intrinsics.checkNotNullParameter(ds, "ds");
                                    super.updateDrawState(ds);
                                    ds.setColor(-16734501);
                                    ds.setUnderlineText(false);
                                }

                                @Override // android.text.style.ClickableSpan
                                public final void onClick(View widget) {
                                    String str2;
                                    InteractLaunchSchedulerService interactLaunchSchedulerService;
                                    ExitReasonService exitReasonService;
                                    Intrinsics.checkNotNullParameter(widget, "widget");
                                    BdpAppContext bdpAppContext2 = interactLoadingView2.n;
                                    Intrinsics.checkNotNull(bdpAppContext2);
                                    BdpAppContextLogger log = bdpAppContext2.getLog();
                                    String str3 = interactLoadingView2.a;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("spanErr#onClick -> ");
                                    if (z2) {
                                        str2 = "restart";
                                    } else {
                                        str2 = "exit";
                                    }
                                    sb4.append(str2);
                                    log.i(str3, StringBuilderCache.release(sb4));
                                    if (z2) {
                                        InteractLoadingView interactLoadingView3 = interactLoadingView2;
                                        BdpAppContext bdpAppContext3 = interactLoadingView3.n;
                                        Intrinsics.checkNotNull(bdpAppContext3);
                                        bdpAppContext3.getAppInfo();
                                        EcoCoreEvent.Companion.builder("mp_restart_miniapp", interactLoadingView3.n, null, null).flush();
                                        BdpAppContext bdpAppContext4 = interactLoadingView3.n;
                                        Intrinsics.checkNotNull(bdpAppContext4);
                                        ((LaunchAppService) bdpAppContext4.getService(LaunchAppService.class)).restartApp(false, "launch fail");
                                        return;
                                    }
                                    InteractLoadingView interactLoadingView4 = interactLoadingView2;
                                    BdpAppContext bdpAppContext5 = interactLoadingView4.n;
                                    if (bdpAppContext5 != null && (exitReasonService = (ExitReasonService) bdpAppContext5.getService(ExitReasonService.class)) != null) {
                                        exitReasonService.setExitReason(ExitReason.LAUNCH_ERROR, "launch_loading_view");
                                    }
                                    BdpAppContext bdpAppContext6 = interactLoadingView4.n;
                                    if (bdpAppContext6 == null || (interactLaunchSchedulerService = (InteractLaunchSchedulerService) bdpAppContext6.getService(InteractLaunchSchedulerService.class)) == null) {
                                        return;
                                    }
                                    interactLaunchSchedulerService.tryFinishApp(202);
                                }
                            }, spannableString.length() - string.length(), spannableString.length(), 17);
                            TextView textView5 = interactLoadingView.l;
                            Intrinsics.checkNotNull(textView5);
                            textView5.setHighlightColor(0);
                            TextView textView6 = interactLoadingView.l;
                            Intrinsics.checkNotNull(textView6);
                            textView6.setText(spannableString);
                            return;
                        }
                        TextView textView7 = interactLoadingView.l;
                        Intrinsics.checkNotNull(textView7);
                        textView7.setText(str);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS26S1110000_11 aLambdaS26S1110000_11) {
        String debugStatus;
        int webSocketStatus;
        String localDebugUrl;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - ((RemoteDebugManager) aLambdaS26S1110000_11.l1).mWebSocketConnectedTs;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        RemoteDebugManager remoteDebugManager = (RemoteDebugManager) aLambdaS26S1110000_11.l1;
        long j = jElapsedRealtime2 - remoteDebugManager.mStartOpenDebugTs;
        BdpAppContext appContext = remoteDebugManager.getAppContext();
        String str = aLambdaS26S1110000_11.s0;
        RemoteDebugSocket remoteDebugSocket = ((RemoteDebugManager) aLambdaS26S1110000_11.l1).mSocket;
        if (remoteDebugSocket == null || (debugStatus = remoteDebugSocket.getDebugStatus()) == null) {
            debugStatus = "NOT_INIT";
        }
        RemoteDebugSocket remoteDebugSocket2 = ((RemoteDebugManager) aLambdaS26S1110000_11.l1).mSocket;
        if (remoteDebugSocket2 != null) {
            webSocketStatus = remoteDebugSocket2.getWebSocketStatus();
        } else {
            webSocketStatus = -1;
        }
        if (((RemoteDebugManager) aLambdaS26S1110000_11.l1).mIsServerSwitch) {
            localDebugUrl = ((RemoteDebugManager) aLambdaS26S1110000_11.l1).getRemoteDebugUrl();
        } else {
            localDebugUrl = ((RemoteDebugManager) aLambdaS26S1110000_11.l1).getLocalDebugUrl();
        }
        Boolean mIsInLocalNetwork = ((RemoteDebugManager) aLambdaS26S1110000_11.l1).getMIsInLocalNetwork();
        Intrinsics.checkNotNullExpressionValue(mIsInLocalNetwork, "mIsInLocalNetwork");
        DebugEventHelper.mpRemoteDebugResult(appContext, "inspect_ready_failed", j, jElapsedRealtime, 1000, str, debugStatus, webSocketStatus, localDebugUrl, mIsInLocalNetwork.booleanValue(), ((RemoteDebugManager) aLambdaS26S1110000_11.l1).mIsServerSwitch, ((RemoteDebugManager) aLambdaS26S1110000_11.l1).getMIsInFastCode(), Boolean.valueOf(aLambdaS26S1110000_11.z2), ((RemoteDebugManager) aLambdaS26S1110000_11.l1).mHotReloadResult);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS26S1110000_11 aLambdaS26S1110000_11) {
        Set<String> scenes;
        Set<String> mpIds;
        Set<String> launchFroms;
        boolean zAreEqual = Intrinsics.areEqual(aLambdaS26S1110000_11.s0, "openMiniapp");
        Set<BdpDynamicPreloadModel> preloadConfigs = BdpDynamicContainerSettingsHelper.INSTANCE.getPreloadConfigs();
        String str = aLambdaS26S1110000_11.s0;
        SchemaInfo schemaInfo = (SchemaInfo) aLambdaS26S1110000_11.l1;
        boolean z = aLambdaS26S1110000_11.z2;
        for (BdpDynamicPreloadModel bdpDynamicPreloadModel : preloadConfigs) {
            if (!TextUtils.isEmpty(bdpDynamicPreloadModel.getSchema()) && (TextUtils.isEmpty(bdpDynamicPreloadModel.getCondition()) || Intrinsics.areEqual(bdpDynamicPreloadModel.getCondition(), str))) {
                if (bdpDynamicPreloadModel.getLaunchFroms() == null || ((launchFroms = bdpDynamicPreloadModel.getLaunchFroms()) != null && launchFroms.contains(schemaInfo.getLaunchFrom()))) {
                    if (bdpDynamicPreloadModel.getMpIds() == null || ((mpIds = bdpDynamicPreloadModel.getMpIds()) != null && mpIds.contains(schemaInfo.getAppId()))) {
                        if (bdpDynamicPreloadModel.getScenes() == null || ((scenes = bdpDynamicPreloadModel.getScenes()) != null && scenes.contains(schemaInfo.getScene()))) {
                            if (z || !zAreEqual || (bdpDynamicPreloadModel.getLaunchFroms() == null && bdpDynamicPreloadModel.getScenes() == null)) {
                                IBdpService service = BdpManager.getInst().getService(BdpBulletService.class);
                                Intrinsics.checkNotNullExpressionValue(service, "getInst().getService(BdpBulletService::class.java)");
                                BdpBulletService.DefaultImpls.preloadAndPrefetch$default((BdpBulletService) service, str, 0, bdpDynamicPreloadModel.getSchema(), null, 10, null);
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1110000_11(AppbrandSinglePage appbrandSinglePage, boolean z, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = appbrandSinglePage;
        this.z2 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1110000_11(InnerInteractAppView innerInteractAppView, String str, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = innerInteractAppView;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1110000_11(RemoteDebugManager remoteDebugManager, String str, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = remoteDebugManager;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1110000_11(Context context, String str, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S1110000_11(String str, SchemaInfo schemaInfo, boolean z, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = schemaInfo;
        this.z2 = z;
    }
}

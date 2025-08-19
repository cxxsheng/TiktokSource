package com.ss.android.ugc.aweme.app.deprecated;

import X.AbstractC1270940j4L;
import X.C1281390jLC;
import X.C14BS;
import X.C1570310qrC;
import X.C2329561G0p;
import X.C502780Jgv;
import X.C620150ODy;
import X.C921650Zyy;
import X.C923160a1P;
import X.InterfaceC2270331Dmu;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.router.ECRouterManager;
import com.bytedance.android.ec.host.api.core.api.IECRouterService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.ug.Log;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity;
import com.ss.android.ugc.aweme.deeplink.annotations.Owner;
import com.ss.android.ugc.aweme.deeplink.annotations.TestUrl;
import com.ss.android.ugc.aweme.deeplink.annotations.Title;
import com.ss.android.ugc.aweme.feed.experiments.LivePluginInstallOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS500S0200000_27;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

@Deprecated(message = "use {@see BaseDeeplinkRouter} instead. https://bytedance.feishu.cn/docs/doccnBXq8kMsw9yXgqB61uVv2ph")
/* loaded from: classes21.dex */
public final class DouyinAdsCommands extends AdsCommands {
    public static final /* synthetic */ int LIZIZ = 0;

    @Owner("zhangmaoyu")
    @TestUrl("snssdk1128://av_call?camera_off=0&from_im_user_id=68519290842&from_sec_user_id=MS4wLjABAAAAIvMiT2shQeC-KT0k-AUjH19aGGGnP_jDVMgP9OUZ7qM&gd_label=click_push_video_chat&id=6209641051507921221&push_id=105921221&room_id=7021417716277366046&sec_target_uid=MS4wLjABAAAA5RoHkENRF9S5Uue9-quyak5M6YGQj2nQxfAqTU2ckJ5dPv1rmKecVx32b55_Epqa&status=1&to_im_user_id=3941113724157315&type=1&need_filter_uid=1")
    @Title("视频通话相关")
    /* loaded from: classes16.dex */
    public static final class AvCallCommand extends AbstractC1270940j4L {
        @Override // X.AbstractC1270940j4L
        public final String name() {
            return "AvCallCommand";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
        @Override // X.AbstractC1270940j4L
        public final boolean isAsyncHandleUri() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            return ((Boolean) callScope.getCallResult().value).booleanValue();
        }

        @Override // X.AbstractC1270940j4L
        public final boolean match(String host, String path) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            return Intrinsics.areEqual("av_call", host);
        }

        @Override // X.AbstractC1270940j4L
        public final void handleUri(Activity activity, Uri uri, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            XrtcProxyServiceImpl.LJJIJ().LJJIFFI(new ALambdaS547S0200000_22(activity, uri, 166), AFLambdaS320S0000000_22.get$arr$(702));
            setTarget("av_call_page");
        }
    }

    /* loaded from: classes16.dex */
    public static final class MultiAvCallCommand extends AbstractC1270940j4L {
        @Override // X.AbstractC1270940j4L
        public final String name() {
            return "MultiAvCallCommand";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
        @Override // X.AbstractC1270940j4L
        public final boolean isAsyncHandleUri() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            return ((Boolean) callScope.getCallResult().value).booleanValue();
        }

        @Override // X.AbstractC1270940j4L
        public final boolean match(String host, String path) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            return Intrinsics.areEqual("av_call_group", host);
        }

        @Override // X.AbstractC1270940j4L
        public final void handleUri(Activity activity, Uri uri, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            XrtcProxyServiceImpl.LJJIJ().LJJIFFI(new ALambdaS547S0200000_22(activity, uri, 167), AFLambdaS320S0000000_22.get$arr$(703));
            setTarget("av_call_group_page");
        }
    }

    @Owner("gordon.luo")
    @TestUrl("snssdk1128://goods/seeding/?promotion_id=3450361093703215907&product_id=3450361093703215907&target_uid=822029371585655&sec_target_uid=&enter_method=flagshop_im&is_receptor=1&source_page=flagshop_im")
    @Title("打开电商详情页")
    public static final class ShoppingCommand extends AbstractC1270940j4L {
        @Override // X.AbstractC1270940j4L
        public final String name() {
            return "ShoppingCommand";
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
        @Override // X.AbstractC1270940j4L
        public final boolean isAsyncHandleUri() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            return ((Boolean) callScope.getCallResult().value).booleanValue();
        }

        @Override // X.AbstractC1270940j4L
        public final boolean match(Uri uri, String scheme, String host, String path) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            ECSdk.INSTANCE.getClass();
            return ECRouterManager.INSTANCE.match(uri, true);
        }

        @Override // X.AbstractC1270940j4L
        public final Intent buildIntent(Activity activity, Uri uri, String host, String path, String fromTokenType, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(fromTokenType, "fromTokenType");
            Activity previousActivity = ActivityStack.getPreviousActivity(activity);
            ShareService shareServiceLIZIZ = ShareServiceImpl.LIZIZ();
            if (shareServiceLIZIZ.isShareCommandActivity(previousActivity)) {
                activity = previousActivity;
            }
            C502780Jgv.LIZ.onLogAdEvent("DouyinAdsCommands", "buildIntent");
            if (!(activity instanceof DeepLinkHandlerActivity) && !shareServiceLIZIZ.isShareCommandActivity(activity)) {
                ECSdk.INSTANCE.getService(IECRouterService.class, new ALambdaS500S0200000_27(activity, uri, 9));
            } else {
                ECSdk.INSTANCE.getService(IECRouterService.class, new ALambdaS500S0200000_27(uri, activity, 8));
            }
            C1570310qrC.LIZIZ.LJIIJJI(uri, false);
            return null;
        }
    }

    @Owner("lixiaowei.vv")
    @TestUrl("snssdk1128://live?room_id=697474265854773123&user_id=253h0ac6kejb&from=webview&refer=web&_t=1599364215862")
    @Title("打开直播间")
    /* loaded from: classes16.dex */
    public static final class LiveCommand extends AbstractC1270940j4L {
        public String fromTokenType = "";
        public boolean isHandle;

        @Override // X.AbstractC1270940j4L
        public String enterTo(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            return "live";
        }

        @Override // X.AbstractC1270940j4L
        public String name() {
            return "LiveCommand";
        }

        private final boolean shouldOpenReplaySchema(Uri uri) {
            try {
                String queryParameter = uri.getQueryParameter("replay_id");
                if (queryParameter != null) {
                    if (Long.parseLong(queryParameter) > 0) {
                        return true;
                    }
                    return false;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.dep2.dou4", "shooprep4sc", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }

        @Override // X.AbstractC1270940j4L
        public boolean match(String host, String path) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            return Intrinsics.areEqual(host, "live");
        }

        private final void watchLiveWithPluginCheck(final C923160a1P c923160a1P, final C1281390jLC c1281390jLC) {
            OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.live.plugin"}, c1281390jLC);
            final LiveLogParam liveLogParam = new LiveLogParam();
            liveLogParam.LIZ = "live_schema";
            liveLogParam.LIZIZ = "live_schema";
            LiveOuterService.LLLLLLIL().LLIIIJ();
            C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_show", liveLogParam);
            LiveOuterService.LLLLLLIL().LLIILZL();
            C2329561G0p.LIZ.LJ(new InterfaceC2270331Dmu() { // from class: X.0a1m
                @Override // X.InterfaceC2270331Dmu
                public final void onSuccess() {
                    LiveOuterService.LLLLLLIL().LLIIIJ();
                    C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_success", liveLogParam);
                    this.enterLive(c923160a1P, c1281390jLC);
                }

                @Override // X.InterfaceC2270331Dmu
                public final void onFail(int i) {
                    liveLogParam.LIZ(Integer.valueOf(i), "error_code");
                    LiveOuterService.LLLLLLIL().LLIIIJ();
                    C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_fail", liveLogParam);
                    LiveOuterService.LLLLLLIL().LLIILZL();
                    C2329561G0p.LIZ.LIZLLL(c1281390jLC);
                }
            }, c1281390jLC);
        }

        public final void enterLive(C923160a1P c923160a1P, C1281390jLC c1281390jLC) {
            OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.live.plugin"}, c1281390jLC);
            LiveOuterService.LLLLLLIL().LJJLIL();
            C620150ODy.LIZ.LIZJ(c923160a1P);
            LiveOuterService.LLLLLLIL().LLIILZL();
            C2329561G0p.LIZ.LIZLLL(c1281390jLC);
        }

        private final boolean enterSimpleLive(Context context, Uri uri, boolean z) {
            Object objCreateFailure;
            Long longOrNull;
            try {
                objCreateFailure = uri.getQueryParameter("room_id");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.dep2.dou4", "ensimliv", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                LiveOuterService.LLLLLLIL().LJJJLZIJ(context, Long.valueOf(longOrNull.longValue()), uri.toString(), null);
                return true;
            }
            return false;
        }

        @Override // X.AbstractC1270940j4L
        public void handleUri(Activity activity, Uri uri, boolean z) throws NumberFormatException {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            if (this.isHandle) {
                return;
            }
            if (shouldOpenReplaySchema(uri)) {
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService != null) {
                    liveService.handleSchema(activity, uri);
                    return;
                }
                return;
            }
            Log.d("DouyinAdsCommands", uri.toString());
            if (NetworkUtils.isNetworkAvailable(activity)) {
                MainServiceImpl.createIMainServicebyMonsterPlugin(false).AwemeAppData_setStartWithoutSplash(true);
                C14BS.LIZIZ.LJIIJJI().LIZIZ();
                boolean zIsLiveAvailable = LiveOuterService.LLLLLLIL().isLiveAvailable();
                if (LivePluginInstallOpt.LIZ() && !zIsLiveAvailable && enterSimpleLive(AppContextManager.INSTANCE.getApplicationContext(), uri, z)) {
                    return;
                }
                if (!zIsLiveAvailable && AppMonitor.INSTANCE.isAppHot()) {
                    handleWithPluginCheck(activity, uri, z, new C1281390jLC("live_schema", "live_schema", "handleUri"));
                    return;
                }
                LiveOuterService.LLLLLLIL().LLIILZL();
                if (C2329561G0p.LIZ.LIZ(activity)) {
                    realHandle(activity, uri, z, new C1281390jLC("live_schema", "live_schema", "handleUri"));
                    return;
                } else {
                    if (!AppMonitor.INSTANCE.isAppHot()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(activity));
                        return;
                    }
                    return;
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(activity));
        }

        private final void handleWithPluginCheck(final Activity activity, final Uri uri, final boolean z, final C1281390jLC c1281390jLC) {
            OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.live.plugin"}, c1281390jLC);
            final LiveLogParam liveLogParam = new LiveLogParam();
            liveLogParam.LIZ = "live_schema";
            liveLogParam.LIZIZ = "live_schema";
            LiveOuterService.LLLLLLIL().LLIIIJ();
            C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_show", liveLogParam);
            LiveOuterService.LLLLLLIL().LLIILZL();
            C2329561G0p.LIZ.LJ(new InterfaceC2270331Dmu() { // from class: X.0a1l
                @Override // X.InterfaceC2270331Dmu
                public final void onSuccess() throws NumberFormatException {
                    LiveOuterService.LLLLLLIL().LLIIIJ();
                    C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_success", liveLogParam);
                    this.realHandle(activity, uri, z, c1281390jLC);
                }

                @Override // X.InterfaceC2270331Dmu
                public final void onFail(int i) {
                    liveLogParam.LIZ(Integer.valueOf(i), "error_code");
                    LiveOuterService.LLLLLLIL().LLIIIJ();
                    C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_fail", liveLogParam);
                    LiveOuterService.LLLLLLIL().LLIILZL();
                    C2329561G0p.LIZ.LIZLLL(c1281390jLC);
                }
            }, c1281390jLC);
        }

        public final void realHandle(Activity activity, Uri uri, boolean z, C1281390jLC c1281390jLC) throws NumberFormatException {
            OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.live.plugin"}, c1281390jLC);
            LiveOuterService.LLLLLLIL().LJJLIL();
            C620150ODy.LIZ.LIZLLL(activity, uri, Boolean.valueOf(z), this.fromTokenType);
            LiveOuterService.LLLLLLIL().LLIILZL();
            C2329561G0p.LIZ.LIZLLL(c1281390jLC);
        }

        /* JADX WARN: Removed duplicated region for block: B:199:0x04b6  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x01a1  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x01a3  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x01da  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x01e6  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0227  */
        @Override // X.AbstractC1270940j4L
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public android.content.Intent buildIntent(android.app.Activity r61, android.net.Uri r62, java.lang.String r63, java.lang.String r64, java.lang.String r65, boolean r66) throws java.lang.NumberFormatException {
            /*
                Method dump skipped, instructions count: 1216
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.app.deprecated.DouyinAdsCommands.LiveCommand.buildIntent(android.app.Activity, android.net.Uri, java.lang.String, java.lang.String, java.lang.String, boolean):android.content.Intent");
        }
    }

    /* loaded from: classes19.dex */
    public static final class ReplaceMusicCommand extends AbstractC1270940j4L {
        @Override // X.AbstractC1270940j4L
        public final String name() {
            return "ReplaceMusicCommand";
        }

        @Override // X.AbstractC1270940j4L
        public final boolean match(String host, String path) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            if (Intrinsics.areEqual("studio", host) && Intrinsics.areEqual("/replace/music", path)) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        @Override // X.AbstractC1270940j4L
        public final void handleUri(Activity activity, Uri uri, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Activity previousActivity = ActivityStack.getPreviousActivity();
            if (previousActivity == null) {
                DmtToast.makeNeutralToast(activity, MainServiceImpl.createIMainServicebyMonsterPlugin(false).R_string_replace_music_request_fail());
                return;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String queryParameter = uri.getQueryParameter("sslocal_id");
            ?? queryParameter2 = queryParameter;
            if (queryParameter == null) {
                queryParameter2 = uri.getQueryParameter("aweme_id");
            }
            objectRef.element = queryParameter2;
            if (ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(queryParameter2)) {
                DoubleBallLoadingDialog doubleBallLoadingDialogLJIJI = MusicServiceV2Impl.LIZJ().LJIJI(previousActivity);
                Observable.create(new ObservableOnSubscribe() { // from class: X.024M
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<Aweme> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        try {
                            Aweme awemeLIZLLL = DetailFeedManager.LIZLLL(objectRef.element, "");
                            if (awemeLIZLLL != null) {
                                it.onNext(awemeLIZLLL);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.dep2.DouyinAdsCommands$ReplaceMusicCommand$handleUri$disposeable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                            it.onError(e);
                        }
                    }
                }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(doubleBallLoadingDialogLJIJI, previousActivity, 12), 26), new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(doubleBallLoadingDialogLJIJI, activity, 13), 26));
            }
            setTarget("replace_music_page");
        }
    }

    public static final class SecurityCallCommand extends AbstractC1270940j4L {
        @Override // X.AbstractC1270940j4L
        public final String name() {
            return "SecurityCallCommand";
        }

        @Override // X.AbstractC1270940j4L
        public final boolean match(String host, String path) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(path, "path");
            return Intrinsics.areEqual("security_call", host);
        }

        @Override // X.AbstractC1270940j4L
        public final void handleUri(Activity activity, Uri uri, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uri, "uri");
            XrtcProxyServiceImpl.LJJIJ().LJJIFFI(new ALambdaS552S0200000_27(activity, uri, 28), AFLambdaS325S0000000_27.get$arr$(415));
            setTarget("security_call_page");
        }
    }
}

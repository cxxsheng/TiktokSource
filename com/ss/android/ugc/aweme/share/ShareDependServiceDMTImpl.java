package com.ss.android.ugc.aweme.share;

import X.AbstractC2248521Csp;
import X.AnonymousClass1980;
import X.C1085690eFY;
import X.C1086180eGL;
import X.C120O;
import X.C1280360jJX;
import X.C1345970l1M;
import X.C1554280qRL;
import X.C1918400zud;
import X.C19512111Fk;
import X.C1975207hj;
import X.C19810812Wh;
import X.C19810912Wi;
import X.C20667515nK;
import X.C20705915tW;
import X.C20715015uz;
import X.C20732215xl;
import X.C2222091BrI;
import X.C2376871HuM;
import X.C2401341Isj;
import X.C411390Fxu;
import X.C462750HyY;
import X.C854890XYu;
import X.InterfaceC20731915xi;
import X.InterfaceC20732315xm;
import X.InterfaceC2209291BSa;
import X.InterfaceC537170KvI;
import X.InterfaceC879650YWa;
import X.InterfaceC916550Zqk;
import X.RunnableC20732115xk;
import Y.ACallableS66S0300000_37;
import Y.AContinuationS682S0100000_37;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.ZlinkApi;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.bindmobile.legacy.LegacyBindServiceImpl;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.DouPlusServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.CommerceMediaServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.fe.method.ShareMethod;
import com.ss.android.ugc.aweme.fe.method.share.JsbQrCodeChannel;
import com.ss.android.ugc.aweme.fe.method.share.JsbSaveChannel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdStatus;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.model.ShareInfoResp;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.net.HttpType;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.CommercePermissionStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.CommonShareDialog;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.setting.AbTestManager;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.shortvideo.model.DuetRecordShortcutConfig;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeProgressDialog;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.android.ugc.aweme.tools.external.duet.DuetWithMovieComposerHelper;
import com.ss.android.ugc.aweme.update.UpdateHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public abstract class ShareDependServiceDMTImpl implements ShareDependService {
    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public SheetAction LJJJJJL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final void LJJII() {
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final IIMService LJIILLIIL() {
        return IMProxy.get();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final C20667515nK LJJI() {
        return new C20667515nK(null, null);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final C2401341Isj LJJJJLL() {
        return AbstractC2248521Csp.getInstance().getImSetting().LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final C120O LJJJJZI() {
        UpdateHelper.LJIIIIZZ();
        C120O c120oLJIILIIL = UpdateHelper.LJJJ.LJIILIIL();
        Intrinsics.checkNotNullExpressionValue(c120oLJIILIIL, "newUpdateChecker(...)");
        return c120oLJIILIIL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final boolean LJJIII() {
        IMFPageAbility iMFPageAbility;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == 0) {
            return false;
        }
        if ((currentActivity instanceof IMainActivity) && MainActivityTabServiceImpl.LJI().LIZLLL(currentActivity)) {
            IMainActivity iMainActivity = (IMainActivity) currentActivity;
            if (iMainActivity.getCurFragment() != null && (iMainActivity.getCurFragment() instanceof InterfaceC2209291BSa) && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && iMFPageAbility.mM() && !AccountProxyService.userService().isLogin()) {
                return false;
            }
            return true;
        }
        return currentActivity instanceof DetailActivity;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final boolean LIZLLL(Aweme aweme) {
        return CommonAdDataBaseUtils.LJJIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final void LJJIFFI(final ClipData clipData) {
        C462750HyY.LIZ(new Runnable() { // from class: X.0igK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Unit unit;
                ClipData clipData2 = clipData;
                try {
                    InterfaceC1256060igL clipboardHandler = ZlinkApi.INSTANCE.getClipboardHandler();
                    if (clipboardHandler != null) {
                        clipboardHandler.LJI(clipData2);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha.ShareDependServiceDMTImpl$dealWithDeepLink$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final C20705915tW LJJIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return new C20705915tW(aweme);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final WebSharePackage LJJJIL(SharePackage.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        return new WebSharePackage(builder);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final C1918400zud LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return new C1918400zud(user);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final boolean shouldFilterMusic(Music music) {
        CommerceMediaServiceImpl.LIZJ().LIZIZ();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final void LIZJ(DuetRecordShortcutConfig config) {
        C1345970l1M c1345970l1MLJJII;
        Intrinsics.checkNotNullParameter(config, "config");
        IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
        if (iToolsExternalBusinessServiceLJJJJZI != null && (c1345970l1MLJJII = iToolsExternalBusinessServiceLJJJJZI.LJJII()) != null) {
            c1345970l1MLJJII.LIZJ(config);
        }
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final boolean LJFF(Object checker) {
        Intrinsics.checkNotNullParameter(checker, "checker");
        if ((checker instanceof C120O) && ((C120O) checker).LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final Intent LJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Intent(context, DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final boolean LJJIIZI(Aweme aweme) {
        Video videoLIZ = InterfaceC879650YWa.LIZIZ.LIZ(aweme);
        if (videoLIZ != null && videoLIZ.getDownloadAddr() != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final boolean LJJIJIIJI(Object checker) {
        Intrinsics.checkNotNullParameter(checker, "checker");
        if ((checker instanceof C120O) && ((C120O) checker).isUpdating()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final boolean LJJIJL(Object checker) {
        Intrinsics.checkNotNullParameter(checker, "checker");
        if ((checker instanceof C120O) && ((C120O) checker).LIZIZ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.share.ShareDependServiceDMTImpl$checkUpdate$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        })) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final int LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        User author = aweme.getAuthor();
        if (author != null && AccountProxyService.userService().isMe(author.getUid())) {
            CommercePermissionStruct commercePermission = AccountProxyService.userService().getCurUser().getCommercePermission();
            if (commercePermission != null && commercePermission.topItem == 1) {
                return 1;
            }
            return 2;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public Aweme LJJLI(Aweme aweme) {
        Aweme forwardItem;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.isForwardAweme() && aweme.isReversionForwardAweme() && aweme.getForwardItem() != null) {
            Aweme forwardItem2 = aweme.getForwardItem();
            Intrinsics.checkNotNull(forwardItem2);
            if (forwardItem2.isDelete() || (forwardItem = aweme.getForwardItem()) == null) {
                return aweme;
            }
            forwardItem.setInnerForwardAweme(true);
            forwardItem.setRepostUserId(aweme.getAuthorUid());
            forwardItem.setRepostGroupId(aweme.getAid());
            return forwardItem;
        }
        return aweme;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final boolean LJJIJLIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAuthor() != null && AccountProxyService.userService().getCurUserId().equals(aweme.getAuthorUid()) && LegacyBindServiceImpl.LJIIJ().needBindMobile()) {
            if ((AbTestManager.getInstance().getBindPhoneForAweme() == 30 || AbTestManager.getInstance().getBindPhoneForAweme() == 40) && PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final Video LIZIZ(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        return aweme.getVideo();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final void LJIJ(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1975207hj.LIZ(aweme)) {
            AnonymousClass1980.LJJJZ(context, aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final JsbSaveChannel LJJIIJZLJL(SharePackage sharePackage, IntentChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new JsbSaveChannel(sharePackage, channel);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0eGL] */
    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final C1086180eGL LJJJJJ(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new SheetAction(aweme, eventType) { // from class: X.0eGL
            public static final String c = ChannelKey.liveWallPaper.getValue();
            public final Aweme a;
            public final String b;

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean badge() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean dismissForDisableAction() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                return R.string.__res_0x7f118119;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return R.drawable.__res_0x7f083368;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return c;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int iconId() {
                if (C1083510eC2.LIZ) {
                    return R.drawable.__res_0x7f0859ec;
                }
                return R.drawable.__res_0x7f083367;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean enable() {
                if (this.a.getDownloadStatus() != 0) {
                    return false;
                }
                Aweme aweme2 = this.a;
                if ((aweme2 != null && aweme2.getDistributeType() == 2) || this.a.getDownloadStatus() == 1 || !this.a.getAwemeControl().canShare()) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void setLabel(TextView textView) {
                C0M60.LIZ(this, textView);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onFirstVisibleToUser(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onIconViewAttachedToWindow(ImageView iconView) {
                Intrinsics.checkNotNullParameter(iconView, "iconView");
            }

            {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                this.a = aweme;
                this.b = eventType;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                if (!C1085920eFv.LIZ(this, context, this.a, this.b) || !C1087470eIQ.LIZ(context, this.a) || !this.a.getAwemeControl().canShare()) {
                    return;
                }
                if (this.a.getAuthor() != null) {
                    IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                    User author = this.a.getAuthor();
                    Intrinsics.checkNotNull(author);
                    if (!iAccountUserServiceUserService.isMe(author.getUid())) {
                        User author2 = this.a.getAuthor();
                        Intrinsics.checkNotNull(author2);
                        if (author2.isPreventDownload()) {
                            DmtToast.makeNegativeToast(context, R.string.__res_0x7f1124b5).show();
                            return;
                        }
                    }
                }
                Aweme aweme2 = this.a;
                if (aweme2 != null && aweme2.getDistributeType() == 2) {
                    DmtToast.makeNegativeToast(context, R.string.__res_0x7f11360c).show();
                    return;
                }
                Aweme aweme3 = this.a;
                String str = this.b;
                String string = sharePackage.getExtras().getString("enter_method", "");
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("request_id", aweme3.getRequestId());
                eventJsonBuilderNewBuilder.addValuePair("enter_from", str);
                MobClick mobClickObtain = MobClick.obtain();
                mobClickObtain.setEventName("share_video_tab");
                mobClickObtain.setLabelName("wall_paper");
                mobClickObtain.setValue(aweme3.getAid());
                mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
                MobClickHelper.onEvent(mobClickObtain);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("group_id", aweme3.getAid());
                eventMapBuilderNewBuilder.appendParam("request_id", aweme3.getRequestId());
                eventMapBuilderNewBuilder.appendParam("author_id", aweme3.getAuthorUid());
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                eventMapBuilderNewBuilder.appendParam("enter_method", string);
                if (C16EO.LJJJJIZL(str)) {
                    eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme3)));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("wall_paper_click", C16EO.LJJJJLL(eventMapBuilderNewBuilder.builder()), "com.ss.android.ugc.aweme.livewallpaper.util.LiveWallPaperUtils", "com.ss.android.ugc.aweme.livewallpaper.util.LiveWallPaperUtils", "setLiveWallpaperIconClickEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                } else {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("wall_paper_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.livewallpaper.util.LiveWallPaperUtils", "com.ss.android.ugc.aweme.livewallpaper.util.LiveWallPaperUtils", "setLiveWallpaperIconClickEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                }
                ShareDependServiceImpl.LJJLIIIJ().LJIIJ(C1280360jJX.LIZIZ(context), this.a);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0eFY] */
    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final C1085690eFY LJJJLIIL(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new SheetAction(aweme, eventType) { // from class: X.0eFY
            public final Aweme a;
            public final String b;

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean badge() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean dismissForDisableAction() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int labelId() {
                return R.string.__res_0x7f11734e;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String labelText() {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int thinIconId() {
                return R.drawable.__res_0x7f0830d2;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final String key() {
                return ChannelKey.react.getValue();
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final boolean enable() {
                return ShareDependServiceImpl.LJJLIIIJ().shouldFilterMusic(this.a.getMusic());
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final int iconId() {
                if (C1083510eC2.LIZ) {
                    return R.drawable.__res_0x7f0859e5;
                }
                return R.drawable.__res_0x7f0830d1;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void setLabel(TextView textView) {
                C0M60.LIZ(this, textView);
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onFirstVisibleToUser(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void onIconViewAttachedToWindow(ImageView iconView) {
                Intrinsics.checkNotNullParameter(iconView, "iconView");
            }

            {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                this.a = aweme;
                this.b = eventType;
            }

            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                ShareDependServiceImpl.LJJLIIIJ().LJIIL(C1280360jJX.LIZIZ(context), this.a, this.b);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final String LJIJJLI(Context context, PoiStruct poiStruct) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(poiStruct, "poiStruct");
        return PoiServiceImpl.LLJJJJLIIL().LLILZ(context, poiStruct);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final void LJJJ(Aweme aweme, EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(builder, "builder");
        IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
        if (iPoiMobServiceLJJIJIL == null) {
            return;
        }
        iPoiMobServiceLJJIJIL.LJIJJ(builder, aweme);
        iPoiMobServiceLJJIJIL.onEventV3IncludingPoiParams(aweme, "download", builder);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final JsbQrCodeChannel LJJJJZ(IntentChannel channel, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new JsbQrCodeChannel(channel, (WebSharePackage) sharePackage, null, null, 16);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final void LJIIJ(Context context, final Aweme aweme) {
        UrlModel cover;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        final C2222091BrI c2222091BrI = new C2222091BrI(C1280360jJX.LIZIZ(context));
        if (C20715015uz.LJIIL(c2222091BrI.LIZIZ, aweme.getAid())) {
            ALog.i("LiveWallPaperHelper", "can not startLiveWallpaperAction, shouldShowInstallPluginDialog");
            return;
        }
        if (C20715015uz.LJIILIIL(c2222091BrI.LIZIZ)) {
            ALog.i("LiveWallPaperHelper", "can not startLiveWallpaperAction, shouldShowPermissionGuideDialog");
            return;
        }
        Activity activity = c2222091BrI.LIZIZ;
        if (activity != null && !activity.isFinishing() && !NetworkUtils.isNetworkAvailable(c2222091BrI.LIZIZ)) {
            Activity activity2 = c2222091BrI.LIZIZ;
            DmtToast.makeNegativeToast(activity2, activity2.getString(R.string.__res_0x7f11794d)).show();
            ALog.i("LiveWallPaperHelper", "can not startLiveWallpaperAction, network is not available");
            return;
        }
        Video video = aweme.getVideo();
        if (video == null || (cover = video.getCover()) == null) {
            return;
        }
        Activity activity3 = c2222091BrI.LIZIZ;
        if (activity3 != null && !activity3.isFinishing()) {
            string = c2222091BrI.LIZIZ.getString(R.string.__res_0x7f1153db);
        } else {
            string = "";
        }
        if (c2222091BrI.LIZJ == null) {
            AwemeProgressDialog awemeProgressDialogShow = AwemeProgressDialog.show(c2222091BrI.LIZIZ, string);
            c2222091BrI.LIZJ = awemeProgressDialogShow;
            awemeProgressDialogShow.setIndeterminate(false);
        }
        c2222091BrI.LIZJ.setProgress(0);
        FrescoHelper.LJIJ(cover, new InterfaceC916550Zqk() { // from class: X.0zSg
            @Override // X.InterfaceC916550Zqk
            public final void onFailure(Exception exc) {
                Activity activity4 = c2222091BrI.LIZIZ;
                if (activity4 != null && !activity4.isFinishing()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request image fail");
                    sb.append(exc.getMessage());
                    ALog.i("LiveWallPaperHelper", StringBuilderCache.release(sb));
                    DmtToast.makeNegativeToast(c2222091BrI.LIZIZ, R.string.__res_0x7f112620).show();
                    c2222091BrI.LIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("request image fail ");
                    sb2.append(exc.getMessage());
                    C20715015uz.LJIIIIZZ(1, StringBuilderCache.release(sb2));
                }
            }

            @Override // X.InterfaceC916550Zqk
            public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                ALog.i("LiveWallPaperHelper", "requestImage success, try to copyVideoThumbnail");
                C2222091BrI c2222091BrI2 = c2222091BrI;
                Aweme aweme2 = aweme;
                if (aweme2 != null) {
                    c2222091BrI2.getClass();
                    if (aweme2.getVideo() != null) {
                        UrlModel cover2 = aweme2.getVideo().getCover();
                        if (cover2 == null) {
                            Worker.postMain(new RunnableC1901080zSh(c2222091BrI2));
                            C20715015uz.LJIIIIZZ(1, "cover is empty");
                            ALog.i("LiveWallPaperHelper", "copyVideoThumbnail fail, cover is empty");
                            return;
                        }
                        Task.callInBackground(new ACallableS66S0300000_37(c2222091BrI2, aweme2, cover2, 1)).continueWith(new AContinuationS682S0100000_37(c2222091BrI2, 3));
                        return;
                    }
                }
                c2222091BrI2.getClass();
                Worker.postMain(new RunnableC1901080zSh(c2222091BrI2));
                C20715015uz.LJIIIIZZ(1, "aweme is empty");
                ALog.i("LiveWallPaperHelper", "copyVideoThumbnail fail, aweme is empty");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final Bitmap LJJIJIL(int i, int i2, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Bitmap bitmapLIZ = C854890XYu.LIZ(i, i2, bitmap);
        Intrinsics.checkNotNullExpressionValue(bitmapLIZ, "covertImg2Rect(...)");
        return bitmapLIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final CommonShareDialog LJIIIIZZ(Activity activity, SharePanelConfig config, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        if (i == -1) {
            return new CommonShareDialog(activity, config, R.style.__res_0x7f120718);
        }
        return new CommonShareDialog(activity, config, i);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final ShareMethod.JsbShareImChannel LJIILIIL(ImChannel channel, WebSharePackage sharePackage, String str) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new ShareMethod.JsbShareImChannel(new ImChannel(6, sharePackage, null, 0), sharePackage, str, null);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final void LJJIZ(Context context, Object obj, String effectId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        if (obj instanceof C120O) {
            ((C120O) obj).LIZLLL(context, effectId);
        }
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final void LJIIL(Activity activity, Aweme aweme, String from) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("goReaction from:");
        sb.append(from);
        sb.append(", aweme:");
        sb.append(aweme.getAid());
        sb.append(", activit:");
        sb.append(activity);
        Ensure.ensureNotReachHere(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final boolean LJJJJL(WeakReference<Context> contextWeakReference, JSONObject params, final InterfaceC20731915xi interfaceC20731915xi) {
        Intrinsics.checkNotNullParameter(contextWeakReference, "contextWeakReference");
        Intrinsics.checkNotNullParameter(params, "params");
        return new com.ss.android.ugc.aweme.bullet.bridge.framework.ShareMethod(new ContextProviderFactory()).LIZIZ(contextWeakReference, params, null, new JSONObject(), new InterfaceC537170KvI() { // from class: X.15xh
            @Override // X.InterfaceC537170KvI
            public final void onRawSuccess(JSONObject jSONObject) {
                InterfaceC20731915xi interfaceC20731915xi2 = interfaceC20731915xi;
                if (interfaceC20731915xi2 != null) {
                    interfaceC20731915xi2.onSuccess(jSONObject);
                }
            }

            @Override // X.InterfaceC537170KvI
            public final void onSuccess(Object obj) throws JSONException {
                InterfaceC20731915xi interfaceC20731915xi2 = interfaceC20731915xi;
                if (interfaceC20731915xi2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("data", obj);
                    interfaceC20731915xi2.onSuccess(jSONObject);
                }
            }

            @Override // X.InterfaceC537170KvI
            public final void onFailed(int i, String str) {
                InterfaceC20731915xi interfaceC20731915xi2 = interfaceC20731915xi;
                if (interfaceC20731915xi2 != null) {
                    interfaceC20731915xi2.onFailed(i, str, null);
                }
            }

            @Override // X.InterfaceC537170KvI
            public final void onFailed(int i, String str, Object obj) {
                InterfaceC20731915xi interfaceC20731915xi2 = interfaceC20731915xi;
                if (interfaceC20731915xi2 != null) {
                    interfaceC20731915xi2.onFailed(i, str, obj);
                }
            }

            @Override // X.InterfaceC537170KvI
            public final void onSuccess(Object obj, int i, String str) throws JSONException {
                InterfaceC20731915xi interfaceC20731915xi2 = interfaceC20731915xi;
                if (interfaceC20731915xi2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("data", obj);
                    jSONObject.put("code", i);
                    jSONObject.put("msg", str);
                    interfaceC20731915xi2.onSuccess(jSONObject);
                }
            }
        }, null, null);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final boolean openAdWebUrl(Context context, String str, String title) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        return AdContainerServiceProvider.LIZ().LJIIL(new C1554280qRL(context, str, title, false, null, false, null, null, 4088));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final void LJJJJI(InterfaceC20732315xm<Object> ayncHttpTaskListener, String awemeId, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(ayncHttpTaskListener, "ayncHttpTaskListener");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        String str2 = C411390Fxu.LIZ;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C2376871HuM("aweme_id", awemeId));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        arrayList.add(new C2376871HuM("need_top", str));
        C20732215xl c20732215xl = new C20732215xl(HttpType.POST, String.class, C411390Fxu.LIZ, null, arrayList);
        c20732215xl.LIZ = ayncHttpTaskListener;
        c20732215xl.LJI = false;
        Worker.postWorker(new RunnableC20732115xk(c20732215xl, AppContextManager.INSTANCE.getApplicationContext()));
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final String LJJIL(String enterMethod, int i, int i2, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        return C19512111Fk.LIZIZ.getAwemeApi().LIZIZ(enterMethod, i, i2, aweme);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final ImChannel LJJJI(SharePackage awemePackage, String enterFrom, int i, Callback callback) {
        Intrinsics.checkNotNullParameter(awemePackage, "awemePackage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ImChannel imChannel = new ImChannel(i, awemePackage, enterFrom);
        imChannel.LIZ(callback);
        return imChannel;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final void LJJIJIIJIL(Context context, Aweme aweme, String key, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (C1975207hj.LIZ(aweme)) {
            if (TextUtils.equals(enterFrom, "general_search")) {
                C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
                c19810812WhLIZ.LJ(aweme);
                c19810812WhLIZ.LIZ = "result_ad";
                c19810812WhLIZ.LIZIZ = "share";
                c19810812WhLIZ.LJIIJ(context);
                return;
            }
            if (CommonAdDataBaseUtils.LJJIL(aweme) && (!CommonAdDataBaseUtils.LJJIL(aweme) || TextUtils.equals(key, ImChannel.k))) {
                return;
            }
            AnonymousClass1980.LJJJZ(context, aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final void LJJJJIZL(Activity activity, IMiniAppService service, ShareInfoResp.Data shareData, String code, String channel, Map<String, String> sceneMap) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sceneMap, "sceneMap");
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.openMicroAppDialogFromQrCodeShare(activity, shareData, code, channel, sceneMap);
        }
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final void LJJJLL(DuetRecordShortcutConfig config, Object cameraComposer, Object editComposerCompat, Object publishComposer, Object bizData, Object obj, Object callback) {
        DuetWithMovieComposerHelper duetWithMovieComposerHelperLJJIJL;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(cameraComposer, "cameraComposer");
        Intrinsics.checkNotNullParameter(editComposerCompat, "editComposerCompat");
        Intrinsics.checkNotNullParameter(publishComposer, "publishComposer");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
        if (iToolsExternalBusinessServiceLJJJJZI != null && (duetWithMovieComposerHelperLJJIJL = iToolsExternalBusinessServiceLJJJJZI.LJJIJL()) != null) {
            duetWithMovieComposerHelperLJJIJL.LJ(config, cameraComposer, editComposerCompat, publishComposer, bizData, obj, callback);
        }
    }

    @Override // com.ss.android.ugc.aweme.share.ShareDependService
    public final void LJJIIJ(Aweme aweme, AwemeAdStatus awemeAdStatus, Exception exc, String enterFrom, String enterMethod, String medium, String orderType, long j, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(medium, "medium");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        DouPlusServiceImpl.LIZ(aweme, awemeAdStatus, exc, enterFrom, enterMethod, medium, orderType, j, z);
    }
}

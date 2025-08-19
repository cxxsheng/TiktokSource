package com.ss.android.ugc.aweme.miniapp.bdp.service.anchor;

import android.text.TextUtils;
import android.view.animation.AlphaAnimation;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.bdpservice.anchor.IBdpAnchorView;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.Window;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.service.protocol.share.ShareService;
import com.bytedance.bdp.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.container.ActivityExitHelper;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.titlebar.AppConfigHelper;
import com.tt.option.share.ShareInfoModel;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsAnchorView implements IBdpAnchorView {
    public final ConstraintLayout LIZ;
    public final BdpAppContext LIZIZ;

    static {
        new Companion(0);
    }

    public void LIZ() {
    }

    public abstract String LIZIZ();

    public abstract String LIZLLL();

    public void LJII() {
    }

    public abstract void LJIIIIZZ(ShareInfoModel shareInfoModel);

    public abstract void LJIILIIL();

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.anchor.IBdpAnchorView
    public boolean beforeCloseCheck(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        return false;
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public boolean LJIIJJI() {
        return LJI();
    }

    public final void LJ() {
        ((ShareService) this.LIZIZ.getService(ShareService.class)).getShareInfo(LIZIZ(), LIZLLL(), new ShareService.OnGetShareInfoListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView$getShareInfo$1
            @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService.OnGetShareInfoListener
            public final void onSuccess(JSONObject result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.LJIIIIZZ(ShareInfoModel.parse(this.LIZ.LIZIZ, result));
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.share.ShareService.OnGetShareInfoListener
            public final void LIZ(String errMsg, ShareAppMsgError shareAppMsgError) {
                String errType;
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                AbsAnchorView absAnchorView = this.LIZ;
                String strLIZIZ = absAnchorView.LIZIZ();
                String strLIZLLL = this.LIZ.LIZLLL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get anchor share info fail, errMsg: ");
                sb.append(errMsg);
                String strRelease = StringBuilderCache.release(sb);
                if (shareAppMsgError != null) {
                    errType = shareAppMsgError.getErrType();
                } else {
                    errType = null;
                }
                absAnchorView.LJIIJ(135714, "fail", strLIZIZ, strLIZLLL, strRelease, errType);
                if (Intrinsics.areEqual(String.valueOf(ShareAppMsgError.GET_USERINFO_FAILED.getValue()), errMsg) || Intrinsics.areEqual(String.valueOf(ShareAppMsgError.USER_HAS_NO_PERMISSION.getValue()), errMsg)) {
                    if (this.LIZ.LIZIZ.getCurrentActivity() != null) {
                        final AbsAnchorView absAnchorView2 = this.LIZ;
                        BdpPool.postMain(new Runnable() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.AbsAnchorView$getShareInfo$1$onFail$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ((LaunchScheduler) absAnchorView2.LIZIZ.getService(LaunchScheduler.class)).tryFinishApp(100, ExitReason.ANCHOR_ADD, "get anchor shareInfo fail");
                            }
                        });
                    }
                    this.LIZ.LJII();
                }
                if (!Intrinsics.areEqual(errMsg, String.valueOf(ShareAppMsgError.VIDEO_SHARE_PATH_VERIFY_FAIL.getValue())) && !Intrinsics.areEqual(errMsg, String.valueOf(ShareAppMsgError.USER_HAS_NO_PERMISSION.getValue()))) {
                    BasicUiService basicUiService = (BasicUiService) this.LIZ.LIZIZ.getService(BasicUiService.class);
                    String string = ResUtils.getString(R.string.__res_0x7f11593f);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    basicUiService.showToast(string, 1L);
                }
            }
        });
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.anchor.IBdpAnchorView
    public final void update() {
        LIZ();
        if (!LJIIJJI()) {
            LJFF();
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZ);
            LJIILIIL();
        }
    }

    public String LIZJ() {
        AppbrandSinglePage currentPage;
        String pageUrl;
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) this.LIZIZ.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null && (pageUrl = currentPage.getPageUrl()) != null) {
            return pageUrl;
        }
        return "";
    }

    public void LJFF() {
        if (this.LIZ.getVisibility() == 8) {
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(200L);
        this.LIZ.startAnimation(alphaAnimation);
        this.LIZ.setVisibility(8);
    }

    public void LJIIL() {
        if (this.LIZ.getVisibility() == 0) {
            return;
        }
        this.LIZ.setVisibility(0);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(200L);
        this.LIZ.startAnimation(alphaAnimation);
    }

    public final boolean LJI() {
        String scene;
        List listEmptyList;
        PathConfig pathConfig;
        Window window;
        SchemaInfo schemeInfo = this.LIZIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo == null || (scene = schemeInfo.getScene()) == null) {
            scene = "";
        }
        String strLIZJ = LIZJ();
        AppConfig appConfigCache = ((AbsPkgSource) this.LIZIZ.getService(AbsPkgSource.class)).getAppConfigCache();
        List<String> listSplit = new Regex("\\?").split(strLIZJ, 0);
        if (!listSplit.isEmpty()) {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String str = (String) ArraysKt___ArraysKt.firstOrNull(listEmptyList.toArray(new String[0]));
        if (str != null && !AppConfigHelper.INSTANCE.getHideAnchorButton(scene, str, appConfigCache)) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchor is disabled, scene: ");
        sb.append(scene);
        sb.append(", curr page url: ");
        sb.append(strLIZJ);
        sb.append(", curr path: ");
        sb.append(str);
        BdpLogger.i("AbsAnchorView", StringBuilderCache.release(sb));
        if (str != null) {
            if (appConfigCache != null && (pathConfig = appConfigCache.getPathConfig(str)) != null && (window = pathConfig.getWindow()) != null) {
                if (window.LIZJ()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("hide because of window config, json: ");
                    sb2.append(window.LIZIZ);
                    BdpLogger.i("AbsAnchorView", StringBuilderCache.release(sb2));
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("hide because of button config, json: ");
                    sb3.append(window.LIZLLL());
                    BdpLogger.i("AbsAnchorView", StringBuilderCache.release(sb3));
                    return false;
                }
            } else {
                BdpLogger.i("AbsAnchorView", "page window is null");
                return false;
            }
        }
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.bdpservice.anchor.IBdpAnchorView
    public final void dismissBeforeExit(int i) {
        if (ActivityExitHelper.INSTANCE.isUserCloseApp(i)) {
            LJFF();
        }
    }

    public final int LJIIIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) UIUtils.dip2Px(this.LIZIZ.getApplicationContext(), number.floatValue());
    }

    public AbsAnchorView(ConstraintLayout container, BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = container;
        this.LIZIZ = appContext;
    }

    public final void LJIIJ(int i, String result, String channel, String from, String str, String str2) {
        String str3 = str2;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(from, "from");
        BdpAppContext bdpAppContext = this.LIZIZ;
        if (str3 == null) {
            str3 = "F";
        }
        InnerEventHelper.mpShareResult(bdpAppContext, channel, from, result, "douyin", "mp", "douyin", str, i, str3, true, TextUtils.equals(result, "success"));
    }
}

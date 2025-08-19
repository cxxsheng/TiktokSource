package com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.doushareaction;

import X.C0M60;
import X.C1083510eC2;
import X.C1088040eJL;
import X.C1091900ePZ;
import X.C200400j9;
import X.C20678215p3;
import X.C21629519e6;
import X.C2227308hI;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.utils.DouplusTitleHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdStatus;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareExperimentImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.doushareaction.DouShareActionDefaultImpl;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.share.improve.action.IDouShareAction;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DouShareActionDefaultImpl implements IDouShareAction {
    public static final String h = ChannelKey.douPlus.getValue();
    public static volatile DouShareActionDefaultImpl i;
    public Activity a;
    public Aweme b;
    public String c;
    public SharePackage d;
    public C1091900ePZ e;
    public long f = -1;
    public boolean g;

    public static DouShareActionDefaultImpl LIZ() {
        if (i == null) {
            synchronized (DouShareActionDefaultImpl.class) {
                if (i == null) {
                    i = new DouShareActionDefaultImpl();
                }
            }
        }
        return i;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return iconId();
    }

    public final Aweme LIZJ() {
        Aweme aweme = this.b;
        if (aweme != null) {
            return aweme;
        }
        Intrinsics.throwUninitializedPropertyAccessException("aweme");
        return null;
    }

    public final String LJIIIIZZ() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("enterFrom");
        return null;
    }

    public final SharePackage LJIILL() {
        SharePackage sharePackage = this.d;
        if (sharePackage != null) {
            return sharePackage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharePackage");
        return null;
    }

    public final String LJIILJJIL() {
        int awemeType = LIZJ().getAwemeType();
        if (awemeType != 0) {
            if (awemeType != 68) {
                return "undefine";
            }
            return UGCMonitor.TYPE_PHOTO;
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        if (ShareExperimentImpl.LJIILIIL().LIZIZ()) {
            return R.string.__res_0x7f1125a8;
        }
        if (!C21629519e6.LJJJJLL(LIZJ())) {
            return R.string.__res_0x7f1138d8;
        }
        return R.string.__res_0x7f11259c;
    }

    public final String LJ() {
        if (this.g) {
            return "popover";
        }
        if (Intrinsics.areEqual(LJIILL().getExtras().getString("enter_method", ""), "long_press")) {
            return "press_panel";
        }
        return "share_panel";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (C1083510eC2.LIZ) {
            if (LiveAdSupportService.LJIJ().LJIIJJI()) {
                return R.drawable.__res_0x7f0859c6;
            }
            return R.drawable.__res_0x7f0859c5;
        }
        if (LiveAdSupportService.LJIJ().LJIIJJI()) {
            return R.drawable.__res_0x7f0859c4;
        }
        return R.drawable.__res_0x7f0859c3;
    }

    public static void LJIILLIIL(final ImageView imageView) {
        imageView.animate().scaleX(1.06f).scaleY(1.06f).setDuration(150L).withEndAction(new Runnable() { // from class: X.07cT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewPropertyAnimator duration = imageView.animate().scaleX(0.95f).scaleY(0.95f).setDuration(150L);
                final ImageView imageView2 = imageView;
                duration.withEndAction(new Runnable() { // from class: X.07cS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ScaleAnimation scaleAnimation = new ScaleAnimation(0.95f, 1.06f, 0.95f, 1.06f, 1, 0.5f, 1, 0.5f);
                        scaleAnimation.setDuration(600L);
                        scaleAnimation.setRepeatMode(2);
                        scaleAnimation.setRepeatCount(-1);
                        imageView2.startAnimation(scaleAnimation);
                    }
                }).start();
            }
        }).start();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        int i2;
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (C21629519e6.LJJJJLL(LIZJ())) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        String strLIZ = DouplusTitleHelper.LIZ(i2);
        if (strLIZ != null && strLIZ.length() != 0) {
            textView.setText(strLIZ);
        } else {
            C0M60.LIZ(this, textView);
        }
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        String str;
        AnchorInfo anchorInfo;
        Integer type;
        Intrinsics.checkNotNullParameter(context, "context");
        int iIntValue = 0;
        IMainService iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
        if (iMainServiceCreateIMainServicebyMonsterPlugin != null && iMainServiceCreateIMainServicebyMonsterPlugin.getAnchorType(context, LIZJ(), LJIIIIZZ()) != 0 && (anchorInfo = LIZJ().getAnchorInfo()) != null && (type = anchorInfo.getType()) != null) {
            iIntValue = type.intValue();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJIIIIZZ());
        eventMapBuilderNewBuilder.appendParam("enter_method", LJIILL().getExtras().getString("enter_method", ""));
        eventMapBuilderNewBuilder.appendParam("group_id", LIZJ().getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", LIZJ().getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("anchor_type", iIntValue);
        eventMapBuilderNewBuilder.appendParam("is_photo", LIZJ().isMultiImage() ? 1 : 0);
        int i2 = 1;
        eventMapBuilderNewBuilder.appendParam("target_step", 1);
        eventMapBuilderNewBuilder.appendParam("dou_plus_medium", LJ());
        eventMapBuilderNewBuilder.appendParam("dou_plus_entrance_type", !this.g ? 1 : 0);
        if (!this.g) {
            i2 = 2;
        }
        eventMapBuilderNewBuilder.appendParam("dou_plus_entrance_level", i2);
        eventMapBuilderNewBuilder.appendParam("dou_plus_referer", LJIIIIZZ());
        if (C21629519e6.LJJJJLL(LIZJ())) {
            str = "my_group";
        } else {
            str = "other_group";
        }
        eventMapBuilderNewBuilder.appendParam("dou_plus_serving_type", str);
        eventMapBuilderNewBuilder.appendParam("dou_plus_order_type", LJIILJJIL());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_dou_plus", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.doushareaction.DouShareActionDefaultImpl", "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.doushareaction.DouShareActionDefaultImpl", "onFirstVisibleToUser", "(Landroid/content/Context;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(final ImageView iconView) {
        boolean z;
        UrlModel urlModelLIZ;
        Intrinsics.checkNotNullParameter(iconView, "iconView");
        boolean z2 = true;
        if (Intrinsics.areEqual("personal_homepage", LJIIIIZZ()) && (LIZJ().getIsFromDouPlusGuideAnimate() || LIZJ().getIsFromDouPlusBubbleGuide())) {
            z = true;
        } else {
            z = false;
        }
        String strLJIIIIZZ = LJIIIIZZ();
        if ((Intrinsics.areEqual(strLJIIIIZZ, "homepage_follow") || Intrinsics.areEqual(strLJIIIIZZ, "homepage_familiar") || Intrinsics.areEqual(strLJIIIIZZ, "homepage_fresh") || Intrinsics.areEqual(strLJIIIIZZ, "message")) && C21629519e6.LJJJJLL(LIZJ()) && LIZJ().getIsFromDouPlusGuideAnimate()) {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                return;
            }
        } else if (!C20678215p3.LJ()) {
            return;
        } else {
            C20678215p3.LIZJ();
        }
        if (Intrinsics.areEqual(LJIIIIZZ(), "message") && !C20678215p3.LIZLLL()) {
            return;
        }
        if (Intrinsics.areEqual(LJIIIIZZ(), "message")) {
            C20678215p3.LIZIZ();
        }
        if ((C200400j9.LIZ() == 4 || C200400j9.LIZ() == 2) && Intrinsics.areEqual(LJIIIIZZ(), "message")) {
            if (!TiktokSkinHelper.isNightMode()) {
                urlModelLIZ = C1088040eJL.LIZIZ();
            } else {
                urlModelLIZ = C1088040eJL.LIZ();
            }
            final LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLIZ));
            Activity activity = this.a;
            if (activity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                activity = null;
            }
            lightenImageRequestBuilderLoad.LIZLLL = activity;
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.download(new ImageDownloadListener() { // from class: X.0ePY
                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onCanceled() {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onFailed(Throwable th) {
                    DouShareActionDefaultImpl douShareActionDefaultImpl = this.LIZ;
                    ImageView imageView = iconView;
                    douShareActionDefaultImpl.getClass();
                    DouShareActionDefaultImpl.LJIILLIIL(imageView);
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onCompleted(File file) {
                    if (file == null) {
                        DouShareActionDefaultImpl douShareActionDefaultImpl = this.LIZ;
                        ImageView imageView = iconView;
                        douShareActionDefaultImpl.getClass();
                        DouShareActionDefaultImpl.LJIILLIIL(imageView);
                        return;
                    }
                    iconView.setScaleX(1.15f);
                    iconView.setScaleY(1.15f);
                    lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                    lightenImageRequestBuilderLoad.intoImageView(iconView);
                    lightenImageRequestBuilderLoad.display();
                }
            });
            return;
        }
        LJIILLIIL(iconView);
    }

    @Override // X.InterfaceC1091910ePa
    public final void k71(AwemeAdStatus awemeAdStatus) {
        long jCurrentTimeMillis;
        String str;
        int i2;
        String string;
        if (this.f == -1) {
            jCurrentTimeMillis = -1;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - this.f;
        }
        this.f = -1L;
        LJIIZILJ(awemeAdStatus, null, jCurrentTimeMillis);
        if (awemeAdStatus != null) {
            Uri uri = Uri.parse(awemeAdStatus.LJJLJ());
            int i3 = LJIILL().getExtras().getInt("dou_plus_entrance_seq", 0);
            boolean zAreEqual = Intrinsics.areEqual(uri.getScheme(), "aweme");
            String str2 = "my_group";
            String str3 = ProfileManager.VERSION;
            if (zAreEqual && Intrinsics.areEqual(uri.getHost(), "webview")) {
                String queryParameter = uri.getQueryParameter("url");
                String queryParameter2 = uri.getQueryParameter("rn_schema");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(queryParameter);
                sb.append("&from=");
                sb.append(LJIIIIZZ());
                sb.append("&dou_plus_source=douyin&dou_plus_sub_source=origin_entrance");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(queryParameter2);
                sb2.append("&from=");
                sb2.append(LJIIIIZZ());
                sb2.append("&dou_plus_source=douyin&dou_plus_sub_source=origin_entrance");
                String strRelease2 = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("&target_step=1&dou_plus_medium=");
                sb3.append(LJ());
                sb3.append("&dou_plus_entrance_type=");
                sb3.append(!this.g ? 1 : 0);
                sb3.append("&dou_plus_entrance_level=");
                if (this.g) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
                sb3.append(i2);
                sb3.append("&dou_plus_referer=");
                sb3.append(LJIIIIZZ());
                sb3.append("&dou_plus_serving_type=");
                if (!C21629519e6.LJJJJLL(LIZJ())) {
                    str2 = "other_group";
                }
                sb3.append(str2);
                sb3.append("&dou_plus_order_type=");
                sb3.append(LJIILJJIL());
                sb3.append("&dou_plus_entrance_seq=");
                sb3.append(i3);
                String strLJJJI = EnterpriseServiceImpl.LJJJJLL().LJJJI(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease);
                sb4.append(strLJJJI);
                String strRelease3 = StringBuilderCache.release(sb4);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease2);
                sb5.append(strLJJJI);
                String strRelease4 = StringBuilderCache.release(sb5);
                Bundle bundle = new Bundle();
                bundle.putBoolean("hide_nav_bar", true);
                bundle.putInt("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.__res_0x7f060005));
                if (TextUtils.equals("MX4 Pro", Build.MODEL)) {
                    String BRAND = Build.BRAND;
                    Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
                    String lowerCase = BRAND.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (TextUtils.equals("meizu", lowerCase)) {
                        bundle.putBoolean("is_adjust_pan", true);
                        bundle.putBoolean("bundle_fix_webview", false);
                    }
                }
                try {
                    String queryParameter3 = uri.getQueryParameter("url");
                    if (queryParameter3 != null) {
                        bundle.putString("dou_plus_fail_monitor_url", queryParameter3);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.re.dou.sha.imp.act1.dou2.dou19", "endouplu1ordpag", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                ShareDependServiceImpl.LJJLIIIJ().LJJII();
                Activity activity = this.a;
                if (activity == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("activity");
                    activity = null;
                }
                Intrinsics.checkNotNull(uri);
                try {
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                    for (String str4 : queryParameterNames) {
                        if (Intrinsics.areEqual(str4, "url")) {
                            builderClearQuery.appendQueryParameter("url", strRelease3);
                        } else if (Intrinsics.areEqual(str4, "rn_schema")) {
                            builderClearQuery.appendQueryParameter("rn_schema", strRelease4);
                        } else {
                            builderClearQuery.appendQueryParameter(str4, uri.getQueryParameter(str4));
                        }
                    }
                    string = builderClearQuery.build().toString();
                    try {
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.sha.imp.act1.dou2.dou19", "apenftsch", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.log("enter dou+ failed, error srcUri: " + uri);
                        string = uri.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, string);
                        smartRouteBuildRoute.withParam(bundle);
                        smartRouteBuildRoute.open();
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(activity, string);
                smartRouteBuildRoute2.withParam(bundle);
                smartRouteBuildRoute2.open();
                return;
            }
            String strLJJLIIIJLLLLLLLZ = awemeAdStatus.LJJLIIIJLLLLLLLZ();
            if (strLJJLIIIJLLLLLLLZ == null || (strLJJLIIIJLLLLLLLZ.length() == 0 && (strLJJLIIIJLLLLLLLZ = Api.LIZIZ) == null)) {
                strLJJLIIIJLLLLLLLZ = Api.LIZIZ;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strLJJLIIIJLLLLLLLZ);
            sb6.append(awemeAdStatus.LJJLJ());
            sb6.append("&from=");
            sb6.append(LJIIIIZZ());
            sb6.append("&hide_status_bar=0&status_bar_color=ffffff");
            Uri.Builder builderBuildUpon = Uri.parse(EnterpriseServiceImpl.LJJJJLL().LJJJI(StringBuilderCache.release(sb6))).buildUpon();
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("dou_plus_source", "douyin").appendQueryParameter("dou_plus_sub_source", "origin_entrance").appendQueryParameter("target_step", ProfileManager.VERSION).appendQueryParameter("dou_plus_medium", LJ());
            if (this.g) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("dou_plus_entrance_type", str);
            if (!this.g) {
                str3 = "2";
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("dou_plus_entrance_level", str3).appendQueryParameter("dou_plus_referer", LJIIIIZZ());
            if (!C21629519e6.LJJJJLL(LIZJ())) {
                str2 = "other_group";
            }
            builderAppendQueryParameter3.appendQueryParameter("dou_plus_serving_type", str2).appendQueryParameter("dou_plus_order_type", LJIILJJIL()).appendQueryParameter("dou_plus_entrance_seq", String.valueOf(i3));
            String string2 = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            Intent intent = new Intent();
            intent.setData(Uri.parse(string2));
            intent.putExtra("hide_nav_bar", true);
            intent.putExtra("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.__res_0x7f060005));
            if (TextUtils.equals("MX4 Pro", Build.MODEL)) {
                String BRAND2 = Build.BRAND;
                Intrinsics.checkNotNullExpressionValue(BRAND2, "BRAND");
                String lowerCase2 = BRAND2.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (TextUtils.equals("meizu", lowerCase2)) {
                    intent.putExtra("is_adjust_pan", true);
                    intent.putExtra("bundle_fix_webview", false);
                }
            }
            ShareDependServiceImpl.LJJLIIIJ().LJJII();
            intent.putExtra("dou_plus_fail_monitor_url", string2);
            Activity activity2 = this.a;
            if (activity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                activity2 = null;
            }
            AppBaseUtils.LIZJ(activity2, intent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0335 A[PHI: r0
      0x0335: PHI (r0v80 com.ss.android.ugc.aweme.experiment.DouPlusFeedConfig) = 
      (r0v79 com.ss.android.ugc.aweme.experiment.DouPlusFeedConfig)
      (r0v129 com.ss.android.ugc.aweme.experiment.DouPlusFeedConfig)
     binds: [B:73:0x0331, B:25:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void execute(android.content.Context r23, com.ss.android.ugc.aweme.sharer.ui.SharePackage r24) {
        /*
            Method dump skipped, instructions count: 861
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.doushareaction.DouShareActionDefaultImpl.execute(android.content.Context, com.ss.android.ugc.aweme.sharer.ui.SharePackage):void");
    }

    public final void LJIIZILJ(AwemeAdStatus awemeAdStatus, Exception exc, long j) {
        ShareDependService shareDependServiceLJJLIIIJ = ShareDependServiceImpl.LJJLIIIJ();
        Aweme awemeLIZJ = LIZJ();
        String strLJIIIIZZ = LJIIIIZZ();
        String string = LJIILL().getExtras().getString("enter_method", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        shareDependServiceLJJLIIIJ.LJJIIJ(awemeLIZJ, awemeAdStatus, exc, strLJIIIIZZ, string, LJ(), LJIILJJIL(), j, this.g);
    }

    @Override // com.ss.android.ugc.aweme.share.improve.action.IDouShareAction
    public final void QX(Activity activity, Aweme aweme, SharePackage sharePackage, String enterFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.a = activity;
        this.b = aweme;
        this.c = enterFrom;
        this.d = sharePackage;
        this.e = new C1091900ePZ(aweme);
    }

    @Override // X.InterfaceC1091910ePa
    public final void hs0(Exception exc, AwemeAdStatus awemeAdStatus, String str, Aweme aweme) {
        long jCurrentTimeMillis;
        String authorUid;
        if (this.f == -1) {
            jCurrentTimeMillis = -1;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - this.f;
        }
        this.f = -1L;
        if (exc instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) exc;
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), apiServerException.getErrorMsg()).show();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", LJIIIIZZ());
            eventMapBuilderNewBuilder.appendParam("group_id", str);
            if (aweme == null) {
                authorUid = "";
            } else {
                authorUid = aweme.getAuthorUid();
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dou_promote_layer_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.doushareaction.DouShareActionDefaultImpl", "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.doushareaction.DouShareActionDefaultImpl", "onCheckAwemeAdStatusFail", "(Ljava/lang/Exception;Lcom/ss/android/ugc/aweme/feed/model/AwemeAdStatus;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
            if (apiServerException.getErrorCode() == 2352) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", LJIIIIZZ());
                eventMapBuilderNewBuilder2.appendParam(MiPushMessage.KEY_CONTENT, "gd_promoted");
                eventMapBuilderNewBuilder2.appendParam("group_id", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("promote_layer_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.doushareaction.DouShareActionDefaultImpl", "com.ss.android.ugc.aweme.refactor.douyin.share.improve.action.doushareaction.DouShareActionDefaultImpl", "onCheckAwemeAdStatusFail", "(Ljava/lang/Exception;Lcom/ss/android/ugc/aweme/feed/model/AwemeAdStatus;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
            }
            LJIIZILJ(awemeAdStatus, exc, jCurrentTimeMillis);
            return;
        }
        if (!(exc instanceof CronetIOException)) {
            return;
        }
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1125af).show();
    }
}

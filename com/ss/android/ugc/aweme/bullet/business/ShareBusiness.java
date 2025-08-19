package com.ss.android.ugc.aweme.bullet.business;

import X.AbstractC20673315oG;
import X.C1094410eTc;
import X.C1548470qHy;
import X.C1571260qsj;
import X.C20662215mT;
import X.C20667415nJ;
import X.C20673015oD;
import X.C20682215ph;
import X.C276700Am9;
import X.C818910Vxe;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.crossplatform.business.share.H5QrCodeChannel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.share.command.WebCommandParams;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.CommonShareDialog;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.refactor.main.share.improve.action.OpenInBrowserAction;
import com.ss.android.ugc.aweme.setting.model.WebShareMode;
import com.ss.android.ugc.aweme.setting.model.WebShareModeOrder;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.action.BaseCopyAction;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ShareBusiness extends AbsShareBusiness {
    public WebView LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.bullet.business.AbsShareBusiness
    public final void LJIIJJI() {
        C1548470qHy c1548470qHy;
        String strLIZJ;
        Boolean value;
        Bundle extras;
        String strLIZIZ;
        String str;
        Activity activity = this.LIZ.getActivity();
        if (activity == null || this.LIZJ == null || TextUtils.isEmpty(this.LJ)) {
            return;
        }
        ISchemaModel kitModel = this.LIZ.getKitModel();
        String strLIZIZ2 = null;
        if (kitModel instanceof C1548470qHy) {
            c1548470qHy = (C1548470qHy) kitModel;
        } else {
            c1548470qHy = null;
        }
        HashMap map = new HashMap();
        map.put("enter_from", "h5_page");
        if (c1548470qHy != null) {
            strLIZJ = c1548470qHy.LIZJ();
        } else {
            strLIZJ = "";
        }
        map.put("previous_page", strLIZJ);
        map.put("scene_id", "1004");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("h5_click_more_button", map, "com.ss.android.ugc.aweme.bullet.business.ShareBusiness", "com.ss.android.ugc.aweme.bullet.business.ShareBusiness", "showShareDialog", "()V", "0");
        SharePanelConfig.Builder builder = new SharePanelConfig.Builder();
        WebSharePackage webSharePackage = this.LIZJ;
        Intrinsics.checkNotNull(webSharePackage);
        builder.addChannel(new WebShareIMChannel(this, new ImChannel(6, webSharePackage, null, 0)));
        WechatChannel wechatChannel = new WechatChannel();
        WebSharePackage webSharePackage2 = this.LIZJ;
        Intrinsics.checkNotNull(webSharePackage2);
        builder.addChannel(LJIIL(wechatChannel, webSharePackage2));
        WechatMomentChannel wechatMomentChannel = new WechatMomentChannel();
        WebSharePackage webSharePackage3 = this.LIZJ;
        Intrinsics.checkNotNull(webSharePackage3);
        builder.addChannel(LJIIL(wechatMomentChannel, webSharePackage3));
        QQChannel qQChannel = new QQChannel();
        WebSharePackage webSharePackage4 = this.LIZJ;
        Intrinsics.checkNotNull(webSharePackage4);
        builder.addChannel(LJIIL(qQChannel, webSharePackage4));
        QzoneChannel qzoneChannel = new QzoneChannel();
        WebSharePackage webSharePackage5 = this.LIZJ;
        Intrinsics.checkNotNull(webSharePackage5);
        builder.addChannel(LJIIL(qzoneChannel, webSharePackage5));
        WeiboChannel weiboChannel = new WeiboChannel(activity, null, 2, null);
        WebSharePackage webSharePackage6 = this.LIZJ;
        Intrinsics.checkNotNull(webSharePackage6);
        builder.addChannel(LJIIL(weiboChannel, webSharePackage6));
        WebSharePackage webSharePackage7 = this.LIZJ;
        Intrinsics.checkNotNull(webSharePackage7);
        builder.sharePackage(webSharePackage7);
        builder.shareTitle(R.string.__res_0x7f1181c2);
        builder.channelComparator(new WebShareModeOrder(this.LIZIZ));
        builder.cancelTitle(R.string.__res_0x7f110cca);
        builder.supportIm(true);
        builder.hideNotInstalledChannel(true);
        if (((ArrayList) this.LIZLLL).contains("copylink") && (str = this.LJ) != null) {
            builder.addSheetAction(new C20673015oD(str, this.LJII));
        }
        if (((ArrayList) this.LIZLLL).contains("qrcode")) {
            builder.addSheetAction(new C20667415nJ());
        }
        String host = Uri.parse(this.LJ).getHost();
        ArrayList arrayList = new ArrayList(Arrays.asList("iesdouyin.com", "douyincdn.com", "douyin.com", "snssdk.com", "amemv.com"));
        arrayList.addAll(C818910Vxe.LIZ.LJIIL().getCache());
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            if (!it.hasNext()) {
                break;
            } else if (C276700Am9.LIZ(host, (String) it.next())) {
                if (!this.LJFF) {
                    break;
                }
            }
        }
        builder.banOutsideChannel();
        if (((ArrayList) this.LIZLLL).contains("refresh")) {
            builder.addSheetAction(new C1571260qsj(null, this.LJIIIIZZ));
        }
        if (((ArrayList) this.LIZLLL).contains("browser")) {
            builder.addSheetAction(new OpenInBrowserAction());
        }
        WebSharePackage webSharePackage8 = this.LIZJ;
        if (webSharePackage8 != null && (extras = webSharePackage8.getExtras()) != null) {
            if (c1548470qHy != null) {
                strLIZIZ = c1548470qHy.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            extras.putString("aweme_id", strLIZIZ);
        }
        ISchemaData schemaData = this.LIZ.getSchemaData();
        if (schemaData != null) {
            value = new BooleanParam(schemaData, "show_report", Boolean.FALSE).getValue();
        } else {
            value = null;
        }
        if (Intrinsics.areEqual(value, Boolean.TRUE)) {
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            if (c1548470qHy != null) {
                strLIZIZ2 = c1548470qHy.LIZIZ();
            }
            if (iAwemeServiceLJIJI.LJI(strLIZIZ2) != null) {
                builder.addSheetAction(new SheetAction() { // from class: X.0eNL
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
                    public final int iconId() {
                        return R.drawable.__res_0x7f080ec6;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String key() {
                        return "ad_report";
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int labelId() {
                        return R.string.__res_0x7f117601;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String labelText() {
                        return "";
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int thinIconId() {
                        return R.drawable.__res_0x7f080ec6;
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

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void execute(Context context, SharePackage sharePackage) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Aweme awemeLJI = AwemeService.LJIJI().LJI(sharePackage.getExtras().getString("aweme_id"));
                        if (awemeLJI == null) {
                            return;
                        }
                        ComplianceServiceProvider.reportService().LJIIIIZZ(C20715515v4.LIZIZ(awemeLJI, "homepage_hot"));
                        ComplianceServiceProvider.reportService().LJIIIZ(C1280360jJX.LIZIZ(context), C20715515v4.LIZJ(awemeLJI, "landing_page", "ad"), awemeLJI);
                    }
                });
            }
        }
        builder.listener(new C1094410eTc() { // from class: X.15pF
            @Override // X.C1094410eTc, X.InterfaceC1093650eSO
            public final void LIZLLL(SheetAction action, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                if (action instanceof BaseCopyAction) {
                    this.LIZ.LJIIJ(((BaseCopyAction) action).key());
                }
                if (TextUtils.equals(action.key(), "qr_code")) {
                    this.LIZ.LJIIJ("qr_code");
                }
            }

            @Override // X.C1094410eTc, X.InterfaceC1093660eSP
            public final void LIZJ(InterfaceC1094210eTI channel, boolean z, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZ.LJIIJ(channel.key());
            }
        });
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CommonShareDialog(currentActivity, builder.build(), R.style.__res_0x7f120718));
    }

    @Override // com.ss.android.ugc.aweme.bullet.business.AbsShareBusiness, X.InterfaceC1555200qSp
    public final void LJFF(String str) {
        this.LJ = str;
    }

    @Override // com.ss.android.ugc.aweme.bullet.business.AbsShareBusiness, X.InterfaceC1555200qSp
    public final void setWebView(WebView webView) {
        this.LJIIIIZZ = webView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareBusiness(IBulletBusiness bulletBiz) {
        super(bulletBiz);
        Intrinsics.checkNotNullParameter(bulletBiz, "bulletBiz");
    }

    public final class WebShareIMChannel extends ForwardChannel {
        public final /* synthetic */ ShareBusiness b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WebShareIMChannel(ShareBusiness shareBusiness, ImChannel channel) {
            super(channel);
            Intrinsics.checkNotNullParameter(channel, "channel");
            this.b = shareBusiness;
        }

        @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
        public final boolean LJI(Context context, AbstractC20673315oG content) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(context, "context");
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            if (appMonitor.getCurrentActivity() == null || this.b.LIZJ == null) {
                Logger.throwException(new Throwable("activity || sharePackage is null"));
            }
            Activity currentActivity = appMonitor.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity);
            WebSharePackage webSharePackage = this.b.LIZJ;
            Intrinsics.checkNotNull(webSharePackage);
            ShareBusiness shareBusiness = this.b;
            C20682215ph.LIZ(currentActivity, webSharePackage, shareBusiness.LJ, shareBusiness.LJI, null, null, null);
            return true;
        }
    }

    public final InterfaceC1094210eTI LJIIL(IntentChannel intentChannel, WebSharePackage webSharePackage) {
        List<WebShareMode> list = this.LIZIZ;
        if (list != null) {
            if (list.isEmpty()) {
                return new H5QrCodeChannel(intentChannel, webSharePackage);
            }
            for (WebShareMode webShareMode : list) {
                if (TextUtils.equals(webShareMode.LIZLLL(), intentChannel.key())) {
                    if (webShareMode.LIZJ() == 5) {
                        return new CommandSharePlatformChannel(11, webSharePackage, intentChannel, (C20662215mT) null, WebCommandParams.INSTANCE);
                    }
                    if (webShareMode.LIZJ() == 3) {
                        ShareService shareService = ShareProxyService.shareService();
                        String strLIZ = webShareMode.LIZ();
                        Intrinsics.checkNotNull(strLIZ);
                        InterfaceC1094210eTI interfaceC1094210eTIProvideAwemeShareChannel = shareService.provideAwemeShareChannel(strLIZ, intentChannel);
                        Intrinsics.checkNotNull(interfaceC1094210eTIProvideAwemeShareChannel);
                        return interfaceC1094210eTIProvideAwemeShareChannel;
                    }
                }
            }
        }
        return new H5QrCodeChannel(intentChannel, webSharePackage);
    }
}

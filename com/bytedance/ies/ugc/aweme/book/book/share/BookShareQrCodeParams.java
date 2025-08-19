package com.bytedance.ies.ugc.aweme.book.book.share;

import X.C1090390eN8;
import X.C10EW;
import X.C10EY;
import X.C1349230l6c;
import X.C1349270l6g;
import X.C20650815kd;
import X.C20652715kw;
import X.C20662215mT;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.app.Activity;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Base64;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ttm.player.MediaPlayer;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes38.dex */
public final class BookShareQrCodeParams extends ShareQrCodeParams {
    public static final BookShareQrCodeParams INSTANCE = new BookShareQrCodeParams();

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1349270l6g.LIZ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, 0));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1349230l6c c1349230l6c = ((BookSharePackage) sharePackage).a;
        String str = c1349230l6c.LIZ;
        HashMap map = new HashMap();
        map.put("book_id", c1349230l6c.LIZ);
        return new QrCodeMessageV2(-1, str, 0, new HashMap(), map, "douyin_book_share");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new QrShowInfo(0, null, false, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        ShareTemplateView shareTemplateView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        WeakReference<ShareTemplateView> weakReference = C1349270l6g.LIZ;
        if (weakReference != null && (shareTemplateView = weakReference.get()) != null) {
            return shareTemplateView.getSelectView();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C10EW.LJII(((BookSharePackage) sharePackage).a.LIZJ, channelKey);
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        String enterFrom;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        BookDetailParams bookDetailParams = ((BookSharePackage) sharePackage).a.LIZJ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "book_detail");
        String bookId = null;
        if (bookDetailParams != null) {
            enterFrom = bookDetailParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_enter_from", enterFrom);
        if (bookDetailParams != null) {
            bookId = bookDetailParams.getBookId();
        }
        eventMapBuilderNewBuilder.appendParam("book_id", bookId);
        C10EW.LIZ(eventMapBuilderNewBuilder, bookDetailParams);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_qr_code", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob", "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob", "clickQrCode", "(Lcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Integer numLJII;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1349230l6c c1349230l6c = ((BookSharePackage) sharePackage).a;
        ShareTemplateView shareTemplateView = new ShareTemplateView(config.getContext(), null, 6, 0);
        Activity context = config.getContext();
        int iPx2dp = ((UnitUtils.px2dp(ScreenUtils.getFullScreenHeight(context)) - 183) - 30) - UnitUtils.px2dp(DeviceUtils.getNavigationBarHeight(context) + UIUtils.getStatusBarHeight(context));
        C10EY c10ey = c1349230l6c.LIZIZ;
        if (c10ey != null && (numLJII = c10ey.LJII()) != null && numLJII.intValue() > iPx2dp) {
            c1349230l6c.LIZIZ.LJIIL(Integer.valueOf(iPx2dp - 44));
        }
        shareTemplateView.LJJ(c1349230l6c, 0);
        C1349270l6g.LIZ = new WeakReference<>(shareTemplateView);
        return shareTemplateView;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        String templateId;
        String str;
        String bookId;
        ShareTemplateView shareTemplateView;
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        BookDetailParams bookDetailParams = ((BookSharePackage) sharePackage).a.LIZJ;
        WeakReference<ShareTemplateView> weakReference = C1349270l6g.LIZ;
        if (weakReference == null || (shareTemplateView = weakReference.get()) == null || (templateId = shareTemplateView.getTemplateId()) == null) {
            templateId = "";
        }
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        qrCodeSaveEvent.LJIJJ = "book_detail";
        qrCodeSaveEvent.LJJII = "book_detail";
        qrCodeSaveEvent.LJIJJLI = channelKey;
        qrCodeSaveEvent.LJIL = "shaped";
        if (Intrinsics.areEqual(channelKey, "save_local")) {
            str = "save";
        } else {
            str = "click_qr_code";
        }
        qrCodeSaveEvent.LJJ = str;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        qrCodeSaveEvent.LJ("template_id", templateId, c8398039t);
        if (bookDetailParams != null) {
            bookId = bookDetailParams.getBookId();
        } else {
            bookId = null;
        }
        qrCodeSaveEvent.LJ("book_id", bookId, c8398039t);
        qrCodeSaveEvent.post();
        C1349270l6g.LIZ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        BookCommonVerQrCodeDialog bookCommonVerQrCodeDialog = new BookCommonVerQrCodeDialog(config.getContext(), config, 30, c1090390eN8);
        config.getDymModel().setDialog(bookCommonVerQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bookCommonVerQrCodeDialog);
        c1090390eN8.LIZJ();
        if (config.getQrShowInfo().j) {
            bookCommonVerQrCodeDialog.anim(true);
        }
        bookCommonVerQrCodeDialog.setDismissListener(new ALambdaS859S0100000_28(sharePackage, 19));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!config.getQrShowInfo().k) {
            DmtToast.makeNeutralToast(config.getContext(), R.string.__res_0x7f115039).show();
        }
        config.getQrShowInfo().setQrDataLoadFinish(false);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) throws JSONException {
        ShareTemplateView shareTemplateView;
        String str;
        Object objCreateFailure;
        UrlModel urlModelLJJLJ;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        WeakReference<ShareTemplateView> weakReference = C1349270l6g.LIZ;
        if (weakReference != null && (shareTemplateView = weakReference.get()) != null) {
            QRCodeInfo qRCodeInfo = config.LJI;
            Object obj = null;
            if (qRCodeInfo != null && (urlModelLJJLJ = qRCodeInfo.LJJLJ()) != null && (urlList = urlModelLJJLJ.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                shareTemplateView.LJJI(str, "");
            } else {
                Bitmap bitmap = (Bitmap) ((LinkedHashMap) config.getDymModel().LIZ).get(0);
                if (bitmap == null) {
                    return;
                }
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    objCreateFailure = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.boo.boo.sha.sha95", "bittbas2", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                String str2 = (String) obj;
                if (str2 == null) {
                    str2 = "";
                }
                shareTemplateView.LJJI("", str2);
            }
            ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(config, 82);
            if (shareTemplateView.b) {
                aLambdaS873S0100000_42.invoke();
            }
            shareTemplateView.a = aLambdaS873S0100000_42;
        }
    }
}

package kotlin.jvm.internal;

import X.C01Q5;
import X.C022I;
import X.C1027220cjF;
import X.C1027390cjW;
import X.C1069070dok;
import X.C1076700e13;
import X.C1092190eQ2;
import X.C1724620us5;
import X.C1740710vI2;
import X.C20647315k4;
import X.C20652215kr;
import X.C20653615l5;
import X.C20858616d3;
import X.C550910LcM;
import X.InterfaceC20650615kb;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.im.platform.PlatformAbility;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodSharePosterTemplateView;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodsPosterHelper;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodsPosterPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodsPosterPresenter$initGoodsPoster$1$1$2$3;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivityPosterPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivityPosterTemplateView;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes38.dex */
public class ALambdaS17S0600000_42 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S0600000_42 aLambdaS17S0600000_42) {
        View viewRealView;
        View viewFindViewByIdSelector;
        ViewGroup viewGroup;
        View viewRealView2;
        View viewFindViewByIdSelector2;
        ViewGroup viewGroup2;
        LynxView lynxView;
        LynxView lynxView2;
        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(((SharePackage) aLambdaS17S0600000_42.l3).getExtras().getString("ecom_share_track_params"), ((SharePackage) aLambdaS17S0600000_42.l3).getItemType(), "qr_code_download", "qr_code", null, null);
        String shareScene = null;
        qrViewWithoutBackGround = null;
        ViewGroup qrViewWithoutBackGround = null;
        shareScene = null;
        if (((GoodsPosterPresenter) aLambdaS17S0600000_42.l5).a) {
            ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42((C1069070dok) aLambdaS17S0600000_42.l2, 144);
            C1092190eQ2 c1092190eQ2 = (C1092190eQ2) aLambdaS17S0600000_42.l4;
            ShareQrcodeConfig shareQrcodeConfig = (ShareQrcodeConfig) aLambdaS17S0600000_42.l0;
            GoodSharePosterTemplateView goodSharePosterTemplateView = (GoodSharePosterTemplateView) aLambdaS17S0600000_42.l1;
            if (goodSharePosterTemplateView != null) {
                SharePackage sharePackage = (SharePackage) aLambdaS17S0600000_42.l3;
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                if (sharePackage.getExtras().getBoolean("poster_with_background")) {
                    String string = sharePackage.getExtras().getString("poster_background_color");
                    if (string == null) {
                        string = "";
                    }
                    IKitViewService kitView = goodSharePosterTemplateView.getKitView();
                    if (kitView != null) {
                        viewRealView = kitView.realView();
                    } else {
                        viewRealView = null;
                    }
                    if ((viewRealView instanceof LynxView) && (lynxView2 = (LynxView) viewRealView) != null) {
                        viewFindViewByIdSelector = lynxView2.findViewByIdSelector("goods_post_qr_view");
                    } else {
                        viewFindViewByIdSelector = null;
                    }
                    if (viewFindViewByIdSelector instanceof ViewGroup) {
                        viewGroup = (ViewGroup) viewFindViewByIdSelector;
                    } else {
                        viewGroup = null;
                    }
                    IKitViewService kitView2 = goodSharePosterTemplateView.getKitView();
                    if (kitView2 != null) {
                        viewRealView2 = kitView2.realView();
                    } else {
                        viewRealView2 = null;
                    }
                    if ((viewRealView2 instanceof LynxView) && (lynxView = (LynxView) viewRealView2) != null) {
                        viewFindViewByIdSelector2 = lynxView.findViewByIdSelector("goods_post_qr_logo_view");
                    } else {
                        viewFindViewByIdSelector2 = null;
                    }
                    if (viewFindViewByIdSelector2 instanceof ViewGroup) {
                        viewGroup2 = (ViewGroup) viewFindViewByIdSelector2;
                    } else {
                        viewGroup2 = null;
                    }
                    if (viewGroup != null) {
                        View viewInflate = LayoutInflater.from(goodSharePosterTemplateView.getContext()).inflate(R.layout.__res_0x7f0d0737, (ViewGroup) null);
                        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                        qrViewWithoutBackGround = (ViewGroup) viewInflate;
                        Bitmap bitmapLIZ = C550910LcM.LIZ(viewGroup);
                        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(qrViewWithoutBackGround, R.id.u_z_res_0x7f0a8ba2);
                        if (imageView != null) {
                            imageView.setImageBitmap(bitmapLIZ);
                        }
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(qrViewWithoutBackGround, R.id.b_o);
                        if (textView != null) {
                            textView.setText(C20653615l5.LIZIZ());
                        }
                        int height = viewGroup.getHeight();
                        if (C1027390cjW.LIZ(string)) {
                            qrViewWithoutBackGround.setBackgroundColor(C01Q5.LIZ(string));
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(qrViewWithoutBackGround, R.id.p5w);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(0);
                            }
                        } else if (viewGroup2 != null) {
                            Bitmap bitmapLIZ2 = C550910LcM.LIZ(viewGroup2);
                            if (bitmapLIZ2 != null) {
                                qrViewWithoutBackGround.setBackgroundColor(C20647315k4.LIZIZ(bitmapLIZ2));
                            }
                        } else {
                            qrViewWithoutBackGround.setBackgroundColor(-1);
                        }
                        Context context = qrViewWithoutBackGround.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        float fDip2Px = UIUtils.dip2Px(context, 180.0f) + height;
                        Context context2 = qrViewWithoutBackGround.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        qrViewWithoutBackGround.measure(View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(context2, 375.0f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) fDip2Px, 1073741824));
                        qrViewWithoutBackGround.layout(0, 0, qrViewWithoutBackGround.getMeasuredWidth(), qrViewWithoutBackGround.getMeasuredHeight());
                    }
                } else {
                    qrViewWithoutBackGround = goodSharePosterTemplateView.getQrViewWithoutBackGround();
                }
            }
            GoodsPosterHelper.LIZIZ(aLambdaS873S0100000_42, c1092190eQ2, shareQrcodeConfig, qrViewWithoutBackGround, new ALambdaS926S0100000_42((GoodsPosterPresenter) aLambdaS17S0600000_42.l5, 166));
        } else if (!C20652215kr.LIZ()) {
            if (C20652215kr.LIZIZ()) {
                ShareQrcodeConfig shareQrcodeConfig2 = (ShareQrcodeConfig) aLambdaS17S0600000_42.l0;
                QrCodeMessage qrCodeMessage = shareQrcodeConfig2.LIZJ;
                if (qrCodeMessage instanceof QrCodeMessageV2) {
                    int i = shareQrcodeConfig2.LIZIZ;
                    String objectId = qrCodeMessage.getObjectId();
                    QrCodeMessageV2 qrCodeMessageV2 = (QrCodeMessageV2) qrCodeMessage;
                    String strLIZIZ = C022I.LIZIZ(qrCodeMessageV2.getMetaParams());
                    int qrCodeType = qrCodeMessageV2.getQrCodeType();
                    HashMap<String, String> activityInfo = qrCodeMessageV2.getActivityInfo();
                    String shareScene2 = qrCodeMessageV2.getShareScene();
                    if (shareScene2 != null && shareScene2.length() != 0) {
                        shareScene = qrCodeMessageV2.getShareScene();
                    }
                    C1076700e13.LIZ(i, objectId, strLIZIZ, qrCodeType, activityInfo, shareScene, new ALambdaS979S0100000_42((GoodSharePosterTemplateView) aLambdaS17S0600000_42.l1, 24));
                }
            } else {
                final ShareQrcodeConfig shareQrcodeConfig3 = (ShareQrcodeConfig) aLambdaS17S0600000_42.l0;
                final GoodSharePosterTemplateView goodSharePosterTemplateView2 = (GoodSharePosterTemplateView) aLambdaS17S0600000_42.l1;
                GoodsPosterHelper.LIZJ(shareQrcodeConfig3, new InterfaceC20650615kb() { // from class: X.15kV
                    @Override // X.InterfaceC20650615kb
                    public final void onFailed() {
                        C20648215kD.LIZIZ(shareQrcodeConfig3.LJIIL, "share_qr_code_request_qr_info", null, 6);
                    }

                    @Override // X.InterfaceC20650615kb
                    public final void LIZ(QRCodeInfo qrCodeInfo) {
                        String str;
                        List<String> urlList;
                        Intrinsics.checkNotNullParameter(qrCodeInfo, "qrCodeInfo");
                        GoodSharePosterTemplateView goodSharePosterTemplateView3 = goodSharePosterTemplateView2;
                        UrlModel urlModelLJJLJ = qrCodeInfo.LJJLJ();
                        if (urlModelLJJLJ != null && (urlList = urlModelLJJLJ.getUrlList()) != null) {
                            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                        } else {
                            str = null;
                        }
                        GoodSharePosterTemplateView.LJJI(goodSharePosterTemplateView3, str);
                    }
                });
            }
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new GoodsPosterPresenter$initGoodsPoster$1$1$2$3((ShareQrcodeConfig) aLambdaS17S0600000_42.l0, (GoodSharePosterTemplateView) aLambdaS17S0600000_42.l1, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x025b  */
    /* JADX WARN: Type inference failed for: r1v25, types: [T, android.graphics.Bitmap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS17S0600000_42 r13) {
        /*
            Method dump skipped, instructions count: 729
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS17S0600000_42.invoke$1(kotlin.jvm.internal.ALambdaS17S0600000_42):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS17S0600000_42 aLambdaS17S0600000_42) {
        ShareCompleteEvent shareCompleteEvent;
        String itemType;
        String string;
        boolean z;
        String str;
        Bundle extras;
        SharePackage sharePackage;
        Bundle extras2;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Bundle extras3;
        String str7;
        Bundle extras4;
        String str8;
        String itemType2;
        Map map;
        String string2;
        String string3;
        String str9;
        String str10;
        String str11;
        String string4;
        String string5;
        Bundle extras5;
        Bundle extras6;
        String str12;
        Bundle extras7;
        SharePackage sharePackage2;
        Bundle extras8;
        IImShareCallback iImShareCallback = (IImShareCallback) aLambdaS17S0600000_42.l0;
        if (iImShareCallback != null) {
            iImShareCallback.onShareSuccessWithUser((SharePackage) aLambdaS17S0600000_42.l4, CollectionsKt__CollectionsJVMKt.listOf((IMContact) aLambdaS17S0600000_42.l1));
        }
        String str13 = "";
        Object obj = null;
        if (SettingsManager.getInstance().getBooleanValue("im_memories_share_fix_snack_bar_setting", true)) {
            C20858616d3 c20858616d3 = new C20858616d3();
            c20858616d3.LIZIZ = CollectionsKt__CollectionsJVMKt.listOf((IMContact) aLambdaS17S0600000_42.l1);
            c20858616d3.LIZ = (IMContact) aLambdaS17S0600000_42.l1;
            c20858616d3.LIZJ = false;
            SharePackage sharePackage3 = (SharePackage) aLambdaS17S0600000_42.l4;
            if (sharePackage3 != null) {
                itemType2 = sharePackage3.getItemType();
            } else {
                itemType2 = null;
            }
            c20858616d3.LJFF = itemType2;
            String string6 = ((C1724620us5) aLambdaS17S0600000_42.l3).LIZ;
            if (string6 == null && ((sharePackage2 = (SharePackage) aLambdaS17S0600000_42.l4) == null || (extras8 = sharePackage2.getExtras()) == null || (string6 = extras8.getString("enter_from")) == null)) {
                Map map2 = (Map) aLambdaS17S0600000_42.l2;
                if (map2 != null) {
                    string6 = (String) map2.get("enter_from");
                } else {
                    string6 = null;
                }
            }
            c20858616d3.LJI = string6;
            SharePackage sharePackage4 = (SharePackage) aLambdaS17S0600000_42.l4;
            if ((sharePackage4 == null || (extras7 = sharePackage4.getExtras()) == null || (string2 = extras7.getString("aid")) == null) && ((map = (Map) aLambdaS17S0600000_42.l2) == null || (string2 = (String) map.get("aid")) == null)) {
                string2 = "";
            }
            c20858616d3.LJIIIIZZ = string2;
            Map map3 = (Map) aLambdaS17S0600000_42.l2;
            if (map3 != null && (str12 = (String) map3.get("show_share_tip_when_comment_show")) != null) {
                Boolean.parseBoolean(str12);
            }
            SharePackage sharePackage5 = (SharePackage) aLambdaS17S0600000_42.l4;
            if (sharePackage5 == null || (extras6 = sharePackage5.getExtras()) == null || (string3 = extras6.getString("enter_method")) == null) {
                Map map4 = (Map) aLambdaS17S0600000_42.l2;
                if (map4 != null) {
                    string3 = (String) map4.get("enter_method");
                } else {
                    string3 = null;
                }
            }
            c20858616d3.LJII = string3;
            Map map5 = (Map) aLambdaS17S0600000_42.l2;
            if (map5 == null || (str9 = (String) map5.get("button_type")) == null) {
                str9 = "";
            }
            c20858616d3.LJIIJ = str9;
            Map map6 = (Map) aLambdaS17S0600000_42.l2;
            if (map6 == null || (str10 = (String) map6.get("button_name")) == null) {
                str10 = "";
            }
            c20858616d3.LJIIIZ = str10;
            Map map7 = (Map) aLambdaS17S0600000_42.l2;
            if (map7 == null || (str11 = (String) map7.get("postscript_type")) == null) {
                str11 = "";
            }
            c20858616d3.LJIIJJI = str11;
            SharePackage sharePackage6 = (SharePackage) aLambdaS17S0600000_42.l4;
            if (sharePackage6 != null && (extras5 = sharePackage6.getExtras()) != null) {
                string4 = extras5.getString("share_success_right_tip");
            } else {
                string4 = null;
            }
            if (Intrinsics.areEqual(string4, "see")) {
                Bundle extras9 = sharePackage6.getExtras();
                if (extras9 != null) {
                    string5 = extras9.getString("enter_from");
                } else {
                    string5 = null;
                }
                if (Intrinsics.areEqual(string5, PlatformAbility.LIZIZ.getAvTools().LJIJJLI())) {
                    c20858616d3.LIZLLL = sharePackage6;
                }
            }
            shareCompleteEvent = new ShareCompleteEvent();
            shareCompleteEvent.contact = c20858616d3.LIZ;
            shareCompleteEvent.contactList = c20858616d3.LIZIZ;
            shareCompleteEvent.isMulti = c20858616d3.LIZJ;
            shareCompleteEvent.isFromSearchMore = false;
            shareCompleteEvent.sharePackage = c20858616d3.LIZLLL;
            shareCompleteEvent.showToast = c20858616d3.LJ;
            shareCompleteEvent.itemType = c20858616d3.LJFF;
            shareCompleteEvent.enterFrom = c20858616d3.LJI;
            shareCompleteEvent.enterMethod = c20858616d3.LJII;
            shareCompleteEvent.showTakeMsg = false;
            shareCompleteEvent.aid = c20858616d3.LJIIIIZZ;
            shareCompleteEvent.tips = null;
            shareCompleteEvent.customToastBottomMargin = 0;
            shareCompleteEvent.postscriptType = c20858616d3.LJIIJJI;
            shareCompleteEvent.isWithCreateGroup = false;
            shareCompleteEvent.buttonName = c20858616d3.LJIIIZ;
            shareCompleteEvent.buttonType = c20858616d3.LJIIJ;
        } else {
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf((IMContact) aLambdaS17S0600000_42.l1);
            IMContact iMContact = (IMContact) aLambdaS17S0600000_42.l1;
            SharePackage sharePackage7 = (SharePackage) aLambdaS17S0600000_42.l4;
            if (sharePackage7 != null) {
                itemType = sharePackage7.getItemType();
            } else {
                itemType = null;
            }
            String string7 = ((C1724620us5) aLambdaS17S0600000_42.l3).LIZ;
            if (string7 == null && ((sharePackage = (SharePackage) aLambdaS17S0600000_42.l4) == null || (extras2 = sharePackage.getExtras()) == null || (string7 = extras2.getString("enter_from")) == null)) {
                string7 = "";
            }
            SharePackage sharePackage8 = (SharePackage) aLambdaS17S0600000_42.l4;
            if (sharePackage8 != null && (extras = sharePackage8.getExtras()) != null) {
                string = extras.getString("aid");
            } else {
                string = null;
            }
            shareCompleteEvent = new ShareCompleteEvent(listListOf, iMContact, false, itemType, string7, string);
            Map map8 = (Map) aLambdaS17S0600000_42.l2;
            if (map8 != null && (str = (String) map8.get("show_share_tip_when_comment_show")) != null) {
                z = Boolean.parseBoolean(str);
            } else {
                z = false;
            }
            shareCompleteEvent.canShowWhenCommentPanelShow = z;
        }
        EventBusWrapper.postUseMainThread(shareCompleteEvent);
        SharePackage sharePackage9 = (SharePackage) aLambdaS17S0600000_42.l4;
        if (sharePackage9 != null && (extras4 = sharePackage9.getExtras()) != null) {
            Map map9 = (Map) aLambdaS17S0600000_42.l2;
            if (map9 == null || (str8 = (String) map9.get("button_type")) == null) {
                str8 = "";
            }
            extras4.putString("button_type", str8);
        }
        SharePackage sharePackage10 = (SharePackage) aLambdaS17S0600000_42.l4;
        if (sharePackage10 != null && (extras3 = sharePackage10.getExtras()) != null) {
            Map map10 = (Map) aLambdaS17S0600000_42.l2;
            if (map10 != null && (str7 = (String) map10.get("button_name")) != null) {
                str13 = str7;
            }
            extras3.putString("button_name", str13);
        }
        Bundle bundle = new Bundle();
        Map map11 = (Map) aLambdaS17S0600000_42.l2;
        if (map11 != null) {
            str2 = (String) map11.get("button_type");
        } else {
            str2 = null;
        }
        bundle.putString("button_type", str2);
        Map map12 = (Map) aLambdaS17S0600000_42.l2;
        if (map12 != null) {
            str3 = (String) map12.get("button_name");
        } else {
            str3 = null;
        }
        bundle.putString("button_name", str3);
        Map map13 = (Map) aLambdaS17S0600000_42.l2;
        if (map13 != null) {
            str4 = (String) map13.get("enter_method");
        } else {
            str4 = null;
        }
        bundle.putString("enter_method", str4);
        Map map14 = (Map) aLambdaS17S0600000_42.l2;
        if (map14 != null) {
            str5 = (String) map14.get("enter_from");
        } else {
            str5 = null;
        }
        bundle.putString("enter_from", str5);
        Map map15 = (Map) aLambdaS17S0600000_42.l2;
        if (map15 != null) {
            str6 = (String) map15.get("postscript_type");
        } else {
            str6 = null;
        }
        bundle.putString("postscript_type", str6);
        Map map16 = (Map) aLambdaS17S0600000_42.l2;
        if (map16 != null) {
            obj = map16.get("can_change_snackbar_rightarea");
        }
        bundle.putBoolean("can_change_snackbar_rightarea", Intrinsics.areEqual(obj, "yes"));
        IMInternalProxy.get().getShareService().LJJLJ(C1740710vI2.LJ(), CollectionsKt__CollectionsKt.mutableListOf((IMContact) aLambdaS17S0600000_42.l1), (ITipParams) aLambdaS17S0600000_42.l5, bundle, (SharePackage) aLambdaS17S0600000_42.l4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0600000_42(SharePackage sharePackage, GoodsPosterPresenter goodsPosterPresenter, C1092190eQ2 c1092190eQ2, ShareQrcodeConfig shareQrcodeConfig, GoodSharePosterTemplateView goodSharePosterTemplateView, C1069070dok c1069070dok, int i) {
        super(0);
        this.$t = i;
        this.l3 = sharePackage;
        this.l5 = goodsPosterPresenter;
        this.l4 = c1092190eQ2;
        this.l0 = shareQrcodeConfig;
        this.l1 = goodSharePosterTemplateView;
        this.l2 = c1069070dok;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S0600000_42(IImShareCallback iImShareCallback, IImShareCallback iImShareCallback2, SharePackage sharePackage, IMContact iMContact, C1724620us5 c1724620us5, Map<String, String> map, ITipParams iTipParams) {
        super(0);
        this.$t = iTipParams;
        this.l0 = iImShareCallback;
        this.l4 = iImShareCallback2;
        this.l1 = sharePackage;
        this.l3 = iMContact;
        this.l2 = c1724620us5;
        this.l5 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0600000_42(SharePackage sharePackage, EcomActivityPosterPresenter ecomActivityPosterPresenter, C1069070dok c1069070dok, C1092190eQ2 c1092190eQ2, ShareQrcodeConfig shareQrcodeConfig, EcomActivityPosterTemplateView ecomActivityPosterTemplateView, int i) {
        super(0);
        this.$t = i;
        this.l3 = sharePackage;
        this.l5 = ecomActivityPosterPresenter;
        this.l2 = c1069070dok;
        this.l4 = c1092190eQ2;
        this.l0 = shareQrcodeConfig;
        this.l1 = ecomActivityPosterTemplateView;
    }
}

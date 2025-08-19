package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel;

import X.C01Q5;
import X.C022I;
import X.C0XNL;
import X.C1014550cOo;
import X.C1027220cjF;
import X.C1027390cjW;
import X.C1076700e13;
import X.C1092190eQ2;
import X.C11HE;
import X.C20647315k4;
import X.C20652215kr;
import X.C20652415kt;
import X.C20653615l5;
import X.C2255171D8m;
import X.C550910LcM;
import X.InterfaceC20650615kb;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodsPosterHelper;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivityQrTemplateView;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class EcomActivityQrTemplateView extends BulletContainerView implements JsEventSubscriber {
    public static final /* synthetic */ int h = 0;
    public boolean a;
    public Function0<Unit> b;
    public SharePackage c;
    public ShareQrcodeConfig d;
    public Function0<Unit> e;
    public Function0<Unit> f;
    public final Lazy g;

    public final Function0<Unit> getCloseCallBack() {
        return this.e;
    }

    public final Function0<Unit> getPosterImageLoadFinishCallBack() {
        return this.f;
    }

    private final C1014550cOo getBulletLifeDelegate() {
        return (C1014550cOo) this.g.getValue();
    }

    public final ViewGroup getQrViewWithoutBackGround() {
        View viewRealView;
        View viewFindViewByIdSelector;
        ViewGroup viewGroup;
        LynxView lynxView;
        View viewRealView2;
        View viewFindViewByIdSelector2;
        LynxView lynxView2;
        if (!C20652415kt.LIZ()) {
            IKitViewService kitView = getKitView();
            if (kitView != null) {
                viewRealView2 = kitView.realView();
            } else {
                viewRealView2 = null;
            }
            if ((viewRealView2 instanceof LynxView) && (lynxView2 = (LynxView) viewRealView2) != null) {
                viewFindViewByIdSelector2 = lynxView2.findViewByIdSelector("ecom_activity_qr_view");
            } else {
                viewFindViewByIdSelector2 = null;
            }
            if (!(viewFindViewByIdSelector2 instanceof ViewGroup)) {
                return null;
            }
            return (ViewGroup) viewFindViewByIdSelector2;
        }
        IKitViewService kitView2 = getKitView();
        if (kitView2 != null) {
            viewRealView = kitView2.realView();
        } else {
            viewRealView = null;
        }
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
            viewFindViewByIdSelector = lynxView.findViewByIdSelector("ecom_activity_qr_view");
        } else {
            viewFindViewByIdSelector = null;
        }
        if (!(viewFindViewByIdSelector instanceof ViewGroup) || (viewGroup = (ViewGroup) viewFindViewByIdSelector) == null) {
            return null;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d074f, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate;
        int height = viewGroup.getHeight();
        int width = viewGroup.getWidth();
        Bitmap bitmapLIZ = C550910LcM.LIZ(viewGroup);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.u_z_res_0x7f0a8ba2);
        if (imageView != null) {
            imageView.setImageBitmap(bitmapLIZ);
        }
        viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(height, 1073741824));
        viewGroup2.layout(0, 0, viewGroup2.getMeasuredWidth(), viewGroup2.getMeasuredHeight());
        return viewGroup2;
    }

    public final void setCloseCallBack(Function0<Unit> function0) {
        this.e = function0;
    }

    public final void setPosterImageLoadFinishCallBack(Function0<Unit> function0) {
        this.f = function0;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.anc.sha.jsb4.EcomActivityQrTemplateView", "com_ss_android_ugc_aweme_commerce_sdk_anchorv3_share_jsbpanel_EcomActivityQrTemplateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final ViewGroup LJJI(SharePackage sharePackage) {
        View viewRealView;
        View viewFindViewByIdSelector;
        ViewGroup viewGroup;
        View viewRealView2;
        View viewFindViewByIdSelector2;
        ViewGroup viewGroup2;
        LynxView lynxView;
        LynxView lynxView2;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ViewGroup viewGroup3 = null;
        if (this.a && this.a) {
            if (sharePackage.getExtras().getBoolean("poster_with_background")) {
                String string = sharePackage.getExtras().getString("poster_background_color");
                if (string == null) {
                    string = "";
                }
                IKitViewService kitView = getKitView();
                if (kitView != null) {
                    viewRealView = kitView.realView();
                } else {
                    viewRealView = null;
                }
                if ((viewRealView instanceof LynxView) && (lynxView2 = (LynxView) viewRealView) != null) {
                    viewFindViewByIdSelector = lynxView2.findViewByIdSelector("ecom_activity_qr_view");
                } else {
                    viewFindViewByIdSelector = null;
                }
                if (viewFindViewByIdSelector instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewFindViewByIdSelector;
                } else {
                    viewGroup = null;
                }
                IKitViewService kitView2 = getKitView();
                if (kitView2 != null) {
                    viewRealView2 = kitView2.realView();
                } else {
                    viewRealView2 = null;
                }
                if ((viewRealView2 instanceof LynxView) && (lynxView = (LynxView) viewRealView2) != null) {
                    viewFindViewByIdSelector2 = lynxView.findViewByIdSelector("ecom_activity_qr_logo_view");
                } else {
                    viewFindViewByIdSelector2 = null;
                }
                if (viewFindViewByIdSelector2 instanceof ViewGroup) {
                    viewGroup2 = (ViewGroup) viewFindViewByIdSelector2;
                } else {
                    viewGroup2 = null;
                }
                if (viewGroup != null) {
                    View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0737, (ViewGroup) null);
                    Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                    viewGroup3 = (ViewGroup) viewInflate;
                    Bitmap bitmapLIZ = C550910LcM.LIZ(viewGroup);
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.u_z_res_0x7f0a8ba2);
                    if (imageView != null) {
                        imageView.setImageBitmap(bitmapLIZ);
                    }
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.b_o);
                    if (textView != null) {
                        textView.setText(C20653615l5.LIZIZ());
                    }
                    int height = viewGroup.getHeight();
                    if (C1027390cjW.LIZ(string)) {
                        viewGroup3.setBackgroundColor(C01Q5.LIZ(string));
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.p5w);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(0);
                        }
                    } else if (viewGroup2 != null) {
                        Bitmap bitmapLIZ2 = C550910LcM.LIZ(viewGroup2);
                        if (bitmapLIZ2 != null) {
                            FamiliarToolsToolsServiceImpl.LJIIIZ().LJFF();
                            float[] fArr = new float[3];
                            Color.colorToHSV(C2255171D8m.LIZ.LJFF(bitmapLIZ2), fArr);
                            C20647315k4.LIZ(fArr);
                            viewGroup3.setBackgroundColor(Color.HSVToColor(fArr));
                        }
                    } else {
                        viewGroup3.setBackgroundColor(-1);
                    }
                    Context context = viewGroup3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    float fDip2Px = UIUtils.dip2Px(context, 164.0f) + height;
                    Context context2 = viewGroup3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    viewGroup3.measure(View.MeasureSpec.makeMeasureSpec((int) UIUtils.dip2Px(context2, 375.0f), 1073741824), View.MeasureSpec.makeMeasureSpec((int) fDip2Px, 1073741824));
                    viewGroup3.layout(0, 0, viewGroup3.getMeasuredWidth(), viewGroup3.getMeasuredHeight());
                }
            } else {
                return getQrViewWithoutBackGround();
            }
        }
        return viewGroup3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        String eventName = jsEvent.getEventName();
        switch (eventName.hashCode()) {
            case -1794127233:
                if (eventName.equals("ecomActivityShareQRImageLoadFinish")) {
                    if (this.a) {
                        EventCenter.unregisterJsEventSubscriber("ecomActivityShareQRImageLoadFinish", this);
                    }
                    this.a = true;
                    Function0<Unit> function02 = this.b;
                    if (function02 != null) {
                        function02.invoke();
                        break;
                    }
                }
                break;
            case 312502627:
                if (eventName.equals("ecomActivityShareQRClose") && (function0 = this.e) != null) {
                    function0.invoke();
                    break;
                }
                break;
            case 979647342:
                if (eventName.equals("ecomActivityShareQRImageDownload")) {
                    SharePackage sharePackage = this.c;
                    final ShareQrcodeConfig shareQrcodeConfig = this.d;
                    if (sharePackage != null && shareQrcodeConfig != null) {
                        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType(), "qr_code_download", "qr_code", null, null);
                        C1092190eQ2 c1092190eQ2 = new C1092190eQ2();
                        c1092190eQ2.LIZ = 0;
                        if (this.a) {
                            GoodsPosterHelper.LIZIZ(this.e, c1092190eQ2, shareQrcodeConfig, LJJI(sharePackage), new ALambdaS926S0100000_42(this, 168));
                            break;
                        } else {
                            String shareScene = null;
                            if (!C20652215kr.LIZ()) {
                                if (C20652215kr.LIZIZ()) {
                                    QrCodeMessage qrCodeMessage = shareQrcodeConfig.LIZJ;
                                    if (qrCodeMessage instanceof QrCodeMessageV2) {
                                        int i = shareQrcodeConfig.LIZIZ;
                                        String objectId = qrCodeMessage.getObjectId();
                                        QrCodeMessageV2 qrCodeMessageV2 = (QrCodeMessageV2) qrCodeMessage;
                                        String strLIZIZ = C022I.LIZIZ(qrCodeMessageV2.getMetaParams());
                                        int qrCodeType = qrCodeMessageV2.getQrCodeType();
                                        HashMap<String, String> activityInfo = qrCodeMessageV2.getActivityInfo();
                                        String shareScene2 = qrCodeMessageV2.getShareScene();
                                        if (shareScene2 != null && shareScene2.length() != 0) {
                                            shareScene = qrCodeMessageV2.getShareScene();
                                        }
                                        C1076700e13.LIZ(i, objectId, strLIZIZ, qrCodeType, activityInfo, shareScene, new ALambdaS979S0100000_42(this, 27));
                                        break;
                                    }
                                } else {
                                    GoodsPosterHelper.LIZJ(shareQrcodeConfig, new InterfaceC20650615kb() { // from class: X.15kR
                                        @Override // X.InterfaceC20650615kb
                                        public final void onFailed() {
                                            C20648215kD.LIZIZ(shareQrcodeConfig.LJIIL, "share_qr_code_request_qr_info", null, 6);
                                        }

                                        @Override // X.InterfaceC20650615kb
                                        public final void LIZ(QRCodeInfo qrCodeInfo) {
                                            String str;
                                            List<String> urlList;
                                            Intrinsics.checkNotNullParameter(qrCodeInfo, "qrCodeInfo");
                                            EcomActivityQrTemplateView ecomActivityQrTemplateView = this.LIZ;
                                            UrlModel urlModelLJJLJ = qrCodeInfo.LJJLJ();
                                            if (urlModelLJJLJ != null && (urlList = urlModelLJJLJ.getUrlList()) != null) {
                                                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                                            } else {
                                                str = null;
                                            }
                                            ecomActivityQrTemplateView.LJJIFFI(str, "");
                                        }
                                    });
                                    break;
                                }
                            } else {
                                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new EcomActivityQrTemplateView$onReceiveJsEvent$1$2(shareQrcodeConfig, this, null), 2, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1397006346:
                eventName.equals("ecomActivityShareQRImageLoadFail");
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EcomActivityQrTemplateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJJIFFI(String str, String str2) {
        IKitViewService kitView = getKitView();
        if (kitView != null) {
            JSONObject jSONObject = new JSONObject();
            if (C1027390cjW.LIZ(str)) {
                jSONObject.put("qr_code", str);
            }
            if (C1027390cjW.LIZ(str2)) {
                jSONObject.put("qr_code", str2);
            }
            kitView.sendEvent("ecomActivityShareUpdateQRCode", jSONObject);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcomActivityQrTemplateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS321S0000000_23.get$arr$(410));
    }

    public final void LJJ(SharePackage params, C11HE shareGoodsLynxData, ShareQrcodeConfig config) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(shareGoodsLynxData, "shareGoodsLynxData");
        Intrinsics.checkNotNullParameter(config, "config");
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        String str = shareGoodsLynxData.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
        String str3 = shareGoodsLynxData.LIZIZ;
        if (str3 != null) {
            str2 = str3;
        }
        contextProviderFactory.registerHolder(LynxInitDataWrapper.class, companion.fromString(str2));
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        loadUri(uri, null, contextProviderFactory, getBulletLifeDelegate());
        this.c = params;
        this.d = config;
        EventCenter.registerJsEventSubscriber("ecomActivityShareQRClose", this);
        EventCenter.registerJsEventSubscriber("ecomActivityShareQRImageDownload", this);
        EventCenter.registerJsEventSubscriber("ecomActivityShareQRImageLoadFail", this);
        EventCenter.registerJsEventSubscriber("ecomActivityShareQRImageLoadFinish", this);
    }
}

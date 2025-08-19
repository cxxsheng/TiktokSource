package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel;

import X.C0XNL;
import X.C1014540cOn;
import X.C1027390cjW;
import X.C11HE;
import X.C20652415kt;
import X.C550910LcM;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class EcomActivityPosterTemplateView extends BulletContainerView implements JsEventSubscriber {
    public Function0<Unit> a;
    public Function0<Unit> b;
    public Function0<Unit> c;
    public Function0<Unit> d;
    public final Lazy e;

    public final Function0<Unit> getCloseCallBack() {
        return this.a;
    }

    public final Function0<Unit> getDownloadQrCallBack() {
        return this.b;
    }

    public final Function0<Unit> getPosterImageLoadFinishCallBack() {
        return this.d;
    }

    public final Function0<Unit> getQrRenderFinishCallBack() {
        return this.c;
    }

    private final C1014540cOn getBulletLifeDelegate() {
        return (C1014540cOn) this.e.getValue();
    }

    public final ViewGroup getQrView() {
        View viewRealView;
        View viewFindViewByIdSelector;
        LynxView lynxView;
        IKitViewService kitView = getKitView();
        if (kitView != null) {
            viewRealView = kitView.realView();
        } else {
            viewRealView = null;
        }
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
            viewFindViewByIdSelector = lynxView.findViewByIdSelector("goods_post_qr_view");
        } else {
            viewFindViewByIdSelector = null;
        }
        if (!(viewFindViewByIdSelector instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) viewFindViewByIdSelector;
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
                viewFindViewByIdSelector2 = lynxView2.findViewByIdSelector("ecom_activity_poster_qr_view");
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
            viewFindViewByIdSelector = lynxView.findViewByIdSelector("ecom_activity_poster_qr_view");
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
        this.a = function0;
    }

    public final void setDownloadQrCallBack(Function0<Unit> function0) {
        this.b = function0;
    }

    public final void setPosterImageLoadFinishCallBack(Function0<Unit> function0) {
        this.d = function0;
    }

    public final void setQrRenderFinishCallBack(Function0<Unit> function0) {
        this.c = function0;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.anc.sha.jsb4.EcomActivityPosterTemplateView", "com_ss_android_ugc_aweme_commerce_sdk_anchorv3_share_jsbpanel_EcomActivityPosterTemplateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Function0<Unit> function0;
        Function0<Unit> function02;
        Function0<Unit> function03;
        Function0<Unit> function04;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        String eventName = jsEvent.getEventName();
        switch (eventName.hashCode()) {
            case -1633496169:
                if (eventName.equals("ecomActivitySharePosterClose") && (function04 = this.a) != null) {
                    function04.invoke();
                    break;
                }
                break;
            case -1169818999:
                if (eventName.equals("ecomActivitySharePosterDownload") && (function03 = this.b) != null) {
                    function03.invoke();
                    break;
                }
                break;
            case -261315512:
                if (eventName.equals("ecomActivitySharePosterQRCodeLoadFinish") && (function02 = this.c) != null) {
                    function02.invoke();
                    break;
                }
                break;
            case 1997145011:
                if (eventName.equals("ecomActivitySharePosterImageLoadFinish") && (function0 = this.d) != null) {
                    function0.invoke();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EcomActivityPosterTemplateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void LJJI(EcomActivityPosterTemplateView ecomActivityPosterTemplateView, String str) {
        IKitViewService kitView = ecomActivityPosterTemplateView.getKitView();
        if (kitView != null) {
            JSONObject jSONObject = new JSONObject();
            if (C1027390cjW.LIZ(str)) {
                jSONObject.put("qr_code", str);
            }
            if (C1027390cjW.LIZ("")) {
                jSONObject.put("qrcode_base64", "");
            }
            kitView.sendEvent("ecomActivityPosterShareUpdateQRCode", jSONObject);
        }
    }

    public final void LJJ(SharePackage params, C11HE shareGoodsLynxData) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(shareGoodsLynxData, "shareGoodsLynxData");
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
        EventCenter.registerJsEventSubscriber("ecomActivitySharePosterDownload", this);
        EventCenter.registerJsEventSubscriber("ecomActivitySharePosterImageLoadFail", this);
        EventCenter.registerJsEventSubscriber("ecomActivitySharePosterQRCodeLoadFinish", this);
        EventCenter.registerJsEventSubscriber("ecomActivitySharePosterClose", this);
        EventCenter.registerJsEventSubscriber("ecomActivitySharePosterImageLoadFinish", this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcomActivityPosterTemplateView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS321S0000000_23.get$arr$(409));
    }
}

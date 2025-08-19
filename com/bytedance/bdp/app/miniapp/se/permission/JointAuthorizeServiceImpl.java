package com.bytedance.bdp.app.miniapp.se.permission;

import X.C0JBE;
import X.C0JBK;
import X.C475770IeS;
import X.C475790IeU;
import Y.ACListenerS24S0200000_11;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.netapi.apt.commonBasic.service.AbsJointAuthAppInfoRequester;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.permission.jointauth.JointAuthorizeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class JointAuthorizeServiceImpl extends JointAuthorizeService {
    public static final C0JBK Companion = new Object() { // from class: X.0JBK
    };
    public final Lazy a;
    public final BdpAppContext bdpAppContext;

    @Override // com.tt.miniapp.permission.jointauth.JointAuthorizeService
    public View createJointAuthAppView() {
        Chain<N> map = ((AbsJointAuthAppInfoRequester) this.a.getValue()).LIZIZ().map(new ALambdaS948S0100000_11(this, 169));
        final AnonymousClass2 anonymousClass2 = (AnonymousClass2) new Function2<Flow, Exception, View>() { // from class: com.bytedance.bdp.app.miniapp.se.permission.JointAuthorizeServiceImpl.createJointAuthAppView.2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ View invoke(Flow flow, Exception exc) {
                Exception e = exc;
                Intrinsics.checkNotNullParameter(flow, "$this$catch");
                Intrinsics.checkNotNullParameter(e, "e");
                BdpLogger.e("JointAuthorizeServiceImpl", e);
                return null;
            }
        };
        return (View) map.catchJava(Exception.class, new ICnCall() { // from class: X.0HoX
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = anonymousClass2;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).getOrNull();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JointAuthorizeServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        this.bdpAppContext = bdpAppContext;
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 223));
    }

    @Override // com.tt.miniapp.permission.jointauth.JointAuthorizeService
    public void authorizeJointAuth(boolean z) {
        String str;
        AbsJointAuthAppInfoRequester absJointAuthAppInfoRequester = (AbsJointAuthAppInfoRequester) this.a.getValue();
        if (z) {
            str = "authorize";
        } else {
            str = "unAuthorize";
        }
        absJointAuthAppInfoRequester.LIZ(new C475770IeS(new C475790IeU(str))).start();
    }

    public final void initAppType(View view, C0JBE c0jbe) {
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nva)).setText(c0jbe.LJI);
    }

    public final void initCreditCode(View view, C0JBE c0jbe) {
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nvc)).setText(c0jbe.LJFF);
    }

    public final void initJointAuthView(View view, C0JBE c0jbe) {
        BdpPool.postMain(new ALambdaS285S0300000_11(this, view, c0jbe, 9));
    }

    public final void initPermission(View view, C0JBE c0jbe) {
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nvh)).setText(c0jbe.LIZJ);
    }

    public final void initSubject(View view, C0JBE c0jbe) {
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nvj)).setText(c0jbe.LIZLLL);
    }

    public final void initSubjectType(View view, C0JBE c0jbe) {
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nvl)).setText(c0jbe.LJ);
    }

    public final void initLicense(View view, C0JBE c0jbe) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nvf), new ACListenerS24S0200000_11(this, c0jbe, 1));
    }

    public final void initAppName(View view, C0JBE c0jbe) {
        BdpLoadImageOptions bdpLoadImageOptions;
        final RoundedImageView roundedImageView = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nu_);
        if (!StringsKt__StringsKt.isBlank(c0jbe.LIZIZ)) {
            bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(c0jbe.LIZIZ));
        } else {
            bdpLoadImageOptions = new BdpLoadImageOptions(R.drawable.__res_0x7f0809ac);
        }
        bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0JBJ
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onSuccess() {
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onFail(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                roundedImageView.setBackgroundResource(R.drawable.__res_0x7f0809ac);
            }
        });
        bdpLoadImageOptions.into(roundedImageView);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.bdpAppContext.getApplicationContext(), bdpLoadImageOptions);
        roundedImageView.setCornerRadius(DensityUtil.dip2px(this.bdpAppContext.getApplicationContext(), 4.0f));
        roundedImageView.setIsInnerStrokes(true);
        roundedImageView.setBorderColor(ResUtils.getColor(R.color.__res_0x7f060442));
        roundedImageView.setBorderWidth(UIUtils.dip2Px(this.bdpAppContext.getApplicationContext(), 0.5f));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nu__res_0x7f0a5cd0)).setText(c0jbe.LIZ);
    }
}

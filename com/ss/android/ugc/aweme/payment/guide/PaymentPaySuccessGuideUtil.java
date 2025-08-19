package com.ss.android.ugc.aweme.payment.guide;

import X.C098S;
import X.C1460105gq;
import X.C1460305gs;
import X.C1697090u9g;
import X.DialogInterfaceOnShowListenerC1460205gr;
import X.InterfaceC21314718Ms;
import Y.ACListenerS0S1300000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.PaidPagSchemaSetting;
import com.ss.android.ugc.aweme.exp.PaidPageRecommendExp;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.payment.guide.PaymentPaySuccessGuideUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS84S1200000_2;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public final class PaymentPaySuccessGuideUtil {
    public static final PaymentPaySuccessGuideUtil LIZ = new PaymentPaySuccessGuideUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(BalanceExecutionNormalLow.ID));
    public static long LIZJ;

    public static void LIZ(Context context, String str, C1460105gq c1460105gq) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("tabIndex", String.valueOf(c1460105gq.LIZ));
        if (c1460105gq.LIZ == 0) {
            linkedHashMap.put("videoType", String.valueOf(c1460105gq.LIZIZ));
        } else {
            linkedHashMap.put("liveType", String.valueOf(c1460105gq.LIZIZ));
        }
        String strAppendQueryParameter = CJSchemaExtensionKt.appendQueryParameter((String) PaidPagSchemaSetting.LIZ.getValue(), linkedHashMap);
        if (str == null) {
            str = "";
        }
        SmartRouter.buildRoute(context, C1697090u9g.LJJI(strAppendQueryParameter, str, null, 60)).open();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41, types: [T, com.bytedance.dux.panel.DuxBasicPanel, com.bytedance.dux.panel.DuxBasicPanelFragment] */
    public static void LIZIZ(final Activity context, Fragment fragment, String str, C1460105gq param) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(param, "param");
        if (!PaidPageRecommendExp.LIZ() || System.currentTimeMillis() - LIZJ < 5000) {
            return;
        }
        LIZJ = System.currentTimeMillis();
        if (param.LIZ != 1 && !((Keva) LIZIZ.getValue()).getBoolean("payment_pay_success_guide_show", false)) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(context, 0);
            DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(context, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
            duxInfoPanelDoubleBtnActionView.configLeftBtn("我知道了", new ACListenerS40S0100000_2(objectRef, 3330));
            duxInfoPanelDoubleBtnActionView.configRightBtn("去看看", new ACListenerS0S1300000_2(objectRef, str, context, param, 7));
            duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
            duxInfoPanelView.H1(-1, UtilityKotlinExtentionsKt.getDpInt(195));
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load("https://p3.douyinpic.com/aweme-client-static-resource/pay_success_guide_head.webp~tplv-obj.image");
            lightenImageRequestBuilderLoad.intoImageView(duxInfoPanelView.getTopBannerView());
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.display();
            duxInfoPanelView.setTitleTextSpec(DuxTextView.TextSpec.H3);
            duxInfoPanelView.setTitle("购买成功，可在「已付费内容」查看");
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxInfoPanelView, R.id.tv_title);
            if (textView != null) {
                textView.setTypeface(Typeface.DEFAULT);
                TextPaint paint = textView.getPaint();
                if (paint != null) {
                    paint.setFakeBoldText(true);
                }
            }
            duxInfoPanelView.setDescTextSpec(DuxTextView.TextSpec.P1);
            duxInfoPanelView.setDesc("我的 > 查看更多 > 已付费内容");
            builder.content(duxInfoPanelView);
            builder.LJIIIZ = true;
            builder.maxPanelHeight(DuxUnitExtensionKt.LIZIZ(context));
            DialogInterfaceOnShowListenerC1460205gr listener = new DialogInterface.OnShowListener() { // from class: X.05gr
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    PaymentPaySuccessGuideUtil.LIZ.getClass();
                    ((Keva) PaymentPaySuccessGuideUtil.LIZIZ.getValue()).storeBoolean("payment_pay_success_guide_show", true);
                }
            };
            builder.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            builder.LJIIZILJ = listener;
            builder.allowHeaderFloating(true);
            Boolean boolValueOf = null;
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(context, null, null, false, false, 30, null);
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(objectRef, 3331));
            basicPanelDefaultHeader.switchToBlackIconStyle();
            builder.header(basicPanelDefaultHeader);
            ?? Build = builder.build();
            objectRef.element = Build;
            if (Build != 0) {
                Build.setAutoSwitchDayNight(false);
            }
            if (fragment.getActivity() != null) {
                FragmentActivity activity = fragment.getActivity();
                Boolean boolValueOf2 = null;
                if (activity != null) {
                    boolValueOf = Boolean.valueOf(activity.isDestroyed());
                }
                if (!C098S.LIZIZ(boolValueOf)) {
                    FragmentActivity activity2 = fragment.getActivity();
                    if (activity2 != null) {
                        boolValueOf2 = Boolean.valueOf(activity2.isFinishing());
                    }
                    if (!C098S.LIZIZ(boolValueOf2) && fragment.isAdded() && !fragment.isStateSaved()) {
                        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                        DialogFragment dialogFragment = (DialogFragment) objectRef.element;
                        if (dialogFragment != null) {
                            dialogFragment.show(childFragmentManager, "payment_pay_success_guide");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        DuxPopupNotice.Builder builder2 = new DuxPopupNotice.Builder(context, new NoticeBiz() { // from class: X.19Da
        });
        builder2.setLeftTitle("已添加至我的-全部功能");
        builder2.setLeftIcon(R.drawable.__res_0x7f081446);
        builder2.setRightIconAttrs(new ALambdaS885S0100000_1(context, 231));
        builder2.setRightTextAttrs(new ALambdaS886S0100000_2(context, 313));
        builder2.setRightIconAttrs(new ALambdaS885S0100000_1(context, 232));
        builder2.setRightAction(new ALambdaS84S1200000_2(context, str, param, 4));
        if (param.LIZ == 1 && (context instanceof AppCompatActivity)) {
            final ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(builder2, 314);
            ((ComponentActivity) context).addOnConfigurationChangedListener(new C1460305gs(aLambdaS886S0100000_2));
            builder2.setHideCallback(new InterfaceC21314718Ms() { // from class: X.05gt
                @Override // X.InterfaceC21314718Ms
                public final void LIZIZ(DuxPopupNotice duxPopupNotice, DuxPopupNotice.HideReason hideReason) {
                    C1460505gu.LIZ(duxPopupNotice, hideReason);
                }

                @Override // X.InterfaceC21314718Ms
                public final void LIZ(DuxPopupNotice obj, DuxPopupNotice.HideReason reason) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    ((ComponentActivity) context).removeOnConfigurationChangedListener(new C1460305gs(aLambdaS886S0100000_2));
                }
            });
        }
        builder2.build().show();
    }
}

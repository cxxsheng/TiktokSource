package com.bytedance.android.shopping.anchorv4.voavhs.base.extensions;

import O.O;
import X.C283880Axj;
import X.C283890Axk;
import X.C283950Axq;
import X.C321010CbQ;
import X.C337140D3l;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.core.anchorv3.PdpMessageOpt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.LocalImage;
import com.bytedance.android.shopping.anchorv4.monitor.ImageMonitorMeta;
import com.bytedance.android.shopping.widget.legacy.SquareImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class ImageExtensionsKt {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final Integer LIZJ(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -2144318483:
                if (str.equals("resource_top_right_collected_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f08044e);
                }
                return null;
            case -2131813601:
                if (str.equals("resource_bottom_shop_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f0852b9);
                }
                return null;
            case -1751467858:
                if (str.equals("resource_top_right_collected_dark_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f08044e);
                }
                return null;
            case -1630338283:
                if (str.equals("resource_top_right_report_dark_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f080453);
                }
                return null;
            case -1585286106:
                if (str.equals("base_info_collected")) {
                    return Integer.valueOf(R.drawable.__res_0x7f080426);
                }
                return null;
            case -1580330359:
                if (str.equals("resource_top_right_search_dark_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f080455);
                }
                return null;
            case -682479060:
                if (str.equals("resource_top_right_collect_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f08044c);
                }
                return null;
            case -600531641:
                if (str.equals("base_info_collect")) {
                    return Integer.valueOf(R.drawable.__res_0x7f080425);
                }
                return null;
            case -554116059:
                if (str.equals("resource_top_right_more_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f080451);
                }
                return null;
            case -319943923:
                if (str.equals("resource_bottom_shop_red_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f0852ba);
                }
                return null;
            case -96784230:
                if (str.equals("base_info_like")) {
                    return Integer.valueOf(R.drawable.__res_0x7f080427);
                }
                return null;
            case -13307706:
                if (str.equals("resource_top_right_mall_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f08044f);
                }
                return null;
            case 99915258:
                if (str.equals("wire_frame_head_icon_block")) {
                    return Integer.valueOf(R.drawable.__res_0x7f0874b2);
                }
                return null;
            case 179310290:
                if (str.equals("resource_bottom_collected_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f081246);
                }
                return null;
            case 184943925:
                if (str.equals("resource_bottom_cart_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f0852b7);
                }
                return null;
            case 210802440:
                if (str.equals("goods_detail_icon_replay")) {
                    return Integer.valueOf(R.drawable.__res_0x7f081944);
                }
                return null;
            case 645312753:
                if (str.equals("resource_bottom_im_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f0852b8);
                }
                return null;
            case 671405355:
                if (str.equals("nav_btn_collect")) {
                    return Integer.valueOf(R.drawable.__res_0x7f081245);
                }
                return null;
            case 673723253:
                if (str.equals("resource_top_right_mall_dark_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f080450);
                }
                return null;
            case 681413316:
                if (str.equals("resource_top_right_share_dark_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f080457);
                }
                return null;
            case 689620782:
                if (str.equals("add_cart_success_toast_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f0852b6);
                }
                return null;
            case 718129537:
                if (str.equals("resource_top_right_cart_dark_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f08044b);
                }
                return null;
            case 1014078981:
                if (str.equals("resource_top_right_im_dark_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f0852bb);
                }
                return null;
            case 1202642214:
                if (str.equals("resource_top_right_report_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f080454);
                }
                return null;
            case 1228352566:
                if (str.equals("resource_top_right_im_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f0852bc);
                }
                return null;
            case 1294656266:
                if (str.equals("base_info_liked")) {
                    return Integer.valueOf(R.drawable.__res_0x7f080428);
                }
                return null;
            case 1301081916:
                if (str.equals("base_info_share")) {
                    return Integer.valueOf(R.drawable.__res_0x7f080429);
                }
                return null;
            case 1329302390:
                if (str.equals("resource_top_right_more_dark_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f080452);
                }
                return null;
            case 1464834741:
                if (str.equals("resource_bottom_add_to_cart_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f085ac7);
                }
                return null;
            case 1605374478:
                if (str.equals("add_cart_success_toast_swoosh")) {
                    return Integer.valueOf(R.drawable.__res_0x7f080424);
                }
                return null;
            case 1933173199:
                if (str.equals("resource_top_right_collect_dark_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f08044d);
                }
                return null;
            case 2137785367:
                if (str.equals("resource_top_right_share_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f080456);
                }
                return null;
            case 2140455738:
                if (str.equals("resource_top_right_cart_icon")) {
                    return Integer.valueOf(R.drawable.__res_0x7f08044a);
                }
                return null;
            default:
                return null;
        }
    }

    public static final Drawable LIZIZ(LocalImage localImage, Context context) {
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (localImage == null || (numLIZJ = LIZJ(localImage.getName())) == null) {
            return null;
        }
        return PluginResourcesKt.pluginResources(context).getDrawable(numLIZJ.intValue());
    }

    public static final void LJ(final LottieAnimationView lottieAnimationView, ImageModel imageModel) {
        String name;
        String tintColor;
        Object objCreateFailure;
        LocalImage local;
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        ExtensionsKt.LJIIIIZZ(lottieAnimationView, imageModel);
        new StringBuilder();
        Object obj = null;
        if (imageModel != null && (local = imageModel.getLocal()) != null) {
            name = local.getName();
        } else {
            name = null;
        }
        lottieAnimationView.setAnimation(O.C(name, ".json"));
        lottieAnimationView.setRepeatMode(1);
        lottieAnimationView.setRepeatCount(-1);
        TimonTransmit.android_view_View_post(lottieAnimationView, new Runnable() { // from class: X.0CgB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                lottieAnimationView.playAnimation();
            }
        });
        if (imageModel != null && (tintColor = imageModel.getTintColor()) != null) {
            try {
                objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(tintColor));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.ba.ext5.ImageExtensionsKt", "bindLottie", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Integer num = (Integer) obj;
            if (num != null) {
                lottieAnimationView.setColorFilter(num.intValue());
            }
        }
    }

    public static final View LJFF(ImageModel imageModel, Context context, final String str) {
        String name;
        Intrinsics.checkNotNullParameter(imageModel, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        LocalImage local = imageModel.getLocal();
        if (local != null) {
            name = local.getName();
        } else {
            name = null;
        }
        final boolean z = false;
        if (!Intrinsics.areEqual(name, "goods_detail_living_lottie") && !Intrinsics.areEqual(name, "goods_detail_living_lottie_white_BG")) {
            if (PdpMessageOpt.LIZIZ() && imageModel.getRemote() != null) {
                z = true;
            }
            SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
            ImageMonitorMeta imageMonitorMeta = imageModel.getImageMonitorMeta();
            if (imageMonitorMeta != null) {
                com.bytedance.android.ec.core.imagex.ImageExtensionsKt.LJJIIZ(simpleDraweeView, C321010CbQ.LIZ(imageMonitorMeta));
            }
            LIZLLL(simpleDraweeView, imageModel, new Function1<DraweeController, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ImageExtensionsKt$obtainDisplayView$2$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DraweeController draweeController) {
                    DraweeController it = draweeController;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (z) {
                        boolean z2 = PdpMessageOpt.LIZ;
                        PdpMessageOpt.LIZ(it, str);
                    }
                    return Unit.INSTANCE;
                }
            });
            return simpleDraweeView;
        }
        LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        LJ(lottieAnimationView, imageModel);
        return lottieAnimationView;
    }

    public static final void LIZLLL(SimpleDraweeView simpleDraweeView, ImageModel imageModel, Function1<? super DraweeController, Unit> function1) {
        String name;
        Integer numLIZJ;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(simpleDraweeView, "<this>");
        simpleDraweeView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
        if (C337140D3l.LIZIZ()) {
            simpleDraweeView.getHierarchy().setFadeDuration(0);
        }
        ExtensionsKt.LJIIIIZZ(simpleDraweeView, imageModel);
        if (imageModel != null) {
            if (imageModel.getRemote() != null) {
                if (C337140D3l.LIZIZ()) {
                    com.bytedance.android.ec.core.imagex.ImageExtensionsKt.LJIILLIIL(simpleDraweeView, imageModel.getRemote(), null, null, null, null, null, null, null, true, null, function1, null, null);
                } else {
                    ECLiveImageUtils.bindImageToTargetSize(simpleDraweeView, imageModel.getRemote(), true, function1);
                }
            } else if (imageModel != null) {
                if (imageModel.getLocal() != null) {
                    LocalImage local = imageModel.getLocal();
                    if (local != null && (name = local.getName()) != null && (numLIZJ = LIZJ(name)) != null) {
                        simpleDraweeView.setActualImageResource(numLIZJ.intValue());
                    }
                } else if (imageModel != null) {
                }
            }
            String tintColor = imageModel.getTintColor();
            if (tintColor != null) {
                try {
                    objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(tintColor));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.ba.ext5.ImageExtensionsKt", "biim", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Integer num = (Integer) objCreateFailure;
                if (num != null) {
                    simpleDraweeView.setColorFilter(num.intValue());
                }
            }
            Float.valueOf(imageModel.getRoundCorner()).floatValue();
        }
        LJI(simpleDraweeView, imageModel, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJI(com.facebook.drawee.view.SimpleDraweeView r5, com.bytedance.android.shopping.anchorv4.dto.base.ImageModel r6, com.bytedance.android.shopping.anchorv4.dto.base.Border r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.facebook.drawee.generic.RoundingParams r2 = new com.facebook.drawee.generic.RoundingParams
            r2.<init>()
            if (r6 == 0) goto L85
            int r0 = r6.getRoundCorner()
            float r0 = (float) r0
        L11:
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            int r0 = X.C357840Dtj.LIZIZ(r0)
            float r0 = (float) r0
            r2.setCornersRadius(r0)
            r4 = 0
            if (r6 == 0) goto L81
            com.bytedance.android.shopping.anchorv4.dto.base.Border r0 = r6.getBorder()
            if (r0 == 0) goto L81
            java.lang.String r1 = r0.getBorderColor()
        L2a:
            com.bytedance.android.shopping.anchorv4.dto.base.Border r0 = r6.getBorder()
            if (r0 == 0) goto L40
            int r0 = r0.getBorderWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = X.C357840Dtj.LIZIZ(r0)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L40:
            r3 = 0
            if (r1 == 0) goto L51
            if (r4 == 0) goto L51
            int r0 = r4.intValue()
            int r1 = X.C04WG.LIZ(r3, r1)
            float r0 = (float) r0
            r2.setBorder(r1, r0)
        L51:
            if (r7 == 0) goto L77
            java.lang.String r1 = r7.getBorderColor()
            int r0 = r7.getBorderWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = X.C357840Dtj.LIZIZ(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L77
            if (r0 == 0) goto L77
            int r0 = r0.intValue()
            int r1 = X.C04WG.LIZ(r3, r1)
            float r0 = (float) r0
            r2.setBorder(r1, r0)
        L77:
            com.facebook.drawee.interfaces.DraweeHierarchy r0 = r5.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r0 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r0
            r0.setRoundingParams(r2)
            return
        L81:
            r1 = r4
            if (r6 == 0) goto L40
            goto L2a
        L85:
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ImageExtensionsKt.LJI(com.facebook.drawee.view.SimpleDraweeView, com.bytedance.android.shopping.anchorv4.dto.base.ImageModel, com.bytedance.android.shopping.anchorv4.dto.base.Border):void");
    }

    public static final void LIZ(SquareImageView squareImageView, String uri, Integer num, Integer num2) {
        C283890Axk c283890Axk;
        IdentitySubscriber identitySubscriber;
        Intrinsics.checkNotNullParameter(squareImageView, "<this>");
        if (uri != null && uri.length() != 0 && num != null && num.intValue() != 0 && num2 != null && num2.intValue() != 0) {
            C283950Axq c283950Axq = C283950Axq.LIZIZ;
            Object context = squareImageView.getContext();
            LifecycleOwner lifecycleOwner = null;
            if ((context instanceof IdentitySubscriber) && (identitySubscriber = (IdentitySubscriber) context) != null) {
                lifecycleOwner = identitySubscriber.getLifecycleOwner();
            }
            C283880Axj c283880AxjLIZ = c283950Axq.LIZ(lifecycleOwner);
            if (c283880AxjLIZ != null && (c283890Axk = c283880AxjLIZ.LIZJ) != null) {
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                Intrinsics.checkNotNullParameter(uri, "uri");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uri);
                sb.append('_');
                sb.append(iIntValue);
                sb.append('_');
                sb.append(iIntValue2);
                c283890Axk.LIZ(squareImageView, StringBuilderCache.release(sb));
            }
        }
    }
}

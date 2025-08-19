package com.ss.android.ugc.aweme.homepage.popview.dialog.bottom;

import X.AbstractC2243161CkB;
import X.C19864012h1;
import X.C2243251CkK;
import X.C299240BhP;
import X.InterfaceC2243381CkX;
import X.InterfaceC677120QaR;
import Y.ACListenerS17S0300000_16;
import Y.ACListenerS29S0200000_16;
import Y.ACListenerS3S0500000_16;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.infopanel.action.IDuxInfoPanelActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewCloseIconStyle;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public final class BottomPopViewBuilder extends AbstractC2243161CkB {
    public static final int LJIJJLI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LJIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 180, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v1, types: [android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r14v2, types: [android.graphics.drawable.Drawable, java.lang.Boolean, java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r16v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v1, types: [kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r20v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r21v0, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r22v0, types: [android.content.DialogInterface$OnDismissListener] */
    /* JADX WARN: Type inference failed for: r23v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r24v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r25v0, types: [android.content.DialogInterface$OnCancelListener] */
    /* JADX WARN: Type inference failed for: r26v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.content.DialogInterface$OnShowListener] */
    /* JADX WARN: Type inference failed for: r29v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r31v0, types: [kotlin.jvm.internal.DefaultConstructorMarker] */
    public final InterfaceC2243381CkX LJIIJJI(Context context) {
        IDuxInfoPanelActionView duxInfoPanelSingleBtnActionView;
        String str;
        InterfaceC677120QaR interfaceC677120QaR;
        PopViewClickType popViewClickType;
        BasicPanelDefaultHeader basicPanelDefaultHeader;
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 0;
        if (this.LJFF) {
            if (this.LJIIJ) {
                duxInfoPanelSingleBtnActionView = new DuxInfoPanelDoubleBtnActionView(context, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
            } else {
                duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(context, DuxInfoPanelSingleBtnActionView.Style.PRIMARY);
            }
        } else {
            duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(context, DuxInfoPanelSingleBtnActionView.Style.SECONDARY);
        }
        DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(context, 0);
        duxInfoPanelView.setTitle(this.LIZ);
        duxInfoPanelView.setDesc(this.LJ);
        BasicPanelHeader basicPanelHeader = null;
        duxInfoPanelView.setBottomActionView(duxInfoPanelSingleBtnActionView, true);
        int i2 = C2243251CkK.LIZIZ[this.LIZLLL.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        final ImageView topImgView = duxInfoPanelView.getTopImgView();
                        int i3 = LJIL;
                        UtilsKt.LJII(i3, i3 / 2, topImgView);
                        LightenImageRequestBuilder lightenImageRequestBuilderLJIIIZ = LJIIIZ();
                        if (lightenImageRequestBuilderLJIIIZ != null) {
                            lightenImageRequestBuilderLJIIIZ.intoImageView(topImgView);
                            i = 0;
                            basicPanelHeader = null;
                            lightenImageRequestBuilderLJIIIZ.LJIIZILJ = C299240BhP.LIZLLL(0, 219551779, null, null, null, null, null);
                            lightenImageRequestBuilderLJIIIZ.actualImageScaleType(ScaleType.FIT_CENTER);
                            lightenImageRequestBuilderLJIIIZ.callerId("dynamic_pop_view");
                            lightenImageRequestBuilderLJIIIZ.display(new DummyImageDisplayListener() { // from class: X.1CkF
                                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                                }

                                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                                public final void onFailed(Uri uri, View view, Throwable th) {
                                    Function0<Unit> function0 = this.LIZIZ.LJIJJ;
                                    if (function0 != null) {
                                        function0.invoke();
                                    }
                                    topImgView.setImageDrawable(C299240BhP.LIZLLL(0, 219551779, null, null, null, null, null));
                                }
                            });
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    final ImageView topBannerView = duxInfoPanelView.getTopBannerView();
                    int screenWidth = ScreenUtils.getScreenWidth(duxInfoPanelView.getContext()) / 2;
                    ViewGroup.LayoutParams layoutParams = topBannerView.getLayoutParams();
                    layoutParams.width = -1;
                    layoutParams.height = screenWidth;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topBannerView, layoutParams);
                    LightenImageRequestBuilder lightenImageRequestBuilderLJIIIZ2 = LJIIIZ();
                    if (lightenImageRequestBuilderLJIIIZ2 != null) {
                        lightenImageRequestBuilderLJIIIZ2.intoImageView(topBannerView);
                        lightenImageRequestBuilderLJIIIZ2.LJIIZILJ = new ColorDrawable(219551779);
                        lightenImageRequestBuilderLJIIIZ2.actualImageScaleType(ScaleType.FIT_CENTER);
                        lightenImageRequestBuilderLJIIIZ2.callerId("dynamic_pop_view");
                        lightenImageRequestBuilderLJIIIZ2.display(new DummyImageDisplayListener() { // from class: X.1CkG
                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onFailed(Uri uri, View view, Throwable th) {
                                Function0<Unit> function0 = this.LIZIZ.LJIJJ;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                topBannerView.setImageDrawable(new ColorDrawable(219551779));
                            }
                        });
                    }
                }
            } else {
                final ImageView topImgView2 = duxInfoPanelView.getTopImgView();
                int i4 = LJIJJLI;
                UtilsKt.LJII(i4, i4, topImgView2);
                LightenImageRequestBuilder lightenImageRequestBuilderLJIIIZ3 = LJIIIZ();
                if (lightenImageRequestBuilderLJIIIZ3 != null) {
                    lightenImageRequestBuilderLJIIIZ3.intoImageView(topImgView2);
                    i = 0;
                    basicPanelHeader = null;
                    lightenImageRequestBuilderLJIIIZ3.LJIIZILJ = C299240BhP.LIZLLL(0, 219551779, null, null, null, null, null);
                    lightenImageRequestBuilderLJIIIZ3.actualImageScaleType(ScaleType.FIT_CENTER);
                    lightenImageRequestBuilderLJIIIZ3.callerId("dynamic_pop_view");
                    lightenImageRequestBuilderLJIIIZ3.display(new DummyImageDisplayListener() { // from class: X.1CkE
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri, View view, Throwable th) {
                            Function0<Unit> function0 = this.LIZIZ.LJIJJ;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            topImgView2.setImageDrawable(C299240BhP.LIZLLL(0, 219551779, null, null, null, null, null));
                        }
                    });
                }
            }
        }
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(i, i, i, basicPanelHeader, basicPanelHeader, i, i, i, basicPanelHeader, i, basicPanelHeader, basicPanelHeader, i, i, basicPanelHeader, i, i, basicPanelHeader, i, 524287, basicPanelHeader);
        ?? r13 = basicPanelHeader;
        ?? r18 = basicPanelHeader;
        ?? r14 = basicPanelHeader;
        BasicPanelDefaultHeader basicPanelDefaultHeader2 = new BasicPanelDefaultHeader(context, r13, r14, false, false, 30, r18);
        BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader2, "", r14, r14, 6, r14);
        int i5 = C2243251CkK.LIZ[this.LJIILLIIL.ordinal()];
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 == 3) {
                    basicPanelDefaultHeader2.LJII.setVisibility(8);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                basicPanelDefaultHeader2.LJIIIIZZ(Integer.valueOf(R.color.ConstTextInverse), Integer.valueOf(R.color.__res_0x7f060084), true);
            }
        } else {
            basicPanelDefaultHeader2.LJIIIIZZ(Integer.valueOf(R.color.TextReverse), Integer.valueOf(R.color.__res_0x7f060098), true);
        }
        basicPanelDefaultHeader2.setForceSupportSwipeToClose(this.LJIIZILJ);
        builder.header(basicPanelDefaultHeader2);
        builder.content(duxInfoPanelView);
        builder.LIZJ = false;
        builder.LJIILL = true;
        builder.allowHeaderFloating(true);
        DuxBasicPanel duxBasicPanelBuild = builder.build();
        C19864012h1 c19864012h1 = new C19864012h1(duxBasicPanelBuild);
        if (duxInfoPanelSingleBtnActionView instanceof DuxInfoPanelDoubleBtnActionView) {
            DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = (DuxInfoPanelDoubleBtnActionView) duxInfoPanelSingleBtnActionView;
            duxInfoPanelDoubleBtnActionView.configRightBtn(this.LJI, new ACListenerS17S0300000_16(c19864012h1, duxBasicPanelBuild, this, 9));
            duxInfoPanelDoubleBtnActionView.configLeftBtn(this.LJIIJJI, new ACListenerS17S0300000_16(c19864012h1, duxBasicPanelBuild, this, 10));
        } else if (duxInfoPanelSingleBtnActionView instanceof DuxInfoPanelSingleBtnActionView) {
            DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView2 = (DuxInfoPanelSingleBtnActionView) duxInfoPanelSingleBtnActionView;
            if (this.LJFF) {
                str = this.LJI;
                interfaceC677120QaR = this.LJIIIIZZ;
                popViewClickType = this.LJIIIZ;
            } else {
                str = this.LJIIJJI;
                interfaceC677120QaR = this.LJIILIIL;
                popViewClickType = this.LJIILJJIL;
            }
            duxInfoPanelSingleBtnActionView2.setBtnText(str);
            duxInfoPanelSingleBtnActionView2.setBtnOnClickListener(new ACListenerS3S0500000_16(interfaceC677120QaR, c19864012h1, popViewClickType, this, duxBasicPanelBuild, 1));
        }
        BasicPanelHeader panelHeader = duxBasicPanelBuild.getPanelHeader();
        if ((panelHeader instanceof BasicPanelDefaultHeader) && (basicPanelDefaultHeader = (BasicPanelDefaultHeader) panelHeader) != null) {
            if (this.LJIILLIIL != DynamicPopViewCloseIconStyle.NO_CLOSE_ICON) {
                basicPanelDefaultHeader.LJII.setVisibility(0);
                basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS17S0300000_16(c19864012h1, duxBasicPanelBuild, this, 8));
            } else {
                basicPanelDefaultHeader.LJII.setVisibility(8);
            }
        }
        duxBasicPanelBuild.setOutsideClickListener(new ACListenerS29S0200000_16(this, duxBasicPanelBuild, 48));
        duxBasicPanelBuild.setOnDialogBackPressCallback(new ALambdaS879S0100000_48(this, BalanceExecutionNormalLow.ID));
        return c19864012h1;
    }
}

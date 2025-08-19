package com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.layer;

import X.AbstractC330830CrG;
import X.C328290CnA;
import X.C334320Cwt;
import X.C334970Cxw;
import X.C334990Cxy;
import X.InterfaceC330420Cqb;
import X.InterfaceC331180Crp;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv4.voavhs.blur.BlurImageView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.imagepipeline.image.ImageInfo;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ItemMediaLayer extends AbstractC330830CrG<HeaderMediaModel> {
    public final InterfaceC330420Cqb a;
    public final boolean b;
    public final boolean c;
    public final ViewGroup d;
    public final ECDraweeView e;
    public HeadVideoView f;
    public BlurImageView g;
    public ECDraweeView h;
    public InterfaceC331180Crp i;
    public Integer j;

    public final void LIZJ() {
        C334970Cxw c334970CxwLIZ = C328290CnA.LIZ(this.a.getAnchorV4VM());
        if (c334970CxwLIZ != null) {
            int i = c334970CxwLIZ.LJII;
            if (i == 1) {
                C334990Cxy c334990Cxy = c334970CxwLIZ.LIZIZ;
                if (c334990Cxy.LJIIZILJ == null) {
                    c334990Cxy.LJIIZILJ = Long.valueOf(System.currentTimeMillis());
                    return;
                }
                return;
            }
            if (i != 2) {
                return;
            }
            C334990Cxy c334990Cxy2 = c334970CxwLIZ.LIZIZ;
            if (c334990Cxy2.LJIJ != null) {
                return;
            }
            c334990Cxy2.LJIJ = Long.valueOf(System.currentTimeMillis());
        }
    }

    public ItemMediaLayer(InterfaceC330420Cqb headAbility, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        this.a = headAbility;
        this.b = z;
        this.c = z2;
        FrameLayout frameLayout = new FrameLayout(headAbility.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        Context context = frameLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
        this.e = eCDraweeView;
        if (headAbility.RP() >= 2) {
            GenericDraweeHierarchy hierarchy = eCDraweeView.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
        } else {
            GenericDraweeHierarchy hierarchy2 = eCDraweeView.getHierarchy();
            if (hierarchy2 != null) {
                hierarchy2.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
            }
        }
        frameLayout.addView(eCDraweeView, -1, -1);
        this.d = frameLayout;
        boolean z3 = C334320Cwt.LIZ;
        if (C334320Cwt.LJ == 1) {
            frameLayout.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.layer.ItemMediaLayer.2
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View p0) {
                    ViewGroup viewGroup;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if ((p0 instanceof ViewGroup) && (viewGroup = (ViewGroup) p0) != null) {
                        Lazy lazy = UIUtils.LIZ;
                        UIUtils.LJ(viewGroup, false, AFLambdaS359S0000000_7.get$arr$(134));
                    }
                }
            });
        }
    }

    public final void LIZ(HeaderMediaModel headerMediaModel, int i, Integer num) {
        if (headerMediaModel.getVideo() != null) {
            if (this.f == null) {
                HeadVideoView headVideoView = new HeadVideoView(this.a.getContext(), this.a, new ALambdaS838S0100000_7(this, 476));
                this.f = headVideoView;
                this.d.addView(headVideoView, -1, -1);
            }
            HeadVideoView headVideoView2 = this.f;
            if (headVideoView2 != null) {
                headVideoView2.setVisibility(0);
            }
            PlayerBlock playerBlockLIZIZ = this.a.xx().LIZIZ(i);
            if (playerBlockLIZIZ != null) {
                playerBlockLIZIZ.setClick2PlayInterceptor(new ALambdaS891S0100000_7(this, 261));
            }
            HeadVideoView headVideoView3 = this.f;
            if (headVideoView3 != null) {
                headVideoView3.LJIIIZ(headerMediaModel, i, num);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01bf  */
    @Override // X.InterfaceC331050Crc
    /* renamed from: LJFF, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(final com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel r35, final int r36, final java.lang.Integer r37) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.layer.ItemMediaLayer.LJIIIZ(com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel, int, java.lang.Integer):void");
    }

    public static void LIZIZ(ItemMediaLayer itemMediaLayer, int i, ImageInfo imageInfo, boolean z, int i2, int i3) {
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = -1;
        }
        itemMediaLayer.a.r7().LJIIZILJ(i, imageInfo, z, i2);
    }
}

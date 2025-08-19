package com.ss.android.ugc.aweme.miniluna.collection.viewHolder;

import X.AbstractC2190221Agz;
import X.AbstractC2190231Ah0;
import X.C0UIM;
import X.C0US4;
import X.C2190241Ah1;
import X.InterfaceC2190251Ah2;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniluna.collection.LunaUserPlaylistAdapter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PlaylistViewHolder extends AbstractC2190221Agz {
    public final InterfaceC2190251Ah2 a;
    public final Lazy b;
    public final ImageView c;
    public final SmartImageView d;
    public final TextView e;
    public final TextView f;
    public final ImageView g;
    public final LottieAnimationView h;

    public final int j2(int i) {
        return (int) this.itemView.getContext().getResources().getDimension(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0193  */
    @Override // X.AbstractC2190221Agz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(X.AbstractC2190231Ah0 r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.collection.viewHolder.PlaylistViewHolder.h2(X.1Ah0):void");
    }

    @Override // X.AbstractC2190221Agz
    public final void i2(AbstractC2190231Ah0 showInfo, LunaUserPlaylistAdapter.ItemUpdatePayLoad itemUpdatePayLoad) {
        C2190241Ah1 c2190241Ah1;
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        if ((showInfo instanceof C2190241Ah1) && (c2190241Ah1 = (C2190241Ah1) showInfo) != null) {
            if (itemUpdatePayLoad != null && C0UIM.LIZ[itemUpdatePayLoad.ordinal()] == 1) {
                C0US4 c0us4 = c2190241Ah1.LIZJ;
                k2(c0us4.LIZ, c0us4.LIZIZ);
            } else {
                h2(showInfo);
            }
        }
    }

    public final void k2(boolean z, boolean z2) {
        if (z) {
            this.h.setVisibility(0);
            if (z2) {
                LottieAnimationView lottieAnimationView = this.h;
                if (lottieAnimationView != null) {
                    lottieAnimationView.playAnimation();
                    return;
                }
                return;
            }
            LottieAnimationView lottieAnimationView2 = this.h;
            if (lottieAnimationView2 == null) {
                return;
            }
            lottieAnimationView2.pauseAnimation();
            return;
        }
        this.h.setVisibility(8);
        LottieAnimationView lottieAnimationView3 = this.h;
        if (lottieAnimationView3 == null) {
            return;
        }
        lottieAnimationView3.pauseAnimation();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaylistViewHolder(InterfaceC2190251Ah2 interfaceC2190251Ah2, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = interfaceC2190251Ah2;
        this.b = LazyKt__LazyJVMKt.lazy((PlaylistViewHolder$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.miniluna.collection.viewHolder.PlaylistViewHolder$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PlaylistViewHolder$handler$2_invoke");
                return transmitHandler;
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tpk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tpj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tpl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tpi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uob);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.h = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tjb);
    }
}

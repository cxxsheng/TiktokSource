package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.closeFriend;

import X.AbstractC1714740uc9;
import X.C0MLU;
import X.C0MT1;
import X.C1702090uHk;
import X.C1707880uR5;
import X.C1732510v4o;
import X.C1732790v5G;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C555440Ljf;
import X.C575070MaE;
import X.C575930Mbc;
import X.InterfaceC1709500uTh;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareCloseFriendViewHolder extends BasicViewHolder<C0MLU> {
    public SmartImageView M4;
    public ImageView N4;
    public View O4;
    public C1732510v4o P4;
    public DmtTextView Q4;
    public View R4;
    public final AbstractC1714740uc9 S4;
    public final AdapterController<Message> T4;
    public final int U4;
    public final int V4;
    public final Lazy W4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final C1702090uHk O2() {
        return new C0MT1();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1866710yZG.onEventV3("show_close_friends_moment_message");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View view = this.y;
        if (view != null) {
            o4(view);
        } else {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            o4(itemView);
        }
        C1732510v4o c1732510v4o = new C1732510v4o();
        this.P4 = c1732510v4o;
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            View itemView2 = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            C1732510v4o.LJ(c1732510v4o, itemView2, contentViewContainer);
        }
        this.V1.LJIIL(this.x);
        ContentViewContainer contentViewContainer2 = this.x;
        if (contentViewContainer2 != null) {
            contentViewContainer2.LIZLLL(new ACListenerS50S0100000_13(this, 129));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareCloseFriendViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.S4 = (AbstractC1714740uc9) InjectionViewModelKt.LIZJ(this, "message_model");
        this.U4 = itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706b5);
        this.V4 = itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706b0);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ZoomUtils.LJI(context, 168);
        Context context2 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ZoomUtils.LJI(context2, 270);
        this.W4 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 414));
        Context context3 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.T4 = (AdapterController) InjectionViewModelKt.LIZIZ(context3, "DelegateAdapter");
    }

    public final void o4(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.N4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nl__res_0x7f0a5b6a);
        this.M4 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nl7);
        this.O4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4kr_res_0x7f0ac65a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mlg);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mlh);
        this.R4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pc2);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1x8_res_0x7f0ab58f);
        if (dmtTextView != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            dmtTextView.setText(platformAbility.getBrand().getString(R.string.__res_0x7f113d24, platformAbility.getBrand().getDefaultMapForMoment()));
        } else {
            dmtTextView = null;
        }
        this.Q4 = dmtTextView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final boolean zLJIIIIZZ = C1732790v5G.LJIIIIZZ(message);
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(message, baseContent, zLJIIIIZZ, context, z) { // from class: X.0MSy
            public final /* synthetic */ boolean LJIIIZ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return this.LJIIIZ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (this.LJIIIZ && super.LJFF()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                if (this.LJIIIZ && super.LJIL()) {
                    return true;
                }
                return false;
            }

            {
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        Pair pair;
        float f;
        float fMin;
        int i2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        ShareCloseFriendContent shareCloseFriendContent = (ShareCloseFriendContent) item.LIZIZ;
        if (shareCloseFriendContent != null) {
            View view = this.R4;
            if (view != null) {
                C1707880uR5.LIZLLL(view);
            }
            ImageView imageView = this.N4;
            if (imageView != null) {
                if (shareCloseFriendContent.getType() == 10801) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
            DmtTextView dmtTextView = this.Q4;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
            C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
            c555440Ljf.LIZ.setUrlModel(shareCloseFriendContent.getCoverUrl());
            c555440Ljf.LIZ("cause_ShareCloseFriendViewHolder");
            Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_bg_cf_card_default);
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJJIIJ = drawable;
            ImFrescoHelper.loadFresco(frescoLoadParams);
            float width = shareCloseFriendContent.getWidth();
            float height = shareCloseFriendContent.getHeight();
            if (width > 0.0f && height > 0.0f) {
                float f2 = width / height;
                if (width == height) {
                    f = this.U4;
                    fMin = f;
                } else {
                    f = this.U4;
                    fMin = Math.min(this.V4, f / f2);
                }
                pair = new Pair(Integer.valueOf((int) (f + 0.5f)), Integer.valueOf((int) (fMin + 0.5f)));
            } else {
                pair = new Pair(Integer.valueOf(this.U4), Integer.valueOf(this.U4));
            }
            SmartImageView smartImageView = this.M4;
            if (smartImageView != null) {
                ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                layoutParams.width = ((Number) pair.getFirst()).intValue();
                layoutParams.height = ((Number) pair.getSecond()).intValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
            }
            C1732510v4o c1732510v4o = this.P4;
            if (c1732510v4o != null && c1732510v4o.LIZ(this.itemView, item.LIZ, shareCloseFriendContent, payloads)) {
                C1854550yFe.LIZLLL(C575930Mbc.LIZ(this.n4), "close_moment", (String) this.W4.getValue(), String.valueOf(Z2().getSender()));
                Q3();
            }
            c4(i);
            if (j3() == null) {
                C1702090uHk c1702090uHkL3 = l3();
                Intrinsics.checkNotNull(c1702090uHkL3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.StorySendStatusManager");
                Message messageZ2 = Z2();
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ((C0MT1) c1702090uHkL3).LJFF(messageZ2, context);
            }
        }
    }
}

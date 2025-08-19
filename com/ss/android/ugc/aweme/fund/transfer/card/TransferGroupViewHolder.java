package com.ss.android.ugc.aweme.fund.transfer.card;

import X.C1865790yXm;
import X.C504670Jjy;
import X.C572700MRl;
import X.C575070MaE;
import X.InterfaceC1702290uI4;
import X.InterfaceC1709500uTh;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class TransferGroupViewHolder extends BasicViewHolder<C572700MRl> {
    public ViewGroup M4;
    public View N4;
    public FrameLayout O4;
    public DuxImageView P4;
    public DmtTextView Q4;
    public DmtTextView R4;
    public LinearLayout S4;
    public LinearLayout T4;
    public DmtTextView U4;
    public DmtTextView V4;
    public View W4;
    public DuxTextView X4;
    public DmtTextView Y4;
    public DmtTextView Z4;
    public final InterfaceC1702290uI4 a5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View view = this.y;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            p4(view);
        } else {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            p4(itemView);
        }
        this.V1.LJIIL(this.x);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 100));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferGroupViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a5 = (InterfaceC1702290uI4) InjectionViewModelKt.LIZJ(this, "message_handle_compatible");
    }

    @Subscribe
    public final void onTransferMsgUpdate(C504670Jjy event) throws Resources.NotFoundException {
        TransferGroupContent transferGroupContent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.LIZ, Z2().getUuid())) {
            BaseContent baseContent = this.C1;
            if ((baseContent instanceof TransferGroupContent) && (transferGroupContent = (TransferGroupContent) baseContent) != null) {
                r4(Z2(), transferGroupContent);
            }
        }
    }

    public final void p4(View view) {
        this.M4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l___res_0x7f0a5336);
        this.N4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fam);
        this.O4 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k0p);
        this.P4 = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        this.Q4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.alk);
        this.R4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.alm);
        this.S4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z6);
        this.T4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.alj);
        this.U4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kod);
        this.V4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0of_res_0x7f0aadab);
        this.W4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3r3_res_0x7f0ac135);
        this.X4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gci);
        this.Y4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0qr_res_0x7f0aae07);
        this.Z4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0qs_res_0x7f0aae08);
    }

    public final void q4(Integer num) {
        if (num != null && num.intValue() == 0) {
            for (TextView textView : CollectionsKt__CollectionsKt.listOf((Object[]) new AppCompatTextView[]{this.V4, this.Q4, this.Y4, this.R4, this.Z4, this.X4, this.U4})) {
                if (textView != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.ConstTextInverse));
                }
            }
            DuxImageView duxImageView = this.P4;
            if (duxImageView != null) {
                duxImageView.setColorFilter(Color.argb(255, 255, 231, 205), PorterDuff.Mode.SRC_ATOP);
                return;
            }
            return;
        }
        if (C1865790yXm.LJIILJJIL()) {
            DuxImageView duxImageView2 = this.P4;
            if (duxImageView2 != null) {
                duxImageView2.setColorFilter(Color.argb(255, 162, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO, 132), PorterDuff.Mode.SRC_ATOP);
                return;
            }
            return;
        }
        DuxImageView duxImageView3 = this.P4;
        if (duxImageView3 == null) {
            return;
        }
        duxImageView3.setColorFilter(Color.argb(153, 255, 231, 205), PorterDuff.Mode.SRC_ATOP);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MRo
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final void r4(Message message, TransferGroupContent transferGroupContent) throws Resources.NotFoundException {
        String hint;
        Map<String, String> localExt = message.getLocalExt();
        Map<String, String> ext = message.getExt();
        int transferType = transferGroupContent.getTransferType();
        String str = ext.get("a:trans_status");
        String str2 = localExt.get("a:trans_status");
        if (str == null || TextUtils.equals(str, "0")) {
            str = str2;
        }
        o4(message, transferGroupContent);
        if (transferType == 1) {
            DuxImageView duxImageView = this.P4;
            if (duxImageView != null) {
                duxImageView.setImageResource(R.drawable.im_ic_transfer_received);
            }
            DmtTextView dmtTextView = this.U4;
            if (dmtTextView != null) {
                dmtTextView.setText(this.itemView.getContext().getString(R.string.__res_0x7f114c30));
            }
            q4(null);
            View view = this.N4;
            if (view != null) {
                view.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
            }
            View view2 = this.W4;
            if (view2 != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        if (TextUtils.equals(str, ProfileManager.VERSION)) {
            DuxImageView duxImageView2 = this.P4;
            if (duxImageView2 != null) {
                duxImageView2.setImageResource(R.drawable.im_ic_transfer_received);
            }
            DmtTextView dmtTextView2 = this.U4;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(this.itemView.getContext().getString(R.string.__res_0x7f114c2d));
            }
            q4(null);
            View view3 = this.N4;
            if (view3 != null) {
                view3.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
            }
            View view4 = this.W4;
            if (view4 == null) {
                return;
            }
            view4.setVisibility(0);
            return;
        }
        if (transferType == 2) {
            DuxImageView duxImageView3 = this.P4;
            if (duxImageView3 != null) {
                duxImageView3.setImageResource(R.drawable.im_ic_transfer_return);
            }
            DmtTextView dmtTextView3 = this.U4;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(this.itemView.getContext().getString(R.string.__res_0x7f114c31));
            }
            q4(null);
            View view5 = this.N4;
            if (view5 != null) {
                view5.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
            }
            View view6 = this.W4;
            if (view6 == null) {
                return;
            }
            view6.setVisibility(0);
            return;
        }
        if (TextUtils.equals(str, "2")) {
            DuxImageView duxImageView4 = this.P4;
            if (duxImageView4 != null) {
                duxImageView4.setImageResource(R.drawable.im_ic_transfer_return);
            }
            DmtTextView dmtTextView4 = this.U4;
            if (dmtTextView4 != null) {
                dmtTextView4.setText(this.itemView.getContext().getString(R.string.__res_0x7f114c2e));
            }
            q4(null);
            View view7 = this.N4;
            if (view7 != null) {
                view7.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
            }
            View view8 = this.W4;
            if (view8 == null) {
                return;
            }
            view8.setVisibility(0);
            return;
        }
        if (!TextUtils.equals(str, "3") && !TextUtils.equals(str2, "3")) {
            if (transferType != 0) {
                return;
            }
            DuxImageView duxImageView5 = this.P4;
            if (duxImageView5 != null) {
                duxImageView5.setImageResource(R.drawable.im_ic_transfer_wait_receive);
            }
            DmtTextView dmtTextView5 = this.U4;
            if (dmtTextView5 != null) {
                if (transferGroupContent.isThirdParty()) {
                    hint = CommonExtKt.LJIIJJI(R.string.__res_0x7f114c33);
                } else {
                    hint = transferGroupContent.getHint();
                }
                dmtTextView5.setText(hint);
            }
            q4(0);
            View view9 = this.N4;
            if (view9 != null) {
                view9.setBackgroundResource(R.drawable.im_bg_transfer_msg);
            }
            View view10 = this.W4;
            if (view10 == null) {
                return;
            }
            view10.setVisibility(8);
            return;
        }
        DuxImageView duxImageView6 = this.P4;
        if (duxImageView6 != null) {
            duxImageView6.setImageResource(R.drawable.im_ic_transfer_over_due_new);
        }
        DmtTextView dmtTextView6 = this.U4;
        if (dmtTextView6 != null) {
            dmtTextView6.setText(this.itemView.getContext().getString(R.string.__res_0x7f114c2f));
        }
        q4(null);
        View view11 = this.N4;
        if (view11 != null) {
            view11.setBackgroundResource(R.drawable.im_bg_transfer_msg_mask);
        }
        View view12 = this.W4;
        if (view12 == null) {
            return;
        }
        view12.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0274  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o4(final com.bytedance.im.core.model.Message r16, final com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.transfer.card.TransferGroupViewHolder.o4(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.TransferGroupContent):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        TransferGroupContent transferGroupContent = (TransferGroupContent) item.LIZIZ;
        if (transferGroupContent != null) {
            r4(item.LIZ, transferGroupContent);
        }
    }
}

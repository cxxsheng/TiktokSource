package com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell;

import X.AbstractC576280McB;
import X.C0MG0;
import X.C10838045p;
import X.C1702080uHj;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashSet;
import kotlin.jvm.internal.ALambdaS1000S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NewShootTogetherSireCell extends AbstractC576280McB {
    public static final /* synthetic */ int o = 0;
    public SmartImageView i;
    public View j;
    public DuxTextView k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f10499m;
    public final HashSet<String> n;

    @Override // X.AbstractC576280McB
    public final void LJIIIZ() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC576280McB
    public final void LJIILIIL() {
        super.LJIILIIL();
    }

    @Override // X.AbstractC576280McB
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC576280McB
    public final void LJFF() throws Throwable {
        SmartImageView smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxTextView duxTextView;
        FrameLayout frameLayout;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        super.LJFF();
        View view2 = this.d;
        ImageView imageView = null;
        if (view2 != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.b3);
        } else {
            smartImageView = null;
        }
        this.i = smartImageView;
        View view3 = this.d;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.gn4);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view4 = this.d;
        if (view4 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.fdf);
        } else {
            duxTextView = null;
        }
        this.k = duxTextView;
        View view5 = this.d;
        if (view5 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.fcm);
        } else {
            frameLayout = null;
        }
        this.l = frameLayout;
        View view6 = this.d;
        if (view6 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.fcn);
        }
        this.f10499m = imageView;
        if (ABIMExperienceOptPart1.LJFF() && (view = this.d) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_7_res_0x7f0a5333)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.im_bg_shoot_together_new);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setClipToOutline(true);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setOutlineProvider(new C10838045p((int) ABIMExperienceOptPart1.LJIIL()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewShootTogetherSireCell(ViewGroup parentView, int i) {
        super(parentView, i, R.layout.__res_0x7f0d1bb7);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.n = new HashSet<>();
    }

    @Override // X.AbstractC576280McB
    public final void LIZ(RefMsgHint refMsgHint, C1702080uHj c1702080uHj) {
        Intrinsics.checkNotNullParameter(refMsgHint, "refMsgHint");
        this.g = refMsgHint;
        this.n.clear();
        C0MG0.LIZ(this.e, refMsgHint, new ALambdaS1000S0100000_13(this, 6));
    }
}

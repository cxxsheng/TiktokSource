package com.ss.android.ugc.aweme.fund.redpacket.vh;

import X.C0FF8;
import X.C1474805jD;
import X.C1734090v7M;
import X.C2185261AXp;
import X.C23435090c;
import Y.ACListenerS40S0100000_2;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketDetailUserViewHolder;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class RedPacketDetailUserViewHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int j = 0;
    public final String a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public C2185261AXp h;
    public final Function1<View, Unit> i;

    public final DmtTextView k2() {
        return (DmtTextView) this.c.getValue();
    }

    public final <T extends View> T j2(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    public final void i2(String str) {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = str;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "RedPacketDetailUserViewHolder-enterPersonDetail";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS170S1100000_46(this, str, 14));
    }

    public final void h2(C2185261AXp receivedUser) {
        int i;
        Intrinsics.checkNotNullParameter(receivedUser, "receivedUser");
        if (Intrinsics.areEqual(this.h, receivedUser)) {
            return;
        }
        this.h = receivedUser;
        ImFrescoHelper.LIZIZ((SimpleDraweeView) this.b.getValue(), receivedUser.LIZIZ(), "RedPacketDetailUserViewHolder");
        String strLIZIZ = C1734090v7M.LIZIZ(receivedUser.LJFF(), receivedUser.LIZJ(), this.a);
        k2().setText(strLIZIZ);
        TextView textView = (TextView) this.d.getValue();
        RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
        Long lValueOf = Long.valueOf(receivedUser.LIZLLL());
        redPacketUtils.getClass();
        textView.setText(RedPacketUtils.LJI(lValueOf));
        TextView textView2 = (TextView) this.e.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(RedPacketUtils.LIZJ(Long.valueOf(receivedUser.LIZ())));
        sb.append(C23435090c.LIZ(R.string.__res_0x7f114761));
        textView2.setText(StringBuilderCache.release(sb));
        ((TextView) this.e.getValue()).getPaint().setFakeBoldText(true);
        View view = (View) this.f.getValue();
        if (receivedUser.LJI()) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        ((TextView) this.f.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060f6c));
        ((ImageView) this.g.getValue()).setImageResource(R.drawable.__res_0x7f082873);
        TimonTransmit.android_view_View_post(k2(), new Runnable() { // from class: X.0lVB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RedPacketDetailUserViewHolder redPacketDetailUserViewHolder = this.a;
                if (redPacketDetailUserViewHolder.k2().getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                    ViewGroup.LayoutParams layoutParams = redPacketDetailUserViewHolder.k2().getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    int i2 = ((RelativeLayout.LayoutParams) layoutParams).rightMargin;
                    Intrinsics.checkNotNull(redPacketDetailUserViewHolder.k2().getLayoutParams(), "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    redPacketDetailUserViewHolder.k2().setMaxWidth((int) (((((View) redPacketDetailUserViewHolder.e.getValue()).getX() - redPacketDetailUserViewHolder.k2().getX()) - i2) - ((RelativeLayout.LayoutParams) r0).leftMargin));
                }
            }
        });
        C1474805jD.LIZ((View) this.b.getValue(), strLIZIZ);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(k2().getText());
        spannableStringBuilder.append(((DmtTextView) this.e.getValue()).getText());
        spannableStringBuilder.append(((DmtTextView) this.d.getValue()).getText());
        spannableStringBuilder.append(((DmtTextView) this.f.getValue()).getText());
        C1474805jD.LIZ(this.itemView, spannableStringBuilder.toString());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketDetailUserViewHolder(View itemView, String str) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = str;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 606));
        this.b = lazy;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 610));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 609));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 605));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 608));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 607));
        ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(this, 440);
        this.i = aLambdaS930S0100000_46;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) lazy.getValue(), new ACListenerS40S0100000_2(aLambdaS930S0100000_46, (Function1<? super View, Unit>) 2274));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(k2(), new ACListenerS40S0100000_2(aLambdaS930S0100000_46, (Function1<? super View, Unit>) 2274));
    }
}

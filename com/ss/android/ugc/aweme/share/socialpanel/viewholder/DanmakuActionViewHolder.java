package com.ss.android.ugc.aweme.share.socialpanel.viewholder;

import X.C560240LrP;
import X.InterfaceC549260LZh;
import Y.ACListenerS61S0100000_24;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.share.socialpanel.actions.DanmakuSwitchAction;
import com.ss.android.ugc.aweme.share.socialpanel.viewmodel.SocialActionsPanelVM;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DanmakuActionViewHolder extends C560240LrP {
    public final View d;
    public final SocialActionsPanelVM e;
    public final InterfaceC549260LZh f;
    public DanmakuSwitchAction g;
    public final ImageView h;
    public final String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuActionViewHolder(View itemView, SocialActionsPanelVM socialActionsPanelVm, InterfaceC549260LZh interfaceC549260LZh) {
        super(itemView, interfaceC549260LZh);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(socialActionsPanelVm, "socialActionsPanelVm");
        this.d = itemView;
        this.e = socialActionsPanelVm;
        this.f = interfaceC549260LZh;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x05);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x0__res_0x7f0a9cc2), "findViewById(...)");
        this.i = (String) PadCommonServiceImpl.LIZJ().LJJIFFI(AFLambdaS322S0000000_24.get$arr$(605), AFLambdaS322S0000000_24.get$arr$(606));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS61S0100000_24(this, 134));
    }
}

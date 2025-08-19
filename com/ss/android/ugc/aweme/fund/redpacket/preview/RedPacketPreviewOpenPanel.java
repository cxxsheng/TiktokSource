package com.ss.android.ugc.aweme.fund.redpacket.preview;

import X.AbstractC2184481AUp;
import X.C08WG;
import X.C2184461AUn;
import X.C2184571AUy;
import X.C2185381AYb;
import X.C23435090c;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0200000_46;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.utils.VideoPlayHelper;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class RedPacketPreviewOpenPanel extends AbstractC2184481AUp {
    public final RedPacketCoverPreviewActivity c;
    public final View d;
    public final View e;
    public final View f;
    public final KeepSurfaceTextureView g;
    public final RemoteImageView h;
    public final LinearLayout i;
    public final DuxTextView j;
    public final DuxImageView k;
    public final DuxImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final DuxImageView f10293m;
    public final View n;
    public final DuxImageView o;
    public final ImageView p;
    public VideoPlayHelper q;
    public final RedPacketReceiveActivity.PanelType r;
    public boolean s;

    @Override // X.AbstractC2184481AUp
    public final View LJIIIZ() {
        return this.f10293m;
    }

    @Override // X.AbstractC2184481AUp
    public final View LJIIJ() {
        return this.e;
    }

    @Override // X.AbstractC2184481AUp
    public final RedPacketReceiveActivity.PanelType LJIIJJI() {
        return this.r;
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        VideoPlayHelper videoPlayHelper = this.q;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJFF();
        }
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIILL() {
        if (this.s) {
            this.s = false;
            VideoPlayHelper videoPlayHelper = this.q;
            if (videoPlayHelper != null) {
                videoPlayHelper.LJI(false);
            }
            VideoPlayHelper videoPlayHelper2 = this.q;
            if (videoPlayHelper2 != null) {
                videoPlayHelper2.LJ();
            }
            this.l.setImageResource(R.drawable.im_red_packet_open_btn_not_mute);
        }
    }

    @Override // X.AbstractC2184481AUp
    public final boolean LJIILLIIL() {
        C2184571AUy.LJIIIIZZ(this.n, this.e, this.f10293m, new ALambdaS877S0100000_46(this, 583));
        return false;
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIILJJIL() {
        VideoPlayHelper videoPlayHelper = this.q;
        if (videoPlayHelper != null && !videoPlayHelper.LIZJ()) {
            this.s = true;
            VideoPlayHelper videoPlayHelper2 = this.q;
            if (videoPlayHelper2 != null) {
                videoPlayHelper2.LJI(true);
            }
            VideoPlayHelper videoPlayHelper3 = this.q;
            if (videoPlayHelper3 != null) {
                videoPlayHelper3.LIZLLL();
            }
            this.l.setImageResource(R.drawable.im_red_packet_open_btn_mute);
        }
    }

    public final <T extends View> T LJIJJ(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIIL(C2185381AYb params) throws Resources.NotFoundException {
        C2184461AUn c2184461AUn;
        Intrinsics.checkNotNullParameter(params, "params");
        View view = this.d;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(view, 2270));
        if (params instanceof C2184461AUn) {
            c2184461AUn = (C2184461AUn) params;
        } else {
            c2184461AUn = null;
        }
        if (c2184461AUn != null) {
            String str = c2184461AUn.LJIIIIZZ;
            if (str != null && str.length() != 0) {
                Intrinsics.checkNotNull(str);
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.h);
                frescoLoadParams.LIZLLL = str;
                frescoLoadParams.setConfig(Bitmap.Config.RGB_565);
                frescoLoadParams.LJJIIJ = ContextCompat.getDrawable(AppContextManager.INSTANCE.getApplicationContext(), R.drawable.im_red_packet_card_bg);
                frescoLoadParams.setCallerId("cause_RedPacketCoverPreviewActivity");
                ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
            }
            String str2 = c2184461AUn.LJII;
            if (str2 != null && str2.length() != 0) {
                Intrinsics.checkNotNull(str2);
                this.g.setVisibility(0);
                this.l.setVisibility(0);
                VideoPlayHelper videoPlayHelper = new VideoPlayHelper(String.valueOf(str2.hashCode()));
                videoPlayHelper.LIZIZ(this.g, str2);
                videoPlayHelper.LJI(true);
                this.q = videoPlayHelper;
            }
            DuxTextView duxTextView = this.j;
            String strLIZJ = c2184461AUn.LJIIIZ;
            if (strLIZJ == null || strLIZJ.length() == 0) {
                strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f114821);
            }
            duxTextView.setText(strLIZJ);
            RedPacketUtils.LIZ.getClass();
            new C08WG(this.a, (ViewGroup) LJIJJ(R.id.oal), c2184461AUn.LJIIJ, false);
        }
        RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
        ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(this, 582);
        redPacketUtils.getClass();
        aLambdaS877S0100000_46.invoke();
        DuxImageView duxImageView = this.l;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS18S0200000_4(duxImageView, this, 174));
        DuxImageView duxImageView2 = this.f10293m;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, new ACListenerS18S0200000_4(duxImageView2, this, 175));
        DuxImageView duxImageView3 = this.k;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView3, new ACListenerS57S0200000_46(duxImageView3, this, 9));
        this.n.setVisibility(0);
        this.b.setVisibility(0);
        if (this.b != null) {
            C2184571AUy.LJII(this.c, this.n, this.e, this.f10293m);
        }
        TimonTransmit.android_view_View_postDelayed(this.g, new Runnable() { // from class: X.1AUm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoPlayHelper videoPlayHelper2 = this.a.q;
                if (videoPlayHelper2 != null) {
                    videoPlayHelper2.LJ();
                }
            }
        }, 300L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketPreviewOpenPanel(RedPacketCoverPreviewActivity activity, ViewGroup container) throws Throwable {
        super(container, activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(container, "container");
        this.c = activity;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d1b24, container, true);
        this.d = LJIJJ(R.id.root_view);
        this.e = LJIJJ(R.id.oep);
        this.f = LJIJJ(R.id.oi__res_0x7f0a6140);
        this.g = (KeepSurfaceTextureView) LJIJJ(R.id.tjk);
        this.h = (RemoteImageView) LJIJJ(R.id.oi__res_0x7f0a613f);
        this.i = (LinearLayout) LJIJJ(R.id.zub);
        this.j = (DuxTextView) LJIJJ(R.id._1y2_res_0x7f0ab5b1);
        this.k = (DuxImageView) LJIJJ(R.id.icon_iv);
        this.l = (DuxImageView) LJIJJ(R.id.moi);
        this.f10293m = (DuxImageView) LJIJJ(R.id.btn_cancel);
        this.n = activity._$_findCachedViewById(R.id._0zy_res_0x7f0aaf8e);
        this.o = (DuxImageView) LJIJJ(R.id.n___res_0x7f0a5fa5);
        this.p = (ImageView) LJIJJ(R.id.icon_iv);
        this.r = RedPacketReceiveActivity.PanelType.PREVIEW_OPEN;
    }
}

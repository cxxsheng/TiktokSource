package com.bytedance.android.xr.impl.notification;

import X.AbstractC1820110xM6;
import X.C1098404Bf;
import X.C1815710xF0;
import X.C1817500xHt;
import X.C1818860xK5;
import X.C1819710xLS;
import X.C1824700xTV;
import X.InterfaceC1817040xH9;
import X.InterfaceC1819490xL6;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.impl.VoipServiceImp;
import com.bytedance.android.xr.impl.sdk.XrtcSdkInquireServiceImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostInquireUtils;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.utils.XrLiveHelper;
import com.bytedance.android.xr.widget.OvalClipImageView;
import com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.android.xr.xrsdk_api.model.MissCallType;
import com.bytedance.android.xr.xrsdk_api.model.VoipMissCallInfo;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkInquireService;
import com.bytedance.android.xrtc.host.XrtcHostServiceImpl;
import com.bytedance.android.xrtc.host.XrtcImProxyImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes31.dex */
public class MissCallNotificationWidget extends AbstractC1820110xM6 {
    public final TextView A;
    public final OvalClipImageView B;
    public final FrameLayout C;
    public final FrameLayout D;
    public final SimpleDraweeView E;
    public final AppCompatImageView F;
    public final AppCompatTextView G;
    public boolean o;
    public final C1824700xTV p;
    public final int q;
    public final VoipMissCallInfo r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7400t;
    public final String u;
    public final int v;
    public final int w;
    public final C1098404Bf x;
    public final FrameLayout y;
    public final TextView z;

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public final boolean LJFF() {
        return false;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public final void LJI() {
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public final boolean LJII() {
        return false;
    }

    @Override // X.AbstractC1820110xM6
    public final void LJIJI() {
    }

    @Override // X.AbstractC1820110xM6
    public final boolean LJJ() {
        return true;
    }

    public String LJJIII() {
        return "call_back_push";
    }

    public String LJJIIJ() {
        return "video_call_back";
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public final View LIZJ() {
        return this.x;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public final int LJ() {
        return this.w;
    }

    @Override // X.AbstractC1820110xM6, com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public final void LJIIIZ() {
        super.LJIIIZ();
    }

    @Override // X.AbstractC1820110xM6
    public final int LJIILJJIL() {
        return this.v;
    }

    @Override // X.AbstractC1820110xM6
    public final String LJIILL() {
        return this.u;
    }

    @Override // X.AbstractC1820110xM6
    public final void LJIIZILJ() throws JSONException {
        LIZIZ(true);
        String str = C1817500xHt.LIZ;
        C1817500xHt.LJIILL("slide_up", XrHostInquireUtils.LIZIZ(), null, null, null, null, "video_call_back", 188);
    }

    public void LJJIIZ() {
        XrtcImProxyImpl xrtcImProxyImplLJIIIZ = XrtcHostServiceImpl.LJIJJLI().LJIIIZ();
        if (xrtcImProxyImplLJIIIZ != null && xrtcImProxyImplLJIIIZ.LJJJ()) {
            this.y.setVisibility(0);
        } else {
            this.y.setVisibility(8);
        }
    }

    public void LJJIIZI() {
        int i;
        SimpleDraweeView simpleDraweeView = this.E;
        if (LJJIJIIJIL()) {
            i = R.drawable.__res_0x7f087532;
        } else {
            i = R.drawable.__res_0x7f087533;
        }
        simpleDraweeView.setImageRequest(ImageRequestBuilder.newBuilderWithResourceId(i).build());
    }

    @Override // X.AbstractC1820110xM6
    public void LJIILLIIL() {
        long[] jArr = this.h;
        jArr[0] = 1;
        jArr[1] = this.r.getIntimacy();
        this.h[2] = this.r.getCallTime();
        this.h[3] = 2;
    }

    @Override // X.AbstractC1820110xM6
    public final void LJIJ() throws JSONException {
        String strLIZIZ = XrHostInquireUtils.LIZIZ();
        String str = C1817500xHt.LIZ;
        C1817500xHt.LJIILL("click_others", strLIZIZ, null, null, null, null, LJJIIJ(), 188);
        LIZIZ(true);
        XrLiveHelper xrLiveHelper = XrLiveHelper.LIZ;
        XrLiveHelper.ExitLiveScene exitLiveScene = XrLiveHelper.ExitLiveScene.MISS_CALL_WHITE_CONTENT;
        ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(this, 47);
        xrLiveHelper.getClass();
        XrLiveHelper.LIZ(exitLiveScene, false, aLambdaS920S0100000_36, null);
    }

    public void LJJIFFI() {
        XrRtcLogger.LIZ.LIZIZ("", "RingNotification", "clickMissCallReply");
        LIZIZ(true);
        XrLiveHelper xrLiveHelper = XrLiveHelper.LIZ;
        XrLiveHelper.ExitLiveScene exitLiveScene = XrLiveHelper.ExitLiveScene.MISS_CALL_GREEN_BTN;
        ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(this, 46);
        xrLiveHelper.getClass();
        XrLiveHelper.LIZ(exitLiveScene, false, aLambdaS920S0100000_36, null);
    }

    public void LJJIJIIJI() {
        if (this.q == 1) {
            this.F.setVisibility(0);
            this.G.setVisibility(8);
            this.C.setVisibility(4);
        } else {
            this.F.setVisibility(8);
            this.G.setVisibility(0);
            this.C.setVisibility(0);
        }
    }

    public final boolean LJJIJIIJIL() {
        IXrtcSdkInquireService iXrtcSdkInquireServiceLJIILIIL;
        long jLongValue;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXrtcSdkInquireService.class, false);
        if (serviceFromMap != null) {
            iXrtcSdkInquireServiceLJIILIIL = (IXrtcSdkInquireService) serviceFromMap;
        } else {
            iXrtcSdkInquireServiceLJIILIIL = XrtcSdkInquireServiceImpl.LJIILIIL();
        }
        Integer type = this.r.getType();
        int value = MissCallType.VIDEO.getValue();
        if (type == null || type.intValue() != value) {
            return false;
        }
        Long uid = this.r.getUid();
        if (uid != null) {
            jLongValue = uid.longValue();
        } else {
            jLongValue = 0;
        }
        if (!iXrtcSdkInquireServiceLJIILIIL.LJIJ(jLongValue, null, "MissCallNotification")) {
            return false;
        }
        return true;
    }

    public void LJJIJLIJ() {
        Long lValueOf;
        String strLIZIZ = XrHostInquireUtils.LIZIZ();
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        Context context = XQContext.INSTANCE.getContext();
        String strLJI = this.p.LJI();
        if (strLJI != null) {
            lValueOf = Long.valueOf(Long.parseLong(strLJI));
        } else {
            lValueOf = null;
        }
        String strLJJIII = LJJIII();
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
        if (interfaceC1817040xH9LJ != null) {
            interfaceC1817040xH9LJ.LJIJI(context, lValueOf, strLJJIII, strLIZIZ);
        }
    }

    public void LJJIJ() {
        String str;
        String strRelease;
        if (LJJIJIIJIL()) {
            str = "视频";
        } else {
            str = "语音";
        }
        long jCurrentTimeMillis = ((System.currentTimeMillis() - this.r.getCallTime()) / 1000) / 60;
        if (jCurrentTimeMillis < 1) {
            strRelease = XQContext.INSTANCE.getContextSecurity().getString(R.string.__res_0x7f11baf0, str);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJJIIJZLJL(jCurrentTimeMillis));
            sb.append(XQContext.INSTANCE.getContextSecurity().getString(R.string.__res_0x7f11baef, str));
            strRelease = StringBuilderCache.release(sb);
        }
        Intrinsics.checkNotNull(strRelease);
        this.A.setText(strRelease);
    }

    @Override // X.AbstractC1820110xM6, com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    public final void onShow() throws JSONException {
        super.onShow();
        if (!this.f7400t) {
            String str = C1817500xHt.LIZ;
            C1817500xHt.LJIILL("show", XrHostInquireUtils.LIZIZ(), LJJIIJ(), null, null, null, null, 248);
            C1815710xF0 c1815710xF0 = C1815710xF0.LIZJ;
            String secUid = this.r.getSecUid();
            C1819710xLS c1819710xLS = new C1819710xLS();
            c1819710xLS.LJFF(this.r.getRoomId());
            c1819710xLS.LIZLLL(this.r.getCallTime());
            c1819710xLS.LJ(System.currentTimeMillis());
            c1815710xF0.LJFF(secUid, c1819710xLS);
        }
        this.f7400t = true;
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getInnerPushService().vibrateOnceWithInnerPush();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0121  */
    @Override // X.AbstractC1820110xM6, com.bytedance.android.xr.xrsdk_api.base.notification.NotificationWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.impl.notification.MissCallNotificationWidget.LJIIIIZZ():void");
    }

    public final void LJJIJIL(Bundle bundle) throws JSONException {
        String string;
        if (bundle != null) {
            string = bundle.getString("event_page");
        } else {
            string = null;
        }
        String str = C1817500xHt.LIZ;
        C1817500xHt.LJIILL("click_detail", XrHostInquireUtils.LIZIZ(), LJJIIJ(), string, null, null, null, ReportExperiment.MASK_REPORT);
    }

    public static String LJJIIJZLJL(long j) {
        if (j < 60) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append(" 分钟");
            return StringBuilderCache.release(sb);
        }
        long j2 = j / 60;
        if (j2 < 24) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j2);
            sb2.append(" 小时");
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(j2 / 24);
        sb3.append(" 天");
        return StringBuilderCache.release(sb3);
    }

    public void LJJIJL(Bundle bundle) {
        boolean zLJ;
        LJJIJIL(bundle);
        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
        XrRtcMonitorHelper.LJJJJIZL();
        VoipServiceImp voipServiceImp = C1818860xK5.LIZJ.LIZIZ;
        Long uid = this.r.getUid();
        Intrinsics.checkNotNull(uid);
        long jLongValue = uid.longValue();
        String secUid = this.r.getSecUid();
        int i = !LJJIJIIJIL() ? 1 : 0;
        VoipType voipType = VoipType.VOIP_TYPE_VIDEO;
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
        if (interfaceC1817040xH9LJ != null) {
            zLJ = interfaceC1817040xH9LJ.LJ();
        } else {
            zLJ = false;
        }
        voipServiceImp.LJJIIJZLJL(i, voipType, Long.valueOf(jLongValue), new AwemeCallExtraParam(null, null, null, null, "call_back_push", null, null, 0, null, null, null, false, null, false, null, null, null, null, true, null, 0, null, 0, false, zLJ, null, null, null, null, this.r.getSecUid(), new XrMobParams(XrMobEnterFrom.INNER_PUSH.getValue(), XrMobEnterMethod.CALL_BACK_PUSH.getValue(), null, null)), secUid, AFLambdaS334S0000000_36.get$arr$(BalanceExecutionNormalLow.ID));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MissCallNotificationWidget(int i, boolean z, C1824700xTV user, int i2, String token, VoipMissCallInfo missCallInfo) {
        super(token);
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(missCallInfo, "missCallInfo");
        this.o = z;
        this.p = user;
        this.q = i2;
        this.r = missCallInfo;
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(159));
        this.u = "miss call";
        this.v = NotificationWidget.NotificationBlockPolicy.POLICY_WAIT.getValue();
        this.w = NotificationWidget.NotificationDisPlayPriority.PRIORITY_THIRD.getValue();
        C1098404Bf c1098404Bf = new C1098404Bf(AppContextManager.INSTANCE.getApplicationContext());
        c1098404Bf.addView(LayoutInflater.from(XQContext.INSTANCE.getContext()).inflate(R.layout.__res_0x7f0d456a, (ViewGroup) null));
        this.x = c1098404Bf;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1098404Bf, R.id.cb_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.y = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.z = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1098404Bf, R.id.jh);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1098404Bf, R.id.jk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.A = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1098404Bf, R.id.jg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.B = (OvalClipImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1098404Bf, R.id.c0x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.C = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1098404Bf, R.id._4l4_res_0x7f0ac68f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.D = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1098404Bf, R.id.c0y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.E = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1098404Bf, R.id.cb__res_0x7f0a1399);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.F = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1098404Bf, R.id.cb__res_0x7f0a139a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.G = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
    }
}

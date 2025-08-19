package com.ss.android.ugc.aweme.ad.feed.mask;

import X.C10788043r;
import X.C12YW;
import X.C215161192e;
import X.C533910Kq2;
import X.C879350YUw;
import X.C930390aD4;
import X.C940590aTW;
import Y.AConsumerS147S0300000_44;
import Y.AConsumerS289S0200000_44;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.uikit.DescTextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes40.dex */
public final class AppointmentLayoutDelegate extends BaseMaskLayoutDelegate {
    public Boolean n;
    public final Lazy o;
    public TextView p;
    public String q;
    public String r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public String f8496t;
    public String u;

    public final TextView LJIIL() {
        return (TextView) this.o.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.mask.BaseMaskLayoutDelegate
    public final void LJI() throws Resources.NotFoundException {
        String type;
        AwemeRawAd awemeRawAdLIZIZ;
        super.LJI();
        Aweme aweme = this.d;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            type = awemeRawAdLIZIZ.getType();
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, "live_appoint")) {
            if (Intrinsics.areEqual(this.n, Boolean.TRUE)) {
                TextView textViewLJIIL = LJIIL();
                if (textViewLJIIL != null) {
                    textViewLJIIL.setText(this.q);
                    return;
                }
                return;
            }
            TextView textViewLJIIL2 = LJIIL();
            if (textViewLJIIL2 == null) {
                return;
            }
            textViewLJIIL2.setText(this.r);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.mask.BaseMaskLayoutDelegate
    public final void LJIIIZ() {
        Boolean boolValueOf;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        C10788043r.LIZ(LJIIL());
        C879350YUw c879350YUw = new C879350YUw(UnitUtils.dp2px(2.0d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.c.getResources(), R.color.__res_0x7f0611a5));
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.d);
        String learnMoreBgColor = null;
        if (awemeRawAdLIZIZ != null) {
            boolValueOf = Boolean.valueOf(awemeRawAdLIZIZ.getAppointmentStatus());
        } else {
            boolValueOf = null;
        }
        this.n = boolValueOf;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.c, R.color.__res_0x7f061728);
        if (Intrinsics.areEqual(this.n, Boolean.TRUE)) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.d);
            if (awemeRawAdLIZIZ2 != null) {
                learnMoreBgColor = awemeRawAdLIZIZ2.getClickedButtonColor();
            }
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(learnMoreBgColor);
        } else {
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.d);
            if (awemeRawAdLIZIZ3 != null) {
                learnMoreBgColor = awemeRawAdLIZIZ3.getLearnMoreBgColor();
            }
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(learnMoreBgColor);
        }
        C10788043r.LIZJ(LJIIL(), c879350YUw, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.mask.BaseMaskLayoutDelegate
    public final void LJII() throws Throwable {
        String nickname;
        String buttonText;
        String clickedBtnText;
        long jLongValue;
        String appointmentToast;
        String cancelToast;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long appointmentCount;
        User author;
        UrlModel avatarMedium;
        String adMoreTextual;
        super.LJII();
        View viewLIZ = LIZ(R.layout.__res_0x7f0d1f80);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.yz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DescTextView descTextView = (DescTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Boolean boolValueOf = null;
        if (!TextUtils.isEmpty(this.d.getDesc())) {
            descTextView.setText(this.d.getDesc());
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.d);
            if (awemeRawAdLIZIZ3 != null) {
                adMoreTextual = awemeRawAdLIZIZ3.getAdMoreTextual();
            } else {
                adMoreTextual = null;
            }
            if (!TextUtils.isEmpty(adMoreTextual)) {
                AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(this.d);
                Intrinsics.checkNotNull(awemeRawAdLIZIZ4);
                String adMoreTextual2 = awemeRawAdLIZIZ4.getAdMoreTextual();
                Intrinsics.checkNotNull(adMoreTextual2);
                descTextView.setMoreString(adMoreTextual2);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(descTextView, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.zx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        RemoteImageView remoteImageView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (this.d.getAuthor() != null && (author = this.d.getAuthor()) != null && author.getAvatarMedium() != null) {
            User author2 = this.d.getAuthor();
            if (author2 != null) {
                avatarMedium = author2.getAvatarMedium();
            } else {
                avatarMedium = null;
            }
            FrescoHelper.LJIIJJI(avatarMedium, remoteImageView);
        } else {
            FrescoHelper.LIZIZ(remoteImageView, AppImageUri.parse(R.drawable.ic_img_signin_defaultavatar), null);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, this);
        if (AwemeRawAdExtensions.LIZIZ(this.d) == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id._03_res_0x7f0a048e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        User author3 = this.d.getAuthor();
        if (author3 != null) {
            nickname = author3.getNickname();
        } else {
            nickname = null;
        }
        textView.setText(nickname);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.a29);
        this.p = textView2;
        if (this.s >= 100) {
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            TextView textView3 = this.p;
            if (textView3 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.s);
                sb.append("人已预约");
                textView3.setText(StringBuilderCache.release(sb));
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(this.d);
        if (awemeRawAdLIZIZ5 != null) {
            boolValueOf = Boolean.valueOf(awemeRawAdLIZIZ5.getAppointmentStatus());
        }
        this.n = boolValueOf;
        AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(this.d);
        if (awemeRawAdLIZIZ6 == null || (buttonText = awemeRawAdLIZIZ6.getButtonText()) == null) {
            buttonText = this.r;
        }
        this.r = buttonText;
        AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(this.d);
        if (awemeRawAdLIZIZ7 == null || (clickedBtnText = awemeRawAdLIZIZ7.getClickedBtnText()) == null) {
            clickedBtnText = this.q;
        }
        this.q = clickedBtnText;
        AwemeRawAd awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(this.d);
        if (awemeRawAdLIZIZ8 != null && (appointmentCount = awemeRawAdLIZIZ8.getAppointmentCount()) != null) {
            jLongValue = appointmentCount.longValue();
        } else {
            jLongValue = 0;
        }
        this.s = jLongValue;
        Aweme aweme = this.d;
        if (aweme == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (appointmentToast = awemeRawAdLIZIZ2.getAppointmentToast()) == null) {
            appointmentToast = this.f8496t;
        }
        this.f8496t = appointmentToast;
        Aweme aweme2 = this.d;
        if (aweme2 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (cancelToast = awemeRawAdLIZIZ.getCancelToast()) == null) {
            cancelToast = this.u;
        }
        this.u = cancelToast;
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.mask.BaseMaskLayoutDelegate, android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIJJI(this, view);
        } else {
            OperateMonitor.onClick(view, AppointmentLayoutDelegate.class.getName());
            LJIIJJI(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.mask.BaseMaskLayoutDelegate
    public final void LJIIIIZZ(View view) {
        Integer numValueOf;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.yz) {
                this.f.LIZIZ(59);
                return;
            }
            if (numValueOf.intValue() == R.id.zx) {
                this.f.LIZIZ(59);
            } else if (numValueOf.intValue() == R.id._03_res_0x7f0a048e) {
                this.f.LIZIZ(59);
            } else {
                if (numValueOf.intValue() != R.id.a29) {
                    return;
                }
                this.f.LIZIZ(59);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppointmentLayoutDelegate(ViewGroup feedAdLayout, C215161192e adMaskParams) {
        super(feedAdLayout, adMaskParams);
        Intrinsics.checkNotNullParameter(feedAdLayout, "feedAdLayout");
        Intrinsics.checkNotNullParameter(adMaskParams, "adMaskParams");
        this.n = Boolean.FALSE;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(feedAdLayout, 128));
        this.q = "已预约";
        this.r = "立即预约";
        this.f8496t = "开播后马上通知";
        this.u = "预约已取消";
    }

    public final void LJIIJ(AwemeRawAd awemeRawAd, long j) throws JSONException {
        C940590aTW c940590aTW;
        C940590aTW c940590aTW2;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (booleanRef.element) {
            return;
        }
        booleanRef.element = true;
        if (Intrinsics.areEqual(this.n, Boolean.TRUE)) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.LLL() != null && (c940590aTW2 = C533910Kq2.LIZ) != null) {
                c940590aTW2.LIZ(j, new AConsumerS147S0300000_44(booleanRef, this, awemeRawAd, 1), new AConsumerS289S0200000_44(booleanRef, this, 2));
                return;
            }
            return;
        }
        ILiveOuterService iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL2 != null && iLiveOuterServiceLLLLLLIL2.LLL() != null && (c940590aTW = C533910Kq2.LIZ) != null) {
            c940590aTW.LIZIZ(j, new AConsumerS147S0300000_44(booleanRef, this, awemeRawAd, 2), new AConsumerS289S0200000_44(booleanRef, this, 3));
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.d);
        if (awemeRawAdLIZIZ != null) {
            String creativeId = awemeRawAdLIZIZ.getCreativeIdStr();
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            Intrinsics.checkNotNullParameter(creativeId, "creativeId");
            C12YW.LIZIZ("click", creativeId, "bg_live_appoint_button", logExtra);
        }
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().LIZ("click", awemeRawAd.getClickTrackUrlList(), awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ef  */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, com.ss.android.ugc.aweme.feed.model.AwemeRawAd] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJJI(final com.ss.android.ugc.aweme.ad.feed.mask.AppointmentLayoutDelegate r7, android.view.View r8) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.mask.AppointmentLayoutDelegate.LJIIJJI(com.ss.android.ugc.aweme.ad.feed.mask.AppointmentLayoutDelegate, android.view.View):void");
    }
}

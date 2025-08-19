package com.ss.android.ugc.aweme.fund.redpacket.panel;

import X.AbstractC2184481AUp;
import X.C055K;
import X.C0MRZ;
import X.C14VC;
import X.C1720320ul9;
import X.C1734090v7M;
import X.C1AYC;
import X.C1AYN;
import X.C2184541AUv;
import X.C2184571AUy;
import X.C2185271AXq;
import X.C2185381AYb;
import X.C23435090c;
import X.InterfaceC1297880jln;
import X.InterfaceC1726300uun;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS42S0100000_4;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.fund.redpacket.RedPacketReceiveActivity;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketBusinessCode;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketOpenStatus;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketDetailResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenResponse;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.utils.VideoPlayHelper;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOpenViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOverDueViewModel;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S1130000_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class BaseOpenPanel extends AbstractC2184481AUp implements C14VC {
    public static final /* synthetic */ int C = 0;
    public boolean A;
    public boolean B;
    public final C1AYC c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10275m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public KeepSurfaceTextureView q;
    public VideoPlayHelper r;
    public DuxImageView s;

    /* renamed from: t, reason: collision with root package name */
    public final RedPacketReceiveActivity.PanelType f10276t;
    public boolean u;
    public boolean v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public InterfaceC1297880jln z;

    public void LJIJJ() {
    }

    public abstract int LJJIII();

    public abstract void LJJJJ(boolean z);

    @Override // X.C14VC
    public final void LJI() {
        LJJJJIZL();
    }

    @Override // X.AbstractC2184481AUp
    public RedPacketReceiveActivity.PanelType LJIIJJI() {
        return this.f10276t;
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIILIIL() {
        if (this.u) {
            RedPacketUtils.LJIIL();
        }
    }

    @Override // X.AbstractC2184481AUp
    public void LJIIIIZZ() {
        VideoPlayHelper videoPlayHelper = this.r;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJFF();
        }
        super.LJIIIIZZ();
    }

    @Override // X.AbstractC2184481AUp
    public final View LJIIJ() {
        return (View) this.o.getValue();
    }

    @Override // X.AbstractC2184481AUp
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public final DuxImageView LJIIIZ() {
        return (DuxImageView) this.f10275m.getValue();
    }

    public final DuxTextView LJJI() {
        return (DuxTextView) this.e.getValue();
    }

    public final View LJJIFFI() {
        return (View) this.n.getValue();
    }

    public final RedPacketOverDueViewModel LJJII() {
        return (RedPacketOverDueViewModel) this.x.getValue();
    }

    public final DuxTextView LJJIIJ() {
        return (DuxTextView) this.i.getValue();
    }

    public final LinearLayout LJJIIJZLJL() {
        return (LinearLayout) this.d.getValue();
    }

    public final DuxTextView LJJIIZ() {
        return (DuxTextView) this.g.getValue();
    }

    public final RedPacketOpenViewModel LJJIIZI() {
        return (RedPacketOpenViewModel) this.w.getValue();
    }

    public void LJJJJIZL() {
        LJIJJLI();
        LJJIFFI().setEnabled(true);
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIILL() {
        if (this.B) {
            this.B = false;
            VideoPlayHelper videoPlayHelper = this.r;
            if (videoPlayHelper != null) {
                videoPlayHelper.LJI(false);
            }
            VideoPlayHelper videoPlayHelper2 = this.r;
            if (videoPlayHelper2 != null) {
                videoPlayHelper2.LJ();
            }
            DuxImageView duxImageView = this.s;
            if (duxImageView != null) {
                duxImageView.setImageResource(R.drawable.im_red_packet_open_btn_not_mute);
            }
        }
    }

    @Override // X.AbstractC2184481AUp
    public final boolean LJIILLIIL() {
        String str;
        if (!this.v) {
            str = "unopened";
        } else {
            str = "failed";
        }
        LJJIJLIJ("chat_redpacket_window_close", str);
        VideoPlayHelper videoPlayHelper = this.r;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJFF();
            return false;
        }
        return false;
    }

    public void LJJIJ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIIIZ(), new ACListenerS42S0100000_4(this, 298));
        DuxImageView duxImageView = this.s;
        if (duxImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS18S0200000_4(duxImageView, this, 172));
        }
    }

    public void LJJJIL() {
        boolean z = false;
        EventBusWrapper.post(new C1720320ul9("key_refresh_actionbar_from_user_action", "red_packet_open", true, z, null, z, 48));
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIILJJIL() {
        VideoPlayHelper videoPlayHelper = this.r;
        if (videoPlayHelper != null && !videoPlayHelper.LIZJ()) {
            this.B = true;
            VideoPlayHelper videoPlayHelper2 = this.r;
            if (videoPlayHelper2 != null) {
                videoPlayHelper2.LJI(true);
            }
            VideoPlayHelper videoPlayHelper3 = this.r;
            if (videoPlayHelper3 != null) {
                videoPlayHelper3.LIZLLL();
            }
            DuxImageView duxImageView = this.s;
            if (duxImageView != null) {
                duxImageView.setImageResource(R.drawable.im_red_packet_open_btn_mute);
            }
        }
    }

    public final void LJIJJLI() {
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        RedPacketInfoResponse value = LJJIIZI().sl1().getValue();
        if (value != null && (redPacketInfoLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ()) != null && !redPacketInfoLJJLIIIJLLLLLLLZ.isShowRecvBtn()) {
            LJJIFFI().setVisibility(8);
            RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
            ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(this, 483);
            redPacketUtils.getClass();
            aLambdaS877S0100000_46.invoke();
            return;
        }
        LJJIFFI().setVisibility(0);
        RedPacketUtils redPacketUtils2 = RedPacketUtils.LIZ;
        ALambdaS877S0100000_46 aLambdaS877S0100000_462 = new ALambdaS877S0100000_46(this, 484);
        redPacketUtils2.getClass();
        aLambdaS877S0100000_462.invoke();
    }

    public void LJJIL() {
        String message;
        ApiServerException apiServerException;
        Throwable th = (Throwable) ((LiveData) LJJIIZI().i.getValue()).getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRedPacketOpenError: error=");
        String response = null;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        sb.append(", response=");
        if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null) {
            response = apiServerException.getResponse();
        }
        sb.append(response);
        C0MRZ.LIZIZ("BaseSpringOpenPanel", StringBuilderCache.release(sb));
        LJJJJJ("");
    }

    public final void LJJJJI() {
        RedPacketDetailResponse value = LJJII().ql1().getValue();
        if (value != null) {
            LJJJ(value);
            return;
        }
        LJJII().ql1().observe(this.a, new C055K(new ALambdaS930S0100000_46(this, 425)));
        ((LiveData) LJJII().j.getValue()).observe(this.a, new C055K(new ALambdaS930S0100000_46(this, 426)));
        LJJII().sl1();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJL() {
        /*
            r10 = this;
            com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOpenViewModel r0 = r10.LJJIIZI()
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.sl1()
            java.lang.Object r7 = r0.getValue()
            com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse r7 = (com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse) r7
            r9 = 0
            if (r7 == 0) goto L84
            com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo r8 = r7.LJJLIIIJLLLLLLLZ()
            if (r8 == 0) goto L85
            long r3 = r8.getCurUserReceivedAmount()
        L1b:
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r5 = 1
            r6 = 0
            if (r0 <= 0) goto L6d
            java.lang.String r4 = "opened"
        L25:
            com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOpenViewModel r1 = r10.LJJIIZI()
            r0 = 3
            X.1AYO r3 = r1.pl1(r6, r6)
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            if (r7 == 0) goto L6b
            int r0 = r7.LJJLIIIJLJLI()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L3a:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "error_code"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r6] = r0
            if (r7 == 0) goto L4c
            java.lang.String r9 = r7.getBizMsg()
        L4c:
            java.lang.String r1 = java.lang.String.valueOf(r9)
            java.lang.String r0 = "error_message"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r5] = r0
            java.lang.String r0 = "status"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r4)
            r0 = 2
            r2[r0] = r1
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r2)
            java.lang.String r0 = "chat_redpacket_window_openbutton_click"
            X.C1AYN.LJIJI(r0, r3, r1)
            return
        L6b:
            r0 = r9
            goto L3a
        L6d:
            if (r8 == 0) goto L81
            boolean r0 = r8.isAllReceived()
            if (r0 != r5) goto L78
            java.lang.String r4 = "none_left"
            goto L25
        L78:
            boolean r0 = r8.isOverDue()
            if (r0 != r5) goto L81
            java.lang.String r4 = "expired"
            goto L25
        L81:
            java.lang.String r4 = "unopened"
            goto L25
        L84:
            r8 = r9
        L85:
            r3 = -1
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel.LJJIJL():void");
    }

    public void LJJIZ() {
        String strLJJLIIIJLJLI;
        RedPacketOpenResponse value = LJJIIZI().tl1().getValue();
        if (value == null) {
            C0MRZ.LIZIZ("BaseSpringOpenPanel", "onRedPacketOpenResult response invalid");
            return;
        }
        if (value.LJJLIIIJLLLLLLLZ() != RedPacketBusinessCode.SUCCESS.getValue()) {
            boolean z = false;
            if (value.LJJLIIIJLLLLLLLZ() == RedPacketBusinessCode.OPEN_AUTH_VERIFY.getValue() && (strLJJLIIIJLJLI = value.LJJLIIIJLJLI()) != null && strLJJLIIIJLJLI.length() != 0 && value.LJJZZI() == RedPacketOpenStatus.SUCCESS.getValue()) {
                z = true;
            }
            this.u = z;
            RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
            FragmentActivity fragmentActivity = this.a;
            int iLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ();
            String bizMsg = value.getBizMsg();
            String strLJJLIIIJLJLI2 = value.LJJLIIIJLJLI();
            boolean z2 = this.u;
            redPacketUtils.getClass();
            RedPacketUtils.LJIILLIIL(fragmentActivity, iLJJLIIIJLLLLLLLZ, bizMsg, strLJJLIIIJLJLI2, this, z2);
            return;
        }
        int iLJJZZI = value.LJJZZI();
        RedPacketOpenStatus redPacketOpenStatus = RedPacketOpenStatus.SUCCESS;
        if (iLJJZZI == redPacketOpenStatus.getValue()) {
            LJJJIL();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openStatus: ");
        sb.append(value.LJJZZI());
        C0MRZ.LIZJ("BaseSpringOpenPanel", StringBuilderCache.release(sb));
        int iLJJZZI2 = value.LJJZZI();
        if (iLJJZZI2 != redPacketOpenStatus.getValue() && iLJJZZI2 != RedPacketOpenStatus.ALREADY_RECEIVED.getValue()) {
            if (iLJJZZI2 != RedPacketOpenStatus.OVER.getValue() && iLJJZZI2 != RedPacketOpenStatus.DUE.getValue()) {
                LJJJJJ(value.getBizMsg());
                return;
            } else {
                LJJJI(value);
                return;
            }
        }
        if (this.A) {
            final ALambdaS571S0200000_46 aLambdaS571S0200000_46 = new ALambdaS571S0200000_46(this, value, 57);
            final ALambdaS571S0200000_46 aLambdaS571S0200000_462 = new ALambdaS571S0200000_46(this, value, 58);
            InterfaceC1297880jln interfaceC1297880jln = this.z;
            if (interfaceC1297880jln != null) {
                interfaceC1297880jln.LIZ("群红包开启特效", new InterfaceC1726300uun() { // from class: X.0jol
                    @Override // X.InterfaceC1726300uun
                    public final void LIZ() {
                        ((ViewStub) this.LIZ.p.getValue()).setVisibility(8);
                    }

                    @Override // X.InterfaceC1726300uun
                    public final void LIZIZ() {
                        ((ViewStub) this.LIZ.p.getValue()).setVisibility(0);
                        C0MRZ.LIZ("BaseSpringOpenPanel", "onPlayerStart");
                        aLambdaS571S0200000_46.invoke();
                    }

                    @Override // X.InterfaceC1726300uun
                    public final void LIZJ() {
                        ((ViewStub) this.LIZ.p.getValue()).setVisibility(8);
                        C0MRZ.LIZIZ("BaseSpringOpenPanel", "onPlayerError");
                        aLambdaS571S0200000_462.invoke();
                    }
                });
                return;
            } else {
                C0MRZ.LIZIZ("BaseSpringOpenPanel", "emojiPlayer is null");
                aLambdaS571S0200000_462.invoke();
                return;
            }
        }
        LJJJI(value);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJIJIL() {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel.LJJIJIL():void");
    }

    public final <T extends View> T LJIL(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    public final void LJJIJIIJIL(String str) {
        String uuid;
        DuxImageView duxImageView = this.s;
        if (duxImageView != null) {
            duxImageView.setVisibility(0);
        }
        KeepSurfaceTextureView keepSurfaceTextureView = this.q;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setVisibility(0);
        }
        if (this.r == null) {
            Message message = LJJIIZI().e.LIZLLL;
            if (message == null || (uuid = message.getUuid()) == null) {
                uuid = "";
            }
            VideoPlayHelper videoPlayHelper = new VideoPlayHelper(uuid);
            videoPlayHelper.LIZIZ(this.q, str);
            videoPlayHelper.LJI(true);
            this.r = videoPlayHelper;
        }
    }

    public void LJJJJJ(String str) throws Resources.NotFoundException {
        this.v = true;
        FragmentActivity fragmentActivity = this.a;
        if (str == null || str.length() == 0) {
            str = this.a.getResources().getString(R.string.__res_0x7f1147e7);
        }
        DuxToast.showText(fragmentActivity, str);
        LJJIJLIJ("chat_redpacket_window_show", "failed");
    }

    @Override // X.AbstractC2184481AUp
    public final void LJIIL(C2185381AYb params) throws Throwable {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZJ != null && this.b != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), LJJIII(), this.b, true);
            IMExtKt.LJIJJLI(new ALambdaS877S0100000_46(this, 488), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                    Exception e = exc;
                    Intrinsics.checkNotNullParameter(e, "e");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return Unit.INSTANCE;
                }
            });
            RedPacketInfoResponse redPacketInfoResponse = params.LIZJ;
            Intrinsics.checkNotNull(redPacketInfoResponse);
            LJJIIZI().ul1(redPacketInfoResponse, params);
            LJJII().ul1(redPacketInfoResponse, params);
            LJJIJIL();
            LJJIJ();
            C2184571AUy.LJII(this.a, this.c.f3(), LJIIJ(), LJIIIZ());
            LJJIJLIJ("chat_redpacket_window_show", "unopened");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open fail: ");
        sb.append(params);
        C0MRZ.LIZIZ("BaseSpringOpenPanel", StringBuilderCache.release(sb));
        this.a.finish();
    }

    public final void LJJJI(RedPacketOpenResponse redPacketOpenResponse) {
        VideoPlayHelper videoPlayHelper = this.r;
        if (videoPlayHelper != null) {
            videoPlayHelper.LJFF();
        }
        this.c.J0(redPacketOpenResponse, new C2184541AUv(this, this.b, LJIIJ(), LJIIIZ(), (View) this.j.getValue(), (View) this.l.getValue(), CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LJJIIJZLJL(), LJJI(), LJJIFFI()}), CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LJJIIJZLJL(), LJJIFFI()}), 512));
    }

    public final void LJJIJIIJI(String str) {
        C2185271AXq c2185271AXqLJJLIIJ;
        RedPacketInfoResponse value = LJJIIZI().sl1().getValue();
        if (value != null && (c2185271AXqLJJLIIJ = value.LJJLIIJ()) != null) {
            String strLIZ = C1734090v7M.LIZ(c2185271AXqLJJLIIJ.LIZJ(), c2185271AXqLJJLIIJ.LIZIZ(), LJJIIZI().kl1());
            int iDip2Px = (int) UIUtils.dip2Px(this.a, 242.0f);
            float fMeasureText = LJJIIZ().getPaint().measureText(strLIZ);
            float fMeasureText2 = LJJIIZ().getPaint().measureText(str);
            float fDip2Px = iDip2Px - ((int) UIUtils.dip2Px(this.a, 24.0f));
            if ((fDip2Px - fMeasureText) - fMeasureText2 < 0.0f) {
                LJJIIZ().setWidth((int) (fDip2Px - fMeasureText2));
                LJJIIZ().setSingleLine(true);
                LJJIIZ().setEllipsize(TextUtils.TruncateAt.END);
            }
            LJJIIZ().setText(strLIZ);
            ((TextView) this.h.getValue()).setText(str);
        }
    }

    public final void LJJJ(RedPacketDetailResponse redPacketDetailResponse) {
        if (redPacketDetailResponse.isValid() && redPacketDetailResponse.LJJLIIIJLJLI() == 0) {
            VideoPlayHelper videoPlayHelper = this.r;
            if (videoPlayHelper != null) {
                videoPlayHelper.LJFF();
            }
            this.c.p1(redPacketDetailResponse, new C2184541AUv(this, this.b, LJIIJ(), LJIIIZ(), (View) this.j.getValue(), (View) this.l.getValue(), CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LJJIIJZLJL(), LJJI(), LJJIFFI()}), CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LJJIIJZLJL(), LJJIFFI()}), 512));
            return;
        }
        String bizMsg = redPacketDetailResponse.getBizMsg();
        if (bizMsg == null || bizMsg.length() == 0) {
            bizMsg = C23435090c.LIZ(R.string.__res_0x7f1147ba);
        }
        RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
        FragmentActivity fragmentActivity = this.a;
        redPacketUtils.getClass();
        RedPacketUtils.LJIILJJIL(fragmentActivity, bizMsg, 0);
        C0MRZ.LIZIZ("BaseSpringOpenPanel", "openDetailPanel: detailResponse invalid");
    }

    public final void LJJIJLIJ(String event, String status) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(status, "status");
        C1AYN.LJIJI(event, LJJIIZI().pl1(0, 0), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", status)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseOpenPanel(RedPacketReceiveActivity ctx, ViewGroup container, C1AYC panelHost) {
        super(container, ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(panelHost, "panelHost");
        this.c = panelHost;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 492));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 481));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 478));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 494));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 493));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 491));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 495));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(container, 496));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 479));
        this.f10275m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 480));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 482));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 490));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(ctx, 486));
        this.f10276t = RedPacketReceiveActivity.PanelType.OPEN;
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(ctx, 497));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(ctx, 489));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(ctx, 485));
        this.A = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
        container.setVisibility(0);
    }

    @Override // X.C14VC
    public final void LJFF(String str, boolean z, boolean z2, boolean z3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRedPacketVerifyEnd: ");
        sb.append(str);
        C0MRZ.LIZJ("BaseSpringOpenPanel", StringBuilderCache.release(sb));
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS0S1130000_46(str, z, z3, this, z2, 0));
    }
}

package com.ss.android.ugc.aweme.ad_xplayer_impl.views;

import X.C0XNL;
import X.C12EX;
import X.C1556780qVN;
import X.C1881280ywl;
import X.C1881290ywm;
import X.C19718311yc;
import X.C19766412Ff;
import X.C19766612Fh;
import X.InterfaceC19773912Ic;
import Y.ACListenerS37S0300000_39;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS51S0200000_39;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class AdXPlayerGameTimeOverNativeMask extends LinearLayout {
    public Map<Integer, View> a;
    public Function0<Unit> b;
    public AdDownloadModel c;
    public final C19766412Ff d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdXPlayerGameTimeOverNativeMask(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Function0<Unit> getExitCloudGame() {
        return this.b;
    }

    public final C19766412Ff getMAdModel() {
        return this.d;
    }

    public final void setExitCloudGame(Function0<Unit> function0) {
        this.b = function0;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerGameTimeOverNativeMask", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerGameTimeOverNativeMask_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(String str, String str2) {
        String str3;
        String str4;
        SmartRouter.buildRoute(getContext(), str).open();
        C1556780qVN c1556780qVN = C19718311yc.LIZ;
        JSONObject jSONObject = new JSONObject();
        C1881290ywm c1881290ywm = C1881280ywl.LIZ;
        C19766412Ff c19766412Ff = c1881290ywm.LIZ;
        if (c19766412Ff != null) {
            str3 = c19766412Ff.LJFF;
        } else {
            str3 = null;
        }
        jSONObject.put("log_extra", str3);
        jSONObject.put("refer", str2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("click_type", "xplay");
        jSONObject.put("ad_extra_data", jSONObject2);
        C19766412Ff c19766412Ff2 = c1881290ywm.LIZ;
        if (c19766412Ff2 == null || (str4 = c19766412Ff2.LIZJ) == null) {
            str4 = "0";
        }
        c1556780qVN.onV1Event("landing_ad", "lp_app_dialog_click", jSONObject, str4, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AdXPlayerGameTimeOverNativeMask(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        String str;
        String str2;
        String str3;
        String str4;
        int i2;
        int i3;
        int i4;
        String str5 = null;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        int i5 = 0;
        super(context, attributeSet, 0);
        this.a = new LinkedHashMap();
        C1881290ywm c1881290ywm = C1881280ywl.LIZ;
        C19766412Ff c19766412Ff = c1881290ywm.LIZ;
        this.d = c19766412Ff;
        if (c19766412Ff != null && c19766412Ff.LIZIZ) {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d01d6, this);
        } else {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d01d5, this);
        }
        C19766412Ff c19766412Ff2 = c1881290ywm.LIZ;
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) LIZ(R.id.mkm);
        if (c19766412Ff2 != null) {
            str = c19766412Ff2.LJIIIIZZ;
        } else {
            str = null;
        }
        simpleDraweeView.setImageURI(str);
        TextView textView = (TextView) LIZ(R.id._1o2_res_0x7f0ab41f);
        if (c19766412Ff2 != null) {
            str2 = c19766412Ff2.LJI;
        } else {
            str2 = null;
        }
        textView.setText(str2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._1_i_res_0x7f0ab77d), new ACListenerS40S0100000_2(this, 1408));
        TextView textView2 = (TextView) LIZ(R.id._1ic_res_0x7f0ab310);
        if (c19766412Ff2 != null) {
            str3 = c19766412Ff2.LJIJJLI;
        } else {
            str3 = null;
        }
        textView2.setText(str3);
        TextView textView3 = (TextView) LIZ(R.id._1o5_res_0x7f0ab422);
        String string = getContext().getResources().getString(R.string.__res_0x7f11b997);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Object[] objArr = new Object[1];
        if (c19766412Ff2 != null) {
            str4 = c19766412Ff2.LJJI;
        } else {
            str4 = null;
        }
        objArr[0] = str4;
        String str6 = String.format(string, Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
        textView3.setText(str6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._1o3_res_0x7f0ab420), new ACListenerS51S0200000_39(c19766412Ff2, this, 11));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._1o4_res_0x7f0ab421), new ACListenerS51S0200000_39(c19766412Ff2, this, 12));
        boolean zLIZ = C12EX.LIZ();
        View viewLIZ = LIZ(R.id.pn3);
        if (zLIZ) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        viewLIZ.setVisibility(i2);
        View viewLIZ2 = LIZ(R.id._1ic_res_0x7f0ab310);
        if (zLIZ) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        viewLIZ2.setVisibility(i3);
        LIZ(R.id._1o5_res_0x7f0ab422).setVisibility(zLIZ ? 0 : 8);
        AdDownloadModel adDownloadModelLIZ = C19766612Fh.LIZ(c19766412Ff);
        this.c = adDownloadModelLIZ;
        if (adDownloadModelLIZ != null) {
            adDownloadModelLIZ.setIsShowToast(false);
        }
        TTDownloader tTDownloaderInst = TTDownloader.inst(getContext());
        int iHashCode = LIZ(R.id._16l_res_0x7f0ab6e0).hashCode();
        final TextView textView4 = (TextView) LIZ(R.id._16l_res_0x7f0ab6e0);
        final View viewLIZ3 = LIZ(R.id._34g_res_0x7f0ac329);
        tTDownloaderInst.bind(iHashCode, new DownloadStatusChangeListener(textView4, viewLIZ3) { // from class: X.0YUx
            public final TextView a;
            public final View b;
            public DownloadModel c;

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onIdle() {
                this.a.setBackgroundResource(R.drawable.__res_0x7f0874ed);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadFailed(DownloadShortInfo shortInfo) {
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                TextView textView5 = this.a;
                textView5.setText(textView5.getContext().getString(R.string.__res_0x7f11b9a4));
                this.a.setBackgroundResource(R.drawable.__res_0x7f0874ed);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onInstalled(DownloadShortInfo shortInfo) {
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                TextView textView5 = this.a;
                textView5.setText(textView5.getContext().getString(R.string.__res_0x7f11b9a2));
                this.a.setBackgroundResource(R.drawable.__res_0x7f0874ed);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadFinished(DownloadShortInfo shortInfo) {
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                this.b.setVisibility(8);
                TextView textView5 = this.a;
                textView5.setText(textView5.getContext().getString(R.string.__res_0x7f11b9a1));
                this.a.setBackgroundResource(R.drawable.__res_0x7f0874ed);
            }

            {
                Intrinsics.checkNotNullParameter(textView4, "tvDownload");
                Intrinsics.checkNotNullParameter(viewLIZ3, "vDownloadProgress");
                this.a = textView4;
                this.b = viewLIZ3;
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadPaused(DownloadShortInfo shortInfo, int i6) {
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                TextView textView5 = this.a;
                textView5.setText(textView5.getContext().getString(R.string.__res_0x7f11b9b8));
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                this.c = downloadModel;
                this.a.setBackgroundResource(R.drawable.__res_0x7f0874ee);
                this.b.setVisibility(0);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadActive(DownloadShortInfo shortInfo, int i6) {
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                this.a.setBackgroundResource(R.drawable.__res_0x7f0874ee);
                TextView textView5 = this.a;
                String string2 = textView5.getContext().getString(R.string.__res_0x7f11b9a3);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str7 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(i6)}, 1));
                Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                textView5.setText(str7);
                C678820QdB.LIZJ(this.b, (int) ((i6 / 100.0d) * this.a.getWidth()), 0, 2);
            }
        }, this.c);
        AdDownloadEventConfig adDownloadEventConfigLJ = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().LJ("background", "landing_ad", new JSONObject().put("click_type", "xplay"), true, false);
        InterfaceC19773912Ic downloadDepend = AppDownloadServiceDelegate.LJIIL().getDownloadDepend();
        if (c19766412Ff != null) {
            i4 = c19766412Ff.LJIIIZ;
            i5 = c19766412Ff.LJIIJ;
            str5 = c19766412Ff.LJFF;
        } else {
            i4 = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._16l_res_0x7f0ab6e0), new ACListenerS37S0300000_39(this, adDownloadEventConfigLJ, downloadDepend.LJIJJ(i4, i5, str5), 0));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        final ViewGroup.LayoutParams layoutParams;
        super.onSizeChanged(i, i2, i3, i4);
        C19766412Ff c19766412Ff = C1881280ywl.LIZ.LIZ;
        if (c19766412Ff != null && c19766412Ff.LIZIZ) {
            View viewLIZ = LIZ(R.id.mkm);
            if (viewLIZ != null) {
                layoutParams = viewLIZ.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                if (i > i2) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) UIUtils.dip2Px(getContext(), 60.0f);
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) UIUtils.dip2Px(getContext(), 156.0f);
                }
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.11yd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View viewLIZ2 = this.a.LIZ(R.id.mkm);
                        if (viewLIZ2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ2, layoutParams);
                        }
                        View viewLIZ3 = this.a.LIZ(R.id.mkm);
                        if (viewLIZ3 != null) {
                            viewLIZ3.requestLayout();
                        }
                        View viewLIZ4 = this.a.LIZ(R.id.mkm);
                        if (viewLIZ4 != null) {
                            viewLIZ4.invalidate();
                        }
                    }
                });
            }
        }
    }
}

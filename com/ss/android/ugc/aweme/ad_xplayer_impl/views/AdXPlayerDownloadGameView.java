package com.ss.android.ugc.aweme.ad_xplayer_impl.views;

import X.C0XNL;
import X.C1881280ywl;
import X.C19766412Ff;
import X.C19766612Fh;
import X.InterfaceC19720811z1;
import X.InterfaceC19720911z2;
import X.InterfaceC19773912Ic;
import X.RunnableC19720511yy;
import Y.ACListenerS23S0400000_39;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdXPlayerDownloadGameView extends LinearLayout {
    public Map<Integer, View> a;
    public final TransmitHandler b;
    public InterfaceC19720811z1 c;
    public AdDownloadModel d;
    public InterfaceC19720911z2 e;
    public final RunnableC19720511yy f;

    public final InterfaceC19720911z2 getCallback$ad_xplayer_impl_release() {
        return this.e;
    }

    public final void LIZJ() {
        setTranslationY(getToTransY());
        setTranslationX(0.0f);
    }

    private final float getToTransX() {
        int width = getWidth();
        Intrinsics.checkNotNull(getLayoutParams(), "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        return -(width + ((ViewGroup.MarginLayoutParams) r1).leftMargin);
    }

    private final float getToTransY() {
        int height = getHeight();
        Intrinsics.checkNotNull(getLayoutParams(), "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        return height + ((ViewGroup.MarginLayoutParams) r1).bottomMargin;
    }

    public final void LIZLLL() {
        animate().alpha(0.0f).translationY(getToTransY()).setDuration(300L).withEndAction(new Runnable() { // from class: X.11yz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setAlpha(0.0f);
                this.a.setVisibility(8);
                this.a.LIZJ();
            }
        }).start();
    }

    public final void LIZIZ() {
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        DownloadStatusChangeListener downloadStatusChangeListener = new DownloadStatusChangeListener() { // from class: X.0YW3
            public DownloadModel a;

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onIdle() {
                this.b.LIZ(R.id._3b_res_0x7f0a04ea).setBackgroundResource(R.drawable.__res_0x7f0874ed);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadFailed(DownloadShortInfo shortInfo) {
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                TextView textView = (TextView) this.b.LIZ(R.id._3c_res_0x7f0a04eb);
                if (textView != null) {
                    textView.setText(this.b.getContext().getString(R.string.__res_0x7f11b9a4));
                }
                View viewLIZ = this.b.LIZ(R.id._3b_res_0x7f0a04ea);
                if (viewLIZ != null) {
                    viewLIZ.setBackgroundResource(R.drawable.__res_0x7f0874ed);
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onInstalled(DownloadShortInfo shortInfo) {
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                TextView textView = (TextView) this.b.LIZ(R.id._3c_res_0x7f0a04eb);
                if (textView != null) {
                    textView.setText(this.b.getContext().getString(R.string.__res_0x7f11b9a2));
                }
                View viewLIZ = this.b.LIZ(R.id._3b_res_0x7f0a04ea);
                if (viewLIZ != null) {
                    viewLIZ.setBackgroundResource(R.drawable.__res_0x7f0874ed);
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadFinished(DownloadShortInfo shortInfo) {
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                this.b.LIZ(R.id._3d_res_0x7f0a04ec).setVisibility(8);
                TextView textView = (TextView) this.b.LIZ(R.id._3c_res_0x7f0a04eb);
                if (textView != null) {
                    textView.setText(this.b.getContext().getString(R.string.__res_0x7f11b9a1));
                }
                View viewLIZ = this.b.LIZ(R.id._3b_res_0x7f0a04ea);
                if (viewLIZ != null) {
                    viewLIZ.setBackgroundResource(R.drawable.__res_0x7f0874ed);
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadPaused(DownloadShortInfo shortInfo, int i2) {
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                TextView textView = (TextView) this.b.LIZ(R.id._3c_res_0x7f0a04eb);
                if (textView != null) {
                    textView.setText(this.b.getContext().getString(R.string.__res_0x7f11b9b8));
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                this.a = downloadModel;
                this.b.LIZ(R.id._3b_res_0x7f0a04ea).setBackgroundResource(R.drawable.__res_0x7f0874ee);
                this.b.LIZ(R.id._3d_res_0x7f0a04ec).setVisibility(0);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadActive(DownloadShortInfo shortInfo, int i2) {
                ViewGroup.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                View viewLIZ = this.b.LIZ(R.id._3b_res_0x7f0a04ea);
                if (viewLIZ != null) {
                    viewLIZ.setBackgroundResource(R.drawable.__res_0x7f0874ee);
                }
                TextView textView = (TextView) this.b.LIZ(R.id._3c_res_0x7f0a04eb);
                if (textView != null) {
                    String string = this.b.getContext().getString(R.string.__res_0x7f11b9a3);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str5 = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                    textView.setText(str5);
                }
                int i3 = this.b.LIZ(R.id._3b_res_0x7f0a04ea).getLayoutParams().width;
                View viewLIZ2 = this.b.LIZ(R.id._3d_res_0x7f0a04ec);
                if (viewLIZ2 != null && (layoutParams = viewLIZ2.getLayoutParams()) != null) {
                    layoutParams.width = (int) ((i2 / 100.0d) * i3);
                }
            }
        };
        C19766412Ff c19766412Ff = C1881280ywl.LIZ.LIZ;
        TextView textView = (TextView) LIZ(R.id.jsu);
        String str5 = null;
        if (textView != null) {
            if (c19766412Ff != null) {
                str4 = c19766412Ff.LJI;
            } else {
                str4 = null;
            }
            textView.setText(str4);
        }
        TextView textView2 = (TextView) LIZ(R.id.jtp);
        if (textView2 != null) {
            if (c19766412Ff != null) {
                str3 = c19766412Ff.LJIILJJIL;
            } else {
                str3 = null;
            }
            textView2.setText(str3);
        }
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) LIZ(R.id.jrr);
        if (simpleDraweeView != null) {
            if (c19766412Ff != null) {
                str2 = c19766412Ff.LJIIIIZZ;
            } else {
                str2 = null;
            }
            simpleDraweeView.setImageURI(str2);
        }
        TextView textView3 = (TextView) LIZ(R.id._3c_res_0x7f0a04eb);
        if (textView3 != null) {
            if (c19766412Ff != null) {
                str = c19766412Ff.LJIILLIIL;
            } else {
                str = null;
            }
            textView3.setText(str);
        }
        this.d = C19766612Fh.LIZ(c19766412Ff);
        TTDownloader.inst(getContext()).bind(LIZ(R.id._3b_res_0x7f0a04ea).hashCode(), downloadStatusChangeListener, this.d);
        AdDownloadEventConfig adDownloadEventConfigLJ = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().LJ("button", "landing_ad", new JSONObject().put("click_type", "xplay"), true, false);
        InterfaceC19773912Ic downloadDepend = AppDownloadServiceDelegate.LJIIL().getDownloadDepend();
        int i2 = 0;
        if (c19766412Ff != null) {
            i = c19766412Ff.LJIIIZ;
            i2 = c19766412Ff.LJIIJ;
            str5 = c19766412Ff.LJFF;
        } else {
            i = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id._3b_res_0x7f0a04ea), new ACListenerS23S0400000_39(this, c19766412Ff, adDownloadEventConfigLJ, downloadDepend.LJIJJ(i, i2, str5), 0));
    }

    public final void setAdViewVisibleListener(InterfaceC19720811z1 interfaceC19720811z1) {
        this.c = interfaceC19720811z1;
    }

    public final void setCallback$ad_xplayer_impl_release(InterfaceC19720911z2 interfaceC19720911z2) {
        this.e = interfaceC19720911z2;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerDownloadGameView", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerDownloadGameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdXPlayerDownloadGameView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.a = new LinkedHashMap();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AdXPlayerDownloadGameView_<init>_mHandler");
        this.b = transmitHandler;
        this.f = new RunnableC19720511yy(this, context);
        C19766412Ff c19766412Ff = C1881280ywl.LIZ.LIZ;
        if (c19766412Ff != null && c19766412Ff.LIZIZ) {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d01d3, this);
            setPadding(UIUtils.getStatusBarHeight(context), 0, 0, 0);
        } else {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d01d2, this);
        }
        ImageView imageView = (ImageView) LIZ(R.id.gdm);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        View viewLIZ = LIZ(R.id.gdm);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS41S0100000_3(this, 278));
        }
    }
}

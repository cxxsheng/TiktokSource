package com.ss.android.ugc.aweme.ad_xplayer_impl.push;

import X.C0X1P;
import X.C12GJ;
import X.C12GL;
import X.C1881280ywl;
import X.C19718311yc;
import X.C19766412Ff;
import X.C19768312Fy;
import android.app.Activity;
import android.os.Looper;
import android.os.Message;
import android.util.TypedValue;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.dux.push.DuxPush;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.ugc.aweme.ad_xplayer_impl.experiment.AdPushParamsExperiment;
import com.ss.android.ugc.aweme.ad_xplayer_impl.push.AdPushController;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdPushController implements DownloadStatusChangeListener {
    public Activity a;
    public String b;
    public String c;
    public C12GL d;
    public boolean e;
    public long j;
    public final C12GJ n;
    public String f = "";
    public String g = "";
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(347));
    public int i = 1;
    public final List<SoftReference<DuxPush>> k = new ArrayList();
    public final int l = 1;

    /* renamed from: m, reason: collision with root package name */
    public final int f8521m = 2;

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() {
        this.f = "边下边玩到手机本地，进度不丢失，体验更顺畅";
        this.g = "下载";
        this.i = 1;
    }

    public AdPushController() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.12GJ
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) throws JSONException {
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                AdPushController adPushController = this.r;
                if (i == adPushController.l) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.r.j;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("firstShowTime:");
                    sb.append(this.r.j);
                    sb.append(", interval:");
                    sb.append(jCurrentTimeMillis);
                    ALog.i("AdPushController", StringBuilderCache.release(sb));
                    AdPushController adPushController2 = this.r;
                    if (adPushController2.j > 0 && jCurrentTimeMillis >= ((AdPushParamsExperiment.Data) adPushController2.h.getValue()).getFirst_time_point()) {
                        if (jCurrentTimeMillis < ((AdPushParamsExperiment.Data) this.r.h.getValue()).getSecond_time_point()) {
                            this.r.LIZIZ(true);
                            QmiHandler.removeMessages2(this, this.r.l);
                            AdPushController adPushController3 = this.r;
                            sendEmptyMessageDelayed(adPushController3.l, ((AdPushParamsExperiment.Data) adPushController3.h.getValue()).getSecond_interval());
                            return;
                        }
                        QmiHandler.removeMessages2(this, this.r.l);
                        this.r.LIZIZ(false);
                        return;
                    }
                    this.r.LIZIZ(true);
                    QmiHandler.removeMessages2(this, this.r.l);
                    AdPushController adPushController4 = this.r;
                    sendEmptyMessageDelayed(adPushController4.l, ((AdPushParamsExperiment.Data) adPushController4.h.getValue()).getFirst_interval());
                    return;
                }
                if (i != adPushController.f8521m) {
                    return;
                }
                adPushController.LIZIZ(false);
            }
        };
        QmiHandler.setName2(transmitHandler, "AdPushController_<init>_handler");
        this.n = (C12GJ) transmitHandler;
    }

    public final void LIZ() {
        ALog.i("AdPushController", "dismiss all dux push");
        List<SoftReference<DuxPush>> list = this.k;
        if (list != null) {
            Iterator<SoftReference<DuxPush>> it = list.iterator();
            while (it.hasNext()) {
                DuxPush duxPush = it.next().get();
                if (duxPush != null) {
                    duxPush.LIZ();
                }
            }
        }
        List<SoftReference<DuxPush>> list2 = this.k;
        if (list2 != null) {
            ((ArrayList) list2).clear();
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
        this.f = "边下边玩到手机本地，进度不丢失，体验更顺畅";
        this.g = "下载";
        this.i = 1;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
        this.f = "已下载完成，立即安装到手机，进度不丢失，体验更顺畅！";
        this.g = "安装";
        if (this.i != 4) {
            QmiHandler.removeMessages2(this.n, this.f8521m);
            sendEmptyMessage(this.f8521m);
        }
        this.i = 4;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) {
        this.f = "已完成安装，手机本地体验进度不丢失，游玩更顺畅！";
        this.g = "打开";
        if (this.i != 5) {
            QmiHandler.removeMessages2(this.n, this.f8521m);
            sendEmptyMessage(this.f8521m);
        }
        this.i = 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, X.12GI, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, com.bytedance.dux.push.DuxPush, java.lang.Object] */
    public final void LIZIZ(boolean z) throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        int iLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show, ");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        sb.append(this.f);
        sb.append(", ");
        sb.append(this.g);
        ALog.d("AdPushController", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("show, ");
        sb2.append(this.i);
        ALog.d("AdPushController", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("resume:");
        sb3.append(this.e);
        ALog.i("AdPushController", StringBuilderCache.release(sb3));
        if (this.a == null || (str = this.b) == null || str.length() == 0 || (str2 = this.c) == null || str2.length() == 0 || (str3 = this.f) == null || str3.length() == 0 || (str4 = this.g) == null || str4.length() == 0 || this.i == 2 || !this.e) {
            return;
        }
        C12GL c12gl = this.d;
        if (c12gl != null && !c12gl.isPlaying()) {
            return;
        }
        Activity activity = this.a;
        Intrinsics.checkNotNull(activity);
        C0X1P c0x1p = new C0X1P(activity);
        String str5 = this.c;
        Intrinsics.checkNotNull(str5);
        c0x1p.LJ(str5, this.f);
        String str6 = null;
        RoundedFrameLayout roundedFrameLayout = new RoundedFrameLayout(this.a, null);
        roundedFrameLayout.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(this.a);
        simpleDraweeView.setImageURI(this.b);
        ViewExtensionsKt.clipCorner(simpleDraweeView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        float f = 42;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 8388627);
        float f2 = 12;
        layoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        layoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        roundedFrameLayout.addView(simpleDraweeView, layoutParams);
        c0x1p.LIZLLL = roundedFrameLayout;
        String actionText = this.g;
        Intrinsics.checkNotNullParameter(actionText, "actionText");
        c0x1p.LJI = actionText;
        c0x1p.LJFF = 2;
        c0x1p.LJIIJJI = false;
        c0x1p.LJIIIZ = false;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        c0x1p.LIZLLL(new ALambdaS512S0200000_39(this, (AdPushController) objectRef, (Ref.ObjectRef<DuxPush>) 171));
        ?? LIZ = c0x1p.LIZ();
        objectRef.element = LIZ;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        ?? r1 = new PopupWindow.OnDismissListener() { // from class: X.12GI
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() throws JSONException {
                String str7;
                int iLIZ2;
                PopupWindow.OnDismissListener onDismissListener = objectRef2.element;
                if (onDismissListener != null) {
                    DuxPush duxPush = objectRef.element;
                    duxPush.getClass();
                    duxPush.LJ.remove(onDismissListener);
                }
                C19766412Ff c19766412Ff = C1881280ywl.LIZ.LIZ;
                if (c19766412Ff != null) {
                    str7 = c19766412Ff.LIZJ;
                } else {
                    str7 = null;
                }
                C12GL c12gl2 = this.d;
                if (c12gl2 != null) {
                    iLIZ2 = c12gl2.LIZ();
                } else {
                    iLIZ2 = -1;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("sendBannerDismissEvent, creativeId:");
                sb4.append(str7);
                ALog.i("XPlayerMobHelper", StringBuilderCache.release(sb4));
                if (str7 != null) {
                    JSONObject jSONObjectLIZ = C19768312Fy.LIZ();
                    jSONObjectLIZ.put("download_status", iLIZ2);
                    C19718311yc.LIZ.onV1Event("landing_ad", "cloudgame_track_banner_dismiss", jSONObjectLIZ, str7, null);
                }
            }
        };
        objectRef2.element = r1;
        LIZ.LJ.add(r1);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("duxPush show, ");
        sb4.append(z);
        ALog.i("AdPushController", StringBuilderCache.release(sb4));
        LIZ.LIZIZ();
        List<SoftReference<DuxPush>> list = this.k;
        if (list != null) {
            ((ArrayList) list).add(new SoftReference(LIZ));
        }
        if (z) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AdPushController_show");
            transmitHandler.postDelayed(new Runnable() { // from class: X.12GK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ();
                }
            }, 5000L);
        }
        C19766412Ff c19766412Ff = C1881280ywl.LIZ.LIZ;
        if (c19766412Ff != null) {
            str6 = c19766412Ff.LIZJ;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.j;
        C12GL c12gl2 = this.d;
        if (c12gl2 != null) {
            iLIZ = c12gl2.LIZ();
        } else {
            iLIZ = -1;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("sendBannerShowEvent, creativeId:");
        sb5.append(str6);
        sb5.append(", elapseTime:");
        sb5.append(jCurrentTimeMillis);
        ALog.i("XPlayerMobHelper", StringBuilderCache.release(sb5));
        if (str6 != null) {
            JSONObject jSONObjectLIZ = C19768312Fy.LIZ();
            jSONObjectLIZ.put("elapse_time", jCurrentTimeMillis);
            jSONObjectLIZ.put("download_status", iLIZ);
            C19718311yc.LIZ.onV1Event("landing_ad", "cloudgame_track_banner_exposure", jSONObjectLIZ, str6, null);
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        this.f = "";
        this.g = "";
        this.i = 2;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
        this.f = "边下边玩到手机本地，进度不丢失，体验更顺畅";
        this.g = "继续下载";
        this.i = 3;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
        this.f = "";
        this.g = "";
        this.i = 2;
    }
}

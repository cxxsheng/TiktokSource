package com.ss.android.ugc.aweme.ad_xplayer_impl.views;

import X.C055C;
import X.C0XNL;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AdXPlayerGameExitRetainView extends LinearLayout implements DownloadStatusChangeListener {
    public Map<Integer, View> a;
    public boolean b;
    public C055C c;

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() {
        if (this.b) {
            return;
        }
        TextView textView = (TextView) LIZ(R.id._2uk_res_0x7f0abb49);
        if (textView != null) {
            textView.setText("下载至本地游玩，进度不丢失，体验更顺畅！");
        }
        TextView textView2 = (TextView) LIZ(R.id._16l_res_0x7f0ab6e0);
        if (textView2 != null) {
            textView2.setText("退出并下载");
        }
        View viewLIZ = LIZ(R.id._16l_res_0x7f0ab6e0);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS40S0100000_2(this, 1395));
        }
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

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
        if (this.b) {
            return;
        }
        TextView textView = (TextView) LIZ(R.id._2uk_res_0x7f0abb49);
        if (textView != null) {
            textView.setText("下载至本地游玩，进度不丢失，体验更顺畅！");
        }
        TextView textView2 = (TextView) LIZ(R.id._16l_res_0x7f0ab6e0);
        if (textView2 != null) {
            textView2.setText("退出并下载");
        }
        View viewLIZ = LIZ(R.id._16l_res_0x7f0ab6e0);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS40S0100000_2(this, 1391));
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
        if (this.b) {
            return;
        }
        TextView textView = (TextView) LIZ(R.id._2uk_res_0x7f0abb49);
        if (textView != null) {
            textView.setText("游戏已下载完成，立即安装？");
        }
        TextView textView2 = (TextView) LIZ(R.id._16l_res_0x7f0ab6e0);
        if (textView2 != null) {
            textView2.setText("退出并安装");
        }
        View viewLIZ = LIZ(R.id._16l_res_0x7f0ab6e0);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS40S0100000_2(this, 1392));
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) {
        if (this.b) {
            return;
        }
        TextView textView = (TextView) LIZ(R.id._2uk_res_0x7f0abb49);
        if (textView != null) {
            textView.setText("游戏已安装完成，手机本地继续游玩？");
        }
        TextView textView2 = (TextView) LIZ(R.id._16l_res_0x7f0ab6e0);
        if (textView2 != null) {
            textView2.setText("退出并本地游玩");
        }
        View viewLIZ = LIZ(R.id._16l_res_0x7f0ab6e0);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS40S0100000_2(this, 1396));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerGameExitRetainView", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerGameExitRetainView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdXPlayerGameExitRetainView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d01d4, this);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        if (this.b) {
            return;
        }
        TextView textView = (TextView) LIZ(R.id._2uk_res_0x7f0abb49);
        if (textView != null) {
            textView.setText("游戏马上下载完成，再继续玩一会？");
        }
        TextView textView2 = (TextView) LIZ(R.id._16l_res_0x7f0ab6e0);
        if (textView2 != null) {
            textView2.setText("继续游玩");
        }
        View viewLIZ = LIZ(R.id._16l_res_0x7f0ab6e0);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS40S0100000_2(this, 1390));
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
        if (this.b) {
            return;
        }
        TextView textView = (TextView) LIZ(R.id._2uk_res_0x7f0abb49);
        if (textView != null) {
            textView.setText("下载至本地游玩，进度不丢失，体验更顺畅！");
        }
        TextView textView2 = (TextView) LIZ(R.id._16l_res_0x7f0ab6e0);
        if (textView2 != null) {
            textView2.setText("退出并下载");
        }
        View viewLIZ = LIZ(R.id._16l_res_0x7f0ab6e0);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS40S0100000_2(this, 1393));
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
        if (this.b) {
            return;
        }
        TextView textView = (TextView) LIZ(R.id._2uk_res_0x7f0abb49);
        if (textView != null) {
            textView.setText("游戏马上下载完成，再继续玩一会？");
        }
        TextView textView2 = (TextView) LIZ(R.id._16l_res_0x7f0ab6e0);
        if (textView2 != null) {
            textView2.setText("继续游玩");
        }
        View viewLIZ = LIZ(R.id._16l_res_0x7f0ab6e0);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS40S0100000_2(this, 1394));
        }
    }
}

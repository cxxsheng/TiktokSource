package com.ss.android.ugc.aweme.ad_xplayer_impl.views;

import X.C0XNL;
import X.C12EX;
import X.InterfaceC1296804vb;
import X.InterfaceC1297004vd;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad_xplayer_impl.widgets.CircleIconView;
import com.ss.android.ugc.aweme.ad_xplayer_impl.widgets.MovableDragLayout;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AdXPlayerDockPanelView extends MovableDragLayout implements DownloadStatusChangeListener {
    public Map<Integer, View> h;
    public InterfaceC1296804vb i;
    public int j;
    public int k;
    public int l;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() {
        LJ();
    }

    public final void LIZIZ() {
        View viewLIZ = LIZ(R.id.s2k);
        if (viewLIZ != null) {
            viewLIZ.setVisibility(8);
        }
        View viewLIZ2 = LIZ(R.id.s2h);
        if (viewLIZ2 != null) {
            viewLIZ2.setVisibility(0);
        }
        setBackgroundResource(R.drawable.__res_0x7f08030b);
    }

    public final void LIZJ() {
        View viewLIZ = LIZ(R.id.s2k);
        if (viewLIZ != null) {
            viewLIZ.setVisibility(0);
        }
        View viewLIZ2 = LIZ(R.id.s2h);
        if (viewLIZ2 != null) {
            viewLIZ2.setVisibility(8);
        }
        setBackgroundResource(R.drawable.__res_0x7f08030f);
    }

    public final void LJ() {
        int length;
        AdXPlayerDockPanelExpandView adXPlayerDockPanelExpandView;
        AdXPlayerDockPanelExpandView adXPlayerDockPanelExpandView2 = (AdXPlayerDockPanelExpandView) LIZ(R.id.s2h);
        if (adXPlayerDockPanelExpandView2 != null) {
            String str = adXPlayerDockPanelExpandView2.c;
            if (str != null && (length = str.length()) > 4 && (adXPlayerDockPanelExpandView = (AdXPlayerDockPanelExpandView) adXPlayerDockPanelExpandView2.LIZ(R.id.s2h)) != null) {
                adXPlayerDockPanelExpandView.setWidth((int) UIUtils.dip2Px(adXPlayerDockPanelExpandView2.getContext(), (Math.min(length - 4, 3) * 20.0f) + 130.0f));
            }
            View viewLIZ = adXPlayerDockPanelExpandView2.LIZ(R.id.a1e);
            if (viewLIZ != null) {
                viewLIZ.setBackground(null);
            }
            TextView textView = (TextView) adXPlayerDockPanelExpandView2.LIZ(R.id.a1m);
            if (textView != null) {
                textView.setText(adXPlayerDockPanelExpandView2.c);
            }
            View viewLIZ2 = adXPlayerDockPanelExpandView2.LIZ(R.id.a1m);
            if (viewLIZ2 != null) {
                viewLIZ2.setVisibility(0);
            }
            View viewLIZ3 = adXPlayerDockPanelExpandView2.LIZ(R.id.a0__res_0x7f0a0adb);
            if (viewLIZ3 != null) {
                viewLIZ3.setVisibility(8);
            }
            TextView textView2 = (TextView) adXPlayerDockPanelExpandView2.LIZ(R.id.gel);
            if (textView2 != null) {
                textView2.setText("同步下载");
            }
            TextView textView3 = (TextView) adXPlayerDockPanelExpandView2.LIZ(R.id.ge9);
            if (textView3 != null) {
                textView3.setText("边下边玩到手机，游戏进度不丢失，体验更丝滑");
            }
        }
        View viewLIZ4 = LIZ(R.id.geu);
        if (viewLIZ4 != null) {
            viewLIZ4.setVisibility(8);
        }
        View viewLIZ5 = LIZ(R.id.xw1);
        if (viewLIZ5 != null) {
            viewLIZ5.setVisibility(0);
        }
        CircleIconView circleIconView = (CircleIconView) LIZ(R.id.gfa);
        if (circleIconView != null) {
            circleIconView.LIZ(R.drawable.__res_0x7f080313, "下载");
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
        LJ();
    }

    public final View LIZ(int i) {
        if (this.h == null) {
            this.h = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.h.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.h.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.ad_xplayer_impl.widgets.MovableDragLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerDockPanelView", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerDockPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(int i) {
        AdXPlayerDockPanelExpandView adXPlayerDockPanelExpandView = (AdXPlayerDockPanelExpandView) LIZ(R.id.s2h);
        if (adXPlayerDockPanelExpandView != null) {
            AdXPlayerDockPanelExpandView adXPlayerDockPanelExpandView2 = (AdXPlayerDockPanelExpandView) adXPlayerDockPanelExpandView.LIZ(R.id.s2h);
            if (adXPlayerDockPanelExpandView2 != null) {
                adXPlayerDockPanelExpandView2.setWidth((int) UIUtils.dip2Px(adXPlayerDockPanelExpandView.getContext(), 130.0f));
            }
            View viewLIZ = adXPlayerDockPanelExpandView.LIZ(R.id.a1e);
            if (viewLIZ != null) {
                viewLIZ.setBackground(adXPlayerDockPanelExpandView.getResources().getDrawable(R.drawable.__res_0x7f08030d));
            }
            View viewLIZ2 = adXPlayerDockPanelExpandView.LIZ(R.id.a1m);
            if (viewLIZ2 != null) {
                viewLIZ2.setVisibility(8);
            }
            View viewLIZ3 = adXPlayerDockPanelExpandView.LIZ(R.id.a0__res_0x7f0a0adb);
            if (viewLIZ3 != null) {
                viewLIZ3.setVisibility(0);
            }
            TextView textView = (TextView) adXPlayerDockPanelExpandView.LIZ(R.id.ge__res_0x7f0a2dd2);
            if (textView != null) {
                textView.setText("下载进度");
            }
            TextView textView2 = (TextView) adXPlayerDockPanelExpandView.LIZ(R.id.gd4);
            if (textView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append('%');
                textView2.setText(StringBuilderCache.release(sb));
            }
            TextView textView3 = (TextView) adXPlayerDockPanelExpandView.LIZ(R.id.gel);
            if (textView3 != null) {
                textView3.setText("暂停下载");
            }
            TextView textView4 = (TextView) adXPlayerDockPanelExpandView.LIZ(R.id.ge9);
            if (textView4 != null) {
                textView4.setText("下载后可继续在手机上游玩，不丢失进度");
            }
        }
        View viewLIZ4 = LIZ(R.id.geu);
        if (viewLIZ4 != null) {
            viewLIZ4.setVisibility(0);
        }
        View viewLIZ5 = LIZ(R.id.xw1);
        if (viewLIZ5 != null) {
            viewLIZ5.setVisibility(8);
        }
        AdXPlayerDownloadProgressView adXPlayerDownloadProgressView = (AdXPlayerDownloadProgressView) LIZ(R.id.geu);
        if (adXPlayerDownloadProgressView != null && i >= 0 && i <= 100 && adXPlayerDownloadProgressView.e != i) {
            adXPlayerDownloadProgressView.e = i;
            adXPlayerDownloadProgressView.invalidate();
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
        AdXPlayerDockPanelExpandView adXPlayerDockPanelExpandView = (AdXPlayerDockPanelExpandView) LIZ(R.id.s2h);
        if (adXPlayerDockPanelExpandView != null) {
            AdXPlayerDockPanelExpandView adXPlayerDockPanelExpandView2 = (AdXPlayerDockPanelExpandView) adXPlayerDockPanelExpandView.LIZ(R.id.s2h);
            if (adXPlayerDockPanelExpandView2 != null) {
                adXPlayerDockPanelExpandView2.setWidth((int) UIUtils.dip2Px(adXPlayerDockPanelExpandView.getContext(), 130.0f));
            }
            View viewLIZ = adXPlayerDockPanelExpandView.LIZ(R.id.a1e);
            if (viewLIZ != null) {
                viewLIZ.setBackground(adXPlayerDockPanelExpandView.getResources().getDrawable(R.drawable.__res_0x7f08030d));
            }
            View viewLIZ2 = adXPlayerDockPanelExpandView.LIZ(R.id.a1m);
            if (viewLIZ2 != null) {
                viewLIZ2.setVisibility(8);
            }
            View viewLIZ3 = adXPlayerDockPanelExpandView.LIZ(R.id.a0__res_0x7f0a0adb);
            if (viewLIZ3 != null) {
                viewLIZ3.setVisibility(0);
            }
            TextView textView = (TextView) adXPlayerDockPanelExpandView.LIZ(R.id.ge__res_0x7f0a2dd2);
            if (textView != null) {
                textView.setText("下载完成");
            }
            TextView textView2 = (TextView) adXPlayerDockPanelExpandView.LIZ(R.id.gd4);
            if (textView2 != null) {
                textView2.setText("100%");
            }
            TextView textView3 = (TextView) adXPlayerDockPanelExpandView.LIZ(R.id.gel);
            if (textView3 != null) {
                textView3.setText("立即安装");
            }
            TextView textView4 = (TextView) adXPlayerDockPanelExpandView.LIZ(R.id.ge9);
            if (textView4 != null) {
                textView4.setText("安装到手机后进度不丢失，体验更顺畅");
            }
        }
        View viewLIZ4 = LIZ(R.id.geu);
        if (viewLIZ4 != null) {
            viewLIZ4.setVisibility(8);
        }
        View viewLIZ5 = LIZ(R.id.xw1);
        if (viewLIZ5 != null) {
            viewLIZ5.setVisibility(0);
        }
        CircleIconView circleIconView = (CircleIconView) LIZ(R.id.gfa);
        if (circleIconView != null) {
            circleIconView.LIZ(R.drawable.__res_0x7f080313, "安装");
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) {
        AdXPlayerDockPanelExpandView adXPlayerDockPanelExpandView = (AdXPlayerDockPanelExpandView) LIZ(R.id.s2h);
        if (adXPlayerDockPanelExpandView != null) {
            AdXPlayerDockPanelExpandView adXPlayerDockPanelExpandView2 = (AdXPlayerDockPanelExpandView) adXPlayerDockPanelExpandView.LIZ(R.id.s2h);
            if (adXPlayerDockPanelExpandView2 != null) {
                adXPlayerDockPanelExpandView2.setWidth((int) UIUtils.dip2Px(adXPlayerDockPanelExpandView.getContext(), 130.0f));
            }
            View viewLIZ = adXPlayerDockPanelExpandView.LIZ(R.id.a1e);
            if (viewLIZ != null) {
                viewLIZ.setBackground(null);
            }
            TextView textView = (TextView) adXPlayerDockPanelExpandView.LIZ(R.id.a1m);
            if (textView != null) {
                textView.setText("已安装");
            }
            View viewLIZ2 = adXPlayerDockPanelExpandView.LIZ(R.id.a1m);
            if (viewLIZ2 != null) {
                viewLIZ2.setVisibility(0);
            }
            View viewLIZ3 = adXPlayerDockPanelExpandView.LIZ(R.id.a0__res_0x7f0a0adb);
            if (viewLIZ3 != null) {
                viewLIZ3.setVisibility(8);
            }
            TextView textView2 = (TextView) adXPlayerDockPanelExpandView.LIZ(R.id.gel);
            if (textView2 != null) {
                textView2.setText("手机游玩");
            }
            TextView textView3 = (TextView) adXPlayerDockPanelExpandView.LIZ(R.id.ge9);
            if (textView3 != null) {
                textView3.setText("在手机上继续游玩，游戏进度不丢失，体验更顺畅");
            }
        }
        View viewLIZ4 = LIZ(R.id.geu);
        if (viewLIZ4 != null) {
            viewLIZ4.setVisibility(8);
        }
        View viewLIZ5 = LIZ(R.id.xw1);
        if (viewLIZ5 != null) {
            viewLIZ5.setVisibility(0);
        }
        CircleIconView circleIconView = (CircleIconView) LIZ(R.id.gfa);
        if (circleIconView != null) {
            circleIconView.LIZ(R.drawable.__res_0x7f080313, "打开");
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        LIZLLL(i);
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
        LIZLLL(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdXPlayerDockPanelView(Context context, AttributeSet attributeSet) {
        CircleIconView circleIconView;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = new LinkedHashMap();
        addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d01d1, this, false));
        LIZJ();
        AdXPlayerDownloadProgressView adXPlayerDownloadProgressView = (AdXPlayerDownloadProgressView) LIZ(R.id.geu);
        if (adXPlayerDownloadProgressView != null && (circleIconView = adXPlayerDownloadProgressView.a) != null) {
            circleIconView.LIZ(R.drawable.__res_0x7f080319, "设置");
        }
        CircleIconView circleIconView2 = (CircleIconView) LIZ(R.id.xze);
        if (circleIconView2 != null) {
            circleIconView2.LIZ(R.drawable.__res_0x7f080319, "设置");
        }
        View viewLIZ = LIZ(R.id.geu);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS40S0100000_2(this, 1403));
        }
        View viewLIZ2 = LIZ(R.id.xze);
        if (viewLIZ2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ2, new ACListenerS40S0100000_2(this, 1404));
        }
        View viewLIZ3 = LIZ(R.id.gfa);
        if (viewLIZ3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ3, new ACListenerS40S0100000_2(this, 1405));
        }
        AdXPlayerDockPanelExpandView adXPlayerDockPanelExpandView = (AdXPlayerDockPanelExpandView) LIZ(R.id.s2h);
        if (adXPlayerDockPanelExpandView != null) {
            adXPlayerDockPanelExpandView.setListener(new InterfaceC1297004vd() { // from class: X.04vc
                @Override // X.InterfaceC1297004vd
                public final void onFold() {
                    this.LIZ.LIZJ();
                }

                @Override // X.InterfaceC1297004vd
                public final void LIZ() {
                    InterfaceC1296804vb interfaceC1296804vb = this.LIZ.i;
                    if (interfaceC1296804vb != null) {
                        interfaceC1296804vb.LIZ();
                    }
                }

                @Override // X.InterfaceC1297004vd
                public final void onExit() {
                    InterfaceC1296804vb interfaceC1296804vb = this.LIZ.i;
                    if (interfaceC1296804vb != null) {
                        interfaceC1296804vb.onExit();
                    }
                }
            });
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int[] iArrLJI = C12EX.LJI(context2);
        this.j = iArrLJI[0];
        this.k = iArrLJI[1];
        this.l = StatusBarUtils.getStatusBarHeight(getContext());
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
        AdXPlayerDockPanelExpandView adXPlayerDockPanelExpandView = (AdXPlayerDockPanelExpandView) LIZ(R.id.s2h);
        if (adXPlayerDockPanelExpandView != null) {
            AdXPlayerDockPanelExpandView adXPlayerDockPanelExpandView2 = (AdXPlayerDockPanelExpandView) adXPlayerDockPanelExpandView.LIZ(R.id.s2h);
            if (adXPlayerDockPanelExpandView2 != null) {
                adXPlayerDockPanelExpandView2.setWidth((int) UIUtils.dip2Px(adXPlayerDockPanelExpandView.getContext(), 130.0f));
            }
            View viewLIZ = adXPlayerDockPanelExpandView.LIZ(R.id.a1e);
            if (viewLIZ != null) {
                viewLIZ.setBackground(adXPlayerDockPanelExpandView.getResources().getDrawable(R.drawable.__res_0x7f08030d));
            }
            View viewLIZ2 = adXPlayerDockPanelExpandView.LIZ(R.id.a1m);
            if (viewLIZ2 != null) {
                viewLIZ2.setVisibility(8);
            }
            View viewLIZ3 = adXPlayerDockPanelExpandView.LIZ(R.id.a0__res_0x7f0a0adb);
            if (viewLIZ3 != null) {
                viewLIZ3.setVisibility(0);
            }
            TextView textView = (TextView) adXPlayerDockPanelExpandView.LIZ(R.id.ge__res_0x7f0a2dd2);
            if (textView != null) {
                textView.setText("下载进度");
            }
            TextView textView2 = (TextView) adXPlayerDockPanelExpandView.LIZ(R.id.gd4);
            if (textView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append('%');
                textView2.setText(StringBuilderCache.release(sb));
            }
            TextView textView3 = (TextView) adXPlayerDockPanelExpandView.LIZ(R.id.gel);
            if (textView3 != null) {
                textView3.setText("继续下载");
            }
            TextView textView4 = (TextView) adXPlayerDockPanelExpandView.LIZ(R.id.ge9);
            if (textView4 != null) {
                textView4.setText("下载后可继续在手机上游玩，不丢失进度");
            }
        }
        View viewLIZ4 = LIZ(R.id.geu);
        if (viewLIZ4 != null) {
            viewLIZ4.setVisibility(8);
        }
        View viewLIZ5 = LIZ(R.id.xw1);
        if (viewLIZ5 != null) {
            viewLIZ5.setVisibility(0);
        }
        CircleIconView circleIconView = (CircleIconView) LIZ(R.id.gfa);
        if (circleIconView != null) {
            circleIconView.LIZ(R.drawable.__res_0x7f080313, "下载");
        }
    }
}

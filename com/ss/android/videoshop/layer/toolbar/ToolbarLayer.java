package com.ss.android.videoshop.layer.toolbar;

import X.C21413018kH;
import X.C21413318kK;
import X.InterfaceC836710WlG;
import X.ViewOnClickListenerC21413118kI;
import android.content.Context;
import android.os.Message;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.videoshop.api.LayerStateInquirer;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.event.BufferUpdateEvent;
import com.ss.android.videoshop.event.CommonLayerEvent;
import com.ss.android.videoshop.event.FullScreenChangeEvent;
import com.ss.android.videoshop.event.IVideoLayerEvent;
import com.ss.android.videoshop.event.ProgressChangeEvent;
import com.ss.android.videoshop.layer.ILayerHost;
import com.ss.android.videoshop.layer.stub.BaseVideoLayer;
import com.ss.android.videoshop.layer.widget.SSSeekBar;
import com.ss.android.videoshop.utils.TimeUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: classes40.dex */
public final class ToolbarLayer extends BaseVideoLayer implements InterfaceC836710WlG {
    public boolean a;
    public ViewOnClickListenerC21413118kI b;
    public final ArrayList<Integer> c = new ArrayList<Integer>() { // from class: com.ss.android.videoshop.layer.toolbar.ToolbarLayer.1
        {
            add(101);
            add(106);
            add(104);
            add(107);
            add(109);
            add(108);
            add(Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT));
            add(102);
            add(300);
            add(304);
            add(100);
            add(116);
            add(1004);
        }
    };
    public final C21413318kK d = new LayerStateInquirer() { // from class: X.18kK
    };

    @Override // com.ss.android.videoshop.layer.stub.BaseVideoLayer, com.ss.android.videoshop.layer.ILayer
    public final LayerStateInquirer getLayerStateInquirer() {
        return this.d;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public final ArrayList<Integer> getSupportEvents() {
        return this.c;
    }

    @Override // com.ss.android.videoshop.layer.ILayer
    public final int getZIndex() {
        return C21413018kH.LIZIZ;
    }

    public final void LIZLLL() {
        WeakHandler weakHandler = this.handler;
        if (weakHandler != null) {
            QmiHandler.removeMessages2(weakHandler, 1001);
        }
    }

    public final void LIZJ() {
        WeakHandler weakHandler = this.handler;
        if (weakHandler != null) {
            QmiHandler.removeMessages2(weakHandler, 1001);
            this.handler.sendMessageDelayed(this.handler.obtainMessage(1001), PageSessionHandleDelay.DEFAULT);
        }
    }

    @Override // com.ss.android.videoshop.layer.stub.BaseVideoLayer, com.ss.android.videoshop.layer.ILayer
    public final void onUnregister(ILayerHost iLayerHost) {
        super.onUnregister(iLayerHost);
        ViewOnClickListenerC21413118kI viewOnClickListenerC21413118kI = this.b;
        if (viewOnClickListenerC21413118kI != null) {
            viewOnClickListenerC21413118kI.setCallback(null);
        }
    }

    public final long LJ(float f) {
        VideoStateInquirer videoStateInquirer = getVideoStateInquirer();
        if (videoStateInquirer == null) {
            return 0L;
        }
        if (videoStateInquirer.getDuration() <= 0) {
            return 0L;
        }
        return (int) (((f * r1) * 1.0f) / 100.0f);
    }

    @Override // com.ss.android.videoshop.layer.stub.BaseVideoLayer, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        super.handleMsg(message);
        int i = message.what;
        if (i != 1001) {
            if (i == 1002) {
                LJFF(true);
                return;
            }
            return;
        }
        LJFF(false);
    }

    public final void LJFF(boolean z) {
        int i;
        VideoStateInquirer videoStateInquirer;
        this.a = z;
        this.b.LIZIZ(z);
        if (z && (videoStateInquirer = getVideoStateInquirer()) != null) {
            if (videoStateInquirer.isPlaying()) {
                LIZJ();
            } else {
                LIZLLL();
            }
        }
        if (z) {
            i = 1000;
        } else {
            i = 1001;
        }
        notifyEvent(new CommonLayerEvent(i));
    }

    @Override // com.ss.android.videoshop.layer.stub.BaseVideoLayer, com.ss.android.videoshop.layer.ILayer
    public final boolean handleVideoEvent(IVideoLayerEvent iVideoLayerEvent) {
        if (iVideoLayerEvent != null) {
            int type = iVideoLayerEvent.getType();
            if (type != 101) {
                if (type != 102) {
                    if (type != 200) {
                        if (type != 300) {
                            if (type != 304) {
                                if (type != 1004) {
                                    switch (type) {
                                        case 104:
                                            this.b.LJ();
                                            LIZJ();
                                            break;
                                        case 105:
                                            this.b.LJ();
                                            break;
                                        case 106:
                                            LIZLLL();
                                            this.b.LJ();
                                            break;
                                        case 107:
                                            LJFF(false);
                                            break;
                                        case 108:
                                            int percent = ((BufferUpdateEvent) iVideoLayerEvent).getPercent();
                                            ViewOnClickListenerC21413118kI viewOnClickListenerC21413118kI = this.b;
                                            if (viewOnClickListenerC21413118kI != null) {
                                                SSSeekBar sSSeekBar = viewOnClickListenerC21413118kI.f4475m;
                                                if (sSSeekBar != null) {
                                                    sSSeekBar.setSecondaryProgress(percent);
                                                }
                                                SSSeekBar sSSeekBar2 = viewOnClickListenerC21413118kI.n;
                                                if (sSSeekBar2 != null) {
                                                    sSSeekBar2.setSecondaryProgress(percent);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                } else {
                                    LJFF(false);
                                }
                            } else {
                                VideoStateInquirer videoStateInquirer = getVideoStateInquirer();
                                if (videoStateInquirer != null && (videoStateInquirer.isPlaying() || videoStateInquirer.isPaused())) {
                                    LJFF(!this.a);
                                }
                            }
                        } else {
                            boolean zIsFullScreen = ((FullScreenChangeEvent) iVideoLayerEvent).isFullScreen();
                            ViewOnClickListenerC21413118kI viewOnClickListenerC21413118kI2 = this.b;
                            if (zIsFullScreen) {
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.l, 0);
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.f, 0);
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.g, 0);
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.h, 0);
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.n, 0);
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.k, 0);
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.i, 8);
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.a, 8);
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.o, 0);
                                viewOnClickListenerC21413118kI2.LIZJ();
                                String str = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
                                TextView textView = viewOnClickListenerC21413118kI2.q;
                                if (textView != null) {
                                    textView.setText(str);
                                }
                                TextView textView2 = viewOnClickListenerC21413118kI2.c;
                                if (textView2 != null) {
                                    textView2.setMaxLines(1);
                                }
                                UIUtils.updateLayoutMargin(viewOnClickListenerC21413118kI2.c, -3, (int) UIUtils.dip2Px(viewOnClickListenerC21413118kI2.getContext(), 20.0f), (int) UIUtils.dip2Px(viewOnClickListenerC21413118kI2.getContext(), 60.0f), -3);
                                viewOnClickListenerC21413118kI2.LIZLLL();
                                viewOnClickListenerC21413118kI2.LJFF();
                            } else {
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.l, 8);
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.f, 8);
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.g, 8);
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.h, 8);
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.n, 8);
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.k, 8);
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.i, 0);
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.o, 8);
                                UIUtils.setViewVisibility(viewOnClickListenerC21413118kI2.a, 0);
                                TextView textView3 = viewOnClickListenerC21413118kI2.c;
                                if (textView3 != null) {
                                    textView3.setMaxLines(2);
                                }
                                UIUtils.updateLayoutMargin(viewOnClickListenerC21413118kI2.c, -3, (int) UIUtils.dip2Px(viewOnClickListenerC21413118kI2.getContext(), 6.0f), (int) UIUtils.dip2Px(viewOnClickListenerC21413118kI2.getContext(), 12.0f), -3);
                            }
                        }
                    } else {
                        ProgressChangeEvent progressChangeEvent = (ProgressChangeEvent) iVideoLayerEvent;
                        long position = progressChangeEvent.getPosition();
                        long duration = progressChangeEvent.getDuration();
                        ViewOnClickListenerC21413118kI viewOnClickListenerC21413118kI3 = this.b;
                        if (viewOnClickListenerC21413118kI3 != null) {
                            TextView textView4 = viewOnClickListenerC21413118kI3.e;
                            if (textView4 != null) {
                                textView4.setText(TimeUtils.milliSecondsToTimer(duration));
                            }
                            TextView textView5 = viewOnClickListenerC21413118kI3.d;
                            if (textView5 != null && !viewOnClickListenerC21413118kI3.s) {
                                textView5.setText(TimeUtils.milliSecondsToTimer(position));
                            }
                            SSSeekBar sSSeekBar3 = viewOnClickListenerC21413118kI3.f4475m;
                            if (sSSeekBar3 != null && !viewOnClickListenerC21413118kI3.s) {
                                sSSeekBar3.setProgress(TimeUtils.timeToPercent(position, duration));
                            }
                            SSSeekBar sSSeekBar4 = viewOnClickListenerC21413118kI3.n;
                            if (sSSeekBar4 != null && !viewOnClickListenerC21413118kI3.s) {
                                sSSeekBar4.setProgress(TimeUtils.timeToPercent(position, duration));
                            }
                            TextView textView6 = viewOnClickListenerC21413118kI3.f;
                            if (textView6 != null && !viewOnClickListenerC21413118kI3.s) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(TimeUtils.milliSecondsToTimer(position));
                                sb.append("/");
                                sb.append(TimeUtils.milliSecondsToTimer(duration));
                                textView6.setText(StringBuilderCache.release(sb));
                            }
                        }
                    }
                } else {
                    LJFF(false);
                }
            } else {
                LJFF(false);
                ViewOnClickListenerC21413118kI viewOnClickListenerC21413118kI4 = this.b;
                if (viewOnClickListenerC21413118kI4 != null && viewOnClickListenerC21413118kI4.v != null) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(viewOnClickListenerC21413118kI4.getContext(), viewOnClickListenerC21413118kI4.v);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.videoshop.lay1.to.ToolbarLayout", "unRegisterBatteryLevel", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    viewOnClickListenerC21413118kI4.v = null;
                }
            }
        }
        return super.handleVideoEvent(iVideoLayerEvent);
    }

    @Override // com.ss.android.videoshop.layer.stub.BaseVideoLayer, com.ss.android.videoshop.layer.ILayer
    public final List<Pair<View, RelativeLayout.LayoutParams>> onCreateView(Context context, LayoutInflater layoutInflater) {
        if (context != null && layoutInflater != null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            if (this.b == null) {
                ViewOnClickListenerC21413118kI viewOnClickListenerC21413118kI = new ViewOnClickListenerC21413118kI(context);
                this.b = viewOnClickListenerC21413118kI;
                viewOnClickListenerC21413118kI.setCallback(this);
            }
            return Collections.singletonList(new Pair(this.b, layoutParams));
        }
        return null;
    }
}

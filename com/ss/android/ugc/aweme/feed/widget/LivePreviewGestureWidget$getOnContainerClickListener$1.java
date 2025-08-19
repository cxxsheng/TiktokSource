package com.ss.android.ugc.aweme.feed.widget;

import X.C0XNL;
import X.InterfaceC1162304Zu;
import X.InterfaceC917280Zrv;
import Y.AConsumerS109S0100000_22;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.base.LivePreviewInteractConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.livesdk.preview.merge.MergeDataContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.widget.interactwidget.PreviewInteractGroupWidget;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePreviewGestureWidget$getOnContainerClickListener$1 implements View.OnClickListener {
    public final /* synthetic */ LivePreviewGestureWidget a;

    public LivePreviewGestureWidget$getOnContainerClickListener$1(LivePreviewGestureWidget livePreviewGestureWidget) {
        this.a = livePreviewGestureWidget;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, LivePreviewGestureWidget$getOnContainerClickListener$1.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(LivePreviewGestureWidget$getOnContainerClickListener$1 livePreviewGestureWidget$getOnContainerClickListener$1, View view) {
        LivePreviewGestureWidget livePreviewGestureWidget;
        MotionEvent motionEvent;
        boolean z;
        livePreviewGestureWidget$getOnContainerClickListener$1.getClass();
        LivePreviewInteractConfig livePreviewInteractConfig = PreviewInteractGroupWidget.p;
        String simpleName = null;
        if (livePreviewInteractConfig.getEnable() && (motionEvent = (livePreviewGestureWidget = livePreviewGestureWidget$getOnContainerClickListener$1.a).y) != null) {
            boolean z2 = true;
            boolean zLIZIZ = false;
            if (livePreviewGestureWidget.Eh().fl1().getValue().intValue() != 0) {
                z = true;
            } else {
                z = false;
            }
            boolean zLIZJ = livePreviewInteractConfig.LIZJ();
            InterfaceC917280Zrv interfaceC917280Zrv = livePreviewGestureWidget.Eh().u;
            if (interfaceC917280Zrv != null) {
                if (!z || !zLIZJ) {
                    z2 = false;
                }
                zLIZIZ = interfaceC917280Zrv.LIZIZ(motionEvent, z2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preview gesture click, isMuteShow = ");
            sb.append(z);
            sb.append(", isHorizontal = ");
            sb.append(zLIZJ);
            sb.append(", isLikeConsume = ");
            sb.append(zLIZIZ);
            ALogger.i("preview_digg", StringBuilderCache.release(sb));
            if (!zLIZIZ) {
                Disposable disposable = livePreviewGestureWidget.z;
                if (disposable != null) {
                    disposable.dispose();
                }
                livePreviewGestureWidget.z = Observable.timer(300L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(livePreviewGestureWidget, view, 94), 158));
            } else {
                MergeDataContext mergeContext = livePreviewGestureWidget.getMergeContext();
                ((InterfaceC1162304Zu) mergeContext.v.LIZ(mergeContext, MergeDataContext.y[5])).setValue(Unit.INSTANCE);
                Disposable disposable2 = livePreviewGestureWidget.z;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                livePreviewGestureWidget.z = null;
            }
        } else {
            LivePreviewGestureWidget livePreviewGestureWidget2 = livePreviewGestureWidget$getOnContainerClickListener$1.a;
            Intrinsics.checkNotNull(view);
            livePreviewGestureWidget2.Li(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(livePreviewGestureWidget$getOnContainerClickListener$1.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.LivePreviewGestureWidget$getOnContainerClickListener$1", "com_ss_android_ugc_aweme_feed_widget_LivePreviewGestureWidget$getOnContainerClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}

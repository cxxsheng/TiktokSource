package com.bytedance.android.livesdk.livecommerce.playback.bottom;

import X.C0OF1;
import X.C0OF2;
import X.C0OF5;
import X.C0OF8;
import X.C0OG0;
import X.C2308241FGp;
import X.C2330211G3c;
import X.C321390Cc2;
import X.C620230OEg;
import Y.ATListenerS621S0100000_14;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import com.bytedance.android.livesdk.livecommerce.playback.utils.ExplainPlaybackUtils;
import com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoViewModel;
import com.bytedance.android.livesdk.livecommerce.playback.widget.VideoPlaybackSeekBar;
import com.bytedance.android.ui.base.widget.button.CornersButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ExplainPlaybackBottomPresenter extends QFragmentPresenter implements SeekBar.OnSeekBarChangeListener {
    public ExplainPlaybackVideoViewModel a;
    public boolean b;
    public final Lazy c;
    public View d;

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        this.b = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackBottomPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 137));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        float progress;
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel = this.a;
        if (explainPlaybackVideoViewModel != null) {
            C2330211G3c.LIZLLL(explainPlaybackVideoViewModel, C0OF8.LIZ);
        }
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel2 = this.a;
        if (explainPlaybackVideoViewModel2 != null) {
            if (seekBar != null) {
                progress = seekBar.getProgress();
            } else {
                progress = 0.0f;
            }
            C2330211G3c.LIZLLL(explainPlaybackVideoViewModel2, new C0OF5(progress));
        }
        C0OG0 c0og0 = C0OG0.LIZ;
        HashMap map = new HashMap();
        map.put("ecom_entrance_form", "replay_popup_card");
        c0og0.getClass();
        C0OG0.LIZJ("livesdk_explain_replay_schedule_use", null, null, map);
        this.b = false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.a = (ExplainPlaybackVideoViewModel) getQContext().vmOfFragment(ExplainPlaybackVideoViewModel.class);
        final VideoPlaybackSeekBar videoPlaybackSeekBar = (VideoPlaybackSeekBar) getQuery().find(R.id.eg2).view();
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel = this.a;
        if (explainPlaybackVideoViewModel != null) {
            C2308241FGp.LIZ(explainPlaybackVideoViewModel, C620230OEg.LIZ(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.bottom.ExplainPlaybackBottomPresenter.onBind.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0OF2) obj).LIZ;
                }
            }, new ALambdaS487S0200000_14(this, videoPlaybackSeekBar, 22));
        }
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel2 = this.a;
        if (explainPlaybackVideoViewModel2 != null) {
            C2308241FGp.LIZ(explainPlaybackVideoViewModel2, C620230OEg.LIZ(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.bottom.ExplainPlaybackBottomPresenter.onBind.3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0OF2) obj).LIZIZ;
                }
            }, new ALambdaS487S0200000_14(this, videoPlaybackSeekBar, 23));
        }
        videoPlaybackSeekBar.setOnSeekBarChangeListener(this);
        TimonTransmit.android_view_View_post(videoPlaybackSeekBar, new Runnable() { // from class: X.0OF0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                VideoPlaybackSeekBar videoPlaybackSeekBar2 = videoPlaybackSeekBar;
                Object parent = videoPlaybackSeekBar2.getParent();
                if ((parent instanceof View) && (view = (View) parent) != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS621S0100000_14(videoPlaybackSeekBar2, 3));
                }
            }
        });
        CornersButton cornersButton = (CornersButton) getQuery().find(R.id.tv_speed).view();
        C321390Cc2.LIZIZ(cornersButton, 500L, null, new ALambdaS898S0100000_14(this, 81));
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel3 = this.a;
        if (explainPlaybackVideoViewModel3 != null && explainPlaybackVideoViewModel3.e) {
            cornersButton.setVisibility(0);
        } else {
            cornersButton.setVisibility(8);
        }
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel4 = this.a;
        if (explainPlaybackVideoViewModel4 != null) {
            C2308241FGp.LIZ(explainPlaybackVideoViewModel4, C620230OEg.LIZ(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.bottom.ExplainPlaybackBottomPresenter$bindSpeedView$2
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Float.valueOf(((C0OF2) obj).LIZJ);
                }
            }, new ALambdaS480S0200000_7(cornersButton, this, 16));
        }
        C2308241FGp.LIZ((QStateViewModel) this.c.getValue(), C620230OEg.LIZ(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.bottom.ExplainPlaybackBottomPresenter$bindBottomEnterLiveView$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0OF1) obj).LJIIIIZZ;
            }
        }, new ALambdaS898S0100000_14(this, 80));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel;
        C0OF2 c0of2Yk1;
        Integer num;
        if (z && (explainPlaybackVideoViewModel = this.a) != null && (c0of2Yk1 = explainPlaybackVideoViewModel.Yk1()) != null && (num = c0of2Yk1.LIZIZ) != null) {
            num.intValue();
            ((TextView) getQuery().find(R.id.egx).view()).setText(ExplainPlaybackUtils.LIZJ(i, getQContext().context()));
            ((ProgressBar) getQuery().find(R.id.eg2).view()).setProgress(i);
        }
    }
}

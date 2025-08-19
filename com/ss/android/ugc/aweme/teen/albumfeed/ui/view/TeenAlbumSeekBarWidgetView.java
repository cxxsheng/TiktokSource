package com.ss.android.ugc.aweme.teen.albumfeed.ui.view;

import X.C09BC;
import X.C1309370k4K;
import X.C1318760kJT;
import X.InterfaceC1309350k4I;
import android.view.View;
import android.widget.SeekBar;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.teen.albumfeed.viewmodel.TeenAlbumActivityVM;
import com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar.TeenCustomizedUISeekBar;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar.TeenSeekBarState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenAlbumSeekBarWidgetView extends TeenSeekBarWidgetView {
    public boolean H;
    public final Lazy I;

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView
    public final long LJIILL() {
        return 5000L;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView
    public final void LJIJJLI() {
        if (!this.H) {
            super.LJIJJLI();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView
    public final boolean LJIJJ() {
        Aweme aweme = this.d;
        if (aweme != null) {
            return C1309370k4K.LJI(aweme, true);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView
    public final void LJIILLIIL() {
        int duration;
        Video video;
        LJIIZILJ();
        View view = this.f12923m;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.f12923m;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        if (LJIJJ()) {
            TeenCustomizedUISeekBar teenCustomizedUISeekBar = this.s;
            if (teenCustomizedUISeekBar != null) {
                Aweme aweme = this.d;
                if (aweme != null && (video = aweme.getVideo()) != null) {
                    duration = video.getDuration();
                } else {
                    duration = 100;
                }
                teenCustomizedUISeekBar.setMax(duration);
            }
            TeenCustomizedUISeekBar teenCustomizedUISeekBar2 = this.s;
            if (teenCustomizedUISeekBar2 != null) {
                teenCustomizedUISeekBar2.setProgress(0);
            }
            ViewUtils.LJIILIIL(this.s, 0);
            ViewUtils.LJIILIIL(this.n, 0);
            return;
        }
        ViewUtils.LJIILIIL(this.s, 8);
        ViewUtils.LJIILIIL(this.n, 8);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((C09BC) obj);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView, android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        MutableLiveData<Boolean> mutableLiveData;
        super.onStartTrackingTouch(seekBar);
        TeenAlbumActivityVM teenAlbumActivityVM = (TeenAlbumActivityVM) this.I.getValue();
        if (teenAlbumActivityVM != null && (mutableLiveData = teenAlbumActivityVM.o) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView, android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        MutableLiveData<Boolean> mutableLiveData;
        super.onStopTrackingTouch(seekBar);
        TeenAlbumActivityVM teenAlbumActivityVM = (TeenAlbumActivityVM) this.I.getValue();
        if (teenAlbumActivityVM != null && (mutableLiveData = teenAlbumActivityVM.p) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView, X.AbstractC1309630k4k
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
        super.LJIIIZ(c1318760kJT);
        c1318760kJT.al1("view_pager_scroll_start", this, false);
        c1318760kJT.al1("view_pager_scroll_end", this, false);
        c1318760kJT.al1("video_play_completed", this, false);
        c1318760kJT.al1("on_seek_start", this, false);
        c1318760kJT.al1("on_seek_end", this, false);
        c1318760kJT.al1("on_first_frame_render", this, false);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView
    /* renamed from: LJIJ */
    public final void onChanged(C09BC c09bc) {
        TeenCustomizedUISeekBar teenCustomizedUISeekBar;
        TeenCustomizedUISeekBar teenCustomizedUISeekBar2;
        if (c09bc == null) {
            return;
        }
        String str = c09bc.LIZ;
        Object obj = null;
        switch (str.hashCode()) {
            case -1731745070:
                if (!str.equals("on_video_pause")) {
                    return;
                }
                View view = this.f12923m;
                if (view != null) {
                    TimonTransmit.android_view_View_removeCallbacks(view, this.G);
                }
                TeenCustomizedUISeekBar teenCustomizedUISeekBar3 = this.s;
                if (teenCustomizedUISeekBar3 == null) {
                    return;
                }
                teenCustomizedUISeekBar3.LIZLLL(TeenSeekBarState.Action.PAUSE);
                return;
            case -1429695297:
                if (!str.equals("view_pager_scroll_end")) {
                    return;
                }
                View view2 = this.f12923m;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = this.f12923m;
                if (view3 == null) {
                    return;
                }
                view3.setAlpha(1.0f);
                return;
            case -1121670825:
                if (!str.equals("on_play_progress_change")) {
                    return;
                }
                Object obj2 = c09bc.LIZIZ;
                if (obj2 != null) {
                    obj = obj2;
                }
                Long l = (Long) obj;
                if (l == null) {
                    return;
                }
                long jLongValue = l.longValue();
                if (!LJIJJ() || this.E || (teenCustomizedUISeekBar2 = this.s) == null) {
                    return;
                }
                teenCustomizedUISeekBar2.setProgress((int) jLongValue);
                return;
            case -947660556:
                if (!str.equals("on_seek_end")) {
                    return;
                }
                this.H = false;
                return;
            case -659563465:
                if (!str.equals("on_first_frame_render")) {
                    return;
                }
                LJIL();
                return;
            case -301890681:
                if (!str.equals("stop_animation")) {
                    return;
                }
                LJIILIIL();
                return;
            case -260014268:
                if (!str.equals("video_play_completed")) {
                    return;
                }
                break;
            case -155618757:
                if (!str.equals("on_seek_start")) {
                    return;
                }
                this.H = true;
                return;
            case -80275134:
                if (!str.equals("on_buffering")) {
                    return;
                }
                Object obj3 = c09bc.LIZIZ;
                if (obj3 != null) {
                    obj = obj3;
                }
                Boolean bool = (Boolean) obj;
                if (bool == null) {
                    return;
                }
                if (bool.booleanValue()) {
                    LJIJJLI();
                    return;
                } else {
                    LJIL();
                    return;
                }
            case 275002830:
                if (!str.equals("on_playing") || (teenCustomizedUISeekBar = this.s) == null) {
                    return;
                }
                teenCustomizedUISeekBar.LIZLLL(TeenSeekBarState.Action.RESUME);
                return;
            case 350216171:
                if (!str.equals("on_page_selected")) {
                    return;
                }
                LJIILLIIL();
                LJIJJLI();
                return;
            case 365975880:
                if (!str.equals("on_play_failed")) {
                    return;
                }
                LJIL();
                return;
            case 465463110:
                if (!str.equals("view_pager_scroll_start")) {
                    return;
                }
                break;
            case 1628582276:
                if (!str.equals("on_page_unselected")) {
                    return;
                }
                LJIL();
                return;
            default:
                return;
        }
        View view4 = this.f12923m;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = this.f12923m;
        if (view5 == null) {
            return;
        }
        view5.setAlpha(0.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenAlbumSeekBarWidgetView(View view, InterfaceC1309350k4I interfaceC1309350k4I) {
        super(view, interfaceC1309350k4I, 12);
        Intrinsics.checkNotNullParameter(view, "view");
        this.I = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 688));
    }
}

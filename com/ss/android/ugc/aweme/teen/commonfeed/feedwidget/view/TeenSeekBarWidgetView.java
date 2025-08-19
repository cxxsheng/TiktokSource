package com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view;

import X.AbstractC1309630k4k;
import X.C08SS;
import X.C09BC;
import X.C0X0H;
import X.C1306820k0D;
import X.C1309300k4D;
import X.C1309370k4K;
import X.C1309640k4l;
import X.C1318760kJT;
import X.C14HE;
import X.C920003bv;
import X.InterfaceC1309030k3m;
import X.InterfaceC1309350k4I;
import X.InterfaceC2362521HTj;
import X.InterfaceC544290LGe;
import X.RunnableC1309290k4C;
import Y.AConsumerS115S0100000_28;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.widget.LineProgressBar;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.view.TeenAlbumSeekBarWidgetView;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar.RoundImageView;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar.TeenCustomizedUISeekBar;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.seekbar.TeenSeekBarState;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS42S0001000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class TeenSeekBarWidgetView extends AbstractC1309630k4k implements C0X0H, Observer<C09BC>, InterfaceC2362521HTj {
    public DmtTextView A;
    public DmtTextView B;
    public View C;
    public int D;
    public boolean E;
    public long F;
    public final RunnableC1309290k4C G;
    public final InterfaceC1309350k4I j;
    public final int k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public View f12923m;
    public ViewGroup n;
    public LineProgressBar o;
    public View p;
    public View q;
    public View r;
    public TeenCustomizedUISeekBar s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12924t;
    public RoundImageView u;
    public int v;
    public int w;
    public Disposable x;
    public FlowableEmitter<Float> y;
    public LinearLayout z;

    public int LJIILJJIL() {
        return 0;
    }

    public long LJIILL() {
        return 2000L;
    }

    public boolean LJIJJ() {
        Aweme aweme = this.d;
        if (aweme == null) {
            return false;
        }
        return C1309370k4K.LJI(aweme, false);
    }

    public void LJIJJLI() {
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0k4F
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TeenCustomizedUISeekBar teenCustomizedUISeekBar = this.a.s;
                if (teenCustomizedUISeekBar != null) {
                    teenCustomizedUISeekBar.setAlpha(0.0f);
                }
                LineProgressBar lineProgressBar = this.a.o;
                if (lineProgressBar != null) {
                    lineProgressBar.startAnimation();
                }
            }
        });
    }

    @Override // X.InterfaceC2362521HTj
    public final void LIZJ() {
        ViewGroup.LayoutParams layoutParams;
        View view = this.C;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = UnitUtils.dp2px(1);
        } else {
            layoutParams = null;
        }
        View view2 = this.C;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
    }

    @Override // X.InterfaceC2362521HTj
    public final void LJ() {
        ViewGroup.LayoutParams layoutParams;
        View view = this.C;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = UnitUtils.dp2px(2);
        } else {
            layoutParams = null;
        }
        View view2 = this.C;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
    }

    @Override // X.InterfaceC2362521HTj
    public final void LJFF() {
        ViewGroup.LayoutParams layoutParams;
        View view = this.C;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = UnitUtils.dp2px(1);
        } else {
            layoutParams = null;
        }
        View view2 = this.C;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIJ() {
        LJIILIIL();
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.dl1(this);
        }
        EventBusWrapper.unregister(this);
        Disposable disposable = this.x;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LJIILIIL() {
        LineProgressBar lineProgressBar = this.o;
        if (lineProgressBar != null) {
            lineProgressBar.clearAnimation();
        }
        LineProgressBar lineProgressBar2 = this.o;
        if (lineProgressBar2 != null) {
            lineProgressBar2.onDestroyView();
        }
        TeenCustomizedUISeekBar teenCustomizedUISeekBar = this.s;
        if (teenCustomizedUISeekBar != null) {
            teenCustomizedUISeekBar.clearAnimation();
        }
        View view = this.f12923m;
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.G);
        }
    }

    public final void LJIL() {
        TeenCustomizedUISeekBar teenCustomizedUISeekBar = this.s;
        if (teenCustomizedUISeekBar != null) {
            teenCustomizedUISeekBar.setAlpha(1.0f);
        }
        LineProgressBar lineProgressBar = this.o;
        if (lineProgressBar != null) {
            lineProgressBar.stopAnimation();
        }
    }

    public void LJIILLIIL() {
        int duration;
        Video video;
        TeenCustomizedUISeekBar teenCustomizedUISeekBar = this.s;
        if (teenCustomizedUISeekBar != null) {
            teenCustomizedUISeekBar.setPauseActive(this.l);
        }
        LJIIZILJ();
        if (LJIJJ()) {
            C1318760kJT c1318760kJT = this.a;
            if (c1318760kJT != null) {
                c1318760kJT.bl1(0, "seek_bar_visibility");
            }
            ViewUtils.LJIILIIL(this.s, 0);
            ViewUtils.LJIILIIL(this.n, 0);
            TeenCustomizedUISeekBar teenCustomizedUISeekBar2 = this.s;
            if (teenCustomizedUISeekBar2 != null) {
                Aweme aweme = this.d;
                if (aweme != null && (video = aweme.getVideo()) != null) {
                    duration = video.getDuration();
                } else {
                    duration = 100;
                }
                teenCustomizedUISeekBar2.setMax(duration);
            }
            TeenCustomizedUISeekBar teenCustomizedUISeekBar3 = this.s;
            if (teenCustomizedUISeekBar3 != null) {
                teenCustomizedUISeekBar3.setProgress(LJIILJJIL());
            }
            int i = this.k;
            if (i == 0 || i == 3) {
                int i2 = C14HE.LJIIL;
                C920003bv.LIZ.getClass();
                if (!C14HE.LJJI()) {
                    View view = this.C;
                    if (view != null) {
                        view.setBackgroundColor(UiExtKt.LJII(R.color.ConstBGInverse));
                        return;
                    }
                    return;
                }
                View view2 = this.C;
                if (view2 == null) {
                    return;
                }
                view2.setBackground(null);
                return;
            }
            return;
        }
        C1318760kJT c1318760kJT2 = this.a;
        if (c1318760kJT2 != null) {
            c1318760kJT2.bl1(8, "seek_bar_visibility");
        }
        ViewUtils.LJIILIIL(this.s, 8);
        ViewUtils.LJIILIIL(this.n, 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008a A[PHI: r1
      0x008a: PHI (r1v2 java.util.List<com.google.gson.JsonElement>) = (r1v1 java.util.List<com.google.gson.JsonElement>), (r1v21 java.util.List<com.google.gson.JsonElement>) binds: [B:13:0x002d, B:34:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ() {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view.TeenSeekBarWidgetView.LJIIZILJ():void");
    }

    @Override // X.AbstractC1309630k4k
    public final void LJII(C1309640k4l c1309640k4l) {
        Video video;
        int duration;
        super.LJII(c1309640k4l);
        Aweme aweme = this.d;
        int i = 0;
        if (aweme != null && (video = aweme.getVideo()) != null && (duration = video.getDuration()) > 0) {
            i = duration / 1000;
        }
        this.D = i;
        LJIILLIIL();
    }

    @Override // X.AbstractC1309630k4k
    public void LJIIIZ(C1318760kJT c1318760kJT) {
        c1318760kJT.al1("on_page_unselected", this, false);
        c1318760kJT.al1("on_page_selected", this, false);
        c1318760kJT.al1("stop_animation", this, false);
        c1318760kJT.al1("on_playing", this, false);
        c1318760kJT.al1("on_video_pause", this, false);
        c1318760kJT.al1("on_play_progress_change", this, false);
        c1318760kJT.al1("on_buffering", this, false);
        c1318760kJT.al1("on_play_failed", this, false);
    }

    public final void LJIJI(int i) {
        UiExtKt.LIZLLL(this.q, new ALambdaS42S0001000_28(i, 4));
        UiExtKt.LIZLLL(this.r, new ALambdaS42S0001000_28(i, 5));
        UiExtKt.LIZLLL(this.p, new ALambdaS42S0001000_28(i, 6));
        UiExtKt.LIZLLL(this.o, new ALambdaS42S0001000_28(i, 7));
    }

    public void onStartTrackingTouch(SeekBar seekBar) {
        if (seekBar != null && seekBar.getVisibility() == 0) {
            InterfaceC1309350k4I interfaceC1309350k4I = this.j;
            if (interfaceC1309350k4I != null) {
                interfaceC1309350k4I.onStartTrackingTouch();
            }
            this.E = true;
            View view = this.f12923m;
            if (view != null) {
                TimonTransmit.android_view_View_removeCallbacks(view, this.G);
            }
            TeenCustomizedUISeekBar teenCustomizedUISeekBar = this.s;
            if (teenCustomizedUISeekBar != null) {
                teenCustomizedUISeekBar.LIZLLL(TeenSeekBarState.Action.DRAG);
            }
            LinearLayout linearLayout = this.z;
            if (linearLayout != null) {
                UiExtKt.LJJIFFI(linearLayout, true);
            }
            DmtTextView dmtTextView = this.B;
            if (dmtTextView != null) {
                dmtTextView.setText(C1306820k0D.LIZ(C1306820k0D.LIZ, this.D));
            }
        }
    }

    public void onStopTrackingTouch(SeekBar seekBar) {
        TeenAmeBaseFragment teenAmeBaseFragment;
        if (seekBar != null && seekBar.getVisibility() == 0) {
            InterfaceC1309350k4I interfaceC1309350k4I = this.j;
            if (interfaceC1309350k4I != null) {
                interfaceC1309350k4I.LIZ();
            }
            this.E = false;
            this.F = SystemClock.elapsedRealtime();
            LinearLayout linearLayout = this.z;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            InterfaceC1309030k3m interfaceC1309030k3m = this.h;
            if (interfaceC1309030k3m == null) {
                return;
            }
            interfaceC1309030k3m.seek((seekBar.getProgress() / seekBar.getMax()) * 100.0f);
            Fragment fragment = this.e;
            if (fragment instanceof TeenAmeBaseFragment) {
                teenAmeBaseFragment = (TeenAmeBaseFragment) fragment;
            } else {
                teenAmeBaseFragment = null;
            }
            if (interfaceC1309030k3m.LIZJ() == 3 && teenAmeBaseFragment != null && teenAmeBaseFragment.d) {
                interfaceC1309030k3m.resume();
            }
            View view = this.f12923m;
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, this.G, LJIILL());
            }
            TeenCustomizedUISeekBar teenCustomizedUISeekBar = this.s;
            if (teenCustomizedUISeekBar != null) {
                teenCustomizedUISeekBar.LIZLLL(TeenSeekBarState.Action.RELEASE);
            }
            UiExtKt.LJIILL(this.u);
            C08SS.LIZ(this.d, this.f, this instanceof C1309300k4D, "immersive", "drag", this instanceof TeenAlbumSeekBarWidgetView);
        }
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIIZZ(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view instanceof ConstraintLayout) {
            EventBusWrapper.register(this);
            this.n = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xmo);
            LineProgressBar lineProgressBar = (LineProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ot2);
            this.o = lineProgressBar;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            if (lineProgressBar != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(lineProgressBar, 0);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
            }
            this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            LineProgressBar lineProgressBar2 = this.o;
            if (lineProgressBar2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(lineProgressBar2, R.id.ot__res_0x7f0a62f4);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            LineProgressBar lineProgressBar3 = this.o;
            if (lineProgressBar3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(lineProgressBar3, R.id.otb);
            }
            this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            this.s = (TeenCustomizedUISeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tay);
            this.u = (RoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ik9);
            this.C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xmm);
            this.z = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4i__res_0x7f0ac61e);
            this.A = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fg3);
            this.B = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._03b_res_0x7f0ab017);
            TeenCustomizedUISeekBar teenCustomizedUISeekBar = this.s;
            if (teenCustomizedUISeekBar != null) {
                teenCustomizedUISeekBar.setOnSeekBarChangeListener((C0X0H) this);
            }
            TeenCustomizedUISeekBar teenCustomizedUISeekBar2 = this.s;
            if (teenCustomizedUISeekBar2 != null) {
                teenCustomizedUISeekBar2.f12935m.add(this);
            }
            this.f12923m = view;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    /* renamed from: LJIJ, reason: merged with bridge method [inline-methods] */
    public void onChanged(C09BC c09bc) {
        TeenCustomizedUISeekBar teenCustomizedUISeekBar;
        TeenCustomizedUISeekBar teenCustomizedUISeekBar2;
        if (c09bc == null) {
        }
        String str = c09bc.LIZ;
        Object obj = null;
        switch (str.hashCode()) {
            case -1731745070:
                if (str.equals("on_video_pause")) {
                    View view = this.f12923m;
                    if (view != null) {
                        TimonTransmit.android_view_View_removeCallbacks(view, this.G);
                    }
                    TeenCustomizedUISeekBar teenCustomizedUISeekBar3 = this.s;
                    if (teenCustomizedUISeekBar3 != null) {
                        teenCustomizedUISeekBar3.LIZLLL(TeenSeekBarState.Action.PAUSE);
                        break;
                    }
                }
                break;
            case -1121670825:
                if (str.equals("on_play_progress_change")) {
                    Object obj2 = c09bc.LIZIZ;
                    if (obj2 != null) {
                        obj = obj2;
                    }
                    Long l = (Long) obj;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        if (LJIJJ() && !this.E) {
                            if ((this.F == 0 || SystemClock.elapsedRealtime() > this.F + 600) && (teenCustomizedUISeekBar2 = this.s) != null) {
                                teenCustomizedUISeekBar2.setProgress((int) jLongValue);
                                break;
                            }
                        }
                    }
                }
                break;
            case -301890681:
                if (str.equals("stop_animation")) {
                    LJIILIIL();
                    break;
                }
                break;
            case -80275134:
                if (str.equals("on_buffering")) {
                    Object obj3 = c09bc.LIZIZ;
                    if (obj3 != null) {
                        obj = obj3;
                    }
                    Boolean bool = (Boolean) obj;
                    if (bool != null) {
                        if (bool.booleanValue()) {
                            LJIJJLI();
                            break;
                        } else {
                            LJIL();
                            break;
                        }
                    }
                }
                break;
            case 275002830:
                if (str.equals("on_playing") && (teenCustomizedUISeekBar = this.s) != null) {
                    teenCustomizedUISeekBar.LIZLLL(TeenSeekBarState.Action.RESUME);
                    break;
                }
                break;
            case 350216171:
                if (str.equals("on_page_selected")) {
                    LJIILLIIL();
                    break;
                }
                break;
            case 365975880:
                if (str.equals("on_play_failed")) {
                    LJIL();
                    break;
                }
                break;
            case 1628582276:
                if (str.equals("on_page_unselected")) {
                    LJIL();
                    break;
                }
                break;
        }
    }

    @Override // X.C0X0H
    public final void LJL(SeekBar seekBar, int i) {
        TeenCustomizedUISeekBar teenCustomizedUISeekBar = this.s;
        if (teenCustomizedUISeekBar != null) {
            teenCustomizedUISeekBar.setProgress(teenCustomizedUISeekBar.getProgress() + i);
            InterfaceC1309030k3m interfaceC1309030k3m = this.h;
            if (interfaceC1309030k3m != null) {
                interfaceC1309030k3m.seek(teenCustomizedUISeekBar.getProgress() / 100.0f);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TeenSeekBarWidgetView(View view, InterfaceC1309350k4I interfaceC1309350k4I, int i) {
        int i2;
        interfaceC1309350k4I = (i & 2) != 0 ? null : interfaceC1309350k4I;
        if ((i & 4) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        this(view, interfaceC1309350k4I, i2, (i & 8) != 0);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        int i2;
        Integer numValueOf;
        if (this.E) {
            C1306820k0D c1306820k0D = C1306820k0D.LIZ;
            if (i <= 0) {
                i2 = 0;
            } else {
                i2 = i / 1000;
            }
            DmtTextView dmtTextView = this.A;
            if (dmtTextView != null) {
                dmtTextView.setText(C1306820k0D.LIZ(c1306820k0D, i2));
            }
            if (this.f12924t && this.h != null) {
                if (this.x == null) {
                    this.x = Flowable.LJI(new InterfaceC544290LGe() { // from class: X.0k4E
                        @Override // X.InterfaceC544290LGe
                        public final void LIZ(FlowableEmitter<Float> emitter) {
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            this.LIZ.y = emitter;
                        }
                    }, BackpressureStrategy.LATEST).LJJIIJZLJL(100L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 413), 107), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(563), 107));
                }
                FlowableEmitter<Float> flowableEmitter = this.y;
                if (flowableEmitter != null) {
                    flowableEmitter.onNext(Float.valueOf(i / (this.D * 1000.0f)));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateThumb, emit data, emitter: ");
                FlowableEmitter<Float> flowableEmitter2 = this.y;
                if (flowableEmitter2 != null) {
                    numValueOf = Integer.valueOf(flowableEmitter2.hashCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                Logger.d("thumb_tag", StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0k4C] */
    public TeenSeekBarWidgetView(View view, InterfaceC1309350k4I interfaceC1309350k4I, int i, boolean z) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.j = interfaceC1309350k4I;
        this.k = i;
        this.l = z;
        this.v = -1;
        this.w = -1;
        this.G = new Runnable() { // from class: X.0k4C
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TeenCustomizedUISeekBar teenCustomizedUISeekBar = this.a.s;
                if (teenCustomizedUISeekBar != null) {
                    teenCustomizedUISeekBar.LIZLLL(TeenSeekBarState.Action.TIMEOUT);
                }
            }
        };
    }
}

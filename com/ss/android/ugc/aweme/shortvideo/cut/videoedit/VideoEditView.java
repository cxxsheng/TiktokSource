package com.ss.android.ugc.aweme.shortvideo.cut.videoedit;

import X.AbstractC2181831AKk;
import X.C0R63;
import X.C0R66;
import X.C0S1H;
import X.C0XNL;
import X.C1365770lXI;
import X.C1378570lrw;
import X.C1AMT;
import X.C1AN0;
import X.C1AN1;
import X.C2181811AKi;
import X.C2182311AMg;
import X.C2182321AMh;
import X.C2182331AMi;
import X.C2182381AMn;
import X.C2182401AMp;
import X.C2182411AMq;
import X.C2182581ANh;
import X.C410370FwG;
import X.C532680Ko3;
import X.C674970QSu;
import X.C676810QZw;
import X.C702360Ra3;
import X.C702830Rao;
import X.C706770RhA;
import X.C735250Sm0;
import X.InterfaceC2182391AMo;
import Y.AObserverS273S0100000_46;
import Y.ARunnableS22S0110000_46;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.graphics.ColorUtils;
import androidx.core.util.Consumer;
import androidx.core.util.Pair;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.VEMediaParserFrameProviderImpl;
import com.ss.android.ugc.aweme.shortvideo.cut.model.ScrollInterceptedLayoutManager;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.AudioTrackView;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.rtlview.RTLLinearLayout;
import com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.FontType;
import com.ss.android.ugc.tools.view.style.StyleCentre;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import com.ss.android.vesdk.VEUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public class VideoEditView extends AbstractC2181831AKk implements View.OnTouchListener {
    public static final /* synthetic */ int P3 = 0;
    public boolean A;
    public boolean B;
    public C2182381AMn C;
    public MutableLiveData<Boolean> C1;
    public int C2;
    public float C3;
    public C2182321AMh D;
    public FrameLayout E;
    public MVRecycleView F;
    public MVRecycleView G;
    public int G2;
    public final C2181811AKi G3;
    public AudioTrackView H;
    public C2182311AMg H0;
    public boolean H1;
    public int H2;
    public boolean H3;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public View f12388J;
    public C2182411AMq K;
    public C2182411AMq L;
    public C1AMT L0;
    public boolean L1;
    public VideoCoverDataSource M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f12389O;
    public float P;
    public boolean P0;
    public int P1;
    public boolean P2;
    public float Q;
    public int R;
    public long S;
    public int T;
    public int T1;
    public int T2;
    public int U;
    public int V;
    public int V0;
    public int V1;
    public boolean V2;
    public boolean W;
    public int b;
    public int b1;
    public int b2;
    public long c;
    public long d;
    public boolean e;
    public FragmentActivity f;
    public VideoEditViewModel g;
    public int g1;
    public int g2;
    public CutMultiVideoViewModel h;
    public C1365770lXI i;
    public C1365770lXI j;
    public StyleTextView k;
    public StyleTextView l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout.LayoutParams f12390m;
    public FrameLayout.LayoutParams n;
    public View o;
    public long o3;
    public View p;
    public boolean p1;
    public int p2;
    public View q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public RTLLinearLayout f12391t;
    public ImageView u;
    public boolean u1;
    public int u2;
    public boolean v;
    public boolean v1;
    public final int v2;
    public boolean w;
    public float x;
    public C0S1H x1;
    public int x2;
    public float y;
    public MutableLiveData<Bitmap> y1;
    public int y2;
    public float z;

    public void LJJIJIL(List<VideoSegment> list) {
    }

    public void LJJIJL() {
    }

    public void LJJJ(boolean z) {
    }

    public void LJJJI() {
    }

    @Override // X.AbstractC2181831AKk
    public long getLeftSeekingValue() {
        return 0L;
    }

    @Override // X.AbstractC2181831AKk
    public long getPlayingPosition() {
        return 0L;
    }

    @Override // X.AbstractC2181831AKk
    public long getRightSeekingValue() {
        return 0L;
    }

    @Override // X.AbstractC2181831AKk
    public void setDefaultMode(boolean z) {
    }

    @Override // X.AbstractC2181831AKk
    public void setMultiEditEnableForStickPointMode(boolean z) {
    }

    public boolean LJJIJIIJI() {
        return this.B;
    }

    @Override // X.AbstractC2181831AKk
    public int getEditState() {
        return this.T;
    }

    @Override // X.AbstractC2181831AKk
    public View getEndSlide() {
        return this.i;
    }

    public int getFrameHeight() {
        return this.p2;
    }

    public int getFrameWidth() {
        return this.g2;
    }

    public int getLeftRightMargin() {
        return this.y2;
    }

    public long getMaxVideoLength() {
        return this.d;
    }

    public long getMinVideoLength() {
        return this.c;
    }

    public int getOverXScroll() {
        return this.R;
    }

    @Override // X.AbstractC2181831AKk
    public View getStartSlide() {
        return this.j;
    }

    public C0S1H getVeEditor() {
        return this.x1;
    }

    public VideoEditViewModel getVideoEditViewModel() {
        return this.g;
    }

    public C2182381AMn getViewConfig() {
        return this.C;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
    }

    public float getEndSlideX() {
        return this.i.getStartX();
    }

    @Override // X.AbstractC2181831AKk, X.InterfaceC2181971AKy
    public long getMaxCutDuration() {
        return this.D.LJFF;
    }

    public float getSelectedTimeInMillis() {
        return this.Q * this.D.LJ;
    }

    public float getStartSlideX() {
        return this.j.getStartX();
    }

    public final void LIZJ() {
        View view = this.I;
        if (view != null) {
            view.setVisibility(4);
        }
        AudioTrackView audioTrackView = this.H;
        if (audioTrackView != null) {
            audioTrackView.setVisibility(4);
        }
    }

    public final void LJJIIZI() {
        if (this.A) {
            return;
        }
        this.A = true;
        C2182331AMi.LJ(this.f);
    }

    public float getAudioStartTranslationX() {
        C1365770lXI c1365770lXI = this.j;
        if (c1365770lXI != null) {
            return c1365770lXI.getTranslationX();
        }
        return 0.0f;
    }

    public RecyclerView getCurrentFrameRecyclerView() {
        if (this.T == 0) {
            return this.G;
        }
        return this.F;
    }

    @Override // X.AbstractC2181831AKk, X.InterfaceC2181971AKy
    public int getCurrentRotate() {
        int i = this.T;
        if (i != 2 && i != 0) {
            return 0;
        }
        return this.L0.LIZJ;
    }

    @Override // X.AbstractC2181831AKk, X.InterfaceC2181971AKy
    public Pair<Long, Long> getPlayBoundary() {
        if (this.T == 1) {
            return getMultiVideoPlayBoundary();
        }
        return getSingleVideoPlayBoundary();
    }

    public long getSeekTime() {
        if (this.T == 1) {
            return getMultiSeekTime();
        }
        return getSingleSeekTime();
    }

    @Override // X.AbstractC2181831AKk, X.InterfaceC2181971AKy
    public float getSelectedTime() {
        return (this.Q * this.D.LJ) / 1000.0f;
    }

    @Override // X.AbstractC2181831AKk
    public long getSingleSeekTime() {
        return (long) ((this.P + C2182331AMi.LIZJ) * this.D.LJ);
    }

    public void LJIJ() {
        C1365770lXI c1365770lXI = this.j;
        if (c1365770lXI != null) {
            c1365770lXI.setImageResource(R.drawable.__res_0x7f08744b);
        }
        C1365770lXI c1365770lXI2 = this.i;
        if (c1365770lXI2 != null) {
            c1365770lXI2.setImageResource(R.drawable.__res_0x7f08744a);
        }
    }

    @Override // X.AbstractC2181831AKk, X.InterfaceC2181971AKy
    public float getCurrentSpeed() {
        int i = this.T;
        if (i != 2 && i != 0) {
            return this.g.el1();
        }
        return this.L0.LIZLLL;
    }

    @Override // X.AbstractC2181831AKk
    public long getSinglePlayingPosition() {
        return (long) (((this.P + this.f12391t.getStartX()) - this.j.getStartX()) * this.D.LJ);
    }

    public Pair<Long, Long> getSingleVideoPlayBoundary() {
        float f = this.P;
        int i = C2182331AMi.LIZJ;
        float f2 = this.D.LJ;
        return Pair.create(Long.valueOf((long) ((i + f) * f2)), Long.valueOf((long) ((f + i + this.Q) * f2)));
    }

    @Override // X.AbstractC2181831AKk
    public Pair<Float, Float> getSlideX() {
        return new Pair<>(Float.valueOf(getStartSlideX()), Float.valueOf(getEndSlideX()));
    }

    public final void LJI() {
        VideoEditViewModel videoEditViewModel = this.g;
        if (videoEditViewModel == null) {
            return;
        }
        if (this.T == 0) {
            if (this.L != null) {
                MutableLiveData<Boolean> mutableLiveData = this.C1;
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(Boolean.TRUE);
                }
                C2182411AMq c2182411AMq = this.L;
                c2182411AMq.f = new ArrayList(c2182411AMq.g);
                c2182411AMq.LLLLLILLIL();
                c2182411AMq.LLLLIL();
                return;
            }
            return;
        }
        C2182411AMq c2182411AMq2 = this.K;
        if (c2182411AMq2 == null) {
            return;
        }
        c2182411AMq2.f = new ArrayList(videoEditViewModel.bl1());
        c2182411AMq2.LLLLLILLIL();
        c2182411AMq2.LLLLIL();
    }

    public final void LJIIJJI() {
        if (this.s == null) {
            return;
        }
        int startX = (int) (this.j.getStartX() + C2182331AMi.LIZJ);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(Double.valueOf(Math.ceil(this.Q)).intValue(), this.p2);
        layoutParams.topMargin = this.C2;
        layoutParams.leftMargin = startX;
        layoutParams.setMarginStart(startX);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.s, layoutParams);
    }

    public void LJIILIIL() {
        if (this.q == null) {
            return;
        }
        float startX = this.j.getStartX();
        int iMax = Math.max((this.T2 + C2182331AMi.LIZJ) - this.R, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(Math.max((int) (startX - iMax), 0), this.p2);
        layoutParams.topMargin = this.C2;
        layoutParams.leftMargin = iMax;
        layoutParams.setMarginStart(iMax);
        layoutParams.gravity = 8388611;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.q, layoutParams);
    }

    public void LJJIFFI() {
        this.T = 1;
        this.g.ll1(1);
        C1AMT c1amt = this.L0;
        if (c1amt != null) {
            c1amt.LIZIZ();
        }
        this.D.LIZIZ(this.g.el1(), this.g.bl1());
        C2182311AMg c2182311AMg = this.H0;
        LJIIL(c2182311AMg.LIZJ, c2182311AMg.LIZ, c2182311AMg.LIZIZ, true);
        LJJI(1, null);
    }

    public void LJJII() {
        this.T = 1;
        this.g.ll1(1);
        LJIIZILJ();
        C2182311AMg c2182311AMg = this.H0;
        if (c2182311AMg != null) {
            c2182311AMg.LIZ = 0.0f;
            c2182311AMg.LIZIZ = 0.0f;
            c2182311AMg.LIZJ = 0;
        }
        this.D.LIZIZ(this.g.el1(), this.g.bl1());
        LJIIL(0, this.T2, (this.b - r0) - C2182331AMi.LIZJ, true);
        LJJI(2, null);
    }

    @Override // X.AbstractC2181831AKk
    public long getMultiPlayingPosition() {
        C2182321AMh c2182321AMh = this.D;
        List<VideoSegment> listBl1 = this.g.bl1();
        float startX = ((this.P + this.f12391t.getStartX()) - this.j.getStartX()) * this.D.LJ;
        float fEl1 = this.g.el1();
        c2182321AMh.getClass();
        return C2182321AMh.LIZ(listBl1, startX, fEl1);
    }

    @Override // X.AbstractC2181831AKk
    public long getMultiSeekTime() {
        C2182321AMh c2182321AMh = this.D;
        List<VideoSegment> listBl1 = this.g.bl1();
        float f = (this.P + C2182331AMi.LIZJ) * this.D.LJ;
        float fEl1 = this.g.el1();
        c2182321AMh.getClass();
        return C2182321AMh.LIZ(listBl1, f, fEl1);
    }

    public void LIZ() {
        LifecycleOwner lifecycleOwnerLIZLLL = C0R66.LIZLLL(this, this.f);
        this.h.c.observe(lifecycleOwnerLIZLLL, new AObserverS273S0100000_46(this, 38));
        if (this.V2) {
            this.h.e.observe(lifecycleOwnerLIZLLL, new AObserverS273S0100000_46(this, 39));
            this.h.f.observe(lifecycleOwnerLIZLLL, new AObserverS273S0100000_46(this, 40));
            this.h.g.observe(lifecycleOwnerLIZLLL, new AObserverS273S0100000_46(this, 41));
            this.h.h.observe(lifecycleOwnerLIZLLL, new AObserverS273S0100000_46(this, 42));
            this.h.i.observe(lifecycleOwnerLIZLLL, new AObserverS273S0100000_46(this, 43));
            this.h.j.observe(lifecycleOwnerLIZLLL, new AObserverS273S0100000_46(this, 44));
        }
    }

    public void LJIIJ() {
        if (this.r == null) {
            return;
        }
        float startX = this.i.getStartX();
        float f = (r0.LJFF / this.D.LJ) - this.P;
        int i = C2182331AMi.LIZJ;
        int i2 = (int) ((f - (i * 2)) - this.Q);
        int i3 = (int) ((this.b - startX) - i);
        int iMax = Math.max(Math.min(i2, i3), 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iMax, this.p2);
        int i4 = i3 - iMax;
        layoutParams.rightMargin = i4;
        layoutParams.setMarginEnd(i4);
        layoutParams.topMargin = this.C2;
        layoutParams.gravity = 8388613;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.r, layoutParams);
    }

    public void LJIIZILJ() {
        this.g.il1(this.L0, this.U);
        this.g.jl1(this.U, getOverXScroll());
        C2182321AMh c2182321AMh = this.D;
        c2182321AMh.LIZ.put(this.g.bl1().get(this.U).LJI(true), Float.valueOf(this.L0.LIZLLL));
        VideoSegment videoSegment = this.g.bl1().get(this.U);
        CutMultiVideoViewModel cutMultiVideoViewModel = this.h;
        cutMultiVideoViewModel.b.put(videoSegment.LJI(true), 1);
    }

    public final void LJIJJLI() throws Resources.NotFoundException {
        if (System.currentTimeMillis() - this.o3 < 2000) {
            return;
        }
        if (this.T == 2) {
            String string = getResources().getString(R.string.__res_0x7f11b563, Float.valueOf(0.5f));
            FragmentActivity fragmentActivity = this.f;
            CukaieToast.LJ.getClass();
            new CukaieToast(fragmentActivity, string, 0, 2).LIZ();
            this.o3 = System.currentTimeMillis();
            return;
        }
        String string2 = getResources().getString(R.string.__res_0x7f11b563, Float.valueOf(getMinVideoLength() / 1000.0f));
        FragmentActivity fragmentActivity2 = this.f;
        CukaieToast.LJ.getClass();
        new CukaieToast(fragmentActivity2, string2, 0, 2).LIZ();
        this.o3 = System.currentTimeMillis();
    }

    public final void LJJIIJZLJL() {
        VideoEditViewModel videoEditViewModel;
        if (this.D == null || (videoEditViewModel = this.g) == null || C676810QZw.LIZ(videoEditViewModel.bl1())) {
            return;
        }
        if (this.T == 1) {
            this.D.LIZIZ(this.g.el1(), this.g.bl1());
            return;
        }
        VideoSegment videoSegment = this.g.bl1().get(0);
        this.D.LIZJ(this.T, videoSegment.c, videoSegment.LJII(), videoSegment.LJI(true));
    }

    @Override // X.InterfaceC2181971AKy
    public final void LJJIJIIJIL() {
        this.D.LIZIZ(this.g.el1(), this.g.bl1());
        LJIIL(0, this.T2, (this.b - r0) - C2182331AMi.LIZJ, true);
        this.F.scrollToPosition(0);
        ArrayList arrayList = new ArrayList();
        for (VideoSegment videoSegment : this.g.bl1()) {
            if (!videoSegment.j) {
                arrayList.add(videoSegment);
            }
        }
        C2182411AMq c2182411AMq = this.K;
        c2182411AMq.getClass();
        c2182411AMq.f = new ArrayList(arrayList);
        c2182411AMq.LLLLLILLIL();
        c2182411AMq.LLLLIL();
    }

    public Pair<Long, Long> getMultiVideoPlayBoundary() {
        C2182321AMh c2182321AMh = this.D;
        List<VideoSegment> listBl1 = this.g.bl1();
        float f = this.P;
        float f2 = C2182331AMi.LIZJ;
        float f3 = (f + f2) * this.D.LJ;
        float fEl1 = this.g.el1();
        c2182321AMh.getClass();
        long jLIZ = C2182321AMh.LIZ(listBl1, f3, fEl1);
        C2182321AMh c2182321AMh2 = this.D;
        List<VideoSegment> listBl12 = this.g.bl1();
        float f4 = (this.P + f2 + this.Q) * this.D.LJ;
        float fEl12 = this.g.el1();
        c2182321AMh2.getClass();
        return Pair.create(Long.valueOf(jLIZ), Long.valueOf(C2182321AMh.LIZ(listBl12, f4, fEl12)));
    }

    public final void LJII() {
        String str;
        String str2 = String.format(Locale.getDefault(), "%.1f", Float.valueOf((this.Q * this.D.LJ) / 1000.0f));
        String string = "";
        if (this.f12391t == null || this.j == null || this.h.c.getValue() == null) {
            str = "";
        } else {
            str = String.format(Locale.getDefault(), "%.1f", Float.valueOf(this.h.c.getValue().longValue() / 1000.0f));
        }
        if (this.h.a.getValue() != null) {
            string = this.h.a.getValue().toString();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getResources().getString(R.string.__res_0x7f115eba, str2));
        sb.append(";curPointer:");
        sb.append(str);
        sb.append("s;Totalspeed:");
        sb.append(this.g.el1());
        sb.append(";mOneWidthDur:");
        sb.append(this.D.LJ);
        sb.append("\npair:");
        sb.append(string);
        sb.append(";curOriginIndex:");
        sb.append(this.U);
        sb.append(";curEditIndex:");
        sb.append(this.V);
        sb.append("\n");
        StringBuilderCache.release(sb);
    }

    public final void LJIILJJIL() {
        if (!this.H1) {
            return;
        }
        this.l.setX((this.j.getX() + ((r0.getMeasuredWidth() - r0.getPaddingRight()) / 2.0f)) - (r3.getMeasuredWidth() / 2.0f));
        this.k.setX((this.i.getX() + ((r0.getMeasuredWidth() - r0.getPaddingRight()) / 2.0f)) - (r3.getMeasuredWidth() / 2.0f));
        float f = 0.0f;
        if (Math.abs(this.l.getX() - this.k.getX()) - ((this.l.getWidth() + this.k.getWidth()) / 2.0f) > 0.0f) {
            f = 1.0f;
        }
        if (this.l.getAlpha() != f) {
            this.l.animate().alpha(f).setDuration(150L).start();
            this.k.animate().alpha(f).setDuration(150L).start();
        }
    }

    @Override // X.InterfaceC2181971AKy
    public final void LJJIL() {
        this.Q = (this.i.getStartX() - this.j.getStartX()) - C2182331AMi.LIZJ;
        this.P = ((this.R - r1) + this.j.getStartX()) - this.T2;
        if (1 != this.T && this.L0 != null) {
            Pair<Long, Long> singleVideoPlayBoundary = getSingleVideoPlayBoundary();
            this.L0.LIZ = singleVideoPlayBoundary.first.longValue();
            this.L0.LIZIZ = singleVideoPlayBoundary.second.longValue();
            if (this.V0 != 2 && this.T == 0) {
                this.g.il1(this.L0, 0);
            }
        }
        LJII();
        if (this.H1) {
            Pair<Long, Long> playBoundary = getPlayBoundary();
            Long l = playBoundary.first;
            Long l2 = playBoundary.second;
            if (l != null && l2 != null) {
                String str = String.format(Locale.getDefault(), "%.1fs", Float.valueOf(Math.max(0L, l.longValue()) / 1000.0f));
                String str2 = String.format(Locale.getDefault(), "%.1fs", Float.valueOf(l2.longValue() / 1000.0f));
                C702360Ra3.LIZIZ(this.l, str);
                C702360Ra3.LIZIZ(this.k, str2);
            }
            LJIILJJIL();
        }
    }

    public final void LIZLLL() {
        int i;
        C1365770lXI c1365770lXI = new C1365770lXI(this.f);
        this.j = c1365770lXI;
        c1365770lXI.setScaleType(ImageView.ScaleType.FIT_XY);
        int i2 = C2182331AMi.LIZJ;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, this.x2);
        this.f12390m = layoutParams;
        layoutParams.topMargin = this.G2;
        int i3 = this.T2;
        layoutParams.leftMargin = i3;
        layoutParams.setMarginStart(i3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, this.f12390m);
        if (C1378570lrw.LIZ(this.f)) {
            this.j.setLeft(this.b - this.T2);
            ViewCompat.setLayoutDirection(this.j, 1);
        } else {
            this.j.setLeft(this.f12390m.leftMargin);
        }
        if (!this.v) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.j, null);
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.j, this);
        }
        this.j.setTag("startSlide");
        this.E.addView(this.j);
        this.l = LIZIZ(this.f);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        FrameLayout.LayoutParams layoutParams3 = this.f12390m;
        layoutParams2.topMargin = (int) (layoutParams3.topMargin + layoutParams3.height + UIUtils.dip2Px(this.f, 4.0f));
        int i4 = this.T2;
        layoutParams2.leftMargin = i4;
        layoutParams2.setMarginStart(i4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.l, layoutParams2);
        this.l.setTag("startSlideTime");
        this.E.addView(this.l);
        this.l.addTextChangedListener(new C1AN0(this));
        C1365770lXI c1365770lXI2 = new C1365770lXI(this.f);
        this.i = c1365770lXI2;
        c1365770lXI2.setScaleType(ImageView.ScaleType.FIT_XY);
        int i5 = C2182331AMi.LJFF;
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(i2 + i5, this.x2);
        this.n = layoutParams4;
        layoutParams4.topMargin = this.G2;
        int i6 = (this.b - this.T2) - i2;
        layoutParams4.leftMargin = i6;
        layoutParams4.setMarginStart(i6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.i, this.n);
        if (C1378570lrw.LIZ(this.f)) {
            this.i.setLeft(this.T2);
            ViewCompat.setLayoutDirection(this.i, 1);
        } else {
            this.i.setLeft(this.n.leftMargin);
        }
        if (!this.v) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.i, null);
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.i, this);
        }
        this.i.setPadding(0, 0, i5, 0);
        this.i.setPaddingRelative(0, 0, i5, 0);
        this.i.setTag("endSlide");
        this.E.addView(this.i);
        this.k = LIZIZ(this.f);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
        FrameLayout.LayoutParams layoutParams6 = this.n;
        layoutParams5.topMargin = (int) (layoutParams6.topMargin + layoutParams6.height + UIUtils.dip2Px(this.f, 4.0f));
        int i7 = this.b;
        int i8 = this.T2;
        layoutParams5.leftMargin = (i7 - i8) - i2;
        layoutParams5.setMarginStart(i8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, layoutParams5);
        this.k.setTag("endSlideTime");
        this.E.addView(this.k);
        this.k.addTextChangedListener(new C1AN1(this));
        LJIJ();
        this.o = new View(this.f);
        this.p = new View(this.f);
        setBorderColor(R.color.__res_0x7f0624b0);
        this.E.addView(this.o);
        this.E.addView(this.p);
        int i9 = this.T2;
        LJIILL(i9, (this.b - i9) - i2);
        FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) this.f12391t.getLayoutParams();
        int i10 = this.T2 + i2;
        layoutParams7.leftMargin = i10;
        layoutParams7.height = this.T1;
        layoutParams7.topMargin = this.b2;
        layoutParams7.setMarginStart(i10);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f12391t, layoutParams7);
        this.f12391t.setTag("curPoint");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.f12391t, this);
        RTLLinearLayout rTLLinearLayout = this.f12391t;
        if (rTLLinearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.E, rTLLinearLayout);
            this.E.addView(this.f12391t);
        }
        LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) this.u.getLayoutParams();
        layoutParams8.width = this.P1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.u, layoutParams8);
        if (this.H1) {
            i = 0;
        } else {
            i = 8;
        }
        StyleTextView styleTextView = this.l;
        if (styleTextView != null) {
            styleTextView.setVisibility(i);
        }
        StyleTextView styleTextView2 = this.k;
        if (styleTextView2 != null) {
            styleTextView2.setVisibility(i);
        }
        this.q = new View(this.f);
        this.r = new View(this.f);
        this.q.setBackgroundColor(this.g1);
        this.r.setBackgroundColor(this.g1);
        int iMax = Math.max(this.R - i2, 0);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(iMax, this.p2);
        layoutParams9.topMargin = (int) UIUtils.dip2Px(this.f, 7.0f);
        layoutParams9.gravity = 8388611;
        int i11 = this.T2 - iMax;
        layoutParams9.leftMargin = i11;
        layoutParams9.setMarginStart(i11);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.q, layoutParams9);
        int iMax2 = Math.max((int) ((((r0.LJFF / this.D.LJ) - this.R) - this.Q) - i2), 0);
        int i12 = this.T2;
        int iMin = Math.min(iMax2, i12);
        FrameLayout.LayoutParams layoutParams10 = new FrameLayout.LayoutParams(iMin, this.p2);
        layoutParams10.topMargin = (int) UIUtils.dip2Px(this.f, 7.0f);
        int i13 = i12 - iMin;
        layoutParams10.rightMargin = i13;
        layoutParams10.setMarginEnd(i13);
        layoutParams10.gravity = 8388613;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.r, layoutParams10);
        this.E.addView(this.q);
        this.E.addView(this.r);
        View view = new View(this.f);
        this.s = view;
        view.setTag("block");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.s, this);
        this.s.setBackgroundColor(this.b1);
        this.s.setVisibility(4);
        FrameLayout.LayoutParams layoutParams11 = new FrameLayout.LayoutParams((int) this.Q, this.p2);
        layoutParams11.topMargin = (int) UIUtils.dip2Px(this.f, 7.0f);
        int i14 = this.T2 + i2;
        layoutParams11.leftMargin = i14;
        layoutParams11.setMarginStart(i14);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.s, layoutParams11);
        this.E.addView(this.s);
        this.f12391t.bringToFront();
    }

    @Override // X.AbstractC2181831AKk
    public void setCanEdit(boolean z) {
        this.V2 = z;
    }

    @Override // X.AbstractC2181831AKk
    public void setExtractFramesInRoughMode(boolean z) {
        this.L1 = z;
    }

    public void setFirstFrameBitmapLiveData(MutableLiveData<Bitmap> mutableLiveData) {
        this.y1 = mutableLiveData;
    }

    public void setFirstFrameVisibleLiveData(MutableLiveData<Boolean> mutableLiveData) {
        this.C1 = mutableLiveData;
    }

    @Override // X.AbstractC2181831AKk
    public void setLoadThumbnailDirectly(boolean z) {
        this.v1 = z;
    }

    @Override // X.AbstractC2181831AKk
    public void setMaxVideoLength(long j) {
        this.d = j;
    }

    @Override // X.AbstractC2181831AKk
    public void setMinVideoLength(long j) {
        this.c = j;
    }

    public void setMvThemeVideoType(boolean z) {
        this.P0 = z;
    }

    public void setOptimizeEffect(boolean z) {
        this.f12389O = z;
    }

    public void setPointerType(int i) {
        this.V0 = i;
    }

    @Override // X.AbstractC2181831AKk
    public void setUseCustomMaxVideoLengthDirectly(boolean z) {
        this.e = z;
    }

    public void setVeEditor(C0S1H c0s1h) {
        this.x1 = c0s1h;
    }

    public void setViewConfig(C2182381AMn c2182381AMn) {
        this.C = c2182381AMn;
    }

    private void setVideoSegmentData(List<VideoSegment> list) {
        this.g.kl1(list);
    }

    @Override // X.AbstractC2181831AKk
    public void setCurrentRotate(int i) {
        int i2 = this.T;
        if (i2 == 2 || i2 == 0) {
            this.L0.LIZJ = i;
        }
    }

    public void setEndCoverColor(int i) {
        View view = this.r;
        if (view == null) {
            return;
        }
        view.setBackgroundColor(i);
    }

    public void setBorderColor(int i) {
        this.o.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.f.getResources(), i));
        this.p.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.f.getResources(), i));
    }

    public void setEnableBoundaryText(boolean z) {
        int i;
        if (z != this.H1) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            StyleTextView styleTextView = this.l;
            if (styleTextView != null) {
                styleTextView.setVisibility(i);
            }
            StyleTextView styleTextView2 = this.k;
            if (styleTextView2 != null) {
                styleTextView2.setVisibility(i);
            }
        }
        this.H1 = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.p1 = z;
        if (this.F.getLayoutManager() instanceof ScrollInterceptedLayoutManager) {
            ((ScrollInterceptedLayoutManager) this.F.getLayoutManager()).a = z;
        }
    }

    public final StyleTextView LIZIZ(FragmentActivity fragmentActivity) {
        StyleTextView styleTextView = new StyleTextView(fragmentActivity);
        styleTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(fragmentActivity.getResources(), R.color.__res_0x7f061baf));
        styleTextView.setTextSize(11.0f);
        styleTextView.setClickable(true);
        styleTextView.setTypeface(StyleCentre.LIZ(FontType.MEDIUM.getFONT_NAME()), 1);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(styleTextView, this);
        return styleTextView;
    }

    public boolean LJFF(String str) throws Resources.NotFoundException {
        if (!str.equals("curPoint") && ((int) ((this.i.getStartX() - this.j.getStartX()) - C2182331AMi.LIZJ)) < ((int) this.D.LJI) - 2) {
            LJIJJLI();
            C2182331AMi.LJ(this.f);
            return false;
        }
        return true;
    }

    @Override // X.AbstractC2181831AKk, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.videoedit.VideoEditView", "com_ss_android_ugc_aweme_shortvideo_cut_videoedit_VideoEditView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setCurPointerContainerStartX(float f) {
        float f2;
        RTLLinearLayout rTLLinearLayout = this.f12391t;
        int i = this.T2;
        int i2 = C2182331AMi.LIZJ;
        int i3 = i + i2;
        if (f <= i3) {
            f2 = i3 - C2182331AMi.LJ;
        } else {
            int i4 = ((this.b - i) - i2) - C2182331AMi.LIZLLL;
            if (f >= i4) {
                f2 = i4 + C2182331AMi.LJ;
            } else {
                f2 = f + (C2182331AMi.LJ * (((2.0f * f) / r3) - 1.0f));
            }
        }
        rTLLinearLayout.setStartX(f2);
    }

    public final void LJIILLIIL(int i) {
        if (!this.u1) {
            return;
        }
        long j = i;
        setMaxVideoLength(j);
        List<VideoSegment> listBl1 = this.g.bl1();
        C2182321AMh c2182321AMh = this.D;
        boolean z = this.e;
        c2182321AMh.LJII = j;
        c2182321AMh.LJIIJ = z;
        if (this.T == 1) {
            c2182321AMh.LIZIZ(this.g.el1(), this.g.bl1());
        } else {
            if (C410370FwG.LIZ(listBl1)) {
                return;
            }
            VideoSegment videoSegment = listBl1.get(0);
            videoSegment.c = j;
            videoSegment.LJIIJ(j);
            this.D.LIZJ(this.T, videoSegment.c, videoSegment.LJII(), videoSegment.LJI(true));
        }
    }

    public final void LJIL(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        C1365770lXI c1365770lXI = this.j;
        int i9 = 0;
        if (c1365770lXI != null) {
            if (z) {
                i8 = 0;
            } else {
                i8 = 4;
            }
            c1365770lXI.setVisibility(i8);
        }
        StyleTextView styleTextView = this.l;
        if (styleTextView != null && this.H1) {
            if (z) {
                i7 = 0;
            } else {
                i7 = 4;
            }
            styleTextView.setVisibility(i7);
        }
        C1365770lXI c1365770lXI2 = this.i;
        if (c1365770lXI2 != null) {
            if (z) {
                i6 = 0;
            } else {
                i6 = 4;
            }
            c1365770lXI2.setVisibility(i6);
        }
        StyleTextView styleTextView2 = this.k;
        if (styleTextView2 != null && this.H1) {
            if (z) {
                i5 = 0;
            } else {
                i5 = 4;
            }
            styleTextView2.setVisibility(i5);
        }
        View view = this.o;
        if (view != null) {
            if (z) {
                i4 = 0;
            } else {
                i4 = 4;
            }
            view.setVisibility(i4);
        }
        View view2 = this.p;
        if (view2 != null) {
            if (z) {
                i3 = 0;
            } else {
                i3 = 4;
            }
            view2.setVisibility(i3);
        }
        View view3 = this.q;
        if (view3 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            view3.setVisibility(i2);
        }
        View view4 = this.r;
        if (view4 != null) {
            if (z) {
                i = 0;
            } else {
                i = 4;
            }
            view4.setVisibility(i);
        }
        View view5 = this.s;
        if (view5 != null) {
            if (!z) {
                i9 = 4;
            }
            view5.setVisibility(i9);
        }
    }

    public void LJJIII(VideoSegment videoSegment) {
        this.T = 1;
        this.g.ll1(1);
        C1AMT c1amt = this.L0;
        if (c1amt != null) {
            c1amt.LIZIZ();
        }
        C2182311AMg c2182311AMg = this.H0;
        if (c2182311AMg != null) {
            c2182311AMg.LIZ = 0.0f;
            c2182311AMg.LIZIZ = 0.0f;
            c2182311AMg.LIZJ = 0;
        }
        this.g.al1(videoSegment.LJI(true));
        this.D.LIZIZ(this.g.el1(), this.g.bl1());
        LJIIL(0, this.T2, (this.b - r0) - C2182331AMi.LIZJ, true);
        LJJI(3, videoSegment);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        r1 = r6.b - r6.T2;
        r3 = X.C2182331AMi.LIZJ;
        r2 = r1 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        if (r7 <= r2) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        if (r6.j.getStartX() != r6.T2) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0053, code lost:
    
        LJJIIZI();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0056, code lost:
    
        r7 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        r1 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
    
        if (((r7 - r6.j.getStartX()) - r1) >= r6.D.LJI) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        LJIJJLI();
        LJJIIZI();
        r7 = (r6.j.getStartX() + r6.D.LJI) + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007b, code lost:
    
        r6.i.setStartX(r7);
        setCurPointerContainerStartX(r6.i.getStartX() - r6.u.getWidth());
        LJIILL((int) r6.j.getStartX(), (int) r6.i.getStartX());
        LJJIL();
        r6.g.e.setValue(null);
        LJIIJ();
        LJIIJJI();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b3, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(float r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            X.1AMn r0 = r6.C
            java.util.List<X.1AMm> r0 = r0.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r5 = r0.iterator()
        La:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L39
            java.lang.Object r4 = r5.next()
            X.1AMm r4 = (X.InterfaceC2182371AMm) r4
            int r2 = X.C2182331AMi.LIZJ
            X.0lXI r0 = r6.j
            float r1 = r0.getStartX()
            X.1AMh r0 = r6.D
            float r0 = r0.LJ
            X.0bFI r3 = r4.LIZJ(r7, r1, r0, r2)
            int r2 = r3.LIZ
            r1 = 1
            if (r2 != 0) goto L2c
            return
        L2c:
            r0 = 2
            if (r2 == r0) goto La
            if (r2 != r1) goto Lb4
            T r0 = r3.LIZIZ
            java.lang.Float r0 = (java.lang.Float) r0
            float r7 = r0.floatValue()
        L39:
            int r1 = r6.b
            int r0 = r6.T2
            int r1 = r1 - r0
            int r3 = X.C2182331AMi.LIZJ
            int r1 = r1 - r3
            float r2 = (float) r1
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 <= 0) goto L57
            X.0lXI r0 = r6.j
            float r1 = r0.getStartX()
            int r0 = r6.T2
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L56
            r6.LJJIIZI()
        L56:
            r7 = r2
        L57:
            X.0lXI r0 = r6.j
            float r0 = r0.getStartX()
            float r2 = r7 - r0
            float r1 = (float) r3
            float r2 = r2 - r1
            X.1AMh r0 = r6.D
            float r0 = r0.LJI
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L7b
            r6.LJIJJLI()
            r6.LJJIIZI()
            X.0lXI r0 = r6.j
            float r7 = r0.getStartX()
            X.1AMh r0 = r6.D
            float r0 = r0.LJI
            float r7 = r7 + r0
            float r7 = r7 + r1
        L7b:
            X.0lXI r0 = r6.i
            r0.setStartX(r7)
            X.0lXI r0 = r6.i
            float r1 = r0.getStartX()
            android.widget.ImageView r0 = r6.u
            int r0 = r0.getWidth()
            float r0 = (float) r0
            float r1 = r1 - r0
            r6.setCurPointerContainerStartX(r1)
            X.0lXI r0 = r6.j
            float r0 = r0.getStartX()
            int r1 = (int) r0
            X.0lXI r0 = r6.i
            float r0 = r0.getStartX()
            int r0 = (int) r0
            r6.LJIILL(r1, r0)
            r6.LJJIL()
            com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel r0 = r6.g
            androidx.lifecycle.MutableLiveData<java.lang.Void> r1 = r0.e
            r0 = 0
            r1.setValue(r0)
            r6.LJIIJ()
            r6.LJIIJJI()
            return
        Lb4:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "illegal intercept result, result = "
            r1.append(r0)
            java.lang.String r0 = r3.toString()
            r1.append(r0)
            java.lang.String r0 = ", interceptor = "
            r1.append(r0)
            java.lang.String r0 = r4.getName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView.LJIIIZ(float):void");
    }

    public void LJJIIJ(Pair<Integer, Integer> pair) {
        this.T = 2;
        this.g.ll1(2);
        this.V = pair.first.intValue();
        this.U = pair.second.intValue();
        VideoSegment videoSegment = this.g.bl1().get(this.U);
        C1AMT c1amt = this.L0;
        if (c1amt == null) {
            this.L0 = new C1AMT(videoSegment);
        } else {
            c1amt.LIZ(videoSegment);
        }
        this.D.LIZJ(this.T, videoSegment.c, this.g.dl1(this.U).LJII(), videoSegment.LJI(true));
        this.F.setVisibility(8);
        InterfaceC2182391AMo interfaceC2182391AMo = this.K.e;
        if (interfaceC2182391AMo != null) {
            interfaceC2182391AMo.LJJIFFI();
        }
        this.G.setVisibility(0);
        this.G.scrollToPosition(0);
        this.L.LLLLL(this.D.LIZIZ, videoSegment);
        this.G.smoothScrollBy(this.g.cl1(this.U), 0);
        C2182311AMg c2182311AMg = this.H0;
        float startSlideX = getStartSlideX();
        float endSlideX = getEndSlideX();
        int overXScroll = getOverXScroll();
        c2182311AMg.LIZ = startSlideX;
        c2182311AMg.LIZIZ = endSlideX;
        c2182311AMg.LIZJ = overXScroll;
        C2182321AMh c2182321AMh = this.D;
        VideoSegment videoSegmentDl1 = this.g.dl1(this.U);
        float fLJIIIIZZ = (((videoSegmentDl1.LJIIIIZZ() * 1.0f) / (videoSegmentDl1.LJII() * c2182321AMh.LJ)) + this.T2) - this.g.cl1(this.U);
        LJIIL(0, fLJIIIIZZ, C2182331AMi.LIZ(this.f, this.D, fLJIIIIZZ, this.g.dl1(this.U), this.T2), true);
        this.g.n.setValue(pair);
    }

    @Override // X.AbstractC2181831AKk
    public void setEditViewHeight(boolean z) {
        if (z) {
            this.T1 = this.V1;
            this.p2 = this.u2;
            this.b2 = 0;
        } else {
            this.T1 = (int) UIUtils.dip2Px(getContext(), 44.0f);
            this.p2 = this.v2;
            this.b2 = (int) UIUtils.dip2Px(getContext(), 2.0f);
        }
        int i = this.p2;
        this.x2 = (this.H2 * 2) + i;
        C2182411AMq c2182411AMq = this.K;
        c2182411AMq.k = i;
        c2182411AMq.e.LIZ(i);
        C2182411AMq c2182411AMq2 = this.L;
        int i2 = this.p2;
        c2182411AMq2.k = i2;
        c2182411AMq2.e.LIZ(i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.E, this.j);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.E, this.l);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.E, this.i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.E, this.k);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.E, this.o);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.E, this.p);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.E, this.f12391t);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.E, this.q);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.E, this.r);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.E, this.s);
        LIZLLL();
    }

    public VideoEditView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void LJIJJ(final int i, final int i2) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.H.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1AMk
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                float f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.c.H.getViewTreeObserver(), this);
                this.c.I.setBackgroundResource(R.color.__res_0x7f061be4);
                this.c.I.setVisibility(0);
                this.c.H.setVisibility(0);
                VideoEditView videoEditView = this.c;
                AudioTrackView audioTrackView = videoEditView.H;
                float audioStartTranslationX = videoEditView.getAudioStartTranslationX();
                VideoEditView videoEditView2 = this.c;
                int i3 = i;
                float f2 = i3;
                float f3 = i2;
                if (f2 >= f3) {
                    f = f3 / videoEditView2.D.LJ;
                } else {
                    f = f2 / videoEditView2.D.LJ;
                }
                audioTrackView.LIZ(audioStartTranslationX, f, i3);
            }
        });
    }

    public final void LJIJI(int i, int i2) {
        float f;
        this.I.setVisibility(0);
        this.H.setVisibility(0);
        AudioTrackView audioTrackView = this.H;
        float audioStartTranslationX = getAudioStartTranslationX();
        float f2 = i;
        float f3 = i2;
        if (f2 >= f3) {
            f = f3 / this.D.LJ;
        } else {
            f = f2 / this.D.LJ;
        }
        audioTrackView.LIZ(audioStartTranslationX, f, i);
    }

    public final void LJIILL(int i, int i2) {
        if (this.o != null && this.p != null) {
            int i3 = C2182331AMi.LIZJ;
            int i4 = i + i3;
            int iDip2Px = ((i2 - i) - i3) + ((int) UIUtils.dip2Px(this.f, 1.0f));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iDip2Px, this.H2);
            layoutParams.leftMargin = i4;
            layoutParams.setMarginStart(i4);
            layoutParams.topMargin = this.G2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.o, layoutParams);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iDip2Px, this.H2);
            layoutParams2.leftMargin = i4;
            layoutParams2.setMarginStart(i4);
            layoutParams2.topMargin = (this.G2 + this.x2) - this.H2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.p, layoutParams2);
        }
    }

    public void LJJI(int i, VideoSegment videoSegment) {
        this.F.setVisibility(0);
        this.G.setVisibility(8);
        InterfaceC2182391AMo interfaceC2182391AMo = this.L.e;
        if (interfaceC2182391AMo != null) {
            interfaceC2182391AMo.LJJIFFI();
        }
        if (i == 2) {
            this.F.scrollToPosition(0);
            this.K.LLLLLIL(this.D.LIZIZ);
            this.g.p.setValue(null);
        } else {
            if (i == 3) {
                this.F.scrollToPosition(0);
                C2182411AMq c2182411AMq = this.K;
                HashMap<String, Float> map = this.D.LIZIZ;
                if (!C410370FwG.LIZ(c2182411AMq.f)) {
                    ((ArrayList) c2182411AMq.f).remove(videoSegment);
                    c2182411AMq.LLLLLIL(map);
                }
                this.g.q.setValue(videoSegment);
                return;
            }
            if (i != 1) {
                return;
            }
            this.g.o.setValue(null);
        }
    }

    public final void LJIIIIZZ(float f, boolean z) {
        if (this.f12391t.getVisibility() != 0) {
            this.f12391t.setVisibility(0);
        }
        CukaieManifest.LJFF().d(String.format(Locale.getDefault(), "VEEffectSeekLayout->processCurPointSlide0: targetX: %f, isTouch: %b", Float.valueOf(f), Boolean.valueOf(z)));
        if (this.V0 == 2) {
            int i = this.T2;
            int i2 = C2182331AMi.LIZJ;
            f = Math.min(Math.max(i + i2, f), ((this.b - this.T2) - i2) - C2182331AMi.LIZLLL);
        } else {
            float startX = this.j.getStartX();
            float f2 = C2182331AMi.LIZJ;
            if (f < startX + f2) {
                f = this.j.getStartX() + f2;
            }
            if (f > this.i.getStartX() - this.u.getWidth()) {
                f = this.i.getStartX() - this.u.getWidth();
            }
        }
        CukaieManifest.LJFF().d(String.format(Locale.getDefault(), "VEEffectSeekLayout->processCurPointSlide1: targetX: %f", Float.valueOf(f)));
        setCurPointerContainerStartX(f);
        this.g.gl1(this.Q);
        if (z) {
            if (this.T == 2) {
                this.g.d.setValue(Long.valueOf(getSinglePlayingPosition()));
            } else {
                this.g.d.setValue(Long.valueOf(getMultiPlayingPosition()));
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0275, code lost:
    
        if ((r4 - r5) >= r15.D.LJI) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0277, code lost:
    
        LJIJJLI();
        LJJIIZI();
        r1 = (r15.i.getStartX() - r5) - r15.D.LJI;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x028e, code lost:
    
        if (r1 >= r15.T2) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x029f, code lost:
    
        if (r15.i.getStartX() != ((r15.b - r15.T2) - r6)) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x02a1, code lost:
    
        LJJIIZI();
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x02a4, code lost:
    
        r1 = r15.T2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02a7, code lost:
    
        r15.j.setStartX(r1);
        setCurPointerContainerStartX(r1 + r5);
        LJIILL((int) r15.j.getStartX(), (int) r15.i.getStartX());
        LJJIL();
        r15.g.f.setValue(null);
        LJIILIIL();
        LJIIJJI();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0142, code lost:
    
        if (r4 >= r15.T2) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0144, code lost:
    
        LJJIIZI();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0264, code lost:
    
        r4 = r15.i.getStartX() - r1;
        r5 = X.C2182331AMi.LIZJ;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r16, android.view.MotionEvent r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // X.InterfaceC2181971AKy
    public final void LJJIJLIJ(FragmentActivity fragmentActivity, CutMultiVideoViewModel cutMultiVideoViewModel, List list) {
        int i = 1;
        if (list.size() <= 1) {
            i = 0;
        }
        LJ(fragmentActivity, cutMultiVideoViewModel, C702830Rao.LIZ(list), i);
    }

    public final void LJJ(final boolean z, boolean z2, final C2182581ANh c2182581ANh) {
        AlphaAnimation alphaAnimation;
        if (z2) {
            if (z) {
                alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            } else {
                alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            }
            alphaAnimation.setDuration(200L);
            alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.1AMl
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                    if (z) {
                        this.c.LJIL(true);
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    if (!z) {
                        this.c.LJIL(false);
                    }
                    Consumer consumer = c2182581ANh;
                    if (consumer != null) {
                        consumer.accept(null);
                    }
                }
            });
            C1365770lXI c1365770lXI = this.j;
            if (c1365770lXI != null) {
                c1365770lXI.startAnimation(alphaAnimation);
            }
            C1365770lXI c1365770lXI2 = this.i;
            if (c1365770lXI2 != null) {
                c1365770lXI2.startAnimation(alphaAnimation);
            }
            View view = this.o;
            if (view != null) {
                view.startAnimation(alphaAnimation);
            }
            View view2 = this.p;
            if (view2 != null) {
                view2.startAnimation(alphaAnimation);
            }
            View view3 = this.s;
            if (view3 != null) {
                view3.startAnimation(alphaAnimation);
                return;
            }
            return;
        }
        LJIL(z);
    }

    @Override // X.InterfaceC2181971AKy
    public final boolean LJJIZ(FragmentActivity fragmentActivity, CutMultiVideoViewModel cutMultiVideoViewModel, String str) {
        MediaModel mediaModel;
        this.h = cutMultiVideoViewModel;
        if (cutMultiVideoViewModel.l) {
            mediaModel = new MediaModel(-1L);
            mediaModel.setFileLocalUriPath(str);
            mediaModel.setWidth(OpenOptimizeTakePhotoMaxW.OPTION_W);
            mediaModel.setHeight(OpenOptimizeTakePhotoMaxH.OPTION_H);
            mediaModel.setDuration(cutMultiVideoViewModel.f12377m);
        } else {
            VEUtils.VEVideoFileInfo vEVideoFileInfoLIZ = C532680Ko3.LIZ(str);
            if (vEVideoFileInfoLIZ != null) {
                mediaModel = new MediaModel(-1L);
                mediaModel.setFileLocalUriPath(str);
                mediaModel.setWidth(vEVideoFileInfoLIZ.width);
                mediaModel.setHeight(vEVideoFileInfoLIZ.height);
                mediaModel.setDuration(vEVideoFileInfoLIZ.duration);
            } else {
                return false;
            }
        }
        LJJIJLIJ(fragmentActivity, cutMultiVideoViewModel, Collections.singletonList(mediaModel));
        return true;
    }

    public final boolean LJJIIZ(int i, int i2, boolean z) {
        float f;
        C1365770lXI c1365770lXI = this.j;
        if (c1365770lXI == null || !c1365770lXI.isLaidOut() || this.j.getLeft() == 0) {
            return false;
        }
        if (this.T == 1) {
            this.F.scrollToPosition(0);
            this.F.smoothScrollBy(0, 0);
        } else {
            this.g.jl1(this.U, 0);
            this.G.scrollToPosition(0);
            this.G.smoothScrollBy(0, 0);
        }
        C2182321AMh c2182321AMh = this.D;
        float f2 = c2182321AMh.LJ;
        float fMax = (((i * 1.0f) / f2) + this.T2) - 0;
        if (i2 >= c2182321AMh.LJFF) {
            int iLJIIIZ = C706770RhA.LJIIIZ(this.f);
            int i3 = this.T2;
            int i4 = C2182331AMi.LIZJ;
            f = (iLJIIIZ - i3) - i4;
            fMax = Math.max((f - i4) - ((i2 - i) / this.D.LJ), i3);
        } else {
            f = ((i2 - i) / f2) + C2182331AMi.LIZJ + fMax;
        }
        LJIIL(0, fMax, f, z);
        if (z) {
            setCurPointerContainerStartX(this.T2 + C2182331AMi.LIZJ);
        }
        return true;
    }

    public VideoEditView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.v = true;
        this.C = new C2182381AMn();
        this.N = false;
        this.f12389O = false;
        this.W = true;
        this.V0 = 1;
        this.p1 = true;
        this.u1 = false;
        this.v1 = true;
        this.H1 = false;
        int i2 = C2182331AMi.LIZIZ;
        this.g2 = i2;
        int i3 = C2182331AMi.LIZ;
        this.p2 = i3;
        this.v2 = (int) UIUtils.dip2Px(getContext(), 32.0f);
        this.T2 = (int) UIUtils.dip2Px(getContext(), 36.0f);
        this.V2 = true;
        this.C3 = -1.0f;
        this.G3 = new C2181811AKi(this);
        this.H3 = true;
        this.H2 = (int) UIUtils.dip2Px(context, 2.0f);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040454, R.attr.__res_0x7f040498, R.attr.__res_0x7f040499, R.attr.__res_0x7f04060b, R.attr.__res_0x7f04060e, R.attr.__res_0x7f040829, R.attr.__res_0x7f04090b, R.attr.__res_0x7f04090c, R.attr.__res_0x7f04094b, R.attr.__res_0x7f040a00, R.attr.__res_0x7f040c36, R.attr.__res_0x7f040c5f, R.attr.__res_0x7f040cf5});
            this.b1 = typedArrayObtainStyledAttributes.getColor(6, 0);
            this.b1 = ColorUtils.setAlphaComponent(this.b1, (int) (typedArrayObtainStyledAttributes.getFloat(7, 1.0f) * 255.0f));
            this.g1 = typedArrayObtainStyledAttributes.getColor(12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061c20));
            this.V0 = typedArrayObtainStyledAttributes.getInt(9, 1);
            this.g2 = Math.round(typedArrayObtainStyledAttributes.getDimension(4, i2));
            int iRound = Math.round(typedArrayObtainStyledAttributes.getDimension(3, i3));
            this.u2 = iRound;
            this.p2 = iRound;
            this.P1 = Math.round(typedArrayObtainStyledAttributes.getDimension(2, 0.0f));
            int iRound2 = Math.round(typedArrayObtainStyledAttributes.getDimension(1, 0.0f));
            this.V1 = iRound2;
            this.T1 = iRound2;
            this.y2 = Math.round(typedArrayObtainStyledAttributes.getDimension(5, 0.0f));
            this.P2 = typedArrayObtainStyledAttributes.getBoolean(10, false);
            this.x2 = this.p2 + (this.H2 * 2);
            this.T2 = Math.round(typedArrayObtainStyledAttributes.getDimension(11, this.y2 - C2182331AMi.LIZJ));
            int i4 = this.T1;
            this.G2 = (i4 - this.x2) / 2;
            this.C2 = (i4 - this.p2) / 2;
            this.W = typedArrayObtainStyledAttributes.getBoolean(8, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void LJIIL(int i, float f, float f2, boolean z) {
        this.j.setStartX(f);
        AudioTrackView audioTrackView = this.H;
        audioTrackView.g = (int) getAudioStartTranslationX();
        audioTrackView.invalidate();
        this.i.setStartX(f2);
        LJIILL((int) this.j.getStartX(), (int) this.i.getStartX());
        this.R = i;
        LJJIL();
        TimonTransmit.android_view_View_post(this, new ARunnableS22S0110000_46(this, z, 0));
    }

    public final void LJ(FragmentActivity fragmentActivity, CutMultiVideoViewModel cutMultiVideoViewModel, List list, int i) {
        int i2;
        this.T = i;
        this.f = fragmentActivity;
        this.h = cutMultiVideoViewModel;
        this.g = (VideoEditViewModel) C0R63.LIZ(this, fragmentActivity, null).get(VideoEditViewModel.class);
        if (cutMultiVideoViewModel.l) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                VideoSegment videoSegment = (VideoSegment) it.next();
                videoSegment.c = cutMultiVideoViewModel.f12377m;
                videoSegment.g = OpenOptimizeTakePhotoMaxW.OPTION_W;
                videoSegment.h = OpenOptimizeTakePhotoMaxH.OPTION_H;
            }
        }
        this.g.kl1(list);
        this.b = C706770RhA.LJIIIZ(this.f);
        this.V = 0;
        this.U = 0;
        List<VideoSegment> listBl1 = this.g.bl1();
        FragmentActivity fragmentActivity2 = this.f;
        int i3 = this.T2;
        int i4 = C2182331AMi.LIZ;
        int iLJIIIZ = C706770RhA.LJIIIZ(fragmentActivity2) - (i3 * 2);
        int i5 = C2182331AMi.LIZJ;
        int i6 = i5 * 2;
        C2182321AMh c2182321AMh = new C2182321AMh(listBl1, iLJIIIZ - i6);
        this.D = c2182321AMh;
        long j = this.d;
        boolean z = this.e;
        c2182321AMh.LJII = j;
        c2182321AMh.LJIIJ = z;
        c2182321AMh.LJIIIIZZ = this.c;
        View viewInflate = View.inflate(this.f, R.layout.__res_0x7f0d4432, this);
        this.f12391t = (RTLLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fgw);
        this.u = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fgv);
        this.E = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jj3);
        this.F = (MVRecycleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jj8);
        this.G = (MVRecycleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ye4);
        this.H = (AudioTrackView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a99);
        this.I = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tj__res_0x7f0a80b7);
        this.f12388J = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content_layout);
        if (this.T == 1) {
            this.H0 = new C2182311AMg();
            this.D.LIZIZ(this.g.el1(), this.g.bl1());
        } else {
            VideoSegment videoSegment2 = this.g.bl1().get(0);
            this.L0 = new C1AMT(videoSegment2);
            this.D.LIZJ(this.T, videoSegment2.c, videoSegment2.LJII(), videoSegment2.LJI(true));
        }
        this.Q = (this.b - (this.T2 * 2)) - i6;
        this.P = -i5;
        View view = this.f12388J;
        if (this.P2) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        view.setVisibility(i2);
        int i7 = this.T2 + i5;
        this.f12388J.setBackground(C674970QSu.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061c28), 0, (int) UIUtils.dip2Px(getContext(), 1.0f), 0));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f12388J.getLayoutParams();
        layoutParams.topMargin = this.C2;
        layoutParams.setMarginStart(i7);
        layoutParams.setMarginEnd(i7);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f12388J, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.G.getLayoutParams();
        layoutParams2.topMargin = this.C2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.G, layoutParams2);
        MVRecycleView mVRecycleView = this.G;
        int i8 = this.T2 + i5;
        mVRecycleView.setPadding(i8, 0, i8, 0);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.F.getLayoutParams();
        layoutParams3.topMargin = this.C2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.F, layoutParams3);
        MVRecycleView mVRecycleView2 = this.F;
        int i9 = this.T2 + i5;
        mVRecycleView2.setPadding(i9, 0, i9, 0);
        int screenWidth = UIUtils.getScreenWidth(getContext()) - ((this.T2 + i5) * 2);
        C735250Sm0 c735250Sm0 = new C735250Sm0();
        c735250Sm0.LIZ = new int[]{this.g2, this.p2, screenWidth};
        c735250Sm0.LIZIZ = this.g.bl1();
        c735250Sm0.LIZJ = this.D.LIZIZ;
        c735250Sm0.LIZLLL = 2;
        c735250Sm0.LJ = this.M;
        c735250Sm0.LJFF = this.N;
        this.L = new C2182411AMq(this.f, c735250Sm0.LIZ(), this);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.H.getLayoutParams();
        layoutParams4.height = this.p2;
        layoutParams4.topMargin = this.C2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.H, layoutParams4);
        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.I.getLayoutParams();
        layoutParams5.height = this.p2;
        layoutParams5.topMargin = this.C2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.I, layoutParams5);
        View view2 = this.I;
        int i10 = this.T2 + i5;
        view2.setPadding(i10, 0, i10, 0);
        if (this.M != null) {
            C2182411AMq c2182411AMq = this.L;
            boolean z2 = this.C.LIZIZ;
            InterfaceC2182391AMo interfaceC2182391AMo = c2182411AMq.e;
            if (interfaceC2182391AMo instanceof C2182401AMp) {
                ((C2182401AMp) interfaceC2182391AMo).b = z2;
            }
        }
        C2182411AMq c2182411AMq2 = this.L;
        boolean z3 = this.L1;
        InterfaceC2182391AMo interfaceC2182391AMo2 = c2182411AMq2.e;
        if (interfaceC2182391AMo2 instanceof VEMediaParserFrameProviderImpl) {
            ((VEMediaParserFrameProviderImpl) interfaceC2182391AMo2).b = z3;
        }
        this.G.setAdapter(c2182411AMq2);
        this.G.setLayoutManager(new MVLinearLayoutManager(this.f));
        this.G.addOnScrollListener(this.G3);
        this.G.setflingScale(0.12d);
        C735250Sm0 c735250Sm02 = new C735250Sm0();
        c735250Sm02.LIZ = new int[]{this.g2, this.p2, screenWidth};
        c735250Sm02.LIZIZ = this.g.bl1();
        c735250Sm02.LIZJ = this.D.LIZIZ;
        c735250Sm02.LIZLLL = 1;
        c735250Sm02.LJ = this.M;
        C2182411AMq c2182411AMq3 = new C2182411AMq(this.f, c735250Sm02.LIZ(), this);
        this.K = c2182411AMq3;
        if (this.M != null) {
            boolean z4 = this.C.LIZIZ;
            InterfaceC2182391AMo interfaceC2182391AMo3 = c2182411AMq3.e;
            if (interfaceC2182391AMo3 instanceof C2182401AMp) {
                ((C2182401AMp) interfaceC2182391AMo3).b = z4;
            }
        }
        boolean z5 = this.L1;
        InterfaceC2182391AMo interfaceC2182391AMo4 = c2182411AMq3.e;
        if (interfaceC2182391AMo4 instanceof VEMediaParserFrameProviderImpl) {
            ((VEMediaParserFrameProviderImpl) interfaceC2182391AMo4).b = z5;
        }
        this.F.setAdapter(c2182411AMq3);
        this.F.setLayoutManager(new ScrollInterceptedLayoutManager(this.f));
        this.F.setflingScale(0.12d);
        this.F.addOnScrollListener(this.G3);
        if (this.T != 0 && !this.P0) {
            this.G.setVisibility(8);
            this.F.setVisibility(0);
        } else {
            this.G.setVisibility(0);
            this.F.setVisibility(8);
            if (this.h.l) {
                C2182411AMq c2182411AMq4 = this.L;
                c2182411AMq4.q = true;
                c2182411AMq4.r = this.x1;
            }
            C2182411AMq c2182411AMq5 = this.L;
            c2182411AMq5.i = this.C1;
            c2182411AMq5.h = this.y1;
        }
        if (this.v1) {
            LJI();
        }
        this.u.setImageDrawable(C674970QSu.LIZIZ(0, -1, 1, this.P1 / 2));
        LIZLLL();
        if (this.f12389O) {
            this.u.setVisibility(4);
            this.G.setVisibility(0);
            this.F.setVisibility(8);
            LJIL(false);
            setVisibility(0);
        }
        LIZ();
        this.u1 = true;
    }
}

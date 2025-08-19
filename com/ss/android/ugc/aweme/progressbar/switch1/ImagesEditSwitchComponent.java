package com.ss.android.ugc.aweme.progressbar.switch1;

import X.C0RDX;
import X.C0SVV;
import X.C1370670lfC;
import X.C1900290zRQ;
import X.C1G59;
import X.C2268221DjV;
import X.C511490Juy;
import X.C694510R5y;
import X.C696380RDd;
import X.C696390RDe;
import X.C701690RXo;
import X.C703410Rbk;
import X.C730760Sel;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC716300RwX;
import X.InterfaceC721410SBk;
import X.InterfaceC730750Sek;
import Y.AUListenerS197S0100000_12;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Application;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.cutsame.util.FileUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.musicprovider.util.RhythmMusicUtil;
import dmt.av.video.VEPreviewMusicParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class ImagesEditSwitchComponent extends LogicComponent<InterfaceC721410SBk> implements InterfaceC721410SBk, InterfaceC680210QfQ {
    public static final /* synthetic */ int M = 0;
    public final C694510R5y A;
    public final MutableLiveData<Boolean> B;
    public final MutableLiveData C;
    public final MutableLiveData<Boolean> D;
    public final MutableLiveData E;
    public final C694510R5y<Boolean> F;
    public final C694510R5y G;
    public final C694510R5y<Unit> H;
    public final C694510R5y I;

    /* renamed from: J, reason: collision with root package name */
    public final C694510R5y<List<Integer>> f11923J;
    public final ImagesEditSwitchComponent K;
    public final int L;
    public final ObjectContainer a;
    public final int b;
    public final int c;
    public boolean d;
    public int e;
    public final Lazy f;
    public final Lazy g;
    public int h;
    public boolean i;
    public final ArrayList<Integer> j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f11924m;
    public int n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11925t;
    public boolean u;
    public final C694510R5y<Unit> v;
    public final C694510R5y w;
    public final C694510R5y<Float> x;
    public final C694510R5y y;
    public final C694510R5y<Unit> z;

    @Override // X.InterfaceC721410SBk
    public final MutableLiveData BO() {
        return this.C;
    }

    @Override // X.InterfaceC721410SBk
    public final C694510R5y TE0() {
        return this.I;
    }

    @Override // X.InterfaceC721410SBk
    public final MutableLiveData Tb1() {
        return this.E;
    }

    @Override // X.InterfaceC721410SBk
    public final C694510R5y U91() {
        return this.w;
    }

    @Override // X.InterfaceC721410SBk
    public final C694510R5y Z7() {
        return this.A;
    }

    @Override // X.InterfaceC721410SBk
    public final C694510R5y bf() {
        return this.y;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.K;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC721410SBk
    public final C694510R5y xo0() {
        return this.G;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        this.f11925t = false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        this.f11925t = true;
    }

    public final ValueAnimator t0() {
        return (ValueAnimator) this.f.getValue();
    }

    @Override // X.InterfaceC721410SBk
    public final void fh() {
        C1370670lfC tag = C1370670lfC.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        t0().cancel();
    }

    public static boolean z0() {
        C696380RDd c696380RDdLIZ;
        List<String> listLIZ;
        if (!C0RDX.LIZ() || (c696380RDdLIZ = C696390RDe.LIZ()) == null || (listLIZ = c696380RDdLIZ.LIZ()) == null || listLIZ.isEmpty()) {
            return true;
        }
        boolean zContains = listLIZ.contains("image_beat");
        C1370670lfC tag = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImagesEditSwitchComponent:isToolbarSupportImageBeat] supported: ");
        sb.append(zContains);
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        return zContains;
    }

    @Override // X.InterfaceC721410SBk
    public final boolean T51() {
        boolean z;
        int i = this.e;
        if ((i != this.b || !this.d) && i != this.c) {
            z = false;
        } else {
            z = true;
        }
        C1370670lfC tag = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImagesEditSwitchComponent:hasAutoSwitch] result: ");
        sb.append(z);
        sb.append(", switchMode: ");
        sb.append(this.e);
        sb.append(", canPlay: ");
        sb.append(this.d);
        StringBuilderCache.release(sb);
        int i2 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        return z;
    }

    @Override // X.InterfaceC721410SBk
    public final void Vx() {
        C1370670lfC tag = C1370670lfC.LIZIZ;
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        eE();
        t0().cancel();
        this.e = 0;
        this.x.LJI(Float.valueOf(1.0f));
        this.H.LJI(Unit.INSTANCE);
    }

    @Override // X.InterfaceC721410SBk
    public final void eE() {
        C1370670lfC tag = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImagesEditSwitchComponent:pauseDetectByDefault] pauseDetectByDefault animator.isRunning: ");
        sb.append(t0().isRunning());
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (this.u) {
            return;
        }
        this.u = true;
        t0().pause();
    }

    public final boolean A0() {
        boolean z;
        Boolean value = this.D.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) && Intrinsics.areEqual(this.B.getValue(), bool)) {
            z = true;
        } else {
            z = false;
        }
        C1370670lfC tag = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImagesEditSwitchComponent:isUseBeatMode] result: ");
        sb.append(z);
        sb.append(", enableBeatLiveData: ");
        sb.append(this.D.getValue());
        sb.append(", selectBeatLiveData: ");
        sb.append(this.B.getValue());
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        return z;
    }

    public final void D0() {
        int iNextIndex;
        Iterator<Integer> it = this.j.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (it.next().intValue() >= this.k) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        this.f11924m = i;
        ArrayList<Integer> arrayList = this.j;
        ListIterator<Integer> listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (listIterator.previous().intValue() <= this.l) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        this.n = iNextIndex;
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.r = false;
        C1370670lfC tag = C1370670lfC.LIZIZ;
        int i2 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // X.InterfaceC721410SBk
    public final void Sg1() {
        boolean zBooleanValue;
        Boolean value = this.B.getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (FD0(zBooleanValue)) {
            this.B.setValue(Boolean.valueOf(!zBooleanValue));
        }
        this.u = false;
        C1370670lfC tag = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImageEditBeatComponent:onBeatClick] ");
        sb.append(this.B.getValue());
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Keva keva = C730760Sel.LIZ;
        Boolean value2 = this.B.getValue();
        if (value2 != null) {
            C730760Sel.LIZ.storeBoolean("key_is_open_switch", value2.booleanValue());
        }
        D0();
        E0(this.d);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        TimonTransmit.android_animation_Animator_addListener(t0(), new AnimatorListenerAdapter() { // from class: X.0Sei
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationRepeat(animation);
                this.a.z.LJI(Unit.INSTANCE);
                C1370670lfC tag = C1370670lfC.LIZIZ;
                int i = C1G59.LIZ;
                Intrinsics.checkNotNullParameter(tag, "tag");
            }
        });
        t0().addUpdateListener(new AUListenerS197S0100000_12(this, 4));
        InterfaceC716300RwX interfaceC716300RwX = (InterfaceC716300RwX) this.g.getValue();
        if (interfaceC716300RwX != null) {
            interfaceC716300RwX.Cl().observe(this, new C511490Juy(new ALambdaS901S0100000_17(this, 109)));
            interfaceC716300RwX.ao().observe(this, new C511490Juy(new ALambdaS901S0100000_17(this, 110)));
            interfaceC716300RwX.H51().observe(this, new C511490Juy(new ALambdaS901S0100000_17(this, 111)));
            interfaceC716300RwX.LLIILZL().observe(this, new C511490Juy(new ALambdaS896S0100000_12(this, 729)));
        }
    }

    public final boolean x0() {
        int i;
        int i2;
        boolean z = true;
        if (!(!this.j.isEmpty()) || (i = this.k) < 0 || this.l <= i || (i2 = this.f11924m) < 0 || this.n <= i2) {
            z = false;
        }
        C1370670lfC c1370670lfC = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImagesEditSwitchComponent:isMusicValid] isMusicValid: ");
        sb.append(z);
        sb.append(", beatPoints: ");
        sb.append(this.j.size());
        sb.append(", startMusicInMS: ");
        sb.append(this.k);
        sb.append(", endMusicInMS: ");
        sb.append(this.l);
        sb.append(", headBeatPointIndex: ");
        sb.append(this.f11924m);
        sb.append(", tailBeatPointIndex: ");
        sb.append(this.n);
        C1G59.LIZJ(c1370670lfC, StringBuilderCache.release(sb));
        return z;
    }

    @Override // X.InterfaceC721410SBk
    public final boolean FD0(boolean z) {
        if (z && this.e == 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC721410SBk
    public final void UV(boolean z) {
        E0(this.d);
        vy0(z);
    }

    public final void I0(int i) {
        boolean z;
        C1370670lfC tag = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImagesEditSwitchComponent:setAnimationDuration] durationInMS: ");
        sb.append(i);
        sb.append(", isValid: ");
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        int i2 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (i <= 0) {
            return;
        }
        t0().cancel();
        t0().setDuration(i);
        t0().start();
    }

    public final void u0(VEPreviewMusicParams vEPreviewMusicParams) {
        int i;
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        AVMusic aVMusic2 = null;
        if (vEPreviewMusicParams != null && vEPreviewMusicParams.a != null && aVMusic != null) {
            aVMusic2 = aVMusic;
        }
        int i2 = 0;
        if (vEPreviewMusicParams != null) {
            i = vEPreviewMusicParams.b;
            i2 = vEPreviewMusicParams.b + vEPreviewMusicParams.c;
        } else {
            i = 0;
        }
        C1370670lfC tag = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImagesEditSwitchComponent:initImageSwitcher] curMusic: ");
        sb.append(aVMusic);
        sb.append(", startInS: ");
        sb.append(i);
        sb.append(", endInMS: ");
        sb.append(i2);
        StringBuilderCache.release(sb);
        int i3 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        MM(aVMusic2, i, i2);
    }

    @Override // X.InterfaceC721410SBk
    public final void vy0(boolean z) {
        if (!this.u) {
            C1370670lfC tag = C1370670lfC.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[ImagesEditSwitchComponent:resumeDetect] animator.isPaused: ");
            sb.append(t0().isPaused());
            StringBuilderCache.release(sb);
            int i = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            return;
        }
        if (!T51()) {
            this.x.LJI(Float.valueOf(1.0f));
            C1370670lfC tag2 = C1370670lfC.LIZIZ;
            int i2 = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag2, "tag");
            return;
        }
        if (!z) {
            C1370670lfC tag3 = C1370670lfC.LIZIZ;
            int i3 = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag3, "tag");
            return;
        }
        this.o = -1;
        this.u = false;
        C1370670lfC tag4 = C1370670lfC.LIZIZ;
        int i4 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag4, "tag");
        this.x.LJI(Float.valueOf(0.0f));
        t0().cancel();
        t0().start();
    }

    public final void E0(boolean z) {
        this.d = z;
        C1370670lfC tag = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImagesEditSwitchComponent:resetSwitchMode] autoPlay: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        t0().cancel();
        if (A0()) {
            this.e = this.c;
            t0().setRepeatCount(0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[ImagesEditSwitchComponent:resetSwitchMode] switchMode: ");
            sb2.append(this.c);
            StringBuilderCache.release(sb2);
            return;
        }
        if (this.h > 1) {
            this.e = this.b;
            t0().setDuration((long) (C703410Rbk.LIZ() * 1000));
            t0().setRepeatCount(-1);
            if (this.d) {
                t0().start();
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[ImagesEditSwitchComponent:resetSwitchMode] switchMode: ");
            sb3.append(this.b);
            StringBuilderCache.release(sb3);
            return;
        }
        this.e = 0;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[ImagesEditSwitchComponent:resetSwitchMode] switchMode: ");
        sb4.append(0);
        StringBuilderCache.release(sb4);
    }

    @Override // X.InterfaceC721410SBk
    public final void bS0(int i) {
        C1370670lfC tag = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImagesEditSwitchComponent:onMusicProgress] 1-> musicProgress: ");
        sb.append(i);
        sb.append(", nextSwitchTimeInMS: ");
        sb.append(this.p);
        sb.append(", lastSwitchTimeInMS: ");
        sb.append(this.o);
        sb.append(", isUseBeatMode: ");
        sb.append(A0());
        sb.append(", hasAutoSwitch: ");
        sb.append(T51());
        sb.append(", checkSwitchUntilMusicRestart: ");
        sb.append(this.r);
        StringBuilderCache.release(sb);
        int i2 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (A0() && T51() && !this.u) {
            if (!x0()) {
                C1G59.LJI(tag, "[ImagesEditSwitchComponent:onMusicProgress] isMusicValid: false");
                return;
            }
            if (this.o < 0) {
                this.o = i;
                Triple<Integer, Integer, Boolean> tripleS0 = s0(i);
                this.p = tripleS0.getFirst().intValue();
                I0(tripleS0.getSecond().intValue());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[ImagesEditSwitchComponent:onMusicProgress] 2-> lastSwitchTimeInMS: ");
                sb2.append(this.o);
                sb2.append(", nextSwitchTimeInMS: ");
                sb2.append(this.p);
                sb2.append(" animationDuration: ");
                sb2.append(tripleS0.getSecond().intValue());
                StringBuilderCache.release(sb2);
            }
            if (this.q - i > 200) {
                this.r = false;
            }
            if (!this.r) {
                int i3 = this.p;
                if (i - i3 > this.s) {
                    this.o = i3;
                    Triple<Integer, Integer, Boolean> tripleS02 = s0(i3);
                    this.p = tripleS02.getFirst().intValue();
                    I0(tripleS02.getSecond().intValue());
                    this.r = tripleS02.getThird().booleanValue();
                    this.z.LJI(Unit.INSTANCE);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[ImagesEditSwitchComponent:onMusicProgress] nextEvent lastSwitchTimeInMS: ");
                    sb3.append(this.o);
                    sb3.append(", nextSwitchTimeInMS: ");
                    sb3.append(this.p);
                    sb3.append(", animationDuration: ");
                    sb3.append(tripleS02.getSecond().intValue());
                    sb3.append(", checkSwitchUntilMusicRestart: ");
                    sb3.append(this.r);
                    StringBuilderCache.release(sb3);
                }
            }
            this.q = i;
        }
    }

    public final Triple<Integer, Integer, Boolean> s0(int i) {
        boolean z;
        boolean z2;
        int iIntValue;
        int iIntValue2;
        int singleImageMinBeatDuration = AVExternalServiceImpl.LIZ().abTestService().getSingleImageMinBeatDuration();
        int singleImageMaxBeatDuration = AVExternalServiceImpl.LIZ().abTestService().getSingleImageMaxBeatDuration();
        Iterator<Integer> it = this.j.iterator();
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                if (it.next().intValue() > i) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= this.f11924m && i2 <= this.n) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (this.l - i > singleImageMaxBeatDuration) {
                int i3 = i + singleImageMaxBeatDuration;
                C1370670lfC tag = C1370670lfC.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[ImageEditBeatComponent:findNextSwitchTimeInMS] fallback1: nextTime: ");
                sb.append(i3);
                sb.append(", animDuration: ");
                sb.append(singleImageMaxBeatDuration);
                sb.append(", curSwitchTimeInMS: ");
                sb.append(i);
                sb.append(", singlePhotoMaxDuration: ");
                sb.append(singleImageMaxBeatDuration);
                sb.append(", headIndex: ");
                sb.append(this.f11924m);
                sb.append(", tailIndex: ");
                sb.append(this.n);
                sb.append(", beatPointsSize: ");
                sb.append(this.j.size());
                sb.append(", startMusicInMS: ");
                sb.append(this.k);
                sb.append(", endMusicInMS: ");
                sb.append(this.l);
                StringBuilderCache.release(sb);
                int i4 = C1G59.LIZ;
                Intrinsics.checkNotNullParameter(tag, "tag");
                return new Triple<>(Integer.valueOf(i3), Integer.valueOf(singleImageMaxBeatDuration), Boolean.FALSE);
            }
            i2 = this.n;
        }
        C1370670lfC tag2 = C1370670lfC.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[ImageEditBeatComponent:findNextSwitchTimeInMS] curSwitchTimeInMS: ");
        sb2.append(i);
        sb2.append(", findFromHead: ");
        sb2.append(z);
        sb2.append(", startIndex: ");
        sb2.append(i2);
        sb2.append(", headIndex: ");
        sb2.append(this.f11924m);
        sb2.append(", tailIndex: ");
        sb2.append(this.n);
        sb2.append(", beatPointsSize: ");
        sb2.append(this.j.size());
        sb2.append(", singlePhotoMinDuration: ");
        sb2.append(singleImageMinBeatDuration);
        sb2.append(", singlePhotoMaxDuration: ");
        sb2.append(singleImageMaxBeatDuration);
        StringBuilderCache.release(sb2);
        int i5 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag2, "tag");
        if (!z) {
            for (int i6 = i2; i6 <= this.n; i6++) {
                int iIntValue3 = this.j.get(i6).intValue() - i;
                if (iIntValue3 > singleImageMinBeatDuration) {
                    if (iIntValue3 < singleImageMaxBeatDuration) {
                        Integer num = this.j.get(i6);
                        Intrinsics.checkNotNullExpressionValue(num, "get(...)");
                        iIntValue2 = num.intValue();
                        singleImageMaxBeatDuration = iIntValue3;
                    } else {
                        iIntValue2 = i + singleImageMaxBeatDuration;
                    }
                    C1370670lfC tag3 = C1370670lfC.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[ImageEditBeatComponent:findNextSwitchTimeInMS] find to tail: nextTime: ");
                    sb3.append(iIntValue2);
                    sb3.append(", animDuration: ");
                    sb3.append(singleImageMaxBeatDuration);
                    sb3.append(", duration: ");
                    sb3.append(iIntValue3);
                    sb3.append(", index: ");
                    sb3.append(i6);
                    sb3.append(", tailBeatPointIndex: ");
                    sb3.append(this.n);
                    StringBuilderCache.release(sb3);
                    Intrinsics.checkNotNullParameter(tag3, "tag");
                    return new Triple<>(Integer.valueOf(iIntValue2), Integer.valueOf(singleImageMaxBeatDuration), Boolean.FALSE);
                }
            }
        }
        for (int i7 = this.f11924m; i7 < i2; i7++) {
            int iIntValue4 = this.j.get(i7).intValue();
            int i8 = this.k;
            int i9 = this.l - i;
            int i10 = (iIntValue4 - i8) + i9;
            if (i10 > singleImageMinBeatDuration) {
                if (i10 < singleImageMaxBeatDuration) {
                    Integer num2 = this.j.get(i7);
                    Intrinsics.checkNotNullExpressionValue(num2, "get(...)");
                    iIntValue = num2.intValue();
                    singleImageMaxBeatDuration = i10;
                } else {
                    iIntValue = (singleImageMaxBeatDuration - i9) + i8;
                }
                C1370670lfC tag4 = C1370670lfC.LIZIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[ImageEditBeatComponent:findNextSwitchTimeInMS] find from head: nextTime: ");
                sb4.append(iIntValue);
                sb4.append(", animDuration: ");
                sb4.append(singleImageMaxBeatDuration);
                sb4.append(", duration: ");
                sb4.append(i10);
                sb4.append(", totalHeadDuration: ");
                sb4.append(this.j.get(i7).intValue() - this.k);
                sb4.append(", index: ");
                sb4.append(i7);
                sb4.append(", headBeatPointIndex: ");
                sb4.append(this.f11924m);
                StringBuilderCache.release(sb4);
                Intrinsics.checkNotNullParameter(tag4, "tag");
                return new Triple<>(Integer.valueOf(iIntValue), Integer.valueOf(singleImageMaxBeatDuration), Boolean.TRUE);
            }
        }
        int i11 = i + singleImageMaxBeatDuration;
        int i12 = this.l;
        if (i11 < i12) {
            z2 = false;
        } else {
            i11 = (this.k + i11) - i12;
            z2 = true;
        }
        C1370670lfC c1370670lfC = C1370670lfC.LIZIZ;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("[ImageEditBeatComponent:findNextSwitchTimeInMS] fallback2: nextTime: ");
        sb5.append(i11);
        sb5.append(", animDuration: ");
        sb5.append(singleImageMaxBeatDuration);
        sb5.append(", curSwitchTimeInMS: ");
        sb5.append(i);
        sb5.append(", singlePhotoMaxDuration: ");
        sb5.append(singleImageMaxBeatDuration);
        sb5.append(", startMusicInMS: ");
        sb5.append(this.k);
        sb5.append(", endMusicInMS: ");
        sb5.append(this.l);
        C1G59.LJI(c1370670lfC, StringBuilderCache.release(sb5));
        return new Triple<>(Integer.valueOf(i11), Integer.valueOf(singleImageMaxBeatDuration), Boolean.valueOf(z2));
    }

    @Override // X.InterfaceC721410SBk
    public final void im0(int i, boolean z) {
        C1370670lfC tag = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImagesEditSwitchComponent:onItemSizeChanged] size: ");
        sb.append(i);
        sb.append(", autoPlay: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        int i2 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        B0(this, i, false, 2);
        E0(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0075 A[PHI: r2
      0x0075: PHI (r2v5 int) = (r2v0 int), (r2v0 int), (r2v6 int) binds: [B:5:0x0063, B:7:0x0069, B:11:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0095 A[PHI: r2
      0x0095: PHI (r2v1 int) = (r2v0 int), (r2v5 int), (r2v5 int), (r2v5 int), (r2v6 int) binds: [B:3:0x005d, B:18:0x0087, B:20:0x0093, B:16:0x0081, B:11:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ImagesEditSwitchComponent(com.bytedance.objectcontainer.ObjectContainer r6, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r7) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.progressbar.switch1.ImagesEditSwitchComponent.<init>(com.bytedance.objectcontainer.ObjectContainer, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):void");
    }

    public final void N0(int i, int i2, List list) {
        C1370670lfC tag = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImageEditBeatComponent:updateImageBeats] ");
        sb.append(list);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        StringBuilderCache.release(sb);
        int i3 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        F0(i, i2, list);
        B0(this, 0, x0(), 1);
        E0(this.d);
    }

    public final void F0(int i, int i2, List list) {
        Integer numValueOf;
        C1370670lfC tag = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImagesEditSwitchComponent:saveBeatInfo] pointsSize: ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", startInMS: ");
        sb.append(i);
        sb.append(", endInMS: ");
        sb.append(i2);
        StringBuilderCache.release(sb);
        int i3 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (list != null && !list.isEmpty()) {
            this.j.clear();
            this.j.addAll(list);
            this.f11923J.LJI(this.j);
            this.k = i;
            this.l = i2;
            D0();
            return;
        }
        this.j.clear();
        this.f11923J.LJI(this.j);
        this.k = 0;
        this.l = 0;
        D0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0Seh] */
    @Override // X.InterfaceC721410SBk
    public final void MM(final AVMusic aVMusic, final int i, final int i2) {
        boolean z;
        Pair pair;
        String path;
        ALambdaS848S0100000_17 aLambdaS848S0100000_17 = new ALambdaS848S0100000_17(this, 167);
        if (!z0()) {
            C1370670lfC tag = C1370670lfC.LIZIZ;
            int i3 = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            aLambdaS848S0100000_17.invoke();
            return;
        }
        if (aVMusic == null) {
            C1370670lfC tag2 = C1370670lfC.LIZIZ;
            int i4 = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag2, "tag");
            aLambdaS848S0100000_17.invoke();
            return;
        }
        final ?? r7 = new InterfaceC730750Sek() { // from class: X.0Seh
            @Override // X.InterfaceC730750Sek
            public final void LIZ(AVMusic avMusic, List<Integer> list) {
                Intrinsics.checkNotNullParameter(avMusic, "avMusic");
                AVMusic aVMusic2 = C701690RXo.LJ().LIZ;
                if (this.LIZ.f11925t && aVMusic2 != null && Intrinsics.areEqual(aVMusic2.getMusicId(), avMusic.getMusicId()) && list != null && !list.isEmpty()) {
                    C1370670lfC tag3 = C1370670lfC.LIZIZ;
                    int i5 = C1G59.LIZ;
                    Intrinsics.checkNotNullParameter(tag3, "tag");
                    this.LIZ.N0(i, i2, list);
                }
            }
        };
        String strLIZ = RhythmMusicUtil.LIZ(aVMusic.extra);
        C1370670lfC tag3 = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImagesEditBeatHelper:getImageBeats] imageBeatUrl: ");
        sb.append(strLIZ);
        StringBuilderCache.release(sb);
        int i5 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag3, "tag");
        if (strLIZ != null && strLIZ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (path = aVMusic.getPath()) != null && path.length() != 0) {
            String path2 = aVMusic.getPath();
            Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
            final String strLIZIZ = C1900290zRQ.LIZIZ(path2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[ImagesEditBeatHelper:getImageBeats] imageBeatPath: ");
            sb2.append(strLIZIZ);
            StringBuilderCache.release(sb2);
            FileUtils fileUtils = FileUtils.LIZ;
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            fileUtils.getClass();
            if (!FileUtils.LJFF(applicationLIZIZ, strLIZIZ)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[BeatDownload] ImagesEditBeatHelper:getImageBeats musicTitle: ");
                sb3.append(aVMusic.musicName);
                StringBuilderCache.release(sb3);
                C1900290zRQ.LIZ(C2268221DjV.LIZIZ(), strLIZ, strLIZIZ, new AbsDownloadListener() { // from class: X.0Sej
                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        super.onSuccessed(downloadInfo);
                        InterfaceC730750Sek interfaceC730750Sek = r7;
                        if (interfaceC730750Sek != null) {
                            String str = strLIZIZ;
                            AVMusic aVMusic2 = aVMusic;
                            List<Integer> listLIZ = C0SVV.LIZ(str);
                            if (listLIZ != null && !listLIZ.isEmpty()) {
                                interfaceC730750Sek.LIZ(aVMusic2, listLIZ);
                            }
                        }
                    }
                });
                C1G59.LJI(tag3, "[ImagesEditBeatHelper:getImageBeats] failed: imageBeatPath not exist");
                pair = new Pair(Boolean.TRUE, null);
            } else {
                pair = new Pair(Boolean.TRUE, C0SVV.LIZ(strLIZIZ));
            }
        } else {
            C1G59.LJI(tag3, "[ImagesEditBeatHelper:getImageBeats] failed: imageBeatUrl or music path is null");
            pair = new Pair(Boolean.FALSE, null);
        }
        List list = (List) pair.getSecond();
        if (list != null && !list.isEmpty()) {
            N0(i, i2, list);
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[ImageEditBeatComponent:initMusicParams] ");
        sb4.append(list);
        StringBuilderCache.release(sb4);
        aLambdaS848S0100000_17.invoke();
        this.F.LJI(pair.getFirst());
    }

    public static void B0(ImagesEditSwitchComponent imagesEditSwitchComponent, int i, boolean z, int i2) {
        boolean z2;
        if ((i2 & 1) != 0) {
            i = imagesEditSwitchComponent.h;
        }
        if ((i2 & 2) != 0) {
            z = imagesEditSwitchComponent.i;
        }
        imagesEditSwitchComponent.h = i;
        imagesEditSwitchComponent.i = z;
        boolean zZ0 = z0();
        boolean z3 = true;
        if (i > imagesEditSwitchComponent.L) {
            z2 = true;
        } else {
            z2 = false;
        }
        MutableLiveData<Boolean> mutableLiveData = imagesEditSwitchComponent.D;
        if (!zZ0 || !z || !z2) {
            z3 = false;
        }
        mutableLiveData.setValue(Boolean.valueOf(z3));
        C1370670lfC tag = C1370670lfC.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImagesEditSwitchComponent:onBeatConfigChanged] beatSwitchValid: ");
        sb.append(zZ0);
        sb.append(", sizeValid: ");
        sb.append(z2);
        sb.append(", musicValid: ");
        sb.append(z);
        sb.append(", imageSize: ");
        sb.append(imagesEditSwitchComponent.h);
        StringBuilderCache.release(sb);
        int i3 = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
    }
}

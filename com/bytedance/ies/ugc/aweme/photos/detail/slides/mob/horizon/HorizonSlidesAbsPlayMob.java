package com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon;

import X.C03CW;
import X.C1028470clG;
import X.C1043940dAD;
import X.C1044620dBJ;
import X.C1068800doJ;
import X.C1079320e5H;
import X.C1300520jq3;
import X.C1349370l6q;
import X.C1499630p1C;
import X.C14KB;
import X.C1660020tBt;
import X.C1660490tCe;
import X.C1661740tEf;
import X.C1663010tGi;
import X.C1664360tIt;
import X.C1664600tJH;
import X.C1664620tJJ;
import X.C1664670tJO;
import X.C1664690tJQ;
import X.C1664720tJT;
import X.C16EO;
import X.C1965607gB;
import X.C21588319Ty;
import X.C21629519e6;
import X.InterfaceC1067450dm8;
import X.InterfaceC1661570tEO;
import X.InterfaceC1661810tEm;
import android.os.SystemClock;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoPlayFinishMobOpt;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoPlayFinishThreshold;
import com.bytedance.ies.ugc.aweme.photos.ab.SlidesPlayMobTimerDuration;
import com.bytedance.ies.ugc.aweme.photos.mob.PhotosPlayMobAssistant;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public abstract class HorizonSlidesAbsPlayMob implements InterfaceC1661570tEO, ViewPager.OnPageChangeListener, HorizonImageLoadListener, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int A = 0;
    public final ViewGroup a;
    public final CommonHorizonParams b;
    public final ICommonHorizonView c;
    public final HorizonEnterFrom d;
    public final Lazy e;
    public final Fragment f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public int j;
    public final String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final CommonHorizonConfig f7789m;
    public Aweme n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public Boolean s;

    /* renamed from: t, reason: collision with root package name */
    public float f7790t;
    public Boolean u;
    public long v;
    public Boolean w;
    public long x;
    public boolean y;
    public InterfaceC1067450dm8 z;

    public abstract void LJIL(boolean z);

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public abstract void onPause();

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onLifecycleDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onLifecycleDestroy() {
        unbind();
    }

    public boolean LJIJJ() {
        return this.r;
    }

    @Override // X.InterfaceC1661570tEO
    public final InterfaceC1661810tEm LIZIZ() {
        return LJIIZILJ();
    }

    @Override // X.InterfaceC1661570tEO
    public final void pause() {
        LJJ(false);
    }

    public final FragmentActivity LJIILIIL() {
        return (FragmentActivity) this.e.getValue();
    }

    public final C1664600tJH LJIIZILJ() {
        return (C1664600tJH) this.i.getValue();
    }

    public final C1664690tJQ LJIJI() {
        Aweme aweme = this.n;
        if (aweme != null) {
            return (C1664690tJQ) aweme.getOtherParam(this.k);
        }
        return null;
    }

    @Override // X.InterfaceC1079190e54
    public final int getReadCount() {
        C1664690tJQ c1664690tJQLJIJI = LJIJI();
        if (c1664690tJQLJIJI != null) {
            return c1664690tJQLJIJI.LIZ();
        }
        return 0;
    }

    public void LJJIJIL() {
        Lifecycle lifecycle = (Lifecycle) this.g.getValue();
        if (lifecycle != null) {
            lifecycle.removeObserver(this);
        }
        if (LJIILLIIL()) {
            EventBusWrapper.unregister(this);
        }
    }

    private final boolean LJIILJJIL() {
        if (!Intrinsics.areEqual("homepage_hot", this.b.getEventType())) {
            return false;
        }
        int i = C1660020tBt.LIZ[this.d.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    private final boolean LJIILLIIL() {
        if (!Intrinsics.areEqual("homepage_hot", this.b.getEventType())) {
            return false;
        }
        int i = C1660020tBt.LIZ[this.d.ordinal()];
        if (i != 1 && i != 2) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1661570tEO
    public void LJI() {
        C1664690tJQ c1664690tJQLJIJI = LJIJI();
        if (c1664690tJQLJIJI != null && !c1664690tJQLJIJI.LIZJ) {
            if (!c1664690tJQLJIJI.LIZIZ) {
                boolean z = true;
                if (this.c.getClipCount() != 1 && (this.c.getCurrentPosition() != this.o || this.f7790t != 100.0f)) {
                    z = false;
                }
                c1664690tJQLJIJI.LIZIZ = z;
            }
            if (c1664690tJQLJIJI.LIZIZ) {
                LJJIJIIJI(c1664690tJQLJIJI, "onTimerFinish");
            }
        }
    }

    public void LJJIFFI() {
        Unit unit;
        try {
            Lifecycle lifecycle = (Lifecycle) this.g.getValue();
            if (lifecycle != null) {
                lifecycle.addObserver(this);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.sli.mob.hor.hor19", "regobs1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.c.addOnPageChangeListener(this);
        this.c.addImageLoadListener(this);
        if (LJIILLIIL()) {
            EventBusWrapper.register(this);
        }
    }

    @Override // X.InterfaceC1661570tEO
    public void unbind() {
        Aweme aweme;
        C1661740tEf c1661740tEf;
        if (!this.p) {
            return;
        }
        this.p = false;
        Aweme aweme2 = this.n;
        C1661740tEf c1661740tEf2 = null;
        if (aweme2 != null && (c1661740tEf = (C1661740tEf) aweme2.getOtherParam(this.l)) != null) {
            c1661740tEf.LIZ.remove(Integer.valueOf(hashCode()));
            c1661740tEf2 = c1661740tEf;
        }
        this.j = 0;
        LJIIZILJ().LIZIZ.clear();
        if (this.q) {
            this.q = false;
            LJJIJIL();
        }
        this.y = false;
        if (c1661740tEf2 != null && !c1661740tEf2.LIZ.isEmpty()) {
            LJJIJ(LJIJI(), "unbind");
            if (LJIILJJIL()) {
                LJJIIZI(LJIJI(), "unbind");
                return;
            }
            return;
        }
        LJIIJJI("unbind when refs empty", true);
        if (c1661740tEf2 != null && (aweme = this.n) != null) {
            aweme.removeOtherParam(this.l);
        }
    }

    @Override // X.InterfaceC1079190e54
    public final void LJII(InterfaceC1067450dm8 interfaceC1067450dm8) {
        this.z = interfaceC1067450dm8;
    }

    public final void LJIIL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void LJJ(boolean z) {
        if (!z && !this.r) {
            return;
        }
        this.r = false;
        onPause();
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onCompleted(HorizonImageLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ().LJI(params);
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onFailed(HorizonImageLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ().LJI(params);
    }

    @Override // X.InterfaceC1661570tEO
    public final void start(boolean z) {
        if (!z && this.r) {
            return;
        }
        this.r = true;
        LJIL(z);
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onBlurHashCompleted(C1664360tIt loadParams) {
        Intrinsics.checkNotNullParameter(loadParams, "loadParams");
        C1664600tJH c1664600tJHLJIIZILJ = LJIIZILJ();
        c1664600tJHLJIIZILJ.getClass();
        C1664620tJJ c1664620tJJLJ = c1664600tJHLJIIZILJ.LJ(loadParams.LIZ);
        c1664620tJJLJ.LJIIJJI = System.currentTimeMillis();
        c1664620tJJLJ.LJIIL = loadParams;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onStarted(int i) {
        C1664620tJJ c1664620tJJLJ = LJIIZILJ().LJ(i);
        if (c1664620tJJLJ.LJI != -1) {
            c1664620tJJLJ.LIZLLL = 0;
        }
        c1664620tJJLJ.LJI = 2;
        c1664620tJJLJ.LJIIIZ = C1349370l6q.LIZJ();
        c1664620tJJLJ.LJIIJ = -1L;
    }

    private final void LJIJJLI(boolean z) {
        C1664690tJQ c1664690tJQLJIJI = LJIJI();
        if (c1664690tJQLJIJI != null && !c1664690tJQLJIJI.LIZJ) {
            c1664690tJQLJIJI.LIZIZ = true;
            if (!z && !c1664690tJQLJIJI.LIZ.LIZIZ()) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPhotoFinish: byUser=");
            sb.append(z);
            LJJIJIIJI(c1664690tJQLJIJI, StringBuilderCache.release(sb));
        }
    }

    private final void LJJIJIIJIL(int i) {
        CommonHorizonStruct currentStruct = this.c.getCurrentStruct();
        if (currentStruct == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryMobShowStart position:");
        sb.append(i);
        LJIIL(StringBuilderCache.release(sb));
        List listLIZJ = C1660490tCe.LIZJ(currentStruct.getUrlStruct());
        if (listLIZJ == null) {
            return;
        }
        C1499630p1C.LIZ(listLIZJ);
    }

    public final void LJJI(String trigger) {
        boolean z;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        C1664690tJQ c1664690tJQLJIJI = LJIJI();
        if (c1664690tJQLJIJI != null) {
            C1664670tJO c1664670tJO = c1664690tJQLJIJI.LIZ;
            synchronized (c1664670tJO) {
                z = c1664670tJO.g;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pauseTimer: trigger=");
                sb.append(trigger);
                LJIIL(StringBuilderCache.release(sb));
                C1664670tJO c1664670tJO2 = c1664690tJQLJIJI.LIZ;
                c1664670tJO2.LJI(null, true);
                c1664670tJO2.LJ();
            }
        } else {
            c1664690tJQLJIJI = null;
        }
        LJJIJ(c1664690tJQLJIJI, trigger);
        LJJIIZI(c1664690tJQLJIJI, trigger);
    }

    public final void LJJII(String trigger) {
        boolean z;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        C1664690tJQ c1664690tJQLJIJI = LJIJI();
        if (c1664690tJQLJIJI != null) {
            C1664670tJO c1664670tJO = c1664690tJQLJIJI.LIZ;
            synchronized (c1664670tJO) {
                z = c1664670tJO.h;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resumeTimer: trigger=");
                sb.append(trigger);
                LJIIL(StringBuilderCache.release(sb));
                C1664670tJO c1664670tJO2 = c1664690tJQLJIJI.LIZ;
                c1664670tJO2.LJI(new C1663010tGi(this), false);
                c1664670tJO2.LJFF();
            }
        }
        LJJIIJ(trigger, false);
        LJJIII(trigger, false);
    }

    @Override // X.InterfaceC1079190e54
    public final void LJ(boolean z) {
        if (Intrinsics.areEqual(this.u, Boolean.valueOf(z))) {
            return;
        }
        this.u = Boolean.valueOf(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInPlayRegion(isIn=");
        sb.append(z);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        int i = C1660020tBt.LIZ[this.d.ordinal()];
        boolean z2 = false;
        if (i != 2) {
            if (i != 3) {
                if (i != 5 && i != 6) {
                    return;
                }
            } else if (z) {
                LJJIIJ(strRelease, false);
                return;
            } else {
                LJJIJ(LJIJI(), strRelease);
                return;
            }
        }
        if (z) {
            this.r = true;
            if (C1664720tJT.LIZ) {
                C1664720tJT.LIZ = false;
                z2 = true;
            }
            LJJIIZ(strRelease, true ^ z2);
            return;
        }
        this.r = false;
        LJJI(strRelease);
    }

    @Override // X.InterfaceC1079190e54
    public final void LJFF(boolean z) {
        if (!LJIILJJIL() || Intrinsics.areEqual(this.w, Boolean.valueOf(z))) {
            return;
        }
        this.w = Boolean.valueOf(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInPicPlayRegion(isIn=");
        sb.append(z);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        if (z) {
            LJJIII(strRelease, false);
        } else {
            if (!LJIILJJIL()) {
                return;
            }
            LJJIIZI(LJIJI(), strRelease);
        }
    }

    @Override // X.InterfaceC1661570tEO
    public final void bind(CommonHorizonModel model) {
        C1661740tEf c1661740tEf;
        Intrinsics.checkNotNullParameter(model, "model");
        this.p = true;
        this.n = model.getAweme();
        LJIIZILJ().LIZJ = model;
        Lazy lazy = PhotoPlayFinishThreshold.LIZ;
        this.o = PhotoPlayFinishThreshold.LIZ(this.n);
        Aweme aweme = this.n;
        if (aweme == null || (c1661740tEf = (C1661740tEf) aweme.getOtherParam(this.l)) == null) {
            c1661740tEf = new C1661740tEf();
            Aweme aweme2 = this.n;
            if (aweme2 != null) {
                aweme2.putOtherParams(this.l, c1661740tEf);
            }
        }
        c1661740tEf.LIZ.add(Integer.valueOf(hashCode()));
        if (!this.q) {
            this.q = true;
            LJJIFFI();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1043940dAD event) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LJIILLIIL()) {
            return;
        }
        int i = event.LIZJ;
        FragmentActivity fragmentActivityLJIILIIL = LJIILIIL();
        boolean z = false;
        if (fragmentActivityLJIILIIL != null) {
            iHashCode = fragmentActivityLJIILIIL.hashCode();
        } else {
            iHashCode = 0;
        }
        if (i != iHashCode) {
            return;
        }
        if (C1660020tBt.LIZ[this.d.ordinal()] == 2) {
            if (!Intrinsics.areEqual(this.u, Boolean.TRUE)) {
                return;
            }
        } else if (Intrinsics.areEqual(this.s, Boolean.FALSE)) {
            return;
        }
        if (!this.r && !LJIJJ()) {
            return;
        }
        if (event.LIZ != 1) {
            z = true;
        }
        LJFF(z);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        if (LJIJJ()) {
            C1664690tJQ c1664690tJQLJIJI = LJIJI();
            if (c1664690tJQLJIJI != null) {
                c1664690tJQLJIJI.LIZLLL.add(Integer.valueOf(i));
            }
            if (this.j != i) {
                LJIIZILJ().LJFF(this.j);
                C1664600tJH c1664600tJHLJIIZILJ = LJIIZILJ();
                int i2 = !this.c.isStoppedByDrag() ? 1 : 0;
                C1664620tJJ c1664620tJJLJ = c1664600tJHLJIIZILJ.LJ(i);
                c1664620tJJLJ.LIZ = System.currentTimeMillis();
                c1664620tJJLJ.LJFF = i;
                c1664620tJJLJ.LJII = i2;
                LJJIJIIJIL(i);
            } else if (this.y) {
                LJJIJIIJIL(i);
            }
            this.y = false;
        }
        this.j = i;
    }

    @Override // X.InterfaceC1661570tEO
    public final void select(boolean z) {
        if (Intrinsics.areEqual(this.s, Boolean.valueOf(z))) {
            return;
        }
        this.s = Boolean.valueOf(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select(");
        sb.append(z);
        sb.append(')');
        LJIIL(StringBuilderCache.release(sb));
        if (!z) {
            LJIIJJI("select(false)", LJIJJ());
        } else {
            if (this.d != HorizonEnterFrom.FEED || !LJIJJ()) {
                return;
            }
            LJJIIZ("select", false);
        }
    }

    @Override // X.InterfaceC1661570tEO
    public final void LIZJ(int i, float f) {
        this.f7790t = f;
        if (this.c.getClipCount() != 1 && i == this.o && f == 100.0f) {
            LJIJJLI(true);
        }
    }

    private final void LJIIJJI(String str, boolean z) {
        Aweme aweme;
        C1664670tJO c1664670tJO;
        C1664690tJQ c1664690tJQLJIJI = LJIJI();
        LJJIJ(c1664690tJQLJIJI, str);
        LJJIIZI(c1664690tJQLJIJI, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelTimer: trigger=");
        sb.append(str);
        LJIIL(StringBuilderCache.release(sb));
        if (c1664690tJQLJIJI != null && (c1664670tJO = c1664690tJQLJIJI.LIZ) != null) {
            c1664670tJO.LJI(null, true);
            c1664670tJO.LIZ();
        }
        if (z && (aweme = this.n) != null) {
            aweme.removeOtherParam(this.k);
        }
    }

    private final void LJJIII(String str, boolean z) {
        if (!LJIILJJIL()) {
            return;
        }
        if (Intrinsics.areEqual(this.w, Boolean.FALSE)) {
            this.x = -1L;
            return;
        }
        if (!z && this.x > 0) {
            return;
        }
        this.x = SystemClock.elapsedRealtime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPicPlayStartTime: reset=");
        sb.append(z);
        sb.append(", trigger=");
        sb.append(str);
        LJIIL(StringBuilderCache.release(sb));
    }

    private final void LJJIIJ(String str, boolean z) {
        if (Intrinsics.areEqual(this.u, Boolean.FALSE)) {
            this.v = -1L;
            return;
        }
        if (!z && this.v > 0) {
            return;
        }
        this.v = SystemClock.elapsedRealtime();
        C1664600tJH c1664600tJHLJIIZILJ = LJIIZILJ();
        int currentPosition = this.c.getCurrentPosition();
        int i = !this.c.isStoppedByDrag() ? 1 : 0;
        C1664620tJJ c1664620tJJLJ = c1664600tJHLJIIZILJ.LJ(currentPosition);
        c1664620tJJLJ.LIZ = System.currentTimeMillis();
        c1664620tJJLJ.LJFF = currentPosition;
        c1664620tJJLJ.LJII = i;
        if (this.c.getCurrentStruct() != null) {
            LJJIJIIJIL(this.c.getCurrentPosition());
        } else {
            this.y = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayStartTime: reset=");
        sb.append(z);
        sb.append(", trigger=");
        sb.append(str);
        LJIIL(StringBuilderCache.release(sb));
    }

    private final void LJJIIZI(C1664690tJQ c1664690tJQ, String str) {
        if (!LJIILJJIL()) {
            return;
        }
        long j = this.x;
        if (j < 0) {
            return;
        }
        this.x = -1L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopCalPicPlayTime: trigger=");
        sb.append(str);
        LJIIL(StringBuilderCache.release(sb));
        if (c1664690tJQ == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        Aweme aweme = this.n;
        if (aweme != null && C21629519e6.LJJJIL(aweme) && jElapsedRealtime > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            LJIIJ(aweme, null, eventMapBuilderNewBuilder);
            eventMapBuilderNewBuilder.appendParam("read_cnt", c1664690tJQ.LIZ());
            eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
            eventMapBuilderNewBuilder.appendParam("is_note", AwemeUtilKt.isFromNotes(aweme) ? 1 : 0);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("graphic_playtime_feed", mapBuilder, "com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob", "com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob", "tryMobPicPlayTime", "(JLcom/bytedance/ies/ugc/aweme/bean/PlayData;)V", "0");
            LJIIL("mobPicPlayTime: " + mapBuilder);
        }
    }

    private final void LJJIJ(C1664690tJQ c1664690tJQ, String str) {
        int i;
        long j = this.v;
        if (j < 0) {
            return;
        }
        this.v = -1L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopCalPlayTime: trigger=");
        sb.append(str);
        LJIIL(StringBuilderCache.release(sb));
        if (c1664690tJQ == null) {
            return;
        }
        LJIIZILJ().LJFF(this.c.getCurrentPosition());
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        Aweme aweme = this.n;
        if (aweme != null && C21629519e6.LJJJIL(aweme)) {
            int i2 = C1660020tBt.LIZ[this.d.ordinal()];
            if (i2 != 6 && i2 != 7) {
                i = 0;
            } else {
                i = 100;
            }
            if (jElapsedRealtime > i) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                LJIIJ(aweme, "graphic_playtime", eventMapBuilderNewBuilder);
                eventMapBuilderNewBuilder.appendParam("read_cnt", c1664690tJQ.LIZ());
                eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
                eventMapBuilderNewBuilder.appendParam("is_note", AwemeUtilKt.isFromNotes(aweme) ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("is_slides", C1660490tCe.LJIIJJI(aweme) ? 1 : 0);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                TrackerAttributionWrapper.LJFF("graphic_playtime", mapBuilder, CollectionsKt__CollectionsJVMKt.listOf(new C03CW(aweme, this.b.getEventType())), "com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob", "com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob", "tryMobPlayTime", "(JLcom/bytedance/ies/ugc/aweme/bean/PlayData;)V");
                LJIIL("mobPlayTime: " + mapBuilder);
            }
        }
    }

    public final void LJJIIZ(String trigger, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        C1664690tJQ c1664690tJQLJIJI = LJIJI();
        if (c1664690tJQLJIJI == null) {
            c1664690tJQLJIJI = new C1664690tJQ(new C1664670tJO(((Number) SlidesPlayMobTimerDuration.LIZ.getValue()).longValue(), new C1663010tGi(this)));
            Aweme aweme = this.n;
            if (aweme != null) {
                aweme.putOtherParams(this.k, c1664690tJQLJIJI);
            }
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startTimer: trigger=");
            sb.append(trigger);
            LJIIL(StringBuilderCache.release(sb));
            int currentPosition = this.c.getCurrentPosition();
            c1664690tJQLJIJI.LIZIZ = false;
            c1664690tJQLJIJI.LIZJ = false;
            c1664690tJQLJIJI.LIZLLL.clear();
            c1664690tJQLJIJI.LIZLLL.add(Integer.valueOf(currentPosition));
            C1664670tJO c1664670tJO = c1664690tJQLJIJI.LIZ;
            c1664670tJO.LJI(new C1663010tGi(this), false);
            c1664670tJO.LJII();
        } else {
            c1664690tJQLJIJI.LIZLLL.add(Integer.valueOf(this.c.getCurrentPosition()));
            C1664670tJO c1664670tJO2 = c1664690tJQLJIJI.LIZ;
            synchronized (c1664670tJO2) {
                z2 = c1664670tJO2.h;
            }
            if (z2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("resumeTimer: trigger=");
                sb2.append(trigger);
                LJIIL(StringBuilderCache.release(sb2));
                C1664670tJO c1664670tJO3 = c1664690tJQLJIJI.LIZ;
                c1664670tJO3.LJI(new C1663010tGi(this), false);
                c1664670tJO3.LJFF();
            } else if (!c1664690tJQLJIJI.LIZ.LIZLLL() && !c1664690tJQLJIJI.LIZ.LIZIZ()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("startTimer: trigger=");
                sb3.append(trigger);
                LJIIL(StringBuilderCache.release(sb3));
                C1664670tJO c1664670tJO4 = c1664690tJQLJIJI.LIZ;
                c1664670tJO4.LJI(new C1663010tGi(this), false);
                c1664670tJO4.LJII();
            }
        }
        LJJIIJ(trigger, z);
        LJJIII(trigger, z);
    }

    public final void LJJIJIIJI(C1664690tJQ playData, String trigger) {
        Intrinsics.checkNotNullParameter(playData, "playData");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Aweme aweme = this.n;
        if (aweme == null || playData.LIZJ) {
            return;
        }
        playData.LIZJ = true;
        if (!C21629519e6.LJJJIL(aweme)) {
            return;
        }
        if (((Boolean) PhotoPlayFinishMobOpt.LIZ.getValue()).booleanValue()) {
            HorizonEnterFrom horizonEnterFrom = this.d;
            if (horizonEnterFrom != HorizonEnterFrom.PIP && horizonEnterFrom != HorizonEnterFrom.FEED_PIP) {
                PhotosPlayMobAssistant photosPlayMobAssistant = (PhotosPlayMobAssistant) this.h.getValue();
                if (photosPlayMobAssistant != null) {
                    photosPlayMobAssistant.a.setValue(new C1300520jq3(aweme.getAid(), this.c.hashCode()));
                }
            } else {
                String eventType = this.b.getEventType();
                if (eventType == null) {
                    eventType = "";
                }
                EventBusWrapper.post(new C1965607gB(eventType, aweme, true));
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LJIIJ(aweme, "finish_tuji", eventMapBuilderNewBuilder);
        C1044620dBJ.LIZ("fast_type", C16EO.LJIILIIL(aweme), eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("log_pb", C14KB.LIZJ(aweme, this.f7789m.LJJJJJ));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("finish_tuji", mapBuilder, "com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob", "com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob", "tryMobFinish", "(Lcom/bytedance/ies/ugc/aweme/bean/PlayData;Ljava/lang/String;)V", "0");
        LJIIL("mobFinish: trigger=" + trigger + ", " + mapBuilder);
    }

    public final void LJIIJ(Aweme aweme, String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = this.z;
        if (interfaceC1067450dm8LIZIZ == null) {
            interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(LJIILIIL(), this.b.getEventType(), aweme.getAid());
        }
        C1068800doJ.LJFF(eventMapBuilder, interfaceC1067450dm8LIZIZ, CollectionsKt__CollectionsKt.emptyList());
        eventMapBuilder.appendParam("enter_from", this.b.getEventType());
        eventMapBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilder.appendParam("is_note", AwemeUtilKt.LJFF(aweme));
        eventMapBuilder.appendParam(FamiliarFeedService.INSTANCE.getFamiliarFeedStaticsService().LJFF(aweme));
        eventMapBuilder.appendParam("pic_cnt", this.c.getClipCount());
        if (this.d == HorizonEnterFrom.DETAIL) {
            eventMapBuilder.appendParam("from_page", "graphic_detail");
        }
        if ((Intrinsics.areEqual(this.b.getEventType(), "general_search") || Intrinsics.areEqual(this.b.getEventType(), "search_middle_page")) && str != null) {
            C1028470clG.LIZ(eventMapBuilder, aweme, str, this.b.getEventType(), true);
        }
        C21588319Ty.LIZIZ.LJFF(aweme, this.a.getContext(), new HorizonSlidesAbsPlayMob$appendCommonParams$1$1(eventMapBuilder));
    }

    public HorizonSlidesAbsPlayMob(ViewGroup container, CommonHorizonParams params, ICommonHorizonView photosView, HorizonEnterFrom enterFrom) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(photosView, "photosView");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = container;
        this.b = params;
        this.c = photosView;
        this.d = enterFrom;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 71));
        this.f = params.getFragment();
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 29));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 30));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 104));
        String eventType = params.getEventType();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("slides_play_data_");
        sb.append(eventType);
        this.k = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("slides_refs_data_");
        sb2.append(params.getEventType());
        this.l = StringBuilderCache.release(sb2);
        this.f7789m = params.LIZIZ();
        this.v = -1L;
        this.x = -1L;
    }

    @Override // X.InterfaceC1661570tEO
    public final void LIZ(float f, boolean z, int i, boolean z2) {
        Integer numValueOf;
        boolean z3;
        ImageUrlStruct urlStruct;
        this.f7790t = f;
        if (LJIJJ() && this.c.getClipCount() != 1 && i == this.o) {
            CommonHorizonStruct currentStruct = this.c.getCurrentStruct();
            if (currentStruct != null && (urlStruct = currentStruct.getUrlStruct()) != null) {
                numValueOf = Integer.valueOf(urlStruct.clipType);
            } else {
                numValueOf = null;
            }
            if (numValueOf != null && numValueOf.intValue() != 0 && numValueOf.intValue() != 2) {
                if (f == 100.0f) {
                    LJIJJLI(false);
                    return;
                }
                return;
            }
            if (!z && !z2) {
                z3 = false;
            } else {
                z3 = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onProgressChanged: position=");
            sb.append(i);
            sb.append(", progress=");
            sb.append(f);
            sb.append(", stopByDrag=");
            sb.append(z);
            sb.append(", isDragging=");
            sb.append(z2);
            LJIIL(StringBuilderCache.release(sb));
            if (z3 || f == 100.0f) {
                LJIJJLI(z3);
            }
        }
    }
}

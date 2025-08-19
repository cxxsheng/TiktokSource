package com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter;

import X.AbstractC1661480tEF;
import X.AbstractC1661980tF3;
import X.AbstractC1662310tFa;
import X.C1079290e5E;
import X.C1657280t7T;
import X.C1661240tDr;
import X.C1661510tEI;
import X.C1661610tES;
import X.C1661630tEU;
import X.C21629519e6;
import X.C513760Jyd;
import X.InterfaceC1661570tEO;
import X.InterfaceC1661650tEW;
import X.InterfaceC1661710tEc;
import X.InterfaceC1661720tEd;
import X.InterfaceC1661750tEg;
import X.InterfaceC1661780tEj;
import X.InterfaceC1661830tEo;
import X.InterfaceC872530Y4q;
import X.RunnableC1661600tER;
import Y.AObjectS170S0100000_33;
import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter.PlayControlPresenter;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.StoryListProgressBar;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public final class PlayControlPresenter extends AbstractC1661480tEF implements InterfaceC872530Y4q, WeakHandler.IHandler {
    public final AObjectS170S0100000_33 A;
    public final AObjectS170S0100000_33 B;
    public final C1661610tES C;
    public final ISlidesPhotosView j;
    public final InterfaceC1661570tEO k;
    public final Context l;

    /* renamed from: m, reason: collision with root package name */
    public final View f9434m;
    public final StoryListProgressBar n;
    public float o;
    public final WeakHandler p;
    public final RunnableC1661600tER q;
    public String r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS170S0100000_33 f9435t;
    public final AObjectS170S0100000_33 u;
    public final AObjectS170S0100000_33 v;
    public final AObjectS170S0100000_33 w;
    public final AObjectS170S0100000_33 x;
    public final AObjectS170S0100000_33 y;
    public final AObjectS170S0100000_33 z;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    public final boolean LJIILIIL() {
        return this.f.al1();
    }

    public final InterfaceC1661650tEW LJFF() {
        Function0<? extends InterfaceC1661650tEW> function0 = this.f.f3588m;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    public final boolean LJIILJJIL() {
        InterfaceC1661720tEd interfaceC1661720tEd = this.f.c;
        if (interfaceC1661720tEd == null || !interfaceC1661720tEd.isPlaying()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1661480tEF
    public final void LIZJ() {
        this.k.unbind();
        this.f.j = false;
        C1661610tES c1661610tES = this.C;
        AbstractC1661980tF3 abstractC1661980tF3 = c1661610tES.LJ;
        if (abstractC1661980tF3 != null) {
            abstractC1661980tF3.unbind();
        }
        c1661610tES.LJIIJ.LJIIIIZZ(false);
    }

    public final boolean LJ() {
        if (LJIILJJIL() || !Intrinsics.areEqual(this.f.o.getValue(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    public final long LJI() {
        return (long) (this.a.LIZJ.getPhotoPlayDuration() / RangesKt___RangesKt.coerceAtLeast(this.o, 1.0f));
    }

    @Override // X.AbstractC1661480tEF, X.InterfaceC1661560tEN
    public final void onConfigChanged() {
        C1661610tES c1661610tES = this.C;
        long jLJI = LJI();
        C1661630tEU c1661630tEU = c1661610tES.LJIIJ;
        c1661630tEU.b = jLJI;
        c1661630tEU.d = (c1661630tEU.c / jLJI) * 100.0f;
        C1661610tES c1661610tES2 = this.C;
        long progressInterval = this.a.LIZJ.getProgressInterval();
        C1661630tEU c1661630tEU2 = c1661610tES2.LJIIJ;
        c1661630tEU2.c = progressInterval;
        c1661630tEU2.d = (progressInterval / c1661630tEU2.b) * 100.0f;
    }

    public final boolean LJIILL() {
        boolean z;
        boolean z2;
        boolean z3;
        if (!PhotosService.LIZIZ.LIZ() && C21629519e6.LJJLI(this.h)) {
            z = false;
        } else {
            z = true;
        }
        boolean zLJJLI = C1079290e5E.LIZIZ.LIZJ().LJJLI();
        if (LJIILIIL() && this.f.dl1()) {
            z2 = true;
        } else {
            z2 = false;
        }
        CommentService.LIZ.getClass();
        boolean zLLJZ = CommentServiceImpl.LLLL().LLJZ(this.l);
        if (!IPadCommonServiceDelegate.INSTANCE.LJII() && zLLJZ && !PhotosScaleService.INSTANCE.LJIIJ(PhotoScaleScene.COMMENT)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((z && (zLJJLI || z2)) || z3) {
            return true;
        }
        return false;
    }

    public final void pauseLoop() {
        String aid;
        InterfaceC1661710tEc slidesPlayer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SCP-");
        sb.append(hashCode());
        sb.append(" enterFrom:");
        sb.append(this.a.LIZJ.getEnterFrom());
        sb.append(" pauseLoop task pause ");
        Aweme aweme = this.h;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        this.k.pause();
        if (LJIILIIL()) {
            InterfaceC1661650tEW interfaceC1661650tEWLJFF = LJFF();
            if (interfaceC1661650tEWLJFF != null && (slidesPlayer = interfaceC1661650tEWLJFF.getSlidesPlayer()) != null) {
                slidesPlayer.LJII();
                return;
            }
            return;
        }
        this.C.LJIIJ.LIZ();
    }

    public final void stopLoop() {
        String aid;
        InterfaceC1661710tEc slidesPlayer;
        this.k.pause();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SCP-");
        sb.append(hashCode());
        sb.append(" enterFrom:");
        sb.append(this.a.LIZJ.getEnterFrom());
        sb.append(" stopLoop ");
        Aweme aweme = this.h;
        AbstractC1662310tFa abstractC1662310tFa = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        if (LJIILIIL()) {
            InterfaceC1661650tEW interfaceC1661650tEWLJFF = LJFF();
            if (interfaceC1661650tEWLJFF != null && (slidesPlayer = interfaceC1661650tEWLJFF.getSlidesPlayer()) != null) {
                InterfaceC1661750tEg currentViewHolder = this.j.getCurrentViewHolder();
                if (currentViewHolder instanceof AbstractC1662310tFa) {
                    abstractC1662310tFa = (AbstractC1662310tFa) currentViewHolder;
                }
                slidesPlayer.LJIIIIZZ(abstractC1662310tFa);
                return;
            }
            return;
        }
        this.C.LJFF(false);
    }

    @Override // X.AbstractC1661480tEF, X.InterfaceC1661560tEN
    public final void onSelected(boolean z) {
        this.k.select(z);
    }

    @Override // X.AbstractC1661480tEF
    public final void LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Fragment fragment2 = this.a.LIZIZ;
        if (fragment2 != null) {
            this.f.L.observe(fragment2, new C513760Jyd(new ALambdaS917S0100000_33(this, 202)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012a  */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0tEY] */
    @Override // X.AbstractC1661480tEF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosModel r9) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter.PlayControlPresenter.LIZIZ(com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosModel):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e5  */
    @Override // X.InterfaceC1661560tEN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r15) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter.PlayControlPresenter.onPageSelected(int):void");
    }

    @Override // X.InterfaceC872530Y4q
    public final void reset(int i, long j) {
        stopLoop();
        if (this.f.d != i) {
            if (this.a.LIZJ.getEnableLoopPlay()) {
                C1661510tEI c1661510tEI = this.f;
                this.j.setCurrentPosition((c1661510tEI.e - c1661510tEI.d) + i, false, j, false);
            } else {
                this.j.setCurrentPosition(i, false, j, false);
            }
        }
        this.f.j = false;
        this.n.h0(i);
    }

    @Override // X.InterfaceC872530Y4q
    public final void startLoop(boolean z, boolean z2) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SCP-");
        sb.append(hashCode());
        sb.append(" enterFrom:");
        sb.append(this.a.LIZJ.getEnterFrom());
        sb.append(" startLoop() ");
        Aweme aweme = this.a.LIZLLL;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", context: ");
        sb.append(this.l);
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        if (z) {
            reset(0, 0L);
        }
        this.k.start(z);
        if (LJIILIIL()) {
            this.f.fl1(false);
            LJIILLIIL(LJI(), true, z2, false);
            return;
        }
        C1661510tEI c1661510tEI = this.f;
        if (c1661510tEI.h) {
            c1661510tEI.fl1(false);
            LJIILLIIL(LJI(), true, z2, false);
        } else {
            LJIIJJI(100.0f, 100.0f, false, 300L, c1661510tEI.d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0tER] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0tET] */
    public PlayControlPresenter(ViewGroup rootView, final C1661240tDr params, ISlidesPhotosView slidesPhotosView, InterfaceC1661570tEO playMob) {
        super(params, slidesPhotosView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(slidesPhotosView, "slidesPhotosView");
        Intrinsics.checkNotNullParameter(playMob, "playMob");
        this.j = slidesPhotosView;
        this.k = playMob;
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.l = context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u2l);
        this.f9434m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.progress_bar);
        StoryListProgressBar storyListProgressBar = (StoryListProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        storyListProgressBar.setMaskView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
        this.n = storyListProgressBar;
        this.o = 1.0f;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "PlayControlPresenter_<init>_mHandler");
        this.p = weakHandler;
        this.q = new Runnable() { // from class: X.0tER
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String aid;
                Aweme aweme;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SPV enterFrom:");
                sb.append(this.a.a.LIZJ.getEnterFrom());
                sb.append(" videoClipPlayRunnable  isInDynamicClip():");
                sb.append(this.a.LJIILIIL());
                sb.append(" isMusicPlaying():");
                sb.append(this.a.LJIILJJIL());
                sb.append(' ');
                Aweme aweme2 = this.a.h;
                String aid2 = null;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                ALog.i("slides_clip", StringBuilderCache.release(sb));
                if (!this.a.LJIILIIL()) {
                    return;
                }
                if (this.a.LJIILJJIL() || ((aweme = this.a.f.l) != null && aweme.isStory())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SPV enterFrom:");
                    sb2.append(this.a.a.LIZJ.getEnterFrom());
                    sb2.append(" videoClipPlayRunnable startProgressTask ");
                    Aweme aweme3 = this.a.h;
                    if (aweme3 != null) {
                        aid2 = aweme3.getAid();
                    }
                    sb2.append(aid2);
                    ALog.i("slides_clip", StringBuilderCache.release(sb2));
                    this.a.LJIILLIIL(0L, true, true, false);
                }
            }
        };
        ?? r2 = new InterfaceC1661780tEj() { // from class: X.0tET
            @Override // X.InterfaceC1661780tEj
            public final boolean checkTaskEnable() {
                InterfaceC1661730tEe slidesProgressCallback;
                PlayControlPresenter playControlPresenter = this.LIZ;
                boolean z = false;
                if (!playControlPresenter.f.h) {
                    return false;
                }
                InterfaceC1661650tEW interfaceC1661650tEWLJFF = playControlPresenter.LJFF();
                if (interfaceC1661650tEWLJFF != null && (slidesProgressCallback = interfaceC1661650tEWLJFF.getSlidesProgressCallback()) != null && !slidesProgressCallback.checkTaskEnable()) {
                    z = true;
                }
                return !z;
            }

            @Override // X.InterfaceC1661780tEj
            public final void LIZ(float f, long j, float f2) {
                boolean z;
                InterfaceC1661730tEe slidesProgressCallback;
                InterfaceC1661560tEN iSlidesPhotosViewPresenter;
                String aid;
                InterfaceC1661710tEc slidesPlayer;
                InterfaceC1661560tEN iSlidesPhotosViewPresenter2;
                long jUptimeMillis = SystemClock.uptimeMillis();
                PlayControlPresenter playControlPresenter = this.LIZ;
                playControlPresenter.LJIIJJI(f, f2, false, j, playControlPresenter.f.d);
                if (f == 100.0f) {
                    z = true;
                } else {
                    z = false;
                }
                String aid2 = null;
                if (z && !this.LIZ.LJIILL()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PCP enterFrom:");
                    sb.append(this.LIZ.a.LIZJ.getEnterFrom());
                    sb.append(" onProgressChanged gotoNextProgress() stopByDrag:");
                    sb.append(this.LIZ.f.dl1());
                    sb.append(' ');
                    Aweme aweme = this.LIZ.h;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    ALog.i("slides_clip", StringBuilderCache.release(sb));
                    InterfaceC1661650tEW interfaceC1661650tEWLJFF = this.LIZ.LJFF();
                    if (interfaceC1661650tEWLJFF != null && (iSlidesPhotosViewPresenter2 = interfaceC1661650tEWLJFF.getISlidesPhotosViewPresenter()) != null) {
                        iSlidesPhotosViewPresenter2.onClipProgressFull(this.LIZ.f.d);
                    }
                    if (checkTaskEnable()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("PCP enterFrom:");
                        sb2.append(this.LIZ.a.LIZJ.getEnterFrom());
                        sb2.append(" onProgressChanged gotoNextProgress() stopByDrag:");
                        sb2.append(this.LIZ.f.dl1());
                        sb2.append(' ');
                        Aweme aweme2 = this.LIZ.h;
                        if (aweme2 != null) {
                            aid2 = aweme2.getAid();
                        }
                        sb2.append(aid2);
                        ALog.i("slides_clip", StringBuilderCache.release(sb2));
                        InterfaceC1661650tEW interfaceC1661650tEWLJFF2 = this.LIZ.LJFF();
                        if (interfaceC1661650tEWLJFF2 != null && (slidesPlayer = interfaceC1661650tEWLJFF2.getSlidesPlayer()) != null) {
                            slidesPlayer.LIZLLL();
                        }
                        this.LIZ.C.LIZJ();
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("PCP enterFrom:");
                        sb3.append(this.LIZ.a.LIZJ.getEnterFrom());
                        sb3.append(" onProgressChanged gotoNextProgress failed for checkTaskEnable():false ");
                        ALog.i("slides_clip", StringBuilderCache.release(sb3));
                    }
                } else if (f == 100.0f && this.LIZ.LJIILL()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("PCP enterFrom:");
                    sb4.append(this.LIZ.a.LIZJ.getEnterFrom());
                    sb4.append(" loopSingleProgress() stopByDrag:");
                    sb4.append(this.LIZ.f.dl1());
                    sb4.append(' ');
                    Aweme aweme3 = this.LIZ.h;
                    if (aweme3 != null) {
                        aid2 = aweme3.getAid();
                    }
                    sb4.append(aid2);
                    ALog.i("slides_clip", StringBuilderCache.release(sb4));
                    InterfaceC1661650tEW interfaceC1661650tEWLJFF3 = this.LIZ.LJFF();
                    if (interfaceC1661650tEWLJFF3 != null && (iSlidesPhotosViewPresenter = interfaceC1661650tEWLJFF3.getISlidesPhotosViewPresenter()) != null) {
                        iSlidesPhotosViewPresenter.onClipProgressFull(this.LIZ.f.d);
                    }
                    C1661610tES c1661610tES = this.LIZ.C;
                    InterfaceC1661650tEW interfaceC1661650tEWLIZIZ = c1661610tES.LIZIZ();
                    if (interfaceC1661650tEWLIZIZ != null && (slidesProgressCallback = interfaceC1661650tEWLIZIZ.getSlidesProgressCallback()) != null) {
                        slidesProgressCallback.onPlayCompleted(c1661610tES.LIZJ.d);
                    }
                    c1661610tES.LIZIZ.setCurrentPosition(c1661610tES.LIZJ.e, true, 0L, false);
                    this.LIZ.f.el1(true);
                }
                C1IUN.LIZJ.LLLIL(params.LIZIZ, SystemClock.uptimeMillis() - jUptimeMillis, jUptimeMillis);
            }
        };
        this.r = "";
        this.f9435t = new AObjectS170S0100000_33(this, 140);
        this.u = new AObjectS170S0100000_33(this, 137);
        this.v = new AObjectS170S0100000_33(this, 136);
        this.w = new AObjectS170S0100000_33(this, 139);
        this.x = new AObjectS170S0100000_33(this, 135);
        this.y = new AObjectS170S0100000_33(this, 141);
        this.z = new AObjectS170S0100000_33(this, 143);
        this.A = new AObjectS170S0100000_33(this, 138);
        this.B = new AObjectS170S0100000_33(this, 142);
        this.C = new C1661610tES(params, slidesPhotosView, this.f, r2);
    }

    public final void LJIILLIIL(long j, boolean z, boolean z2, boolean z3) {
        InterfaceC1661710tEc slidesPlayer;
        AbstractC1662310tFa abstractC1662310tFa;
        if (LJIILIIL()) {
            boolean z4 = true;
            if (!FamiliarFeedService.INSTANCE.isFeedShareCurrentUserNotOperator(this.a.LIZIZ)) {
                z4 = true ^ this.f.h;
            }
            this.s = z4;
            if (z4) {
                LJIIJJI(100.0f, 100.0f, false, 300L, this.f.d);
            }
            this.r = C1657280t7T.LIZ(this.f.Yk1());
            if (this.a.LIZJ.getEnterFrom() == 4) {
                this.f.z.observeForever(this.f9435t, false);
                this.f.x.observeForever(this.A, false);
                this.f.E.observeForever(this.u, false);
                this.f.F.observeForever(this.v, false);
                this.f.y.observeForever(this.w, false);
                this.f.D.observeForever(this.x, false);
                this.f.A.observeForever(this.y, false);
                this.f.C.observeForever(this.z, false);
            } else {
                Fragment fragment = this.a.LIZIZ;
                if (fragment != null) {
                    this.f.z.observe(fragment, this.f9435t, false);
                    this.f.x.observe(fragment, this.A, false);
                    this.f.E.observe(fragment, this.u, false);
                    this.f.F.observe(fragment, this.v, false);
                    this.f.y.observe(fragment, this.w, false);
                    this.f.D.observe(fragment, this.x, false);
                    this.f.A.observe(fragment, this.y, false);
                    this.f.C.observe(fragment, this.z, false);
                    this.f.M.observe(fragment, this.B, false);
                }
            }
            ALog.i("slides_clip", "startPlay() call");
            InterfaceC1661650tEW interfaceC1661650tEWLJFF = LJFF();
            if (interfaceC1661650tEWLJFF != null && (slidesPlayer = interfaceC1661650tEWLJFF.getSlidesPlayer()) != null) {
                InterfaceC1661750tEg currentViewHolder = this.j.getCurrentViewHolder();
                if (currentViewHolder instanceof AbstractC1662310tFa) {
                    abstractC1662310tFa = (AbstractC1662310tFa) currentViewHolder;
                } else {
                    abstractC1662310tFa = null;
                }
                slidesPlayer.LJIIJ(abstractC1662310tFa, z2);
                return;
            }
            return;
        }
        this.C.LJ(j, true, z, z2, z3);
    }

    public final void LJIIJJI(float f, float f2, boolean z, long j, int i) {
        InterfaceC1661830tEo progressCallback;
        float f3;
        float f4 = f2;
        this.k.LIZ(f, z, i, this.f.f);
        if (this.a.LIZJ.getShowProgressBar()) {
            if ((FamiliarFeedService.INSTANCE.isFeedShareCurrentUserNotOperator(this.a.LIZIZ) || this.f.dl1() || !this.f.h) && !LJ()) {
                this.n.LJI(f4 / 100.0f, i);
            } else {
                StoryListProgressBar storyListProgressBar = this.n;
                if (PhotosService.LIZIZ.needFillProgressBarDirectly(this.h)) {
                    f3 = 100.0f;
                } else {
                    f3 = f4;
                }
                storyListProgressBar.LJ(i, f3 / 100, j, true);
            }
        }
        long j2 = this.C.LJIIJ.b;
        InterfaceC1661650tEW interfaceC1661650tEWLJFF = LJFF();
        if (interfaceC1661650tEWLJFF != null && (progressCallback = interfaceC1661650tEWLJFF.getProgressCallback()) != null) {
            if (PhotosService.LIZIZ.needFillProgressBarDirectly(this.h)) {
                f4 = 100.0f;
            }
            progressCallback.onProgressChanged(i, f, f4, j, z, j2);
        }
    }
}

package com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter;

import X.AbstractC1661480tEF;
import X.AbstractC1662310tFa;
import X.C1657280t7T;
import X.C1660370tCS;
import X.C1660490tCe;
import X.C1661240tDr;
import X.C1661660tEX;
import X.C1661680tEZ;
import X.C1661890tEu;
import X.InterfaceC1343810kxs;
import X.InterfaceC1660390tCU;
import X.InterfaceC1660450tCa;
import X.InterfaceC1661650tEW;
import X.InterfaceC1661710tEc;
import X.InterfaceC1661720tEd;
import X.InterfaceC1661730tEe;
import X.InterfaceC1662260tFV;
import X.InterfaceC20076613aD;
import X.InterfaceC20181113r4;
import Y.AObjectS170S0100000_33;
import Y.AObjectS87S0200000_33;
import android.view.View;
import com.bytedance.ies.ugc.aweme.photos.service.ISlidesService;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.slides.experiment.SlidesClipLoadMoreThresholdSettings;
import com.bytedance.ies.ugc.aweme.slides.model.SlidesClipsType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter.SlidesVideoPlayerPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosModel;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.ClipPagingStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SlidesVideoPlayerPresenter extends AbstractC1661480tEF implements InterfaceC1660450tCa, InterfaceC1661710tEc {
    public final View j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1660390tCU f9438m;
    public String n;
    public int o;
    public boolean p;
    public int q;
    public final AObjectS170S0100000_33 r;
    public final AObjectS170S0100000_33 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS170S0100000_33 f9439t;
    public final AObjectS170S0100000_33 u;
    public final AObjectS87S0200000_33 v;
    public final C1661660tEX w;

    @Override // X.InterfaceC1660450tCa
    public final void onFailed() {
    }

    @Override // X.InterfaceC1660450tCa
    public final void onSucceed() {
    }

    public final C1661680tEZ LJFF() {
        return (C1661680tEZ) this.k.getValue();
    }

    @Override // X.AbstractC1661480tEF
    public final void LIZJ() {
        this.f9438m.onClear();
        C1661680tEZ c1661680tEZLJFF = LJFF();
        if (c1661680tEZLJFF != null) {
            c1661680tEZLJFF.LJI.clear();
        }
    }

    public final String LJ() {
        if (!this.f.al1()) {
            return null;
        }
        return C1657280t7T.LIZ(this.f.Yk1());
    }

    @Override // X.InterfaceC1661710tEc
    public final void LIZLLL() {
        String str;
        Integer numValueOf;
        C1661680tEZ c1661680tEZLJFF = LJFF();
        if (c1661680tEZLJFF != null && (str = c1661680tEZLJFF.LIZJ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("player@");
            InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZLJFF.LIZ;
            if (interfaceC1662260tFV != null) {
                numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" onGotoNextProgress-onPlayCompleted sourceId:");
            sb.append(str);
            ALog.i("slides_clip", StringBuilderCache.release(sb));
            Iterator<InterfaceC20181113r4> it = c1661680tEZLJFF.LJI.iterator();
            while (it.hasNext()) {
                it.next().onPlayCompleted();
            }
        }
    }

    @Override // X.AbstractC1661480tEF, X.InterfaceC1661560tEN
    public final void onDestroy() {
        LJI("onDestroy()");
        if (this.a.LIZJ.getEnterFrom() == 4) {
            C1661680tEZ c1661680tEZLJFF = LJFF();
            if (c1661680tEZLJFF != null) {
                String str = this.n;
                AObjectS170S0100000_33 observer = this.r;
                Intrinsics.checkNotNullParameter(observer, "observer");
                C1661890tEu c1661890tEu = c1661680tEZLJFF.LIZLLL;
                c1661890tEu.getClass();
                QArchLiveData<Integer> qArchLiveDataLIZJ = c1661890tEu.LIZLLL.LIZJ(str);
                if (qArchLiveDataLIZJ != null) {
                    qArchLiveDataLIZJ.removeObserver(observer);
                }
            }
            C1661680tEZ c1661680tEZLJFF2 = LJFF();
            if (c1661680tEZLJFF2 != null) {
                String str2 = this.n;
                AObjectS170S0100000_33 observer2 = this.s;
                Intrinsics.checkNotNullParameter(observer2, "observer");
                C1661890tEu c1661890tEu2 = c1661680tEZLJFF2.LIZLLL;
                c1661890tEu2.getClass();
                QArchLiveData<Boolean> qArchLiveDataLIZJ2 = c1661890tEu2.LIZ.LIZJ(str2);
                if (qArchLiveDataLIZJ2 != null) {
                    qArchLiveDataLIZJ2.removeObserver(observer2);
                }
            }
            C1661680tEZ c1661680tEZLJFF3 = LJFF();
            if (c1661680tEZLJFF3 != null) {
                String str3 = this.n;
                AObjectS170S0100000_33 observer3 = this.f9439t;
                Intrinsics.checkNotNullParameter(observer3, "observer");
                C1661890tEu c1661890tEu3 = c1661680tEZLJFF3.LIZLLL;
                c1661890tEu3.getClass();
                QArchLiveData<Boolean> qArchLiveDataLIZJ3 = c1661890tEu3.LIZJ.LIZJ(str3);
                if (qArchLiveDataLIZJ3 != null) {
                    qArchLiveDataLIZJ3.removeObserver(observer3);
                }
            }
            C1661680tEZ c1661680tEZLJFF4 = LJFF();
            if (c1661680tEZLJFF4 != null) {
                String str4 = this.n;
                AObjectS170S0100000_33 observer4 = this.f9439t;
                Intrinsics.checkNotNullParameter(observer4, "observer");
                C1661890tEu c1661890tEu4 = c1661680tEZLJFF4.LIZLLL;
                c1661890tEu4.getClass();
                QArchLiveData<Boolean> qArchLiveDataLIZJ4 = c1661890tEu4.LIZIZ.LIZJ(str4);
                if (qArchLiveDataLIZJ4 != null) {
                    qArchLiveDataLIZJ4.removeObserver(observer4);
                }
            }
        }
    }

    @Override // X.InterfaceC1661710tEc
    public final void LJII() {
        String str;
        Integer numValueOf;
        Boolean boolValueOf;
        InterfaceC1662260tFV interfaceC1662260tFV;
        InterfaceC1343810kxs playState;
        InterfaceC1343810kxs playState2;
        InterfaceC1343810kxs playState3;
        InterfaceC1343810kxs playState4;
        InterfaceC1343810kxs playState5;
        String str2 = null;
        boolValueOf = null;
        Boolean boolValueOf2 = null;
        if (this.f.al1()) {
            C1661680tEZ c1661680tEZLJFF = LJFF();
            if (c1661680tEZLJFF != null) {
                str = c1661680tEZLJFF.LIZJ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, LJ())) {
                LJI("pausePlayVideoClip");
                C1661680tEZ c1661680tEZLJFF2 = LJFF();
                if (c1661680tEZLJFF2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("player@");
                    InterfaceC1662260tFV interfaceC1662260tFV2 = c1661680tEZLJFF2.LIZ;
                    if (interfaceC1662260tFV2 != null) {
                        numValueOf = Integer.valueOf(interfaceC1662260tFV2.hashCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(" pause: isPlaying:");
                    InterfaceC1662260tFV interfaceC1662260tFV3 = c1661680tEZLJFF2.LIZ;
                    if (interfaceC1662260tFV3 != null && (playState5 = interfaceC1662260tFV3.getPlayState()) != null) {
                        boolValueOf = Boolean.valueOf(playState5.isPlaying());
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    sb.append(" or isLoading:");
                    InterfaceC1662260tFV interfaceC1662260tFV4 = c1661680tEZLJFF2.LIZ;
                    if (interfaceC1662260tFV4 != null && (playState4 = interfaceC1662260tFV4.getPlayState()) != null) {
                        boolValueOf2 = Boolean.valueOf(playState4.isLoading());
                    }
                    sb.append(boolValueOf2);
                    ALog.i("slides_clip", StringBuilderCache.release(sb));
                    InterfaceC1662260tFV interfaceC1662260tFV5 = c1661680tEZLJFF2.LIZ;
                    boolean z = false;
                    if ((interfaceC1662260tFV5 != null && (playState3 = interfaceC1662260tFV5.getPlayState()) != null && playState3.isPlaying()) || ((interfaceC1662260tFV = c1661680tEZLJFF2.LIZ) != null && (playState = interfaceC1662260tFV.getPlayState()) != null && playState.isLoading())) {
                        InterfaceC1662260tFV interfaceC1662260tFV6 = c1661680tEZLJFF2.LIZ;
                        if (interfaceC1662260tFV6 != null && (playState2 = interfaceC1662260tFV6.getPlayState()) != null && playState2.isPlaying()) {
                            z = true;
                        }
                        c1661680tEZLJFF2.LJFF = !z;
                        InterfaceC1662260tFV interfaceC1662260tFV7 = c1661680tEZLJFF2.LIZ;
                        if (interfaceC1662260tFV7 != null) {
                            interfaceC1662260tFV7.pause();
                            return;
                        }
                        return;
                    }
                    c1661680tEZLJFF2.LJFF = true;
                    return;
                }
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("pausePlayVideoClip return | isInDynamicClip: ");
        sb2.append(this.f.al1());
        sb2.append(" playingVideoId:");
        C1661680tEZ c1661680tEZLJFF3 = LJFF();
        if (c1661680tEZLJFF3 != null) {
            str2 = c1661680tEZLJFF3.LIZJ;
        }
        sb2.append(str2);
        sb2.append(" currentVideoId:");
        sb2.append(LJ());
        sb2.append(' ');
        LJI(StringBuilderCache.release(sb2));
    }

    @Override // X.AbstractC1661480tEF, X.InterfaceC1661560tEN
    public final void onSelected(boolean z) {
        this.l = z;
    }

    @Override // X.InterfaceC1661710tEc
    public final void addIPlayListener(InterfaceC20181113r4 interfaceC20181113r4) {
        C1661680tEZ c1661680tEZLJFF = LJFF();
        if (c1661680tEZLJFF != null && interfaceC20181113r4 != null && !c1661680tEZLJFF.LJI.contains(interfaceC20181113r4)) {
            c1661680tEZLJFF.LJI.add(interfaceC20181113r4);
        }
    }

    public final void LJI(String str) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerPresenter | ");
        sb.append(str);
        sb.append(" | aid:");
        Aweme aweme = this.h;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.i("slides_clip", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1661480tEF, X.InterfaceC1661560tEN
    public final void onPageScrollStateChanged(int i) {
        if (!C1660490tCe.LJII(this.h)) {
            LJI("onPageSelected not contain video return");
            return;
        }
        if (i != 0) {
            if (i == 1) {
                LJII();
                this.p = true;
                return;
            }
            return;
        }
        if (!this.p) {
            return;
        }
        LJI("SCROLL_STATE_IDLE resumePlayVideoClip()");
        LJIIIZ(null, false);
        this.p = false;
    }

    @Override // X.InterfaceC1660450tCa
    public final void onResult(List<? extends InterfaceC20076613aD> playList) {
        InterfaceC1662260tFV interfaceC1662260tFV;
        Intrinsics.checkNotNullParameter(playList, "playList");
        C1661680tEZ c1661680tEZLJFF = LJFF();
        if (c1661680tEZLJFF != null && (interfaceC1662260tFV = c1661680tEZLJFF.LIZ) != null) {
            interfaceC1662260tFV.LJFF(playList);
        }
        QArchLiveData<Boolean> qArchLiveData = this.f.v;
        Boolean bool = Boolean.TRUE;
        qArchLiveData.setValue(bool);
        InterfaceC1661720tEd interfaceC1661720tEd = this.f.c;
        if (interfaceC1661720tEd != null && interfaceC1661720tEd.isPlaying()) {
            this.f.L.setValue(bool);
        }
    }

    @Override // X.AbstractC1661480tEF
    public final void LIZIZ(SlidesPhotosModel model) {
        List<InterfaceC20076613aD> listEmptyList;
        InterfaceC1662260tFV interfaceC1662260tFV;
        Aweme aweme;
        ClipPagingStruct clipPagingStruct;
        List<ImageUrlStruct> list;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C1660490tCe.LJII(this.h)) {
            LJI("onBind not Dynamic Photo return");
            return;
        }
        this.f9438m.bind(model.getAweme());
        Aweme aweme2 = model.getAweme();
        if (aweme2 != null && (list = aweme2.images) != null && !list.isEmpty()) {
            listEmptyList = C1660490tCe.LIZ(aweme2.images);
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty() && (aweme = this.h) != null && (clipPagingStruct = aweme.clipPaging) != null && clipPagingStruct.hasMore) {
            LJI("requestClips");
            this.f9438m.LIZ(this);
        } else {
            C1661680tEZ c1661680tEZLJFF = LJFF();
            if (c1661680tEZLJFF != null && (interfaceC1662260tFV = c1661680tEZLJFF.LIZ) != null) {
                interfaceC1662260tFV.LJI("SlidesPlayerManager", listEmptyList);
            }
        }
        this.f.K = new ALambdaS864S0100000_33(this, 256);
        this.f.s = new ALambdaS864S0100000_33(this, 257);
    }

    @Override // X.InterfaceC1661710tEc
    public final void LJIIIIZZ(AbstractC1662310tFa abstractC1662310tFa) {
        int iHashCode;
        Integer numValueOf;
        C1661680tEZ c1661680tEZLJFF = LJFF();
        if (c1661680tEZLJFF != null) {
            if (abstractC1662310tFa != null) {
                iHashCode = abstractC1662310tFa.hashCode();
            } else {
                iHashCode = 0;
            }
            if (iHashCode == c1661680tEZLJFF.LJ) {
                LJI("stopPlayVideoClip");
                C1661680tEZ c1661680tEZLJFF2 = LJFF();
                if (c1661680tEZLJFF2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("player");
                    InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZLJFF2.LIZ;
                    if (interfaceC1662260tFV != null) {
                        numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(" stop");
                    ALog.i("slides_clip", StringBuilderCache.release(sb));
                    c1661680tEZLJFF2.LJFF = false;
                    c1661680tEZLJFF2.LIZJ = null;
                    InterfaceC1662260tFV interfaceC1662260tFV2 = c1661680tEZLJFF2.LIZ;
                    if (interfaceC1662260tFV2 != null) {
                        interfaceC1662260tFV2.stop();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        LJI("stopPlayVideoClip return");
    }

    @Override // X.InterfaceC1661560tEN
    public final void onPageSelected(int i) {
        int size;
        List<ImageUrlStruct> list;
        ClipPagingStruct clipPagingStruct;
        Aweme aweme;
        List<ImageUrlStruct> list2;
        ImageUrlStruct imageUrlStruct;
        if (!C1660490tCe.LJII(this.h)) {
            LJI("onPageSelected not Dynamic Photo return");
            return;
        }
        if (C1660490tCe.LJFF(this.h, i) && ((aweme = this.h) == null || (list2 = aweme.images) == null || (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list2, i)) == null || imageUrlStruct.video == null)) {
            this.f9438m.LIZ(this);
        }
        Aweme aweme2 = this.a.LIZLLL;
        if (aweme2 != null && (clipPagingStruct = aweme2.clipPaging) != null && clipPagingStruct.direct == 0) {
            if (this.f.d < 15 - SlidesClipLoadMoreThresholdSettings.LIZ()) {
                return;
            }
        } else {
            int i2 = this.f.d;
            if (aweme2 != null && (list = aweme2.images) != null) {
                size = list.size();
            } else {
                size = 0;
            }
            if (i2 > (size - 15) + SlidesClipLoadMoreThresholdSettings.LIZ()) {
                return;
            }
        }
        LJI("onPageSelected shouldLoadMore() return true");
        this.f9438m.LIZ(this);
    }

    @Override // X.InterfaceC1661710tEc
    public final void LJIIJ(AbstractC1662310tFa abstractC1662310tFa, boolean z) {
        InterfaceC1661650tEW interfaceC1661650tEWInvoke;
        InterfaceC1661730tEe slidesProgressCallback;
        if (this.f.al1()) {
            Function0<? extends InterfaceC1661650tEW> function0 = this.f.f3588m;
            if (function0 != null && (interfaceC1661650tEWInvoke = function0.invoke()) != null && (slidesProgressCallback = interfaceC1661650tEWInvoke.getSlidesProgressCallback()) != null && !slidesProgressCallback.checkTaskEnable()) {
                return;
            }
            LJIIJJI(abstractC1662310tFa, z);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, LJ()) == false) goto L11;
     */
    @Override // X.InterfaceC1661710tEc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(X.AbstractC1662310tFa r7, boolean r8) {
        /*
            r6 = this;
            java.lang.String r0 = "resumePlayVideoClip()"
            r6.LJI(r0)
            X.0tEI r0 = r6.f
            boolean r0 = r0.al1()
            if (r0 == 0) goto L22
            r5 = 0
            if (r8 != 0) goto L2a
            X.0tEZ r0 = r6.LJFF()
            if (r0 == 0) goto L28
            java.lang.String r1 = r0.LIZJ
        L18:
            java.lang.String r0 = r6.LJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L2a
        L22:
            java.lang.String r0 = "resumePlayVideoClip return"
            r6.LJI(r0)
            return
        L28:
            r1 = r5
            goto L18
        L2a:
            r4 = 0
            r2 = 1
            if (r8 != 0) goto L3a
            X.0tEI r0 = r6.f
            X.0tEd r0 = r0.c
            if (r0 == 0) goto L9a
            boolean r0 = r0.isPlaying()
            if (r0 != r2) goto L9a
        L3a:
            X.0tEZ r0 = r6.LJFF()
            if (r0 == 0) goto L98
            java.lang.String r1 = r0.LIZJ
        L42:
            java.lang.String r0 = r6.LJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9a
            int r1 = r6.o
            r0 = 4
            if (r1 != r0) goto L9a
            X.0tEZ r3 = r6.LJFF()
            if (r3 == 0) goto L97
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "resume: "
            r1.append(r0)
            X.0tFV r0 = r3.LIZ
            if (r0 == 0) goto L72
            X.0kxs r0 = r0.getPlayState()
            if (r0 == 0) goto L72
            boolean r0 = r0.isPaused()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
        L72:
            r1.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "slides_clip"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            r3.LJFF = r4
            X.0tFV r0 = r3.LIZ
            if (r0 == 0) goto L97
            X.0kxs r0 = r0.getPlayState()
            if (r0 == 0) goto L97
            boolean r0 = r0.isPaused()
            if (r0 != r2) goto L97
            X.0tFV r0 = r3.LIZ
            if (r0 == 0) goto L97
            r0.resume()
        L97:
            return
        L98:
            r1 = r5
            goto L42
        L9a:
            X.0tDr r0 = r6.a
            com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosConfig r0 = r0.LIZJ
            int r0 = r0.getEnterFrom()
            if (r0 == r2) goto L97
            if (r8 != 0) goto Lb7
            X.0tEI r0 = r6.f
            X.0tEd r0 = r0.c
            if (r0 == 0) goto L97
            boolean r0 = r0.isPlaying()
            if (r0 != r2) goto L97
            int r1 = r6.o
            r0 = 5
            if (r1 != r0) goto L97
        Lb7:
            r6.LJIIJJI(r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter.SlidesVideoPlayerPresenter.LJIIIZ(X.0tFa, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:245:0x051e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(X.AbstractC1662310tFa r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 1322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter.SlidesVideoPlayerPresenter.LJIIJJI(X.0tFa, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0tEX] */
    public SlidesVideoPlayerPresenter(View rootView, C1661240tDr params, ISlidesContext slidesContext) {
        int i;
        ClipPagingStruct clipPagingStruct;
        ClipPagingStruct clipPagingStruct2;
        super(params, slidesContext);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(slidesContext, "slidesContext");
        this.j = rootView;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(params, 255));
        ISlidesService iSlidesServiceLJJJ = PhotosService.LIZIZ.LJJJ();
        C1660370tCS c1660370tCS = new C1660370tCS(SlidesClipsType.CLIPS_REPO);
        c1660370tCS.LIZIZ = params.LIZLLL;
        params.LIZJ.getPageType();
        Aweme aweme = params.LIZLLL;
        int i2 = 0;
        if (aweme != null && (clipPagingStruct2 = aweme.clipPaging) != null) {
            i = clipPagingStruct2.direct;
        } else {
            i = 0;
        }
        c1660370tCS.LIZLLL = i;
        if (aweme != null && (clipPagingStruct = aweme.clipPaging) != null) {
            i2 = clipPagingStruct.nextCursor;
        }
        c1660370tCS.LIZJ = i2;
        this.f9438m = iSlidesServiceLJJJ.createSlidesClipRepository(c1660370tCS);
        this.n = "";
        this.q = params.LIZJ.getVideoInitialStartTimeMs();
        this.r = new AObjectS170S0100000_33(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
        this.s = new AObjectS170S0100000_33(this, 148);
        this.f9439t = new AObjectS170S0100000_33(this, 146);
        this.u = new AObjectS170S0100000_33(this, 145);
        this.v = new AObjectS87S0200000_33(this, params, 16);
        this.w = new InterfaceC20181113r4() { // from class: X.0tEX
            @Override // X.InterfaceC20181113r4
            public final void LIZ() {
            }

            @Override // X.InterfaceC20181113r4
            public final void LIZJ() {
            }

            @Override // X.InterfaceC20181113r4
            public final void LJIILL() {
            }

            @Override // X.InterfaceC20181113r4
            public final void LJIJ() {
            }

            @Override // X.InterfaceC20181113r4
            public final void LJIJI() {
            }

            @Override // X.InterfaceC20181113r4
            public final void LJIJJ() {
            }

            @Override // X.InterfaceC20181113r4
            public final void LLILZIL() {
            }

            @Override // X.InterfaceC20181113r4
            public final void LLILZLL() {
            }

            @Override // X.InterfaceC20181113r4
            public final void LLIZ() {
            }

            @Override // X.InterfaceC20181113r4
            public final void LLIZLLLIL() {
            }

            @Override // X.InterfaceC20181113r4
            public final void LLJ() {
            }

            @Override // X.InterfaceC20181113r4
            public final void LLJI() {
            }

            @Override // X.InterfaceC20181113r4
            public final void onBuffering() {
            }

            @Override // X.InterfaceC20181113r4
            public final void onPlayCompleted() {
            }

            @Override // X.InterfaceC20181113r4
            public final void onPlayStop() {
            }

            @Override // X.InterfaceC20181113r4
            public final void onPlaying() {
            }

            @Override // X.InterfaceC20181113r4
            public final void onRenderFirstFrame() {
            }

            @Override // X.InterfaceC20181113r4
            public final void onSeekStart() {
            }

            @Override // X.InterfaceC20181113r4
            public final void LLILZ(long j, long j2) {
                SlidesVideoPlayerPresenter slidesVideoPlayerPresenter = this.LIZ;
                slidesVideoPlayerPresenter.f.M.postValue(new Pair<>(slidesVideoPlayerPresenter.n, Float.valueOf((j / j2) * 100)));
            }
        };
    }
}

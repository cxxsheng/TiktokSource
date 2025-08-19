package com.ss.android.ugc.aweme.feed.chapter;

import X.C032U;
import X.C1399070mP0;
import X.C1679780thl;
import X.C19UD;
import X.C19UQ;
import X.C19UR;
import X.C19UV;
import X.C19V1;
import X.C19V3;
import X.C21588019Tv;
import X.C21590619Uv;
import X.C2315408vV;
import X.C568660MBx;
import X.InterfaceC21589019Uf;
import X.InterfaceC21590319Us;
import Y.AConsumerS131S0100000_44;
import Y.ASListenerS3S0110000_44;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastLocation;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.experiment.ChapterListFilterExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.settings.FeedChapterDialogCoverDelaySettings;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ChapterPoint;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.internal.schedulers.SingleScheduler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class ChapterListFragment extends AmeBaseFragment implements InterfaceC21589019Uf {
    public static final /* synthetic */ int v = 0;
    public RecyclerView c;
    public Aweme f;
    public C21590619Uv g;
    public boolean h;
    public C19V1 k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9811m;
    public long n;
    public InterfaceC21590319Us o;
    public Function1<? super Integer, Boolean> p;
    public boolean r;
    public Function1<? super Integer, Unit> s;
    public List<C19UR> d = new ArrayList();
    public final CompositeDisposable e = new CompositeDisposable();
    public int j = -1;
    public int q = 1;

    /* renamed from: t, reason: collision with root package name */
    public int f9812t = -1;
    public final ASListenerS3S0110000_44 u = new ASListenerS3S0110000_44(this, 0);

    static {
        new C19V3();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/chapter/ChapterListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChapterListFragment";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.f9811m = true;
    }

    @Override // X.InterfaceC21589019Uf
    public final boolean hK() {
        return CollectionsKt___CollectionsKt.firstOrNull((List) this.d) instanceof C19UV;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.e.clear();
        EventBusWrapper.unregister(this);
    }

    public final void zV() {
        RecyclerView recyclerView;
        if (!this.h && (recyclerView = this.c) != null) {
            TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.19V7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.vV();
                }
            }, ((Number) FeedChapterDialogCoverDelaySettings.LIZ.getValue()).longValue());
        }
        this.h = true;
    }

    public final void AV() {
        C19UQ c19uq;
        String str;
        C21590619Uv c21590619Uv = this.g;
        if (c21590619Uv != null && c21590619Uv.LIZLLL) {
            return;
        }
        for (C19UR c19ur : this.d) {
            if ((c19ur instanceof C19UQ) && (c19uq = (C19UQ) c19ur) != null && ((str = c19uq.LJII) == null || str.length() == 0)) {
                InterfaceC21590319Us interfaceC21590319Us = this.o;
                if (interfaceC21590319Us != null) {
                    interfaceC21590319Us.LJIJJ();
                    return;
                }
                return;
            }
        }
    }

    @Override // X.InterfaceC21589019Uf
    public final boolean zH() {
        C19UQ c19uq;
        String str;
        C21590619Uv c21590619Uv = this.g;
        if (c21590619Uv != null && !c21590619Uv.LIZLLL) {
            return false;
        }
        for (C19UR c19ur : this.d) {
            if ((c19ur instanceof C19UQ) && (c19uq = (C19UQ) c19ur) != null && (str = c19uq.LJIIIIZZ) != null && str.length() != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004d A[PHI: r9
      0x004d: PHI (r9v3 java.lang.String) = (r9v0 java.lang.String), (r9v4 java.lang.String) binds: [B:20:0x004b, B:18:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0051 A[PHI: r9
      0x0051: PHI (r9v2 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:20:0x004b, B:22:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            r11 = this;
            super.onResume()
            int r3 = r11.f9812t
            r1 = -1
            r0 = 1
            r2 = 0
            if (r3 != r1) goto Ld
            BV(r11, r0)
        Ld:
            boolean r0 = r11.f9811m
            if (r0 == 0) goto L59
            r11.f9811m = r2
            X.19Tv r1 = X.C21588019Tv.LIZ
            X.19Uv r0 = r11.g
            if (r0 == 0) goto L5a
            java.lang.String r3 = r0.LIZIZ
        L1b:
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r11.f
            if (r4 == 0) goto L2f
            java.util.List r0 = r4.getMoreChapterList()
            if (r0 == 0) goto L2f
            java.util.List r0 = X.C400320Fg3.LIZ(r0)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r2 = r0.size()
        L2f:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            java.util.List<X.19UR> r0 = r11.d
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            boolean r6 = r0 instanceof X.C19UV
            boolean r7 = r11.zH()
            int r8 = r11.q
            X.19Uv r0 = r11.g
            if (r0 == 0) goto L49
            java.lang.String r9 = r0.LJ
            if (r9 != 0) goto L4d
        L49:
            java.lang.String r9 = "normal"
            if (r0 == 0) goto L51
        L4d:
            java.lang.String r10 = r0.LJI
            if (r10 != 0) goto L53
        L51:
            java.lang.String r10 = ""
        L53:
            r1.getClass()
            X.C21588019Tv.LIZLLL(r3, r4, r5, r6, r7, r8, r9, r10)
        L59:
            return
        L5a:
            r3 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.chapter.ChapterListFragment.onResume():void");
    }

    public final void vV() {
        Aweme aweme;
        Video video;
        int duration;
        C19UQ c19uq;
        String str;
        Callable<C1399070mP0> callableLJ;
        C21590619Uv c21590619Uv = this.g;
        if ((c21590619Uv != null && c21590619Uv.LIZLLL) || (aweme = this.f) == null || (video = aweme.getVideo()) == null || (duration = video.getDuration()) <= 0) {
            return;
        }
        SingleScheduler singleScheduler = new SingleScheduler();
        final int i = 0;
        for (Object obj : this.d) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C19UR c19ur = (C19UR) obj;
            if ((c19ur instanceof C19UQ) && ((str = (c19uq = (C19UQ) c19ur).LJII) == null || str.length() == 0)) {
                float f = (c19uq.LJFF / duration) * 100;
                InterfaceC21590319Us interfaceC21590319Us = this.o;
                if (interfaceC21590319Us != null && (callableLJ = interfaceC21590319Us.LJ(f)) != null) {
                    this.e.add(Observable.fromCallable(callableLJ).subscribeOn(singleScheduler).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new Function1<C1399070mP0, Unit>() { // from class: com.ss.android.ugc.aweme.feed.chapter.ChapterListFragment$initChapterCoverList$1$dispose$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(C1399070mP0 c1399070mP0) {
                            boolean z;
                            String str2;
                            C19UQ c19uq2;
                            Bitmap bitmap;
                            C1399070mP0 c1399070mP02 = c1399070mP0;
                            if (c1399070mP02 != null && (bitmap = c1399070mP02.LIZ) != null && !bitmap.isRecycled()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String aid = null;
                            Bitmap bitmap2 = null;
                            if (z) {
                                C19V1 c19v1 = this.this$0.k;
                                if (c19v1 != null) {
                                    if (c1399070mP02 != null) {
                                        bitmap2 = c1399070mP02.LIZ;
                                    }
                                    int i3 = i;
                                    if (i3 >= 0 && i3 < c19v1.b.size()) {
                                        C19UR c19ur2 = c19v1.b.get(i3);
                                        if ((c19ur2 instanceof C19UQ) && (c19uq2 = (C19UQ) c19ur2) != null) {
                                            c19uq2.LIZJ = bitmap2;
                                            c19v1.notifyItemChanged(i3);
                                        }
                                    }
                                }
                            } else {
                                this.this$0.zV();
                                if (!this.this$0.l && i == 0) {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    ChapterListFragment chapterListFragment = this.this$0;
                                    long j = jCurrentTimeMillis - chapterListFragment.n;
                                    C21588019Tv c21588019Tv = C21588019Tv.LIZ;
                                    C21590619Uv c21590619Uv2 = chapterListFragment.g;
                                    if (c21590619Uv2 != null) {
                                        str2 = c21590619Uv2.LIZIZ;
                                    } else {
                                        str2 = null;
                                    }
                                    Aweme aweme2 = chapterListFragment.f;
                                    if (aweme2 != null) {
                                        aid = aweme2.getAid();
                                    }
                                    c21588019Tv.getClass();
                                    C21588019Tv.LJI(j, str2, aid, "by_client", false);
                                    this.this$0.l = true;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }, 41), new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 103), 41)));
                } else {
                    return;
                }
            }
            i = i2;
        }
    }

    public final void wV() {
        int intExtra;
        long currentPosition;
        int i;
        Aweme aweme;
        Intent intent;
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null) {
            intExtra = intent.getIntExtra("chapter_share_index", -1);
        } else {
            intExtra = -1;
        }
        int i2 = 0;
        if (intExtra >= 0 && intExtra < this.d.size()) {
            boolean z = CollectionsKt___CollectionsKt.firstOrNull((List) this.d) instanceof C19UV;
            if (ChapterListFilterExperiment.LIZ() && (aweme = this.f) != null && aweme.removedIntroduction) {
                i = -1;
            } else {
                i = 0;
            }
            int i3 = intExtra + (z ? 1 : 0) + i;
            if (i3 >= 0 && i3 < this.d.size() && (this.d.get(i3) instanceof C19UQ)) {
                this.f9812t = i3;
                this.j = i3;
                C21590619Uv c21590619Uv = this.g;
                if (c21590619Uv != null) {
                    c21590619Uv.LJIIIIZZ = i3;
                    return;
                }
                return;
            }
        }
        this.f9812t = -1;
        this.j = -1;
        InterfaceC21590319Us interfaceC21590319Us = this.o;
        if (interfaceC21590319Us != null) {
            currentPosition = interfaceC21590319Us.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        Iterator it = CollectionsKt__ReversedViewsKt.asReversedMutable(this.d).iterator();
        while (it.hasNext()) {
            int i4 = i2 + 1;
            if ((((C19UR) it.next()) instanceof C19UQ) && ((C19UQ) r1).LJFF <= currentPosition) {
                this.j = (this.d.size() - 1) - i2;
                return;
            }
            i2 = i4;
        }
    }

    @Override // X.InterfaceC21589019Uf
    public final void OJ(String str) {
        C21590619Uv c21590619Uv = this.g;
        if (c21590619Uv != null) {
            c21590619Uv.LJII = str;
        }
    }

    @Override // X.InterfaceC21589019Uf
    public final void setNestedScrollingEnabled(boolean z) {
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AV();
        EventBusWrapper.register(this);
    }

    @Override // X.InterfaceC21589019Uf
    public final void hQ(List<C19UR> newChapterList) {
        Intrinsics.checkNotNullParameter(newChapterList, "newChapterList");
        this.d = newChapterList;
        C19V1 c19v1 = this.k;
        if (c19v1 != null) {
            c19v1.b = newChapterList;
            c19v1.notifyDataSetChanged();
        }
        xV(false);
        AV();
        vV();
    }

    @Subscribe
    public final void onLandscapeSwitch(C2315408vV event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ChapterService.Companion.get().LIZJ("other");
    }

    public final void xV(boolean z) {
        C19V1 c19v1;
        if (z) {
            C19UD c19ud = C19UD.LIZ;
            Aweme aweme = this.f;
            c19ud.getClass();
            if (C19UD.LJ(aweme) && (c19v1 = this.k) != null) {
                c19v1.notifyDataSetChanged();
            }
            C19V1 c19v12 = this.k;
            if (c19v12 != null) {
                c19v12.k = true;
            }
        }
        wV();
        BV(this, 2);
        C19V1 c19v13 = this.k;
        if (c19v13 != null) {
            c19v13.notifyItemChanged(this.j);
        }
    }

    public static void BV(ChapterListFragment chapterListFragment, int i) {
        boolean z;
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        C19UQ c19uq;
        String str;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        RecyclerView recyclerView = chapterListFragment.c;
        String str2 = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        int i2 = chapterListFragment.j;
        if (i2 >= 0) {
            C19V1 c19v1 = chapterListFragment.k;
            if (c19v1 != null && i2 < c19v1.b.size()) {
                C19UR c19ur = c19v1.b.get(i2);
                if ((c19ur instanceof C19UQ) && (c19uq = (C19UQ) c19ur) != null && !c19uq.LIZIZ(c19v1.hashCode())) {
                    c19v1.LLLLIL();
                    c19uq.LIZJ(c19v1.hashCode(), true);
                    c19v1.notifyItemChanged(i2, 0);
                    if (ABManager.getInstance().getIntValue(true, "chapter_video_ecom_words", 31744, 0) == 1) {
                        if (c19uq.LIZLLL == 1) {
                            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
                            String str3 = c19uq.LJ;
                            C21590619Uv c21590619Uv = c19v1.e;
                            if (c21590619Uv != null) {
                                str = c21590619Uv.LIZIZ;
                            } else {
                                str = null;
                            }
                            String str4 = c19v1.f;
                            c21588019Tv.getClass();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParamIfNotNull("words_source", "feed_chapter_video");
                            eventMapBuilderNewBuilder.appendParamIfNotNull("words_content", str3);
                            eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", str);
                            eventMapBuilderNewBuilder.appendParamIfNotNull("enter_group_id", str4);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_words_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobSearchChapterWordsShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                            String str5 = c19uq.LJ;
                            C21590619Uv c21590619Uv2 = c19v1.e;
                            if (c21590619Uv2 != null) {
                                str2 = c21590619Uv2.LIZIZ;
                            }
                            C21588019Tv.LJIJ(str5, str2, c19v1.f, "test_group_ecom_words");
                        }
                    } else if (c19uq.LIZLLL == 1) {
                        C21588019Tv c21588019Tv2 = C21588019Tv.LIZ;
                        String str6 = c19uq.LJ;
                        C21590619Uv c21590619Uv3 = c19v1.e;
                        if (c21590619Uv3 != null) {
                            str2 = c21590619Uv3.LIZIZ;
                        }
                        String str7 = c19v1.f;
                        c21588019Tv2.getClass();
                        C21588019Tv.LJIJ(str6, str2, str7, "control_group_ecom_words");
                    }
                }
            }
            if (z && linearLayoutManager != null) {
                linearLayoutManager.scrollToPositionWithOffset(chapterListFragment.j, 0);
                return;
            }
            return;
        }
        RecyclerView recyclerView2 = chapterListFragment.c;
        if (recyclerView2 == null || recyclerView2.getChildCount() <= 0 || linearLayoutManager == null) {
            return;
        }
        linearLayoutManager.scrollToPositionWithOffset(chapterListFragment.j, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0158 A[PHI: r10
      0x0158: PHI (r10v4 java.lang.String) = (r10v1 java.lang.String), (r10v5 java.lang.String) binds: [B:83:0x0156, B:81:0x0152] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015c A[PHI: r10
      0x015c: PHI (r10v3 java.lang.String) = (r10v1 java.lang.String), (r10v4 java.lang.String) binds: [B:83:0x0156, B:85:0x015a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r15, android.os.Bundle r16) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.chapter.ChapterListFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    public final void uV(int i, C19UQ c19uq) {
        long currentPosition;
        String str;
        String str2;
        boolean z;
        boolean zLIZ;
        String str3;
        String str4;
        C21590619Uv c21590619Uv;
        Integer num;
        DuxToastLocation duxToastTopLocation;
        Function1<? super Integer, Unit> function1;
        if (c19uq == null) {
            return;
        }
        int i2 = c19uq.LJFF;
        InterfaceC21590319Us interfaceC21590319Us = this.o;
        if (interfaceC21590319Us != null) {
            currentPosition = interfaceC21590319Us.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        if (i2 > currentPosition) {
            str = "forward";
        } else {
            str = "back";
        }
        Aweme aweme = this.f;
        boolean z2 = false;
        String str5 = null;
        if (aweme != null && (num = aweme.duration) != null) {
            int iIntValue = num.intValue();
            if (iIntValue <= 0) {
                return;
            }
            float f = 100;
            float f2 = ((i2 + 1000) / iIntValue) * f;
            if (f2 > 100.0f) {
                return;
            }
            ChapterService.Companion.get().LIZJ("other");
            InterfaceC21590319Us interfaceC21590319Us2 = this.o;
            if (interfaceC21590319Us2 != null) {
                interfaceC21590319Us2.seek(f2);
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                ((C1679780thl) ViewModelProviders.of(activity).get(C1679780thl.class)).l.setValue(Float.valueOf(f2 / f));
            }
            if (ChapterUtil.LIZLLL) {
                if (i >= 1 && (function1 = this.s) != null) {
                    function1.invoke(Integer.valueOf(i - 1));
                }
            } else {
                Function1<? super Integer, Unit> function12 = this.s;
                if (function12 != null) {
                    function12.invoke(Integer.valueOf(i));
                }
            }
            C21590619Uv c21590619Uv2 = this.g;
            if (c21590619Uv2 != null && c21590619Uv2.LIZLLL) {
                FragmentActivity activity2 = getActivity();
                if ((activity2 instanceof Activity) && activity2 != null) {
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    String string = getResources().getString(R.string.__res_0x7f1111a7, C568660MBx.LIZ(C568660MBx.LJ(i2)));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    DuxToastContent.DuxToastTextContent duxToastTextContent = new DuxToastContent.DuxToastTextContent(string);
                    C21590619Uv c21590619Uv3 = this.g;
                    if (c21590619Uv3 != null && c21590619Uv3.LIZ()) {
                        duxToastTopLocation = new DuxToastCenterLocation(0, 0);
                    } else {
                        duxToastTopLocation = new DuxToastTopLocation(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    duxToastV2.LJFF(activity2, duxToastTextContent, null, duxToastTopLocation, 3000, true, false, false);
                }
            }
        }
        this.j = i;
        BV(this, 3);
        int i3 = i + 1;
        C21588019Tv c21588019Tv = C21588019Tv.LIZ;
        C21590619Uv c21590619Uv4 = this.g;
        if (c21590619Uv4 != null) {
            str2 = c21590619Uv4.LIZIZ;
        } else {
            str2 = null;
        }
        Aweme aweme2 = this.f;
        if (c21590619Uv4 != null) {
            str5 = c21590619Uv4.LIZJ;
        }
        boolean z3 = CollectionsKt___CollectionsKt.firstOrNull((List) this.d) instanceof C19UV;
        String str6 = c19uq.LJIIIIZZ;
        if (str6 != null && str6.length() != 0 && (c21590619Uv = this.g) != null && c21590619Uv.LIZLLL) {
            z = true;
        } else {
            z = false;
        }
        C21590619Uv c21590619Uv5 = this.g;
        if (c21590619Uv5 != null) {
            zLIZ = c21590619Uv5.LIZ();
        } else {
            zLIZ = false;
        }
        int i4 = this.q;
        C21590619Uv c21590619Uv6 = this.g;
        if (c21590619Uv6 == null || (str3 = c21590619Uv6.LJ) == null) {
            str3 = LiveAudienceAvatarConfig.DEFAULT;
        }
        boolean z4 = this.r;
        if (c21590619Uv6 == null || (str4 = c21590619Uv6.LJI) == null) {
            str4 = "";
        }
        List<ChapterPoint> list = c19uq.LJIIIZ;
        if (list == null || list.isEmpty()) {
            z2 = true;
        }
        C21588019Tv.LJIIIZ(c21588019Tv, str2, aweme2, i3, str5, z3, z, zLIZ, i4, str3, z4, str4, "chapter_play", str, !z2, null, 16384);
        if (this.r) {
            C032U.LIZ = true;
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Context context;
        LayoutInflater layoutInflaterCloneInContext;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C21590619Uv c21590619Uv = this.g;
        if (c21590619Uv != null && (context = c21590619Uv.LJFF) != null && (layoutInflaterCloneInContext = inflater.cloneInContext(context)) != null) {
            inflater = layoutInflaterCloneInContext;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1f07, viewGroup, false);
    }
}

package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player;

import X.C1897530zMy;
import X.C1898200zO3;
import X.C1898210zO4;
import X.C1898220zO5;
import X.C2274291DtI;
import X.C515290K2q;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1115300f1J;
import X.InterfaceC1897460zMr;
import X.InterfaceC1897890zNY;
import X.InterfaceC680210QfQ;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.UIScene;
import com.bytedance.als.ui.state.StateContainer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import com.ss.ugc.aweme.creative.ChapterDetail;
import com.vivo.push.BuildConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class ChapterPlayerScene extends UIScene<C1898200zO3, C1898220zO5> implements InterfaceC680210QfQ, InterfaceC1897890zNY {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public SurfaceView d;
    public View e;
    public View f;
    public final Lazy g;
    public final C1898210zO4 h;

    @Override // X.InterfaceC1897890zNY
    public final void LJJJLL(boolean z) {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLILII() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLILZIL() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLZZIL() {
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZL() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC1897460zMr LLJJIJIIJIL() {
        return (InterfaceC1897460zMr) this.b.getValue(this, i[0]);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        LLJJIJIIJIL().LJ(this.h);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChapterPlayerScene.class, "chapterPlayer", "getChapterPlayer()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/IChapterPlayer;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChapterPlayerScene.class, "containerState", "getContainerState()Lcom/bytedance/als/ui/state/StateContainer;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLJJI(List<? extends ChapterDetail> totalChapters) {
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0zO4] */
    public ChapterPlayerScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC1897460zMr.class);
        this.c = C680170QfM.LIZ(diContainer, StateContainer.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 422));
        this.h = new InterfaceC1115300f1J() { // from class: X.0zO4
            @Override // X.InterfaceC1115300f1J
            public final void onDestroy() {
            }

            @Override // X.InterfaceC1115300f1J
            public final void onPause() {
            }

            @Override // X.InterfaceC1115300f1J
            public final void onPlay() {
            }

            @Override // X.InterfaceC1115300f1J
            public final void onFirstFrame() {
                this.a.getUiActions().LIZ.invoke();
            }

            @Override // X.InterfaceC1115300f1J
            public final void LLJJIJIIJIL(int i2, long j, long j2) {
                this.a.getUiActions().LIZIZ.invoke(Long.valueOf(j), Integer.valueOf(i2), Long.valueOf(j2));
            }
        };
    }

    @Override // X.InterfaceC1897890zNY
    public final void LJLJJI(List list, ChapterDetail chapterDetail) {
        C1897530zMy.LIZIZ(chapterDetail, list);
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLI(List list, ChapterDetail chapterDetail) {
        C1897530zMy.LIZ(chapterDetail, list);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewFindViewById = findViewById(R.id.zj9);
        Intrinsics.checkNotNull(viewFindViewById);
        SurfaceView surfaceView = (SurfaceView) viewFindViewById;
        this.d = surfaceView;
        Intrinsics.checkNotNull(surfaceView);
        surfaceView.setZOrderMediaOverlay(true);
        InterfaceC1897460zMr interfaceC1897460zMrLLJJIJIIJIL = LLJJIJIIJIL();
        SurfaceView surfaceView2 = this.d;
        Intrinsics.checkNotNull(surfaceView2);
        interfaceC1897460zMrLLJJIJIIJIL.LIZ(surfaceView2);
        this.e = findViewById(R.id.fx3);
        this.f = findViewById(R.id.zj7);
        LLJJIJIIJIL().LIZJ(this.h);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterPlayerScene$initState$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898200zO3) obj).LIZ;
            }
        }, null, new ALambdaS921S0100000_37(this, 501), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterPlayerScene$initState$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898200zO3) obj).LIZIZ;
            }
        }, null, new ALambdaS921S0100000_37(this, 502), 2, null);
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterPlayerScene$initState$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1898200zO3) obj).LIZLLL);
            }
        }), new ALambdaS921S0100000_37(this, 503));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterPlayerScene$initState$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898200zO3) obj).LJ;
            }
        }), new ALambdaS921S0100000_37(this, BuildConfig.VERSION_CODE));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterPlayerScene$initState$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898200zO3) obj).LIZJ;
            }
        }), new ALambdaS921S0100000_37(this, 499));
        LLJJIJIIJIL().LJFF().observe(this, new C515290K2q(new ALambdaS921S0100000_37(this, LivePhotoEditExperiments.DEFAULT)));
        C2274291DtI.LIZIZ(this, false, new ALambdaS933S0100000_49(this, 235), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS933S0100000_49(this, 236));
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZZZZ(ChapterDetail chapterDetail, int i2, List<? extends ChapterDetail> list) {
        C1897530zMy.LIZJ(chapterDetail, list);
    }

    @Override // X.InterfaceC1897890zNY
    public final void v1(int i2, ChapterDetail chapter, boolean z) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1f0a, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLF(ChapterDetail chapterDetail, int i2, List<? extends ChapterDetail> list, List<ChapterBarColorModel> list2) {
        C1897530zMy.LJ(this, chapterDetail, i2, list, list2);
    }

    @Override // X.InterfaceC1897890zNY
    public final void f1(ChapterDetail chapterDetail, int i2, List<? extends ChapterDetail> list, List<ChapterBarColorModel> list2) {
        C1897530zMy.LIZLLL(chapterDetail, list, list2);
    }
}

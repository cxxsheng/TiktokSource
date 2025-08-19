package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player;

import X.C1898250zO8;
import X.C1898310zOE;
import X.C759160TjT;
import X.InterfaceC680210QfQ;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarOptExperiment;
import com.ss.android.ugc.aweme.feed.widget.ChapterOuterSeekBar;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.ChapterInjectVideoControlView;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.view.VideoChapterProgressBar;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes32.dex */
public final class ChapterProcessScene extends UIScene<C1898250zO8, C1898310zOE> implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final VideoChapterProgressBar LLJJIJIIJIL() {
        return (VideoChapterProgressBar) this.c.getValue();
    }

    public final ChapterOuterSeekBar LLJJIJIL() {
        return (ChapterOuterSeekBar) this.d.getValue();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        this.e.getValue();
    }

    public ChapterProcessScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 432));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 433));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 434));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 431));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ChapterInjectVideoControlView chapterInjectVideoControlView = (ChapterInjectVideoControlView) this.e.getValue();
        if (chapterInjectVideoControlView != null) {
            chapterInjectVideoControlView.D1(this.a);
        }
        if (ChapterSeekBarOptExperiment.LIZ()) {
            ChapterOuterSeekBar chapterOuterSeekBarLLJJIJIL = LLJJIJIL();
            if (chapterOuterSeekBarLLJJIJIL != null) {
                C759160TjT.LIZ(chapterOuterSeekBarLLJJIJIL);
            }
            View view2 = (View) this.b.getValue();
            if (view2 != null) {
                LayoutParamsExtKt.LIZIZ(view2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        } else {
            View view3 = (View) this.b.getValue();
            if (view3 != null) {
                LayoutParamsExtKt.LIZIZ(view3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterProcessScene$initState$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1898250zO8) obj).LIZIZ);
            }
        }), new ALambdaS921S0100000_37(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterProcessScene$initState$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898250zO8) obj).LIZJ;
            }
        }), new ALambdaS921S0100000_37(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterProcessScene$initState$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898250zO8) obj).LIZLLL;
            }
        }), new ALambdaS921S0100000_37(this, 515));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterProcessScene$initState$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898250zO8) obj).LJIIIIZZ;
            }
        }), new ALambdaS921S0100000_37(this, 516));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterProcessScene$initState$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898250zO8) obj).LJIIIZ;
            }
        }), new ALambdaS921S0100000_37(this, 506));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterProcessScene$initState$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898250zO8) obj).LJII;
            }
        }), new ALambdaS921S0100000_37(this, 507));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterProcessScene$initState$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1898250zO8) obj).LJIIJ);
            }
        }), new ALambdaS921S0100000_37(this, 508));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterProcessScene$initState$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898250zO8) obj).LJ;
            }
        }), new ALambdaS921S0100000_37(this, 509));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterProcessScene$initState$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Long.valueOf(((C1898250zO8) obj).LJFF);
            }
        }), new ALambdaS921S0100000_37(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterProcessScene$initState$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898250zO8) obj).LJI;
            }
        }), new ALambdaS921S0100000_37(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterProcessScene$initState$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898250zO8) obj).LJIIJJI;
            }
        }), new ALambdaS921S0100000_37(this, 512));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1f0b, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

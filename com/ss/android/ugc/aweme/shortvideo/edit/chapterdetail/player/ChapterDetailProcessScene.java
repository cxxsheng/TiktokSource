package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player;

import X.C1898260zO9;
import X.C1898300zOD;
import X.InterfaceC680210QfQ;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.ChapterOuterSeekBar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes32.dex */
public final class ChapterDetailProcessScene extends UIScene<C1898260zO9, C1898300zOD> implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final ChapterOuterSeekBar LLJJIJIIJIL() {
        return (ChapterOuterSeekBar) this.b.getValue();
    }

    public ChapterDetailProcessScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 416));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterDetailProcessScene$initState$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1898260zO9) obj).LIZ);
            }
        }), new ALambdaS921S0100000_37(this, 490));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterDetailProcessScene$initState$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898260zO9) obj).LJ;
            }
        }), new ALambdaS921S0100000_37(this, 491));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterDetailProcessScene$initState$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898260zO9) obj).LJFF;
            }
        }), new ALambdaS921S0100000_37(this, 492));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterDetailProcessScene$initState$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898260zO9) obj).LIZLLL;
            }
        }), new ALambdaS921S0100000_37(this, 493));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterDetailProcessScene$initState$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1898260zO9) obj).LJI);
            }
        }), new ALambdaS921S0100000_37(this, 486));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterDetailProcessScene$initState$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898260zO9) obj).LIZIZ;
            }
        }), new ALambdaS921S0100000_37(this, 487));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterDetailProcessScene$initState$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898260zO9) obj).LIZJ;
            }
        }), new ALambdaS921S0100000_37(this, 488));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterDetailProcessScene$initState$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898260zO9) obj).LJII;
            }
        }), new ALambdaS921S0100000_37(this, 489));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1f06, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

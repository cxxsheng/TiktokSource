package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player;

import X.C0SYK;
import X.C1125400fHb;
import X.C1897530zMy;
import X.C1898170zO0;
import X.C1898200zO3;
import X.C1898220zO5;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1125410fHc;
import X.InterfaceC1125430fHe;
import X.InterfaceC1897460zMr;
import X.InterfaceC1897890zNY;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.als.ui.state.StateContainer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import com.ss.ugc.aweme.creative.ChapterDetail;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class ChapterPlayerUIComponent extends UISlotComponent<InterfaceC1125410fHc, ChapterPlayerScene, C1898200zO3, C1898220zO5> implements InterfaceC1125410fHc, InterfaceC1897890zNY, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Function0<C1898200zO3> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<C1898220zO5> f12430m;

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

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1898200zO3> getDefaultStates() {
        return this.l;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1898220zO5> getSceneActions() {
        return this.f12430m;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<ChapterPlayerScene> getSceneInstance() {
        return new ALambdaS868S0100000_37(this, 428);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        s0().LIZ(this);
    }

    public final VideoChapterManager s0() {
        return (VideoChapterManager) this.e.getValue(this, n[3]);
    }

    public final StateContainer<C1898170zO0> t0() {
        return (StateContainer) this.g.getValue(this, n[5]);
    }

    public final boolean u0() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1125410fHc
    public final C1125400fHb yx() {
        return getState().LIZ;
    }

    @Override // X.InterfaceC1125410fHc
    public final long dt() {
        return ((InterfaceC1897460zMr) this.d.getValue(this, n[2])).LIZIZ();
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        s0().LIZIZ(this);
        LiveState<V> state = t0().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player.ChapterPlayerUIComponent.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1898170zO0) obj).LJI;
            }
        });
        ComponentCallbacks2 componentCallbacks2 = (Activity) this.b.getValue(this, n[0]);
        Intrinsics.checkNotNull(componentCallbacks2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        state.observe((LifecycleOwner) componentCallbacks2, Lifecycle.State.STARTED, new ALambdaS921S0100000_37(this, 505));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChapterPlayerUIComponent.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChapterPlayerUIComponent.class, "chapterMob", "getChapterMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/ChapterMob;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChapterPlayerUIComponent.class, "chapterPlayer", "getChapterPlayer()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/IChapterPlayer;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ChapterPlayerUIComponent.class, "chapterManager", "getChapterManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterManager;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ChapterPlayerUIComponent.class, "chapterProcessApi", "getChapterProcessApi()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapterdetail/player/ChapterProcessApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ChapterPlayerUIComponent.class, "containerState", "getContainerState()Lcom/bytedance/als/ui/state/StateContainer;", 0);
        Reflection.property1(propertyReference1Impl6);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLJJI(List<? extends ChapterDetail> totalChapters) {
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
    }

    @Override // X.InterfaceC1897890zNY
    public final void LJLJJI(List list, ChapterDetail chapterDetail) {
        C1897530zMy.LIZIZ(chapterDetail, list);
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLI(List list, ChapterDetail chapterDetail) {
        C1897530zMy.LIZ(chapterDetail, list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterPlayerUIComponent(ChapterPlayerContainerScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, Activity.class);
        this.b = c680150QfKLIZ;
        this.c = C680170QfM.LIZ(diContainer, ChapterMob.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC1897460zMr.class);
        this.e = C680170QfM.LIZ(diContainer, VideoChapterManager.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC1125430fHe.class);
        this.g = C680170QfM.LIZ(diContainer, StateContainer.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 429));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 425));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 430));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 424));
        Application application = ((Activity) c680150QfKLIZ.getValue(this, n[0])).getApplication();
        Intrinsics.checkNotNull(application);
        C0SYK.LIZIZ(application);
        this.l = new ALambdaS868S0100000_37(this, 423);
        this.f12430m = new ALambdaS868S0100000_37(this, 427);
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZZZZ(ChapterDetail chapterDetail, int i, List<? extends ChapterDetail> list) {
        C1897530zMy.LIZJ(chapterDetail, list);
    }

    @Override // X.InterfaceC1897890zNY
    public final void v1(int i, ChapterDetail chapter, boolean z) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLF(ChapterDetail chapterDetail, int i, List<? extends ChapterDetail> list, List<ChapterBarColorModel> list2) {
        C1897530zMy.LJ(this, chapterDetail, i, list, list2);
    }

    @Override // X.InterfaceC1897890zNY
    public final void f1(ChapterDetail chapterDetail, int i, List<? extends ChapterDetail> list, List<ChapterBarColorModel> list2) {
        C1897530zMy.LIZLLL(chapterDetail, list, list2);
    }
}

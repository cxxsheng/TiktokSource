package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import X.AbstractC2274651Dts;
import X.C1897530zMy;
import X.C1897650zNA;
import X.C1897800zNP;
import X.C1897960zNf;
import X.C1898110zNu;
import X.C1898120zNv;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1897890zNY;
import X.InterfaceC1897970zNg;
import X.InterfaceC680210QfQ;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.als.ui.state.StateContainer;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import com.ss.ugc.aweme.creative.ChapterDetail;
import com.ss.ugc.aweme.creative.ChapterPoint;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS136S0101000_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class ChapterListUIComponent extends UISlotComponent<InterfaceC1897970zNg, ChapterListScene, C1898110zNu, C1898120zNv> implements InterfaceC1897970zNg, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final Function0<C1898110zNu> h;
    public final Function0<C1898120zNv> i;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1898110zNu> getDefaultStates() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1898120zNv> getSceneActions() {
        return this.i;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<ChapterListScene> getSceneInstance() {
        return new ALambdaS868S0100000_37(this, 415);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        postState(new ALambdaS921S0100000_37(this, 483));
    }

    public final VideoChapterManager s0() {
        return (VideoChapterManager) this.e.getValue(this, j[2]);
    }

    public final ChapterMob t0() {
        return (ChapterMob) this.d.getValue(this, j[1]);
    }

    public final ChapterDetailEditUIComponent u0() {
        return (ChapterDetailEditUIComponent) this.f.getValue(this, j[3]);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        LiveState state = ((StateContainer) this.g.getValue(this, j[4])).getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterListUIComponent.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1897650zNA) obj).LIZIZ);
            }
        });
        ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(componentCallbacks2LJ, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        state.observe((LifecycleOwner) componentCallbacks2LJ, Lifecycle.State.STARTED, new ALambdaS921S0100000_37(this, 482));
    }

    public final boolean x0() {
        List<ChapterDetail> list = s0().g;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<ChapterDetail> it = list.iterator();
            while (it.hasNext()) {
                List<ChapterPoint> points = it.next().getPoints();
                if (points != null && !points.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChapterListUIComponent.class, "chapterEditData", "getChapterEditData()Lcom/ss/android/ugc/aweme/shortvideo/chapter/IChapterEditData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChapterListUIComponent.class, "chapterMob", "getChapterMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/ChapterMob;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChapterListUIComponent.class, "chapterManager", "getChapterManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterManager;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ChapterListUIComponent.class, "editComponent", "getEditComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapterdetail/edit/ChapterDetailEditUIComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ChapterListUIComponent.class, "detailContainerStates", "getDetailContainerStates()Lcom/bytedance/als/ui/state/StateContainer;", 0);
        Reflection.property1(propertyReference1Impl5);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterListUIComponent(C1897800zNP parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, IChapterEditData.class);
        this.d = C680170QfM.LIZ(diContainer, ChapterMob.class);
        this.e = C680170QfM.LIZ(diContainer, VideoChapterManager.class);
        this.f = C680170QfM.LIZ(diContainer, ChapterDetailEditUIComponent.class);
        this.g = C680170QfM.LIZ(diContainer, StateContainer.class);
        s0().LIZIZ(new InterfaceC1897890zNY() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterListUIComponent.1
            @Override // X.InterfaceC1897890zNY
            public final void LJJJLL(boolean z) {
            }

            @Override // X.InterfaceC1897890zNY
            public final void LLILII() {
            }

            @Override // X.InterfaceC1897890zNY
            public final void LLZL() {
            }

            @Override // X.InterfaceC1897890zNY
            public final void LLILZIL() {
                ChapterListUIComponent chapterListUIComponent = ChapterListUIComponent.this;
                chapterListUIComponent.postState(new ALambdaS921S0100000_37(chapterListUIComponent, 481));
            }

            @Override // X.InterfaceC1897890zNY
            public final void LLLZZIL() {
                if (!C2274291DtI.LJ(ChapterListUIComponent.this).isFinishing() && !C2274291DtI.LJ(ChapterListUIComponent.this).isDestroyed()) {
                    ChapterListUIComponent chapterListUIComponent = ChapterListUIComponent.this;
                    chapterListUIComponent.setState(new ALambdaS921S0100000_37(chapterListUIComponent, 480));
                }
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
            public final void LLLI(List totalChapters, ChapterDetail chapter) {
                Intrinsics.checkNotNullParameter(chapter, "chapter");
                Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
                C1897530zMy.LIZ(chapter, totalChapters);
                ChapterListUIComponent.this.postState(new ALambdaS510S0200000_37(totalChapters, (List<? extends ChapterDetail>) chapter, (ChapterDetail) 71));
            }

            @Override // X.InterfaceC1897890zNY
            public final void v1(final int i, final ChapterDetail chapter, final boolean z) {
                Intrinsics.checkNotNullParameter(chapter, "chapter");
                ChapterListUIComponent.this.postState(new Function1<C1898110zNu, C1898110zNu>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterListUIComponent$1$onChapterUpdate$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ C1898110zNu invoke(C1898110zNu c1898110zNu) {
                        C1898110zNu postState = c1898110zNu;
                        Intrinsics.checkNotNullParameter(postState, "$this$postState");
                        Integer numValueOf = Integer.valueOf(i);
                        ChapterDetail chapterDetail = chapter;
                        boolean z2 = z;
                        Intrinsics.checkNotNullParameter(chapterDetail, "<this>");
                        return C1898110zNu.LIZ(postState, false, null, null, null, null, new UIEvent(new Pair(numValueOf, new C1897960zNf(chapterDetail, z2))), null, null, 223);
                    }
                });
            }

            @Override // X.InterfaceC1897890zNY
            public final void LLZZZZ(ChapterDetail chapter, int i, List<? extends ChapterDetail> totalChapters) {
                Intrinsics.checkNotNullParameter(chapter, "chapter");
                Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
                C1897530zMy.LIZIZ(chapter, totalChapters);
                ChapterListUIComponent.this.postState(new ALambdaS136S0101000_37(i, chapter, 13));
            }

            @Override // X.InterfaceC1897890zNY
            public final void LLLF(ChapterDetail chapter, int i, List<? extends ChapterDetail> totalChapters, List<ChapterBarColorModel> localChapterBarColorList) {
                Intrinsics.checkNotNullParameter(chapter, "chapter");
                Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
                Intrinsics.checkNotNullParameter(localChapterBarColorList, "localChapterBarColorList");
                C1897530zMy.LJ(this, chapter, i, totalChapters, localChapterBarColorList);
                if (!C2274291DtI.LJ(ChapterListUIComponent.this).isFinishing() && !C2274291DtI.LJ(ChapterListUIComponent.this).isDestroyed()) {
                    ChapterListUIComponent chapterListUIComponent = ChapterListUIComponent.this;
                    chapterListUIComponent.setState(new ALambdaS921S0100000_37(chapterListUIComponent, 479));
                }
            }

            @Override // X.InterfaceC1897890zNY
            public final void f1(ChapterDetail chapter, int i, List<? extends ChapterDetail> totalChapters, List<ChapterBarColorModel> localChapterBarColorList) {
                Intrinsics.checkNotNullParameter(chapter, "chapter");
                Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
                Intrinsics.checkNotNullParameter(localChapterBarColorList, "localChapterBarColorList");
                C1897530zMy.LIZLLL(chapter, totalChapters, localChapterBarColorList);
                if (!C2274291DtI.LJ(ChapterListUIComponent.this).isFinishing() && !C2274291DtI.LJ(ChapterListUIComponent.this).isDestroyed()) {
                    ChapterListUIComponent chapterListUIComponent = ChapterListUIComponent.this;
                    chapterListUIComponent.postState(new ALambdaS510S0200000_37(chapterListUIComponent, chapter, 72));
                }
            }
        });
        this.h = new ALambdaS868S0100000_37(this, 409);
        this.i = new ALambdaS868S0100000_37(this, 414);
    }
}

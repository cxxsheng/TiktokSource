package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player;

import X.AbstractC2274651Dts;
import X.C1897530zMy;
import X.C1897580zN3;
import X.C1898260zO9;
import X.C1898270zOA;
import X.C1898300zOD;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1115300f1J;
import X.InterfaceC1125410fHc;
import X.InterfaceC1125420fHd;
import X.InterfaceC1897460zMr;
import X.InterfaceC1897500zMv;
import X.InterfaceC680210QfQ;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.state.StateContainer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarColorOptExperiment;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.utils.ChapterColorCalculateHelper;
import com.ss.ugc.aweme.creative.ChapterBarColorModel;
import com.ss.ugc.aweme.creative.ChapterDetail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS1S0001200_37;
import kotlin.jvm.internal.ALambdaS260S0300000_37;
import kotlin.jvm.internal.ALambdaS44S0010000_37;
import kotlin.jvm.internal.ALambdaS50S0001000_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS5S0211000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class ChapterDetailProcessUIComponent extends UISlotComponent<InterfaceC1125420fHd, ChapterDetailProcessScene, C1898260zO9, C1898300zOD> implements InterfaceC680210QfQ, InterfaceC1125420fHd {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public boolean i;
    public final Lazy j;
    public final C1898270zOA k;
    public final Function0<C1898260zO9> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<C1898300zOD> f12428m;

    @Override // X.InterfaceC1115320f1L
    public final void LLIIL() {
        this.i = true;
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
    public final Function0<C1898260zO9> getDefaultStates() {
        return this.l;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1898300zOD> getSceneActions() {
        return this.f12428m;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<ChapterDetailProcessScene> getSceneInstance() {
        return new ALambdaS868S0100000_37(this, 419);
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLILII() {
        postState(AFLambdaS395S0000000_37.get$arr$(117));
    }

    public final IChapterEditData s0() {
        return (IChapterEditData) this.c.getValue(this, n[0]);
    }

    public final InterfaceC1897460zMr t0() {
        return (InterfaceC1897460zMr) this.d.getValue(this, n[1]);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        t0().LIZJ(this.k);
        ((InterfaceC1897500zMv) this.e.getValue(this, n[2])).LIZIZ(this);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        t0().LJ(this.k);
        ((InterfaceC1897500zMv) this.e.getValue(this, n[2])).LIZ(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChapterDetailProcessUIComponent.class, "chapterEditData", "getChapterEditData()Lcom/ss/android/ugc/aweme/shortvideo/chapter/IChapterEditData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChapterDetailProcessUIComponent.class, "chapterPlayer", "getChapterPlayer()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/IChapterPlayer;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChapterDetailProcessUIComponent.class, "chapterManager", "getChapterManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/IChapterManager;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ChapterDetailProcessUIComponent.class, "chapterPlayComponentApi", "getChapterPlayComponentApi()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapterdetail/player/ChapterPlayerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ChapterDetailProcessUIComponent.class, "videoContext", "getVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoEditChapterContext;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ChapterDetailProcessUIComponent.class, "containerState", "getContainerState()Lcom/bytedance/als/ui/state/StateContainer;", 0);
        Reflection.property1(propertyReference1Impl6);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLJJI(List<? extends ChapterDetail> totalChapters) {
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
    }

    @Override // X.InterfaceC1897890zNY
    public final void LJJJLL(boolean z) {
        postState(new ALambdaS44S0010000_37(z, 0));
    }

    @Override // X.InterfaceC1897890zNY
    public final void LJLJJI(List totalChapters, ChapterDetail chapter) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        postState(new ALambdaS260S0300000_37(chapter, (ChapterDetail) totalChapters, (List<? extends ChapterDetail>) this, (ChapterDetailProcessUIComponent) 21));
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLI(List totalChapters, ChapterDetail chapter) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        postState(new ALambdaS510S0200000_37(chapter, this, 73));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0zOA] */
    public ChapterDetailProcessUIComponent(ChapterPlayerScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, IChapterEditData.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC1897460zMr.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC1897500zMv.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC1125410fHc.class);
        this.g = C680170QfM.LIZ(diContainer, C1897580zN3.class);
        this.h = C680170QfM.LIZ(diContainer, StateContainer.class);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 418));
        this.k = new InterfaceC1115300f1J() { // from class: X.0zOA
            @Override // X.InterfaceC1115300f1J
            public final void onDestroy() {
            }

            @Override // X.InterfaceC1115300f1J
            public final void onFirstFrame() {
            }

            @Override // X.InterfaceC1115300f1J
            public final void onPause() {
            }

            @Override // X.InterfaceC1115300f1J
            public final void onPlay() {
            }

            @Override // X.InterfaceC1115300f1J
            public final void LLJJIJIIJIL(int i, long j, long j2) {
                this.a.postState(new ALambdaS1S0001200_37(j, i, j2, 0));
            }
        };
        this.l = new ALambdaS868S0100000_37(this, 417);
        this.f12428m = AFLambdaS335S0000000_37.get$arr$(662);
    }

    @Override // X.InterfaceC1115320f1L
    public final void LLLZIL(List localChapterBarColorList, ChapterDetail chapterDetail) {
        boolean z;
        Long lValueOf;
        int iIndexOf;
        Intrinsics.checkNotNullParameter(localChapterBarColorList, "localChapterBarColorList");
        if (!this.i && !ChapterSeekBarColorOptExperiment.INSTANCE.getEnableCoverColour()) {
            z = false;
        } else {
            z = true;
        }
        this.i = false;
        if (localChapterBarColorList.isEmpty()) {
            C680150QfK c680150QfK = this.g;
            KProperty<?>[] kPropertyArr = n;
            if (((C1897580zN3) c680150QfK.getValue(this, kPropertyArr[4])).LIZJ) {
                return;
            }
            ChapterColorCalculateHelper.LIZ((InterfaceC1125410fHc) this.f.getValue(this, kPropertyArr[3]), t0(), this.a, z, chapterDetail, localChapterBarColorList, new ALambdaS921S0100000_37(this, 494));
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(localChapterBarColorList, 10));
        Iterator it = localChapterBarColorList.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((ChapterBarColorModel) it.next()).getTimestamp()));
        }
        if (z) {
            iIndexOf = arrayList.indexOf(0L);
        } else {
            if (chapterDetail != null) {
                lValueOf = Long.valueOf(chapterDetail.getTimestamp());
            } else {
                lValueOf = null;
            }
            iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Long>) arrayList, lValueOf);
        }
        if (iIndexOf >= 0) {
            if (iIndexOf < localChapterBarColorList.size()) {
                postState(new ALambdaS50S0001000_37(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(((ChapterBarColorModel) localChapterBarColorList.get(iIndexOf)).getColor()), 5));
            }
        } else if (iIndexOf == -1) {
            ChapterColorCalculateHelper.LIZ((InterfaceC1125410fHc) this.f.getValue(this, n[3]), t0(), this.a, z, chapterDetail, localChapterBarColorList, new ALambdaS921S0100000_37(this, 495));
        }
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZZZZ(ChapterDetail chapter, int i, List<? extends ChapterDetail> totalChapters) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        C1897530zMy.LIZJ(chapter, totalChapters);
    }

    @Override // X.InterfaceC1897890zNY
    public final void v1(int i, ChapterDetail chapter, boolean z) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        postState(new ALambdaS5S0211000_37(chapter, i, z, this, 0));
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLF(ChapterDetail chapter, int i, List<? extends ChapterDetail> totalChapters, List<ChapterBarColorModel> localChapterBarColorList) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        Intrinsics.checkNotNullParameter(localChapterBarColorList, "localChapterBarColorList");
        C1897530zMy.LJ(this, chapter, i, totalChapters, localChapterBarColorList);
    }

    @Override // X.InterfaceC1897890zNY
    public final void f1(ChapterDetail chapter, int i, List<? extends ChapterDetail> totalChapters, List<ChapterBarColorModel> localChapterBarColorList) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        Intrinsics.checkNotNullParameter(localChapterBarColorList, "localChapterBarColorList");
        C1897530zMy.LIZLLL(chapter, totalChapters, localChapterBarColorList);
        if (ChapterSeekBarColorOptExperiment.INSTANCE.getEnable() && ((Boolean) this.j.getValue()).booleanValue()) {
            LLLZIL(localChapterBarColorList, chapter);
        }
    }
}

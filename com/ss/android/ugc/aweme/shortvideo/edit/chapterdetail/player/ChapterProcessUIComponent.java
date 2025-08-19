package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player;

import X.AbstractC2274651Dts;
import X.C1897530zMy;
import X.C1897580zN3;
import X.C1898250zO8;
import X.C1898310zOE;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1125410fHc;
import X.InterfaceC1125430fHe;
import X.InterfaceC1897460zMr;
import X.InterfaceC1897500zMv;
import X.InterfaceC680210QfQ;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.state.StateContainer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarColorOptExperiment;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarOptExperiment;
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
import kotlin.jvm.internal.ALambdaS5S0211000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class ChapterProcessUIComponent extends UISlotComponent<InterfaceC1125430fHe, ChapterProcessScene, C1898250zO8, C1898310zOE> implements InterfaceC1125430fHe, InterfaceC680210QfQ {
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
    public final Lazy k;
    public final Function0<C1898250zO8> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<C1898310zOE> f12431m;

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
    public final Function0<C1898250zO8> getDefaultStates() {
        return this.l;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1898310zOE> getSceneActions() {
        return this.f12431m;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<ChapterProcessScene> getSceneInstance() {
        return new ALambdaS868S0100000_37(this, 438);
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLILII() {
        postState(AFLambdaS395S0000000_37.get$arr$(119));
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        t0().LIZIZ(this);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        t0().LIZ(this);
    }

    public final IChapterEditData s0() {
        return (IChapterEditData) this.c.getValue(this, n[0]);
    }

    public final InterfaceC1897500zMv t0() {
        return (InterfaceC1897500zMv) this.d.getValue(this, n[1]);
    }

    public final InterfaceC1897460zMr u0() {
        return (InterfaceC1897460zMr) this.g.getValue(this, n[4]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChapterProcessUIComponent.class, "chapterEditData", "getChapterEditData()Lcom/ss/android/ugc/aweme/shortvideo/chapter/IChapterEditData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChapterProcessUIComponent.class, "chapterManager", "getChapterManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/IChapterManager;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChapterProcessUIComponent.class, "chapterPlayComponentApi", "getChapterPlayComponentApi()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapterdetail/player/ChapterPlayerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ChapterProcessUIComponent.class, "videoContext", "getVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoEditChapterContext;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ChapterProcessUIComponent.class, "chapterPlayer", "getChapterPlayer()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/IChapterPlayer;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ChapterProcessUIComponent.class, "containerState", "getContainerState()Lcom/bytedance/als/ui/state/StateContainer;", 0);
        Reflection.property1(propertyReference1Impl6);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLJJI(List<? extends ChapterDetail> totalChapters) {
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
    }

    @Override // X.InterfaceC1897890zNY
    public final void LJJJLL(boolean z) {
        postState(new ALambdaS44S0010000_37(z, 1));
    }

    @Override // X.InterfaceC1897890zNY
    public final void LJLJJI(List totalChapters, ChapterDetail chapter) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        postState(new ALambdaS260S0300000_37(chapter, (ChapterDetail) totalChapters, (List<? extends ChapterDetail>) this, (ChapterProcessUIComponent) 23));
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLLI(List totalChapters, ChapterDetail chapter) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        postState(new ALambdaS260S0300000_37(chapter, (ChapterDetail) this, (ChapterProcessUIComponent) totalChapters, (List<? extends ChapterDetail>) 22));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterProcessUIComponent(ChapterPlayerContainerScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, IChapterEditData.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC1897500zMv.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC1125410fHc.class);
        this.f = C680170QfM.LIZ(diContainer, C1897580zN3.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC1897460zMr.class);
        this.h = C680170QfM.LIZ(diContainer, StateContainer.class);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 437));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 436));
        this.l = new ALambdaS868S0100000_37(this, 435);
        this.f12431m = AFLambdaS335S0000000_37.get$arr$(665);
    }

    @Override // X.InterfaceC1115320f1L
    public final void LLLZIL(List localChapterBarColorList, ChapterDetail chapterDetail) {
        boolean z;
        Long lValueOf;
        int iIndexOf;
        Intrinsics.checkNotNullParameter(localChapterBarColorList, "localChapterBarColorList");
        if (ChapterSeekBarOptExperiment.LIZ()) {
            return;
        }
        if (!this.i && !ChapterSeekBarColorOptExperiment.INSTANCE.getEnableCoverColour()) {
            z = false;
        } else {
            z = true;
        }
        this.i = false;
        if (localChapterBarColorList.isEmpty()) {
            C680150QfK c680150QfK = this.f;
            KProperty<?>[] kPropertyArr = n;
            if (((C1897580zN3) c680150QfK.getValue(this, kPropertyArr[3])).LIZJ) {
                return;
            }
            ChapterColorCalculateHelper.LIZ((InterfaceC1125410fHc) this.e.getValue(this, kPropertyArr[2]), u0(), this.a, z, chapterDetail, localChapterBarColorList, new ALambdaS921S0100000_37(this, 517));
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
                postState(new ALambdaS50S0001000_37(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(((ChapterBarColorModel) localChapterBarColorList.get(iIndexOf)).getColor()), 8));
            }
        } else if (iIndexOf == -1) {
            ChapterColorCalculateHelper.LIZ((InterfaceC1125410fHc) this.e.getValue(this, n[2]), u0(), this.a, z, chapterDetail, localChapterBarColorList, new ALambdaS921S0100000_37(this, 518));
        }
    }

    @Override // X.InterfaceC1897890zNY
    public final void LLZZZZ(ChapterDetail chapter, int i, List<? extends ChapterDetail> totalChapters) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        Intrinsics.checkNotNullParameter(totalChapters, "totalChapters");
        C1897530zMy.LIZJ(chapter, totalChapters);
    }

    @Override // X.InterfaceC1125430fHe
    public final void pw0(int i, long j, long j2) {
        postState(new ALambdaS1S0001200_37(j, i, j2, 1));
    }

    @Override // X.InterfaceC1897890zNY
    public final void v1(int i, ChapterDetail chapter, boolean z) {
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        postState(new ALambdaS5S0211000_37(chapter, i, z, this, 1));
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
        float videoWidth = u0().getVideoWidth();
        float videoHeight = u0().getVideoHeight();
        boolean z = true;
        if (videoHeight == 0.0f || videoWidth / videoHeight <= 1.0f) {
            z = false;
        }
        if (ChapterSeekBarColorOptExperiment.INSTANCE.getEnable() && z) {
            LLLZIL(localChapterBarColorList, chapter);
        }
    }
}

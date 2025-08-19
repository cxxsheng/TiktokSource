package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import X.C1897580zN3;
import X.C1897650zNA;
import X.C1897710zNG;
import X.C1897730zNI;
import X.C1897750zNK;
import X.C1897800zNP;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1897460zMr;
import X.InterfaceC1897630zN8;
import X.InterfaceC1897700zNF;
import X.InterfaceC1897740zNJ;
import X.InterfaceC1897760zNL;
import X.InterfaceC548090LUu;
import X.InterfaceC680210QfQ;
import Y.AObjectS291S0100000_37;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.als.ui.state.StateContainer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.VideoSmartChapterType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class ChapterGenerateActionUIComponent extends UISlotComponent<InterfaceC1897760zNL, C1897730zNI, C1897750zNK, C1897710zNG> implements InterfaceC1897760zNL, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final InfiniChapterEditData k;
    public final Function0<C1897750zNK> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<C1897710zNG> f12426m;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1897750zNK> getDefaultStates() {
        return this.l;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1897710zNG> getSceneActions() {
        return this.f12426m;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<C1897730zNI> getSceneInstance() {
        return new ALambdaS868S0100000_37(this, 403);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        InfiniChapterEditData infiniChapterEditData;
        super.onCreate();
        C680150QfK c680150QfK = this.j;
        KProperty<?>[] kPropertyArr = n;
        LiveState state = ((StateContainer) c680150QfK.getValue(this, kPropertyArr[8])).getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterGenerateActionUIComponent.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1897650zNA) obj).LIZJ);
            }
        });
        ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(componentCallbacks2LJ, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        state.observe((LifecycleOwner) componentCallbacks2LJ, Lifecycle.State.STARTED, new ALambdaS921S0100000_37(this, 471));
        ((InterfaceC1897740zNJ) this.d.getValue(this, kPropertyArr[2])).Dj0().observe(this, new AObjectS291S0100000_37(this, 0));
        if (((C1897580zN3) this.g.getValue(this, kPropertyArr[5])).LJ == VideoSmartChapterType.Manual || ((infiniChapterEditData = this.k) != null && infiniChapterEditData.getChapterReeditData() != null)) {
            setState(AFLambdaS395S0000000_37.get$arr$(112));
        } else {
            ((ChapterMob) this.f.getValue(this, kPropertyArr[4])).LJJ();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChapterGenerateActionUIComponent.class, "generateApi", "getGenerateApi()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/smart/ChapterGenerateApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChapterGenerateActionUIComponent.class, "generateAsyncApi", "getGenerateAsyncApi()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/smart/ChapterGenerateAsyncApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChapterGenerateActionUIComponent.class, "detailContainerApi", "getDetailContainerApi()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapterdetail/edit/ChapterDetailContainerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ChapterGenerateActionUIComponent.class, "detailEditApi", "getDetailEditApi()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapterdetail/edit/ChapterDetailEditApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ChapterGenerateActionUIComponent.class, "chapterMob", "getChapterMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/ChapterMob;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ChapterGenerateActionUIComponent.class, "chapterContext", "getChapterContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoEditChapterContext;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ChapterGenerateActionUIComponent.class, "chapterPlayer", "getChapterPlayer()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/IChapterPlayer;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ChapterGenerateActionUIComponent.class, "chapterManager", "getChapterManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterManager;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ChapterGenerateActionUIComponent.class, "detailContainerStates", "getDetailContainerStates()Lcom/bytedance/als/ui/state/StateContainer;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(ChapterGenerateActionUIComponent.class, "chapterEditData", "getChapterEditData()Lcom/ss/android/ugc/aweme/shortvideo/chapter/IChapterEditData;", 0);
        Reflection.property1(propertyReference1Impl10);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterGenerateActionUIComponent(C1897800zNP parentScene, ObjectContainer diContainer) {
        InfiniChapterEditData infiniChapterEditData;
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC548090LUu.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC1897630zN8.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC1897740zNJ.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC1897700zNF.class);
        this.f = C680170QfM.LIZ(diContainer, ChapterMob.class);
        this.g = C680170QfM.LIZ(diContainer, C1897580zN3.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC1897460zMr.class);
        this.i = C680170QfM.LIZ(diContainer, VideoChapterManager.class);
        this.j = C680170QfM.LIZ(diContainer, StateContainer.class);
        IChapterEditData iChapterEditData = (IChapterEditData) C680170QfM.LIZ(diContainer, IChapterEditData.class).getValue(this, n[9]);
        if (iChapterEditData instanceof InfiniChapterEditData) {
            infiniChapterEditData = (InfiniChapterEditData) iChapterEditData;
        } else {
            infiniChapterEditData = null;
        }
        this.k = infiniChapterEditData;
        this.l = AFLambdaS335S0000000_37.get$arr$(661);
        this.f12426m = new ALambdaS868S0100000_37(this, 402);
    }
}

package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit;

import X.C1897650zNA;
import X.C1897770zNM;
import X.C1897780zNN;
import X.C1897800zNP;
import X.C2274291DtI;
import X.C676610QZc;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1897740zNJ;
import X.InterfaceC1897820zNR;
import X.InterfaceC680210QfQ;
import Y.AObjectS286S0100000_16;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.als.ui.state.StateContainer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class ChapterDetailProgressUIComponent extends UISlotComponent<InterfaceC1897820zNR, C1897770zNM, C676610QZc, C1897780zNN> implements InterfaceC1897820zNR, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final Function0<C676610QZc> f;
    public final Function0<C1897780zNN> g;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C676610QZc> getDefaultStates() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1897780zNN> getSceneActions() {
        return this.g;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<C1897770zNM> getSceneInstance() {
        return new ALambdaS868S0100000_37(this, 399);
    }

    public final VideoChapterManager s0() {
        return (VideoChapterManager) this.b.getValue(this, h[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChapterDetailProgressUIComponent.class, "chapterManager", "getChapterManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterManager;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChapterDetailProgressUIComponent.class, "chapterDetailContainerApi", "getChapterDetailContainerApi()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapterdetail/edit/ChapterDetailContainerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChapterDetailProgressUIComponent.class, "detailContainerStates", "getDetailContainerStates()Lcom/bytedance/als/ui/state/StateContainer;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ChapterDetailProgressUIComponent.class, "chapterMob", "getChapterMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/ChapterMob;", 0);
        Reflection.property1(propertyReference1Impl4);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.c;
        KProperty<?>[] kPropertyArr = h;
        ((InterfaceC1897740zNJ) c680150QfK.getValue(this, kPropertyArr[1])).Ud0().observe(this, new AObjectS286S0100000_16(this, 192));
        LiveState state = ((StateContainer) this.d.getValue(this, kPropertyArr[2])).getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterDetailProgressUIComponent.onCreate.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1897650zNA) obj).LIZIZ);
            }
        });
        ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(componentCallbacks2LJ, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        state.observe((LifecycleOwner) componentCallbacks2LJ, Lifecycle.State.STARTED, new ALambdaS900S0100000_16(this, 477));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterDetailProgressUIComponent(C1897800zNP parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, VideoChapterManager.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC1897740zNJ.class);
        this.d = C680170QfM.LIZ(diContainer, StateContainer.class);
        this.e = C680170QfM.LIZ(diContainer, ChapterMob.class);
        this.f = AFLambdaS314S0000000_16.get$arr$(507);
        this.g = new ALambdaS868S0100000_37(this, 398);
    }
}

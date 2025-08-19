package com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditorextra;

import X.C0T54;
import X.C0TD6;
import X.C0TMB;
import X.C1256504p6;
import X.C427150GiE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C759220TjZ;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC747040TBz;
import X.InterfaceC758860Tiz;
import X.InterfaceC758870Tj0;
import Y.AObjectS288S0100000_18;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.LoginManager;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS8S0220000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class TitleEditorExtraComponent extends UISlotComponent<InterfaceC758870Tj0, TitleEditorExtraScene, C759220TjZ, C1256504p6> implements InterfaceC758870Tj0, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final Lazy g;
    public final Function0<TitleEditorExtraScene> h;
    public final Function0<C759220TjZ> i;
    public final Function0<C1256504p6> j;
    public final String k;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C759220TjZ> getDefaultStates() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.k;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1256504p6> getSceneActions() {
        return this.j;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<TitleEditorExtraScene> getSceneInstance() {
        return this.h;
    }

    @Override // X.InterfaceC758870Tj0
    public final int getHeight() {
        return C427150GiE.LIZ(52.0d);
    }

    @Override // X.InterfaceC758870Tj0
    public final void X10() {
        setState(new ALambdaS902S0100000_18(this, 327));
    }

    @Override // X.InterfaceC758870Tj0
    public final boolean isVisible() {
        return getState().LIZLLL;
    }

    public final PublishData t0() {
        return ((PublishPageParams) this.c.getValue(this, l[1])).a;
    }

    public final C0TMB u0() {
        return (C0TMB) this.d.getValue(this, l[2]);
    }

    @Override // X.InterfaceC758870Tj0
    public final void yO() {
        setState(AFLambdaS375S0000000_18.get$arr$(140));
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        LiveState liveStateI01;
        super.onCreate();
        C0TMB c0tmbU0 = u0();
        if (c0tmbU0 != null && (liveStateI01 = c0tmbU0.i01()) != null) {
            liveStateI01.observe(this, new AObjectS288S0100000_18(this, 17));
        }
        ((LoginManager) this.b.getValue(this, l[0])).LIZJ(new C0TD6() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditorextra.TitleEditorExtraComponent.onCreate.2
            @Override // X.C0TD6
            public final void onLogin() {
                TitleEditorExtraComponent.this.setState(AFLambdaS375S0000000_18.get$arr$(139));
            }
        });
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TitleEditorExtraComponent.class, "loginManager", "getLoginManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/LoginManager;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TitleEditorExtraComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TitleEditorExtraComponent.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(TitleEditorExtraComponent.class, "recommendHashTagApi", "getRecommendHashTagApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/recommendhashtag/RecommendHashTagApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(TitleEditorExtraComponent.class, "atFriendApi", "getAtFriendApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/atfriend/AtFriendApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final boolean s0() {
        CreationData creationData;
        InfiniProjectData editorData;
        List<InfiniPackData> packData;
        List<InfiniClipOriginalData> originDataList;
        if (!C0T54.LJ(t0())) {
            return false;
        }
        PublishVideoTitleExperiment publishVideoTitleExperiment = PublishVideoTitleExperiment.INSTANCE;
        if (!publishVideoTitleExperiment.isEnterAlwaysShow()) {
            if (!publishVideoTitleExperiment.isEnterShowOnlyDurationMore1Min()) {
                return false;
            }
            PublishData publishDataT0 = t0();
            if (!(publishDataT0 instanceof CreationDataPublishData)) {
                return false;
            }
            CreationDataPublishData creationDataPublishData = (CreationDataPublishData) publishDataT0;
            long playDuration = 0;
            if (creationDataPublishData == null || (creationData = creationDataPublishData.getCreationData()) == null || (editorData = creationData.getEditorData()) == null || (packData = editorData.getPackData()) == null) {
                return false;
            }
            for (InfiniPackData infiniPackData : packData) {
                if (infiniPackData != null && (originDataList = infiniPackData.getOriginDataList()) != null) {
                    Iterator<T> it = originDataList.iterator();
                    while (it.hasNext()) {
                        playDuration += ((InfiniClipOriginalData) it.next()).getPlayDuration();
                    }
                }
            }
            if (playDuration < 60000) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC758870Tj0
    public final void Oq0() {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Boolean boolValueOf;
        C0TMB c0tmbU0;
        LiveState liveStateI01;
        C0TMB c0tmbU02;
        C692300Qyv c692300QyvDJ0;
        Boolean bool;
        C692300Qyv c692300QyvRf0;
        Boolean bool2;
        C680160QfL c680160QfL = this.e;
        KProperty<?>[] kPropertyArr = l;
        InterfaceC747040TBz interfaceC747040TBz = (InterfaceC747040TBz) c680160QfL.getValue(this, kPropertyArr[3]);
        if (interfaceC747040TBz != null && (c692300QyvRf0 = interfaceC747040TBz.rf0()) != null && (bool2 = (Boolean) c692300QyvRf0.getValue()) != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        InterfaceC758860Tiz interfaceC758860Tiz = (InterfaceC758860Tiz) this.f.getValue(this, kPropertyArr[4]);
        if (interfaceC758860Tiz != null && (c692300QyvDJ0 = interfaceC758860Tiz.DJ0()) != null && (bool = (Boolean) c692300QyvDJ0.getValue()) != null) {
            zBooleanValue2 = bool.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        if (C0T54.LJ(t0()) && (c0tmbU0 = u0()) != null && (liveStateI01 = c0tmbU0.i01()) != null && Intrinsics.areEqual(liveStateI01.getValue(), Boolean.FALSE) && (c0tmbU02 = u0()) != null) {
            boolValueOf = Boolean.valueOf(c0tmbU02.DM());
        } else {
            boolValueOf = null;
        }
        setState(new ALambdaS8S0220000_18(zBooleanValue, zBooleanValue2, boolValueOf, this, 2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleEditorExtraComponent(BasePublishRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, LoginManager.class);
        this.c = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0TMB.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC747040TBz.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC758860Tiz.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 234));
        this.h = new ALambdaS849S0100000_18(this, 236);
        this.i = new ALambdaS849S0100000_18(this, 233);
        this.j = new ALambdaS849S0100000_18(this, 235);
        this.k = "TitleEditorExtraComponent";
    }
}

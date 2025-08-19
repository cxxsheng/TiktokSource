package com.ss.android.ugc.aweme.shortvideo.ui.common.components.music;

import X.AbstractC2274651Dts;
import X.C0SH7;
import X.C0SRB;
import X.C0TMB;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C758940Tj7;
import X.C759820TkX;
import X.InterfaceC1882870yzK;
import X.InterfaceC722570SFw;
import X.InterfaceC729880SdL;
import X.InterfaceC748370THc;
import X.InterfaceC758950Tj8;
import Y.AObjectS287S0100000_17;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class PublishMusicComponent extends UIGroupLogicComponent<InterfaceC729880SdL> implements InterfaceC729880SdL, InterfaceC1882870yzK, InterfaceC758950Tj8 {
    public static final /* synthetic */ KProperty<Object>[] A;
    public final C680150QfK j;
    public final C680160QfL k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f12608m;
    public final C680150QfK n;
    public AbstractC2274651Dts o;
    public final int p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12609t;
    public final Lazy u;
    public CreationData v;
    public final Lazy w;
    public final String x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return this.p;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.x;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C680150QfK c680150QfK = this.f12608m;
        KProperty<?>[] kPropertyArr = A;
        C759820TkX c759820TkX = (C759820TkX) c680150QfK.getValue(this, kPropertyArr[4]);
        Object value = this.w.getValue();
        if (value != null) {
            if (c759820TkX.LJFF.contains(value)) {
                c759820TkX.LJFF.remove(value);
            }
        } else {
            c759820TkX.getClass();
        }
        ((C758940Tj7) this.l.getValue(this, kPropertyArr[3])).LIZJ(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PublishMusicComponent.class, "publishPrefMobApi", "getPublishPrefMobApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/publishprefmob/PublishPrefMobApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PublishMusicComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PublishMusicComponent.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PublishMusicComponent.class, "keyboardWatcher", "getKeyboardWatcher()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/KeyboardWatcher;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(PublishMusicComponent.class, "navigatorManager", "getNavigatorManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/NavigatorManager;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(PublishMusicComponent.class, "componentLoadConditions", "getComponentLoadConditions()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/ComponentLoadConditions;", 0);
        Reflection.property1(propertyReference1Impl6);
        A = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws UnsupportedBranchException {
        LiveState liveStateI01;
        super.onCreate();
        C680150QfK c680150QfK = this.j;
        KProperty<?>[] kPropertyArr = A;
        PublishData publishData = ((PublishPageParams) c680150QfK.getValue(this, kPropertyArr[1])).a;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                if (CreationReviewerExtKt.i(creationData)) {
                    this.v = creationData;
                    C0TMB c0tmb = (C0TMB) this.k.getValue(this, kPropertyArr[2]);
                    if (c0tmb != null && (liveStateI01 = c0tmb.i01()) != null) {
                        liveStateI01.observe(this, new AObjectS287S0100000_17(this, 40));
                    }
                    C759820TkX c759820TkX = (C759820TkX) this.f12608m.getValue(this, kPropertyArr[4]);
                    Object value = this.w.getValue();
                    if (value != null) {
                        if (!c759820TkX.LJFF.contains(value)) {
                            c759820TkX.LJFF.add(value);
                        }
                    } else {
                        c759820TkX.getClass();
                    }
                    show();
                }
                ((C758940Tj7) this.l.getValue(this, kPropertyArr[3])).LIZ(this);
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    @Override // X.InterfaceC758950Tj8
    public final void LJII(int i) {
        C0SH7 c0sh7 = (C0SH7) this.r.getValue();
        if (c0sh7 != null) {
            c0sh7.resumeMusic();
        }
        InterfaceC722570SFw interfaceC722570SFw = (InterfaceC722570SFw) this.u.getValue();
        if (interfaceC722570SFw != null) {
            interfaceC722570SFw.Y21();
        }
    }

    @Override // X.InterfaceC758950Tj8
    public final void onKeyboardShow(int i) {
        C0SH7 c0sh7 = (C0SH7) this.r.getValue();
        if (c0sh7 != null) {
            c0sh7.pauseMusic();
        }
        InterfaceC722570SFw interfaceC722570SFw = (InterfaceC722570SFw) this.u.getValue();
        if (interfaceC722570SFw != null) {
            interfaceC722570SFw.Lb0();
        }
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        CreationData creationData = this.v;
        if (creationData == null) {
            return;
        }
        this.o = childComponentsContainer;
        C2274291DtI.LIZIZ(childComponentsContainer, true, new ALambdaS901S0100000_17(creationData, 199), 1);
        AlsDSLKt.LIZIZ(childComponentsContainer, new ALambdaS240S0300000_17(creationData, this, childComponentsContainer, 27));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishMusicComponent(BasePublishRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene, diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        C680170QfM.LIZIZ(this.b, InterfaceC748370THc.class);
        this.j = C680170QfM.LIZ(this.b, PublishPageParams.class);
        this.k = C680170QfM.LIZIZ(this.b, C0TMB.class);
        this.l = C680170QfM.LIZ(this.b, C758940Tj7.class);
        this.f12608m = C680170QfM.LIZ(this.b, C759820TkX.class);
        this.n = C680170QfM.LIZ(this.b, C0SRB.class);
        this.p = R.layout.__res_0x7f0d2e35;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 229));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 223));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 225));
        this.f12609t = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 226));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 224));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 228));
        this.x = "PublishMusicComponent";
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 227));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 230));
    }
}

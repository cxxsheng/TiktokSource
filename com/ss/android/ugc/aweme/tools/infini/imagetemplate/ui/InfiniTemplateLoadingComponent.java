package com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui;

import X.AbstractC2274651Dts;
import X.C0U7G;
import X.C1368140lb7;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC731710SgI;
import X.InterfaceC740260Su5;
import Y.AObjectS289S0100000_29;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.imgtemplate.FakeProgress;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.template.ToolsProcessTemplateHideLoadingWhenSwitch;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS37S0010000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.Job;

/* loaded from: classes24.dex */
public final class InfiniTemplateLoadingComponent extends UIStateComponent<InterfaceC740260Su5, C1368140lb7, Object> implements InterfaceC740260Su5, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final int a;
    public final AbstractC2274651Dts b;
    public final ObjectContainer c;
    public final Function0<Object> d;
    public final String e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680160QfL h;
    public boolean i;
    public final C694510R5y<TaskStatus> j;
    public final FakeProgress k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f13405m;
    public final AObjectS289S0100000_29 n;
    public final AObjectS289S0100000_29 o;
    public final AObjectS289S0100000_29 p;
    public final AObjectS289S0100000_29 q;
    public final Lazy r;
    public final Function0<C1368140lb7> s;

    /* renamed from: t, reason: collision with root package name */
    public long f13406t;

    @Override // X.InterfaceC740260Su5
    public final C694510R5y<TaskStatus> eO() {
        return this.j;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1368140lb7> getDefaultStates() {
        return this.s;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f13405m;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<Object> getSceneActions() {
        return this.d;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.h.getValue(this, u[2]);
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.f.getValue(this, u[0]);
    }

    public final InfiniTemplateLoadingScene s0() {
        return (InfiniTemplateLoadingScene) this.r.getValue();
    }

    @Override // X.InterfaceC740260Su5
    public final int getProgress() {
        Integer num = (Integer) getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateLoadingComponent.getProgress.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1368140lb7) obj).LIZIZ;
            }
        }).getValue();
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final void z0() {
        if (this.i) {
            return;
        }
        this.k.LIZIZ();
        show();
        x0();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniTemplateLoadingComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniTemplateLoadingComponent.class, "imageTemplateApi", "getImageTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniTemplateLoadingComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.j.observe(this, this.o);
        ik().YR0().observe(this, this.p);
        ik().Ec().observe(this, this.q);
        if (this.n != null && this.c.LIZLLL(C0U7G.class)) {
            whenReadyOrThrowInternal(this.c, C0U7G.class, new ALambdaS913S0100000_29(this, 925));
        }
    }

    public final void show() {
        if (!this.b.isAdded(s0())) {
            this.b.add(this.a, s0(), this.e);
        } else if (!this.b.isShowing(s0())) {
            this.b.show(s0());
        }
        this.i = true;
        setState(new ALambdaS37S0010000_29(true, 22));
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        t0();
        this.j.LIZ(this.o);
        ik().YR0().LIZ(this.p);
        ik().Ec().removeObserver(this.q);
        if (this.n != null && this.c.LIZLLL(C0U7G.class)) {
            whenReadyOrThrowInternal(this.c, C0U7G.class, new ALambdaS913S0100000_29(this, 926));
        }
    }

    public final void t0() {
        if (!this.i) {
            return;
        }
        FakeProgress fakeProgress = this.k;
        fakeProgress.LJI = true;
        Job job = fakeProgress.LJFF;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        fakeProgress.LJII = null;
        fakeProgress.LIZLLL = 0.2f;
        fakeProgress.LJ = 0L;
        if (this.b.isAdded(s0())) {
            this.i = false;
            setState(new ALambdaS37S0010000_29(false, 22));
            this.b.hide(s0());
        }
        u0(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x0() {
        /*
            r8 = this;
            long r0 = java.lang.System.currentTimeMillis()
            r8.f13406t = r0
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r8.ik()
            X.0SwN r0 = r0.r5()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r7 = r0.getData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r7.getEditPageEffectData()
            r5 = 1
            if (r0 == 0) goto Lec
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r0.getSlideGenericTemplateModel()
            if (r0 == 0) goto Lec
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto Lec
            boolean r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(r0)
            if (r0 != r5) goto Lec
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r7.getEditPageEffectData()
            r4 = 0
            if (r0 == 0) goto L108
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r0.getSlideGenericTemplateModel()
            if (r0 == 0) goto L108
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto L108
            com.ss.android.ugc.aweme.sticker.template.GenericTemplate r6 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.toGenericTemplate(r0)
        L42:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r7.getEditPageEffectData()
            if (r0 == 0) goto L93
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r3 = r0.getSlideGenericTemplateModel()
            if (r3 == 0) goto L93
            java.lang.String r0 = r3.getCategoryName()
            if (r0 == 0) goto L5a
            int r0 = r0.length()
            if (r0 != 0) goto L93
        L5a:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            r0.LJJJLZIJ()
            com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService r0 = com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService.LIZ
            com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData r0 = r0.LJJIJ(r4)
            if (r6 == 0) goto L106
            if (r0 == 0) goto L106
            java.util.List r0 = r0.getCategories()
            if (r0 == 0) goto L106
            java.util.Iterator r2 = r0.iterator()
        L75:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L104
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory r0 = (com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory) r0
            boolean r0 = r0.is_default()
            if (r0 == 0) goto L75
        L88:
            com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory r1 = (com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory) r1
            if (r1 == 0) goto L106
            java.lang.String r0 = r1.getName()
        L90:
            r3.setCategoryName(r0)
        L93:
            if (r6 == 0) goto Lec
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r3 = r8.getCreationData()
            if (r3 == 0) goto Lec
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r6.getGenericTemplateModel()
            if (r0 == 0) goto L102
            java.lang.String r2 = r0.getTemplate_id()
        La5:
            X.0QfL r1 = r8.g
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateLoadingComponent.u
            r0 = r0[r5]
            java.lang.Object r0 = r1.getValue(r8, r0)
            X.0SgI r0 = (X.InterfaceC731710SgI) r0
            if (r0 == 0) goto Lef
            boolean r0 = r0.U()
            if (r0 != r5) goto Lef
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r7.getEditPageEffectData()
            if (r0 == 0) goto Led
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r0.getSlideGenericTemplateModel()
            if (r0 == 0) goto Led
            java.lang.String r0 = r0.getLastSelectCategoryName()
        Lc9:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto Lef
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r7.getEditPageEffectData()
            if (r0 == 0) goto L100
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r0.getSlideGenericTemplateModel()
            if (r0 == 0) goto L100
            java.lang.String r1 = r0.getLastSelectCategoryName()
        Ldf:
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r6.getGenericTemplateModel()
            if (r0 == 0) goto Le9
            java.lang.String r4 = r0.getTitle()
        Le9:
            com.ss.android.ugc.aweme.note.NoteMobUtils.LJJJLZIJ(r3, r2, r1, r4)
        Lec:
            return
        Led:
            r0 = r4
            goto Lc9
        Lef:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r7.getEditPageEffectData()
            if (r0 == 0) goto L100
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r0.getSlideGenericTemplateModel()
            if (r0 == 0) goto L100
            java.lang.String r1 = r0.getCategoryName()
            goto Ldf
        L100:
            r1 = r4
            goto Ldf
        L102:
            r2 = r4
            goto La5
        L104:
            r1 = r4
            goto L88
        L106:
            r0 = r4
            goto L90
        L108:
            r6 = r4
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateLoadingComponent.x0():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u0(boolean r15) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateLoadingComponent.u0(boolean):void");
    }

    @Override // X.InterfaceC740260Su5
    public final void TD0(final float f, final float f2) {
        final float f3 = 1.0f;
        setState(new Function1<C1368140lb7, C1368140lb7>() { // from class: com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateLoadingComponent$scaleLoading$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C1368140lb7 invoke(C1368140lb7 c1368140lb7) {
                C1368140lb7 setState = c1368140lb7;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return C1368140lb7.LIZ(setState, false, null, null, new Triple(Float.valueOf(f3), Float.valueOf(f), Float.valueOf(f2)), 7);
            }
        });
    }

    public InfiniTemplateLoadingComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, Function0 sceneActions) {
        AObjectS289S0100000_29 aObjectS289S0100000_29;
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(sceneActions, "sceneActions");
        this.a = R.id.e2g;
        this.b = parentScene;
        this.c = diContainer;
        this.d = sceneActions;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIStateComponent#");
        sb.append(InfiniTemplateLoadingComponent.class.getName());
        sb.append('#');
        sb.append(UUID.randomUUID());
        this.e = StringBuilderCache.release(sb);
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC731710SgI.class);
        this.h = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.j = new C694510R5y<>();
        this.k = new FakeProgress(new ALambdaS913S0100000_29(this, 924));
        this.f13405m = "InfiniTemplateLoadingComponent";
        if (((Boolean) ToolsProcessTemplateHideLoadingWhenSwitch.LIZ.getValue()).booleanValue()) {
            aObjectS289S0100000_29 = new AObjectS289S0100000_29(this, 57);
        } else {
            aObjectS289S0100000_29 = null;
        }
        this.n = aObjectS289S0100000_29;
        this.o = new AObjectS289S0100000_29(this, 58);
        this.p = new AObjectS289S0100000_29(this, 56);
        this.q = new AObjectS289S0100000_29(this, 55);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1002));
        this.s = AFLambdaS327S0000000_29.get$arr$(691);
    }
}

package com.ss.android.ugc.aweme.tools.infini.slotedit;

import X.C0QZS;
import X.C0SM6;
import X.C0UCE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C769110TzW;
import X.InterfaceC419010GOi;
import X.InterfaceC429780GmT;
import X.InterfaceC771270U7e;
import Y.AObjectS288S0100000_18;
import Y.AObserverS248S0100000_18;
import android.app.Activity;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutApi;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class CutItemFunction implements C0QZS {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13458m;
    public final Activity a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public C769110TzW h;
    public final C680160QfL i;
    public final C680150QfK j;
    public final AObserverS248S0100000_18 k;
    public final AObjectS288S0100000_18 l;

    @Override // X.C0QZS
    public final void onPageResume() {
    }

    @Override // X.C0QZS
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.C0QZS
    public final int ud0() {
        return R.drawable.__res_0x7f080675;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final C0UCE LIZ() {
        return (C0UCE) this.i.getValue(this, f13458m[6]);
    }

    public final InfiniWindowsPreviewApi LIZIZ() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, f13458m[1]);
    }

    @Override // X.C0QZS
    public final String RJ0() {
        String string = this.a.getString(R.string.__res_0x7f112a4f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.C0QZS
    public final void onCreate() {
        Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(GenericTemplateCutApi.class, new ALambdaS902S0100000_18(this, 763));
    }

    @Override // X.C0QZS
    public final void onDestroy() {
        Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(GenericTemplateCutApi.class, new ALambdaS902S0100000_18(this, 764));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CutItemFunction.class, "activityEventDispatchApi", "getActivityEventDispatchApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CutItemFunction.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CutItemFunction.class, "templateCoreApi", "getTemplateCoreApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/logic/GenericTemplateCoreApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CutItemFunction.class, "genericTemplateCutApi", "getGenericTemplateCutApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplatecut/panel/GenericTemplateCutApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CutItemFunction.class, "infiniMusicBeatLogicApi", "getInfiniMusicBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(CutItemFunction.class, "genericTemplateCoreApi", "getGenericTemplateCoreApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/logic/GenericTemplateCoreApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(CutItemFunction.class, "slotEditApi", "getSlotEditApi()Lcom/ss/android/ugc/aweme/tools/infini/slotedit/SlotEditApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(CutItemFunction.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl8);
        f13458m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    public CutItemFunction(Activity activity, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = activity;
        this.b = diContainer;
        C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC771270U7e.class);
        this.e = C680170QfM.LIZIZ(diContainer, GenericTemplateCutApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0SM6.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC771270U7e.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0UCE.class);
        this.j = C680170QfM.LIZ(diContainer, CreationData.class);
        this.k = new AObserverS248S0100000_18(this, 10);
        this.l = new AObjectS288S0100000_18(this, 141);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02d9  */
    @Override // X.C0QZS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Lr(java.util.List<X.C769110TzW> r33, X.C769110TzW r34) {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.slotedit.CutItemFunction.Lr(java.util.List, X.0TzW):void");
    }
}

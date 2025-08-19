package com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.player;

import X.C1897580zN3;
import X.C1898160zNz;
import X.C1898170zO0;
import X.C2274291DtI;
import X.C305410BrM;
import X.C680150QfK;
import X.C680170QfM;
import X.C706770RhA;
import X.C730500SeL;
import X.InterfaceC1897670zNC;
import X.InterfaceC680210QfQ;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.VideoChapterManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class ChapterPlayerContainerUIComponent extends UISlotComponent<InterfaceC1897670zNC, ChapterPlayerContainerScene, C1898170zO0, C1898160zNz> implements InterfaceC1897670zNC, InterfaceC680210QfQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f12429m;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final int c;
    public final int d;
    public final int e;
    public final long f;
    public final int g;
    public final float h;
    public final boolean i;
    public final boolean j;
    public final Function0<C1898170zO0> k;
    public final Function0<C1898160zNz> l;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1898170zO0> getDefaultStates() {
        return this.k;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1898160zNz> getSceneActions() {
        return this.l;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<ChapterPlayerContainerScene> getSceneInstance() {
        return AFLambdaS335S0000000_37.get$arr$(664);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChapterPlayerContainerUIComponent.class, "chapterEditData", "getChapterEditData()Lcom/ss/android/ugc/aweme/shortvideo/chapter/IChapterEditData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChapterPlayerContainerUIComponent.class, "chapterManager", "getChapterManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterManager;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ChapterPlayerContainerUIComponent.class, "videoContext", "getVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoEditChapterContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        f12429m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC1897670zNC
    public final void dM0(Boolean bool) {
        postState(new ALambdaS921S0100000_37(bool, 498));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChapterPlayerContainerUIComponent(C730500SeL parentScene, ObjectContainer diContainer) {
        boolean z;
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, IChapterEditData.class);
        this.b = C680170QfM.LIZ(diContainer, VideoChapterManager.class);
        C680170QfM.LIZ(diContainer, C1897580zN3.class);
        int screenWidth = UIUtils.getScreenWidth(C2274291DtI.LJ(this));
        this.c = screenWidth;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 272, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 218, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.f = 250L;
        int iLIZIZ = (C305410BrM.LIZIZ(C2274291DtI.LJ(this)) - iRoundToInt) - C706770RhA.LJIILIIL(C2274291DtI.LJ(this));
        this.g = iLIZIZ;
        float f = screenWidth / iLIZIZ;
        KProperty<?>[] kPropertyArr = f12429m;
        float fVideoWidth = ((IChapterEditData) c680150QfKLIZ.getValue(this, kPropertyArr[0])).videoWidth() / ((IChapterEditData) c680150QfKLIZ.getValue(this, kPropertyArr[0])).videoHeight();
        this.h = fVideoWidth;
        if (fVideoWidth < f) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        this.j = fVideoWidth > 1.0f;
        this.k = new ALambdaS868S0100000_37(this, 421);
        this.l = AFLambdaS335S0000000_37.get$arr$(663);
    }
}

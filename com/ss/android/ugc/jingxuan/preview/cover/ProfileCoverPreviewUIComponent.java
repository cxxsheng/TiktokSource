package com.ss.android.ugc.jingxuan.preview.cover;

import X.C0QU3;
import X.C1F9A;
import X.C21290318Di;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public final class ProfileCoverPreviewUIComponent extends UISlotComponent<C0QU3, ProfileCoverPreviewScene, C21290318Di, C1F9A> implements C0QU3, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680150QfK d;
    public final Function0<C21290318Di> e;
    public final Function0<C1F9A> f;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C21290318Di> getDefaultStates() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1F9A> getSceneActions() {
        return this.f;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<ProfileCoverPreviewScene> getSceneInstance() {
        return AFLambdaS344S0000000_46.get$arr$(573);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ProfileCoverPreviewUIComponent.class, "coverEditData", "getCoverEditData()Lcom/ss/android/ugc/aweme/shortvideo/newcover/InfiniCoverEditData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ProfileCoverPreviewUIComponent.class, "reeditData", "getReeditData()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/reeditmedia/ReeditData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ProfileCoverPreviewUIComponent.class, "isVertical", "isVertical()Z", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileCoverPreviewUIComponent(CoverPreviewRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniCoverEditData.class);
        this.c = C680170QfM.LIZIZ(diContainer, ReeditData.class);
        this.d = C680170QfM.LIZ(diContainer, Boolean.class);
        this.e = new ALambdaS881S0100000_50(this, 435);
        this.f = AFLambdaS348S0000000_50.get$arr$(693);
    }
}

package com.ss.android.ugc.jingxuan.preview.cover;

import X.C0QU2;
import X.C1F99;
import X.C21360618bp;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public final class FeedCoverPreviewUIComponent extends UISlotComponent<C0QU2, FeedCoverPreviewScene, C21360618bp, C1F99> implements C0QU2, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680150QfK d;
    public final Function0<C21360618bp> e;
    public final Function0<C1F99> f;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C21360618bp> getDefaultStates() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1F99> getSceneActions() {
        return this.f;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<FeedCoverPreviewScene> getSceneInstance() {
        return new ALambdaS877S0100000_46(this, 1031);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FeedCoverPreviewUIComponent.class, "coverEditData", "getCoverEditData()Lcom/ss/android/ugc/aweme/shortvideo/newcover/InfiniCoverEditData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FeedCoverPreviewUIComponent.class, "reeditData", "getReeditData()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/reeditmedia/ReeditData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FeedCoverPreviewUIComponent.class, "isVertical", "isVertical()Z", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedCoverPreviewUIComponent(CoverPreviewRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniCoverEditData.class);
        this.c = C680170QfM.LIZIZ(diContainer, ReeditData.class);
        this.d = C680170QfM.LIZ(diContainer, Boolean.class);
        this.e = new ALambdaS881S0100000_50(this, 434);
        this.f = AFLambdaS348S0000000_50.get$arr$(692);
    }
}

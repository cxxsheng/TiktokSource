package com.ss.android.ugc.aweme.ecommerce.album.component;

import com.bytedance.scene.navigation.NavigationScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public /* synthetic */ class ECommerceMediaImportLogicComponent$showMediaChoose$1 extends AdaptedFunctionReference implements Function0<Unit> {
    public final /* synthetic */ NavigationScene $navigationScene;
    public final /* synthetic */ boolean $show;
    public final /* synthetic */ boolean $supportPhotoOnly;
    public final /* synthetic */ ECommerceMediaImportLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECommerceMediaImportLogicComponent$showMediaChoose$1(boolean z, NavigationScene navigationScene, ECommerceMediaImportLogicComponent eCommerceMediaImportLogicComponent, boolean z2) {
        super(0, Intrinsics.Kotlin.class, "onPermissionsGranted", "showMediaChoose$onPermissionsGranted(ZLcom/bytedance/scene/navigation/NavigationScene;Lcom/ss/android/ugc/aweme/ecommerce/album/component/ECommerceMediaImportLogicComponent;Z)Ljava/lang/Object;", 8);
        this.$show = z;
        this.$navigationScene = navigationScene;
        this.this$0 = eCommerceMediaImportLogicComponent;
        this.$supportPhotoOnly = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ECommerceMediaImportLogicComponent.s0(this.$show, this.$navigationScene, this.this$0, this.$supportPhotoOnly);
    }
}

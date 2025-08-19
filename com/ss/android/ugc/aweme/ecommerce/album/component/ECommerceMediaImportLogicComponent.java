package com.ss.android.ugc.aweme.ecommerce.album.component;

import X.AbstractC2274651Dts;
import X.C0GY5;
import X.C0M93;
import X.C0M99;
import X.C0MB3;
import X.C0QLQ;
import X.C2268861DkX;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.C681490QhU;
import X.C683630Qkw;
import X.C692300Qyv;
import X.C703150RbK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC682950Qjq;
import X.InterfaceC689590QuY;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ecommerce.album.scene.ECommerceMediaImportScene;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceMobHelper;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceTrackData;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ECommerceMediaImportLogicComponent extends LogicComponent<InterfaceC682950Qjq> implements InterfaceC682950Qjq, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680150QfK d;
    public C0QLQ e;
    public final C692300Qyv<Boolean> f;
    public final C692300Qyv<Boolean> g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC682950Qjq
    public final C692300Qyv BU0() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final FragmentActivity getActivity() {
        return (FragmentActivity) this.c.getValue(this, h[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ECommerceMediaImportLogicComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ECommerceMediaImportLogicComponent.class, "ecommerceTrackData", "getEcommerceTrackData()Lcom/ss/android/ugc/aweme/ecommerce/util/ECommerceTrackData;", 0);
        Reflection.property1(propertyReference1Impl2);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC682950Qjq
    public final void K61(boolean z) {
        NavigationScene navigationSceneLIZ = C0GY5.LIZ(this.a);
        if (navigationSceneLIZ == null) {
            return;
        }
        Object objLJII = this.b.LJII(null, C681490QhU.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        boolean z2 = !((C681490QhU) objLJII).LIZ;
        FragmentActivity context = getActivity();
        Intrinsics.checkNotNullParameter(context, "context");
        List<String> listLJIJJLI = CreativePermissionManager.LJIJJLI(context, 6, true, z2);
        if (Build.VERSION.SDK_INT >= 34 && TargetSdkAdaptKt.needAdaptToTarget33() && !listLJIJJLI.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
            s0(z, navigationSceneLIZ, this, z2);
        } else if (true ^ listLJIJJLI.isEmpty()) {
            C683630Qkw.LIZLLL(getActivity(), z2, listLJIJJLI, new ECommerceMediaImportLogicComponent$showMediaChoose$1(z, navigationSceneLIZ, this, z2), new ALambdaS847S0100000_16(this, 258));
        } else {
            s0(z, navigationSceneLIZ, this, z2);
        }
    }

    public ECommerceMediaImportLogicComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.d = C680170QfM.LIZ(diContainer, ECommerceTrackData.class);
        Boolean bool = Boolean.FALSE;
        this.f = new C692300Qyv<>(bool);
        this.g = new C692300Qyv<>(bool);
    }

    public static final void s0(boolean z, NavigationScene navigationScene, final ECommerceMediaImportLogicComponent eCommerceMediaImportLogicComponent, final boolean z2) {
        final String str;
        if (z) {
            if (!C703150RbK.LIZIZ(navigationScene, ECommerceMediaImportScene.class)) {
                eCommerceMediaImportLogicComponent.f.LJFF(Boolean.TRUE);
                String tag = ((InterfaceC689590QuY) eCommerceMediaImportLogicComponent.b.LJII(null, InterfaceC689590QuY.class)).P1();
                Intrinsics.checkNotNullParameter(tag, "tag");
                if (tag.equals(C2274291DtI.LJFF(eCommerceMediaImportLogicComponent).getString(R.string.__res_0x7f11742a))) {
                    str = UGCMonitor.TYPE_VIDEO;
                } else if (tag.equals(C2274291DtI.LJFF(eCommerceMediaImportLogicComponent).getString(R.string.__res_0x7f117445))) {
                    str = UGCMonitor.TYPE_PHOTO;
                } else {
                    str = "";
                }
                ECommerceMobHelper.LJII((ECommerceTrackData) eCommerceMediaImportLogicComponent.d.getValue(eCommerceMediaImportLogicComponent, h[1]), str);
                ECommerceMediaImportScene eCommerceMediaImportScene = new ECommerceMediaImportScene(new ALambdaS900S0100000_16(eCommerceMediaImportLogicComponent, 239), new ALambdaS847S0100000_16(eCommerceMediaImportLogicComponent, 259), new Function1<C0MB3, Unit>() { // from class: com.ss.android.ugc.aweme.ecommerce.album.component.ECommerceMediaImportLogicComponent$showMediaChoose$onPermissionsGranted$mediaImportScene$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C0MB3 c0mb3) throws Resources.NotFoundException {
                        boolean booleanExtra;
                        Intent intent;
                        C0MB3 it = c0mb3;
                        Intrinsics.checkNotNullParameter(it, "it");
                        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(9, this.this$0.getActivity().getIntent().getIntExtra("params.shooting.pick.image.count", 9));
                        int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(9, this.this$0.getActivity().getIntent().getIntExtra("params.shooting.pick.video.count", 9));
                        int iCoerceAtMost3 = RangesKt___RangesKt.coerceAtMost(9, this.this$0.getActivity().getIntent().getIntExtra("ecommerce_media_max_count", iCoerceAtMost));
                        FragmentActivity activity = this.this$0.getActivity();
                        if (activity != null && (intent = activity.getIntent()) != null) {
                            booleanExtra = intent.getBooleanExtra("is_from_comment_scene", false);
                        } else {
                            booleanExtra = false;
                        }
                        if (z2) {
                            List<? extends C0M99> listListOf = CollectionsKt__CollectionsJVMKt.listOf(C0M93.LIZIZ());
                            it.getClass();
                            Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
                            it.LIZLLL = listListOf;
                            it.LJ = 0;
                            String string = this.this$0.getActivity().getResources().getString(R.string.__res_0x7f118214);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            it.LJFF = string;
                        }
                        it.LIZ = iCoerceAtMost;
                        it.LIZIZ = iCoerceAtMost2;
                        it.LIZJ = iCoerceAtMost3;
                        it.LJI = booleanExtra;
                        ECommerceMediaImportLogicComponent eCommerceMediaImportLogicComponent2 = this.this$0;
                        it.LJII = (ECommerceTrackData) eCommerceMediaImportLogicComponent2.d.getValue(eCommerceMediaImportLogicComponent2, ECommerceMediaImportLogicComponent.h[1]);
                        String str2 = str;
                        Intrinsics.checkNotNullParameter(str2, "<set-?>");
                        it.LJIIIIZZ = str2;
                        return Unit.INSTANCE;
                    }
                });
                C2268861DkX c2268861DkX = new C2268861DkX();
                c2268861DkX.LIZ = false;
                c2268861DkX.LIZJ = eCommerceMediaImportScene.f;
                navigationScene.LLLILZLLLI(eCommerceMediaImportScene, c2268861DkX.LIZ());
                return;
            }
            return;
        }
        if (!C703150RbK.LIZIZ(navigationScene, ECommerceMediaImportScene.class)) {
            return;
        }
        eCommerceMediaImportLogicComponent.f.LJFF(Boolean.FALSE);
        navigationScene.onBackPressed();
    }
}

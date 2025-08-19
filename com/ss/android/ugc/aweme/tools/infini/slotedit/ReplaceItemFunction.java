package com.ss.android.ugc.aweme.tools.infini.slotedit;

import X.AbstractC422060Ga1;
import X.C0QZS;
import X.C0SM6;
import X.C0UCE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C769110TzW;
import X.InterfaceC419010GOi;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC771270U7e;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutApi;
import com.ss.android.ugc.aweme.tools.infini.memories.MemoriesEditMob;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class ReplaceItemFunction implements C0QZS {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13459m;
    public final Activity a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680160QfL i;
    public C769110TzW j;
    public boolean k;
    public final Lazy l;

    @Override // X.C0QZS
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.C0QZS
    public final int ud0() {
        return R.drawable.__res_0x7f080693;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final CreationData LIZ() {
        return (CreationData) this.e.getValue(this, f13459m[2]);
    }

    public final C0UCE LIZIZ() {
        return (C0UCE) this.i.getValue(this, f13459m[6]);
    }

    public final InfiniWindowsPreviewApi LIZJ() {
        return (InfiniWindowsPreviewApi) this.h.getValue(this, f13459m[5]);
    }

    @Override // X.C0QZS
    public final String RJ0() {
        String string = this.a.getString(R.string.__res_0x7f112a50);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.C0QZS
    public final void onCreate() {
        ((InterfaceC429780GmT) this.c.getValue(this, f13459m[0])).h80().LIZIZ((InterfaceC429660GmH) this.l.getValue());
    }

    @Override // X.C0QZS
    public final void onDestroy() {
        ((InterfaceC429780GmT) this.c.getValue(this, f13459m[0])).h80().LIZJ((InterfaceC429660GmH) this.l.getValue());
    }

    @Override // X.C0QZS
    public final void onPageResume() {
        if (this.k) {
            MemoriesEditMob.LIZIZ(LIZ(), this.a);
        }
        this.k = false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ReplaceItemFunction.class, "activityEventDispatchApi", "getActivityEventDispatchApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ReplaceItemFunction.class, "templateCoreApi", "getTemplateCoreApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/logic/GenericTemplateCoreApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ReplaceItemFunction.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ReplaceItemFunction.class, "infiniMusicBeatLogicApi", "getInfiniMusicBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ReplaceItemFunction.class, "genericTemplateCutApi", "getGenericTemplateCutApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplatecut/panel/GenericTemplateCutApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ReplaceItemFunction.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ReplaceItemFunction.class, "slotEditApi", "getSlotEditApi()Lcom/ss/android/ugc/aweme/tools/infini/slotedit/SlotEditApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        f13459m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // X.C0QZS
    public final void Lr(List<C769110TzW> materialList, final C769110TzW slotEditItemData) {
        Intrinsics.checkNotNullParameter(materialList, "materialList");
        Intrinsics.checkNotNullParameter(slotEditItemData, "slotEditItemData");
        Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC771270U7e.class, new ALambdaS902S0100000_18(this, 766));
        this.k = true;
        this.j = slotEditItemData;
        final Activity activity = this.a;
        final CreationData creationDataLIZ = LIZ();
        new AbstractC422060Ga1(activity, creationDataLIZ, slotEditItemData) { // from class: X.0GiC
            public final Activity LIZ;
            public final CreationData LIZIZ;
            public final C769110TzW LIZJ;
            public final PixelRequireMaterial LIZLLL;

            @Override // X.AbstractC422060Ga1
            public final void LIZ() {
                C681840Qi3 c681840Qi3 = new C681840Qi3(61);
                c681840Qi3.LIZJ = C0TMK.LIZIZ(this.LIZIZ);
                String creationId = this.LIZIZ.getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = C500380Jd3.LIZ();
                }
                c681840Qi3.LIZIZ = creationId;
                c681840Qi3.LJ(3);
                c681840Qi3.LJIIL("请选择替换素材");
                c681840Qi3.LJFF(1, 1);
                c681840Qi3.LJII(PageSessionHandleDelay.DEFAULT, -1L);
                C769110TzW c769110TzW = this.LIZJ;
                if (c769110TzW != null) {
                    long j = c769110TzW.LIZIZ;
                    if (j != -1) {
                        c681840Qi3.LIZ.putLong("Key_slot_duration", j);
                    }
                }
                c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_REPEAT);
                PixelRequireMaterial pixelRequireMaterial = this.LIZLLL;
                if (pixelRequireMaterial != null) {
                    c681840Qi3.LIZ.putParcelable("key_pixel_plastic_material", pixelRequireMaterial);
                    if (!C672880QKt.LIZ(pixelRequireMaterial)) {
                        c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_MULTI_PHOTO);
                    }
                }
                InterfaceC515450K3g interfaceC515450K3gLJJLIIIIJ = C2268221DjV.LIZ().LJJLIIIIJ();
                Activity activity2 = this.LIZ;
                Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
                FragmentBundleDataDelegateKt.put(bundleLIZLLL, "extra_perf_pre_page", "video_edit_page");
                interfaceC515450K3gLJJLIIIIJ.startChooseMediaActivityForResult(activity2, bundleLIZLLL, 10106);
            }

            {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(creationDataLIZ, "creationData");
                this.LIZ = activity;
                this.LIZIZ = creationDataLIZ;
                this.LIZJ = slotEditItemData;
                this.LIZLLL = null;
            }
        }.LIZ();
    }

    public ReplaceItemFunction(Activity activity, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = activity;
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC771270U7e.class);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0SM6.class);
        this.g = C680170QfM.LIZIZ(diContainer, GenericTemplateCutApi.class);
        this.h = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.i = C680170QfM.LIZIZ(diContainer, C0UCE.class);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 767));
    }
}

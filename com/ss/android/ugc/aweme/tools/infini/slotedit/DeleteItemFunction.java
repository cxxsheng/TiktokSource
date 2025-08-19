package com.ss.android.ugc.aweme.tools.infini.slotedit;

import X.C0QZS;
import X.C0SM6;
import X.C0UAZ;
import X.C0UCE;
import X.C0UD0;
import X.C1DRD;
import X.C2402101Itx;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C769110TzW;
import X.InterfaceC683340QkT;
import X.InterfaceC771270U7e;
import Y.ACListenerS545S0100000_18;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.ToolThemeVideoSupportTemplate;
import com.ss.android.ugc.aweme.tools.infini.memories.MemoriesEditMob;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class DeleteItemFunction implements C0QZS {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final Activity a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680150QfK h;
    public View i;

    @Override // X.C0QZS
    public final void onCreate() {
    }

    @Override // X.C0QZS
    public final void onDestroy() {
        this.i = null;
    }

    @Override // X.C0QZS
    public final void onPageResume() {
    }

    @Override // X.C0QZS
    public final int ud0() {
        return R.drawable.__res_0x7f08069c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final CreationData LIZ() {
        return (CreationData) this.h.getValue(this, j[5]);
    }

    public final InterfaceC771270U7e LIZIZ() {
        return (InterfaceC771270U7e) this.e.getValue(this, j[2]);
    }

    public final C0SM6 LIZJ() {
        return (C0SM6) this.d.getValue(this, j[1]);
    }

    public final C0UCE LIZLLL() {
        return (C0UCE) this.g.getValue(this, j[4]);
    }

    public final InfiniWindowsPreviewApi LJ() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, j[0]);
    }

    @Override // X.C0QZS
    public final String RJ0() {
        String string = this.a.getString(R.string.__res_0x7f112a43);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DeleteItemFunction.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DeleteItemFunction.class, "infiniMusicBeatLogicApi", "getInfiniMusicBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(DeleteItemFunction.class, "genericTemplateCoreApi", "getGenericTemplateCoreApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/logic/GenericTemplateCoreApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(DeleteItemFunction.class, "oneClickFilmSlideApi", "getOneClickFilmSlideApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/slide/OneClickFilmSlideApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(DeleteItemFunction.class, "slotEditApi", "getSlotEditApi()Lcom/ss/android/ugc/aweme/tools/infini/slotedit/SlotEditApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(DeleteItemFunction.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl6);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.C0QZS
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.i = view;
    }

    public DeleteItemFunction(Activity activity, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = activity;
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, C0SM6.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC771270U7e.class);
        this.f = C680170QfM.LIZIZ(diContainer, C0UD0.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0UCE.class);
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
    }

    @Override // X.C0QZS
    public final void Lr(List<C769110TzW> materialList, final C769110TzW slotEditItemData) {
        String template_id;
        boolean z;
        InterfaceC771270U7e interfaceC771270U7eLIZIZ;
        CKGenericTemplateModel cKGenericTemplateModelO91;
        CKGenericTemplateModel cKGenericTemplateModelO912;
        Intrinsics.checkNotNullParameter(materialList, "materialList");
        Intrinsics.checkNotNullParameter(slotEditItemData, "slotEditItemData");
        final ArrayList arrayList = (ArrayList) materialList;
        boolean z2 = true;
        if (arrayList.size() <= 1) {
            InterfaceC683340QkT interfaceC683340QkTLIZIZ = CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112332, this.a);
            if (interfaceC683340QkTLIZIZ != null) {
                interfaceC683340QkTLIZIZ.show();
                return;
            }
            return;
        }
        CreationData creationDataLIZ = LIZ();
        Activity activity = this.a;
        InterfaceC771270U7e interfaceC771270U7eLIZIZ2 = LIZIZ();
        String template_id2 = null;
        if (interfaceC771270U7eLIZIZ2 != null && (cKGenericTemplateModelO912 = interfaceC771270U7eLIZIZ2.O91()) != null) {
            template_id = cKGenericTemplateModelO912.getTemplate_id();
        } else {
            template_id = null;
        }
        C0SM6 c0sm6LIZJ = LIZJ();
        if (c0sm6LIZJ != null && c0sm6LIZJ.Th()) {
            z = true;
        } else {
            z = false;
        }
        MemoriesEditMob.LJIIIZ(creationDataLIZ, activity, z, template_id);
        CreationData creationDataLIZ2 = LIZ();
        Activity activity2 = this.a;
        InterfaceC771270U7e interfaceC771270U7eLIZIZ3 = LIZIZ();
        if (interfaceC771270U7eLIZIZ3 != null && (cKGenericTemplateModelO91 = interfaceC771270U7eLIZIZ3.O91()) != null) {
            template_id2 = cKGenericTemplateModelO91.getTemplate_id();
        }
        C0SM6 c0sm6LIZJ2 = LIZJ();
        if (c0sm6LIZJ2 == null || !c0sm6LIZJ2.Th()) {
            z2 = false;
        }
        MemoriesEditMob.LJIIJJI(creationDataLIZ2, activity2, z2, template_id2);
        Activity activity3 = this.a;
        C1DRD c1drd = new C1DRD();
        if (ToolThemeVideoSupportTemplate.LIZJ() && (interfaceC771270U7eLIZIZ = LIZIZ()) != null && interfaceC771270U7eLIZIZ.O91() != null) {
            c1drd.LIZ.LIZIZ = this.a.getString(R.string.__res_0x7f118466);
            c1drd.LIZ.LIZ = this.a.getString(R.string.__res_0x7f118465);
        } else {
            c1drd.LIZ.LIZ = this.a.getString(R.string.__res_0x7f118464);
        }
        c1drd.LIZ(this.a.getString(R.string.__res_0x7f110665), new ACListenerS545S0100000_18(this, 20));
        c1drd.LIZIZ(this.a.getString(R.string.__res_0x7f115dea), new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.tools.infini.slotedit.DeleteItemFunction$onClickFunction$1$2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                C0UCE c0uceLIZLLL;
                String template_id3;
                boolean z3;
                C0SM6 c0sm6LIZJ3;
                C0SM6 c0sm6LIZJ4;
                CKGenericTemplateModel cKGenericTemplateModelO913;
                String str;
                View view;
                if (arrayList.size() <= 2 && (view = this.i) != null) {
                    view.setAlpha(0.7f);
                }
                if (ToolThemeVideoSupportTemplate.LIZJ()) {
                    DeleteItemFunction deleteItemFunction = this;
                    C680160QfL c680160QfL = deleteItemFunction.f;
                    KProperty<?>[] kPropertyArr = DeleteItemFunction.j;
                    if (c680160QfL.getValue(deleteItemFunction, kPropertyArr[3]) != null) {
                        DeleteItemFunction deleteItemFunction2 = this;
                        C0UD0 c0ud0 = (C0UD0) deleteItemFunction2.f.getValue(deleteItemFunction2, kPropertyArr[3]);
                        if (c0ud0 != null) {
                            c0ud0.bi1(C0UAZ.LIZ, 0, null);
                        }
                    } else {
                        InterfaceC771270U7e interfaceC771270U7eLIZIZ4 = this.LIZIZ();
                        if (interfaceC771270U7eLIZIZ4 != null) {
                            interfaceC771270U7eLIZIZ4.FL0((DeleteItemFunction$onClickFunction$1$2$1$1) new Function3<String, Long, Long, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.slotedit.DeleteItemFunction$onClickFunction$1$2$1$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(String str2, Long l, Long l2) {
                                    String id = str2;
                                    l.longValue();
                                    l2.longValue();
                                    Intrinsics.checkNotNullParameter(id, "id");
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                    }
                } else if (ToolThemeVideoSupportTemplate.LIZIZ() && (c0uceLIZLLL = this.LIZLLL()) != null) {
                    c0uceLIZLLL.uI(true);
                }
                this.LJ().r5().getEditor().LJIIJ().LJIILL(slotEditItemData.LIZ);
                if (ToolThemeVideoSupportTemplate.LIZJ() && (str = slotEditItemData.LJII) != null) {
                    List<C769110TzW> list = arrayList;
                    DeleteItemFunction deleteItemFunction3 = this;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        if (Intrinsics.areEqual(((C769110TzW) obj).LJII, str)) {
                            arrayList2.add(obj);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        deleteItemFunction3.LJ().r5().getEditor().LJIIJ().LJIILL(((C769110TzW) it.next()).LIZ);
                        arrayList3.add(Unit.INSTANCE);
                    }
                }
                if (!ToolThemeVideoSupportTemplate.LIZIZ()) {
                    C0UCE c0uceLIZLLL2 = this.LIZLLL();
                    if (c0uceLIZLLL2 != null) {
                        c0uceLIZLLL2.i30();
                    }
                    this.LJ().rW(C2402101Itx.LIZIZ);
                }
                CreationData creationDataLIZ3 = this.LIZ();
                DeleteItemFunction deleteItemFunction4 = this;
                Activity activity4 = deleteItemFunction4.a;
                InterfaceC771270U7e interfaceC771270U7eLIZIZ5 = deleteItemFunction4.LIZIZ();
                if (interfaceC771270U7eLIZIZ5 != null && (cKGenericTemplateModelO913 = interfaceC771270U7eLIZIZ5.O91()) != null) {
                    template_id3 = cKGenericTemplateModelO913.getTemplate_id();
                } else {
                    template_id3 = null;
                }
                C0SM6 c0sm6LIZJ5 = this.LIZJ();
                if (c0sm6LIZJ5 != null && c0sm6LIZJ5.Th()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                MemoriesEditMob.LJIIJ(creationDataLIZ3, activity4, true, z3, template_id3);
                C0UCE c0uceLIZLLL3 = this.LIZLLL();
                if (c0uceLIZLLL3 != null) {
                    c0uceLIZLLL3.dj1();
                }
                if (ToolThemeVideoSupportTemplate.LIZIZ()) {
                    if (arrayList.size() < 2) {
                        C0SM6 c0sm6LIZJ6 = this.LIZJ();
                        if (c0sm6LIZJ6 != null && c0sm6LIZJ6.Th() && (c0sm6LIZJ4 = this.LIZJ()) != null) {
                            c0sm6LIZJ4.zg("InfiniMemoriesMusicBeatStrategy", null);
                        }
                        C0UCE c0uceLIZLLL4 = this.LIZLLL();
                        if (c0uceLIZLLL4 != null) {
                            c0uceLIZLLL4.uI(false);
                        }
                        C0UCE c0uceLIZLLL5 = this.LIZLLL();
                        if (c0uceLIZLLL5 != null) {
                            c0uceLIZLLL5.i30();
                        }
                        C0UCE c0uceLIZLLL6 = this.LIZLLL();
                        if (c0uceLIZLLL6 != null) {
                            c0uceLIZLLL6.Nt();
                            return;
                        }
                        return;
                    }
                    C0SM6 c0sm6LIZJ7 = this.LIZJ();
                    if (c0sm6LIZJ7 != null && c0sm6LIZJ7.Th() && (c0sm6LIZJ3 = this.LIZJ()) != null) {
                        c0sm6LIZJ3.zg("InfiniMemoriesMusicBeatStrategy", null);
                    }
                    C0SM6 c0sm6LIZJ8 = this.LIZJ();
                    if (c0sm6LIZJ8 == null) {
                        return;
                    }
                    c0sm6LIZJ8.zg("InfiniMemoriesMusicBeatStrategy", new ALambdaS902S0100000_18(this, 765));
                }
            }
        });
        c1drd.LIZ.LJFF = 2;
        CreativeStyleDialogFactory.LIZ(activity3, 1312, c1drd).show();
    }
}

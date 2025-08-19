package com.ss.android.ugc.gamora.editor.v2.sticker.restore;

import X.C0LLE;
import X.C0TMS;
import X.C1G59;
import X.C418520GMl;
import X.C680150QfK;
import X.C680170QfM;
import X.C732970SiK;
import X.C736350Snm;
import X.C737390SpS;
import X.C737430SpW;
import X.C743850Szs;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC731620Sg9;
import X.InterfaceC732660Shp;
import X.InterfaceC732920SiF;
import X.InterfaceC737380SpR;
import X.InterfaceC737410SpU;
import X.InterfaceC737420SpV;
import X.InterfaceC737470Spa;
import X.InterfaceC737540Sph;
import X.InterfaceC737550Spi;
import X.InterfaceC737560Spj;
import X.InterfaceC737590Spm;
import X.InterfaceC737680Spv;
import X.InterfaceC737690Spw;
import X.InterfaceC737840SqB;
import X.InterfaceC741090SvQ;
import Y.AComparatorS70S0000000_17;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.restore.HashtagStickerRestoreComponentV2;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.ugc.aweme.sticker.GlobalStickersConfig;
import com.ss.ugc.aweme.sticker.NewHashtagStickerConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class StickerRestoreComponent extends LogicComponent<InterfaceC731620Sg9> implements InterfaceC731620Sg9, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] v;
    public final Context a;
    public final ObjectContainer b;
    public final StickerRestoreComponent c;
    public final Lazy d;
    public final C680150QfK e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13945m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Set<String> r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final String f13946t;
    public final MutableLiveData<Set<String>> u;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f13946t;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC731620Sg9
    public final MutableLiveData wk() {
        return this.u;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        s0().yL0(new InterfaceC741090SvQ() { // from class: X.0SpT
            @Override // X.InterfaceC741090SvQ
            public final void LIZ() {
            }

            @Override // X.InterfaceC741090SvQ
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC741090SvQ
            public final void LIZJ() {
            }

            @Override // X.InterfaceC741090SvQ
            public final void LJ() {
            }

            @Override // X.InterfaceC741090SvQ
            public final void LIZLLL(C731290Sfc data, StickerContainer stickerDisplayView) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(stickerDisplayView, "stickerDisplayView");
                this.LIZ.Ef0(CollectionsKt__CollectionsJVMKt.listOf(data.LIZJ), this.LIZ.s0().jy().LIZLLL());
            }
        });
    }

    public final EditStickerAdaptApi s0() {
        return (EditStickerAdaptApi) this.e.getValue(this, v[0]);
    }

    public final InterfaceC737380SpR t0() {
        return (InterfaceC737380SpR) this.i.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StickerRestoreComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        v = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0144  */
    @Override // X.InterfaceC731620Sg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h70() {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.restore.StickerRestoreComponent.h70():void");
    }

    public final void u0(String str) {
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("packUuid:");
        sb.append(str);
        c743850Szs.LJIILLIIL("StickerRestoreComponent", "onRestoreStickerPre", StringBuilderCache.release(sb));
        StickerContainer container = ((InterfaceC732660Shp) this.g.getValue()).M6(str).getContainer();
        if (container == null) {
            c743850Szs.LJIILJJIL("StickerRestoreComponent", "onRestoreStickerPre", "sticker container null!");
            return;
        }
        C736350Snm.LIZ.getClass();
        int iLJ = C736350Snm.LJ(container);
        int iLIZJ = C736350Snm.LIZJ(container);
        if (iLJ <= 1 || iLIZJ <= 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sticker container size invalid! width:");
            sb2.append(iLJ);
            sb2.append(" height:");
            sb2.append(iLIZJ);
            c743850Szs.LJIILJJIL("StickerRestoreComponent", "onRestoreStickerPre", StringBuilderCache.release(sb2));
            C736350Snm.LJIJ(container, null);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("canvasWidth:");
        sb3.append(C736350Snm.LJ(container));
        sb3.append(" canvasHeight:");
        sb3.append(C736350Snm.LIZJ(container));
        c743850Szs.LJIILLIIL("StickerRestoreComponent", "onRestoreStickerPre", StringBuilderCache.release(sb3));
    }

    @Override // X.InterfaceC731620Sg9
    public final void Rb1(IEditDataDelegate editData) {
        MutableLiveData<Boolean> mutableLiveDataN51;
        int type;
        List<NewHashtagStickerConfig> newHashtagSticker;
        NewHashtagStickerConfig newHashtagStickerConfig;
        InteractStickerStruct interactStickerStructLIZ;
        InteractStickerStruct interactStickerStruct;
        List<StickerItemModel> list;
        List<StickerItemModel> listSortedWith;
        Intrinsics.checkNotNullParameter(editData, "editData");
        C743850Szs.LIZJ.LJIILLIIL("StickerRestoreComponent", "onRestoreStickerPre", "clear all stickers!");
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.d.getValue();
        if (interfaceC730710Seg != null) {
            interfaceC730710Seg.qi1();
        }
        u0("");
        C737430SpW.LIZJ("[StickerRestoreComponent:restore]");
        InfoStickerModel infoStickerModelLJIIIIZZ = editData.LJZ().LJIIIIZZ(null);
        if (infoStickerModelLJIIIIZZ != null && (list = infoStickerModelLJIIIIZZ.stickers) != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS70S0000000_17(36))) != null) {
            for (StickerItemModel stickerItemModel : listSortedWith) {
                Intrinsics.checkNotNull(stickerItemModel);
                InterfaceC737680Spv interfaceC737680SpvLIZ = C732970SiK.LIZ(stickerItemModel, this.b);
                if (interfaceC737680SpvLIZ != null) {
                    interfaceC737680SpvLIZ.LIZ();
                }
            }
        }
        Context context = this.a;
        InterfaceC737380SpR interfaceC737380SpRT0 = t0();
        if (interfaceC737380SpRT0 != null) {
            interfaceC737380SpRT0.LJIIZILJ(context);
        }
        Context context2 = this.a;
        ((InterfaceC737420SpV) this.l.getValue()).LJIIZILJ(context2);
        ((InterfaceC737410SpU) this.j.getValue()).LJIIZILJ(context2);
        InterfaceC737590Spm interfaceC737590Spm = (InterfaceC737590Spm) this.o.getValue();
        if (interfaceC737590Spm != null) {
            interfaceC737590Spm.LJIIZILJ(context2);
        }
        InterfaceC737690Spw interfaceC737690Spw = (InterfaceC737690Spw) this.f13945m.getValue();
        if (interfaceC737690Spw != null) {
            interfaceC737690Spw.LJIIZILJ(context2);
        }
        ((InterfaceC737560Spj) this.n.getValue()).LJIIZILJ(context2);
        HashtagStickerRestoreComponentV2 hashtagStickerRestoreComponentV2 = (HashtagStickerRestoreComponentV2) this.k.getValue();
        if (hashtagStickerRestoreComponentV2 != null) {
            Intrinsics.checkNotNullParameter(context2, "context");
            InterfaceC737840SqB interfaceC737840SqBZ0 = hashtagStickerRestoreComponentV2.z0();
            if (interfaceC737840SqBZ0 == null || !interfaceC737840SqBZ0.Ex()) {
                InteractStickerStruct interactStickerStructLJJ = hashtagStickerRestoreComponentV2.x0().LJZ().LJJ();
                if (interactStickerStructLJJ != null) {
                    hashtagStickerRestoreComponentV2.A0(context2, interactStickerStructLJJ, null);
                } else {
                    InterfaceC737840SqB interfaceC737840SqBZ02 = hashtagStickerRestoreComponentV2.z0();
                    if (interfaceC737840SqBZ02 != null) {
                        type = interfaceC737840SqBZ02.getType();
                    } else {
                        type = 30;
                    }
                    List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(hashtagStickerRestoreComponentV2.x0().mo829if(), C737390SpS.LIZIZ(type), InteractTrackPage.TRACK_PAGE_EDIT);
                    if (listLJIIJJI != null && (interactStickerStruct = (InteractStickerStruct) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
                        hashtagStickerRestoreComponentV2.A0(context2, interactStickerStruct, null);
                        C418520GMl c418520GMl = C418520GMl.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("HashtagStickerRestoreComponent.kt, restoreFromDraftForInfini, 跟拍, hashtagStruct=");
                        sb.append(interactStickerStructLJJ);
                        C1G59.LIZJ(c418520GMl, StringBuilderCache.release(sb));
                    } else {
                        GlobalStickersConfig globalStickersConfigLLD = hashtagStickerRestoreComponentV2.jy().LIZLLL().LLD();
                        if (globalStickersConfigLLD != null && (newHashtagSticker = globalStickersConfigLLD.getNewHashtagSticker()) != null && (newHashtagStickerConfig = (NewHashtagStickerConfig) CollectionsKt___CollectionsKt.firstOrNull((List) newHashtagSticker)) != null && (interactStickerStructLIZ = C0LLE.LIZ(newHashtagStickerConfig)) != null) {
                            hashtagStickerRestoreComponentV2.A0(context2, interactStickerStructLIZ, null);
                        }
                    }
                }
            }
        }
        InterfaceC737550Spi interfaceC737550Spi = (InterfaceC737550Spi) this.q.getValue();
        if (interfaceC737550Spi != null) {
            interfaceC737550Spi.D7("");
        }
        if (editData.LJLLILLLL().LJIJJ()) {
            KtvRecordParam ktvRecordParamLJI = editData.LJLLLL().LJI();
            if (ktvRecordParamLJI != null && !ktvRecordParamLJI.getAdjustedStickerPosition()) {
                ((InterfaceC732920SiF) this.f.getValue()).Fj1();
                KtvRecordParam ktvRecordParamLJI2 = editData.LJLLLL().LJI();
                if (ktvRecordParamLJI2 != null) {
                    ktvRecordParamLJI2.setAdjustedStickerPosition(true);
                }
            }
            ((InterfaceC732920SiF) this.f.getValue()).bl();
        }
        InterfaceC730710Seg interfaceC730710Seg2 = (InterfaceC730710Seg) this.d.getValue();
        if (interfaceC730710Seg2 != null && (mutableLiveDataN51 = interfaceC730710Seg2.n51()) != null) {
            mutableLiveDataN51.setValue(Boolean.TRUE);
        }
        C743850Szs.LIZJ.LJIILLIIL("StickerRestoreComponent", "restore", "restore all stickers");
    }

    @Override // X.InterfaceC731620Sg9
    public final void c6(String str, List textTemplateParams) {
        Intrinsics.checkNotNullParameter(textTemplateParams, "textTemplateParams");
        InterfaceC737380SpR interfaceC737380SpRT0 = t0();
        if (interfaceC737380SpRT0 != null) {
            interfaceC737380SpRT0.c6(str, textTemplateParams);
        }
    }

    @Override // X.InterfaceC731620Sg9
    public final void NZ0(String str, List list) {
        String str2;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            StickerItemModel stickerItemModel = (StickerItemModel) it.next();
            InterfaceC732920SiF interfaceC732920SiF = (InterfaceC732920SiF) this.f.getValue();
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            interfaceC732920SiF.Je1(stickerItemModel, str2);
        }
    }

    public StickerRestoreComponent(FragmentActivity context, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = context;
        this.b = diContainer;
        this.c = this;
        this.d = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
        this.e = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.f = GamoraAlsExtKt.LIZ(this, InterfaceC732920SiF.class);
        this.g = GamoraAlsExtKt.LIZ(this, InterfaceC732660Shp.class);
        this.h = GamoraAlsExtKt.LIZIZ(this, InterfaceC737540Sph.class);
        this.i = GamoraAlsExtKt.LIZIZ(this, InterfaceC737380SpR.class);
        this.j = GamoraAlsExtKt.LIZ(this, InterfaceC737410SpU.class);
        this.k = GamoraAlsExtKt.LIZIZ(this, HashtagStickerRestoreComponentV2.class);
        this.l = GamoraAlsExtKt.LIZ(this, InterfaceC737420SpV.class);
        this.f13945m = GamoraAlsExtKt.LIZIZ(this, InterfaceC737690Spw.class);
        this.n = GamoraAlsExtKt.LIZ(this, InterfaceC737560Spj.class);
        this.o = GamoraAlsExtKt.LIZIZ(this, InterfaceC737590Spm.class);
        this.p = GamoraAlsExtKt.LIZIZ(this, InterfaceC737470Spa.class);
        this.q = GamoraAlsExtKt.LIZIZ(this, InterfaceC737550Spi.class);
        this.r = new LinkedHashSet();
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1268));
        this.f13946t = "StickerRestoreComponent";
        this.u = new MutableLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bc A[LOOP:3: B:33:0x00b6->B:35:0x00bc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d1  */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0SpR] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    @Override // X.InterfaceC731620Sg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ef0(java.util.List<java.lang.String> r9, com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate r10) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.restore.StickerRestoreComponent.Ef0(java.util.List, com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate):void");
    }

    @Override // X.InterfaceC731620Sg9
    public final void NM(final String pack, List<? extends StickerItemModel> stickerData, List<? extends InteractStickerStruct> interactStickers) {
        Object obj;
        Object next;
        InterfaceC737540Sph interfaceC737540Sph;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(stickerData, "stickerData");
        Intrinsics.checkNotNullParameter(interactStickers, "interactStickers");
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(stickerData, new AComparatorS70S0000000_17(37));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listSortedWith) {
            if (((StickerItemModel) obj2).type != -1) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC737680Spv interfaceC737680SpvLIZ = C732970SiK.LIZ((StickerItemModel) it.next(), this.b);
            if (interfaceC737680SpvLIZ != null) {
                interfaceC737680SpvLIZ.LIZIZ(pack);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : stickerData) {
            StickerItemModel stickerItemModel = (StickerItemModel) obj3;
            if (stickerItemModel.isTextSticker() || stickerItemModel.isTextTemplateSticker()) {
                arrayList2.add(obj3);
            }
        }
        InterfaceC737380SpR interfaceC737380SpRT0 = t0();
        if (interfaceC737380SpRT0 != null) {
            interfaceC737380SpRT0.mT(pack, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : stickerData) {
            if (((StickerItemModel) obj4).type == 2031) {
                arrayList3.add(obj4);
            }
        }
        InterfaceC737380SpR interfaceC737380SpRT02 = t0();
        if (interfaceC737380SpRT02 != null) {
            interfaceC737380SpRT02.V11(pack, arrayList3);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj5 : interactStickers) {
            Integer numValueOf = Integer.valueOf(((InteractStickerStruct) obj5).getType());
            Object arrayList4 = linkedHashMap.get(numValueOf);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList4);
            }
            ((List) arrayList4).add(obj5);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            final List list = (List) entry.getValue();
            final Function2 function2 = (Function2) ((Map) this.s.getValue()).get(Integer.valueOf(iIntValue));
            if (function2 != null) {
                MapModeKtxKt.runOnUiThread(this, 0L, new Function0<Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.restore.StickerRestoreComponent$restorePackExtraStickers$9$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        function2.invoke(pack, list);
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        Iterator<T> it2 = stickerData.iterator();
        while (true) {
            obj = null;
            if (it2.hasNext()) {
                next = it2.next();
                if (((StickerItemModel) next).type == -1) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        StickerItemModel stickerItemModel2 = (StickerItemModel) next;
        Iterator<T> it3 = interactStickers.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next2 = it3.next();
            int type = ((InteractStickerStruct) next2).getType();
            ArrayList<Integer> arrayList5 = C737390SpS.LIZ;
            if (type == 1) {
                obj = next2;
                break;
            }
        }
        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) obj;
        if (interactStickerStruct != null && stickerItemModel2 != null && (interfaceC737540Sph = (InterfaceC737540Sph) this.h.getValue()) != null) {
            interfaceC737540Sph.gJ(this.a, stickerItemModel2, interactStickerStruct, pack);
        }
    }
}

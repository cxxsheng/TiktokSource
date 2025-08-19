package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi;

import X.C0SXE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C733290Siq;
import X.C734710Sl8;
import X.C734880SlP;
import X.C735440SmJ;
import X.C735500SmP;
import X.C735580SmX;
import X.C735590SmY;
import X.C737430SpW;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC735460SmL;
import X.InterfaceC735510SmQ;
import X.InterfaceC737800Sq7;
import X.InterfaceC737810Sq8;
import X.InterfaceC737820Sq9;
import android.content.Context;
import android.graphics.PointF;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class PoiStickerComponent extends LogicComponent<InterfaceC737810Sq8> implements InterfaceC737810Sq8, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final Function0<List<InterfaceC733950Sju>> h;
    public final Lazy i;
    public final Lazy j;
    public String k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final PoiStickerComponent f13940m;
    public final String n;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.f13940m;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.n;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC737810Sq8
    public final int getType() {
        return this.l;
    }

    public final IEditPageEventsDelegate s0() {
        return (IEditPageEventsDelegate) this.f.getValue(this, o[1]);
    }

    public final InterfaceC732660Shp t0() {
        return (InterfaceC732660Shp) this.g.getValue(this, o[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PoiStickerComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PoiStickerComponent.class, "editPageEventsDelegate", "getEditPageEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PoiStickerComponent.class, "editStickerServiceApi", "getEditStickerServiceApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/service/EditStickerServiceApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC738860Srp
    public List<String> LLJ() {
        List<InterfaceC733950Sju> listInvoke = this.h.invoke();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listInvoke.iterator();
        while (it.hasNext()) {
            List<BaseSticker> listLJLLI = ((InterfaceC733950Sju) it.next()).LJLLI();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listLJLLI) {
                if (obj instanceof C734880SlP) {
                    arrayList2.add(obj);
                }
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str = ((C734880SlP) it2.next()).L.LIZIZ.LIZ.poiName;
            if (str == null) {
                str = "";
            }
            arrayList3.add(str);
        }
        return arrayList3;
    }

    @Override // X.InterfaceC737810Sq8
    public final void LLLJ(String str) {
        this.k = str;
    }

    @Override // X.InterfaceC737810Sq8
    public final void qW0(C734880SlP sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        t0().M6(sticker.j).LJIIZILJ(sticker);
        PW(sticker);
    }

    @Override // X.InterfaceC737810Sq8
    public final List<C734880SlP> I9(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        List<BaseSticker> listLJLLI = t0().M6(packUuid).LJLLI();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJLLI) {
            if (obj instanceof C734880SlP) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC737810Sq8
    public final void PW(C734880SlP sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        ((InfoStickerEditorVEImpl) this.j.getValue()).j.invoke(sticker, Integer.valueOf(sticker.L.LIZIZ.getIndex()), sticker.L.LIZIZ.getStickerUuid(), sticker.j);
    }

    public PoiStickerComponent(ObjectContainer diContainer, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, IEditPageEventsDelegate.class);
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC735460SmL.class);
        this.d = GamoraAlsExtKt.LIZ(this, InterfaceC737800Sq7.class);
        this.e = GamoraAlsExtKt.LIZ(this, InterfaceC735510SmQ.class);
        this.f = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC732660Shp.class);
        this.h = new ALambdaS848S0100000_17(this, 1236);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1237));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS542S0200000_17(this, activity, 130));
        this.l = 2001;
        this.f13940m = this;
        this.n = "PoiStickerComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC738860Srp
    public final List<InteractStickerStruct> LLILLIZIL(Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig) {
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        InterfaceC737820Sq9 interfaceC737820Sq9LJII = s0().LIZLLL().LJZ().LJII("");
        if (interfaceC737820Sq9LJII != null) {
            List listEmptyList = (List) ((InterfaceC735460SmL) this.c.getValue()).i10().getValue();
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            interfaceC737820Sq9LJII.LIZIZ(new ArrayList<>(listEmptyList));
            interfaceC737820Sq9LJII.LIZ((Effect) ((InterfaceC735460SmL) this.c.getValue()).ts0().getValue());
        }
        List<BaseSticker> listLJJIIJZLJL = t0().Xw0().LJJIIJZLJL(this.l);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJJIIJZLJL) {
            if (obj instanceof C734880SlP) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(C735440SmJ.LIZ((C734880SlP) it.next(), sizeConfig, coordinateConfig, (IEditPageEventsDelegate) this.b.getValue(this, o[0])));
        }
        return arrayList2;
    }

    @Override // X.InterfaceC738860Srp
    public final List<InteractStickerStruct> LLLLLL(String packUuid, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        List<C734880SlP> listI9 = I9(packUuid);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listI9, 10));
        Iterator it = ((ArrayList) listI9).iterator();
        while (it.hasNext()) {
            arrayList.add(C735440SmJ.LIZ((C734880SlP) it.next(), sizeConfig, coordinateConfig, (IEditPageEventsDelegate) this.b.getValue(this, o[0])));
        }
        return arrayList;
    }

    @Override // X.InterfaceC737810Sq8
    public final C734880SlP Az(C734880SlP sticker, PoiStruct poiStruct, Effect effect) {
        boolean z;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(poiStruct, "poiStruct");
        String str = poiStruct.poiName;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C737430SpW.LIZIZ("[PoiStickerComponent:updateSticker] poiName invalid");
            return null;
        }
        C735590SmY c735590SmYZg0 = ((InterfaceC735510SmQ) this.e.getValue()).Zg0(effect, C735580SmX.LIZJ(sticker.L.LIZIZ.LIZIZ), poiStruct.poiName);
        String strLIZIZ = C735580SmX.LIZIZ(c735590SmYZg0);
        if (c735590SmYZg0 != null && strLIZIZ != null && strLIZIZ.length() != 0) {
            s0().getEditor().LJJJLZIJ(sticker.L.LIZIZ.getStickerUuid(), strLIZIZ, sticker.j);
            C735500SmP c735500SmP = sticker.L.LIZIZ;
            c735500SmP.LIZIZ = strLIZIZ;
            c735500SmP.LIZ = poiStruct;
            sticker.L.LIZIZ.LIZJ = c735590SmYZg0.LIZJ();
            sticker.f2238O.LJJIIZ().LJII();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[PoiStickerComponent:updateSticker] update param: ");
            sb.append(strLIZIZ);
            sb.append(", ");
            sb.append(poiStruct);
            sb.append(", ");
            sb.append(c735590SmYZg0.LIZJ());
            C737430SpW.LIZ(StringBuilderCache.release(sb));
            return sticker;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[PoiStickerComponent:updateSticker] param invalid: ");
        sb2.append(c735590SmYZg0);
        sb2.append(", ");
        sb2.append(strLIZIZ);
        C737430SpW.LIZIZ(StringBuilderCache.release(sb2));
        return null;
    }

    @Override // X.InterfaceC737810Sq8
    public final C734880SlP aE0(Context context, StickerItemModel stickerItemModel, PoiStruct poiStruct, Effect effect, String packUuid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerItemModel, "stickerItemModel");
        Intrinsics.checkNotNullParameter(poiStruct, "poiStruct");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        if (!t0().Xw0().LJIILL()) {
            C0SXE.LIZ(null, "Poi#addSticker#2");
            return null;
        }
        String str = poiStruct.poiName;
        if (str != null && str.length() != 0) {
            return u0(this, context, poiStruct, effect, stickerItemModel, stickerItemModel.stickerMobParams, null, packUuid, 32);
        }
        C737430SpW.LIZIZ("[PoiStickerComponent:addSticker] poiName invalid");
        return null;
    }

    @Override // X.InterfaceC737810Sq8
    public final C734880SlP wk1(Context context, PoiStruct poiStruct, Effect effect, StickerMobParams stickerMobParams, String str, Function1<? super C733290Siq, C733290Siq> config) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(poiStruct, "poiStruct");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!t0().Xw0().LJIILL()) {
            C0SXE.LIZ(null, "Poi#addSticker");
            return null;
        }
        String str3 = poiStruct.poiName;
        if (str3 != null && str3.length() != 0) {
            if (str2 == null) {
                str2 = "";
            }
            return u0(this, context, poiStruct, effect, null, stickerMobParams, config, str2, 8);
        }
        C737430SpW.LIZIZ("[PoiStickerComponent:addSticker] poiName invalid");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C734880SlP u0(com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.PoiStickerComponent r58, android.content.Context r59, com.ss.android.ugc.aweme.poi.model.PoiStruct r60, com.ss.android.ugc.effectmanager.effect.model.Effect r61, com.ss.android.ugc.aweme.editSticker.model.StickerItemModel r62, com.ss.android.ugc.aweme.editSticker.model.StickerMobParams r63, kotlin.jvm.functions.Function1 r64, java.lang.String r65, int r66) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.PoiStickerComponent.u0(com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.PoiStickerComponent, android.content.Context, com.ss.android.ugc.aweme.poi.model.PoiStruct, com.ss.android.ugc.effectmanager.effect.model.Effect, com.ss.android.ugc.aweme.editSticker.model.StickerItemModel, com.ss.android.ugc.aweme.editSticker.model.StickerMobParams, kotlin.jvm.functions.Function1, java.lang.String, int):X.0SlP");
    }
}

package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.tag.restore;

import X.C0S4R;
import X.C0TMS;
import X.C2274291DtI;
import X.C23659098s;
import X.C680150QfK;
import X.C680170QfM;
import X.C734710Sl8;
import X.C736210SnY;
import X.C736220SnZ;
import X.C736230Sna;
import X.C736240Snb;
import X.C736350Snm;
import X.C736460Snx;
import X.C743850Szs;
import X.C901003Xh;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC732660Shp;
import X.InterfaceC737470Spa;
import X.InterfaceC738620SrR;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniTagSticker;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.InfiniPreviewMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS21S0100001_17;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class TagStickerRestoreComponent extends LogicComponent<InterfaceC737470Spa> implements InterfaceC737470Spa, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final String g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.d.getValue(this, h[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TagStickerRestoreComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TagStickerRestoreComponent.class, "editData", "getEditData()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditDataDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TagStickerRestoreComponent.class, "previewApiDelegate", "getPreviewApiDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IPreviewApiDelegate;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public TagStickerRestoreComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = GamoraAlsExtKt.LIZIZ(this, InterfaceC738620SrR.class);
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC732660Shp.class);
        this.d = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.e = C680170QfM.LIZ(diContainer, IEditDataDelegate.class);
        this.f = C680170QfM.LIZ(diContainer, IPreviewApiDelegate.class);
        this.g = "TagStickerRestoreComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.bytedance.als.LogicComponent, com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.tag.restore.TagStickerRestoreComponent] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    @Override // X.InterfaceC737470Spa
    public final void D7(String packUuid) {
        ?? EmptyList;
        InteractStickerData interactStickerData;
        List<InteractStickerStruct> pluginStickerStructs;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        InterfaceC738620SrR interfaceC738620SrR = (InterfaceC738620SrR) this.b.getValue();
        if (interfaceC738620SrR == null) {
            return;
        }
        InfiniPackStickerData infiniPackStickerDataLIZLLL = jy().LIZLLL().LJZ().LIZLLL(packUuid);
        if (infiniPackStickerDataLIZLLL != null && (interactStickerData = infiniPackStickerDataLIZLLL.getInteractStickerData()) != null && (pluginStickerStructs = interactStickerData.getPluginStickerStructs()) != null) {
            EmptyList = new ArrayList();
            for (Object obj : pluginStickerStructs) {
                if (((InteractStickerStruct) obj).getType() == 19) {
                    EmptyList.add(obj);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        s0(packUuid, EmptyList);
        InfiniPackStickerData infiniPackStickerDataLIZLLL2 = jy().LIZLLL().LJZ().LIZLLL(packUuid);
        if (infiniPackStickerDataLIZLLL2 == null) {
            return;
        }
        C736210SnY c736210SnYLJJ = ((InterfaceC732660Shp) this.c.getValue()).M6(packUuid).LJJ();
        List<InfiniBaseSticker> stickers = infiniPackStickerDataLIZLLL2.getStickers();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : stickers) {
            if (obj2 instanceof InfiniTagSticker) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InfiniTagSticker infiniTagSticker = (InfiniTagSticker) it.next();
            TagInteractionStickerStruct struct = infiniTagSticker.getStruct();
            if (struct != null) {
                C736240Snb c736240Snb = interfaceC738620SrR.qD(C2274291DtI.LJ(this), struct, packUuid, new ALambdaS21S0100001_17(infiniTagSticker, (C736230Sna.LIZIZ(struct, C2274291DtI.LJ(this)).LIZ * 0.5f) / c736210SnYLJJ.LIZ, 4)).L.LIZIZ;
                c736240Snb.LIZLLL(infiniTagSticker.getAnchorXInWh());
                c736240Snb.LJ(infiniTagSticker.getAnchorYInWh());
                C743850Szs c743850Szs = C743850Szs.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("old tag centerX:");
                sb.append(infiniTagSticker.getX());
                sb.append(" centerY:");
                sb.append(infiniTagSticker.getY());
                sb.append(" anchorX:");
                sb.append(infiniTagSticker.getAnchorXInWh());
                sb.append(" anchorY:");
                sb.append(infiniTagSticker.getAnchorYInWh());
                c743850Szs.LJIILIIL("TagSticker", "restore", StringBuilderCache.release(sb));
            }
        }
        List<InfiniBaseSticker> stickers2 = infiniPackStickerDataLIZLLL2.getStickers();
        if (TypeIntrinsics.isMutableList(stickers2) && stickers2 != null) {
            stickers2.removeAll(arrayList);
        }
    }

    @Override // X.InterfaceC737470Spa
    public final void E1(String pack, List<? extends InteractStickerStruct> structs) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(structs, "structs");
        ArrayList arrayList = new ArrayList();
        for (Object obj : structs) {
            if (((InteractStickerStruct) obj).getType() == 19) {
                arrayList.add(obj);
            }
        }
        s0(pack, structs);
    }

    public final void s0(String str, List<? extends InteractStickerStruct> list) {
        boolean z;
        NormalTrackTimeStamp normalTrackTimeStampLJFF;
        boolean z2;
        int canvasWidthOnSurface;
        int canvasHeightOnSurface;
        Pair pair;
        InfiniPreviewMode previewMode;
        int i;
        InterfaceC738620SrR interfaceC738620SrR = (InterfaceC738620SrR) this.b.getValue();
        if (interfaceC738620SrR == null) {
            return;
        }
        C736210SnY c736210SnYLJJ = ((InterfaceC732660Shp) this.c.getValue()).M6(str).LJJ();
        C680150QfK c680150QfK = this.e;
        KProperty<?>[] kPropertyArr = h;
        int i2 = 1;
        if (((IEditDataDelegate) c680150QfK.getValue(this, kPropertyArr[1])).getShortVideoContext().getEditContextModel().getEnableOptimizedRatioMask() == 1) {
            z = true;
        } else {
            z = false;
        }
        Triple<Integer, Integer, int[]> previewInfo = ((IPreviewApiDelegate) this.f.getValue(this, kPropertyArr[2])).getPreviewInfo();
        previewInfo.getFirst().intValue();
        previewInfo.getSecond().intValue();
        for (InteractStickerStruct interactStickerStruct : list) {
            TagInteractionStickerStruct tagInteractionStickerStruct = interactStickerStruct.tagInteraction;
            if (tagInteractionStickerStruct != null && (normalTrackTimeStampLJFF = C0TMS.LJFF(interactStickerStruct, z)) != null) {
                C736220SnZ c736220SnZLIZIZ = C736230Sna.LIZIZ(tagInteractionStickerStruct, C2274291DtI.LJ(this));
                if (tagInteractionStickerStruct.orientation != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Object objLIZ = C23659098s.LIZ(Boolean.valueOf(z2), Float.valueOf(c736220SnZLIZIZ.LIZ - C901003Xh.LIZ(5.0f)));
                Float fValueOf = Float.valueOf(C901003Xh.LIZ(5.0f));
                if (objLIZ == null) {
                    objLIZ = fValueOf;
                }
                float fFloatValue = ((Number) objLIZ).floatValue();
                float f = (c736220SnZLIZIZ.LIZ * 0.5f) / c736210SnYLJJ.LIZ;
                Ref.FloatRef floatRef = new Ref.FloatRef();
                floatRef.element = -1.0f;
                Ref.FloatRef floatRef2 = new Ref.FloatRef();
                floatRef2.element = -1.0f;
                if (jy().LJIIJJI().Wd()) {
                    PreviewRenderInfo previewRenderInfoRd = jy().LJIIJJI().Rd(str);
                    if (previewRenderInfoRd != null) {
                        canvasWidthOnSurface = previewRenderInfoRd.getCanvasWidthOnSurface();
                    } else {
                        canvasWidthOnSurface = 0;
                    }
                    PreviewRenderInfo previewRenderInfoRd2 = jy().LJIIJJI().Rd(str);
                    if (previewRenderInfoRd2 != null) {
                        canvasHeightOnSurface = previewRenderInfoRd2.getCanvasHeightOnSurface();
                    } else {
                        canvasHeightOnSurface = 0;
                    }
                    if (C0S4R.LIZ()) {
                        C734710Sl8 c734710Sl8LJJIIZI = ((InterfaceC732660Shp) this.c.getValue()).M6(str).LJJIIZI();
                        if (c734710Sl8LJJIIZI != null) {
                            pair = TuplesKt.to(Integer.valueOf(c734710Sl8LJJIIZI.LIZJ()), Integer.valueOf(c734710Sl8LJJIIZI.LIZ()));
                        } else {
                            pair = TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(i2));
                        }
                    } else {
                        C736350Snm c736350Snm = C736350Snm.LIZ;
                        StickerContainer container = ((InterfaceC732660Shp) this.c.getValue()).Xw0().getContainer();
                        c736350Snm.getClass();
                        pair = TuplesKt.to(Integer.valueOf(C736350Snm.LJIIJJI(container)), Integer.valueOf(C736350Snm.LJII(((InterfaceC732660Shp) this.c.getValue()).Xw0().getContainer())));
                    }
                    int iIntValue = ((Number) pair.getFirst()).intValue();
                    int iIntValue2 = ((Number) pair.getSecond()).intValue();
                    floatRef.element = ((((normalTrackTimeStampLJFF.getX() * canvasWidthOnSurface) + ((iIntValue - canvasWidthOnSurface) / 2)) / iIntValue) - (fFloatValue / c736210SnYLJJ.LIZ)) + f;
                    PreviewRenderInfo previewRenderInfoRd3 = jy().LJIIJJI().Rd(str);
                    if (previewRenderInfoRd3 != null) {
                        previewMode = previewRenderInfoRd3.getPreviewMode();
                    } else {
                        previewMode = null;
                    }
                    if (!Intrinsics.areEqual(previewMode, InfiniPreviewMode.FILL.INSTANCE)) {
                        C736460Snx c736460SnxJd = jy().LJIIJJI().Jd(IPreviewApiDelegate.WindowSizeStrategy.NOTE);
                        if (c736460SnxJd != null) {
                            i = c736460SnxJd.LIZLLL;
                        } else {
                            i = 0;
                        }
                        if (canvasHeightOnSurface > i) {
                            canvasHeightOnSurface = i;
                        }
                    }
                    floatRef2.element = ((normalTrackTimeStampLJFF.getY() * canvasHeightOnSurface) + ((iIntValue2 - canvasHeightOnSurface) / 2)) / iIntValue2;
                } else {
                    floatRef.element = (normalTrackTimeStampLJFF.getX() - (fFloatValue / c736210SnYLJJ.LIZ)) + f;
                    floatRef2.element = normalTrackTimeStampLJFF.getY();
                }
                C736240Snb c736240Snb = interfaceC738620SrR.qD(C2274291DtI.LJ(this), tagInteractionStickerStruct, str, new ALambdaS240S0300000_17(floatRef, floatRef2, this, 260)).L.LIZIZ;
                c736240Snb.LIZLLL(normalTrackTimeStampLJFF.getX());
                c736240Snb.LJ(normalTrackTimeStampLJFF.getY());
                C743850Szs c743850Szs = C743850Szs.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("centerX:");
                sb.append(floatRef.element);
                sb.append(" centerY:");
                sb.append(floatRef2.element);
                sb.append(" anchorX:");
                sb.append(normalTrackTimeStampLJFF.getX());
                sb.append(" anchorY:");
                sb.append(normalTrackTimeStampLJFF.getY());
                c743850Szs.LJIILIIL("TagSticker", "restore", StringBuilderCache.release(sb));
            }
            i2 = 1;
        }
    }
}

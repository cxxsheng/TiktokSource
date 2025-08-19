package com.ss.android.ugc.aweme.tools.infini.pixel;

import X.C0SMM;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C717730Ryq;
import X.C731530Sg0;
import X.C731830SgU;
import X.C732020Sgn;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC718620S0r;
import X.InterfaceC741680SwN;
import com.bytedance.als.LogicComponent;
import com.bytedance.creationkit.jni.EffectSlotType;
import com.bytedance.creationkit.jni.SlotChangeInfo;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DiffType;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.pixel.PixTemplateApi;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class PixelTemplateComponent extends LogicComponent<PixTemplateApi> implements PixTemplateApi, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final String h;
    public final PixelTemplateComponent i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.h;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PixelTemplateComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PixelTemplateComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PixelTemplateComponent.class, "dataBindingApi", "getDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public PixelTemplateComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZIZ(diContainer, C0SMM.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 664));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 666));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 665));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 663));
        this.h = "PixelTemplateComponent";
        this.i = this;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.pixel.PixTemplateApi
    public final void aN(PixTemplateApi.TemplateScene scene, String str, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC718620S0r interfaceC718620S0r = (InterfaceC718620S0r) this.d.getValue();
        if (interfaceC718620S0r != null) {
            interfaceC718620S0r.LL(str);
        }
        InterfaceC718620S0r interfaceC718620S0r2 = (InterfaceC718620S0r) this.e.getValue();
        if (interfaceC718620S0r2 != null) {
            interfaceC718620S0r2.LL(str);
        }
        InterfaceC718620S0r interfaceC718620S0r3 = (InterfaceC718620S0r) this.f.getValue();
        if (interfaceC718620S0r3 != null) {
            interfaceC718620S0r3.LL(str);
        }
        InterfaceC718620S0r interfaceC718620S0r4 = (InterfaceC718620S0r) this.g.getValue();
        if (interfaceC718620S0r4 != null) {
            interfaceC718620S0r4.LL(str);
        }
        callback.invoke();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.pixel.PixTemplateApi
    public final void OL(PixTemplateApi.TemplateScene scene, ArrayList<TrackChangeInfo> arrayList, String str, Function0<Unit> callback) {
        String str2;
        int i;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        NLEModel nLEModelLJIIIZ = ((InfiniWindowsPreviewApi) this.b.getValue(this, j[0])).r5().getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        C731530Sg0.LIZ(nLEModelLJIIIZ, arrayList);
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator<TrackChangeInfo> it = arrayList.iterator();
            while (it.hasNext()) {
                TrackChangeInfo next = it.next();
                if (next.getTrackType() == NLETrackType.STICKER) {
                    arrayList3.add(next);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                ArrayList<SlotChangeInfo> slotChangeInfos = ((TrackChangeInfo) it2.next()).getSlotChangeInfos();
                Intrinsics.checkNotNullExpressionValue(slotChangeInfos, "getSlotChangeInfos(...)");
                Iterator<SlotChangeInfo> it3 = slotChangeInfos.iterator();
                while (it3.hasNext()) {
                    SlotChangeInfo next2 = it3.next();
                    EffectSlotType type = next2.getEffectSlotInfo().getType();
                    if (type == null) {
                        i = -1;
                    } else {
                        i = C732020Sgn.LIZIZ[type.ordinal()];
                    }
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                String slotID = next2.getEffectSlotInfo().getSlotID();
                                Intrinsics.checkNotNullExpressionValue(slotID, "getSlotID(...)");
                                arrayList2.add(slotID);
                            }
                        } else {
                            String slotID2 = next2.getEffectSlotInfo().getSlotID();
                            Intrinsics.checkNotNullExpressionValue(slotID2, "getSlotID(...)");
                            arrayList2.add(slotID2);
                        }
                    } else {
                        String slotID3 = next2.getEffectSlotInfo().getSlotID();
                        Intrinsics.checkNotNullExpressionValue(slotID3, "getSlotID(...)");
                        arrayList2.add(slotID3);
                    }
                }
                arrayList4.add(Unit.INSTANCE);
            }
        }
        List<String> listLIZJ = C731530Sg0.LIZJ(arrayList);
        List<String> listLIZIZ = C731530Sg0.LIZIZ(arrayList);
        Pair<List<String>, List<String>> pairLJ = C731530Sg0.LJ(arrayList);
        List<String> first = pairLJ.getFirst();
        List<String> second = pairLJ.getSecond();
        List<VeDiffInfo> listLIZLLL = C731530Sg0.LIZLLL(arrayList);
        Iterator it4 = ((ArrayList) listLIZJ).iterator();
        while (it4.hasNext()) {
            ((ArrayList) listLIZLLL).add(new VeDiffInfo("", (String) it4.next(), DataBindingBizType.TYPE_PIP, DiffType.ADD, null, null));
        }
        Iterator<T> it5 = listLIZIZ.iterator();
        while (it5.hasNext()) {
            ((ArrayList) listLIZLLL).add(new VeDiffInfo("", (String) it5.next(), DataBindingBizType.TYPE_CUTOUT_TEMPLATE, DiffType.ADD, null, null));
        }
        int i2 = 0;
        for (Object obj : first) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str3 = (String) obj;
            String str4 = (String) CollectionsKt___CollectionsKt.getOrNull(second, i2);
            if (str4 == null) {
                str4 = "";
            }
            String str5 = str4;
            ((ArrayList) listLIZLLL).add(new VeDiffInfo(str5, str3, DataBindingBizType.TYPE_READ_TEXT, DiffType.ADD, null, null));
            i2 = i3;
        }
        C731830SgU c731830SgU = C731830SgU.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" uuids ");
        sb.append(arrayList2.size());
        c731830SgU.LIZ(StringBuilderCache.release(sb));
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = j;
        InterfaceC741680SwN interfaceC741680SwNLIZIZ = C717730Ryq.LIZIZ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0]), str);
        int i4 = C732020Sgn.LIZ[scene.ordinal()];
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        str2 = "pixelTemplate";
                    } else {
                        str2 = "video_multi_video_film";
                    }
                } else {
                    str2 = "video_multi_photo_film";
                }
            } else {
                str2 = "video_album_auto_film";
            }
        } else {
            str2 = "video_slide_bar_auto_film";
        }
        C0SMM c0smm = (C0SMM) this.c.getValue(this, kPropertyArr[2]);
        if (c0smm != null) {
            c0smm.GZ(interfaceC741680SwNLIZIZ, str2, listLIZLLL);
        }
        callback.invoke();
    }
}

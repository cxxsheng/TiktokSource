package com.ss.android.ugc.aweme.tools.infini.featurebinding.configs;

import X.C0SZ4;
import X.C680150QfK;
import X.C680170QfM;
import X.C712030Rpe;
import X.C724860SOr;
import X.C733480Sj9;
import X.InterfaceC680210QfQ;
import X.InterfaceC732920SiF;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfoStickerLinkageConfig extends BaseRuleLinkageConfig implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680150QfK d;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final EditStickerAdaptApi LJIIJ() {
        return (EditStickerAdaptApi) this.c.getValue(this, e[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfoStickerLinkageConfig.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfoStickerLinkageConfig.class, "infiniPreviewComponent", "getInfiniPreviewComponent()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig
    public final int LJIIIZ() {
        return C724860SOr.LIZ(((InfiniWindowsPreviewComponent) this.d.getValue(this, e[1])).r5().getEditor().LIZ.LJIIIZ().LJJJLL().LIZLLL());
    }

    public InfoStickerLinkageConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewComponent.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig
    public final void LJFF(String followerUUID) {
        List<C733480Sj9> listB60;
        C0SZ4 infoStickerApi;
        Intrinsics.checkNotNullParameter(followerUUID, "followerUUID");
        C0SZ4 infoStickerApi2 = LJIIJ().hf0().getInfoStickerApi();
        Object obj = null;
        if (infoStickerApi2 != null && (listB60 = infoStickerApi2.b60()) != null) {
            Iterator<T> it = listB60.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C733480Sj9) next).L.LIZIZ.getStickerUuid(), followerUUID)) {
                    obj = next;
                    break;
                }
            }
            C733480Sj9 c733480Sj9 = (C733480Sj9) obj;
            if (c733480Sj9 != null && (infoStickerApi = LJIIJ().hf0().getInfoStickerApi()) != null) {
                infoStickerApi.Zn(c733480Sj9, false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig
    public final Set<NLETrackSlot> LJIIIIZZ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            if (true ^ next.LJJLIIIJ()) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NLETrack nLETrack = (NLETrack) it2.next();
            Intrinsics.checkNotNull(nLETrack);
            String strLJIJI = C712030Rpe.LJIJI(nLETrack);
            if (strLJIJI != null && strLJIJI.length() != 0 && (Intrinsics.areEqual(strLJIJI, "INFO") || Intrinsics.areEqual(strLJIJI, "IMAGE"))) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                linkedHashSet.addAll(arrayListLJJLIIIJLLLLLLLZ);
            }
        }
        return linkedHashSet;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig
    public final void LJI(int i, int i2, String followerUUID) {
        List<C733480Sj9> listB60;
        InterfaceC732920SiF infoStickerEditApi;
        Intrinsics.checkNotNullParameter(followerUUID, "followerUUID");
        C0SZ4 infoStickerApi = LJIIJ().hf0().getInfoStickerApi();
        Object obj = null;
        if (infoStickerApi != null && (listB60 = infoStickerApi.b60()) != null) {
            Iterator<T> it = listB60.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C733480Sj9) next).L.LIZIZ.getStickerUuid(), followerUUID)) {
                    obj = next;
                    break;
                }
            }
            C733480Sj9 c733480Sj9 = (C733480Sj9) obj;
            if (c733480Sj9 != null && (infoStickerEditApi = LJIIJ().hf0().getInfoStickerEditApi()) != null) {
                ((InfiniWindowsPreviewComponent) this.d.getValue(this, e[1])).r5().getData().getUuid();
                infoStickerEditApi.TZ0(c733480Sj9, i, i2);
            }
        }
    }
}

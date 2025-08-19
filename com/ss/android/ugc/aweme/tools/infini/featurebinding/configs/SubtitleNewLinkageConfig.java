package com.ss.android.ugc.aweme.tools.infini.featurebinding.configs;

import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C712030Rpe;
import X.C724860SOr;
import X.InterfaceC680210QfQ;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class SubtitleNewLinkageConfig extends BaseRuleLinkageConfig implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680160QfL d;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SubtitleNewLinkageConfig.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SubtitleNewLinkageConfig.class, "infiniPreviewComponent", "getInfiniPreviewComponent()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SubtitleNewLinkageConfig.class, "subtitleApi", "getSubtitleApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/InfiniSubtitleApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig
    public final int LJIIIZ() {
        return C724860SOr.LIZ(((InfiniWindowsPreviewComponent) this.c.getValue(this, e[1])).r5().getEditor().LIZ.LJIIIZ().LJJJLL().LIZLLL());
    }

    public SubtitleNewLinkageConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b = diContainer;
        C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewComponent.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniSubtitleApi.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig
    public final void LJFF(String followerUUID) {
        Intrinsics.checkNotNullParameter(followerUUID, "followerUUID");
        InfiniSubtitleApi infiniSubtitleApi = (InfiniSubtitleApi) this.d.getValue(this, e[2]);
        if (infiniSubtitleApi != null) {
            infiniSubtitleApi.jc(followerUUID);
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig
    public final Set<NLETrackSlot> LJIIIIZZ(NLEModel nleModel) {
        String extra;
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
            if (strLJIJI != null && strLJIJI.length() != 0 && Intrinsics.areEqual(strLJIJI, "TEXT_TEMPLATE")) {
                NLETrackSlot nLETrackSlotLJJLIIIJL = nLETrack.LJJLIIIJL(0);
                if (nLETrackSlotLJJLIIIJL != null) {
                    extra = nLETrackSlotLJJLIIIJL.getExtra("subtitlesId");
                } else {
                    extra = null;
                }
                if (StringExtKt.isNotNullOrEmpty(extra)) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    linkedHashSet.addAll(arrayListLJJLIIIJLLLLLLLZ);
                }
            }
        }
        return linkedHashSet;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig
    public final void LJI(int i, int i2, String followerUUID) {
        Intrinsics.checkNotNullParameter(followerUUID, "followerUUID");
        C680160QfL c680160QfL = this.d;
        KProperty<?>[] kPropertyArr = e;
        InfiniSubtitleApi infiniSubtitleApi = (InfiniSubtitleApi) c680160QfL.getValue(this, kPropertyArr[2]);
        if (infiniSubtitleApi != null) {
            infiniSubtitleApi.a9(i, i2, followerUUID, ((InfiniWindowsPreviewComponent) this.c.getValue(this, kPropertyArr[1])).r5().getData().getUuid());
        }
    }
}

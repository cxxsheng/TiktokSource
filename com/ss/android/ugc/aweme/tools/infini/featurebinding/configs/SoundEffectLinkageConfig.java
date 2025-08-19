package com.ss.android.ugc.aweme.tools.infini.featurebinding.configs;

import X.C1146840fqB;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C721520SBv;
import X.C724850SOq;
import X.InterfaceC680210QfQ;
import X.InterfaceC724840SOp;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class SoundEffectLinkageConfig extends BaseRuleLinkageConfig implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680160QfL d;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.AbsNLETrackSlotLinkageConfig
    public final void LIZ() {
        InterfaceC724840SOp interfaceC724840SOp = (InterfaceC724840SOp) this.d.getValue(this, e[1]);
        if (interfaceC724840SOp != null) {
            interfaceC724840SOp.s10();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SoundEffectLinkageConfig.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SoundEffectLinkageConfig.class, "soundEffectLogicApi", "getSoundEffectLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/soundeffect/ADVEditorSoundEffectLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig
    public final int LJIIIZ() {
        return C724850SOq.LIZ(((InfiniWindowsPreviewApi) this.c.getValue(this, e[0])).r5().getEditor().LIZ.LJIIIZ().LJJJLL().LIZLLL());
    }

    public SoundEffectLinkageConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC724840SOp.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig
    public final void LJFF(String followerUUID) {
        Intrinsics.checkNotNullParameter(followerUUID, "followerUUID");
        InterfaceC724840SOp interfaceC724840SOp = (InterfaceC724840SOp) this.d.getValue(this, e[1]);
        if (interfaceC724840SOp != null) {
            interfaceC724840SOp.an0(followerUUID);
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
            if (!next.LJJLIIIJ()) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it3.hasNext()) {
                NLETrackSlot next2 = it3.next();
                Intrinsics.checkNotNull(next2);
                if (C721520SBv.LJIIZILJ(next2)) {
                    linkedHashSet.add(next2);
                }
            }
        }
        return linkedHashSet;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig
    public final void LJI(int i, int i2, String followerUUID) {
        InterfaceC724840SOp interfaceC724840SOp;
        Intrinsics.checkNotNullParameter(followerUUID, "followerUUID");
        C680150QfK c680150QfK = this.c;
        KProperty<?>[] kPropertyArr = e;
        NLEModel nLEModelLJIIIZ = ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0])).r5().getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        NLETrackSlot nLETrackSlotLIZ = C1146840fqB.LIZ(nLEModelLJIIIZ, followerUUID);
        if (nLETrackSlotLIZ != null && (interfaceC724840SOp = (InterfaceC724840SOp) this.d.getValue(this, kPropertyArr[1])) != null) {
            interfaceC724840SOp.LY(nLETrackSlotLIZ, i, i2);
        }
    }
}

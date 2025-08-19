package com.ss.android.ugc.aweme.tools.infini.featurebinding.configs;

import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C712030Rpe;
import X.C724850SOq;
import X.InterfaceC680210QfQ;
import X.InterfaceC725170SPw;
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
public final class EffectLinkageConfig extends BaseRuleLinkageConfig implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680160QfL d;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EffectLinkageConfig.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EffectLinkageConfig.class, "effectLogicApi", "getEffectLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorEffectLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig
    public final int LJIIIZ() {
        return C724850SOq.LIZ(((InfiniWindowsPreviewApi) this.c.getValue(this, e[0])).r5().getEditor().LIZ.LJIIIZ().LJJJLL().LIZLLL());
    }

    public EffectLinkageConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC725170SPw.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig
    public final void LJFF(String followerUUID) {
        Intrinsics.checkNotNullParameter(followerUUID, "followerUUID");
        InterfaceC725170SPw interfaceC725170SPw = (InterfaceC725170SPw) this.d.getValue(this, e[1]);
        if (interfaceC725170SPw != null) {
            interfaceC725170SPw.iK(followerUUID);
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
            NLETrack nLETrack = (NLETrack) it2.next();
            Intrinsics.checkNotNull(nLETrack);
            if (Intrinsics.areEqual(C712030Rpe.LJIIL(nLETrack), "NORMAL_ADV")) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                linkedHashSet.addAll(arrayListLJJLIIIJLLLLLLLZ);
            }
        }
        return linkedHashSet;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig
    public final void LJI(int i, int i2, String followerUUID) {
        Intrinsics.checkNotNullParameter(followerUUID, "followerUUID");
        ((InfiniWindowsPreviewApi) this.c.getValue(this, e[0])).r5().getEditor().LJI().r5(i, i2, followerUUID);
    }
}

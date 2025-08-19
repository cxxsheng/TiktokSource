package com.ss.android.ugc.aweme.tools.infini.featurebinding.configs;

import X.C680150QfK;
import X.C680170QfM;
import X.C712030Rpe;
import X.C724810SOm;
import X.C724860SOr;
import X.C733600SjL;
import X.InterfaceC680210QfQ;
import X.InterfaceC734140SkD;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi;
import com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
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
public final class TextStickerLinkageConfig extends BaseRuleLinkageConfig implements InterfaceC680210QfQ {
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
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TextStickerLinkageConfig.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TextStickerLinkageConfig.class, "infiniPreviewComponent", "getInfiniPreviewComponent()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig
    public final int LJIIIZ() {
        return C724860SOr.LIZ(((InfiniWindowsPreviewComponent) this.d.getValue(this, e[1])).r5().getEditor().LIZ.LJIIIZ().LJJJLL().LIZLLL());
    }

    public TextStickerLinkageConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewComponent.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig
    public final void LJFF(String followerUUID) {
        List<C733600SjL> listTG;
        ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi;
        List<TextStickerV2> listBu0;
        Object next;
        ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi2;
        Intrinsics.checkNotNullParameter(followerUUID, "followerUUID");
        InterfaceC734140SkD textStickerApi = LJIIJ().hf0().getTextStickerApi();
        Object obj = null;
        if (textStickerApi != null && (listBu0 = textStickerApi.Bu0(null)) != null) {
            Iterator<T> it = listBu0.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((TextStickerV2) next).LLIILII().LIZIZ.getStickerNleUuid(), followerUUID)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            TextStickerV2 textStickerV2 = (TextStickerV2) next;
            if (textStickerV2 != null && (advEditorTextStickerAbilityApi2 = LJIIJ().hf0().getAdvEditorTextStickerAbilityApi()) != null) {
                advEditorTextStickerAbilityApi2.aq(ADVEditorTextStickerAbilityApi.RemoveStickerFrom.TRACK_LINKAGE, textStickerV2, true);
            }
        }
        InterfaceC734140SkD textStickerApi2 = LJIIJ().hf0().getTextStickerApi();
        if (textStickerApi2 != null && (listTG = textStickerApi2.TG()) != null) {
            Iterator<T> it2 = listTG.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((C733600SjL) next2).L.LIZIZ.getUuid(), followerUUID)) {
                    obj = next2;
                    break;
                }
            }
            C733600SjL c733600SjL = (C733600SjL) obj;
            if (c733600SjL != null && (advEditorTextStickerAbilityApi = LJIIJ().hf0().getAdvEditorTextStickerAbilityApi()) != null) {
                advEditorTextStickerAbilityApi.pj(ADVEditorTextStickerAbilityApi.RemoveStickerFrom.TRACK_LINKAGE, c733600SjL);
            }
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
            NLETrackSlot nLETrackSlotLJJLIIIJL = nLETrack.LJJLIIIJL(0);
            if (strLJIJI != null && strLJIJI.length() != 0 && (nLETrackSlotLJJLIIIJL == null || (extra = nLETrackSlotLJJLIIIJL.getExtra("subtitlesId")) == null || extra.length() == 0)) {
                if (Intrinsics.areEqual(strLJIJI, "NATIVE_COMPILE")) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    linkedHashSet.addAll(arrayListLJJLIIIJLLLLLLLZ);
                } else if (Intrinsics.areEqual(strLJIJI, "TEXT_TEMPLATE") && C724810SOm.LIZ()) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = nLETrack.LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                    linkedHashSet.addAll(arrayListLJJLIIIJLLLLLLLZ2);
                }
            }
        }
        return linkedHashSet;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.BaseRuleLinkageConfig
    public final void LJI(int i, int i2, String followerUUID) {
        TextStickerV2 textStickerV2;
        List<C733600SjL> listTG;
        ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi;
        ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi2;
        List<TextStickerV2> listBu0;
        Object next;
        Intrinsics.checkNotNullParameter(followerUUID, "followerUUID");
        InterfaceC734140SkD textStickerApi = LJIIJ().hf0().getTextStickerApi();
        Object obj = null;
        if (textStickerApi != null && (listBu0 = textStickerApi.Bu0(null)) != null) {
            Iterator<T> it = listBu0.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((TextStickerV2) next).LLIILII().LIZIZ.getStickerNleUuid(), followerUUID)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            textStickerV2 = (TextStickerV2) next;
        } else {
            textStickerV2 = null;
        }
        if (textStickerV2 != null && (advEditorTextStickerAbilityApi2 = LJIIJ().hf0().getAdvEditorTextStickerAbilityApi()) != null) {
            advEditorTextStickerAbilityApi2.Fb1(textStickerV2, i, i2, ((InfiniWindowsPreviewComponent) this.d.getValue(this, e[1])).r5().getData().getUuid());
        }
        InterfaceC734140SkD textStickerApi2 = LJIIJ().hf0().getTextStickerApi();
        if (textStickerApi2 != null && (listTG = textStickerApi2.TG()) != null) {
            Iterator<T> it2 = listTG.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((C733600SjL) next2).L.LIZIZ.getUuid(), followerUUID)) {
                    obj = next2;
                    break;
                }
            }
            C733600SjL c733600SjL = (C733600SjL) obj;
            if (c733600SjL != null && (advEditorTextStickerAbilityApi = LJIIJ().hf0().getAdvEditorTextStickerAbilityApi()) != null) {
                advEditorTextStickerAbilityApi.AV0(c733600SjL, i, i2, ((InfiniWindowsPreviewComponent) this.d.getValue(this, e[1])).r5().getData().getUuid());
            }
        }
    }
}

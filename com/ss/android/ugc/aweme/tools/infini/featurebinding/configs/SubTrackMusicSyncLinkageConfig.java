package com.ss.android.ugc.aweme.tools.infini.featurebinding.configs;

import X.C0SZ4;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C713060RrJ;
import X.C721520SBv;
import X.C724850SOq;
import X.C733480Sj9;
import X.C733600SjL;
import X.InterfaceC680210QfQ;
import X.InterfaceC724840SOp;
import X.InterfaceC725170SPw;
import X.InterfaceC732920SiF;
import X.InterfaceC734140SkD;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi;
import com.ss.android.ugc.aweme.tools.infini.core.linkage.AbsNLETrackSlotLinkageConfig;
import com.ss.android.ugc.aweme.tools.infini.core.linkage.NLELinkageChangeType;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackPanelSlotType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class SubTrackMusicSyncLinkageConfig extends AbsNLETrackSlotLinkageConfig implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.AbsNLETrackSlotLinkageConfig
    public final void LIZJ(NLETrackSlot leaderBeforeChange, NLETrackSlot leaderAfterChange, Set<? extends NLETrackSlot> followersBeforeChange, NLEModel nleModelBeforeChange, NLELinkageChangeType leaderChangeType, String actionType) {
        Intrinsics.checkNotNullParameter(leaderBeforeChange, "leaderBeforeChange");
        Intrinsics.checkNotNullParameter(leaderAfterChange, "leaderAfterChange");
        Intrinsics.checkNotNullParameter(followersBeforeChange, "followersBeforeChange");
        Intrinsics.checkNotNullParameter(nleModelBeforeChange, "nleModelBeforeChange");
        Intrinsics.checkNotNullParameter(leaderChangeType, "leaderChangeType");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final EditStickerAdaptApi LJFF() {
        return (EditStickerAdaptApi) this.b.getValue(this, f[0]);
    }

    public final InfiniWindowsPreviewComponent LJI() {
        return (InfiniWindowsPreviewComponent) this.c.getValue(this, f[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SubTrackMusicSyncLinkageConfig.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SubTrackMusicSyncLinkageConfig.class, "infiniPreviewComponent", "getInfiniPreviewComponent()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SubTrackMusicSyncLinkageConfig.class, "effectLogicApi", "getEffectLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorEffectLogicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SubTrackMusicSyncLinkageConfig.class, "soundEffectLogicApi", "getSoundEffectLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/soundeffect/ADVEditorSoundEffectLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public SubTrackMusicSyncLinkageConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewComponent.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC725170SPw.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC724840SOp.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.AbsNLETrackSlotLinkageConfig
    public final Set LIZLLL(NLEModel nleModel, NLETrackSlot leader) {
        Intrinsics.checkNotNullParameter(leader, "leader");
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        return SetsKt__SetsKt.emptySet();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.AbsNLETrackSlotLinkageConfig
    public final Set<NLETrackSlot> LJ(NLETrack leader, NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(leader, "leader");
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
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
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayListLJJLIIIJLLLLLLLZ);
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList2);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.AbsNLETrackSlotLinkageConfig
    public final void LIZIZ(NLETrack leaderBeforeChange, NLETrack leaderAfterChange, Set<? extends NLETrackSlot> followersBeforeChange, NLEModel nleModelBeforeChange) {
        NLETrackSlot next;
        long jLIZLLL;
        NLETrackSlot next2;
        long jLIZLLL2;
        boolean z;
        boolean z2;
        int i;
        InterfaceC732920SiF infoStickerEditApi;
        List<C733600SjL> listTG;
        Object next3;
        ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi;
        List<TextStickerV2> listBu0;
        Object next4;
        ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi2;
        List<TextStickerV2> listBu02;
        Object next5;
        ADVEditorTextStickerAbilityApi advEditorTextStickerAbilityApi3;
        C0SZ4 infoStickerApi;
        List<C733480Sj9> listB60;
        Object next6;
        InterfaceC732920SiF infoStickerEditApi2;
        List<C733480Sj9> listB602;
        Object next7;
        C0SZ4 infoStickerApi2;
        InterfaceC724840SOp interfaceC724840SOp;
        InterfaceC725170SPw interfaceC725170SPw;
        Intrinsics.checkNotNullParameter(leaderBeforeChange, "leaderBeforeChange");
        Intrinsics.checkNotNullParameter(leaderAfterChange, "leaderAfterChange");
        Intrinsics.checkNotNullParameter(followersBeforeChange, "followersBeforeChange");
        Intrinsics.checkNotNullParameter(nleModelBeforeChange, "nleModelBeforeChange");
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = leaderBeforeChange.LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        Integer num = null;
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                long jLIZLLL3 = next.LIZLLL();
                do {
                    NLETrackSlot next8 = it.next();
                    long jLIZLLL4 = next8.LIZLLL();
                    if (jLIZLLL3 < jLIZLLL4) {
                        next = next8;
                        jLIZLLL3 = jLIZLLL4;
                    }
                } while (it.hasNext());
            }
        }
        NLETrackSlot nLETrackSlot = next;
        long j = 0;
        if (nLETrackSlot != null) {
            jLIZLLL = nLETrackSlot.LIZLLL();
        } else {
            jLIZLLL = 0;
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = leaderAfterChange.LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
        Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
        if (!it2.hasNext()) {
            next2 = null;
        } else {
            next2 = it2.next();
            if (it2.hasNext()) {
                long jLIZLLL5 = next2.LIZLLL();
                do {
                    NLETrackSlot next9 = it2.next();
                    long jLIZLLL6 = next9.LIZLLL();
                    if (jLIZLLL5 < jLIZLLL6) {
                        next2 = next9;
                        jLIZLLL5 = jLIZLLL6;
                    }
                } while (it2.hasNext());
            }
        }
        NLETrackSlot nLETrackSlot2 = next2;
        if (nLETrackSlot2 != null) {
            jLIZLLL2 = nLETrackSlot2.LIZLLL();
        } else {
            jLIZLLL2 = 0;
        }
        for (NLETrackSlot nLETrackSlot3 : followersBeforeChange) {
            boolean z3 = true;
            if (nLETrackSlot3.LJ() < jLIZLLL2 && jLIZLLL2 - nLETrackSlot3.LJ() >= 100000) {
                z = false;
            } else {
                z = true;
            }
            if (((nLETrackSlot3.LJ() < jLIZLLL2 && nLETrackSlot3.LIZLLL() > jLIZLLL2) || (nLETrackSlot3.LIZLLL() == jLIZLLL && nLETrackSlot3.LJ() == j)) && !z) {
                z2 = true;
            } else {
                z2 = false;
                if (z || 0 != 0) {
                }
                num = null;
                j = 0;
            }
            TrackPanelSlotType trackPanelSlotTypeLIZIZ = ADVEditorExtKt.LIZIZ(nleModelBeforeChange, nLETrackSlot3);
            if (trackPanelSlotTypeLIZIZ == null) {
                i = -1;
            } else {
                i = C713060RrJ.LIZ[trackPanelSlotTypeLIZIZ.ordinal()];
            }
            switch (i) {
                case -1:
                    break;
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    if (z) {
                        InterfaceC725170SPw interfaceC725170SPw2 = (InterfaceC725170SPw) this.d.getValue(this, f[2]);
                        if (interfaceC725170SPw2 != null) {
                            interfaceC725170SPw2.iK(nLETrackSlot3.getUUID());
                            break;
                        } else {
                            break;
                        }
                    } else if (!z2 || (interfaceC725170SPw = (InterfaceC725170SPw) this.d.getValue(this, f[2])) == null) {
                        break;
                    } else {
                        String uuid = nLETrackSlot3.getUUID();
                        Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                        interfaceC725170SPw.Zq0(C724850SOq.LIZ(nLETrackSlot3.LJIIJJI()), C724850SOq.LIZ(jLIZLLL2), uuid);
                        break;
                    }
                    break;
                case 2:
                    if (C721520SBv.LJIIZILJ(nLETrackSlot3)) {
                        if ((C724850SOq.LIZ(nLETrackSlot3.LJ()) != C724850SOq.LIZ(nleModelBeforeChange.LJJJLL().LJ()) && nLETrackSlot3.LJIIJJI() != -2) || (C724850SOq.LIZ(nLETrackSlot3.LIZLLL()) != C724850SOq.LIZ(nleModelBeforeChange.LJJJLL().LIZLLL()) && nLETrackSlot3.LIZIZ() != -2)) {
                            z3 = false;
                        }
                        if (z3) {
                            InterfaceC724840SOp interfaceC724840SOp2 = (InterfaceC724840SOp) this.e.getValue(this, f[3]);
                            if (interfaceC724840SOp2 != null) {
                                interfaceC724840SOp2.sX0(nLETrackSlot3, 0L, C724850SOq.LIZ(leaderAfterChange.LIZLLL()), false);
                                break;
                            } else {
                                break;
                            }
                        } else if (z) {
                            InterfaceC724840SOp interfaceC724840SOp3 = (InterfaceC724840SOp) this.e.getValue(this, f[3]);
                            if (interfaceC724840SOp3 != null) {
                                String uuid2 = nLETrackSlot3.getUUID();
                                Intrinsics.checkNotNullExpressionValue(uuid2, "getUUID(...)");
                                interfaceC724840SOp3.an0(uuid2);
                                break;
                            } else {
                                break;
                            }
                        } else if (!z2 || (interfaceC724840SOp = (InterfaceC724840SOp) this.e.getValue(this, f[3])) == null) {
                            break;
                        } else {
                            interfaceC724840SOp.sX0(nLETrackSlot3, C724850SOq.LIZ(nLETrackSlot3.LJIIJJI()), C724850SOq.LIZ(jLIZLLL2), true);
                            break;
                        }
                    } else {
                        break;
                    }
                    break;
                case 3:
                    if (z) {
                        C0SZ4 infoStickerApi3 = LJFF().hf0().getInfoStickerApi();
                        if (infoStickerApi3 != null && (listB602 = infoStickerApi3.b60()) != null) {
                            Iterator<T> it3 = listB602.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next7 = it3.next();
                                    if (Intrinsics.areEqual(((C733480Sj9) next7).L.LIZIZ.getStickerUuid(), nLETrackSlot3.getUUID())) {
                                    }
                                } else {
                                    next7 = num;
                                }
                            }
                            C733480Sj9 c733480Sj9 = (C733480Sj9) next7;
                            if (c733480Sj9 != null && (infoStickerApi2 = LJFF().hf0().getInfoStickerApi()) != null) {
                                infoStickerApi2.Zn(c733480Sj9, false);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else if (z2 && (infoStickerApi = LJFF().hf0().getInfoStickerApi()) != null && (listB60 = infoStickerApi.b60()) != null) {
                        Iterator<T> it4 = listB60.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                next6 = it4.next();
                                if (Intrinsics.areEqual(((C733480Sj9) next6).L.LIZIZ.getStickerUuid(), nLETrackSlot3.getUUID())) {
                                }
                            } else {
                                next6 = num;
                            }
                        }
                        C733480Sj9 c733480Sj92 = (C733480Sj9) next6;
                        if (c733480Sj92 != null && (infoStickerEditApi2 = LJFF().hf0().getInfoStickerEditApi()) != null) {
                            int iLIZ = C724850SOq.LIZ(nLETrackSlot3.LJIIJJI());
                            int iLIZ2 = C724850SOq.LIZ(jLIZLLL2);
                            LJI().r5().getData().getUuid();
                            infoStickerEditApi2.TZ0(c733480Sj92, iLIZ, iLIZ2);
                            break;
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                    break;
                case 4:
                    if (z) {
                        InterfaceC734140SkD textStickerApi = LJFF().hf0().getTextStickerApi();
                        if (textStickerApi != null && (listBu02 = textStickerApi.Bu0(num)) != null) {
                            Iterator<T> it5 = listBu02.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    next5 = it5.next();
                                    if (Intrinsics.areEqual(((TextStickerV2) next5).LLIILII().LIZIZ.getStickerNleUuid(), nLETrackSlot3.getUUID())) {
                                    }
                                } else {
                                    next5 = num;
                                }
                            }
                            TextStickerV2 textStickerV2 = (TextStickerV2) next5;
                            if (textStickerV2 != null && (advEditorTextStickerAbilityApi3 = LJFF().hf0().getAdvEditorTextStickerAbilityApi()) != null) {
                                advEditorTextStickerAbilityApi3.aq(ADVEditorTextStickerAbilityApi.RemoveStickerFrom.TRACK_LINKAGE, textStickerV2, true);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else if (z2) {
                        InterfaceC734140SkD textStickerApi2 = LJFF().hf0().getTextStickerApi();
                        if (textStickerApi2 != null && (listBu0 = textStickerApi2.Bu0(num)) != null) {
                            Iterator<T> it6 = listBu0.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    next4 = it6.next();
                                    if (Intrinsics.areEqual(((TextStickerV2) next4).LLIILII().LIZIZ.getStickerNleUuid(), nLETrackSlot3.getUUID())) {
                                    }
                                } else {
                                    next4 = num;
                                }
                            }
                            TextStickerV2 textStickerV22 = (TextStickerV2) next4;
                            if (textStickerV22 != null && (advEditorTextStickerAbilityApi2 = LJFF().hf0().getAdvEditorTextStickerAbilityApi()) != null) {
                                advEditorTextStickerAbilityApi2.Fb1(textStickerV22, C724850SOq.LIZ(nLETrackSlot3.LJIIJJI()), C724850SOq.LIZ(jLIZLLL2), LJI().r5().getData().getUuid());
                            }
                        }
                        InterfaceC734140SkD textStickerApi3 = LJFF().hf0().getTextStickerApi();
                        if (textStickerApi3 != null && (listTG = textStickerApi3.TG()) != null) {
                            Iterator<T> it7 = listTG.iterator();
                            while (true) {
                                if (it7.hasNext()) {
                                    next3 = it7.next();
                                    if (Intrinsics.areEqual(((C733600SjL) next3).L.LIZIZ.getUuid(), nLETrackSlot3.getUUID())) {
                                    }
                                } else {
                                    next3 = num;
                                }
                            }
                            C733600SjL c733600SjL = (C733600SjL) next3;
                            if (c733600SjL != null && (advEditorTextStickerAbilityApi = LJFF().hf0().getAdvEditorTextStickerAbilityApi()) != null) {
                                advEditorTextStickerAbilityApi.AV0(c733600SjL, C724850SOq.LIZ(nLETrackSlot3.LJIIJJI()), C724850SOq.LIZ(jLIZLLL2), LJI().r5().getData().getUuid());
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                    break;
                case 5:
                case 6:
                    if (z) {
                        InterfaceC732920SiF infoStickerEditApi3 = LJFF().hf0().getInfoStickerEditApi();
                        if (infoStickerEditApi3 != null) {
                            String uuid3 = nLETrackSlot3.getUUID();
                            Intrinsics.checkNotNullExpressionValue(uuid3, "getUUID(...)");
                            infoStickerEditApi3.kW(uuid3, LJI().r5().getData().getUuid());
                            break;
                        } else {
                            break;
                        }
                    } else if (!z2 || (infoStickerEditApi = LJFF().hf0().getInfoStickerEditApi()) == null) {
                        break;
                    } else {
                        String uuid4 = nLETrackSlot3.getUUID();
                        Intrinsics.checkNotNullExpressionValue(uuid4, "getUUID(...)");
                        infoStickerEditApi.Ai(C724850SOq.LIZ(nLETrackSlot3.LJIIJJI()), C724850SOq.LIZ(jLIZLLL2), uuid4, LJI().r5().getData().getUuid());
                        break;
                    }
                    break;
            }
            num = null;
            j = 0;
        }
    }
}

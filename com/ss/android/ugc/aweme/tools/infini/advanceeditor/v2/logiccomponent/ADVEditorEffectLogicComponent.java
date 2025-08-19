package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent;

import X.C0SPE;
import X.C0SQZ;
import X.C0SRO;
import X.C0SRQ;
import X.C0SRW;
import X.C0U8K;
import X.C1G59;
import X.C2268221DjV;
import X.C384290EvI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C694510R5y;
import X.C712040Rpf;
import X.C714730Ru0;
import X.C718060RzN;
import X.C721190SAo;
import X.C722920SHf;
import X.InterfaceC1826070xVi;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC700170RRs;
import X.InterfaceC724950SPa;
import X.InterfaceC725170SPw;
import X.InterfaceC725530SRg;
import X.InterfaceC741680SwN;
import android.app.Application;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportEffect;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageAdvanceEditEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.EditMode;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectSourceType;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorEffectLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import com.ss.ugc.android.editor.core.listener.ActionType;
import com.ss.ugc.android.editor.track.widget.TrackStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes10.dex */
public final class ADVEditorEffectLogicComponent extends LogicComponent<InterfaceC725170SPw> implements InterfaceC725170SPw, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final MutableSharedFlow<C714730Ru0> j;
    public final Function5<Long, Long, String, Effect, Boolean, Integer> k;
    public Effect l;

    /* renamed from: m, reason: collision with root package name */
    public C0U8K f13142m;
    public final MutableLiveData<NLETrack> n;
    public final Lazy o;
    public final Lazy p;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "ADVEditorEffectLogicComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    @Override // X.InterfaceC725170SPw
    public final Effect ni1() {
        return this.l;
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.e.getValue(this, q[4]);
    }

    public final C0SRW s0() {
        return (C0SRW) this.i.getValue(this, q[8]);
    }

    public final InterfaceC1826070xVi t0() {
        return (InterfaceC1826070xVi) this.c.getValue(this, q[1]);
    }

    public final InterfaceC725530SRg u0() {
        return (InterfaceC725530SRg) this.h.getValue(this, q[7]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C0U8K c0u8k = this.f13142m;
        if (c0u8k != null) {
            t0().RM().LLLLLJLJLL(c0u8k);
        }
        ik().r5().getEditor().LJIJJ.invoke().LJIIJ().L0((INLEListenerCommon) this.o.getValue());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorEffectLogicComponent.class, "legacyLogicApi", "getLegacyLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorLegacyApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorEffectLogicComponent.class, "effectDataApi", "getEffectDataApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorEffectDataApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ADVEditorEffectLogicComponent.class, "effectPanelApi", "getEffectPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorEffectPanelApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ADVEditorEffectLogicComponent.class, "advEditorLegacyApi", "getAdvEditorLegacyApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorLegacyApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ADVEditorEffectLogicComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ADVEditorEffectLogicComponent.class, "bottomBarApi", "getBottomBarApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorBottomBarAPIV2;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ADVEditorEffectLogicComponent.class, "advanceTrackApi", "getAdvanceTrackApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorTrackPanelAPI;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ADVEditorEffectLogicComponent.class, "effectMonitorApi", "getEffectMonitorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorEffectMonitorApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ADVEditorEffectLogicComponent.class, "compatEffectLogicApi", "getCompatEffectLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/CompatADVEditorEffectLogicApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(ADVEditorEffectLogicComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl10);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
    }

    @Override // X.InterfaceC725170SPw
    public final void Xg0() {
        String uuid;
        EditPageAdvanceEditEffectMobModel editPageAdvanceEditEffectMobModelLIZ;
        NLETrack value = this.n.getValue();
        if (value == null) {
            return;
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        NLENode nLENode = (NLENode) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ);
        if (nLENode != null && (uuid = nLENode.getUUID()) != null) {
            Pair<Long, Long> playTimeInTrack = ik().r5().getEditor().LJIIJ().LJJLIIIIJ().LJJIJ().getPlayTimeInTrack();
            InterfaceC725530SRg interfaceC725530SRgU0 = u0();
            C712040Rpf c712040RpfLJ = ik().r5().getEditor().LJI().LJ(uuid);
            if (c712040RpfLJ != null) {
                editPageAdvanceEditEffectMobModelLIZ = C0SQZ.LIZ(c712040RpfLJ);
            } else {
                editPageAdvanceEditEffectMobModelLIZ = null;
            }
            interfaceC725530SRgU0.X20(editPageAdvanceEditEffectMobModelLIZ);
            if (!ep(playTimeInTrack.getFirst().longValue() * 1000, playTimeInTrack.getSecond().longValue() * 1000, uuid)) {
                return;
            }
            ik().r5().getEditor().LJIIZILJ().beginTransaction();
            Zq0(playTimeInTrack.getFirst().longValue(), playTimeInTrack.getSecond().longValue(), uuid);
            ik().r5().getEditor().LJIIZILJ().endTransaction();
            ik().r5().getEditor().LJIIZILJ().LJLZ(null, null, ActionType.EDIT_ADV_EFFECT.getNameId());
            x0(uuid);
        }
    }

    @Override // X.InterfaceC725170SPw
    public final void lt0() {
        String uuid;
        long jOp0;
        if (C0SRQ.LIZLLL(ik())) {
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f110322);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ADVEditorSupportEffect.LIZ.getClass();
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(ADVEditorSupportEffect.LIZ().LJI())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            CreativeStyleToastFactory.LIZJ(applicationLIZIZ, str);
            return;
        }
        NLETrack value = this.n.getValue();
        if (value == null) {
            return;
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        NLENode nLENode = (NLENode) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ);
        if (nLENode != null && (uuid = nLENode.getUUID()) != null) {
            InterfaceC741680SwN interfaceC741680SwNR5 = ik().r5();
            INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI = interfaceC741680SwNR5.getEditor().LJI();
            C712040Rpf c712040RpfLJ = iNLEEffectEditorRuntimeLJI.LJ(uuid);
            if (c712040RpfLJ == null) {
                return;
            }
            long j = c712040RpfLJ.LIZLLL;
            if (j == -2) {
                jOp0 = ik().Op0();
            } else {
                jOp0 = j * 1000;
            }
            if (!ep(c712040RpfLJ.LIZJ * 1000, jOp0, null)) {
                return;
            }
            String strB5 = iNLEEffectEditorRuntimeLJI.b5(c712040RpfLJ.LIZ());
            interfaceC741680SwNR5.getEditor().LJIIZILJ().LJLZ(null, null, ActionType.COPY_ADV_EFFECT.getNameId());
            x0(strB5);
            EditPageAdvanceEditEffectMobModel editPageAdvanceEditEffectMobModelLIZ = C0SQZ.LIZ(c712040RpfLJ);
            interfaceC741680SwNR5.getData().getAdvanceEditEffectData().getAdvanceEditEffectList().add(editPageAdvanceEditEffectMobModelLIZ);
            C694510R5y c694510R5yCK0 = s0().cK0();
            if ((c694510R5yCK0 instanceof C694510R5y) && c694510R5yCK0 != null) {
                C0SRW.I1.getClass();
                c694510R5yCK0.LJFF(TuplesKt.to(null, 1));
            }
            u0().lZ(editPageAdvanceEditEffectMobModelLIZ);
        }
    }

    @Override // X.InterfaceC725170SPw
    public final void oD() {
        String uuid;
        EditPageAdvanceEditEffectMobModel editPageAdvanceEditEffectMobModelLIZ;
        NLETrack value = this.n.getValue();
        if (value == null) {
            return;
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        NLENode nLENode = (NLENode) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ);
        if (nLENode != null && (uuid = nLENode.getUUID()) != null) {
            InterfaceC725530SRg interfaceC725530SRgU0 = u0();
            C712040Rpf c712040RpfLJ = ik().r5().getEditor().LJI().LJ(uuid);
            if (c712040RpfLJ != null) {
                editPageAdvanceEditEffectMobModelLIZ = C0SQZ.LIZ(c712040RpfLJ);
            } else {
                editPageAdvanceEditEffectMobModelLIZ = null;
            }
            interfaceC725530SRgU0.Of0(editPageAdvanceEditEffectMobModelLIZ);
            if (!ep(0L, ik().Op0(), uuid)) {
                return;
            }
            ik().r5().getEditor().LJIIZILJ().beginTransaction();
            Zq0(0L, -2L, uuid);
            ik().r5().getEditor().LJIIZILJ().endTransaction();
            ik().r5().getEditor().LJIIZILJ().LJLZ(null, null, ActionType.EDIT_ADV_EFFECT.getNameId());
            x0(uuid);
        }
    }

    @Override // X.InterfaceC725170SPw
    public final void CH() {
        String uuid;
        NLETrack value = this.n.getValue();
        if (value == null) {
            return;
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJJLIIIJLLLLLLLZ, 10));
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getUUID());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        InterfaceC741680SwN interfaceC741680SwNR5 = ik().r5();
        INLEEffectEditorRuntime iNLEEffectEditorRuntimeLJI = interfaceC741680SwNR5.getEditor().LJI();
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = value.LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
        NLENode nLENode = (NLENode) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ2);
        if (nLENode == null || (uuid = nLENode.getUUID()) == null) {
            uuid = "";
        }
        C712040Rpf c712040RpfLJ = iNLEEffectEditorRuntimeLJI.LJ(uuid);
        interfaceC741680SwNR5.getEditor().LJIIZILJ().beginTransaction();
        interfaceC741680SwNR5.getEditor().LJI().LJIILLIIL(strArr);
        interfaceC741680SwNR5.getEditor().LJIIZILJ().endTransaction();
        EditPageAdvanceEditEffectMobModel editPageAdvanceEditEffectMobModel = null;
        interfaceC741680SwNR5.getEditor().LJIIZILJ().LJLZ(null, null, ActionType.DELETE_ADV_EFFECT.getNameId());
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = q;
        NLEEditorContext nLEEditorContextF40 = ((ADVEditorLegacyApi) c680150QfK.getValue(this, kPropertyArr[0])).f40();
        NLETrackType nLETrackType = NLETrackType.EFFECT;
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ3 = value.LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ3, "getSlots(...)");
        C722920SHf.LJIJI(nLEEditorContextF40, "delete_slot_event", new C721190SAo(nLETrackType, value, (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ3)));
        ((InterfaceC724950SPa) this.f.getValue(this, kPropertyArr[5])).Pr(BottomBarMenu.EFFECT, null);
        this.n.setValue(null);
        this.l = null;
        if (c712040RpfLJ != null) {
            List<EditPageAdvanceEditEffectMobModel> advanceEditEffectList = interfaceC741680SwNR5.getData().getAdvanceEditEffectData().getAdvanceEditEffectList();
            ListIterator<EditPageAdvanceEditEffectMobModel> listIterator = advanceEditEffectList.listIterator(advanceEditEffectList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                EditPageAdvanceEditEffectMobModel editPageAdvanceEditEffectMobModelPrevious = listIterator.previous();
                EditPageAdvanceEditEffectMobModel editPageAdvanceEditEffectMobModel2 = editPageAdvanceEditEffectMobModelPrevious;
                if (Intrinsics.areEqual(editPageAdvanceEditEffectMobModel2.getEffectId(), c712040RpfLJ.LJI) && Intrinsics.areEqual(editPageAdvanceEditEffectMobModel2.getCategoryName(), c712040RpfLJ.LJIIIZ)) {
                    editPageAdvanceEditEffectMobModel = editPageAdvanceEditEffectMobModelPrevious;
                    break;
                }
            }
            EditPageAdvanceEditEffectMobModel editPageAdvanceEditEffectMobModel3 = editPageAdvanceEditEffectMobModel;
            if (editPageAdvanceEditEffectMobModel3 != null) {
                interfaceC741680SwNR5.getData().getAdvanceEditEffectData().getAdvanceEditEffectList().remove(editPageAdvanceEditEffectMobModel3);
                u0().hR0(editPageAdvanceEditEffectMobModel3.getEffectId(), editPageAdvanceEditEffectMobModel3.getEffectName(), "click_delete_button");
            }
        }
    }

    @Override // X.InterfaceC725170SPw
    public final void n21() {
        String uuid;
        C712040Rpf c712040RpfLJ;
        boolean z;
        NLETrack value = this.n.getValue();
        if (value == null) {
            return;
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = value.LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        NLENode nLENode = (NLENode) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ);
        if (nLENode == null || (uuid = nLENode.getUUID()) == null || (c712040RpfLJ = ik().r5().getEditor().LJI().LJ(uuid)) == null) {
            return;
        }
        String str = c712040RpfLJ.LJI;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = c712040RpfLJ.LIZ;
        String str4 = c712040RpfLJ.LJ;
        if (str4 == null) {
            str4 = "";
        }
        Effect effect = new Effect(str3, new ArrayList(), null, "", "", str, new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, c712040RpfLJ.LJFF, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", str4, false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        Integer num = c712040RpfLJ.LJIILL;
        if (num != null && num.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            effect.setTypes(CollectionsKt__CollectionsJVMKt.listOf(ADVEditorEffectSourceType.PREFAB_EFFECT.getSource()));
        } else {
            Integer num2 = c712040RpfLJ.LJIILL;
            if (num2 != null && num2.intValue() == 2) {
                effect.setTypes(CollectionsKt__CollectionsJVMKt.listOf(ADVEditorEffectSourceType.AMAZING_FEATURE.getSource()));
            }
        }
        this.l = effect;
        C0SRO c0sro = (C0SRO) this.d.getValue(this, q[2]);
        String str5 = c712040RpfLJ.LJIIIZ;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = c712040RpfLJ.LJI;
        if (str6 != null) {
            str2 = str6;
        }
        c0sro.aA(str5, str2);
        u0().qG(effect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0RRs, X.0U8K] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = q;
        C722920SHf.LIZIZ(((ADVEditorLegacyApi) c680150QfK.getValue(this, kPropertyArr[0])).f40(), "selected_track_slot_event").observe(this, new C384290EvI(new ALambdaS901S0100000_17(this, 291)));
        InterfaceC741680SwN interfaceC741680SwNR5 = ik().r5();
        interfaceC741680SwNR5.getEditor().LJI().LIZ().LIZLLL();
        LiveData<C714730Ru0> liveDataLIZIZ = interfaceC741680SwNR5.getEditor().LJI().LIZ().LIZIZ(20);
        if (liveDataLIZIZ != null) {
            liveDataLIZIZ.observe(this, new C384290EvI(new ALambdaS892S0100000_8(this, 385)));
        }
        interfaceC741680SwNR5.getEditor().LJIJJ.invoke().LJIIJ().P0((INLEListenerCommon) this.o.getValue());
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), Dispatchers.getMain().getImmediate(), null, new ADVEditorEffectLogicComponent$initMessageCenter$2(this, null), 2, null);
        t0().Df0(this.k);
        t0().RM().LIZLLL();
        ?? r1 = new InterfaceC700170RRs() { // from class: X.0U8K
            @Override // X.InterfaceC700170RRs
            public final int getPriority() {
                return C700190RRu.LIZ();
            }

            @Override // X.InterfaceC700170RRs
            public final StickerHandleResponse LJJIJLIJ(C0RFV chain, C0R8K session) {
                Effect effect;
                String strLIZJ;
                String effectId;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(chain, "chain");
                Effect effectLIZ = session.LIZ();
                ADVEditorEffectLogicComponent aDVEditorEffectLogicComponent = this.a;
                C700680RTr c700680RTrLLJZ = ((C0SRO) aDVEditorEffectLogicComponent.d.getValue(aDVEditorEffectLogicComponent, ADVEditorEffectLogicComponent.q[2])).LLJZ();
                String effectId2 = null;
                if (c700680RTrLLJZ != null) {
                    effect = c700680RTrLLJZ.LIZ;
                } else {
                    effect = null;
                }
                if (!Intrinsics.areEqual(effectLIZ, effect) && (session instanceof C700330RSi)) {
                    return new StickerHandleResponse(-2);
                }
                StickerHandleResponse stickerHandleResponseLIZ = chain.LIZ(session);
                if (effectLIZ != null) {
                    strLIZJ = C765280TtL.LIZJ(effectLIZ);
                } else {
                    strLIZJ = null;
                }
                C756220Tej.LIZ(40, strLIZJ);
                if (effectLIZ != null) {
                    effectId = effectLIZ.getEffectId();
                } else {
                    effectId = null;
                }
                C756220Tej.LIZ(22, effectId);
                if (effectLIZ != null) {
                    effectId2 = effectLIZ.getEffectId();
                }
                C756220Tej.LIZ(7, effectId2);
                if (effectLIZ != null) {
                    C0SRQ.LJI(effectLIZ);
                }
                return stickerHandleResponseLIZ;
            }
        };
        t0().RM().c(r1);
        this.f13142m = r1;
        C718060RzN c718060RzN = C718060RzN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(u0().hashCode());
        sb.append(' ');
        sb.append(t0().hashCode());
        C1G59.LJIILIIL(c718060RzN, StringBuilderCache.release(sb));
        s0().Bi0();
        s0().Gk();
        ((C0SRO) this.d.getValue(this, kPropertyArr[2])).t50();
        if (this.a.LIZLLL(C0SRO.class)) {
            whenReadyOrThrowInternal(this.a, C0SRO.class, new ALambdaS901S0100000_17(this, 292));
        }
    }

    public final void x0(String str) {
        C680160QfL c680160QfL = this.g;
        KProperty<?>[] kPropertyArr = q;
        C0SPE c0spe = (C0SPE) c680160QfL.getValue(this, kPropertyArr[6]);
        if (c0spe != null) {
            c0spe.oh1(EditMode.EFFECT);
            ((ADVEditorLegacyApi) this.b.getValue(this, kPropertyArr[0])).f40();
            c0spe.EG0(str, TrackStyle.CLIP);
        }
    }

    @Override // X.InterfaceC725170SPw
    public final void iK(String str) {
        if (str == null) {
            return;
        }
        InterfaceC741680SwN interfaceC741680SwNR5 = ik().r5();
        C712040Rpf c712040RpfLJ = interfaceC741680SwNR5.getEditor().LJI().LJ(str);
        if (c712040RpfLJ != null) {
            interfaceC741680SwNR5.getEditor().LJI().y5(str);
            List<EditPageAdvanceEditEffectMobModel> advanceEditEffectList = interfaceC741680SwNR5.getData().getAdvanceEditEffectData().getAdvanceEditEffectList();
            ListIterator<EditPageAdvanceEditEffectMobModel> listIterator = advanceEditEffectList.listIterator(advanceEditEffectList.size());
            while (listIterator.hasPrevious()) {
                EditPageAdvanceEditEffectMobModel editPageAdvanceEditEffectMobModelPrevious = listIterator.previous();
                EditPageAdvanceEditEffectMobModel editPageAdvanceEditEffectMobModel = editPageAdvanceEditEffectMobModelPrevious;
                if (Intrinsics.areEqual(editPageAdvanceEditEffectMobModel.getEffectId(), c712040RpfLJ.LJI) && Intrinsics.areEqual(editPageAdvanceEditEffectMobModel.getCategoryName(), c712040RpfLJ.LJIIIZ)) {
                    if (editPageAdvanceEditEffectMobModelPrevious != null) {
                        interfaceC741680SwNR5.getData().getAdvanceEditEffectData().getAdvanceEditEffectList().remove(editPageAdvanceEditEffectMobModelPrevious);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public ADVEditorEffectLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, ADVEditorLegacyApi.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC1826070xVi.class);
        this.d = C680170QfM.LIZ(diContainer, C0SRO.class);
        C680170QfM.LIZ(diContainer, ADVEditorLegacyApi.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC724950SPa.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0SPE.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC725530SRg.class);
        this.i = C680170QfM.LIZ(diContainer, C0SRW.class);
        C680170QfM.LIZ(diContainer, CreationData.class);
        this.j = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.k = new Function5<Long, Long, String, Effect, Boolean, Integer>() { // from class: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorEffectLogicComponent$setSticker$1
            {
                super(5);
            }

            /* JADX WARN: Removed duplicated region for block: B:111:0x0320  */
            @Override // kotlin.jvm.functions.Function5
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.lang.Integer invoke(java.lang.Long r22, java.lang.Long r23, java.lang.String r24, com.ss.android.ugc.effectmanager.effect.model.Effect r25, java.lang.Boolean r26) {
                /*
                    Method dump skipped, instructions count: 833
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorEffectLogicComponent$setSticker$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
        this.n = new MutableLiveData<>();
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 397));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 396));
    }

    @Override // X.InterfaceC725170SPw
    public final void Zq0(long j, long j2, String slotUuid) {
        Intrinsics.checkNotNullParameter(slotUuid, "slotUuid");
        ik().r5().getEditor().LJI().r5(j, j2, slotUuid);
    }

    @Override // X.InterfaceC725170SPw
    public final boolean ep(long j, long j2, String str) {
        if (C0SRQ.LJIIIIZZ(ik(), j, j2, str)) {
            return true;
        }
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f110323);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ADVEditorSupportEffect.LIZ.getClass();
        String str2 = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(ADVEditorSupportEffect.LIZJ())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        CreativeStyleToastFactory.LIZJ(applicationLIZIZ, str2);
        return false;
    }
}

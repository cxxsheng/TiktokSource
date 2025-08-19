package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.mention.restore;

import X.AbstractC734420Skf;
import X.C0TMS;
import X.C418520GMl;
import X.C680150QfK;
import X.C680170QfM;
import X.C737240SpD;
import X.C737390SpS;
import X.C737920SqJ;
import X.C739250SsS;
import X.C739410Ssi;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC727360SYh;
import X.InterfaceC732660Shp;
import X.InterfaceC734140SkD;
import X.InterfaceC737420SpV;
import X.InterfaceC737480Spb;
import X.InterfaceC738150Sqg;
import X.InterfaceC738680SrX;
import android.content.Context;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS146S1200000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class MentionStickerRestoreComponent extends LogicComponent<InterfaceC737420SpV> implements InterfaceC737420SpV, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final FragmentActivity b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final C680150QfK h;
    public final Lazy i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final MentionStickerRestoreComponent l;

    /* renamed from: m, reason: collision with root package name */
    public final String f13939m;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.l;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f13939m;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.j.getValue(this, n[1]);
    }

    public final InterfaceC738680SrX t0() {
        return (InterfaceC738680SrX) this.f.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MentionStickerRestoreComponent.class, "previewApiDelegate", "getPreviewApiDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IPreviewApiDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MentionStickerRestoreComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MentionStickerRestoreComponent.class, "editData", "getEditData()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditDataDelegate;", 0);
        Reflection.property1(propertyReference1Impl3);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC737420SpV
    public final void LJIIZILJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        s0(context, null);
        u0(context, null, C0TMS.LJIIJJI(jy().LIZLLL().mo829if(), C737390SpS.LIZIZ(t0().getType()), InteractTrackPage.TRACK_PAGE_EDIT));
    }

    @Override // X.InterfaceC737420SpV
    public final void R4(String packUuid) {
        InteractStickerData interactStickerData;
        List<InteractStickerStruct> pluginStickerStructs;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        s0(this.b, packUuid);
        InfiniPackStickerData infiniPackStickerDataLIZLLL = jy().LIZLLL().LJZ().LIZLLL(packUuid);
        if (infiniPackStickerDataLIZLLL != null && (interactStickerData = infiniPackStickerDataLIZLLL.getInteractStickerData()) != null && (pluginStickerStructs = interactStickerData.getPluginStickerStructs()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : pluginStickerStructs) {
                if (((InteractStickerStruct) obj).getType() == C737390SpS.LIZIZ(t0().getType())) {
                    arrayList.add(obj);
                }
            }
            u0(this.b, packUuid, arrayList);
        }
    }

    @Override // X.InterfaceC737420SpV
    public final void E1(String pack, List<? extends InteractStickerStruct> structs) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(structs, "structs");
        ArrayList arrayList = new ArrayList();
        for (Object obj : structs) {
            if (((InteractStickerStruct) obj).getType() == C737390SpS.LIZIZ(t0().getType())) {
                arrayList.add(obj);
            }
        }
        u0(this.b, pack, arrayList);
    }

    public MentionStickerRestoreComponent(ObjectContainer diContainer, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = diContainer;
        this.b = activity;
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC734140SkD.class);
        this.d = GamoraAlsExtKt.LIZ(this, InterfaceC727360SYh.class);
        this.e = GamoraAlsExtKt.LIZ(this, InterfaceC738150Sqg.class);
        this.f = GamoraAlsExtKt.LIZ(this, InterfaceC738680SrX.class);
        this.g = GamoraAlsExtKt.LIZ(this, InterfaceC737480Spb.class);
        this.h = C680170QfM.LIZ(diContainer, IPreviewApiDelegate.class);
        this.i = GamoraAlsExtKt.LIZ(this, InterfaceC732660Shp.class);
        this.j = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.k = C680170QfM.LIZ(diContainer, IEditDataDelegate.class);
        this.l = this;
        this.f13939m = "MentionStickerRestoreComponent";
    }

    public final void s0(Context context, String str) {
        if (C737240SpD.LIZJ(jy().LIZLLL())) {
            IEditDataDelegate editData = jy().LIZLLL();
            Intrinsics.checkNotNullParameter(editData, "editData");
            if (editData.LJLLILLLL().Ai()) {
                ((InterfaceC727360SYh) this.d.getValue()).P91(new C737920SqJ(SystemClock.elapsedRealtime(), new AbstractC734420Skf() { // from class: X.0Slp
                }));
                return;
            } else {
                ((InterfaceC737480Spb) this.g.getValue()).LF0("1230232", new ALambdaS901S0100000_17(this, 931));
                return;
            }
        }
        if (!jy().LIZLLL().LJLLILLLL().LJIIIIZZ()) {
            ArrayList<C739410Ssi> arrayListM0 = jy().LIZLLL().LJLLLL().M0();
            if (arrayListM0 != null) {
                Iterator<C739410Ssi> it = arrayListM0.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    it.next();
                    z = true;
                }
                if (!z) {
                    return;
                }
            } else {
                return;
            }
        }
        IEditDataDelegate iEditDataDelegateLIZLLL = jy().LIZLLL();
        if (!iEditDataDelegateLIZLLL.LJLLILLLL().LJIJ() && !iEditDataDelegateLIZLLL.LJLLILLLL().LJIIJ() && !iEditDataDelegateLIZLLL.LJLLILLLL().tf() && !iEditDataDelegateLIZLLL.LJLLILLLL().LJJIIJ()) {
            ToolsLogUtil.d(C418520GMl.LIZIZ, "MentionStickerRestoreComponent.kt, addMentionSticker, sticker load, panel=infostickerv2");
            ((InterfaceC737480Spb) this.g.getValue()).D00("1230232", new ALambdaS146S1200000_17(this, context, str, 16));
        }
        ToolsLogUtil.d(C418520GMl.LIZIZ, "MentionStickerRestoreComponent.kt, addPropMentionSticker, sticker load, panel=infostickerv2");
        ((InterfaceC737480Spb) this.g.getValue()).D00("1230232", new ALambdaS146S1200000_17(this, context, str, 17));
    }

    public final void u0(Context context, String str, List list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(list);
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.0Spe
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ((InteractStickerStruct) obj).getIndex() - ((InteractStickerStruct) obj2).getIndex();
                }
            });
            Triple<Integer, Integer, int[]> previewInfo = ((IPreviewApiDelegate) this.h.getValue(this, n[0])).getPreviewInfo();
            previewInfo.getFirst().intValue();
            previewInfo.getSecond().intValue();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InteractStickerStruct interactStickerStruct = (InteractStickerStruct) it.next();
                InterfaceC738680SrX interfaceC738680SrXT0 = t0();
                Intrinsics.checkNotNull(interactStickerStruct);
                interfaceC738680SrXT0.LLLJ(C739250SsS.LIZJ(interactStickerStruct, "mention_sticker_id"));
                if (((IEditDataDelegate) this.k.getValue(this, n[2])).getShortVideoContext().getEditContextModel().getEnableOptimizedRatioMask() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                NormalTrackTimeStamp normalTrackTimeStampLJFF = C0TMS.LJFF(interactStickerStruct, z);
                MentionStruct mentionInfo = interactStickerStruct.getMentionInfo();
                if (mentionInfo != null) {
                    t0().mL(context, mentionInfo, null, str, new ALambdaS490S0200000_17(normalTrackTimeStampLJFF, this, 466));
                }
            }
        }
    }
}

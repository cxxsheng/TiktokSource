package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtag.restore;

import X.C0TMS;
import X.C418520GMl;
import X.C676260QXt;
import X.C677850Qbc;
import X.C680150QfK;
import X.C680170QfM;
import X.C737240SpD;
import X.C737390SpS;
import X.C739250SsS;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC732660Shp;
import X.InterfaceC734140SkD;
import X.InterfaceC737410SpU;
import X.InterfaceC737480Spb;
import X.InterfaceC737630Spq;
import X.InterfaceC737660Spt;
import X.InterfaceC738150Sqg;
import X.InterfaceC738680SrX;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.setting.EnableTakeDownHashTagSticker;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.gamora.editor.v2.sticker.commerce.EditPageCommerceHelperKt;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.social.SocialData;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS146S1200000_17;
import kotlin.jvm.internal.ALambdaS23S0310000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class HashTagStickerRestoreComponent extends LogicComponent<InterfaceC737410SpU> implements InterfaceC737410SpU, InterfaceC680210QfQ, InterfaceC1882870yzK {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13933m;
    public final ObjectContainer a;
    public final FragmentActivity b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final HashTagStickerRestoreComponent k;
    public final String l;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.k;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.l;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final IEditDataDelegate u0() {
        return (IEditDataDelegate) this.i.getValue(this, f13933m[1]);
    }

    public final InterfaceC738150Sqg x0() {
        return (InterfaceC738150Sqg) this.d.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(HashTagStickerRestoreComponent.class, "previewApiDelegate", "getPreviewApiDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IPreviewApiDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(HashTagStickerRestoreComponent.class, "editData", "getEditData()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditDataDelegate;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(HashTagStickerRestoreComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl3);
        f13933m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC737410SpU
    public final void LJIIZILJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (EnableTakeDownHashTagSticker.getEnable()) {
            return;
        }
        t0(context, null);
        z0(C0TMS.LJIIJJI(u0().mo829if(), C737390SpS.LIZIZ(x0().getType()), InteractTrackPage.TRACK_PAGE_EDIT), context, null, Boolean.FALSE);
    }

    @Override // X.InterfaceC737410SpU
    public final void R4(String packUuid) {
        InteractStickerData interactStickerData;
        List<InteractStickerStruct> pluginStickerStructs;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        t0(this.b, packUuid);
        InfiniPackStickerData infiniPackStickerDataLIZLLL = ((IEditPageEventsDelegate) this.j.getValue(this, f13933m[2])).LIZLLL().LJZ().LIZLLL(packUuid);
        if (infiniPackStickerDataLIZLLL != null && (interactStickerData = infiniPackStickerDataLIZLLL.getInteractStickerData()) != null && (pluginStickerStructs = interactStickerData.getPluginStickerStructs()) != null) {
            if (EnableTakeDownHashTagSticker.getEnable()) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : pluginStickerStructs) {
                    if (((InteractStickerStruct) obj).getType() == C737390SpS.LIZIZ(x0().getType())) {
                        arrayList.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                Pair pair = new Pair(arrayList, arrayList2);
                List list = (List) pair.getFirst();
                pair.getSecond();
                if (!list.isEmpty()) {
                    pluginStickerStructs.removeAll(CollectionsKt___CollectionsKt.toSet(list));
                    FragmentActivity fragmentActivity = this.b;
                    C677850Qbc c677850Qbc = new C677850Qbc();
                    c677850Qbc.LIZ.LIZ = this.b.getString(R.string.__res_0x7f118c1f);
                    c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                    CreativeStyleToastFactory.LIZ(fragmentActivity, c677850Qbc).show();
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : pluginStickerStructs) {
                    if (((InteractStickerStruct) obj2).getType() == C737390SpS.LIZIZ(x0().getType())) {
                        arrayList3.add(obj2);
                    }
                }
                z0(arrayList3, this.b, packUuid, Boolean.TRUE);
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : pluginStickerStructs) {
                if (((InteractStickerStruct) obj3).getType() == C737390SpS.LIZIZ(x0().getType())) {
                    arrayList4.add(obj3);
                }
            }
            z0(arrayList4, this.b, packUuid, Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC737410SpU
    public final void E1(String pack, List<? extends InteractStickerStruct> structs) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(structs, "structs");
        ArrayList arrayList = new ArrayList();
        for (Object obj : structs) {
            if (((InteractStickerStruct) obj).getType() == C737390SpS.LIZIZ(x0().getType())) {
                arrayList.add(obj);
            }
        }
        z0(structs, this.b, pack, Boolean.FALSE);
    }

    public HashTagStickerRestoreComponent(ObjectContainer diContainer, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = diContainer;
        this.b = activity;
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC734140SkD.class);
        this.d = GamoraAlsExtKt.LIZ(this, InterfaceC738150Sqg.class);
        this.e = GamoraAlsExtKt.LIZ(this, InterfaceC738680SrX.class);
        this.f = GamoraAlsExtKt.LIZ(this, InterfaceC737480Spb.class);
        this.g = GamoraAlsExtKt.LIZ(this, InterfaceC732660Shp.class);
        this.h = C680170QfM.LIZ(diContainer, IPreviewApiDelegate.class);
        this.i = C680170QfM.LIZ(diContainer, IEditDataDelegate.class);
        this.j = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.k = this;
        this.l = "HashTagStickerRestoreComponent";
    }

    public final void t0(Context context, String str) {
        InterfaceC737660Spt interfaceC737660SptLJLJL;
        InterfaceC737660Spt interfaceC737660SptLJLJL2;
        ChallengeCenter challengeCenterLJJIIZ;
        ArrayList<AVChallenge> nonRedundantChallenges;
        SocialData socialData;
        CreationParamsConfig creationParamsConfigLIZ;
        CreationParamsConfig creationParamsConfigLIZ2;
        if (!C737240SpD.LIZJ(u0()) && !u0().LJLLILLLL().LJIJ() && !u0().LJLLILLLL().LJIIJ() && !u0().LJLLILLLL().tf() && (interfaceC737660SptLJLJL = u0().LJLJL()) != null && !interfaceC737660SptLJLJL.LIZ() && !EnableTakeDownHashTagSticker.getEnable() && (interfaceC737660SptLJLJL2 = u0().LJLJL()) != null && (challengeCenterLJJIIZ = interfaceC737660SptLJLJL2.LJJIIZ()) != null && (nonRedundantChallenges = challengeCenterLJJIIZ.getNonRedundantChallenges()) != null) {
            Iterator<AVChallenge> it = nonRedundantChallenges.iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (it.next().getWithStickerOnEditPage() != 1) {
                    InterfaceC737630Spq interfaceC737630SpqLJLZ = u0().LJLZ();
                    if ((interfaceC737630SpqLJLZ != null && (creationParamsConfigLIZ2 = interfaceC737630SpqLJLZ.LIZ()) != null && creationParamsConfigLIZ2.getShouldDisplayHashSticker()) || ((socialData = u0().getShortVideoContext().getSocialData()) != null && socialData.getExtraSocialExpressType() == 5)) {
                        InterfaceC737630Spq interfaceC737630SpqLJLZ2 = u0().LJLZ();
                        if (interfaceC737630SpqLJLZ2 == null || (creationParamsConfigLIZ = interfaceC737630SpqLJLZ2.LIZ()) == null || !creationParamsConfigLIZ.getForceNotDisplayHashSticker()) {
                            if (!EditPageCommerceHelperKt.LIZJ(u0())) {
                            }
                        }
                    }
                }
                z = true;
            }
            if (z) {
                ToolsLogUtil.d(C418520GMl.LIZIZ, "HashTagStickerRestoreComponent.kt, realExecuteLoad, sticker load, panel=infostickerv2");
                ((InterfaceC737480Spb) this.f.getValue()).D00("1230236", new ALambdaS146S1200000_17(this, context, str, 15));
            }
        }
    }

    public final void s0(Context context, AVChallenge aVChallenge, String str) {
        boolean z = true;
        if (aVChallenge.initOffsetX != 0.0f || aVChallenge.initOffsetY != 0.0f) {
            z = false;
        }
        InterfaceC738150Sqg interfaceC738150SqgX0 = x0();
        HashtagStruct hashtagStruct = new HashtagStruct();
        hashtagStruct.setHashtagName(aVChallenge.challengeName);
        interfaceC738150SqgX0.wi0(context, hashtagStruct, null, str, new ALambdaS23S0310000_17(z, aVChallenge, context, this, 3));
    }

    public final void z0(List<? extends InteractStickerStruct> list, Context context, String str, Boolean bool) {
        boolean z;
        InterfaceC738150Sqg interfaceC738150SqgX0;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(list);
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.0Spu
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ((InteractStickerStruct) obj).getIndex() - ((InteractStickerStruct) obj2).getIndex();
                }
            });
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InteractStickerStruct interactStickerStruct = (InteractStickerStruct) it.next();
                if (u0().getShortVideoContext().getEditContextModel().getEnableOptimizedRatioMask() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                Triple<Integer, Integer, int[]> previewInfo = ((IPreviewApiDelegate) this.h.getValue(this, f13933m[0])).getPreviewInfo();
                previewInfo.getFirst().intValue();
                previewInfo.getSecond().intValue();
                NormalTrackTimeStamp normalTrackTimeStampLJFF = C0TMS.LJFF(interactStickerStruct, z);
                InterfaceC738150Sqg interfaceC738150SqgX02 = x0();
                Intrinsics.checkNotNull(interactStickerStruct);
                interfaceC738150SqgX02.LLLJ(C739250SsS.LIZJ(interactStickerStruct, "hashtag_sticker_id"));
                HashtagStruct hashtagInfo = interactStickerStruct.getHashtagInfo();
                if (hashtagInfo != null) {
                    HashTagSticker hashTagStickerWi0 = x0().wi0(context, hashtagInfo, null, str, new ALambdaS490S0200000_17(normalTrackTimeStampLJFF, this, 460));
                    if (Intrinsics.areEqual(bool, Boolean.TRUE) && (interfaceC738150SqgX0 = x0()) != null) {
                        interfaceC738150SqgX0.mK0(hashTagStickerWi0);
                    }
                }
            }
        }
    }
}

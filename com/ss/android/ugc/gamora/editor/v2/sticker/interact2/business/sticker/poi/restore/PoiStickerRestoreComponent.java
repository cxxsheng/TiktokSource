package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.restore;

import X.C0TMS;
import X.C680150QfK;
import X.C680170QfM;
import X.C737390SpS;
import X.C737430SpW;
import X.C739250SsS;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC735460SmL;
import X.InterfaceC737540Sph;
import X.InterfaceC737800Sq7;
import X.InterfaceC737810Sq8;
import X.InterfaceC737820Sq9;
import X.InterfaceC739900StV;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS95S0400000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class PoiStickerRestoreComponent extends LogicComponent<InterfaceC737540Sph> implements InterfaceC737540Sph, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final C680150QfK f;
    public final String g;
    public final PoiStickerRestoreComponent h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final IEditDataDelegate s0() {
        return (IEditDataDelegate) this.f.getValue(this, i[0]);
    }

    public final InterfaceC737810Sq8 t0() {
        return (InterfaceC737810Sq8) this.b.getValue();
    }

    public final InterfaceC735460SmL u0() {
        return (InterfaceC735460SmL) this.d.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PoiStickerRestoreComponent.class, "editData", "getEditData()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditDataDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        i = new KProperty[]{propertyReference1Impl};
    }

    public PoiStickerRestoreComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = GamoraAlsExtKt.LIZ(this, InterfaceC737810Sq8.class);
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC737800Sq7.class);
        this.d = GamoraAlsExtKt.LIZ(this, InterfaceC735460SmL.class);
        this.e = GamoraAlsExtKt.LIZ(this, InterfaceC739900StV.class);
        this.f = C680170QfM.LIZ(diContainer, IEditDataDelegate.class);
        this.g = "PoiStickerRestoreComponent";
        this.h = this;
    }

    @Override // X.InterfaceC737540Sph
    public final void On0(FragmentActivity context, StickerItemModel stickerItemModel) {
        PoiStruct poiStruct;
        List list;
        String str;
        Effect effectLIZJ;
        Effect effectLIZJ2;
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList<Effect> arrayListLIZLLL = null;
        if (stickerItemModel != null) {
            try {
                JSONObject jSONObject = new JSONObject(stickerItemModel.extra2);
                try {
                    poiStruct = (PoiStruct) GsonProtectorUtils.fromJson(CreativeNetworkFactory.LIZLLL(), jSONObject.optString("poi_struct"), PoiStruct.class);
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.p.res3.poi42", "auta", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    poiStruct = null;
                }
                try {
                    list = (List) GsonProtectorUtils.fromJson(CreativeNetworkFactory.LIZLLL(), jSONObject.optString("style_effect_ids"), new TypeToken<List<String>>() { // from class: X.08BK
                    }.getType());
                } catch (JsonSyntaxException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.ed.v2.st.int9.bu.st.p.res3.poi42", "auta", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    list = null;
                }
                if (poiStruct != null && (((str = poiStruct.poiName) == null || str.length() != 0) && (list == null || !list.isEmpty()))) {
                    ((InterfaceC739900StV) this.e.getValue()).qR(list, new ALambdaS95S0400000_17(this, context, poiStruct, stickerItemModel, 22), false);
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.ga.ed.v2.st.int9.bu.st.p.res3.poi42", "auta", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(s0().mo829if(), C737390SpS.LIZIZ(t0().getType()), InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLJIIJJI != null && !listLJIIJJI.isEmpty() && listLJIIJJI.get(0).getPoiStruct() != null && stickerItemModel != null) {
            InterfaceC737820Sq9 interfaceC737820Sq9LJII = s0().LJZ().LJII("");
            InteractStickerStruct interactStickerStruct = listLJIIJJI.get(0);
            InterfaceC737810Sq8 interfaceC737810Sq8T0 = t0();
            Intrinsics.checkNotNull(interactStickerStruct);
            interfaceC737810Sq8T0.LLLJ(C739250SsS.LIZJ(interactStickerStruct, "poi_sticker_id"));
            PoiStruct poiStruct2 = interactStickerStruct.getPoiStruct();
            if (poiStruct2 != null) {
                InterfaceC737810Sq8 interfaceC737810Sq8T02 = t0();
                if (interfaceC737820Sq9LJII != null) {
                    effectLIZJ2 = interfaceC737820Sq9LJII.LIZJ();
                } else {
                    effectLIZJ2 = null;
                }
                interfaceC737810Sq8T02.aE0(context, stickerItemModel, poiStruct2, effectLIZJ2, "");
            }
            InterfaceC735460SmL interfaceC735460SmLU0 = u0();
            if (interfaceC737820Sq9LJII != null) {
                effectLIZJ = interfaceC737820Sq9LJII.LIZJ();
            } else {
                effectLIZJ = null;
            }
            interfaceC735460SmLU0.vA0(effectLIZJ);
            InterfaceC735460SmL interfaceC735460SmLU02 = u0();
            if (interfaceC737820Sq9LJII != null) {
                arrayListLIZLLL = interfaceC737820Sq9LJII.LIZLLL();
            }
            interfaceC735460SmLU02.hM0(arrayListLIZLLL);
            PoiStruct poiStruct3 = interactStickerStruct.getPoiStruct();
            if (poiStruct3 != null) {
                ((InterfaceC737800Sq7) this.c.getValue()).v91(poiStruct3);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PoiStickerComponent:restore] struct or stickerItemModel invalid: ");
        sb.append(listLJIIJJI);
        sb.append(", ");
        sb.append(stickerItemModel);
        C737430SpW.LIZIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC737540Sph
    public final void Cx0(FragmentActivity context, StickerItemModel stickerItemModel, String packUuid) {
        InteractStickerData interactStickerData;
        List<InteractStickerStruct> pluginStickerStructs;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        InfiniPackStickerData infiniPackStickerDataLIZLLL = s0().LJZ().LIZLLL(packUuid);
        if (infiniPackStickerDataLIZLLL != null && (interactStickerData = infiniPackStickerDataLIZLLL.getInteractStickerData()) != null && (pluginStickerStructs = interactStickerData.getPluginStickerStructs()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : pluginStickerStructs) {
                int type = ((InteractStickerStruct) obj).getType();
                int type2 = t0().getType();
                ArrayList<Integer> arrayList2 = C737390SpS.LIZ;
                if (type == type2 % Constants.ASSEMBLE_PUSH_RETRY_INTERVAL) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty() && ((InteractStickerStruct) arrayList.get(0)).getPoiStruct() != null && stickerItemModel != null) {
                x0(context, stickerItemModel, (InteractStickerStruct) arrayList.get(0), packUuid);
            }
        }
    }

    @Override // X.InterfaceC737540Sph
    public final void gJ(Context context, StickerItemModel stickerItemModel, InteractStickerStruct interactStickerStruct, String packUuid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerItemModel, "stickerItemModel");
        Intrinsics.checkNotNullParameter(interactStickerStruct, "interactStickerStruct");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        if (interactStickerStruct.getPoiStruct() == null) {
            return;
        }
        x0(context, stickerItemModel, interactStickerStruct, packUuid);
    }

    public final void x0(final Context context, final StickerItemModel stickerItemModel, final InteractStickerStruct interactStickerStruct, final String str) {
        t0().LLLJ(C739250SsS.LIZJ(interactStickerStruct, "poi_sticker_id"));
        final PoiStruct poiStruct = interactStickerStruct.getPoiStruct();
        if (poiStruct != null) {
            InterfaceC737820Sq9 interfaceC737820Sq9LJII = s0().LJZ().LJII(str);
            Effect effectLIZJ = null;
            if (interfaceC737820Sq9LJII != null && interfaceC737820Sq9LJII.LIZJ() != null) {
                InterfaceC737810Sq8 interfaceC737810Sq8T0 = t0();
                InterfaceC737820Sq9 interfaceC737820Sq9LJII2 = s0().LJZ().LJII(str);
                if (interfaceC737820Sq9LJII2 != null) {
                    effectLIZJ = interfaceC737820Sq9LJII2.LIZJ();
                }
                interfaceC737810Sq8T0.aE0(context, stickerItemModel, poiStruct, effectLIZJ, str);
                InterfaceC737820Sq9 interfaceC737820Sq9LJII3 = s0().LJZ().LJII(str);
                if (interfaceC737820Sq9LJII3 != null) {
                    u0().vA0(interfaceC737820Sq9LJII3.LIZJ());
                    u0().hM0(interfaceC737820Sq9LJII3.LIZLLL());
                }
                PoiStruct poiStruct2 = interactStickerStruct.getPoiStruct();
                if (poiStruct2 != null) {
                    ((InterfaceC737800Sq7) this.c.getValue()).v91(poiStruct2);
                    return;
                }
                return;
            }
            if (poiStruct.getEffectIds() == null || !(!r0.isEmpty())) {
                return;
            }
            ((InterfaceC739900StV) this.e.getValue()).qR(poiStruct.getEffectIds(), new Function1<List<? extends Effect>, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.restore.PoiStickerRestoreComponent$innerRestoreSticker$1$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends Effect> list) {
                    List<? extends Effect> poiStyles = list;
                    Intrinsics.checkNotNullParameter(poiStyles, "poiStyles");
                    if (!poiStyles.isEmpty()) {
                        this.this$0.t0().aE0(context, stickerItemModel, poiStruct, (Effect) CollectionsKt___CollectionsKt.first((List) poiStyles), str);
                        InterfaceC737820Sq9 interfaceC737820Sq9LJII4 = this.this$0.s0().LJZ().LJII(str);
                        if (interfaceC737820Sq9LJII4 != null) {
                            PoiStickerRestoreComponent poiStickerRestoreComponent = this.this$0;
                            poiStickerRestoreComponent.u0().vA0(interfaceC737820Sq9LJII4.LIZJ());
                            poiStickerRestoreComponent.u0().hM0(interfaceC737820Sq9LJII4.LIZLLL());
                        }
                        PoiStruct poiStruct3 = interactStickerStruct.getPoiStruct();
                        if (poiStruct3 != null) {
                            ((InterfaceC737800Sq7) this.this$0.c.getValue()).v91(poiStruct3);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, false);
        }
    }
}

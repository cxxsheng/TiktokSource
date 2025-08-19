package com.ss.android.ugc.aweme.sticker.mob;

import X.C0R1H;
import X.C0RHL;
import X.C0RJH;
import X.C0RJP;
import X.C0RQX;
import X.C0RXB;
import X.C0RYS;
import X.C0T61;
import X.C1339120kqJ;
import X.C1G59;
import X.C2268221DjV;
import X.C418540GMn;
import X.C424650GeC;
import X.C425010Gem;
import X.C544300LGf;
import X.C677990Qbq;
import X.C680160QfL;
import X.C680170QfM;
import X.C692320Qyx;
import X.C696760REp;
import X.C697470RHi;
import X.C699730RQa;
import X.C699860RQn;
import X.C757910ThS;
import X.InterfaceC680210QfQ;
import X.InterfaceC697230RGk;
import X.InterfaceC703200RbP;
import android.os.Bundle;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.creation.BizData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS11S0101100_16;
import kotlin.jvm.internal.ALambdaS15S1100100_16;
import kotlin.jvm.internal.ALambdaS37S2100000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS8S1500000_16;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class AVStickerMobHelper implements IStickerMob, InterfaceC680210QfQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f12786m;
    public final ObjectContainer a;
    public final ShortVideoContext b;
    public final Function0<Boolean> c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final Lazy f;
    public final C680160QfL g;
    public boolean h;
    public boolean i;
    public String j;
    public final Lazy k;
    public final Lazy l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final InterfaceC703200RbP LIZLLL() {
        return (C699730RQa) this.k.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AVStickerMobHelper.class, "stickerApiComponent", "getStickerApiComponent()Lcom/ss/android/ugc/gamora/recorder/sticker/sticker_core/StickerApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AVStickerMobHelper.class, "commonCameraApiComponent", "getCommonCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CommonCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AVStickerMobHelper.class, "smartScanLogicComponent", "getSmartScanLogicComponent()Lcom/ss/android/ugc/gamora/recorder/smartscan/api/ISmartScanLogicComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AVStickerMobHelper.class, "autoUseStickerMatcherMobAssemble", "getAutoUseStickerMatcherMobAssemble()Lcom/ss/android/ugc/aweme/sticker/panel/auto/AutoUseStickerMatcherMobAssemble;", 0);
        Reflection.property1(propertyReference1Impl4);
        f12786m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LIZIZ(int i, long j) {
        CreativeMonitorExperiment.LJII("tool_performance_enter_prop_tab", new ALambdaS11S0101100_16(this, j, i, 1));
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJ(long j, String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        CreativeMonitorExperiment.LJII("tool_performance_effect_use_info", new ALambdaS15S1100100_16(this, j, effectId, 2));
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void mobTabClick(String categoryKey, String str) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        if (Intrinsics.areEqual(this.j, str)) {
            return;
        }
        this.j = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C544300LGf.LIZIZ(this.b.getEditReportModel().getTrackParams(), linkedHashMap);
        CreativeMonitorExperiment.LJII("click_prop_tab", new ALambdaS98S1200000_16(this, (AVStickerMobHelper) str, (String) linkedHashMap, (Map<String, Object>) 17));
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LIZ(boolean z, Pair<String, String>... extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair<String, String> pair : extras) {
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        linkedHashMap.put("is_slide_panel", String.valueOf(this.b.R6));
        if (!z) {
            CreativeMonitorExperiment.LJII("tool_performance_record_effect_first_tab", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.mob.AVStickerMobHelper$mobFirstScreenIconLoadSuccess$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam(linkedHashMap);
                    return Unit.INSTANCE;
                }
            });
        } else {
            CreativeMonitorExperiment.LJII("tool_performance_record_effect_switch_tab", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.mob.AVStickerMobHelper$mobFirstScreenIconLoadSuccess$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam(linkedHashMap);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final HashMap<String, String> LJIILJJIL(Effect effect, String enterMethod) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        ShortVideoContext shortVideoContext = this.b;
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("enter_method", enterMethod);
        pairArr[1] = TuplesKt.to("prop_id", effect.getEffectId());
        pairArr[2] = TuplesKt.to("prop_index", effect.getGradeKey());
        pairArr[3] = TuplesKt.to("task_id", this.b.h6);
        pairArr[4] = TuplesKt.to("task_name", this.b.i6);
        C0R1H c0r1h = (C0R1H) this.e.getValue(this, f12786m[1]);
        Integer numValueOf = null;
        if (c0r1h != null) {
            numValueOf = Integer.valueOf(c0r1h.getCameraFacing());
        }
        pairArr[5] = TuplesKt.to("camera_direction", C424650GeC.LIZ(numValueOf));
        pairArr[6] = TuplesKt.to("tab_name_v2", MobUtilsKt.LJJLIIIIJ(this.b));
        HashMap<String, String> mapLJ = C757910ThS.LJ(shortVideoContext, pairArr);
        String parentId = effect.getParentId();
        if (parentId != null && parentId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (!z) {
            String parentId2 = effect.getParentId();
            if (parentId2 == null) {
                parentId2 = "";
            }
            mapLJ.put("parent_pop_id", parentId2);
        }
        String effect_source_id = effect.getEffect_source_id();
        if (effect_source_id != null && effect_source_id.length() != 0) {
            String effect_source_id2 = effect.getEffect_source_id();
            if (effect_source_id2 != null) {
                str2 = effect_source_id2;
            }
            mapLJ.put("template_prop_id", str2);
        }
        if (C697470RHi.LIZLLL(effect).length() > 0) {
            mapLJ.put("diy_type", C697470RHi.LIZLLL(effect));
        }
        String strLJIIJ = C418540GMn.LJIIJ(effect);
        if (strLJIIJ != null && strLJIIJ.length() > 0) {
            mapLJ.put("aigc_type", strLJIIJ);
        }
        String strLJJ = C418540GMn.LJJ(effect);
        if (strLJJ != null) {
            mapLJ.put("original_prop_id", strLJJ);
        }
        if (C0RQX.LJJIIZI(effect)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapLJ.put("is_upload_effect", str);
        return mapLJ;
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJIIIZ(Effect effect, String str, String str2) {
        IStickerMob.DefaultImpls.mobPropCancel(this, str, effect, str2);
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void mobPropPanelShow(String panelType, String enterMethod, Boolean bool) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("prop_panel_show", new ALambdaS37S2100000_16(this, panelType, enterMethod, 6));
        C677990Qbq.LIZLLL("prop_panel_show", this.b, TuplesKt.to("panel_type", panelType), TuplesKt.to("enter_method", enterMethod));
    }

    public AVStickerMobHelper(ObjectContainer diContainer, ShortVideoContext shortVideoContext, Function0<Boolean> isSearchingModeSupplier) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(isSearchingModeSupplier, "isSearchingModeSupplier");
        this.a = diContainer;
        this.b = shortVideoContext;
        this.c = isSearchingModeSupplier;
        this.d = C680170QfM.LIZIZ(diContainer, C0RHL.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0R1H.class);
        C680170QfM.LIZIZ(diContainer, C0RJH.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 828));
        this.g = C680170QfM.LIZIZ(diContainer, C696760REp.class);
        this.i = true;
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(664));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(665));
    }

    public static void LJIILIIL(Effect effect, ShortVideoContext shortVideoContext, HashMap params) {
        String str;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(params, "params");
        if (C0RJP.LJFF(effect)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        params.put("is_im_co_shoot", str);
        params.put("chat_type", C0RJP.LIZ(shortVideoContext));
        params.put("conversation_id", C0RJP.LIZIZ(shortVideoContext));
        params.put("to_user_id", C0RJP.LJ(shortVideoContext));
        params.put("group_categary", C0RJP.LIZJ(shortVideoContext));
        params.put("group_user_cnt", String.valueOf(C0RJP.LIZLLL(shortVideoContext)));
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJIIIIZZ(String tabType, List propList, List tabNameList, List imprPositionList) {
        Intrinsics.checkNotNullParameter(propList, "propList");
        Intrinsics.checkNotNullParameter(tabNameList, "tabNameList");
        Intrinsics.checkNotNullParameter(imprPositionList, "imprPositionList");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        if (!propList.isEmpty()) {
            CreativeMonitorExperiment.LJII("prop_skip", new ALambdaS8S1500000_16(this, (AVStickerMobHelper) imprPositionList.subList(RangesKt___RangesKt.coerceAtLeast(imprPositionList.size() - 20, 0), imprPositionList.size()), (List<Integer>) tabNameList.subList(RangesKt___RangesKt.coerceAtLeast(tabNameList.size() - 20, 0), tabNameList.size()), (List<String>) propList.subList(RangesKt___RangesKt.coerceAtLeast(propList.size() - 20, 0), propList.size()), (List<? extends Effect>) tabType, (String) propList, (List<? extends Effect>) 0));
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJIIJJI(final int i, final int i2, final String categoryKey, List list) throws JSONException {
        final String str;
        boolean z;
        String strOptString;
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        if (list != null && list.isEmpty()) {
            return;
        }
        if (SlideSlipBottomStickerExperiment.LIZ()) {
            str = "slide";
        } else {
            str = "list";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNull(list);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Effect effect = (Effect) it.next();
            String server_extra = effect.getServer_extra();
            if (server_extra != null && server_extra.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                strOptString = new JSONObject(effect.getServer_extra()).optString("score");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            } else {
                strOptString = "";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("prop_id", effect.getEffectId());
            jSONObject.put("score", strOptString);
            arrayList.add(jSONObject);
        }
        final String string = new JSONArray((Collection) arrayList).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVStickerMobHelper.mobScore ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII("prop_rank_score", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.mob.AVStickerMobHelper$mobScore$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) C757910ThS.LJ(this.this$0.b, TuplesKt.to("mode", str), TuplesKt.to("category_key", categoryKey), TuplesKt.to("page", String.valueOf(i)), TuplesKt.to("page_size", String.valueOf(i2)), TuplesKt.to("prop_list", string)));
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJFF(Effect effect, boolean z, boolean z2, String enterMethod, Pair<String, String>... extras) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(extras, "extras");
        if (z) {
            str = "prop_save";
        } else {
            str = "cancel_prop_save";
        }
        final HashMap<String, String> mapLJIILJJIL = LJIILJJIL(effect, enterMethod);
        if (!z2) {
            mapLJIILJJIL.remove("parent_pop_id");
        }
        String strLJI = C697470RHi.LJI((InterfaceC697230RGk) this.d.getValue(this, f12786m[0]));
        if (strLJI != null && strLJI.length() != 0) {
            str2 = strLJI;
        } else {
            str2 = null;
        }
        if (str2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prop_panel_");
            sb.append(str2);
            mapLJIILJJIL.put("prop_selected_from", StringBuilderCache.release(sb));
        }
        mapLJIILJJIL.put("tab_name", strLJI);
        mapLJIILJJIL.put("tab_type", "main_panel");
        String recId = effect.getRecId();
        if (recId == null) {
            recId = "0";
        }
        mapLJIILJJIL.put("prop_req_id", recId);
        for (Pair<String, String> pair : extras) {
            mapLJIILJJIL.put(pair.getFirst(), pair.getSecond());
        }
        if (!mapLJIILJJIL.containsKey("impr_position") || Intrinsics.areEqual(mapLJIILJJIL.get("impr_position"), GeckoXAdapter.INVALID_BUCKET_ID)) {
            mapLJIILJJIL.put("impr_position", C697470RHi.LJ((InterfaceC697230RGk) this.d.getValue(this, f12786m[0])));
        }
        if (!mapLJIILJJIL.containsKey("prop_selected_from") && Intrinsics.areEqual(C0RXB.LIZJ(this.b, effect), Boolean.TRUE)) {
            String str3 = FaceStickerBean.sCurPropSource;
            if (str3 == null) {
                str3 = "other";
            }
            mapLJIILJJIL.put("prop_selected_from", str3);
        }
        CreativeMonitorExperiment.LJII(str, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.mob.AVStickerMobHelper$mobPropFavorite$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) mapLJIILJJIL);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LIZJ(Effect effect, String str, String enterMethod, int i, String tabType, Bundle bundle) {
        String str2;
        boolean z;
        String strRelease;
        Parcelable bizData;
        Map<String, Map<String, String>> composerMob;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        String strLJIILL = C2268221DjV.LIZ().LJLIIIL().LJIILL(this.b, enterMethod);
        this.b.V2.add(effect.getEffectId());
        HashMap<String, String> mapLJIILJJIL = LJIILJJIL(effect, strLJIILL);
        String str3 = "";
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        mapLJIILJJIL.put("tab_name", str2);
        if (this.c.invoke().booleanValue()) {
            mapLJIILJJIL.put("after_search", ProfileManager.VERSION);
        }
        Integer numValueOf = Integer.valueOf(this.b.O6);
        if (numValueOf.intValue() != -1) {
            z = true;
        } else {
            z = false;
        }
        BizDataSchemaCompat bizDataSchemaCompat = null;
        if (z) {
            mapLJIILJJIL.put("lateral_record_type", String.valueOf(numValueOf.intValue()));
        }
        mapLJIILJJIL.put("impr_position", String.valueOf(i));
        String str4 = "0";
        mapLJIILJJIL.put("prop_rec_id", "0");
        String recId = effect.getRecId();
        if (recId != null) {
            str4 = recId;
        }
        mapLJIILJJIL.put("prop_req_id", str4);
        String str5 = this.b.d;
        if (str5 == null) {
            str5 = "";
        }
        mapLJIILJJIL.put("music_id", str5);
        mapLJIILJJIL.put("tab_type", tabType);
        String str6 = this.b.m5;
        if (str6 != null && str6.length() != 0) {
            String str7 = this.b.m5;
            if (str7 == null) {
                str7 = "";
            }
            mapLJIILJJIL.put("from_prop_id", str7);
        }
        if (bundle == null || (strRelease = bundle.getString("prop_selected_from", null)) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("拍摄页_prop_panel_面板_");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        mapLJIILJJIL.put("prop_selected_from", strRelease);
        if (C692320Qyx.LIZ()) {
            mapLJIILJJIL.put("is_teen_mode", ProfileManager.VERSION);
        }
        if (C757910ThS.LJFF(this.b.getEditReportModel().getShootWay())) {
            mapLJIILJJIL.put("card_position", String.valueOf(this.b.B4));
        }
        String strLIZJ = C425010Gem.LIZJ(effect);
        if (strLIZJ != null) {
            mapLJIILJJIL.put("sub_tab_name", strLIZJ);
        }
        mapLJIILJJIL.put("effect_provider", String.valueOf(effect.getProvider()));
        String shootEnterFrom = this.b.getEditReportModel().getShootEnterFrom();
        if (shootEnterFrom == null) {
            shootEnterFrom = "";
        }
        mapLJIILJJIL.put("shoot_enter_from", shootEnterFrom);
        String str8 = this.b.d5;
        if (str8 == null) {
            str8 = "";
        }
        mapLJIILJJIL.put("plus_icon_type", str8);
        C757910ThS.LIZ((C0RYS) this.l.getValue(), effect.getEffectId(), effect.getSdkExtra(), mapLJIILJJIL);
        Creation creation = this.b.U6;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if (bizData instanceof BizDataCompat) {
            bizDataSchemaCompat = (BizDataSchemaCompat) bizData;
        }
        if (bizDataSchemaCompat != null && (composerMob = bizDataSchemaCompat.getComposerMob()) != null && (map = composerMob.get("prop_show")) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                mapLJIILJJIL.put(entry.getKey(), entry.getValue());
            }
        }
        mapLJIILJJIL.put("prop_name", effect.getName());
        String shootEnterMethod = this.b.getEditReportModel().getShootEnterMethod();
        if (shootEnterMethod != null) {
            str3 = shootEnterMethod;
        }
        mapLJIILJJIL.put("shoot_enter_method", str3);
        LJIILIIL(effect, this.b, mapLJIILJJIL);
        CreativeMonitorExperiment.LJFF("prop_show", C0T61.LIZIZ(this.b), new ALambdaS489S0200000_16(effect, (Effect) mapLJIILJJIL, (HashMap<String, String>) 290));
    }

    /* JADX WARN: Type inference failed for: r0v118, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJIIJ(Effect effect, boolean z, String str, String enterMethod, int i, boolean z2, Bundle bundle) {
        String string;
        String string2;
        boolean z3;
        String strRelease;
        String str2;
        String string3;
        BizData bizData;
        BizDataSchemaCompat bizDataSchemaCompat;
        Map<String, Map<String, String>> composerMob;
        Map<String, String> map;
        String string4;
        C696760REp c696760REp;
        Effect effect2;
        int i2;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        HashMap<String, String> mapLJIILJJIL = LJIILJJIL(effect, C2268221DjV.LIZ().LJLIIIL().LJIILL(this.b, enterMethod));
        mapLJIILJJIL.put("tab_name", str);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (!z) {
            mapLJIILJJIL.remove("parent_pop_id");
        }
        if (this.c.invoke().booleanValue()) {
            mapLJIILJJIL.put("after_search", ProfileManager.VERSION);
        }
        Integer numValueOf2 = Integer.valueOf(this.b.O6);
        if (numValueOf2.intValue() != -1) {
            mapLJIILJJIL.put("lateral_record_type", String.valueOf(numValueOf2.intValue()));
        }
        mapLJIILJJIL.put("prop_name", effect.getName());
        String shootEnterMethod = this.b.getEditReportModel().getShootEnterMethod();
        String str3 = "";
        if (shootEnterMethod == null) {
            shootEnterMethod = "";
        }
        mapLJIILJJIL.put("shoot_enter_method", shootEnterMethod);
        LJIILIIL(effect, this.b, mapLJIILJJIL);
        if (C699860RQn.LJIIJJI(effect)) {
            mapLJIILJJIL.put("order", String.valueOf(i - 1));
        }
        String parentId = effect.getParentId();
        if (parentId != null && parentId.length() != 0 && z) {
            if (bundle != null) {
                numValueOf = Integer.valueOf(bundle.getInt("order", 0));
            } else {
                numValueOf = null;
            }
            mapLJIILJJIL.put("order", String.valueOf(numValueOf));
        }
        String str4 = "0";
        mapLJIILJJIL.put("prop_rec_id", "0");
        String recId = effect.getRecId();
        if (recId == null) {
            recId = "0";
        }
        mapLJIILJJIL.put("prop_req_id", recId);
        mapLJIILJJIL.put("impr_position", String.valueOf(i));
        if (z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            if (bundle != null) {
                i2 = bundle.getInt("prop_mob_position");
            } else {
                i2 = 1;
            }
            sb.append(i2);
            mapLJIILJJIL.put("impr_position", StringBuilderCache.release(sb));
        }
        if (bundle == null || (string = bundle.getString("tab_type")) == null) {
            string = "";
        }
        if (bundle != null) {
            string2 = bundle.getString("search_method");
        } else {
            string2 = null;
        }
        if (Intrinsics.areEqual(string, "slide_bar")) {
            strRelease = "拍摄页_prop_panel_slider_bar";
        } else {
            if (string2 != null && string2.length() != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!z3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("拍摄页_prop_panel_面板_");
                sb2.append(string2);
                strRelease = StringBuilderCache.release(sb2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("拍摄页_prop_panel_面板_");
                sb3.append(str);
                strRelease = StringBuilderCache.release(sb3);
            }
        }
        mapLJIILJJIL.put("prop_selected_from", strRelease);
        mapLJIILJJIL.put("tab_type", string);
        if (bundle != null) {
            String string5 = bundle.getString("prop_tab_order");
            if (string5 != null && string5.length() != 0) {
                mapLJIILJJIL.put("prop_tab_order", string5);
            }
            String string6 = bundle.getString("search_method");
            if (string6 != null && string6.length() > 0) {
                mapLJIILJJIL.put("search_method", string6);
            }
            String string7 = bundle.getString("is_panel_unfold");
            if (string7 != null && string7.length() > 0) {
                mapLJIILJJIL.put("is_panel_unfold", string7);
            }
            String string8 = bundle.getString("search_id");
            if (string8 != null && string8.length() > 0) {
                mapLJIILJJIL.put("search_id", string8);
            }
            String string9 = bundle.getString("bundle_act_id");
            if (string9 != null && string9.length() > 0) {
                mapLJIILJJIL.put("act_id", string9);
            }
            String string10 = bundle.getString("bundle_activity_id");
            if (string10 != null && string10.length() > 0) {
                mapLJIILJJIL.put("activity_id", string10);
            }
        }
        String str5 = this.b.m5;
        if (str5 != null && str5.length() != 0) {
            mapLJIILJJIL.put("from_prop_id", this.b.m5);
        }
        if (!Intrinsics.areEqual(C0RXB.LIZJ(this.b, effect), Boolean.TRUE)) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        mapLJIILJJIL.put("is_default_prop", str2);
        String str6 = this.b.d;
        if (str6 == null) {
            str6 = "";
        }
        mapLJIILJJIL.put("music_id", str6);
        if (bundle == null || (string3 = bundle.getString("click_method")) == null) {
            string3 = "";
        }
        mapLJIILJJIL.put("click_method", string3);
        if (!this.h && (c696760REp = (C696760REp) this.g.getValue(this, f12786m[3])) != null && (effect2 = c696760REp.b) != null && Intrinsics.areEqual(effect2, effect)) {
            this.h = true;
            mapLJIILJJIL.put("is_auto", ProfileManager.VERSION);
        }
        String strLIZJ = C425010Gem.LIZJ(effect);
        if (strLIZJ != null) {
            mapLJIILJJIL.put("sub_tab_name", strLIZJ);
        }
        if (bundle != null && (string4 = bundle.getString("is_preload")) != null) {
            str4 = string4;
        }
        mapLJIILJJIL.put("is_preload", str4);
        mapLJIILJJIL.put("effect_provider", String.valueOf(effect.getProvider()));
        if (C692320Qyx.LIZ()) {
            mapLJIILJJIL.put("is_teen_mode", ProfileManager.VERSION);
        }
        if (C757910ThS.LJFF(this.b.getEditReportModel().getShootWay())) {
            mapLJIILJJIL.put("card_position", String.valueOf(this.b.B4));
        }
        String shootEnterFrom = this.b.getEditReportModel().getShootEnterFrom();
        if (shootEnterFrom == null) {
            shootEnterFrom = "";
        }
        mapLJIILJJIL.put("shoot_enter_from", shootEnterFrom);
        String str7 = this.b.d5;
        if (str7 != null) {
            str3 = str7;
        }
        mapLJIILJJIL.put("plus_icon_type", str3);
        C757910ThS.LIZ((C0RYS) this.l.getValue(), effect.getEffectId(), effect.getSdkExtra(), mapLJIILJJIL);
        String strLJIIJ = C418540GMn.LJIIJ(effect);
        if (strLJIIJ != null && strLJIIJ.length() > 0) {
            mapLJIILJJIL.put("aigc_type", strLJIIJ);
        }
        Creation creation = this.b.U6;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if (bizData instanceof BizDataCompat) {
            bizDataSchemaCompat = (BizDataSchemaCompat) bizData;
        } else {
            bizDataSchemaCompat = null;
        }
        if (bizDataSchemaCompat != null && (composerMob = bizDataSchemaCompat.getComposerMob()) != null && (map = composerMob.get("prop_click")) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                mapLJIILJJIL.put(entry.getKey(), entry.getValue());
            }
        }
        CreativeMonitorExperiment.LJFF("prop_click", C0T61.LIZIZ(this.b), new ALambdaS489S0200000_16(effect, (Effect) mapLJIILJJIL, (HashMap<String, String>) 289));
    }
}

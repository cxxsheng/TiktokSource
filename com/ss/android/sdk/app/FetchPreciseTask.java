package com.ss.android.sdk.app;

import X.C02EF;
import X.C1629580sOn;
import X.C694602gf;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigItem;
import com.bytedance.ies.abmock.SaveConfigType$ConfigType;
import com.bytedance.ies.abmock.datacenter.storage.ConfigCacheManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask;
import io.reactivex.Maybe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class FetchPreciseTask extends LegoRunStateTask {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // com.ss.android.ugc.aweme.lego.extensions.LegoRunStateTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final int targetProcess() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        String serverDeviceId = AppLog.getServerDeviceId();
        Maybe<JsonElement> maybeObserveOn = ((AbTestApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://abtest-ch.snssdk.com").build().create(AbTestApi.class)).getVidInfo(AppContextManager.INSTANCE.getAppId(), serverDeviceId).subscribeOn(Schedulers.io()).observeOn(Schedulers.io());
        Predicate predicate = new Predicate() { // from class: X.0jGR
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return obj instanceof JsonObject;
            }
        };
        maybeObserveOn.getClass();
        ObjectHelper.requireNonNull(predicate, "predicate is null");
        Maybe<R> map = new C1629580sOn(maybeObserveOn, predicate).map(new Function() { // from class: X.02Kv
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                try {
                    JsonObject asJsonObject = ((JsonElement) obj).getAsJsonObject();
                    if (asJsonObject != null) {
                        JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("data");
                        if (asJsonObject2 != null) {
                            return asJsonObject2;
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.sd.ap.fet26", "lam15pre10inf12", "java/lang/Throwable", ProfileManager.VERSION);
                }
                return new JsonObject();
            }
        });
        final C02EF c02ef = C02EF.LJIIIIZZ;
        Objects.requireNonNull(c02ef);
        this.a.add(map.subscribe(new Consumer() { // from class: X.02EE
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                LinkedHashMap linkedHashMap;
                Object objCreateFailure;
                Object[] array;
                String asString;
                JsonPrimitive asJsonPrimitive;
                JsonElement jsonElement;
                Set setEmptySet;
                String asString2;
                C02EF c02ef2 = c02ef;
                JsonObject jsonObject = (JsonObject) obj;
                c02ef2.getClass();
                ((LinkedHashMap) C02EF.LIZLLL).clear();
                ((LinkedHashMap) C02EF.LJ).clear();
                ArrayList arrayList = (ArrayList) C02EF.LIZJ;
                if (arrayList.isEmpty()) {
                    arrayList.add("awepay_show_group_transfer_money");
                    arrayList.add("awepay_show_spilt_bill_entry");
                    arrayList.add("awepay_video_rp_receive_lynx_page");
                    arrayList.add("bdp_ad_config");
                    arrayList.add("bdp_ad_share_config");
                    arrayList.add("bdp_order_comment_config_ab");
                    arrayList.add("bdp_recently_use_miniapp_change_animation");
                    arrayList.add("bdp_share_to_story_config");
                    arrayList.add("bdp_show_douyin_openauth_config_ab");
                    arrayList.add("bdp_trust_ui_config_ab");
                    arrayList.add("bdp_video_poster_preload");
                    arrayList.add("chat_msg_enter_live_opt");
                    arrayList.add("chat_msg_enter_live_opt_v2");
                    arrayList.add("close_life_goodsdetail_clue_show_confirm_dialog_enable");
                    arrayList.add("comment_ai_clone_opt");
                    arrayList.add("ec_weak_net_switch_mobile_opt");
                    arrayList.add("eccs_im_detail_fold_config_v2");
                    arrayList.add("eccs_im_wait_queue_notice_style");
                    arrayList.add("hit_vital_message_config");
                    arrayList.add("iap_in_others_homepage_smart_preload_config");
                    arrayList.add("im_list_enter_live_opt");
                    arrayList.add("live_audience_list_avatar_format");
                    arrayList.add("live_audience_list_opt_type");
                    arrayList.add("live_detail_mix_enter_live_opt");
                    arrayList.add("live_multi_scene_panel_first_frame_opt_uid_config");
                    arrayList.add("live_panda_head_enter_live_opt");
                    arrayList.add("live_revenue_int_uid_config1");
                    arrayList.add("live_revenue_int_uid_config2");
                    arrayList.add("live_revenue_int_uid_config3");
                    arrayList.add("live_search_enter_live_opt");
                    arrayList.add("mg_game_gift_icon");
                    arrayList.add("mp_feed_present_group");
                    arrayList.add("playlet_single_feed_tab_guide_land_exp");
                    arrayList.add("precise_check_live_state_entrance_opt");
                    arrayList.add("profile_avatar_follow");
                    arrayList.add("rebind_phone_add_verify_progress");
                    arrayList.add("reward_profile_feed_group");
                    arrayList.add("search_keyboard_ani_opt");
                    arrayList.add("service_container_business");
                    arrayList.add("service_container_client");
                    arrayList.add("ttlive_rev_link_enter_opt");
                    arrayList.add("ttlive_rev_link_feed_half_screen_expose");
                    arrayList.add("ttlive_rev_link_feed_mini_enable");
                    arrayList.add("ttlive_rev_link_feed_multi_enable");
                    arrayList.add("ttlive_rev_link_feed_opt");
                    arrayList.add("ttlive_rev_link_feed_play_relayout_opt");
                    arrayList.add("ttlive_rev_link_hub_reuse_opt");
                    arrayList.add("ttlive_rev_link_multi_enter_opt");
                }
                Map<String, ConfigItem> map2 = AnonymousClass0000.LIZIZ;
                if (C02F1.LIZ() && C02F1.LIZIZ()) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
                    Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "jsonObject.entrySet()");
                    Iterator<T> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        Object key = entry.getKey();
                        JsonElement element = (JsonElement) entry.getValue();
                        Intrinsics.checkExpressionValueIsNotNull(element, "element");
                        JsonPrimitive asJsonPrimitive2 = element.getAsJsonObject().getAsJsonPrimitive("vid");
                        if (asJsonPrimitive2 != null && (asString2 = asJsonPrimitive2.getAsString()) != null) {
                            Intrinsics.checkExpressionValueIsNotNull(key, "key");
                            linkedHashMap2.put(key, asString2);
                            Object obj2 = linkedHashMap3.get(asString2);
                            Object obj3 = obj2;
                            if (obj2 == null) {
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                linkedHashMap3.put(asString2, linkedHashSet);
                                obj3 = linkedHashSet;
                            }
                            ((Set) obj3).add(key);
                        }
                    }
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap2.size()));
                    for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                        Object key2 = entry2.getKey();
                        Object key3 = entry2.getKey();
                        Set set = (Set) linkedHashMap3.get(entry2.getValue());
                        if (set == null || (setEmptySet = SetsKt___SetsKt.minus((Set<? extends Object>) set, key3)) == null) {
                            setEmptySet = SetsKt__SetsKt.emptySet();
                        }
                        linkedHashMap4.put(key2, setEmptySet);
                    }
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry3 : linkedHashMap4.entrySet()) {
                        if (!((Set) entry3.getValue()).isEmpty()) {
                            linkedHashMap.put(entry3.getKey(), entry3.getValue());
                        }
                    }
                } else {
                    linkedHashMap = null;
                }
                for (Map.Entry entry4 : ((HashMap) map2).entrySet()) {
                    String key4 = (String) entry4.getKey();
                    ConfigItem configItem = (ConfigItem) entry4.getValue();
                    SaveConfigType$ConfigType saveConfigType$ConfigType = configItem.type;
                    if (saveConfigType$ConfigType != null) {
                        C02EF c02ef3 = c02ef2;
                        switch (C01SI.LIZ[saveConfigType$ConfigType.ordinal()]) {
                            case 1:
                                Intrinsics.checkExpressionValueIsNotNull(key4, "key");
                                boolean z = configItem.needCache;
                                try {
                                    c02ef2.getClass();
                                    C02EF.LJII(jsonObject, key4);
                                    JsonObject asJsonObject = jsonObject.getAsJsonObject(key4);
                                    JsonElement jsonElement2 = asJsonObject != null ? asJsonObject.get("val") : null;
                                    boolean zLJ = C02EF.LJ(linkedHashMap, key4, z, false);
                                    if (jsonElement2 != null) {
                                        C02EL c02elLJFF = C02EL.LJFF();
                                        Intrinsics.checkExpressionValueIsNotNull(c02elLJFF, "DataProvider.getInstance()");
                                        Boolean boolValueOf = (Boolean) c02elLJFF.LJIIIZ().LIZ(key4, jsonElement2, Boolean.TYPE);
                                        if (boolValueOf == null) {
                                            JsonPrimitive jsonElement3 = jsonElement2.getAsJsonPrimitive();
                                            Intrinsics.checkExpressionValueIsNotNull(jsonElement3, "jsonElement");
                                            if (jsonElement3.isNumber()) {
                                                boolValueOf = Boolean.valueOf(jsonElement3.getAsInt() != 0);
                                            } else {
                                                boolValueOf = Boolean.valueOf(jsonElement3.getAsBoolean());
                                            }
                                        }
                                        C02F2.INSTANCE.storeBooleanValue(key4, boolValueOf.booleanValue());
                                        if (zLJ) {
                                            ConfigCacheManager.LIZLLL(boolValueOf, key4);
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        C02F2.INSTANCE.erase(key4);
                                        if (zLJ) {
                                            ConfigCacheManager.LIZJ(key4);
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.precise.PreciseExposureManager", "saveBooleanValue", "java/lang/Throwable", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("PreciseExposureManager ");
                                    sb.append(th);
                                    sb.append("  , key: ");
                                    sb.append(key4);
                                    ExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
                                    break;
                                }
                            case 2:
                                Intrinsics.checkExpressionValueIsNotNull(key4, "key");
                                boolean z2 = configItem.needCache;
                                try {
                                    C02EF.LJII(jsonObject, key4);
                                    JsonObject asJsonObject2 = jsonObject.getAsJsonObject(key4);
                                    JsonElement jsonElement4 = asJsonObject2 != null ? asJsonObject2.get("val") : null;
                                    boolean zLJ2 = C02EF.LJ(linkedHashMap, key4, z2, false);
                                    if (jsonElement4 != null) {
                                        C02EL c02elLJFF2 = C02EL.LJFF();
                                        Intrinsics.checkExpressionValueIsNotNull(c02elLJFF2, "DataProvider.getInstance()");
                                        Integer numValueOf = (Integer) c02elLJFF2.LJIIIZ().LIZ(key4, jsonElement4, Integer.TYPE);
                                        if (numValueOf == null) {
                                            JsonPrimitive jsonElement5 = jsonElement4.getAsJsonPrimitive();
                                            Intrinsics.checkExpressionValueIsNotNull(jsonElement5, "jsonElement");
                                            if (jsonElement5.isBoolean()) {
                                                numValueOf = Integer.valueOf(jsonElement5.getAsBoolean() ? 1 : 0);
                                            } else {
                                                numValueOf = Integer.valueOf(jsonElement5.getAsInt());
                                            }
                                        }
                                        C02F2.INSTANCE.storeIntValue(key4, numValueOf.intValue());
                                        if (zLJ2) {
                                            ConfigCacheManager.LIZLLL(numValueOf, key4);
                                        }
                                    } else {
                                        C02F2.INSTANCE.erase(key4);
                                        if (zLJ2) {
                                            ConfigCacheManager.LIZJ(key4);
                                        }
                                    }
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.ie.abm.datacenter.precise.PreciseExposureManager", "saveIntValue", "java/lang/Throwable", ProfileManager.VERSION);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("PreciseExposureManager ");
                                    sb2.append(th2);
                                    sb2.append("  , key: ");
                                    sb2.append(key4);
                                    ExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb2));
                                }
                                c02ef2 = c02ef3;
                                break;
                            case 3:
                                Intrinsics.checkExpressionValueIsNotNull(key4, "key");
                                boolean z3 = configItem.needCache;
                                try {
                                    C02EF.LJII(jsonObject, key4);
                                    JsonObject asJsonObject3 = jsonObject.getAsJsonObject(key4);
                                    JsonElement jsonElement6 = asJsonObject3 != null ? asJsonObject3.get("val") : null;
                                    boolean zLJ3 = C02EF.LJ(linkedHashMap, key4, z3, false);
                                    if (jsonElement6 != null) {
                                        C02EL c02elLJFF3 = C02EL.LJFF();
                                        Intrinsics.checkExpressionValueIsNotNull(c02elLJFF3, "DataProvider.getInstance()");
                                        Long lValueOf = (Long) c02elLJFF3.LJIIIZ().LIZ(key4, jsonElement6, Long.TYPE);
                                        if (lValueOf == null) {
                                            lValueOf = Long.valueOf(jsonElement6.getAsLong());
                                        }
                                        C02F2.INSTANCE.storeLongValue(key4, lValueOf.longValue());
                                        if (zLJ3) {
                                            ConfigCacheManager.LIZLLL(lValueOf, key4);
                                        }
                                    } else {
                                        C02F2.INSTANCE.erase(key4);
                                        if (zLJ3) {
                                            ConfigCacheManager.LIZJ(key4);
                                        }
                                    }
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.b.ie.abm.datacenter.precise.PreciseExposureManager", "saveLongValue", "java/lang/Throwable", ProfileManager.VERSION);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("PreciseExposureManager ");
                                    sb3.append(th3);
                                    sb3.append("  , key: ");
                                    sb3.append(key4);
                                    ExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb3));
                                }
                                c02ef2 = c02ef3;
                                break;
                            case 4:
                                Intrinsics.checkExpressionValueIsNotNull(key4, "key");
                                boolean z4 = configItem.needCache;
                                try {
                                    c02ef2.getClass();
                                    C02EF.LJII(jsonObject, key4);
                                    JsonObject asJsonObject4 = jsonObject.getAsJsonObject(key4);
                                    JsonElement jsonElement7 = asJsonObject4 != null ? asJsonObject4.get("val") : null;
                                    boolean zLJ4 = C02EF.LJ(linkedHashMap, key4, z4, false);
                                    if (jsonElement7 != null) {
                                        C02EL c02elLJFF4 = C02EL.LJFF();
                                        Intrinsics.checkExpressionValueIsNotNull(c02elLJFF4, "DataProvider.getInstance()");
                                        Double dValueOf = (Double) c02elLJFF4.LJIIIZ().LIZ(key4, jsonElement7, Double.TYPE);
                                        if (dValueOf == null) {
                                            dValueOf = Double.valueOf(jsonElement7.getAsDouble());
                                        }
                                        C02F2.INSTANCE.storeDoubleValue(key4, dValueOf.doubleValue());
                                        if (zLJ4) {
                                            ConfigCacheManager.LIZLLL(dValueOf, key4);
                                        }
                                    } else {
                                        C02F2.INSTANCE.erase(key4);
                                        if (zLJ4) {
                                            ConfigCacheManager.LIZJ(key4);
                                        }
                                    }
                                } catch (Throwable th4) {
                                    CatcherTrace.reportThrowable(th4, "c.b.ie.abm.datacenter.precise.PreciseExposureManager", "saveDoubleValue", "java/lang/Throwable", ProfileManager.VERSION);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("PreciseExposureManager ");
                                    sb4.append(th4);
                                    sb4.append("  , key: ");
                                    sb4.append(key4);
                                    ExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb4));
                                }
                                c02ef2 = c02ef3;
                                break;
                            case 5:
                                Intrinsics.checkExpressionValueIsNotNull(key4, "key");
                                boolean z5 = configItem.needCache;
                                try {
                                    c02ef2.getClass();
                                    C02EF.LJII(jsonObject, key4);
                                    JsonObject asJsonObject5 = jsonObject.getAsJsonObject(key4);
                                    JsonElement jsonElement8 = asJsonObject5 != null ? asJsonObject5.get("val") : null;
                                    boolean zLJ5 = C02EF.LJ(linkedHashMap, key4, z5, false);
                                    if (jsonElement8 != null) {
                                        C02EL c02elLJFF5 = C02EL.LJFF();
                                        Intrinsics.checkExpressionValueIsNotNull(c02elLJFF5, "DataProvider.getInstance()");
                                        Float fValueOf = (Float) c02elLJFF5.LJIIIZ().LIZ(key4, jsonElement8, Float.TYPE);
                                        if (fValueOf == null) {
                                            fValueOf = Float.valueOf(jsonElement8.getAsFloat());
                                        }
                                        C02F2.INSTANCE.storeFloatValue(key4, fValueOf.floatValue());
                                        if (zLJ5) {
                                            ConfigCacheManager.LIZLLL(fValueOf, key4);
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        C02F2.INSTANCE.erase(key4);
                                        if (zLJ5) {
                                            ConfigCacheManager.LIZJ(key4);
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                } catch (Throwable th5) {
                                    CatcherTrace.reportThrowable(th5, "c.b.ie.abm.datacenter.precise.PreciseExposureManager", "saveFloatValue", "java/lang/Throwable", ProfileManager.VERSION);
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("PreciseExposureManager ");
                                    sb5.append(th5);
                                    sb5.append("  , key: ");
                                    sb5.append(key4);
                                    ExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb5));
                                    break;
                                }
                            case 6:
                                Intrinsics.checkExpressionValueIsNotNull(key4, "key");
                                boolean z6 = configItem.needCache;
                                try {
                                    c02ef2.getClass();
                                    C02EF.LJII(jsonObject, key4);
                                    JsonObject asJsonObject6 = jsonObject.getAsJsonObject(key4);
                                    jsonElement = asJsonObject6 != null ? asJsonObject6.get("val") : null;
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                                try {
                                    boolean zLJ6 = C02EF.LJ(linkedHashMap, key4, z6, true);
                                    if (jsonElement != null) {
                                        C02EL c02elLJFF6 = C02EL.LJFF();
                                        Intrinsics.checkExpressionValueIsNotNull(c02elLJFF6, "DataProvider.getInstance()");
                                        String asString3 = (String) c02elLJFF6.LJIIIZ().LIZ(key4, jsonElement, String.class);
                                        if (asString3 == null) {
                                            asString3 = jsonElement.getAsString();
                                        }
                                        C02F2.INSTANCE.storeStringValue(key4, asString3);
                                        if (zLJ6) {
                                            ConfigCacheManager.LIZLLL(asString3, key4);
                                        }
                                    } else if (jsonObject.has(key4)) {
                                        C02F2.INSTANCE.storeStringValue(key4, null);
                                        if (zLJ6) {
                                            ConfigCacheManager.LIZLLL(null, key4);
                                        }
                                    } else {
                                        C02F2.INSTANCE.erase(key4);
                                        if (zLJ6) {
                                            ConfigCacheManager.LIZJ(key4);
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.precise.PreciseExposureManager", "saveStringValue", "java/lang/Throwable", ProfileManager.VERSION);
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("PreciseExposureManager ");
                                    sb6.append(th);
                                    sb6.append("  , key: ");
                                    sb6.append(key4);
                                    ExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb6));
                                }
                            case 7:
                                Intrinsics.checkExpressionValueIsNotNull(key4, "key");
                                boolean z7 = configItem.needCache;
                                try {
                                    c02ef2.getClass();
                                    C02EF.LJII(jsonObject, key4);
                                    JsonObject asJsonObject7 = jsonObject.getAsJsonObject(key4);
                                    JsonElement jsonElement9 = asJsonObject7 != null ? asJsonObject7.get("val") : null;
                                    boolean zLJ7 = C02EF.LJ(linkedHashMap, key4, z7, false);
                                    if (jsonElement9 != null) {
                                        C02EL c02elLJFF7 = C02EL.LJFF();
                                        Intrinsics.checkExpressionValueIsNotNull(c02elLJFF7, "DataProvider.getInstance()");
                                        String[] strArr = (String[]) c02elLJFF7.LJIIIZ().LIZ(key4, jsonElement9, String[].class);
                                        if (strArr == null) {
                                            C02F2 c02f2 = C02F2.INSTANCE;
                                            Intrinsics.checkExpressionValueIsNotNull(c02f2, "ConfigCenterRepo.INSTANCE");
                                            strArr = (String[]) c02f2.getGson().fromJson(jsonElement9, String[].class);
                                        }
                                        C02F2.INSTANCE.storeStringArrayValue(key4, strArr);
                                        if (zLJ7) {
                                            ConfigCacheManager.LIZLLL(strArr, key4);
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else if (jsonObject.has(key4)) {
                                        C02F2.INSTANCE.storeStringArrayValue(key4, null);
                                        if (zLJ7) {
                                            ConfigCacheManager.LIZLLL(null, key4);
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        C02F2.INSTANCE.erase(key4);
                                        if (zLJ7) {
                                            ConfigCacheManager.LIZJ(key4);
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                } catch (Throwable th8) {
                                    CatcherTrace.reportThrowable(th8, "c.b.ie.abm.datacenter.precise.PreciseExposureManager", "saveStringArrayValue", "java/lang/Throwable", ProfileManager.VERSION);
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append("PreciseExposureManager ");
                                    sb7.append(th8);
                                    sb7.append("  , key: ");
                                    sb7.append(key4);
                                    ExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb7));
                                    break;
                                }
                            case 8:
                                Intrinsics.checkExpressionValueIsNotNull(key4, "key");
                                boolean z8 = configItem.needCache;
                                c02ef2.getClass();
                                C02EF.LJI(jsonObject, key4, z8, linkedHashMap);
                                break;
                        }
                    }
                    Intrinsics.checkExpressionValueIsNotNull(key4, "key");
                    boolean z9 = configItem.needCache;
                    c02ef2.getClass();
                    C02EF.LJI(jsonObject, key4, z9, linkedHashMap);
                }
                Map<String, ConfigItem> map3 = AnonymousClass0000.LIZIZ;
                JsonObject jsonObject2 = new JsonObject();
                for (String key5 : jsonObject.keySet()) {
                    if (!((HashMap) map3).containsKey(key5)) {
                        Map<String, String> map4 = C02EF.LJ;
                        Intrinsics.checkExpressionValueIsNotNull(key5, "key");
                        JsonObject asJsonObject8 = jsonObject.getAsJsonObject(key5);
                        if (asJsonObject8 == null || (asJsonPrimitive = asJsonObject8.getAsJsonPrimitive("vid")) == null || (asString = asJsonPrimitive.getAsString()) == null) {
                            asString = "";
                        }
                        map4.put(key5, asString);
                        jsonObject2.add(key5, jsonObject.get(key5));
                    }
                }
                C02EM c02em = C02EM.LJ;
                synchronized (c02em) {
                    try {
                        c02em.LIZLLL = null;
                        c02em.LIZ.storeString("key_precise_exposure_unregistered_config", jsonObject2.toString());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.abm.datacenter.sto1.UnregisteredConfigCenterRepo", "storePreciseExposureUnregisterJsonObject", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                if (C02F1.LJFF()) {
                    try {
                        Set<Map.Entry<String, JsonElement>> setEntrySet2 = jsonObject.entrySet();
                        Intrinsics.checkExpressionValueIsNotNull(setEntrySet2, "jsonObject.entrySet()");
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet2, 10));
                        Iterator<T> it2 = setEntrySet2.iterator();
                        while (it2.hasNext()) {
                            Object value = ((Map.Entry) it2.next()).getValue();
                            Intrinsics.checkExpressionValueIsNotNull(value, "it.value");
                            arrayList2.add(((JsonElement) value).getAsJsonObject());
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            JsonPrimitive asJsonPrimitive3 = ((JsonObject) next).getAsJsonPrimitive("type");
                            Intrinsics.checkExpressionValueIsNotNull(asJsonPrimitive3, "it.getAsJsonPrimitive(\"type\")");
                            if (asJsonPrimitive3.getAsInt() == 2) {
                                arrayList3.add(next);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                        Iterator it4 = arrayList3.iterator();
                        while (it4.hasNext()) {
                            JsonPrimitive asJsonPrimitive4 = ((JsonObject) it4.next()).getAsJsonPrimitive("vid");
                            Intrinsics.checkExpressionValueIsNotNull(asJsonPrimitive4, "it.getAsJsonPrimitive(\"vid\")");
                            arrayList4.add(asJsonPrimitive4.getAsString());
                        }
                        array = arrayList4.toArray(new String[0]);
                    } catch (Throwable th9) {
                        CatcherTrace.reportThrowable(th9, "c.b.ie.abm.datacenter.precise.PreciseExposureManager", "saveUselessVids", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th9);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (array != null) {
                        String[] strArr2 = (String[]) array;
                        C02EF.LJII = ArraysKt___ArraysKt.toSet(strArr2);
                        C02EF.LIZIZ.storeStringArray("__useless_vids", strArr2);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            ExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                }
                String[] exposedVids = C02EF.LIZIZ.getStringArray("__exposed_vids", new String[0]);
                Intrinsics.checkExpressionValueIsNotNull(exposedVids, "exposedVids");
                List mutableList = ArraysKt___ArraysKt.toMutableList(exposedVids);
                Iterator it5 = mutableList.iterator();
                boolean z10 = false;
                while (it5.hasNext()) {
                    if (!C02EF.LIZLLL.containsKey(it5.next())) {
                        it5.remove();
                        z10 = true;
                    }
                }
                String strLIZLLL = C02EF.LIZLLL();
                Keva keva = C02EF.LIZIZ;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("{__exposed_vids_for_current_user}_{");
                sb8.append(strLIZLLL);
                sb8.append('}');
                String[] exposedVidsForCurrentUser = keva.getStringArray(StringBuilderCache.release(sb8), new String[0]);
                Intrinsics.checkExpressionValueIsNotNull(exposedVidsForCurrentUser, "exposedVidsForCurrentUser");
                List mutableList2 = ArraysKt___ArraysKt.toMutableList(exposedVidsForCurrentUser);
                Iterator it6 = mutableList2.iterator();
                while (it6.hasNext()) {
                    if (!C02EF.LIZLLL.containsKey(it6.next())) {
                        it6.remove();
                        z10 = true;
                    }
                }
                String[] unregisteredExposeVid = C02EF.LIZIZ.getStringArray("__unregistered_exposed_vids", new String[0]);
                Intrinsics.checkExpressionValueIsNotNull(unregisteredExposeVid, "unregisteredExposeVid");
                List mutableList3 = ArraysKt___ArraysKt.toMutableList(unregisteredExposeVid);
                Iterator it7 = mutableList3.iterator();
                while (it7.hasNext()) {
                    if (!((LinkedHashMap) C02EF.LJ).containsValue(it7.next())) {
                        it7.remove();
                        z10 = true;
                    }
                }
                if (z10) {
                    Keva keva2 = C02EF.LIZIZ;
                    Object[] array2 = mutableList.toArray(new String[0]);
                    if (array2 != null) {
                        keva2.storeStringArray("__exposed_vids", (String[]) array2);
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("{__exposed_vids_for_current_user}_{");
                        sb9.append(strLIZLLL);
                        sb9.append('}');
                        String strRelease = StringBuilderCache.release(sb9);
                        Object[] array3 = mutableList2.toArray(new String[0]);
                        if (array3 != null) {
                            keva2.storeStringArray(strRelease, (String[]) array3);
                            Object[] array4 = mutableList3.toArray(new String[0]);
                            if (array4 != null) {
                                keva2.storeStringArray("__unregistered_exposed_vids", (String[]) array4);
                                C02EF.LIZ();
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                }
                C02EF.LIZ();
                c02ef2.getClass();
                C02EF.LIZIZ(null);
            }
        }, new C694602gf()));
    }
}

package com.ss.android.ugc.aweme.feed.quick.helper;

import X.C419801dR;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ITagLocalReverseScenes;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ab.FeedTemplateTagReverseABSettings;
import com.ss.android.ugc.aweme.feed.quick.helper.FeedUnregisteredABHelper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FeedUnregisteredABHelper {
    public static final FeedUnregisteredABHelper LIZ = new FeedUnregisteredABHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedUnregisteredABHelper$defaultUnregisteredKeys$2) new Function0<List<String>>() { // from class: com.ss.android.ugc.aweme.feed.quick.helper.FeedUnregisteredABHelper$defaultUnregisteredKeys$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<String> invoke() {
            List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("tag_ecommerce_top_labels_reverse_scenes", "tag_watch_later_info_reverse_scenes", "tag_payment_tags_reverse_scenes", "tag_dislike_reverse_scenes", "tag_relation_label_100000_reverse_scenes", "tag_addic_data_reverse_scenes", "tag_relation_label_75_reverse_scenes", "tag_recommend_guide_reverse_scenes", "tag_relation_label_18_reverse_scenes", "tag_relation_label_26_reverse_scenes", "tag_relation_label_27_reverse_scenes", "tag_relation_label_28_reverse_scenes", "tag_relation_label_29_reverse_scenes", "tag_relation_label_30_reverse_scenes", "tag_relation_label_33_reverse_scenes", "tag_relation_label_39_reverse_scenes", "tag_relation_label_42_reverse_scenes", "tag_relation_label_43_reverse_scenes", "tag_relation_label_44_reverse_scenes", "tag_relation_label_45_reverse_scenes", "tag_relation_label_46_reverse_scenes", "tag_relation_label_47_reverse_scenes", "tag_relation_label_48_reverse_scenes", "tag_relation_label_54_reverse_scenes", "tag_relation_label_89_reverse_scenes", "tag_relation_label_90_reverse_scenes", "tag_relation_label_91_reverse_scenes", "tag_relation_label_93_reverse_scenes", "tag_relation_label_2748_reverse_scenes", "tag_relation_label_100002_reverse_scenes", "tag_relation_label_99_reverse_scenes", "tag_relation_label_100004_reverse_scenes", "tag_label_private_reverse_scenes", "tag_video_labels_2_reverse_scenes", "tag_video_labels_11_reverse_scenes", "tag_video_labels_12_reverse_scenes", "tag_video_labels_100_reverse_scenes", "tag_video_text_0_reverse_scenes", "tag_raw_ad_data_label_reverse_scenes", "tag_relation_label_17_reverse_scenes", "tag_relation_label_80_reverse_scenes", "tag_load_share_reverse_scenes", "button_40_reverse_scenes", "button_23_reverse_scenes", "button_4_reverse_scenes", "button_55_reverse_scenes", "button_56_reverse_scenes", "button_44_reverse_scenes");
            List<Integer> list = C419801dR.LIZ;
            Iterator<T> it = C419801dR.LIZ.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("button_");
                sb.append(iIntValue);
                sb.append("_reverse_scenes");
                listMutableListOf.add(StringBuilderCache.release(sb));
            }
            return listMutableListOf;
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((FeedUnregisteredABHelper$unregisterABRepo$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.feed.quick.helper.FeedUnregisteredABHelper$unregisterABRepo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("feed_unregistered_ab_repo", 0);
        }
    });
    public static final Lazy LIZLLL;

    public static Keva LIZIZ() {
        Object value = LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((FeedUnregisteredABHelper$settingConfigurationCallback$2) new Function0<ConfigurationCallbacks>() { // from class: com.ss.android.ugc.aweme.feed.quick.helper.FeedUnregisteredABHelper$settingConfigurationCallback$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ConfigurationCallbacks invoke() {
                return new ConfigurationCallbacks() { // from class: X.01dP
                    @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
                    public final void onChanged() {
                        Task.callInBackground(new Callable() { // from class: X.01dO
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                FeedUnregisteredABHelper.LIZ.getClass();
                                FeedUnregisteredABHelper.LIZIZ().clear();
                                for (String str : (List) FeedUnregisteredABHelper.LIZIZ.getValue()) {
                                    FeedUnregisteredABHelper feedUnregisteredABHelper = FeedUnregisteredABHelper.LIZ;
                                    try {
                                        String json = GsonUtil.getGson().toJson(ConfigCenter.getInstance().getValueByKey(str, false));
                                        feedUnregisteredABHelper.getClass();
                                        FeedUnregisteredABHelper.LIZIZ().storeString(str, json);
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.h.FeedUnregisteredABHelper", "onConfigurationCallback", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                                for (String str2 : (String[]) FeedTemplateTagReverseABSettings.LIZIZ.getValue()) {
                                    String strLIZ = C419901dS.LIZ(str2);
                                    if (strLIZ.length() != 0) {
                                        String string = ConfigCenter.getInstance().getValueByKey(strLIZ, false).toString();
                                        FeedUnregisteredABHelper.LIZ.getClass();
                                        FeedUnregisteredABHelper.LIZIZ().storeString(strLIZ, string);
                                    }
                                }
                                SettingsManager.getInstance().unregisterConfigurationCallbacks((ConfigurationCallbacks) FeedUnregisteredABHelper.LIZLLL.getValue());
                                return Unit.INSTANCE;
                            }
                        });
                    }
                };
            }
        });
        LIZLLL = lazy;
        SettingsManager.getInstance().registerConfigurationCallbacks((ConfigurationCallbacks) lazy.getValue());
    }

    public static String[] LIZ(String abKey) {
        String[] strArrValue;
        Object objCreateFailure;
        String asString;
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        ServiceManager.get();
        boolean z = true;
        Set setCom_ss_android_ugc_aweme_feed_plato_business_mainarchitecture_tag_ITagLocalReverseScenes = MonsterSingleTon.com_ss_android_ugc_aweme_feed_plato_business_mainarchitecture_tag_ITagLocalReverseScenes(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_plato_business_mainarchitecture_tag_ITagLocalReverseScenes, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_feed_plato_business_mainarchitecture_tag_ITagLocalReverseScenes.iterator();
        while (true) {
            if (it.hasNext()) {
                ITagLocalReverseScenes iTagLocalReverseScenes = (ITagLocalReverseScenes) it.next();
                if (Intrinsics.areEqual(iTagLocalReverseScenes.LIZ(), abKey)) {
                    strArrValue = iTagLocalReverseScenes.value();
                    break;
                }
            } else {
                strArrValue = null;
                break;
            }
        }
        if (strArrValue != null) {
            return strArrValue;
        }
        Keva kevaLIZIZ = LIZIZ();
        if (!kevaLIZIZ.contains(abKey)) {
            return null;
        }
        try {
            String string = kevaLIZIZ.getString(abKey, "");
            if (string != null && string.length() != 0) {
                z = false;
            }
            if (z) {
                objCreateFailure = null;
            } else {
                objCreateFailure = (JsonArray) GsonUtil.getGson().fromJson(string, JsonArray.class);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.h.FeedUnregisteredABHelper", "getStringArrayValueByKey", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JsonArray jsonArray = (JsonArray) objCreateFailure;
        if (jsonArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(jsonArray, 10));
        Iterator<JsonElement> it2 = jsonArray.iterator();
        while (it2.hasNext()) {
            JsonElement next = it2.next();
            if (!(next instanceof JsonPrimitive)) {
                asString = "";
            } else {
                asString = next.getAsString();
            }
            arrayList.add(asString);
        }
        return (String[]) arrayList.toArray(new String[0]);
    }
}

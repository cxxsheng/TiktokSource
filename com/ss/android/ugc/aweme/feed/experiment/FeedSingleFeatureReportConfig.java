package com.ss.android.ugc.aweme.feed.experiment;

import X.C02HT;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("feed_single_feature_upload_channel")
/* loaded from: classes.dex */
public final class FeedSingleFeatureReportConfig {

    @Group(isDefault = true)
    public static final C02HT LIZ = new C02HT(0, new String[0], new String[0]);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedSingleFeatureReportConfig$config$2) new Function0<C02HT>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedSingleFeatureReportConfig$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C02HT invoke() {
            return (C02HT) SettingsManager.getInstance().getValueSafely("feed_single_feature_upload_channel", C02HT.class, FeedSingleFeatureReportConfig.LIZ);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((FeedSingleFeatureReportConfig$featureSetInNotFirstReq$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedSingleFeatureReportConfig$featureSetInNotFirstReq$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            C02HT c02ht = (C02HT) FeedSingleFeatureReportConfig.LIZIZ.getValue();
            if (c02ht != null && c02ht.LIZ() > 0 && c02ht.LIZJ().length != 0) {
                return ArraysKt___ArraysKt.toSet(c02ht.LIZJ());
            }
            return SetsKt__SetsKt.emptySet();
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((FeedSingleFeatureReportConfig$featureSetInFirstReq$2) new Function0<Set<? extends String>>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedSingleFeatureReportConfig$featureSetInFirstReq$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            C02HT c02ht = (C02HT) FeedSingleFeatureReportConfig.LIZIZ.getValue();
            if (c02ht != null && c02ht.LIZ() > 0 && c02ht.LIZIZ().length != 0) {
                return ArraysKt___ArraysKt.toSet(c02ht.LIZIZ());
            }
            return SetsKt__SetsKt.emptySet();
        }
    });
}

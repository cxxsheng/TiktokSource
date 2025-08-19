package com.ss.android.ugc.aweme.ml.feature.pitaya;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYNormalCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.feature.store.PTYFeatureStoreInstance;
import com.ss.android.ugc.aweme.feature.api.PitayaFeatureCenterService;
import com.ss.android.ugc.aweme.ml.feature.pitaya.group.AWEFeaturePTYGroup;
import com.ss.android.ugc.aweme.ml.feature.pitaya.producer.CommercializeFeaturePTYProducer;
import com.ss.android.ugc.aweme.ml.feature.pitaya.producer.FantaFeaturePTYProducer;
import com.ss.android.ugc.aweme.ml.feature.pitaya.producer.FeedAwemeFeaturePTYProducer;
import com.ss.android.ugc.aweme.ml.feature.pitaya.producer.HomepageHotFeedFeaturePTYProducer;
import com.ss.android.ugc.aweme.ml.feature.pitaya.producer.IESBasicFeaturePTYProducer;
import com.ss.android.ugc.aweme.ml.feature.pitaya.producer.ManufacturerFeaturePTYProducer;
import com.ss.android.ugc.aweme.ml.feature.pitaya.producer.PortraitFeaturePTYProducer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PitayaFeatureCenterServiceImpl extends PitayaFeatureCenterService {
    public static volatile PitayaFeatureCenterServiceImpl LIZLLL;
    public boolean LIZ;
    public boolean LIZIZ;
    public int LIZJ;

    public static PitayaFeatureCenterServiceImpl LIZ() {
        if (LIZLLL == null) {
            synchronized (PitayaFeatureCenterServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new PitayaFeatureCenterServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.feature.api.PitayaFeatureCenterService, com.ss.android.ugc.aweme.feature.api.IPitayaFeatureCenterService
    public final void checkAndInit() {
        if (this.LIZ) {
            return;
        }
        System.currentTimeMillis();
        this.LIZ = true;
        if (!ABManager.getInstance().getBooleanValue(true, "feature_center_pitaya_switch", 31744, true)) {
            return;
        }
        PTYFeatureStoreInstance pTYFeatureStoreInstance = PTYFeatureStoreInstance.INSTANCE;
        pTYFeatureStoreInstance.getFeatureStore().registerFeatureProducer(IESBasicFeaturePTYProducer.INSTANCE, new PTYNormalCallback() { // from class: com.ss.android.ugc.aweme.ml.feature.pitaya.PitayaFeatureCenterServiceImpl.checkAndInit.1
            @Override // com.bytedance.pitaya.api.PTYNormalCallback
            public void onResult(boolean z, PTYError pTYError) {
                Integer numValueOf;
                Integer numValueOf2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("basic onResult: success:");
                sb.append(z);
                sb.append(" error:");
                sb.append(pTYError);
                sb.append(" code-");
                List<String> stacks = null;
                if (pTYError != null) {
                    numValueOf = Integer.valueOf(pTYError.getCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" subCode-");
                if (pTYError != null) {
                    numValueOf2 = Integer.valueOf(pTYError.getSubCode());
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(" stacks-");
                if (pTYError != null) {
                    stacks = pTYError.getStacks();
                }
                sb.append(stacks);
                StringBuilderCache.release(sb);
            }
        });
        pTYFeatureStoreInstance.getFeatureStore().registerFeatureProducer(FeedAwemeFeaturePTYProducer.INSTANCE, new PTYNormalCallback() { // from class: com.ss.android.ugc.aweme.ml.feature.pitaya.PitayaFeatureCenterServiceImpl.checkAndInit.2
            @Override // com.bytedance.pitaya.api.PTYNormalCallback
            public void onResult(boolean z, PTYError pTYError) {
                Integer numValueOf;
                Integer numValueOf2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("feed_aweme onResult: success:");
                sb.append(z);
                sb.append(" error:");
                sb.append(pTYError);
                sb.append(" code-");
                List<String> stacks = null;
                if (pTYError != null) {
                    numValueOf = Integer.valueOf(pTYError.getCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" subCode-");
                if (pTYError != null) {
                    numValueOf2 = Integer.valueOf(pTYError.getSubCode());
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(" stacks-");
                if (pTYError != null) {
                    stacks = pTYError.getStacks();
                }
                sb.append(stacks);
                StringBuilderCache.release(sb);
            }
        });
        pTYFeatureStoreInstance.getFeatureStore().registerFeatureProducer(HomepageHotFeedFeaturePTYProducer.INSTANCE, new PTYNormalCallback() { // from class: com.ss.android.ugc.aweme.ml.feature.pitaya.PitayaFeatureCenterServiceImpl.checkAndInit.3
            @Override // com.bytedance.pitaya.api.PTYNormalCallback
            public void onResult(boolean z, PTYError pTYError) {
                Integer numValueOf;
                Integer numValueOf2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("homepage_hot_feed onResult: success:");
                sb.append(z);
                sb.append(" error:");
                sb.append(pTYError);
                sb.append(" code-");
                List<String> stacks = null;
                if (pTYError != null) {
                    numValueOf = Integer.valueOf(pTYError.getCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" subCode-");
                if (pTYError != null) {
                    numValueOf2 = Integer.valueOf(pTYError.getSubCode());
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(" stacks-");
                if (pTYError != null) {
                    stacks = pTYError.getStacks();
                }
                sb.append(stacks);
                StringBuilderCache.release(sb);
            }
        });
        pTYFeatureStoreInstance.getFeatureStore().registerFeatureProducer(CommercializeFeaturePTYProducer.INSTANCE, new PTYNormalCallback() { // from class: com.ss.android.ugc.aweme.ml.feature.pitaya.PitayaFeatureCenterServiceImpl.checkAndInit.4
            @Override // com.bytedance.pitaya.api.PTYNormalCallback
            public void onResult(boolean z, PTYError pTYError) {
                Integer numValueOf;
                Integer numValueOf2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("commercial onResult: success:");
                sb.append(z);
                sb.append(" error:");
                sb.append(pTYError);
                sb.append(" code-");
                List<String> stacks = null;
                if (pTYError != null) {
                    numValueOf = Integer.valueOf(pTYError.getCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" subCode-");
                if (pTYError != null) {
                    numValueOf2 = Integer.valueOf(pTYError.getSubCode());
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(" stacks-");
                if (pTYError != null) {
                    stacks = pTYError.getStacks();
                }
                sb.append(stacks);
                StringBuilderCache.release(sb);
            }
        });
        pTYFeatureStoreInstance.getFeatureStore().registerFeatureProducer(PortraitFeaturePTYProducer.INSTANCE, new PTYNormalCallback() { // from class: com.ss.android.ugc.aweme.ml.feature.pitaya.PitayaFeatureCenterServiceImpl.checkAndInit.5
            @Override // com.bytedance.pitaya.api.PTYNormalCallback
            public void onResult(boolean z, PTYError pTYError) {
                Integer numValueOf;
                Integer numValueOf2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("portrait onResult: success:");
                sb.append(z);
                sb.append(" error:");
                sb.append(pTYError);
                sb.append(" code-");
                List<String> stacks = null;
                if (pTYError != null) {
                    numValueOf = Integer.valueOf(pTYError.getCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" subCode-");
                if (pTYError != null) {
                    numValueOf2 = Integer.valueOf(pTYError.getSubCode());
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(" stacks-");
                if (pTYError != null) {
                    stacks = pTYError.getStacks();
                }
                sb.append(stacks);
                StringBuilderCache.release(sb);
            }
        });
        pTYFeatureStoreInstance.getFeatureStore().registerFeatureProducer(FantaFeaturePTYProducer.INSTANCE, new PTYNormalCallback() { // from class: com.ss.android.ugc.aweme.ml.feature.pitaya.PitayaFeatureCenterServiceImpl.checkAndInit.6
            @Override // com.bytedance.pitaya.api.PTYNormalCallback
            public void onResult(boolean z, PTYError pTYError) {
                Integer numValueOf;
                Integer numValueOf2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fanta onResult: success:");
                sb.append(z);
                sb.append(" error:");
                sb.append(pTYError);
                sb.append(" code-");
                List<String> stacks = null;
                if (pTYError != null) {
                    numValueOf = Integer.valueOf(pTYError.getCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" subCode-");
                if (pTYError != null) {
                    numValueOf2 = Integer.valueOf(pTYError.getSubCode());
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(" stacks-");
                if (pTYError != null) {
                    stacks = pTYError.getStacks();
                }
                sb.append(stacks);
                StringBuilderCache.release(sb);
            }
        });
        pTYFeatureStoreInstance.getFeatureStore().registerFeatureProducer(ManufacturerFeaturePTYProducer.INSTANCE, new PTYNormalCallback() { // from class: com.ss.android.ugc.aweme.ml.feature.pitaya.PitayaFeatureCenterServiceImpl.checkAndInit.7
            @Override // com.bytedance.pitaya.api.PTYNormalCallback
            public void onResult(boolean z, PTYError pTYError) {
                Integer numValueOf;
                Integer numValueOf2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("manufacturer onResult: success:");
                sb.append(z);
                sb.append(" error:");
                sb.append(pTYError);
                sb.append(" code-");
                List<String> stacks = null;
                if (pTYError != null) {
                    numValueOf = Integer.valueOf(pTYError.getCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" subCode-");
                if (pTYError != null) {
                    numValueOf2 = Integer.valueOf(pTYError.getSubCode());
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(" stacks-");
                if (pTYError != null) {
                    stacks = pTYError.getStacks();
                }
                sb.append(stacks);
                StringBuilderCache.release(sb);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feature.api.PitayaFeatureCenterService, com.ss.android.ugc.aweme.feature.api.IPitayaFeatureCenterService
    public final void onTaskPageStatusChanged(String status, String enterFrom) {
        int i;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!this.LIZIZ && (i = this.LIZJ) < 32) {
            this.LIZJ = i + 1;
            PTYFeatureStoreInstance.INSTANCE.getFeatureStore().registerFeatureGroup(AWEFeaturePTYGroup.INSTANCE, new PTYNormalCallback() { // from class: com.ss.android.ugc.aweme.ml.feature.pitaya.PitayaFeatureCenterServiceImpl.onTaskPageStatusChanged.1
                @Override // com.bytedance.pitaya.api.PTYNormalCallback
                public void onResult(boolean z, PTYError pTYError) {
                    Integer numValueOf;
                    Integer numValueOf2;
                    PitayaFeatureCenterServiceImpl.this.LIZIZ = z;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("task page onResult: success:");
                    sb.append(z);
                    sb.append(" error:");
                    sb.append(pTYError);
                    sb.append(" code-");
                    List<String> stacks = null;
                    if (pTYError != null) {
                        numValueOf = Integer.valueOf(pTYError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(" subCode-");
                    if (pTYError != null) {
                        numValueOf2 = Integer.valueOf(pTYError.getSubCode());
                    } else {
                        numValueOf2 = null;
                    }
                    sb.append(numValueOf2);
                    sb.append(" stacks-");
                    if (pTYError != null) {
                        stacks = pTYError.getStacks();
                    }
                    sb.append(stacks);
                    StringBuilderCache.release(sb);
                }
            });
        }
        if (this.LIZIZ) {
            PTYFeatureStoreInstance pTYFeatureStoreInstance = PTYFeatureStoreInstance.INSTANCE;
            pTYFeatureStoreInstance.getFeatureStore().addFeature("task_page_status", status, "ies_pty");
            pTYFeatureStoreInstance.getFeatureStore().addFeature("enter_from", enterFrom, "ies_pty");
        }
    }

    @Override // com.ss.android.ugc.aweme.feature.api.PitayaFeatureCenterService, com.ss.android.ugc.aweme.feature.api.IPitayaFeatureCenterService
    public final void onSlideSpeedUpdate(Float f, Float f2, Float f3) {
        int i;
        if (!this.LIZIZ && (i = this.LIZJ) < 32) {
            this.LIZJ = i + 1;
            PTYFeatureStoreInstance.INSTANCE.getFeatureStore().registerFeatureGroup(AWEFeaturePTYGroup.INSTANCE, new PTYNormalCallback() { // from class: com.ss.android.ugc.aweme.ml.feature.pitaya.PitayaFeatureCenterServiceImpl.onSlideSpeedUpdate.1
                @Override // com.bytedance.pitaya.api.PTYNormalCallback
                public void onResult(boolean z, PTYError pTYError) {
                    Integer numValueOf;
                    Integer numValueOf2;
                    PitayaFeatureCenterServiceImpl.this.LIZIZ = z;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("slide onResult: success:");
                    sb.append(z);
                    sb.append(" error:");
                    sb.append(pTYError);
                    sb.append(" code-");
                    List<String> stacks = null;
                    if (pTYError != null) {
                        numValueOf = Integer.valueOf(pTYError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(" subCode-");
                    if (pTYError != null) {
                        numValueOf2 = Integer.valueOf(pTYError.getSubCode());
                    } else {
                        numValueOf2 = null;
                    }
                    sb.append(numValueOf2);
                    sb.append(" stacks-");
                    if (pTYError != null) {
                        stacks = pTYError.getStacks();
                    }
                    sb.append(stacks);
                    StringBuilderCache.release(sb);
                }
            });
        }
        if (this.LIZIZ && f != null && f2 != null && f3 != null) {
            PTYFeatureStoreInstance pTYFeatureStoreInstance = PTYFeatureStoreInstance.INSTANCE;
            pTYFeatureStoreInstance.getFeatureStore().addFeature("sliding_velocity", f.floatValue(), "ies_pty");
            pTYFeatureStoreInstance.getFeatureStore().addFeature("sliding_velocity_x", f2.floatValue(), "ies_pty");
            pTYFeatureStoreInstance.getFeatureStore().addFeature("sliding_velocity_y", f3.floatValue(), "ies_pty");
        }
    }

    @Override // com.ss.android.ugc.aweme.feature.api.PitayaFeatureCenterService, com.ss.android.ugc.aweme.feature.api.IPitayaFeatureCenterService
    public final void onContinuousClicksUpdate(float f, float f2, float f3, float f4) {
        int i;
        if (!this.LIZIZ && (i = this.LIZJ) < 32) {
            this.LIZJ = i + 1;
            PTYFeatureStoreInstance.INSTANCE.getFeatureStore().registerFeatureGroup(AWEFeaturePTYGroup.INSTANCE, new PTYNormalCallback() { // from class: com.ss.android.ugc.aweme.ml.feature.pitaya.PitayaFeatureCenterServiceImpl.onContinuousClicksUpdate.1
                @Override // com.bytedance.pitaya.api.PTYNormalCallback
                public void onResult(boolean z, PTYError pTYError) {
                    Integer numValueOf;
                    Integer numValueOf2;
                    PitayaFeatureCenterServiceImpl.this.LIZIZ = z;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("slide onResult: success:");
                    sb.append(z);
                    sb.append(" error:");
                    sb.append(pTYError);
                    sb.append(" code-");
                    List<String> stacks = null;
                    if (pTYError != null) {
                        numValueOf = Integer.valueOf(pTYError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(" subCode-");
                    if (pTYError != null) {
                        numValueOf2 = Integer.valueOf(pTYError.getSubCode());
                    } else {
                        numValueOf2 = null;
                    }
                    sb.append(numValueOf2);
                    sb.append(" stacks-");
                    if (pTYError != null) {
                        stacks = pTYError.getStacks();
                    }
                    sb.append(stacks);
                    StringBuilderCache.release(sb);
                }
            });
        }
        if (this.LIZIZ) {
            PTYFeatureStoreInstance pTYFeatureStoreInstance = PTYFeatureStoreInstance.INSTANCE;
            pTYFeatureStoreInstance.getFeatureStore().addFeature("continuous_clicks_start_x", f, "ies_pty");
            pTYFeatureStoreInstance.getFeatureStore().addFeature("continuous_clicks_start_y", f2, "ies_pty");
            pTYFeatureStoreInstance.getFeatureStore().addFeature("continuous_clicks_end_x", f3, "ies_pty");
            pTYFeatureStoreInstance.getFeatureStore().addFeature("continuous_clicks_end_y", f4, "ies_pty");
        }
    }
}

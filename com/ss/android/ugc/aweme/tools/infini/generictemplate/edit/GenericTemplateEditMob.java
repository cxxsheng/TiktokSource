package com.ss.android.ugc.aweme.tools.infini.generictemplate.edit;

import X.C0TMK;
import X.C500380Jd3;
import android.os.Bundle;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.utils.MobMvTypeUnifiedSwitch;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS20S2200000_18;
import kotlin.jvm.internal.ALambdaS2S2210000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class GenericTemplateEditMob {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(EventMapBuilder eventMapBuilder, CreationData creationData, Bundle bundle) {
        String templateId;
        MvMobModel mvMobModel;
        Long type;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (creationData != null) {
            SlideGenericTemplateModel slideGenericTemplateModelLJLIIIL = CreationReviewerExtKt.LJLIIIL(creationData);
            String creationId = creationData.getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = C500380Jd3.LIZ();
            }
            eventMapBuilder.appendParam("creation_id", creationId);
            eventMapBuilder.appendParam("shoot_way", C0TMK.LIZIZ(creationData));
            String strLJ = null;
            if (slideGenericTemplateModelLJLIIIL != null) {
                templateId = slideGenericTemplateModelLJLIIIL.getTemplateId();
            } else {
                templateId = null;
            }
            eventMapBuilder.appendParam("mv_id", templateId);
            if (slideGenericTemplateModelLJLIIIL != null && (type = slideGenericTemplateModelLJLIIIL.getType()) != null) {
                strLJ = GenericTemplateExtKt.LJ(MobMvTypeUnifiedSwitch.LIZ(), (int) type.longValue(), Long.valueOf(slideGenericTemplateModelLJLIIIL.getTemplateSubType().getType()));
            }
            eventMapBuilder.appendParam("mv_type", strLJ);
            List<InfiniPackData> packData = creationData.getEditorData().getPackData();
            int i = 0;
            if (!(packData instanceof Collection) || !packData.isEmpty()) {
                Iterator<T> it = packData.iterator();
                while (it.hasNext()) {
                    if (InfiniPackDataReviewerExtKt.LJJJJLL((InfiniPackData) it.next()) && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            eventMapBuilder.appendParam("live_cnt", i);
            if (slideGenericTemplateModelLJLIIIL != null && (mvMobModel = slideGenericTemplateModelLJLIIIL.getMvMobModel()) != null) {
                Integer liveCntTotal = mvMobModel.getLiveCntTotal();
                if (liveCntTotal != null) {
                    eventMapBuilder.appendParam("live_cnt_total", liveCntTotal.intValue());
                }
                Integer liveCntActive = mvMobModel.getLiveCntActive();
                if (liveCntActive != null) {
                    eventMapBuilder.appendParam("live_cnt_active", liveCntActive.intValue());
                }
                String mvScene = mvMobModel.getMvScene();
                String str = "";
                if (mvScene == null) {
                    mvScene = "";
                }
                eventMapBuilder.appendParam("mv_scene", mvScene);
                String mvSource = mvMobModel.getMvSource();
                if (mvSource != null) {
                    str = mvSource;
                }
                eventMapBuilder.appendParam("mv_source", str);
                return;
            }
            return;
        }
        if (bundle == null) {
            return;
        }
        String string = bundle.getString("creation_id");
        if (string != null) {
            eventMapBuilder.appendParam("creation_id", string);
        }
        String string2 = bundle.getString("shoot_way");
        if (string2 != null) {
            eventMapBuilder.appendParam("shoot_way", string2);
        }
        String string3 = bundle.getString("mv_id");
        if (string3 != null) {
            eventMapBuilder.appendParam("mv_id", string3);
        }
        String string4 = bundle.getString("mv_type");
        if (string4 == null) {
            return;
        }
        eventMapBuilder.appendParam("mv_type", string4);
    }

    public static void LIZJ(CreationData creationData, Bundle bundle, String enterFrom, String materialType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(materialType, "materialType");
        CreativeMonitorExperiment.LJII("enter_mv_cut_scene", new ALambdaS20S2200000_18(creationData, bundle, enterFrom, materialType, 2));
    }

    public static void LIZIZ(CreationData creationData, Bundle bundle, boolean z, String enterFrom, String materialType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(materialType, "materialType");
        CreativeMonitorExperiment.LJII("cancel_mv_cut", new ALambdaS2S2210000_18(creationData, bundle, z, enterFrom, materialType, 3));
    }

    public static void LIZLLL(CreationData creationData, Bundle bundle, boolean z, String enterFrom, String materialType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(materialType, "materialType");
        CreativeMonitorExperiment.LJII("save_mv_cut", new ALambdaS2S2210000_18(creationData, bundle, z, enterFrom, materialType, 4));
    }
}

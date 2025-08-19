package com.ss.android.ugc.aweme.tools.infini.generictemplate.config;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("tools_mix_material_edit_one_click_film")
/* loaded from: classes11.dex */
public final class MixMaterialEditOneClickFilm {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(618));

    @JvmStatic
    public static final boolean LIZ(CreationData creationData) {
        if (creationData == null || !((Boolean) LIZ.getValue()).booleanValue() || !CreationReviewerExtKt.y(creationData) || !CreationReviewerExtKt.h(creationData)) {
            return false;
        }
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if ((packData instanceof Collection) && packData.isEmpty()) {
            if (((!CreationReviewerExtKt.LLII(creationData) && creationData.getPixelPlasticModel() == null) || !EditOneClickFilmSupportFollowTemplate.LIZ()) && !CreationReviewerExtKt.L(creationData)) {
                return false;
            }
        } else {
            Iterator<T> it = packData.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                List<InfiniClipOriginalData> originDataList = ((InfiniPackData) it.next()).getOriginDataList();
                if (!(originDataList instanceof Collection) || !originDataList.isEmpty()) {
                    for (InfiniClipOriginalData infiniClipOriginalData : originDataList) {
                        if (infiniClipOriginalData.getType() == InfiniResourceMode.VIDEO && !infiniClipOriginalData.getLivePhoto()) {
                            if (CreationReviewerExtKt.LLII(creationData) || creationData.getPixelPlasticModel() != null) {
                                break;
                            }
                        }
                    }
                }
            }
        }
        if (CreationReviewerExtKt.LIZIZ(creationData) || CreationReviewerExtKt.LLLILZJ(creationData) || CreationReviewerExtKt.H(creationData) || CreationReviewerExtKt.k(creationData) || CreationReviewerExtKt.LLLLJI(creationData) || CreationReviewerExtKt.LLLFF(creationData) || CreationReviewerExtKt.w(creationData)) {
            return false;
        }
        return true;
    }
}

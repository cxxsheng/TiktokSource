package com.ss.android.ugc.aweme.tools.infini.sticker.delegate;

import X.InterfaceC733940Sjt;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniEditEffectDataDelegate implements InterfaceC733940Sjt {
    public final CreationData LIZ;

    @Override // X.InterfaceC733940Sjt
    public final String LJIIJJI() {
        return CreationReviewerExtKt.LJJIJIIJI(this.LIZ);
    }

    @Override // X.InterfaceC733940Sjt
    public final String pf() {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String effectListString;
        SlideGenericTemplateModel slideGenericTemplateModel;
        Long type;
        List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        for (InfiniPackData infiniPackData : packData) {
            InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
            if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && slideGenericTemplateModel.getUseGenericTemplate() && (type = slideGenericTemplateModel.getType()) != null && type.longValue() == 1 && LoaderUtil.INSTANCE.isNotNullOrEmpty(slideGenericTemplateModel.getTemplateId())) {
                effectListString = slideGenericTemplateModel.getTemplateId();
            } else {
                InfiniEditEffectData editPageEffectData2 = infiniPackData.getEditPageEffectData();
                if (editPageEffectData2 != null && (editPageSlideEffectMobModel = editPageEffectData2.getEditPageSlideEffectMobModel()) != null) {
                    effectListString = editPageSlideEffectMobModel.getEffectListString();
                }
            }
            if (effectListString != null) {
                arrayList.add(effectListString);
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(239), 31, null);
    }

    public InfiniEditEffectDataDelegate(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = creationData;
    }

    @Override // X.InterfaceC733940Sjt
    public final boolean LIZ(String packUuid) {
        Object next;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Iterator<T> it = this.LIZ.getEditorData().getPackData().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((InfiniPackData) next).getUuid(), packUuid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InfiniPackData infiniPackData = (InfiniPackData) next;
        if (infiniPackData != null) {
            return InfiniPackDataReviewerExtKt.LJJIJ(infiniPackData);
        }
        return false;
    }

    @Override // X.InterfaceC733940Sjt
    public final boolean LIZIZ(String packUuid) {
        Object next;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Iterator<T> it = this.LIZ.getEditorData().getPackData().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((InfiniPackData) next).getUuid(), packUuid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InfiniPackData infiniPackData = (InfiniPackData) next;
        if (infiniPackData != null) {
            return InfiniPackDataReviewerExtKt.LJJIJIL(infiniPackData);
        }
        return false;
    }
}

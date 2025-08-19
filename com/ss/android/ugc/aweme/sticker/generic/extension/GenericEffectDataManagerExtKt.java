package com.ss.android.ugc.aweme.sticker.generic.extension;

import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GenericEffectDataManagerExtKt {
    public static final boolean LIZ(GenericEffectPanelModel genericEffectPanelModel, IGenericEffectDataManager iGenericEffectDataManager) {
        Effect effect;
        String effectId;
        GenericTemplate genericTemplate;
        TaskStatus task;
        Intrinsics.checkNotNullParameter(iGenericEffectDataManager, "<this>");
        if (genericEffectPanelModel != null && ((effect = GenericEffectPanelModelKt.getEffect(genericEffectPanelModel)) == null || (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) == null || (task = genericTemplate.getTask()) == null || !task.isRefreshState())) {
            String effectId2 = genericEffectPanelModel.getEffectId();
            GenericEffectPanelModel currentEffect = iGenericEffectDataManager.getCurrentEffect();
            if (currentEffect != null) {
                effectId = currentEffect.getEffectId();
            } else {
                effectId = null;
            }
            if (Intrinsics.areEqual(effectId2, effectId)) {
                return true;
            }
        }
        return false;
    }

    public static final GenericEffectPanelModel findFirstNotDownload(IGenericEffectDataManager iGenericEffectDataManager, List<? extends GenericEffectPanelModel> stickers, int i, Function1<? super GenericEffectPanelModel, Boolean> judgeNeedPreDownload) {
        Intrinsics.checkNotNullParameter(iGenericEffectDataManager, "<this>");
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        Intrinsics.checkNotNullParameter(judgeNeedPreDownload, "judgeNeedPreDownload");
        if (stickers.size() - 2 < i) {
            return null;
        }
        if (i < 0) {
            i = 0;
        }
        int size = stickers.size();
        while (i < size) {
            if (judgeNeedPreDownload.invoke(stickers.get(i)).booleanValue()) {
                return stickers.get(i);
            }
            i++;
        }
        return null;
    }

    public static final List<GenericEffectPanelModel> findNextNCountNotDownload(IGenericEffectDataManager iGenericEffectDataManager, List<? extends GenericEffectPanelModel> stickers, int i, int i2, Function1<? super GenericEffectPanelModel, Boolean> judgeNeedPreDownload) {
        Intrinsics.checkNotNullParameter(iGenericEffectDataManager, "<this>");
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        Intrinsics.checkNotNullParameter(judgeNeedPreDownload, "judgeNeedPreDownload");
        if (stickers.size() - 2 < i) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i2 <= 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (i < 0) {
            i = 0;
        }
        int size = stickers.size();
        while (i < size) {
            if (judgeNeedPreDownload.invoke(stickers.get(i)).booleanValue()) {
                arrayList.add(stickers.get(i));
                if (arrayList.size() == i2) {
                    return arrayList;
                }
            }
            i++;
        }
        return arrayList;
    }
}

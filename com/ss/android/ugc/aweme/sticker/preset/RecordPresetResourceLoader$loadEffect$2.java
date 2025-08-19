package com.ss.android.ugc.aweme.sticker.preset;

import X.C0RQ5;
import X.C0RQG;
import X.C0RQU;
import X.C0RQX;
import X.C418540GMn;
import X.C701330RWe;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public /* synthetic */ class RecordPresetResourceLoader$loadEffect$2 extends FunctionReferenceImpl implements Function1<List<? extends Effect>, Unit> {
    public RecordPresetResourceLoader$loadEffect$2(Object obj) {
        super(1, obj, RecordPresetResourceLoader.class, "onFetchNormalEffectSuccess", "onFetchNormalEffectSuccess(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends Effect> list) {
        invoke2(list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<? extends Effect> p0) {
        RecordPresetResource recordPresetResourceCopy;
        Intrinsics.checkNotNullParameter(p0, "p0");
        RecordPresetResourceLoader recordPresetResourceLoader = (RecordPresetResourceLoader) this.receiver;
        recordPresetResourceLoader.getClass();
        Effect effect = p0.get(0);
        C0RQ5.LJFF(recordPresetResourceLoader.g, recordPresetResourceLoader.I, effect);
        ShortVideoContext shortVideoContext = recordPresetResourceLoader.g;
        RecordPresetResource recordPresetResource = shortVideoContext.L1;
        if (recordPresetResource != null) {
            if (recordPresetResourceLoader.LJJIIJ(effect)) {
                recordPresetResourceCopy = recordPresetResource.copy(recordPresetResource.effectId, null, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
            } else {
                recordPresetResourceCopy = recordPresetResource.copy(recordPresetResource.effectId, effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, recordPresetResource.customizedProp, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
            }
            shortVideoContext.L1 = recordPresetResourceCopy;
            ShortVideoContext shortVideoContext2 = recordPresetResourceLoader.g;
            RecordPresetResource recordPresetResource2 = shortVideoContext2.L1;
            ArrayList arrayList = new ArrayList();
            for (Object obj : p0) {
                if (!recordPresetResourceLoader.LJJIIJ(effect)) {
                    arrayList.add(obj);
                }
            }
            shortVideoContext2.L1 = recordPresetResource2.copy(recordPresetResource2.effectId, recordPresetResource2.effect, recordPresetResource2.musicId, recordPresetResource2.musicModel, recordPresetResource2.lastGroupId, recordPresetResource2.customizedPropId, recordPresetResource2.customizedProp, recordPresetResource2.imageTemplateId, recordPresetResource2.insertPropIds, arrayList, recordPresetResource2.effectSocialData, recordPresetResource2.extraMap);
            recordPresetResourceLoader.g.getEditReportModel().getShootWay();
            if (Intrinsics.areEqual(C0RQU.LIZ(effect), C0RQG.LIZ) || (C418540GMn.LJJJJJL(effect) && (Intrinsics.areEqual(recordPresetResourceLoader.g.getEditReportModel().getShootWay(), "chat") || recordPresetResourceLoader.g.LJIIIZ() != null))) {
                recordPresetResourceLoader.LJIILLIIL(effect);
                recordPresetResourceLoader.LJ();
            } else if (C0RQX.LJJIIJ(effect) && C701330RWe.LJJJLZIJ(recordPresetResourceLoader.g)) {
                recordPresetResourceLoader.LJIIZILJ(effect);
                recordPresetResourceLoader.LJ();
            } else {
                RecordPresetResource recordPresetResource3 = recordPresetResourceLoader.g.L1;
                Intrinsics.checkNotNullExpressionValue(recordPresetResource3, "recordPresetResource");
                recordPresetResourceLoader.LJIIIZ(recordPresetResource3);
            }
        }
    }
}

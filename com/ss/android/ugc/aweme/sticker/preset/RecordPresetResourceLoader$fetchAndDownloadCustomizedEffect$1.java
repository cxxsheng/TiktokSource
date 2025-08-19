package com.ss.android.ugc.aweme.sticker.preset;

import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final /* synthetic */ class RecordPresetResourceLoader$fetchAndDownloadCustomizedEffect$1 extends FunctionReferenceImpl implements Function1<List<? extends Effect>, Unit> {
    public RecordPresetResourceLoader$fetchAndDownloadCustomizedEffect$1(Object obj) {
        super(1, obj, RecordPresetResourceLoader.class, "onFetchCustomizedEffectSuccess", "onFetchCustomizedEffectSuccess(Ljava/util/List;)V", 0);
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
        ShortVideoContext shortVideoContext = recordPresetResourceLoader.g;
        if (recordPresetResourceLoader.LJJIIJ(effect)) {
            RecordPresetResource recordPresetResource = recordPresetResourceLoader.g.L1;
            recordPresetResourceCopy = recordPresetResource.copy(recordPresetResource.effectId, recordPresetResource.effect, recordPresetResource.musicId, recordPresetResource.musicModel, recordPresetResource.lastGroupId, recordPresetResource.customizedPropId, null, recordPresetResource.imageTemplateId, recordPresetResource.insertPropIds, recordPresetResource.effectList, recordPresetResource.effectSocialData, recordPresetResource.extraMap);
        } else {
            RecordPresetResource recordPresetResource2 = recordPresetResourceLoader.g.L1;
            recordPresetResourceCopy = recordPresetResource2.copy(recordPresetResource2.effectId, recordPresetResource2.effect, recordPresetResource2.musicId, recordPresetResource2.musicModel, recordPresetResource2.lastGroupId, recordPresetResource2.customizedPropId, effect, recordPresetResource2.imageTemplateId, recordPresetResource2.insertPropIds, recordPresetResource2.effectList, recordPresetResource2.effectSocialData, recordPresetResource2.extraMap);
        }
        shortVideoContext.L1 = recordPresetResourceCopy;
        RecordPresetResource recordPresetResource3 = recordPresetResourceLoader.g.L1;
        Intrinsics.checkNotNullExpressionValue(recordPresetResource3, "recordPresetResource");
        recordPresetResourceLoader.LJIIIIZZ(recordPresetResource3);
    }
}

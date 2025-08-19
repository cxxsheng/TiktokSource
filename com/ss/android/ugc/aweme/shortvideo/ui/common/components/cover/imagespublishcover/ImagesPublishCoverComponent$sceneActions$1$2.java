package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover;

import X.C761980To1;
import X.InterfaceC760050Tku;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.property.EnableNoteNewCoverWhenChange;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS122S0101000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class ImagesPublishCoverComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function3<Boolean, Integer, Integer, Unit> {
    public ImagesPublishCoverComponent$sceneActions$1$2(Object obj) {
        super(3, obj, ImagesPublishCoverComponent.class, "swapMediaPosition", "swapMediaPosition(ZII)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num, Integer num2) {
        invoke(bool.booleanValue(), num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, int i, int i2) {
        InterfaceC760050Tku interfaceC760050TkuD0;
        EffectTextModel effectTextModel;
        ImagesPublishCoverComponent imagesPublishCoverComponent = (ImagesPublishCoverComponent) this.receiver;
        if (imagesPublishCoverComponent.F0().getBusinessType().LIZIZ) {
            CreationData creationDataA1 = imagesPublishCoverComponent.a1();
            if (z) {
                if (i != i2) {
                    imagesPublishCoverComponent.H = true;
                }
                PublishMobHelper.LJJIFFI(creationDataA1, i, i2);
                PublishMobHelper.LJIILLIIL(creationDataA1, i, i2);
                C761980To1.LIZLLL(i2, creationDataA1, i);
                return;
            }
            List<InfiniPackData> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) creationDataA1.getEditorData().getPackData());
            mutableList.add(i2, mutableList.remove(i));
            creationDataA1.getEditorData().syncPackData(mutableList);
            return;
        }
        CreationData creationDataA12 = imagesPublishCoverComponent.a1();
        if (z) {
            if (i != i2) {
                imagesPublishCoverComponent.H = true;
            }
            if (i != i2) {
                if (i == 0 && i2 < creationDataA12.getEditorData().getPackData().size()) {
                    imagesPublishCoverComponent.setState(new ALambdaS122S0101000_18(i2, creationDataA12, 4));
                }
                if (i2 == 0 && creationDataA12.getEditorData().getPackData().size() > 1) {
                    imagesPublishCoverComponent.setState(new ALambdaS902S0100000_18(creationDataA12, 216));
                }
                if (i == 0 || i2 == 0) {
                    if (((Boolean) EnableNoteNewCoverWhenChange.LIZ.getValue()).booleanValue()) {
                        List<InfiniPackData> packData = creationDataA12.getEditorData().getPackData();
                        InfiniPackData infiniPackDataLIZLLL = CoverExtKt.LIZLLL(creationDataA12);
                        InfiniPackData infiniPackData = packData.get(0);
                        if (ImagesPublishCoverComponent.T0(infiniPackDataLIZLLL)) {
                            imagesPublishCoverComponent.b1(infiniPackDataLIZLLL, CoverExtKt.LJIIJ(infiniPackData, true), false, infiniPackData.getUuid());
                        } else {
                            imagesPublishCoverComponent.setState(new ALambdaS902S0100000_18(infiniPackData, 217));
                            CoverExtKt.LJIJI(creationDataA12, CoverExtKt.LJIIJ(infiniPackData, true));
                        }
                    } else {
                        CoverPublishModel coverPublishModel = creationDataA12.getPublishModel().getCoverPublishModel();
                        if (coverPublishModel != null && (effectTextModel = coverPublishModel.getEffectTextModel()) != null) {
                            effectTextModel.reset();
                        }
                        CoverExtKt.LJIJI(creationDataA12, creationDataA12.getEditorData().getPackData().get(0).getCoverUrl());
                    }
                    creationDataA12.getPublishModel().setCoverChanged(true);
                }
            }
            imagesPublishCoverComponent.Q0(creationDataA12);
            if (i != i2 && (interfaceC760050TkuD0 = imagesPublishCoverComponent.D0()) != null) {
                interfaceC760050TkuD0.Hl();
            }
            PublishMobHelper.LJJIFFI(creationDataA12, i, i2);
            PublishMobHelper.LJIILLIIL(creationDataA12, i, i2);
            C761980To1.LIZLLL(i2, creationDataA12, i);
            return;
        }
        List<InfiniPackData> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) creationDataA12.getEditorData().getPackData());
        mutableList2.add(i2, mutableList2.remove(i));
        creationDataA12.getEditorData().syncPackData(mutableList2);
    }
}

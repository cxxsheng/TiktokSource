package com.bytedance.caijing.sdk.infra.base.api.container.annieXCard;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes26.dex */
public interface ICJAnnieCardService extends ICJService {
    ICJAnnieCardFactory getCJAnnieCardFactory(CJAnnieLynxCardContext cJAnnieLynxCardContext, CJAnnieLynxCardModel cJAnnieLynxCardModel);

    ICJAnnieWebCardFactory getCJAnnieWebCardFactory(CJAnnieWebCardContext cJAnnieWebCardContext, CJAnnieWebCardModel cJAnnieWebCardModel);

    ICJAnnieWebCardFactory getCJBulletCardFactory(CJAnnieWebCardContext cJAnnieWebCardContext, CJAnnieWebCardModel cJAnnieWebCardModel);
}

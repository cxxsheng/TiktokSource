package com.ss.android.ugc.incentive_social.sendgold.adapter;

import X.C2184631AVe;
import X.C2184731AVo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes42.dex */
public final /* synthetic */ class GoldInteractionDialogViewHolder$4 extends FunctionReferenceImpl implements Function0<Boolean> {
    public GoldInteractionDialogViewHolder$4(Object obj) {
        super(0, obj, C2184631AVe.class, "isFromFamiliarAweme", "isFromFamiliarAweme()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        Aweme aweme;
        C2184631AVe c2184631AVe = (C2184631AVe) this.receiver;
        c2184631AVe.getClass();
        RelationService relationService = RelationService.INSTANCE;
        C2184731AVo c2184731AVoH2 = c2184631AVe.h2();
        if (c2184731AVoH2 != null) {
            aweme = c2184731AVoH2.g;
        } else {
            aweme = null;
        }
        return Boolean.valueOf(relationService.isAwemeFamiliar(aweme));
    }
}

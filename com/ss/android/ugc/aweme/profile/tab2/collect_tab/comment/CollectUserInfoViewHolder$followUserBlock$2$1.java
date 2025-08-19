package com.ss.android.ugc.aweme.profile.tab2.collect_tab.comment;

import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes33.dex */
public /* synthetic */ class CollectUserInfoViewHolder$followUserBlock$2$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    public CollectUserInfoViewHolder$followUserBlock$2$1(Object obj) {
        super(0, obj, CollectUserInfoViewHolder.class, "isFromFamiliarAweme", "isFromFamiliarAweme()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        CollectUserInfoViewHolder collectUserInfoViewHolder = (CollectUserInfoViewHolder) this.receiver;
        collectUserInfoViewHolder.getClass();
        return Boolean.valueOf(RelationService.INSTANCE.isAwemeFamiliar(collectUserInfoViewHolder.f11865m));
    }
}

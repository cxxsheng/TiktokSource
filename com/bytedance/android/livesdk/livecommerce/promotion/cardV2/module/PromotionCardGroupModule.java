package com.bytedance.android.livesdk.livecommerce.promotion.cardV2.module;

import X.C0OOR;
import X.InterfaceC622650ONo;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PromotionCardGroupModule extends QUIModule {
    public final View a;
    public final LivePromotionCardArgsV2 b;
    public final InterfaceC622650ONo c;
    public final Map<PromotionCardModuleName, Integer> d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PromotionCardGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C0OOR(this.b, this.c, this.d);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionCardGroupModule(View rootView, LivePromotionCardArgsV2 argument, InterfaceC622650ONo containerAbility, Map<PromotionCardModuleName, Integer> moduleIdMap) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(argument, "argument");
        Intrinsics.checkNotNullParameter(containerAbility, "containerAbility");
        Intrinsics.checkNotNullParameter(moduleIdMap, "moduleIdMap");
        this.a = rootView;
        this.b = argument;
        this.c = containerAbility;
        this.d = moduleIdMap;
    }
}

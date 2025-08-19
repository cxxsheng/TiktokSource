package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ChooseMediaConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes5.dex */
public final class HostChooseMediaAbility$startECommerceIMMediaChooseActivity$1 extends Lambda implements Function1<IExternalService, Unit> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ int $albumDuration;
    public final /* synthetic */ Fragment $fragment;
    public final /* synthetic */ int $maxCount;
    public final /* synthetic */ String $nextButtonTitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostChooseMediaAbility$startECommerceIMMediaChooseActivity$1(Fragment fragment, Activity activity, int i, int i2, String str) {
        super(1);
        this.$fragment = fragment;
        this.$activity = activity;
        this.$albumDuration = i;
        this.$maxCount = i2;
        this.$nextButtonTitle = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
        IExternalService execute = iExternalService;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.ecommerceIMService().startECommerceIMMediaChooseActivity(this.$fragment, this.$activity, new ChooseMediaConfig(this.$albumDuration, this.$maxCount, this.$nextButtonTitle, false, ""), 2200);
        return Unit.INSTANCE;
    }
}

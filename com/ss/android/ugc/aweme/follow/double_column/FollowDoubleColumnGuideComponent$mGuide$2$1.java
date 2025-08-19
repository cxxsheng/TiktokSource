package com.ss.android.ugc.aweme.follow.double_column;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.double_column.activity.DoubleColumnActivity;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class FollowDoubleColumnGuideComponent$mGuide$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public FollowDoubleColumnGuideComponent$mGuide$2$1(Object obj) {
        super(0, obj, FollowDoubleColumnGuideComponent.class, "startDoubleColumnActivity", "startDoubleColumnActivity()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AbsFollowPageComponent absFollowPageComponent = (AbsFollowPageComponent) this.receiver;
        FragmentActivity fragmentActivityLJIILIIL = absFollowPageComponent.LJIILIIL();
        Intrinsics.checkNotNull(fragmentActivityLJIILIIL);
        FragmentActivity fragmentActivityLJIILIIL2 = absFollowPageComponent.LJIILIIL();
        Intrinsics.checkNotNull(fragmentActivityLJIILIIL2);
        Intent intent = new Intent(fragmentActivityLJIILIIL2, (Class<?>) DoubleColumnActivity.class);
        intent.putExtra("enter_from", "homepage_follow");
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(fragmentActivityLJIILIIL, intent);
    }
}

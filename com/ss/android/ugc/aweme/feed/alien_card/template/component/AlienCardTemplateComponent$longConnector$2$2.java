package com.ss.android.ugc.aweme.feed.alien_card.template.component;

import X.C1675600tb1;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.alien_card.real_time.AlienCardTemplateRefreshMessage;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes28.dex */
public /* synthetic */ class AlienCardTemplateComponent$longConnector$2$2 extends FunctionReferenceImpl implements Function2<AlienCardTemplateRefreshMessage, Aweme, Unit> {
    public AlienCardTemplateComponent$longConnector$2$2(Object obj) {
        super(2, obj, AlienCardTemplateComponent.class, "onReceiveLongConnectMsg", "onReceiveLongConnectMsg(Lcom/ss/android/ugc/aweme/feed/alien_card/real_time/AlienCardTemplateRefreshMessage;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(AlienCardTemplateRefreshMessage alienCardTemplateRefreshMessage, Aweme aweme) {
        invoke2(alienCardTemplateRefreshMessage, aweme);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AlienCardTemplateRefreshMessage p0, Aweme p1) {
        Lifecycle lifecycle;
        LifecycleCoroutineScope coroutineScope;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        AlienCardTemplateComponent alienCardTemplateComponent = (AlienCardTemplateComponent) this.receiver;
        alienCardTemplateComponent.getClass();
        Set<String> set = C1675600tb1.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveLongConnectMsg msg: ");
        sb.append(p0);
        C1675600tb1.LJIILJJIL(null, StringBuilderCache.release(sb), "homepage_hot");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("收到长连接更新卡片消息，通知类型：");
        sb2.append(p0.LIZ.description());
        sb2.append("，卡片 bizId：");
        sb2.append(p0.LIZJ);
        String msg = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullParameter(msg, "msg");
        Fragment fragment = alienCardTemplateComponent.getFragment();
        if (fragment == null || (lifecycle = fragment.getLifecycle()) == null || (coroutineScope = LifecycleKt.getCoroutineScope(lifecycle)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AlienCardTemplateComponent$onReceiveLongConnectMsg$1(alienCardTemplateComponent, p0, p1, null), 2, null);
    }
}

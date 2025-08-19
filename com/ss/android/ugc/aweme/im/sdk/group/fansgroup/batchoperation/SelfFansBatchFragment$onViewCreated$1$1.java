package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.send.BatchSendComponent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.send.SelfFansSessionListActivity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public /* synthetic */ class SelfFansBatchFragment$onViewCreated$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public SelfFansBatchFragment$onViewCreated$1$1(Object obj) {
        super(0, obj, SelfFansBatchFragment.class, "startFansGroupSessionList", "startFansGroupSessionList()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Intent] */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ?? EmptyList;
        SelfFansBatchFragment selfFansBatchFragment = (SelfFansBatchFragment) this.receiver;
        if (selfFansBatchFragment.getActivity() != null) {
            FragmentActivity context = selfFansBatchFragment.getActivity();
            Intrinsics.checkNotNull(context);
            ArrayList arrayList = new ArrayList();
            BatchSendComponent batchSendComponent = selfFansBatchFragment.f;
            if (batchSendComponent != null) {
                HashSet<String> hashSet = batchSendComponent.h;
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
                Iterator<String> it = hashSet.iterator();
                while (it.hasNext()) {
                    EmptyList.add(it.next());
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(EmptyList);
            Intrinsics.checkNotNullParameter(context, "context");
            ?? intent = new Intent(context, (Class<?>) SelfFansSessionListActivity.class);
            intent.putStringArrayListExtra("session_id_list", arrayList);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }
}

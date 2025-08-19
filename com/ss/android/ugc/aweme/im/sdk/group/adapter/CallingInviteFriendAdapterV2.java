package com.ss.android.ugc.aweme.im.sdk.group.adapter;

import X.AbstractC396590Fa2;
import X.C397870Fc6;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public final class CallingInviteFriendAdapterV2 extends BaseSelectListAdapter<IMContact> {
    public final int F;
    public final EnterRelationParams G;
    public final Lazy H;
    public final String I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f10706J;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> K;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final Function3<Integer, Integer, View, Unit> LLLZ() {
        return this.K;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LLLZIL(final String str) {
        Bundle bundle;
        final String string;
        EnterRelationParams enterRelationParams = this.G;
        if (enterRelationParams == null || (bundle = enterRelationParams.H0) == null || (string = bundle.getString("origin_scheme")) == null || string.length() == 0) {
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        IMExtKt.LJIJJLI(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.adapter.CallingInviteFriendAdapterV2$parseFlowerParam$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                objectRef.element = Uri.parse(string).getQueryParameter(str);
                return Unit.INSTANCE;
            }
        }, (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                Exception e = exc;
                Intrinsics.checkNotNullParameter(e, "e");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return Unit.INSTANCE;
            }
        });
        return (String) objectRef.element;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final AbstractC396590Fa2 LLLZI(int i, ViewGroup parent, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new C397870Fc6(parent, this.G);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CallingInviteFriendAdapterV2(androidx.lifecycle.LifecycleOwner r4, int r5, com.ss.android.ugc.aweme.im.service.model.EnterRelationParams r6) {
        /*
            r3 = this;
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r3.<init>(r4)
            r3.F = r5
            r3.G = r6
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2> r0 = com.ss.android.ugc.aweme.im.sdk.group.viewmodel.CallingInviteFriendViewModelV2.class
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            kotlin.jvm.internal.ALambdaS282S0300000_8 r1 = new kotlin.jvm.internal.ALambdaS282S0300000_8
            r0 = 15
            r1.<init>(r4, r2, r2, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r3.H = r0
            java.lang.String r0 = "CallingInviteFriendAdapter"
            r3.I = r0
            if (r6 == 0) goto L3d
            android.os.Bundle r1 = r6.H0
            if (r1 == 0) goto L3d
            java.lang.String r0 = "flower"
            boolean r1 = r1.getBoolean(r0)
            r0 = 1
            if (r1 != r0) goto L3d
        L32:
            r3.f10706J = r0
            kotlin.jvm.internal.ALambdaS1019S0100000_34 r1 = new kotlin.jvm.internal.ALambdaS1019S0100000_34
            r0 = 6
            r1.<init>(r3, r0)
            r3.K = r1
            return
        L3d:
            r0 = 0
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.group.adapter.CallingInviteFriendAdapterV2.<init>(androidx.lifecycle.LifecycleOwner, int, com.ss.android.ugc.aweme.im.service.model.EnterRelationParams):void");
    }
}

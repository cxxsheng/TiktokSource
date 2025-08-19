package com.ss.android.ugc.aweme.im.creama;

import X.AbstractC396590Fa2;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public final class FriendRadioSelectAdapter extends BaseSelectListAdapter<IMContact> {
    public final EnterRelationParams F;
    public final boolean G;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> H;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final Function3<Integer, Integer, View, Unit> LLLZ() {
        return this.H;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LLLZIL(final String str) {
        Bundle bundle;
        final String string;
        EnterRelationParams enterRelationParams = this.F;
        if (enterRelationParams == null || (bundle = enterRelationParams.H0) == null || (string = bundle.getString("origin_scheme")) == null || string.length() == 0) {
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        IMExtKt.LJIJJLI(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.creama.FriendRadioSelectAdapter$parseFlowerParam$1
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendRadioSelectAdapter(LifecycleOwner owner, EnterRelationParams enterRelationParams) {
        Bundle bundle;
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.F = enterRelationParams;
        boolean z = false;
        if (enterRelationParams != null && (bundle = enterRelationParams.H0) != null && bundle.getBoolean("pineapple")) {
            z = true;
        }
        this.G = z;
        this.H = new ALambdaS996S0100000_8(this, 11);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
    public final AbstractC396590Fa2 LLLZI(int i, ViewGroup parent, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new FriendRadioSelectViewHolder(parent, this.F);
    }
}

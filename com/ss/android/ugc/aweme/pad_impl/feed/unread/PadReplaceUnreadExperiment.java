package com.ss.android.ugc.aweme.pad_impl.feed.unread;

import X.C781160Udr;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@ABKey("pad_replace_unread_experiment")
/* loaded from: classes13.dex */
public final class PadReplaceUnreadExperiment {

    @Group(isDefault = true)
    public static final C781160Udr LIZ = new C781160Udr(false, 30000, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(788));

    @JvmStatic
    public static final boolean LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return ((C781160Udr) LIZIZ.getValue()).LIZLLL().contains(type);
    }
}

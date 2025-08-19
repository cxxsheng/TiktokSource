package com.bytedance.ies.ugc.aweme.book.book.share;

import X.C1349230l6c;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class BookSharePackage extends LinkDefaultSharePackage {
    public static final /* synthetic */ int b = 0;
    public final C1349230l6c a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookSharePackage(SharePackage.Builder builder, C1349230l6c param) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
    }
}

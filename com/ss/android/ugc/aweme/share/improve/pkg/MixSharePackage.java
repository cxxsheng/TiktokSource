package com.ss.android.ugc.aweme.share.improve.pkg;

import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MixSharePackage extends LinkDefaultSharePackage {
    public static final /* synthetic */ int b = 0;
    public final MixStruct a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixSharePackage(SharePackage.Builder builder, MixStruct mix) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(mix, "mix");
        this.a = mix;
    }
}

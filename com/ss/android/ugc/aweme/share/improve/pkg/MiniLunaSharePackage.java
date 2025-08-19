package com.ss.android.ugc.aweme.share.improve.pkg;

import X.C1092940eRF;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MiniLunaSharePackage extends LinkDefaultSharePackage {
    public static final /* synthetic */ int d = 0;
    public final C1092940eRF a;
    public final Aweme b;
    public final IImShareCallback c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniLunaSharePackage(C1092940eRF lunaShareInfo, Aweme aweme, IImShareCallback iImShareCallback, SharePackage.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(lunaShareInfo, "lunaShareInfo");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.a = lunaShareInfo;
        this.b = aweme;
        this.c = iImShareCallback;
    }
}

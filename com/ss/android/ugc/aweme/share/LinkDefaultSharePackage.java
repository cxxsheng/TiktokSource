package com.ss.android.ugc.aweme.share;

import X.AbstractC20673315oG;
import X.C20673115oE;
import X.C20703015t3;
import X.InterfaceC1094210eTI;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class LinkDefaultSharePackage extends SharePackage {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkDefaultSharePackage(SharePackage.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SharePackage
    public AbstractC20673315oG selectContent(InterfaceC1094210eTI channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        String strLIZ = C20703015t3.LIZ(getUrl(), channel);
        C20703015t3.LIZ(getUrlV2(), channel);
        getUrlV2Version();
        return new C20673115oE(strLIZ, getTitle(), getDescription());
    }
}

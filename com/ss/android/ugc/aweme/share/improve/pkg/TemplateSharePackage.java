package com.ss.android.ugc.aweme.share.improve.pkg;

import X.AbstractC20673315oG;
import X.InterfaceC1094210eTI;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class TemplateSharePackage extends LinkDefaultSharePackage {
    public static final /* synthetic */ int b = 0;
    public final TemplateResponseItem a;

    @Override // com.ss.android.ugc.aweme.share.LinkDefaultSharePackage, com.ss.android.ugc.aweme.sharer.ui.SharePackage
    public final AbstractC20673315oG selectContent(InterfaceC1094210eTI channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return super.selectContent(channel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateSharePackage(SharePackage.Builder builder, TemplateResponseItem template) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(template, "template");
        this.a = template;
    }
}

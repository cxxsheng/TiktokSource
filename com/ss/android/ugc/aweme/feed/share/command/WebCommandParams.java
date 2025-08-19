package com.ss.android.ugc.aweme.feed.share.command;

import X.C20655115lK;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.share.CommandShareParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class WebCommandParams extends ShareCommandParams {
    public static final WebCommandParams INSTANCE = new WebCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        CommandShareParams commandShareParamsLIZ = C20655115lK.LIZ(sharePackage);
        if (commandShareParamsLIZ != null) {
            ArrayList<String> objectNames = commandShareParamsLIZ.getObjectNames();
            if (objectNames == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return objectNames;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00bd  */
    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.backflow.command.CommandMessage LJIIJ(com.ss.android.ugc.aweme.sharer.ui.SharePackage r12) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.share.command.WebCommandParams.LJIIJ(com.ss.android.ugc.aweme.sharer.ui.SharePackage):com.ss.android.ugc.aweme.backflow.command.CommandMessage");
    }
}

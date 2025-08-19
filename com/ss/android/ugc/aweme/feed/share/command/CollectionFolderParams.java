package com.ss.android.ugc.aweme.feed.share.command;

import X.C10W6;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.share.improve.pkg.CollectionFolderSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CollectionFolderParams extends ShareCommandParams {
    public static final CollectionFolderParams INSTANCE = new CollectionFolderParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final String LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        String string;
        Bundle extras;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!(sharePackage instanceof CollectionFolderSharePackage) || (extras = sharePackage.getExtras()) == null || (string = extras.getString("folder_owner_name")) == null) {
            string = "";
        }
        return CollectionsKt__CollectionsJVMKt.listOf(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.backflow.command.CommandMessage LJIIJ(com.ss.android.ugc.aweme.sharer.ui.SharePackage r8) {
        /*
            r7 = this;
            java.lang.String r0 = "sharePackage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r6 = r8 instanceof com.ss.android.ugc.aweme.share.improve.pkg.CollectionFolderSharePackage
            r0 = 0
            if (r6 == 0) goto Lb
            r0 = r8
        Lb:
            java.lang.String r5 = ""
            if (r0 == 0) goto L15
            java.lang.String r4 = r0.getIdentifier()
            if (r4 != 0) goto L16
        L15:
            r4 = r5
        L16:
            com.ss.android.ugc.aweme.profile.IProfileService r0 = com.ss.android.ugc.aweme.profile.ProfileServiceImpl.LIZ()
            X.10Pz r3 = r0.collectionFolderService()
            if (r3 == 0) goto L46
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "2"
            r2.putString(r1, r0)
            java.lang.String r2 = r3.LIZ(r2, r4)
            if (r2 == 0) goto L46
        L32:
            if (r6 == 0) goto L3b
            java.lang.String r0 = r8.getIdentifier()
            if (r0 == 0) goto L3b
            r5 = r0
        L3b:
            com.ss.android.ugc.aweme.backflow.command.CommandMessageV1 r1 = new com.ss.android.ugc.aweme.backflow.command.CommandMessageV1
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.<init>(r5, r0, r2)
            return r1
        L46:
            r2 = r5
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.share.command.CollectionFolderParams.LJIIJ(com.ss.android.ugc.aweme.sharer.ui.SharePackage):com.ss.android.ugc.aweme.backflow.command.CommandMessage");
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final void LJIJ(int i, String enterFrom, SharePackage sharePackage) {
        String str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("click_button", "");
        String string2 = sharePackage.getExtras().getString("author_id", "");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("platform", string);
        eventMapBuilderNewBuilder.appendParam("schema_type", i);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (C10W6.LJJ(string2)) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("others_folder", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_favourite_folder", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.command.CollectionFolderParams", "com.ss.android.ugc.aweme.feed.share.command.CollectionFolderParams", "onShowDialogMob", "(ILjava/lang/String;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
    }
}

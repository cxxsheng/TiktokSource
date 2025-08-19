package com.ss.android.ugc.aweme.feed.share.command;

import X.C20662215mT;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class EmojiResourceCommandParams extends ShareCommandParams {
    public static final EmojiResourceCommandParams INSTANCE = new EmojiResourceCommandParams();

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return CollectionsKt__CollectionsKt.mutableListOf(sharePackage.getTitle());
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://im/emoji/store_detail/");
        sb.append(sharePackage.getExtras().getLong("emoji_resource_id"));
        return new CommandMessageV1(String.valueOf(sharePackage.getExtras().getLong("emoji_resource_id")), new HashMap(), StringBuilderCache.release(sb));
    }

    @Override // X.C1094460eTh
    public final void LJII(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Bundle extras = sharePackage.getExtras();
        extras.putString("panel_name", "share_2row_panel");
        String string = extras.getString("enter_from");
        long j = extras.getLong("emoji_resource_id");
        String string2 = extras.getString("author_id");
        String string3 = extras.getString("click_button");
        String string4 = extras.getString("enter_method");
        String string5 = extras.getString("chat_type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        eventMapBuilderNewBuilder.appendParam("emoji_set_id", j);
        eventMapBuilderNewBuilder.appendParam("emoji_author_id", string2);
        eventMapBuilderNewBuilder.appendParam("platform", string3);
        eventMapBuilderNewBuilder.appendParam("chat_type", string5);
        eventMapBuilderNewBuilder.appendParam("enter_method", string4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_emoji_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.pkg.EmojiResourceSharePackage", "com.ss.android.ugc.aweme.share.improve.pkg.EmojiResourceSharePackage$Companion", "mobShareSuccess", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
    }
}

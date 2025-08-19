package com.ss.android.ugc.aweme.im.sdk.group.config;

import X.InterfaceC2249731Cum;
import com.bytedance.im.core.model.Conversation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public /* synthetic */ class GroupConfigsManager$supportSyncWallPaperOther$4$1 extends FunctionReferenceImpl implements Function2<InterfaceC2249731Cum, Conversation, Boolean> {
    public static final GroupConfigsManager$supportSyncWallPaperOther$4$1 INSTANCE = new GroupConfigsManager$supportSyncWallPaperOther$4$1();

    public GroupConfigsManager$supportSyncWallPaperOther$4$1() {
        super(2, InterfaceC2249731Cum.class, "supportSyncWallPaperOther", "supportSyncWallPaperOther(Lcom/bytedance/im/core/model/Conversation;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(InterfaceC2249731Cum p0, Conversation conversation) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.LJJJLIIL(conversation));
    }
}

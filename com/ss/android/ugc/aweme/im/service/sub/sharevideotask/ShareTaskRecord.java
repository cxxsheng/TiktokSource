package com.ss.android.ugc.aweme.im.service.sub.sharevideotask;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ShareTaskRecord {
    public List<Pair<String, String>> insertNoticeMsgId = new ArrayList();

    public final List<Pair<String, String>> getInsertNoticeMsgId() {
        return this.insertNoticeMsgId;
    }

    public final void setInsertNoticeMsgId(List<Pair<String, String>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.insertNoticeMsgId = list;
    }
}

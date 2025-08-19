package com.ss.android.ugc.aweme.im.business.chat.feature.input.old;

import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.Map;

/* loaded from: classes29.dex */
public interface IMentionApi extends ExposeApi {
    void addMentionText(IMMember iMMember, Map<String, String> map);

    void addMentionText(AtCollectionType atCollectionType, String str, Map<String, String> map);

    void mentionIfNeed(IMMember iMMember);

    void removeMentionText(IMMember iMMember);

    void removeMentionText(AtCollectionType atCollectionType);
}

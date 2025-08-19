package com.ss.android.ugc.aweme.im.business.chat.feature.input.old;

import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.view.AtCollectionType;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.List;
import java.util.Map;

/* loaded from: classes29.dex */
public interface IMentionCompatible extends ExposeApi {
    void addMentionText(IMMember iMMember, Map<String, String> map);

    void addMentionText(AtCollectionType atCollectionType, String str, Map<String, String> map);

    void addTextWithExt(String str, Map<String, String> map);

    void jumpMentionInput(List<String> list, String str, boolean z, String str2);

    void mentionIfNeed(IMMember iMMember);

    void removeMentionText(IMMember iMMember);

    void removeMentionText(AtCollectionType atCollectionType);

    void urgeLeaveMsgClick4Fans(String str, String str2, String str3);

    void urgeLeaveMsgClick4GroupOwner(String str, String str2, AtCollectionType atCollectionType);
}

package com.ss.android.ugc.aweme.commercialize.anchors.api;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.util.HashMap;

/* loaded from: classes18.dex */
public interface IAdFeedAnchorEventService {
    void LIZ(int i, Object obj, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, String str);

    void LIZIZ(int i, long j, Object obj, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct);

    void LIZJ(Object obj, View view, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z, long j, long j2);

    void LIZLLL(int i, long j, Object obj, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct);

    void LJ(int i, HashMap<String, String> map, Aweme aweme, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct);
}

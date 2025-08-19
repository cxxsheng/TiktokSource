package com.ss.android.ugc.aweme.discover.model;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GsIconStructKt {
    public static final String LIZIZ(GuideSearchWord guideSearchWord) {
        Object obj;
        Intrinsics.checkNotNullParameter(guideSearchWord, "<this>");
        Map<String, Object> logInfo = guideSearchWord.getLogInfo();
        if (logInfo != null && (obj = logInfo.get("spu_id")) != null) {
            return obj.toString();
        }
        return null;
    }

    public static final String LIZJ(GuideSearchWord guideSearchWord) {
        Object obj;
        Intrinsics.checkNotNullParameter(guideSearchWord, "<this>");
        Map<String, Object> logInfo = guideSearchWord.getLogInfo();
        if (logInfo != null && (obj = logInfo.get("words_type")) != null) {
            return obj.toString();
        }
        return null;
    }

    public static final String LIZ(GsIconStruct gsIconStruct) {
        Intrinsics.checkNotNullParameter(gsIconStruct, "<this>");
        if (gsIconStruct.getIconImg() != null) {
            List<String> urlList = gsIconStruct.getIconImg().getUrlList();
            if (urlList != null) {
                return (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
            }
            return null;
        }
        return gsIconStruct.getText();
    }
}

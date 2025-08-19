package com.ss.android.ugc.aweme.teen.search;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.api.ICommonSearchService;
import com.ss.android.ugc.aweme.teen.base.model.GeneralCard;
import com.ss.android.ugc.aweme.teen.search.general.model.TeenSearchGeneralResponse;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumPair;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumResponse;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchMix;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchUserResponse;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes22.dex */
public final class SearchServiceImpl implements ICommonSearchService {
    public static volatile SearchServiceImpl LIZ;

    public static SearchServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (SearchServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SearchServiceImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ss.android.ugc.aweme.teen.api.ICommonSearchService
    public final Map<String, String> getSearchNetQualityParams(Request request, SsResponse<?> response) throws UnsupportedEncodingException {
        LinkedHashMap linkedHashMap;
        TeenSearchAlbumResponse teenSearchAlbumResponse;
        TeenSearchUserResponse teenSearchUserResponse;
        TeenSearchGeneralResponse teenSearchGeneralResponse;
        TeenSearchMix teenSearchMix;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        String path = request.getPath();
        if (path != null) {
            switch (path.hashCode()) {
                case -1966967952:
                    if (path.equals("/aweme/v1/minor/album/search/")) {
                        linkedHashMap = new LinkedHashMap();
                        String queryParameter = Uri.parse(request.getUrl()).getQueryParameter("offset");
                        if (queryParameter != null) {
                            String strDecode = URLDecoder.decode(queryParameter, "utf-8");
                            Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
                            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strDecode);
                            if (intOrNull != null) {
                                int iIntValue = intOrNull.intValue();
                                if (iIntValue > 0) {
                                    linkedHashMap.put("refresh_type", "2");
                                } else if (iIntValue == 0) {
                                    linkedHashMap.put("refresh_type", ProfileManager.VERSION);
                                }
                            }
                        }
                        String queryParameter2 = Uri.parse(request.getUrl()).getQueryParameter("is_first_refresh");
                        if (queryParameter2 != null) {
                            String strDecode2 = URLDecoder.decode(queryParameter2, "utf-8");
                            Intrinsics.checkNotNullExpressionValue(strDecode2, "decode(...)");
                            Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(strDecode2);
                            if (intOrNull2 != null) {
                                linkedHashMap.put("is_first", String.valueOf(intOrNull2.intValue()));
                            }
                        }
                        Object objBody = response.body();
                        if ((objBody instanceof TeenSearchAlbumResponse) && (teenSearchAlbumResponse = (TeenSearchAlbumResponse) objBody) != null) {
                            List<TeenSearchAlbumPair> searchAlbumList = teenSearchAlbumResponse.getSearchAlbumList();
                            if (searchAlbumList != null && !searchAlbumList.isEmpty()) {
                                linkedHashMap.put("is_empty", ProfileManager.VERSION);
                                break;
                            } else {
                                linkedHashMap.put("is_empty", "2");
                                break;
                            }
                        }
                    }
                    break;
                case -886898839:
                    if (path.equals("/aweme/v1/minor/ky_teen/search/author_list/")) {
                        linkedHashMap = new LinkedHashMap();
                        String queryParameter3 = Uri.parse(request.getUrl()).getQueryParameter("offset");
                        if (queryParameter3 != null) {
                            String strDecode3 = URLDecoder.decode(queryParameter3, "utf-8");
                            Intrinsics.checkNotNullExpressionValue(strDecode3, "decode(...)");
                            Integer intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(strDecode3);
                            if (intOrNull3 != null) {
                                int iIntValue2 = intOrNull3.intValue();
                                if (iIntValue2 > 0) {
                                    linkedHashMap.put("refresh_type", "2");
                                } else if (iIntValue2 == 0) {
                                    linkedHashMap.put("refresh_type", ProfileManager.VERSION);
                                }
                            }
                        }
                        String queryParameter4 = Uri.parse(request.getUrl()).getQueryParameter("is_first_refresh");
                        if (queryParameter4 != null) {
                            String strDecode4 = URLDecoder.decode(queryParameter4, "utf-8");
                            Intrinsics.checkNotNullExpressionValue(strDecode4, "decode(...)");
                            Integer intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(strDecode4);
                            if (intOrNull4 != null) {
                                linkedHashMap.put("is_first", String.valueOf(intOrNull4.intValue()));
                            }
                        }
                        Object objBody2 = response.body();
                        if ((objBody2 instanceof TeenSearchUserResponse) && (teenSearchUserResponse = (TeenSearchUserResponse) objBody2) != null) {
                            List<User> userList = teenSearchUserResponse.getUserList();
                            if (userList != null && !userList.isEmpty()) {
                                linkedHashMap.put("is_empty", ProfileManager.VERSION);
                                break;
                            } else {
                                linkedHashMap.put("is_empty", "2");
                                break;
                            }
                        }
                    }
                    break;
                case -794855913:
                    if (path.equals("/aweme/v1/minor/search/general/")) {
                        linkedHashMap = new LinkedHashMap();
                        String queryParameter5 = Uri.parse(request.getUrl()).getQueryParameter("cursor");
                        if (queryParameter5 != null) {
                            String strDecode5 = URLDecoder.decode(queryParameter5, "utf-8");
                            Intrinsics.checkNotNullExpressionValue(strDecode5, "decode(...)");
                            Integer intOrNull5 = StringsKt__StringNumberConversionsKt.toIntOrNull(strDecode5);
                            if (intOrNull5 != null) {
                                int iIntValue3 = intOrNull5.intValue();
                                if (iIntValue3 > 0) {
                                    linkedHashMap.put("refresh_type", "2");
                                } else if (iIntValue3 == 0) {
                                    linkedHashMap.put("refresh_type", ProfileManager.VERSION);
                                }
                            }
                        }
                        String queryParameter6 = Uri.parse(request.getUrl()).getQueryParameter("is_first_refresh");
                        if (queryParameter6 != null) {
                            String strDecode6 = URLDecoder.decode(queryParameter6, "utf-8");
                            Intrinsics.checkNotNullExpressionValue(strDecode6, "decode(...)");
                            Integer intOrNull6 = StringsKt__StringNumberConversionsKt.toIntOrNull(strDecode6);
                            if (intOrNull6 != null) {
                                linkedHashMap.put("is_first", String.valueOf(intOrNull6.intValue()));
                            }
                        }
                        Object objBody3 = response.body();
                        if ((objBody3 instanceof TeenSearchGeneralResponse) && (teenSearchGeneralResponse = (TeenSearchGeneralResponse) objBody3) != null) {
                            List<GeneralCard> cardList = teenSearchGeneralResponse.getCardList();
                            if (cardList != null && !cardList.isEmpty()) {
                                linkedHashMap.put("is_empty", ProfileManager.VERSION);
                                break;
                            } else {
                                linkedHashMap.put("is_empty", "2");
                                break;
                            }
                        }
                    }
                    break;
                case 77633009:
                    if (path.equals("/aweme/v1/minor/ky_teen/search/item_list/")) {
                        linkedHashMap = new LinkedHashMap();
                        String queryParameter7 = Uri.parse(request.getUrl()).getQueryParameter("offset");
                        if (queryParameter7 != null) {
                            String strDecode7 = URLDecoder.decode(queryParameter7, "utf-8");
                            Intrinsics.checkNotNullExpressionValue(strDecode7, "decode(...)");
                            Integer intOrNull7 = StringsKt__StringNumberConversionsKt.toIntOrNull(strDecode7);
                            if (intOrNull7 != null) {
                                int iIntValue4 = intOrNull7.intValue();
                                if (iIntValue4 > 0) {
                                    linkedHashMap.put("refresh_type", "2");
                                } else if (iIntValue4 == 0) {
                                    linkedHashMap.put("refresh_type", ProfileManager.VERSION);
                                }
                            }
                        }
                        String queryParameter8 = Uri.parse(request.getUrl()).getQueryParameter("is_first_refresh");
                        if (queryParameter8 != null) {
                            String strDecode8 = URLDecoder.decode(queryParameter8, "utf-8");
                            Intrinsics.checkNotNullExpressionValue(strDecode8, "decode(...)");
                            Integer intOrNull8 = StringsKt__StringNumberConversionsKt.toIntOrNull(strDecode8);
                            if (intOrNull8 != null) {
                                linkedHashMap.put("is_first", String.valueOf(intOrNull8.intValue()));
                            }
                        }
                        Object objBody4 = response.body();
                        if ((objBody4 instanceof TeenSearchMix) && (teenSearchMix = (TeenSearchMix) objBody4) != null) {
                            List<Aweme> awemeList = teenSearchMix.getAwemeList();
                            if (awemeList != null && !awemeList.isEmpty()) {
                                linkedHashMap.put("is_empty", ProfileManager.VERSION);
                                break;
                            } else {
                                linkedHashMap.put("is_empty", "2");
                                break;
                            }
                        }
                    }
                    break;
            }
            if (!linkedHashMap.containsKey("is_first")) {
                linkedHashMap.put("is_first", "0");
            }
            if (!linkedHashMap.containsKey("is_empty")) {
                linkedHashMap.put("is_empty", "0");
            }
            if (!linkedHashMap.containsKey("refresh_type")) {
                linkedHashMap.put("refresh_type", "0");
            }
            return linkedHashMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }
}

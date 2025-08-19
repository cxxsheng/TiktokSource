package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.model.utils.AwemeExtUtils;
import com.ss.android.ugc.aweme.feed.model.utils.UrlCompressedCrashAB;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.CompressedUrlList;
import com.ss.ugc.aweme.ImageGearedStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt__GroupingJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class FeedResponseRevertBeforeHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    private final boolean areListsEqualIgnoringOrder(final List<String> list, final List<String> list2) {
        Map mapEachCount;
        Map mapEachCount2 = null;
        if (list != null) {
            mapEachCount = GroupingKt__GroupingJVMKt.eachCount(new Grouping<String, String>() { // from class: X.0UsU
                @Override // kotlin.collections.Grouping
                public final Iterator<String> sourceIterator() {
                    return list.iterator();
                }

                @Override // kotlin.collections.Grouping
                public final String keyOf(String str) {
                    return str;
                }
            });
        } else {
            mapEachCount = null;
        }
        if (list2 != null) {
            mapEachCount2 = GroupingKt__GroupingJVMKt.eachCount(new Grouping<String, String>() { // from class: X.0UsV
                @Override // kotlin.collections.Grouping
                public final Iterator<String> sourceIterator() {
                    return list2.iterator();
                }

                @Override // kotlin.collections.Grouping
                public final String keyOf(String str) {
                    return str;
                }
            });
        }
        return Intrinsics.areEqual(mapEachCount, mapEachCount2);
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) throws JSONException {
        List<Aweme> items;
        List<String> urlList;
        boolean z;
        UrlModel avatarThumb;
        List<String> urlList2;
        String imprId;
        List<String> urlList3;
        String jSONString;
        String imprId2;
        UrlModel avatarThumb2;
        CompressedUrlList compressedUrlList;
        UrlModel avatarThumb3;
        UrlModel avatarThumb4;
        CompressedUrlList compressedUrlList2;
        CompressedUrlList compressedUrlList3;
        CompressedUrlList compressedUrlList4;
        UrlModel avatarThumb5;
        FeedItemList feedItemList = interfaceC1020340cY9.request().LIZ;
        if (feedItemList != null && (items = feedItemList.getItems()) != null) {
            for (Aweme aweme : items) {
                User author = aweme.getAuthor();
                String jSONString2 = null;
                if (author != null && (avatarThumb5 = author.getAvatarThumb()) != null) {
                    urlList = avatarThumb5.getUrlList();
                } else {
                    urlList = null;
                }
                AwemeExtUtils awemeExtUtils = AwemeExtUtils.INSTANCE;
                LogPbBean logPb = feedItemList.getLogPb();
                if (logPb != null) {
                    logPb.getImprId();
                }
                awemeExtUtils.getClass();
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    UrlModel avatarThumb6 = author2.getAvatarThumb();
                    if (avatarThumb6 != null) {
                        AwemeExtUtils.LIZ(avatarThumb6);
                    }
                    UrlModel avatarLarger = author2.getAvatarLarger();
                    if (avatarLarger != null) {
                        AwemeExtUtils.LIZ(avatarLarger);
                    }
                    UrlModel avatarMedium = author2.getAvatarMedium();
                    if (avatarMedium != null) {
                        AwemeExtUtils.LIZ(avatarMedium);
                    }
                    UrlModel urlModel = author2.avatar168x168;
                    if (urlModel != null) {
                        AwemeExtUtils.LIZ(urlModel);
                    }
                    UrlModel urlModel2 = author2.avatar300x300;
                    if (urlModel2 != null) {
                        AwemeExtUtils.LIZ(urlModel2);
                    }
                }
                Music music = aweme.getMusic();
                if (music != null) {
                    UrlModel coverThumb = music.getCoverThumb();
                    if (coverThumb != null) {
                        AwemeExtUtils.LIZ(coverThumb);
                    }
                    UrlModel playUrl = music.getPlayUrl();
                    if (playUrl != null) {
                        AwemeExtUtils.LIZ(playUrl);
                    }
                    UrlModel urlModel3 = music.avatarLarge;
                    if (urlModel3 != null) {
                        AwemeExtUtils.LIZ(urlModel3);
                    }
                    UrlModel avatarThumb7 = music.getAvatarThumb();
                    if (avatarThumb7 != null) {
                        AwemeExtUtils.LIZ(avatarThumb7);
                    }
                    UrlModel urlModel4 = music.avatarMedium;
                    if (urlModel4 != null) {
                        AwemeExtUtils.LIZ(urlModel4);
                    }
                }
                Video video = aweme.getVideo();
                if (video != null) {
                    VideoUrlModel playAddr = video.getPlayAddr();
                    if (playAddr != null) {
                        AwemeExtUtils.LIZ(playAddr);
                    }
                    UrlModel downloadAddr = video.getDownloadAddr();
                    if (downloadAddr != null) {
                        AwemeExtUtils.LIZ(downloadAddr);
                    }
                    List<BitRate> rawBitRate = video.getRawBitRate();
                    if (rawBitRate != null) {
                        Iterator<T> it = rawBitRate.iterator();
                        while (it.hasNext()) {
                            UrlModel playAddr2 = ((BitRate) it.next()).getPlayAddr();
                            if (playAddr2 != null) {
                                AwemeExtUtils.INSTANCE.getClass();
                                AwemeExtUtils.LIZ(playAddr2);
                            }
                        }
                    }
                    UrlModel cover = video.getCover();
                    if (cover != null) {
                        AwemeExtUtils.INSTANCE.getClass();
                        AwemeExtUtils.LIZ(cover);
                    }
                    UrlModel originCover = video.getOriginCover();
                    if (originCover != null) {
                        AwemeExtUtils.INSTANCE.getClass();
                        AwemeExtUtils.LIZ(originCover);
                    }
                    UrlModel dynamicCover = video.getDynamicCover();
                    if (dynamicCover != null) {
                        AwemeExtUtils.INSTANCE.getClass();
                        AwemeExtUtils.LIZ(dynamicCover);
                    }
                    UrlModel animatedCover = video.getAnimatedCover();
                    if (animatedCover != null) {
                        AwemeExtUtils.INSTANCE.getClass();
                        AwemeExtUtils.LIZ(animatedCover);
                    }
                }
                List<ImageUrlStruct> list = aweme.images;
                if (list != null) {
                    for (ImageUrlStruct imageUrlStruct : list) {
                        AwemeExtUtils.INSTANCE.getClass();
                        if (imageUrlStruct != null && (compressedUrlList4 = imageUrlStruct.compressedUrlList) != null && compressedUrlList4.enable) {
                            List<String> listLIZIZ = AwemeExtUtils.LIZIZ(compressedUrlList4);
                            if (!((ArrayList) listLIZIZ).isEmpty()) {
                                imageUrlStruct.urlList = listLIZIZ;
                            }
                        }
                    }
                }
                List<ImageInfo> imageInfos = aweme.getImageInfos();
                if (imageInfos != null) {
                    for (ImageInfo imageInfo : imageInfos) {
                        UrlModel labelLarge = imageInfo.getLabelLarge();
                        if (labelLarge != null) {
                            AwemeExtUtils.INSTANCE.getClass();
                            AwemeExtUtils.LIZ(labelLarge);
                        }
                        UrlModel labelThumb = imageInfo.getLabelThumb();
                        if (labelThumb != null) {
                            AwemeExtUtils.INSTANCE.getClass();
                            AwemeExtUtils.LIZ(labelThumb);
                        }
                    }
                }
                List<ImageGearedStruct> list2 = aweme.imgBitrate;
                if (list2 != null) {
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        List<ImageUrlStruct> list3 = ((ImageGearedStruct) it2.next()).images;
                        if (list3 != null) {
                            for (ImageUrlStruct imageUrlStruct2 : list3) {
                                AwemeExtUtils.INSTANCE.getClass();
                                if (imageUrlStruct2 != null && (compressedUrlList3 = imageUrlStruct2.compressedUrlList) != null && compressedUrlList3.enable) {
                                    List<String> listLIZIZ2 = AwemeExtUtils.LIZIZ(compressedUrlList3);
                                    if (!((ArrayList) listLIZIZ2).isEmpty()) {
                                        imageUrlStruct2.urlList = listLIZIZ2;
                                    }
                                }
                            }
                        }
                    }
                }
                UrlCompressedCrashAB.INSTANCE.getClass();
                if (UrlCompressedCrashAB.LIZ()) {
                    User author3 = aweme.getAuthor();
                    if (author3 != null && (avatarThumb4 = author3.getAvatarThumb()) != null && (compressedUrlList2 = avatarThumb4.compressedUrlList) != null && compressedUrlList2.enable) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str = "no";
                    String str2 = "";
                    if (z) {
                        User author4 = aweme.getAuthor();
                        if (author4 != null && (avatarThumb3 = author4.getAvatarThumb()) != null) {
                            urlList3 = avatarThumb3.getUrlList();
                        } else {
                            urlList3 = null;
                        }
                        if (!areListsEqualIgnoringOrder(urlList, urlList3)) {
                            JSONObject jSONObject = new JSONObject();
                            String aid = aweme.getAid();
                            if (aid == null) {
                                aid = "";
                            }
                            jSONObject.put("aid", aid);
                            if (urlList != null) {
                                jSONString = FormatExtensionKtKt.toJSONString(urlList);
                            } else {
                                jSONString = null;
                            }
                            jSONObject.put("origin_url_list", jSONString);
                            User author5 = aweme.getAuthor();
                            if (author5 != null && (avatarThumb2 = author5.getAvatarThumb()) != null && (compressedUrlList = avatarThumb2.compressedUrlList) != null) {
                                jSONString2 = FormatExtensionKtKt.toJSONString(compressedUrlList);
                            }
                            jSONObject.put("compressed_url_list", jSONString2);
                            jSONObject.put("reqeustid", aweme.getRequestId());
                            LogPbBean logPb2 = feedItemList.getLogPb();
                            if (logPb2 == null || (imprId2 = logPb2.getImprId()) == null) {
                                imprId2 = "no";
                            }
                            jSONObject.put("logpb", imprId2);
                            jSONObject.put("enter_from", "check");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("url_compressed_crash_event", jSONObject, "com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedResponseRevertBeforeHandler", "com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedResponseRevertBeforeHandler", "handle", "(Lcom/ss/android/ugc/aweme/handler/TetrisHandler$Chain;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "0");
                        }
                    }
                    User author6 = aweme.getAuthor();
                    if (author6 != null && (avatarThumb = author6.getAvatarThumb()) != null && (urlList2 = avatarThumb.getUrlList()) != null && urlList2.isEmpty()) {
                        JSONObject jSONObject2 = new JSONObject();
                        String aid2 = aweme.getAid();
                        if (aid2 != null) {
                            str2 = aid2;
                        }
                        jSONObject2.put("aid", str2);
                        jSONObject2.put("enter_from", "after");
                        LogPbBean logPb3 = feedItemList.getLogPb();
                        if (logPb3 != null && (imprId = logPb3.getImprId()) != null) {
                            str = imprId;
                        }
                        jSONObject2.put("logpb", str);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("url_compressed_crash_event", jSONObject2, "com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedResponseRevertBeforeHandler", "com.ss.android.ugc.aweme.feed.presenter.msghandler.FeedResponseRevertBeforeHandler", "handle", "(Lcom/ss/android/ugc/aweme/handler/TetrisHandler$Chain;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "0");
                    }
                }
            }
        }
        Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }
}

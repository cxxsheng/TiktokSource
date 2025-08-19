package com.ss.android.ugc.aweme.inspire.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.setting.InspirationDetailPageDefaultCoverUrl;
import com.ss.android.ugc.aweme.setting.InspirationTabAllMaterialsSupportCollection;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class RecordInspireKt {
    public static final boolean LIZ(MaterialDetail materialDetail) {
        Intrinsics.checkNotNullParameter(materialDetail, "<this>");
        if (materialDetail.getType() == InspirationMaterialType.ImageTemplate.getType() || LIZIZ(materialDetail)) {
            return true;
        }
        return false;
    }

    public static final void LIZJ(ImageUrlStruct imageUrlStruct) {
        String str;
        Intrinsics.checkNotNullParameter(imageUrlStruct, "<this>");
        String str2 = imageUrlStruct.uri;
        if (str2 == null || StringsKt__StringsKt.isBlank(str2)) {
            List<String> list = imageUrlStruct.urlList;
            if (list == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null) {
                str = "";
            }
            imageUrlStruct.uri = Md5Utils.hexDigest(str);
        }
    }

    public static final boolean LIZIZ(MaterialDetail materialDetail) {
        Intrinsics.checkNotNullParameter(materialDetail, "<this>");
        if (materialDetail.getType() != InspirationMaterialType.VideoTemplateVimo.getType() && materialDetail.getType() != InspirationMaterialType.VideoTemplatePixel.getType() && materialDetail.getType() != InspirationMaterialType.VideoTemplateXingTu.getType() && materialDetail.getType() != InspirationMaterialType.UlikeVimoTemplate.getType() && materialDetail.getType() != InspirationMaterialType.UlikeTemplate.getType()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.feed.model.Aweme LIZLLL(com.ss.android.ugc.aweme.inspire.model.MaterialDetail r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r1 = r6.getType()
            com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType r0 = com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType.AigcEffect
            int r0 = r0.getType()
            if (r1 != r0) goto Ld5
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            if (r0 == 0) goto Ld5
            com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r5 = r6.getEffect()
            java.lang.String r4 = "c.s.a.u.aw.ins1.mo.rec41"
            java.lang.String r3 = "1"
            r2 = 1
            if (r5 == 0) goto L4a
            java.lang.String r0 = r5.extra
            if (r0 == 0) goto L4a
            int r0 = r0.length()
            if (r0 == 0) goto L4a
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L42
            java.lang.String r0 = r5.extra     // Catch: java.lang.Exception -> L42
            r1.<init>(r0)     // Catch: java.lang.Exception -> L42
            java.lang.String r0 = "aigc_type"
            java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Exception -> L42
            java.lang.String r0 = "lora_ai_ugc"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L42
            if (r0 != r2) goto L4a
            goto L69
        L42:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "safawe2ailorug"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r0, r1, r3)
        L4a:
            com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r2 = r6.getEffect()
            if (r2 == 0) goto Ld5
            java.lang.String r0 = r2.extra
            if (r0 == 0) goto Ld5
            int r0 = r0.length()
            if (r0 == 0) goto Ld5
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> Lcd
            java.lang.String r0 = r2.extra     // Catch: org.json.JSONException -> Lcd
            r1.<init>(r0)     // Catch: org.json.JSONException -> Lcd
            java.lang.String r0 = "lora_ai_multi_person_template"
            org.json.JSONArray r0 = r1.optJSONArray(r0)     // Catch: org.json.JSONException -> Lcd
            if (r0 == 0) goto Ld5
        L69:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r2 = r0.images
            if (r2 == 0) goto Ld5
            boolean r0 = r2.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lac
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            r1 = 0
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.feed.model.VideoUrlModel r0 = r0.getProperPlayAddr()
            if (r0 != 0) goto L9b
        L94:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            r0.setVideo(r1)
        L9b:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r0.getVideoControl()
            if (r0 == 0) goto Lac
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            r0.setVideoControl(r1)
        Lac:
            java.util.Iterator r2 = r2.iterator()
        Lb0:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Ld5
            java.lang.Object r1 = r2.next()
            com.ss.ugc.aweme.ImageUrlStruct r1 = (com.ss.ugc.aweme.ImageUrlStruct) r1
            int r0 = r1.height
            if (r0 > 0) goto Lb0
            int r0 = r1.width
            if (r0 > 0) goto Lb0
            r0 = 960(0x3c0, float:1.345E-42)
            r1.height = r0
            r0 = 720(0x2d0, float:1.009E-42)
            r1.width = r0
            goto Lb0
        Lcd:
            r2 = move-exception
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "safawe2mullor"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r0, r1, r3)
        Ld5:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.inspire.model.RecordInspireKt.LIZLLL(com.ss.android.ugc.aweme.inspire.model.MaterialDetail):com.ss.android.ugc.aweme.feed.model.Aweme");
    }

    public static final Aweme fakeAweme(MaterialDetail materialDetail) {
        boolean z;
        String str;
        TemplateResponseItem template;
        Video video;
        Video video2;
        UrlModel cover;
        List<String> urlList;
        Video video3;
        UrlModel cover2;
        List<String> urlList2;
        String str2;
        String uri;
        List<String> urlList3;
        int iIntValue;
        UrlModel cover3;
        String str3;
        UrlModel cover4;
        Integer height;
        UrlModel cover5;
        Integer width;
        UrlModel cover6;
        UrlModel cover7;
        TemplateResponseItem template2;
        Video video4;
        VideoUrlModel playAddr;
        List<String> urlList4;
        Video video5;
        VideoUrlModel playAddr2;
        List<String> urlList5;
        String str4;
        VideoUrlModel playAddr3;
        String str5;
        List<String> urlList6;
        VideoUrlModel playAddr4;
        String str6;
        List<String> urlList7;
        boolean z2;
        UrlModel cover8;
        List<String> urlList8;
        String str7;
        UrlModel cover9;
        List<String> urlList9;
        String str8;
        int iIntValue2;
        int iIntValue3;
        Integer width2;
        Integer height2;
        UrlModel cover10;
        List<String> urlList10;
        String str9;
        String uri2;
        VideoUrlModel playAddr5;
        String ratio;
        String urlKey;
        String uri3;
        Intrinsics.checkNotNullParameter(materialDetail, "<this>");
        String str10 = "";
        int iIntValue4 = 0;
        String str11 = null;
        UrlModel urlModelCopy = null;
        UrlModel playUrl = null;
        if (LIZIZ(materialDetail) && (template2 = materialDetail.getTemplate()) != null && template2.getVideo() != null && (video4 = materialDetail.getTemplate().getVideo()) != null && (playAddr = video4.getPlayAddr()) != null && (urlList4 = playAddr.getUrlList()) != null && !urlList4.isEmpty() && (video5 = materialDetail.getTemplate().getVideo()) != null && (playAddr2 = video5.getPlayAddr()) != null && (urlList5 = playAddr2.getUrlList()) != null && (str4 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList5)) != null && !StringsKt__StringsKt.isBlank(str4)) {
            Aweme aweme = new Aweme();
            aweme.setAwemeType(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("template_");
            sb.append(materialDetail.getTemplate().getId());
            aweme.setAid(StringBuilderCache.release(sb));
            aweme.setVideo(materialDetail.getTemplate().getVideo());
            aweme.setAuthor(materialDetail.getTemplate().getAuthor());
            aweme.setDesc(materialDetail.getTemplate().getTitle());
            aweme.setMusic(materialDetail.getTemplate().getMusic());
            Video video6 = aweme.getVideo();
            if (video6 != null) {
                VideoUrlModel playAddr6 = video6.getPlayAddr();
                if ((playAddr6 == null || (uri3 = playAddr6.getUri()) == null || StringsKt__StringsKt.isBlank(uri3)) && (playAddr3 = video6.getPlayAddr()) != null) {
                    VideoUrlModel playAddr7 = video6.getPlayAddr();
                    if (playAddr7 == null || (urlList6 = playAddr7.getUrlList()) == null || (str5 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList6)) == null) {
                        str5 = "";
                    }
                    playAddr3.setUri(Md5Utils.hexDigest(str5));
                }
                VideoUrlModel playAddr8 = video6.getPlayAddr();
                if ((playAddr8 == null || (urlKey = playAddr8.getUrlKey()) == null || StringsKt__StringsKt.isBlank(urlKey)) && (playAddr4 = video6.getPlayAddr()) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    VideoUrlModel playAddr9 = video6.getPlayAddr();
                    if (playAddr9 == null || (urlList7 = playAddr9.getUrlList()) == null || (str6 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList7)) == null) {
                        str6 = "";
                    }
                    sb2.append(Md5Utils.hexDigest(str6));
                    sb2.append("_h264_720p_111");
                    playAddr4.setUrlKey(StringBuilderCache.release(sb2));
                }
                VideoUrlModel playAddr10 = video6.getPlayAddr();
                if (playAddr10 != null && (ratio = playAddr10.getRatio()) != null && !StringsKt__StringsKt.isBlank(ratio)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2 && (playAddr5 = video6.getPlayAddr()) != null) {
                    playAddr5.setRatio("720p");
                }
                UrlModel cover11 = video6.getCover();
                if ((cover11 == null || (uri2 = cover11.getUri()) == null || StringsKt__StringsKt.isBlank(uri2)) && (cover8 = video6.getCover()) != null && (urlList8 = cover8.getUrlList()) != null && (str7 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList8)) != null && !StringsKt__StringsKt.isBlank(str7) && (cover9 = video6.getCover()) != null) {
                    UrlModel cover12 = video6.getCover();
                    if (cover12 != null && (urlList9 = cover12.getUrlList()) != null && (str8 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList9)) != null) {
                        str10 = str8;
                    }
                    cover9.setUri(Md5Utils.hexDigest(str10));
                }
                if (video6.getOriginCover() == null && (cover10 = video6.getCover()) != null && (urlList10 = cover10.getUrlList()) != null && (str9 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList10)) != null && !StringsKt__StringsKt.isBlank(str9)) {
                    UrlModel cover13 = video6.getCover();
                    if (cover13 != null) {
                        urlModelCopy = cover13.copy();
                    }
                    video6.setOriginCover(urlModelCopy);
                }
                VideoUrlModel playAddr11 = video6.getPlayAddr();
                if (playAddr11 != null && (height2 = playAddr11.getHeight()) != null) {
                    iIntValue2 = height2.intValue();
                } else {
                    iIntValue2 = OpenOptimizeTakePhotoMaxH.OPTION_H;
                }
                video6.setHeight(iIntValue2);
                VideoUrlModel playAddr12 = video6.getPlayAddr();
                if (playAddr12 != null && (width2 = playAddr12.getWidth()) != null) {
                    iIntValue3 = width2.intValue();
                } else {
                    iIntValue3 = OpenOptimizeTakePhotoMaxW.OPTION_W;
                }
                video6.setWidth(iIntValue3);
                video6.setRatio("720p");
            }
            VideoControl videoControl = new VideoControl();
            videoControl.showProgressBar = 1;
            videoControl.draftProgressBar = 1;
            aweme.setVideoControl(videoControl);
            AwemeService.LJIJI().LJIILJJIL(aweme, aweme.getAid());
            return aweme;
        }
        if (materialDetail.getType() == InspirationMaterialType.ImageTemplate.getType()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (template = materialDetail.getTemplate()) != null && template.getVideo() != null && (video = materialDetail.getTemplate().getVideo()) != null && video.getCover() != null && (video2 = materialDetail.getTemplate().getVideo()) != null && (cover = video2.getCover()) != null && (urlList = cover.getUrlList()) != null && !urlList.isEmpty() && (video3 = materialDetail.getTemplate().getVideo()) != null && (cover2 = video3.getCover()) != null && (urlList2 = cover2.getUrlList()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2)) != null && !StringsKt__StringsKt.isBlank(str2)) {
            Aweme aweme2 = new Aweme();
            aweme2.setAwemeType(68);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("template_cover_");
            sb3.append(materialDetail.getTemplate().getId());
            aweme2.setAid(StringBuilderCache.release(sb3));
            ArrayList arrayList = new ArrayList();
            ImageUrlStruct imageUrlStruct = new ImageUrlStruct();
            Video video7 = materialDetail.getTemplate().getVideo();
            if (video7 != null && (cover7 = video7.getCover()) != null) {
                uri = cover7.getUri();
            } else {
                uri = null;
            }
            imageUrlStruct.uri = uri;
            Video video8 = materialDetail.getTemplate().getVideo();
            if (video8 != null && (cover6 = video8.getCover()) != null) {
                urlList3 = cover6.getUrlList();
            } else {
                urlList3 = null;
            }
            imageUrlStruct.urlList = urlList3;
            Video video9 = materialDetail.getTemplate().getVideo();
            if (video9 != null && (cover5 = video9.getCover()) != null && (width = cover5.getWidth()) != null) {
                iIntValue = width.intValue();
            } else {
                iIntValue = 0;
            }
            imageUrlStruct.width = iIntValue;
            Video video10 = materialDetail.getTemplate().getVideo();
            if (video10 != null && (cover4 = video10.getCover()) != null && (height = cover4.getHeight()) != null) {
                iIntValue4 = height.intValue();
            }
            imageUrlStruct.height = iIntValue4;
            LIZJ(imageUrlStruct);
            arrayList.add(imageUrlStruct);
            aweme2.images = arrayList;
            aweme2.setAuthor(materialDetail.getTemplate().getAuthor());
            aweme2.setDesc(materialDetail.getTemplate().getTitle());
            TemplateResponseItem template3 = materialDetail.getTemplate();
            if (template3 != null) {
                Music music = template3.getMusic();
                Video video11 = template3.getVideo();
                if (video11 != null) {
                    cover3 = video11.getCover();
                } else {
                    cover3 = null;
                }
                if (music != null || cover3 != null) {
                    aweme2.setMusic(music);
                    if ((music != null && (playUrl = music.getPlayUrl()) != null) || cover3 != null) {
                        Video video12 = new Video();
                        if (playUrl != null) {
                            VideoUrlModel videoUrlModel = new VideoUrlModel();
                            StringBuilder sb4 = StringBuilderCache.get();
                            List<String> urlList11 = playUrl.getUrlList();
                            if (urlList11 != null && (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList11)) != null) {
                                str10 = str3;
                            }
                            sb4.append(Md5Utils.hexDigest(str10));
                            sb4.append("_h264_720p_111");
                            videoUrlModel.setUrlKey(StringBuilderCache.release(sb4));
                            videoUrlModel.setUrlList(playUrl.getUrlList());
                            video12.setPlayAddr(videoUrlModel);
                        }
                        if (cover3 != null) {
                            video12.setOriginCover(cover3);
                            Integer height3 = cover3.getHeight();
                            Intrinsics.checkNotNullExpressionValue(height3, "getHeight(...)");
                            video12.setHeight(height3.intValue());
                            Integer width3 = cover3.getWidth();
                            Intrinsics.checkNotNullExpressionValue(width3, "getWidth(...)");
                            video12.setWidth(width3.intValue());
                        }
                        aweme2.setVideo(video12);
                    }
                }
            }
            AwemeService.LJIJI().LJIILJJIL(aweme2, aweme2.getAid());
            return aweme2;
        }
        if (!InspirationTabAllMaterialsSupportCollection.getEnable() || (materialDetail.getType() != InspirationMaterialType.Effect.getType() && materialDetail.getType() != InspirationMaterialType.AigcEffect.getType())) {
            return null;
        }
        Aweme aweme3 = new Aweme();
        aweme3.setAwemeType(68);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("effect_");
        NewFaceStickerBean effect = materialDetail.getEffect();
        if (effect != null) {
            str = effect.id;
        } else {
            str = null;
        }
        sb5.append(str);
        aweme3.setAid(StringBuilderCache.release(sb5));
        ArrayList arrayList2 = new ArrayList();
        ImageUrlStruct imageUrlStruct2 = new ImageUrlStruct();
        imageUrlStruct2.urlList = CollectionsKt__CollectionsJVMKt.listOf(InspirationDetailPageDefaultCoverUrl.INSTANCE.getValue());
        LIZJ(imageUrlStruct2);
        arrayList2.add(imageUrlStruct2);
        aweme3.images = arrayList2;
        NewFaceStickerBean effect2 = materialDetail.getEffect();
        if (effect2 != null) {
            str11 = effect2.name;
        }
        aweme3.setDesc(str11);
        AwemeService.LJIJI().LJIILJJIL(aweme3, aweme3.getAid());
        return aweme3;
    }
}

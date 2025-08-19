package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommengLongPanelConfig;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.FeedMedia;
import com.ss.android.ugc.aweme.comment.model.MediaItem;
import com.ss.android.ugc.aweme.comment.model.VideoPlayInfo;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.CommentLongPanelCustomParam;
import com.ss.android.ugc.aweme.comment.param.CommentLongPanelScene;
import com.ss.android.ugc.aweme.comment.param.CustomData;
import com.ss.android.ugc.aweme.comment.param.CustomItem;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import defpackage.c;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class xbridge3_Creator_comment_openHunterCommentImagePanel {
    public static IDLXBridgeMethod create() {
        return new c() { // from class: X.0dZn
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v3, types: [X.0dch] */
            /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                FragmentActivity fragmentActivity;
                String commentData;
                Integer numValueOf;
                int iIntValue;
                int iIntValue2;
                UrlModel originUrl;
                String uri;
                List<String> urlList;
                CommentImageStruct commentImageStruct;
                List<? extends List<CustomItem>> list;
                boolean z;
                int iIntValue3;
                CommentLongPanelCustomParam commentLongPanelCustomParam;
                String customItem;
                Object obj;
                int iIntValue4;
                int iIntValue5;
                List<InterfaceC1061790dd0> mediaData;
                CommentImageStruct commentImageStruct2;
                VideoPlayInfo videoPlayInfo;
                final InterfaceC1061700dcr params = (InterfaceC1061700dcr) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                    Map<String, Object> imageData = params.getImageData();
                    if ((imageData == null || imageData.get("data") == null) && params.getMediaData() == null && ((commentData = params.getCommentData()) == null || commentData.length() == 0)) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    List<InterfaceC1061790dd0> mediaData2 = params.getMediaData();
                    if (mediaData2 != null) {
                        numValueOf = Integer.valueOf(mediaData2.size());
                    } else {
                        numValueOf = null;
                    }
                    if (C0G0D.LJI(numValueOf) > 0 && (mediaData = params.getMediaData()) != null) {
                        for (InterfaceC1061790dd0 interfaceC1061790dd0 : mediaData) {
                            ArrayList arrayList2 = new ArrayList();
                            List<InterfaceC1061840dd5> media = interfaceC1061790dd0.getMedia();
                            if (media != null) {
                                for (InterfaceC1061840dd5 interfaceC1061840dd5 : media) {
                                    try {
                                        commentImageStruct2 = (CommentImageStruct) GsonProtectorUtils.fromJson(GsonUtil.getGson(), FormatExtensionKtKt.toJSONString(interfaceC1061840dd5.getImageData()), CommentImageStruct.class);
                                    } catch (JsonSyntaxException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.jsb.com4.com49.OpenHunterCommentImagePanelMethodIDL", "transformToImage", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                                        commentImageStruct2 = null;
                                    }
                                    try {
                                        videoPlayInfo = (VideoPlayInfo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), FormatExtensionKtKt.toJSONString(interfaceC1061840dd5.getVideoData()), VideoPlayInfo.class);
                                    } catch (JsonSyntaxException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.hu.jsb.com4.com49.OpenHunterCommentImagePanelMethodIDL", "transformToVideo", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                                        videoPlayInfo = null;
                                    }
                                    if (commentImageStruct2 != null || videoPlayInfo != null) {
                                        MediaItem mediaItem = new MediaItem();
                                        mediaItem.setImage(commentImageStruct2);
                                        mediaItem.setVideo(videoPlayInfo);
                                        arrayList2.add(mediaItem);
                                    }
                                }
                            }
                            if (arrayList2.size() > 0) {
                                FeedMedia feedMedia = new FeedMedia();
                                feedMedia.setMedia(arrayList2);
                                feedMedia.setLynxSchema(interfaceC1061790dd0.getLynxSchema());
                                feedMedia.setLynxData(interfaceC1061790dd0.getLynxData());
                                arrayList.add(feedMedia);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Map<String, Object> extraTrackInfo = params.getTrackParams().getExtraTrackInfo();
                        if (extraTrackInfo != null) {
                            for (Map.Entry<String, Object> entry : extraTrackInfo.entrySet()) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        CommentService.LIZ.getClass();
                        C1051940dN7 c1051940dN7LLJJJIL = CommentServiceImpl.LLLL().LLJJJIL();
                        C1051980dNB c1051980dNB = new C1051980dNB(params.getTrackParams().getEnterFrom(), null, arrayList, null, 8);
                        Number locatePosition = params.getLocatePosition();
                        if (locatePosition != null) {
                            iIntValue4 = locatePosition.intValue();
                        } else {
                            iIntValue4 = 0;
                        }
                        Number hLocatePosition = params.getHLocatePosition();
                        if (hLocatePosition != null) {
                            iIntValue5 = hLocatePosition.intValue();
                        } else {
                            iIntValue5 = 0;
                        }
                        c1051940dN7LLJJJIL.LIZLLL(c1051980dNB, new C1051960dN9("IMAGE", true, iIntValue4, iIntValue5, Intrinsics.areEqual(params.getTrackParams().getEnterFrom(), "hotspot_image"), false, null, null, FormatExtensionKtKt.toJSONString(linkedHashMap), false, null, 6592));
                        c1051940dN7LLJJJIL.LIZJ(new C1051970dNA(fragmentActivity, null, Boolean.TRUE, null, null, null, false, 186));
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    String strFromJson = "java/lang/Exception";
                    if (StringExtKt.isNotNullOrEmpty(params.getCommentData())) {
                        try {
                            List list2 = (List) new Gson().fromJson(params.getCommentData(), new TypeToken<List<? extends Comment>>() { // from class: X.0Fg4
                            }.getType());
                            Intrinsics.checkNotNull(list2);
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj2 : list2) {
                                List<CommentImageStruct> imageList = ((Comment) obj2).getImageList();
                                if (imageList != null && !imageList.isEmpty()) {
                                    arrayList4.add(obj2);
                                }
                            }
                            arrayList3.addAll(arrayList4);
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.hu.jsb.com4.com49.OpenHunterCommentImagePanelMethodIDL", "h", "java/lang/Exception", ProfileManager.VERSION);
                            e3.getMessage();
                        }
                    } else {
                        Map<String, Object> imageData2 = params.getImageData();
                        if (imageData2 != null) {
                            obj = imageData2.get("data");
                        } else {
                            obj = null;
                        }
                        try {
                            List list3 = (List) GsonProtectorUtils.fromJson(GsonUtil.getGson(), FormatExtensionKtKt.toJSONString(obj), new TypeToken<List<? extends CommentImageStruct>>() { // from class: X.0dZo
                            }.getType());
                            if (list3 != null) {
                                for (Object obj3 : list3) {
                                    if (obj3 != null) {
                                        Comment comment = new Comment();
                                        comment.setImageList(CollectionsKt__CollectionsJVMKt.listOf(obj3));
                                        arrayList3.add(comment);
                                    }
                                }
                            }
                        } catch (JsonSyntaxException e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.ie.u.aw.hu.jsb.com4.com49.OpenHunterCommentImagePanelMethodIDL", "transformToImageData", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        }
                    }
                    Number locatePosition2 = params.getLocatePosition();
                    if (locatePosition2 != null) {
                        iIntValue = locatePosition2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Comment comment2 = (Comment) CollectionsKt___CollectionsKt.getOrNull(arrayList3, iIntValue);
                    if (comment2 == null) {
                        iIntValue2 = 0;
                    } else {
                        List<CommentImageStruct> imageList2 = comment2.getImageList();
                        iIntValue2 = 0;
                        if (imageList2 != null && (commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList2, 0)) != null) {
                            originUrl = commentImageStruct.getOriginUrl();
                        } else {
                            originUrl = null;
                        }
                        if (originUrl != null) {
                            uri = originUrl.getUri();
                            urlList = originUrl.getUrlList();
                        } else {
                            uri = null;
                            urlList = null;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(uri, urlList));
                        lightenImageRequestBuilderLoad.LIZLLL = fragmentActivity;
                        lightenImageRequestBuilderLoad.loadBitmap();
                    }
                    try {
                        Type type = new TypeToken<List<? extends List<? extends CustomItem>>>() { // from class: X.0dZp
                        }.getType();
                        Gson gson = new Gson();
                        InterfaceC1061830dd4 longPressPanelConfig = params.getLongPressPanelConfig();
                        if (longPressPanelConfig != null) {
                            customItem = longPressPanelConfig.getCustomItem();
                        } else {
                            customItem = null;
                        }
                        strFromJson = gson.fromJson(customItem, type);
                        list = strFromJson;
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.ie.u.aw.hu.jsb.com4.com49.OpenHunterCommentImagePanelMethodIDL", "h", strFromJson, ProfileManager.VERSION);
                        e5.getMessage();
                        list = null;
                    }
                    CustomData customData = new CustomData();
                    customData.setCustomItem(list);
                    CommentService.LIZ.getClass();
                    C1051940dN7 c1051940dN7LLJJJIL2 = CommentServiceImpl.LLLL().LLJJJIL();
                    C1051980dNB c1051980dNB2 = new C1051980dNB(params.getTrackParams().getEnterFrom(), arrayList3, null, null, 12);
                    if (params.getLongPressPanelConfig() == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Number locatePosition3 = params.getLocatePosition();
                    if (locatePosition3 != null) {
                        iIntValue3 = locatePosition3.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    Number hLocatePosition2 = params.getHLocatePosition();
                    if (hLocatePosition2 != null) {
                        iIntValue2 = hLocatePosition2.intValue();
                    }
                    boolean zAreEqual = Intrinsics.areEqual(params.getTrackParams().getEnterFrom(), "hotspot_image");
                    CommentListScene commentListScene = CommentListScene.HYBRID;
                    if (list == null) {
                        commentLongPanelCustomParam = null;
                    } else {
                        commentLongPanelCustomParam = new CommentLongPanelCustomParam(CommentLongPanelScene.JSB, customData);
                    }
                    c1051940dN7LLJJJIL2.LIZLLL(c1051980dNB2, new C1051960dN9("IMAGE", z, iIntValue3, iIntValue2, zAreEqual, false, null, null, null, false, new BravoCommengLongPanelConfig(-1, commentListScene, null, null, commentLongPanelCustomParam, null), 4032));
                    c1051940dN7LLJJJIL2.LJIIIIZZ(new InterfaceC1050720dL9() { // from class: X.0dch
                        @Override // X.InterfaceC1050720dL9
                        public final void LIZ() {
                            String string;
                            Map<String, Object> businessParams;
                            InterfaceC1061830dd4 longPressPanelConfig2 = params.getLongPressPanelConfig();
                            if (longPressPanelConfig2 != null && (businessParams = longPressPanelConfig2.getBusinessParams()) != null) {
                                string = FormatExtensionKtKt.getString(businessParams, "containerID");
                            } else {
                                string = null;
                            }
                            C1061950ddG.LIZ(new C1061960ddH("commentLongPressPanelJSBEvent", "commentLongPressPanel", null, "dismissed", null, null, string, null, null, null, null, 1972));
                        }

                        @Override // X.InterfaceC1050720dL9
                        public final void onPanelShow() {
                            String string;
                            Map<String, Object> businessParams;
                            InterfaceC1061830dd4 longPressPanelConfig2 = params.getLongPressPanelConfig();
                            if (longPressPanelConfig2 != null && (businessParams = longPressPanelConfig2.getBusinessParams()) != null) {
                                string = FormatExtensionKtKt.getString(businessParams, "containerID");
                            } else {
                                string = null;
                            }
                            C1061950ddG.LIZ(new C1061960ddH("commentLongPressPanelJSBEvent", "commentLongPressPanel", null, "shown", null, null, string, null, null, null, null, 1972));
                        }

                        @Override // X.InterfaceC1050720dL9
                        public final void LIZIZ(String tag, String str) {
                            String string;
                            Map<String, Object> businessParams;
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            InterfaceC1061830dd4 longPressPanelConfig2 = params.getLongPressPanelConfig();
                            if (longPressPanelConfig2 != null && (businessParams = longPressPanelConfig2.getBusinessParams()) != null) {
                                string = FormatExtensionKtKt.getString(businessParams, "containerID");
                            } else {
                                string = null;
                            }
                            C1061950ddG.LIZ(new C1061960ddH("commentLongPressPanelJSBEvent", "customItemClick", null, null, null, null, string, str, null, null, null, 1852));
                        }
                    });
                    c1051940dN7LLJJJIL2.LIZJ(new C1051970dNA(fragmentActivity, null, Boolean.TRUE, null, null, null, false, 186));
                }
            }
        };
    }
}

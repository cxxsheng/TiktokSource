package com.ss.android.ugc.aweme.tools.external.forward.photos;

import X.C0L8I;
import X.C0L8Z;
import X.C0L97;
import X.C21629519e6;
import X.C410370FwG;
import X.C530350KkI;
import X.C542250L8i;
import X.C542300L8n;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.alog.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.LayoutVersion;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S1600100_12;
import kotlin.jvm.internal.ALambdaS1S1410000_12;
import kotlin.jvm.internal.ALambdaS21S0310000_12;
import kotlin.jvm.internal.ALambdaS41S0210000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class PhotosShareSingleImageComposerKt {
    public static final int LIZLLL(ShareImageToStoryModel shareImageToStoryModel) {
        Float musicDuration = shareImageToStoryModel.getMusicDuration();
        if (musicDuration == null) {
            return 5;
        }
        if (Intrinsics.areEqual(musicDuration, 0.0f)) {
            return 1;
        }
        Float musicDuration2 = shareImageToStoryModel.getMusicDuration();
        if (musicDuration2 != null) {
            return (int) musicDuration2.floatValue();
        }
        return 0;
    }

    public static final boolean LJ(ShareImageToStoryModel shareImageToStoryModel) {
        String str;
        Map<String, String> extraInfo = shareImageToStoryModel.getExtraInfo();
        if (extraInfo != null) {
            str = extraInfo.get("livingStatus");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "1000");
    }

    public static final String LIZIZ(Map<String, String> map) throws JSONException {
        if (map != null && (!map.isEmpty())) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        return "";
    }

    public static final long LJII(ShareImageToStoryModel shareImageToStoryModel) throws NumberFormatException {
        String str;
        Map<String, String> extraInfo = shareImageToStoryModel.getExtraInfo();
        if (extraInfo != null) {
            str = extraInfo.get("roomID");
        } else {
            str = null;
        }
        long j = -1001;
        if (TextUtils.isEmpty(str)) {
            return -1001L;
        }
        try {
            Intrinsics.checkNotNull(str);
            j = Long.parseLong(str);
            return j;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.for1.ph.pho16", "groid", "java/lang/Exception", ProfileManager.VERSION);
            return j;
        }
    }

    public static final ImageUrlStruct LJFF(int i, Aweme aweme) {
        int size;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C410370FwG.LIZ(aweme.images)) {
            return null;
        }
        List<ImageUrlStruct> list = aweme.images;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (i != -1 && i < size) {
            List<ImageUrlStruct> list2 = aweme.images;
            if (list2 == null) {
                return null;
            }
            return list2.get(i);
        }
        List<ImageUrlStruct> list3 = aweme.images;
        if (list3 == null) {
            return null;
        }
        return list3.get(0);
    }

    public static final Creation LJI(ShareImageToStoryModel shareImageToStoryModel, C0L8I c0l8i, boolean z) {
        CanvasNewStyleConfig canvasNewStyleConfig;
        Log.i("SharePhotos", "SharePhotos-> invoke getPhotosShareViewComposer");
        if (!TextUtils.isEmpty(shareImageToStoryModel.getDynamicLayout())) {
            CanvasNewStyleConfig canvasNewStyleConfig2 = c0l8i.LJIIIIZZ;
            if (canvasNewStyleConfig2 != null) {
                canvasNewStyleConfig2.setLayoutVersion(LayoutVersion.DYNAMIC_LAYOUT);
            }
            shareImageToStoryModel.setCustomLayout(FormatExtensionKtKt.toJSONString(CollectionsKt__CollectionsJVMKt.listOf(GsonUtil.fromJson(shareImageToStoryModel.getDynamicLayout(), Object.class))));
        }
        if (!TextUtils.isEmpty(shareImageToStoryModel.getCustomLayout()) && (canvasNewStyleConfig = c0l8i.LJIIIIZZ) != null) {
            canvasNewStyleConfig.setCustomLayout(shareImageToStoryModel.getCustomLayout());
        }
        if (!TextUtils.isEmpty(shareImageToStoryModel.getShareFromKey()) && !TextUtils.isEmpty(shareImageToStoryModel.getShareFromType())) {
            shareImageToStoryModel.getExtraInfo().put("share_from_key", shareImageToStoryModel.getShareFromKey());
            shareImageToStoryModel.getExtraInfo().put("share_from_type", shareImageToStoryModel.getShareFromType());
        }
        return CreationDslKt.creation(new ALambdaS41S0210000_12(shareImageToStoryModel, z, c0l8i, 20));
    }

    public static final ShareImageToStoryModel LIZJ(int i, Aweme aweme, String str, String str2, boolean z) {
        Float fValueOf;
        String mid;
        String nickname;
        String strRelease;
        List<String> list;
        Float fValueOf2;
        String str3;
        List<String> list2;
        String nickname2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ShareImageToStoryModel shareImageToStoryModel = new ShareImageToStoryModel(new ArrayList(), "", "", "", false, new LinkedHashMap(), null, new ArrayList(), null, null, null, null, null, null, null, new ArrayList(), null, null, null, null, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), null, null, null, new ArrayList(), null, null, null, null, new ArrayList());
        if (aweme.getMusic() != null) {
            fValueOf = Float.valueOf(r1.getDuration());
        } else {
            fValueOf = null;
        }
        shareImageToStoryModel.setMusicDuration(fValueOf);
        String aid = aweme.getAid();
        String str4 = "";
        if (aid == null) {
            aid = "";
        }
        shareImageToStoryModel.setShareFromKey(aid);
        String str5 = ProfileManager.VERSION;
        shareImageToStoryModel.setShareFromType(ProfileManager.VERSION);
        Music music = aweme.getMusic();
        if (music != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        shareImageToStoryModel.setMusicId(mid);
        User author = aweme.getAuthor();
        if (author != null && (nickname2 = author.getNickname()) != null) {
            str4 = nickname2;
        }
        shareImageToStoryModel.setRelatedReviewContent(str4);
        if (C21629519e6.LJIJI(aweme)) {
            strRelease = null;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            User author2 = aweme.getAuthor();
            if (author2 != null) {
                nickname = author2.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            strRelease = StringBuilderCache.release(sb);
        }
        shareImageToStoryModel.setTitle1(strRelease);
        shareImageToStoryModel.setTitle2(aweme.getDesc());
        shareImageToStoryModel.setExtraInfo(new HashMap());
        shareImageToStoryModel.getExtraInfo().put("secAuthorUid", aweme.getSecAuthorUid());
        shareImageToStoryModel.getExtraInfo().put("authorUid", aweme.getAuthorUid());
        shareImageToStoryModel.getExtraInfo().put("creativeTime", String.valueOf(aweme.getCreateTime()));
        ImageUrlStruct imageUrlStructLJFF = LJFF(i, aweme);
        if (imageUrlStructLJFF != null) {
            list = imageUrlStructLJFF.urlList;
        } else {
            list = null;
        }
        if (!C410370FwG.LIZ(list)) {
            if (imageUrlStructLJFF != null) {
                list2 = imageUrlStructLJFF.urlList;
            } else {
                list2 = null;
            }
            Intrinsics.checkNotNull(list2);
            shareImageToStoryModel.setUrlList(list2);
            shareImageToStoryModel.setResourceUri(imageUrlStructLJFF.uri);
        }
        float f = 0.0f;
        if (imageUrlStructLJFF != null) {
            fValueOf2 = Float.valueOf(imageUrlStructLJFF.width);
        } else {
            fValueOf2 = Float.valueOf(0.0f);
        }
        shareImageToStoryModel.setWidth(fValueOf2);
        if (imageUrlStructLJFF != null) {
            f = imageUrlStructLJFF.height;
        }
        shareImageToStoryModel.setHeight(Float.valueOf(f));
        C0L8Z.LIZ(shareImageToStoryModel, aweme);
        shareImageToStoryModel.setShootEnterFrom(str);
        shareImageToStoryModel.setEnterMethod(str2);
        shareImageToStoryModel.setAsStory(Boolean.valueOf(z));
        if (shareImageToStoryModel.getBizdata() == null) {
            shareImageToStoryModel.setBizdata(new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null));
        }
        BizData bizdata = shareImageToStoryModel.getBizdata();
        if (bizdata != null) {
            Map<String, String> passThrough = bizdata.getPassThrough();
            Object otherParam = aweme.getOtherParam("key_params_is_forward_origin");
            if (!(otherParam instanceof Boolean)) {
                otherParam = null;
            }
            if (!Intrinsics.areEqual(otherParam, Boolean.TRUE)) {
                str3 = "0";
            } else {
                str3 = ProfileManager.VERSION;
            }
            passThrough.put("is_share_from_share", str3);
            Map<String, String> passThrough2 = bizdata.getPassThrough();
            if (!C21629519e6.LJJJLL(aweme)) {
                str5 = "0";
            }
            passThrough2.put("is_from_slide", str5);
        }
        return shareImageToStoryModel;
    }

    public static final void LJIIL(final Context context, final ShareImageToStoryModel shareImageToStoryModel, final int i, final String enterFrom, final VideoShareToDailyListener callback, final boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareImageToStoryModel, "shareImageToStoryModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            iExternalService.asyncService("silent_publish_share_image", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosShareSingleImageComposerKt$startSilentPublishSingleImage$1$1
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    IVideoComposerService iVideoComposerServiceVideoComposerService = iExternalService.videoComposerService();
                    callback.onBeforeCompose(shareImageToStoryModel);
                    Context context2 = context;
                    String str = enterFrom;
                    ShareImageToStoryModel shareImageToStoryModel2 = shareImageToStoryModel;
                    int i2 = i;
                    VideoShareToDailyListener videoShareToDailyListener = callback;
                    PhotosShareSingleImageComposerKt.LIZ(context2, str, shareImageToStoryModel2, i2, videoShareToDailyListener, false, null, new ALambdaS1S1410000_12(z, str, iVideoComposerServiceVideoComposerService, context2, shareImageToStoryModel2, videoShareToDailyListener, 4));
                }
            });
        }
    }

    public static final void LIZ(Context context, String enterFrom, ShareImageToStoryModel shareImageToStoryModel, int i, VideoShareToDailyListener listener, boolean z, C542300L8n c542300L8n, Function1<? super VideoComposer, Unit> dataCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shareImageToStoryModel, "shareImageToStoryModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(dataCallback, "dataCallback");
        Log.i("SharePhotos", "SharePhotos-> invoke composerStartSharePhotos");
        new PhotosSharePresenter(context, shareImageToStoryModel, i, listener, c542300L8n, enterFrom, new ALambdaS21S0310000_12(shareImageToStoryModel, (ShareImageToStoryModel) dataCallback, (Function1<? super VideoComposer, Unit>) context, (Context) z, true)).LJIIJ();
    }

    public static final void LJIIIIZZ(final Context context, final ShareImageToStoryModel shareImageToStoryModel, final AtomicBoolean canceled, final VideoShareToDailyListener callback, final String enterFrom, String shareActionType, final boolean z, final C542300L8n c542300L8n) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareImageToStoryModel, "shareImageToStoryModel");
        Intrinsics.checkNotNullParameter(canceled, "canceled");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shareActionType, "shareActionType");
        Log.i("SharePhotos", "SharePhotos-> invoke startSharePhotos");
        callback.onBeforeCompose(shareImageToStoryModel);
        Map<String, String> extraInfo = shareImageToStoryModel.getExtraInfo();
        String enterFrom2 = shareImageToStoryModel.getEnterFrom();
        if (!(!TextUtils.isEmpty(enterFrom2)) || enterFrom2 == null) {
            enterFrom2 = enterFrom;
        }
        extraInfo.put("enter_from", enterFrom2);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            Log.i("SharePhotos", "SharePhotos-> get external service");
            iExternalService.asyncService("share_video", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosShareSingleImageComposerKt$startSharePhotos$2$1
                public final /* synthetic */ int LJ = 0;

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) throws Throwable {
                    Intrinsics.checkNotNullParameter(service, "service");
                    if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().enableComposerMigration()) {
                        IComposerService iComposerServiceComposerService = iExternalService.composerService();
                        Context context2 = context;
                        String enterFrom3 = enterFrom;
                        ShareImageToStoryModel shareImageToStoryModel2 = shareImageToStoryModel;
                        int i = this.LJ;
                        VideoShareToDailyListener listener = callback;
                        boolean z2 = z;
                        C542300L8n c542300L8n2 = c542300L8n;
                        ALambdaS0S1600100_12 aLambdaS0S1600100_12 = new ALambdaS0S1600100_12(canceled, iComposerServiceComposerService, context2, shareImageToStoryModel2, enterFrom3, jCurrentTimeMillis, (C530350KkI) null, listener, 1);
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(enterFrom3, "enterFrom");
                        Intrinsics.checkNotNullParameter(shareImageToStoryModel2, "shareImageToStoryModel");
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        Log.i("SharePhotos", "SharePhotos-> invoke composerStartSharePhotos");
                        new PhotosSharePresenter(context2, shareImageToStoryModel2, i, listener, c542300L8n2, enterFrom3, new ALambdaS21S0310000_12(shareImageToStoryModel2, (ShareImageToStoryModel) aLambdaS0S1600100_12, (Function1<? super VideoComposer, Unit>) context2, (Context) z2, true)).LJIIJ();
                        return;
                    }
                    IVideoComposerService iVideoComposerServiceVideoComposerService = iExternalService.videoComposerService();
                    Context context3 = context;
                    String str = enterFrom;
                    ShareImageToStoryModel shareImageToStoryModel3 = shareImageToStoryModel;
                    int i2 = this.LJ;
                    VideoShareToDailyListener videoShareToDailyListener = callback;
                    PhotosShareSingleImageComposerKt.LIZ(context3, str, shareImageToStoryModel3, i2, videoShareToDailyListener, z, c542300L8n, new ALambdaS0S1600100_12(canceled, iVideoComposerServiceVideoComposerService, context3, shareImageToStoryModel3, str, jCurrentTimeMillis, (C530350KkI) null, videoShareToDailyListener, 2));
                }
            });
        }
    }

    public static final void LJIIIZ(Context context, String shareImageToStoryJsonStr, AtomicBoolean canceled, VideoShareToDailyListener callback, String enterFrom, String shareActionType, boolean z, C542300L8n c542300L8n) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareImageToStoryJsonStr, "shareImageToStoryJsonStr");
        Intrinsics.checkNotNullParameter(canceled, "canceled");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shareActionType, "shareActionType");
        try {
            ShareImageToStoryModel shareImageToStoryModel = (ShareImageToStoryModel) GsonUtil.fromJson(shareImageToStoryJsonStr, ShareImageToStoryModel.class);
            Intrinsics.checkNotNull(shareImageToStoryModel);
            LJIIIIZZ(context, shareImageToStoryModel, canceled, callback, enterFrom, shareActionType, z, c542300L8n);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.for1.ph.pho16", "stshpho1", "java/lang/Exception", ProfileManager.VERSION);
            C0L97.LIZIZ(0, "start", enterFrom);
            C542250L8i.LIZJ(false);
            callback.onAnyFail();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIIJ(final android.content.Context r14, com.ss.android.ugc.aweme.feed.model.Aweme r15, int r16, java.util.concurrent.atomic.AtomicBoolean r17, final com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener r18, final java.lang.String r19, final java.lang.String r20, final boolean r21) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosShareSingleImageComposerKt.LJIIJ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, int, java.util.concurrent.atomic.AtomicBoolean, com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener, java.lang.String, java.lang.String, boolean):boolean");
    }
}

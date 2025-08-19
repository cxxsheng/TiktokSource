package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools;

import X.C0M9E;
import X.C12ZZ;
import X.C1847040y3X;
import X.C559630LqQ;
import X.C566920M5f;
import X.C568020M9l;
import Y.ACallableS20S1200000_13;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.repository.api.MimeType;
import com.bytedance.creativex.mediaimport.repository.internal.main.MediaItemInternal;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.abtest.ImMediaDataSetting;
import com.ss.android.ugc.aweme.im.abtest.QueryMediaType;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.sdk.abtest.CheckConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAlbumCheckSetting;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes6.dex */
public final class ExtentionsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(246));

    public static final boolean LJFF() {
        if (ImAlbumRefactorExp.LIZ() && ImMediaDataSetting.LIZIZ().LJIIJJI()) {
            return true;
        }
        return false;
    }

    public static final C12ZZ LIZLLL(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context contextLJIILL = ZoomUtils.LJIILL(context, C1847040y3X.LIZ, true);
        PlatformAbility.LIZIZ.getAwemeMain().T0();
        return new C12ZZ(contextLJIILL, R.style.__res_0x7f1200b0);
    }

    public static final QueryMediaType LJ(MediaChooseParameters mediaChooseParameters) {
        if (mediaChooseParameters == null) {
            return QueryMediaType.All;
        }
        boolean zIsSupportVideo = mediaChooseParameters.isSupportVideo();
        boolean zIsSupportImageOrGif = mediaChooseParameters.isSupportImageOrGif();
        if (zIsSupportVideo) {
            if (zIsSupportImageOrGif) {
                return QueryMediaType.All;
            }
            return QueryMediaType.OnlyVideos;
        }
        if (zIsSupportImageOrGif) {
            return QueryMediaType.OnlyPhotos;
        }
        C559630LqQ.LJFF("initAlbumData error,check support media type", false, false, false, 14);
        return QueryMediaType.All;
    }

    public static final MediaModel LJII(MediaItemInternal mediaItemInternal) {
        int i;
        Intrinsics.checkNotNullParameter(mediaItemInternal, "<this>");
        MediaModel mediaModel = new MediaModel(mediaItemInternal.e);
        CheckConfig checkConfig = ImAlbumCheckSetting.LIZ;
        if (ImAlbumRefactorExp.LIZ() && ((CheckConfig) ImAlbumCheckSetting.LIZIZ.getValue()).getAddAbsPath()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
            sb.append(File.separator);
            sb.append(mediaItemInternal.p);
            sb.append(mediaItemInternal.o);
            String strRelease = StringBuilderCache.release(sb);
            mediaModel.setFilePath(strRelease);
            mediaModel.setThumbnail(strRelease);
        } else {
            mediaModel.setFilePath(mediaItemInternal.getPath());
            mediaModel.setThumbnail(mediaItemInternal.getPath());
        }
        mediaModel.setRelativePath(mediaItemInternal.getPath());
        mediaModel.setDateModify(mediaItemInternal.c);
        mediaModel.setDate(mediaItemInternal.c);
        if (Intrinsics.areEqual(mediaItemInternal.f7475m, MimeType.GIF.getMimeType())) {
            i = 2;
        } else if (C0M9E.LIZLLL(mediaItemInternal)) {
            i = 1;
        } else {
            i = 0;
        }
        mediaModel.setType(i);
        mediaModel.setDuration(mediaItemInternal.j);
        mediaModel.setFileSize(mediaItemInternal.i);
        mediaModel.setMimeType(mediaItemInternal.f7475m);
        mediaModel.setWidth(mediaItemInternal.g);
        mediaModel.setHeight(mediaItemInternal.h);
        mediaModel.setQorLater(C568020M9l.LIZLLL());
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            if (mediaModel.isQorLater()) {
                String relativePath = mediaModel.getRelativePath();
                if (relativePath == null || !StringsKt__StringsJVMKt.startsWith$default(relativePath, MiPushMessage.KEY_CONTENT, false, 2, null)) {
                    EnsureManager.ensureNotReachHere("isQorLater true path is not uri path");
                    C559630LqQ.LJFF("isQorLater true path is not uri path", true, false, false, 12);
                    return mediaModel;
                }
            } else {
                String filePath = mediaModel.getFilePath();
                if (filePath != null && StringsKt__StringsJVMKt.startsWith$default(filePath, MiPushMessage.KEY_CONTENT, false, 2, null)) {
                    EnsureManager.ensureNotReachHere("iisQorLater false path is uri path");
                    C559630LqQ.LJFF("iisQorLater false path is uri path", true, false, false, 12);
                    return mediaModel;
                }
            }
        }
        return mediaModel;
    }

    public static final void LIZ(MediaAlbum2 mediaAlbum2, List<MediaItemInternal> firstMaterialList) {
        String path;
        long j;
        Intrinsics.checkNotNullParameter(mediaAlbum2, "<this>");
        Intrinsics.checkNotNullParameter(firstMaterialList, "firstMaterialList");
        MediaItemInternal mediaItemInternal = (MediaItemInternal) CollectionsKt___CollectionsKt.firstOrNull((List) firstMaterialList);
        if (mediaItemInternal == null || (path = mediaItemInternal.getPath()) == null) {
            path = "";
        }
        mediaAlbum2.c = Uri.parse(path);
        mediaAlbum2.f = ((ArrayList) firstMaterialList).size();
        if (mediaItemInternal != null) {
            j = mediaItemInternal.c;
        } else {
            j = 0;
        }
        mediaAlbum2.d = j;
    }

    public static final void LIZIZ(MediaAlbum2 mediaAlbum2, List<? extends MediaModel> firstMaterialList) {
        String filePath;
        long dateModify;
        Intrinsics.checkNotNullParameter(mediaAlbum2, "<this>");
        Intrinsics.checkNotNullParameter(firstMaterialList, "firstMaterialList");
        MediaModel mediaModel = (MediaModel) CollectionsKt___CollectionsKt.firstOrNull((List) firstMaterialList);
        if (mediaModel == null || (filePath = mediaModel.getFilePath()) == null) {
            filePath = "";
        }
        mediaAlbum2.c = Uri.parse(filePath);
        mediaAlbum2.f = firstMaterialList.size();
        if (mediaModel != null) {
            dateModify = mediaModel.getDateModify();
        } else {
            dateModify = 0;
        }
        mediaAlbum2.d = dateModify;
    }

    public static final void LJI(MediaModel mediaModel, String callerId) {
        Intrinsics.checkNotNullParameter(mediaModel, "<this>");
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        MediaHelper.INSTANCE.getClass();
        String strLIZLLL = MediaHelper.LIZLLL(mediaModel);
        UrlModel urlModel = new UrlModel();
        ArrayList arrayList = new ArrayList();
        arrayList.add(strLIZLLL);
        urlModel.setUrlList(arrayList);
        Task.call(new ACallableS20S1200000_13(mediaModel, callerId, urlModel, 0), ThreadPoolHelper.getIOExecutor());
    }

    public static final View LIZJ(Activity activity, int i, String viewTag) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewTag, "viewTag");
        try {
            return ((AbsGlobalNitaView) Nita.INSTANCE.getNitaView(viewTag)).getReuseViewWithActvity(i, activity, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.loa.t.ExtentionsKt", "getAlbumPreloadView", "java/lang/Exception", ProfileManager.VERSION);
            C566920M5f.LIZ("getAlbumPreloadView error " + e);
            return null;
        }
    }
}

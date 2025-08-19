package com.ss.android.ugc.aweme.album.serviceimpl;

import O.O;
import X.AbstractC2274651Dts;
import X.C0GW1;
import X.C0HJ8;
import X.C0K3X;
import X.C0QQO;
import X.C0SDR;
import X.C1789760wZ9;
import X.C1868270ybm;
import X.C1898770zOy;
import X.C19865312hE;
import X.C1A31;
import X.C2268221DjV;
import X.C2269431DlS;
import X.C418110GKw;
import X.C515720K4h;
import X.C526160KdX;
import X.C534730KrM;
import X.C534750KrO;
import X.C542850LAq;
import X.C677060QaL;
import X.C678130Qc4;
import X.C678160Qc7;
import X.C678170Qc8;
import X.C681990QiI;
import X.C683000Qjv;
import X.C756150Tec;
import X.C756160Ted;
import X.InterfaceC515450K3g;
import X.InterfaceC534870Kra;
import X.InterfaceC678110Qc2;
import X.InterfaceC681950QiE;
import X.InterfaceC682990Qju;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.album.AlbumImportConfig;
import com.ss.android.ugc.aweme.album.check.LocalVideoLegalChecker;
import com.ss.android.ugc.aweme.album.importpipeline.TryFixLiveEncode;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoEntity;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.album.livephoto.LivePhotoUtilProxy;
import com.ss.android.ugc.aweme.album.livephoto.MotionPhotoUtilProxy;
import com.ss.android.ugc.aweme.album.model.MediaSelectPage;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.preload.PreLoadCreateChooseVideoItemViewTask;
import com.ss.android.ugc.aweme.album.repo.OldMediaRepoManager;
import com.ss.android.ugc.aweme.album.settings.AlbumSupportMoreLivePhoto;
import com.ss.android.ugc.aweme.album.settings.OpenOptimizeCreateAlbumViewForOtherShootWay;
import com.ss.android.ugc.aweme.album.utils.MediaModelObjectPool;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.setting.AlbumImageRatio;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.vivo.external_livephoto.LivePhotoConstants;
import com.vivo.external_livephoto.utils.MotionPhotoUtils;
import java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel;
import java.com.ss.android.ugc.aweme.utils.CompatibleExifInterface;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS27S0200100_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class CreativeAlbumServiceImpl implements InterfaceC515450K3g {
    public volatile Boolean LIZ;
    public volatile boolean LIZIZ;

    @Override // X.InterfaceC515450K3g
    public final void getILASDKVersion() {
    }

    @Override // X.InterfaceC515450K3g
    public final String LIZJ() {
        return C0QQO.LIZJ;
    }

    @Override // X.InterfaceC515450K3g
    public final String LJIILIIL() {
        return C0QQO.LJ;
    }

    @Override // X.C0JX0
    public final boolean canEncodeToAlbumLive() {
        return LivePhotoUtilProxy.LIZ();
    }

    @Override // X.C0JX0
    public final boolean inMainShootWay() {
        return C0QQO.LIZIZ(C0QQO.LIZ);
    }

    @Override // X.C0JX0
    public final AlbumImportConfig getAlbumImportConfig() {
        float ratioValue = AlbumImageRatio.INSTANCE.getRatioValue();
        String str = ShortVideoConfig.LJJIIZI;
        return new AlbumImportConfig(ratioValue, 0L, 3600000L, 1, 35, false);
    }

    public final void LJ() {
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        Lazy lazy = LivePhotoUtilProxy.LIZ;
        boolean zLIZLLL = LivePhotoUtilProxy.LIZLLL(C2268221DjV.LIZIZ());
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[initVELivephotoBlock] veSupport:");
        sb.append(zLIZLLL);
        sb.append('.');
        c1868270ybm.LJIIJJI("album_livephoto", StringBuilderCache.release(sb));
    }

    @Override // X.C0JX0
    public final boolean needSkipOppoIsDeviceSupportLivePhoto() {
        Lazy lazy = AlbumSupportMoreLivePhoto.LIZ;
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[oppoOpenAop]: ");
        Lazy lazy2 = AlbumSupportMoreLivePhoto.LIZIZ;
        sb.append(((Boolean) lazy2.getValue()).booleanValue());
        StringBuilderCache.release(sb);
        c1868270ybm.LIZLLL("album_livephoto");
        return ((Boolean) lazy2.getValue()).booleanValue();
    }

    @Override // X.InterfaceC515450K3g
    public final MyMediaModel LJIIL(long j) {
        return MediaModelObjectPool.a.LIZLLL(j);
    }

    public static void LJFF(Activity activity) {
        int iIntValue = ((Number) OpenOptimizeCreateAlbumViewForOtherShootWay.LIZ.getValue()).intValue();
        if (iIntValue <= 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new CreativeAlbumServiceImpl$preCreateAlbumViewHolder$1(activity, iIntValue, null), 2, null);
    }

    @Override // X.InterfaceC515450K3g
    public final Integer LIZ(long j) {
        MyMediaModel myMediaModelLJIIL = LJIIL(j);
        if (myMediaModelLJIIL != null) {
            return Integer.valueOf(myMediaModelLJIIL.getRotateDegree());
        }
        return null;
    }

    @Override // X.C0JX0
    public final boolean checkStartChooseMediaPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        List<String> listLJIJJLI = CreativePermissionManager.LJIJJLI(context, 3, true, true);
        if (Build.VERSION.SDK_INT >= 34) {
            if (!listLJIJJLI.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                return true;
            }
            return false;
        }
        return listLJIJJLI.isEmpty();
    }

    @Override // X.C0JX0
    public final String getMediaCover(MediaModel mediaModel) throws SecurityException, IOException, IllegalArgumentException {
        Boolean boolValueOf;
        if (mediaModel == null) {
            return null;
        }
        if (mediaModel.isVideoType()) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String fileLocalUriPath = mediaModel.getFileLocalUriPath();
            Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
            Bitmap bitmapLJIIJJI = FileMetaInfoQueryManager.LJIIJJI(fileLocalUriPath);
            C0SDR c0sdr = C0SDR.LIZ;
            String strLIZJ = C0SDR.LIZJ(string);
            File file = new File(strLIZJ);
            if (bitmapLJIIJJI != null) {
                boolValueOf = Boolean.valueOf(C542850LAq.LJIIJ(100, Bitmap.CompressFormat.JPEG, bitmapLJIIJJI, file));
                bitmapLJIIJJI.recycle();
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                return strLIZJ;
            }
            ToolsLogUtil.e(C418110GKw.LIZIZ, "firstMediaCover return null");
            return null;
        }
        return mediaModel.getFileLocalUriPath();
    }

    @Override // X.InterfaceC515450K3g
    public final Map<String, Object> LIZIZ(List<? extends MediaModel> list) {
        int i;
        int i2;
        HashMap map = new HashMap();
        int i3 = 0;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                MyMediaModel myMediaModelLIZLLL = MediaModelObjectPool.a.LIZLLL(((MediaModel) it.next()).getId());
                if (myMediaModelLIZLLL != null) {
                    arrayList.add(myMediaModelLIZLLL);
                }
            }
            if (arrayList.isEmpty()) {
                i = 0;
            } else {
                Iterator it2 = arrayList.iterator();
                i = 0;
                while (it2.hasNext()) {
                    if (((MyMediaModel) it2.next()).p == MediaSelectPage.ALBUM_SEARCH_PAGE && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            map.put("search_cnt", Integer.valueOf(i));
            map.put("none_search_cnt", Integer.valueOf(list.size() - i));
            boolean z = list instanceof Collection;
            if (z && list.isEmpty()) {
                i2 = 0;
            } else {
                Iterator<T> it3 = list.iterator();
                i2 = 0;
                while (it3.hasNext()) {
                    if (((MediaModel) it3.next()).isLivePhotoType() && (i2 = i2 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            map.put("selected_live_num", Integer.valueOf(i2));
            if (!z || !list.isEmpty()) {
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    if (((MediaModel) it4.next()).isLivePhotoType() && (i3 = i3 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            map.put("live_cnt", Integer.valueOf(i3));
            map.put("album_tab_name", C0QQO.LIZJ);
            return map;
        }
        return map;
    }

    @Override // X.C0JX0
    public final boolean isMotionPhoto(String path) {
        Object objCreateFailure;
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(path, "path");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (!FileAdapterUtils.LJIJJLI(path)) {
                zLIZ = MotionPhotoUtilProxy.LIZIZ(path);
            } else {
                Uri uriLJII = FileAdapterUtils.LJII(path);
                Lazy lazy = MotionPhotoUtilProxy.LIZ;
                C2268221DjV.LIZIZ();
                zLIZ = MotionPhotoUtilProxy.LIZ(uriLJII);
            }
            objCreateFailure = Boolean.valueOf(zLIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.ser3.cre46", "isMotionPhoto", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[isMotionPhoto] parse uri:");
            sb.append(path);
            sb.append(" error! reason:");
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "";
            }
            sb.append(message);
            c1868270ybm.LJFF("album_livephoto", StringBuilderCache.release(sb));
            c1868270ybm.LJI("album_livephoto", thM1869exceptionOrNullimpl);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        boolean zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[isMotionPhoto] path:");
        sb2.append(path);
        sb2.append(" isMotionPhoto:");
        sb2.append(zBooleanValue);
        sb2.append(" cost:");
        sb2.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        sb2.append("ms.");
        StringBuilderCache.release(sb2);
        c1868270ybm2.LIZLLL("album_livephoto");
        return zBooleanValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0046  */
    @Override // X.C0JX0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isDeviceSupportLivePhoto(java.lang.Boolean r18) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.serviceimpl.CreativeAlbumServiceImpl.isDeviceSupportLivePhoto(java.lang.Boolean):boolean");
    }

    @Override // X.C0JX0
    public final boolean isLivePhoto(String path) {
        Object objCreateFailure;
        boolean zLJ;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(path, "path");
        LJ();
        Lazy lazy = AlbumLivePhotoRepo.LIZ;
        AlbumLivePhotoEntity albumLivePhotoEntity = AlbumLivePhotoRepo.LIZIZ.get(path);
        if (albumLivePhotoEntity != null && (boolValueOf = Boolean.valueOf(albumLivePhotoEntity.isLivePhoto())) != null) {
            return boolValueOf.booleanValue();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (!FileAdapterUtils.LJIJJLI(path)) {
                zLJ = LivePhotoUtilProxy.LJFF(path);
            } else {
                Uri uriLJII = FileAdapterUtils.LJII(path);
                Lazy lazy2 = LivePhotoUtilProxy.LIZ;
                zLJ = LivePhotoUtilProxy.LJ(C2268221DjV.LIZIZ(), uriLJII);
            }
            objCreateFailure = Boolean.valueOf(zLJ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.ser3.cre46", "islivph", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[isLivePhoto] parse uri:");
            sb.append(path);
            sb.append(" error! reason:");
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "";
            }
            sb.append(message);
            c1868270ybm.LJFF("album_livephoto", StringBuilderCache.release(sb));
            c1868270ybm.LJI("album_livephoto", thM1869exceptionOrNullimpl);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        boolean zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Lazy lazy3 = AlbumLivePhotoRepo.LIZ;
        if (!StringsKt__StringsJVMKt.startsWith$default(path, "/data/", false, 2, null)) {
            AlbumLivePhotoRepo.LIZIZ.put(path, new AlbumLivePhotoEntity(path, zBooleanValue));
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C526160KdX(CoroutineExceptionHandler.Key)), null, new CreativeAlbumServiceImpl$isLivePhoto$$inlined$exec$1(null, this, zBooleanValue, jCurrentTimeMillis2, jCurrentTimeMillis), 2, null);
        C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[isLivePhoto] path:");
        sb2.append(path);
        sb2.append(" isLivePhoto:");
        sb2.append(zBooleanValue);
        sb2.append(" cost:");
        sb2.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        sb2.append("ms.");
        StringBuilderCache.release(sb2);
        c1868270ybm2.LIZLLL("album_livephoto");
        return zBooleanValue;
    }

    @Override // X.InterfaceC515450K3g
    public final PreLoadCreateChooseVideoItemViewTask LJI(Activity context, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        return new PreLoadCreateChooseVideoItemViewTask(context, lifecycle);
    }

    public static String LIZLLL(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0HJ8.LIZIZ(str));
        sb.append('.');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0JX0
    public final void startChooseMediaActivity(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        LJFF(activity);
        C677060QaL.LIZIZ(activity, bundle);
    }

    @Override // X.InterfaceC515450K3g
    public final void LJIIIZ(AlsComponentBuilder builder, ScanRecordRootScene parentScene) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(C681990QiI.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC681950QiE.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        builder.LIZ.LIZ(null, attachOption, null, InterfaceC681950QiE.class, C681990QiI.class, new ALambdaS239S0300000_16(new C0GW1(), builder, (AbstractC2274651Dts) parentScene, 13));
    }

    @Override // X.C0JX0
    public final LivePhotoExportModel decodeMotionPhoto(String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C2268221DjV.LIZIZ()).getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("live_photo");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        File fileLIZ = C1898770zOy.LIZ(strRelease, true);
        if (!fileLIZ.exists()) {
            fileLIZ.mkdirs();
        }
        String strLIZLLL = LIZLLL(path, "jpg");
        String strLIZLLL2 = LIZLLL(path, "mp4");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(strLIZLLL2);
        String absolutePath = C1898770zOy.LIZ(StringBuilderCache.release(sb2), true).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(strLIZLLL);
        String absolutePath2 = C1898770zOy.LIZ(StringBuilderCache.release(sb3), true).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        return decodeMotionPhoto(path, absolutePath, absolutePath2, z);
    }

    @Override // X.C0JX0
    public final LivePhotoExportModel decodeLivePhoto(String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C2268221DjV.LIZIZ()).getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("live_photo");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        File file = new File(strRelease);
        if (!file.exists()) {
            file.mkdirs();
        }
        String strLIZLLL = LIZLLL(path, "jpg");
        String strLIZLLL2 = LIZLLL(path, "mp4");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(strLIZLLL2);
        String absolutePath = new File(StringBuilderCache.release(sb2)).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(strLIZLLL);
        String absolutePath2 = new File(StringBuilderCache.release(sb3)).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        return decodeLivePhoto(path, absolutePath, absolutePath2, z);
    }

    @Override // X.C0JX0
    public final void getAlbumPhotoMedia(int i, int i2, Function2<? super Boolean, ? super List<MediaModel>, Unit> onMediaModelLoaded) {
        Intrinsics.checkNotNullParameter(onMediaModelLoaded, "onMediaModelLoaded");
        getAlbumPhotoMedia(i, i2, true, onMediaModelLoaded);
    }

    @Override // X.C0JX0
    public final void startChooseMediaActivityForResult(Activity activity, Bundle bundle, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        LJFF(activity);
        C677060QaL.LIZJ(activity, bundle, i);
    }

    @Override // X.C0JX0
    public final void startChooseMediaActivityForResult(Fragment fragment, Bundle bundle, int i) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            LJFF(activity);
        }
        C677060QaL.LIZLLL(fragment, bundle, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002e  */
    @Override // X.C0JX0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.mediachoose.helper.MediaModel> getCameraMediaData(int r19, int r20, java.lang.String r21) {
        /*
            r18 = this;
            android.app.Application r13 = X.C2268221DjV.LIZIZ()
            java.lang.String r0 = "getApplication(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r0)
            r17 = 11
            r2 = r21
            if (r2 == 0) goto L2e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = android.os.Environment.DIRECTORY_DCIM
            java.io.File r0 = android.os.Environment.getExternalStoragePublicDirectory(r0)
            java.lang.String r0 = r0.getAbsolutePath()
            r1.append(r0)
            r0 = 47
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r2 != 0) goto L38
        L2e:
            java.lang.String r0 = android.os.Environment.DIRECTORY_DCIM
            java.io.File r0 = android.os.Environment.getExternalStoragePublicDirectory(r0)
            java.lang.String r2 = r0.getAbsolutePath()
        L38:
            X.0RYG r1 = new X.0RYG
            r3 = 0
            r7 = 0
            r10 = 1
            r11 = 0
            r12 = 894(0x37e, float:1.253E-42)
            r5 = r3
            r8 = r7
            r9 = r7
            r1.<init>(r2, r3, r5, r7, r8, r9, r10, r11, r12)
            X.0Qbe r0 = com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager.LIZIZ
            r0.getClass()
            com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager r12 = X.C677870Qbe.LIZ()
            r15 = r20
            r14 = r19
            r16 = r1
            java.util.List r2 = r12.LIZIZ(r13, r14, r15, r16, r17)
            com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager r12 = X.C677870Qbe.LIZ()
            r16 = r1
            java.util.List r0 = r12.LIZ(r13, r14, r15, r16, r17)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.addAll(r2)
            r1.addAll(r0)
            kotlin.collections.CollectionsKt.sort(r1)
            int r0 = r1.size()
            if (r0 <= r14) goto L7c
            java.util.List r1 = r1.subList(r11, r14)
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.serviceimpl.CreativeAlbumServiceImpl.getCameraMediaData(int, int, java.lang.String):java.util.List");
    }

    @Override // X.C0JX0
    public final C515720K4h encodeLivePhoto(String imagePath, String videoPath, long j) {
        String str;
        InterfaceC534870Kra interfaceC534870Kra;
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        LJ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strConvert = C534750KrO.LIZ().convert(imagePath);
        C683000Qjv c683000Qjv = new C683000Qjv();
        if (strConvert == null) {
            str = imagePath;
        } else {
            str = strConvert;
        }
        c683000Qjv.LIZ = str;
        c683000Qjv.LIZIZ = videoPath;
        c683000Qjv.LIZJ = j;
        if (C19865312hE.LIZLLL()) {
            interfaceC534870Kra = new InterfaceC534870Kra() { // from class: X.0KrN
                @Override // X.InterfaceC534870Kra
                public final List<String> LIZ(String outPath) {
                    Intrinsics.checkNotNullParameter(outPath, "outPath");
                    ArrayList arrayList = new ArrayList();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(outPath);
                    sb.append(LivePhotoConstants.Suffix.JPEG.value());
                    arrayList.add(C1898770zOy.LIZ(StringBuilderCache.release(sb), false).getAbsolutePath());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(outPath);
                    sb2.append(LivePhotoConstants.Suffix.MP4.value());
                    File fileLIZ = C1898770zOy.LIZ(StringBuilderCache.release(sb2), false);
                    if (fileLIZ.exists() && fileLIZ.length() > 0) {
                        arrayList.add(fileLIZ.getAbsolutePath());
                    }
                    return arrayList;
                }

                @Override // X.InterfaceC534870Kra
                public final String LIZIZ(String inputImage) {
                    Intrinsics.checkNotNullParameter(inputImage, "inputImage");
                    String nameWithoutExtension = FilesKt__UtilsKt.getNameWithoutExtension(C1898770zOy.LIZ(inputImage, false));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1893040zFj.LIZ());
                    sb.append(nameWithoutExtension);
                    String strRelease = StringBuilderCache.release(sb);
                    if (((Boolean) TryFixLiveEncode.LIZ.getValue()).booleanValue()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append(LivePhotoConstants.Suffix.JPEG.value());
                        FileUtils.LIZJ(StringBuilderCache.release(sb2), true);
                        if (MotionPhotoUtils.VERSION < 1) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strRelease);
                            sb3.append(LivePhotoConstants.Suffix.MP4.value());
                            FileUtils.LIZJ(StringBuilderCache.release(sb3), true);
                        }
                    }
                    return strRelease;
                }
            };
        } else if (C19865312hE.LIZJ()) {
            interfaceC534870Kra = new InterfaceC534870Kra() { // from class: X.0KrL
                public static final C534730KrM LIZIZ = C534730KrM.LIZ;

                @Override // X.InterfaceC534870Kra
                public final String LIZIZ(String inputImage) {
                    Intrinsics.checkNotNullParameter(inputImage, "inputImage");
                    return LIZIZ.LIZIZ(inputImage);
                }

                @Override // X.InterfaceC534870Kra
                public final List<String> LIZ(String outPath) {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(outPath, "outPath");
                    List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(outPath);
                    String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listListOf);
                    if (str2 != null) {
                        File fileLIZ = C1898770zOy.LIZ(str2, false);
                        if (fileLIZ.exists() && fileLIZ.length() > 0) {
                            try {
                                CompatibleExifInterface compatibleExifInterfaceLJIIIZ = FileAdapterUtils.LJIIIZ(str2);
                                if (compatibleExifInterfaceLJIIIZ != null) {
                                    String strLIZJ = compatibleExifInterfaceLJIIIZ.LIZJ("UserComment");
                                    if (TextUtils.isEmpty(strLIZJ)) {
                                        LIZJ(str2, new JSONObject());
                                    } else {
                                        try {
                                            if (strLIZJ == null) {
                                                strLIZJ = "";
                                            }
                                            LIZJ(str2, new JSONObject(strLIZJ));
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.ut.OppoLivePhotoEncodePathProvider", "appendMetaInfo", "java/lang/Throwable", ProfileManager.VERSION);
                                            LIZJ(str2, new JSONObject());
                                        }
                                    }
                                    objCreateFailure = Unit.INSTANCE;
                                } else {
                                    objCreateFailure = null;
                                }
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.al.ut.OppoLivePhotoEncodePathProvider", "appendMetaInfo", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th2);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                                c1868270ybm.LJFF("album_livephoto", O.C("[Oppo#appendMetaInfo] append MetaInfo error! reason:", thM1869exceptionOrNullimpl.getMessage(), ". "));
                                c1868270ybm.LJI("album_livephoto", thM1869exceptionOrNullimpl);
                            }
                        }
                    }
                    return listListOf;
                }

                public static void LIZJ(String str2, JSONObject jSONObject) throws JSONException, IOException {
                    jSONObject.put("oplustag", 8388608);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    FileMetaInfoQueryManager.LJIJ(str2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            };
        } else {
            interfaceC534870Kra = C534730KrM.LIZ;
        }
        String strLIZIZ = interfaceC534870Kra.LIZIZ(imagePath);
        Pair pairLIZIZ = LivePhotoUtilProxy.LIZIZ(c683000Qjv, strLIZIZ);
        int iIntValue = ((Number) pairLIZIZ.getFirst()).intValue();
        String str2 = (String) pairLIZIZ.getSecond();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        List<String> listLIZ = interfaceC534870Kra.LIZ(strLIZIZ);
        long j2 = jCurrentTimeMillis2 - jCurrentTimeMillis;
        C515720K4h c515720K4h = new C515720K4h(iIntValue, listLIZ, j2, C19865312hE.LIZLLL(), str2);
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[encodeLivePhoto] image:");
        sb.append(imagePath);
        sb.append(" video:");
        sb.append(videoPath);
        sb.append(" output:");
        sb.append(strLIZIZ);
        sb.append(" cost:");
        sb.append(j2);
        sb.append("ms result:");
        sb.append(c515720K4h);
        sb.append(". ");
        c1868270ybm.LJIIJJI("album_livephoto", StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C526160KdX(CoroutineExceptionHandler.Key)), null, new CreativeAlbumServiceImpl$encodeLivePhoto$$inlined$exec$2(null, c515720K4h, listLIZ, strConvert, imagePath, jCurrentTimeMillis2, jCurrentTimeMillis, strLIZIZ, videoPath, iIntValue), 2, null);
        return c515720K4h;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Qbx] */
    @Override // X.C0JX0
    public final void getAlbumPhotoMedia(int i, int i2, final boolean z, final Function2<? super Boolean, ? super List<MediaModel>, Unit> onMediaModelLoaded) {
        Intrinsics.checkNotNullParameter(onMediaModelLoaded, "onMediaModelLoaded");
        C678160Qc7 c678160Qc7LIZ = C678170Qc8.LIZ();
        OldMediaRepoManager.LIZIZ(c678160Qc7LIZ.LIZ, i, i2, new InterfaceC678110Qc2() { // from class: X.0Qbx
            @Override // X.InterfaceC678110Qc2
            public final void LJJZZIII(boolean z2, int i3, List<MediaModel> list, AbstractC678180Qc9 mediaRefreshType) {
                Intrinsics.checkNotNullParameter(mediaRefreshType, "mediaRefreshType");
                if (z && list != null) {
                    for (MediaModel mediaModel : list) {
                        mediaModel.setFileLocalUriPath(FileAdapterUtils.LJIIJ(mediaModel));
                    }
                }
                onMediaModelLoaded.invoke(Boolean.valueOf(z2), list);
            }
        }, C678130Qc4.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v2, types: [X.0Qjv] */
    /* JADX WARN: Type inference failed for: r8v5, types: [X.0Qjv] */
    @Override // X.C0JX0
    public final LivePhotoExportModel decodeMotionPhoto(String path, String videoPath, String imagePath, boolean z) {
        C683000Qjv c683000Qjv;
        boolean z2;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        MyMediaModel myMediaModel = new MyMediaModel(-1L);
        myMediaModel.setFileLocalUriPath(imagePath);
        MyMediaModel myMediaModel2 = new MyMediaModel(-1L);
        myMediaModel2.setFileLocalUriPath(videoPath);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strDecode = "java/lang/Throwable";
        if (FileAdapterUtils.LJIJJLI(path)) {
            Uri uriLJII = FileAdapterUtils.LJII(path);
            Uri uriLJII2 = FileAdapterUtils.LJII(imagePath);
            Uri uriLJII3 = FileAdapterUtils.LJII(videoPath);
            Lazy lazy = MotionPhotoUtilProxy.LIZ;
            C2268221DjV.LIZIZ();
            if (uriLJII != null && uriLJII2 != null && uriLJII3 != null) {
                try {
                    strDecode = ((C1A31) MotionPhotoUtilProxy.LIZ.getValue()).LIZJ(uriLJII, uriLJII2, uriLJII3);
                    c683000Qjv = strDecode;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.liv219.MotionPhotoUtilProxy", "dec", strDecode, ProfileManager.VERSION);
                    C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                    c1868270ybm.LJFF("album_livephoto", "[decodeLivePhoto] source:" + uriLJII + " videoPath:" + uriLJII3 + " imagePath:" + uriLJII2 + " failed! error message:" + th.getMessage() + ". ");
                    c1868270ybm.LJI("album_livephoto", th);
                    CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                    EnsureManager.ensureNotReachHere(th, "MotionPhotoUtilProxy#decode");
                    return null;
                }
            } else {
                return null;
            }
        } else {
            Lazy lazy2 = MotionPhotoUtilProxy.LIZ;
            try {
                strDecode = ((C1A31) MotionPhotoUtilProxy.LIZ.getValue()).decode(path, imagePath, videoPath);
                c683000Qjv = strDecode;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.al.liv219.MotionPhotoUtilProxy", "dec", strDecode, ProfileManager.VERSION);
                C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
                c1868270ybm2.LJFF("album_livephoto", "[decodeLivePhoto] source:" + path + " videoPath:" + videoPath + " imagePath:" + imagePath + " failed! error message:" + th2.getMessage() + ". ");
                c1868270ybm2.LJI("album_livephoto", th2);
                CreativeMonitorExperiment creativeMonitorExperiment2 = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(th2, "MotionPhotoUtilProxy#decode");
                return null;
            }
        }
        if (c683000Qjv != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            String str = c683000Qjv.LIZ;
            Intrinsics.checkNotNullExpressionValue(str, "getImage(...)");
            myMediaModel.setFileLocalUriPath(str);
            String str2 = c683000Qjv.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "getVideo(...)");
            myMediaModel2.setFileLocalUriPath(str2);
            if (z) {
                Application applicationLIZIZ = C2268221DjV.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                Uri uriFromFile = Uri.fromFile(C1898770zOy.LIZ(myMediaModel.getFileLocalUriPath(), true));
                Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
                C756160Ted c756160TedLIZJ = C756150Tec.LIZJ(applicationLIZIZ, uriFromFile, false, null);
                if (c756160TedLIZJ != null) {
                    myMediaModel.setWidth(c756160TedLIZJ.LIZ);
                    myMediaModel.setHeight(c756160TedLIZJ.LIZIZ);
                    myMediaModel.setRotateDegree(c756160TedLIZJ.LIZLLL);
                    myMediaModel.setDuration(0L);
                    z2 = true;
                    myMediaModel.setType(1);
                    myMediaModel.setMimeType(c756160TedLIZJ.LJIILIIL);
                    myMediaModel.setFileSize(c756160TedLIZJ.LIZJ);
                } else {
                    z2 = true;
                }
                Application applicationLIZIZ2 = C2268221DjV.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZIZ2, "getApplication(...)");
                Uri uriFromFile2 = Uri.fromFile(C1898770zOy.LIZ(myMediaModel2.getFileLocalUriPath(), z2));
                Intrinsics.checkNotNullExpressionValue(uriFromFile2, "fromFile(...)");
                C756160Ted c756160TedLIZJ2 = C756150Tec.LIZJ(applicationLIZIZ2, uriFromFile2, z2, null);
                if (c756160TedLIZJ2 != null) {
                    myMediaModel2.setWidth(c756160TedLIZJ2.LIZ);
                    myMediaModel2.setHeight(c756160TedLIZJ2.LIZIZ);
                    myMediaModel2.setRotateDegree(c756160TedLIZJ2.LIZLLL);
                    myMediaModel2.setDuration(c756160TedLIZJ2.LJFF);
                    myMediaModel2.setFps(c756160TedLIZJ2.LJII);
                    myMediaModel2.setCodec(c756160TedLIZJ2.LJIIIIZZ);
                    myMediaModel2.setMimeType(c756160TedLIZJ2.LJIILIIL);
                    myMediaModel2.setFileSize(c756160TedLIZJ2.LIZJ);
                    myMediaModel2.setType(4);
                }
            }
            C1868270ybm c1868270ybm3 = C1868270ybm.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[decodeMotionPhoto] source:");
            sb.append(path);
            sb.append(" videoPath:");
            sb.append(videoPath);
            sb.append(" imagePath:");
            sb.append(imagePath);
            sb.append(" cost:");
            sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
            sb.append("ms. ");
            c1868270ybm3.LJIIJJI("album_livephoto", StringBuilderCache.release(sb));
            return new LivePhotoExportModel(myMediaModel, myMediaModel2, c683000Qjv.LIZJ);
        }
        return null;
    }

    @Override // X.C0JX0
    public final int encodeLivePhoto(String imagePath, String videoPath, long j, String outPath) {
        String str;
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        LJ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strConvert = C534750KrO.LIZ().convert(imagePath);
        C683000Qjv c683000Qjv = new C683000Qjv();
        if (strConvert == null) {
            str = imagePath;
        } else {
            str = strConvert;
        }
        c683000Qjv.LIZ = str;
        c683000Qjv.LIZIZ = videoPath;
        c683000Qjv.LIZJ = j;
        int iIntValue = ((Number) LivePhotoUtilProxy.LIZIZ(c683000Qjv, outPath).getFirst()).intValue();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        File fileLIZ = C1898770zOy.LIZ(imagePath, true);
        File fileLIZ2 = C1898770zOy.LIZ(videoPath, true);
        File fileLIZ3 = C1898770zOy.LIZ(outPath, true);
        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[encodeLivePhoto] image:");
        sb.append(imagePath);
        sb.append(" size:");
        sb.append(fileLIZ.length());
        sb.append(", video:");
        sb.append(videoPath);
        sb.append(" size:");
        sb.append(fileLIZ2.length());
        sb.append(", output:");
        sb.append(outPath);
        sb.append(" size:");
        sb.append(fileLIZ3.length());
        sb.append(" cost:");
        sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        sb.append("ms result:");
        sb.append(iIntValue);
        sb.append(". ");
        c1868270ybm.LJIIJJI("album_livephoto", StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C526160KdX(CoroutineExceptionHandler.Key)), null, new CreativeAlbumServiceImpl$encodeLivePhoto$$inlined$exec$1(null, iIntValue, outPath, strConvert, imagePath, jCurrentTimeMillis2, jCurrentTimeMillis, videoPath), 2, null);
        return iIntValue;
    }

    @Override // X.C0JX0
    public final int encodeMotionPhoto(String imagePath, String videoPath, long j, String outPath) {
        String str;
        Pair pair;
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strConvert = C534750KrO.LIZ().convert(imagePath);
        C683000Qjv c683000Qjv = new C683000Qjv();
        if (strConvert == null) {
            str = imagePath;
        } else {
            str = strConvert;
        }
        c683000Qjv.LIZ = str;
        c683000Qjv.LIZIZ = videoPath;
        c683000Qjv.LIZJ = j;
        Lazy lazy = MotionPhotoUtilProxy.LIZ;
        try {
            pair = TuplesKt.to(Integer.valueOf(((C1A31) MotionPhotoUtilProxy.LIZ.getValue()).LIZ(c683000Qjv, outPath)), null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.liv219.MotionPhotoUtilProxy", "enc", "java/lang/Throwable", ProfileManager.VERSION);
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            c1868270ybm.LJFF("album_livephoto", "[encodeLivePhoto] image:" + c683000Qjv.LIZ + " video:" + c683000Qjv.LIZIZ + " output:" + outPath + " failed! error msg:" + th.getMessage() + ". ");
            c1868270ybm.LJI("album_livephoto", th);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "MotionPhotoUtilProxy#decode");
            pair = TuplesKt.to(-1, th.getMessage());
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        File fileLIZ = C1898770zOy.LIZ(imagePath, true);
        File fileLIZ2 = C1898770zOy.LIZ(videoPath, true);
        File fileLIZ3 = C1898770zOy.LIZ(outPath, true);
        C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[encodeMotionPhoto] image:");
        sb.append(imagePath);
        sb.append(" size:");
        sb.append(fileLIZ.length());
        sb.append(", video:");
        sb.append(videoPath);
        sb.append(" size:");
        sb.append(fileLIZ2.length());
        sb.append(", output:");
        sb.append(outPath);
        sb.append(" size:");
        sb.append(fileLIZ3.length());
        sb.append(" cost:");
        sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        sb.append("ms result:");
        sb.append(iIntValue);
        sb.append(". ");
        c1868270ybm2.LJIIJJI("album_livephoto", StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C526160KdX(CoroutineExceptionHandler.Key)), null, new CreativeAlbumServiceImpl$encodeMotionPhoto$$inlined$exec$1(null, strConvert, imagePath), 2, null);
        return iIntValue;
    }

    @Override // X.C0JX0
    public final LivePhotoExportModel decodeLivePhoto(String path, String videoPath, String imagePath, boolean z) throws Throwable {
        C1868270ybm c1868270ybm;
        Unit unit;
        C683000Qjv c683000QjvDecode;
        Unit unit2;
        Unit unit3;
        Unit unit4;
        Unit unit5;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        LJ();
        MyMediaModel myMediaModel = new MyMediaModel(-1L);
        myMediaModel.setFileLocalUriPath(imagePath);
        MyMediaModel myMediaModel2 = new MyMediaModel(-1L);
        myMediaModel2.setFileLocalUriPath(videoPath);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (FileAdapterUtils.LJIJJLI(path)) {
            Uri uriLJII = FileAdapterUtils.LJII(path);
            Uri uriLJII2 = FileAdapterUtils.LJII(imagePath);
            Uri uriLJII3 = FileAdapterUtils.LJII(videoPath);
            Lazy lazy = LivePhotoUtilProxy.LIZ;
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            try {
                ReentrantLock reentrantLockLIZJ = LivePhotoUtilProxy.LIZJ();
                if (reentrantLockLIZJ != null) {
                    reentrantLockLIZJ.lock();
                }
                if (applicationLIZIZ == null) {
                    applicationLIZIZ = C2268221DjV.LIZIZ();
                }
                try {
                    InterfaceC682990Qju interfaceC682990Qju = C1789760wZ9.LIZ;
                    if (interfaceC682990Qju == null) {
                        c683000QjvDecode = null;
                    } else {
                        interfaceC682990Qju.setContext(applicationLIZIZ);
                        c683000QjvDecode = interfaceC682990Qju.LIZJ(uriLJII, uriLJII2, uriLJII3);
                    }
                    try {
                        ReentrantLock reentrantLockLIZJ2 = LivePhotoUtilProxy.LIZJ();
                        if (reentrantLockLIZJ2 != null) {
                            reentrantLockLIZJ2.unlock();
                            unit5 = Unit.INSTANCE;
                        } else {
                            unit5 = null;
                        }
                        Result.m1866constructorimpl(unit5);
                    } catch (Throwable th) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.liv219.LivePhotoUtilProxy", "dec", "java/lang/Throwable", ProfileManager.VERSION);
                        C1868270ybm c1868270ybm2 = C1868270ybm.LIZJ;
                        try {
                            c1868270ybm2.LJFF("album_livephoto", "[decodeLivePhoto] source:" + uriLJII + " videoPath:" + uriLJII3 + " imagePath:" + uriLJII2 + " failed! error message:" + th.getMessage() + ". ");
                            c1868270ybm2.LJI("album_livephoto", th);
                            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                            EnsureManager.ensureNotReachHere(th, "LivePhotoUtil#decode");
                            try {
                                ReentrantLock reentrantLockLIZJ3 = LivePhotoUtilProxy.LIZJ();
                                if (reentrantLockLIZJ3 != null) {
                                    reentrantLockLIZJ3.unlock();
                                    unit4 = Unit.INSTANCE;
                                } else {
                                    unit4 = null;
                                }
                                Result.m1866constructorimpl(unit4);
                                return null;
                            } catch (Throwable th3) {
                                return null;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            try {
                                ReentrantLock reentrantLockLIZJ4 = LivePhotoUtilProxy.LIZJ();
                                if (reentrantLockLIZJ4 != null) {
                                    reentrantLockLIZJ4.unlock();
                                    unit3 = Unit.INSTANCE;
                                } else {
                                    unit3 = null;
                                }
                                Result.m1866constructorimpl(unit3);
                                throw th;
                            } finally {
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } else {
            try {
                ReentrantLock reentrantLockLIZJ5 = LivePhotoUtilProxy.LIZJ();
                if (reentrantLockLIZJ5 != null) {
                    reentrantLockLIZJ5.lock();
                }
                InterfaceC682990Qju interfaceC682990Qju2 = C1789760wZ9.LIZ;
                if (interfaceC682990Qju2 == null) {
                    c683000QjvDecode = null;
                } else {
                    try {
                        c683000QjvDecode = interfaceC682990Qju2.decode(path, imagePath, videoPath);
                    } catch (Throwable th7) {
                        th = th7;
                        try {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.liv219.LivePhotoUtilProxy", "dec", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                c1868270ybm = C1868270ybm.LIZJ;
                            } catch (Throwable th8) {
                                th = th8;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                        }
                        try {
                            c1868270ybm.LJFF("album_livephoto", "[decodeLivePhoto] source:" + path + " videoPath:" + videoPath + " imagePath:" + imagePath + " failed! error message:" + th.getMessage() + ". ");
                            c1868270ybm.LJI("album_livephoto", th);
                            CreativeMonitorExperiment creativeMonitorExperiment2 = CreativeMonitorExperiment.LIZ;
                            EnsureManager.ensureNotReachHere(th, "LivePhotoUtil#decode");
                            try {
                                ReentrantLock reentrantLockLIZJ6 = LivePhotoUtilProxy.LIZJ();
                                if (reentrantLockLIZJ6 != null) {
                                    reentrantLockLIZJ6.unlock();
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                Result.m1866constructorimpl(unit);
                                return null;
                            } catch (Throwable th32) {
                                return null;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            Unit unit6 = null;
                            try {
                                ReentrantLock reentrantLockLIZJ7 = LivePhotoUtilProxy.LIZJ();
                                if (reentrantLockLIZJ7 != null) {
                                    reentrantLockLIZJ7.unlock();
                                    unit6 = Unit.INSTANCE;
                                }
                                Result.m1866constructorimpl(unit6);
                                throw th;
                            } finally {
                            }
                        }
                    }
                }
                try {
                    ReentrantLock reentrantLockLIZJ8 = LivePhotoUtilProxy.LIZJ();
                    if (reentrantLockLIZJ8 != null) {
                        reentrantLockLIZJ8.unlock();
                        unit2 = Unit.INSTANCE;
                    } else {
                        unit2 = null;
                    }
                    Result.m1866constructorimpl(unit2);
                } catch (Throwable th322) {
                }
            } catch (Throwable th11) {
                th = th11;
            }
        }
        if (c683000QjvDecode != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            String str = c683000QjvDecode.LIZ;
            Intrinsics.checkNotNullExpressionValue(str, "getImage(...)");
            myMediaModel.setFileLocalUriPath(str);
            String str2 = c683000QjvDecode.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "getVideo(...)");
            myMediaModel2.setFileLocalUriPath(str2);
            if (z) {
                Application applicationLIZIZ2 = C2268221DjV.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZIZ2, "getApplication(...)");
                Uri uriFromFile = Uri.fromFile(new File(myMediaModel.getFileLocalUriPath()));
                Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(...)");
                C756160Ted c756160TedLIZJ = C756150Tec.LIZJ(applicationLIZIZ2, uriFromFile, false, null);
                if (c756160TedLIZJ != null) {
                    myMediaModel.setWidth(c756160TedLIZJ.LIZ);
                    myMediaModel.setHeight(c756160TedLIZJ.LIZIZ);
                    myMediaModel.setRotateDegree(c756160TedLIZJ.LIZLLL);
                    myMediaModel.setDuration(0L);
                    myMediaModel.setType(1);
                    myMediaModel.setMimeType(c756160TedLIZJ.LJIILIIL);
                    myMediaModel.setFileSize(c756160TedLIZJ.LIZJ);
                }
                Application applicationLIZIZ3 = C2268221DjV.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZIZ3, "getApplication(...)");
                Uri uriFromFile2 = Uri.fromFile(new File(myMediaModel2.getFileLocalUriPath()));
                Intrinsics.checkNotNullExpressionValue(uriFromFile2, "fromFile(...)");
                C756160Ted c756160TedLIZJ2 = C756150Tec.LIZJ(applicationLIZIZ3, uriFromFile2, true, null);
                if (c756160TedLIZJ2 != null) {
                    myMediaModel2.setWidth(c756160TedLIZJ2.LIZ);
                    myMediaModel2.setHeight(c756160TedLIZJ2.LIZIZ);
                    myMediaModel2.setRotateDegree(c756160TedLIZJ2.LIZLLL);
                    myMediaModel2.setDuration(c756160TedLIZJ2.LJFF);
                    myMediaModel2.setFps(c756160TedLIZJ2.LJII);
                    myMediaModel2.setBitrate(c756160TedLIZJ2.LJI);
                    myMediaModel2.setCodec(c756160TedLIZJ2.LJIIIIZZ);
                    myMediaModel2.setMimeType(c756160TedLIZJ2.LJIILIIL);
                    myMediaModel2.setFileSize(c756160TedLIZJ2.LIZJ);
                    myMediaModel2.setType(4);
                }
            }
            C1868270ybm c1868270ybm3 = C1868270ybm.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[decodeLivePhoto] source:");
            sb.append(path);
            sb.append(" videoPath:");
            sb.append(videoPath);
            sb.append(" imagePath:");
            sb.append(imagePath);
            sb.append(" cost:");
            sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
            sb.append("ms. ");
            c1868270ybm3.LJIIJJI("album_livephoto", StringBuilderCache.release(sb));
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C526160KdX(CoroutineExceptionHandler.Key)), null, new CreativeAlbumServiceImpl$decodeLivePhoto$$inlined$exec$1(null, jCurrentTimeMillis2, jCurrentTimeMillis, path, imagePath, videoPath), 2, null);
            return new LivePhotoExportModel(myMediaModel, myMediaModel2, c683000QjvDecode.LIZJ);
        }
        return null;
    }

    @Override // X.InterfaceC515450K3g
    public final void LJIIJ(Context context, MediaModel mediaModel, long j, long j2, Function1<? super C0K3X, Unit> onResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mediaModel, "mediaModel");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        new LocalVideoLegalChecker(context).LIZIZ(mediaModel, j, j2, true, null, new ALambdaS896S0100000_12((Function1) onResult, (Function1<? super Long, Unit>) 131), new ALambdaS27S0200100_12((Function1) onResult, (Function1<? super C0K3X, Unit>) context, (Context) j2, 2L));
    }
}

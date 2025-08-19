package com.ss.android.ugc.aweme.im.sdk.service;

import X.C0AAC;
import X.C0FQE;
import X.C1381580lwn;
import X.C1727890uxM;
import X.C1728540uyP;
import X.C1746310vR4;
import X.C1746320vR5;
import X.C1752970vbo;
import X.C1754710vec;
import X.C1848800y6N;
import X.C503660JiL;
import X.C555440Ljf;
import X.C559630LqQ;
import X.C568800MCl;
import X.C904520ZTr;
import X.InterfaceC1746370vRA;
import X.InterfaceC2248051Cs4;
import Y.AConsumerS135S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Looper;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.binaryresource.FileBinaryResource;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.disk.FileCache;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.google.gson.Gson;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.debug.BulletDebugApi;
import com.ss.android.ugc.aweme.im.compatible.ChatRoomExternalServiceImpl;
import com.ss.android.ugc.aweme.im.external.IChatRoomExternalService;
import com.ss.android.ugc.aweme.im.sdk.abtest.FansCreatorRedPacketRoleSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ResourceUrlValidTimeSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.danmuemoji.DanmuEmojiResManager;
import com.ss.android.ugc.aweme.im.sdk.chat.net.download.ResourceUrlApi;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMemoryMonitor;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.netapi.ResourceUrlResponse;
import com.ss.android.ugc.aweme.im.service.service.IImUtilService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImHandler;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS172S1100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public class ImUtilService implements IImUtilService {
    public final IChatRoomExternalService LIZ;

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final Activity getTopActivity() {
        return C1728540uyP.LIZ();
    }

    public ImUtilService() {
        IChatRoomExternalService iChatRoomExternalServiceLIZIZ = ChatRoomExternalServiceImpl.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(iChatRoomExternalServiceLIZIZ, "getService(...)");
        this.LIZ = iChatRoomExternalServiceLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final boolean LJII() {
        IPrivateConfig.LIZ.getClass();
        return C1754710vec.LIZ(C1754710vec.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final boolean LJIILJJIL() {
        IPrivateConfig.LIZ.getClass();
        return C1754710vec.LIZ(10000);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final long LJIILL() {
        DanmuEmojiResManager.LIZ.getClass();
        return DanmuEmojiResManager.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final Gson LJIIZILJ() {
        GsonUtil.LIZ.getClass();
        return GsonUtil.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final Pair<Long, Long> getMemoryStatus() {
        return new Pair<>(Long.valueOf(ImMemoryMonitor.LIZLLL), Long.valueOf(ImMemoryMonitor.LIZIZ()));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final Context LIZJ(Context context) {
        return ZoomUtils.LJIIIIZZ(context);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final String LJIILLIIL(String str) {
        return C1746310vR4.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final ViewModelProvider LJIIIIZZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C1727890uxM.LIZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final ImHandler LJIIIZ(Looper looper) {
        Intrinsics.checkNotNullParameter(looper, "looper");
        return new ImHandler(looper);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final boolean LIZ(Activity activity) {
        String localClassName;
        if (activity == null || (localClassName = activity.getLocalClassName()) == null || !StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "ShareMergeShowActivity", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final void refreshBulletDebugInfo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BulletDebugApi bulletDebugApi = (BulletDebugApi) RipsDslKt.getRipsService(context, BulletDebugApi.class, RipsScene.ChatRoom);
        if (bulletDebugApi != null) {
            bulletDebugApi.refresh();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final String getImageFilePath(String str) {
        BinaryResource resource;
        FileBinaryResource fileBinaryResource;
        File file;
        if (str != null && str.length() != 0) {
            Uri uri = Uri.parse(str);
            ImFrescoHelper.LIZ.getClass();
            if (ImFrescoHelper.LJJIIJ(uri, false, false)) {
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
                if (ImFrescoHelper.LJJJJIZL()) {
                    imageRequestBuilderNewBuilderWithSource.setCustomCacheName("im_fresco_cache");
                    imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.CUSTOM);
                }
                ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                if (imageRequestBuild != null) {
                    CacheKey cacheKeyLJIJJ = ImFrescoHelper.LJIJJ(imageRequestBuild);
                    if (ImFrescoHelper.LJJJJIZL()) {
                        FileCache fileCache = ImagePipelineFactory.getInstance().getCustomImageFileCacheMap().get(imageRequestBuild.getCustomCacheName());
                        if (fileCache != null) {
                            resource = fileCache.getResource(cacheKeyLJIJJ);
                        } else {
                            return "";
                        }
                    } else {
                        resource = ImagePipelineFactory.getInstance().getMainFileCache().getResource(cacheKeyLJIJJ);
                    }
                    if (resource != null && (resource instanceof FileBinaryResource) && (fileBinaryResource = (FileBinaryResource) resource) != null && (file = fileBinaryResource.getFile()) != null) {
                        String absolutePath = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        return absolutePath;
                    }
                    return "";
                }
                return "";
            }
            return "";
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final Triple<Integer, Integer, String> LJIIJ(IMUser iMUser) {
        List<Long> roleIds;
        if (iMUser == null) {
            return null;
        }
        User userLIZIZ = C0FQE.LIZIZ();
        if (iMUser.getFollowStatus() == 2) {
            return null;
        }
        Lazy lazy = FansCreatorRedPacketRoleSetting.LIZ;
        long jLongValue = ((Number) lazy.getValue()).longValue();
        if (userLIZIZ != null && (roleIds = userLIZIZ.getRoleIds()) != null && roleIds.contains(Long.valueOf(jLongValue)) && iMUser.getFollowerStatus() == 1) {
            PlatformAbility.LIZIZ.getAwemeFund().LJJI();
            Integer numValueOf = Integer.valueOf(iMUser.getFollowStatus());
            String str = C1848800y6N.LIZ;
            return new Triple<>(2, numValueOf, C1848800y6N.LJFF(iMUser));
        }
        long jLongValue2 = ((Number) lazy.getValue()).longValue();
        List<Long> roleIds2 = iMUser.getRoleIds();
        if (roleIds2 == null || !roleIds2.contains(Long.valueOf(jLongValue2))) {
            return null;
        }
        if (iMUser.getFollowStatus() == 1) {
            PlatformAbility.LIZIZ.getAwemeFund().LJIJ();
            Integer numValueOf2 = Integer.valueOf(iMUser.getFollowStatus());
            String str2 = C1848800y6N.LIZ;
            return new Triple<>(1, numValueOf2, C1848800y6N.LJFF(iMUser));
        }
        if (iMUser.getFollowerStatus() == 1) {
            return null;
        }
        PlatformAbility.LIZIZ.getAwemeFund().LJIIJ();
        Integer numValueOf3 = Integer.valueOf(iMUser.getFollowStatus());
        String str3 = C1848800y6N.LIZ;
        return new Triple<>(3, numValueOf3, C1848800y6N.LJFF(iMUser));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final void LIZLLL(String str, final C1381580lwn c1381580lwn) {
        C1746320vR5.LIZJ().LIZIZ(str, new InterfaceC1746370vRA() { // from class: X.1Cs5
            @Override // X.InterfaceC1746370vRA
            public final void LIZIZ(double d) {
                InterfaceC2248071Cs6 interfaceC2248071Cs6 = c1381580lwn;
                if (interfaceC2248071Cs6 != null) {
                    interfaceC2248071Cs6.LIZ();
                }
            }

            @Override // X.InterfaceC1746370vRA
            public final void LIZJ(C558620Lon info) {
                Intrinsics.checkNotNullParameter(info, "info");
                InterfaceC2248071Cs6 interfaceC2248071Cs6 = c1381580lwn;
                if (interfaceC2248071Cs6 != null) {
                    interfaceC2248071Cs6.onFail();
                }
            }

            @Override // X.InterfaceC1746370vRA
            public final void onSuccess(String filePath, UrlModel urlModel) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                Intrinsics.checkNotNullParameter(urlModel, "urlModel");
                InterfaceC2248071Cs6 interfaceC2248071Cs6 = c1381580lwn;
                if (interfaceC2248071Cs6 != null) {
                    interfaceC2248071Cs6.onSuccess();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final void LJFF(UrlModel urlModel, Bitmap.Config config) {
        ImFrescoHelper.LJJIJIL(urlModel, config, false, false, true, "InteractiveEmojiPicture");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final ImHandler LJI(Looper looper, C503660JiL c503660JiL) {
        Intrinsics.checkNotNullParameter(looper, "looper");
        return new ImHandler(looper, c503660JiL, false);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final void LJ(byte[] rawData, String did, String secUid) {
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        Intrinsics.checkNotNullParameter(did, "did");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        if (!Intrinsics.areEqual(secUid, C568800MCl.LIZJ())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("secUids do not match. received: ");
            sb.append(secUid);
            sb.append(", current: ");
            sb.append(C568800MCl.LIZJ());
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        try {
            C0AAC c0aac = (C0AAC) GsonUtil.LJ(C0AAC.class, new String(rawData, Charsets.UTF_8));
            if (c0aac == null) {
                IMLog.i("data is null");
            } else if (c0aac.LIZ() == null) {
                IMLog.LIZJ("bizType is null");
            } else {
                if (!Intrinsics.areEqual(c0aac.LIZ(), "chat_block_guide")) {
                    return;
                }
                C1752970vbo.LIZ(c0aac.LIZIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.imb2", "hussyd", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final void LJIILIIL(String str, String oldUrl, InterfaceC2248051Cs4 resourceUrlCallback) {
        Observable<ResourceUrlResponse> newFileUrl;
        Intrinsics.checkNotNullParameter(oldUrl, "oldUrl");
        Intrinsics.checkNotNullParameter(resourceUrlCallback, "resourceUrlCallback");
        long jLIZ = ResourceUrlValidTimeSettings.LIZ();
        if (Intrinsics.areEqual(str, "audio")) {
            ResourceUrlApi.LIZ.getClass();
            newFileUrl = ResourceUrlApi.Companion.LIZ().getNewImageUrl(oldUrl, jLIZ);
        } else if (Intrinsics.areEqual(str, "image")) {
            ResourceUrlApi.LIZ.getClass();
            newFileUrl = ResourceUrlApi.Companion.LIZ().getNewFileUrl(oldUrl, jLIZ);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid resourceType: ");
            sb.append(str);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        newFileUrl.observeOn(AndroidSchedulers.mainThread()).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS172S1100000_48(resourceUrlCallback, oldUrl, 14), 35), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(resourceUrlCallback, 235), 35));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getValidResourceUrlWithExpired(), oldUrl = ");
        sb2.append(oldUrl);
        sb2.append(", validTimeSecond = ");
        sb2.append(jLIZ);
        IMLog.i(StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImUtilService
    public final void LJIIL(ImageView imageView, String str, String callerId, C904520ZTr c904520ZTr) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        C555440Ljf c555440Ljf = new C555440Ljf(imageView);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LIZLLL = str;
        frescoLoadParams.setFrescoDisplayListener(c904520ZTr);
        c555440Ljf.LIZ(callerId);
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
    }
}

package com.ss.android.ugc.aweme.emoji.smallemoji.online;

import X.C1739920vGl;
import X.C1741500vJJ;
import X.C1743040vLn;
import X.C1743060vLp;
import X.C1743080vLr;
import X.C1883590z0U;
import X.C1994007kl;
import Y.ACallableS19S1100000_34;
import Y.AContinuationS69S1200000_34;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.google.common.collect.HashBiMap;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.experiment.LocalEmojiLoadOptSetting;
import com.ss.android.ugc.aweme.emoji.experiment.OnLineEmojiLoadOptSetting;
import com.ss.android.ugc.aweme.emoji.experiment.SmallEmojiRefreshFreqControlSetting;
import com.ss.android.ugc.aweme.emoji.experiment.SmallEmojiRefreshOptExperiment;
import com.ss.android.ugc.aweme.emoji.experiment.SmallEmojiUpdateSetting;
import com.ss.android.ugc.aweme.emoji.experiment.SmallEmojiUpdateTimeSetting;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.OnlineSmallEmojiResManager;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.model.OnlineSmallEmojiRes;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.model.OnlineSmallEmojiResInfo;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.model.OnlineSmallEmojiResponse;
import com.ss.android.ugc.aweme.emoji.systememoji.SystemEmojiResManager;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes29.dex */
public final class OnlineSmallEmojiResManager {
    public static final OnlineSmallEmojiResManager LJIILIIL = new OnlineSmallEmojiResManager();
    public C1743080vLr LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(204));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(203));
    public final HashBiMap<String, String> LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public C1743040vLn LJI;
    public final MutableStateFlow<Integer> LJII;
    public volatile String LJIIIIZZ;
    public volatile int LJIIIZ;
    public volatile boolean LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;

    public final boolean LJFF() {
        return ((Boolean) this.LJIIJJI.getValue()).booleanValue();
    }

    public final LinkedHashMap<String, String> LJI() {
        return (LinkedHashMap) this.LJ.getValue();
    }

    public final boolean LJIIIIZZ() {
        if (this.LJIIIZ == 2) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnlineEmojiResManager not enabled: ");
        sb.append(this.LJIIIZ);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        return false;
    }

    public OnlineSmallEmojiResManager() {
        HashBiMap<String, String> hashBiMapCreate = HashBiMap.create(256);
        Intrinsics.checkNotNullExpressionValue(hashBiMapCreate, "create(...)");
        this.LIZLLL = hashBiMapCreate;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(206));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(205));
        this.LJII = StateFlowKt.MutableStateFlow(0);
        this.LJIIIIZZ = "";
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(74));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(75));
        LJIIJ();
    }

    public final void LIZ() {
        String string = C1739920vGl.LIZ().LIZ.getString("key_loaded_system_small_emoji_md5", "");
        LIZLLL();
        Intrinsics.checkNotNull(string);
        C1741500vJJ c1741500vJJ = new C1741500vJJ();
        if (string.length() == 0) {
            EmojiBusinessMobHelper.LJJII(Integer.valueOf(this.LJIIIZ), "init", "last_loaded_md5_null", null);
            IMLog.i("OnlineEmojiResManager loadResourceInfo lastLoadedSystemEmojiMd5 empty， ");
        } else {
            Task.callInBackground(new ACallableS19S1100000_34(c1741500vJJ, string, 13)).continueWith(new AContinuationS69S1200000_34(c1741500vJJ, string, this, 2));
        }
    }

    public final void LIZLLL() {
        ((LinkedHashMap) this.LIZIZ.getValue()).clear();
        if (((Boolean) this.LJIIL.getValue()).booleanValue()) {
            ((LinkedHashMap) this.LIZJ.getValue()).clear();
        }
        LJI().clear();
        ((LinkedHashMap) this.LJFF.getValue()).clear();
        this.LIZLLL.clear();
        if (LJFF()) {
            SystemEmojiResManager.LJ.LIZ().clear();
        }
    }

    public final void LJIIJ() {
        C1741500vJJ c1741500vJJ = new C1741500vJJ();
        String string = C1739920vGl.LIZ().LIZIZ.getString("key_small_emoji_md5", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadResourceInfo: ");
        sb.append(string);
        IMLog.i(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(string);
        if (string.length() == 0) {
            IMLog.i("OnlineEmojiResManager preloadResourceInfo lastCacheMd5 empty");
            EmojiBusinessMobHelper.LJJII(Integer.valueOf(this.LJIIIZ), "init", "last_md5_null", null);
            return;
        }
        this.LJIIIIZZ = string;
        LJIILJJIL(1);
        if (LocalEmojiLoadOptSetting.LIZIZ) {
            LIZLLL();
        }
        Task.callInBackground(new ACallableS19S1100000_34(c1741500vJJ, string, 2)).continueWith(new AContinuationS69S1200000_34(c1741500vJJ, string, this, 1));
    }

    public final Bitmap LJIIIZ(String str) {
        C1743040vLn c1743040vLn;
        if (!LJIIIIZZ() || (c1743040vLn = this.LJI) == null) {
            return null;
        }
        return C1743040vLn.LIZIZ(c1743040vLn, LJIIJJI(str), str, 2);
    }

    public final void LJIILJJIL(int i) {
        if (this.LJIIIZ == i) {
            return;
        }
        this.LJIIIZ = i;
        this.LJII.setValue(Integer.valueOf(i));
    }

    public static C1743080vLr LJ(OnlineSmallEmojiResInfo onlineSmallEmojiResInfo) {
        C1743080vLr c1743080vLr = new C1743080vLr();
        String picFileDirPath = onlineSmallEmojiResInfo.getPicFileDirPath();
        Intrinsics.checkNotNullParameter(picFileDirPath, "<set-?>");
        c1743080vLr.LIZIZ = picFileDirPath;
        String md5 = onlineSmallEmojiResInfo.getMd5();
        Intrinsics.checkNotNullParameter(md5, "<set-?>");
        c1743080vLr.LIZ = md5;
        Intrinsics.checkNotNullParameter(onlineSmallEmojiResInfo.getResDirPath(), "<set-?>");
        c1743080vLr.LIZJ = onlineSmallEmojiResInfo.getMiniCover();
        return c1743080vLr;
    }

    public final String LJII(String str) {
        String str2;
        C1743080vLr c1743080vLr = this.LIZ;
        if (c1743080vLr != null) {
            str2 = c1743080vLr.LIZIZ;
        } else {
            str2 = "";
        }
        if (str2.length() == 0) {
            IMLog.LIZJ("pic dir path error");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(str2);
        sb.append(File.separator);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final String LJIIJJI(String str) {
        if (!LJIIIIZZ()) {
            EmojiBusinessMobHelper.LJJII(Integer.valueOf(this.LJIIIZ), "runtime", "mapResource1", str);
            return null;
        }
        String str2 = (String) ((LinkedHashMap) this.LIZIZ.getValue()).get(str);
        if (str2 == null) {
            return null;
        }
        return str2;
    }

    public final void LIZJ(OnlineSmallEmojiRes onlineSmallEmojiRes) {
        C1743060vLp c1743060vLp = C1743060vLp.LIZ;
        if (OnLineEmojiLoadOptSetting.LIZIZ) {
            String md5 = onlineSmallEmojiRes.getMd5();
            Intrinsics.checkNotNull(md5);
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(md5);
            String string = C1739920vGl.LIZ().LIZ.getString("key_loaded_system_small_emoji_md5", "");
            Intrinsics.checkNotNull(string);
            if (string.length() > 0) {
                arrayListArrayListOf.add(string);
            }
            int i = this.LJIIIZ;
            if ((i == 1 || i == 2) && this.LJIIIIZZ.length() > 0) {
                arrayListArrayListOf.add(this.LJIIIIZZ);
            }
            String[] strArr = (String[]) arrayListArrayListOf.toArray(new String[0]);
            c1743060vLp.LIZ((String[]) Arrays.copyOf(strArr, strArr.length));
            return;
        }
        int i2 = this.LJIIIZ;
        if ((i2 == 1 || i2 == 2) && this.LJIIIIZZ.length() > 0) {
            String md52 = onlineSmallEmojiRes.getMd5();
            Intrinsics.checkNotNull(md52);
            c1743060vLp.LIZ(this.LJIIIIZZ, md52);
        } else {
            String md53 = onlineSmallEmojiRes.getMd5();
            Intrinsics.checkNotNull(md53);
            c1743060vLp.LIZ(md53);
        }
    }

    public final void LJIILIIL(BDNetworkTagContextProviderAdapter provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (this.LJIIJ) {
            return;
        }
        if (((Boolean) SmallEmojiRefreshFreqControlSetting.LIZ.getValue()).booleanValue()) {
            if (System.currentTimeMillis() - C1739920vGl.LIZ().LIZ.getLong("key_last_request_system_emoji_time", 0L) < ((Number) SmallEmojiUpdateTimeSetting.LIZ.getValue()).intValue() * 1000) {
                IMLog.i("refreshEmoji too frequent");
                IMLog.i("frequency limit! refreshEmoji can not send request!");
                return;
            }
        } else if (((Boolean) SmallEmojiRefreshOptExperiment.LIZ.getValue()).booleanValue()) {
            String strLIZ = ((C1994007kl) SmallEmojiUpdateSetting.LIZIZ.getValue()).LIZ();
            String string = C1739920vGl.LIZ().LIZ.getString("key_loaded_system_small_emoji_md5", "");
            if (IMExtensionsKt.isNonNullOrEmpty(strLIZ) && IMExtensionsKt.isNonNullOrEmpty(string) && StringsKt__StringsJVMKt.equals$default(strLIZ, string, false, 2, null)) {
                C1743060vLp c1743060vLp = C1743060vLp.LIZ;
                Intrinsics.checkNotNull(string);
                if (!C1743060vLp.LIZJ(string)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("md5: ");
                    sb.append(string);
                    sb.append(" is same and not expired, not request, return");
                    IMLog.i(StringBuilderCache.release(sb));
                    return;
                }
            }
        }
        this.LJIIJ = true;
        C1739920vGl.LIZ().LIZIZ.edit().putLong("refresh_online_emoji_time", System.currentTimeMillis()).commit();
        IMLog iMLog = IMLog.LIZ;
        LJIIL(provider, 0);
    }

    public final void LJIIL(final IBDNetworkTagContextProvider iBDNetworkTagContextProvider, final int i) throws Throwable {
        if (i >= 2) {
            return;
        }
        Single.fromObservable(EmojiApiUtil.LIZ.getSmallEmojiResources((String) BDNetworkTagManager.getInstance().buildBDNetworkTag(iBDNetworkTagContextProvider).second)).subscribeOn(Schedulers.io()).subscribe(new SingleObserver<OnlineSmallEmojiResponse>() { // from class: X.0vLm
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refreshEmoji failed, e = ");
                sb.append(e);
                IMLog.i(StringBuilderCache.release(sb));
                CrashlyticsWrapper.logException(e);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(OnlineSmallEmojiResponse onlineSmallEmojiResponse) {
                OnlineSmallEmojiResponse response = onlineSmallEmojiResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.LJJLIIIJLJLI() == 1) {
                    C1739920vGl.LIZ().LIZIZ.edit().putString("key_small_emoji_md5", "").commit();
                    C1739920vGl.LIZ().LIZIZ.edit().putInt("key_small_emoji_resource_id", 0).commit();
                    CrashlyticsWrapper.log("OnlineEmojiResManager refreshEmoji fallback");
                    return;
                }
                final OnlineSmallEmojiRes onlineSmallEmojiResLJJLIIIJLLLLLLLZ = response.LJJLIIIJLLLLLLLZ();
                if (onlineSmallEmojiResLJJLIIIJLLLLLLLZ != null && !TextUtils.isEmpty(onlineSmallEmojiResLJJLIIIJLLLLLLLZ.getMd5()) && !TextUtils.isEmpty(onlineSmallEmojiResLJJLIIIJLLLLLLLZ.getResourceUrl())) {
                    final OnlineSmallEmojiResManager onlineSmallEmojiResManager = this.a;
                    if (Intrinsics.areEqual(onlineSmallEmojiResLJJLIIIJLLLLLLLZ.getMd5(), C1739920vGl.LIZ().LIZIZ.getString("key_small_emoji_md5", ""))) {
                        C1743060vLp c1743060vLp = C1743060vLp.LIZ;
                        String md5 = onlineSmallEmojiResLJJLIIIJLLLLLLLZ.getMd5();
                        Intrinsics.checkNotNull(md5);
                        if (!C1743060vLp.LIZJ(md5)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("refreshEmoji cache not expired: ");
                            sb.append(onlineSmallEmojiResLJJLIIIJLLLLLLLZ.getMd5());
                            IMLog.i(StringBuilderCache.release(sb));
                            C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
                            c1739920vGlLIZ.LIZIZ.edit().putInt("key_small_emoji_resource_id", onlineSmallEmojiResLJJLIIIJLLLLLLLZ.getId()).commit();
                            onlineSmallEmojiResManager.LIZJ(onlineSmallEmojiResLJJLIIIJLLLLLLLZ);
                            return;
                        }
                    }
                    onlineSmallEmojiResManager.getClass();
                    AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.0vM4
                        /* JADX WARN: Removed duplicated region for block: B:13:0x0076  */
                        /* JADX WARN: Removed duplicated region for block: B:79:0x021f  */
                        /* JADX WARN: Removed duplicated region for block: B:83:0x0268  */
                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo r19) throws java.security.NoSuchAlgorithmException, java.io.IOException {
                            /*
                                Method dump skipped, instructions count: 620
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1743210vM4.onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                            Integer numValueOf;
                            super.onFailed(downloadInfo, baseException);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("OnlineEmojiResManager download failed: ");
                            String message = null;
                            if (baseException != null) {
                                numValueOf = Integer.valueOf(baseException.getErrorCode());
                            } else {
                                numValueOf = null;
                            }
                            sb2.append(numValueOf);
                            sb2.append(", ");
                            if (baseException != null) {
                                message = baseException.getMessage();
                            }
                            sb2.append(message);
                            IMLog.i(StringBuilderCache.release(sb2));
                        }
                    };
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    C19586211dJ c19586211dJWith = platformAbility.getDownload().with(onlineSmallEmojiResLJJLIIIJLLLLLLLZ.getResourceUrl());
                    c19586211dJWith.LIZIZ.retryCount(3);
                    C1743060vLp c1743060vLp2 = C1743060vLp.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C1743060vLp.LIZIZ);
                    sb2.append("tmp/");
                    c19586211dJWith.LIZIZ.savePath(StringBuilderCache.release(sb2));
                    String md52 = onlineSmallEmojiResLJJLIIIJLLLLLLLZ.getMd5();
                    Intrinsics.checkNotNull(md52);
                    Intrinsics.checkNotNullParameter(md52, "md5");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(md52);
                    sb3.append(".zip");
                    c19586211dJWith.LIZIZ.name(StringBuilderCache.release(sb3));
                    c19586211dJWith.LIZIZ.subThreadListener(absDownloadListener);
                    c19586211dJWith.LIZIZ.autoRemoveListener(platformAbility.getDownload().LIZJ());
                    c19586211dJWith.LIZIZ.monitorScene("emoji_online_small_from_im");
                    c19586211dJWith.LJIILLIIL();
                    return;
                }
                final OnlineSmallEmojiResManager onlineSmallEmojiResManager2 = this.a;
                final IBDNetworkTagContextProvider iBDNetworkTagContextProvider2 = iBDNetworkTagContextProvider;
                final int i2 = i;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("OnlineEmojiResManager refreshEmoji fail: ");
                sb4.append(response);
                CrashlyticsWrapper.log(StringBuilderCache.release(sb4));
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "OnlineSmallEmojiResManager$realSendRefreshEmojiRequest$1_onSuccess");
                transmitHandler.postDelayed(new Runnable() { // from class: X.0vLq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        onlineSmallEmojiResManager2.LJIIL(iBDNetworkTagContextProvider2, i2 + 1);
                    }
                }, 5000L);
            }
        });
    }

    public final void LIZIZ(RemoteImageView view, BaseEmoji emoji, final BaseControllerListener<ImageInfo> baseControllerListener, final Function2<? super Integer, ? super Integer, Unit> function2) {
        Bitmap bitmapLIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        if (!LJIIIIZZ()) {
            return;
        }
        C1743040vLn c1743040vLn = this.LJI;
        if (c1743040vLn != null && (bitmapLIZIZ = C1743040vLn.LIZIZ(c1743040vLn, LJIIJJI(emoji.getText()), null, 4)) != null) {
            if (function2 != null) {
                function2.invoke(Integer.valueOf(bitmapLIZIZ.getWidth()), Integer.valueOf(bitmapLIZIZ.getHeight()));
            }
            view.setImageDrawable(new BitmapDrawable(view.getContext().getResources(), bitmapLIZIZ));
            return;
        }
        LoadParams.Builder builder = new LoadParams.Builder(view);
        builder.LIZIZ.LIZJ = emoji.getLocalFilePath();
        builder.LIZIZ.LJIIIZ = Integer.valueOf(R.drawable.im_ic_img_signin_defaultavatar);
        if (function2 != null) {
            baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.0hlP
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onRelease(String str) {
                    super.onRelease(str);
                    BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                    if (baseControllerListener2 != null) {
                        baseControllerListener2.onRelease(str);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener
                public final void onControllerStart(ImageRequest imageRequest, long j) {
                    super.onControllerStart(imageRequest, j);
                    BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                    if (baseControllerListener2 != null) {
                        baseControllerListener2.onControllerStart(imageRequest, j);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    super.onFailure(str, th);
                    BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                    if (baseControllerListener2 != null) {
                        baseControllerListener2.onFailure(str, th);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onIntermediateImageFailed(String str, Throwable th) {
                    super.onIntermediateImageFailed(str, th);
                    BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                    if (baseControllerListener2 != null) {
                        baseControllerListener2.onIntermediateImageFailed(str, th);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onIntermediateImageSet(String str, Object obj) {
                    super.onIntermediateImageSet(str, obj);
                    BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                    if (baseControllerListener2 != null) {
                        baseControllerListener2.onIntermediateImageSet(str, obj);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onSubmit(String str, Object obj) {
                    super.onSubmit(str, obj);
                    BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                    if (baseControllerListener2 != null) {
                        baseControllerListener2.onSubmit(str, obj);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener
                public final void onRelease(String str, ImageRequest imageRequest) {
                    super.onRelease(str, imageRequest);
                    BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                    if (baseControllerListener2 != null) {
                        baseControllerListener2.onRelease(str, imageRequest);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener
                public final void onFailure(String str, ImageRequest imageRequest, Throwable th) {
                    super.onFailure(str, imageRequest, th);
                    BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                    if (baseControllerListener2 != null) {
                        baseControllerListener2.onFailure(str, imageRequest, th);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener
                public final void onIntermediateImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                    super.onIntermediateImageSet(str, imageInfo, animatable);
                    BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                    if (baseControllerListener2 != null) {
                        baseControllerListener2.onIntermediateImageSet(str, imageInfo, animatable);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    int width;
                    ImageInfo imageInfo = (ImageInfo) obj;
                    super.onFinalImageSet(str, imageInfo, animatable);
                    Function2<Integer, Integer, Unit> function22 = function2;
                    if (function22 != null) {
                        int height = 0;
                        if (imageInfo != null) {
                            width = imageInfo.getWidth();
                        } else {
                            width = 0;
                        }
                        Integer numValueOf = Integer.valueOf(width);
                        if (imageInfo != null) {
                            height = imageInfo.getHeight();
                        }
                        function22.invoke(numValueOf, Integer.valueOf(height));
                    }
                    BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                    if (baseControllerListener2 != null) {
                        baseControllerListener2.onFinalImageSet(str, imageInfo, animatable);
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener
                public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable, ImageRequest imageRequest, Map map) {
                    super.onFinalImageSet(str, imageInfo, animatable, imageRequest, map);
                    BaseControllerListener<ImageInfo> baseControllerListener2 = baseControllerListener;
                    if (baseControllerListener2 != null) {
                        baseControllerListener2.onFinalImageSet(str, imageInfo, animatable, imageRequest, map);
                    }
                }
            };
        }
        builder.LIZIZ.LJIIL = baseControllerListener;
        C1883590z0U.LIZIZ(builder.LIZ());
    }
}

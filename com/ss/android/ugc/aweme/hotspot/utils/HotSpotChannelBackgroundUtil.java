package com.ss.android.ugc.aweme.hotspot.utils;

import X.C552720LfH;
import X.C552730LfI;
import X.C552740LfJ;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelBackgroundAB;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil;
import java.io.File;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes6.dex */
public final class HotSpotChannelBackgroundUtil {
    public static C552720LfH LIZIZ;
    public static boolean LIZJ;
    public static final Keva LIZ = Keva.getRepo("hotspot_channel_background");
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(141));

    public static void LIZ() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new HotSpotChannelBackgroundUtil$clearCache$1(null), 2, null);
    }

    public static C552720LfH LIZLLL() {
        C552720LfH c552720LfH = new C552720LfH(false, "", "");
        Keva keva = LIZ;
        c552720LfH.LJI(keva.getString("url", ""));
        c552720LfH.LJFF(keva.getString("fe_config", ""));
        C552720LfH c552720LfH2 = (C552720LfH) HotSpotChannelBackgroundAB.LIZJ.getValue();
        if (c552720LfH2 == null) {
            return null;
        }
        if (c552720LfH.LJ(c552720LfH2)) {
            if (c552720LfH2.LIZLLL()) {
                ALog.i("HotSpotChannelBGUtil", "getHotSpotChannelBackgroundConfig 新旧配置相同，未下过配置，使用线上兜底");
                return null;
            }
            if (TextUtils.isEmpty(c552720LfH2.LIZJ())) {
                ALog.i("HotSpotChannelBGUtil", "getHotSpotChannelBackgroundConfig  新旧配置相同，url为空，fe config不为空");
                return c552720LfH2;
            }
            if (LJ(c552720LfH2.LIZJ())) {
                ALog.i("HotSpotChannelBGUtil", "getHotSpotChannelBackgroundConfig  新旧配置相同，上次使用过，图片依旧存在，直接使用");
                LJFF(false, true);
                return c552720LfH2;
            }
            ALog.i("HotSpotChannelBGUtil", "getHotSpotChannelBackgroundConfig  新旧配置相同，上次使用过，图片不存在，需要重新下载");
            LJFF(true, true);
            LIZIZ(c552720LfH2.LIZJ(), c552720LfH2.LIZIZ());
            return null;
        }
        if (!Intrinsics.areEqual(c552720LfH.LIZJ(), c552720LfH2.LIZJ())) {
            if (c552720LfH2.LIZLLL()) {
                ALog.i("HotSpotChannelBGUtil", "getHotSpotChannelBackgroundConfig 下发的url和fe config配置都为空，清理历史图片，使用线上");
                LIZ();
                return null;
            }
            if (TextUtils.isEmpty(c552720LfH2.LIZJ())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getHotSpotChannelBackgroundConfig 下发的url为空，fe config不为空, ");
                sb.append(c552720LfH2.LIZIZ());
                ALog.i("HotSpotChannelBGUtil", StringBuilderCache.release(sb));
                String strLIZIZ = c552720LfH2.LIZIZ();
                if (strLIZIZ != null && strLIZIZ.equals(c552720LfH.LIZIZ())) {
                    return c552720LfH2;
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new HotSpotChannelBackgroundUtil$getHotSpotChannelBackgroundConfig$1(c552720LfH2, c552720LfH, null), 2, null);
                return c552720LfH2;
            }
            if (!LJ(c552720LfH2.LIZJ())) {
                ALog.i("HotSpotChannelBGUtil", "getHotSpotChannelBackgroundConfig 下发的url不为空，图片缓存不存在，需要重新下载");
                LIZIZ(c552720LfH2.LIZJ(), c552720LfH2.LIZIZ());
                LJFF(true, false);
                return c552720LfH;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getHotSpotChannelBackgroundConfig 下发的url不为空，图片缓存存在，使用线上最新配置 ");
            sb2.append(c552720LfH2);
            ALog.i("HotSpotChannelBGUtil", StringBuilderCache.release(sb2));
            String strLIZIZ2 = c552720LfH2.LIZIZ();
            if (strLIZIZ2 == null || !strLIZIZ2.equals(c552720LfH.LIZIZ())) {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new HotSpotChannelBackgroundUtil$getHotSpotChannelBackgroundConfig$2(c552720LfH2, null), 2, null);
            }
            LJFF(false, true);
            return c552720LfH2;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getHotSpotChannelBackgroundConfig 图片没有变化，前端配置变了，使用最新配置");
        sb3.append(c552720LfH2);
        ALog.i("HotSpotChannelBGUtil", StringBuilderCache.release(sb3));
        if (!TextUtils.isEmpty(c552720LfH2.LIZJ())) {
            if (!LJ(c552720LfH2.LIZJ())) {
                LJFF(true, true);
                LIZIZ(c552720LfH2.LIZJ(), c552720LfH2.LIZIZ());
                return null;
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new HotSpotChannelBackgroundUtil$getHotSpotChannelBackgroundConfig$3(c552720LfH2, null), 2, null);
            return c552720LfH2;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new HotSpotChannelBackgroundUtil$getHotSpotChannelBackgroundConfig$4(c552720LfH2, null), 2, null);
        return c552720LfH2;
    }

    public static boolean LJ(String str) {
        if (str != null) {
            if (Lighten.LIZ().LJIIIIZZ(Uri.parse(str))) {
                return true;
            }
            return Lighten.LIZ().LJI(Uri.parse(str), "hotspot_image_cache");
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Drawable LIZJ(Context context) {
        boolean z;
        int[] iArr;
        boolean z2;
        int i;
        int i2;
        boolean z3;
        int i3;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LIZJ) {
            LIZIZ = LIZLLL();
            LIZJ = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBackgroundDrawable: initConfig ");
            sb.append(LIZIZ);
            ALog.i("HotSpotChannelBGUtil", StringBuilderCache.release(sb));
        }
        C552720LfH c552720LfH = LIZIZ;
        if (c552720LfH == null) {
            ALog.i("HotSpotChannelBGUtil", "未下发配置过新的颜色，用兜底");
            return context.getResources().getDrawable(R.drawable.__res_0x7f0824da);
        }
        String strLIZJ = c552720LfH.LIZJ();
        if (strLIZJ != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ALog.d("HotSpotChannelBGUtil", "getCacheDrawable");
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZJ);
            lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
            lightenImageRequestBuilderLoad.callerId("hotspot_channel_background");
            if (Lighten.LIZ().LJI(Uri.parse(strLIZJ), "hotspot_image_cache")) {
                lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
                lightenImageRequestBuilderLoad.LJJJJI = "hotspot_image_cache";
            }
            File fileLJII = Lighten.LIZ().LJII(Uri.parse(strLIZJ));
            if (fileLJII != null && fileLJII.exists()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                fileLJII = Lighten.LIZ().LIZIZ(Uri.parse(strLIZJ), "hotspot_image_cache");
            }
            int[] iArr2 = null;
            if (fileLJII != null) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(fileLJII.getPath(), options);
                iArr = new int[]{options.outWidth, options.outHeight};
            } else {
                iArr = null;
            }
            int[] screenSize = ScreenUtils.getScreenSize();
            if (iArr != null && iArr.length == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (screenSize != null && screenSize.length == 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3 && (i3 = iArr[0]) > 0 && iArr[1] > 0 && screenSize[0] > 0 && screenSize[1] > 0) {
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((int) ((((Number) LIZLLL.getValue()).floatValue() / screenSize[0]) * i3), iArr[1]);
                    iArr2 = iCoerceAtMost > 0 ? new int[]{i3, iCoerceAtMost} : iArr;
                }
            }
            if (iArr2 != null) {
                i = iArr2[1];
            } else {
                i = 0;
            }
            if (iArr2 != null) {
                i2 = iArr2[0];
            } else {
                i2 = 0;
            }
            if (i > 0 && i2 > 0) {
                C552740LfJ c552740LfJ = new C552740LfJ();
                c552740LfJ.LIZ = new Rect(0, 0, i2, i);
                lightenImageRequestBuilderLoad.LJJJJLI = new C552730LfI(c552740LfJ);
                lightenImageRequestBuilderLoad.resize(i, i2);
                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0LfK
                    @Override // com.bytedance.lighten.core.listener.DummyImageLoadListener, com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCanceled() {
                        super.onCanceled();
                        ALog.e("HotSpotChannelBGUtil", "getCacheDrawable onCanceled");
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("is_miss_cache", Boolean.TRUE);
                        eventMapBuilderNewBuilder.appendParam("miss_cache_reason", 9);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_channel_background_cache", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil", "com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil$getCacheDrawable$1$1", "onCanceled", "()V", "0");
                        countDownLatch.countDown();
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        ALog.e("HotSpotChannelBGUtil", "getCacheDrawable onFailed " + th);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("is_miss_cache", Boolean.TRUE);
                        eventMapBuilderNewBuilder.appendParam("miss_cache_reason", 8);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_channel_background_cache", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil", "com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil$getCacheDrawable$1$1", "onFailed", "(Ljava/lang/Throwable;)V", "0");
                        countDownLatch.countDown();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        T bitmapDrawable;
                        Ref.ObjectRef<Drawable> objectRef2 = objectRef;
                        if (bitmap != null) {
                            bitmapDrawable = new BitmapDrawable(AppContextManager.INSTANCE.getApplicationContext().getResources(), bitmap);
                        } else {
                            bitmapDrawable = 0;
                        }
                        objectRef2.element = bitmapDrawable;
                        if (objectRef.element == null) {
                            ALog.e("HotSpotChannelBGUtil", "onCompleted result is null");
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("is_miss_cache", Boolean.TRUE);
                            eventMapBuilderNewBuilder.appendParam("miss_cache_reason", 7);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_channel_background_cache", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil", "com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil$getCacheDrawable$1$1", "onCompleted", "(Landroid/graphics/Bitmap;)V", "0");
                        }
                        countDownLatch.countDown();
                    }
                });
                try {
                    countDownLatch.await(5L, TimeUnit.SECONDS);
                    ALog.d("HotSpotChannelBGUtil", "getCacheDrawable await finish");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.ut.hot20", "gcadra1", "java/lang/Throwable", ProfileManager.VERSION);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("is_miss_cache", Boolean.TRUE);
                    eventMapBuilderNewBuilder.appendParam("miss_cache_reason", 10);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_channel_background_cache", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil", "com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil", "getCacheDrawable", "(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;", "0");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getCacheDrawable await error ");
                    sb2.append(th);
                    ALog.e("HotSpotChannelBGUtil", StringBuilderCache.release(sb2));
                }
            } else {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("is_miss_cache", Boolean.TRUE);
                eventMapBuilderNewBuilder2.appendParam("miss_cache_reason", 11);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_channel_background_cache", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil", "com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil", "getCacheDrawable", "(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;", "0");
                ALog.e("HotSpotChannelBGUtil", "getCacheDrawable cropSize is null");
            }
            Drawable drawable = (Drawable) objectRef.element;
            if (drawable != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("hotSpotChannelBackgroundConfig getCacheDrawable: ");
                sb3.append(strLIZJ);
                ALog.i("HotSpotChannelBGUtil", StringBuilderCache.release(sb3));
                return drawable;
            }
            ALog.e("HotSpotChannelBGUtil", "hotSpotChannelBackgroundConfig getCacheDrawable: null");
        }
        ALog.i("HotSpotChannelBGUtil", "getBackgroundDrawable : 未使用cache，最终兜底");
        return context.getResources().getDrawable(R.drawable.__res_0x7f0824da);
    }

    public static void LIZIZ(final String str, final String str2) {
        if (str != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
            lightenImageRequestBuilderLoad.callerId("hotspot_channel_background");
            lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
            lightenImageRequestBuilderLoad.LJJJJI = "hotspot_image_cache";
            lightenImageRequestBuilderLoad.LJJJLIIL = true;
            lightenImageRequestBuilderLoad.download(new ImageDownloadListener() { // from class: X.0LfG
                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onCanceled() {
                    ALog.i("HotSpotChannelBGUtil", "downloadPic onCanceled");
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onCompleted(File file) {
                    String path;
                    Keva keva = HotSpotChannelBackgroundUtil.LIZ;
                    String str3 = str;
                    String str4 = str2;
                    if (str3 != null) {
                        HotSpotChannelBackgroundUtil.LIZ.storeString("url", str3);
                    }
                    if (str4 != null) {
                        HotSpotChannelBackgroundUtil.LIZ.storeString("fe_config", str4);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadPic onCompleted ");
                    if (file != null) {
                        path = file.getPath();
                    } else {
                        path = null;
                    }
                    sb.append(path);
                    ALog.i("HotSpotChannelBGUtil", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
                public final void onFailed(Throwable th) {
                    ALog.e("HotSpotChannelBGUtil", "downloadPic onFailed " + th);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("download_error", 1);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_channel_background_cache", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil", "com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil$downloadPic$1$1", "onFailed", "(Ljava/lang/Throwable;)V", "0");
                }
            });
        }
    }

    public static void LJFF(boolean z, boolean z2) {
        int i;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_miss_cache", Boolean.valueOf(z));
        if (z) {
            if (z2) {
                i = 5;
            } else {
                i = 6;
            }
            eventMapBuilderNewBuilder.appendParam("miss_cache_reason", i);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_channel_background_cache", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil", "com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil", "mobCacheResult", "(ZZ)V", "0");
    }
}

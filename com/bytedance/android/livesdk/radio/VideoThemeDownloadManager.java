package com.bytedance.android.livesdk.radio;

import X.C0QAP;
import X.C0QBH;
import X.C1621630sBy;
import X.InterfaceC670120QAd;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.radio.VideoThemeDownloadManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class VideoThemeDownloadManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(208));
    public static final HashMap<String, C0QAP> LIZIZ = new HashMap<>();

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) LIZ.getValue());
        String str = File.separator;
        sb.append(str);
        sb.append("theme");
        sb.append(str);
        sb.append(UGCMonitor.TYPE_VIDEO);
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
        return strRelease;
    }

    public static String LIZJ(String videoUrl) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ());
        sb.append(String.valueOf(videoUrl.hashCode()));
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZLLL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new File(LIZJ(id)).exists();
    }

    public static void LJ(String id, InterfaceC670120QAd downloadStateListener) {
        C0QAP c0qap;
        ArrayList<WeakReference<InterfaceC670120QAd>> arrayList;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(downloadStateListener, "downloadStateListener");
        HashMap<String, C0QAP> map = LIZIZ;
        if (map.containsKey(id) && (c0qap = map.get(id)) != null && (arrayList = c0qap.LIZIZ) != null) {
            arrayList.add(new WeakReference<>(downloadStateListener));
        }
    }

    public static void LIZ(final String str, final String str2, C0QBH c0qbh) {
        ArrayList<WeakReference<InterfaceC670120QAd>> arrayList;
        if (str2 != null && str2.length() != 0) {
            HashMap<String, C0QAP> map = LIZIZ;
            if (!map.containsKey(str2) && !LIZLLL(str2) && str != null && str.length() != 0) {
                map.put(str2, new C0QAP(str, str2, new ArrayList()));
                C0QAP c0qap = map.get(str2);
                if (c0qap != null && (arrayList = c0qap.LIZIZ) != null) {
                    arrayList.add(new WeakReference<>(c0qbh));
                }
                DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
                downloadTaskWith.url(str);
                downloadTaskWith.name(String.valueOf(str2.hashCode()));
                downloadTaskWith.savePath(LIZIZ());
                downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0QAM
                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) {
                        super.onSuccessed(downloadInfo);
                        if (downloadInfo != null && downloadInfo.getUrl() != null) {
                            String str3 = str2;
                            HashMap<String, C0QAP> map2 = VideoThemeDownloadManager.LIZIZ;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<String, C0QAP> entry : map2.entrySet()) {
                                if (Intrinsics.areEqual(entry.getKey(), str3)) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            VideoThemeDownloadManager.LIZIZ.remove(str3);
                            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                Iterator<WeakReference<InterfaceC670120QAd>> it = ((C0QAP) entry2.getValue()).LIZIZ.iterator();
                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                while (it.hasNext()) {
                                    WeakReference<InterfaceC670120QAd> next = it.next();
                                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                    InterfaceC670120QAd interfaceC670120QAd = next.get();
                                    if (interfaceC670120QAd != null) {
                                        Lazy lazy = VideoThemeDownloadManager.LIZ;
                                        interfaceC670120QAd.LIZIZ(VideoThemeDownloadManager.LIZJ(((C0QAP) entry2.getValue()).LIZ));
                                    }
                                }
                            }
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                        String message;
                        super.onFailed(downloadInfo, baseException);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("download theme video error:");
                        sb.append(str);
                        sb.append("  ");
                        if (baseException != null) {
                            message = baseException.getMessage();
                        } else {
                            message = null;
                        }
                        sb.append(message);
                        ALogger.e("VoiceLiveTheme", StringBuilderCache.release(sb));
                        if (downloadInfo != null && downloadInfo.getUrl() != null) {
                            String str3 = str2;
                            HashMap<String, C0QAP> map2 = VideoThemeDownloadManager.LIZIZ;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry<String, C0QAP> entry : map2.entrySet()) {
                                if (Intrinsics.areEqual(entry.getKey(), str3)) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            VideoThemeDownloadManager.LIZIZ.remove(str3);
                            Iterator it = linkedHashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                Iterator<WeakReference<InterfaceC670120QAd>> it2 = ((C0QAP) ((Map.Entry) it.next()).getValue()).LIZIZ.iterator();
                                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                while (it2.hasNext()) {
                                    WeakReference<InterfaceC670120QAd> next = it2.next();
                                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                    InterfaceC670120QAd interfaceC670120QAd = next.get();
                                    if (interfaceC670120QAd != null) {
                                        if (baseException != null) {
                                            baseException.getErrorMessage();
                                        }
                                        interfaceC670120QAd.LIZ();
                                    }
                                }
                            }
                        }
                    }
                });
                downloadTaskWith.download();
            }
        }
    }
}

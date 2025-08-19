package com.bytedance.minigame.nativegame.downloader;

import X.C0HG2;
import X.C481200InD;
import X.InterfaceC481230InG;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes44.dex */
public final class NewStarkDownloader {
    public static final Companion Companion = new Companion();
    public final ArrayList<Integer> downloadIdList;
    public final List<UcDownloadTask> downloadList;
    public final HashMap<String, UcDownloadTask> downloadTaskMap;
    public int downloadedNum;
    public boolean isDownloadError;
    public final StarkDownloadListener listener;
    public final int totalNum;

    public static final class Companion {
    }

    public final StarkDownloadListener getListener() {
        return this.listener;
    }

    public final void start() {
        final Ref.LongRef longRef = new Ref.LongRef();
        final HashMap map = new HashMap();
        for (UcDownloadTask ucDownloadTask : this.downloadList) {
            map.put(ucDownloadTask.getUrl(), 0L);
            longRef.element += ucDownloadTask.getTotalSize();
            this.downloadTaskMap.put(ucDownloadTask.getUrl(), ucDownloadTask);
        }
        for (UcDownloadTask ucDownloadTask2 : this.downloadList) {
            ucDownloadTask2.getTotalSize();
            this.downloadIdList.add(Integer.valueOf(C481200InD.LIZ(ucDownloadTask2.getUrl(), ucDownloadTask2.getSaveDir(), ucDownloadTask2.getFileName(), new InterfaceC481230InG() { // from class: com.bytedance.minigame.nativegame.downloader.NewStarkDownloader$start$downloadListener$1
                @Override // X.InterfaceC481230InG
                public void onDownloadStart(String url, String fp) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(fp, "fp");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDownloadStart url:");
                    sb.append(url);
                    BdpLogger.d("NewStarkDowloader", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC481230InG
                public void onDownloadError(String url, String errMsg) {
                    String saveDir;
                    String fileName;
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDownloadError url:");
                    sb.append(url);
                    sb.append(" msg:");
                    sb.append(errMsg);
                    BdpLogger.i("NewStarkDowloader", StringBuilderCache.release(sb));
                    NewStarkDownloader newStarkDownloader = this.this$0;
                    if (newStarkDownloader.isDownloadError) {
                        return;
                    }
                    newStarkDownloader.isDownloadError = true;
                    UcDownloadTask ucDownloadTask3 = this.this$0.downloadTaskMap.get(url);
                    String str = "";
                    if (ucDownloadTask3 == null || (saveDir = ucDownloadTask3.getSaveDir()) == null) {
                        saveDir = "";
                    }
                    UcDownloadTask ucDownloadTask4 = this.this$0.downloadTaskMap.get(url);
                    if (ucDownloadTask4 != null && (fileName = ucDownloadTask4.getFileName()) != null) {
                        str = fileName;
                    }
                    File file = new File(saveDir, str);
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                    StarkDownloadListener listener = this.this$0.getListener();
                    if (listener != null) {
                        NewStarkDownloader newStarkDownloader2 = this.this$0;
                        List<UcDownloadTask> list = newStarkDownloader2.downloadList;
                        int i = newStarkDownloader2.downloadedNum;
                        Collection<Long> collectionValues = map.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "downloadMap.values");
                        listener.onFailed(list, errMsg, i, CollectionsKt___CollectionsKt.sumOfLong(collectionValues));
                    }
                }

                @Override // X.InterfaceC481230InG
                public void onDownloadSuccess(String url, String fp) {
                    String md5;
                    StarkDownloadListener listener;
                    StarkDownloadListener listener2;
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(fp, "fp");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDownloadSuccess url:");
                    sb.append(url);
                    BdpLogger.d("NewStarkDowloader", StringBuilderCache.release(sb));
                    UcDownloadTask ucDownloadTask3 = this.this$0.downloadTaskMap.get(url);
                    if (ucDownloadTask3 == null || (md5 = ucDownloadTask3.getMd5()) == null) {
                        md5 = "";
                    }
                    if (C0HG2.LIZ(fp, md5)) {
                        NewStarkDownloader newStarkDownloader = this.this$0;
                        int i = newStarkDownloader.downloadedNum + 1;
                        newStarkDownloader.downloadedNum = i;
                        if (i == newStarkDownloader.totalNum && (listener2 = newStarkDownloader.getListener()) != null) {
                            NewStarkDownloader newStarkDownloader2 = this.this$0;
                            List<UcDownloadTask> list = newStarkDownloader2.downloadList;
                            int i2 = newStarkDownloader2.downloadedNum;
                            Collection<Long> collectionValues = map.values();
                            Intrinsics.checkNotNullExpressionValue(collectionValues, "downloadMap.values");
                            listener2.onSuccess(list, i2, CollectionsKt___CollectionsKt.sumOfLong(collectionValues));
                            return;
                        }
                        return;
                    }
                    NewStarkDownloader newStarkDownloader3 = this.this$0;
                    if (newStarkDownloader3.isDownloadError || (listener = newStarkDownloader3.getListener()) == null) {
                        return;
                    }
                    NewStarkDownloader newStarkDownloader4 = this.this$0;
                    List<UcDownloadTask> list2 = newStarkDownloader4.downloadList;
                    int i3 = newStarkDownloader4.downloadedNum;
                    Collection<Long> collectionValues2 = map.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues2, "downloadMap.values");
                    listener.onFailed(list2, "md5 check fail", i3, CollectionsKt___CollectionsKt.sumOfLong(collectionValues2));
                }

                @Override // X.InterfaceC481230InG
                public void onDownloadProgress(String url, int i, long j, long j2) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    if (this.this$0.isDownloadError) {
                        return;
                    }
                    map.put(url, Long.valueOf(j));
                    Collection<Long> collectionValues = map.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "downloadMap.values");
                    long jSumOfLong = CollectionsKt___CollectionsKt.sumOfLong(collectionValues);
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt((jSumOfLong * 100.0f) / longRef.element);
                    StarkDownloadListener listener = this.this$0.getListener();
                    if (listener != null) {
                        listener.onProgress(this.this$0.downloadList, iRoundToInt, jSumOfLong, longRef.element);
                    }
                }
            })));
        }
    }

    public NewStarkDownloader(List<UcDownloadTask> downloadList, StarkDownloadListener starkDownloadListener) {
        Intrinsics.checkNotNullParameter(downloadList, "downloadList");
        this.downloadList = downloadList;
        this.listener = starkDownloadListener;
        this.totalNum = downloadList.size();
        this.downloadTaskMap = new HashMap<>();
        this.downloadIdList = new ArrayList<>();
    }
}

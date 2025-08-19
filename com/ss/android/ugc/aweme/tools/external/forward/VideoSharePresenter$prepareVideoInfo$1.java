package com.ss.android.ugc.aweme.tools.external.forward;

import X.C0L8H;
import X.C0L97;
import X.C542250L8i;
import X.InterfaceC2259631DPq;
import Y.AConsumerS99S0100000_12;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.familiar.canvas.StorySourceType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleInputParam;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.shortvideo.reaction.download.VideoDownloadPartialResult;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS27S0200100_12;
import kotlin.jvm.internal.ALambdaS4S1300100_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class VideoSharePresenter$prepareVideoInfo$1 implements InterfaceC2259631DPq {
    public String LIZ;
    public final /* synthetic */ VideoSharePresenter LIZIZ;
    public final /* synthetic */ boolean LIZJ;
    public final /* synthetic */ long LIZLLL;
    public final /* synthetic */ String LJ;
    public final /* synthetic */ List<String> LJFF;
    public final /* synthetic */ String LJI;
    public final /* synthetic */ ShareVideoToStoryModel LJII;

    @Override // X.InterfaceC2259561DPj
    public final void onStart() {
        this.LIZIZ.LIZJ.onStart();
    }

    @Override // X.InterfaceC2259561DPj
    public final String getFrom() {
        if (this.LIZIZ.LIZLLL != null) {
            return "share_memory";
        }
        return "shareToDaily";
    }

    @Override // X.InterfaceC2259631DPq
    public final void LIZ(VideoDownloadPartialResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        LIZLLL(result.getFullFilePath(), result.getUrl(), result);
    }

    @Override // X.InterfaceC2259561DPj
    public final void onProgress(int i, long j, long j2) {
        this.LIZIZ.LIZJ.onProgress(i);
    }

    @Override // X.InterfaceC2259561DPj
    public final void LIZIZ(Exception exc, Integer num, String str) {
        C0L97.LIZIZ(0, "prepareMaterial", this.LIZIZ.LJFF);
        C542250L8i.LIZJ(C542250L8i.LIZIZ(this.LJII));
        this.LIZIZ.LIZJ.onAnyFail();
        String str2 = this.LIZ;
        if (str2 != null) {
            this.LIZIZ.LIZJ().destroyFileDownloader(str2);
        }
    }

    public final void LIZLLL(final String str, final String str2, final VideoDownloadPartialResult videoDownloadPartialResult) {
        int i;
        String str3;
        Long cacheSizeFromZero;
        boolean z;
        String string;
        String str4;
        this.LIZIZ.LIZJ().avPerformanceLog(1, "stream-edit", "downloadOnSuccess");
        if (StringExtKt.isNotNullOrEmpty(str) && (videoDownloadPartialResult == null || Intrinsics.areEqual(videoDownloadPartialResult.getCacheSizeFromZero(), videoDownloadPartialResult.getMediaSize()))) {
            i = 2;
            str3 = str;
        } else {
            ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
            final VideoSharePresenter videoSharePresenter = this.LIZIZ;
            executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor.submit(new Runnable() { // from class: X.0L8e
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jLongValue;
                    Long mediaSize;
                    Long cacheSizeFromZero2;
                    IStoryService iStoryServiceLIZJ = videoSharePresenter.LIZJ();
                    String str5 = str2;
                    String str6 = str;
                    VideoDownloadPartialResult videoDownloadPartialResult2 = videoDownloadPartialResult;
                    long jLongValue2 = 0;
                    if (videoDownloadPartialResult2 != null && (cacheSizeFromZero2 = videoDownloadPartialResult2.getCacheSizeFromZero()) != null) {
                        jLongValue = cacheSizeFromZero2.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    VideoDownloadPartialResult videoDownloadPartialResult3 = videoDownloadPartialResult;
                    if (videoDownloadPartialResult3 != null && (mediaSize = videoDownloadPartialResult3.getMediaSize()) != null) {
                        jLongValue2 = mediaSize.longValue();
                    }
                    iStoryServiceLIZJ.createFileDownloader(str5, str6, jLongValue, jLongValue2);
                }
            });
            i = 3;
            str3 = str2;
        }
        this.LIZ = str3;
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("copyUnfinishedCache", Boolean.valueOf(this.LIZJ));
        eventJsonBuilder.addValuePair("streamEditOpen", Boolean.TRUE);
        eventJsonBuilder.addValuePair("type", Integer.valueOf(i));
        JSONObject jSONObjectBuild = eventJsonBuilder.build();
        EventJsonBuilder eventJsonBuilder2 = new EventJsonBuilder();
        eventJsonBuilder2.addValuePair("duration", Long.valueOf(System.currentTimeMillis() - this.LIZLLL));
        JSONObject jSONObjectBuild2 = eventJsonBuilder2.build();
        EventJsonBuilder eventJsonBuilder3 = new EventJsonBuilder();
        eventJsonBuilder3.addValuePair("fullFilePath", str);
        eventJsonBuilder3.addValuePair("url", str2);
        eventJsonBuilder3.addValuePair("type", Integer.valueOf(i));
        ApmAgent.monitorEvent("share_daily_player_cache", jSONObjectBuild, jSONObjectBuild2, eventJsonBuilder3.build());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type=");
        sb.append(i);
        sb.append(", videoPath=");
        sb.append(str3);
        sb.append(", cacheSizeFromZero=");
        Long mediaSize = null;
        if (videoDownloadPartialResult != null) {
            cacheSizeFromZero = videoDownloadPartialResult.getCacheSizeFromZero();
        } else {
            cacheSizeFromZero = null;
        }
        sb.append(cacheSizeFromZero);
        sb.append(", mediaSize=");
        if (videoDownloadPartialResult != null) {
            mediaSize = videoDownloadPartialResult.getMediaSize();
        }
        sb.append(mediaSize);
        StringBuilderCache.release(sb);
        VideoSharePresenter videoSharePresenter2 = this.LIZIZ;
        C0L8H c0l8h = videoSharePresenter2.LJIIIIZZ;
        if (videoSharePresenter2.LIZLLL != null) {
            z = true;
        } else {
            z = false;
        }
        c0l8h.LJIIIZ = z;
        c0l8h.LIZ = str3;
        String str5 = "";
        if (TextUtils.isEmpty(videoSharePresenter2.LJ)) {
            string = "";
        } else {
            float fLIZIZ = videoSharePresenter2.LIZIZ(videoSharePresenter2.LJ);
            if (fLIZIZ > videoSharePresenter2.LJII.getFirst().floatValue() * 0.58f) {
                int iRoundToInt = MathKt__MathJVMKt.roundToInt((1 - ((fLIZIZ - (videoSharePresenter2.LJII.getFirst().floatValue() * 0.58f)) / fLIZIZ)) * videoSharePresenter2.LJ.length());
                String strSubstring = videoSharePresenter2.LJ.substring(0, iRoundToInt);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                string = StringsKt__StringsKt.replaceRange((CharSequence) strSubstring, iRoundToInt - 1, iRoundToInt, (CharSequence) "...").toString();
            } else {
                string = videoSharePresenter2.LJ;
            }
        }
        c0l8h.LIZIZ = string;
        if (Intrinsics.areEqual(videoSharePresenter2.LIZIZ.getSecAuthorUid(), AccountProxyService.userService().getCurSecUserId())) {
            StorySourceType.Companion.getClass();
            c0l8h.LJ = StorySourceType.SHARE_SELF_VIDEO.getType();
        }
        VideoSharePresenter videoSharePresenter3 = this.LIZIZ;
        C0L8H c0l8h2 = videoSharePresenter3.LJIIIIZZ;
        if (c0l8h2.LJIIIZ || (str4 = c0l8h2.LIZIZ) == null) {
            str4 = "";
        }
        String desc = videoSharePresenter3.LIZIZ.getDesc();
        if (desc != null) {
            str5 = desc;
        }
        CanvasNewStyleInputParam canvasNewStyleInputParam = new CanvasNewStyleInputParam(str4, str5);
        String str6 = this.LJ;
        List<String> list = this.LJFF;
        String str7 = this.LJI;
        canvasNewStyleInputParam.setEffectId(str6);
        canvasNewStyleInputParam.setBackgroundPath(list);
        canvasNewStyleInputParam.setEffectStyleIndex(str7);
        long jCurrentTimeMillis = System.currentTimeMillis();
        IStoryService.DefaultImpls.getNewStyleEffectPath$default(this.LIZIZ.LIZJ(), this.LIZIZ.LIZ, canvasNewStyleInputParam, 0, 4, null).subscribeOn(Schedulers.newThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS4S1300100_12(jCurrentTimeMillis, this, this.LIZIZ, canvasNewStyleInputParam, str3, 1), 106), new AConsumerS99S0100000_12((Function1) new ALambdaS27S0200100_12(jCurrentTimeMillis, this.LIZIZ, this.LJII, 4), 106));
    }

    @Override // X.InterfaceC2259561DPj
    public final void LIZJ(String url, int i, Aweme aweme, String fullFilePath) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(fullFilePath, "fullFilePath");
        LIZLLL(fullFilePath, url, null);
    }

    public VideoSharePresenter$prepareVideoInfo$1(VideoSharePresenter videoSharePresenter, boolean z, long j, String str, List list, String str2, ShareVideoToStoryModel shareVideoToStoryModel) {
        this.LIZIZ = videoSharePresenter;
        this.LIZJ = z;
        this.LIZLLL = j;
        this.LJ = str;
        this.LJFF = list;
        this.LJI = str2;
        this.LJII = shareVideoToStoryModel;
    }
}

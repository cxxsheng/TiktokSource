package com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next;

import X.C1I9I;
import X.C2268221DjV;
import X.C2315151Fd0;
import X.C2382961I9z;
import X.C535750Kt0;
import X.C542850LAq;
import X.C708290Rjc;
import X.C708730RkK;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.cutsame.util.Size;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ttve.model.VEMVAudioAlgorithmResult;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.mvtheme.BeatMvInfo;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvNetFileBean;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.base.BaseMvMediaGoNextImpl;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution;
import com.ss.android.ugc.aweme.videoquality.processor2.SourceStageTemplateSceneClassicMaxSizeProcessor;
import com.ss.android.ugc.aweme.videoquality.processor2.SourceStageTemplateSceneClassicSrcSizeProcessor;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes9.dex */
public final class MvMediaGoNextImpl extends BaseMvMediaGoNextImpl {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f13621t = 0;
    public final ShortVideoContext l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f13622m;
    public final Bundle n;
    public final Map<String, String> o;
    public final Map<String, MvSourceItemInfo> p;
    public final List<MvNetFileBean> q;
    public Function1<? super Boolean, Unit> r;
    public Size s;

    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.base.BaseMvMediaGoNextImpl
    public final boolean LIZLLL() {
        return this.f13622m;
    }

    @Override // X.InterfaceC708140RjN
    public final void LIZIZ() {
        Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvMediaGoNextImpl$quitAction$1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                for (Map.Entry entry : ((LinkedHashMap) this.a.o).entrySet()) {
                    if (StringsKt__StringsJVMKt.endsWith$default((String) entry.getValue(), ".bmp", false, 2, null)) {
                        FileHelper.LJIJJ((String) entry.getValue());
                    }
                }
                Iterator it = ((ArrayList) this.a.q).iterator();
                while (it.hasNext()) {
                    FileHelper.LJIJJ(((MvNetFileBean) it.next()).getFilePath());
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJ(MvCreateVideoData mvCreateVideoData) {
        if (mvCreateVideoData.isBeatMv) {
            String modelPath = C2315151Fd0.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(mvCreateVideoData.mvResUnzipPath);
            sb.append('/');
            sb.append(mvCreateVideoData.beatMvInfo.getMusicName());
            String musicPath = StringBuilderCache.release(sb);
            int dstOut = mvCreateVideoData.beatMvInfo.getDstOut() - mvCreateVideoData.beatMvInfo.getDstIn();
            int trimIn = mvCreateVideoData.beatMvInfo.getTrimIn();
            int trimOut = mvCreateVideoData.beatMvInfo.getTrimOut();
            Intrinsics.checkNotNullParameter(modelPath, "modelPath");
            Intrinsics.checkNotNullParameter(musicPath, "musicPath");
            if (FileUtils.LIZJ(modelPath) && FileUtils.LIZJ(musicPath)) {
                System.currentTimeMillis();
                VEMVAudioAlgorithmResult audioBeatAlgorithmResult = VEUtils.getAudioBeatAlgorithmResult(musicPath, modelPath, trimIn, trimOut, dstOut);
                Intrinsics.checkNotNull(audioBeatAlgorithmResult);
                Intrinsics.checkNotNullParameter(audioBeatAlgorithmResult, "<this>");
                BeatMvInfo beatMvInfo = mvCreateVideoData.beatMvInfo;
                if (beatMvInfo != null) {
                    beatMvInfo.setValues(audioBeatAlgorithmResult.bitsValue);
                    beatMvInfo.setTimes(audioBeatAlgorithmResult.bitsTime);
                    beatMvInfo.setMusicKey(musicPath);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.base.BaseMvMediaGoNextImpl, X.InterfaceC708140RjN
    public final void LIZ(final MvCreateVideoData videoData) {
        Intrinsics.checkNotNullParameter(videoData, "videoData");
        super.LIZ(videoData);
        Triple<Integer, Integer, Integer> tripleLIZ = C708290Rjc.LIZ(this.b);
        Triple<Integer, Integer, Integer> tripleLIZ2 = new SourceStageTemplateSceneClassicMaxSizeProcessor(new C2382961I9z(tripleLIZ.getFirst().intValue(), tripleLIZ.getSecond().intValue(), tripleLIZ.getThird().intValue(), this.s)).LIZ();
        final int iIntValue = tripleLIZ2.getFirst().intValue();
        final int iIntValue2 = tripleLIZ2.getSecond().intValue();
        final int iIntValue3 = tripleLIZ2.getThird().intValue();
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        VideoQualityWatchDog.LJJIIJ(this.l, iIntValue, iIntValue2);
        final ArrayList arrayList = new ArrayList();
        Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvMediaGoNextImpl$startGoNextAction$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ArrayList arrayList2 = new ArrayList();
                String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(this.a.l.F, DraftResourceType.MV_THEME);
                Iterator<String> it = videoData.srcSelectMediaList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    String next = it.next();
                    if (FileUtils.LIZJ(next)) {
                        if (this.a.o.containsKey(next)) {
                            Object obj = ((LinkedHashMap) this.a.o).get(next);
                            Intrinsics.checkNotNull(obj);
                            arrayList2.add(obj);
                            Object obj2 = ((LinkedHashMap) this.a.p).get(next);
                            if (obj2 != null) {
                                arrayList.add(obj2);
                            }
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strLIZIZ);
                            sb.append(C542850LAq.LJII(".bmp"));
                            String strRelease = StringBuilderCache.release(sb);
                            if (C542850LAq.LJIIJJI(next, strRelease, iIntValue, iIntValue2, iIntValue3, Bitmap.CompressFormat.PNG)) {
                                this.a.o.put(next, strRelease);
                                arrayList2.add(strRelease);
                                Intrinsics.checkNotNull(next);
                                C1I9I c1i9iLIZ = new SourceStageTemplateSceneClassicSrcSizeProcessor(new C708730RkK(next)).LIZ();
                                CompileConfigResolution value = c1i9iLIZ.LIZJ.getValue(c1i9iLIZ, C1I9I.LIZLLL[0]);
                                if (value != null) {
                                    int[] iArr = {value.getWidth(), value.getHeight()};
                                    MvMediaGoNextImpl mvMediaGoNextImpl = this.a;
                                    List<MvSourceItemInfo> list = arrayList;
                                    MvSourceItemInfo mvSourceItemInfo = new MvSourceItemInfo(next);
                                    mvSourceItemInfo.setType("image");
                                    mvSourceItemInfo.setSource(strRelease);
                                    mvSourceItemInfo.setWidth(iArr[0]);
                                    mvSourceItemInfo.setHeight(iArr[1]);
                                    mvMediaGoNextImpl.p.put(next, mvSourceItemInfo);
                                    list.add(mvSourceItemInfo);
                                }
                            } else {
                                arrayList2.add(next);
                            }
                        }
                    }
                }
                if (arrayList2.size() > 0) {
                    videoData.selectMediaList.clear();
                    videoData.selectMediaList.addAll(arrayList2);
                }
                ArrayList<String> srcSelectMediaList = videoData.srcSelectMediaList;
                Intrinsics.checkNotNullExpressionValue(srcSelectMediaList, "srcSelectMediaList");
                if (!srcSelectMediaList.isEmpty()) {
                    this.a.h = (System.currentTimeMillis() - this.a.g) / videoData.srcSelectMediaList.size();
                    C535750Kt0.LIZIZ(1, this.a.h);
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - this.a.g;
                String mvId = videoData.mvId;
                Intrinsics.checkNotNullExpressionValue(mvId, "mvId");
                TemplateMonitor.LJIIL(true, jCurrentTimeMillis, mvId, videoData.srcSelectMediaList.size());
                return Unit.INSTANCE;
            }
        }).continueWith(new Continuation() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvMediaGoNextImpl$startGoNextAction$3
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:14:0x00a4  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x00cc  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x019c  */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
            @Override // bolts.Continuation
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object then(bolts.Task r22) {
                /*
                    Method dump skipped, instructions count: 483
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvMediaGoNextImpl$startGoNextAction$3.then(bolts.Task):java.lang.Object");
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.base.BaseMvMediaGoNextImpl
    public final void LIZJ(MvCreateVideoData videoData, List<MvSourceItemInfo> mediaLogInfos) {
        Intrinsics.checkNotNullParameter(videoData, "videoData");
        Intrinsics.checkNotNullParameter(mediaLogInfos, "mediaLogInfos");
        super.LIZJ(videoData, mediaLogInfos);
        Function1<? super Boolean, Unit> function1 = this.r;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MvMediaGoNextImpl(FragmentActivity activity, MvThemeData selectMvData, List list, ShortVideoContext shortVideoContext, Bundle bundle, ObjectContainer objectContainer, int i) {
        boolean z;
        Bundle bundle2 = bundle;
        if ((i & 16) != 0) {
            z = true;
        } else {
            z = false;
        }
        bundle2 = (i & 32) != 0 ? null : bundle2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(selectMvData, "selectMvData");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        super(bundle2, activity, shortVideoContext, selectMvData, list);
        this.l = shortVideoContext;
        this.f13622m = z;
        this.n = bundle2;
        this.o = new LinkedHashMap();
        this.p = new LinkedHashMap();
        this.q = new ArrayList();
    }
}

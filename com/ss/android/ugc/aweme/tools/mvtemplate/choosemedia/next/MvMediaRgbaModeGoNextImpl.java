package com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next;

import X.C1120920fAN;
import X.C2268221DjV;
import X.C535750Kt0;
import X.C542850LAq;
import X.C708290Rjc;
import X.C708550Rk2;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.base.BaseMvMediaGoNextImpl;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes5.dex */
public final class MvMediaRgbaModeGoNextImpl extends BaseMvMediaGoNextImpl {
    public final ShortVideoContext l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, MvSourceItemInfo> f13623m;
    public final Map<String, MvSourceItemInfo> n;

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

    @Override // X.InterfaceC708140RjN
    public final void LIZIZ() {
        Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvMediaRgbaModeGoNextImpl$quitAction$1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C2268221DjV.LIZ().LJJIIZ();
                if (DraftServiceOld.LIZ.LJIJI(this.a.l.F) == null) {
                    for (Map.Entry entry : ((LinkedHashMap) this.a.f13623m).entrySet()) {
                        if (StringsKt__StringsJVMKt.endsWith$default(((MvSourceItemInfo) entry.getValue()).getSource(), ".rgba", false, 2, null)) {
                            FileHelper.LJIJJ(((MvSourceItemInfo) entry.getValue()).getSource());
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.base.BaseMvMediaGoNextImpl, X.InterfaceC708140RjN
    public final void LIZ(final MvCreateVideoData videoData) {
        Intrinsics.checkNotNullParameter(videoData, "videoData");
        super.LIZ(videoData);
        videoData.isUseRGBAMode = true;
        videoData.sourceItemList.clear();
        Triple<Integer, Integer, Integer> tripleLIZ = C708290Rjc.LIZ(this.b);
        final int iIntValue = tripleLIZ.getFirst().intValue();
        final int iIntValue2 = tripleLIZ.getSecond().intValue();
        final int iIntValue3 = tripleLIZ.getThird().intValue();
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        VideoQualityWatchDog.LJJIIJ(this.l, iIntValue, iIntValue2);
        final ArrayList arrayList = new ArrayList();
        Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvMediaRgbaModeGoNextImpl$startGoNextAction$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(this.a.l.F, DraftResourceType.MV_THEME);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C708550Rk2.LIZ("resize_bitmap_tmp"));
                sb.append(File.separator);
                String strRelease = StringBuilderCache.release(sb);
                Iterator<String> it = videoData.srcSelectMediaList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    String next = it.next();
                    if (FileUtils.LIZJ(next)) {
                        if (this.a.f13623m.containsKey(next)) {
                            videoData.sourceItemList.add(((LinkedHashMap) this.a.f13623m).get(next));
                            Object obj = ((LinkedHashMap) this.a.n).get(next);
                            if (obj != null) {
                                arrayList.add(obj);
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strLIZIZ);
                            sb2.append(C542850LAq.LJII(".rgba"));
                            String strRelease2 = StringBuilderCache.release(sb2);
                            Bitmap bitmapLIZJ = C542850LAq.LIZJ(next, iIntValue, iIntValue2, iIntValue3, Bitmap.Config.ARGB_8888, false);
                            if (bitmapLIZJ != null || (bitmapLIZJ = C542850LAq.LIZIZ(next, iIntValue, iIntValue2, Bitmap.Config.ARGB_8888)) != null) {
                                if (VEUtils.ConvertBitmapToRGBA(bitmapLIZJ, strRelease2) == 0) {
                                    Intrinsics.checkNotNull(next);
                                    MvSourceItemInfo mvSourceItemInfo = new MvSourceItemInfo(next);
                                    mvSourceItemInfo.setType("rgba");
                                    mvSourceItemInfo.setSource(strRelease2);
                                    mvSourceItemInfo.setWidth(bitmapLIZJ.getWidth());
                                    mvSourceItemInfo.setHeight(bitmapLIZJ.getHeight());
                                    this.a.f13623m.put(next, mvSourceItemInfo);
                                    videoData.sourceItemList.add(mvSourceItemInfo);
                                    int[] iArrLJ = C542850LAq.LJ(next);
                                    if (iArrLJ != null) {
                                        MvMediaRgbaModeGoNextImpl mvMediaRgbaModeGoNextImpl = this.a;
                                        List<MvSourceItemInfo> list = arrayList;
                                        MvSourceItemInfo mvSourceItemInfo2 = new MvSourceItemInfo(next);
                                        mvSourceItemInfo2.setType("image");
                                        mvSourceItemInfo2.setSource(strRelease2);
                                        mvSourceItemInfo2.setWidth(iArrLJ[0]);
                                        mvSourceItemInfo2.setHeight(iArrLJ[1]);
                                        mvMediaRgbaModeGoNextImpl.n.put(next, mvSourceItemInfo2);
                                        list.add(mvSourceItemInfo2);
                                    }
                                } else {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(strRelease);
                                    sb3.append(C542850LAq.LJII(".bmp"));
                                    String strRelease3 = StringBuilderCache.release(sb3);
                                    boolean zLJIIJJI = C542850LAq.LJIIJJI(next, strRelease3, iIntValue, iIntValue2, iIntValue3, Bitmap.CompressFormat.PNG);
                                    Intrinsics.checkNotNull(next);
                                    MvSourceItemInfo mvSourceItemInfo3 = new MvSourceItemInfo(next);
                                    mvSourceItemInfo3.setType("image");
                                    mvSourceItemInfo3.setWidth(bitmapLIZJ.getWidth());
                                    mvSourceItemInfo3.setHeight(bitmapLIZJ.getHeight());
                                    if (zLJIIJJI) {
                                        mvSourceItemInfo3.setSource(strRelease3);
                                    } else {
                                        mvSourceItemInfo3.setSource(next);
                                    }
                                    videoData.sourceItemList.add(mvSourceItemInfo3);
                                }
                                C1120920fAN.LIZJ(bitmapLIZJ);
                            }
                        }
                    }
                }
                ArrayList<String> srcSelectMediaList = videoData.srcSelectMediaList;
                Intrinsics.checkNotNullExpressionValue(srcSelectMediaList, "srcSelectMediaList");
                if (!srcSelectMediaList.isEmpty()) {
                    this.a.h = (System.currentTimeMillis() - this.a.g) / videoData.srcSelectMediaList.size();
                    C535750Kt0.LIZIZ(2, this.a.h);
                }
                return Unit.INSTANCE;
            }
        }).continueWith(new Continuation() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvMediaRgbaModeGoNextImpl$startGoNextAction$3
            @Override // bolts.Continuation
            public final Object then(Task task) {
                this.a.j.dismiss();
                this.a.LIZJ(videoData, arrayList);
                if (!arrayList.isEmpty()) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.a.g;
                    String mvId = videoData.mvId;
                    Intrinsics.checkNotNullExpressionValue(mvId, "mvId");
                    TemplateMonitor.LJIIL(true, jCurrentTimeMillis, mvId, videoData.srcSelectMediaList.size());
                } else {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - this.a.g;
                    String mvId2 = videoData.mvId;
                    Intrinsics.checkNotNullExpressionValue(mvId2, "mvId");
                    TemplateMonitor.LJIIL(false, jCurrentTimeMillis2, mvId2, videoData.srcSelectMediaList.size());
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MvMediaRgbaModeGoNextImpl(Bundle bundle, FragmentActivity activity, ShortVideoContext shortVideoContext, MvThemeData selectMvData, List list) {
        super(bundle, activity, shortVideoContext, selectMvData, list);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(selectMvData, "selectMvData");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.l = shortVideoContext;
        this.f13623m = new LinkedHashMap();
        this.n = new LinkedHashMap();
    }
}

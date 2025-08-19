package com.bytedance.bdp.app.miniapp.reader.domain.compose;

import X.C1096570eX6;
import X.C2222471Bru;
import X.C2222501Brx;
import X.C2222511Bry;
import X.C2222921Bsd;
import X.C2223061Bsr;
import X.C2223141Bsz;
import X.InterfaceC2223161Bt1;
import X.RunnableC2222861BsX;
import android.graphics.RectF;
import com.bytedance.bdp.app.miniapp.reader.domain.model.raw.Chapter;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ttreader.tthtmlparser.dyreader.Range;
import com.ttreader.tthtmlparser.dyreader.TTEpubChapter;
import com.ttreader.tthtmlparser.dyreader.TTEpubPageData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.ALambdaS73S0200100_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes43.dex */
public final class Composer {
    public final BdpAppContext LIZ;
    public final C2223141Bsz LIZIZ;
    public boolean LIZJ;
    public Integer LIZLLL;
    public final Queue<RunnableC2222861BsX> LJ;
    public long LJFF;
    public Integer LJI;

    public final void LIZJ() {
        Chapter chapter;
        Integer num = this.LJI;
        String str = null;
        if (num != null) {
            BdpPool.cancelTask(num.intValue());
            this.LJI = null;
        }
        if (!((ConcurrentLinkedQueue) this.LJ).isEmpty()) {
            RunnableC2222861BsX runnableC2222861BsX = (RunnableC2222861BsX) ((ConcurrentLinkedQueue) this.LJ).poll();
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("poolNewTask, task queue poll: ");
            if (runnableC2222861BsX != null && (chapter = runnableC2222861BsX.b) != null) {
                str = chapter.LIZ;
            }
            sb.append(str);
            sb.append(", queue size: ");
            sb.append(((ConcurrentLinkedQueue) this.LJ).size());
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.i("Composer", objArr);
            if (runnableC2222861BsX != null) {
                LIZIZ(runnableC2222861BsX);
                return;
            } else {
                this.LIZJ = false;
                return;
            }
        }
        this.LIZJ = false;
    }

    public final void LIZIZ(RunnableC2222861BsX runnableC2222861BsX) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("executeTask: ");
        sb.append(runnableC2222861BsX.b.LIZ);
        BdpLogger.i("Composer", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJFF = jCurrentTimeMillis;
        this.LIZJ = true;
        this.LIZLLL = Integer.valueOf(BdpPool.execute(new ALambdaS73S0200100_47(this, runnableC2222861BsX, jCurrentTimeMillis, 0)));
        this.LJI = Integer.valueOf(BdpPool.postLogic(ImSdkSlowDbOpCostLimitSettings.DEFAULT, new ALambdaS73S0200100_47(this, runnableC2222861BsX, jCurrentTimeMillis, 1)));
    }

    public Composer(BdpAppContext appContext, C2223141Bsz layoutConfig) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        this.LIZ = appContext;
        this.LIZIZ = layoutConfig;
        this.LJ = new ConcurrentLinkedQueue();
    }

    public final C2222501Brx LIZ(Chapter chapter, TTEpubChapter tTEpubChapter) {
        int iPageCount;
        C2222921Bsd c2222921Bsd;
        int i = 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createComposedChapter: ");
        sb.append(chapter.LIZ);
        char c = 0;
        BdpLogger.d("Composer", StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new Chapter.LockState[]{Chapter.LockState.LOCKED, Chapter.LockState.UNKNOWN}).contains(chapter.LJ)) {
            iPageCount = RangesKt___RangesKt.coerceAtMost(tTEpubChapter.PageCount(), this.LIZIZ.LJJIIJZLJL);
        } else {
            iPageCount = tTEpubChapter.PageCount();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("final pageCount=");
        sb2.append(iPageCount);
        sb2.append(", actual pageCount=");
        sb2.append(tTEpubChapter.PageCount());
        sb2.append(", unlocked state = ");
        sb2.append(chapter.LJ.name());
        BdpLogger.i("Composer", StringBuilderCache.release(sb2));
        Iterator<Integer> it = RangesKt___RangesKt.until(0, iPageCount).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            TTEpubPageData ttPage = tTEpubChapter.PageData(iNextInt);
            Intrinsics.checkNotNullExpressionValue(ttPage, "ttPage");
            String rawContent = tTEpubChapter.PageText(iNextInt);
            Range range = tTEpubChapter.PageRange(iNextInt);
            Object[] objArr = new Object[i];
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("createComposedPage: ");
            sb3.append(chapter.LIZ);
            sb3.append(", pageIndex:");
            sb3.append(iNextInt);
            sb3.append(", range:");
            Range range2 = ttPage.range;
            Intrinsics.checkNotNullExpressionValue(range2, "ttPage.range");
            sb3.append(C2222471Bru.LIZ(range2));
            sb3.append(", rowCount: ");
            sb3.append(ttPage.rowCount);
            objArr[c] = StringBuilderCache.release(sb3);
            BdpLogger.i("Composer", objArr);
            InterfaceC2223161Bt1[] interfaceC2223161Bt1ArrPageAttachments = tTEpubChapter.PageAttachments(iNextInt);
            Intrinsics.checkNotNullExpressionValue(interfaceC2223161Bt1ArrPageAttachments, "ttChapter.PageAttachments(ttPageIndex)");
            ArrayList arrayList2 = new ArrayList(interfaceC2223161Bt1ArrPageAttachments.length);
            for (InterfaceC2223161Bt1 interfaceC2223161Bt1 : interfaceC2223161Bt1ArrPageAttachments) {
                if (interfaceC2223161Bt1 instanceof C2223061Bsr) {
                    RectF rect = tTEpubChapter.RectForAttachment(interfaceC2223161Bt1, iNextInt);
                    C1096570eX6 c1096570eX6 = ((C2223061Bsr) interfaceC2223161Bt1).LIZ;
                    Intrinsics.checkNotNullExpressionValue(rect, "rect");
                    c2222921Bsd = new C2222921Bsd(c1096570eX6, rect, iNextInt);
                    c = 0;
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("delegate is not AttachmentDelegate: ");
                    sb4.append(interfaceC2223161Bt1.getClass().getName());
                    String strRelease = StringBuilderCache.release(sb4);
                    c = 0;
                    BdpLogger.d("Composer", strRelease);
                    c2222921Bsd = null;
                }
                arrayList2.add(c2222921Bsd);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next instanceof C2222921Bsd) {
                    arrayList3.add(next);
                }
            }
            float fPageLayoutedTop = tTEpubChapter.PageLayoutedTop(iNextInt);
            float fPageLayoutedBottom = tTEpubChapter.PageLayoutedBottom(iNextInt);
            float fPageLayoutedHeight = tTEpubChapter.PageLayoutedHeight(iNextInt);
            Intrinsics.checkNotNullExpressionValue(rawContent, "rawContent");
            Intrinsics.checkNotNullExpressionValue(range, "range");
            arrayList.add(new C2222511Bry(rawContent, C2222471Bru.LIZ(range), arrayList3, ttPage, iNextInt, iPageCount, fPageLayoutedTop, fPageLayoutedBottom, fPageLayoutedHeight));
            i = 1;
        }
        return new C2222501Brx(chapter, arrayList, tTEpubChapter);
    }
}

package com.dragon.reader.parser.normal;

import X.C1234500i7Z;
import X.C20317614Vf;
import X.C2215701Bgz;
import X.C2215711Bh0;
import X.C2215741Bh3;
import X.C2215791Bh8;
import X.C2215821BhB;
import X.C2215831BhC;
import X.C2215861BhF;
import X.C2216481BiF;
import X.InterfaceC2215881BhH;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.ChapterInfo;
import com.dragon.reader.lib.dispatcher.raw.IRawDataObservable;
import com.dragon.reader.lib.interfaces.IClient;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.interfaces.IRectProvider;
import com.dragon.reader.lib.model.ImmutableRect;
import com.dragon.reader.lib.monitor.IReaderMonitor;
import com.dragon.reader.lib.monitor.duration.DurationEpubSDKMonitor;
import com.dragon.reader.lib.monitor.duration.DurationMonitor;
import com.dragon.reader.lib.monitor.duration.DurationTxtSDKMonitor;
import com.dragon.reader.lib.parserlevel.IChapterParser;
import com.dragon.reader.lib.parserlevel.interfaces.IDataParser;
import com.dragon.reader.lib.parserlevel.model.ContentParseResult;
import com.dragon.reader.lib.parserlevel.model.Margin;
import com.dragon.reader.lib.parserlevel.model.RawData;
import com.dragon.reader.lib.parserlevel.model.StreamContentParserArgs;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.lib.parserlevel.model.page.ContentPage;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.vertical.VerticalConfig;
import com.dragon.reader.lib.util.RawDataExKt;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.ReaderUtils;
import com.dragon.reader.lib.utils.ListProxy;
import com.dragon.reader.parser.normal.delegate.IDrawLineHandler;
import com.dragon.reader.parser.normal.line.AbsLineParser;
import com.dragon.reader.parser.normal.line.LineParserResult;
import com.dragon.reader.parser.normal.page.PageData;
import com.dragon.reader.parser.normal.page.processor.PagingUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS406S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class AbsChapterParser implements IClient, IChapterParser {
    public static final ThreadLocal<C1234500i7Z> f = new ThreadLocal<>();
    public static final int g = 3;
    public Pair<Integer, ? extends IDataParser> a;
    public C2215711Bh0 b;
    public Pair<Integer, ? extends AbsLineParser> c;
    public ReaderClient d;
    public final C2215791Bh8 e = new C2215791Bh8();

    @Override // com.dragon.reader.lib.parserlevel.IChapterParser
    public IChapterParser getProxyParser() {
        return this;
    }

    public abstract IDataParser initContentParser();

    public abstract AbsLineParser initLineParser();

    public boolean isLayoutSatisfied(C2215861BhF c2215861BhF) {
        return true;
    }

    @Override // com.dragon.reader.lib.parserlevel.IChapterParser
    public void notifyLayoutThreadInterrupt(IDragonPage iDragonPage) {
    }

    @Override // com.dragon.reader.lib.interfaces.IObjectDestroy
    public void onDestroy() {
    }

    public final C2215711Bh0 getPagingMachine() {
        return this.b;
    }

    public final ReaderClient getReaderClient() {
        ReaderClient readerClient = this.d;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
        }
        return readerClient;
    }

    public final ImmutableRect LJFF() {
        ReaderClient readerClient = this.d;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
        }
        IRectProvider rectProvider = readerClient.getRectProvider();
        Intrinsics.checkExpressionValueIsNotNull(rectProvider, "readerClient.rectProvider");
        Rect rect = rectProvider.getRect();
        Intrinsics.checkExpressionValueIsNotNull(rect, "readerClient.rectProvider.rect");
        return new ImmutableRect(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final AbsLineParser getLineParser() {
        ReaderClient readerClient = this.d;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
        }
        IReaderConfig readerConfig = readerClient.getReaderConfig();
        ReaderClient readerClient2 = this.d;
        if (readerClient2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
        }
        int readerType = readerConfig.getReaderType(readerClient2.getBookProviderProxy().getBookId());
        Pair<Integer, ? extends AbsLineParser> pair = this.c;
        if (pair == null || pair.getFirst().intValue() != readerType) {
            if (this.c != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("line parser因readerType变化发生变更, old readerType:");
                Pair<Integer, ? extends AbsLineParser> pair2 = this.c;
                if (pair2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lineParserPair");
                }
                sb.append(pair2.getFirst().intValue());
                sb.append(", new readerType:");
                sb.append(readerType);
                ReaderLog.i(StringBuilderCache.release(sb), new Object[0]);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("line parser触发初始化, readerType=");
                sb2.append(readerType);
                ReaderLog.i(StringBuilderCache.release(sb2), new Object[0]);
            }
            this.c = new Pair<>(Integer.valueOf(readerType), initLineParser());
        }
        Pair<Integer, ? extends AbsLineParser> pair3 = this.c;
        if (pair3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lineParserPair");
        }
        return pair3.getSecond();
    }

    public final void setReaderClient(ReaderClient readerClient) {
        this.d = readerClient;
    }

    @Override // com.dragon.reader.lib.interfaces.IClient
    public void onClientAttach(ReaderClient readerClient) {
        this.d = readerClient;
        this.e.onClientAttach(readerClient);
    }

    public final IDrawLineHandler getDrawLineHandler(ReaderClient readerClient) {
        Pair<Integer, ? extends AbsLineParser> pair = this.c;
        if (pair == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lineParserPair");
        }
        return pair.getSecond().getDrawLineHandler(readerClient);
    }

    public void parseLineStart(String str) {
        C1234500i7Z c1234500i7Z = f.get();
        if (c1234500i7Z != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parseLine");
            sb.append(str);
            c1234500i7Z.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    @Override // com.dragon.reader.lib.parserlevel.IChapterParser
    public void streamParseContentAndLayout(StreamContentParserArgs streamContentParserArgs) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    public final C2215861BhF LJI(C2215741Bh3 c2215741Bh3) throws Exception {
        C2215861BhF c2215861BhFLIZ;
        List<IDragonLine> list = c2215741Bh3.LIZ;
        ChapterInfo chapterInfo = c2215741Bh3.LIZIZ;
        boolean z = c2215741Bh3.LIZJ;
        ImmutableRect immutableRect = c2215741Bh3.LIZLLL;
        layoutLineStart(chapterInfo.getChapterId(), z);
        ReaderClient readerClient = this.d;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
        }
        C2215831BhC c2215831BhC = new C2215831BhC(readerClient, list, chapterInfo, immutableRect);
        int i = 0;
        do {
            i++;
            C2215711Bh0 c2215711Bh0 = this.b;
            if (c2215711Bh0 == null) {
                ReaderClient readerClient2 = this.d;
                if (readerClient2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("readerClient");
                }
                c2215711Bh0 = new C2215711Bh0(readerClient2);
                ArrayList<InterfaceC2215881BhH> arrayList = c2215711Bh0.LIZ;
                final C2215701Bgz c2215701Bgz = c2215711Bh0.LIZIZ;
                arrayList.add(new InterfaceC2215881BhH(c2215701Bgz) { // from class: X.1Bh6
                    public final InterfaceC2215871BhG LIZ;

                    {
                        this.LIZ = c2215701Bgz;
                    }

                    @Override // X.InterfaceC2215881BhH
                    public final C2215861BhF LIZ(C2215821BhB c2215821BhB) throws JSONException {
                        boolean z2;
                        List arrayList2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("begin to process paging, line size = ");
                        sb.append(c2215821BhB.LIZ.LIZIZ.size());
                        ReaderLog.i(StringBuilderCache.release(sb), new Object[0]);
                        C2215831BhC c2215831BhC2 = c2215821BhB.LIZ;
                        ReaderClient readerClient3 = c2215831BhC2.LIZ;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        readerClient3.c.onOriginalDataPagingStart(c2215831BhC2.LIZJ.getChapterId(), c2215831BhC2.LIZJ.getChapterName());
                        ImmutableRect immutableRect2 = c2215831BhC2.LIZLLL;
                        immutableRect2.getClass();
                        Rect rect = new Rect(immutableRect2.LIZIZ, immutableRect2.LIZJ, immutableRect2.right, immutableRect2.LIZLLL);
                        VerticalConfig verticalConfig = readerClient3.getReaderConfig().getVerticalConfig();
                        int readerType = readerClient3.getReaderConfig().getReaderType(readerClient3.getBookProviderProxy().getBookId());
                        if (readerType != 3 && readerType != 2) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (verticalConfig != null && verticalConfig.compressLayout && readerClient3.getReaderConfig().isUpDownPageMode()) {
                            if (z2) {
                                IReaderMonitor readerMonitor = readerClient3.getReaderMonitor();
                                List<IDragonLine> list2 = c2215831BhC2.LIZIZ;
                                boolean z3 = verticalConfig.LIZ;
                                InterfaceC2215871BhG interfaceC2215871BhG = this.LIZ;
                                if (list2 != null && !list2.isEmpty()) {
                                    long jRecordStart = DurationMonitor.recordStart();
                                    arrayList2 = PagingUtils.LJFF(list2, rect, z3, interfaceC2215871BhG);
                                    PagingUtils.calculateCoordinate(rect, arrayList2);
                                    if (arrayList2.isEmpty()) {
                                        DurationEpubSDKMonitor.LIZJ(readerMonitor, DurationEpubSDKMonitor.PageCoreFailCode.PAGE_LIST_EMPTY, true);
                                    } else {
                                        DurationEpubSDKMonitor.LIZLLL(readerMonitor, list2.size(), jRecordStart, ((LinkedList) arrayList2).size(), true);
                                    }
                                } else {
                                    DurationEpubSDKMonitor.LIZJ(readerMonitor, DurationEpubSDKMonitor.PageCoreFailCode.LINE_LIST_EMPTY, true);
                                    arrayList2 = new ArrayList();
                                }
                            } else {
                                IReaderMonitor readerMonitor2 = readerClient3.getReaderMonitor();
                                List<IDragonLine> list3 = c2215831BhC2.LIZIZ;
                                boolean z4 = verticalConfig.LIZ;
                                InterfaceC2215871BhG interfaceC2215871BhG2 = this.LIZ;
                                if (list3 != null && !list3.isEmpty()) {
                                    long jRecordStart2 = DurationMonitor.recordStart();
                                    arrayList2 = PagingUtils.LJII(list3, rect, z4, interfaceC2215871BhG2);
                                    PagingUtils.calculateCoordinate(rect, arrayList2);
                                    if (arrayList2.isEmpty()) {
                                        DurationTxtSDKMonitor.LIZLLL(readerMonitor2, DurationTxtSDKMonitor.PageCoreFailCode.PAGE_LIST_EMPTY, true);
                                    } else {
                                        DurationTxtSDKMonitor.LJ(readerMonitor2, list3.size(), jRecordStart2, ((LinkedList) arrayList2).size(), true);
                                    }
                                } else {
                                    DurationTxtSDKMonitor.LIZLLL(readerMonitor2, DurationTxtSDKMonitor.PageCoreFailCode.LINE_LIST_EMPTY, true);
                                    arrayList2 = new ArrayList();
                                }
                            }
                        } else if (z2) {
                            IReaderMonitor readerMonitor3 = readerClient3.getReaderMonitor();
                            List<IDragonLine> list4 = c2215831BhC2.LIZIZ;
                            InterfaceC2215871BhG interfaceC2215871BhG3 = this.LIZ;
                            if (list4 != null && !list4.isEmpty()) {
                                long jRecordStart3 = DurationMonitor.recordStart();
                                arrayList2 = PagingUtils.LJ(list4, rect, interfaceC2215871BhG3, 0);
                                PagingUtils.calculateCoordinate(rect, arrayList2);
                                if (arrayList2.isEmpty()) {
                                    DurationEpubSDKMonitor.LIZJ(readerMonitor3, DurationEpubSDKMonitor.PageCoreFailCode.PAGE_LIST_EMPTY, false);
                                } else {
                                    DurationEpubSDKMonitor.LIZLLL(readerMonitor3, list4.size(), jRecordStart3, ((LinkedList) arrayList2).size(), false);
                                }
                            } else {
                                DurationEpubSDKMonitor.LIZJ(readerMonitor3, DurationEpubSDKMonitor.PageCoreFailCode.LINE_LIST_EMPTY, false);
                                arrayList2 = new ArrayList();
                            }
                        } else {
                            IReaderMonitor readerMonitor4 = readerClient3.getReaderMonitor();
                            List<IDragonLine> list5 = c2215831BhC2.LIZIZ;
                            InterfaceC2215871BhG interfaceC2215871BhG4 = this.LIZ;
                            if (list5 != null && !list5.isEmpty()) {
                                long jRecordStart4 = DurationMonitor.recordStart();
                                arrayList2 = PagingUtils.LJI(list5, rect, interfaceC2215871BhG4, 0);
                                PagingUtils.calculateCoordinate(rect, arrayList2);
                                if (arrayList2.isEmpty()) {
                                    DurationTxtSDKMonitor.LIZLLL(readerMonitor4, DurationTxtSDKMonitor.PageCoreFailCode.PAGE_LIST_EMPTY, false);
                                } else {
                                    DurationTxtSDKMonitor.LJ(readerMonitor4, list5.size(), jRecordStart4, ((LinkedList) arrayList2).size(), false);
                                }
                            } else {
                                DurationTxtSDKMonitor.LIZLLL(readerMonitor4, DurationTxtSDKMonitor.PageCoreFailCode.LINE_LIST_EMPTY, false);
                                arrayList2 = new ArrayList();
                            }
                        }
                        final ArrayList arrayList3 = new ArrayList();
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            IDragonPage iDragonPage = (IDragonPage) arrayList2.get(i2);
                            if (iDragonPage instanceof PageData) {
                                arrayList3.add(iDragonPage);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                            PageData pageData = (PageData) arrayList3.get(i3);
                            pageData.updateOriginalPageCount(arrayList3.size());
                            pageData.updateOriginalIndex(i3);
                        }
                        IRawDataObservable rawDataObservable = c2215831BhC2.LIZ.getRawDataObservable();
                        c2215831BhC2.LIZJ.getChapterId();
                        rawDataObservable.dispatch(new Object(arrayList3) { // from class: X.1BhJ
                            public final List<IDragonPage> LIZ;

                            {
                                this.LIZ = arrayList3;
                            }
                        });
                        ReaderLog.LIZIZ("章节原始内容排版完成, chapterId = %s, page size = %d. 耗时: %dms.", c2215831BhC2.LIZJ.getChapterId(), Integer.valueOf(arrayList2.size()), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                        readerClient3.c.onOriginalDataPagingEnd(c2215831BhC2.LIZJ.getChapterId(), c2215831BhC2.LIZJ.getChapterName());
                        return new C2215861BhF(c2215831BhC2.LIZJ.getChapterId(), arrayList2);
                    }
                });
                this.b = c2215711Bh0;
            }
            try {
                c2215861BhFLIZ = new C2215821BhB(c2215831BhC, c2215711Bh0.LIZ, 0).LIZ(c2215831BhC);
                if (i >= g) {
                    break;
                }
            } catch (Exception e) {
                throw e;
            }
        } while (!isLayoutSatisfied(c2215861BhFLIZ));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("排版次数 ");
        sb.append(i);
        ReaderLog.i(StringBuilderCache.release(sb), new Object[0]);
        layoutLineEnd(chapterInfo.getChapterId(), z, list, c2215861BhFLIZ);
        return c2215861BhFLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00be  */
    @Override // com.dragon.reader.lib.parserlevel.IChapterParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.dragon.reader.lib.parserlevel.model.ParseAndLayoutResult parseContentAndLayout(com.dragon.reader.lib.parserlevel.model.ContentParserArgs r12) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dragon.reader.parser.normal.AbsChapterParser.parseContentAndLayout(com.dragon.reader.lib.parserlevel.model.ContentParserArgs):com.dragon.reader.lib.parserlevel.model.ParseAndLayoutResult");
    }

    public void layoutLineStart(String str, boolean z) {
        C1234500i7Z c1234500i7Z = f.get();
        if (c1234500i7Z != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("layoutLine");
            sb.append(str);
            c1234500i7Z.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    public void parseContentStart(String str, boolean z) {
        C1234500i7Z c1234500i7Z = f.get();
        if (c1234500i7Z != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parseOriginalContent");
            sb.append(str);
            c1234500i7Z.LIZIZ(StringBuilderCache.release(sb));
        }
    }

    public final List<IDragonPage> layout(List<? extends IDragonLine> list, ChapterInfo chapterInfo) throws Exception {
        ThreadLocal<C1234500i7Z> threadLocal = f;
        threadLocal.set(new C1234500i7Z());
        ArrayList arrayList = new ArrayList(list);
        ImmutableRect immutableRectLJFF = LJFF();
        C2215861BhF c2215861BhFLJI = LJI(new C2215741Bh3(arrayList, chapterInfo, true, immutableRectLJFF));
        C20317614Vf.LIZ("分页完成");
        if (c2215861BhFLJI.LIZIZ.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("重新分页失败,rect=");
            sb.append(immutableRectLJFF);
            ReaderLog.i(StringBuilderCache.release(sb), new Object[0]);
        }
        threadLocal.remove();
        return c2215861BhFLJI.LIZIZ;
    }

    public void parseLineEnd(LineParserResult lineParserResult, int i) throws JSONException {
        ReaderClient readerClient = this.d;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
        }
        IReaderMonitor readerMonitor = readerClient.getReaderMonitor();
        if (readerMonitor != null) {
            C2216481BiF c2216481BiF = (C2216481BiF) readerMonitor;
            String str = lineParserResult.LIZ;
            C1234500i7Z c1234500i7Z = f.get();
            if (c1234500i7Z != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parseLine");
                sb.append(str);
                Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime() - c1234500i7Z.LIZ(StringBuilderCache.release(sb)));
                if (lValueOf != null) {
                    long jLongValue = lValueOf.longValue();
                    if (lineParserResult.LIZIZ.isEmpty()) {
                        c2216481BiF.monitorSDKAssignDuration("bdreader_chapter_content_layout_duration", false, jLongValue);
                        ReaderClient readerClient2 = this.d;
                        if (readerClient2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
                        }
                        if (ReaderUtils.isEpub(readerClient2)) {
                            c2216481BiF.monitorSDKAssignDuration("bdreader_chapter_content_layout_duration_epub", false, jLongValue);
                            return;
                        }
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("分行完成. chapterId = ");
                    sb2.append(lineParserResult.LIZ);
                    sb2.append(", line size = ");
                    sb2.append(lineParserResult.LIZIZ.size());
                    sb2.append(". 耗时: ");
                    sb2.append(jLongValue);
                    sb2.append(" ms.");
                    ReaderLog.LIZIZ(StringBuilderCache.release(sb2), new Object[0]);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("line_count", lineParserResult.LIZIZ.size());
                        jSONObject.put("char_count", i);
                        ReaderClient readerClient3 = this.d;
                        if (readerClient3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
                        }
                        jSONObject.put("ab_chinese_english_layout_line", readerClient3.getOptimizeConfig().getChineseEnglishLayoutLine());
                    } catch (JSONException unused) {
                    }
                    c2216481BiF.LIZIZ("bdreader_chapter_content_layout_duration", true, jLongValue, null, jSONObject);
                    ReaderClient readerClient4 = this.d;
                    if (readerClient4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("readerClient");
                    }
                    if (!ReaderUtils.isEpub(readerClient4)) {
                        return;
                    }
                    c2216481BiF.LIZIZ("bdreader_chapter_content_layout_duration_epub", true, jLongValue, null, jSONObject);
                    return;
                }
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.dragon.reader.lib.support.DefaultReaderMonitor");
    }

    @Override // com.dragon.reader.lib.parserlevel.IChapterParser
    public boolean relayoutByCompress(List<? extends IDragonPage> list, int i) {
        boolean z;
        float margin;
        boolean z2;
        int iAbs;
        boolean z3;
        if (list.isEmpty()) {
            return false;
        }
        ReaderClient readerClient = this.d;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
        }
        IRectProvider rectProvider = readerClient.getRectProvider();
        Intrinsics.checkExpressionValueIsNotNull(rectProvider, "readerClient.rectProvider");
        Rect rect = new Rect(rectProvider.getRect());
        ReaderClient readerClient2 = this.d;
        if (readerClient2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
        }
        IReaderConfig readerConfig = readerClient2.getReaderConfig();
        Intrinsics.checkExpressionValueIsNotNull(readerConfig, "readerClient.readerConfig");
        int bottomSpaceHeight = readerConfig.getBottomSpaceHeight();
        rect.bottom -= bottomSpaceHeight;
        if (bottomSpaceHeight > 0) {
            z = true;
        } else {
            z = false;
        }
        int iHeight = rect.height();
        for (IDragonPage iDragonPage : list) {
            if (iDragonPage instanceof PageData) {
                PageData pageData = (PageData) iDragonPage;
                int iHeight2 = (int) (iHeight - pageData.getCanvasRect().height());
                if (iHeight2 != 0) {
                    float f2 = 1.0f;
                    if (iHeight2 > 0) {
                        ListProxy<IDragonLine> lineList = pageData.getLineList();
                        RectF canvasRect = pageData.getCanvasRect();
                        float f3 = iHeight2;
                        float fHeight = canvasRect.height() + f3;
                        float f4 = 1.1f;
                        while (true) {
                            Iterator<IDragonLine> it = lineList.iterator();
                            float margin2 = 0.0f;
                            while (it.hasNext()) {
                                IDragonLine next = it.next();
                                margin2 += (next.getMargin(Margin.BOTTOM) + next.getMargin(Margin.TOP)) * (f4 - 1.0f);
                            }
                            if (margin2 > f3) {
                                f4 -= 0.1f;
                                z3 = true;
                                break;
                            }
                            f4 += 0.1f;
                            if (f4 >= 3.0f) {
                                z3 = false;
                                break;
                            }
                        }
                        ReaderLog.i("当前页目标空间为: %f, canCompress = %s, 压缩比例为: %f", Float.valueOf(fHeight), Boolean.valueOf(z3), Float.valueOf(f4));
                        if (z3) {
                            PagingUtils.LIZLLL(pageData, canvasRect, f4);
                        }
                    } else {
                        int i2 = -iHeight2;
                        ListProxy<IDragonLine> lineList2 = pageData.getLineList();
                        RectF canvasRect2 = pageData.getCanvasRect();
                        float fHeight2 = ((int) canvasRect2.height()) - pageData.getDirtyRect().height();
                        float f5 = 0.9f;
                        do {
                            float f6 = f2 - f5;
                            Iterator<IDragonLine> it2 = lineList2.iterator();
                            margin = fHeight2;
                            while (it2.hasNext()) {
                                IDragonLine next2 = it2.next();
                                margin += (next2.getMargin(Margin.BOTTOM) + next2.getMargin(Margin.TOP)) * f6;
                            }
                            if (margin >= i2) {
                                z2 = true;
                            } else {
                                z2 = false;
                                if (0 == 0) {
                                    f5 -= 0.1f;
                                }
                            }
                            f2 = 1.0f;
                            if (f5 <= 0.0f) {
                                break;
                            }
                        } while (!z2);
                        ReaderLog.i("当前页可以压缩出的空间为: %f, 当前需要空间为: %d, canCompress = %s, 压缩比例为: %f", Float.valueOf(margin), Integer.valueOf(i2), Boolean.valueOf(z2), Float.valueOf(f5));
                        if (z2) {
                            PagingUtils.LIZLLL(pageData, canvasRect2, f5);
                        }
                    }
                    pageData.getCanvasRect().set(rect);
                    if (z) {
                        iAbs = Math.abs(iHeight2);
                    } else {
                        iAbs = 0;
                    }
                    pageData.setSpaceHeight(iAbs);
                    pageData.clearDirtyRect();
                }
            }
        }
        PagingUtils.calculateCoordinate(rect, list);
        return true;
    }

    public void parseContentEnd(boolean z, ContentParseResult contentParseResult, List<? extends RawData> list) throws JSONException {
        String chapterId = contentParseResult.LIZ.getChapterId();
        C1234500i7Z c1234500i7Z = f.get();
        if (c1234500i7Z != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parseOriginalContent");
            sb.append(chapterId);
            Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime() - c1234500i7Z.LIZ(StringBuilderCache.release(sb)));
            if (lValueOf != null) {
                long jLongValue = lValueOf.longValue();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cache", z);
                    ReaderClient readerClient = this.d;
                    if (readerClient == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("readerClient");
                    }
                    jSONObject.put("use_tagsoup_optimized", readerClient.getOptimizeConfig().enableTagsoupOptimized());
                    ReaderClient readerClient2 = this.d;
                    if (readerClient2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("readerClient");
                    }
                    IReaderMonitor readerMonitor = readerClient2.getReaderMonitor();
                    if (readerMonitor != null) {
                        C2216481BiF c2216481BiF = (C2216481BiF) readerMonitor;
                        if (contentParseResult.LIZIZ.isEmpty()) {
                            c2216481BiF.LIZIZ("bdreader_chapter_content_parser_duration", false, jLongValue, jSONObject, null);
                            ReaderClient readerClient3 = this.d;
                            if (readerClient3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("readerClient");
                            }
                            if (ReaderUtils.isEpub(readerClient3)) {
                                c2216481BiF.LIZIZ("bdreader_chapter_content_parser_duration_epub", false, jLongValue, jSONObject, null);
                                return;
                            }
                            return;
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("char_count", RawDataExKt.getTextLength(list));
                        c2216481BiF.LIZIZ("bdreader_chapter_content_parser_duration", true, jLongValue, jSONObject, jSONObject2);
                        ReaderClient readerClient4 = this.d;
                        if (readerClient4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
                        }
                        if (ReaderUtils.isEpub(readerClient4)) {
                            c2216481BiF.LIZIZ("bdreader_chapter_content_parser_duration_epub", true, jLongValue, jSONObject, jSONObject2);
                            return;
                        }
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.dragon.reader.lib.support.DefaultReaderMonitor");
                } catch (JSONException unused) {
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x00c7, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void layoutLineEnd(java.lang.String r23, boolean r24, java.util.List<? extends com.dragon.reader.lib.parserlevel.model.line.IDragonLine> r25, X.C2215861BhF r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dragon.reader.parser.normal.AbsChapterParser.layoutLineEnd(java.lang.String, boolean, java.util.List, X.1BhF):void");
    }

    @Override // com.dragon.reader.lib.parserlevel.IChapterParser
    public List<IDragonPage> relayout(ChapterInfo chapterInfo, List<? extends IDragonPage> list, IDragonPage iDragonPage, int i) {
        List listFilterIsInstance;
        C2215701Bgz c2215701Bgz;
        List<IDragonPage> relayoutAfterPages;
        C2215701Bgz c2215701Bgz2;
        C2215701Bgz c2215701Bgz3;
        C2215701Bgz c2215701Bgz4;
        boolean z = false;
        if (!(iDragonPage instanceof ContentPage)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[relayout] fromPage is not ContentPage: ");
            sb.append(iDragonPage);
            ReaderLog.w(StringBuilderCache.release(sb), new Object[0]);
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (list != null && (listFilterIsInstance = CollectionsKt___CollectionsJvmKt.filterIsInstance(list, ContentPage.class)) != null) {
            int iIndexOf = listFilterIsInstance.indexOf(iDragonPage);
            if (iIndexOf >= 0 && iIndexOf < listFilterIsInstance.size()) {
                List listSubList = listFilterIsInstance.subList(iIndexOf, listFilterIsInstance.size());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[relayout] old: ");
                sb2.append(listSubList.size());
                sb2.append(" pages \nfrom ");
                sb2.append(CollectionsKt___CollectionsKt.firstOrNull(listSubList));
                sb2.append("\nto ");
                sb2.append(CollectionsKt___CollectionsKt.lastOrNull(listSubList));
                ReaderLog.i(StringBuilderCache.release(sb2), new Object[0]);
                AFLambdaS406S0000000_47 aFLambdaS406S0000000_47 = AFLambdaS406S0000000_47.get$arr$(7);
                ArrayList arrayList = new ArrayList();
                Iterator it = listSubList.iterator();
                while (it.hasNext()) {
                    Iterator<IDragonLine> it2 = ((IDragonPage) it.next()).getLineList().iterator();
                    while (it2.hasNext()) {
                        IDragonLine next = it2.next();
                        if (((Boolean) aFLambdaS406S0000000_47.invoke(next)).booleanValue()) {
                            arrayList.add(next);
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[relayout] old: ");
                sb3.append(arrayList.size());
                sb3.append(" lines from ");
                sb3.append(CollectionsKt___CollectionsKt.firstOrNull((List) arrayList));
                sb3.append(" to ");
                sb3.append(CollectionsKt___CollectionsKt.lastOrNull((List) arrayList));
                ReaderLog.i(StringBuilderCache.release(sb3), new Object[0]);
                ReaderClient readerClient = this.d;
                if (readerClient == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("readerClient");
                }
                IRectProvider rectProvider = readerClient.getRectProvider();
                Intrinsics.checkExpressionValueIsNotNull(rectProvider, "readerClient.rectProvider");
                Rect relayoutRect = rectProvider.getRect();
                if (i > 0) {
                    relayoutRect.bottom = relayoutRect.top + i;
                }
                Intrinsics.checkExpressionValueIsNotNull(relayoutRect, "relayoutRect");
                int i2 = 0;
                while (true) {
                    i2++;
                    ReaderClient readerClient2 = this.d;
                    if (readerClient2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("readerClient");
                    }
                    IReaderConfig readerConfig = readerClient2.getReaderConfig();
                    Intrinsics.checkExpressionValueIsNotNull(readerConfig, "readerClient.readerConfig");
                    if (readerConfig.isUpDownPageMode()) {
                        ReaderClient readerClient3 = this.d;
                        if (readerClient3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
                        }
                        if (ReaderUtils.isEpub(readerClient3)) {
                            C2215711Bh0 c2215711Bh0 = this.b;
                            if (c2215711Bh0 != null) {
                                c2215701Bgz4 = c2215711Bh0.LIZIZ;
                            } else {
                                c2215701Bgz4 = null;
                            }
                            int originalIndex = iDragonPage.getOriginalIndex();
                            relayoutAfterPages = PagingUtils.LJFF(arrayList, relayoutRect, z, c2215701Bgz4);
                            LinkedList linkedList = (LinkedList) relayoutAfterPages;
                            int size = linkedList.size() + originalIndex;
                            for (int i3 = 0; i3 < linkedList.size(); i3++) {
                                IDragonPage iDragonPage2 = (IDragonPage) linkedList.get(i3);
                                if (iDragonPage2.isOriginalPage() && (iDragonPage2 instanceof PageData)) {
                                    PageData pageData = (PageData) iDragonPage2;
                                    pageData.updateOriginalPageCount(size);
                                    pageData.updateOriginalIndex(originalIndex + i3);
                                }
                            }
                            PagingUtils.calculateCoordinate(relayoutRect, relayoutAfterPages);
                        } else {
                            C2215711Bh0 c2215711Bh02 = this.b;
                            if (c2215711Bh02 != null) {
                                c2215701Bgz3 = c2215711Bh02.LIZIZ;
                            } else {
                                c2215701Bgz3 = null;
                            }
                            int originalIndex2 = iDragonPage.getOriginalIndex();
                            relayoutAfterPages = PagingUtils.LJII(arrayList, relayoutRect, false, c2215701Bgz3);
                            LinkedList linkedList2 = (LinkedList) relayoutAfterPages;
                            int size2 = linkedList2.size() + originalIndex2;
                            for (int i4 = 0; i4 < linkedList2.size(); i4++) {
                                IDragonPage iDragonPage3 = (IDragonPage) linkedList2.get(i4);
                                if (iDragonPage3.isOriginalPage() && (iDragonPage3 instanceof PageData)) {
                                    PageData pageData2 = (PageData) iDragonPage3;
                                    pageData2.updateOriginalPageCount(size2);
                                    pageData2.updateOriginalIndex(originalIndex2 + i4);
                                }
                            }
                            PagingUtils.calculateCoordinate(relayoutRect, relayoutAfterPages);
                        }
                    } else {
                        ReaderClient readerClient4 = this.d;
                        if (readerClient4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
                        }
                        if (ReaderUtils.isEpub(readerClient4)) {
                            C2215711Bh0 c2215711Bh03 = this.b;
                            if (c2215711Bh03 != null) {
                                c2215701Bgz2 = c2215711Bh03.LIZIZ;
                            } else {
                                c2215701Bgz2 = null;
                            }
                            int originalIndex3 = iDragonPage.getOriginalIndex();
                            relayoutAfterPages = PagingUtils.LJ(arrayList, relayoutRect, c2215701Bgz2, originalIndex3);
                            LinkedList linkedList3 = (LinkedList) relayoutAfterPages;
                            int size3 = linkedList3.size() + originalIndex3;
                            for (int i5 = 0; i5 < linkedList3.size(); i5++) {
                                IDragonPage iDragonPage4 = (IDragonPage) linkedList3.get(i5);
                                if (iDragonPage4.isOriginalPage() && (iDragonPage4 instanceof PageData)) {
                                    PageData pageData3 = (PageData) iDragonPage4;
                                    pageData3.updateOriginalPageCount(size3);
                                    pageData3.updateOriginalIndex(originalIndex3 + i5);
                                }
                            }
                            PagingUtils.calculateCoordinate(relayoutRect, relayoutAfterPages);
                        } else {
                            C2215711Bh0 c2215711Bh04 = this.b;
                            if (c2215711Bh04 != null) {
                                c2215701Bgz = c2215711Bh04.LIZIZ;
                            } else {
                                c2215701Bgz = null;
                            }
                            int originalIndex4 = iDragonPage.getOriginalIndex();
                            relayoutAfterPages = PagingUtils.LJI(arrayList, relayoutRect, c2215701Bgz, originalIndex4);
                            LinkedList linkedList4 = (LinkedList) relayoutAfterPages;
                            int size4 = linkedList4.size() + originalIndex4;
                            for (int i6 = 0; i6 < linkedList4.size(); i6++) {
                                IDragonPage iDragonPage5 = (IDragonPage) linkedList4.get(i6);
                                if (iDragonPage5.isOriginalPage() && (iDragonPage5 instanceof PageData)) {
                                    PageData pageData4 = (PageData) iDragonPage5;
                                    pageData4.updateOriginalPageCount(size4);
                                    pageData4.updateOriginalIndex(originalIndex4 + i6);
                                }
                            }
                            PagingUtils.calculateCoordinate(relayoutRect, relayoutAfterPages);
                        }
                    }
                    if (i2 >= g) {
                        break;
                    }
                    String chapterId = iDragonPage.getChapterId();
                    Intrinsics.checkExpressionValueIsNotNull(relayoutAfterPages, "relayoutAfterPages");
                    if (isLayoutSatisfied(new C2215861BhF(chapterId, relayoutAfterPages))) {
                        break;
                    }
                    z = false;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("排版次数 ");
                sb4.append(i2);
                ReaderLog.i(StringBuilderCache.release(sb4), new Object[0]);
                Intrinsics.checkExpressionValueIsNotNull(relayoutAfterPages, "relayoutAfterPages");
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[relayout] new: ");
                sb5.append(relayoutAfterPages.size());
                sb5.append(" pages \nfrom ");
                sb5.append(CollectionsKt___CollectionsKt.firstOrNull((List) relayoutAfterPages));
                sb5.append("\nto ");
                sb5.append(CollectionsKt___CollectionsKt.lastOrNull((List) relayoutAfterPages));
                ReaderLog.i(StringBuilderCache.release(sb5), new Object[0]);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(listFilterIsInstance.subList(0, iIndexOf));
                arrayList2.addAll(relayoutAfterPages);
                return arrayList2;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("[relayout] fromPageIndex is ");
            sb6.append(iDragonPage);
            sb6.append(" not in 0..");
            sb6.append(listFilterIsInstance.size());
            ReaderLog.w(StringBuilderCache.release(sb6), new Object[0]);
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}

package com.dragon.reader.parser.normal.line;

import X.C2216051BhY;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.ChapterInfo;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.model.LineParserArgs;
import com.dragon.reader.lib.monitor.CommonConst$STATUS;
import com.dragon.reader.lib.monitor.IReaderMonitor;
import com.dragon.reader.lib.monitor.TimeAccumulator;
import com.dragon.reader.lib.monitor.duration.DurationMonitor;
import com.dragon.reader.lib.parserlevel.AbsLayoutHandler;
import com.dragon.reader.lib.parserlevel.model.Margin;
import com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine;
import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import com.dragon.reader.lib.parserlevel.model.line.AbsParagraphBindLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph;
import com.dragon.reader.lib.parserlevel.model.line.LineType;
import com.dragon.reader.lib.parserlevel.processor.IParagraphLayoutProcessor;
import com.dragon.reader.lib.parserlevel.processor.ParagraphLayoutChain;
import com.dragon.reader.parser.normal.delegate.DrawLineInvokeProxy;
import com.dragon.reader.parser.normal.delegate.IDrawLineHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes43.dex */
public abstract class AbsLineParser {
    public IDrawLineHandler LIZ;
    public DrawLineInvokeProxy LIZIZ;
    public final ReaderClient client;

    public abstract LineParserResult breakLine(LineParserArgs lineParserArgs);

    public abstract boolean isForceIndent();

    public abstract boolean useLocalParagraphId();

    public final ReaderClient getClient() {
        return this.client;
    }

    public AbsLineParser(ReaderClient readerClient) {
        this.client = readerClient;
    }

    public IDrawLineHandler initDrawLineHandler(ReaderClient readerClient) {
        return new C2216051BhY(readerClient);
    }

    public float getLineSpacing(float f) {
        return MathKt__MathJVMKt.roundToInt(1.75f * f) - f;
    }

    public final IDrawLineHandler getDrawLineHandler(ReaderClient readerClient) {
        if (this.LIZ == null) {
            this.LIZ = initDrawLineHandler(readerClient);
        }
        IDrawLineHandler iDrawLineHandler = this.LIZ;
        if (iDrawLineHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("drawLineHandler");
        }
        return iDrawLineHandler;
    }

    public final LineParserResult startBreakLine(LineParserArgs lineParserArgs) {
        List list;
        LineType lineType;
        LineType lineType2;
        LineParserResult lineParserResultBreakLine = breakLine(lineParserArgs);
        List<IDragonLine> list2 = lineParserResultBreakLine.LIZIZ;
        AbsLayoutHandler layoutHandler = this.client.getLayoutHandler();
        List<IDragonLine> list3 = list2;
        if (layoutHandler != null) {
            List<IParagraphLayoutProcessor> processorList = layoutHandler.getProcessorList();
            list3 = list2;
            if (processorList != null) {
                list3 = list2;
                if (!processorList.isEmpty()) {
                    long jRecordStart = DurationMonitor.recordStart();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    IDragonParagraph parentParagraph = null;
                    for (IDragonLine iDragonLine : list2) {
                        if (iDragonLine instanceof DragonMarkingLine) {
                            DragonMarkingLine dragonMarkingLine = (DragonMarkingLine) iDragonLine;
                            if (dragonMarkingLine.isParaFirstLine()) {
                                linkedHashMap.put(dragonMarkingLine.getParentParagraph(), iDragonLine);
                            }
                            if (dragonMarkingLine.isParaLastLine()) {
                                linkedHashMap2.put(dragonMarkingLine.getParentParagraph(), iDragonLine);
                            }
                            parentParagraph = dragonMarkingLine.getParentParagraph();
                        }
                    }
                    for (IParagraphLayoutProcessor iParagraphLayoutProcessor : processorList) {
                        Intrinsics.checkExpressionValueIsNotNull(lineParserArgs.getChapterId(), "lineParserArgs.chapterId");
                        iParagraphLayoutProcessor.LIZ();
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    Collection collectionValues = linkedHashMap2.values();
                    Intrinsics.checkExpressionValueIsNotNull(collectionValues, "cacheParagraphTailLine.values");
                    List<AbsMarkingLine> list4 = CollectionsKt___CollectionsKt.toList(collectionValues);
                    String chapterId = lineParserArgs.getChapterId();
                    Intrinsics.checkExpressionValueIsNotNull(chapterId, "lineParserArgs.chapterId");
                    int index = this.client.getCatalogProvider().getIndex(chapterId);
                    LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                    int i = 0;
                    for (AbsMarkingLine absMarkingLine : list4) {
                        ArrayList arrayList = new ArrayList();
                        ReaderClient readerClient = this.client;
                        ChapterInfo chapterInfo = lineParserArgs.LIZ;
                        Intrinsics.checkExpressionValueIsNotNull(chapterInfo, "lineParserArgs.chapterInfo");
                        int id = absMarkingLine.getParentParagraph().getId();
                        LineType lineType3 = absMarkingLine.getLineType();
                        AbsMarkingLine absMarkingLine2 = (AbsMarkingLine) CollectionsKt___CollectionsKt.getOrNull(list4, i - 1);
                        if (absMarkingLine2 != null) {
                            lineType = absMarkingLine2.getLineType();
                        } else {
                            lineType = null;
                        }
                        i++;
                        AbsMarkingLine absMarkingLine3 = (AbsMarkingLine) CollectionsKt___CollectionsKt.getOrNull(list4, i);
                        if (absMarkingLine3 != null) {
                            lineType2 = absMarkingLine3.getLineType();
                        } else {
                            lineType2 = null;
                        }
                        try {
                            new ParagraphLayoutChain(new IParagraphLayoutProcessor.Source(readerClient, chapterInfo, index, id, lineType3, lineType, lineType2, Intrinsics.areEqual(absMarkingLine.getParentParagraph(), parentParagraph), arrayList, linkedHashMap5), processorList, 0).proceed();
                            IDragonParagraph parentParagraph2 = absMarkingLine.getParentParagraph();
                            ReaderClient readerClient2 = lineParserArgs.getReaderClient();
                            Intrinsics.checkExpressionValueIsNotNull(readerClient2, "lineParserArgs.readerClient");
                            IReaderConfig readerConfig = readerClient2.getReaderConfig();
                            Intrinsics.checkExpressionValueIsNotNull(readerConfig, "lineParserArgs.readerClient.readerConfig");
                            float paraTextSize = readerConfig.getParaTextSize();
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                Pair pair = (Pair) it.next();
                                if (pair.getFirst() == IParagraphLayoutProcessor.Position.HEAD) {
                                    ((IParagraphLayoutProcessor.Attachment) pair.getSecond()).getLine().setParentParagraph(parentParagraph2);
                                    if (((IParagraphLayoutProcessor.Attachment) pair.getSecond()).getWithSpace()) {
                                        ((IParagraphLayoutProcessor.Attachment) pair.getSecond()).getLine().setMargin(Margin.BOTTOM, getLineSpacing(paraTextSize));
                                    }
                                    arrayList2.add(((IParagraphLayoutProcessor.Attachment) pair.getSecond()).getLine());
                                } else {
                                    ((IParagraphLayoutProcessor.Attachment) pair.getSecond()).getLine().setParentParagraph(parentParagraph2);
                                    if (((IParagraphLayoutProcessor.Attachment) pair.getSecond()).getWithSpace()) {
                                        ((IParagraphLayoutProcessor.Attachment) pair.getSecond()).getLine().setMargin(Margin.TOP, getLineSpacing(paraTextSize));
                                    }
                                    arrayList3.add(((IParagraphLayoutProcessor.Attachment) pair.getSecond()).getLine());
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                linkedHashMap3.put(parentParagraph2, arrayList2);
                            }
                            if (!arrayList3.isEmpty()) {
                                linkedHashMap4.put(parentParagraph2, arrayList3);
                            }
                        } catch (Exception e) {
                            int readerType = this.client.getReaderConfig().getReaderType(this.client.getBookProviderProxy().getBookId());
                            IReaderMonitor readerMonitor = this.client.getReaderMonitor();
                            Intrinsics.checkExpressionValueIsNotNull(readerMonitor, "client.readerMonitor");
                            DurationMonitor.recordParaBindProcessEnd(readerMonitor, readerType, System.nanoTime() - jRecordStart, this.client.getOptimizeConfig().useTTEngine(), CommonConst$STATUS.FAIL);
                            throw e;
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (IDragonLine iDragonLine2 : list2) {
                        if (!(iDragonLine2 instanceof DragonMarkingLine)) {
                            arrayList4.add(iDragonLine2);
                        } else {
                            DragonMarkingLine dragonMarkingLine2 = (DragonMarkingLine) iDragonLine2;
                            if (dragonMarkingLine2.isParaFirstLine()) {
                                Margin margin = Margin.TOP;
                                float margin2 = iDragonLine2.getMargin(margin);
                                List list5 = (List) linkedHashMap3.get(((AbsMarkingLine) iDragonLine2).getParentParagraph());
                                if (list5 != null) {
                                    IDragonLine iDragonLine3 = (IDragonLine) CollectionsKt___CollectionsKt.firstOrNull(list5);
                                    if (iDragonLine3 != null) {
                                        iDragonLine3.setMargin(margin, margin2);
                                    }
                                    arrayList4.addAll(list5);
                                    iDragonLine2.setMargin(margin, 0.0f);
                                }
                            }
                            arrayList4.add(iDragonLine2);
                            if (dragonMarkingLine2.isParaLastLine() && (list = (List) linkedHashMap4.get(dragonMarkingLine2.getParentParagraph())) != null) {
                                Margin margin3 = Margin.BOTTOM;
                                float margin4 = iDragonLine2.getMargin(margin3);
                                IDragonLine iDragonLine4 = (IDragonLine) CollectionsKt___CollectionsKt.last(list);
                                if (iDragonLine4 instanceof AbsParagraphBindLine) {
                                    iDragonLine4.getClass();
                                }
                                iDragonLine4.setMargin(margin3, iDragonLine4.getMargin(margin3) + margin4);
                                if (!(iDragonLine4 instanceof AbsDragonLine)) {
                                    iDragonLine4 = null;
                                }
                                AbsDragonLine absDragonLine = (AbsDragonLine) iDragonLine4;
                                if (absDragonLine != null) {
                                    absDragonLine.setHiddenHeight(margin4);
                                }
                                arrayList4.addAll(list);
                                iDragonLine2.setMargin(margin3, 0.0f);
                            }
                        }
                    }
                    int readerType2 = this.client.getReaderConfig().getReaderType(this.client.getBookProviderProxy().getBookId());
                    IReaderMonitor readerMonitor2 = this.client.getReaderMonitor();
                    Intrinsics.checkExpressionValueIsNotNull(readerMonitor2, "client.readerMonitor");
                    DurationMonitor.recordParaBindProcessEnd(readerMonitor2, readerType2, System.nanoTime() - jRecordStart, this.client.getOptimizeConfig().useTTEngine(), CommonConst$STATUS.SUCCESS);
                    list3 = arrayList4;
                }
            }
        }
        return new LineParserResult(lineParserResultBreakLine.LIZ, list3);
    }

    public final IDrawLineHandler getDrawLineHandlerProxy(ReaderClient readerClient, TimeAccumulator timeAccumulator) {
        if (this.LIZIZ == null) {
            this.LIZIZ = new DrawLineInvokeProxy(getDrawLineHandler(readerClient), TimeAccumulator.KEY.LAYOUT_DRAW_LINE, timeAccumulator);
        }
        DrawLineInvokeProxy drawLineInvokeProxy = this.LIZIZ;
        if (drawLineInvokeProxy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("drawLineHandlerProxy");
        }
        return drawLineInvokeProxy;
    }
}

package com.dragon.reader.lib.datalevel.model;

import X.C2215731Bh2;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.parserlevel.model.RawData;
import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import com.dragon.reader.lib.parserlevel.model.line.AbsParagraphBindLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.util.ReaderUtils;
import com.dragon.reader.lib.util.exfunction.PageExKt;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS406S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes43.dex */
public final class Chapter extends AbsExtra {
    public static final C2215731Bh2 Companion = new Object() { // from class: X.1Bh2
    };
    public static final long serialVersionUID = -1621941881578L;
    public final String chapterId;
    public final String chapterName;
    public List<? extends IDragonPage> layoutPageList;
    public List<? extends IDragonPage> pageList;
    public int parseMode;
    public List<RawData> rawDataList;
    public String version = "";
    public String contentMd5 = "";

    public final String getChapterId() {
        return this.chapterId;
    }

    public final String getChapterName() {
        return this.chapterName;
    }

    public final String getContentMd5() {
        return this.contentMd5;
    }

    public final int getParseMode() {
        return this.parseMode;
    }

    public final String getVersion() {
        return this.version;
    }

    public final synchronized List<IDragonPage> getLayoutPageList$reader_release() {
        return this.layoutPageList;
    }

    public final synchronized List<IDragonPage> getPageList() {
        return this.pageList;
    }

    public final int getContentLength() {
        List<IDragonPage> pageList = getPageList();
        int length = 0;
        if (pageList != null) {
            Iterator<T> it = pageList.iterator();
            while (it.hasNext()) {
                Iterator<IDragonLine> it2 = ((IDragonPage) it.next()).getLineList().iterator();
                while (it2.hasNext()) {
                    IDragonLine next = it2.next();
                    if (next instanceof AbsMarkingLine) {
                        length += ((AbsMarkingLine) next).getText().length();
                    }
                }
            }
        }
        return length;
    }

    public final List<RawData> getParagraphList() {
        if (this.rawDataList == null) {
            this.rawDataList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            for (IDragonLine iDragonLine : PageExKt.LIZ(getPageList())) {
                if (iDragonLine instanceof AbsMarkingLine) {
                    AbsMarkingLine absMarkingLine = (AbsMarkingLine) iDragonLine;
                    sb.append(absMarkingLine.getText());
                    if (absMarkingLine.isParagraphLastLine()) {
                        List<RawData> list = this.rawDataList;
                        if (list == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rawDataList");
                        }
                        list.add(new RawData(absMarkingLine.getParentParagraph().getId(), sb.toString(), absMarkingLine.getParentParagraph().getType()));
                        StringsKt.clear(sb);
                    }
                }
            }
        }
        List<RawData> list2 = this.rawDataList;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rawDataList");
        }
        return list2;
    }

    public final void setParseMode(int i) {
        this.parseMode = i;
    }

    public final void setContentMd5(String str) {
        if (str == null) {
            str = "";
        }
        this.contentMd5 = str;
    }

    public final void setVersion(String str) {
        if (str == null) {
            str = "";
        }
        this.version = str;
    }

    public static final /* synthetic */ List access$getRawDataList$p(Chapter chapter) {
        List<RawData> list = chapter.rawDataList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rawDataList");
        }
        return list;
    }

    public final void setParagraphList(List<? extends RawData> list) {
        List<RawData> list2 = this.rawDataList;
        if (list2 == null) {
            this.rawDataList = new ArrayList();
        } else {
            list2.clear();
        }
        List<RawData> list3 = this.rawDataList;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rawDataList");
        }
        list3.addAll(list);
    }

    public final String getParagraphContent(IDragonLine iDragonLine) {
        IDragonParagraph parentParagraph;
        if (iDragonLine instanceof AbsMarkingLine) {
            parentParagraph = ((AbsMarkingLine) iDragonLine).getParentParagraph();
        } else if (iDragonLine instanceof AbsParagraphBindLine) {
            parentParagraph = ((AbsParagraphBindLine) iDragonLine).p;
            if (parentParagraph == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paragraph");
            }
        } else {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (IDragonLine iDragonLine2 : PageExKt.LIZ(getPageList())) {
            if (iDragonLine2 instanceof AbsMarkingLine) {
                AbsMarkingLine absMarkingLine = (AbsMarkingLine) iDragonLine2;
                if (Intrinsics.areEqual(absMarkingLine.getParentParagraph(), parentParagraph)) {
                    sb.append(absMarkingLine.getText().getText());
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        return string;
    }

    public final String getParseContent(ReaderClient readerClient) {
        HashMap<String, DateFormat> map = ReaderUtils.LIZ;
        int readerType = readerClient.getReaderConfig().getReaderType(readerClient.getBookProviderProxy().getBookId());
        if (!readerClient.getOptimizeConfig().useTTEngine() && ((readerType == 0 || readerType == 1) && !readerClient.getOptimizeConfig().isReaderCombineParser())) {
            return PageExKt.LIZIZ(getPageList(), AFLambdaS406S0000000_47.get$arr$(6));
        }
        return PageExKt.LIZIZ(getPageList(), null);
    }

    public final void setChapter(Chapter chapter) {
        if (chapter.version.length() > 0) {
            this.version = chapter.version;
        }
        if (chapter.contentMd5.length() > 0) {
            this.contentMd5 = chapter.contentMd5;
        }
        List<RawData> list = chapter.rawDataList;
        if (list != null) {
            List<RawData> list2 = this.rawDataList;
            if (list2 != null) {
                list2.clear();
                List<RawData> list3 = this.rawDataList;
                if (list3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rawDataList");
                }
                List<RawData> list4 = chapter.rawDataList;
                if (list4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rawDataList");
                }
                list3.addAll(list4);
            } else {
                this.rawDataList = list;
            }
        }
        synchronized (this) {
            this.pageList = chapter.pageList;
            this.layoutPageList = chapter.layoutPageList;
        }
        this.parseMode = chapter.parseMode;
    }

    public Chapter(String str, String str2, List<? extends IDragonPage> list, List<? extends IDragonPage> list2) {
        this.chapterId = str;
        this.chapterName = str2;
        this.pageList = list;
        this.layoutPageList = list2;
    }
}

package com.dragon.reader.parser.normal.page.processor;

import X.C2215781Bh7;
import X.InterfaceC2215871BhG;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import com.dragon.reader.lib.interfaces.IEpubLine;
import com.dragon.reader.lib.model.BreakType;
import com.dragon.reader.lib.parserlevel.model.Margin;
import com.dragon.reader.lib.parserlevel.model.line.AbsBackgroundLine;
import com.dragon.reader.lib.parserlevel.model.line.AbsDragonLine;
import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import com.dragon.reader.lib.parserlevel.model.line.AbsParagraphBindLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.lib.parserlevel.model.page.AbsDragonPage;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.utils.ListProxy;
import com.dragon.reader.lib.utils.ListUtils;
import com.dragon.reader.parser.normal.line.BackgroundLine;
import com.dragon.reader.parser.normal.page.PageData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes43.dex */
public class PagingUtils {
    public static float LIZJ(IDragonLine iDragonLine) {
        return iDragonLine.getMeasuredHeight() + iDragonLine.getMargin(Margin.TOP) + iDragonLine.getMargin(Margin.BOTTOM);
    }

    public static BreakType LIZIZ(IDragonLine iDragonLine) {
        if (iDragonLine instanceof AbsMarkingLine) {
            AbsMarkingLine absMarkingLine = (AbsMarkingLine) iDragonLine;
            if (absMarkingLine.isParagraphFirstLine()) {
                return absMarkingLine.getParentParagraph().getBreakBefore();
            }
            return BreakType.Auto;
        }
        if (iDragonLine instanceof BackgroundLine) {
            return ((AbsBackgroundLine) iDragonLine).getBreakBefore();
        }
        return BreakType.Auto;
    }

    public static void LIZ(IDragonLine iDragonLine, List<String> list) {
        String str = (String) iDragonLine.getTag("tag_fragment_id");
        if (!TextUtils.isEmpty(str) && !list.contains(str)) {
            list.add(str);
        }
    }

    public static void LJIIIIZZ(IDragonLine iDragonLine, RectF rectF) {
        rectF.top += iDragonLine.getMargin(Margin.TOP);
        float margin = rectF.right - iDragonLine.getMargin(Margin.RIGHT);
        float margin2 = rectF.left + iDragonLine.getMargin(Margin.LEFT);
        iDragonLine.setRectF(margin2, rectF.top, margin - margin2);
        rectF.top += iDragonLine.getMeasuredHeight() + iDragonLine.getMargin(Margin.BOTTOM);
    }

    public static void calculateCoordinate(Rect rect, List<IDragonPage> list) {
        for (IDragonPage iDragonPage : list) {
            if (iDragonPage instanceof PageData) {
                ListProxy<IDragonLine> lineList = ((AbsDragonPage) iDragonPage).getLineList();
                float measuredHeight = rect.top;
                for (int i = 0; i < lineList.size(); i++) {
                    IDragonLine iDragonLine = lineList.get(i);
                    if (iDragonLine instanceof AbsDragonLine) {
                        ((AbsDragonLine) iDragonLine).setParentPage(iDragonPage);
                    }
                    if ((iDragonLine instanceof AbsMarkingLine) || (iDragonLine instanceof AbsParagraphBindLine)) {
                        float margin = measuredHeight + iDragonLine.getMargin(Margin.TOP);
                        float margin2 = rect.left + iDragonLine.getMargin(Margin.LEFT);
                        iDragonLine.setRectF(margin2, margin, (rect.right - iDragonLine.getMargin(Margin.RIGHT)) - margin2);
                        measuredHeight = margin + iDragonLine.getMeasuredHeight() + iDragonLine.getMargin(Margin.BOTTOM);
                    }
                }
            }
        }
    }

    public static void LIZLLL(PageData pageData, RectF rectF, float f) {
        ListProxy<IDragonLine> lineList = pageData.getLineList();
        float measuredHeight = rectF.top;
        pageData.setSpaceCompressFactory(pageData.getSpaceCompressFactory() * f);
        Iterator<IDragonLine> it = lineList.iterator();
        while (it.hasNext()) {
            IDragonLine next = it.next();
            Margin margin = Margin.TOP;
            next.setMargin(margin, next.getMargin(margin) * f);
            Margin margin2 = Margin.BOTTOM;
            next.setMargin(margin2, next.getMargin(margin2) * f);
            if (next instanceof IEpubLine) {
                ((IEpubLine) next).compressFrameTopBottom(pageData.getSpaceCompressFactory());
            }
            float margin3 = measuredHeight + next.getMargin(margin);
            float f2 = rectF.left;
            next.setRectF(f2, margin3, rectF.right - f2);
            measuredHeight = margin3 + next.getMeasuredHeight() + next.getMargin(margin2);
        }
    }

    public static List<IDragonPage> LJI(List<IDragonLine> list, Rect rect, InterfaceC2215871BhG interfaceC2215871BhG, int i) {
        int bottomSpaceHeight;
        LinkedList linkedList = new LinkedList();
        RectF rectF = new RectF(rect);
        ArrayList arrayList = new ArrayList();
        Rect rect2 = new Rect(rect);
        if (interfaceC2215871BhG == null) {
            bottomSpaceHeight = 0;
        } else {
            bottomSpaceHeight = interfaceC2215871BhG.getBottomSpaceHeight();
            rect2.bottom = rect.bottom - bottomSpaceHeight;
        }
        float fLIZJ = 0.0f;
        for (IDragonLine iDragonLine : list) {
            fLIZJ += LIZJ(iDragonLine);
            if (fLIZJ >= rect2.height() + iDragonLine.getMargin(Margin.BOTTOM) && !ListUtils.isEmpty(arrayList)) {
                int i2 = i + 1;
                PageData pageData = new PageData(i, arrayList);
                linkedList.add(pageData);
                pageData.getCanvasRect().set(rect2);
                pageData.setSpaceHeight(bottomSpaceHeight);
                if (interfaceC2215871BhG != null) {
                    interfaceC2215871BhG.LIZ();
                    rectF.top = rect.top;
                }
                fLIZJ = LIZJ(iDragonLine);
                arrayList = new ArrayList();
                arrayList.add(iDragonLine);
                i = i2;
            } else {
                arrayList.add(iDragonLine);
            }
            if (interfaceC2215871BhG != null) {
                LJIIIIZZ(iDragonLine, rectF);
                list.get(list.size() - 1);
                rect2.height();
                interfaceC2215871BhG.LIZIZ(arrayList);
                fLIZJ += 0.0f;
            }
        }
        if (!arrayList.isEmpty()) {
            PageData pageData2 = new PageData(i, arrayList);
            pageData2.getCanvasRect().set(rect2);
            pageData2.setSpaceHeight(bottomSpaceHeight);
            linkedList.add(pageData2);
            if (interfaceC2215871BhG != null) {
                interfaceC2215871BhG.LIZ();
            }
        }
        return linkedList;
    }

    public static List<IDragonPage> LJ(List<IDragonLine> list, Rect rect, InterfaceC2215871BhG interfaceC2215871BhG, int i) {
        int bottomSpaceHeight;
        LinkedList linkedList = new LinkedList();
        RectF rectF = new RectF(rect);
        C2215781Bh7 c2215781Bh7 = new C2215781Bh7(i);
        LinkedList linkedList2 = new LinkedList();
        Rect rect2 = new Rect(rect);
        if (interfaceC2215871BhG == null) {
            bottomSpaceHeight = 0;
        } else {
            bottomSpaceHeight = interfaceC2215871BhG.getBottomSpaceHeight();
        }
        rect2.bottom = rect.bottom - bottomSpaceHeight;
        String str = "";
        int i2 = 0;
        boolean z = false;
        float fLIZJ = 0.0f;
        for (IDragonLine iDragonLine : list) {
            boolean z2 = true;
            i2++;
            float fLIZJ2 = LIZJ(iDragonLine);
            String str2 = (String) iDragonLine.getTag("tag_group_id");
            if (!TextUtils.isEmpty(str2) && !str2.equals(str)) {
                fLIZJ2 = LIZJ(iDragonLine);
                z = false;
            }
            if (!TextUtils.isEmpty(str2) && !str2.equals(str) && !z) {
                int i3 = i2;
                while (true) {
                    if (i3 >= list.size()) {
                        break;
                    }
                    IDragonLine iDragonLine2 = list.get(i3);
                    if (!str2.equals(iDragonLine2.getTag("tag_group_id"))) {
                        break;
                    }
                    fLIZJ2 += LIZJ(iDragonLine2);
                    if (fLIZJ2 > rect2.height() + iDragonLine2.getMargin(Margin.BOTTOM)) {
                        fLIZJ2 = LIZJ(iDragonLine);
                        z = true;
                        break;
                    }
                    i3++;
                }
                str = str2;
            }
            float f = fLIZJ + fLIZJ2;
            if (f < rect2.height() + iDragonLine.getMargin(Margin.BOTTOM)) {
                z2 = false;
            }
            if ((LIZIZ(iDragonLine) == BreakType.Always || z2) && c2215781Bh7.LIZIZ()) {
                PageData pageDataLIZJ = c2215781Bh7.LIZJ();
                pageDataLIZJ.setFragmentIdList(linkedList2);
                pageDataLIZJ.setSpaceHeight(bottomSpaceHeight);
                linkedList2 = new LinkedList();
                linkedList.add(pageDataLIZJ);
                pageDataLIZJ.getCanvasRect().set(rect2);
                if (interfaceC2215871BhG != null) {
                    rectF.top = rect.top;
                    interfaceC2215871BhG.LIZ();
                }
                fLIZJ = LIZJ(iDragonLine);
                LIZ(iDragonLine, linkedList2);
            } else {
                fLIZJ = LIZJ(iDragonLine) + (f - fLIZJ2);
                LIZ(iDragonLine, linkedList2);
            }
            int size = ((ArrayList) c2215781Bh7.LIZJ).size();
            c2215781Bh7.LIZ(iDragonLine);
            LJIIIIZZ(iDragonLine, rectF);
            if (interfaceC2215871BhG != null && size != ((ArrayList) c2215781Bh7.LIZJ).size()) {
                ListUtils.LIZ(list);
                List<IDragonLine> list2 = c2215781Bh7.LIZJ;
                rect2.height();
                interfaceC2215871BhG.LIZIZ(list2);
                fLIZJ += 0.0f;
            }
        }
        if (c2215781Bh7.LIZIZ()) {
            PageData pageDataLIZJ2 = c2215781Bh7.LIZJ();
            pageDataLIZJ2.getCanvasRect().set(rect2);
            pageDataLIZJ2.setSpaceHeight(bottomSpaceHeight);
            pageDataLIZJ2.setFragmentIdList(linkedList2);
            linkedList.add(pageDataLIZJ2);
            if (interfaceC2215871BhG != null) {
                interfaceC2215871BhG.LIZ();
            }
        }
        return linkedList;
    }

    public static List<IDragonPage> LJII(List<IDragonLine> list, Rect rect, boolean z, InterfaceC2215871BhG interfaceC2215871BhG) {
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = new ArrayList();
        RectF rectF = new RectF(rect);
        Iterator<IDragonLine> it = list.iterator();
        float fLIZJ = 0.0f;
        while (it.hasNext()) {
            fLIZJ += LIZJ(it.next());
        }
        int i = 0;
        float fLIZJ2 = 0.0f;
        int i2 = 0;
        while (i < list.size()) {
            IDragonLine iDragonLine = list.get(i);
            fLIZJ2 += LIZJ(iDragonLine);
            if (fLIZJ2 >= rect.height() + iDragonLine.getMargin(Margin.BOTTOM) && !ListUtils.isEmpty(arrayList)) {
                if (fLIZJ < rect.height() && z) {
                    arrayList.add(iDragonLine);
                    fLIZJ -= LIZJ(iDragonLine);
                    if (interfaceC2215871BhG != null) {
                        LJIIIIZZ(iDragonLine, rectF);
                        list.size();
                        rect.height();
                        interfaceC2215871BhG.LIZIZ(arrayList);
                        fLIZJ2 += 0.0f;
                    }
                    int i3 = i + 1;
                    i = i3;
                    while (i3 < list.size()) {
                        IDragonLine iDragonLine2 = list.get(i3);
                        fLIZJ2 += LIZJ(iDragonLine2);
                        fLIZJ -= LIZJ(iDragonLine2);
                        arrayList.add(iDragonLine2);
                        if (interfaceC2215871BhG != null) {
                            LJIIIIZZ(iDragonLine2, rectF);
                            list.size();
                            rect.height();
                            interfaceC2215871BhG.LIZIZ(arrayList);
                            fLIZJ2 += 0.0f;
                        }
                        i3++;
                        i++;
                    }
                }
                int i4 = i2 + 1;
                PageData pageData = new PageData(i2, arrayList);
                pageData.getCanvasRect().set(rect);
                linkedList.add(pageData);
                if (interfaceC2215871BhG != null) {
                    interfaceC2215871BhG.LIZ();
                    rectF.top = rect.top;
                }
                arrayList = new ArrayList();
                if (i < list.size()) {
                    IDragonLine iDragonLine3 = list.get(i);
                    fLIZJ2 = LIZJ(iDragonLine3);
                    fLIZJ -= LIZJ(iDragonLine3);
                    arrayList.add(iDragonLine3);
                    if (interfaceC2215871BhG != null) {
                        LJIIIIZZ(iDragonLine3, rectF);
                        list.size();
                        rect.height();
                        interfaceC2215871BhG.LIZIZ(arrayList);
                        fLIZJ2 += 0.0f;
                    }
                }
                i2 = i4;
            } else {
                arrayList.add(iDragonLine);
                fLIZJ -= LIZJ(iDragonLine);
                if (interfaceC2215871BhG != null) {
                    LJIIIIZZ(iDragonLine, rectF);
                    list.size();
                    rect.height();
                    interfaceC2215871BhG.LIZIZ(arrayList);
                    fLIZJ2 += 0.0f;
                }
            }
            i++;
        }
        if (!arrayList.isEmpty()) {
            PageData pageData2 = new PageData(i2, arrayList);
            pageData2.getCanvasRect().set(rect);
            linkedList.add(pageData2);
            if (interfaceC2215871BhG != null) {
                interfaceC2215871BhG.LIZ();
            }
        }
        return linkedList;
    }

    public static List<IDragonPage> LJFF(List<IDragonLine> list, Rect rect, boolean z, InterfaceC2215871BhG interfaceC2215871BhG) {
        boolean z2;
        LinkedList linkedList = new LinkedList();
        C2215781Bh7 c2215781Bh7 = new C2215781Bh7(0);
        LinkedList linkedList2 = new LinkedList();
        RectF rectF = new RectF(rect);
        Iterator<IDragonLine> it = list.iterator();
        float fLIZJ = 0.0f;
        while (it.hasNext()) {
            fLIZJ += LIZJ(it.next());
        }
        String str = "";
        int i = 0;
        float fLIZJ2 = 0.0f;
        while (i < list.size()) {
            IDragonLine iDragonLine = list.get(i);
            fLIZJ2 += LIZJ(iDragonLine);
            if (fLIZJ2 >= rect.height() + iDragonLine.getMargin(Margin.BOTTOM)) {
                z2 = true;
            } else {
                z2 = false;
            }
            BreakType breakTypeLIZIZ = LIZIZ(iDragonLine);
            BreakType breakType = BreakType.Always;
            if ((breakTypeLIZIZ == breakType || z2) && c2215781Bh7.LIZIZ()) {
                if (breakTypeLIZIZ != breakType && fLIZJ < rect.height() && z) {
                    int size = ((ArrayList) c2215781Bh7.LIZJ).size();
                    c2215781Bh7.LIZ(iDragonLine);
                    fLIZJ -= LIZJ(iDragonLine);
                    if (interfaceC2215871BhG != null && size != ((ArrayList) c2215781Bh7.LIZJ).size()) {
                        LJIIIIZZ(iDragonLine, rectF);
                        list.size();
                        List<IDragonLine> list2 = c2215781Bh7.LIZJ;
                        rect.height();
                        interfaceC2215871BhG.LIZIZ(list2);
                        fLIZJ2 += 0.0f;
                    }
                    LIZ(iDragonLine, linkedList2);
                    int i2 = i + 1;
                    i = i2;
                    while (i2 < list.size()) {
                        IDragonLine iDragonLine2 = list.get(i2);
                        if (LIZIZ(iDragonLine2) == BreakType.Always) {
                            break;
                        }
                        fLIZJ2 += LIZJ(iDragonLine2);
                        fLIZJ -= LIZJ(iDragonLine2);
                        int size2 = ((ArrayList) c2215781Bh7.LIZJ).size();
                        c2215781Bh7.LIZ(iDragonLine2);
                        if (interfaceC2215871BhG != null && size2 != ((ArrayList) c2215781Bh7.LIZJ).size()) {
                            LJIIIIZZ(iDragonLine2, rectF);
                            list.size();
                            List<IDragonLine> list3 = c2215781Bh7.LIZJ;
                            rect.height();
                            interfaceC2215871BhG.LIZIZ(list3);
                            fLIZJ2 += 0.0f;
                        }
                        LIZ(iDragonLine2, linkedList2);
                        i2++;
                        i++;
                    }
                } else {
                    String str2 = (String) iDragonLine.getTag("tag_group_id");
                    if (TextUtils.equals(str, str2) && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        int size3 = ((ArrayList) c2215781Bh7.LIZJ).size();
                        c2215781Bh7.LIZ(iDragonLine);
                        fLIZJ -= LIZJ(iDragonLine);
                        if (interfaceC2215871BhG != null && size3 != ((ArrayList) c2215781Bh7.LIZJ).size()) {
                            LJIIIIZZ(iDragonLine, rectF);
                            list.size();
                            List<IDragonLine> list4 = c2215781Bh7.LIZJ;
                            rect.height();
                            interfaceC2215871BhG.LIZIZ(list4);
                            fLIZJ2 += 0.0f;
                        }
                        LIZ(iDragonLine, linkedList2);
                        i++;
                        int i3 = i;
                        while (i3 < list.size()) {
                            IDragonLine iDragonLine3 = list.get(i3);
                            if (!TextUtils.equals(str, (String) iDragonLine3.getTag("tag_group_id")) || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                                break;
                            }
                            int size4 = ((ArrayList) c2215781Bh7.LIZJ).size();
                            c2215781Bh7.LIZ(iDragonLine3);
                            fLIZJ -= LIZJ(iDragonLine3);
                            fLIZJ2 += LIZJ(iDragonLine3);
                            if (interfaceC2215871BhG != null && size4 != ((ArrayList) c2215781Bh7.LIZJ).size()) {
                                LJIIIIZZ(iDragonLine3, rectF);
                                list.size();
                                List<IDragonLine> list5 = c2215781Bh7.LIZJ;
                                rect.height();
                                interfaceC2215871BhG.LIZIZ(list5);
                                fLIZJ2 += 0.0f;
                            }
                            LIZ(iDragonLine3, linkedList2);
                            i3++;
                            i++;
                        }
                    }
                }
                PageData pageDataLIZJ = c2215781Bh7.LIZJ();
                pageDataLIZJ.getCanvasRect().set(rect);
                pageDataLIZJ.setFragmentIdList(linkedList2);
                linkedList2 = new LinkedList();
                linkedList.add(pageDataLIZJ);
                if (interfaceC2215871BhG != null) {
                    rectF.top = rect.top;
                    interfaceC2215871BhG.LIZ();
                }
                if (i < list.size()) {
                    IDragonLine iDragonLine4 = list.get(i);
                    fLIZJ2 = LIZJ(iDragonLine4);
                    fLIZJ -= fLIZJ2;
                    int size5 = ((ArrayList) c2215781Bh7.LIZJ).size();
                    c2215781Bh7.LIZ(iDragonLine4);
                    if (interfaceC2215871BhG != null && size5 != ((ArrayList) c2215781Bh7.LIZJ).size()) {
                        LJIIIIZZ(iDragonLine4, rectF);
                        list.size();
                        List<IDragonLine> list6 = c2215781Bh7.LIZJ;
                        rect.height();
                        interfaceC2215871BhG.LIZIZ(list6);
                        fLIZJ2 += 0.0f;
                    }
                }
            } else {
                int size6 = ((ArrayList) c2215781Bh7.LIZJ).size();
                c2215781Bh7.LIZ(iDragonLine);
                fLIZJ -= LIZJ(iDragonLine);
                LIZ(iDragonLine, linkedList2);
                String str3 = (String) iDragonLine.getTag("tag_group_id");
                if (!TextUtils.equals(str, str3) && !TextUtils.isEmpty(str3)) {
                    str = str3;
                }
                if (interfaceC2215871BhG != null && size6 != ((ArrayList) c2215781Bh7.LIZJ).size()) {
                    LJIIIIZZ(iDragonLine, rectF);
                    list.size();
                    List<IDragonLine> list7 = c2215781Bh7.LIZJ;
                    rect.height();
                    interfaceC2215871BhG.LIZIZ(list7);
                    fLIZJ2 += 0.0f;
                }
            }
            i++;
        }
        if (c2215781Bh7.LIZIZ()) {
            PageData pageDataLIZJ2 = c2215781Bh7.LIZJ();
            pageDataLIZJ2.getCanvasRect().set(rect);
            pageDataLIZJ2.setFragmentIdList(linkedList2);
            linkedList.add(pageDataLIZJ2);
            if (interfaceC2215871BhG != null) {
                interfaceC2215871BhG.LIZ();
            }
        }
        return linkedList;
    }
}

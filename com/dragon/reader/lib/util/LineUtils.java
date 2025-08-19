package com.dragon.reader.lib.util;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.dragon.reader.lib.parserlevel.model.line.AbsMarkingLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes43.dex */
public class LineUtils {
    public static void removeParentSafely(View view) {
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view.getParent(), view);
        }
    }

    public static AbsMarkingLine LIZ(AbsMarkingLine absMarkingLine, List list) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.next().equals(absMarkingLine)) {
                while (listIterator.hasNext()) {
                    IDragonLine iDragonLine = (IDragonLine) listIterator.next();
                    if (iDragonLine instanceof AbsMarkingLine) {
                        AbsMarkingLine absMarkingLine2 = (AbsMarkingLine) iDragonLine;
                        if (absMarkingLine2.canMark() && absMarkingLine2.getParentParagraph().getType() == IDragonParagraph.Type.PARAGRAPH) {
                            return (AbsMarkingLine) iDragonLine;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static AbsMarkingLine LIZIZ(AbsMarkingLine absMarkingLine, List list) {
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (listIterator.previous().equals(absMarkingLine)) {
                while (listIterator.hasPrevious()) {
                    IDragonLine iDragonLine = (IDragonLine) listIterator.previous();
                    if (iDragonLine instanceof AbsMarkingLine) {
                        AbsMarkingLine absMarkingLine2 = (AbsMarkingLine) iDragonLine;
                        if (absMarkingLine2.canMark() && absMarkingLine2.getParentParagraph().getType() == IDragonParagraph.Type.PARAGRAPH) {
                            return (AbsMarkingLine) iDragonLine;
                        }
                    }
                }
            }
        }
        return null;
    }
}

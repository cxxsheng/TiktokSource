package com.ttreader.tthtmlparser.dyreader;

import X.C2222871BsY;
import X.C2223181Bt3;
import X.InterfaceC2223151Bt0;
import X.InterfaceC2223161Bt1;
import X.InterfaceC2223171Bt2;
import com.ttreader.tthtmlparser.dyreader.TTEpubDefinition;

/* loaded from: classes43.dex */
public class TTEpubUtils {
    public static float Dp2Px(float f) {
        return f * C2223181Bt3.LIZ;
    }

    public static float Px2Dp(float f) {
        return f / C2223181Bt3.LIZ;
    }

    public static void SetDpi(float f) {
        synchronized (C2223181Bt3.class) {
            C2223181Bt3.LIZ = f / 160.0f;
        }
    }

    public static boolean CheckLinkPressed(long j, int i) {
        TTEpubChapter tTEpubChapterFindChapterByInstance = TTEpubChapter.FindChapterByInstance(j);
        if (tTEpubChapterFindChapterByInstance == null) {
            return false;
        }
        return tTEpubChapterFindChapterByInstance.GetResourceManager().LJ(i).Pressed();
    }

    public static boolean GetDelegateHide(long j, int i) {
        TTEpubChapter tTEpubChapterFindChapterByInstance = TTEpubChapter.FindChapterByInstance(j);
        if (tTEpubChapterFindChapterByInstance == null) {
            return false;
        }
        InterfaceC2223161Bt1 interfaceC2223161Bt1LJFF = tTEpubChapterFindChapterByInstance.GetResourceManager().LJFF(i);
        if (interfaceC2223161Bt1LJFF == null) {
            return true;
        }
        interfaceC2223161Bt1LJFF.Hide();
        return false;
    }

    public static float[] GetRunDelegateState(long j, int i) {
        InterfaceC2223161Bt1 interfaceC2223161Bt1LJFF;
        float[] fArr = new float[3];
        TTEpubChapter tTEpubChapterFindChapterByInstance = TTEpubChapter.FindChapterByInstance(j);
        if (tTEpubChapterFindChapterByInstance != null && (interfaceC2223161Bt1LJFF = tTEpubChapterFindChapterByInstance.GetResourceManager().LJFF(i)) != null) {
            fArr[0] = Px2Dp(interfaceC2223161Bt1LJFF.GetAdvance());
            fArr[1] = Px2Dp(interfaceC2223161Bt1LJFF.GetAscent());
            interfaceC2223161Bt1LJFF.GetDescent();
            fArr[2] = Px2Dp(0.0f);
        }
        return fArr;
    }

    public static int[] GetFootnoteState(long j, int i) {
        InterfaceC2223171Bt2 interfaceC2223171Bt2;
        int[] iArr = new int[2];
        TTEpubChapter tTEpubChapterFindChapterByInstance = TTEpubChapter.FindChapterByInstance(j);
        if (tTEpubChapterFindChapterByInstance == null) {
            iArr[0] = TTEpubDefinition.LinkStyle.kNone.ordinal();
            iArr[1] = 0;
            return iArr;
        }
        C2222871BsY c2222871BsYGetResourceManager = tTEpubChapterFindChapterByInstance.GetResourceManager();
        if (i >= 0) {
            if (i < c2222871BsYGetResourceManager.LIZJ.size() && (interfaceC2223171Bt2 = c2222871BsYGetResourceManager.LIZJ.get(i)) != null) {
                iArr[0] = interfaceC2223171Bt2.GetStyle().ordinal();
                iArr[1] = interfaceC2223171Bt2.GetColor();
                return iArr;
            }
        } else {
            c2222871BsYGetResourceManager.getClass();
        }
        iArr[0] = TTEpubDefinition.LinkStyle.kNone.ordinal();
        return iArr;
    }

    public static int[] GetLinkState(long j, int i) {
        int[] iArr = new int[3];
        TTEpubChapter tTEpubChapterFindChapterByInstance = TTEpubChapter.FindChapterByInstance(j);
        if (tTEpubChapterFindChapterByInstance == null) {
            iArr[0] = TTEpubDefinition.LinkStyle.kNone.ordinal();
            iArr[1] = 0;
            iArr[2] = 0;
            return iArr;
        }
        InterfaceC2223151Bt0 interfaceC2223151Bt0LJ = tTEpubChapterFindChapterByInstance.GetResourceManager().LJ(i);
        if (interfaceC2223151Bt0LJ == null) {
            iArr[0] = TTEpubDefinition.LinkStyle.kNone.ordinal();
            return iArr;
        }
        iArr[0] = interfaceC2223151Bt0LJ.GetStyle().ordinal();
        iArr[1] = interfaceC2223151Bt0LJ.GetColor();
        iArr[2] = interfaceC2223151Bt0LJ.GetTextColor();
        return iArr;
    }
}

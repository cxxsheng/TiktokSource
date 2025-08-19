package com.bytedance.ies.nle.editor_jni;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.SeekPrefMonitor$1$1$2;
import java.util.ArrayList;
import kotlin.Pair;

/* loaded from: classes10.dex */
public interface INLEMediaRuntime {
    Pair<Integer, Integer> LJII();

    String LJIIJ(String str);

    int LJIILL();

    int LJIJI();

    Pair<Integer, Integer> LJJ();

    Bitmap LJJI();

    Bitmap LJJIFFI(int i);

    boolean LJJIII();

    void LJJIIZ(float f, float f2, float f3, int i, int i2);

    int LJJIIZI(int i, String str, long j, long j2, boolean z);

    int LJJIJIIJIL(String str);

    String LJJIJIL();

    int LJJIJL(SeekPrefMonitor$1$1$2 seekPrefMonitor$1$1$2);

    int LJJIJLIJ(int i, boolean z);

    long LJJIZ(boolean z);

    void LJJJ(int i, int i2);

    String LJJJI(String str, String str2);

    int LJJJJ(boolean z);

    int LJJJJI(String str, boolean z);

    int LJJJJIZL(double d, double d2, double d3);

    int LJJJJL(String str, NLESegmentBrushSticker nLESegmentBrushSticker);

    String LJJJJLI(String str);

    int LJJJJLL(double d, double d2, double d3);

    int LJJJLL(long j);

    void LJJJLZIJ();

    int LJJJZ(boolean z);

    int LJJLI(ArrayList<Long> arrayList, int i, int i2, NLE_GET_FRAME_FLAGS nle_get_frame_flags, boolean z, INLEListenerGetImage iNLEListenerGetImage);

    int LJJLIIIIJ(String str);

    int LJJLIIIJ();

    void LJJLIIIJILLIZJL();

    int LJJLIIIJJIZ(ArrayList<Long> arrayList, int i, int i2, NLE_GET_FRAME_FLAGS nle_get_frame_flags, INLEListenerGetImage iNLEListenerGetImage);

    int LJJLIIJ();

    int LJJLL(boolean z);

    NLEError LJJZ(NLEPlayerPreviewMode nLEPlayerPreviewMode);

    int LJJZZI(long j);

    int LJLILLLLZI(String str);

    int LJLJI(String str);

    int LJLL(int i);

    int LJLLI(String str, String str2, boolean z);

    Pair<Integer, Integer> getCanvasSize();

    void setBackgroundColor(int i);
}

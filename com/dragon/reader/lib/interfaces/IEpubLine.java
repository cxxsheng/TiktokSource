package com.dragon.reader.lib.interfaces;

import android.text.TextPaint;
import com.dragon.reader.lib.ReaderClient;

/* loaded from: classes43.dex */
public interface IEpubLine extends IAbsEpubLine {
    void compressFrameTopBottom(float f);

    void measureOffsetsWithoutMerge(ReaderClient readerClient, TextPaint textPaint);
}

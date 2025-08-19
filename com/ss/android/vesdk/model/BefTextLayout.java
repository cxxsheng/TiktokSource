package com.ss.android.vesdk.model;

import X.C1764190vtu;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class BefTextLayout {
    public long backColor;
    public int charSize;
    public String familyName;
    public boolean isPlaceholder;
    public int letterSpacing;
    public int lineCount;
    public float lineHeight;
    public int lineWidth;
    public int split;
    public int textAlign;
    public long textColor;
    public int textIndent;

    public long getBackColor() {
        return this.backColor;
    }

    public int getCharSize() {
        return this.charSize;
    }

    public String getFamilyName() {
        return this.familyName;
    }

    public int getLetterSpacing() {
        return this.letterSpacing;
    }

    public int getLineCount() {
        return this.lineCount;
    }

    public float getLineHeight() {
        return this.lineHeight;
    }

    public int getLineWidth() {
        return this.lineWidth;
    }

    public int getSplit() {
        return this.split;
    }

    public int getTextAlign() {
        return this.textAlign;
    }

    public long getTextColor() {
        return this.textColor;
    }

    public int getTextIndent() {
        return this.textIndent;
    }

    public boolean isPlaceholder() {
        return this.isPlaceholder;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BefTextLayout{charSize=");
        sb.append(this.charSize);
        sb.append(", letterSpacing=");
        sb.append(this.letterSpacing);
        sb.append(", lineWidth=");
        sb.append(this.lineWidth);
        sb.append(", lineHeight=");
        sb.append(this.lineHeight);
        sb.append(", textAlign=");
        sb.append(this.textAlign);
        sb.append(", textIndent=");
        sb.append(this.textIndent);
        sb.append(", split=");
        sb.append(this.split);
        sb.append(", lineCount=");
        sb.append(this.lineCount);
        sb.append(", familyName='");
        sb.append(this.familyName);
        sb.append('\'');
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", backColor=");
        sb.append(this.backColor);
        sb.append(", isPlaceholder=");
        sb.append(this.isPlaceholder);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setBackColor(long j) {
        this.backColor = j;
    }

    public void setCharSize(int i) {
        this.charSize = i;
    }

    public void setFamilyName(String str) {
        this.familyName = str;
    }

    public void setLetterSpacing(int i) {
        this.letterSpacing = i;
    }

    public void setLineCount(int i) {
        this.lineCount = i;
    }

    public void setLineHeight(float f) {
        this.lineHeight = f;
    }

    public void setLineWidth(int i) {
        this.lineWidth = i;
    }

    public void setPlaceholder(boolean z) {
        this.isPlaceholder = z;
    }

    public void setSplit(int i) {
        this.split = i;
    }

    public void setTextAlign(int i) {
        this.textAlign = i;
    }

    public void setTextColor(long j) {
        this.textColor = j;
    }

    public void setTextIndent(int i) {
        this.textIndent = i;
    }

    public static BefTextLayout readFromByteArray(byte[][] bArr) {
        C1764190vtu c1764190vtu = new C1764190vtu(bArr[0]);
        BefTextLayout befTextLayout = new BefTextLayout();
        befTextLayout.setBackColor(c1764190vtu.LJ().longValue());
        befTextLayout.setCharSize(c1764190vtu.LIZJ());
        befTextLayout.setFamilyName(c1764190vtu.LJFF());
        befTextLayout.setLetterSpacing(c1764190vtu.LIZJ());
        befTextLayout.setLineCount(c1764190vtu.LIZJ());
        befTextLayout.setLineHeight(c1764190vtu.LIZJ());
        befTextLayout.setLineWidth(c1764190vtu.LIZJ());
        befTextLayout.setPlaceholder(c1764190vtu.LIZ());
        befTextLayout.setSplit(c1764190vtu.LIZJ());
        befTextLayout.setTextAlign(c1764190vtu.LIZJ());
        befTextLayout.setTextColor(c1764190vtu.LJ().longValue());
        befTextLayout.setTextIndent(c1764190vtu.LIZJ());
        return befTextLayout;
    }
}

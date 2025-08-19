package com.ss.android.ugc.aweme.shortvideo.subtitle;

import X.C734050Sk4;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class UtteranceWithWords implements Serializable, Cloneable {

    @SerializedName("end_time")
    public int endTime;

    @SerializedName("highlight")
    public ArrayList<Highlight> highlight;

    @SerializedName("id")
    public String id;

    @SerializedName("init_height")
    public int initHeight;

    @SerializedName("init_width")
    public int initWidth;

    @SerializedName("start_time")
    public int startTime;

    @SerializedName("sticker_uuid")
    public String stickerUUID;

    @SerializedName("text")
    public String text;

    @SerializedName("visible")
    public boolean visible;

    @SerializedName("words")
    public ArrayList<Utterance> words;

    @SerializedName("x")
    public float x;

    @SerializedName("y")
    public float y;

    public final UtteranceWithWords copy(int i, int i2, String text, ArrayList<Utterance> words, int i3, int i4, ArrayList<Highlight> highlight, String stickerUUID, String id) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(highlight, "highlight");
        Intrinsics.checkNotNullParameter(stickerUUID, "stickerUUID");
        Intrinsics.checkNotNullParameter(id, "id");
        return new UtteranceWithWords(i, i2, text, words, i3, i4, highlight, stickerUUID, id);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UtteranceWithWords(startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", words=");
        sb.append(this.words);
        sb.append(", initWidth=");
        sb.append(this.initWidth);
        sb.append(", initHeight=");
        sb.append(this.initHeight);
        sb.append(", highlight=");
        sb.append(this.highlight);
        sb.append(", stickerUUID=");
        sb.append(this.stickerUUID);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final ArrayList<Highlight> getHighlight() {
        return this.highlight;
    }

    public final String getId() {
        return this.id;
    }

    public final int getInitHeight() {
        return this.initHeight;
    }

    public final int getInitWidth() {
        return this.initWidth;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final String getStickerUUID() {
        return this.stickerUUID;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final ArrayList<Utterance> getWords() {
        return this.words;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    private final int provideInitWidth() {
        return C734050Sk4.LIZIZ(this.text);
    }

    public Object clone() {
        return super.clone();
    }

    private final int provideInitHeight() {
        return C734050Sk4.LIZ(this.initWidth, this.text);
    }

    public UtteranceWithWords() {
        this(0, 0, "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString());
    }

    public int hashCode() {
        return (((this.startTime * 31) + this.endTime) * 31) + this.text.hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords deepCopy() {
        /*
            r13 = this;
            int r4 = r13.startTime
            int r5 = r13.endTime
            java.lang.String r6 = r13.text
            java.util.ArrayList<com.ss.android.ugc.aweme.shortvideo.subtitle.Utterance> r1 = r13.words
            r3 = 10
            if (r1 == 0) goto L33
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r3)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L19:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.shortvideo.subtitle.Utterance r0 = (com.ss.android.ugc.aweme.shortvideo.subtitle.Utterance) r0
            com.ss.android.ugc.aweme.shortvideo.subtitle.Utterance r0 = r0.deepCopy()
            r2.add(r0)
            goto L19
        L2d:
            java.util.ArrayList r7 = X.C567970M9g.LIZ(r2)
            if (r7 != 0) goto L38
        L33:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L38:
            int r8 = r13.initWidth
            int r9 = r13.initHeight
            java.util.ArrayList<com.ss.android.ugc.aweme.shortvideo.subtitle.Highlight> r1 = r13.highlight
            if (r1 == 0) goto L67
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r3)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L4d:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L61
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.shortvideo.subtitle.Highlight r0 = (com.ss.android.ugc.aweme.shortvideo.subtitle.Highlight) r0
            com.ss.android.ugc.aweme.shortvideo.subtitle.Highlight r0 = r0.deepCopy()
            r2.add(r0)
            goto L4d
        L61:
            java.util.ArrayList r10 = X.C567970M9g.LIZ(r2)
            if (r10 != 0) goto L6c
        L67:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
        L6c:
            java.lang.String r11 = r13.stickerUUID
            java.lang.String r12 = r13.id
            com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords r3 = new com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords.deepCopy():com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords");
    }

    public final void setEndTime(int i) {
        this.endTime = i;
    }

    public final void setInitHeight(int i) {
        this.initHeight = i;
    }

    public final void setInitWidth(int i) {
        this.initWidth = i;
    }

    public final void setStartTime(int i) {
        this.startTime = i;
    }

    public final void setVisible(boolean z) {
        this.visible = z;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public final void setHighlight(ArrayList<Highlight> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.highlight = arrayList;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setStickerUUID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stickerUUID = str;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public final void setWords(ArrayList<Utterance> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.words = arrayList;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UtteranceWithWords(StickerItemModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int i = item.startTime;
        int i2 = item.endTime;
        String text = item.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        this(i, i2, text);
        this.initWidth = provideInitWidth();
        this.initHeight = provideInitHeight();
        String uuid = item.uuid;
        Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
        this.stickerUUID = uuid;
        this.words = new ArrayList<>();
        this.highlight = new ArrayList<>();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StickerItemModel)) {
            return false;
        }
        UtteranceWithWords utteranceWithWords = (UtteranceWithWords) obj;
        if (this.startTime == utteranceWithWords.startTime && this.endTime == utteranceWithWords.endTime && Intrinsics.areEqual(this.text, utteranceWithWords.text)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UtteranceWithWords(UtteranceWithWords utterance) {
        this(utterance.startTime, utterance.endTime, utterance.text, utterance.words, 0, 0, new ArrayList(), "", UUID.randomUUID().toString());
        Intrinsics.checkNotNullParameter(utterance, "utterance");
        this.initWidth = provideInitWidth();
        this.initHeight = provideInitHeight();
        this.stickerUUID = utterance.stickerUUID;
        this.words = new ArrayList<>();
        this.highlight = new ArrayList<>();
    }

    public final ArrayList<Utterance> getSubWords(int i, int i2) {
        ArrayList<Utterance> arrayList = this.words;
        if (arrayList != null && arrayList.size() != 0) {
            ArrayList<Utterance> arrayList2 = new ArrayList<>();
            while (i < i2 && i < this.words.size()) {
                arrayList2.add(this.words.get(i));
                i++;
            }
            return arrayList2;
        }
        return new ArrayList<>();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UtteranceWithWords(int i, int i2, String text) {
        this(0, 0, "", new ArrayList(), 0, 0, new ArrayList(), "", UUID.randomUUID().toString());
        Intrinsics.checkNotNullParameter(text, "text");
        this.startTime = i;
        this.endTime = i2;
        this.text = text;
        this.initWidth = provideInitWidth();
        this.initHeight = provideInitHeight();
        this.words = new ArrayList<>();
        this.highlight = new ArrayList<>();
    }

    public UtteranceWithWords(int i, int i2, String text, ArrayList<Utterance> words, int i3, int i4, ArrayList<Highlight> highlight, String stickerUUID, String id) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(highlight, "highlight");
        Intrinsics.checkNotNullParameter(stickerUUID, "stickerUUID");
        Intrinsics.checkNotNullParameter(id, "id");
        this.startTime = i;
        this.endTime = i2;
        this.text = text;
        this.words = words;
        this.initWidth = i3;
        this.initHeight = i4;
        this.highlight = highlight;
        this.stickerUUID = stickerUUID;
        this.id = id;
        this.visible = true;
    }
}

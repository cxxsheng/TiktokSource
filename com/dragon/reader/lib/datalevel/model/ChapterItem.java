package com.dragon.reader.lib.datalevel.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.LinkedList;
import java.util.List;
import kotlin.TypeCastException;

/* loaded from: classes43.dex */
public final class ChapterItem extends AbsExtra {
    public static final Companion Companion = new Companion();
    public static final long serialVersionUID = -1621941892112L;
    public transient int a;
    public String chapterId;
    public String chapterName;
    public List<String> chapterTypeList;
    public int contentLength;
    public String contentMd5;
    public int contentStartOffset;
    public boolean disableTTS;
    public long firstPassTime;
    public String fragmentId;
    public String href;
    public ChapterItem linkNextIndexData;
    public int titleEndOffset;
    public int titleStartOffset;
    public String ttCId;
    public String version;
    public String volumeName;

    public final String getChapterId() {
        return this.chapterId;
    }

    public final String getChapterName() {
        return this.chapterName;
    }

    public final List<String> getChapterTypeList() {
        return this.chapterTypeList;
    }

    public final int getContentLength() {
        return this.contentLength;
    }

    public final String getContentMd5() {
        return this.contentMd5;
    }

    public final int getContentStartOffset() {
        return this.contentStartOffset;
    }

    public final boolean getDisableTTS() {
        return this.disableTTS;
    }

    public final long getFirstPassTime() {
        return this.firstPassTime;
    }

    public final String getFragmentId() {
        return this.fragmentId;
    }

    public final String getHref() {
        return this.href;
    }

    public final int getIndex() {
        return this.a;
    }

    public final ChapterItem getLinkNextIndexData() {
        return this.linkNextIndexData;
    }

    public final int getTitleEndOffset() {
        return this.titleEndOffset;
    }

    public final int getTitleStartOffset() {
        return this.titleStartOffset;
    }

    public final String getTtCId() {
        return this.ttCId;
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getVolumeName() {
        return this.volumeName;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterItem(chapterId='");
        sb.append(this.chapterId);
        sb.append("', chapterName='");
        sb.append(this.chapterName);
        sb.append("', version='");
        sb.append(this.version);
        sb.append("', contentMd5='");
        sb.append(this.contentMd5);
        sb.append("', extraMap=");
        sb.append(getExtras());
        sb.append(", index=");
        sb.append(this.a);
        sb.append(", href='");
        sb.append(this.href);
        sb.append("', fragmentId='");
        sb.append(this.fragmentId);
        sb.append("', titleStartOffset=");
        sb.append(this.titleStartOffset);
        sb.append(", titleEndOffset=");
        sb.append(this.titleEndOffset);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setChapterName(String str) {
        this.chapterName = str;
    }

    public final void setDisableTTS(boolean z) {
        this.disableTTS = z;
    }

    public final void setFirstPassTime(long j) {
        this.firstPassTime = j;
    }

    public final void setIndex(int i) {
        this.a = i;
    }

    public final void setTitleEndOffset(int i) {
        this.titleEndOffset = i;
    }

    public final void setTitleStartOffset(int i) {
        this.titleStartOffset = i;
    }

    public final void addContentLength(int i) {
        this.contentLength += i;
    }

    public final void setContentMd5(String str) {
        if (str == null) {
            str = "";
        }
        this.contentMd5 = str;
    }

    public final void setFragmentId(String str) {
        if (str == null) {
            str = "";
        }
        this.fragmentId = str;
    }

    public final void setHref(String str) {
        if (str == null) {
            str = "";
        }
        this.href = str;
    }

    public final void setVersion(String str) {
        if (str == null) {
            str = "";
        }
        this.version = str;
    }

    public final void setVolumeName(String str) {
        if (str == null) {
            str = "";
        }
        this.volumeName = str;
    }

    private final void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.chapterId);
        objectOutputStream.writeObject(this.chapterName);
        objectOutputStream.writeObject(this.version);
        objectOutputStream.writeObject(this.contentMd5);
        objectOutputStream.writeObject(this.volumeName);
        objectOutputStream.writeLong(this.firstPassTime);
        objectOutputStream.writeObject(this.href);
        objectOutputStream.writeObject(this.fragmentId);
        objectOutputStream.writeObject(this.chapterTypeList);
        objectOutputStream.writeInt(this.titleStartOffset);
        objectOutputStream.writeInt(this.titleEndOffset);
        objectOutputStream.writeInt(this.contentStartOffset);
        objectOutputStream.writeInt(this.contentLength);
        objectOutputStream.writeObject(this.linkNextIndexData);
        objectOutputStream.writeBoolean(this.disableTTS);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        boolean z;
        Object object = objectInputStream.readObject();
        if (object != null) {
            this.chapterId = (String) object;
            Object object2 = objectInputStream.readObject();
            if (object2 != null) {
                this.chapterName = (String) object2;
                Object object3 = objectInputStream.readObject();
                Object obj = "";
                if (object3 == null) {
                    object3 = "";
                }
                this.version = (String) object3;
                Object object4 = objectInputStream.readObject();
                if (object4 == null) {
                    object4 = "";
                }
                this.contentMd5 = (String) object4;
                Object object5 = objectInputStream.readObject();
                if (object5 == null) {
                    object5 = "";
                }
                this.volumeName = (String) object5;
                this.firstPassTime = objectInputStream.readLong();
                Object object6 = objectInputStream.readObject();
                if (object6 == null) {
                    object6 = "";
                }
                this.href = (String) object6;
                Object object7 = objectInputStream.readObject();
                if (object7 != null) {
                    obj = object7;
                }
                this.fragmentId = (String) obj;
                Object object8 = objectInputStream.readObject();
                if (object8 == null) {
                    object8 = new LinkedList();
                }
                this.chapterTypeList = (LinkedList) object8;
                this.titleStartOffset = objectInputStream.readInt();
                this.titleEndOffset = objectInputStream.readInt();
                this.contentStartOffset = objectInputStream.readInt();
                this.contentLength = objectInputStream.readInt();
                Object object9 = objectInputStream.readObject();
                if (!(object9 instanceof ChapterItem)) {
                    object9 = null;
                }
                this.linkNextIndexData = (ChapterItem) object9;
                try {
                    z = objectInputStream.readBoolean();
                } catch (EOFException unused) {
                    z = false;
                }
                this.disableTTS = z;
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
    }

    public ChapterItem(String str, String str2) {
        this.version = "";
        this.contentMd5 = "";
        this.volumeName = "";
        this.href = "";
        this.fragmentId = "";
        this.chapterTypeList = new LinkedList();
        this.ttCId = "";
        this.chapterId = str;
        this.chapterName = str2;
    }

    public ChapterItem(String str, String str2, int i, int i2) {
        this(str, str2);
        this.titleStartOffset = i;
        this.titleEndOffset = i2;
    }

    public static final class Companion {
        public final ChapterItem build(String str, String str2, int i, String str3, String str4) {
            ChapterItem chapterItem = new ChapterItem(str, str2);
            chapterItem.setIndex(i);
            chapterItem.href = str3;
            chapterItem.fragmentId = str4;
            return chapterItem;
        }
    }
}

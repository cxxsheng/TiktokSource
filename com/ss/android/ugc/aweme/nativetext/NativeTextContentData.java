package com.ss.android.ugc.aweme.nativetext;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NativeTextContentData implements Serializable {
    public final transient List<TextExtraStruct> a;

    @SerializedName("contentHeight")
    public final int contentHeight;

    @SerializedName("contentOfEachLine")
    public final List<String> contentOfEachLine;

    @SerializedName("extraListString")
    public final String extraListString;

    public final NativeTextContentData copy(List<String> contentOfEachLine, List<? extends TextExtraStruct> list, String extraListString, int i) {
        Intrinsics.checkNotNullParameter(contentOfEachLine, "contentOfEachLine");
        Intrinsics.checkNotNullParameter(extraListString, "extraListString");
        return new NativeTextContentData(contentOfEachLine, list, extraListString, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NativeTextContentData)) {
            return false;
        }
        NativeTextContentData nativeTextContentData = (NativeTextContentData) obj;
        return Intrinsics.areEqual(this.contentOfEachLine, nativeTextContentData.contentOfEachLine) && Intrinsics.areEqual(this.a, nativeTextContentData.a) && Intrinsics.areEqual(this.extraListString, nativeTextContentData.extraListString) && this.contentHeight == nativeTextContentData.contentHeight;
    }

    public int hashCode() {
        int iHashCode = this.contentOfEachLine.hashCode() * 31;
        List<TextExtraStruct> list = this.a;
        return ((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.extraListString.hashCode()) * 31) + this.contentHeight;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativeTextContentData(contentOfEachLine=");
        sb.append(this.contentOfEachLine);
        sb.append(", extraList=");
        sb.append(this.a);
        sb.append(", extraListString=");
        sb.append(this.extraListString);
        sb.append(", contentHeight=");
        sb.append(this.contentHeight);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getContentHeight() {
        return this.contentHeight;
    }

    public final List<String> getContentOfEachLine() {
        return this.contentOfEachLine;
    }

    public final List<TextExtraStruct> getExtraList() {
        return this.a;
    }

    public final String getExtraListString() {
        return this.extraListString;
    }

    public NativeTextContentData() {
        this(CollectionsKt__CollectionsJVMKt.listOf(""), CollectionsKt__CollectionsKt.emptyList(), "", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NativeTextContentData(List<String> contentOfEachLine, List<? extends TextExtraStruct> list, String extraListString, int i) {
        Intrinsics.checkNotNullParameter(contentOfEachLine, "contentOfEachLine");
        Intrinsics.checkNotNullParameter(extraListString, "extraListString");
        this.contentOfEachLine = contentOfEachLine;
        this.a = list;
        this.extraListString = extraListString;
        this.contentHeight = i;
    }
}

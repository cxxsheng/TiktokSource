package com.ss.android.ugc.aweme.editSticker.text.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.editSticker.text.bean.InteractTextStructWrap;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerString;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class TextStickerTextWrap implements Parcelable, Cloneable {
    public static final Parcelable.Creator<TextStickerTextWrap> CREATOR = new Parcelable.Creator<TextStickerTextWrap>() { // from class: X.0T1n
        @Override // android.os.Parcelable.Creator
        public final TextStickerTextWrap[] newArray(int i) {
            return new TextStickerTextWrap[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextStickerTextWrap createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                TextStickerString textStickerStringCreateFromParcel = TextStickerString.CREATOR.createFromParcel(parcel);
                int i3 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList.add(InteractTextStructWrap.CREATOR.createFromParcel(parcel));
                }
                linkedHashMap.put(textStickerStringCreateFromParcel, arrayList);
            }
            Pair pair = (Pair) parcel.readSerializable();
            int i5 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            return new TextStickerTextWrap(linkedHashMap, pair, i5, z, z2);
        }
    };
    public final boolean hasFocus;
    public final boolean isReplaceString;
    public final int selectionStart;
    public final Map<TextStickerString, List<InteractTextStructWrap>> strMap;
    public final Pair<String, List<InteractTextStructWrap>> strPair;

    private Object[] getObjects() {
        return new Object[]{this.strMap, this.strPair, Integer.valueOf(this.selectionStart), Boolean.valueOf(this.hasFocus), Boolean.valueOf(this.isReplaceString)};
    }

    public final TextStickerTextWrap copy(Map<TextStickerString, ? extends List<InteractTextStructWrap>> strMap, Pair<String, ? extends List<InteractTextStructWrap>> strPair, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(strMap, "strMap");
        Intrinsics.checkNotNullParameter(strPair, "strPair");
        return new TextStickerTextWrap(strMap, strPair, i, z, z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextStickerTextWrap) {
            return CheckNpe.checkEqual(((TextStickerTextWrap) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TextStickerTextWrap:%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Map<TextStickerString, List<InteractTextStructWrap>> map = this.strMap;
        dest.writeInt(map.size());
        for (Map.Entry<TextStickerString, List<InteractTextStructWrap>> entry : map.entrySet()) {
            entry.getKey().writeToParcel(dest, i);
            List<InteractTextStructWrap> value = entry.getValue();
            dest.writeInt(value.size());
            Iterator<InteractTextStructWrap> it = value.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        dest.writeSerializable(this.strPair);
        dest.writeInt(this.selectionStart);
        dest.writeInt(this.hasFocus ? 1 : 0);
        dest.writeInt(this.isReplaceString ? 1 : 0);
    }

    public final boolean getHasFocus() {
        return this.hasFocus;
    }

    public final int getSelectionStart() {
        return this.selectionStart;
    }

    public final Map<TextStickerString, List<InteractTextStructWrap>> getStrMap() {
        return this.strMap;
    }

    public final Pair<String, List<InteractTextStructWrap>> getStrPair() {
        return this.strPair;
    }

    public final boolean isReplaceString() {
        return this.isReplaceString;
    }

    public final TextStickerString[] getStickerStringArray() {
        return (TextStickerString[]) this.strMap.keySet().toArray(new TextStickerString[0]);
    }

    public final String getText() {
        return this.strPair.getFirst();
    }

    public TextStickerTextWrap() {
        HashMap map = new HashMap();
        Pair pair = new Pair("", new ArrayList());
        this(map, pair, ((String) pair.getFirst()).length(), false, false);
    }

    public final List<AVCreateAnchorInfo> getAnchorInfoList() {
        List<InteractTextStructWrap> second = this.strPair.getSecond();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(second, 10));
        Iterator<T> it = second.iterator();
        while (it.hasNext()) {
            arrayList.add(((InteractTextStructWrap) it.next()).getStruct());
        }
        return arrayList;
    }

    public final String[] getStrArray() {
        Set<TextStickerString> setKeySet = this.strMap.keySet();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setKeySet, 10));
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((TextStickerString) it.next()).getStr());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public final boolean isValid() {
        TextStickerString[] stickerStringArray;
        if (this.strMap.isEmpty() || this.isReplaceString || (stickerStringArray = getStickerStringArray()) == null) {
            return false;
        }
        for (TextStickerString textStickerString : stickerStringArray) {
            if (textStickerString.getStr().length() > 0 && StringsKt__StringsKt.trim((CharSequence) textStickerString.getStr()).toString().length() > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public TextStickerTextWrap m828clone() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<TextStickerString, List<InteractTextStructWrap>> entry : this.strMap.entrySet()) {
            ArrayList arrayList = new ArrayList();
            for (InteractTextStructWrap interactTextStructWrap : entry.getValue()) {
                arrayList.add(interactTextStructWrap.copy(interactTextStructWrap.range, interactTextStructWrap.struct));
            }
            linkedHashMap.put(new TextStickerString(entry.getKey().getStr()), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (InteractTextStructWrap interactTextStructWrap2 : this.strPair.getSecond()) {
            arrayList2.add(interactTextStructWrap2.copy(interactTextStructWrap2.range, interactTextStructWrap2.struct));
        }
        return new TextStickerTextWrap(linkedHashMap, new Pair(this.strPair.getFirst(), arrayList2), this.selectionStart, false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TextStickerTextWrap(Map<TextStickerString, ? extends List<InteractTextStructWrap>> strMap, Pair<String, ? extends List<InteractTextStructWrap>> strPair, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(strMap, "strMap");
        Intrinsics.checkNotNullParameter(strPair, "strPair");
        this.strMap = strMap;
        this.strPair = strPair;
        this.selectionStart = i;
        this.hasFocus = z;
        this.isReplaceString = z2;
    }
}

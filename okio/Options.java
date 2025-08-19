package okio;

import java.util.List;
import java.util.RandomAccess;
import kotlin.collections.AbstractList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes39.dex */
public final class Options extends AbstractList<ByteString> implements RandomAccess {
    public static final Companion Companion = new Companion(null);
    public final ByteString[] byteStrings;
    public final int[] trie;

    public /* synthetic */ Options(ByteString[] byteStringArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteStringArr, iArr);
    }

    @JvmStatic
    public static final Options of(ByteString... byteStringArr) {
        return Companion.of(byteStringArr);
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.byteStrings.length;
    }

    public final ByteString[] getByteStrings$okio() {
        return this.byteStrings;
    }

    public final int[] getTrie$okio() {
        return this.trie;
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        private final long getIntCount(Buffer buffer) {
            return buffer.size() / 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:47:0x00b6, code lost:
        
            continue;
         */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final okio.Options of(okio.ByteString... r21) {
            /*
                Method dump skipped, instructions count: 282
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.Options.Companion.of(okio.ByteString[]):okio.Options");
        }

        private final void buildTrieRecursive(long j, Buffer buffer, int i, List<? extends ByteString> list, int i2, int i3, List<Integer> list2) {
            boolean z;
            int iIntValue;
            int i4 = i2;
            int i5 = i;
            if (i4 < i3) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                for (int i6 = i4; i6 < i3; i6++) {
                    if (list.get(i6).size() < i5) {
                        "Failed requirement.".toString();
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                }
                ByteString byteString = list.get(i4);
                ByteString byteString2 = list.get(i3 - 1);
                if (i5 == byteString.size()) {
                    iIntValue = list2.get(i4).intValue();
                    i4++;
                    byteString = list.get(i4);
                } else {
                    iIntValue = -1;
                }
                if (byteString.getByte(i5) != byteString2.getByte(i5)) {
                    int i7 = 1;
                    for (int i8 = i4 + 1; i8 < i3; i8++) {
                        if (list.get(i8 - 1).getByte(i5) != list.get(i8).getByte(i5)) {
                            i7++;
                        }
                    }
                    long intCount = j + getIntCount(buffer) + 2 + (i7 * 2);
                    buffer.writeInt(i7);
                    buffer.writeInt(iIntValue);
                    for (int i9 = i4; i9 < i3; i9++) {
                        byte b = list.get(i9).getByte(i5);
                        if (i9 == i4 || b != list.get(i9 - 1).getByte(i5)) {
                            buffer.writeInt(b & 255);
                        }
                    }
                    Buffer buffer2 = new Buffer();
                    while (i4 < i3) {
                        byte b2 = list.get(i4).getByte(i5);
                        int i10 = i4 + 1;
                        int i11 = i10;
                        while (true) {
                            if (i11 < i3) {
                                if (b2 != list.get(i11).getByte(i5)) {
                                    break;
                                } else {
                                    i11++;
                                }
                            } else {
                                i11 = i3;
                                break;
                            }
                        }
                        if (i10 == i11 && i5 + 1 == list.get(i4).size()) {
                            buffer.writeInt(list2.get(i4).intValue());
                        } else {
                            buffer.writeInt(-((int) (intCount + getIntCount(buffer2))));
                            buildTrieRecursive(intCount, buffer2, i5 + 1, list, i4, i11, list2);
                        }
                        i4 = i11;
                    }
                    buffer.writeAll(buffer2);
                    return;
                }
                int iMin = Math.min(byteString.size(), byteString2.size());
                int i12 = 0;
                for (int i13 = i5; i13 < iMin && byteString.getByte(i13) == byteString2.getByte(i13); i13++) {
                    i12++;
                }
                long intCount2 = j + getIntCount(buffer) + 2 + i12 + 1;
                buffer.writeInt(-i12);
                buffer.writeInt(iIntValue);
                int i14 = i12 + i5;
                while (i5 < i14) {
                    buffer.writeInt(byteString.getByte(i5) & 255);
                    i5++;
                }
                if (i4 + 1 == i3) {
                    if (i14 == list.get(i4).size()) {
                        buffer.writeInt(list2.get(i4).intValue());
                        return;
                    } else {
                        "Check failed.".toString();
                        throw new IllegalStateException("Check failed.");
                    }
                }
                Buffer buffer3 = new Buffer();
                buffer.writeInt(-((int) (getIntCount(buffer3) + intCount2)));
                buildTrieRecursive(intCount2, buffer3, i14, list, i4, i3, list2);
                buffer.writeAll(buffer3);
                return;
            }
            "Failed requirement.".toString();
            throw new IllegalArgumentException("Failed requirement.");
        }

        public static /* synthetic */ void buildTrieRecursive$default(Companion companion, long j, Buffer buffer, int i, List list, int i2, int i3, List list2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                j = 0;
            }
            if ((i4 & 4) != 0) {
                i = 0;
            }
            if ((i4 & 16) != 0) {
                i2 = 0;
            }
            if ((i4 & 32) != 0) {
                i3 = list.size();
            }
            companion.buildTrieRecursive(j, buffer, i, list, i2, i3, list2);
        }
    }

    public /* bridge */ boolean contains(ByteString byteString) {
        return super.contains((Options) byteString);
    }

    public /* bridge */ int indexOf(ByteString byteString) {
        return super.indexOf((Options) byteString);
    }

    public /* bridge */ int lastIndexOf(ByteString byteString) {
        return super.lastIndexOf((Options) byteString);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof ByteString)) {
            return false;
        }
        return contains((ByteString) obj);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public ByteString get(int i) {
        return this.byteStrings[i];
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof ByteString)) {
            return -1;
        }
        return indexOf((ByteString) obj);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof ByteString)) {
            return -1;
        }
        return lastIndexOf((ByteString) obj);
    }

    public Options(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }
}

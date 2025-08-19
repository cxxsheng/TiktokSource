package com.ss.android.ugc.aweme.innerpush.tools;

import android.graphics.Rect;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class NinePatchChunk {
    public static final Companion Companion = new Companion();
    public static final int NO_COLOR = 1;
    public static final int TRANSPARENT_COLOR = 0;
    public List<NinePatchDiv> xDivs = new ArrayList();
    public List<NinePatchDiv> yDivs = new ArrayList();
    public Rect padding = new Rect();
    public int[] colors = new int[0];

    public static final class Companion {
        public final int getNO_COLOR() {
            return NinePatchChunk.NO_COLOR;
        }

        public final int getTRANSPARENT_COLOR() {
            return NinePatchChunk.TRANSPARENT_COLOR;
        }

        public final NinePatchChunk createEmptyChunk() {
            NinePatchChunk ninePatchChunk = new NinePatchChunk();
            ninePatchChunk.setColors(new int[0]);
            ninePatchChunk.setPadding(new Rect());
            ninePatchChunk.setYDivs(new ArrayList());
            ninePatchChunk.setXDivs(new ArrayList());
            return ninePatchChunk;
        }

        private final List<NinePatchDiv> getRegions(List<NinePatchDiv> list, int i) {
            ArrayList arrayList = new ArrayList();
            if (list != null && !list.isEmpty()) {
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    NinePatchDiv ninePatchDiv = list.get(i2);
                    if (i2 == 0) {
                        if (ninePatchDiv.getStart() != 0) {
                            arrayList.add(new NinePatchDiv(0, ninePatchDiv.getStart() - 1));
                        }
                    } else if (i2 > 0) {
                        arrayList.add(new NinePatchDiv(list.get(i2 - 1).getEnd(), ninePatchDiv.getStart() - 1));
                    }
                    arrayList.add(new NinePatchDiv(ninePatchDiv.getStart(), ninePatchDiv.getEnd() - 1));
                    if (i2 == list.size() - 1 && ninePatchDiv.getEnd() < i) {
                        arrayList.add(new NinePatchDiv(ninePatchDiv.getEnd(), i - 1));
                    }
                }
            }
            return arrayList;
        }

        public final void createColorsArrayAndSet(NinePatchChunk ninePatchChunk, int i, int i2) {
            int[] iArrCreateColorsArray = createColorsArray(ninePatchChunk, i, i2);
            if (ninePatchChunk != null) {
                ninePatchChunk.setColors(iArrCreateColorsArray);
            }
        }

        public final int[] createColorsArray(NinePatchChunk ninePatchChunk, int i, int i2) {
            if (ninePatchChunk == null) {
                return new int[0];
            }
            int[] iArr = new int[getRegions(ninePatchChunk.getXDivs(), i).size() * getRegions(ninePatchChunk.getYDivs(), i2).size()];
            Arrays.fill(iArr, getNO_COLOR());
            return iArr;
        }
    }

    public final int[] getColors() {
        return this.colors;
    }

    public final Rect getPadding() {
        return this.padding;
    }

    public final List<NinePatchDiv> getXDivs() {
        return this.xDivs;
    }

    public final List<NinePatchDiv> getYDivs() {
        return this.yDivs;
    }

    public final byte[] toBytes() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate((this.xDivs.size() * 2 * 4) + 32 + (this.yDivs.size() * 2 * 4) + (this.colors.length * 4)).order(ByteOrder.nativeOrder());
        byteBufferOrder.put((byte) 1);
        byteBufferOrder.put((byte) (this.xDivs.size() * 2));
        byteBufferOrder.put((byte) (this.yDivs.size() * 2));
        byteBufferOrder.put((byte) this.colors.length);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(0);
        byteBufferOrder.putInt(this.padding.left);
        byteBufferOrder.putInt(this.padding.right);
        byteBufferOrder.putInt(this.padding.top);
        byteBufferOrder.putInt(this.padding.bottom);
        byteBufferOrder.putInt(0);
        for (NinePatchDiv ninePatchDiv : this.xDivs) {
            byteBufferOrder.putInt(ninePatchDiv.getStart());
            byteBufferOrder.putInt(ninePatchDiv.getEnd());
        }
        for (NinePatchDiv ninePatchDiv2 : this.yDivs) {
            byteBufferOrder.putInt(ninePatchDiv2.getStart());
            byteBufferOrder.putInt(ninePatchDiv2.getEnd());
        }
        for (int i : this.colors) {
            byteBufferOrder.putInt(i);
        }
        byte[] bArrArray = byteBufferOrder.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        return bArrArray;
    }

    public final void setColors(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.colors = iArr;
    }

    public final void setPadding(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.padding = rect;
    }

    public final void setXDivs(List<NinePatchDiv> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.xDivs = list;
    }

    public final void setYDivs(List<NinePatchDiv> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.yDivs = list;
    }
}

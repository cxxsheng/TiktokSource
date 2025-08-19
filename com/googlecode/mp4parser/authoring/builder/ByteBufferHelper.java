package com.googlecode.mp4parser.authoring.builder;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class ByteBufferHelper {
    public static List<ByteBuffer> mergeAdjacentBuffers(List<ByteBuffer> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (ByteBuffer byteBuffer : list) {
            int size = arrayList.size() - 1;
            if (size >= 0) {
                if (byteBuffer.hasArray() && ((ByteBuffer) arrayList.get(size)).hasArray() && byteBuffer.array() == ((ByteBuffer) arrayList.get(size)).array() && ((ByteBuffer) arrayList.get(size)).arrayOffset() + ((Buffer) arrayList.get(size)).limit() == byteBuffer.arrayOffset()) {
                    ByteBuffer byteBuffer2 = (ByteBuffer) arrayList.remove(size);
                    arrayList.add(ByteBuffer.wrap(byteBuffer.array(), byteBuffer2.arrayOffset(), byteBuffer2.limit() + byteBuffer.limit()).slice());
                } else if ((byteBuffer instanceof MappedByteBuffer) && (arrayList.get(size) instanceof MappedByteBuffer) && ((Buffer) arrayList.get(size)).limit() == ((Buffer) arrayList.get(size)).capacity() - byteBuffer.capacity()) {
                    ByteBuffer byteBuffer3 = (ByteBuffer) arrayList.get(size);
                    byteBuffer3.limit(byteBuffer.limit() + byteBuffer3.limit());
                }
            }
            byteBuffer.reset();
            arrayList.add(byteBuffer);
        }
        return arrayList;
    }
}

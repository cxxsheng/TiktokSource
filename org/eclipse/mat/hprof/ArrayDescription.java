package org.eclipse.mat.hprof;

import java.lang.ref.SoftReference;

/* loaded from: classes49.dex */
public class ArrayDescription {

    public static class Offline extends ArrayDescription {
        public int arraySize;
        public int elementSize;
        public boolean isPrimitive;
        public SoftReference<Object> lazyReadContent = new SoftReference<>(null);
        public long position;

        public int getArraySize() {
            return this.arraySize;
        }

        public int getElementSize() {
            return this.elementSize;
        }

        public long getPosition() {
            return this.position;
        }

        public boolean isPrimitive() {
            return this.isPrimitive;
        }

        public Object getLazyReadContent() {
            return this.lazyReadContent.get();
        }

        public void setLazyReadContent(Object obj) {
            this.lazyReadContent = new SoftReference<>(obj);
        }

        public Offline(boolean z, long j, int i, int i2) {
            this.isPrimitive = z;
            this.position = j;
            this.elementSize = i;
            this.arraySize = i2;
        }
    }

    public static class Raw extends ArrayDescription {
        public byte[] content;

        public byte[] getContent() {
            return this.content;
        }

        public Raw(byte[] bArr) {
            this.content = bArr;
        }
    }
}

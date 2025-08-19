package com.ss.android.ugc.aweme.property;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

/* loaded from: classes10.dex */
public final class ImagePixelMaxSize32Bit {
    public static final MaxSize LIZ = new MaxSize(-1, -1, -1, -1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(91));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(92));

    public static final class MaxSize {
        public final int landscapeMaxHeight;
        public final int landscapeMaxWidth;
        public final int portraitMaxHeight;
        public final int portraitMaxWidth;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.portraitMaxWidth), Integer.valueOf(this.portraitMaxHeight), Integer.valueOf(this.landscapeMaxWidth), Integer.valueOf(this.landscapeMaxHeight)};
        }

        public final MaxSize copy(int i, int i2, int i3, int i4) {
            return new MaxSize(i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof MaxSize) {
                return CheckNpe.checkEqual(((MaxSize) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ImagePixelMaxSize32Bit$MaxSize:%s,%s,%s,%s", getObjects());
        }

        public final int getLandscapeMaxHeight() {
            return this.landscapeMaxHeight;
        }

        public final int getLandscapeMaxWidth() {
            return this.landscapeMaxWidth;
        }

        public final int getPortraitMaxHeight() {
            return this.portraitMaxHeight;
        }

        public final int getPortraitMaxWidth() {
            return this.portraitMaxWidth;
        }

        public MaxSize() {
            this(-1, -1, -1, -1);
        }

        public MaxSize(int i, int i2, int i3, int i4) {
            this.portraitMaxWidth = i;
            this.portraitMaxHeight = i2;
            this.landscapeMaxWidth = i3;
            this.landscapeMaxHeight = i4;
        }
    }
}

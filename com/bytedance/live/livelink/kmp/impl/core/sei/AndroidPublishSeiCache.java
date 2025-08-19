package com.bytedance.live.livelink.kmp.impl.core.sei;

import X.C0P9S;
import X.C642060P0f;
import X.InterfaceC642470P1u;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes8.dex */
public final class AndroidPublishSeiCache extends C642060P0f {
    public ByteBuffer LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidPublishSeiCache(InterfaceC642470P1u linkService) {
        super(linkService);
        Intrinsics.checkNotNullParameter(linkService, "linkService");
    }

    @Override // X.C642060P0f
    public final ByteBuffer LIZIZ(Object obj) {
        if (obj instanceof ByteBuffer) {
            return (ByteBuffer) obj;
        }
        if (obj instanceof String) {
            int length = ((String) obj).length();
            ByteBuffer byteBuffer = this.LIZJ;
            if (byteBuffer == null || byteBuffer.capacity() < length + 64) {
                this.LIZJ = ByteBuffer.allocateDirect(length + 64);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sei length ");
                sb.append(length);
                sb.append(" and 1024 is too large.");
                C0P9S.LIZJ("CommonSeiManager", StringBuilderCache.release(sb));
            }
            Ref.IntRef intRef = new Ref.IntRef();
            int i = 3;
            while (true) {
                int i2 = i - 1;
                int iCapacity = 0;
                if (i <= 0) {
                    break;
                }
                ByteBuffer byteBuffer2 = this.LIZJ;
                ALambdaS952S0100000_15 aLambdaS952S0100000_15 = new ALambdaS952S0100000_15(intRef, 91);
                if (byteBuffer2 != null && obj != null) {
                    aLambdaS952S0100000_15.invoke(byteBuffer2, obj);
                }
                if (intRef.element != 0) {
                    break;
                }
                ByteBuffer byteBuffer3 = this.LIZJ;
                if (byteBuffer3 != null) {
                    iCapacity = byteBuffer3.capacity();
                }
                this.LIZJ = ByteBuffer.allocateDirect(iCapacity * 2);
                i = i2;
            }
            if (intRef.element > 0) {
                ByteBuffer byteBuffer4 = this.LIZJ;
                if (byteBuffer4 != null) {
                    byteBuffer4.position(0);
                }
                ByteBuffer byteBuffer5 = this.LIZJ;
                if (byteBuffer5 != null) {
                    byteBuffer5.limit(intRef.element);
                }
                ByteBuffer byteBuffer6 = this.LIZJ;
                if (byteBuffer6 != null) {
                    return byteBuffer6.slice();
                }
                return null;
            }
            return null;
        }
        return null;
    }
}

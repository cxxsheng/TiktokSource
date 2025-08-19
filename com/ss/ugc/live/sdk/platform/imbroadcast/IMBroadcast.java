package com.ss.ugc.live.sdk.platform.imbroadcast;

import X.InterfaceC1427810n9M;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.LimitedSizeHashMap;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class IMBroadcast {
    public final LimitedSizeHashMap LIZ = new LimitedSizeHashMap(1024);
    public final HashMap<String, WeakContainer<InterfaceC1427810n9M>> LIZIZ = new HashMap<>();

    public final void LIZ(String str, InterfaceC1427810n9M interfaceC1427810n9M) {
        if (str != null) {
            WeakContainer<InterfaceC1427810n9M> weakContainer = this.LIZIZ.get(str);
            if (weakContainer != null) {
                weakContainer.add(interfaceC1427810n9M);
                return;
            }
            WeakContainer<InterfaceC1427810n9M> weakContainer2 = new WeakContainer<>();
            weakContainer2.add(interfaceC1427810n9M);
            this.LIZIZ.put(str, weakContainer2);
        }
    }

    public static final class DecodeFailedException extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        public DecodeFailedException(String method, String msgId) {
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(msgId, "msgId");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DecodeFailedException: [");
            sb.append(method);
            sb.append('_');
            sb.append(msgId);
            sb.append(']');
            super(StringBuilderCache.release(sb));
        }
    }
}

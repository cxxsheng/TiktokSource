package com.bytedance.caijing.sdk.infra.base.api.container.openplatform;

import com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public interface ICJBidJSBBlock extends ICJService {
    BlockJsbInvokeResult isBlock(String str, String str2, ICJContextProvider iCJContextProvider);

    boolean shouldBlock(String str, String str2, ICJContextProvider iCJContextProvider);

    public static final class BlockJsbInvokeResult {
        public final String msg;
        public final boolean shouldBlock;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.shouldBlock), this.msg};
        }

        public final BlockJsbInvokeResult copy(boolean z, String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new BlockJsbInvokeResult(z, msg);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BlockJsbInvokeResult) {
                return CheckNpe.checkEqual(((BlockJsbInvokeResult) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ICJBidJSBBlock$BlockJsbInvokeResult:%s,%s", getObjects());
        }

        public final String getMsg() {
            return this.msg;
        }

        public final boolean getShouldBlock() {
            return this.shouldBlock;
        }

        public BlockJsbInvokeResult(boolean z, String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.shouldBlock = z;
            this.msg = msg;
        }
    }
}

package kotlinx.coroutines;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public interface InternalCompletionHandler {
    void invoke(Throwable th);

    public static final class UserSupplied implements InternalCompletionHandler {
        public final Function1<Throwable, Unit> handler;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InternalCompletionHandler.UserSupplied[");
            sb.append(DebugStringsKt.getClassSimpleName(this.handler));
            sb.append('@');
            sb.append(DebugStringsKt.getHexAddress(this));
            sb.append(']');
            return StringBuilderCache.release(sb);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public UserSupplied(Function1<? super Throwable, Unit> function1) {
            this.handler = function1;
        }

        @Override // kotlinx.coroutines.InternalCompletionHandler
        public void invoke(Throwable th) {
            this.handler.invoke(th);
        }
    }
}

package okio;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SocketAsyncTimeout extends AsyncTimeout {
    public final Socket socket;

    @Override // okio.AsyncTimeout
    public void timedOut() throws IOException {
        try {
            this.socket.close();
        } catch (AssertionError e) {
            if (Okio.isAndroidGetsocknameError(e)) {
                Logger logger = Okio__JvmOkioKt.logger;
                Level level = Level.WARNING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to close timed out socket ");
                sb.append(this.socket);
                logger.log(level, StringBuilderCache.release(sb), (Throwable) e);
                return;
            }
            throw e;
        } catch (Exception e2) {
            Logger logger2 = Okio__JvmOkioKt.logger;
            Level level2 = Level.WARNING;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Failed to close timed out socket ");
            sb2.append(this.socket);
            logger2.log(level2, StringBuilderCache.release(sb2), (Throwable) e2);
        }
    }

    public SocketAsyncTimeout(Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        this.socket = socket;
    }

    @Override // okio.AsyncTimeout
    public IOException newTimeoutException(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}

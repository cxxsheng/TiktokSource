package okhttp3.ttnet;

import android.text.TextUtils;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.BindException;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;

/* loaded from: classes41.dex */
public class TTNetUtils {
    public static boolean isRequestTimeout(IOException iOException) {
        Throwable cause;
        if (iOException == null) {
            return false;
        }
        if ("Canceled#Reason=-192".equals(iOException.getMessage())) {
            return true;
        }
        if (!(iOException instanceof InterruptedIOException) || (cause = iOException.getCause()) == null || TextUtils.isEmpty(cause.getMessage()) || !"Canceled#Reason=-192".equals(cause.getMessage())) {
            return false;
        }
        return true;
    }

    public static int convertExceptionToErrorCode(IOException iOException) {
        if (iOException instanceof SSLHandshakeException) {
            return -148;
        }
        if (iOException instanceof SSLKeyException) {
            return -149;
        }
        if (iOException instanceof SSLProtocolException) {
            return -107;
        }
        if (iOException instanceof SSLPeerUnverifiedException) {
            return -153;
        }
        if (iOException instanceof UnknownHostException) {
            return -105;
        }
        if (iOException instanceof ConnectException) {
            return convertConnectException(iOException, -104);
        }
        if (iOException instanceof PortUnreachableException) {
            return -108;
        }
        if (iOException instanceof NoRouteToHostException) {
            return -109;
        }
        if (iOException instanceof BindException) {
            return -147;
        }
        if (iOException instanceof SocketException) {
            return convertConnectException(iOException, -15);
        }
        if (iOException instanceof MalformedURLException) {
            return -300;
        }
        if (iOException instanceof SocketTimeoutException) {
            return -118;
        }
        if (iOException instanceof ProtocolException) {
            return -901;
        }
        if (iOException instanceof HttpRetryException) {
            String message = iOException.getMessage();
            if (!TextUtils.isEmpty(message) && message.contains("Too many follow-up requests")) {
                return -310;
            }
            return -196;
        }
        if (iOException instanceof UnknownServiceException) {
            return -902;
        }
        if (iOException != null && "Canceled#Reason=-199".equals(iOException.getMessage())) {
            return TTOkHttpConstants.ERR_TTNET_APP_TIMED_OUT;
        }
        if (isRequestTimeout(iOException)) {
            return TTOkHttpConstants.ERR_TTNET_REQUEST_TIMED_OUT;
        }
        return -1;
    }

    public static int convertConnectException(IOException iOException, int i) {
        if (iOException == null) {
            return i;
        }
        try {
            int iConvertConnectionExceptionInternal = convertConnectionExceptionInternal(iOException.getMessage(), i);
            if (iConvertConnectionExceptionInternal != i) {
                return iConvertConnectionExceptionInternal;
            }
            try {
                Throwable cause = iOException.getCause();
                if (cause == null) {
                    return iConvertConnectionExceptionInternal;
                }
                String message = cause.getMessage();
                if (TextUtils.isEmpty(message)) {
                    return iConvertConnectionExceptionInternal;
                }
                return convertConnectionExceptionInternal(message, i);
            } catch (Throwable unused) {
                return iConvertConnectionExceptionInternal;
            }
        } catch (Throwable unused2) {
            return i;
        }
    }

    public static int convertConnectionExceptionInternal(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        if (!str.contains("ECONNRESET") && !str.contains("Connection reset") && !str.contains("reset by peer")) {
            if (str.contains("ECONNREFUSED")) {
                return -102;
            }
            if (!str.contains("CONNECTION_ABORTED") && !str.contains("connection abort")) {
                if (!str.contains("ENETDOWN") && !str.contains("Network is unreachable")) {
                    if (!str.contains("EHOSTUNREACH") && !str.contains("ENETUNREACH")) {
                        if (str.contains("EADDRNOTAVAIL")) {
                            return -108;
                        }
                        if (!str.contains("EADDRINUSE")) {
                            return i;
                        }
                        return -147;
                    }
                    return -109;
                }
                return -106;
            }
            return -103;
        }
        return -101;
    }
}

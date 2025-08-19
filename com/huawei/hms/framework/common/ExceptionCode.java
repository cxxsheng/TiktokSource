package com.huawei.hms.framework.common;

import android.text.TextUtils;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;

/* loaded from: classes3.dex */
public class ExceptionCode {
    public static int getErrorCodeFromException(Exception exc) {
        if (exc == null) {
            return 10000802;
        }
        if (!(exc instanceof IOException)) {
            return 10000000;
        }
        String message = exc.getMessage();
        if (message == null) {
            return 10000802;
        }
        String lowerCase = StringUtils.toLowerCase(message);
        int errorCodeFromMsg = getErrorCodeFromMsg(lowerCase);
        if (errorCodeFromMsg != 10000802) {
            return errorCodeFromMsg;
        }
        if (exc instanceof SocketTimeoutException) {
            return getErrorCodeSocketTimeout(exc);
        }
        if (exc instanceof ConnectException) {
            return 10000403;
        }
        if (exc instanceof NoRouteToHostException) {
            return 10000301;
        }
        if (exc instanceof SSLProtocolException) {
            return 10000500;
        }
        if (exc instanceof SSLHandshakeException) {
            return 10000501;
        }
        if (exc instanceof SSLPeerUnverifiedException) {
            return 10000502;
        }
        if (exc instanceof UnknownHostException) {
            return 10000300;
        }
        if (exc instanceof InterruptedIOException) {
            if (lowerCase.contains("connection has been shut down")) {
                return 10000405;
            }
            return 10000804;
        }
        if (exc instanceof ProtocolException) {
            return 10000801;
        }
        return errorCodeFromMsg;
    }

    public static int getErrorCodeSocketTimeout(Exception exc) {
        String strCheckExceptionContainsKey = checkExceptionContainsKey(exc, "connect", "read", "write");
        strCheckExceptionContainsKey.getClass();
        switch (strCheckExceptionContainsKey.hashCode()) {
            case 3496342:
                if (!strCheckExceptionContainsKey.equals("read")) {
                    return 10000803;
                }
                return 10000600;
            case 113399775:
                if (!strCheckExceptionContainsKey.equals("write")) {
                    return 10000803;
                }
                return 10000700;
            case 951351530:
                if (!strCheckExceptionContainsKey.equals("connect")) {
                    return 10000803;
                }
                return 10000400;
            default:
                return 10000803;
        }
    }

    public static int getErrorCodeFromMsg(String str) {
        if (str.contains("unexpected end of stream")) {
            return 10000800;
        }
        if (str.contains("unable to resolve host")) {
            return 10000300;
        }
        if (str.contains("read error")) {
            return 10000601;
        }
        if (str.contains("connection reset")) {
            return 10000401;
        }
        if (str.contains("software caused connection abort")) {
            return 10000402;
        }
        if (str.contains("failed to connect to")) {
            return 10000403;
        }
        if (str.contains("connection refused")) {
            return 10000404;
        }
        if (str.contains("connection timed out")) {
            return 10000400;
        }
        if (str.contains("no route to host")) {
            return 10000301;
        }
        if (str.contains("network is unreachable")) {
            return 10000200;
        }
        if (str.contains("socket closed")) {
            return 10000406;
        }
        return 10000802;
    }

    public static String checkExceptionContainsKey(Exception exc, String... strArr) {
        return checkStrContainsKey(StringUtils.toLowerCase(exc.getMessage()), strArr);
    }

    public static String checkStrContainsKey(String str, String... strArr) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (String str2 : strArr) {
            if (str.contains(str2)) {
                return str2;
            }
        }
        return "";
    }
}

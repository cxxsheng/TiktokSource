package org.bouncycastle.est.jcajce;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.est.ESTClient;
import org.bouncycastle.est.ESTClientSourceProvider;
import org.bouncycastle.est.ESTException;
import org.bouncycastle.est.ESTRequest;
import org.bouncycastle.est.ESTRequestBuilder;
import org.bouncycastle.est.ESTResponse;
import org.bouncycastle.est.Source;
import org.bouncycastle.util.Properties;

/* loaded from: classes41.dex */
public class DefaultESTClient implements ESTClient {
    public final ESTClientSourceProvider sslSocketProvider;
    public static final Charset utf8 = Charset.forName("UTF-8");
    public static byte[] CRLF = {13, 10};

    public class PrintingOutputStream extends OutputStream {
        public final OutputStream tgt;

        public PrintingOutputStream(OutputStream outputStream) {
            this.tgt = outputStream;
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            System.out.print(String.valueOf((char) i));
            this.tgt.write(i);
        }
    }

    public DefaultESTClient(ESTClientSourceProvider eSTClientSourceProvider) {
        this.sslSocketProvider = eSTClientSourceProvider;
    }

    public static void writeLine(OutputStream outputStream, String str) throws IOException {
        outputStream.write(str.getBytes());
        outputStream.write(CRLF);
    }

    @Override // org.bouncycastle.est.ESTClient
    public ESTResponse doRequest(ESTRequest eSTRequest) throws IOException {
        ESTResponse eSTResponsePerformRequest;
        int i = 15;
        while (true) {
            eSTResponsePerformRequest = performRequest(eSTRequest);
            eSTRequest = redirectURL(eSTResponsePerformRequest);
            if (eSTRequest == null) {
                break;
            }
            i--;
            if (i <= 0) {
                if (i == 0) {
                    throw new ESTException("Too many redirects..");
                }
            }
        }
        return eSTResponsePerformRequest;
    }

    public ESTResponse performRequest(ESTRequest eSTRequest) {
        Source source = null;
        try {
            Source sourceMakeSource = this.sslSocketProvider.makeSource(eSTRequest.getURL().getHost(), eSTRequest.getURL().getPort());
            if (eSTRequest.getListener() != null) {
                eSTRequest = eSTRequest.getListener().onConnection(sourceMakeSource, eSTRequest);
            }
            Set<String> setAsKeySet = Properties.asKeySet("org.bouncycastle.debug.est");
            OutputStream printingOutputStream = (setAsKeySet.contains("output") || setAsKeySet.contains("all")) ? new PrintingOutputStream(sourceMakeSource.getOutputStream()) : sourceMakeSource.getOutputStream();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(eSTRequest.getURL().getPath());
            sb.append(eSTRequest.getURL().getQuery() != null ? eSTRequest.getURL().getQuery() : "");
            String strRelease = StringBuilderCache.release(sb);
            ESTRequestBuilder eSTRequestBuilder = new ESTRequestBuilder(eSTRequest);
            if (!eSTRequest.getHeaders().containsKey("Connection")) {
                eSTRequestBuilder.addHeader("Connection", "close");
            }
            URL url = eSTRequest.getURL();
            eSTRequestBuilder.setHeader("Host", url.getPort() > -1 ? String.format("%s:%d", url.getHost(), Integer.valueOf(url.getPort())) : url.getHost());
            ESTRequest eSTRequestBuild = eSTRequestBuilder.build();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(eSTRequestBuild.getMethod());
            sb2.append(" ");
            sb2.append(strRelease);
            sb2.append(" HTTP/1.1");
            writeLine(printingOutputStream, StringBuilderCache.release(sb2));
            for (Map.Entry<String, String[]> entry : eSTRequestBuild.getHeaders().entrySet()) {
                String[] value = entry.getValue();
                for (int i = 0; i != value.length; i++) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(entry.getKey());
                    sb3.append(": ");
                    sb3.append(value[i]);
                    writeLine(printingOutputStream, StringBuilderCache.release(sb3));
                }
            }
            printingOutputStream.write(CRLF);
            printingOutputStream.flush();
            eSTRequestBuild.writeData(printingOutputStream);
            printingOutputStream.flush();
            if (eSTRequestBuild.getHijacker() == null) {
                return new ESTResponse(eSTRequestBuild, sourceMakeSource);
            }
            ESTResponse eSTResponseHijack = eSTRequestBuild.getHijacker().hijack(eSTRequestBuild, sourceMakeSource);
            if (eSTResponseHijack == null) {
                sourceMakeSource.close();
            }
            return eSTResponseHijack;
        } catch (Throwable th) {
            if (0 != 0) {
                source.close();
            }
            throw th;
        }
    }

    public ESTRequest redirectURL(ESTResponse eSTResponse) throws IOException {
        if (eSTResponse.getStatusCode() < 300 || eSTResponse.getStatusCode() > 399) {
            return null;
        }
        switch (eSTResponse.getStatusCode()) {
            case 301:
            case 302:
            case 303:
            case 306:
            case 307:
                String header = eSTResponse.getHeader("Location");
                if ("".equals(header)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Redirect status type: ");
                    sb.append(eSTResponse.getStatusCode());
                    sb.append(" but no location header");
                    throw new ESTException(StringBuilderCache.release(sb));
                }
                ESTRequestBuilder eSTRequestBuilder = new ESTRequestBuilder(eSTResponse.getOriginalRequest());
                if (header.startsWith("http")) {
                    eSTRequestBuilder.withURL(new URL(header));
                } else {
                    URL url = eSTResponse.getOriginalRequest().getURL();
                    eSTRequestBuilder.withURL(new URL(url.getProtocol(), url.getHost(), url.getPort(), header));
                }
                ESTRequest eSTRequestBuild = eSTRequestBuilder.build();
                if (eSTRequestBuild != null) {
                    eSTResponse.close();
                }
                return eSTRequestBuild;
            case 304:
            case 305:
            default:
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Client does not handle http status code: ");
                sb2.append(eSTResponse.getStatusCode());
                throw new ESTException(StringBuilderCache.release(sb2));
        }
    }
}

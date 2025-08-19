package com.ss.android.ugc.aweme.live.livehostimpl;

import X.C12MG;
import X.C1415830mq2;
import X.C1430760nE7;
import X.C1EWF;
import X.C288390BBy;
import X.C802800VUl;
import X.C802810VUm;
import X.InterfaceC1407540mcf;
import X.InterfaceC19783512Lu;
import com.bytedance.android.live.api.exceptions.local.ApiLocalException;
import com.bytedance.android.live.api.exceptions.local.ResponseNoDataException;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.network.ICustomServerResponseExtraInfoParser;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class LiveServerResponseExtraInfoParserImpl implements ICustomServerResponseExtraInfoParser {
    public static volatile LiveServerResponseExtraInfoParserImpl LIZIZ;
    public InterfaceC1407540mcf LIZ;

    public static LiveServerResponseExtraInfoParserImpl LJ() {
        if (LIZIZ == null) {
            synchronized (LiveServerResponseExtraInfoParserImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LiveServerResponseExtraInfoParserImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.network.ICustomServerResponseExtraInfoParser
    public final Set<Class<? extends Throwable>> LIZ() {
        Set<Class<? extends Throwable>> set;
        InterfaceC1407540mcf interfaceC1407540mcfLJFF = LJFF();
        if (interfaceC1407540mcfLJFF == null || (set = ((C1415830mq2) interfaceC1407540mcfLJFF).LIZIZ) == null) {
            return new LinkedHashSet();
        }
        return set;
    }

    @Override // com.ss.android.ugc.aweme.network.ICustomServerResponseExtraInfoParser
    public final Set<Class<?>> LIZLLL() {
        Set<Class<?>> set;
        InterfaceC1407540mcf interfaceC1407540mcfLJFF = LJFF();
        if (interfaceC1407540mcfLJFF == null || (set = ((C1415830mq2) interfaceC1407540mcfLJFF).LIZ) == null) {
            return new LinkedHashSet();
        }
        return set;
    }

    public final InterfaceC1407540mcf LJFF() {
        InterfaceC1407540mcf interfaceC1407540mcf = this.LIZ;
        if (interfaceC1407540mcf != null) {
            return interfaceC1407540mcf;
        }
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService == null) {
            return null;
        }
        InterfaceC1407540mcf interfaceC1407540mcfCreateLiveResponseExtraInfoParser = liveService.createLiveResponseExtraInfoParser();
        this.LIZ = interfaceC1407540mcfCreateLiveResponseExtraInfoParser;
        return interfaceC1407540mcfCreateLiveResponseExtraInfoParser;
    }

    @Override // com.ss.android.ugc.aweme.network.ICustomServerResponseExtraInfoParser
    public final C802800VUl LIZIZ(final Throwable throwable) {
        C12MG c12mg;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        InterfaceC1407540mcf interfaceC1407540mcfLJFF = LJFF();
        if (interfaceC1407540mcfLJFF == null) {
            return null;
        }
        final C1415830mq2 c1415830mq2 = (C1415830mq2) interfaceC1407540mcfLJFF;
        if (throwable instanceof ResponseNoDataException) {
            c12mg = new C12MG() { // from class: X.12MA
                @Override // X.C12MG
                public final long getServerTimestamp() {
                    R r;
                    C1430760nE7 response = ((ResponseNoDataException) throwable).getResponse();
                    if (response != null && (r = response.extra) != 0) {
                        return r.now;
                    }
                    return System.currentTimeMillis();
                }

                @Override // X.C12MG
                public final C12MF getStatusInfo() {
                    String str;
                    RequestError requestError;
                    C1415830mq2 c1415830mq22 = c1415830mq2;
                    int errorCode = ((ApiException) throwable).getErrorCode();
                    String message = ((ResponseNoDataException) throwable).getMessage();
                    C1430760nE7 response = ((ResponseNoDataException) throwable).getResponse();
                    if (response != null && (requestError = response.error) != null) {
                        str = requestError.prompts;
                    } else {
                        str = null;
                    }
                    c1415830mq22.getClass();
                    return new C12MF(errorCode, message, str);
                }
            };
        } else if (throwable instanceof ApiLocalException) {
            c12mg = new C12MG() { // from class: X.12MB
                @Override // X.C12MG
                public final long getServerTimestamp() {
                    return -1L;
                }

                @Override // X.C12MG
                public final C12MF getStatusInfo() {
                    C1415830mq2 c1415830mq22 = c1415830mq2;
                    int errorCode = ((ApiException) throwable).getErrorCode();
                    String message = ((ApiLocalException) throwable).getMessage();
                    c1415830mq22.getClass();
                    return new C12MF(errorCode, message, "");
                }
            };
        } else {
            if (!(throwable instanceof ApiServerException)) {
                return null;
            }
            c12mg = new C12MG() { // from class: X.12ME
                @Override // X.C12MG
                public final long getServerTimestamp() {
                    return -1L;
                }

                @Override // X.C12MG
                public final C12MF getStatusInfo() {
                    C1415830mq2 c1415830mq22 = c1415830mq2;
                    int errorCode = ((ApiException) throwable).getErrorCode();
                    String message = ((ApiServerException) throwable).getMessage();
                    String prompt = ((ApiServerException) throwable).getPrompt();
                    c1415830mq22.getClass();
                    return new C12MF(errorCode, message, prompt);
                }
            };
        }
        return LJI(c12mg);
    }

    public static C802800VUl LJI(C12MG c12mg) {
        C802810VUm c802810VUm = new C802810VUm();
        c802810VUm.LIZ = c12mg.getStatusInfo().LIZ;
        c802810VUm.LIZIZ = c12mg.getStatusInfo().LIZIZ;
        c12mg.getStatusInfo().getClass();
        c802810VUm.LIZJ = c12mg.getStatusInfo().LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ssresponse parsed by live parser and convert to ServerResponseExtraInfo, error code is ");
        sb.append(c802810VUm.LIZ);
        C1EWF.LIZIZ(6, "LiveServerResponseExtraInfoParser", StringBuilderCache.release(sb));
        return new C802800VUl(c802810VUm, c12mg.getServerTimestamp());
    }

    @Override // com.ss.android.ugc.aweme.network.ICustomServerResponseExtraInfoParser
    public final C802800VUl LIZJ(SsResponse response, String url) {
        C12MG c12mg;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(response, "response");
        InterfaceC1407540mcf interfaceC1407540mcfLJFF = LJFF();
        if (interfaceC1407540mcfLJFF == null) {
            return null;
        }
        final C1415830mq2 c1415830mq2 = (C1415830mq2) interfaceC1407540mcfLJFF;
        final Object objBody = response.body();
        if (objBody instanceof C1430760nE7) {
            c12mg = new C12MG() { // from class: X.12MC
                @Override // X.C12MG
                public final long getServerTimestamp() {
                    return ((C1430760nE7) objBody).extra.now;
                }

                @Override // X.C12MG
                public final C12MF getStatusInfo() {
                    C1415830mq2 c1415830mq22 = c1415830mq2;
                    int i = ((C1430760nE7) objBody).statusCode;
                    c1415830mq22.getClass();
                    return new C12MF(i, "", "");
                }
            };
        } else if (objBody instanceof C288390BBy) {
            c12mg = new C12MG() { // from class: X.12MD
                @Override // X.C12MG
                public final long getServerTimestamp() {
                    return ((C288390BBy) objBody).LIZJ.now;
                }

                @Override // X.C12MG
                public final C12MF getStatusInfo() {
                    C1415830mq2 c1415830mq22 = c1415830mq2;
                    int i = ((C288390BBy) objBody).LIZ;
                    c1415830mq22.getClass();
                    return new C12MF(i, "", "");
                }
            };
        } else {
            if (!(objBody instanceof InterfaceC19783512Lu)) {
                return null;
            }
            c12mg = new C12MG() { // from class: X.12M9
                @Override // X.C12MG
                public final long getServerTimestamp() {
                    return ((InterfaceC19783512Lu) objBody).LIZ().now;
                }

                @Override // X.C12MG
                public final C12MF getStatusInfo() {
                    C1415830mq2 c1415830mq22 = c1415830mq2;
                    int statusCode = ((InterfaceC19783512Lu) objBody).getStatusCode();
                    String str = ((InterfaceC19783512Lu) objBody).getError().message;
                    String str2 = ((InterfaceC19783512Lu) objBody).getError().prompts;
                    c1415830mq22.getClass();
                    return new C12MF(statusCode, str, str2);
                }
            };
        }
        return LJI(c12mg);
    }
}

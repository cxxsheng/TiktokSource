package com.ss.android.ecom.pigeon.conv.init;

import X.C1100670edi;
import X.C1100680edj;
import X.InterfaceC1100100ecn;
import X.InterfaceC1100930ee8;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.init.impl.AbsPigeonBridge;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonSessionInfo;
import com.ss.android.ecom.pigeon.base.utils.ProcessUtils;
import com.ss.android.ecom.pigeon.base.utils.ThreadUtils;
import com.ss.android.ecom.pigeon.conv.ConvDomainService;
import com.ss.android.ecom.pigeon.conv.dto.LinkInfo;
import com.ss.android.ecom.pigeon.depend.frontier.IPigeonFrontierDepend;
import com.ss.android.ecom.pigeon.depend.http.IPigeonHttpCallback;
import com.ss.android.ecom.pigeon.depend.http.dto.PigeonHttpRequest;
import com.ss.android.ecom.pigeon.depend.http.dto.PigeonHttpResponse;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpRequest;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBody;
import com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge;
import com.ss.android.ecom.pigeon.user.dto.UserLoginResult;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS299S0300000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes19.dex */
public final class IMProxyBridgeImpl implements IMProxyBridge {
    public final IMProxyClient LIZ;
    public final InterfaceC1100100ecn LIZIZ;
    public final PigeonOptions LIZJ;
    public final AbsPigeonBridge LIZLLL;
    public final InterfaceC1100930ee8 LJ;
    public final Function0<PigeonSessionInfo> LJFF;

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final String getSecUid() {
        return "";
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final void onIMInitPageResult(int i, long j, long j2) {
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final void onLocalPush(List<IMProxyMessage> list) {
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final int getAppId() {
        return this.LIZJ.LJIIJ;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final String getDeviceId() {
        return this.LIZJ.LJIIL;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final int getImAppId() {
        return this.LIZJ.LJIIJ;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final boolean interceptNoWsPullLink() {
        return this.LIZLLL.interceptNoWsPullLink();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final boolean isMainProcess() {
        return ProcessUtils.INSTANCE.isMainProcess(this.LIZIZ.getAppContext());
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final boolean isNetAvailable() {
        return this.LIZIZ.Hi1().isNetConnected();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final boolean isWsConnected() {
        return this.LIZIZ.dZ0().isFrontierConnected();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final String getToken() {
        LinkInfo linkInfo;
        String str;
        PigeonSessionInfo pigeonSessionInfoInvoke = this.LJFF.invoke();
        if (pigeonSessionInfoInvoke == null || (linkInfo = pigeonSessionInfoInvoke.getLinkInfo()) == null || (str = linkInfo.LIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final long getUid() {
        UserLoginResult userInfo;
        String pigeonId;
        Long longOrNull;
        PigeonSessionInfo pigeonSessionInfoInvoke = this.LJFF.invoke();
        if (pigeonSessionInfoInvoke != null && (userInfo = pigeonSessionInfoInvoke.getUserInfo()) != null && (pigeonId = userInfo.getPigeonId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(pigeonId)) != null) {
            return longOrNull.longValue();
        }
        return 0L;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final boolean isMsgUnread(IMProxyMessage iMProxyMessage) {
        boolean z = false;
        if (iMProxyMessage == null) {
            return false;
        }
        if (TextUtils.isEmpty(iMProxyMessage.getConversationId()) || iMProxyMessage.isSelf() || iMProxyMessage.getMsgType() != 1000) {
            z = true;
        }
        return !z;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final void onNewMsgNotify(IMProxyMessageBody msgBody) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        Integer numMessage_type = msgBody.message_type();
        if (numMessage_type != null) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C2430151(numMessage_type.intValue(), msgBody, null), 3, null);
        }
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final void onTokenInvalid(final int i) {
        String pigeonId;
        String str;
        UserLoginResult userInfo;
        InterfaceC1100930ee8 interfaceC1100930ee8 = this.LJ;
        PigeonSessionInfo pigeonSessionInfoInvoke = this.LJFF.invoke();
        if (pigeonSessionInfoInvoke != null && (userInfo = pigeonSessionInfoInvoke.getUserInfo()) != null) {
            pigeonId = userInfo.getPigeonId();
        } else {
            pigeonId = null;
        }
        PigeonSessionInfo pigeonSessionInfoInvoke2 = this.LJFF.invoke();
        if (pigeonSessionInfoInvoke2 == null || (str = pigeonSessionInfoInvoke2.LIZJ) == null) {
            str = "";
        }
        interfaceC1100930ee8.LIZ(false, pigeonId, str, new IOperationCallback<LinkInfo>() { // from class: X.0ee2
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.LIZ.LIZLLL.onTokenInvalid(i);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(LinkInfo data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZ.LIZ.refreshToken();
            }
        });
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final int genMsgSvrStatus(IMProxyMessage iMProxyMessage) {
        Map<String, String> mapEmptyMap;
        String str;
        boolean z;
        boolean zAreEqual;
        if (iMProxyMessage == null || (mapEmptyMap = iMProxyMessage.getExt()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        if (this.LIZIZ.isForCMode()) {
            str = "2";
        } else {
            str = ProfileManager.VERSION;
        }
        if (!Intrinsics.areEqual(mapEmptyMap.get("visibility_type"), str) && !Intrinsics.areEqual(mapEmptyMap.get("visibility_type"), GeckoXAdapter.INVALID_BUCKET_ID)) {
            z = false;
        } else {
            z = true;
        }
        if (this.LIZJ.LJJIIZI) {
            zAreEqual = Intrinsics.areEqual(mapEmptyMap.get("frontend_need_hidden"), ProfileManager.VERSION);
        } else {
            zAreEqual = false;
        }
        if (!z && !zAreEqual && !this.LIZLLL.shouldIgnoreMsg(mapEmptyMap)) {
            return 0;
        }
        try {
            C1100680edj c1100680edj = new C1100680edj(this.LIZIZ, "im_sdk_filter_message");
            c1100680edj.LJ(iMProxyMessage);
            c1100680edj.LIZJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.conv.ini.IMProxyBridgeImpl", "genMsgSvrStatus", "java/lang/Exception", ProfileManager.VERSION);
            PigeonLogger.ee("genMsgSvrStatus#disabledIf", e);
        }
        return 1;
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.conv.init.IMProxyBridgeImpl$hackMessage$1", f = "IMProxyBridgeImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ecom.pigeon.conv.init.IMProxyBridgeImpl$hackMessage$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IMProxyMessageBody $msgBody;
        public final /* synthetic */ int $msgType;
        public final /* synthetic */ int $sourceType;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, IMProxyMessageBody iMProxyMessageBody, int i2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$msgType = i;
            this.$msgBody = iMProxyMessageBody;
            this.$sourceType = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IMProxyBridgeImpl.this.new AnonymousClass1(this.$msgType, this.$msgBody, this.$sourceType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String pigeonId;
            UserLoginResult userInfo;
            String str;
            UserLoginResult userInfo2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PigeonSessionInfo pigeonSessionInfoInvoke = IMProxyBridgeImpl.this.LJFF.invoke();
                String str2 = "";
                if (pigeonSessionInfoInvoke == null || (userInfo2 = pigeonSessionInfoInvoke.getUserInfo()) == null || (pigeonId = userInfo2.getPigeonId()) == null) {
                    pigeonId = "";
                }
                PigeonSessionInfo pigeonSessionInfoInvoke2 = IMProxyBridgeImpl.this.LJFF.invoke();
                if (pigeonSessionInfoInvoke2 != null && (userInfo = pigeonSessionInfoInvoke2.getUserInfo()) != null && (str = userInfo.LIZIZ) != null) {
                    str2 = str;
                }
                int i = this.$msgType;
                if (1 <= i && i < 50000) {
                    try {
                        C1100680edj c1100680edj = new C1100680edj(IMProxyBridgeImpl.this.LIZIZ, "im_sdk_get_message");
                        c1100680edj.LJFF(this.$msgBody, pigeonId, this.$sourceType);
                        c1100680edj.LIZJ();
                        IMProxyBridgeImpl iMProxyBridgeImpl = IMProxyBridgeImpl.this;
                        InterfaceC1100100ecn interfaceC1100100ecn = iMProxyBridgeImpl.LIZIZ;
                        iMProxyBridgeImpl.LIZJ.LIZIZ();
                        C1100670edi c1100670edi = new C1100670edi(interfaceC1100100ecn, 1011010290002L);
                        c1100670edi.LJ(pigeonId, str2, IMProxyBridgeImpl.this.LIZJ.LJIIJ, this.$msgBody, this.$sourceType);
                        c1100670edi.LIZJ();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.conv.ini.IMProxyBridgeImpl$hackMessage$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                        PigeonLogger.ee("hackMessage", e);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.conv.init.IMProxyBridgeImpl$onNewMsgNotify$1", f = "IMProxyBridgeImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ecom.pigeon.conv.init.IMProxyBridgeImpl$onNewMsgNotify$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2430151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IMProxyMessageBody $msgBody;
        public final /* synthetic */ int $msgType;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430151(int i, IMProxyMessageBody iMProxyMessageBody, Continuation<? super C2430151> continuation) {
            super(2, continuation);
            this.$msgType = i;
            this.$msgBody = iMProxyMessageBody;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IMProxyBridgeImpl.this.new C2430151(this.$msgType, this.$msgBody, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String pigeonId;
            UserLoginResult userInfo;
            String str;
            UserLoginResult userInfo2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PigeonSessionInfo pigeonSessionInfoInvoke = IMProxyBridgeImpl.this.LJFF.invoke();
                String str2 = "";
                if (pigeonSessionInfoInvoke == null || (userInfo2 = pigeonSessionInfoInvoke.getUserInfo()) == null || (pigeonId = userInfo2.getPigeonId()) == null) {
                    pigeonId = "";
                }
                PigeonSessionInfo pigeonSessionInfoInvoke2 = IMProxyBridgeImpl.this.LJFF.invoke();
                if (pigeonSessionInfoInvoke2 != null && (userInfo = pigeonSessionInfoInvoke2.getUserInfo()) != null && (str = userInfo.LIZIZ) != null) {
                    str2 = str;
                }
                int i = this.$msgType;
                if (1 <= i && i < 50000) {
                    try {
                        C1100680edj c1100680edj = new C1100680edj(IMProxyBridgeImpl.this.LIZIZ, "im_sdk_get_message_before_process");
                        c1100680edj.LJFF(this.$msgBody, pigeonId, 0);
                        c1100680edj.LIZJ();
                        IMProxyBridgeImpl iMProxyBridgeImpl = IMProxyBridgeImpl.this;
                        InterfaceC1100100ecn interfaceC1100100ecn = iMProxyBridgeImpl.LIZIZ;
                        iMProxyBridgeImpl.LIZJ.LIZIZ();
                        C1100670edi c1100670edi = new C1100670edi(interfaceC1100100ecn, 1011010290004L);
                        c1100670edi.LJ(pigeonId, str2, IMProxyBridgeImpl.this.LIZJ.LJIIJ, this.$msgBody, 0);
                        c1100670edi.LIZJ();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.conv.ini.IMProxyBridgeImpl$onNewMsgNotify$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                        PigeonLogger.ee("onNewMsgNotify", e);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final void onIMInitResult(int i, int i2) {
        this.LIZLLL.onIMInitResult(i, i2);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final void onPullMsg(int i, int i2) {
        this.LIZLLL.onPullMsg(i, i2);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final void hackMessage(IMProxyMessageBody msgBody, int i) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        Integer numMessage_type = msgBody.message_type();
        if (numMessage_type != null) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(numMessage_type.intValue(), msgBody, i, null), 3, null);
        }
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final void sendHttp(IMProxyHttpRequest request, final IMProxyHttpCallback callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        PigeonHttpRequest.Builder builder = new PigeonHttpRequest.Builder();
        builder.setBody(request.getData());
        builder.setMethod("POST");
        builder.setContentType(request.getMediaType());
        builder.setUrl(request.getUrl());
        builder.addHeader("Accept", request.getMediaType());
        PigeonHttpRequest pigeonHttpRequestBuild = builder.build();
        if (this.LIZ.getOption().getHttpContentType() == 0) {
            pigeonHttpRequestBuild.getExtra().put("BYTE_REQUEST", ProfileManager.VERSION);
        }
        this.LIZIZ.Hi1().onHttpRequest(pigeonHttpRequestBuild, new IPigeonHttpCallback() { // from class: com.ss.android.ecom.pigeon.conv.init.IMProxyBridgeImpl.sendHttp.1
            @Override // com.ss.android.ecom.pigeon.depend.http.IPigeonHttpCallback
            public final void onSuccess(PigeonHttpResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                ALambdaS299S0300000_25 aLambdaS299S0300000_25 = new ALambdaS299S0300000_25(callback, this, response, 4);
                if (ThreadUtils.LIZ()) {
                    this.LIZJ.getClass();
                }
                aLambdaS299S0300000_25.invoke();
            }

            @Override // com.ss.android.ecom.pigeon.depend.http.IPigeonHttpCallback
            public final void onFail(int i, String traceCode, Exception e) {
                Intrinsics.checkNotNullParameter(traceCode, "traceCode");
                Intrinsics.checkNotNullParameter(e, "e");
                callback.onFailure(e, "", traceCode, i);
            }
        });
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge
    public final void send(int i, long j, String str, byte[] bArr) {
        String str2;
        byte[] bArr2 = bArr;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("cmd", String.valueOf(i)));
        arrayList.add(new Pair("seq_id", String.valueOf(j)));
        IPigeonFrontierDepend iPigeonFrontierDependDZ0 = this.LIZIZ.dZ0();
        Context appContext = this.LIZIZ.getAppContext();
        String str3 = "";
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        PigeonOptions pigeonOptions = this.LIZJ;
        int i2 = pigeonOptions.LIZ;
        int i3 = pigeonOptions.LIZIZ;
        if (str != null) {
            str3 = str;
        }
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        iPigeonFrontierDependDZ0.sendFrontierMessage(appContext, str2, i2, i3, str3, bArr2, j, arrayList);
    }

    public IMProxyBridgeImpl(IMProxyClient proxyClient, InterfaceC1100100ecn depContext, PigeonOptions pigeonOptions, AbsPigeonBridge pigeonBridge, ConvDomainService toeknCache, Function0 sessionInfoGetter) {
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(depContext, "depContext");
        Intrinsics.checkNotNullParameter(pigeonOptions, "pigeonOptions");
        Intrinsics.checkNotNullParameter(pigeonBridge, "pigeonBridge");
        Intrinsics.checkNotNullParameter(toeknCache, "toeknCache");
        Intrinsics.checkNotNullParameter(sessionInfoGetter, "sessionInfoGetter");
        this.LIZ = proxyClient;
        this.LIZIZ = depContext;
        this.LIZJ = pigeonOptions;
        this.LIZLLL = pigeonBridge;
        this.LJ = toeknCache;
        this.LJFF = sessionInfoGetter;
    }
}

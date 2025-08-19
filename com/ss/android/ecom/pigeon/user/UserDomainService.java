package com.ss.android.ecom.pigeon.user;

import X.C1099510ebq;
import X.C1099560ebv;
import X.C1099620ec1;
import X.C1099670ec6;
import X.C1099700ec9;
import X.InterfaceC1099390ebe;
import X.InterfaceC1099520ebr;
import X.InterfaceC1100100ecn;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.http.BizResponse;
import com.ss.android.ecom.pigeon.base.http.BizResponseRequestSender;
import com.ss.android.ecom.pigeon.base.http.PigeonSyncToAsyncAdapter;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonSessionInfo;
import com.ss.android.ecom.pigeon.base.utils.GsonUtils;
import com.ss.android.ecom.pigeon.base.utils.PigeonUtils;
import com.ss.android.ecom.pigeon.depend.frontier.FrontierMessage;
import com.ss.android.ecom.pigeon.depend.http.dto.PigeonHttpRequest;
import com.ss.android.ecom.pigeon.depend.http.typedoutput.MultipartTypedOutput;
import com.ss.android.ecom.pigeon.depend.http.typedoutput.TypedFile;
import com.ss.android.ecom.pigeon.user.dto.CustomerServiceInfo;
import com.ss.android.ecom.pigeon.user.dto.DarenInfo;
import com.ss.android.ecom.pigeon.user.dto.K3SRequest;
import com.ss.android.ecom.pigeon.user.dto.PigeonParticipatorInfo;
import com.ss.android.ecom.pigeon.user.dto.QueryBatchParticipatorInfoRequestParams;
import com.ss.android.ecom.pigeon.user.dto.ShopInfo;
import com.ss.android.ecom.pigeon.user.dto.UploadToken;
import com.ss.android.ecom.pigeon.user.dto.UserInfo;
import com.ss.android.ecom.pigeon.user.dto.UserLoginResult;
import com.ss.android.ecom.pigeon.user.http.UserApiCenter;
import com.ss.android.ecom.pigeon.user.http.response.K3SResponse;
import com.ss.android.ecom.pigeon.user.http.response.UploadImageResponse;
import com.ss.android.ecom.pigeon.user.repo.PlayTokenResponse;
import com.ss.android.ecom.pigeon.user.repo.STS2TokenResponse;
import com.ss.android.ecom.pigeon.user.repo.UserInfoRepository;
import com.ss.android.ecom.pigeon.user.repo.VideoSTSTokenResponse;
import com.ss.android.ecom.pigeon.user.repo.VideoTokenResponse;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class UserDomainService {
    public final InterfaceC1100100ecn LIZ;
    public final PigeonOptions LIZIZ;
    public final Function0<PigeonSessionInfo> LIZJ;
    public final UserApiCenter LIZLLL;
    public final List<InterfaceC1099520ebr<C1099560ebv>> LJ;
    public final ReentrantReadWriteLock LJFF;
    public final Lazy LJI;
    public final C1099510ebq<UploadToken> LJII;
    public final UserInfoRepository userInfoRepository;

    public void invalidateCache() {
        this.userInfoRepository.LIZ();
    }

    @DebugMetadata(c = "com.ss.android.ecom.pigeon.user.UserDomainService$queryUserInfo$1", f = "UserDomainService.kt", i = {}, l = {235}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ecom.pigeon.user.UserDomainService$queryUserInfo$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super C1099700ec9<UserInfo>>, Object> {
        public final /* synthetic */ String $pigeonBizType;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$pigeonBizType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return UserDomainService.this.new AnonymousClass1(this.$pigeonBizType, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super C1099700ec9<UserInfo>> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                UserApiCenter userApiCenter = UserDomainService.this.LIZLLL;
                String str = this.$pigeonBizType;
                this.label = 1;
                obj = userApiCenter.LJIIJ(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    public final void LIZIZ(FrontierMessage frontierMessage) {
        byte[] payload = frontierMessage.getPayload();
        if (payload == null) {
            return;
        }
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        String str = new String(payload, UTF_8);
        JSONObject jSONObject = new JSONObject(str);
        int iOptInt = jSONObject.optInt("new_status", -1);
        final String pigeonBizType = JSONObjectProtectorUtils.getString(jSONObject, "pigeon_biz_type");
        PigeonLogger.ii("OnlineStatusObserver#onReceive", str);
        if (pigeonBizType != null && !StringsKt__StringsKt.isBlank(pigeonBizType)) {
            if (iOptInt >= 0) {
                ReentrantReadWriteLock.ReadLock lock = this.LJFF.readLock();
                lock.lock();
                try {
                    Iterator it = ((ArrayList) this.LJ).iterator();
                    while (it.hasNext()) {
                        InterfaceC1099520ebr interfaceC1099520ebr = (InterfaceC1099520ebr) it.next();
                        Intrinsics.checkNotNullExpressionValue(pigeonBizType, "pigeonBizType");
                        new Object(pigeonBizType) { // from class: X.0ebv
                            {
                                Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
                            }
                        };
                        interfaceC1099520ebr.LIZ();
                    }
                    return;
                } finally {
                    lock.unlock();
                }
            }
            return;
        }
        PigeonLogger.ee("mOnlineStatusObserver#OnReceive", "pigeon_biz_type is null");
    }

    public void getK3SUrlV2(K3SRequest k3SRequest, IOperationCallback<? super K3SResponse> callback) {
        Intrinsics.checkNotNullParameter(k3SRequest, "k3SRequest");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZLLL.LJI(k3SRequest.LIZ, k3SRequest.LIZIZ, k3SRequest.LIZJ, callback);
    }

    public void queryUserInfo(String pigeonBizType, IOperationCallback<? super UserInfo> operation) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(operation, "operation");
        new PigeonSyncToAsyncAdapter(this.LIZ, operation).LIZ(new AnonymousClass1(pigeonBizType, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K3SResponse getK3SUrlSync(String pigeonBizType, String uri) throws InterruptedException {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(uri, "uri");
        final Semaphore semaphore = new Semaphore(0);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        this.LIZLLL.LJI(pigeonBizType, uri, "", new IOperationCallback<K3SResponse>() { // from class: X.0ebo
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(K3SResponse data) {
                Intrinsics.checkNotNullParameter(data, "data");
                objectRef.element = data;
                semaphore.release();
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                PigeonLogger.ee("UserDomainService#getK3SUrlSync", error.toString());
                semaphore.release();
            }
        });
        semaphore.acquire();
        return (K3SResponse) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayTokenResponse getPlayerTokenSync(String pigeonBizType, String videoId) throws InterruptedException {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        final Semaphore semaphore = new Semaphore(0);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        this.LIZLLL.LJIIIIZZ(pigeonBizType, videoId, new IOperationCallback<PlayTokenResponse>() { // from class: X.0ebp
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(PlayTokenResponse data) {
                Intrinsics.checkNotNullParameter(data, "data");
                objectRef.element = data;
                semaphore.release();
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                PigeonLogger.ee("UserDomainService#getPlayerTokenSync", error.toString());
                semaphore.release();
            }
        });
        semaphore.acquire();
        return (PlayTokenResponse) objectRef.element;
    }

    public void getSTS2Token(String pigeonBizType, final IOperationCallback<? super STS2TokenResponse> callback) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        UserApiCenter userApiCenter = this.LIZLLL;
        userApiCenter.getClass();
        userApiCenter.LIZIZ(userApiCenter.LIZLLL.LJIILJJIL(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType)), new IOperationCallback<BizResponse>() { // from class: X.0ec4
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.LIZ() == null) {
                    IOperationCallback<STS2TokenResponse> iOperationCallback = callback;
                    PigeonError.Companion.getClass();
                    iOperationCallback.onFail(PigeonError.Companion.LIZ(data, ""));
                    return;
                }
                IOperationCallback<STS2TokenResponse> iOperationCallback2 = callback;
                C1099660ec5 c1099660ec5 = STS2TokenResponse.Companion;
                JSONObject jSONObjectLIZ = data.LIZ();
                c1099660ec5.getClass();
                STS2TokenResponse sTS2TokenResponse = new STS2TokenResponse();
                if (jSONObjectLIZ != null) {
                    sTS2TokenResponse.setAccessKeyID(jSONObjectLIZ.optString("accessKeyId"));
                    sTS2TokenResponse.setSecretAccessKey(jSONObjectLIZ.optString("secretAccessKey"));
                    sTS2TokenResponse.setSessionToken(jSONObjectLIZ.optString("sessionToken"));
                    sTS2TokenResponse.setServiceId(jSONObjectLIZ.optString("serviceId"));
                }
                iOperationCallback2.onSuccess(sTS2TokenResponse);
            }
        });
    }

    public void getVideoUploadToken(String pigeonBizType, final IOperationCallback<? super VideoSTSTokenResponse> callback) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        UserApiCenter userApiCenter = this.LIZLLL;
        userApiCenter.getClass();
        userApiCenter.LIZIZ(userApiCenter.LIZLLL.LJIIIZ(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType)), new IOperationCallback<BizResponse>() { // from class: X.0eeL
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.LIZ() == null) {
                    IOperationCallback<VideoSTSTokenResponse> iOperationCallback = callback;
                    PigeonError.Companion.getClass();
                    iOperationCallback.onFail(PigeonError.Companion.LIZ(data, ""));
                    return;
                }
                IOperationCallback<VideoSTSTokenResponse> iOperationCallback2 = callback;
                JSONObject jSONObjectLIZ = data.LIZ();
                VideoSTSTokenResponse videoSTSTokenResponse = new VideoSTSTokenResponse();
                if (jSONObjectLIZ != null) {
                    JSONObject jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("token");
                    VideoTokenResponse videoTokenResponse = new VideoTokenResponse();
                    if (jSONObjectOptJSONObject != null) {
                        videoTokenResponse.setSecretKey(jSONObjectOptJSONObject.optString("secret_access_key"));
                        videoTokenResponse.setSessionToken(jSONObjectOptJSONObject.optString("session_token"));
                        videoTokenResponse.setAccessKeyId(jSONObjectOptJSONObject.optString("access_key_id"));
                        videoTokenResponse.setSpaceName(jSONObjectOptJSONObject.optString("space_name"));
                    }
                    videoSTSTokenResponse.setToken(videoTokenResponse);
                    videoSTSTokenResponse.setAccessKey(jSONObjectLIZ.optString("access_key"));
                }
                iOperationCallback2.onSuccess(videoSTSTokenResponse);
            }
        });
    }

    public void videoTransCode(String pigeonBizType, String videoId) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        UserApiCenter userApiCenter = this.LIZLLL;
        userApiCenter.getClass();
        userApiCenter.LIZIZ(userApiCenter.LIZLLL.LJIIIIZZ(), MapsKt__MapsKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType), TuplesKt.to("video_id", videoId)), new IOperationCallback<BizResponse>() { // from class: X.0ebD
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r7, kotlin.coroutines.Continuation<? super X.C1099700ec9<com.ss.android.ecom.pigeon.user.dto.UserLoginResult>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ecom.pigeon.user.UserDomainService$getCurrUserInfo$1
            if (r0 == 0) goto L55
            r5 = r8
            com.ss.android.ecom.pigeon.user.UserDomainService$getCurrUserInfo$1 r5 = (com.ss.android.ecom.pigeon.user.UserDomainService$getCurrUserInfo$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L55
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 2
            r1 = 1
            if (r0 == 0) goto L34
            if (r0 == r1) goto L63
            if (r0 != r2) goto L5b
            kotlin.ResultKt.throwOnFailure(r4)
        L25:
            X.0ec9 r4 = (X.C1099700ec9) r4
            r0 = 250(0xfa, float:3.5E-43)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r0 = kotlin.jvm.internal.AFLambdaS383S0000000_25.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r0 = (kotlin.jvm.internal.AFLambdaS383S0000000_25) r0
            X.0ec9 r0 = r4.LIZ(r0)
            return r0
        L34:
            kotlin.ResultKt.throwOnFailure(r4)
            X.0ecn r0 = r6.LIZ
            boolean r0 = r0.isForCMode()
            if (r0 == 0) goto L4a
            com.ss.android.ecom.pigeon.user.http.UserApiCenter r0 = r6.LIZLLL
            r5.label = r1
            java.lang.Object r4 = r0.LJIIIZ(r7, r5)
            if (r4 != r3) goto L66
            return r3
        L4a:
            com.ss.android.ecom.pigeon.user.http.UserApiCenter r0 = r6.LIZLLL
            r5.label = r2
            java.lang.Object r4 = r0.LJII(r7, r5)
            if (r4 != r3) goto L25
            return r3
        L55:
            com.ss.android.ecom.pigeon.user.UserDomainService$getCurrUserInfo$1 r5 = new com.ss.android.ecom.pigeon.user.UserDomainService$getCurrUserInfo$1
            r5.<init>(r6, r8)
            goto L12
        L5b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L63:
            kotlin.ResultKt.throwOnFailure(r4)
        L66:
            X.0ec9 r4 = (X.C1099700ec9) r4
            r0 = 249(0xf9, float:3.49E-43)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r0 = kotlin.jvm.internal.AFLambdaS383S0000000_25.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS383S0000000_25 r0 = (kotlin.jvm.internal.AFLambdaS383S0000000_25) r0
            X.0ec9 r0 = r4.LIZ(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.user.UserDomainService.LIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [X.0ebn] */
    public void getImageToken(String pigeonBizType, final IOperationCallback<? super UploadToken> callback) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1099510ebq<UploadToken> c1099510ebq = this.LJII;
        if (c1099510ebq.LIZIZ - SystemClock.elapsedRealtime() < 1000) {
            c1099510ebq.LIZ = null;
            c1099510ebq.LIZIZ = 0L;
        }
        UploadToken uploadToken = c1099510ebq.LIZ;
        if (uploadToken != null) {
            callback.onSuccess(uploadToken);
            return;
        }
        UserApiCenter userApiCenter = this.LIZLLL;
        final ?? r3 = new IOperationCallback<UploadToken>() { // from class: X.0ebn
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v1, types: [E, com.ss.android.ecom.pigeon.user.dto.UploadToken, java.lang.Object] */
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(UploadToken uploadToken2) {
                long jLongValue;
                Long longOrNull;
                Long longOrNull2;
                UploadToken data = uploadToken2;
                Intrinsics.checkNotNullParameter(data, "data");
                C1099510ebq<UploadToken> c1099510ebq2 = this.LIZ.LJII;
                String expireTime = data.getExpireTime();
                long jLongValue2 = 0;
                if (expireTime != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(expireTime)) != null) {
                    jLongValue = longOrNull2.longValue();
                } else {
                    jLongValue = 0;
                }
                String currentTime = data.getCurrentTime();
                if (currentTime != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(currentTime)) != null) {
                    jLongValue2 = longOrNull.longValue();
                }
                c1099510ebq2.LIZ = data;
                c1099510ebq2.LIZIZ = SystemClock.elapsedRealtime() + (jLongValue - jLongValue2);
                callback.onSuccess(data);
            }
        };
        userApiCenter.getClass();
        userApiCenter.LIZIZ(userApiCenter.LIZLLL.LJIIL(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType)), new IOperationCallback<BizResponse>() { // from class: X.0ebs
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                r3.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                String strOptString;
                String strOptString2;
                String strOptString3;
                String strOptString4;
                String strOptString5;
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.LIZ() == null) {
                    IOperationCallback<UploadToken> iOperationCallback = r3;
                    PigeonError.Companion.getClass();
                    iOperationCallback.onFail(PigeonError.Companion.LIZ(data, ""));
                    return;
                }
                IOperationCallback<UploadToken> iOperationCallback2 = r3;
                JSONObject jSONObjectLIZ = data.LIZ();
                String strOptString6 = null;
                if (jSONObjectLIZ != null) {
                    strOptString = jSONObjectLIZ.optString("sessionToken");
                } else {
                    strOptString = null;
                }
                JSONObject jSONObjectLIZ2 = data.LIZ();
                if (jSONObjectLIZ2 != null) {
                    strOptString2 = jSONObjectLIZ2.optString("accessKeyId");
                } else {
                    strOptString2 = null;
                }
                JSONObject jSONObjectLIZ3 = data.LIZ();
                if (jSONObjectLIZ3 != null) {
                    strOptString3 = jSONObjectLIZ3.optString("secretAccessKey");
                } else {
                    strOptString3 = null;
                }
                JSONObject jSONObjectLIZ4 = data.LIZ();
                if (jSONObjectLIZ4 != null) {
                    strOptString4 = jSONObjectLIZ4.optString("currentTime");
                } else {
                    strOptString4 = null;
                }
                JSONObject jSONObjectLIZ5 = data.LIZ();
                if (jSONObjectLIZ5 != null) {
                    strOptString5 = jSONObjectLIZ5.optString("expiredTime");
                } else {
                    strOptString5 = null;
                }
                JSONObject jSONObjectLIZ6 = data.LIZ();
                if (jSONObjectLIZ6 != null) {
                    strOptString6 = jSONObjectLIZ6.optString("serviceId");
                }
                iOperationCallback2.onSuccess(new UploadToken(strOptString, strOptString2, strOptString3, strOptString4, strOptString5, strOptString6));
            }
        });
    }

    public void queryBatchParticipatorInfo(QueryBatchParticipatorInfoRequestParams requestParams, final IOperationCallback<? super List<PigeonParticipatorInfo>> callback) throws JSONException {
        final long jLongValue;
        UserLoginResult userInfo;
        String pigeonId;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        UserApiCenter userApiCenter = this.LIZLLL;
        PigeonSessionInfo pigeonSessionInfoInvoke = this.LIZJ.invoke();
        if (pigeonSessionInfoInvoke != null && (userInfo = pigeonSessionInfoInvoke.getUserInfo()) != null && (pigeonId = userInfo.getPigeonId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(pigeonId)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        userApiCenter.getClass();
        JSONArray jSONArray = new JSONArray();
        List<String> list = requestParams.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Object obj : list) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pigeonId", obj);
            arrayList.add(jSONObject);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("PigeonBizType", Integer.parseInt(requestParams.LIZ));
        jSONObject2.put("params", jSONArray);
        if (!requestParams.LIZJ.isEmpty()) {
            jSONObject2.put("extend", C1099670ec6.LIZLLL(requestParams.LIZJ));
        }
        userApiCenter.LJFF(userApiCenter.LIZLLL.LJIILIIL(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", requestParams.LIZ)), jSONObject2, new IOperationCallback<BizResponse>() { // from class: X.0ebc
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                long jLongValue2;
                boolean z;
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                JSONArray jSONArrayLIZIZ = data.LIZIZ();
                if (jSONArrayLIZIZ == null) {
                    IOperationCallback<List<PigeonParticipatorInfo>> iOperationCallback = callback;
                    PigeonError.Companion.getClass();
                    iOperationCallback.onFail(PigeonError.Companion.LIZ(data, ""));
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                int length = jSONArrayLIZIZ.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayLIZIZ.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        String itemUid = jSONObjectOptJSONObject.optString("pigeonId");
                        long j = jLongValue;
                        Intrinsics.checkNotNullExpressionValue(itemUid, "itemUid");
                        Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(itemUid);
                        if (longOrNull2 != null) {
                            jLongValue2 = longOrNull2.longValue();
                        } else {
                            jLongValue2 = 0;
                        }
                        if (j == jLongValue2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList2.add(C946750adS.LIZ(jSONObjectOptJSONObject, z));
                    }
                }
                callback.onSuccess(arrayList2);
            }
        });
    }

    public void getPlayerToken(String pigeonBizType, String videoId, IOperationCallback<? super PlayTokenResponse> callback) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZLLL.LJIIIIZZ(pigeonBizType, videoId, callback);
    }

    public void queryShopInfo(final String pigeonBizType, final Map<String, ? extends List<String>> extendMap, final IOperationCallback<? super Map<String, ShopInfo>> callback) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(extendMap, "extendMap");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final UserInfoRepository userInfoRepository = this.userInfoRepository;
        userInfoRepository.getClass();
        userInfoRepository.LIZLLL(pigeonBizType, extendMap, true, new IOperationCallback<Map<String, ShopInfo>>() { // from class: X.0eb7
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(Map<String, ShopInfo> map) throws JSONException {
                final Map<String, ShopInfo> data = map;
                Intrinsics.checkNotNullParameter(data, "data");
                Map<String, List<String>> map2 = extendMap;
                ArrayList arrayList = new ArrayList(map2.size());
                for (Map.Entry<String, List<String>> entry : map2.entrySet()) {
                    List<String> value = entry.getValue();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : value) {
                        if (!data.containsKey(obj)) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList.add(TuplesKt.to(entry.getKey(), arrayList2));
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!((Collection) ((Pair) next).getSecond()).isEmpty()) {
                        arrayList3.add(next);
                    }
                }
                final Map map3 = MapsKt__MapsKt.toMap(arrayList3);
                if (map3.isEmpty()) {
                    callback.onSuccess(data);
                    return;
                }
                List<String> list = CollectionsKt___CollectionsKt.toList(map3.keySet());
                Collection collectionValues = map3.values();
                StringBuilder sb = new StringBuilder();
                Iterator it2 = collectionValues.iterator();
                while (it2.hasNext()) {
                    Iterator it3 = ((List) it2.next()).iterator();
                    while (it3.hasNext()) {
                        sb.append((String) it3.next());
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("con_group_id_list", StringsKt___StringsKt.dropLast(sb, 1).toString()));
                final UserInfoRepository userInfoRepository2 = userInfoRepository;
                UserApiCenter userApiCenter = userInfoRepository2.d;
                final String str = pigeonBizType;
                final IOperationCallback<Map<String, ShopInfo>> iOperationCallback = callback;
                userApiCenter.LJIIJJI(str, list, mapMapOf, new IOperationCallback<JSONArray>() { // from class: X.0eb4
                    @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                    public final void onFail(PigeonError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        iOperationCallback.onFail(error);
                    }

                    @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
                    public final void onSuccess(JSONArray jSONArray) {
                        Iterator<String> itKeys;
                        JSONArray data2 = jSONArray;
                        Intrinsics.checkNotNullParameter(data2, "data");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Iterator<T> it4 = map3.entrySet().iterator();
                        while (it4.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it4.next();
                            Iterator it5 = ((Iterable) entry2.getValue()).iterator();
                            while (it5.hasNext()) {
                                linkedHashMap.put(it5.next(), entry2.getKey());
                            }
                        }
                        ArrayList arrayList4 = new ArrayList();
                        int length = data2.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObjectOptJSONObject = data2.optJSONObject(i);
                            if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                                UserInfoRepository userInfoRepository3 = userInfoRepository2;
                                Map<String, ShopInfo> map4 = data;
                                String str2 = str;
                                while (itKeys.hasNext()) {
                                    String key = itKeys.next();
                                    Intrinsics.checkNotNullExpressionValue(key, "key");
                                    String str3 = (String) linkedHashMap.get(key);
                                    String str4 = "";
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    userInfoRepository3.getClass();
                                    ShopInfo shopInfoLIZIZ = UserInfoRepository.LIZIZ(key, str3, jSONObjectOptJSONObject);
                                    map4.put(key, shopInfoLIZIZ);
                                    String str5 = (String) linkedHashMap.get(key);
                                    if (str5 != null) {
                                        str4 = str5;
                                    }
                                    arrayList4.add(new Pair(UserInfoRepository.LIZJ(str2, str4, key), shopInfoLIZIZ));
                                }
                            }
                        }
                        userInfoRepository2.LJ(arrayList4);
                        iOperationCallback.onSuccess(data);
                    }
                });
            }
        });
    }

    public void getImageUrlByUri(String pigeonBizType, String uri, final IOperationCallback<? super String> callback) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(callback, "callback");
        UserApiCenter userApiCenter = this.LIZLLL;
        userApiCenter.getClass();
        userApiCenter.LIZIZ(userApiCenter.LIZLLL.LIZIZ(), MapsKt__MapsKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType), TuplesKt.to("uri", uri)), new IOperationCallback<BizResponse>() { // from class: X.0ebb
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                String strOptString;
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                String str = "";
                if (data.LIZ() == null) {
                    IOperationCallback<String> iOperationCallback = callback;
                    PigeonError.Companion.getClass();
                    iOperationCallback.onFail(PigeonError.Companion.LIZ(data, ""));
                } else {
                    IOperationCallback<String> iOperationCallback2 = callback;
                    JSONObject jSONObjectLIZ = data.LIZ();
                    if (jSONObjectLIZ != null && (strOptString = jSONObjectLIZ.optString("k3sUrl")) != null) {
                        str = strOptString;
                    }
                    iOperationCallback2.onSuccess(str);
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0ebk] */
    public UserDomainService(InterfaceC1100100ecn dep, PigeonOptions pigeonOptions, Function0<PigeonSessionInfo> sessionInfoGetter) {
        Intrinsics.checkNotNullParameter(dep, "dep");
        Intrinsics.checkNotNullParameter(pigeonOptions, "pigeonOptions");
        Intrinsics.checkNotNullParameter(sessionInfoGetter, "sessionInfoGetter");
        this.LIZ = dep;
        this.LIZIZ = pigeonOptions;
        this.LIZJ = sessionInfoGetter;
        String str = pigeonOptions.LJI;
        final String str2 = pigeonOptions.LJII;
        UserApiCenter userApiCenter = new UserApiCenter(str, new InterfaceC1099390ebe(str2) { // from class: X.0ebk
            public final String LIZ;
            public final String LIZIZ;
            public final String LIZJ;

            @Override // X.InterfaceC1099390ebe
            public final String LIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ);
                sb.append("/batch_get_shop_info");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1099390ebe
            public final String LIZIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append("/get_url_for_uri");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1099390ebe
            public final String LIZJ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ);
                sb.append("/get_user_info");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1099390ebe
            public final String LIZLLL() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ);
                sb.append("/batch_get_service_entity_info");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1099390ebe
            public final String LJ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ);
                sb.append("/get_pigeon_id_by_cs");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1099390ebe
            public final String LJFF() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ);
                sb.append("/batch_get_cs_info");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1099390ebe
            public final String LJI() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ);
                sb.append("/get_pigeon_uid");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1099390ebe
            public final String LJII() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZJ);
                sb.append("/get_current_participator");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1099390ebe
            public final String LJIIIIZZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append("/media/trans_code");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1099390ebe
            public final String LJIIIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append("/media/get_sts_to_upload_token");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1099390ebe
            public final String LJIIJ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append("/media/get_play_token");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1099390ebe
            public final String LJIIJJI() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append("/media/get_url_for_uri");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1099390ebe
            public final String LJIIL() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append("/get_sts2_auth");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1099390ebe
            public final String LJIILIIL() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZJ);
                sb.append("/batch_get_participators");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1099390ebe
            public final String LJIILJJIL() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append("/media/get_sts_to_token");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1099390ebe
            public final String LJIILL() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append("/media/put_video");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1099390ebe
            public final String LJIILLIIL() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append("/media/upload_img");
                return StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1099390ebe
            public final String LJIIZILJ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ);
                sb.append("/get_service_entity_info");
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(str2, "pathPrefix");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("/chat/api/");
                sb.append(str2);
                this.LIZ = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("/chat/api/");
                sb2.append(str2);
                sb2.append("/user");
                this.LIZIZ = StringBuilderCache.release(sb2);
                this.LIZJ = "/chat/api/groupchat/user";
            }
        }, dep);
        this.LIZLLL = userApiCenter;
        File dir = dep.getAppContext().getDir(pigeonOptions.LJIJJLI, 0);
        Intrinsics.checkNotNullExpressionValue(dir, "dep.getAppContext().getD…ODE_PRIVATE\n            )");
        this.userInfoRepository = new UserInfoRepository(dir, dep, pigeonOptions.LJIL, pigeonOptions.LJJ, userApiCenter);
        this.LJ = new ArrayList();
        this.LJFF = new ReentrantReadWriteLock();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 116));
        this.LJII = new C1099510ebq<>();
    }

    public void putVideo(String pigeonBizType, String videoId, String receiverId) throws JSONException {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(receiverId, "receiverId");
        UserApiCenter userApiCenter = this.LIZLLL;
        userApiCenter.getClass();
        String strLJIILL = userApiCenter.LIZLLL.LJIILL();
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType), TuplesKt.to("video_id", videoId));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("video_id", videoId);
        jSONObject.put("receiver_id", receiverId);
        userApiCenter.LJFF(strLJIILL, mapMapOf, jSONObject, new IOperationCallback<BizResponse>() { // from class: X.0ebC
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }
        });
    }

    public void queryCurrentParticipatorInfo(String pigeonBizType, Map<String, String> extend, final IOperationCallback<? super PigeonParticipatorInfo> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(extend, "extend");
        Intrinsics.checkNotNullParameter(callback, "callback");
        UserApiCenter userApiCenter = this.LIZLLL;
        userApiCenter.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("PigeonBizType", Integer.parseInt(pigeonBizType));
        if (!extend.isEmpty()) {
            jSONObject.put("extend", C1099670ec6.LIZLLL(extend));
        }
        userApiCenter.LJFF(userApiCenter.LIZLLL.LJII(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType)), jSONObject, new IOperationCallback<BizResponse>() { // from class: X.0ebd
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                JSONObject jSONObjectLIZ = data.LIZ();
                if (jSONObjectLIZ == null) {
                    IOperationCallback<PigeonParticipatorInfo> iOperationCallback = callback;
                    PigeonError.Companion.getClass();
                    iOperationCallback.onFail(PigeonError.Companion.LIZ(data, ""));
                    return;
                }
                callback.onSuccess(C946750adS.LIZ(jSONObjectLIZ, true));
            }
        });
    }

    public void uploadImage(String pigeonBizType, String fileName, final IOperationCallback<? super List<UploadImageResponse>> callback) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        UserApiCenter userApiCenter = this.LIZLLL;
        userApiCenter.getClass();
        String path = userApiCenter.LIZLLL.LJIILLIIL();
        Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType));
        Map fileParams = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("images[]", fileName));
        IOperationCallback<BizResponse> iOperationCallback = new IOperationCallback<BizResponse>() { // from class: X.0ebw
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.LIZIZ() == null) {
                    IOperationCallback<List<UploadImageResponse>> iOperationCallback2 = callback;
                    PigeonError.Companion.getClass();
                    iOperationCallback2.onFail(PigeonError.Companion.LIZ(data, ""));
                    return;
                }
                JSONArray jSONArrayLIZIZ = data.LIZIZ();
                if (jSONArrayLIZIZ == null) {
                    return;
                }
                IOperationCallback<List<UploadImageResponse>> iOperationCallback3 = callback;
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayLIZIZ.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayLIZIZ.optJSONObject(i);
                    UploadImageResponse uploadImageResponse = new UploadImageResponse();
                    if (jSONObjectOptJSONObject != null) {
                        jSONObjectOptJSONObject.optString("key");
                        jSONObjectOptJSONObject.optString("url");
                        uploadImageResponse.LIZ = jSONObjectOptJSONObject.optString("uri");
                        uploadImageResponse.LIZIZ = Integer.valueOf(jSONObjectOptJSONObject.optInt("width"));
                        uploadImageResponse.LIZJ = Integer.valueOf(jSONObjectOptJSONObject.optInt("height"));
                    }
                    arrayList.add(uploadImageResponse);
                }
                iOperationCallback3.onSuccess(arrayList);
            }
        };
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fileParams, "fileParams");
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        for (Map.Entry entry : fileParams.entrySet()) {
            multipartTypedOutput.addPart((String) entry.getKey(), new TypedFile("image/*", new File((String) entry.getValue())));
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            multipartTypedOutput.writeTo(byteArrayOutputStream);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.ba.ht.PigeonBaseAPICenter", "postImageFile", "java/io/IOException", ProfileManager.VERSION);
            PigeonLogger.ee("PigeonBaseAPICenter#postImageFile", e.toString());
        }
        String strLIZ = userApiCenter.LIZ(path, mapMapOf);
        PigeonHttpRequest.Builder builder = new PigeonHttpRequest.Builder();
        builder.setMethod("POST");
        builder.setUrl(strLIZ);
        String strMimeType = multipartTypedOutput.mimeType();
        Intrinsics.checkNotNullExpressionValue(strMimeType, "multipartTypedOutput.mimeType()");
        builder.setContentType(strMimeType);
        builder.setBody(byteArrayOutputStream.toByteArray());
        ((BizResponseRequestSender) userApiCenter.LIZJ.getValue()).LIZIZ(path, builder.build(), iOperationCallback);
    }

    public void queryCustomerServiceInfoBatch(String pigeonBizType, String pigeonShopId, List<String> pigeonCidList, final IOperationCallback<? super List<CustomerServiceInfo>> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(pigeonShopId, "pigeonShopId");
        Intrinsics.checkNotNullParameter(pigeonCidList, "pigeonCidList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        UserApiCenter userApiCenter = this.LIZLLL;
        userApiCenter.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pigeonShopId", pigeonShopId);
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = pigeonCidList.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("pigeonCidList", jSONArray);
        userApiCenter.LJFF(userApiCenter.LIZLLL.LJFF(), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType)), jSONObject, new IOperationCallback<BizResponse>() { // from class: X.0ebY
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                JSONArray jSONArrayLIZIZ = data.LIZIZ();
                if (jSONArrayLIZIZ != null) {
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArrayLIZIZ.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayLIZIZ.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "obj.toString()");
                            Object objFromJson = GsonProtectorUtils.fromJson((Gson) GsonUtils.LIZ.getValue(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, (Class<Object>) CustomerServiceInfo.class);
                            Intrinsics.checkNotNullExpressionValue(objFromJson, "GsonUtils.gson.fromJson<…                        )");
                            arrayList.add(objFromJson);
                        }
                    }
                    callback.onSuccess(arrayList);
                    return;
                }
                IOperationCallback<List<CustomerServiceInfo>> iOperationCallback = callback;
                PigeonError.Companion.getClass();
                iOperationCallback.onFail(PigeonError.Companion.LIZ(data, ""));
            }
        });
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0ebz] */
    public void queryDarenInfoBatch(String pigeonBizType, List<String> pigeonShopIdList, Map<String, String> extendMap, final IOperationCallback<? super List<DarenInfo>> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(pigeonShopIdList, "pigeonShopIdList");
        Intrinsics.checkNotNullParameter(extendMap, "extendMap");
        Intrinsics.checkNotNullParameter(callback, "callback");
        UserApiCenter userApiCenter = this.LIZLLL;
        final ?? r4 = new IOperationCallback<JSONArray>() { // from class: X.0ebz
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(JSONArray jSONArray) {
                JSONArray data = jSONArray;
                Intrinsics.checkNotNullParameter(data, "data");
                ArrayList arrayList = new ArrayList();
                int length = data.length();
                for (int i = 0; i < length; i++) {
                    JSONObject obj = data.optJSONObject(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "obj");
                    arrayList.add(new DarenInfo(C1099610ec0.LIZ(obj)));
                }
                callback.onSuccess(arrayList);
            }
        };
        userApiCenter.getClass();
        String strLIZLLL = userApiCenter.LIZLLL.LIZLLL();
        Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pigeonServiceEntityIDList", new JSONArray((Collection) pigeonShopIdList));
        JSONObject jSONObject2 = new JSONObject();
        PigeonUtils.INSTANCE.getClass();
        PigeonUtils.LIZJ(extendMap, jSONObject2);
        jSONObject.put("extendJsonData", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        userApiCenter.LJFF(strLIZLLL, mapMapOf, jSONObject, new IOperationCallback<BizResponse>() { // from class: X.0eba
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                r4.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                JSONArray jSONArrayLIZIZ = data.LIZIZ();
                if (jSONArrayLIZIZ != null) {
                    r4.onSuccess(jSONArrayLIZIZ);
                    return;
                }
                IOperationCallback<JSONArray> iOperationCallback = r4;
                PigeonError.Companion.getClass();
                iOperationCallback.onFail(PigeonError.Companion.LIZ(data, "empty data"));
            }
        });
    }

    public void queryShopInfoSimple(String pigeonBizType, String pigeonShopId, List<String> conGroupIdList, JSONObject jSONObject, IOperationCallback<? super List<ShopInfo>> callback) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(pigeonShopId, "pigeonShopId");
        Intrinsics.checkNotNullParameter(conGroupIdList, "conGroupIdList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.userInfoRepository.queryShopInfoSimple(pigeonBizType, pigeonShopId, conGroupIdList, jSONObject, true, callback);
    }

    public void queryShopInfoSimpleNoCache(String pigeonBizType, String pigeonShopId, List<String> conGroupIdList, JSONObject jSONObject, IOperationCallback<? super List<ShopInfo>> callback) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(pigeonShopId, "pigeonShopId");
        Intrinsics.checkNotNullParameter(conGroupIdList, "conGroupIdList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.userInfoRepository.queryShopInfoSimple(pigeonBizType, pigeonShopId, conGroupIdList, jSONObject, false, callback);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0ec2] */
    public void queryDarenInfoByBizId(String pigeonBizType, String bizId, String pigeonServiceEntityId, Map<String, String> extendMap, final IOperationCallback<? super DarenInfo> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(pigeonServiceEntityId, "pigeonServiceEntityId");
        Intrinsics.checkNotNullParameter(extendMap, "extendMap");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ?? r2 = new IOperationCallback<C1099620ec1>() { // from class: X.0ec2
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(C1099620ec1 c1099620ec1) {
                C1099620ec1 data = c1099620ec1;
                Intrinsics.checkNotNullParameter(data, "data");
                callback.onSuccess(new DarenInfo(data));
            }
        };
        UserApiCenter userApiCenter = this.LIZLLL;
        userApiCenter.getClass();
        JSONObject jSONObject = new JSONObject();
        PigeonUtils.INSTANCE.getClass();
        PigeonUtils.LIZJ(extendMap, jSONObject);
        userApiCenter.LIZIZ(userApiCenter.LIZLLL.LJIIZILJ(), MapsKt__MapsKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType), TuplesKt.to("bizServiceEntityID", bizId), TuplesKt.to("pigeonServiceEntityID", pigeonServiceEntityId), TuplesKt.to("extendJsonData", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))), new IOperationCallback<BizResponse>() { // from class: X.0eby
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                r2.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse bizResponse) {
                BizResponse data = bizResponse;
                Intrinsics.checkNotNullParameter(data, "data");
                JSONObject jSONObjectLIZ = data.LIZ();
                if (jSONObjectLIZ == null) {
                    IOperationCallback<C1099620ec1> iOperationCallback = r2;
                    PigeonError.Companion.getClass();
                    iOperationCallback.onFail(PigeonError.Companion.LIZ(data, "empty data"));
                    return;
                }
                r2.onSuccess(C1099610ec0.LIZ(jSONObjectLIZ));
            }
        });
    }
}

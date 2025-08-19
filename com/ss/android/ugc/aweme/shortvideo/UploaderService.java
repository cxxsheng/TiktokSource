package com.ss.android.ugc.aweme.shortvideo;

import X.AbstractRunnableC2333361GFf;
import X.C0G0C;
import X.C1218440hhf;
import X.C1382910lyw;
import X.C1GG2;
import X.CallableC21450918qO;
import X.ExecutorC2333551GFy;
import X.InterfaceC2333341GFd;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.ss.android.ugc.aweme.property.AVPreferences;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes24.dex */
public final class UploaderService {
    public final int LIZ;

    public interface RetrofitService {
        @GET("/aweme/v1/pre/post/check/")
        ListenableFuture<PublishPreCheckResult> getServerPrePostResult(@Query("check_type") int i, @Query("freq_limit") int i2);

        @POST("/aweme/v1/post/prompts/")
        Observable<CheckTitleSensitivityResult> getTitleSensitivityResult(@Query("text") String str, @Query("text_type") int i);

        @FormUrlEncoded
        @POST("/aweme/v1/upload/authkey/")
        ListenableFuture<UploadAuthKeyConfig> getUploadAuthKeyConfig(@FieldMap LinkedHashMap<String, String> linkedHashMap);
    }

    public static RetrofitService LJ() {
        return (RetrofitService) CreativeNetworkFactory.LIZ(AVApiImpl.LIZ().LIZIZ(), RetrofitService.class, 1306, null);
    }

    public UploaderService(int i) {
        this.LIZ = i;
    }

    public static void LIZ(boolean z) {
        C1382910lyw.LJI(AFLambdaS387S0000000_29.get$arr$(179), AFLambdaS365S0000000_12.get$arr$(695), z);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.1GFc] */
    public final ListenableFuture<VideoCreation> LIZLLL(LinkedHashMap<String, String> linkedHashMap) {
        C0G0C c1218440hhf;
        C0G0C c0g0c;
        if (this.LIZ == 0) {
            ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
            if (iOExecutor instanceof C0G0C) {
                c0g0c = (C0G0C) iOExecutor;
            } else {
                if (iOExecutor instanceof ScheduledExecutorService) {
                    c1218440hhf = new C1GG2((ScheduledExecutorService) iOExecutor);
                } else {
                    c1218440hhf = new C1218440hhf(iOExecutor);
                }
                c0g0c = c1218440hhf;
            }
            return c0g0c.submit((Callable) new CallableC21450918qO());
        }
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>(0);
        }
        final ListenableFuture<UploadAuthKeyConfig> uploadAuthKeyConfig = LJ().getUploadAuthKeyConfig(linkedHashMap);
        final int i = this.LIZ;
        Futures.addCallback(uploadAuthKeyConfig, new FutureCallback<VideoCreation>(i) { // from class: X.0lyx
            public final int LIZ;

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable th) {
            }

            {
                this.LIZ = i;
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(VideoCreation videoCreation) {
                boolean z;
                VideoCreation videoCreation2 = videoCreation;
                if (videoCreation2 instanceof UploadAuthKeyConfig) {
                    UploadAuthKeyConfig uploadAuthKeyConfig2 = (UploadAuthKeyConfig) videoCreation2;
                    String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), videoCreation2);
                    if (this.LIZ == 0) {
                        C2268221DjV.LIZ().LJIJJLI().setSdkV4AuthKey(json);
                    } else {
                        C2268221DjV.LIZ().LJIJJLI().setStorySdkV4AuthKey(json);
                    }
                    if (uploadAuthKeyConfig2.b != null) {
                        C701690RXo.LJ().LJIIIZ = uploadAuthKeyConfig2.b.p;
                    } else {
                        C701690RXo.LJ().LJIIIZ = null;
                    }
                    if (uploadAuthKeyConfig2.b != null) {
                        AVPreferences aVPreferencesLJIJJLI = C2268221DjV.LIZ().LJIJJLI();
                        boolean z2 = false;
                        if (uploadAuthKeyConfig2.b.b == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        aVPreferencesLJIJJLI.setEnablePreUpload(z);
                        C2268221DjV.LIZ().LJIJJLI().setPreUploadEncryptionMode(uploadAuthKeyConfig2.b.c);
                        AVPreferences aVPreferencesLJIJJLI2 = C2268221DjV.LIZ().LJIJJLI();
                        if (uploadAuthKeyConfig2.b.a == 0) {
                            z2 = true;
                        }
                        aVPreferencesLJIJJLI2.setWatermarkHardcode(z2);
                    }
                }
            }
        }, MoreExecutors.directExecutor());
        final Class<IOException> cls = IOException.class;
        final ?? r3 = new InterfaceC2333341GFd<IOException, Object>() { // from class: X.1GFc
            @Override // X.InterfaceC2333341GFd
            public final C0G4Q apply(Object obj) {
                String storySdkV4AuthKey;
                Throwable th = (Throwable) obj;
                if (this.LIZ.LIZ == 0) {
                    storySdkV4AuthKey = C2268221DjV.LIZ().LJIJJLI().getSdkV4AuthKey("");
                } else {
                    storySdkV4AuthKey = C2268221DjV.LIZ().LJIJJLI().getStorySdkV4AuthKey("");
                }
                if (TextUtils.isEmpty(storySdkV4AuthKey)) {
                    Preconditions.checkNotNull(th);
                    return new C2333391GFi(th);
                }
                return Futures.LIZJ(GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), storySdkV4AuthKey, UploadAuthKeyConfig.class));
            }
        };
        Executor executorDirectExecutor = MoreExecutors.directExecutor();
        int i2 = AbstractRunnableC2333361GFf.k;
        AbstractRunnableC2333361GFf<V, X, InterfaceC2333341GFd<? super X, ? extends V>, ListenableFuture<? extends V>> abstractRunnableC2333361GFf = new AbstractRunnableC2333361GFf<V, X, InterfaceC2333341GFd<? super X, ? extends V>, ListenableFuture<? extends V>>(uploadAuthKeyConfig, cls, r3) { // from class: X.1GFe
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC2333361GFf
            public final void LJIILL(Object obj) {
                LJIILIIL((ListenableFuture) obj);
            }

            @Override // X.AbstractRunnableC2333361GFf
            public final ListenableFuture LJIILJJIL(Object obj, Throwable th) {
                C0G4Q c0g4qApply = ((InterfaceC2333341GFd) obj).apply(th);
                Preconditions.checkNotNull(c0g4qApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)?");
                return c0g4qApply;
            }
        };
        Preconditions.checkNotNull(executorDirectExecutor);
        Preconditions.checkNotNull(abstractRunnableC2333361GFf);
        if (executorDirectExecutor != MoreExecutors.directExecutor()) {
            executorDirectExecutor = new ExecutorC2333551GFy(executorDirectExecutor, abstractRunnableC2333361GFf);
        }
        uploadAuthKeyConfig.LIZLLL(executorDirectExecutor, abstractRunnableC2333361GFf);
        return abstractRunnableC2333361GFf;
    }

    public static ListenableFuture<PublishPreCheckResult> LIZIZ(int i, int i2) {
        return LJ().getServerPrePostResult(i, i2);
    }

    public static Observable<CheckTitleSensitivityResult> LIZJ(String str, PostTextCheckType postTextCheckType) {
        return LJ().getTitleSensitivityResult(str, postTextCheckType.getValue());
    }
}

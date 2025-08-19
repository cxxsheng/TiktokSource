package com.bytedance.ies.ugc.aweme.network;

import X.C1290610ja4;
import X.C1291440jbP;
import X.C1292800jdb;
import X.C1293010jdw;
import X.C19875712iu;
import X.C19875912iw;
import X.C19876012ix;
import X.C3118012r;
import X.C385001Uv;
import X.C619602Nb;
import X.InterfaceC1291490jbU;
import X.InterfaceC1292240jch;
import Y.AContinuationS675S0100000_27;
import android.content.Context;
import android.os.Build;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.android.chunkstreamprediction.network.ChunkStreamDefaultThreadExecutor;
import com.bytedance.android.chunkstreamprediction.network.IThreadPriority;
import com.bytedance.android.chunkstreamprediction.network.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.SsOkHttp3Client;
import com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunk;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunkConverterFactory;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.network.chunk.ChunkZeroCopyRefactorExp;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.HttpException;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.SsHttpCall;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.cache.ICacheServer;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.retrofit2.rxjava2.adapter.RxJava2CallAdapterFactory;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.retrofit.SsInterceptor;
import com.bytedance.ttnet.retrofit.SsRetrofitClient;
import com.bytedance.ttnet.tnc.TNCManager;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.discover.model.SearchMusicList;
import com.ss.android.ugc.aweme.discover.net.IChunkThreadPriorityService;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.gson.sonic.SonicGsonOptService;
import com.ss.android.ugc.aweme.net.NetworkConfigProvider;
import com.ss.android.ugc.aweme.net.experiment.CustomPureCommonParamOpt;
import com.ss.android.ugc.aweme.net.experiment.RequestInfoSensitiveSettings;
import com.ss.android.ugc.aweme.net.interceptor.MarkRetrofitInterceptor;
import com.ss.android.ugc.aweme.net.interceptor.TTNetInitInterceptor;
import com.ss.android.ugc.aweme.services.INetworkConfigProvider;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Deferred;
import okhttp3.MediaType;
import okio.Buffer;
import okio.BufferedSink;

/* loaded from: classes35.dex */
public class RetrofitFactory implements IRetrofitFactory {
    public static volatile RetrofitFactory singletonServiceImplInstanceOfSPI;

    /* renamed from: com_bytedance_ies_ugc_aweme_network_RetrofitFactory_-414916381_com_bytedance_retrofit2_Retrofit$Builder_build, reason: not valid java name */
    public static Retrofit m431x88d0ba59(Retrofit.Builder builder) {
        if (HeliosOptimize.shouldSkip(8400100, builder)) {
            return builder.build();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(8400100, builder, objArr)) {
            return builder.build();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Lcom/bytedance/retrofit2/Retrofit;");
        extraInfo.setHashTokenValue(-414916381);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(8400100, "com/bytedance/retrofit2/Retrofit$Builder", "build", builder, objArr, "com.bytedance.retrofit2.Retrofit", extraInfo);
        return resultPreInvoke.isIntercept() ? (Retrofit) resultPreInvoke.getReturnValue() : builder.build();
    }

    public static RetrofitFactory createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (RetrofitFactory.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new RetrofitFactory();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static List<CallAdapter.Factory> allCommonCallAdapters() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CallAdapter.Factory() { // from class: X.12ir
            @Override // com.bytedance.retrofit2.CallAdapter.Factory
            public final CallAdapter<?, ?> get(Type type, Annotation[] annotationArr, Retrofit retrofit) {
                Class<?> rawType = CallAdapter.Factory.getRawType(type);
                if (rawType != ListenableFuture.class && rawType != Task.class) {
                    return null;
                }
                final CallAdapter<?, ?> callAdapterNextCallAdapter = retrofit.nextCallAdapter(this, type, annotationArr);
                if (rawType == ListenableFuture.class) {
                    return new CallAdapter(callAdapterNextCallAdapter) { // from class: X.12j1
                        public final CallAdapter<?, ?> LIZ;

                        @Override // com.bytedance.retrofit2.CallAdapter
                        public final Type responseType() {
                            return this.LIZ.responseType();
                        }

                        {
                            this.LIZ = callAdapterNextCallAdapter;
                        }

                        @Override // com.bytedance.retrofit2.CallAdapter
                        public final Object adapt(final Call call) {
                            ListenableFuture listenableFuture = (ListenableFuture) this.LIZ.adapt(call);
                            Futures.addCallback(listenableFuture, new FutureCallback() { // from class: X.0jdi
                                @Override // com.google.common.util.concurrent.FutureCallback
                                public final void onSuccess(Object obj) {
                                }

                                @Override // com.google.common.util.concurrent.FutureCallback
                                public final void onFailure(Throwable th) {
                                    C1292860jdh.LIZ(call.request().getUrl(), th);
                                    if (th instanceof ApiServerException) {
                                        call.request().getUrl();
                                    }
                                }
                            }, MoreExecutors.directExecutor());
                            return listenableFuture;
                        }
                    };
                }
                if (rawType == Task.class) {
                    return new CallAdapter(callAdapterNextCallAdapter) { // from class: X.12is
                        public final CallAdapter<?, ?> LIZ;

                        @Override // com.bytedance.retrofit2.CallAdapter
                        public final Type responseType() {
                            return this.LIZ.responseType();
                        }

                        {
                            this.LIZ = callAdapterNextCallAdapter;
                        }

                        @Override // com.bytedance.retrofit2.CallAdapter
                        public final Object adapt(Call call) {
                            return ((Task) this.LIZ.adapt(call)).continueWith(new AContinuationS675S0100000_27(call, 0));
                        }
                    };
                }
                throw new AssertionError();
            }
        });
        arrayList.add(new CallAdapter.Factory() { // from class: X.12im
            public final C19874612ij LIZ = new CallAdapter.Factory() { // from class: X.12ij
                @Override // com.bytedance.retrofit2.CallAdapter.Factory
                public final CallAdapter<?, ?> get(Type type, Annotation[] annotationArr, Retrofit retrofit) {
                    if (CallAdapter.Factory.getRawType(type) != ListenableFuture.class) {
                        return null;
                    }
                    if (type instanceof ParameterizedType) {
                        final Type parameterUpperBound = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) type);
                        if (CallAdapter.Factory.getRawType(parameterUpperBound) != SsResponse.class) {
                            return new CallAdapter<R, ListenableFuture>(parameterUpperBound) { // from class: X.12ik
                                public final Type LIZ;

                                @Override // com.bytedance.retrofit2.CallAdapter
                                public final Type responseType() {
                                    return this.LIZ;
                                }

                                {
                                    this.LIZ = parameterUpperBound;
                                }

                                @Override // com.bytedance.retrofit2.CallAdapter
                                public final ListenableFuture adapt(final Call call) {
                                    return new AbstractFuture<Object>() { // from class: X.12ip
                                        @Override // com.google.common.util.concurrent.AbstractFuture
                                        public final void LJII() {
                                            this.h.cancel();
                                        }

                                        {
                                            this.h.enqueue(new Callback<Object>() { // from class: X.0cMx
                                                @Override // com.bytedance.retrofit2.Callback
                                                public final void onFailure(Call<Object> call2, Throwable th) {
                                                    LJIIL(th);
                                                }

                                                @Override // com.bytedance.retrofit2.Callback
                                                public final void onResponse(Call<Object> call2, SsResponse<Object> ssResponse) {
                                                    if (ssResponse.isSuccessful()) {
                                                        LJIIJJI(ssResponse.body());
                                                    } else {
                                                        LJIIL(new RuntimeException("HttpException"));
                                                    }
                                                }
                                            });
                                        }
                                    };
                                }
                            };
                        }
                        if (parameterUpperBound instanceof ParameterizedType) {
                            final Type parameterUpperBound2 = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound);
                            return new CallAdapter<R, ListenableFuture<SsResponse>>(parameterUpperBound2) { // from class: X.12il
                                public final Type LIZ;

                                @Override // com.bytedance.retrofit2.CallAdapter
                                public final Type responseType() {
                                    return this.LIZ;
                                }

                                {
                                    this.LIZ = parameterUpperBound2;
                                }

                                @Override // com.bytedance.retrofit2.CallAdapter
                                public final ListenableFuture<SsResponse> adapt(final Call call) {
                                    return new AbstractFuture<SsResponse>() { // from class: X.12iq
                                        @Override // com.google.common.util.concurrent.AbstractFuture
                                        public final void LJII() {
                                            this.h.cancel();
                                        }

                                        {
                                            this.h.enqueue(new Callback<Object>() { // from class: X.0cOM
                                                @Override // com.bytedance.retrofit2.Callback
                                                public final void onFailure(Call<Object> call2, Throwable th) {
                                                    LJIIL(th);
                                                }

                                                @Override // com.bytedance.retrofit2.Callback
                                                public final void onResponse(Call<Object> call2, SsResponse<Object> ssResponse) {
                                                    LJIIJJI(ssResponse);
                                                }
                                            });
                                        }
                                    };
                                }
                            };
                        }
                        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
                    }
                    throw new IllegalStateException("ListenableFuture return type must be parameterized as ListenableFuture<Foo> or ListenableFuture<? extends Foo>");
                }
            };

            @Override // com.bytedance.retrofit2.CallAdapter.Factory
            public final CallAdapter<?, ?> get(Type type, Annotation[] annotationArr, Retrofit retrofit) {
                final CallAdapter<?, ?> callAdapter;
                if (CallAdapter.Factory.getRawType(type) != ListenableFuture.class) {
                    return null;
                }
                if (type instanceof ParameterizedType) {
                    Type parameterUpperBound = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) type);
                    Class<?> rawType = CallAdapter.Factory.getRawType(parameterUpperBound);
                    if ((InterfaceC1331780keT.class.isAssignableFrom(rawType) || InterfaceC1167540gNZ.class.isAssignableFrom(rawType)) && (callAdapter = get(C$Gson$Types.newParameterizedTypeWithOwner(null, ListenableFuture.class, C$Gson$Types.newParameterizedTypeWithOwner(null, SsResponse.class, parameterUpperBound)), annotationArr, retrofit)) != null) {
                        return new CallAdapter<R, ListenableFuture>(callAdapter) { // from class: X.12io
                            public final CallAdapter<R, ListenableFuture<SsResponse>> LIZ;

                            @Override // com.bytedance.retrofit2.CallAdapter
                            public final Type responseType() {
                                return this.LIZ.responseType();
                            }

                            {
                                this.LIZ = callAdapter;
                            }

                            @Override // com.bytedance.retrofit2.CallAdapter
                            public final ListenableFuture adapt(Call call) {
                                return new C19876512j2(this, this.LIZ.adapt(call));
                            }
                        };
                    }
                    if (rawType != SsResponse.class) {
                        return get(type, annotationArr, retrofit);
                    }
                    throw new IllegalStateException("Response return type is not supported because TikTok can not resolve Response type.");
                }
                throw new IllegalStateException("ListenableFuture return type must be parameterized as ListenableFuture<Foo> or ListenableFuture<? extends Foo>");
            }
        });
        arrayList.add(new CallAdapter.Factory() { // from class: X.12in
            public final C1637520sbb LIZ = new CallAdapter.Factory() { // from class: X.0sbb
                @Override // com.bytedance.retrofit2.CallAdapter.Factory
                public final CallAdapter<?, ?> get(Type type, Annotation[] annotationArr, Retrofit retrofit) {
                    if (CallAdapter.Factory.getRawType(type) != Task.class) {
                        return null;
                    }
                    if (type instanceof ParameterizedType) {
                        Type parameterUpperBound = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) type);
                        if (CallAdapter.Factory.getRawType(parameterUpperBound) != SsResponse.class) {
                            return new CallAdapter<R, Task>(parameterUpperBound) { // from class: X.0VpA
                                public final Type LIZ;

                                @Override // com.bytedance.retrofit2.CallAdapter
                                public final Type responseType() {
                                    return this.LIZ;
                                }

                                {
                                    this.LIZ = parameterUpperBound;
                                }

                                @Override // com.bytedance.retrofit2.CallAdapter
                                public final Task adapt(Call call) {
                                    final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                                    call.enqueue(new Callback<Object>() { // from class: X.0Vp9
                                        @Override // com.bytedance.retrofit2.Callback
                                        public final void onFailure(Call<Object> call2, Throwable th) {
                                            if (th instanceof Exception) {
                                                taskCompletionSource.LIZIZ((Exception) th);
                                            } else {
                                                taskCompletionSource.LIZIZ(new RuntimeException(th));
                                            }
                                        }

                                        @Override // com.bytedance.retrofit2.Callback
                                        public final void onResponse(Call<Object> call2, SsResponse<Object> ssResponse) {
                                            if (ssResponse.isSuccessful()) {
                                                taskCompletionSource.LIZJ(ssResponse.body());
                                            } else {
                                                taskCompletionSource.LIZIZ(new RuntimeException("HttpException"));
                                            }
                                        }
                                    });
                                    return taskCompletionSource.getTask();
                                }
                            };
                        }
                        if (parameterUpperBound instanceof ParameterizedType) {
                            return new CallAdapter<R, Task<SsResponse>>(CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) parameterUpperBound)) { // from class: X.0VpE
                                public final Type LIZ;

                                @Override // com.bytedance.retrofit2.CallAdapter
                                public final Type responseType() {
                                    return this.LIZ;
                                }

                                {
                                    this.LIZ = type;
                                }

                                @Override // com.bytedance.retrofit2.CallAdapter
                                public final Task<SsResponse> adapt(Call call) {
                                    final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                                    call.enqueue(new Callback<Object>() { // from class: X.0VpD
                                        @Override // com.bytedance.retrofit2.Callback
                                        public final void onFailure(Call<Object> call2, Throwable th) {
                                            if (th instanceof Exception) {
                                                taskCompletionSource.LIZIZ((Exception) th);
                                            } else {
                                                taskCompletionSource.LIZIZ(new RuntimeException(th));
                                            }
                                        }

                                        @Override // com.bytedance.retrofit2.Callback
                                        public final void onResponse(Call<Object> call2, SsResponse<Object> ssResponse) {
                                            if (ssResponse.isSuccessful()) {
                                                Object objBody = ssResponse.body();
                                                if (objBody instanceof NetXChunk) {
                                                    ((NetXChunk) objBody).getExtra().put("call", call2);
                                                }
                                                taskCompletionSource.LIZJ(ssResponse);
                                                return;
                                            }
                                            taskCompletionSource.LIZIZ(new RuntimeException("HttpException"));
                                        }
                                    });
                                    return taskCompletionSource.getTask();
                                }
                            };
                        }
                        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
                    }
                    throw new IllegalStateException("Task return type must be parameterized as Task<Foo> or Task<? extends Foo>");
                }
            };

            @Override // com.bytedance.retrofit2.CallAdapter.Factory
            public final CallAdapter<?, ?> get(Type type, Annotation[] annotationArr, Retrofit retrofit) {
                CallAdapter<?, ?> callAdapter;
                if (CallAdapter.Factory.getRawType(type) != Task.class) {
                    return null;
                }
                if (!(type instanceof ParameterizedType)) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Task return type must be parameterized as Task<Foo> or Task<? extends Foo> but returnType is ");
                        sb.append(type.getTypeName());
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Task return type must be parameterized as Task<Foo> or Task<? extends Foo> but returnType can't find at Android P ");
                    sb2.append(type.getClass().getName());
                    throw new IllegalStateException(StringBuilderCache.release(sb2));
                }
                Type parameterUpperBound = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) type);
                Class<?> rawType = CallAdapter.Factory.getRawType(parameterUpperBound);
                if ((InterfaceC1331780keT.class.isAssignableFrom(rawType) || ((((Boolean) RequestInfoSensitiveSettings.LIZ.getValue()).booleanValue() && InterfaceC1167540gNZ.class.isAssignableFrom(rawType)) || ChunkDataStream.class.isAssignableFrom(rawType))) && (callAdapter = get(C$Gson$Types.newParameterizedTypeWithOwner(null, Task.class, C$Gson$Types.newParameterizedTypeWithOwner(null, SsResponse.class, parameterUpperBound)), annotationArr, retrofit)) != null) {
                    return new C813700VpF(callAdapter);
                }
                if (rawType != SsResponse.class) {
                    return get(type, annotationArr, retrofit);
                }
                throw new IllegalStateException("Response return type is not supported because TikTok can not resolve Response type.");
            }
        });
        arrayList.add(RxJava2CallAdapterFactory.create());
        final int i = 0;
        arrayList.add(new CallAdapter.Factory(i) { // from class: X.12if
            @Override // com.bytedance.retrofit2.CallAdapter.Factory
            public final CallAdapter<?, ?> get(Type returnType, Annotation[] annotations, Retrofit retrofit) {
                Intrinsics.checkNotNullParameter(returnType, "returnType");
                Intrinsics.checkNotNullParameter(annotations, "annotations");
                Intrinsics.checkNotNullParameter(retrofit, "retrofit");
                if (!Intrinsics.areEqual(Deferred.class, CallAdapter.Factory.getRawType(returnType))) {
                    return null;
                }
                if (returnType instanceof ParameterizedType) {
                    final Type parameterUpperBound = CallAdapter.Factory.getParameterUpperBound(0, (ParameterizedType) returnType);
                    Intrinsics.checkNotNull(parameterUpperBound);
                    return new CallAdapter<R, Deferred<? extends R>>(parameterUpperBound) { // from class: X.12ih
                        public final Type LIZ;

                        @Override // com.bytedance.retrofit2.CallAdapter
                        public final Type responseType() {
                            return this.LIZ;
                        }

                        {
                            Intrinsics.checkNotNullParameter(parameterUpperBound, "responseType");
                            this.LIZ = parameterUpperBound;
                        }

                        @Override // com.bytedance.retrofit2.CallAdapter
                        public final Object adapt(Call call) {
                            final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                            completableDeferredCompletableDeferred$default.invokeOnCompletion(new ALambdaS486S0200000_13(completableDeferredCompletableDeferred$default, (CompletableDeferred<Object>) call, (Call<Object>) 21));
                            if (call != null) {
                                call.enqueue(new Callback<Object>() { // from class: X.12ii
                                    @Override // com.bytedance.retrofit2.Callback
                                    public final void onFailure(Call<Object> call2, Throwable t2) {
                                        Intrinsics.checkNotNullParameter(call2, "call");
                                        Intrinsics.checkNotNullParameter(t2, "t");
                                        completableDeferredCompletableDeferred$default.completeExceptionally(t2);
                                    }

                                    @Override // com.bytedance.retrofit2.Callback
                                    public final void onResponse(Call<Object> call2, SsResponse<Object> response) {
                                        Intrinsics.checkNotNullParameter(call2, "call");
                                        Intrinsics.checkNotNullParameter(response, "response");
                                        if (response.isSuccessful()) {
                                            if (!SettingsManager.getInstance().getBooleanValue("unify_retrofit_adapter_pre_processors_downgrade", false)) {
                                                C19876712j4.LIZIZ(response);
                                            }
                                            completableDeferredCompletableDeferred$default.complete(response.body());
                                            return;
                                        }
                                        completableDeferredCompletableDeferred$default.completeExceptionally(new HttpException(response));
                                    }
                                });
                            }
                            return completableDeferredCompletableDeferred$default;
                        }
                    };
                }
                throw new IllegalStateException("Deferred return type must be parameterized as Deferred<Foo> or Deferred<out Foo>");
            }
        });
        return arrayList;
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IRetrofitFactory
    public IBuilder createBuilder(String str) {
        return new C19875712iu(str);
    }

    public static IRetrofitFactory createIRetrofitFactorybyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRetrofitFactory.class, z);
        if (serviceFromMap != null) {
            return (IRetrofitFactory) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.bytedance.ies.ugc.aweme.network.IRetrofitFactory
    public IRetrofit create(String str) {
        return createBuilder(str).build();
    }

    public static Retrofit createRetrofit(C19875712iu c19875712iu) {
        if (c19875712iu == null) {
            return null;
        }
        Retrofit.Builder builder = new Retrofit.Builder();
        List<Converter.Factory> listSortConverterFactory = sortConverterFactory(sortConverterFactory(c19875712iu.LJII, C1290610ja4.class), C1292800jdb.class);
        if (!C619602Nb.LIZ(listSortConverterFactory)) {
            Iterator<Converter.Factory> it = listSortConverterFactory.iterator();
            while (it.hasNext()) {
                builder.addConverterFactory(it.next());
            }
        }
        if (!C619602Nb.LIZ(c19875712iu.LJIIIIZZ)) {
            Iterator<CallAdapter.Factory> it2 = c19875712iu.LJIIIIZZ.iterator();
            while (it2.hasNext()) {
                builder.addCallAdapterFactory(it2.next());
            }
        }
        builder.httpExecutor(new SsHttpExecutor());
        builder.setEndpoint(c19875712iu.LIZ);
        handlerInterceptor(c19875712iu, builder);
        if (c19875712iu.LIZIZ) {
            builder.client(new Client.Provider() { // from class: X.12iz
                @Override // com.bytedance.retrofit2.client.Client.Provider
                public final Client get() {
                    return new Client() { // from class: X.1A4K
                        @Override // com.bytedance.retrofit2.client.Client
                        public final SsCall newSsCall(Request request) {
                            Context context = TTNetInit.getTTNetDepend().getContext();
                            SsOkHttp3Client ssOkHttp3ClientInst = SsOkHttp3Client.inst(context);
                            if (ProcessUtils.isMainProcess(context)) {
                                ssOkHttp3ClientInst.setOk3TncBridge(TNCManager.getInstance());
                            }
                            return ssOkHttp3ClientInst.newSsCall(request);
                        }
                    };
                }
            });
        } else {
            builder.client(new Client.Provider() { // from class: X.12dN
                @Override // com.bytedance.retrofit2.client.Client.Provider
                public final Client get() {
                    return new SsRetrofitClient();
                }
            });
        }
        ICacheServer iCacheServer = c19875712iu.LJIIJ;
        if (iCacheServer != null) {
            builder.cacheServer(iCacheServer);
        }
        return m431x88d0ba59(builder);
    }

    public static List<Converter.Factory> allCommonConvertFactories(final Gson gson) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Converter.Factory() { // from class: X.0jdb
            @Override // com.bytedance.retrofit2.Converter.Factory
            public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
                return new C1292790jda(type, annotationArr, retrofit, retrofit.converterFactories(), this);
            }
        });
        arrayList.add(new NetXChunkConverterFactory());
        final Gson gson2 = GsonHolder.LIZIZ().getGson();
        arrayList.add(new Converter.Factory(gson2) { // from class: X.0ja4
            public final Gson LIZ;

            {
                if (gson2 != null) {
                    this.LIZ = gson2;
                    return;
                }
                throw new NullPointerException("gson == null");
            }

            @Override // com.bytedance.retrofit2.Converter.Factory
            public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
                if (type instanceof ParameterizedType) {
                    ParameterizedType parameterizedType = (ParameterizedType) type;
                    if (parameterizedType.getRawType() != C1290640ja7.class) {
                        return null;
                    }
                    return new C1290600ja3(parameterizedType, this.LIZ);
                }
                if (!(type instanceof Class)) {
                    return null;
                }
                Class cls = (Class) type;
                if (!Message.class.isAssignableFrom(cls)) {
                    return null;
                }
                return new C1290620ja5(ProtoAdapter.get(cls));
            }

            @Override // com.bytedance.retrofit2.Converter.Factory
            public final Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
                if (!(type instanceof Class)) {
                    return null;
                }
                Class cls = (Class) type;
                if (!Message.class.isAssignableFrom(cls)) {
                    return null;
                }
                final ProtoAdapter protoAdapter = ProtoAdapter.get(cls);
                return new Converter<T, TypedOutput>(protoAdapter) { // from class: X.0ja6
                    public static final MediaType LIZIZ = MediaType.parse("application/x-protobuf");
                    public final ProtoAdapter<T> LIZ;

                    {
                        this.LIZ = protoAdapter;
                    }

                    @Override // com.bytedance.retrofit2.Converter
                    public final TypedOutput convert(Object obj) {
                        Buffer buffer = new Buffer();
                        this.LIZ.encode((BufferedSink) buffer, (Buffer) obj);
                        return new TypedByteArray(LIZIZ.type(), buffer.readByteArray(), new String[0]);
                    }
                };
            }
        });
        final Gson gson3 = GsonHolder.LIZIZ().getGson();
        arrayList.add(new Converter.Factory(gson3) { // from class: X.0jZz
            public final Gson LIZ;

            @Override // com.bytedance.retrofit2.Converter.Factory
            public final Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
                return null;
            }

            {
                if (gson3 != null) {
                    this.LIZ = gson3;
                    return;
                }
                throw new NullPointerException("gson == null");
            }

            @Override // com.bytedance.retrofit2.Converter.Factory
            public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
                try {
                    if ((type instanceof ParameterizedType) || !(type instanceof Class)) {
                        return null;
                    }
                    Class cls = (Class) type;
                    if (FeedItemList.class.isAssignableFrom(cls)) {
                        return new C1290580ja1(this.LIZ, type);
                    }
                    if (!SearchMusicList.class.isAssignableFrom(cls)) {
                        return null;
                    }
                    return new C1290570ja0(this.LIZ, type);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.api.wir", "res1bocon35", "java/lang/Throwable", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(th);
                    return null;
                }
            }
        });
        IThreadPriority chunkThreadPriorityIns = IChunkThreadPriorityService.CC.getChunkThreadPriorityIns();
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "enable_ecom_chunk_nocopy_opt", "com/bytedance/ies/ugc/aweme/network/chunk/ChunkNocopyOptExperiment", "ExpGroup2") == 1) {
            final Gson gson4 = GsonHolder.LIZIZ().getGson();
            C19875912iw c19875912iw = new C19875912iw();
            c19875912iw.LIZ = chunkThreadPriorityIns;
            c19875912iw.LIZIZ = ThreadPoolHelper.getIOExecutor();
            c19875912iw.LIZLLL = ((Boolean) ChunkZeroCopyRefactorExp.LIZ.getValue()).booleanValue();
            c19875912iw.LIZJ = new Logger() { // from class: X.12iy
                @Override // com.bytedance.android.chunkstreamprediction.network.Logger
                public final void e(String str, String str2) {
                    CrashlyticsWrapper.log(6, str, str2);
                }

                @Override // com.bytedance.android.chunkstreamprediction.network.Logger
                public final void i(String str, String str2) {
                    CrashlyticsWrapper.log(4, str, str2);
                }
            };
            IThreadPriority iThreadPriority = c19875912iw.LIZ;
            ChunkStreamDefaultThreadExecutor value = c19875912iw.LIZIZ;
            if (value == null) {
                value = ChunkStreamDefaultThreadExecutor.f.getValue();
            }
            Logger c1291440jbP = c19875912iw.LIZJ;
            if (c1291440jbP == null) {
                c1291440jbP = new C1291440jbP();
            }
            final C19876012ix c19876012ix = new C19876012ix(iThreadPriority, value, c1291440jbP, c19875912iw.LIZLLL);
            arrayList.add(new Converter.Factory(gson4, c19876012ix) { // from class: X.0jdx
                public final Gson LIZ;
                public final C19876012ix LIZIZ;

                @Override // com.bytedance.retrofit2.Converter.Factory
                public final Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
                    return null;
                }

                {
                    if (gson4 != null) {
                        this.LIZ = gson4;
                        this.LIZIZ = c19876012ix;
                        return;
                    }
                    throw new NullPointerException("gson == null");
                }

                @Override // com.bytedance.retrofit2.Converter.Factory
                public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
                    if (!(type instanceof ParameterizedType)) {
                        return null;
                    }
                    ParameterizedType parameterizedType = (ParameterizedType) type;
                    Type rawType = parameterizedType.getRawType();
                    if (!(rawType instanceof Class) || !ChunkDataStream.class.isAssignableFrom((Class) rawType)) {
                        return null;
                    }
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    if (actualTypeArguments.length == 1) {
                        TypeAdapter adapter = this.LIZ.getAdapter(TypeToken.get(actualTypeArguments[0]));
                        C19876012ix c19876012ix2 = this.LIZIZ;
                        if (c19876012ix2.LIZLLL) {
                            return new C2376721Hu7(this.LIZ, adapter, c19876012ix2);
                        }
                        return new C2376661Hu1(this.LIZ, adapter, c19876012ix2.LIZ);
                    }
                    throw new RuntimeException("ChunkBundle should have one generic type.");
                }
            });
        }
        C1293010jdw c1293010jdw = new C1293010jdw(GsonHolder.LIZIZ().getGson());
        c1293010jdw.LIZIZ = chunkThreadPriorityIns;
        arrayList.add(c1293010jdw);
        if (gson == null) {
            gson = GsonHolder.LIZIZ().getGson();
        }
        arrayList.add(new Converter.Factory(gson) { // from class: X.0jZm
            public final Gson LIZ;

            {
                if (gson != null) {
                    this.LIZ = gson;
                    return;
                }
                throw new NullPointerException("gson == null");
            }

            @Override // com.bytedance.retrofit2.Converter.Factory
            public final Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
                return new Converter<TypedInput, T>(this.LIZ, this.LIZ.getAdapter(TypeToken.get(type))) { // from class: X.0jZC
                    public final Gson LIZ;
                    public final TypeAdapter<T> LIZIZ;

                    @Override // com.bytedance.retrofit2.Converter
                    public final Object convert(TypedInput typedInput) throws IOException {
                        TypedInput typedInput2 = typedInput;
                        String charset = "UTF-8";
                        if (typedInput2.mimeType() != null) {
                            charset = MimeUtil.parseCharset(typedInput2.mimeType(), "UTF-8");
                        }
                        InputStreamReader inputStreamReader = new InputStreamReader(typedInput2.in(), charset);
                        try {
                            try {
                                if (SonicGsonOptService.createISonicGsonOptServicebyMonsterPlugin(false).isSonicGsonEnable()) {
                                    T tLIZIZ = LIZIZ(typedInput2, inputStreamReader, charset);
                                    inputStreamReader.close();
                                    return tLIZIZ;
                                }
                                T tLIZ = LIZ(typedInput2, this.LIZ.newJsonReader(inputStreamReader), charset);
                                inputStreamReader.close();
                                return tLIZ;
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.n.gso2", "con1", "java/io/IOException", ProfileManager.VERSION);
                                return charset;
                            }
                        } catch (Throwable th) {
                            try {
                                inputStreamReader.close();
                                throw th;
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.n.gso2", "con1", "java/io/IOException", ProfileManager.VERSION);
                                throw th;
                            }
                        }
                    }

                    {
                        this.LIZ = gson;
                        this.LIZIZ = typeAdapter;
                    }

                    public final T LIZ(TypedInput typedInput, JsonReader jsonReader, String str) {
                        T tCom_google_gson_DefaultDateTypeAdapter__read$___twin___ = this.LIZIZ.com_google_gson_DefaultDateTypeAdapter__read$___twin___(jsonReader);
                        if ((tCom_google_gson_DefaultDateTypeAdapter__read$___twin___ instanceof InterfaceC1290090jZE) && (typedInput instanceof TypedByteArray)) {
                            ((InterfaceC1290090jZE) tCom_google_gson_DefaultDateTypeAdapter__read$___twin___).setJsonData(new String(((TypedByteArray) typedInput).getBytes(), str));
                        }
                        return tCom_google_gson_DefaultDateTypeAdapter__read$___twin___;
                    }

                    public final T LIZIZ(TypedInput typedInput, InputStreamReader inputStreamReader, String str) throws IOException {
                        T tLIZ;
                        StringBuffer stringBuffer = new StringBuffer();
                        char[] cArr = new char[1024];
                        while (true) {
                            int i = inputStreamReader.read(cArr);
                            if (i == -1) {
                                break;
                            }
                            stringBuffer.append(new String(cArr, 0, i));
                        }
                        String string = stringBuffer.toString();
                        if (string != null && ((string.startsWith("{") && string.endsWith("}")) || (string.startsWith("[") && string.endsWith("]")))) {
                            try {
                                tLIZ = LIZ(typedInput, new C1290770jaK(string), str);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.n.gso2", "son2pad", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        } else {
                            tLIZ = null;
                        }
                        if (tLIZ != null) {
                            return tLIZ;
                        }
                        return LIZ(typedInput, new JsonReader(new StringReader(string)), str);
                    }
                };
            }

            @Override // com.bytedance.retrofit2.Converter.Factory
            public final Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
                final TypeAdapter adapter = this.LIZ.getAdapter(TypeToken.get(type));
                if (ABManager.getInstance().getIntValue(true, "gson_request_retrofit_2_opt", 31744, 0) != 1 && ABManager.getInstance().getIntValue(true, "gson_request_retrofit_2_opt", 31744, 0) != 3) {
                    return new Converter<T, TypedOutput>(this.LIZ, adapter) { // from class: X.0jZl
                        public static final Charset LIZJ = Charset.forName("UTF-8");
                        public final Gson LIZ;
                        public final TypeAdapter<T> LIZIZ;

                        @Override // com.bytedance.retrofit2.Converter
                        public final TypedOutput convert(Object obj) throws IOException {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
                            JsonWriter jsonWriterNewJsonWriter = this.LIZ.newJsonWriter(new OutputStreamWriter(byteArrayOutputStream, LIZJ));
                            this.LIZIZ.write(jsonWriterNewJsonWriter, obj);
                            jsonWriterNewJsonWriter.close();
                            return new TypedByteArray("application/json; charset=UTF-8", byteArrayOutputStream.toByteArray(), new String[0]);
                        }

                        {
                            this.LIZ = gson;
                            this.LIZIZ = adapter;
                        }
                    };
                }
                final Gson gson5 = this.LIZ;
                return new Converter<T, TypedOutput>(gson5, adapter) { // from class: X.0jZn
                    public static final Charset LIZJ = Charset.forName("UTF-8");
                    public final Gson LIZ;
                    public final TypeAdapter<T> LIZIZ;

                    @Override // com.bytedance.retrofit2.Converter
                    public final TypedOutput convert(Object obj) throws IOException {
                        Buffer buffer = new Buffer();
                        JsonWriter jsonWriterNewJsonWriter = this.LIZ.newJsonWriter(new OutputStreamWriter(buffer.outputStream(), LIZJ));
                        this.LIZIZ.write(jsonWriterNewJsonWriter, obj);
                        jsonWriterNewJsonWriter.close();
                        return new TypedByteArray("application/json; charset=UTF-8", buffer.readByteArray(), new String[0]);
                    }

                    {
                        this.LIZ = gson5;
                        this.LIZIZ = adapter;
                    }
                };
            }
        });
        return arrayList;
    }

    public static void handlerInterceptor(C19875712iu c19875712iu, Retrofit.Builder builder) {
        if (!C3118012r.LIZ) {
            builder.addInterceptor(MarkRetrofitInterceptor.a);
        }
        commonBusiness(c19875712iu, builder);
        Iterator<Interceptor> it = c19875712iu.LJI.iterator();
        while (it.hasNext()) {
            builder.addInterceptor(it.next());
        }
        builder.addInterceptor(new SsInterceptor());
        builder.addInterceptor(new TTNetInitInterceptor());
    }

    public static List<Converter.Factory> sortConverterFactory(List<Converter.Factory> list, Class cls) {
        if (C619602Nb.LIZ(list)) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        Converter.Factory factory = null;
        for (Converter.Factory factory2 : list) {
            if (cls.isInstance(factory2)) {
                factory = factory2;
            } else if (factory2 != null) {
                arrayList.add(factory2);
            }
        }
        if (factory != null) {
            arrayList.add(0, factory);
        }
        return arrayList;
    }

    public static void commonBusiness(final C19875712iu c19875712iu, Retrofit.Builder builder) {
        INetworkConfigProvider iNetworkConfigProviderLIZ;
        if (c19875712iu.LIZJ) {
            return;
        }
        NetworkPartnerGroup networkPartnerGroup = new NetworkPartnerGroup();
        final Object obj = c19875712iu.LIZLLL;
        if (obj != null) {
            networkPartnerGroup.LIZ(new InterfaceC1292240jch(obj) { // from class: X.0jcg
                public final Object LIZ;

                @Override // X.InterfaceC1292220jcf
                public final String LJIIIIZZ() {
                    return C894903Uy.LIZ(this);
                }

                {
                    Intrinsics.checkNotNullParameter(obj, "commonExtraInfo");
                    this.LIZ = obj;
                }

                @Override // X.InterfaceC1292240jch
                public final void LIZ(MutableRequest request, NetworkChain chain) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(chain, "chain");
                }

                @Override // X.InterfaceC1292240jch
                public final SsResponse<?> LJFF(MutableRequest request, NetworkChain chain) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(chain, "chain");
                    if (request.LJIIIIZZ == null) {
                        request.LJIIIIZZ = this.LIZ;
                        return null;
                    }
                    return null;
                }
            });
        }
        final int i = c19875712iu.LJ;
        if (i > 0) {
            networkPartnerGroup.LIZ(new InterfaceC1291490jbU(i) { // from class: X.0jbV
                public final int LIZ;

                @Override // X.InterfaceC1292220jcf
                public final String LJIIIIZZ() {
                    return C894903Uy.LIZ(this);
                }

                {
                    this.LIZ = i;
                }

                @Override // X.InterfaceC1291490jbU
                public final boolean LJ(MutableRequest request, NetworkChain chain, Throwable throwable, int i2, boolean z) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(chain, "chain");
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    if (!z && this.LIZ <= i2) {
                        return false;
                    }
                    return true;
                }
            });
        }
        NetworkPartnerGroup networkPartnerGroupInjectBusinessPartners = INetworkConfigProvider.Companion.getINSTANCE().injectBusinessPartners(networkPartnerGroup);
        networkPartnerGroupInjectBusinessPartners.LIZIZ(c19875712iu.LJIIIZ);
        builder.addInterceptor(new NetworkPartnerGroup.PartnerInterceptor(networkPartnerGroupInjectBusinessPartners));
        if (((Boolean) CustomPureCommonParamOpt.LIZ.getValue()).booleanValue()) {
            SsHttpCall.setCustomInterceptorControl(new SsHttpCall.ICustomInterceptorControl() { // from class: X.12iv
                @Override // com.bytedance.retrofit2.SsHttpCall.ICustomInterceptorControl
                public final List<Interceptor> getInterceptors(Request request, List<Interceptor> list) {
                    ArrayList arrayList = new ArrayList();
                    NetworkPartnerGroup networkPartnerGroupInjectCommonParamPartners = INetworkConfigProvider.Companion.getINSTANCE().injectCommonParamPartners(new NetworkPartnerGroup());
                    networkPartnerGroupInjectCommonParamPartners.LIZIZ(c19875712iu.LJIIIZ);
                    arrayList.add(new NetworkPartnerGroup.PartnerInterceptor(networkPartnerGroupInjectCommonParamPartners));
                    return arrayList;
                }
            });
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INetworkConfigProvider.class, false);
        if (serviceFromMap != null) {
            iNetworkConfigProviderLIZ = (INetworkConfigProvider) serviceFromMap;
        } else {
            iNetworkConfigProviderLIZ = NetworkConfigProvider.LIZ();
        }
        Iterator<Interceptor> it = iNetworkConfigProviderLIZ.getBusinessInterceptors().iterator();
        while (it.hasNext()) {
            builder.addInterceptor(it.next());
        }
    }
}

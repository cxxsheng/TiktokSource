package com.ss.edgeai.remote;

import android.content.Context;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.edgeai.EdgeAiRegistry;
import com.ss.edgeai.executor.Executors;
import com.ss.edgeai.remote.IRemoteService;
import com.ss.edgeai.remote.RemoteService;
import com.ss.edgeai.remote.Request;
import com.ss.edgeai.remote.Response;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes47.dex */
public class RemoteService implements IRemoteService {
    public final API api;
    public final EdgeAiRegistry registry;
    public final Retrofit retrofit;

    public interface API {
        @POST("/intelligent/api/aiconfig")
        Call<Response.Config> getConfig();

        @POST("/intelligent/api/aimodel")
        Call<Response.ModelList> modelList(@Body Request.ModelList modelList);
    }

    @Override // com.ss.edgeai.remote.IRemoteService
    public void getConfig(IRemoteService.ResponseCallback<Response.Config> responseCallback) {
        this.api.getConfig().enqueue(new AnonymousClass2(responseCallback));
    }

    /* renamed from: com.ss.edgeai.remote.RemoteService$1, reason: invalid class name */
    public class AnonymousClass1 implements Callback<Response.ModelList> {
        public final /* synthetic */ IRemoteService.ResponseCallback val$callback;

        public AnonymousClass1(IRemoteService.ResponseCallback responseCallback) {
            this.val$callback = responseCallback;
        }

        public static /* synthetic */ void lambda$onResponse$0(IRemoteService.ResponseCallback responseCallback, SsResponse ssResponse) {
            responseCallback.onSuccess(ssResponse.body());
        }

        @Override // com.bytedance.retrofit2.Callback
        public void onFailure(Call<Response.ModelList> call, final Throwable th) {
            Executor executorAi = Executors.ai();
            final IRemoteService.ResponseCallback responseCallback = this.val$callback;
            executorAi.execute(new Runnable() { // from class: X.1G8n
                @Override // java.lang.Runnable
                public final void run() {
                    responseCallback.onError(th);
                }
            });
        }

        @Override // com.bytedance.retrofit2.Callback
        public void onResponse(Call<Response.ModelList> call, final SsResponse<Response.ModelList> ssResponse) {
            Executor executorAi = Executors.ai();
            final IRemoteService.ResponseCallback responseCallback = this.val$callback;
            executorAi.execute(new Runnable() { // from class: X.1G8o
                @Override // java.lang.Runnable
                public final void run() {
                    RemoteService.AnonymousClass1.lambda$onResponse$0(responseCallback, ssResponse);
                }
            });
        }
    }

    /* renamed from: com.ss.edgeai.remote.RemoteService$2, reason: invalid class name */
    public class AnonymousClass2 implements Callback<Response.Config> {
        public final /* synthetic */ IRemoteService.ResponseCallback val$callback;

        public AnonymousClass2(IRemoteService.ResponseCallback responseCallback) {
            this.val$callback = responseCallback;
        }

        public static /* synthetic */ void lambda$onResponse$0(IRemoteService.ResponseCallback responseCallback, SsResponse ssResponse) {
            responseCallback.onSuccess(ssResponse.body());
        }

        @Override // com.bytedance.retrofit2.Callback
        public void onFailure(Call<Response.Config> call, final Throwable th) {
            Executor executorAi = Executors.ai();
            final IRemoteService.ResponseCallback responseCallback = this.val$callback;
            executorAi.execute(new Runnable() { // from class: X.1G8p
                @Override // java.lang.Runnable
                public final void run() {
                    responseCallback.onError(th);
                }
            });
        }

        @Override // com.bytedance.retrofit2.Callback
        public void onResponse(Call<Response.Config> call, final SsResponse<Response.Config> ssResponse) {
            Executor executorAi = Executors.ai();
            final IRemoteService.ResponseCallback responseCallback = this.val$callback;
            executorAi.execute(new Runnable() { // from class: X.1G8q
                @Override // java.lang.Runnable
                public final void run() {
                    RemoteService.AnonymousClass2.lambda$onResponse$0(responseCallback, ssResponse);
                }
            });
        }
    }

    @Override // com.ss.edgeai.remote.IRemoteService
    public void getModelList(String str, IRemoteService.ResponseCallback<Response.ModelList> responseCallback) {
        Request.ModelList modelList = new Request.ModelList();
        modelList.modelList = Arrays.asList(str);
        this.api.modelList(modelList).enqueue(new AnonymousClass1(responseCallback));
    }

    public RemoteService(Context context, EdgeAiRegistry edgeAiRegistry) {
        Retrofit retrofitCreateRetrofit = RetrofitUtils.createRetrofit(edgeAiRegistry.getBaseUrl(), (List<Interceptor>) Arrays.asList(new CommonParamsInterceptor(context, edgeAiRegistry)), EdgeAiConverterFactory.create(), (CallAdapter.Factory) null, (Client.Provider) null);
        this.retrofit = retrofitCreateRetrofit;
        this.api = (API) retrofitCreateRetrofit.create(API.class);
        this.registry = edgeAiRegistry;
    }
}

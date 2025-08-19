package com.ss.edgeai;

import android.content.Context;
import com.ss.edgeai.EdgeAiException;
import com.ss.edgeai.executor.Executors;
import com.ss.edgeai.pojo.ModelInfo;
import com.ss.edgeai.remote.IRemoteService;
import com.ss.edgeai.remote.RemoteService;
import com.ss.edgeai.utils.EventParams;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class EdgeAi {
    public final EdgeAiImpl impl;

    public interface Callback {
        void onEdgeAiResult(Result result);
    }

    public static class Input {
        public List<SingleInputData> data;
        public String[] inputNames;
        public String name;
        public EventParams params;
        public int rowCount = 1;
        public int shapeSize;
    }

    public static class SingleInputData {
        public float[] originValues;
        public float[] processedValues;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$close$2() {
        this.impl.close();
    }

    public void close() {
        Executors.ai().execute(new Runnable() { // from class: X.1G8m
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$close$2();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addDatasource$0(Datasource datasource) {
        this.impl.addDatasource(datasource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeDatasource$1(Datasource datasource) {
        this.impl.removeDatasource(datasource);
    }

    public void addDatasource(final Datasource datasource) {
        Executors.ai().execute(new Runnable() { // from class: X.1G8j
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$addDatasource$0(datasource);
            }
        });
    }

    public void removeDatasource(final Datasource datasource) {
        Executors.ai().execute(new Runnable() { // from class: X.1G8l
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$removeDatasource$1(datasource);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$query$6(String str, Callback callback) {
        this.impl.query(str, callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$run$3(Input input, Callback callback) throws EdgeAiException {
        this.impl.run(input, callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$subscribe$7(String str, Callback callback) {
        this.impl.subscribe(str, callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$unsubscribe$8(String str, Callback callback) {
        this.impl.unsubscribe(str, callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onEvent$4(String str, JSONObject jSONObject) throws EdgeAiException {
        this.impl.onEvent(str, new EventParams(jSONObject));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onEvent$5(String str, Map map) throws EdgeAiException {
        this.impl.onEvent(str, new EventParams((Map<String, String>) map));
    }

    public void onEvent(final String str, final JSONObject jSONObject) {
        Executors.ai().execute(new Runnable() { // from class: X.1G8k
            @Override // java.lang.Runnable
            public final void run() throws EdgeAiException {
                this.a.lambda$onEvent$4(str, jSONObject);
            }
        });
    }

    public void query(final String str, final Callback callback) {
        Executors.ai().execute(new Runnable() { // from class: X.1G8i
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$query$6(str, callback);
            }
        });
    }

    public void run(final Input input, final Callback callback) {
        Executors.ai().execute(new Runnable() { // from class: X.1G8e
            @Override // java.lang.Runnable
            public final void run() throws EdgeAiException {
                this.a.lambda$run$3(input, callback);
            }
        });
    }

    public void subscribe(final String str, final Callback callback) {
        Executors.ai().execute(new Runnable() { // from class: X.1G8h
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$subscribe$7(str, callback);
            }
        });
    }

    public void unsubscribe(final String str, final Callback callback) {
        Executors.ai().execute(new Runnable() { // from class: X.1G8g
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$unsubscribe$8(str, callback);
            }
        });
    }

    public EdgeAi(Context context, EdgeAiRegistry edgeAiRegistry) {
        Context applicationContext = context.getApplicationContext();
        this.impl = new EdgeAiImpl(applicationContext, edgeAiRegistry, new RemoteService(applicationContext, edgeAiRegistry));
    }

    public void onEvent(final String str, final Map<String, String> map) {
        Executors.ai().execute(new Runnable() { // from class: X.1G8f
            @Override // java.lang.Runnable
            public final void run() throws EdgeAiException {
                this.a.lambda$onEvent$5(str, map);
            }
        });
    }

    public EdgeAi(Context context, EdgeAiRegistry edgeAiRegistry, IRemoteService iRemoteService) {
        this.impl = new EdgeAiImpl(context.getApplicationContext(), edgeAiRegistry, iRemoteService);
    }

    public static class Result {
        public final EdgeAiException exception;
        public final Input input;
        public final boolean isSuccess;
        public final ModelInfo model;
        public final float[] values;

        public Result(float f, ModelInfo modelInfo, Input input, EdgeAiException edgeAiException) {
            this(new float[]{f}, modelInfo, input, edgeAiException);
        }

        public Result(float[] fArr, ModelInfo modelInfo, Input input, EdgeAiException edgeAiException) {
            boolean z;
            this.values = fArr;
            this.model = modelInfo;
            this.input = input;
            this.exception = edgeAiException;
            if (edgeAiException == null) {
                z = true;
            } else {
                z = false;
            }
            this.isSuccess = z;
        }
    }
}

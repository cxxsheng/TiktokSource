package com.ss.edgeai;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.edgeai.EdgeAi;
import com.ss.edgeai.applog.ApplogEventProcessor;
import com.ss.edgeai.datasource.ApplogDatasource;
import com.ss.edgeai.datasource.BuiltinDatasource;
import com.ss.edgeai.db.ModelDao;
import com.ss.edgeai.db.PortraitDao;
import com.ss.edgeai.download.ModelDownloader;
import com.ss.edgeai.executor.Executors;
import com.ss.edgeai.pojo.ModelInfo;
import com.ss.edgeai.pojo.PortraitInfo;
import com.ss.edgeai.remote.IRemoteService;
import com.ss.edgeai.remote.Response;
import com.ss.edgeai.utils.EventParams;
import com.ss.edgeai.utils.EventRuleUtil;
import com.ss.edgeai.utils.InputPreprocessUtil;
import com.ss.edgeai.utils.ModelUtil;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes47.dex */
public class EdgeAiImpl {
    public static boolean sNewConfigApplied;
    public ApplogDatasource applogDatasource;
    public BuiltinDatasource builtinDatasource;
    public final Context context;
    public ModelDownloader downloader;
    public File fileDir;
    public ModelDao modelDao;
    public PortraitDao portraitDao;
    public final EdgeAiRegistry registry;
    public final IRemoteService service;
    public final List<Datasource> datasources = new LinkedList();
    public final Gson gson = new Gson();
    public final Set<String> inputNames = new HashSet();
    public final Map<String, List<Response.TriggerEvent>> triggerEvents = new HashMap();
    public final Map<String, EdgeAi.Result> results = new HashMap();
    public final Map<String, List<EdgeAi.Callback>> subscribers = new HashMap();

    public void close() {
        this.datasources.clear();
        this.modelDao.close();
        this.portraitDao.close();
        this.applogDatasource = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: init, reason: merged with bridge method [inline-methods] */
    public void lambda$new$0() {
        this.builtinDatasource = new BuiltinDatasource();
        this.fileDir = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.context), "edgeai");
        this.modelDao = new ModelDao(this.context);
        this.portraitDao = new PortraitDao(this.context);
        Response.Config config = this.registry.getConfig();
        if (config == null) {
            return;
        }
        List<Response.TriggerEvent> list = config.triggerEvents;
        if (list != null) {
            for (Response.TriggerEvent triggerEvent : list) {
                List<Response.TriggerEvent> linkedList = this.triggerEvents.get(triggerEvent.eventName);
                if (linkedList == null) {
                    linkedList = new LinkedList<>();
                    this.triggerEvents.put(triggerEvent.eventName, linkedList);
                }
                linkedList.add(triggerEvent);
            }
        }
        List<Response.EventRule> list2 = config.eventRules;
        if (list2 != null) {
            Iterator<Response.EventRule> it = list2.iterator();
            while (it.hasNext()) {
                EventRuleUtil.addInputName(this.inputNames, it.next());
            }
            ApplogEventProcessor applogEventProcessorCreate = ApplogEventProcessor.create(config.eventRules);
            if (applogEventProcessorCreate != null) {
                this.applogDatasource = new ApplogDatasource(applogEventProcessorCreate);
            }
        }
    }

    public void addDatasource(Datasource datasource) {
        this.datasources.add(datasource);
    }

    public void removeDatasource(Datasource datasource) {
        this.datasources.remove(datasource);
    }

    private ModelInfo getModel(String str) throws EdgeAiException {
        ModelInfo modelInfo = this.modelDao.getModelInfo(str);
        if (modelInfo != null) {
            return modelInfo;
        }
        throw new EdgeAiException(1, "model not exist");
    }

    private void requestModelInfo(String str, final ModelInfo modelInfo) {
        this.service.getModelList(str, new IRemoteService.ResponseCallback<Response.ModelList>() { // from class: com.ss.edgeai.EdgeAiImpl.2
            @Override // com.ss.edgeai.remote.IRemoteService.ResponseCallback
            public void onError(Throwable th) {
            }

            @Override // com.ss.edgeai.remote.IRemoteService.ResponseCallback
            public void onSuccess(Response.ModelList modelList) {
                EdgeAiImpl.this.downloadModel(modelList, modelInfo);
            }
        });
    }

    public void unsubscribe(String str, EdgeAi.Callback callback) {
        List<EdgeAi.Callback> list = this.subscribers.get(str);
        if (list == null) {
            return;
        }
        list.remove(callback);
    }

    public void query(String str, EdgeAi.Callback callback) {
        EdgeAi.Result result = this.results.get(str);
        if (result == null) {
            result = new EdgeAi.Result(0.0f, (ModelInfo) null, (EdgeAi.Input) null, new EdgeAiException(3, "result not found"));
        }
        callback.onEdgeAiResult(result);
    }

    public void subscribe(String str, EdgeAi.Callback callback) {
        List<EdgeAi.Callback> linkedList = this.subscribers.get(str);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            this.subscribers.put(str, linkedList);
        }
        linkedList.add(callback);
    }

    private float[] inference(String str, EdgeAi.Input input) throws EdgeAiException {
        boolean zVideoEdgeAiInference;
        EdgeAiEngine edgeAiEngine = new EdgeAiEngine();
        if (edgeAiEngine.InitEdgeAi(str)) {
            float[] fArr = new float[input.data.size()];
            try {
                int i = input.shapeSize * input.rowCount;
                Iterator<EdgeAi.SingleInputData> it = input.data.iterator();
                int i2 = 0;
                while (true) {
                    int i3 = i2;
                    if (it.hasNext()) {
                        float[] fArr2 = it.next().processedValues;
                        if (i == fArr2.length) {
                            int i4 = input.rowCount;
                            if (i4 > 1) {
                                zVideoEdgeAiInference = edgeAiEngine.VideoEdgeAiInference(fArr2, input.shapeSize, i4);
                            } else {
                                zVideoEdgeAiInference = edgeAiEngine.VideoEdgeAiInference(fArr2, i);
                            }
                            if (zVideoEdgeAiInference) {
                                i2 = i3 + 1;
                                fArr[i3] = edgeAiEngine.GetEdgeAiOutput();
                            } else {
                                throw new EdgeAiException(7, "engine error");
                            }
                        } else {
                            throw new EdgeAiException(6, "input error");
                        }
                    } else {
                        return fArr;
                    }
                }
            } finally {
                edgeAiEngine.ReleaseEdgeAi();
            }
        } else {
            throw new EdgeAiException(7, "engine error");
        }
    }

    public void downloadModel(Response.ModelList modelList, final ModelInfo modelInfo) {
        String str;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        for (final Response.Model model : modelList.modelList) {
            this.portraitDao.addOrReplaceUserPortrait(this.registry.getUserId(), model.name, GsonProtectorUtils.toJson(this.gson, modelList.cloudInfoList));
            if (modelInfo == null || (str = modelInfo.modelVersion) == null || !str.equals(model.version) || !ModelUtil.isLocalModelReady(modelInfo)) {
                if (this.downloader == null) {
                    this.downloader = ModelDownloader.getSharedDownloader(this.fileDir);
                }
                this.downloader.download(model, new ModelDownloader.Callback() { // from class: com.ss.edgeai.EdgeAiImpl.3
                    @Override // com.ss.edgeai.download.ModelDownloader.Callback
                    public void onError(IOException iOException) {
                    }

                    @Override // com.ss.edgeai.download.ModelDownloader.Callback
                    public void onSuccess(String str2) {
                        String str3;
                        Response.Model model2 = model;
                        EdgeAiImpl.this.modelDao.addOrReplaceModelInfo(new ModelInfo(model2.name, str2, model2.version, model2.fileUrl.uri, jCurrentTimeMillis, 1, GsonProtectorUtils.toJson(EdgeAiImpl.this.gson, model2.schema)));
                        ModelInfo modelInfo2 = modelInfo;
                        if (modelInfo2 != null && (str3 = modelInfo2.modelPath) != null && !str2.equals(str3)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(modelInfo.modelPath));
                        }
                    }
                });
            }
        }
    }

    public void onEvent(String str, EventParams eventParams) throws EdgeAiException {
        final String str2;
        ApplogDatasource applogDatasource = this.applogDatasource;
        if (applogDatasource == null) {
            return;
        }
        applogDatasource.onEvent(str, eventParams);
        List<Response.TriggerEvent> list = this.triggerEvents.get(str);
        if (list == null) {
            return;
        }
        for (Response.TriggerEvent triggerEvent : list) {
            List<Response.EventFilter> list2 = triggerEvent.constraints;
            if (list2 != null) {
                for (Response.EventFilter eventFilter : list2) {
                    if (!eventParams.optString(eventFilter.name).equals(eventFilter.value)) {
                        break;
                    }
                }
            }
            EdgeAi.Input input = new EdgeAi.Input();
            input.name = triggerEvent.algorithmName;
            input.params = eventParams;
            if (TextUtils.isEmpty(triggerEvent.taskName)) {
                str2 = triggerEvent.algorithmName;
            } else {
                str2 = triggerEvent.taskName;
            }
            EdgeAi.Callback callback = new EdgeAi.Callback() { // from class: com.ss.edgeai.EdgeAiImpl.4
                @Override // com.ss.edgeai.EdgeAi.Callback
                public void onEdgeAiResult(EdgeAi.Result result) {
                    EdgeAiImpl.this.results.put(str2, result);
                    List<EdgeAi.Callback> list3 = EdgeAiImpl.this.subscribers.get(str2);
                    if (list3 == null) {
                        return;
                    }
                    Iterator<EdgeAi.Callback> it = list3.iterator();
                    while (it.hasNext()) {
                        it.next().onEdgeAiResult(result);
                    }
                }
            };
            EdgeAi.Result result = this.results.get(str2);
            if (result == null) {
                run(input, callback);
                return;
            }
            callback.onEdgeAiResult(result);
        }
    }

    public void run(EdgeAi.Input input, EdgeAi.Callback callback) throws EdgeAiException {
        String str;
        ModelInfo model;
        List<Response.ModelSchemaItem> list;
        Response.ModelSchemaIn modelSchemaIn;
        List<Response.ModelSchemaItem> list2;
        ModelInfo modelInfo = null;
        if (input != null && (str = input.name) != null) {
            try {
                model = getModel(str);
            } catch (EdgeAiException e) {
                e = e;
            } catch (RuntimeException e2) {
                e = e2;
            }
            try {
                if (ModelUtil.isLocalModelReady(model)) {
                    if (input.data == null) {
                        PortraitInfo userPortrait = this.portraitDao.getUserPortrait(this.registry.getUserId(), input.name);
                        if (userPortrait != null && userPortrait.content != null) {
                            list = (List) GsonProtectorUtils.fromJson(this.gson, userPortrait.content, new TypeToken<ArrayList<Response.ModelSchemaItem>>() { // from class: com.ss.edgeai.EdgeAiImpl.1
                            }.getType());
                        } else {
                            requestModelInfo(input.name, model);
                            list = null;
                        }
                        Response.ModelSchema modelSchema = (Response.ModelSchema) GsonProtectorUtils.fromJson(this.gson, model.modelSchema, Response.ModelSchema.class);
                        if (modelSchema != null && (modelSchemaIn = modelSchema.in) != null && (list2 = modelSchemaIn.keyList) != null && !list2.isEmpty()) {
                            HashMap map = new HashMap();
                            if (list != null) {
                                for (Response.ModelSchemaItem modelSchemaItem : list) {
                                    map.put(modelSchemaItem.key, modelSchemaItem);
                                }
                            }
                            fillInputs(input, modelSchema, map);
                            InputPreprocessUtil.process(input, modelSchema.in.preprocess);
                        } else {
                            throw new EdgeAiException(6, "schema is null");
                        }
                    }
                    try {
                        callback.onEdgeAiResult(new EdgeAi.Result(inference(model.modelPath, input), model, input, (EdgeAiException) null));
                        if (this.modelDao.shouldUpdate(input.name)) {
                            this.modelDao.updateLastUpdateCheck(input.name);
                            requestModelInfo(input.name, model);
                            return;
                        }
                        return;
                    } catch (EdgeAiException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.edg.edg1", "ru", "com/ss/edgeai/EdgeAiException", ProfileManager.VERSION);
                        callback.onEdgeAiResult(new EdgeAi.Result(-1.0f, model, input, e3));
                        return;
                    }
                }
                throw new EdgeAiException(1, "model not exist");
            } catch (EdgeAiException e4) {
                e = e4;
                modelInfo = model;
                CatcherTrace.reportThrowable(e, "c.s.edg.edg1", "ru", "com/ss/edgeai/EdgeAiException", ProfileManager.VERSION);
                callback.onEdgeAiResult(new EdgeAi.Result(-1.0f, modelInfo, input, e));
                requestModelInfo(input.name, modelInfo);
                return;
            } catch (RuntimeException e5) {
                e = e5;
                modelInfo = model;
                CatcherTrace.reportThrowable(e, "c.s.edg.edg1", "ru", "java/lang/RuntimeException", ProfileManager.VERSION);
                callback.onEdgeAiResult(new EdgeAi.Result(-1.0f, modelInfo, input, new EdgeAiException(6, "schema format is error")));
                requestModelInfo(input.name, modelInfo);
                return;
            }
        }
        callback.onEdgeAiResult(new EdgeAi.Result(-1.0f, (ModelInfo) null, input, new EdgeAiException(6, "input is null")));
    }

    public EdgeAiImpl(Context context, EdgeAiRegistry edgeAiRegistry, IRemoteService iRemoteService) {
        this.context = context;
        this.registry = edgeAiRegistry;
        this.service = iRemoteService;
        Executors.ai().execute(new Runnable() { // from class: X.1G8d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$0();
            }
        });
    }

    private void fillInputs(EdgeAi.Input input, Response.ModelSchema modelSchema, Map<String, Response.ModelSchemaItem> map) throws NumberFormatException, EdgeAiException {
        Float value;
        input.data = new ArrayList();
        EdgeAi.SingleInputData singleInputData = new EdgeAi.SingleInputData();
        input.data.add(singleInputData);
        int size = modelSchema.in.keyList.size();
        float[] fArr = new float[size];
        String[] strArr = new String[modelSchema.in.keyList.size()];
        input.shapeSize = size;
        int i = 0;
        EdgeAiException edgeAiException = null;
        for (Response.ModelSchemaItem modelSchemaItem : modelSchema.in.keyList) {
            if (modelSchemaItem.valueSource == 0) {
                Response.ModelSchemaItem modelSchemaItem2 = map.get(modelSchemaItem.key);
                if (modelSchemaItem2 != null && !TextUtils.isEmpty(modelSchemaItem2.value)) {
                    try {
                        value = Float.valueOf(modelSchemaItem2.value);
                        if (value != null) {
                            fArr[i] = value.floatValue();
                            break;
                        }
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.s.edg.edg1", "fil1inp2", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        throw new EdgeAiException(5, e.getMessage());
                    }
                }
                if (!modelSchemaItem.required && edgeAiException == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("missing input: ");
                    sb.append(modelSchemaItem.key);
                    edgeAiException = new EdgeAiException(8, StringBuilderCache.release(sb));
                }
            } else {
                ApplogDatasource applogDatasource = this.applogDatasource;
                if ((applogDatasource == null || (value = applogDatasource.getValue(modelSchemaItem.key, input.params)) == null) && (value = this.builtinDatasource.getValue(modelSchemaItem.key, input.params)) == null) {
                    Iterator<Datasource> it = this.datasources.iterator();
                    while (it.hasNext()) {
                        value = it.next().getValue(modelSchemaItem.key, input.params);
                        if (value != null) {
                        }
                    }
                    if (!modelSchemaItem.required) {
                    }
                }
                fArr[i] = value.floatValue();
                break;
                break;
            }
            strArr[i] = modelSchemaItem.key;
            i++;
        }
        singleInputData.originValues = fArr;
        input.inputNames = strArr;
        if (edgeAiException != null) {
            throw edgeAiException;
        }
    }
}

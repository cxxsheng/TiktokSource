package com.ss.edgeai.datasource;

import com.ss.edgeai.Datasource;
import com.ss.edgeai.applog.ApplogEventProcessor;
import com.ss.edgeai.applog.Result;
import com.ss.edgeai.utils.EventParams;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes47.dex */
public class ApplogDatasource implements Datasource, ApplogReceiver {
    public final ApplogEventProcessor processor;
    public final Map<String, Float> values = new HashMap();

    @Override // com.ss.edgeai.Datasource
    public String getScope() {
        return null;
    }

    public ApplogDatasource(ApplogEventProcessor applogEventProcessor) {
        this.processor = applogEventProcessor;
    }

    @Override // com.ss.edgeai.Datasource
    public Float getValue(String str, EventParams eventParams) {
        return this.values.get(str);
    }

    @Override // com.ss.edgeai.datasource.ApplogReceiver
    public void onEvent(String str, EventParams eventParams) {
        for (Result result : this.processor.process(str, eventParams, this.values)) {
            this.values.put(result.name, Float.valueOf(result.value));
        }
    }
}

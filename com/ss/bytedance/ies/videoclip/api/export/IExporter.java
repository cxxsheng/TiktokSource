package com.ss.bytedance.ies.videoclip.api.export;

/* loaded from: classes8.dex */
public interface IExporter {
    void cancelExport();

    void export(ExportConfigProxy exportConfigProxy, ExportCallbackHandlerProxy exportCallbackHandlerProxy);
}

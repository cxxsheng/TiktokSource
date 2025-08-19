package com.bytedance.ies.android.loki_api.component.config;

/* loaded from: classes40.dex */
public interface ILokiUGenTrackListener {
    void onTemplateDrawReady();

    void onTemplateLayoutReady();

    void onTemplateLayoutStart();

    void onTemplateMeasureReady();

    void onTemplateMeasureStart();

    void onTemplateParseBegin();

    void onTemplateParserEnd();

    void onTemplateRenderBegin();

    void onTemplateRenderEnd(Integer num, String str);
}

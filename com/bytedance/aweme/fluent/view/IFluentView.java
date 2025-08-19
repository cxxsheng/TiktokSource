package com.bytedance.aweme.fluent.view;

/* loaded from: classes37.dex */
public interface IFluentView {
    Long createCost();

    long drawCost();

    Integer drawCount();

    FluentCostComponent getMFluentCostComponent();

    String getParentName();

    String getViewName();

    boolean hasVisibled();

    long layoutCost();

    Integer layoutCount();

    long measureCost();

    Integer measureCount();

    void setMFluentCostComponent(FluentCostComponent fluentCostComponent);

    void setParentName(String str);

    void setViewName(String str);
}

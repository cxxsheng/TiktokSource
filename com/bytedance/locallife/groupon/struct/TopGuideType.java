package com.bytedance.locallife.groupon.struct;

import X.C981040bWl;

/* loaded from: classes17.dex */
public enum TopGuideType {
    GuideTypeUnknown(0),
    GuideTypeSnackBar(1),
    GuideTypeBottomPanel(2),
    GuideTypeFeedCard(3),
    GuideTypeDialog(4),
    GuideTypeEnhanceSnackBar(5);

    public static final C981040bWl Companion = new Object() { // from class: X.0bWl
    };
    public final int value;

    public final int getValue() {
        return this.value;
    }

    TopGuideType(int i) {
        this.value = i;
    }
}

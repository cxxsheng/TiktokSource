package com.ss.android.ugc.aweme.innerpush.api.request;

/* loaded from: classes44.dex */
public final class InnerPushPriorityMapper {
    public static final InnerPushPriorityMapper INSTANCE = new InnerPushPriorityMapper();

    public final InnerPushPriority map(int i) {
        InnerPushPriority innerPushPriority = InnerPushPriority.PriorityMin;
        if (i != innerPushPriority.getValue()) {
            InnerPushPriority innerPushPriority2 = InnerPushPriority.Priority20;
            if (i != innerPushPriority2.getValue()) {
                innerPushPriority2 = InnerPushPriority.Priority30;
                if (i != innerPushPriority2.getValue()) {
                    innerPushPriority2 = InnerPushPriority.Priority40;
                    if (i != innerPushPriority2.getValue()) {
                        innerPushPriority2 = InnerPushPriority.Priority50;
                        if (i != innerPushPriority2.getValue()) {
                            innerPushPriority2 = InnerPushPriority.Priority60;
                            if (i != innerPushPriority2.getValue()) {
                                innerPushPriority2 = InnerPushPriority.Priority70;
                                if (i != innerPushPriority2.getValue()) {
                                    innerPushPriority2 = InnerPushPriority.Priority80;
                                    if (i != innerPushPriority2.getValue()) {
                                        innerPushPriority2 = InnerPushPriority.Priority90;
                                        if (i != innerPushPriority2.getValue()) {
                                            innerPushPriority2 = InnerPushPriority.PriorityMax;
                                            if (i == innerPushPriority2.getValue()) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return innerPushPriority2;
        }
        return innerPushPriority;
    }
}

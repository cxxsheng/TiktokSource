package com.bytedance.im.core.model;

import java.util.List;

/* loaded from: classes37.dex */
public interface IReadInfoUpdateListener {

    public static final class Companion {
        static {
            new Companion();
        }
    }

    void onConReadInfoUpdate(List<String> list);

    void onQueryRadInfo();
}

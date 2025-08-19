package com.ss.android.ugc.aweme.im.service.model;

import X.InterfaceC1838970xqW;
import android.content.Context;
import android.view.View;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class EnterRelationEntrance implements Serializable {
    public final Map<String, String> mobExt;
    public final String tips;

    public void clickEntrance(Context context, View view, InterfaceC1838970xqW interfaceC1838970xqW) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public abstract View getContentView(Context context, InterfaceC1838970xqW interfaceC1838970xqW);

    public final Map<String, String> getMobExt() {
        return this.mobExt;
    }

    public final String getTips() {
        return this.tips;
    }

    public EnterRelationEntrance() {
        this(null, null);
    }

    public EnterRelationEntrance(Map<String, String> map, String str) {
        this.mobExt = map;
        this.tips = str;
    }
}

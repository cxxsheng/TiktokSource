package com.tt.miniapp.ad.model;

import android.view.View;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class AbsFlowAdResult {
    public final String adUnitId;
    public final Source source;
    public final AdType type;
    public final View view;

    public abstract void onDismiss();

    public abstract void onShow();

    public abstract void onThemeChange(Map<String, String> map);

    public abstract void release();

    /* loaded from: classes40.dex */
    public enum Source {
        PRELOAD("preload"),
        REQUEST("request");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        Source(String str) {
            this.value = str;
        }
    }

    public String getAdUnitId() {
        return this.adUnitId;
    }

    public Source getSource() {
        return this.source;
    }

    public AdType getType() {
        return this.type;
    }

    public View getView() {
        return this.view;
    }

    public AbsFlowAdResult(String adUnitId, AdType type, Source source, View view) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(view, "view");
        this.adUnitId = adUnitId;
        this.type = type;
        this.source = source;
        this.view = view;
    }
}

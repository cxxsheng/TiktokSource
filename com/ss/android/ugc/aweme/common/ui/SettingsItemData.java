package com.ss.android.ugc.aweme.common.ui;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SettingsItemData {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final View.OnClickListener LJ;

    public static class Builder {
        public int LIZJ;
        public View.OnClickListener LJ;
        public final String LIZ = "";
        public String LIZIZ = "";
        public int LIZLLL = -1;

        public final SettingsItemData build() {
            return new SettingsItemData(this);
        }

        public final Builder withItemValue(int i) {
            this.LIZLLL = i;
            return this;
        }

        public final Builder withViewId(int i) {
            this.LIZJ = i;
            return this;
        }

        public final Builder withItemOnClickListener(View.OnClickListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.LJ = listener;
            return this;
        }

        public final Builder withTitle(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.LIZIZ = title;
            return this;
        }
    }

    public SettingsItemData(Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZLLL = -1;
        this.LIZ = builder.LIZ;
        this.LIZIZ = builder.LIZIZ;
        this.LIZJ = builder.LIZJ;
        this.LIZLLL = builder.LIZLLL;
        this.LJ = builder.LJ;
    }
}

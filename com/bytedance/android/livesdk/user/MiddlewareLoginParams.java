package com.bytedance.android.livesdk.user;

import android.os.Bundle;

/* loaded from: classes25.dex */
public class MiddlewareLoginParams {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Bundle LJI;
    public final String LJII;

    public String getActionType() {
        return this.LJFF;
    }

    public Bundle getBundle() {
        return this.LJI;
    }

    public String getEnterFrom() {
        return this.LJ;
    }

    public String getEnterMethod() {
        return this.LJII;
    }

    public int getFromType() {
        return this.LIZJ;
    }

    public String getImageUrl() {
        return this.LIZIZ;
    }

    public String getMsg() {
        return this.LIZ;
    }

    public String getSource() {
        return this.LIZLLL;
    }

    public static class Builder {
        public int LIZJ;
        public String LIZ = "";
        public String LIZIZ = "";
        public String LIZLLL = "";
        public String LJ = "";
        public String LJFF = "";
        public String LJI = "";
        public Bundle LJII = new Bundle();

        public MiddlewareLoginParams build() {
            return new MiddlewareLoginParams(this);
        }

        public Builder setActionType(String str) {
            this.LJI = str;
            return this;
        }

        public Builder setBundle(Bundle bundle) {
            this.LJII = bundle;
            return this;
        }

        public Builder setEnterFrom(String str) {
            this.LJ = str;
            return this;
        }

        public Builder setEnterMethod(String str) {
            this.LJFF = str;
            return this;
        }

        public Builder setFromType(int i) {
            this.LIZJ = i;
            return this;
        }

        public Builder setImageUrl(String str) {
            this.LIZIZ = str;
            return this;
        }

        public Builder setMsg(String str) {
            this.LIZ = str;
            return this;
        }

        public Builder setSource(String str) {
            this.LIZLLL = str;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public MiddlewareLoginParams(Builder builder) {
        this.LIZ = builder.LIZ;
        this.LIZIZ = builder.LIZIZ;
        this.LIZJ = builder.LIZJ;
        this.LIZLLL = builder.LIZLLL;
        this.LJ = builder.LJ;
        this.LJFF = builder.LJI;
        this.LJI = builder.LJII;
        this.LJII = builder.LJFF;
    }
}

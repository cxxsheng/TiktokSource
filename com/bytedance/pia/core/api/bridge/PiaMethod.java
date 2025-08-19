package com.bytedance.pia.core.api.bridge;

import X.C1G1G;
import X.C1GD2;

/* loaded from: classes47.dex */
public final class PiaMethod<Params, Result> {
    public final String LIZ;
    public final Scope LIZIZ;
    public final C1G1G<C1GD2<Params, Result>> LIZJ;

    public enum Scope {
        Worker,
        Render,
        All
    }

    public static class Error extends RuntimeException {
        public final int code;

        public int getCode() {
            return this.code;
        }

        public Error() {
            this("");
        }

        public Error(String str) {
            this(0, str);
        }

        public Error(int i) {
            this(i, "");
        }

        public Error(int i, String str) {
            super(str);
            this.code = i;
        }
    }

    public static class SettingDisableError extends Error {
        public SettingDisableError() {
            super(-6, "Disable by settings.");
        }
    }

    /* loaded from: classes26.dex */
    public static class UnregisteredError extends Error {
        public UnregisteredError() {
            this("");
        }

        public UnregisteredError(String str) {
            super(-2, str);
        }
    }

    public static class InvalidParamsError extends Error {
        public InvalidParamsError() {
            this("");
        }

        public InvalidParamsError(String str) {
            super(-3, str);
        }
    }

    public static class InvalidResultError extends Error {
        public InvalidResultError() {
            this("");
        }

        public InvalidResultError(String str) {
            super(-4, str);
        }
    }

    public PiaMethod(String str, C1G1G<C1GD2<Params, Result>> c1g1g) {
        this(str, Scope.Worker, c1g1g);
    }

    public PiaMethod(String str, Scope scope, C1G1G<C1GD2<Params, Result>> c1g1g) {
        this.LIZ = str;
        this.LIZIZ = scope;
        this.LIZJ = c1g1g;
    }
}

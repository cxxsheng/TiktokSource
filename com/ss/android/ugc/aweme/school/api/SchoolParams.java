package com.ss.android.ugc.aweme.school.api;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes18.dex */
public final class SchoolParams {
    public final String LIZ;
    public final String LIZIZ;
    public final Context LIZJ;
    public final Aweme LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final boolean LJI;
    public final Integer LJII;
    public final Function0<Unit> LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;
    public final Function0<Unit> LJIIJ;

    public static final class Builder {
        public String LIZ;
        public String LIZIZ;
        public Context LIZJ;
        public Aweme LIZLLL;
        public boolean LJ;
        public String LJFF;
        public boolean LJI;
        public Integer LJII;
        public Function0<Unit> LJIIIIZZ;
        public Function0<Unit> LJIIIZ;
        public Function0<Unit> LJIIJ;

        public final SchoolParams build() {
            return new SchoolParams(this);
        }

        public final Builder btnText(String str) {
            this.LJFF = str;
            return this;
        }

        public final Builder context(Context context) {
            this.LIZJ = context;
            return this;
        }

        public final Builder enterFrom(String str) {
            this.LIZ = str;
            return this;
        }

        public final Builder enterMethod(String str) {
            this.LIZIZ = str;
            return this;
        }

        public final Builder fromBlock(boolean z) {
            this.LJ = z;
            return this;
        }

        public final Builder needHint(boolean z) {
            this.LJI = z;
            return this;
        }

        public final Builder onFailed(Function0<Unit> function0) {
            this.LJIIIZ = function0;
            return this;
        }

        public final Builder onSuccess(Function0<Unit> function0) {
            this.LJIIIIZZ = function0;
            return this;
        }
    }

    public SchoolParams(Builder builder) {
        this.LIZ = builder.LIZ;
        this.LIZIZ = builder.LIZIZ;
        this.LIZJ = builder.LIZJ;
        this.LIZLLL = builder.LIZLLL;
        this.LJ = builder.LJ;
        this.LJFF = builder.LJFF;
        this.LJI = builder.LJI;
        this.LJII = builder.LJII;
        this.LJIIIIZZ = builder.LJIIIIZZ;
        this.LJIIIZ = builder.LJIIIZ;
        this.LJIIJ = builder.LJIIJ;
    }
}

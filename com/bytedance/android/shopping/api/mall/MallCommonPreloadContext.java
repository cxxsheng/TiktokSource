package com.bytedance.android.shopping.api.mall;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* loaded from: classes7.dex */
public final class MallCommonPreloadContext {
    public static final /* synthetic */ int LJII = 0;
    public final Context LIZ;
    public final Context LIZIZ;
    public final String LIZJ = "homepage_cache";
    public final String LIZLLL = "xtab_homepage";
    public final String LJ;
    public final ExecutorService LJFF;
    public final String LJI;

    public static final class Companion {
    }

    public MallCommonPreloadContext(Context context, Context context2, String str, ExecutorService executorService, String str2) {
        this.LIZ = context;
        this.LIZIZ = context2;
        this.LJ = str;
        this.LJFF = executorService;
        this.LJI = str2;
    }
}

package com.ss.android.ugc.aweme.app.launch;

import X.C1256960ihn;
import android.content.Context;
import com.ss.android.ugc.aweme.application.BaseTaskInitProvider;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class AppInitProvider extends BaseTaskInitProvider {
    public static final C1256960ihn Companion = new C1256960ihn();
    public static final AtomicBoolean hasRun = new AtomicBoolean(false);

    @JvmStatic
    public static final void provideTasks(Context context, Context context2) {
        Companion.getClass();
        C1256960ihn.LIZ(context, context2);
    }

    private final Context ensureContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new NullPointerException("context == null");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context contextEnsureContext = ensureContext();
        Context applicationContext = contextEnsureContext.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        Companion.getClass();
        C1256960ihn.LIZ(applicationContext, contextEnsureContext);
        return true;
    }
}

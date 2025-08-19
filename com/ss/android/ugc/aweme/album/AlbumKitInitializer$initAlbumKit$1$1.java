package com.ss.android.ugc.aweme.album;

import android.app.Application;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes32.dex */
public /* synthetic */ class AlbumKitInitializer$initAlbumKit$1$1 extends FunctionReferenceImpl implements Function0<Application> {
    public static final AlbumKitInitializer$initAlbumKit$1$1 INSTANCE = new AlbumKitInitializer$initAlbumKit$1$1();

    public AlbumKitInitializer$initAlbumKit$1$1() {
        super(0, ApplicationHolder.class, "getApplication", "getApplication()Landroid/app/Application;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Application invoke() {
        return ApplicationHolder.getApplication();
    }
}

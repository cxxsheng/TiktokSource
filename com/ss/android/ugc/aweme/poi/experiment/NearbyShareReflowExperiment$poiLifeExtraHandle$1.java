package com.ss.android.ugc.aweme.poi.experiment;

import android.net.Uri;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public /* synthetic */ class NearbyShareReflowExperiment$poiLifeExtraHandle$1 extends FunctionReferenceImpl implements Function1<Uri, String> {
    public NearbyShareReflowExperiment$poiLifeExtraHandle$1(Object obj) {
        super(1, obj, NearbyShareReflowExperiment.class, "getPoiLifeExtraInfo", "getPoiLifeExtraInfo(Landroid/net/Uri;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(Uri p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return p0.getQueryParameter("life_extra_info");
    }
}

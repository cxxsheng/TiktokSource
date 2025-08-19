package com.ss.android.ugc.aweme.poi.experiment;

import android.net.Uri;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public /* synthetic */ class NearbyShareReflowExperiment$goodsLifeExtraHandle$1 extends FunctionReferenceImpl implements Function1<Uri, String> {
    public NearbyShareReflowExperiment$goodsLifeExtraHandle$1(Object obj) {
        super(1, obj, NearbyShareReflowExperiment.class, "getGoodsLifeExtraInfo", "getGoodsLifeExtraInfo(Landroid/net/Uri;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(Uri p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        String queryParameter = p0.getQueryParameter("h5_common_extra");
        if (queryParameter == null) {
            return null;
        }
        return new JSONObject(queryParameter).optString("life_extra_info");
    }
}

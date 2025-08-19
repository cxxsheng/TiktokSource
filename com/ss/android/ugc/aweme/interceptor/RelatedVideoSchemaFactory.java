package com.ss.android.ugc.aweme.interceptor;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.RelatedVideoEnterParams;
import com.ss.android.ugc.aweme.model.router.LongVideoRelatedParams;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RelatedVideoSchemaFactory {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(405));

    @JvmStatic
    public static final boolean LIZ(RouteIntent routeIntent, Function1<? super RelatedVideoEnterParams, Unit> onBuildSuccess) {
        Uri uri;
        boolean z;
        String awemeId;
        Set<String> queryParameterNames;
        Intrinsics.checkNotNullParameter(onBuildSuccess, "onBuildSuccess");
        System.currentTimeMillis();
        Object objFromJson = null;
        if (routeIntent == null) {
            uri = null;
        } else {
            try {
                uri = routeIntent.getUri();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int2.rel32", "buenp", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        JsonObject jsonObject = new JsonObject();
        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null) {
            for (String str : queryParameterNames) {
                jsonObject.addProperty(str, uri.getQueryParameter(str));
            }
        }
        Lazy lazy = LIZ;
        objFromJson = ((Gson) lazy.getValue()).fromJson((JsonElement) jsonObject, (Class<Object>) RelatedVideoEnterParams.class);
        LongVideoRelatedParams longVideoRelatedParams = (LongVideoRelatedParams) ((Gson) lazy.getValue()).fromJson((JsonElement) jsonObject, LongVideoRelatedParams.class);
        RelatedVideoEnterParams relatedVideoEnterParams = (RelatedVideoEnterParams) objFromJson;
        LongVideoRelatedParams longVideoRelatedParamsLJFF = ((RelatedVideoEnterParams) objFromJson).LJFF();
        if (longVideoRelatedParamsLJFF != null) {
            Intrinsics.checkNotNull(longVideoRelatedParams);
            longVideoRelatedParamsLJFF.LIZIZ(longVideoRelatedParams);
            longVideoRelatedParams = longVideoRelatedParamsLJFF;
        }
        relatedVideoEnterParams.LJIILLIIL(longVideoRelatedParams);
        RelatedVideoEnterParams relatedVideoEnterParams2 = (RelatedVideoEnterParams) objFromJson;
        boolean z2 = false;
        if (relatedVideoEnterParams2 != null) {
            String strLJ = relatedVideoEnterParams2.LJ();
            if (strLJ != null && strLJ.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            boolean z3 = !z;
            String strLIZ = relatedVideoEnterParams2.LIZ();
            if ((strLIZ != null && strLIZ.length() != 0) || ((awemeId = relatedVideoEnterParams2.getAwemeId()) != null && awemeId.length() != 0)) {
                z2 = z3;
            }
            onBuildSuccess.invoke(relatedVideoEnterParams2);
        }
        return z2;
    }
}

package com.ss.android.ugc.aweme.deeplink.route;

import X.C284950AzS;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.deeplink.IntentWriteProxy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class EmojiResourceDetailDeeplinkRoute extends BaseDeeplinkRouter {
    public static final C284950AzS Companion = new Object() { // from class: X.0AzS
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("EmojiResourceDetailDeeplinkRoute", "com.ss.android.ugc.aweme.emoji.store.detail.EmojiResourcesDetailActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "EmojiResourceDetailDeeplinkRoute";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return new DeeplinkHandlerV2() { // from class: X.0AzR
            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final String selectTag(Context context, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "EmojiResourceDetailDeeplinkRoute";
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final Bundle buildExtra(Context context, Map<String, ? extends Object> params, String tag, IntentWriteProxy intentWriteProxy) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(intentWriteProxy, "intentWriteProxy");
                Bundle bundle = new Bundle();
                bundle.putString("id", DeeplinkUtilsKt.LIZ(params, "id"));
                return bundle;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        if (uri == null) {
            return super.parseParamsFromUri(uri);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        safelyPutValue(linkedHashMap, "id", uri.getQueryParameter("id"));
        return linkedHashMap;
    }
}

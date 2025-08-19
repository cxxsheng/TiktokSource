package com.ss.android.ugc.aweme.deeplink.route;

import X.C819280VyF;
import X.C819290VyG;
import android.net.Uri;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

/* loaded from: classes13.dex */
public final class ImGroupCommandInviteRoute extends BaseDeeplinkRouter {
    public static final C819290VyG Companion = new Object() { // from class: X.0VyG
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ImGroupCommandInviteRoute", "com.ss.android.ugc.aweme.im.group.impl.business.join.router.GroupJoinDialogActivity"));
    public final Lazy handler$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(441));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "ImGroupCommandInviteRoute";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler, reason: collision with other method in class */
    public DeeplinkHandlerV2 mo820getHandler() {
        return getHandler();
    }

    private final C819280VyF getHandler() {
        return (C819280VyF) this.handler$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        if (uri == null) {
            return super.parseParamsFromUri(uri);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        safelyPutValue(linkedHashMap, "biz_ext", uri.getQueryParameter("biz_ext"));
        safelyPutValue(linkedHashMap, "source_type", uri.getQueryParameter("source_type"));
        return linkedHashMap;
    }
}

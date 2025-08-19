package com.bytedance.widget.template;

import X.C441110HBi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class WidgetProcessSPHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(125));

    /* loaded from: classes19.dex */
    public enum State {
        LOGIN_STATE("login_state"),
        TEEN_MODE("teen_mode_state"),
        GUEST_MODE("guest_mode_state"),
        PERSONAL_RECOMMEND_STATE("personal_recommend_on"),
        LAST_REQUEST_TIME("last_request_time"),
        SYSTEM_GUIDE_STRATEGY("system_guide_strategy"),
        APP_WIDGET_DETAIL("app_widget_detail"),
        SEARCH_WIDGET_STRATEGY("search_widget_strategy"),
        SEARCH_UPDATE_INTERVAL("search_update_interval"),
        SEARCH_ENABLE_UPDATE_BY_CLICKED("search_enable_update_by_clicked"),
        SEARCH_WIDGET_GUESS_WORDS_CACHE("search_widget_guess_words_cache"),
        HTTP_COMMON_PARAMS("http_common_params"),
        XX_TT_TOKEN("xx_tt_token"),
        SDK_VERSION("sdk_version");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        State(String str) {
            this.value = str;
        }
    }

    public static C441110HBi LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-sharedPreferences>(...)");
        return (C441110HBi) value;
    }
}

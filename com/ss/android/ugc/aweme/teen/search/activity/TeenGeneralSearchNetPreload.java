package com.ss.android.ugc.aweme.teen.search.activity;

import X.C0M1M;
import X.C1233480i5v;
import X.InterfaceC1882210yyG;
import Y.AConsumerS115S0100000_28;
import android.os.Bundle;
import com.ss.android.ugc.aweme.teen.search.api.TeenSearchApi;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam;
import com.ss.android.ugc.aweme.teen.search.general.SearchGeneralUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.io.IOException;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class TeenGeneralSearchNetPreload implements InterfaceC1882210yyG<Object, Unit> {
    @Override // X.InterfaceC1882230yyI
    public boolean enable(Bundle bundle) {
        return true;
    }

    @Override // X.InterfaceC1882210yyG
    public C1233480i5v getPreloadStrategy() {
        return C0M1M.LIZ();
    }

    @Override // X.InterfaceC1882210yyG
    public boolean handleException(IOException iOException) throws IOException {
        throw iOException;
    }

    @Override // X.InterfaceC1882210yyG
    public /* bridge */ /* synthetic */ Unit preload(Bundle bundle, Function1<? super Class<Object>, ? extends Object> function1) {
        preload2(bundle, function1);
        return Unit.INSTANCE;
    }

    /* renamed from: preload, reason: avoid collision after fix types in other method */
    public void preload2(Bundle bundle, Function1<? super Class<Object>, ? extends Object> create) {
        Serializable serializable;
        TeenSearchRequestParam teenSearchRequestParam;
        String keyword;
        String string;
        Intrinsics.checkNotNullParameter(create, "create");
        String searchMethod = null;
        if (bundle != null) {
            serializable = bundle.getSerializable("key_search_request_param");
        } else {
            serializable = null;
        }
        if (serializable instanceof TeenSearchRequestParam) {
            teenSearchRequestParam = (TeenSearchRequestParam) serializable;
        } else {
            teenSearchRequestParam = null;
        }
        if (bundle != null) {
            keyword = bundle.getString("word");
        } else {
            keyword = null;
        }
        if (!StringUtilsKt.isNonNullOrEmpty(keyword) || Intrinsics.areEqual("null", keyword)) {
            if (teenSearchRequestParam != null) {
                keyword = teenSearchRequestParam.getKeyword();
            } else {
                return;
            }
        }
        if (keyword != null && (string = StringsKt__StringsKt.trim((CharSequence) keyword).toString()) != null && string.length() != 0) {
            Object value = TeenSearchApi.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            TeenSearchApi.ITeenSearchApi iTeenSearchApi = (TeenSearchApi.ITeenSearchApi) value;
            Intrinsics.checkNotNull(keyword);
            Lazy lazy = SearchGeneralUtils.LIZ;
            if (teenSearchRequestParam != null) {
                searchMethod = teenSearchRequestParam.getSearchMethod();
            }
            iTeenSearchApi.requestSearchGeneralList(keyword, 0, 10, "", 1, Integer.valueOf(SearchGeneralUtils.LIZJ(searchMethod)), SearchGeneralUtils.LIZIZ(true), 1).subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS386S0000000_28.get$arr$(195), 123), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(570), 123));
        }
    }
}

package com.ss.android.ugc.aweme.lvideo.theater.preload;

import X.C0M1M;
import X.C1233480i5v;
import X.C1349640l7H;
import X.InterfaceC1882210yyG;
import Y.AActionS295S0000000_28;
import Y.AConsumerS115S0100000_28;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.lvideo.theater.model.PageEntityType;
import com.ss.android.ugc.aweme.lvideo.theater.preload.PreloadApi;
import com.ss.android.ugc.aweme.ml.video.ab.LongVideoPreloadExperiment;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class EntityPreRequest implements InterfaceC1882210yyG<Object, Unit> {
    public static final C1349640l7H Companion = new Object() { // from class: X.0l7H
    };

    @Override // X.InterfaceC1882210yyG
    public C1233480i5v getPreloadStrategy() {
        return C0M1M.LIZ();
    }

    @Override // X.InterfaceC1882210yyG
    public boolean handleException(IOException iOException) throws IOException {
        throw iOException;
    }

    @Override // X.InterfaceC1882230yyI
    public boolean enable(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return LongVideoPreloadExperiment.LIZ();
    }

    @Override // X.InterfaceC1882210yyG
    public /* bridge */ /* synthetic */ Unit preload(Bundle bundle, Function1<? super Class<Object>, ? extends Object> function1) {
        preload2(bundle, function1);
        return Unit.INSTANCE;
    }

    /* renamed from: preload, reason: avoid collision after fix types in other method */
    public void preload2(Bundle bundle, Function1<? super Class<Object>, ? extends Object> create) {
        Intrinsics.checkNotNullParameter(create, "create");
        if (bundle == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        PageEntityType pageEntityType = PageEntityType.Channel;
        String string = bundle.getString("channel_id", null);
        String str = "";
        if (string == null) {
            string = "";
        }
        String string2 = bundle.getString("page_id", null);
        if (string2 != null) {
            pageEntityType = PageEntityType.Page;
        } else {
            string2 = string;
        }
        int i = bundle.getInt("theater_from", 0);
        String string3 = bundle.getString(Scene.SCENE_SERVICE, "");
        if (string3 != null) {
            str = string3;
        }
        PreloadApi.Api api = (PreloadApi.Api) PreloadApi.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(api, "<get-api>(...)");
        api.preloadEntity(string2, pageEntityType.getValue(), 20, 0, Integer.valueOf(i), str).subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS356S0000000_4.get$arr$(432), 59), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(436), 59), new AActionS295S0000000_28(0));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EntityPreRequest method end! cost:");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        StringBuilderCache.release(sb);
    }
}

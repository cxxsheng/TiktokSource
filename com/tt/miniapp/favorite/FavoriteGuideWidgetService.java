package com.tt.miniapp.favorite;

import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.tt.frontendapiinterface.ApiResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class FavoriteGuideWidgetService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public abstract void dismissAll();

    public abstract void dismissFavoriteGuide(int i);

    public abstract ApiResult show(Activity activity, FavoriteGuideModel favoriteGuideModel);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoriteGuideWidgetService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}

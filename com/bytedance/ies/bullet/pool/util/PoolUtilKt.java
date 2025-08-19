package com.bytedance.ies.bullet.pool.util;

import X.C1509930pHo;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.base.CacheItem;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.ies.bullet.service.base.Event;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PoolUtilKt {
    public static final void removeParent(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        withParent(view, new ALambdaS888S0100000_4(view, 89));
    }

    public static final BulletContainerView toBulletView(View view) {
        if (view == null || !(view instanceof BulletContainerView)) {
            return null;
        }
        return (BulletContainerView) view;
    }

    public static final Event transform(CacheItem cacheItem) {
        Intrinsics.checkNotNullParameter(cacheItem, "<this>");
        return new Event(cacheItem.getOriginSchema(), cacheItem.getUniqueSchema(), cacheItem.getCacheType());
    }

    public static final boolean replaceView(View view, View originView) {
        Intrinsics.checkNotNullParameter(originView, "originView");
        return replaceView(view, originView, false, false);
    }

    public static final void setBaseContext(BulletContainerView bulletContainerView, Context context) {
        MutableContextWrapper mutableContextWrapper;
        Intrinsics.checkNotNullParameter(bulletContainerView, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = bulletContainerView.getContext();
        if (context2 != null && (context2 instanceof MutableContextWrapper) && (mutableContextWrapper = (MutableContextWrapper) context2) != null) {
            mutableContextWrapper.setBaseContext(context);
        }
    }

    public static final void setCacheType(BulletContainerView bulletContainerView, CacheType cacheType) {
        BulletContainerContext containerContext;
        Intrinsics.checkNotNullParameter(bulletContainerView, "<this>");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        BulletContext bulletContext = bulletContainerView.getBulletContext();
        if (bulletContext != null && (containerContext = bulletContext.getContainerContext()) != null) {
            containerContext.setCacheType(cacheType);
        }
    }

    public static final void withParent(View view, Function1<? super ViewGroup, Unit> resolve) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            resolve.invoke(parent);
        }
    }

    public static final boolean replaceView(View view, View originView, boolean z, boolean z2) {
        String sessionId;
        Intrinsics.checkNotNullParameter(originView, "originView");
        BulletContainerView bulletView = toBulletView(view);
        BulletContainerView bulletView2 = toBulletView(originView);
        if (bulletView != null && bulletView2 != null) {
            BulletContext bulletContext = bulletView.getBulletContext();
            if (bulletContext != null) {
                sessionId = bulletContext.getSessionId();
            } else {
                sessionId = null;
            }
            C1509930pHo.LIZ(sessionId).registerHolder(Context.class, originView.getContext());
            Context context = originView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "originView.context");
            setBaseContext(bulletView, context);
            if (z) {
                setCacheType(bulletView, CacheType.PRE_RENDER);
            }
            if (z2) {
                setCacheType(bulletView, CacheType.REUSE);
            }
            bulletView2.release();
            removeParent(bulletView);
            withParent(bulletView2, new ALambdaS477S0200000_4(bulletView2, bulletView, 8));
            return true;
        }
        return false;
    }
}

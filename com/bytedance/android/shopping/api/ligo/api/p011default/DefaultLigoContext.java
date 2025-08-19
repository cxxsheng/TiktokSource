package com.bytedance.android.shopping.api.ligo.api.p011default;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler;
import com.bytedance.android.shopping.api.ligo.api.ILigoContainerAbility;
import com.bytedance.android.shopping.api.ligo.api.ILigoContext;
import com.bytedance.android.shopping.api.ligo.api.event.ILigoEventListener;
import com.bytedance.android.shopping.api.ligo.api.event.LigoEvent;
import com.bytedance.android.shopping.api.ligo.api.property.GlobalPropertyHolder;
import com.bytedance.android.shopping.api.ligo.api.property.IGlobalPropertyChangeListener;
import com.bytedance.android.shopping.api.ligo.api.property.IGlobalPropertyProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class DefaultLigoContext<T extends ILigoContainerAbility> implements ILigoContext<T> {
    public final T LIZ;

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final void addEventListener(ILigoEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final <T> void addGlobalPropertyChangeListener(String key, IGlobalPropertyChangeListener<T> listener, String bizName, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(bizName, "bizName");
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final Map<String, GlobalPropertyHolder<?>> getGlobalProperties() {
        return null;
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final <T> T getGlobalProperty(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final boolean loadLigo(String token, View view) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(view, "view");
        return false;
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final boolean loadLigoBatch(Map<String, ? extends View> tokenMap) {
        Intrinsics.checkNotNullParameter(tokenMap, "tokenMap");
        return false;
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final <T> void putGlobalProperty(String key, IGlobalPropertyProvider<T> provider, String bizName) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(bizName, "bizName");
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final <T> void putGlobalProperty(String key, T t2, String bizName) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(bizName, "bizName");
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final void registerHybridEvent(String eventName, String str) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final void registerTokenView(String token, ViewGroup viewGroup, View view) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final void removeEventListener(ILigoEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final <T> void removeGlobalPropertyChangeListener(String key, IGlobalPropertyChangeListener<T> listener, String bizName) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(bizName, "bizName");
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final void sendEvent(LigoEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final void setLoadLigoBatchListener(Function1<? super List<String>, Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final void setUnloadLigoBatchListener(Function1<? super List<String>, Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final View unloadLigo(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        return null;
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final ILigoComponentHandler<T> createHandler() {
        final T t2 = this.LIZ;
        return (ILigoComponentHandler<T>) new ILigoComponentHandler<T>(t2) { // from class: X.1Bn9
            public final T LIZ;

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final void addEventListener(ILigoEventListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final <T> void addGlobalPropertyChangeListener(String key, IGlobalPropertyChangeListener<T> listener, String bizName) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(bizName, "bizName");
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final <T> T getGlobalProperty(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return null;
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final <T> void putGlobalProperty(String key, IGlobalPropertyProvider<T> provider, String bizName) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(provider, "provider");
                Intrinsics.checkNotNullParameter(bizName, "bizName");
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final <T> void putGlobalProperty(String key, T t3, String bizName) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(bizName, "bizName");
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final void removeEventListener(ILigoEventListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final boolean requestLoadLigo(String token, View view) {
                Intrinsics.checkNotNullParameter(token, "token");
                Intrinsics.checkNotNullParameter(view, "view");
                return false;
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final boolean requestLoadLigoBatch(Map<String, ? extends View> tokenMap) {
                Intrinsics.checkNotNullParameter(tokenMap, "tokenMap");
                return false;
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final View requestUnloadLigo(String token) {
                Intrinsics.checkNotNullParameter(token, "token");
                return null;
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final void sendEvent(LigoEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final T getAbility() {
                return this.LIZ;
            }

            {
                Intrinsics.checkNotNullParameter(t2, "ability");
                this.LIZ = t2;
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final List<View> requestUnloadLigoBatch(List<String> tokenList) {
                Intrinsics.checkNotNullParameter(tokenList, "tokenList");
                return new ArrayList();
            }
        };
    }

    public DefaultLigoContext(T ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZ = ability;
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final List<View> unloadLigoBatch(List<String> tokenList) {
        Intrinsics.checkNotNullParameter(tokenList, "tokenList");
        return new ArrayList();
    }
}

package com.tt.miniapp.component.nativeview.livepreview.delegate;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.api.LivePreviewWrap;
import com.tt.miniapp.component.nativeview.liveplayer.LivePlayerComponent;
import com.tt.miniapp.view.popover.PopoverUtilKt;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.option.ext.WebEventCallback;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class LivePlayerComponentDelegate {
    public AbsoluteLayout container;
    public ParamsProvider livePlayerProvider;
    public final LivePlayerComponent original;
    public View view;

    public final void updateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
    }

    public final boolean getMuteState() {
        ParamsProvider paramsProvider = this.livePlayerProvider;
        if (paramsProvider != null) {
            return new LivePlayerModelWrapBuilder(paramsProvider.asJsonObj()).data.muted;
        }
        return true;
    }

    public LivePlayerComponentDelegate(LivePlayerComponent original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.original = original;
    }

    public final void onDestroy(WebEventCallback webEventCallback) {
        this.original.onDestroy(webEventCallback);
        AbsoluteLayout absoluteLayout = this.container;
        if (absoluteLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(absoluteLayout, this.view);
        }
    }

    public final void onPagePause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.original.onPagePause(owner);
    }

    public final void onPageResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.original.onPageResume(owner);
    }

    public final void play(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        ParamsProvider paramsProvider = this.livePlayerProvider;
        if (paramsProvider != null) {
            LivePlayerModelWrap livePlayerModelWrap = new LivePlayerModelWrapBuilder(paramsProvider.asJsonObj()).data;
            livePlayerModelWrap.src = url;
            livePlayerModelWrap.hidden = false;
            livePlayerModelWrap.autoplay = true;
            ParamsProvider.Companion companion = ParamsProvider.Companion;
            JSONObject jsonObject = new LivePlayerModelWrapBuilder(livePlayerModelWrap).jsonObject();
            Intrinsics.checkNotNullExpressionValue(jsonObject, "LivePlayerModelWrapBuilder(wrap).jsonObject()");
            ParamsProvider.JsonParamsProvider jsonParamsProviderFrom = companion.from(jsonObject);
            this.livePlayerProvider = jsonParamsProviderFrom;
            LivePlayerComponent livePlayerComponent = this.original;
            Intrinsics.checkNotNull(jsonParamsProviderFrom);
            livePlayerComponent.onUpdateView(jsonParamsProviderFrom, null);
        }
    }

    public final void setMuteState(boolean z) {
        ParamsProvider paramsProvider = this.livePlayerProvider;
        if (paramsProvider != null) {
            LivePlayerModelWrap livePlayerModelWrap = new LivePlayerModelWrapBuilder(paramsProvider.asJsonObj()).data;
            livePlayerModelWrap.muted = z;
            ParamsProvider.Companion companion = ParamsProvider.Companion;
            JSONObject jsonObject = new LivePlayerModelWrapBuilder(livePlayerModelWrap).jsonObject();
            Intrinsics.checkNotNullExpressionValue(jsonObject, "LivePlayerModelWrapBuilder(wrap).jsonObject()");
            ParamsProvider.JsonParamsProvider jsonParamsProviderFrom = companion.from(jsonObject);
            this.livePlayerProvider = jsonParamsProviderFrom;
            LivePlayerComponent livePlayerComponent = this.original;
            Intrinsics.checkNotNull(jsonParamsProviderFrom);
            livePlayerComponent.onUpdateView(jsonParamsProviderFrom, null);
        }
    }

    private final ParamsProvider livePreviewWrap2LivePlayerProvider(LivePreviewWrap livePreviewWrap, AbsoluteLayout absoluteLayout) {
        LivePlayerModelWrap livePlayerModelWrap = new LivePlayerModelWrap();
        Position position = new Position();
        position.width = 108;
        position.height = 192;
        int screenHeight = UIUtils.getScreenHeight(absoluteLayout.getContext());
        FragmentActivity currentActivity = this.original.getMiniAppContext().getCurrentActivity();
        if (currentActivity != null) {
            if (UIUtils.isNavigationBarExist(currentActivity)) {
                screenHeight -= UIUtils.getBottomNavBarHeight(currentActivity);
            }
        } else {
            screenHeight -= 132;
        }
        Intrinsics.checkNotNullExpressionValue(absoluteLayout.getContext(), "container.context");
        position.top = (PopoverUtilKt.px2dp(r1, screenHeight) - position.height) - 120;
        Intrinsics.checkNotNullExpressionValue(absoluteLayout.getContext(), "container.context");
        position.left = (PopoverUtilKt.px2dp(r1, WindowAdapterUtil.getScreenAvailableWidth(absoluteLayout.mAppContext.getCurrentActivity())) - position.width) - 8;
        livePlayerModelWrap.position = position;
        livePlayerModelWrap.hidden = true;
        livePlayerModelWrap.autoplay = true;
        livePlayerModelWrap.objectFit = "contain";
        livePlayerModelWrap.orientation = "vertical";
        livePlayerModelWrap.showCastingButton = false;
        livePlayerModelWrap.muted = true;
        livePlayerModelWrap.showLoading = true;
        String str = livePreviewWrap.webviewId;
        Intrinsics.checkNotNullExpressionValue(str, "livePreviewWrap.webviewId");
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        if (intOrNull != null) {
            livePlayerModelWrap.webViewId = intOrNull.intValue();
            livePlayerModelWrap.shareMode = livePreviewWrap.shareMode;
            LivePlayerModelWrapBuilder livePlayerModelWrapBuilder = new LivePlayerModelWrapBuilder(livePlayerModelWrap);
            ParamsProvider.Companion companion = ParamsProvider.Companion;
            JSONObject jsonObject = livePlayerModelWrapBuilder.jsonObject();
            Intrinsics.checkNotNullExpressionValue(jsonObject, "builder.jsonObject()");
            return companion.from(jsonObject);
        }
        return null;
    }

    public final View createView(Context context, AbsoluteLayout container, LivePreviewWrap livePreviewWrap, WebEventCallback webEventCallback) {
        View viewCreateView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(livePreviewWrap, "livePreviewWrap");
        this.livePlayerProvider = livePreviewWrap2LivePlayerProvider(livePreviewWrap, container);
        ParamsProvider paramsProvider = this.livePlayerProvider;
        if (paramsProvider != null) {
            viewCreateView = this.original.createView(context, container, paramsProvider, webEventCallback);
        } else {
            viewCreateView = null;
        }
        this.view = viewCreateView;
        this.container = container;
        return viewCreateView;
    }
}

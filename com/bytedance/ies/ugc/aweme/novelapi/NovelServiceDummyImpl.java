package com.bytedance.ies.ugc.aweme.novelapi;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.bytedance.ies.ugc.aweme.novelapi.appwidget.IAppWidgetFacade;
import com.bytedance.ies.ugc.aweme.novelapi.appwidget.a;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.open_novel_api.container.page.NovelContainerPageConfig;
import com.bytedance.novel.open_novel_api.feed.INovelTab;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commercialize.LegacyCommercializeServiceImpl;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class NovelServiceDummyImpl implements INovelService {
    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final String appendStartTimeParaToUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return url;
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void callJS(String name, String str, WebView webView, View view, Context context, Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void callJS(String name, String str, Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void callJSWithUrl(String name, String str, String str2) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final Object deleteBookFormCollection(Activity activity, String str, int i, Function1<? super Boolean, Unit> function1) {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void dispatchNovelJsEvent(String type, String data) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final String[] getJSList() {
        return new String[0];
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final NovelContainerPageConfig getPageConfig() {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final int getSettingsLevel() {
        return 0;
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void init(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final boolean isInit() {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void notifyAudioEnablePageCreate(Lifecycle lifeCycle, String pageName) {
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void notifyAudioEnablePageDestroy(Lifecycle lifeCycle, String pageName) {
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void notifyAudioEnablePageResume(Lifecycle lifeCycle, String pageName) {
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void notifyNovelTabOpen(boolean z) {
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void novelChannelFragmentMonitor(String event, JSONObject para, JSONObject metric) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(para, "para");
        Intrinsics.checkNotNullParameter(metric, "metric");
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void onContainerCreate(Uri uri, Context context) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void onContainerCreate(Uri uri, Fragment novelContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(novelContainer, "novelContainer");
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void onLoadStart(Uri uri, Context context) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void onLoadSuccess(Uri uri, Context context) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final boolean onWebCloseCalled(Activity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void preLoadChannel() {
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void preLoadUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void sendEvent(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final IAppWidgetFacade getIAppWidgetFacade() {
        return a.LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final List<Object> getBehaviors() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final JSONObject getCurrentNovelInfo() {
        return new JSONObject();
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void initInTab(Context appContext, Uri uri, INovelTab tab) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final Disposable injectChannelStorageData(Context context, String schemaUrl, Function1<? super Map<String, ? extends Object>, Unit> storageMapProvider) {
        Intrinsics.checkNotNullParameter(schemaUrl, "schemaUrl");
        Intrinsics.checkNotNullParameter(storageMapProvider, "storageMapProvider");
        storageMapProvider.invoke(new LinkedHashMap());
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.INovelService
    public final void navigationTo(Context context, Uri uri, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dummy Service redirect url = ");
        sb.append(string);
        ALog.d("novel", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual("novel_business", uri.getHost())) {
            string = StringsKt__StringsJVMKt.replace$default(string, "/novel_business", "/webview", false, 4, (Object) null);
        }
        LegacyCommercializeServiceImpl.LIZ().LJIIIZ().startAdsAppActivity(context, string, "");
    }
}

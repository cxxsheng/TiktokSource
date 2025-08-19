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
import com.bytedance.novel.open_novel_api.container.page.NovelContainerPageConfig;
import com.bytedance.novel.open_novel_api.feed.INovelTab;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public interface INovelService {
    String appendStartTimeParaToUrl(String str);

    void callJS(String str, String str2, WebView webView, View view, Context context, Function1<? super String, Unit> function1);

    void callJS(String str, String str2, Function1<? super String, Unit> function1);

    void callJSWithUrl(String str, String str2, String str3);

    Object deleteBookFormCollection(Activity activity, String str, int i, Function1<? super Boolean, Unit> function1);

    void dispatchNovelJsEvent(String str, String str2);

    List<Object> getBehaviors();

    JSONObject getCurrentNovelInfo();

    IAppWidgetFacade getIAppWidgetFacade();

    String[] getJSList();

    NovelContainerPageConfig getPageConfig();

    int getSettingsLevel();

    void init(Context context);

    void initInTab(Context context, Uri uri, INovelTab iNovelTab);

    Disposable injectChannelStorageData(Context context, String str, Function1<? super Map<String, ? extends Object>, Unit> function1);

    boolean isInit();

    void navigationTo(Context context, Uri uri, Bundle bundle);

    void notifyAudioEnablePageCreate(Lifecycle lifecycle, String str);

    void notifyAudioEnablePageDestroy(Lifecycle lifecycle, String str);

    void notifyAudioEnablePageResume(Lifecycle lifecycle, String str);

    void notifyNovelTabOpen(boolean z);

    void novelChannelFragmentMonitor(String str, JSONObject jSONObject, JSONObject jSONObject2);

    void onContainerCreate(Uri uri, Context context);

    void onContainerCreate(Uri uri, Fragment fragment);

    void onLoadStart(Uri uri, Context context);

    void onLoadSuccess(Uri uri, Context context);

    boolean onWebCloseCalled(Activity activity, String str);

    void preLoadChannel();

    void preLoadUrl(String str);

    void sendEvent(JSONObject jSONObject);
}

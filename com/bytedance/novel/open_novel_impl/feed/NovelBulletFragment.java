package com.bytedance.novel.open_novel_impl.feed;

import X.C1BUW;
import X.C1E7Q;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.aweme.novel.api.container.INovelContainerService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.ugc.aweme.novelapi.container.NovelContainerService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.open_novel_api.feed.INovelTab;
import com.bytedance.novel.open_novel_impl.feed.xtab.data.TabID;
import com.bytedance.novel.open_novel_impl.report.NovelTabReport;
import com.bytedance.novel.open_novel_impl.report.NovelXTabReporter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.NetUtil;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class NovelBulletFragment extends BaseBulletFragment implements INovelTab {
    public static final Companion r = new Companion(0);

    /* renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f8082m = new AtomicBoolean(false);
    public final AtomicBoolean n = new AtomicBoolean(false);
    public String o = "";
    public NovelTabLifecycleRegistry p;
    public volatile long q;

    @Override // com.bytedance.novel.open_novel_impl.feed.BaseBulletFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/novel/open_novel_impl/feed/NovelBulletFragment";
    }

    @Override // com.bytedance.novel.open_novel_impl.feed.BaseBulletFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NovelBulletFragment";
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.novel.open_novel_api.container.INovelContainer
    public final ComponentActivity getContainerActivity() {
        return getActivity();
    }

    @Override // com.bytedance.novel.open_novel_api.feed.INovelTab
    public final LifecycleOwner getLifecycleOwner() {
        return getActivity();
    }

    @Override // com.bytedance.novel.open_novel_api.feed.INovelTab
    public final FrameLayout getRootView() {
        FrameLayout frameLayout = this.h;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootFrameView");
            return null;
        }
        return frameLayout;
    }

    @Override // com.bytedance.novel.open_novel_impl.feed.BaseBulletFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        NovelTabLifecycleRegistry novelTabLifecycleRegistry = this.p;
        if (novelTabLifecycleRegistry != null) {
            novelTabLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        }
        this.p = null;
    }

    @Override // com.bytedance.novel.open_novel_api.feed.INovelTab
    public final Lifecycle getLifeCycle() {
        if (this.p == null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            this.p = new NovelTabLifecycleRegistry(activity);
        }
        return this.p;
    }

    public final String wV() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("key_tab_id")) == null) {
            return "";
        }
        return string;
    }

    @Override // com.bytedance.novel.open_novel_impl.feed.BaseBulletFragment
    public final void initView() throws Resources.NotFoundException {
        super.initView();
        if (getContext() != null) {
            INovelContainerService iNovelContainerServiceLIZIZ = NovelContainerService.LIZIZ();
            Uri uri = Uri.parse(getSchema());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            iNovelContainerServiceLIZIZ.LIZ(uri, context, this);
        }
    }

    public final void xV() {
        String str;
        this.f8082m.set(true);
        if (!this.n.get()) {
            NovelTabReport novelTabReport = NovelTabReport.LIZ;
            String tabID = wV();
            novelTabReport.getClass();
            Intrinsics.checkNotNullParameter(tabID, "tabID");
            JSONObject jSONObject = new JSONObject();
            if (Intrinsics.areEqual(tabID, TabID.AUDIO.getValue())) {
                str = "is_novel_audio";
            } else if (Intrinsics.areEqual(tabID, TabID.NOVEL.getValue())) {
                str = "is_novel";
            } else if (Intrinsics.areEqual(tabID, TabID.COMIC.getValue())) {
                str = "is_comic";
            } else {
                str = "none";
            }
            jSONObject.putOpt(str, ProfileManager.VERSION);
            NovelTabReport.LJIIIIZZ("homepage_xtab_subtab_load", jSONObject);
            this.n.set(true);
        }
        vV("viewAppeared", new JSONObject());
    }

    @Override // com.bytedance.novel.open_novel_impl.feed.BaseBulletFragment
    public final String getSchema() {
        String string;
        String lowerCase;
        boolean z;
        String str;
        String string2;
        Uri.Builder builderAppendQueryParameter;
        String string3;
        Bundle arguments = getArguments();
        String str2 = "";
        if (arguments == null || (string = arguments.getString("_fragment_schema")) == null) {
            string = "";
        }
        try {
            Uri uri = Uri.parse(string);
            String queryParameter = uri.getQueryParameter("novel_page_type");
            if (queryParameter != null && (string3 = StringsKt__StringsKt.trim((CharSequence) queryParameter).toString()) != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                lowerCase = string3.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            String queryParameter2 = uri.getQueryParameter("url");
            if (queryParameter2 != null) {
                str2 = queryParameter2;
            }
            int i = 0;
            String strAddCommonParams = NetUtil.addCommonParams(URLDecoder.decode(str2, "utf-8"), false);
            String strWV = wV();
            if (strWV.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                strAddCommonParams = Uri.parse(strAddCommonParams).buildUpon().appendQueryParameter("novel_page_container_id", strWV).build().toString();
            } else {
                ALog.i("NovelSDKBulletFragment", "fragment id is empty");
            }
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(queryParameterNames, 10));
                for (Object obj : queryParameterNames) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str3 = (String) obj;
                    if (Intrinsics.areEqual(str3, "url")) {
                        builderAppendQueryParameter = builderClearQuery.appendQueryParameter(str3, strAddCommonParams);
                    } else {
                        builderAppendQueryParameter = builderClearQuery.appendQueryParameter(str3, uri.getQueryParameter(str3));
                    }
                    arrayList.add(builderAppendQueryParameter);
                    i = i2;
                }
            }
            Uri uriBuild = builderClearQuery.build();
            if (Intrinsics.areEqual(lowerCase, "novel_lynxview")) {
                str = "lynxview";
            } else {
                str = "webview";
            }
            if (Intrinsics.areEqual(uriBuild.getHost(), "novel_business")) {
                String string4 = uriBuild.toString();
                Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                string2 = StringsKt__StringsJVMKt.replace$default(string4, "novel_business", str, false, 4, (Object) null);
            } else {
                string2 = uriBuild.toString();
                Intrinsics.checkNotNull(string2);
            }
            this.o = string2;
            return string2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.nov.ope17.f.nov11", "gsc", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init schema error:");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                ALog.e("NovelSDKBulletFragment", StringBuilderCache.release(sb));
            }
            this.o = string;
            return string;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString("_real_fragment_schema", "saved");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle != null && bundle.getString("_real_fragment_schema") != null) {
            uV(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putString("tab_name", "novel_xtab");
        }
    }

    @Override // com.bytedance.novel.open_novel_impl.feed.BaseBulletFragment
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.q = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.novel.open_novel_impl.feed.BaseBulletFragment
    public final void onLoadFail(Uri uri, Throwable e) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        super.onLoadFail(uri, e);
        if (this.q != 0) {
            NovelXTabReporter novelXTabReporter = NovelXTabReporter.LIZ;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.q;
            String strWV = wV();
            String strValueOf = String.valueOf(e.getMessage());
            boolean z = !this.f8082m.get();
            novelXTabReporter.getClass();
            NovelXTabReporter.LIZJ(jElapsedRealtime, strWV, strValueOf, false, z);
            NovelTabReport novelTabReport = NovelTabReport.LIZ;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - this.q;
            String message = e.getMessage();
            String str = this.o;
            boolean z2 = !this.f8082m.get();
            novelTabReport.getClass();
            NovelTabReport.LJ(false, "fail", message, str, "novel_xtab", jElapsedRealtime2, z2, 0);
            this.q = 0L;
        }
    }

    @Override // com.bytedance.novel.open_novel_impl.feed.BaseBulletFragment
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (this.q != 0) {
            NovelXTabReporter novelXTabReporter = NovelXTabReporter.LIZ;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.q;
            String strWV = wV();
            boolean z = !this.f8082m.get();
            novelXTabReporter.getClass();
            NovelXTabReporter.LIZJ(jElapsedRealtime, strWV, "", true, z);
            NovelTabReport novelTabReport = NovelTabReport.LIZ;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - this.q;
            String str = this.o;
            boolean z2 = !this.f8082m.get();
            novelTabReport.getClass();
            NovelTabReport.LJ(false, "success", "", str, "novel_xtab", jElapsedRealtime2, z2, 0);
            this.q = 0L;
        }
        C1BUW.LIZIZ.LIZLLL(C1E7Q.LIZIZ.LJ("homepage_novel_lite").LIZLLL);
    }
}

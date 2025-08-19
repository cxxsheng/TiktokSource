package com.example.ug.explore.api.widget.template;

import X.AbstractC464630I3u;
import X.C0I3S;
import X.C1117860f5R;
import X.C464450I3c;
import X.C464600I3r;
import X.C464670I3y;
import X.InterfaceC464590I3q;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.TaskPageAppWidgetActionNew;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes3.dex */
public abstract class BaseAppWidgetAction {
    public static final Companion Companion = new Companion();
    public static boolean a;
    public static String b;

    public InterfaceC464590I3q LJIILL() {
        return null;
    }

    public RemoteViews LJIJJ(Context context, AppWidgetKey key, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    public long LJIJJLI() {
        return -1L;
    }

    public boolean LJJ() {
        return this instanceof TaskPageAppWidgetActionNew;
    }

    public static final class Companion {
        public final boolean isFromAddButton() {
            return BaseAppWidgetAction.a;
        }

        public final void setFromAddButton(boolean z) {
            BaseAppWidgetAction.a = z;
        }
    }

    public List<AbstractC464630I3u> LJIL(AppWidgetKey key, Bundle bundle) {
        Intrinsics.checkNotNullParameter(key, "key");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public void LJJI(Context context, Uri uri) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        AppWidgetKey appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(uri.getQueryParameter("widget_type"));
        C464450I3c.LIZ.getClass();
        String queryParameter = uri.getQueryParameter("widget_id");
        if (queryParameter != null) {
            i = Integer.parseInt(queryParameter);
        } else {
            i = -1;
        }
        Bundle bundleLJIJ = LJIJ(i, null, uri);
        String queryParameter2 = uri.getQueryParameter("widget_source");
        if (queryParameter2 == null) {
            queryParameter2 = "auto_add";
        }
        bundleLJIJ.putString("widget_source", queryParameter2);
        String queryParameter3 = uri.getQueryParameter("widget_click_area");
        String str = "";
        if (queryParameter3 == null) {
            queryParameter3 = "";
        }
        bundleLJIJ.putString("click_target", queryParameter3);
        bundleLJIJ.putString("origin_schema", uri.toString());
        if (appWidgetKeyLIZIZ != null) {
            String queryParameter4 = uri.getQueryParameter("widget_click_area");
            if (queryParameter4 != null) {
                str = queryParameter4;
            }
            C0I3S.LJIILIIL(appWidgetKeyLIZIZ, str, bundleLJIJ);
        }
        InterfaceC464590I3q interfaceC464590I3qLJIILL = LJIILL();
        if (interfaceC464590I3qLJIILL != null) {
            interfaceC464590I3qLJIILL.LJIIJ(context, bundleLJIJ);
        }
    }

    public Bundle LJIJ(int i, Bundle bundle, Uri uri) {
        if (bundle == null) {
            return new Bundle();
        }
        return bundle;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI(final android.content.Context r11, final com.example.ug.explore.api.widget.AppWidgetKey r12, android.content.Intent r13) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ug.explore.api.widget.template.BaseAppWidgetAction.LJJIFFI(android.content.Context, com.example.ug.explore.api.widget.AppWidgetKey, android.content.Intent):void");
    }

    public final void LJJII(final Context context, final AppWidgetKey key, final int[] widgetIds, final Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
        InterfaceC464590I3q interfaceC464590I3qLJIILL = LJIILL();
        if (interfaceC464590I3qLJIILL != null) {
            interfaceC464590I3qLJIILL.LJIIIZ(context, bundle, widgetIds);
        }
        for (int i : widgetIds) {
            C464670I3y.LIZJ.put(i, key);
        }
        if (WidgetProcessUtil.INSTANCE.isWidgetProcess()) {
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0FWp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int[] iArr = widgetIds;
                    BaseAppWidgetAction baseAppWidgetAction = this;
                    Context context2 = context;
                    AppWidgetKey appWidgetKey = key;
                    Bundle bundle2 = bundle;
                    for (int i2 : iArr) {
                        RemoteViews remoteViewsLJIJJ = baseAppWidgetAction.LJIJJ(context2, appWidgetKey, i2, bundle2);
                        if (remoteViewsLJIJJ != null) {
                            C464620I3t.LJ(i2, remoteViewsLJIJJ, appWidgetKey);
                        }
                    }
                }
            }));
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new BaseAppWidgetAction$refreshRemoteViews$3(context, widgetIds, this, key, bundle, null), 2, null);
        }
    }

    public void LJIILIIL(int i, Intent intent, AppWidgetKey key, String str, String str2, String str3) {
        String launchMode = str2;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        if (C464600I3r.LIZ()) {
            if (Intrinsics.areEqual(launchMode, "widget")) {
                launchMode = "desktop_widget";
            } else {
                launchMode = "desktop_widget11";
            }
        }
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZJ().getClass();
        C464450I3c.LIZ(i, intent, key, launchMode, str3, str);
    }

    public PendingIntent LJIILLIIL(int i, Context context, AppWidgetKey key, String schema, String clickTarget, String str, String str2, String str3) {
        String launchMode = str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        if (!WidgetProcessUtil.INSTANCE.isWidgetProcess() && C464600I3r.LIZ()) {
            launchMode = Intrinsics.areEqual(launchMode, "widget") ? "desktop_widget" : "desktop_widget11";
        }
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZJ().getClass();
        return C464450I3c.LIZJ(i, context, key, launchMode, schema, str2, clickTarget, str3);
    }
}

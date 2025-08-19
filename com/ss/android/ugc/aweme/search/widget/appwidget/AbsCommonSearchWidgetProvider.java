package com.ss.android.ugc.aweme.search.widget.appwidget;

import X.C0I7O;
import X.C1118200f5z;
import X.C1118210f60;
import X.C1118380f6H;
import X.C1118450f6O;
import X.C1181130gjU;
import X.C226900nQ;
import X.C227000nR;
import X.C464450I3c;
import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchWidgetGDLabelSettings;
import com.ss.android.ugc.aweme.search.api.appwidget.SearchWidgetKevaHelper;
import com.ss.android.ugc.aweme.search.widget.base.BaseSearchAppWidgetProvider;
import com.ss.android.ugc.aweme.search.widget.helper.SearchWidgetUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public abstract class AbsCommonSearchWidgetProvider extends BaseSearchAppWidgetProvider {
    public final String LIZ = "SearchWidgetProvider";
    public final String LIZIZ = C1118450f6O.LIZLLL();
    public AsyncContext _async_context;

    public String LJII() {
        return "";
    }

    public String LJIIIIZZ() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.search.widget.base.BaseSearchAppWidgetProvider, X.AbstractC464440I3b, android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LJFF(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public String LJI() {
        return this.LIZ;
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDisabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onDisabled(context);
        String name = C1118200f5z.LIZ(getClass()).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        C0I7O.LIZIZ(context, name);
    }

    public final void LJIIIZ(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1118380f6H.LJFF.getClass();
        C1118210f60.LIZ = true;
        if (((Boolean) SearchWidgetGDLabelSettings.LIZ.getValue()).booleanValue()) {
            if (uri != null) {
                try {
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    if (builderBuildUpon != null) {
                        AppWidgetUtils.LIZ.getClass();
                        C464450I3c c464450I3cLIZJ = AppWidgetUtils.LIZJ();
                        String str = this.LIZIZ;
                        AppWidgetKey appWidgetKeyLIZLLL = LIZLLL();
                        c464450I3cLIZJ.getClass();
                        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("gd_label", C464450I3c.LJ(appWidgetKeyLIZLLL, "", str));
                        if (builderAppendQueryParameter != null) {
                            Uri uriBuild = builderAppendQueryParameter.build();
                            if (uriBuild != null) {
                                uri = uriBuild;
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.app3.abs17", "rebint2uri", "java/lang/Exception", ProfileManager.VERSION);
                    C1181130gjU.LIZIZ(LJI(), "rebuildIntentUri: error", null);
                    EnsureManager.ensureNotReachHere("search widget gdlabel error");
                }
            }
            String strLJI = LJI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openUri: ");
            sb.append(uri);
            C1181130gjU.LIZJ(strLJI, StringBuilderCache.release(sb));
            SearchWidgetUtils.LIZIZ(context, uri, LJIIIIZZ(), LJII());
            return;
        }
        SearchWidgetUtils.LIZIZ(context, uri, LJIIIIZZ(), LJII());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0360  */
    /* JADX WARN: Type inference failed for: r0v169, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(android.content.Context r27, android.content.Intent r28) {
        /*
            Method dump skipped, instructions count: 1419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.widget.appwidget.AbsCommonSearchWidgetProvider.LJFF(android.content.Context, android.content.Intent):void");
    }

    public final void LJIIJJI(int i, int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), LJ());
        if (i2 == 0) {
            remoteViews.setViewVisibility(R.id.gn, 4);
        } else if (i2 > 0) {
            remoteViews.setViewVisibility(R.id.gn, 0);
        }
        AppWidgetManager.getInstance(context).partiallyUpdateAppWidget(i, remoteViews);
    }

    public final void LJIIJ(int i, Context context, String reason) {
        String string;
        Bundle appWidgetOptions;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1118380f6H c1118380f6H = C1118380f6H.LJFF;
        int iLJ = LJ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("widget_type", LJIIIIZZ());
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        if (appWidgetManager == null || (appWidgetOptions = appWidgetManager.getAppWidgetOptions(i)) == null || (string = appWidgetOptions.getString("addWidgetType")) == null) {
            string = "manual";
        }
        linkedHashMap.put("add_widget_type", string);
        linkedHashMap.put("widget_tool_type", LJII());
        c1118380f6H.LJIIIIZZ(context, i, iLJ, linkedHashMap, reason);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        long j;
        WeakReference<Activity> weakReference;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onUpdate(context, appWidgetManager, iArr);
        if (appWidgetManager != null && iArr != null && iArr.length != 0) {
            Class<?> clsLIZ = C1118200f5z.LIZ(getClass());
            AppWidgetUtils.LIZ.getClass();
            InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKeyLIZLLL = LIZLLL();
            installStatusUtilLIZIZ.getClass();
            int[] iArrLJ = InstallStatusUtil.LJ(context, appWidgetKeyLIZLLL);
            for (int i : iArr) {
                if (ArraysKt___ArraysKt.contains(iArrLJ, i)) {
                    LJIIJ(i, context, "unknow");
                }
            }
            String name = clsLIZ.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            C1118380f6H c1118380f6H = C1118380f6H.LJFF;
            c1118380f6H.getClass();
            if (AppMonitor.INSTANCE.getForegroundActivityCount() > 0 || ((weakReference = c1118380f6H.LIZ) != null && weakReference.get() != null)) {
                j = C227000nR.LIZ;
            } else {
                j = C226900nQ.LIZ;
            }
            if (SearchWidgetKevaHelper.LIZ().getLong(name, -1L) != j) {
                SearchWidgetKevaHelper.LIZ().storeLong(name, j);
                C0I7O.LIZ(j, context, name, iArrLJ);
            }
        }
    }
}

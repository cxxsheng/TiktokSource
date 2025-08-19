package com.ss.android.ugc.aweme.marketing.impl.appwidget;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.marketing.impl.WidgetDataStore;
import com.ss.android.ugc.aweme.marketing.impl.extension.Extensions;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class ECWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(final Intent intent) {
        return new RemoteViewsService.RemoteViewsFactory(intent) { // from class: X.0exm
            public final Intent LIZ;
            public final ArrayList<C1113160exr> LIZIZ = new ArrayList<>();
            public final HashMap<Integer, RemoteViews> LIZJ = new HashMap<>();

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final long getItemId(int i) {
                return i;
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final int getViewTypeCount() {
                return 3;
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final boolean hasStableIds() {
                return true;
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final void onCreate() {
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final void onDestroy() {
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final int getCount() {
                return this.LIZIZ.size();
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final RemoteViews getLoadingView() {
                return new RemoteViews(AppContextManager.INSTANCE.getApplicationContext().getPackageName(), R.layout.__res_0x7f0d0eea);
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final void onDataSetChanged() {
                C1113170exs c1113170exsLIZIZ;
                String strLIZ;
                String strLJI;
                String strLJFF;
                String strLIZJ;
                this.LIZIZ.clear();
                this.LIZIZ.addAll(WidgetDataStore.LIZ());
                this.LIZJ.clear();
                Iterator<C1113160exr> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    C1113160exr next = it.next();
                    if (next != null && (c1113170exsLIZIZ = next.LIZIZ()) != null) {
                        C1113180ext c1113180extLIZ = c1113170exsLIZIZ.LIZ();
                        if (c1113180extLIZ != null && (strLIZJ = c1113180extLIZ.LIZJ()) != null) {
                            ExecutorService executorService = C1113120exn.LIZ;
                            C1113120exn.LJFF(strLIZJ);
                        }
                        C1113180ext c1113180extLIZ2 = c1113170exsLIZIZ.LIZ();
                        if (c1113180extLIZ2 != null && (strLJFF = c1113180extLIZ2.LJFF()) != null) {
                            ExecutorService executorService2 = C1113120exn.LIZ;
                            C1113120exn.LJFF(strLJFF);
                        }
                        C1113190exu c1113190exuLIZJ = c1113170exsLIZIZ.LIZJ();
                        if (c1113190exuLIZJ != null && (strLJI = c1113190exuLIZJ.LJI()) != null) {
                            ExecutorService executorService3 = C1113120exn.LIZ;
                            C1113120exn.LJFF(strLJI);
                        }
                        C0OBS c0obsLIZIZ = c1113170exsLIZIZ.LIZIZ();
                        if (c0obsLIZIZ != null && (strLIZ = c0obsLIZIZ.LIZ()) != null) {
                            ExecutorService executorService4 = C1113120exn.LIZ;
                            C1113120exn.LJFF(strLIZ);
                        }
                    }
                }
            }

            {
                this.LIZ = intent;
            }

            /* JADX WARN: Removed duplicated region for block: B:100:0x01b4  */
            /* JADX WARN: Removed duplicated region for block: B:105:0x01c3  */
            /* JADX WARN: Removed duplicated region for block: B:110:0x01d2  */
            /* JADX WARN: Removed duplicated region for block: B:117:0x01f4  */
            /* JADX WARN: Removed duplicated region for block: B:120:0x022d  */
            /* JADX WARN: Removed duplicated region for block: B:123:0x0244  */
            /* JADX WARN: Removed duplicated region for block: B:126:0x0259  */
            /* JADX WARN: Removed duplicated region for block: B:130:0x026f  */
            /* JADX WARN: Removed duplicated region for block: B:131:0x0272  */
            /* JADX WARN: Removed duplicated region for block: B:132:0x0275  */
            /* JADX WARN: Removed duplicated region for block: B:134:0x027a  */
            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.widget.RemoteViews getViewAt(int r29) throws org.json.JSONException, java.lang.InterruptedException {
                /*
                    Method dump skipped, instructions count: 643
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1113110exm.getViewAt(int):android.widget.RemoteViews");
            }

            public final RemoteViews LIZ(C1113160exr c1113160exr, int i) throws JSONException, InterruptedException {
                String strLJ;
                String strLIZIZ;
                String strLIZJ;
                String strLJI;
                C1113170exs c1113170exsLIZIZ;
                C1113190exu c1113190exuLIZJ;
                C1113170exs c1113170exsLIZIZ2;
                C1113190exu c1113190exuLIZJ2;
                String strLIZ;
                C1113170exs c1113170exsLIZIZ3;
                C1113190exu c1113190exuLIZJ3;
                C1113170exs c1113170exsLIZIZ4;
                C1113190exu c1113190exuLIZJ4;
                C1113170exs c1113170exsLIZIZ5;
                C1113190exu c1113190exuLIZJ5;
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                RemoteViews remoteViews = new RemoteViews(applicationContext.getPackageName(), R.layout.__res_0x7f0d0eeb);
                String str = "";
                if (c1113160exr == null || (c1113170exsLIZIZ5 = c1113160exr.LIZIZ()) == null || (c1113190exuLIZJ5 = c1113170exsLIZIZ5.LIZJ()) == null || (strLJ = c1113190exuLIZJ5.LJ()) == null) {
                    strLJ = "";
                }
                remoteViews.setTextViewText(R.id.eb, strLJ);
                C1113070exi.LIZ.getClass();
                remoteViews.setTextViewText(R.id.d__res_0x7f0a00d3, C1113070exi.LIZ(c1113160exr));
                if (c1113160exr == null || (c1113170exsLIZIZ4 = c1113160exr.LIZIZ()) == null || (c1113190exuLIZJ4 = c1113170exsLIZIZ4.LIZJ()) == null || (strLIZIZ = c1113190exuLIZJ4.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                remoteViews.setTextViewText(R.id.d_, strLIZIZ);
                String strLJI2 = null;
                if (c1113160exr == null || c1113160exr.LIZIZ() == null) {
                    remoteViews.addView(R.id.so5, new RemoteViews(applicationContext.getPackageName(), R.layout.__res_0x7f0d0ee5));
                    remoteViews.setImageViewResource(R.id.hal, R.drawable.__res_0x7f084b12);
                }
                if (c1113160exr != null && (c1113170exsLIZIZ3 = c1113160exr.LIZIZ()) != null && (c1113190exuLIZJ3 = c1113170exsLIZIZ3.LIZJ()) != null) {
                    strLIZJ = c1113190exuLIZJ3.LIZJ();
                } else {
                    strLIZJ = null;
                }
                Uri uriBuild = Uri.parse(C1113070exi.LJFF(strLIZJ)).buildUpon().build();
                C1113010exc c1113010exc = C1113010exc.o;
                Intrinsics.checkNotNull(uriBuild);
                if (c1113160exr != null && (strLIZ = c1113160exr.LIZ()) != null) {
                    str = strLIZ;
                }
                Lazy lazy = Extensions.LIZ;
                c1113010exc.LJJJJJ(applicationContext, remoteViews, R.id.so5, uriBuild, str, i, true, Extensions.LIZIZ(this.LIZ));
                ExecutorService executorService = C1113120exn.LIZ;
                if (c1113160exr != null && (c1113170exsLIZIZ2 = c1113160exr.LIZIZ()) != null && (c1113190exuLIZJ2 = c1113170exsLIZIZ2.LIZJ()) != null) {
                    strLJI = c1113190exuLIZJ2.LJI();
                } else {
                    strLJI = null;
                }
                C1113120exn.LIZIZ(remoteViews, R.id.d__res_0x7f0a00d5, strLJI, R.drawable.__res_0x7f08010d, 44, 44, 8);
                Intent intent2 = this.LIZ;
                if (intent2 != null) {
                    int iLIZIZ = Extensions.LIZIZ(intent2);
                    String string = uriBuild.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    if (c1113160exr != null && (c1113170exsLIZIZ = c1113160exr.LIZIZ()) != null && (c1113190exuLIZJ = c1113170exsLIZIZ.LIZJ()) != null) {
                        strLJI2 = c1113190exuLIZJ.LJI();
                    }
                    C1112990exa.LIZJ(iLIZIZ, 1, string, strLJI2);
                }
                return remoteViews;
            }
        };
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(ECWidgetService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ECWidgetService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(ECWidgetService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}

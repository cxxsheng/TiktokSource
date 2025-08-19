package com.ss.android.ugc.aweme.im.business.desktopfriendpage.chat;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.im.abtest.ABIMWidgetContinuesChat;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class IMFriendWidgetService extends RemoteViewsService {
    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(final Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGetViewFactory, wid=");
        sb.append(intent.getIntExtra("appWidgetId", 0));
        IMLog.i(StringBuilderCache.release(sb));
        final Context applicationContext = getApplicationContext();
        return new RemoteViewsService.RemoteViewsFactory(applicationContext, intent) { // from class: X.0LfA
            public final Context LIZ;
            public final int LIZIZ;
            public WeakReference<C552500Lev> LIZJ;

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final int getCount() {
                return 2;
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final long getItemId(int i) {
                return i;
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final RemoteViews getLoadingView() {
                return null;
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final int getViewTypeCount() {
                return 7;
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

            public final RemoteViews LIZJ() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fillGuideView:widgetId=");
                sb2.append(this.LIZIZ);
                sb2.append(", start");
                IMLog.i(StringBuilderCache.release(sb2));
                Context context = this.LIZ;
                Intrinsics.checkNotNull(context);
                RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0034);
                IMLog.i("fillGuideView end");
                return remoteViews;
            }

            public final RemoteViews LJFF() {
                int i;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fillPlaceHolderView:widgetId=");
                sb2.append(this.LIZIZ);
                sb2.append(", start");
                IMLog.i(StringBuilderCache.release(sb2));
                C552690LfE c552690LfE = ABIMWidgetContinuesChat.LIZ;
                if (ABIMWidgetContinuesChat.LIZJ) {
                    i = R.layout.__res_0x7f0d0031;
                } else {
                    i = R.layout.__res_0x7f0d0030;
                }
                Context context = this.LIZ;
                Intrinsics.checkNotNull(context);
                RemoteViews remoteViews = new RemoteViews(context.getPackageName(), i);
                Bundle bundle = new Bundle();
                bundle.putString("click_widget_type", "home");
                Intent intent2 = new Intent();
                intent2.putExtras(bundle);
                remoteViews.setOnClickFillInIntent(R.id.g9, intent2);
                IMLog.i("fillPlaceHolderView end");
                return remoteViews;
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final void onDataSetChanged() {
                Integer numValueOf;
                C552500Lev c552500Lev;
                C552510Lew c552510LewLJI;
                C552500Lev c552500Lev2;
                IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
                this.LIZJ = new WeakReference<>(IMWidgetManager.LIZLLL().LJII(this.LIZIZ));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onDataSetChanged:");
                sb2.append(this.LIZIZ);
                sb2.append(", data=");
                WeakReference<C552500Lev> weakReference = this.LIZJ;
                String string = null;
                if (weakReference != null && (c552500Lev2 = weakReference.get()) != null) {
                    numValueOf = Integer.valueOf(c552500Lev2.hashCode());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                sb2.append(',');
                WeakReference<C552500Lev> weakReference2 = this.LIZJ;
                if (weakReference2 != null && (c552500Lev = weakReference2.get()) != null && (c552510LewLJI = c552500Lev.LJI()) != null) {
                    string = c552510LewLJI.toString();
                }
                sb2.append(string);
                IMLog.e("IMChatRemoteViewsFactory", StringBuilderCache.release(sb2));
            }

            public final RemoteViews LIZLLL(C552500Lev c552500Lev) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fillMessageView:widgetId=");
                sb2.append(this.LIZIZ);
                sb2.append(", type=");
                sb2.append(c552500Lev.LJIJI());
                sb2.append(", start");
                IMLog.i(StringBuilderCache.release(sb2));
                Context context = this.LIZ;
                Intrinsics.checkNotNull(context);
                RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0035);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(c552500Lev.LJ());
                sb3.append(':');
                String strRelease = StringBuilderCache.release(sb3);
                String str = "";
                if (strRelease == null) {
                    strRelease = "";
                }
                remoteViews.setTextViewText(R.id.hf, strRelease);
                String strLJIIL = c552500Lev.LJIIL();
                if (strLJIIL != null) {
                    str = strLJIIL;
                }
                remoteViews.setTextViewText(R.id.hd, str);
                remoteViews.setTextViewText(R.id.hc, c552500Lev.LJIIJJI());
                Bundle bundle = new Bundle();
                bundle.putString("conversation_id", c552500Lev.LJIIIIZZ());
                bundle.putString("click_widget_type", "chat_room");
                Intent intent2 = new Intent();
                intent2.putExtras(bundle);
                remoteViews.setOnClickFillInIntent(R.id.g2, intent2);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("fillMessageView type=");
                sb4.append(c552500Lev.LJIJI());
                sb4.append(", end");
                IMLog.i(StringBuilderCache.release(sb4));
                return remoteViews;
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final RemoteViews getViewAt(int i) {
                C552500Lev c552500Lev;
                int iIntValue;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getViewAt ");
                sb2.append(i);
                sb2.append(", widgetId=");
                sb2.append(this.LIZIZ);
                IMLog.i("IMChatRemoteViewsFactory", StringBuilderCache.release(sb2));
                if (i == 0) {
                    try {
                        WeakReference<C552500Lev> weakReference = this.LIZJ;
                        if (weakReference != null) {
                            c552500Lev = weakReference.get();
                        } else {
                            c552500Lev = null;
                        }
                        if (c552500Lev == null) {
                            IMLog.LIZJ("getViewAt, cellData is null");
                        }
                        if (c552500Lev == null) {
                            c552500Lev = new C552500Lev();
                        }
                        Integer numLJIJI = c552500Lev.LJIJI();
                        if (numLJIJI != null) {
                            iIntValue = numLJIJI.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (iIntValue != 1) {
                            if (iIntValue != 2) {
                                if (iIntValue != 3) {
                                    if (iIntValue != 4) {
                                        if (iIntValue != 5) {
                                            return LJFF();
                                        }
                                        return LIZIZ(c552500Lev);
                                    }
                                    return LJ(c552500Lev);
                                }
                                return LIZJ();
                            }
                            return LIZLLL(c552500Lev);
                        }
                        return LIZ(c552500Lev);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.desktopfriendpage.cha.imc27", "gvat", "java/lang/Throwable", ProfileManager.VERSION);
                        C559630LqQ.LJI(th, false, false, 14);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getViewAt, error, ");
                        sb3.append(th.getMessage());
                        IMLog.LIZJ(StringBuilderCache.release(sb3));
                        return LJFF();
                    }
                }
                Context context = this.LIZ;
                Intrinsics.checkNotNull(context);
                RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d002f);
                Bundle bundle = new Bundle();
                bundle.putInt("widget_id", this.LIZIZ);
                bundle.putString("click_widget_type", "edit_widget");
                Intent intent2 = new Intent();
                intent2.putExtras(bundle);
                remoteViews.setOnClickFillInIntent(R.id.bs, intent2);
                return remoteViews;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00db  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x012d  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.widget.RemoteViews LIZ(X.C552500Lev r7) {
                /*
                    Method dump skipped, instructions count: 311
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C552650LfA.LIZ(X.0Lev):android.widget.RemoteViews");
            }

            /* JADX WARN: Removed duplicated region for block: B:50:0x0146  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.widget.RemoteViews LIZIZ(X.C552500Lev r10) {
                /*
                    Method dump skipped, instructions count: 329
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C552650LfA.LIZIZ(X.0Lev):android.widget.RemoteViews");
            }

            /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.widget.RemoteViews LJ(X.C552500Lev r9) {
                /*
                    Method dump skipped, instructions count: 324
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C552650LfA.LJ(X.0Lev):android.widget.RemoteViews");
            }

            {
                Intrinsics.checkNotNullParameter(intent, "intent");
                this.LIZ = applicationContext == null ? C1740710vI2.LIZJ() : applicationContext;
                int intExtra = intent.getIntExtra("appWidgetId", 0);
                this.LIZIZ = intExtra;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onGetViewFactory, wid=");
                sb2.append(intExtra);
                sb2.append(", ");
                sb2.append(this);
                IMLog.i("IMChatRemoteViewsFactory", StringBuilderCache.release(sb2));
            }
        };
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(IMFriendWidgetService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(IMFriendWidgetService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(IMFriendWidgetService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iOnStartCommand;
    }
}

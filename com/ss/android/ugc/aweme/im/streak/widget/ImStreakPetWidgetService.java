package com.ss.android.ugc.aweme.im.streak.widget;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakPetWidgetWebpExp;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ImStreakPetWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(final Intent intent) {
        final Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new RemoteViewsService.RemoteViewsFactory(applicationContext, intent) { // from class: X.0LfB
            public C552500Lev LIZ;
            public final int LIZIZ;
            public final Context LIZJ;

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final int getCount() {
                return 2;
            }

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
            public final void onDestroy() {
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final RemoteViews getLoadingView() {
                return LIZ();
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final void onCreate() {
                this.LIZ = C552550Lf0.LIZ.get(Integer.valueOf(this.LIZIZ));
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final void onDataSetChanged() {
                this.LIZ = C552550Lf0.LIZ.get(Integer.valueOf(this.LIZIZ));
            }

            public final RemoteViews LIZ() {
                Context context = this.LIZJ;
                Intrinsics.checkNotNull(context);
                RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d009b);
                Bundle bundle = new Bundle();
                bundle.putString("click_widget_type", "chat_room");
                Intent intent2 = new Intent();
                intent2.putExtras(bundle);
                remoteViews.setOnClickFillInIntent(R.id.lv, intent2);
                return remoteViews;
            }

            @Override // android.widget.RemoteViewsService.RemoteViewsFactory
            public final RemoteViews getViewAt(int i) {
                Integer numLJIJI;
                C552510Lew c552510LewLJI;
                Bitmap bitmap;
                C552510Lew c552510LewLJI2;
                Bitmap bitmap2;
                C552510Lew c552510LewLJI3;
                Bitmap bitmap3;
                C552510Lew c552510LewLJI4;
                C552500Lev c552500Lev;
                C552510Lew c552510LewLJI5;
                List<Bitmap> list;
                Bitmap bitmap4;
                Bitmap bitmap5;
                C552510Lew c552510LewLJI6;
                C552510Lew c552510LewLJI7;
                List<Bitmap> list2;
                C552510Lew c552510LewLJI8;
                String strLJIIZILJ = null;
                if (i == 0) {
                    if (this.LIZJ == null) {
                        return null;
                    }
                    if (PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON()) {
                        return LIZ();
                    }
                    C552500Lev c552500Lev2 = this.LIZ;
                    if (c552500Lev2 == null) {
                        return LIZ();
                    }
                    Integer numLJIJI2 = c552500Lev2.LJIJI();
                    if (numLJIJI2 != null && (numLJIJI2.intValue() == 6 || numLJIJI2.intValue() == 2 || numLJIJI2.intValue() == 7)) {
                        C552500Lev c552500Lev3 = this.LIZ;
                        if (c552500Lev3 != null) {
                            numLJIJI = c552500Lev3.LJIJI();
                        } else {
                            numLJIJI = null;
                        }
                        Context context = this.LIZJ;
                        Intrinsics.checkNotNull(context);
                        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d1c89);
                        if (IMStreakPetWidgetWebpExp.LIZ() && (c552500Lev = this.LIZ) != null && (c552510LewLJI5 = c552500Lev.LJI()) != null && (list = c552510LewLJI5.LJIIJ) != null && (!list.isEmpty())) {
                            remoteViews.setViewVisibility(R.id.lw, 0);
                            remoteViews.setViewVisibility(R.id.le__res_0x7f0a4da6, 0);
                            C552500Lev c552500Lev4 = this.LIZ;
                            if (c552500Lev4 != null && (c552510LewLJI8 = c552500Lev4.LJI()) != null) {
                                bitmap4 = c552510LewLJI8.LJIIJJI;
                            } else {
                                bitmap4 = null;
                            }
                            remoteViews.setImageViewBitmap(R.id.lw, bitmap4);
                            C552500Lev c552500Lev5 = this.LIZ;
                            if (c552500Lev5 != null && (c552510LewLJI7 = c552500Lev5.LJI()) != null && (list2 = c552510LewLJI7.LJIIJ) != null) {
                                for (Bitmap bitmap6 : list2) {
                                    Context context2 = this.LIZJ;
                                    Intrinsics.checkNotNull(context2);
                                    RemoteViews remoteViews2 = new RemoteViews(context2.getPackageName(), R.layout.__res_0x7f0d1d03);
                                    remoteViews2.setImageViewBitmap(R.id.jyh, bitmap6);
                                    remoteViews.addView(R.id.le__res_0x7f0a4da6, remoteViews2);
                                }
                            }
                            C552500Lev c552500Lev6 = this.LIZ;
                            if (c552500Lev6 != null && (c552510LewLJI6 = c552500Lev6.LJI()) != null) {
                                bitmap5 = c552510LewLJI6.LJIIIZ;
                            } else {
                                bitmap5 = null;
                            }
                            remoteViews.setImageViewBitmap(R.id.le__res_0x7f0a4da5, bitmap5);
                        } else {
                            C552500Lev c552500Lev7 = this.LIZ;
                            if (c552500Lev7 != null && (c552510LewLJI2 = c552500Lev7.LJI()) != null && c552510LewLJI2.LJIIJJI != null) {
                                C552500Lev c552500Lev8 = this.LIZ;
                                if (c552500Lev8 != null && (c552510LewLJI4 = c552500Lev8.LJI()) != null) {
                                    bitmap2 = c552510LewLJI4.LJIIJJI;
                                } else {
                                    bitmap2 = null;
                                }
                                remoteViews.setImageViewBitmap(R.id.lw, bitmap2);
                                remoteViews.removeAllViews(R.id.le__res_0x7f0a4da6);
                                remoteViews.setViewVisibility(R.id.lw, 0);
                                C552500Lev c552500Lev9 = this.LIZ;
                                if (c552500Lev9 != null && (c552510LewLJI3 = c552500Lev9.LJI()) != null && (bitmap3 = c552510LewLJI3.LJIIIZ) != null) {
                                    remoteViews.setImageViewBitmap(R.id.le__res_0x7f0a4da5, bitmap3);
                                }
                                remoteViews.setViewVisibility(R.id.lw, 0);
                            } else {
                                C552500Lev c552500Lev10 = this.LIZ;
                                if (c552500Lev10 != null && (c552510LewLJI = c552500Lev10.LJI()) != null && (bitmap = c552510LewLJI.LJIIIZ) != null) {
                                    remoteViews.setImageViewBitmap(R.id.le__res_0x7f0a4da5, bitmap);
                                }
                                remoteViews.removeAllViews(R.id.le__res_0x7f0a4da6);
                                remoteViews.setImageViewBitmap(R.id.lw, null);
                            }
                        }
                        Bundle bundle = new Bundle();
                        C552500Lev c552500Lev11 = this.LIZ;
                        if (c552500Lev11 != null) {
                            strLJIIZILJ = c552500Lev11.LJIIIIZZ();
                        }
                        bundle.putString("conversation_id", strLJIIZILJ);
                        bundle.putString("click_widget_type", "chat_room");
                        if (numLJIJI != null && numLJIJI.intValue() == 2) {
                            bundle.putInt("widget_type", 2);
                        } else {
                            bundle.putBoolean("open_achieve_page", true);
                        }
                        Intent intent2 = new Intent();
                        intent2.putExtras(bundle);
                        remoteViews.setOnClickFillInIntent(R.id.lv, intent2);
                        return remoteViews;
                    }
                    return LIZ();
                }
                if (this.LIZJ == null) {
                    return null;
                }
                Context context3 = this.LIZJ;
                Intrinsics.checkNotNull(context3);
                RemoteViews remoteViews3 = new RemoteViews(context3.getPackageName(), R.layout.__res_0x7f0d1c88);
                Bundle bundle2 = new Bundle();
                bundle2.putInt("widget_id", this.LIZIZ);
                bundle2.putString("click_widget_type", "edit_widget");
                C552500Lev c552500Lev12 = this.LIZ;
                if (c552500Lev12 != null) {
                    strLJIIZILJ = c552500Lev12.LJIIZILJ();
                }
                bundle2.putString("sec_uid", strLJIIZILJ);
                Intent intent3 = new Intent();
                intent3.putExtras(bundle2);
                remoteViews3.setOnClickFillInIntent(R.id.bs, intent3);
                return remoteViews3;
            }

            {
                Intrinsics.checkNotNullParameter(applicationContext, "context");
                this.LIZJ = applicationContext;
                this.LIZIZ = intent != null ? intent.getIntExtra("appWidgetId", 0) : 0;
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
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(ImStreakPetWidgetService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ImStreakPetWidgetService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(ImStreakPetWidgetService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return 2;
    }
}

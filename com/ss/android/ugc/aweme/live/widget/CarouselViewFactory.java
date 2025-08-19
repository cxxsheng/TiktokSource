package com.ss.android.ugc.aweme.live.widget;

import X.C1EWD;
import X.C266440APn;
import X.C422510Gak;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes19.dex */
public final class CarouselViewFactory implements RemoteViewsService.RemoteViewsFactory {
    public WeakReference<List<FeedItem>> LIZ;
    public int LIZIZ;

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final int getCount() {
        C1EWD.LIZJ(4, "CarouselViewFactory", "getCount: ");
        return this.LIZIZ;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final int getViewTypeCount() {
        C1EWD.LIZJ(4, "CarouselViewFactory", "getViewTypeCount: ");
        return this.LIZIZ;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onCreate() {
        C1EWD.LIZJ(4, "CarouselViewFactory", "onCreate: ");
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onDestroy() {
        C1EWD.LIZJ(4, "CarouselViewFactory", "onDestroy: ");
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final RemoteViews getLoadingView() {
        C1EWD.LIZJ(4, "CarouselViewFactory", "getLoadingView: ");
        return LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), LIZ());
    }

    public static boolean LIZ() {
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        boolean zIsLiveAvailable = LiveOuterService.LLLLLLIL().isLiveAvailable();
        if (!zIsLogin || !zIsLiveAvailable || ComplianceServiceProvider.teenModeService().isTeenModeON() || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || ComplianceServiceProvider.businessService().isGuestMode()) {
            return true;
        }
        return false;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onDataSetChanged() {
        List<FeedItem> listLIZ;
        List<FeedItem> list;
        C1EWD.LIZJ(4, "CarouselViewFactory", "onDataSetChanged: ");
        List list2 = null;
        int size = 1;
        if (LIZ()) {
            this.LIZ = new WeakReference<>(null);
            this.LIZIZ = 1;
            return;
        }
        C422510Gak c422510Gak = CarouselWidgetPreloadUtils.LIZ;
        synchronized (c422510Gak) {
            listLIZ = c422510Gak.LIZ();
        }
        WeakReference<List<FeedItem>> weakReference = new WeakReference<>(listLIZ);
        this.LIZ = weakReference;
        List<FeedItem> list3 = weakReference.get();
        if (list3 == null || list3.isEmpty()) {
            String stringJustDisk = CarouselWidgetPreloadUtils.LIZIZ.getStringJustDisk("live_small_widget_carousel_data_key", "");
            Intrinsics.checkNotNull(stringJustDisk);
            if (stringJustDisk.length() > 0) {
                try {
                    List list4 = (List) CarouselWidgetPreloadUtils.LIZJ.fromJson(stringJustDisk, new TypeToken<List<? extends FeedItem>>() { // from class: X.0AmC
                    }.getType());
                    CarouselWidgetPreloadUtils.LIZJ(list4);
                    list2 = list4;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.w.car48", "gked", "java/lang/Exception", ProfileManager.VERSION);
                    C1EWD.LIZJ(4, "CarouselWidgetPreloadUtils", e.toString());
                }
            }
            this.LIZ = new WeakReference<>(list2);
        }
        WeakReference<List<FeedItem>> weakReference2 = this.LIZ;
        if (weakReference2 != null && (list = weakReference2.get()) != null) {
            size = list.size();
        }
        this.LIZIZ = size;
    }

    public CarouselViewFactory(Intent intent) {
        this.LIZIZ = intent != null ? intent.getIntExtra("carousel_count", 6) : 6;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final long getItemId(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getItemId: ");
        sb.append(i);
        C1EWD.LIZJ(4, "CarouselViewFactory", StringBuilderCache.release(sb));
        return i;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final RemoteViews getViewAt(int i) {
        List<FeedItem> list;
        List<String> urls;
        String idString;
        User owner;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getViewAt: ");
        sb.append(i);
        C1EWD.LIZJ(4, "CarouselViewFactory", StringBuilderCache.release(sb));
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (LIZ()) {
            return LIZIZ(applicationContext, true);
        }
        WeakReference<List<FeedItem>> weakReference = this.LIZ;
        if (weakReference != null) {
            list = weakReference.get();
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            FeedItem data = list.get(i % list.size());
            ImageModel imageModelLIZ = C266440APn.LIZ(data);
            if (imageModelLIZ != null) {
                urls = imageModelLIZ.getUrls();
            } else {
                urls = null;
            }
            Bitmap bitmap = (Bitmap) BuildersKt__BuildersKt.runBlocking$default(null, new CarouselViewFactory$getViewAt$bitmap$1(urls, this, applicationContext, null), 1, null);
            RemoteViews remoteViews = new RemoteViews(applicationContext.getPackageName(), R.layout.__res_0x7f0d0041);
            remoteViews.setImageViewBitmap(R.id.b3, bitmap);
            remoteViews.setTextViewText(R.id.tv_title, C266440APn.LIZLLL(data));
            remoteViews.setTextViewText(R.id.w0m, C266440APn.LIZIZ(data));
            remoteViews.setViewVisibility(R.id.bx, 8);
            remoteViews.setViewVisibility(R.id._8_res_0x7f0a001f, 0);
            if (C266440APn.LJ(data)) {
                remoteViews.setViewVisibility(R.id.i5, 0);
                remoteViews.setViewVisibility(R.id.i1, 8);
                Intrinsics.checkNotNullParameter(data, "data");
                String string = LiveAppWidgetJumpHelper.LJFF(data, true).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                remoteViews.setOnClickFillInIntent(R.id.b3, LiveAppWidgetJumpHelper.LIZ(string));
            } else {
                remoteViews.setViewVisibility(R.id.i5, 8);
                remoteViews.setViewVisibility(R.id.i1, 0);
                Intrinsics.checkNotNullParameter(data, "data");
                String string2 = LiveAppWidgetJumpHelper.LJIIJ(C266440APn.LIZJ(data), true).toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                remoteViews.setOnClickFillInIntent(R.id.b3, LiveAppWidgetJumpHelper.LIZ(string2));
            }
            if (this.LIZIZ > 1) {
                remoteViews.setViewVisibility(R.id.b__res_0x7f0a0073, 0);
                Intent intent = new Intent();
                intent.putExtra("item_position", i);
                Room room = data.getRoom();
                if (room == null || (owner = room.getOwner()) == null || (idString = owner.getIdString()) == null) {
                    idString = "";
                }
                intent.putExtra("anchor_id", idString);
                remoteViews.setOnClickFillInIntent(R.id.b__res_0x7f0a0073, intent);
            }
            return remoteViews;
        }
        return LIZIZ(applicationContext, false);
    }

    public static RemoteViews LIZIZ(Context context, boolean z) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0040);
        boolean zIsLiveAvailable = LiveOuterService.LLLLLLIL().isLiveAvailable();
        if (z) {
            remoteViews.setTextViewText(R.id.tv_title, "打开抖音获取关注的直播");
            remoteViews.setTextViewText(R.id.ir, "打开抖音");
        } else {
            remoteViews.setTextViewText(R.id.tv_title, "你暂无关注的主播开播");
            remoteViews.setTextViewText(R.id.ir, "发现直播");
        }
        if (zIsLiveAvailable) {
            remoteViews.setOnClickFillInIntent(R.id.b3, LiveAppWidgetJumpHelper.LJI());
            remoteViews.setOnClickFillInIntent(R.id.ir, LiveAppWidgetJumpHelper.LJI());
            return remoteViews;
        }
        String string = LiveAppWidgetJumpHelper.LJIIIIZZ(true).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        remoteViews.setOnClickFillInIntent(R.id.b3, LiveAppWidgetJumpHelper.LIZ(string));
        String string2 = LiveAppWidgetJumpHelper.LJIIIIZZ(true).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        remoteViews.setOnClickFillInIntent(R.id.ir, LiveAppWidgetJumpHelper.LIZ(string2));
        return remoteViews;
    }
}

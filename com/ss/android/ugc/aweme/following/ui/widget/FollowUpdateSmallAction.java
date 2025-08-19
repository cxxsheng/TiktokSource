package com.ss.android.ugc.aweme.following.ui.widget;

import X.AbstractC1564410qhg;
import X.AbstractC464630I3u;
import X.C1112940exV;
import X.C1113350eyA;
import X.C1116010f2S;
import X.C1116040f2V;
import X.C1116050f2W;
import X.C1116190f2k;
import X.C1116260f2r;
import X.C1116380f33;
import X.C1116390f34;
import X.C1116680f3X;
import X.C1116740f3d;
import X.C1116760f3f;
import X.C1117000f43;
import X.C398180Fcb;
import X.C444420HOb;
import X.C464600I3r;
import X.InterfaceC1116770f3g;
import X.InterfaceC1117050f48;
import X.InterfaceC288470BCg;
import X.InterfaceC464590I3q;
import Y.AConsumerS112S0100000_25;
import Y.AFunctionS458S0100000_25;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.RomStatusUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.following.model.FollowWidgetUpdateResponse;
import com.ss.android.ugc.aweme.following.model.WidgetUserInfo;
import com.ss.android.ugc.aweme.following.ui.widget.FollowUpdateSmallAction;
import com.ss.android.ugc.aweme.following.ui.widget.FollowUpdateSmallAction$updateWidgetsNormal$1$1;
import com.ss.android.ugc.aweme.following.utils.FollowUpdateWidgetManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FollowUpdateSmallAction extends BaseDesktopWidgetAction {
    public static final FollowUpdateSmallAction f = new FollowUpdateSmallAction();
    public static final AppWidgetKey g = AppWidgetKey.HOMEPAGE_FOLLOW_SMALL_WIDGET;
    public static final C1116260f2r h = new C398180Fcb() { // from class: X.0f2r
        {
            FollowUpdateSmallAction followUpdateSmallAction = FollowUpdateSmallAction.f;
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            FollowUpdateWidgetManager.LIZ.LJ(intent, true);
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZJ(Context context, int i2, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            super.LIZJ(context, i2, bundle);
            Keva keva = C1117110f4E.LIZ;
            C1117110f4E.LIZ(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(i2)));
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
            String string;
            FollowWidgetUpdateResponse followWidgetUpdateResponse;
            List<WidgetUserInfo> userList;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
            if (bundle != null && (string = bundle.getString("operation")) != null) {
                int iHashCode = string.hashCode();
                int i2 = R.id.button;
                double d = 155.0d;
                int i3 = R.id.content;
                boolean z = true;
                switch (iHashCode) {
                    case -1039745817:
                        if (string.equals(LiveAudienceAvatarConfig.DEFAULT)) {
                            Object obj = bundle.get("follow_widget_update_response");
                            if (obj instanceof FollowWidgetUpdateResponse) {
                                followWidgetUpdateResponse = (FollowWidgetUpdateResponse) obj;
                            } else {
                                followWidgetUpdateResponse = null;
                            }
                            FollowUpdateSmallAction.f.getClass();
                            if (followWidgetUpdateResponse != null && (userList = followWidgetUpdateResponse.getUserList()) != null) {
                                ArrayList arrayList = new ArrayList();
                                Iterator<T> it = userList.iterator();
                                while (it.hasNext()) {
                                    UrlModel avatarThumb = ((WidgetUserInfo) it.next()).getAvatarThumb();
                                    if (avatarThumb != null) {
                                        arrayList.add(avatarThumb);
                                    }
                                }
                                Observable observableZip = Observable.zip(FollowUpdateWidgetManager.LIZIZ(UnitUtils.dp2px(52.0d), UnitUtils.dp2px(52.0d), arrayList), new AFunctionS458S0100000_25((FollowUpdateSmallAction$updateWidgetsNormal$1$1) new Function1<Object[], List<? extends Bitmap>>() { // from class: com.ss.android.ugc.aweme.following.ui.widget.FollowUpdateSmallAction$updateWidgetsNormal$1$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ List<? extends Bitmap> invoke(Object[] objArr) {
                                        Object[] bitmaps = objArr;
                                        Intrinsics.checkNotNullParameter(bitmaps, "bitmaps");
                                        List list = ArraysKt___ArraysKt.toList(bitmaps);
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj2 : list) {
                                            if ((obj2 instanceof Bitmap) && obj2 != null) {
                                                arrayList2.add(obj2);
                                            }
                                        }
                                        return arrayList2;
                                    }
                                }, 3));
                                Intrinsics.checkNotNullExpressionValue(observableZip, "zip(...)");
                                C0G0B.LIZ(observableZip).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(widgetIds, followWidgetUpdateResponse, 21), 47));
                                break;
                            }
                        }
                        break;
                    case -892246040:
                        if (string.equals("teen_mode")) {
                            FollowUpdateSmallAction.f.getClass();
                            for (int i4 : widgetIds) {
                                AppContextManager appContextManager = AppContextManager.INSTANCE;
                                RemoteViews remoteViews = new RemoteViews(appContextManager.getApplicationContext().getPackageName(), R.layout.__res_0x7f0d001e);
                                remoteViews.setOnClickPendingIntent(R.id.bp, FollowUpdateSmallAction.f.LJJIJLIJ(appContextManager.getApplicationContext(), i4, null, "other"));
                                C464620I3t.LJ(i4, remoteViews, null);
                            }
                            break;
                        }
                        break;
                    case -585545149:
                        if (string.equals("un_login")) {
                            FollowUpdateSmallAction.f.getClass();
                            int length = widgetIds.length;
                            int i5 = 0;
                            while (i5 < length) {
                                int i6 = widgetIds[i5];
                                AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                                Bitmap bitmapCopy = BitmapFactory.decodeResource(appContextManager2.getApplicationContext().getResources(), R.drawable.__res_0x7f080085).copy(Bitmap.Config.ARGB_8888, z);
                                RemoteViews remoteViews2 = new RemoteViews(appContextManager2.getApplicationContext().getPackageName(), R.layout.__res_0x7f0d001f);
                                remoteViews2.setInt(i3, "setText", R.string.__res_0x7f110020);
                                remoteViews2.setInt(R.id.button, "setText", R.string.__res_0x7f11001f);
                                int i7 = C1098004Bb.LIZ;
                                Intrinsics.checkNotNull(bitmapCopy);
                                remoteViews2.setImageViewBitmap(R.id.image, C1098004Bb.LIZIZ(bitmapCopy, UnitUtils.dp2px(22.0d), UnitUtils.dp2px(155.0d), UnitUtils.dp2px(72.0d)));
                                remoteViews2.setOnClickPendingIntent(R.id.bm, FollowUpdateSmallAction.f.LJJIJLIJ(appContextManager2.getApplicationContext(), i6, null, "other"));
                                C464620I3t.LJ(i6, remoteViews2, null);
                                i5++;
                                z = true;
                                i3 = R.id.content;
                            }
                            break;
                        }
                        break;
                    case -321547549:
                        if (string.equals("empty_follow")) {
                            FollowUpdateSmallAction.f.getClass();
                            int length2 = widgetIds.length;
                            int i8 = 0;
                            while (i8 < length2) {
                                int i9 = widgetIds[i8];
                                AppContextManager appContextManager3 = AppContextManager.INSTANCE;
                                Bitmap bitmapCopy2 = BitmapFactory.decodeResource(appContextManager3.getApplicationContext().getResources(), R.drawable.__res_0x7f080085).copy(Bitmap.Config.ARGB_8888, true);
                                RemoteViews remoteViews3 = new RemoteViews(appContextManager3.getApplicationContext().getPackageName(), R.layout.__res_0x7f0d001f);
                                remoteViews3.setInt(R.id.content, "setText", R.string.__res_0x7f11001b);
                                remoteViews3.setInt(i2, "setText", R.string.__res_0x7f11001a);
                                int i10 = C1098004Bb.LIZ;
                                Intrinsics.checkNotNull(bitmapCopy2);
                                remoteViews3.setImageViewBitmap(R.id.image, C1098004Bb.LIZIZ(bitmapCopy2, UnitUtils.dp2px(22.0d), UnitUtils.dp2px(d), UnitUtils.dp2px(72.0d)));
                                remoteViews3.setOnClickPendingIntent(R.id.bm, FollowUpdateSmallAction.f.LJJIJLIJ(appContextManager3.getApplicationContext(), i9, null, "other"));
                                C464620I3t.LJ(i9, remoteViews3, null);
                                i8++;
                                i2 = R.id.button;
                                d = 155.0d;
                            }
                            break;
                        }
                        break;
                }
            }
        }
    };
    public static final Function0<String> i = AFLambdaS306S0000000_10.get$arr$(211);

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        return 1800000L;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return h;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.HOMEPAGE_FOLLOW_SMALL_WIDGET;
    }

    public static Bitmap LJJIJL(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            C1116190f2k c1116190f2k = new AbstractC1564410qhg() { // from class: X.0f2k
            };
            if (!c1116190f2k.LIZ(str)) {
                return null;
            }
            return c1116190f2k.LIZIZ(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.ui.w.fol66", "gbitfgec", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final List<AbstractC464630I3u> LJIL(final AppWidgetKey key, Bundle bundle) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(key, "key");
        AppWidgetUtils.LIZ.getRomStatus().getClass();
        if (RomStatusUtil.LJI()) {
            C1116380f33 c1116380f33 = new C1116380f33();
            c1116380f33.LIZ(key);
            c1116380f33.LIZIZ = new C1116740f3d("添加关注的人到桌面", "在手机桌面及时看到关心的人更新", "去添加", "暂不", -1, null, null, LJJIJL("follow_widget_guide/auto_install_guide.png"), 96);
            c1116380f33.LIZLLL = new InterfaceC1116770f3g() { // from class: X.0f2j
                @Override // X.InterfaceC1116770f3g
                public final void LJ(Bundle bundle2) {
                }

                @Override // X.InterfaceC1116770f3g
                public final void LJFF(Bundle bundle2) {
                }

                @Override // X.InterfaceC1116770f3g
                public final void LJI(Bundle bundle2) {
                }

                @Override // X.InterfaceC1116770f3g
                public final void LIZ(Bundle bundle2) {
                    FollowUpdateSmallAction.f.LJJIJIIJI("show", "inquiry_guide", "", null, null, null);
                }

                @Override // X.InterfaceC1116770f3g
                public final void LIZIZ(Bundle bundle2) {
                    C1116210f2m.LIZ("add");
                    FollowUpdateSmallAction.f.LJJIJIIJI("click", "inquiry_guide", "install", null, null, null);
                }

                @Override // X.InterfaceC1116770f3g
                public final void LIZJ(Bundle bundle2) {
                    C1116210f2m.LIZ("cancel");
                    FollowUpdateSmallAction.f.LJJIJIIJI("click", "inquiry_guide", "cancel", null, null, null);
                }

                @Override // X.InterfaceC1116770f3g
                public final void LIZLLL(Bundle bundle2) {
                    C1116210f2m.LIZ("close");
                    FollowUpdateSmallAction.f.LJJIJIIJI("click", "inquiry_guide", "close", null, null, null);
                }
            };
            c1116380f33.LIZJ = 180;
            C1116680f3X c1116680f3X = new C1116680f3X(new C1116390f34(c1116380f33));
            C1112940exV c1112940exV = new C1112940exV();
            c1112940exV.LIZ(key);
            c1112940exV.LIZIZ = new InterfaceC1117050f48() { // from class: X.0f2a
                @Override // X.InterfaceC1117050f48
                public final void LIZ(Bundle bundle2) {
                    FollowUpdateSmallAction.f.LJJIJIIJI("click", "add_pop", "close", null, null, null);
                }

                @Override // X.InterfaceC1117050f48
                public final void LIZIZ(Bundle bundle2) {
                    FollowUpdateSmallAction.f.LJJIJIIJI("show", "add_pop", "", null, null, null);
                }

                @Override // X.InterfaceC1117050f48
                public final void LIZJ(Bundle bundle2) {
                    DmtToast.makeNeutralToast(ActivityStack.getValidTopActivity(), "安装成功，请到桌面查看").show();
                    FollowUpdateSmallAction.f.LJJIJIIJI("click", "add_pop", "confirm", null, null, null);
                }
            };
            return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC464630I3u[]{c1116680f3X, new C1117000f43(new C1113350eyA(c1112940exV))});
        }
        C1116050f2W c1116050f2W = new C1116050f2W();
        c1116050f2W.LIZ(key);
        C1116760f3f[] c1116760f3fArr = new C1116760f3f[3];
        if (C444420HOb.LIZ()) {
            str = "返回桌面，双指捏合";
        } else {
            str = "返回桌面，长按空白区";
        }
        if (C444420HOb.LIZ()) {
            str2 = "在桌面双指捏合，直到底部出现添加工具";
        } else {
            str2 = "在桌面长按空白区，直到底部出现添加工具";
        }
        if (C444420HOb.LIZ()) {
            str3 = "follow_widget_guide/img_1_android.png";
        } else {
            str3 = "follow_widget_guide/img_1_long_press_android.png";
        }
        c1116760f3fArr[0] = new C1116760f3f(0, 25, LJJIJL(str3), str, str2, null);
        c1116760f3fArr[1] = new C1116760f3f(0, 25, LJJIJL("follow_widget_guide/img_2_android.png"), "点击“添加工具”", "点击屏幕下方的“添加工具”按钮 不同手机称呼不同", null);
        c1116760f3fArr[2] = new C1116760f3f(0, 25, LJJIJL("follow_widget_guide/img_3_android.png"), "找到“抖音关注”", "滑动组件列表，找到“抖音关注”，长按拖入桌面", null);
        List<C1116760f3f> showResources = CollectionsKt__CollectionsKt.mutableListOf(c1116760f3fArr);
        Intrinsics.checkNotNullParameter(showResources, "showResources");
        c1116050f2W.LIZJ = showResources;
        c1116050f2W.LIZLLL = R.style.__res_0x7f1207bb;
        c1116050f2W.LJ = new InterfaceC288470BCg() { // from class: X.0f2Z
            @Override // X.InterfaceC288470BCg
            public final void LIZLLL(int i2, int i3) {
            }

            @Override // X.InterfaceC288470BCg
            public final void LJFF(int i2, Bundle bundle2) {
            }

            @Override // X.InterfaceC288470BCg
            public final void LIZ(int i2) {
                FollowUpdateSmallAction.f.LJJIJIIJI("click", "multi_pic_teach", "next", null, null, null);
            }

            @Override // X.InterfaceC288470BCg
            public final void LIZJ(Bundle bundle2) {
                FollowUpdateSmallAction.f.LJJIJIIJI("show", "multi_pic_teach", "", null, null, null);
            }

            @Override // X.InterfaceC288470BCg
            public final void LJ(int i2, Bundle bundle2) {
                FollowUpdateSmallAction.f.LJJIJIIJI("click", "multi_pic_teach", "close", null, null, null);
            }

            @Override // X.InterfaceC288470BCg
            public final void LIZIZ(int i2, Bundle bundle2) {
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
                C1116340f2z.LIZIZ(validTopActivity, key);
                FollowUpdateSmallAction.f.LJJIJIIJI("click", "multi_pic_teach", "finish", null, null, null);
            }
        };
        return CollectionsKt__CollectionsJVMKt.listOf(new C1116010f2S(new C1116040f2V(c1116050f2W)));
    }

    public final PendingIntent LJJIJLIJ(Context context, int i2, FollowWidgetUpdateResponse followWidgetUpdateResponse, String str) {
        String strJoinToString$default;
        String string;
        List<String> itemIdList;
        String str2 = "";
        if (followWidgetUpdateResponse == null || (itemIdList = followWidgetUpdateResponse.getItemIdList()) == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(itemIdList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) == null) {
            strJoinToString$default = "";
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//aweme/follow_relation/widget_splash");
        smartRouteBuildRoute.withParam("pushIds", strJoinToString$default);
        smartRouteBuildRoute.withParam("click_area", str);
        if (followWidgetUpdateResponse != null && (string = Integer.valueOf(followWidgetUpdateResponse.getVideoUpdateCount()).toString()) != null) {
            str2 = string;
        }
        smartRouteBuildRoute.withParam("widget_num", str2);
        Intent intentAddFlags = smartRouteBuildRoute.buildIntent().setFlags(268435456).addFlags(67108864);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        if (C464600I3r.LIZ()) {
            LJIILIIL(i2, intentAddFlags, g, str, "widget", i.invoke());
        }
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, i2 + (str.hashCode() * 31), intentAddFlags, 201326592);
        Intrinsics.checkNotNullExpressionValue(pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity, "getActivity(...)");
        return pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity;
    }
}

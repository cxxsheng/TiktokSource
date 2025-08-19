package com.bytedance.android.ug.expore.widget.desktopguide;

import X.AbstractC1113390eyE;
import X.C091H;
import X.C1920750zyQ;
import X.C398180Fcb;
import X.InterfaceC464590I3q;
import Y.AConsumerS92S0100000_4;
import android.app.PendingIntent;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconLiveAction;
import com.bytedance.android.ug.expore.widget.live.LiveWidgetRedDotApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DesktopIconLiveAction extends AbstractC1113390eyE {
    public static String h;
    public static C1920750zyQ j;
    public static C1920750zyQ k;
    public static final DesktopIconLiveAction g = new DesktopIconLiveAction();
    public static final Keva i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("live_icon_keva_repo", 1);
    public static final C091H l = new C398180Fcb() { // from class: X.091H
        {
            DesktopIconLiveAction desktopIconLiveAction = DesktopIconLiveAction.g;
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIJ(Context context, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            C1920750zyQ c1920750zyQ = DesktopIconLiveAction.j;
            if (c1920750zyQ != null) {
                c1920750zyQ.onClick();
            }
            C1920750zyQ c1920750zyQ2 = DesktopIconLiveAction.k;
            if (c1920750zyQ2 != null) {
                c1920750zyQ2.onClick();
            }
            DesktopIconLiveAction.g.getClass();
            ((LiveWidgetRedDotApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://webcast.amemv.com").build().create(LiveWidgetRedDotApi.class)).deleteWidgetRedDotResponse("live_widget_icon").subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(125), 4), new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(126), 4));
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZJ(Context context, int i2, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            super.LIZJ(context, i2, bundle);
            DesktopIconLiveAction.i.clear();
            C1920750zyQ c1920750zyQ = DesktopIconLiveAction.j;
            if (c1920750zyQ != null) {
                c1920750zyQ.LIZJ.clear();
            }
            C1920750zyQ c1920750zyQ2 = DesktopIconLiveAction.k;
            if (c1920750zyQ2 != null) {
                c1920750zyQ2.LIZJ.clear();
            }
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public static final Function0<String> f7306m = AFLambdaS300S0000000_4.get$arr$(95);

    @Override // X.AbstractC1113390eyE, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final long LJIJJLI() {
        return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return l;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.DESKTOP_ICON_LIVE;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final Bundle LJIJ(int i2, Bundle bundle, Uri uri) {
        Bundle bundle2 = new Bundle();
        String string = i.getString("desktop_app_red_badge_show_type", "");
        Intrinsics.checkNotNull(string);
        if (string.length() > 0) {
            bundle2.putString("is_desktop_app_red_badge", ProfileManager.VERSION);
            bundle2.putString("desktop_app_red_badge_show_type", string);
        }
        return bundle2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, "app_version_update") == false) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.widget.RemoteViews LJIJJ(android.content.Context r24, com.example.ug.explore.api.widget.AppWidgetKey r25, int r26, android.os.Bundle r27) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconLiveAction.LJIJJ(android.content.Context, com.example.ug.explore.api.widget.AppWidgetKey, int, android.os.Bundle):android.widget.RemoteViews");
    }

    @Override // X.AbstractC1113390eyE, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final PendingIntent LJIILLIIL(int i2, Context context, AppWidgetKey key, String schema, String clickTarget, String launchMode, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        String str3 = h;
        String str4 = null;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickUrl");
            str3 = null;
        }
        String queryParameter = Uri.parse(str3).getQueryParameter("desktop_app_red_badge_show_type");
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (queryParameter.length() > 0) {
            String str5 = h;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clickUrl");
            } else {
                str4 = str5;
            }
        } else {
            str4 = schema;
        }
        return super.LJIILLIIL(i2, context, key, str4, clickTarget, launchMode, str, str2);
    }
}

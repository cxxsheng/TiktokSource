package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar;

import X.C16ET;
import X.C1726060uuP;
import X.C1849320y7D;
import X.C1864330yVQ;
import X.C1866710yZG;
import X.InterfaceC1851520yAl;
import android.content.Context;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PopupWindowHelper implements DI {
    public final InjectionAware a;
    public final Context b;
    public final boolean c;
    public final Lazy d;
    public C1864330yVQ e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a;
    }

    public final void LIZ() {
        String str;
        InterfaceC1851520yAl friends = PlatformAbility.LIZIZ.getFriends();
        Context context = this.b;
        HashMap map = new HashMap();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("position", "add_friend_familiar");
        C1866710yZG.LJFF("follow_coin_type_click", c1849320y7D.builder());
        friends.LJJII(context, -1, "message_homepage", "message_homepage", "corner_plus_icon", map);
        C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D2.LJJIFFI("enter_from", "message_homepage");
        c1849320y7D2.LJJIFFI("enter_type", "corner_plus_icon");
        if (EnterpriseModeManager.LIZLLL()) {
            if (EnterpriseModeManager.LIZJ()) {
                str = "企业版";
            } else {
                str = "个人版本";
            }
            c1849320y7D2.LJJIFFI("status_version", str);
        }
        C1866710yZG.LJFF("click_add_friends", c1849320y7D2.builder());
    }

    public final void LIZIZ() {
        String str;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getAvTools().abHitCameraScan()) {
            C16ET c16etLIZ = C1726060uuP.LIZ(this.f, "start_scan_qr_code");
            c16etLIZ.LJFF = "smart_router";
            c16etLIZ.LIZJ.putExtra("enter_from", "message");
            c16etLIZ.LIZIZ();
            return;
        }
        C16ET c16etLIZ2 = C1726060uuP.LIZ("//aweme/scan", "scan_qr_code");
        platformAbility.getQrCodeScan().LJFF();
        c16etLIZ2.LIZJ.putExtra("finishAfterScan", false);
        platformAbility.getQrCodeScan().LJ();
        c16etLIZ2.LIZJ.putExtra("page_enter_from", "message_homepage");
        c16etLIZ2.LIZIZ();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "message_homepage");
        if (EnterpriseModeManager.LIZLLL()) {
            if (EnterpriseModeManager.LIZJ()) {
                str = "企业版";
            } else {
                str = "个人版本";
            }
            c1849320y7D.LJJIFFI("status_version", str);
        }
        C1866710yZG.LJFF("qr_code_scan_enter", c1849320y7D.builder());
    }

    public PopupWindowHelper(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.a = injectionAware;
        this.b = (Context) getInjectionAware().get(Context.class, null);
        this.c = ((Boolean) getInjectionAware().get(Boolean.class, "is_im_reduction")).booleanValue();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 642));
        this.f = "//studio/create?enter_scan=1&enter_scan_from=message_homepage&shoot_way=reality";
        this.g = "//studio/create/?open_album_only=true&type=album&tab_name=photo&tab_flag=2";
        this.h = "aweme://studio/create?shoot_way=diary_shoot&enter_method=click_corner_plus&enter_from=message";
        this.i = "//studio/edit_video/?type=original_text";
        this.j = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Ffe_lynx_im_user_setting%2Ftemplate.js&hide_bar=1&hide_nav_bar=1&hide_back=1&hide_back_close=1&hide_back_button=1&bounce_disable=1&disable_bounce=1&disable_bounces=1&status_bar_color=ffffff&loading_bgcolor=ffffff&status_font_dark=1&web_bg_color=ffffff&status_bar_color=black&type=fullscreen&pigeon_from_source=&PIGEON_BIZ_TYPE=";
    }
}

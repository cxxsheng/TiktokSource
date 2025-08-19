package com.ss.android.ugc.aweme.profile.ui.commercialize;

import X.AnonymousClass1086;
import X.C0XNL;
import X.C10CZ;
import X.C10W6;
import X.C2164508Tg;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.AvatarDecoration;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS182S0101000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AvatarDecorationEntryDelegate implements View.OnClickListener {
    public static final /* synthetic */ int s = 0;
    public final Context a;
    public final ViewGroup b;
    public final User c;
    public final String d;
    public boolean e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11909m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;

    public final AvatarDecoration LIZJ() {
        return AnonymousClass1086.LIZJ(this.c);
    }

    public final boolean LJ() {
        AvatarDecoration avatarDecorationLIZJ = LIZJ();
        if (avatarDecorationLIZJ == null || avatarDecorationLIZJ.isFirstPost()) {
            return false;
        }
        Integer num = avatarDecorationLIZJ.btnType;
        if (num != null && num.intValue() == 0) {
            return false;
        }
        return true;
    }

    public final <T extends View> Lazy<T> LJFF(int i) {
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS182S0101000_38(this, i, 1));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, AvatarDecorationEntryDelegate.class.getName());
            LIZIZ(this, view);
        }
    }

    public final void LIZLLL(String str) {
        User userLIZJ = C10W6.LIZJ();
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("author_id", userLIZJ.getUid()), TuplesKt.to("target_id", this.c.getUid()), TuplesKt.to("enter_from", this.d), TuplesKt.to("pendant_id", String.valueOf(AnonymousClass1086.LIZ(userLIZJ))), TuplesKt.to("activity_id", AnonymousClass1086.LIZIZ(userLIZJ))), "com.ss.android.ugc.aweme.profile.ui.commercialize.AvatarDecorationEntryDelegate", "com.ss.android.ugc.aweme.profile.ui.commercialize.AvatarDecorationEntryDelegate", "sendLog", "(Ljava/lang/String;)V", "0");
    }

    public final void LIZ(RemoteImageView remoteImageView, String str) {
        if (str == null) {
            str = "";
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.with(this.a);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad.intoImageView(remoteImageView);
        lightenImageRequestBuilderLoad.display();
    }

    public static void LIZIZ(AvatarDecorationEntryDelegate avatarDecorationEntryDelegate, View view) {
        String simpleName;
        Integer num;
        C10CZ.LIZIZ(avatarDecorationEntryDelegate.a, avatarDecorationEntryDelegate.c, avatarDecorationEntryDelegate.d);
        AvatarDecoration avatarDecorationLIZJ = avatarDecorationEntryDelegate.LIZJ();
        if (avatarDecorationLIZJ == null || (num = avatarDecorationLIZJ.btnType) == null || num.intValue() != 0) {
            avatarDecorationEntryDelegate.LIZLLL("headdecoration_button_click");
            if (avatarDecorationEntryDelegate.e) {
                C2164508Tg.LIZ(avatarDecorationEntryDelegate.d);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(avatarDecorationEntryDelegate.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.com1.ava13", "com_ss_android_ugc_aweme_profile_ui_commercialize_AvatarDecorationEntryDelegate_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public AvatarDecorationEntryDelegate(Context context, ViewGroup rootView, User curUser) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(curUser, "curUser");
        this.a = context;
        this.b = rootView;
        this.c = curUser;
        if (C10W6.LJIL(curUser)) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        this.d = str;
        this.f = LJFF(R.id.iu3);
        this.g = LJFF(R.id.pc_);
        this.h = LJFF(R.id._1qr_res_0x7f0ab464);
        this.i = LJFF(R.id.iu4);
        this.j = LJFF(R.id.mlu);
        this.k = LJFF(R.id.iu5);
        this.l = LJFF(R.id.mlv);
        this.f11909m = LJFF(R.id.pc__res_0x7f0a6692);
        this.n = LJFF(R.id.ml1);
        this.o = LJFF(R.id.mnb);
        this.p = LJFF(R.id._1qq_res_0x7f0ab463);
        this.q = LJFF(R.id.mlq);
        this.r = LJFF(R.id.mls);
    }
}

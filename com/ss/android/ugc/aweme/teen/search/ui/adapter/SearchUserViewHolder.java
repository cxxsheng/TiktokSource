package com.ss.android.ugc.aweme.teen.search.ui.adapter;

import X.C08SP;
import X.C0VSS;
import X.C0XNL;
import X.C1298460jmj;
import X.C1305620jyH;
import X.C1972707hK;
import X.C2190108bI;
import X.C874400YBv;
import X.C882420Ycn;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS92S0100000_4;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.ui.TeenAvatarImageWithVerify;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes45.dex */
public final class SearchUserViewHolder extends RecyclerView.ViewHolder {
    public final C08SP a;
    public User b;
    public int c;
    public String d;
    public final TeenAvatarImageWithVerify e;
    public final DmtTextView f;
    public final DmtTextView g;
    public final DmtTextView h;
    public final DmtTextView i;
    public final DmtTextView j;

    public final void h2() {
        User user = this.b;
        User user2 = null;
        if (user == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user = null;
        }
        String strLIZ = C874400YBv.LIZ(user.getMinorSubscribedCount());
        DmtTextView dmtTextView = this.i;
        String str = String.format(UiExtKt.LJIILJJIL(R.string.__res_0x7f118a1d), Arrays.copyOf(new Object[]{strLIZ}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        dmtTextView.setText(str);
        User user3 = this.b;
        if (user3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
        } else {
            user2 = user3;
        }
        if (ModelExtKt.LJIIIZ(user2)) {
            this.g.setText(R.string.__res_0x7f118802);
            this.g.setBackgroundResource(R.drawable.__res_0x7f085e7c);
            this.g.setTextColor(UiExtKt.LJII(R.color.TextPrimary));
        } else {
            this.g.setBackgroundResource(R.drawable.__res_0x7f085e7a);
            this.g.setTextColor(UiExtKt.LJII(R.color.white));
            DmtTextView subscribeBtn = this.g;
            Intrinsics.checkNotNullExpressionValue(subscribeBtn, "subscribeBtn");
            C2190108bI.LIZ(subscribeBtn);
        }
    }

    public final void i2() {
        User user = this.b;
        User user2 = null;
        if (user == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user = null;
        }
        if (ModelExtKt.LJII(user)) {
            UiExtKt.LJJIFFI(this.h, true);
            this.h.setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f11896e));
            return;
        }
        DmtTextView dmtTextView = this.h;
        User user3 = this.b;
        if (user3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
        } else {
            user2 = user3;
        }
        UiExtKt.LJJIFFI(dmtTextView, user2.getMinorSearchTag());
        this.h.setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f118a21));
    }

    public final void l2() {
        User user = this.b;
        if (user == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user = null;
        }
        if (ModelExtKt.LJIIIZ(user)) {
            j2("click_cancel_follow");
            k2("cancel_follow");
        } else {
            j2("click_follow_button");
            k2("follow_button");
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("enter_from", "search_result");
        pairArr[1] = TuplesKt.to("enter_method", "follow_small_card_button");
        User user2 = this.b;
        if (user2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user2 = null;
        }
        pairArr[2] = TuplesKt.to("search_id", user2.getRequestId());
        User user3 = this.b;
        if (user3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user3 = null;
        }
        pairArr[3] = TuplesKt.to("search_result_id", user3.getUid());
        pairArr[4] = TuplesKt.to("token_type", "person");
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        mapHashMapOf.putAll(this.a.Hj());
        ITeenProfileService iTeenProfileService = (ITeenProfileService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenProfileService.class));
        if (iTeenProfileService != null) {
            User user4 = this.b;
            if (user4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
                user4 = null;
            }
            iTeenProfileService.LJIIIZ(null, user4, mapHashMapOf, null, new AConsumerS92S0100000_4(this, 52), new AConsumerS92S0100000_4(this, 53));
        }
    }

    public final void k2(String str) {
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "search_result");
        User user = this.b;
        User user2 = null;
        if (user == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", user.getUid());
        String requestId = this.d;
        if (requestId == null) {
            User user3 = this.b;
            if (user3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
            } else {
                user2 = user3;
            }
            requestId = user2.getRequestId();
        }
        eventMapBuilderNewBuilder.appendParam("search_id", requestId);
        eventMapBuilderNewBuilder.appendParam("show_type", "author_card");
        eventMapBuilderNewBuilder.appendParam("click_type", str);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_author_card_click", mapBuilder);
    }

    public final void j2(String str) {
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        User user = this.b;
        User user2 = null;
        if (user == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user = null;
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", user.getRequestId());
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        User user3 = this.b;
        if (user3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LJFF(user3.getRequestId()));
        String requestId = this.d;
        if (requestId == null) {
            User user4 = this.b;
            if (user4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
                user4 = null;
            }
            requestId = user4.getRequestId();
        }
        eventMapBuilderNewBuilder.appendParam("search_id", requestId);
        User user5 = this.b;
        if (user5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
        } else {
            user2 = user5;
        }
        eventMapBuilderNewBuilder.appendParam("search_result_id", user2.getUid());
        eventMapBuilderNewBuilder.appendParam("rank", this.c);
        eventMapBuilderNewBuilder.appendParam("enter_from", "search_result");
        eventMapBuilderNewBuilder.appendParam("is_aladdin", 0);
        eventMapBuilderNewBuilder.appendParam("token_type", "person");
        eventMapBuilderNewBuilder.appendParam("button_type", str);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.a.Hj());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("search_result_click", mapBuilder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchUserViewHolder(final View view, C08SP getSearchMobParams) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(getSearchMobParams, "getSearchMobParams");
        this.a = getSearchMobParams;
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.roundAsCircle(true);
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder.build(), "build(...)");
        this.e = (TeenAvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z9y);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z98);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z99);
        this.g = dmtTextView;
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z9__res_0x7f0aaacd);
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z9__res_0x7f0aaacb);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z9_);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 563));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.teen.search.ui.adapter.SearchUserViewHolder.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass2.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass2 anonymousClass2, View view2) {
                anonymousClass2.getClass();
                C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
                String simpleName = null;
                if (!c1305620jyH.hasLogin()) {
                    String strLJIILJJIL = UiExtKt.LJIILJJIL(R.string.__res_0x7f118a4b);
                    Context context = view.getContext();
                    C0VSS c0vss = new C0VSS();
                    c0vss.LIZ.putString("login_title", strLJIILJJIL);
                    User user = this.b;
                    if (user == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("user");
                        user = null;
                    }
                    c0vss.LIZ.putString("impr_id", user.getRequestId());
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    User user2 = this.b;
                    if (user2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("user");
                        user2 = null;
                    }
                    c0vss.LIZ.putString("log_pb", c882420Ycn.LJFF(user2.getRequestId()));
                    c1305620jyH.showLogin(context, "search_result", "click_follow", c0vss.LIZ, new ALambdaS835S0100000_4(this, 687));
                } else {
                    this.l2();
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.sea.ui.ada.SearchUserViewHolder$2", "com_ss_android_ugc_aweme_teen_search_ui_adapter_SearchUserViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}

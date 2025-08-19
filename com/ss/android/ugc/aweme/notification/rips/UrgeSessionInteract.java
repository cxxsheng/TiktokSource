package com.ss.android.ugc.aweme.notification.rips;

import X.AbstractC1859050yMu;
import X.AbstractC1863140yTV;
import X.AnonymousClass1561;
import X.C1849320y7D;
import X.C1857550yKU;
import X.C1857690yKi;
import X.C1860220yOn;
import X.C1860750yPe;
import X.C1866710yZG;
import X.C1867430yaQ;
import X.C1867500yaX;
import X.InterfaceC1857730yKm;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.profile.model.UrgeStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class UrgeSessionInteract extends AbstractC1863140yTV {
    public final AnonymousClass1561 o;
    public final int p;
    public final String q;
    public String r;
    public final Lazy s;

    @Override // X.InterfaceC1857260yK1
    public final AbstractC1859050yMu LJ() {
        return (AbstractC1859050yMu) this.s.getValue();
    }

    @Override // X.AbstractC1863140yTV
    public final int hashCode() {
        return (((((this.l * 31) + this.f3839m.hashCode()) * 31) + this.o.hashCode()) * 31) + this.p;
    }

    public final void LJIL() {
        UrgeStruct urgeDetail = C1857550yKU.LIZ().getUrgeDetail();
        if (urgeDetail != null) {
            urgeDetail.setUrgeUnreadCount(0L);
        }
        IMLog2.INSTANCE.getDelegate().logPostUnread(52, 0, "UrgeSessionInteract markRead");
        if (C1867430yaQ.LIZ()) {
            NoticeManager.LIZ("UrgeSessionInteract_markRead", 52, 0);
        }
        EventBusWrapper.post(new NotificationIndicator("UrgeSessionInteract_markRead", 52, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, com.ss.android.ugc.aweme.base.model.AppImageUri, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final InterfaceC1857730yKm LJII() {
        String str = this.a;
        int i = this.b;
        PlatformAbility.LIZIZ.getProfile().LJJIII();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            ?? r1 = AppImageUri.parse(R.drawable.__res_0x7f080978);
            Intrinsics.checkNotNullExpressionValue(r1, "parse(...)");
            callResult.value = r1;
        }
        AppImageUri appImageUri = (AppImageUri) callScope.getCallResult().value;
        String str2 = null;
        ContentState contentState = new ContentState(this.q, CollectionsKt__CollectionsKt.emptyList());
        String strRelease = this.r;
        if (!TextUtils.isEmpty(strRelease)) {
            if (!TextUtils.isEmpty(this.q) && !IMInternalProxy.get().getExperimentService().LJIIL()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" · ");
                sb.append(strRelease);
                strRelease = StringBuilderCache.release(sb);
            }
            str2 = strRelease;
        }
        return new C1857690yKi(new C1860750yPe(false, false, null, null), str, i, "求更新", appImageUri, contentState, str2, new UnreadState(this.n, UnreadState.UnreadStyle.Dot, 0, this.l), false, new Function5<View, View, Integer, Integer, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.notification.rips.UrgeSessionInteract$buildUIState$2
            {
                super(5);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(View view, View view2, Integer num, Integer num2, Map<String, ? extends String> map) {
                Activity activity;
                String str3;
                View itemView = view;
                View view3 = view2;
                num.intValue();
                int iIntValue = num2.intValue();
                Map<String, ? extends String> param = map;
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(param, "param");
                if (iIntValue != 0) {
                    if (iIntValue == 1 || iIntValue == 2) {
                        this.this$0.LJIJJLI(param);
                        UrgeStruct urgeDetail = C1857550yKU.LIZ().getUrgeDetail();
                        UrgeSessionInteract urgeSessionInteract = this.this$0;
                        if (urgeSessionInteract.n == 0 && urgeDetail != null) {
                            urgeSessionInteract.n = (int) urgeDetail.getUrgeUnreadCount();
                        }
                        if (PlatformAbility.LIZIZ.getProfile().LJIIJ()) {
                            str3 = "//notification_urge_v2";
                        } else {
                            str3 = "//notification_urge";
                        }
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(view3.getContext(), str3);
                        smartRouteBuildRoute.withParam("from_where", 23);
                        smartRouteBuildRoute.withParam("unRead_message_count", this.this$0.n);
                        smartRouteBuildRoute.withParam("enter_from", "message");
                        Intent intentBuildIntent = smartRouteBuildRoute.buildIntent();
                        Intrinsics.checkNotNullExpressionValue(intentBuildIntent, "buildIntent(...)");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(view3.getContext(), intentBuildIntent);
                        this.this$0.LJIL();
                        UrgeSessionInteract urgeSessionInteract2 = this.this$0;
                        int i2 = urgeSessionInteract2.n;
                        urgeSessionInteract2.getClass();
                        HashMap map2 = new HashMap();
                        map2.put("show_cnt", String.valueOf(i2));
                        map2.put("account_type", "urge_update_info");
                        map2.put("notice_type", "yellow_dot");
                        C1866710yZG.LJFF("enter_official_message", map2);
                    }
                } else {
                    Context context = view3.getContext();
                    if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                        IMInternalProxy.get().getSessionLongClickPopoverService().LIZIZ(R.drawable.__res_0x7f08095d, view3.getContext().getString(R.string.__res_0x7f113e57), true, new ALambdaS867S0100000_36(this.this$0, 834));
                        IMInternalProxy.get().getSessionLongClickPopoverService().LIZLLL(activity);
                    } else {
                        IMLog.i("UrgeSessionInteract long click return");
                    }
                }
                return Unit.INSTANCE;
            }
        }, "官方", false, null);
    }

    @Override // X.AbstractC1863140yTV, X.InterfaceC1861720yRD
    public final void LIZLLL(Function0<String> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.r = provider.invoke();
    }

    @Override // X.AbstractC1863140yTV, com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILLIIL(C1860220yOn mobContext) {
        int iLIZLLL;
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        super.LJIILLIIL(mobContext);
        int i = 1;
        int i2 = this.g - 1;
        UnreadState unreadStateLIZIZ = LJIIJ().LIZIZ();
        if (unreadStateLIZIZ != null) {
            iLIZLLL = unreadStateLIZIZ.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        HashMap map = new HashMap();
        map.put("account_type", "type_urge");
        map.put("client_order", String.valueOf(i2));
        if (iLIZLLL > 0) {
            map.put("notice_type", "yellow_dot");
        }
        C1866710yZG.LJFF("show_official_message", map);
        UnreadState unreadStateLIZIZ2 = LJIIJ().LIZIZ();
        if (unreadStateLIZIZ2 == null || unreadStateLIZIZ2.LIZLLL() <= 0) {
            i = 0;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i, "is_upload");
        C1866710yZG.LJFF("show_urge_update_notice", c1849320y7D.builder());
    }

    @Override // X.AbstractC1863140yTV
    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(UrgeSessionInteract.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.notification.rips.UrgeSessionInteract");
        UrgeSessionInteract urgeSessionInteract = (UrgeSessionInteract) obj;
        if (this.l == urgeSessionInteract.l && Intrinsics.areEqual(this.f3839m, urgeSessionInteract.f3839m) && Intrinsics.areEqual(this.o, urgeSessionInteract.o) && this.p == urgeSessionInteract.p) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UrgeSessionInteract(int i, BaseNotice baseNotice, AnonymousClass1561 listStruct) {
        long createTime;
        Intrinsics.checkNotNullParameter(baseNotice, "baseNotice");
        Intrinsics.checkNotNullParameter(listStruct, "listStruct");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("general_notice_");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (baseNotice.getCreateTime() < 10000000000L) {
            createTime = baseNotice.getCreateTime() * 1000;
        } else {
            createTime = baseNotice.getCreateTime();
        }
        super(strRelease, 23, createTime, 0, i, baseNotice);
        this.o = listStruct;
        this.p = listStruct.LJ();
        this.q = C1867500yaX.LIZ(this.f3839m, listStruct);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 835));
        Lazy lazy = NoticeManager.LIZ;
        this.n = NoticeManager.LJI(new int[]{i});
    }
}

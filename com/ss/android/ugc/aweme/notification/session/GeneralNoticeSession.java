package com.ss.android.ugc.aweme.notification.session;

import X.AbstractC1859050yMu;
import X.AbstractC1867550yac;
import X.AnonymousClass1561;
import X.C015R;
import X.C1496205mf;
import X.C157D;
import X.C1740710vI2;
import X.C1849320y7D;
import X.C1859070yMw;
import X.C1866710yZG;
import X.C1867490yaW;
import X.C1867580yaf;
import X.C1867610yai;
import X.C205137158q;
import X.InterfaceC1449305f6;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.experiment.AbTestNoticeClassification;
import com.ss.android.ugc.aweme.experiment.InvalidNoticeFixSetting;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.session.IAction;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.notification.ab.ShopNoticeSetting;
import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeDiskCache;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.GeneralNoticeFoldType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class GeneralNoticeSession extends AbstractC1867550yac {
    public final BaseNotice q;

    @SerializedName("notice_high_light")
    public String r;

    @SerializedName("notice_list_struct")
    public AnonymousClass1561 s;

    @Override // X.AbstractC1859050yMu
    public void LJJIIZ() {
    }

    public final String LJJLIIIJ() {
        return this.r;
    }

    public final AnonymousClass1561 LJJLIIIJJI() {
        return this.s;
    }

    @Override // X.AbstractC1859050yMu
    public final IAction LIZ() {
        return new IAction() { // from class: com.ss.android.ugc.aweme.notification.session.GeneralNoticeSession$createAction$1
            @Override // com.ss.android.ugc.aweme.im.service.session.IAction
            public final void LIZ(Context context, AbstractC1859050yMu abstractC1859050yMu, int i, int i2, Map<String, String> map) throws Resources.NotFoundException {
                String str;
                String nid;
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i == 5) {
                            IMInternalProxy.get().getConversationService().LJIJI(context, 4, this.LIZ.LJIIIZ(), null, new ALambdaS867S0100000_36(this.LIZ, 837));
                            return;
                        }
                        return;
                    }
                    String strLJIIIZ = this.LIZ.LJIIIZ();
                    int iLJIILIIL = this.LIZ.LJIILIIL();
                    int iLJJII = this.LIZ.LJJII();
                    String strLJIIZILJ = this.LIZ.LJIIZILJ();
                    Intrinsics.checkNotNullExpressionValue(strLJIIZILJ, "getSessionID(...)");
                    C1867610yai.LIZ(strLJIIIZ, iLJIILIIL, i2, iLJJII, strLJIIZILJ, new ALambdaS920S0100000_36(this.LIZ, 468), new ALambdaS867S0100000_36(this.LIZ, 836));
                    this.LIZ.LJJLI();
                    String strLJJLIIIJILLIZJL = this.LIZ.LJJLIIIJILLIZJL();
                    Intent intent = new Intent();
                    GeneralNoticeSession generalNoticeSession = this.LIZ;
                    intent.putExtra("session_id", generalNoticeSession.LJIIZILJ());
                    intent.putExtra("group", generalNoticeSession.LJJJJZ());
                    HashMap<String, String> mapLJIIIIZZ = generalNoticeSession.LJIIIIZZ();
                    String strLJIIJ = null;
                    if (mapLJIIIIZZ != null) {
                        str = mapLJIIIIZZ.get("can_set_dnd");
                    } else {
                        str = null;
                    }
                    intent.putExtra("can_set_dnd", str);
                    intent.putExtra("do_not_disturb", generalNoticeSession.LJJIJIIJIL());
                    if (AbTestNoticeClassification.LIZJ && !TextUtils.isEmpty(generalNoticeSession.LJJLIIIJ())) {
                        BaseNotice baseNotice = generalNoticeSession.q;
                        if (baseNotice != null) {
                            nid = baseNotice.getNid();
                        } else {
                            nid = null;
                        }
                        intent.putExtra("notice_id", nid);
                    }
                    intent.putExtra("show_type", generalNoticeSession.LJIILIIL());
                    if (strLJJLIIIJILLIZJL != null && StringExtKt.isNotNullOrEmpty(strLJJLIIIJILLIZJL)) {
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(C1740710vI2.LJ(), strLJJLIIIJILLIZJL);
                        smartRouteBuildRoute.withParam(intent);
                        smartRouteBuildRoute.open();
                        C1496205mf.LIZ(strLJJLIIIJILLIZJL, "general_notification");
                    } else {
                        HashMap<String, String> map2 = C1867580yaf.LIZ;
                        int iLJJ = this.LIZ.LJJ();
                        C1867490yaW c1867490yaW = C1867580yaf.LIZIZ;
                        c1867490yaW.LIZ = 0L;
                        c1867490yaW.LIZIZ = 0L;
                        c1867490yaW.LIZJ = 0L;
                        c1867490yaW.LIZLLL = 0L;
                        c1867490yaW.LJ = 0;
                        c1867490yaW.LJFF.clear();
                        c1867490yaW.LIZ = System.currentTimeMillis();
                        c1867490yaW.LJ = iLJJ;
                        C157D socialNotice = PlatformAbility.LIZIZ.getSocialNotice();
                        Intrinsics.checkNotNull(context);
                        int iLJJ2 = this.LIZ.LJJ();
                        int iLJJII2 = this.LIZ.LJJII();
                        AnonymousClass1561 anonymousClass1561LJJLIIIJJI = this.LIZ.LJJLIIIJJI();
                        if (anonymousClass1561LJJLIIIJJI != null) {
                            strLJIIJ = anonymousClass1561LJJLIIIJJI.LJIIJ();
                        }
                        socialNotice.LJIILIIL(context, iLJJ2, iLJJII2, strLJIIJ, intent);
                    }
                    Keva.getRepo("landing_ds_filter_user").storeLong("last_service_notice_click_time", System.currentTimeMillis());
                    Set<Integer> set = GeneralNoticeDiskCache.LIZIZ;
                    if (!GeneralNoticeDiskCache.Companion.LIZJ(this.LIZ.LJJLIIIJJI())) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("enter invalid group ");
                    sb.append(this.LIZ.LJJJLZIJ());
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    if (InvalidNoticeFixSetting.LIZ()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("delete invalid group ");
                        sb2.append(this.LIZ.LJJJLZIJ());
                        IMLog.LIZ(StringBuilderCache.release(sb2));
                        this.LIZ.LJJLIIIIJ();
                    }
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJIL(this.LIZ.LJJJLZIJ(), "group_id");
                    c1849320y7D.LJJIFFI(PlatformAbility.LIZIZ.getLegacy().LJIILLIIL(), strLJJLIIIJILLIZJL);
                    C1866710yZG.LJFF("invalid_general_notice", c1849320y7D.builder());
                    return;
                }
                GeneralNoticeSession generalNoticeSession2 = this.LIZ;
                Intrinsics.checkNotNull(context);
                generalNoticeSession2.LJJLIIIJLJLI(context);
            }
        };
    }

    @Override // X.AbstractC1859050yMu
    public final int LJJ() {
        return LJJJLZIJ() + 1000;
    }

    @Override // X.AbstractC1859050yMu
    public final String LJJIIJ() {
        String str = this.r;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.AbstractC1859050yMu
    public final int LJIILIIL() {
        return NoticeManager.LIZJ().getNoticeShowTypeByGroup(LJJJLZIJ());
    }

    @Override // X.AbstractC1867550yac, X.AbstractC1859570yNk
    public final Integer LJJJJZ() {
        AnonymousClass1561 anonymousClass1561 = this.s;
        if (anonymousClass1561 != null) {
            return Integer.valueOf(anonymousClass1561.LJ());
        }
        return null;
    }

    @Override // X.AbstractC1867550yac
    public final int LJJJLZIJ() {
        AnonymousClass1561 anonymousClass1561 = this.s;
        if (anonymousClass1561 != null) {
            return anonymousClass1561.LJ();
        }
        return Integer.MIN_VALUE;
    }

    public final String LJJLIIIJILLIZJL() {
        AnonymousClass1561 anonymousClass1561 = this.s;
        if (anonymousClass1561 != null) {
            return anonymousClass1561.LJIIIIZZ();
        }
        return null;
    }

    public final void LJJLIIIIJ() {
        NoticeManager.LIZ("GeneralNoticeSession_deleteNoticeSession", LJJJLZIJ());
        LJJLI();
        LJJJJZI();
    }

    @Override // X.AbstractC1867550yac
    public final void LJJLI() {
        super.LJJLI();
        IMLog2.INSTANCE.getDelegate().logPostUnread(LJJJLZIJ(), -1, "GeneralNoticeSession markRead");
        EventBusWrapper.post(new NotificationIndicator("GeneralNoticeSession_markRead", LJJJLZIJ(), -1));
    }

    public void LJJLIIIJLLLLLLLZ() {
        String strLJIIJ;
        String strLJIIIZ;
        String str = "通知消息";
        if (this.s == null) {
            LJJJJI("通知消息");
        }
        AnonymousClass1561 anonymousClass1561 = this.s;
        if (anonymousClass1561 != null) {
            strLJIIJ = anonymousClass1561.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        if (StringExtKt.isNotNullOrEmpty(strLJIIJ)) {
            str = strLJIIJ;
        }
        LJJJJI(str);
        AnonymousClass1561 anonymousClass15612 = this.s;
        if (anonymousClass15612 != null && (ShopNoticeSetting.LIZ() || anonymousClass15612.LJ() != 59)) {
            LJJIL(anonymousClass15612.LJII());
        }
        if (LIZJ() == null) {
            LJJIL(AppImageUri.parse(R.drawable.ic_img_signin_defaultavatar));
        }
        C1859070yMw c1859070yMwLJJIJL = LJJIJL();
        AnonymousClass1561 anonymousClass15613 = this.s;
        if (anonymousClass15613 == null || (strLJIIIZ = anonymousClass15613.LJIIIZ()) == null) {
            strLJIIIZ = "官方";
        }
        c1859070yMwLJJIJL.LJIIL(strLJIIIZ);
    }

    public GeneralNoticeSession(BaseNotice baseNotice) {
        this.q = baseNotice;
    }

    @Override // X.AbstractC1859050yMu
    public final void LJJJJLL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("group:");
        sb.append(LJJJLZIJ());
        sb.append(" setUnreadCount:");
        sb.append(i);
        IMLog.i("NoticeViewLogger", StringBuilderCache.release(sb));
        super.LJJJJLL(i);
    }

    public final void LJJLIIIJL(AnonymousClass1561 anonymousClass1561) {
        this.s = anonymousClass1561;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeListStruct set:");
        sb.append(anonymousClass1561);
        sb.append(' ');
        CrashlyticsWrapper.log(4, "GeneralNoticeSession", StringBuilderCache.release(sb));
        LJJLIIIJLLLLLLLZ();
    }

    @Override // X.AbstractC1859050yMu
    public final void LIZIZ(Map<String, String> map) {
        C205137158q generalNoticeStruct;
        List<BaseNotice> listLJIIL;
        BaseNotice baseNotice;
        String string;
        Intrinsics.checkNotNullParameter(map, "map");
        BaseNotice baseNotice2 = this.q;
        if (baseNotice2 != null && (generalNoticeStruct = baseNotice2.getGeneralNoticeStruct()) != null) {
            String strLJIILLIIL = generalNoticeStruct.LJIILLIIL();
            String str = "";
            if (strLJIILLIIL == null) {
                strLJIILLIIL = "";
            }
            map.put("last_type", strLJIILLIIL);
            map.put("last_message_id", generalNoticeStruct.LJIJ());
            map.put("group_id", String.valueOf(LJJ()));
            AnonymousClass1561 anonymousClass1561 = this.s;
            if (anonymousClass1561 != null && (listLJIIL = anonymousClass1561.LJIIL()) != null && (baseNotice = listLJIIL.get(0)) != null && (string = Integer.valueOf(baseNotice.getType()).toString()) != null) {
                str = string;
            }
            map.put("last_type_id", str);
        }
    }

    public final void LJJLIIIJLJLI(Context context) throws Resources.NotFoundException {
        String string;
        int i;
        AnonymousClass1561 anonymousClass1561;
        boolean z = true;
        if (!C015R.LIZ() && (anonymousClass1561 = this.s) != null && anonymousClass1561.LIZLLL() == GeneralNoticeFoldType.ENABLE.getValue()) {
            IMInternalProxy.get().getSessionLongClickPopoverService().LIZIZ(R.drawable.__res_0x7f080960, context.getString(R.string.__res_0x7f113fe6), false, new ALambdaS561S0200000_36(this, context, 165));
        }
        if (LJIILL() == 50) {
            string = context.getResources().getString(R.string.__res_0x7f110bbb);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            i = R.drawable.__res_0x7f080962;
        } else {
            string = context.getResources().getString(R.string.__res_0x7f110b8a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            i = R.drawable.__res_0x7f080961;
        }
        IMInternalProxy.get().getSessionLongClickPopoverService().LIZIZ(i, string, false, new ALambdaS867S0100000_36(this, 838));
        IMInternalProxy.get().getSessionLongClickPopoverService().LIZIZ(R.drawable.__res_0x7f08095d, context.getResources().getString(R.string.__res_0x7f113e57), true, new ALambdaS561S0200000_36(context, this, 166));
        InterfaceC1449305f6 sessionLongClickPopoverService = IMInternalProxy.get().getSessionLongClickPopoverService();
        Activity topActivity = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
        sessionLongClickPopoverService.LIZLLL(topActivity);
        String strLJIIIZ = LJIIIZ();
        AnonymousClass1561 anonymousClass15612 = this.s;
        if (anonymousClass15612 == null || anonymousClass15612.LIZLLL() != GeneralNoticeFoldType.ENABLE.getValue()) {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        InterfaceC1449305f6 sessionLongClickPopoverService2 = IMInternalProxy.get().getSessionLongClickPopoverService();
        String strLJIIZILJ = LJIIZILJ();
        Intrinsics.checkNotNullExpressionValue(strLJIIZILJ, "getSessionID(...)");
        sessionLongClickPopoverService2.LIZJ(strLJIIZILJ);
        C1867610yai.LJIIIZ(boolValueOf, strLJIIIZ, "");
    }
}

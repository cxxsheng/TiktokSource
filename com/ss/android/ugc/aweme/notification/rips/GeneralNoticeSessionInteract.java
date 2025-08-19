package com.ss.android.ugc.aweme.notification.rips;

import X.AbstractC1859050yMu;
import X.AbstractC1863140yTV;
import X.AnonymousClass0356;
import X.AnonymousClass1561;
import X.C1849320y7D;
import X.C1860220yOn;
import X.C1860750yPe;
import X.C1866710yZG;
import X.C1867500yaX;
import X.C1867540yab;
import X.C205137158q;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notification.ab.ShopNoticeSetting;
import com.ss.android.ugc.aweme.notification.disturb.NoticeConfigModel;
import com.ss.android.ugc.aweme.notification.session.GeneralNoticeSession;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS135S0101000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class GeneralNoticeSessionInteract extends AbstractC1863140yTV {
    public final Function0<String> A;
    public final BaseNotice o;
    public final AnonymousClass1561 p;
    public boolean q;
    public C1860750yPe r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final String f11454t;
    public String u;
    public String v;
    public final String w;
    public int x;
    public final int y;
    public final Function1<Map<String, String>, Unit> z;

    @Override // X.AbstractC1861480yQp
    public final void LJIJ() {
        NoticeManager.LIZ("GeneralNoticeSessionInteract_clearUnreadCount", this.l);
    }

    public String LJJI() {
        String strLJIIIZ = this.p.LJIIIZ();
        if (strLJIIIZ == null) {
            return "官方";
        }
        return strLJIIIZ;
    }

    public final void LJIL() {
        NoticeManager.LIZ("GeneralNoticeSessionInteract_deleteNoticeSession", this.s);
        C1867540yab.LIZIZ(this.s, this.n);
        C1867540yab.LIZ(this, this.s, this.f11454t, this.h);
    }

    public String LJJIFFI() {
        String strLJIIJ = this.p.LJIIJ();
        if (StringExtKt.isNotNullOrEmpty(strLJIIJ)) {
            Intrinsics.checkNotNull(strLJIIJ);
            return strLJIIJ;
        }
        return "通知消息";
    }

    public final boolean LJJII() {
        Integer numLIZJ;
        Integer numLIZ = this.p.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 1 && (numLIZJ = this.p.LIZJ()) != null && numLIZJ.intValue() == 1) {
            return true;
        }
        return false;
    }

    public AbstractC1859050yMu LJ() {
        GeneralNoticeSession generalNoticeSession = new GeneralNoticeSession(this.o);
        generalNoticeSession.LJJIL(LJJ());
        generalNoticeSession.LJJJJI(LJJIFFI());
        generalNoticeSession.LJJLIIIJL(this.p);
        generalNoticeSession.LJJJJLL(NoticeManager.LJII(this.l));
        return generalNoticeSession;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    public AppImageUri LJJ() {
        AppImageUri element = AppImageUri.parse(R.drawable.ic_img_signin_defaultavatar);
        AnonymousClass1561 anonymousClass1561 = this.p;
        if (ShopNoticeSetting.LIZ() || anonymousClass1561.LJ() != 59) {
            element = AppImageUri.LJ(anonymousClass1561.LJII());
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Intrinsics.checkNotNullExpressionValue(element, "element");
        return element;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01b4  */
    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1857730yKm LJII() {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notification.rips.GeneralNoticeSessionInteract.LJII():X.0yKm");
    }

    @Override // X.AbstractC1863140yTV, X.InterfaceC1861720yRD
    public final void LIZLLL(Function0<String> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.u = provider.invoke();
    }

    @Override // X.AbstractC1863140yTV, X.InterfaceC1861720yRD
    public final void LIZJ(Function1<? super Boolean, C1860750yPe> provider) {
        boolean z;
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (this.i == 50) {
            z = true;
        } else {
            z = false;
        }
        this.r = provider.invoke(Boolean.valueOf(z));
    }

    @Override // X.AbstractC1863140yTV, com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILLIIL(C1860220yOn mobContext) {
        int iLIZLLL;
        UnreadState.UnreadStyle unreadStyleLIZJ;
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        if (LJIJI() == 13) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cs_chat_cell_show_");
            sb.append(LJJIFFI());
            if (!mobContext.LIZJ.LIZLLL(StringBuilderCache.release(sb))) {
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("enter_from", "homepage_navigation");
                c1849320y7D.LJJIFFI("cell_type", "inner_message");
                c1849320y7D.LJIL(this.g, "cell_order");
                UnreadState unreadStateLIZIZ = LJIIJ().LIZIZ();
                int iLIZLLL2 = 0;
                if (unreadStateLIZIZ != null) {
                    iLIZLLL = unreadStateLIZIZ.LIZLLL();
                } else {
                    iLIZLLL = 0;
                }
                if (iLIZLLL > 0) {
                    UnreadState unreadStateLIZIZ2 = LJIIJ().LIZIZ();
                    if (unreadStateLIZIZ2 != null) {
                        unreadStyleLIZJ = unreadStateLIZIZ2.LIZJ();
                    } else {
                        unreadStyleLIZJ = null;
                    }
                    if (unreadStyleLIZJ == UnreadState.UnreadStyle.Dot) {
                        c1849320y7D.LJJIFFI("notice_type", "yellow_dot");
                        c1849320y7D.LJIL(0, "show_cnt");
                    } else {
                        c1849320y7D.LJJIFFI("notice_type", "number_dot");
                        UnreadState unreadStateLIZIZ3 = LJIIJ().LIZIZ();
                        if (unreadStateLIZIZ3 != null) {
                            iLIZLLL2 = unreadStateLIZIZ3.LIZLLL();
                        }
                        c1849320y7D.LJIL(iLIZLLL2, "show_cnt");
                    }
                } else {
                    c1849320y7D.LJJIFFI("notice_type", "default");
                    c1849320y7D.LJIL(0, "show_cnt");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(LJJIFFI());
                sb2.append('_');
                sb2.append(this.s);
                c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, StringBuilderCache.release(sb2));
                C1866710yZG.LJFF("chat_cell_show", c1849320y7D.builder());
                return;
            }
            return;
        }
        super.LJIILLIIL(mobContext);
        int i = this.s + 1000;
        if (i <= 1000) {
            return;
        }
        mobContext.LIZJ.LIZ(LJJIFFI(), LJIIIZ(), this.g, this.n, i, this.a, this.z, this.A);
    }

    @Override // X.AbstractC1863140yTV
    public final void LJIJJLI(Map<String, String> param) {
        int iLIZLLL;
        UnreadState.UnreadStyle unreadStyleLIZJ;
        Intrinsics.checkNotNullParameter(param, "param");
        if (LJIJI() == 13) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", "homepage_navigation");
            c1849320y7D.LJJIFFI("cell_type", "inner_message");
            c1849320y7D.LJIL(this.g, "cell_order");
            UnreadState unreadStateLIZIZ = LJIIJ().LIZIZ();
            int iLIZLLL2 = 0;
            if (unreadStateLIZIZ != null) {
                iLIZLLL = unreadStateLIZIZ.LIZLLL();
            } else {
                iLIZLLL = 0;
            }
            if (iLIZLLL > 0) {
                UnreadState unreadStateLIZIZ2 = LJIIJ().LIZIZ();
                if (unreadStateLIZIZ2 != null) {
                    unreadStyleLIZJ = unreadStateLIZIZ2.LIZJ();
                } else {
                    unreadStyleLIZJ = null;
                }
                if (unreadStyleLIZJ == UnreadState.UnreadStyle.Dot) {
                    c1849320y7D.LJJIFFI("notice_type", "yellow_dot");
                    c1849320y7D.LJIL(0, "show_cnt");
                } else {
                    c1849320y7D.LJJIFFI("notice_type", "number_dot");
                    UnreadState unreadStateLIZIZ3 = LJIIJ().LIZIZ();
                    if (unreadStateLIZIZ3 != null) {
                        iLIZLLL2 = unreadStateLIZIZ3.LIZLLL();
                    }
                    c1849320y7D.LJIL(iLIZLLL2, "show_cnt");
                }
            } else {
                c1849320y7D.LJJIFFI("notice_type", "default");
                c1849320y7D.LJIL(0, "show_cnt");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJJIFFI());
            sb.append('_');
            sb.append(this.s);
            c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, StringBuilderCache.release(sb));
            C1866710yZG.LJFF("chat_cell_click", c1849320y7D.builder());
            return;
        }
        super.LJIJJLI(param);
    }

    public /* synthetic */ GeneralNoticeSessionInteract(int i, BaseNotice baseNotice, AnonymousClass1561 anonymousClass1561) {
        this(i, baseNotice, anonymousClass1561, 1000, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v42, types: [T, kotlin.Unit] */
    public GeneralNoticeSessionInteract(int i, BaseNotice baseNotice, AnonymousClass1561 listStruct, int i2, int i3) {
        int i4;
        Integer num;
        long createTime;
        String strLJI;
        int i5;
        Intrinsics.checkNotNullParameter(baseNotice, "baseNotice");
        Intrinsics.checkNotNullParameter(listStruct, "listStruct");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("general_notice_");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (i3 != 0) {
            i4 = i3;
        } else {
            Integer numLJIILIIL = listStruct.LJIILIIL();
            if ((numLJIILIIL != null && numLJIILIIL.intValue() == 1) || (i == AnonymousClass0356.LIZ && (num = NoticeConfigModel.LIZIZ) != null && num.intValue() == 1 && IMInternalProxy.get().getB2CService().LIZJ())) {
                i4 = 50;
            } else {
                i4 = 0;
            }
        }
        if (baseNotice.getCreateTime() < 10000000000L) {
            createTime = baseNotice.getCreateTime() * 1000;
        } else {
            createTime = baseNotice.getCreateTime();
        }
        super(strRelease, i2, createTime, i4, i, baseNotice);
        this.o = baseNotice;
        this.p = listStruct;
        this.q = true;
        this.r = new C1860750yPe(false, false, null, null);
        int iLJ = listStruct.LJ();
        this.s = iLJ;
        this.f11454t = "general_notice_" + iLJ;
        this.v = C1867500yaX.LIZ(this.f3839m, listStruct);
        C205137158q generalNoticeStruct = this.f3839m.getGeneralNoticeStruct();
        if (generalNoticeStruct != null) {
            strLJI = generalNoticeStruct.LJI();
        } else {
            strLJI = null;
        }
        this.w = strLJI;
        this.y = 600;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Lazy lazy = NoticeManager.LIZ;
        this.n = NoticeManager.LJI(new int[]{i});
        if (Intrinsics.areEqual(ProfileManager.VERSION, this.k) && i == (i5 = AnonymousClass0356.LIZ)) {
            this.n = NoticeManager.LJI(new int[]{i5}) - NoticeManager.LJI(new int[]{90});
        }
        NoticeSessionUtilsKt.LIZLLL("ripsSession/generalNotice", "groupId=" + i + ", groupId=" + iLJ + ", priority=" + i3 + ", content=" + this.v + ", unreadCount=" + this.n + ", highLight=" + strLJI + ", isMute=" + LJJII());
        this.z = new ALambdaS135S0101000_36(this, i2, 4);
        this.A = new ALambdaS867S0100000_36(this, 831);
    }
}

package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh;

import X.AbstractC1860840yPn;
import X.C1511405p7;
import X.C1846730y32;
import X.C1857680yKh;
import X.C1857740yKn;
import X.C1859550yNi;
import X.C1860750yPe;
import X.C1861090yQC;
import X.C1861130yQG;
import X.C1861200yQN;
import X.C1861230yQQ;
import X.C1865690yXc;
import X.InterfaceC1857730yKm;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.experiment.ImRedPointSizeOpt;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class InteractiveNoticeViewHolder extends BaseSessionViewHolder {
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10762t;
    public final Lazy u;
    public final ImageView v;
    public final Lazy w;

    public final View D2() {
        Object value = this.u.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final DuxBadgeView F2() {
        Object value = this.s.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxBadgeView) value;
    }

    public final ImageView G2() {
        Object value = this.f10762t.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public final void x2() {
        super.x2();
        BaseSessionViewHolder.w2(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_title), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yb6));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public final void i2(InterfaceC1857730yKm sessionState) {
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        ImFrescoHelper.LJJIIZ(this.g, sessionState.getAvatar(), "InteractiveNoticeViewHolder1");
    }

    public final void A2(C1860750yPe c1860750yPe) {
        if (c1860750yPe == null) {
            return;
        }
        if (c1860750yPe.LIZLLL()) {
            C1860750yPe c1860750yPeLJII = C1859550yNi.LJII(true);
            Integer numLIZIZ = c1860750yPeLJII.LIZIZ();
            Integer numLIZ = c1860750yPeLJII.LIZ();
            if (numLIZIZ != null && numLIZ != null) {
                View view = this.itemView;
                int iLIZ = C1859550yNi.LIZ(numLIZIZ.intValue(), true);
                numLIZ.intValue();
                C1511405p7.LIZ(iLIZ, view);
                return;
            }
            C1511405p7.LIZIZ(this.itemView);
            return;
        }
        C1511405p7.LIZIZ(this.itemView);
    }

    public final void H2(InterfaceC1857730yKm interfaceC1857730yKm) {
        String strLIZIZ;
        ContentState content = interfaceC1857730yKm.getContent();
        if (content != null) {
            strLIZIZ = content.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (TextUtils.isEmpty(strLIZIZ)) {
            this.f.setVisibility(8);
        } else {
            this.f.setVisibility(0);
        }
    }

    public final void I2(InterfaceC1857730yKm interfaceC1857730yKm) {
        UnreadState.UnreadStyle unreadStyleLIZJ;
        boolean z;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        UnreadState unreadStateLIZIZ = interfaceC1857730yKm.LIZIZ();
        UnreadState.UnreadStyle unreadStyleLIZJ2 = null;
        if (unreadStateLIZIZ != null) {
            unreadStyleLIZJ = unreadStateLIZIZ.LIZJ();
        } else {
            unreadStyleLIZJ = null;
        }
        boolean z2 = true;
        if (unreadStyleLIZJ == UnreadState.UnreadStyle.Number) {
            z = true;
        } else {
            z = false;
        }
        UnreadState unreadStateLIZIZ2 = interfaceC1857730yKm.LIZIZ();
        if (unreadStateLIZIZ2 != null) {
            unreadStyleLIZJ2 = unreadStateLIZIZ2.LIZJ();
        }
        if (unreadStyleLIZJ2 != UnreadState.UnreadStyle.Dot) {
            z2 = false;
        }
        C1857740yKn.LIZIZ(interfaceC1857730yKm, itemView, z, z2, this.f.getText(), this.h);
    }

    public final void z2(boolean z) {
        if (z) {
            C1860750yPe c1860750yPeLJII = C1859550yNi.LJII(true);
            Integer numLIZ = c1860750yPeLJII.LIZ();
            Integer numLIZIZ = c1860750yPeLJII.LIZIZ();
            if (numLIZ != null && numLIZIZ != null) {
                View view = this.itemView;
                int iIntValue = numLIZIZ.intValue();
                numLIZ.intValue();
                view.setBackground(view.getContext().getResources().getDrawable(iIntValue));
                return;
            }
            this.itemView.setBackground(null);
            return;
        }
        this.itemView.setBackground(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0176  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C2(X.InterfaceC1857730yKm r17) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.InteractiveNoticeViewHolder.C2(X.0yKm):void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public final void h2(InterfaceC1857730yKm sessionState, int i) {
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        super.h2(sessionState, i);
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.TAB_BIND_NOTICE_HOLDER, new ALambdaS561S0200000_36(this, sessionState, 125), null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public final void o2(InterfaceC1857730yKm sessionState, int i, List<? extends AbstractC1860840yPn> payloads) {
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.o2(sessionState, i, payloads);
        if (payloads.contains(C1861230yQQ.LIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interactive bindWithPayload with unread ");
            sb.append(i);
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", StringBuilderCache.release(sb));
            C2(sessionState);
        }
        if (payloads.contains(C1861090yQC.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "interactive bindWithPayload with content");
            H2(sessionState);
        }
        if (payloads.contains(C1861130yQG.LIZ) && (sessionState instanceof C1857680yKh)) {
            z2(((C1857680yKh) sessionState).LJIIIIZZ);
        }
        if (payloads.contains(C1861200yQN.LIZ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("interactive bindWithPayload with stickyTop ");
            sb2.append(i);
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", StringBuilderCache.release(sb2));
            if (sessionState instanceof C1857680yKh) {
                A2(((C1857680yKh) sessionState).LJ());
            }
        }
        I2(sessionState);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, kotlin.Unit] */
    public InteractiveNoticeViewHolder(View itemView, String str, String str2) {
        super(itemView, str, str2);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 620));
        this.f10762t = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 508));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 619));
        this.v = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j4j);
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 618));
        this.g.getHierarchy().setPlaceholderImage(R.color.__res_0x7f060040, ScalingUtils.ScaleType.CENTER_CROP);
        DuxBadgeView duxBadgeViewF2 = F2();
        SkinResourceManager skinResourceManager = SkinResourceManager.INSTANCE;
        duxBadgeViewF2.setTextColor(skinResourceManager.getBadgeTextColor(this.itemView.getContext(), R.color.BGPrimary));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        G2().setImageDrawable(skinResourceManager.getDotBackground(this.itemView.getContext(), R.drawable.im_bottom_tab_dot));
        C1846730y32 fontMode = PlatformAbility.LIZIZ.getFont().getFontMode();
        DuxBadgeView duxBadgeViewF22 = F2();
        int iLIZIZ = (int) (ImRedPointSizeOpt.LIZ().LIZIZ() * fontMode.LIZ);
        AhaUtil.Companion.getClass();
        duxBadgeViewF22.LJJ(C1865690yXc.LIZLLL(ImRedPointSizeOpt.LIZ().LIZ(), F2().getContext()), iLIZIZ);
        TextPaint paint = F2().getPaint();
        if (paint != null) {
            paint.setFakeBoldText(true);
        }
        this.k.setImportantForAccessibility(4);
    }
}

package com.ss.android.ugc.aweme.im.sdk.module.session;

import X.AbstractC1859580yNl;
import X.C0B7U;
import X.C1849320y7D;
import X.C1850840y9f;
import X.C1858870yMc;
import X.C1859600yNn;
import X.C1866710yZG;
import X.InterfaceC1858980yMn;
import X.InterfaceC559030LpS;
import Y.ACListenerS7S0300000_6;
import Y.ATListenerS455S0200000_36;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.module.session.InteractiveNoticeViewHolder;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.widget.BadgeTextView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class InteractiveNoticeViewHolder extends RecyclerView.ViewHolder implements InterfaceC1858980yMn {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public AbstractC1859580yNl j;
    public int k;

    @Override // X.InterfaceC1858980yMn
    public final void detachView() {
    }

    public final AvatarImageView i2() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AvatarImageView) value;
    }

    public final BadgeTextView j2() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BadgeTextView) value;
    }

    public final ImageView k2() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    @Override // X.InterfaceC1858980yMn
    public final void n() {
        int iLJJII;
        String strLJIIZILJ;
        int iLJIILIIL;
        int iLJIJJLI;
        InterfaceC559030LpS interfaceC559030LpSH2;
        new C1858870yMc().LIZ.LIZ = "attachView";
        AbstractC1859580yNl abstractC1859580yNl = this.j;
        if (abstractC1859580yNl != null) {
            iLJJII = abstractC1859580yNl.LJJII();
        } else {
            iLJJII = 0;
        }
        int i = this.k;
        AbstractC1859580yNl abstractC1859580yNl2 = this.j;
        String strLJIIZILJ2 = null;
        if (abstractC1859580yNl2 != null) {
            strLJIIZILJ = abstractC1859580yNl2.LJIIZILJ();
        } else {
            strLJIIZILJ = null;
        }
        String str = C1850840y9f.LIZ;
        AbstractC1859580yNl abstractC1859580yNl3 = this.j;
        if (abstractC1859580yNl3 != null) {
            iLJIILIIL = abstractC1859580yNl3.LJIILIIL();
        } else {
            iLJIILIIL = 0;
        }
        AbstractC1859580yNl abstractC1859580yNl4 = this.j;
        if (abstractC1859580yNl4 != null) {
            iLJIJJLI = abstractC1859580yNl4.LJIJJLI();
        } else {
            iLJIJJLI = 0;
        }
        SessionPageEventUtils.LJ(new C1859600yNn((String) null, -1, i, (String) null, strLJIIZILJ, iLJJII, "notice", false, (String) null, (String) null, iLJIILIIL, iLJIJJLI, str, (String) null, (Map) null, (String) null, 98944));
        AbstractC1859580yNl abstractC1859580yNl5 = this.j;
        if ((abstractC1859580yNl5 != null && abstractC1859580yNl5.LJJJJZ() == -1) || (interfaceC559030LpSH2 = h2(this.j)) == null) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSH2;
        c1849320y7D.LJJIFFI("action_type", "show");
        AbstractC1859580yNl abstractC1859580yNl6 = this.j;
        if (abstractC1859580yNl6 != null) {
            strLJIIZILJ2 = abstractC1859580yNl6.LJIIZILJ();
        }
        SessionPageEventUtils.LJFF(strLJIIZILJ2, c1849320y7D.builder());
        AbstractC1859580yNl abstractC1859580yNl7 = this.j;
        if (abstractC1859580yNl7 == null) {
            return;
        }
        PlatformAbility.LIZIZ.getAwemeNotice().LJIJ(abstractC1859580yNl7);
    }

    public static InterfaceC559030LpS h2(AbstractC1859580yNl abstractC1859580yNl) {
        if (abstractC1859580yNl == null) {
            return null;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        String strLJJIJIIJI = platformAbility.getAwemeNotice().LJJIJIIJI(abstractC1859580yNl.LJJJJZ());
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("notice_type", "number_dot");
        c1849320y7D.LJJIFFI("account_type", strLJJIJIIJI);
        c1849320y7D.LJIL(abstractC1859580yNl.LJJII(), "show_cnt");
        String strLJJIJ = platformAbility.getSocialNotice().LJJIJ(abstractC1859580yNl);
        platformAbility.getSocialNotice().LJJJIL();
        if (Intrinsics.areEqual(strLJJIJ, "sf_redpacket") && Intrinsics.areEqual(strLJJIJIIJI, "interaction")) {
            platformAbility.getRelation().LJJJJZI();
            platformAbility.getRelation().LJIJJ();
            c1849320y7D.LJJIFFI("params_for_activity", "ug_activity");
        }
        abstractC1859580yNl.LJJJLL(c1849320y7D.LIZ);
        return c1849320y7D;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractiveNoticeViewHolder(View itemView, final C0B7U c0b7u) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 526));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 530));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 529));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 506));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 528));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 507));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 527));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 426));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(itemView, 525));
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(itemView, new ATListenerS455S0200000_36(this, atomicBoolean, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS7S0300000_6(this, atomicBoolean, c0b7u, 34));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(itemView, new View.OnLongClickListener() { // from class: X.0B7V
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C0B7V.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C0B7V c0b7v, View v) {
                C0B7U c0b7u2;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c0b7v.toString());
                        sb.append(',');
                        if (v == null) {
                            simpleName = null;
                        } else {
                            simpleName = v.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.InteractiveNoticeViewHolder$3", "com_ss_android_ugc_aweme_im_sdk_module_session_InteractiveNoticeViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                c0b7v.getClass();
                Intrinsics.checkNotNullParameter(v, "v");
                InteractiveNoticeViewHolder interactiveNoticeViewHolder = c0b7v.a;
                AbstractC1859580yNl abstractC1859580yNl = interactiveNoticeViewHolder.j;
                if (abstractC1859580yNl != null && (c0b7u2 = c0b7u) != null) {
                    Context context = v.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    c0b7u2.LLILII(interactiveNoticeViewHolder.k, 0, context, abstractC1859580yNl);
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }
}

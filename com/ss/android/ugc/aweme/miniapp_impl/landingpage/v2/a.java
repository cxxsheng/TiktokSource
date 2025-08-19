package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import X.C0XNL;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.menu.DuxPopoverMenuView;
import com.bytedance.dux.popover.menu.PopoverMenuLinearLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes24.dex */
public final class a extends DuxPopoverMenuView {
    public Lambda j;
    public ArrayList<b> k;

    /* renamed from: com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.a$a, reason: collision with other inner class name */
    public static final class C0321a {
        public final Context LIZ;
        public final Function1<? super View, Unit> LIZIZ;
        public final ArrayList<b> LIZJ;

        /* JADX WARN: Type inference failed for: r0v25, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
        public final a LIZIZ() {
            a aVar = new a(this.LIZ);
            aVar.k = this.LIZJ;
            aVar.setPressedWithArrow(false);
            aVar.setForceDark(false);
            aVar.j = (Lambda) this.LIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(aVar.getContext()), R.layout.__res_0x7f0d0c36, aVar, true);
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(aVar, R.id.ubo);
            Iterator<b> it = aVar.k.iterator();
            int i = 0;
            while (it.hasNext()) {
                b next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                b bVar = next;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(aVar.getContext()), R.layout.__res_0x7f0d2530, viewGroup, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.dux.popover.menu.PopoverMenuLinearLayout");
                PopoverMenuLinearLayout popoverMenuLinearLayout = (PopoverMenuLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(popoverMenuLinearLayout, new ACListenerS40S0100000_2(bVar, 3143));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.jqf);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id._2y8_res_0x7f0abc03);
                if (i == 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.vag).setVisibility(4);
                }
                if (aVar.k.size() == 1) {
                    popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.ONLY_ONE);
                } else if (i == 0) {
                    popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.FIRST);
                } else if (i == aVar.k.size() - 1) {
                    popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.LAST);
                }
                aVar.LIZJ(popoverMenuLinearLayout);
                CharSequence charSequence = bVar.LIZ;
                if (charSequence != null) {
                    textView.setText(charSequence);
                }
                if (aVar.getForceDark()) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(aVar.getContext(), R.color.__res_0x7f060095));
                    popoverMenuLinearLayout.setForceDark(true);
                }
                if (bVar.LIZIZ) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(aVar.getContext(), R.color.__res_0x7f0601e7));
                }
                aVar.j.invoke(popoverMenuLinearLayout);
                viewGroup.addView(popoverMenuLinearLayout);
                i = i2;
            }
            return aVar;
        }

        public C0321a(FragmentActivity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.LIZ = context;
            this.LIZIZ = AFLambdaS387S0000000_29.get$arr$(145);
            this.LIZJ = new ArrayList<>();
        }

        public final void LIZ(CharSequence charSequence, Function1 function1) {
            this.LIZJ.add(new b(charSequence, function1));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context, null, 0, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = AFLambdaS387S0000000_29.get$arr$(146);
        this.k = new ArrayList<>();
    }

    @Override // com.bytedance.dux.popover.menu.DuxPopoverMenuView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.v2.MiniAppDuxPopoverEntranceMenuView", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_v2_MiniAppDuxPopoverEntranceMenuView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static final class b {
        public final CharSequence LIZ;
        public final boolean LIZIZ = false;
        public final Function1<? super View, Unit> LIZJ;

        public b(CharSequence charSequence, Function1 function1) {
            this.LIZ = charSequence;
            this.LIZJ = function1;
        }
    }
}

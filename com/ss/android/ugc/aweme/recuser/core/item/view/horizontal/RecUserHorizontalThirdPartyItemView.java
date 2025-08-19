package com.ss.android.ugc.aweme.recuser.core.item.view.horizontal;

import X.C0XNL;
import X.C104P;
import X.C105K;
import X.C105M;
import X.C192285104i;
import X.C19323110by;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView;
import com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes33.dex */
public abstract class RecUserHorizontalThirdPartyItemView<Item extends C105M> extends AbsRecUserItemView<Item> {
    public final Set<String> e;
    public final String f;
    public final int g;
    public final AvatarImageWithVerify h;
    public final DmtTextView i;
    public final DmtTextView j;
    public final TextView k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final C19323110by f11945m;
    public Item n;

    public final Item getData() {
        return this.n;
    }

    public final AvatarImageWithVerify getMAvatarIv() {
        return this.h;
    }

    public final Item getMData() {
        return this.n;
    }

    public final String getMEnterFrom() {
        return this.f;
    }

    public final int getMRecommendType() {
        return this.g;
    }

    public final Set<String> getMShownIds() {
        return this.e;
    }

    private final RecUserViewModel getRecUserViewModel() {
        return (RecUserViewModel) this.f11945m.getValue();
    }

    public void LIZLLL() {
        getRecUserContext().b.LJ.LJFF.invoke();
    }

    public final void setMData(Item item) {
        this.n = item;
    }

    public void LJ(Item data) {
        Intrinsics.checkNotNullParameter(data, "data");
        getRecUserContext().b.LJ.LJFF.invoke();
        getRecUserViewModel().fl1(data);
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.it.v.hor1.RecUserHorizontalThirdPartyItemView", "com_ss_android_ugc_aweme_recuser_core_item_view_horizontal_RecUserHorizontalThirdPartyItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecUserHorizontalThirdPartyItemView(C192285104i recUserContext) {
        int i;
        super(recUserContext);
        Intrinsics.checkNotNullParameter(recUserContext, "recUserContext");
        C104P c104p = recUserContext.b;
        RelationItemViewMobParams relationItemViewMobParams = c104p.LIZLLL;
        this.e = relationItemViewMobParams.LJJIFFI;
        this.f = relationItemViewMobParams.LIZ;
        this.g = relationItemViewMobParams.LJJ;
        C105K c105k = c104p.LJ.LJIILIIL;
        LayoutInflater.from(getContext()).inflate(c105k.LIZJ, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = c105k.LIZ.getWidth();
            layoutParams.height = c105k.LIZ.getHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        if (layoutParams2 != null) {
            i = layoutParams2.height;
        } else {
            i = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-2, i));
        this.h = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar);
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.user_name);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vmj);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jbj);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.close);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RecUserViewModel.class);
        this.f11945m = new C19323110by(orCreateKotlinClass, new ALambdaS869S0100000_38(orCreateKotlinClass, 684), new ALambdaS869S0100000_38(recUserContext, 685), new ALambdaS869S0100000_38(recUserContext, 686), null);
    }

    @Override // com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView
    /* renamed from: LJFF, reason: merged with bridge method [inline-methods] */
    public void LIZ(Item data) {
        String string;
        CharSequence text;
        CharSequence text2;
        Intrinsics.checkNotNullParameter(data, "data");
        this.n = data;
        AvatarImageWithVerify avatarImageWithVerify = this.h;
        if (avatarImageWithVerify != null) {
            avatarImageWithVerify.setBackgroundResource(R.drawable.__res_0x7f082142);
        }
        DmtTextView dmtTextView = this.i;
        if (dmtTextView != null) {
            dmtTextView.setText(data.e);
        }
        DmtTextView dmtTextView2 = this.j;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(data.f);
        }
        StringBuilder sb = StringBuilderCache.get();
        DmtTextView dmtTextView3 = this.i;
        String string2 = null;
        if (dmtTextView3 != null && (text2 = dmtTextView3.getText()) != null) {
            string = text2.toString();
        } else {
            string = null;
        }
        sb.append(string);
        DmtTextView dmtTextView4 = this.j;
        if (dmtTextView4 != null && (text = dmtTextView4.getText()) != null) {
            string2 = text.toString();
        }
        sb.append(string2);
        setContentDescription(StringBuilderCache.release(sb));
        TextView textView = this.k;
        if (textView != null) {
            String string3 = textView.getContext().getString(R.string.__res_0x7f111975);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            textView.setText(string3);
            textView.setContentDescription(textView.getContext().getString(R.string.__res_0x7f1133e8, string3));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.ConstTextInverse));
            textView.setBackgroundResource(R.drawable.__res_0x7f0808e2);
            ViewExtensionFunctionsKt.onDebounceClick(500L, textView, new ALambdaS922S0100000_38((RecUserHorizontalThirdPartyItemView) this, 811));
        }
        View view = this.l;
        if (view != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view, new ALambdaS511S0200000_38(this, (RecUserHorizontalThirdPartyItemView<int>) data, 129));
        }
        ViewExtensionFunctionsKt.onDebounceClick(500L, this, new ALambdaS922S0100000_38((RecUserHorizontalThirdPartyItemView) this, 812));
    }
}

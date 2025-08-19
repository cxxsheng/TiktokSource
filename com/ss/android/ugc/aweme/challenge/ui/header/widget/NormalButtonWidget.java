package com.ss.android.ugc.aweme.challenge.ui.header.widget;

import X.C1330020kbd;
import X.C1330030kbe;
import X.C1330160kbr;
import Y.ACListenerS43S0100000_6;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.pageparam.HeaderParam;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.NormalButtonWidget;
import com.ss.android.ugc.aweme.challenge.ui.viewholder.AbsChallengeViewHolder;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class NormalButtonWidget extends CommonWidget {
    public final HeaderParam l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Unit> f8873m;
    public C1330160kbr n;

    @Override // X.AbstractC1330370kcC
    public int LJIILLIIL() {
        return R.layout.__res_0x7f0d0637;
    }

    public void LJIJJLI(DmtTextView dmtTextView) {
    }

    public void LJJ(LinearLayout linearLayout) {
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1330370kcC
    public final void onPause() {
        Activity activityLJIILL;
        super.onPause();
        if (this.n != null && (activityLJIILL = LJIILL()) != null && activityLJIILL.isFinishing()) {
            C1330160kbr c1330160kbr = this.n;
            if (c1330160kbr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCollectButtonBlock");
                c1330160kbr = null;
            }
            EventBusWrapper.unregister(c1330160kbr);
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public void LJIJJ(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d5v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        final LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0m9_res_0x7f0aad79);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        final CheckableImageView checkableImageView = (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        final DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1yn_res_0x7f0ab5a2);
        LJIJJLI(dmtTextView);
        LJJ(linearLayout);
        Transformations.map(LJIJI().j, AFLambdaS386S0000000_28.get$arr$(17)).observe(getLifecycleOwner(), new Observer() { // from class: X.0kbk
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Challenge challenge = (Challenge) obj;
                NormalButtonWidget normalButtonWidget = this.a;
                Intrinsics.checkNotNull(challenge);
                normalButtonWidget.getClass();
                C1330160kbr c1330160kbr = this.a.n;
                if (c1330160kbr != null) {
                    EventBusWrapper.unregister(c1330160kbr);
                }
                NormalButtonWidget normalButtonWidget2 = this.a;
                normalButtonWidget2.n = normalButtonWidget2.LJJI(challenge, linearLayout, checkableImageView, dmtTextView);
                C1330160kbr c1330160kbr2 = this.a.n;
                C1330160kbr c1330160kbr3 = null;
                if (c1330160kbr2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCollectButtonBlock");
                    c1330160kbr2 = null;
                }
                EventBusWrapper.register(c1330160kbr2);
                C1330160kbr c1330160kbr4 = this.a.n;
                if (c1330160kbr4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCollectButtonBlock");
                } else {
                    c1330160kbr3 = c1330160kbr4;
                }
                c1330160kbr3.LIZ(challenge, this.a.l);
                if (C1330020kbd.LJFF(challenge)) {
                    new AbsChallengeViewHolder(view) { // from class: X.0BD8
                        public final View c;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(root);
                            Intrinsics.checkNotNullParameter(root, "root");
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._05d_res_0x7f0ab069);
                            this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.nrz);
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._3hb_res_0x7f0abf7f);
                            if (textView != null) {
                                textView.setText(this.itemView.getContext().getString(R.string.__res_0x7f111111));
                                Intrinsics.checkNotNull(simpleDraweeView);
                                FrescoHelper.LIZIZ(simpleDraweeView, AppImageUri.parse(R.drawable.__res_0x7f080f55), null);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS43S0100000_6(this, 415));
                                }
                            }
                        }
                    };
                }
                this.a.f8873m.setValue(Unit.INSTANCE);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalButtonWidget(HeaderParam headerParam, MutableLiveData<Unit> finishListener) {
        super(0);
        Intrinsics.checkNotNullParameter(headerParam, "headerParam");
        Intrinsics.checkNotNullParameter(finishListener, "finishListener");
        this.l = headerParam;
        this.f8873m = finishListener;
    }

    public C1330160kbr LJJI(Challenge challenge, final LinearLayout collectContainer, final CheckableImageView collectIv, final DmtTextView dmtTextView) {
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        Intrinsics.checkNotNullParameter(collectContainer, "collectContainer");
        Intrinsics.checkNotNullParameter(collectIv, "collectIv");
        ChallengeDetailParam challengeDetailParam = LJIJI().b;
        if (C1330020kbd.LIZ(challenge, challengeDetailParam) && C1330030kbe.LIZIZ(challenge, challengeDetailParam)) {
            final ChallengeDetailParam challengeDetailParam2 = LJIJI().b;
            return new C1330160kbr(collectContainer, collectIv, dmtTextView, challengeDetailParam2) { // from class: X.0kbn
                @Override // X.C1330160kbr
                public final void LJ() {
                    int i;
                    CheckableImageView checkableImageView = this.b;
                    if (this.f3203m) {
                        i = R.drawable.__res_0x7f080f7a;
                    } else {
                        i = R.drawable.__res_0x7f080f74;
                    }
                    checkableImageView.setImageResource(i);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    ViewGroup.LayoutParams layoutParams;
                    super(collectContainer, collectIv, dmtTextView, challengeDetailParam2, 2);
                    Intrinsics.checkNotNullParameter(collectContainer, "container");
                    Intrinsics.checkNotNullParameter(collectIv, "collectIv");
                    if (!TiktokSkinHelper.isNightMode()) {
                        collectContainer.setBackgroundResource(R.drawable.__res_0x7f080f35);
                        if (dmtTextView != null) {
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(collectContainer.getContext(), R.color.__res_0x7f060180));
                        }
                    } else {
                        collectContainer.setBackgroundResource(R.drawable.__res_0x7f080f33);
                        if (dmtTextView != null) {
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(collectContainer.getContext(), R.color.ConstTextInverse));
                        }
                    }
                    collectContainer.setGravity(17);
                    ViewGroup.LayoutParams layoutParams2 = collectIv.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams.width = (int) UIUtils.dip2Px(collectContainer.getContext(), 15.5f);
                    marginLayoutParams.height = (int) UIUtils.dip2Px(collectContainer.getContext(), 15.5f);
                    marginLayoutParams.leftMargin = (int) UIUtils.dip2Px(collectContainer.getContext(), 4.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(collectIv, marginLayoutParams);
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
                    if (dmtTextView != null) {
                        layoutParams = dmtTextView.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams2.leftMargin = (int) UIUtils.dip2Px(collectContainer.getContext(), 5.0f);
                        marginLayoutParams2.rightMargin = (int) UIUtils.dip2Px(collectContainer.getContext(), 4.0f);
                    }
                    if (dmtTextView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, marginLayoutParams2);
                        dmtTextView.setTextSize(2, 15.0f);
                    }
                }
            };
        }
        return new C1330160kbr(collectContainer, collectIv, dmtTextView, LJIJI().b);
    }
}

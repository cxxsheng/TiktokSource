package com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.lynxpanel;

import X.AbstractC2153208Ox;
import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.widget.AnimatedConstraintLayout;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class FeedVideoRedPacketLynxPanelRootModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedVideoRedPacketLynxPanelRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new FeedVideoRedPacketLynxPanelAnimPresenter());
        qGroupPresenter.add(new AbstractC2153208Ox() { // from class: X.08Or
            @Override // X.AbstractC2153208Ox
            public final void LJJIJ(final C2153308Oy panelParams) {
                Intrinsics.checkNotNullParameter(panelParams, "panelParams");
                AnimatedConstraintLayout animatedConstraintLayout = (AnimatedConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ik6);
                if (animatedConstraintLayout != null) {
                    animatedConstraintLayout.setFixedHeightValue(panelParams.b);
                    animatedConstraintLayout.setOnTranslationYChangeListener(new InterfaceC2138408Jf() { // from class: X.08Ot
                        @Override // X.InterfaceC2138408Jf
                        public final void LIZ(float f) {
                            MutableLiveData<Integer> mutableLiveData;
                            float f2 = panelParams.b - f;
                            C2153008Ov c2153008Ov = this.i;
                            if (c2153008Ov != null && (mutableLiveData = c2153008Ov.c) != null) {
                                mutableLiveData.setValue(Integer.valueOf((int) f2));
                            }
                        }
                    });
                    animatedConstraintLayout.setTranslationYStartListener(new C085X() { // from class: X.08Os
                        @Override // X.C085X
                        public final void LIZ(float f, float f2) {
                            MutableLiveData<Pair<Float, Float>> mutableLiveData;
                            C2153008Ov c2153008Ov = this.LIZ.i;
                            if (c2153008Ov != null && (mutableLiveData = c2153008Ov.d) != null) {
                                mutableLiveData.setValue(TuplesKt.to(Float.valueOf(f), Float.valueOf(f2)));
                            }
                        }
                    });
                    animatedConstraintLayout.setOnStateChangeListener(new InterfaceC2138508Jg() { // from class: X.08Ou
                        @Override // X.InterfaceC2138508Jg
                        public final void onStateChange(int i) {
                            MutableLiveData<Integer> mutableLiveData;
                            C2153008Ov c2153008Ov = this.LIZ.i;
                            if (c2153008Ov != null && (mutableLiveData = c2153008Ov.e) != null) {
                                mutableLiveData.setValue(Integer.valueOf(i));
                            }
                        }
                    });
                    animatedConstraintLayout.setTopCorner(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                    AnimatedConstraintLayout.E1(animatedConstraintLayout);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ik7);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS18S0200000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 176));
            }
        });
        return qGroupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedVideoRedPacketLynxPanelRootModule(View root) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(root, "root");
        this.a = root;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}

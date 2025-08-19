package com.ss.android.ugc.aweme.ad.video;

import X.C08NI;
import X.C145Q;
import X.C145S;
import X.C145T;
import X.C1682040tlP;
import X.C202508145n;
import X.C2277408pN;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS61S0100000_24;
import Y.AObjectS177S0100000_40;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;

/* loaded from: classes36.dex */
public final class AdVideoBrandUIPresenter extends QPresenter {
    public final int a;
    public C145Q c;
    public View d;
    public LinearLayout e;
    public DmtTextView f;
    public View g;
    public LinearLayout h;
    public Query i;
    public Query j;
    public Query k;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 62));
    public final AObjectS177S0100000_40 l = new AObjectS177S0100000_40(this, 26);

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS177S0100000_40 f8516m = new AObjectS177S0100000_40(this, 27);

    public final C08NI T() {
        return (C08NI) this.b.getValue();
    }

    public final void U() {
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            C145T.LIZ(linearLayout);
        }
        LinearLayout linearLayout2 = this.h;
        if (linearLayout2 != null) {
            C145T.LIZ(linearLayout2);
        }
        View view = this.g;
        if (view != null) {
            C145T.LIZ(view);
        }
        DmtTextView dmtTextView = this.f;
        if (dmtTextView != null) {
            C145T.LIZ(dmtTextView);
        }
    }

    public final void V() {
        AwemeRawAd awemeRawAdLIZ;
        int iLIZIZ;
        String string;
        C145Q c145q = this.c;
        if (c145q != null && (awemeRawAdLIZ = c145q.LIZ()) != null) {
            C145Q c145q2 = this.c;
            if (c145q2 != null) {
                iLIZIZ = c145q2.LIZIZ();
            } else {
                iLIZIZ = 0;
            }
            Long creativeId = awemeRawAdLIZ.getCreativeId();
            if (creativeId == null || (string = creativeId.toString()) == null) {
                string = "";
            }
            C202508145n.LIZ(Integer.valueOf(iLIZIZ), "break", string, awemeRawAdLIZ.getLogExtra(), String.valueOf(awemeRawAdLIZ.getGroupId()), null);
        }
    }

    public final void W() {
        AwemeRawAd awemeRawAdLIZ;
        String string;
        C145Q c145q = this.c;
        if (c145q != null && (awemeRawAdLIZ = c145q.LIZ()) != null) {
            Long creativeId = awemeRawAdLIZ.getCreativeId();
            if (creativeId == null || (string = creativeId.toString()) == null) {
                string = "";
            }
            C202508145n.LIZ(null, "otherclick", string, awemeRawAdLIZ.getLogExtra(), String.valueOf(awemeRawAdLIZ.getGroupId()), null);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QArchLiveData<Long> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        super.onUnBind();
        C145T.LIZ(getView());
        U();
        C08NI c08niT = T();
        if (c08niT != null && (qArchLiveData2 = c08niT.e) != null) {
            qArchLiveData2.removeObserver(this.l);
        }
        C08NI c08niT2 = T();
        if (c08niT2 != null && (qArchLiveData = c08niT2.f) != null) {
            qArchLiveData.removeObserver(this.f8516m);
        }
    }

    public final void X() {
        Integer numValueOf;
        ArrayList<AwemeRawAd> arrayList;
        AwemeRawAd awemeRawAd;
        String buttonText;
        ArrayList<AwemeRawAd> arrayList2;
        AwemeRawAd awemeRawAd2;
        AwemeTextLabelModel label;
        String labelName;
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            C145T.LIZIZ(linearLayout);
        }
        LinearLayout linearLayout2 = this.h;
        if (linearLayout2 != null) {
            C145T.LIZIZ(linearLayout2);
        }
        if (this.a == 1) {
            View view = this.g;
            if (view != null) {
                C145T.LIZ(view);
            }
        } else {
            View view2 = this.g;
            if (view2 != null) {
                C145T.LIZIZ(view2);
            }
        }
        C145Q c145q = this.c;
        Integer numValueOf2 = null;
        if (c145q != null && (arrayList2 = c145q.LJ) != null && (awemeRawAd2 = arrayList2.get(0)) != null && (label = awemeRawAd2.getLabel()) != null && (labelName = label.getLabelName()) != null) {
            DmtTextView dmtTextView = this.f;
            if (dmtTextView != null) {
                dmtTextView.setText(labelName);
            }
            DmtTextView dmtTextView2 = this.f;
            if (dmtTextView2 != null) {
                C145T.LIZIZ(dmtTextView2);
            }
        }
        C145Q c145q2 = this.c;
        if (c145q2 != null && (arrayList = c145q2.LJ) != null && (awemeRawAd = arrayList.get(0)) != null && (buttonText = awemeRawAd.getButtonText()) != null && buttonText.length() != 0) {
            Query query = this.i;
            if (query != null) {
                query.text(buttonText);
            }
        } else {
            Query query2 = this.i;
            if (query2 != null) {
                query2.text("查看详情");
            }
        }
        Query query3 = this.j;
        if (query3 != null) {
            C145Q c145q3 = this.c;
            if (c145q3 != null) {
                numValueOf = Integer.valueOf(c145q3.LJII);
            } else {
                numValueOf = null;
            }
            query3.text(String.valueOf(numValueOf));
        }
        Query query4 = this.k;
        if (query4 != null) {
            StringBuilder sb = StringBuilderCache.get();
            C145Q c145q4 = this.c;
            if (c145q4 != null) {
                numValueOf2 = Integer.valueOf(c145q4.LJIIIIZZ);
            }
            sb.append(numValueOf2);
            sb.append("s 后可关闭广告");
            query4.text(StringBuilderCache.release(sb));
        }
    }

    public AdVideoBrandUIPresenter(int i) {
        this.a = i;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        QArchLiveData<Long> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        QArchLiveData<Boolean> qArchLiveData3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        if (qModel instanceof C1682040tlP) {
            C145S.LIZ.getClass();
            C145Q c145q = C145S.LIZIZ;
            if (c145q == null || !c145q.LJFF) {
                C145T.LIZIZ(getView());
                this.d = getQuery().find(R.id.cd__res_0x7f0a13eb).view();
                this.g = getQuery().find(R.id.cd__res_0x7f0a13ea).view();
                this.f = (DmtTextView) getQuery().find(R.id._0au_res_0x7f0aab84).view();
                this.i = getQuery().find(R.id._3p1_res_0x7f0ac0e2);
                this.k = getQuery().find(R.id._3ou_res_0x7f0ac0b1);
                this.j = getQuery().find(R.id._3ot_res_0x7f0ac0b0);
                this.h = (LinearLayout) getQuery().find(R.id.cg__res_0x7f0a1460).view();
                LinearLayout linearLayout = (LinearLayout) getQuery().find(R.id.cgr).view();
                this.e = linearLayout;
                this.c = C145S.LIZIZ;
                if (linearLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS42S0100000_4(this, 141));
                }
                View view = this.d;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 142));
                }
                LinearLayout linearLayout2 = this.h;
                if (linearLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS61S0100000_24(this, 9));
                }
                View view2 = this.g;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS42S0100000_4(this, 143));
                }
                C145Q c145q2 = this.c;
                if (c145q2 != null && c145q2.LJ != null) {
                    X();
                } else {
                    U();
                }
                if (this.a == 1) {
                    View view3 = this.d;
                    if (view3 != null) {
                        C145T.LIZIZ(view3);
                    }
                    View view4 = this.g;
                    if (view4 != null) {
                        C145T.LIZ(view4);
                    }
                    View view5 = this.d;
                    if (view5 != null) {
                        ViewGroup.LayoutParams layoutParams = view5.getLayoutParams();
                        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams4.topMargin = DuxUnitExtensionKt.dp2px(2);
                            marginLayoutParams4.leftMargin = DuxUnitExtensionKt.dp2px(82);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, marginLayoutParams4);
                        }
                        view5.setPadding(DuxUnitExtensionKt.dp2px(18), DuxUnitExtensionKt.dp2px(18), DuxUnitExtensionKt.dp2px(15), DuxUnitExtensionKt.dp2px(15));
                    }
                    DmtTextView dmtTextView = this.f;
                    if (dmtTextView != null) {
                        ViewGroup.LayoutParams layoutParams2 = dmtTextView.getLayoutParams();
                        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                            marginLayoutParams3.leftMargin = DuxUnitExtensionKt.dp2px(90);
                            marginLayoutParams3.bottomMargin = DuxUnitExtensionKt.dp2px(24);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, marginLayoutParams3);
                        }
                    }
                    LinearLayout linearLayout3 = this.e;
                    if (linearLayout3 != null) {
                        ViewGroup.LayoutParams layoutParams3 = linearLayout3.getLayoutParams();
                        if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                            marginLayoutParams2.topMargin = DuxUnitExtensionKt.dp2px(20);
                            marginLayoutParams2.rightMargin = DuxUnitExtensionKt.dp2px(90);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, marginLayoutParams2);
                        }
                    }
                    LinearLayout linearLayout4 = this.h;
                    if (linearLayout4 != null) {
                        ViewGroup.LayoutParams layoutParams4 = linearLayout4.getLayoutParams();
                        if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                            marginLayoutParams.bottomMargin = DuxUnitExtensionKt.dp2px(24);
                            marginLayoutParams.rightMargin = DuxUnitExtensionKt.dp2px(90);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout4, marginLayoutParams);
                        }
                    }
                } else {
                    View view6 = this.d;
                    if (view6 != null) {
                        C145T.LIZ(view6);
                    }
                    View view7 = this.d;
                    if (view7 != null) {
                        view7.setPadding(DuxUnitExtensionKt.dp2px(20), DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(15), DuxUnitExtensionKt.dp2px(15));
                    }
                }
                if (!hasBind()) {
                    C08NI c08niT = T();
                    if (c08niT != null && (qArchLiveData3 = c08niT.a) != null) {
                        qArchLiveData3.observe(getQContext().lifecycleOwner(), new C2277408pN(new ALambdaS924S0100000_40(this, 25)));
                    }
                    C08NI c08niT2 = T();
                    if (c08niT2 != null && (qArchLiveData2 = c08niT2.e) != null) {
                        qArchLiveData2.observe(getQContext().lifecycleOwner(), this.l);
                    }
                    C08NI c08niT3 = T();
                    if (c08niT3 != null && (qArchLiveData = c08niT3.f) != null) {
                        qArchLiveData.observe(getQContext().lifecycleOwner(), this.f8516m);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        C145T.LIZ(getView());
    }
}

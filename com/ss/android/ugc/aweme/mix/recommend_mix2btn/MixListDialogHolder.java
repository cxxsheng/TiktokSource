package com.ss.android.ugc.aweme.mix.recommend_mix2btn;

import X.C1214150hak;
import X.C1315210kDk;
import X.C1698990uCk;
import X.C1699090uCu;
import X.C1699130uCy;
import X.C1699570uDg;
import X.C1699890uEC;
import X.C1699900uED;
import X.C1699930uEG;
import X.C1699940uEH;
import X.C1699950uEI;
import X.C1HGI;
import X.C2280708pu;
import X.C2396821IlR;
import X.C556810Lls;
import X.C817760Vvn;
import X.InterfaceC1313810kBU;
import X.InterfaceC1477705jg;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS45S0200000_33;
import Y.ASListenerS22S0100000_33;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.mix.MixRefreshLayout;
import com.ss.android.ugc.aweme.mix.model.MixListDialogParam;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService;
import com.ss.android.ugc.aweme.search.AutoMixAuthorInfo;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "废弃，为搜索业务暂时保留")
/* loaded from: classes28.dex */
public final class MixListDialogHolder {
    public final FragmentActivity LIZ;
    public final Fragment LIZIZ;
    public final MixListDialogParam LIZJ;
    public final MixListDialog LIZLLL;
    public final LinearLayout LJ;
    public final RecyclerView LJFF;
    public final DmtStatusView LJI;
    public final MixRefreshLayout LJII;
    public C1699090uCu LJIIIIZZ;
    public String LJIIIZ;
    public final Lazy LJIIJ;
    public C1699900uED LJIIJJI;
    public final C1699890uEC LJIIL;

    public final C1699570uDg LIZ() {
        return (C1699570uDg) this.LJIIJ.getValue();
    }

    public final void LIZIZ(boolean z) {
        C556810Lls c556810Lls;
        List<Aweme> listNl1;
        if (z && (c556810Lls = LIZ().a) != null && (listNl1 = c556810Lls.nl1()) != null && ((ArrayList) listNl1).size() == 1) {
            this.LJFF.setVisibility(8);
            this.LJI.showLoading();
        } else {
            this.LJI.setVisibility(8);
            this.LJFF.setVisibility(0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0uEC] */
    public MixListDialogHolder(FragmentActivity activity, Fragment fragment, MixListDialogParam param, MixListDialog mixListDialog) throws Throwable {
        Object string;
        int i;
        int i2;
        FpsRecyclerView fpsRecyclerView;
        String aid;
        String authorUid;
        C1699900uED c1699900uED;
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        RelativeLayout.LayoutParams layoutParams3;
        int measuredWidth;
        String string2;
        long j;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.LayoutParams layoutParams5;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(mixListDialog, "mixListDialog");
        this.LIZ = activity;
        this.LIZIZ = fragment;
        this.LIZJ = param;
        this.LIZLLL = mixListDialog;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d25b4, new FrameLayout(activity), false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.LJ = linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.rou);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJFF = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJI = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.vt7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJII = (MixRefreshLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIIIZ = "";
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 553));
        this.LJIIL = new InterfaceC1477705jg() { // from class: X.0uEC
            @Override // X.InterfaceC1477705jg
            public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i3) {
            }

            @Override // X.InterfaceC1477705jg
            public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i3) {
            }

            @Override // X.InterfaceC1477705jg
            public final void onClick(View view, Aweme aweme, String str) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                this.a.LIZLLL.dismiss("click_item");
            }
        };
        if (C1699130uCy.LJII(param.LIZJ)) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.rdw);
            if (viewGroup != null && (layoutParams5 = viewGroup.getLayoutParams()) != null) {
                layoutParams5.height = -2;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.hkp);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null && (layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams()) != null) {
                layoutParams4.height = -1;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            int i3 = C1699900uED.i;
            if (viewGroup == null) {
                c1699900uED = null;
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0a17, viewGroup, true);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                c1699900uED = new C1699900uED(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }
            this.LJIIJJI = c1699900uED;
            Intrinsics.checkNotNull(c1699900uED);
            MixStruct mixInfo = param.LIZJ;
            c1699900uED.getClass();
            Intrinsics.checkNotNullParameter(mixInfo, "mixInfo");
            DuxTextView duxTextView = c1699900uED.c;
            if (duxTextView != null) {
                if (C1699130uCy.LJII(mixInfo)) {
                    IMixPaymentTagService iMixPaymentTagServiceLIZIZ = C1698990uCk.LIZIZ();
                    Context context = c1699900uED.a;
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    duxTextView.setText(iMixPaymentTagServiceLIZIZ.LJIIIIZZ(mixInfo, context));
                } else {
                    MixStatisStruct mixStatisStruct = mixInfo.statis;
                    if (mixStatisStruct != null) {
                        j = mixStatisStruct.playVV;
                    } else {
                        j = 0;
                    }
                    duxTextView.setText(c1699900uED.a.getString(R.string.__res_0x7f115d69, C1HGI.LIZIZ(j)));
                }
            }
            if (C1699130uCy.LJII(mixInfo)) {
                DuxTextView duxTextView2 = c1699900uED.f;
                if (duxTextView2 != null) {
                    duxTextView2.setVisibility(0);
                    duxTextView2.setText(mixInfo.mixName);
                    C1214150hak.LJIIIZ(1.0f, duxTextView2);
                    duxTextView2.setEllipsize(TextUtils.TruncateAt.END);
                }
                DuxTextView duxTextView3 = c1699900uED.e;
                if (duxTextView3 != null) {
                    duxTextView3.setVisibility(0);
                    duxTextView3.setEllipsize(null);
                    C1214150hak.LJIIIZ(0.0f, duxTextView3);
                    AutoMixAuthorInfo autoMixAuthorInfo = mixInfo.autoMixAuthorInfo;
                    if (autoMixAuthorInfo == null || (string2 = autoMixAuthorInfo.getTitle()) == null || string2.length() <= 0) {
                        string2 = c1699900uED.a.getString(R.string.__res_0x7f115d32);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    }
                    duxTextView3.setText(string2);
                }
                c1699900uED.b.setVisibility(0);
                ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(mixInfo, 3180);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1699900uED.b, aCListenerS40S0100000_2);
                DuxTextView duxTextView4 = c1699900uED.e;
                if (duxTextView4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView4, aCListenerS40S0100000_2);
                }
            } else {
                DuxTextView duxTextView5 = c1699900uED.f;
                if (duxTextView5 != null) {
                    duxTextView5.setVisibility(0);
                    duxTextView5.setText(mixInfo.mixName);
                    C1214150hak.LJIIIZ(1.0f, duxTextView5);
                    duxTextView5.setEllipsize(TextUtils.TruncateAt.END);
                }
                DuxTextView duxTextView6 = c1699900uED.e;
                if (duxTextView6 != null) {
                    duxTextView6.setVisibility(0);
                    duxTextView6.setEllipsize(null);
                    C1214150hak.LJIIIZ(0.0f, duxTextView6);
                    IMixPaymentTagService iMixPaymentTagServiceLIZIZ2 = C1698990uCk.LIZIZ();
                    Context context2 = c1699900uED.a;
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    duxTextView6.setText(iMixPaymentTagServiceLIZIZ2.LJIIIIZZ(mixInfo, context2));
                }
                View view = c1699900uED.d;
                if (view != null) {
                    view.setVisibility(0);
                }
            }
            if (C2396821IlR.LIZIZ.LJIIZILJ()) {
                c1699900uED.g.setImageResource(R.drawable.__res_0x7f0826b1);
                ViewGroup.LayoutParams layoutParams6 = c1699900uED.g.getLayoutParams();
                int iDip2Px = (int) UIUtils.dip2Px(c1699900uED.a, 24.0f);
                layoutParams6.width = iDip2Px;
                layoutParams6.height = iDip2Px;
            }
            if (c1699900uED.h == null) {
                c1699900uED.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1699900uED.itemView, R.id.f2g);
            }
            C1698990uCk.LIZIZ().LJII(c1699900uED.h, mixInfo.chargeInfo, false);
            DuxTextView duxTextView7 = c1699900uED.h;
            if (duxTextView7 != null && duxTextView7.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                DuxTextView duxTextView8 = c1699900uED.f;
                if (duxTextView8 != null) {
                    int screenWidth = UIUtils.getScreenWidth(c1699900uED.a) - ((int) UIUtils.dip2Px(c1699900uED.a, 82.0f));
                    DuxTextView duxTextView9 = c1699900uED.h;
                    if (duxTextView9 == null) {
                        measuredWidth = 0;
                    } else {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        duxTextView9.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        measuredWidth = duxTextView9.getMeasuredWidth();
                    }
                    duxTextView8.setMaxWidth(screenWidth - measuredWidth);
                }
                DuxTextView duxTextView10 = c1699900uED.f;
                layoutParams = duxTextView10 != null ? duxTextView10.getLayoutParams() : null;
                if ((layoutParams instanceof RelativeLayout.LayoutParams) && (layoutParams3 = (RelativeLayout.LayoutParams) layoutParams) != null) {
                    layoutParams3.removeRule(16);
                }
            } else {
                DuxTextView duxTextView11 = c1699900uED.f;
                layoutParams = duxTextView11 != null ? duxTextView11.getLayoutParams() : null;
                if ((layoutParams instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams) != null) {
                    layoutParams2.addRule(16, R.id.c_x_res_0x7f0a19ab);
                }
            }
        } else {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.rdq);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.rdv);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.uah);
            Object[] objArr = new Object[1];
            MixStatisStruct mixStatisStruct2 = param.LIZJ.statis;
            objArr[0] = (mixStatisStruct2 == null || (string = Long.valueOf(mixStatisStruct2.updatedToEpisode).toString()) == null) ? 0 : string;
            textView.setText(activity.getString(R.string.__res_0x7f115d37, objArr));
            Intrinsics.checkNotNull(textView);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            textView.measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
            int screenWidth2 = (UIUtils.getScreenWidth(activity) - ((int) UIUtils.dip2Px(activity, 115.0f))) - textView.getMeasuredWidth();
            textView2.setText(param.LIZJ.mixName);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            Intrinsics.checkNotNull(textView2);
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(0, 0);
            textView2.measure(iMakeMeasureSpec3, iMakeMeasureSpec3);
            if (textView2.getMeasuredWidth() > screenWidth2) {
                ViewGroup.LayoutParams layoutParams7 = textView2.getLayoutParams();
                layoutParams7.width = screenWidth2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams7);
                ViewGroup.LayoutParams layoutParams8 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams8, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams8;
                marginLayoutParams.setMargins((int) UIUtils.dip2Px(activity, 6.0f), 0, (int) UIUtils.dip2Px(activity, 6.0f), 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, marginLayoutParams);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.bjq);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ACListenerS42S0100000_4(this, 425));
            AhaUtil.Companion.getClass();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setContentDescription(C817760Vvn.LJFF(R.string.__res_0x7f115d26));
        }
        C1699900uED c1699900uED2 = this.LJIIJJI;
        if (c1699900uED2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1699900uED2.g, new ACListenerS40S0100000_2(new ALambdaS917S0100000_33(this, 395), (Function1<? super View, Unit>) 3181));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.rfe);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null && (C1699130uCy.LJIILJJIL(param.LIZJ) || C1699130uCy.LJJ(param.LIZJ) || C1699130uCy.LJII(param.LIZJ))) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.rc_);
            CheckableImageView checkableImageView = (CheckableImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.reo);
            DuxTextView duxTextView12 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.rf6);
            String str = param.LIZIZ;
            String str2 = param.LIZ;
            MixVideoParam mixVideoParam = new MixVideoParam();
            Aweme aweme = param.LIZLLL;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            mixVideoParam.feedAid = aid;
            Aweme aweme2 = param.LIZLLL;
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            mixVideoParam.feedAuthorId = authorUid;
            mixVideoParam.isMultiFeedMixSection = param.LJFF;
            C1699090uCu c1699090uCu = new C1699090uCu(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, checkableImageView, duxTextView12, "click_panel_button", str, str2, mixVideoParam, param.LJII, fragment, param.LJIIIZ, 4224);
            this.LJIIIIZZ = c1699090uCu;
            MixStruct mixStruct = param.LIZJ;
            Aweme aweme3 = param.LIZLLL;
            String aid2 = (aweme3 == null || (aid2 = aweme3.getAid()) == null) ? "" : aid2;
            c1699090uCu.LIZ(mixStruct);
            c1699090uCu.q = aid2;
            if (!C1699130uCy.LJIILJJIL(param.LIZJ) && !C1699130uCy.LJII(param.LIZJ)) {
                i = R.id.rfy;
            } else {
                i = R.id.rfy;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.rfy);
                HashMap map = new HashMap();
                Map<String, Object> map2 = param.LJIIIZ;
                if (map2 != null) {
                    for (Map.Entry<String, Object> entry : map2.entrySet()) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, new ACListenerS45S0200000_33(this, map, 11));
                }
            }
        } else {
            i = R.id.rfy;
        }
        RecyclerView recyclerView = this.LJFF;
        if ((recyclerView instanceof FpsRecyclerView) && (fpsRecyclerView = (FpsRecyclerView) recyclerView) != null) {
            fpsRecyclerView.setLabel("mix_detail_list");
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this.LIZ));
        recyclerView.setAdapter(new C1699930uEG(this.LIZIZ, this.LJIIL, this.LIZJ));
        recyclerView.setOverScrollMode(2);
        recyclerView.setNestedScrollingEnabled(false);
        C1315210kDk.LIZ(recyclerView, new InterfaceC1313810kBU() { // from class: X.0uEF
            @Override // X.InterfaceC1017920cUF
            public final void handleHasMore(boolean z2) {
            }

            @Override // X.InterfaceC1017920cUF
            public final boolean hasMore() {
                return true;
            }

            @Override // X.InterfaceC1017920cUF
            public final void preload() {
            }

            @Override // X.InterfaceC1313810kBU
            public final void LLZL(int i4) {
                C556810Lls c556810Lls = this.a.LIZ().a;
                if (c556810Lls != null) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            c556810Lls.rl1(null);
                            return;
                        }
                        return;
                    }
                    c556810Lls.sl1(null);
                }
            }
        }, 6, 6);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this.LIZ);
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        FragmentActivity context3 = this.LIZ;
        Intrinsics.checkNotNullParameter(context3, "context");
        DmtTextView dmtTextView = new DmtTextView(context3);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context3.getResources(), R.color.TextPrimary));
        dmtTextView.setTextSize(15.0f);
        dmtTextView.setText(R.string.__res_0x7f115d38);
        builderCreateDefaultBuilder.setEmptyView(dmtTextView);
        this.LJI.setBuilder(builderCreateDefaultBuilder);
        MixRefreshLayout mixRefreshLayout = this.LJII;
        mixRefreshLayout.setEnabled(true);
        mixRefreshLayout.setNestedScrollingEnabled(true);
        mixRefreshLayout.LIZIZ(true);
        mixRefreshLayout.setRecyclerView(this.LJFF);
        mixRefreshLayout.LIZ(new C1699940uEH(this, this.LIZ));
        mixRefreshLayout.LJJIII(new C1699950uEI(this.LIZ, new ALambdaS864S0100000_33(this, 552)), 150);
        mixRefreshLayout.setEnableRefresh(true);
        mixRefreshLayout.H0 = new OnRefreshListener() { // from class: X.0uEE
            @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (!NetworkUtils.isNetworkAvailable(this.a.LIZ)) {
                    DmtToast.makeNegativeToast(this.a.LIZ, R.string.network_unavailable).show();
                    MixRefreshLayout mixRefreshLayout2 = this.a.LJII;
                    if (mixRefreshLayout2 != null) {
                        mixRefreshLayout2.setRefreshing(false);
                    }
                }
            }
        };
        LIZ();
        this.LJFF.addOnScrollListener(new ASListenerS22S0100000_33(this, 5));
        C556810Lls c556810Lls = LIZ().a;
        if (c556810Lls != null) {
            BaseDataFlowViewModel.this.c.observe(this.LIZIZ, new C2280708pu(new ALambdaS917S0100000_33(this, 397)));
            BaseDataFlowViewModel.this.e.observe(this.LIZIZ, new C2280708pu(new ALambdaS917S0100000_33(this, 398)));
            BaseDataFlowViewModel.this.f.observe(this.LIZIZ, new C2280708pu(new ALambdaS917S0100000_33(this, 399)));
            BaseDataFlowViewModel.this.j.observe(this.LIZIZ, new C2280708pu(new ALambdaS506S0200000_33(this, c556810Lls, 47)));
            c556810Lls.ol1().observe(this.LIZIZ, new C2280708pu(new ALambdaS506S0200000_33(c556810Lls, this, 48)));
            BaseDataFlowViewModel.this.n.observe(this.LIZIZ, new C2280708pu(new ALambdaS506S0200000_33(c556810Lls, this, 49)));
            BaseDataFlowViewModel.this.g.observe(this.LIZIZ, new C2280708pu(new ALambdaS917S0100000_33(this, 400)));
            BaseDataFlowViewModel.this.e.observe(this.LIZIZ, new C2280708pu(new ALambdaS917S0100000_33(this, 401)));
            BaseDataFlowViewModel.this.f.observe(this.LIZIZ, new C2280708pu(new ALambdaS917S0100000_33(this, 402)));
            BaseDataFlowViewModel.this.i.observe(this.LIZIZ, new C2280708pu(new ALambdaS917S0100000_33(this, 396)));
        }
        if (this.LIZJ.LJII) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f0613e8);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.TextPrimary);
            LinearLayout linearLayout2 = this.LJ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.otl);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.setVisibility(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.comment_layout);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11.setBackground(ContextCompat.getDrawable(this.LIZ, R.drawable.__res_0x7f080c39));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.rfe);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            if (C1699130uCy.LJII(this.LIZJ.LIZJ)) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJ, R.id.rdw);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 != null) {
                    TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, R.id.f2y);
                    if (textView3 != null) {
                        textView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                    }
                    TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, R.id.f3l);
                    if (textView4 != null) {
                        textView4.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                    }
                    TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, R.id.eny);
                    if (textView5 != null) {
                        textView5.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                    }
                    TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, R.id.f24);
                    if (textView6 != null) {
                        textView6.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                    }
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, R.id.f4f);
                    if (imageView != null) {
                        imageView.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                    }
                    ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, R.id.f36);
                    if (imageView2 != null) {
                        imageView2.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                    }
                    ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, R.id.c_x_res_0x7f0a19ab);
                    if (imageView3 != null) {
                        imageView3.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                    }
                }
            } else {
                AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.uah);
                if (appCompatImageView != null) {
                    appCompatImageView.setImageResource(R.drawable.__res_0x7f0848bd);
                }
                TextView textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.rdv);
                if (textView7 != null) {
                    textView7.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                }
                TextView textView8 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.rdq);
                if (textView8 != null) {
                    textView8.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                }
                ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.back_btn);
                if (imageView4 != null) {
                    imageView4.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14.setBackground(ContextCompat.getDrawable(this.LIZ, R.drawable.__res_0x7f08489f));
                TextView textView9 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, R.id.rf7);
                if (textView9 != null) {
                    textView9.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                }
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, R.id.rep);
                if (appCompatImageView2 != null) {
                    if (TiktokSkinHelper.isNightMode()) {
                        i2 = R.drawable.__res_0x7f0848ae;
                    } else {
                        i2 = R.drawable.__res_0x7f082b0a;
                    }
                    appCompatImageView2.setImageResource(i2);
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.rc_);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15.setBackground(ContextCompat.getDrawable(this.LIZ, R.drawable.__res_0x7f08489f));
            }
        }
    }
}

package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.history;

import X.C08RM;
import X.C1200530hEm;
import X.C1202560hI3;
import X.C1202650hIC;
import X.C1203170hJ2;
import X.C1203440hJT;
import X.C1203740hJx;
import X.C1203850hK8;
import X.C1204620hLN;
import X.C1204650hLQ;
import X.C1204680hLT;
import X.C2227308hI;
import X.C383360Etn;
import Y.ACListenerS27S0300000_26;
import Y.AObjectS164S0100000_26;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonEvent;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes20.dex */
public final class AiLastHistoryAreaPresenter extends BaseAiInputPresenter {
    public View i;
    public TextView j;
    public SmartImageView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f12009m;
    public View n;
    public C1203440hJT p;
    public ScrollView r;
    public LinearLayout s;

    /* renamed from: t, reason: collision with root package name */
    public C1204680hLT f12010t;
    public LogPbBean u;
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 567));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 570));
    public final AObjectS164S0100000_26 v = new AObjectS164S0100000_26(this, 112);
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 568));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 569));
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 393));

    public static final class SearchAiLastHistoryButtonShowEvent extends SearchAiViewMoreButtonEvent<SearchAiLastHistoryButtonShowEvent> {
        public SearchAiLastHistoryButtonShowEvent() {
            super("search_result_show");
        }
    }

    public final C1200530hEm b0() {
        return (C1200530hEm) this.q.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        NextLiveData<Boolean> nextLiveData;
        super.onUnBind();
        C1202650hIC c1202650hIC = (C1202650hIC) this.w.getValue();
        if (c1202650hIC != null && (nextLiveData = c1202650hIC.o) != null) {
            nextLiveData.removeObserver(this.v);
        }
    }

    public final void c0() {
        NextLiveData<Boolean> nextLiveData;
        View view = this.n;
        if (view != null) {
            view.setVisibility(8);
        }
        getView().setVisibility(8);
        C1204650hLQ c1204650hLQ = (C1204650hLQ) this.x.getValue();
        if (c1204650hLQ != null && (nextLiveData = c1204650hLQ.a) != null) {
            nextLiveData.setValue(Boolean.FALSE);
        }
    }

    public final void e0(boolean z) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<Boolean> nextLiveData3;
        if (this.f12010t == null) {
            c0();
            return;
        }
        C1204650hLQ c1204650hLQ = (C1204650hLQ) this.x.getValue();
        if (c1204650hLQ != null && (nextLiveData3 = c1204650hLQ.b) != null && Intrinsics.areEqual(nextLiveData3.getValue(), Boolean.TRUE)) {
            return;
        }
        C1202650hIC c1202650hIC = (C1202650hIC) this.w.getValue();
        if (c1202650hIC != null && (nextLiveData2 = c1202650hIC.o) != null && Intrinsics.areEqual(nextLiveData2.getValue(), Boolean.TRUE) && !z) {
            return;
        }
        View view = this.n;
        if (view != null) {
            view.setVisibility(0);
        }
        getView().setVisibility(0);
        C1204650hLQ c1204650hLQ2 = (C1204650hLQ) this.x.getValue();
        if (c1204650hLQ2 != null && (nextLiveData = c1204650hLQ2.a) != null) {
            nextLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ViewGroup.LayoutParams layoutParams;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<Boolean> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        NextLiveData<C1203850hK8> nextLiveData5;
        NextLiveData<Long> nextLiveData6;
        NextLiveData<C1203440hJT> nextLiveData7;
        this.s = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._7_res_0x7f0a0674);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._b_res_0x7f0a0602);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.history_item_tv);
        this.r = (ScrollView) getQContext().activity().findViewById(R.id._g_res_0x7f0a0607);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.__);
        this.k = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.abe);
        if (C08RM.LIZ() || C08RM.LIZIZ()) {
            LinearLayout linearLayout = this.s;
            if (linearLayout != null) {
                layoutParams = linearLayout.getLayoutParams();
            } else {
                layoutParams = null;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams2.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams2.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams2.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            LinearLayout linearLayout2 = this.s;
            if (linearLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams2);
            }
            LinearLayout linearLayout3 = this.s;
            if (linearLayout3 != null) {
                linearLayout3.requestLayout();
            }
        }
        d0(this.f12010t, this.u);
        C1203740hJx c1203740hJx = (C1203740hJx) this.o.getValue();
        if (c1203740hJx != null && (nextLiveData7 = c1203740hJx.e) != null) {
            nextLiveData7.observe(getQContext().activity(), new C383360Etn(new ALambdaS910S0100000_26(this, 304)));
        }
        C1203740hJx c1203740hJx2 = (C1203740hJx) this.o.getValue();
        if (c1203740hJx2 != null && (nextLiveData6 = c1203740hJx2.f) != null) {
            nextLiveData6.observe(getQContext().activity(), new C383360Etn(new ALambdaS910S0100000_26(this, 305)));
        }
        C1203740hJx c1203740hJx3 = (C1203740hJx) this.o.getValue();
        if (c1203740hJx3 != null && (nextLiveData5 = c1203740hJx3.c) != null) {
            nextLiveData5.observe(getQContext().activity(), new C383360Etn(new ALambdaS910S0100000_26(this, 306)));
        }
        C1204650hLQ c1204650hLQ = (C1204650hLQ) this.x.getValue();
        if (c1204650hLQ == null || (nextLiveData4 = c1204650hLQ.b) == null || !Intrinsics.areEqual(nextLiveData4.getValue(), Boolean.TRUE)) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AiLastHistoryAreaPresenter$fetchLastHistoryItem$1(this, null), 2, null);
        }
        C1202650hIC c1202650hIC = (C1202650hIC) this.w.getValue();
        if (c1202650hIC != null && (nextLiveData3 = c1202650hIC.o) != null) {
            nextLiveData3.observe(QPresenterKt.getActivity(this), this.v);
        }
        C1203170hJ2 c1203170hJ2U = U();
        if (c1203170hJ2U != null && (nextLiveData2 = c1203170hJ2U.b) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C383360Etn(new ALambdaS910S0100000_26(this, 302)));
        }
        C1203170hJ2 c1203170hJ2U2 = U();
        if (c1203170hJ2U2 != null && (nextLiveData = c1203170hJ2U2.c) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C383360Etn(new ALambdaS910S0100000_26(this, 303)));
        }
    }

    public final void d0(C1204680hLT c1204680hLT, LogPbBean logPbBean) {
        ViewGroup.LayoutParams layoutParams;
        List<C1204620hLN> listLIZ;
        C1204620hLN c1204620hLN;
        String enterFrom;
        String enterFromSecond;
        String enterMethod;
        String enterType;
        UrlModel urlModelLIZLLL;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI3Yk12;
        EnterMobParams enterMobParams2;
        C1202560hI3 c1202560hI3Yk13;
        EnterMobParams enterMobParams3;
        C1202560hI3 c1202560hI3Yk14;
        EnterMobParams enterMobParams4;
        C1202560hI3 c1202560hI3Yk15;
        EnterMobParams enterMobParams5;
        this.f12009m = getQContext().activity().findViewById(R.id._c_res_0x7f0a0603);
        this.n = getQContext().activity().findViewById(R.id._b_res_0x7f0a0602);
        View view = this.f12009m;
        String groupId = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        if (layoutParams2 != null) {
            layoutParams2.topToBottom = R.id._b_res_0x7f0a0602;
        }
        View view2 = this.f12009m;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
        }
        View view3 = this.f12009m;
        if (view3 != null) {
            view3.requestLayout();
        }
        this.f12010t = c1204680hLT;
        this.u = logPbBean;
        if (c1204680hLT != null && (listLIZ = c1204680hLT.LIZ()) != null && (c1204620hLN = listLIZ.get(0)) != null) {
            TextView textView = this.j;
            if (textView != null) {
                textView.setText(c1204620hLN.LIZ());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS27S0300000_26(this, c1204620hLN, logPbBean, 13));
            String strLIZJ = c1204620hLN.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            String strLIZ = c1204620hLN.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            SearchAiLastHistoryButtonShowEvent searchAiLastHistoryButtonShowEvent = new SearchAiLastHistoryButtonShowEvent();
            C1200530hEm c1200530hEmB0 = b0();
            if (c1200530hEmB0 != null && (c1202560hI3Yk15 = c1200530hEmB0.Yk1()) != null && (enterMobParams5 = c1202560hI3Yk15.LIZ) != null) {
                enterFrom = enterMobParams5.getEnterFrom();
            } else {
                enterFrom = null;
            }
            searchAiLastHistoryButtonShowEvent.LJJIJIIJI(enterFrom);
            C1200530hEm c1200530hEmB02 = b0();
            if (c1200530hEmB02 != null && (c1202560hI3Yk14 = c1200530hEmB02.Yk1()) != null && (enterMobParams4 = c1202560hI3Yk14.LIZ) != null) {
                enterFromSecond = enterMobParams4.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            searchAiLastHistoryButtonShowEvent.LJJJLL(enterFromSecond);
            searchAiLastHistoryButtonShowEvent.LJJLIIIJL(GsonUtil.toJson(logPbBean));
            searchAiLastHistoryButtonShowEvent.LJJLL(strLIZJ);
            searchAiLastHistoryButtonShowEvent.LJJZ(strLIZ);
            searchAiLastHistoryButtonShowEvent.LJLI("");
            searchAiLastHistoryButtonShowEvent.LJJI("list_result_type", "ai_chat_history_button");
            Intrinsics.checkNotNull(searchAiLastHistoryButtonShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonEvent");
            searchAiLastHistoryButtonShowEvent.LJJI("list_item_id", "");
            Intrinsics.checkNotNull(searchAiLastHistoryButtonShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonEvent");
            searchAiLastHistoryButtonShowEvent.LJJI("token_type", "ai_chat_integration");
            Intrinsics.checkNotNull(searchAiLastHistoryButtonShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonEvent");
            C1200530hEm c1200530hEmB03 = b0();
            if (c1200530hEmB03 != null && (c1202560hI3Yk13 = c1200530hEmB03.Yk1()) != null && (enterMobParams3 = c1202560hI3Yk13.LIZ) != null) {
                enterMethod = enterMobParams3.getEnterMethod();
            } else {
                enterMethod = null;
            }
            searchAiLastHistoryButtonShowEvent.LJJJLZIJ(enterMethod);
            C1200530hEm c1200530hEmB04 = b0();
            if (c1200530hEmB04 != null && (c1202560hI3Yk12 = c1200530hEmB04.Yk1()) != null && (enterMobParams2 = c1202560hI3Yk12.LIZ) != null) {
                enterType = enterMobParams2.getEnterType();
            } else {
                enterType = null;
            }
            searchAiLastHistoryButtonShowEvent.LJJJZ(enterType);
            C1200530hEm c1200530hEmB05 = b0();
            if (c1200530hEmB05 != null && (c1202560hI3Yk1 = c1200530hEmB05.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
                groupId = enterMobParams.getGroupId();
            }
            searchAiLastHistoryButtonShowEvent.LJJIJIL(groupId);
            searchAiLastHistoryButtonShowEvent.LJJIIJ("a1128.b91781.c520977.0");
            searchAiLastHistoryButtonShowEvent.post();
            if (c1204620hLN.LJ() && (urlModelLIZLLL = c1204620hLN.LIZLLL()) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLIZLLL));
                lightenImageRequestBuilderLoad.callerId("SearchAiQueryCard");
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                Drawable drawable = (Drawable) this.y.getValue();
                ScaleType scaleType = ScaleType.CENTER_INSIDE;
                lightenImageRequestBuilderLoad.LJIJJ = drawable;
                lightenImageRequestBuilderLoad.LJIJJLI = scaleType;
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                lightenImageRequestBuilderLoad.into(this.k);
                View view4 = this.l;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                SmartImageView smartImageView = this.k;
                if (smartImageView != null) {
                    smartImageView.setVisibility(0);
                }
            }
            e0(false);
        }
    }
}

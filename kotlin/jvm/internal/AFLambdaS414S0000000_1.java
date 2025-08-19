package kotlin.jvm.internal;

import X.C086W;
import X.C1002440c5H;
import X.C1052303xG;
import X.C16J3;
import X.C1908050zdw;
import X.C1909270zfu;
import X.C1910320zhb;
import X.C20745115zq;
import X.C207523162k;
import X.C207526162n;
import X.C207527162o;
import X.C207530162r;
import X.C207532162t;
import X.C2174808Xf;
import X.C2175108Xi;
import X.C2175708Xo;
import X.C2176008Xr;
import X.C2176308Xu;
import X.C2226008h5;
import X.C780902ua;
import X.C781102uc;
import X.C817760Vvn;
import X.C928803dL;
import X.C928903dM;
import X.C929003dN;
import X.C929603dT;
import X.C929703dU;
import X.C943103fe;
import X.C943203ff;
import X.C943503fi;
import X.C943903fm;
import X.C944903fw;
import X.C947203gJ;
import X.C947303gK;
import X.C993020bq5;
import X.C993030bq6;
import Y.ACListenerS42S0100000_4;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoEvent;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.lynx.DitoLynxView;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.model.LynxDitoStringDataModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.dito.view.DitoDefaultLoadMore;
import com.bytedance.ies.ugc.aweme.dito.view.DitoDefaultStatusView;
import com.bytedance.ies.ugc.aweme.dito.view.DitoLoadMoreModel;
import com.bytedance.ies.ugc.aweme.dito.view.DitoToolbar;
import com.bytedance.ies.ugc.aweme.dito.view.DitoViewPagerData;
import com.bytedance.ies.ugc.aweme.dito.view.DitoViewPagerView;
import com.bytedance.ies.ugc.aweme.dito.view.GeneralPlaceHolderDitoView;
import com.bytedance.locallife.aweme.groupon.guesslike.ditonative.LifeFeedSaasDitoModel;
import com.bytedance.locallife.aweme.groupon.guesslike.ditonative.LifeFeedSaasDitoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.collect.component.DitoCollectTopBgView;
import com.ss.android.ugc.aweme.collect.component.DitoEmptyStatusViewData;
import com.ss.android.ugc.aweme.collect.component.DitoLabelData;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectCardNew;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectFilterView;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectGroupBuyCard;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectGroupBuyCardV2;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectLabelLayout;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectTabsData;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectTabsView;
import com.ss.android.ugc.aweme.dito.container.ui.DitoContainerSketchView;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.newdetail.component.EmptyCommentByDeleteDitoView;
import com.ss.android.ugc.aweme.newdetail.component.PoiBottomSpaceView;
import com.ss.android.ugc.aweme.newdetail.component.PoiDetailStatusView;
import com.ss.android.ugc.aweme.newdetail.component.PoiMerchantFollowData;
import com.ss.android.ugc.aweme.poi.ugc.component.NewPoiRateLynxView;
import com.ss.android.ugc.aweme.poi.ugc.component.PoiUgcRateListEmptyView;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class AFLambdaS414S0000000_1 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(BuildConfig.VERSION_CODE);
    public final int $t;

    public static AFLambdaS414S0000000_1 get$arr$(int i) {
        AFLambdaS414S0000000_1 aFLambdaS414S0000000_1 = (AFLambdaS414S0000000_1) arr$.get(i);
        if (aFLambdaS414S0000000_1 != null) {
            return aFLambdaS414S0000000_1;
        }
        arr$.compareAndSet(i, null, new AFLambdaS414S0000000_1(i));
        return (AFLambdaS414S0000000_1) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            case 73:
                return invoke$73(this, obj, obj2);
            case 74:
                return invoke$74(this, obj, obj2);
            case 75:
                return invoke$75(this, obj, obj2);
            case 76:
                return invoke$76(this, obj, obj2);
            case 77:
                return invoke$77(this, obj, obj2);
            case 78:
                return invoke$78(this, obj, obj2);
            case 79:
                return invoke$79(this, obj, obj2);
            case 80:
                return invoke$80(this, obj, obj2);
            case 81:
                return invoke$81(this, obj, obj2);
            case 82:
                return invoke$82(this, obj, obj2);
            case 83:
                return invoke$83(this, obj, obj2);
            case 84:
                return invoke$84(this, obj, obj2);
            case 85:
                return invoke$85(this, obj, obj2);
            case 86:
                return invoke$86(this, obj, obj2);
            case 87:
                return invoke$87(this, obj, obj2);
            case 88:
                return invoke$88(this, obj, obj2);
            case 89:
                return invoke$89(this, obj, obj2);
            case 90:
                return invoke$90(this, obj, obj2);
            case 91:
                return invoke$91(this, obj, obj2);
            case 92:
                return invoke$92(this, obj, obj2);
            case 93:
                return invoke$93(this, obj, obj2);
            case 94:
                return invoke$94(this, obj, obj2);
            case 95:
                return invoke$95(this, obj, obj2);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj, obj2);
            case 97:
                return invoke$97(this, obj, obj2);
            case 98:
                return invoke$98(this, obj, obj2);
            case 99:
                return invoke$99(this, obj, obj2);
            case 100:
                return invoke$100(this, obj, obj2);
            case 101:
                return invoke$101(this, obj, obj2);
            case 102:
                return invoke$102(this, obj, obj2);
            case 103:
                return invoke$103(this, obj, obj2);
            case 104:
                return invoke$104(this, obj, obj2);
            case 105:
                return invoke$105(this, obj, obj2);
            case 106:
                return invoke$106(this, obj, obj2);
            case 107:
                return invoke$107(this, obj, obj2);
            case 108:
                return invoke$108(this, obj, obj2);
            case 109:
                return invoke$109(this, obj, obj2);
            case 110:
                return invoke$110(this, obj, obj2);
            case 111:
                return invoke$111(this, obj, obj2);
            case 112:
                return invoke$112(this, obj, obj2);
            case 113:
                return invoke$113(this, obj, obj2);
            case 114:
                return invoke$114(this, obj, obj2);
            case 115:
                return invoke$115(this, obj, obj2);
            case 116:
                return invoke$116(this, obj, obj2);
            case 117:
                return invoke$117(this, obj, obj2);
            case 118:
                return invoke$118(this, obj, obj2);
            case 119:
                return invoke$119(this, obj, obj2);
            case 120:
                return invoke$120(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS414S0000000_1(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (view != null) {
            view.setBackgroundColor(iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        return -1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (view != null) {
            view.setBackgroundColor(iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoView<C929703dU>(context) { // from class: X.03vh
            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void LJJJJI() {
                super.LJJJJI();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.v.DitoSpaceView", "com_bytedance_ies_ugc_aweme_dito_view_DitoSpaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new LynxDitoStringDataModel(viewModel, treeNode) { // from class: X.03dR
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiUgcRateListEmptyView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C2174808Xf>(viewModel, treeNode) { // from class: X.03fo
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Aweme aweme = (Aweme) obj;
        Aweme aweme2 = (Aweme) obj2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(aweme2, "aweme2");
        return Boolean.valueOf(TextUtils.equals(aweme.getAid(), aweme2.getAid()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        return Integer.valueOf(Intrinsics.compare(((TextExtraStruct) obj).getStart(), ((TextExtraStruct) obj2).getStart()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        TextView title = (TextView) obj;
        TextView desc = (TextView) obj2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        title.setText(R.string.__res_0x7f1150e1);
        desc.setText(R.string.__res_0x7f11b49a);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<Object>(viewModel, treeNode) { // from class: X.03dU
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        TextView title = (TextView) obj;
        TextView desc = (TextView) obj2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        title.setText(R.string.__res_0x7f1150e1);
        desc.setText(R.string.__res_0x7f11b49a);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        TextView title = (TextView) obj;
        TextView desc = (TextView) obj2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        title.setText(R.string.__res_0x7f1150e1);
        desc.setText(R.string.__res_0x7f11b49a);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C944903fw(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        ViewGroup parent = (ViewGroup) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1f6e, parent, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        int iIntValue;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        int iIntValue2 = 0;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        if (num != null) {
            iIntValue2 = num.intValue();
        }
        return Integer.valueOf(iIntValue - iIntValue2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        int iIntValue;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        int iIntValue2 = 0;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        if (num != null) {
            iIntValue2 = num.intValue();
        }
        return Integer.valueOf(iIntValue - iIntValue2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        TextView title = (TextView) obj;
        TextView desc = (TextView) obj2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        title.setText(R.string.__res_0x7f1150e1);
        desc.setText(R.string.__res_0x7f11b49a);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        TextView title = (TextView) obj;
        TextView desc = (TextView) obj2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        title.setText(R.string.__res_0x7f1150e1);
        desc.setText(R.string.__res_0x7f11b49a);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        TextView title = (TextView) obj;
        TextView desc = (TextView) obj2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        title.setText(R.string.__res_0x7f11b499);
        desc.setText(R.string.__res_0x7f11b49a);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new GeneralPlaceHolderDitoView(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        TextView title = (TextView) obj;
        TextView desc = (TextView) obj2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        title.setText(R.string.__res_0x7f11b499);
        desc.setText(R.string.__res_0x7f11b49a);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C1909270zfu>(viewModel, treeNode) { // from class: X.03fx
            @Override // com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel
            public final String LJFF() {
                return this.LIZIZ.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        final int i = 0;
        final AttributeSet attributeSet = null;
        return new BaseDitoView<C943503fi>(context, attributeSet, i) { // from class: X.03xH
            public Map<Integer, View> v;

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void LJJJJI() {
                String str;
                Map map;
                super.LJJJJI();
                TextView textView = (TextView) LJJJJZI(R.id.v36);
                C943503fi model = getModel();
                Object objLIZJ = null;
                if (model != null) {
                    objLIZJ = model.LIZJ();
                }
                if (!(objLIZJ instanceof Map) || (map = (Map) objLIZJ) == null || (str = (String) map.get(MiPushMessage.KEY_TITLE)) == null) {
                    str = "";
                }
                textView.setText(str);
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void onCreate() {
                super.onCreate();
                LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d28e8, this);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJJJZI(R.id._0tx_res_0x7f0aae98), new ACListenerS42S0100000_4(this, 76));
                C1220130hkO.LIZLLL(LJJJJZI(R.id.status_bar));
            }

            public final View LJJJJZI(int i2) {
                if (this.v == null) {
                    this.v = new LinkedHashMap();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i2));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i2);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        this.v.put(Integer.valueOf(i2), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    } else {
                        return null;
                    }
                }
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.v.DitoDefaultToolbar", "com_bytedance_ies_ugc_aweme_dito_view_DitoDefaultToolbar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, attributeSet, i);
                Intrinsics.checkNotNullParameter(context, "context");
                this.v = new LinkedHashMap();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C943503fi(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new DitoToolbar(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C928803dL(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new DitoDefaultStatusView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C944903fw(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new DitoDefaultLoadMore(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new DitoLoadMoreModel(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoView<C929603dT>(context) { // from class: X.040l
            public boolean v;

            public final boolean getHasInit() {
                return this.v;
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void LJJJJI() {
                List<DitoEvent> arrayList;
                DitoNode ditoNode;
                super.LJJJJI();
                if (this.v) {
                    return;
                }
                this.v = true;
                C929603dT model = getModel();
                if (model == null || (ditoNode = model.LIZIZ.LIZ) == null || (arrayList = ditoNode.getEvents()) == null) {
                    arrayList = new ArrayList<>();
                }
                Iterator<DitoEvent> it = arrayList.iterator();
                while (it.hasNext()) {
                    DitoViewModel.LIZJ(getDitoViewModel(), it.next().getActions(), null, null, null, null, 30);
                }
            }

            public final void setHasInit(boolean z) {
                this.v = z;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.v.DitoAutoEventView", "com_bytedance_ies_ugc_aweme_dito_view_DitoAutoEventView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoView<C943503fi>(context) { // from class: X.03vg
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.pro4.DitoEmptySpaceView", "com_bytedance_ies_ugc_aweme_dito_provider_DitoEmptySpaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C943503fi(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new DitoViewPagerView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<DitoViewPagerData>(viewModel, treeNode) { // from class: X.03g1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C928803dL(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new DitoToolbar(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new LifeFeedSaasDitoView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Long l = (Long) obj;
        long jLongValue = ((Long) obj2).longValue();
        Intrinsics.checkNotNull(l);
        return Integer.valueOf(Intrinsics.compare(jLongValue, l.longValue()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new LifeFeedSaasDitoModel(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel model = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C993030bq6>(model, treeNode) { // from class: X.03dK
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(model, treeNode);
                Intrinsics.checkNotNullParameter(model, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C993020bq5(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Integer num = (Integer) obj2;
        Intrinsics.checkNotNull(num);
        DmtToast.makeNegativeToast((Context) obj, num.intValue()).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoModel<C207526162n>(viewModel, node) { // from class: X.03fk
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new C207530162r(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoModel<C207532162t>(viewModel, node) { // from class: X.03fj
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new C1002440c5H(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C928903dM(viewModel, node);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new DitoPoiCollectLabelLayout(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoModel<DitoLabelData>(viewModel, node) { // from class: X.03fg
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiDetailStatusView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C943903fm(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        final int i = 0;
        final AttributeSet attributeSet = null;
        return new BaseDitoView<C943103fe>(context, attributeSet, i) { // from class: X.03xF
            public Map<Integer, View> v;

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void onCreate() {
                C1052303xG c1052303xGLIZJ;
                TextView textView;
                TextView textView2;
                super.onCreate();
                LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d29c9, this);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJJJZI(R.id.tvf), new ACListenerS42S0100000_4(this, 173));
                C943103fe model = getModel();
                if (model != null && (c1052303xGLIZJ = model.LIZJ()) != null) {
                    String strLIZIZ = c1052303xGLIZJ.LIZIZ();
                    if (strLIZIZ != null && (textView2 = (TextView) LJJJJZI(R.id._2em_res_0x7f0ab8c3)) != null) {
                        textView2.setText(strLIZIZ);
                    }
                    String strLIZ = c1052303xGLIZJ.LIZ();
                    if (strLIZ != null && (textView = (TextView) LJJJJZI(R.id._2ek_res_0x7f0ab8c1)) != null) {
                        textView.setText(strLIZ);
                    }
                }
                TextView textView3 = (TextView) LJJJJZI(R.id._2em_res_0x7f0ab8c3);
                if (textView3 != null) {
                    C1111104Gc.LIZJ(textView3, 13.0f);
                }
                TextView textView4 = (TextView) LJJJJZI(R.id._2ek_res_0x7f0ab8c1);
                if (textView4 != null) {
                    C1111104Gc.LIZJ(textView4, 12.0f);
                }
            }

            public final View LJJJJZI(int i2) {
                if (this.v == null) {
                    this.v = new LinkedHashMap();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i2));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i2);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        this.v.put(Integer.valueOf(i2), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    } else {
                        return null;
                    }
                }
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.DitoCollectPersonalEnterView", "com_ss_android_ugc_aweme_collect_component_DitoCollectPersonalEnterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, attributeSet, i);
                Intrinsics.checkNotNullParameter(context, "context");
                this.v = new LinkedHashMap();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new DitoPoiCollectFilterView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C1052303xG>(viewModel, treeNode) { // from class: X.03fe
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new BaseDitoView<C943503fi>(context) { // from class: X.03vn
            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void onCreate() {
                super.onCreate();
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d29c7, (ViewGroup) null);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_empty);
                if (imageView != null) {
                    imageView.setImageDrawable(getContext().getDrawable(R.drawable.__res_0x7f0840be));
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_desc);
                if (textView != null) {
                    textView.setText(getContext().getResources().getString(R.string.__res_0x7f116a35));
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv6);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                addView(viewInflate, new FrameLayout.LayoutParams(-1, DimensUtilKt.LIZ(400)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.DitoCollectEmptyCollectionView", "com_ss_android_ugc_aweme_collect_component_DitoCollectEmptyCollectionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C943503fi(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new DitoCollectTopBgView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C943503fi(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new DitoPoiCollectTabsView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<DitoPoiCollectTabsData>(viewModel, treeNode) { // from class: X.03fh
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new BaseDitoView<C943203ff>(context) { // from class: X.03xN
            public View v;

            public final View getEmptyView() {
                return this.v;
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
            public final void onAttachedToWindow() throws JSONException {
                super.onAttachedToWindow();
                LJJJJZI(true);
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
            public final void onDetachedFromWindow() throws JSONException {
                super.onDetachedFromWindow();
                LJJJJZI(false);
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void onCreate() {
                super.onCreate();
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0bcf, (ViewGroup) null);
                this.v = viewInflate;
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_empty);
                if (imageView != null) {
                    imageView.setImageDrawable(getContext().getDrawable(R.drawable.__res_0x7f0840be));
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_desc);
                if (textView != null) {
                    textView.setText(getContext().getResources().getString(R.string.__res_0x7f116a35));
                }
                addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void LJJJJI() {
                TextView textView;
                String actionTitle;
                DitoEmptyStatusViewData ditoEmptyStatusViewDataLIZJ;
                DitoEmptyStatusViewData ditoEmptyStatusViewDataLIZJ2;
                TextView textView2;
                String subTitle;
                DitoEmptyStatusViewData ditoEmptyStatusViewDataLIZJ3;
                TextView textView3;
                String mainTitle;
                DitoEmptyStatusViewData ditoEmptyStatusViewDataLIZJ4;
                super.LJJJJI();
                View view = this.v;
                String actionTitle2 = null;
                if (view != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)) != null) {
                    C943203ff model = getModel();
                    if (model != null && (ditoEmptyStatusViewDataLIZJ4 = model.LIZJ()) != null) {
                        mainTitle = ditoEmptyStatusViewDataLIZJ4.getMainTitle();
                    } else {
                        mainTitle = null;
                    }
                    textView3.setText(mainTitle);
                }
                View view2 = this.v;
                if (view2 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tv_desc)) != null) {
                    C943203ff model2 = getModel();
                    if (model2 != null && (ditoEmptyStatusViewDataLIZJ3 = model2.LIZJ()) != null) {
                        subTitle = ditoEmptyStatusViewDataLIZJ3.getSubTitle();
                    } else {
                        subTitle = null;
                    }
                    textView2.setText(subTitle);
                }
                View view3 = this.v;
                if (view3 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.tv6)) != null) {
                    C943203ff model3 = getModel();
                    if (model3 != null && (ditoEmptyStatusViewDataLIZJ2 = model3.LIZJ()) != null) {
                        actionTitle = ditoEmptyStatusViewDataLIZJ2.getActionTitle();
                    } else {
                        actionTitle = null;
                    }
                    textView.setText(actionTitle);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS42S0100000_4(this, 174));
                    C943203ff model4 = getModel();
                    if (model4 != null && (ditoEmptyStatusViewDataLIZJ = model4.LIZJ()) != null) {
                        actionTitle2 = ditoEmptyStatusViewDataLIZJ.getActionTitle();
                    }
                    if (TextUtils.isEmpty(actionTitle2)) {
                        textView.setVisibility(8);
                    } else {
                        textView.setVisibility(0);
                    }
                }
            }

            public final void setEmptyView(View view) {
                this.v = view;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            public final void LJJJJZI(boolean z) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("changeLoadMoreViewVisibility...shouldHide = ");
                sb.append(z);
                Log.d("DitoEmptyStatusView", StringBuilderCache.release(sb));
                MutableLiveData mutableLiveDataLJJJJZ = getDataCenter().LJJJJZ(0, "force_hide_load_more_live_data");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("force_hide ", z);
                mutableLiveDataLJJJJZ.setValue(jSONObject);
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.DitoEmptyStatusView", "com_ss_android_ugc_aweme_collect_component_DitoEmptyStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<DitoEmptyStatusViewData>(viewModel, treeNode) { // from class: X.03ff
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoModel<C16J3>(viewModel, node) { // from class: X.03fd
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new C207523162k(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoModel<C207527162o>(viewModel, node) { // from class: X.03dS
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new DitoPoiCollectCardNew(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C929003dN(viewModel, node);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new DitoPoiCollectGroupBuyCardV2(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoModel<C207526162n>(viewModel, node) { // from class: X.03fl
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new DitoPoiCollectGroupBuyCard(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C928903dM(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C1002440c5H(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C929003dN(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new DitoPoiCollectCardNew(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Aweme aweme = (Aweme) obj;
        Aweme aweme2 = (Aweme) obj2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(aweme2, "aweme2");
        return Boolean.valueOf(TextUtils.equals(aweme.getAid(), aweme2.getAid()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new LynxDitoStringDataModel(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new DitoLynxView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C1908050zdw(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C2175708Xo>(viewModel, treeNode) { // from class: X.03dO
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new DitoContainerSketchView(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Aweme aweme = (Aweme) obj;
        Aweme aweme2 = (Aweme) obj2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(aweme2, "aweme2");
        return Boolean.valueOf(TextUtils.equals(aweme.getAid(), aweme2.getAid()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        View view = (View) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        Intrinsics.checkNotNullParameter(view, "view");
        view.setAlpha(fFloatValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Aweme aweme = (Aweme) obj;
        Aweme aweme2 = (Aweme) obj2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(aweme2, "aweme2");
        return Boolean.valueOf(TextUtils.equals(aweme.getAid(), aweme2.getAid()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        return Integer.valueOf(Intrinsics.compare(((TextExtraStruct) obj).getStart(), ((TextExtraStruct) obj2).getStart()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C20745115zq>(viewModel, treeNode) { // from class: X.03gH
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C943503fi(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C943503fi(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C943503fi(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C086W>(viewModel, treeNode) { // from class: X.03gG
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C2226008h5>(viewModel, treeNode) { // from class: X.03gF
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiDetailStatusView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C943903fm(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        final int i = 0;
        final AttributeSet attributeSet = null;
        return new BaseDitoView<C943503fi>(context, attributeSet, i) { // from class: X.03x0
            public final int v;

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void onCreate() {
                super.onCreate();
                LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d28ca, this);
                setBackgroundColor(this.v);
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiEmptyVideoDitoView", "com_ss_android_ugc_aweme_newdetail_component_PoiEmptyVideoDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, attributeSet, i);
                Intrinsics.checkNotNullParameter(context, "context");
                this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C943503fi(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiBottomSpaceView(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C943503fi(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        final int i = 0;
        final AttributeSet attributeSet = null;
        return new BaseDitoView<C947303gK>(context, attributeSet, i) { // from class: X.041S
            public Map<Integer, View> v;

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void onCreate() {
                super.onCreate();
                LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2980, this);
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void LJJJJI() {
                String strLIZ;
                C780902ua c780902uaLIZJ;
                super.LJJJJI();
                C947303gK model = getModel();
                ViewGroup.LayoutParams layoutParams = null;
                if (model == null || (c780902uaLIZJ = model.LIZJ()) == null || (strLIZ = c780902uaLIZJ.LIZ()) == null || !C041T.LIZ(strLIZ)) {
                    strLIZ = null;
                }
                ((TextView) LJJJJZI(R.id._18p_res_0x7f0ab734)).setText(strLIZ);
                View viewLJJJJZI = LJJJJZI(R.id.qf6);
                ViewGroup.LayoutParams layoutParams2 = LJJJJZI(R.id.qf6).getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = ScreenUtils.getScreenHeight(getContext()) - C1918340zuX.LJ(getContext());
                    layoutParams = layoutParams2;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJJJJZI, layoutParams);
            }

            public final View LJJJJZI(int i2) {
                if (this.v == null) {
                    this.v = new LinkedHashMap();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i2));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i2);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        this.v.put(Integer.valueOf(i2), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    } else {
                        return null;
                    }
                }
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ma.v.PoiMallEmptyDitoView", "com_ss_android_ugc_aweme_poi_mall_view_PoiMallEmptyDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, attributeSet, i);
                Intrinsics.checkNotNullParameter(context, "context");
                this.v = new LinkedHashMap();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoModel<C780902ua>(viewModel, node) { // from class: X.03gK
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<String>(viewModel, treeNode) { // from class: X.03dT
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        final int i = 0;
        final AttributeSet attributeSet = null;
        return new BaseDitoView<C947203gJ>(context, attributeSet, i) { // from class: X.044T
            public Map<Integer, View> v;

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void onCreate() {
                super.onCreate();
                LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2982, this);
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void LJJJJI() {
                String strLIZ;
                String strLIZ2;
                boolean z;
                C781102uc c781102ucLIZJ;
                C781102uc c781102ucLIZJ2;
                super.LJJJJI();
                C947203gJ model = getModel();
                TextPaint paint = null;
                if (model != null && (c781102ucLIZJ2 = model.LIZJ()) != null) {
                    strLIZ = c781102ucLIZJ2.LIZ();
                } else {
                    strLIZ = null;
                }
                if (C041T.LIZ(strLIZ)) {
                    TextView textView = (TextView) LJJJJZI(R.id._2yv_res_0x7f0abbf4);
                    C947203gJ model2 = getModel();
                    if (model2 != null && (c781102ucLIZJ = model2.LIZJ()) != null) {
                        strLIZ2 = c781102ucLIZJ.LIZ();
                    } else {
                        strLIZ2 = null;
                    }
                    textView.setText(strLIZ2);
                    TextView textView2 = (TextView) LJJJJZI(R.id._2yv_res_0x7f0abbf4);
                    if (textView2 != null) {
                        paint = textView2.getPaint();
                    }
                    if (Build.VERSION.SDK_INT >= 28 && paint != null) {
                        Typeface typeface = paint.getTypeface();
                        Typeface typeface2 = paint.getTypeface();
                        if (typeface2 != null && typeface2.getStyle() == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        paint.setTypeface(Typeface.create(typeface, 550, z));
                    }
                    C1111404Gf.LIZ((TextView) LJJJJZI(R.id._2yv_res_0x7f0abbf4), 15.0f);
                }
            }

            public final View LJJJJZI(int i2) {
                if (this.v == null) {
                    this.v = new LinkedHashMap();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.v).get(Integer.valueOf(R.id._2yv_res_0x7f0abbf4));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2yv_res_0x7f0abbf4);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        this.v.put(Integer.valueOf(R.id._2yv_res_0x7f0abbf4), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    } else {
                        return null;
                    }
                }
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ma.v.PoiMallTitleView", "com_ss_android_ugc_aweme_poi_mall_view_PoiMallTitleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, attributeSet, i);
                Intrinsics.checkNotNullParameter(context, "context");
                this.v = new LinkedHashMap();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoModel<C781102uc>(viewModel, node) { // from class: X.03gJ
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoModel<C2176008Xr>(viewModel, node) { // from class: X.03gD
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<PoiMerchantFollowData>(viewModel, treeNode) { // from class: X.03gE
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C2176308Xu>(viewModel, treeNode) { // from class: X.03gI
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new EmptyCommentByDeleteDitoView(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C943503fi(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C2175108Xi>(viewModel, treeNode) { // from class: X.03gL
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C943503fi(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new NewPoiRateLynxView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        View view = (View) obj;
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ul3);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ul0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ul3)).setImageBitmap(bitmap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        Context context = (Context) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(context, "context");
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, C817760Vvn.LJFF(R.string.__res_0x7f111f28), null, null, 0, false, null, false, 252, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update reack install .");
        sb.append(zBooleanValue);
        campaignLogger.d("UnderTakeServiceImpl", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        RecyclerView.ViewHolder holder = (RecyclerView.ViewHolder) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(holder, "holder");
        return holder.itemView.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(jLongValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        RecyclerView.ViewHolder holder = (RecyclerView.ViewHolder) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(holder, "holder");
        return holder.itemView.animate().scaleX(1.2f).scaleY(1.2f).setDuration(jLongValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        View v = (View) obj;
        MotionEvent event = (MotionEvent) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                ObjectAnimator.ofFloat(v, "alpha", 0.75f, 1.0f).setDuration(150L).start();
            }
        } else {
            ObjectAnimator.ofFloat(v, "alpha", 1.0f, 0.75f).setDuration(150L).start();
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        View v = (View) obj;
        MotionEvent event = (MotionEvent) obj2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                ObjectAnimator.ofFloat(v, "alpha", 0.75f, 1.0f).setDuration(150L).start();
            }
        } else {
            ObjectAnimator.ofFloat(v, "alpha", 1.0f, 0.75f).setDuration(150L).start();
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS414S0000000_1 aFLambdaS414S0000000_1, Object obj, Object obj2) {
        ViewGroup src = (ViewGroup) obj;
        ViewGroup target = (ViewGroup) obj2;
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(target, "target");
        ArrayList arrayList = new ArrayList();
        int childCount = src.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(src, i);
            arrayList.add(new Pair(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams()));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(src);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(target);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            target.addView((View) pair.getFirst(), (ViewGroup.LayoutParams) pair.getSecond());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$73(kotlin.jvm.internal.AFLambdaS414S0000000_1 r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            java.util.List r8 = (java.util.List) r8
            java.util.List r9 = (java.util.List) r9
            r4 = -1
            r3 = 0
            if (r8 == 0) goto Ldd
            java.lang.Iterable r0 = kotlin.collections.CollectionsKt.withIndex(r8)
            if (r0 == 0) goto Ldd
            java.util.Iterator r6 = r0.iterator()
            boolean r0 = r6.hasNext()
            if (r0 != 0) goto La9
            r5 = r3
        L19:
            kotlin.collections.IndexedValue r5 = (kotlin.collections.IndexedValue) r5
            if (r5 == 0) goto Ldd
            int r7 = r5.getIndex()
        L21:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r8, r7)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L2d
            int r4 = r0.intValue()
        L2d:
            X.0iHQ r6 = X.C890903Tk.LIZJ
            int r0 = r6.LJIIIIZZ()
            java.lang.String r5 = "FeedUnreadPreloadHelper"
            if (r4 >= r0) goto L56
            boolean r0 = X.C890903Tk.LJ
            if (r0 != 0) goto L56
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "evaluateV2: onSuccess -> maxScore("
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ") is slower and isEnableLowerScorePreload is false"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.ug.Log.i(r5, r0)
        L53:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L56:
            if (r9 == 0) goto La3
            java.lang.Object r4 = kotlin.collections.CollectionsKt.getOrNull(r9, r7)
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
            if (r4 == 0) goto La3
            java.lang.String r1 = X.C890903Tk.LJII
            java.lang.String r0 = r4.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L53
            java.lang.String r0 = r4.getAid()
            X.C890903Tk.LJII = r0
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "evaluateV2: onSuccess -> maxScore aweme is "
            r2.append(r0)
            r2.append(r7)
            java.lang.String r1 = " -> "
            r2.append(r1)
            java.lang.String r0 = X.C890903Tk.LJII
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r4.getDesc()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.bytedance.android.ug.Log.i(r5, r0)
            long r1 = r6.LJFF()
            X.13Rm r0 = X.C20053113Rm.LIZIZ
            X.C13S7.LJIIL(r4, r1, r0, r3)
            goto L53
        La3:
            java.lang.String r0 = "evaluateV2: onSuccess -> maxScore aweme is null"
            com.bytedance.android.ug.Log.i(r5, r0)
            goto L53
        La9:
            java.lang.Object r5 = r6.next()
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L19
            r0 = r5
            kotlin.collections.IndexedValue r0 = (kotlin.collections.IndexedValue) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r2 = r0.intValue()
        Lc0:
            java.lang.Object r1 = r6.next()
            r0 = r1
            kotlin.collections.IndexedValue r0 = (kotlin.collections.IndexedValue) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r2 >= r0) goto Ld5
            r5 = r1
            r2 = r0
        Ld5:
            boolean r0 = r6.hasNext()
            if (r0 != 0) goto Lc0
            goto L19
        Ldd:
            r7 = -1
            if (r8 == 0) goto L2d
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS414S0000000_1.invoke$73(kotlin.jvm.internal.AFLambdaS414S0000000_1, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
